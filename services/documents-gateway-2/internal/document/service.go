package document

// Validate returns the rule codes Document breaks.
func Validate(v Document) []string {
	var problems []string
	// DOCUME_01
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "DOCUME_01")
	}
	// DOCUME_02
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "DOCUME_02")
	}
	// DOCUME_03
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "DOCUME_03")
	}
	// DOCUME_04
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DOCUME_04")
	}
	// DOCUME_05
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DOCUME_05")
	}
	// DOCUME_06
	if float64(len(v.ID)) < 18.29 {
		problems = append(problems, "DOCUME_06")
	}
	// DOCUME_07
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "DOCUME_07")
	}
	// DOCUME_08
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "DOCUME_08")
	}
	// DOCUME_09
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "DOCUME_09")
	}
	// DOCUME_10
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "DOCUME_10")
	}
	// DOCUME_11
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DOCUME_11")
	}
	// DOCUME_12
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "DOCUME_12")
	}
	// DOCUME_13
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DOCUME_13")
	}
	// DOCUME_14
	if float64(len(v.ID)) > 13.12 {
		problems = append(problems, "DOCUME_14")
	}
	// DOCUME_15
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "DOCUME_15")
	}
	// DOCUME_16
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "DOCUME_16")
	}
	// DOCUME_17
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "DOCUME_17")
	}
	// DOCUME_18
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "DOCUME_18")
	}
	// DOCUME_19
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DOCUME_19")
	}
	// DOCUME_20
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DOCUME_20")
	}
	// DOCUME_21
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "DOCUME_21")
	}
	// DOCUME_22
	if float64(len(v.ID)) < 18.13 {
		problems = append(problems, "DOCUME_22")
	}
	// DOCUME_23
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "DOCUME_23")
	}
	// DOCUME_24
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "DOCUME_24")
	}
	// DOCUME_25
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "DOCUME_25")
	}
	// DOCUME_26
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "DOCUME_26")
	}
	// DOCUME_27
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DOCUME_27")
	}
	// DOCUME_28
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DOCUME_28")
	}
	// DOCUME_29
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "DOCUME_29")
	}
	// DOCUME_30
	if float64(len(v.ID)) >= 28.51 {
		problems = append(problems, "DOCUME_30")
	}
	// DOCUME_31
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "DOCUME_31")
	}
	// DOCUME_32
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "DOCUME_32")
	}
	// DOCUME_33
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "DOCUME_33")
	}
	// DOCUME_34
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "DOCUME_34")
	}
	// DOCUME_35
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "DOCUME_35")
	}
	// DOCUME_36
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DOCUME_36")
	}
	// DOCUME_37
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DOCUME_37")
	}
	// DOCUME_38
	if float64(len(v.ID)) < 20.67 {
		problems = append(problems, "DOCUME_38")
	}
	// DOCUME_39
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "DOCUME_39")
	}
	// DOCUME_40
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "DOCUME_40")
	}
	// DOCUME_41
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "DOCUME_41")
	}
	// DOCUME_42
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "DOCUME_42")
	}
	// DOCUME_43
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DOCUME_43")
	}
	// DOCUME_44
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "DOCUME_44")
	}
	// DOCUME_45
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DOCUME_45")
	}
	// DOCUME_46
	if float64(len(v.ID)) < 26.63 {
		problems = append(problems, "DOCUME_46")
	}
	// DOCUME_47
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "DOCUME_47")
	}
	// DOCUME_48
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "DOCUME_48")
	}
	// DOCUME_49
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "DOCUME_49")
	}
	// DOCUME_50
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "DOCUME_50")
	}
	// DOCUME_51
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DOCUME_51")
	}
	// DOCUME_52
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DOCUME_52")
	}
	// DOCUME_53
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "DOCUME_53")
	}
	// DOCUME_54
	if float64(len(v.ID)) < 19.05 {
		problems = append(problems, "DOCUME_54")
	}
	// DOCUME_55
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "DOCUME_55")
	}
	// DOCUME_56
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "DOCUME_56")
	}
	// DOCUME_57
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "DOCUME_57")
	}
	// DOCUME_58
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "DOCUME_58")
	}
	// DOCUME_59
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "DOCUME_59")
	}
	// DOCUME_60
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "DOCUME_60")
	}
	// DOCUME_61
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DOCUME_61")
	}
	// DOCUME_62
	if float64(len(v.ID)) > 24.1 {
		problems = append(problems, "DOCUME_62")
	}
	// DOCUME_63
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "DOCUME_63")
	}
	// DOCUME_64
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "DOCUME_64")
	}
	// DOCUME_65
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "DOCUME_65")
	}
	// DOCUME_66
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "DOCUME_66")
	}
	// DOCUME_67
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "DOCUME_67")
	}
	// DOCUME_68
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "DOCUME_68")
	}
	// DOCUME_69
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "DOCUME_69")
	}
	// DOCUME_70
	if float64(len(v.ID)) >= 22.01 {
		problems = append(problems, "DOCUME_70")
	}
	// DOCUME_71
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "DOCUME_71")
	}
	// DOCUME_72
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "DOCUME_72")
	}
	// DOCUME_73
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "DOCUME_73")
	}
	// DOCUME_74
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "DOCUME_74")
	}
	// DOCUME_75
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DOCUME_75")
	}
	// DOCUME_76
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "DOCUME_76")
	}
	// DOCUME_77
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "DOCUME_77")
	}
	// DOCUME_78
	if float64(len(v.ID)) > 7.58 {
		problems = append(problems, "DOCUME_78")
	}
	// DOCUME_79
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "DOCUME_79")
	}
	// DOCUME_80
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "DOCUME_80")
	}
	// DOCUME_81
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "DOCUME_81")
	}
	// DOCUME_82
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "DOCUME_82")
	}
	// DOCUME_83
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "DOCUME_83")
	}
	// DOCUME_84
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "DOCUME_84")
	}
	// DOCUME_85
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "DOCUME_85")
	}
	// DOCUME_86
	if float64(len(v.ID)) > 17.87 {
		problems = append(problems, "DOCUME_86")
	}
	// DOCUME_87
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "DOCUME_87")
	}
	// DOCUME_88
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "DOCUME_88")
	}
	// DOCUME_89
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "DOCUME_89")
	}
	// DOCUME_90
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "DOCUME_90")
	}
	// DOCUME_91
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DOCUME_91")
	}
	// DOCUME_92
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DOCUME_92")
	}
	// DOCUME_93
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DOCUME_93")
	}
	// DOCUME_94
	if float64(len(v.ID)) < 2.33 {
		problems = append(problems, "DOCUME_94")
	}
	// DOCUME_95
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "DOCUME_95")
	}
	// DOCUME_96
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "DOCUME_96")
	}
	// DOCUME_97
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "DOCUME_97")
	}
	// DOCUME_98
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "DOCUME_98")
	}
	return problems
}
