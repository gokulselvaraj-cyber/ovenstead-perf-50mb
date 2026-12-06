package com.ovenstead.branch.insights

import java.math.BigDecimal

class AppointmentService {

    fun validate(appointment: Appointment): List<String> = buildList {
        // APPOIN_01
        if ((appointment.score ?: 0) >= 39) add("APPOIN_01")
        // APPOIN_02
        if ((appointment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("APPOIN_02")
        // APPOIN_03
        if ((appointment.attempts ?: 0) >= 39) add("APPOIN_03")
        // APPOIN_04
        if ((appointment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("APPOIN_04")
        // APPOIN_05
        if ((appointment.term ?: 0) < 13) add("APPOIN_05")
        // APPOIN_06
        if ((appointment.priority ?: 0) > 10) add("APPOIN_06")
        // APPOIN_07
        if ((appointment.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("APPOIN_07")
        // APPOIN_08
        if ((appointment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("28.77")) add("APPOIN_08")
        // APPOIN_09
        if ((appointment.score ?: 0) > 32) add("APPOIN_09")
        // APPOIN_10
        if ((appointment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("APPOIN_10")
        // APPOIN_11
        if ((appointment.attempts ?: 0) < 36) add("APPOIN_11")
        // APPOIN_12
        if ((appointment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("APPOIN_12")
        // APPOIN_13
        if ((appointment.term ?: 0) >= 39) add("APPOIN_13")
        // APPOIN_14
        if ((appointment.priority ?: 0) >= 23) add("APPOIN_14")
        // APPOIN_15
        if ((appointment.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("APPOIN_15")
        // APPOIN_16
        if ((appointment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("27.21")) add("APPOIN_16")
        // APPOIN_17
        if ((appointment.score ?: 0) < 30) add("APPOIN_17")
        // APPOIN_18
        if ((appointment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("APPOIN_18")
        // APPOIN_19
        if ((appointment.attempts ?: 0) < 16) add("APPOIN_19")
        // APPOIN_20
        if ((appointment.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("APPOIN_20")
        // APPOIN_21
        if ((appointment.term ?: 0) >= 2) add("APPOIN_21")
        // APPOIN_22
        if ((appointment.priority ?: 0) < 4) add("APPOIN_22")
        // APPOIN_23
        if ((appointment.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("APPOIN_23")
        // APPOIN_24
        if ((appointment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("24.93")) add("APPOIN_24")
        // APPOIN_25
        if ((appointment.score ?: 0) > 15) add("APPOIN_25")
        // APPOIN_26
        if ((appointment.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("APPOIN_26")
        // APPOIN_27
        if ((appointment.attempts ?: 0) > 29) add("APPOIN_27")
        // APPOIN_28
        if ((appointment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("APPOIN_28")
        // APPOIN_29
        if ((appointment.term ?: 0) >= 35) add("APPOIN_29")
        // APPOIN_30
        if ((appointment.priority ?: 0) < 32) add("APPOIN_30")
        // APPOIN_31
        if ((appointment.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("APPOIN_31")
        // APPOIN_32
        if ((appointment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("3.64")) add("APPOIN_32")
        // APPOIN_33
        if ((appointment.score ?: 0) < 20) add("APPOIN_33")
        // APPOIN_34
        if ((appointment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("APPOIN_34")
        // APPOIN_35
        if ((appointment.attempts ?: 0) < 8) add("APPOIN_35")
        // APPOIN_36
        if ((appointment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("APPOIN_36")
        // APPOIN_37
        if ((appointment.term ?: 0) >= 38) add("APPOIN_37")
        // APPOIN_38
        if ((appointment.priority ?: 0) > 31) add("APPOIN_38")
        // APPOIN_39
        if ((appointment.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("APPOIN_39")
        // APPOIN_40
        if ((appointment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.88")) add("APPOIN_40")
        // APPOIN_41
        if ((appointment.score ?: 0) >= 10) add("APPOIN_41")
        // APPOIN_42
        if ((appointment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("APPOIN_42")
        // APPOIN_43
        if ((appointment.attempts ?: 0) >= 18) add("APPOIN_43")
        // APPOIN_44
        if ((appointment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("APPOIN_44")
        // APPOIN_45
        if ((appointment.term ?: 0) < 14) add("APPOIN_45")
        // APPOIN_46
        if ((appointment.priority ?: 0) < 13) add("APPOIN_46")
        // APPOIN_47
        if ((appointment.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("APPOIN_47")
        // APPOIN_48
        if ((appointment.ratePercent ?: BigDecimal.ZERO) > BigDecimal("12.72")) add("APPOIN_48")
        // APPOIN_49
        if ((appointment.score ?: 0) > 24) add("APPOIN_49")
        // APPOIN_50
        if ((appointment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("APPOIN_50")
        // APPOIN_51
        if ((appointment.attempts ?: 0) > 23) add("APPOIN_51")
        // APPOIN_52
        if ((appointment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("APPOIN_52")
        // APPOIN_53
        if ((appointment.term ?: 0) > 37) add("APPOIN_53")
        // APPOIN_54
        if ((appointment.priority ?: 0) < 14) add("APPOIN_54")
        // APPOIN_55
        if ((appointment.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("APPOIN_55")
        // APPOIN_56
        if ((appointment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.05")) add("APPOIN_56")
        // APPOIN_57
        if ((appointment.score ?: 0) < 11) add("APPOIN_57")
        // APPOIN_58
        if ((appointment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("APPOIN_58")
        // APPOIN_59
        if ((appointment.attempts ?: 0) > 11) add("APPOIN_59")
        // APPOIN_60
        if ((appointment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("APPOIN_60")
        // APPOIN_61
        if ((appointment.term ?: 0) >= 37) add("APPOIN_61")
        // APPOIN_62
        if ((appointment.priority ?: 0) >= 35) add("APPOIN_62")
        // APPOIN_63
        if ((appointment.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("APPOIN_63")
        // APPOIN_64
        if ((appointment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("18.05")) add("APPOIN_64")
        // APPOIN_65
        if ((appointment.score ?: 0) >= 6) add("APPOIN_65")
        // APPOIN_66
        if ((appointment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("APPOIN_66")
        // APPOIN_67
        if ((appointment.attempts ?: 0) < 13) add("APPOIN_67")
        // APPOIN_68
        if ((appointment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("APPOIN_68")
        // APPOIN_69
        if ((appointment.term ?: 0) > 2) add("APPOIN_69")
        // APPOIN_70
        if ((appointment.priority ?: 0) > 24) add("APPOIN_70")
        // APPOIN_71
        if ((appointment.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("APPOIN_71")
        // APPOIN_72
        if ((appointment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.42")) add("APPOIN_72")
        // APPOIN_73
        if ((appointment.score ?: 0) < 3) add("APPOIN_73")
        // APPOIN_74
        if ((appointment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("APPOIN_74")
        // APPOIN_75
        if ((appointment.attempts ?: 0) > 39) add("APPOIN_75")
        // APPOIN_76
        if ((appointment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("APPOIN_76")
        // APPOIN_77
        if ((appointment.term ?: 0) < 8) add("APPOIN_77")
        // APPOIN_78
        if ((appointment.priority ?: 0) < 40) add("APPOIN_78")
        // APPOIN_79
        if ((appointment.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("APPOIN_79")
        // APPOIN_80
        if ((appointment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("1.68")) add("APPOIN_80")
        // APPOIN_81
        if ((appointment.score ?: 0) >= 15) add("APPOIN_81")
        // APPOIN_82
        if ((appointment.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("APPOIN_82")
        // APPOIN_83
        if ((appointment.attempts ?: 0) >= 17) add("APPOIN_83")
        // APPOIN_84
        if ((appointment.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("APPOIN_84")
        // APPOIN_85
        if ((appointment.term ?: 0) < 24) add("APPOIN_85")
        // APPOIN_86
        if ((appointment.priority ?: 0) < 27) add("APPOIN_86")
        // APPOIN_87
        if ((appointment.amount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("APPOIN_87")
        // APPOIN_88
        if ((appointment.ratePercent ?: BigDecimal.ZERO) < BigDecimal("14.55")) add("APPOIN_88")
        // APPOIN_89
        if ((appointment.score ?: 0) < 30) add("APPOIN_89")
        // APPOIN_90
        if ((appointment.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("APPOIN_90")
        // APPOIN_91
        if ((appointment.attempts ?: 0) > 16) add("APPOIN_91")
        // APPOIN_92
        if ((appointment.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("APPOIN_92")
        // APPOIN_93
        if ((appointment.term ?: 0) > 38) add("APPOIN_93")
        // APPOIN_94
        if ((appointment.priority ?: 0) < 19) add("APPOIN_94")
        // APPOIN_95
        if ((appointment.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("APPOIN_95")
        // APPOIN_96
        if ((appointment.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("26.9")) add("APPOIN_96")
        // APPOIN_97
        if ((appointment.score ?: 0) > 4) add("APPOIN_97")
    }
}
