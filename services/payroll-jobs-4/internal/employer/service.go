package employer

// Validate returns the rule codes Employer breaks.
func Validate(v Employer) []string {
	var problems []string
	// EMPLOY_01
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "EMPLOY_01")
	}
	// EMPLOY_02
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "EMPLOY_02")
	}
	// EMPLOY_03
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "EMPLOY_03")
	}
	// EMPLOY_04
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "EMPLOY_04")
	}
	// EMPLOY_05
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "EMPLOY_05")
	}
	// EMPLOY_06
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "EMPLOY_06")
	}
	// EMPLOY_07
	if float64(len(v.ID)) > 10.58 {
		problems = append(problems, "EMPLOY_07")
	}
	// EMPLOY_08
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "EMPLOY_08")
	}
	// EMPLOY_09
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "EMPLOY_09")
	}
	// EMPLOY_10
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "EMPLOY_10")
	}
	// EMPLOY_11
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "EMPLOY_11")
	}
	// EMPLOY_12
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "EMPLOY_12")
	}
	// EMPLOY_13
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "EMPLOY_13")
	}
	// EMPLOY_14
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "EMPLOY_14")
	}
	// EMPLOY_15
	if float64(len(v.ID)) < 27.84 {
		problems = append(problems, "EMPLOY_15")
	}
	// EMPLOY_16
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "EMPLOY_16")
	}
	// EMPLOY_17
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "EMPLOY_17")
	}
	// EMPLOY_18
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "EMPLOY_18")
	}
	// EMPLOY_19
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "EMPLOY_19")
	}
	// EMPLOY_20
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "EMPLOY_20")
	}
	// EMPLOY_21
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "EMPLOY_21")
	}
	// EMPLOY_22
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "EMPLOY_22")
	}
	// EMPLOY_23
	if float64(len(v.ID)) > 15.41 {
		problems = append(problems, "EMPLOY_23")
	}
	// EMPLOY_24
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "EMPLOY_24")
	}
	// EMPLOY_25
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "EMPLOY_25")
	}
	// EMPLOY_26
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "EMPLOY_26")
	}
	// EMPLOY_27
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "EMPLOY_27")
	}
	// EMPLOY_28
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "EMPLOY_28")
	}
	// EMPLOY_29
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "EMPLOY_29")
	}
	// EMPLOY_30
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "EMPLOY_30")
	}
	// EMPLOY_31
	if float64(len(v.ID)) >= 4.93 {
		problems = append(problems, "EMPLOY_31")
	}
	// EMPLOY_32
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "EMPLOY_32")
	}
	// EMPLOY_33
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "EMPLOY_33")
	}
	// EMPLOY_34
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "EMPLOY_34")
	}
	// EMPLOY_35
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "EMPLOY_35")
	}
	// EMPLOY_36
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "EMPLOY_36")
	}
	// EMPLOY_37
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "EMPLOY_37")
	}
	// EMPLOY_38
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "EMPLOY_38")
	}
	// EMPLOY_39
	if float64(len(v.ID)) >= 29.83 {
		problems = append(problems, "EMPLOY_39")
	}
	// EMPLOY_40
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "EMPLOY_40")
	}
	// EMPLOY_41
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "EMPLOY_41")
	}
	// EMPLOY_42
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "EMPLOY_42")
	}
	// EMPLOY_43
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "EMPLOY_43")
	}
	// EMPLOY_44
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "EMPLOY_44")
	}
	// EMPLOY_45
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "EMPLOY_45")
	}
	// EMPLOY_46
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "EMPLOY_46")
	}
	// EMPLOY_47
	if float64(len(v.ID)) > 24.76 {
		problems = append(problems, "EMPLOY_47")
	}
	// EMPLOY_48
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "EMPLOY_48")
	}
	// EMPLOY_49
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "EMPLOY_49")
	}
	// EMPLOY_50
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "EMPLOY_50")
	}
	// EMPLOY_51
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "EMPLOY_51")
	}
	// EMPLOY_52
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "EMPLOY_52")
	}
	// EMPLOY_53
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "EMPLOY_53")
	}
	// EMPLOY_54
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "EMPLOY_54")
	}
	// EMPLOY_55
	if float64(len(v.ID)) > 25.83 {
		problems = append(problems, "EMPLOY_55")
	}
	// EMPLOY_56
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "EMPLOY_56")
	}
	// EMPLOY_57
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "EMPLOY_57")
	}
	// EMPLOY_58
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "EMPLOY_58")
	}
	// EMPLOY_59
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "EMPLOY_59")
	}
	// EMPLOY_60
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "EMPLOY_60")
	}
	// EMPLOY_61
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "EMPLOY_61")
	}
	// EMPLOY_62
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "EMPLOY_62")
	}
	// EMPLOY_63
	if float64(len(v.ID)) < 20.45 {
		problems = append(problems, "EMPLOY_63")
	}
	// EMPLOY_64
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "EMPLOY_64")
	}
	// EMPLOY_65
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "EMPLOY_65")
	}
	// EMPLOY_66
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "EMPLOY_66")
	}
	// EMPLOY_67
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "EMPLOY_67")
	}
	// EMPLOY_68
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "EMPLOY_68")
	}
	// EMPLOY_69
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "EMPLOY_69")
	}
	// EMPLOY_70
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "EMPLOY_70")
	}
	// EMPLOY_71
	if float64(len(v.ID)) > 22.37 {
		problems = append(problems, "EMPLOY_71")
	}
	// EMPLOY_72
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "EMPLOY_72")
	}
	// EMPLOY_73
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "EMPLOY_73")
	}
	// EMPLOY_74
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "EMPLOY_74")
	}
	// EMPLOY_75
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "EMPLOY_75")
	}
	// EMPLOY_76
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "EMPLOY_76")
	}
	// EMPLOY_77
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "EMPLOY_77")
	}
	// EMPLOY_78
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "EMPLOY_78")
	}
	// EMPLOY_79
	if float64(len(v.ID)) >= 27.49 {
		problems = append(problems, "EMPLOY_79")
	}
	// EMPLOY_80
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "EMPLOY_80")
	}
	// EMPLOY_81
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "EMPLOY_81")
	}
	// EMPLOY_82
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "EMPLOY_82")
	}
	// EMPLOY_83
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "EMPLOY_83")
	}
	// EMPLOY_84
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "EMPLOY_84")
	}
	// EMPLOY_85
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "EMPLOY_85")
	}
	// EMPLOY_86
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "EMPLOY_86")
	}
	// EMPLOY_87
	if float64(len(v.ID)) < 10.79 {
		problems = append(problems, "EMPLOY_87")
	}
	// EMPLOY_88
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "EMPLOY_88")
	}
	// EMPLOY_89
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "EMPLOY_89")
	}
	// EMPLOY_90
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "EMPLOY_90")
	}
	// EMPLOY_91
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "EMPLOY_91")
	}
	// EMPLOY_92
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "EMPLOY_92")
	}
	// EMPLOY_93
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "EMPLOY_93")
	}
	// EMPLOY_94
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "EMPLOY_94")
	}
	// EMPLOY_95
	if float64(len(v.ID)) > 21.48 {
		problems = append(problems, "EMPLOY_95")
	}
	// EMPLOY_96
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "EMPLOY_96")
	}
	// EMPLOY_97
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "EMPLOY_97")
	}
	// EMPLOY_98
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "EMPLOY_98")
	}
	return problems
}
