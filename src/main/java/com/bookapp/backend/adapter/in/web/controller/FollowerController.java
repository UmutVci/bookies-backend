package com.bookapp.backend.adapter.in.web.controller;

import com.bookapp.backend.adapter.in.web.dto.request.follow.FollowerRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.follow.FollowerResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.FollowerWebMapper;
import com.bookapp.backend.application.service.NotificationUseCases;
import com.bookapp.backend.domain.model.follower.Follower;
import com.bookapp.backend.domain.model.id.FollowerId;
import com.bookapp.backend.domain.ports.in.IFollowerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Tag(name = "Followers", description = "Endpoints for managing user follow relations")
@RestController
@RequestMapping(value = "/api/followers", produces = MediaTypes.HAL_JSON_VALUE)
@RequiredArgsConstructor
public class FollowerController {

    private final IFollowerService followerService;
    private final FollowerWebMapper followerWebMapper;
    private final NotificationUseCases notificationUseCases;

    @Operation(summary = "Get follower relation by composite ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Follower relation found successfully"),
            @ApiResponse(responseCode = "404", description = "Follower relation not found")
    })
    @GetMapping
    public ResponseEntity<FollowerResponseDTO> getFollowerById(@RequestBody FollowerId id) {
        Follower follower = followerService.getById(id)
                .orElseThrow(() -> new EntityNotFoundException("Follower with id " + id + " not found"));

        FollowerResponseDTO dto = followerWebMapper.toResponseDto(follower);
        dto.add(linkTo(methodOn(FollowerController.class).getFollowerById(id)).withSelfRel());
        dto.add(linkTo(methodOn(FollowerController.class).deleteFollowerById(id)).withRel("delete"));

        return ResponseEntity.ok(dto);
    }

    @Operation(summary = "Create a new follower relation")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Follower relation created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data")
    })
    @PostMapping
    public ResponseEntity<FollowerResponseDTO> createFollower(@Valid @RequestBody FollowerRequestDTO requestDTO) {
        Follower newFollower = followerWebMapper.toDomain(requestDTO);
        Follower saved = followerService.create(newFollower);

        notificationUseCases.createFollowUserNotification(
                saved.getFollower().getId(),
                saved.getFollowed().getId()
        );

        FollowerId id = new FollowerId(
                saved.getFollower().getId(),
                saved.getFollowed().getId()
        );

        FollowerResponseDTO dto = followerWebMapper.toResponseDto(saved);
        dto.add(linkTo(methodOn(FollowerController.class).getFollowerById(id)).withSelfRel());
        dto.add(linkTo(methodOn(FollowerController.class).deleteFollowerById(id)).withRel("delete"));

        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @Operation(summary = "Delete a follower relation by composite ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Follower relation deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Follower relation not found")
    })
    @DeleteMapping
    public ResponseEntity<Void> deleteFollowerById(@RequestBody FollowerId id) {
        followerService.getById(id).ifPresentOrElse(
                value -> followerService.delete(id),
                () -> {
                    throw new EntityNotFoundException("Follower with id " + id + " not found");
                }
        );
        return ResponseEntity.noContent().build();
    }
}
