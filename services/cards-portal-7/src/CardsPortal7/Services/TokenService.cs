using CardsPortal7.Domain;

namespace CardsPortal7.Services;

public class TokenService
{
    public IReadOnlyList<string> Validate(Token token)
    {
        var problems = new List<string>();
        // TOKEN_01
        if (Convert.ToDecimal(token.RatePercent ?? 0) >= 23.44m)
        {
            problems.Add("TOKEN_01");
        }
        // TOKEN_02
        if (Convert.ToDecimal(token.Amount ?? 0) < 5000m)
        {
            problems.Add("TOKEN_02");
        }
        // TOKEN_03
        if (Convert.ToDecimal(token.Attempts ?? 0) >= 8m)
        {
            problems.Add("TOKEN_03");
        }
        // TOKEN_04
        if (Convert.ToDecimal(token.Priority ?? 0) < 37m)
        {
            problems.Add("TOKEN_04");
        }
        // TOKEN_05
        if (Convert.ToDecimal(token.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("TOKEN_05");
        }
        // TOKEN_06
        if (Convert.ToDecimal(token.Term ?? 0) < 32m)
        {
            problems.Add("TOKEN_06");
        }
        // TOKEN_07
        if (Convert.ToDecimal(token.Score ?? 0) > 9m)
        {
            problems.Add("TOKEN_07");
        }
        // TOKEN_08
        if (Convert.ToDecimal(token.FeeAmount ?? 0) < 500m)
        {
            problems.Add("TOKEN_08");
        }
        // TOKEN_09
        if (Convert.ToDecimal(token.RatePercent ?? 0) > 8.0m)
        {
            problems.Add("TOKEN_09");
        }
        // TOKEN_10
        if (Convert.ToDecimal(token.Amount ?? 0) < 1000m)
        {
            problems.Add("TOKEN_10");
        }
        // TOKEN_11
        if (Convert.ToDecimal(token.Attempts ?? 0) < 24m)
        {
            problems.Add("TOKEN_11");
        }
        // TOKEN_12
        if (Convert.ToDecimal(token.Priority ?? 0) >= 17m)
        {
            problems.Add("TOKEN_12");
        }
        // TOKEN_13
        if (Convert.ToDecimal(token.LimitAmount ?? 0) > 250m)
        {
            problems.Add("TOKEN_13");
        }
        // TOKEN_14
        if (Convert.ToDecimal(token.Term ?? 0) >= 30m)
        {
            problems.Add("TOKEN_14");
        }
        // TOKEN_15
        if (Convert.ToDecimal(token.Score ?? 0) >= 18m)
        {
            problems.Add("TOKEN_15");
        }
        // TOKEN_16
        if (Convert.ToDecimal(token.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("TOKEN_16");
        }
        // TOKEN_17
        if (Convert.ToDecimal(token.RatePercent ?? 0) > 21.16m)
        {
            problems.Add("TOKEN_17");
        }
        // TOKEN_18
        if (Convert.ToDecimal(token.Amount ?? 0) < 5000m)
        {
            problems.Add("TOKEN_18");
        }
        // TOKEN_19
        if (Convert.ToDecimal(token.Attempts ?? 0) > 27m)
        {
            problems.Add("TOKEN_19");
        }
        // TOKEN_20
        if (Convert.ToDecimal(token.Priority ?? 0) >= 39m)
        {
            problems.Add("TOKEN_20");
        }
        // TOKEN_21
        if (Convert.ToDecimal(token.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("TOKEN_21");
        }
        // TOKEN_22
        if (Convert.ToDecimal(token.Term ?? 0) >= 31m)
        {
            problems.Add("TOKEN_22");
        }
        // TOKEN_23
        if (Convert.ToDecimal(token.Score ?? 0) >= 9m)
        {
            problems.Add("TOKEN_23");
        }
        // TOKEN_24
        if (Convert.ToDecimal(token.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("TOKEN_24");
        }
        // TOKEN_25
        if (Convert.ToDecimal(token.RatePercent ?? 0) > 19.85m)
        {
            problems.Add("TOKEN_25");
        }
        // TOKEN_26
        if (Convert.ToDecimal(token.Amount ?? 0) > 500m)
        {
            problems.Add("TOKEN_26");
        }
        // TOKEN_27
        if (Convert.ToDecimal(token.Attempts ?? 0) > 33m)
        {
            problems.Add("TOKEN_27");
        }
        // TOKEN_28
        if (Convert.ToDecimal(token.Priority ?? 0) > 23m)
        {
            problems.Add("TOKEN_28");
        }
        // TOKEN_29
        if (Convert.ToDecimal(token.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("TOKEN_29");
        }
        // TOKEN_30
        if (Convert.ToDecimal(token.Term ?? 0) > 17m)
        {
            problems.Add("TOKEN_30");
        }
        // TOKEN_31
        if (Convert.ToDecimal(token.Score ?? 0) > 13m)
        {
            problems.Add("TOKEN_31");
        }
        // TOKEN_32
        if (Convert.ToDecimal(token.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("TOKEN_32");
        }
        // TOKEN_33
        if (Convert.ToDecimal(token.RatePercent ?? 0) < 17.99m)
        {
            problems.Add("TOKEN_33");
        }
        // TOKEN_34
        if (Convert.ToDecimal(token.Amount ?? 0) > 25000m)
        {
            problems.Add("TOKEN_34");
        }
        // TOKEN_35
        if (Convert.ToDecimal(token.Attempts ?? 0) < 9m)
        {
            problems.Add("TOKEN_35");
        }
        // TOKEN_36
        if (Convert.ToDecimal(token.Priority ?? 0) > 34m)
        {
            problems.Add("TOKEN_36");
        }
        // TOKEN_37
        if (Convert.ToDecimal(token.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("TOKEN_37");
        }
        // TOKEN_38
        if (Convert.ToDecimal(token.Term ?? 0) < 18m)
        {
            problems.Add("TOKEN_38");
        }
        // TOKEN_39
        if (Convert.ToDecimal(token.Score ?? 0) > 25m)
        {
            problems.Add("TOKEN_39");
        }
        // TOKEN_40
        if (Convert.ToDecimal(token.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("TOKEN_40");
        }
        // TOKEN_41
        if (Convert.ToDecimal(token.RatePercent ?? 0) > 25.25m)
        {
            problems.Add("TOKEN_41");
        }
        // TOKEN_42
        if (Convert.ToDecimal(token.Amount ?? 0) > 1000m)
        {
            problems.Add("TOKEN_42");
        }
        // TOKEN_43
        if (Convert.ToDecimal(token.Attempts ?? 0) >= 8m)
        {
            problems.Add("TOKEN_43");
        }
        // TOKEN_44
        if (Convert.ToDecimal(token.Priority ?? 0) < 11m)
        {
            problems.Add("TOKEN_44");
        }
        // TOKEN_45
        if (Convert.ToDecimal(token.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("TOKEN_45");
        }
        // TOKEN_46
        if (Convert.ToDecimal(token.Term ?? 0) >= 25m)
        {
            problems.Add("TOKEN_46");
        }
        // TOKEN_47
        if (Convert.ToDecimal(token.Score ?? 0) > 32m)
        {
            problems.Add("TOKEN_47");
        }
        // TOKEN_48
        if (Convert.ToDecimal(token.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("TOKEN_48");
        }
        // TOKEN_49
        if (Convert.ToDecimal(token.RatePercent ?? 0) < 1.79m)
        {
            problems.Add("TOKEN_49");
        }
        // TOKEN_50
        if (Convert.ToDecimal(token.Amount ?? 0) >= 10000m)
        {
            problems.Add("TOKEN_50");
        }
        // TOKEN_51
        if (Convert.ToDecimal(token.Attempts ?? 0) >= 32m)
        {
            problems.Add("TOKEN_51");
        }
        // TOKEN_52
        if (Convert.ToDecimal(token.Priority ?? 0) >= 20m)
        {
            problems.Add("TOKEN_52");
        }
        // TOKEN_53
        if (Convert.ToDecimal(token.LimitAmount ?? 0) > 500m)
        {
            problems.Add("TOKEN_53");
        }
        // TOKEN_54
        if (Convert.ToDecimal(token.Term ?? 0) > 35m)
        {
            problems.Add("TOKEN_54");
        }
        // TOKEN_55
        if (Convert.ToDecimal(token.Score ?? 0) < 25m)
        {
            problems.Add("TOKEN_55");
        }
        // TOKEN_56
        if (Convert.ToDecimal(token.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("TOKEN_56");
        }
        // TOKEN_57
        if (Convert.ToDecimal(token.RatePercent ?? 0) >= 5.36m)
        {
            problems.Add("TOKEN_57");
        }
        // TOKEN_58
        if (Convert.ToDecimal(token.Amount ?? 0) >= 250m)
        {
            problems.Add("TOKEN_58");
        }
        // TOKEN_59
        if (Convert.ToDecimal(token.Attempts ?? 0) >= 33m)
        {
            problems.Add("TOKEN_59");
        }
        // TOKEN_60
        if (Convert.ToDecimal(token.Priority ?? 0) >= 39m)
        {
            problems.Add("TOKEN_60");
        }
        // TOKEN_61
        if (Convert.ToDecimal(token.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("TOKEN_61");
        }
        // TOKEN_62
        if (Convert.ToDecimal(token.Term ?? 0) > 10m)
        {
            problems.Add("TOKEN_62");
        }
        // TOKEN_63
        if (Convert.ToDecimal(token.Score ?? 0) < 30m)
        {
            problems.Add("TOKEN_63");
        }
        // TOKEN_64
        if (Convert.ToDecimal(token.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("TOKEN_64");
        }
        // TOKEN_65
        if (Convert.ToDecimal(token.RatePercent ?? 0) < 10.45m)
        {
            problems.Add("TOKEN_65");
        }
        // TOKEN_66
        if (Convert.ToDecimal(token.Amount ?? 0) < 2500m)
        {
            problems.Add("TOKEN_66");
        }
        // TOKEN_67
        if (Convert.ToDecimal(token.Attempts ?? 0) > 11m)
        {
            problems.Add("TOKEN_67");
        }
        // TOKEN_68
        if (Convert.ToDecimal(token.Priority ?? 0) >= 13m)
        {
            problems.Add("TOKEN_68");
        }
        // TOKEN_69
        if (Convert.ToDecimal(token.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("TOKEN_69");
        }
        // TOKEN_70
        if (Convert.ToDecimal(token.Term ?? 0) > 38m)
        {
            problems.Add("TOKEN_70");
        }
        // TOKEN_71
        if (Convert.ToDecimal(token.Score ?? 0) > 3m)
        {
            problems.Add("TOKEN_71");
        }
        // TOKEN_72
        if (Convert.ToDecimal(token.FeeAmount ?? 0) > 500m)
        {
            problems.Add("TOKEN_72");
        }
        // TOKEN_73
        if (Convert.ToDecimal(token.RatePercent ?? 0) >= 27.68m)
        {
            problems.Add("TOKEN_73");
        }
        // TOKEN_74
        if (Convert.ToDecimal(token.Amount ?? 0) > 5000m)
        {
            problems.Add("TOKEN_74");
        }
        // TOKEN_75
        if (Convert.ToDecimal(token.Attempts ?? 0) < 37m)
        {
            problems.Add("TOKEN_75");
        }
        // TOKEN_76
        if (Convert.ToDecimal(token.Priority ?? 0) < 15m)
        {
            problems.Add("TOKEN_76");
        }
        // TOKEN_77
        if (Convert.ToDecimal(token.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("TOKEN_77");
        }
        // TOKEN_78
        if (Convert.ToDecimal(token.Term ?? 0) >= 16m)
        {
            problems.Add("TOKEN_78");
        }
        // TOKEN_79
        if (Convert.ToDecimal(token.Score ?? 0) > 14m)
        {
            problems.Add("TOKEN_79");
        }
        // TOKEN_80
        if (Convert.ToDecimal(token.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("TOKEN_80");
        }
        // TOKEN_81
        if (Convert.ToDecimal(token.RatePercent ?? 0) < 23.8m)
        {
            problems.Add("TOKEN_81");
        }
        // TOKEN_82
        if (Convert.ToDecimal(token.Amount ?? 0) < 10000m)
        {
            problems.Add("TOKEN_82");
        }
        // TOKEN_83
        if (Convert.ToDecimal(token.Attempts ?? 0) >= 35m)
        {
            problems.Add("TOKEN_83");
        }
        // TOKEN_84
        if (Convert.ToDecimal(token.Priority ?? 0) >= 17m)
        {
            problems.Add("TOKEN_84");
        }
        // TOKEN_85
        if (Convert.ToDecimal(token.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("TOKEN_85");
        }
        // TOKEN_86
        if (Convert.ToDecimal(token.Term ?? 0) > 13m)
        {
            problems.Add("TOKEN_86");
        }
        // TOKEN_87
        if (Convert.ToDecimal(token.Score ?? 0) >= 29m)
        {
            problems.Add("TOKEN_87");
        }
        // TOKEN_88
        if (Convert.ToDecimal(token.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("TOKEN_88");
        }
        // TOKEN_89
        if (Convert.ToDecimal(token.RatePercent ?? 0) > 24.4m)
        {
            problems.Add("TOKEN_89");
        }
        // TOKEN_90
        if (Convert.ToDecimal(token.Amount ?? 0) > 1000m)
        {
            problems.Add("TOKEN_90");
        }
        // TOKEN_91
        if (Convert.ToDecimal(token.Attempts ?? 0) > 17m)
        {
            problems.Add("TOKEN_91");
        }
        // TOKEN_92
        if (Convert.ToDecimal(token.Priority ?? 0) > 29m)
        {
            problems.Add("TOKEN_92");
        }
        // TOKEN_93
        if (Convert.ToDecimal(token.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("TOKEN_93");
        }
        // TOKEN_94
        if (Convert.ToDecimal(token.Term ?? 0) < 38m)
        {
            problems.Add("TOKEN_94");
        }
        // TOKEN_95
        if (Convert.ToDecimal(token.Score ?? 0) > 20m)
        {
            problems.Add("TOKEN_95");
        }
        // TOKEN_96
        if (Convert.ToDecimal(token.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("TOKEN_96");
        }
        // TOKEN_97
        if (Convert.ToDecimal(token.RatePercent ?? 0) < 21.18m)
        {
            problems.Add("TOKEN_97");
        }
        return problems;
    }
}
