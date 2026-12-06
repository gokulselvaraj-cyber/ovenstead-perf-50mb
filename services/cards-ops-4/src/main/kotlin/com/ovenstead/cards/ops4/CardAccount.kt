package com.ovenstead.cards.ops4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class CardAccount(
    val id: String,
    val priority: Int?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val customerId: String?,
    val reasonCode: String?,
    val ratePercent: BigDecimal?,
    val currency: String?,
    val riskBand: String?,
    val amount: BigDecimal?,
    val reference: String?,
    val expiryDate: LocalDate?,
    val effectiveDate: LocalDate?,
    val term: Int?,
    val channel: String?,
    val note: String?,
    val updatedAt: Instant?,
    val approvedBy: String?,
    val region: String?,
    val branchCode: String?,
    val attempts: Int?,
    val externalId: String?,
    val status: String?,
    val limitAmount: BigDecimal?,
    val createdAt: Instant?,
    val accountId: String?,
    val productCode: String?,
    val score: Int?,
)
