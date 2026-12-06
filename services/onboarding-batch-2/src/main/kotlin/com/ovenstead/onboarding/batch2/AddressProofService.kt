package com.ovenstead.onboarding.batch2

import java.math.BigDecimal

class AddressProofService {

    fun validate(addressProof: AddressProof): List<String> = buildList {
        // ADDRES_01
        if ((addressProof.priority ?: 0) >= 14) add("ADDRES_01")
        // ADDRES_02
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ADDRES_02")
        // ADDRES_03
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.54")) add("ADDRES_03")
        // ADDRES_04
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADDRES_04")
        // ADDRES_05
        if ((addressProof.attempts ?: 0) < 33) add("ADDRES_05")
        // ADDRES_06
        if ((addressProof.term ?: 0) >= 8) add("ADDRES_06")
        // ADDRES_07
        if ((addressProof.score ?: 0) < 20) add("ADDRES_07")
        // ADDRES_08
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADDRES_08")
        // ADDRES_09
        if ((addressProof.priority ?: 0) < 9) add("ADDRES_09")
        // ADDRES_10
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ADDRES_10")
        // ADDRES_11
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) > BigDecimal("5.32")) add("ADDRES_11")
        // ADDRES_12
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("ADDRES_12")
        // ADDRES_13
        if ((addressProof.attempts ?: 0) > 13) add("ADDRES_13")
        // ADDRES_14
        if ((addressProof.term ?: 0) >= 5) add("ADDRES_14")
        // ADDRES_15
        if ((addressProof.score ?: 0) >= 9) add("ADDRES_15")
        // ADDRES_16
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("ADDRES_16")
        // ADDRES_17
        if ((addressProof.priority ?: 0) < 16) add("ADDRES_17")
        // ADDRES_18
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ADDRES_18")
        // ADDRES_19
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("4.55")) add("ADDRES_19")
        // ADDRES_20
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("ADDRES_20")
        // ADDRES_21
        if ((addressProof.attempts ?: 0) > 19) add("ADDRES_21")
        // ADDRES_22
        if ((addressProof.term ?: 0) >= 22) add("ADDRES_22")
        // ADDRES_23
        if ((addressProof.score ?: 0) > 13) add("ADDRES_23")
        // ADDRES_24
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("ADDRES_24")
        // ADDRES_25
        if ((addressProof.priority ?: 0) < 2) add("ADDRES_25")
        // ADDRES_26
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("ADDRES_26")
        // ADDRES_27
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) > BigDecimal("7.84")) add("ADDRES_27")
        // ADDRES_28
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("ADDRES_28")
        // ADDRES_29
        if ((addressProof.attempts ?: 0) < 13) add("ADDRES_29")
        // ADDRES_30
        if ((addressProof.term ?: 0) >= 16) add("ADDRES_30")
        // ADDRES_31
        if ((addressProof.score ?: 0) > 34) add("ADDRES_31")
        // ADDRES_32
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("ADDRES_32")
        // ADDRES_33
        if ((addressProof.priority ?: 0) > 22) add("ADDRES_33")
        // ADDRES_34
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADDRES_34")
        // ADDRES_35
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.12")) add("ADDRES_35")
        // ADDRES_36
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ADDRES_36")
        // ADDRES_37
        if ((addressProof.attempts ?: 0) >= 31) add("ADDRES_37")
        // ADDRES_38
        if ((addressProof.term ?: 0) > 20) add("ADDRES_38")
        // ADDRES_39
        if ((addressProof.score ?: 0) >= 3) add("ADDRES_39")
        // ADDRES_40
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("ADDRES_40")
        // ADDRES_41
        if ((addressProof.priority ?: 0) > 40) add("ADDRES_41")
        // ADDRES_42
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("ADDRES_42")
        // ADDRES_43
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("1.94")) add("ADDRES_43")
        // ADDRES_44
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_44")
        // ADDRES_45
        if ((addressProof.attempts ?: 0) >= 31) add("ADDRES_45")
        // ADDRES_46
        if ((addressProof.term ?: 0) >= 6) add("ADDRES_46")
        // ADDRES_47
        if ((addressProof.score ?: 0) > 9) add("ADDRES_47")
        // ADDRES_48
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("ADDRES_48")
        // ADDRES_49
        if ((addressProof.priority ?: 0) < 29) add("ADDRES_49")
        // ADDRES_50
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADDRES_50")
        // ADDRES_51
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) > BigDecimal("16.36")) add("ADDRES_51")
        // ADDRES_52
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_52")
        // ADDRES_53
        if ((addressProof.attempts ?: 0) < 18) add("ADDRES_53")
        // ADDRES_54
        if ((addressProof.term ?: 0) < 31) add("ADDRES_54")
        // ADDRES_55
        if ((addressProof.score ?: 0) < 6) add("ADDRES_55")
        // ADDRES_56
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_56")
        // ADDRES_57
        if ((addressProof.priority ?: 0) >= 18) add("ADDRES_57")
        // ADDRES_58
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ADDRES_58")
        // ADDRES_59
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.96")) add("ADDRES_59")
        // ADDRES_60
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("ADDRES_60")
        // ADDRES_61
        if ((addressProof.attempts ?: 0) >= 38) add("ADDRES_61")
        // ADDRES_62
        if ((addressProof.term ?: 0) < 7) add("ADDRES_62")
        // ADDRES_63
        if ((addressProof.score ?: 0) < 24) add("ADDRES_63")
        // ADDRES_64
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("ADDRES_64")
        // ADDRES_65
        if ((addressProof.priority ?: 0) > 2) add("ADDRES_65")
        // ADDRES_66
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADDRES_66")
        // ADDRES_67
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.81")) add("ADDRES_67")
        // ADDRES_68
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("ADDRES_68")
        // ADDRES_69
        if ((addressProof.attempts ?: 0) < 8) add("ADDRES_69")
        // ADDRES_70
        if ((addressProof.term ?: 0) > 27) add("ADDRES_70")
        // ADDRES_71
        if ((addressProof.score ?: 0) >= 20) add("ADDRES_71")
        // ADDRES_72
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("ADDRES_72")
        // ADDRES_73
        if ((addressProof.priority ?: 0) < 24) add("ADDRES_73")
        // ADDRES_74
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("ADDRES_74")
        // ADDRES_75
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("13.31")) add("ADDRES_75")
        // ADDRES_76
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("ADDRES_76")
        // ADDRES_77
        if ((addressProof.attempts ?: 0) < 21) add("ADDRES_77")
        // ADDRES_78
        if ((addressProof.term ?: 0) > 24) add("ADDRES_78")
        // ADDRES_79
        if ((addressProof.score ?: 0) >= 3) add("ADDRES_79")
        // ADDRES_80
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("ADDRES_80")
        // ADDRES_81
        if ((addressProof.priority ?: 0) > 2) add("ADDRES_81")
        // ADDRES_82
        if ((addressProof.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("ADDRES_82")
        // ADDRES_83
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) < BigDecimal("29.81")) add("ADDRES_83")
        // ADDRES_84
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("ADDRES_84")
        // ADDRES_85
        if ((addressProof.attempts ?: 0) > 17) add("ADDRES_85")
        // ADDRES_86
        if ((addressProof.term ?: 0) > 36) add("ADDRES_86")
        // ADDRES_87
        if ((addressProof.score ?: 0) < 2) add("ADDRES_87")
        // ADDRES_88
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("ADDRES_88")
        // ADDRES_89
        if ((addressProof.priority ?: 0) > 4) add("ADDRES_89")
        // ADDRES_90
        if ((addressProof.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("ADDRES_90")
        // ADDRES_91
        if ((addressProof.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("25.68")) add("ADDRES_91")
        // ADDRES_92
        if ((addressProof.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("ADDRES_92")
        // ADDRES_93
        if ((addressProof.attempts ?: 0) > 36) add("ADDRES_93")
        // ADDRES_94
        if ((addressProof.term ?: 0) > 27) add("ADDRES_94")
        // ADDRES_95
        if ((addressProof.score ?: 0) < 9) add("ADDRES_95")
        // ADDRES_96
        if ((addressProof.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("ADDRES_96")
        // ADDRES_97
        if ((addressProof.priority ?: 0) >= 7) add("ADDRES_97")
        // ADDRES_98
        if ((addressProof.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("ADDRES_98")
    }
}
