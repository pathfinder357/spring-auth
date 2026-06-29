package com.sparta.springauth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sparta.springauth.dto.LoginRequestDto;
import com.sparta.springauth.dto.SignupRequestDto;
import com.sparta.springauth.service.UserService;

import jakarta.servlet.http.HttpServletResponse;

@Controller
@RequestMapping("/api")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/user/login-page")
	public String loginPage() {
		return "login";
	}

	@GetMapping("/user/signup")
	public String signupPage() {
		return "signup";
	}

	@PostMapping("/user/signup")
	public String signup(SignupRequestDto requestDto) {
		userService.signup(requestDto);
		return "redirect:/api/user/login-page";
	}

	// // 로그인 api가 데이터를 받아들이는 방식: modelAttribute(생략가능)
	// // JWT 토큰을 만들어서 쿠키를 생성하고 만든 쿠키에 담에서 response객체에 담아줌
	// @PostMapping("/user/login")
	// public String login(LoginRequestDto requestDto, HttpServletResponse res){
	// 	try {
	// 		userService.login(requestDto, res);
	// 	} catch (Exception e) {
	// 		return "redirect:/api/user/login-page?error=";
	// 	}
	//
	// 	return "redirect:/";
	// }

}