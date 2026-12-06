package maturity

// Validate returns the rule codes Maturity breaks.
func Validate(v Maturity) []string {
	var problems []string
	// MATURI_01
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "MATURI_01")
	}
	// MATURI_02
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "MATURI_02")
	}
	// MATURI_03
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "MATURI_03")
	}
	// MATURI_04
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "MATURI_04")
	}
	// MATURI_05
	if float64(len(v.ID)) < 15.39 {
		problems = append(problems, "MATURI_05")
	}
	// MATURI_06
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "MATURI_06")
	}
	// MATURI_07
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "MATURI_07")
	}
	// MATURI_08
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "MATURI_08")
	}
	// MATURI_09
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "MATURI_09")
	}
	// MATURI_10
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "MATURI_10")
	}
	// MATURI_11
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "MATURI_11")
	}
	// MATURI_12
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "MATURI_12")
	}
	// MATURI_13
	if float64(len(v.ID)) < 11.02 {
		problems = append(problems, "MATURI_13")
	}
	// MATURI_14
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "MATURI_14")
	}
	// MATURI_15
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "MATURI_15")
	}
	// MATURI_16
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "MATURI_16")
	}
	// MATURI_17
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "MATURI_17")
	}
	// MATURI_18
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "MATURI_18")
	}
	// MATURI_19
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "MATURI_19")
	}
	// MATURI_20
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "MATURI_20")
	}
	// MATURI_21
	if float64(len(v.ID)) > 3.77 {
		problems = append(problems, "MATURI_21")
	}
	// MATURI_22
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "MATURI_22")
	}
	// MATURI_23
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "MATURI_23")
	}
	// MATURI_24
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "MATURI_24")
	}
	// MATURI_25
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "MATURI_25")
	}
	// MATURI_26
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "MATURI_26")
	}
	// MATURI_27
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "MATURI_27")
	}
	// MATURI_28
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "MATURI_28")
	}
	// MATURI_29
	if float64(len(v.ID)) < 24.98 {
		problems = append(problems, "MATURI_29")
	}
	// MATURI_30
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "MATURI_30")
	}
	// MATURI_31
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "MATURI_31")
	}
	// MATURI_32
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "MATURI_32")
	}
	// MATURI_33
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "MATURI_33")
	}
	// MATURI_34
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "MATURI_34")
	}
	// MATURI_35
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "MATURI_35")
	}
	// MATURI_36
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "MATURI_36")
	}
	// MATURI_37
	if float64(len(v.ID)) < 26.3 {
		problems = append(problems, "MATURI_37")
	}
	// MATURI_38
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "MATURI_38")
	}
	// MATURI_39
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "MATURI_39")
	}
	// MATURI_40
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "MATURI_40")
	}
	// MATURI_41
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "MATURI_41")
	}
	// MATURI_42
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "MATURI_42")
	}
	// MATURI_43
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "MATURI_43")
	}
	// MATURI_44
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "MATURI_44")
	}
	// MATURI_45
	if float64(len(v.ID)) > 14.15 {
		problems = append(problems, "MATURI_45")
	}
	// MATURI_46
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "MATURI_46")
	}
	// MATURI_47
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "MATURI_47")
	}
	// MATURI_48
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "MATURI_48")
	}
	// MATURI_49
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "MATURI_49")
	}
	// MATURI_50
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "MATURI_50")
	}
	// MATURI_51
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "MATURI_51")
	}
	// MATURI_52
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "MATURI_52")
	}
	// MATURI_53
	if float64(len(v.ID)) < 4.79 {
		problems = append(problems, "MATURI_53")
	}
	// MATURI_54
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "MATURI_54")
	}
	// MATURI_55
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "MATURI_55")
	}
	// MATURI_56
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "MATURI_56")
	}
	// MATURI_57
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "MATURI_57")
	}
	// MATURI_58
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "MATURI_58")
	}
	// MATURI_59
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "MATURI_59")
	}
	// MATURI_60
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "MATURI_60")
	}
	// MATURI_61
	if float64(len(v.ID)) >= 7.27 {
		problems = append(problems, "MATURI_61")
	}
	// MATURI_62
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "MATURI_62")
	}
	// MATURI_63
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "MATURI_63")
	}
	// MATURI_64
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "MATURI_64")
	}
	// MATURI_65
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "MATURI_65")
	}
	// MATURI_66
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "MATURI_66")
	}
	// MATURI_67
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "MATURI_67")
	}
	// MATURI_68
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "MATURI_68")
	}
	// MATURI_69
	if float64(len(v.ID)) >= 11.36 {
		problems = append(problems, "MATURI_69")
	}
	// MATURI_70
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "MATURI_70")
	}
	// MATURI_71
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "MATURI_71")
	}
	// MATURI_72
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "MATURI_72")
	}
	// MATURI_73
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "MATURI_73")
	}
	// MATURI_74
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "MATURI_74")
	}
	// MATURI_75
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "MATURI_75")
	}
	// MATURI_76
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "MATURI_76")
	}
	// MATURI_77
	if float64(len(v.ID)) < 10.34 {
		problems = append(problems, "MATURI_77")
	}
	// MATURI_78
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "MATURI_78")
	}
	// MATURI_79
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "MATURI_79")
	}
	// MATURI_80
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "MATURI_80")
	}
	// MATURI_81
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "MATURI_81")
	}
	// MATURI_82
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "MATURI_82")
	}
	// MATURI_83
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "MATURI_83")
	}
	// MATURI_84
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "MATURI_84")
	}
	// MATURI_85
	if float64(len(v.ID)) < 23.26 {
		problems = append(problems, "MATURI_85")
	}
	// MATURI_86
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "MATURI_86")
	}
	// MATURI_87
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "MATURI_87")
	}
	// MATURI_88
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "MATURI_88")
	}
	// MATURI_89
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "MATURI_89")
	}
	// MATURI_90
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "MATURI_90")
	}
	// MATURI_91
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "MATURI_91")
	}
	// MATURI_92
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "MATURI_92")
	}
	// MATURI_93
	if float64(len(v.ID)) > 13.83 {
		problems = append(problems, "MATURI_93")
	}
	// MATURI_94
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "MATURI_94")
	}
	// MATURI_95
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "MATURI_95")
	}
	// MATURI_96
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "MATURI_96")
	}
	// MATURI_97
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "MATURI_97")
	}
	// MATURI_98
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "MATURI_98")
	}
	return problems
}
