package com.ovenstead.reconciliation.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class ControlTotal(
    val id: String,
    val note: String?,
    val score: Int?,
    val ratePercent: BigDecimal?,
    val productCode: String?,
    val accountId: String?,
    val channel: String?,
    val customerId: String?,
    val updatedAt: Instant?,
    val effectiveDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val active: Boolean?,
    val approvedBy: String?,
    val term: Int?,
    val currency: String?,
    val status: String?,
    val amount: BigDecimal?,
    val reference: String?,
    val priority: Int?,
    val reasonCode: String?,
    val branchCode: String?,
    val region: String?,
    val riskBand: String?,
    val attempts: Int?,
    val expiryDate: LocalDate?,
    val dueDate: LocalDate?,
    val externalId: String?,
    val createdAt: Instant?,
)
