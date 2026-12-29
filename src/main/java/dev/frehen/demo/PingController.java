package dev.frehen.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ping")
public class PingController {

	@GetMapping(produces = "text/plain")
	public String ping() {
		return "pong";
	}

}
