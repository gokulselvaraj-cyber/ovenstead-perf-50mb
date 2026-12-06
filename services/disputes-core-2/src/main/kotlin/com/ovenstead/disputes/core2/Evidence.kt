package com.ovenstead.disputes.core2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Evidence(
    val id: String,
    val riskBand: String?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val term: Int?,
    val priority: Int?,
    val note: String?,
    val dueDate: LocalDate?,
    val accountId: String?,
    val active: Boolean?,
    val amount: BigDecimal?,
    val region: String?,
    val ratePercent: BigDecimal?,
    val createdAt: Instant?,
    val branchCode: String?,
    val externalId: String?,
    val currency: String?,
    val approvedBy: String?,
    val updatedAt: Instant?,
    val customerId: String?,
    val productCode: String?,
    val channel: String?,
    val reasonCode: String?,
    val expiryDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val reference: String?,
    val effectiveDate: LocalDate?,
    val score: Int?,
    val status: String?,
)
