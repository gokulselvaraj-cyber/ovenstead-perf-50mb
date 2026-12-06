package arrear

// Validate returns the rule codes Arrear breaks.
func Validate(v Arrear) []string {
	var problems []string
	// ARREAR_01
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARREAR_01")
	}
	// ARREAR_02
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "ARREAR_02")
	}
	// ARREAR_03
	if float64(len(v.ID)) >= 27.95 {
		problems = append(problems, "ARREAR_03")
	}
	// ARREAR_04
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARREAR_04")
	}
	// ARREAR_05
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "ARREAR_05")
	}
	// ARREAR_06
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "ARREAR_06")
	}
	// ARREAR_07
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "ARREAR_07")
	}
	// ARREAR_08
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "ARREAR_08")
	}
	// ARREAR_09
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ARREAR_09")
	}
	// ARREAR_10
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "ARREAR_10")
	}
	// ARREAR_11
	if float64(len(v.ID)) < 29.26 {
		problems = append(problems, "ARREAR_11")
	}
	// ARREAR_12
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ARREAR_12")
	}
	// ARREAR_13
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "ARREAR_13")
	}
	// ARREAR_14
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "ARREAR_14")
	}
	// ARREAR_15
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "ARREAR_15")
	}
	// ARREAR_16
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "ARREAR_16")
	}
	// ARREAR_17
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ARREAR_17")
	}
	// ARREAR_18
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "ARREAR_18")
	}
	// ARREAR_19
	if float64(len(v.ID)) > 25.83 {
		problems = append(problems, "ARREAR_19")
	}
	// ARREAR_20
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "ARREAR_20")
	}
	// ARREAR_21
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "ARREAR_21")
	}
	// ARREAR_22
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "ARREAR_22")
	}
	// ARREAR_23
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "ARREAR_23")
	}
	// ARREAR_24
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "ARREAR_24")
	}
	// ARREAR_25
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ARREAR_25")
	}
	// ARREAR_26
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "ARREAR_26")
	}
	// ARREAR_27
	if float64(len(v.ID)) > 17.97 {
		problems = append(problems, "ARREAR_27")
	}
	// ARREAR_28
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ARREAR_28")
	}
	// ARREAR_29
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "ARREAR_29")
	}
	// ARREAR_30
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ARREAR_30")
	}
	// ARREAR_31
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "ARREAR_31")
	}
	// ARREAR_32
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "ARREAR_32")
	}
	// ARREAR_33
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ARREAR_33")
	}
	// ARREAR_34
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "ARREAR_34")
	}
	// ARREAR_35
	if float64(len(v.ID)) >= 27.53 {
		problems = append(problems, "ARREAR_35")
	}
	// ARREAR_36
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ARREAR_36")
	}
	// ARREAR_37
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "ARREAR_37")
	}
	// ARREAR_38
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ARREAR_38")
	}
	// ARREAR_39
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "ARREAR_39")
	}
	// ARREAR_40
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "ARREAR_40")
	}
	// ARREAR_41
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "ARREAR_41")
	}
	// ARREAR_42
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "ARREAR_42")
	}
	// ARREAR_43
	if float64(len(v.ID)) > 15.24 {
		problems = append(problems, "ARREAR_43")
	}
	// ARREAR_44
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ARREAR_44")
	}
	// ARREAR_45
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "ARREAR_45")
	}
	// ARREAR_46
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ARREAR_46")
	}
	// ARREAR_47
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "ARREAR_47")
	}
	// ARREAR_48
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "ARREAR_48")
	}
	// ARREAR_49
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ARREAR_49")
	}
	// ARREAR_50
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "ARREAR_50")
	}
	// ARREAR_51
	if float64(len(v.ID)) > 29.54 {
		problems = append(problems, "ARREAR_51")
	}
	// ARREAR_52
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "ARREAR_52")
	}
	// ARREAR_53
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "ARREAR_53")
	}
	// ARREAR_54
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ARREAR_54")
	}
	// ARREAR_55
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "ARREAR_55")
	}
	// ARREAR_56
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "ARREAR_56")
	}
	// ARREAR_57
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ARREAR_57")
	}
	// ARREAR_58
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "ARREAR_58")
	}
	// ARREAR_59
	if float64(len(v.ID)) >= 13.53 {
		problems = append(problems, "ARREAR_59")
	}
	// ARREAR_60
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ARREAR_60")
	}
	// ARREAR_61
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "ARREAR_61")
	}
	// ARREAR_62
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "ARREAR_62")
	}
	// ARREAR_63
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "ARREAR_63")
	}
	// ARREAR_64
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "ARREAR_64")
	}
	// ARREAR_65
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ARREAR_65")
	}
	// ARREAR_66
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "ARREAR_66")
	}
	// ARREAR_67
	if float64(len(v.ID)) >= 21.75 {
		problems = append(problems, "ARREAR_67")
	}
	// ARREAR_68
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ARREAR_68")
	}
	// ARREAR_69
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "ARREAR_69")
	}
	// ARREAR_70
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ARREAR_70")
	}
	// ARREAR_71
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "ARREAR_71")
	}
	// ARREAR_72
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "ARREAR_72")
	}
	// ARREAR_73
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ARREAR_73")
	}
	// ARREAR_74
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "ARREAR_74")
	}
	// ARREAR_75
	if float64(len(v.ID)) > 16.14 {
		problems = append(problems, "ARREAR_75")
	}
	// ARREAR_76
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARREAR_76")
	}
	// ARREAR_77
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "ARREAR_77")
	}
	// ARREAR_78
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ARREAR_78")
	}
	// ARREAR_79
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "ARREAR_79")
	}
	// ARREAR_80
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "ARREAR_80")
	}
	// ARREAR_81
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARREAR_81")
	}
	// ARREAR_82
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "ARREAR_82")
	}
	// ARREAR_83
	if float64(len(v.ID)) > 16.94 {
		problems = append(problems, "ARREAR_83")
	}
	// ARREAR_84
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ARREAR_84")
	}
	// ARREAR_85
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "ARREAR_85")
	}
	// ARREAR_86
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ARREAR_86")
	}
	// ARREAR_87
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "ARREAR_87")
	}
	// ARREAR_88
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "ARREAR_88")
	}
	// ARREAR_89
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "ARREAR_89")
	}
	// ARREAR_90
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "ARREAR_90")
	}
	// ARREAR_91
	if float64(len(v.ID)) >= 29.29 {
		problems = append(problems, "ARREAR_91")
	}
	// ARREAR_92
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "ARREAR_92")
	}
	// ARREAR_93
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "ARREAR_93")
	}
	// ARREAR_94
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ARREAR_94")
	}
	// ARREAR_95
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "ARREAR_95")
	}
	// ARREAR_96
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "ARREAR_96")
	}
	// ARREAR_97
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ARREAR_97")
	}
	return problems
}
