package dto;

public class UserResponseDTO {
    private boolean success;
    private String accessToken;
    private String refreshToken;
    private UserDTO user;

    public String getAccessToken() { return accessToken; }
}