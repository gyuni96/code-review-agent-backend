package com.codereview.controller;

import com.codereview.dto.LoginDto;
import com.codereview.dto.Message;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class LoginController {

	@PostMapping
	public ResponseEntity<Message<String>> login(@RequestBody LoginDto loginDto){

		log.info("loginDto : {}", loginDto);

		Message<String> response = new Message<>(200, "로그인 성공", "token-example");
		return ResponseEntity.ok(response);
	}


}
