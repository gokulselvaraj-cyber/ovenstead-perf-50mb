package com.ovenstead.disputes.jobs4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Dispute(
    val id: String,
    val riskBand: String?,
    val externalId: String?,
    val productCode: String?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val priority: Int?,
    val region: String?,
    val reasonCode: String?,
    val term: Int?,
    val score: Int?,
    val effectiveDate: LocalDate?,
    val reference: String?,
    val note: String?,
    val customerId: String?,
    val createdAt: Instant?,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
    val status: String?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val limitAmount: BigDecimal?,
    val approvedBy: String?,
    val accountId: String?,
    val active: Boolean?,
    val branchCode: String?,
    val channel: String?,
    val expiryDate: LocalDate?,
    val currency: String?,
)
