package com.ovenstead.savings.store

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Deposit(
    val id: String,
    val status: String?,
    val reference: String?,
    val dueDate: LocalDate?,
    val reasonCode: String?,
    val productCode: String?,
    val term: Int?,
    val active: Boolean?,
    val createdAt: Instant?,
    val branchCode: String?,
    val note: String?,
    val ratePercent: BigDecimal?,
    val expiryDate: LocalDate?,
    val updatedAt: Instant?,
    val approvedBy: String?,
    val channel: String?,
    val limitAmount: BigDecimal?,
    val currency: String?,
    val feeAmount: BigDecimal?,
    val score: Int?,
    val customerId: String?,
    val riskBand: String?,
    val amount: BigDecimal?,
    val externalId: String?,
    val region: String?,
    val attempts: Int?,
    val priority: Int?,
    val effectiveDate: LocalDate?,
    val accountId: String?,
)
