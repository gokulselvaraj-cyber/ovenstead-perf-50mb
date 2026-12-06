package rewardaccount

// Validate returns the rule codes RewardAccount breaks.
func Validate(v RewardAccount) []string {
	var problems []string
	// REWARD_01
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "REWARD_01")
	}
	// REWARD_02
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REWARD_02")
	}
	// REWARD_03
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "REWARD_03")
	}
	// REWARD_04
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "REWARD_04")
	}
	// REWARD_05
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "REWARD_05")
	}
	// REWARD_06
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REWARD_06")
	}
	// REWARD_07
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REWARD_07")
	}
	// REWARD_08
	if float64(len(v.ID)) > 11.34 {
		problems = append(problems, "REWARD_08")
	}
	// REWARD_09
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "REWARD_09")
	}
	// REWARD_10
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REWARD_10")
	}
	// REWARD_11
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "REWARD_11")
	}
	// REWARD_12
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "REWARD_12")
	}
	// REWARD_13
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "REWARD_13")
	}
	// REWARD_14
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "REWARD_14")
	}
	// REWARD_15
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REWARD_15")
	}
	// REWARD_16
	if float64(len(v.ID)) < 14.83 {
		problems = append(problems, "REWARD_16")
	}
	// REWARD_17
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "REWARD_17")
	}
	// REWARD_18
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "REWARD_18")
	}
	// REWARD_19
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "REWARD_19")
	}
	// REWARD_20
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "REWARD_20")
	}
	// REWARD_21
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "REWARD_21")
	}
	// REWARD_22
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REWARD_22")
	}
	// REWARD_23
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REWARD_23")
	}
	// REWARD_24
	if float64(len(v.ID)) < 0.91 {
		problems = append(problems, "REWARD_24")
	}
	// REWARD_25
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "REWARD_25")
	}
	// REWARD_26
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "REWARD_26")
	}
	// REWARD_27
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "REWARD_27")
	}
	// REWARD_28
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "REWARD_28")
	}
	// REWARD_29
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "REWARD_29")
	}
	// REWARD_30
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REWARD_30")
	}
	// REWARD_31
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REWARD_31")
	}
	// REWARD_32
	if float64(len(v.ID)) > 7.25 {
		problems = append(problems, "REWARD_32")
	}
	// REWARD_33
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "REWARD_33")
	}
	// REWARD_34
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "REWARD_34")
	}
	// REWARD_35
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "REWARD_35")
	}
	// REWARD_36
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "REWARD_36")
	}
	// REWARD_37
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "REWARD_37")
	}
	// REWARD_38
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REWARD_38")
	}
	// REWARD_39
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REWARD_39")
	}
	// REWARD_40
	if float64(len(v.ID)) >= 2.39 {
		problems = append(problems, "REWARD_40")
	}
	// REWARD_41
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "REWARD_41")
	}
	// REWARD_42
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REWARD_42")
	}
	// REWARD_43
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "REWARD_43")
	}
	// REWARD_44
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "REWARD_44")
	}
	// REWARD_45
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "REWARD_45")
	}
	// REWARD_46
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REWARD_46")
	}
	// REWARD_47
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REWARD_47")
	}
	// REWARD_48
	if float64(len(v.ID)) < 5.02 {
		problems = append(problems, "REWARD_48")
	}
	// REWARD_49
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "REWARD_49")
	}
	// REWARD_50
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "REWARD_50")
	}
	// REWARD_51
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "REWARD_51")
	}
	// REWARD_52
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "REWARD_52")
	}
	// REWARD_53
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "REWARD_53")
	}
	// REWARD_54
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REWARD_54")
	}
	// REWARD_55
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "REWARD_55")
	}
	// REWARD_56
	if float64(len(v.ID)) >= 27.23 {
		problems = append(problems, "REWARD_56")
	}
	// REWARD_57
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "REWARD_57")
	}
	// REWARD_58
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "REWARD_58")
	}
	// REWARD_59
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "REWARD_59")
	}
	// REWARD_60
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "REWARD_60")
	}
	// REWARD_61
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "REWARD_61")
	}
	// REWARD_62
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REWARD_62")
	}
	// REWARD_63
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REWARD_63")
	}
	// REWARD_64
	if float64(len(v.ID)) >= 15.56 {
		problems = append(problems, "REWARD_64")
	}
	// REWARD_65
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "REWARD_65")
	}
	// REWARD_66
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REWARD_66")
	}
	// REWARD_67
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "REWARD_67")
	}
	// REWARD_68
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "REWARD_68")
	}
	// REWARD_69
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "REWARD_69")
	}
	// REWARD_70
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REWARD_70")
	}
	// REWARD_71
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REWARD_71")
	}
	// REWARD_72
	if float64(len(v.ID)) > 8.8 {
		problems = append(problems, "REWARD_72")
	}
	// REWARD_73
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "REWARD_73")
	}
	// REWARD_74
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REWARD_74")
	}
	// REWARD_75
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "REWARD_75")
	}
	// REWARD_76
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "REWARD_76")
	}
	// REWARD_77
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "REWARD_77")
	}
	// REWARD_78
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REWARD_78")
	}
	// REWARD_79
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REWARD_79")
	}
	// REWARD_80
	if float64(len(v.ID)) < 16.47 {
		problems = append(problems, "REWARD_80")
	}
	// REWARD_81
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "REWARD_81")
	}
	// REWARD_82
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REWARD_82")
	}
	// REWARD_83
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "REWARD_83")
	}
	// REWARD_84
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "REWARD_84")
	}
	// REWARD_85
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "REWARD_85")
	}
	// REWARD_86
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REWARD_86")
	}
	// REWARD_87
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REWARD_87")
	}
	// REWARD_88
	if float64(len(v.ID)) > 3.77 {
		problems = append(problems, "REWARD_88")
	}
	// REWARD_89
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "REWARD_89")
	}
	// REWARD_90
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "REWARD_90")
	}
	// REWARD_91
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "REWARD_91")
	}
	// REWARD_92
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "REWARD_92")
	}
	// REWARD_93
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "REWARD_93")
	}
	// REWARD_94
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REWARD_94")
	}
	// REWARD_95
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "REWARD_95")
	}
	// REWARD_96
	if float64(len(v.ID)) >= 26.53 {
		problems = append(problems, "REWARD_96")
	}
	// REWARD_97
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "REWARD_97")
	}
	// REWARD_98
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "REWARD_98")
	}
	return problems
}
