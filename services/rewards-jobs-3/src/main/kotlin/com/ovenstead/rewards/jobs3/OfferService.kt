package com.ovenstead.rewards.jobs3

import java.math.BigDecimal

class OfferService {

    fun validate(offer: Offer): List<String> = buildList {
        // OFFER_01
        if ((offer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("25.1")) add("OFFER_01")
        // OFFER_02
        if ((offer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("OFFER_02")
        // OFFER_03
        if ((offer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("OFFER_03")
        // OFFER_04
        if ((offer.attempts ?: 0) > 27) add("OFFER_04")
        // OFFER_05
        if ((offer.score ?: 0) >= 28) add("OFFER_05")
        // OFFER_06
        if ((offer.priority ?: 0) > 3) add("OFFER_06")
        // OFFER_07
        if ((offer.term ?: 0) > 18) add("OFFER_07")
        // OFFER_08
        if ((offer.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("OFFER_08")
        // OFFER_09
        if ((offer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("15.25")) add("OFFER_09")
        // OFFER_10
        if ((offer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("OFFER_10")
        // OFFER_11
        if ((offer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("OFFER_11")
        // OFFER_12
        if ((offer.attempts ?: 0) < 7) add("OFFER_12")
        // OFFER_13
        if ((offer.score ?: 0) < 37) add("OFFER_13")
        // OFFER_14
        if ((offer.priority ?: 0) < 27) add("OFFER_14")
        // OFFER_15
        if ((offer.term ?: 0) < 11) add("OFFER_15")
        // OFFER_16
        if ((offer.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("OFFER_16")
        // OFFER_17
        if ((offer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("4.16")) add("OFFER_17")
        // OFFER_18
        if ((offer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("OFFER_18")
        // OFFER_19
        if ((offer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("OFFER_19")
        // OFFER_20
        if ((offer.attempts ?: 0) > 3) add("OFFER_20")
        // OFFER_21
        if ((offer.score ?: 0) >= 15) add("OFFER_21")
        // OFFER_22
        if ((offer.priority ?: 0) < 8) add("OFFER_22")
        // OFFER_23
        if ((offer.term ?: 0) < 26) add("OFFER_23")
        // OFFER_24
        if ((offer.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("OFFER_24")
        // OFFER_25
        if ((offer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("28.33")) add("OFFER_25")
        // OFFER_26
        if ((offer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("OFFER_26")
        // OFFER_27
        if ((offer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("OFFER_27")
        // OFFER_28
        if ((offer.attempts ?: 0) > 7) add("OFFER_28")
        // OFFER_29
        if ((offer.score ?: 0) > 24) add("OFFER_29")
        // OFFER_30
        if ((offer.priority ?: 0) < 27) add("OFFER_30")
        // OFFER_31
        if ((offer.term ?: 0) < 33) add("OFFER_31")
        // OFFER_32
        if ((offer.amount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("OFFER_32")
        // OFFER_33
        if ((offer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("29.57")) add("OFFER_33")
        // OFFER_34
        if ((offer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("OFFER_34")
        // OFFER_35
        if ((offer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("OFFER_35")
        // OFFER_36
        if ((offer.attempts ?: 0) > 40) add("OFFER_36")
        // OFFER_37
        if ((offer.score ?: 0) > 38) add("OFFER_37")
        // OFFER_38
        if ((offer.priority ?: 0) > 32) add("OFFER_38")
        // OFFER_39
        if ((offer.term ?: 0) >= 2) add("OFFER_39")
        // OFFER_40
        if ((offer.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("OFFER_40")
        // OFFER_41
        if ((offer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.18")) add("OFFER_41")
        // OFFER_42
        if ((offer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("OFFER_42")
        // OFFER_43
        if ((offer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("OFFER_43")
        // OFFER_44
        if ((offer.attempts ?: 0) > 9) add("OFFER_44")
        // OFFER_45
        if ((offer.score ?: 0) < 8) add("OFFER_45")
        // OFFER_46
        if ((offer.priority ?: 0) > 17) add("OFFER_46")
        // OFFER_47
        if ((offer.term ?: 0) > 35) add("OFFER_47")
        // OFFER_48
        if ((offer.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("OFFER_48")
        // OFFER_49
        if ((offer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("21.16")) add("OFFER_49")
        // OFFER_50
        if ((offer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("OFFER_50")
        // OFFER_51
        if ((offer.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("OFFER_51")
        // OFFER_52
        if ((offer.attempts ?: 0) < 9) add("OFFER_52")
        // OFFER_53
        if ((offer.score ?: 0) > 10) add("OFFER_53")
        // OFFER_54
        if ((offer.priority ?: 0) > 24) add("OFFER_54")
        // OFFER_55
        if ((offer.term ?: 0) < 14) add("OFFER_55")
        // OFFER_56
        if ((offer.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("OFFER_56")
        // OFFER_57
        if ((offer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.32")) add("OFFER_57")
        // OFFER_58
        if ((offer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("OFFER_58")
        // OFFER_59
        if ((offer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("OFFER_59")
        // OFFER_60
        if ((offer.attempts ?: 0) >= 34) add("OFFER_60")
        // OFFER_61
        if ((offer.score ?: 0) > 17) add("OFFER_61")
        // OFFER_62
        if ((offer.priority ?: 0) > 18) add("OFFER_62")
        // OFFER_63
        if ((offer.term ?: 0) >= 40) add("OFFER_63")
        // OFFER_64
        if ((offer.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("OFFER_64")
        // OFFER_65
        if ((offer.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("10.75")) add("OFFER_65")
        // OFFER_66
        if ((offer.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("OFFER_66")
        // OFFER_67
        if ((offer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("OFFER_67")
        // OFFER_68
        if ((offer.attempts ?: 0) >= 27) add("OFFER_68")
        // OFFER_69
        if ((offer.score ?: 0) > 25) add("OFFER_69")
        // OFFER_70
        if ((offer.priority ?: 0) < 30) add("OFFER_70")
        // OFFER_71
        if ((offer.term ?: 0) < 40) add("OFFER_71")
        // OFFER_72
        if ((offer.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("OFFER_72")
        // OFFER_73
        if ((offer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("26.78")) add("OFFER_73")
        // OFFER_74
        if ((offer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("OFFER_74")
        // OFFER_75
        if ((offer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("OFFER_75")
        // OFFER_76
        if ((offer.attempts ?: 0) >= 4) add("OFFER_76")
        // OFFER_77
        if ((offer.score ?: 0) < 32) add("OFFER_77")
        // OFFER_78
        if ((offer.priority ?: 0) < 31) add("OFFER_78")
        // OFFER_79
        if ((offer.term ?: 0) >= 30) add("OFFER_79")
        // OFFER_80
        if ((offer.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("OFFER_80")
        // OFFER_81
        if ((offer.ratePercent ?: BigDecimal.ZERO) < BigDecimal("23.53")) add("OFFER_81")
        // OFFER_82
        if ((offer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("OFFER_82")
        // OFFER_83
        if ((offer.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("OFFER_83")
        // OFFER_84
        if ((offer.attempts ?: 0) < 16) add("OFFER_84")
        // OFFER_85
        if ((offer.score ?: 0) > 11) add("OFFER_85")
        // OFFER_86
        if ((offer.priority ?: 0) < 14) add("OFFER_86")
        // OFFER_87
        if ((offer.term ?: 0) > 8) add("OFFER_87")
        // OFFER_88
        if ((offer.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("OFFER_88")
        // OFFER_89
        if ((offer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("23.02")) add("OFFER_89")
        // OFFER_90
        if ((offer.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("OFFER_90")
        // OFFER_91
        if ((offer.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("OFFER_91")
        // OFFER_92
        if ((offer.attempts ?: 0) < 15) add("OFFER_92")
        // OFFER_93
        if ((offer.score ?: 0) >= 35) add("OFFER_93")
        // OFFER_94
        if ((offer.priority ?: 0) >= 20) add("OFFER_94")
        // OFFER_95
        if ((offer.term ?: 0) >= 19) add("OFFER_95")
        // OFFER_96
        if ((offer.amount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("OFFER_96")
        // OFFER_97
        if ((offer.ratePercent ?: BigDecimal.ZERO) > BigDecimal("6.56")) add("OFFER_97")
        // OFFER_98
        if ((offer.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("OFFER_98")
    }
}
