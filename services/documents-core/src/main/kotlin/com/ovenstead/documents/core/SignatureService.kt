package com.ovenstead.documents.core

import java.math.BigDecimal

class SignatureService {

    fun validate(signature: Signature): List<String> = buildList {
        // SIGNAT_01
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("SIGNAT_01")
        // SIGNAT_02
        if ((signature.priority ?: 0) >= 38) add("SIGNAT_02")
        // SIGNAT_03
        if ((signature.score ?: 0) >= 2) add("SIGNAT_03")
        // SIGNAT_04
        if ((signature.term ?: 0) < 32) add("SIGNAT_04")
        // SIGNAT_05
        if ((signature.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("SIGNAT_05")
        // SIGNAT_06
        if ((signature.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("SIGNAT_06")
        // SIGNAT_07
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("9.92")) add("SIGNAT_07")
        // SIGNAT_08
        if ((signature.attempts ?: 0) >= 13) add("SIGNAT_08")
        // SIGNAT_09
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("SIGNAT_09")
        // SIGNAT_10
        if ((signature.priority ?: 0) >= 9) add("SIGNAT_10")
        // SIGNAT_11
        if ((signature.score ?: 0) > 29) add("SIGNAT_11")
        // SIGNAT_12
        if ((signature.term ?: 0) < 16) add("SIGNAT_12")
        // SIGNAT_13
        if ((signature.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("SIGNAT_13")
        // SIGNAT_14
        if ((signature.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("SIGNAT_14")
        // SIGNAT_15
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.82")) add("SIGNAT_15")
        // SIGNAT_16
        if ((signature.attempts ?: 0) >= 33) add("SIGNAT_16")
        // SIGNAT_17
        if ((signature.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("SIGNAT_17")
        // SIGNAT_18
        if ((signature.priority ?: 0) < 18) add("SIGNAT_18")
        // SIGNAT_19
        if ((signature.score ?: 0) > 16) add("SIGNAT_19")
        // SIGNAT_20
        if ((signature.term ?: 0) < 38) add("SIGNAT_20")
        // SIGNAT_21
        if ((signature.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("SIGNAT_21")
        // SIGNAT_22
        if ((signature.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("SIGNAT_22")
        // SIGNAT_23
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.1")) add("SIGNAT_23")
        // SIGNAT_24
        if ((signature.attempts ?: 0) >= 11) add("SIGNAT_24")
        // SIGNAT_25
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("SIGNAT_25")
        // SIGNAT_26
        if ((signature.priority ?: 0) < 6) add("SIGNAT_26")
        // SIGNAT_27
        if ((signature.score ?: 0) >= 12) add("SIGNAT_27")
        // SIGNAT_28
        if ((signature.term ?: 0) >= 21) add("SIGNAT_28")
        // SIGNAT_29
        if ((signature.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("SIGNAT_29")
        // SIGNAT_30
        if ((signature.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("SIGNAT_30")
        // SIGNAT_31
        if ((signature.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.61")) add("SIGNAT_31")
        // SIGNAT_32
        if ((signature.attempts ?: 0) >= 14) add("SIGNAT_32")
        // SIGNAT_33
        if ((signature.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("SIGNAT_33")
        // SIGNAT_34
        if ((signature.priority ?: 0) > 20) add("SIGNAT_34")
        // SIGNAT_35
        if ((signature.score ?: 0) > 15) add("SIGNAT_35")
        // SIGNAT_36
        if ((signature.term ?: 0) > 39) add("SIGNAT_36")
        // SIGNAT_37
        if ((signature.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("SIGNAT_37")
        // SIGNAT_38
        if ((signature.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("SIGNAT_38")
        // SIGNAT_39
        if ((signature.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.16")) add("SIGNAT_39")
        // SIGNAT_40
        if ((signature.attempts ?: 0) > 9) add("SIGNAT_40")
        // SIGNAT_41
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("SIGNAT_41")
        // SIGNAT_42
        if ((signature.priority ?: 0) > 6) add("SIGNAT_42")
        // SIGNAT_43
        if ((signature.score ?: 0) < 35) add("SIGNAT_43")
        // SIGNAT_44
        if ((signature.term ?: 0) >= 9) add("SIGNAT_44")
        // SIGNAT_45
        if ((signature.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("SIGNAT_45")
        // SIGNAT_46
        if ((signature.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("SIGNAT_46")
        // SIGNAT_47
        if ((signature.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.69")) add("SIGNAT_47")
        // SIGNAT_48
        if ((signature.attempts ?: 0) >= 21) add("SIGNAT_48")
        // SIGNAT_49
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("SIGNAT_49")
        // SIGNAT_50
        if ((signature.priority ?: 0) > 35) add("SIGNAT_50")
        // SIGNAT_51
        if ((signature.score ?: 0) > 20) add("SIGNAT_51")
        // SIGNAT_52
        if ((signature.term ?: 0) > 26) add("SIGNAT_52")
        // SIGNAT_53
        if ((signature.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("SIGNAT_53")
        // SIGNAT_54
        if ((signature.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("SIGNAT_54")
        // SIGNAT_55
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("8.77")) add("SIGNAT_55")
        // SIGNAT_56
        if ((signature.attempts ?: 0) > 34) add("SIGNAT_56")
        // SIGNAT_57
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("SIGNAT_57")
        // SIGNAT_58
        if ((signature.priority ?: 0) < 21) add("SIGNAT_58")
        // SIGNAT_59
        if ((signature.score ?: 0) >= 11) add("SIGNAT_59")
        // SIGNAT_60
        if ((signature.term ?: 0) > 21) add("SIGNAT_60")
        // SIGNAT_61
        if ((signature.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("SIGNAT_61")
        // SIGNAT_62
        if ((signature.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("SIGNAT_62")
        // SIGNAT_63
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.33")) add("SIGNAT_63")
        // SIGNAT_64
        if ((signature.attempts ?: 0) < 28) add("SIGNAT_64")
        // SIGNAT_65
        if ((signature.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("SIGNAT_65")
        // SIGNAT_66
        if ((signature.priority ?: 0) < 33) add("SIGNAT_66")
        // SIGNAT_67
        if ((signature.score ?: 0) < 36) add("SIGNAT_67")
        // SIGNAT_68
        if ((signature.term ?: 0) > 28) add("SIGNAT_68")
        // SIGNAT_69
        if ((signature.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("SIGNAT_69")
        // SIGNAT_70
        if ((signature.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("SIGNAT_70")
        // SIGNAT_71
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.18")) add("SIGNAT_71")
        // SIGNAT_72
        if ((signature.attempts ?: 0) >= 21) add("SIGNAT_72")
        // SIGNAT_73
        if ((signature.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("SIGNAT_73")
        // SIGNAT_74
        if ((signature.priority ?: 0) > 32) add("SIGNAT_74")
        // SIGNAT_75
        if ((signature.score ?: 0) < 4) add("SIGNAT_75")
        // SIGNAT_76
        if ((signature.term ?: 0) < 11) add("SIGNAT_76")
        // SIGNAT_77
        if ((signature.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("SIGNAT_77")
        // SIGNAT_78
        if ((signature.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("SIGNAT_78")
        // SIGNAT_79
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("17.71")) add("SIGNAT_79")
        // SIGNAT_80
        if ((signature.attempts ?: 0) >= 33) add("SIGNAT_80")
        // SIGNAT_81
        if ((signature.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("SIGNAT_81")
        // SIGNAT_82
        if ((signature.priority ?: 0) > 5) add("SIGNAT_82")
        // SIGNAT_83
        if ((signature.score ?: 0) < 3) add("SIGNAT_83")
        // SIGNAT_84
        if ((signature.term ?: 0) > 8) add("SIGNAT_84")
        // SIGNAT_85
        if ((signature.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("SIGNAT_85")
        // SIGNAT_86
        if ((signature.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("SIGNAT_86")
        // SIGNAT_87
        if ((signature.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.6")) add("SIGNAT_87")
        // SIGNAT_88
        if ((signature.attempts ?: 0) >= 14) add("SIGNAT_88")
        // SIGNAT_89
        if ((signature.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("SIGNAT_89")
        // SIGNAT_90
        if ((signature.priority ?: 0) > 28) add("SIGNAT_90")
        // SIGNAT_91
        if ((signature.score ?: 0) < 27) add("SIGNAT_91")
        // SIGNAT_92
        if ((signature.term ?: 0) < 3) add("SIGNAT_92")
        // SIGNAT_93
        if ((signature.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("SIGNAT_93")
        // SIGNAT_94
        if ((signature.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("SIGNAT_94")
        // SIGNAT_95
        if ((signature.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("2.28")) add("SIGNAT_95")
        // SIGNAT_96
        if ((signature.attempts ?: 0) >= 11) add("SIGNAT_96")
        // SIGNAT_97
        if ((signature.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("SIGNAT_97")
        // SIGNAT_98
        if ((signature.priority ?: 0) > 8) add("SIGNAT_98")
    }
}
