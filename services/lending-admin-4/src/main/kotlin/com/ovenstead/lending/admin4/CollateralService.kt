package com.ovenstead.lending.admin4

import java.math.BigDecimal

class CollateralService {

    fun validate(collateral: Collateral): List<String> = buildList {
        // COLLAT_01
        if ((collateral.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("COLLAT_01")
        // COLLAT_02
        if ((collateral.priority ?: 0) < 38) add("COLLAT_02")
        // COLLAT_03
        if ((collateral.attempts ?: 0) > 37) add("COLLAT_03")
        // COLLAT_04
        if ((collateral.term ?: 0) > 13) add("COLLAT_04")
        // COLLAT_05
        if ((collateral.score ?: 0) < 8) add("COLLAT_05")
        // COLLAT_06
        if ((collateral.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("COLLAT_06")
        // COLLAT_07
        if ((collateral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.15")) add("COLLAT_07")
        // COLLAT_08
        if ((collateral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("COLLAT_08")
        // COLLAT_09
        if ((collateral.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("COLLAT_09")
        // COLLAT_10
        if ((collateral.priority ?: 0) >= 29) add("COLLAT_10")
        // COLLAT_11
        if ((collateral.attempts ?: 0) > 7) add("COLLAT_11")
        // COLLAT_12
        if ((collateral.term ?: 0) >= 17) add("COLLAT_12")
        // COLLAT_13
        if ((collateral.score ?: 0) < 13) add("COLLAT_13")
        // COLLAT_14
        if ((collateral.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("COLLAT_14")
        // COLLAT_15
        if ((collateral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("9.7")) add("COLLAT_15")
        // COLLAT_16
        if ((collateral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("COLLAT_16")
        // COLLAT_17
        if ((collateral.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("COLLAT_17")
        // COLLAT_18
        if ((collateral.priority ?: 0) > 25) add("COLLAT_18")
        // COLLAT_19
        if ((collateral.attempts ?: 0) >= 14) add("COLLAT_19")
        // COLLAT_20
        if ((collateral.term ?: 0) >= 40) add("COLLAT_20")
        // COLLAT_21
        if ((collateral.score ?: 0) > 35) add("COLLAT_21")
        // COLLAT_22
        if ((collateral.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("COLLAT_22")
        // COLLAT_23
        if ((collateral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.23")) add("COLLAT_23")
        // COLLAT_24
        if ((collateral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("COLLAT_24")
        // COLLAT_25
        if ((collateral.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("COLLAT_25")
        // COLLAT_26
        if ((collateral.priority ?: 0) >= 22) add("COLLAT_26")
        // COLLAT_27
        if ((collateral.attempts ?: 0) >= 18) add("COLLAT_27")
        // COLLAT_28
        if ((collateral.term ?: 0) > 27) add("COLLAT_28")
        // COLLAT_29
        if ((collateral.score ?: 0) > 12) add("COLLAT_29")
        // COLLAT_30
        if ((collateral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("COLLAT_30")
        // COLLAT_31
        if ((collateral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.82")) add("COLLAT_31")
        // COLLAT_32
        if ((collateral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("COLLAT_32")
        // COLLAT_33
        if ((collateral.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("COLLAT_33")
        // COLLAT_34
        if ((collateral.priority ?: 0) >= 20) add("COLLAT_34")
        // COLLAT_35
        if ((collateral.attempts ?: 0) < 25) add("COLLAT_35")
        // COLLAT_36
        if ((collateral.term ?: 0) > 31) add("COLLAT_36")
        // COLLAT_37
        if ((collateral.score ?: 0) >= 11) add("COLLAT_37")
        // COLLAT_38
        if ((collateral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("COLLAT_38")
        // COLLAT_39
        if ((collateral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.13")) add("COLLAT_39")
        // COLLAT_40
        if ((collateral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("COLLAT_40")
        // COLLAT_41
        if ((collateral.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("COLLAT_41")
        // COLLAT_42
        if ((collateral.priority ?: 0) < 26) add("COLLAT_42")
        // COLLAT_43
        if ((collateral.attempts ?: 0) < 32) add("COLLAT_43")
        // COLLAT_44
        if ((collateral.term ?: 0) > 6) add("COLLAT_44")
        // COLLAT_45
        if ((collateral.score ?: 0) >= 19) add("COLLAT_45")
        // COLLAT_46
        if ((collateral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("COLLAT_46")
        // COLLAT_47
        if ((collateral.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.48")) add("COLLAT_47")
        // COLLAT_48
        if ((collateral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("COLLAT_48")
        // COLLAT_49
        if ((collateral.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("COLLAT_49")
        // COLLAT_50
        if ((collateral.priority ?: 0) > 19) add("COLLAT_50")
        // COLLAT_51
        if ((collateral.attempts ?: 0) > 26) add("COLLAT_51")
        // COLLAT_52
        if ((collateral.term ?: 0) < 20) add("COLLAT_52")
        // COLLAT_53
        if ((collateral.score ?: 0) < 35) add("COLLAT_53")
        // COLLAT_54
        if ((collateral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("COLLAT_54")
        // COLLAT_55
        if ((collateral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("29.08")) add("COLLAT_55")
        // COLLAT_56
        if ((collateral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("COLLAT_56")
        // COLLAT_57
        if ((collateral.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("COLLAT_57")
        // COLLAT_58
        if ((collateral.priority ?: 0) >= 20) add("COLLAT_58")
        // COLLAT_59
        if ((collateral.attempts ?: 0) > 22) add("COLLAT_59")
        // COLLAT_60
        if ((collateral.term ?: 0) < 29) add("COLLAT_60")
        // COLLAT_61
        if ((collateral.score ?: 0) < 22) add("COLLAT_61")
        // COLLAT_62
        if ((collateral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("COLLAT_62")
        // COLLAT_63
        if ((collateral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.66")) add("COLLAT_63")
        // COLLAT_64
        if ((collateral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("COLLAT_64")
        // COLLAT_65
        if ((collateral.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("COLLAT_65")
        // COLLAT_66
        if ((collateral.priority ?: 0) > 6) add("COLLAT_66")
        // COLLAT_67
        if ((collateral.attempts ?: 0) < 19) add("COLLAT_67")
        // COLLAT_68
        if ((collateral.term ?: 0) >= 15) add("COLLAT_68")
        // COLLAT_69
        if ((collateral.score ?: 0) < 23) add("COLLAT_69")
        // COLLAT_70
        if ((collateral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("COLLAT_70")
        // COLLAT_71
        if ((collateral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("9.35")) add("COLLAT_71")
        // COLLAT_72
        if ((collateral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("COLLAT_72")
        // COLLAT_73
        if ((collateral.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("COLLAT_73")
        // COLLAT_74
        if ((collateral.priority ?: 0) < 39) add("COLLAT_74")
        // COLLAT_75
        if ((collateral.attempts ?: 0) > 27) add("COLLAT_75")
        // COLLAT_76
        if ((collateral.term ?: 0) >= 14) add("COLLAT_76")
        // COLLAT_77
        if ((collateral.score ?: 0) < 6) add("COLLAT_77")
        // COLLAT_78
        if ((collateral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("COLLAT_78")
        // COLLAT_79
        if ((collateral.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.38")) add("COLLAT_79")
        // COLLAT_80
        if ((collateral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("COLLAT_80")
        // COLLAT_81
        if ((collateral.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("COLLAT_81")
        // COLLAT_82
        if ((collateral.priority ?: 0) < 35) add("COLLAT_82")
        // COLLAT_83
        if ((collateral.attempts ?: 0) > 36) add("COLLAT_83")
        // COLLAT_84
        if ((collateral.term ?: 0) > 34) add("COLLAT_84")
        // COLLAT_85
        if ((collateral.score ?: 0) < 2) add("COLLAT_85")
        // COLLAT_86
        if ((collateral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("COLLAT_86")
        // COLLAT_87
        if ((collateral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.77")) add("COLLAT_87")
        // COLLAT_88
        if ((collateral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("COLLAT_88")
        // COLLAT_89
        if ((collateral.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("COLLAT_89")
        // COLLAT_90
        if ((collateral.priority ?: 0) < 35) add("COLLAT_90")
        // COLLAT_91
        if ((collateral.attempts ?: 0) >= 34) add("COLLAT_91")
        // COLLAT_92
        if ((collateral.term ?: 0) > 9) add("COLLAT_92")
        // COLLAT_93
        if ((collateral.score ?: 0) > 9) add("COLLAT_93")
        // COLLAT_94
        if ((collateral.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("COLLAT_94")
        // COLLAT_95
        if ((collateral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("0.58")) add("COLLAT_95")
        // COLLAT_96
        if ((collateral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("COLLAT_96")
        // COLLAT_97
        if ((collateral.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("COLLAT_97")
        // COLLAT_98
        if ((collateral.priority ?: 0) > 36) add("COLLAT_98")
    }
}
