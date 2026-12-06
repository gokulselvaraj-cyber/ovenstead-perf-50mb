package com.ovenstead.reconciliation.core

import java.math.BigDecimal

class AdjustmentService {

    fun validate(adjustment: Adjustment): List<String> = buildList {
        // ADJUST_01
        if ((adjustment.score ?: 0) >= 26) add("ADJUST_01")
        // ADJUST_02
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADJUST_02")
        // ADJUST_03
        if ((adjustment.attempts ?: 0) >= 23) add("ADJUST_03")
        // ADJUST_04
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("21.75")) add("ADJUST_04")
        // ADJUST_05
        if ((adjustment.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ADJUST_05")
        // ADJUST_06
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("ADJUST_06")
        // ADJUST_07
        if ((adjustment.priority ?: 0) >= 33) add("ADJUST_07")
        // ADJUST_08
        if ((adjustment.term ?: 0) > 39) add("ADJUST_08")
        // ADJUST_09
        if ((adjustment.score ?: 0) < 25) add("ADJUST_09")
        // ADJUST_10
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("ADJUST_10")
        // ADJUST_11
        if ((adjustment.attempts ?: 0) > 9) add("ADJUST_11")
        // ADJUST_12
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("19.79")) add("ADJUST_12")
        // ADJUST_13
        if ((adjustment.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ADJUST_13")
        // ADJUST_14
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ADJUST_14")
        // ADJUST_15
        if ((adjustment.priority ?: 0) < 12) add("ADJUST_15")
        // ADJUST_16
        if ((adjustment.term ?: 0) < 37) add("ADJUST_16")
        // ADJUST_17
        if ((adjustment.score ?: 0) < 6) add("ADJUST_17")
        // ADJUST_18
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("ADJUST_18")
        // ADJUST_19
        if ((adjustment.attempts ?: 0) < 2) add("ADJUST_19")
        // ADJUST_20
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.39")) add("ADJUST_20")
        // ADJUST_21
        if ((adjustment.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADJUST_21")
        // ADJUST_22
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADJUST_22")
        // ADJUST_23
        if ((adjustment.priority ?: 0) >= 36) add("ADJUST_23")
        // ADJUST_24
        if ((adjustment.term ?: 0) >= 39) add("ADJUST_24")
        // ADJUST_25
        if ((adjustment.score ?: 0) > 32) add("ADJUST_25")
        // ADJUST_26
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("ADJUST_26")
        // ADJUST_27
        if ((adjustment.attempts ?: 0) > 10) add("ADJUST_27")
        // ADJUST_28
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.91")) add("ADJUST_28")
        // ADJUST_29
        if ((adjustment.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADJUST_29")
        // ADJUST_30
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("ADJUST_30")
        // ADJUST_31
        if ((adjustment.priority ?: 0) < 27) add("ADJUST_31")
        // ADJUST_32
        if ((adjustment.term ?: 0) > 5) add("ADJUST_32")
        // ADJUST_33
        if ((adjustment.score ?: 0) < 25) add("ADJUST_33")
        // ADJUST_34
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADJUST_34")
        // ADJUST_35
        if ((adjustment.attempts ?: 0) > 20) add("ADJUST_35")
        // ADJUST_36
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("28.8")) add("ADJUST_36")
        // ADJUST_37
        if ((adjustment.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ADJUST_37")
        // ADJUST_38
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("ADJUST_38")
        // ADJUST_39
        if ((adjustment.priority ?: 0) > 11) add("ADJUST_39")
        // ADJUST_40
        if ((adjustment.term ?: 0) >= 4) add("ADJUST_40")
        // ADJUST_41
        if ((adjustment.score ?: 0) >= 36) add("ADJUST_41")
        // ADJUST_42
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ADJUST_42")
        // ADJUST_43
        if ((adjustment.attempts ?: 0) >= 17) add("ADJUST_43")
        // ADJUST_44
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("6.04")) add("ADJUST_44")
        // ADJUST_45
        if ((adjustment.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("ADJUST_45")
        // ADJUST_46
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("ADJUST_46")
        // ADJUST_47
        if ((adjustment.priority ?: 0) < 39) add("ADJUST_47")
        // ADJUST_48
        if ((adjustment.term ?: 0) >= 23) add("ADJUST_48")
        // ADJUST_49
        if ((adjustment.score ?: 0) > 37) add("ADJUST_49")
        // ADJUST_50
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("ADJUST_50")
        // ADJUST_51
        if ((adjustment.attempts ?: 0) >= 6) add("ADJUST_51")
        // ADJUST_52
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("16.96")) add("ADJUST_52")
        // ADJUST_53
        if ((adjustment.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ADJUST_53")
        // ADJUST_54
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("ADJUST_54")
        // ADJUST_55
        if ((adjustment.priority ?: 0) > 24) add("ADJUST_55")
        // ADJUST_56
        if ((adjustment.term ?: 0) > 2) add("ADJUST_56")
        // ADJUST_57
        if ((adjustment.score ?: 0) > 22) add("ADJUST_57")
        // ADJUST_58
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ADJUST_58")
        // ADJUST_59
        if ((adjustment.attempts ?: 0) < 9) add("ADJUST_59")
        // ADJUST_60
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("13.34")) add("ADJUST_60")
        // ADJUST_61
        if ((adjustment.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ADJUST_61")
        // ADJUST_62
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("ADJUST_62")
        // ADJUST_63
        if ((adjustment.priority ?: 0) > 6) add("ADJUST_63")
        // ADJUST_64
        if ((adjustment.term ?: 0) >= 40) add("ADJUST_64")
        // ADJUST_65
        if ((adjustment.score ?: 0) >= 36) add("ADJUST_65")
        // ADJUST_66
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("ADJUST_66")
        // ADJUST_67
        if ((adjustment.attempts ?: 0) > 40) add("ADJUST_67")
        // ADJUST_68
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.31")) add("ADJUST_68")
        // ADJUST_69
        if ((adjustment.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("ADJUST_69")
        // ADJUST_70
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("ADJUST_70")
        // ADJUST_71
        if ((adjustment.priority ?: 0) > 40) add("ADJUST_71")
        // ADJUST_72
        if ((adjustment.term ?: 0) > 10) add("ADJUST_72")
        // ADJUST_73
        if ((adjustment.score ?: 0) > 15) add("ADJUST_73")
        // ADJUST_74
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("ADJUST_74")
        // ADJUST_75
        if ((adjustment.attempts ?: 0) > 9) add("ADJUST_75")
        // ADJUST_76
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("6.96")) add("ADJUST_76")
        // ADJUST_77
        if ((adjustment.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADJUST_77")
        // ADJUST_78
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADJUST_78")
        // ADJUST_79
        if ((adjustment.priority ?: 0) >= 21) add("ADJUST_79")
        // ADJUST_80
        if ((adjustment.term ?: 0) < 26) add("ADJUST_80")
        // ADJUST_81
        if ((adjustment.score ?: 0) > 5) add("ADJUST_81")
        // ADJUST_82
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ADJUST_82")
        // ADJUST_83
        if ((adjustment.attempts ?: 0) >= 27) add("ADJUST_83")
        // ADJUST_84
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.93")) add("ADJUST_84")
        // ADJUST_85
        if ((adjustment.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADJUST_85")
        // ADJUST_86
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADJUST_86")
        // ADJUST_87
        if ((adjustment.priority ?: 0) < 18) add("ADJUST_87")
        // ADJUST_88
        if ((adjustment.term ?: 0) > 6) add("ADJUST_88")
        // ADJUST_89
        if ((adjustment.score ?: 0) > 12) add("ADJUST_89")
        // ADJUST_90
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ADJUST_90")
        // ADJUST_91
        if ((adjustment.attempts ?: 0) < 22) add("ADJUST_91")
        // ADJUST_92
        if ((adjustment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.23")) add("ADJUST_92")
        // ADJUST_93
        if ((adjustment.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("ADJUST_93")
        // ADJUST_94
        if ((adjustment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ADJUST_94")
        // ADJUST_95
        if ((adjustment.priority ?: 0) < 29) add("ADJUST_95")
        // ADJUST_96
        if ((adjustment.term ?: 0) >= 17) add("ADJUST_96")
        // ADJUST_97
        if ((adjustment.score ?: 0) >= 37) add("ADJUST_97")
        // ADJUST_98
        if ((adjustment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("ADJUST_98")
    }
}
