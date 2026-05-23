package com.roomify.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.roomify.dto.ReviewDto;
import com.roomify.response.ReviewResponse;
import com.roomify.service.ReviewService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequiredArgsConstructor
@RequestMapping("/review")
public class ReviewController {

	
	private final ReviewService reviewService;
	
	
	@PostMapping("/addReview")
	public void addReview(@RequestBody ReviewDto reviewDto,HttpServletRequest request) {
		String authHeader = request.getHeader("Authorization");
	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        throw new RuntimeException("Invalid token");
	    }

	    String token = authHeader.substring(7);
		System.out.println(reviewDto);
		System.out.println(token);
		reviewService.addReview(reviewDto,token);
	}
	
	@GetMapping("/getAllReview/{hotelId}")
	public List<ReviewResponse> getMethodName(@PathVariable Long hotelId,HttpServletRequest request ) {
		
		String authHeader = request.getHeader("Authorization");
	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        throw new RuntimeException("Invalid token");
	    }

	    String token = authHeader.substring(7);
		return reviewService.getAllReview(hotelId);
	}
	@GetMapping("/getAvgRating/{hotelId}")
	public Double getAvgRating(@PathVariable Long hotelId) {
		return reviewService.getAvgRating(hotelId);
	}
	@GetMapping("/getTotalReviews/{hotelId}")
	public Long getTotalReviews(@PathVariable Long hotelId) {
		return reviewService.getTotalReviews(hotelId);
	}
	
	
	
}
