package com.ovenstead.treasury.worker2

import java.math.BigDecimal

class CashForecastService {

    fun validate(cashForecast: CashForecast): List<String> = buildList {
        // CASH_F_01
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.69")) add("CASH_F_01")
        // CASH_F_02
        if ((cashForecast.attempts ?: 0) > 38) add("CASH_F_02")
        // CASH_F_03
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CASH_F_03")
        // CASH_F_04
        if ((cashForecast.score ?: 0) > 9) add("CASH_F_04")
        // CASH_F_05
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_05")
        // CASH_F_06
        if ((cashForecast.priority ?: 0) >= 19) add("CASH_F_06")
        // CASH_F_07
        if ((cashForecast.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CASH_F_07")
        // CASH_F_08
        if ((cashForecast.term ?: 0) > 6) add("CASH_F_08")
        // CASH_F_09
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.43")) add("CASH_F_09")
        // CASH_F_10
        if ((cashForecast.attempts ?: 0) < 38) add("CASH_F_10")
        // CASH_F_11
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CASH_F_11")
        // CASH_F_12
        if ((cashForecast.score ?: 0) < 19) add("CASH_F_12")
        // CASH_F_13
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CASH_F_13")
        // CASH_F_14
        if ((cashForecast.priority ?: 0) < 27) add("CASH_F_14")
        // CASH_F_15
        if ((cashForecast.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CASH_F_15")
        // CASH_F_16
        if ((cashForecast.term ?: 0) < 38) add("CASH_F_16")
        // CASH_F_17
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.0")) add("CASH_F_17")
        // CASH_F_18
        if ((cashForecast.attempts ?: 0) > 18) add("CASH_F_18")
        // CASH_F_19
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CASH_F_19")
        // CASH_F_20
        if ((cashForecast.score ?: 0) < 29) add("CASH_F_20")
        // CASH_F_21
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CASH_F_21")
        // CASH_F_22
        if ((cashForecast.priority ?: 0) >= 4) add("CASH_F_22")
        // CASH_F_23
        if ((cashForecast.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CASH_F_23")
        // CASH_F_24
        if ((cashForecast.term ?: 0) > 10) add("CASH_F_24")
        // CASH_F_25
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.16")) add("CASH_F_25")
        // CASH_F_26
        if ((cashForecast.attempts ?: 0) < 17) add("CASH_F_26")
        // CASH_F_27
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_F_27")
        // CASH_F_28
        if ((cashForecast.score ?: 0) >= 16) add("CASH_F_28")
        // CASH_F_29
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_29")
        // CASH_F_30
        if ((cashForecast.priority ?: 0) < 39) add("CASH_F_30")
        // CASH_F_31
        if ((cashForecast.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_F_31")
        // CASH_F_32
        if ((cashForecast.term ?: 0) > 33) add("CASH_F_32")
        // CASH_F_33
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.98")) add("CASH_F_33")
        // CASH_F_34
        if ((cashForecast.attempts ?: 0) < 16) add("CASH_F_34")
        // CASH_F_35
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CASH_F_35")
        // CASH_F_36
        if ((cashForecast.score ?: 0) > 38) add("CASH_F_36")
        // CASH_F_37
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CASH_F_37")
        // CASH_F_38
        if ((cashForecast.priority ?: 0) >= 5) add("CASH_F_38")
        // CASH_F_39
        if ((cashForecast.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_39")
        // CASH_F_40
        if ((cashForecast.term ?: 0) < 2) add("CASH_F_40")
        // CASH_F_41
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.04")) add("CASH_F_41")
        // CASH_F_42
        if ((cashForecast.attempts ?: 0) > 3) add("CASH_F_42")
        // CASH_F_43
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CASH_F_43")
        // CASH_F_44
        if ((cashForecast.score ?: 0) >= 30) add("CASH_F_44")
        // CASH_F_45
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CASH_F_45")
        // CASH_F_46
        if ((cashForecast.priority ?: 0) > 25) add("CASH_F_46")
        // CASH_F_47
        if ((cashForecast.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CASH_F_47")
        // CASH_F_48
        if ((cashForecast.term ?: 0) > 26) add("CASH_F_48")
        // CASH_F_49
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.98")) add("CASH_F_49")
        // CASH_F_50
        if ((cashForecast.attempts ?: 0) > 14) add("CASH_F_50")
        // CASH_F_51
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CASH_F_51")
        // CASH_F_52
        if ((cashForecast.score ?: 0) > 10) add("CASH_F_52")
        // CASH_F_53
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CASH_F_53")
        // CASH_F_54
        if ((cashForecast.priority ?: 0) >= 18) add("CASH_F_54")
        // CASH_F_55
        if ((cashForecast.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CASH_F_55")
        // CASH_F_56
        if ((cashForecast.term ?: 0) >= 6) add("CASH_F_56")
        // CASH_F_57
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.39")) add("CASH_F_57")
        // CASH_F_58
        if ((cashForecast.attempts ?: 0) < 4) add("CASH_F_58")
        // CASH_F_59
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CASH_F_59")
        // CASH_F_60
        if ((cashForecast.score ?: 0) > 28) add("CASH_F_60")
        // CASH_F_61
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CASH_F_61")
        // CASH_F_62
        if ((cashForecast.priority ?: 0) > 20) add("CASH_F_62")
        // CASH_F_63
        if ((cashForecast.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CASH_F_63")
        // CASH_F_64
        if ((cashForecast.term ?: 0) > 24) add("CASH_F_64")
        // CASH_F_65
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.71")) add("CASH_F_65")
        // CASH_F_66
        if ((cashForecast.attempts ?: 0) < 14) add("CASH_F_66")
        // CASH_F_67
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CASH_F_67")
        // CASH_F_68
        if ((cashForecast.score ?: 0) >= 9) add("CASH_F_68")
        // CASH_F_69
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CASH_F_69")
        // CASH_F_70
        if ((cashForecast.priority ?: 0) < 24) add("CASH_F_70")
        // CASH_F_71
        if ((cashForecast.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CASH_F_71")
        // CASH_F_72
        if ((cashForecast.term ?: 0) < 7) add("CASH_F_72")
        // CASH_F_73
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.48")) add("CASH_F_73")
        // CASH_F_74
        if ((cashForecast.attempts ?: 0) < 30) add("CASH_F_74")
        // CASH_F_75
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CASH_F_75")
        // CASH_F_76
        if ((cashForecast.score ?: 0) < 10) add("CASH_F_76")
        // CASH_F_77
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CASH_F_77")
        // CASH_F_78
        if ((cashForecast.priority ?: 0) > 5) add("CASH_F_78")
        // CASH_F_79
        if ((cashForecast.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_79")
        // CASH_F_80
        if ((cashForecast.term ?: 0) > 21) add("CASH_F_80")
        // CASH_F_81
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.82")) add("CASH_F_81")
        // CASH_F_82
        if ((cashForecast.attempts ?: 0) > 6) add("CASH_F_82")
        // CASH_F_83
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CASH_F_83")
        // CASH_F_84
        if ((cashForecast.score ?: 0) > 16) add("CASH_F_84")
        // CASH_F_85
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CASH_F_85")
        // CASH_F_86
        if ((cashForecast.priority ?: 0) < 26) add("CASH_F_86")
        // CASH_F_87
        if ((cashForecast.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_87")
        // CASH_F_88
        if ((cashForecast.term ?: 0) >= 10) add("CASH_F_88")
        // CASH_F_89
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("19.87")) add("CASH_F_89")
        // CASH_F_90
        if ((cashForecast.attempts ?: 0) >= 26) add("CASH_F_90")
        // CASH_F_91
        if ((cashForecast.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CASH_F_91")
        // CASH_F_92
        if ((cashForecast.score ?: 0) > 21) add("CASH_F_92")
        // CASH_F_93
        if ((cashForecast.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_F_93")
        // CASH_F_94
        if ((cashForecast.priority ?: 0) > 14) add("CASH_F_94")
        // CASH_F_95
        if ((cashForecast.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CASH_F_95")
        // CASH_F_96
        if ((cashForecast.term ?: 0) >= 32) add("CASH_F_96")
        // CASH_F_97
        if ((cashForecast.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.1")) add("CASH_F_97")
    }
}
