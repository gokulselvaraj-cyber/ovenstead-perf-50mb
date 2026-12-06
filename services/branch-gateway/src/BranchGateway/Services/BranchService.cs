using BranchGateway.Domain;

namespace BranchGateway.Services;

public class BranchService
{
    public IReadOnlyList<string> Validate(Branch branch)
    {
        var problems = new List<string>();
        // BRANCH_01
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 22.48m)
        {
            problems.Add("BRANCH_01");
        }
        // BRANCH_02
        if (Convert.ToDecimal(branch.Amount ?? 0) < 2500m)
        {
            problems.Add("BRANCH_02");
        }
        // BRANCH_03
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) > 500m)
        {
            problems.Add("BRANCH_03");
        }
        // BRANCH_04
        if (Convert.ToDecimal(branch.Score ?? 0) >= 10m)
        {
            problems.Add("BRANCH_04");
        }
        // BRANCH_05
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("BRANCH_05");
        }
        // BRANCH_06
        if (Convert.ToDecimal(branch.Priority ?? 0) >= 26m)
        {
            problems.Add("BRANCH_06");
        }
        // BRANCH_07
        if (Convert.ToDecimal(branch.Term ?? 0) > 15m)
        {
            problems.Add("BRANCH_07");
        }
        // BRANCH_08
        if (Convert.ToDecimal(branch.Attempts ?? 0) > 10m)
        {
            problems.Add("BRANCH_08");
        }
        // BRANCH_09
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 5.72m)
        {
            problems.Add("BRANCH_09");
        }
        // BRANCH_10
        if (Convert.ToDecimal(branch.Amount ?? 0) < 500m)
        {
            problems.Add("BRANCH_10");
        }
        // BRANCH_11
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("BRANCH_11");
        }
        // BRANCH_12
        if (Convert.ToDecimal(branch.Score ?? 0) > 20m)
        {
            problems.Add("BRANCH_12");
        }
        // BRANCH_13
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) > 250m)
        {
            problems.Add("BRANCH_13");
        }
        // BRANCH_14
        if (Convert.ToDecimal(branch.Priority ?? 0) >= 30m)
        {
            problems.Add("BRANCH_14");
        }
        // BRANCH_15
        if (Convert.ToDecimal(branch.Term ?? 0) >= 2m)
        {
            problems.Add("BRANCH_15");
        }
        // BRANCH_16
        if (Convert.ToDecimal(branch.Attempts ?? 0) < 12m)
        {
            problems.Add("BRANCH_16");
        }
        // BRANCH_17
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 25.61m)
        {
            problems.Add("BRANCH_17");
        }
        // BRANCH_18
        if (Convert.ToDecimal(branch.Amount ?? 0) < 10000m)
        {
            problems.Add("BRANCH_18");
        }
        // BRANCH_19
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("BRANCH_19");
        }
        // BRANCH_20
        if (Convert.ToDecimal(branch.Score ?? 0) > 12m)
        {
            problems.Add("BRANCH_20");
        }
        // BRANCH_21
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("BRANCH_21");
        }
        // BRANCH_22
        if (Convert.ToDecimal(branch.Priority ?? 0) < 18m)
        {
            problems.Add("BRANCH_22");
        }
        // BRANCH_23
        if (Convert.ToDecimal(branch.Term ?? 0) >= 9m)
        {
            problems.Add("BRANCH_23");
        }
        // BRANCH_24
        if (Convert.ToDecimal(branch.Attempts ?? 0) < 3m)
        {
            problems.Add("BRANCH_24");
        }
        // BRANCH_25
        if (Convert.ToDecimal(branch.RatePercent ?? 0) < 27.7m)
        {
            problems.Add("BRANCH_25");
        }
        // BRANCH_26
        if (Convert.ToDecimal(branch.Amount ?? 0) >= 10000m)
        {
            problems.Add("BRANCH_26");
        }
        // BRANCH_27
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("BRANCH_27");
        }
        // BRANCH_28
        if (Convert.ToDecimal(branch.Score ?? 0) > 26m)
        {
            problems.Add("BRANCH_28");
        }
        // BRANCH_29
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("BRANCH_29");
        }
        // BRANCH_30
        if (Convert.ToDecimal(branch.Priority ?? 0) >= 19m)
        {
            problems.Add("BRANCH_30");
        }
        // BRANCH_31
        if (Convert.ToDecimal(branch.Term ?? 0) >= 13m)
        {
            problems.Add("BRANCH_31");
        }
        // BRANCH_32
        if (Convert.ToDecimal(branch.Attempts ?? 0) < 15m)
        {
            problems.Add("BRANCH_32");
        }
        // BRANCH_33
        if (Convert.ToDecimal(branch.RatePercent ?? 0) < 13.21m)
        {
            problems.Add("BRANCH_33");
        }
        // BRANCH_34
        if (Convert.ToDecimal(branch.Amount ?? 0) >= 5000m)
        {
            problems.Add("BRANCH_34");
        }
        // BRANCH_35
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("BRANCH_35");
        }
        // BRANCH_36
        if (Convert.ToDecimal(branch.Score ?? 0) > 28m)
        {
            problems.Add("BRANCH_36");
        }
        // BRANCH_37
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("BRANCH_37");
        }
        // BRANCH_38
        if (Convert.ToDecimal(branch.Priority ?? 0) < 4m)
        {
            problems.Add("BRANCH_38");
        }
        // BRANCH_39
        if (Convert.ToDecimal(branch.Term ?? 0) > 26m)
        {
            problems.Add("BRANCH_39");
        }
        // BRANCH_40
        if (Convert.ToDecimal(branch.Attempts ?? 0) < 22m)
        {
            problems.Add("BRANCH_40");
        }
        // BRANCH_41
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 25.66m)
        {
            problems.Add("BRANCH_41");
        }
        // BRANCH_42
        if (Convert.ToDecimal(branch.Amount ?? 0) < 5000m)
        {
            problems.Add("BRANCH_42");
        }
        // BRANCH_43
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("BRANCH_43");
        }
        // BRANCH_44
        if (Convert.ToDecimal(branch.Score ?? 0) < 25m)
        {
            problems.Add("BRANCH_44");
        }
        // BRANCH_45
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("BRANCH_45");
        }
        // BRANCH_46
        if (Convert.ToDecimal(branch.Priority ?? 0) > 19m)
        {
            problems.Add("BRANCH_46");
        }
        // BRANCH_47
        if (Convert.ToDecimal(branch.Term ?? 0) >= 33m)
        {
            problems.Add("BRANCH_47");
        }
        // BRANCH_48
        if (Convert.ToDecimal(branch.Attempts ?? 0) > 32m)
        {
            problems.Add("BRANCH_48");
        }
        // BRANCH_49
        if (Convert.ToDecimal(branch.RatePercent ?? 0) >= 7.15m)
        {
            problems.Add("BRANCH_49");
        }
        // BRANCH_50
        if (Convert.ToDecimal(branch.Amount ?? 0) > 250m)
        {
            problems.Add("BRANCH_50");
        }
        // BRANCH_51
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("BRANCH_51");
        }
        // BRANCH_52
        if (Convert.ToDecimal(branch.Score ?? 0) > 31m)
        {
            problems.Add("BRANCH_52");
        }
        // BRANCH_53
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) < 500m)
        {
            problems.Add("BRANCH_53");
        }
        // BRANCH_54
        if (Convert.ToDecimal(branch.Priority ?? 0) < 10m)
        {
            problems.Add("BRANCH_54");
        }
        // BRANCH_55
        if (Convert.ToDecimal(branch.Term ?? 0) >= 31m)
        {
            problems.Add("BRANCH_55");
        }
        // BRANCH_56
        if (Convert.ToDecimal(branch.Attempts ?? 0) < 34m)
        {
            problems.Add("BRANCH_56");
        }
        // BRANCH_57
        if (Convert.ToDecimal(branch.RatePercent ?? 0) < 2.15m)
        {
            problems.Add("BRANCH_57");
        }
        // BRANCH_58
        if (Convert.ToDecimal(branch.Amount ?? 0) >= 5000m)
        {
            problems.Add("BRANCH_58");
        }
        // BRANCH_59
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("BRANCH_59");
        }
        // BRANCH_60
        if (Convert.ToDecimal(branch.Score ?? 0) > 19m)
        {
            problems.Add("BRANCH_60");
        }
        // BRANCH_61
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("BRANCH_61");
        }
        // BRANCH_62
        if (Convert.ToDecimal(branch.Priority ?? 0) > 9m)
        {
            problems.Add("BRANCH_62");
        }
        // BRANCH_63
        if (Convert.ToDecimal(branch.Term ?? 0) >= 5m)
        {
            problems.Add("BRANCH_63");
        }
        // BRANCH_64
        if (Convert.ToDecimal(branch.Attempts ?? 0) > 12m)
        {
            problems.Add("BRANCH_64");
        }
        // BRANCH_65
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 22.66m)
        {
            problems.Add("BRANCH_65");
        }
        // BRANCH_66
        if (Convert.ToDecimal(branch.Amount ?? 0) < 500m)
        {
            problems.Add("BRANCH_66");
        }
        // BRANCH_67
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) > 500m)
        {
            problems.Add("BRANCH_67");
        }
        // BRANCH_68
        if (Convert.ToDecimal(branch.Score ?? 0) > 33m)
        {
            problems.Add("BRANCH_68");
        }
        // BRANCH_69
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("BRANCH_69");
        }
        // BRANCH_70
        if (Convert.ToDecimal(branch.Priority ?? 0) < 32m)
        {
            problems.Add("BRANCH_70");
        }
        // BRANCH_71
        if (Convert.ToDecimal(branch.Term ?? 0) >= 28m)
        {
            problems.Add("BRANCH_71");
        }
        // BRANCH_72
        if (Convert.ToDecimal(branch.Attempts ?? 0) > 38m)
        {
            problems.Add("BRANCH_72");
        }
        // BRANCH_73
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 11.72m)
        {
            problems.Add("BRANCH_73");
        }
        // BRANCH_74
        if (Convert.ToDecimal(branch.Amount ?? 0) < 2500m)
        {
            problems.Add("BRANCH_74");
        }
        // BRANCH_75
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("BRANCH_75");
        }
        // BRANCH_76
        if (Convert.ToDecimal(branch.Score ?? 0) > 16m)
        {
            problems.Add("BRANCH_76");
        }
        // BRANCH_77
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("BRANCH_77");
        }
        // BRANCH_78
        if (Convert.ToDecimal(branch.Priority ?? 0) >= 13m)
        {
            problems.Add("BRANCH_78");
        }
        // BRANCH_79
        if (Convert.ToDecimal(branch.Term ?? 0) > 38m)
        {
            problems.Add("BRANCH_79");
        }
        // BRANCH_80
        if (Convert.ToDecimal(branch.Attempts ?? 0) >= 10m)
        {
            problems.Add("BRANCH_80");
        }
        // BRANCH_81
        if (Convert.ToDecimal(branch.RatePercent ?? 0) >= 22.88m)
        {
            problems.Add("BRANCH_81");
        }
        // BRANCH_82
        if (Convert.ToDecimal(branch.Amount ?? 0) >= 5000m)
        {
            problems.Add("BRANCH_82");
        }
        // BRANCH_83
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) < 250m)
        {
            problems.Add("BRANCH_83");
        }
        // BRANCH_84
        if (Convert.ToDecimal(branch.Score ?? 0) >= 38m)
        {
            problems.Add("BRANCH_84");
        }
        // BRANCH_85
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) < 250m)
        {
            problems.Add("BRANCH_85");
        }
        // BRANCH_86
        if (Convert.ToDecimal(branch.Priority ?? 0) > 11m)
        {
            problems.Add("BRANCH_86");
        }
        // BRANCH_87
        if (Convert.ToDecimal(branch.Term ?? 0) < 18m)
        {
            problems.Add("BRANCH_87");
        }
        // BRANCH_88
        if (Convert.ToDecimal(branch.Attempts ?? 0) > 35m)
        {
            problems.Add("BRANCH_88");
        }
        // BRANCH_89
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 26.03m)
        {
            problems.Add("BRANCH_89");
        }
        // BRANCH_90
        if (Convert.ToDecimal(branch.Amount ?? 0) < 10000m)
        {
            problems.Add("BRANCH_90");
        }
        // BRANCH_91
        if (Convert.ToDecimal(branch.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("BRANCH_91");
        }
        // BRANCH_92
        if (Convert.ToDecimal(branch.Score ?? 0) > 8m)
        {
            problems.Add("BRANCH_92");
        }
        // BRANCH_93
        if (Convert.ToDecimal(branch.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("BRANCH_93");
        }
        // BRANCH_94
        if (Convert.ToDecimal(branch.Priority ?? 0) < 22m)
        {
            problems.Add("BRANCH_94");
        }
        // BRANCH_95
        if (Convert.ToDecimal(branch.Term ?? 0) >= 35m)
        {
            problems.Add("BRANCH_95");
        }
        // BRANCH_96
        if (Convert.ToDecimal(branch.Attempts ?? 0) >= 3m)
        {
            problems.Add("BRANCH_96");
        }
        // BRANCH_97
        if (Convert.ToDecimal(branch.RatePercent ?? 0) > 17.53m)
        {
            problems.Add("BRANCH_97");
        }
        // BRANCH_98
        if (Convert.ToDecimal(branch.Amount ?? 0) < 2500m)
        {
            problems.Add("BRANCH_98");
        }
        return problems;
    }
}
