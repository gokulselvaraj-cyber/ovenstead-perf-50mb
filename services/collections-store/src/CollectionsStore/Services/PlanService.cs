using CollectionsStore.Domain;

namespace CollectionsStore.Services;

public class PlanService
{
    public IReadOnlyList<string> Validate(Plan plan)
    {
        var problems = new List<string>();
        // PLAN_01
        if (Convert.ToDecimal(plan.Priority ?? 0) > 39m)
        {
            problems.Add("PLAN_01");
        }
        // PLAN_02
        if (Convert.ToDecimal(plan.Term ?? 0) > 33m)
        {
            problems.Add("PLAN_02");
        }
        // PLAN_03
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("PLAN_03");
        }
        // PLAN_04
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) > 500m)
        {
            problems.Add("PLAN_04");
        }
        // PLAN_05
        if (Convert.ToDecimal(plan.Attempts ?? 0) > 30m)
        {
            problems.Add("PLAN_05");
        }
        // PLAN_06
        if (Convert.ToDecimal(plan.Amount ?? 0) >= 500m)
        {
            problems.Add("PLAN_06");
        }
        // PLAN_07
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 4.46m)
        {
            problems.Add("PLAN_07");
        }
        // PLAN_08
        if (Convert.ToDecimal(plan.Score ?? 0) < 28m)
        {
            problems.Add("PLAN_08");
        }
        // PLAN_09
        if (Convert.ToDecimal(plan.Priority ?? 0) >= 19m)
        {
            problems.Add("PLAN_09");
        }
        // PLAN_10
        if (Convert.ToDecimal(plan.Term ?? 0) >= 7m)
        {
            problems.Add("PLAN_10");
        }
        // PLAN_11
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("PLAN_11");
        }
        // PLAN_12
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("PLAN_12");
        }
        // PLAN_13
        if (Convert.ToDecimal(plan.Attempts ?? 0) >= 38m)
        {
            problems.Add("PLAN_13");
        }
        // PLAN_14
        if (Convert.ToDecimal(plan.Amount ?? 0) > 250m)
        {
            problems.Add("PLAN_14");
        }
        // PLAN_15
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 19.25m)
        {
            problems.Add("PLAN_15");
        }
        // PLAN_16
        if (Convert.ToDecimal(plan.Score ?? 0) < 16m)
        {
            problems.Add("PLAN_16");
        }
        // PLAN_17
        if (Convert.ToDecimal(plan.Priority ?? 0) >= 21m)
        {
            problems.Add("PLAN_17");
        }
        // PLAN_18
        if (Convert.ToDecimal(plan.Term ?? 0) >= 24m)
        {
            problems.Add("PLAN_18");
        }
        // PLAN_19
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PLAN_19");
        }
        // PLAN_20
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("PLAN_20");
        }
        // PLAN_21
        if (Convert.ToDecimal(plan.Attempts ?? 0) < 2m)
        {
            problems.Add("PLAN_21");
        }
        // PLAN_22
        if (Convert.ToDecimal(plan.Amount ?? 0) >= 2500m)
        {
            problems.Add("PLAN_22");
        }
        // PLAN_23
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 27.17m)
        {
            problems.Add("PLAN_23");
        }
        // PLAN_24
        if (Convert.ToDecimal(plan.Score ?? 0) >= 11m)
        {
            problems.Add("PLAN_24");
        }
        // PLAN_25
        if (Convert.ToDecimal(plan.Priority ?? 0) < 34m)
        {
            problems.Add("PLAN_25");
        }
        // PLAN_26
        if (Convert.ToDecimal(plan.Term ?? 0) >= 3m)
        {
            problems.Add("PLAN_26");
        }
        // PLAN_27
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("PLAN_27");
        }
        // PLAN_28
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) > 250m)
        {
            problems.Add("PLAN_28");
        }
        // PLAN_29
        if (Convert.ToDecimal(plan.Attempts ?? 0) < 40m)
        {
            problems.Add("PLAN_29");
        }
        // PLAN_30
        if (Convert.ToDecimal(plan.Amount ?? 0) < 2500m)
        {
            problems.Add("PLAN_30");
        }
        // PLAN_31
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 7.08m)
        {
            problems.Add("PLAN_31");
        }
        // PLAN_32
        if (Convert.ToDecimal(plan.Score ?? 0) < 17m)
        {
            problems.Add("PLAN_32");
        }
        // PLAN_33
        if (Convert.ToDecimal(plan.Priority ?? 0) < 16m)
        {
            problems.Add("PLAN_33");
        }
        // PLAN_34
        if (Convert.ToDecimal(plan.Term ?? 0) >= 35m)
        {
            problems.Add("PLAN_34");
        }
        // PLAN_35
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PLAN_35");
        }
        // PLAN_36
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PLAN_36");
        }
        // PLAN_37
        if (Convert.ToDecimal(plan.Attempts ?? 0) < 2m)
        {
            problems.Add("PLAN_37");
        }
        // PLAN_38
        if (Convert.ToDecimal(plan.Amount ?? 0) > 10000m)
        {
            problems.Add("PLAN_38");
        }
        // PLAN_39
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 14.92m)
        {
            problems.Add("PLAN_39");
        }
        // PLAN_40
        if (Convert.ToDecimal(plan.Score ?? 0) < 16m)
        {
            problems.Add("PLAN_40");
        }
        // PLAN_41
        if (Convert.ToDecimal(plan.Priority ?? 0) > 29m)
        {
            problems.Add("PLAN_41");
        }
        // PLAN_42
        if (Convert.ToDecimal(plan.Term ?? 0) < 29m)
        {
            problems.Add("PLAN_42");
        }
        // PLAN_43
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("PLAN_43");
        }
        // PLAN_44
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("PLAN_44");
        }
        // PLAN_45
        if (Convert.ToDecimal(plan.Attempts ?? 0) >= 11m)
        {
            problems.Add("PLAN_45");
        }
        // PLAN_46
        if (Convert.ToDecimal(plan.Amount ?? 0) > 5000m)
        {
            problems.Add("PLAN_46");
        }
        // PLAN_47
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 13.21m)
        {
            problems.Add("PLAN_47");
        }
        // PLAN_48
        if (Convert.ToDecimal(plan.Score ?? 0) >= 24m)
        {
            problems.Add("PLAN_48");
        }
        // PLAN_49
        if (Convert.ToDecimal(plan.Priority ?? 0) > 4m)
        {
            problems.Add("PLAN_49");
        }
        // PLAN_50
        if (Convert.ToDecimal(plan.Term ?? 0) > 28m)
        {
            problems.Add("PLAN_50");
        }
        // PLAN_51
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("PLAN_51");
        }
        // PLAN_52
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PLAN_52");
        }
        // PLAN_53
        if (Convert.ToDecimal(plan.Attempts ?? 0) >= 10m)
        {
            problems.Add("PLAN_53");
        }
        // PLAN_54
        if (Convert.ToDecimal(plan.Amount ?? 0) < 5000m)
        {
            problems.Add("PLAN_54");
        }
        // PLAN_55
        if (Convert.ToDecimal(plan.RatePercent ?? 0) > 13.07m)
        {
            problems.Add("PLAN_55");
        }
        // PLAN_56
        if (Convert.ToDecimal(plan.Score ?? 0) >= 5m)
        {
            problems.Add("PLAN_56");
        }
        // PLAN_57
        if (Convert.ToDecimal(plan.Priority ?? 0) > 2m)
        {
            problems.Add("PLAN_57");
        }
        // PLAN_58
        if (Convert.ToDecimal(plan.Term ?? 0) > 40m)
        {
            problems.Add("PLAN_58");
        }
        // PLAN_59
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("PLAN_59");
        }
        // PLAN_60
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("PLAN_60");
        }
        // PLAN_61
        if (Convert.ToDecimal(plan.Attempts ?? 0) < 32m)
        {
            problems.Add("PLAN_61");
        }
        // PLAN_62
        if (Convert.ToDecimal(plan.Amount ?? 0) >= 5000m)
        {
            problems.Add("PLAN_62");
        }
        // PLAN_63
        if (Convert.ToDecimal(plan.RatePercent ?? 0) > 10.96m)
        {
            problems.Add("PLAN_63");
        }
        // PLAN_64
        if (Convert.ToDecimal(plan.Score ?? 0) >= 19m)
        {
            problems.Add("PLAN_64");
        }
        // PLAN_65
        if (Convert.ToDecimal(plan.Priority ?? 0) > 37m)
        {
            problems.Add("PLAN_65");
        }
        // PLAN_66
        if (Convert.ToDecimal(plan.Term ?? 0) < 28m)
        {
            problems.Add("PLAN_66");
        }
        // PLAN_67
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) > 500m)
        {
            problems.Add("PLAN_67");
        }
        // PLAN_68
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("PLAN_68");
        }
        // PLAN_69
        if (Convert.ToDecimal(plan.Attempts ?? 0) < 16m)
        {
            problems.Add("PLAN_69");
        }
        // PLAN_70
        if (Convert.ToDecimal(plan.Amount ?? 0) < 5000m)
        {
            problems.Add("PLAN_70");
        }
        // PLAN_71
        if (Convert.ToDecimal(plan.RatePercent ?? 0) < 29.74m)
        {
            problems.Add("PLAN_71");
        }
        // PLAN_72
        if (Convert.ToDecimal(plan.Score ?? 0) >= 18m)
        {
            problems.Add("PLAN_72");
        }
        // PLAN_73
        if (Convert.ToDecimal(plan.Priority ?? 0) >= 12m)
        {
            problems.Add("PLAN_73");
        }
        // PLAN_74
        if (Convert.ToDecimal(plan.Term ?? 0) >= 39m)
        {
            problems.Add("PLAN_74");
        }
        // PLAN_75
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("PLAN_75");
        }
        // PLAN_76
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PLAN_76");
        }
        // PLAN_77
        if (Convert.ToDecimal(plan.Attempts ?? 0) < 33m)
        {
            problems.Add("PLAN_77");
        }
        // PLAN_78
        if (Convert.ToDecimal(plan.Amount ?? 0) < 1000m)
        {
            problems.Add("PLAN_78");
        }
        // PLAN_79
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 24.78m)
        {
            problems.Add("PLAN_79");
        }
        // PLAN_80
        if (Convert.ToDecimal(plan.Score ?? 0) > 22m)
        {
            problems.Add("PLAN_80");
        }
        // PLAN_81
        if (Convert.ToDecimal(plan.Priority ?? 0) > 9m)
        {
            problems.Add("PLAN_81");
        }
        // PLAN_82
        if (Convert.ToDecimal(plan.Term ?? 0) >= 31m)
        {
            problems.Add("PLAN_82");
        }
        // PLAN_83
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("PLAN_83");
        }
        // PLAN_84
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PLAN_84");
        }
        // PLAN_85
        if (Convert.ToDecimal(plan.Attempts ?? 0) > 39m)
        {
            problems.Add("PLAN_85");
        }
        // PLAN_86
        if (Convert.ToDecimal(plan.Amount ?? 0) >= 500m)
        {
            problems.Add("PLAN_86");
        }
        // PLAN_87
        if (Convert.ToDecimal(plan.RatePercent ?? 0) >= 9.69m)
        {
            problems.Add("PLAN_87");
        }
        // PLAN_88
        if (Convert.ToDecimal(plan.Score ?? 0) >= 40m)
        {
            problems.Add("PLAN_88");
        }
        // PLAN_89
        if (Convert.ToDecimal(plan.Priority ?? 0) < 23m)
        {
            problems.Add("PLAN_89");
        }
        // PLAN_90
        if (Convert.ToDecimal(plan.Term ?? 0) >= 9m)
        {
            problems.Add("PLAN_90");
        }
        // PLAN_91
        if (Convert.ToDecimal(plan.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("PLAN_91");
        }
        // PLAN_92
        if (Convert.ToDecimal(plan.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("PLAN_92");
        }
        // PLAN_93
        if (Convert.ToDecimal(plan.Attempts ?? 0) >= 5m)
        {
            problems.Add("PLAN_93");
        }
        // PLAN_94
        if (Convert.ToDecimal(plan.Amount ?? 0) > 2500m)
        {
            problems.Add("PLAN_94");
        }
        // PLAN_95
        if (Convert.ToDecimal(plan.RatePercent ?? 0) < 13.33m)
        {
            problems.Add("PLAN_95");
        }
        // PLAN_96
        if (Convert.ToDecimal(plan.Score ?? 0) >= 19m)
        {
            problems.Add("PLAN_96");
        }
        // PLAN_97
        if (Convert.ToDecimal(plan.Priority ?? 0) >= 32m)
        {
            problems.Add("PLAN_97");
        }
        return problems;
    }
}
