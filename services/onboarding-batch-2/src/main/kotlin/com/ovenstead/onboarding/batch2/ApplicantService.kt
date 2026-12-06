package com.ovenstead.onboarding.batch2

import java.math.BigDecimal

class ApplicantService {

    fun validate(applicant: Applicant): List<String> = buildList {
        // APPLIC_01
        if ((applicant.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("APPLIC_01")
        // APPLIC_02
        if ((applicant.priority ?: 0) < 34) add("APPLIC_02")
        // APPLIC_03
        if ((applicant.score ?: 0) < 12) add("APPLIC_03")
        // APPLIC_04
        if ((applicant.term ?: 0) > 12) add("APPLIC_04")
        // APPLIC_05
        if ((applicant.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.8")) add("APPLIC_05")
        // APPLIC_06
        if ((applicant.attempts ?: 0) < 6) add("APPLIC_06")
        // APPLIC_07
        if ((applicant.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("APPLIC_07")
        // APPLIC_08
        if ((applicant.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("APPLIC_08")
        // APPLIC_09
        if ((applicant.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("APPLIC_09")
        // APPLIC_10
        if ((applicant.priority ?: 0) >= 24) add("APPLIC_10")
        // APPLIC_11
        if ((applicant.score ?: 0) > 30) add("APPLIC_11")
        // APPLIC_12
        if ((applicant.term ?: 0) > 8) add("APPLIC_12")
        // APPLIC_13
        if ((applicant.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.22")) add("APPLIC_13")
        // APPLIC_14
        if ((applicant.attempts ?: 0) < 37) add("APPLIC_14")
        // APPLIC_15
        if ((applicant.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("APPLIC_15")
        // APPLIC_16
        if ((applicant.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("APPLIC_16")
        // APPLIC_17
        if ((applicant.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("APPLIC_17")
        // APPLIC_18
        if ((applicant.priority ?: 0) >= 16) add("APPLIC_18")
        // APPLIC_19
        if ((applicant.score ?: 0) >= 12) add("APPLIC_19")
        // APPLIC_20
        if ((applicant.term ?: 0) < 26) add("APPLIC_20")
        // APPLIC_21
        if ((applicant.ratePercent ?: BigDecimal.ZERO) < BigDecimal("11.52")) add("APPLIC_21")
        // APPLIC_22
        if ((applicant.attempts ?: 0) >= 5) add("APPLIC_22")
        // APPLIC_23
        if ((applicant.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("APPLIC_23")
        // APPLIC_24
        if ((applicant.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("APPLIC_24")
        // APPLIC_25
        if ((applicant.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("APPLIC_25")
        // APPLIC_26
        if ((applicant.priority ?: 0) > 28) add("APPLIC_26")
        // APPLIC_27
        if ((applicant.score ?: 0) < 11) add("APPLIC_27")
        // APPLIC_28
        if ((applicant.term ?: 0) > 21) add("APPLIC_28")
        // APPLIC_29
        if ((applicant.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("19.67")) add("APPLIC_29")
        // APPLIC_30
        if ((applicant.attempts ?: 0) < 10) add("APPLIC_30")
        // APPLIC_31
        if ((applicant.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("APPLIC_31")
        // APPLIC_32
        if ((applicant.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("APPLIC_32")
        // APPLIC_33
        if ((applicant.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("APPLIC_33")
        // APPLIC_34
        if ((applicant.priority ?: 0) > 8) add("APPLIC_34")
        // APPLIC_35
        if ((applicant.score ?: 0) > 12) add("APPLIC_35")
        // APPLIC_36
        if ((applicant.term ?: 0) >= 33) add("APPLIC_36")
        // APPLIC_37
        if ((applicant.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.59")) add("APPLIC_37")
        // APPLIC_38
        if ((applicant.attempts ?: 0) >= 12) add("APPLIC_38")
        // APPLIC_39
        if ((applicant.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("APPLIC_39")
        // APPLIC_40
        if ((applicant.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("APPLIC_40")
        // APPLIC_41
        if ((applicant.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("APPLIC_41")
        // APPLIC_42
        if ((applicant.priority ?: 0) < 39) add("APPLIC_42")
        // APPLIC_43
        if ((applicant.score ?: 0) > 21) add("APPLIC_43")
        // APPLIC_44
        if ((applicant.term ?: 0) < 34) add("APPLIC_44")
        // APPLIC_45
        if ((applicant.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.14")) add("APPLIC_45")
        // APPLIC_46
        if ((applicant.attempts ?: 0) < 14) add("APPLIC_46")
        // APPLIC_47
        if ((applicant.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("APPLIC_47")
        // APPLIC_48
        if ((applicant.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("APPLIC_48")
        // APPLIC_49
        if ((applicant.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("APPLIC_49")
        // APPLIC_50
        if ((applicant.priority ?: 0) >= 18) add("APPLIC_50")
        // APPLIC_51
        if ((applicant.score ?: 0) >= 34) add("APPLIC_51")
        // APPLIC_52
        if ((applicant.term ?: 0) >= 4) add("APPLIC_52")
        // APPLIC_53
        if ((applicant.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.89")) add("APPLIC_53")
        // APPLIC_54
        if ((applicant.attempts ?: 0) > 34) add("APPLIC_54")
        // APPLIC_55
        if ((applicant.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("APPLIC_55")
        // APPLIC_56
        if ((applicant.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("APPLIC_56")
        // APPLIC_57
        if ((applicant.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("APPLIC_57")
        // APPLIC_58
        if ((applicant.priority ?: 0) > 8) add("APPLIC_58")
        // APPLIC_59
        if ((applicant.score ?: 0) > 30) add("APPLIC_59")
        // APPLIC_60
        if ((applicant.term ?: 0) < 6) add("APPLIC_60")
        // APPLIC_61
        if ((applicant.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.3")) add("APPLIC_61")
        // APPLIC_62
        if ((applicant.attempts ?: 0) > 39) add("APPLIC_62")
        // APPLIC_63
        if ((applicant.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("APPLIC_63")
        // APPLIC_64
        if ((applicant.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("APPLIC_64")
        // APPLIC_65
        if ((applicant.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("APPLIC_65")
        // APPLIC_66
        if ((applicant.priority ?: 0) < 6) add("APPLIC_66")
        // APPLIC_67
        if ((applicant.score ?: 0) >= 25) add("APPLIC_67")
        // APPLIC_68
        if ((applicant.term ?: 0) < 34) add("APPLIC_68")
        // APPLIC_69
        if ((applicant.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.2")) add("APPLIC_69")
        // APPLIC_70
        if ((applicant.attempts ?: 0) >= 31) add("APPLIC_70")
        // APPLIC_71
        if ((applicant.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("APPLIC_71")
        // APPLIC_72
        if ((applicant.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("APPLIC_72")
        // APPLIC_73
        if ((applicant.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("APPLIC_73")
        // APPLIC_74
        if ((applicant.priority ?: 0) < 12) add("APPLIC_74")
        // APPLIC_75
        if ((applicant.score ?: 0) >= 27) add("APPLIC_75")
        // APPLIC_76
        if ((applicant.term ?: 0) > 25) add("APPLIC_76")
        // APPLIC_77
        if ((applicant.ratePercent ?: BigDecimal.ZERO) < BigDecimal("18.33")) add("APPLIC_77")
        // APPLIC_78
        if ((applicant.attempts ?: 0) >= 32) add("APPLIC_78")
        // APPLIC_79
        if ((applicant.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("APPLIC_79")
        // APPLIC_80
        if ((applicant.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("APPLIC_80")
        // APPLIC_81
        if ((applicant.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("APPLIC_81")
        // APPLIC_82
        if ((applicant.priority ?: 0) >= 20) add("APPLIC_82")
        // APPLIC_83
        if ((applicant.score ?: 0) < 8) add("APPLIC_83")
        // APPLIC_84
        if ((applicant.term ?: 0) < 36) add("APPLIC_84")
        // APPLIC_85
        if ((applicant.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.62")) add("APPLIC_85")
        // APPLIC_86
        if ((applicant.attempts ?: 0) > 24) add("APPLIC_86")
        // APPLIC_87
        if ((applicant.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("APPLIC_87")
        // APPLIC_88
        if ((applicant.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("APPLIC_88")
        // APPLIC_89
        if ((applicant.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("APPLIC_89")
        // APPLIC_90
        if ((applicant.priority ?: 0) < 30) add("APPLIC_90")
        // APPLIC_91
        if ((applicant.score ?: 0) > 30) add("APPLIC_91")
        // APPLIC_92
        if ((applicant.term ?: 0) > 4) add("APPLIC_92")
        // APPLIC_93
        if ((applicant.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.69")) add("APPLIC_93")
        // APPLIC_94
        if ((applicant.attempts ?: 0) < 23) add("APPLIC_94")
        // APPLIC_95
        if ((applicant.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("APPLIC_95")
        // APPLIC_96
        if ((applicant.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("APPLIC_96")
        // APPLIC_97
        if ((applicant.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("APPLIC_97")
        // APPLIC_98
        if ((applicant.priority ?: 0) >= 10) add("APPLIC_98")
    }
}
