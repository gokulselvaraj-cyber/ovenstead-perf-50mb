package com.ovenstead.disputes.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Evidence(
    val id: String,
    val expiryDate: LocalDate?,
    val region: String?,
    val branchCode: String?,
    val reference: String?,
    val channel: String?,
    val amount: BigDecimal?,
    val active: Boolean?,
    val accountId: String?,
    val status: String?,
    val attempts: Int?,
    val dueDate: LocalDate?,
    val currency: String?,
    val limitAmount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val reasonCode: String?,
    val term: Int?,
    val externalId: String?,
    val createdAt: Instant?,
    val score: Int?,
    val updatedAt: Instant?,
    val approvedBy: String?,
    val productCode: String?,
    val effectiveDate: LocalDate?,
    val priority: Int?,
    val ratePercent: BigDecimal?,
    val customerId: String?,
    val note: String?,
    val riskBand: String?,
)
