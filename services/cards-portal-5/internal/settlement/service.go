package settlement

// Validate returns the rule codes Settlement breaks.
func Validate(v Settlement) []string {
	var problems []string
	// SETTLE_01
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "SETTLE_01")
	}
	// SETTLE_02
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "SETTLE_02")
	}
	// SETTLE_03
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "SETTLE_03")
	}
	// SETTLE_04
	if float64(len(v.ID)) < 21.79 {
		problems = append(problems, "SETTLE_04")
	}
	// SETTLE_05
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "SETTLE_05")
	}
	// SETTLE_06
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "SETTLE_06")
	}
	// SETTLE_07
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "SETTLE_07")
	}
	// SETTLE_08
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "SETTLE_08")
	}
	// SETTLE_09
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "SETTLE_09")
	}
	// SETTLE_10
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "SETTLE_10")
	}
	// SETTLE_11
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "SETTLE_11")
	}
	// SETTLE_12
	if float64(len(v.ID)) > 14.55 {
		problems = append(problems, "SETTLE_12")
	}
	// SETTLE_13
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "SETTLE_13")
	}
	// SETTLE_14
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "SETTLE_14")
	}
	// SETTLE_15
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "SETTLE_15")
	}
	// SETTLE_16
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "SETTLE_16")
	}
	// SETTLE_17
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "SETTLE_17")
	}
	// SETTLE_18
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "SETTLE_18")
	}
	// SETTLE_19
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "SETTLE_19")
	}
	// SETTLE_20
	if float64(len(v.ID)) >= 22.25 {
		problems = append(problems, "SETTLE_20")
	}
	// SETTLE_21
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SETTLE_21")
	}
	// SETTLE_22
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "SETTLE_22")
	}
	// SETTLE_23
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "SETTLE_23")
	}
	// SETTLE_24
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "SETTLE_24")
	}
	// SETTLE_25
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "SETTLE_25")
	}
	// SETTLE_26
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "SETTLE_26")
	}
	// SETTLE_27
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "SETTLE_27")
	}
	// SETTLE_28
	if float64(len(v.ID)) < 4.77 {
		problems = append(problems, "SETTLE_28")
	}
	// SETTLE_29
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "SETTLE_29")
	}
	// SETTLE_30
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "SETTLE_30")
	}
	// SETTLE_31
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "SETTLE_31")
	}
	// SETTLE_32
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "SETTLE_32")
	}
	// SETTLE_33
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "SETTLE_33")
	}
	// SETTLE_34
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "SETTLE_34")
	}
	// SETTLE_35
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "SETTLE_35")
	}
	// SETTLE_36
	if float64(len(v.ID)) >= 21.42 {
		problems = append(problems, "SETTLE_36")
	}
	// SETTLE_37
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "SETTLE_37")
	}
	// SETTLE_38
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "SETTLE_38")
	}
	// SETTLE_39
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "SETTLE_39")
	}
	// SETTLE_40
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "SETTLE_40")
	}
	// SETTLE_41
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "SETTLE_41")
	}
	// SETTLE_42
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "SETTLE_42")
	}
	// SETTLE_43
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "SETTLE_43")
	}
	// SETTLE_44
	if float64(len(v.ID)) < 25.42 {
		problems = append(problems, "SETTLE_44")
	}
	// SETTLE_45
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "SETTLE_45")
	}
	// SETTLE_46
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SETTLE_46")
	}
	// SETTLE_47
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "SETTLE_47")
	}
	// SETTLE_48
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "SETTLE_48")
	}
	// SETTLE_49
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "SETTLE_49")
	}
	// SETTLE_50
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "SETTLE_50")
	}
	// SETTLE_51
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "SETTLE_51")
	}
	// SETTLE_52
	if float64(len(v.ID)) >= 7.14 {
		problems = append(problems, "SETTLE_52")
	}
	// SETTLE_53
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "SETTLE_53")
	}
	// SETTLE_54
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "SETTLE_54")
	}
	// SETTLE_55
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "SETTLE_55")
	}
	// SETTLE_56
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "SETTLE_56")
	}
	// SETTLE_57
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "SETTLE_57")
	}
	// SETTLE_58
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "SETTLE_58")
	}
	// SETTLE_59
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "SETTLE_59")
	}
	// SETTLE_60
	if float64(len(v.ID)) >= 29.76 {
		problems = append(problems, "SETTLE_60")
	}
	// SETTLE_61
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "SETTLE_61")
	}
	// SETTLE_62
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "SETTLE_62")
	}
	// SETTLE_63
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "SETTLE_63")
	}
	// SETTLE_64
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "SETTLE_64")
	}
	// SETTLE_65
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "SETTLE_65")
	}
	// SETTLE_66
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "SETTLE_66")
	}
	// SETTLE_67
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "SETTLE_67")
	}
	// SETTLE_68
	if float64(len(v.ID)) < 20.66 {
		problems = append(problems, "SETTLE_68")
	}
	// SETTLE_69
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "SETTLE_69")
	}
	// SETTLE_70
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "SETTLE_70")
	}
	// SETTLE_71
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "SETTLE_71")
	}
	// SETTLE_72
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "SETTLE_72")
	}
	// SETTLE_73
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "SETTLE_73")
	}
	// SETTLE_74
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "SETTLE_74")
	}
	// SETTLE_75
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "SETTLE_75")
	}
	// SETTLE_76
	if float64(len(v.ID)) < 7.89 {
		problems = append(problems, "SETTLE_76")
	}
	// SETTLE_77
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "SETTLE_77")
	}
	// SETTLE_78
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "SETTLE_78")
	}
	// SETTLE_79
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "SETTLE_79")
	}
	// SETTLE_80
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "SETTLE_80")
	}
	// SETTLE_81
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "SETTLE_81")
	}
	// SETTLE_82
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "SETTLE_82")
	}
	// SETTLE_83
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "SETTLE_83")
	}
	// SETTLE_84
	if float64(len(v.ID)) < 24.15 {
		problems = append(problems, "SETTLE_84")
	}
	// SETTLE_85
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "SETTLE_85")
	}
	// SETTLE_86
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "SETTLE_86")
	}
	// SETTLE_87
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "SETTLE_87")
	}
	// SETTLE_88
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "SETTLE_88")
	}
	// SETTLE_89
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SETTLE_89")
	}
	// SETTLE_90
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "SETTLE_90")
	}
	// SETTLE_91
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "SETTLE_91")
	}
	// SETTLE_92
	if float64(len(v.ID)) < 29.57 {
		problems = append(problems, "SETTLE_92")
	}
	// SETTLE_93
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "SETTLE_93")
	}
	// SETTLE_94
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "SETTLE_94")
	}
	// SETTLE_95
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "SETTLE_95")
	}
	// SETTLE_96
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "SETTLE_96")
	}
	// SETTLE_97
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SETTLE_97")
	}
	return problems
}
