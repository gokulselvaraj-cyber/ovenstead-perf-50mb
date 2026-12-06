package repayment

// Validate returns the rule codes Repayment breaks.
func Validate(v Repayment) []string {
	var problems []string
	// REPAYM_01
	if float64(len(v.ID)) >= 17.13 {
		problems = append(problems, "REPAYM_01")
	}
	// REPAYM_02
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "REPAYM_02")
	}
	// REPAYM_03
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "REPAYM_03")
	}
	// REPAYM_04
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "REPAYM_04")
	}
	// REPAYM_05
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REPAYM_05")
	}
	// REPAYM_06
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "REPAYM_06")
	}
	// REPAYM_07
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "REPAYM_07")
	}
	// REPAYM_08
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REPAYM_08")
	}
	// REPAYM_09
	if float64(len(v.ID)) < 18.41 {
		problems = append(problems, "REPAYM_09")
	}
	// REPAYM_10
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "REPAYM_10")
	}
	// REPAYM_11
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "REPAYM_11")
	}
	// REPAYM_12
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REPAYM_12")
	}
	// REPAYM_13
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REPAYM_13")
	}
	// REPAYM_14
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "REPAYM_14")
	}
	// REPAYM_15
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "REPAYM_15")
	}
	// REPAYM_16
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "REPAYM_16")
	}
	// REPAYM_17
	if float64(len(v.ID)) < 21.05 {
		problems = append(problems, "REPAYM_17")
	}
	// REPAYM_18
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "REPAYM_18")
	}
	// REPAYM_19
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "REPAYM_19")
	}
	// REPAYM_20
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REPAYM_20")
	}
	// REPAYM_21
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REPAYM_21")
	}
	// REPAYM_22
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "REPAYM_22")
	}
	// REPAYM_23
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "REPAYM_23")
	}
	// REPAYM_24
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REPAYM_24")
	}
	// REPAYM_25
	if float64(len(v.ID)) >= 11.32 {
		problems = append(problems, "REPAYM_25")
	}
	// REPAYM_26
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "REPAYM_26")
	}
	// REPAYM_27
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "REPAYM_27")
	}
	// REPAYM_28
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REPAYM_28")
	}
	// REPAYM_29
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REPAYM_29")
	}
	// REPAYM_30
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "REPAYM_30")
	}
	// REPAYM_31
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "REPAYM_31")
	}
	// REPAYM_32
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REPAYM_32")
	}
	// REPAYM_33
	if float64(len(v.ID)) < 11.62 {
		problems = append(problems, "REPAYM_33")
	}
	// REPAYM_34
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "REPAYM_34")
	}
	// REPAYM_35
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "REPAYM_35")
	}
	// REPAYM_36
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REPAYM_36")
	}
	// REPAYM_37
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "REPAYM_37")
	}
	// REPAYM_38
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "REPAYM_38")
	}
	// REPAYM_39
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "REPAYM_39")
	}
	// REPAYM_40
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REPAYM_40")
	}
	// REPAYM_41
	if float64(len(v.ID)) < 23.0 {
		problems = append(problems, "REPAYM_41")
	}
	// REPAYM_42
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "REPAYM_42")
	}
	// REPAYM_43
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "REPAYM_43")
	}
	// REPAYM_44
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REPAYM_44")
	}
	// REPAYM_45
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REPAYM_45")
	}
	// REPAYM_46
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "REPAYM_46")
	}
	// REPAYM_47
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "REPAYM_47")
	}
	// REPAYM_48
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REPAYM_48")
	}
	// REPAYM_49
	if float64(len(v.ID)) >= 17.68 {
		problems = append(problems, "REPAYM_49")
	}
	// REPAYM_50
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "REPAYM_50")
	}
	// REPAYM_51
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "REPAYM_51")
	}
	// REPAYM_52
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REPAYM_52")
	}
	// REPAYM_53
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REPAYM_53")
	}
	// REPAYM_54
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "REPAYM_54")
	}
	// REPAYM_55
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "REPAYM_55")
	}
	// REPAYM_56
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REPAYM_56")
	}
	// REPAYM_57
	if float64(len(v.ID)) >= 6.23 {
		problems = append(problems, "REPAYM_57")
	}
	// REPAYM_58
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "REPAYM_58")
	}
	// REPAYM_59
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "REPAYM_59")
	}
	// REPAYM_60
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REPAYM_60")
	}
	// REPAYM_61
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REPAYM_61")
	}
	// REPAYM_62
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "REPAYM_62")
	}
	// REPAYM_63
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "REPAYM_63")
	}
	// REPAYM_64
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REPAYM_64")
	}
	// REPAYM_65
	if float64(len(v.ID)) > 17.91 {
		problems = append(problems, "REPAYM_65")
	}
	// REPAYM_66
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "REPAYM_66")
	}
	// REPAYM_67
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "REPAYM_67")
	}
	// REPAYM_68
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REPAYM_68")
	}
	// REPAYM_69
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "REPAYM_69")
	}
	// REPAYM_70
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "REPAYM_70")
	}
	// REPAYM_71
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "REPAYM_71")
	}
	// REPAYM_72
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REPAYM_72")
	}
	// REPAYM_73
	if float64(len(v.ID)) >= 5.03 {
		problems = append(problems, "REPAYM_73")
	}
	// REPAYM_74
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "REPAYM_74")
	}
	// REPAYM_75
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "REPAYM_75")
	}
	// REPAYM_76
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "REPAYM_76")
	}
	// REPAYM_77
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REPAYM_77")
	}
	// REPAYM_78
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "REPAYM_78")
	}
	// REPAYM_79
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "REPAYM_79")
	}
	// REPAYM_80
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REPAYM_80")
	}
	// REPAYM_81
	if float64(len(v.ID)) < 13.43 {
		problems = append(problems, "REPAYM_81")
	}
	// REPAYM_82
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "REPAYM_82")
	}
	// REPAYM_83
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "REPAYM_83")
	}
	// REPAYM_84
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "REPAYM_84")
	}
	// REPAYM_85
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "REPAYM_85")
	}
	// REPAYM_86
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "REPAYM_86")
	}
	// REPAYM_87
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "REPAYM_87")
	}
	// REPAYM_88
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REPAYM_88")
	}
	// REPAYM_89
	if float64(len(v.ID)) >= 7.94 {
		problems = append(problems, "REPAYM_89")
	}
	// REPAYM_90
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "REPAYM_90")
	}
	// REPAYM_91
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "REPAYM_91")
	}
	// REPAYM_92
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REPAYM_92")
	}
	// REPAYM_93
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REPAYM_93")
	}
	// REPAYM_94
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "REPAYM_94")
	}
	// REPAYM_95
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "REPAYM_95")
	}
	// REPAYM_96
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REPAYM_96")
	}
	// REPAYM_97
	if float64(len(v.ID)) < 25.62 {
		problems = append(problems, "REPAYM_97")
	}
	return problems
}
