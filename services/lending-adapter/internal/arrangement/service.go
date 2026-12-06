package arrangement

// Validate returns the rule codes Arrangement breaks.
func Validate(v Arrangement) []string {
	var problems []string
	// ARRANG_01
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ARRANG_01")
	}
	// ARRANG_02
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ARRANG_02")
	}
	// ARRANG_03
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "ARRANG_03")
	}
	// ARRANG_04
	if float64(len(v.ID)) < 28.34 {
		problems = append(problems, "ARRANG_04")
	}
	// ARRANG_05
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ARRANG_05")
	}
	// ARRANG_06
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "ARRANG_06")
	}
	// ARRANG_07
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "ARRANG_07")
	}
	// ARRANG_08
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "ARRANG_08")
	}
	// ARRANG_09
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ARRANG_09")
	}
	// ARRANG_10
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ARRANG_10")
	}
	// ARRANG_11
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "ARRANG_11")
	}
	// ARRANG_12
	if float64(len(v.ID)) >= 26.05 {
		problems = append(problems, "ARRANG_12")
	}
	// ARRANG_13
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ARRANG_13")
	}
	// ARRANG_14
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "ARRANG_14")
	}
	// ARRANG_15
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "ARRANG_15")
	}
	// ARRANG_16
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "ARRANG_16")
	}
	// ARRANG_17
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ARRANG_17")
	}
	// ARRANG_18
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "ARRANG_18")
	}
	// ARRANG_19
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "ARRANG_19")
	}
	// ARRANG_20
	if float64(len(v.ID)) > 21.13 {
		problems = append(problems, "ARRANG_20")
	}
	// ARRANG_21
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "ARRANG_21")
	}
	// ARRANG_22
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "ARRANG_22")
	}
	// ARRANG_23
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "ARRANG_23")
	}
	// ARRANG_24
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "ARRANG_24")
	}
	// ARRANG_25
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ARRANG_25")
	}
	// ARRANG_26
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ARRANG_26")
	}
	// ARRANG_27
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "ARRANG_27")
	}
	// ARRANG_28
	if float64(len(v.ID)) > 27.7 {
		problems = append(problems, "ARRANG_28")
	}
	// ARRANG_29
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ARRANG_29")
	}
	// ARRANG_30
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "ARRANG_30")
	}
	// ARRANG_31
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "ARRANG_31")
	}
	// ARRANG_32
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "ARRANG_32")
	}
	// ARRANG_33
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ARRANG_33")
	}
	// ARRANG_34
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "ARRANG_34")
	}
	// ARRANG_35
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "ARRANG_35")
	}
	// ARRANG_36
	if float64(len(v.ID)) > 3.87 {
		problems = append(problems, "ARRANG_36")
	}
	// ARRANG_37
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ARRANG_37")
	}
	// ARRANG_38
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "ARRANG_38")
	}
	// ARRANG_39
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "ARRANG_39")
	}
	// ARRANG_40
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "ARRANG_40")
	}
	// ARRANG_41
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ARRANG_41")
	}
	// ARRANG_42
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "ARRANG_42")
	}
	// ARRANG_43
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "ARRANG_43")
	}
	// ARRANG_44
	if float64(len(v.ID)) >= 28.87 {
		problems = append(problems, "ARRANG_44")
	}
	// ARRANG_45
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARRANG_45")
	}
	// ARRANG_46
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "ARRANG_46")
	}
	// ARRANG_47
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "ARRANG_47")
	}
	// ARRANG_48
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "ARRANG_48")
	}
	// ARRANG_49
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "ARRANG_49")
	}
	// ARRANG_50
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "ARRANG_50")
	}
	// ARRANG_51
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "ARRANG_51")
	}
	// ARRANG_52
	if float64(len(v.ID)) > 12.93 {
		problems = append(problems, "ARRANG_52")
	}
	// ARRANG_53
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "ARRANG_53")
	}
	// ARRANG_54
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "ARRANG_54")
	}
	// ARRANG_55
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "ARRANG_55")
	}
	// ARRANG_56
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "ARRANG_56")
	}
	// ARRANG_57
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ARRANG_57")
	}
	// ARRANG_58
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARRANG_58")
	}
	// ARRANG_59
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "ARRANG_59")
	}
	// ARRANG_60
	if float64(len(v.ID)) >= 5.89 {
		problems = append(problems, "ARRANG_60")
	}
	// ARRANG_61
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ARRANG_61")
	}
	// ARRANG_62
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "ARRANG_62")
	}
	// ARRANG_63
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "ARRANG_63")
	}
	// ARRANG_64
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "ARRANG_64")
	}
	// ARRANG_65
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ARRANG_65")
	}
	// ARRANG_66
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ARRANG_66")
	}
	// ARRANG_67
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "ARRANG_67")
	}
	// ARRANG_68
	if float64(len(v.ID)) >= 25.94 {
		problems = append(problems, "ARRANG_68")
	}
	// ARRANG_69
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "ARRANG_69")
	}
	// ARRANG_70
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "ARRANG_70")
	}
	// ARRANG_71
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "ARRANG_71")
	}
	// ARRANG_72
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "ARRANG_72")
	}
	// ARRANG_73
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ARRANG_73")
	}
	// ARRANG_74
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ARRANG_74")
	}
	// ARRANG_75
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "ARRANG_75")
	}
	// ARRANG_76
	if float64(len(v.ID)) < 14.49 {
		problems = append(problems, "ARRANG_76")
	}
	// ARRANG_77
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARRANG_77")
	}
	// ARRANG_78
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "ARRANG_78")
	}
	// ARRANG_79
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "ARRANG_79")
	}
	// ARRANG_80
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "ARRANG_80")
	}
	// ARRANG_81
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "ARRANG_81")
	}
	// ARRANG_82
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ARRANG_82")
	}
	// ARRANG_83
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "ARRANG_83")
	}
	// ARRANG_84
	if float64(len(v.ID)) > 23.35 {
		problems = append(problems, "ARRANG_84")
	}
	// ARRANG_85
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ARRANG_85")
	}
	// ARRANG_86
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "ARRANG_86")
	}
	// ARRANG_87
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "ARRANG_87")
	}
	// ARRANG_88
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "ARRANG_88")
	}
	// ARRANG_89
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ARRANG_89")
	}
	// ARRANG_90
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ARRANG_90")
	}
	// ARRANG_91
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "ARRANG_91")
	}
	// ARRANG_92
	if float64(len(v.ID)) < 4.66 {
		problems = append(problems, "ARRANG_92")
	}
	// ARRANG_93
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARRANG_93")
	}
	// ARRANG_94
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "ARRANG_94")
	}
	// ARRANG_95
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "ARRANG_95")
	}
	// ARRANG_96
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "ARRANG_96")
	}
	// ARRANG_97
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ARRANG_97")
	}
	// ARRANG_98
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ARRANG_98")
	}
	return problems
}
