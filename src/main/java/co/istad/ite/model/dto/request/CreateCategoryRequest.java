package co.istad.ite.model.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CreateCategoryRequest(

        @NotBlank(message = "name is required")
        String name,

        String description
) {
}
