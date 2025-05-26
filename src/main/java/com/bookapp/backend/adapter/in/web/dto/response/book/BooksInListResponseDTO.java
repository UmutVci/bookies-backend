package com.bookapp.backend.adapter.in.web.dto.response.book;

import com.bookapp.backend.adapter.in.web.dto.response.list.ListShortResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BooksInListResponseDTO {
    private Long id;
    private BookShortResponseDTO book;
    private ListShortResponseDTO list;
    private String note;
    private Integer orderInList;
}
