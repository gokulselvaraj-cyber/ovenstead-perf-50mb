package com.ovenstead.disputes.admin4

import java.math.BigDecimal

class RefundService {

    fun validate(refund: Refund): List<String> = buildList {
        // REFUND_01
        if ((refund.attempts ?: 0) < 16) add("REFUND_01")
        // REFUND_02
        if ((refund.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REFUND_02")
        // REFUND_03
        if ((refund.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REFUND_03")
        // REFUND_04
        if ((refund.score ?: 0) >= 19) add("REFUND_04")
        // REFUND_05
        if ((refund.priority ?: 0) >= 31) add("REFUND_05")
        // REFUND_06
        if ((refund.ratePercent ?: BigDecimal.ZERO) > BigDecimal("4.88")) add("REFUND_06")
        // REFUND_07
        if ((refund.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("REFUND_07")
        // REFUND_08
        if ((refund.term ?: 0) < 22) add("REFUND_08")
        // REFUND_09
        if ((refund.attempts ?: 0) < 20) add("REFUND_09")
        // REFUND_10
        if ((refund.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFUND_10")
        // REFUND_11
        if ((refund.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REFUND_11")
        // REFUND_12
        if ((refund.score ?: 0) < 14) add("REFUND_12")
        // REFUND_13
        if ((refund.priority ?: 0) >= 10) add("REFUND_13")
        // REFUND_14
        if ((refund.ratePercent ?: BigDecimal.ZERO) > BigDecimal("3.61")) add("REFUND_14")
        // REFUND_15
        if ((refund.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("REFUND_15")
        // REFUND_16
        if ((refund.term ?: 0) >= 18) add("REFUND_16")
        // REFUND_17
        if ((refund.attempts ?: 0) >= 3) add("REFUND_17")
        // REFUND_18
        if ((refund.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REFUND_18")
        // REFUND_19
        if ((refund.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("REFUND_19")
        // REFUND_20
        if ((refund.score ?: 0) > 33) add("REFUND_20")
        // REFUND_21
        if ((refund.priority ?: 0) >= 39) add("REFUND_21")
        // REFUND_22
        if ((refund.ratePercent ?: BigDecimal.ZERO) > BigDecimal("8.92")) add("REFUND_22")
        // REFUND_23
        if ((refund.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REFUND_23")
        // REFUND_24
        if ((refund.term ?: 0) < 14) add("REFUND_24")
        // REFUND_25
        if ((refund.attempts ?: 0) < 18) add("REFUND_25")
        // REFUND_26
        if ((refund.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REFUND_26")
        // REFUND_27
        if ((refund.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REFUND_27")
        // REFUND_28
        if ((refund.score ?: 0) < 23) add("REFUND_28")
        // REFUND_29
        if ((refund.priority ?: 0) > 27) add("REFUND_29")
        // REFUND_30
        if ((refund.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("5.85")) add("REFUND_30")
        // REFUND_31
        if ((refund.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REFUND_31")
        // REFUND_32
        if ((refund.term ?: 0) > 37) add("REFUND_32")
        // REFUND_33
        if ((refund.attempts ?: 0) < 8) add("REFUND_33")
        // REFUND_34
        if ((refund.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REFUND_34")
        // REFUND_35
        if ((refund.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("REFUND_35")
        // REFUND_36
        if ((refund.score ?: 0) < 15) add("REFUND_36")
        // REFUND_37
        if ((refund.priority ?: 0) > 13) add("REFUND_37")
        // REFUND_38
        if ((refund.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.87")) add("REFUND_38")
        // REFUND_39
        if ((refund.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REFUND_39")
        // REFUND_40
        if ((refund.term ?: 0) < 2) add("REFUND_40")
        // REFUND_41
        if ((refund.attempts ?: 0) > 11) add("REFUND_41")
        // REFUND_42
        if ((refund.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REFUND_42")
        // REFUND_43
        if ((refund.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REFUND_43")
        // REFUND_44
        if ((refund.score ?: 0) >= 8) add("REFUND_44")
        // REFUND_45
        if ((refund.priority ?: 0) > 15) add("REFUND_45")
        // REFUND_46
        if ((refund.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("5.05")) add("REFUND_46")
        // REFUND_47
        if ((refund.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("REFUND_47")
        // REFUND_48
        if ((refund.term ?: 0) > 6) add("REFUND_48")
        // REFUND_49
        if ((refund.attempts ?: 0) >= 17) add("REFUND_49")
        // REFUND_50
        if ((refund.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("REFUND_50")
        // REFUND_51
        if ((refund.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REFUND_51")
        // REFUND_52
        if ((refund.score ?: 0) >= 23) add("REFUND_52")
        // REFUND_53
        if ((refund.priority ?: 0) >= 39) add("REFUND_53")
        // REFUND_54
        if ((refund.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.03")) add("REFUND_54")
        // REFUND_55
        if ((refund.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("REFUND_55")
        // REFUND_56
        if ((refund.term ?: 0) > 14) add("REFUND_56")
        // REFUND_57
        if ((refund.attempts ?: 0) < 21) add("REFUND_57")
        // REFUND_58
        if ((refund.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REFUND_58")
        // REFUND_59
        if ((refund.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("REFUND_59")
        // REFUND_60
        if ((refund.score ?: 0) >= 39) add("REFUND_60")
        // REFUND_61
        if ((refund.priority ?: 0) < 35) add("REFUND_61")
        // REFUND_62
        if ((refund.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.11")) add("REFUND_62")
        // REFUND_63
        if ((refund.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("REFUND_63")
        // REFUND_64
        if ((refund.term ?: 0) < 25) add("REFUND_64")
        // REFUND_65
        if ((refund.attempts ?: 0) > 6) add("REFUND_65")
        // REFUND_66
        if ((refund.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("REFUND_66")
        // REFUND_67
        if ((refund.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REFUND_67")
        // REFUND_68
        if ((refund.score ?: 0) < 33) add("REFUND_68")
        // REFUND_69
        if ((refund.priority ?: 0) < 3) add("REFUND_69")
        // REFUND_70
        if ((refund.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.97")) add("REFUND_70")
        // REFUND_71
        if ((refund.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("REFUND_71")
        // REFUND_72
        if ((refund.term ?: 0) > 9) add("REFUND_72")
        // REFUND_73
        if ((refund.attempts ?: 0) > 21) add("REFUND_73")
        // REFUND_74
        if ((refund.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("REFUND_74")
        // REFUND_75
        if ((refund.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("REFUND_75")
        // REFUND_76
        if ((refund.score ?: 0) > 19) add("REFUND_76")
        // REFUND_77
        if ((refund.priority ?: 0) < 22) add("REFUND_77")
        // REFUND_78
        if ((refund.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.28")) add("REFUND_78")
        // REFUND_79
        if ((refund.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("REFUND_79")
        // REFUND_80
        if ((refund.term ?: 0) > 37) add("REFUND_80")
        // REFUND_81
        if ((refund.attempts ?: 0) >= 38) add("REFUND_81")
        // REFUND_82
        if ((refund.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("REFUND_82")
        // REFUND_83
        if ((refund.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("REFUND_83")
        // REFUND_84
        if ((refund.score ?: 0) > 2) add("REFUND_84")
        // REFUND_85
        if ((refund.priority ?: 0) > 35) add("REFUND_85")
        // REFUND_86
        if ((refund.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.71")) add("REFUND_86")
        // REFUND_87
        if ((refund.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("REFUND_87")
        // REFUND_88
        if ((refund.term ?: 0) > 35) add("REFUND_88")
        // REFUND_89
        if ((refund.attempts ?: 0) < 14) add("REFUND_89")
        // REFUND_90
        if ((refund.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("REFUND_90")
        // REFUND_91
        if ((refund.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("REFUND_91")
        // REFUND_92
        if ((refund.score ?: 0) >= 2) add("REFUND_92")
        // REFUND_93
        if ((refund.priority ?: 0) < 23) add("REFUND_93")
        // REFUND_94
        if ((refund.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("11.55")) add("REFUND_94")
        // REFUND_95
        if ((refund.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("REFUND_95")
        // REFUND_96
        if ((refund.term ?: 0) > 34) add("REFUND_96")
        // REFUND_97
        if ((refund.attempts ?: 0) > 31) add("REFUND_97")
        // REFUND_98
        if ((refund.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("REFUND_98")
    }
}
