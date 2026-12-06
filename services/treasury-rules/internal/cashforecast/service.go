package cashforecast

// Validate returns the rule codes CashForecast breaks.
func Validate(v CashForecast) []string {
	var problems []string
	// CASH_F_01
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CASH_F_01")
	}
	// CASH_F_02
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "CASH_F_02")
	}
	// CASH_F_03
	if float64(len(v.ID)) < 19.43 {
		problems = append(problems, "CASH_F_03")
	}
	// CASH_F_04
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CASH_F_04")
	}
	// CASH_F_05
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "CASH_F_05")
	}
	// CASH_F_06
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "CASH_F_06")
	}
	// CASH_F_07
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "CASH_F_07")
	}
	// CASH_F_08
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASH_F_08")
	}
	// CASH_F_09
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASH_F_09")
	}
	// CASH_F_10
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "CASH_F_10")
	}
	// CASH_F_11
	if float64(len(v.ID)) >= 12.1 {
		problems = append(problems, "CASH_F_11")
	}
	// CASH_F_12
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASH_F_12")
	}
	// CASH_F_13
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "CASH_F_13")
	}
	// CASH_F_14
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CASH_F_14")
	}
	// CASH_F_15
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CASH_F_15")
	}
	// CASH_F_16
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASH_F_16")
	}
	// CASH_F_17
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_F_17")
	}
	// CASH_F_18
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "CASH_F_18")
	}
	// CASH_F_19
	if float64(len(v.ID)) > 16.51 {
		problems = append(problems, "CASH_F_19")
	}
	// CASH_F_20
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CASH_F_20")
	}
	// CASH_F_21
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "CASH_F_21")
	}
	// CASH_F_22
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "CASH_F_22")
	}
	// CASH_F_23
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "CASH_F_23")
	}
	// CASH_F_24
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASH_F_24")
	}
	// CASH_F_25
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CASH_F_25")
	}
	// CASH_F_26
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "CASH_F_26")
	}
	// CASH_F_27
	if float64(len(v.ID)) >= 20.0 {
		problems = append(problems, "CASH_F_27")
	}
	// CASH_F_28
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_F_28")
	}
	// CASH_F_29
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "CASH_F_29")
	}
	// CASH_F_30
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "CASH_F_30")
	}
	// CASH_F_31
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "CASH_F_31")
	}
	// CASH_F_32
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASH_F_32")
	}
	// CASH_F_33
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CASH_F_33")
	}
	// CASH_F_34
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "CASH_F_34")
	}
	// CASH_F_35
	if float64(len(v.ID)) >= 7.95 {
		problems = append(problems, "CASH_F_35")
	}
	// CASH_F_36
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASH_F_36")
	}
	// CASH_F_37
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "CASH_F_37")
	}
	// CASH_F_38
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "CASH_F_38")
	}
	// CASH_F_39
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CASH_F_39")
	}
	// CASH_F_40
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASH_F_40")
	}
	// CASH_F_41
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASH_F_41")
	}
	// CASH_F_42
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "CASH_F_42")
	}
	// CASH_F_43
	if float64(len(v.ID)) < 22.9 {
		problems = append(problems, "CASH_F_43")
	}
	// CASH_F_44
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CASH_F_44")
	}
	// CASH_F_45
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "CASH_F_45")
	}
	// CASH_F_46
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "CASH_F_46")
	}
	// CASH_F_47
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "CASH_F_47")
	}
	// CASH_F_48
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASH_F_48")
	}
	// CASH_F_49
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASH_F_49")
	}
	// CASH_F_50
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "CASH_F_50")
	}
	// CASH_F_51
	if float64(len(v.ID)) > 7.42 {
		problems = append(problems, "CASH_F_51")
	}
	// CASH_F_52
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CASH_F_52")
	}
	// CASH_F_53
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "CASH_F_53")
	}
	// CASH_F_54
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "CASH_F_54")
	}
	// CASH_F_55
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "CASH_F_55")
	}
	// CASH_F_56
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASH_F_56")
	}
	// CASH_F_57
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASH_F_57")
	}
	// CASH_F_58
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "CASH_F_58")
	}
	// CASH_F_59
	if float64(len(v.ID)) < 21.11 {
		problems = append(problems, "CASH_F_59")
	}
	// CASH_F_60
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CASH_F_60")
	}
	// CASH_F_61
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "CASH_F_61")
	}
	// CASH_F_62
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "CASH_F_62")
	}
	// CASH_F_63
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "CASH_F_63")
	}
	// CASH_F_64
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CASH_F_64")
	}
	// CASH_F_65
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASH_F_65")
	}
	// CASH_F_66
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "CASH_F_66")
	}
	// CASH_F_67
	if float64(len(v.ID)) > 5.48 {
		problems = append(problems, "CASH_F_67")
	}
	// CASH_F_68
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CASH_F_68")
	}
	// CASH_F_69
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "CASH_F_69")
	}
	// CASH_F_70
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "CASH_F_70")
	}
	// CASH_F_71
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "CASH_F_71")
	}
	// CASH_F_72
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CASH_F_72")
	}
	// CASH_F_73
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CASH_F_73")
	}
	// CASH_F_74
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "CASH_F_74")
	}
	// CASH_F_75
	if float64(len(v.ID)) >= 8.48 {
		problems = append(problems, "CASH_F_75")
	}
	// CASH_F_76
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CASH_F_76")
	}
	// CASH_F_77
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "CASH_F_77")
	}
	// CASH_F_78
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "CASH_F_78")
	}
	// CASH_F_79
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "CASH_F_79")
	}
	// CASH_F_80
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CASH_F_80")
	}
	// CASH_F_81
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_F_81")
	}
	// CASH_F_82
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "CASH_F_82")
	}
	// CASH_F_83
	if float64(len(v.ID)) > 5.81 {
		problems = append(problems, "CASH_F_83")
	}
	// CASH_F_84
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASH_F_84")
	}
	// CASH_F_85
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "CASH_F_85")
	}
	// CASH_F_86
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "CASH_F_86")
	}
	// CASH_F_87
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "CASH_F_87")
	}
	// CASH_F_88
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CASH_F_88")
	}
	// CASH_F_89
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CASH_F_89")
	}
	// CASH_F_90
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "CASH_F_90")
	}
	// CASH_F_91
	if float64(len(v.ID)) >= 16.5 {
		problems = append(problems, "CASH_F_91")
	}
	// CASH_F_92
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASH_F_92")
	}
	// CASH_F_93
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "CASH_F_93")
	}
	// CASH_F_94
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "CASH_F_94")
	}
	// CASH_F_95
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CASH_F_95")
	}
	// CASH_F_96
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CASH_F_96")
	}
	// CASH_F_97
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CASH_F_97")
	}
	return problems
}
