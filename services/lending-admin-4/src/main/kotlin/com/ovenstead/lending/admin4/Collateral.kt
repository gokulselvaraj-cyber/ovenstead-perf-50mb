package com.ovenstead.lending.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Collateral(
    val id: String,
    val status: String?,
    val amount: BigDecimal?,
    val reasonCode: String?,
    val effectiveDate: LocalDate?,
    val priority: Int?,
    val productCode: String?,
    val attempts: Int?,
    val dueDate: LocalDate?,
    val customerId: String?,
    val active: Boolean?,
    val expiryDate: LocalDate?,
    val branchCode: String?,
    val term: Int?,
    val score: Int?,
    val channel: String?,
    val accountId: String?,
    val createdAt: Instant?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val ratePercent: BigDecimal?,
    val externalId: String?,
    val riskBand: String?,
    val currency: String?,
    val updatedAt: Instant?,
    val approvedBy: String?,
    val region: String?,
    val reference: String?,
    val feeAmount: BigDecimal?,
)
