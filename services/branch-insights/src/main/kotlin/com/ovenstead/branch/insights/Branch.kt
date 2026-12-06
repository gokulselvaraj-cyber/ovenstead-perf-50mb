package com.ovenstead.branch.insights

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Branch(
    val id: String,
    val updatedAt: Instant?,
    val currency: String?,
    val branchCode: String?,
    val reference: String?,
    val customerId: String?,
    val attempts: Int?,
    val note: String?,
    val amount: BigDecimal?,
    val score: Int?,
    val approvedBy: String?,
    val term: Int?,
    val region: String?,
    val active: Boolean?,
    val reasonCode: String?,
    val riskBand: String?,
    val priority: Int?,
    val channel: String?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val effectiveDate: LocalDate?,
    val createdAt: Instant?,
    val expiryDate: LocalDate?,
    val accountId: String?,
    val feeAmount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val limitAmount: BigDecimal?,
    val status: String?,
    val externalId: String?,
)
