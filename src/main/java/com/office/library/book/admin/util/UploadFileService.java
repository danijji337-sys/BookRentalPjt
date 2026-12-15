package com.office.library.book.admin.util;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {

	final private String CLASS_NAME = "[UploadFileService] ";
	
	public String upload(MultipartFile file) {
		System.out.println(CLASS_NAME.concat("upload()"));
		
		boolean result = false;
		
		// abc.jpg
		
		// File 저장 
		String fileOriName = file.getOriginalFilename();  //abc.jpg
		String fileExtension = 
				fileOriName.substring(fileOriName.lastIndexOf("."), fileOriName.length()); //.jpg
		
		String uploadDir = "c:\\libray\\upload\\"; //경로 지정
		
		UUID uuid = UUID.randomUUID(); // adsf5a-5f7d-fdda43-a8s90
		String uniqueName = uuid.toString().replaceAll("-", ""); // adsf5a5f7dfdda43a8s90
		
		// c:\\libray\\upload\\adsf5a5f7dfdda43a8s90.jpg
		File saveFile = new File(uploadDir + uniqueName + fileExtension);
		
		if(!saveFile.exists()) {
			saveFile.mkdirs();
		}
		
		try {
			file.transferTo(saveFile);
			result = true;
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		if (result) {
			System.out.println(CLASS_NAME.concat("file upload success"));
			
			return uniqueName + fileExtension;
		} else {
			System.out.println(CLASS_NAME.concat("file upload fail"));
			
			return null;
		}

	}
	
}
