package com.ovenstead.payroll.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class PayRun(
    val id: String,
    val ratePercent: BigDecimal?,
    val priority: Int?,
    val externalId: String?,
    val active: Boolean?,
    val productCode: String?,
    val accountId: String?,
    val dueDate: LocalDate?,
    val updatedAt: Instant?,
    val limitAmount: BigDecimal?,
    val customerId: String?,
    val riskBand: String?,
    val currency: String?,
    val reasonCode: String?,
    val region: String?,
    val branchCode: String?,
    val feeAmount: BigDecimal?,
    val approvedBy: String?,
    val expiryDate: LocalDate?,
    val amount: BigDecimal?,
    val createdAt: Instant?,
    val reference: String?,
    val status: String?,
    val channel: String?,
    val effectiveDate: LocalDate?,
    val note: String?,
    val term: Int?,
    val score: Int?,
    val attempts: Int?,
)
