package chandy.spring.banking.dto;

public record CustomerRequest(
        String fullName,
        String email,
        String phoneNumber
) {
}