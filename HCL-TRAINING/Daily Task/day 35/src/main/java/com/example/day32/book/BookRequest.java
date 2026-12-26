
package com.example.day32.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank
        @Size(max = 150)
        String title,

        @NotBlank
        @Size(max = 120)
        String author,

        @NotBlank
        @Size(max = 30)
        String isbn,

        @Positive
        Integer publishedYear
) {
}
