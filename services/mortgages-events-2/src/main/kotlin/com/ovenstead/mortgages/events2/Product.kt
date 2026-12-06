package com.ovenstead.mortgages.events2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Product(
    val id: String,
    val active: Boolean?,
    val channel: String?,
    val limitAmount: BigDecimal?,
    val createdAt: Instant?,
    val attempts: Int?,
    val currency: String?,
    val dueDate: LocalDate?,
    val term: Int?,
    val feeAmount: BigDecimal?,
    val priority: Int?,
    val effectiveDate: LocalDate?,
    val accountId: String?,
    val reasonCode: String?,
    val region: String?,
    val expiryDate: LocalDate?,
    val updatedAt: Instant?,
    val ratePercent: BigDecimal?,
    val branchCode: String?,
    val score: Int?,
    val productCode: String?,
    val customerId: String?,
    val reference: String?,
    val note: String?,
    val status: String?,
    val externalId: String?,
    val amount: BigDecimal?,
    val approvedBy: String?,
    val riskBand: String?,
)
