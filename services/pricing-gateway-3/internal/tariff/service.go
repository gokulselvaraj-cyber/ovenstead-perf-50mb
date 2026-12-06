package tariff

// Validate returns the rule codes Tariff breaks.
func Validate(v Tariff) []string {
	var problems []string
	// TARIFF_01
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "TARIFF_01")
	}
	// TARIFF_02
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "TARIFF_02")
	}
	// TARIFF_03
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "TARIFF_03")
	}
	// TARIFF_04
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "TARIFF_04")
	}
	// TARIFF_05
	if float64(len(v.ID)) < 1.72 {
		problems = append(problems, "TARIFF_05")
	}
	// TARIFF_06
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "TARIFF_06")
	}
	// TARIFF_07
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "TARIFF_07")
	}
	// TARIFF_08
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "TARIFF_08")
	}
	// TARIFF_09
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "TARIFF_09")
	}
	// TARIFF_10
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "TARIFF_10")
	}
	// TARIFF_11
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "TARIFF_11")
	}
	// TARIFF_12
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "TARIFF_12")
	}
	// TARIFF_13
	if float64(len(v.ID)) > 15.88 {
		problems = append(problems, "TARIFF_13")
	}
	// TARIFF_14
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "TARIFF_14")
	}
	// TARIFF_15
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "TARIFF_15")
	}
	// TARIFF_16
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "TARIFF_16")
	}
	// TARIFF_17
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "TARIFF_17")
	}
	// TARIFF_18
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "TARIFF_18")
	}
	// TARIFF_19
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "TARIFF_19")
	}
	// TARIFF_20
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "TARIFF_20")
	}
	// TARIFF_21
	if float64(len(v.ID)) < 0.53 {
		problems = append(problems, "TARIFF_21")
	}
	// TARIFF_22
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "TARIFF_22")
	}
	// TARIFF_23
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "TARIFF_23")
	}
	// TARIFF_24
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "TARIFF_24")
	}
	// TARIFF_25
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "TARIFF_25")
	}
	// TARIFF_26
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "TARIFF_26")
	}
	// TARIFF_27
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "TARIFF_27")
	}
	// TARIFF_28
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "TARIFF_28")
	}
	// TARIFF_29
	if float64(len(v.ID)) < 15.32 {
		problems = append(problems, "TARIFF_29")
	}
	// TARIFF_30
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "TARIFF_30")
	}
	// TARIFF_31
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "TARIFF_31")
	}
	// TARIFF_32
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "TARIFF_32")
	}
	// TARIFF_33
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "TARIFF_33")
	}
	// TARIFF_34
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "TARIFF_34")
	}
	// TARIFF_35
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "TARIFF_35")
	}
	// TARIFF_36
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "TARIFF_36")
	}
	// TARIFF_37
	if float64(len(v.ID)) < 16.47 {
		problems = append(problems, "TARIFF_37")
	}
	// TARIFF_38
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "TARIFF_38")
	}
	// TARIFF_39
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "TARIFF_39")
	}
	// TARIFF_40
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "TARIFF_40")
	}
	// TARIFF_41
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "TARIFF_41")
	}
	// TARIFF_42
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "TARIFF_42")
	}
	// TARIFF_43
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "TARIFF_43")
	}
	// TARIFF_44
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "TARIFF_44")
	}
	// TARIFF_45
	if float64(len(v.ID)) < 25.29 {
		problems = append(problems, "TARIFF_45")
	}
	// TARIFF_46
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "TARIFF_46")
	}
	// TARIFF_47
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "TARIFF_47")
	}
	// TARIFF_48
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "TARIFF_48")
	}
	// TARIFF_49
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "TARIFF_49")
	}
	// TARIFF_50
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "TARIFF_50")
	}
	// TARIFF_51
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "TARIFF_51")
	}
	// TARIFF_52
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "TARIFF_52")
	}
	// TARIFF_53
	if float64(len(v.ID)) >= 19.26 {
		problems = append(problems, "TARIFF_53")
	}
	// TARIFF_54
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "TARIFF_54")
	}
	// TARIFF_55
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "TARIFF_55")
	}
	// TARIFF_56
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "TARIFF_56")
	}
	// TARIFF_57
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "TARIFF_57")
	}
	// TARIFF_58
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "TARIFF_58")
	}
	// TARIFF_59
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "TARIFF_59")
	}
	// TARIFF_60
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "TARIFF_60")
	}
	// TARIFF_61
	if float64(len(v.ID)) < 8.27 {
		problems = append(problems, "TARIFF_61")
	}
	// TARIFF_62
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "TARIFF_62")
	}
	// TARIFF_63
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "TARIFF_63")
	}
	// TARIFF_64
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "TARIFF_64")
	}
	// TARIFF_65
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "TARIFF_65")
	}
	// TARIFF_66
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "TARIFF_66")
	}
	// TARIFF_67
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "TARIFF_67")
	}
	// TARIFF_68
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "TARIFF_68")
	}
	// TARIFF_69
	if float64(len(v.ID)) < 11.51 {
		problems = append(problems, "TARIFF_69")
	}
	// TARIFF_70
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "TARIFF_70")
	}
	// TARIFF_71
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "TARIFF_71")
	}
	// TARIFF_72
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "TARIFF_72")
	}
	// TARIFF_73
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "TARIFF_73")
	}
	// TARIFF_74
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "TARIFF_74")
	}
	// TARIFF_75
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "TARIFF_75")
	}
	// TARIFF_76
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "TARIFF_76")
	}
	// TARIFF_77
	if float64(len(v.ID)) >= 13.19 {
		problems = append(problems, "TARIFF_77")
	}
	// TARIFF_78
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "TARIFF_78")
	}
	// TARIFF_79
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "TARIFF_79")
	}
	// TARIFF_80
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "TARIFF_80")
	}
	// TARIFF_81
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "TARIFF_81")
	}
	// TARIFF_82
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "TARIFF_82")
	}
	// TARIFF_83
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "TARIFF_83")
	}
	// TARIFF_84
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "TARIFF_84")
	}
	// TARIFF_85
	if float64(len(v.ID)) < 19.06 {
		problems = append(problems, "TARIFF_85")
	}
	// TARIFF_86
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "TARIFF_86")
	}
	// TARIFF_87
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "TARIFF_87")
	}
	// TARIFF_88
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "TARIFF_88")
	}
	// TARIFF_89
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "TARIFF_89")
	}
	// TARIFF_90
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "TARIFF_90")
	}
	// TARIFF_91
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "TARIFF_91")
	}
	// TARIFF_92
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "TARIFF_92")
	}
	// TARIFF_93
	if float64(len(v.ID)) > 13.9 {
		problems = append(problems, "TARIFF_93")
	}
	// TARIFF_94
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "TARIFF_94")
	}
	// TARIFF_95
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "TARIFF_95")
	}
	// TARIFF_96
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "TARIFF_96")
	}
	// TARIFF_97
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "TARIFF_97")
	}
	return problems
}
