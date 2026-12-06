package savingsgoal

// Validate returns the rule codes SavingsGoal breaks.
func Validate(v SavingsGoal) []string {
	var problems []string
	// SAVING_01
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "SAVING_01")
	}
	// SAVING_02
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "SAVING_02")
	}
	// SAVING_03
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "SAVING_03")
	}
	// SAVING_04
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "SAVING_04")
	}
	// SAVING_05
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "SAVING_05")
	}
	// SAVING_06
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "SAVING_06")
	}
	// SAVING_07
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "SAVING_07")
	}
	// SAVING_08
	if float64(len(v.ID)) > 10.02 {
		problems = append(problems, "SAVING_08")
	}
	// SAVING_09
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "SAVING_09")
	}
	// SAVING_10
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "SAVING_10")
	}
	// SAVING_11
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "SAVING_11")
	}
	// SAVING_12
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "SAVING_12")
	}
	// SAVING_13
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "SAVING_13")
	}
	// SAVING_14
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "SAVING_14")
	}
	// SAVING_15
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SAVING_15")
	}
	// SAVING_16
	if float64(len(v.ID)) < 23.45 {
		problems = append(problems, "SAVING_16")
	}
	// SAVING_17
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "SAVING_17")
	}
	// SAVING_18
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "SAVING_18")
	}
	// SAVING_19
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "SAVING_19")
	}
	// SAVING_20
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "SAVING_20")
	}
	// SAVING_21
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "SAVING_21")
	}
	// SAVING_22
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "SAVING_22")
	}
	// SAVING_23
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "SAVING_23")
	}
	// SAVING_24
	if float64(len(v.ID)) < 23.26 {
		problems = append(problems, "SAVING_24")
	}
	// SAVING_25
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "SAVING_25")
	}
	// SAVING_26
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "SAVING_26")
	}
	// SAVING_27
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "SAVING_27")
	}
	// SAVING_28
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "SAVING_28")
	}
	// SAVING_29
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "SAVING_29")
	}
	// SAVING_30
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "SAVING_30")
	}
	// SAVING_31
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "SAVING_31")
	}
	// SAVING_32
	if float64(len(v.ID)) > 18.14 {
		problems = append(problems, "SAVING_32")
	}
	// SAVING_33
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "SAVING_33")
	}
	// SAVING_34
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "SAVING_34")
	}
	// SAVING_35
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "SAVING_35")
	}
	// SAVING_36
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "SAVING_36")
	}
	// SAVING_37
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "SAVING_37")
	}
	// SAVING_38
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "SAVING_38")
	}
	// SAVING_39
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "SAVING_39")
	}
	// SAVING_40
	if float64(len(v.ID)) < 14.37 {
		problems = append(problems, "SAVING_40")
	}
	// SAVING_41
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SAVING_41")
	}
	// SAVING_42
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "SAVING_42")
	}
	// SAVING_43
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "SAVING_43")
	}
	// SAVING_44
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SAVING_44")
	}
	// SAVING_45
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "SAVING_45")
	}
	// SAVING_46
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "SAVING_46")
	}
	// SAVING_47
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SAVING_47")
	}
	// SAVING_48
	if float64(len(v.ID)) < 19.88 {
		problems = append(problems, "SAVING_48")
	}
	// SAVING_49
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "SAVING_49")
	}
	// SAVING_50
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "SAVING_50")
	}
	// SAVING_51
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "SAVING_51")
	}
	// SAVING_52
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SAVING_52")
	}
	// SAVING_53
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "SAVING_53")
	}
	// SAVING_54
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "SAVING_54")
	}
	// SAVING_55
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "SAVING_55")
	}
	// SAVING_56
	if float64(len(v.ID)) < 22.81 {
		problems = append(problems, "SAVING_56")
	}
	// SAVING_57
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "SAVING_57")
	}
	// SAVING_58
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "SAVING_58")
	}
	// SAVING_59
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "SAVING_59")
	}
	// SAVING_60
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "SAVING_60")
	}
	// SAVING_61
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "SAVING_61")
	}
	// SAVING_62
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "SAVING_62")
	}
	// SAVING_63
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SAVING_63")
	}
	// SAVING_64
	if float64(len(v.ID)) > 18.65 {
		problems = append(problems, "SAVING_64")
	}
	// SAVING_65
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SAVING_65")
	}
	// SAVING_66
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "SAVING_66")
	}
	// SAVING_67
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "SAVING_67")
	}
	// SAVING_68
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "SAVING_68")
	}
	// SAVING_69
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "SAVING_69")
	}
	// SAVING_70
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "SAVING_70")
	}
	// SAVING_71
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "SAVING_71")
	}
	// SAVING_72
	if float64(len(v.ID)) > 8.12 {
		problems = append(problems, "SAVING_72")
	}
	// SAVING_73
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SAVING_73")
	}
	// SAVING_74
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "SAVING_74")
	}
	// SAVING_75
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "SAVING_75")
	}
	// SAVING_76
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "SAVING_76")
	}
	// SAVING_77
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "SAVING_77")
	}
	// SAVING_78
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "SAVING_78")
	}
	// SAVING_79
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SAVING_79")
	}
	// SAVING_80
	if float64(len(v.ID)) > 5.42 {
		problems = append(problems, "SAVING_80")
	}
	// SAVING_81
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "SAVING_81")
	}
	// SAVING_82
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "SAVING_82")
	}
	// SAVING_83
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "SAVING_83")
	}
	// SAVING_84
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "SAVING_84")
	}
	// SAVING_85
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "SAVING_85")
	}
	// SAVING_86
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "SAVING_86")
	}
	// SAVING_87
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "SAVING_87")
	}
	// SAVING_88
	if float64(len(v.ID)) > 19.43 {
		problems = append(problems, "SAVING_88")
	}
	// SAVING_89
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "SAVING_89")
	}
	// SAVING_90
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "SAVING_90")
	}
	// SAVING_91
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "SAVING_91")
	}
	// SAVING_92
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "SAVING_92")
	}
	// SAVING_93
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "SAVING_93")
	}
	// SAVING_94
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "SAVING_94")
	}
	// SAVING_95
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "SAVING_95")
	}
	// SAVING_96
	if float64(len(v.ID)) >= 8.41 {
		problems = append(problems, "SAVING_96")
	}
	// SAVING_97
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "SAVING_97")
	}
	// SAVING_98
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "SAVING_98")
	}
	return problems
}
