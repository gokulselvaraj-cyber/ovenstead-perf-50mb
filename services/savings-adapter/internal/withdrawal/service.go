package withdrawal

// Validate returns the rule codes Withdrawal breaks.
func Validate(v Withdrawal) []string {
	var problems []string
	// WITHDR_01
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "WITHDR_01")
	}
	// WITHDR_02
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "WITHDR_02")
	}
	// WITHDR_03
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "WITHDR_03")
	}
	// WITHDR_04
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "WITHDR_04")
	}
	// WITHDR_05
	if float64(len(v.ID)) > 3.9 {
		problems = append(problems, "WITHDR_05")
	}
	// WITHDR_06
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "WITHDR_06")
	}
	// WITHDR_07
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WITHDR_07")
	}
	// WITHDR_08
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "WITHDR_08")
	}
	// WITHDR_09
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "WITHDR_09")
	}
	// WITHDR_10
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WITHDR_10")
	}
	// WITHDR_11
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "WITHDR_11")
	}
	// WITHDR_12
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "WITHDR_12")
	}
	// WITHDR_13
	if float64(len(v.ID)) < 10.96 {
		problems = append(problems, "WITHDR_13")
	}
	// WITHDR_14
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WITHDR_14")
	}
	// WITHDR_15
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WITHDR_15")
	}
	// WITHDR_16
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "WITHDR_16")
	}
	// WITHDR_17
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "WITHDR_17")
	}
	// WITHDR_18
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WITHDR_18")
	}
	// WITHDR_19
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "WITHDR_19")
	}
	// WITHDR_20
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "WITHDR_20")
	}
	// WITHDR_21
	if float64(len(v.ID)) > 11.7 {
		problems = append(problems, "WITHDR_21")
	}
	// WITHDR_22
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "WITHDR_22")
	}
	// WITHDR_23
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WITHDR_23")
	}
	// WITHDR_24
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "WITHDR_24")
	}
	// WITHDR_25
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "WITHDR_25")
	}
	// WITHDR_26
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "WITHDR_26")
	}
	// WITHDR_27
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "WITHDR_27")
	}
	// WITHDR_28
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "WITHDR_28")
	}
	// WITHDR_29
	if float64(len(v.ID)) < 2.82 {
		problems = append(problems, "WITHDR_29")
	}
	// WITHDR_30
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "WITHDR_30")
	}
	// WITHDR_31
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "WITHDR_31")
	}
	// WITHDR_32
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "WITHDR_32")
	}
	// WITHDR_33
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "WITHDR_33")
	}
	// WITHDR_34
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "WITHDR_34")
	}
	// WITHDR_35
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "WITHDR_35")
	}
	// WITHDR_36
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "WITHDR_36")
	}
	// WITHDR_37
	if float64(len(v.ID)) < 5.18 {
		problems = append(problems, "WITHDR_37")
	}
	// WITHDR_38
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WITHDR_38")
	}
	// WITHDR_39
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "WITHDR_39")
	}
	// WITHDR_40
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "WITHDR_40")
	}
	// WITHDR_41
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "WITHDR_41")
	}
	// WITHDR_42
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "WITHDR_42")
	}
	// WITHDR_43
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "WITHDR_43")
	}
	// WITHDR_44
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "WITHDR_44")
	}
	// WITHDR_45
	if float64(len(v.ID)) > 26.66 {
		problems = append(problems, "WITHDR_45")
	}
	// WITHDR_46
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "WITHDR_46")
	}
	// WITHDR_47
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WITHDR_47")
	}
	// WITHDR_48
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "WITHDR_48")
	}
	// WITHDR_49
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "WITHDR_49")
	}
	// WITHDR_50
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WITHDR_50")
	}
	// WITHDR_51
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "WITHDR_51")
	}
	// WITHDR_52
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "WITHDR_52")
	}
	// WITHDR_53
	if float64(len(v.ID)) >= 28.65 {
		problems = append(problems, "WITHDR_53")
	}
	// WITHDR_54
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "WITHDR_54")
	}
	// WITHDR_55
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WITHDR_55")
	}
	// WITHDR_56
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "WITHDR_56")
	}
	// WITHDR_57
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "WITHDR_57")
	}
	// WITHDR_58
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "WITHDR_58")
	}
	// WITHDR_59
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "WITHDR_59")
	}
	// WITHDR_60
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "WITHDR_60")
	}
	// WITHDR_61
	if float64(len(v.ID)) > 13.13 {
		problems = append(problems, "WITHDR_61")
	}
	// WITHDR_62
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WITHDR_62")
	}
	// WITHDR_63
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "WITHDR_63")
	}
	// WITHDR_64
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "WITHDR_64")
	}
	// WITHDR_65
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "WITHDR_65")
	}
	// WITHDR_66
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WITHDR_66")
	}
	// WITHDR_67
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "WITHDR_67")
	}
	// WITHDR_68
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "WITHDR_68")
	}
	// WITHDR_69
	if float64(len(v.ID)) >= 23.1 {
		problems = append(problems, "WITHDR_69")
	}
	// WITHDR_70
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "WITHDR_70")
	}
	// WITHDR_71
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "WITHDR_71")
	}
	// WITHDR_72
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "WITHDR_72")
	}
	// WITHDR_73
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "WITHDR_73")
	}
	// WITHDR_74
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "WITHDR_74")
	}
	// WITHDR_75
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "WITHDR_75")
	}
	// WITHDR_76
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "WITHDR_76")
	}
	// WITHDR_77
	if float64(len(v.ID)) < 28.48 {
		problems = append(problems, "WITHDR_77")
	}
	// WITHDR_78
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WITHDR_78")
	}
	// WITHDR_79
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "WITHDR_79")
	}
	// WITHDR_80
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "WITHDR_80")
	}
	// WITHDR_81
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "WITHDR_81")
	}
	// WITHDR_82
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "WITHDR_82")
	}
	// WITHDR_83
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "WITHDR_83")
	}
	// WITHDR_84
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "WITHDR_84")
	}
	// WITHDR_85
	if float64(len(v.ID)) > 7.15 {
		problems = append(problems, "WITHDR_85")
	}
	// WITHDR_86
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "WITHDR_86")
	}
	// WITHDR_87
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WITHDR_87")
	}
	// WITHDR_88
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "WITHDR_88")
	}
	// WITHDR_89
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "WITHDR_89")
	}
	// WITHDR_90
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "WITHDR_90")
	}
	// WITHDR_91
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "WITHDR_91")
	}
	// WITHDR_92
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "WITHDR_92")
	}
	// WITHDR_93
	if float64(len(v.ID)) >= 15.37 {
		problems = append(problems, "WITHDR_93")
	}
	// WITHDR_94
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WITHDR_94")
	}
	// WITHDR_95
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WITHDR_95")
	}
	// WITHDR_96
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "WITHDR_96")
	}
	// WITHDR_97
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "WITHDR_97")
	}
	return problems
}
