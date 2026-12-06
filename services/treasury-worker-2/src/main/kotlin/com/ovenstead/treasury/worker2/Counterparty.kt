package com.ovenstead.treasury.worker2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Counterparty(
    val id: String,
    val customerId: String?,
    val effectiveDate: LocalDate?,
    val score: Int?,
    val priority: Int?,
    val term: Int?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val limitAmount: BigDecimal?,
    val attempts: Int?,
    val accountId: String?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val region: String?,
    val note: String?,
    val status: String?,
    val riskBand: String?,
    val active: Boolean?,
    val reasonCode: String?,
    val createdAt: Instant?,
    val expiryDate: LocalDate?,
    val channel: String?,
    val reference: String?,
    val currency: String?,
    val externalId: String?,
    val feeAmount: BigDecimal?,
    val amount: BigDecimal?,
    val approvedBy: String?,
)
