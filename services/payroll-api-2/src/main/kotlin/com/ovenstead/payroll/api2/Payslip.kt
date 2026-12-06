package com.ovenstead.payroll.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Payslip(
    val id: String,
    val accountId: String?,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val feeAmount: BigDecimal?,
    val updatedAt: Instant?,
    val productCode: String?,
    val status: String?,
    val amount: BigDecimal?,
    val externalId: String?,
    val riskBand: String?,
    val note: String?,
    val reasonCode: String?,
    val active: Boolean?,
    val effectiveDate: LocalDate?,
    val term: Int?,
    val channel: String?,
    val region: String?,
    val branchCode: String?,
    val reference: String?,
    val limitAmount: BigDecimal?,
    val currency: String?,
    val score: Int?,
    val customerId: String?,
    val attempts: Int?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val approvedBy: String?,
    val createdAt: Instant?,
)
