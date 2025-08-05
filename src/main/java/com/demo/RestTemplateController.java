package com.demo;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {

	@Autowired
	RestTemplate rt;

	@GetMapping(value = "/Hello50")
	public String template() {

		String url = "http://localhost:6060/login?a=Yuva@2002&b=Kumar@2002";

		ResponseEntity<String> s = rt.exchange(url, HttpMethod.GET, null, String.class);
		String a = s.getBody();

		return a;
	}

	@GetMapping(value = "/number1/{a}/{b}")
	public String template1(@PathVariable int a, @PathVariable int b) {

		String url = "http://localhost:6060/max/" + a + "/" + b;

		ResponseEntity<String> s = rt.exchange(url, HttpMethod.GET, null, String.class);
		String j = s.getBody();

		return j;
	}

	@GetMapping(value = "/number1/{a}")
	public String template2(@PathVariable int a, @RequestParam int b) {

		String url = "http://localhost:6060/max2/" + a + "?b=" + b;

		ResponseEntity<String> s = rt.exchange(url, HttpMethod.GET, null, String.class);
		String j = s.getBody();

		return j;
	}

	@GetMapping(value = "/number2/{a}")
	public String template2(@PathVariable int a, @RequestParam int b, @RequestParam int c) {
		String url = "http://localhost:6060/max2/" + a + "?b=" + b + "&c=" + c;
		ResponseEntity<String> s = rt.exchange(url, HttpMethod.GET, null, String.class);
		return s.getBody();
	}

	@GetMapping(value = "/getAll")
	public List<PojoMobile> getAll1() {
		String url = "http://localhost:8080/mobile/getAllMobiles";

		ResponseEntity<List<PojoMobile>> response = rt.exchange(url, HttpMethod.GET, null,
				new ParameterizedTypeReference<List<PojoMobile>>() {
				});

		return response.getBody();
	}

	@GetMapping(value = "/maxmam")
	public PojoMobile getMaxMobile() {

		List<PojoMobile> response = rt.exchange("http://localhost:8080/mobile/getAllMobiles", HttpMethod.GET, null,new ParameterizedTypeReference<List<PojoMobile>>() {}).getBody();

		return response.stream().max(Comparator.comparing(PojoMobile::getPrice)).get();
	}
	
	@GetMapping(value = "/brand")
	public List<String> getBrand() {
		List<PojoMobile> yuva=rt.exchange("http://localhost:8080/mobile/getAllMobiles", HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoMobile>>() {}).getBody();
		return yuva.stream().map(x->x.getName()).collect(Collectors.toList());
	}
	
}
