package com.ovenstead.disputes.jobs4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Refund(
    val id: String,
    val status: String?,
    val reference: String?,
    val limitAmount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val productCode: String?,
    val region: String?,
    val channel: String?,
    val priority: Int?,
    val updatedAt: Instant?,
    val riskBand: String?,
    val approvedBy: String?,
    val accountId: String?,
    val reasonCode: String?,
    val amount: BigDecimal?,
    val customerId: String?,
    val externalId: String?,
    val branchCode: String?,
    val attempts: Int?,
    val note: String?,
    val expiryDate: LocalDate?,
    val score: Int?,
    val term: Int?,
    val active: Boolean?,
    val feeAmount: BigDecimal?,
    val createdAt: Instant?,
    val currency: String?,
    val effectiveDate: LocalDate?,
)
