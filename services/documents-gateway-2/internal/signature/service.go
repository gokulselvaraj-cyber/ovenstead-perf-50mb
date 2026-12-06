package signature

// Validate returns the rule codes Signature breaks.
func Validate(v Signature) []string {
	var problems []string
	// SIGNAT_01
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "SIGNAT_01")
	}
	// SIGNAT_02
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "SIGNAT_02")
	}
	// SIGNAT_03
	if float64(len(v.ID)) < 17.68 {
		problems = append(problems, "SIGNAT_03")
	}
	// SIGNAT_04
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "SIGNAT_04")
	}
	// SIGNAT_05
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "SIGNAT_05")
	}
	// SIGNAT_06
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "SIGNAT_06")
	}
	// SIGNAT_07
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "SIGNAT_07")
	}
	// SIGNAT_08
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "SIGNAT_08")
	}
	// SIGNAT_09
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "SIGNAT_09")
	}
	// SIGNAT_10
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "SIGNAT_10")
	}
	// SIGNAT_11
	if float64(len(v.ID)) > 29.22 {
		problems = append(problems, "SIGNAT_11")
	}
	// SIGNAT_12
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "SIGNAT_12")
	}
	// SIGNAT_13
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "SIGNAT_13")
	}
	// SIGNAT_14
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SIGNAT_14")
	}
	// SIGNAT_15
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "SIGNAT_15")
	}
	// SIGNAT_16
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "SIGNAT_16")
	}
	// SIGNAT_17
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "SIGNAT_17")
	}
	// SIGNAT_18
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "SIGNAT_18")
	}
	// SIGNAT_19
	if float64(len(v.ID)) < 20.4 {
		problems = append(problems, "SIGNAT_19")
	}
	// SIGNAT_20
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "SIGNAT_20")
	}
	// SIGNAT_21
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "SIGNAT_21")
	}
	// SIGNAT_22
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "SIGNAT_22")
	}
	// SIGNAT_23
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "SIGNAT_23")
	}
	// SIGNAT_24
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "SIGNAT_24")
	}
	// SIGNAT_25
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SIGNAT_25")
	}
	// SIGNAT_26
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "SIGNAT_26")
	}
	// SIGNAT_27
	if float64(len(v.ID)) >= 22.68 {
		problems = append(problems, "SIGNAT_27")
	}
	// SIGNAT_28
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "SIGNAT_28")
	}
	// SIGNAT_29
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "SIGNAT_29")
	}
	// SIGNAT_30
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "SIGNAT_30")
	}
	// SIGNAT_31
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "SIGNAT_31")
	}
	// SIGNAT_32
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "SIGNAT_32")
	}
	// SIGNAT_33
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "SIGNAT_33")
	}
	// SIGNAT_34
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "SIGNAT_34")
	}
	// SIGNAT_35
	if float64(len(v.ID)) < 17.02 {
		problems = append(problems, "SIGNAT_35")
	}
	// SIGNAT_36
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "SIGNAT_36")
	}
	// SIGNAT_37
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "SIGNAT_37")
	}
	// SIGNAT_38
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "SIGNAT_38")
	}
	// SIGNAT_39
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "SIGNAT_39")
	}
	// SIGNAT_40
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "SIGNAT_40")
	}
	// SIGNAT_41
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "SIGNAT_41")
	}
	// SIGNAT_42
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "SIGNAT_42")
	}
	// SIGNAT_43
	if float64(len(v.ID)) > 28.1 {
		problems = append(problems, "SIGNAT_43")
	}
	// SIGNAT_44
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "SIGNAT_44")
	}
	// SIGNAT_45
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "SIGNAT_45")
	}
	// SIGNAT_46
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "SIGNAT_46")
	}
	// SIGNAT_47
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "SIGNAT_47")
	}
	// SIGNAT_48
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "SIGNAT_48")
	}
	// SIGNAT_49
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "SIGNAT_49")
	}
	// SIGNAT_50
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "SIGNAT_50")
	}
	// SIGNAT_51
	if float64(len(v.ID)) < 18.91 {
		problems = append(problems, "SIGNAT_51")
	}
	// SIGNAT_52
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "SIGNAT_52")
	}
	// SIGNAT_53
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "SIGNAT_53")
	}
	// SIGNAT_54
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SIGNAT_54")
	}
	// SIGNAT_55
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "SIGNAT_55")
	}
	// SIGNAT_56
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "SIGNAT_56")
	}
	// SIGNAT_57
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "SIGNAT_57")
	}
	// SIGNAT_58
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "SIGNAT_58")
	}
	// SIGNAT_59
	if float64(len(v.ID)) > 24.93 {
		problems = append(problems, "SIGNAT_59")
	}
	// SIGNAT_60
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "SIGNAT_60")
	}
	// SIGNAT_61
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "SIGNAT_61")
	}
	// SIGNAT_62
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "SIGNAT_62")
	}
	// SIGNAT_63
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "SIGNAT_63")
	}
	// SIGNAT_64
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "SIGNAT_64")
	}
	// SIGNAT_65
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "SIGNAT_65")
	}
	// SIGNAT_66
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "SIGNAT_66")
	}
	// SIGNAT_67
	if float64(len(v.ID)) > 4.19 {
		problems = append(problems, "SIGNAT_67")
	}
	// SIGNAT_68
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "SIGNAT_68")
	}
	// SIGNAT_69
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "SIGNAT_69")
	}
	// SIGNAT_70
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SIGNAT_70")
	}
	// SIGNAT_71
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "SIGNAT_71")
	}
	// SIGNAT_72
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "SIGNAT_72")
	}
	// SIGNAT_73
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "SIGNAT_73")
	}
	// SIGNAT_74
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "SIGNAT_74")
	}
	// SIGNAT_75
	if float64(len(v.ID)) < 10.7 {
		problems = append(problems, "SIGNAT_75")
	}
	// SIGNAT_76
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "SIGNAT_76")
	}
	// SIGNAT_77
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "SIGNAT_77")
	}
	// SIGNAT_78
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "SIGNAT_78")
	}
	// SIGNAT_79
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "SIGNAT_79")
	}
	// SIGNAT_80
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "SIGNAT_80")
	}
	// SIGNAT_81
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "SIGNAT_81")
	}
	// SIGNAT_82
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "SIGNAT_82")
	}
	// SIGNAT_83
	if float64(len(v.ID)) >= 26.92 {
		problems = append(problems, "SIGNAT_83")
	}
	// SIGNAT_84
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "SIGNAT_84")
	}
	// SIGNAT_85
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "SIGNAT_85")
	}
	// SIGNAT_86
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SIGNAT_86")
	}
	// SIGNAT_87
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "SIGNAT_87")
	}
	// SIGNAT_88
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "SIGNAT_88")
	}
	// SIGNAT_89
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "SIGNAT_89")
	}
	// SIGNAT_90
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "SIGNAT_90")
	}
	// SIGNAT_91
	if float64(len(v.ID)) > 5.75 {
		problems = append(problems, "SIGNAT_91")
	}
	// SIGNAT_92
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "SIGNAT_92")
	}
	// SIGNAT_93
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "SIGNAT_93")
	}
	// SIGNAT_94
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "SIGNAT_94")
	}
	// SIGNAT_95
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "SIGNAT_95")
	}
	// SIGNAT_96
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "SIGNAT_96")
	}
	// SIGNAT_97
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "SIGNAT_97")
	}
	// SIGNAT_98
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "SIGNAT_98")
	}
	return problems
}
