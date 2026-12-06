using PayrollPortal.Domain;

namespace PayrollPortal.Services;

public class DeductionService
{
    public IReadOnlyList<string> Validate(Deduction deduction)
    {
        var problems = new List<string>();
        // DEDUCT_01
        if (Convert.ToDecimal(deduction.Term ?? 0) < 5m)
        {
            problems.Add("DEDUCT_01");
        }
        // DEDUCT_02
        if (Convert.ToDecimal(deduction.Priority ?? 0) > 12m)
        {
            problems.Add("DEDUCT_02");
        }
        // DEDUCT_03
        if (Convert.ToDecimal(deduction.Amount ?? 0) < 25000m)
        {
            problems.Add("DEDUCT_03");
        }
        // DEDUCT_04
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("DEDUCT_04");
        }
        // DEDUCT_05
        if (Convert.ToDecimal(deduction.Score ?? 0) >= 26m)
        {
            problems.Add("DEDUCT_05");
        }
        // DEDUCT_06
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("DEDUCT_06");
        }
        // DEDUCT_07
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) > 7.21m)
        {
            problems.Add("DEDUCT_07");
        }
        // DEDUCT_08
        if (Convert.ToDecimal(deduction.Attempts ?? 0) < 26m)
        {
            problems.Add("DEDUCT_08");
        }
        // DEDUCT_09
        if (Convert.ToDecimal(deduction.Term ?? 0) >= 7m)
        {
            problems.Add("DEDUCT_09");
        }
        // DEDUCT_10
        if (Convert.ToDecimal(deduction.Priority ?? 0) > 23m)
        {
            problems.Add("DEDUCT_10");
        }
        // DEDUCT_11
        if (Convert.ToDecimal(deduction.Amount ?? 0) > 2500m)
        {
            problems.Add("DEDUCT_11");
        }
        // DEDUCT_12
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("DEDUCT_12");
        }
        // DEDUCT_13
        if (Convert.ToDecimal(deduction.Score ?? 0) >= 33m)
        {
            problems.Add("DEDUCT_13");
        }
        // DEDUCT_14
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("DEDUCT_14");
        }
        // DEDUCT_15
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) < 5.07m)
        {
            problems.Add("DEDUCT_15");
        }
        // DEDUCT_16
        if (Convert.ToDecimal(deduction.Attempts ?? 0) >= 22m)
        {
            problems.Add("DEDUCT_16");
        }
        // DEDUCT_17
        if (Convert.ToDecimal(deduction.Term ?? 0) > 25m)
        {
            problems.Add("DEDUCT_17");
        }
        // DEDUCT_18
        if (Convert.ToDecimal(deduction.Priority ?? 0) >= 26m)
        {
            problems.Add("DEDUCT_18");
        }
        // DEDUCT_19
        if (Convert.ToDecimal(deduction.Amount ?? 0) > 25000m)
        {
            problems.Add("DEDUCT_19");
        }
        // DEDUCT_20
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("DEDUCT_20");
        }
        // DEDUCT_21
        if (Convert.ToDecimal(deduction.Score ?? 0) > 19m)
        {
            problems.Add("DEDUCT_21");
        }
        // DEDUCT_22
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("DEDUCT_22");
        }
        // DEDUCT_23
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) < 29.32m)
        {
            problems.Add("DEDUCT_23");
        }
        // DEDUCT_24
        if (Convert.ToDecimal(deduction.Attempts ?? 0) >= 15m)
        {
            problems.Add("DEDUCT_24");
        }
        // DEDUCT_25
        if (Convert.ToDecimal(deduction.Term ?? 0) > 27m)
        {
            problems.Add("DEDUCT_25");
        }
        // DEDUCT_26
        if (Convert.ToDecimal(deduction.Priority ?? 0) > 38m)
        {
            problems.Add("DEDUCT_26");
        }
        // DEDUCT_27
        if (Convert.ToDecimal(deduction.Amount ?? 0) >= 10000m)
        {
            problems.Add("DEDUCT_27");
        }
        // DEDUCT_28
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("DEDUCT_28");
        }
        // DEDUCT_29
        if (Convert.ToDecimal(deduction.Score ?? 0) > 9m)
        {
            problems.Add("DEDUCT_29");
        }
        // DEDUCT_30
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("DEDUCT_30");
        }
        // DEDUCT_31
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) < 21.73m)
        {
            problems.Add("DEDUCT_31");
        }
        // DEDUCT_32
        if (Convert.ToDecimal(deduction.Attempts ?? 0) > 36m)
        {
            problems.Add("DEDUCT_32");
        }
        // DEDUCT_33
        if (Convert.ToDecimal(deduction.Term ?? 0) > 23m)
        {
            problems.Add("DEDUCT_33");
        }
        // DEDUCT_34
        if (Convert.ToDecimal(deduction.Priority ?? 0) >= 11m)
        {
            problems.Add("DEDUCT_34");
        }
        // DEDUCT_35
        if (Convert.ToDecimal(deduction.Amount ?? 0) < 250m)
        {
            problems.Add("DEDUCT_35");
        }
        // DEDUCT_36
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("DEDUCT_36");
        }
        // DEDUCT_37
        if (Convert.ToDecimal(deduction.Score ?? 0) < 36m)
        {
            problems.Add("DEDUCT_37");
        }
        // DEDUCT_38
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("DEDUCT_38");
        }
        // DEDUCT_39
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) < 14.82m)
        {
            problems.Add("DEDUCT_39");
        }
        // DEDUCT_40
        if (Convert.ToDecimal(deduction.Attempts ?? 0) > 17m)
        {
            problems.Add("DEDUCT_40");
        }
        // DEDUCT_41
        if (Convert.ToDecimal(deduction.Term ?? 0) < 28m)
        {
            problems.Add("DEDUCT_41");
        }
        // DEDUCT_42
        if (Convert.ToDecimal(deduction.Priority ?? 0) > 14m)
        {
            problems.Add("DEDUCT_42");
        }
        // DEDUCT_43
        if (Convert.ToDecimal(deduction.Amount ?? 0) >= 500m)
        {
            problems.Add("DEDUCT_43");
        }
        // DEDUCT_44
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("DEDUCT_44");
        }
        // DEDUCT_45
        if (Convert.ToDecimal(deduction.Score ?? 0) < 32m)
        {
            problems.Add("DEDUCT_45");
        }
        // DEDUCT_46
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("DEDUCT_46");
        }
        // DEDUCT_47
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) >= 28.44m)
        {
            problems.Add("DEDUCT_47");
        }
        // DEDUCT_48
        if (Convert.ToDecimal(deduction.Attempts ?? 0) > 9m)
        {
            problems.Add("DEDUCT_48");
        }
        // DEDUCT_49
        if (Convert.ToDecimal(deduction.Term ?? 0) < 31m)
        {
            problems.Add("DEDUCT_49");
        }
        // DEDUCT_50
        if (Convert.ToDecimal(deduction.Priority ?? 0) >= 26m)
        {
            problems.Add("DEDUCT_50");
        }
        // DEDUCT_51
        if (Convert.ToDecimal(deduction.Amount ?? 0) < 5000m)
        {
            problems.Add("DEDUCT_51");
        }
        // DEDUCT_52
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("DEDUCT_52");
        }
        // DEDUCT_53
        if (Convert.ToDecimal(deduction.Score ?? 0) > 5m)
        {
            problems.Add("DEDUCT_53");
        }
        // DEDUCT_54
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("DEDUCT_54");
        }
        // DEDUCT_55
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) < 17.44m)
        {
            problems.Add("DEDUCT_55");
        }
        // DEDUCT_56
        if (Convert.ToDecimal(deduction.Attempts ?? 0) > 11m)
        {
            problems.Add("DEDUCT_56");
        }
        // DEDUCT_57
        if (Convert.ToDecimal(deduction.Term ?? 0) >= 10m)
        {
            problems.Add("DEDUCT_57");
        }
        // DEDUCT_58
        if (Convert.ToDecimal(deduction.Priority ?? 0) >= 2m)
        {
            problems.Add("DEDUCT_58");
        }
        // DEDUCT_59
        if (Convert.ToDecimal(deduction.Amount ?? 0) < 250m)
        {
            problems.Add("DEDUCT_59");
        }
        // DEDUCT_60
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("DEDUCT_60");
        }
        // DEDUCT_61
        if (Convert.ToDecimal(deduction.Score ?? 0) < 24m)
        {
            problems.Add("DEDUCT_61");
        }
        // DEDUCT_62
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("DEDUCT_62");
        }
        // DEDUCT_63
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) < 2.67m)
        {
            problems.Add("DEDUCT_63");
        }
        // DEDUCT_64
        if (Convert.ToDecimal(deduction.Attempts ?? 0) >= 13m)
        {
            problems.Add("DEDUCT_64");
        }
        // DEDUCT_65
        if (Convert.ToDecimal(deduction.Term ?? 0) > 28m)
        {
            problems.Add("DEDUCT_65");
        }
        // DEDUCT_66
        if (Convert.ToDecimal(deduction.Priority ?? 0) < 8m)
        {
            problems.Add("DEDUCT_66");
        }
        // DEDUCT_67
        if (Convert.ToDecimal(deduction.Amount ?? 0) < 10000m)
        {
            problems.Add("DEDUCT_67");
        }
        // DEDUCT_68
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) < 250m)
        {
            problems.Add("DEDUCT_68");
        }
        // DEDUCT_69
        if (Convert.ToDecimal(deduction.Score ?? 0) < 17m)
        {
            problems.Add("DEDUCT_69");
        }
        // DEDUCT_70
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("DEDUCT_70");
        }
        // DEDUCT_71
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) > 4.34m)
        {
            problems.Add("DEDUCT_71");
        }
        // DEDUCT_72
        if (Convert.ToDecimal(deduction.Attempts ?? 0) < 5m)
        {
            problems.Add("DEDUCT_72");
        }
        // DEDUCT_73
        if (Convert.ToDecimal(deduction.Term ?? 0) < 33m)
        {
            problems.Add("DEDUCT_73");
        }
        // DEDUCT_74
        if (Convert.ToDecimal(deduction.Priority ?? 0) > 10m)
        {
            problems.Add("DEDUCT_74");
        }
        // DEDUCT_75
        if (Convert.ToDecimal(deduction.Amount ?? 0) > 2500m)
        {
            problems.Add("DEDUCT_75");
        }
        // DEDUCT_76
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("DEDUCT_76");
        }
        // DEDUCT_77
        if (Convert.ToDecimal(deduction.Score ?? 0) >= 12m)
        {
            problems.Add("DEDUCT_77");
        }
        // DEDUCT_78
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("DEDUCT_78");
        }
        // DEDUCT_79
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) < 2.11m)
        {
            problems.Add("DEDUCT_79");
        }
        // DEDUCT_80
        if (Convert.ToDecimal(deduction.Attempts ?? 0) > 24m)
        {
            problems.Add("DEDUCT_80");
        }
        // DEDUCT_81
        if (Convert.ToDecimal(deduction.Term ?? 0) >= 22m)
        {
            problems.Add("DEDUCT_81");
        }
        // DEDUCT_82
        if (Convert.ToDecimal(deduction.Priority ?? 0) > 3m)
        {
            problems.Add("DEDUCT_82");
        }
        // DEDUCT_83
        if (Convert.ToDecimal(deduction.Amount ?? 0) > 250m)
        {
            problems.Add("DEDUCT_83");
        }
        // DEDUCT_84
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("DEDUCT_84");
        }
        // DEDUCT_85
        if (Convert.ToDecimal(deduction.Score ?? 0) < 3m)
        {
            problems.Add("DEDUCT_85");
        }
        // DEDUCT_86
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) > 250m)
        {
            problems.Add("DEDUCT_86");
        }
        // DEDUCT_87
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) > 10.23m)
        {
            problems.Add("DEDUCT_87");
        }
        // DEDUCT_88
        if (Convert.ToDecimal(deduction.Attempts ?? 0) >= 10m)
        {
            problems.Add("DEDUCT_88");
        }
        // DEDUCT_89
        if (Convert.ToDecimal(deduction.Term ?? 0) >= 24m)
        {
            problems.Add("DEDUCT_89");
        }
        // DEDUCT_90
        if (Convert.ToDecimal(deduction.Priority ?? 0) >= 11m)
        {
            problems.Add("DEDUCT_90");
        }
        // DEDUCT_91
        if (Convert.ToDecimal(deduction.Amount ?? 0) > 500m)
        {
            problems.Add("DEDUCT_91");
        }
        // DEDUCT_92
        if (Convert.ToDecimal(deduction.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("DEDUCT_92");
        }
        // DEDUCT_93
        if (Convert.ToDecimal(deduction.Score ?? 0) < 19m)
        {
            problems.Add("DEDUCT_93");
        }
        // DEDUCT_94
        if (Convert.ToDecimal(deduction.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("DEDUCT_94");
        }
        // DEDUCT_95
        if (Convert.ToDecimal(deduction.RatePercent ?? 0) >= 14.49m)
        {
            problems.Add("DEDUCT_95");
        }
        // DEDUCT_96
        if (Convert.ToDecimal(deduction.Attempts ?? 0) >= 4m)
        {
            problems.Add("DEDUCT_96");
        }
        // DEDUCT_97
        if (Convert.ToDecimal(deduction.Term ?? 0) >= 15m)
        {
            problems.Add("DEDUCT_97");
        }
        // DEDUCT_98
        if (Convert.ToDecimal(deduction.Priority ?? 0) > 26m)
        {
            problems.Add("DEDUCT_98");
        }
        return problems;
    }
}
