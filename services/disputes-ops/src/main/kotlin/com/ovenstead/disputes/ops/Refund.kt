package com.ovenstead.disputes.ops

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Refund(
    val id: String,
    val branchCode: String?,
    val channel: String?,
    val reasonCode: String?,
    val term: Int?,
    val attempts: Int?,
    val region: String?,
    val externalId: String?,
    val createdAt: Instant?,
    val dueDate: LocalDate?,
    val currency: String?,
    val active: Boolean?,
    val feeAmount: BigDecimal?,
    val updatedAt: Instant?,
    val status: String?,
    val ratePercent: BigDecimal?,
    val customerId: String?,
    val priority: Int?,
    val effectiveDate: LocalDate?,
    val amount: BigDecimal?,
    val note: String?,
    val accountId: String?,
    val limitAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val reference: String?,
    val approvedBy: String?,
    val score: Int?,
    val riskBand: String?,
)
