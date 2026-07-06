package com.example.whatsapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.whatsapp.entity.UserSession;

public interface UserSessionRepository extends JpaRepository<UserSession, String>{

	  @Modifying
	    @Query("UPDATE UserSession u SET u.step = 'PROCESSING' WHERE u.waId = :id AND u.step = 'CONFIRM'")
	    int markProcessing(@Param("id") String id);
}
