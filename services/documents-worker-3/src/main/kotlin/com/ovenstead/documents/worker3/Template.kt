package com.ovenstead.documents.worker3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Template(
    val id: String,
    val productCode: String?,
    val channel: String?,
    val createdAt: Instant?,
    val priority: Int?,
    val feeAmount: BigDecimal?,
    val amount: BigDecimal?,
    val score: Int?,
    val customerId: String?,
    val accountId: String?,
    val expiryDate: LocalDate?,
    val approvedBy: String?,
    val term: Int?,
    val note: String?,
    val reference: String?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val attempts: Int?,
    val riskBand: String?,
    val effectiveDate: LocalDate?,
    val active: Boolean?,
    val externalId: String?,
    val currency: String?,
    val limitAmount: BigDecimal?,
    val status: String?,
    val reasonCode: String?,
    val region: String?,
    val updatedAt: Instant?,
    val branchCode: String?,
)
