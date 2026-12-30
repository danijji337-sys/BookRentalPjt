package com.office.library.user.member;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
		
		String nextPage = "user/member/create_account_form";
		
		return nextPage;
		
	}
	
	// 회원가입 확인
	@PostMapping("/createAccountConFirm")
	public String createAccountConFirm(UserMemberDto userMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConFirm()"));
		
		String nextPage = "user/member/create_account_ok";
		
		int result = userMemberService.createAccountConFirm(userMemberDto);
		
		if (result <= UserMemberServiceImpl.USER_ACCOUNT_ALRADY_EXIST)
			nextPage = "admin/member/create_account_ng";
		
		return nextPage;
		
	}
	// 로그인 양식
	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("LoginForm()"));
		
		String nextPage = "user/member/login_form";
		
		return nextPage;
		
	}
	// 로그인 확인
	@PostMapping("/loginConFirm")
	public String loginConFirm(
			UserMemberDto userMemberDto,
			HttpSession session) {
		System.out.println(CLASS_NAME.concat("loginConFirm()"));
		
		String nextPage = "user/member/login_ok";

		String selectedUserMemberID = 
				userMemberService.loginConfirm(userMemberDto);
		
		if (selectedUserMemberID == null) {
			nextPage = "user/member/login_ng";
			
		} else {
			session.setAttribute("signInedUserMemberID", selectedUserMemberID);
			session.setMaxInactiveInterval(60 * 30);
		}
		
		return nextPage;
		
	}
	// 계정 수정 양식
	
	// 계정 수정 확인
	
	// 로그아웃 확인
	@GetMapping("/logoutConFirm")
	public String logoutForm(HttpSession session) {
		System.out.println(CLASS_NAME.concat("logoutForm()"));
		
		String nextPage = "redirect:/";
		
		//session.invalidate();
		session.removeAttribute("signInedUserMemberID");
		
		return nextPage;
		
	}
	// 비밀번호 찾기
	
	// 비밀번호 찾기 확인
	
}
