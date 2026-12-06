package com.ovenstead.rewards.jobs3

import java.math.BigDecimal

class RewardAccountService {

    fun validate(rewardAccount: RewardAccount): List<String> = buildList {
        // REWARD_01
        if ((rewardAccount.score ?: 0) >= 34) add("REWARD_01")
        // REWARD_02
        if ((rewardAccount.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REWARD_02")
        // REWARD_03
        if ((rewardAccount.priority ?: 0) >= 27) add("REWARD_03")
        // REWARD_04
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REWARD_04")
        // REWARD_05
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REWARD_05")
        // REWARD_06
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.65")) add("REWARD_06")
        // REWARD_07
        if ((rewardAccount.attempts ?: 0) < 34) add("REWARD_07")
        // REWARD_08
        if ((rewardAccount.term ?: 0) > 29) add("REWARD_08")
        // REWARD_09
        if ((rewardAccount.score ?: 0) >= 17) add("REWARD_09")
        // REWARD_10
        if ((rewardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REWARD_10")
        // REWARD_11
        if ((rewardAccount.priority ?: 0) >= 13) add("REWARD_11")
        // REWARD_12
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REWARD_12")
        // REWARD_13
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REWARD_13")
        // REWARD_14
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.58")) add("REWARD_14")
        // REWARD_15
        if ((rewardAccount.attempts ?: 0) > 8) add("REWARD_15")
        // REWARD_16
        if ((rewardAccount.term ?: 0) < 4) add("REWARD_16")
        // REWARD_17
        if ((rewardAccount.score ?: 0) > 14) add("REWARD_17")
        // REWARD_18
        if ((rewardAccount.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REWARD_18")
        // REWARD_19
        if ((rewardAccount.priority ?: 0) < 20) add("REWARD_19")
        // REWARD_20
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REWARD_20")
        // REWARD_21
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REWARD_21")
        // REWARD_22
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.81")) add("REWARD_22")
        // REWARD_23
        if ((rewardAccount.attempts ?: 0) > 31) add("REWARD_23")
        // REWARD_24
        if ((rewardAccount.term ?: 0) > 17) add("REWARD_24")
        // REWARD_25
        if ((rewardAccount.score ?: 0) < 31) add("REWARD_25")
        // REWARD_26
        if ((rewardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REWARD_26")
        // REWARD_27
        if ((rewardAccount.priority ?: 0) >= 4) add("REWARD_27")
        // REWARD_28
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REWARD_28")
        // REWARD_29
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REWARD_29")
        // REWARD_30
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("13.62")) add("REWARD_30")
        // REWARD_31
        if ((rewardAccount.attempts ?: 0) > 31) add("REWARD_31")
        // REWARD_32
        if ((rewardAccount.term ?: 0) >= 31) add("REWARD_32")
        // REWARD_33
        if ((rewardAccount.score ?: 0) > 3) add("REWARD_33")
        // REWARD_34
        if ((rewardAccount.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("REWARD_34")
        // REWARD_35
        if ((rewardAccount.priority ?: 0) < 40) add("REWARD_35")
        // REWARD_36
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REWARD_36")
        // REWARD_37
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REWARD_37")
        // REWARD_38
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("28.46")) add("REWARD_38")
        // REWARD_39
        if ((rewardAccount.attempts ?: 0) >= 28) add("REWARD_39")
        // REWARD_40
        if ((rewardAccount.term ?: 0) >= 23) add("REWARD_40")
        // REWARD_41
        if ((rewardAccount.score ?: 0) >= 21) add("REWARD_41")
        // REWARD_42
        if ((rewardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REWARD_42")
        // REWARD_43
        if ((rewardAccount.priority ?: 0) >= 25) add("REWARD_43")
        // REWARD_44
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("REWARD_44")
        // REWARD_45
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REWARD_45")
        // REWARD_46
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.98")) add("REWARD_46")
        // REWARD_47
        if ((rewardAccount.attempts ?: 0) < 28) add("REWARD_47")
        // REWARD_48
        if ((rewardAccount.term ?: 0) >= 20) add("REWARD_48")
        // REWARD_49
        if ((rewardAccount.score ?: 0) > 33) add("REWARD_49")
        // REWARD_50
        if ((rewardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REWARD_50")
        // REWARD_51
        if ((rewardAccount.priority ?: 0) > 11) add("REWARD_51")
        // REWARD_52
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REWARD_52")
        // REWARD_53
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("REWARD_53")
        // REWARD_54
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("27.26")) add("REWARD_54")
        // REWARD_55
        if ((rewardAccount.attempts ?: 0) >= 16) add("REWARD_55")
        // REWARD_56
        if ((rewardAccount.term ?: 0) >= 3) add("REWARD_56")
        // REWARD_57
        if ((rewardAccount.score ?: 0) >= 40) add("REWARD_57")
        // REWARD_58
        if ((rewardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REWARD_58")
        // REWARD_59
        if ((rewardAccount.priority ?: 0) > 11) add("REWARD_59")
        // REWARD_60
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REWARD_60")
        // REWARD_61
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("REWARD_61")
        // REWARD_62
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.41")) add("REWARD_62")
        // REWARD_63
        if ((rewardAccount.attempts ?: 0) < 17) add("REWARD_63")
        // REWARD_64
        if ((rewardAccount.term ?: 0) > 5) add("REWARD_64")
        // REWARD_65
        if ((rewardAccount.score ?: 0) < 3) add("REWARD_65")
        // REWARD_66
        if ((rewardAccount.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REWARD_66")
        // REWARD_67
        if ((rewardAccount.priority ?: 0) > 36) add("REWARD_67")
        // REWARD_68
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REWARD_68")
        // REWARD_69
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("REWARD_69")
        // REWARD_70
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.32")) add("REWARD_70")
        // REWARD_71
        if ((rewardAccount.attempts ?: 0) < 17) add("REWARD_71")
        // REWARD_72
        if ((rewardAccount.term ?: 0) < 34) add("REWARD_72")
        // REWARD_73
        if ((rewardAccount.score ?: 0) < 21) add("REWARD_73")
        // REWARD_74
        if ((rewardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REWARD_74")
        // REWARD_75
        if ((rewardAccount.priority ?: 0) > 28) add("REWARD_75")
        // REWARD_76
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REWARD_76")
        // REWARD_77
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REWARD_77")
        // REWARD_78
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.31")) add("REWARD_78")
        // REWARD_79
        if ((rewardAccount.attempts ?: 0) > 17) add("REWARD_79")
        // REWARD_80
        if ((rewardAccount.term ?: 0) > 2) add("REWARD_80")
        // REWARD_81
        if ((rewardAccount.score ?: 0) > 30) add("REWARD_81")
        // REWARD_82
        if ((rewardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REWARD_82")
        // REWARD_83
        if ((rewardAccount.priority ?: 0) > 36) add("REWARD_83")
        // REWARD_84
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REWARD_84")
        // REWARD_85
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REWARD_85")
        // REWARD_86
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.44")) add("REWARD_86")
        // REWARD_87
        if ((rewardAccount.attempts ?: 0) > 38) add("REWARD_87")
        // REWARD_88
        if ((rewardAccount.term ?: 0) > 26) add("REWARD_88")
        // REWARD_89
        if ((rewardAccount.score ?: 0) > 22) add("REWARD_89")
        // REWARD_90
        if ((rewardAccount.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REWARD_90")
        // REWARD_91
        if ((rewardAccount.priority ?: 0) < 32) add("REWARD_91")
        // REWARD_92
        if ((rewardAccount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("REWARD_92")
        // REWARD_93
        if ((rewardAccount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REWARD_93")
        // REWARD_94
        if ((rewardAccount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.82")) add("REWARD_94")
        // REWARD_95
        if ((rewardAccount.attempts ?: 0) < 6) add("REWARD_95")
        // REWARD_96
        if ((rewardAccount.term ?: 0) >= 36) add("REWARD_96")
        // REWARD_97
        if ((rewardAccount.score ?: 0) < 22) add("REWARD_97")
    }
}
