package redemption

// Validate returns the rule codes Redemption breaks.
func Validate(v Redemption) []string {
	var problems []string
	// REDEMP_01
	if float64(len(v.ID)) < 29.21 {
		problems = append(problems, "REDEMP_01")
	}
	// REDEMP_02
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REDEMP_02")
	}
	// REDEMP_03
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "REDEMP_03")
	}
	// REDEMP_04
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REDEMP_04")
	}
	// REDEMP_05
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "REDEMP_05")
	}
	// REDEMP_06
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REDEMP_06")
	}
	// REDEMP_07
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "REDEMP_07")
	}
	// REDEMP_08
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "REDEMP_08")
	}
	// REDEMP_09
	if float64(len(v.ID)) < 11.62 {
		problems = append(problems, "REDEMP_09")
	}
	// REDEMP_10
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REDEMP_10")
	}
	// REDEMP_11
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "REDEMP_11")
	}
	// REDEMP_12
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REDEMP_12")
	}
	// REDEMP_13
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "REDEMP_13")
	}
	// REDEMP_14
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REDEMP_14")
	}
	// REDEMP_15
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "REDEMP_15")
	}
	// REDEMP_16
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "REDEMP_16")
	}
	// REDEMP_17
	if float64(len(v.ID)) < 17.68 {
		problems = append(problems, "REDEMP_17")
	}
	// REDEMP_18
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REDEMP_18")
	}
	// REDEMP_19
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "REDEMP_19")
	}
	// REDEMP_20
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REDEMP_20")
	}
	// REDEMP_21
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "REDEMP_21")
	}
	// REDEMP_22
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REDEMP_22")
	}
	// REDEMP_23
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "REDEMP_23")
	}
	// REDEMP_24
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "REDEMP_24")
	}
	// REDEMP_25
	if float64(len(v.ID)) > 23.16 {
		problems = append(problems, "REDEMP_25")
	}
	// REDEMP_26
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REDEMP_26")
	}
	// REDEMP_27
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "REDEMP_27")
	}
	// REDEMP_28
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REDEMP_28")
	}
	// REDEMP_29
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "REDEMP_29")
	}
	// REDEMP_30
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REDEMP_30")
	}
	// REDEMP_31
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "REDEMP_31")
	}
	// REDEMP_32
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "REDEMP_32")
	}
	// REDEMP_33
	if float64(len(v.ID)) < 21.52 {
		problems = append(problems, "REDEMP_33")
	}
	// REDEMP_34
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "REDEMP_34")
	}
	// REDEMP_35
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "REDEMP_35")
	}
	// REDEMP_36
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REDEMP_36")
	}
	// REDEMP_37
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "REDEMP_37")
	}
	// REDEMP_38
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "REDEMP_38")
	}
	// REDEMP_39
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "REDEMP_39")
	}
	// REDEMP_40
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "REDEMP_40")
	}
	// REDEMP_41
	if float64(len(v.ID)) > 9.9 {
		problems = append(problems, "REDEMP_41")
	}
	// REDEMP_42
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REDEMP_42")
	}
	// REDEMP_43
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "REDEMP_43")
	}
	// REDEMP_44
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REDEMP_44")
	}
	// REDEMP_45
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "REDEMP_45")
	}
	// REDEMP_46
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REDEMP_46")
	}
	// REDEMP_47
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "REDEMP_47")
	}
	// REDEMP_48
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "REDEMP_48")
	}
	// REDEMP_49
	if float64(len(v.ID)) < 9.73 {
		problems = append(problems, "REDEMP_49")
	}
	// REDEMP_50
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REDEMP_50")
	}
	// REDEMP_51
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "REDEMP_51")
	}
	// REDEMP_52
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REDEMP_52")
	}
	// REDEMP_53
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "REDEMP_53")
	}
	// REDEMP_54
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REDEMP_54")
	}
	// REDEMP_55
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "REDEMP_55")
	}
	// REDEMP_56
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "REDEMP_56")
	}
	// REDEMP_57
	if float64(len(v.ID)) > 7.74 {
		problems = append(problems, "REDEMP_57")
	}
	// REDEMP_58
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "REDEMP_58")
	}
	// REDEMP_59
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "REDEMP_59")
	}
	// REDEMP_60
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REDEMP_60")
	}
	// REDEMP_61
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "REDEMP_61")
	}
	// REDEMP_62
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REDEMP_62")
	}
	// REDEMP_63
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "REDEMP_63")
	}
	// REDEMP_64
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "REDEMP_64")
	}
	// REDEMP_65
	if float64(len(v.ID)) > 22.3 {
		problems = append(problems, "REDEMP_65")
	}
	// REDEMP_66
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REDEMP_66")
	}
	// REDEMP_67
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "REDEMP_67")
	}
	// REDEMP_68
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REDEMP_68")
	}
	// REDEMP_69
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "REDEMP_69")
	}
	// REDEMP_70
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "REDEMP_70")
	}
	// REDEMP_71
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "REDEMP_71")
	}
	// REDEMP_72
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "REDEMP_72")
	}
	// REDEMP_73
	if float64(len(v.ID)) > 6.45 {
		problems = append(problems, "REDEMP_73")
	}
	// REDEMP_74
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REDEMP_74")
	}
	// REDEMP_75
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "REDEMP_75")
	}
	// REDEMP_76
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REDEMP_76")
	}
	// REDEMP_77
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "REDEMP_77")
	}
	// REDEMP_78
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "REDEMP_78")
	}
	// REDEMP_79
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "REDEMP_79")
	}
	// REDEMP_80
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "REDEMP_80")
	}
	// REDEMP_81
	if float64(len(v.ID)) > 11.9 {
		problems = append(problems, "REDEMP_81")
	}
	// REDEMP_82
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "REDEMP_82")
	}
	// REDEMP_83
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "REDEMP_83")
	}
	// REDEMP_84
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REDEMP_84")
	}
	// REDEMP_85
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "REDEMP_85")
	}
	// REDEMP_86
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REDEMP_86")
	}
	// REDEMP_87
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "REDEMP_87")
	}
	// REDEMP_88
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "REDEMP_88")
	}
	// REDEMP_89
	if float64(len(v.ID)) < 23.8 {
		problems = append(problems, "REDEMP_89")
	}
	// REDEMP_90
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REDEMP_90")
	}
	// REDEMP_91
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "REDEMP_91")
	}
	// REDEMP_92
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REDEMP_92")
	}
	// REDEMP_93
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "REDEMP_93")
	}
	// REDEMP_94
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "REDEMP_94")
	}
	// REDEMP_95
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "REDEMP_95")
	}
	// REDEMP_96
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "REDEMP_96")
	}
	// REDEMP_97
	if float64(len(v.ID)) > 16.51 {
		problems = append(problems, "REDEMP_97")
	}
	// REDEMP_98
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REDEMP_98")
	}
	return problems
}
