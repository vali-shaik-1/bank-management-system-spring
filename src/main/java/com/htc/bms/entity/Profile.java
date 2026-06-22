package com.htc.bms.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="625365_bms_profiles")
public class Profile extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long profileId;
	
	@OneToOne
	@JsonIgnore
	@JoinColumn(name ="user_id",nullable = false,unique=true)
	private User user;
	
	@Column(nullable = false, length = 200)
	private String addressLine;
	
    @Column(length = 15)
	private String phoneNumber;
	
	private LocalDate dob;
	
	@Column(length = 100)
	private String occupation;

	@Column(unique = true, length = 10)
	private String panNumber;

	@Enumerated(EnumType.STRING)
	private Gender gender;
	
    @Column(nullable = false, length = 50)
    private String city;

    @Column(nullable = false, length = 50)
    private String state;

    @Column(nullable = false, length = 50)
    private String country;
    
    @Column(nullable = false, length = 6)
    private String postalCode;
    
    private Boolean kycVerified = false;

	public Profile() {
		super();
	}

	public Profile(Long profileId, User user, String addressLine, String phoneNumber, LocalDate dob, String occupation,
			String panNumber, Gender gender, String city, String state, String country, String postalCode,
			Boolean kycVerified) {
		super();
		this.profileId = profileId;
		this.user = user;
		this.addressLine = addressLine;
		this.phoneNumber = phoneNumber;
		this.dob = dob;
		this.occupation = occupation;
		this.panNumber = panNumber;
		this.gender = gender;
		this.city = city;
		this.state = state;
		this.country = country;
		this.postalCode = postalCode;
		this.kycVerified = kycVerified;
	}

	public Long getProfileId() {
		return profileId;
	}

	public void setProfileId(Long profileId) {
		this.profileId = profileId;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getAddressLine() {
		return addressLine;
	}

	public void setAddressLine(String addressLine) {
		this.addressLine = addressLine;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public Boolean getKycVerified() {
		return kycVerified;
	}

	public void setKycVerified(Boolean kycVerified) {
		this.kycVerified = kycVerified;
	}

	
}
