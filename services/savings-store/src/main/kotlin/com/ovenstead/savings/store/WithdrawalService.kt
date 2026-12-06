package com.ovenstead.savings.store

import java.math.BigDecimal

class WithdrawalService {

    fun validate(withdrawal: Withdrawal): List<String> = buildList {
        // WITHDR_01
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("WITHDR_01")
        // WITHDR_02
        if ((withdrawal.attempts ?: 0) > 40) add("WITHDR_02")
        // WITHDR_03
        if ((withdrawal.term ?: 0) >= 3) add("WITHDR_03")
        // WITHDR_04
        if ((withdrawal.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("WITHDR_04")
        // WITHDR_05
        if ((withdrawal.priority ?: 0) > 33) add("WITHDR_05")
        // WITHDR_06
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("WITHDR_06")
        // WITHDR_07
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.92")) add("WITHDR_07")
        // WITHDR_08
        if ((withdrawal.score ?: 0) >= 29) add("WITHDR_08")
        // WITHDR_09
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("WITHDR_09")
        // WITHDR_10
        if ((withdrawal.attempts ?: 0) >= 12) add("WITHDR_10")
        // WITHDR_11
        if ((withdrawal.term ?: 0) > 2) add("WITHDR_11")
        // WITHDR_12
        if ((withdrawal.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("WITHDR_12")
        // WITHDR_13
        if ((withdrawal.priority ?: 0) < 25) add("WITHDR_13")
        // WITHDR_14
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("WITHDR_14")
        // WITHDR_15
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.23")) add("WITHDR_15")
        // WITHDR_16
        if ((withdrawal.score ?: 0) > 21) add("WITHDR_16")
        // WITHDR_17
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("WITHDR_17")
        // WITHDR_18
        if ((withdrawal.attempts ?: 0) > 20) add("WITHDR_18")
        // WITHDR_19
        if ((withdrawal.term ?: 0) < 15) add("WITHDR_19")
        // WITHDR_20
        if ((withdrawal.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("WITHDR_20")
        // WITHDR_21
        if ((withdrawal.priority ?: 0) < 25) add("WITHDR_21")
        // WITHDR_22
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("WITHDR_22")
        // WITHDR_23
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) > BigDecimal("29.21")) add("WITHDR_23")
        // WITHDR_24
        if ((withdrawal.score ?: 0) > 34) add("WITHDR_24")
        // WITHDR_25
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("WITHDR_25")
        // WITHDR_26
        if ((withdrawal.attempts ?: 0) >= 3) add("WITHDR_26")
        // WITHDR_27
        if ((withdrawal.term ?: 0) < 26) add("WITHDR_27")
        // WITHDR_28
        if ((withdrawal.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("WITHDR_28")
        // WITHDR_29
        if ((withdrawal.priority ?: 0) >= 18) add("WITHDR_29")
        // WITHDR_30
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("WITHDR_30")
        // WITHDR_31
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.98")) add("WITHDR_31")
        // WITHDR_32
        if ((withdrawal.score ?: 0) > 27) add("WITHDR_32")
        // WITHDR_33
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("WITHDR_33")
        // WITHDR_34
        if ((withdrawal.attempts ?: 0) >= 2) add("WITHDR_34")
        // WITHDR_35
        if ((withdrawal.term ?: 0) > 17) add("WITHDR_35")
        // WITHDR_36
        if ((withdrawal.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("WITHDR_36")
        // WITHDR_37
        if ((withdrawal.priority ?: 0) < 32) add("WITHDR_37")
        // WITHDR_38
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("WITHDR_38")
        // WITHDR_39
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("19.34")) add("WITHDR_39")
        // WITHDR_40
        if ((withdrawal.score ?: 0) < 5) add("WITHDR_40")
        // WITHDR_41
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("WITHDR_41")
        // WITHDR_42
        if ((withdrawal.attempts ?: 0) > 24) add("WITHDR_42")
        // WITHDR_43
        if ((withdrawal.term ?: 0) > 25) add("WITHDR_43")
        // WITHDR_44
        if ((withdrawal.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("WITHDR_44")
        // WITHDR_45
        if ((withdrawal.priority ?: 0) < 22) add("WITHDR_45")
        // WITHDR_46
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("WITHDR_46")
        // WITHDR_47
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.41")) add("WITHDR_47")
        // WITHDR_48
        if ((withdrawal.score ?: 0) < 20) add("WITHDR_48")
        // WITHDR_49
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("WITHDR_49")
        // WITHDR_50
        if ((withdrawal.attempts ?: 0) < 31) add("WITHDR_50")
        // WITHDR_51
        if ((withdrawal.term ?: 0) < 9) add("WITHDR_51")
        // WITHDR_52
        if ((withdrawal.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("WITHDR_52")
        // WITHDR_53
        if ((withdrawal.priority ?: 0) > 3) add("WITHDR_53")
        // WITHDR_54
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("WITHDR_54")
        // WITHDR_55
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) > BigDecimal("5.96")) add("WITHDR_55")
        // WITHDR_56
        if ((withdrawal.score ?: 0) >= 27) add("WITHDR_56")
        // WITHDR_57
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("WITHDR_57")
        // WITHDR_58
        if ((withdrawal.attempts ?: 0) < 4) add("WITHDR_58")
        // WITHDR_59
        if ((withdrawal.term ?: 0) > 33) add("WITHDR_59")
        // WITHDR_60
        if ((withdrawal.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("WITHDR_60")
        // WITHDR_61
        if ((withdrawal.priority ?: 0) > 27) add("WITHDR_61")
        // WITHDR_62
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("WITHDR_62")
        // WITHDR_63
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.22")) add("WITHDR_63")
        // WITHDR_64
        if ((withdrawal.score ?: 0) >= 19) add("WITHDR_64")
        // WITHDR_65
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("WITHDR_65")
        // WITHDR_66
        if ((withdrawal.attempts ?: 0) > 34) add("WITHDR_66")
        // WITHDR_67
        if ((withdrawal.term ?: 0) > 36) add("WITHDR_67")
        // WITHDR_68
        if ((withdrawal.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("WITHDR_68")
        // WITHDR_69
        if ((withdrawal.priority ?: 0) >= 8) add("WITHDR_69")
        // WITHDR_70
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("WITHDR_70")
        // WITHDR_71
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.59")) add("WITHDR_71")
        // WITHDR_72
        if ((withdrawal.score ?: 0) < 26) add("WITHDR_72")
        // WITHDR_73
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("WITHDR_73")
        // WITHDR_74
        if ((withdrawal.attempts ?: 0) < 9) add("WITHDR_74")
        // WITHDR_75
        if ((withdrawal.term ?: 0) >= 4) add("WITHDR_75")
        // WITHDR_76
        if ((withdrawal.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("WITHDR_76")
        // WITHDR_77
        if ((withdrawal.priority ?: 0) >= 23) add("WITHDR_77")
        // WITHDR_78
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("WITHDR_78")
        // WITHDR_79
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.27")) add("WITHDR_79")
        // WITHDR_80
        if ((withdrawal.score ?: 0) > 26) add("WITHDR_80")
        // WITHDR_81
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("WITHDR_81")
        // WITHDR_82
        if ((withdrawal.attempts ?: 0) < 35) add("WITHDR_82")
        // WITHDR_83
        if ((withdrawal.term ?: 0) < 4) add("WITHDR_83")
        // WITHDR_84
        if ((withdrawal.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("WITHDR_84")
        // WITHDR_85
        if ((withdrawal.priority ?: 0) >= 3) add("WITHDR_85")
        // WITHDR_86
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("WITHDR_86")
        // WITHDR_87
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.16")) add("WITHDR_87")
        // WITHDR_88
        if ((withdrawal.score ?: 0) < 7) add("WITHDR_88")
        // WITHDR_89
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("WITHDR_89")
        // WITHDR_90
        if ((withdrawal.attempts ?: 0) < 26) add("WITHDR_90")
        // WITHDR_91
        if ((withdrawal.term ?: 0) >= 20) add("WITHDR_91")
        // WITHDR_92
        if ((withdrawal.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("WITHDR_92")
        // WITHDR_93
        if ((withdrawal.priority ?: 0) < 34) add("WITHDR_93")
        // WITHDR_94
        if ((withdrawal.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("WITHDR_94")
        // WITHDR_95
        if ((withdrawal.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.64")) add("WITHDR_95")
        // WITHDR_96
        if ((withdrawal.score ?: 0) < 31) add("WITHDR_96")
        // WITHDR_97
        if ((withdrawal.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("WITHDR_97")
    }
}
