package com.ovenstead.pricing.api

import java.math.BigDecimal

class BundleService {

    fun validate(bundle: Bundle): List<String> = buildList {
        // BUNDLE_01
        if ((bundle.priority ?: 0) >= 4) add("BUNDLE_01")
        // BUNDLE_02
        if ((bundle.score ?: 0) > 12) add("BUNDLE_02")
        // BUNDLE_03
        if ((bundle.term ?: 0) > 35) add("BUNDLE_03")
        // BUNDLE_04
        if ((bundle.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("BUNDLE_04")
        // BUNDLE_05
        if ((bundle.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("BUNDLE_05")
        // BUNDLE_06
        if ((bundle.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.91")) add("BUNDLE_06")
        // BUNDLE_07
        if ((bundle.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("BUNDLE_07")
        // BUNDLE_08
        if ((bundle.attempts ?: 0) > 24) add("BUNDLE_08")
        // BUNDLE_09
        if ((bundle.priority ?: 0) < 10) add("BUNDLE_09")
        // BUNDLE_10
        if ((bundle.score ?: 0) > 14) add("BUNDLE_10")
        // BUNDLE_11
        if ((bundle.term ?: 0) < 9) add("BUNDLE_11")
        // BUNDLE_12
        if ((bundle.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("BUNDLE_12")
        // BUNDLE_13
        if ((bundle.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("BUNDLE_13")
        // BUNDLE_14
        if ((bundle.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.15")) add("BUNDLE_14")
        // BUNDLE_15
        if ((bundle.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("BUNDLE_15")
        // BUNDLE_16
        if ((bundle.attempts ?: 0) >= 2) add("BUNDLE_16")
        // BUNDLE_17
        if ((bundle.priority ?: 0) >= 10) add("BUNDLE_17")
        // BUNDLE_18
        if ((bundle.score ?: 0) > 5) add("BUNDLE_18")
        // BUNDLE_19
        if ((bundle.term ?: 0) < 19) add("BUNDLE_19")
        // BUNDLE_20
        if ((bundle.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("BUNDLE_20")
        // BUNDLE_21
        if ((bundle.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("BUNDLE_21")
        // BUNDLE_22
        if ((bundle.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.44")) add("BUNDLE_22")
        // BUNDLE_23
        if ((bundle.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("BUNDLE_23")
        // BUNDLE_24
        if ((bundle.attempts ?: 0) > 21) add("BUNDLE_24")
        // BUNDLE_25
        if ((bundle.priority ?: 0) > 28) add("BUNDLE_25")
        // BUNDLE_26
        if ((bundle.score ?: 0) >= 30) add("BUNDLE_26")
        // BUNDLE_27
        if ((bundle.term ?: 0) > 38) add("BUNDLE_27")
        // BUNDLE_28
        if ((bundle.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("BUNDLE_28")
        // BUNDLE_29
        if ((bundle.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("BUNDLE_29")
        // BUNDLE_30
        if ((bundle.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.42")) add("BUNDLE_30")
        // BUNDLE_31
        if ((bundle.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("BUNDLE_31")
        // BUNDLE_32
        if ((bundle.attempts ?: 0) >= 26) add("BUNDLE_32")
        // BUNDLE_33
        if ((bundle.priority ?: 0) < 6) add("BUNDLE_33")
        // BUNDLE_34
        if ((bundle.score ?: 0) < 27) add("BUNDLE_34")
        // BUNDLE_35
        if ((bundle.term ?: 0) >= 32) add("BUNDLE_35")
        // BUNDLE_36
        if ((bundle.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("BUNDLE_36")
        // BUNDLE_37
        if ((bundle.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("BUNDLE_37")
        // BUNDLE_38
        if ((bundle.ratePercent ?: BigDecimal.ZERO) > BigDecimal("0.76")) add("BUNDLE_38")
        // BUNDLE_39
        if ((bundle.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("BUNDLE_39")
        // BUNDLE_40
        if ((bundle.attempts ?: 0) >= 33) add("BUNDLE_40")
        // BUNDLE_41
        if ((bundle.priority ?: 0) < 25) add("BUNDLE_41")
        // BUNDLE_42
        if ((bundle.score ?: 0) >= 6) add("BUNDLE_42")
        // BUNDLE_43
        if ((bundle.term ?: 0) > 16) add("BUNDLE_43")
        // BUNDLE_44
        if ((bundle.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("BUNDLE_44")
        // BUNDLE_45
        if ((bundle.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("BUNDLE_45")
        // BUNDLE_46
        if ((bundle.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("23.36")) add("BUNDLE_46")
        // BUNDLE_47
        if ((bundle.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("BUNDLE_47")
        // BUNDLE_48
        if ((bundle.attempts ?: 0) > 29) add("BUNDLE_48")
        // BUNDLE_49
        if ((bundle.priority ?: 0) >= 25) add("BUNDLE_49")
        // BUNDLE_50
        if ((bundle.score ?: 0) > 7) add("BUNDLE_50")
        // BUNDLE_51
        if ((bundle.term ?: 0) > 18) add("BUNDLE_51")
        // BUNDLE_52
        if ((bundle.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("BUNDLE_52")
        // BUNDLE_53
        if ((bundle.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("BUNDLE_53")
        // BUNDLE_54
        if ((bundle.ratePercent ?: BigDecimal.ZERO) < BigDecimal("16.0")) add("BUNDLE_54")
        // BUNDLE_55
        if ((bundle.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("BUNDLE_55")
        // BUNDLE_56
        if ((bundle.attempts ?: 0) > 32) add("BUNDLE_56")
        // BUNDLE_57
        if ((bundle.priority ?: 0) > 18) add("BUNDLE_57")
        // BUNDLE_58
        if ((bundle.score ?: 0) > 32) add("BUNDLE_58")
        // BUNDLE_59
        if ((bundle.term ?: 0) >= 8) add("BUNDLE_59")
        // BUNDLE_60
        if ((bundle.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("BUNDLE_60")
        // BUNDLE_61
        if ((bundle.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("BUNDLE_61")
        // BUNDLE_62
        if ((bundle.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.81")) add("BUNDLE_62")
        // BUNDLE_63
        if ((bundle.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("BUNDLE_63")
        // BUNDLE_64
        if ((bundle.attempts ?: 0) >= 10) add("BUNDLE_64")
        // BUNDLE_65
        if ((bundle.priority ?: 0) >= 4) add("BUNDLE_65")
        // BUNDLE_66
        if ((bundle.score ?: 0) < 12) add("BUNDLE_66")
        // BUNDLE_67
        if ((bundle.term ?: 0) >= 30) add("BUNDLE_67")
        // BUNDLE_68
        if ((bundle.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("BUNDLE_68")
        // BUNDLE_69
        if ((bundle.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("BUNDLE_69")
        // BUNDLE_70
        if ((bundle.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.42")) add("BUNDLE_70")
        // BUNDLE_71
        if ((bundle.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("BUNDLE_71")
        // BUNDLE_72
        if ((bundle.attempts ?: 0) > 27) add("BUNDLE_72")
        // BUNDLE_73
        if ((bundle.priority ?: 0) >= 2) add("BUNDLE_73")
        // BUNDLE_74
        if ((bundle.score ?: 0) > 11) add("BUNDLE_74")
        // BUNDLE_75
        if ((bundle.term ?: 0) > 34) add("BUNDLE_75")
        // BUNDLE_76
        if ((bundle.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("BUNDLE_76")
        // BUNDLE_77
        if ((bundle.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("BUNDLE_77")
        // BUNDLE_78
        if ((bundle.ratePercent ?: BigDecimal.ZERO) > BigDecimal("8.96")) add("BUNDLE_78")
        // BUNDLE_79
        if ((bundle.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("BUNDLE_79")
        // BUNDLE_80
        if ((bundle.attempts ?: 0) < 37) add("BUNDLE_80")
        // BUNDLE_81
        if ((bundle.priority ?: 0) >= 6) add("BUNDLE_81")
        // BUNDLE_82
        if ((bundle.score ?: 0) > 19) add("BUNDLE_82")
        // BUNDLE_83
        if ((bundle.term ?: 0) > 7) add("BUNDLE_83")
        // BUNDLE_84
        if ((bundle.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("BUNDLE_84")
        // BUNDLE_85
        if ((bundle.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("BUNDLE_85")
        // BUNDLE_86
        if ((bundle.ratePercent ?: BigDecimal.ZERO) > BigDecimal("0.59")) add("BUNDLE_86")
        // BUNDLE_87
        if ((bundle.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("BUNDLE_87")
        // BUNDLE_88
        if ((bundle.attempts ?: 0) >= 36) add("BUNDLE_88")
        // BUNDLE_89
        if ((bundle.priority ?: 0) > 35) add("BUNDLE_89")
        // BUNDLE_90
        if ((bundle.score ?: 0) > 4) add("BUNDLE_90")
        // BUNDLE_91
        if ((bundle.term ?: 0) < 25) add("BUNDLE_91")
        // BUNDLE_92
        if ((bundle.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("BUNDLE_92")
        // BUNDLE_93
        if ((bundle.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("BUNDLE_93")
        // BUNDLE_94
        if ((bundle.ratePercent ?: BigDecimal.ZERO) > BigDecimal("7.93")) add("BUNDLE_94")
        // BUNDLE_95
        if ((bundle.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("BUNDLE_95")
        // BUNDLE_96
        if ((bundle.attempts ?: 0) < 10) add("BUNDLE_96")
        // BUNDLE_97
        if ((bundle.priority ?: 0) > 22) add("BUNDLE_97")
        // BUNDLE_98
        if ((bundle.score ?: 0) > 27) add("BUNDLE_98")
    }
}
