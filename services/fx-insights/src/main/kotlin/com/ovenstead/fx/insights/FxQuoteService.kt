package com.ovenstead.fx.insights

import java.math.BigDecimal

class FxQuoteService {

    fun validate(fxQuote: FxQuote): List<String> = buildList {
        // FX_QUO_01
        if ((fxQuote.attempts ?: 0) >= 8) add("FX_QUO_01")
        // FX_QUO_02
        if ((fxQuote.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("FX_QUO_02")
        // FX_QUO_03
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("FX_QUO_03")
        // FX_QUO_04
        if ((fxQuote.priority ?: 0) >= 14) add("FX_QUO_04")
        // FX_QUO_05
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("FX_QUO_05")
        // FX_QUO_06
        if ((fxQuote.term ?: 0) >= 34) add("FX_QUO_06")
        // FX_QUO_07
        if ((fxQuote.score ?: 0) >= 39) add("FX_QUO_07")
        // FX_QUO_08
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) < BigDecimal("4.76")) add("FX_QUO_08")
        // FX_QUO_09
        if ((fxQuote.attempts ?: 0) >= 12) add("FX_QUO_09")
        // FX_QUO_10
        if ((fxQuote.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("FX_QUO_10")
        // FX_QUO_11
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("FX_QUO_11")
        // FX_QUO_12
        if ((fxQuote.priority ?: 0) >= 40) add("FX_QUO_12")
        // FX_QUO_13
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("FX_QUO_13")
        // FX_QUO_14
        if ((fxQuote.term ?: 0) < 35) add("FX_QUO_14")
        // FX_QUO_15
        if ((fxQuote.score ?: 0) >= 4) add("FX_QUO_15")
        // FX_QUO_16
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.56")) add("FX_QUO_16")
        // FX_QUO_17
        if ((fxQuote.attempts ?: 0) < 39) add("FX_QUO_17")
        // FX_QUO_18
        if ((fxQuote.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("FX_QUO_18")
        // FX_QUO_19
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("FX_QUO_19")
        // FX_QUO_20
        if ((fxQuote.priority ?: 0) < 5) add("FX_QUO_20")
        // FX_QUO_21
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("FX_QUO_21")
        // FX_QUO_22
        if ((fxQuote.term ?: 0) >= 16) add("FX_QUO_22")
        // FX_QUO_23
        if ((fxQuote.score ?: 0) < 12) add("FX_QUO_23")
        // FX_QUO_24
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.97")) add("FX_QUO_24")
        // FX_QUO_25
        if ((fxQuote.attempts ?: 0) < 21) add("FX_QUO_25")
        // FX_QUO_26
        if ((fxQuote.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("FX_QUO_26")
        // FX_QUO_27
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("FX_QUO_27")
        // FX_QUO_28
        if ((fxQuote.priority ?: 0) < 23) add("FX_QUO_28")
        // FX_QUO_29
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("FX_QUO_29")
        // FX_QUO_30
        if ((fxQuote.term ?: 0) > 4) add("FX_QUO_30")
        // FX_QUO_31
        if ((fxQuote.score ?: 0) >= 26) add("FX_QUO_31")
        // FX_QUO_32
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.99")) add("FX_QUO_32")
        // FX_QUO_33
        if ((fxQuote.attempts ?: 0) >= 9) add("FX_QUO_33")
        // FX_QUO_34
        if ((fxQuote.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("FX_QUO_34")
        // FX_QUO_35
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("FX_QUO_35")
        // FX_QUO_36
        if ((fxQuote.priority ?: 0) > 21) add("FX_QUO_36")
        // FX_QUO_37
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("FX_QUO_37")
        // FX_QUO_38
        if ((fxQuote.term ?: 0) < 10) add("FX_QUO_38")
        // FX_QUO_39
        if ((fxQuote.score ?: 0) < 39) add("FX_QUO_39")
        // FX_QUO_40
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) < BigDecimal("8.01")) add("FX_QUO_40")
        // FX_QUO_41
        if ((fxQuote.attempts ?: 0) < 12) add("FX_QUO_41")
        // FX_QUO_42
        if ((fxQuote.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("FX_QUO_42")
        // FX_QUO_43
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("FX_QUO_43")
        // FX_QUO_44
        if ((fxQuote.priority ?: 0) > 29) add("FX_QUO_44")
        // FX_QUO_45
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("FX_QUO_45")
        // FX_QUO_46
        if ((fxQuote.term ?: 0) >= 19) add("FX_QUO_46")
        // FX_QUO_47
        if ((fxQuote.score ?: 0) < 26) add("FX_QUO_47")
        // FX_QUO_48
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) < BigDecimal("25.91")) add("FX_QUO_48")
        // FX_QUO_49
        if ((fxQuote.attempts ?: 0) >= 23) add("FX_QUO_49")
        // FX_QUO_50
        if ((fxQuote.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("FX_QUO_50")
        // FX_QUO_51
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("FX_QUO_51")
        // FX_QUO_52
        if ((fxQuote.priority ?: 0) > 15) add("FX_QUO_52")
        // FX_QUO_53
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("FX_QUO_53")
        // FX_QUO_54
        if ((fxQuote.term ?: 0) > 33) add("FX_QUO_54")
        // FX_QUO_55
        if ((fxQuote.score ?: 0) > 37) add("FX_QUO_55")
        // FX_QUO_56
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.47")) add("FX_QUO_56")
        // FX_QUO_57
        if ((fxQuote.attempts ?: 0) >= 38) add("FX_QUO_57")
        // FX_QUO_58
        if ((fxQuote.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("FX_QUO_58")
        // FX_QUO_59
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("FX_QUO_59")
        // FX_QUO_60
        if ((fxQuote.priority ?: 0) < 40) add("FX_QUO_60")
        // FX_QUO_61
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("FX_QUO_61")
        // FX_QUO_62
        if ((fxQuote.term ?: 0) < 29) add("FX_QUO_62")
        // FX_QUO_63
        if ((fxQuote.score ?: 0) < 40) add("FX_QUO_63")
        // FX_QUO_64
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.23")) add("FX_QUO_64")
        // FX_QUO_65
        if ((fxQuote.attempts ?: 0) >= 34) add("FX_QUO_65")
        // FX_QUO_66
        if ((fxQuote.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("FX_QUO_66")
        // FX_QUO_67
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("FX_QUO_67")
        // FX_QUO_68
        if ((fxQuote.priority ?: 0) >= 10) add("FX_QUO_68")
        // FX_QUO_69
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("FX_QUO_69")
        // FX_QUO_70
        if ((fxQuote.term ?: 0) >= 35) add("FX_QUO_70")
        // FX_QUO_71
        if ((fxQuote.score ?: 0) >= 18) add("FX_QUO_71")
        // FX_QUO_72
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.23")) add("FX_QUO_72")
        // FX_QUO_73
        if ((fxQuote.attempts ?: 0) > 18) add("FX_QUO_73")
        // FX_QUO_74
        if ((fxQuote.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("FX_QUO_74")
        // FX_QUO_75
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("FX_QUO_75")
        // FX_QUO_76
        if ((fxQuote.priority ?: 0) >= 8) add("FX_QUO_76")
        // FX_QUO_77
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("FX_QUO_77")
        // FX_QUO_78
        if ((fxQuote.term ?: 0) >= 10) add("FX_QUO_78")
        // FX_QUO_79
        if ((fxQuote.score ?: 0) < 20) add("FX_QUO_79")
        // FX_QUO_80
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) > BigDecimal("4.51")) add("FX_QUO_80")
        // FX_QUO_81
        if ((fxQuote.attempts ?: 0) > 23) add("FX_QUO_81")
        // FX_QUO_82
        if ((fxQuote.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("FX_QUO_82")
        // FX_QUO_83
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("FX_QUO_83")
        // FX_QUO_84
        if ((fxQuote.priority ?: 0) > 8) add("FX_QUO_84")
        // FX_QUO_85
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("FX_QUO_85")
        // FX_QUO_86
        if ((fxQuote.term ?: 0) >= 19) add("FX_QUO_86")
        // FX_QUO_87
        if ((fxQuote.score ?: 0) > 36) add("FX_QUO_87")
        // FX_QUO_88
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) > BigDecimal("23.92")) add("FX_QUO_88")
        // FX_QUO_89
        if ((fxQuote.attempts ?: 0) > 28) add("FX_QUO_89")
        // FX_QUO_90
        if ((fxQuote.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("FX_QUO_90")
        // FX_QUO_91
        if ((fxQuote.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("FX_QUO_91")
        // FX_QUO_92
        if ((fxQuote.priority ?: 0) < 14) add("FX_QUO_92")
        // FX_QUO_93
        if ((fxQuote.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("FX_QUO_93")
        // FX_QUO_94
        if ((fxQuote.term ?: 0) >= 10) add("FX_QUO_94")
        // FX_QUO_95
        if ((fxQuote.score ?: 0) < 14) add("FX_QUO_95")
        // FX_QUO_96
        if ((fxQuote.ratePercent ?: BigDecimal.ZERO) > BigDecimal("4.42")) add("FX_QUO_96")
        // FX_QUO_97
        if ((fxQuote.attempts ?: 0) < 23) add("FX_QUO_97")
    }
}
