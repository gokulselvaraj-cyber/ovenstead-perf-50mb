package com.ovenstead.lending.events3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Arrangement(
    val id: String,
    val active: Boolean?,
    val amount: BigDecimal?,
    val approvedBy: String?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val score: Int?,
    val effectiveDate: LocalDate?,
    val customerId: String?,
    val productCode: String?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val updatedAt: Instant?,
    val createdAt: Instant?,
    val term: Int?,
    val riskBand: String?,
    val channel: String?,
    val branchCode: String?,
    val ratePercent: BigDecimal?,
    val expiryDate: LocalDate?,
    val reasonCode: String?,
    val reference: String?,
    val region: String?,
    val priority: Int?,
    val currency: String?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val status: String?,
    val accountId: String?,
)
