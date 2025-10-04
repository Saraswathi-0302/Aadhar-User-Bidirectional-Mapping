package com.jspiders.BiDirectionalMapping.dto;




//import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity(name="User")
public class User 
{
	@Id
	//@Column(name="uId")
	private int userId;
	//@Column(name="uName")
	private String userName;
	//@Column(name="uemail")
	private String email;
	//@Column(name="uContact")
	private long contact;
	
	@OneToOne
	private Aadhar aadhar;

	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public Aadhar getAadhar() {
		return aadhar;
	}
	public void setAadhar(Aadhar aadhar) {
		this.aadhar = aadhar;
	}


}


