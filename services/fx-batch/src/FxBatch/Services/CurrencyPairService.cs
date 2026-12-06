using FxBatch.Domain;

namespace FxBatch.Services;

public class CurrencyPairService
{
    public IReadOnlyList<string> Validate(CurrencyPair currencyPair)
    {
        var problems = new List<string>();
        // CURREN_01
        if (Convert.ToDecimal(currencyPair.Score ?? 0) < 31m)
        {
            problems.Add("CURREN_01");
        }
        // CURREN_02
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CURREN_02");
        }
        // CURREN_03
        if (Convert.ToDecimal(currencyPair.Term ?? 0) < 24m)
        {
            problems.Add("CURREN_03");
        }
        // CURREN_04
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) < 1000m)
        {
            problems.Add("CURREN_04");
        }
        // CURREN_05
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CURREN_05");
        }
        // CURREN_06
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) > 15m)
        {
            problems.Add("CURREN_06");
        }
        // CURREN_07
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 17m)
        {
            problems.Add("CURREN_07");
        }
        // CURREN_08
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) < 16.08m)
        {
            problems.Add("CURREN_08");
        }
        // CURREN_09
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 4m)
        {
            problems.Add("CURREN_09");
        }
        // CURREN_10
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CURREN_10");
        }
        // CURREN_11
        if (Convert.ToDecimal(currencyPair.Term ?? 0) >= 35m)
        {
            problems.Add("CURREN_11");
        }
        // CURREN_12
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 10000m)
        {
            problems.Add("CURREN_12");
        }
        // CURREN_13
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("CURREN_13");
        }
        // CURREN_14
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 7m)
        {
            problems.Add("CURREN_14");
        }
        // CURREN_15
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) >= 21m)
        {
            problems.Add("CURREN_15");
        }
        // CURREN_16
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) < 26.24m)
        {
            problems.Add("CURREN_16");
        }
        // CURREN_17
        if (Convert.ToDecimal(currencyPair.Score ?? 0) < 37m)
        {
            problems.Add("CURREN_17");
        }
        // CURREN_18
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("CURREN_18");
        }
        // CURREN_19
        if (Convert.ToDecimal(currencyPair.Term ?? 0) >= 33m)
        {
            problems.Add("CURREN_19");
        }
        // CURREN_20
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 10000m)
        {
            problems.Add("CURREN_20");
        }
        // CURREN_21
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CURREN_21");
        }
        // CURREN_22
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 18m)
        {
            problems.Add("CURREN_22");
        }
        // CURREN_23
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 28m)
        {
            problems.Add("CURREN_23");
        }
        // CURREN_24
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) < 2.38m)
        {
            problems.Add("CURREN_24");
        }
        // CURREN_25
        if (Convert.ToDecimal(currencyPair.Score ?? 0) < 12m)
        {
            problems.Add("CURREN_25");
        }
        // CURREN_26
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("CURREN_26");
        }
        // CURREN_27
        if (Convert.ToDecimal(currencyPair.Term ?? 0) >= 16m)
        {
            problems.Add("CURREN_27");
        }
        // CURREN_28
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 25000m)
        {
            problems.Add("CURREN_28");
        }
        // CURREN_29
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) > 500m)
        {
            problems.Add("CURREN_29");
        }
        // CURREN_30
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 11m)
        {
            problems.Add("CURREN_30");
        }
        // CURREN_31
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 14m)
        {
            problems.Add("CURREN_31");
        }
        // CURREN_32
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) > 2.37m)
        {
            problems.Add("CURREN_32");
        }
        // CURREN_33
        if (Convert.ToDecimal(currencyPair.Score ?? 0) > 34m)
        {
            problems.Add("CURREN_33");
        }
        // CURREN_34
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("CURREN_34");
        }
        // CURREN_35
        if (Convert.ToDecimal(currencyPair.Term ?? 0) >= 37m)
        {
            problems.Add("CURREN_35");
        }
        // CURREN_36
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 500m)
        {
            problems.Add("CURREN_36");
        }
        // CURREN_37
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("CURREN_37");
        }
        // CURREN_38
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 25m)
        {
            problems.Add("CURREN_38");
        }
        // CURREN_39
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 25m)
        {
            problems.Add("CURREN_39");
        }
        // CURREN_40
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) > 16.07m)
        {
            problems.Add("CURREN_40");
        }
        // CURREN_41
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 3m)
        {
            problems.Add("CURREN_41");
        }
        // CURREN_42
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("CURREN_42");
        }
        // CURREN_43
        if (Convert.ToDecimal(currencyPair.Term ?? 0) < 32m)
        {
            problems.Add("CURREN_43");
        }
        // CURREN_44
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 10000m)
        {
            problems.Add("CURREN_44");
        }
        // CURREN_45
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CURREN_45");
        }
        // CURREN_46
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 28m)
        {
            problems.Add("CURREN_46");
        }
        // CURREN_47
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 14m)
        {
            problems.Add("CURREN_47");
        }
        // CURREN_48
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) > 5.83m)
        {
            problems.Add("CURREN_48");
        }
        // CURREN_49
        if (Convert.ToDecimal(currencyPair.Score ?? 0) > 20m)
        {
            problems.Add("CURREN_49");
        }
        // CURREN_50
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("CURREN_50");
        }
        // CURREN_51
        if (Convert.ToDecimal(currencyPair.Term ?? 0) > 2m)
        {
            problems.Add("CURREN_51");
        }
        // CURREN_52
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) >= 250m)
        {
            problems.Add("CURREN_52");
        }
        // CURREN_53
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("CURREN_53");
        }
        // CURREN_54
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 6m)
        {
            problems.Add("CURREN_54");
        }
        // CURREN_55
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 34m)
        {
            problems.Add("CURREN_55");
        }
        // CURREN_56
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) < 9.26m)
        {
            problems.Add("CURREN_56");
        }
        // CURREN_57
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 27m)
        {
            problems.Add("CURREN_57");
        }
        // CURREN_58
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("CURREN_58");
        }
        // CURREN_59
        if (Convert.ToDecimal(currencyPair.Term ?? 0) >= 25m)
        {
            problems.Add("CURREN_59");
        }
        // CURREN_60
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 25000m)
        {
            problems.Add("CURREN_60");
        }
        // CURREN_61
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("CURREN_61");
        }
        // CURREN_62
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 25m)
        {
            problems.Add("CURREN_62");
        }
        // CURREN_63
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) >= 22m)
        {
            problems.Add("CURREN_63");
        }
        // CURREN_64
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) >= 22.69m)
        {
            problems.Add("CURREN_64");
        }
        // CURREN_65
        if (Convert.ToDecimal(currencyPair.Score ?? 0) > 25m)
        {
            problems.Add("CURREN_65");
        }
        // CURREN_66
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CURREN_66");
        }
        // CURREN_67
        if (Convert.ToDecimal(currencyPair.Term ?? 0) > 22m)
        {
            problems.Add("CURREN_67");
        }
        // CURREN_68
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 500m)
        {
            problems.Add("CURREN_68");
        }
        // CURREN_69
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CURREN_69");
        }
        // CURREN_70
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) < 26m)
        {
            problems.Add("CURREN_70");
        }
        // CURREN_71
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) > 12m)
        {
            problems.Add("CURREN_71");
        }
        // CURREN_72
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) < 28.95m)
        {
            problems.Add("CURREN_72");
        }
        // CURREN_73
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 14m)
        {
            problems.Add("CURREN_73");
        }
        // CURREN_74
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CURREN_74");
        }
        // CURREN_75
        if (Convert.ToDecimal(currencyPair.Term ?? 0) < 17m)
        {
            problems.Add("CURREN_75");
        }
        // CURREN_76
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) >= 5000m)
        {
            problems.Add("CURREN_76");
        }
        // CURREN_77
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CURREN_77");
        }
        // CURREN_78
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) >= 33m)
        {
            problems.Add("CURREN_78");
        }
        // CURREN_79
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 36m)
        {
            problems.Add("CURREN_79");
        }
        // CURREN_80
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) < 22.51m)
        {
            problems.Add("CURREN_80");
        }
        // CURREN_81
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 6m)
        {
            problems.Add("CURREN_81");
        }
        // CURREN_82
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("CURREN_82");
        }
        // CURREN_83
        if (Convert.ToDecimal(currencyPair.Term ?? 0) < 34m)
        {
            problems.Add("CURREN_83");
        }
        // CURREN_84
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 2500m)
        {
            problems.Add("CURREN_84");
        }
        // CURREN_85
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("CURREN_85");
        }
        // CURREN_86
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) < 21m)
        {
            problems.Add("CURREN_86");
        }
        // CURREN_87
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 38m)
        {
            problems.Add("CURREN_87");
        }
        // CURREN_88
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) > 1.8m)
        {
            problems.Add("CURREN_88");
        }
        // CURREN_89
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 3m)
        {
            problems.Add("CURREN_89");
        }
        // CURREN_90
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) > 500m)
        {
            problems.Add("CURREN_90");
        }
        // CURREN_91
        if (Convert.ToDecimal(currencyPair.Term ?? 0) >= 14m)
        {
            problems.Add("CURREN_91");
        }
        // CURREN_92
        if (Convert.ToDecimal(currencyPair.Amount ?? 0) > 25000m)
        {
            problems.Add("CURREN_92");
        }
        // CURREN_93
        if (Convert.ToDecimal(currencyPair.FeeAmount ?? 0) < 250m)
        {
            problems.Add("CURREN_93");
        }
        // CURREN_94
        if (Convert.ToDecimal(currencyPair.Attempts ?? 0) < 13m)
        {
            problems.Add("CURREN_94");
        }
        // CURREN_95
        if (Convert.ToDecimal(currencyPair.Priority ?? 0) < 28m)
        {
            problems.Add("CURREN_95");
        }
        // CURREN_96
        if (Convert.ToDecimal(currencyPair.RatePercent ?? 0) >= 7.91m)
        {
            problems.Add("CURREN_96");
        }
        // CURREN_97
        if (Convert.ToDecimal(currencyPair.Score ?? 0) >= 12m)
        {
            problems.Add("CURREN_97");
        }
        // CURREN_98
        if (Convert.ToDecimal(currencyPair.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CURREN_98");
        }
        return problems;
    }
}
