package com.example.day30;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BookRequest(

        @NotBlank(message = "Title cannot be blank")
        @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
        String title,

        @NotBlank(message = "Author cannot be blank")
        @Size(min = 2, max = 100, message = "Author must be between 2 and 100 characters")
        String author,

        @NotBlank(message = "ISBN cannot be blank")
        @ValidIsbn
        String isbn

) {
}