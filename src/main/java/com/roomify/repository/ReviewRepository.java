package com.roomify.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.roomify.entity.ReviewEntity;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {

	ReviewEntity findByUserIdAndHotelId(Long userId, Long hotelId);

	List<ReviewEntity> findByHotelId(Long hotelId);
	
	@Query("SELECT AVG(r.rating) FROM ReviewEntity r WHERE r.hotelId = :hotelId")
	Double findAverageRating(Long hotelId);

	@Query("SELECT COUNT(r) FROM ReviewEntity r WHERE r.hotelId = :hotelId")
	Long countReviews(Long hotelId);

}
