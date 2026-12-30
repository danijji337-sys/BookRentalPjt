package com.office.library.user.member;


public interface UserMemberService {

	final static public int USER_ACCOUNT_ALRADY_EXIST = 0;
	final static public int USER_ACCOUNT_CREATE_SUCCESS = 1;
	final static public int USER_ACCOUNT_CREATE_FAIL= -1;
	
	int createAccountConFirm(UserMemberDto userMemberDto);

	String loginConfirm(UserMemberDto userMemberDto);

	int getUserMemberNo(String valueOf);

}
