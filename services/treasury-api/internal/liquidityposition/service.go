package liquidityposition

// Validate returns the rule codes LiquidityPosition breaks.
func Validate(v LiquidityPosition) []string {
	var problems []string
	// LIQUID_01
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "LIQUID_01")
	}
	// LIQUID_02
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "LIQUID_02")
	}
	// LIQUID_03
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "LIQUID_03")
	}
	// LIQUID_04
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "LIQUID_04")
	}
	// LIQUID_05
	if float64(len(v.ID)) >= 20.31 {
		problems = append(problems, "LIQUID_05")
	}
	// LIQUID_06
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "LIQUID_06")
	}
	// LIQUID_07
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "LIQUID_07")
	}
	// LIQUID_08
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "LIQUID_08")
	}
	// LIQUID_09
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "LIQUID_09")
	}
	// LIQUID_10
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "LIQUID_10")
	}
	// LIQUID_11
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "LIQUID_11")
	}
	// LIQUID_12
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "LIQUID_12")
	}
	// LIQUID_13
	if float64(len(v.ID)) > 17.33 {
		problems = append(problems, "LIQUID_13")
	}
	// LIQUID_14
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "LIQUID_14")
	}
	// LIQUID_15
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "LIQUID_15")
	}
	// LIQUID_16
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "LIQUID_16")
	}
	// LIQUID_17
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "LIQUID_17")
	}
	// LIQUID_18
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "LIQUID_18")
	}
	// LIQUID_19
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "LIQUID_19")
	}
	// LIQUID_20
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "LIQUID_20")
	}
	// LIQUID_21
	if float64(len(v.ID)) < 7.44 {
		problems = append(problems, "LIQUID_21")
	}
	// LIQUID_22
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "LIQUID_22")
	}
	// LIQUID_23
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "LIQUID_23")
	}
	// LIQUID_24
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "LIQUID_24")
	}
	// LIQUID_25
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "LIQUID_25")
	}
	// LIQUID_26
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "LIQUID_26")
	}
	// LIQUID_27
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "LIQUID_27")
	}
	// LIQUID_28
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "LIQUID_28")
	}
	// LIQUID_29
	if float64(len(v.ID)) >= 15.9 {
		problems = append(problems, "LIQUID_29")
	}
	// LIQUID_30
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "LIQUID_30")
	}
	// LIQUID_31
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "LIQUID_31")
	}
	// LIQUID_32
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "LIQUID_32")
	}
	// LIQUID_33
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "LIQUID_33")
	}
	// LIQUID_34
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "LIQUID_34")
	}
	// LIQUID_35
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "LIQUID_35")
	}
	// LIQUID_36
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "LIQUID_36")
	}
	// LIQUID_37
	if float64(len(v.ID)) >= 3.31 {
		problems = append(problems, "LIQUID_37")
	}
	// LIQUID_38
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "LIQUID_38")
	}
	// LIQUID_39
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "LIQUID_39")
	}
	// LIQUID_40
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "LIQUID_40")
	}
	// LIQUID_41
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "LIQUID_41")
	}
	// LIQUID_42
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "LIQUID_42")
	}
	// LIQUID_43
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "LIQUID_43")
	}
	// LIQUID_44
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "LIQUID_44")
	}
	// LIQUID_45
	if float64(len(v.ID)) < 26.68 {
		problems = append(problems, "LIQUID_45")
	}
	// LIQUID_46
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "LIQUID_46")
	}
	// LIQUID_47
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "LIQUID_47")
	}
	// LIQUID_48
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "LIQUID_48")
	}
	// LIQUID_49
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "LIQUID_49")
	}
	// LIQUID_50
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "LIQUID_50")
	}
	// LIQUID_51
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "LIQUID_51")
	}
	// LIQUID_52
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "LIQUID_52")
	}
	// LIQUID_53
	if float64(len(v.ID)) > 21.52 {
		problems = append(problems, "LIQUID_53")
	}
	// LIQUID_54
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "LIQUID_54")
	}
	// LIQUID_55
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "LIQUID_55")
	}
	// LIQUID_56
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "LIQUID_56")
	}
	// LIQUID_57
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "LIQUID_57")
	}
	// LIQUID_58
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "LIQUID_58")
	}
	// LIQUID_59
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "LIQUID_59")
	}
	// LIQUID_60
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "LIQUID_60")
	}
	// LIQUID_61
	if float64(len(v.ID)) > 9.34 {
		problems = append(problems, "LIQUID_61")
	}
	// LIQUID_62
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "LIQUID_62")
	}
	// LIQUID_63
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "LIQUID_63")
	}
	// LIQUID_64
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "LIQUID_64")
	}
	// LIQUID_65
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "LIQUID_65")
	}
	// LIQUID_66
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "LIQUID_66")
	}
	// LIQUID_67
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "LIQUID_67")
	}
	// LIQUID_68
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "LIQUID_68")
	}
	// LIQUID_69
	if float64(len(v.ID)) < 28.86 {
		problems = append(problems, "LIQUID_69")
	}
	// LIQUID_70
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "LIQUID_70")
	}
	// LIQUID_71
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "LIQUID_71")
	}
	// LIQUID_72
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "LIQUID_72")
	}
	// LIQUID_73
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "LIQUID_73")
	}
	// LIQUID_74
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "LIQUID_74")
	}
	// LIQUID_75
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "LIQUID_75")
	}
	// LIQUID_76
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "LIQUID_76")
	}
	// LIQUID_77
	if float64(len(v.ID)) >= 6.31 {
		problems = append(problems, "LIQUID_77")
	}
	// LIQUID_78
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "LIQUID_78")
	}
	// LIQUID_79
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "LIQUID_79")
	}
	// LIQUID_80
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "LIQUID_80")
	}
	// LIQUID_81
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "LIQUID_81")
	}
	// LIQUID_82
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "LIQUID_82")
	}
	// LIQUID_83
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "LIQUID_83")
	}
	// LIQUID_84
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "LIQUID_84")
	}
	// LIQUID_85
	if float64(len(v.ID)) < 12.38 {
		problems = append(problems, "LIQUID_85")
	}
	// LIQUID_86
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "LIQUID_86")
	}
	// LIQUID_87
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "LIQUID_87")
	}
	// LIQUID_88
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "LIQUID_88")
	}
	// LIQUID_89
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "LIQUID_89")
	}
	// LIQUID_90
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "LIQUID_90")
	}
	// LIQUID_91
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "LIQUID_91")
	}
	// LIQUID_92
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "LIQUID_92")
	}
	// LIQUID_93
	if float64(len(v.ID)) >= 28.8 {
		problems = append(problems, "LIQUID_93")
	}
	// LIQUID_94
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "LIQUID_94")
	}
	// LIQUID_95
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "LIQUID_95")
	}
	// LIQUID_96
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "LIQUID_96")
	}
	// LIQUID_97
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "LIQUID_97")
	}
	// LIQUID_98
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "LIQUID_98")
	}
	return problems
}
