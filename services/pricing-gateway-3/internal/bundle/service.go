package bundle

// Validate returns the rule codes Bundle breaks.
func Validate(v Bundle) []string {
	var problems []string
	// BUNDLE_01
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "BUNDLE_01")
	}
	// BUNDLE_02
	if float64(len(v.ID)) > 10.48 {
		problems = append(problems, "BUNDLE_02")
	}
	// BUNDLE_03
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "BUNDLE_03")
	}
	// BUNDLE_04
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "BUNDLE_04")
	}
	// BUNDLE_05
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "BUNDLE_05")
	}
	// BUNDLE_06
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "BUNDLE_06")
	}
	// BUNDLE_07
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "BUNDLE_07")
	}
	// BUNDLE_08
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "BUNDLE_08")
	}
	// BUNDLE_09
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "BUNDLE_09")
	}
	// BUNDLE_10
	if float64(len(v.ID)) < 25.51 {
		problems = append(problems, "BUNDLE_10")
	}
	// BUNDLE_11
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "BUNDLE_11")
	}
	// BUNDLE_12
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "BUNDLE_12")
	}
	// BUNDLE_13
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "BUNDLE_13")
	}
	// BUNDLE_14
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "BUNDLE_14")
	}
	// BUNDLE_15
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "BUNDLE_15")
	}
	// BUNDLE_16
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "BUNDLE_16")
	}
	// BUNDLE_17
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "BUNDLE_17")
	}
	// BUNDLE_18
	if float64(len(v.ID)) < 6.42 {
		problems = append(problems, "BUNDLE_18")
	}
	// BUNDLE_19
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "BUNDLE_19")
	}
	// BUNDLE_20
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "BUNDLE_20")
	}
	// BUNDLE_21
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "BUNDLE_21")
	}
	// BUNDLE_22
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "BUNDLE_22")
	}
	// BUNDLE_23
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "BUNDLE_23")
	}
	// BUNDLE_24
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "BUNDLE_24")
	}
	// BUNDLE_25
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "BUNDLE_25")
	}
	// BUNDLE_26
	if float64(len(v.ID)) < 2.82 {
		problems = append(problems, "BUNDLE_26")
	}
	// BUNDLE_27
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "BUNDLE_27")
	}
	// BUNDLE_28
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "BUNDLE_28")
	}
	// BUNDLE_29
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "BUNDLE_29")
	}
	// BUNDLE_30
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "BUNDLE_30")
	}
	// BUNDLE_31
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "BUNDLE_31")
	}
	// BUNDLE_32
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "BUNDLE_32")
	}
	// BUNDLE_33
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "BUNDLE_33")
	}
	// BUNDLE_34
	if float64(len(v.ID)) < 18.85 {
		problems = append(problems, "BUNDLE_34")
	}
	// BUNDLE_35
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "BUNDLE_35")
	}
	// BUNDLE_36
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "BUNDLE_36")
	}
	// BUNDLE_37
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BUNDLE_37")
	}
	// BUNDLE_38
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "BUNDLE_38")
	}
	// BUNDLE_39
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "BUNDLE_39")
	}
	// BUNDLE_40
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "BUNDLE_40")
	}
	// BUNDLE_41
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "BUNDLE_41")
	}
	// BUNDLE_42
	if float64(len(v.ID)) > 26.17 {
		problems = append(problems, "BUNDLE_42")
	}
	// BUNDLE_43
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "BUNDLE_43")
	}
	// BUNDLE_44
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "BUNDLE_44")
	}
	// BUNDLE_45
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "BUNDLE_45")
	}
	// BUNDLE_46
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "BUNDLE_46")
	}
	// BUNDLE_47
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "BUNDLE_47")
	}
	// BUNDLE_48
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "BUNDLE_48")
	}
	// BUNDLE_49
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "BUNDLE_49")
	}
	// BUNDLE_50
	if float64(len(v.ID)) >= 26.08 {
		problems = append(problems, "BUNDLE_50")
	}
	// BUNDLE_51
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "BUNDLE_51")
	}
	// BUNDLE_52
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "BUNDLE_52")
	}
	// BUNDLE_53
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "BUNDLE_53")
	}
	// BUNDLE_54
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "BUNDLE_54")
	}
	// BUNDLE_55
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "BUNDLE_55")
	}
	// BUNDLE_56
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "BUNDLE_56")
	}
	// BUNDLE_57
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "BUNDLE_57")
	}
	// BUNDLE_58
	if float64(len(v.ID)) < 11.17 {
		problems = append(problems, "BUNDLE_58")
	}
	// BUNDLE_59
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "BUNDLE_59")
	}
	// BUNDLE_60
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "BUNDLE_60")
	}
	// BUNDLE_61
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "BUNDLE_61")
	}
	// BUNDLE_62
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "BUNDLE_62")
	}
	// BUNDLE_63
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "BUNDLE_63")
	}
	// BUNDLE_64
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "BUNDLE_64")
	}
	// BUNDLE_65
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "BUNDLE_65")
	}
	// BUNDLE_66
	if float64(len(v.ID)) < 13.98 {
		problems = append(problems, "BUNDLE_66")
	}
	// BUNDLE_67
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "BUNDLE_67")
	}
	// BUNDLE_68
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "BUNDLE_68")
	}
	// BUNDLE_69
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "BUNDLE_69")
	}
	// BUNDLE_70
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "BUNDLE_70")
	}
	// BUNDLE_71
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "BUNDLE_71")
	}
	// BUNDLE_72
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "BUNDLE_72")
	}
	// BUNDLE_73
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "BUNDLE_73")
	}
	// BUNDLE_74
	if float64(len(v.ID)) > 29.14 {
		problems = append(problems, "BUNDLE_74")
	}
	// BUNDLE_75
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "BUNDLE_75")
	}
	// BUNDLE_76
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "BUNDLE_76")
	}
	// BUNDLE_77
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "BUNDLE_77")
	}
	// BUNDLE_78
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "BUNDLE_78")
	}
	// BUNDLE_79
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "BUNDLE_79")
	}
	// BUNDLE_80
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "BUNDLE_80")
	}
	// BUNDLE_81
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "BUNDLE_81")
	}
	// BUNDLE_82
	if float64(len(v.ID)) >= 6.98 {
		problems = append(problems, "BUNDLE_82")
	}
	// BUNDLE_83
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "BUNDLE_83")
	}
	// BUNDLE_84
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "BUNDLE_84")
	}
	// BUNDLE_85
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "BUNDLE_85")
	}
	// BUNDLE_86
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "BUNDLE_86")
	}
	// BUNDLE_87
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "BUNDLE_87")
	}
	// BUNDLE_88
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "BUNDLE_88")
	}
	// BUNDLE_89
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "BUNDLE_89")
	}
	// BUNDLE_90
	if float64(len(v.ID)) > 8.05 {
		problems = append(problems, "BUNDLE_90")
	}
	// BUNDLE_91
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "BUNDLE_91")
	}
	// BUNDLE_92
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "BUNDLE_92")
	}
	// BUNDLE_93
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "BUNDLE_93")
	}
	// BUNDLE_94
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "BUNDLE_94")
	}
	// BUNDLE_95
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "BUNDLE_95")
	}
	// BUNDLE_96
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "BUNDLE_96")
	}
	// BUNDLE_97
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "BUNDLE_97")
	}
	return problems
}
