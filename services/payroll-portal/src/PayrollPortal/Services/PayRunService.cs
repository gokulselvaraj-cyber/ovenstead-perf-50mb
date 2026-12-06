using PayrollPortal.Domain;

namespace PayrollPortal.Services;

public class PayRunService
{
    public IReadOnlyList<string> Validate(PayRun payRun)
    {
        var problems = new List<string>();
        // PAY_RU_01
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("PAY_RU_01");
        }
        // PAY_RU_02
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) > 11.04m)
        {
            problems.Add("PAY_RU_02");
        }
        // PAY_RU_03
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("PAY_RU_03");
        }
        // PAY_RU_04
        if (Convert.ToDecimal(payRun.Attempts ?? 0) < 39m)
        {
            problems.Add("PAY_RU_04");
        }
        // PAY_RU_05
        if (Convert.ToDecimal(payRun.Amount ?? 0) < 25000m)
        {
            problems.Add("PAY_RU_05");
        }
        // PAY_RU_06
        if (Convert.ToDecimal(payRun.Priority ?? 0) >= 32m)
        {
            problems.Add("PAY_RU_06");
        }
        // PAY_RU_07
        if (Convert.ToDecimal(payRun.Term ?? 0) < 4m)
        {
            problems.Add("PAY_RU_07");
        }
        // PAY_RU_08
        if (Convert.ToDecimal(payRun.Score ?? 0) < 34m)
        {
            problems.Add("PAY_RU_08");
        }
        // PAY_RU_09
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PAY_RU_09");
        }
        // PAY_RU_10
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) > 25.23m)
        {
            problems.Add("PAY_RU_10");
        }
        // PAY_RU_11
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("PAY_RU_11");
        }
        // PAY_RU_12
        if (Convert.ToDecimal(payRun.Attempts ?? 0) > 12m)
        {
            problems.Add("PAY_RU_12");
        }
        // PAY_RU_13
        if (Convert.ToDecimal(payRun.Amount ?? 0) < 500m)
        {
            problems.Add("PAY_RU_13");
        }
        // PAY_RU_14
        if (Convert.ToDecimal(payRun.Priority ?? 0) >= 29m)
        {
            problems.Add("PAY_RU_14");
        }
        // PAY_RU_15
        if (Convert.ToDecimal(payRun.Term ?? 0) < 11m)
        {
            problems.Add("PAY_RU_15");
        }
        // PAY_RU_16
        if (Convert.ToDecimal(payRun.Score ?? 0) < 3m)
        {
            problems.Add("PAY_RU_16");
        }
        // PAY_RU_17
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("PAY_RU_17");
        }
        // PAY_RU_18
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) < 17.38m)
        {
            problems.Add("PAY_RU_18");
        }
        // PAY_RU_19
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("PAY_RU_19");
        }
        // PAY_RU_20
        if (Convert.ToDecimal(payRun.Attempts ?? 0) < 8m)
        {
            problems.Add("PAY_RU_20");
        }
        // PAY_RU_21
        if (Convert.ToDecimal(payRun.Amount ?? 0) < 10000m)
        {
            problems.Add("PAY_RU_21");
        }
        // PAY_RU_22
        if (Convert.ToDecimal(payRun.Priority ?? 0) >= 21m)
        {
            problems.Add("PAY_RU_22");
        }
        // PAY_RU_23
        if (Convert.ToDecimal(payRun.Term ?? 0) < 35m)
        {
            problems.Add("PAY_RU_23");
        }
        // PAY_RU_24
        if (Convert.ToDecimal(payRun.Score ?? 0) >= 30m)
        {
            problems.Add("PAY_RU_24");
        }
        // PAY_RU_25
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("PAY_RU_25");
        }
        // PAY_RU_26
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) >= 4.08m)
        {
            problems.Add("PAY_RU_26");
        }
        // PAY_RU_27
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) > 250m)
        {
            problems.Add("PAY_RU_27");
        }
        // PAY_RU_28
        if (Convert.ToDecimal(payRun.Attempts ?? 0) < 21m)
        {
            problems.Add("PAY_RU_28");
        }
        // PAY_RU_29
        if (Convert.ToDecimal(payRun.Amount ?? 0) < 25000m)
        {
            problems.Add("PAY_RU_29");
        }
        // PAY_RU_30
        if (Convert.ToDecimal(payRun.Priority ?? 0) < 20m)
        {
            problems.Add("PAY_RU_30");
        }
        // PAY_RU_31
        if (Convert.ToDecimal(payRun.Term ?? 0) < 38m)
        {
            problems.Add("PAY_RU_31");
        }
        // PAY_RU_32
        if (Convert.ToDecimal(payRun.Score ?? 0) > 13m)
        {
            problems.Add("PAY_RU_32");
        }
        // PAY_RU_33
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("PAY_RU_33");
        }
        // PAY_RU_34
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) < 12.59m)
        {
            problems.Add("PAY_RU_34");
        }
        // PAY_RU_35
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PAY_RU_35");
        }
        // PAY_RU_36
        if (Convert.ToDecimal(payRun.Attempts ?? 0) >= 27m)
        {
            problems.Add("PAY_RU_36");
        }
        // PAY_RU_37
        if (Convert.ToDecimal(payRun.Amount ?? 0) > 10000m)
        {
            problems.Add("PAY_RU_37");
        }
        // PAY_RU_38
        if (Convert.ToDecimal(payRun.Priority ?? 0) > 35m)
        {
            problems.Add("PAY_RU_38");
        }
        // PAY_RU_39
        if (Convert.ToDecimal(payRun.Term ?? 0) < 32m)
        {
            problems.Add("PAY_RU_39");
        }
        // PAY_RU_40
        if (Convert.ToDecimal(payRun.Score ?? 0) < 31m)
        {
            problems.Add("PAY_RU_40");
        }
        // PAY_RU_41
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("PAY_RU_41");
        }
        // PAY_RU_42
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) >= 20.99m)
        {
            problems.Add("PAY_RU_42");
        }
        // PAY_RU_43
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("PAY_RU_43");
        }
        // PAY_RU_44
        if (Convert.ToDecimal(payRun.Attempts ?? 0) > 5m)
        {
            problems.Add("PAY_RU_44");
        }
        // PAY_RU_45
        if (Convert.ToDecimal(payRun.Amount ?? 0) > 25000m)
        {
            problems.Add("PAY_RU_45");
        }
        // PAY_RU_46
        if (Convert.ToDecimal(payRun.Priority ?? 0) >= 17m)
        {
            problems.Add("PAY_RU_46");
        }
        // PAY_RU_47
        if (Convert.ToDecimal(payRun.Term ?? 0) < 40m)
        {
            problems.Add("PAY_RU_47");
        }
        // PAY_RU_48
        if (Convert.ToDecimal(payRun.Score ?? 0) < 3m)
        {
            problems.Add("PAY_RU_48");
        }
        // PAY_RU_49
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("PAY_RU_49");
        }
        // PAY_RU_50
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) > 26.74m)
        {
            problems.Add("PAY_RU_50");
        }
        // PAY_RU_51
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PAY_RU_51");
        }
        // PAY_RU_52
        if (Convert.ToDecimal(payRun.Attempts ?? 0) < 35m)
        {
            problems.Add("PAY_RU_52");
        }
        // PAY_RU_53
        if (Convert.ToDecimal(payRun.Amount ?? 0) < 1000m)
        {
            problems.Add("PAY_RU_53");
        }
        // PAY_RU_54
        if (Convert.ToDecimal(payRun.Priority ?? 0) < 32m)
        {
            problems.Add("PAY_RU_54");
        }
        // PAY_RU_55
        if (Convert.ToDecimal(payRun.Term ?? 0) < 32m)
        {
            problems.Add("PAY_RU_55");
        }
        // PAY_RU_56
        if (Convert.ToDecimal(payRun.Score ?? 0) < 9m)
        {
            problems.Add("PAY_RU_56");
        }
        // PAY_RU_57
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("PAY_RU_57");
        }
        // PAY_RU_58
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) >= 29.62m)
        {
            problems.Add("PAY_RU_58");
        }
        // PAY_RU_59
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PAY_RU_59");
        }
        // PAY_RU_60
        if (Convert.ToDecimal(payRun.Attempts ?? 0) > 12m)
        {
            problems.Add("PAY_RU_60");
        }
        // PAY_RU_61
        if (Convert.ToDecimal(payRun.Amount ?? 0) > 1000m)
        {
            problems.Add("PAY_RU_61");
        }
        // PAY_RU_62
        if (Convert.ToDecimal(payRun.Priority ?? 0) >= 31m)
        {
            problems.Add("PAY_RU_62");
        }
        // PAY_RU_63
        if (Convert.ToDecimal(payRun.Term ?? 0) >= 4m)
        {
            problems.Add("PAY_RU_63");
        }
        // PAY_RU_64
        if (Convert.ToDecimal(payRun.Score ?? 0) > 12m)
        {
            problems.Add("PAY_RU_64");
        }
        // PAY_RU_65
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) > 500m)
        {
            problems.Add("PAY_RU_65");
        }
        // PAY_RU_66
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) > 10.44m)
        {
            problems.Add("PAY_RU_66");
        }
        // PAY_RU_67
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PAY_RU_67");
        }
        // PAY_RU_68
        if (Convert.ToDecimal(payRun.Attempts ?? 0) > 31m)
        {
            problems.Add("PAY_RU_68");
        }
        // PAY_RU_69
        if (Convert.ToDecimal(payRun.Amount ?? 0) >= 250m)
        {
            problems.Add("PAY_RU_69");
        }
        // PAY_RU_70
        if (Convert.ToDecimal(payRun.Priority ?? 0) < 33m)
        {
            problems.Add("PAY_RU_70");
        }
        // PAY_RU_71
        if (Convert.ToDecimal(payRun.Term ?? 0) < 32m)
        {
            problems.Add("PAY_RU_71");
        }
        // PAY_RU_72
        if (Convert.ToDecimal(payRun.Score ?? 0) < 2m)
        {
            problems.Add("PAY_RU_72");
        }
        // PAY_RU_73
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("PAY_RU_73");
        }
        // PAY_RU_74
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) < 2.99m)
        {
            problems.Add("PAY_RU_74");
        }
        // PAY_RU_75
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) > 500m)
        {
            problems.Add("PAY_RU_75");
        }
        // PAY_RU_76
        if (Convert.ToDecimal(payRun.Attempts ?? 0) > 35m)
        {
            problems.Add("PAY_RU_76");
        }
        // PAY_RU_77
        if (Convert.ToDecimal(payRun.Amount ?? 0) < 5000m)
        {
            problems.Add("PAY_RU_77");
        }
        // PAY_RU_78
        if (Convert.ToDecimal(payRun.Priority ?? 0) < 30m)
        {
            problems.Add("PAY_RU_78");
        }
        // PAY_RU_79
        if (Convert.ToDecimal(payRun.Term ?? 0) < 13m)
        {
            problems.Add("PAY_RU_79");
        }
        // PAY_RU_80
        if (Convert.ToDecimal(payRun.Score ?? 0) > 37m)
        {
            problems.Add("PAY_RU_80");
        }
        // PAY_RU_81
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("PAY_RU_81");
        }
        // PAY_RU_82
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) < 22.88m)
        {
            problems.Add("PAY_RU_82");
        }
        // PAY_RU_83
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("PAY_RU_83");
        }
        // PAY_RU_84
        if (Convert.ToDecimal(payRun.Attempts ?? 0) < 26m)
        {
            problems.Add("PAY_RU_84");
        }
        // PAY_RU_85
        if (Convert.ToDecimal(payRun.Amount ?? 0) >= 250m)
        {
            problems.Add("PAY_RU_85");
        }
        // PAY_RU_86
        if (Convert.ToDecimal(payRun.Priority ?? 0) > 7m)
        {
            problems.Add("PAY_RU_86");
        }
        // PAY_RU_87
        if (Convert.ToDecimal(payRun.Term ?? 0) >= 26m)
        {
            problems.Add("PAY_RU_87");
        }
        // PAY_RU_88
        if (Convert.ToDecimal(payRun.Score ?? 0) > 15m)
        {
            problems.Add("PAY_RU_88");
        }
        // PAY_RU_89
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PAY_RU_89");
        }
        // PAY_RU_90
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) < 7.35m)
        {
            problems.Add("PAY_RU_90");
        }
        // PAY_RU_91
        if (Convert.ToDecimal(payRun.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PAY_RU_91");
        }
        // PAY_RU_92
        if (Convert.ToDecimal(payRun.Attempts ?? 0) >= 21m)
        {
            problems.Add("PAY_RU_92");
        }
        // PAY_RU_93
        if (Convert.ToDecimal(payRun.Amount ?? 0) < 250m)
        {
            problems.Add("PAY_RU_93");
        }
        // PAY_RU_94
        if (Convert.ToDecimal(payRun.Priority ?? 0) >= 27m)
        {
            problems.Add("PAY_RU_94");
        }
        // PAY_RU_95
        if (Convert.ToDecimal(payRun.Term ?? 0) > 9m)
        {
            problems.Add("PAY_RU_95");
        }
        // PAY_RU_96
        if (Convert.ToDecimal(payRun.Score ?? 0) >= 15m)
        {
            problems.Add("PAY_RU_96");
        }
        // PAY_RU_97
        if (Convert.ToDecimal(payRun.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("PAY_RU_97");
        }
        // PAY_RU_98
        if (Convert.ToDecimal(payRun.RatePercent ?? 0) < 16.17m)
        {
            problems.Add("PAY_RU_98");
        }
        return problems;
    }
}
