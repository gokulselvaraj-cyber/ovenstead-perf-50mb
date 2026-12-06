package com.ovenstead.payroll.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Deduction(
    val id: String,
    val active: Boolean?,
    val ratePercent: BigDecimal?,
    val effectiveDate: LocalDate?,
    val reasonCode: String?,
    val branchCode: String?,
    val createdAt: Instant?,
    val channel: String?,
    val riskBand: String?,
    val score: Int?,
    val expiryDate: LocalDate?,
    val region: String?,
    val term: Int?,
    val status: String?,
    val note: String?,
    val attempts: Int?,
    val productCode: String?,
    val customerId: String?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val updatedAt: Instant?,
    val currency: String?,
    val approvedBy: String?,
    val priority: Int?,
    val feeAmount: BigDecimal?,
    val accountId: String?,
    val dueDate: LocalDate?,
    val reference: String?,
    val externalId: String?,
)
