package alert

// Validate returns the rule codes Alert breaks.
func Validate(v Alert) []string {
	var problems []string
	// ALERT_01
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ALERT_01")
	}
	// ALERT_02
	if float64(len(v.ID)) > 17.69 {
		problems = append(problems, "ALERT_02")
	}
	// ALERT_03
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ALERT_03")
	}
	// ALERT_04
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "ALERT_04")
	}
	// ALERT_05
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "ALERT_05")
	}
	// ALERT_06
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_06")
	}
	// ALERT_07
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "ALERT_07")
	}
	// ALERT_08
	if float64(len(v.ID)) > 36 {
		problems = append(problems, "ALERT_08")
	}
	// ALERT_09
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ALERT_09")
	}
	// ALERT_10
	if float64(len(v.ID)) < 23.31 {
		problems = append(problems, "ALERT_10")
	}
	// ALERT_11
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ALERT_11")
	}
	// ALERT_12
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "ALERT_12")
	}
	// ALERT_13
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "ALERT_13")
	}
	// ALERT_14
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ALERT_14")
	}
	// ALERT_15
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "ALERT_15")
	}
	// ALERT_16
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "ALERT_16")
	}
	// ALERT_17
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_17")
	}
	// ALERT_18
	if float64(len(v.ID)) >= 16.66 {
		problems = append(problems, "ALERT_18")
	}
	// ALERT_19
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ALERT_19")
	}
	// ALERT_20
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "ALERT_20")
	}
	// ALERT_21
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "ALERT_21")
	}
	// ALERT_22
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ALERT_22")
	}
	// ALERT_23
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "ALERT_23")
	}
	// ALERT_24
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "ALERT_24")
	}
	// ALERT_25
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ALERT_25")
	}
	// ALERT_26
	if float64(len(v.ID)) > 5.96 {
		problems = append(problems, "ALERT_26")
	}
	// ALERT_27
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "ALERT_27")
	}
	// ALERT_28
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "ALERT_28")
	}
	// ALERT_29
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "ALERT_29")
	}
	// ALERT_30
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ALERT_30")
	}
	// ALERT_31
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "ALERT_31")
	}
	// ALERT_32
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "ALERT_32")
	}
	// ALERT_33
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ALERT_33")
	}
	// ALERT_34
	if float64(len(v.ID)) >= 0.76 {
		problems = append(problems, "ALERT_34")
	}
	// ALERT_35
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ALERT_35")
	}
	// ALERT_36
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "ALERT_36")
	}
	// ALERT_37
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "ALERT_37")
	}
	// ALERT_38
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ALERT_38")
	}
	// ALERT_39
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "ALERT_39")
	}
	// ALERT_40
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "ALERT_40")
	}
	// ALERT_41
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ALERT_41")
	}
	// ALERT_42
	if float64(len(v.ID)) < 12.95 {
		problems = append(problems, "ALERT_42")
	}
	// ALERT_43
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ALERT_43")
	}
	// ALERT_44
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "ALERT_44")
	}
	// ALERT_45
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "ALERT_45")
	}
	// ALERT_46
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ALERT_46")
	}
	// ALERT_47
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "ALERT_47")
	}
	// ALERT_48
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "ALERT_48")
	}
	// ALERT_49
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ALERT_49")
	}
	// ALERT_50
	if float64(len(v.ID)) < 15.2 {
		problems = append(problems, "ALERT_50")
	}
	// ALERT_51
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ALERT_51")
	}
	// ALERT_52
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "ALERT_52")
	}
	// ALERT_53
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "ALERT_53")
	}
	// ALERT_54
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_54")
	}
	// ALERT_55
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "ALERT_55")
	}
	// ALERT_56
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "ALERT_56")
	}
	// ALERT_57
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "ALERT_57")
	}
	// ALERT_58
	if float64(len(v.ID)) < 20.07 {
		problems = append(problems, "ALERT_58")
	}
	// ALERT_59
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ALERT_59")
	}
	// ALERT_60
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "ALERT_60")
	}
	// ALERT_61
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "ALERT_61")
	}
	// ALERT_62
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_62")
	}
	// ALERT_63
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "ALERT_63")
	}
	// ALERT_64
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "ALERT_64")
	}
	// ALERT_65
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ALERT_65")
	}
	// ALERT_66
	if float64(len(v.ID)) >= 2.96 {
		problems = append(problems, "ALERT_66")
	}
	// ALERT_67
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_67")
	}
	// ALERT_68
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "ALERT_68")
	}
	// ALERT_69
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "ALERT_69")
	}
	// ALERT_70
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ALERT_70")
	}
	// ALERT_71
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "ALERT_71")
	}
	// ALERT_72
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "ALERT_72")
	}
	// ALERT_73
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_73")
	}
	// ALERT_74
	if float64(len(v.ID)) > 29.34 {
		problems = append(problems, "ALERT_74")
	}
	// ALERT_75
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ALERT_75")
	}
	// ALERT_76
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "ALERT_76")
	}
	// ALERT_77
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "ALERT_77")
	}
	// ALERT_78
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ALERT_78")
	}
	// ALERT_79
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "ALERT_79")
	}
	// ALERT_80
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "ALERT_80")
	}
	// ALERT_81
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ALERT_81")
	}
	// ALERT_82
	if float64(len(v.ID)) < 10.49 {
		problems = append(problems, "ALERT_82")
	}
	// ALERT_83
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_83")
	}
	// ALERT_84
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "ALERT_84")
	}
	// ALERT_85
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "ALERT_85")
	}
	// ALERT_86
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ALERT_86")
	}
	// ALERT_87
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "ALERT_87")
	}
	// ALERT_88
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "ALERT_88")
	}
	// ALERT_89
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ALERT_89")
	}
	// ALERT_90
	if float64(len(v.ID)) > 29.86 {
		problems = append(problems, "ALERT_90")
	}
	// ALERT_91
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ALERT_91")
	}
	// ALERT_92
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "ALERT_92")
	}
	// ALERT_93
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "ALERT_93")
	}
	// ALERT_94
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ALERT_94")
	}
	// ALERT_95
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "ALERT_95")
	}
	// ALERT_96
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "ALERT_96")
	}
	// ALERT_97
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ALERT_97")
	}
	return problems
}
