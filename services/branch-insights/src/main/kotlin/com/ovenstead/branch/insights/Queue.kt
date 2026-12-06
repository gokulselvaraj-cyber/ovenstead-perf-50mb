package com.ovenstead.branch.insights

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Queue(
    val id: String,
    val score: Int?,
    val productCode: String?,
    val riskBand: String?,
    val branchCode: String?,
    val active: Boolean?,
    val feeAmount: BigDecimal?,
    val updatedAt: Instant?,
    val customerId: String?,
    val term: Int?,
    val ratePercent: BigDecimal?,
    val accountId: String?,
    val priority: Int?,
    val expiryDate: LocalDate?,
    val currency: String?,
    val attempts: Int?,
    val externalId: String?,
    val createdAt: Instant?,
    val effectiveDate: LocalDate?,
    val reference: String?,
    val approvedBy: String?,
    val region: String?,
    val note: String?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val channel: String?,
    val status: String?,
    val dueDate: LocalDate?,
    val reasonCode: String?,
)
