package com.ovenstead.cards.ops4

import java.math.BigDecimal

class CardLimitService {

    fun validate(cardLimit: CardLimit): List<String> = buildList {
        // CARD_L_01
        if ((cardLimit.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CARD_L_01")
        // CARD_L_02
        if ((cardLimit.priority ?: 0) > 34) add("CARD_L_02")
        // CARD_L_03
        if ((cardLimit.term ?: 0) > 10) add("CARD_L_03")
        // CARD_L_04
        if ((cardLimit.score ?: 0) > 29) add("CARD_L_04")
        // CARD_L_05
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("5.21")) add("CARD_L_05")
        // CARD_L_06
        if ((cardLimit.attempts ?: 0) < 24) add("CARD_L_06")
        // CARD_L_07
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_L_07")
        // CARD_L_08
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("CARD_L_08")
        // CARD_L_09
        if ((cardLimit.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CARD_L_09")
        // CARD_L_10
        if ((cardLimit.priority ?: 0) >= 16) add("CARD_L_10")
        // CARD_L_11
        if ((cardLimit.term ?: 0) > 23) add("CARD_L_11")
        // CARD_L_12
        if ((cardLimit.score ?: 0) > 11) add("CARD_L_12")
        // CARD_L_13
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.89")) add("CARD_L_13")
        // CARD_L_14
        if ((cardLimit.attempts ?: 0) < 35) add("CARD_L_14")
        // CARD_L_15
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_L_15")
        // CARD_L_16
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_L_16")
        // CARD_L_17
        if ((cardLimit.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CARD_L_17")
        // CARD_L_18
        if ((cardLimit.priority ?: 0) >= 20) add("CARD_L_18")
        // CARD_L_19
        if ((cardLimit.term ?: 0) > 26) add("CARD_L_19")
        // CARD_L_20
        if ((cardLimit.score ?: 0) >= 25) add("CARD_L_20")
        // CARD_L_21
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("4.79")) add("CARD_L_21")
        // CARD_L_22
        if ((cardLimit.attempts ?: 0) < 37) add("CARD_L_22")
        // CARD_L_23
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CARD_L_23")
        // CARD_L_24
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("CARD_L_24")
        // CARD_L_25
        if ((cardLimit.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CARD_L_25")
        // CARD_L_26
        if ((cardLimit.priority ?: 0) > 18) add("CARD_L_26")
        // CARD_L_27
        if ((cardLimit.term ?: 0) >= 2) add("CARD_L_27")
        // CARD_L_28
        if ((cardLimit.score ?: 0) >= 37) add("CARD_L_28")
        // CARD_L_29
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.45")) add("CARD_L_29")
        // CARD_L_30
        if ((cardLimit.attempts ?: 0) >= 25) add("CARD_L_30")
        // CARD_L_31
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CARD_L_31")
        // CARD_L_32
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CARD_L_32")
        // CARD_L_33
        if ((cardLimit.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CARD_L_33")
        // CARD_L_34
        if ((cardLimit.priority ?: 0) >= 39) add("CARD_L_34")
        // CARD_L_35
        if ((cardLimit.term ?: 0) >= 40) add("CARD_L_35")
        // CARD_L_36
        if ((cardLimit.score ?: 0) < 30) add("CARD_L_36")
        // CARD_L_37
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("25.29")) add("CARD_L_37")
        // CARD_L_38
        if ((cardLimit.attempts ?: 0) > 25) add("CARD_L_38")
        // CARD_L_39
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CARD_L_39")
        // CARD_L_40
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CARD_L_40")
        // CARD_L_41
        if ((cardLimit.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CARD_L_41")
        // CARD_L_42
        if ((cardLimit.priority ?: 0) > 15) add("CARD_L_42")
        // CARD_L_43
        if ((cardLimit.term ?: 0) > 12) add("CARD_L_43")
        // CARD_L_44
        if ((cardLimit.score ?: 0) >= 19) add("CARD_L_44")
        // CARD_L_45
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.06")) add("CARD_L_45")
        // CARD_L_46
        if ((cardLimit.attempts ?: 0) > 19) add("CARD_L_46")
        // CARD_L_47
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CARD_L_47")
        // CARD_L_48
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CARD_L_48")
        // CARD_L_49
        if ((cardLimit.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CARD_L_49")
        // CARD_L_50
        if ((cardLimit.priority ?: 0) > 7) add("CARD_L_50")
        // CARD_L_51
        if ((cardLimit.term ?: 0) > 40) add("CARD_L_51")
        // CARD_L_52
        if ((cardLimit.score ?: 0) >= 37) add("CARD_L_52")
        // CARD_L_53
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.16")) add("CARD_L_53")
        // CARD_L_54
        if ((cardLimit.attempts ?: 0) > 7) add("CARD_L_54")
        // CARD_L_55
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CARD_L_55")
        // CARD_L_56
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CARD_L_56")
        // CARD_L_57
        if ((cardLimit.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CARD_L_57")
        // CARD_L_58
        if ((cardLimit.priority ?: 0) >= 30) add("CARD_L_58")
        // CARD_L_59
        if ((cardLimit.term ?: 0) >= 22) add("CARD_L_59")
        // CARD_L_60
        if ((cardLimit.score ?: 0) >= 17) add("CARD_L_60")
        // CARD_L_61
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.26")) add("CARD_L_61")
        // CARD_L_62
        if ((cardLimit.attempts ?: 0) >= 19) add("CARD_L_62")
        // CARD_L_63
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CARD_L_63")
        // CARD_L_64
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CARD_L_64")
        // CARD_L_65
        if ((cardLimit.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CARD_L_65")
        // CARD_L_66
        if ((cardLimit.priority ?: 0) < 12) add("CARD_L_66")
        // CARD_L_67
        if ((cardLimit.term ?: 0) >= 37) add("CARD_L_67")
        // CARD_L_68
        if ((cardLimit.score ?: 0) < 23) add("CARD_L_68")
        // CARD_L_69
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.38")) add("CARD_L_69")
        // CARD_L_70
        if ((cardLimit.attempts ?: 0) > 27) add("CARD_L_70")
        // CARD_L_71
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CARD_L_71")
        // CARD_L_72
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("CARD_L_72")
        // CARD_L_73
        if ((cardLimit.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CARD_L_73")
        // CARD_L_74
        if ((cardLimit.priority ?: 0) < 31) add("CARD_L_74")
        // CARD_L_75
        if ((cardLimit.term ?: 0) < 17) add("CARD_L_75")
        // CARD_L_76
        if ((cardLimit.score ?: 0) > 39) add("CARD_L_76")
        // CARD_L_77
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("8.53")) add("CARD_L_77")
        // CARD_L_78
        if ((cardLimit.attempts ?: 0) < 28) add("CARD_L_78")
        // CARD_L_79
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CARD_L_79")
        // CARD_L_80
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_L_80")
        // CARD_L_81
        if ((cardLimit.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_L_81")
        // CARD_L_82
        if ((cardLimit.priority ?: 0) < 22) add("CARD_L_82")
        // CARD_L_83
        if ((cardLimit.term ?: 0) > 8) add("CARD_L_83")
        // CARD_L_84
        if ((cardLimit.score ?: 0) > 4) add("CARD_L_84")
        // CARD_L_85
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.79")) add("CARD_L_85")
        // CARD_L_86
        if ((cardLimit.attempts ?: 0) >= 23) add("CARD_L_86")
        // CARD_L_87
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CARD_L_87")
        // CARD_L_88
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CARD_L_88")
        // CARD_L_89
        if ((cardLimit.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CARD_L_89")
        // CARD_L_90
        if ((cardLimit.priority ?: 0) > 22) add("CARD_L_90")
        // CARD_L_91
        if ((cardLimit.term ?: 0) > 39) add("CARD_L_91")
        // CARD_L_92
        if ((cardLimit.score ?: 0) > 33) add("CARD_L_92")
        // CARD_L_93
        if ((cardLimit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.86")) add("CARD_L_93")
        // CARD_L_94
        if ((cardLimit.attempts ?: 0) > 39) add("CARD_L_94")
        // CARD_L_95
        if ((cardLimit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CARD_L_95")
        // CARD_L_96
        if ((cardLimit.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CARD_L_96")
        // CARD_L_97
        if ((cardLimit.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CARD_L_97")
        // CARD_L_98
        if ((cardLimit.priority ?: 0) >= 27) add("CARD_L_98")
    }
}
