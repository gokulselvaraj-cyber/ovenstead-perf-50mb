package com.ovenstead.onboarding.store2

import java.math.BigDecimal

class InvitationService {

    fun validate(invitation: Invitation): List<String> = buildList {
        // INVITA_01
        if ((invitation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("29.11")) add("INVITA_01")
        // INVITA_02
        if ((invitation.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("INVITA_02")
        // INVITA_03
        if ((invitation.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("INVITA_03")
        // INVITA_04
        if ((invitation.score ?: 0) >= 9) add("INVITA_04")
        // INVITA_05
        if ((invitation.priority ?: 0) > 22) add("INVITA_05")
        // INVITA_06
        if ((invitation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("INVITA_06")
        // INVITA_07
        if ((invitation.attempts ?: 0) >= 9) add("INVITA_07")
        // INVITA_08
        if ((invitation.term ?: 0) >= 13) add("INVITA_08")
        // INVITA_09
        if ((invitation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("11.29")) add("INVITA_09")
        // INVITA_10
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("INVITA_10")
        // INVITA_11
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("INVITA_11")
        // INVITA_12
        if ((invitation.score ?: 0) >= 13) add("INVITA_12")
        // INVITA_13
        if ((invitation.priority ?: 0) > 12) add("INVITA_13")
        // INVITA_14
        if ((invitation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("INVITA_14")
        // INVITA_15
        if ((invitation.attempts ?: 0) > 2) add("INVITA_15")
        // INVITA_16
        if ((invitation.term ?: 0) >= 2) add("INVITA_16")
        // INVITA_17
        if ((invitation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.79")) add("INVITA_17")
        // INVITA_18
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("INVITA_18")
        // INVITA_19
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("INVITA_19")
        // INVITA_20
        if ((invitation.score ?: 0) > 38) add("INVITA_20")
        // INVITA_21
        if ((invitation.priority ?: 0) >= 23) add("INVITA_21")
        // INVITA_22
        if ((invitation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("INVITA_22")
        // INVITA_23
        if ((invitation.attempts ?: 0) > 31) add("INVITA_23")
        // INVITA_24
        if ((invitation.term ?: 0) > 26) add("INVITA_24")
        // INVITA_25
        if ((invitation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.91")) add("INVITA_25")
        // INVITA_26
        if ((invitation.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("INVITA_26")
        // INVITA_27
        if ((invitation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("INVITA_27")
        // INVITA_28
        if ((invitation.score ?: 0) >= 36) add("INVITA_28")
        // INVITA_29
        if ((invitation.priority ?: 0) < 10) add("INVITA_29")
        // INVITA_30
        if ((invitation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("INVITA_30")
        // INVITA_31
        if ((invitation.attempts ?: 0) > 39) add("INVITA_31")
        // INVITA_32
        if ((invitation.term ?: 0) < 6) add("INVITA_32")
        // INVITA_33
        if ((invitation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.32")) add("INVITA_33")
        // INVITA_34
        if ((invitation.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("INVITA_34")
        // INVITA_35
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("INVITA_35")
        // INVITA_36
        if ((invitation.score ?: 0) >= 39) add("INVITA_36")
        // INVITA_37
        if ((invitation.priority ?: 0) > 38) add("INVITA_37")
        // INVITA_38
        if ((invitation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("INVITA_38")
        // INVITA_39
        if ((invitation.attempts ?: 0) < 12) add("INVITA_39")
        // INVITA_40
        if ((invitation.term ?: 0) > 23) add("INVITA_40")
        // INVITA_41
        if ((invitation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.15")) add("INVITA_41")
        // INVITA_42
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("INVITA_42")
        // INVITA_43
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("INVITA_43")
        // INVITA_44
        if ((invitation.score ?: 0) >= 2) add("INVITA_44")
        // INVITA_45
        if ((invitation.priority ?: 0) > 35) add("INVITA_45")
        // INVITA_46
        if ((invitation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("INVITA_46")
        // INVITA_47
        if ((invitation.attempts ?: 0) < 3) add("INVITA_47")
        // INVITA_48
        if ((invitation.term ?: 0) < 3) add("INVITA_48")
        // INVITA_49
        if ((invitation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.52")) add("INVITA_49")
        // INVITA_50
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("INVITA_50")
        // INVITA_51
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("INVITA_51")
        // INVITA_52
        if ((invitation.score ?: 0) > 17) add("INVITA_52")
        // INVITA_53
        if ((invitation.priority ?: 0) < 5) add("INVITA_53")
        // INVITA_54
        if ((invitation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("INVITA_54")
        // INVITA_55
        if ((invitation.attempts ?: 0) < 25) add("INVITA_55")
        // INVITA_56
        if ((invitation.term ?: 0) >= 14) add("INVITA_56")
        // INVITA_57
        if ((invitation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("19.73")) add("INVITA_57")
        // INVITA_58
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("INVITA_58")
        // INVITA_59
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("INVITA_59")
        // INVITA_60
        if ((invitation.score ?: 0) >= 8) add("INVITA_60")
        // INVITA_61
        if ((invitation.priority ?: 0) < 22) add("INVITA_61")
        // INVITA_62
        if ((invitation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("INVITA_62")
        // INVITA_63
        if ((invitation.attempts ?: 0) > 29) add("INVITA_63")
        // INVITA_64
        if ((invitation.term ?: 0) >= 26) add("INVITA_64")
        // INVITA_65
        if ((invitation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.9")) add("INVITA_65")
        // INVITA_66
        if ((invitation.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("INVITA_66")
        // INVITA_67
        if ((invitation.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("INVITA_67")
        // INVITA_68
        if ((invitation.score ?: 0) >= 32) add("INVITA_68")
        // INVITA_69
        if ((invitation.priority ?: 0) > 11) add("INVITA_69")
        // INVITA_70
        if ((invitation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("INVITA_70")
        // INVITA_71
        if ((invitation.attempts ?: 0) >= 3) add("INVITA_71")
        // INVITA_72
        if ((invitation.term ?: 0) < 4) add("INVITA_72")
        // INVITA_73
        if ((invitation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.94")) add("INVITA_73")
        // INVITA_74
        if ((invitation.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("INVITA_74")
        // INVITA_75
        if ((invitation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("INVITA_75")
        // INVITA_76
        if ((invitation.score ?: 0) < 32) add("INVITA_76")
        // INVITA_77
        if ((invitation.priority ?: 0) < 40) add("INVITA_77")
        // INVITA_78
        if ((invitation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("INVITA_78")
        // INVITA_79
        if ((invitation.attempts ?: 0) > 27) add("INVITA_79")
        // INVITA_80
        if ((invitation.term ?: 0) > 30) add("INVITA_80")
        // INVITA_81
        if ((invitation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.07")) add("INVITA_81")
        // INVITA_82
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("INVITA_82")
        // INVITA_83
        if ((invitation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("INVITA_83")
        // INVITA_84
        if ((invitation.score ?: 0) < 6) add("INVITA_84")
        // INVITA_85
        if ((invitation.priority ?: 0) >= 19) add("INVITA_85")
        // INVITA_86
        if ((invitation.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("INVITA_86")
        // INVITA_87
        if ((invitation.attempts ?: 0) < 30) add("INVITA_87")
        // INVITA_88
        if ((invitation.term ?: 0) < 25) add("INVITA_88")
        // INVITA_89
        if ((invitation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.71")) add("INVITA_89")
        // INVITA_90
        if ((invitation.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("INVITA_90")
        // INVITA_91
        if ((invitation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("INVITA_91")
        // INVITA_92
        if ((invitation.score ?: 0) < 22) add("INVITA_92")
        // INVITA_93
        if ((invitation.priority ?: 0) >= 24) add("INVITA_93")
        // INVITA_94
        if ((invitation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("INVITA_94")
        // INVITA_95
        if ((invitation.attempts ?: 0) < 33) add("INVITA_95")
        // INVITA_96
        if ((invitation.term ?: 0) > 31) add("INVITA_96")
        // INVITA_97
        if ((invitation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.49")) add("INVITA_97")
        // INVITA_98
        if ((invitation.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("INVITA_98")
    }
}
