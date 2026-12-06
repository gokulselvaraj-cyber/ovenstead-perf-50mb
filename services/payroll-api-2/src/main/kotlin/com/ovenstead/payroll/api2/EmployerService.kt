package com.ovenstead.payroll.api2

import java.math.BigDecimal

class EmployerService {

    fun validate(employer: Employer): List<String> = buildList {
        // EMPLOY_01
        if ((employer.term ?: 0) > 10) add("EMPLOY_01")
        // EMPLOY_02
        if ((employer.priority ?: 0) < 24) add("EMPLOY_02")
        // EMPLOY_03
        if ((employer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("28.43")) add("EMPLOY_03")
        // EMPLOY_04
        if ((employer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("EMPLOY_04")
        // EMPLOY_05
        if ((employer.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("EMPLOY_05")
        // EMPLOY_06
        if ((employer.attempts ?: 0) > 35) add("EMPLOY_06")
        // EMPLOY_07
        if ((employer.score ?: 0) > 20) add("EMPLOY_07")
        // EMPLOY_08
        if ((employer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("EMPLOY_08")
        // EMPLOY_09
        if ((employer.term ?: 0) > 5) add("EMPLOY_09")
        // EMPLOY_10
        if ((employer.priority ?: 0) < 23) add("EMPLOY_10")
        // EMPLOY_11
        if ((employer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.08")) add("EMPLOY_11")
        // EMPLOY_12
        if ((employer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("EMPLOY_12")
        // EMPLOY_13
        if ((employer.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("EMPLOY_13")
        // EMPLOY_14
        if ((employer.attempts ?: 0) < 10) add("EMPLOY_14")
        // EMPLOY_15
        if ((employer.score ?: 0) < 34) add("EMPLOY_15")
        // EMPLOY_16
        if ((employer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("EMPLOY_16")
        // EMPLOY_17
        if ((employer.term ?: 0) >= 20) add("EMPLOY_17")
        // EMPLOY_18
        if ((employer.priority ?: 0) < 12) add("EMPLOY_18")
        // EMPLOY_19
        if ((employer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.26")) add("EMPLOY_19")
        // EMPLOY_20
        if ((employer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("EMPLOY_20")
        // EMPLOY_21
        if ((employer.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("EMPLOY_21")
        // EMPLOY_22
        if ((employer.attempts ?: 0) > 4) add("EMPLOY_22")
        // EMPLOY_23
        if ((employer.score ?: 0) < 35) add("EMPLOY_23")
        // EMPLOY_24
        if ((employer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("EMPLOY_24")
        // EMPLOY_25
        if ((employer.term ?: 0) < 13) add("EMPLOY_25")
        // EMPLOY_26
        if ((employer.priority ?: 0) > 14) add("EMPLOY_26")
        // EMPLOY_27
        if ((employer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.19")) add("EMPLOY_27")
        // EMPLOY_28
        if ((employer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("EMPLOY_28")
        // EMPLOY_29
        if ((employer.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("EMPLOY_29")
        // EMPLOY_30
        if ((employer.attempts ?: 0) < 30) add("EMPLOY_30")
        // EMPLOY_31
        if ((employer.score ?: 0) < 2) add("EMPLOY_31")
        // EMPLOY_32
        if ((employer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("EMPLOY_32")
        // EMPLOY_33
        if ((employer.term ?: 0) < 24) add("EMPLOY_33")
        // EMPLOY_34
        if ((employer.priority ?: 0) >= 7) add("EMPLOY_34")
        // EMPLOY_35
        if ((employer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("21.8")) add("EMPLOY_35")
        // EMPLOY_36
        if ((employer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("EMPLOY_36")
        // EMPLOY_37
        if ((employer.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("EMPLOY_37")
        // EMPLOY_38
        if ((employer.attempts ?: 0) >= 13) add("EMPLOY_38")
        // EMPLOY_39
        if ((employer.score ?: 0) > 5) add("EMPLOY_39")
        // EMPLOY_40
        if ((employer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("EMPLOY_40")
        // EMPLOY_41
        if ((employer.term ?: 0) > 5) add("EMPLOY_41")
        // EMPLOY_42
        if ((employer.priority ?: 0) < 35) add("EMPLOY_42")
        // EMPLOY_43
        if ((employer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("22.9")) add("EMPLOY_43")
        // EMPLOY_44
        if ((employer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("EMPLOY_44")
        // EMPLOY_45
        if ((employer.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("EMPLOY_45")
        // EMPLOY_46
        if ((employer.attempts ?: 0) > 39) add("EMPLOY_46")
        // EMPLOY_47
        if ((employer.score ?: 0) >= 33) add("EMPLOY_47")
        // EMPLOY_48
        if ((employer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("EMPLOY_48")
        // EMPLOY_49
        if ((employer.term ?: 0) > 16) add("EMPLOY_49")
        // EMPLOY_50
        if ((employer.priority ?: 0) >= 2) add("EMPLOY_50")
        // EMPLOY_51
        if ((employer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("9.96")) add("EMPLOY_51")
        // EMPLOY_52
        if ((employer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("EMPLOY_52")
        // EMPLOY_53
        if ((employer.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("EMPLOY_53")
        // EMPLOY_54
        if ((employer.attempts ?: 0) < 30) add("EMPLOY_54")
        // EMPLOY_55
        if ((employer.score ?: 0) > 33) add("EMPLOY_55")
        // EMPLOY_56
        if ((employer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("EMPLOY_56")
        // EMPLOY_57
        if ((employer.term ?: 0) >= 15) add("EMPLOY_57")
        // EMPLOY_58
        if ((employer.priority ?: 0) < 15) add("EMPLOY_58")
        // EMPLOY_59
        if ((employer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("5.2")) add("EMPLOY_59")
        // EMPLOY_60
        if ((employer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("EMPLOY_60")
        // EMPLOY_61
        if ((employer.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("EMPLOY_61")
        // EMPLOY_62
        if ((employer.attempts ?: 0) < 24) add("EMPLOY_62")
        // EMPLOY_63
        if ((employer.score ?: 0) < 23) add("EMPLOY_63")
        // EMPLOY_64
        if ((employer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("EMPLOY_64")
        // EMPLOY_65
        if ((employer.term ?: 0) < 29) add("EMPLOY_65")
        // EMPLOY_66
        if ((employer.priority ?: 0) > 36) add("EMPLOY_66")
        // EMPLOY_67
        if ((employer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.65")) add("EMPLOY_67")
        // EMPLOY_68
        if ((employer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("EMPLOY_68")
        // EMPLOY_69
        if ((employer.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("EMPLOY_69")
        // EMPLOY_70
        if ((employer.attempts ?: 0) >= 32) add("EMPLOY_70")
        // EMPLOY_71
        if ((employer.score ?: 0) > 26) add("EMPLOY_71")
        // EMPLOY_72
        if ((employer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("EMPLOY_72")
        // EMPLOY_73
        if ((employer.term ?: 0) > 11) add("EMPLOY_73")
        // EMPLOY_74
        if ((employer.priority ?: 0) < 18) add("EMPLOY_74")
        // EMPLOY_75
        if ((employer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.42")) add("EMPLOY_75")
        // EMPLOY_76
        if ((employer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("EMPLOY_76")
        // EMPLOY_77
        if ((employer.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("EMPLOY_77")
        // EMPLOY_78
        if ((employer.attempts ?: 0) > 6) add("EMPLOY_78")
        // EMPLOY_79
        if ((employer.score ?: 0) >= 6) add("EMPLOY_79")
        // EMPLOY_80
        if ((employer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("EMPLOY_80")
        // EMPLOY_81
        if ((employer.term ?: 0) < 17) add("EMPLOY_81")
        // EMPLOY_82
        if ((employer.priority ?: 0) >= 38) add("EMPLOY_82")
        // EMPLOY_83
        if ((employer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.92")) add("EMPLOY_83")
        // EMPLOY_84
        if ((employer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("EMPLOY_84")
        // EMPLOY_85
        if ((employer.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("EMPLOY_85")
        // EMPLOY_86
        if ((employer.attempts ?: 0) >= 38) add("EMPLOY_86")
        // EMPLOY_87
        if ((employer.score ?: 0) > 6) add("EMPLOY_87")
        // EMPLOY_88
        if ((employer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("EMPLOY_88")
        // EMPLOY_89
        if ((employer.term ?: 0) < 36) add("EMPLOY_89")
        // EMPLOY_90
        if ((employer.priority ?: 0) < 2) add("EMPLOY_90")
        // EMPLOY_91
        if ((employer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.41")) add("EMPLOY_91")
        // EMPLOY_92
        if ((employer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EMPLOY_92")
        // EMPLOY_93
        if ((employer.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("EMPLOY_93")
        // EMPLOY_94
        if ((employer.attempts ?: 0) > 21) add("EMPLOY_94")
        // EMPLOY_95
        if ((employer.score ?: 0) >= 27) add("EMPLOY_95")
        // EMPLOY_96
        if ((employer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("EMPLOY_96")
        // EMPLOY_97
        if ((employer.term ?: 0) > 28) add("EMPLOY_97")
    }
}
