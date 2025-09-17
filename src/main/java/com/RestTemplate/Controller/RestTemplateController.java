package com.RestTemplate.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;
	@GetMapping(value = "/getHello")   // use(GET) postman = http://localhost:8181/getHello
	public String RestHello() {
		String url = "http://localhost:8080/get";
		ResponseEntity <String> x = rt.exchange(url,HttpMethod.GET,null,String.class);
		String a = x.getBody();
		return a;
	}
	@GetMapping(value = "/getHelloName")   // use(GET) postman = http://localhost:8181/getHelloName
	public String Rest() {
		String url = "http://localhost:8080/getName/Muthu";
		ResponseEntity <String> x = rt.exchange(url,HttpMethod.GET,null,String.class);
		String a = x.getBody();
		return a;
	}
	
	@GetMapping(value = "/RestLogin")   // use(GET) postman = http://localhost:8181/RestLogin
	public String Hello() {
		//String url = "http://localhost:8080/getlogin";
		ResponseEntity <String> x = rt.exchange("http://localhost:8080/getlogin?username=OneSoft&password=9040",HttpMethod.GET,null,String.class);
		String a = x.getBody();
		return a;
	}
	
	@GetMapping(value = "/RestMax")   // use(GET) postman = http://localhost:8181/RestMax
	public String RestMax() {
		//String url = "http://localhost:8080/getlogin";
		ResponseEntity <String> x = rt.exchange("http://localhost:8080/getMax/1500/2000",HttpMethod.GET,null,String.class);
		String a = x.getBody();
		return a;
	}
	
	@GetMapping(value = "/RestListMax")   // use(GET) postman = http://localhost:8181/RestListMax
	public String RestEmpList() {
		//String url = "http://localhost:8080/getlogin";
		ResponseEntity  <String> x = rt.exchange("http://localhost:8080/getEmpListMax?a=1,2,3,4,15,15,6,7",HttpMethod.GET,null,String.class);
		String a = x.getBody();
		return a;
	}
	//Pojo Class Method
	
	@GetMapping(value = "/PojoList")   // use(GET) postman = http://localhost:8181/PojoList
	public List <PojoMobile>  PojoList() {
		String url = "http://localhost:8787/mob/api/getValue";
		ResponseEntity <List<PojoMobile>> x = rt.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoMobile>>(){});
		List <PojoMobile>  a = x.getBody();
		return a;
	}
	
}
