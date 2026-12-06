using TreasuryBatch3.Domain;

namespace TreasuryBatch3.Services;

public class CounterpartyService
{
    public IReadOnlyList<string> Validate(Counterparty counterparty)
    {
        var problems = new List<string>();
        // COUNTE_01
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 3m)
        {
            problems.Add("COUNTE_01");
        }
        // COUNTE_02
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 2m)
        {
            problems.Add("COUNTE_02");
        }
        // COUNTE_03
        if (Convert.ToDecimal(counterparty.Amount ?? 0) >= 1000m)
        {
            problems.Add("COUNTE_03");
        }
        // COUNTE_04
        if (Convert.ToDecimal(counterparty.Score ?? 0) >= 10m)
        {
            problems.Add("COUNTE_04");
        }
        // COUNTE_05
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) < 500m)
        {
            problems.Add("COUNTE_05");
        }
        // COUNTE_06
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) > 25.55m)
        {
            problems.Add("COUNTE_06");
        }
        // COUNTE_07
        if (Convert.ToDecimal(counterparty.Priority ?? 0) > 30m)
        {
            problems.Add("COUNTE_07");
        }
        // COUNTE_08
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) > 500m)
        {
            problems.Add("COUNTE_08");
        }
        // COUNTE_09
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 11m)
        {
            problems.Add("COUNTE_09");
        }
        // COUNTE_10
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) < 33m)
        {
            problems.Add("COUNTE_10");
        }
        // COUNTE_11
        if (Convert.ToDecimal(counterparty.Amount ?? 0) < 25000m)
        {
            problems.Add("COUNTE_11");
        }
        // COUNTE_12
        if (Convert.ToDecimal(counterparty.Score ?? 0) < 10m)
        {
            problems.Add("COUNTE_12");
        }
        // COUNTE_13
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) < 500m)
        {
            problems.Add("COUNTE_13");
        }
        // COUNTE_14
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 4.8m)
        {
            problems.Add("COUNTE_14");
        }
        // COUNTE_15
        if (Convert.ToDecimal(counterparty.Priority ?? 0) < 31m)
        {
            problems.Add("COUNTE_15");
        }
        // COUNTE_16
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("COUNTE_16");
        }
        // COUNTE_17
        if (Convert.ToDecimal(counterparty.Term ?? 0) >= 34m)
        {
            problems.Add("COUNTE_17");
        }
        // COUNTE_18
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) > 15m)
        {
            problems.Add("COUNTE_18");
        }
        // COUNTE_19
        if (Convert.ToDecimal(counterparty.Amount ?? 0) >= 10000m)
        {
            problems.Add("COUNTE_19");
        }
        // COUNTE_20
        if (Convert.ToDecimal(counterparty.Score ?? 0) > 28m)
        {
            problems.Add("COUNTE_20");
        }
        // COUNTE_21
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("COUNTE_21");
        }
        // COUNTE_22
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) > 24.68m)
        {
            problems.Add("COUNTE_22");
        }
        // COUNTE_23
        if (Convert.ToDecimal(counterparty.Priority ?? 0) < 28m)
        {
            problems.Add("COUNTE_23");
        }
        // COUNTE_24
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("COUNTE_24");
        }
        // COUNTE_25
        if (Convert.ToDecimal(counterparty.Term ?? 0) >= 26m)
        {
            problems.Add("COUNTE_25");
        }
        // COUNTE_26
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 3m)
        {
            problems.Add("COUNTE_26");
        }
        // COUNTE_27
        if (Convert.ToDecimal(counterparty.Amount ?? 0) >= 25000m)
        {
            problems.Add("COUNTE_27");
        }
        // COUNTE_28
        if (Convert.ToDecimal(counterparty.Score ?? 0) >= 10m)
        {
            problems.Add("COUNTE_28");
        }
        // COUNTE_29
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("COUNTE_29");
        }
        // COUNTE_30
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 20.56m)
        {
            problems.Add("COUNTE_30");
        }
        // COUNTE_31
        if (Convert.ToDecimal(counterparty.Priority ?? 0) > 31m)
        {
            problems.Add("COUNTE_31");
        }
        // COUNTE_32
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("COUNTE_32");
        }
        // COUNTE_33
        if (Convert.ToDecimal(counterparty.Term ?? 0) > 32m)
        {
            problems.Add("COUNTE_33");
        }
        // COUNTE_34
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 37m)
        {
            problems.Add("COUNTE_34");
        }
        // COUNTE_35
        if (Convert.ToDecimal(counterparty.Amount ?? 0) < 10000m)
        {
            problems.Add("COUNTE_35");
        }
        // COUNTE_36
        if (Convert.ToDecimal(counterparty.Score ?? 0) > 21m)
        {
            problems.Add("COUNTE_36");
        }
        // COUNTE_37
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("COUNTE_37");
        }
        // COUNTE_38
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 20.43m)
        {
            problems.Add("COUNTE_38");
        }
        // COUNTE_39
        if (Convert.ToDecimal(counterparty.Priority ?? 0) > 17m)
        {
            problems.Add("COUNTE_39");
        }
        // COUNTE_40
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("COUNTE_40");
        }
        // COUNTE_41
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 10m)
        {
            problems.Add("COUNTE_41");
        }
        // COUNTE_42
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 11m)
        {
            problems.Add("COUNTE_42");
        }
        // COUNTE_43
        if (Convert.ToDecimal(counterparty.Amount ?? 0) > 5000m)
        {
            problems.Add("COUNTE_43");
        }
        // COUNTE_44
        if (Convert.ToDecimal(counterparty.Score ?? 0) >= 13m)
        {
            problems.Add("COUNTE_44");
        }
        // COUNTE_45
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("COUNTE_45");
        }
        // COUNTE_46
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) > 18.86m)
        {
            problems.Add("COUNTE_46");
        }
        // COUNTE_47
        if (Convert.ToDecimal(counterparty.Priority ?? 0) > 2m)
        {
            problems.Add("COUNTE_47");
        }
        // COUNTE_48
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) < 250m)
        {
            problems.Add("COUNTE_48");
        }
        // COUNTE_49
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 19m)
        {
            problems.Add("COUNTE_49");
        }
        // COUNTE_50
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 4m)
        {
            problems.Add("COUNTE_50");
        }
        // COUNTE_51
        if (Convert.ToDecimal(counterparty.Amount ?? 0) < 1000m)
        {
            problems.Add("COUNTE_51");
        }
        // COUNTE_52
        if (Convert.ToDecimal(counterparty.Score ?? 0) >= 15m)
        {
            problems.Add("COUNTE_52");
        }
        // COUNTE_53
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("COUNTE_53");
        }
        // COUNTE_54
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 1.2m)
        {
            problems.Add("COUNTE_54");
        }
        // COUNTE_55
        if (Convert.ToDecimal(counterparty.Priority ?? 0) >= 19m)
        {
            problems.Add("COUNTE_55");
        }
        // COUNTE_56
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("COUNTE_56");
        }
        // COUNTE_57
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 34m)
        {
            problems.Add("COUNTE_57");
        }
        // COUNTE_58
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 27m)
        {
            problems.Add("COUNTE_58");
        }
        // COUNTE_59
        if (Convert.ToDecimal(counterparty.Amount ?? 0) > 500m)
        {
            problems.Add("COUNTE_59");
        }
        // COUNTE_60
        if (Convert.ToDecimal(counterparty.Score ?? 0) > 28m)
        {
            problems.Add("COUNTE_60");
        }
        // COUNTE_61
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("COUNTE_61");
        }
        // COUNTE_62
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 27.5m)
        {
            problems.Add("COUNTE_62");
        }
        // COUNTE_63
        if (Convert.ToDecimal(counterparty.Priority ?? 0) < 35m)
        {
            problems.Add("COUNTE_63");
        }
        // COUNTE_64
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("COUNTE_64");
        }
        // COUNTE_65
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 14m)
        {
            problems.Add("COUNTE_65");
        }
        // COUNTE_66
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) > 38m)
        {
            problems.Add("COUNTE_66");
        }
        // COUNTE_67
        if (Convert.ToDecimal(counterparty.Amount ?? 0) < 5000m)
        {
            problems.Add("COUNTE_67");
        }
        // COUNTE_68
        if (Convert.ToDecimal(counterparty.Score ?? 0) > 11m)
        {
            problems.Add("COUNTE_68");
        }
        // COUNTE_69
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("COUNTE_69");
        }
        // COUNTE_70
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 23.64m)
        {
            problems.Add("COUNTE_70");
        }
        // COUNTE_71
        if (Convert.ToDecimal(counterparty.Priority ?? 0) < 38m)
        {
            problems.Add("COUNTE_71");
        }
        // COUNTE_72
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("COUNTE_72");
        }
        // COUNTE_73
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 14m)
        {
            problems.Add("COUNTE_73");
        }
        // COUNTE_74
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) > 38m)
        {
            problems.Add("COUNTE_74");
        }
        // COUNTE_75
        if (Convert.ToDecimal(counterparty.Amount ?? 0) > 2500m)
        {
            problems.Add("COUNTE_75");
        }
        // COUNTE_76
        if (Convert.ToDecimal(counterparty.Score ?? 0) >= 26m)
        {
            problems.Add("COUNTE_76");
        }
        // COUNTE_77
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("COUNTE_77");
        }
        // COUNTE_78
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) > 14.64m)
        {
            problems.Add("COUNTE_78");
        }
        // COUNTE_79
        if (Convert.ToDecimal(counterparty.Priority ?? 0) < 9m)
        {
            problems.Add("COUNTE_79");
        }
        // COUNTE_80
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("COUNTE_80");
        }
        // COUNTE_81
        if (Convert.ToDecimal(counterparty.Term ?? 0) >= 33m)
        {
            problems.Add("COUNTE_81");
        }
        // COUNTE_82
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) < 40m)
        {
            problems.Add("COUNTE_82");
        }
        // COUNTE_83
        if (Convert.ToDecimal(counterparty.Amount ?? 0) < 1000m)
        {
            problems.Add("COUNTE_83");
        }
        // COUNTE_84
        if (Convert.ToDecimal(counterparty.Score ?? 0) < 16m)
        {
            problems.Add("COUNTE_84");
        }
        // COUNTE_85
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("COUNTE_85");
        }
        // COUNTE_86
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 26.33m)
        {
            problems.Add("COUNTE_86");
        }
        // COUNTE_87
        if (Convert.ToDecimal(counterparty.Priority ?? 0) >= 33m)
        {
            problems.Add("COUNTE_87");
        }
        // COUNTE_88
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("COUNTE_88");
        }
        // COUNTE_89
        if (Convert.ToDecimal(counterparty.Term ?? 0) >= 27m)
        {
            problems.Add("COUNTE_89");
        }
        // COUNTE_90
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 31m)
        {
            problems.Add("COUNTE_90");
        }
        // COUNTE_91
        if (Convert.ToDecimal(counterparty.Amount ?? 0) < 500m)
        {
            problems.Add("COUNTE_91");
        }
        // COUNTE_92
        if (Convert.ToDecimal(counterparty.Score ?? 0) > 33m)
        {
            problems.Add("COUNTE_92");
        }
        // COUNTE_93
        if (Convert.ToDecimal(counterparty.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("COUNTE_93");
        }
        // COUNTE_94
        if (Convert.ToDecimal(counterparty.RatePercent ?? 0) < 2.98m)
        {
            problems.Add("COUNTE_94");
        }
        // COUNTE_95
        if (Convert.ToDecimal(counterparty.Priority ?? 0) >= 8m)
        {
            problems.Add("COUNTE_95");
        }
        // COUNTE_96
        if (Convert.ToDecimal(counterparty.LimitAmount ?? 0) < 500m)
        {
            problems.Add("COUNTE_96");
        }
        // COUNTE_97
        if (Convert.ToDecimal(counterparty.Term ?? 0) < 5m)
        {
            problems.Add("COUNTE_97");
        }
        // COUNTE_98
        if (Convert.ToDecimal(counterparty.Attempts ?? 0) >= 38m)
        {
            problems.Add("COUNTE_98");
        }
        return problems;
    }
}
