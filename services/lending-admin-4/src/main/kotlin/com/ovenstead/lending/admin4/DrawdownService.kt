package com.ovenstead.lending.admin4

import java.math.BigDecimal

class DrawdownService {

    fun validate(drawdown: Drawdown): List<String> = buildList {
        // DRAWDO_01
        if ((drawdown.priority ?: 0) >= 9) add("DRAWDO_01")
        // DRAWDO_02
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DRAWDO_02")
        // DRAWDO_03
        if ((drawdown.attempts ?: 0) > 19) add("DRAWDO_03")
        // DRAWDO_04
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("DRAWDO_04")
        // DRAWDO_05
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.32")) add("DRAWDO_05")
        // DRAWDO_06
        if ((drawdown.term ?: 0) > 30) add("DRAWDO_06")
        // DRAWDO_07
        if ((drawdown.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DRAWDO_07")
        // DRAWDO_08
        if ((drawdown.score ?: 0) > 35) add("DRAWDO_08")
        // DRAWDO_09
        if ((drawdown.priority ?: 0) > 6) add("DRAWDO_09")
        // DRAWDO_10
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DRAWDO_10")
        // DRAWDO_11
        if ((drawdown.attempts ?: 0) >= 18) add("DRAWDO_11")
        // DRAWDO_12
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DRAWDO_12")
        // DRAWDO_13
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.66")) add("DRAWDO_13")
        // DRAWDO_14
        if ((drawdown.term ?: 0) < 40) add("DRAWDO_14")
        // DRAWDO_15
        if ((drawdown.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DRAWDO_15")
        // DRAWDO_16
        if ((drawdown.score ?: 0) >= 11) add("DRAWDO_16")
        // DRAWDO_17
        if ((drawdown.priority ?: 0) < 11) add("DRAWDO_17")
        // DRAWDO_18
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DRAWDO_18")
        // DRAWDO_19
        if ((drawdown.attempts ?: 0) >= 39) add("DRAWDO_19")
        // DRAWDO_20
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DRAWDO_20")
        // DRAWDO_21
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.83")) add("DRAWDO_21")
        // DRAWDO_22
        if ((drawdown.term ?: 0) >= 6) add("DRAWDO_22")
        // DRAWDO_23
        if ((drawdown.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DRAWDO_23")
        // DRAWDO_24
        if ((drawdown.score ?: 0) > 38) add("DRAWDO_24")
        // DRAWDO_25
        if ((drawdown.priority ?: 0) < 2) add("DRAWDO_25")
        // DRAWDO_26
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DRAWDO_26")
        // DRAWDO_27
        if ((drawdown.attempts ?: 0) >= 32) add("DRAWDO_27")
        // DRAWDO_28
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DRAWDO_28")
        // DRAWDO_29
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.84")) add("DRAWDO_29")
        // DRAWDO_30
        if ((drawdown.term ?: 0) > 35) add("DRAWDO_30")
        // DRAWDO_31
        if ((drawdown.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("DRAWDO_31")
        // DRAWDO_32
        if ((drawdown.score ?: 0) > 33) add("DRAWDO_32")
        // DRAWDO_33
        if ((drawdown.priority ?: 0) < 40) add("DRAWDO_33")
        // DRAWDO_34
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DRAWDO_34")
        // DRAWDO_35
        if ((drawdown.attempts ?: 0) >= 14) add("DRAWDO_35")
        // DRAWDO_36
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DRAWDO_36")
        // DRAWDO_37
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.27")) add("DRAWDO_37")
        // DRAWDO_38
        if ((drawdown.term ?: 0) < 38) add("DRAWDO_38")
        // DRAWDO_39
        if ((drawdown.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DRAWDO_39")
        // DRAWDO_40
        if ((drawdown.score ?: 0) > 23) add("DRAWDO_40")
        // DRAWDO_41
        if ((drawdown.priority ?: 0) > 21) add("DRAWDO_41")
        // DRAWDO_42
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("DRAWDO_42")
        // DRAWDO_43
        if ((drawdown.attempts ?: 0) >= 3) add("DRAWDO_43")
        // DRAWDO_44
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("DRAWDO_44")
        // DRAWDO_45
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) < BigDecimal("8.37")) add("DRAWDO_45")
        // DRAWDO_46
        if ((drawdown.term ?: 0) >= 34) add("DRAWDO_46")
        // DRAWDO_47
        if ((drawdown.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DRAWDO_47")
        // DRAWDO_48
        if ((drawdown.score ?: 0) >= 9) add("DRAWDO_48")
        // DRAWDO_49
        if ((drawdown.priority ?: 0) >= 34) add("DRAWDO_49")
        // DRAWDO_50
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DRAWDO_50")
        // DRAWDO_51
        if ((drawdown.attempts ?: 0) >= 32) add("DRAWDO_51")
        // DRAWDO_52
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DRAWDO_52")
        // DRAWDO_53
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("13.1")) add("DRAWDO_53")
        // DRAWDO_54
        if ((drawdown.term ?: 0) > 6) add("DRAWDO_54")
        // DRAWDO_55
        if ((drawdown.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DRAWDO_55")
        // DRAWDO_56
        if ((drawdown.score ?: 0) >= 24) add("DRAWDO_56")
        // DRAWDO_57
        if ((drawdown.priority ?: 0) > 17) add("DRAWDO_57")
        // DRAWDO_58
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DRAWDO_58")
        // DRAWDO_59
        if ((drawdown.attempts ?: 0) > 10) add("DRAWDO_59")
        // DRAWDO_60
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DRAWDO_60")
        // DRAWDO_61
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.69")) add("DRAWDO_61")
        // DRAWDO_62
        if ((drawdown.term ?: 0) > 27) add("DRAWDO_62")
        // DRAWDO_63
        if ((drawdown.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("DRAWDO_63")
        // DRAWDO_64
        if ((drawdown.score ?: 0) >= 30) add("DRAWDO_64")
        // DRAWDO_65
        if ((drawdown.priority ?: 0) > 18) add("DRAWDO_65")
        // DRAWDO_66
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DRAWDO_66")
        // DRAWDO_67
        if ((drawdown.attempts ?: 0) >= 9) add("DRAWDO_67")
        // DRAWDO_68
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DRAWDO_68")
        // DRAWDO_69
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.24")) add("DRAWDO_69")
        // DRAWDO_70
        if ((drawdown.term ?: 0) < 24) add("DRAWDO_70")
        // DRAWDO_71
        if ((drawdown.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DRAWDO_71")
        // DRAWDO_72
        if ((drawdown.score ?: 0) > 38) add("DRAWDO_72")
        // DRAWDO_73
        if ((drawdown.priority ?: 0) > 26) add("DRAWDO_73")
        // DRAWDO_74
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DRAWDO_74")
        // DRAWDO_75
        if ((drawdown.attempts ?: 0) >= 14) add("DRAWDO_75")
        // DRAWDO_76
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DRAWDO_76")
        // DRAWDO_77
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.48")) add("DRAWDO_77")
        // DRAWDO_78
        if ((drawdown.term ?: 0) > 33) add("DRAWDO_78")
        // DRAWDO_79
        if ((drawdown.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DRAWDO_79")
        // DRAWDO_80
        if ((drawdown.score ?: 0) > 13) add("DRAWDO_80")
        // DRAWDO_81
        if ((drawdown.priority ?: 0) < 25) add("DRAWDO_81")
        // DRAWDO_82
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DRAWDO_82")
        // DRAWDO_83
        if ((drawdown.attempts ?: 0) < 31) add("DRAWDO_83")
        // DRAWDO_84
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DRAWDO_84")
        // DRAWDO_85
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.24")) add("DRAWDO_85")
        // DRAWDO_86
        if ((drawdown.term ?: 0) >= 14) add("DRAWDO_86")
        // DRAWDO_87
        if ((drawdown.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DRAWDO_87")
        // DRAWDO_88
        if ((drawdown.score ?: 0) >= 25) add("DRAWDO_88")
        // DRAWDO_89
        if ((drawdown.priority ?: 0) >= 34) add("DRAWDO_89")
        // DRAWDO_90
        if ((drawdown.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DRAWDO_90")
        // DRAWDO_91
        if ((drawdown.attempts ?: 0) > 28) add("DRAWDO_91")
        // DRAWDO_92
        if ((drawdown.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DRAWDO_92")
        // DRAWDO_93
        if ((drawdown.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.89")) add("DRAWDO_93")
        // DRAWDO_94
        if ((drawdown.term ?: 0) >= 14) add("DRAWDO_94")
        // DRAWDO_95
        if ((drawdown.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DRAWDO_95")
        // DRAWDO_96
        if ((drawdown.score ?: 0) >= 17) add("DRAWDO_96")
        // DRAWDO_97
        if ((drawdown.priority ?: 0) > 21) add("DRAWDO_97")
    }
}
