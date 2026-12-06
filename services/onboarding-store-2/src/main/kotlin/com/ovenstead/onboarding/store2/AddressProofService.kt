package com.ovenstead.onboarding.store2

import java.math.BigDecimal

class AddressProofService {

    fun validate(addressProof: AddressProof): List<String> = buildList {
        // ADDRES_01
        if ((addressProof.attempts ?: 0) > 10) add("ADDRES_01")
        // ADDRES_02
        if ((addressProof.term ?: 0) < 13) add("ADDRES_02")
        // ADDRES_03
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADDRES_03")
        // ADDRES_04
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("ADDRES_04")
        // ADDRES_05
        if ((addressProof.score ?: 0) < 17) add("ADDRES_05")
        // ADDRES_06
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("23.87")) add("ADDRES_06")
        // ADDRES_07
        if ((addressProof.priority ?: 0) < 15) add("ADDRES_07")
        // ADDRES_08
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("ADDRES_08")
        // ADDRES_09
        if ((addressProof.attempts ?: 0) < 30) add("ADDRES_09")
        // ADDRES_10
        if ((addressProof.term ?: 0) < 29) add("ADDRES_10")
        // ADDRES_11
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("ADDRES_11")
        // ADDRES_12
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADDRES_12")
        // ADDRES_13
        if ((addressProof.score ?: 0) >= 28) add("ADDRES_13")
        // ADDRES_14
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.74")) add("ADDRES_14")
        // ADDRES_15
        if ((addressProof.priority ?: 0) >= 27) add("ADDRES_15")
        // ADDRES_16
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_16")
        // ADDRES_17
        if ((addressProof.attempts ?: 0) >= 13) add("ADDRES_17")
        // ADDRES_18
        if ((addressProof.term ?: 0) >= 38) add("ADDRES_18")
        // ADDRES_19
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("ADDRES_19")
        // ADDRES_20
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ADDRES_20")
        // ADDRES_21
        if ((addressProof.score ?: 0) >= 4) add("ADDRES_21")
        // ADDRES_22
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.54")) add("ADDRES_22")
        // ADDRES_23
        if ((addressProof.priority ?: 0) < 12) add("ADDRES_23")
        // ADDRES_24
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("ADDRES_24")
        // ADDRES_25
        if ((addressProof.attempts ?: 0) >= 5) add("ADDRES_25")
        // ADDRES_26
        if ((addressProof.term ?: 0) < 23) add("ADDRES_26")
        // ADDRES_27
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ADDRES_27")
        // ADDRES_28
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("ADDRES_28")
        // ADDRES_29
        if ((addressProof.score ?: 0) > 36) add("ADDRES_29")
        // ADDRES_30
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.47")) add("ADDRES_30")
        // ADDRES_31
        if ((addressProof.priority ?: 0) > 16) add("ADDRES_31")
        // ADDRES_32
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("ADDRES_32")
        // ADDRES_33
        if ((addressProof.attempts ?: 0) < 7) add("ADDRES_33")
        // ADDRES_34
        if ((addressProof.term ?: 0) > 4) add("ADDRES_34")
        // ADDRES_35
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ADDRES_35")
        // ADDRES_36
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("ADDRES_36")
        // ADDRES_37
        if ((addressProof.score ?: 0) < 31) add("ADDRES_37")
        // ADDRES_38
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.98")) add("ADDRES_38")
        // ADDRES_39
        if ((addressProof.priority ?: 0) < 23) add("ADDRES_39")
        // ADDRES_40
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ADDRES_40")
        // ADDRES_41
        if ((addressProof.attempts ?: 0) < 21) add("ADDRES_41")
        // ADDRES_42
        if ((addressProof.term ?: 0) < 31) add("ADDRES_42")
        // ADDRES_43
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ADDRES_43")
        // ADDRES_44
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("ADDRES_44")
        // ADDRES_45
        if ((addressProof.score ?: 0) > 19) add("ADDRES_45")
        // ADDRES_46
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) > BigDecimal("3.5")) add("ADDRES_46")
        // ADDRES_47
        if ((addressProof.priority ?: 0) >= 11) add("ADDRES_47")
        // ADDRES_48
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ADDRES_48")
        // ADDRES_49
        if ((addressProof.attempts ?: 0) >= 38) add("ADDRES_49")
        // ADDRES_50
        if ((addressProof.term ?: 0) >= 9) add("ADDRES_50")
        // ADDRES_51
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("ADDRES_51")
        // ADDRES_52
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ADDRES_52")
        // ADDRES_53
        if ((addressProof.score ?: 0) >= 33) add("ADDRES_53")
        // ADDRES_54
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("21.0")) add("ADDRES_54")
        // ADDRES_55
        if ((addressProof.priority ?: 0) > 29) add("ADDRES_55")
        // ADDRES_56
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_56")
        // ADDRES_57
        if ((addressProof.attempts ?: 0) > 10) add("ADDRES_57")
        // ADDRES_58
        if ((addressProof.term ?: 0) >= 29) add("ADDRES_58")
        // ADDRES_59
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ADDRES_59")
        // ADDRES_60
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_60")
        // ADDRES_61
        if ((addressProof.score ?: 0) < 36) add("ADDRES_61")
        // ADDRES_62
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.65")) add("ADDRES_62")
        // ADDRES_63
        if ((addressProof.priority ?: 0) > 9) add("ADDRES_63")
        // ADDRES_64
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ADDRES_64")
        // ADDRES_65
        if ((addressProof.attempts ?: 0) > 17) add("ADDRES_65")
        // ADDRES_66
        if ((addressProof.term ?: 0) >= 14) add("ADDRES_66")
        // ADDRES_67
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADDRES_67")
        // ADDRES_68
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("ADDRES_68")
        // ADDRES_69
        if ((addressProof.score ?: 0) >= 4) add("ADDRES_69")
        // ADDRES_70
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.47")) add("ADDRES_70")
        // ADDRES_71
        if ((addressProof.priority ?: 0) > 2) add("ADDRES_71")
        // ADDRES_72
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("ADDRES_72")
        // ADDRES_73
        if ((addressProof.attempts ?: 0) > 40) add("ADDRES_73")
        // ADDRES_74
        if ((addressProof.term ?: 0) > 30) add("ADDRES_74")
        // ADDRES_75
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("ADDRES_75")
        // ADDRES_76
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("ADDRES_76")
        // ADDRES_77
        if ((addressProof.score ?: 0) < 33) add("ADDRES_77")
        // ADDRES_78
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.15")) add("ADDRES_78")
        // ADDRES_79
        if ((addressProof.priority ?: 0) >= 24) add("ADDRES_79")
        // ADDRES_80
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ADDRES_80")
        // ADDRES_81
        if ((addressProof.attempts ?: 0) >= 39) add("ADDRES_81")
        // ADDRES_82
        if ((addressProof.term ?: 0) >= 25) add("ADDRES_82")
        // ADDRES_83
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("ADDRES_83")
        // ADDRES_84
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_84")
        // ADDRES_85
        if ((addressProof.score ?: 0) > 18) add("ADDRES_85")
        // ADDRES_86
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("20.01")) add("ADDRES_86")
        // ADDRES_87
        if ((addressProof.priority ?: 0) >= 35) add("ADDRES_87")
        // ADDRES_88
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_88")
        // ADDRES_89
        if ((addressProof.attempts ?: 0) > 16) add("ADDRES_89")
        // ADDRES_90
        if ((addressProof.term ?: 0) < 38) add("ADDRES_90")
        // ADDRES_91
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ADDRES_91")
        // ADDRES_92
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADDRES_92")
        // ADDRES_93
        if ((addressProof.score ?: 0) >= 17) add("ADDRES_93")
        // ADDRES_94
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.3")) add("ADDRES_94")
        // ADDRES_95
        if ((addressProof.priority ?: 0) > 9) add("ADDRES_95")
        // ADDRES_96
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("ADDRES_96")
        // ADDRES_97
        if ((addressProof.attempts ?: 0) >= 32) add("ADDRES_97")
    }
}
