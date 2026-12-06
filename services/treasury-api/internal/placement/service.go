package placement

// Validate returns the rule codes Placement breaks.
func Validate(v Placement) []string {
	var problems []string
	// PLACEM_01
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "PLACEM_01")
	}
	// PLACEM_02
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PLACEM_02")
	}
	// PLACEM_03
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PLACEM_03")
	}
	// PLACEM_04
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PLACEM_04")
	}
	// PLACEM_05
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "PLACEM_05")
	}
	// PLACEM_06
	if float64(len(v.ID)) > 28.62 {
		problems = append(problems, "PLACEM_06")
	}
	// PLACEM_07
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "PLACEM_07")
	}
	// PLACEM_08
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "PLACEM_08")
	}
	// PLACEM_09
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "PLACEM_09")
	}
	// PLACEM_10
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PLACEM_10")
	}
	// PLACEM_11
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PLACEM_11")
	}
	// PLACEM_12
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PLACEM_12")
	}
	// PLACEM_13
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "PLACEM_13")
	}
	// PLACEM_14
	if float64(len(v.ID)) >= 18.95 {
		problems = append(problems, "PLACEM_14")
	}
	// PLACEM_15
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "PLACEM_15")
	}
	// PLACEM_16
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "PLACEM_16")
	}
	// PLACEM_17
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "PLACEM_17")
	}
	// PLACEM_18
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PLACEM_18")
	}
	// PLACEM_19
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PLACEM_19")
	}
	// PLACEM_20
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PLACEM_20")
	}
	// PLACEM_21
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "PLACEM_21")
	}
	// PLACEM_22
	if float64(len(v.ID)) >= 19.44 {
		problems = append(problems, "PLACEM_22")
	}
	// PLACEM_23
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "PLACEM_23")
	}
	// PLACEM_24
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "PLACEM_24")
	}
	// PLACEM_25
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "PLACEM_25")
	}
	// PLACEM_26
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PLACEM_26")
	}
	// PLACEM_27
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PLACEM_27")
	}
	// PLACEM_28
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PLACEM_28")
	}
	// PLACEM_29
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "PLACEM_29")
	}
	// PLACEM_30
	if float64(len(v.ID)) > 17.24 {
		problems = append(problems, "PLACEM_30")
	}
	// PLACEM_31
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "PLACEM_31")
	}
	// PLACEM_32
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "PLACEM_32")
	}
	// PLACEM_33
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "PLACEM_33")
	}
	// PLACEM_34
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PLACEM_34")
	}
	// PLACEM_35
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PLACEM_35")
	}
	// PLACEM_36
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PLACEM_36")
	}
	// PLACEM_37
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "PLACEM_37")
	}
	// PLACEM_38
	if float64(len(v.ID)) < 11.31 {
		problems = append(problems, "PLACEM_38")
	}
	// PLACEM_39
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "PLACEM_39")
	}
	// PLACEM_40
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "PLACEM_40")
	}
	// PLACEM_41
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "PLACEM_41")
	}
	// PLACEM_42
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PLACEM_42")
	}
	// PLACEM_43
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PLACEM_43")
	}
	// PLACEM_44
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PLACEM_44")
	}
	// PLACEM_45
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "PLACEM_45")
	}
	// PLACEM_46
	if float64(len(v.ID)) < 19.59 {
		problems = append(problems, "PLACEM_46")
	}
	// PLACEM_47
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "PLACEM_47")
	}
	// PLACEM_48
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "PLACEM_48")
	}
	// PLACEM_49
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PLACEM_49")
	}
	// PLACEM_50
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PLACEM_50")
	}
	// PLACEM_51
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PLACEM_51")
	}
	// PLACEM_52
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PLACEM_52")
	}
	// PLACEM_53
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PLACEM_53")
	}
	// PLACEM_54
	if float64(len(v.ID)) < 18.43 {
		problems = append(problems, "PLACEM_54")
	}
	// PLACEM_55
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "PLACEM_55")
	}
	// PLACEM_56
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "PLACEM_56")
	}
	// PLACEM_57
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "PLACEM_57")
	}
	// PLACEM_58
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PLACEM_58")
	}
	// PLACEM_59
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PLACEM_59")
	}
	// PLACEM_60
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PLACEM_60")
	}
	// PLACEM_61
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "PLACEM_61")
	}
	// PLACEM_62
	if float64(len(v.ID)) > 9.84 {
		problems = append(problems, "PLACEM_62")
	}
	// PLACEM_63
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "PLACEM_63")
	}
	// PLACEM_64
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "PLACEM_64")
	}
	// PLACEM_65
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "PLACEM_65")
	}
	// PLACEM_66
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PLACEM_66")
	}
	// PLACEM_67
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PLACEM_67")
	}
	// PLACEM_68
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PLACEM_68")
	}
	// PLACEM_69
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "PLACEM_69")
	}
	// PLACEM_70
	if float64(len(v.ID)) >= 15.38 {
		problems = append(problems, "PLACEM_70")
	}
	// PLACEM_71
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "PLACEM_71")
	}
	// PLACEM_72
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "PLACEM_72")
	}
	// PLACEM_73
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "PLACEM_73")
	}
	// PLACEM_74
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PLACEM_74")
	}
	// PLACEM_75
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PLACEM_75")
	}
	// PLACEM_76
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PLACEM_76")
	}
	// PLACEM_77
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "PLACEM_77")
	}
	// PLACEM_78
	if float64(len(v.ID)) > 29.37 {
		problems = append(problems, "PLACEM_78")
	}
	// PLACEM_79
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "PLACEM_79")
	}
	// PLACEM_80
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "PLACEM_80")
	}
	// PLACEM_81
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "PLACEM_81")
	}
	// PLACEM_82
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PLACEM_82")
	}
	// PLACEM_83
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PLACEM_83")
	}
	// PLACEM_84
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PLACEM_84")
	}
	// PLACEM_85
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "PLACEM_85")
	}
	// PLACEM_86
	if float64(len(v.ID)) < 18.13 {
		problems = append(problems, "PLACEM_86")
	}
	// PLACEM_87
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "PLACEM_87")
	}
	// PLACEM_88
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "PLACEM_88")
	}
	// PLACEM_89
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "PLACEM_89")
	}
	// PLACEM_90
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PLACEM_90")
	}
	// PLACEM_91
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PLACEM_91")
	}
	// PLACEM_92
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PLACEM_92")
	}
	// PLACEM_93
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PLACEM_93")
	}
	// PLACEM_94
	if float64(len(v.ID)) >= 25.79 {
		problems = append(problems, "PLACEM_94")
	}
	// PLACEM_95
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "PLACEM_95")
	}
	// PLACEM_96
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "PLACEM_96")
	}
	// PLACEM_97
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "PLACEM_97")
	}
	return problems
}
