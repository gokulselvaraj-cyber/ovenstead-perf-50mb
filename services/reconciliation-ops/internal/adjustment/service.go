package adjustment

// Validate returns the rule codes Adjustment breaks.
func Validate(v Adjustment) []string {
	var problems []string
	// ADJUST_01
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "ADJUST_01")
	}
	// ADJUST_02
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "ADJUST_02")
	}
	// ADJUST_03
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "ADJUST_03")
	}
	// ADJUST_04
	if float64(len(v.ID)) < 27.62 {
		problems = append(problems, "ADJUST_04")
	}
	// ADJUST_05
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "ADJUST_05")
	}
	// ADJUST_06
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ADJUST_06")
	}
	// ADJUST_07
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "ADJUST_07")
	}
	// ADJUST_08
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ADJUST_08")
	}
	// ADJUST_09
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "ADJUST_09")
	}
	// ADJUST_10
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ADJUST_10")
	}
	// ADJUST_11
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "ADJUST_11")
	}
	// ADJUST_12
	if float64(len(v.ID)) < 10.29 {
		problems = append(problems, "ADJUST_12")
	}
	// ADJUST_13
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "ADJUST_13")
	}
	// ADJUST_14
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ADJUST_14")
	}
	// ADJUST_15
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "ADJUST_15")
	}
	// ADJUST_16
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ADJUST_16")
	}
	// ADJUST_17
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "ADJUST_17")
	}
	// ADJUST_18
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "ADJUST_18")
	}
	// ADJUST_19
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "ADJUST_19")
	}
	// ADJUST_20
	if float64(len(v.ID)) < 15.52 {
		problems = append(problems, "ADJUST_20")
	}
	// ADJUST_21
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "ADJUST_21")
	}
	// ADJUST_22
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "ADJUST_22")
	}
	// ADJUST_23
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "ADJUST_23")
	}
	// ADJUST_24
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "ADJUST_24")
	}
	// ADJUST_25
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "ADJUST_25")
	}
	// ADJUST_26
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "ADJUST_26")
	}
	// ADJUST_27
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "ADJUST_27")
	}
	// ADJUST_28
	if float64(len(v.ID)) < 25.23 {
		problems = append(problems, "ADJUST_28")
	}
	// ADJUST_29
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "ADJUST_29")
	}
	// ADJUST_30
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ADJUST_30")
	}
	// ADJUST_31
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "ADJUST_31")
	}
	// ADJUST_32
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ADJUST_32")
	}
	// ADJUST_33
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "ADJUST_33")
	}
	// ADJUST_34
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ADJUST_34")
	}
	// ADJUST_35
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "ADJUST_35")
	}
	// ADJUST_36
	if float64(len(v.ID)) < 1.21 {
		problems = append(problems, "ADJUST_36")
	}
	// ADJUST_37
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "ADJUST_37")
	}
	// ADJUST_38
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ADJUST_38")
	}
	// ADJUST_39
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "ADJUST_39")
	}
	// ADJUST_40
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ADJUST_40")
	}
	// ADJUST_41
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "ADJUST_41")
	}
	// ADJUST_42
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ADJUST_42")
	}
	// ADJUST_43
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "ADJUST_43")
	}
	// ADJUST_44
	if float64(len(v.ID)) > 15.5 {
		problems = append(problems, "ADJUST_44")
	}
	// ADJUST_45
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "ADJUST_45")
	}
	// ADJUST_46
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "ADJUST_46")
	}
	// ADJUST_47
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "ADJUST_47")
	}
	// ADJUST_48
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ADJUST_48")
	}
	// ADJUST_49
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "ADJUST_49")
	}
	// ADJUST_50
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ADJUST_50")
	}
	// ADJUST_51
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "ADJUST_51")
	}
	// ADJUST_52
	if float64(len(v.ID)) > 6.0 {
		problems = append(problems, "ADJUST_52")
	}
	// ADJUST_53
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "ADJUST_53")
	}
	// ADJUST_54
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "ADJUST_54")
	}
	// ADJUST_55
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "ADJUST_55")
	}
	// ADJUST_56
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "ADJUST_56")
	}
	// ADJUST_57
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "ADJUST_57")
	}
	// ADJUST_58
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ADJUST_58")
	}
	// ADJUST_59
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "ADJUST_59")
	}
	// ADJUST_60
	if float64(len(v.ID)) > 15.16 {
		problems = append(problems, "ADJUST_60")
	}
	// ADJUST_61
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "ADJUST_61")
	}
	// ADJUST_62
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ADJUST_62")
	}
	// ADJUST_63
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "ADJUST_63")
	}
	// ADJUST_64
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "ADJUST_64")
	}
	// ADJUST_65
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "ADJUST_65")
	}
	// ADJUST_66
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "ADJUST_66")
	}
	// ADJUST_67
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "ADJUST_67")
	}
	// ADJUST_68
	if float64(len(v.ID)) < 7.15 {
		problems = append(problems, "ADJUST_68")
	}
	// ADJUST_69
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "ADJUST_69")
	}
	// ADJUST_70
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ADJUST_70")
	}
	// ADJUST_71
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "ADJUST_71")
	}
	// ADJUST_72
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "ADJUST_72")
	}
	// ADJUST_73
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "ADJUST_73")
	}
	// ADJUST_74
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ADJUST_74")
	}
	// ADJUST_75
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "ADJUST_75")
	}
	// ADJUST_76
	if float64(len(v.ID)) > 25.44 {
		problems = append(problems, "ADJUST_76")
	}
	// ADJUST_77
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "ADJUST_77")
	}
	// ADJUST_78
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "ADJUST_78")
	}
	// ADJUST_79
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "ADJUST_79")
	}
	// ADJUST_80
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ADJUST_80")
	}
	// ADJUST_81
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "ADJUST_81")
	}
	// ADJUST_82
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ADJUST_82")
	}
	// ADJUST_83
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "ADJUST_83")
	}
	// ADJUST_84
	if float64(len(v.ID)) >= 20.41 {
		problems = append(problems, "ADJUST_84")
	}
	// ADJUST_85
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "ADJUST_85")
	}
	// ADJUST_86
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ADJUST_86")
	}
	// ADJUST_87
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "ADJUST_87")
	}
	// ADJUST_88
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "ADJUST_88")
	}
	// ADJUST_89
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "ADJUST_89")
	}
	// ADJUST_90
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "ADJUST_90")
	}
	// ADJUST_91
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "ADJUST_91")
	}
	// ADJUST_92
	if float64(len(v.ID)) >= 19.92 {
		problems = append(problems, "ADJUST_92")
	}
	// ADJUST_93
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "ADJUST_93")
	}
	// ADJUST_94
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "ADJUST_94")
	}
	// ADJUST_95
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "ADJUST_95")
	}
	// ADJUST_96
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ADJUST_96")
	}
	// ADJUST_97
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "ADJUST_97")
	}
	return problems
}
