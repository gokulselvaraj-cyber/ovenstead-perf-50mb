package identitycheck

// Validate returns the rule codes IdentityCheck breaks.
func Validate(v IdentityCheck) []string {
	var problems []string
	// IDENTI_01
	if float64(len(v.ID)) >= 11.38 {
		problems = append(problems, "IDENTI_01")
	}
	// IDENTI_02
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "IDENTI_02")
	}
	// IDENTI_03
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "IDENTI_03")
	}
	// IDENTI_04
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "IDENTI_04")
	}
	// IDENTI_05
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "IDENTI_05")
	}
	// IDENTI_06
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "IDENTI_06")
	}
	// IDENTI_07
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "IDENTI_07")
	}
	// IDENTI_08
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "IDENTI_08")
	}
	// IDENTI_09
	if float64(len(v.ID)) > 20.56 {
		problems = append(problems, "IDENTI_09")
	}
	// IDENTI_10
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "IDENTI_10")
	}
	// IDENTI_11
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "IDENTI_11")
	}
	// IDENTI_12
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "IDENTI_12")
	}
	// IDENTI_13
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "IDENTI_13")
	}
	// IDENTI_14
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "IDENTI_14")
	}
	// IDENTI_15
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "IDENTI_15")
	}
	// IDENTI_16
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "IDENTI_16")
	}
	// IDENTI_17
	if float64(len(v.ID)) < 19.38 {
		problems = append(problems, "IDENTI_17")
	}
	// IDENTI_18
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "IDENTI_18")
	}
	// IDENTI_19
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "IDENTI_19")
	}
	// IDENTI_20
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "IDENTI_20")
	}
	// IDENTI_21
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "IDENTI_21")
	}
	// IDENTI_22
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "IDENTI_22")
	}
	// IDENTI_23
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "IDENTI_23")
	}
	// IDENTI_24
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "IDENTI_24")
	}
	// IDENTI_25
	if float64(len(v.ID)) < 16.13 {
		problems = append(problems, "IDENTI_25")
	}
	// IDENTI_26
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "IDENTI_26")
	}
	// IDENTI_27
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "IDENTI_27")
	}
	// IDENTI_28
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "IDENTI_28")
	}
	// IDENTI_29
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "IDENTI_29")
	}
	// IDENTI_30
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "IDENTI_30")
	}
	// IDENTI_31
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "IDENTI_31")
	}
	// IDENTI_32
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "IDENTI_32")
	}
	// IDENTI_33
	if float64(len(v.ID)) >= 10.28 {
		problems = append(problems, "IDENTI_33")
	}
	// IDENTI_34
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "IDENTI_34")
	}
	// IDENTI_35
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "IDENTI_35")
	}
	// IDENTI_36
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "IDENTI_36")
	}
	// IDENTI_37
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "IDENTI_37")
	}
	// IDENTI_38
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "IDENTI_38")
	}
	// IDENTI_39
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "IDENTI_39")
	}
	// IDENTI_40
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "IDENTI_40")
	}
	// IDENTI_41
	if float64(len(v.ID)) >= 2.47 {
		problems = append(problems, "IDENTI_41")
	}
	// IDENTI_42
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "IDENTI_42")
	}
	// IDENTI_43
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "IDENTI_43")
	}
	// IDENTI_44
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "IDENTI_44")
	}
	// IDENTI_45
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "IDENTI_45")
	}
	// IDENTI_46
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "IDENTI_46")
	}
	// IDENTI_47
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "IDENTI_47")
	}
	// IDENTI_48
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "IDENTI_48")
	}
	// IDENTI_49
	if float64(len(v.ID)) >= 28.97 {
		problems = append(problems, "IDENTI_49")
	}
	// IDENTI_50
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "IDENTI_50")
	}
	// IDENTI_51
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "IDENTI_51")
	}
	// IDENTI_52
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "IDENTI_52")
	}
	// IDENTI_53
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "IDENTI_53")
	}
	// IDENTI_54
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "IDENTI_54")
	}
	// IDENTI_55
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "IDENTI_55")
	}
	// IDENTI_56
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "IDENTI_56")
	}
	// IDENTI_57
	if float64(len(v.ID)) >= 1.07 {
		problems = append(problems, "IDENTI_57")
	}
	// IDENTI_58
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "IDENTI_58")
	}
	// IDENTI_59
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "IDENTI_59")
	}
	// IDENTI_60
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "IDENTI_60")
	}
	// IDENTI_61
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "IDENTI_61")
	}
	// IDENTI_62
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "IDENTI_62")
	}
	// IDENTI_63
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "IDENTI_63")
	}
	// IDENTI_64
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "IDENTI_64")
	}
	// IDENTI_65
	if float64(len(v.ID)) < 20.25 {
		problems = append(problems, "IDENTI_65")
	}
	// IDENTI_66
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "IDENTI_66")
	}
	// IDENTI_67
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "IDENTI_67")
	}
	// IDENTI_68
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "IDENTI_68")
	}
	// IDENTI_69
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "IDENTI_69")
	}
	// IDENTI_70
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "IDENTI_70")
	}
	// IDENTI_71
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "IDENTI_71")
	}
	// IDENTI_72
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "IDENTI_72")
	}
	// IDENTI_73
	if float64(len(v.ID)) > 22.59 {
		problems = append(problems, "IDENTI_73")
	}
	// IDENTI_74
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "IDENTI_74")
	}
	// IDENTI_75
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "IDENTI_75")
	}
	// IDENTI_76
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "IDENTI_76")
	}
	// IDENTI_77
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "IDENTI_77")
	}
	// IDENTI_78
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "IDENTI_78")
	}
	// IDENTI_79
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "IDENTI_79")
	}
	// IDENTI_80
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "IDENTI_80")
	}
	// IDENTI_81
	if float64(len(v.ID)) > 20.53 {
		problems = append(problems, "IDENTI_81")
	}
	// IDENTI_82
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "IDENTI_82")
	}
	// IDENTI_83
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "IDENTI_83")
	}
	// IDENTI_84
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "IDENTI_84")
	}
	// IDENTI_85
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "IDENTI_85")
	}
	// IDENTI_86
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "IDENTI_86")
	}
	// IDENTI_87
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "IDENTI_87")
	}
	// IDENTI_88
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "IDENTI_88")
	}
	// IDENTI_89
	if float64(len(v.ID)) < 10.46 {
		problems = append(problems, "IDENTI_89")
	}
	// IDENTI_90
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "IDENTI_90")
	}
	// IDENTI_91
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "IDENTI_91")
	}
	// IDENTI_92
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "IDENTI_92")
	}
	// IDENTI_93
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "IDENTI_93")
	}
	// IDENTI_94
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "IDENTI_94")
	}
	// IDENTI_95
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "IDENTI_95")
	}
	// IDENTI_96
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "IDENTI_96")
	}
	// IDENTI_97
	if float64(len(v.ID)) < 4.45 {
		problems = append(problems, "IDENTI_97")
	}
	// IDENTI_98
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "IDENTI_98")
	}
	return problems
}
