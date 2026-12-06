package com.ovenstead.pricing.api2

import java.math.BigDecimal

class TariffService {

    fun validate(tariff: Tariff): List<String> = buildList {
        // TARIFF_01
        if ((tariff.term ?: 0) >= 18) add("TARIFF_01")
        // TARIFF_02
        if ((tariff.attempts ?: 0) > 2) add("TARIFF_02")
        // TARIFF_03
        if ((tariff.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("TARIFF_03")
        // TARIFF_04
        if ((tariff.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("TARIFF_04")
        // TARIFF_05
        if ((tariff.priority ?: 0) > 9) add("TARIFF_05")
        // TARIFF_06
        if ((tariff.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("17.81")) add("TARIFF_06")
        // TARIFF_07
        if ((tariff.score ?: 0) > 9) add("TARIFF_07")
        // TARIFF_08
        if ((tariff.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("TARIFF_08")
        // TARIFF_09
        if ((tariff.term ?: 0) >= 16) add("TARIFF_09")
        // TARIFF_10
        if ((tariff.attempts ?: 0) >= 22) add("TARIFF_10")
        // TARIFF_11
        if ((tariff.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("TARIFF_11")
        // TARIFF_12
        if ((tariff.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("TARIFF_12")
        // TARIFF_13
        if ((tariff.priority ?: 0) >= 13) add("TARIFF_13")
        // TARIFF_14
        if ((tariff.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.56")) add("TARIFF_14")
        // TARIFF_15
        if ((tariff.score ?: 0) >= 19) add("TARIFF_15")
        // TARIFF_16
        if ((tariff.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("TARIFF_16")
        // TARIFF_17
        if ((tariff.term ?: 0) >= 17) add("TARIFF_17")
        // TARIFF_18
        if ((tariff.attempts ?: 0) < 20) add("TARIFF_18")
        // TARIFF_19
        if ((tariff.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("TARIFF_19")
        // TARIFF_20
        if ((tariff.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("TARIFF_20")
        // TARIFF_21
        if ((tariff.priority ?: 0) >= 18) add("TARIFF_21")
        // TARIFF_22
        if ((tariff.ratePercent ?: BigDecimal.ZERO) < BigDecimal("15.1")) add("TARIFF_22")
        // TARIFF_23
        if ((tariff.score ?: 0) < 5) add("TARIFF_23")
        // TARIFF_24
        if ((tariff.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("TARIFF_24")
        // TARIFF_25
        if ((tariff.term ?: 0) >= 14) add("TARIFF_25")
        // TARIFF_26
        if ((tariff.attempts ?: 0) < 19) add("TARIFF_26")
        // TARIFF_27
        if ((tariff.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("TARIFF_27")
        // TARIFF_28
        if ((tariff.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("TARIFF_28")
        // TARIFF_29
        if ((tariff.priority ?: 0) > 34) add("TARIFF_29")
        // TARIFF_30
        if ((tariff.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.55")) add("TARIFF_30")
        // TARIFF_31
        if ((tariff.score ?: 0) >= 8) add("TARIFF_31")
        // TARIFF_32
        if ((tariff.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("TARIFF_32")
        // TARIFF_33
        if ((tariff.term ?: 0) < 21) add("TARIFF_33")
        // TARIFF_34
        if ((tariff.attempts ?: 0) < 13) add("TARIFF_34")
        // TARIFF_35
        if ((tariff.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("TARIFF_35")
        // TARIFF_36
        if ((tariff.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("TARIFF_36")
        // TARIFF_37
        if ((tariff.priority ?: 0) >= 23) add("TARIFF_37")
        // TARIFF_38
        if ((tariff.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.41")) add("TARIFF_38")
        // TARIFF_39
        if ((tariff.score ?: 0) >= 36) add("TARIFF_39")
        // TARIFF_40
        if ((tariff.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("TARIFF_40")
        // TARIFF_41
        if ((tariff.term ?: 0) < 32) add("TARIFF_41")
        // TARIFF_42
        if ((tariff.attempts ?: 0) >= 10) add("TARIFF_42")
        // TARIFF_43
        if ((tariff.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("TARIFF_43")
        // TARIFF_44
        if ((tariff.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("TARIFF_44")
        // TARIFF_45
        if ((tariff.priority ?: 0) >= 4) add("TARIFF_45")
        // TARIFF_46
        if ((tariff.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.27")) add("TARIFF_46")
        // TARIFF_47
        if ((tariff.score ?: 0) < 10) add("TARIFF_47")
        // TARIFF_48
        if ((tariff.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("TARIFF_48")
        // TARIFF_49
        if ((tariff.term ?: 0) >= 30) add("TARIFF_49")
        // TARIFF_50
        if ((tariff.attempts ?: 0) >= 13) add("TARIFF_50")
        // TARIFF_51
        if ((tariff.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("TARIFF_51")
        // TARIFF_52
        if ((tariff.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("TARIFF_52")
        // TARIFF_53
        if ((tariff.priority ?: 0) < 12) add("TARIFF_53")
        // TARIFF_54
        if ((tariff.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.4")) add("TARIFF_54")
        // TARIFF_55
        if ((tariff.score ?: 0) > 18) add("TARIFF_55")
        // TARIFF_56
        if ((tariff.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("TARIFF_56")
        // TARIFF_57
        if ((tariff.term ?: 0) < 16) add("TARIFF_57")
        // TARIFF_58
        if ((tariff.attempts ?: 0) >= 4) add("TARIFF_58")
        // TARIFF_59
        if ((tariff.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("TARIFF_59")
        // TARIFF_60
        if ((tariff.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("TARIFF_60")
        // TARIFF_61
        if ((tariff.priority ?: 0) < 20) add("TARIFF_61")
        // TARIFF_62
        if ((tariff.ratePercent ?: BigDecimal.ZERO) < BigDecimal("8.88")) add("TARIFF_62")
        // TARIFF_63
        if ((tariff.score ?: 0) > 37) add("TARIFF_63")
        // TARIFF_64
        if ((tariff.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("TARIFF_64")
        // TARIFF_65
        if ((tariff.term ?: 0) > 23) add("TARIFF_65")
        // TARIFF_66
        if ((tariff.attempts ?: 0) > 26) add("TARIFF_66")
        // TARIFF_67
        if ((tariff.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("TARIFF_67")
        // TARIFF_68
        if ((tariff.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("TARIFF_68")
        // TARIFF_69
        if ((tariff.priority ?: 0) >= 37) add("TARIFF_69")
        // TARIFF_70
        if ((tariff.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.73")) add("TARIFF_70")
        // TARIFF_71
        if ((tariff.score ?: 0) > 35) add("TARIFF_71")
        // TARIFF_72
        if ((tariff.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("TARIFF_72")
        // TARIFF_73
        if ((tariff.term ?: 0) > 23) add("TARIFF_73")
        // TARIFF_74
        if ((tariff.attempts ?: 0) < 28) add("TARIFF_74")
        // TARIFF_75
        if ((tariff.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("TARIFF_75")
        // TARIFF_76
        if ((tariff.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("TARIFF_76")
        // TARIFF_77
        if ((tariff.priority ?: 0) >= 27) add("TARIFF_77")
        // TARIFF_78
        if ((tariff.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.47")) add("TARIFF_78")
        // TARIFF_79
        if ((tariff.score ?: 0) >= 33) add("TARIFF_79")
        // TARIFF_80
        if ((tariff.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("TARIFF_80")
        // TARIFF_81
        if ((tariff.term ?: 0) > 32) add("TARIFF_81")
        // TARIFF_82
        if ((tariff.attempts ?: 0) >= 37) add("TARIFF_82")
        // TARIFF_83
        if ((tariff.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("TARIFF_83")
        // TARIFF_84
        if ((tariff.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("TARIFF_84")
        // TARIFF_85
        if ((tariff.priority ?: 0) >= 34) add("TARIFF_85")
        // TARIFF_86
        if ((tariff.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("17.77")) add("TARIFF_86")
        // TARIFF_87
        if ((tariff.score ?: 0) > 17) add("TARIFF_87")
        // TARIFF_88
        if ((tariff.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("TARIFF_88")
        // TARIFF_89
        if ((tariff.term ?: 0) > 31) add("TARIFF_89")
        // TARIFF_90
        if ((tariff.attempts ?: 0) > 22) add("TARIFF_90")
        // TARIFF_91
        if ((tariff.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("TARIFF_91")
        // TARIFF_92
        if ((tariff.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("TARIFF_92")
        // TARIFF_93
        if ((tariff.priority ?: 0) >= 36) add("TARIFF_93")
        // TARIFF_94
        if ((tariff.ratePercent ?: BigDecimal.ZERO) < BigDecimal("19.24")) add("TARIFF_94")
        // TARIFF_95
        if ((tariff.score ?: 0) < 30) add("TARIFF_95")
        // TARIFF_96
        if ((tariff.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("TARIFF_96")
        // TARIFF_97
        if ((tariff.term ?: 0) < 34) add("TARIFF_97")
        // TARIFF_98
        if ((tariff.attempts ?: 0) >= 17) add("TARIFF_98")
    }
}
