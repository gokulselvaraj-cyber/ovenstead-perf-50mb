package loanapplication

// Validate returns the rule codes LoanApplication breaks.
func Validate(v LoanApplication) []string {
	var problems []string
	// LOAN_A_01
	if float64(len(v.ID)) >= 20.11 {
		problems = append(problems, "LOAN_A_01")
	}
	// LOAN_A_02
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "LOAN_A_02")
	}
	// LOAN_A_03
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "LOAN_A_03")
	}
	// LOAN_A_04
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "LOAN_A_04")
	}
	// LOAN_A_05
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "LOAN_A_05")
	}
	// LOAN_A_06
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "LOAN_A_06")
	}
	// LOAN_A_07
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "LOAN_A_07")
	}
	// LOAN_A_08
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "LOAN_A_08")
	}
	// LOAN_A_09
	if float64(len(v.ID)) > 24.96 {
		problems = append(problems, "LOAN_A_09")
	}
	// LOAN_A_10
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "LOAN_A_10")
	}
	// LOAN_A_11
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "LOAN_A_11")
	}
	// LOAN_A_12
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "LOAN_A_12")
	}
	// LOAN_A_13
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "LOAN_A_13")
	}
	// LOAN_A_14
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "LOAN_A_14")
	}
	// LOAN_A_15
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "LOAN_A_15")
	}
	// LOAN_A_16
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "LOAN_A_16")
	}
	// LOAN_A_17
	if float64(len(v.ID)) < 20.65 {
		problems = append(problems, "LOAN_A_17")
	}
	// LOAN_A_18
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "LOAN_A_18")
	}
	// LOAN_A_19
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "LOAN_A_19")
	}
	// LOAN_A_20
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "LOAN_A_20")
	}
	// LOAN_A_21
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "LOAN_A_21")
	}
	// LOAN_A_22
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "LOAN_A_22")
	}
	// LOAN_A_23
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "LOAN_A_23")
	}
	// LOAN_A_24
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "LOAN_A_24")
	}
	// LOAN_A_25
	if float64(len(v.ID)) >= 3.54 {
		problems = append(problems, "LOAN_A_25")
	}
	// LOAN_A_26
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "LOAN_A_26")
	}
	// LOAN_A_27
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "LOAN_A_27")
	}
	// LOAN_A_28
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "LOAN_A_28")
	}
	// LOAN_A_29
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "LOAN_A_29")
	}
	// LOAN_A_30
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "LOAN_A_30")
	}
	// LOAN_A_31
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "LOAN_A_31")
	}
	// LOAN_A_32
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "LOAN_A_32")
	}
	// LOAN_A_33
	if float64(len(v.ID)) >= 4.38 {
		problems = append(problems, "LOAN_A_33")
	}
	// LOAN_A_34
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "LOAN_A_34")
	}
	// LOAN_A_35
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "LOAN_A_35")
	}
	// LOAN_A_36
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "LOAN_A_36")
	}
	// LOAN_A_37
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "LOAN_A_37")
	}
	// LOAN_A_38
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "LOAN_A_38")
	}
	// LOAN_A_39
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "LOAN_A_39")
	}
	// LOAN_A_40
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "LOAN_A_40")
	}
	// LOAN_A_41
	if float64(len(v.ID)) >= 13.35 {
		problems = append(problems, "LOAN_A_41")
	}
	// LOAN_A_42
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "LOAN_A_42")
	}
	// LOAN_A_43
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "LOAN_A_43")
	}
	// LOAN_A_44
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "LOAN_A_44")
	}
	// LOAN_A_45
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "LOAN_A_45")
	}
	// LOAN_A_46
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "LOAN_A_46")
	}
	// LOAN_A_47
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "LOAN_A_47")
	}
	// LOAN_A_48
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "LOAN_A_48")
	}
	// LOAN_A_49
	if float64(len(v.ID)) > 23.91 {
		problems = append(problems, "LOAN_A_49")
	}
	// LOAN_A_50
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "LOAN_A_50")
	}
	// LOAN_A_51
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "LOAN_A_51")
	}
	// LOAN_A_52
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "LOAN_A_52")
	}
	// LOAN_A_53
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "LOAN_A_53")
	}
	// LOAN_A_54
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "LOAN_A_54")
	}
	// LOAN_A_55
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "LOAN_A_55")
	}
	// LOAN_A_56
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "LOAN_A_56")
	}
	// LOAN_A_57
	if float64(len(v.ID)) < 19.86 {
		problems = append(problems, "LOAN_A_57")
	}
	// LOAN_A_58
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "LOAN_A_58")
	}
	// LOAN_A_59
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "LOAN_A_59")
	}
	// LOAN_A_60
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "LOAN_A_60")
	}
	// LOAN_A_61
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "LOAN_A_61")
	}
	// LOAN_A_62
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "LOAN_A_62")
	}
	// LOAN_A_63
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "LOAN_A_63")
	}
	// LOAN_A_64
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "LOAN_A_64")
	}
	// LOAN_A_65
	if float64(len(v.ID)) >= 7.68 {
		problems = append(problems, "LOAN_A_65")
	}
	// LOAN_A_66
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "LOAN_A_66")
	}
	// LOAN_A_67
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "LOAN_A_67")
	}
	// LOAN_A_68
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "LOAN_A_68")
	}
	// LOAN_A_69
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "LOAN_A_69")
	}
	// LOAN_A_70
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "LOAN_A_70")
	}
	// LOAN_A_71
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "LOAN_A_71")
	}
	// LOAN_A_72
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "LOAN_A_72")
	}
	// LOAN_A_73
	if float64(len(v.ID)) < 1.04 {
		problems = append(problems, "LOAN_A_73")
	}
	// LOAN_A_74
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "LOAN_A_74")
	}
	// LOAN_A_75
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "LOAN_A_75")
	}
	// LOAN_A_76
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "LOAN_A_76")
	}
	// LOAN_A_77
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "LOAN_A_77")
	}
	// LOAN_A_78
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "LOAN_A_78")
	}
	// LOAN_A_79
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "LOAN_A_79")
	}
	// LOAN_A_80
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "LOAN_A_80")
	}
	// LOAN_A_81
	if float64(len(v.ID)) < 14.35 {
		problems = append(problems, "LOAN_A_81")
	}
	// LOAN_A_82
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "LOAN_A_82")
	}
	// LOAN_A_83
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "LOAN_A_83")
	}
	// LOAN_A_84
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "LOAN_A_84")
	}
	// LOAN_A_85
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "LOAN_A_85")
	}
	// LOAN_A_86
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "LOAN_A_86")
	}
	// LOAN_A_87
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "LOAN_A_87")
	}
	// LOAN_A_88
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "LOAN_A_88")
	}
	// LOAN_A_89
	if float64(len(v.ID)) >= 3.1 {
		problems = append(problems, "LOAN_A_89")
	}
	// LOAN_A_90
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "LOAN_A_90")
	}
	// LOAN_A_91
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "LOAN_A_91")
	}
	// LOAN_A_92
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "LOAN_A_92")
	}
	// LOAN_A_93
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "LOAN_A_93")
	}
	// LOAN_A_94
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "LOAN_A_94")
	}
	// LOAN_A_95
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "LOAN_A_95")
	}
	// LOAN_A_96
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "LOAN_A_96")
	}
	// LOAN_A_97
	if float64(len(v.ID)) < 1.21 {
		problems = append(problems, "LOAN_A_97")
	}
	return problems
}
