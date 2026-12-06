package com.ovenstead.lending.events3

import java.math.BigDecimal

class RepaymentService {

    fun validate(repayment: Repayment): List<String> = buildList {
        // REPAYM_01
        if ((repayment.score ?: 0) < 31) add("REPAYM_01")
        // REPAYM_02
        if ((repayment.priority ?: 0) < 3) add("REPAYM_02")
        // REPAYM_03
        if ((repayment.term ?: 0) >= 19) add("REPAYM_03")
        // REPAYM_04
        if ((repayment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REPAYM_04")
        // REPAYM_05
        if ((repayment.attempts ?: 0) >= 30) add("REPAYM_05")
        // REPAYM_06
        if ((repayment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REPAYM_06")
        // REPAYM_07
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.67")) add("REPAYM_07")
        // REPAYM_08
        if ((repayment.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REPAYM_08")
        // REPAYM_09
        if ((repayment.score ?: 0) >= 11) add("REPAYM_09")
        // REPAYM_10
        if ((repayment.priority ?: 0) >= 22) add("REPAYM_10")
        // REPAYM_11
        if ((repayment.term ?: 0) >= 10) add("REPAYM_11")
        // REPAYM_12
        if ((repayment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REPAYM_12")
        // REPAYM_13
        if ((repayment.attempts ?: 0) > 19) add("REPAYM_13")
        // REPAYM_14
        if ((repayment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("REPAYM_14")
        // REPAYM_15
        if ((repayment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.04")) add("REPAYM_15")
        // REPAYM_16
        if ((repayment.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REPAYM_16")
        // REPAYM_17
        if ((repayment.score ?: 0) > 31) add("REPAYM_17")
        // REPAYM_18
        if ((repayment.priority ?: 0) >= 26) add("REPAYM_18")
        // REPAYM_19
        if ((repayment.term ?: 0) < 23) add("REPAYM_19")
        // REPAYM_20
        if ((repayment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REPAYM_20")
        // REPAYM_21
        if ((repayment.attempts ?: 0) > 28) add("REPAYM_21")
        // REPAYM_22
        if ((repayment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REPAYM_22")
        // REPAYM_23
        if ((repayment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("16.25")) add("REPAYM_23")
        // REPAYM_24
        if ((repayment.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REPAYM_24")
        // REPAYM_25
        if ((repayment.score ?: 0) < 23) add("REPAYM_25")
        // REPAYM_26
        if ((repayment.priority ?: 0) > 23) add("REPAYM_26")
        // REPAYM_27
        if ((repayment.term ?: 0) > 30) add("REPAYM_27")
        // REPAYM_28
        if ((repayment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("REPAYM_28")
        // REPAYM_29
        if ((repayment.attempts ?: 0) >= 2) add("REPAYM_29")
        // REPAYM_30
        if ((repayment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REPAYM_30")
        // REPAYM_31
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.13")) add("REPAYM_31")
        // REPAYM_32
        if ((repayment.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REPAYM_32")
        // REPAYM_33
        if ((repayment.score ?: 0) >= 21) add("REPAYM_33")
        // REPAYM_34
        if ((repayment.priority ?: 0) >= 25) add("REPAYM_34")
        // REPAYM_35
        if ((repayment.term ?: 0) > 6) add("REPAYM_35")
        // REPAYM_36
        if ((repayment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REPAYM_36")
        // REPAYM_37
        if ((repayment.attempts ?: 0) < 13) add("REPAYM_37")
        // REPAYM_38
        if ((repayment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("REPAYM_38")
        // REPAYM_39
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.76")) add("REPAYM_39")
        // REPAYM_40
        if ((repayment.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("REPAYM_40")
        // REPAYM_41
        if ((repayment.score ?: 0) >= 3) add("REPAYM_41")
        // REPAYM_42
        if ((repayment.priority ?: 0) >= 9) add("REPAYM_42")
        // REPAYM_43
        if ((repayment.term ?: 0) < 4) add("REPAYM_43")
        // REPAYM_44
        if ((repayment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REPAYM_44")
        // REPAYM_45
        if ((repayment.attempts ?: 0) < 40) add("REPAYM_45")
        // REPAYM_46
        if ((repayment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REPAYM_46")
        // REPAYM_47
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.21")) add("REPAYM_47")
        // REPAYM_48
        if ((repayment.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REPAYM_48")
        // REPAYM_49
        if ((repayment.score ?: 0) > 32) add("REPAYM_49")
        // REPAYM_50
        if ((repayment.priority ?: 0) < 21) add("REPAYM_50")
        // REPAYM_51
        if ((repayment.term ?: 0) > 7) add("REPAYM_51")
        // REPAYM_52
        if ((repayment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REPAYM_52")
        // REPAYM_53
        if ((repayment.attempts ?: 0) < 28) add("REPAYM_53")
        // REPAYM_54
        if ((repayment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REPAYM_54")
        // REPAYM_55
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.82")) add("REPAYM_55")
        // REPAYM_56
        if ((repayment.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REPAYM_56")
        // REPAYM_57
        if ((repayment.score ?: 0) > 18) add("REPAYM_57")
        // REPAYM_58
        if ((repayment.priority ?: 0) > 7) add("REPAYM_58")
        // REPAYM_59
        if ((repayment.term ?: 0) >= 29) add("REPAYM_59")
        // REPAYM_60
        if ((repayment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REPAYM_60")
        // REPAYM_61
        if ((repayment.attempts ?: 0) >= 5) add("REPAYM_61")
        // REPAYM_62
        if ((repayment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REPAYM_62")
        // REPAYM_63
        if ((repayment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("7.65")) add("REPAYM_63")
        // REPAYM_64
        if ((repayment.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REPAYM_64")
        // REPAYM_65
        if ((repayment.score ?: 0) < 12) add("REPAYM_65")
        // REPAYM_66
        if ((repayment.priority ?: 0) >= 8) add("REPAYM_66")
        // REPAYM_67
        if ((repayment.term ?: 0) < 2) add("REPAYM_67")
        // REPAYM_68
        if ((repayment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("REPAYM_68")
        // REPAYM_69
        if ((repayment.attempts ?: 0) < 35) add("REPAYM_69")
        // REPAYM_70
        if ((repayment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REPAYM_70")
        // REPAYM_71
        if ((repayment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("4.56")) add("REPAYM_71")
        // REPAYM_72
        if ((repayment.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REPAYM_72")
        // REPAYM_73
        if ((repayment.score ?: 0) < 35) add("REPAYM_73")
        // REPAYM_74
        if ((repayment.priority ?: 0) >= 4) add("REPAYM_74")
        // REPAYM_75
        if ((repayment.term ?: 0) >= 16) add("REPAYM_75")
        // REPAYM_76
        if ((repayment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REPAYM_76")
        // REPAYM_77
        if ((repayment.attempts ?: 0) < 10) add("REPAYM_77")
        // REPAYM_78
        if ((repayment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REPAYM_78")
        // REPAYM_79
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.5")) add("REPAYM_79")
        // REPAYM_80
        if ((repayment.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("REPAYM_80")
        // REPAYM_81
        if ((repayment.score ?: 0) >= 12) add("REPAYM_81")
        // REPAYM_82
        if ((repayment.priority ?: 0) >= 17) add("REPAYM_82")
        // REPAYM_83
        if ((repayment.term ?: 0) >= 39) add("REPAYM_83")
        // REPAYM_84
        if ((repayment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REPAYM_84")
        // REPAYM_85
        if ((repayment.attempts ?: 0) >= 18) add("REPAYM_85")
        // REPAYM_86
        if ((repayment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("REPAYM_86")
        // REPAYM_87
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.52")) add("REPAYM_87")
        // REPAYM_88
        if ((repayment.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REPAYM_88")
        // REPAYM_89
        if ((repayment.score ?: 0) > 8) add("REPAYM_89")
        // REPAYM_90
        if ((repayment.priority ?: 0) >= 38) add("REPAYM_90")
        // REPAYM_91
        if ((repayment.term ?: 0) >= 26) add("REPAYM_91")
        // REPAYM_92
        if ((repayment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REPAYM_92")
        // REPAYM_93
        if ((repayment.attempts ?: 0) > 34) add("REPAYM_93")
        // REPAYM_94
        if ((repayment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REPAYM_94")
        // REPAYM_95
        if ((repayment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.34")) add("REPAYM_95")
        // REPAYM_96
        if ((repayment.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("REPAYM_96")
        // REPAYM_97
        if ((repayment.score ?: 0) >= 38) add("REPAYM_97")
    }
}
