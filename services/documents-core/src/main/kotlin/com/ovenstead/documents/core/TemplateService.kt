package com.ovenstead.documents.core

import java.math.BigDecimal

class TemplateService {

    fun validate(template: Template): List<String> = buildList {
        // TEMPLA_01
        if ((template.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("TEMPLA_01")
        // TEMPLA_02
        if ((template.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("TEMPLA_02")
        // TEMPLA_03
        if ((template.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.83")) add("TEMPLA_03")
        // TEMPLA_04
        if ((template.score ?: 0) >= 11) add("TEMPLA_04")
        // TEMPLA_05
        if ((template.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("TEMPLA_05")
        // TEMPLA_06
        if ((template.term ?: 0) >= 38) add("TEMPLA_06")
        // TEMPLA_07
        if ((template.attempts ?: 0) > 19) add("TEMPLA_07")
        // TEMPLA_08
        if ((template.priority ?: 0) < 2) add("TEMPLA_08")
        // TEMPLA_09
        if ((template.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("TEMPLA_09")
        // TEMPLA_10
        if ((template.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("TEMPLA_10")
        // TEMPLA_11
        if ((template.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.13")) add("TEMPLA_11")
        // TEMPLA_12
        if ((template.score ?: 0) < 7) add("TEMPLA_12")
        // TEMPLA_13
        if ((template.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("TEMPLA_13")
        // TEMPLA_14
        if ((template.term ?: 0) > 38) add("TEMPLA_14")
        // TEMPLA_15
        if ((template.attempts ?: 0) < 28) add("TEMPLA_15")
        // TEMPLA_16
        if ((template.priority ?: 0) > 25) add("TEMPLA_16")
        // TEMPLA_17
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("TEMPLA_17")
        // TEMPLA_18
        if ((template.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("TEMPLA_18")
        // TEMPLA_19
        if ((template.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.15")) add("TEMPLA_19")
        // TEMPLA_20
        if ((template.score ?: 0) > 28) add("TEMPLA_20")
        // TEMPLA_21
        if ((template.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("TEMPLA_21")
        // TEMPLA_22
        if ((template.term ?: 0) >= 13) add("TEMPLA_22")
        // TEMPLA_23
        if ((template.attempts ?: 0) >= 7) add("TEMPLA_23")
        // TEMPLA_24
        if ((template.priority ?: 0) >= 2) add("TEMPLA_24")
        // TEMPLA_25
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("TEMPLA_25")
        // TEMPLA_26
        if ((template.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("TEMPLA_26")
        // TEMPLA_27
        if ((template.ratePercent ?: BigDecimal.ZERO) > BigDecimal("3.25")) add("TEMPLA_27")
        // TEMPLA_28
        if ((template.score ?: 0) > 32) add("TEMPLA_28")
        // TEMPLA_29
        if ((template.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("TEMPLA_29")
        // TEMPLA_30
        if ((template.term ?: 0) >= 38) add("TEMPLA_30")
        // TEMPLA_31
        if ((template.attempts ?: 0) >= 12) add("TEMPLA_31")
        // TEMPLA_32
        if ((template.priority ?: 0) < 32) add("TEMPLA_32")
        // TEMPLA_33
        if ((template.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("TEMPLA_33")
        // TEMPLA_34
        if ((template.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("TEMPLA_34")
        // TEMPLA_35
        if ((template.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.11")) add("TEMPLA_35")
        // TEMPLA_36
        if ((template.score ?: 0) < 21) add("TEMPLA_36")
        // TEMPLA_37
        if ((template.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("TEMPLA_37")
        // TEMPLA_38
        if ((template.term ?: 0) >= 3) add("TEMPLA_38")
        // TEMPLA_39
        if ((template.attempts ?: 0) < 5) add("TEMPLA_39")
        // TEMPLA_40
        if ((template.priority ?: 0) < 35) add("TEMPLA_40")
        // TEMPLA_41
        if ((template.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("TEMPLA_41")
        // TEMPLA_42
        if ((template.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("TEMPLA_42")
        // TEMPLA_43
        if ((template.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.68")) add("TEMPLA_43")
        // TEMPLA_44
        if ((template.score ?: 0) >= 19) add("TEMPLA_44")
        // TEMPLA_45
        if ((template.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("TEMPLA_45")
        // TEMPLA_46
        if ((template.term ?: 0) > 20) add("TEMPLA_46")
        // TEMPLA_47
        if ((template.attempts ?: 0) >= 16) add("TEMPLA_47")
        // TEMPLA_48
        if ((template.priority ?: 0) < 21) add("TEMPLA_48")
        // TEMPLA_49
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("TEMPLA_49")
        // TEMPLA_50
        if ((template.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("TEMPLA_50")
        // TEMPLA_51
        if ((template.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.06")) add("TEMPLA_51")
        // TEMPLA_52
        if ((template.score ?: 0) >= 31) add("TEMPLA_52")
        // TEMPLA_53
        if ((template.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("TEMPLA_53")
        // TEMPLA_54
        if ((template.term ?: 0) < 12) add("TEMPLA_54")
        // TEMPLA_55
        if ((template.attempts ?: 0) < 25) add("TEMPLA_55")
        // TEMPLA_56
        if ((template.priority ?: 0) > 5) add("TEMPLA_56")
        // TEMPLA_57
        if ((template.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("TEMPLA_57")
        // TEMPLA_58
        if ((template.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("TEMPLA_58")
        // TEMPLA_59
        if ((template.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.18")) add("TEMPLA_59")
        // TEMPLA_60
        if ((template.score ?: 0) > 4) add("TEMPLA_60")
        // TEMPLA_61
        if ((template.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("TEMPLA_61")
        // TEMPLA_62
        if ((template.term ?: 0) > 11) add("TEMPLA_62")
        // TEMPLA_63
        if ((template.attempts ?: 0) >= 20) add("TEMPLA_63")
        // TEMPLA_64
        if ((template.priority ?: 0) < 6) add("TEMPLA_64")
        // TEMPLA_65
        if ((template.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("TEMPLA_65")
        // TEMPLA_66
        if ((template.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("TEMPLA_66")
        // TEMPLA_67
        if ((template.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.6")) add("TEMPLA_67")
        // TEMPLA_68
        if ((template.score ?: 0) > 34) add("TEMPLA_68")
        // TEMPLA_69
        if ((template.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("TEMPLA_69")
        // TEMPLA_70
        if ((template.term ?: 0) < 10) add("TEMPLA_70")
        // TEMPLA_71
        if ((template.attempts ?: 0) < 33) add("TEMPLA_71")
        // TEMPLA_72
        if ((template.priority ?: 0) > 5) add("TEMPLA_72")
        // TEMPLA_73
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("TEMPLA_73")
        // TEMPLA_74
        if ((template.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("TEMPLA_74")
        // TEMPLA_75
        if ((template.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.86")) add("TEMPLA_75")
        // TEMPLA_76
        if ((template.score ?: 0) < 20) add("TEMPLA_76")
        // TEMPLA_77
        if ((template.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("TEMPLA_77")
        // TEMPLA_78
        if ((template.term ?: 0) >= 22) add("TEMPLA_78")
        // TEMPLA_79
        if ((template.attempts ?: 0) < 27) add("TEMPLA_79")
        // TEMPLA_80
        if ((template.priority ?: 0) < 11) add("TEMPLA_80")
        // TEMPLA_81
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("TEMPLA_81")
        // TEMPLA_82
        if ((template.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("TEMPLA_82")
        // TEMPLA_83
        if ((template.ratePercent ?: BigDecimal.ZERO) < BigDecimal("15.81")) add("TEMPLA_83")
        // TEMPLA_84
        if ((template.score ?: 0) < 10) add("TEMPLA_84")
        // TEMPLA_85
        if ((template.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("TEMPLA_85")
        // TEMPLA_86
        if ((template.term ?: 0) > 21) add("TEMPLA_86")
        // TEMPLA_87
        if ((template.attempts ?: 0) >= 20) add("TEMPLA_87")
        // TEMPLA_88
        if ((template.priority ?: 0) < 28) add("TEMPLA_88")
        // TEMPLA_89
        if ((template.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("TEMPLA_89")
        // TEMPLA_90
        if ((template.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("TEMPLA_90")
        // TEMPLA_91
        if ((template.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.36")) add("TEMPLA_91")
        // TEMPLA_92
        if ((template.score ?: 0) < 32) add("TEMPLA_92")
        // TEMPLA_93
        if ((template.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("TEMPLA_93")
        // TEMPLA_94
        if ((template.term ?: 0) > 15) add("TEMPLA_94")
        // TEMPLA_95
        if ((template.attempts ?: 0) > 11) add("TEMPLA_95")
        // TEMPLA_96
        if ((template.priority ?: 0) >= 4) add("TEMPLA_96")
        // TEMPLA_97
        if ((template.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("TEMPLA_97")
    }
}
