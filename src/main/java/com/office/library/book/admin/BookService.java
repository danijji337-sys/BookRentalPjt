package com.office.library.book.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.office.library.book.BookDto;

//@Service("admin.BookService")
@Service
public class BookService {

	final private String CLASS_NAME = "[BookService] ";
	
	final static public int BOOK_ISBN_ALREDY_EXIST = 0;
	final static public int BOOK_REGISTER_SUCCESS = 1;
	final static public int BOOK_REGISTER_FAIL = -1;
	
	final static public int BOOK_MODIFY_SUCCESS = 1;
	final static public int BOOK_MODIFY_FAIL = 0;
	
	final private BookDao bookDao;
	
	@Autowired
	public BookService(BookDao bookDao) {
		this.bookDao = bookDao;
	}

	public int registerBookConfirm(BookDto bookDto) {
		System.out.println(CLASS_NAME.concat("registerBookConfirm()"));
		
		boolean isISBN = bookDao.isISBN(bookDto.getB_isbn());
		
		if(!isISBN) {
			int result = bookDao.insertNewBook(bookDto);
			
			if(result > 0) {
				System.out.println(CLASS_NAME.concat("NEW REGISTER SUCCESS"));
				
				return BOOK_REGISTER_SUCCESS;
				
			} else {
				System.out.println(CLASS_NAME.concat("NEW REGISTER FAIL"));
				
				return BOOK_REGISTER_FAIL;
			}
		} else {
			System.out.println(CLASS_NAME.concat("NEW REGISTER FAIL"));
			
			return BOOK_ISBN_ALREDY_EXIST;
		}
		
	}

	public List<BookDto> searchBookConfirm(String b_name) {
		System.out.println(CLASS_NAME.concat("searchBookConfirm()"));
		
		bookDao.selectBooksByBName(b_name);
		
		return bookDao.selectBooksByBName(b_name);
	}

	public BookDto bookDetail(int b_no) {
		System.out.println(CLASS_NAME.concat("bookDetail()"));
		
		
		return bookDao.selectBooksByBNo(b_no);
	}

	public BookDto modifyBookForm(int b_no) {
		System.out.println(CLASS_NAME.concat("registerBookConfirm()"));
		
		
		return bookDao.selectBooksByBNo(b_no);
	}

	public int modifyBookConfirm(BookDto bookDto) {
		System.out.println(CLASS_NAME.concat("modifyBookConfirm()"));
				
		
		return bookDao.updateBooksByBNo(bookDto);
	}

	public int deleteBookConfirm(int b_no) {
		System.out.println(CLASS_NAME.concat("deleteBookConfirm()"));
		
		
		return bookDao.deleteBooksByBNo(b_no);
	}

	public List<BookDto> getAllBooks() {
		System.out.println(CLASS_NAME.concat("deleteBookConfirm()"));
		
		return bookDao.selectAllBooks();
	}
	
	
	
}
