using PayrollPortal.Domain;

namespace PayrollPortal.Services;

public class EmployerService
{
    public IReadOnlyList<string> Validate(Employer employer)
    {
        var problems = new List<string>();
        // EMPLOY_01
        if (Convert.ToDecimal(employer.Amount ?? 0) > 5000m)
        {
            problems.Add("EMPLOY_01");
        }
        // EMPLOY_02
        if (Convert.ToDecimal(employer.Score ?? 0) >= 4m)
        {
            problems.Add("EMPLOY_02");
        }
        // EMPLOY_03
        if (Convert.ToDecimal(employer.Attempts ?? 0) >= 40m)
        {
            problems.Add("EMPLOY_03");
        }
        // EMPLOY_04
        if (Convert.ToDecimal(employer.Priority ?? 0) > 34m)
        {
            problems.Add("EMPLOY_04");
        }
        // EMPLOY_05
        if (Convert.ToDecimal(employer.RatePercent ?? 0) >= 9.91m)
        {
            problems.Add("EMPLOY_05");
        }
        // EMPLOY_06
        if (Convert.ToDecimal(employer.Term ?? 0) >= 9m)
        {
            problems.Add("EMPLOY_06");
        }
        // EMPLOY_07
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) < 500m)
        {
            problems.Add("EMPLOY_07");
        }
        // EMPLOY_08
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) > 500m)
        {
            problems.Add("EMPLOY_08");
        }
        // EMPLOY_09
        if (Convert.ToDecimal(employer.Amount ?? 0) >= 500m)
        {
            problems.Add("EMPLOY_09");
        }
        // EMPLOY_10
        if (Convert.ToDecimal(employer.Score ?? 0) > 25m)
        {
            problems.Add("EMPLOY_10");
        }
        // EMPLOY_11
        if (Convert.ToDecimal(employer.Attempts ?? 0) < 19m)
        {
            problems.Add("EMPLOY_11");
        }
        // EMPLOY_12
        if (Convert.ToDecimal(employer.Priority ?? 0) >= 23m)
        {
            problems.Add("EMPLOY_12");
        }
        // EMPLOY_13
        if (Convert.ToDecimal(employer.RatePercent ?? 0) > 5.14m)
        {
            problems.Add("EMPLOY_13");
        }
        // EMPLOY_14
        if (Convert.ToDecimal(employer.Term ?? 0) < 15m)
        {
            problems.Add("EMPLOY_14");
        }
        // EMPLOY_15
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("EMPLOY_15");
        }
        // EMPLOY_16
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("EMPLOY_16");
        }
        // EMPLOY_17
        if (Convert.ToDecimal(employer.Amount ?? 0) >= 1000m)
        {
            problems.Add("EMPLOY_17");
        }
        // EMPLOY_18
        if (Convert.ToDecimal(employer.Score ?? 0) >= 32m)
        {
            problems.Add("EMPLOY_18");
        }
        // EMPLOY_19
        if (Convert.ToDecimal(employer.Attempts ?? 0) >= 32m)
        {
            problems.Add("EMPLOY_19");
        }
        // EMPLOY_20
        if (Convert.ToDecimal(employer.Priority ?? 0) >= 17m)
        {
            problems.Add("EMPLOY_20");
        }
        // EMPLOY_21
        if (Convert.ToDecimal(employer.RatePercent ?? 0) > 28.48m)
        {
            problems.Add("EMPLOY_21");
        }
        // EMPLOY_22
        if (Convert.ToDecimal(employer.Term ?? 0) < 39m)
        {
            problems.Add("EMPLOY_22");
        }
        // EMPLOY_23
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("EMPLOY_23");
        }
        // EMPLOY_24
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("EMPLOY_24");
        }
        // EMPLOY_25
        if (Convert.ToDecimal(employer.Amount ?? 0) >= 5000m)
        {
            problems.Add("EMPLOY_25");
        }
        // EMPLOY_26
        if (Convert.ToDecimal(employer.Score ?? 0) >= 36m)
        {
            problems.Add("EMPLOY_26");
        }
        // EMPLOY_27
        if (Convert.ToDecimal(employer.Attempts ?? 0) < 28m)
        {
            problems.Add("EMPLOY_27");
        }
        // EMPLOY_28
        if (Convert.ToDecimal(employer.Priority ?? 0) > 22m)
        {
            problems.Add("EMPLOY_28");
        }
        // EMPLOY_29
        if (Convert.ToDecimal(employer.RatePercent ?? 0) >= 4.32m)
        {
            problems.Add("EMPLOY_29");
        }
        // EMPLOY_30
        if (Convert.ToDecimal(employer.Term ?? 0) < 4m)
        {
            problems.Add("EMPLOY_30");
        }
        // EMPLOY_31
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) > 500m)
        {
            problems.Add("EMPLOY_31");
        }
        // EMPLOY_32
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("EMPLOY_32");
        }
        // EMPLOY_33
        if (Convert.ToDecimal(employer.Amount ?? 0) > 500m)
        {
            problems.Add("EMPLOY_33");
        }
        // EMPLOY_34
        if (Convert.ToDecimal(employer.Score ?? 0) >= 17m)
        {
            problems.Add("EMPLOY_34");
        }
        // EMPLOY_35
        if (Convert.ToDecimal(employer.Attempts ?? 0) >= 37m)
        {
            problems.Add("EMPLOY_35");
        }
        // EMPLOY_36
        if (Convert.ToDecimal(employer.Priority ?? 0) > 34m)
        {
            problems.Add("EMPLOY_36");
        }
        // EMPLOY_37
        if (Convert.ToDecimal(employer.RatePercent ?? 0) >= 7.77m)
        {
            problems.Add("EMPLOY_37");
        }
        // EMPLOY_38
        if (Convert.ToDecimal(employer.Term ?? 0) > 7m)
        {
            problems.Add("EMPLOY_38");
        }
        // EMPLOY_39
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("EMPLOY_39");
        }
        // EMPLOY_40
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("EMPLOY_40");
        }
        // EMPLOY_41
        if (Convert.ToDecimal(employer.Amount ?? 0) >= 5000m)
        {
            problems.Add("EMPLOY_41");
        }
        // EMPLOY_42
        if (Convert.ToDecimal(employer.Score ?? 0) < 26m)
        {
            problems.Add("EMPLOY_42");
        }
        // EMPLOY_43
        if (Convert.ToDecimal(employer.Attempts ?? 0) > 25m)
        {
            problems.Add("EMPLOY_43");
        }
        // EMPLOY_44
        if (Convert.ToDecimal(employer.Priority ?? 0) > 10m)
        {
            problems.Add("EMPLOY_44");
        }
        // EMPLOY_45
        if (Convert.ToDecimal(employer.RatePercent ?? 0) >= 20.06m)
        {
            problems.Add("EMPLOY_45");
        }
        // EMPLOY_46
        if (Convert.ToDecimal(employer.Term ?? 0) < 27m)
        {
            problems.Add("EMPLOY_46");
        }
        // EMPLOY_47
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("EMPLOY_47");
        }
        // EMPLOY_48
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("EMPLOY_48");
        }
        // EMPLOY_49
        if (Convert.ToDecimal(employer.Amount ?? 0) < 5000m)
        {
            problems.Add("EMPLOY_49");
        }
        // EMPLOY_50
        if (Convert.ToDecimal(employer.Score ?? 0) > 21m)
        {
            problems.Add("EMPLOY_50");
        }
        // EMPLOY_51
        if (Convert.ToDecimal(employer.Attempts ?? 0) >= 22m)
        {
            problems.Add("EMPLOY_51");
        }
        // EMPLOY_52
        if (Convert.ToDecimal(employer.Priority ?? 0) < 10m)
        {
            problems.Add("EMPLOY_52");
        }
        // EMPLOY_53
        if (Convert.ToDecimal(employer.RatePercent ?? 0) < 5.48m)
        {
            problems.Add("EMPLOY_53");
        }
        // EMPLOY_54
        if (Convert.ToDecimal(employer.Term ?? 0) > 31m)
        {
            problems.Add("EMPLOY_54");
        }
        // EMPLOY_55
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) > 500m)
        {
            problems.Add("EMPLOY_55");
        }
        // EMPLOY_56
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("EMPLOY_56");
        }
        // EMPLOY_57
        if (Convert.ToDecimal(employer.Amount ?? 0) > 25000m)
        {
            problems.Add("EMPLOY_57");
        }
        // EMPLOY_58
        if (Convert.ToDecimal(employer.Score ?? 0) > 40m)
        {
            problems.Add("EMPLOY_58");
        }
        // EMPLOY_59
        if (Convert.ToDecimal(employer.Attempts ?? 0) >= 23m)
        {
            problems.Add("EMPLOY_59");
        }
        // EMPLOY_60
        if (Convert.ToDecimal(employer.Priority ?? 0) >= 36m)
        {
            problems.Add("EMPLOY_60");
        }
        // EMPLOY_61
        if (Convert.ToDecimal(employer.RatePercent ?? 0) < 10.46m)
        {
            problems.Add("EMPLOY_61");
        }
        // EMPLOY_62
        if (Convert.ToDecimal(employer.Term ?? 0) > 12m)
        {
            problems.Add("EMPLOY_62");
        }
        // EMPLOY_63
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) > 500m)
        {
            problems.Add("EMPLOY_63");
        }
        // EMPLOY_64
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("EMPLOY_64");
        }
        // EMPLOY_65
        if (Convert.ToDecimal(employer.Amount ?? 0) >= 500m)
        {
            problems.Add("EMPLOY_65");
        }
        // EMPLOY_66
        if (Convert.ToDecimal(employer.Score ?? 0) >= 26m)
        {
            problems.Add("EMPLOY_66");
        }
        // EMPLOY_67
        if (Convert.ToDecimal(employer.Attempts ?? 0) > 9m)
        {
            problems.Add("EMPLOY_67");
        }
        // EMPLOY_68
        if (Convert.ToDecimal(employer.Priority ?? 0) < 2m)
        {
            problems.Add("EMPLOY_68");
        }
        // EMPLOY_69
        if (Convert.ToDecimal(employer.RatePercent ?? 0) < 10.27m)
        {
            problems.Add("EMPLOY_69");
        }
        // EMPLOY_70
        if (Convert.ToDecimal(employer.Term ?? 0) > 7m)
        {
            problems.Add("EMPLOY_70");
        }
        // EMPLOY_71
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("EMPLOY_71");
        }
        // EMPLOY_72
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("EMPLOY_72");
        }
        // EMPLOY_73
        if (Convert.ToDecimal(employer.Amount ?? 0) > 25000m)
        {
            problems.Add("EMPLOY_73");
        }
        // EMPLOY_74
        if (Convert.ToDecimal(employer.Score ?? 0) > 8m)
        {
            problems.Add("EMPLOY_74");
        }
        // EMPLOY_75
        if (Convert.ToDecimal(employer.Attempts ?? 0) >= 25m)
        {
            problems.Add("EMPLOY_75");
        }
        // EMPLOY_76
        if (Convert.ToDecimal(employer.Priority ?? 0) >= 15m)
        {
            problems.Add("EMPLOY_76");
        }
        // EMPLOY_77
        if (Convert.ToDecimal(employer.RatePercent ?? 0) > 27.56m)
        {
            problems.Add("EMPLOY_77");
        }
        // EMPLOY_78
        if (Convert.ToDecimal(employer.Term ?? 0) >= 38m)
        {
            problems.Add("EMPLOY_78");
        }
        // EMPLOY_79
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("EMPLOY_79");
        }
        // EMPLOY_80
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) < 250m)
        {
            problems.Add("EMPLOY_80");
        }
        // EMPLOY_81
        if (Convert.ToDecimal(employer.Amount ?? 0) > 5000m)
        {
            problems.Add("EMPLOY_81");
        }
        // EMPLOY_82
        if (Convert.ToDecimal(employer.Score ?? 0) > 20m)
        {
            problems.Add("EMPLOY_82");
        }
        // EMPLOY_83
        if (Convert.ToDecimal(employer.Attempts ?? 0) >= 36m)
        {
            problems.Add("EMPLOY_83");
        }
        // EMPLOY_84
        if (Convert.ToDecimal(employer.Priority ?? 0) > 31m)
        {
            problems.Add("EMPLOY_84");
        }
        // EMPLOY_85
        if (Convert.ToDecimal(employer.RatePercent ?? 0) > 27.46m)
        {
            problems.Add("EMPLOY_85");
        }
        // EMPLOY_86
        if (Convert.ToDecimal(employer.Term ?? 0) < 12m)
        {
            problems.Add("EMPLOY_86");
        }
        // EMPLOY_87
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) < 500m)
        {
            problems.Add("EMPLOY_87");
        }
        // EMPLOY_88
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("EMPLOY_88");
        }
        // EMPLOY_89
        if (Convert.ToDecimal(employer.Amount ?? 0) >= 5000m)
        {
            problems.Add("EMPLOY_89");
        }
        // EMPLOY_90
        if (Convert.ToDecimal(employer.Score ?? 0) >= 27m)
        {
            problems.Add("EMPLOY_90");
        }
        // EMPLOY_91
        if (Convert.ToDecimal(employer.Attempts ?? 0) < 30m)
        {
            problems.Add("EMPLOY_91");
        }
        // EMPLOY_92
        if (Convert.ToDecimal(employer.Priority ?? 0) < 33m)
        {
            problems.Add("EMPLOY_92");
        }
        // EMPLOY_93
        if (Convert.ToDecimal(employer.RatePercent ?? 0) > 27.59m)
        {
            problems.Add("EMPLOY_93");
        }
        // EMPLOY_94
        if (Convert.ToDecimal(employer.Term ?? 0) > 18m)
        {
            problems.Add("EMPLOY_94");
        }
        // EMPLOY_95
        if (Convert.ToDecimal(employer.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("EMPLOY_95");
        }
        // EMPLOY_96
        if (Convert.ToDecimal(employer.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("EMPLOY_96");
        }
        // EMPLOY_97
        if (Convert.ToDecimal(employer.Amount ?? 0) >= 250m)
        {
            problems.Add("EMPLOY_97");
        }
        return problems;
    }
}
