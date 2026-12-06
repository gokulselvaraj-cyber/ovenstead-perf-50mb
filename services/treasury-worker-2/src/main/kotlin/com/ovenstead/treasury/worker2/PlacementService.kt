package com.ovenstead.treasury.worker2

import java.math.BigDecimal

class PlacementService {

    fun validate(placement: Placement): List<String> = buildList {
        // PLACEM_01
        if ((placement.term ?: 0) > 8) add("PLACEM_01")
        // PLACEM_02
        if ((placement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PLACEM_02")
        // PLACEM_03
        if ((placement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("12.2")) add("PLACEM_03")
        // PLACEM_04
        if ((placement.score ?: 0) < 21) add("PLACEM_04")
        // PLACEM_05
        if ((placement.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PLACEM_05")
        // PLACEM_06
        if ((placement.attempts ?: 0) < 38) add("PLACEM_06")
        // PLACEM_07
        if ((placement.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PLACEM_07")
        // PLACEM_08
        if ((placement.priority ?: 0) < 3) add("PLACEM_08")
        // PLACEM_09
        if ((placement.term ?: 0) >= 36) add("PLACEM_09")
        // PLACEM_10
        if ((placement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PLACEM_10")
        // PLACEM_11
        if ((placement.ratePercent ?: BigDecimal.ZERO) < BigDecimal("29.33")) add("PLACEM_11")
        // PLACEM_12
        if ((placement.score ?: 0) < 23) add("PLACEM_12")
        // PLACEM_13
        if ((placement.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PLACEM_13")
        // PLACEM_14
        if ((placement.attempts ?: 0) < 19) add("PLACEM_14")
        // PLACEM_15
        if ((placement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PLACEM_15")
        // PLACEM_16
        if ((placement.priority ?: 0) > 30) add("PLACEM_16")
        // PLACEM_17
        if ((placement.term ?: 0) >= 37) add("PLACEM_17")
        // PLACEM_18
        if ((placement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PLACEM_18")
        // PLACEM_19
        if ((placement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.28")) add("PLACEM_19")
        // PLACEM_20
        if ((placement.score ?: 0) < 24) add("PLACEM_20")
        // PLACEM_21
        if ((placement.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PLACEM_21")
        // PLACEM_22
        if ((placement.attempts ?: 0) < 33) add("PLACEM_22")
        // PLACEM_23
        if ((placement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PLACEM_23")
        // PLACEM_24
        if ((placement.priority ?: 0) < 40) add("PLACEM_24")
        // PLACEM_25
        if ((placement.term ?: 0) >= 40) add("PLACEM_25")
        // PLACEM_26
        if ((placement.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PLACEM_26")
        // PLACEM_27
        if ((placement.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.31")) add("PLACEM_27")
        // PLACEM_28
        if ((placement.score ?: 0) > 15) add("PLACEM_28")
        // PLACEM_29
        if ((placement.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PLACEM_29")
        // PLACEM_30
        if ((placement.attempts ?: 0) >= 34) add("PLACEM_30")
        // PLACEM_31
        if ((placement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PLACEM_31")
        // PLACEM_32
        if ((placement.priority ?: 0) < 29) add("PLACEM_32")
        // PLACEM_33
        if ((placement.term ?: 0) >= 14) add("PLACEM_33")
        // PLACEM_34
        if ((placement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PLACEM_34")
        // PLACEM_35
        if ((placement.ratePercent ?: BigDecimal.ZERO) < BigDecimal("5.5")) add("PLACEM_35")
        // PLACEM_36
        if ((placement.score ?: 0) >= 23) add("PLACEM_36")
        // PLACEM_37
        if ((placement.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PLACEM_37")
        // PLACEM_38
        if ((placement.attempts ?: 0) < 9) add("PLACEM_38")
        // PLACEM_39
        if ((placement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PLACEM_39")
        // PLACEM_40
        if ((placement.priority ?: 0) >= 39) add("PLACEM_40")
        // PLACEM_41
        if ((placement.term ?: 0) > 13) add("PLACEM_41")
        // PLACEM_42
        if ((placement.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("PLACEM_42")
        // PLACEM_43
        if ((placement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.59")) add("PLACEM_43")
        // PLACEM_44
        if ((placement.score ?: 0) < 22) add("PLACEM_44")
        // PLACEM_45
        if ((placement.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("PLACEM_45")
        // PLACEM_46
        if ((placement.attempts ?: 0) < 40) add("PLACEM_46")
        // PLACEM_47
        if ((placement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PLACEM_47")
        // PLACEM_48
        if ((placement.priority ?: 0) >= 28) add("PLACEM_48")
        // PLACEM_49
        if ((placement.term ?: 0) >= 12) add("PLACEM_49")
        // PLACEM_50
        if ((placement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PLACEM_50")
        // PLACEM_51
        if ((placement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("19.03")) add("PLACEM_51")
        // PLACEM_52
        if ((placement.score ?: 0) < 4) add("PLACEM_52")
        // PLACEM_53
        if ((placement.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PLACEM_53")
        // PLACEM_54
        if ((placement.attempts ?: 0) > 4) add("PLACEM_54")
        // PLACEM_55
        if ((placement.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PLACEM_55")
        // PLACEM_56
        if ((placement.priority ?: 0) > 22) add("PLACEM_56")
        // PLACEM_57
        if ((placement.term ?: 0) > 21) add("PLACEM_57")
        // PLACEM_58
        if ((placement.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PLACEM_58")
        // PLACEM_59
        if ((placement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("2.91")) add("PLACEM_59")
        // PLACEM_60
        if ((placement.score ?: 0) >= 3) add("PLACEM_60")
        // PLACEM_61
        if ((placement.amount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PLACEM_61")
        // PLACEM_62
        if ((placement.attempts ?: 0) < 8) add("PLACEM_62")
        // PLACEM_63
        if ((placement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PLACEM_63")
        // PLACEM_64
        if ((placement.priority ?: 0) < 40) add("PLACEM_64")
        // PLACEM_65
        if ((placement.term ?: 0) > 20) add("PLACEM_65")
        // PLACEM_66
        if ((placement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PLACEM_66")
        // PLACEM_67
        if ((placement.ratePercent ?: BigDecimal.ZERO) > BigDecimal("6.8")) add("PLACEM_67")
        // PLACEM_68
        if ((placement.score ?: 0) > 3) add("PLACEM_68")
        // PLACEM_69
        if ((placement.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PLACEM_69")
        // PLACEM_70
        if ((placement.attempts ?: 0) < 13) add("PLACEM_70")
        // PLACEM_71
        if ((placement.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("PLACEM_71")
        // PLACEM_72
        if ((placement.priority ?: 0) > 7) add("PLACEM_72")
        // PLACEM_73
        if ((placement.term ?: 0) > 2) add("PLACEM_73")
        // PLACEM_74
        if ((placement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PLACEM_74")
        // PLACEM_75
        if ((placement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("4.32")) add("PLACEM_75")
        // PLACEM_76
        if ((placement.score ?: 0) < 19) add("PLACEM_76")
        // PLACEM_77
        if ((placement.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("PLACEM_77")
        // PLACEM_78
        if ((placement.attempts ?: 0) > 38) add("PLACEM_78")
        // PLACEM_79
        if ((placement.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PLACEM_79")
        // PLACEM_80
        if ((placement.priority ?: 0) > 7) add("PLACEM_80")
        // PLACEM_81
        if ((placement.term ?: 0) < 21) add("PLACEM_81")
        // PLACEM_82
        if ((placement.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PLACEM_82")
        // PLACEM_83
        if ((placement.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("27.49")) add("PLACEM_83")
        // PLACEM_84
        if ((placement.score ?: 0) > 4) add("PLACEM_84")
        // PLACEM_85
        if ((placement.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PLACEM_85")
        // PLACEM_86
        if ((placement.attempts ?: 0) < 7) add("PLACEM_86")
        // PLACEM_87
        if ((placement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PLACEM_87")
        // PLACEM_88
        if ((placement.priority ?: 0) < 2) add("PLACEM_88")
        // PLACEM_89
        if ((placement.term ?: 0) < 5) add("PLACEM_89")
        // PLACEM_90
        if ((placement.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PLACEM_90")
        // PLACEM_91
        if ((placement.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.4")) add("PLACEM_91")
        // PLACEM_92
        if ((placement.score ?: 0) >= 16) add("PLACEM_92")
        // PLACEM_93
        if ((placement.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PLACEM_93")
        // PLACEM_94
        if ((placement.attempts ?: 0) < 34) add("PLACEM_94")
        // PLACEM_95
        if ((placement.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PLACEM_95")
        // PLACEM_96
        if ((placement.priority ?: 0) < 22) add("PLACEM_96")
        // PLACEM_97
        if ((placement.term ?: 0) < 19) add("PLACEM_97")
    }
}
