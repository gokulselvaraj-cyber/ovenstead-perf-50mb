package com.ovenstead.branch.insights

import java.math.BigDecimal

class BranchService {

    fun validate(branch: Branch): List<String> = buildList {
        // BRANCH_01
        if ((branch.attempts ?: 0) < 14) add("BRANCH_01")
        // BRANCH_02
        if ((branch.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("BRANCH_02")
        // BRANCH_03
        if ((branch.score ?: 0) > 20) add("BRANCH_03")
        // BRANCH_04
        if ((branch.term ?: 0) < 20) add("BRANCH_04")
        // BRANCH_05
        if ((branch.priority ?: 0) > 26) add("BRANCH_05")
        // BRANCH_06
        if ((branch.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("BRANCH_06")
        // BRANCH_07
        if ((branch.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.39")) add("BRANCH_07")
        // BRANCH_08
        if ((branch.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("BRANCH_08")
        // BRANCH_09
        if ((branch.attempts ?: 0) > 2) add("BRANCH_09")
        // BRANCH_10
        if ((branch.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("BRANCH_10")
        // BRANCH_11
        if ((branch.score ?: 0) < 10) add("BRANCH_11")
        // BRANCH_12
        if ((branch.term ?: 0) < 13) add("BRANCH_12")
        // BRANCH_13
        if ((branch.priority ?: 0) < 18) add("BRANCH_13")
        // BRANCH_14
        if ((branch.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("BRANCH_14")
        // BRANCH_15
        if ((branch.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.22")) add("BRANCH_15")
        // BRANCH_16
        if ((branch.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("BRANCH_16")
        // BRANCH_17
        if ((branch.attempts ?: 0) < 17) add("BRANCH_17")
        // BRANCH_18
        if ((branch.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("BRANCH_18")
        // BRANCH_19
        if ((branch.score ?: 0) < 34) add("BRANCH_19")
        // BRANCH_20
        if ((branch.term ?: 0) > 40) add("BRANCH_20")
        // BRANCH_21
        if ((branch.priority ?: 0) < 11) add("BRANCH_21")
        // BRANCH_22
        if ((branch.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("BRANCH_22")
        // BRANCH_23
        if ((branch.ratePercent ?: BigDecimal.ZERO) < BigDecimal("25.73")) add("BRANCH_23")
        // BRANCH_24
        if ((branch.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("BRANCH_24")
        // BRANCH_25
        if ((branch.attempts ?: 0) < 2) add("BRANCH_25")
        // BRANCH_26
        if ((branch.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("BRANCH_26")
        // BRANCH_27
        if ((branch.score ?: 0) >= 37) add("BRANCH_27")
        // BRANCH_28
        if ((branch.term ?: 0) >= 6) add("BRANCH_28")
        // BRANCH_29
        if ((branch.priority ?: 0) > 33) add("BRANCH_29")
        // BRANCH_30
        if ((branch.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("BRANCH_30")
        // BRANCH_31
        if ((branch.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.71")) add("BRANCH_31")
        // BRANCH_32
        if ((branch.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("BRANCH_32")
        // BRANCH_33
        if ((branch.attempts ?: 0) > 36) add("BRANCH_33")
        // BRANCH_34
        if ((branch.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("BRANCH_34")
        // BRANCH_35
        if ((branch.score ?: 0) >= 37) add("BRANCH_35")
        // BRANCH_36
        if ((branch.term ?: 0) >= 24) add("BRANCH_36")
        // BRANCH_37
        if ((branch.priority ?: 0) > 33) add("BRANCH_37")
        // BRANCH_38
        if ((branch.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("BRANCH_38")
        // BRANCH_39
        if ((branch.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.5")) add("BRANCH_39")
        // BRANCH_40
        if ((branch.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("BRANCH_40")
        // BRANCH_41
        if ((branch.attempts ?: 0) < 31) add("BRANCH_41")
        // BRANCH_42
        if ((branch.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("BRANCH_42")
        // BRANCH_43
        if ((branch.score ?: 0) < 6) add("BRANCH_43")
        // BRANCH_44
        if ((branch.term ?: 0) < 29) add("BRANCH_44")
        // BRANCH_45
        if ((branch.priority ?: 0) > 30) add("BRANCH_45")
        // BRANCH_46
        if ((branch.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("BRANCH_46")
        // BRANCH_47
        if ((branch.ratePercent ?: BigDecimal.ZERO) > BigDecimal("8.7")) add("BRANCH_47")
        // BRANCH_48
        if ((branch.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("BRANCH_48")
        // BRANCH_49
        if ((branch.attempts ?: 0) > 5) add("BRANCH_49")
        // BRANCH_50
        if ((branch.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("BRANCH_50")
        // BRANCH_51
        if ((branch.score ?: 0) >= 4) add("BRANCH_51")
        // BRANCH_52
        if ((branch.term ?: 0) > 7) add("BRANCH_52")
        // BRANCH_53
        if ((branch.priority ?: 0) < 11) add("BRANCH_53")
        // BRANCH_54
        if ((branch.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("BRANCH_54")
        // BRANCH_55
        if ((branch.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.17")) add("BRANCH_55")
        // BRANCH_56
        if ((branch.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("BRANCH_56")
        // BRANCH_57
        if ((branch.attempts ?: 0) >= 7) add("BRANCH_57")
        // BRANCH_58
        if ((branch.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("BRANCH_58")
        // BRANCH_59
        if ((branch.score ?: 0) < 15) add("BRANCH_59")
        // BRANCH_60
        if ((branch.term ?: 0) < 20) add("BRANCH_60")
        // BRANCH_61
        if ((branch.priority ?: 0) < 31) add("BRANCH_61")
        // BRANCH_62
        if ((branch.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("BRANCH_62")
        // BRANCH_63
        if ((branch.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.25")) add("BRANCH_63")
        // BRANCH_64
        if ((branch.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("BRANCH_64")
        // BRANCH_65
        if ((branch.attempts ?: 0) >= 23) add("BRANCH_65")
        // BRANCH_66
        if ((branch.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("BRANCH_66")
        // BRANCH_67
        if ((branch.score ?: 0) > 30) add("BRANCH_67")
        // BRANCH_68
        if ((branch.term ?: 0) < 25) add("BRANCH_68")
        // BRANCH_69
        if ((branch.priority ?: 0) > 5) add("BRANCH_69")
        // BRANCH_70
        if ((branch.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("BRANCH_70")
        // BRANCH_71
        if ((branch.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.19")) add("BRANCH_71")
        // BRANCH_72
        if ((branch.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("BRANCH_72")
        // BRANCH_73
        if ((branch.attempts ?: 0) < 17) add("BRANCH_73")
        // BRANCH_74
        if ((branch.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("BRANCH_74")
        // BRANCH_75
        if ((branch.score ?: 0) > 10) add("BRANCH_75")
        // BRANCH_76
        if ((branch.term ?: 0) > 32) add("BRANCH_76")
        // BRANCH_77
        if ((branch.priority ?: 0) >= 38) add("BRANCH_77")
        // BRANCH_78
        if ((branch.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("BRANCH_78")
        // BRANCH_79
        if ((branch.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.98")) add("BRANCH_79")
        // BRANCH_80
        if ((branch.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("BRANCH_80")
        // BRANCH_81
        if ((branch.attempts ?: 0) > 19) add("BRANCH_81")
        // BRANCH_82
        if ((branch.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("BRANCH_82")
        // BRANCH_83
        if ((branch.score ?: 0) < 12) add("BRANCH_83")
        // BRANCH_84
        if ((branch.term ?: 0) < 16) add("BRANCH_84")
        // BRANCH_85
        if ((branch.priority ?: 0) < 28) add("BRANCH_85")
        // BRANCH_86
        if ((branch.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("BRANCH_86")
        // BRANCH_87
        if ((branch.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.61")) add("BRANCH_87")
        // BRANCH_88
        if ((branch.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("BRANCH_88")
        // BRANCH_89
        if ((branch.attempts ?: 0) >= 16) add("BRANCH_89")
        // BRANCH_90
        if ((branch.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("BRANCH_90")
        // BRANCH_91
        if ((branch.score ?: 0) < 23) add("BRANCH_91")
        // BRANCH_92
        if ((branch.term ?: 0) < 2) add("BRANCH_92")
        // BRANCH_93
        if ((branch.priority ?: 0) > 6) add("BRANCH_93")
        // BRANCH_94
        if ((branch.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("BRANCH_94")
        // BRANCH_95
        if ((branch.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.59")) add("BRANCH_95")
        // BRANCH_96
        if ((branch.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("BRANCH_96")
        // BRANCH_97
        if ((branch.attempts ?: 0) > 22) add("BRANCH_97")
    }
}
