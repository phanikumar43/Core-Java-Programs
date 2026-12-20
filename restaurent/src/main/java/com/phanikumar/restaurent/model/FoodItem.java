package com.phanikumar.restaurent.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "fooditem76")
public class FoodItem {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	String item_name;
	double item_price;
	Integer quantity;
	
	@JoinColumn(name="restaurent_id", referencedColumnName="id")
	@ManyToOne
	Restaurent restaurent;
}
