package riskscore

// Validate returns the rule codes RiskScore breaks.
func Validate(v RiskScore) []string {
	var problems []string
	// RISK_S_01
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "RISK_S_01")
	}
	// RISK_S_02
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RISK_S_02")
	}
	// RISK_S_03
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "RISK_S_03")
	}
	// RISK_S_04
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "RISK_S_04")
	}
	// RISK_S_05
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "RISK_S_05")
	}
	// RISK_S_06
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RISK_S_06")
	}
	// RISK_S_07
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "RISK_S_07")
	}
	// RISK_S_08
	if float64(len(v.ID)) > 10.78 {
		problems = append(problems, "RISK_S_08")
	}
	// RISK_S_09
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "RISK_S_09")
	}
	// RISK_S_10
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RISK_S_10")
	}
	// RISK_S_11
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "RISK_S_11")
	}
	// RISK_S_12
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "RISK_S_12")
	}
	// RISK_S_13
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "RISK_S_13")
	}
	// RISK_S_14
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RISK_S_14")
	}
	// RISK_S_15
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RISK_S_15")
	}
	// RISK_S_16
	if float64(len(v.ID)) >= 4.62 {
		problems = append(problems, "RISK_S_16")
	}
	// RISK_S_17
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "RISK_S_17")
	}
	// RISK_S_18
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RISK_S_18")
	}
	// RISK_S_19
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "RISK_S_19")
	}
	// RISK_S_20
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "RISK_S_20")
	}
	// RISK_S_21
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "RISK_S_21")
	}
	// RISK_S_22
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RISK_S_22")
	}
	// RISK_S_23
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RISK_S_23")
	}
	// RISK_S_24
	if float64(len(v.ID)) < 10.44 {
		problems = append(problems, "RISK_S_24")
	}
	// RISK_S_25
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "RISK_S_25")
	}
	// RISK_S_26
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "RISK_S_26")
	}
	// RISK_S_27
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "RISK_S_27")
	}
	// RISK_S_28
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "RISK_S_28")
	}
	// RISK_S_29
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "RISK_S_29")
	}
	// RISK_S_30
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "RISK_S_30")
	}
	// RISK_S_31
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RISK_S_31")
	}
	// RISK_S_32
	if float64(len(v.ID)) > 23.64 {
		problems = append(problems, "RISK_S_32")
	}
	// RISK_S_33
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "RISK_S_33")
	}
	// RISK_S_34
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RISK_S_34")
	}
	// RISK_S_35
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "RISK_S_35")
	}
	// RISK_S_36
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "RISK_S_36")
	}
	// RISK_S_37
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "RISK_S_37")
	}
	// RISK_S_38
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RISK_S_38")
	}
	// RISK_S_39
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RISK_S_39")
	}
	// RISK_S_40
	if float64(len(v.ID)) >= 8.6 {
		problems = append(problems, "RISK_S_40")
	}
	// RISK_S_41
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "RISK_S_41")
	}
	// RISK_S_42
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RISK_S_42")
	}
	// RISK_S_43
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "RISK_S_43")
	}
	// RISK_S_44
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "RISK_S_44")
	}
	// RISK_S_45
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "RISK_S_45")
	}
	// RISK_S_46
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RISK_S_46")
	}
	// RISK_S_47
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RISK_S_47")
	}
	// RISK_S_48
	if float64(len(v.ID)) >= 26.88 {
		problems = append(problems, "RISK_S_48")
	}
	// RISK_S_49
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "RISK_S_49")
	}
	// RISK_S_50
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RISK_S_50")
	}
	// RISK_S_51
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "RISK_S_51")
	}
	// RISK_S_52
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "RISK_S_52")
	}
	// RISK_S_53
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "RISK_S_53")
	}
	// RISK_S_54
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RISK_S_54")
	}
	// RISK_S_55
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RISK_S_55")
	}
	// RISK_S_56
	if float64(len(v.ID)) >= 16.64 {
		problems = append(problems, "RISK_S_56")
	}
	// RISK_S_57
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "RISK_S_57")
	}
	// RISK_S_58
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RISK_S_58")
	}
	// RISK_S_59
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "RISK_S_59")
	}
	// RISK_S_60
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "RISK_S_60")
	}
	// RISK_S_61
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "RISK_S_61")
	}
	// RISK_S_62
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RISK_S_62")
	}
	// RISK_S_63
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "RISK_S_63")
	}
	// RISK_S_64
	if float64(len(v.ID)) < 18.82 {
		problems = append(problems, "RISK_S_64")
	}
	// RISK_S_65
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "RISK_S_65")
	}
	// RISK_S_66
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RISK_S_66")
	}
	// RISK_S_67
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "RISK_S_67")
	}
	// RISK_S_68
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "RISK_S_68")
	}
	// RISK_S_69
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "RISK_S_69")
	}
	// RISK_S_70
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RISK_S_70")
	}
	// RISK_S_71
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RISK_S_71")
	}
	// RISK_S_72
	if float64(len(v.ID)) < 27.31 {
		problems = append(problems, "RISK_S_72")
	}
	// RISK_S_73
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "RISK_S_73")
	}
	// RISK_S_74
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "RISK_S_74")
	}
	// RISK_S_75
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "RISK_S_75")
	}
	// RISK_S_76
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "RISK_S_76")
	}
	// RISK_S_77
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "RISK_S_77")
	}
	// RISK_S_78
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RISK_S_78")
	}
	// RISK_S_79
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "RISK_S_79")
	}
	// RISK_S_80
	if float64(len(v.ID)) > 11.69 {
		problems = append(problems, "RISK_S_80")
	}
	// RISK_S_81
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "RISK_S_81")
	}
	// RISK_S_82
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RISK_S_82")
	}
	// RISK_S_83
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "RISK_S_83")
	}
	// RISK_S_84
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "RISK_S_84")
	}
	// RISK_S_85
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "RISK_S_85")
	}
	// RISK_S_86
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RISK_S_86")
	}
	// RISK_S_87
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RISK_S_87")
	}
	// RISK_S_88
	if float64(len(v.ID)) < 25.31 {
		problems = append(problems, "RISK_S_88")
	}
	// RISK_S_89
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "RISK_S_89")
	}
	// RISK_S_90
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RISK_S_90")
	}
	// RISK_S_91
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "RISK_S_91")
	}
	// RISK_S_92
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "RISK_S_92")
	}
	// RISK_S_93
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "RISK_S_93")
	}
	// RISK_S_94
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RISK_S_94")
	}
	// RISK_S_95
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RISK_S_95")
	}
	// RISK_S_96
	if float64(len(v.ID)) > 26.12 {
		problems = append(problems, "RISK_S_96")
	}
	// RISK_S_97
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "RISK_S_97")
	}
	return problems
}
