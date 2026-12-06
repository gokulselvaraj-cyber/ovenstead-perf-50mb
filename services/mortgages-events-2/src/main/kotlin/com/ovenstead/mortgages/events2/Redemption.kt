package com.ovenstead.mortgages.events2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Redemption(
    val id: String,
    val active: Boolean?,
    val limitAmount: BigDecimal?,
    val externalId: String?,
    val channel: String?,
    val score: Int?,
    val status: String?,
    val attempts: Int?,
    val ratePercent: BigDecimal?,
    val approvedBy: String?,
    val riskBand: String?,
    val createdAt: Instant?,
    val productCode: String?,
    val note: String?,
    val currency: String?,
    val region: String?,
    val updatedAt: Instant?,
    val reasonCode: String?,
    val customerId: String?,
    val dueDate: LocalDate?,
    val expiryDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val accountId: String?,
    val reference: String?,
    val amount: BigDecimal?,
    val branchCode: String?,
    val term: Int?,
    val priority: Int?,
    val effectiveDate: LocalDate?,
)
