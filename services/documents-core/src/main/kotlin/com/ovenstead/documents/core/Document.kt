package com.ovenstead.documents.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Document(
    val id: String,
    val reference: String?,
    val amount: BigDecimal?,
    val currency: String?,
    val updatedAt: Instant?,
    val reasonCode: String?,
    val note: String?,
    val expiryDate: LocalDate?,
    val createdAt: Instant?,
    val priority: Int?,
    val term: Int?,
    val accountId: String?,
    val channel: String?,
    val branchCode: String?,
    val dueDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val region: String?,
    val status: String?,
    val approvedBy: String?,
    val feeAmount: BigDecimal?,
    val externalId: String?,
    val riskBand: String?,
    val effectiveDate: LocalDate?,
    val attempts: Int?,
    val score: Int?,
    val customerId: String?,
    val active: Boolean?,
    val productCode: String?,
    val limitAmount: BigDecimal?,
)
