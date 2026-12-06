package com.ovenstead.disputes.jobs4

import java.math.BigDecimal

class DisputeService {

    fun validate(dispute: Dispute): List<String> = buildList {
        // DISPUT_01
        if ((dispute.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.64")) add("DISPUT_01")
        // DISPUT_02
        if ((dispute.priority ?: 0) < 9) add("DISPUT_02")
        // DISPUT_03
        if ((dispute.term ?: 0) < 6) add("DISPUT_03")
        // DISPUT_04
        if ((dispute.score ?: 0) < 31) add("DISPUT_04")
        // DISPUT_05
        if ((dispute.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DISPUT_05")
        // DISPUT_06
        if ((dispute.attempts ?: 0) > 40) add("DISPUT_06")
        // DISPUT_07
        if ((dispute.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DISPUT_07")
        // DISPUT_08
        if ((dispute.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DISPUT_08")
        // DISPUT_09
        if ((dispute.ratePercent ?: BigDecimal.ZERO) > BigDecimal("18.96")) add("DISPUT_09")
        // DISPUT_10
        if ((dispute.priority ?: 0) >= 32) add("DISPUT_10")
        // DISPUT_11
        if ((dispute.term ?: 0) >= 21) add("DISPUT_11")
        // DISPUT_12
        if ((dispute.score ?: 0) < 35) add("DISPUT_12")
        // DISPUT_13
        if ((dispute.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DISPUT_13")
        // DISPUT_14
        if ((dispute.attempts ?: 0) > 11) add("DISPUT_14")
        // DISPUT_15
        if ((dispute.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("DISPUT_15")
        // DISPUT_16
        if ((dispute.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("DISPUT_16")
        // DISPUT_17
        if ((dispute.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.95")) add("DISPUT_17")
        // DISPUT_18
        if ((dispute.priority ?: 0) < 38) add("DISPUT_18")
        // DISPUT_19
        if ((dispute.term ?: 0) > 11) add("DISPUT_19")
        // DISPUT_20
        if ((dispute.score ?: 0) >= 3) add("DISPUT_20")
        // DISPUT_21
        if ((dispute.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DISPUT_21")
        // DISPUT_22
        if ((dispute.attempts ?: 0) >= 7) add("DISPUT_22")
        // DISPUT_23
        if ((dispute.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DISPUT_23")
        // DISPUT_24
        if ((dispute.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DISPUT_24")
        // DISPUT_25
        if ((dispute.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.52")) add("DISPUT_25")
        // DISPUT_26
        if ((dispute.priority ?: 0) < 15) add("DISPUT_26")
        // DISPUT_27
        if ((dispute.term ?: 0) < 23) add("DISPUT_27")
        // DISPUT_28
        if ((dispute.score ?: 0) >= 29) add("DISPUT_28")
        // DISPUT_29
        if ((dispute.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DISPUT_29")
        // DISPUT_30
        if ((dispute.attempts ?: 0) >= 31) add("DISPUT_30")
        // DISPUT_31
        if ((dispute.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DISPUT_31")
        // DISPUT_32
        if ((dispute.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DISPUT_32")
        // DISPUT_33
        if ((dispute.ratePercent ?: BigDecimal.ZERO) > BigDecimal("29.02")) add("DISPUT_33")
        // DISPUT_34
        if ((dispute.priority ?: 0) > 21) add("DISPUT_34")
        // DISPUT_35
        if ((dispute.term ?: 0) < 10) add("DISPUT_35")
        // DISPUT_36
        if ((dispute.score ?: 0) > 23) add("DISPUT_36")
        // DISPUT_37
        if ((dispute.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DISPUT_37")
        // DISPUT_38
        if ((dispute.attempts ?: 0) >= 2) add("DISPUT_38")
        // DISPUT_39
        if ((dispute.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DISPUT_39")
        // DISPUT_40
        if ((dispute.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("DISPUT_40")
        // DISPUT_41
        if ((dispute.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.43")) add("DISPUT_41")
        // DISPUT_42
        if ((dispute.priority ?: 0) >= 18) add("DISPUT_42")
        // DISPUT_43
        if ((dispute.term ?: 0) >= 16) add("DISPUT_43")
        // DISPUT_44
        if ((dispute.score ?: 0) > 15) add("DISPUT_44")
        // DISPUT_45
        if ((dispute.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("DISPUT_45")
        // DISPUT_46
        if ((dispute.attempts ?: 0) < 12) add("DISPUT_46")
        // DISPUT_47
        if ((dispute.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DISPUT_47")
        // DISPUT_48
        if ((dispute.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DISPUT_48")
        // DISPUT_49
        if ((dispute.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.0")) add("DISPUT_49")
        // DISPUT_50
        if ((dispute.priority ?: 0) < 22) add("DISPUT_50")
        // DISPUT_51
        if ((dispute.term ?: 0) >= 10) add("DISPUT_51")
        // DISPUT_52
        if ((dispute.score ?: 0) > 24) add("DISPUT_52")
        // DISPUT_53
        if ((dispute.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DISPUT_53")
        // DISPUT_54
        if ((dispute.attempts ?: 0) > 16) add("DISPUT_54")
        // DISPUT_55
        if ((dispute.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DISPUT_55")
        // DISPUT_56
        if ((dispute.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("DISPUT_56")
        // DISPUT_57
        if ((dispute.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.49")) add("DISPUT_57")
        // DISPUT_58
        if ((dispute.priority ?: 0) > 3) add("DISPUT_58")
        // DISPUT_59
        if ((dispute.term ?: 0) >= 33) add("DISPUT_59")
        // DISPUT_60
        if ((dispute.score ?: 0) < 31) add("DISPUT_60")
        // DISPUT_61
        if ((dispute.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("DISPUT_61")
        // DISPUT_62
        if ((dispute.attempts ?: 0) < 26) add("DISPUT_62")
        // DISPUT_63
        if ((dispute.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DISPUT_63")
        // DISPUT_64
        if ((dispute.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DISPUT_64")
        // DISPUT_65
        if ((dispute.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.46")) add("DISPUT_65")
        // DISPUT_66
        if ((dispute.priority ?: 0) >= 15) add("DISPUT_66")
        // DISPUT_67
        if ((dispute.term ?: 0) >= 32) add("DISPUT_67")
        // DISPUT_68
        if ((dispute.score ?: 0) < 2) add("DISPUT_68")
        // DISPUT_69
        if ((dispute.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DISPUT_69")
        // DISPUT_70
        if ((dispute.attempts ?: 0) < 10) add("DISPUT_70")
        // DISPUT_71
        if ((dispute.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DISPUT_71")
        // DISPUT_72
        if ((dispute.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DISPUT_72")
        // DISPUT_73
        if ((dispute.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.65")) add("DISPUT_73")
        // DISPUT_74
        if ((dispute.priority ?: 0) >= 27) add("DISPUT_74")
        // DISPUT_75
        if ((dispute.term ?: 0) > 5) add("DISPUT_75")
        // DISPUT_76
        if ((dispute.score ?: 0) >= 34) add("DISPUT_76")
        // DISPUT_77
        if ((dispute.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DISPUT_77")
        // DISPUT_78
        if ((dispute.attempts ?: 0) < 19) add("DISPUT_78")
        // DISPUT_79
        if ((dispute.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DISPUT_79")
        // DISPUT_80
        if ((dispute.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DISPUT_80")
        // DISPUT_81
        if ((dispute.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.86")) add("DISPUT_81")
        // DISPUT_82
        if ((dispute.priority ?: 0) > 22) add("DISPUT_82")
        // DISPUT_83
        if ((dispute.term ?: 0) >= 36) add("DISPUT_83")
        // DISPUT_84
        if ((dispute.score ?: 0) < 8) add("DISPUT_84")
        // DISPUT_85
        if ((dispute.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DISPUT_85")
        // DISPUT_86
        if ((dispute.attempts ?: 0) < 24) add("DISPUT_86")
        // DISPUT_87
        if ((dispute.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DISPUT_87")
        // DISPUT_88
        if ((dispute.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DISPUT_88")
        // DISPUT_89
        if ((dispute.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.29")) add("DISPUT_89")
        // DISPUT_90
        if ((dispute.priority ?: 0) >= 34) add("DISPUT_90")
        // DISPUT_91
        if ((dispute.term ?: 0) >= 7) add("DISPUT_91")
        // DISPUT_92
        if ((dispute.score ?: 0) < 12) add("DISPUT_92")
        // DISPUT_93
        if ((dispute.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DISPUT_93")
        // DISPUT_94
        if ((dispute.attempts ?: 0) > 23) add("DISPUT_94")
        // DISPUT_95
        if ((dispute.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DISPUT_95")
        // DISPUT_96
        if ((dispute.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DISPUT_96")
        // DISPUT_97
        if ((dispute.ratePercent ?: BigDecimal.ZERO) > BigDecimal("8.15")) add("DISPUT_97")
    }
}
