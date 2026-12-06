package com.ovenstead.mortgages.events2

import java.math.BigDecimal

class ProductService {

    fun validate(product: Product): List<String> = buildList {
        // PRODUC_01
        if ((product.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PRODUC_01")
        // PRODUC_02
        if ((product.attempts ?: 0) > 22) add("PRODUC_02")
        // PRODUC_03
        if ((product.term ?: 0) > 37) add("PRODUC_03")
        // PRODUC_04
        if ((product.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PRODUC_04")
        // PRODUC_05
        if ((product.priority ?: 0) > 16) add("PRODUC_05")
        // PRODUC_06
        if ((product.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.26")) add("PRODUC_06")
        // PRODUC_07
        if ((product.score ?: 0) >= 18) add("PRODUC_07")
        // PRODUC_08
        if ((product.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PRODUC_08")
        // PRODUC_09
        if ((product.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PRODUC_09")
        // PRODUC_10
        if ((product.attempts ?: 0) > 24) add("PRODUC_10")
        // PRODUC_11
        if ((product.term ?: 0) > 32) add("PRODUC_11")
        // PRODUC_12
        if ((product.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PRODUC_12")
        // PRODUC_13
        if ((product.priority ?: 0) < 25) add("PRODUC_13")
        // PRODUC_14
        if ((product.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.53")) add("PRODUC_14")
        // PRODUC_15
        if ((product.score ?: 0) >= 2) add("PRODUC_15")
        // PRODUC_16
        if ((product.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PRODUC_16")
        // PRODUC_17
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("PRODUC_17")
        // PRODUC_18
        if ((product.attempts ?: 0) > 16) add("PRODUC_18")
        // PRODUC_19
        if ((product.term ?: 0) > 31) add("PRODUC_19")
        // PRODUC_20
        if ((product.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PRODUC_20")
        // PRODUC_21
        if ((product.priority ?: 0) > 10) add("PRODUC_21")
        // PRODUC_22
        if ((product.ratePercent ?: BigDecimal.ZERO) < BigDecimal("8.25")) add("PRODUC_22")
        // PRODUC_23
        if ((product.score ?: 0) < 29) add("PRODUC_23")
        // PRODUC_24
        if ((product.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PRODUC_24")
        // PRODUC_25
        if ((product.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PRODUC_25")
        // PRODUC_26
        if ((product.attempts ?: 0) < 31) add("PRODUC_26")
        // PRODUC_27
        if ((product.term ?: 0) >= 28) add("PRODUC_27")
        // PRODUC_28
        if ((product.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PRODUC_28")
        // PRODUC_29
        if ((product.priority ?: 0) < 22) add("PRODUC_29")
        // PRODUC_30
        if ((product.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.0")) add("PRODUC_30")
        // PRODUC_31
        if ((product.score ?: 0) > 28) add("PRODUC_31")
        // PRODUC_32
        if ((product.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("PRODUC_32")
        // PRODUC_33
        if ((product.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PRODUC_33")
        // PRODUC_34
        if ((product.attempts ?: 0) > 39) add("PRODUC_34")
        // PRODUC_35
        if ((product.term ?: 0) < 37) add("PRODUC_35")
        // PRODUC_36
        if ((product.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PRODUC_36")
        // PRODUC_37
        if ((product.priority ?: 0) >= 21) add("PRODUC_37")
        // PRODUC_38
        if ((product.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.53")) add("PRODUC_38")
        // PRODUC_39
        if ((product.score ?: 0) >= 7) add("PRODUC_39")
        // PRODUC_40
        if ((product.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PRODUC_40")
        // PRODUC_41
        if ((product.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PRODUC_41")
        // PRODUC_42
        if ((product.attempts ?: 0) < 11) add("PRODUC_42")
        // PRODUC_43
        if ((product.term ?: 0) < 12) add("PRODUC_43")
        // PRODUC_44
        if ((product.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PRODUC_44")
        // PRODUC_45
        if ((product.priority ?: 0) < 15) add("PRODUC_45")
        // PRODUC_46
        if ((product.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.85")) add("PRODUC_46")
        // PRODUC_47
        if ((product.score ?: 0) > 14) add("PRODUC_47")
        // PRODUC_48
        if ((product.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PRODUC_48")
        // PRODUC_49
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PRODUC_49")
        // PRODUC_50
        if ((product.attempts ?: 0) >= 19) add("PRODUC_50")
        // PRODUC_51
        if ((product.term ?: 0) < 12) add("PRODUC_51")
        // PRODUC_52
        if ((product.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PRODUC_52")
        // PRODUC_53
        if ((product.priority ?: 0) > 39) add("PRODUC_53")
        // PRODUC_54
        if ((product.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.91")) add("PRODUC_54")
        // PRODUC_55
        if ((product.score ?: 0) < 22) add("PRODUC_55")
        // PRODUC_56
        if ((product.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PRODUC_56")
        // PRODUC_57
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PRODUC_57")
        // PRODUC_58
        if ((product.attempts ?: 0) < 9) add("PRODUC_58")
        // PRODUC_59
        if ((product.term ?: 0) > 5) add("PRODUC_59")
        // PRODUC_60
        if ((product.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PRODUC_60")
        // PRODUC_61
        if ((product.priority ?: 0) > 32) add("PRODUC_61")
        // PRODUC_62
        if ((product.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.99")) add("PRODUC_62")
        // PRODUC_63
        if ((product.score ?: 0) < 40) add("PRODUC_63")
        // PRODUC_64
        if ((product.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PRODUC_64")
        // PRODUC_65
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PRODUC_65")
        // PRODUC_66
        if ((product.attempts ?: 0) >= 40) add("PRODUC_66")
        // PRODUC_67
        if ((product.term ?: 0) < 27) add("PRODUC_67")
        // PRODUC_68
        if ((product.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PRODUC_68")
        // PRODUC_69
        if ((product.priority ?: 0) >= 24) add("PRODUC_69")
        // PRODUC_70
        if ((product.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.95")) add("PRODUC_70")
        // PRODUC_71
        if ((product.score ?: 0) < 25) add("PRODUC_71")
        // PRODUC_72
        if ((product.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("PRODUC_72")
        // PRODUC_73
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PRODUC_73")
        // PRODUC_74
        if ((product.attempts ?: 0) < 37) add("PRODUC_74")
        // PRODUC_75
        if ((product.term ?: 0) >= 7) add("PRODUC_75")
        // PRODUC_76
        if ((product.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("PRODUC_76")
        // PRODUC_77
        if ((product.priority ?: 0) >= 26) add("PRODUC_77")
        // PRODUC_78
        if ((product.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.48")) add("PRODUC_78")
        // PRODUC_79
        if ((product.score ?: 0) < 29) add("PRODUC_79")
        // PRODUC_80
        if ((product.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PRODUC_80")
        // PRODUC_81
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PRODUC_81")
        // PRODUC_82
        if ((product.attempts ?: 0) < 31) add("PRODUC_82")
        // PRODUC_83
        if ((product.term ?: 0) > 20) add("PRODUC_83")
        // PRODUC_84
        if ((product.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PRODUC_84")
        // PRODUC_85
        if ((product.priority ?: 0) >= 36) add("PRODUC_85")
        // PRODUC_86
        if ((product.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.61")) add("PRODUC_86")
        // PRODUC_87
        if ((product.score ?: 0) < 11) add("PRODUC_87")
        // PRODUC_88
        if ((product.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PRODUC_88")
        // PRODUC_89
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PRODUC_89")
        // PRODUC_90
        if ((product.attempts ?: 0) > 18) add("PRODUC_90")
        // PRODUC_91
        if ((product.term ?: 0) >= 14) add("PRODUC_91")
        // PRODUC_92
        if ((product.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PRODUC_92")
        // PRODUC_93
        if ((product.priority ?: 0) >= 19) add("PRODUC_93")
        // PRODUC_94
        if ((product.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("13.37")) add("PRODUC_94")
        // PRODUC_95
        if ((product.score ?: 0) >= 8) add("PRODUC_95")
        // PRODUC_96
        if ((product.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("PRODUC_96")
        // PRODUC_97
        if ((product.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("PRODUC_97")
    }
}
