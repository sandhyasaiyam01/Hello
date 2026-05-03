package com.example.nit;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Co {
	@GetMapping("/home")
	public String HomeMan()
	{
		return"Home";
	}

}
