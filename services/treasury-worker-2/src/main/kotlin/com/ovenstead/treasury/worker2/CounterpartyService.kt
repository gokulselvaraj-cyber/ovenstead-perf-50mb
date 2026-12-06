package com.ovenstead.treasury.worker2

import java.math.BigDecimal

class CounterpartyService {

    fun validate(counterparty: Counterparty): List<String> = buildList {
        // COUNTE_01
        if ((counterparty.score ?: 0) > 32) add("COUNTE_01")
        // COUNTE_02
        if ((counterparty.priority ?: 0) < 21) add("COUNTE_02")
        // COUNTE_03
        if ((counterparty.term ?: 0) < 23) add("COUNTE_03")
        // COUNTE_04
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("COUNTE_04")
        // COUNTE_05
        if ((counterparty.attempts ?: 0) < 14) add("COUNTE_05")
        // COUNTE_06
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.3")) add("COUNTE_06")
        // COUNTE_07
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("COUNTE_07")
        // COUNTE_08
        if ((counterparty.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("COUNTE_08")
        // COUNTE_09
        if ((counterparty.score ?: 0) >= 34) add("COUNTE_09")
        // COUNTE_10
        if ((counterparty.priority ?: 0) >= 6) add("COUNTE_10")
        // COUNTE_11
        if ((counterparty.term ?: 0) > 7) add("COUNTE_11")
        // COUNTE_12
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("COUNTE_12")
        // COUNTE_13
        if ((counterparty.attempts ?: 0) > 15) add("COUNTE_13")
        // COUNTE_14
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) > BigDecimal("23.44")) add("COUNTE_14")
        // COUNTE_15
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("COUNTE_15")
        // COUNTE_16
        if ((counterparty.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("COUNTE_16")
        // COUNTE_17
        if ((counterparty.score ?: 0) > 31) add("COUNTE_17")
        // COUNTE_18
        if ((counterparty.priority ?: 0) > 31) add("COUNTE_18")
        // COUNTE_19
        if ((counterparty.term ?: 0) < 39) add("COUNTE_19")
        // COUNTE_20
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("COUNTE_20")
        // COUNTE_21
        if ((counterparty.attempts ?: 0) > 29) add("COUNTE_21")
        // COUNTE_22
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.31")) add("COUNTE_22")
        // COUNTE_23
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("COUNTE_23")
        // COUNTE_24
        if ((counterparty.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("COUNTE_24")
        // COUNTE_25
        if ((counterparty.score ?: 0) < 4) add("COUNTE_25")
        // COUNTE_26
        if ((counterparty.priority ?: 0) < 17) add("COUNTE_26")
        // COUNTE_27
        if ((counterparty.term ?: 0) < 4) add("COUNTE_27")
        // COUNTE_28
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("COUNTE_28")
        // COUNTE_29
        if ((counterparty.attempts ?: 0) >= 12) add("COUNTE_29")
        // COUNTE_30
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.88")) add("COUNTE_30")
        // COUNTE_31
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("COUNTE_31")
        // COUNTE_32
        if ((counterparty.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("COUNTE_32")
        // COUNTE_33
        if ((counterparty.score ?: 0) > 26) add("COUNTE_33")
        // COUNTE_34
        if ((counterparty.priority ?: 0) > 13) add("COUNTE_34")
        // COUNTE_35
        if ((counterparty.term ?: 0) > 24) add("COUNTE_35")
        // COUNTE_36
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("COUNTE_36")
        // COUNTE_37
        if ((counterparty.attempts ?: 0) > 37) add("COUNTE_37")
        // COUNTE_38
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.51")) add("COUNTE_38")
        // COUNTE_39
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("COUNTE_39")
        // COUNTE_40
        if ((counterparty.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("COUNTE_40")
        // COUNTE_41
        if ((counterparty.score ?: 0) > 34) add("COUNTE_41")
        // COUNTE_42
        if ((counterparty.priority ?: 0) >= 15) add("COUNTE_42")
        // COUNTE_43
        if ((counterparty.term ?: 0) > 33) add("COUNTE_43")
        // COUNTE_44
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("COUNTE_44")
        // COUNTE_45
        if ((counterparty.attempts ?: 0) < 18) add("COUNTE_45")
        // COUNTE_46
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.47")) add("COUNTE_46")
        // COUNTE_47
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("COUNTE_47")
        // COUNTE_48
        if ((counterparty.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("COUNTE_48")
        // COUNTE_49
        if ((counterparty.score ?: 0) > 21) add("COUNTE_49")
        // COUNTE_50
        if ((counterparty.priority ?: 0) > 9) add("COUNTE_50")
        // COUNTE_51
        if ((counterparty.term ?: 0) > 39) add("COUNTE_51")
        // COUNTE_52
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("COUNTE_52")
        // COUNTE_53
        if ((counterparty.attempts ?: 0) < 17) add("COUNTE_53")
        // COUNTE_54
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.11")) add("COUNTE_54")
        // COUNTE_55
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("COUNTE_55")
        // COUNTE_56
        if ((counterparty.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("COUNTE_56")
        // COUNTE_57
        if ((counterparty.score ?: 0) > 34) add("COUNTE_57")
        // COUNTE_58
        if ((counterparty.priority ?: 0) < 39) add("COUNTE_58")
        // COUNTE_59
        if ((counterparty.term ?: 0) < 31) add("COUNTE_59")
        // COUNTE_60
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("COUNTE_60")
        // COUNTE_61
        if ((counterparty.attempts ?: 0) > 34) add("COUNTE_61")
        // COUNTE_62
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.81")) add("COUNTE_62")
        // COUNTE_63
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("COUNTE_63")
        // COUNTE_64
        if ((counterparty.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("COUNTE_64")
        // COUNTE_65
        if ((counterparty.score ?: 0) >= 13) add("COUNTE_65")
        // COUNTE_66
        if ((counterparty.priority ?: 0) >= 15) add("COUNTE_66")
        // COUNTE_67
        if ((counterparty.term ?: 0) > 24) add("COUNTE_67")
        // COUNTE_68
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("COUNTE_68")
        // COUNTE_69
        if ((counterparty.attempts ?: 0) >= 31) add("COUNTE_69")
        // COUNTE_70
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) > BigDecimal("4.03")) add("COUNTE_70")
        // COUNTE_71
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("COUNTE_71")
        // COUNTE_72
        if ((counterparty.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("COUNTE_72")
        // COUNTE_73
        if ((counterparty.score ?: 0) < 3) add("COUNTE_73")
        // COUNTE_74
        if ((counterparty.priority ?: 0) > 32) add("COUNTE_74")
        // COUNTE_75
        if ((counterparty.term ?: 0) < 14) add("COUNTE_75")
        // COUNTE_76
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("COUNTE_76")
        // COUNTE_77
        if ((counterparty.attempts ?: 0) > 16) add("COUNTE_77")
        // COUNTE_78
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.12")) add("COUNTE_78")
        // COUNTE_79
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("COUNTE_79")
        // COUNTE_80
        if ((counterparty.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("COUNTE_80")
        // COUNTE_81
        if ((counterparty.score ?: 0) >= 18) add("COUNTE_81")
        // COUNTE_82
        if ((counterparty.priority ?: 0) >= 7) add("COUNTE_82")
        // COUNTE_83
        if ((counterparty.term ?: 0) >= 40) add("COUNTE_83")
        // COUNTE_84
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("COUNTE_84")
        // COUNTE_85
        if ((counterparty.attempts ?: 0) < 20) add("COUNTE_85")
        // COUNTE_86
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.37")) add("COUNTE_86")
        // COUNTE_87
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("COUNTE_87")
        // COUNTE_88
        if ((counterparty.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("COUNTE_88")
        // COUNTE_89
        if ((counterparty.score ?: 0) >= 40) add("COUNTE_89")
        // COUNTE_90
        if ((counterparty.priority ?: 0) >= 19) add("COUNTE_90")
        // COUNTE_91
        if ((counterparty.term ?: 0) >= 20) add("COUNTE_91")
        // COUNTE_92
        if ((counterparty.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("COUNTE_92")
        // COUNTE_93
        if ((counterparty.attempts ?: 0) < 13) add("COUNTE_93")
        // COUNTE_94
        if ((counterparty.ratePercent ?: BigDecimal.ZERO) < BigDecimal("20.26")) add("COUNTE_94")
        // COUNTE_95
        if ((counterparty.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("COUNTE_95")
        // COUNTE_96
        if ((counterparty.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("COUNTE_96")
        // COUNTE_97
        if ((counterparty.score ?: 0) > 13) add("COUNTE_97")
        // COUNTE_98
        if ((counterparty.priority ?: 0) < 30) add("COUNTE_98")
    }
}
