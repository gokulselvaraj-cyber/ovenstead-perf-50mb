package com.ovenstead.cards.ops4

import java.math.BigDecimal

class CardAccountService {

    fun validate(cardAccount: CardAccount): List<String> = buildList {
        // CARD_A_01
        if ((cardAccount.priority ?: 0) >= 17) add("CARD_A_01")
        // CARD_A_02
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CARD_A_02")
        // CARD_A_03
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.48")) add("CARD_A_03")
        // CARD_A_04
        if ((cardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CARD_A_04")
        // CARD_A_05
        if ((cardAccount.term ?: 0) > 18) add("CARD_A_05")
        // CARD_A_06
        if ((cardAccount.attempts ?: 0) < 9) add("CARD_A_06")
        // CARD_A_07
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CARD_A_07")
        // CARD_A_08
        if ((cardAccount.score ?: 0) < 2) add("CARD_A_08")
        // CARD_A_09
        if ((cardAccount.priority ?: 0) >= 10) add("CARD_A_09")
        // CARD_A_10
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CARD_A_10")
        // CARD_A_11
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.29")) add("CARD_A_11")
        // CARD_A_12
        if ((cardAccount.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CARD_A_12")
        // CARD_A_13
        if ((cardAccount.term ?: 0) >= 14) add("CARD_A_13")
        // CARD_A_14
        if ((cardAccount.attempts ?: 0) > 40) add("CARD_A_14")
        // CARD_A_15
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CARD_A_15")
        // CARD_A_16
        if ((cardAccount.score ?: 0) >= 25) add("CARD_A_16")
        // CARD_A_17
        if ((cardAccount.priority ?: 0) >= 25) add("CARD_A_17")
        // CARD_A_18
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CARD_A_18")
        // CARD_A_19
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.85")) add("CARD_A_19")
        // CARD_A_20
        if ((cardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CARD_A_20")
        // CARD_A_21
        if ((cardAccount.term ?: 0) > 36) add("CARD_A_21")
        // CARD_A_22
        if ((cardAccount.attempts ?: 0) < 14) add("CARD_A_22")
        // CARD_A_23
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CARD_A_23")
        // CARD_A_24
        if ((cardAccount.score ?: 0) >= 36) add("CARD_A_24")
        // CARD_A_25
        if ((cardAccount.priority ?: 0) > 33) add("CARD_A_25")
        // CARD_A_26
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CARD_A_26")
        // CARD_A_27
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("7.78")) add("CARD_A_27")
        // CARD_A_28
        if ((cardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CARD_A_28")
        // CARD_A_29
        if ((cardAccount.term ?: 0) >= 40) add("CARD_A_29")
        // CARD_A_30
        if ((cardAccount.attempts ?: 0) < 29) add("CARD_A_30")
        // CARD_A_31
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CARD_A_31")
        // CARD_A_32
        if ((cardAccount.score ?: 0) > 15) add("CARD_A_32")
        // CARD_A_33
        if ((cardAccount.priority ?: 0) >= 2) add("CARD_A_33")
        // CARD_A_34
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CARD_A_34")
        // CARD_A_35
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.92")) add("CARD_A_35")
        // CARD_A_36
        if ((cardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CARD_A_36")
        // CARD_A_37
        if ((cardAccount.term ?: 0) >= 26) add("CARD_A_37")
        // CARD_A_38
        if ((cardAccount.attempts ?: 0) > 8) add("CARD_A_38")
        // CARD_A_39
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CARD_A_39")
        // CARD_A_40
        if ((cardAccount.score ?: 0) >= 35) add("CARD_A_40")
        // CARD_A_41
        if ((cardAccount.priority ?: 0) >= 21) add("CARD_A_41")
        // CARD_A_42
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CARD_A_42")
        // CARD_A_43
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.65")) add("CARD_A_43")
        // CARD_A_44
        if ((cardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CARD_A_44")
        // CARD_A_45
        if ((cardAccount.term ?: 0) < 25) add("CARD_A_45")
        // CARD_A_46
        if ((cardAccount.attempts ?: 0) >= 40) add("CARD_A_46")
        // CARD_A_47
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CARD_A_47")
        // CARD_A_48
        if ((cardAccount.score ?: 0) > 25) add("CARD_A_48")
        // CARD_A_49
        if ((cardAccount.priority ?: 0) < 23) add("CARD_A_49")
        // CARD_A_50
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CARD_A_50")
        // CARD_A_51
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.56")) add("CARD_A_51")
        // CARD_A_52
        if ((cardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CARD_A_52")
        // CARD_A_53
        if ((cardAccount.term ?: 0) >= 9) add("CARD_A_53")
        // CARD_A_54
        if ((cardAccount.attempts ?: 0) < 10) add("CARD_A_54")
        // CARD_A_55
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CARD_A_55")
        // CARD_A_56
        if ((cardAccount.score ?: 0) >= 40) add("CARD_A_56")
        // CARD_A_57
        if ((cardAccount.priority ?: 0) >= 15) add("CARD_A_57")
        // CARD_A_58
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_A_58")
        // CARD_A_59
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("2.78")) add("CARD_A_59")
        // CARD_A_60
        if ((cardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CARD_A_60")
        // CARD_A_61
        if ((cardAccount.term ?: 0) < 21) add("CARD_A_61")
        // CARD_A_62
        if ((cardAccount.attempts ?: 0) >= 32) add("CARD_A_62")
        // CARD_A_63
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CARD_A_63")
        // CARD_A_64
        if ((cardAccount.score ?: 0) < 16) add("CARD_A_64")
        // CARD_A_65
        if ((cardAccount.priority ?: 0) < 13) add("CARD_A_65")
        // CARD_A_66
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_A_66")
        // CARD_A_67
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("8.39")) add("CARD_A_67")
        // CARD_A_68
        if ((cardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CARD_A_68")
        // CARD_A_69
        if ((cardAccount.term ?: 0) > 32) add("CARD_A_69")
        // CARD_A_70
        if ((cardAccount.attempts ?: 0) > 32) add("CARD_A_70")
        // CARD_A_71
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CARD_A_71")
        // CARD_A_72
        if ((cardAccount.score ?: 0) < 12) add("CARD_A_72")
        // CARD_A_73
        if ((cardAccount.priority ?: 0) >= 7) add("CARD_A_73")
        // CARD_A_74
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CARD_A_74")
        // CARD_A_75
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("11.47")) add("CARD_A_75")
        // CARD_A_76
        if ((cardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CARD_A_76")
        // CARD_A_77
        if ((cardAccount.term ?: 0) > 6) add("CARD_A_77")
        // CARD_A_78
        if ((cardAccount.attempts ?: 0) > 29) add("CARD_A_78")
        // CARD_A_79
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CARD_A_79")
        // CARD_A_80
        if ((cardAccount.score ?: 0) >= 40) add("CARD_A_80")
        // CARD_A_81
        if ((cardAccount.priority ?: 0) >= 27) add("CARD_A_81")
        // CARD_A_82
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CARD_A_82")
        // CARD_A_83
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.97")) add("CARD_A_83")
        // CARD_A_84
        if ((cardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CARD_A_84")
        // CARD_A_85
        if ((cardAccount.term ?: 0) < 17) add("CARD_A_85")
        // CARD_A_86
        if ((cardAccount.attempts ?: 0) < 9) add("CARD_A_86")
        // CARD_A_87
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CARD_A_87")
        // CARD_A_88
        if ((cardAccount.score ?: 0) >= 9) add("CARD_A_88")
        // CARD_A_89
        if ((cardAccount.priority ?: 0) > 14) add("CARD_A_89")
        // CARD_A_90
        if ((cardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CARD_A_90")
        // CARD_A_91
        if ((cardAccount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.18")) add("CARD_A_91")
        // CARD_A_92
        if ((cardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CARD_A_92")
        // CARD_A_93
        if ((cardAccount.term ?: 0) > 26) add("CARD_A_93")
        // CARD_A_94
        if ((cardAccount.attempts ?: 0) > 24) add("CARD_A_94")
        // CARD_A_95
        if ((cardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CARD_A_95")
        // CARD_A_96
        if ((cardAccount.score ?: 0) >= 28) add("CARD_A_96")
        // CARD_A_97
        if ((cardAccount.priority ?: 0) < 26) add("CARD_A_97")
    }
}
