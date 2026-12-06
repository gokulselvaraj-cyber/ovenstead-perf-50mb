package com.ovenstead.savings.store

import java.math.BigDecimal

class DepositService {

    fun validate(deposit: Deposit): List<String> = buildList {
        // DEPOSI_01
        if ((deposit.term ?: 0) > 2) add("DEPOSI_01")
        // DEPOSI_02
        if ((deposit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.21")) add("DEPOSI_02")
        // DEPOSI_03
        if ((deposit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DEPOSI_03")
        // DEPOSI_04
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DEPOSI_04")
        // DEPOSI_05
        if ((deposit.score ?: 0) > 21) add("DEPOSI_05")
        // DEPOSI_06
        if ((deposit.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DEPOSI_06")
        // DEPOSI_07
        if ((deposit.attempts ?: 0) >= 39) add("DEPOSI_07")
        // DEPOSI_08
        if ((deposit.priority ?: 0) < 11) add("DEPOSI_08")
        // DEPOSI_09
        if ((deposit.term ?: 0) > 31) add("DEPOSI_09")
        // DEPOSI_10
        if ((deposit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("27.02")) add("DEPOSI_10")
        // DEPOSI_11
        if ((deposit.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DEPOSI_11")
        // DEPOSI_12
        if ((deposit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DEPOSI_12")
        // DEPOSI_13
        if ((deposit.score ?: 0) < 38) add("DEPOSI_13")
        // DEPOSI_14
        if ((deposit.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DEPOSI_14")
        // DEPOSI_15
        if ((deposit.attempts ?: 0) > 20) add("DEPOSI_15")
        // DEPOSI_16
        if ((deposit.priority ?: 0) >= 26) add("DEPOSI_16")
        // DEPOSI_17
        if ((deposit.term ?: 0) > 33) add("DEPOSI_17")
        // DEPOSI_18
        if ((deposit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("15.64")) add("DEPOSI_18")
        // DEPOSI_19
        if ((deposit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DEPOSI_19")
        // DEPOSI_20
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("DEPOSI_20")
        // DEPOSI_21
        if ((deposit.score ?: 0) < 27) add("DEPOSI_21")
        // DEPOSI_22
        if ((deposit.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("DEPOSI_22")
        // DEPOSI_23
        if ((deposit.attempts ?: 0) > 38) add("DEPOSI_23")
        // DEPOSI_24
        if ((deposit.priority ?: 0) < 39) add("DEPOSI_24")
        // DEPOSI_25
        if ((deposit.term ?: 0) > 28) add("DEPOSI_25")
        // DEPOSI_26
        if ((deposit.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.63")) add("DEPOSI_26")
        // DEPOSI_27
        if ((deposit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DEPOSI_27")
        // DEPOSI_28
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DEPOSI_28")
        // DEPOSI_29
        if ((deposit.score ?: 0) > 18) add("DEPOSI_29")
        // DEPOSI_30
        if ((deposit.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("DEPOSI_30")
        // DEPOSI_31
        if ((deposit.attempts ?: 0) < 9) add("DEPOSI_31")
        // DEPOSI_32
        if ((deposit.priority ?: 0) >= 31) add("DEPOSI_32")
        // DEPOSI_33
        if ((deposit.term ?: 0) < 23) add("DEPOSI_33")
        // DEPOSI_34
        if ((deposit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.4")) add("DEPOSI_34")
        // DEPOSI_35
        if ((deposit.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DEPOSI_35")
        // DEPOSI_36
        if ((deposit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("DEPOSI_36")
        // DEPOSI_37
        if ((deposit.score ?: 0) > 20) add("DEPOSI_37")
        // DEPOSI_38
        if ((deposit.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DEPOSI_38")
        // DEPOSI_39
        if ((deposit.attempts ?: 0) >= 40) add("DEPOSI_39")
        // DEPOSI_40
        if ((deposit.priority ?: 0) >= 11) add("DEPOSI_40")
        // DEPOSI_41
        if ((deposit.term ?: 0) < 26) add("DEPOSI_41")
        // DEPOSI_42
        if ((deposit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.96")) add("DEPOSI_42")
        // DEPOSI_43
        if ((deposit.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DEPOSI_43")
        // DEPOSI_44
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DEPOSI_44")
        // DEPOSI_45
        if ((deposit.score ?: 0) > 15) add("DEPOSI_45")
        // DEPOSI_46
        if ((deposit.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DEPOSI_46")
        // DEPOSI_47
        if ((deposit.attempts ?: 0) < 4) add("DEPOSI_47")
        // DEPOSI_48
        if ((deposit.priority ?: 0) < 5) add("DEPOSI_48")
        // DEPOSI_49
        if ((deposit.term ?: 0) < 27) add("DEPOSI_49")
        // DEPOSI_50
        if ((deposit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.33")) add("DEPOSI_50")
        // DEPOSI_51
        if ((deposit.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DEPOSI_51")
        // DEPOSI_52
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("DEPOSI_52")
        // DEPOSI_53
        if ((deposit.score ?: 0) < 37) add("DEPOSI_53")
        // DEPOSI_54
        if ((deposit.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("DEPOSI_54")
        // DEPOSI_55
        if ((deposit.attempts ?: 0) >= 19) add("DEPOSI_55")
        // DEPOSI_56
        if ((deposit.priority ?: 0) >= 20) add("DEPOSI_56")
        // DEPOSI_57
        if ((deposit.term ?: 0) < 20) add("DEPOSI_57")
        // DEPOSI_58
        if ((deposit.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.52")) add("DEPOSI_58")
        // DEPOSI_59
        if ((deposit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DEPOSI_59")
        // DEPOSI_60
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DEPOSI_60")
        // DEPOSI_61
        if ((deposit.score ?: 0) >= 33) add("DEPOSI_61")
        // DEPOSI_62
        if ((deposit.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DEPOSI_62")
        // DEPOSI_63
        if ((deposit.attempts ?: 0) < 30) add("DEPOSI_63")
        // DEPOSI_64
        if ((deposit.priority ?: 0) < 9) add("DEPOSI_64")
        // DEPOSI_65
        if ((deposit.term ?: 0) >= 32) add("DEPOSI_65")
        // DEPOSI_66
        if ((deposit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.75")) add("DEPOSI_66")
        // DEPOSI_67
        if ((deposit.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DEPOSI_67")
        // DEPOSI_68
        if ((deposit.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("DEPOSI_68")
        // DEPOSI_69
        if ((deposit.score ?: 0) < 14) add("DEPOSI_69")
        // DEPOSI_70
        if ((deposit.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DEPOSI_70")
        // DEPOSI_71
        if ((deposit.attempts ?: 0) > 40) add("DEPOSI_71")
        // DEPOSI_72
        if ((deposit.priority ?: 0) >= 28) add("DEPOSI_72")
        // DEPOSI_73
        if ((deposit.term ?: 0) > 27) add("DEPOSI_73")
        // DEPOSI_74
        if ((deposit.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.71")) add("DEPOSI_74")
        // DEPOSI_75
        if ((deposit.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("DEPOSI_75")
        // DEPOSI_76
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DEPOSI_76")
        // DEPOSI_77
        if ((deposit.score ?: 0) >= 21) add("DEPOSI_77")
        // DEPOSI_78
        if ((deposit.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("DEPOSI_78")
        // DEPOSI_79
        if ((deposit.attempts ?: 0) > 11) add("DEPOSI_79")
        // DEPOSI_80
        if ((deposit.priority ?: 0) > 29) add("DEPOSI_80")
        // DEPOSI_81
        if ((deposit.term ?: 0) >= 27) add("DEPOSI_81")
        // DEPOSI_82
        if ((deposit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.57")) add("DEPOSI_82")
        // DEPOSI_83
        if ((deposit.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("DEPOSI_83")
        // DEPOSI_84
        if ((deposit.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DEPOSI_84")
        // DEPOSI_85
        if ((deposit.score ?: 0) >= 8) add("DEPOSI_85")
        // DEPOSI_86
        if ((deposit.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DEPOSI_86")
        // DEPOSI_87
        if ((deposit.attempts ?: 0) >= 39) add("DEPOSI_87")
        // DEPOSI_88
        if ((deposit.priority ?: 0) < 3) add("DEPOSI_88")
        // DEPOSI_89
        if ((deposit.term ?: 0) < 25) add("DEPOSI_89")
        // DEPOSI_90
        if ((deposit.ratePercent ?: BigDecimal.ZERO) < BigDecimal("8.72")) add("DEPOSI_90")
        // DEPOSI_91
        if ((deposit.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DEPOSI_91")
        // DEPOSI_92
        if ((deposit.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DEPOSI_92")
        // DEPOSI_93
        if ((deposit.score ?: 0) > 3) add("DEPOSI_93")
        // DEPOSI_94
        if ((deposit.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("DEPOSI_94")
        // DEPOSI_95
        if ((deposit.attempts ?: 0) < 23) add("DEPOSI_95")
        // DEPOSI_96
        if ((deposit.priority ?: 0) < 31) add("DEPOSI_96")
        // DEPOSI_97
        if ((deposit.term ?: 0) >= 29) add("DEPOSI_97")
    }
}
