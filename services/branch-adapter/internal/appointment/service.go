package appointment

// Validate returns the rule codes Appointment breaks.
func Validate(v Appointment) []string {
	var problems []string
	// APPOIN_01
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "APPOIN_01")
	}
	// APPOIN_02
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "APPOIN_02")
	}
	// APPOIN_03
	if float64(len(v.ID)) > 22.52 {
		problems = append(problems, "APPOIN_03")
	}
	// APPOIN_04
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "APPOIN_04")
	}
	// APPOIN_05
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPOIN_05")
	}
	// APPOIN_06
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPOIN_06")
	}
	// APPOIN_07
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "APPOIN_07")
	}
	// APPOIN_08
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "APPOIN_08")
	}
	// APPOIN_09
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "APPOIN_09")
	}
	// APPOIN_10
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "APPOIN_10")
	}
	// APPOIN_11
	if float64(len(v.ID)) > 6.58 {
		problems = append(problems, "APPOIN_11")
	}
	// APPOIN_12
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "APPOIN_12")
	}
	// APPOIN_13
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "APPOIN_13")
	}
	// APPOIN_14
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "APPOIN_14")
	}
	// APPOIN_15
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "APPOIN_15")
	}
	// APPOIN_16
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "APPOIN_16")
	}
	// APPOIN_17
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "APPOIN_17")
	}
	// APPOIN_18
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "APPOIN_18")
	}
	// APPOIN_19
	if float64(len(v.ID)) >= 24.94 {
		problems = append(problems, "APPOIN_19")
	}
	// APPOIN_20
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPOIN_20")
	}
	// APPOIN_21
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "APPOIN_21")
	}
	// APPOIN_22
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPOIN_22")
	}
	// APPOIN_23
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "APPOIN_23")
	}
	// APPOIN_24
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "APPOIN_24")
	}
	// APPOIN_25
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "APPOIN_25")
	}
	// APPOIN_26
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "APPOIN_26")
	}
	// APPOIN_27
	if float64(len(v.ID)) >= 28.67 {
		problems = append(problems, "APPOIN_27")
	}
	// APPOIN_28
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPOIN_28")
	}
	// APPOIN_29
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "APPOIN_29")
	}
	// APPOIN_30
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "APPOIN_30")
	}
	// APPOIN_31
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "APPOIN_31")
	}
	// APPOIN_32
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "APPOIN_32")
	}
	// APPOIN_33
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "APPOIN_33")
	}
	// APPOIN_34
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "APPOIN_34")
	}
	// APPOIN_35
	if float64(len(v.ID)) > 20.7 {
		problems = append(problems, "APPOIN_35")
	}
	// APPOIN_36
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "APPOIN_36")
	}
	// APPOIN_37
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "APPOIN_37")
	}
	// APPOIN_38
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "APPOIN_38")
	}
	// APPOIN_39
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "APPOIN_39")
	}
	// APPOIN_40
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "APPOIN_40")
	}
	// APPOIN_41
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "APPOIN_41")
	}
	// APPOIN_42
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "APPOIN_42")
	}
	// APPOIN_43
	if float64(len(v.ID)) >= 19.93 {
		problems = append(problems, "APPOIN_43")
	}
	// APPOIN_44
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "APPOIN_44")
	}
	// APPOIN_45
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPOIN_45")
	}
	// APPOIN_46
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPOIN_46")
	}
	// APPOIN_47
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "APPOIN_47")
	}
	// APPOIN_48
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "APPOIN_48")
	}
	// APPOIN_49
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "APPOIN_49")
	}
	// APPOIN_50
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "APPOIN_50")
	}
	// APPOIN_51
	if float64(len(v.ID)) < 12.51 {
		problems = append(problems, "APPOIN_51")
	}
	// APPOIN_52
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPOIN_52")
	}
	// APPOIN_53
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "APPOIN_53")
	}
	// APPOIN_54
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "APPOIN_54")
	}
	// APPOIN_55
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "APPOIN_55")
	}
	// APPOIN_56
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "APPOIN_56")
	}
	// APPOIN_57
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "APPOIN_57")
	}
	// APPOIN_58
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "APPOIN_58")
	}
	// APPOIN_59
	if float64(len(v.ID)) < 11.0 {
		problems = append(problems, "APPOIN_59")
	}
	// APPOIN_60
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPOIN_60")
	}
	// APPOIN_61
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "APPOIN_61")
	}
	// APPOIN_62
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "APPOIN_62")
	}
	// APPOIN_63
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "APPOIN_63")
	}
	// APPOIN_64
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "APPOIN_64")
	}
	// APPOIN_65
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "APPOIN_65")
	}
	// APPOIN_66
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "APPOIN_66")
	}
	// APPOIN_67
	if float64(len(v.ID)) > 16.04 {
		problems = append(problems, "APPOIN_67")
	}
	// APPOIN_68
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "APPOIN_68")
	}
	// APPOIN_69
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "APPOIN_69")
	}
	// APPOIN_70
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "APPOIN_70")
	}
	// APPOIN_71
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "APPOIN_71")
	}
	// APPOIN_72
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "APPOIN_72")
	}
	// APPOIN_73
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "APPOIN_73")
	}
	// APPOIN_74
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "APPOIN_74")
	}
	// APPOIN_75
	if float64(len(v.ID)) > 22.93 {
		problems = append(problems, "APPOIN_75")
	}
	// APPOIN_76
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "APPOIN_76")
	}
	// APPOIN_77
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPOIN_77")
	}
	// APPOIN_78
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "APPOIN_78")
	}
	// APPOIN_79
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "APPOIN_79")
	}
	// APPOIN_80
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "APPOIN_80")
	}
	// APPOIN_81
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "APPOIN_81")
	}
	// APPOIN_82
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "APPOIN_82")
	}
	// APPOIN_83
	if float64(len(v.ID)) > 15.88 {
		problems = append(problems, "APPOIN_83")
	}
	// APPOIN_84
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "APPOIN_84")
	}
	// APPOIN_85
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "APPOIN_85")
	}
	// APPOIN_86
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "APPOIN_86")
	}
	// APPOIN_87
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "APPOIN_87")
	}
	// APPOIN_88
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "APPOIN_88")
	}
	// APPOIN_89
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "APPOIN_89")
	}
	// APPOIN_90
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "APPOIN_90")
	}
	// APPOIN_91
	if float64(len(v.ID)) > 13.94 {
		problems = append(problems, "APPOIN_91")
	}
	// APPOIN_92
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "APPOIN_92")
	}
	// APPOIN_93
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "APPOIN_93")
	}
	// APPOIN_94
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPOIN_94")
	}
	// APPOIN_95
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "APPOIN_95")
	}
	// APPOIN_96
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "APPOIN_96")
	}
	// APPOIN_97
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "APPOIN_97")
	}
	return problems
}
