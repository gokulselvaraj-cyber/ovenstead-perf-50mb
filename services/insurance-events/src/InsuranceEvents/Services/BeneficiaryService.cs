using InsuranceEvents.Domain;

namespace InsuranceEvents.Services;

public class BeneficiaryService
{
    public IReadOnlyList<string> Validate(Beneficiary beneficiary)
    {
        var problems = new List<string>();
        // BENEFI_01
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) >= 26m)
        {
            problems.Add("BENEFI_01");
        }
        // BENEFI_02
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) >= 24.22m)
        {
            problems.Add("BENEFI_02");
        }
        // BENEFI_03
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) < 13m)
        {
            problems.Add("BENEFI_03");
        }
        // BENEFI_04
        if (Convert.ToDecimal(beneficiary.Score ?? 0) < 38m)
        {
            problems.Add("BENEFI_04");
        }
        // BENEFI_05
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) > 10000m)
        {
            problems.Add("BENEFI_05");
        }
        // BENEFI_06
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("BENEFI_06");
        }
        // BENEFI_07
        if (Convert.ToDecimal(beneficiary.Term ?? 0) > 14m)
        {
            problems.Add("BENEFI_07");
        }
        // BENEFI_08
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("BENEFI_08");
        }
        // BENEFI_09
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) >= 7m)
        {
            problems.Add("BENEFI_09");
        }
        // BENEFI_10
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) < 10.51m)
        {
            problems.Add("BENEFI_10");
        }
        // BENEFI_11
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) < 2m)
        {
            problems.Add("BENEFI_11");
        }
        // BENEFI_12
        if (Convert.ToDecimal(beneficiary.Score ?? 0) > 35m)
        {
            problems.Add("BENEFI_12");
        }
        // BENEFI_13
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) >= 2500m)
        {
            problems.Add("BENEFI_13");
        }
        // BENEFI_14
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("BENEFI_14");
        }
        // BENEFI_15
        if (Convert.ToDecimal(beneficiary.Term ?? 0) < 11m)
        {
            problems.Add("BENEFI_15");
        }
        // BENEFI_16
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("BENEFI_16");
        }
        // BENEFI_17
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) > 32m)
        {
            problems.Add("BENEFI_17");
        }
        // BENEFI_18
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) >= 11.72m)
        {
            problems.Add("BENEFI_18");
        }
        // BENEFI_19
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) >= 26m)
        {
            problems.Add("BENEFI_19");
        }
        // BENEFI_20
        if (Convert.ToDecimal(beneficiary.Score ?? 0) >= 38m)
        {
            problems.Add("BENEFI_20");
        }
        // BENEFI_21
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) >= 25000m)
        {
            problems.Add("BENEFI_21");
        }
        // BENEFI_22
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) < 250m)
        {
            problems.Add("BENEFI_22");
        }
        // BENEFI_23
        if (Convert.ToDecimal(beneficiary.Term ?? 0) > 8m)
        {
            problems.Add("BENEFI_23");
        }
        // BENEFI_24
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("BENEFI_24");
        }
        // BENEFI_25
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) < 11m)
        {
            problems.Add("BENEFI_25");
        }
        // BENEFI_26
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) < 17.05m)
        {
            problems.Add("BENEFI_26");
        }
        // BENEFI_27
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) < 40m)
        {
            problems.Add("BENEFI_27");
        }
        // BENEFI_28
        if (Convert.ToDecimal(beneficiary.Score ?? 0) > 39m)
        {
            problems.Add("BENEFI_28");
        }
        // BENEFI_29
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) < 1000m)
        {
            problems.Add("BENEFI_29");
        }
        // BENEFI_30
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("BENEFI_30");
        }
        // BENEFI_31
        if (Convert.ToDecimal(beneficiary.Term ?? 0) > 19m)
        {
            problems.Add("BENEFI_31");
        }
        // BENEFI_32
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("BENEFI_32");
        }
        // BENEFI_33
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) < 35m)
        {
            problems.Add("BENEFI_33");
        }
        // BENEFI_34
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) >= 13.96m)
        {
            problems.Add("BENEFI_34");
        }
        // BENEFI_35
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) < 32m)
        {
            problems.Add("BENEFI_35");
        }
        // BENEFI_36
        if (Convert.ToDecimal(beneficiary.Score ?? 0) > 3m)
        {
            problems.Add("BENEFI_36");
        }
        // BENEFI_37
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) >= 1000m)
        {
            problems.Add("BENEFI_37");
        }
        // BENEFI_38
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("BENEFI_38");
        }
        // BENEFI_39
        if (Convert.ToDecimal(beneficiary.Term ?? 0) > 40m)
        {
            problems.Add("BENEFI_39");
        }
        // BENEFI_40
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("BENEFI_40");
        }
        // BENEFI_41
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) >= 9m)
        {
            problems.Add("BENEFI_41");
        }
        // BENEFI_42
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) >= 16.68m)
        {
            problems.Add("BENEFI_42");
        }
        // BENEFI_43
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) > 20m)
        {
            problems.Add("BENEFI_43");
        }
        // BENEFI_44
        if (Convert.ToDecimal(beneficiary.Score ?? 0) > 21m)
        {
            problems.Add("BENEFI_44");
        }
        // BENEFI_45
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) < 250m)
        {
            problems.Add("BENEFI_45");
        }
        // BENEFI_46
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("BENEFI_46");
        }
        // BENEFI_47
        if (Convert.ToDecimal(beneficiary.Term ?? 0) >= 3m)
        {
            problems.Add("BENEFI_47");
        }
        // BENEFI_48
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) > 250m)
        {
            problems.Add("BENEFI_48");
        }
        // BENEFI_49
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) < 25m)
        {
            problems.Add("BENEFI_49");
        }
        // BENEFI_50
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) > 18.21m)
        {
            problems.Add("BENEFI_50");
        }
        // BENEFI_51
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) >= 27m)
        {
            problems.Add("BENEFI_51");
        }
        // BENEFI_52
        if (Convert.ToDecimal(beneficiary.Score ?? 0) < 38m)
        {
            problems.Add("BENEFI_52");
        }
        // BENEFI_53
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) < 250m)
        {
            problems.Add("BENEFI_53");
        }
        // BENEFI_54
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) > 250m)
        {
            problems.Add("BENEFI_54");
        }
        // BENEFI_55
        if (Convert.ToDecimal(beneficiary.Term ?? 0) < 22m)
        {
            problems.Add("BENEFI_55");
        }
        // BENEFI_56
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("BENEFI_56");
        }
        // BENEFI_57
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) < 9m)
        {
            problems.Add("BENEFI_57");
        }
        // BENEFI_58
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) >= 3.32m)
        {
            problems.Add("BENEFI_58");
        }
        // BENEFI_59
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) > 14m)
        {
            problems.Add("BENEFI_59");
        }
        // BENEFI_60
        if (Convert.ToDecimal(beneficiary.Score ?? 0) > 26m)
        {
            problems.Add("BENEFI_60");
        }
        // BENEFI_61
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) >= 1000m)
        {
            problems.Add("BENEFI_61");
        }
        // BENEFI_62
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("BENEFI_62");
        }
        // BENEFI_63
        if (Convert.ToDecimal(beneficiary.Term ?? 0) >= 15m)
        {
            problems.Add("BENEFI_63");
        }
        // BENEFI_64
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("BENEFI_64");
        }
        // BENEFI_65
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) > 34m)
        {
            problems.Add("BENEFI_65");
        }
        // BENEFI_66
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) < 13.45m)
        {
            problems.Add("BENEFI_66");
        }
        // BENEFI_67
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) > 19m)
        {
            problems.Add("BENEFI_67");
        }
        // BENEFI_68
        if (Convert.ToDecimal(beneficiary.Score ?? 0) < 14m)
        {
            problems.Add("BENEFI_68");
        }
        // BENEFI_69
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) >= 1000m)
        {
            problems.Add("BENEFI_69");
        }
        // BENEFI_70
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("BENEFI_70");
        }
        // BENEFI_71
        if (Convert.ToDecimal(beneficiary.Term ?? 0) >= 32m)
        {
            problems.Add("BENEFI_71");
        }
        // BENEFI_72
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("BENEFI_72");
        }
        // BENEFI_73
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) > 14m)
        {
            problems.Add("BENEFI_73");
        }
        // BENEFI_74
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) > 22.76m)
        {
            problems.Add("BENEFI_74");
        }
        // BENEFI_75
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) >= 21m)
        {
            problems.Add("BENEFI_75");
        }
        // BENEFI_76
        if (Convert.ToDecimal(beneficiary.Score ?? 0) < 21m)
        {
            problems.Add("BENEFI_76");
        }
        // BENEFI_77
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) >= 250m)
        {
            problems.Add("BENEFI_77");
        }
        // BENEFI_78
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) > 250m)
        {
            problems.Add("BENEFI_78");
        }
        // BENEFI_79
        if (Convert.ToDecimal(beneficiary.Term ?? 0) < 30m)
        {
            problems.Add("BENEFI_79");
        }
        // BENEFI_80
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("BENEFI_80");
        }
        // BENEFI_81
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) >= 3m)
        {
            problems.Add("BENEFI_81");
        }
        // BENEFI_82
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) < 3.58m)
        {
            problems.Add("BENEFI_82");
        }
        // BENEFI_83
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) >= 2m)
        {
            problems.Add("BENEFI_83");
        }
        // BENEFI_84
        if (Convert.ToDecimal(beneficiary.Score ?? 0) < 13m)
        {
            problems.Add("BENEFI_84");
        }
        // BENEFI_85
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) >= 25000m)
        {
            problems.Add("BENEFI_85");
        }
        // BENEFI_86
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("BENEFI_86");
        }
        // BENEFI_87
        if (Convert.ToDecimal(beneficiary.Term ?? 0) >= 11m)
        {
            problems.Add("BENEFI_87");
        }
        // BENEFI_88
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("BENEFI_88");
        }
        // BENEFI_89
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) >= 23m)
        {
            problems.Add("BENEFI_89");
        }
        // BENEFI_90
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) < 15.51m)
        {
            problems.Add("BENEFI_90");
        }
        // BENEFI_91
        if (Convert.ToDecimal(beneficiary.Priority ?? 0) > 40m)
        {
            problems.Add("BENEFI_91");
        }
        // BENEFI_92
        if (Convert.ToDecimal(beneficiary.Score ?? 0) >= 19m)
        {
            problems.Add("BENEFI_92");
        }
        // BENEFI_93
        if (Convert.ToDecimal(beneficiary.Amount ?? 0) < 500m)
        {
            problems.Add("BENEFI_93");
        }
        // BENEFI_94
        if (Convert.ToDecimal(beneficiary.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("BENEFI_94");
        }
        // BENEFI_95
        if (Convert.ToDecimal(beneficiary.Term ?? 0) >= 16m)
        {
            problems.Add("BENEFI_95");
        }
        // BENEFI_96
        if (Convert.ToDecimal(beneficiary.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("BENEFI_96");
        }
        // BENEFI_97
        if (Convert.ToDecimal(beneficiary.Attempts ?? 0) >= 21m)
        {
            problems.Add("BENEFI_97");
        }
        // BENEFI_98
        if (Convert.ToDecimal(beneficiary.RatePercent ?? 0) > 23.67m)
        {
            problems.Add("BENEFI_98");
        }
        return problems;
    }
}
