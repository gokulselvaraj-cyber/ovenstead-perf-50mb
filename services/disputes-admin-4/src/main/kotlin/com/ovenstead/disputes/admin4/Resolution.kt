package com.ovenstead.disputes.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Resolution(
    val id: String,
    val customerId: String?,
    val accountId: String?,
    val externalId: String?,
    val currency: String?,
    val reasonCode: String?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val channel: String?,
    val updatedAt: Instant?,
    val region: String?,
    val riskBand: String?,
    val effectiveDate: LocalDate?,
    val dueDate: LocalDate?,
    val term: Int?,
    val score: Int?,
    val priority: Int?,
    val active: Boolean?,
    val status: String?,
    val note: String?,
    val approvedBy: String?,
    val branchCode: String?,
    val attempts: Int?,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val reference: String?,
    val productCode: String?,
)
