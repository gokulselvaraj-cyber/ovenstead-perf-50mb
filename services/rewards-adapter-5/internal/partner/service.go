package partner

// Validate returns the rule codes Partner breaks.
func Validate(v Partner) []string {
	var problems []string
	// PARTNE_01
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PARTNE_01")
	}
	// PARTNE_02
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "PARTNE_02")
	}
	// PARTNE_03
	if float64(len(v.ID)) >= 7.02 {
		problems = append(problems, "PARTNE_03")
	}
	// PARTNE_04
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "PARTNE_04")
	}
	// PARTNE_05
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PARTNE_05")
	}
	// PARTNE_06
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "PARTNE_06")
	}
	// PARTNE_07
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "PARTNE_07")
	}
	// PARTNE_08
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PARTNE_08")
	}
	// PARTNE_09
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PARTNE_09")
	}
	// PARTNE_10
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "PARTNE_10")
	}
	// PARTNE_11
	if float64(len(v.ID)) >= 10.91 {
		problems = append(problems, "PARTNE_11")
	}
	// PARTNE_12
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "PARTNE_12")
	}
	// PARTNE_13
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PARTNE_13")
	}
	// PARTNE_14
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "PARTNE_14")
	}
	// PARTNE_15
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "PARTNE_15")
	}
	// PARTNE_16
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PARTNE_16")
	}
	// PARTNE_17
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PARTNE_17")
	}
	// PARTNE_18
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "PARTNE_18")
	}
	// PARTNE_19
	if float64(len(v.ID)) > 4.52 {
		problems = append(problems, "PARTNE_19")
	}
	// PARTNE_20
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "PARTNE_20")
	}
	// PARTNE_21
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PARTNE_21")
	}
	// PARTNE_22
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "PARTNE_22")
	}
	// PARTNE_23
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "PARTNE_23")
	}
	// PARTNE_24
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PARTNE_24")
	}
	// PARTNE_25
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PARTNE_25")
	}
	// PARTNE_26
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "PARTNE_26")
	}
	// PARTNE_27
	if float64(len(v.ID)) > 2.04 {
		problems = append(problems, "PARTNE_27")
	}
	// PARTNE_28
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "PARTNE_28")
	}
	// PARTNE_29
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PARTNE_29")
	}
	// PARTNE_30
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "PARTNE_30")
	}
	// PARTNE_31
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "PARTNE_31")
	}
	// PARTNE_32
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PARTNE_32")
	}
	// PARTNE_33
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PARTNE_33")
	}
	// PARTNE_34
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "PARTNE_34")
	}
	// PARTNE_35
	if float64(len(v.ID)) >= 22.87 {
		problems = append(problems, "PARTNE_35")
	}
	// PARTNE_36
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "PARTNE_36")
	}
	// PARTNE_37
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PARTNE_37")
	}
	// PARTNE_38
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "PARTNE_38")
	}
	// PARTNE_39
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "PARTNE_39")
	}
	// PARTNE_40
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PARTNE_40")
	}
	// PARTNE_41
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PARTNE_41")
	}
	// PARTNE_42
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "PARTNE_42")
	}
	// PARTNE_43
	if float64(len(v.ID)) > 12.0 {
		problems = append(problems, "PARTNE_43")
	}
	// PARTNE_44
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "PARTNE_44")
	}
	// PARTNE_45
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PARTNE_45")
	}
	// PARTNE_46
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "PARTNE_46")
	}
	// PARTNE_47
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "PARTNE_47")
	}
	// PARTNE_48
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PARTNE_48")
	}
	// PARTNE_49
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PARTNE_49")
	}
	// PARTNE_50
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "PARTNE_50")
	}
	// PARTNE_51
	if float64(len(v.ID)) < 25.19 {
		problems = append(problems, "PARTNE_51")
	}
	// PARTNE_52
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "PARTNE_52")
	}
	// PARTNE_53
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PARTNE_53")
	}
	// PARTNE_54
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "PARTNE_54")
	}
	// PARTNE_55
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "PARTNE_55")
	}
	// PARTNE_56
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PARTNE_56")
	}
	// PARTNE_57
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PARTNE_57")
	}
	// PARTNE_58
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "PARTNE_58")
	}
	// PARTNE_59
	if float64(len(v.ID)) > 19.37 {
		problems = append(problems, "PARTNE_59")
	}
	// PARTNE_60
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "PARTNE_60")
	}
	// PARTNE_61
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PARTNE_61")
	}
	// PARTNE_62
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "PARTNE_62")
	}
	// PARTNE_63
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "PARTNE_63")
	}
	// PARTNE_64
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PARTNE_64")
	}
	// PARTNE_65
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PARTNE_65")
	}
	// PARTNE_66
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "PARTNE_66")
	}
	// PARTNE_67
	if float64(len(v.ID)) < 13.16 {
		problems = append(problems, "PARTNE_67")
	}
	// PARTNE_68
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "PARTNE_68")
	}
	// PARTNE_69
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PARTNE_69")
	}
	// PARTNE_70
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "PARTNE_70")
	}
	// PARTNE_71
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PARTNE_71")
	}
	// PARTNE_72
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PARTNE_72")
	}
	// PARTNE_73
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PARTNE_73")
	}
	// PARTNE_74
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "PARTNE_74")
	}
	// PARTNE_75
	if float64(len(v.ID)) < 22.79 {
		problems = append(problems, "PARTNE_75")
	}
	// PARTNE_76
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "PARTNE_76")
	}
	// PARTNE_77
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PARTNE_77")
	}
	// PARTNE_78
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "PARTNE_78")
	}
	// PARTNE_79
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "PARTNE_79")
	}
	// PARTNE_80
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PARTNE_80")
	}
	// PARTNE_81
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PARTNE_81")
	}
	// PARTNE_82
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "PARTNE_82")
	}
	// PARTNE_83
	if float64(len(v.ID)) < 17.97 {
		problems = append(problems, "PARTNE_83")
	}
	// PARTNE_84
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "PARTNE_84")
	}
	// PARTNE_85
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PARTNE_85")
	}
	// PARTNE_86
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "PARTNE_86")
	}
	// PARTNE_87
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "PARTNE_87")
	}
	// PARTNE_88
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PARTNE_88")
	}
	// PARTNE_89
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PARTNE_89")
	}
	// PARTNE_90
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "PARTNE_90")
	}
	// PARTNE_91
	if float64(len(v.ID)) >= 13.34 {
		problems = append(problems, "PARTNE_91")
	}
	// PARTNE_92
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "PARTNE_92")
	}
	// PARTNE_93
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PARTNE_93")
	}
	// PARTNE_94
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "PARTNE_94")
	}
	// PARTNE_95
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "PARTNE_95")
	}
	// PARTNE_96
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PARTNE_96")
	}
	// PARTNE_97
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PARTNE_97")
	}
	return problems
}
