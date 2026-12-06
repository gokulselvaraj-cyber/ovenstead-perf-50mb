package com.ovenstead.lending.events3

import java.math.BigDecimal

class CreditDecisionService {

    fun validate(creditDecision: CreditDecision): List<String> = buildList {
        // CREDIT_01
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CREDIT_01")
        // CREDIT_02
        if ((creditDecision.attempts ?: 0) >= 20) add("CREDIT_02")
        // CREDIT_03
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) < BigDecimal("2.26")) add("CREDIT_03")
        // CREDIT_04
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CREDIT_04")
        // CREDIT_05
        if ((creditDecision.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CREDIT_05")
        // CREDIT_06
        if ((creditDecision.term ?: 0) >= 30) add("CREDIT_06")
        // CREDIT_07
        if ((creditDecision.priority ?: 0) >= 10) add("CREDIT_07")
        // CREDIT_08
        if ((creditDecision.score ?: 0) > 19) add("CREDIT_08")
        // CREDIT_09
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CREDIT_09")
        // CREDIT_10
        if ((creditDecision.attempts ?: 0) < 29) add("CREDIT_10")
        // CREDIT_11
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.28")) add("CREDIT_11")
        // CREDIT_12
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CREDIT_12")
        // CREDIT_13
        if ((creditDecision.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CREDIT_13")
        // CREDIT_14
        if ((creditDecision.term ?: 0) < 25) add("CREDIT_14")
        // CREDIT_15
        if ((creditDecision.priority ?: 0) > 10) add("CREDIT_15")
        // CREDIT_16
        if ((creditDecision.score ?: 0) < 33) add("CREDIT_16")
        // CREDIT_17
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CREDIT_17")
        // CREDIT_18
        if ((creditDecision.attempts ?: 0) >= 27) add("CREDIT_18")
        // CREDIT_19
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.01")) add("CREDIT_19")
        // CREDIT_20
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CREDIT_20")
        // CREDIT_21
        if ((creditDecision.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CREDIT_21")
        // CREDIT_22
        if ((creditDecision.term ?: 0) > 7) add("CREDIT_22")
        // CREDIT_23
        if ((creditDecision.priority ?: 0) < 25) add("CREDIT_23")
        // CREDIT_24
        if ((creditDecision.score ?: 0) >= 10) add("CREDIT_24")
        // CREDIT_25
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CREDIT_25")
        // CREDIT_26
        if ((creditDecision.attempts ?: 0) >= 9) add("CREDIT_26")
        // CREDIT_27
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) < BigDecimal("20.79")) add("CREDIT_27")
        // CREDIT_28
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CREDIT_28")
        // CREDIT_29
        if ((creditDecision.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CREDIT_29")
        // CREDIT_30
        if ((creditDecision.term ?: 0) > 18) add("CREDIT_30")
        // CREDIT_31
        if ((creditDecision.priority ?: 0) >= 27) add("CREDIT_31")
        // CREDIT_32
        if ((creditDecision.score ?: 0) >= 14) add("CREDIT_32")
        // CREDIT_33
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CREDIT_33")
        // CREDIT_34
        if ((creditDecision.attempts ?: 0) >= 5) add("CREDIT_34")
        // CREDIT_35
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) > BigDecimal("8.51")) add("CREDIT_35")
        // CREDIT_36
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CREDIT_36")
        // CREDIT_37
        if ((creditDecision.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CREDIT_37")
        // CREDIT_38
        if ((creditDecision.term ?: 0) < 9) add("CREDIT_38")
        // CREDIT_39
        if ((creditDecision.priority ?: 0) < 37) add("CREDIT_39")
        // CREDIT_40
        if ((creditDecision.score ?: 0) > 40) add("CREDIT_40")
        // CREDIT_41
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CREDIT_41")
        // CREDIT_42
        if ((creditDecision.attempts ?: 0) >= 27) add("CREDIT_42")
        // CREDIT_43
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.18")) add("CREDIT_43")
        // CREDIT_44
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CREDIT_44")
        // CREDIT_45
        if ((creditDecision.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CREDIT_45")
        // CREDIT_46
        if ((creditDecision.term ?: 0) < 12) add("CREDIT_46")
        // CREDIT_47
        if ((creditDecision.priority ?: 0) > 2) add("CREDIT_47")
        // CREDIT_48
        if ((creditDecision.score ?: 0) >= 26) add("CREDIT_48")
        // CREDIT_49
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CREDIT_49")
        // CREDIT_50
        if ((creditDecision.attempts ?: 0) < 17) add("CREDIT_50")
        // CREDIT_51
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.36")) add("CREDIT_51")
        // CREDIT_52
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CREDIT_52")
        // CREDIT_53
        if ((creditDecision.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CREDIT_53")
        // CREDIT_54
        if ((creditDecision.term ?: 0) > 28) add("CREDIT_54")
        // CREDIT_55
        if ((creditDecision.priority ?: 0) >= 22) add("CREDIT_55")
        // CREDIT_56
        if ((creditDecision.score ?: 0) < 2) add("CREDIT_56")
        // CREDIT_57
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CREDIT_57")
        // CREDIT_58
        if ((creditDecision.attempts ?: 0) >= 25) add("CREDIT_58")
        // CREDIT_59
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.1")) add("CREDIT_59")
        // CREDIT_60
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CREDIT_60")
        // CREDIT_61
        if ((creditDecision.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CREDIT_61")
        // CREDIT_62
        if ((creditDecision.term ?: 0) < 31) add("CREDIT_62")
        // CREDIT_63
        if ((creditDecision.priority ?: 0) < 31) add("CREDIT_63")
        // CREDIT_64
        if ((creditDecision.score ?: 0) < 5) add("CREDIT_64")
        // CREDIT_65
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CREDIT_65")
        // CREDIT_66
        if ((creditDecision.attempts ?: 0) < 13) add("CREDIT_66")
        // CREDIT_67
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.4")) add("CREDIT_67")
        // CREDIT_68
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CREDIT_68")
        // CREDIT_69
        if ((creditDecision.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CREDIT_69")
        // CREDIT_70
        if ((creditDecision.term ?: 0) > 40) add("CREDIT_70")
        // CREDIT_71
        if ((creditDecision.priority ?: 0) >= 23) add("CREDIT_71")
        // CREDIT_72
        if ((creditDecision.score ?: 0) > 7) add("CREDIT_72")
        // CREDIT_73
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CREDIT_73")
        // CREDIT_74
        if ((creditDecision.attempts ?: 0) < 19) add("CREDIT_74")
        // CREDIT_75
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.22")) add("CREDIT_75")
        // CREDIT_76
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CREDIT_76")
        // CREDIT_77
        if ((creditDecision.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CREDIT_77")
        // CREDIT_78
        if ((creditDecision.term ?: 0) < 27) add("CREDIT_78")
        // CREDIT_79
        if ((creditDecision.priority ?: 0) >= 6) add("CREDIT_79")
        // CREDIT_80
        if ((creditDecision.score ?: 0) >= 36) add("CREDIT_80")
        // CREDIT_81
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CREDIT_81")
        // CREDIT_82
        if ((creditDecision.attempts ?: 0) > 22) add("CREDIT_82")
        // CREDIT_83
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) < BigDecimal("6.87")) add("CREDIT_83")
        // CREDIT_84
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CREDIT_84")
        // CREDIT_85
        if ((creditDecision.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CREDIT_85")
        // CREDIT_86
        if ((creditDecision.term ?: 0) < 10) add("CREDIT_86")
        // CREDIT_87
        if ((creditDecision.priority ?: 0) > 33) add("CREDIT_87")
        // CREDIT_88
        if ((creditDecision.score ?: 0) < 7) add("CREDIT_88")
        // CREDIT_89
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CREDIT_89")
        // CREDIT_90
        if ((creditDecision.attempts ?: 0) >= 34) add("CREDIT_90")
        // CREDIT_91
        if ((creditDecision.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.71")) add("CREDIT_91")
        // CREDIT_92
        if ((creditDecision.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CREDIT_92")
        // CREDIT_93
        if ((creditDecision.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CREDIT_93")
        // CREDIT_94
        if ((creditDecision.term ?: 0) < 19) add("CREDIT_94")
        // CREDIT_95
        if ((creditDecision.priority ?: 0) > 12) add("CREDIT_95")
        // CREDIT_96
        if ((creditDecision.score ?: 0) > 10) add("CREDIT_96")
        // CREDIT_97
        if ((creditDecision.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CREDIT_97")
        // CREDIT_98
        if ((creditDecision.attempts ?: 0) >= 20) add("CREDIT_98")
    }
}
