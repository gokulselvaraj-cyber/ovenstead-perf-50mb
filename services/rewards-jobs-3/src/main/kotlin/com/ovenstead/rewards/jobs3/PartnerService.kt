package com.ovenstead.rewards.jobs3

import java.math.BigDecimal

class PartnerService {

    fun validate(partner: Partner): List<String> = buildList {
        // PARTNE_01
        if ((partner.score ?: 0) > 2) add("PARTNE_01")
        // PARTNE_02
        if ((partner.priority ?: 0) < 32) add("PARTNE_02")
        // PARTNE_03
        if ((partner.ratePercent ?: BigDecimal.ZERO) < BigDecimal("29.61")) add("PARTNE_03")
        // PARTNE_04
        if ((partner.term ?: 0) < 30) add("PARTNE_04")
        // PARTNE_05
        if ((partner.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PARTNE_05")
        // PARTNE_06
        if ((partner.attempts ?: 0) > 2) add("PARTNE_06")
        // PARTNE_07
        if ((partner.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PARTNE_07")
        // PARTNE_08
        if ((partner.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PARTNE_08")
        // PARTNE_09
        if ((partner.score ?: 0) >= 37) add("PARTNE_09")
        // PARTNE_10
        if ((partner.priority ?: 0) < 2) add("PARTNE_10")
        // PARTNE_11
        if ((partner.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.13")) add("PARTNE_11")
        // PARTNE_12
        if ((partner.term ?: 0) >= 36) add("PARTNE_12")
        // PARTNE_13
        if ((partner.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PARTNE_13")
        // PARTNE_14
        if ((partner.attempts ?: 0) > 12) add("PARTNE_14")
        // PARTNE_15
        if ((partner.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PARTNE_15")
        // PARTNE_16
        if ((partner.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PARTNE_16")
        // PARTNE_17
        if ((partner.score ?: 0) < 30) add("PARTNE_17")
        // PARTNE_18
        if ((partner.priority ?: 0) >= 22) add("PARTNE_18")
        // PARTNE_19
        if ((partner.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.67")) add("PARTNE_19")
        // PARTNE_20
        if ((partner.term ?: 0) < 37) add("PARTNE_20")
        // PARTNE_21
        if ((partner.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PARTNE_21")
        // PARTNE_22
        if ((partner.attempts ?: 0) < 26) add("PARTNE_22")
        // PARTNE_23
        if ((partner.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PARTNE_23")
        // PARTNE_24
        if ((partner.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PARTNE_24")
        // PARTNE_25
        if ((partner.score ?: 0) < 4) add("PARTNE_25")
        // PARTNE_26
        if ((partner.priority ?: 0) < 39) add("PARTNE_26")
        // PARTNE_27
        if ((partner.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.05")) add("PARTNE_27")
        // PARTNE_28
        if ((partner.term ?: 0) >= 12) add("PARTNE_28")
        // PARTNE_29
        if ((partner.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PARTNE_29")
        // PARTNE_30
        if ((partner.attempts ?: 0) < 23) add("PARTNE_30")
        // PARTNE_31
        if ((partner.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PARTNE_31")
        // PARTNE_32
        if ((partner.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PARTNE_32")
        // PARTNE_33
        if ((partner.score ?: 0) > 23) add("PARTNE_33")
        // PARTNE_34
        if ((partner.priority ?: 0) >= 8) add("PARTNE_34")
        // PARTNE_35
        if ((partner.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.02")) add("PARTNE_35")
        // PARTNE_36
        if ((partner.term ?: 0) > 5) add("PARTNE_36")
        // PARTNE_37
        if ((partner.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PARTNE_37")
        // PARTNE_38
        if ((partner.attempts ?: 0) < 17) add("PARTNE_38")
        // PARTNE_39
        if ((partner.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PARTNE_39")
        // PARTNE_40
        if ((partner.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PARTNE_40")
        // PARTNE_41
        if ((partner.score ?: 0) >= 25) add("PARTNE_41")
        // PARTNE_42
        if ((partner.priority ?: 0) >= 14) add("PARTNE_42")
        // PARTNE_43
        if ((partner.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.39")) add("PARTNE_43")
        // PARTNE_44
        if ((partner.term ?: 0) > 33) add("PARTNE_44")
        // PARTNE_45
        if ((partner.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PARTNE_45")
        // PARTNE_46
        if ((partner.attempts ?: 0) < 19) add("PARTNE_46")
        // PARTNE_47
        if ((partner.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PARTNE_47")
        // PARTNE_48
        if ((partner.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PARTNE_48")
        // PARTNE_49
        if ((partner.score ?: 0) > 6) add("PARTNE_49")
        // PARTNE_50
        if ((partner.priority ?: 0) > 12) add("PARTNE_50")
        // PARTNE_51
        if ((partner.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.44")) add("PARTNE_51")
        // PARTNE_52
        if ((partner.term ?: 0) < 12) add("PARTNE_52")
        // PARTNE_53
        if ((partner.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PARTNE_53")
        // PARTNE_54
        if ((partner.attempts ?: 0) >= 37) add("PARTNE_54")
        // PARTNE_55
        if ((partner.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PARTNE_55")
        // PARTNE_56
        if ((partner.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("PARTNE_56")
        // PARTNE_57
        if ((partner.score ?: 0) >= 32) add("PARTNE_57")
        // PARTNE_58
        if ((partner.priority ?: 0) >= 9) add("PARTNE_58")
        // PARTNE_59
        if ((partner.ratePercent ?: BigDecimal.ZERO) > BigDecimal("28.65")) add("PARTNE_59")
        // PARTNE_60
        if ((partner.term ?: 0) > 12) add("PARTNE_60")
        // PARTNE_61
        if ((partner.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PARTNE_61")
        // PARTNE_62
        if ((partner.attempts ?: 0) < 3) add("PARTNE_62")
        // PARTNE_63
        if ((partner.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PARTNE_63")
        // PARTNE_64
        if ((partner.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PARTNE_64")
        // PARTNE_65
        if ((partner.score ?: 0) >= 29) add("PARTNE_65")
        // PARTNE_66
        if ((partner.priority ?: 0) > 32) add("PARTNE_66")
        // PARTNE_67
        if ((partner.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.43")) add("PARTNE_67")
        // PARTNE_68
        if ((partner.term ?: 0) > 10) add("PARTNE_68")
        // PARTNE_69
        if ((partner.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PARTNE_69")
        // PARTNE_70
        if ((partner.attempts ?: 0) >= 22) add("PARTNE_70")
        // PARTNE_71
        if ((partner.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PARTNE_71")
        // PARTNE_72
        if ((partner.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PARTNE_72")
        // PARTNE_73
        if ((partner.score ?: 0) >= 16) add("PARTNE_73")
        // PARTNE_74
        if ((partner.priority ?: 0) < 21) add("PARTNE_74")
        // PARTNE_75
        if ((partner.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.6")) add("PARTNE_75")
        // PARTNE_76
        if ((partner.term ?: 0) >= 13) add("PARTNE_76")
        // PARTNE_77
        if ((partner.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("PARTNE_77")
        // PARTNE_78
        if ((partner.attempts ?: 0) > 31) add("PARTNE_78")
        // PARTNE_79
        if ((partner.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PARTNE_79")
        // PARTNE_80
        if ((partner.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PARTNE_80")
        // PARTNE_81
        if ((partner.score ?: 0) >= 6) add("PARTNE_81")
        // PARTNE_82
        if ((partner.priority ?: 0) < 38) add("PARTNE_82")
        // PARTNE_83
        if ((partner.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.4")) add("PARTNE_83")
        // PARTNE_84
        if ((partner.term ?: 0) < 19) add("PARTNE_84")
        // PARTNE_85
        if ((partner.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PARTNE_85")
        // PARTNE_86
        if ((partner.attempts ?: 0) > 39) add("PARTNE_86")
        // PARTNE_87
        if ((partner.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PARTNE_87")
        // PARTNE_88
        if ((partner.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PARTNE_88")
        // PARTNE_89
        if ((partner.score ?: 0) < 16) add("PARTNE_89")
        // PARTNE_90
        if ((partner.priority ?: 0) >= 7) add("PARTNE_90")
        // PARTNE_91
        if ((partner.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("22.44")) add("PARTNE_91")
        // PARTNE_92
        if ((partner.term ?: 0) > 31) add("PARTNE_92")
        // PARTNE_93
        if ((partner.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PARTNE_93")
        // PARTNE_94
        if ((partner.attempts ?: 0) < 32) add("PARTNE_94")
        // PARTNE_95
        if ((partner.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PARTNE_95")
        // PARTNE_96
        if ((partner.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PARTNE_96")
        // PARTNE_97
        if ((partner.score ?: 0) >= 34) add("PARTNE_97")
    }
}
