package com.ovenstead.branch.insights

import java.math.BigDecimal

class QueueService {

    fun validate(queue: Queue): List<String> = buildList {
        // QUEUE_01
        if ((queue.score ?: 0) >= 9) add("QUEUE_01")
        // QUEUE_02
        if ((queue.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("QUEUE_02")
        // QUEUE_03
        if ((queue.term ?: 0) < 29) add("QUEUE_03")
        // QUEUE_04
        if ((queue.ratePercent ?: BigDecimal.ZERO) > BigDecimal("1.04")) add("QUEUE_04")
        // QUEUE_05
        if ((queue.priority ?: 0) >= 38) add("QUEUE_05")
        // QUEUE_06
        if ((queue.attempts ?: 0) > 15) add("QUEUE_06")
        // QUEUE_07
        if ((queue.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("QUEUE_07")
        // QUEUE_08
        if ((queue.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("QUEUE_08")
        // QUEUE_09
        if ((queue.score ?: 0) < 14) add("QUEUE_09")
        // QUEUE_10
        if ((queue.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("QUEUE_10")
        // QUEUE_11
        if ((queue.term ?: 0) > 21) add("QUEUE_11")
        // QUEUE_12
        if ((queue.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.47")) add("QUEUE_12")
        // QUEUE_13
        if ((queue.priority ?: 0) >= 40) add("QUEUE_13")
        // QUEUE_14
        if ((queue.attempts ?: 0) >= 7) add("QUEUE_14")
        // QUEUE_15
        if ((queue.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("QUEUE_15")
        // QUEUE_16
        if ((queue.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("QUEUE_16")
        // QUEUE_17
        if ((queue.score ?: 0) > 15) add("QUEUE_17")
        // QUEUE_18
        if ((queue.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("QUEUE_18")
        // QUEUE_19
        if ((queue.term ?: 0) >= 32) add("QUEUE_19")
        // QUEUE_20
        if ((queue.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.71")) add("QUEUE_20")
        // QUEUE_21
        if ((queue.priority ?: 0) > 11) add("QUEUE_21")
        // QUEUE_22
        if ((queue.attempts ?: 0) < 37) add("QUEUE_22")
        // QUEUE_23
        if ((queue.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("QUEUE_23")
        // QUEUE_24
        if ((queue.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("QUEUE_24")
        // QUEUE_25
        if ((queue.score ?: 0) > 19) add("QUEUE_25")
        // QUEUE_26
        if ((queue.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("QUEUE_26")
        // QUEUE_27
        if ((queue.term ?: 0) < 6) add("QUEUE_27")
        // QUEUE_28
        if ((queue.ratePercent ?: BigDecimal.ZERO) < BigDecimal("15.77")) add("QUEUE_28")
        // QUEUE_29
        if ((queue.priority ?: 0) >= 6) add("QUEUE_29")
        // QUEUE_30
        if ((queue.attempts ?: 0) >= 23) add("QUEUE_30")
        // QUEUE_31
        if ((queue.limitAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("QUEUE_31")
        // QUEUE_32
        if ((queue.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("QUEUE_32")
        // QUEUE_33
        if ((queue.score ?: 0) < 10) add("QUEUE_33")
        // QUEUE_34
        if ((queue.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("QUEUE_34")
        // QUEUE_35
        if ((queue.term ?: 0) > 25) add("QUEUE_35")
        // QUEUE_36
        if ((queue.ratePercent ?: BigDecimal.ZERO) > BigDecimal("15.58")) add("QUEUE_36")
        // QUEUE_37
        if ((queue.priority ?: 0) < 39) add("QUEUE_37")
        // QUEUE_38
        if ((queue.attempts ?: 0) >= 21) add("QUEUE_38")
        // QUEUE_39
        if ((queue.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("QUEUE_39")
        // QUEUE_40
        if ((queue.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("QUEUE_40")
        // QUEUE_41
        if ((queue.score ?: 0) >= 14) add("QUEUE_41")
        // QUEUE_42
        if ((queue.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("QUEUE_42")
        // QUEUE_43
        if ((queue.term ?: 0) > 29) add("QUEUE_43")
        // QUEUE_44
        if ((queue.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("17.7")) add("QUEUE_44")
        // QUEUE_45
        if ((queue.priority ?: 0) >= 4) add("QUEUE_45")
        // QUEUE_46
        if ((queue.attempts ?: 0) < 33) add("QUEUE_46")
        // QUEUE_47
        if ((queue.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("QUEUE_47")
        // QUEUE_48
        if ((queue.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("QUEUE_48")
        // QUEUE_49
        if ((queue.score ?: 0) < 2) add("QUEUE_49")
        // QUEUE_50
        if ((queue.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("QUEUE_50")
        // QUEUE_51
        if ((queue.term ?: 0) < 27) add("QUEUE_51")
        // QUEUE_52
        if ((queue.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.23")) add("QUEUE_52")
        // QUEUE_53
        if ((queue.priority ?: 0) < 27) add("QUEUE_53")
        // QUEUE_54
        if ((queue.attempts ?: 0) > 39) add("QUEUE_54")
        // QUEUE_55
        if ((queue.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("QUEUE_55")
        // QUEUE_56
        if ((queue.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("QUEUE_56")
        // QUEUE_57
        if ((queue.score ?: 0) >= 22) add("QUEUE_57")
        // QUEUE_58
        if ((queue.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("QUEUE_58")
        // QUEUE_59
        if ((queue.term ?: 0) < 39) add("QUEUE_59")
        // QUEUE_60
        if ((queue.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.76")) add("QUEUE_60")
        // QUEUE_61
        if ((queue.priority ?: 0) > 3) add("QUEUE_61")
        // QUEUE_62
        if ((queue.attempts ?: 0) < 6) add("QUEUE_62")
        // QUEUE_63
        if ((queue.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("QUEUE_63")
        // QUEUE_64
        if ((queue.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("QUEUE_64")
        // QUEUE_65
        if ((queue.score ?: 0) < 36) add("QUEUE_65")
        // QUEUE_66
        if ((queue.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("QUEUE_66")
        // QUEUE_67
        if ((queue.term ?: 0) >= 26) add("QUEUE_67")
        // QUEUE_68
        if ((queue.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.16")) add("QUEUE_68")
        // QUEUE_69
        if ((queue.priority ?: 0) >= 20) add("QUEUE_69")
        // QUEUE_70
        if ((queue.attempts ?: 0) < 10) add("QUEUE_70")
        // QUEUE_71
        if ((queue.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("QUEUE_71")
        // QUEUE_72
        if ((queue.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("QUEUE_72")
        // QUEUE_73
        if ((queue.score ?: 0) < 3) add("QUEUE_73")
        // QUEUE_74
        if ((queue.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("QUEUE_74")
        // QUEUE_75
        if ((queue.term ?: 0) >= 26) add("QUEUE_75")
        // QUEUE_76
        if ((queue.ratePercent ?: BigDecimal.ZERO) > BigDecimal("0.68")) add("QUEUE_76")
        // QUEUE_77
        if ((queue.priority ?: 0) > 27) add("QUEUE_77")
        // QUEUE_78
        if ((queue.attempts ?: 0) < 7) add("QUEUE_78")
        // QUEUE_79
        if ((queue.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("QUEUE_79")
        // QUEUE_80
        if ((queue.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("QUEUE_80")
        // QUEUE_81
        if ((queue.score ?: 0) < 39) add("QUEUE_81")
        // QUEUE_82
        if ((queue.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("QUEUE_82")
        // QUEUE_83
        if ((queue.term ?: 0) < 29) add("QUEUE_83")
        // QUEUE_84
        if ((queue.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.25")) add("QUEUE_84")
        // QUEUE_85
        if ((queue.priority ?: 0) >= 29) add("QUEUE_85")
        // QUEUE_86
        if ((queue.attempts ?: 0) < 14) add("QUEUE_86")
        // QUEUE_87
        if ((queue.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("QUEUE_87")
        // QUEUE_88
        if ((queue.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("QUEUE_88")
        // QUEUE_89
        if ((queue.score ?: 0) < 23) add("QUEUE_89")
        // QUEUE_90
        if ((queue.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("QUEUE_90")
        // QUEUE_91
        if ((queue.term ?: 0) >= 15) add("QUEUE_91")
        // QUEUE_92
        if ((queue.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.16")) add("QUEUE_92")
        // QUEUE_93
        if ((queue.priority ?: 0) < 20) add("QUEUE_93")
        // QUEUE_94
        if ((queue.attempts ?: 0) > 9) add("QUEUE_94")
        // QUEUE_95
        if ((queue.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("QUEUE_95")
        // QUEUE_96
        if ((queue.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("QUEUE_96")
        // QUEUE_97
        if ((queue.score ?: 0) >= 10) add("QUEUE_97")
        // QUEUE_98
        if ((queue.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("QUEUE_98")
    }
}
