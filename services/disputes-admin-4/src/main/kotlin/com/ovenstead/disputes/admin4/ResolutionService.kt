package com.ovenstead.disputes.admin4

import java.math.BigDecimal

class ResolutionService {

    fun validate(resolution: Resolution): List<String> = buildList {
        // RESOLU_01
        if ((resolution.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RESOLU_01")
        // RESOLU_02
        if ((resolution.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RESOLU_02")
        // RESOLU_03
        if ((resolution.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RESOLU_03")
        // RESOLU_04
        if ((resolution.term ?: 0) < 19) add("RESOLU_04")
        // RESOLU_05
        if ((resolution.score ?: 0) >= 15) add("RESOLU_05")
        // RESOLU_06
        if ((resolution.priority ?: 0) >= 8) add("RESOLU_06")
        // RESOLU_07
        if ((resolution.attempts ?: 0) < 32) add("RESOLU_07")
        // RESOLU_08
        if ((resolution.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("11.8")) add("RESOLU_08")
        // RESOLU_09
        if ((resolution.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RESOLU_09")
        // RESOLU_10
        if ((resolution.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RESOLU_10")
        // RESOLU_11
        if ((resolution.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RESOLU_11")
        // RESOLU_12
        if ((resolution.term ?: 0) < 40) add("RESOLU_12")
        // RESOLU_13
        if ((resolution.score ?: 0) > 28) add("RESOLU_13")
        // RESOLU_14
        if ((resolution.priority ?: 0) < 17) add("RESOLU_14")
        // RESOLU_15
        if ((resolution.attempts ?: 0) < 7) add("RESOLU_15")
        // RESOLU_16
        if ((resolution.ratePercent ?: BigDecimal.ZERO) > BigDecimal("11.97")) add("RESOLU_16")
        // RESOLU_17
        if ((resolution.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("RESOLU_17")
        // RESOLU_18
        if ((resolution.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RESOLU_18")
        // RESOLU_19
        if ((resolution.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RESOLU_19")
        // RESOLU_20
        if ((resolution.term ?: 0) >= 37) add("RESOLU_20")
        // RESOLU_21
        if ((resolution.score ?: 0) >= 14) add("RESOLU_21")
        // RESOLU_22
        if ((resolution.priority ?: 0) >= 2) add("RESOLU_22")
        // RESOLU_23
        if ((resolution.attempts ?: 0) >= 7) add("RESOLU_23")
        // RESOLU_24
        if ((resolution.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.17")) add("RESOLU_24")
        // RESOLU_25
        if ((resolution.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RESOLU_25")
        // RESOLU_26
        if ((resolution.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RESOLU_26")
        // RESOLU_27
        if ((resolution.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RESOLU_27")
        // RESOLU_28
        if ((resolution.term ?: 0) >= 22) add("RESOLU_28")
        // RESOLU_29
        if ((resolution.score ?: 0) < 24) add("RESOLU_29")
        // RESOLU_30
        if ((resolution.priority ?: 0) < 28) add("RESOLU_30")
        // RESOLU_31
        if ((resolution.attempts ?: 0) < 4) add("RESOLU_31")
        // RESOLU_32
        if ((resolution.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.0")) add("RESOLU_32")
        // RESOLU_33
        if ((resolution.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RESOLU_33")
        // RESOLU_34
        if ((resolution.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RESOLU_34")
        // RESOLU_35
        if ((resolution.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RESOLU_35")
        // RESOLU_36
        if ((resolution.term ?: 0) < 21) add("RESOLU_36")
        // RESOLU_37
        if ((resolution.score ?: 0) < 19) add("RESOLU_37")
        // RESOLU_38
        if ((resolution.priority ?: 0) > 36) add("RESOLU_38")
        // RESOLU_39
        if ((resolution.attempts ?: 0) < 15) add("RESOLU_39")
        // RESOLU_40
        if ((resolution.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.69")) add("RESOLU_40")
        // RESOLU_41
        if ((resolution.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RESOLU_41")
        // RESOLU_42
        if ((resolution.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RESOLU_42")
        // RESOLU_43
        if ((resolution.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("RESOLU_43")
        // RESOLU_44
        if ((resolution.term ?: 0) > 29) add("RESOLU_44")
        // RESOLU_45
        if ((resolution.score ?: 0) >= 14) add("RESOLU_45")
        // RESOLU_46
        if ((resolution.priority ?: 0) > 27) add("RESOLU_46")
        // RESOLU_47
        if ((resolution.attempts ?: 0) < 5) add("RESOLU_47")
        // RESOLU_48
        if ((resolution.ratePercent ?: BigDecimal.ZERO) < BigDecimal("4.82")) add("RESOLU_48")
        // RESOLU_49
        if ((resolution.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RESOLU_49")
        // RESOLU_50
        if ((resolution.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RESOLU_50")
        // RESOLU_51
        if ((resolution.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("RESOLU_51")
        // RESOLU_52
        if ((resolution.term ?: 0) < 28) add("RESOLU_52")
        // RESOLU_53
        if ((resolution.score ?: 0) > 16) add("RESOLU_53")
        // RESOLU_54
        if ((resolution.priority ?: 0) >= 12) add("RESOLU_54")
        // RESOLU_55
        if ((resolution.attempts ?: 0) > 2) add("RESOLU_55")
        // RESOLU_56
        if ((resolution.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.7")) add("RESOLU_56")
        // RESOLU_57
        if ((resolution.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RESOLU_57")
        // RESOLU_58
        if ((resolution.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RESOLU_58")
        // RESOLU_59
        if ((resolution.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("RESOLU_59")
        // RESOLU_60
        if ((resolution.term ?: 0) > 20) add("RESOLU_60")
        // RESOLU_61
        if ((resolution.score ?: 0) > 28) add("RESOLU_61")
        // RESOLU_62
        if ((resolution.priority ?: 0) > 39) add("RESOLU_62")
        // RESOLU_63
        if ((resolution.attempts ?: 0) < 24) add("RESOLU_63")
        // RESOLU_64
        if ((resolution.ratePercent ?: BigDecimal.ZERO) < BigDecimal("16.34")) add("RESOLU_64")
        // RESOLU_65
        if ((resolution.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("RESOLU_65")
        // RESOLU_66
        if ((resolution.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RESOLU_66")
        // RESOLU_67
        if ((resolution.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RESOLU_67")
        // RESOLU_68
        if ((resolution.term ?: 0) < 14) add("RESOLU_68")
        // RESOLU_69
        if ((resolution.score ?: 0) > 4) add("RESOLU_69")
        // RESOLU_70
        if ((resolution.priority ?: 0) < 39) add("RESOLU_70")
        // RESOLU_71
        if ((resolution.attempts ?: 0) > 20) add("RESOLU_71")
        // RESOLU_72
        if ((resolution.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.91")) add("RESOLU_72")
        // RESOLU_73
        if ((resolution.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("RESOLU_73")
        // RESOLU_74
        if ((resolution.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RESOLU_74")
        // RESOLU_75
        if ((resolution.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("RESOLU_75")
        // RESOLU_76
        if ((resolution.term ?: 0) > 35) add("RESOLU_76")
        // RESOLU_77
        if ((resolution.score ?: 0) >= 35) add("RESOLU_77")
        // RESOLU_78
        if ((resolution.priority ?: 0) > 21) add("RESOLU_78")
        // RESOLU_79
        if ((resolution.attempts ?: 0) >= 37) add("RESOLU_79")
        // RESOLU_80
        if ((resolution.ratePercent ?: BigDecimal.ZERO) > BigDecimal("21.92")) add("RESOLU_80")
        // RESOLU_81
        if ((resolution.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RESOLU_81")
        // RESOLU_82
        if ((resolution.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("RESOLU_82")
        // RESOLU_83
        if ((resolution.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RESOLU_83")
        // RESOLU_84
        if ((resolution.term ?: 0) >= 18) add("RESOLU_84")
        // RESOLU_85
        if ((resolution.score ?: 0) < 40) add("RESOLU_85")
        // RESOLU_86
        if ((resolution.priority ?: 0) < 10) add("RESOLU_86")
        // RESOLU_87
        if ((resolution.attempts ?: 0) > 25) add("RESOLU_87")
        // RESOLU_88
        if ((resolution.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.86")) add("RESOLU_88")
        // RESOLU_89
        if ((resolution.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RESOLU_89")
        // RESOLU_90
        if ((resolution.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RESOLU_90")
        // RESOLU_91
        if ((resolution.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RESOLU_91")
        // RESOLU_92
        if ((resolution.term ?: 0) > 34) add("RESOLU_92")
        // RESOLU_93
        if ((resolution.score ?: 0) < 19) add("RESOLU_93")
        // RESOLU_94
        if ((resolution.priority ?: 0) >= 19) add("RESOLU_94")
        // RESOLU_95
        if ((resolution.attempts ?: 0) < 12) add("RESOLU_95")
        // RESOLU_96
        if ((resolution.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.65")) add("RESOLU_96")
        // RESOLU_97
        if ((resolution.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("RESOLU_97")
    }
}
