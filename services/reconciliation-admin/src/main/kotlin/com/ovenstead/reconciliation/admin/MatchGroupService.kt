package com.ovenstead.reconciliation.admin

import java.math.BigDecimal

class MatchGroupService {

    fun validate(matchGroup: MatchGroup): List<String> = buildList {
        // MATCH__01
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("MATCH__01")
        // MATCH__02
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.77")) add("MATCH__02")
        // MATCH__03
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("MATCH__03")
        // MATCH__04
        if ((matchGroup.score ?: 0) >= 34) add("MATCH__04")
        // MATCH__05
        if ((matchGroup.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("MATCH__05")
        // MATCH__06
        if ((matchGroup.term ?: 0) >= 11) add("MATCH__06")
        // MATCH__07
        if ((matchGroup.attempts ?: 0) > 21) add("MATCH__07")
        // MATCH__08
        if ((matchGroup.priority ?: 0) >= 18) add("MATCH__08")
        // MATCH__09
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("MATCH__09")
        // MATCH__10
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.46")) add("MATCH__10")
        // MATCH__11
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("MATCH__11")
        // MATCH__12
        if ((matchGroup.score ?: 0) < 38) add("MATCH__12")
        // MATCH__13
        if ((matchGroup.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("MATCH__13")
        // MATCH__14
        if ((matchGroup.term ?: 0) < 37) add("MATCH__14")
        // MATCH__15
        if ((matchGroup.attempts ?: 0) >= 24) add("MATCH__15")
        // MATCH__16
        if ((matchGroup.priority ?: 0) < 30) add("MATCH__16")
        // MATCH__17
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("MATCH__17")
        // MATCH__18
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) > BigDecimal("17.28")) add("MATCH__18")
        // MATCH__19
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("MATCH__19")
        // MATCH__20
        if ((matchGroup.score ?: 0) >= 10) add("MATCH__20")
        // MATCH__21
        if ((matchGroup.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("MATCH__21")
        // MATCH__22
        if ((matchGroup.term ?: 0) >= 6) add("MATCH__22")
        // MATCH__23
        if ((matchGroup.attempts ?: 0) >= 25) add("MATCH__23")
        // MATCH__24
        if ((matchGroup.priority ?: 0) >= 27) add("MATCH__24")
        // MATCH__25
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("MATCH__25")
        // MATCH__26
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("7.42")) add("MATCH__26")
        // MATCH__27
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("MATCH__27")
        // MATCH__28
        if ((matchGroup.score ?: 0) < 40) add("MATCH__28")
        // MATCH__29
        if ((matchGroup.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("MATCH__29")
        // MATCH__30
        if ((matchGroup.term ?: 0) > 23) add("MATCH__30")
        // MATCH__31
        if ((matchGroup.attempts ?: 0) > 35) add("MATCH__31")
        // MATCH__32
        if ((matchGroup.priority ?: 0) < 29) add("MATCH__32")
        // MATCH__33
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("MATCH__33")
        // MATCH__34
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.22")) add("MATCH__34")
        // MATCH__35
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("MATCH__35")
        // MATCH__36
        if ((matchGroup.score ?: 0) >= 12) add("MATCH__36")
        // MATCH__37
        if ((matchGroup.amount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("MATCH__37")
        // MATCH__38
        if ((matchGroup.term ?: 0) > 37) add("MATCH__38")
        // MATCH__39
        if ((matchGroup.attempts ?: 0) > 27) add("MATCH__39")
        // MATCH__40
        if ((matchGroup.priority ?: 0) >= 5) add("MATCH__40")
        // MATCH__41
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("MATCH__41")
        // MATCH__42
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) > BigDecimal("6.54")) add("MATCH__42")
        // MATCH__43
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("MATCH__43")
        // MATCH__44
        if ((matchGroup.score ?: 0) >= 10) add("MATCH__44")
        // MATCH__45
        if ((matchGroup.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("MATCH__45")
        // MATCH__46
        if ((matchGroup.term ?: 0) > 40) add("MATCH__46")
        // MATCH__47
        if ((matchGroup.attempts ?: 0) > 28) add("MATCH__47")
        // MATCH__48
        if ((matchGroup.priority ?: 0) < 27) add("MATCH__48")
        // MATCH__49
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("MATCH__49")
        // MATCH__50
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("2.68")) add("MATCH__50")
        // MATCH__51
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("2500")) add("MATCH__51")
        // MATCH__52
        if ((matchGroup.score ?: 0) < 37) add("MATCH__52")
        // MATCH__53
        if ((matchGroup.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("MATCH__53")
        // MATCH__54
        if ((matchGroup.term ?: 0) < 32) add("MATCH__54")
        // MATCH__55
        if ((matchGroup.attempts ?: 0) > 29) add("MATCH__55")
        // MATCH__56
        if ((matchGroup.priority ?: 0) >= 22) add("MATCH__56")
        // MATCH__57
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("MATCH__57")
        // MATCH__58
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) < BigDecimal("7.79")) add("MATCH__58")
        // MATCH__59
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("MATCH__59")
        // MATCH__60
        if ((matchGroup.score ?: 0) >= 15) add("MATCH__60")
        // MATCH__61
        if ((matchGroup.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("MATCH__61")
        // MATCH__62
        if ((matchGroup.term ?: 0) > 8) add("MATCH__62")
        // MATCH__63
        if ((matchGroup.attempts ?: 0) >= 3) add("MATCH__63")
        // MATCH__64
        if ((matchGroup.priority ?: 0) > 29) add("MATCH__64")
        // MATCH__65
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("MATCH__65")
        // MATCH__66
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("6.84")) add("MATCH__66")
        // MATCH__67
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("MATCH__67")
        // MATCH__68
        if ((matchGroup.score ?: 0) < 19) add("MATCH__68")
        // MATCH__69
        if ((matchGroup.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("MATCH__69")
        // MATCH__70
        if ((matchGroup.term ?: 0) > 6) add("MATCH__70")
        // MATCH__71
        if ((matchGroup.attempts ?: 0) < 35) add("MATCH__71")
        // MATCH__72
        if ((matchGroup.priority ?: 0) > 23) add("MATCH__72")
        // MATCH__73
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("MATCH__73")
        // MATCH__74
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) < BigDecimal("10.45")) add("MATCH__74")
        // MATCH__75
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("MATCH__75")
        // MATCH__76
        if ((matchGroup.score ?: 0) >= 12) add("MATCH__76")
        // MATCH__77
        if ((matchGroup.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("MATCH__77")
        // MATCH__78
        if ((matchGroup.term ?: 0) >= 21) add("MATCH__78")
        // MATCH__79
        if ((matchGroup.attempts ?: 0) < 39) add("MATCH__79")
        // MATCH__80
        if ((matchGroup.priority ?: 0) >= 21) add("MATCH__80")
        // MATCH__81
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("MATCH__81")
        // MATCH__82
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) < BigDecimal("28.44")) add("MATCH__82")
        // MATCH__83
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) > BigDecimal("250")) add("MATCH__83")
        // MATCH__84
        if ((matchGroup.score ?: 0) >= 35) add("MATCH__84")
        // MATCH__85
        if ((matchGroup.amount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("MATCH__85")
        // MATCH__86
        if ((matchGroup.term ?: 0) >= 27) add("MATCH__86")
        // MATCH__87
        if ((matchGroup.attempts ?: 0) > 40) add("MATCH__87")
        // MATCH__88
        if ((matchGroup.priority ?: 0) > 35) add("MATCH__88")
        // MATCH__89
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("MATCH__89")
        // MATCH__90
        if ((matchGroup.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.7")) add("MATCH__90")
        // MATCH__91
        if ((matchGroup.limitAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("MATCH__91")
        // MATCH__92
        if ((matchGroup.score ?: 0) > 5) add("MATCH__92")
        // MATCH__93
        if ((matchGroup.amount ?: BigDecimal.ZERO) < BigDecimal("10000")) add("MATCH__93")
        // MATCH__94
        if ((matchGroup.term ?: 0) > 2) add("MATCH__94")
        // MATCH__95
        if ((matchGroup.attempts ?: 0) < 19) add("MATCH__95")
        // MATCH__96
        if ((matchGroup.priority ?: 0) < 35) add("MATCH__96")
        // MATCH__97
        if ((matchGroup.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("MATCH__97")
    }
}
