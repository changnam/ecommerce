package com.honsoft.ecommerce.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
@PrimaryKeyJoinColumn(name = "product_id", referencedColumnName = "id")
public class Book extends Product {

	@Column(length = 100)
	private String author;

	@Column(length = 50)
	private String isbn;

	@Column(length = 100)
	private String publisher;
}