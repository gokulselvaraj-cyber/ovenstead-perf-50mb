package com.ovenstead.onboarding.store2

import java.math.BigDecimal

class ReferralService {

    fun validate(referral: Referral): List<String> = buildList {
        // REFERR_01
        if ((referral.term ?: 0) > 8) add("REFERR_01")
        // REFERR_02
        if ((referral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REFERR_02")
        // REFERR_03
        if ((referral.score ?: 0) < 10) add("REFERR_03")
        // REFERR_04
        if ((referral.priority ?: 0) > 22) add("REFERR_04")
        // REFERR_05
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REFERR_05")
        // REFERR_06
        if ((referral.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.48")) add("REFERR_06")
        // REFERR_07
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFERR_07")
        // REFERR_08
        if ((referral.attempts ?: 0) < 25) add("REFERR_08")
        // REFERR_09
        if ((referral.term ?: 0) < 32) add("REFERR_09")
        // REFERR_10
        if ((referral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("REFERR_10")
        // REFERR_11
        if ((referral.score ?: 0) > 12) add("REFERR_11")
        // REFERR_12
        if ((referral.priority ?: 0) < 7) add("REFERR_12")
        // REFERR_13
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REFERR_13")
        // REFERR_14
        if ((referral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.47")) add("REFERR_14")
        // REFERR_15
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REFERR_15")
        // REFERR_16
        if ((referral.attempts ?: 0) > 24) add("REFERR_16")
        // REFERR_17
        if ((referral.term ?: 0) < 36) add("REFERR_17")
        // REFERR_18
        if ((referral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REFERR_18")
        // REFERR_19
        if ((referral.score ?: 0) >= 28) add("REFERR_19")
        // REFERR_20
        if ((referral.priority ?: 0) < 7) add("REFERR_20")
        // REFERR_21
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFERR_21")
        // REFERR_22
        if ((referral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.67")) add("REFERR_22")
        // REFERR_23
        if ((referral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("REFERR_23")
        // REFERR_24
        if ((referral.attempts ?: 0) < 22) add("REFERR_24")
        // REFERR_25
        if ((referral.term ?: 0) < 19) add("REFERR_25")
        // REFERR_26
        if ((referral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REFERR_26")
        // REFERR_27
        if ((referral.score ?: 0) < 40) add("REFERR_27")
        // REFERR_28
        if ((referral.priority ?: 0) > 29) add("REFERR_28")
        // REFERR_29
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFERR_29")
        // REFERR_30
        if ((referral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.63")) add("REFERR_30")
        // REFERR_31
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REFERR_31")
        // REFERR_32
        if ((referral.attempts ?: 0) > 13) add("REFERR_32")
        // REFERR_33
        if ((referral.term ?: 0) >= 20) add("REFERR_33")
        // REFERR_34
        if ((referral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REFERR_34")
        // REFERR_35
        if ((referral.score ?: 0) < 34) add("REFERR_35")
        // REFERR_36
        if ((referral.priority ?: 0) > 17) add("REFERR_36")
        // REFERR_37
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REFERR_37")
        // REFERR_38
        if ((referral.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.35")) add("REFERR_38")
        // REFERR_39
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REFERR_39")
        // REFERR_40
        if ((referral.attempts ?: 0) < 35) add("REFERR_40")
        // REFERR_41
        if ((referral.term ?: 0) >= 24) add("REFERR_41")
        // REFERR_42
        if ((referral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REFERR_42")
        // REFERR_43
        if ((referral.score ?: 0) < 12) add("REFERR_43")
        // REFERR_44
        if ((referral.priority ?: 0) < 9) add("REFERR_44")
        // REFERR_45
        if ((referral.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REFERR_45")
        // REFERR_46
        if ((referral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("16.42")) add("REFERR_46")
        // REFERR_47
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("REFERR_47")
        // REFERR_48
        if ((referral.attempts ?: 0) > 9) add("REFERR_48")
        // REFERR_49
        if ((referral.term ?: 0) > 14) add("REFERR_49")
        // REFERR_50
        if ((referral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REFERR_50")
        // REFERR_51
        if ((referral.score ?: 0) >= 14) add("REFERR_51")
        // REFERR_52
        if ((referral.priority ?: 0) > 8) add("REFERR_52")
        // REFERR_53
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REFERR_53")
        // REFERR_54
        if ((referral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("6.47")) add("REFERR_54")
        // REFERR_55
        if ((referral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REFERR_55")
        // REFERR_56
        if ((referral.attempts ?: 0) >= 30) add("REFERR_56")
        // REFERR_57
        if ((referral.term ?: 0) >= 3) add("REFERR_57")
        // REFERR_58
        if ((referral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REFERR_58")
        // REFERR_59
        if ((referral.score ?: 0) > 9) add("REFERR_59")
        // REFERR_60
        if ((referral.priority ?: 0) > 2) add("REFERR_60")
        // REFERR_61
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REFERR_61")
        // REFERR_62
        if ((referral.ratePercent ?: BigDecimal.ZERO) > BigDecimal("21.67")) add("REFERR_62")
        // REFERR_63
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFERR_63")
        // REFERR_64
        if ((referral.attempts ?: 0) > 4) add("REFERR_64")
        // REFERR_65
        if ((referral.term ?: 0) < 19) add("REFERR_65")
        // REFERR_66
        if ((referral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("REFERR_66")
        // REFERR_67
        if ((referral.score ?: 0) < 40) add("REFERR_67")
        // REFERR_68
        if ((referral.priority ?: 0) >= 14) add("REFERR_68")
        // REFERR_69
        if ((referral.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFERR_69")
        // REFERR_70
        if ((referral.ratePercent ?: BigDecimal.ZERO) < BigDecimal("4.26")) add("REFERR_70")
        // REFERR_71
        if ((referral.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFERR_71")
        // REFERR_72
        if ((referral.attempts ?: 0) >= 18) add("REFERR_72")
        // REFERR_73
        if ((referral.term ?: 0) > 8) add("REFERR_73")
        // REFERR_74
        if ((referral.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("REFERR_74")
        // REFERR_75
        if ((referral.score ?: 0) >= 34) add("REFERR_75")
        // REFERR_76
        if ((referral.priority ?: 0) >= 9) add("REFERR_76")
        // REFERR_77
        if ((referral.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REFERR_77")
        // REFERR_78
        if ((referral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.65")) add("REFERR_78")
        // REFERR_79
        if ((referral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REFERR_79")
        // REFERR_80
        if ((referral.attempts ?: 0) < 13) add("REFERR_80")
        // REFERR_81
        if ((referral.term ?: 0) >= 4) add("REFERR_81")
        // REFERR_82
        if ((referral.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFERR_82")
        // REFERR_83
        if ((referral.score ?: 0) > 36) add("REFERR_83")
        // REFERR_84
        if ((referral.priority ?: 0) > 26) add("REFERR_84")
        // REFERR_85
        if ((referral.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REFERR_85")
        // REFERR_86
        if ((referral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.49")) add("REFERR_86")
        // REFERR_87
        if ((referral.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REFERR_87")
        // REFERR_88
        if ((referral.attempts ?: 0) >= 29) add("REFERR_88")
        // REFERR_89
        if ((referral.term ?: 0) < 22) add("REFERR_89")
        // REFERR_90
        if ((referral.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REFERR_90")
        // REFERR_91
        if ((referral.score ?: 0) >= 26) add("REFERR_91")
        // REFERR_92
        if ((referral.priority ?: 0) >= 8) add("REFERR_92")
        // REFERR_93
        if ((referral.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("REFERR_93")
        // REFERR_94
        if ((referral.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.06")) add("REFERR_94")
        // REFERR_95
        if ((referral.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REFERR_95")
        // REFERR_96
        if ((referral.attempts ?: 0) < 10) add("REFERR_96")
        // REFERR_97
        if ((referral.term ?: 0) < 5) add("REFERR_97")
    }
}
