package com.jspiders.BiDirectionalMapping.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity(name="Aadhar")

public class Aadhar
{
	@Id
	@Column(name="Aadhar Id")
	private int adharid;
	@Column(name="Aadhar No")
	private long adharnumber;
	@Column(name="Name")
	private String name;
	@Column(name="Address")
	private String address;
	@OneToOne(mappedBy="aadhar")
	private User user;


	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public int getAdharid() {
		return adharid;
	}
	public void setAdharid(int adharid) {
		this.adharid = adharid;
	}
	public long getAdharnumber() {
		return adharnumber;
	}
	public void setAdharnumber(long adharnumber) {
		this.adharnumber = adharnumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

}
