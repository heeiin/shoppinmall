package com.example.demo.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // == 이 클래스는 DB 테이블과 연결
@Table(name = "member") // == 테이블 이름은 member
public class Member {
	
	@Id // == PK
	@GeneratedValue(strategy = GenerationType.IDENTITY) // == AUTO_INCREMENT (자동증가)
	private Long id; // == SQL의 BIGINT
	
	@Column(name = "account_id", nullable = false, unique = true)
	private String accountId;  // 아이디
	
	@Column(name = "password", nullable = false)
	private String password;  // 비밀번호
	
	@Column(name = "name", nullable = false)
	private String name;  // 이름

	@Column(name = "birth", nullable = false)
	private LocalDate birth;  // 생일
	
	@Column(name = "email", nullable = false, unique = true)
	private String email; // 이메일
	
	@Column(name = "role", nullable = false)
	private String role = "USER"; // 권한
	
	@Column(name = "created_at", nullable = false, updatable = false)
	@CreationTimestamp
	private LocalDateTime createdAt; // 회원가입 시간

	
	
	
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getBirth() {
		return birth;
	}

	public void setBirth(LocalDate birth) {
		this.birth = birth;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	/*
	CREATE TABLE member (
    	id BIGINT AUTO_INCREMENT PRIMARY KEY,
    	account_id VARCHAR(20) NOT NULL UNIQUE,
    	password VARCHAR(255) NOT NULL,
    	name VARCHAR(50) NOT NULL,
    	birth DATE NOT NULL,
    	email VARCHAR(100) NOT NULL UNIQUE,
    	role VARCHAR(20) NOT NULL DEFAULT 'USER',
    	created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
	);
	*/
	
}
