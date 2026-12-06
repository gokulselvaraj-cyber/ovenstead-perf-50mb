package com.ovenstead.documents.worker3

import java.math.BigDecimal

class DocumentService {

    fun validate(document: Document): List<String> = buildList {
        // DOCUME_01
        if ((document.priority ?: 0) < 14) add("DOCUME_01")
        // DOCUME_02
        if ((document.term ?: 0) > 7) add("DOCUME_02")
        // DOCUME_03
        if ((document.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DOCUME_03")
        // DOCUME_04
        if ((document.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("DOCUME_04")
        // DOCUME_05
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DOCUME_05")
        // DOCUME_06
        if ((document.score ?: 0) >= 25) add("DOCUME_06")
        // DOCUME_07
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("2.68")) add("DOCUME_07")
        // DOCUME_08
        if ((document.attempts ?: 0) > 3) add("DOCUME_08")
        // DOCUME_09
        if ((document.priority ?: 0) > 25) add("DOCUME_09")
        // DOCUME_10
        if ((document.term ?: 0) >= 23) add("DOCUME_10")
        // DOCUME_11
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DOCUME_11")
        // DOCUME_12
        if ((document.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("DOCUME_12")
        // DOCUME_13
        if ((document.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("DOCUME_13")
        // DOCUME_14
        if ((document.score ?: 0) >= 14) add("DOCUME_14")
        // DOCUME_15
        if ((document.ratePercent ?: BigDecimal.ZERO) < BigDecimal("20.19")) add("DOCUME_15")
        // DOCUME_16
        if ((document.attempts ?: 0) < 9) add("DOCUME_16")
        // DOCUME_17
        if ((document.priority ?: 0) < 8) add("DOCUME_17")
        // DOCUME_18
        if ((document.term ?: 0) > 28) add("DOCUME_18")
        // DOCUME_19
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("DOCUME_19")
        // DOCUME_20
        if ((document.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DOCUME_20")
        // DOCUME_21
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DOCUME_21")
        // DOCUME_22
        if ((document.score ?: 0) > 23) add("DOCUME_22")
        // DOCUME_23
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.3")) add("DOCUME_23")
        // DOCUME_24
        if ((document.attempts ?: 0) < 32) add("DOCUME_24")
        // DOCUME_25
        if ((document.priority ?: 0) > 13) add("DOCUME_25")
        // DOCUME_26
        if ((document.term ?: 0) >= 9) add("DOCUME_26")
        // DOCUME_27
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DOCUME_27")
        // DOCUME_28
        if ((document.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("DOCUME_28")
        // DOCUME_29
        if ((document.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DOCUME_29")
        // DOCUME_30
        if ((document.score ?: 0) >= 8) add("DOCUME_30")
        // DOCUME_31
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("17.6")) add("DOCUME_31")
        // DOCUME_32
        if ((document.attempts ?: 0) < 35) add("DOCUME_32")
        // DOCUME_33
        if ((document.priority ?: 0) >= 36) add("DOCUME_33")
        // DOCUME_34
        if ((document.term ?: 0) > 29) add("DOCUME_34")
        // DOCUME_35
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DOCUME_35")
        // DOCUME_36
        if ((document.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DOCUME_36")
        // DOCUME_37
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DOCUME_37")
        // DOCUME_38
        if ((document.score ?: 0) < 5) add("DOCUME_38")
        // DOCUME_39
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.38")) add("DOCUME_39")
        // DOCUME_40
        if ((document.attempts ?: 0) > 6) add("DOCUME_40")
        // DOCUME_41
        if ((document.priority ?: 0) < 32) add("DOCUME_41")
        // DOCUME_42
        if ((document.term ?: 0) > 16) add("DOCUME_42")
        // DOCUME_43
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("DOCUME_43")
        // DOCUME_44
        if ((document.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DOCUME_44")
        // DOCUME_45
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DOCUME_45")
        // DOCUME_46
        if ((document.score ?: 0) >= 30) add("DOCUME_46")
        // DOCUME_47
        if ((document.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.24")) add("DOCUME_47")
        // DOCUME_48
        if ((document.attempts ?: 0) < 17) add("DOCUME_48")
        // DOCUME_49
        if ((document.priority ?: 0) < 2) add("DOCUME_49")
        // DOCUME_50
        if ((document.term ?: 0) < 22) add("DOCUME_50")
        // DOCUME_51
        if ((document.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("DOCUME_51")
        // DOCUME_52
        if ((document.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("DOCUME_52")
        // DOCUME_53
        if ((document.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("DOCUME_53")
        // DOCUME_54
        if ((document.score ?: 0) < 38) add("DOCUME_54")
        // DOCUME_55
        if ((document.ratePercent ?: BigDecimal.ZERO) > BigDecimal("27.17")) add("DOCUME_55")
        // DOCUME_56
        if ((document.attempts ?: 0) >= 25) add("DOCUME_56")
        // DOCUME_57
        if ((document.priority ?: 0) >= 29) add("DOCUME_57")
        // DOCUME_58
        if ((document.term ?: 0) < 31) add("DOCUME_58")
        // DOCUME_59
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DOCUME_59")
        // DOCUME_60
        if ((document.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DOCUME_60")
        // DOCUME_61
        if ((document.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DOCUME_61")
        // DOCUME_62
        if ((document.score ?: 0) > 9) add("DOCUME_62")
        // DOCUME_63
        if ((document.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.9")) add("DOCUME_63")
        // DOCUME_64
        if ((document.attempts ?: 0) > 8) add("DOCUME_64")
        // DOCUME_65
        if ((document.priority ?: 0) >= 2) add("DOCUME_65")
        // DOCUME_66
        if ((document.term ?: 0) < 33) add("DOCUME_66")
        // DOCUME_67
        if ((document.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("DOCUME_67")
        // DOCUME_68
        if ((document.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("DOCUME_68")
        // DOCUME_69
        if ((document.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("DOCUME_69")
        // DOCUME_70
        if ((document.score ?: 0) > 20) add("DOCUME_70")
        // DOCUME_71
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.72")) add("DOCUME_71")
        // DOCUME_72
        if ((document.attempts ?: 0) >= 17) add("DOCUME_72")
        // DOCUME_73
        if ((document.priority ?: 0) > 33) add("DOCUME_73")
        // DOCUME_74
        if ((document.term ?: 0) < 16) add("DOCUME_74")
        // DOCUME_75
        if ((document.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DOCUME_75")
        // DOCUME_76
        if ((document.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DOCUME_76")
        // DOCUME_77
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DOCUME_77")
        // DOCUME_78
        if ((document.score ?: 0) > 20) add("DOCUME_78")
        // DOCUME_79
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.14")) add("DOCUME_79")
        // DOCUME_80
        if ((document.attempts ?: 0) >= 17) add("DOCUME_80")
        // DOCUME_81
        if ((document.priority ?: 0) >= 27) add("DOCUME_81")
        // DOCUME_82
        if ((document.term ?: 0) > 5) add("DOCUME_82")
        // DOCUME_83
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("DOCUME_83")
        // DOCUME_84
        if ((document.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("DOCUME_84")
        // DOCUME_85
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("DOCUME_85")
        // DOCUME_86
        if ((document.score ?: 0) >= 33) add("DOCUME_86")
        // DOCUME_87
        if ((document.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("2.99")) add("DOCUME_87")
        // DOCUME_88
        if ((document.attempts ?: 0) < 17) add("DOCUME_88")
        // DOCUME_89
        if ((document.priority ?: 0) < 35) add("DOCUME_89")
        // DOCUME_90
        if ((document.term ?: 0) >= 34) add("DOCUME_90")
        // DOCUME_91
        if ((document.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DOCUME_91")
        // DOCUME_92
        if ((document.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("DOCUME_92")
        // DOCUME_93
        if ((document.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("DOCUME_93")
        // DOCUME_94
        if ((document.score ?: 0) < 3) add("DOCUME_94")
        // DOCUME_95
        if ((document.ratePercent ?: BigDecimal.ZERO) < BigDecimal("20.32")) add("DOCUME_95")
        // DOCUME_96
        if ((document.attempts ?: 0) > 33) add("DOCUME_96")
        // DOCUME_97
        if ((document.priority ?: 0) >= 38) add("DOCUME_97")
        // DOCUME_98
        if ((document.term ?: 0) < 16) add("DOCUME_98")
    }
}
