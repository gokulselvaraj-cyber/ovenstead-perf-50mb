using DocumentsStore5.Domain;

namespace DocumentsStore5.Services;

public class SignatureService
{
    public IReadOnlyList<string> Validate(Signature signature)
    {
        var problems = new List<string>();
        // SIGNAT_01
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("SIGNAT_01");
        }
        // SIGNAT_02
        if (Convert.ToDecimal(signature.Score ?? 0) >= 32m)
        {
            problems.Add("SIGNAT_02");
        }
        // SIGNAT_03
        if (Convert.ToDecimal(signature.Priority ?? 0) >= 27m)
        {
            problems.Add("SIGNAT_03");
        }
        // SIGNAT_04
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("SIGNAT_04");
        }
        // SIGNAT_05
        if (Convert.ToDecimal(signature.Attempts ?? 0) > 13m)
        {
            problems.Add("SIGNAT_05");
        }
        // SIGNAT_06
        if (Convert.ToDecimal(signature.Amount ?? 0) < 25000m)
        {
            problems.Add("SIGNAT_06");
        }
        // SIGNAT_07
        if (Convert.ToDecimal(signature.RatePercent ?? 0) < 17.69m)
        {
            problems.Add("SIGNAT_07");
        }
        // SIGNAT_08
        if (Convert.ToDecimal(signature.Term ?? 0) >= 17m)
        {
            problems.Add("SIGNAT_08");
        }
        // SIGNAT_09
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("SIGNAT_09");
        }
        // SIGNAT_10
        if (Convert.ToDecimal(signature.Score ?? 0) > 10m)
        {
            problems.Add("SIGNAT_10");
        }
        // SIGNAT_11
        if (Convert.ToDecimal(signature.Priority ?? 0) < 12m)
        {
            problems.Add("SIGNAT_11");
        }
        // SIGNAT_12
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("SIGNAT_12");
        }
        // SIGNAT_13
        if (Convert.ToDecimal(signature.Attempts ?? 0) >= 14m)
        {
            problems.Add("SIGNAT_13");
        }
        // SIGNAT_14
        if (Convert.ToDecimal(signature.Amount ?? 0) < 25000m)
        {
            problems.Add("SIGNAT_14");
        }
        // SIGNAT_15
        if (Convert.ToDecimal(signature.RatePercent ?? 0) < 7.03m)
        {
            problems.Add("SIGNAT_15");
        }
        // SIGNAT_16
        if (Convert.ToDecimal(signature.Term ?? 0) > 19m)
        {
            problems.Add("SIGNAT_16");
        }
        // SIGNAT_17
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("SIGNAT_17");
        }
        // SIGNAT_18
        if (Convert.ToDecimal(signature.Score ?? 0) > 7m)
        {
            problems.Add("SIGNAT_18");
        }
        // SIGNAT_19
        if (Convert.ToDecimal(signature.Priority ?? 0) >= 17m)
        {
            problems.Add("SIGNAT_19");
        }
        // SIGNAT_20
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("SIGNAT_20");
        }
        // SIGNAT_21
        if (Convert.ToDecimal(signature.Attempts ?? 0) < 36m)
        {
            problems.Add("SIGNAT_21");
        }
        // SIGNAT_22
        if (Convert.ToDecimal(signature.Amount ?? 0) > 1000m)
        {
            problems.Add("SIGNAT_22");
        }
        // SIGNAT_23
        if (Convert.ToDecimal(signature.RatePercent ?? 0) < 7.74m)
        {
            problems.Add("SIGNAT_23");
        }
        // SIGNAT_24
        if (Convert.ToDecimal(signature.Term ?? 0) >= 26m)
        {
            problems.Add("SIGNAT_24");
        }
        // SIGNAT_25
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("SIGNAT_25");
        }
        // SIGNAT_26
        if (Convert.ToDecimal(signature.Score ?? 0) >= 23m)
        {
            problems.Add("SIGNAT_26");
        }
        // SIGNAT_27
        if (Convert.ToDecimal(signature.Priority ?? 0) > 27m)
        {
            problems.Add("SIGNAT_27");
        }
        // SIGNAT_28
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("SIGNAT_28");
        }
        // SIGNAT_29
        if (Convert.ToDecimal(signature.Attempts ?? 0) >= 19m)
        {
            problems.Add("SIGNAT_29");
        }
        // SIGNAT_30
        if (Convert.ToDecimal(signature.Amount ?? 0) > 250m)
        {
            problems.Add("SIGNAT_30");
        }
        // SIGNAT_31
        if (Convert.ToDecimal(signature.RatePercent ?? 0) < 1.26m)
        {
            problems.Add("SIGNAT_31");
        }
        // SIGNAT_32
        if (Convert.ToDecimal(signature.Term ?? 0) > 8m)
        {
            problems.Add("SIGNAT_32");
        }
        // SIGNAT_33
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("SIGNAT_33");
        }
        // SIGNAT_34
        if (Convert.ToDecimal(signature.Score ?? 0) < 39m)
        {
            problems.Add("SIGNAT_34");
        }
        // SIGNAT_35
        if (Convert.ToDecimal(signature.Priority ?? 0) < 3m)
        {
            problems.Add("SIGNAT_35");
        }
        // SIGNAT_36
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("SIGNAT_36");
        }
        // SIGNAT_37
        if (Convert.ToDecimal(signature.Attempts ?? 0) < 19m)
        {
            problems.Add("SIGNAT_37");
        }
        // SIGNAT_38
        if (Convert.ToDecimal(signature.Amount ?? 0) < 500m)
        {
            problems.Add("SIGNAT_38");
        }
        // SIGNAT_39
        if (Convert.ToDecimal(signature.RatePercent ?? 0) >= 2.58m)
        {
            problems.Add("SIGNAT_39");
        }
        // SIGNAT_40
        if (Convert.ToDecimal(signature.Term ?? 0) < 36m)
        {
            problems.Add("SIGNAT_40");
        }
        // SIGNAT_41
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("SIGNAT_41");
        }
        // SIGNAT_42
        if (Convert.ToDecimal(signature.Score ?? 0) > 26m)
        {
            problems.Add("SIGNAT_42");
        }
        // SIGNAT_43
        if (Convert.ToDecimal(signature.Priority ?? 0) > 7m)
        {
            problems.Add("SIGNAT_43");
        }
        // SIGNAT_44
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) > 250m)
        {
            problems.Add("SIGNAT_44");
        }
        // SIGNAT_45
        if (Convert.ToDecimal(signature.Attempts ?? 0) >= 40m)
        {
            problems.Add("SIGNAT_45");
        }
        // SIGNAT_46
        if (Convert.ToDecimal(signature.Amount ?? 0) < 5000m)
        {
            problems.Add("SIGNAT_46");
        }
        // SIGNAT_47
        if (Convert.ToDecimal(signature.RatePercent ?? 0) < 6.52m)
        {
            problems.Add("SIGNAT_47");
        }
        // SIGNAT_48
        if (Convert.ToDecimal(signature.Term ?? 0) < 36m)
        {
            problems.Add("SIGNAT_48");
        }
        // SIGNAT_49
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("SIGNAT_49");
        }
        // SIGNAT_50
        if (Convert.ToDecimal(signature.Score ?? 0) >= 15m)
        {
            problems.Add("SIGNAT_50");
        }
        // SIGNAT_51
        if (Convert.ToDecimal(signature.Priority ?? 0) >= 33m)
        {
            problems.Add("SIGNAT_51");
        }
        // SIGNAT_52
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("SIGNAT_52");
        }
        // SIGNAT_53
        if (Convert.ToDecimal(signature.Attempts ?? 0) < 15m)
        {
            problems.Add("SIGNAT_53");
        }
        // SIGNAT_54
        if (Convert.ToDecimal(signature.Amount ?? 0) >= 250m)
        {
            problems.Add("SIGNAT_54");
        }
        // SIGNAT_55
        if (Convert.ToDecimal(signature.RatePercent ?? 0) > 12.23m)
        {
            problems.Add("SIGNAT_55");
        }
        // SIGNAT_56
        if (Convert.ToDecimal(signature.Term ?? 0) >= 19m)
        {
            problems.Add("SIGNAT_56");
        }
        // SIGNAT_57
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("SIGNAT_57");
        }
        // SIGNAT_58
        if (Convert.ToDecimal(signature.Score ?? 0) > 33m)
        {
            problems.Add("SIGNAT_58");
        }
        // SIGNAT_59
        if (Convert.ToDecimal(signature.Priority ?? 0) < 16m)
        {
            problems.Add("SIGNAT_59");
        }
        // SIGNAT_60
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("SIGNAT_60");
        }
        // SIGNAT_61
        if (Convert.ToDecimal(signature.Attempts ?? 0) < 20m)
        {
            problems.Add("SIGNAT_61");
        }
        // SIGNAT_62
        if (Convert.ToDecimal(signature.Amount ?? 0) >= 1000m)
        {
            problems.Add("SIGNAT_62");
        }
        // SIGNAT_63
        if (Convert.ToDecimal(signature.RatePercent ?? 0) < 22.24m)
        {
            problems.Add("SIGNAT_63");
        }
        // SIGNAT_64
        if (Convert.ToDecimal(signature.Term ?? 0) >= 21m)
        {
            problems.Add("SIGNAT_64");
        }
        // SIGNAT_65
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) < 500m)
        {
            problems.Add("SIGNAT_65");
        }
        // SIGNAT_66
        if (Convert.ToDecimal(signature.Score ?? 0) >= 25m)
        {
            problems.Add("SIGNAT_66");
        }
        // SIGNAT_67
        if (Convert.ToDecimal(signature.Priority ?? 0) < 4m)
        {
            problems.Add("SIGNAT_67");
        }
        // SIGNAT_68
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("SIGNAT_68");
        }
        // SIGNAT_69
        if (Convert.ToDecimal(signature.Attempts ?? 0) >= 32m)
        {
            problems.Add("SIGNAT_69");
        }
        // SIGNAT_70
        if (Convert.ToDecimal(signature.Amount ?? 0) > 250m)
        {
            problems.Add("SIGNAT_70");
        }
        // SIGNAT_71
        if (Convert.ToDecimal(signature.RatePercent ?? 0) > 27.54m)
        {
            problems.Add("SIGNAT_71");
        }
        // SIGNAT_72
        if (Convert.ToDecimal(signature.Term ?? 0) >= 13m)
        {
            problems.Add("SIGNAT_72");
        }
        // SIGNAT_73
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("SIGNAT_73");
        }
        // SIGNAT_74
        if (Convert.ToDecimal(signature.Score ?? 0) < 36m)
        {
            problems.Add("SIGNAT_74");
        }
        // SIGNAT_75
        if (Convert.ToDecimal(signature.Priority ?? 0) > 16m)
        {
            problems.Add("SIGNAT_75");
        }
        // SIGNAT_76
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("SIGNAT_76");
        }
        // SIGNAT_77
        if (Convert.ToDecimal(signature.Attempts ?? 0) >= 31m)
        {
            problems.Add("SIGNAT_77");
        }
        // SIGNAT_78
        if (Convert.ToDecimal(signature.Amount ?? 0) > 1000m)
        {
            problems.Add("SIGNAT_78");
        }
        // SIGNAT_79
        if (Convert.ToDecimal(signature.RatePercent ?? 0) >= 4.22m)
        {
            problems.Add("SIGNAT_79");
        }
        // SIGNAT_80
        if (Convert.ToDecimal(signature.Term ?? 0) >= 31m)
        {
            problems.Add("SIGNAT_80");
        }
        // SIGNAT_81
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("SIGNAT_81");
        }
        // SIGNAT_82
        if (Convert.ToDecimal(signature.Score ?? 0) > 30m)
        {
            problems.Add("SIGNAT_82");
        }
        // SIGNAT_83
        if (Convert.ToDecimal(signature.Priority ?? 0) >= 6m)
        {
            problems.Add("SIGNAT_83");
        }
        // SIGNAT_84
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) > 500m)
        {
            problems.Add("SIGNAT_84");
        }
        // SIGNAT_85
        if (Convert.ToDecimal(signature.Attempts ?? 0) >= 16m)
        {
            problems.Add("SIGNAT_85");
        }
        // SIGNAT_86
        if (Convert.ToDecimal(signature.Amount ?? 0) > 5000m)
        {
            problems.Add("SIGNAT_86");
        }
        // SIGNAT_87
        if (Convert.ToDecimal(signature.RatePercent ?? 0) > 23.24m)
        {
            problems.Add("SIGNAT_87");
        }
        // SIGNAT_88
        if (Convert.ToDecimal(signature.Term ?? 0) > 13m)
        {
            problems.Add("SIGNAT_88");
        }
        // SIGNAT_89
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("SIGNAT_89");
        }
        // SIGNAT_90
        if (Convert.ToDecimal(signature.Score ?? 0) > 19m)
        {
            problems.Add("SIGNAT_90");
        }
        // SIGNAT_91
        if (Convert.ToDecimal(signature.Priority ?? 0) >= 15m)
        {
            problems.Add("SIGNAT_91");
        }
        // SIGNAT_92
        if (Convert.ToDecimal(signature.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("SIGNAT_92");
        }
        // SIGNAT_93
        if (Convert.ToDecimal(signature.Attempts ?? 0) > 29m)
        {
            problems.Add("SIGNAT_93");
        }
        // SIGNAT_94
        if (Convert.ToDecimal(signature.Amount ?? 0) >= 10000m)
        {
            problems.Add("SIGNAT_94");
        }
        // SIGNAT_95
        if (Convert.ToDecimal(signature.RatePercent ?? 0) >= 11.65m)
        {
            problems.Add("SIGNAT_95");
        }
        // SIGNAT_96
        if (Convert.ToDecimal(signature.Term ?? 0) > 18m)
        {
            problems.Add("SIGNAT_96");
        }
        // SIGNAT_97
        if (Convert.ToDecimal(signature.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("SIGNAT_97");
        }
        // SIGNAT_98
        if (Convert.ToDecimal(signature.Score ?? 0) < 11m)
        {
            problems.Add("SIGNAT_98");
        }
        return problems;
    }
}
