package com.setec.controller;

import java.awt.desktop.SystemEventListener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.setec.entities.Booked;
import com.setec.repos.BookedRepo;
import com.setec.telegrambot.MyTelegramBot;

@Controller
public class MyController {
	// http://localhost:8081/

	@GetMapping({ "/", "/home" })
	public String home(Model mod) {
		Booked booked = new Booked(1, "Khov Bunnvathana", "012714190", "vathana@gmail.com", "01/09/2025", "1:12 AM", 5);

		mod.addAttribute("booked", booked);
		return "index";
	}

	@GetMapping("/about")
	public String about() {
		return "about";
	}

	@GetMapping("/service")
	public String service() {
		return "service";
	}

	@GetMapping("/menu")
	public String menu() {
		return "menu";
	}

	@GetMapping("/reservation")
	public String reservation(Model mod) {
		Booked booked = new Booked(1, "Khov Bunnvathana", "012714190", "vathana@gmail.com", "01/09/2025", "1:12 AM", 5);

		mod.addAttribute("booked", booked);
		return "reservation";
	}

	@GetMapping("/testimonial")
	public String testimonial() {
		return "testimonial";
	}

	@GetMapping("/contact")
	public String contact() {
		return "contact";
	}

	@Autowired
	private BookedRepo bookedRepo;
	
	@Autowired
	private MyTelegramBot bot;

	@PostMapping("/success")
	 public String success(@ModelAttribute Booked booked) {
	     bookedRepo.save(booked);
	     String formattedMessage = String.format(
	    		    "🎉 *New Booking* 🎉\n" +
	    		    "👤 Name: %s\n" +
	    		    "📞 Phone: %s\n" +
	    		    "📧 Email: %s\n" +
	    		    "📅 Date: %s\n" +
	    		    "⏰ Time: %s\n" +
	    		    "👥 Person: %d\n",
	    		    booked.getName(),
	    		    booked.getPhonenumber(),
	    		    booked.getEmail(),
	    		    booked.getDate(),
	    		    booked.getTime(),
	    		    booked.getPerson()
	    		);
	     bot.messageResponse(formattedMessage);

	     return "success";
	 }
}
