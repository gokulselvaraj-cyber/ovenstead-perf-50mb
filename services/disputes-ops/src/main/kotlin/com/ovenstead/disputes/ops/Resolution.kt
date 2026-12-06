package com.ovenstead.disputes.ops

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Resolution(
    val id: String,
    val channel: String?,
    val reference: String?,
    val expiryDate: LocalDate?,
    val riskBand: String?,
    val term: Int?,
    val branchCode: String?,
    val priority: Int?,
    val ratePercent: BigDecimal?,
    val productCode: String?,
    val note: String?,
    val effectiveDate: LocalDate?,
    val externalId: String?,
    val status: String?,
    val customerId: String?,
    val feeAmount: BigDecimal?,
    val reasonCode: String?,
    val accountId: String?,
    val score: Int?,
    val updatedAt: Instant?,
    val currency: String?,
    val amount: BigDecimal?,
    val limitAmount: BigDecimal?,
    val active: Boolean?,
    val attempts: Int?,
    val region: String?,
    val approvedBy: String?,
    val createdAt: Instant?,
    val dueDate: LocalDate?,
)
