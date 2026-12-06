package com.ovenstead.disputes.core2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Dispute(
    val id: String,
    val region: String?,
    val priority: Int?,
    val status: String?,
    val active: Boolean?,
    val customerId: String?,
    val reference: String?,
    val branchCode: String?,
    val ratePercent: BigDecimal?,
    val feeAmount: BigDecimal?,
    val score: Int?,
    val productCode: String?,
    val effectiveDate: LocalDate?,
    val amount: BigDecimal?,
    val approvedBy: String?,
    val limitAmount: BigDecimal?,
    val currency: String?,
    val note: String?,
    val updatedAt: Instant?,
    val attempts: Int?,
    val createdAt: Instant?,
    val riskBand: String?,
    val dueDate: LocalDate?,
    val expiryDate: LocalDate?,
    val externalId: String?,
    val channel: String?,
    val accountId: String?,
    val reasonCode: String?,
    val term: Int?,
)
