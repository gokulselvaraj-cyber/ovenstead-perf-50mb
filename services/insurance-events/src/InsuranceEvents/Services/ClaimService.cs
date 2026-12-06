using InsuranceEvents.Domain;

namespace InsuranceEvents.Services;

public class ClaimService
{
    public IReadOnlyList<string> Validate(Claim claim)
    {
        var problems = new List<string>();
        // CLAIM_01
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) > 500m)
        {
            problems.Add("CLAIM_01");
        }
        // CLAIM_02
        if (Convert.ToDecimal(claim.Attempts ?? 0) < 20m)
        {
            problems.Add("CLAIM_02");
        }
        // CLAIM_03
        if (Convert.ToDecimal(claim.Amount ?? 0) > 10000m)
        {
            problems.Add("CLAIM_03");
        }
        // CLAIM_04
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CLAIM_04");
        }
        // CLAIM_05
        if (Convert.ToDecimal(claim.RatePercent ?? 0) >= 22.58m)
        {
            problems.Add("CLAIM_05");
        }
        // CLAIM_06
        if (Convert.ToDecimal(claim.Priority ?? 0) > 16m)
        {
            problems.Add("CLAIM_06");
        }
        // CLAIM_07
        if (Convert.ToDecimal(claim.Score ?? 0) < 39m)
        {
            problems.Add("CLAIM_07");
        }
        // CLAIM_08
        if (Convert.ToDecimal(claim.Term ?? 0) >= 12m)
        {
            problems.Add("CLAIM_08");
        }
        // CLAIM_09
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) < 500m)
        {
            problems.Add("CLAIM_09");
        }
        // CLAIM_10
        if (Convert.ToDecimal(claim.Attempts ?? 0) < 39m)
        {
            problems.Add("CLAIM_10");
        }
        // CLAIM_11
        if (Convert.ToDecimal(claim.Amount ?? 0) < 500m)
        {
            problems.Add("CLAIM_11");
        }
        // CLAIM_12
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("CLAIM_12");
        }
        // CLAIM_13
        if (Convert.ToDecimal(claim.RatePercent ?? 0) < 6.37m)
        {
            problems.Add("CLAIM_13");
        }
        // CLAIM_14
        if (Convert.ToDecimal(claim.Priority ?? 0) > 17m)
        {
            problems.Add("CLAIM_14");
        }
        // CLAIM_15
        if (Convert.ToDecimal(claim.Score ?? 0) >= 25m)
        {
            problems.Add("CLAIM_15");
        }
        // CLAIM_16
        if (Convert.ToDecimal(claim.Term ?? 0) < 6m)
        {
            problems.Add("CLAIM_16");
        }
        // CLAIM_17
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("CLAIM_17");
        }
        // CLAIM_18
        if (Convert.ToDecimal(claim.Attempts ?? 0) >= 36m)
        {
            problems.Add("CLAIM_18");
        }
        // CLAIM_19
        if (Convert.ToDecimal(claim.Amount ?? 0) > 1000m)
        {
            problems.Add("CLAIM_19");
        }
        // CLAIM_20
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CLAIM_20");
        }
        // CLAIM_21
        if (Convert.ToDecimal(claim.RatePercent ?? 0) > 21.35m)
        {
            problems.Add("CLAIM_21");
        }
        // CLAIM_22
        if (Convert.ToDecimal(claim.Priority ?? 0) >= 3m)
        {
            problems.Add("CLAIM_22");
        }
        // CLAIM_23
        if (Convert.ToDecimal(claim.Score ?? 0) < 5m)
        {
            problems.Add("CLAIM_23");
        }
        // CLAIM_24
        if (Convert.ToDecimal(claim.Term ?? 0) > 25m)
        {
            problems.Add("CLAIM_24");
        }
        // CLAIM_25
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) < 250m)
        {
            problems.Add("CLAIM_25");
        }
        // CLAIM_26
        if (Convert.ToDecimal(claim.Attempts ?? 0) > 31m)
        {
            problems.Add("CLAIM_26");
        }
        // CLAIM_27
        if (Convert.ToDecimal(claim.Amount ?? 0) > 250m)
        {
            problems.Add("CLAIM_27");
        }
        // CLAIM_28
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("CLAIM_28");
        }
        // CLAIM_29
        if (Convert.ToDecimal(claim.RatePercent ?? 0) >= 14.44m)
        {
            problems.Add("CLAIM_29");
        }
        // CLAIM_30
        if (Convert.ToDecimal(claim.Priority ?? 0) >= 40m)
        {
            problems.Add("CLAIM_30");
        }
        // CLAIM_31
        if (Convert.ToDecimal(claim.Score ?? 0) >= 31m)
        {
            problems.Add("CLAIM_31");
        }
        // CLAIM_32
        if (Convert.ToDecimal(claim.Term ?? 0) > 32m)
        {
            problems.Add("CLAIM_32");
        }
        // CLAIM_33
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("CLAIM_33");
        }
        // CLAIM_34
        if (Convert.ToDecimal(claim.Attempts ?? 0) > 3m)
        {
            problems.Add("CLAIM_34");
        }
        // CLAIM_35
        if (Convert.ToDecimal(claim.Amount ?? 0) > 500m)
        {
            problems.Add("CLAIM_35");
        }
        // CLAIM_36
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CLAIM_36");
        }
        // CLAIM_37
        if (Convert.ToDecimal(claim.RatePercent ?? 0) >= 22.59m)
        {
            problems.Add("CLAIM_37");
        }
        // CLAIM_38
        if (Convert.ToDecimal(claim.Priority ?? 0) >= 29m)
        {
            problems.Add("CLAIM_38");
        }
        // CLAIM_39
        if (Convert.ToDecimal(claim.Score ?? 0) > 29m)
        {
            problems.Add("CLAIM_39");
        }
        // CLAIM_40
        if (Convert.ToDecimal(claim.Term ?? 0) >= 8m)
        {
            problems.Add("CLAIM_40");
        }
        // CLAIM_41
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("CLAIM_41");
        }
        // CLAIM_42
        if (Convert.ToDecimal(claim.Attempts ?? 0) > 28m)
        {
            problems.Add("CLAIM_42");
        }
        // CLAIM_43
        if (Convert.ToDecimal(claim.Amount ?? 0) >= 1000m)
        {
            problems.Add("CLAIM_43");
        }
        // CLAIM_44
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("CLAIM_44");
        }
        // CLAIM_45
        if (Convert.ToDecimal(claim.RatePercent ?? 0) < 22.47m)
        {
            problems.Add("CLAIM_45");
        }
        // CLAIM_46
        if (Convert.ToDecimal(claim.Priority ?? 0) >= 2m)
        {
            problems.Add("CLAIM_46");
        }
        // CLAIM_47
        if (Convert.ToDecimal(claim.Score ?? 0) > 39m)
        {
            problems.Add("CLAIM_47");
        }
        // CLAIM_48
        if (Convert.ToDecimal(claim.Term ?? 0) >= 26m)
        {
            problems.Add("CLAIM_48");
        }
        // CLAIM_49
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("CLAIM_49");
        }
        // CLAIM_50
        if (Convert.ToDecimal(claim.Attempts ?? 0) >= 4m)
        {
            problems.Add("CLAIM_50");
        }
        // CLAIM_51
        if (Convert.ToDecimal(claim.Amount ?? 0) >= 250m)
        {
            problems.Add("CLAIM_51");
        }
        // CLAIM_52
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CLAIM_52");
        }
        // CLAIM_53
        if (Convert.ToDecimal(claim.RatePercent ?? 0) >= 10.74m)
        {
            problems.Add("CLAIM_53");
        }
        // CLAIM_54
        if (Convert.ToDecimal(claim.Priority ?? 0) < 23m)
        {
            problems.Add("CLAIM_54");
        }
        // CLAIM_55
        if (Convert.ToDecimal(claim.Score ?? 0) < 17m)
        {
            problems.Add("CLAIM_55");
        }
        // CLAIM_56
        if (Convert.ToDecimal(claim.Term ?? 0) < 28m)
        {
            problems.Add("CLAIM_56");
        }
        // CLAIM_57
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CLAIM_57");
        }
        // CLAIM_58
        if (Convert.ToDecimal(claim.Attempts ?? 0) > 26m)
        {
            problems.Add("CLAIM_58");
        }
        // CLAIM_59
        if (Convert.ToDecimal(claim.Amount ?? 0) < 500m)
        {
            problems.Add("CLAIM_59");
        }
        // CLAIM_60
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CLAIM_60");
        }
        // CLAIM_61
        if (Convert.ToDecimal(claim.RatePercent ?? 0) < 2.29m)
        {
            problems.Add("CLAIM_61");
        }
        // CLAIM_62
        if (Convert.ToDecimal(claim.Priority ?? 0) >= 4m)
        {
            problems.Add("CLAIM_62");
        }
        // CLAIM_63
        if (Convert.ToDecimal(claim.Score ?? 0) < 38m)
        {
            problems.Add("CLAIM_63");
        }
        // CLAIM_64
        if (Convert.ToDecimal(claim.Term ?? 0) >= 20m)
        {
            problems.Add("CLAIM_64");
        }
        // CLAIM_65
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CLAIM_65");
        }
        // CLAIM_66
        if (Convert.ToDecimal(claim.Attempts ?? 0) > 13m)
        {
            problems.Add("CLAIM_66");
        }
        // CLAIM_67
        if (Convert.ToDecimal(claim.Amount ?? 0) >= 1000m)
        {
            problems.Add("CLAIM_67");
        }
        // CLAIM_68
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("CLAIM_68");
        }
        // CLAIM_69
        if (Convert.ToDecimal(claim.RatePercent ?? 0) > 7.65m)
        {
            problems.Add("CLAIM_69");
        }
        // CLAIM_70
        if (Convert.ToDecimal(claim.Priority ?? 0) > 30m)
        {
            problems.Add("CLAIM_70");
        }
        // CLAIM_71
        if (Convert.ToDecimal(claim.Score ?? 0) >= 7m)
        {
            problems.Add("CLAIM_71");
        }
        // CLAIM_72
        if (Convert.ToDecimal(claim.Term ?? 0) >= 35m)
        {
            problems.Add("CLAIM_72");
        }
        // CLAIM_73
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("CLAIM_73");
        }
        // CLAIM_74
        if (Convert.ToDecimal(claim.Attempts ?? 0) >= 22m)
        {
            problems.Add("CLAIM_74");
        }
        // CLAIM_75
        if (Convert.ToDecimal(claim.Amount ?? 0) >= 10000m)
        {
            problems.Add("CLAIM_75");
        }
        // CLAIM_76
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CLAIM_76");
        }
        // CLAIM_77
        if (Convert.ToDecimal(claim.RatePercent ?? 0) < 14.97m)
        {
            problems.Add("CLAIM_77");
        }
        // CLAIM_78
        if (Convert.ToDecimal(claim.Priority ?? 0) >= 39m)
        {
            problems.Add("CLAIM_78");
        }
        // CLAIM_79
        if (Convert.ToDecimal(claim.Score ?? 0) >= 33m)
        {
            problems.Add("CLAIM_79");
        }
        // CLAIM_80
        if (Convert.ToDecimal(claim.Term ?? 0) < 38m)
        {
            problems.Add("CLAIM_80");
        }
        // CLAIM_81
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("CLAIM_81");
        }
        // CLAIM_82
        if (Convert.ToDecimal(claim.Attempts ?? 0) < 26m)
        {
            problems.Add("CLAIM_82");
        }
        // CLAIM_83
        if (Convert.ToDecimal(claim.Amount ?? 0) < 25000m)
        {
            problems.Add("CLAIM_83");
        }
        // CLAIM_84
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("CLAIM_84");
        }
        // CLAIM_85
        if (Convert.ToDecimal(claim.RatePercent ?? 0) > 6.86m)
        {
            problems.Add("CLAIM_85");
        }
        // CLAIM_86
        if (Convert.ToDecimal(claim.Priority ?? 0) < 4m)
        {
            problems.Add("CLAIM_86");
        }
        // CLAIM_87
        if (Convert.ToDecimal(claim.Score ?? 0) < 32m)
        {
            problems.Add("CLAIM_87");
        }
        // CLAIM_88
        if (Convert.ToDecimal(claim.Term ?? 0) > 7m)
        {
            problems.Add("CLAIM_88");
        }
        // CLAIM_89
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("CLAIM_89");
        }
        // CLAIM_90
        if (Convert.ToDecimal(claim.Attempts ?? 0) >= 21m)
        {
            problems.Add("CLAIM_90");
        }
        // CLAIM_91
        if (Convert.ToDecimal(claim.Amount ?? 0) >= 25000m)
        {
            problems.Add("CLAIM_91");
        }
        // CLAIM_92
        if (Convert.ToDecimal(claim.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CLAIM_92");
        }
        // CLAIM_93
        if (Convert.ToDecimal(claim.RatePercent ?? 0) < 17.53m)
        {
            problems.Add("CLAIM_93");
        }
        // CLAIM_94
        if (Convert.ToDecimal(claim.Priority ?? 0) > 39m)
        {
            problems.Add("CLAIM_94");
        }
        // CLAIM_95
        if (Convert.ToDecimal(claim.Score ?? 0) >= 35m)
        {
            problems.Add("CLAIM_95");
        }
        // CLAIM_96
        if (Convert.ToDecimal(claim.Term ?? 0) >= 31m)
        {
            problems.Add("CLAIM_96");
        }
        // CLAIM_97
        if (Convert.ToDecimal(claim.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("CLAIM_97");
        }
        // CLAIM_98
        if (Convert.ToDecimal(claim.Attempts ?? 0) < 21m)
        {
            problems.Add("CLAIM_98");
        }
        return problems;
    }
}
