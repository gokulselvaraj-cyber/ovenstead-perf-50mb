package com.ovenstead.onboarding.store2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class AddressProof(
    val id: String,
    val reference: String?,
    val attempts: Int?,
    val active: Boolean?,
    val term: Int?,
    val dueDate: LocalDate?,
    val reasonCode: String?,
    val createdAt: Instant?,
    val riskBand: String?,
    val status: String?,
    val region: String?,
    val approvedBy: String?,
    val currency: String?,
    val customerId: String?,
    val effectiveDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val branchCode: String?,
    val feeAmount: BigDecimal?,
    val channel: String?,
    val updatedAt: Instant?,
    val productCode: String?,
    val score: Int?,
    val expiryDate: LocalDate?,
    val accountId: String?,
    val ratePercent: BigDecimal?,
    val externalId: String?,
    val priority: Int?,
    val amount: BigDecimal?,
    val note: String?,
)
