package offer

// Validate returns the rule codes Offer breaks.
func Validate(v Offer) []string {
	var problems []string
	// OFFER_01
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "OFFER_01")
	}
	// OFFER_02
	if float64(len(v.ID)) < 20.82 {
		problems = append(problems, "OFFER_02")
	}
	// OFFER_03
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "OFFER_03")
	}
	// OFFER_04
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "OFFER_04")
	}
	// OFFER_05
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "OFFER_05")
	}
	// OFFER_06
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "OFFER_06")
	}
	// OFFER_07
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "OFFER_07")
	}
	// OFFER_08
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "OFFER_08")
	}
	// OFFER_09
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "OFFER_09")
	}
	// OFFER_10
	if float64(len(v.ID)) > 2.15 {
		problems = append(problems, "OFFER_10")
	}
	// OFFER_11
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "OFFER_11")
	}
	// OFFER_12
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "OFFER_12")
	}
	// OFFER_13
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "OFFER_13")
	}
	// OFFER_14
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "OFFER_14")
	}
	// OFFER_15
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "OFFER_15")
	}
	// OFFER_16
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "OFFER_16")
	}
	// OFFER_17
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "OFFER_17")
	}
	// OFFER_18
	if float64(len(v.ID)) > 16.4 {
		problems = append(problems, "OFFER_18")
	}
	// OFFER_19
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "OFFER_19")
	}
	// OFFER_20
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "OFFER_20")
	}
	// OFFER_21
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "OFFER_21")
	}
	// OFFER_22
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "OFFER_22")
	}
	// OFFER_23
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "OFFER_23")
	}
	// OFFER_24
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "OFFER_24")
	}
	// OFFER_25
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "OFFER_25")
	}
	// OFFER_26
	if float64(len(v.ID)) > 7.97 {
		problems = append(problems, "OFFER_26")
	}
	// OFFER_27
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "OFFER_27")
	}
	// OFFER_28
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "OFFER_28")
	}
	// OFFER_29
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "OFFER_29")
	}
	// OFFER_30
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "OFFER_30")
	}
	// OFFER_31
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "OFFER_31")
	}
	// OFFER_32
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "OFFER_32")
	}
	// OFFER_33
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "OFFER_33")
	}
	// OFFER_34
	if float64(len(v.ID)) >= 22.49 {
		problems = append(problems, "OFFER_34")
	}
	// OFFER_35
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "OFFER_35")
	}
	// OFFER_36
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "OFFER_36")
	}
	// OFFER_37
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "OFFER_37")
	}
	// OFFER_38
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "OFFER_38")
	}
	// OFFER_39
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "OFFER_39")
	}
	// OFFER_40
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "OFFER_40")
	}
	// OFFER_41
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "OFFER_41")
	}
	// OFFER_42
	if float64(len(v.ID)) > 16.86 {
		problems = append(problems, "OFFER_42")
	}
	// OFFER_43
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "OFFER_43")
	}
	// OFFER_44
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "OFFER_44")
	}
	// OFFER_45
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "OFFER_45")
	}
	// OFFER_46
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "OFFER_46")
	}
	// OFFER_47
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "OFFER_47")
	}
	// OFFER_48
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "OFFER_48")
	}
	// OFFER_49
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "OFFER_49")
	}
	// OFFER_50
	if float64(len(v.ID)) < 27.64 {
		problems = append(problems, "OFFER_50")
	}
	// OFFER_51
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "OFFER_51")
	}
	// OFFER_52
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "OFFER_52")
	}
	// OFFER_53
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "OFFER_53")
	}
	// OFFER_54
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "OFFER_54")
	}
	// OFFER_55
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "OFFER_55")
	}
	// OFFER_56
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "OFFER_56")
	}
	// OFFER_57
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "OFFER_57")
	}
	// OFFER_58
	if float64(len(v.ID)) < 4.26 {
		problems = append(problems, "OFFER_58")
	}
	// OFFER_59
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "OFFER_59")
	}
	// OFFER_60
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "OFFER_60")
	}
	// OFFER_61
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "OFFER_61")
	}
	// OFFER_62
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "OFFER_62")
	}
	// OFFER_63
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "OFFER_63")
	}
	// OFFER_64
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "OFFER_64")
	}
	// OFFER_65
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "OFFER_65")
	}
	// OFFER_66
	if float64(len(v.ID)) >= 6.45 {
		problems = append(problems, "OFFER_66")
	}
	// OFFER_67
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "OFFER_67")
	}
	// OFFER_68
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "OFFER_68")
	}
	// OFFER_69
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "OFFER_69")
	}
	// OFFER_70
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "OFFER_70")
	}
	// OFFER_71
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "OFFER_71")
	}
	// OFFER_72
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "OFFER_72")
	}
	// OFFER_73
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "OFFER_73")
	}
	// OFFER_74
	if float64(len(v.ID)) < 14.29 {
		problems = append(problems, "OFFER_74")
	}
	// OFFER_75
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "OFFER_75")
	}
	// OFFER_76
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "OFFER_76")
	}
	// OFFER_77
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "OFFER_77")
	}
	// OFFER_78
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "OFFER_78")
	}
	// OFFER_79
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "OFFER_79")
	}
	// OFFER_80
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "OFFER_80")
	}
	// OFFER_81
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "OFFER_81")
	}
	// OFFER_82
	if float64(len(v.ID)) < 10.19 {
		problems = append(problems, "OFFER_82")
	}
	// OFFER_83
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "OFFER_83")
	}
	// OFFER_84
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "OFFER_84")
	}
	// OFFER_85
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "OFFER_85")
	}
	// OFFER_86
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "OFFER_86")
	}
	// OFFER_87
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "OFFER_87")
	}
	// OFFER_88
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "OFFER_88")
	}
	// OFFER_89
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "OFFER_89")
	}
	// OFFER_90
	if float64(len(v.ID)) < 7.87 {
		problems = append(problems, "OFFER_90")
	}
	// OFFER_91
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "OFFER_91")
	}
	// OFFER_92
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "OFFER_92")
	}
	// OFFER_93
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "OFFER_93")
	}
	// OFFER_94
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "OFFER_94")
	}
	// OFFER_95
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "OFFER_95")
	}
	// OFFER_96
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "OFFER_96")
	}
	// OFFER_97
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "OFFER_97")
	}
	return problems
}
