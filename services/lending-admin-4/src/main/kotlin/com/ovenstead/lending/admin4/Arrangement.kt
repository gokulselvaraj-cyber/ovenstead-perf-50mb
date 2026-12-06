package com.ovenstead.lending.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Arrangement(
    val id: String,
    val feeAmount: BigDecimal?,
    val channel: String?,
    val ratePercent: BigDecimal?,
    val term: Int?,
    val accountId: String?,
    val reference: String?,
    val createdAt: Instant?,
    val active: Boolean?,
    val effectiveDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val status: String?,
    val approvedBy: String?,
    val note: String?,
    val dueDate: LocalDate?,
    val riskBand: String?,
    val region: String?,
    val customerId: String?,
    val priority: Int?,
    val currency: String?,
    val attempts: Int?,
    val reasonCode: String?,
    val branchCode: String?,
    val externalId: String?,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val score: Int?,
    val updatedAt: Instant?,
)
