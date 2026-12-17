package dto;

public record ProductCreateDto(
        String name,
        double price,
        int stock,
        int categoryId
) {
}
