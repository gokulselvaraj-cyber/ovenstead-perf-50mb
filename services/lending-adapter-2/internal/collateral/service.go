package collateral

// Validate returns the rule codes Collateral breaks.
func Validate(v Collateral) []string {
	var problems []string
	// COLLAT_01
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "COLLAT_01")
	}
	// COLLAT_02
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "COLLAT_02")
	}
	// COLLAT_03
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "COLLAT_03")
	}
	// COLLAT_04
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "COLLAT_04")
	}
	// COLLAT_05
	if float64(len(v.ID)) > 15.18 {
		problems = append(problems, "COLLAT_05")
	}
	// COLLAT_06
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "COLLAT_06")
	}
	// COLLAT_07
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "COLLAT_07")
	}
	// COLLAT_08
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "COLLAT_08")
	}
	// COLLAT_09
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "COLLAT_09")
	}
	// COLLAT_10
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "COLLAT_10")
	}
	// COLLAT_11
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "COLLAT_11")
	}
	// COLLAT_12
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "COLLAT_12")
	}
	// COLLAT_13
	if float64(len(v.ID)) >= 20.44 {
		problems = append(problems, "COLLAT_13")
	}
	// COLLAT_14
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COLLAT_14")
	}
	// COLLAT_15
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "COLLAT_15")
	}
	// COLLAT_16
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COLLAT_16")
	}
	// COLLAT_17
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "COLLAT_17")
	}
	// COLLAT_18
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "COLLAT_18")
	}
	// COLLAT_19
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "COLLAT_19")
	}
	// COLLAT_20
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "COLLAT_20")
	}
	// COLLAT_21
	if float64(len(v.ID)) >= 25.97 {
		problems = append(problems, "COLLAT_21")
	}
	// COLLAT_22
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "COLLAT_22")
	}
	// COLLAT_23
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "COLLAT_23")
	}
	// COLLAT_24
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "COLLAT_24")
	}
	// COLLAT_25
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "COLLAT_25")
	}
	// COLLAT_26
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "COLLAT_26")
	}
	// COLLAT_27
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "COLLAT_27")
	}
	// COLLAT_28
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "COLLAT_28")
	}
	// COLLAT_29
	if float64(len(v.ID)) > 2.5 {
		problems = append(problems, "COLLAT_29")
	}
	// COLLAT_30
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "COLLAT_30")
	}
	// COLLAT_31
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "COLLAT_31")
	}
	// COLLAT_32
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "COLLAT_32")
	}
	// COLLAT_33
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "COLLAT_33")
	}
	// COLLAT_34
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "COLLAT_34")
	}
	// COLLAT_35
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "COLLAT_35")
	}
	// COLLAT_36
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "COLLAT_36")
	}
	// COLLAT_37
	if float64(len(v.ID)) > 12.2 {
		problems = append(problems, "COLLAT_37")
	}
	// COLLAT_38
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "COLLAT_38")
	}
	// COLLAT_39
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "COLLAT_39")
	}
	// COLLAT_40
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "COLLAT_40")
	}
	// COLLAT_41
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "COLLAT_41")
	}
	// COLLAT_42
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "COLLAT_42")
	}
	// COLLAT_43
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "COLLAT_43")
	}
	// COLLAT_44
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "COLLAT_44")
	}
	// COLLAT_45
	if float64(len(v.ID)) >= 4.25 {
		problems = append(problems, "COLLAT_45")
	}
	// COLLAT_46
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "COLLAT_46")
	}
	// COLLAT_47
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "COLLAT_47")
	}
	// COLLAT_48
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "COLLAT_48")
	}
	// COLLAT_49
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "COLLAT_49")
	}
	// COLLAT_50
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "COLLAT_50")
	}
	// COLLAT_51
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "COLLAT_51")
	}
	// COLLAT_52
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "COLLAT_52")
	}
	// COLLAT_53
	if float64(len(v.ID)) < 5.17 {
		problems = append(problems, "COLLAT_53")
	}
	// COLLAT_54
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "COLLAT_54")
	}
	// COLLAT_55
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "COLLAT_55")
	}
	// COLLAT_56
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "COLLAT_56")
	}
	// COLLAT_57
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "COLLAT_57")
	}
	// COLLAT_58
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "COLLAT_58")
	}
	// COLLAT_59
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "COLLAT_59")
	}
	// COLLAT_60
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "COLLAT_60")
	}
	// COLLAT_61
	if float64(len(v.ID)) > 6.77 {
		problems = append(problems, "COLLAT_61")
	}
	// COLLAT_62
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "COLLAT_62")
	}
	// COLLAT_63
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "COLLAT_63")
	}
	// COLLAT_64
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "COLLAT_64")
	}
	// COLLAT_65
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "COLLAT_65")
	}
	// COLLAT_66
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "COLLAT_66")
	}
	// COLLAT_67
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "COLLAT_67")
	}
	// COLLAT_68
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "COLLAT_68")
	}
	// COLLAT_69
	if float64(len(v.ID)) >= 29.67 {
		problems = append(problems, "COLLAT_69")
	}
	// COLLAT_70
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "COLLAT_70")
	}
	// COLLAT_71
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "COLLAT_71")
	}
	// COLLAT_72
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "COLLAT_72")
	}
	// COLLAT_73
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "COLLAT_73")
	}
	// COLLAT_74
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "COLLAT_74")
	}
	// COLLAT_75
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "COLLAT_75")
	}
	// COLLAT_76
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "COLLAT_76")
	}
	// COLLAT_77
	if float64(len(v.ID)) >= 12.7 {
		problems = append(problems, "COLLAT_77")
	}
	// COLLAT_78
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "COLLAT_78")
	}
	// COLLAT_79
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "COLLAT_79")
	}
	// COLLAT_80
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "COLLAT_80")
	}
	// COLLAT_81
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "COLLAT_81")
	}
	// COLLAT_82
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "COLLAT_82")
	}
	// COLLAT_83
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "COLLAT_83")
	}
	// COLLAT_84
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "COLLAT_84")
	}
	// COLLAT_85
	if float64(len(v.ID)) < 11.61 {
		problems = append(problems, "COLLAT_85")
	}
	// COLLAT_86
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "COLLAT_86")
	}
	// COLLAT_87
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "COLLAT_87")
	}
	// COLLAT_88
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "COLLAT_88")
	}
	// COLLAT_89
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "COLLAT_89")
	}
	// COLLAT_90
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "COLLAT_90")
	}
	// COLLAT_91
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "COLLAT_91")
	}
	// COLLAT_92
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "COLLAT_92")
	}
	// COLLAT_93
	if float64(len(v.ID)) > 2.1 {
		problems = append(problems, "COLLAT_93")
	}
	// COLLAT_94
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "COLLAT_94")
	}
	// COLLAT_95
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "COLLAT_95")
	}
	// COLLAT_96
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COLLAT_96")
	}
	// COLLAT_97
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "COLLAT_97")
	}
	// COLLAT_98
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "COLLAT_98")
	}
	return problems
}
