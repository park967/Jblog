package com.ssamz.jblog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RESTController {
	
	@Autowired
	
	//GET:SELECT 조회
	@GetMapping("/jblog")
	public String httpGet() {
		return "GET 요청처리";
	}
	//Post: Insert 넣기 추가
	@PostMapping("/jblog")
	public String httpPost() {
		return "POST 요청처리";
	}
	//Put:Update수정
	@PutMapping("/jblog")
	public String httpPut() {
		return "PUT요청처리";
	}
	//Delete:Drop/delete 삭제
	@DeleteMapping("/jblog")
	public String httpDelect() {
		return "DELETE정리";
	}

	
	@GetMapping("/html2")
	public String html() {
		System.out.println("HTML 파일이 요청됨");
		//return "redirect:hello.html";
		return "테스트 한번";
	}

	
}


