package com.military.assetmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Login credentials for authentication")
public class LoginRequest {

    @Schema(example = "commander_east", description = "Username of the user")
    private String username;

    @Schema(example = "east123", description = "Password of the user")
    private String password;

    // Getters & Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
