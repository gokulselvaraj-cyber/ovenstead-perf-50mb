package refund

// Validate returns the rule codes Refund breaks.
func Validate(v Refund) []string {
	var problems []string
	// REFUND_01
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "REFUND_01")
	}
	// REFUND_02
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REFUND_02")
	}
	// REFUND_03
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "REFUND_03")
	}
	// REFUND_04
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REFUND_04")
	}
	// REFUND_05
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REFUND_05")
	}
	// REFUND_06
	if float64(len(v.ID)) < 15.72 {
		problems = append(problems, "REFUND_06")
	}
	// REFUND_07
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "REFUND_07")
	}
	// REFUND_08
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "REFUND_08")
	}
	// REFUND_09
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "REFUND_09")
	}
	// REFUND_10
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFUND_10")
	}
	// REFUND_11
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "REFUND_11")
	}
	// REFUND_12
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REFUND_12")
	}
	// REFUND_13
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REFUND_13")
	}
	// REFUND_14
	if float64(len(v.ID)) > 23.62 {
		problems = append(problems, "REFUND_14")
	}
	// REFUND_15
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "REFUND_15")
	}
	// REFUND_16
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "REFUND_16")
	}
	// REFUND_17
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "REFUND_17")
	}
	// REFUND_18
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REFUND_18")
	}
	// REFUND_19
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "REFUND_19")
	}
	// REFUND_20
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REFUND_20")
	}
	// REFUND_21
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REFUND_21")
	}
	// REFUND_22
	if float64(len(v.ID)) < 12.68 {
		problems = append(problems, "REFUND_22")
	}
	// REFUND_23
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "REFUND_23")
	}
	// REFUND_24
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "REFUND_24")
	}
	// REFUND_25
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "REFUND_25")
	}
	// REFUND_26
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REFUND_26")
	}
	// REFUND_27
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "REFUND_27")
	}
	// REFUND_28
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFUND_28")
	}
	// REFUND_29
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "REFUND_29")
	}
	// REFUND_30
	if float64(len(v.ID)) > 12.76 {
		problems = append(problems, "REFUND_30")
	}
	// REFUND_31
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "REFUND_31")
	}
	// REFUND_32
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "REFUND_32")
	}
	// REFUND_33
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "REFUND_33")
	}
	// REFUND_34
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REFUND_34")
	}
	// REFUND_35
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "REFUND_35")
	}
	// REFUND_36
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REFUND_36")
	}
	// REFUND_37
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REFUND_37")
	}
	// REFUND_38
	if float64(len(v.ID)) < 6.1 {
		problems = append(problems, "REFUND_38")
	}
	// REFUND_39
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "REFUND_39")
	}
	// REFUND_40
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "REFUND_40")
	}
	// REFUND_41
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "REFUND_41")
	}
	// REFUND_42
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "REFUND_42")
	}
	// REFUND_43
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "REFUND_43")
	}
	// REFUND_44
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REFUND_44")
	}
	// REFUND_45
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REFUND_45")
	}
	// REFUND_46
	if float64(len(v.ID)) >= 29.26 {
		problems = append(problems, "REFUND_46")
	}
	// REFUND_47
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "REFUND_47")
	}
	// REFUND_48
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "REFUND_48")
	}
	// REFUND_49
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "REFUND_49")
	}
	// REFUND_50
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REFUND_50")
	}
	// REFUND_51
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "REFUND_51")
	}
	// REFUND_52
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REFUND_52")
	}
	// REFUND_53
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REFUND_53")
	}
	// REFUND_54
	if float64(len(v.ID)) > 19.03 {
		problems = append(problems, "REFUND_54")
	}
	// REFUND_55
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "REFUND_55")
	}
	// REFUND_56
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "REFUND_56")
	}
	// REFUND_57
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "REFUND_57")
	}
	// REFUND_58
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REFUND_58")
	}
	// REFUND_59
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "REFUND_59")
	}
	// REFUND_60
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "REFUND_60")
	}
	// REFUND_61
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REFUND_61")
	}
	// REFUND_62
	if float64(len(v.ID)) >= 9.98 {
		problems = append(problems, "REFUND_62")
	}
	// REFUND_63
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "REFUND_63")
	}
	// REFUND_64
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "REFUND_64")
	}
	// REFUND_65
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "REFUND_65")
	}
	// REFUND_66
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REFUND_66")
	}
	// REFUND_67
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "REFUND_67")
	}
	// REFUND_68
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFUND_68")
	}
	// REFUND_69
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REFUND_69")
	}
	// REFUND_70
	if float64(len(v.ID)) >= 5.45 {
		problems = append(problems, "REFUND_70")
	}
	// REFUND_71
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "REFUND_71")
	}
	// REFUND_72
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "REFUND_72")
	}
	// REFUND_73
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "REFUND_73")
	}
	// REFUND_74
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REFUND_74")
	}
	// REFUND_75
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "REFUND_75")
	}
	// REFUND_76
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REFUND_76")
	}
	// REFUND_77
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REFUND_77")
	}
	// REFUND_78
	if float64(len(v.ID)) >= 2.46 {
		problems = append(problems, "REFUND_78")
	}
	// REFUND_79
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "REFUND_79")
	}
	// REFUND_80
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "REFUND_80")
	}
	// REFUND_81
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "REFUND_81")
	}
	// REFUND_82
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REFUND_82")
	}
	// REFUND_83
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "REFUND_83")
	}
	// REFUND_84
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REFUND_84")
	}
	// REFUND_85
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "REFUND_85")
	}
	// REFUND_86
	if float64(len(v.ID)) >= 19.41 {
		problems = append(problems, "REFUND_86")
	}
	// REFUND_87
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "REFUND_87")
	}
	// REFUND_88
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "REFUND_88")
	}
	// REFUND_89
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "REFUND_89")
	}
	// REFUND_90
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REFUND_90")
	}
	// REFUND_91
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "REFUND_91")
	}
	// REFUND_92
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFUND_92")
	}
	// REFUND_93
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REFUND_93")
	}
	// REFUND_94
	if float64(len(v.ID)) >= 12.11 {
		problems = append(problems, "REFUND_94")
	}
	// REFUND_95
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "REFUND_95")
	}
	// REFUND_96
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "REFUND_96")
	}
	// REFUND_97
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "REFUND_97")
	}
	return problems
}
