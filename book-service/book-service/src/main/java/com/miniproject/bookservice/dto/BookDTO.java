package com.miniproject.bookservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookDTO {
    private String bookTitle;
    private String authorName;
    private String status;
}