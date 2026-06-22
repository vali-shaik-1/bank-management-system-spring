package com.htc.bms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "625365_bms_beneficiaries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Beneficiary extends BaseEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long beneficiaryId;

	// Owner who saved beneficiary
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User ownerUser;

	// Beneficiary Account
	@ManyToOne
	@JoinColumn(name = "beneficiary_account_id", nullable = false)
	private Account beneficiaryAccount;

	@Column(nullable = false, length = 100)
	private String nickName;

	@Column(nullable = false)
	private Boolean active = true;
}