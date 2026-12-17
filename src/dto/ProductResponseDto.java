package dto;

public record ProductResponseDto(
        int id,
        String name,
        int stock,
        double price
) {

}
