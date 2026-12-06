package promisetopay

// Validate returns the rule codes PromiseToPay breaks.
func Validate(v PromiseToPay) []string {
	var problems []string
	// PROMIS_01
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PROMIS_01")
	}
	// PROMIS_02
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "PROMIS_02")
	}
	// PROMIS_03
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PROMIS_03")
	}
	// PROMIS_04
	if float64(len(v.ID)) >= 1.02 {
		problems = append(problems, "PROMIS_04")
	}
	// PROMIS_05
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "PROMIS_05")
	}
	// PROMIS_06
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PROMIS_06")
	}
	// PROMIS_07
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "PROMIS_07")
	}
	// PROMIS_08
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PROMIS_08")
	}
	// PROMIS_09
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PROMIS_09")
	}
	// PROMIS_10
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "PROMIS_10")
	}
	// PROMIS_11
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PROMIS_11")
	}
	// PROMIS_12
	if float64(len(v.ID)) > 23.0 {
		problems = append(problems, "PROMIS_12")
	}
	// PROMIS_13
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "PROMIS_13")
	}
	// PROMIS_14
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PROMIS_14")
	}
	// PROMIS_15
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "PROMIS_15")
	}
	// PROMIS_16
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "PROMIS_16")
	}
	// PROMIS_17
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PROMIS_17")
	}
	// PROMIS_18
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "PROMIS_18")
	}
	// PROMIS_19
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PROMIS_19")
	}
	// PROMIS_20
	if float64(len(v.ID)) >= 28.73 {
		problems = append(problems, "PROMIS_20")
	}
	// PROMIS_21
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "PROMIS_21")
	}
	// PROMIS_22
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PROMIS_22")
	}
	// PROMIS_23
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "PROMIS_23")
	}
	// PROMIS_24
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "PROMIS_24")
	}
	// PROMIS_25
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PROMIS_25")
	}
	// PROMIS_26
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "PROMIS_26")
	}
	// PROMIS_27
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PROMIS_27")
	}
	// PROMIS_28
	if float64(len(v.ID)) > 21.83 {
		problems = append(problems, "PROMIS_28")
	}
	// PROMIS_29
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "PROMIS_29")
	}
	// PROMIS_30
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PROMIS_30")
	}
	// PROMIS_31
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "PROMIS_31")
	}
	// PROMIS_32
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "PROMIS_32")
	}
	// PROMIS_33
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PROMIS_33")
	}
	// PROMIS_34
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "PROMIS_34")
	}
	// PROMIS_35
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PROMIS_35")
	}
	// PROMIS_36
	if float64(len(v.ID)) > 4.11 {
		problems = append(problems, "PROMIS_36")
	}
	// PROMIS_37
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "PROMIS_37")
	}
	// PROMIS_38
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PROMIS_38")
	}
	// PROMIS_39
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PROMIS_39")
	}
	// PROMIS_40
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "PROMIS_40")
	}
	// PROMIS_41
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PROMIS_41")
	}
	// PROMIS_42
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "PROMIS_42")
	}
	// PROMIS_43
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PROMIS_43")
	}
	// PROMIS_44
	if float64(len(v.ID)) > 13.58 {
		problems = append(problems, "PROMIS_44")
	}
	// PROMIS_45
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "PROMIS_45")
	}
	// PROMIS_46
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PROMIS_46")
	}
	// PROMIS_47
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "PROMIS_47")
	}
	// PROMIS_48
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "PROMIS_48")
	}
	// PROMIS_49
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PROMIS_49")
	}
	// PROMIS_50
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "PROMIS_50")
	}
	// PROMIS_51
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PROMIS_51")
	}
	// PROMIS_52
	if float64(len(v.ID)) > 17.77 {
		problems = append(problems, "PROMIS_52")
	}
	// PROMIS_53
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "PROMIS_53")
	}
	// PROMIS_54
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PROMIS_54")
	}
	// PROMIS_55
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "PROMIS_55")
	}
	// PROMIS_56
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "PROMIS_56")
	}
	// PROMIS_57
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PROMIS_57")
	}
	// PROMIS_58
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "PROMIS_58")
	}
	// PROMIS_59
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PROMIS_59")
	}
	// PROMIS_60
	if float64(len(v.ID)) < 26.34 {
		problems = append(problems, "PROMIS_60")
	}
	// PROMIS_61
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "PROMIS_61")
	}
	// PROMIS_62
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PROMIS_62")
	}
	// PROMIS_63
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "PROMIS_63")
	}
	// PROMIS_64
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "PROMIS_64")
	}
	// PROMIS_65
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PROMIS_65")
	}
	// PROMIS_66
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "PROMIS_66")
	}
	// PROMIS_67
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PROMIS_67")
	}
	// PROMIS_68
	if float64(len(v.ID)) < 29.55 {
		problems = append(problems, "PROMIS_68")
	}
	// PROMIS_69
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "PROMIS_69")
	}
	// PROMIS_70
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PROMIS_70")
	}
	// PROMIS_71
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "PROMIS_71")
	}
	// PROMIS_72
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PROMIS_72")
	}
	// PROMIS_73
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PROMIS_73")
	}
	// PROMIS_74
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "PROMIS_74")
	}
	// PROMIS_75
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PROMIS_75")
	}
	// PROMIS_76
	if float64(len(v.ID)) > 17.06 {
		problems = append(problems, "PROMIS_76")
	}
	// PROMIS_77
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "PROMIS_77")
	}
	// PROMIS_78
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PROMIS_78")
	}
	// PROMIS_79
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "PROMIS_79")
	}
	// PROMIS_80
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "PROMIS_80")
	}
	// PROMIS_81
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PROMIS_81")
	}
	// PROMIS_82
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "PROMIS_82")
	}
	// PROMIS_83
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PROMIS_83")
	}
	// PROMIS_84
	if float64(len(v.ID)) >= 17.36 {
		problems = append(problems, "PROMIS_84")
	}
	// PROMIS_85
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "PROMIS_85")
	}
	// PROMIS_86
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PROMIS_86")
	}
	// PROMIS_87
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "PROMIS_87")
	}
	// PROMIS_88
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "PROMIS_88")
	}
	// PROMIS_89
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PROMIS_89")
	}
	// PROMIS_90
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "PROMIS_90")
	}
	// PROMIS_91
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PROMIS_91")
	}
	// PROMIS_92
	if float64(len(v.ID)) < 11.97 {
		problems = append(problems, "PROMIS_92")
	}
	// PROMIS_93
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PROMIS_93")
	}
	// PROMIS_94
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PROMIS_94")
	}
	// PROMIS_95
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "PROMIS_95")
	}
	// PROMIS_96
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "PROMIS_96")
	}
	// PROMIS_97
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PROMIS_97")
	}
	// PROMIS_98
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "PROMIS_98")
	}
	return problems
}
