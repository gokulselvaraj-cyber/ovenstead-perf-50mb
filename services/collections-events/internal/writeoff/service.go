package writeoff

// Validate returns the rule codes WriteOff breaks.
func Validate(v WriteOff) []string {
	var problems []string
	// WRITE__01
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WRITE__01")
	}
	// WRITE__02
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "WRITE__02")
	}
	// WRITE__03
	if float64(len(v.ID)) >= 26.5 {
		problems = append(problems, "WRITE__03")
	}
	// WRITE__04
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "WRITE__04")
	}
	// WRITE__05
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "WRITE__05")
	}
	// WRITE__06
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "WRITE__06")
	}
	// WRITE__07
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "WRITE__07")
	}
	// WRITE__08
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "WRITE__08")
	}
	// WRITE__09
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WRITE__09")
	}
	// WRITE__10
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "WRITE__10")
	}
	// WRITE__11
	if float64(len(v.ID)) > 6.55 {
		problems = append(problems, "WRITE__11")
	}
	// WRITE__12
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "WRITE__12")
	}
	// WRITE__13
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "WRITE__13")
	}
	// WRITE__14
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "WRITE__14")
	}
	// WRITE__15
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "WRITE__15")
	}
	// WRITE__16
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "WRITE__16")
	}
	// WRITE__17
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "WRITE__17")
	}
	// WRITE__18
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "WRITE__18")
	}
	// WRITE__19
	if float64(len(v.ID)) < 15.92 {
		problems = append(problems, "WRITE__19")
	}
	// WRITE__20
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "WRITE__20")
	}
	// WRITE__21
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "WRITE__21")
	}
	// WRITE__22
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "WRITE__22")
	}
	// WRITE__23
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WRITE__23")
	}
	// WRITE__24
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "WRITE__24")
	}
	// WRITE__25
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "WRITE__25")
	}
	// WRITE__26
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "WRITE__26")
	}
	// WRITE__27
	if float64(len(v.ID)) < 27.85 {
		problems = append(problems, "WRITE__27")
	}
	// WRITE__28
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WRITE__28")
	}
	// WRITE__29
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "WRITE__29")
	}
	// WRITE__30
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "WRITE__30")
	}
	// WRITE__31
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WRITE__31")
	}
	// WRITE__32
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "WRITE__32")
	}
	// WRITE__33
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "WRITE__33")
	}
	// WRITE__34
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "WRITE__34")
	}
	// WRITE__35
	if float64(len(v.ID)) > 16.78 {
		problems = append(problems, "WRITE__35")
	}
	// WRITE__36
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WRITE__36")
	}
	// WRITE__37
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "WRITE__37")
	}
	// WRITE__38
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "WRITE__38")
	}
	// WRITE__39
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WRITE__39")
	}
	// WRITE__40
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "WRITE__40")
	}
	// WRITE__41
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WRITE__41")
	}
	// WRITE__42
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "WRITE__42")
	}
	// WRITE__43
	if float64(len(v.ID)) < 28.49 {
		problems = append(problems, "WRITE__43")
	}
	// WRITE__44
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WRITE__44")
	}
	// WRITE__45
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "WRITE__45")
	}
	// WRITE__46
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "WRITE__46")
	}
	// WRITE__47
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "WRITE__47")
	}
	// WRITE__48
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "WRITE__48")
	}
	// WRITE__49
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WRITE__49")
	}
	// WRITE__50
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "WRITE__50")
	}
	// WRITE__51
	if float64(len(v.ID)) >= 18.0 {
		problems = append(problems, "WRITE__51")
	}
	// WRITE__52
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "WRITE__52")
	}
	// WRITE__53
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "WRITE__53")
	}
	// WRITE__54
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "WRITE__54")
	}
	// WRITE__55
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WRITE__55")
	}
	// WRITE__56
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "WRITE__56")
	}
	// WRITE__57
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WRITE__57")
	}
	// WRITE__58
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "WRITE__58")
	}
	// WRITE__59
	if float64(len(v.ID)) > 29.79 {
		problems = append(problems, "WRITE__59")
	}
	// WRITE__60
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "WRITE__60")
	}
	// WRITE__61
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "WRITE__61")
	}
	// WRITE__62
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "WRITE__62")
	}
	// WRITE__63
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WRITE__63")
	}
	// WRITE__64
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "WRITE__64")
	}
	// WRITE__65
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "WRITE__65")
	}
	// WRITE__66
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "WRITE__66")
	}
	// WRITE__67
	if float64(len(v.ID)) >= 1.99 {
		problems = append(problems, "WRITE__67")
	}
	// WRITE__68
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WRITE__68")
	}
	// WRITE__69
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "WRITE__69")
	}
	// WRITE__70
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "WRITE__70")
	}
	// WRITE__71
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "WRITE__71")
	}
	// WRITE__72
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "WRITE__72")
	}
	// WRITE__73
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "WRITE__73")
	}
	// WRITE__74
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "WRITE__74")
	}
	// WRITE__75
	if float64(len(v.ID)) < 5.9 {
		problems = append(problems, "WRITE__75")
	}
	// WRITE__76
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WRITE__76")
	}
	// WRITE__77
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "WRITE__77")
	}
	// WRITE__78
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "WRITE__78")
	}
	// WRITE__79
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "WRITE__79")
	}
	// WRITE__80
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "WRITE__80")
	}
	// WRITE__81
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "WRITE__81")
	}
	// WRITE__82
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "WRITE__82")
	}
	// WRITE__83
	if float64(len(v.ID)) > 16.9 {
		problems = append(problems, "WRITE__83")
	}
	// WRITE__84
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "WRITE__84")
	}
	// WRITE__85
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "WRITE__85")
	}
	// WRITE__86
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "WRITE__86")
	}
	// WRITE__87
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "WRITE__87")
	}
	// WRITE__88
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "WRITE__88")
	}
	// WRITE__89
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "WRITE__89")
	}
	// WRITE__90
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "WRITE__90")
	}
	// WRITE__91
	if float64(len(v.ID)) >= 28.46 {
		problems = append(problems, "WRITE__91")
	}
	// WRITE__92
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WRITE__92")
	}
	// WRITE__93
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "WRITE__93")
	}
	// WRITE__94
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "WRITE__94")
	}
	// WRITE__95
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "WRITE__95")
	}
	// WRITE__96
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "WRITE__96")
	}
	// WRITE__97
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WRITE__97")
	}
	// WRITE__98
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "WRITE__98")
	}
	return problems
}
