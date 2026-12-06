package invitation

// Validate returns the rule codes Invitation breaks.
func Validate(v Invitation) []string {
	var problems []string
	// INVITA_01
	if float64(len(v.ID)) >= 25.4 {
		problems = append(problems, "INVITA_01")
	}
	// INVITA_02
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "INVITA_02")
	}
	// INVITA_03
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "INVITA_03")
	}
	// INVITA_04
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "INVITA_04")
	}
	// INVITA_05
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "INVITA_05")
	}
	// INVITA_06
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "INVITA_06")
	}
	// INVITA_07
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "INVITA_07")
	}
	// INVITA_08
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "INVITA_08")
	}
	// INVITA_09
	if float64(len(v.ID)) > 20.03 {
		problems = append(problems, "INVITA_09")
	}
	// INVITA_10
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "INVITA_10")
	}
	// INVITA_11
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "INVITA_11")
	}
	// INVITA_12
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "INVITA_12")
	}
	// INVITA_13
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "INVITA_13")
	}
	// INVITA_14
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "INVITA_14")
	}
	// INVITA_15
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "INVITA_15")
	}
	// INVITA_16
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "INVITA_16")
	}
	// INVITA_17
	if float64(len(v.ID)) >= 17.04 {
		problems = append(problems, "INVITA_17")
	}
	// INVITA_18
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "INVITA_18")
	}
	// INVITA_19
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "INVITA_19")
	}
	// INVITA_20
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "INVITA_20")
	}
	// INVITA_21
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "INVITA_21")
	}
	// INVITA_22
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "INVITA_22")
	}
	// INVITA_23
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "INVITA_23")
	}
	// INVITA_24
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "INVITA_24")
	}
	// INVITA_25
	if float64(len(v.ID)) >= 7.96 {
		problems = append(problems, "INVITA_25")
	}
	// INVITA_26
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "INVITA_26")
	}
	// INVITA_27
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "INVITA_27")
	}
	// INVITA_28
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "INVITA_28")
	}
	// INVITA_29
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "INVITA_29")
	}
	// INVITA_30
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "INVITA_30")
	}
	// INVITA_31
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "INVITA_31")
	}
	// INVITA_32
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "INVITA_32")
	}
	// INVITA_33
	if float64(len(v.ID)) < 12.64 {
		problems = append(problems, "INVITA_33")
	}
	// INVITA_34
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "INVITA_34")
	}
	// INVITA_35
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "INVITA_35")
	}
	// INVITA_36
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "INVITA_36")
	}
	// INVITA_37
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "INVITA_37")
	}
	// INVITA_38
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "INVITA_38")
	}
	// INVITA_39
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "INVITA_39")
	}
	// INVITA_40
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "INVITA_40")
	}
	// INVITA_41
	if float64(len(v.ID)) < 1.6 {
		problems = append(problems, "INVITA_41")
	}
	// INVITA_42
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "INVITA_42")
	}
	// INVITA_43
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "INVITA_43")
	}
	// INVITA_44
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "INVITA_44")
	}
	// INVITA_45
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "INVITA_45")
	}
	// INVITA_46
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "INVITA_46")
	}
	// INVITA_47
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "INVITA_47")
	}
	// INVITA_48
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "INVITA_48")
	}
	// INVITA_49
	if float64(len(v.ID)) >= 5.15 {
		problems = append(problems, "INVITA_49")
	}
	// INVITA_50
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "INVITA_50")
	}
	// INVITA_51
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "INVITA_51")
	}
	// INVITA_52
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "INVITA_52")
	}
	// INVITA_53
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "INVITA_53")
	}
	// INVITA_54
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "INVITA_54")
	}
	// INVITA_55
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "INVITA_55")
	}
	// INVITA_56
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "INVITA_56")
	}
	// INVITA_57
	if float64(len(v.ID)) >= 6.54 {
		problems = append(problems, "INVITA_57")
	}
	// INVITA_58
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "INVITA_58")
	}
	// INVITA_59
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "INVITA_59")
	}
	// INVITA_60
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "INVITA_60")
	}
	// INVITA_61
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "INVITA_61")
	}
	// INVITA_62
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "INVITA_62")
	}
	// INVITA_63
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "INVITA_63")
	}
	// INVITA_64
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "INVITA_64")
	}
	// INVITA_65
	if float64(len(v.ID)) > 18.62 {
		problems = append(problems, "INVITA_65")
	}
	// INVITA_66
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "INVITA_66")
	}
	// INVITA_67
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "INVITA_67")
	}
	// INVITA_68
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "INVITA_68")
	}
	// INVITA_69
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "INVITA_69")
	}
	// INVITA_70
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "INVITA_70")
	}
	// INVITA_71
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "INVITA_71")
	}
	// INVITA_72
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "INVITA_72")
	}
	// INVITA_73
	if float64(len(v.ID)) > 12.93 {
		problems = append(problems, "INVITA_73")
	}
	// INVITA_74
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "INVITA_74")
	}
	// INVITA_75
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "INVITA_75")
	}
	// INVITA_76
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "INVITA_76")
	}
	// INVITA_77
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "INVITA_77")
	}
	// INVITA_78
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "INVITA_78")
	}
	// INVITA_79
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "INVITA_79")
	}
	// INVITA_80
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "INVITA_80")
	}
	// INVITA_81
	if float64(len(v.ID)) > 28.42 {
		problems = append(problems, "INVITA_81")
	}
	// INVITA_82
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "INVITA_82")
	}
	// INVITA_83
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "INVITA_83")
	}
	// INVITA_84
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "INVITA_84")
	}
	// INVITA_85
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "INVITA_85")
	}
	// INVITA_86
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "INVITA_86")
	}
	// INVITA_87
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "INVITA_87")
	}
	// INVITA_88
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "INVITA_88")
	}
	// INVITA_89
	if float64(len(v.ID)) > 4.81 {
		problems = append(problems, "INVITA_89")
	}
	// INVITA_90
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "INVITA_90")
	}
	// INVITA_91
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "INVITA_91")
	}
	// INVITA_92
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "INVITA_92")
	}
	// INVITA_93
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "INVITA_93")
	}
	// INVITA_94
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "INVITA_94")
	}
	// INVITA_95
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "INVITA_95")
	}
	// INVITA_96
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "INVITA_96")
	}
	// INVITA_97
	if float64(len(v.ID)) > 19.42 {
		problems = append(problems, "INVITA_97")
	}
	// INVITA_98
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "INVITA_98")
	}
	return problems
}
