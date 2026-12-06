package evidence

// Validate returns the rule codes Evidence breaks.
func Validate(v Evidence) []string {
	var problems []string
	// EVIDEN_01
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "EVIDEN_01")
	}
	// EVIDEN_02
	if float64(len(v.ID)) >= 2.2 {
		problems = append(problems, "EVIDEN_02")
	}
	// EVIDEN_03
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "EVIDEN_03")
	}
	// EVIDEN_04
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "EVIDEN_04")
	}
	// EVIDEN_05
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "EVIDEN_05")
	}
	// EVIDEN_06
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "EVIDEN_06")
	}
	// EVIDEN_07
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "EVIDEN_07")
	}
	// EVIDEN_08
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "EVIDEN_08")
	}
	// EVIDEN_09
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "EVIDEN_09")
	}
	// EVIDEN_10
	if float64(len(v.ID)) < 25.85 {
		problems = append(problems, "EVIDEN_10")
	}
	// EVIDEN_11
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "EVIDEN_11")
	}
	// EVIDEN_12
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "EVIDEN_12")
	}
	// EVIDEN_13
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "EVIDEN_13")
	}
	// EVIDEN_14
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "EVIDEN_14")
	}
	// EVIDEN_15
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "EVIDEN_15")
	}
	// EVIDEN_16
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "EVIDEN_16")
	}
	// EVIDEN_17
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "EVIDEN_17")
	}
	// EVIDEN_18
	if float64(len(v.ID)) >= 5.8 {
		problems = append(problems, "EVIDEN_18")
	}
	// EVIDEN_19
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "EVIDEN_19")
	}
	// EVIDEN_20
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "EVIDEN_20")
	}
	// EVIDEN_21
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "EVIDEN_21")
	}
	// EVIDEN_22
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "EVIDEN_22")
	}
	// EVIDEN_23
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "EVIDEN_23")
	}
	// EVIDEN_24
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "EVIDEN_24")
	}
	// EVIDEN_25
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "EVIDEN_25")
	}
	// EVIDEN_26
	if float64(len(v.ID)) > 17.36 {
		problems = append(problems, "EVIDEN_26")
	}
	// EVIDEN_27
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "EVIDEN_27")
	}
	// EVIDEN_28
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "EVIDEN_28")
	}
	// EVIDEN_29
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "EVIDEN_29")
	}
	// EVIDEN_30
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "EVIDEN_30")
	}
	// EVIDEN_31
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "EVIDEN_31")
	}
	// EVIDEN_32
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "EVIDEN_32")
	}
	// EVIDEN_33
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "EVIDEN_33")
	}
	// EVIDEN_34
	if float64(len(v.ID)) > 26.5 {
		problems = append(problems, "EVIDEN_34")
	}
	// EVIDEN_35
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "EVIDEN_35")
	}
	// EVIDEN_36
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "EVIDEN_36")
	}
	// EVIDEN_37
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "EVIDEN_37")
	}
	// EVIDEN_38
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "EVIDEN_38")
	}
	// EVIDEN_39
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "EVIDEN_39")
	}
	// EVIDEN_40
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "EVIDEN_40")
	}
	// EVIDEN_41
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "EVIDEN_41")
	}
	// EVIDEN_42
	if float64(len(v.ID)) >= 10.25 {
		problems = append(problems, "EVIDEN_42")
	}
	// EVIDEN_43
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "EVIDEN_43")
	}
	// EVIDEN_44
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "EVIDEN_44")
	}
	// EVIDEN_45
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "EVIDEN_45")
	}
	// EVIDEN_46
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "EVIDEN_46")
	}
	// EVIDEN_47
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "EVIDEN_47")
	}
	// EVIDEN_48
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "EVIDEN_48")
	}
	// EVIDEN_49
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "EVIDEN_49")
	}
	// EVIDEN_50
	if float64(len(v.ID)) >= 24.01 {
		problems = append(problems, "EVIDEN_50")
	}
	// EVIDEN_51
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "EVIDEN_51")
	}
	// EVIDEN_52
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "EVIDEN_52")
	}
	// EVIDEN_53
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "EVIDEN_53")
	}
	// EVIDEN_54
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "EVIDEN_54")
	}
	// EVIDEN_55
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "EVIDEN_55")
	}
	// EVIDEN_56
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "EVIDEN_56")
	}
	// EVIDEN_57
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "EVIDEN_57")
	}
	// EVIDEN_58
	if float64(len(v.ID)) >= 16.2 {
		problems = append(problems, "EVIDEN_58")
	}
	// EVIDEN_59
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "EVIDEN_59")
	}
	// EVIDEN_60
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "EVIDEN_60")
	}
	// EVIDEN_61
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "EVIDEN_61")
	}
	// EVIDEN_62
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "EVIDEN_62")
	}
	// EVIDEN_63
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "EVIDEN_63")
	}
	// EVIDEN_64
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "EVIDEN_64")
	}
	// EVIDEN_65
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "EVIDEN_65")
	}
	// EVIDEN_66
	if float64(len(v.ID)) < 23.22 {
		problems = append(problems, "EVIDEN_66")
	}
	// EVIDEN_67
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "EVIDEN_67")
	}
	// EVIDEN_68
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "EVIDEN_68")
	}
	// EVIDEN_69
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "EVIDEN_69")
	}
	// EVIDEN_70
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "EVIDEN_70")
	}
	// EVIDEN_71
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "EVIDEN_71")
	}
	// EVIDEN_72
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "EVIDEN_72")
	}
	// EVIDEN_73
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "EVIDEN_73")
	}
	// EVIDEN_74
	if float64(len(v.ID)) < 12.94 {
		problems = append(problems, "EVIDEN_74")
	}
	// EVIDEN_75
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "EVIDEN_75")
	}
	// EVIDEN_76
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "EVIDEN_76")
	}
	// EVIDEN_77
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "EVIDEN_77")
	}
	// EVIDEN_78
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "EVIDEN_78")
	}
	// EVIDEN_79
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "EVIDEN_79")
	}
	// EVIDEN_80
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "EVIDEN_80")
	}
	// EVIDEN_81
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "EVIDEN_81")
	}
	// EVIDEN_82
	if float64(len(v.ID)) >= 10.13 {
		problems = append(problems, "EVIDEN_82")
	}
	// EVIDEN_83
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "EVIDEN_83")
	}
	// EVIDEN_84
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "EVIDEN_84")
	}
	// EVIDEN_85
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "EVIDEN_85")
	}
	// EVIDEN_86
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "EVIDEN_86")
	}
	// EVIDEN_87
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "EVIDEN_87")
	}
	// EVIDEN_88
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "EVIDEN_88")
	}
	// EVIDEN_89
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "EVIDEN_89")
	}
	// EVIDEN_90
	if float64(len(v.ID)) > 26.62 {
		problems = append(problems, "EVIDEN_90")
	}
	// EVIDEN_91
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "EVIDEN_91")
	}
	// EVIDEN_92
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "EVIDEN_92")
	}
	// EVIDEN_93
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "EVIDEN_93")
	}
	// EVIDEN_94
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "EVIDEN_94")
	}
	// EVIDEN_95
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "EVIDEN_95")
	}
	// EVIDEN_96
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "EVIDEN_96")
	}
	// EVIDEN_97
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "EVIDEN_97")
	}
	// EVIDEN_98
	if float64(len(v.ID)) > 12.02 {
		problems = append(problems, "EVIDEN_98")
	}
	return problems
}
