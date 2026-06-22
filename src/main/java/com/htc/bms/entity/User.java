package com.htc.bms.entity;


import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "625365_bms_users")
public class User extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;
	
	@Column(nullable = false,length = 50)
	private String firstName;
	
	@Column(nullable = false,length = 50)
	private String lastName;
	
	@Column(unique = true,nullable = false,length=100)
	private String email;
	
	@Column(nullable = false,length = 255)
	private String password;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)		// User can have multiple Accounts
	private List<Account> accounts;

	@OneToOne(mappedBy = "user",cascade = CascadeType.ALL,orphanRemoval = true)		//	One-to-One with Profile
	private Profile profile;
	
	@OneToMany(mappedBy = "ownerUser")		// User can have multiple Beneficiaries
	private List<Beneficiary> beneficiaries;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name="625365_bmss_user_role",
	joinColumns = @JoinColumn(name="user_Id"),
	inverseJoinColumns = @JoinColumn(name="role_Id"))
	private Set<Role> roles;
	
	@OneToMany(mappedBy = "user")
	private List<Loan> loans;

	@OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
	private List<Token> tokens;
	
	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<Account> getAccounts() {
		return accounts;
	}

	public void setAccounts(List<Account> accounts) {
		this.accounts = accounts;
	}

	public Profile getProfile() {
		return profile;
	}

	public void setProfile(Profile profile) {
		this.profile = profile;
	}

	public List<Beneficiary> getBeneficiaries() {
		return beneficiaries;
	}

	public void setBeneficiaries(List<Beneficiary> beneficiaries) {
		this.beneficiaries = beneficiaries;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}

	public User(long userId, String firstName, String lastName, String email, String password, List<Account> accounts,
			Profile profile, List<Beneficiary> beneficiaries, Set<Role> roles) {
		super();
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.accounts = accounts;
		this.profile = profile;
		this.beneficiaries = beneficiaries;
		this.roles = roles;
	}

	public User() {
		super();
	}
}
