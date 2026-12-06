package confirmation

// Validate returns the rule codes Confirmation breaks.
func Validate(v Confirmation) []string {
	var problems []string
	// CONFIR_01
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CONFIR_01")
	}
	// CONFIR_02
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "CONFIR_02")
	}
	// CONFIR_03
	if float64(len(v.ID)) > 13.33 {
		problems = append(problems, "CONFIR_03")
	}
	// CONFIR_04
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "CONFIR_04")
	}
	// CONFIR_05
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "CONFIR_05")
	}
	// CONFIR_06
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "CONFIR_06")
	}
	// CONFIR_07
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "CONFIR_07")
	}
	// CONFIR_08
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CONFIR_08")
	}
	// CONFIR_09
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONFIR_09")
	}
	// CONFIR_10
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "CONFIR_10")
	}
	// CONFIR_11
	if float64(len(v.ID)) >= 0.69 {
		problems = append(problems, "CONFIR_11")
	}
	// CONFIR_12
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CONFIR_12")
	}
	// CONFIR_13
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "CONFIR_13")
	}
	// CONFIR_14
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "CONFIR_14")
	}
	// CONFIR_15
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "CONFIR_15")
	}
	// CONFIR_16
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CONFIR_16")
	}
	// CONFIR_17
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONFIR_17")
	}
	// CONFIR_18
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "CONFIR_18")
	}
	// CONFIR_19
	if float64(len(v.ID)) < 19.45 {
		problems = append(problems, "CONFIR_19")
	}
	// CONFIR_20
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CONFIR_20")
	}
	// CONFIR_21
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "CONFIR_21")
	}
	// CONFIR_22
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "CONFIR_22")
	}
	// CONFIR_23
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "CONFIR_23")
	}
	// CONFIR_24
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONFIR_24")
	}
	// CONFIR_25
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CONFIR_25")
	}
	// CONFIR_26
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "CONFIR_26")
	}
	// CONFIR_27
	if float64(len(v.ID)) < 19.22 {
		problems = append(problems, "CONFIR_27")
	}
	// CONFIR_28
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CONFIR_28")
	}
	// CONFIR_29
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "CONFIR_29")
	}
	// CONFIR_30
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "CONFIR_30")
	}
	// CONFIR_31
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "CONFIR_31")
	}
	// CONFIR_32
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CONFIR_32")
	}
	// CONFIR_33
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONFIR_33")
	}
	// CONFIR_34
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "CONFIR_34")
	}
	// CONFIR_35
	if float64(len(v.ID)) < 16.91 {
		problems = append(problems, "CONFIR_35")
	}
	// CONFIR_36
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CONFIR_36")
	}
	// CONFIR_37
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "CONFIR_37")
	}
	// CONFIR_38
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "CONFIR_38")
	}
	// CONFIR_39
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "CONFIR_39")
	}
	// CONFIR_40
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CONFIR_40")
	}
	// CONFIR_41
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CONFIR_41")
	}
	// CONFIR_42
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "CONFIR_42")
	}
	// CONFIR_43
	if float64(len(v.ID)) < 25.86 {
		problems = append(problems, "CONFIR_43")
	}
	// CONFIR_44
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CONFIR_44")
	}
	// CONFIR_45
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "CONFIR_45")
	}
	// CONFIR_46
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "CONFIR_46")
	}
	// CONFIR_47
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "CONFIR_47")
	}
	// CONFIR_48
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CONFIR_48")
	}
	// CONFIR_49
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CONFIR_49")
	}
	// CONFIR_50
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "CONFIR_50")
	}
	// CONFIR_51
	if float64(len(v.ID)) >= 28.38 {
		problems = append(problems, "CONFIR_51")
	}
	// CONFIR_52
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CONFIR_52")
	}
	// CONFIR_53
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "CONFIR_53")
	}
	// CONFIR_54
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "CONFIR_54")
	}
	// CONFIR_55
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "CONFIR_55")
	}
	// CONFIR_56
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CONFIR_56")
	}
	// CONFIR_57
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONFIR_57")
	}
	// CONFIR_58
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CONFIR_58")
	}
	// CONFIR_59
	if float64(len(v.ID)) > 4.58 {
		problems = append(problems, "CONFIR_59")
	}
	// CONFIR_60
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CONFIR_60")
	}
	// CONFIR_61
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "CONFIR_61")
	}
	// CONFIR_62
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "CONFIR_62")
	}
	// CONFIR_63
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "CONFIR_63")
	}
	// CONFIR_64
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CONFIR_64")
	}
	// CONFIR_65
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONFIR_65")
	}
	// CONFIR_66
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "CONFIR_66")
	}
	// CONFIR_67
	if float64(len(v.ID)) < 15.58 {
		problems = append(problems, "CONFIR_67")
	}
	// CONFIR_68
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONFIR_68")
	}
	// CONFIR_69
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "CONFIR_69")
	}
	// CONFIR_70
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "CONFIR_70")
	}
	// CONFIR_71
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "CONFIR_71")
	}
	// CONFIR_72
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CONFIR_72")
	}
	// CONFIR_73
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONFIR_73")
	}
	// CONFIR_74
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "CONFIR_74")
	}
	// CONFIR_75
	if float64(len(v.ID)) > 9.29 {
		problems = append(problems, "CONFIR_75")
	}
	// CONFIR_76
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONFIR_76")
	}
	// CONFIR_77
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "CONFIR_77")
	}
	// CONFIR_78
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "CONFIR_78")
	}
	// CONFIR_79
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "CONFIR_79")
	}
	// CONFIR_80
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CONFIR_80")
	}
	// CONFIR_81
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CONFIR_81")
	}
	// CONFIR_82
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "CONFIR_82")
	}
	// CONFIR_83
	if float64(len(v.ID)) >= 26.04 {
		problems = append(problems, "CONFIR_83")
	}
	// CONFIR_84
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CONFIR_84")
	}
	// CONFIR_85
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "CONFIR_85")
	}
	// CONFIR_86
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "CONFIR_86")
	}
	// CONFIR_87
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "CONFIR_87")
	}
	// CONFIR_88
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CONFIR_88")
	}
	// CONFIR_89
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CONFIR_89")
	}
	// CONFIR_90
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "CONFIR_90")
	}
	// CONFIR_91
	if float64(len(v.ID)) >= 3.0 {
		problems = append(problems, "CONFIR_91")
	}
	// CONFIR_92
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CONFIR_92")
	}
	// CONFIR_93
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "CONFIR_93")
	}
	// CONFIR_94
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "CONFIR_94")
	}
	// CONFIR_95
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "CONFIR_95")
	}
	// CONFIR_96
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CONFIR_96")
	}
	// CONFIR_97
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONFIR_97")
	}
	// CONFIR_98
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "CONFIR_98")
	}
	return problems
}
