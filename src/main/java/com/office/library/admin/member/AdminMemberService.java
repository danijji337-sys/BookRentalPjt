package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminMemberService {

	final private String CLASS_NAME = "[AdminMemberService] ";
	
	// @Autowired
	final private AdminMemberDao adminMemberDao;
	
	final static public int ADMIN_ACCOUNT_ALRADY_EXIST = 0;
	final static public int ADMIN_ACCOUNT_CREATE_SUCCESS = 1;
	final static public int ADMIN_ACCOUNT_CREATE_FAIL= 2;
	
	@Autowired
	public AdminMemberService(AdminMemberDao adminMemberDao) {
		this.adminMemberDao = adminMemberDao;
	}
	
	
	
	public int createAccountConFirm(AdminMemberDto adminMemberDto) {
		
		System.out.println(CLASS_NAME.concat("createAccountConFirm()"));
		// ID중복체크
		boolean isMember = adminMemberDao.isAdminMember(adminMemberDto.getA_m_id());
		int result = 0;
		// 회원가입
		if (!isMember) {
			result = adminMemberDao.InsertAdminAccount(adminMemberDto);
			if (result > 0) {
				System.out.println("SUCCESS");
				return ADMIN_ACCOUNT_ALRADY_EXIST;
				
			} else {
				System.out.println("Fail");
				return ADMIN_ACCOUNT_CREATE_SUCCESS;
			}
		} else {
			System.out.println("FAIL");
			return ADMIN_ACCOUNT_CREATE_FAIL;
		}
		

	}

}
