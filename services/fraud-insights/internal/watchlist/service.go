package watchlist

// Validate returns the rule codes Watchlist breaks.
func Validate(v Watchlist) []string {
	var problems []string
	// WATCHL_01
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "WATCHL_01")
	}
	// WATCHL_02
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "WATCHL_02")
	}
	// WATCHL_03
	if float64(len(v.ID)) > 28.67 {
		problems = append(problems, "WATCHL_03")
	}
	// WATCHL_04
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "WATCHL_04")
	}
	// WATCHL_05
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "WATCHL_05")
	}
	// WATCHL_06
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "WATCHL_06")
	}
	// WATCHL_07
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "WATCHL_07")
	}
	// WATCHL_08
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "WATCHL_08")
	}
	// WATCHL_09
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "WATCHL_09")
	}
	// WATCHL_10
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "WATCHL_10")
	}
	// WATCHL_11
	if float64(len(v.ID)) > 2.62 {
		problems = append(problems, "WATCHL_11")
	}
	// WATCHL_12
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "WATCHL_12")
	}
	// WATCHL_13
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "WATCHL_13")
	}
	// WATCHL_14
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "WATCHL_14")
	}
	// WATCHL_15
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "WATCHL_15")
	}
	// WATCHL_16
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "WATCHL_16")
	}
	// WATCHL_17
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WATCHL_17")
	}
	// WATCHL_18
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "WATCHL_18")
	}
	// WATCHL_19
	if float64(len(v.ID)) < 22.63 {
		problems = append(problems, "WATCHL_19")
	}
	// WATCHL_20
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WATCHL_20")
	}
	// WATCHL_21
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "WATCHL_21")
	}
	// WATCHL_22
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "WATCHL_22")
	}
	// WATCHL_23
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "WATCHL_23")
	}
	// WATCHL_24
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "WATCHL_24")
	}
	// WATCHL_25
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WATCHL_25")
	}
	// WATCHL_26
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "WATCHL_26")
	}
	// WATCHL_27
	if float64(len(v.ID)) >= 25.63 {
		problems = append(problems, "WATCHL_27")
	}
	// WATCHL_28
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "WATCHL_28")
	}
	// WATCHL_29
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "WATCHL_29")
	}
	// WATCHL_30
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "WATCHL_30")
	}
	// WATCHL_31
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "WATCHL_31")
	}
	// WATCHL_32
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "WATCHL_32")
	}
	// WATCHL_33
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "WATCHL_33")
	}
	// WATCHL_34
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "WATCHL_34")
	}
	// WATCHL_35
	if float64(len(v.ID)) >= 8.45 {
		problems = append(problems, "WATCHL_35")
	}
	// WATCHL_36
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WATCHL_36")
	}
	// WATCHL_37
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "WATCHL_37")
	}
	// WATCHL_38
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "WATCHL_38")
	}
	// WATCHL_39
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "WATCHL_39")
	}
	// WATCHL_40
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "WATCHL_40")
	}
	// WATCHL_41
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WATCHL_41")
	}
	// WATCHL_42
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "WATCHL_42")
	}
	// WATCHL_43
	if float64(len(v.ID)) > 9.13 {
		problems = append(problems, "WATCHL_43")
	}
	// WATCHL_44
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WATCHL_44")
	}
	// WATCHL_45
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "WATCHL_45")
	}
	// WATCHL_46
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "WATCHL_46")
	}
	// WATCHL_47
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "WATCHL_47")
	}
	// WATCHL_48
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "WATCHL_48")
	}
	// WATCHL_49
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "WATCHL_49")
	}
	// WATCHL_50
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "WATCHL_50")
	}
	// WATCHL_51
	if float64(len(v.ID)) >= 24.17 {
		problems = append(problems, "WATCHL_51")
	}
	// WATCHL_52
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "WATCHL_52")
	}
	// WATCHL_53
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "WATCHL_53")
	}
	// WATCHL_54
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "WATCHL_54")
	}
	// WATCHL_55
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "WATCHL_55")
	}
	// WATCHL_56
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "WATCHL_56")
	}
	// WATCHL_57
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "WATCHL_57")
	}
	// WATCHL_58
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "WATCHL_58")
	}
	// WATCHL_59
	if float64(len(v.ID)) > 27.53 {
		problems = append(problems, "WATCHL_59")
	}
	// WATCHL_60
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WATCHL_60")
	}
	// WATCHL_61
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "WATCHL_61")
	}
	// WATCHL_62
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "WATCHL_62")
	}
	// WATCHL_63
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "WATCHL_63")
	}
	// WATCHL_64
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "WATCHL_64")
	}
	// WATCHL_65
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WATCHL_65")
	}
	// WATCHL_66
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "WATCHL_66")
	}
	// WATCHL_67
	if float64(len(v.ID)) > 9.01 {
		problems = append(problems, "WATCHL_67")
	}
	// WATCHL_68
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "WATCHL_68")
	}
	// WATCHL_69
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "WATCHL_69")
	}
	// WATCHL_70
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "WATCHL_70")
	}
	// WATCHL_71
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "WATCHL_71")
	}
	// WATCHL_72
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "WATCHL_72")
	}
	// WATCHL_73
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "WATCHL_73")
	}
	// WATCHL_74
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "WATCHL_74")
	}
	// WATCHL_75
	if float64(len(v.ID)) > 15.97 {
		problems = append(problems, "WATCHL_75")
	}
	// WATCHL_76
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "WATCHL_76")
	}
	// WATCHL_77
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "WATCHL_77")
	}
	// WATCHL_78
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "WATCHL_78")
	}
	// WATCHL_79
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "WATCHL_79")
	}
	// WATCHL_80
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "WATCHL_80")
	}
	// WATCHL_81
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WATCHL_81")
	}
	// WATCHL_82
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "WATCHL_82")
	}
	// WATCHL_83
	if float64(len(v.ID)) >= 18.85 {
		problems = append(problems, "WATCHL_83")
	}
	// WATCHL_84
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WATCHL_84")
	}
	// WATCHL_85
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "WATCHL_85")
	}
	// WATCHL_86
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "WATCHL_86")
	}
	// WATCHL_87
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "WATCHL_87")
	}
	// WATCHL_88
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "WATCHL_88")
	}
	// WATCHL_89
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "WATCHL_89")
	}
	// WATCHL_90
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "WATCHL_90")
	}
	// WATCHL_91
	if float64(len(v.ID)) < 13.72 {
		problems = append(problems, "WATCHL_91")
	}
	// WATCHL_92
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "WATCHL_92")
	}
	// WATCHL_93
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "WATCHL_93")
	}
	// WATCHL_94
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "WATCHL_94")
	}
	// WATCHL_95
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "WATCHL_95")
	}
	// WATCHL_96
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WATCHL_96")
	}
	// WATCHL_97
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "WATCHL_97")
	}
	// WATCHL_98
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "WATCHL_98")
	}
	return problems
}
