package com.htc.bms.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "625365_bms_accounts")
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long accountId;

	@Column(nullable = false, unique = true, length = 25)
	private String accountNo;

	@Enumerated(EnumType.STRING)
	private AccountType accountType;

	@Column(nullable = false)
	private Double balance;

	@ManyToOne
	@JsonIgnore
	@JoinColumn(name = "userId")
	private User user;

	@ManyToOne
	@JsonIgnore
	@JoinColumn(name = "branchId")
	private Branch branch;

	@OneToMany(mappedBy = "fromAccount")
	@JsonManagedReference(value = "outgoing")
	private List<Transaction> outgoingTransactions;

	@OneToMany(mappedBy = "toAccount")
	@JsonManagedReference(value = "incoming")
	private List<Transaction> incomingTransactions;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private AccountStatus accountStatus;

}
