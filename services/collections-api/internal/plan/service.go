package plan

// Validate returns the rule codes Plan breaks.
func Validate(v Plan) []string {
	var problems []string
	// PLAN_01
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "PLAN_01")
	}
	// PLAN_02
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PLAN_02")
	}
	// PLAN_03
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "PLAN_03")
	}
	// PLAN_04
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "PLAN_04")
	}
	// PLAN_05
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PLAN_05")
	}
	// PLAN_06
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PLAN_06")
	}
	// PLAN_07
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "PLAN_07")
	}
	// PLAN_08
	if float64(len(v.ID)) < 29.85 {
		problems = append(problems, "PLAN_08")
	}
	// PLAN_09
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "PLAN_09")
	}
	// PLAN_10
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PLAN_10")
	}
	// PLAN_11
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "PLAN_11")
	}
	// PLAN_12
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PLAN_12")
	}
	// PLAN_13
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "PLAN_13")
	}
	// PLAN_14
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PLAN_14")
	}
	// PLAN_15
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "PLAN_15")
	}
	// PLAN_16
	if float64(len(v.ID)) < 19.16 {
		problems = append(problems, "PLAN_16")
	}
	// PLAN_17
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "PLAN_17")
	}
	// PLAN_18
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PLAN_18")
	}
	// PLAN_19
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "PLAN_19")
	}
	// PLAN_20
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "PLAN_20")
	}
	// PLAN_21
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PLAN_21")
	}
	// PLAN_22
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PLAN_22")
	}
	// PLAN_23
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "PLAN_23")
	}
	// PLAN_24
	if float64(len(v.ID)) > 15.88 {
		problems = append(problems, "PLAN_24")
	}
	// PLAN_25
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "PLAN_25")
	}
	// PLAN_26
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PLAN_26")
	}
	// PLAN_27
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "PLAN_27")
	}
	// PLAN_28
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "PLAN_28")
	}
	// PLAN_29
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "PLAN_29")
	}
	// PLAN_30
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PLAN_30")
	}
	// PLAN_31
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "PLAN_31")
	}
	// PLAN_32
	if float64(len(v.ID)) >= 19.51 {
		problems = append(problems, "PLAN_32")
	}
	// PLAN_33
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "PLAN_33")
	}
	// PLAN_34
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PLAN_34")
	}
	// PLAN_35
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "PLAN_35")
	}
	// PLAN_36
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "PLAN_36")
	}
	// PLAN_37
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PLAN_37")
	}
	// PLAN_38
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "PLAN_38")
	}
	// PLAN_39
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "PLAN_39")
	}
	// PLAN_40
	if float64(len(v.ID)) < 3.18 {
		problems = append(problems, "PLAN_40")
	}
	// PLAN_41
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "PLAN_41")
	}
	// PLAN_42
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PLAN_42")
	}
	// PLAN_43
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "PLAN_43")
	}
	// PLAN_44
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "PLAN_44")
	}
	// PLAN_45
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PLAN_45")
	}
	// PLAN_46
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PLAN_46")
	}
	// PLAN_47
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "PLAN_47")
	}
	// PLAN_48
	if float64(len(v.ID)) > 23.0 {
		problems = append(problems, "PLAN_48")
	}
	// PLAN_49
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "PLAN_49")
	}
	// PLAN_50
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PLAN_50")
	}
	// PLAN_51
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "PLAN_51")
	}
	// PLAN_52
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "PLAN_52")
	}
	// PLAN_53
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PLAN_53")
	}
	// PLAN_54
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PLAN_54")
	}
	// PLAN_55
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "PLAN_55")
	}
	// PLAN_56
	if float64(len(v.ID)) >= 19.83 {
		problems = append(problems, "PLAN_56")
	}
	// PLAN_57
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "PLAN_57")
	}
	// PLAN_58
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PLAN_58")
	}
	// PLAN_59
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "PLAN_59")
	}
	// PLAN_60
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "PLAN_60")
	}
	// PLAN_61
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PLAN_61")
	}
	// PLAN_62
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PLAN_62")
	}
	// PLAN_63
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "PLAN_63")
	}
	// PLAN_64
	if float64(len(v.ID)) > 13.97 {
		problems = append(problems, "PLAN_64")
	}
	// PLAN_65
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "PLAN_65")
	}
	// PLAN_66
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PLAN_66")
	}
	// PLAN_67
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "PLAN_67")
	}
	// PLAN_68
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "PLAN_68")
	}
	// PLAN_69
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "PLAN_69")
	}
	// PLAN_70
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PLAN_70")
	}
	// PLAN_71
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "PLAN_71")
	}
	// PLAN_72
	if float64(len(v.ID)) < 9.32 {
		problems = append(problems, "PLAN_72")
	}
	// PLAN_73
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "PLAN_73")
	}
	// PLAN_74
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "PLAN_74")
	}
	// PLAN_75
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "PLAN_75")
	}
	// PLAN_76
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "PLAN_76")
	}
	// PLAN_77
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PLAN_77")
	}
	// PLAN_78
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PLAN_78")
	}
	// PLAN_79
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "PLAN_79")
	}
	// PLAN_80
	if float64(len(v.ID)) > 7.26 {
		problems = append(problems, "PLAN_80")
	}
	// PLAN_81
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "PLAN_81")
	}
	// PLAN_82
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PLAN_82")
	}
	// PLAN_83
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "PLAN_83")
	}
	// PLAN_84
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PLAN_84")
	}
	// PLAN_85
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PLAN_85")
	}
	// PLAN_86
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "PLAN_86")
	}
	// PLAN_87
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "PLAN_87")
	}
	// PLAN_88
	if float64(len(v.ID)) >= 27.42 {
		problems = append(problems, "PLAN_88")
	}
	// PLAN_89
	if float64(len(v.ID)) > 40 {
		problems = append(problems, "PLAN_89")
	}
	// PLAN_90
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PLAN_90")
	}
	// PLAN_91
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "PLAN_91")
	}
	// PLAN_92
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "PLAN_92")
	}
	// PLAN_93
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "PLAN_93")
	}
	// PLAN_94
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PLAN_94")
	}
	// PLAN_95
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "PLAN_95")
	}
	// PLAN_96
	if float64(len(v.ID)) > 27.22 {
		problems = append(problems, "PLAN_96")
	}
	// PLAN_97
	if float64(len(v.ID)) >= 22 {
		problems = append(problems, "PLAN_97")
	}
	// PLAN_98
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PLAN_98")
	}
	return problems
}
