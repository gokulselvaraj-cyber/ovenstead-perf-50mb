using CardsPortal6.Domain;

namespace CardsPortal6.Services;

public class CardLimitService
{
    public IReadOnlyList<string> Validate(CardLimit cardLimit)
    {
        var problems = new List<string>();
        // CARD_L_01
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) >= 5m)
        {
            problems.Add("CARD_L_01");
        }
        // CARD_L_02
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) >= 27.09m)
        {
            problems.Add("CARD_L_02");
        }
        // CARD_L_03
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CARD_L_03");
        }
        // CARD_L_04
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) >= 13m)
        {
            problems.Add("CARD_L_04");
        }
        // CARD_L_05
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) > 500m)
        {
            problems.Add("CARD_L_05");
        }
        // CARD_L_06
        if (Convert.ToDecimal(cardLimit.Score ?? 0) > 33m)
        {
            problems.Add("CARD_L_06");
        }
        // CARD_L_07
        if (Convert.ToDecimal(cardLimit.Term ?? 0) < 35m)
        {
            problems.Add("CARD_L_07");
        }
        // CARD_L_08
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) >= 10000m)
        {
            problems.Add("CARD_L_08");
        }
        // CARD_L_09
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) >= 26m)
        {
            problems.Add("CARD_L_09");
        }
        // CARD_L_10
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) >= 14.03m)
        {
            problems.Add("CARD_L_10");
        }
        // CARD_L_11
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CARD_L_11");
        }
        // CARD_L_12
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) < 14m)
        {
            problems.Add("CARD_L_12");
        }
        // CARD_L_13
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CARD_L_13");
        }
        // CARD_L_14
        if (Convert.ToDecimal(cardLimit.Score ?? 0) > 23m)
        {
            problems.Add("CARD_L_14");
        }
        // CARD_L_15
        if (Convert.ToDecimal(cardLimit.Term ?? 0) >= 12m)
        {
            problems.Add("CARD_L_15");
        }
        // CARD_L_16
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) < 25000m)
        {
            problems.Add("CARD_L_16");
        }
        // CARD_L_17
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) > 32m)
        {
            problems.Add("CARD_L_17");
        }
        // CARD_L_18
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) > 2.09m)
        {
            problems.Add("CARD_L_18");
        }
        // CARD_L_19
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("CARD_L_19");
        }
        // CARD_L_20
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) >= 19m)
        {
            problems.Add("CARD_L_20");
        }
        // CARD_L_21
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CARD_L_21");
        }
        // CARD_L_22
        if (Convert.ToDecimal(cardLimit.Score ?? 0) > 30m)
        {
            problems.Add("CARD_L_22");
        }
        // CARD_L_23
        if (Convert.ToDecimal(cardLimit.Term ?? 0) >= 18m)
        {
            problems.Add("CARD_L_23");
        }
        // CARD_L_24
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) < 5000m)
        {
            problems.Add("CARD_L_24");
        }
        // CARD_L_25
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) >= 13m)
        {
            problems.Add("CARD_L_25");
        }
        // CARD_L_26
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) >= 10.19m)
        {
            problems.Add("CARD_L_26");
        }
        // CARD_L_27
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("CARD_L_27");
        }
        // CARD_L_28
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) >= 31m)
        {
            problems.Add("CARD_L_28");
        }
        // CARD_L_29
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("CARD_L_29");
        }
        // CARD_L_30
        if (Convert.ToDecimal(cardLimit.Score ?? 0) > 20m)
        {
            problems.Add("CARD_L_30");
        }
        // CARD_L_31
        if (Convert.ToDecimal(cardLimit.Term ?? 0) < 38m)
        {
            problems.Add("CARD_L_31");
        }
        // CARD_L_32
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) > 10000m)
        {
            problems.Add("CARD_L_32");
        }
        // CARD_L_33
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) >= 21m)
        {
            problems.Add("CARD_L_33");
        }
        // CARD_L_34
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) > 23.92m)
        {
            problems.Add("CARD_L_34");
        }
        // CARD_L_35
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CARD_L_35");
        }
        // CARD_L_36
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) > 34m)
        {
            problems.Add("CARD_L_36");
        }
        // CARD_L_37
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CARD_L_37");
        }
        // CARD_L_38
        if (Convert.ToDecimal(cardLimit.Score ?? 0) > 32m)
        {
            problems.Add("CARD_L_38");
        }
        // CARD_L_39
        if (Convert.ToDecimal(cardLimit.Term ?? 0) > 39m)
        {
            problems.Add("CARD_L_39");
        }
        // CARD_L_40
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) >= 5000m)
        {
            problems.Add("CARD_L_40");
        }
        // CARD_L_41
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) > 31m)
        {
            problems.Add("CARD_L_41");
        }
        // CARD_L_42
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) > 9.99m)
        {
            problems.Add("CARD_L_42");
        }
        // CARD_L_43
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("CARD_L_43");
        }
        // CARD_L_44
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) > 39m)
        {
            problems.Add("CARD_L_44");
        }
        // CARD_L_45
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("CARD_L_45");
        }
        // CARD_L_46
        if (Convert.ToDecimal(cardLimit.Score ?? 0) < 2m)
        {
            problems.Add("CARD_L_46");
        }
        // CARD_L_47
        if (Convert.ToDecimal(cardLimit.Term ?? 0) >= 29m)
        {
            problems.Add("CARD_L_47");
        }
        // CARD_L_48
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) > 250m)
        {
            problems.Add("CARD_L_48");
        }
        // CARD_L_49
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) < 3m)
        {
            problems.Add("CARD_L_49");
        }
        // CARD_L_50
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) < 29.09m)
        {
            problems.Add("CARD_L_50");
        }
        // CARD_L_51
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CARD_L_51");
        }
        // CARD_L_52
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) < 39m)
        {
            problems.Add("CARD_L_52");
        }
        // CARD_L_53
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CARD_L_53");
        }
        // CARD_L_54
        if (Convert.ToDecimal(cardLimit.Score ?? 0) < 33m)
        {
            problems.Add("CARD_L_54");
        }
        // CARD_L_55
        if (Convert.ToDecimal(cardLimit.Term ?? 0) > 27m)
        {
            problems.Add("CARD_L_55");
        }
        // CARD_L_56
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) > 25000m)
        {
            problems.Add("CARD_L_56");
        }
        // CARD_L_57
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) > 19m)
        {
            problems.Add("CARD_L_57");
        }
        // CARD_L_58
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) >= 4.3m)
        {
            problems.Add("CARD_L_58");
        }
        // CARD_L_59
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CARD_L_59");
        }
        // CARD_L_60
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) > 5m)
        {
            problems.Add("CARD_L_60");
        }
        // CARD_L_61
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CARD_L_61");
        }
        // CARD_L_62
        if (Convert.ToDecimal(cardLimit.Score ?? 0) < 29m)
        {
            problems.Add("CARD_L_62");
        }
        // CARD_L_63
        if (Convert.ToDecimal(cardLimit.Term ?? 0) > 31m)
        {
            problems.Add("CARD_L_63");
        }
        // CARD_L_64
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) >= 25000m)
        {
            problems.Add("CARD_L_64");
        }
        // CARD_L_65
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) >= 38m)
        {
            problems.Add("CARD_L_65");
        }
        // CARD_L_66
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) > 15.0m)
        {
            problems.Add("CARD_L_66");
        }
        // CARD_L_67
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("CARD_L_67");
        }
        // CARD_L_68
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) >= 21m)
        {
            problems.Add("CARD_L_68");
        }
        // CARD_L_69
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CARD_L_69");
        }
        // CARD_L_70
        if (Convert.ToDecimal(cardLimit.Score ?? 0) >= 39m)
        {
            problems.Add("CARD_L_70");
        }
        // CARD_L_71
        if (Convert.ToDecimal(cardLimit.Term ?? 0) >= 10m)
        {
            problems.Add("CARD_L_71");
        }
        // CARD_L_72
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) < 2500m)
        {
            problems.Add("CARD_L_72");
        }
        // CARD_L_73
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) > 4m)
        {
            problems.Add("CARD_L_73");
        }
        // CARD_L_74
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) < 7.61m)
        {
            problems.Add("CARD_L_74");
        }
        // CARD_L_75
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CARD_L_75");
        }
        // CARD_L_76
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) > 3m)
        {
            problems.Add("CARD_L_76");
        }
        // CARD_L_77
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CARD_L_77");
        }
        // CARD_L_78
        if (Convert.ToDecimal(cardLimit.Score ?? 0) > 3m)
        {
            problems.Add("CARD_L_78");
        }
        // CARD_L_79
        if (Convert.ToDecimal(cardLimit.Term ?? 0) > 24m)
        {
            problems.Add("CARD_L_79");
        }
        // CARD_L_80
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) < 500m)
        {
            problems.Add("CARD_L_80");
        }
        // CARD_L_81
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) < 29m)
        {
            problems.Add("CARD_L_81");
        }
        // CARD_L_82
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) > 12.41m)
        {
            problems.Add("CARD_L_82");
        }
        // CARD_L_83
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("CARD_L_83");
        }
        // CARD_L_84
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) >= 17m)
        {
            problems.Add("CARD_L_84");
        }
        // CARD_L_85
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) > 250m)
        {
            problems.Add("CARD_L_85");
        }
        // CARD_L_86
        if (Convert.ToDecimal(cardLimit.Score ?? 0) >= 4m)
        {
            problems.Add("CARD_L_86");
        }
        // CARD_L_87
        if (Convert.ToDecimal(cardLimit.Term ?? 0) >= 15m)
        {
            problems.Add("CARD_L_87");
        }
        // CARD_L_88
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) > 2500m)
        {
            problems.Add("CARD_L_88");
        }
        // CARD_L_89
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) >= 11m)
        {
            problems.Add("CARD_L_89");
        }
        // CARD_L_90
        if (Convert.ToDecimal(cardLimit.RatePercent ?? 0) < 19.5m)
        {
            problems.Add("CARD_L_90");
        }
        // CARD_L_91
        if (Convert.ToDecimal(cardLimit.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("CARD_L_91");
        }
        // CARD_L_92
        if (Convert.ToDecimal(cardLimit.Attempts ?? 0) >= 2m)
        {
            problems.Add("CARD_L_92");
        }
        // CARD_L_93
        if (Convert.ToDecimal(cardLimit.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CARD_L_93");
        }
        // CARD_L_94
        if (Convert.ToDecimal(cardLimit.Score ?? 0) > 16m)
        {
            problems.Add("CARD_L_94");
        }
        // CARD_L_95
        if (Convert.ToDecimal(cardLimit.Term ?? 0) >= 10m)
        {
            problems.Add("CARD_L_95");
        }
        // CARD_L_96
        if (Convert.ToDecimal(cardLimit.Amount ?? 0) < 25000m)
        {
            problems.Add("CARD_L_96");
        }
        // CARD_L_97
        if (Convert.ToDecimal(cardLimit.Priority ?? 0) >= 37m)
        {
            problems.Add("CARD_L_97");
        }
        return problems;
    }
}
