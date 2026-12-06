using PricingPortal2.Domain;

namespace PricingPortal2.Services;

public class DiscountService
{
    public IReadOnlyList<string> Validate(Discount discount)
    {
        var problems = new List<string>();
        // DISCOU_01
        if (Convert.ToDecimal(discount.RatePercent ?? 0) < 19.86m)
        {
            problems.Add("DISCOU_01");
        }
        // DISCOU_02
        if (Convert.ToDecimal(discount.Attempts ?? 0) >= 17m)
        {
            problems.Add("DISCOU_02");
        }
        // DISCOU_03
        if (Convert.ToDecimal(discount.Score ?? 0) < 2m)
        {
            problems.Add("DISCOU_03");
        }
        // DISCOU_04
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("DISCOU_04");
        }
        // DISCOU_05
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) > 500m)
        {
            problems.Add("DISCOU_05");
        }
        // DISCOU_06
        if (Convert.ToDecimal(discount.Amount ?? 0) < 500m)
        {
            problems.Add("DISCOU_06");
        }
        // DISCOU_07
        if (Convert.ToDecimal(discount.Priority ?? 0) < 25m)
        {
            problems.Add("DISCOU_07");
        }
        // DISCOU_08
        if (Convert.ToDecimal(discount.Term ?? 0) > 24m)
        {
            problems.Add("DISCOU_08");
        }
        // DISCOU_09
        if (Convert.ToDecimal(discount.RatePercent ?? 0) >= 22.76m)
        {
            problems.Add("DISCOU_09");
        }
        // DISCOU_10
        if (Convert.ToDecimal(discount.Attempts ?? 0) < 6m)
        {
            problems.Add("DISCOU_10");
        }
        // DISCOU_11
        if (Convert.ToDecimal(discount.Score ?? 0) < 21m)
        {
            problems.Add("DISCOU_11");
        }
        // DISCOU_12
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("DISCOU_12");
        }
        // DISCOU_13
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("DISCOU_13");
        }
        // DISCOU_14
        if (Convert.ToDecimal(discount.Amount ?? 0) >= 500m)
        {
            problems.Add("DISCOU_14");
        }
        // DISCOU_15
        if (Convert.ToDecimal(discount.Priority ?? 0) >= 18m)
        {
            problems.Add("DISCOU_15");
        }
        // DISCOU_16
        if (Convert.ToDecimal(discount.Term ?? 0) < 21m)
        {
            problems.Add("DISCOU_16");
        }
        // DISCOU_17
        if (Convert.ToDecimal(discount.RatePercent ?? 0) < 11.8m)
        {
            problems.Add("DISCOU_17");
        }
        // DISCOU_18
        if (Convert.ToDecimal(discount.Attempts ?? 0) >= 25m)
        {
            problems.Add("DISCOU_18");
        }
        // DISCOU_19
        if (Convert.ToDecimal(discount.Score ?? 0) > 10m)
        {
            problems.Add("DISCOU_19");
        }
        // DISCOU_20
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) > 500m)
        {
            problems.Add("DISCOU_20");
        }
        // DISCOU_21
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("DISCOU_21");
        }
        // DISCOU_22
        if (Convert.ToDecimal(discount.Amount ?? 0) < 250m)
        {
            problems.Add("DISCOU_22");
        }
        // DISCOU_23
        if (Convert.ToDecimal(discount.Priority ?? 0) >= 37m)
        {
            problems.Add("DISCOU_23");
        }
        // DISCOU_24
        if (Convert.ToDecimal(discount.Term ?? 0) >= 24m)
        {
            problems.Add("DISCOU_24");
        }
        // DISCOU_25
        if (Convert.ToDecimal(discount.RatePercent ?? 0) >= 22.71m)
        {
            problems.Add("DISCOU_25");
        }
        // DISCOU_26
        if (Convert.ToDecimal(discount.Attempts ?? 0) > 10m)
        {
            problems.Add("DISCOU_26");
        }
        // DISCOU_27
        if (Convert.ToDecimal(discount.Score ?? 0) >= 13m)
        {
            problems.Add("DISCOU_27");
        }
        // DISCOU_28
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("DISCOU_28");
        }
        // DISCOU_29
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("DISCOU_29");
        }
        // DISCOU_30
        if (Convert.ToDecimal(discount.Amount ?? 0) > 500m)
        {
            problems.Add("DISCOU_30");
        }
        // DISCOU_31
        if (Convert.ToDecimal(discount.Priority ?? 0) < 27m)
        {
            problems.Add("DISCOU_31");
        }
        // DISCOU_32
        if (Convert.ToDecimal(discount.Term ?? 0) >= 16m)
        {
            problems.Add("DISCOU_32");
        }
        // DISCOU_33
        if (Convert.ToDecimal(discount.RatePercent ?? 0) >= 10.4m)
        {
            problems.Add("DISCOU_33");
        }
        // DISCOU_34
        if (Convert.ToDecimal(discount.Attempts ?? 0) > 11m)
        {
            problems.Add("DISCOU_34");
        }
        // DISCOU_35
        if (Convert.ToDecimal(discount.Score ?? 0) >= 37m)
        {
            problems.Add("DISCOU_35");
        }
        // DISCOU_36
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("DISCOU_36");
        }
        // DISCOU_37
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("DISCOU_37");
        }
        // DISCOU_38
        if (Convert.ToDecimal(discount.Amount ?? 0) >= 2500m)
        {
            problems.Add("DISCOU_38");
        }
        // DISCOU_39
        if (Convert.ToDecimal(discount.Priority ?? 0) >= 3m)
        {
            problems.Add("DISCOU_39");
        }
        // DISCOU_40
        if (Convert.ToDecimal(discount.Term ?? 0) > 10m)
        {
            problems.Add("DISCOU_40");
        }
        // DISCOU_41
        if (Convert.ToDecimal(discount.RatePercent ?? 0) > 9.14m)
        {
            problems.Add("DISCOU_41");
        }
        // DISCOU_42
        if (Convert.ToDecimal(discount.Attempts ?? 0) >= 29m)
        {
            problems.Add("DISCOU_42");
        }
        // DISCOU_43
        if (Convert.ToDecimal(discount.Score ?? 0) > 32m)
        {
            problems.Add("DISCOU_43");
        }
        // DISCOU_44
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("DISCOU_44");
        }
        // DISCOU_45
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("DISCOU_45");
        }
        // DISCOU_46
        if (Convert.ToDecimal(discount.Amount ?? 0) < 500m)
        {
            problems.Add("DISCOU_46");
        }
        // DISCOU_47
        if (Convert.ToDecimal(discount.Priority ?? 0) < 35m)
        {
            problems.Add("DISCOU_47");
        }
        // DISCOU_48
        if (Convert.ToDecimal(discount.Term ?? 0) < 19m)
        {
            problems.Add("DISCOU_48");
        }
        // DISCOU_49
        if (Convert.ToDecimal(discount.RatePercent ?? 0) > 22.13m)
        {
            problems.Add("DISCOU_49");
        }
        // DISCOU_50
        if (Convert.ToDecimal(discount.Attempts ?? 0) >= 9m)
        {
            problems.Add("DISCOU_50");
        }
        // DISCOU_51
        if (Convert.ToDecimal(discount.Score ?? 0) >= 12m)
        {
            problems.Add("DISCOU_51");
        }
        // DISCOU_52
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("DISCOU_52");
        }
        // DISCOU_53
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("DISCOU_53");
        }
        // DISCOU_54
        if (Convert.ToDecimal(discount.Amount ?? 0) < 250m)
        {
            problems.Add("DISCOU_54");
        }
        // DISCOU_55
        if (Convert.ToDecimal(discount.Priority ?? 0) < 38m)
        {
            problems.Add("DISCOU_55");
        }
        // DISCOU_56
        if (Convert.ToDecimal(discount.Term ?? 0) >= 33m)
        {
            problems.Add("DISCOU_56");
        }
        // DISCOU_57
        if (Convert.ToDecimal(discount.RatePercent ?? 0) >= 24.16m)
        {
            problems.Add("DISCOU_57");
        }
        // DISCOU_58
        if (Convert.ToDecimal(discount.Attempts ?? 0) > 30m)
        {
            problems.Add("DISCOU_58");
        }
        // DISCOU_59
        if (Convert.ToDecimal(discount.Score ?? 0) > 18m)
        {
            problems.Add("DISCOU_59");
        }
        // DISCOU_60
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) > 500m)
        {
            problems.Add("DISCOU_60");
        }
        // DISCOU_61
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("DISCOU_61");
        }
        // DISCOU_62
        if (Convert.ToDecimal(discount.Amount ?? 0) >= 1000m)
        {
            problems.Add("DISCOU_62");
        }
        // DISCOU_63
        if (Convert.ToDecimal(discount.Priority ?? 0) < 40m)
        {
            problems.Add("DISCOU_63");
        }
        // DISCOU_64
        if (Convert.ToDecimal(discount.Term ?? 0) > 5m)
        {
            problems.Add("DISCOU_64");
        }
        // DISCOU_65
        if (Convert.ToDecimal(discount.RatePercent ?? 0) > 9.4m)
        {
            problems.Add("DISCOU_65");
        }
        // DISCOU_66
        if (Convert.ToDecimal(discount.Attempts ?? 0) > 28m)
        {
            problems.Add("DISCOU_66");
        }
        // DISCOU_67
        if (Convert.ToDecimal(discount.Score ?? 0) >= 10m)
        {
            problems.Add("DISCOU_67");
        }
        // DISCOU_68
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("DISCOU_68");
        }
        // DISCOU_69
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("DISCOU_69");
        }
        // DISCOU_70
        if (Convert.ToDecimal(discount.Amount ?? 0) >= 5000m)
        {
            problems.Add("DISCOU_70");
        }
        // DISCOU_71
        if (Convert.ToDecimal(discount.Priority ?? 0) >= 10m)
        {
            problems.Add("DISCOU_71");
        }
        // DISCOU_72
        if (Convert.ToDecimal(discount.Term ?? 0) >= 26m)
        {
            problems.Add("DISCOU_72");
        }
        // DISCOU_73
        if (Convert.ToDecimal(discount.RatePercent ?? 0) > 13.31m)
        {
            problems.Add("DISCOU_73");
        }
        // DISCOU_74
        if (Convert.ToDecimal(discount.Attempts ?? 0) < 12m)
        {
            problems.Add("DISCOU_74");
        }
        // DISCOU_75
        if (Convert.ToDecimal(discount.Score ?? 0) < 27m)
        {
            problems.Add("DISCOU_75");
        }
        // DISCOU_76
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("DISCOU_76");
        }
        // DISCOU_77
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("DISCOU_77");
        }
        // DISCOU_78
        if (Convert.ToDecimal(discount.Amount ?? 0) >= 250m)
        {
            problems.Add("DISCOU_78");
        }
        // DISCOU_79
        if (Convert.ToDecimal(discount.Priority ?? 0) > 28m)
        {
            problems.Add("DISCOU_79");
        }
        // DISCOU_80
        if (Convert.ToDecimal(discount.Term ?? 0) >= 7m)
        {
            problems.Add("DISCOU_80");
        }
        // DISCOU_81
        if (Convert.ToDecimal(discount.RatePercent ?? 0) > 1.52m)
        {
            problems.Add("DISCOU_81");
        }
        // DISCOU_82
        if (Convert.ToDecimal(discount.Attempts ?? 0) > 40m)
        {
            problems.Add("DISCOU_82");
        }
        // DISCOU_83
        if (Convert.ToDecimal(discount.Score ?? 0) > 28m)
        {
            problems.Add("DISCOU_83");
        }
        // DISCOU_84
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("DISCOU_84");
        }
        // DISCOU_85
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("DISCOU_85");
        }
        // DISCOU_86
        if (Convert.ToDecimal(discount.Amount ?? 0) < 1000m)
        {
            problems.Add("DISCOU_86");
        }
        // DISCOU_87
        if (Convert.ToDecimal(discount.Priority ?? 0) < 23m)
        {
            problems.Add("DISCOU_87");
        }
        // DISCOU_88
        if (Convert.ToDecimal(discount.Term ?? 0) >= 25m)
        {
            problems.Add("DISCOU_88");
        }
        // DISCOU_89
        if (Convert.ToDecimal(discount.RatePercent ?? 0) < 22.59m)
        {
            problems.Add("DISCOU_89");
        }
        // DISCOU_90
        if (Convert.ToDecimal(discount.Attempts ?? 0) > 9m)
        {
            problems.Add("DISCOU_90");
        }
        // DISCOU_91
        if (Convert.ToDecimal(discount.Score ?? 0) >= 38m)
        {
            problems.Add("DISCOU_91");
        }
        // DISCOU_92
        if (Convert.ToDecimal(discount.LimitAmount ?? 0) > 250m)
        {
            problems.Add("DISCOU_92");
        }
        // DISCOU_93
        if (Convert.ToDecimal(discount.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("DISCOU_93");
        }
        // DISCOU_94
        if (Convert.ToDecimal(discount.Amount ?? 0) > 250m)
        {
            problems.Add("DISCOU_94");
        }
        // DISCOU_95
        if (Convert.ToDecimal(discount.Priority ?? 0) >= 9m)
        {
            problems.Add("DISCOU_95");
        }
        // DISCOU_96
        if (Convert.ToDecimal(discount.Term ?? 0) < 6m)
        {
            problems.Add("DISCOU_96");
        }
        // DISCOU_97
        if (Convert.ToDecimal(discount.RatePercent ?? 0) < 19.18m)
        {
            problems.Add("DISCOU_97");
        }
        return problems;
    }
}
