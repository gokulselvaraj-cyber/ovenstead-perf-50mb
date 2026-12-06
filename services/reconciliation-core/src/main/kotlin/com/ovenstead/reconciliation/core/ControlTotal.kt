package com.ovenstead.reconciliation.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class ControlTotal(
    val id: String,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val currency: String?,
    val priority: Int?,
    val createdAt: Instant?,
    val branchCode: String?,
    val note: String?,
    val status: String?,
    val reference: String?,
    val reasonCode: String?,
    val region: String?,
    val attempts: Int?,
    val externalId: String?,
    val term: Int?,
    val customerId: String?,
    val ratePercent: BigDecimal?,
    val feeAmount: BigDecimal?,
    val score: Int?,
    val channel: String?,
    val active: Boolean?,
    val amount: BigDecimal?,
    val accountId: String?,
    val effectiveDate: LocalDate?,
    val updatedAt: Instant?,
    val approvedBy: String?,
    val limitAmount: BigDecimal?,
    val riskBand: String?,
)
