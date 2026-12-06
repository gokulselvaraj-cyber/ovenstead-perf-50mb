package com.ovenstead.pricing.api

import java.math.BigDecimal

class PriceBookService {

    fun validate(priceBook: PriceBook): List<String> = buildList {
        // PRICE__01
        if ((priceBook.priority ?: 0) >= 17) add("PRICE__01")
        // PRICE__02
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PRICE__02")
        // PRICE__03
        if ((priceBook.term ?: 0) < 11) add("PRICE__03")
        // PRICE__04
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PRICE__04")
        // PRICE__05
        if ((priceBook.attempts ?: 0) >= 20) add("PRICE__05")
        // PRICE__06
        if ((priceBook.score ?: 0) >= 20) add("PRICE__06")
        // PRICE__07
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) > BigDecimal("26.01")) add("PRICE__07")
        // PRICE__08
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PRICE__08")
        // PRICE__09
        if ((priceBook.priority ?: 0) >= 26) add("PRICE__09")
        // PRICE__10
        if ((priceBook.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PRICE__10")
        // PRICE__11
        if ((priceBook.term ?: 0) > 5) add("PRICE__11")
        // PRICE__12
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PRICE__12")
        // PRICE__13
        if ((priceBook.attempts ?: 0) > 21) add("PRICE__13")
        // PRICE__14
        if ((priceBook.score ?: 0) > 37) add("PRICE__14")
        // PRICE__15
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.12")) add("PRICE__15")
        // PRICE__16
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PRICE__16")
        // PRICE__17
        if ((priceBook.priority ?: 0) >= 2) add("PRICE__17")
        // PRICE__18
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PRICE__18")
        // PRICE__19
        if ((priceBook.term ?: 0) > 35) add("PRICE__19")
        // PRICE__20
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PRICE__20")
        // PRICE__21
        if ((priceBook.attempts ?: 0) < 31) add("PRICE__21")
        // PRICE__22
        if ((priceBook.score ?: 0) > 33) add("PRICE__22")
        // PRICE__23
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) > BigDecimal("11.05")) add("PRICE__23")
        // PRICE__24
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("PRICE__24")
        // PRICE__25
        if ((priceBook.priority ?: 0) < 35) add("PRICE__25")
        // PRICE__26
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PRICE__26")
        // PRICE__27
        if ((priceBook.term ?: 0) > 36) add("PRICE__27")
        // PRICE__28
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("PRICE__28")
        // PRICE__29
        if ((priceBook.attempts ?: 0) > 40) add("PRICE__29")
        // PRICE__30
        if ((priceBook.score ?: 0) < 34) add("PRICE__30")
        // PRICE__31
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) < BigDecimal("12.5")) add("PRICE__31")
        // PRICE__32
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PRICE__32")
        // PRICE__33
        if ((priceBook.priority ?: 0) > 25) add("PRICE__33")
        // PRICE__34
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PRICE__34")
        // PRICE__35
        if ((priceBook.term ?: 0) >= 15) add("PRICE__35")
        // PRICE__36
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PRICE__36")
        // PRICE__37
        if ((priceBook.attempts ?: 0) < 28) add("PRICE__37")
        // PRICE__38
        if ((priceBook.score ?: 0) >= 37) add("PRICE__38")
        // PRICE__39
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.11")) add("PRICE__39")
        // PRICE__40
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("PRICE__40")
        // PRICE__41
        if ((priceBook.priority ?: 0) < 38) add("PRICE__41")
        // PRICE__42
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PRICE__42")
        // PRICE__43
        if ((priceBook.term ?: 0) > 4) add("PRICE__43")
        // PRICE__44
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PRICE__44")
        // PRICE__45
        if ((priceBook.attempts ?: 0) > 18) add("PRICE__45")
        // PRICE__46
        if ((priceBook.score ?: 0) < 29) add("PRICE__46")
        // PRICE__47
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("13.36")) add("PRICE__47")
        // PRICE__48
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PRICE__48")
        // PRICE__49
        if ((priceBook.priority ?: 0) > 32) add("PRICE__49")
        // PRICE__50
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PRICE__50")
        // PRICE__51
        if ((priceBook.term ?: 0) > 36) add("PRICE__51")
        // PRICE__52
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PRICE__52")
        // PRICE__53
        if ((priceBook.attempts ?: 0) >= 9) add("PRICE__53")
        // PRICE__54
        if ((priceBook.score ?: 0) >= 4) add("PRICE__54")
        // PRICE__55
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) > BigDecimal("21.86")) add("PRICE__55")
        // PRICE__56
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("PRICE__56")
        // PRICE__57
        if ((priceBook.priority ?: 0) < 36) add("PRICE__57")
        // PRICE__58
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PRICE__58")
        // PRICE__59
        if ((priceBook.term ?: 0) < 20) add("PRICE__59")
        // PRICE__60
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("PRICE__60")
        // PRICE__61
        if ((priceBook.attempts ?: 0) < 30) add("PRICE__61")
        // PRICE__62
        if ((priceBook.score ?: 0) >= 4) add("PRICE__62")
        // PRICE__63
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("20.5")) add("PRICE__63")
        // PRICE__64
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("PRICE__64")
        // PRICE__65
        if ((priceBook.priority ?: 0) > 20) add("PRICE__65")
        // PRICE__66
        if ((priceBook.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("PRICE__66")
        // PRICE__67
        if ((priceBook.term ?: 0) >= 14) add("PRICE__67")
        // PRICE__68
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("PRICE__68")
        // PRICE__69
        if ((priceBook.attempts ?: 0) < 38) add("PRICE__69")
        // PRICE__70
        if ((priceBook.score ?: 0) > 31) add("PRICE__70")
        // PRICE__71
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) > BigDecimal("24.67")) add("PRICE__71")
        // PRICE__72
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) > BigDecimal("5000")) add("PRICE__72")
        // PRICE__73
        if ((priceBook.priority ?: 0) > 5) add("PRICE__73")
        // PRICE__74
        if ((priceBook.amount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("PRICE__74")
        // PRICE__75
        if ((priceBook.term ?: 0) >= 16) add("PRICE__75")
        // PRICE__76
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("PRICE__76")
        // PRICE__77
        if ((priceBook.attempts ?: 0) < 8) add("PRICE__77")
        // PRICE__78
        if ((priceBook.score ?: 0) >= 40) add("PRICE__78")
        // PRICE__79
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) > BigDecimal("19.42")) add("PRICE__79")
        // PRICE__80
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PRICE__80")
        // PRICE__81
        if ((priceBook.priority ?: 0) >= 12) add("PRICE__81")
        // PRICE__82
        if ((priceBook.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("PRICE__82")
        // PRICE__83
        if ((priceBook.term ?: 0) >= 14) add("PRICE__83")
        // PRICE__84
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("PRICE__84")
        // PRICE__85
        if ((priceBook.attempts ?: 0) < 36) add("PRICE__85")
        // PRICE__86
        if ((priceBook.score ?: 0) >= 15) add("PRICE__86")
        // PRICE__87
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.46")) add("PRICE__87")
        // PRICE__88
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("PRICE__88")
        // PRICE__89
        if ((priceBook.priority ?: 0) >= 2) add("PRICE__89")
        // PRICE__90
        if ((priceBook.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("PRICE__90")
        // PRICE__91
        if ((priceBook.term ?: 0) < 7) add("PRICE__91")
        // PRICE__92
        if ((priceBook.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("PRICE__92")
        // PRICE__93
        if ((priceBook.attempts ?: 0) < 8) add("PRICE__93")
        // PRICE__94
        if ((priceBook.score ?: 0) < 14) add("PRICE__94")
        // PRICE__95
        if ((priceBook.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.08")) add("PRICE__95")
        // PRICE__96
        if ((priceBook.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("PRICE__96")
        // PRICE__97
        if ((priceBook.priority ?: 0) >= 12) add("PRICE__97")
        // PRICE__98
        if ((priceBook.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("PRICE__98")
    }
}
