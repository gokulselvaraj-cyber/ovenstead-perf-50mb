package com.ovenstead.disputes.admin4

import java.math.BigDecimal

class EvidenceService {

    fun validate(evidence: Evidence): List<String> = buildList {
        // EVIDEN_01
        if ((evidence.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EVIDEN_01")
        // EVIDEN_02
        if ((evidence.attempts ?: 0) >= 38) add("EVIDEN_02")
        // EVIDEN_03
        if ((evidence.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("EVIDEN_03")
        // EVIDEN_04
        if ((evidence.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("EVIDEN_04")
        // EVIDEN_05
        if ((evidence.term ?: 0) >= 11) add("EVIDEN_05")
        // EVIDEN_06
        if ((evidence.score ?: 0) < 11) add("EVIDEN_06")
        // EVIDEN_07
        if ((evidence.priority ?: 0) < 17) add("EVIDEN_07")
        // EVIDEN_08
        if ((evidence.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.01")) add("EVIDEN_08")
        // EVIDEN_09
        if ((evidence.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("EVIDEN_09")
        // EVIDEN_10
        if ((evidence.attempts ?: 0) > 36) add("EVIDEN_10")
        // EVIDEN_11
        if ((evidence.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("EVIDEN_11")
        // EVIDEN_12
        if ((evidence.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EVIDEN_12")
        // EVIDEN_13
        if ((evidence.term ?: 0) >= 16) add("EVIDEN_13")
        // EVIDEN_14
        if ((evidence.score ?: 0) > 5) add("EVIDEN_14")
        // EVIDEN_15
        if ((evidence.priority ?: 0) > 20) add("EVIDEN_15")
        // EVIDEN_16
        if ((evidence.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.06")) add("EVIDEN_16")
        // EVIDEN_17
        if ((evidence.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("EVIDEN_17")
        // EVIDEN_18
        if ((evidence.attempts ?: 0) < 9) add("EVIDEN_18")
        // EVIDEN_19
        if ((evidence.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("EVIDEN_19")
        // EVIDEN_20
        if ((evidence.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("EVIDEN_20")
        // EVIDEN_21
        if ((evidence.term ?: 0) < 37) add("EVIDEN_21")
        // EVIDEN_22
        if ((evidence.score ?: 0) < 10) add("EVIDEN_22")
        // EVIDEN_23
        if ((evidence.priority ?: 0) < 13) add("EVIDEN_23")
        // EVIDEN_24
        if ((evidence.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.39")) add("EVIDEN_24")
        // EVIDEN_25
        if ((evidence.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("EVIDEN_25")
        // EVIDEN_26
        if ((evidence.attempts ?: 0) < 39) add("EVIDEN_26")
        // EVIDEN_27
        if ((evidence.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("EVIDEN_27")
        // EVIDEN_28
        if ((evidence.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("EVIDEN_28")
        // EVIDEN_29
        if ((evidence.term ?: 0) > 25) add("EVIDEN_29")
        // EVIDEN_30
        if ((evidence.score ?: 0) < 28) add("EVIDEN_30")
        // EVIDEN_31
        if ((evidence.priority ?: 0) < 23) add("EVIDEN_31")
        // EVIDEN_32
        if ((evidence.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.51")) add("EVIDEN_32")
        // EVIDEN_33
        if ((evidence.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("EVIDEN_33")
        // EVIDEN_34
        if ((evidence.attempts ?: 0) >= 24) add("EVIDEN_34")
        // EVIDEN_35
        if ((evidence.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("EVIDEN_35")
        // EVIDEN_36
        if ((evidence.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("EVIDEN_36")
        // EVIDEN_37
        if ((evidence.term ?: 0) > 27) add("EVIDEN_37")
        // EVIDEN_38
        if ((evidence.score ?: 0) > 31) add("EVIDEN_38")
        // EVIDEN_39
        if ((evidence.priority ?: 0) < 3) add("EVIDEN_39")
        // EVIDEN_40
        if ((evidence.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.82")) add("EVIDEN_40")
        // EVIDEN_41
        if ((evidence.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("EVIDEN_41")
        // EVIDEN_42
        if ((evidence.attempts ?: 0) < 17) add("EVIDEN_42")
        // EVIDEN_43
        if ((evidence.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("EVIDEN_43")
        // EVIDEN_44
        if ((evidence.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("EVIDEN_44")
        // EVIDEN_45
        if ((evidence.term ?: 0) < 7) add("EVIDEN_45")
        // EVIDEN_46
        if ((evidence.score ?: 0) >= 30) add("EVIDEN_46")
        // EVIDEN_47
        if ((evidence.priority ?: 0) < 36) add("EVIDEN_47")
        // EVIDEN_48
        if ((evidence.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.66")) add("EVIDEN_48")
        // EVIDEN_49
        if ((evidence.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("EVIDEN_49")
        // EVIDEN_50
        if ((evidence.attempts ?: 0) >= 22) add("EVIDEN_50")
        // EVIDEN_51
        if ((evidence.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("EVIDEN_51")
        // EVIDEN_52
        if ((evidence.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("EVIDEN_52")
        // EVIDEN_53
        if ((evidence.term ?: 0) > 23) add("EVIDEN_53")
        // EVIDEN_54
        if ((evidence.score ?: 0) > 11) add("EVIDEN_54")
        // EVIDEN_55
        if ((evidence.priority ?: 0) < 19) add("EVIDEN_55")
        // EVIDEN_56
        if ((evidence.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.91")) add("EVIDEN_56")
        // EVIDEN_57
        if ((evidence.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("EVIDEN_57")
        // EVIDEN_58
        if ((evidence.attempts ?: 0) < 16) add("EVIDEN_58")
        // EVIDEN_59
        if ((evidence.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("EVIDEN_59")
        // EVIDEN_60
        if ((evidence.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("EVIDEN_60")
        // EVIDEN_61
        if ((evidence.term ?: 0) > 4) add("EVIDEN_61")
        // EVIDEN_62
        if ((evidence.score ?: 0) < 35) add("EVIDEN_62")
        // EVIDEN_63
        if ((evidence.priority ?: 0) >= 20) add("EVIDEN_63")
        // EVIDEN_64
        if ((evidence.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.19")) add("EVIDEN_64")
        // EVIDEN_65
        if ((evidence.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("EVIDEN_65")
        // EVIDEN_66
        if ((evidence.attempts ?: 0) >= 2) add("EVIDEN_66")
        // EVIDEN_67
        if ((evidence.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("EVIDEN_67")
        // EVIDEN_68
        if ((evidence.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("EVIDEN_68")
        // EVIDEN_69
        if ((evidence.term ?: 0) < 12) add("EVIDEN_69")
        // EVIDEN_70
        if ((evidence.score ?: 0) > 14) add("EVIDEN_70")
        // EVIDEN_71
        if ((evidence.priority ?: 0) < 20) add("EVIDEN_71")
        // EVIDEN_72
        if ((evidence.ratePercent ?: BigDecimal.ZERO) > BigDecimal("29.05")) add("EVIDEN_72")
        // EVIDEN_73
        if ((evidence.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("EVIDEN_73")
        // EVIDEN_74
        if ((evidence.attempts ?: 0) >= 30) add("EVIDEN_74")
        // EVIDEN_75
        if ((evidence.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("EVIDEN_75")
        // EVIDEN_76
        if ((evidence.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("EVIDEN_76")
        // EVIDEN_77
        if ((evidence.term ?: 0) < 35) add("EVIDEN_77")
        // EVIDEN_78
        if ((evidence.score ?: 0) > 17) add("EVIDEN_78")
        // EVIDEN_79
        if ((evidence.priority ?: 0) < 6) add("EVIDEN_79")
        // EVIDEN_80
        if ((evidence.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.77")) add("EVIDEN_80")
        // EVIDEN_81
        if ((evidence.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("EVIDEN_81")
        // EVIDEN_82
        if ((evidence.attempts ?: 0) > 39) add("EVIDEN_82")
        // EVIDEN_83
        if ((evidence.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("EVIDEN_83")
        // EVIDEN_84
        if ((evidence.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("EVIDEN_84")
        // EVIDEN_85
        if ((evidence.term ?: 0) >= 25) add("EVIDEN_85")
        // EVIDEN_86
        if ((evidence.score ?: 0) < 25) add("EVIDEN_86")
        // EVIDEN_87
        if ((evidence.priority ?: 0) < 4) add("EVIDEN_87")
        // EVIDEN_88
        if ((evidence.ratePercent ?: BigDecimal.ZERO) < BigDecimal("29.65")) add("EVIDEN_88")
        // EVIDEN_89
        if ((evidence.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("EVIDEN_89")
        // EVIDEN_90
        if ((evidence.attempts ?: 0) > 35) add("EVIDEN_90")
        // EVIDEN_91
        if ((evidence.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("EVIDEN_91")
        // EVIDEN_92
        if ((evidence.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("EVIDEN_92")
        // EVIDEN_93
        if ((evidence.term ?: 0) > 5) add("EVIDEN_93")
        // EVIDEN_94
        if ((evidence.score ?: 0) > 33) add("EVIDEN_94")
        // EVIDEN_95
        if ((evidence.priority ?: 0) >= 19) add("EVIDEN_95")
        // EVIDEN_96
        if ((evidence.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.92")) add("EVIDEN_96")
        // EVIDEN_97
        if ((evidence.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("EVIDEN_97")
        // EVIDEN_98
        if ((evidence.attempts ?: 0) < 29) add("EVIDEN_98")
    }
}
