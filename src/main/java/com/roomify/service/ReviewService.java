package com.roomify.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.roomify.config.JwtUtil;
import com.roomify.dto.ReviewDto;
import com.roomify.entity.ReviewEntity;
import com.roomify.repository.ReviewRepository;
import com.roomify.response.ReviewResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewService {
	
	private final JwtUtil jwtUtil;
	private final ReviewRepository reviewRepository;
	
	public void addReview(ReviewDto reviewDto, String token) {
		
		Long userId=jwtUtil.extractId(token);
		
		if (reviewDto.getRating() < 1 || reviewDto.getRating() > 5) {
		    throw new RuntimeException("Invalid Rating");
		}
		
		ReviewEntity reviewEntity=reviewRepository.findByUserIdAndHotelId(userId,reviewDto.getHotelId());
		
		if(reviewEntity!=null) {
			reviewEntity.setRating(reviewDto.getRating());
			reviewEntity.setComment(reviewDto.getComment());
			reviewEntity.setCreatedAt(LocalDateTime.now());
			reviewRepository.save(reviewEntity);
		}else {
		
		
		 reviewEntity=ReviewEntity.builder()
					.hotelId(reviewDto.getHotelId())
					.userId(userId)
					.rating(reviewDto.getRating())
					.comment(reviewDto.getComment())
					.userName(reviewDto.getUserName())
					.createdAt(LocalDateTime.now())
					.build();
		
		reviewRepository.save(reviewEntity);
		}
	}

	public List<ReviewResponse> getAllReview(Long hotelId) {
		List<ReviewEntity> reviewEntities=reviewRepository.findByHotelId(hotelId);
		
	List<ReviewResponse>  reviewResponses=	reviewEntities.stream()
		.map(review->{
			return ReviewResponse.builder()
					.userName(review.getUserName())
					.rating(review.getRating())
					.comment(review.getComment())
					.build();
			
		}).toList();
		
		return reviewResponses;
	}

	public Double getAvgRating(Long hotelId) {
		 Double avg = reviewRepository.findAverageRating(hotelId);
		    return avg != null ? Math.round(avg * 10.0) / 10.0 : 0.0;
	}

	public Long getTotalReviews(Long hotelId) {
		
		return reviewRepository.countReviews(hotelId);
	}


}
