package com.ovenstead.documents.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Signature(
    val id: String,
    val dueDate: LocalDate?,
    val reference: String?,
    val channel: String?,
    val updatedAt: Instant?,
    val accountId: String?,
    val amount: BigDecimal?,
    val currency: String?,
    val effectiveDate: LocalDate?,
    val priority: Int?,
    val approvedBy: String?,
    val score: Int?,
    val expiryDate: LocalDate?,
    val riskBand: String?,
    val term: Int?,
    val productCode: String?,
    val feeAmount: BigDecimal?,
    val active: Boolean?,
    val note: String?,
    val externalId: String?,
    val createdAt: Instant?,
    val limitAmount: BigDecimal?,
    val customerId: String?,
    val branchCode: String?,
    val reasonCode: String?,
    val region: String?,
    val ratePercent: BigDecimal?,
    val attempts: Int?,
    val status: String?,
)
