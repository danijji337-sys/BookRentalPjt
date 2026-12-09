package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/member")
public class AdminMemberController {
	
	final private String CLASS_NAME = "[AdminMemberController] ";
	
	// @Autowired
	final private AdminMemberService adminMemberService;
	
	@Autowired
	public AdminMemberController(AdminMemberService adminMemberService) {
		this.adminMemberService = adminMemberService;
	}
	
	
	
	// 회원가입 양식
	// @RequestMapping("/createAccountForm")
	@GetMapping("/createAccountForm")
	public String createAccountForm() {
		System.out.println(CLASS_NAME.concat("createAccountForm()"));
		
		String nextPage = "admin/member/create_account_form";
		
		return nextPage;
		
	}
	
	// 회원가입 확인
	// @RequestMapping(value="/createAccountConFirm", method=RequestMethod.POST)
	@PostMapping("/createAccountConFirm")
	public String createAccountConFirm(AdminMemberDto adminMemberDto) {
		System.out.println(CLASS_NAME.concat("createAccountConFirm()"));
		
		String nextPage = "admin/member/create_account_ok";
		
		int result = adminMemberService.createAccountConFirm(adminMemberDto);
		if (result <= AdminMemberService.ADMIN_ACCOUNT_ALRADY_EXIST)
			nextPage = "admin/member/create_account_ng";
		
		return nextPage;
		
	}
}
