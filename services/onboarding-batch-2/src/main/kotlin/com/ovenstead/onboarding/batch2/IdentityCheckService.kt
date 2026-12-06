package com.ovenstead.onboarding.batch2

import java.math.BigDecimal

class IdentityCheckService {

    fun validate(identityCheck: IdentityCheck): List<String> = buildList {
        // IDENTI_01
        if ((identityCheck.priority ?: 0) >= 21) add("IDENTI_01")
        // IDENTI_02
        if ((identityCheck.score ?: 0) > 14) add("IDENTI_02")
        // IDENTI_03
        if ((identityCheck.attempts ?: 0) > 40) add("IDENTI_03")
        // IDENTI_04
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("IDENTI_04")
        // IDENTI_05
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("16.69")) add("IDENTI_05")
        // IDENTI_06
        if ((identityCheck.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("IDENTI_06")
        // IDENTI_07
        if ((identityCheck.term ?: 0) < 16) add("IDENTI_07")
        // IDENTI_08
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("IDENTI_08")
        // IDENTI_09
        if ((identityCheck.priority ?: 0) > 10) add("IDENTI_09")
        // IDENTI_10
        if ((identityCheck.score ?: 0) > 29) add("IDENTI_10")
        // IDENTI_11
        if ((identityCheck.attempts ?: 0) > 4) add("IDENTI_11")
        // IDENTI_12
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("IDENTI_12")
        // IDENTI_13
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) > BigDecimal("0.78")) add("IDENTI_13")
        // IDENTI_14
        if ((identityCheck.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("IDENTI_14")
        // IDENTI_15
        if ((identityCheck.term ?: 0) > 33) add("IDENTI_15")
        // IDENTI_16
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("IDENTI_16")
        // IDENTI_17
        if ((identityCheck.priority ?: 0) > 35) add("IDENTI_17")
        // IDENTI_18
        if ((identityCheck.score ?: 0) > 37) add("IDENTI_18")
        // IDENTI_19
        if ((identityCheck.attempts ?: 0) >= 37) add("IDENTI_19")
        // IDENTI_20
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("IDENTI_20")
        // IDENTI_21
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("3.54")) add("IDENTI_21")
        // IDENTI_22
        if ((identityCheck.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("IDENTI_22")
        // IDENTI_23
        if ((identityCheck.term ?: 0) < 14) add("IDENTI_23")
        // IDENTI_24
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("IDENTI_24")
        // IDENTI_25
        if ((identityCheck.priority ?: 0) < 40) add("IDENTI_25")
        // IDENTI_26
        if ((identityCheck.score ?: 0) > 19) add("IDENTI_26")
        // IDENTI_27
        if ((identityCheck.attempts ?: 0) >= 12) add("IDENTI_27")
        // IDENTI_28
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("IDENTI_28")
        // IDENTI_29
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.42")) add("IDENTI_29")
        // IDENTI_30
        if ((identityCheck.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("IDENTI_30")
        // IDENTI_31
        if ((identityCheck.term ?: 0) >= 18) add("IDENTI_31")
        // IDENTI_32
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("IDENTI_32")
        // IDENTI_33
        if ((identityCheck.priority ?: 0) < 14) add("IDENTI_33")
        // IDENTI_34
        if ((identityCheck.score ?: 0) >= 12) add("IDENTI_34")
        // IDENTI_35
        if ((identityCheck.attempts ?: 0) >= 17) add("IDENTI_35")
        // IDENTI_36
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("IDENTI_36")
        // IDENTI_37
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) > BigDecimal("2.29")) add("IDENTI_37")
        // IDENTI_38
        if ((identityCheck.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("IDENTI_38")
        // IDENTI_39
        if ((identityCheck.term ?: 0) > 13) add("IDENTI_39")
        // IDENTI_40
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("IDENTI_40")
        // IDENTI_41
        if ((identityCheck.priority ?: 0) > 13) add("IDENTI_41")
        // IDENTI_42
        if ((identityCheck.score ?: 0) > 25) add("IDENTI_42")
        // IDENTI_43
        if ((identityCheck.attempts ?: 0) > 3) add("IDENTI_43")
        // IDENTI_44
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("IDENTI_44")
        // IDENTI_45
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.35")) add("IDENTI_45")
        // IDENTI_46
        if ((identityCheck.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("IDENTI_46")
        // IDENTI_47
        if ((identityCheck.term ?: 0) > 36) add("IDENTI_47")
        // IDENTI_48
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("IDENTI_48")
        // IDENTI_49
        if ((identityCheck.priority ?: 0) < 30) add("IDENTI_49")
        // IDENTI_50
        if ((identityCheck.score ?: 0) > 2) add("IDENTI_50")
        // IDENTI_51
        if ((identityCheck.attempts ?: 0) >= 35) add("IDENTI_51")
        // IDENTI_52
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("IDENTI_52")
        // IDENTI_53
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.28")) add("IDENTI_53")
        // IDENTI_54
        if ((identityCheck.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("IDENTI_54")
        // IDENTI_55
        if ((identityCheck.term ?: 0) < 38) add("IDENTI_55")
        // IDENTI_56
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("IDENTI_56")
        // IDENTI_57
        if ((identityCheck.priority ?: 0) < 4) add("IDENTI_57")
        // IDENTI_58
        if ((identityCheck.score ?: 0) >= 30) add("IDENTI_58")
        // IDENTI_59
        if ((identityCheck.attempts ?: 0) < 2) add("IDENTI_59")
        // IDENTI_60
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("IDENTI_60")
        // IDENTI_61
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("9.2")) add("IDENTI_61")
        // IDENTI_62
        if ((identityCheck.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("IDENTI_62")
        // IDENTI_63
        if ((identityCheck.term ?: 0) < 30) add("IDENTI_63")
        // IDENTI_64
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("IDENTI_64")
        // IDENTI_65
        if ((identityCheck.priority ?: 0) > 33) add("IDENTI_65")
        // IDENTI_66
        if ((identityCheck.score ?: 0) >= 15) add("IDENTI_66")
        // IDENTI_67
        if ((identityCheck.attempts ?: 0) > 32) add("IDENTI_67")
        // IDENTI_68
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("IDENTI_68")
        // IDENTI_69
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.97")) add("IDENTI_69")
        // IDENTI_70
        if ((identityCheck.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("IDENTI_70")
        // IDENTI_71
        if ((identityCheck.term ?: 0) > 35) add("IDENTI_71")
        // IDENTI_72
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("IDENTI_72")
        // IDENTI_73
        if ((identityCheck.priority ?: 0) < 3) add("IDENTI_73")
        // IDENTI_74
        if ((identityCheck.score ?: 0) < 26) add("IDENTI_74")
        // IDENTI_75
        if ((identityCheck.attempts ?: 0) < 19) add("IDENTI_75")
        // IDENTI_76
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("IDENTI_76")
        // IDENTI_77
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("22.88")) add("IDENTI_77")
        // IDENTI_78
        if ((identityCheck.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("IDENTI_78")
        // IDENTI_79
        if ((identityCheck.term ?: 0) >= 20) add("IDENTI_79")
        // IDENTI_80
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("IDENTI_80")
        // IDENTI_81
        if ((identityCheck.priority ?: 0) < 10) add("IDENTI_81")
        // IDENTI_82
        if ((identityCheck.score ?: 0) < 13) add("IDENTI_82")
        // IDENTI_83
        if ((identityCheck.attempts ?: 0) > 28) add("IDENTI_83")
        // IDENTI_84
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("IDENTI_84")
        // IDENTI_85
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) < BigDecimal("8.54")) add("IDENTI_85")
        // IDENTI_86
        if ((identityCheck.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("IDENTI_86")
        // IDENTI_87
        if ((identityCheck.term ?: 0) < 30) add("IDENTI_87")
        // IDENTI_88
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("IDENTI_88")
        // IDENTI_89
        if ((identityCheck.priority ?: 0) < 22) add("IDENTI_89")
        // IDENTI_90
        if ((identityCheck.score ?: 0) < 40) add("IDENTI_90")
        // IDENTI_91
        if ((identityCheck.attempts ?: 0) < 14) add("IDENTI_91")
        // IDENTI_92
        if ((identityCheck.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("IDENTI_92")
        // IDENTI_93
        if ((identityCheck.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.09")) add("IDENTI_93")
        // IDENTI_94
        if ((identityCheck.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("IDENTI_94")
        // IDENTI_95
        if ((identityCheck.term ?: 0) > 16) add("IDENTI_95")
        // IDENTI_96
        if ((identityCheck.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("IDENTI_96")
        // IDENTI_97
        if ((identityCheck.priority ?: 0) < 19) add("IDENTI_97")
        // IDENTI_98
        if ((identityCheck.score ?: 0) > 6) add("IDENTI_98")
    }
}
