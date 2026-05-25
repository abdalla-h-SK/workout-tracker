package com.tracker.workout_tracker.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.tracker.workout_tracker.user.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse {

  @JsonProperty("access_token")
  private String accessToken;

  @JsonProperty("refresh_token")
  private String refreshToken;

  private Integer id;
  private String firstname;
  private String lastname;
  private String email;
  private Role role;
  private LocalDateTime createdAt;
}
