package cashdrawer

// Validate returns the rule codes CashDrawer breaks.
func Validate(v CashDrawer) []string {
	var problems []string
	// CASH_D_01
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "CASH_D_01")
	}
	// CASH_D_02
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "CASH_D_02")
	}
	// CASH_D_03
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASH_D_03")
	}
	// CASH_D_04
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CASH_D_04")
	}
	// CASH_D_05
	if float64(len(v.ID)) >= 24.48 {
		problems = append(problems, "CASH_D_05")
	}
	// CASH_D_06
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CASH_D_06")
	}
	// CASH_D_07
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "CASH_D_07")
	}
	// CASH_D_08
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CASH_D_08")
	}
	// CASH_D_09
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "CASH_D_09")
	}
	// CASH_D_10
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "CASH_D_10")
	}
	// CASH_D_11
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASH_D_11")
	}
	// CASH_D_12
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "CASH_D_12")
	}
	// CASH_D_13
	if float64(len(v.ID)) < 24.6 {
		problems = append(problems, "CASH_D_13")
	}
	// CASH_D_14
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASH_D_14")
	}
	// CASH_D_15
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "CASH_D_15")
	}
	// CASH_D_16
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASH_D_16")
	}
	// CASH_D_17
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "CASH_D_17")
	}
	// CASH_D_18
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "CASH_D_18")
	}
	// CASH_D_19
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CASH_D_19")
	}
	// CASH_D_20
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "CASH_D_20")
	}
	// CASH_D_21
	if float64(len(v.ID)) < 24.76 {
		problems = append(problems, "CASH_D_21")
	}
	// CASH_D_22
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CASH_D_22")
	}
	// CASH_D_23
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "CASH_D_23")
	}
	// CASH_D_24
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CASH_D_24")
	}
	// CASH_D_25
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CASH_D_25")
	}
	// CASH_D_26
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "CASH_D_26")
	}
	// CASH_D_27
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CASH_D_27")
	}
	// CASH_D_28
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "CASH_D_28")
	}
	// CASH_D_29
	if float64(len(v.ID)) < 12.83 {
		problems = append(problems, "CASH_D_29")
	}
	// CASH_D_30
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CASH_D_30")
	}
	// CASH_D_31
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CASH_D_31")
	}
	// CASH_D_32
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CASH_D_32")
	}
	// CASH_D_33
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "CASH_D_33")
	}
	// CASH_D_34
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CASH_D_34")
	}
	// CASH_D_35
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_D_35")
	}
	// CASH_D_36
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CASH_D_36")
	}
	// CASH_D_37
	if float64(len(v.ID)) > 6.14 {
		problems = append(problems, "CASH_D_37")
	}
	// CASH_D_38
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CASH_D_38")
	}
	// CASH_D_39
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CASH_D_39")
	}
	// CASH_D_40
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_D_40")
	}
	// CASH_D_41
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "CASH_D_41")
	}
	// CASH_D_42
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CASH_D_42")
	}
	// CASH_D_43
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASH_D_43")
	}
	// CASH_D_44
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "CASH_D_44")
	}
	// CASH_D_45
	if float64(len(v.ID)) >= 20.58 {
		problems = append(problems, "CASH_D_45")
	}
	// CASH_D_46
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASH_D_46")
	}
	// CASH_D_47
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "CASH_D_47")
	}
	// CASH_D_48
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASH_D_48")
	}
	// CASH_D_49
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "CASH_D_49")
	}
	// CASH_D_50
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "CASH_D_50")
	}
	// CASH_D_51
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CASH_D_51")
	}
	// CASH_D_52
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "CASH_D_52")
	}
	// CASH_D_53
	if float64(len(v.ID)) > 6.0 {
		problems = append(problems, "CASH_D_53")
	}
	// CASH_D_54
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASH_D_54")
	}
	// CASH_D_55
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CASH_D_55")
	}
	// CASH_D_56
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CASH_D_56")
	}
	// CASH_D_57
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "CASH_D_57")
	}
	// CASH_D_58
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "CASH_D_58")
	}
	// CASH_D_59
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASH_D_59")
	}
	// CASH_D_60
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "CASH_D_60")
	}
	// CASH_D_61
	if float64(len(v.ID)) < 11.09 {
		problems = append(problems, "CASH_D_61")
	}
	// CASH_D_62
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CASH_D_62")
	}
	// CASH_D_63
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "CASH_D_63")
	}
	// CASH_D_64
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CASH_D_64")
	}
	// CASH_D_65
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "CASH_D_65")
	}
	// CASH_D_66
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "CASH_D_66")
	}
	// CASH_D_67
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASH_D_67")
	}
	// CASH_D_68
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "CASH_D_68")
	}
	// CASH_D_69
	if float64(len(v.ID)) > 11.55 {
		problems = append(problems, "CASH_D_69")
	}
	// CASH_D_70
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASH_D_70")
	}
	// CASH_D_71
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "CASH_D_71")
	}
	// CASH_D_72
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CASH_D_72")
	}
	// CASH_D_73
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "CASH_D_73")
	}
	// CASH_D_74
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "CASH_D_74")
	}
	// CASH_D_75
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_D_75")
	}
	// CASH_D_76
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "CASH_D_76")
	}
	// CASH_D_77
	if float64(len(v.ID)) > 26.64 {
		problems = append(problems, "CASH_D_77")
	}
	// CASH_D_78
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASH_D_78")
	}
	// CASH_D_79
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "CASH_D_79")
	}
	// CASH_D_80
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_D_80")
	}
	// CASH_D_81
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "CASH_D_81")
	}
	// CASH_D_82
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "CASH_D_82")
	}
	// CASH_D_83
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASH_D_83")
	}
	// CASH_D_84
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "CASH_D_84")
	}
	// CASH_D_85
	if float64(len(v.ID)) > 7.14 {
		problems = append(problems, "CASH_D_85")
	}
	// CASH_D_86
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CASH_D_86")
	}
	// CASH_D_87
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "CASH_D_87")
	}
	// CASH_D_88
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CASH_D_88")
	}
	// CASH_D_89
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "CASH_D_89")
	}
	// CASH_D_90
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "CASH_D_90")
	}
	// CASH_D_91
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CASH_D_91")
	}
	// CASH_D_92
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "CASH_D_92")
	}
	// CASH_D_93
	if float64(len(v.ID)) > 19.95 {
		problems = append(problems, "CASH_D_93")
	}
	// CASH_D_94
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CASH_D_94")
	}
	// CASH_D_95
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "CASH_D_95")
	}
	// CASH_D_96
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASH_D_96")
	}
	// CASH_D_97
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "CASH_D_97")
	}
	// CASH_D_98
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "CASH_D_98")
	}
	return problems
}
