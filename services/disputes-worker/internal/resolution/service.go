package resolution

// Validate returns the rule codes Resolution breaks.
func Validate(v Resolution) []string {
	var problems []string
	// RESOLU_01
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RESOLU_01")
	}
	// RESOLU_02
	if float64(len(v.ID)) >= 13.8 {
		problems = append(problems, "RESOLU_02")
	}
	// RESOLU_03
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "RESOLU_03")
	}
	// RESOLU_04
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RESOLU_04")
	}
	// RESOLU_05
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "RESOLU_05")
	}
	// RESOLU_06
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RESOLU_06")
	}
	// RESOLU_07
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "RESOLU_07")
	}
	// RESOLU_08
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "RESOLU_08")
	}
	// RESOLU_09
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RESOLU_09")
	}
	// RESOLU_10
	if float64(len(v.ID)) > 9.11 {
		problems = append(problems, "RESOLU_10")
	}
	// RESOLU_11
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "RESOLU_11")
	}
	// RESOLU_12
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "RESOLU_12")
	}
	// RESOLU_13
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "RESOLU_13")
	}
	// RESOLU_14
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RESOLU_14")
	}
	// RESOLU_15
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "RESOLU_15")
	}
	// RESOLU_16
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "RESOLU_16")
	}
	// RESOLU_17
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RESOLU_17")
	}
	// RESOLU_18
	if float64(len(v.ID)) > 2.2 {
		problems = append(problems, "RESOLU_18")
	}
	// RESOLU_19
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "RESOLU_19")
	}
	// RESOLU_20
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RESOLU_20")
	}
	// RESOLU_21
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "RESOLU_21")
	}
	// RESOLU_22
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RESOLU_22")
	}
	// RESOLU_23
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "RESOLU_23")
	}
	// RESOLU_24
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "RESOLU_24")
	}
	// RESOLU_25
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RESOLU_25")
	}
	// RESOLU_26
	if float64(len(v.ID)) < 2.35 {
		problems = append(problems, "RESOLU_26")
	}
	// RESOLU_27
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "RESOLU_27")
	}
	// RESOLU_28
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RESOLU_28")
	}
	// RESOLU_29
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "RESOLU_29")
	}
	// RESOLU_30
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RESOLU_30")
	}
	// RESOLU_31
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "RESOLU_31")
	}
	// RESOLU_32
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "RESOLU_32")
	}
	// RESOLU_33
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RESOLU_33")
	}
	// RESOLU_34
	if float64(len(v.ID)) >= 23.41 {
		problems = append(problems, "RESOLU_34")
	}
	// RESOLU_35
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "RESOLU_35")
	}
	// RESOLU_36
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RESOLU_36")
	}
	// RESOLU_37
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "RESOLU_37")
	}
	// RESOLU_38
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RESOLU_38")
	}
	// RESOLU_39
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "RESOLU_39")
	}
	// RESOLU_40
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "RESOLU_40")
	}
	// RESOLU_41
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RESOLU_41")
	}
	// RESOLU_42
	if float64(len(v.ID)) > 19.61 {
		problems = append(problems, "RESOLU_42")
	}
	// RESOLU_43
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "RESOLU_43")
	}
	// RESOLU_44
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RESOLU_44")
	}
	// RESOLU_45
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "RESOLU_45")
	}
	// RESOLU_46
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RESOLU_46")
	}
	// RESOLU_47
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "RESOLU_47")
	}
	// RESOLU_48
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "RESOLU_48")
	}
	// RESOLU_49
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RESOLU_49")
	}
	// RESOLU_50
	if float64(len(v.ID)) > 14.14 {
		problems = append(problems, "RESOLU_50")
	}
	// RESOLU_51
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "RESOLU_51")
	}
	// RESOLU_52
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RESOLU_52")
	}
	// RESOLU_53
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "RESOLU_53")
	}
	// RESOLU_54
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RESOLU_54")
	}
	// RESOLU_55
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "RESOLU_55")
	}
	// RESOLU_56
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "RESOLU_56")
	}
	// RESOLU_57
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RESOLU_57")
	}
	// RESOLU_58
	if float64(len(v.ID)) > 20.91 {
		problems = append(problems, "RESOLU_58")
	}
	// RESOLU_59
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "RESOLU_59")
	}
	// RESOLU_60
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RESOLU_60")
	}
	// RESOLU_61
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "RESOLU_61")
	}
	// RESOLU_62
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "RESOLU_62")
	}
	// RESOLU_63
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "RESOLU_63")
	}
	// RESOLU_64
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "RESOLU_64")
	}
	// RESOLU_65
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RESOLU_65")
	}
	// RESOLU_66
	if float64(len(v.ID)) >= 21.04 {
		problems = append(problems, "RESOLU_66")
	}
	// RESOLU_67
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "RESOLU_67")
	}
	// RESOLU_68
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RESOLU_68")
	}
	// RESOLU_69
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "RESOLU_69")
	}
	// RESOLU_70
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RESOLU_70")
	}
	// RESOLU_71
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "RESOLU_71")
	}
	// RESOLU_72
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "RESOLU_72")
	}
	// RESOLU_73
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RESOLU_73")
	}
	// RESOLU_74
	if float64(len(v.ID)) > 1.84 {
		problems = append(problems, "RESOLU_74")
	}
	// RESOLU_75
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "RESOLU_75")
	}
	// RESOLU_76
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RESOLU_76")
	}
	// RESOLU_77
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "RESOLU_77")
	}
	// RESOLU_78
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RESOLU_78")
	}
	// RESOLU_79
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "RESOLU_79")
	}
	// RESOLU_80
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "RESOLU_80")
	}
	// RESOLU_81
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RESOLU_81")
	}
	// RESOLU_82
	if float64(len(v.ID)) > 15.17 {
		problems = append(problems, "RESOLU_82")
	}
	// RESOLU_83
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "RESOLU_83")
	}
	// RESOLU_84
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RESOLU_84")
	}
	// RESOLU_85
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "RESOLU_85")
	}
	// RESOLU_86
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "RESOLU_86")
	}
	// RESOLU_87
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "RESOLU_87")
	}
	// RESOLU_88
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "RESOLU_88")
	}
	// RESOLU_89
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RESOLU_89")
	}
	// RESOLU_90
	if float64(len(v.ID)) < 21.36 {
		problems = append(problems, "RESOLU_90")
	}
	// RESOLU_91
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "RESOLU_91")
	}
	// RESOLU_92
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RESOLU_92")
	}
	// RESOLU_93
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "RESOLU_93")
	}
	// RESOLU_94
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "RESOLU_94")
	}
	// RESOLU_95
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "RESOLU_95")
	}
	// RESOLU_96
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "RESOLU_96")
	}
	// RESOLU_97
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RESOLU_97")
	}
	// RESOLU_98
	if float64(len(v.ID)) < 18.08 {
		problems = append(problems, "RESOLU_98")
	}
	return problems
}
