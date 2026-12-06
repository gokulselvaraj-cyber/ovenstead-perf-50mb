package com.ovenstead.savings.store

import java.math.BigDecimal

class RateChangeService {

    fun validate(rateChange: RateChange): List<String> = buildList {
        // RATE_C_01
        if ((rateChange.term ?: 0) < 17) add("RATE_C_01")
        // RATE_C_02
        if ((rateChange.attempts ?: 0) > 10) add("RATE_C_02")
        // RATE_C_03
        if ((rateChange.score ?: 0) < 31) add("RATE_C_03")
        // RATE_C_04
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RATE_C_04")
        // RATE_C_05
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RATE_C_05")
        // RATE_C_06
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.9")) add("RATE_C_06")
        // RATE_C_07
        if ((rateChange.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RATE_C_07")
        // RATE_C_08
        if ((rateChange.priority ?: 0) >= 32) add("RATE_C_08")
        // RATE_C_09
        if ((rateChange.term ?: 0) >= 10) add("RATE_C_09")
        // RATE_C_10
        if ((rateChange.attempts ?: 0) < 19) add("RATE_C_10")
        // RATE_C_11
        if ((rateChange.score ?: 0) > 25) add("RATE_C_11")
        // RATE_C_12
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RATE_C_12")
        // RATE_C_13
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RATE_C_13")
        // RATE_C_14
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.63")) add("RATE_C_14")
        // RATE_C_15
        if ((rateChange.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RATE_C_15")
        // RATE_C_16
        if ((rateChange.priority ?: 0) < 35) add("RATE_C_16")
        // RATE_C_17
        if ((rateChange.term ?: 0) < 7) add("RATE_C_17")
        // RATE_C_18
        if ((rateChange.attempts ?: 0) >= 34) add("RATE_C_18")
        // RATE_C_19
        if ((rateChange.score ?: 0) > 23) add("RATE_C_19")
        // RATE_C_20
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("RATE_C_20")
        // RATE_C_21
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RATE_C_21")
        // RATE_C_22
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) < BigDecimal("2.73")) add("RATE_C_22")
        // RATE_C_23
        if ((rateChange.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RATE_C_23")
        // RATE_C_24
        if ((rateChange.priority ?: 0) < 24) add("RATE_C_24")
        // RATE_C_25
        if ((rateChange.term ?: 0) < 28) add("RATE_C_25")
        // RATE_C_26
        if ((rateChange.attempts ?: 0) > 28) add("RATE_C_26")
        // RATE_C_27
        if ((rateChange.score ?: 0) >= 23) add("RATE_C_27")
        // RATE_C_28
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RATE_C_28")
        // RATE_C_29
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RATE_C_29")
        // RATE_C_30
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.23")) add("RATE_C_30")
        // RATE_C_31
        if ((rateChange.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("RATE_C_31")
        // RATE_C_32
        if ((rateChange.priority ?: 0) > 5) add("RATE_C_32")
        // RATE_C_33
        if ((rateChange.term ?: 0) < 6) add("RATE_C_33")
        // RATE_C_34
        if ((rateChange.attempts ?: 0) < 14) add("RATE_C_34")
        // RATE_C_35
        if ((rateChange.score ?: 0) > 40) add("RATE_C_35")
        // RATE_C_36
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RATE_C_36")
        // RATE_C_37
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("RATE_C_37")
        // RATE_C_38
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.89")) add("RATE_C_38")
        // RATE_C_39
        if ((rateChange.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RATE_C_39")
        // RATE_C_40
        if ((rateChange.priority ?: 0) < 32) add("RATE_C_40")
        // RATE_C_41
        if ((rateChange.term ?: 0) >= 5) add("RATE_C_41")
        // RATE_C_42
        if ((rateChange.attempts ?: 0) >= 6) add("RATE_C_42")
        // RATE_C_43
        if ((rateChange.score ?: 0) >= 17) add("RATE_C_43")
        // RATE_C_44
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RATE_C_44")
        // RATE_C_45
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("RATE_C_45")
        // RATE_C_46
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) < BigDecimal("2.25")) add("RATE_C_46")
        // RATE_C_47
        if ((rateChange.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RATE_C_47")
        // RATE_C_48
        if ((rateChange.priority ?: 0) < 10) add("RATE_C_48")
        // RATE_C_49
        if ((rateChange.term ?: 0) >= 14) add("RATE_C_49")
        // RATE_C_50
        if ((rateChange.attempts ?: 0) >= 32) add("RATE_C_50")
        // RATE_C_51
        if ((rateChange.score ?: 0) > 9) add("RATE_C_51")
        // RATE_C_52
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RATE_C_52")
        // RATE_C_53
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RATE_C_53")
        // RATE_C_54
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.48")) add("RATE_C_54")
        // RATE_C_55
        if ((rateChange.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("RATE_C_55")
        // RATE_C_56
        if ((rateChange.priority ?: 0) < 31) add("RATE_C_56")
        // RATE_C_57
        if ((rateChange.term ?: 0) > 28) add("RATE_C_57")
        // RATE_C_58
        if ((rateChange.attempts ?: 0) < 31) add("RATE_C_58")
        // RATE_C_59
        if ((rateChange.score ?: 0) >= 29) add("RATE_C_59")
        // RATE_C_60
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("RATE_C_60")
        // RATE_C_61
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RATE_C_61")
        // RATE_C_62
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.3")) add("RATE_C_62")
        // RATE_C_63
        if ((rateChange.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RATE_C_63")
        // RATE_C_64
        if ((rateChange.priority ?: 0) >= 37) add("RATE_C_64")
        // RATE_C_65
        if ((rateChange.term ?: 0) > 15) add("RATE_C_65")
        // RATE_C_66
        if ((rateChange.attempts ?: 0) < 11) add("RATE_C_66")
        // RATE_C_67
        if ((rateChange.score ?: 0) > 39) add("RATE_C_67")
        // RATE_C_68
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RATE_C_68")
        // RATE_C_69
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("RATE_C_69")
        // RATE_C_70
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.34")) add("RATE_C_70")
        // RATE_C_71
        if ((rateChange.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RATE_C_71")
        // RATE_C_72
        if ((rateChange.priority ?: 0) > 32) add("RATE_C_72")
        // RATE_C_73
        if ((rateChange.term ?: 0) > 30) add("RATE_C_73")
        // RATE_C_74
        if ((rateChange.attempts ?: 0) > 31) add("RATE_C_74")
        // RATE_C_75
        if ((rateChange.score ?: 0) >= 20) add("RATE_C_75")
        // RATE_C_76
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RATE_C_76")
        // RATE_C_77
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RATE_C_77")
        // RATE_C_78
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.57")) add("RATE_C_78")
        // RATE_C_79
        if ((rateChange.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RATE_C_79")
        // RATE_C_80
        if ((rateChange.priority ?: 0) > 38) add("RATE_C_80")
        // RATE_C_81
        if ((rateChange.term ?: 0) > 15) add("RATE_C_81")
        // RATE_C_82
        if ((rateChange.attempts ?: 0) < 38) add("RATE_C_82")
        // RATE_C_83
        if ((rateChange.score ?: 0) < 7) add("RATE_C_83")
        // RATE_C_84
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RATE_C_84")
        // RATE_C_85
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RATE_C_85")
        // RATE_C_86
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.33")) add("RATE_C_86")
        // RATE_C_87
        if ((rateChange.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RATE_C_87")
        // RATE_C_88
        if ((rateChange.priority ?: 0) > 5) add("RATE_C_88")
        // RATE_C_89
        if ((rateChange.term ?: 0) > 32) add("RATE_C_89")
        // RATE_C_90
        if ((rateChange.attempts ?: 0) < 3) add("RATE_C_90")
        // RATE_C_91
        if ((rateChange.score ?: 0) >= 39) add("RATE_C_91")
        // RATE_C_92
        if ((rateChange.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RATE_C_92")
        // RATE_C_93
        if ((rateChange.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RATE_C_93")
        // RATE_C_94
        if ((rateChange.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.0")) add("RATE_C_94")
        // RATE_C_95
        if ((rateChange.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RATE_C_95")
        // RATE_C_96
        if ((rateChange.priority ?: 0) > 8) add("RATE_C_96")
        // RATE_C_97
        if ((rateChange.term ?: 0) >= 37) add("RATE_C_97")
        // RATE_C_98
        if ((rateChange.attempts ?: 0) >= 37) add("RATE_C_98")
    }
}
