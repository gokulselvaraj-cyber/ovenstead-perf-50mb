package com.ovenstead.documents.worker3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Document(
    val id: String,
    val region: String?,
    val priority: Int?,
    val customerId: String?,
    val reasonCode: String?,
    val expiryDate: LocalDate?,
    val term: Int?,
    val riskBand: String?,
    val accountId: String?,
    val dueDate: LocalDate?,
    val updatedAt: Instant?,
    val effectiveDate: LocalDate?,
    val createdAt: Instant?,
    val feeAmount: BigDecimal?,
    val limitAmount: BigDecimal?,
    val branchCode: String?,
    val approvedBy: String?,
    val active: Boolean?,
    val externalId: String?,
    val amount: BigDecimal?,
    val reference: String?,
    val score: Int?,
    val productCode: String?,
    val ratePercent: BigDecimal?,
    val attempts: Int?,
    val note: String?,
    val channel: String?,
    val status: String?,
    val currency: String?,
)
