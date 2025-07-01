package com.bookapp.WebMapperTests;
import com.bookapp.backend.adapter.in.web.dto.request.list.ListCreateRequestDTO;
import com.bookapp.backend.adapter.in.web.dto.response.list.ListResponseDTO;
import com.bookapp.backend.adapter.in.web.dto.response.list.ListShortResponseDTO;
import com.bookapp.backend.adapter.in.web.mapper.ListWebMapper;
import com.bookapp.backend.domain.model.list.List;
import com.bookapp.backend.domain.model.user.User;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ListWebMapperTest {

    private final ListWebMapper mapper = new ListWebMapper();

    @Test
    void toDomain_shouldMapCorrectly() {
        ListCreateRequestDTO dto = new ListCreateRequestDTO();
        dto.setUserId(1L);
        dto.setName("Meine Liste");

        List list = mapper.toDomain(dto);

        assertNotNull(list);
        assertEquals(1L, list.getUser().getId());
        assertEquals("Meine Liste", list.getName());
    }

    @Test
    void toShortDto_shouldMapCorrectly() {
        List list = new List();
        list.setId(10L);
        list.setName("Kurze Liste");

        ListShortResponseDTO dto = mapper.toShortDto(list);

        assertNotNull(dto);
        assertEquals(10L, dto.getId());
        assertEquals("Kurze Liste", dto.getTitle());
    }

    @Test
    void toResponseDto_shouldMapCorrectly() {
        User user = new User(1L);
        user.setUsername("testuser");

        List list = new List(2L, user, "Komplette Liste");
        list.setCreatedAt(LocalDateTime.now());
        list.setUpdatedAt(LocalDateTime.now());

        ListResponseDTO dto = mapper.toResponseDto(list);

        assertNotNull(dto);
        assertEquals(2L, dto.getId());
        assertEquals("Komplette Liste", dto.getTitle());
        assertEquals(1L, dto.getOwner().getId());
        assertEquals("testuser", dto.getOwner().getUsername());
    }
}
