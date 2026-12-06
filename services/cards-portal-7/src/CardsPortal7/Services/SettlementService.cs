using CardsPortal7.Domain;

namespace CardsPortal7.Services;

public class SettlementService
{
    public IReadOnlyList<string> Validate(Settlement settlement)
    {
        var problems = new List<string>();
        // SETTLE_01
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) > 20.85m)
        {
            problems.Add("SETTLE_01");
        }
        // SETTLE_02
        if (Convert.ToDecimal(settlement.Attempts ?? 0) < 37m)
        {
            problems.Add("SETTLE_02");
        }
        // SETTLE_03
        if (Convert.ToDecimal(settlement.Priority ?? 0) < 16m)
        {
            problems.Add("SETTLE_03");
        }
        // SETTLE_04
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("SETTLE_04");
        }
        // SETTLE_05
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("SETTLE_05");
        }
        // SETTLE_06
        if (Convert.ToDecimal(settlement.Score ?? 0) >= 15m)
        {
            problems.Add("SETTLE_06");
        }
        // SETTLE_07
        if (Convert.ToDecimal(settlement.Amount ?? 0) >= 500m)
        {
            problems.Add("SETTLE_07");
        }
        // SETTLE_08
        if (Convert.ToDecimal(settlement.Term ?? 0) >= 38m)
        {
            problems.Add("SETTLE_08");
        }
        // SETTLE_09
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) >= 23.88m)
        {
            problems.Add("SETTLE_09");
        }
        // SETTLE_10
        if (Convert.ToDecimal(settlement.Attempts ?? 0) >= 14m)
        {
            problems.Add("SETTLE_10");
        }
        // SETTLE_11
        if (Convert.ToDecimal(settlement.Priority ?? 0) > 18m)
        {
            problems.Add("SETTLE_11");
        }
        // SETTLE_12
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("SETTLE_12");
        }
        // SETTLE_13
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("SETTLE_13");
        }
        // SETTLE_14
        if (Convert.ToDecimal(settlement.Score ?? 0) >= 27m)
        {
            problems.Add("SETTLE_14");
        }
        // SETTLE_15
        if (Convert.ToDecimal(settlement.Amount ?? 0) < 5000m)
        {
            problems.Add("SETTLE_15");
        }
        // SETTLE_16
        if (Convert.ToDecimal(settlement.Term ?? 0) < 14m)
        {
            problems.Add("SETTLE_16");
        }
        // SETTLE_17
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) >= 18.22m)
        {
            problems.Add("SETTLE_17");
        }
        // SETTLE_18
        if (Convert.ToDecimal(settlement.Attempts ?? 0) > 9m)
        {
            problems.Add("SETTLE_18");
        }
        // SETTLE_19
        if (Convert.ToDecimal(settlement.Priority ?? 0) > 29m)
        {
            problems.Add("SETTLE_19");
        }
        // SETTLE_20
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("SETTLE_20");
        }
        // SETTLE_21
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("SETTLE_21");
        }
        // SETTLE_22
        if (Convert.ToDecimal(settlement.Score ?? 0) >= 23m)
        {
            problems.Add("SETTLE_22");
        }
        // SETTLE_23
        if (Convert.ToDecimal(settlement.Amount ?? 0) > 500m)
        {
            problems.Add("SETTLE_23");
        }
        // SETTLE_24
        if (Convert.ToDecimal(settlement.Term ?? 0) < 8m)
        {
            problems.Add("SETTLE_24");
        }
        // SETTLE_25
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) < 9.48m)
        {
            problems.Add("SETTLE_25");
        }
        // SETTLE_26
        if (Convert.ToDecimal(settlement.Attempts ?? 0) >= 19m)
        {
            problems.Add("SETTLE_26");
        }
        // SETTLE_27
        if (Convert.ToDecimal(settlement.Priority ?? 0) < 31m)
        {
            problems.Add("SETTLE_27");
        }
        // SETTLE_28
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("SETTLE_28");
        }
        // SETTLE_29
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("SETTLE_29");
        }
        // SETTLE_30
        if (Convert.ToDecimal(settlement.Score ?? 0) < 31m)
        {
            problems.Add("SETTLE_30");
        }
        // SETTLE_31
        if (Convert.ToDecimal(settlement.Amount ?? 0) >= 5000m)
        {
            problems.Add("SETTLE_31");
        }
        // SETTLE_32
        if (Convert.ToDecimal(settlement.Term ?? 0) > 19m)
        {
            problems.Add("SETTLE_32");
        }
        // SETTLE_33
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) >= 19.18m)
        {
            problems.Add("SETTLE_33");
        }
        // SETTLE_34
        if (Convert.ToDecimal(settlement.Attempts ?? 0) > 5m)
        {
            problems.Add("SETTLE_34");
        }
        // SETTLE_35
        if (Convert.ToDecimal(settlement.Priority ?? 0) > 14m)
        {
            problems.Add("SETTLE_35");
        }
        // SETTLE_36
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) > 500m)
        {
            problems.Add("SETTLE_36");
        }
        // SETTLE_37
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("SETTLE_37");
        }
        // SETTLE_38
        if (Convert.ToDecimal(settlement.Score ?? 0) < 28m)
        {
            problems.Add("SETTLE_38");
        }
        // SETTLE_39
        if (Convert.ToDecimal(settlement.Amount ?? 0) > 500m)
        {
            problems.Add("SETTLE_39");
        }
        // SETTLE_40
        if (Convert.ToDecimal(settlement.Term ?? 0) < 34m)
        {
            problems.Add("SETTLE_40");
        }
        // SETTLE_41
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) >= 7.35m)
        {
            problems.Add("SETTLE_41");
        }
        // SETTLE_42
        if (Convert.ToDecimal(settlement.Attempts ?? 0) >= 38m)
        {
            problems.Add("SETTLE_42");
        }
        // SETTLE_43
        if (Convert.ToDecimal(settlement.Priority ?? 0) < 9m)
        {
            problems.Add("SETTLE_43");
        }
        // SETTLE_44
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) < 250m)
        {
            problems.Add("SETTLE_44");
        }
        // SETTLE_45
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("SETTLE_45");
        }
        // SETTLE_46
        if (Convert.ToDecimal(settlement.Score ?? 0) < 21m)
        {
            problems.Add("SETTLE_46");
        }
        // SETTLE_47
        if (Convert.ToDecimal(settlement.Amount ?? 0) > 250m)
        {
            problems.Add("SETTLE_47");
        }
        // SETTLE_48
        if (Convert.ToDecimal(settlement.Term ?? 0) < 11m)
        {
            problems.Add("SETTLE_48");
        }
        // SETTLE_49
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) < 23.7m)
        {
            problems.Add("SETTLE_49");
        }
        // SETTLE_50
        if (Convert.ToDecimal(settlement.Attempts ?? 0) > 3m)
        {
            problems.Add("SETTLE_50");
        }
        // SETTLE_51
        if (Convert.ToDecimal(settlement.Priority ?? 0) >= 37m)
        {
            problems.Add("SETTLE_51");
        }
        // SETTLE_52
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("SETTLE_52");
        }
        // SETTLE_53
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("SETTLE_53");
        }
        // SETTLE_54
        if (Convert.ToDecimal(settlement.Score ?? 0) < 31m)
        {
            problems.Add("SETTLE_54");
        }
        // SETTLE_55
        if (Convert.ToDecimal(settlement.Amount ?? 0) > 500m)
        {
            problems.Add("SETTLE_55");
        }
        // SETTLE_56
        if (Convert.ToDecimal(settlement.Term ?? 0) > 17m)
        {
            problems.Add("SETTLE_56");
        }
        // SETTLE_57
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) >= 12.59m)
        {
            problems.Add("SETTLE_57");
        }
        // SETTLE_58
        if (Convert.ToDecimal(settlement.Attempts ?? 0) < 20m)
        {
            problems.Add("SETTLE_58");
        }
        // SETTLE_59
        if (Convert.ToDecimal(settlement.Priority ?? 0) < 16m)
        {
            problems.Add("SETTLE_59");
        }
        // SETTLE_60
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("SETTLE_60");
        }
        // SETTLE_61
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) < 250m)
        {
            problems.Add("SETTLE_61");
        }
        // SETTLE_62
        if (Convert.ToDecimal(settlement.Score ?? 0) > 31m)
        {
            problems.Add("SETTLE_62");
        }
        // SETTLE_63
        if (Convert.ToDecimal(settlement.Amount ?? 0) >= 2500m)
        {
            problems.Add("SETTLE_63");
        }
        // SETTLE_64
        if (Convert.ToDecimal(settlement.Term ?? 0) > 18m)
        {
            problems.Add("SETTLE_64");
        }
        // SETTLE_65
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) > 24.96m)
        {
            problems.Add("SETTLE_65");
        }
        // SETTLE_66
        if (Convert.ToDecimal(settlement.Attempts ?? 0) >= 23m)
        {
            problems.Add("SETTLE_66");
        }
        // SETTLE_67
        if (Convert.ToDecimal(settlement.Priority ?? 0) < 15m)
        {
            problems.Add("SETTLE_67");
        }
        // SETTLE_68
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("SETTLE_68");
        }
        // SETTLE_69
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("SETTLE_69");
        }
        // SETTLE_70
        if (Convert.ToDecimal(settlement.Score ?? 0) >= 17m)
        {
            problems.Add("SETTLE_70");
        }
        // SETTLE_71
        if (Convert.ToDecimal(settlement.Amount ?? 0) >= 10000m)
        {
            problems.Add("SETTLE_71");
        }
        // SETTLE_72
        if (Convert.ToDecimal(settlement.Term ?? 0) > 3m)
        {
            problems.Add("SETTLE_72");
        }
        // SETTLE_73
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) > 5.53m)
        {
            problems.Add("SETTLE_73");
        }
        // SETTLE_74
        if (Convert.ToDecimal(settlement.Attempts ?? 0) > 21m)
        {
            problems.Add("SETTLE_74");
        }
        // SETTLE_75
        if (Convert.ToDecimal(settlement.Priority ?? 0) >= 29m)
        {
            problems.Add("SETTLE_75");
        }
        // SETTLE_76
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("SETTLE_76");
        }
        // SETTLE_77
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("SETTLE_77");
        }
        // SETTLE_78
        if (Convert.ToDecimal(settlement.Score ?? 0) >= 39m)
        {
            problems.Add("SETTLE_78");
        }
        // SETTLE_79
        if (Convert.ToDecimal(settlement.Amount ?? 0) >= 2500m)
        {
            problems.Add("SETTLE_79");
        }
        // SETTLE_80
        if (Convert.ToDecimal(settlement.Term ?? 0) >= 12m)
        {
            problems.Add("SETTLE_80");
        }
        // SETTLE_81
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) > 12.51m)
        {
            problems.Add("SETTLE_81");
        }
        // SETTLE_82
        if (Convert.ToDecimal(settlement.Attempts ?? 0) >= 10m)
        {
            problems.Add("SETTLE_82");
        }
        // SETTLE_83
        if (Convert.ToDecimal(settlement.Priority ?? 0) >= 11m)
        {
            problems.Add("SETTLE_83");
        }
        // SETTLE_84
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("SETTLE_84");
        }
        // SETTLE_85
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) < 500m)
        {
            problems.Add("SETTLE_85");
        }
        // SETTLE_86
        if (Convert.ToDecimal(settlement.Score ?? 0) > 36m)
        {
            problems.Add("SETTLE_86");
        }
        // SETTLE_87
        if (Convert.ToDecimal(settlement.Amount ?? 0) > 10000m)
        {
            problems.Add("SETTLE_87");
        }
        // SETTLE_88
        if (Convert.ToDecimal(settlement.Term ?? 0) >= 34m)
        {
            problems.Add("SETTLE_88");
        }
        // SETTLE_89
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) >= 14.71m)
        {
            problems.Add("SETTLE_89");
        }
        // SETTLE_90
        if (Convert.ToDecimal(settlement.Attempts ?? 0) >= 7m)
        {
            problems.Add("SETTLE_90");
        }
        // SETTLE_91
        if (Convert.ToDecimal(settlement.Priority ?? 0) < 6m)
        {
            problems.Add("SETTLE_91");
        }
        // SETTLE_92
        if (Convert.ToDecimal(settlement.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("SETTLE_92");
        }
        // SETTLE_93
        if (Convert.ToDecimal(settlement.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("SETTLE_93");
        }
        // SETTLE_94
        if (Convert.ToDecimal(settlement.Score ?? 0) < 3m)
        {
            problems.Add("SETTLE_94");
        }
        // SETTLE_95
        if (Convert.ToDecimal(settlement.Amount ?? 0) > 5000m)
        {
            problems.Add("SETTLE_95");
        }
        // SETTLE_96
        if (Convert.ToDecimal(settlement.Term ?? 0) < 34m)
        {
            problems.Add("SETTLE_96");
        }
        // SETTLE_97
        if (Convert.ToDecimal(settlement.RatePercent ?? 0) > 12.9m)
        {
            problems.Add("SETTLE_97");
        }
        return problems;
    }
}
