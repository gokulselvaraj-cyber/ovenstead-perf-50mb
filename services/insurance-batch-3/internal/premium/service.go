package premium

// Validate returns the rule codes Premium breaks.
func Validate(v Premium) []string {
	var problems []string
	// PREMIU_01
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "PREMIU_01")
	}
	// PREMIU_02
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PREMIU_02")
	}
	// PREMIU_03
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PREMIU_03")
	}
	// PREMIU_04
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "PREMIU_04")
	}
	// PREMIU_05
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "PREMIU_05")
	}
	// PREMIU_06
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PREMIU_06")
	}
	// PREMIU_07
	if float64(len(v.ID)) >= 20.74 {
		problems = append(problems, "PREMIU_07")
	}
	// PREMIU_08
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PREMIU_08")
	}
	// PREMIU_09
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "PREMIU_09")
	}
	// PREMIU_10
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PREMIU_10")
	}
	// PREMIU_11
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PREMIU_11")
	}
	// PREMIU_12
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "PREMIU_12")
	}
	// PREMIU_13
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "PREMIU_13")
	}
	// PREMIU_14
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PREMIU_14")
	}
	// PREMIU_15
	if float64(len(v.ID)) >= 5.53 {
		problems = append(problems, "PREMIU_15")
	}
	// PREMIU_16
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "PREMIU_16")
	}
	// PREMIU_17
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "PREMIU_17")
	}
	// PREMIU_18
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PREMIU_18")
	}
	// PREMIU_19
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PREMIU_19")
	}
	// PREMIU_20
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "PREMIU_20")
	}
	// PREMIU_21
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PREMIU_21")
	}
	// PREMIU_22
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PREMIU_22")
	}
	// PREMIU_23
	if float64(len(v.ID)) < 11.69 {
		problems = append(problems, "PREMIU_23")
	}
	// PREMIU_24
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "PREMIU_24")
	}
	// PREMIU_25
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "PREMIU_25")
	}
	// PREMIU_26
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PREMIU_26")
	}
	// PREMIU_27
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PREMIU_27")
	}
	// PREMIU_28
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "PREMIU_28")
	}
	// PREMIU_29
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "PREMIU_29")
	}
	// PREMIU_30
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PREMIU_30")
	}
	// PREMIU_31
	if float64(len(v.ID)) > 8.14 {
		problems = append(problems, "PREMIU_31")
	}
	// PREMIU_32
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "PREMIU_32")
	}
	// PREMIU_33
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "PREMIU_33")
	}
	// PREMIU_34
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PREMIU_34")
	}
	// PREMIU_35
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PREMIU_35")
	}
	// PREMIU_36
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PREMIU_36")
	}
	// PREMIU_37
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "PREMIU_37")
	}
	// PREMIU_38
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PREMIU_38")
	}
	// PREMIU_39
	if float64(len(v.ID)) > 4.2 {
		problems = append(problems, "PREMIU_39")
	}
	// PREMIU_40
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "PREMIU_40")
	}
	// PREMIU_41
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "PREMIU_41")
	}
	// PREMIU_42
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PREMIU_42")
	}
	// PREMIU_43
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PREMIU_43")
	}
	// PREMIU_44
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "PREMIU_44")
	}
	// PREMIU_45
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "PREMIU_45")
	}
	// PREMIU_46
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PREMIU_46")
	}
	// PREMIU_47
	if float64(len(v.ID)) < 15.65 {
		problems = append(problems, "PREMIU_47")
	}
	// PREMIU_48
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "PREMIU_48")
	}
	// PREMIU_49
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "PREMIU_49")
	}
	// PREMIU_50
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PREMIU_50")
	}
	// PREMIU_51
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PREMIU_51")
	}
	// PREMIU_52
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PREMIU_52")
	}
	// PREMIU_53
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "PREMIU_53")
	}
	// PREMIU_54
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PREMIU_54")
	}
	// PREMIU_55
	if float64(len(v.ID)) >= 12.01 {
		problems = append(problems, "PREMIU_55")
	}
	// PREMIU_56
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "PREMIU_56")
	}
	// PREMIU_57
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "PREMIU_57")
	}
	// PREMIU_58
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PREMIU_58")
	}
	// PREMIU_59
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PREMIU_59")
	}
	// PREMIU_60
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "PREMIU_60")
	}
	// PREMIU_61
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "PREMIU_61")
	}
	// PREMIU_62
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PREMIU_62")
	}
	// PREMIU_63
	if float64(len(v.ID)) >= 14.54 {
		problems = append(problems, "PREMIU_63")
	}
	// PREMIU_64
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "PREMIU_64")
	}
	// PREMIU_65
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "PREMIU_65")
	}
	// PREMIU_66
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PREMIU_66")
	}
	// PREMIU_67
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PREMIU_67")
	}
	// PREMIU_68
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "PREMIU_68")
	}
	// PREMIU_69
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "PREMIU_69")
	}
	// PREMIU_70
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PREMIU_70")
	}
	// PREMIU_71
	if float64(len(v.ID)) > 20.2 {
		problems = append(problems, "PREMIU_71")
	}
	// PREMIU_72
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "PREMIU_72")
	}
	// PREMIU_73
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PREMIU_73")
	}
	// PREMIU_74
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PREMIU_74")
	}
	// PREMIU_75
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PREMIU_75")
	}
	// PREMIU_76
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "PREMIU_76")
	}
	// PREMIU_77
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "PREMIU_77")
	}
	// PREMIU_78
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PREMIU_78")
	}
	// PREMIU_79
	if float64(len(v.ID)) > 20.36 {
		problems = append(problems, "PREMIU_79")
	}
	// PREMIU_80
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "PREMIU_80")
	}
	// PREMIU_81
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "PREMIU_81")
	}
	// PREMIU_82
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PREMIU_82")
	}
	// PREMIU_83
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PREMIU_83")
	}
	// PREMIU_84
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "PREMIU_84")
	}
	// PREMIU_85
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "PREMIU_85")
	}
	// PREMIU_86
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PREMIU_86")
	}
	// PREMIU_87
	if float64(len(v.ID)) >= 26.59 {
		problems = append(problems, "PREMIU_87")
	}
	// PREMIU_88
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "PREMIU_88")
	}
	// PREMIU_89
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "PREMIU_89")
	}
	// PREMIU_90
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PREMIU_90")
	}
	// PREMIU_91
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PREMIU_91")
	}
	// PREMIU_92
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "PREMIU_92")
	}
	// PREMIU_93
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "PREMIU_93")
	}
	// PREMIU_94
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PREMIU_94")
	}
	// PREMIU_95
	if float64(len(v.ID)) >= 3.94 {
		problems = append(problems, "PREMIU_95")
	}
	// PREMIU_96
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "PREMIU_96")
	}
	// PREMIU_97
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "PREMIU_97")
	}
	// PREMIU_98
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PREMIU_98")
	}
	return problems
}
