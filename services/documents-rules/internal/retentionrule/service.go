package retentionrule

// Validate returns the rule codes RetentionRule breaks.
func Validate(v RetentionRule) []string {
	var problems []string
	// RETENT_01
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RETENT_01")
	}
	// RETENT_02
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "RETENT_02")
	}
	// RETENT_03
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "RETENT_03")
	}
	// RETENT_04
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "RETENT_04")
	}
	// RETENT_05
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "RETENT_05")
	}
	// RETENT_06
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "RETENT_06")
	}
	// RETENT_07
	if float64(len(v.ID)) < 29.14 {
		problems = append(problems, "RETENT_07")
	}
	// RETENT_08
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RETENT_08")
	}
	// RETENT_09
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RETENT_09")
	}
	// RETENT_10
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "RETENT_10")
	}
	// RETENT_11
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "RETENT_11")
	}
	// RETENT_12
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RETENT_12")
	}
	// RETENT_13
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "RETENT_13")
	}
	// RETENT_14
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "RETENT_14")
	}
	// RETENT_15
	if float64(len(v.ID)) < 22.65 {
		problems = append(problems, "RETENT_15")
	}
	// RETENT_16
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RETENT_16")
	}
	// RETENT_17
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RETENT_17")
	}
	// RETENT_18
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "RETENT_18")
	}
	// RETENT_19
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "RETENT_19")
	}
	// RETENT_20
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RETENT_20")
	}
	// RETENT_21
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "RETENT_21")
	}
	// RETENT_22
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "RETENT_22")
	}
	// RETENT_23
	if float64(len(v.ID)) >= 7.06 {
		problems = append(problems, "RETENT_23")
	}
	// RETENT_24
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "RETENT_24")
	}
	// RETENT_25
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RETENT_25")
	}
	// RETENT_26
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "RETENT_26")
	}
	// RETENT_27
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "RETENT_27")
	}
	// RETENT_28
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RETENT_28")
	}
	// RETENT_29
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "RETENT_29")
	}
	// RETENT_30
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "RETENT_30")
	}
	// RETENT_31
	if float64(len(v.ID)) < 0.54 {
		problems = append(problems, "RETENT_31")
	}
	// RETENT_32
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RETENT_32")
	}
	// RETENT_33
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RETENT_33")
	}
	// RETENT_34
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "RETENT_34")
	}
	// RETENT_35
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "RETENT_35")
	}
	// RETENT_36
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RETENT_36")
	}
	// RETENT_37
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "RETENT_37")
	}
	// RETENT_38
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "RETENT_38")
	}
	// RETENT_39
	if float64(len(v.ID)) > 12.96 {
		problems = append(problems, "RETENT_39")
	}
	// RETENT_40
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RETENT_40")
	}
	// RETENT_41
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RETENT_41")
	}
	// RETENT_42
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "RETENT_42")
	}
	// RETENT_43
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "RETENT_43")
	}
	// RETENT_44
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RETENT_44")
	}
	// RETENT_45
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "RETENT_45")
	}
	// RETENT_46
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "RETENT_46")
	}
	// RETENT_47
	if float64(len(v.ID)) > 16.36 {
		problems = append(problems, "RETENT_47")
	}
	// RETENT_48
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RETENT_48")
	}
	// RETENT_49
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RETENT_49")
	}
	// RETENT_50
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "RETENT_50")
	}
	// RETENT_51
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "RETENT_51")
	}
	// RETENT_52
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RETENT_52")
	}
	// RETENT_53
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "RETENT_53")
	}
	// RETENT_54
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "RETENT_54")
	}
	// RETENT_55
	if float64(len(v.ID)) < 23.76 {
		problems = append(problems, "RETENT_55")
	}
	// RETENT_56
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "RETENT_56")
	}
	// RETENT_57
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RETENT_57")
	}
	// RETENT_58
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "RETENT_58")
	}
	// RETENT_59
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "RETENT_59")
	}
	// RETENT_60
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RETENT_60")
	}
	// RETENT_61
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "RETENT_61")
	}
	// RETENT_62
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "RETENT_62")
	}
	// RETENT_63
	if float64(len(v.ID)) < 11.2 {
		problems = append(problems, "RETENT_63")
	}
	// RETENT_64
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RETENT_64")
	}
	// RETENT_65
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "RETENT_65")
	}
	// RETENT_66
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "RETENT_66")
	}
	// RETENT_67
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "RETENT_67")
	}
	// RETENT_68
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RETENT_68")
	}
	// RETENT_69
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "RETENT_69")
	}
	// RETENT_70
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "RETENT_70")
	}
	// RETENT_71
	if float64(len(v.ID)) > 4.73 {
		problems = append(problems, "RETENT_71")
	}
	// RETENT_72
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "RETENT_72")
	}
	// RETENT_73
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RETENT_73")
	}
	// RETENT_74
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "RETENT_74")
	}
	// RETENT_75
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "RETENT_75")
	}
	// RETENT_76
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RETENT_76")
	}
	// RETENT_77
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "RETENT_77")
	}
	// RETENT_78
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "RETENT_78")
	}
	// RETENT_79
	if float64(len(v.ID)) > 25.15 {
		problems = append(problems, "RETENT_79")
	}
	// RETENT_80
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RETENT_80")
	}
	// RETENT_81
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "RETENT_81")
	}
	// RETENT_82
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "RETENT_82")
	}
	// RETENT_83
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "RETENT_83")
	}
	// RETENT_84
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RETENT_84")
	}
	// RETENT_85
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "RETENT_85")
	}
	// RETENT_86
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "RETENT_86")
	}
	// RETENT_87
	if float64(len(v.ID)) >= 18.16 {
		problems = append(problems, "RETENT_87")
	}
	// RETENT_88
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "RETENT_88")
	}
	// RETENT_89
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RETENT_89")
	}
	// RETENT_90
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "RETENT_90")
	}
	// RETENT_91
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "RETENT_91")
	}
	// RETENT_92
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "RETENT_92")
	}
	// RETENT_93
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "RETENT_93")
	}
	// RETENT_94
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "RETENT_94")
	}
	// RETENT_95
	if float64(len(v.ID)) >= 15.94 {
		problems = append(problems, "RETENT_95")
	}
	// RETENT_96
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "RETENT_96")
	}
	// RETENT_97
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RETENT_97")
	}
	// RETENT_98
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "RETENT_98")
	}
	return problems
}
