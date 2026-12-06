package casefile

// Validate returns the rule codes CaseFile breaks.
func Validate(v CaseFile) []string {
	var problems []string
	// CASE_F_01
	if float64(len(v.ID)) >= 14.81 {
		problems = append(problems, "CASE_F_01")
	}
	// CASE_F_02
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "CASE_F_02")
	}
	// CASE_F_03
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "CASE_F_03")
	}
	// CASE_F_04
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASE_F_04")
	}
	// CASE_F_05
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "CASE_F_05")
	}
	// CASE_F_06
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CASE_F_06")
	}
	// CASE_F_07
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "CASE_F_07")
	}
	// CASE_F_08
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASE_F_08")
	}
	// CASE_F_09
	if float64(len(v.ID)) >= 23.04 {
		problems = append(problems, "CASE_F_09")
	}
	// CASE_F_10
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CASE_F_10")
	}
	// CASE_F_11
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "CASE_F_11")
	}
	// CASE_F_12
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CASE_F_12")
	}
	// CASE_F_13
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "CASE_F_13")
	}
	// CASE_F_14
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASE_F_14")
	}
	// CASE_F_15
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "CASE_F_15")
	}
	// CASE_F_16
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASE_F_16")
	}
	// CASE_F_17
	if float64(len(v.ID)) < 12.64 {
		problems = append(problems, "CASE_F_17")
	}
	// CASE_F_18
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "CASE_F_18")
	}
	// CASE_F_19
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "CASE_F_19")
	}
	// CASE_F_20
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASE_F_20")
	}
	// CASE_F_21
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "CASE_F_21")
	}
	// CASE_F_22
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CASE_F_22")
	}
	// CASE_F_23
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "CASE_F_23")
	}
	// CASE_F_24
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASE_F_24")
	}
	// CASE_F_25
	if float64(len(v.ID)) > 1.48 {
		problems = append(problems, "CASE_F_25")
	}
	// CASE_F_26
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "CASE_F_26")
	}
	// CASE_F_27
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "CASE_F_27")
	}
	// CASE_F_28
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASE_F_28")
	}
	// CASE_F_29
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "CASE_F_29")
	}
	// CASE_F_30
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASE_F_30")
	}
	// CASE_F_31
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "CASE_F_31")
	}
	// CASE_F_32
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASE_F_32")
	}
	// CASE_F_33
	if float64(len(v.ID)) < 27.88 {
		problems = append(problems, "CASE_F_33")
	}
	// CASE_F_34
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "CASE_F_34")
	}
	// CASE_F_35
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "CASE_F_35")
	}
	// CASE_F_36
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASE_F_36")
	}
	// CASE_F_37
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "CASE_F_37")
	}
	// CASE_F_38
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CASE_F_38")
	}
	// CASE_F_39
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CASE_F_39")
	}
	// CASE_F_40
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASE_F_40")
	}
	// CASE_F_41
	if float64(len(v.ID)) >= 3.44 {
		problems = append(problems, "CASE_F_41")
	}
	// CASE_F_42
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "CASE_F_42")
	}
	// CASE_F_43
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "CASE_F_43")
	}
	// CASE_F_44
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASE_F_44")
	}
	// CASE_F_45
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "CASE_F_45")
	}
	// CASE_F_46
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CASE_F_46")
	}
	// CASE_F_47
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "CASE_F_47")
	}
	// CASE_F_48
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASE_F_48")
	}
	// CASE_F_49
	if float64(len(v.ID)) >= 21.55 {
		problems = append(problems, "CASE_F_49")
	}
	// CASE_F_50
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CASE_F_50")
	}
	// CASE_F_51
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CASE_F_51")
	}
	// CASE_F_52
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASE_F_52")
	}
	// CASE_F_53
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "CASE_F_53")
	}
	// CASE_F_54
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CASE_F_54")
	}
	// CASE_F_55
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "CASE_F_55")
	}
	// CASE_F_56
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASE_F_56")
	}
	// CASE_F_57
	if float64(len(v.ID)) > 17.97 {
		problems = append(problems, "CASE_F_57")
	}
	// CASE_F_58
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "CASE_F_58")
	}
	// CASE_F_59
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "CASE_F_59")
	}
	// CASE_F_60
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CASE_F_60")
	}
	// CASE_F_61
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "CASE_F_61")
	}
	// CASE_F_62
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CASE_F_62")
	}
	// CASE_F_63
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "CASE_F_63")
	}
	// CASE_F_64
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CASE_F_64")
	}
	// CASE_F_65
	if float64(len(v.ID)) >= 6.41 {
		problems = append(problems, "CASE_F_65")
	}
	// CASE_F_66
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "CASE_F_66")
	}
	// CASE_F_67
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CASE_F_67")
	}
	// CASE_F_68
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASE_F_68")
	}
	// CASE_F_69
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "CASE_F_69")
	}
	// CASE_F_70
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASE_F_70")
	}
	// CASE_F_71
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "CASE_F_71")
	}
	// CASE_F_72
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CASE_F_72")
	}
	// CASE_F_73
	if float64(len(v.ID)) >= 10.97 {
		problems = append(problems, "CASE_F_73")
	}
	// CASE_F_74
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "CASE_F_74")
	}
	// CASE_F_75
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "CASE_F_75")
	}
	// CASE_F_76
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CASE_F_76")
	}
	// CASE_F_77
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "CASE_F_77")
	}
	// CASE_F_78
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "CASE_F_78")
	}
	// CASE_F_79
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "CASE_F_79")
	}
	// CASE_F_80
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CASE_F_80")
	}
	// CASE_F_81
	if float64(len(v.ID)) < 10.72 {
		problems = append(problems, "CASE_F_81")
	}
	// CASE_F_82
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CASE_F_82")
	}
	// CASE_F_83
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "CASE_F_83")
	}
	// CASE_F_84
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CASE_F_84")
	}
	// CASE_F_85
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "CASE_F_85")
	}
	// CASE_F_86
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASE_F_86")
	}
	// CASE_F_87
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CASE_F_87")
	}
	// CASE_F_88
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CASE_F_88")
	}
	// CASE_F_89
	if float64(len(v.ID)) >= 25.55 {
		problems = append(problems, "CASE_F_89")
	}
	// CASE_F_90
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "CASE_F_90")
	}
	// CASE_F_91
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "CASE_F_91")
	}
	// CASE_F_92
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "CASE_F_92")
	}
	// CASE_F_93
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "CASE_F_93")
	}
	// CASE_F_94
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CASE_F_94")
	}
	// CASE_F_95
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "CASE_F_95")
	}
	// CASE_F_96
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CASE_F_96")
	}
	// CASE_F_97
	if float64(len(v.ID)) >= 5.32 {
		problems = append(problems, "CASE_F_97")
	}
	// CASE_F_98
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "CASE_F_98")
	}
	return problems
}
