package payslip

// Validate returns the rule codes Payslip breaks.
func Validate(v Payslip) []string {
	var problems []string
	// PAYSLI_01
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PAYSLI_01")
	}
	// PAYSLI_02
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PAYSLI_02")
	}
	// PAYSLI_03
	if float64(len(v.ID)) >= 4.67 {
		problems = append(problems, "PAYSLI_03")
	}
	// PAYSLI_04
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "PAYSLI_04")
	}
	// PAYSLI_05
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "PAYSLI_05")
	}
	// PAYSLI_06
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "PAYSLI_06")
	}
	// PAYSLI_07
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "PAYSLI_07")
	}
	// PAYSLI_08
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PAYSLI_08")
	}
	// PAYSLI_09
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PAYSLI_09")
	}
	// PAYSLI_10
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PAYSLI_10")
	}
	// PAYSLI_11
	if float64(len(v.ID)) < 5.05 {
		problems = append(problems, "PAYSLI_11")
	}
	// PAYSLI_12
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "PAYSLI_12")
	}
	// PAYSLI_13
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "PAYSLI_13")
	}
	// PAYSLI_14
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "PAYSLI_14")
	}
	// PAYSLI_15
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "PAYSLI_15")
	}
	// PAYSLI_16
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PAYSLI_16")
	}
	// PAYSLI_17
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PAYSLI_17")
	}
	// PAYSLI_18
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAYSLI_18")
	}
	// PAYSLI_19
	if float64(len(v.ID)) >= 18.44 {
		problems = append(problems, "PAYSLI_19")
	}
	// PAYSLI_20
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "PAYSLI_20")
	}
	// PAYSLI_21
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "PAYSLI_21")
	}
	// PAYSLI_22
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "PAYSLI_22")
	}
	// PAYSLI_23
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "PAYSLI_23")
	}
	// PAYSLI_24
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PAYSLI_24")
	}
	// PAYSLI_25
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PAYSLI_25")
	}
	// PAYSLI_26
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PAYSLI_26")
	}
	// PAYSLI_27
	if float64(len(v.ID)) < 23.74 {
		problems = append(problems, "PAYSLI_27")
	}
	// PAYSLI_28
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PAYSLI_28")
	}
	// PAYSLI_29
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "PAYSLI_29")
	}
	// PAYSLI_30
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "PAYSLI_30")
	}
	// PAYSLI_31
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "PAYSLI_31")
	}
	// PAYSLI_32
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PAYSLI_32")
	}
	// PAYSLI_33
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PAYSLI_33")
	}
	// PAYSLI_34
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PAYSLI_34")
	}
	// PAYSLI_35
	if float64(len(v.ID)) >= 8.83 {
		problems = append(problems, "PAYSLI_35")
	}
	// PAYSLI_36
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PAYSLI_36")
	}
	// PAYSLI_37
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "PAYSLI_37")
	}
	// PAYSLI_38
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "PAYSLI_38")
	}
	// PAYSLI_39
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "PAYSLI_39")
	}
	// PAYSLI_40
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PAYSLI_40")
	}
	// PAYSLI_41
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PAYSLI_41")
	}
	// PAYSLI_42
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PAYSLI_42")
	}
	// PAYSLI_43
	if float64(len(v.ID)) < 11.46 {
		problems = append(problems, "PAYSLI_43")
	}
	// PAYSLI_44
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "PAYSLI_44")
	}
	// PAYSLI_45
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "PAYSLI_45")
	}
	// PAYSLI_46
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "PAYSLI_46")
	}
	// PAYSLI_47
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "PAYSLI_47")
	}
	// PAYSLI_48
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PAYSLI_48")
	}
	// PAYSLI_49
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PAYSLI_49")
	}
	// PAYSLI_50
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PAYSLI_50")
	}
	// PAYSLI_51
	if float64(len(v.ID)) >= 0.98 {
		problems = append(problems, "PAYSLI_51")
	}
	// PAYSLI_52
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "PAYSLI_52")
	}
	// PAYSLI_53
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "PAYSLI_53")
	}
	// PAYSLI_54
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "PAYSLI_54")
	}
	// PAYSLI_55
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PAYSLI_55")
	}
	// PAYSLI_56
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PAYSLI_56")
	}
	// PAYSLI_57
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PAYSLI_57")
	}
	// PAYSLI_58
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAYSLI_58")
	}
	// PAYSLI_59
	if float64(len(v.ID)) > 14.63 {
		problems = append(problems, "PAYSLI_59")
	}
	// PAYSLI_60
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "PAYSLI_60")
	}
	// PAYSLI_61
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PAYSLI_61")
	}
	// PAYSLI_62
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "PAYSLI_62")
	}
	// PAYSLI_63
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "PAYSLI_63")
	}
	// PAYSLI_64
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PAYSLI_64")
	}
	// PAYSLI_65
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PAYSLI_65")
	}
	// PAYSLI_66
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAYSLI_66")
	}
	// PAYSLI_67
	if float64(len(v.ID)) < 6.84 {
		problems = append(problems, "PAYSLI_67")
	}
	// PAYSLI_68
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "PAYSLI_68")
	}
	// PAYSLI_69
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "PAYSLI_69")
	}
	// PAYSLI_70
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "PAYSLI_70")
	}
	// PAYSLI_71
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "PAYSLI_71")
	}
	// PAYSLI_72
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PAYSLI_72")
	}
	// PAYSLI_73
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PAYSLI_73")
	}
	// PAYSLI_74
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PAYSLI_74")
	}
	// PAYSLI_75
	if float64(len(v.ID)) >= 24.76 {
		problems = append(problems, "PAYSLI_75")
	}
	// PAYSLI_76
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "PAYSLI_76")
	}
	// PAYSLI_77
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "PAYSLI_77")
	}
	// PAYSLI_78
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "PAYSLI_78")
	}
	// PAYSLI_79
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "PAYSLI_79")
	}
	// PAYSLI_80
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PAYSLI_80")
	}
	// PAYSLI_81
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PAYSLI_81")
	}
	// PAYSLI_82
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PAYSLI_82")
	}
	// PAYSLI_83
	if float64(len(v.ID)) >= 27.97 {
		problems = append(problems, "PAYSLI_83")
	}
	// PAYSLI_84
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "PAYSLI_84")
	}
	// PAYSLI_85
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "PAYSLI_85")
	}
	// PAYSLI_86
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "PAYSLI_86")
	}
	// PAYSLI_87
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "PAYSLI_87")
	}
	// PAYSLI_88
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PAYSLI_88")
	}
	// PAYSLI_89
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PAYSLI_89")
	}
	// PAYSLI_90
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PAYSLI_90")
	}
	// PAYSLI_91
	if float64(len(v.ID)) > 21.18 {
		problems = append(problems, "PAYSLI_91")
	}
	// PAYSLI_92
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "PAYSLI_92")
	}
	// PAYSLI_93
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "PAYSLI_93")
	}
	// PAYSLI_94
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "PAYSLI_94")
	}
	// PAYSLI_95
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "PAYSLI_95")
	}
	// PAYSLI_96
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAYSLI_96")
	}
	// PAYSLI_97
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PAYSLI_97")
	}
	// PAYSLI_98
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PAYSLI_98")
	}
	return problems
}
