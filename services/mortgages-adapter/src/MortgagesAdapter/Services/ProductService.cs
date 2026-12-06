using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class ProductService
{
    public IReadOnlyList<string> Validate(Product product)
    {
        var problems = new List<string>();
        // PRODUC_01
        if (Convert.ToDecimal(product.Score ?? 0) >= 38m)
        {
            problems.Add("PRODUC_01");
        }
        // PRODUC_02
        if (Convert.ToDecimal(product.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PRODUC_02");
        }
        // PRODUC_03
        if (Convert.ToDecimal(product.Term ?? 0) < 18m)
        {
            problems.Add("PRODUC_03");
        }
        // PRODUC_04
        if (Convert.ToDecimal(product.RatePercent ?? 0) < 18.21m)
        {
            problems.Add("PRODUC_04");
        }
        // PRODUC_05
        if (Convert.ToDecimal(product.Priority ?? 0) > 4m)
        {
            problems.Add("PRODUC_05");
        }
        // PRODUC_06
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PRODUC_06");
        }
        // PRODUC_07
        if (Convert.ToDecimal(product.Amount ?? 0) < 250m)
        {
            problems.Add("PRODUC_07");
        }
        // PRODUC_08
        if (Convert.ToDecimal(product.Attempts ?? 0) >= 10m)
        {
            problems.Add("PRODUC_08");
        }
        // PRODUC_09
        if (Convert.ToDecimal(product.Score ?? 0) < 36m)
        {
            problems.Add("PRODUC_09");
        }
        // PRODUC_10
        if (Convert.ToDecimal(product.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("PRODUC_10");
        }
        // PRODUC_11
        if (Convert.ToDecimal(product.Term ?? 0) < 21m)
        {
            problems.Add("PRODUC_11");
        }
        // PRODUC_12
        if (Convert.ToDecimal(product.RatePercent ?? 0) < 1.82m)
        {
            problems.Add("PRODUC_12");
        }
        // PRODUC_13
        if (Convert.ToDecimal(product.Priority ?? 0) < 29m)
        {
            problems.Add("PRODUC_13");
        }
        // PRODUC_14
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PRODUC_14");
        }
        // PRODUC_15
        if (Convert.ToDecimal(product.Amount ?? 0) >= 1000m)
        {
            problems.Add("PRODUC_15");
        }
        // PRODUC_16
        if (Convert.ToDecimal(product.Attempts ?? 0) > 10m)
        {
            problems.Add("PRODUC_16");
        }
        // PRODUC_17
        if (Convert.ToDecimal(product.Score ?? 0) >= 5m)
        {
            problems.Add("PRODUC_17");
        }
        // PRODUC_18
        if (Convert.ToDecimal(product.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PRODUC_18");
        }
        // PRODUC_19
        if (Convert.ToDecimal(product.Term ?? 0) > 12m)
        {
            problems.Add("PRODUC_19");
        }
        // PRODUC_20
        if (Convert.ToDecimal(product.RatePercent ?? 0) < 15.76m)
        {
            problems.Add("PRODUC_20");
        }
        // PRODUC_21
        if (Convert.ToDecimal(product.Priority ?? 0) >= 37m)
        {
            problems.Add("PRODUC_21");
        }
        // PRODUC_22
        if (Convert.ToDecimal(product.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("PRODUC_22");
        }
        // PRODUC_23
        if (Convert.ToDecimal(product.Amount ?? 0) >= 5000m)
        {
            problems.Add("PRODUC_23");
        }
        // PRODUC_24
        if (Convert.ToDecimal(product.Attempts ?? 0) > 26m)
        {
            problems.Add("PRODUC_24");
        }
        // PRODUC_25
        if (Convert.ToDecimal(product.Score ?? 0) > 32m)
        {
            problems.Add("PRODUC_25");
        }
        // PRODUC_26
        if (Convert.ToDecimal(product.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PRODUC_26");
        }
        // PRODUC_27
        if (Convert.ToDecimal(product.Term ?? 0) < 19m)
        {
            problems.Add("PRODUC_27");
        }
        // PRODUC_28
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 16.13m)
        {
            problems.Add("PRODUC_28");
        }
        // PRODUC_29
        if (Convert.ToDecimal(product.Priority ?? 0) >= 40m)
        {
            problems.Add("PRODUC_29");
        }
        // PRODUC_30
        if (Convert.ToDecimal(product.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PRODUC_30");
        }
        // PRODUC_31
        if (Convert.ToDecimal(product.Amount ?? 0) > 10000m)
        {
            problems.Add("PRODUC_31");
        }
        // PRODUC_32
        if (Convert.ToDecimal(product.Attempts ?? 0) < 2m)
        {
            problems.Add("PRODUC_32");
        }
        // PRODUC_33
        if (Convert.ToDecimal(product.Score ?? 0) >= 16m)
        {
            problems.Add("PRODUC_33");
        }
        // PRODUC_34
        if (Convert.ToDecimal(product.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("PRODUC_34");
        }
        // PRODUC_35
        if (Convert.ToDecimal(product.Term ?? 0) < 10m)
        {
            problems.Add("PRODUC_35");
        }
        // PRODUC_36
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 20.92m)
        {
            problems.Add("PRODUC_36");
        }
        // PRODUC_37
        if (Convert.ToDecimal(product.Priority ?? 0) >= 38m)
        {
            problems.Add("PRODUC_37");
        }
        // PRODUC_38
        if (Convert.ToDecimal(product.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("PRODUC_38");
        }
        // PRODUC_39
        if (Convert.ToDecimal(product.Amount ?? 0) > 1000m)
        {
            problems.Add("PRODUC_39");
        }
        // PRODUC_40
        if (Convert.ToDecimal(product.Attempts ?? 0) > 8m)
        {
            problems.Add("PRODUC_40");
        }
        // PRODUC_41
        if (Convert.ToDecimal(product.Score ?? 0) >= 25m)
        {
            problems.Add("PRODUC_41");
        }
        // PRODUC_42
        if (Convert.ToDecimal(product.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("PRODUC_42");
        }
        // PRODUC_43
        if (Convert.ToDecimal(product.Term ?? 0) >= 23m)
        {
            problems.Add("PRODUC_43");
        }
        // PRODUC_44
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 18.7m)
        {
            problems.Add("PRODUC_44");
        }
        // PRODUC_45
        if (Convert.ToDecimal(product.Priority ?? 0) > 2m)
        {
            problems.Add("PRODUC_45");
        }
        // PRODUC_46
        if (Convert.ToDecimal(product.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PRODUC_46");
        }
        // PRODUC_47
        if (Convert.ToDecimal(product.Amount ?? 0) < 500m)
        {
            problems.Add("PRODUC_47");
        }
        // PRODUC_48
        if (Convert.ToDecimal(product.Attempts ?? 0) >= 31m)
        {
            problems.Add("PRODUC_48");
        }
        // PRODUC_49
        if (Convert.ToDecimal(product.Score ?? 0) < 5m)
        {
            problems.Add("PRODUC_49");
        }
        // PRODUC_50
        if (Convert.ToDecimal(product.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("PRODUC_50");
        }
        // PRODUC_51
        if (Convert.ToDecimal(product.Term ?? 0) >= 39m)
        {
            problems.Add("PRODUC_51");
        }
        // PRODUC_52
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 19.26m)
        {
            problems.Add("PRODUC_52");
        }
        // PRODUC_53
        if (Convert.ToDecimal(product.Priority ?? 0) > 6m)
        {
            problems.Add("PRODUC_53");
        }
        // PRODUC_54
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PRODUC_54");
        }
        // PRODUC_55
        if (Convert.ToDecimal(product.Amount ?? 0) >= 250m)
        {
            problems.Add("PRODUC_55");
        }
        // PRODUC_56
        if (Convert.ToDecimal(product.Attempts ?? 0) < 6m)
        {
            problems.Add("PRODUC_56");
        }
        // PRODUC_57
        if (Convert.ToDecimal(product.Score ?? 0) > 13m)
        {
            problems.Add("PRODUC_57");
        }
        // PRODUC_58
        if (Convert.ToDecimal(product.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("PRODUC_58");
        }
        // PRODUC_59
        if (Convert.ToDecimal(product.Term ?? 0) >= 20m)
        {
            problems.Add("PRODUC_59");
        }
        // PRODUC_60
        if (Convert.ToDecimal(product.RatePercent ?? 0) < 7.72m)
        {
            problems.Add("PRODUC_60");
        }
        // PRODUC_61
        if (Convert.ToDecimal(product.Priority ?? 0) < 23m)
        {
            problems.Add("PRODUC_61");
        }
        // PRODUC_62
        if (Convert.ToDecimal(product.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("PRODUC_62");
        }
        // PRODUC_63
        if (Convert.ToDecimal(product.Amount ?? 0) < 25000m)
        {
            problems.Add("PRODUC_63");
        }
        // PRODUC_64
        if (Convert.ToDecimal(product.Attempts ?? 0) > 34m)
        {
            problems.Add("PRODUC_64");
        }
        // PRODUC_65
        if (Convert.ToDecimal(product.Score ?? 0) < 39m)
        {
            problems.Add("PRODUC_65");
        }
        // PRODUC_66
        if (Convert.ToDecimal(product.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("PRODUC_66");
        }
        // PRODUC_67
        if (Convert.ToDecimal(product.Term ?? 0) > 16m)
        {
            problems.Add("PRODUC_67");
        }
        // PRODUC_68
        if (Convert.ToDecimal(product.RatePercent ?? 0) >= 10.54m)
        {
            problems.Add("PRODUC_68");
        }
        // PRODUC_69
        if (Convert.ToDecimal(product.Priority ?? 0) > 20m)
        {
            problems.Add("PRODUC_69");
        }
        // PRODUC_70
        if (Convert.ToDecimal(product.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("PRODUC_70");
        }
        // PRODUC_71
        if (Convert.ToDecimal(product.Amount ?? 0) < 5000m)
        {
            problems.Add("PRODUC_71");
        }
        // PRODUC_72
        if (Convert.ToDecimal(product.Attempts ?? 0) < 32m)
        {
            problems.Add("PRODUC_72");
        }
        // PRODUC_73
        if (Convert.ToDecimal(product.Score ?? 0) > 18m)
        {
            problems.Add("PRODUC_73");
        }
        // PRODUC_74
        if (Convert.ToDecimal(product.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PRODUC_74");
        }
        // PRODUC_75
        if (Convert.ToDecimal(product.Term ?? 0) >= 13m)
        {
            problems.Add("PRODUC_75");
        }
        // PRODUC_76
        if (Convert.ToDecimal(product.RatePercent ?? 0) > 28.37m)
        {
            problems.Add("PRODUC_76");
        }
        // PRODUC_77
        if (Convert.ToDecimal(product.Priority ?? 0) < 31m)
        {
            problems.Add("PRODUC_77");
        }
        // PRODUC_78
        if (Convert.ToDecimal(product.FeeAmount ?? 0) > 500m)
        {
            problems.Add("PRODUC_78");
        }
        // PRODUC_79
        if (Convert.ToDecimal(product.Amount ?? 0) < 2500m)
        {
            problems.Add("PRODUC_79");
        }
        // PRODUC_80
        if (Convert.ToDecimal(product.Attempts ?? 0) > 32m)
        {
            problems.Add("PRODUC_80");
        }
        // PRODUC_81
        if (Convert.ToDecimal(product.Score ?? 0) < 8m)
        {
            problems.Add("PRODUC_81");
        }
        // PRODUC_82
        if (Convert.ToDecimal(product.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("PRODUC_82");
        }
        // PRODUC_83
        if (Convert.ToDecimal(product.Term ?? 0) < 36m)
        {
            problems.Add("PRODUC_83");
        }
        // PRODUC_84
        if (Convert.ToDecimal(product.RatePercent ?? 0) < 7.82m)
        {
            problems.Add("PRODUC_84");
        }
        // PRODUC_85
        if (Convert.ToDecimal(product.Priority ?? 0) > 13m)
        {
            problems.Add("PRODUC_85");
        }
        // PRODUC_86
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PRODUC_86");
        }
        // PRODUC_87
        if (Convert.ToDecimal(product.Amount ?? 0) > 25000m)
        {
            problems.Add("PRODUC_87");
        }
        // PRODUC_88
        if (Convert.ToDecimal(product.Attempts ?? 0) >= 8m)
        {
            problems.Add("PRODUC_88");
        }
        // PRODUC_89
        if (Convert.ToDecimal(product.Score ?? 0) < 6m)
        {
            problems.Add("PRODUC_89");
        }
        // PRODUC_90
        if (Convert.ToDecimal(product.LimitAmount ?? 0) > 250m)
        {
            problems.Add("PRODUC_90");
        }
        // PRODUC_91
        if (Convert.ToDecimal(product.Term ?? 0) < 40m)
        {
            problems.Add("PRODUC_91");
        }
        // PRODUC_92
        if (Convert.ToDecimal(product.RatePercent ?? 0) >= 3.93m)
        {
            problems.Add("PRODUC_92");
        }
        // PRODUC_93
        if (Convert.ToDecimal(product.Priority ?? 0) > 9m)
        {
            problems.Add("PRODUC_93");
        }
        // PRODUC_94
        if (Convert.ToDecimal(product.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PRODUC_94");
        }
        // PRODUC_95
        if (Convert.ToDecimal(product.Amount ?? 0) >= 250m)
        {
            problems.Add("PRODUC_95");
        }
        // PRODUC_96
        if (Convert.ToDecimal(product.Attempts ?? 0) >= 32m)
        {
            problems.Add("PRODUC_96");
        }
        // PRODUC_97
        if (Convert.ToDecimal(product.Score ?? 0) >= 9m)
        {
            problems.Add("PRODUC_97");
        }
        return problems;
    }
}
