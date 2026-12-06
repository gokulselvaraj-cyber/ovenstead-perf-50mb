package com.ovenstead.payroll.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Employer(
    val id: String,
    val region: String?,
    val createdAt: Instant?,
    val dueDate: LocalDate?,
    val productCode: String?,
    val reasonCode: String?,
    val term: Int?,
    val accountId: String?,
    val externalId: String?,
    val note: String?,
    val updatedAt: Instant?,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val ratePercent: BigDecimal?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val currency: String?,
    val approvedBy: String?,
    val attempts: Int?,
    val riskBand: String?,
    val active: Boolean?,
    val score: Int?,
    val customerId: String?,
    val reference: String?,
    val feeAmount: BigDecimal?,
    val status: String?,
    val branchCode: String?,
    val channel: String?,
    val effectiveDate: LocalDate?,
)
