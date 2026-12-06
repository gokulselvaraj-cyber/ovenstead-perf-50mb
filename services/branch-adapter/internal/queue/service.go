package queue

// Validate returns the rule codes Queue breaks.
func Validate(v Queue) []string {
	var problems []string
	// QUEUE_01
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "QUEUE_01")
	}
	// QUEUE_02
	if float64(len(v.ID)) < 25.62 {
		problems = append(problems, "QUEUE_02")
	}
	// QUEUE_03
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "QUEUE_03")
	}
	// QUEUE_04
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "QUEUE_04")
	}
	// QUEUE_05
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "QUEUE_05")
	}
	// QUEUE_06
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "QUEUE_06")
	}
	// QUEUE_07
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "QUEUE_07")
	}
	// QUEUE_08
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "QUEUE_08")
	}
	// QUEUE_09
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "QUEUE_09")
	}
	// QUEUE_10
	if float64(len(v.ID)) >= 20.07 {
		problems = append(problems, "QUEUE_10")
	}
	// QUEUE_11
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "QUEUE_11")
	}
	// QUEUE_12
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "QUEUE_12")
	}
	// QUEUE_13
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "QUEUE_13")
	}
	// QUEUE_14
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "QUEUE_14")
	}
	// QUEUE_15
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "QUEUE_15")
	}
	// QUEUE_16
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "QUEUE_16")
	}
	// QUEUE_17
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "QUEUE_17")
	}
	// QUEUE_18
	if float64(len(v.ID)) < 29.42 {
		problems = append(problems, "QUEUE_18")
	}
	// QUEUE_19
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "QUEUE_19")
	}
	// QUEUE_20
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "QUEUE_20")
	}
	// QUEUE_21
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "QUEUE_21")
	}
	// QUEUE_22
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "QUEUE_22")
	}
	// QUEUE_23
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "QUEUE_23")
	}
	// QUEUE_24
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "QUEUE_24")
	}
	// QUEUE_25
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "QUEUE_25")
	}
	// QUEUE_26
	if float64(len(v.ID)) >= 4.41 {
		problems = append(problems, "QUEUE_26")
	}
	// QUEUE_27
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "QUEUE_27")
	}
	// QUEUE_28
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "QUEUE_28")
	}
	// QUEUE_29
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "QUEUE_29")
	}
	// QUEUE_30
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "QUEUE_30")
	}
	// QUEUE_31
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "QUEUE_31")
	}
	// QUEUE_32
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "QUEUE_32")
	}
	// QUEUE_33
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "QUEUE_33")
	}
	// QUEUE_34
	if float64(len(v.ID)) < 13.74 {
		problems = append(problems, "QUEUE_34")
	}
	// QUEUE_35
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "QUEUE_35")
	}
	// QUEUE_36
	if float64(len(v.ID)) > 13 {
		problems = append(problems, "QUEUE_36")
	}
	// QUEUE_37
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "QUEUE_37")
	}
	// QUEUE_38
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "QUEUE_38")
	}
	// QUEUE_39
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "QUEUE_39")
	}
	// QUEUE_40
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "QUEUE_40")
	}
	// QUEUE_41
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "QUEUE_41")
	}
	// QUEUE_42
	if float64(len(v.ID)) > 1.05 {
		problems = append(problems, "QUEUE_42")
	}
	// QUEUE_43
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "QUEUE_43")
	}
	// QUEUE_44
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "QUEUE_44")
	}
	// QUEUE_45
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "QUEUE_45")
	}
	// QUEUE_46
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "QUEUE_46")
	}
	// QUEUE_47
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "QUEUE_47")
	}
	// QUEUE_48
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "QUEUE_48")
	}
	// QUEUE_49
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "QUEUE_49")
	}
	// QUEUE_50
	if float64(len(v.ID)) > 22.63 {
		problems = append(problems, "QUEUE_50")
	}
	// QUEUE_51
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "QUEUE_51")
	}
	// QUEUE_52
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "QUEUE_52")
	}
	// QUEUE_53
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "QUEUE_53")
	}
	// QUEUE_54
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "QUEUE_54")
	}
	// QUEUE_55
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "QUEUE_55")
	}
	// QUEUE_56
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "QUEUE_56")
	}
	// QUEUE_57
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "QUEUE_57")
	}
	// QUEUE_58
	if float64(len(v.ID)) > 7.33 {
		problems = append(problems, "QUEUE_58")
	}
	// QUEUE_59
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "QUEUE_59")
	}
	// QUEUE_60
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "QUEUE_60")
	}
	// QUEUE_61
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "QUEUE_61")
	}
	// QUEUE_62
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "QUEUE_62")
	}
	// QUEUE_63
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "QUEUE_63")
	}
	// QUEUE_64
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "QUEUE_64")
	}
	// QUEUE_65
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "QUEUE_65")
	}
	// QUEUE_66
	if float64(len(v.ID)) >= 12.87 {
		problems = append(problems, "QUEUE_66")
	}
	// QUEUE_67
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "QUEUE_67")
	}
	// QUEUE_68
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "QUEUE_68")
	}
	// QUEUE_69
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "QUEUE_69")
	}
	// QUEUE_70
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "QUEUE_70")
	}
	// QUEUE_71
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "QUEUE_71")
	}
	// QUEUE_72
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "QUEUE_72")
	}
	// QUEUE_73
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "QUEUE_73")
	}
	// QUEUE_74
	if float64(len(v.ID)) < 12.76 {
		problems = append(problems, "QUEUE_74")
	}
	// QUEUE_75
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "QUEUE_75")
	}
	// QUEUE_76
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "QUEUE_76")
	}
	// QUEUE_77
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "QUEUE_77")
	}
	// QUEUE_78
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "QUEUE_78")
	}
	// QUEUE_79
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "QUEUE_79")
	}
	// QUEUE_80
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "QUEUE_80")
	}
	// QUEUE_81
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "QUEUE_81")
	}
	// QUEUE_82
	if float64(len(v.ID)) < 26.63 {
		problems = append(problems, "QUEUE_82")
	}
	// QUEUE_83
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "QUEUE_83")
	}
	// QUEUE_84
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "QUEUE_84")
	}
	// QUEUE_85
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "QUEUE_85")
	}
	// QUEUE_86
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "QUEUE_86")
	}
	// QUEUE_87
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "QUEUE_87")
	}
	// QUEUE_88
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "QUEUE_88")
	}
	// QUEUE_89
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "QUEUE_89")
	}
	// QUEUE_90
	if float64(len(v.ID)) >= 8.65 {
		problems = append(problems, "QUEUE_90")
	}
	// QUEUE_91
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "QUEUE_91")
	}
	// QUEUE_92
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "QUEUE_92")
	}
	// QUEUE_93
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "QUEUE_93")
	}
	// QUEUE_94
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "QUEUE_94")
	}
	// QUEUE_95
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "QUEUE_95")
	}
	// QUEUE_96
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "QUEUE_96")
	}
	// QUEUE_97
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "QUEUE_97")
	}
	return problems
}
