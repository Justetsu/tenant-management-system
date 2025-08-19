package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HMSController {
	
	
	//範本畫面
	@GetMapping(value = "/sample")
	public String showSamplePage() {
		return "sampleView/sample";
	}
	
	
	//轉載到各個畫面
	@GetMapping(value = "/{page}.html")
	public String showPage(@PathVariable String page) {
		
		//作法 : 
		// 1. 先複製 blank.html，然後放在templates/view/資料夾底下
		// 2. 並把檔名改成自己取的 EX : abc.html
		// 3. 把底下switch控制閥新增自己的case / return, 即可跳轉畫面
		// 4. 到index.html裡，註解<!-- /input-group -->的地方將連結標籤
		//    <a href="blank.html"> 改成自己取的頁面名字
		//    例如<a href="abc.html">
		// 5. 頁面自定義區塊，請ctrl+F 搜尋 "<h1>我是更新區塊，請改我這邊</h1>"
		
		switch(page) {
		case "index" :
			return "index";
		case "login" :
			return "view/login";
		case "blank" :
			return "view/blank";
	// 範例
	//  case "abc" :
	//      return "view/abc";
		default: return "index";
		}
	}
}
