package com.ovenstead.pricing.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Bundle(
    val id: String,
    val dueDate: LocalDate?,
    val updatedAt: Instant?,
    val score: Int?,
    val accountId: String?,
    val effectiveDate: LocalDate?,
    val reference: String?,
    val ratePercent: BigDecimal?,
    val currency: String?,
    val feeAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val createdAt: Instant?,
    val priority: Int?,
    val riskBand: String?,
    val customerId: String?,
    val approvedBy: String?,
    val productCode: String?,
    val term: Int?,
    val region: String?,
    val branchCode: String?,
    val note: String?,
    val status: String?,
    val attempts: Int?,
    val limitAmount: BigDecimal?,
    val reasonCode: String?,
    val amount: BigDecimal?,
    val active: Boolean?,
    val externalId: String?,
    val channel: String?,
)
