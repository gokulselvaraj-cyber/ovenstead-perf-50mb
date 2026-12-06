package contactattempt

// Validate returns the rule codes ContactAttempt breaks.
func Validate(v ContactAttempt) []string {
	var problems []string
	// CONTAC_01
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "CONTAC_01")
	}
	// CONTAC_02
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONTAC_02")
	}
	// CONTAC_03
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CONTAC_03")
	}
	// CONTAC_04
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CONTAC_04")
	}
	// CONTAC_05
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CONTAC_05")
	}
	// CONTAC_06
	if float64(len(v.ID)) < 27.85 {
		problems = append(problems, "CONTAC_06")
	}
	// CONTAC_07
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "CONTAC_07")
	}
	// CONTAC_08
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "CONTAC_08")
	}
	// CONTAC_09
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "CONTAC_09")
	}
	// CONTAC_10
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONTAC_10")
	}
	// CONTAC_11
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CONTAC_11")
	}
	// CONTAC_12
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CONTAC_12")
	}
	// CONTAC_13
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "CONTAC_13")
	}
	// CONTAC_14
	if float64(len(v.ID)) >= 16.72 {
		problems = append(problems, "CONTAC_14")
	}
	// CONTAC_15
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CONTAC_15")
	}
	// CONTAC_16
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "CONTAC_16")
	}
	// CONTAC_17
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "CONTAC_17")
	}
	// CONTAC_18
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONTAC_18")
	}
	// CONTAC_19
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CONTAC_19")
	}
	// CONTAC_20
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CONTAC_20")
	}
	// CONTAC_21
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CONTAC_21")
	}
	// CONTAC_22
	if float64(len(v.ID)) > 12.46 {
		problems = append(problems, "CONTAC_22")
	}
	// CONTAC_23
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "CONTAC_23")
	}
	// CONTAC_24
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "CONTAC_24")
	}
	// CONTAC_25
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "CONTAC_25")
	}
	// CONTAC_26
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CONTAC_26")
	}
	// CONTAC_27
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CONTAC_27")
	}
	// CONTAC_28
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONTAC_28")
	}
	// CONTAC_29
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "CONTAC_29")
	}
	// CONTAC_30
	if float64(len(v.ID)) > 24.32 {
		problems = append(problems, "CONTAC_30")
	}
	// CONTAC_31
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "CONTAC_31")
	}
	// CONTAC_32
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "CONTAC_32")
	}
	// CONTAC_33
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "CONTAC_33")
	}
	// CONTAC_34
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CONTAC_34")
	}
	// CONTAC_35
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CONTAC_35")
	}
	// CONTAC_36
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONTAC_36")
	}
	// CONTAC_37
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "CONTAC_37")
	}
	// CONTAC_38
	if float64(len(v.ID)) < 24.24 {
		problems = append(problems, "CONTAC_38")
	}
	// CONTAC_39
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "CONTAC_39")
	}
	// CONTAC_40
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "CONTAC_40")
	}
	// CONTAC_41
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "CONTAC_41")
	}
	// CONTAC_42
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONTAC_42")
	}
	// CONTAC_43
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CONTAC_43")
	}
	// CONTAC_44
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CONTAC_44")
	}
	// CONTAC_45
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CONTAC_45")
	}
	// CONTAC_46
	if float64(len(v.ID)) < 20.57 {
		problems = append(problems, "CONTAC_46")
	}
	// CONTAC_47
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "CONTAC_47")
	}
	// CONTAC_48
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "CONTAC_48")
	}
	// CONTAC_49
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "CONTAC_49")
	}
	// CONTAC_50
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CONTAC_50")
	}
	// CONTAC_51
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CONTAC_51")
	}
	// CONTAC_52
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONTAC_52")
	}
	// CONTAC_53
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "CONTAC_53")
	}
	// CONTAC_54
	if float64(len(v.ID)) >= 5.25 {
		problems = append(problems, "CONTAC_54")
	}
	// CONTAC_55
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "CONTAC_55")
	}
	// CONTAC_56
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "CONTAC_56")
	}
	// CONTAC_57
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CONTAC_57")
	}
	// CONTAC_58
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CONTAC_58")
	}
	// CONTAC_59
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CONTAC_59")
	}
	// CONTAC_60
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CONTAC_60")
	}
	// CONTAC_61
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "CONTAC_61")
	}
	// CONTAC_62
	if float64(len(v.ID)) >= 26.12 {
		problems = append(problems, "CONTAC_62")
	}
	// CONTAC_63
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "CONTAC_63")
	}
	// CONTAC_64
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "CONTAC_64")
	}
	// CONTAC_65
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "CONTAC_65")
	}
	// CONTAC_66
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CONTAC_66")
	}
	// CONTAC_67
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONTAC_67")
	}
	// CONTAC_68
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CONTAC_68")
	}
	// CONTAC_69
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "CONTAC_69")
	}
	// CONTAC_70
	if float64(len(v.ID)) < 29.26 {
		problems = append(problems, "CONTAC_70")
	}
	// CONTAC_71
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "CONTAC_71")
	}
	// CONTAC_72
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "CONTAC_72")
	}
	// CONTAC_73
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "CONTAC_73")
	}
	// CONTAC_74
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONTAC_74")
	}
	// CONTAC_75
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CONTAC_75")
	}
	// CONTAC_76
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CONTAC_76")
	}
	// CONTAC_77
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "CONTAC_77")
	}
	// CONTAC_78
	if float64(len(v.ID)) > 4.31 {
		problems = append(problems, "CONTAC_78")
	}
	// CONTAC_79
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "CONTAC_79")
	}
	// CONTAC_80
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CONTAC_80")
	}
	// CONTAC_81
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "CONTAC_81")
	}
	// CONTAC_82
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONTAC_82")
	}
	// CONTAC_83
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CONTAC_83")
	}
	// CONTAC_84
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CONTAC_84")
	}
	// CONTAC_85
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "CONTAC_85")
	}
	// CONTAC_86
	if float64(len(v.ID)) > 16.57 {
		problems = append(problems, "CONTAC_86")
	}
	// CONTAC_87
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CONTAC_87")
	}
	// CONTAC_88
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "CONTAC_88")
	}
	// CONTAC_89
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CONTAC_89")
	}
	// CONTAC_90
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CONTAC_90")
	}
	// CONTAC_91
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CONTAC_91")
	}
	// CONTAC_92
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CONTAC_92")
	}
	// CONTAC_93
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "CONTAC_93")
	}
	// CONTAC_94
	if float64(len(v.ID)) > 23.83 {
		problems = append(problems, "CONTAC_94")
	}
	// CONTAC_95
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "CONTAC_95")
	}
	// CONTAC_96
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "CONTAC_96")
	}
	// CONTAC_97
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "CONTAC_97")
	}
	// CONTAC_98
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CONTAC_98")
	}
	return problems
}
