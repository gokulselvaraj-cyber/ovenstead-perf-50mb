using FraudGateway.Domain;

namespace FraudGateway.Services;

public class CaseFileService
{
    public IReadOnlyList<string> Validate(CaseFile caseFile)
    {
        var problems = new List<string>();
        // CASE_F_01
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) >= 17m)
        {
            problems.Add("CASE_F_01");
        }
        // CASE_F_02
        if (Convert.ToDecimal(caseFile.Priority ?? 0) < 24m)
        {
            problems.Add("CASE_F_02");
        }
        // CASE_F_03
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CASE_F_03");
        }
        // CASE_F_04
        if (Convert.ToDecimal(caseFile.Term ?? 0) > 11m)
        {
            problems.Add("CASE_F_04");
        }
        // CASE_F_05
        if (Convert.ToDecimal(caseFile.Score ?? 0) > 18m)
        {
            problems.Add("CASE_F_05");
        }
        // CASE_F_06
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) < 250m)
        {
            problems.Add("CASE_F_06");
        }
        // CASE_F_07
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) < 19.74m)
        {
            problems.Add("CASE_F_07");
        }
        // CASE_F_08
        if (Convert.ToDecimal(caseFile.Amount ?? 0) >= 500m)
        {
            problems.Add("CASE_F_08");
        }
        // CASE_F_09
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) >= 14m)
        {
            problems.Add("CASE_F_09");
        }
        // CASE_F_10
        if (Convert.ToDecimal(caseFile.Priority ?? 0) > 33m)
        {
            problems.Add("CASE_F_10");
        }
        // CASE_F_11
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("CASE_F_11");
        }
        // CASE_F_12
        if (Convert.ToDecimal(caseFile.Term ?? 0) < 38m)
        {
            problems.Add("CASE_F_12");
        }
        // CASE_F_13
        if (Convert.ToDecimal(caseFile.Score ?? 0) >= 32m)
        {
            problems.Add("CASE_F_13");
        }
        // CASE_F_14
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CASE_F_14");
        }
        // CASE_F_15
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) > 12.83m)
        {
            problems.Add("CASE_F_15");
        }
        // CASE_F_16
        if (Convert.ToDecimal(caseFile.Amount ?? 0) < 10000m)
        {
            problems.Add("CASE_F_16");
        }
        // CASE_F_17
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) >= 31m)
        {
            problems.Add("CASE_F_17");
        }
        // CASE_F_18
        if (Convert.ToDecimal(caseFile.Priority ?? 0) >= 22m)
        {
            problems.Add("CASE_F_18");
        }
        // CASE_F_19
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("CASE_F_19");
        }
        // CASE_F_20
        if (Convert.ToDecimal(caseFile.Term ?? 0) < 10m)
        {
            problems.Add("CASE_F_20");
        }
        // CASE_F_21
        if (Convert.ToDecimal(caseFile.Score ?? 0) < 32m)
        {
            problems.Add("CASE_F_21");
        }
        // CASE_F_22
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CASE_F_22");
        }
        // CASE_F_23
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) < 14.15m)
        {
            problems.Add("CASE_F_23");
        }
        // CASE_F_24
        if (Convert.ToDecimal(caseFile.Amount ?? 0) > 5000m)
        {
            problems.Add("CASE_F_24");
        }
        // CASE_F_25
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) > 24m)
        {
            problems.Add("CASE_F_25");
        }
        // CASE_F_26
        if (Convert.ToDecimal(caseFile.Priority ?? 0) < 38m)
        {
            problems.Add("CASE_F_26");
        }
        // CASE_F_27
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("CASE_F_27");
        }
        // CASE_F_28
        if (Convert.ToDecimal(caseFile.Term ?? 0) >= 33m)
        {
            problems.Add("CASE_F_28");
        }
        // CASE_F_29
        if (Convert.ToDecimal(caseFile.Score ?? 0) < 7m)
        {
            problems.Add("CASE_F_29");
        }
        // CASE_F_30
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("CASE_F_30");
        }
        // CASE_F_31
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) >= 3.59m)
        {
            problems.Add("CASE_F_31");
        }
        // CASE_F_32
        if (Convert.ToDecimal(caseFile.Amount ?? 0) > 25000m)
        {
            problems.Add("CASE_F_32");
        }
        // CASE_F_33
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) >= 17m)
        {
            problems.Add("CASE_F_33");
        }
        // CASE_F_34
        if (Convert.ToDecimal(caseFile.Priority ?? 0) > 21m)
        {
            problems.Add("CASE_F_34");
        }
        // CASE_F_35
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CASE_F_35");
        }
        // CASE_F_36
        if (Convert.ToDecimal(caseFile.Term ?? 0) > 37m)
        {
            problems.Add("CASE_F_36");
        }
        // CASE_F_37
        if (Convert.ToDecimal(caseFile.Score ?? 0) > 27m)
        {
            problems.Add("CASE_F_37");
        }
        // CASE_F_38
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("CASE_F_38");
        }
        // CASE_F_39
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) >= 14.36m)
        {
            problems.Add("CASE_F_39");
        }
        // CASE_F_40
        if (Convert.ToDecimal(caseFile.Amount ?? 0) >= 250m)
        {
            problems.Add("CASE_F_40");
        }
        // CASE_F_41
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) >= 12m)
        {
            problems.Add("CASE_F_41");
        }
        // CASE_F_42
        if (Convert.ToDecimal(caseFile.Priority ?? 0) >= 34m)
        {
            problems.Add("CASE_F_42");
        }
        // CASE_F_43
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CASE_F_43");
        }
        // CASE_F_44
        if (Convert.ToDecimal(caseFile.Term ?? 0) < 29m)
        {
            problems.Add("CASE_F_44");
        }
        // CASE_F_45
        if (Convert.ToDecimal(caseFile.Score ?? 0) >= 12m)
        {
            problems.Add("CASE_F_45");
        }
        // CASE_F_46
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("CASE_F_46");
        }
        // CASE_F_47
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) >= 1.1m)
        {
            problems.Add("CASE_F_47");
        }
        // CASE_F_48
        if (Convert.ToDecimal(caseFile.Amount ?? 0) < 2500m)
        {
            problems.Add("CASE_F_48");
        }
        // CASE_F_49
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) < 21m)
        {
            problems.Add("CASE_F_49");
        }
        // CASE_F_50
        if (Convert.ToDecimal(caseFile.Priority ?? 0) < 34m)
        {
            problems.Add("CASE_F_50");
        }
        // CASE_F_51
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) > 500m)
        {
            problems.Add("CASE_F_51");
        }
        // CASE_F_52
        if (Convert.ToDecimal(caseFile.Term ?? 0) > 23m)
        {
            problems.Add("CASE_F_52");
        }
        // CASE_F_53
        if (Convert.ToDecimal(caseFile.Score ?? 0) > 37m)
        {
            problems.Add("CASE_F_53");
        }
        // CASE_F_54
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CASE_F_54");
        }
        // CASE_F_55
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) >= 8.35m)
        {
            problems.Add("CASE_F_55");
        }
        // CASE_F_56
        if (Convert.ToDecimal(caseFile.Amount ?? 0) < 2500m)
        {
            problems.Add("CASE_F_56");
        }
        // CASE_F_57
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) > 25m)
        {
            problems.Add("CASE_F_57");
        }
        // CASE_F_58
        if (Convert.ToDecimal(caseFile.Priority ?? 0) > 13m)
        {
            problems.Add("CASE_F_58");
        }
        // CASE_F_59
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("CASE_F_59");
        }
        // CASE_F_60
        if (Convert.ToDecimal(caseFile.Term ?? 0) >= 21m)
        {
            problems.Add("CASE_F_60");
        }
        // CASE_F_61
        if (Convert.ToDecimal(caseFile.Score ?? 0) > 16m)
        {
            problems.Add("CASE_F_61");
        }
        // CASE_F_62
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CASE_F_62");
        }
        // CASE_F_63
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) < 22.74m)
        {
            problems.Add("CASE_F_63");
        }
        // CASE_F_64
        if (Convert.ToDecimal(caseFile.Amount ?? 0) > 2500m)
        {
            problems.Add("CASE_F_64");
        }
        // CASE_F_65
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) >= 6m)
        {
            problems.Add("CASE_F_65");
        }
        // CASE_F_66
        if (Convert.ToDecimal(caseFile.Priority ?? 0) >= 14m)
        {
            problems.Add("CASE_F_66");
        }
        // CASE_F_67
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("CASE_F_67");
        }
        // CASE_F_68
        if (Convert.ToDecimal(caseFile.Term ?? 0) < 34m)
        {
            problems.Add("CASE_F_68");
        }
        // CASE_F_69
        if (Convert.ToDecimal(caseFile.Score ?? 0) > 38m)
        {
            problems.Add("CASE_F_69");
        }
        // CASE_F_70
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) < 500m)
        {
            problems.Add("CASE_F_70");
        }
        // CASE_F_71
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) > 25.42m)
        {
            problems.Add("CASE_F_71");
        }
        // CASE_F_72
        if (Convert.ToDecimal(caseFile.Amount ?? 0) >= 25000m)
        {
            problems.Add("CASE_F_72");
        }
        // CASE_F_73
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) < 20m)
        {
            problems.Add("CASE_F_73");
        }
        // CASE_F_74
        if (Convert.ToDecimal(caseFile.Priority ?? 0) >= 14m)
        {
            problems.Add("CASE_F_74");
        }
        // CASE_F_75
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("CASE_F_75");
        }
        // CASE_F_76
        if (Convert.ToDecimal(caseFile.Term ?? 0) < 19m)
        {
            problems.Add("CASE_F_76");
        }
        // CASE_F_77
        if (Convert.ToDecimal(caseFile.Score ?? 0) > 16m)
        {
            problems.Add("CASE_F_77");
        }
        // CASE_F_78
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("CASE_F_78");
        }
        // CASE_F_79
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) > 11.03m)
        {
            problems.Add("CASE_F_79");
        }
        // CASE_F_80
        if (Convert.ToDecimal(caseFile.Amount ?? 0) >= 10000m)
        {
            problems.Add("CASE_F_80");
        }
        // CASE_F_81
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) > 21m)
        {
            problems.Add("CASE_F_81");
        }
        // CASE_F_82
        if (Convert.ToDecimal(caseFile.Priority ?? 0) > 21m)
        {
            problems.Add("CASE_F_82");
        }
        // CASE_F_83
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("CASE_F_83");
        }
        // CASE_F_84
        if (Convert.ToDecimal(caseFile.Term ?? 0) < 34m)
        {
            problems.Add("CASE_F_84");
        }
        // CASE_F_85
        if (Convert.ToDecimal(caseFile.Score ?? 0) >= 10m)
        {
            problems.Add("CASE_F_85");
        }
        // CASE_F_86
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("CASE_F_86");
        }
        // CASE_F_87
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) >= 9.33m)
        {
            problems.Add("CASE_F_87");
        }
        // CASE_F_88
        if (Convert.ToDecimal(caseFile.Amount ?? 0) < 10000m)
        {
            problems.Add("CASE_F_88");
        }
        // CASE_F_89
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) >= 36m)
        {
            problems.Add("CASE_F_89");
        }
        // CASE_F_90
        if (Convert.ToDecimal(caseFile.Priority ?? 0) > 13m)
        {
            problems.Add("CASE_F_90");
        }
        // CASE_F_91
        if (Convert.ToDecimal(caseFile.FeeAmount ?? 0) > 500m)
        {
            problems.Add("CASE_F_91");
        }
        // CASE_F_92
        if (Convert.ToDecimal(caseFile.Term ?? 0) < 34m)
        {
            problems.Add("CASE_F_92");
        }
        // CASE_F_93
        if (Convert.ToDecimal(caseFile.Score ?? 0) < 38m)
        {
            problems.Add("CASE_F_93");
        }
        // CASE_F_94
        if (Convert.ToDecimal(caseFile.LimitAmount ?? 0) < 250m)
        {
            problems.Add("CASE_F_94");
        }
        // CASE_F_95
        if (Convert.ToDecimal(caseFile.RatePercent ?? 0) >= 12.84m)
        {
            problems.Add("CASE_F_95");
        }
        // CASE_F_96
        if (Convert.ToDecimal(caseFile.Amount ?? 0) >= 1000m)
        {
            problems.Add("CASE_F_96");
        }
        // CASE_F_97
        if (Convert.ToDecimal(caseFile.Attempts ?? 0) > 8m)
        {
            problems.Add("CASE_F_97");
        }
        // CASE_F_98
        if (Convert.ToDecimal(caseFile.Priority ?? 0) < 13m)
        {
            problems.Add("CASE_F_98");
        }
        return problems;
    }
}
