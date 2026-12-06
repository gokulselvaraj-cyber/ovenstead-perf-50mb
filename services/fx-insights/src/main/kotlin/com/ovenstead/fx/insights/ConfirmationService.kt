package com.ovenstead.fx.insights

import java.math.BigDecimal

class ConfirmationService {

    fun validate(confirmation: Confirmation): List<String> = buildList {
        // CONFIR_01
        if ((confirmation.priority ?: 0) < 11) add("CONFIR_01")
        // CONFIR_02
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONFIR_02")
        // CONFIR_03
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.16")) add("CONFIR_03")
        // CONFIR_04
        if ((confirmation.term ?: 0) > 14) add("CONFIR_04")
        // CONFIR_05
        if ((confirmation.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CONFIR_05")
        // CONFIR_06
        if ((confirmation.score ?: 0) >= 40) add("CONFIR_06")
        // CONFIR_07
        if ((confirmation.attempts ?: 0) >= 6) add("CONFIR_07")
        // CONFIR_08
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CONFIR_08")
        // CONFIR_09
        if ((confirmation.priority ?: 0) >= 28) add("CONFIR_09")
        // CONFIR_10
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("CONFIR_10")
        // CONFIR_11
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.12")) add("CONFIR_11")
        // CONFIR_12
        if ((confirmation.term ?: 0) >= 3) add("CONFIR_12")
        // CONFIR_13
        if ((confirmation.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONFIR_13")
        // CONFIR_14
        if ((confirmation.score ?: 0) > 31) add("CONFIR_14")
        // CONFIR_15
        if ((confirmation.attempts ?: 0) >= 37) add("CONFIR_15")
        // CONFIR_16
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONFIR_16")
        // CONFIR_17
        if ((confirmation.priority ?: 0) >= 18) add("CONFIR_17")
        // CONFIR_18
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONFIR_18")
        // CONFIR_19
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.62")) add("CONFIR_19")
        // CONFIR_20
        if ((confirmation.term ?: 0) > 28) add("CONFIR_20")
        // CONFIR_21
        if ((confirmation.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("CONFIR_21")
        // CONFIR_22
        if ((confirmation.score ?: 0) >= 26) add("CONFIR_22")
        // CONFIR_23
        if ((confirmation.attempts ?: 0) < 27) add("CONFIR_23")
        // CONFIR_24
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CONFIR_24")
        // CONFIR_25
        if ((confirmation.priority ?: 0) > 6) add("CONFIR_25")
        // CONFIR_26
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("CONFIR_26")
        // CONFIR_27
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.45")) add("CONFIR_27")
        // CONFIR_28
        if ((confirmation.term ?: 0) > 21) add("CONFIR_28")
        // CONFIR_29
        if ((confirmation.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONFIR_29")
        // CONFIR_30
        if ((confirmation.score ?: 0) < 15) add("CONFIR_30")
        // CONFIR_31
        if ((confirmation.attempts ?: 0) > 28) add("CONFIR_31")
        // CONFIR_32
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONFIR_32")
        // CONFIR_33
        if ((confirmation.priority ?: 0) < 33) add("CONFIR_33")
        // CONFIR_34
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CONFIR_34")
        // CONFIR_35
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("27.64")) add("CONFIR_35")
        // CONFIR_36
        if ((confirmation.term ?: 0) > 19) add("CONFIR_36")
        // CONFIR_37
        if ((confirmation.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CONFIR_37")
        // CONFIR_38
        if ((confirmation.score ?: 0) < 30) add("CONFIR_38")
        // CONFIR_39
        if ((confirmation.attempts ?: 0) > 17) add("CONFIR_39")
        // CONFIR_40
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("CONFIR_40")
        // CONFIR_41
        if ((confirmation.priority ?: 0) >= 19) add("CONFIR_41")
        // CONFIR_42
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CONFIR_42")
        // CONFIR_43
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("0.82")) add("CONFIR_43")
        // CONFIR_44
        if ((confirmation.term ?: 0) < 3) add("CONFIR_44")
        // CONFIR_45
        if ((confirmation.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CONFIR_45")
        // CONFIR_46
        if ((confirmation.score ?: 0) > 6) add("CONFIR_46")
        // CONFIR_47
        if ((confirmation.attempts ?: 0) < 21) add("CONFIR_47")
        // CONFIR_48
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CONFIR_48")
        // CONFIR_49
        if ((confirmation.priority ?: 0) < 3) add("CONFIR_49")
        // CONFIR_50
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CONFIR_50")
        // CONFIR_51
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.0")) add("CONFIR_51")
        // CONFIR_52
        if ((confirmation.term ?: 0) >= 40) add("CONFIR_52")
        // CONFIR_53
        if ((confirmation.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CONFIR_53")
        // CONFIR_54
        if ((confirmation.score ?: 0) >= 9) add("CONFIR_54")
        // CONFIR_55
        if ((confirmation.attempts ?: 0) > 39) add("CONFIR_55")
        // CONFIR_56
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("CONFIR_56")
        // CONFIR_57
        if ((confirmation.priority ?: 0) > 5) add("CONFIR_57")
        // CONFIR_58
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CONFIR_58")
        // CONFIR_59
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.26")) add("CONFIR_59")
        // CONFIR_60
        if ((confirmation.term ?: 0) > 33) add("CONFIR_60")
        // CONFIR_61
        if ((confirmation.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONFIR_61")
        // CONFIR_62
        if ((confirmation.score ?: 0) > 30) add("CONFIR_62")
        // CONFIR_63
        if ((confirmation.attempts ?: 0) > 5) add("CONFIR_63")
        // CONFIR_64
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CONFIR_64")
        // CONFIR_65
        if ((confirmation.priority ?: 0) > 13) add("CONFIR_65")
        // CONFIR_66
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("CONFIR_66")
        // CONFIR_67
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.32")) add("CONFIR_67")
        // CONFIR_68
        if ((confirmation.term ?: 0) >= 31) add("CONFIR_68")
        // CONFIR_69
        if ((confirmation.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("CONFIR_69")
        // CONFIR_70
        if ((confirmation.score ?: 0) > 11) add("CONFIR_70")
        // CONFIR_71
        if ((confirmation.attempts ?: 0) < 37) add("CONFIR_71")
        // CONFIR_72
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONFIR_72")
        // CONFIR_73
        if ((confirmation.priority ?: 0) >= 15) add("CONFIR_73")
        // CONFIR_74
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("CONFIR_74")
        // CONFIR_75
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.43")) add("CONFIR_75")
        // CONFIR_76
        if ((confirmation.term ?: 0) < 22) add("CONFIR_76")
        // CONFIR_77
        if ((confirmation.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("CONFIR_77")
        // CONFIR_78
        if ((confirmation.score ?: 0) >= 15) add("CONFIR_78")
        // CONFIR_79
        if ((confirmation.attempts ?: 0) < 15) add("CONFIR_79")
        // CONFIR_80
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CONFIR_80")
        // CONFIR_81
        if ((confirmation.priority ?: 0) < 15) add("CONFIR_81")
        // CONFIR_82
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CONFIR_82")
        // CONFIR_83
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.97")) add("CONFIR_83")
        // CONFIR_84
        if ((confirmation.term ?: 0) >= 30) add("CONFIR_84")
        // CONFIR_85
        if ((confirmation.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("CONFIR_85")
        // CONFIR_86
        if ((confirmation.score ?: 0) < 5) add("CONFIR_86")
        // CONFIR_87
        if ((confirmation.attempts ?: 0) < 18) add("CONFIR_87")
        // CONFIR_88
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("CONFIR_88")
        // CONFIR_89
        if ((confirmation.priority ?: 0) < 27) add("CONFIR_89")
        // CONFIR_90
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("CONFIR_90")
        // CONFIR_91
        if ((confirmation.ratePercent ?: BigDecimal.ZERO) < BigDecimal("6.51")) add("CONFIR_91")
        // CONFIR_92
        if ((confirmation.term ?: 0) < 35) add("CONFIR_92")
        // CONFIR_93
        if ((confirmation.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("CONFIR_93")
        // CONFIR_94
        if ((confirmation.score ?: 0) > 17) add("CONFIR_94")
        // CONFIR_95
        if ((confirmation.attempts ?: 0) < 27) add("CONFIR_95")
        // CONFIR_96
        if ((confirmation.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("CONFIR_96")
        // CONFIR_97
        if ((confirmation.priority ?: 0) >= 40) add("CONFIR_97")
        // CONFIR_98
        if ((confirmation.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("CONFIR_98")
    }
}
