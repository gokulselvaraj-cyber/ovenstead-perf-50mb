package com.ovenstead.branch.insights

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Appointment(
    val id: String,
    val channel: String?,
    val score: Int?,
    val feeAmount: BigDecimal?,
    val attempts: Int?,
    val region: String?,
    val active: Boolean?,
    val reasonCode: String?,
    val limitAmount: BigDecimal?,
    val term: Int?,
    val dueDate: LocalDate?,
    val priority: Int?,
    val branchCode: String?,
    val riskBand: String?,
    val updatedAt: Instant?,
    val note: String?,
    val currency: String?,
    val approvedBy: String?,
    val reference: String?,
    val externalId: String?,
    val amount: BigDecimal?,
    val effectiveDate: LocalDate?,
    val accountId: String?,
    val ratePercent: BigDecimal?,
    val productCode: String?,
    val createdAt: Instant?,
    val status: String?,
    val expiryDate: LocalDate?,
    val customerId: String?,
)
