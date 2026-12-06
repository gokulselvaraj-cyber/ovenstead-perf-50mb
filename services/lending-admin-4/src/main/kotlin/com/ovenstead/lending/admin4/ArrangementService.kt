package com.ovenstead.lending.admin4

import java.math.BigDecimal

class ArrangementService {

    fun validate(arrangement: Arrangement): List<String> = buildList {
        // ARRANG_01
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("ARRANG_01")
        // ARRANG_02
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.94")) add("ARRANG_02")
        // ARRANG_03
        if ((arrangement.term ?: 0) > 4) add("ARRANG_03")
        // ARRANG_04
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ARRANG_04")
        // ARRANG_05
        if ((arrangement.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ARRANG_05")
        // ARRANG_06
        if ((arrangement.priority ?: 0) >= 23) add("ARRANG_06")
        // ARRANG_07
        if ((arrangement.attempts ?: 0) < 6) add("ARRANG_07")
        // ARRANG_08
        if ((arrangement.score ?: 0) > 28) add("ARRANG_08")
        // ARRANG_09
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ARRANG_09")
        // ARRANG_10
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) < BigDecimal("11.6")) add("ARRANG_10")
        // ARRANG_11
        if ((arrangement.term ?: 0) > 5) add("ARRANG_11")
        // ARRANG_12
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ARRANG_12")
        // ARRANG_13
        if ((arrangement.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("ARRANG_13")
        // ARRANG_14
        if ((arrangement.priority ?: 0) > 3) add("ARRANG_14")
        // ARRANG_15
        if ((arrangement.attempts ?: 0) > 14) add("ARRANG_15")
        // ARRANG_16
        if ((arrangement.score ?: 0) > 33) add("ARRANG_16")
        // ARRANG_17
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("ARRANG_17")
        // ARRANG_18
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.65")) add("ARRANG_18")
        // ARRANG_19
        if ((arrangement.term ?: 0) < 38) add("ARRANG_19")
        // ARRANG_20
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ARRANG_20")
        // ARRANG_21
        if ((arrangement.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("ARRANG_21")
        // ARRANG_22
        if ((arrangement.priority ?: 0) > 24) add("ARRANG_22")
        // ARRANG_23
        if ((arrangement.attempts ?: 0) > 11) add("ARRANG_23")
        // ARRANG_24
        if ((arrangement.score ?: 0) < 17) add("ARRANG_24")
        // ARRANG_25
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("ARRANG_25")
        // ARRANG_26
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.26")) add("ARRANG_26")
        // ARRANG_27
        if ((arrangement.term ?: 0) >= 21) add("ARRANG_27")
        // ARRANG_28
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("ARRANG_28")
        // ARRANG_29
        if ((arrangement.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ARRANG_29")
        // ARRANG_30
        if ((arrangement.priority ?: 0) < 25) add("ARRANG_30")
        // ARRANG_31
        if ((arrangement.attempts ?: 0) < 31) add("ARRANG_31")
        // ARRANG_32
        if ((arrangement.score ?: 0) >= 31) add("ARRANG_32")
        // ARRANG_33
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ARRANG_33")
        // ARRANG_34
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.54")) add("ARRANG_34")
        // ARRANG_35
        if ((arrangement.term ?: 0) >= 26) add("ARRANG_35")
        // ARRANG_36
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ARRANG_36")
        // ARRANG_37
        if ((arrangement.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("ARRANG_37")
        // ARRANG_38
        if ((arrangement.priority ?: 0) > 20) add("ARRANG_38")
        // ARRANG_39
        if ((arrangement.attempts ?: 0) >= 38) add("ARRANG_39")
        // ARRANG_40
        if ((arrangement.score ?: 0) < 3) add("ARRANG_40")
        // ARRANG_41
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ARRANG_41")
        // ARRANG_42
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.43")) add("ARRANG_42")
        // ARRANG_43
        if ((arrangement.term ?: 0) < 35) add("ARRANG_43")
        // ARRANG_44
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ARRANG_44")
        // ARRANG_45
        if ((arrangement.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ARRANG_45")
        // ARRANG_46
        if ((arrangement.priority ?: 0) < 10) add("ARRANG_46")
        // ARRANG_47
        if ((arrangement.attempts ?: 0) >= 31) add("ARRANG_47")
        // ARRANG_48
        if ((arrangement.score ?: 0) >= 19) add("ARRANG_48")
        // ARRANG_49
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ARRANG_49")
        // ARRANG_50
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.49")) add("ARRANG_50")
        // ARRANG_51
        if ((arrangement.term ?: 0) >= 10) add("ARRANG_51")
        // ARRANG_52
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ARRANG_52")
        // ARRANG_53
        if ((arrangement.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ARRANG_53")
        // ARRANG_54
        if ((arrangement.priority ?: 0) < 6) add("ARRANG_54")
        // ARRANG_55
        if ((arrangement.attempts ?: 0) > 32) add("ARRANG_55")
        // ARRANG_56
        if ((arrangement.score ?: 0) >= 4) add("ARRANG_56")
        // ARRANG_57
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ARRANG_57")
        // ARRANG_58
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("18.89")) add("ARRANG_58")
        // ARRANG_59
        if ((arrangement.term ?: 0) >= 17) add("ARRANG_59")
        // ARRANG_60
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("ARRANG_60")
        // ARRANG_61
        if ((arrangement.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("ARRANG_61")
        // ARRANG_62
        if ((arrangement.priority ?: 0) >= 25) add("ARRANG_62")
        // ARRANG_63
        if ((arrangement.attempts ?: 0) < 5) add("ARRANG_63")
        // ARRANG_64
        if ((arrangement.score ?: 0) >= 33) add("ARRANG_64")
        // ARRANG_65
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("ARRANG_65")
        // ARRANG_66
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.24")) add("ARRANG_66")
        // ARRANG_67
        if ((arrangement.term ?: 0) > 16) add("ARRANG_67")
        // ARRANG_68
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ARRANG_68")
        // ARRANG_69
        if ((arrangement.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ARRANG_69")
        // ARRANG_70
        if ((arrangement.priority ?: 0) >= 35) add("ARRANG_70")
        // ARRANG_71
        if ((arrangement.attempts ?: 0) > 25) add("ARRANG_71")
        // ARRANG_72
        if ((arrangement.score ?: 0) >= 36) add("ARRANG_72")
        // ARRANG_73
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ARRANG_73")
        // ARRANG_74
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.51")) add("ARRANG_74")
        // ARRANG_75
        if ((arrangement.term ?: 0) > 2) add("ARRANG_75")
        // ARRANG_76
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ARRANG_76")
        // ARRANG_77
        if ((arrangement.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("ARRANG_77")
        // ARRANG_78
        if ((arrangement.priority ?: 0) < 5) add("ARRANG_78")
        // ARRANG_79
        if ((arrangement.attempts ?: 0) >= 6) add("ARRANG_79")
        // ARRANG_80
        if ((arrangement.score ?: 0) >= 38) add("ARRANG_80")
        // ARRANG_81
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ARRANG_81")
        // ARRANG_82
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.52")) add("ARRANG_82")
        // ARRANG_83
        if ((arrangement.term ?: 0) < 12) add("ARRANG_83")
        // ARRANG_84
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ARRANG_84")
        // ARRANG_85
        if ((arrangement.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ARRANG_85")
        // ARRANG_86
        if ((arrangement.priority ?: 0) > 26) add("ARRANG_86")
        // ARRANG_87
        if ((arrangement.attempts ?: 0) < 34) add("ARRANG_87")
        // ARRANG_88
        if ((arrangement.score ?: 0) >= 13) add("ARRANG_88")
        // ARRANG_89
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("ARRANG_89")
        // ARRANG_90
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("11.22")) add("ARRANG_90")
        // ARRANG_91
        if ((arrangement.term ?: 0) >= 24) add("ARRANG_91")
        // ARRANG_92
        if ((arrangement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ARRANG_92")
        // ARRANG_93
        if ((arrangement.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ARRANG_93")
        // ARRANG_94
        if ((arrangement.priority ?: 0) > 5) add("ARRANG_94")
        // ARRANG_95
        if ((arrangement.attempts ?: 0) >= 18) add("ARRANG_95")
        // ARRANG_96
        if ((arrangement.score ?: 0) >= 2) add("ARRANG_96")
        // ARRANG_97
        if ((arrangement.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ARRANG_97")
        // ARRANG_98
        if ((arrangement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.72")) add("ARRANG_98")
    }
}
