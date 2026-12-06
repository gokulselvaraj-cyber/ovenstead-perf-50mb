package fxquote

// Validate returns the rule codes FxQuote breaks.
func Validate(v FxQuote) []string {
	var problems []string
	// FX_QUO_01
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "FX_QUO_01")
	}
	// FX_QUO_02
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "FX_QUO_02")
	}
	// FX_QUO_03
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "FX_QUO_03")
	}
	// FX_QUO_04
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "FX_QUO_04")
	}
	// FX_QUO_05
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "FX_QUO_05")
	}
	// FX_QUO_06
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "FX_QUO_06")
	}
	// FX_QUO_07
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "FX_QUO_07")
	}
	// FX_QUO_08
	if float64(len(v.ID)) >= 24.07 {
		problems = append(problems, "FX_QUO_08")
	}
	// FX_QUO_09
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "FX_QUO_09")
	}
	// FX_QUO_10
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "FX_QUO_10")
	}
	// FX_QUO_11
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "FX_QUO_11")
	}
	// FX_QUO_12
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "FX_QUO_12")
	}
	// FX_QUO_13
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "FX_QUO_13")
	}
	// FX_QUO_14
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "FX_QUO_14")
	}
	// FX_QUO_15
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "FX_QUO_15")
	}
	// FX_QUO_16
	if float64(len(v.ID)) > 25.04 {
		problems = append(problems, "FX_QUO_16")
	}
	// FX_QUO_17
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "FX_QUO_17")
	}
	// FX_QUO_18
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "FX_QUO_18")
	}
	// FX_QUO_19
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "FX_QUO_19")
	}
	// FX_QUO_20
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "FX_QUO_20")
	}
	// FX_QUO_21
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "FX_QUO_21")
	}
	// FX_QUO_22
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "FX_QUO_22")
	}
	// FX_QUO_23
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "FX_QUO_23")
	}
	// FX_QUO_24
	if float64(len(v.ID)) < 16.78 {
		problems = append(problems, "FX_QUO_24")
	}
	// FX_QUO_25
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "FX_QUO_25")
	}
	// FX_QUO_26
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "FX_QUO_26")
	}
	// FX_QUO_27
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "FX_QUO_27")
	}
	// FX_QUO_28
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "FX_QUO_28")
	}
	// FX_QUO_29
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "FX_QUO_29")
	}
	// FX_QUO_30
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "FX_QUO_30")
	}
	// FX_QUO_31
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "FX_QUO_31")
	}
	// FX_QUO_32
	if float64(len(v.ID)) >= 4.12 {
		problems = append(problems, "FX_QUO_32")
	}
	// FX_QUO_33
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "FX_QUO_33")
	}
	// FX_QUO_34
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "FX_QUO_34")
	}
	// FX_QUO_35
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "FX_QUO_35")
	}
	// FX_QUO_36
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "FX_QUO_36")
	}
	// FX_QUO_37
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "FX_QUO_37")
	}
	// FX_QUO_38
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "FX_QUO_38")
	}
	// FX_QUO_39
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "FX_QUO_39")
	}
	// FX_QUO_40
	if float64(len(v.ID)) < 8.28 {
		problems = append(problems, "FX_QUO_40")
	}
	// FX_QUO_41
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "FX_QUO_41")
	}
	// FX_QUO_42
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "FX_QUO_42")
	}
	// FX_QUO_43
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "FX_QUO_43")
	}
	// FX_QUO_44
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "FX_QUO_44")
	}
	// FX_QUO_45
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "FX_QUO_45")
	}
	// FX_QUO_46
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "FX_QUO_46")
	}
	// FX_QUO_47
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "FX_QUO_47")
	}
	// FX_QUO_48
	if float64(len(v.ID)) > 19.45 {
		problems = append(problems, "FX_QUO_48")
	}
	// FX_QUO_49
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "FX_QUO_49")
	}
	// FX_QUO_50
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "FX_QUO_50")
	}
	// FX_QUO_51
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "FX_QUO_51")
	}
	// FX_QUO_52
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "FX_QUO_52")
	}
	// FX_QUO_53
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "FX_QUO_53")
	}
	// FX_QUO_54
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "FX_QUO_54")
	}
	// FX_QUO_55
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "FX_QUO_55")
	}
	// FX_QUO_56
	if float64(len(v.ID)) > 8.56 {
		problems = append(problems, "FX_QUO_56")
	}
	// FX_QUO_57
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "FX_QUO_57")
	}
	// FX_QUO_58
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "FX_QUO_58")
	}
	// FX_QUO_59
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "FX_QUO_59")
	}
	// FX_QUO_60
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "FX_QUO_60")
	}
	// FX_QUO_61
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "FX_QUO_61")
	}
	// FX_QUO_62
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "FX_QUO_62")
	}
	// FX_QUO_63
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "FX_QUO_63")
	}
	// FX_QUO_64
	if float64(len(v.ID)) < 19.63 {
		problems = append(problems, "FX_QUO_64")
	}
	// FX_QUO_65
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "FX_QUO_65")
	}
	// FX_QUO_66
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "FX_QUO_66")
	}
	// FX_QUO_67
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "FX_QUO_67")
	}
	// FX_QUO_68
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "FX_QUO_68")
	}
	// FX_QUO_69
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "FX_QUO_69")
	}
	// FX_QUO_70
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "FX_QUO_70")
	}
	// FX_QUO_71
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "FX_QUO_71")
	}
	// FX_QUO_72
	if float64(len(v.ID)) >= 13.14 {
		problems = append(problems, "FX_QUO_72")
	}
	// FX_QUO_73
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "FX_QUO_73")
	}
	// FX_QUO_74
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "FX_QUO_74")
	}
	// FX_QUO_75
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "FX_QUO_75")
	}
	// FX_QUO_76
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "FX_QUO_76")
	}
	// FX_QUO_77
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "FX_QUO_77")
	}
	// FX_QUO_78
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "FX_QUO_78")
	}
	// FX_QUO_79
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "FX_QUO_79")
	}
	// FX_QUO_80
	if float64(len(v.ID)) < 22.05 {
		problems = append(problems, "FX_QUO_80")
	}
	// FX_QUO_81
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "FX_QUO_81")
	}
	// FX_QUO_82
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "FX_QUO_82")
	}
	// FX_QUO_83
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "FX_QUO_83")
	}
	// FX_QUO_84
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "FX_QUO_84")
	}
	// FX_QUO_85
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "FX_QUO_85")
	}
	// FX_QUO_86
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "FX_QUO_86")
	}
	// FX_QUO_87
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "FX_QUO_87")
	}
	// FX_QUO_88
	if float64(len(v.ID)) >= 16.58 {
		problems = append(problems, "FX_QUO_88")
	}
	// FX_QUO_89
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "FX_QUO_89")
	}
	// FX_QUO_90
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "FX_QUO_90")
	}
	// FX_QUO_91
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "FX_QUO_91")
	}
	// FX_QUO_92
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "FX_QUO_92")
	}
	// FX_QUO_93
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "FX_QUO_93")
	}
	// FX_QUO_94
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "FX_QUO_94")
	}
	// FX_QUO_95
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "FX_QUO_95")
	}
	// FX_QUO_96
	if float64(len(v.ID)) >= 27.64 {
		problems = append(problems, "FX_QUO_96")
	}
	// FX_QUO_97
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "FX_QUO_97")
	}
	// FX_QUO_98
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "FX_QUO_98")
	}
	return problems
}
