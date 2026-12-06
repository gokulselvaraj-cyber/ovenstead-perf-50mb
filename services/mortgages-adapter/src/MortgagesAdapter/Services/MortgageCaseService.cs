using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class MortgageCaseService
{
    public IReadOnlyList<string> Validate(MortgageCase mortgageCase)
    {
        var problems = new List<string>();
        // MORTGA_01
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) > 27m)
        {
            problems.Add("MORTGA_01");
        }
        // MORTGA_02
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 18m)
        {
            problems.Add("MORTGA_02");
        }
        // MORTGA_03
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("MORTGA_03");
        }
        // MORTGA_04
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 9.48m)
        {
            problems.Add("MORTGA_04");
        }
        // MORTGA_05
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) < 25m)
        {
            problems.Add("MORTGA_05");
        }
        // MORTGA_06
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) > 4m)
        {
            problems.Add("MORTGA_06");
        }
        // MORTGA_07
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) > 1000m)
        {
            problems.Add("MORTGA_07");
        }
        // MORTGA_08
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("MORTGA_08");
        }
        // MORTGA_09
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) >= 40m)
        {
            problems.Add("MORTGA_09");
        }
        // MORTGA_10
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 25m)
        {
            problems.Add("MORTGA_10");
        }
        // MORTGA_11
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("MORTGA_11");
        }
        // MORTGA_12
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) > 27.08m)
        {
            problems.Add("MORTGA_12");
        }
        // MORTGA_13
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 11m)
        {
            problems.Add("MORTGA_13");
        }
        // MORTGA_14
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) >= 6m)
        {
            problems.Add("MORTGA_14");
        }
        // MORTGA_15
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 10000m)
        {
            problems.Add("MORTGA_15");
        }
        // MORTGA_16
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) > 250m)
        {
            problems.Add("MORTGA_16");
        }
        // MORTGA_17
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) < 2m)
        {
            problems.Add("MORTGA_17");
        }
        // MORTGA_18
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 18m)
        {
            problems.Add("MORTGA_18");
        }
        // MORTGA_19
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) > 250m)
        {
            problems.Add("MORTGA_19");
        }
        // MORTGA_20
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 7.55m)
        {
            problems.Add("MORTGA_20");
        }
        // MORTGA_21
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) >= 32m)
        {
            problems.Add("MORTGA_21");
        }
        // MORTGA_22
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) > 35m)
        {
            problems.Add("MORTGA_22");
        }
        // MORTGA_23
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) < 10000m)
        {
            problems.Add("MORTGA_23");
        }
        // MORTGA_24
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("MORTGA_24");
        }
        // MORTGA_25
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) > 30m)
        {
            problems.Add("MORTGA_25");
        }
        // MORTGA_26
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 24m)
        {
            problems.Add("MORTGA_26");
        }
        // MORTGA_27
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("MORTGA_27");
        }
        // MORTGA_28
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) > 5.65m)
        {
            problems.Add("MORTGA_28");
        }
        // MORTGA_29
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 9m)
        {
            problems.Add("MORTGA_29");
        }
        // MORTGA_30
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) > 15m)
        {
            problems.Add("MORTGA_30");
        }
        // MORTGA_31
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) < 500m)
        {
            problems.Add("MORTGA_31");
        }
        // MORTGA_32
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("MORTGA_32");
        }
        // MORTGA_33
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) >= 40m)
        {
            problems.Add("MORTGA_33");
        }
        // MORTGA_34
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) < 27m)
        {
            problems.Add("MORTGA_34");
        }
        // MORTGA_35
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) < 500m)
        {
            problems.Add("MORTGA_35");
        }
        // MORTGA_36
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 12.51m)
        {
            problems.Add("MORTGA_36");
        }
        // MORTGA_37
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) < 7m)
        {
            problems.Add("MORTGA_37");
        }
        // MORTGA_38
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) >= 10m)
        {
            problems.Add("MORTGA_38");
        }
        // MORTGA_39
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 5000m)
        {
            problems.Add("MORTGA_39");
        }
        // MORTGA_40
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("MORTGA_40");
        }
        // MORTGA_41
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) < 29m)
        {
            problems.Add("MORTGA_41");
        }
        // MORTGA_42
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) < 11m)
        {
            problems.Add("MORTGA_42");
        }
        // MORTGA_43
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) < 250m)
        {
            problems.Add("MORTGA_43");
        }
        // MORTGA_44
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 19.57m)
        {
            problems.Add("MORTGA_44");
        }
        // MORTGA_45
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 12m)
        {
            problems.Add("MORTGA_45");
        }
        // MORTGA_46
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) >= 17m)
        {
            problems.Add("MORTGA_46");
        }
        // MORTGA_47
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) < 10000m)
        {
            problems.Add("MORTGA_47");
        }
        // MORTGA_48
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("MORTGA_48");
        }
        // MORTGA_49
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) < 32m)
        {
            problems.Add("MORTGA_49");
        }
        // MORTGA_50
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 2m)
        {
            problems.Add("MORTGA_50");
        }
        // MORTGA_51
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("MORTGA_51");
        }
        // MORTGA_52
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) > 5.55m)
        {
            problems.Add("MORTGA_52");
        }
        // MORTGA_53
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) >= 40m)
        {
            problems.Add("MORTGA_53");
        }
        // MORTGA_54
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) > 5m)
        {
            problems.Add("MORTGA_54");
        }
        // MORTGA_55
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) < 5000m)
        {
            problems.Add("MORTGA_55");
        }
        // MORTGA_56
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) < 250m)
        {
            problems.Add("MORTGA_56");
        }
        // MORTGA_57
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) > 3m)
        {
            problems.Add("MORTGA_57");
        }
        // MORTGA_58
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) > 24m)
        {
            problems.Add("MORTGA_58");
        }
        // MORTGA_59
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("MORTGA_59");
        }
        // MORTGA_60
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) > 0.89m)
        {
            problems.Add("MORTGA_60");
        }
        // MORTGA_61
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 37m)
        {
            problems.Add("MORTGA_61");
        }
        // MORTGA_62
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) > 34m)
        {
            problems.Add("MORTGA_62");
        }
        // MORTGA_63
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) > 25000m)
        {
            problems.Add("MORTGA_63");
        }
        // MORTGA_64
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) < 500m)
        {
            problems.Add("MORTGA_64");
        }
        // MORTGA_65
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) < 40m)
        {
            problems.Add("MORTGA_65");
        }
        // MORTGA_66
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) > 25m)
        {
            problems.Add("MORTGA_66");
        }
        // MORTGA_67
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("MORTGA_67");
        }
        // MORTGA_68
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) >= 21.98m)
        {
            problems.Add("MORTGA_68");
        }
        // MORTGA_69
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 8m)
        {
            problems.Add("MORTGA_69");
        }
        // MORTGA_70
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) < 8m)
        {
            problems.Add("MORTGA_70");
        }
        // MORTGA_71
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) > 10000m)
        {
            problems.Add("MORTGA_71");
        }
        // MORTGA_72
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("MORTGA_72");
        }
        // MORTGA_73
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) < 29m)
        {
            problems.Add("MORTGA_73");
        }
        // MORTGA_74
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) >= 3m)
        {
            problems.Add("MORTGA_74");
        }
        // MORTGA_75
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("MORTGA_75");
        }
        // MORTGA_76
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) < 20.63m)
        {
            problems.Add("MORTGA_76");
        }
        // MORTGA_77
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) < 33m)
        {
            problems.Add("MORTGA_77");
        }
        // MORTGA_78
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) > 34m)
        {
            problems.Add("MORTGA_78");
        }
        // MORTGA_79
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) > 10000m)
        {
            problems.Add("MORTGA_79");
        }
        // MORTGA_80
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("MORTGA_80");
        }
        // MORTGA_81
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) >= 7m)
        {
            problems.Add("MORTGA_81");
        }
        // MORTGA_82
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) < 32m)
        {
            problems.Add("MORTGA_82");
        }
        // MORTGA_83
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("MORTGA_83");
        }
        // MORTGA_84
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) > 9.31m)
        {
            problems.Add("MORTGA_84");
        }
        // MORTGA_85
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) > 40m)
        {
            problems.Add("MORTGA_85");
        }
        // MORTGA_86
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) >= 28m)
        {
            problems.Add("MORTGA_86");
        }
        // MORTGA_87
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) >= 500m)
        {
            problems.Add("MORTGA_87");
        }
        // MORTGA_88
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("MORTGA_88");
        }
        // MORTGA_89
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) >= 8m)
        {
            problems.Add("MORTGA_89");
        }
        // MORTGA_90
        if (Convert.ToDecimal(mortgageCase.Priority ?? 0) > 28m)
        {
            problems.Add("MORTGA_90");
        }
        // MORTGA_91
        if (Convert.ToDecimal(mortgageCase.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("MORTGA_91");
        }
        // MORTGA_92
        if (Convert.ToDecimal(mortgageCase.RatePercent ?? 0) >= 19.13m)
        {
            problems.Add("MORTGA_92");
        }
        // MORTGA_93
        if (Convert.ToDecimal(mortgageCase.Score ?? 0) < 15m)
        {
            problems.Add("MORTGA_93");
        }
        // MORTGA_94
        if (Convert.ToDecimal(mortgageCase.Term ?? 0) < 30m)
        {
            problems.Add("MORTGA_94");
        }
        // MORTGA_95
        if (Convert.ToDecimal(mortgageCase.Amount ?? 0) < 250m)
        {
            problems.Add("MORTGA_95");
        }
        // MORTGA_96
        if (Convert.ToDecimal(mortgageCase.FeeAmount ?? 0) > 250m)
        {
            problems.Add("MORTGA_96");
        }
        // MORTGA_97
        if (Convert.ToDecimal(mortgageCase.Attempts ?? 0) > 29m)
        {
            problems.Add("MORTGA_97");
        }
        return problems;
    }
}
