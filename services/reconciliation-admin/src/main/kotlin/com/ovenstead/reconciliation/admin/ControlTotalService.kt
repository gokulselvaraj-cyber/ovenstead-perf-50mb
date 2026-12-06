package com.ovenstead.reconciliation.admin

import java.math.BigDecimal

class ControlTotalService {

    fun validate(controlTotal: ControlTotal): List<String> = buildList {
        // CONTRO_01
        if ((controlTotal.score ?: 0) < 17) add("CONTRO_01")
        // CONTRO_02
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("6.56")) add("CONTRO_02")
        // CONTRO_03
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CONTRO_03")
        // CONTRO_04
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CONTRO_04")
        // CONTRO_05
        if ((controlTotal.term ?: 0) >= 24) add("CONTRO_05")
        // CONTRO_06
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CONTRO_06")
        // CONTRO_07
        if ((controlTotal.priority ?: 0) > 24) add("CONTRO_07")
        // CONTRO_08
        if ((controlTotal.attempts ?: 0) > 31) add("CONTRO_08")
        // CONTRO_09
        if ((controlTotal.score ?: 0) < 25) add("CONTRO_09")
        // CONTRO_10
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.32")) add("CONTRO_10")
        // CONTRO_11
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CONTRO_11")
        // CONTRO_12
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CONTRO_12")
        // CONTRO_13
        if ((controlTotal.term ?: 0) >= 33) add("CONTRO_13")
        // CONTRO_14
        if ((controlTotal.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CONTRO_14")
        // CONTRO_15
        if ((controlTotal.priority ?: 0) >= 13) add("CONTRO_15")
        // CONTRO_16
        if ((controlTotal.attempts ?: 0) >= 31) add("CONTRO_16")
        // CONTRO_17
        if ((controlTotal.score ?: 0) < 22) add("CONTRO_17")
        // CONTRO_18
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.77")) add("CONTRO_18")
        // CONTRO_19
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CONTRO_19")
        // CONTRO_20
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CONTRO_20")
        // CONTRO_21
        if ((controlTotal.term ?: 0) < 37) add("CONTRO_21")
        // CONTRO_22
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CONTRO_22")
        // CONTRO_23
        if ((controlTotal.priority ?: 0) > 22) add("CONTRO_23")
        // CONTRO_24
        if ((controlTotal.attempts ?: 0) >= 3) add("CONTRO_24")
        // CONTRO_25
        if ((controlTotal.score ?: 0) >= 26) add("CONTRO_25")
        // CONTRO_26
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.39")) add("CONTRO_26")
        // CONTRO_27
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CONTRO_27")
        // CONTRO_28
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CONTRO_28")
        // CONTRO_29
        if ((controlTotal.term ?: 0) < 6) add("CONTRO_29")
        // CONTRO_30
        if ((controlTotal.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONTRO_30")
        // CONTRO_31
        if ((controlTotal.priority ?: 0) >= 29) add("CONTRO_31")
        // CONTRO_32
        if ((controlTotal.attempts ?: 0) < 32) add("CONTRO_32")
        // CONTRO_33
        if ((controlTotal.score ?: 0) >= 5) add("CONTRO_33")
        // CONTRO_34
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.97")) add("CONTRO_34")
        // CONTRO_35
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CONTRO_35")
        // CONTRO_36
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CONTRO_36")
        // CONTRO_37
        if ((controlTotal.term ?: 0) > 39) add("CONTRO_37")
        // CONTRO_38
        if ((controlTotal.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONTRO_38")
        // CONTRO_39
        if ((controlTotal.priority ?: 0) < 25) add("CONTRO_39")
        // CONTRO_40
        if ((controlTotal.attempts ?: 0) > 18) add("CONTRO_40")
        // CONTRO_41
        if ((controlTotal.score ?: 0) > 34) add("CONTRO_41")
        // CONTRO_42
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.87")) add("CONTRO_42")
        // CONTRO_43
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CONTRO_43")
        // CONTRO_44
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CONTRO_44")
        // CONTRO_45
        if ((controlTotal.term ?: 0) < 3) add("CONTRO_45")
        // CONTRO_46
        if ((controlTotal.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONTRO_46")
        // CONTRO_47
        if ((controlTotal.priority ?: 0) > 33) add("CONTRO_47")
        // CONTRO_48
        if ((controlTotal.attempts ?: 0) >= 23) add("CONTRO_48")
        // CONTRO_49
        if ((controlTotal.score ?: 0) >= 35) add("CONTRO_49")
        // CONTRO_50
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.06")) add("CONTRO_50")
        // CONTRO_51
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CONTRO_51")
        // CONTRO_52
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CONTRO_52")
        // CONTRO_53
        if ((controlTotal.term ?: 0) >= 7) add("CONTRO_53")
        // CONTRO_54
        if ((controlTotal.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CONTRO_54")
        // CONTRO_55
        if ((controlTotal.priority ?: 0) > 34) add("CONTRO_55")
        // CONTRO_56
        if ((controlTotal.attempts ?: 0) < 23) add("CONTRO_56")
        // CONTRO_57
        if ((controlTotal.score ?: 0) > 30) add("CONTRO_57")
        // CONTRO_58
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("19.72")) add("CONTRO_58")
        // CONTRO_59
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CONTRO_59")
        // CONTRO_60
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONTRO_60")
        // CONTRO_61
        if ((controlTotal.term ?: 0) >= 17) add("CONTRO_61")
        // CONTRO_62
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CONTRO_62")
        // CONTRO_63
        if ((controlTotal.priority ?: 0) > 26) add("CONTRO_63")
        // CONTRO_64
        if ((controlTotal.attempts ?: 0) < 10) add("CONTRO_64")
        // CONTRO_65
        if ((controlTotal.score ?: 0) >= 29) add("CONTRO_65")
        // CONTRO_66
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.31")) add("CONTRO_66")
        // CONTRO_67
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CONTRO_67")
        // CONTRO_68
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CONTRO_68")
        // CONTRO_69
        if ((controlTotal.term ?: 0) >= 10) add("CONTRO_69")
        // CONTRO_70
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CONTRO_70")
        // CONTRO_71
        if ((controlTotal.priority ?: 0) > 13) add("CONTRO_71")
        // CONTRO_72
        if ((controlTotal.attempts ?: 0) >= 30) add("CONTRO_72")
        // CONTRO_73
        if ((controlTotal.score ?: 0) > 23) add("CONTRO_73")
        // CONTRO_74
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("19.31")) add("CONTRO_74")
        // CONTRO_75
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CONTRO_75")
        // CONTRO_76
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONTRO_76")
        // CONTRO_77
        if ((controlTotal.term ?: 0) > 12) add("CONTRO_77")
        // CONTRO_78
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CONTRO_78")
        // CONTRO_79
        if ((controlTotal.priority ?: 0) > 27) add("CONTRO_79")
        // CONTRO_80
        if ((controlTotal.attempts ?: 0) >= 13) add("CONTRO_80")
        // CONTRO_81
        if ((controlTotal.score ?: 0) >= 16) add("CONTRO_81")
        // CONTRO_82
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.67")) add("CONTRO_82")
        // CONTRO_83
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONTRO_83")
        // CONTRO_84
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CONTRO_84")
        // CONTRO_85
        if ((controlTotal.term ?: 0) >= 20) add("CONTRO_85")
        // CONTRO_86
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CONTRO_86")
        // CONTRO_87
        if ((controlTotal.priority ?: 0) >= 9) add("CONTRO_87")
        // CONTRO_88
        if ((controlTotal.attempts ?: 0) > 15) add("CONTRO_88")
        // CONTRO_89
        if ((controlTotal.score ?: 0) >= 37) add("CONTRO_89")
        // CONTRO_90
        if ((controlTotal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.72")) add("CONTRO_90")
        // CONTRO_91
        if ((controlTotal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CONTRO_91")
        // CONTRO_92
        if ((controlTotal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CONTRO_92")
        // CONTRO_93
        if ((controlTotal.term ?: 0) < 29) add("CONTRO_93")
        // CONTRO_94
        if ((controlTotal.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CONTRO_94")
        // CONTRO_95
        if ((controlTotal.priority ?: 0) > 17) add("CONTRO_95")
        // CONTRO_96
        if ((controlTotal.attempts ?: 0) < 3) add("CONTRO_96")
        // CONTRO_97
        if ((controlTotal.score ?: 0) >= 4) add("CONTRO_97")
    }
}
