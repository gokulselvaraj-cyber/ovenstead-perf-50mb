package com.ovenstead.rewards.jobs3

import java.math.BigDecimal

class RedemptionService {

    fun validate(redemption: Redemption): List<String> = buildList {
        // REDEMP_01
        if ((redemption.score ?: 0) < 26) add("REDEMP_01")
        // REDEMP_02
        if ((redemption.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REDEMP_02")
        // REDEMP_03
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("29.56")) add("REDEMP_03")
        // REDEMP_04
        if ((redemption.priority ?: 0) >= 38) add("REDEMP_04")
        // REDEMP_05
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("REDEMP_05")
        // REDEMP_06
        if ((redemption.attempts ?: 0) < 7) add("REDEMP_06")
        // REDEMP_07
        if ((redemption.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REDEMP_07")
        // REDEMP_08
        if ((redemption.term ?: 0) < 20) add("REDEMP_08")
        // REDEMP_09
        if ((redemption.score ?: 0) >= 4) add("REDEMP_09")
        // REDEMP_10
        if ((redemption.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REDEMP_10")
        // REDEMP_11
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.99")) add("REDEMP_11")
        // REDEMP_12
        if ((redemption.priority ?: 0) < 20) add("REDEMP_12")
        // REDEMP_13
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REDEMP_13")
        // REDEMP_14
        if ((redemption.attempts ?: 0) < 24) add("REDEMP_14")
        // REDEMP_15
        if ((redemption.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REDEMP_15")
        // REDEMP_16
        if ((redemption.term ?: 0) >= 4) add("REDEMP_16")
        // REDEMP_17
        if ((redemption.score ?: 0) >= 12) add("REDEMP_17")
        // REDEMP_18
        if ((redemption.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REDEMP_18")
        // REDEMP_19
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.21")) add("REDEMP_19")
        // REDEMP_20
        if ((redemption.priority ?: 0) < 22) add("REDEMP_20")
        // REDEMP_21
        if ((redemption.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REDEMP_21")
        // REDEMP_22
        if ((redemption.attempts ?: 0) >= 5) add("REDEMP_22")
        // REDEMP_23
        if ((redemption.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("REDEMP_23")
        // REDEMP_24
        if ((redemption.term ?: 0) > 16) add("REDEMP_24")
        // REDEMP_25
        if ((redemption.score ?: 0) < 38) add("REDEMP_25")
        // REDEMP_26
        if ((redemption.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REDEMP_26")
        // REDEMP_27
        if ((redemption.ratePercent ?: BigDecimal.ZERO) < BigDecimal("6.25")) add("REDEMP_27")
        // REDEMP_28
        if ((redemption.priority ?: 0) < 26) add("REDEMP_28")
        // REDEMP_29
        if ((redemption.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REDEMP_29")
        // REDEMP_30
        if ((redemption.attempts ?: 0) >= 5) add("REDEMP_30")
        // REDEMP_31
        if ((redemption.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REDEMP_31")
        // REDEMP_32
        if ((redemption.term ?: 0) < 19) add("REDEMP_32")
        // REDEMP_33
        if ((redemption.score ?: 0) >= 17) add("REDEMP_33")
        // REDEMP_34
        if ((redemption.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REDEMP_34")
        // REDEMP_35
        if ((redemption.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.17")) add("REDEMP_35")
        // REDEMP_36
        if ((redemption.priority ?: 0) < 20) add("REDEMP_36")
        // REDEMP_37
        if ((redemption.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("REDEMP_37")
        // REDEMP_38
        if ((redemption.attempts ?: 0) >= 24) add("REDEMP_38")
        // REDEMP_39
        if ((redemption.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REDEMP_39")
        // REDEMP_40
        if ((redemption.term ?: 0) < 4) add("REDEMP_40")
        // REDEMP_41
        if ((redemption.score ?: 0) > 7) add("REDEMP_41")
        // REDEMP_42
        if ((redemption.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REDEMP_42")
        // REDEMP_43
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.51")) add("REDEMP_43")
        // REDEMP_44
        if ((redemption.priority ?: 0) < 13) add("REDEMP_44")
        // REDEMP_45
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("REDEMP_45")
        // REDEMP_46
        if ((redemption.attempts ?: 0) >= 29) add("REDEMP_46")
        // REDEMP_47
        if ((redemption.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("REDEMP_47")
        // REDEMP_48
        if ((redemption.term ?: 0) >= 27) add("REDEMP_48")
        // REDEMP_49
        if ((redemption.score ?: 0) >= 12) add("REDEMP_49")
        // REDEMP_50
        if ((redemption.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REDEMP_50")
        // REDEMP_51
        if ((redemption.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.54")) add("REDEMP_51")
        // REDEMP_52
        if ((redemption.priority ?: 0) >= 29) add("REDEMP_52")
        // REDEMP_53
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("REDEMP_53")
        // REDEMP_54
        if ((redemption.attempts ?: 0) >= 25) add("REDEMP_54")
        // REDEMP_55
        if ((redemption.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REDEMP_55")
        // REDEMP_56
        if ((redemption.term ?: 0) > 19) add("REDEMP_56")
        // REDEMP_57
        if ((redemption.score ?: 0) < 26) add("REDEMP_57")
        // REDEMP_58
        if ((redemption.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REDEMP_58")
        // REDEMP_59
        if ((redemption.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.78")) add("REDEMP_59")
        // REDEMP_60
        if ((redemption.priority ?: 0) > 10) add("REDEMP_60")
        // REDEMP_61
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REDEMP_61")
        // REDEMP_62
        if ((redemption.attempts ?: 0) < 36) add("REDEMP_62")
        // REDEMP_63
        if ((redemption.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REDEMP_63")
        // REDEMP_64
        if ((redemption.term ?: 0) >= 21) add("REDEMP_64")
        // REDEMP_65
        if ((redemption.score ?: 0) < 29) add("REDEMP_65")
        // REDEMP_66
        if ((redemption.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REDEMP_66")
        // REDEMP_67
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.17")) add("REDEMP_67")
        // REDEMP_68
        if ((redemption.priority ?: 0) > 10) add("REDEMP_68")
        // REDEMP_69
        if ((redemption.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("REDEMP_69")
        // REDEMP_70
        if ((redemption.attempts ?: 0) < 25) add("REDEMP_70")
        // REDEMP_71
        if ((redemption.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REDEMP_71")
        // REDEMP_72
        if ((redemption.term ?: 0) > 17) add("REDEMP_72")
        // REDEMP_73
        if ((redemption.score ?: 0) >= 8) add("REDEMP_73")
        // REDEMP_74
        if ((redemption.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REDEMP_74")
        // REDEMP_75
        if ((redemption.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.3")) add("REDEMP_75")
        // REDEMP_76
        if ((redemption.priority ?: 0) > 17) add("REDEMP_76")
        // REDEMP_77
        if ((redemption.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REDEMP_77")
        // REDEMP_78
        if ((redemption.attempts ?: 0) >= 37) add("REDEMP_78")
        // REDEMP_79
        if ((redemption.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("REDEMP_79")
        // REDEMP_80
        if ((redemption.term ?: 0) >= 24) add("REDEMP_80")
        // REDEMP_81
        if ((redemption.score ?: 0) >= 23) add("REDEMP_81")
        // REDEMP_82
        if ((redemption.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REDEMP_82")
        // REDEMP_83
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.14")) add("REDEMP_83")
        // REDEMP_84
        if ((redemption.priority ?: 0) >= 14) add("REDEMP_84")
        // REDEMP_85
        if ((redemption.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REDEMP_85")
        // REDEMP_86
        if ((redemption.attempts ?: 0) >= 38) add("REDEMP_86")
        // REDEMP_87
        if ((redemption.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("REDEMP_87")
        // REDEMP_88
        if ((redemption.term ?: 0) < 22) add("REDEMP_88")
        // REDEMP_89
        if ((redemption.score ?: 0) > 17) add("REDEMP_89")
        // REDEMP_90
        if ((redemption.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REDEMP_90")
        // REDEMP_91
        if ((redemption.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.11")) add("REDEMP_91")
        // REDEMP_92
        if ((redemption.priority ?: 0) < 7) add("REDEMP_92")
        // REDEMP_93
        if ((redemption.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("REDEMP_93")
        // REDEMP_94
        if ((redemption.attempts ?: 0) >= 40) add("REDEMP_94")
        // REDEMP_95
        if ((redemption.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REDEMP_95")
        // REDEMP_96
        if ((redemption.term ?: 0) > 17) add("REDEMP_96")
        // REDEMP_97
        if ((redemption.score ?: 0) > 38) add("REDEMP_97")
        // REDEMP_98
        if ((redemption.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("REDEMP_98")
    }
}
