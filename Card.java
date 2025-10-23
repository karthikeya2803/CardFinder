package com.card.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Card {
    @Id
   
	private long cardnumber;
	@Column
    private String name;
	@Column
	private String email;
	@Column
	private long phonenumber;
	public long getCardnumber() {
		return cardnumber;
	}
	public void setCardnumber(long cardnumber) {
		this.cardnumber = cardnumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	@Override
	public String toString() {
		return "Card [cardnumber=" + cardnumber + ", name=" + name + ", email=" + email + ", phonenumber=" + phonenumber
				+ "]";
	}
	public Card() {
		super();
	}
	public Card(long cardnumber, String name, String email, long phonenumber) {
		super();
		this.cardnumber = cardnumber;
		this.name = name;
		this.email = email;
		this.phonenumber = phonenumber;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(long phonenumber) {
		this.phonenumber = phonenumber;
	}
	
}
