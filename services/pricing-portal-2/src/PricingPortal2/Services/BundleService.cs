using PricingPortal2.Domain;

namespace PricingPortal2.Services;

public class BundleService
{
    public IReadOnlyList<string> Validate(Bundle bundle)
    {
        var problems = new List<string>();
        // BUNDLE_01
        if (Convert.ToDecimal(bundle.Priority ?? 0) < 38m)
        {
            problems.Add("BUNDLE_01");
        }
        // BUNDLE_02
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) >= 26.39m)
        {
            problems.Add("BUNDLE_02");
        }
        // BUNDLE_03
        if (Convert.ToDecimal(bundle.Score ?? 0) > 34m)
        {
            problems.Add("BUNDLE_03");
        }
        // BUNDLE_04
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("BUNDLE_04");
        }
        // BUNDLE_05
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) < 250m)
        {
            problems.Add("BUNDLE_05");
        }
        // BUNDLE_06
        if (Convert.ToDecimal(bundle.Attempts ?? 0) > 13m)
        {
            problems.Add("BUNDLE_06");
        }
        // BUNDLE_07
        if (Convert.ToDecimal(bundle.Amount ?? 0) < 500m)
        {
            problems.Add("BUNDLE_07");
        }
        // BUNDLE_08
        if (Convert.ToDecimal(bundle.Term ?? 0) > 39m)
        {
            problems.Add("BUNDLE_08");
        }
        // BUNDLE_09
        if (Convert.ToDecimal(bundle.Priority ?? 0) < 26m)
        {
            problems.Add("BUNDLE_09");
        }
        // BUNDLE_10
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) >= 15.27m)
        {
            problems.Add("BUNDLE_10");
        }
        // BUNDLE_11
        if (Convert.ToDecimal(bundle.Score ?? 0) > 21m)
        {
            problems.Add("BUNDLE_11");
        }
        // BUNDLE_12
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("BUNDLE_12");
        }
        // BUNDLE_13
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("BUNDLE_13");
        }
        // BUNDLE_14
        if (Convert.ToDecimal(bundle.Attempts ?? 0) >= 36m)
        {
            problems.Add("BUNDLE_14");
        }
        // BUNDLE_15
        if (Convert.ToDecimal(bundle.Amount ?? 0) < 500m)
        {
            problems.Add("BUNDLE_15");
        }
        // BUNDLE_16
        if (Convert.ToDecimal(bundle.Term ?? 0) < 39m)
        {
            problems.Add("BUNDLE_16");
        }
        // BUNDLE_17
        if (Convert.ToDecimal(bundle.Priority ?? 0) >= 5m)
        {
            problems.Add("BUNDLE_17");
        }
        // BUNDLE_18
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) > 9.97m)
        {
            problems.Add("BUNDLE_18");
        }
        // BUNDLE_19
        if (Convert.ToDecimal(bundle.Score ?? 0) > 14m)
        {
            problems.Add("BUNDLE_19");
        }
        // BUNDLE_20
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("BUNDLE_20");
        }
        // BUNDLE_21
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) > 250m)
        {
            problems.Add("BUNDLE_21");
        }
        // BUNDLE_22
        if (Convert.ToDecimal(bundle.Attempts ?? 0) > 19m)
        {
            problems.Add("BUNDLE_22");
        }
        // BUNDLE_23
        if (Convert.ToDecimal(bundle.Amount ?? 0) >= 250m)
        {
            problems.Add("BUNDLE_23");
        }
        // BUNDLE_24
        if (Convert.ToDecimal(bundle.Term ?? 0) >= 27m)
        {
            problems.Add("BUNDLE_24");
        }
        // BUNDLE_25
        if (Convert.ToDecimal(bundle.Priority ?? 0) >= 37m)
        {
            problems.Add("BUNDLE_25");
        }
        // BUNDLE_26
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) < 6.42m)
        {
            problems.Add("BUNDLE_26");
        }
        // BUNDLE_27
        if (Convert.ToDecimal(bundle.Score ?? 0) < 37m)
        {
            problems.Add("BUNDLE_27");
        }
        // BUNDLE_28
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("BUNDLE_28");
        }
        // BUNDLE_29
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("BUNDLE_29");
        }
        // BUNDLE_30
        if (Convert.ToDecimal(bundle.Attempts ?? 0) < 37m)
        {
            problems.Add("BUNDLE_30");
        }
        // BUNDLE_31
        if (Convert.ToDecimal(bundle.Amount ?? 0) >= 500m)
        {
            problems.Add("BUNDLE_31");
        }
        // BUNDLE_32
        if (Convert.ToDecimal(bundle.Term ?? 0) >= 22m)
        {
            problems.Add("BUNDLE_32");
        }
        // BUNDLE_33
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 23m)
        {
            problems.Add("BUNDLE_33");
        }
        // BUNDLE_34
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) > 25.57m)
        {
            problems.Add("BUNDLE_34");
        }
        // BUNDLE_35
        if (Convert.ToDecimal(bundle.Score ?? 0) > 15m)
        {
            problems.Add("BUNDLE_35");
        }
        // BUNDLE_36
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("BUNDLE_36");
        }
        // BUNDLE_37
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) < 500m)
        {
            problems.Add("BUNDLE_37");
        }
        // BUNDLE_38
        if (Convert.ToDecimal(bundle.Attempts ?? 0) < 3m)
        {
            problems.Add("BUNDLE_38");
        }
        // BUNDLE_39
        if (Convert.ToDecimal(bundle.Amount ?? 0) > 2500m)
        {
            problems.Add("BUNDLE_39");
        }
        // BUNDLE_40
        if (Convert.ToDecimal(bundle.Term ?? 0) >= 24m)
        {
            problems.Add("BUNDLE_40");
        }
        // BUNDLE_41
        if (Convert.ToDecimal(bundle.Priority ?? 0) < 28m)
        {
            problems.Add("BUNDLE_41");
        }
        // BUNDLE_42
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) >= 3.88m)
        {
            problems.Add("BUNDLE_42");
        }
        // BUNDLE_43
        if (Convert.ToDecimal(bundle.Score ?? 0) < 27m)
        {
            problems.Add("BUNDLE_43");
        }
        // BUNDLE_44
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("BUNDLE_44");
        }
        // BUNDLE_45
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("BUNDLE_45");
        }
        // BUNDLE_46
        if (Convert.ToDecimal(bundle.Attempts ?? 0) >= 25m)
        {
            problems.Add("BUNDLE_46");
        }
        // BUNDLE_47
        if (Convert.ToDecimal(bundle.Amount ?? 0) < 1000m)
        {
            problems.Add("BUNDLE_47");
        }
        // BUNDLE_48
        if (Convert.ToDecimal(bundle.Term ?? 0) >= 31m)
        {
            problems.Add("BUNDLE_48");
        }
        // BUNDLE_49
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 33m)
        {
            problems.Add("BUNDLE_49");
        }
        // BUNDLE_50
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) > 8.25m)
        {
            problems.Add("BUNDLE_50");
        }
        // BUNDLE_51
        if (Convert.ToDecimal(bundle.Score ?? 0) < 9m)
        {
            problems.Add("BUNDLE_51");
        }
        // BUNDLE_52
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("BUNDLE_52");
        }
        // BUNDLE_53
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("BUNDLE_53");
        }
        // BUNDLE_54
        if (Convert.ToDecimal(bundle.Attempts ?? 0) >= 33m)
        {
            problems.Add("BUNDLE_54");
        }
        // BUNDLE_55
        if (Convert.ToDecimal(bundle.Amount ?? 0) >= 500m)
        {
            problems.Add("BUNDLE_55");
        }
        // BUNDLE_56
        if (Convert.ToDecimal(bundle.Term ?? 0) < 7m)
        {
            problems.Add("BUNDLE_56");
        }
        // BUNDLE_57
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 37m)
        {
            problems.Add("BUNDLE_57");
        }
        // BUNDLE_58
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) > 17.13m)
        {
            problems.Add("BUNDLE_58");
        }
        // BUNDLE_59
        if (Convert.ToDecimal(bundle.Score ?? 0) > 17m)
        {
            problems.Add("BUNDLE_59");
        }
        // BUNDLE_60
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("BUNDLE_60");
        }
        // BUNDLE_61
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("BUNDLE_61");
        }
        // BUNDLE_62
        if (Convert.ToDecimal(bundle.Attempts ?? 0) > 13m)
        {
            problems.Add("BUNDLE_62");
        }
        // BUNDLE_63
        if (Convert.ToDecimal(bundle.Amount ?? 0) < 5000m)
        {
            problems.Add("BUNDLE_63");
        }
        // BUNDLE_64
        if (Convert.ToDecimal(bundle.Term ?? 0) >= 17m)
        {
            problems.Add("BUNDLE_64");
        }
        // BUNDLE_65
        if (Convert.ToDecimal(bundle.Priority ?? 0) >= 27m)
        {
            problems.Add("BUNDLE_65");
        }
        // BUNDLE_66
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) < 28.46m)
        {
            problems.Add("BUNDLE_66");
        }
        // BUNDLE_67
        if (Convert.ToDecimal(bundle.Score ?? 0) > 39m)
        {
            problems.Add("BUNDLE_67");
        }
        // BUNDLE_68
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("BUNDLE_68");
        }
        // BUNDLE_69
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("BUNDLE_69");
        }
        // BUNDLE_70
        if (Convert.ToDecimal(bundle.Attempts ?? 0) > 10m)
        {
            problems.Add("BUNDLE_70");
        }
        // BUNDLE_71
        if (Convert.ToDecimal(bundle.Amount ?? 0) < 10000m)
        {
            problems.Add("BUNDLE_71");
        }
        // BUNDLE_72
        if (Convert.ToDecimal(bundle.Term ?? 0) < 12m)
        {
            problems.Add("BUNDLE_72");
        }
        // BUNDLE_73
        if (Convert.ToDecimal(bundle.Priority ?? 0) < 24m)
        {
            problems.Add("BUNDLE_73");
        }
        // BUNDLE_74
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) >= 20.7m)
        {
            problems.Add("BUNDLE_74");
        }
        // BUNDLE_75
        if (Convert.ToDecimal(bundle.Score ?? 0) < 18m)
        {
            problems.Add("BUNDLE_75");
        }
        // BUNDLE_76
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("BUNDLE_76");
        }
        // BUNDLE_77
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) < 250m)
        {
            problems.Add("BUNDLE_77");
        }
        // BUNDLE_78
        if (Convert.ToDecimal(bundle.Attempts ?? 0) < 28m)
        {
            problems.Add("BUNDLE_78");
        }
        // BUNDLE_79
        if (Convert.ToDecimal(bundle.Amount ?? 0) >= 10000m)
        {
            problems.Add("BUNDLE_79");
        }
        // BUNDLE_80
        if (Convert.ToDecimal(bundle.Term ?? 0) < 8m)
        {
            problems.Add("BUNDLE_80");
        }
        // BUNDLE_81
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 2m)
        {
            problems.Add("BUNDLE_81");
        }
        // BUNDLE_82
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) > 17.27m)
        {
            problems.Add("BUNDLE_82");
        }
        // BUNDLE_83
        if (Convert.ToDecimal(bundle.Score ?? 0) >= 12m)
        {
            problems.Add("BUNDLE_83");
        }
        // BUNDLE_84
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("BUNDLE_84");
        }
        // BUNDLE_85
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("BUNDLE_85");
        }
        // BUNDLE_86
        if (Convert.ToDecimal(bundle.Attempts ?? 0) > 36m)
        {
            problems.Add("BUNDLE_86");
        }
        // BUNDLE_87
        if (Convert.ToDecimal(bundle.Amount ?? 0) > 5000m)
        {
            problems.Add("BUNDLE_87");
        }
        // BUNDLE_88
        if (Convert.ToDecimal(bundle.Term ?? 0) >= 37m)
        {
            problems.Add("BUNDLE_88");
        }
        // BUNDLE_89
        if (Convert.ToDecimal(bundle.Priority ?? 0) > 3m)
        {
            problems.Add("BUNDLE_89");
        }
        // BUNDLE_90
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) >= 27.66m)
        {
            problems.Add("BUNDLE_90");
        }
        // BUNDLE_91
        if (Convert.ToDecimal(bundle.Score ?? 0) < 2m)
        {
            problems.Add("BUNDLE_91");
        }
        // BUNDLE_92
        if (Convert.ToDecimal(bundle.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("BUNDLE_92");
        }
        // BUNDLE_93
        if (Convert.ToDecimal(bundle.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("BUNDLE_93");
        }
        // BUNDLE_94
        if (Convert.ToDecimal(bundle.Attempts ?? 0) > 27m)
        {
            problems.Add("BUNDLE_94");
        }
        // BUNDLE_95
        if (Convert.ToDecimal(bundle.Amount ?? 0) > 250m)
        {
            problems.Add("BUNDLE_95");
        }
        // BUNDLE_96
        if (Convert.ToDecimal(bundle.Term ?? 0) < 35m)
        {
            problems.Add("BUNDLE_96");
        }
        // BUNDLE_97
        if (Convert.ToDecimal(bundle.Priority ?? 0) >= 31m)
        {
            problems.Add("BUNDLE_97");
        }
        // BUNDLE_98
        if (Convert.ToDecimal(bundle.RatePercent ?? 0) < 17.22m)
        {
            problems.Add("BUNDLE_98");
        }
        return problems;
    }
}
