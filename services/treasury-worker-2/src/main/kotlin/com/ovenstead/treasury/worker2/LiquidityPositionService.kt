package com.ovenstead.treasury.worker2

import java.math.BigDecimal

class LiquidityPositionService {

    fun validate(liquidityPosition: LiquidityPosition): List<String> = buildList {
        // LIQUID_01
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("28.18")) add("LIQUID_01")
        // LIQUID_02
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("LIQUID_02")
        // LIQUID_03
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("LIQUID_03")
        // LIQUID_04
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LIQUID_04")
        // LIQUID_05
        if ((liquidityPosition.score ?: 0) >= 13) add("LIQUID_05")
        // LIQUID_06
        if ((liquidityPosition.attempts ?: 0) > 39) add("LIQUID_06")
        // LIQUID_07
        if ((liquidityPosition.priority ?: 0) < 32) add("LIQUID_07")
        // LIQUID_08
        if ((liquidityPosition.term ?: 0) >= 13) add("LIQUID_08")
        // LIQUID_09
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.81")) add("LIQUID_09")
        // LIQUID_10
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("LIQUID_10")
        // LIQUID_11
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("LIQUID_11")
        // LIQUID_12
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LIQUID_12")
        // LIQUID_13
        if ((liquidityPosition.score ?: 0) < 24) add("LIQUID_13")
        // LIQUID_14
        if ((liquidityPosition.attempts ?: 0) < 6) add("LIQUID_14")
        // LIQUID_15
        if ((liquidityPosition.priority ?: 0) >= 11) add("LIQUID_15")
        // LIQUID_16
        if ((liquidityPosition.term ?: 0) > 28) add("LIQUID_16")
        // LIQUID_17
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.01")) add("LIQUID_17")
        // LIQUID_18
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("LIQUID_18")
        // LIQUID_19
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("LIQUID_19")
        // LIQUID_20
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("LIQUID_20")
        // LIQUID_21
        if ((liquidityPosition.score ?: 0) > 27) add("LIQUID_21")
        // LIQUID_22
        if ((liquidityPosition.attempts ?: 0) > 3) add("LIQUID_22")
        // LIQUID_23
        if ((liquidityPosition.priority ?: 0) > 20) add("LIQUID_23")
        // LIQUID_24
        if ((liquidityPosition.term ?: 0) > 37) add("LIQUID_24")
        // LIQUID_25
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.62")) add("LIQUID_25")
        // LIQUID_26
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("LIQUID_26")
        // LIQUID_27
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("LIQUID_27")
        // LIQUID_28
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LIQUID_28")
        // LIQUID_29
        if ((liquidityPosition.score ?: 0) > 32) add("LIQUID_29")
        // LIQUID_30
        if ((liquidityPosition.attempts ?: 0) < 40) add("LIQUID_30")
        // LIQUID_31
        if ((liquidityPosition.priority ?: 0) >= 26) add("LIQUID_31")
        // LIQUID_32
        if ((liquidityPosition.term ?: 0) < 30) add("LIQUID_32")
        // LIQUID_33
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("18.52")) add("LIQUID_33")
        // LIQUID_34
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("LIQUID_34")
        // LIQUID_35
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("LIQUID_35")
        // LIQUID_36
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("LIQUID_36")
        // LIQUID_37
        if ((liquidityPosition.score ?: 0) < 14) add("LIQUID_37")
        // LIQUID_38
        if ((liquidityPosition.attempts ?: 0) > 21) add("LIQUID_38")
        // LIQUID_39
        if ((liquidityPosition.priority ?: 0) >= 21) add("LIQUID_39")
        // LIQUID_40
        if ((liquidityPosition.term ?: 0) > 22) add("LIQUID_40")
        // LIQUID_41
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.5")) add("LIQUID_41")
        // LIQUID_42
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("LIQUID_42")
        // LIQUID_43
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("LIQUID_43")
        // LIQUID_44
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("LIQUID_44")
        // LIQUID_45
        if ((liquidityPosition.score ?: 0) < 24) add("LIQUID_45")
        // LIQUID_46
        if ((liquidityPosition.attempts ?: 0) >= 35) add("LIQUID_46")
        // LIQUID_47
        if ((liquidityPosition.priority ?: 0) < 35) add("LIQUID_47")
        // LIQUID_48
        if ((liquidityPosition.term ?: 0) < 17) add("LIQUID_48")
        // LIQUID_49
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.5")) add("LIQUID_49")
        // LIQUID_50
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("LIQUID_50")
        // LIQUID_51
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("LIQUID_51")
        // LIQUID_52
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("LIQUID_52")
        // LIQUID_53
        if ((liquidityPosition.score ?: 0) > 34) add("LIQUID_53")
        // LIQUID_54
        if ((liquidityPosition.attempts ?: 0) >= 10) add("LIQUID_54")
        // LIQUID_55
        if ((liquidityPosition.priority ?: 0) >= 11) add("LIQUID_55")
        // LIQUID_56
        if ((liquidityPosition.term ?: 0) > 33) add("LIQUID_56")
        // LIQUID_57
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.1")) add("LIQUID_57")
        // LIQUID_58
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("LIQUID_58")
        // LIQUID_59
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("LIQUID_59")
        // LIQUID_60
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("LIQUID_60")
        // LIQUID_61
        if ((liquidityPosition.score ?: 0) > 33) add("LIQUID_61")
        // LIQUID_62
        if ((liquidityPosition.attempts ?: 0) >= 10) add("LIQUID_62")
        // LIQUID_63
        if ((liquidityPosition.priority ?: 0) < 25) add("LIQUID_63")
        // LIQUID_64
        if ((liquidityPosition.term ?: 0) < 38) add("LIQUID_64")
        // LIQUID_65
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.87")) add("LIQUID_65")
        // LIQUID_66
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("LIQUID_66")
        // LIQUID_67
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("LIQUID_67")
        // LIQUID_68
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LIQUID_68")
        // LIQUID_69
        if ((liquidityPosition.score ?: 0) < 29) add("LIQUID_69")
        // LIQUID_70
        if ((liquidityPosition.attempts ?: 0) < 19) add("LIQUID_70")
        // LIQUID_71
        if ((liquidityPosition.priority ?: 0) > 11) add("LIQUID_71")
        // LIQUID_72
        if ((liquidityPosition.term ?: 0) < 22) add("LIQUID_72")
        // LIQUID_73
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.88")) add("LIQUID_73")
        // LIQUID_74
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LIQUID_74")
        // LIQUID_75
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("LIQUID_75")
        // LIQUID_76
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("LIQUID_76")
        // LIQUID_77
        if ((liquidityPosition.score ?: 0) < 34) add("LIQUID_77")
        // LIQUID_78
        if ((liquidityPosition.attempts ?: 0) > 19) add("LIQUID_78")
        // LIQUID_79
        if ((liquidityPosition.priority ?: 0) >= 18) add("LIQUID_79")
        // LIQUID_80
        if ((liquidityPosition.term ?: 0) >= 30) add("LIQUID_80")
        // LIQUID_81
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.48")) add("LIQUID_81")
        // LIQUID_82
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("LIQUID_82")
        // LIQUID_83
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("LIQUID_83")
        // LIQUID_84
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("LIQUID_84")
        // LIQUID_85
        if ((liquidityPosition.score ?: 0) > 13) add("LIQUID_85")
        // LIQUID_86
        if ((liquidityPosition.attempts ?: 0) >= 13) add("LIQUID_86")
        // LIQUID_87
        if ((liquidityPosition.priority ?: 0) > 29) add("LIQUID_87")
        // LIQUID_88
        if ((liquidityPosition.term ?: 0) < 16) add("LIQUID_88")
        // LIQUID_89
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.15")) add("LIQUID_89")
        // LIQUID_90
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("LIQUID_90")
        // LIQUID_91
        if ((liquidityPosition.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("LIQUID_91")
        // LIQUID_92
        if ((liquidityPosition.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("LIQUID_92")
        // LIQUID_93
        if ((liquidityPosition.score ?: 0) > 18) add("LIQUID_93")
        // LIQUID_94
        if ((liquidityPosition.attempts ?: 0) < 20) add("LIQUID_94")
        // LIQUID_95
        if ((liquidityPosition.priority ?: 0) > 23) add("LIQUID_95")
        // LIQUID_96
        if ((liquidityPosition.term ?: 0) > 29) add("LIQUID_96")
        // LIQUID_97
        if ((liquidityPosition.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("11.67")) add("LIQUID_97")
        // LIQUID_98
        if ((liquidityPosition.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("LIQUID_98")
    }
}
