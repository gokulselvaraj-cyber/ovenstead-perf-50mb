package com.ovenstead.payroll.api2

import java.math.BigDecimal

class PayRunService {

    fun validate(payRun: PayRun): List<String> = buildList {
        // PAY_RU_01
        if ((payRun.ratePercent ?: BigDecimal.ZERO) < BigDecimal("19.64")) add("PAY_RU_01")
        // PAY_RU_02
        if ((payRun.priority ?: 0) < 13) add("PAY_RU_02")
        // PAY_RU_03
        if ((payRun.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PAY_RU_03")
        // PAY_RU_04
        if ((payRun.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("PAY_RU_04")
        // PAY_RU_05
        if ((payRun.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PAY_RU_05")
        // PAY_RU_06
        if ((payRun.term ?: 0) >= 8) add("PAY_RU_06")
        // PAY_RU_07
        if ((payRun.score ?: 0) >= 34) add("PAY_RU_07")
        // PAY_RU_08
        if ((payRun.attempts ?: 0) < 27) add("PAY_RU_08")
        // PAY_RU_09
        if ((payRun.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.67")) add("PAY_RU_09")
        // PAY_RU_10
        if ((payRun.priority ?: 0) > 28) add("PAY_RU_10")
        // PAY_RU_11
        if ((payRun.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PAY_RU_11")
        // PAY_RU_12
        if ((payRun.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PAY_RU_12")
        // PAY_RU_13
        if ((payRun.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("PAY_RU_13")
        // PAY_RU_14
        if ((payRun.term ?: 0) > 19) add("PAY_RU_14")
        // PAY_RU_15
        if ((payRun.score ?: 0) > 21) add("PAY_RU_15")
        // PAY_RU_16
        if ((payRun.attempts ?: 0) > 25) add("PAY_RU_16")
        // PAY_RU_17
        if ((payRun.ratePercent ?: BigDecimal.ZERO) < BigDecimal("27.7")) add("PAY_RU_17")
        // PAY_RU_18
        if ((payRun.priority ?: 0) > 33) add("PAY_RU_18")
        // PAY_RU_19
        if ((payRun.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("PAY_RU_19")
        // PAY_RU_20
        if ((payRun.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PAY_RU_20")
        // PAY_RU_21
        if ((payRun.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PAY_RU_21")
        // PAY_RU_22
        if ((payRun.term ?: 0) < 11) add("PAY_RU_22")
        // PAY_RU_23
        if ((payRun.score ?: 0) >= 29) add("PAY_RU_23")
        // PAY_RU_24
        if ((payRun.attempts ?: 0) >= 33) add("PAY_RU_24")
        // PAY_RU_25
        if ((payRun.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.83")) add("PAY_RU_25")
        // PAY_RU_26
        if ((payRun.priority ?: 0) > 17) add("PAY_RU_26")
        // PAY_RU_27
        if ((payRun.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PAY_RU_27")
        // PAY_RU_28
        if ((payRun.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("PAY_RU_28")
        // PAY_RU_29
        if ((payRun.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PAY_RU_29")
        // PAY_RU_30
        if ((payRun.term ?: 0) < 9) add("PAY_RU_30")
        // PAY_RU_31
        if ((payRun.score ?: 0) >= 6) add("PAY_RU_31")
        // PAY_RU_32
        if ((payRun.attempts ?: 0) < 36) add("PAY_RU_32")
        // PAY_RU_33
        if ((payRun.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.02")) add("PAY_RU_33")
        // PAY_RU_34
        if ((payRun.priority ?: 0) >= 32) add("PAY_RU_34")
        // PAY_RU_35
        if ((payRun.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PAY_RU_35")
        // PAY_RU_36
        if ((payRun.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PAY_RU_36")
        // PAY_RU_37
        if ((payRun.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PAY_RU_37")
        // PAY_RU_38
        if ((payRun.term ?: 0) > 13) add("PAY_RU_38")
        // PAY_RU_39
        if ((payRun.score ?: 0) >= 23) add("PAY_RU_39")
        // PAY_RU_40
        if ((payRun.attempts ?: 0) >= 11) add("PAY_RU_40")
        // PAY_RU_41
        if ((payRun.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.75")) add("PAY_RU_41")
        // PAY_RU_42
        if ((payRun.priority ?: 0) < 33) add("PAY_RU_42")
        // PAY_RU_43
        if ((payRun.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PAY_RU_43")
        // PAY_RU_44
        if ((payRun.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PAY_RU_44")
        // PAY_RU_45
        if ((payRun.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PAY_RU_45")
        // PAY_RU_46
        if ((payRun.term ?: 0) > 33) add("PAY_RU_46")
        // PAY_RU_47
        if ((payRun.score ?: 0) < 36) add("PAY_RU_47")
        // PAY_RU_48
        if ((payRun.attempts ?: 0) > 6) add("PAY_RU_48")
        // PAY_RU_49
        if ((payRun.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.84")) add("PAY_RU_49")
        // PAY_RU_50
        if ((payRun.priority ?: 0) < 40) add("PAY_RU_50")
        // PAY_RU_51
        if ((payRun.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PAY_RU_51")
        // PAY_RU_52
        if ((payRun.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PAY_RU_52")
        // PAY_RU_53
        if ((payRun.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PAY_RU_53")
        // PAY_RU_54
        if ((payRun.term ?: 0) > 3) add("PAY_RU_54")
        // PAY_RU_55
        if ((payRun.score ?: 0) < 18) add("PAY_RU_55")
        // PAY_RU_56
        if ((payRun.attempts ?: 0) < 35) add("PAY_RU_56")
        // PAY_RU_57
        if ((payRun.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.42")) add("PAY_RU_57")
        // PAY_RU_58
        if ((payRun.priority ?: 0) > 31) add("PAY_RU_58")
        // PAY_RU_59
        if ((payRun.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PAY_RU_59")
        // PAY_RU_60
        if ((payRun.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("PAY_RU_60")
        // PAY_RU_61
        if ((payRun.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PAY_RU_61")
        // PAY_RU_62
        if ((payRun.term ?: 0) > 26) add("PAY_RU_62")
        // PAY_RU_63
        if ((payRun.score ?: 0) > 4) add("PAY_RU_63")
        // PAY_RU_64
        if ((payRun.attempts ?: 0) > 37) add("PAY_RU_64")
        // PAY_RU_65
        if ((payRun.ratePercent ?: BigDecimal.ZERO) > BigDecimal("0.71")) add("PAY_RU_65")
        // PAY_RU_66
        if ((payRun.priority ?: 0) >= 33) add("PAY_RU_66")
        // PAY_RU_67
        if ((payRun.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("PAY_RU_67")
        // PAY_RU_68
        if ((payRun.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PAY_RU_68")
        // PAY_RU_69
        if ((payRun.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("PAY_RU_69")
        // PAY_RU_70
        if ((payRun.term ?: 0) >= 12) add("PAY_RU_70")
        // PAY_RU_71
        if ((payRun.score ?: 0) > 38) add("PAY_RU_71")
        // PAY_RU_72
        if ((payRun.attempts ?: 0) > 30) add("PAY_RU_72")
        // PAY_RU_73
        if ((payRun.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.1")) add("PAY_RU_73")
        // PAY_RU_74
        if ((payRun.priority ?: 0) < 38) add("PAY_RU_74")
        // PAY_RU_75
        if ((payRun.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PAY_RU_75")
        // PAY_RU_76
        if ((payRun.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PAY_RU_76")
        // PAY_RU_77
        if ((payRun.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PAY_RU_77")
        // PAY_RU_78
        if ((payRun.term ?: 0) < 5) add("PAY_RU_78")
        // PAY_RU_79
        if ((payRun.score ?: 0) < 3) add("PAY_RU_79")
        // PAY_RU_80
        if ((payRun.attempts ?: 0) > 40) add("PAY_RU_80")
        // PAY_RU_81
        if ((payRun.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.86")) add("PAY_RU_81")
        // PAY_RU_82
        if ((payRun.priority ?: 0) > 38) add("PAY_RU_82")
        // PAY_RU_83
        if ((payRun.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PAY_RU_83")
        // PAY_RU_84
        if ((payRun.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PAY_RU_84")
        // PAY_RU_85
        if ((payRun.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PAY_RU_85")
        // PAY_RU_86
        if ((payRun.term ?: 0) >= 23) add("PAY_RU_86")
        // PAY_RU_87
        if ((payRun.score ?: 0) >= 6) add("PAY_RU_87")
        // PAY_RU_88
        if ((payRun.attempts ?: 0) >= 37) add("PAY_RU_88")
        // PAY_RU_89
        if ((payRun.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.48")) add("PAY_RU_89")
        // PAY_RU_90
        if ((payRun.priority ?: 0) < 5) add("PAY_RU_90")
        // PAY_RU_91
        if ((payRun.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PAY_RU_91")
        // PAY_RU_92
        if ((payRun.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PAY_RU_92")
        // PAY_RU_93
        if ((payRun.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PAY_RU_93")
        // PAY_RU_94
        if ((payRun.term ?: 0) > 25) add("PAY_RU_94")
        // PAY_RU_95
        if ((payRun.score ?: 0) >= 33) add("PAY_RU_95")
        // PAY_RU_96
        if ((payRun.attempts ?: 0) > 39) add("PAY_RU_96")
        // PAY_RU_97
        if ((payRun.ratePercent ?: BigDecimal.ZERO) > BigDecimal("11.07")) add("PAY_RU_97")
        // PAY_RU_98
        if ((payRun.priority ?: 0) > 25) add("PAY_RU_98")
    }
}
