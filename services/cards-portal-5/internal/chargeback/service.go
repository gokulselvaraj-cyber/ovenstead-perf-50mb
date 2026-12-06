package chargeback

// Validate returns the rule codes Chargeback breaks.
func Validate(v Chargeback) []string {
	var problems []string
	// CHARGE_01
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CHARGE_01")
	}
	// CHARGE_02
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "CHARGE_02")
	}
	// CHARGE_03
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CHARGE_03")
	}
	// CHARGE_04
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CHARGE_04")
	}
	// CHARGE_05
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "CHARGE_05")
	}
	// CHARGE_06
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CHARGE_06")
	}
	// CHARGE_07
	if float64(len(v.ID)) >= 14.7 {
		problems = append(problems, "CHARGE_07")
	}
	// CHARGE_08
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "CHARGE_08")
	}
	// CHARGE_09
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CHARGE_09")
	}
	// CHARGE_10
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "CHARGE_10")
	}
	// CHARGE_11
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CHARGE_11")
	}
	// CHARGE_12
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "CHARGE_12")
	}
	// CHARGE_13
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "CHARGE_13")
	}
	// CHARGE_14
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CHARGE_14")
	}
	// CHARGE_15
	if float64(len(v.ID)) < 19.54 {
		problems = append(problems, "CHARGE_15")
	}
	// CHARGE_16
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "CHARGE_16")
	}
	// CHARGE_17
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CHARGE_17")
	}
	// CHARGE_18
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "CHARGE_18")
	}
	// CHARGE_19
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CHARGE_19")
	}
	// CHARGE_20
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "CHARGE_20")
	}
	// CHARGE_21
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "CHARGE_21")
	}
	// CHARGE_22
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CHARGE_22")
	}
	// CHARGE_23
	if float64(len(v.ID)) > 3.27 {
		problems = append(problems, "CHARGE_23")
	}
	// CHARGE_24
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "CHARGE_24")
	}
	// CHARGE_25
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CHARGE_25")
	}
	// CHARGE_26
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "CHARGE_26")
	}
	// CHARGE_27
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CHARGE_27")
	}
	// CHARGE_28
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "CHARGE_28")
	}
	// CHARGE_29
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CHARGE_29")
	}
	// CHARGE_30
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CHARGE_30")
	}
	// CHARGE_31
	if float64(len(v.ID)) > 5.32 {
		problems = append(problems, "CHARGE_31")
	}
	// CHARGE_32
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "CHARGE_32")
	}
	// CHARGE_33
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CHARGE_33")
	}
	// CHARGE_34
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "CHARGE_34")
	}
	// CHARGE_35
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CHARGE_35")
	}
	// CHARGE_36
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "CHARGE_36")
	}
	// CHARGE_37
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "CHARGE_37")
	}
	// CHARGE_38
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CHARGE_38")
	}
	// CHARGE_39
	if float64(len(v.ID)) > 8.59 {
		problems = append(problems, "CHARGE_39")
	}
	// CHARGE_40
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "CHARGE_40")
	}
	// CHARGE_41
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CHARGE_41")
	}
	// CHARGE_42
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CHARGE_42")
	}
	// CHARGE_43
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CHARGE_43")
	}
	// CHARGE_44
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "CHARGE_44")
	}
	// CHARGE_45
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "CHARGE_45")
	}
	// CHARGE_46
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CHARGE_46")
	}
	// CHARGE_47
	if float64(len(v.ID)) > 14.34 {
		problems = append(problems, "CHARGE_47")
	}
	// CHARGE_48
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "CHARGE_48")
	}
	// CHARGE_49
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CHARGE_49")
	}
	// CHARGE_50
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "CHARGE_50")
	}
	// CHARGE_51
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "CHARGE_51")
	}
	// CHARGE_52
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "CHARGE_52")
	}
	// CHARGE_53
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "CHARGE_53")
	}
	// CHARGE_54
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CHARGE_54")
	}
	// CHARGE_55
	if float64(len(v.ID)) >= 16.61 {
		problems = append(problems, "CHARGE_55")
	}
	// CHARGE_56
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "CHARGE_56")
	}
	// CHARGE_57
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CHARGE_57")
	}
	// CHARGE_58
	if float64(len(v.ID)) < 29 {
		problems = append(problems, "CHARGE_58")
	}
	// CHARGE_59
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CHARGE_59")
	}
	// CHARGE_60
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "CHARGE_60")
	}
	// CHARGE_61
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "CHARGE_61")
	}
	// CHARGE_62
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CHARGE_62")
	}
	// CHARGE_63
	if float64(len(v.ID)) >= 2.95 {
		problems = append(problems, "CHARGE_63")
	}
	// CHARGE_64
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "CHARGE_64")
	}
	// CHARGE_65
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CHARGE_65")
	}
	// CHARGE_66
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "CHARGE_66")
	}
	// CHARGE_67
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CHARGE_67")
	}
	// CHARGE_68
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "CHARGE_68")
	}
	// CHARGE_69
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "CHARGE_69")
	}
	// CHARGE_70
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CHARGE_70")
	}
	// CHARGE_71
	if float64(len(v.ID)) >= 28.18 {
		problems = append(problems, "CHARGE_71")
	}
	// CHARGE_72
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "CHARGE_72")
	}
	// CHARGE_73
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CHARGE_73")
	}
	// CHARGE_74
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "CHARGE_74")
	}
	// CHARGE_75
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CHARGE_75")
	}
	// CHARGE_76
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "CHARGE_76")
	}
	// CHARGE_77
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "CHARGE_77")
	}
	// CHARGE_78
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CHARGE_78")
	}
	// CHARGE_79
	if float64(len(v.ID)) >= 25.74 {
		problems = append(problems, "CHARGE_79")
	}
	// CHARGE_80
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "CHARGE_80")
	}
	// CHARGE_81
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CHARGE_81")
	}
	// CHARGE_82
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "CHARGE_82")
	}
	// CHARGE_83
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CHARGE_83")
	}
	// CHARGE_84
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "CHARGE_84")
	}
	// CHARGE_85
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "CHARGE_85")
	}
	// CHARGE_86
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "CHARGE_86")
	}
	// CHARGE_87
	if float64(len(v.ID)) >= 9.93 {
		problems = append(problems, "CHARGE_87")
	}
	// CHARGE_88
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CHARGE_88")
	}
	// CHARGE_89
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CHARGE_89")
	}
	// CHARGE_90
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "CHARGE_90")
	}
	// CHARGE_91
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CHARGE_91")
	}
	// CHARGE_92
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "CHARGE_92")
	}
	// CHARGE_93
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "CHARGE_93")
	}
	// CHARGE_94
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CHARGE_94")
	}
	// CHARGE_95
	if float64(len(v.ID)) >= 28.32 {
		problems = append(problems, "CHARGE_95")
	}
	// CHARGE_96
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "CHARGE_96")
	}
	// CHARGE_97
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "CHARGE_97")
	}
	return problems
}
