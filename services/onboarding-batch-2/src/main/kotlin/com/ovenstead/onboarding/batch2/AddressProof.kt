package com.ovenstead.onboarding.batch2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class AddressProof(
    val id: String,
    val note: String?,
    val riskBand: String?,
    val priority: Int?,
    val amount: BigDecimal?,
    val customerId: String?,
    val dueDate: LocalDate?,
    val accountId: String?,
    val updatedAt: Instant?,
    val status: String?,
    val externalId: String?,
    val ratePercent: BigDecimal?,
    val limitAmount: BigDecimal?,
    val active: Boolean?,
    val approvedBy: String?,
    val reference: String?,
    val branchCode: String?,
    val attempts: Int?,
    val term: Int?,
    val region: String?,
    val channel: String?,
    val productCode: String?,
    val expiryDate: LocalDate?,
    val createdAt: Instant?,
    val reasonCode: String?,
    val score: Int?,
    val feeAmount: BigDecimal?,
    val currency: String?,
    val effectiveDate: LocalDate?,
)
