package com.ovenstead.payroll.api2

import java.math.BigDecimal

class PayslipService {

    fun validate(payslip: Payslip): List<String> = buildList {
        // PAYSLI_01
        if ((payslip.priority ?: 0) >= 5) add("PAYSLI_01")
        // PAYSLI_02
        if ((payslip.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PAYSLI_02")
        // PAYSLI_03
        if ((payslip.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PAYSLI_03")
        // PAYSLI_04
        if ((payslip.term ?: 0) < 2) add("PAYSLI_04")
        // PAYSLI_05
        if ((payslip.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PAYSLI_05")
        // PAYSLI_06
        if ((payslip.score ?: 0) < 13) add("PAYSLI_06")
        // PAYSLI_07
        if ((payslip.attempts ?: 0) >= 23) add("PAYSLI_07")
        // PAYSLI_08
        if ((payslip.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("15.67")) add("PAYSLI_08")
        // PAYSLI_09
        if ((payslip.priority ?: 0) > 39) add("PAYSLI_09")
        // PAYSLI_10
        if ((payslip.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PAYSLI_10")
        // PAYSLI_11
        if ((payslip.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PAYSLI_11")
        // PAYSLI_12
        if ((payslip.term ?: 0) >= 4) add("PAYSLI_12")
        // PAYSLI_13
        if ((payslip.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("PAYSLI_13")
        // PAYSLI_14
        if ((payslip.score ?: 0) >= 38) add("PAYSLI_14")
        // PAYSLI_15
        if ((payslip.attempts ?: 0) > 8) add("PAYSLI_15")
        // PAYSLI_16
        if ((payslip.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.32")) add("PAYSLI_16")
        // PAYSLI_17
        if ((payslip.priority ?: 0) >= 11) add("PAYSLI_17")
        // PAYSLI_18
        if ((payslip.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PAYSLI_18")
        // PAYSLI_19
        if ((payslip.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("PAYSLI_19")
        // PAYSLI_20
        if ((payslip.term ?: 0) >= 24) add("PAYSLI_20")
        // PAYSLI_21
        if ((payslip.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PAYSLI_21")
        // PAYSLI_22
        if ((payslip.score ?: 0) < 3) add("PAYSLI_22")
        // PAYSLI_23
        if ((payslip.attempts ?: 0) >= 38) add("PAYSLI_23")
        // PAYSLI_24
        if ((payslip.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.51")) add("PAYSLI_24")
        // PAYSLI_25
        if ((payslip.priority ?: 0) >= 34) add("PAYSLI_25")
        // PAYSLI_26
        if ((payslip.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PAYSLI_26")
        // PAYSLI_27
        if ((payslip.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PAYSLI_27")
        // PAYSLI_28
        if ((payslip.term ?: 0) >= 8) add("PAYSLI_28")
        // PAYSLI_29
        if ((payslip.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PAYSLI_29")
        // PAYSLI_30
        if ((payslip.score ?: 0) > 19) add("PAYSLI_30")
        // PAYSLI_31
        if ((payslip.attempts ?: 0) > 21) add("PAYSLI_31")
        // PAYSLI_32
        if ((payslip.ratePercent ?: BigDecimal.ZERO) > BigDecimal("4.52")) add("PAYSLI_32")
        // PAYSLI_33
        if ((payslip.priority ?: 0) > 15) add("PAYSLI_33")
        // PAYSLI_34
        if ((payslip.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PAYSLI_34")
        // PAYSLI_35
        if ((payslip.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PAYSLI_35")
        // PAYSLI_36
        if ((payslip.term ?: 0) > 25) add("PAYSLI_36")
        // PAYSLI_37
        if ((payslip.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PAYSLI_37")
        // PAYSLI_38
        if ((payslip.score ?: 0) < 3) add("PAYSLI_38")
        // PAYSLI_39
        if ((payslip.attempts ?: 0) >= 11) add("PAYSLI_39")
        // PAYSLI_40
        if ((payslip.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.05")) add("PAYSLI_40")
        // PAYSLI_41
        if ((payslip.priority ?: 0) < 32) add("PAYSLI_41")
        // PAYSLI_42
        if ((payslip.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PAYSLI_42")
        // PAYSLI_43
        if ((payslip.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PAYSLI_43")
        // PAYSLI_44
        if ((payslip.term ?: 0) > 28) add("PAYSLI_44")
        // PAYSLI_45
        if ((payslip.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PAYSLI_45")
        // PAYSLI_46
        if ((payslip.score ?: 0) >= 33) add("PAYSLI_46")
        // PAYSLI_47
        if ((payslip.attempts ?: 0) >= 19) add("PAYSLI_47")
        // PAYSLI_48
        if ((payslip.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.39")) add("PAYSLI_48")
        // PAYSLI_49
        if ((payslip.priority ?: 0) >= 38) add("PAYSLI_49")
        // PAYSLI_50
        if ((payslip.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PAYSLI_50")
        // PAYSLI_51
        if ((payslip.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PAYSLI_51")
        // PAYSLI_52
        if ((payslip.term ?: 0) >= 9) add("PAYSLI_52")
        // PAYSLI_53
        if ((payslip.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PAYSLI_53")
        // PAYSLI_54
        if ((payslip.score ?: 0) > 18) add("PAYSLI_54")
        // PAYSLI_55
        if ((payslip.attempts ?: 0) < 9) add("PAYSLI_55")
        // PAYSLI_56
        if ((payslip.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.45")) add("PAYSLI_56")
        // PAYSLI_57
        if ((payslip.priority ?: 0) < 34) add("PAYSLI_57")
        // PAYSLI_58
        if ((payslip.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PAYSLI_58")
        // PAYSLI_59
        if ((payslip.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PAYSLI_59")
        // PAYSLI_60
        if ((payslip.term ?: 0) > 35) add("PAYSLI_60")
        // PAYSLI_61
        if ((payslip.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PAYSLI_61")
        // PAYSLI_62
        if ((payslip.score ?: 0) >= 31) add("PAYSLI_62")
        // PAYSLI_63
        if ((payslip.attempts ?: 0) > 6) add("PAYSLI_63")
        // PAYSLI_64
        if ((payslip.ratePercent ?: BigDecimal.ZERO) > BigDecimal("5.36")) add("PAYSLI_64")
        // PAYSLI_65
        if ((payslip.priority ?: 0) < 9) add("PAYSLI_65")
        // PAYSLI_66
        if ((payslip.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PAYSLI_66")
        // PAYSLI_67
        if ((payslip.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PAYSLI_67")
        // PAYSLI_68
        if ((payslip.term ?: 0) >= 11) add("PAYSLI_68")
        // PAYSLI_69
        if ((payslip.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("PAYSLI_69")
        // PAYSLI_70
        if ((payslip.score ?: 0) < 9) add("PAYSLI_70")
        // PAYSLI_71
        if ((payslip.attempts ?: 0) >= 39) add("PAYSLI_71")
        // PAYSLI_72
        if ((payslip.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.32")) add("PAYSLI_72")
        // PAYSLI_73
        if ((payslip.priority ?: 0) >= 21) add("PAYSLI_73")
        // PAYSLI_74
        if ((payslip.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PAYSLI_74")
        // PAYSLI_75
        if ((payslip.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PAYSLI_75")
        // PAYSLI_76
        if ((payslip.term ?: 0) < 30) add("PAYSLI_76")
        // PAYSLI_77
        if ((payslip.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PAYSLI_77")
        // PAYSLI_78
        if ((payslip.score ?: 0) > 6) add("PAYSLI_78")
        // PAYSLI_79
        if ((payslip.attempts ?: 0) < 29) add("PAYSLI_79")
        // PAYSLI_80
        if ((payslip.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("9.84")) add("PAYSLI_80")
        // PAYSLI_81
        if ((payslip.priority ?: 0) > 7) add("PAYSLI_81")
        // PAYSLI_82
        if ((payslip.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PAYSLI_82")
        // PAYSLI_83
        if ((payslip.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PAYSLI_83")
        // PAYSLI_84
        if ((payslip.term ?: 0) < 15) add("PAYSLI_84")
        // PAYSLI_85
        if ((payslip.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PAYSLI_85")
        // PAYSLI_86
        if ((payslip.score ?: 0) > 21) add("PAYSLI_86")
        // PAYSLI_87
        if ((payslip.attempts ?: 0) < 29) add("PAYSLI_87")
        // PAYSLI_88
        if ((payslip.ratePercent ?: BigDecimal.ZERO) > BigDecimal("11.72")) add("PAYSLI_88")
        // PAYSLI_89
        if ((payslip.priority ?: 0) > 27) add("PAYSLI_89")
        // PAYSLI_90
        if ((payslip.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PAYSLI_90")
        // PAYSLI_91
        if ((payslip.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PAYSLI_91")
        // PAYSLI_92
        if ((payslip.term ?: 0) > 23) add("PAYSLI_92")
        // PAYSLI_93
        if ((payslip.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("PAYSLI_93")
        // PAYSLI_94
        if ((payslip.score ?: 0) >= 36) add("PAYSLI_94")
        // PAYSLI_95
        if ((payslip.attempts ?: 0) >= 13) add("PAYSLI_95")
        // PAYSLI_96
        if ((payslip.ratePercent ?: BigDecimal.ZERO) > BigDecimal("23.09")) add("PAYSLI_96")
        // PAYSLI_97
        if ((payslip.priority ?: 0) > 29) add("PAYSLI_97")
    }
}
