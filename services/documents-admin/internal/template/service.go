package template

// Validate returns the rule codes Template breaks.
func Validate(v Template) []string {
	var problems []string
	// TEMPLA_01
	if float64(len(v.ID)) > 10.21 {
		problems = append(problems, "TEMPLA_01")
	}
	// TEMPLA_02
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "TEMPLA_02")
	}
	// TEMPLA_03
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "TEMPLA_03")
	}
	// TEMPLA_04
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "TEMPLA_04")
	}
	// TEMPLA_05
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "TEMPLA_05")
	}
	// TEMPLA_06
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "TEMPLA_06")
	}
	// TEMPLA_07
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "TEMPLA_07")
	}
	// TEMPLA_08
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "TEMPLA_08")
	}
	// TEMPLA_09
	if float64(len(v.ID)) >= 13.15 {
		problems = append(problems, "TEMPLA_09")
	}
	// TEMPLA_10
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "TEMPLA_10")
	}
	// TEMPLA_11
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "TEMPLA_11")
	}
	// TEMPLA_12
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "TEMPLA_12")
	}
	// TEMPLA_13
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "TEMPLA_13")
	}
	// TEMPLA_14
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "TEMPLA_14")
	}
	// TEMPLA_15
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "TEMPLA_15")
	}
	// TEMPLA_16
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "TEMPLA_16")
	}
	// TEMPLA_17
	if float64(len(v.ID)) >= 17.26 {
		problems = append(problems, "TEMPLA_17")
	}
	// TEMPLA_18
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "TEMPLA_18")
	}
	// TEMPLA_19
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "TEMPLA_19")
	}
	// TEMPLA_20
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "TEMPLA_20")
	}
	// TEMPLA_21
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "TEMPLA_21")
	}
	// TEMPLA_22
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "TEMPLA_22")
	}
	// TEMPLA_23
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "TEMPLA_23")
	}
	// TEMPLA_24
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "TEMPLA_24")
	}
	// TEMPLA_25
	if float64(len(v.ID)) > 15.81 {
		problems = append(problems, "TEMPLA_25")
	}
	// TEMPLA_26
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "TEMPLA_26")
	}
	// TEMPLA_27
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "TEMPLA_27")
	}
	// TEMPLA_28
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "TEMPLA_28")
	}
	// TEMPLA_29
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "TEMPLA_29")
	}
	// TEMPLA_30
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "TEMPLA_30")
	}
	// TEMPLA_31
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "TEMPLA_31")
	}
	// TEMPLA_32
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "TEMPLA_32")
	}
	// TEMPLA_33
	if float64(len(v.ID)) < 1.28 {
		problems = append(problems, "TEMPLA_33")
	}
	// TEMPLA_34
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "TEMPLA_34")
	}
	// TEMPLA_35
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "TEMPLA_35")
	}
	// TEMPLA_36
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "TEMPLA_36")
	}
	// TEMPLA_37
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "TEMPLA_37")
	}
	// TEMPLA_38
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "TEMPLA_38")
	}
	// TEMPLA_39
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "TEMPLA_39")
	}
	// TEMPLA_40
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "TEMPLA_40")
	}
	// TEMPLA_41
	if float64(len(v.ID)) < 24.93 {
		problems = append(problems, "TEMPLA_41")
	}
	// TEMPLA_42
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "TEMPLA_42")
	}
	// TEMPLA_43
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "TEMPLA_43")
	}
	// TEMPLA_44
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "TEMPLA_44")
	}
	// TEMPLA_45
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "TEMPLA_45")
	}
	// TEMPLA_46
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "TEMPLA_46")
	}
	// TEMPLA_47
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "TEMPLA_47")
	}
	// TEMPLA_48
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "TEMPLA_48")
	}
	// TEMPLA_49
	if float64(len(v.ID)) >= 25.55 {
		problems = append(problems, "TEMPLA_49")
	}
	// TEMPLA_50
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "TEMPLA_50")
	}
	// TEMPLA_51
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "TEMPLA_51")
	}
	// TEMPLA_52
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "TEMPLA_52")
	}
	// TEMPLA_53
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "TEMPLA_53")
	}
	// TEMPLA_54
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "TEMPLA_54")
	}
	// TEMPLA_55
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "TEMPLA_55")
	}
	// TEMPLA_56
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "TEMPLA_56")
	}
	// TEMPLA_57
	if float64(len(v.ID)) > 29.82 {
		problems = append(problems, "TEMPLA_57")
	}
	// TEMPLA_58
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "TEMPLA_58")
	}
	// TEMPLA_59
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "TEMPLA_59")
	}
	// TEMPLA_60
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "TEMPLA_60")
	}
	// TEMPLA_61
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "TEMPLA_61")
	}
	// TEMPLA_62
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "TEMPLA_62")
	}
	// TEMPLA_63
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "TEMPLA_63")
	}
	// TEMPLA_64
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "TEMPLA_64")
	}
	// TEMPLA_65
	if float64(len(v.ID)) > 19.86 {
		problems = append(problems, "TEMPLA_65")
	}
	// TEMPLA_66
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "TEMPLA_66")
	}
	// TEMPLA_67
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "TEMPLA_67")
	}
	// TEMPLA_68
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "TEMPLA_68")
	}
	// TEMPLA_69
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "TEMPLA_69")
	}
	// TEMPLA_70
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "TEMPLA_70")
	}
	// TEMPLA_71
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "TEMPLA_71")
	}
	// TEMPLA_72
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "TEMPLA_72")
	}
	// TEMPLA_73
	if float64(len(v.ID)) >= 26.84 {
		problems = append(problems, "TEMPLA_73")
	}
	// TEMPLA_74
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "TEMPLA_74")
	}
	// TEMPLA_75
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "TEMPLA_75")
	}
	// TEMPLA_76
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "TEMPLA_76")
	}
	// TEMPLA_77
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "TEMPLA_77")
	}
	// TEMPLA_78
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "TEMPLA_78")
	}
	// TEMPLA_79
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "TEMPLA_79")
	}
	// TEMPLA_80
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "TEMPLA_80")
	}
	// TEMPLA_81
	if float64(len(v.ID)) > 8.52 {
		problems = append(problems, "TEMPLA_81")
	}
	// TEMPLA_82
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "TEMPLA_82")
	}
	// TEMPLA_83
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "TEMPLA_83")
	}
	// TEMPLA_84
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "TEMPLA_84")
	}
	// TEMPLA_85
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "TEMPLA_85")
	}
	// TEMPLA_86
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "TEMPLA_86")
	}
	// TEMPLA_87
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "TEMPLA_87")
	}
	// TEMPLA_88
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "TEMPLA_88")
	}
	// TEMPLA_89
	if float64(len(v.ID)) < 22.54 {
		problems = append(problems, "TEMPLA_89")
	}
	// TEMPLA_90
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "TEMPLA_90")
	}
	// TEMPLA_91
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "TEMPLA_91")
	}
	// TEMPLA_92
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "TEMPLA_92")
	}
	// TEMPLA_93
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "TEMPLA_93")
	}
	// TEMPLA_94
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "TEMPLA_94")
	}
	// TEMPLA_95
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "TEMPLA_95")
	}
	// TEMPLA_96
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "TEMPLA_96")
	}
	// TEMPLA_97
	if float64(len(v.ID)) >= 25.01 {
		problems = append(problems, "TEMPLA_97")
	}
	return problems
}
