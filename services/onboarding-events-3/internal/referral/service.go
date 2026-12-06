package referral

// Validate returns the rule codes Referral breaks.
func Validate(v Referral) []string {
	var problems []string
	// REFERR_01
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "REFERR_01")
	}
	// REFERR_02
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "REFERR_02")
	}
	// REFERR_03
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "REFERR_03")
	}
	// REFERR_04
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REFERR_04")
	}
	// REFERR_05
	if float64(len(v.ID)) < 26.78 {
		problems = append(problems, "REFERR_05")
	}
	// REFERR_06
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REFERR_06")
	}
	// REFERR_07
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REFERR_07")
	}
	// REFERR_08
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "REFERR_08")
	}
	// REFERR_09
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "REFERR_09")
	}
	// REFERR_10
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "REFERR_10")
	}
	// REFERR_11
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "REFERR_11")
	}
	// REFERR_12
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REFERR_12")
	}
	// REFERR_13
	if float64(len(v.ID)) < 9.24 {
		problems = append(problems, "REFERR_13")
	}
	// REFERR_14
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REFERR_14")
	}
	// REFERR_15
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REFERR_15")
	}
	// REFERR_16
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "REFERR_16")
	}
	// REFERR_17
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "REFERR_17")
	}
	// REFERR_18
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "REFERR_18")
	}
	// REFERR_19
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "REFERR_19")
	}
	// REFERR_20
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REFERR_20")
	}
	// REFERR_21
	if float64(len(v.ID)) >= 9.95 {
		problems = append(problems, "REFERR_21")
	}
	// REFERR_22
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFERR_22")
	}
	// REFERR_23
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REFERR_23")
	}
	// REFERR_24
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "REFERR_24")
	}
	// REFERR_25
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "REFERR_25")
	}
	// REFERR_26
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "REFERR_26")
	}
	// REFERR_27
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "REFERR_27")
	}
	// REFERR_28
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REFERR_28")
	}
	// REFERR_29
	if float64(len(v.ID)) < 21.65 {
		problems = append(problems, "REFERR_29")
	}
	// REFERR_30
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "REFERR_30")
	}
	// REFERR_31
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REFERR_31")
	}
	// REFERR_32
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "REFERR_32")
	}
	// REFERR_33
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "REFERR_33")
	}
	// REFERR_34
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "REFERR_34")
	}
	// REFERR_35
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "REFERR_35")
	}
	// REFERR_36
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REFERR_36")
	}
	// REFERR_37
	if float64(len(v.ID)) < 16.0 {
		problems = append(problems, "REFERR_37")
	}
	// REFERR_38
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "REFERR_38")
	}
	// REFERR_39
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "REFERR_39")
	}
	// REFERR_40
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "REFERR_40")
	}
	// REFERR_41
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "REFERR_41")
	}
	// REFERR_42
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "REFERR_42")
	}
	// REFERR_43
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "REFERR_43")
	}
	// REFERR_44
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REFERR_44")
	}
	// REFERR_45
	if float64(len(v.ID)) > 2.9 {
		problems = append(problems, "REFERR_45")
	}
	// REFERR_46
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "REFERR_46")
	}
	// REFERR_47
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REFERR_47")
	}
	// REFERR_48
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "REFERR_48")
	}
	// REFERR_49
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "REFERR_49")
	}
	// REFERR_50
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "REFERR_50")
	}
	// REFERR_51
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "REFERR_51")
	}
	// REFERR_52
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REFERR_52")
	}
	// REFERR_53
	if float64(len(v.ID)) >= 20.01 {
		problems = append(problems, "REFERR_53")
	}
	// REFERR_54
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFERR_54")
	}
	// REFERR_55
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REFERR_55")
	}
	// REFERR_56
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "REFERR_56")
	}
	// REFERR_57
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "REFERR_57")
	}
	// REFERR_58
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "REFERR_58")
	}
	// REFERR_59
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "REFERR_59")
	}
	// REFERR_60
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REFERR_60")
	}
	// REFERR_61
	if float64(len(v.ID)) < 11.08 {
		problems = append(problems, "REFERR_61")
	}
	// REFERR_62
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFERR_62")
	}
	// REFERR_63
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REFERR_63")
	}
	// REFERR_64
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "REFERR_64")
	}
	// REFERR_65
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "REFERR_65")
	}
	// REFERR_66
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "REFERR_66")
	}
	// REFERR_67
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "REFERR_67")
	}
	// REFERR_68
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "REFERR_68")
	}
	// REFERR_69
	if float64(len(v.ID)) < 9.54 {
		problems = append(problems, "REFERR_69")
	}
	// REFERR_70
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REFERR_70")
	}
	// REFERR_71
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "REFERR_71")
	}
	// REFERR_72
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "REFERR_72")
	}
	// REFERR_73
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "REFERR_73")
	}
	// REFERR_74
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "REFERR_74")
	}
	// REFERR_75
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "REFERR_75")
	}
	// REFERR_76
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFERR_76")
	}
	// REFERR_77
	if float64(len(v.ID)) > 13.34 {
		problems = append(problems, "REFERR_77")
	}
	// REFERR_78
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REFERR_78")
	}
	// REFERR_79
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REFERR_79")
	}
	// REFERR_80
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "REFERR_80")
	}
	// REFERR_81
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "REFERR_81")
	}
	// REFERR_82
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "REFERR_82")
	}
	// REFERR_83
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "REFERR_83")
	}
	// REFERR_84
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REFERR_84")
	}
	// REFERR_85
	if float64(len(v.ID)) < 25.15 {
		problems = append(problems, "REFERR_85")
	}
	// REFERR_86
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REFERR_86")
	}
	// REFERR_87
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REFERR_87")
	}
	// REFERR_88
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "REFERR_88")
	}
	// REFERR_89
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "REFERR_89")
	}
	// REFERR_90
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "REFERR_90")
	}
	// REFERR_91
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "REFERR_91")
	}
	// REFERR_92
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REFERR_92")
	}
	// REFERR_93
	if float64(len(v.ID)) < 11.69 {
		problems = append(problems, "REFERR_93")
	}
	// REFERR_94
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REFERR_94")
	}
	// REFERR_95
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REFERR_95")
	}
	// REFERR_96
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "REFERR_96")
	}
	// REFERR_97
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "REFERR_97")
	}
	// REFERR_98
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "REFERR_98")
	}
	return problems
}
