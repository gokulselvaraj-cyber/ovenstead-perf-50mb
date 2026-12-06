package com.ovenstead.disputes.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Refund(
    val id: String,
    val attempts: Int?,
    val branchCode: String?,
    val amount: BigDecimal?,
    val limitAmount: BigDecimal?,
    val riskBand: String?,
    val score: Int?,
    val region: String?,
    val priority: Int?,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val externalId: String?,
    val expiryDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val note: String?,
    val channel: String?,
    val approvedBy: String?,
    val accountId: String?,
    val currency: String?,
    val customerId: String?,
    val term: Int?,
    val reasonCode: String?,
    val productCode: String?,
    val reference: String?,
    val dueDate: LocalDate?,
    val updatedAt: Instant?,
    val active: Boolean?,
    val status: String?,
    val effectiveDate: LocalDate?,
)
