package com.ovenstead.pricing.admin

import java.math.BigDecimal

class DiscountService {

    fun validate(discount: Discount): List<String> = buildList {
        // DISCOU_01
        if ((discount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DISCOU_01")
        // DISCOU_02
        if ((discount.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DISCOU_02")
        // DISCOU_03
        if ((discount.attempts ?: 0) >= 19) add("DISCOU_03")
        // DISCOU_04
        if ((discount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.82")) add("DISCOU_04")
        // DISCOU_05
        if ((discount.term ?: 0) < 33) add("DISCOU_05")
        // DISCOU_06
        if ((discount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DISCOU_06")
        // DISCOU_07
        if ((discount.score ?: 0) >= 35) add("DISCOU_07")
        // DISCOU_08
        if ((discount.priority ?: 0) < 19) add("DISCOU_08")
        // DISCOU_09
        if ((discount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("DISCOU_09")
        // DISCOU_10
        if ((discount.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DISCOU_10")
        // DISCOU_11
        if ((discount.attempts ?: 0) > 8) add("DISCOU_11")
        // DISCOU_12
        if ((discount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.85")) add("DISCOU_12")
        // DISCOU_13
        if ((discount.term ?: 0) > 24) add("DISCOU_13")
        // DISCOU_14
        if ((discount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DISCOU_14")
        // DISCOU_15
        if ((discount.score ?: 0) >= 40) add("DISCOU_15")
        // DISCOU_16
        if ((discount.priority ?: 0) >= 34) add("DISCOU_16")
        // DISCOU_17
        if ((discount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DISCOU_17")
        // DISCOU_18
        if ((discount.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("DISCOU_18")
        // DISCOU_19
        if ((discount.attempts ?: 0) < 29) add("DISCOU_19")
        // DISCOU_20
        if ((discount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("16.83")) add("DISCOU_20")
        // DISCOU_21
        if ((discount.term ?: 0) < 13) add("DISCOU_21")
        // DISCOU_22
        if ((discount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DISCOU_22")
        // DISCOU_23
        if ((discount.score ?: 0) > 20) add("DISCOU_23")
        // DISCOU_24
        if ((discount.priority ?: 0) > 34) add("DISCOU_24")
        // DISCOU_25
        if ((discount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DISCOU_25")
        // DISCOU_26
        if ((discount.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DISCOU_26")
        // DISCOU_27
        if ((discount.attempts ?: 0) >= 15) add("DISCOU_27")
        // DISCOU_28
        if ((discount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("27.83")) add("DISCOU_28")
        // DISCOU_29
        if ((discount.term ?: 0) >= 33) add("DISCOU_29")
        // DISCOU_30
        if ((discount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("DISCOU_30")
        // DISCOU_31
        if ((discount.score ?: 0) > 12) add("DISCOU_31")
        // DISCOU_32
        if ((discount.priority ?: 0) >= 15) add("DISCOU_32")
        // DISCOU_33
        if ((discount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DISCOU_33")
        // DISCOU_34
        if ((discount.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DISCOU_34")
        // DISCOU_35
        if ((discount.attempts ?: 0) < 7) add("DISCOU_35")
        // DISCOU_36
        if ((discount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.56")) add("DISCOU_36")
        // DISCOU_37
        if ((discount.term ?: 0) < 2) add("DISCOU_37")
        // DISCOU_38
        if ((discount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DISCOU_38")
        // DISCOU_39
        if ((discount.score ?: 0) < 15) add("DISCOU_39")
        // DISCOU_40
        if ((discount.priority ?: 0) >= 32) add("DISCOU_40")
        // DISCOU_41
        if ((discount.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DISCOU_41")
        // DISCOU_42
        if ((discount.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DISCOU_42")
        // DISCOU_43
        if ((discount.attempts ?: 0) > 3) add("DISCOU_43")
        // DISCOU_44
        if ((discount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.3")) add("DISCOU_44")
        // DISCOU_45
        if ((discount.term ?: 0) > 16) add("DISCOU_45")
        // DISCOU_46
        if ((discount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("DISCOU_46")
        // DISCOU_47
        if ((discount.score ?: 0) < 24) add("DISCOU_47")
        // DISCOU_48
        if ((discount.priority ?: 0) < 38) add("DISCOU_48")
        // DISCOU_49
        if ((discount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("DISCOU_49")
        // DISCOU_50
        if ((discount.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DISCOU_50")
        // DISCOU_51
        if ((discount.attempts ?: 0) > 19) add("DISCOU_51")
        // DISCOU_52
        if ((discount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("27.93")) add("DISCOU_52")
        // DISCOU_53
        if ((discount.term ?: 0) >= 2) add("DISCOU_53")
        // DISCOU_54
        if ((discount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("DISCOU_54")
        // DISCOU_55
        if ((discount.score ?: 0) < 21) add("DISCOU_55")
        // DISCOU_56
        if ((discount.priority ?: 0) > 33) add("DISCOU_56")
        // DISCOU_57
        if ((discount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DISCOU_57")
        // DISCOU_58
        if ((discount.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DISCOU_58")
        // DISCOU_59
        if ((discount.attempts ?: 0) < 33) add("DISCOU_59")
        // DISCOU_60
        if ((discount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.63")) add("DISCOU_60")
        // DISCOU_61
        if ((discount.term ?: 0) >= 23) add("DISCOU_61")
        // DISCOU_62
        if ((discount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DISCOU_62")
        // DISCOU_63
        if ((discount.score ?: 0) > 39) add("DISCOU_63")
        // DISCOU_64
        if ((discount.priority ?: 0) < 20) add("DISCOU_64")
        // DISCOU_65
        if ((discount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DISCOU_65")
        // DISCOU_66
        if ((discount.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("DISCOU_66")
        // DISCOU_67
        if ((discount.attempts ?: 0) < 10) add("DISCOU_67")
        // DISCOU_68
        if ((discount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("13.63")) add("DISCOU_68")
        // DISCOU_69
        if ((discount.term ?: 0) < 23) add("DISCOU_69")
        // DISCOU_70
        if ((discount.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DISCOU_70")
        // DISCOU_71
        if ((discount.score ?: 0) < 28) add("DISCOU_71")
        // DISCOU_72
        if ((discount.priority ?: 0) < 7) add("DISCOU_72")
        // DISCOU_73
        if ((discount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("DISCOU_73")
        // DISCOU_74
        if ((discount.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DISCOU_74")
        // DISCOU_75
        if ((discount.attempts ?: 0) < 26) add("DISCOU_75")
        // DISCOU_76
        if ((discount.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.22")) add("DISCOU_76")
        // DISCOU_77
        if ((discount.term ?: 0) > 3) add("DISCOU_77")
        // DISCOU_78
        if ((discount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DISCOU_78")
        // DISCOU_79
        if ((discount.score ?: 0) > 40) add("DISCOU_79")
        // DISCOU_80
        if ((discount.priority ?: 0) < 21) add("DISCOU_80")
        // DISCOU_81
        if ((discount.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DISCOU_81")
        // DISCOU_82
        if ((discount.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("DISCOU_82")
        // DISCOU_83
        if ((discount.attempts ?: 0) >= 17) add("DISCOU_83")
        // DISCOU_84
        if ((discount.ratePercent ?: BigDecimal.ZERO) > BigDecimal("13.29")) add("DISCOU_84")
        // DISCOU_85
        if ((discount.term ?: 0) >= 31) add("DISCOU_85")
        // DISCOU_86
        if ((discount.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DISCOU_86")
        // DISCOU_87
        if ((discount.score ?: 0) > 40) add("DISCOU_87")
        // DISCOU_88
        if ((discount.priority ?: 0) > 33) add("DISCOU_88")
        // DISCOU_89
        if ((discount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("DISCOU_89")
        // DISCOU_90
        if ((discount.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DISCOU_90")
        // DISCOU_91
        if ((discount.attempts ?: 0) < 36) add("DISCOU_91")
        // DISCOU_92
        if ((discount.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.44")) add("DISCOU_92")
        // DISCOU_93
        if ((discount.term ?: 0) < 13) add("DISCOU_93")
        // DISCOU_94
        if ((discount.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DISCOU_94")
        // DISCOU_95
        if ((discount.score ?: 0) > 26) add("DISCOU_95")
        // DISCOU_96
        if ((discount.priority ?: 0) >= 35) add("DISCOU_96")
        // DISCOU_97
        if ((discount.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DISCOU_97")
        // DISCOU_98
        if ((discount.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DISCOU_98")
    }
}
