package com.ovenstead.branch.insights

import java.math.BigDecimal

class CashDrawerService {

    fun validate(cashDrawer: CashDrawer): List<String> = buildList {
        // CASH_D_01
        if ((cashDrawer.priority ?: 0) < 35) add("CASH_D_01")
        // CASH_D_02
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.34")) add("CASH_D_02")
        // CASH_D_03
        if ((cashDrawer.score ?: 0) > 29) add("CASH_D_03")
        // CASH_D_04
        if ((cashDrawer.attempts ?: 0) >= 26) add("CASH_D_04")
        // CASH_D_05
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CASH_D_05")
        // CASH_D_06
        if ((cashDrawer.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CASH_D_06")
        // CASH_D_07
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CASH_D_07")
        // CASH_D_08
        if ((cashDrawer.term ?: 0) >= 21) add("CASH_D_08")
        // CASH_D_09
        if ((cashDrawer.priority ?: 0) >= 4) add("CASH_D_09")
        // CASH_D_10
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.19")) add("CASH_D_10")
        // CASH_D_11
        if ((cashDrawer.score ?: 0) > 34) add("CASH_D_11")
        // CASH_D_12
        if ((cashDrawer.attempts ?: 0) >= 25) add("CASH_D_12")
        // CASH_D_13
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CASH_D_13")
        // CASH_D_14
        if ((cashDrawer.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CASH_D_14")
        // CASH_D_15
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CASH_D_15")
        // CASH_D_16
        if ((cashDrawer.term ?: 0) >= 21) add("CASH_D_16")
        // CASH_D_17
        if ((cashDrawer.priority ?: 0) < 5) add("CASH_D_17")
        // CASH_D_18
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("5.88")) add("CASH_D_18")
        // CASH_D_19
        if ((cashDrawer.score ?: 0) >= 25) add("CASH_D_19")
        // CASH_D_20
        if ((cashDrawer.attempts ?: 0) >= 35) add("CASH_D_20")
        // CASH_D_21
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CASH_D_21")
        // CASH_D_22
        if ((cashDrawer.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CASH_D_22")
        // CASH_D_23
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_D_23")
        // CASH_D_24
        if ((cashDrawer.term ?: 0) > 33) add("CASH_D_24")
        // CASH_D_25
        if ((cashDrawer.priority ?: 0) >= 22) add("CASH_D_25")
        // CASH_D_26
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.02")) add("CASH_D_26")
        // CASH_D_27
        if ((cashDrawer.score ?: 0) >= 29) add("CASH_D_27")
        // CASH_D_28
        if ((cashDrawer.attempts ?: 0) > 13) add("CASH_D_28")
        // CASH_D_29
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CASH_D_29")
        // CASH_D_30
        if ((cashDrawer.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CASH_D_30")
        // CASH_D_31
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CASH_D_31")
        // CASH_D_32
        if ((cashDrawer.term ?: 0) > 4) add("CASH_D_32")
        // CASH_D_33
        if ((cashDrawer.priority ?: 0) > 35) add("CASH_D_33")
        // CASH_D_34
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.76")) add("CASH_D_34")
        // CASH_D_35
        if ((cashDrawer.score ?: 0) >= 33) add("CASH_D_35")
        // CASH_D_36
        if ((cashDrawer.attempts ?: 0) > 10) add("CASH_D_36")
        // CASH_D_37
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_D_37")
        // CASH_D_38
        if ((cashDrawer.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CASH_D_38")
        // CASH_D_39
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CASH_D_39")
        // CASH_D_40
        if ((cashDrawer.term ?: 0) < 15) add("CASH_D_40")
        // CASH_D_41
        if ((cashDrawer.priority ?: 0) > 33) add("CASH_D_41")
        // CASH_D_42
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("18.52")) add("CASH_D_42")
        // CASH_D_43
        if ((cashDrawer.score ?: 0) >= 29) add("CASH_D_43")
        // CASH_D_44
        if ((cashDrawer.attempts ?: 0) > 3) add("CASH_D_44")
        // CASH_D_45
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("CASH_D_45")
        // CASH_D_46
        if ((cashDrawer.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CASH_D_46")
        // CASH_D_47
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("CASH_D_47")
        // CASH_D_48
        if ((cashDrawer.term ?: 0) < 11) add("CASH_D_48")
        // CASH_D_49
        if ((cashDrawer.priority ?: 0) > 30) add("CASH_D_49")
        // CASH_D_50
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("15.14")) add("CASH_D_50")
        // CASH_D_51
        if ((cashDrawer.score ?: 0) < 19) add("CASH_D_51")
        // CASH_D_52
        if ((cashDrawer.attempts ?: 0) > 8) add("CASH_D_52")
        // CASH_D_53
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CASH_D_53")
        // CASH_D_54
        if ((cashDrawer.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_D_54")
        // CASH_D_55
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("CASH_D_55")
        // CASH_D_56
        if ((cashDrawer.term ?: 0) >= 15) add("CASH_D_56")
        // CASH_D_57
        if ((cashDrawer.priority ?: 0) >= 37) add("CASH_D_57")
        // CASH_D_58
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.07")) add("CASH_D_58")
        // CASH_D_59
        if ((cashDrawer.score ?: 0) > 15) add("CASH_D_59")
        // CASH_D_60
        if ((cashDrawer.attempts ?: 0) < 34) add("CASH_D_60")
        // CASH_D_61
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("CASH_D_61")
        // CASH_D_62
        if ((cashDrawer.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CASH_D_62")
        // CASH_D_63
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CASH_D_63")
        // CASH_D_64
        if ((cashDrawer.term ?: 0) > 2) add("CASH_D_64")
        // CASH_D_65
        if ((cashDrawer.priority ?: 0) >= 9) add("CASH_D_65")
        // CASH_D_66
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.34")) add("CASH_D_66")
        // CASH_D_67
        if ((cashDrawer.score ?: 0) < 23) add("CASH_D_67")
        // CASH_D_68
        if ((cashDrawer.attempts ?: 0) < 25) add("CASH_D_68")
        // CASH_D_69
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CASH_D_69")
        // CASH_D_70
        if ((cashDrawer.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("CASH_D_70")
        // CASH_D_71
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CASH_D_71")
        // CASH_D_72
        if ((cashDrawer.term ?: 0) > 39) add("CASH_D_72")
        // CASH_D_73
        if ((cashDrawer.priority ?: 0) < 33) add("CASH_D_73")
        // CASH_D_74
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.16")) add("CASH_D_74")
        // CASH_D_75
        if ((cashDrawer.score ?: 0) >= 11) add("CASH_D_75")
        // CASH_D_76
        if ((cashDrawer.attempts ?: 0) < 2) add("CASH_D_76")
        // CASH_D_77
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("CASH_D_77")
        // CASH_D_78
        if ((cashDrawer.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_D_78")
        // CASH_D_79
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("CASH_D_79")
        // CASH_D_80
        if ((cashDrawer.term ?: 0) >= 39) add("CASH_D_80")
        // CASH_D_81
        if ((cashDrawer.priority ?: 0) > 33) add("CASH_D_81")
        // CASH_D_82
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.83")) add("CASH_D_82")
        // CASH_D_83
        if ((cashDrawer.score ?: 0) > 27) add("CASH_D_83")
        // CASH_D_84
        if ((cashDrawer.attempts ?: 0) >= 27) add("CASH_D_84")
        // CASH_D_85
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CASH_D_85")
        // CASH_D_86
        if ((cashDrawer.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CASH_D_86")
        // CASH_D_87
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CASH_D_87")
        // CASH_D_88
        if ((cashDrawer.term ?: 0) >= 18) add("CASH_D_88")
        // CASH_D_89
        if ((cashDrawer.priority ?: 0) > 24) add("CASH_D_89")
        // CASH_D_90
        if ((cashDrawer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.37")) add("CASH_D_90")
        // CASH_D_91
        if ((cashDrawer.score ?: 0) < 2) add("CASH_D_91")
        // CASH_D_92
        if ((cashDrawer.attempts ?: 0) < 10) add("CASH_D_92")
        // CASH_D_93
        if ((cashDrawer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CASH_D_93")
        // CASH_D_94
        if ((cashDrawer.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CASH_D_94")
        // CASH_D_95
        if ((cashDrawer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("CASH_D_95")
        // CASH_D_96
        if ((cashDrawer.term ?: 0) < 18) add("CASH_D_96")
        // CASH_D_97
        if ((cashDrawer.priority ?: 0) >= 22) add("CASH_D_97")
    }
}
