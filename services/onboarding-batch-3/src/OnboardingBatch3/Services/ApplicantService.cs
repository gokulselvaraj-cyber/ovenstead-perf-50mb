using OnboardingBatch3.Domain;

namespace OnboardingBatch3.Services;

public class ApplicantService
{
    public IReadOnlyList<string> Validate(Applicant applicant)
    {
        var problems = new List<string>();
        // APPLIC_01
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) < 27.16m)
        {
            problems.Add("APPLIC_01");
        }
        // APPLIC_02
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) < 250m)
        {
            problems.Add("APPLIC_02");
        }
        // APPLIC_03
        if (Convert.ToDecimal(applicant.Attempts ?? 0) > 7m)
        {
            problems.Add("APPLIC_03");
        }
        // APPLIC_04
        if (Convert.ToDecimal(applicant.Score ?? 0) < 36m)
        {
            problems.Add("APPLIC_04");
        }
        // APPLIC_05
        if (Convert.ToDecimal(applicant.Amount ?? 0) >= 10000m)
        {
            problems.Add("APPLIC_05");
        }
        // APPLIC_06
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("APPLIC_06");
        }
        // APPLIC_07
        if (Convert.ToDecimal(applicant.Term ?? 0) >= 26m)
        {
            problems.Add("APPLIC_07");
        }
        // APPLIC_08
        if (Convert.ToDecimal(applicant.Priority ?? 0) >= 25m)
        {
            problems.Add("APPLIC_08");
        }
        // APPLIC_09
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) > 27.17m)
        {
            problems.Add("APPLIC_09");
        }
        // APPLIC_10
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_10");
        }
        // APPLIC_11
        if (Convert.ToDecimal(applicant.Attempts ?? 0) < 4m)
        {
            problems.Add("APPLIC_11");
        }
        // APPLIC_12
        if (Convert.ToDecimal(applicant.Score ?? 0) > 15m)
        {
            problems.Add("APPLIC_12");
        }
        // APPLIC_13
        if (Convert.ToDecimal(applicant.Amount ?? 0) < 25000m)
        {
            problems.Add("APPLIC_13");
        }
        // APPLIC_14
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) > 250m)
        {
            problems.Add("APPLIC_14");
        }
        // APPLIC_15
        if (Convert.ToDecimal(applicant.Term ?? 0) > 16m)
        {
            problems.Add("APPLIC_15");
        }
        // APPLIC_16
        if (Convert.ToDecimal(applicant.Priority ?? 0) < 25m)
        {
            problems.Add("APPLIC_16");
        }
        // APPLIC_17
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) < 16.08m)
        {
            problems.Add("APPLIC_17");
        }
        // APPLIC_18
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_18");
        }
        // APPLIC_19
        if (Convert.ToDecimal(applicant.Attempts ?? 0) >= 27m)
        {
            problems.Add("APPLIC_19");
        }
        // APPLIC_20
        if (Convert.ToDecimal(applicant.Score ?? 0) < 34m)
        {
            problems.Add("APPLIC_20");
        }
        // APPLIC_21
        if (Convert.ToDecimal(applicant.Amount ?? 0) > 25000m)
        {
            problems.Add("APPLIC_21");
        }
        // APPLIC_22
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_22");
        }
        // APPLIC_23
        if (Convert.ToDecimal(applicant.Term ?? 0) >= 33m)
        {
            problems.Add("APPLIC_23");
        }
        // APPLIC_24
        if (Convert.ToDecimal(applicant.Priority ?? 0) < 11m)
        {
            problems.Add("APPLIC_24");
        }
        // APPLIC_25
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) > 9.67m)
        {
            problems.Add("APPLIC_25");
        }
        // APPLIC_26
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("APPLIC_26");
        }
        // APPLIC_27
        if (Convert.ToDecimal(applicant.Attempts ?? 0) < 22m)
        {
            problems.Add("APPLIC_27");
        }
        // APPLIC_28
        if (Convert.ToDecimal(applicant.Score ?? 0) >= 25m)
        {
            problems.Add("APPLIC_28");
        }
        // APPLIC_29
        if (Convert.ToDecimal(applicant.Amount ?? 0) > 5000m)
        {
            problems.Add("APPLIC_29");
        }
        // APPLIC_30
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_30");
        }
        // APPLIC_31
        if (Convert.ToDecimal(applicant.Term ?? 0) >= 28m)
        {
            problems.Add("APPLIC_31");
        }
        // APPLIC_32
        if (Convert.ToDecimal(applicant.Priority ?? 0) >= 33m)
        {
            problems.Add("APPLIC_32");
        }
        // APPLIC_33
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) < 19.29m)
        {
            problems.Add("APPLIC_33");
        }
        // APPLIC_34
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("APPLIC_34");
        }
        // APPLIC_35
        if (Convert.ToDecimal(applicant.Attempts ?? 0) > 27m)
        {
            problems.Add("APPLIC_35");
        }
        // APPLIC_36
        if (Convert.ToDecimal(applicant.Score ?? 0) >= 10m)
        {
            problems.Add("APPLIC_36");
        }
        // APPLIC_37
        if (Convert.ToDecimal(applicant.Amount ?? 0) > 10000m)
        {
            problems.Add("APPLIC_37");
        }
        // APPLIC_38
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("APPLIC_38");
        }
        // APPLIC_39
        if (Convert.ToDecimal(applicant.Term ?? 0) < 9m)
        {
            problems.Add("APPLIC_39");
        }
        // APPLIC_40
        if (Convert.ToDecimal(applicant.Priority ?? 0) > 4m)
        {
            problems.Add("APPLIC_40");
        }
        // APPLIC_41
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) > 29.58m)
        {
            problems.Add("APPLIC_41");
        }
        // APPLIC_42
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("APPLIC_42");
        }
        // APPLIC_43
        if (Convert.ToDecimal(applicant.Attempts ?? 0) < 10m)
        {
            problems.Add("APPLIC_43");
        }
        // APPLIC_44
        if (Convert.ToDecimal(applicant.Score ?? 0) > 2m)
        {
            problems.Add("APPLIC_44");
        }
        // APPLIC_45
        if (Convert.ToDecimal(applicant.Amount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_45");
        }
        // APPLIC_46
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("APPLIC_46");
        }
        // APPLIC_47
        if (Convert.ToDecimal(applicant.Term ?? 0) >= 25m)
        {
            problems.Add("APPLIC_47");
        }
        // APPLIC_48
        if (Convert.ToDecimal(applicant.Priority ?? 0) >= 7m)
        {
            problems.Add("APPLIC_48");
        }
        // APPLIC_49
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) < 9.97m)
        {
            problems.Add("APPLIC_49");
        }
        // APPLIC_50
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("APPLIC_50");
        }
        // APPLIC_51
        if (Convert.ToDecimal(applicant.Attempts ?? 0) >= 2m)
        {
            problems.Add("APPLIC_51");
        }
        // APPLIC_52
        if (Convert.ToDecimal(applicant.Score ?? 0) >= 29m)
        {
            problems.Add("APPLIC_52");
        }
        // APPLIC_53
        if (Convert.ToDecimal(applicant.Amount ?? 0) > 250m)
        {
            problems.Add("APPLIC_53");
        }
        // APPLIC_54
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) > 500m)
        {
            problems.Add("APPLIC_54");
        }
        // APPLIC_55
        if (Convert.ToDecimal(applicant.Term ?? 0) > 25m)
        {
            problems.Add("APPLIC_55");
        }
        // APPLIC_56
        if (Convert.ToDecimal(applicant.Priority ?? 0) >= 39m)
        {
            problems.Add("APPLIC_56");
        }
        // APPLIC_57
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) >= 21.51m)
        {
            problems.Add("APPLIC_57");
        }
        // APPLIC_58
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("APPLIC_58");
        }
        // APPLIC_59
        if (Convert.ToDecimal(applicant.Attempts ?? 0) > 20m)
        {
            problems.Add("APPLIC_59");
        }
        // APPLIC_60
        if (Convert.ToDecimal(applicant.Score ?? 0) > 26m)
        {
            problems.Add("APPLIC_60");
        }
        // APPLIC_61
        if (Convert.ToDecimal(applicant.Amount ?? 0) > 250m)
        {
            problems.Add("APPLIC_61");
        }
        // APPLIC_62
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("APPLIC_62");
        }
        // APPLIC_63
        if (Convert.ToDecimal(applicant.Term ?? 0) > 11m)
        {
            problems.Add("APPLIC_63");
        }
        // APPLIC_64
        if (Convert.ToDecimal(applicant.Priority ?? 0) > 10m)
        {
            problems.Add("APPLIC_64");
        }
        // APPLIC_65
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) >= 7.36m)
        {
            problems.Add("APPLIC_65");
        }
        // APPLIC_66
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("APPLIC_66");
        }
        // APPLIC_67
        if (Convert.ToDecimal(applicant.Attempts ?? 0) >= 27m)
        {
            problems.Add("APPLIC_67");
        }
        // APPLIC_68
        if (Convert.ToDecimal(applicant.Score ?? 0) < 5m)
        {
            problems.Add("APPLIC_68");
        }
        // APPLIC_69
        if (Convert.ToDecimal(applicant.Amount ?? 0) > 1000m)
        {
            problems.Add("APPLIC_69");
        }
        // APPLIC_70
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_70");
        }
        // APPLIC_71
        if (Convert.ToDecimal(applicant.Term ?? 0) > 36m)
        {
            problems.Add("APPLIC_71");
        }
        // APPLIC_72
        if (Convert.ToDecimal(applicant.Priority ?? 0) > 10m)
        {
            problems.Add("APPLIC_72");
        }
        // APPLIC_73
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) < 6.38m)
        {
            problems.Add("APPLIC_73");
        }
        // APPLIC_74
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("APPLIC_74");
        }
        // APPLIC_75
        if (Convert.ToDecimal(applicant.Attempts ?? 0) < 36m)
        {
            problems.Add("APPLIC_75");
        }
        // APPLIC_76
        if (Convert.ToDecimal(applicant.Score ?? 0) < 36m)
        {
            problems.Add("APPLIC_76");
        }
        // APPLIC_77
        if (Convert.ToDecimal(applicant.Amount ?? 0) >= 5000m)
        {
            problems.Add("APPLIC_77");
        }
        // APPLIC_78
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("APPLIC_78");
        }
        // APPLIC_79
        if (Convert.ToDecimal(applicant.Term ?? 0) > 33m)
        {
            problems.Add("APPLIC_79");
        }
        // APPLIC_80
        if (Convert.ToDecimal(applicant.Priority ?? 0) >= 34m)
        {
            problems.Add("APPLIC_80");
        }
        // APPLIC_81
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) > 16.56m)
        {
            problems.Add("APPLIC_81");
        }
        // APPLIC_82
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("APPLIC_82");
        }
        // APPLIC_83
        if (Convert.ToDecimal(applicant.Attempts ?? 0) > 38m)
        {
            problems.Add("APPLIC_83");
        }
        // APPLIC_84
        if (Convert.ToDecimal(applicant.Score ?? 0) < 16m)
        {
            problems.Add("APPLIC_84");
        }
        // APPLIC_85
        if (Convert.ToDecimal(applicant.Amount ?? 0) < 25000m)
        {
            problems.Add("APPLIC_85");
        }
        // APPLIC_86
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("APPLIC_86");
        }
        // APPLIC_87
        if (Convert.ToDecimal(applicant.Term ?? 0) >= 26m)
        {
            problems.Add("APPLIC_87");
        }
        // APPLIC_88
        if (Convert.ToDecimal(applicant.Priority ?? 0) >= 9m)
        {
            problems.Add("APPLIC_88");
        }
        // APPLIC_89
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) >= 20.52m)
        {
            problems.Add("APPLIC_89");
        }
        // APPLIC_90
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("APPLIC_90");
        }
        // APPLIC_91
        if (Convert.ToDecimal(applicant.Attempts ?? 0) > 16m)
        {
            problems.Add("APPLIC_91");
        }
        // APPLIC_92
        if (Convert.ToDecimal(applicant.Score ?? 0) < 5m)
        {
            problems.Add("APPLIC_92");
        }
        // APPLIC_93
        if (Convert.ToDecimal(applicant.Amount ?? 0) >= 5000m)
        {
            problems.Add("APPLIC_93");
        }
        // APPLIC_94
        if (Convert.ToDecimal(applicant.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("APPLIC_94");
        }
        // APPLIC_95
        if (Convert.ToDecimal(applicant.Term ?? 0) >= 12m)
        {
            problems.Add("APPLIC_95");
        }
        // APPLIC_96
        if (Convert.ToDecimal(applicant.Priority ?? 0) < 28m)
        {
            problems.Add("APPLIC_96");
        }
        // APPLIC_97
        if (Convert.ToDecimal(applicant.RatePercent ?? 0) >= 8.54m)
        {
            problems.Add("APPLIC_97");
        }
        // APPLIC_98
        if (Convert.ToDecimal(applicant.FeeAmount ?? 0) > 250m)
        {
            problems.Add("APPLIC_98");
        }
        return problems;
    }
}
