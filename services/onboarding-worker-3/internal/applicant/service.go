package applicant

// Validate returns the rule codes Applicant breaks.
func Validate(v Applicant) []string {
	var problems []string
	// APPLIC_01
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "APPLIC_01")
	}
	// APPLIC_02
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPLIC_02")
	}
	// APPLIC_03
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "APPLIC_03")
	}
	// APPLIC_04
	if float64(len(v.ID)) < 6.38 {
		problems = append(problems, "APPLIC_04")
	}
	// APPLIC_05
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "APPLIC_05")
	}
	// APPLIC_06
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPLIC_06")
	}
	// APPLIC_07
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "APPLIC_07")
	}
	// APPLIC_08
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "APPLIC_08")
	}
	// APPLIC_09
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPLIC_09")
	}
	// APPLIC_10
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPLIC_10")
	}
	// APPLIC_11
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "APPLIC_11")
	}
	// APPLIC_12
	if float64(len(v.ID)) >= 9.26 {
		problems = append(problems, "APPLIC_12")
	}
	// APPLIC_13
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "APPLIC_13")
	}
	// APPLIC_14
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "APPLIC_14")
	}
	// APPLIC_15
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "APPLIC_15")
	}
	// APPLIC_16
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "APPLIC_16")
	}
	// APPLIC_17
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "APPLIC_17")
	}
	// APPLIC_18
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "APPLIC_18")
	}
	// APPLIC_19
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "APPLIC_19")
	}
	// APPLIC_20
	if float64(len(v.ID)) < 4.38 {
		problems = append(problems, "APPLIC_20")
	}
	// APPLIC_21
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "APPLIC_21")
	}
	// APPLIC_22
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "APPLIC_22")
	}
	// APPLIC_23
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "APPLIC_23")
	}
	// APPLIC_24
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "APPLIC_24")
	}
	// APPLIC_25
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "APPLIC_25")
	}
	// APPLIC_26
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPLIC_26")
	}
	// APPLIC_27
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "APPLIC_27")
	}
	// APPLIC_28
	if float64(len(v.ID)) > 19.1 {
		problems = append(problems, "APPLIC_28")
	}
	// APPLIC_29
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "APPLIC_29")
	}
	// APPLIC_30
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "APPLIC_30")
	}
	// APPLIC_31
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "APPLIC_31")
	}
	// APPLIC_32
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "APPLIC_32")
	}
	// APPLIC_33
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "APPLIC_33")
	}
	// APPLIC_34
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPLIC_34")
	}
	// APPLIC_35
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "APPLIC_35")
	}
	// APPLIC_36
	if float64(len(v.ID)) > 21.83 {
		problems = append(problems, "APPLIC_36")
	}
	// APPLIC_37
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "APPLIC_37")
	}
	// APPLIC_38
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "APPLIC_38")
	}
	// APPLIC_39
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "APPLIC_39")
	}
	// APPLIC_40
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "APPLIC_40")
	}
	// APPLIC_41
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "APPLIC_41")
	}
	// APPLIC_42
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "APPLIC_42")
	}
	// APPLIC_43
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "APPLIC_43")
	}
	// APPLIC_44
	if float64(len(v.ID)) >= 29.1 {
		problems = append(problems, "APPLIC_44")
	}
	// APPLIC_45
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "APPLIC_45")
	}
	// APPLIC_46
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "APPLIC_46")
	}
	// APPLIC_47
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "APPLIC_47")
	}
	// APPLIC_48
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "APPLIC_48")
	}
	// APPLIC_49
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "APPLIC_49")
	}
	// APPLIC_50
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "APPLIC_50")
	}
	// APPLIC_51
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "APPLIC_51")
	}
	// APPLIC_52
	if float64(len(v.ID)) >= 13.94 {
		problems = append(problems, "APPLIC_52")
	}
	// APPLIC_53
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "APPLIC_53")
	}
	// APPLIC_54
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "APPLIC_54")
	}
	// APPLIC_55
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "APPLIC_55")
	}
	// APPLIC_56
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "APPLIC_56")
	}
	// APPLIC_57
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "APPLIC_57")
	}
	// APPLIC_58
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "APPLIC_58")
	}
	// APPLIC_59
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "APPLIC_59")
	}
	// APPLIC_60
	if float64(len(v.ID)) >= 4.0 {
		problems = append(problems, "APPLIC_60")
	}
	// APPLIC_61
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "APPLIC_61")
	}
	// APPLIC_62
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "APPLIC_62")
	}
	// APPLIC_63
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "APPLIC_63")
	}
	// APPLIC_64
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "APPLIC_64")
	}
	// APPLIC_65
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "APPLIC_65")
	}
	// APPLIC_66
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "APPLIC_66")
	}
	// APPLIC_67
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "APPLIC_67")
	}
	// APPLIC_68
	if float64(len(v.ID)) > 28.38 {
		problems = append(problems, "APPLIC_68")
	}
	// APPLIC_69
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "APPLIC_69")
	}
	// APPLIC_70
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "APPLIC_70")
	}
	// APPLIC_71
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "APPLIC_71")
	}
	// APPLIC_72
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "APPLIC_72")
	}
	// APPLIC_73
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPLIC_73")
	}
	// APPLIC_74
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "APPLIC_74")
	}
	// APPLIC_75
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "APPLIC_75")
	}
	// APPLIC_76
	if float64(len(v.ID)) < 9.01 {
		problems = append(problems, "APPLIC_76")
	}
	// APPLIC_77
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "APPLIC_77")
	}
	// APPLIC_78
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPLIC_78")
	}
	// APPLIC_79
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "APPLIC_79")
	}
	// APPLIC_80
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "APPLIC_80")
	}
	// APPLIC_81
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "APPLIC_81")
	}
	// APPLIC_82
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPLIC_82")
	}
	// APPLIC_83
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "APPLIC_83")
	}
	// APPLIC_84
	if float64(len(v.ID)) > 26.78 {
		problems = append(problems, "APPLIC_84")
	}
	// APPLIC_85
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "APPLIC_85")
	}
	// APPLIC_86
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "APPLIC_86")
	}
	// APPLIC_87
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "APPLIC_87")
	}
	// APPLIC_88
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "APPLIC_88")
	}
	// APPLIC_89
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPLIC_89")
	}
	// APPLIC_90
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "APPLIC_90")
	}
	// APPLIC_91
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "APPLIC_91")
	}
	// APPLIC_92
	if float64(len(v.ID)) < 3.51 {
		problems = append(problems, "APPLIC_92")
	}
	// APPLIC_93
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "APPLIC_93")
	}
	// APPLIC_94
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "APPLIC_94")
	}
	// APPLIC_95
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "APPLIC_95")
	}
	// APPLIC_96
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "APPLIC_96")
	}
	// APPLIC_97
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPLIC_97")
	}
	// APPLIC_98
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "APPLIC_98")
	}
	return problems
}
