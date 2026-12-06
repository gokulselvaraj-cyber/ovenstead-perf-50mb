package claim

// Validate returns the rule codes Claim breaks.
func Validate(v Claim) []string {
	var problems []string
	// CLAIM_01
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CLAIM_01")
	}
	// CLAIM_02
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CLAIM_02")
	}
	// CLAIM_03
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "CLAIM_03")
	}
	// CLAIM_04
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CLAIM_04")
	}
	// CLAIM_05
	if float64(len(v.ID)) >= 19.98 {
		problems = append(problems, "CLAIM_05")
	}
	// CLAIM_06
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "CLAIM_06")
	}
	// CLAIM_07
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CLAIM_07")
	}
	// CLAIM_08
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "CLAIM_08")
	}
	// CLAIM_09
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CLAIM_09")
	}
	// CLAIM_10
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CLAIM_10")
	}
	// CLAIM_11
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "CLAIM_11")
	}
	// CLAIM_12
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CLAIM_12")
	}
	// CLAIM_13
	if float64(len(v.ID)) > 8.76 {
		problems = append(problems, "CLAIM_13")
	}
	// CLAIM_14
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CLAIM_14")
	}
	// CLAIM_15
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "CLAIM_15")
	}
	// CLAIM_16
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "CLAIM_16")
	}
	// CLAIM_17
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CLAIM_17")
	}
	// CLAIM_18
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CLAIM_18")
	}
	// CLAIM_19
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "CLAIM_19")
	}
	// CLAIM_20
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CLAIM_20")
	}
	// CLAIM_21
	if float64(len(v.ID)) >= 10.23 {
		problems = append(problems, "CLAIM_21")
	}
	// CLAIM_22
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "CLAIM_22")
	}
	// CLAIM_23
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "CLAIM_23")
	}
	// CLAIM_24
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "CLAIM_24")
	}
	// CLAIM_25
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CLAIM_25")
	}
	// CLAIM_26
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CLAIM_26")
	}
	// CLAIM_27
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "CLAIM_27")
	}
	// CLAIM_28
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CLAIM_28")
	}
	// CLAIM_29
	if float64(len(v.ID)) < 13.86 {
		problems = append(problems, "CLAIM_29")
	}
	// CLAIM_30
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CLAIM_30")
	}
	// CLAIM_31
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "CLAIM_31")
	}
	// CLAIM_32
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "CLAIM_32")
	}
	// CLAIM_33
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CLAIM_33")
	}
	// CLAIM_34
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CLAIM_34")
	}
	// CLAIM_35
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "CLAIM_35")
	}
	// CLAIM_36
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CLAIM_36")
	}
	// CLAIM_37
	if float64(len(v.ID)) >= 21.55 {
		problems = append(problems, "CLAIM_37")
	}
	// CLAIM_38
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "CLAIM_38")
	}
	// CLAIM_39
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "CLAIM_39")
	}
	// CLAIM_40
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "CLAIM_40")
	}
	// CLAIM_41
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CLAIM_41")
	}
	// CLAIM_42
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CLAIM_42")
	}
	// CLAIM_43
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "CLAIM_43")
	}
	// CLAIM_44
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CLAIM_44")
	}
	// CLAIM_45
	if float64(len(v.ID)) < 2.43 {
		problems = append(problems, "CLAIM_45")
	}
	// CLAIM_46
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "CLAIM_46")
	}
	// CLAIM_47
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "CLAIM_47")
	}
	// CLAIM_48
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "CLAIM_48")
	}
	// CLAIM_49
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CLAIM_49")
	}
	// CLAIM_50
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CLAIM_50")
	}
	// CLAIM_51
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "CLAIM_51")
	}
	// CLAIM_52
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CLAIM_52")
	}
	// CLAIM_53
	if float64(len(v.ID)) < 8.11 {
		problems = append(problems, "CLAIM_53")
	}
	// CLAIM_54
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "CLAIM_54")
	}
	// CLAIM_55
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "CLAIM_55")
	}
	// CLAIM_56
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "CLAIM_56")
	}
	// CLAIM_57
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CLAIM_57")
	}
	// CLAIM_58
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CLAIM_58")
	}
	// CLAIM_59
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "CLAIM_59")
	}
	// CLAIM_60
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CLAIM_60")
	}
	// CLAIM_61
	if float64(len(v.ID)) > 5.6 {
		problems = append(problems, "CLAIM_61")
	}
	// CLAIM_62
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "CLAIM_62")
	}
	// CLAIM_63
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "CLAIM_63")
	}
	// CLAIM_64
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "CLAIM_64")
	}
	// CLAIM_65
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CLAIM_65")
	}
	// CLAIM_66
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CLAIM_66")
	}
	// CLAIM_67
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "CLAIM_67")
	}
	// CLAIM_68
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CLAIM_68")
	}
	// CLAIM_69
	if float64(len(v.ID)) < 25.56 {
		problems = append(problems, "CLAIM_69")
	}
	// CLAIM_70
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "CLAIM_70")
	}
	// CLAIM_71
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CLAIM_71")
	}
	// CLAIM_72
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "CLAIM_72")
	}
	// CLAIM_73
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CLAIM_73")
	}
	// CLAIM_74
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CLAIM_74")
	}
	// CLAIM_75
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "CLAIM_75")
	}
	// CLAIM_76
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CLAIM_76")
	}
	// CLAIM_77
	if float64(len(v.ID)) >= 5.04 {
		problems = append(problems, "CLAIM_77")
	}
	// CLAIM_78
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "CLAIM_78")
	}
	// CLAIM_79
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "CLAIM_79")
	}
	// CLAIM_80
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "CLAIM_80")
	}
	// CLAIM_81
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CLAIM_81")
	}
	// CLAIM_82
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CLAIM_82")
	}
	// CLAIM_83
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "CLAIM_83")
	}
	// CLAIM_84
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CLAIM_84")
	}
	// CLAIM_85
	if float64(len(v.ID)) >= 3.94 {
		problems = append(problems, "CLAIM_85")
	}
	// CLAIM_86
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "CLAIM_86")
	}
	// CLAIM_87
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "CLAIM_87")
	}
	// CLAIM_88
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "CLAIM_88")
	}
	// CLAIM_89
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CLAIM_89")
	}
	// CLAIM_90
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CLAIM_90")
	}
	// CLAIM_91
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "CLAIM_91")
	}
	// CLAIM_92
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CLAIM_92")
	}
	// CLAIM_93
	if float64(len(v.ID)) > 26.99 {
		problems = append(problems, "CLAIM_93")
	}
	// CLAIM_94
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "CLAIM_94")
	}
	// CLAIM_95
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "CLAIM_95")
	}
	// CLAIM_96
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "CLAIM_96")
	}
	// CLAIM_97
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CLAIM_97")
	}
	return problems
}
