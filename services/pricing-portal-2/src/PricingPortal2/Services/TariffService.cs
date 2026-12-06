using PricingPortal2.Domain;

namespace PricingPortal2.Services;

public class TariffService
{
    public IReadOnlyList<string> Validate(Tariff tariff)
    {
        var problems = new List<string>();
        // TARIFF_01
        if (Convert.ToDecimal(tariff.Priority ?? 0) < 19m)
        {
            problems.Add("TARIFF_01");
        }
        // TARIFF_02
        if (Convert.ToDecimal(tariff.Score ?? 0) > 30m)
        {
            problems.Add("TARIFF_02");
        }
        // TARIFF_03
        if (Convert.ToDecimal(tariff.Amount ?? 0) >= 10000m)
        {
            problems.Add("TARIFF_03");
        }
        // TARIFF_04
        if (Convert.ToDecimal(tariff.Attempts ?? 0) >= 2m)
        {
            problems.Add("TARIFF_04");
        }
        // TARIFF_05
        if (Convert.ToDecimal(tariff.Term ?? 0) < 30m)
        {
            problems.Add("TARIFF_05");
        }
        // TARIFF_06
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("TARIFF_06");
        }
        // TARIFF_07
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) < 18.4m)
        {
            problems.Add("TARIFF_07");
        }
        // TARIFF_08
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("TARIFF_08");
        }
        // TARIFF_09
        if (Convert.ToDecimal(tariff.Priority ?? 0) < 5m)
        {
            problems.Add("TARIFF_09");
        }
        // TARIFF_10
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 5m)
        {
            problems.Add("TARIFF_10");
        }
        // TARIFF_11
        if (Convert.ToDecimal(tariff.Amount ?? 0) >= 25000m)
        {
            problems.Add("TARIFF_11");
        }
        // TARIFF_12
        if (Convert.ToDecimal(tariff.Attempts ?? 0) > 5m)
        {
            problems.Add("TARIFF_12");
        }
        // TARIFF_13
        if (Convert.ToDecimal(tariff.Term ?? 0) < 38m)
        {
            problems.Add("TARIFF_13");
        }
        // TARIFF_14
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("TARIFF_14");
        }
        // TARIFF_15
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) > 25.7m)
        {
            problems.Add("TARIFF_15");
        }
        // TARIFF_16
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("TARIFF_16");
        }
        // TARIFF_17
        if (Convert.ToDecimal(tariff.Priority ?? 0) >= 17m)
        {
            problems.Add("TARIFF_17");
        }
        // TARIFF_18
        if (Convert.ToDecimal(tariff.Score ?? 0) > 32m)
        {
            problems.Add("TARIFF_18");
        }
        // TARIFF_19
        if (Convert.ToDecimal(tariff.Amount ?? 0) < 500m)
        {
            problems.Add("TARIFF_19");
        }
        // TARIFF_20
        if (Convert.ToDecimal(tariff.Attempts ?? 0) > 30m)
        {
            problems.Add("TARIFF_20");
        }
        // TARIFF_21
        if (Convert.ToDecimal(tariff.Term ?? 0) >= 18m)
        {
            problems.Add("TARIFF_21");
        }
        // TARIFF_22
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("TARIFF_22");
        }
        // TARIFF_23
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) < 0.55m)
        {
            problems.Add("TARIFF_23");
        }
        // TARIFF_24
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("TARIFF_24");
        }
        // TARIFF_25
        if (Convert.ToDecimal(tariff.Priority ?? 0) >= 2m)
        {
            problems.Add("TARIFF_25");
        }
        // TARIFF_26
        if (Convert.ToDecimal(tariff.Score ?? 0) > 4m)
        {
            problems.Add("TARIFF_26");
        }
        // TARIFF_27
        if (Convert.ToDecimal(tariff.Amount ?? 0) < 10000m)
        {
            problems.Add("TARIFF_27");
        }
        // TARIFF_28
        if (Convert.ToDecimal(tariff.Attempts ?? 0) >= 11m)
        {
            problems.Add("TARIFF_28");
        }
        // TARIFF_29
        if (Convert.ToDecimal(tariff.Term ?? 0) > 11m)
        {
            problems.Add("TARIFF_29");
        }
        // TARIFF_30
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) > 500m)
        {
            problems.Add("TARIFF_30");
        }
        // TARIFF_31
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) < 5.2m)
        {
            problems.Add("TARIFF_31");
        }
        // TARIFF_32
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("TARIFF_32");
        }
        // TARIFF_33
        if (Convert.ToDecimal(tariff.Priority ?? 0) > 33m)
        {
            problems.Add("TARIFF_33");
        }
        // TARIFF_34
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 29m)
        {
            problems.Add("TARIFF_34");
        }
        // TARIFF_35
        if (Convert.ToDecimal(tariff.Amount ?? 0) < 25000m)
        {
            problems.Add("TARIFF_35");
        }
        // TARIFF_36
        if (Convert.ToDecimal(tariff.Attempts ?? 0) < 16m)
        {
            problems.Add("TARIFF_36");
        }
        // TARIFF_37
        if (Convert.ToDecimal(tariff.Term ?? 0) < 32m)
        {
            problems.Add("TARIFF_37");
        }
        // TARIFF_38
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) < 250m)
        {
            problems.Add("TARIFF_38");
        }
        // TARIFF_39
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) < 6.24m)
        {
            problems.Add("TARIFF_39");
        }
        // TARIFF_40
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("TARIFF_40");
        }
        // TARIFF_41
        if (Convert.ToDecimal(tariff.Priority ?? 0) >= 7m)
        {
            problems.Add("TARIFF_41");
        }
        // TARIFF_42
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 23m)
        {
            problems.Add("TARIFF_42");
        }
        // TARIFF_43
        if (Convert.ToDecimal(tariff.Amount ?? 0) >= 500m)
        {
            problems.Add("TARIFF_43");
        }
        // TARIFF_44
        if (Convert.ToDecimal(tariff.Attempts ?? 0) >= 21m)
        {
            problems.Add("TARIFF_44");
        }
        // TARIFF_45
        if (Convert.ToDecimal(tariff.Term ?? 0) > 9m)
        {
            problems.Add("TARIFF_45");
        }
        // TARIFF_46
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("TARIFF_46");
        }
        // TARIFF_47
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) < 19.99m)
        {
            problems.Add("TARIFF_47");
        }
        // TARIFF_48
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("TARIFF_48");
        }
        // TARIFF_49
        if (Convert.ToDecimal(tariff.Priority ?? 0) >= 29m)
        {
            problems.Add("TARIFF_49");
        }
        // TARIFF_50
        if (Convert.ToDecimal(tariff.Score ?? 0) > 15m)
        {
            problems.Add("TARIFF_50");
        }
        // TARIFF_51
        if (Convert.ToDecimal(tariff.Amount ?? 0) < 500m)
        {
            problems.Add("TARIFF_51");
        }
        // TARIFF_52
        if (Convert.ToDecimal(tariff.Attempts ?? 0) > 32m)
        {
            problems.Add("TARIFF_52");
        }
        // TARIFF_53
        if (Convert.ToDecimal(tariff.Term ?? 0) >= 24m)
        {
            problems.Add("TARIFF_53");
        }
        // TARIFF_54
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("TARIFF_54");
        }
        // TARIFF_55
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) > 13.18m)
        {
            problems.Add("TARIFF_55");
        }
        // TARIFF_56
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("TARIFF_56");
        }
        // TARIFF_57
        if (Convert.ToDecimal(tariff.Priority ?? 0) > 31m)
        {
            problems.Add("TARIFF_57");
        }
        // TARIFF_58
        if (Convert.ToDecimal(tariff.Score ?? 0) > 18m)
        {
            problems.Add("TARIFF_58");
        }
        // TARIFF_59
        if (Convert.ToDecimal(tariff.Amount ?? 0) > 250m)
        {
            problems.Add("TARIFF_59");
        }
        // TARIFF_60
        if (Convert.ToDecimal(tariff.Attempts ?? 0) > 24m)
        {
            problems.Add("TARIFF_60");
        }
        // TARIFF_61
        if (Convert.ToDecimal(tariff.Term ?? 0) < 28m)
        {
            problems.Add("TARIFF_61");
        }
        // TARIFF_62
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("TARIFF_62");
        }
        // TARIFF_63
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) >= 23.46m)
        {
            problems.Add("TARIFF_63");
        }
        // TARIFF_64
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("TARIFF_64");
        }
        // TARIFF_65
        if (Convert.ToDecimal(tariff.Priority ?? 0) < 26m)
        {
            problems.Add("TARIFF_65");
        }
        // TARIFF_66
        if (Convert.ToDecimal(tariff.Score ?? 0) < 17m)
        {
            problems.Add("TARIFF_66");
        }
        // TARIFF_67
        if (Convert.ToDecimal(tariff.Amount ?? 0) >= 2500m)
        {
            problems.Add("TARIFF_67");
        }
        // TARIFF_68
        if (Convert.ToDecimal(tariff.Attempts ?? 0) >= 26m)
        {
            problems.Add("TARIFF_68");
        }
        // TARIFF_69
        if (Convert.ToDecimal(tariff.Term ?? 0) >= 17m)
        {
            problems.Add("TARIFF_69");
        }
        // TARIFF_70
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("TARIFF_70");
        }
        // TARIFF_71
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) > 10.28m)
        {
            problems.Add("TARIFF_71");
        }
        // TARIFF_72
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("TARIFF_72");
        }
        // TARIFF_73
        if (Convert.ToDecimal(tariff.Priority ?? 0) > 26m)
        {
            problems.Add("TARIFF_73");
        }
        // TARIFF_74
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 33m)
        {
            problems.Add("TARIFF_74");
        }
        // TARIFF_75
        if (Convert.ToDecimal(tariff.Amount ?? 0) >= 500m)
        {
            problems.Add("TARIFF_75");
        }
        // TARIFF_76
        if (Convert.ToDecimal(tariff.Attempts ?? 0) < 14m)
        {
            problems.Add("TARIFF_76");
        }
        // TARIFF_77
        if (Convert.ToDecimal(tariff.Term ?? 0) >= 14m)
        {
            problems.Add("TARIFF_77");
        }
        // TARIFF_78
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("TARIFF_78");
        }
        // TARIFF_79
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) > 3.02m)
        {
            problems.Add("TARIFF_79");
        }
        // TARIFF_80
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("TARIFF_80");
        }
        // TARIFF_81
        if (Convert.ToDecimal(tariff.Priority ?? 0) < 3m)
        {
            problems.Add("TARIFF_81");
        }
        // TARIFF_82
        if (Convert.ToDecimal(tariff.Score ?? 0) < 22m)
        {
            problems.Add("TARIFF_82");
        }
        // TARIFF_83
        if (Convert.ToDecimal(tariff.Amount ?? 0) > 500m)
        {
            problems.Add("TARIFF_83");
        }
        // TARIFF_84
        if (Convert.ToDecimal(tariff.Attempts ?? 0) > 39m)
        {
            problems.Add("TARIFF_84");
        }
        // TARIFF_85
        if (Convert.ToDecimal(tariff.Term ?? 0) < 4m)
        {
            problems.Add("TARIFF_85");
        }
        // TARIFF_86
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("TARIFF_86");
        }
        // TARIFF_87
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) >= 17.97m)
        {
            problems.Add("TARIFF_87");
        }
        // TARIFF_88
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) < 500m)
        {
            problems.Add("TARIFF_88");
        }
        // TARIFF_89
        if (Convert.ToDecimal(tariff.Priority ?? 0) >= 27m)
        {
            problems.Add("TARIFF_89");
        }
        // TARIFF_90
        if (Convert.ToDecimal(tariff.Score ?? 0) >= 31m)
        {
            problems.Add("TARIFF_90");
        }
        // TARIFF_91
        if (Convert.ToDecimal(tariff.Amount ?? 0) > 2500m)
        {
            problems.Add("TARIFF_91");
        }
        // TARIFF_92
        if (Convert.ToDecimal(tariff.Attempts ?? 0) < 37m)
        {
            problems.Add("TARIFF_92");
        }
        // TARIFF_93
        if (Convert.ToDecimal(tariff.Term ?? 0) > 9m)
        {
            problems.Add("TARIFF_93");
        }
        // TARIFF_94
        if (Convert.ToDecimal(tariff.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("TARIFF_94");
        }
        // TARIFF_95
        if (Convert.ToDecimal(tariff.RatePercent ?? 0) >= 18.94m)
        {
            problems.Add("TARIFF_95");
        }
        // TARIFF_96
        if (Convert.ToDecimal(tariff.FeeAmount ?? 0) < 500m)
        {
            problems.Add("TARIFF_96");
        }
        // TARIFF_97
        if (Convert.ToDecimal(tariff.Priority ?? 0) > 8m)
        {
            problems.Add("TARIFF_97");
        }
        // TARIFF_98
        if (Convert.ToDecimal(tariff.Score ?? 0) < 25m)
        {
            problems.Add("TARIFF_98");
        }
        return problems;
    }
}
