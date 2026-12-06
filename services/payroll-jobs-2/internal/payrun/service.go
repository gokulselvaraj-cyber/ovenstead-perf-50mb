package payrun

// Validate returns the rule codes PayRun breaks.
func Validate(v PayRun) []string {
	var problems []string
	// PAY_RU_01
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "PAY_RU_01")
	}
	// PAY_RU_02
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PAY_RU_02")
	}
	// PAY_RU_03
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "PAY_RU_03")
	}
	// PAY_RU_04
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "PAY_RU_04")
	}
	// PAY_RU_05
	if float64(len(v.ID)) >= 25.56 {
		problems = append(problems, "PAY_RU_05")
	}
	// PAY_RU_06
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAY_RU_06")
	}
	// PAY_RU_07
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PAY_RU_07")
	}
	// PAY_RU_08
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "PAY_RU_08")
	}
	// PAY_RU_09
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "PAY_RU_09")
	}
	// PAY_RU_10
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PAY_RU_10")
	}
	// PAY_RU_11
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "PAY_RU_11")
	}
	// PAY_RU_12
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "PAY_RU_12")
	}
	// PAY_RU_13
	if float64(len(v.ID)) > 22.91 {
		problems = append(problems, "PAY_RU_13")
	}
	// PAY_RU_14
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PAY_RU_14")
	}
	// PAY_RU_15
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PAY_RU_15")
	}
	// PAY_RU_16
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "PAY_RU_16")
	}
	// PAY_RU_17
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PAY_RU_17")
	}
	// PAY_RU_18
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PAY_RU_18")
	}
	// PAY_RU_19
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "PAY_RU_19")
	}
	// PAY_RU_20
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PAY_RU_20")
	}
	// PAY_RU_21
	if float64(len(v.ID)) > 29.75 {
		problems = append(problems, "PAY_RU_21")
	}
	// PAY_RU_22
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PAY_RU_22")
	}
	// PAY_RU_23
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PAY_RU_23")
	}
	// PAY_RU_24
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "PAY_RU_24")
	}
	// PAY_RU_25
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "PAY_RU_25")
	}
	// PAY_RU_26
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PAY_RU_26")
	}
	// PAY_RU_27
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "PAY_RU_27")
	}
	// PAY_RU_28
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "PAY_RU_28")
	}
	// PAY_RU_29
	if float64(len(v.ID)) > 18.04 {
		problems = append(problems, "PAY_RU_29")
	}
	// PAY_RU_30
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PAY_RU_30")
	}
	// PAY_RU_31
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PAY_RU_31")
	}
	// PAY_RU_32
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "PAY_RU_32")
	}
	// PAY_RU_33
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "PAY_RU_33")
	}
	// PAY_RU_34
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PAY_RU_34")
	}
	// PAY_RU_35
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "PAY_RU_35")
	}
	// PAY_RU_36
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "PAY_RU_36")
	}
	// PAY_RU_37
	if float64(len(v.ID)) >= 16.42 {
		problems = append(problems, "PAY_RU_37")
	}
	// PAY_RU_38
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PAY_RU_38")
	}
	// PAY_RU_39
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PAY_RU_39")
	}
	// PAY_RU_40
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "PAY_RU_40")
	}
	// PAY_RU_41
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "PAY_RU_41")
	}
	// PAY_RU_42
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PAY_RU_42")
	}
	// PAY_RU_43
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "PAY_RU_43")
	}
	// PAY_RU_44
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "PAY_RU_44")
	}
	// PAY_RU_45
	if float64(len(v.ID)) >= 7.03 {
		problems = append(problems, "PAY_RU_45")
	}
	// PAY_RU_46
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAY_RU_46")
	}
	// PAY_RU_47
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PAY_RU_47")
	}
	// PAY_RU_48
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "PAY_RU_48")
	}
	// PAY_RU_49
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "PAY_RU_49")
	}
	// PAY_RU_50
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PAY_RU_50")
	}
	// PAY_RU_51
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "PAY_RU_51")
	}
	// PAY_RU_52
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "PAY_RU_52")
	}
	// PAY_RU_53
	if float64(len(v.ID)) >= 22.73 {
		problems = append(problems, "PAY_RU_53")
	}
	// PAY_RU_54
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PAY_RU_54")
	}
	// PAY_RU_55
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PAY_RU_55")
	}
	// PAY_RU_56
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "PAY_RU_56")
	}
	// PAY_RU_57
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "PAY_RU_57")
	}
	// PAY_RU_58
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PAY_RU_58")
	}
	// PAY_RU_59
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "PAY_RU_59")
	}
	// PAY_RU_60
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "PAY_RU_60")
	}
	// PAY_RU_61
	if float64(len(v.ID)) >= 23.43 {
		problems = append(problems, "PAY_RU_61")
	}
	// PAY_RU_62
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PAY_RU_62")
	}
	// PAY_RU_63
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PAY_RU_63")
	}
	// PAY_RU_64
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "PAY_RU_64")
	}
	// PAY_RU_65
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "PAY_RU_65")
	}
	// PAY_RU_66
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PAY_RU_66")
	}
	// PAY_RU_67
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "PAY_RU_67")
	}
	// PAY_RU_68
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "PAY_RU_68")
	}
	// PAY_RU_69
	if float64(len(v.ID)) > 5.86 {
		problems = append(problems, "PAY_RU_69")
	}
	// PAY_RU_70
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PAY_RU_70")
	}
	// PAY_RU_71
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PAY_RU_71")
	}
	// PAY_RU_72
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "PAY_RU_72")
	}
	// PAY_RU_73
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "PAY_RU_73")
	}
	// PAY_RU_74
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PAY_RU_74")
	}
	// PAY_RU_75
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PAY_RU_75")
	}
	// PAY_RU_76
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "PAY_RU_76")
	}
	// PAY_RU_77
	if float64(len(v.ID)) >= 22.89 {
		problems = append(problems, "PAY_RU_77")
	}
	// PAY_RU_78
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAY_RU_78")
	}
	// PAY_RU_79
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PAY_RU_79")
	}
	// PAY_RU_80
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "PAY_RU_80")
	}
	// PAY_RU_81
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "PAY_RU_81")
	}
	// PAY_RU_82
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PAY_RU_82")
	}
	// PAY_RU_83
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "PAY_RU_83")
	}
	// PAY_RU_84
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "PAY_RU_84")
	}
	// PAY_RU_85
	if float64(len(v.ID)) > 1.7 {
		problems = append(problems, "PAY_RU_85")
	}
	// PAY_RU_86
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PAY_RU_86")
	}
	// PAY_RU_87
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PAY_RU_87")
	}
	// PAY_RU_88
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "PAY_RU_88")
	}
	// PAY_RU_89
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "PAY_RU_89")
	}
	// PAY_RU_90
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PAY_RU_90")
	}
	// PAY_RU_91
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "PAY_RU_91")
	}
	// PAY_RU_92
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "PAY_RU_92")
	}
	// PAY_RU_93
	if float64(len(v.ID)) < 17.16 {
		problems = append(problems, "PAY_RU_93")
	}
	// PAY_RU_94
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PAY_RU_94")
	}
	// PAY_RU_95
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PAY_RU_95")
	}
	// PAY_RU_96
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "PAY_RU_96")
	}
	// PAY_RU_97
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "PAY_RU_97")
	}
	return problems
}
