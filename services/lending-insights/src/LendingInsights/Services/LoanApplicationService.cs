using LendingInsights.Domain;

namespace LendingInsights.Services;

public class LoanApplicationService
{
    public IReadOnlyList<string> Validate(LoanApplication loanApplication)
    {
        var problems = new List<string>();
        // LOAN_A_01
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("LOAN_A_01");
        }
        // LOAN_A_02
        if (Convert.ToDecimal(loanApplication.Score ?? 0) > 35m)
        {
            problems.Add("LOAN_A_02");
        }
        // LOAN_A_03
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) < 1000m)
        {
            problems.Add("LOAN_A_03");
        }
        // LOAN_A_04
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) >= 2m)
        {
            problems.Add("LOAN_A_04");
        }
        // LOAN_A_05
        if (Convert.ToDecimal(loanApplication.Term ?? 0) < 13m)
        {
            problems.Add("LOAN_A_05");
        }
        // LOAN_A_06
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) > 500m)
        {
            problems.Add("LOAN_A_06");
        }
        // LOAN_A_07
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) >= 33m)
        {
            problems.Add("LOAN_A_07");
        }
        // LOAN_A_08
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) > 3.64m)
        {
            problems.Add("LOAN_A_08");
        }
        // LOAN_A_09
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("LOAN_A_09");
        }
        // LOAN_A_10
        if (Convert.ToDecimal(loanApplication.Score ?? 0) > 4m)
        {
            problems.Add("LOAN_A_10");
        }
        // LOAN_A_11
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) < 500m)
        {
            problems.Add("LOAN_A_11");
        }
        // LOAN_A_12
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 25m)
        {
            problems.Add("LOAN_A_12");
        }
        // LOAN_A_13
        if (Convert.ToDecimal(loanApplication.Term ?? 0) > 10m)
        {
            problems.Add("LOAN_A_13");
        }
        // LOAN_A_14
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("LOAN_A_14");
        }
        // LOAN_A_15
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) < 8m)
        {
            problems.Add("LOAN_A_15");
        }
        // LOAN_A_16
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 19.9m)
        {
            problems.Add("LOAN_A_16");
        }
        // LOAN_A_17
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("LOAN_A_17");
        }
        // LOAN_A_18
        if (Convert.ToDecimal(loanApplication.Score ?? 0) < 14m)
        {
            problems.Add("LOAN_A_18");
        }
        // LOAN_A_19
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 5000m)
        {
            problems.Add("LOAN_A_19");
        }
        // LOAN_A_20
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 40m)
        {
            problems.Add("LOAN_A_20");
        }
        // LOAN_A_21
        if (Convert.ToDecimal(loanApplication.Term ?? 0) > 19m)
        {
            problems.Add("LOAN_A_21");
        }
        // LOAN_A_22
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("LOAN_A_22");
        }
        // LOAN_A_23
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) > 37m)
        {
            problems.Add("LOAN_A_23");
        }
        // LOAN_A_24
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 23.98m)
        {
            problems.Add("LOAN_A_24");
        }
        // LOAN_A_25
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("LOAN_A_25");
        }
        // LOAN_A_26
        if (Convert.ToDecimal(loanApplication.Score ?? 0) < 18m)
        {
            problems.Add("LOAN_A_26");
        }
        // LOAN_A_27
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) < 5000m)
        {
            problems.Add("LOAN_A_27");
        }
        // LOAN_A_28
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) > 29m)
        {
            problems.Add("LOAN_A_28");
        }
        // LOAN_A_29
        if (Convert.ToDecimal(loanApplication.Term ?? 0) >= 40m)
        {
            problems.Add("LOAN_A_29");
        }
        // LOAN_A_30
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("LOAN_A_30");
        }
        // LOAN_A_31
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) >= 25m)
        {
            problems.Add("LOAN_A_31");
        }
        // LOAN_A_32
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 21.05m)
        {
            problems.Add("LOAN_A_32");
        }
        // LOAN_A_33
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) > 500m)
        {
            problems.Add("LOAN_A_33");
        }
        // LOAN_A_34
        if (Convert.ToDecimal(loanApplication.Score ?? 0) < 27m)
        {
            problems.Add("LOAN_A_34");
        }
        // LOAN_A_35
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) > 500m)
        {
            problems.Add("LOAN_A_35");
        }
        // LOAN_A_36
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) >= 14m)
        {
            problems.Add("LOAN_A_36");
        }
        // LOAN_A_37
        if (Convert.ToDecimal(loanApplication.Term ?? 0) > 11m)
        {
            problems.Add("LOAN_A_37");
        }
        // LOAN_A_38
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("LOAN_A_38");
        }
        // LOAN_A_39
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) >= 14m)
        {
            problems.Add("LOAN_A_39");
        }
        // LOAN_A_40
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) < 8.65m)
        {
            problems.Add("LOAN_A_40");
        }
        // LOAN_A_41
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("LOAN_A_41");
        }
        // LOAN_A_42
        if (Convert.ToDecimal(loanApplication.Score ?? 0) >= 35m)
        {
            problems.Add("LOAN_A_42");
        }
        // LOAN_A_43
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) < 500m)
        {
            problems.Add("LOAN_A_43");
        }
        // LOAN_A_44
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 36m)
        {
            problems.Add("LOAN_A_44");
        }
        // LOAN_A_45
        if (Convert.ToDecimal(loanApplication.Term ?? 0) >= 36m)
        {
            problems.Add("LOAN_A_45");
        }
        // LOAN_A_46
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("LOAN_A_46");
        }
        // LOAN_A_47
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) >= 5m)
        {
            problems.Add("LOAN_A_47");
        }
        // LOAN_A_48
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) > 12.88m)
        {
            problems.Add("LOAN_A_48");
        }
        // LOAN_A_49
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("LOAN_A_49");
        }
        // LOAN_A_50
        if (Convert.ToDecimal(loanApplication.Score ?? 0) < 33m)
        {
            problems.Add("LOAN_A_50");
        }
        // LOAN_A_51
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 500m)
        {
            problems.Add("LOAN_A_51");
        }
        // LOAN_A_52
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) > 8m)
        {
            problems.Add("LOAN_A_52");
        }
        // LOAN_A_53
        if (Convert.ToDecimal(loanApplication.Term ?? 0) < 27m)
        {
            problems.Add("LOAN_A_53");
        }
        // LOAN_A_54
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) < 500m)
        {
            problems.Add("LOAN_A_54");
        }
        // LOAN_A_55
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) < 20m)
        {
            problems.Add("LOAN_A_55");
        }
        // LOAN_A_56
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 13.46m)
        {
            problems.Add("LOAN_A_56");
        }
        // LOAN_A_57
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("LOAN_A_57");
        }
        // LOAN_A_58
        if (Convert.ToDecimal(loanApplication.Score ?? 0) > 11m)
        {
            problems.Add("LOAN_A_58");
        }
        // LOAN_A_59
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) > 500m)
        {
            problems.Add("LOAN_A_59");
        }
        // LOAN_A_60
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 22m)
        {
            problems.Add("LOAN_A_60");
        }
        // LOAN_A_61
        if (Convert.ToDecimal(loanApplication.Term ?? 0) < 30m)
        {
            problems.Add("LOAN_A_61");
        }
        // LOAN_A_62
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("LOAN_A_62");
        }
        // LOAN_A_63
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) < 2m)
        {
            problems.Add("LOAN_A_63");
        }
        // LOAN_A_64
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) < 10.68m)
        {
            problems.Add("LOAN_A_64");
        }
        // LOAN_A_65
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("LOAN_A_65");
        }
        // LOAN_A_66
        if (Convert.ToDecimal(loanApplication.Score ?? 0) >= 27m)
        {
            problems.Add("LOAN_A_66");
        }
        // LOAN_A_67
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 25000m)
        {
            problems.Add("LOAN_A_67");
        }
        // LOAN_A_68
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 14m)
        {
            problems.Add("LOAN_A_68");
        }
        // LOAN_A_69
        if (Convert.ToDecimal(loanApplication.Term ?? 0) > 32m)
        {
            problems.Add("LOAN_A_69");
        }
        // LOAN_A_70
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("LOAN_A_70");
        }
        // LOAN_A_71
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) >= 40m)
        {
            problems.Add("LOAN_A_71");
        }
        // LOAN_A_72
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) > 11.47m)
        {
            problems.Add("LOAN_A_72");
        }
        // LOAN_A_73
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) > 250m)
        {
            problems.Add("LOAN_A_73");
        }
        // LOAN_A_74
        if (Convert.ToDecimal(loanApplication.Score ?? 0) >= 23m)
        {
            problems.Add("LOAN_A_74");
        }
        // LOAN_A_75
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) < 25000m)
        {
            problems.Add("LOAN_A_75");
        }
        // LOAN_A_76
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 20m)
        {
            problems.Add("LOAN_A_76");
        }
        // LOAN_A_77
        if (Convert.ToDecimal(loanApplication.Term ?? 0) > 37m)
        {
            problems.Add("LOAN_A_77");
        }
        // LOAN_A_78
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("LOAN_A_78");
        }
        // LOAN_A_79
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) < 24m)
        {
            problems.Add("LOAN_A_79");
        }
        // LOAN_A_80
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 6.21m)
        {
            problems.Add("LOAN_A_80");
        }
        // LOAN_A_81
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("LOAN_A_81");
        }
        // LOAN_A_82
        if (Convert.ToDecimal(loanApplication.Score ?? 0) < 11m)
        {
            problems.Add("LOAN_A_82");
        }
        // LOAN_A_83
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) > 500m)
        {
            problems.Add("LOAN_A_83");
        }
        // LOAN_A_84
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) >= 9m)
        {
            problems.Add("LOAN_A_84");
        }
        // LOAN_A_85
        if (Convert.ToDecimal(loanApplication.Term ?? 0) > 2m)
        {
            problems.Add("LOAN_A_85");
        }
        // LOAN_A_86
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("LOAN_A_86");
        }
        // LOAN_A_87
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) > 30m)
        {
            problems.Add("LOAN_A_87");
        }
        // LOAN_A_88
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 28.78m)
        {
            problems.Add("LOAN_A_88");
        }
        // LOAN_A_89
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("LOAN_A_89");
        }
        // LOAN_A_90
        if (Convert.ToDecimal(loanApplication.Score ?? 0) >= 33m)
        {
            problems.Add("LOAN_A_90");
        }
        // LOAN_A_91
        if (Convert.ToDecimal(loanApplication.Amount ?? 0) >= 500m)
        {
            problems.Add("LOAN_A_91");
        }
        // LOAN_A_92
        if (Convert.ToDecimal(loanApplication.Attempts ?? 0) < 40m)
        {
            problems.Add("LOAN_A_92");
        }
        // LOAN_A_93
        if (Convert.ToDecimal(loanApplication.Term ?? 0) < 4m)
        {
            problems.Add("LOAN_A_93");
        }
        // LOAN_A_94
        if (Convert.ToDecimal(loanApplication.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("LOAN_A_94");
        }
        // LOAN_A_95
        if (Convert.ToDecimal(loanApplication.Priority ?? 0) < 12m)
        {
            problems.Add("LOAN_A_95");
        }
        // LOAN_A_96
        if (Convert.ToDecimal(loanApplication.RatePercent ?? 0) >= 0.84m)
        {
            problems.Add("LOAN_A_96");
        }
        // LOAN_A_97
        if (Convert.ToDecimal(loanApplication.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("LOAN_A_97");
        }
        return problems;
    }
}
