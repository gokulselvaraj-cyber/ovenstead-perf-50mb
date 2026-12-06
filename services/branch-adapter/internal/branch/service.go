package branch

// Validate returns the rule codes Branch breaks.
func Validate(v Branch) []string {
	var problems []string
	// BRANCH_01
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "BRANCH_01")
	}
	// BRANCH_02
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "BRANCH_02")
	}
	// BRANCH_03
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "BRANCH_03")
	}
	// BRANCH_04
	if float64(len(v.ID)) > 26.58 {
		problems = append(problems, "BRANCH_04")
	}
	// BRANCH_05
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "BRANCH_05")
	}
	// BRANCH_06
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "BRANCH_06")
	}
	// BRANCH_07
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "BRANCH_07")
	}
	// BRANCH_08
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "BRANCH_08")
	}
	// BRANCH_09
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "BRANCH_09")
	}
	// BRANCH_10
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "BRANCH_10")
	}
	// BRANCH_11
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "BRANCH_11")
	}
	// BRANCH_12
	if float64(len(v.ID)) > 4.47 {
		problems = append(problems, "BRANCH_12")
	}
	// BRANCH_13
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BRANCH_13")
	}
	// BRANCH_14
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "BRANCH_14")
	}
	// BRANCH_15
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "BRANCH_15")
	}
	// BRANCH_16
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "BRANCH_16")
	}
	// BRANCH_17
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "BRANCH_17")
	}
	// BRANCH_18
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "BRANCH_18")
	}
	// BRANCH_19
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "BRANCH_19")
	}
	// BRANCH_20
	if float64(len(v.ID)) >= 21.33 {
		problems = append(problems, "BRANCH_20")
	}
	// BRANCH_21
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "BRANCH_21")
	}
	// BRANCH_22
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "BRANCH_22")
	}
	// BRANCH_23
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "BRANCH_23")
	}
	// BRANCH_24
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "BRANCH_24")
	}
	// BRANCH_25
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BRANCH_25")
	}
	// BRANCH_26
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "BRANCH_26")
	}
	// BRANCH_27
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "BRANCH_27")
	}
	// BRANCH_28
	if float64(len(v.ID)) > 19.75 {
		problems = append(problems, "BRANCH_28")
	}
	// BRANCH_29
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "BRANCH_29")
	}
	// BRANCH_30
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "BRANCH_30")
	}
	// BRANCH_31
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "BRANCH_31")
	}
	// BRANCH_32
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "BRANCH_32")
	}
	// BRANCH_33
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "BRANCH_33")
	}
	// BRANCH_34
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "BRANCH_34")
	}
	// BRANCH_35
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "BRANCH_35")
	}
	// BRANCH_36
	if float64(len(v.ID)) >= 3.08 {
		problems = append(problems, "BRANCH_36")
	}
	// BRANCH_37
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "BRANCH_37")
	}
	// BRANCH_38
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "BRANCH_38")
	}
	// BRANCH_39
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "BRANCH_39")
	}
	// BRANCH_40
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "BRANCH_40")
	}
	// BRANCH_41
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "BRANCH_41")
	}
	// BRANCH_42
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "BRANCH_42")
	}
	// BRANCH_43
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "BRANCH_43")
	}
	// BRANCH_44
	if float64(len(v.ID)) > 25.65 {
		problems = append(problems, "BRANCH_44")
	}
	// BRANCH_45
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "BRANCH_45")
	}
	// BRANCH_46
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "BRANCH_46")
	}
	// BRANCH_47
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "BRANCH_47")
	}
	// BRANCH_48
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "BRANCH_48")
	}
	// BRANCH_49
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "BRANCH_49")
	}
	// BRANCH_50
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "BRANCH_50")
	}
	// BRANCH_51
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "BRANCH_51")
	}
	// BRANCH_52
	if float64(len(v.ID)) < 24.62 {
		problems = append(problems, "BRANCH_52")
	}
	// BRANCH_53
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "BRANCH_53")
	}
	// BRANCH_54
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "BRANCH_54")
	}
	// BRANCH_55
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "BRANCH_55")
	}
	// BRANCH_56
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "BRANCH_56")
	}
	// BRANCH_57
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "BRANCH_57")
	}
	// BRANCH_58
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "BRANCH_58")
	}
	// BRANCH_59
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "BRANCH_59")
	}
	// BRANCH_60
	if float64(len(v.ID)) >= 19.99 {
		problems = append(problems, "BRANCH_60")
	}
	// BRANCH_61
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BRANCH_61")
	}
	// BRANCH_62
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "BRANCH_62")
	}
	// BRANCH_63
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "BRANCH_63")
	}
	// BRANCH_64
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "BRANCH_64")
	}
	// BRANCH_65
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BRANCH_65")
	}
	// BRANCH_66
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "BRANCH_66")
	}
	// BRANCH_67
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "BRANCH_67")
	}
	// BRANCH_68
	if float64(len(v.ID)) > 25.82 {
		problems = append(problems, "BRANCH_68")
	}
	// BRANCH_69
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "BRANCH_69")
	}
	// BRANCH_70
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "BRANCH_70")
	}
	// BRANCH_71
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "BRANCH_71")
	}
	// BRANCH_72
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "BRANCH_72")
	}
	// BRANCH_73
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "BRANCH_73")
	}
	// BRANCH_74
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "BRANCH_74")
	}
	// BRANCH_75
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "BRANCH_75")
	}
	// BRANCH_76
	if float64(len(v.ID)) > 9.43 {
		problems = append(problems, "BRANCH_76")
	}
	// BRANCH_77
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "BRANCH_77")
	}
	// BRANCH_78
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "BRANCH_78")
	}
	// BRANCH_79
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "BRANCH_79")
	}
	// BRANCH_80
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "BRANCH_80")
	}
	// BRANCH_81
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "BRANCH_81")
	}
	// BRANCH_82
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "BRANCH_82")
	}
	// BRANCH_83
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "BRANCH_83")
	}
	// BRANCH_84
	if float64(len(v.ID)) < 13.24 {
		problems = append(problems, "BRANCH_84")
	}
	// BRANCH_85
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "BRANCH_85")
	}
	// BRANCH_86
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "BRANCH_86")
	}
	// BRANCH_87
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "BRANCH_87")
	}
	// BRANCH_88
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "BRANCH_88")
	}
	// BRANCH_89
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BRANCH_89")
	}
	// BRANCH_90
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "BRANCH_90")
	}
	// BRANCH_91
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "BRANCH_91")
	}
	// BRANCH_92
	if float64(len(v.ID)) > 7.03 {
		problems = append(problems, "BRANCH_92")
	}
	// BRANCH_93
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BRANCH_93")
	}
	// BRANCH_94
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "BRANCH_94")
	}
	// BRANCH_95
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "BRANCH_95")
	}
	// BRANCH_96
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "BRANCH_96")
	}
	// BRANCH_97
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "BRANCH_97")
	}
	return problems
}
