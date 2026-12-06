package com.ovenstead.disputes.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Dispute(
    val id: String,
    val term: Int?,
    val accountId: String?,
    val updatedAt: Instant?,
    val attempts: Int?,
    val limitAmount: BigDecimal?,
    val priority: Int?,
    val customerId: String?,
    val note: String?,
    val currency: String?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val amount: BigDecimal?,
    val region: String?,
    val effectiveDate: LocalDate?,
    val channel: String?,
    val reasonCode: String?,
    val reference: String?,
    val active: Boolean?,
    val ratePercent: BigDecimal?,
    val expiryDate: LocalDate?,
    val externalId: String?,
    val score: Int?,
    val status: String?,
    val branchCode: String?,
    val feeAmount: BigDecimal?,
    val approvedBy: String?,
    val riskBand: String?,
    val createdAt: Instant?,
)
