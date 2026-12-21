package com.office.library.user.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/user/member")
public class UserMemberController {

	final private String CLASS_NAME = "[AdminMemberController] ";
	
	final private UserMemberService userMemberService;
	
	@Autowired
	public UserMemberController(UserMemberService userMemberService) {
		this.userMemberService = userMemberService;
		
	}
	
	// 회원가입 양식
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
		
	}
	
	// 회원가입 확인
	
	// 로그인 양식
	
	// 로그인 확인
	
	// 계정 수정 양식
	
	// 계정 수정 확인
	
	// 로그아웃 확인
	
	// 비밀번호 찾기
	
	// 비밀번호 찾기 확인
	
}
