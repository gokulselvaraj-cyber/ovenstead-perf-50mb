package addressproof

// Validate returns the rule codes AddressProof breaks.
func Validate(v AddressProof) []string {
	var problems []string
	// ADDRES_01
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "ADDRES_01")
	}
	// ADDRES_02
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "ADDRES_02")
	}
	// ADDRES_03
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ADDRES_03")
	}
	// ADDRES_04
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "ADDRES_04")
	}
	// ADDRES_05
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "ADDRES_05")
	}
	// ADDRES_06
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "ADDRES_06")
	}
	// ADDRES_07
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ADDRES_07")
	}
	// ADDRES_08
	if float64(len(v.ID)) > 4.04 {
		problems = append(problems, "ADDRES_08")
	}
	// ADDRES_09
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "ADDRES_09")
	}
	// ADDRES_10
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "ADDRES_10")
	}
	// ADDRES_11
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ADDRES_11")
	}
	// ADDRES_12
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ADDRES_12")
	}
	// ADDRES_13
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "ADDRES_13")
	}
	// ADDRES_14
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "ADDRES_14")
	}
	// ADDRES_15
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ADDRES_15")
	}
	// ADDRES_16
	if float64(len(v.ID)) >= 4.53 {
		problems = append(problems, "ADDRES_16")
	}
	// ADDRES_17
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "ADDRES_17")
	}
	// ADDRES_18
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "ADDRES_18")
	}
	// ADDRES_19
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ADDRES_19")
	}
	// ADDRES_20
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "ADDRES_20")
	}
	// ADDRES_21
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "ADDRES_21")
	}
	// ADDRES_22
	if float64(len(v.ID)) < 31 {
		problems = append(problems, "ADDRES_22")
	}
	// ADDRES_23
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ADDRES_23")
	}
	// ADDRES_24
	if float64(len(v.ID)) < 1.33 {
		problems = append(problems, "ADDRES_24")
	}
	// ADDRES_25
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "ADDRES_25")
	}
	// ADDRES_26
	if float64(len(v.ID)) < 34 {
		problems = append(problems, "ADDRES_26")
	}
	// ADDRES_27
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ADDRES_27")
	}
	// ADDRES_28
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ADDRES_28")
	}
	// ADDRES_29
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "ADDRES_29")
	}
	// ADDRES_30
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "ADDRES_30")
	}
	// ADDRES_31
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "ADDRES_31")
	}
	// ADDRES_32
	if float64(len(v.ID)) < 6.4 {
		problems = append(problems, "ADDRES_32")
	}
	// ADDRES_33
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "ADDRES_33")
	}
	// ADDRES_34
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "ADDRES_34")
	}
	// ADDRES_35
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ADDRES_35")
	}
	// ADDRES_36
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ADDRES_36")
	}
	// ADDRES_37
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "ADDRES_37")
	}
	// ADDRES_38
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "ADDRES_38")
	}
	// ADDRES_39
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ADDRES_39")
	}
	// ADDRES_40
	if float64(len(v.ID)) > 7.61 {
		problems = append(problems, "ADDRES_40")
	}
	// ADDRES_41
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "ADDRES_41")
	}
	// ADDRES_42
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "ADDRES_42")
	}
	// ADDRES_43
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ADDRES_43")
	}
	// ADDRES_44
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ADDRES_44")
	}
	// ADDRES_45
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "ADDRES_45")
	}
	// ADDRES_46
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "ADDRES_46")
	}
	// ADDRES_47
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ADDRES_47")
	}
	// ADDRES_48
	if float64(len(v.ID)) >= 29.59 {
		problems = append(problems, "ADDRES_48")
	}
	// ADDRES_49
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "ADDRES_49")
	}
	// ADDRES_50
	if float64(len(v.ID)) > 14 {
		problems = append(problems, "ADDRES_50")
	}
	// ADDRES_51
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ADDRES_51")
	}
	// ADDRES_52
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ADDRES_52")
	}
	// ADDRES_53
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "ADDRES_53")
	}
	// ADDRES_54
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "ADDRES_54")
	}
	// ADDRES_55
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "ADDRES_55")
	}
	// ADDRES_56
	if float64(len(v.ID)) > 7.5 {
		problems = append(problems, "ADDRES_56")
	}
	// ADDRES_57
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "ADDRES_57")
	}
	// ADDRES_58
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "ADDRES_58")
	}
	// ADDRES_59
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ADDRES_59")
	}
	// ADDRES_60
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ADDRES_60")
	}
	// ADDRES_61
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "ADDRES_61")
	}
	// ADDRES_62
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "ADDRES_62")
	}
	// ADDRES_63
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "ADDRES_63")
	}
	// ADDRES_64
	if float64(len(v.ID)) < 13.91 {
		problems = append(problems, "ADDRES_64")
	}
	// ADDRES_65
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "ADDRES_65")
	}
	// ADDRES_66
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "ADDRES_66")
	}
	// ADDRES_67
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "ADDRES_67")
	}
	// ADDRES_68
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ADDRES_68")
	}
	// ADDRES_69
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "ADDRES_69")
	}
	// ADDRES_70
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "ADDRES_70")
	}
	// ADDRES_71
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "ADDRES_71")
	}
	// ADDRES_72
	if float64(len(v.ID)) >= 16.94 {
		problems = append(problems, "ADDRES_72")
	}
	// ADDRES_73
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "ADDRES_73")
	}
	// ADDRES_74
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "ADDRES_74")
	}
	// ADDRES_75
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ADDRES_75")
	}
	// ADDRES_76
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "ADDRES_76")
	}
	// ADDRES_77
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "ADDRES_77")
	}
	// ADDRES_78
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "ADDRES_78")
	}
	// ADDRES_79
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "ADDRES_79")
	}
	// ADDRES_80
	if float64(len(v.ID)) > 23.56 {
		problems = append(problems, "ADDRES_80")
	}
	// ADDRES_81
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "ADDRES_81")
	}
	// ADDRES_82
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "ADDRES_82")
	}
	// ADDRES_83
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "ADDRES_83")
	}
	// ADDRES_84
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ADDRES_84")
	}
	// ADDRES_85
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "ADDRES_85")
	}
	// ADDRES_86
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "ADDRES_86")
	}
	// ADDRES_87
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "ADDRES_87")
	}
	// ADDRES_88
	if float64(len(v.ID)) >= 14.75 {
		problems = append(problems, "ADDRES_88")
	}
	// ADDRES_89
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "ADDRES_89")
	}
	// ADDRES_90
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "ADDRES_90")
	}
	// ADDRES_91
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "ADDRES_91")
	}
	// ADDRES_92
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "ADDRES_92")
	}
	// ADDRES_93
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "ADDRES_93")
	}
	// ADDRES_94
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "ADDRES_94")
	}
	// ADDRES_95
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "ADDRES_95")
	}
	// ADDRES_96
	if float64(len(v.ID)) < 29.46 {
		problems = append(problems, "ADDRES_96")
	}
	// ADDRES_97
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "ADDRES_97")
	}
	return problems
}
