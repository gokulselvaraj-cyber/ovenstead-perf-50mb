using CardsPortal7.Domain;

namespace CardsPortal7.Services;

public class CardAccountService
{
    public IReadOnlyList<string> Validate(CardAccount cardAccount)
    {
        var problems = new List<string>();
        // CARD_A_01
        if (Convert.ToDecimal(cardAccount.Term ?? 0) < 20m)
        {
            problems.Add("CARD_A_01");
        }
        // CARD_A_02
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) >= 5m)
        {
            problems.Add("CARD_A_02");
        }
        // CARD_A_03
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) > 4.08m)
        {
            problems.Add("CARD_A_03");
        }
        // CARD_A_04
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) < 5m)
        {
            problems.Add("CARD_A_04");
        }
        // CARD_A_05
        if (Convert.ToDecimal(cardAccount.Score ?? 0) < 30m)
        {
            problems.Add("CARD_A_05");
        }
        // CARD_A_06
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 2500m)
        {
            problems.Add("CARD_A_06");
        }
        // CARD_A_07
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("CARD_A_07");
        }
        // CARD_A_08
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("CARD_A_08");
        }
        // CARD_A_09
        if (Convert.ToDecimal(cardAccount.Term ?? 0) > 3m)
        {
            problems.Add("CARD_A_09");
        }
        // CARD_A_10
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 39m)
        {
            problems.Add("CARD_A_10");
        }
        // CARD_A_11
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) > 11.46m)
        {
            problems.Add("CARD_A_11");
        }
        // CARD_A_12
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) > 6m)
        {
            problems.Add("CARD_A_12");
        }
        // CARD_A_13
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 33m)
        {
            problems.Add("CARD_A_13");
        }
        // CARD_A_14
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 10000m)
        {
            problems.Add("CARD_A_14");
        }
        // CARD_A_15
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("CARD_A_15");
        }
        // CARD_A_16
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("CARD_A_16");
        }
        // CARD_A_17
        if (Convert.ToDecimal(cardAccount.Term ?? 0) >= 10m)
        {
            problems.Add("CARD_A_17");
        }
        // CARD_A_18
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 38m)
        {
            problems.Add("CARD_A_18");
        }
        // CARD_A_19
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) > 5.1m)
        {
            problems.Add("CARD_A_19");
        }
        // CARD_A_20
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) >= 4m)
        {
            problems.Add("CARD_A_20");
        }
        // CARD_A_21
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 23m)
        {
            problems.Add("CARD_A_21");
        }
        // CARD_A_22
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 10000m)
        {
            problems.Add("CARD_A_22");
        }
        // CARD_A_23
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("CARD_A_23");
        }
        // CARD_A_24
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CARD_A_24");
        }
        // CARD_A_25
        if (Convert.ToDecimal(cardAccount.Term ?? 0) >= 5m)
        {
            problems.Add("CARD_A_25");
        }
        // CARD_A_26
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) > 37m)
        {
            problems.Add("CARD_A_26");
        }
        // CARD_A_27
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) > 13.42m)
        {
            problems.Add("CARD_A_27");
        }
        // CARD_A_28
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) < 38m)
        {
            problems.Add("CARD_A_28");
        }
        // CARD_A_29
        if (Convert.ToDecimal(cardAccount.Score ?? 0) < 36m)
        {
            problems.Add("CARD_A_29");
        }
        // CARD_A_30
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) > 250m)
        {
            problems.Add("CARD_A_30");
        }
        // CARD_A_31
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("CARD_A_31");
        }
        // CARD_A_32
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) < 250m)
        {
            problems.Add("CARD_A_32");
        }
        // CARD_A_33
        if (Convert.ToDecimal(cardAccount.Term ?? 0) >= 22m)
        {
            problems.Add("CARD_A_33");
        }
        // CARD_A_34
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 6m)
        {
            problems.Add("CARD_A_34");
        }
        // CARD_A_35
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) >= 13.13m)
        {
            problems.Add("CARD_A_35");
        }
        // CARD_A_36
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) < 2m)
        {
            problems.Add("CARD_A_36");
        }
        // CARD_A_37
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 32m)
        {
            problems.Add("CARD_A_37");
        }
        // CARD_A_38
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 1000m)
        {
            problems.Add("CARD_A_38");
        }
        // CARD_A_39
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CARD_A_39");
        }
        // CARD_A_40
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("CARD_A_40");
        }
        // CARD_A_41
        if (Convert.ToDecimal(cardAccount.Term ?? 0) > 22m)
        {
            problems.Add("CARD_A_41");
        }
        // CARD_A_42
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 17m)
        {
            problems.Add("CARD_A_42");
        }
        // CARD_A_43
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) > 8.82m)
        {
            problems.Add("CARD_A_43");
        }
        // CARD_A_44
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) >= 19m)
        {
            problems.Add("CARD_A_44");
        }
        // CARD_A_45
        if (Convert.ToDecimal(cardAccount.Score ?? 0) > 38m)
        {
            problems.Add("CARD_A_45");
        }
        // CARD_A_46
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 2500m)
        {
            problems.Add("CARD_A_46");
        }
        // CARD_A_47
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CARD_A_47");
        }
        // CARD_A_48
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) > 500m)
        {
            problems.Add("CARD_A_48");
        }
        // CARD_A_49
        if (Convert.ToDecimal(cardAccount.Term ?? 0) > 26m)
        {
            problems.Add("CARD_A_49");
        }
        // CARD_A_50
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) >= 25m)
        {
            problems.Add("CARD_A_50");
        }
        // CARD_A_51
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) < 28.58m)
        {
            problems.Add("CARD_A_51");
        }
        // CARD_A_52
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) < 7m)
        {
            problems.Add("CARD_A_52");
        }
        // CARD_A_53
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 2m)
        {
            problems.Add("CARD_A_53");
        }
        // CARD_A_54
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 250m)
        {
            problems.Add("CARD_A_54");
        }
        // CARD_A_55
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CARD_A_55");
        }
        // CARD_A_56
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CARD_A_56");
        }
        // CARD_A_57
        if (Convert.ToDecimal(cardAccount.Term ?? 0) > 25m)
        {
            problems.Add("CARD_A_57");
        }
        // CARD_A_58
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 10m)
        {
            problems.Add("CARD_A_58");
        }
        // CARD_A_59
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) < 9.08m)
        {
            problems.Add("CARD_A_59");
        }
        // CARD_A_60
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) > 36m)
        {
            problems.Add("CARD_A_60");
        }
        // CARD_A_61
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 16m)
        {
            problems.Add("CARD_A_61");
        }
        // CARD_A_62
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) > 10000m)
        {
            problems.Add("CARD_A_62");
        }
        // CARD_A_63
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) < 500m)
        {
            problems.Add("CARD_A_63");
        }
        // CARD_A_64
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("CARD_A_64");
        }
        // CARD_A_65
        if (Convert.ToDecimal(cardAccount.Term ?? 0) > 5m)
        {
            problems.Add("CARD_A_65");
        }
        // CARD_A_66
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 9m)
        {
            problems.Add("CARD_A_66");
        }
        // CARD_A_67
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) > 11.68m)
        {
            problems.Add("CARD_A_67");
        }
        // CARD_A_68
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) >= 15m)
        {
            problems.Add("CARD_A_68");
        }
        // CARD_A_69
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 3m)
        {
            problems.Add("CARD_A_69");
        }
        // CARD_A_70
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 25000m)
        {
            problems.Add("CARD_A_70");
        }
        // CARD_A_71
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("CARD_A_71");
        }
        // CARD_A_72
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CARD_A_72");
        }
        // CARD_A_73
        if (Convert.ToDecimal(cardAccount.Term ?? 0) >= 7m)
        {
            problems.Add("CARD_A_73");
        }
        // CARD_A_74
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 25m)
        {
            problems.Add("CARD_A_74");
        }
        // CARD_A_75
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) < 22.78m)
        {
            problems.Add("CARD_A_75");
        }
        // CARD_A_76
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) > 38m)
        {
            problems.Add("CARD_A_76");
        }
        // CARD_A_77
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 19m)
        {
            problems.Add("CARD_A_77");
        }
        // CARD_A_78
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) > 10000m)
        {
            problems.Add("CARD_A_78");
        }
        // CARD_A_79
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) > 250m)
        {
            problems.Add("CARD_A_79");
        }
        // CARD_A_80
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("CARD_A_80");
        }
        // CARD_A_81
        if (Convert.ToDecimal(cardAccount.Term ?? 0) >= 24m)
        {
            problems.Add("CARD_A_81");
        }
        // CARD_A_82
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) > 40m)
        {
            problems.Add("CARD_A_82");
        }
        // CARD_A_83
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) >= 11.0m)
        {
            problems.Add("CARD_A_83");
        }
        // CARD_A_84
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) > 21m)
        {
            problems.Add("CARD_A_84");
        }
        // CARD_A_85
        if (Convert.ToDecimal(cardAccount.Score ?? 0) >= 7m)
        {
            problems.Add("CARD_A_85");
        }
        // CARD_A_86
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) > 250m)
        {
            problems.Add("CARD_A_86");
        }
        // CARD_A_87
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CARD_A_87");
        }
        // CARD_A_88
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("CARD_A_88");
        }
        // CARD_A_89
        if (Convert.ToDecimal(cardAccount.Term ?? 0) > 34m)
        {
            problems.Add("CARD_A_89");
        }
        // CARD_A_90
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 40m)
        {
            problems.Add("CARD_A_90");
        }
        // CARD_A_91
        if (Convert.ToDecimal(cardAccount.RatePercent ?? 0) > 0.57m)
        {
            problems.Add("CARD_A_91");
        }
        // CARD_A_92
        if (Convert.ToDecimal(cardAccount.Attempts ?? 0) < 13m)
        {
            problems.Add("CARD_A_92");
        }
        // CARD_A_93
        if (Convert.ToDecimal(cardAccount.Score ?? 0) > 39m)
        {
            problems.Add("CARD_A_93");
        }
        // CARD_A_94
        if (Convert.ToDecimal(cardAccount.Amount ?? 0) < 5000m)
        {
            problems.Add("CARD_A_94");
        }
        // CARD_A_95
        if (Convert.ToDecimal(cardAccount.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CARD_A_95");
        }
        // CARD_A_96
        if (Convert.ToDecimal(cardAccount.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("CARD_A_96");
        }
        // CARD_A_97
        if (Convert.ToDecimal(cardAccount.Term ?? 0) > 31m)
        {
            problems.Add("CARD_A_97");
        }
        // CARD_A_98
        if (Convert.ToDecimal(cardAccount.Priority ?? 0) < 16m)
        {
            problems.Add("CARD_A_98");
        }
        return problems;
    }
}
