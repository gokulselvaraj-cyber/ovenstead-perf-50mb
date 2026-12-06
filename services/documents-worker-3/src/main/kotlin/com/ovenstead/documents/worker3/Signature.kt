package com.ovenstead.documents.worker3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Signature(
    val id: String,
    val attempts: Int?,
    val currency: String?,
    val riskBand: String?,
    val branchCode: String?,
    val term: Int?,
    val amount: BigDecimal?,
    val status: String?,
    val reference: String?,
    val createdAt: Instant?,
    val reasonCode: String?,
    val updatedAt: Instant?,
    val score: Int?,
    val productCode: String?,
    val customerId: String?,
    val approvedBy: String?,
    val limitAmount: BigDecimal?,
    val externalId: String?,
    val accountId: String?,
    val feeAmount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val region: String?,
    val dueDate: LocalDate?,
    val note: String?,
    val channel: String?,
    val active: Boolean?,
    val effectiveDate: LocalDate?,
    val expiryDate: LocalDate?,
    val priority: Int?,
)
