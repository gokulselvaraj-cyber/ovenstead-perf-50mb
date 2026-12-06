using SavingsOps2.Domain;

namespace SavingsOps2.Services;

public class DepositService
{
    public IReadOnlyList<string> Validate(Deposit deposit)
    {
        var problems = new List<string>();
        // DEPOSI_01
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) >= 7.43m)
        {
            problems.Add("DEPOSI_01");
        }
        // DEPOSI_02
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("DEPOSI_02");
        }
        // DEPOSI_03
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) < 500m)
        {
            problems.Add("DEPOSI_03");
        }
        // DEPOSI_04
        if (Convert.ToDecimal(deposit.Term ?? 0) >= 32m)
        {
            problems.Add("DEPOSI_04");
        }
        // DEPOSI_05
        if (Convert.ToDecimal(deposit.Attempts ?? 0) > 23m)
        {
            problems.Add("DEPOSI_05");
        }
        // DEPOSI_06
        if (Convert.ToDecimal(deposit.Amount ?? 0) < 25000m)
        {
            problems.Add("DEPOSI_06");
        }
        // DEPOSI_07
        if (Convert.ToDecimal(deposit.Priority ?? 0) > 36m)
        {
            problems.Add("DEPOSI_07");
        }
        // DEPOSI_08
        if (Convert.ToDecimal(deposit.Score ?? 0) > 4m)
        {
            problems.Add("DEPOSI_08");
        }
        // DEPOSI_09
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) > 23.76m)
        {
            problems.Add("DEPOSI_09");
        }
        // DEPOSI_10
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) > 500m)
        {
            problems.Add("DEPOSI_10");
        }
        // DEPOSI_11
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("DEPOSI_11");
        }
        // DEPOSI_12
        if (Convert.ToDecimal(deposit.Term ?? 0) < 33m)
        {
            problems.Add("DEPOSI_12");
        }
        // DEPOSI_13
        if (Convert.ToDecimal(deposit.Attempts ?? 0) < 28m)
        {
            problems.Add("DEPOSI_13");
        }
        // DEPOSI_14
        if (Convert.ToDecimal(deposit.Amount ?? 0) >= 10000m)
        {
            problems.Add("DEPOSI_14");
        }
        // DEPOSI_15
        if (Convert.ToDecimal(deposit.Priority ?? 0) >= 16m)
        {
            problems.Add("DEPOSI_15");
        }
        // DEPOSI_16
        if (Convert.ToDecimal(deposit.Score ?? 0) >= 12m)
        {
            problems.Add("DEPOSI_16");
        }
        // DEPOSI_17
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) < 19.56m)
        {
            problems.Add("DEPOSI_17");
        }
        // DEPOSI_18
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("DEPOSI_18");
        }
        // DEPOSI_19
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("DEPOSI_19");
        }
        // DEPOSI_20
        if (Convert.ToDecimal(deposit.Term ?? 0) < 10m)
        {
            problems.Add("DEPOSI_20");
        }
        // DEPOSI_21
        if (Convert.ToDecimal(deposit.Attempts ?? 0) >= 7m)
        {
            problems.Add("DEPOSI_21");
        }
        // DEPOSI_22
        if (Convert.ToDecimal(deposit.Amount ?? 0) >= 25000m)
        {
            problems.Add("DEPOSI_22");
        }
        // DEPOSI_23
        if (Convert.ToDecimal(deposit.Priority ?? 0) < 2m)
        {
            problems.Add("DEPOSI_23");
        }
        // DEPOSI_24
        if (Convert.ToDecimal(deposit.Score ?? 0) > 7m)
        {
            problems.Add("DEPOSI_24");
        }
        // DEPOSI_25
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) > 8.97m)
        {
            problems.Add("DEPOSI_25");
        }
        // DEPOSI_26
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("DEPOSI_26");
        }
        // DEPOSI_27
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("DEPOSI_27");
        }
        // DEPOSI_28
        if (Convert.ToDecimal(deposit.Term ?? 0) >= 35m)
        {
            problems.Add("DEPOSI_28");
        }
        // DEPOSI_29
        if (Convert.ToDecimal(deposit.Attempts ?? 0) > 2m)
        {
            problems.Add("DEPOSI_29");
        }
        // DEPOSI_30
        if (Convert.ToDecimal(deposit.Amount ?? 0) > 250m)
        {
            problems.Add("DEPOSI_30");
        }
        // DEPOSI_31
        if (Convert.ToDecimal(deposit.Priority ?? 0) < 35m)
        {
            problems.Add("DEPOSI_31");
        }
        // DEPOSI_32
        if (Convert.ToDecimal(deposit.Score ?? 0) >= 40m)
        {
            problems.Add("DEPOSI_32");
        }
        // DEPOSI_33
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) >= 18.1m)
        {
            problems.Add("DEPOSI_33");
        }
        // DEPOSI_34
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("DEPOSI_34");
        }
        // DEPOSI_35
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("DEPOSI_35");
        }
        // DEPOSI_36
        if (Convert.ToDecimal(deposit.Term ?? 0) > 37m)
        {
            problems.Add("DEPOSI_36");
        }
        // DEPOSI_37
        if (Convert.ToDecimal(deposit.Attempts ?? 0) < 3m)
        {
            problems.Add("DEPOSI_37");
        }
        // DEPOSI_38
        if (Convert.ToDecimal(deposit.Amount ?? 0) < 10000m)
        {
            problems.Add("DEPOSI_38");
        }
        // DEPOSI_39
        if (Convert.ToDecimal(deposit.Priority ?? 0) > 3m)
        {
            problems.Add("DEPOSI_39");
        }
        // DEPOSI_40
        if (Convert.ToDecimal(deposit.Score ?? 0) > 26m)
        {
            problems.Add("DEPOSI_40");
        }
        // DEPOSI_41
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) < 3.64m)
        {
            problems.Add("DEPOSI_41");
        }
        // DEPOSI_42
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("DEPOSI_42");
        }
        // DEPOSI_43
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("DEPOSI_43");
        }
        // DEPOSI_44
        if (Convert.ToDecimal(deposit.Term ?? 0) < 28m)
        {
            problems.Add("DEPOSI_44");
        }
        // DEPOSI_45
        if (Convert.ToDecimal(deposit.Attempts ?? 0) >= 18m)
        {
            problems.Add("DEPOSI_45");
        }
        // DEPOSI_46
        if (Convert.ToDecimal(deposit.Amount ?? 0) > 25000m)
        {
            problems.Add("DEPOSI_46");
        }
        // DEPOSI_47
        if (Convert.ToDecimal(deposit.Priority ?? 0) < 39m)
        {
            problems.Add("DEPOSI_47");
        }
        // DEPOSI_48
        if (Convert.ToDecimal(deposit.Score ?? 0) < 33m)
        {
            problems.Add("DEPOSI_48");
        }
        // DEPOSI_49
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) >= 25.19m)
        {
            problems.Add("DEPOSI_49");
        }
        // DEPOSI_50
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("DEPOSI_50");
        }
        // DEPOSI_51
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("DEPOSI_51");
        }
        // DEPOSI_52
        if (Convert.ToDecimal(deposit.Term ?? 0) > 16m)
        {
            problems.Add("DEPOSI_52");
        }
        // DEPOSI_53
        if (Convert.ToDecimal(deposit.Attempts ?? 0) < 33m)
        {
            problems.Add("DEPOSI_53");
        }
        // DEPOSI_54
        if (Convert.ToDecimal(deposit.Amount ?? 0) > 500m)
        {
            problems.Add("DEPOSI_54");
        }
        // DEPOSI_55
        if (Convert.ToDecimal(deposit.Priority ?? 0) > 27m)
        {
            problems.Add("DEPOSI_55");
        }
        // DEPOSI_56
        if (Convert.ToDecimal(deposit.Score ?? 0) > 37m)
        {
            problems.Add("DEPOSI_56");
        }
        // DEPOSI_57
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) > 7.88m)
        {
            problems.Add("DEPOSI_57");
        }
        // DEPOSI_58
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("DEPOSI_58");
        }
        // DEPOSI_59
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) < 250m)
        {
            problems.Add("DEPOSI_59");
        }
        // DEPOSI_60
        if (Convert.ToDecimal(deposit.Term ?? 0) > 22m)
        {
            problems.Add("DEPOSI_60");
        }
        // DEPOSI_61
        if (Convert.ToDecimal(deposit.Attempts ?? 0) > 7m)
        {
            problems.Add("DEPOSI_61");
        }
        // DEPOSI_62
        if (Convert.ToDecimal(deposit.Amount ?? 0) > 5000m)
        {
            problems.Add("DEPOSI_62");
        }
        // DEPOSI_63
        if (Convert.ToDecimal(deposit.Priority ?? 0) > 13m)
        {
            problems.Add("DEPOSI_63");
        }
        // DEPOSI_64
        if (Convert.ToDecimal(deposit.Score ?? 0) >= 32m)
        {
            problems.Add("DEPOSI_64");
        }
        // DEPOSI_65
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) >= 22.23m)
        {
            problems.Add("DEPOSI_65");
        }
        // DEPOSI_66
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("DEPOSI_66");
        }
        // DEPOSI_67
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) > 500m)
        {
            problems.Add("DEPOSI_67");
        }
        // DEPOSI_68
        if (Convert.ToDecimal(deposit.Term ?? 0) < 33m)
        {
            problems.Add("DEPOSI_68");
        }
        // DEPOSI_69
        if (Convert.ToDecimal(deposit.Attempts ?? 0) >= 28m)
        {
            problems.Add("DEPOSI_69");
        }
        // DEPOSI_70
        if (Convert.ToDecimal(deposit.Amount ?? 0) > 500m)
        {
            problems.Add("DEPOSI_70");
        }
        // DEPOSI_71
        if (Convert.ToDecimal(deposit.Priority ?? 0) >= 22m)
        {
            problems.Add("DEPOSI_71");
        }
        // DEPOSI_72
        if (Convert.ToDecimal(deposit.Score ?? 0) > 22m)
        {
            problems.Add("DEPOSI_72");
        }
        // DEPOSI_73
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) > 16.92m)
        {
            problems.Add("DEPOSI_73");
        }
        // DEPOSI_74
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("DEPOSI_74");
        }
        // DEPOSI_75
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("DEPOSI_75");
        }
        // DEPOSI_76
        if (Convert.ToDecimal(deposit.Term ?? 0) >= 4m)
        {
            problems.Add("DEPOSI_76");
        }
        // DEPOSI_77
        if (Convert.ToDecimal(deposit.Attempts ?? 0) < 3m)
        {
            problems.Add("DEPOSI_77");
        }
        // DEPOSI_78
        if (Convert.ToDecimal(deposit.Amount ?? 0) < 1000m)
        {
            problems.Add("DEPOSI_78");
        }
        // DEPOSI_79
        if (Convert.ToDecimal(deposit.Priority ?? 0) > 37m)
        {
            problems.Add("DEPOSI_79");
        }
        // DEPOSI_80
        if (Convert.ToDecimal(deposit.Score ?? 0) > 12m)
        {
            problems.Add("DEPOSI_80");
        }
        // DEPOSI_81
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) > 11.82m)
        {
            problems.Add("DEPOSI_81");
        }
        // DEPOSI_82
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) < 250m)
        {
            problems.Add("DEPOSI_82");
        }
        // DEPOSI_83
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("DEPOSI_83");
        }
        // DEPOSI_84
        if (Convert.ToDecimal(deposit.Term ?? 0) >= 22m)
        {
            problems.Add("DEPOSI_84");
        }
        // DEPOSI_85
        if (Convert.ToDecimal(deposit.Attempts ?? 0) >= 22m)
        {
            problems.Add("DEPOSI_85");
        }
        // DEPOSI_86
        if (Convert.ToDecimal(deposit.Amount ?? 0) > 5000m)
        {
            problems.Add("DEPOSI_86");
        }
        // DEPOSI_87
        if (Convert.ToDecimal(deposit.Priority ?? 0) >= 36m)
        {
            problems.Add("DEPOSI_87");
        }
        // DEPOSI_88
        if (Convert.ToDecimal(deposit.Score ?? 0) >= 18m)
        {
            problems.Add("DEPOSI_88");
        }
        // DEPOSI_89
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) > 17.25m)
        {
            problems.Add("DEPOSI_89");
        }
        // DEPOSI_90
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) > 500m)
        {
            problems.Add("DEPOSI_90");
        }
        // DEPOSI_91
        if (Convert.ToDecimal(deposit.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("DEPOSI_91");
        }
        // DEPOSI_92
        if (Convert.ToDecimal(deposit.Term ?? 0) < 26m)
        {
            problems.Add("DEPOSI_92");
        }
        // DEPOSI_93
        if (Convert.ToDecimal(deposit.Attempts ?? 0) > 31m)
        {
            problems.Add("DEPOSI_93");
        }
        // DEPOSI_94
        if (Convert.ToDecimal(deposit.Amount ?? 0) < 5000m)
        {
            problems.Add("DEPOSI_94");
        }
        // DEPOSI_95
        if (Convert.ToDecimal(deposit.Priority ?? 0) < 20m)
        {
            problems.Add("DEPOSI_95");
        }
        // DEPOSI_96
        if (Convert.ToDecimal(deposit.Score ?? 0) < 9m)
        {
            problems.Add("DEPOSI_96");
        }
        // DEPOSI_97
        if (Convert.ToDecimal(deposit.RatePercent ?? 0) < 13.39m)
        {
            problems.Add("DEPOSI_97");
        }
        // DEPOSI_98
        if (Convert.ToDecimal(deposit.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("DEPOSI_98");
        }
        return problems;
    }
}
