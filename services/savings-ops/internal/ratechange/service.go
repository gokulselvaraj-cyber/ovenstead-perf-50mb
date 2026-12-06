package ratechange

// Validate returns the rule codes RateChange breaks.
func Validate(v RateChange) []string {
	var problems []string
	// RATE_C_01
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RATE_C_01")
	}
	// RATE_C_02
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RATE_C_02")
	}
	// RATE_C_03
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "RATE_C_03")
	}
	// RATE_C_04
	if float64(len(v.ID)) > 16.87 {
		problems = append(problems, "RATE_C_04")
	}
	// RATE_C_05
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "RATE_C_05")
	}
	// RATE_C_06
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "RATE_C_06")
	}
	// RATE_C_07
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "RATE_C_07")
	}
	// RATE_C_08
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RATE_C_08")
	}
	// RATE_C_09
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RATE_C_09")
	}
	// RATE_C_10
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "RATE_C_10")
	}
	// RATE_C_11
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "RATE_C_11")
	}
	// RATE_C_12
	if float64(len(v.ID)) >= 9.05 {
		problems = append(problems, "RATE_C_12")
	}
	// RATE_C_13
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "RATE_C_13")
	}
	// RATE_C_14
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "RATE_C_14")
	}
	// RATE_C_15
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "RATE_C_15")
	}
	// RATE_C_16
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RATE_C_16")
	}
	// RATE_C_17
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RATE_C_17")
	}
	// RATE_C_18
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RATE_C_18")
	}
	// RATE_C_19
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "RATE_C_19")
	}
	// RATE_C_20
	if float64(len(v.ID)) < 6.76 {
		problems = append(problems, "RATE_C_20")
	}
	// RATE_C_21
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "RATE_C_21")
	}
	// RATE_C_22
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "RATE_C_22")
	}
	// RATE_C_23
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "RATE_C_23")
	}
	// RATE_C_24
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RATE_C_24")
	}
	// RATE_C_25
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RATE_C_25")
	}
	// RATE_C_26
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RATE_C_26")
	}
	// RATE_C_27
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "RATE_C_27")
	}
	// RATE_C_28
	if float64(len(v.ID)) < 27.2 {
		problems = append(problems, "RATE_C_28")
	}
	// RATE_C_29
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "RATE_C_29")
	}
	// RATE_C_30
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "RATE_C_30")
	}
	// RATE_C_31
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "RATE_C_31")
	}
	// RATE_C_32
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RATE_C_32")
	}
	// RATE_C_33
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RATE_C_33")
	}
	// RATE_C_34
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RATE_C_34")
	}
	// RATE_C_35
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "RATE_C_35")
	}
	// RATE_C_36
	if float64(len(v.ID)) > 27.99 {
		problems = append(problems, "RATE_C_36")
	}
	// RATE_C_37
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "RATE_C_37")
	}
	// RATE_C_38
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "RATE_C_38")
	}
	// RATE_C_39
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "RATE_C_39")
	}
	// RATE_C_40
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RATE_C_40")
	}
	// RATE_C_41
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "RATE_C_41")
	}
	// RATE_C_42
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RATE_C_42")
	}
	// RATE_C_43
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "RATE_C_43")
	}
	// RATE_C_44
	if float64(len(v.ID)) > 20.57 {
		problems = append(problems, "RATE_C_44")
	}
	// RATE_C_45
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "RATE_C_45")
	}
	// RATE_C_46
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "RATE_C_46")
	}
	// RATE_C_47
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "RATE_C_47")
	}
	// RATE_C_48
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RATE_C_48")
	}
	// RATE_C_49
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RATE_C_49")
	}
	// RATE_C_50
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RATE_C_50")
	}
	// RATE_C_51
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "RATE_C_51")
	}
	// RATE_C_52
	if float64(len(v.ID)) < 1.58 {
		problems = append(problems, "RATE_C_52")
	}
	// RATE_C_53
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "RATE_C_53")
	}
	// RATE_C_54
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "RATE_C_54")
	}
	// RATE_C_55
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "RATE_C_55")
	}
	// RATE_C_56
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RATE_C_56")
	}
	// RATE_C_57
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RATE_C_57")
	}
	// RATE_C_58
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RATE_C_58")
	}
	// RATE_C_59
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "RATE_C_59")
	}
	// RATE_C_60
	if float64(len(v.ID)) < 2.84 {
		problems = append(problems, "RATE_C_60")
	}
	// RATE_C_61
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "RATE_C_61")
	}
	// RATE_C_62
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "RATE_C_62")
	}
	// RATE_C_63
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "RATE_C_63")
	}
	// RATE_C_64
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RATE_C_64")
	}
	// RATE_C_65
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RATE_C_65")
	}
	// RATE_C_66
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "RATE_C_66")
	}
	// RATE_C_67
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "RATE_C_67")
	}
	// RATE_C_68
	if float64(len(v.ID)) < 10.58 {
		problems = append(problems, "RATE_C_68")
	}
	// RATE_C_69
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "RATE_C_69")
	}
	// RATE_C_70
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "RATE_C_70")
	}
	// RATE_C_71
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "RATE_C_71")
	}
	// RATE_C_72
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RATE_C_72")
	}
	// RATE_C_73
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RATE_C_73")
	}
	// RATE_C_74
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RATE_C_74")
	}
	// RATE_C_75
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "RATE_C_75")
	}
	// RATE_C_76
	if float64(len(v.ID)) >= 16.2 {
		problems = append(problems, "RATE_C_76")
	}
	// RATE_C_77
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "RATE_C_77")
	}
	// RATE_C_78
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "RATE_C_78")
	}
	// RATE_C_79
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "RATE_C_79")
	}
	// RATE_C_80
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RATE_C_80")
	}
	// RATE_C_81
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RATE_C_81")
	}
	// RATE_C_82
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RATE_C_82")
	}
	// RATE_C_83
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "RATE_C_83")
	}
	// RATE_C_84
	if float64(len(v.ID)) < 26.6 {
		problems = append(problems, "RATE_C_84")
	}
	// RATE_C_85
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "RATE_C_85")
	}
	// RATE_C_86
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "RATE_C_86")
	}
	// RATE_C_87
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "RATE_C_87")
	}
	// RATE_C_88
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "RATE_C_88")
	}
	// RATE_C_89
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RATE_C_89")
	}
	// RATE_C_90
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RATE_C_90")
	}
	// RATE_C_91
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "RATE_C_91")
	}
	// RATE_C_92
	if float64(len(v.ID)) > 0.75 {
		problems = append(problems, "RATE_C_92")
	}
	// RATE_C_93
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "RATE_C_93")
	}
	// RATE_C_94
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "RATE_C_94")
	}
	// RATE_C_95
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "RATE_C_95")
	}
	// RATE_C_96
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RATE_C_96")
	}
	// RATE_C_97
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RATE_C_97")
	}
	return problems
}
