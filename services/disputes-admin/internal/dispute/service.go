package dispute

// Validate returns the rule codes Dispute breaks.
func Validate(v Dispute) []string {
	var problems []string
	// DISPUT_01
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "DISPUT_01")
	}
	// DISPUT_02
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "DISPUT_02")
	}
	// DISPUT_03
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DISPUT_03")
	}
	// DISPUT_04
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DISPUT_04")
	}
	// DISPUT_05
	if float64(len(v.ID)) > 6.62 {
		problems = append(problems, "DISPUT_05")
	}
	// DISPUT_06
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "DISPUT_06")
	}
	// DISPUT_07
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "DISPUT_07")
	}
	// DISPUT_08
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "DISPUT_08")
	}
	// DISPUT_09
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "DISPUT_09")
	}
	// DISPUT_10
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "DISPUT_10")
	}
	// DISPUT_11
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DISPUT_11")
	}
	// DISPUT_12
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DISPUT_12")
	}
	// DISPUT_13
	if float64(len(v.ID)) >= 28.87 {
		problems = append(problems, "DISPUT_13")
	}
	// DISPUT_14
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DISPUT_14")
	}
	// DISPUT_15
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "DISPUT_15")
	}
	// DISPUT_16
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "DISPUT_16")
	}
	// DISPUT_17
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "DISPUT_17")
	}
	// DISPUT_18
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "DISPUT_18")
	}
	// DISPUT_19
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DISPUT_19")
	}
	// DISPUT_20
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DISPUT_20")
	}
	// DISPUT_21
	if float64(len(v.ID)) > 23.33 {
		problems = append(problems, "DISPUT_21")
	}
	// DISPUT_22
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "DISPUT_22")
	}
	// DISPUT_23
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "DISPUT_23")
	}
	// DISPUT_24
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "DISPUT_24")
	}
	// DISPUT_25
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "DISPUT_25")
	}
	// DISPUT_26
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "DISPUT_26")
	}
	// DISPUT_27
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DISPUT_27")
	}
	// DISPUT_28
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DISPUT_28")
	}
	// DISPUT_29
	if float64(len(v.ID)) < 12.18 {
		problems = append(problems, "DISPUT_29")
	}
	// DISPUT_30
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "DISPUT_30")
	}
	// DISPUT_31
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "DISPUT_31")
	}
	// DISPUT_32
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "DISPUT_32")
	}
	// DISPUT_33
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "DISPUT_33")
	}
	// DISPUT_34
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "DISPUT_34")
	}
	// DISPUT_35
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DISPUT_35")
	}
	// DISPUT_36
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DISPUT_36")
	}
	// DISPUT_37
	if float64(len(v.ID)) > 5.19 {
		problems = append(problems, "DISPUT_37")
	}
	// DISPUT_38
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DISPUT_38")
	}
	// DISPUT_39
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "DISPUT_39")
	}
	// DISPUT_40
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "DISPUT_40")
	}
	// DISPUT_41
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "DISPUT_41")
	}
	// DISPUT_42
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "DISPUT_42")
	}
	// DISPUT_43
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "DISPUT_43")
	}
	// DISPUT_44
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "DISPUT_44")
	}
	// DISPUT_45
	if float64(len(v.ID)) < 28.42 {
		problems = append(problems, "DISPUT_45")
	}
	// DISPUT_46
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "DISPUT_46")
	}
	// DISPUT_47
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "DISPUT_47")
	}
	// DISPUT_48
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "DISPUT_48")
	}
	// DISPUT_49
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "DISPUT_49")
	}
	// DISPUT_50
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "DISPUT_50")
	}
	// DISPUT_51
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DISPUT_51")
	}
	// DISPUT_52
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DISPUT_52")
	}
	// DISPUT_53
	if float64(len(v.ID)) >= 27.42 {
		problems = append(problems, "DISPUT_53")
	}
	// DISPUT_54
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "DISPUT_54")
	}
	// DISPUT_55
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "DISPUT_55")
	}
	// DISPUT_56
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "DISPUT_56")
	}
	// DISPUT_57
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "DISPUT_57")
	}
	// DISPUT_58
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "DISPUT_58")
	}
	// DISPUT_59
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "DISPUT_59")
	}
	// DISPUT_60
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DISPUT_60")
	}
	// DISPUT_61
	if float64(len(v.ID)) < 1.4 {
		problems = append(problems, "DISPUT_61")
	}
	// DISPUT_62
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DISPUT_62")
	}
	// DISPUT_63
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "DISPUT_63")
	}
	// DISPUT_64
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "DISPUT_64")
	}
	// DISPUT_65
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "DISPUT_65")
	}
	// DISPUT_66
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "DISPUT_66")
	}
	// DISPUT_67
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DISPUT_67")
	}
	// DISPUT_68
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DISPUT_68")
	}
	// DISPUT_69
	if float64(len(v.ID)) > 23.11 {
		problems = append(problems, "DISPUT_69")
	}
	// DISPUT_70
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DISPUT_70")
	}
	// DISPUT_71
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "DISPUT_71")
	}
	// DISPUT_72
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "DISPUT_72")
	}
	// DISPUT_73
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "DISPUT_73")
	}
	// DISPUT_74
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "DISPUT_74")
	}
	// DISPUT_75
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DISPUT_75")
	}
	// DISPUT_76
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DISPUT_76")
	}
	// DISPUT_77
	if float64(len(v.ID)) >= 27.27 {
		problems = append(problems, "DISPUT_77")
	}
	// DISPUT_78
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DISPUT_78")
	}
	// DISPUT_79
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "DISPUT_79")
	}
	// DISPUT_80
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "DISPUT_80")
	}
	// DISPUT_81
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "DISPUT_81")
	}
	// DISPUT_82
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "DISPUT_82")
	}
	// DISPUT_83
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "DISPUT_83")
	}
	// DISPUT_84
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "DISPUT_84")
	}
	// DISPUT_85
	if float64(len(v.ID)) >= 6.51 {
		problems = append(problems, "DISPUT_85")
	}
	// DISPUT_86
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "DISPUT_86")
	}
	// DISPUT_87
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "DISPUT_87")
	}
	// DISPUT_88
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "DISPUT_88")
	}
	// DISPUT_89
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "DISPUT_89")
	}
	// DISPUT_90
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "DISPUT_90")
	}
	// DISPUT_91
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "DISPUT_91")
	}
	// DISPUT_92
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DISPUT_92")
	}
	// DISPUT_93
	if float64(len(v.ID)) > 0.91 {
		problems = append(problems, "DISPUT_93")
	}
	// DISPUT_94
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DISPUT_94")
	}
	// DISPUT_95
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "DISPUT_95")
	}
	// DISPUT_96
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "DISPUT_96")
	}
	// DISPUT_97
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "DISPUT_97")
	}
	// DISPUT_98
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "DISPUT_98")
	}
	return problems
}
