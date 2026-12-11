package com.office.library.admin.member;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
	
	// 로그인 양식
	@GetMapping("/loginForm")
	public String loginForm() {
		System.out.println(CLASS_NAME.concat("LoginForm()"));
		
		String nextPage = "admin/member/login_form";
		
		return nextPage;
		
	}
	
	// 로그인 확인
	@PostMapping("/loginConFirm")
	public String loginConFirm(AdminMemberDto adminMemberDto, HttpSession session) {
		System.out.println(CLASS_NAME.concat("loginConFirm()"));
		
		String nextPage = "admin/member/login_ok";

		String a_m_id = adminMemberService.loginConfirm(adminMemberDto);
		
		if (a_m_id == null) {
			nextPage = "admin/member/login_ng";
			
		} else {
			session.setAttribute("signInedAdminMemberID", a_m_id);
			session.setMaxInactiveInterval(60 * 30);
			
		}
		
		return nextPage;
		
	}
	
	@GetMapping("/logoutConFirm")
	public String logoutForm(HttpSession session) {
		System.out.println(CLASS_NAME.concat("logoutForm()"));
		
		String nextPage = "redirect:/admin";
		
		session.invalidate();
		
		return nextPage;
		
	}
	
	@GetMapping("/listupAdmin")
	public String listupAdmin(Model model) {
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		String nextPage = "admin/member/listup_admins";
		
		List<AdminMemberDto> adminMemberDtos = adminMemberService.listupAdmin();
		
		model.addAttribute("adminMemberDtos", adminMemberDtos);
		
		return nextPage;
		
	}
	
	@GetMapping("/setAdminApproval")
	public String setAdminApproval(@RequestParam("a_m_no") int a_m_no) {
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		String nextPage = "redirect:/admin/member/listupAdmin";
		
		adminMemberService.setAdminApproval(a_m_no);
		
		return nextPage;
		
	}
	
	
}
