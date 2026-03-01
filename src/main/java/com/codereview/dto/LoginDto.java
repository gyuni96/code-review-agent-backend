package com.codereview.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDto {

	String githubId;
	String email;
	String username;
	String avatarUrl;
	String accessToken;
}
