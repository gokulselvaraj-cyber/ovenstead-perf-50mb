package com.ovenstead.pricing.api

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Bundle(
    val id: String,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val customerId: String?,
    val externalId: String?,
    val approvedBy: String?,
    val productCode: String?,
    val region: String?,
    val riskBand: String?,
    val score: Int?,
    val active: Boolean?,
    val reasonCode: String?,
    val updatedAt: Instant?,
    val createdAt: Instant?,
    val note: String?,
    val term: Int?,
    val amount: BigDecimal?,
    val dueDate: LocalDate?,
    val branchCode: String?,
    val feeAmount: BigDecimal?,
    val reference: String?,
    val ratePercent: BigDecimal?,
    val currency: String?,
    val limitAmount: BigDecimal?,
    val accountId: String?,
    val status: String?,
    val effectiveDate: LocalDate?,
    val channel: String?,
    val attempts: Int?,
)
