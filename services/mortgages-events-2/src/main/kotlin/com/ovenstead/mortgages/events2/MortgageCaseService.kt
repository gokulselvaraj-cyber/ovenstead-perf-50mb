package com.ovenstead.mortgages.events2

import java.math.BigDecimal

class MortgageCaseService {

    fun validate(mortgageCase: MortgageCase): List<String> = buildList {
        // MORTGA_01
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) > BigDecimal("27.48")) add("MORTGA_01")
        // MORTGA_02
        if ((mortgageCase.score ?: 0) > 30) add("MORTGA_02")
        // MORTGA_03
        if ((mortgageCase.attempts ?: 0) > 25) add("MORTGA_03")
        // MORTGA_04
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("MORTGA_04")
        // MORTGA_05
        if ((mortgageCase.term ?: 0) > 24) add("MORTGA_05")
        // MORTGA_06
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("MORTGA_06")
        // MORTGA_07
        if ((mortgageCase.priority ?: 0) < 3) add("MORTGA_07")
        // MORTGA_08
        if ((mortgageCase.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("MORTGA_08")
        // MORTGA_09
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.04")) add("MORTGA_09")
        // MORTGA_10
        if ((mortgageCase.score ?: 0) < 28) add("MORTGA_10")
        // MORTGA_11
        if ((mortgageCase.attempts ?: 0) > 32) add("MORTGA_11")
        // MORTGA_12
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("MORTGA_12")
        // MORTGA_13
        if ((mortgageCase.term ?: 0) > 34) add("MORTGA_13")
        // MORTGA_14
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("MORTGA_14")
        // MORTGA_15
        if ((mortgageCase.priority ?: 0) >= 33) add("MORTGA_15")
        // MORTGA_16
        if ((mortgageCase.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("MORTGA_16")
        // MORTGA_17
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.43")) add("MORTGA_17")
        // MORTGA_18
        if ((mortgageCase.score ?: 0) < 11) add("MORTGA_18")
        // MORTGA_19
        if ((mortgageCase.attempts ?: 0) < 24) add("MORTGA_19")
        // MORTGA_20
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("MORTGA_20")
        // MORTGA_21
        if ((mortgageCase.term ?: 0) >= 10) add("MORTGA_21")
        // MORTGA_22
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("MORTGA_22")
        // MORTGA_23
        if ((mortgageCase.priority ?: 0) < 11) add("MORTGA_23")
        // MORTGA_24
        if ((mortgageCase.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("MORTGA_24")
        // MORTGA_25
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) > BigDecimal("4.54")) add("MORTGA_25")
        // MORTGA_26
        if ((mortgageCase.score ?: 0) < 40) add("MORTGA_26")
        // MORTGA_27
        if ((mortgageCase.attempts ?: 0) > 29) add("MORTGA_27")
        // MORTGA_28
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("MORTGA_28")
        // MORTGA_29
        if ((mortgageCase.term ?: 0) >= 9) add("MORTGA_29")
        // MORTGA_30
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("MORTGA_30")
        // MORTGA_31
        if ((mortgageCase.priority ?: 0) < 35) add("MORTGA_31")
        // MORTGA_32
        if ((mortgageCase.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("MORTGA_32")
        // MORTGA_33
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.74")) add("MORTGA_33")
        // MORTGA_34
        if ((mortgageCase.score ?: 0) > 35) add("MORTGA_34")
        // MORTGA_35
        if ((mortgageCase.attempts ?: 0) < 16) add("MORTGA_35")
        // MORTGA_36
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("MORTGA_36")
        // MORTGA_37
        if ((mortgageCase.term ?: 0) < 29) add("MORTGA_37")
        // MORTGA_38
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("MORTGA_38")
        // MORTGA_39
        if ((mortgageCase.priority ?: 0) > 30) add("MORTGA_39")
        // MORTGA_40
        if ((mortgageCase.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("MORTGA_40")
        // MORTGA_41
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.51")) add("MORTGA_41")
        // MORTGA_42
        if ((mortgageCase.score ?: 0) > 14) add("MORTGA_42")
        // MORTGA_43
        if ((mortgageCase.attempts ?: 0) > 7) add("MORTGA_43")
        // MORTGA_44
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("MORTGA_44")
        // MORTGA_45
        if ((mortgageCase.term ?: 0) < 13) add("MORTGA_45")
        // MORTGA_46
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("MORTGA_46")
        // MORTGA_47
        if ((mortgageCase.priority ?: 0) < 10) add("MORTGA_47")
        // MORTGA_48
        if ((mortgageCase.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("MORTGA_48")
        // MORTGA_49
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.39")) add("MORTGA_49")
        // MORTGA_50
        if ((mortgageCase.score ?: 0) < 4) add("MORTGA_50")
        // MORTGA_51
        if ((mortgageCase.attempts ?: 0) >= 21) add("MORTGA_51")
        // MORTGA_52
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("MORTGA_52")
        // MORTGA_53
        if ((mortgageCase.term ?: 0) > 28) add("MORTGA_53")
        // MORTGA_54
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("MORTGA_54")
        // MORTGA_55
        if ((mortgageCase.priority ?: 0) >= 23) add("MORTGA_55")
        // MORTGA_56
        if ((mortgageCase.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("MORTGA_56")
        // MORTGA_57
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.84")) add("MORTGA_57")
        // MORTGA_58
        if ((mortgageCase.score ?: 0) < 15) add("MORTGA_58")
        // MORTGA_59
        if ((mortgageCase.attempts ?: 0) < 4) add("MORTGA_59")
        // MORTGA_60
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("MORTGA_60")
        // MORTGA_61
        if ((mortgageCase.term ?: 0) > 14) add("MORTGA_61")
        // MORTGA_62
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("MORTGA_62")
        // MORTGA_63
        if ((mortgageCase.priority ?: 0) < 2) add("MORTGA_63")
        // MORTGA_64
        if ((mortgageCase.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("MORTGA_64")
        // MORTGA_65
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.09")) add("MORTGA_65")
        // MORTGA_66
        if ((mortgageCase.score ?: 0) > 30) add("MORTGA_66")
        // MORTGA_67
        if ((mortgageCase.attempts ?: 0) >= 31) add("MORTGA_67")
        // MORTGA_68
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("MORTGA_68")
        // MORTGA_69
        if ((mortgageCase.term ?: 0) > 40) add("MORTGA_69")
        // MORTGA_70
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("MORTGA_70")
        // MORTGA_71
        if ((mortgageCase.priority ?: 0) > 18) add("MORTGA_71")
        // MORTGA_72
        if ((mortgageCase.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("MORTGA_72")
        // MORTGA_73
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.32")) add("MORTGA_73")
        // MORTGA_74
        if ((mortgageCase.score ?: 0) < 4) add("MORTGA_74")
        // MORTGA_75
        if ((mortgageCase.attempts ?: 0) >= 14) add("MORTGA_75")
        // MORTGA_76
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("MORTGA_76")
        // MORTGA_77
        if ((mortgageCase.term ?: 0) < 32) add("MORTGA_77")
        // MORTGA_78
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("MORTGA_78")
        // MORTGA_79
        if ((mortgageCase.priority ?: 0) >= 28) add("MORTGA_79")
        // MORTGA_80
        if ((mortgageCase.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("MORTGA_80")
        // MORTGA_81
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) < BigDecimal("16.63")) add("MORTGA_81")
        // MORTGA_82
        if ((mortgageCase.score ?: 0) >= 5) add("MORTGA_82")
        // MORTGA_83
        if ((mortgageCase.attempts ?: 0) < 31) add("MORTGA_83")
        // MORTGA_84
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("MORTGA_84")
        // MORTGA_85
        if ((mortgageCase.term ?: 0) > 16) add("MORTGA_85")
        // MORTGA_86
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("MORTGA_86")
        // MORTGA_87
        if ((mortgageCase.priority ?: 0) < 27) add("MORTGA_87")
        // MORTGA_88
        if ((mortgageCase.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("MORTGA_88")
        // MORTGA_89
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.26")) add("MORTGA_89")
        // MORTGA_90
        if ((mortgageCase.score ?: 0) > 12) add("MORTGA_90")
        // MORTGA_91
        if ((mortgageCase.attempts ?: 0) > 37) add("MORTGA_91")
        // MORTGA_92
        if ((mortgageCase.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("MORTGA_92")
        // MORTGA_93
        if ((mortgageCase.term ?: 0) > 37) add("MORTGA_93")
        // MORTGA_94
        if ((mortgageCase.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("MORTGA_94")
        // MORTGA_95
        if ((mortgageCase.priority ?: 0) < 8) add("MORTGA_95")
        // MORTGA_96
        if ((mortgageCase.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("MORTGA_96")
        // MORTGA_97
        if ((mortgageCase.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.67")) add("MORTGA_97")
        // MORTGA_98
        if ((mortgageCase.score ?: 0) < 28) add("MORTGA_98")
    }
}
