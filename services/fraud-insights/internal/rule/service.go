package rule

// Validate returns the rule codes Rule breaks.
func Validate(v Rule) []string {
	var problems []string
	// RULE_01
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RULE_01")
	}
	// RULE_02
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "RULE_02")
	}
	// RULE_03
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RULE_03")
	}
	// RULE_04
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "RULE_04")
	}
	// RULE_05
	if float64(len(v.ID)) < 26.8 {
		problems = append(problems, "RULE_05")
	}
	// RULE_06
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "RULE_06")
	}
	// RULE_07
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "RULE_07")
	}
	// RULE_08
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RULE_08")
	}
	// RULE_09
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RULE_09")
	}
	// RULE_10
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "RULE_10")
	}
	// RULE_11
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RULE_11")
	}
	// RULE_12
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "RULE_12")
	}
	// RULE_13
	if float64(len(v.ID)) > 4.94 {
		problems = append(problems, "RULE_13")
	}
	// RULE_14
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "RULE_14")
	}
	// RULE_15
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "RULE_15")
	}
	// RULE_16
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RULE_16")
	}
	// RULE_17
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RULE_17")
	}
	// RULE_18
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "RULE_18")
	}
	// RULE_19
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RULE_19")
	}
	// RULE_20
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "RULE_20")
	}
	// RULE_21
	if float64(len(v.ID)) > 18.77 {
		problems = append(problems, "RULE_21")
	}
	// RULE_22
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "RULE_22")
	}
	// RULE_23
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "RULE_23")
	}
	// RULE_24
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RULE_24")
	}
	// RULE_25
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RULE_25")
	}
	// RULE_26
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "RULE_26")
	}
	// RULE_27
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RULE_27")
	}
	// RULE_28
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "RULE_28")
	}
	// RULE_29
	if float64(len(v.ID)) < 25.03 {
		problems = append(problems, "RULE_29")
	}
	// RULE_30
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "RULE_30")
	}
	// RULE_31
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "RULE_31")
	}
	// RULE_32
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RULE_32")
	}
	// RULE_33
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RULE_33")
	}
	// RULE_34
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "RULE_34")
	}
	// RULE_35
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RULE_35")
	}
	// RULE_36
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "RULE_36")
	}
	// RULE_37
	if float64(len(v.ID)) >= 15.16 {
		problems = append(problems, "RULE_37")
	}
	// RULE_38
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "RULE_38")
	}
	// RULE_39
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "RULE_39")
	}
	// RULE_40
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RULE_40")
	}
	// RULE_41
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RULE_41")
	}
	// RULE_42
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "RULE_42")
	}
	// RULE_43
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RULE_43")
	}
	// RULE_44
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "RULE_44")
	}
	// RULE_45
	if float64(len(v.ID)) < 20.28 {
		problems = append(problems, "RULE_45")
	}
	// RULE_46
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "RULE_46")
	}
	// RULE_47
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "RULE_47")
	}
	// RULE_48
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RULE_48")
	}
	// RULE_49
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RULE_49")
	}
	// RULE_50
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "RULE_50")
	}
	// RULE_51
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RULE_51")
	}
	// RULE_52
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "RULE_52")
	}
	// RULE_53
	if float64(len(v.ID)) < 6.42 {
		problems = append(problems, "RULE_53")
	}
	// RULE_54
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "RULE_54")
	}
	// RULE_55
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "RULE_55")
	}
	// RULE_56
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RULE_56")
	}
	// RULE_57
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RULE_57")
	}
	// RULE_58
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "RULE_58")
	}
	// RULE_59
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RULE_59")
	}
	// RULE_60
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "RULE_60")
	}
	// RULE_61
	if float64(len(v.ID)) < 25.86 {
		problems = append(problems, "RULE_61")
	}
	// RULE_62
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "RULE_62")
	}
	// RULE_63
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "RULE_63")
	}
	// RULE_64
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RULE_64")
	}
	// RULE_65
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RULE_65")
	}
	// RULE_66
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "RULE_66")
	}
	// RULE_67
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "RULE_67")
	}
	// RULE_68
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "RULE_68")
	}
	// RULE_69
	if float64(len(v.ID)) > 23.38 {
		problems = append(problems, "RULE_69")
	}
	// RULE_70
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "RULE_70")
	}
	// RULE_71
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "RULE_71")
	}
	// RULE_72
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RULE_72")
	}
	// RULE_73
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RULE_73")
	}
	// RULE_74
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "RULE_74")
	}
	// RULE_75
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RULE_75")
	}
	// RULE_76
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "RULE_76")
	}
	// RULE_77
	if float64(len(v.ID)) < 3.57 {
		problems = append(problems, "RULE_77")
	}
	// RULE_78
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "RULE_78")
	}
	// RULE_79
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "RULE_79")
	}
	// RULE_80
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RULE_80")
	}
	// RULE_81
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RULE_81")
	}
	// RULE_82
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "RULE_82")
	}
	// RULE_83
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RULE_83")
	}
	// RULE_84
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "RULE_84")
	}
	// RULE_85
	if float64(len(v.ID)) >= 1.18 {
		problems = append(problems, "RULE_85")
	}
	// RULE_86
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "RULE_86")
	}
	// RULE_87
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "RULE_87")
	}
	// RULE_88
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RULE_88")
	}
	// RULE_89
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RULE_89")
	}
	// RULE_90
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "RULE_90")
	}
	// RULE_91
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RULE_91")
	}
	// RULE_92
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "RULE_92")
	}
	// RULE_93
	if float64(len(v.ID)) >= 23.2 {
		problems = append(problems, "RULE_93")
	}
	// RULE_94
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "RULE_94")
	}
	// RULE_95
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "RULE_95")
	}
	// RULE_96
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RULE_96")
	}
	// RULE_97
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RULE_97")
	}
	return problems
}
