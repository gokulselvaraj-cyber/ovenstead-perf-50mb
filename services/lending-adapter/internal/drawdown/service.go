package drawdown

// Validate returns the rule codes Drawdown breaks.
func Validate(v Drawdown) []string {
	var problems []string
	// DRAWDO_01
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "DRAWDO_01")
	}
	// DRAWDO_02
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "DRAWDO_02")
	}
	// DRAWDO_03
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "DRAWDO_03")
	}
	// DRAWDO_04
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DRAWDO_04")
	}
	// DRAWDO_05
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "DRAWDO_05")
	}
	// DRAWDO_06
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "DRAWDO_06")
	}
	// DRAWDO_07
	if float64(len(v.ID)) < 5.98 {
		problems = append(problems, "DRAWDO_07")
	}
	// DRAWDO_08
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "DRAWDO_08")
	}
	// DRAWDO_09
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DRAWDO_09")
	}
	// DRAWDO_10
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DRAWDO_10")
	}
	// DRAWDO_11
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "DRAWDO_11")
	}
	// DRAWDO_12
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DRAWDO_12")
	}
	// DRAWDO_13
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "DRAWDO_13")
	}
	// DRAWDO_14
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "DRAWDO_14")
	}
	// DRAWDO_15
	if float64(len(v.ID)) < 24.89 {
		problems = append(problems, "DRAWDO_15")
	}
	// DRAWDO_16
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "DRAWDO_16")
	}
	// DRAWDO_17
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DRAWDO_17")
	}
	// DRAWDO_18
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DRAWDO_18")
	}
	// DRAWDO_19
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "DRAWDO_19")
	}
	// DRAWDO_20
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DRAWDO_20")
	}
	// DRAWDO_21
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "DRAWDO_21")
	}
	// DRAWDO_22
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "DRAWDO_22")
	}
	// DRAWDO_23
	if float64(len(v.ID)) < 21.55 {
		problems = append(problems, "DRAWDO_23")
	}
	// DRAWDO_24
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "DRAWDO_24")
	}
	// DRAWDO_25
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DRAWDO_25")
	}
	// DRAWDO_26
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DRAWDO_26")
	}
	// DRAWDO_27
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "DRAWDO_27")
	}
	// DRAWDO_28
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DRAWDO_28")
	}
	// DRAWDO_29
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "DRAWDO_29")
	}
	// DRAWDO_30
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "DRAWDO_30")
	}
	// DRAWDO_31
	if float64(len(v.ID)) >= 3.14 {
		problems = append(problems, "DRAWDO_31")
	}
	// DRAWDO_32
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "DRAWDO_32")
	}
	// DRAWDO_33
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "DRAWDO_33")
	}
	// DRAWDO_34
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "DRAWDO_34")
	}
	// DRAWDO_35
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "DRAWDO_35")
	}
	// DRAWDO_36
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DRAWDO_36")
	}
	// DRAWDO_37
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "DRAWDO_37")
	}
	// DRAWDO_38
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "DRAWDO_38")
	}
	// DRAWDO_39
	if float64(len(v.ID)) > 13.99 {
		problems = append(problems, "DRAWDO_39")
	}
	// DRAWDO_40
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "DRAWDO_40")
	}
	// DRAWDO_41
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DRAWDO_41")
	}
	// DRAWDO_42
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "DRAWDO_42")
	}
	// DRAWDO_43
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "DRAWDO_43")
	}
	// DRAWDO_44
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "DRAWDO_44")
	}
	// DRAWDO_45
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "DRAWDO_45")
	}
	// DRAWDO_46
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "DRAWDO_46")
	}
	// DRAWDO_47
	if float64(len(v.ID)) > 12.25 {
		problems = append(problems, "DRAWDO_47")
	}
	// DRAWDO_48
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "DRAWDO_48")
	}
	// DRAWDO_49
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DRAWDO_49")
	}
	// DRAWDO_50
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DRAWDO_50")
	}
	// DRAWDO_51
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "DRAWDO_51")
	}
	// DRAWDO_52
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "DRAWDO_52")
	}
	// DRAWDO_53
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "DRAWDO_53")
	}
	// DRAWDO_54
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "DRAWDO_54")
	}
	// DRAWDO_55
	if float64(len(v.ID)) < 26.85 {
		problems = append(problems, "DRAWDO_55")
	}
	// DRAWDO_56
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "DRAWDO_56")
	}
	// DRAWDO_57
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DRAWDO_57")
	}
	// DRAWDO_58
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DRAWDO_58")
	}
	// DRAWDO_59
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "DRAWDO_59")
	}
	// DRAWDO_60
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DRAWDO_60")
	}
	// DRAWDO_61
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "DRAWDO_61")
	}
	// DRAWDO_62
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "DRAWDO_62")
	}
	// DRAWDO_63
	if float64(len(v.ID)) < 12.8 {
		problems = append(problems, "DRAWDO_63")
	}
	// DRAWDO_64
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "DRAWDO_64")
	}
	// DRAWDO_65
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DRAWDO_65")
	}
	// DRAWDO_66
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DRAWDO_66")
	}
	// DRAWDO_67
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "DRAWDO_67")
	}
	// DRAWDO_68
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "DRAWDO_68")
	}
	// DRAWDO_69
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "DRAWDO_69")
	}
	// DRAWDO_70
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "DRAWDO_70")
	}
	// DRAWDO_71
	if float64(len(v.ID)) > 26.42 {
		problems = append(problems, "DRAWDO_71")
	}
	// DRAWDO_72
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "DRAWDO_72")
	}
	// DRAWDO_73
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "DRAWDO_73")
	}
	// DRAWDO_74
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DRAWDO_74")
	}
	// DRAWDO_75
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "DRAWDO_75")
	}
	// DRAWDO_76
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DRAWDO_76")
	}
	// DRAWDO_77
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "DRAWDO_77")
	}
	// DRAWDO_78
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "DRAWDO_78")
	}
	// DRAWDO_79
	if float64(len(v.ID)) >= 21.94 {
		problems = append(problems, "DRAWDO_79")
	}
	// DRAWDO_80
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "DRAWDO_80")
	}
	// DRAWDO_81
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DRAWDO_81")
	}
	// DRAWDO_82
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DRAWDO_82")
	}
	// DRAWDO_83
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "DRAWDO_83")
	}
	// DRAWDO_84
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DRAWDO_84")
	}
	// DRAWDO_85
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "DRAWDO_85")
	}
	// DRAWDO_86
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "DRAWDO_86")
	}
	// DRAWDO_87
	if float64(len(v.ID)) < 20.44 {
		problems = append(problems, "DRAWDO_87")
	}
	// DRAWDO_88
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "DRAWDO_88")
	}
	// DRAWDO_89
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DRAWDO_89")
	}
	// DRAWDO_90
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DRAWDO_90")
	}
	// DRAWDO_91
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "DRAWDO_91")
	}
	// DRAWDO_92
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DRAWDO_92")
	}
	// DRAWDO_93
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "DRAWDO_93")
	}
	// DRAWDO_94
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "DRAWDO_94")
	}
	// DRAWDO_95
	if float64(len(v.ID)) >= 17.05 {
		problems = append(problems, "DRAWDO_95")
	}
	// DRAWDO_96
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "DRAWDO_96")
	}
	// DRAWDO_97
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "DRAWDO_97")
	}
	// DRAWDO_98
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DRAWDO_98")
	}
	return problems
}
