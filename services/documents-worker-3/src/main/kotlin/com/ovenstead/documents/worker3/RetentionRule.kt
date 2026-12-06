package com.ovenstead.documents.worker3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class RetentionRule(
    val id: String,
    val effectiveDate: LocalDate?,
    val term: Int?,
    val ratePercent: BigDecimal?,
    val channel: String?,
    val expiryDate: LocalDate?,
    val region: String?,
    val createdAt: Instant?,
    val updatedAt: Instant?,
    val accountId: String?,
    val branchCode: String?,
    val status: String?,
    val active: Boolean?,
    val score: Int?,
    val amount: BigDecimal?,
    val customerId: String?,
    val feeAmount: BigDecimal?,
    val priority: Int?,
    val currency: String?,
    val attempts: Int?,
    val productCode: String?,
    val approvedBy: String?,
    val limitAmount: BigDecimal?,
    val riskBand: String?,
    val reasonCode: String?,
    val note: String?,
    val dueDate: LocalDate?,
    val reference: String?,
    val externalId: String?,
)
