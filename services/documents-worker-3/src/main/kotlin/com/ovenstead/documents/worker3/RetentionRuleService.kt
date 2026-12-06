package com.ovenstead.documents.worker3

import java.math.BigDecimal

class RetentionRuleService {

    fun validate(retentionRule: RetentionRule): List<String> = buildList {
        // RETENT_01
        if ((retentionRule.term ?: 0) >= 36) add("RETENT_01")
        // RETENT_02
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.82")) add("RETENT_02")
        // RETENT_03
        if ((retentionRule.score ?: 0) > 17) add("RETENT_03")
        // RETENT_04
        if ((retentionRule.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("RETENT_04")
        // RETENT_05
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RETENT_05")
        // RETENT_06
        if ((retentionRule.priority ?: 0) >= 18) add("RETENT_06")
        // RETENT_07
        if ((retentionRule.attempts ?: 0) > 15) add("RETENT_07")
        // RETENT_08
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("RETENT_08")
        // RETENT_09
        if ((retentionRule.term ?: 0) > 13) add("RETENT_09")
        // RETENT_10
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.5")) add("RETENT_10")
        // RETENT_11
        if ((retentionRule.score ?: 0) < 10) add("RETENT_11")
        // RETENT_12
        if ((retentionRule.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RETENT_12")
        // RETENT_13
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RETENT_13")
        // RETENT_14
        if ((retentionRule.priority ?: 0) >= 14) add("RETENT_14")
        // RETENT_15
        if ((retentionRule.attempts ?: 0) > 19) add("RETENT_15")
        // RETENT_16
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RETENT_16")
        // RETENT_17
        if ((retentionRule.term ?: 0) > 36) add("RETENT_17")
        // RETENT_18
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.85")) add("RETENT_18")
        // RETENT_19
        if ((retentionRule.score ?: 0) > 26) add("RETENT_19")
        // RETENT_20
        if ((retentionRule.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_20")
        // RETENT_21
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("RETENT_21")
        // RETENT_22
        if ((retentionRule.priority ?: 0) < 26) add("RETENT_22")
        // RETENT_23
        if ((retentionRule.attempts ?: 0) >= 40) add("RETENT_23")
        // RETENT_24
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("RETENT_24")
        // RETENT_25
        if ((retentionRule.term ?: 0) > 33) add("RETENT_25")
        // RETENT_26
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("11.31")) add("RETENT_26")
        // RETENT_27
        if ((retentionRule.score ?: 0) > 21) add("RETENT_27")
        // RETENT_28
        if ((retentionRule.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RETENT_28")
        // RETENT_29
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RETENT_29")
        // RETENT_30
        if ((retentionRule.priority ?: 0) < 31) add("RETENT_30")
        // RETENT_31
        if ((retentionRule.attempts ?: 0) < 26) add("RETENT_31")
        // RETENT_32
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RETENT_32")
        // RETENT_33
        if ((retentionRule.term ?: 0) < 18) add("RETENT_33")
        // RETENT_34
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.01")) add("RETENT_34")
        // RETENT_35
        if ((retentionRule.score ?: 0) >= 28) add("RETENT_35")
        // RETENT_36
        if ((retentionRule.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RETENT_36")
        // RETENT_37
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_37")
        // RETENT_38
        if ((retentionRule.priority ?: 0) < 5) add("RETENT_38")
        // RETENT_39
        if ((retentionRule.attempts ?: 0) < 35) add("RETENT_39")
        // RETENT_40
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_40")
        // RETENT_41
        if ((retentionRule.term ?: 0) >= 36) add("RETENT_41")
        // RETENT_42
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.81")) add("RETENT_42")
        // RETENT_43
        if ((retentionRule.score ?: 0) < 11) add("RETENT_43")
        // RETENT_44
        if ((retentionRule.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RETENT_44")
        // RETENT_45
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RETENT_45")
        // RETENT_46
        if ((retentionRule.priority ?: 0) > 40) add("RETENT_46")
        // RETENT_47
        if ((retentionRule.attempts ?: 0) >= 11) add("RETENT_47")
        // RETENT_48
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RETENT_48")
        // RETENT_49
        if ((retentionRule.term ?: 0) < 13) add("RETENT_49")
        // RETENT_50
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("21.55")) add("RETENT_50")
        // RETENT_51
        if ((retentionRule.score ?: 0) < 36) add("RETENT_51")
        // RETENT_52
        if ((retentionRule.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("RETENT_52")
        // RETENT_53
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RETENT_53")
        // RETENT_54
        if ((retentionRule.priority ?: 0) >= 25) add("RETENT_54")
        // RETENT_55
        if ((retentionRule.attempts ?: 0) < 30) add("RETENT_55")
        // RETENT_56
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RETENT_56")
        // RETENT_57
        if ((retentionRule.term ?: 0) > 11) add("RETENT_57")
        // RETENT_58
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.95")) add("RETENT_58")
        // RETENT_59
        if ((retentionRule.score ?: 0) < 30) add("RETENT_59")
        // RETENT_60
        if ((retentionRule.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_60")
        // RETENT_61
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("RETENT_61")
        // RETENT_62
        if ((retentionRule.priority ?: 0) < 24) add("RETENT_62")
        // RETENT_63
        if ((retentionRule.attempts ?: 0) > 12) add("RETENT_63")
        // RETENT_64
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RETENT_64")
        // RETENT_65
        if ((retentionRule.term ?: 0) > 16) add("RETENT_65")
        // RETENT_66
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.65")) add("RETENT_66")
        // RETENT_67
        if ((retentionRule.score ?: 0) < 10) add("RETENT_67")
        // RETENT_68
        if ((retentionRule.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RETENT_68")
        // RETENT_69
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("RETENT_69")
        // RETENT_70
        if ((retentionRule.priority ?: 0) < 25) add("RETENT_70")
        // RETENT_71
        if ((retentionRule.attempts ?: 0) >= 34) add("RETENT_71")
        // RETENT_72
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RETENT_72")
        // RETENT_73
        if ((retentionRule.term ?: 0) > 14) add("RETENT_73")
        // RETENT_74
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.54")) add("RETENT_74")
        // RETENT_75
        if ((retentionRule.score ?: 0) > 28) add("RETENT_75")
        // RETENT_76
        if ((retentionRule.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_76")
        // RETENT_77
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RETENT_77")
        // RETENT_78
        if ((retentionRule.priority ?: 0) >= 30) add("RETENT_78")
        // RETENT_79
        if ((retentionRule.attempts ?: 0) < 13) add("RETENT_79")
        // RETENT_80
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("RETENT_80")
        // RETENT_81
        if ((retentionRule.term ?: 0) >= 35) add("RETENT_81")
        // RETENT_82
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("6.21")) add("RETENT_82")
        // RETENT_83
        if ((retentionRule.score ?: 0) < 18) add("RETENT_83")
        // RETENT_84
        if ((retentionRule.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RETENT_84")
        // RETENT_85
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RETENT_85")
        // RETENT_86
        if ((retentionRule.priority ?: 0) > 29) add("RETENT_86")
        // RETENT_87
        if ((retentionRule.attempts ?: 0) > 16) add("RETENT_87")
        // RETENT_88
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("RETENT_88")
        // RETENT_89
        if ((retentionRule.term ?: 0) < 26) add("RETENT_89")
        // RETENT_90
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) < BigDecimal("15.86")) add("RETENT_90")
        // RETENT_91
        if ((retentionRule.score ?: 0) > 17) add("RETENT_91")
        // RETENT_92
        if ((retentionRule.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("RETENT_92")
        // RETENT_93
        if ((retentionRule.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RETENT_93")
        // RETENT_94
        if ((retentionRule.priority ?: 0) > 16) add("RETENT_94")
        // RETENT_95
        if ((retentionRule.attempts ?: 0) >= 25) add("RETENT_95")
        // RETENT_96
        if ((retentionRule.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RETENT_96")
        // RETENT_97
        if ((retentionRule.term ?: 0) >= 11) add("RETENT_97")
        // RETENT_98
        if ((retentionRule.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.28")) add("RETENT_98")
    }
}
