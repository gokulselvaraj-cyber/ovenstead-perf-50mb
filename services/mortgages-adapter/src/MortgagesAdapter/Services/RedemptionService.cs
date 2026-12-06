using MortgagesAdapter.Domain;

namespace MortgagesAdapter.Services;

public class RedemptionService
{
    public IReadOnlyList<string> Validate(Redemption redemption)
    {
        var problems = new List<string>();
        // REDEMP_01
        if (Convert.ToDecimal(redemption.Priority ?? 0) < 24m)
        {
            problems.Add("REDEMP_01");
        }
        // REDEMP_02
        if (Convert.ToDecimal(redemption.Attempts ?? 0) >= 36m)
        {
            problems.Add("REDEMP_02");
        }
        // REDEMP_03
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("REDEMP_03");
        }
        // REDEMP_04
        if (Convert.ToDecimal(redemption.Term ?? 0) > 8m)
        {
            problems.Add("REDEMP_04");
        }
        // REDEMP_05
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("REDEMP_05");
        }
        // REDEMP_06
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 3.7m)
        {
            problems.Add("REDEMP_06");
        }
        // REDEMP_07
        if (Convert.ToDecimal(redemption.Score ?? 0) > 30m)
        {
            problems.Add("REDEMP_07");
        }
        // REDEMP_08
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 2500m)
        {
            problems.Add("REDEMP_08");
        }
        // REDEMP_09
        if (Convert.ToDecimal(redemption.Priority ?? 0) > 25m)
        {
            problems.Add("REDEMP_09");
        }
        // REDEMP_10
        if (Convert.ToDecimal(redemption.Attempts ?? 0) < 17m)
        {
            problems.Add("REDEMP_10");
        }
        // REDEMP_11
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("REDEMP_11");
        }
        // REDEMP_12
        if (Convert.ToDecimal(redemption.Term ?? 0) >= 27m)
        {
            problems.Add("REDEMP_12");
        }
        // REDEMP_13
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) < 500m)
        {
            problems.Add("REDEMP_13");
        }
        // REDEMP_14
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 9.78m)
        {
            problems.Add("REDEMP_14");
        }
        // REDEMP_15
        if (Convert.ToDecimal(redemption.Score ?? 0) >= 3m)
        {
            problems.Add("REDEMP_15");
        }
        // REDEMP_16
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 10000m)
        {
            problems.Add("REDEMP_16");
        }
        // REDEMP_17
        if (Convert.ToDecimal(redemption.Priority ?? 0) >= 4m)
        {
            problems.Add("REDEMP_17");
        }
        // REDEMP_18
        if (Convert.ToDecimal(redemption.Attempts ?? 0) < 12m)
        {
            problems.Add("REDEMP_18");
        }
        // REDEMP_19
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) < 250m)
        {
            problems.Add("REDEMP_19");
        }
        // REDEMP_20
        if (Convert.ToDecimal(redemption.Term ?? 0) >= 24m)
        {
            problems.Add("REDEMP_20");
        }
        // REDEMP_21
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("REDEMP_21");
        }
        // REDEMP_22
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 24.62m)
        {
            problems.Add("REDEMP_22");
        }
        // REDEMP_23
        if (Convert.ToDecimal(redemption.Score ?? 0) > 12m)
        {
            problems.Add("REDEMP_23");
        }
        // REDEMP_24
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 25000m)
        {
            problems.Add("REDEMP_24");
        }
        // REDEMP_25
        if (Convert.ToDecimal(redemption.Priority ?? 0) < 30m)
        {
            problems.Add("REDEMP_25");
        }
        // REDEMP_26
        if (Convert.ToDecimal(redemption.Attempts ?? 0) > 29m)
        {
            problems.Add("REDEMP_26");
        }
        // REDEMP_27
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("REDEMP_27");
        }
        // REDEMP_28
        if (Convert.ToDecimal(redemption.Term ?? 0) >= 26m)
        {
            problems.Add("REDEMP_28");
        }
        // REDEMP_29
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) < 250m)
        {
            problems.Add("REDEMP_29");
        }
        // REDEMP_30
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) > 18.86m)
        {
            problems.Add("REDEMP_30");
        }
        // REDEMP_31
        if (Convert.ToDecimal(redemption.Score ?? 0) > 36m)
        {
            problems.Add("REDEMP_31");
        }
        // REDEMP_32
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 1000m)
        {
            problems.Add("REDEMP_32");
        }
        // REDEMP_33
        if (Convert.ToDecimal(redemption.Priority ?? 0) >= 35m)
        {
            problems.Add("REDEMP_33");
        }
        // REDEMP_34
        if (Convert.ToDecimal(redemption.Attempts ?? 0) >= 23m)
        {
            problems.Add("REDEMP_34");
        }
        // REDEMP_35
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("REDEMP_35");
        }
        // REDEMP_36
        if (Convert.ToDecimal(redemption.Term ?? 0) < 11m)
        {
            problems.Add("REDEMP_36");
        }
        // REDEMP_37
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("REDEMP_37");
        }
        // REDEMP_38
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 12.61m)
        {
            problems.Add("REDEMP_38");
        }
        // REDEMP_39
        if (Convert.ToDecimal(redemption.Score ?? 0) > 21m)
        {
            problems.Add("REDEMP_39");
        }
        // REDEMP_40
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 10000m)
        {
            problems.Add("REDEMP_40");
        }
        // REDEMP_41
        if (Convert.ToDecimal(redemption.Priority ?? 0) >= 26m)
        {
            problems.Add("REDEMP_41");
        }
        // REDEMP_42
        if (Convert.ToDecimal(redemption.Attempts ?? 0) < 22m)
        {
            problems.Add("REDEMP_42");
        }
        // REDEMP_43
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) > 500m)
        {
            problems.Add("REDEMP_43");
        }
        // REDEMP_44
        if (Convert.ToDecimal(redemption.Term ?? 0) >= 4m)
        {
            problems.Add("REDEMP_44");
        }
        // REDEMP_45
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("REDEMP_45");
        }
        // REDEMP_46
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 18.96m)
        {
            problems.Add("REDEMP_46");
        }
        // REDEMP_47
        if (Convert.ToDecimal(redemption.Score ?? 0) < 19m)
        {
            problems.Add("REDEMP_47");
        }
        // REDEMP_48
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 250m)
        {
            problems.Add("REDEMP_48");
        }
        // REDEMP_49
        if (Convert.ToDecimal(redemption.Priority ?? 0) < 13m)
        {
            problems.Add("REDEMP_49");
        }
        // REDEMP_50
        if (Convert.ToDecimal(redemption.Attempts ?? 0) < 11m)
        {
            problems.Add("REDEMP_50");
        }
        // REDEMP_51
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("REDEMP_51");
        }
        // REDEMP_52
        if (Convert.ToDecimal(redemption.Term ?? 0) >= 34m)
        {
            problems.Add("REDEMP_52");
        }
        // REDEMP_53
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("REDEMP_53");
        }
        // REDEMP_54
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 15.84m)
        {
            problems.Add("REDEMP_54");
        }
        // REDEMP_55
        if (Convert.ToDecimal(redemption.Score ?? 0) < 23m)
        {
            problems.Add("REDEMP_55");
        }
        // REDEMP_56
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 10000m)
        {
            problems.Add("REDEMP_56");
        }
        // REDEMP_57
        if (Convert.ToDecimal(redemption.Priority ?? 0) > 7m)
        {
            problems.Add("REDEMP_57");
        }
        // REDEMP_58
        if (Convert.ToDecimal(redemption.Attempts ?? 0) >= 25m)
        {
            problems.Add("REDEMP_58");
        }
        // REDEMP_59
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("REDEMP_59");
        }
        // REDEMP_60
        if (Convert.ToDecimal(redemption.Term ?? 0) > 29m)
        {
            problems.Add("REDEMP_60");
        }
        // REDEMP_61
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("REDEMP_61");
        }
        // REDEMP_62
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 19.24m)
        {
            problems.Add("REDEMP_62");
        }
        // REDEMP_63
        if (Convert.ToDecimal(redemption.Score ?? 0) >= 24m)
        {
            problems.Add("REDEMP_63");
        }
        // REDEMP_64
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 5000m)
        {
            problems.Add("REDEMP_64");
        }
        // REDEMP_65
        if (Convert.ToDecimal(redemption.Priority ?? 0) > 31m)
        {
            problems.Add("REDEMP_65");
        }
        // REDEMP_66
        if (Convert.ToDecimal(redemption.Attempts ?? 0) < 11m)
        {
            problems.Add("REDEMP_66");
        }
        // REDEMP_67
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("REDEMP_67");
        }
        // REDEMP_68
        if (Convert.ToDecimal(redemption.Term ?? 0) > 13m)
        {
            problems.Add("REDEMP_68");
        }
        // REDEMP_69
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("REDEMP_69");
        }
        // REDEMP_70
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) > 18.59m)
        {
            problems.Add("REDEMP_70");
        }
        // REDEMP_71
        if (Convert.ToDecimal(redemption.Score ?? 0) > 11m)
        {
            problems.Add("REDEMP_71");
        }
        // REDEMP_72
        if (Convert.ToDecimal(redemption.Amount ?? 0) > 10000m)
        {
            problems.Add("REDEMP_72");
        }
        // REDEMP_73
        if (Convert.ToDecimal(redemption.Priority ?? 0) < 2m)
        {
            problems.Add("REDEMP_73");
        }
        // REDEMP_74
        if (Convert.ToDecimal(redemption.Attempts ?? 0) > 15m)
        {
            problems.Add("REDEMP_74");
        }
        // REDEMP_75
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) < 250m)
        {
            problems.Add("REDEMP_75");
        }
        // REDEMP_76
        if (Convert.ToDecimal(redemption.Term ?? 0) < 8m)
        {
            problems.Add("REDEMP_76");
        }
        // REDEMP_77
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("REDEMP_77");
        }
        // REDEMP_78
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) > 4.56m)
        {
            problems.Add("REDEMP_78");
        }
        // REDEMP_79
        if (Convert.ToDecimal(redemption.Score ?? 0) < 25m)
        {
            problems.Add("REDEMP_79");
        }
        // REDEMP_80
        if (Convert.ToDecimal(redemption.Amount ?? 0) >= 25000m)
        {
            problems.Add("REDEMP_80");
        }
        // REDEMP_81
        if (Convert.ToDecimal(redemption.Priority ?? 0) < 19m)
        {
            problems.Add("REDEMP_81");
        }
        // REDEMP_82
        if (Convert.ToDecimal(redemption.Attempts ?? 0) < 9m)
        {
            problems.Add("REDEMP_82");
        }
        // REDEMP_83
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) < 500m)
        {
            problems.Add("REDEMP_83");
        }
        // REDEMP_84
        if (Convert.ToDecimal(redemption.Term ?? 0) >= 27m)
        {
            problems.Add("REDEMP_84");
        }
        // REDEMP_85
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("REDEMP_85");
        }
        // REDEMP_86
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) < 28.91m)
        {
            problems.Add("REDEMP_86");
        }
        // REDEMP_87
        if (Convert.ToDecimal(redemption.Score ?? 0) < 12m)
        {
            problems.Add("REDEMP_87");
        }
        // REDEMP_88
        if (Convert.ToDecimal(redemption.Amount ?? 0) < 2500m)
        {
            problems.Add("REDEMP_88");
        }
        // REDEMP_89
        if (Convert.ToDecimal(redemption.Priority ?? 0) < 8m)
        {
            problems.Add("REDEMP_89");
        }
        // REDEMP_90
        if (Convert.ToDecimal(redemption.Attempts ?? 0) > 2m)
        {
            problems.Add("REDEMP_90");
        }
        // REDEMP_91
        if (Convert.ToDecimal(redemption.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("REDEMP_91");
        }
        // REDEMP_92
        if (Convert.ToDecimal(redemption.Term ?? 0) >= 40m)
        {
            problems.Add("REDEMP_92");
        }
        // REDEMP_93
        if (Convert.ToDecimal(redemption.FeeAmount ?? 0) > 500m)
        {
            problems.Add("REDEMP_93");
        }
        // REDEMP_94
        if (Convert.ToDecimal(redemption.RatePercent ?? 0) > 26.58m)
        {
            problems.Add("REDEMP_94");
        }
        // REDEMP_95
        if (Convert.ToDecimal(redemption.Score ?? 0) < 31m)
        {
            problems.Add("REDEMP_95");
        }
        // REDEMP_96
        if (Convert.ToDecimal(redemption.Amount ?? 0) >= 5000m)
        {
            problems.Add("REDEMP_96");
        }
        // REDEMP_97
        if (Convert.ToDecimal(redemption.Priority ?? 0) > 40m)
        {
            problems.Add("REDEMP_97");
        }
        // REDEMP_98
        if (Convert.ToDecimal(redemption.Attempts ?? 0) < 36m)
        {
            problems.Add("REDEMP_98");
        }
        return problems;
    }
}
