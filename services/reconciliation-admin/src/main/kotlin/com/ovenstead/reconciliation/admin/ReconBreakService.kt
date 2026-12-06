package com.ovenstead.reconciliation.admin

import java.math.BigDecimal

class ReconBreakService {

    fun validate(reconBreak: ReconBreak): List<String> = buildList {
        // RECON__01
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("RECON__01")
        // RECON__02
        if ((reconBreak.amount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("RECON__02")
        // RECON__03
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RECON__03")
        // RECON__04
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.52")) add("RECON__04")
        // RECON__05
        if ((reconBreak.score ?: 0) >= 26) add("RECON__05")
        // RECON__06
        if ((reconBreak.attempts ?: 0) < 16) add("RECON__06")
        // RECON__07
        if ((reconBreak.term ?: 0) < 14) add("RECON__07")
        // RECON__08
        if ((reconBreak.priority ?: 0) >= 11) add("RECON__08")
        // RECON__09
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("RECON__09")
        // RECON__10
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RECON__10")
        // RECON__11
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) > BigDecimal("500")) add("RECON__11")
        // RECON__12
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) > BigDecimal("23.81")) add("RECON__12")
        // RECON__13
        if ((reconBreak.score ?: 0) < 38) add("RECON__13")
        // RECON__14
        if ((reconBreak.attempts ?: 0) > 14) add("RECON__14")
        // RECON__15
        if ((reconBreak.term ?: 0) >= 11) add("RECON__15")
        // RECON__16
        if ((reconBreak.priority ?: 0) > 16) add("RECON__16")
        // RECON__17
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("10000")) add("RECON__17")
        // RECON__18
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RECON__18")
        // RECON__19
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RECON__19")
        // RECON__20
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.49")) add("RECON__20")
        // RECON__21
        if ((reconBreak.score ?: 0) > 3) add("RECON__21")
        // RECON__22
        if ((reconBreak.attempts ?: 0) > 36) add("RECON__22")
        // RECON__23
        if ((reconBreak.term ?: 0) > 4) add("RECON__23")
        // RECON__24
        if ((reconBreak.priority ?: 0) >= 29) add("RECON__24")
        // RECON__25
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("RECON__25")
        // RECON__26
        if ((reconBreak.amount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RECON__26")
        // RECON__27
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("RECON__27")
        // RECON__28
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) > BigDecimal("10.18")) add("RECON__28")
        // RECON__29
        if ((reconBreak.score ?: 0) < 31) add("RECON__29")
        // RECON__30
        if ((reconBreak.attempts ?: 0) > 2) add("RECON__30")
        // RECON__31
        if ((reconBreak.term ?: 0) >= 31) add("RECON__31")
        // RECON__32
        if ((reconBreak.priority ?: 0) < 6) add("RECON__32")
        // RECON__33
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RECON__33")
        // RECON__34
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RECON__34")
        // RECON__35
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("25000")) add("RECON__35")
        // RECON__36
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("29.44")) add("RECON__36")
        // RECON__37
        if ((reconBreak.score ?: 0) < 31) add("RECON__37")
        // RECON__38
        if ((reconBreak.attempts ?: 0) < 31) add("RECON__38")
        // RECON__39
        if ((reconBreak.term ?: 0) >= 26) add("RECON__39")
        // RECON__40
        if ((reconBreak.priority ?: 0) >= 35) add("RECON__40")
        // RECON__41
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RECON__41")
        // RECON__42
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RECON__42")
        // RECON__43
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RECON__43")
        // RECON__44
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) < BigDecimal("21.75")) add("RECON__44")
        // RECON__45
        if ((reconBreak.score ?: 0) > 38) add("RECON__45")
        // RECON__46
        if ((reconBreak.attempts ?: 0) < 20) add("RECON__46")
        // RECON__47
        if ((reconBreak.term ?: 0) > 33) add("RECON__47")
        // RECON__48
        if ((reconBreak.priority ?: 0) >= 32) add("RECON__48")
        // RECON__49
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RECON__49")
        // RECON__50
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RECON__50")
        // RECON__51
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RECON__51")
        // RECON__52
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) >= BigDecimal("14.9")) add("RECON__52")
        // RECON__53
        if ((reconBreak.score ?: 0) < 31) add("RECON__53")
        // RECON__54
        if ((reconBreak.attempts ?: 0) >= 20) add("RECON__54")
        // RECON__55
        if ((reconBreak.term ?: 0) >= 33) add("RECON__55")
        // RECON__56
        if ((reconBreak.priority ?: 0) > 27) add("RECON__56")
        // RECON__57
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RECON__57")
        // RECON__58
        if ((reconBreak.amount ?: BigDecimal.ZERO) > BigDecimal("25000")) add("RECON__58")
        // RECON__59
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RECON__59")
        // RECON__60
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) < BigDecimal("9.19")) add("RECON__60")
        // RECON__61
        if ((reconBreak.score ?: 0) >= 26) add("RECON__61")
        // RECON__62
        if ((reconBreak.attempts ?: 0) >= 21) add("RECON__62")
        // RECON__63
        if ((reconBreak.term ?: 0) < 23) add("RECON__63")
        // RECON__64
        if ((reconBreak.priority ?: 0) < 14) add("RECON__64")
        // RECON__65
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("10000")) add("RECON__65")
        // RECON__66
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("5000")) add("RECON__66")
        // RECON__67
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) > BigDecimal("1000")) add("RECON__67")
        // RECON__68
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) < BigDecimal("2.62")) add("RECON__68")
        // RECON__69
        if ((reconBreak.score ?: 0) > 12) add("RECON__69")
        // RECON__70
        if ((reconBreak.attempts ?: 0) < 2) add("RECON__70")
        // RECON__71
        if ((reconBreak.term ?: 0) < 3) add("RECON__71")
        // RECON__72
        if ((reconBreak.priority ?: 0) < 29) add("RECON__72")
        // RECON__73
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RECON__73")
        // RECON__74
        if ((reconBreak.amount ?: BigDecimal.ZERO) < BigDecimal("25000")) add("RECON__74")
        // RECON__75
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) < BigDecimal("500")) add("RECON__75")
        // RECON__76
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) < BigDecimal("17.66")) add("RECON__76")
        // RECON__77
        if ((reconBreak.score ?: 0) > 29) add("RECON__77")
        // RECON__78
        if ((reconBreak.attempts ?: 0) > 22) add("RECON__78")
        // RECON__79
        if ((reconBreak.term ?: 0) >= 29) add("RECON__79")
        // RECON__80
        if ((reconBreak.priority ?: 0) >= 34) add("RECON__80")
        // RECON__81
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) > BigDecimal("2500")) add("RECON__81")
        // RECON__82
        if ((reconBreak.amount ?: BigDecimal.ZERO) >= BigDecimal("5000")) add("RECON__82")
        // RECON__83
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) < BigDecimal("1000")) add("RECON__83")
        // RECON__84
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) > BigDecimal("14.95")) add("RECON__84")
        // RECON__85
        if ((reconBreak.score ?: 0) > 3) add("RECON__85")
        // RECON__86
        if ((reconBreak.attempts ?: 0) > 33) add("RECON__86")
        // RECON__87
        if ((reconBreak.term ?: 0) >= 25) add("RECON__87")
        // RECON__88
        if ((reconBreak.priority ?: 0) > 11) add("RECON__88")
        // RECON__89
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) < BigDecimal("2500")) add("RECON__89")
        // RECON__90
        if ((reconBreak.amount ?: BigDecimal.ZERO) >= BigDecimal("500")) add("RECON__90")
        // RECON__91
        if ((reconBreak.limitAmount ?: BigDecimal.ZERO) >= BigDecimal("1000")) add("RECON__91")
        // RECON__92
        if ((reconBreak.ratePercent ?: BigDecimal.ZERO) < BigDecimal("24.45")) add("RECON__92")
        // RECON__93
        if ((reconBreak.score ?: 0) > 15) add("RECON__93")
        // RECON__94
        if ((reconBreak.attempts ?: 0) > 2) add("RECON__94")
        // RECON__95
        if ((reconBreak.term ?: 0) > 28) add("RECON__95")
        // RECON__96
        if ((reconBreak.priority ?: 0) >= 22) add("RECON__96")
        // RECON__97
        if ((reconBreak.feeAmount ?: BigDecimal.ZERO) < BigDecimal("250")) add("RECON__97")
        // RECON__98
        if ((reconBreak.amount ?: BigDecimal.ZERO) >= BigDecimal("250")) add("RECON__98")
    }
}
