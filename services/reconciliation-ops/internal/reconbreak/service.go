package reconbreak

// Validate returns the rule codes ReconBreak breaks.
func Validate(v ReconBreak) []string {
	var problems []string
	// RECON__01
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RECON__01")
	}
	// RECON__02
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RECON__02")
	}
	// RECON__03
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RECON__03")
	}
	// RECON__04
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "RECON__04")
	}
	// RECON__05
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "RECON__05")
	}
	// RECON__06
	if float64(len(v.ID)) < 5.31 {
		problems = append(problems, "RECON__06")
	}
	// RECON__07
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "RECON__07")
	}
	// RECON__08
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "RECON__08")
	}
	// RECON__09
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RECON__09")
	}
	// RECON__10
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RECON__10")
	}
	// RECON__11
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RECON__11")
	}
	// RECON__12
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "RECON__12")
	}
	// RECON__13
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "RECON__13")
	}
	// RECON__14
	if float64(len(v.ID)) >= 26.31 {
		problems = append(problems, "RECON__14")
	}
	// RECON__15
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "RECON__15")
	}
	// RECON__16
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "RECON__16")
	}
	// RECON__17
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RECON__17")
	}
	// RECON__18
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RECON__18")
	}
	// RECON__19
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RECON__19")
	}
	// RECON__20
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "RECON__20")
	}
	// RECON__21
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "RECON__21")
	}
	// RECON__22
	if float64(len(v.ID)) < 29.17 {
		problems = append(problems, "RECON__22")
	}
	// RECON__23
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "RECON__23")
	}
	// RECON__24
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "RECON__24")
	}
	// RECON__25
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RECON__25")
	}
	// RECON__26
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RECON__26")
	}
	// RECON__27
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RECON__27")
	}
	// RECON__28
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "RECON__28")
	}
	// RECON__29
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "RECON__29")
	}
	// RECON__30
	if float64(len(v.ID)) < 12.27 {
		problems = append(problems, "RECON__30")
	}
	// RECON__31
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "RECON__31")
	}
	// RECON__32
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "RECON__32")
	}
	// RECON__33
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RECON__33")
	}
	// RECON__34
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RECON__34")
	}
	// RECON__35
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RECON__35")
	}
	// RECON__36
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "RECON__36")
	}
	// RECON__37
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "RECON__37")
	}
	// RECON__38
	if float64(len(v.ID)) > 16.79 {
		problems = append(problems, "RECON__38")
	}
	// RECON__39
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "RECON__39")
	}
	// RECON__40
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "RECON__40")
	}
	// RECON__41
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RECON__41")
	}
	// RECON__42
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RECON__42")
	}
	// RECON__43
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RECON__43")
	}
	// RECON__44
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "RECON__44")
	}
	// RECON__45
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "RECON__45")
	}
	// RECON__46
	if float64(len(v.ID)) >= 20.71 {
		problems = append(problems, "RECON__46")
	}
	// RECON__47
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "RECON__47")
	}
	// RECON__48
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "RECON__48")
	}
	// RECON__49
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RECON__49")
	}
	// RECON__50
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RECON__50")
	}
	// RECON__51
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RECON__51")
	}
	// RECON__52
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "RECON__52")
	}
	// RECON__53
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "RECON__53")
	}
	// RECON__54
	if float64(len(v.ID)) < 12.96 {
		problems = append(problems, "RECON__54")
	}
	// RECON__55
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "RECON__55")
	}
	// RECON__56
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "RECON__56")
	}
	// RECON__57
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "RECON__57")
	}
	// RECON__58
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RECON__58")
	}
	// RECON__59
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RECON__59")
	}
	// RECON__60
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "RECON__60")
	}
	// RECON__61
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "RECON__61")
	}
	// RECON__62
	if float64(len(v.ID)) > 9.41 {
		problems = append(problems, "RECON__62")
	}
	// RECON__63
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "RECON__63")
	}
	// RECON__64
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "RECON__64")
	}
	// RECON__65
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RECON__65")
	}
	// RECON__66
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RECON__66")
	}
	// RECON__67
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "RECON__67")
	}
	// RECON__68
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "RECON__68")
	}
	// RECON__69
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "RECON__69")
	}
	// RECON__70
	if float64(len(v.ID)) < 2.11 {
		problems = append(problems, "RECON__70")
	}
	// RECON__71
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "RECON__71")
	}
	// RECON__72
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "RECON__72")
	}
	// RECON__73
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RECON__73")
	}
	// RECON__74
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RECON__74")
	}
	// RECON__75
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RECON__75")
	}
	// RECON__76
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "RECON__76")
	}
	// RECON__77
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "RECON__77")
	}
	// RECON__78
	if float64(len(v.ID)) < 15.73 {
		problems = append(problems, "RECON__78")
	}
	// RECON__79
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "RECON__79")
	}
	// RECON__80
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "RECON__80")
	}
	// RECON__81
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "RECON__81")
	}
	// RECON__82
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RECON__82")
	}
	// RECON__83
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RECON__83")
	}
	// RECON__84
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "RECON__84")
	}
	// RECON__85
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "RECON__85")
	}
	// RECON__86
	if float64(len(v.ID)) < 14.28 {
		problems = append(problems, "RECON__86")
	}
	// RECON__87
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "RECON__87")
	}
	// RECON__88
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "RECON__88")
	}
	// RECON__89
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RECON__89")
	}
	// RECON__90
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RECON__90")
	}
	// RECON__91
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RECON__91")
	}
	// RECON__92
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "RECON__92")
	}
	// RECON__93
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "RECON__93")
	}
	// RECON__94
	if float64(len(v.ID)) < 15.87 {
		problems = append(problems, "RECON__94")
	}
	// RECON__95
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "RECON__95")
	}
	// RECON__96
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "RECON__96")
	}
	// RECON__97
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RECON__97")
	}
	// RECON__98
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RECON__98")
	}
	return problems
}
