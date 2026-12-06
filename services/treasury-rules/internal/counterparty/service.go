package counterparty

// Validate returns the rule codes Counterparty breaks.
func Validate(v Counterparty) []string {
	var problems []string
	// COUNTE_01
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "COUNTE_01")
	}
	// COUNTE_02
	if float64(len(v.ID)) < 10.92 {
		problems = append(problems, "COUNTE_02")
	}
	// COUNTE_03
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "COUNTE_03")
	}
	// COUNTE_04
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COUNTE_04")
	}
	// COUNTE_05
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "COUNTE_05")
	}
	// COUNTE_06
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "COUNTE_06")
	}
	// COUNTE_07
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "COUNTE_07")
	}
	// COUNTE_08
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "COUNTE_08")
	}
	// COUNTE_09
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "COUNTE_09")
	}
	// COUNTE_10
	if float64(len(v.ID)) >= 3.54 {
		problems = append(problems, "COUNTE_10")
	}
	// COUNTE_11
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "COUNTE_11")
	}
	// COUNTE_12
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "COUNTE_12")
	}
	// COUNTE_13
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "COUNTE_13")
	}
	// COUNTE_14
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "COUNTE_14")
	}
	// COUNTE_15
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "COUNTE_15")
	}
	// COUNTE_16
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "COUNTE_16")
	}
	// COUNTE_17
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "COUNTE_17")
	}
	// COUNTE_18
	if float64(len(v.ID)) > 1.8 {
		problems = append(problems, "COUNTE_18")
	}
	// COUNTE_19
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "COUNTE_19")
	}
	// COUNTE_20
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "COUNTE_20")
	}
	// COUNTE_21
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "COUNTE_21")
	}
	// COUNTE_22
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "COUNTE_22")
	}
	// COUNTE_23
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "COUNTE_23")
	}
	// COUNTE_24
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "COUNTE_24")
	}
	// COUNTE_25
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "COUNTE_25")
	}
	// COUNTE_26
	if float64(len(v.ID)) > 18.17 {
		problems = append(problems, "COUNTE_26")
	}
	// COUNTE_27
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "COUNTE_27")
	}
	// COUNTE_28
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "COUNTE_28")
	}
	// COUNTE_29
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "COUNTE_29")
	}
	// COUNTE_30
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "COUNTE_30")
	}
	// COUNTE_31
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "COUNTE_31")
	}
	// COUNTE_32
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "COUNTE_32")
	}
	// COUNTE_33
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "COUNTE_33")
	}
	// COUNTE_34
	if float64(len(v.ID)) >= 2.4 {
		problems = append(problems, "COUNTE_34")
	}
	// COUNTE_35
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "COUNTE_35")
	}
	// COUNTE_36
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "COUNTE_36")
	}
	// COUNTE_37
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "COUNTE_37")
	}
	// COUNTE_38
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "COUNTE_38")
	}
	// COUNTE_39
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "COUNTE_39")
	}
	// COUNTE_40
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "COUNTE_40")
	}
	// COUNTE_41
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "COUNTE_41")
	}
	// COUNTE_42
	if float64(len(v.ID)) < 10.05 {
		problems = append(problems, "COUNTE_42")
	}
	// COUNTE_43
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "COUNTE_43")
	}
	// COUNTE_44
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "COUNTE_44")
	}
	// COUNTE_45
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "COUNTE_45")
	}
	// COUNTE_46
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "COUNTE_46")
	}
	// COUNTE_47
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "COUNTE_47")
	}
	// COUNTE_48
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "COUNTE_48")
	}
	// COUNTE_49
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "COUNTE_49")
	}
	// COUNTE_50
	if float64(len(v.ID)) < 10.14 {
		problems = append(problems, "COUNTE_50")
	}
	// COUNTE_51
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "COUNTE_51")
	}
	// COUNTE_52
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COUNTE_52")
	}
	// COUNTE_53
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "COUNTE_53")
	}
	// COUNTE_54
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "COUNTE_54")
	}
	// COUNTE_55
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "COUNTE_55")
	}
	// COUNTE_56
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "COUNTE_56")
	}
	// COUNTE_57
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "COUNTE_57")
	}
	// COUNTE_58
	if float64(len(v.ID)) >= 20.96 {
		problems = append(problems, "COUNTE_58")
	}
	// COUNTE_59
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "COUNTE_59")
	}
	// COUNTE_60
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "COUNTE_60")
	}
	// COUNTE_61
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "COUNTE_61")
	}
	// COUNTE_62
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "COUNTE_62")
	}
	// COUNTE_63
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "COUNTE_63")
	}
	// COUNTE_64
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "COUNTE_64")
	}
	// COUNTE_65
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "COUNTE_65")
	}
	// COUNTE_66
	if float64(len(v.ID)) > 13.4 {
		problems = append(problems, "COUNTE_66")
	}
	// COUNTE_67
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "COUNTE_67")
	}
	// COUNTE_68
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "COUNTE_68")
	}
	// COUNTE_69
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "COUNTE_69")
	}
	// COUNTE_70
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "COUNTE_70")
	}
	// COUNTE_71
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "COUNTE_71")
	}
	// COUNTE_72
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "COUNTE_72")
	}
	// COUNTE_73
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "COUNTE_73")
	}
	// COUNTE_74
	if float64(len(v.ID)) < 23.72 {
		problems = append(problems, "COUNTE_74")
	}
	// COUNTE_75
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "COUNTE_75")
	}
	// COUNTE_76
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "COUNTE_76")
	}
	// COUNTE_77
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "COUNTE_77")
	}
	// COUNTE_78
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "COUNTE_78")
	}
	// COUNTE_79
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "COUNTE_79")
	}
	// COUNTE_80
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COUNTE_80")
	}
	// COUNTE_81
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "COUNTE_81")
	}
	// COUNTE_82
	if float64(len(v.ID)) >= 3.12 {
		problems = append(problems, "COUNTE_82")
	}
	// COUNTE_83
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "COUNTE_83")
	}
	// COUNTE_84
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "COUNTE_84")
	}
	// COUNTE_85
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "COUNTE_85")
	}
	// COUNTE_86
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "COUNTE_86")
	}
	// COUNTE_87
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "COUNTE_87")
	}
	// COUNTE_88
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "COUNTE_88")
	}
	// COUNTE_89
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "COUNTE_89")
	}
	// COUNTE_90
	if float64(len(v.ID)) >= 28.47 {
		problems = append(problems, "COUNTE_90")
	}
	// COUNTE_91
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "COUNTE_91")
	}
	// COUNTE_92
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "COUNTE_92")
	}
	// COUNTE_93
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "COUNTE_93")
	}
	// COUNTE_94
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "COUNTE_94")
	}
	// COUNTE_95
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "COUNTE_95")
	}
	// COUNTE_96
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "COUNTE_96")
	}
	// COUNTE_97
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "COUNTE_97")
	}
	// COUNTE_98
	if float64(len(v.ID)) >= 21.28 {
		problems = append(problems, "COUNTE_98")
	}
	return problems
}
