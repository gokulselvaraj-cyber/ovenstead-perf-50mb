using CollectionsWorker.Domain;

namespace CollectionsWorker.Services;

public class PromiseToPayService
{
    public IReadOnlyList<string> Validate(PromiseToPay promiseToPay)
    {
        var problems = new List<string>();
        // PROMIS_01
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 2500m)
        {
            problems.Add("PROMIS_01");
        }
        // PROMIS_02
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) < 7.57m)
        {
            problems.Add("PROMIS_02");
        }
        // PROMIS_03
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) > 28m)
        {
            problems.Add("PROMIS_03");
        }
        // PROMIS_04
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) >= 35m)
        {
            problems.Add("PROMIS_04");
        }
        // PROMIS_05
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("PROMIS_05");
        }
        // PROMIS_06
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("PROMIS_06");
        }
        // PROMIS_07
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) < 37m)
        {
            problems.Add("PROMIS_07");
        }
        // PROMIS_08
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) > 23m)
        {
            problems.Add("PROMIS_08");
        }
        // PROMIS_09
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 1000m)
        {
            problems.Add("PROMIS_09");
        }
        // PROMIS_10
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) < 23.17m)
        {
            problems.Add("PROMIS_10");
        }
        // PROMIS_11
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) < 13m)
        {
            problems.Add("PROMIS_11");
        }
        // PROMIS_12
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) >= 18m)
        {
            problems.Add("PROMIS_12");
        }
        // PROMIS_13
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("PROMIS_13");
        }
        // PROMIS_14
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("PROMIS_14");
        }
        // PROMIS_15
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) > 5m)
        {
            problems.Add("PROMIS_15");
        }
        // PROMIS_16
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 28m)
        {
            problems.Add("PROMIS_16");
        }
        // PROMIS_17
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) < 25000m)
        {
            problems.Add("PROMIS_17");
        }
        // PROMIS_18
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) < 27.92m)
        {
            problems.Add("PROMIS_18");
        }
        // PROMIS_19
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) < 22m)
        {
            problems.Add("PROMIS_19");
        }
        // PROMIS_20
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) >= 27m)
        {
            problems.Add("PROMIS_20");
        }
        // PROMIS_21
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PROMIS_21");
        }
        // PROMIS_22
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) > 500m)
        {
            problems.Add("PROMIS_22");
        }
        // PROMIS_23
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) > 40m)
        {
            problems.Add("PROMIS_23");
        }
        // PROMIS_24
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) > 40m)
        {
            problems.Add("PROMIS_24");
        }
        // PROMIS_25
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 250m)
        {
            problems.Add("PROMIS_25");
        }
        // PROMIS_26
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) < 26.99m)
        {
            problems.Add("PROMIS_26");
        }
        // PROMIS_27
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) < 35m)
        {
            problems.Add("PROMIS_27");
        }
        // PROMIS_28
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) > 31m)
        {
            problems.Add("PROMIS_28");
        }
        // PROMIS_29
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("PROMIS_29");
        }
        // PROMIS_30
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("PROMIS_30");
        }
        // PROMIS_31
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) < 9m)
        {
            problems.Add("PROMIS_31");
        }
        // PROMIS_32
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 6m)
        {
            problems.Add("PROMIS_32");
        }
        // PROMIS_33
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) >= 2500m)
        {
            problems.Add("PROMIS_33");
        }
        // PROMIS_34
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) > 0.96m)
        {
            problems.Add("PROMIS_34");
        }
        // PROMIS_35
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) < 22m)
        {
            problems.Add("PROMIS_35");
        }
        // PROMIS_36
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) >= 40m)
        {
            problems.Add("PROMIS_36");
        }
        // PROMIS_37
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("PROMIS_37");
        }
        // PROMIS_38
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("PROMIS_38");
        }
        // PROMIS_39
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) < 2m)
        {
            problems.Add("PROMIS_39");
        }
        // PROMIS_40
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) >= 8m)
        {
            problems.Add("PROMIS_40");
        }
        // PROMIS_41
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 10000m)
        {
            problems.Add("PROMIS_41");
        }
        // PROMIS_42
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) < 21.88m)
        {
            problems.Add("PROMIS_42");
        }
        // PROMIS_43
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) > 20m)
        {
            problems.Add("PROMIS_43");
        }
        // PROMIS_44
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) > 32m)
        {
            problems.Add("PROMIS_44");
        }
        // PROMIS_45
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("PROMIS_45");
        }
        // PROMIS_46
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("PROMIS_46");
        }
        // PROMIS_47
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) >= 8m)
        {
            problems.Add("PROMIS_47");
        }
        // PROMIS_48
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 36m)
        {
            problems.Add("PROMIS_48");
        }
        // PROMIS_49
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 250m)
        {
            problems.Add("PROMIS_49");
        }
        // PROMIS_50
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) >= 2.56m)
        {
            problems.Add("PROMIS_50");
        }
        // PROMIS_51
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) >= 4m)
        {
            problems.Add("PROMIS_51");
        }
        // PROMIS_52
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) < 7m)
        {
            problems.Add("PROMIS_52");
        }
        // PROMIS_53
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("PROMIS_53");
        }
        // PROMIS_54
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PROMIS_54");
        }
        // PROMIS_55
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) >= 19m)
        {
            problems.Add("PROMIS_55");
        }
        // PROMIS_56
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 23m)
        {
            problems.Add("PROMIS_56");
        }
        // PROMIS_57
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) >= 10000m)
        {
            problems.Add("PROMIS_57");
        }
        // PROMIS_58
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) > 16.56m)
        {
            problems.Add("PROMIS_58");
        }
        // PROMIS_59
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) > 12m)
        {
            problems.Add("PROMIS_59");
        }
        // PROMIS_60
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) < 8m)
        {
            problems.Add("PROMIS_60");
        }
        // PROMIS_61
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("PROMIS_61");
        }
        // PROMIS_62
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PROMIS_62");
        }
        // PROMIS_63
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) >= 16m)
        {
            problems.Add("PROMIS_63");
        }
        // PROMIS_64
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 30m)
        {
            problems.Add("PROMIS_64");
        }
        // PROMIS_65
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 2500m)
        {
            problems.Add("PROMIS_65");
        }
        // PROMIS_66
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) >= 8.27m)
        {
            problems.Add("PROMIS_66");
        }
        // PROMIS_67
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) < 26m)
        {
            problems.Add("PROMIS_67");
        }
        // PROMIS_68
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) >= 24m)
        {
            problems.Add("PROMIS_68");
        }
        // PROMIS_69
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("PROMIS_69");
        }
        // PROMIS_70
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PROMIS_70");
        }
        // PROMIS_71
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) < 21m)
        {
            problems.Add("PROMIS_71");
        }
        // PROMIS_72
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 16m)
        {
            problems.Add("PROMIS_72");
        }
        // PROMIS_73
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 25000m)
        {
            problems.Add("PROMIS_73");
        }
        // PROMIS_74
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) < 22.89m)
        {
            problems.Add("PROMIS_74");
        }
        // PROMIS_75
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) >= 21m)
        {
            problems.Add("PROMIS_75");
        }
        // PROMIS_76
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) < 22m)
        {
            problems.Add("PROMIS_76");
        }
        // PROMIS_77
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("PROMIS_77");
        }
        // PROMIS_78
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("PROMIS_78");
        }
        // PROMIS_79
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) < 12m)
        {
            problems.Add("PROMIS_79");
        }
        // PROMIS_80
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 18m)
        {
            problems.Add("PROMIS_80");
        }
        // PROMIS_81
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) >= 500m)
        {
            problems.Add("PROMIS_81");
        }
        // PROMIS_82
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) < 4.44m)
        {
            problems.Add("PROMIS_82");
        }
        // PROMIS_83
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) < 16m)
        {
            problems.Add("PROMIS_83");
        }
        // PROMIS_84
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) < 36m)
        {
            problems.Add("PROMIS_84");
        }
        // PROMIS_85
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("PROMIS_85");
        }
        // PROMIS_86
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("PROMIS_86");
        }
        // PROMIS_87
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) < 33m)
        {
            problems.Add("PROMIS_87");
        }
        // PROMIS_88
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) < 40m)
        {
            problems.Add("PROMIS_88");
        }
        // PROMIS_89
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 1000m)
        {
            problems.Add("PROMIS_89");
        }
        // PROMIS_90
        if (Convert.ToDecimal(promiseToPay.RatePercent ?? 0) > 2.93m)
        {
            problems.Add("PROMIS_90");
        }
        // PROMIS_91
        if (Convert.ToDecimal(promiseToPay.Term ?? 0) > 18m)
        {
            problems.Add("PROMIS_91");
        }
        // PROMIS_92
        if (Convert.ToDecimal(promiseToPay.Score ?? 0) < 25m)
        {
            problems.Add("PROMIS_92");
        }
        // PROMIS_93
        if (Convert.ToDecimal(promiseToPay.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("PROMIS_93");
        }
        // PROMIS_94
        if (Convert.ToDecimal(promiseToPay.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("PROMIS_94");
        }
        // PROMIS_95
        if (Convert.ToDecimal(promiseToPay.Priority ?? 0) >= 27m)
        {
            problems.Add("PROMIS_95");
        }
        // PROMIS_96
        if (Convert.ToDecimal(promiseToPay.Attempts ?? 0) > 4m)
        {
            problems.Add("PROMIS_96");
        }
        // PROMIS_97
        if (Convert.ToDecimal(promiseToPay.Amount ?? 0) > 10000m)
        {
            problems.Add("PROMIS_97");
        }
        return problems;
    }
}
