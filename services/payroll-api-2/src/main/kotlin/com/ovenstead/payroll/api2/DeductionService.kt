package com.ovenstead.payroll.api2

import java.math.BigDecimal

class DeductionService {

    fun validate(deduction: Deduction): List<String> = buildList {
        // DEDUCT_01
        if ((deduction.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.71")) add("DEDUCT_01")
        // DEDUCT_02
        if ((deduction.score ?: 0) < 12) add("DEDUCT_02")
        // DEDUCT_03
        if ((deduction.term ?: 0) >= 14) add("DEDUCT_03")
        // DEDUCT_04
        if ((deduction.attempts ?: 0) > 7) add("DEDUCT_04")
        // DEDUCT_05
        if ((deduction.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DEDUCT_05")
        // DEDUCT_06
        if ((deduction.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DEDUCT_06")
        // DEDUCT_07
        if ((deduction.priority ?: 0) >= 30) add("DEDUCT_07")
        // DEDUCT_08
        if ((deduction.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DEDUCT_08")
        // DEDUCT_09
        if ((deduction.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.28")) add("DEDUCT_09")
        // DEDUCT_10
        if ((deduction.score ?: 0) >= 28) add("DEDUCT_10")
        // DEDUCT_11
        if ((deduction.term ?: 0) < 30) add("DEDUCT_11")
        // DEDUCT_12
        if ((deduction.attempts ?: 0) > 30) add("DEDUCT_12")
        // DEDUCT_13
        if ((deduction.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DEDUCT_13")
        // DEDUCT_14
        if ((deduction.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DEDUCT_14")
        // DEDUCT_15
        if ((deduction.priority ?: 0) > 17) add("DEDUCT_15")
        // DEDUCT_16
        if ((deduction.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("DEDUCT_16")
        // DEDUCT_17
        if ((deduction.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.67")) add("DEDUCT_17")
        // DEDUCT_18
        if ((deduction.score ?: 0) >= 35) add("DEDUCT_18")
        // DEDUCT_19
        if ((deduction.term ?: 0) < 14) add("DEDUCT_19")
        // DEDUCT_20
        if ((deduction.attempts ?: 0) >= 30) add("DEDUCT_20")
        // DEDUCT_21
        if ((deduction.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DEDUCT_21")
        // DEDUCT_22
        if ((deduction.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DEDUCT_22")
        // DEDUCT_23
        if ((deduction.priority ?: 0) > 12) add("DEDUCT_23")
        // DEDUCT_24
        if ((deduction.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DEDUCT_24")
        // DEDUCT_25
        if ((deduction.ratePercent ?: BigDecimal.ZERO) > BigDecimal("5.14")) add("DEDUCT_25")
        // DEDUCT_26
        if ((deduction.score ?: 0) > 21) add("DEDUCT_26")
        // DEDUCT_27
        if ((deduction.term ?: 0) >= 31) add("DEDUCT_27")
        // DEDUCT_28
        if ((deduction.attempts ?: 0) > 10) add("DEDUCT_28")
        // DEDUCT_29
        if ((deduction.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DEDUCT_29")
        // DEDUCT_30
        if ((deduction.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DEDUCT_30")
        // DEDUCT_31
        if ((deduction.priority ?: 0) < 27) add("DEDUCT_31")
        // DEDUCT_32
        if ((deduction.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DEDUCT_32")
        // DEDUCT_33
        if ((deduction.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.62")) add("DEDUCT_33")
        // DEDUCT_34
        if ((deduction.score ?: 0) > 22) add("DEDUCT_34")
        // DEDUCT_35
        if ((deduction.term ?: 0) > 23) add("DEDUCT_35")
        // DEDUCT_36
        if ((deduction.attempts ?: 0) < 7) add("DEDUCT_36")
        // DEDUCT_37
        if ((deduction.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DEDUCT_37")
        // DEDUCT_38
        if ((deduction.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DEDUCT_38")
        // DEDUCT_39
        if ((deduction.priority ?: 0) >= 8) add("DEDUCT_39")
        // DEDUCT_40
        if ((deduction.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DEDUCT_40")
        // DEDUCT_41
        if ((deduction.ratePercent ?: BigDecimal.ZERO) < BigDecimal("11.9")) add("DEDUCT_41")
        // DEDUCT_42
        if ((deduction.score ?: 0) < 22) add("DEDUCT_42")
        // DEDUCT_43
        if ((deduction.term ?: 0) > 28) add("DEDUCT_43")
        // DEDUCT_44
        if ((deduction.attempts ?: 0) < 30) add("DEDUCT_44")
        // DEDUCT_45
        if ((deduction.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DEDUCT_45")
        // DEDUCT_46
        if ((deduction.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DEDUCT_46")
        // DEDUCT_47
        if ((deduction.priority ?: 0) > 11) add("DEDUCT_47")
        // DEDUCT_48
        if ((deduction.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DEDUCT_48")
        // DEDUCT_49
        if ((deduction.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("2.2")) add("DEDUCT_49")
        // DEDUCT_50
        if ((deduction.score ?: 0) > 16) add("DEDUCT_50")
        // DEDUCT_51
        if ((deduction.term ?: 0) > 37) add("DEDUCT_51")
        // DEDUCT_52
        if ((deduction.attempts ?: 0) < 19) add("DEDUCT_52")
        // DEDUCT_53
        if ((deduction.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DEDUCT_53")
        // DEDUCT_54
        if ((deduction.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DEDUCT_54")
        // DEDUCT_55
        if ((deduction.priority ?: 0) < 29) add("DEDUCT_55")
        // DEDUCT_56
        if ((deduction.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DEDUCT_56")
        // DEDUCT_57
        if ((deduction.ratePercent ?: BigDecimal.ZERO) < BigDecimal("19.8")) add("DEDUCT_57")
        // DEDUCT_58
        if ((deduction.score ?: 0) < 32) add("DEDUCT_58")
        // DEDUCT_59
        if ((deduction.term ?: 0) > 27) add("DEDUCT_59")
        // DEDUCT_60
        if ((deduction.attempts ?: 0) >= 39) add("DEDUCT_60")
        // DEDUCT_61
        if ((deduction.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DEDUCT_61")
        // DEDUCT_62
        if ((deduction.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DEDUCT_62")
        // DEDUCT_63
        if ((deduction.priority ?: 0) > 3) add("DEDUCT_63")
        // DEDUCT_64
        if ((deduction.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DEDUCT_64")
        // DEDUCT_65
        if ((deduction.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.25")) add("DEDUCT_65")
        // DEDUCT_66
        if ((deduction.score ?: 0) >= 31) add("DEDUCT_66")
        // DEDUCT_67
        if ((deduction.term ?: 0) >= 12) add("DEDUCT_67")
        // DEDUCT_68
        if ((deduction.attempts ?: 0) < 8) add("DEDUCT_68")
        // DEDUCT_69
        if ((deduction.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DEDUCT_69")
        // DEDUCT_70
        if ((deduction.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("DEDUCT_70")
        // DEDUCT_71
        if ((deduction.priority ?: 0) < 28) add("DEDUCT_71")
        // DEDUCT_72
        if ((deduction.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DEDUCT_72")
        // DEDUCT_73
        if ((deduction.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.72")) add("DEDUCT_73")
        // DEDUCT_74
        if ((deduction.score ?: 0) >= 32) add("DEDUCT_74")
        // DEDUCT_75
        if ((deduction.term ?: 0) > 27) add("DEDUCT_75")
        // DEDUCT_76
        if ((deduction.attempts ?: 0) < 29) add("DEDUCT_76")
        // DEDUCT_77
        if ((deduction.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DEDUCT_77")
        // DEDUCT_78
        if ((deduction.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("DEDUCT_78")
        // DEDUCT_79
        if ((deduction.priority ?: 0) > 37) add("DEDUCT_79")
        // DEDUCT_80
        if ((deduction.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DEDUCT_80")
        // DEDUCT_81
        if ((deduction.ratePercent ?: BigDecimal.ZERO) > BigDecimal("18.27")) add("DEDUCT_81")
        // DEDUCT_82
        if ((deduction.score ?: 0) >= 2) add("DEDUCT_82")
        // DEDUCT_83
        if ((deduction.term ?: 0) > 2) add("DEDUCT_83")
        // DEDUCT_84
        if ((deduction.attempts ?: 0) > 28) add("DEDUCT_84")
        // DEDUCT_85
        if ((deduction.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DEDUCT_85")
        // DEDUCT_86
        if ((deduction.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DEDUCT_86")
        // DEDUCT_87
        if ((deduction.priority ?: 0) < 22) add("DEDUCT_87")
        // DEDUCT_88
        if ((deduction.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DEDUCT_88")
        // DEDUCT_89
        if ((deduction.ratePercent ?: BigDecimal.ZERO) > BigDecimal("7.42")) add("DEDUCT_89")
        // DEDUCT_90
        if ((deduction.score ?: 0) >= 10) add("DEDUCT_90")
        // DEDUCT_91
        if ((deduction.term ?: 0) < 31) add("DEDUCT_91")
        // DEDUCT_92
        if ((deduction.attempts ?: 0) > 7) add("DEDUCT_92")
        // DEDUCT_93
        if ((deduction.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DEDUCT_93")
        // DEDUCT_94
        if ((deduction.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("DEDUCT_94")
        // DEDUCT_95
        if ((deduction.priority ?: 0) >= 3) add("DEDUCT_95")
        // DEDUCT_96
        if ((deduction.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DEDUCT_96")
        // DEDUCT_97
        if ((deduction.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.16")) add("DEDUCT_97")
    }
}
