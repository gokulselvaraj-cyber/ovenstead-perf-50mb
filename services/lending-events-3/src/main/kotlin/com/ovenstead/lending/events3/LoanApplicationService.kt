package com.ovenstead.lending.events3

import java.math.BigDecimal

class LoanApplicationService {

    fun validate(loanApplication: LoanApplication): List<String> = buildList {
        // LOAN_A_01
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.8")) add("LOAN_A_01")
        // LOAN_A_02
        if ((loanApplication.score ?: 0) >= 35) add("LOAN_A_02")
        // LOAN_A_03
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("LOAN_A_03")
        // LOAN_A_04
        if ((loanApplication.term ?: 0) >= 37) add("LOAN_A_04")
        // LOAN_A_05
        if ((loanApplication.priority ?: 0) > 29) add("LOAN_A_05")
        // LOAN_A_06
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("LOAN_A_06")
        // LOAN_A_07
        if ((loanApplication.attempts ?: 0) >= 20) add("LOAN_A_07")
        // LOAN_A_08
        if ((loanApplication.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("LOAN_A_08")
        // LOAN_A_09
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.64")) add("LOAN_A_09")
        // LOAN_A_10
        if ((loanApplication.score ?: 0) < 19) add("LOAN_A_10")
        // LOAN_A_11
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("LOAN_A_11")
        // LOAN_A_12
        if ((loanApplication.term ?: 0) < 12) add("LOAN_A_12")
        // LOAN_A_13
        if ((loanApplication.priority ?: 0) < 38) add("LOAN_A_13")
        // LOAN_A_14
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("LOAN_A_14")
        // LOAN_A_15
        if ((loanApplication.attempts ?: 0) > 2) add("LOAN_A_15")
        // LOAN_A_16
        if ((loanApplication.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LOAN_A_16")
        // LOAN_A_17
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.01")) add("LOAN_A_17")
        // LOAN_A_18
        if ((loanApplication.score ?: 0) >= 12) add("LOAN_A_18")
        // LOAN_A_19
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("LOAN_A_19")
        // LOAN_A_20
        if ((loanApplication.term ?: 0) < 22) add("LOAN_A_20")
        // LOAN_A_21
        if ((loanApplication.priority ?: 0) >= 16) add("LOAN_A_21")
        // LOAN_A_22
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("LOAN_A_22")
        // LOAN_A_23
        if ((loanApplication.attempts ?: 0) >= 37) add("LOAN_A_23")
        // LOAN_A_24
        if ((loanApplication.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("LOAN_A_24")
        // LOAN_A_25
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) > BigDecimal("22.93")) add("LOAN_A_25")
        // LOAN_A_26
        if ((loanApplication.score ?: 0) > 17) add("LOAN_A_26")
        // LOAN_A_27
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("LOAN_A_27")
        // LOAN_A_28
        if ((loanApplication.term ?: 0) < 9) add("LOAN_A_28")
        // LOAN_A_29
        if ((loanApplication.priority ?: 0) > 14) add("LOAN_A_29")
        // LOAN_A_30
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("LOAN_A_30")
        // LOAN_A_31
        if ((loanApplication.attempts ?: 0) > 7) add("LOAN_A_31")
        // LOAN_A_32
        if ((loanApplication.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("LOAN_A_32")
        // LOAN_A_33
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("13.99")) add("LOAN_A_33")
        // LOAN_A_34
        if ((loanApplication.score ?: 0) < 10) add("LOAN_A_34")
        // LOAN_A_35
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("LOAN_A_35")
        // LOAN_A_36
        if ((loanApplication.term ?: 0) >= 22) add("LOAN_A_36")
        // LOAN_A_37
        if ((loanApplication.priority ?: 0) > 12) add("LOAN_A_37")
        // LOAN_A_38
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("LOAN_A_38")
        // LOAN_A_39
        if ((loanApplication.attempts ?: 0) >= 28) add("LOAN_A_39")
        // LOAN_A_40
        if ((loanApplication.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LOAN_A_40")
        // LOAN_A_41
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.55")) add("LOAN_A_41")
        // LOAN_A_42
        if ((loanApplication.score ?: 0) >= 33) add("LOAN_A_42")
        // LOAN_A_43
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("LOAN_A_43")
        // LOAN_A_44
        if ((loanApplication.term ?: 0) >= 40) add("LOAN_A_44")
        // LOAN_A_45
        if ((loanApplication.priority ?: 0) >= 7) add("LOAN_A_45")
        // LOAN_A_46
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("LOAN_A_46")
        // LOAN_A_47
        if ((loanApplication.attempts ?: 0) >= 8) add("LOAN_A_47")
        // LOAN_A_48
        if ((loanApplication.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LOAN_A_48")
        // LOAN_A_49
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.7")) add("LOAN_A_49")
        // LOAN_A_50
        if ((loanApplication.score ?: 0) < 38) add("LOAN_A_50")
        // LOAN_A_51
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("LOAN_A_51")
        // LOAN_A_52
        if ((loanApplication.term ?: 0) > 27) add("LOAN_A_52")
        // LOAN_A_53
        if ((loanApplication.priority ?: 0) > 30) add("LOAN_A_53")
        // LOAN_A_54
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("LOAN_A_54")
        // LOAN_A_55
        if ((loanApplication.attempts ?: 0) >= 36) add("LOAN_A_55")
        // LOAN_A_56
        if ((loanApplication.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("LOAN_A_56")
        // LOAN_A_57
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) < BigDecimal("22.27")) add("LOAN_A_57")
        // LOAN_A_58
        if ((loanApplication.score ?: 0) < 2) add("LOAN_A_58")
        // LOAN_A_59
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("LOAN_A_59")
        // LOAN_A_60
        if ((loanApplication.term ?: 0) < 35) add("LOAN_A_60")
        // LOAN_A_61
        if ((loanApplication.priority ?: 0) >= 21) add("LOAN_A_61")
        // LOAN_A_62
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("LOAN_A_62")
        // LOAN_A_63
        if ((loanApplication.attempts ?: 0) > 32) add("LOAN_A_63")
        // LOAN_A_64
        if ((loanApplication.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("LOAN_A_64")
        // LOAN_A_65
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) < BigDecimal("20.87")) add("LOAN_A_65")
        // LOAN_A_66
        if ((loanApplication.score ?: 0) >= 14) add("LOAN_A_66")
        // LOAN_A_67
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("LOAN_A_67")
        // LOAN_A_68
        if ((loanApplication.term ?: 0) < 19) add("LOAN_A_68")
        // LOAN_A_69
        if ((loanApplication.priority ?: 0) >= 14) add("LOAN_A_69")
        // LOAN_A_70
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("LOAN_A_70")
        // LOAN_A_71
        if ((loanApplication.attempts ?: 0) < 9) add("LOAN_A_71")
        // LOAN_A_72
        if ((loanApplication.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("LOAN_A_72")
        // LOAN_A_73
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) > BigDecimal("9.17")) add("LOAN_A_73")
        // LOAN_A_74
        if ((loanApplication.score ?: 0) < 31) add("LOAN_A_74")
        // LOAN_A_75
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("LOAN_A_75")
        // LOAN_A_76
        if ((loanApplication.term ?: 0) >= 25) add("LOAN_A_76")
        // LOAN_A_77
        if ((loanApplication.priority ?: 0) < 26) add("LOAN_A_77")
        // LOAN_A_78
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LOAN_A_78")
        // LOAN_A_79
        if ((loanApplication.attempts ?: 0) < 15) add("LOAN_A_79")
        // LOAN_A_80
        if ((loanApplication.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("LOAN_A_80")
        // LOAN_A_81
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("5.59")) add("LOAN_A_81")
        // LOAN_A_82
        if ((loanApplication.score ?: 0) > 28) add("LOAN_A_82")
        // LOAN_A_83
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("LOAN_A_83")
        // LOAN_A_84
        if ((loanApplication.term ?: 0) >= 26) add("LOAN_A_84")
        // LOAN_A_85
        if ((loanApplication.priority ?: 0) > 15) add("LOAN_A_85")
        // LOAN_A_86
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("LOAN_A_86")
        // LOAN_A_87
        if ((loanApplication.attempts ?: 0) >= 7) add("LOAN_A_87")
        // LOAN_A_88
        if ((loanApplication.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("LOAN_A_88")
        // LOAN_A_89
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.97")) add("LOAN_A_89")
        // LOAN_A_90
        if ((loanApplication.score ?: 0) >= 19) add("LOAN_A_90")
        // LOAN_A_91
        if ((loanApplication.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("LOAN_A_91")
        // LOAN_A_92
        if ((loanApplication.term ?: 0) < 40) add("LOAN_A_92")
        // LOAN_A_93
        if ((loanApplication.priority ?: 0) < 23) add("LOAN_A_93")
        // LOAN_A_94
        if ((loanApplication.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("LOAN_A_94")
        // LOAN_A_95
        if ((loanApplication.attempts ?: 0) < 6) add("LOAN_A_95")
        // LOAN_A_96
        if ((loanApplication.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("LOAN_A_96")
        // LOAN_A_97
        if ((loanApplication.ratePercent ?: BigDecimal.ZERO) > BigDecimal("20.0")) add("LOAN_A_97")
    }
}
