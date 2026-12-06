package com.ovenstead.cards.ops4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class CardLimit(
    val id: String,
    val reference: String?,
    val amount: BigDecimal?,
    val dueDate: LocalDate?,
    val note: String?,
    val priority: Int?,
    val term: Int?,
    val customerId: String?,
    val score: Int?,
    val externalId: String?,
    val ratePercent: BigDecimal?,
    val approvedBy: String?,
    val productCode: String?,
    val region: String?,
    val effectiveDate: LocalDate?,
    val expiryDate: LocalDate?,
    val channel: String?,
    val riskBand: String?,
    val currency: String?,
    val branchCode: String?,
    val attempts: Int?,
    val accountId: String?,
    val createdAt: Instant?,
    val feeAmount: BigDecimal?,
    val reasonCode: String?,
    val updatedAt: Instant?,
    val active: Boolean?,
    val limitAmount: BigDecimal?,
    val status: String?,
)
