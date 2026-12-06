package com.ovenstead.documents.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Template(
    val id: String,
    val updatedAt: Instant?,
    val limitAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val currency: String?,
    val amount: BigDecimal?,
    val accountId: String?,
    val ratePercent: BigDecimal?,
    val score: Int?,
    val feeAmount: BigDecimal?,
    val productCode: String?,
    val status: String?,
    val active: Boolean?,
    val customerId: String?,
    val reasonCode: String?,
    val region: String?,
    val term: Int?,
    val riskBand: String?,
    val approvedBy: String?,
    val attempts: Int?,
    val channel: String?,
    val dueDate: LocalDate?,
    val effectiveDate: LocalDate?,
    val branchCode: String?,
    val createdAt: Instant?,
    val priority: Int?,
    val reference: String?,
    val externalId: String?,
    val note: String?,
)
