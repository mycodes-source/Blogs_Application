package com.sunbeam.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "blogs")

public class Blogs {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id")
	private int id;
	private String title;
	private String contents;
	private LocalDateTime created_time;
	
	@ManyToOne
	@JoinColumn(name = "Id", nullable = false)  
	private User user;

	@ManyToOne
	@JoinColumn(name = "Id", nullable = false)  
	private Categories categories;
}
