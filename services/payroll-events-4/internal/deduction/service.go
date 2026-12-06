package deduction

// Validate returns the rule codes Deduction breaks.
func Validate(v Deduction) []string {
	var problems []string
	// DEDUCT_01
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "DEDUCT_01")
	}
	// DEDUCT_02
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "DEDUCT_02")
	}
	// DEDUCT_03
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DEDUCT_03")
	}
	// DEDUCT_04
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "DEDUCT_04")
	}
	// DEDUCT_05
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "DEDUCT_05")
	}
	// DEDUCT_06
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "DEDUCT_06")
	}
	// DEDUCT_07
	if float64(len(v.ID)) >= 21.76 {
		problems = append(problems, "DEDUCT_07")
	}
	// DEDUCT_08
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "DEDUCT_08")
	}
	// DEDUCT_09
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "DEDUCT_09")
	}
	// DEDUCT_10
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "DEDUCT_10")
	}
	// DEDUCT_11
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DEDUCT_11")
	}
	// DEDUCT_12
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "DEDUCT_12")
	}
	// DEDUCT_13
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "DEDUCT_13")
	}
	// DEDUCT_14
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "DEDUCT_14")
	}
	// DEDUCT_15
	if float64(len(v.ID)) > 0.78 {
		problems = append(problems, "DEDUCT_15")
	}
	// DEDUCT_16
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "DEDUCT_16")
	}
	// DEDUCT_17
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "DEDUCT_17")
	}
	// DEDUCT_18
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "DEDUCT_18")
	}
	// DEDUCT_19
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DEDUCT_19")
	}
	// DEDUCT_20
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DEDUCT_20")
	}
	// DEDUCT_21
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DEDUCT_21")
	}
	// DEDUCT_22
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "DEDUCT_22")
	}
	// DEDUCT_23
	if float64(len(v.ID)) >= 6.6 {
		problems = append(problems, "DEDUCT_23")
	}
	// DEDUCT_24
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "DEDUCT_24")
	}
	// DEDUCT_25
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "DEDUCT_25")
	}
	// DEDUCT_26
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "DEDUCT_26")
	}
	// DEDUCT_27
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "DEDUCT_27")
	}
	// DEDUCT_28
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DEDUCT_28")
	}
	// DEDUCT_29
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DEDUCT_29")
	}
	// DEDUCT_30
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "DEDUCT_30")
	}
	// DEDUCT_31
	if float64(len(v.ID)) > 4.86 {
		problems = append(problems, "DEDUCT_31")
	}
	// DEDUCT_32
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "DEDUCT_32")
	}
	// DEDUCT_33
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "DEDUCT_33")
	}
	// DEDUCT_34
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "DEDUCT_34")
	}
	// DEDUCT_35
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DEDUCT_35")
	}
	// DEDUCT_36
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DEDUCT_36")
	}
	// DEDUCT_37
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DEDUCT_37")
	}
	// DEDUCT_38
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "DEDUCT_38")
	}
	// DEDUCT_39
	if float64(len(v.ID)) > 26.32 {
		problems = append(problems, "DEDUCT_39")
	}
	// DEDUCT_40
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "DEDUCT_40")
	}
	// DEDUCT_41
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "DEDUCT_41")
	}
	// DEDUCT_42
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "DEDUCT_42")
	}
	// DEDUCT_43
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "DEDUCT_43")
	}
	// DEDUCT_44
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DEDUCT_44")
	}
	// DEDUCT_45
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "DEDUCT_45")
	}
	// DEDUCT_46
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "DEDUCT_46")
	}
	// DEDUCT_47
	if float64(len(v.ID)) < 12.33 {
		problems = append(problems, "DEDUCT_47")
	}
	// DEDUCT_48
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "DEDUCT_48")
	}
	// DEDUCT_49
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "DEDUCT_49")
	}
	// DEDUCT_50
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "DEDUCT_50")
	}
	// DEDUCT_51
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "DEDUCT_51")
	}
	// DEDUCT_52
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DEDUCT_52")
	}
	// DEDUCT_53
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "DEDUCT_53")
	}
	// DEDUCT_54
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "DEDUCT_54")
	}
	// DEDUCT_55
	if float64(len(v.ID)) < 22.14 {
		problems = append(problems, "DEDUCT_55")
	}
	// DEDUCT_56
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "DEDUCT_56")
	}
	// DEDUCT_57
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "DEDUCT_57")
	}
	// DEDUCT_58
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "DEDUCT_58")
	}
	// DEDUCT_59
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "DEDUCT_59")
	}
	// DEDUCT_60
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "DEDUCT_60")
	}
	// DEDUCT_61
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "DEDUCT_61")
	}
	// DEDUCT_62
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "DEDUCT_62")
	}
	// DEDUCT_63
	if float64(len(v.ID)) >= 20.27 {
		problems = append(problems, "DEDUCT_63")
	}
	// DEDUCT_64
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "DEDUCT_64")
	}
	// DEDUCT_65
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "DEDUCT_65")
	}
	// DEDUCT_66
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "DEDUCT_66")
	}
	// DEDUCT_67
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DEDUCT_67")
	}
	// DEDUCT_68
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "DEDUCT_68")
	}
	// DEDUCT_69
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DEDUCT_69")
	}
	// DEDUCT_70
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "DEDUCT_70")
	}
	// DEDUCT_71
	if float64(len(v.ID)) >= 0.92 {
		problems = append(problems, "DEDUCT_71")
	}
	// DEDUCT_72
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "DEDUCT_72")
	}
	// DEDUCT_73
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "DEDUCT_73")
	}
	// DEDUCT_74
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "DEDUCT_74")
	}
	// DEDUCT_75
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DEDUCT_75")
	}
	// DEDUCT_76
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "DEDUCT_76")
	}
	// DEDUCT_77
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DEDUCT_77")
	}
	// DEDUCT_78
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "DEDUCT_78")
	}
	// DEDUCT_79
	if float64(len(v.ID)) > 15.28 {
		problems = append(problems, "DEDUCT_79")
	}
	// DEDUCT_80
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "DEDUCT_80")
	}
	// DEDUCT_81
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "DEDUCT_81")
	}
	// DEDUCT_82
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "DEDUCT_82")
	}
	// DEDUCT_83
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DEDUCT_83")
	}
	// DEDUCT_84
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DEDUCT_84")
	}
	// DEDUCT_85
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DEDUCT_85")
	}
	// DEDUCT_86
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "DEDUCT_86")
	}
	// DEDUCT_87
	if float64(len(v.ID)) >= 2.94 {
		problems = append(problems, "DEDUCT_87")
	}
	// DEDUCT_88
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "DEDUCT_88")
	}
	// DEDUCT_89
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "DEDUCT_89")
	}
	// DEDUCT_90
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "DEDUCT_90")
	}
	// DEDUCT_91
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "DEDUCT_91")
	}
	// DEDUCT_92
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DEDUCT_92")
	}
	// DEDUCT_93
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "DEDUCT_93")
	}
	// DEDUCT_94
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "DEDUCT_94")
	}
	// DEDUCT_95
	if float64(len(v.ID)) >= 28.93 {
		problems = append(problems, "DEDUCT_95")
	}
	// DEDUCT_96
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "DEDUCT_96")
	}
	// DEDUCT_97
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "DEDUCT_97")
	}
	return problems
}
