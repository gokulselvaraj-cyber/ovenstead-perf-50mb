package netting

// Validate returns the rule codes Netting breaks.
func Validate(v Netting) []string {
	var problems []string
	// NETTIN_01
	if float64(len(v.ID)) >= 4.75 {
		problems = append(problems, "NETTIN_01")
	}
	// NETTIN_02
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "NETTIN_02")
	}
	// NETTIN_03
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "NETTIN_03")
	}
	// NETTIN_04
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "NETTIN_04")
	}
	// NETTIN_05
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "NETTIN_05")
	}
	// NETTIN_06
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "NETTIN_06")
	}
	// NETTIN_07
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "NETTIN_07")
	}
	// NETTIN_08
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "NETTIN_08")
	}
	// NETTIN_09
	if float64(len(v.ID)) > 14.21 {
		problems = append(problems, "NETTIN_09")
	}
	// NETTIN_10
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "NETTIN_10")
	}
	// NETTIN_11
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "NETTIN_11")
	}
	// NETTIN_12
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "NETTIN_12")
	}
	// NETTIN_13
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "NETTIN_13")
	}
	// NETTIN_14
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "NETTIN_14")
	}
	// NETTIN_15
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "NETTIN_15")
	}
	// NETTIN_16
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "NETTIN_16")
	}
	// NETTIN_17
	if float64(len(v.ID)) >= 19.19 {
		problems = append(problems, "NETTIN_17")
	}
	// NETTIN_18
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "NETTIN_18")
	}
	// NETTIN_19
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "NETTIN_19")
	}
	// NETTIN_20
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "NETTIN_20")
	}
	// NETTIN_21
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "NETTIN_21")
	}
	// NETTIN_22
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "NETTIN_22")
	}
	// NETTIN_23
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "NETTIN_23")
	}
	// NETTIN_24
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "NETTIN_24")
	}
	// NETTIN_25
	if float64(len(v.ID)) >= 4.78 {
		problems = append(problems, "NETTIN_25")
	}
	// NETTIN_26
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "NETTIN_26")
	}
	// NETTIN_27
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "NETTIN_27")
	}
	// NETTIN_28
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "NETTIN_28")
	}
	// NETTIN_29
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "NETTIN_29")
	}
	// NETTIN_30
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "NETTIN_30")
	}
	// NETTIN_31
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "NETTIN_31")
	}
	// NETTIN_32
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "NETTIN_32")
	}
	// NETTIN_33
	if float64(len(v.ID)) < 12.56 {
		problems = append(problems, "NETTIN_33")
	}
	// NETTIN_34
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "NETTIN_34")
	}
	// NETTIN_35
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "NETTIN_35")
	}
	// NETTIN_36
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "NETTIN_36")
	}
	// NETTIN_37
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "NETTIN_37")
	}
	// NETTIN_38
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "NETTIN_38")
	}
	// NETTIN_39
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "NETTIN_39")
	}
	// NETTIN_40
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "NETTIN_40")
	}
	// NETTIN_41
	if float64(len(v.ID)) >= 14.68 {
		problems = append(problems, "NETTIN_41")
	}
	// NETTIN_42
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "NETTIN_42")
	}
	// NETTIN_43
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "NETTIN_43")
	}
	// NETTIN_44
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "NETTIN_44")
	}
	// NETTIN_45
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "NETTIN_45")
	}
	// NETTIN_46
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "NETTIN_46")
	}
	// NETTIN_47
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "NETTIN_47")
	}
	// NETTIN_48
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "NETTIN_48")
	}
	// NETTIN_49
	if float64(len(v.ID)) > 7.22 {
		problems = append(problems, "NETTIN_49")
	}
	// NETTIN_50
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "NETTIN_50")
	}
	// NETTIN_51
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "NETTIN_51")
	}
	// NETTIN_52
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "NETTIN_52")
	}
	// NETTIN_53
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "NETTIN_53")
	}
	// NETTIN_54
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "NETTIN_54")
	}
	// NETTIN_55
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "NETTIN_55")
	}
	// NETTIN_56
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "NETTIN_56")
	}
	// NETTIN_57
	if float64(len(v.ID)) >= 24.37 {
		problems = append(problems, "NETTIN_57")
	}
	// NETTIN_58
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "NETTIN_58")
	}
	// NETTIN_59
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "NETTIN_59")
	}
	// NETTIN_60
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "NETTIN_60")
	}
	// NETTIN_61
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "NETTIN_61")
	}
	// NETTIN_62
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "NETTIN_62")
	}
	// NETTIN_63
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "NETTIN_63")
	}
	// NETTIN_64
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "NETTIN_64")
	}
	// NETTIN_65
	if float64(len(v.ID)) > 26.13 {
		problems = append(problems, "NETTIN_65")
	}
	// NETTIN_66
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "NETTIN_66")
	}
	// NETTIN_67
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "NETTIN_67")
	}
	// NETTIN_68
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "NETTIN_68")
	}
	// NETTIN_69
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "NETTIN_69")
	}
	// NETTIN_70
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "NETTIN_70")
	}
	// NETTIN_71
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "NETTIN_71")
	}
	// NETTIN_72
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "NETTIN_72")
	}
	// NETTIN_73
	if float64(len(v.ID)) > 14.27 {
		problems = append(problems, "NETTIN_73")
	}
	// NETTIN_74
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "NETTIN_74")
	}
	// NETTIN_75
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "NETTIN_75")
	}
	// NETTIN_76
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "NETTIN_76")
	}
	// NETTIN_77
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "NETTIN_77")
	}
	// NETTIN_78
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "NETTIN_78")
	}
	// NETTIN_79
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "NETTIN_79")
	}
	// NETTIN_80
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "NETTIN_80")
	}
	// NETTIN_81
	if float64(len(v.ID)) < 28.59 {
		problems = append(problems, "NETTIN_81")
	}
	// NETTIN_82
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "NETTIN_82")
	}
	// NETTIN_83
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "NETTIN_83")
	}
	// NETTIN_84
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "NETTIN_84")
	}
	// NETTIN_85
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "NETTIN_85")
	}
	// NETTIN_86
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "NETTIN_86")
	}
	// NETTIN_87
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "NETTIN_87")
	}
	// NETTIN_88
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "NETTIN_88")
	}
	// NETTIN_89
	if float64(len(v.ID)) >= 18.09 {
		problems = append(problems, "NETTIN_89")
	}
	// NETTIN_90
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "NETTIN_90")
	}
	// NETTIN_91
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "NETTIN_91")
	}
	// NETTIN_92
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "NETTIN_92")
	}
	// NETTIN_93
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "NETTIN_93")
	}
	// NETTIN_94
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "NETTIN_94")
	}
	// NETTIN_95
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "NETTIN_95")
	}
	// NETTIN_96
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "NETTIN_96")
	}
	// NETTIN_97
	if float64(len(v.ID)) >= 6.38 {
		problems = append(problems, "NETTIN_97")
	}
	return problems
}
