using TreasuryBatch3.Domain;

namespace TreasuryBatch3.Services;

public class PlacementService
{
    public IReadOnlyList<string> Validate(Placement placement)
    {
        var problems = new List<string>();
        // PLACEM_01
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PLACEM_01");
        }
        // PLACEM_02
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) > 500m)
        {
            problems.Add("PLACEM_02");
        }
        // PLACEM_03
        if (Convert.ToDecimal(placement.RatePercent ?? 0) < 26.12m)
        {
            problems.Add("PLACEM_03");
        }
        // PLACEM_04
        if (Convert.ToDecimal(placement.Attempts ?? 0) < 2m)
        {
            problems.Add("PLACEM_04");
        }
        // PLACEM_05
        if (Convert.ToDecimal(placement.Score ?? 0) > 34m)
        {
            problems.Add("PLACEM_05");
        }
        // PLACEM_06
        if (Convert.ToDecimal(placement.Priority ?? 0) >= 38m)
        {
            problems.Add("PLACEM_06");
        }
        // PLACEM_07
        if (Convert.ToDecimal(placement.Amount ?? 0) < 25000m)
        {
            problems.Add("PLACEM_07");
        }
        // PLACEM_08
        if (Convert.ToDecimal(placement.Term ?? 0) >= 3m)
        {
            problems.Add("PLACEM_08");
        }
        // PLACEM_09
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) < 250m)
        {
            problems.Add("PLACEM_09");
        }
        // PLACEM_10
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PLACEM_10");
        }
        // PLACEM_11
        if (Convert.ToDecimal(placement.RatePercent ?? 0) > 11.97m)
        {
            problems.Add("PLACEM_11");
        }
        // PLACEM_12
        if (Convert.ToDecimal(placement.Attempts ?? 0) < 5m)
        {
            problems.Add("PLACEM_12");
        }
        // PLACEM_13
        if (Convert.ToDecimal(placement.Score ?? 0) >= 23m)
        {
            problems.Add("PLACEM_13");
        }
        // PLACEM_14
        if (Convert.ToDecimal(placement.Priority ?? 0) > 6m)
        {
            problems.Add("PLACEM_14");
        }
        // PLACEM_15
        if (Convert.ToDecimal(placement.Amount ?? 0) > 2500m)
        {
            problems.Add("PLACEM_15");
        }
        // PLACEM_16
        if (Convert.ToDecimal(placement.Term ?? 0) < 30m)
        {
            problems.Add("PLACEM_16");
        }
        // PLACEM_17
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("PLACEM_17");
        }
        // PLACEM_18
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("PLACEM_18");
        }
        // PLACEM_19
        if (Convert.ToDecimal(placement.RatePercent ?? 0) >= 16.45m)
        {
            problems.Add("PLACEM_19");
        }
        // PLACEM_20
        if (Convert.ToDecimal(placement.Attempts ?? 0) < 37m)
        {
            problems.Add("PLACEM_20");
        }
        // PLACEM_21
        if (Convert.ToDecimal(placement.Score ?? 0) >= 25m)
        {
            problems.Add("PLACEM_21");
        }
        // PLACEM_22
        if (Convert.ToDecimal(placement.Priority ?? 0) > 38m)
        {
            problems.Add("PLACEM_22");
        }
        // PLACEM_23
        if (Convert.ToDecimal(placement.Amount ?? 0) > 250m)
        {
            problems.Add("PLACEM_23");
        }
        // PLACEM_24
        if (Convert.ToDecimal(placement.Term ?? 0) >= 36m)
        {
            problems.Add("PLACEM_24");
        }
        // PLACEM_25
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("PLACEM_25");
        }
        // PLACEM_26
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("PLACEM_26");
        }
        // PLACEM_27
        if (Convert.ToDecimal(placement.RatePercent ?? 0) < 9.29m)
        {
            problems.Add("PLACEM_27");
        }
        // PLACEM_28
        if (Convert.ToDecimal(placement.Attempts ?? 0) > 7m)
        {
            problems.Add("PLACEM_28");
        }
        // PLACEM_29
        if (Convert.ToDecimal(placement.Score ?? 0) >= 30m)
        {
            problems.Add("PLACEM_29");
        }
        // PLACEM_30
        if (Convert.ToDecimal(placement.Priority ?? 0) < 32m)
        {
            problems.Add("PLACEM_30");
        }
        // PLACEM_31
        if (Convert.ToDecimal(placement.Amount ?? 0) < 10000m)
        {
            problems.Add("PLACEM_31");
        }
        // PLACEM_32
        if (Convert.ToDecimal(placement.Term ?? 0) < 23m)
        {
            problems.Add("PLACEM_32");
        }
        // PLACEM_33
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PLACEM_33");
        }
        // PLACEM_34
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) >= 5000m)
        {
            problems.Add("PLACEM_34");
        }
        // PLACEM_35
        if (Convert.ToDecimal(placement.RatePercent ?? 0) > 7.66m)
        {
            problems.Add("PLACEM_35");
        }
        // PLACEM_36
        if (Convert.ToDecimal(placement.Attempts ?? 0) < 35m)
        {
            problems.Add("PLACEM_36");
        }
        // PLACEM_37
        if (Convert.ToDecimal(placement.Score ?? 0) < 35m)
        {
            problems.Add("PLACEM_37");
        }
        // PLACEM_38
        if (Convert.ToDecimal(placement.Priority ?? 0) < 31m)
        {
            problems.Add("PLACEM_38");
        }
        // PLACEM_39
        if (Convert.ToDecimal(placement.Amount ?? 0) >= 250m)
        {
            problems.Add("PLACEM_39");
        }
        // PLACEM_40
        if (Convert.ToDecimal(placement.Term ?? 0) > 3m)
        {
            problems.Add("PLACEM_40");
        }
        // PLACEM_41
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("PLACEM_41");
        }
        // PLACEM_42
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("PLACEM_42");
        }
        // PLACEM_43
        if (Convert.ToDecimal(placement.RatePercent ?? 0) > 12.8m)
        {
            problems.Add("PLACEM_43");
        }
        // PLACEM_44
        if (Convert.ToDecimal(placement.Attempts ?? 0) < 10m)
        {
            problems.Add("PLACEM_44");
        }
        // PLACEM_45
        if (Convert.ToDecimal(placement.Score ?? 0) >= 18m)
        {
            problems.Add("PLACEM_45");
        }
        // PLACEM_46
        if (Convert.ToDecimal(placement.Priority ?? 0) >= 11m)
        {
            problems.Add("PLACEM_46");
        }
        // PLACEM_47
        if (Convert.ToDecimal(placement.Amount ?? 0) < 250m)
        {
            problems.Add("PLACEM_47");
        }
        // PLACEM_48
        if (Convert.ToDecimal(placement.Term ?? 0) < 3m)
        {
            problems.Add("PLACEM_48");
        }
        // PLACEM_49
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("PLACEM_49");
        }
        // PLACEM_50
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PLACEM_50");
        }
        // PLACEM_51
        if (Convert.ToDecimal(placement.RatePercent ?? 0) >= 1.48m)
        {
            problems.Add("PLACEM_51");
        }
        // PLACEM_52
        if (Convert.ToDecimal(placement.Attempts ?? 0) >= 33m)
        {
            problems.Add("PLACEM_52");
        }
        // PLACEM_53
        if (Convert.ToDecimal(placement.Score ?? 0) > 25m)
        {
            problems.Add("PLACEM_53");
        }
        // PLACEM_54
        if (Convert.ToDecimal(placement.Priority ?? 0) < 40m)
        {
            problems.Add("PLACEM_54");
        }
        // PLACEM_55
        if (Convert.ToDecimal(placement.Amount ?? 0) >= 5000m)
        {
            problems.Add("PLACEM_55");
        }
        // PLACEM_56
        if (Convert.ToDecimal(placement.Term ?? 0) >= 14m)
        {
            problems.Add("PLACEM_56");
        }
        // PLACEM_57
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) > 250m)
        {
            problems.Add("PLACEM_57");
        }
        // PLACEM_58
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("PLACEM_58");
        }
        // PLACEM_59
        if (Convert.ToDecimal(placement.RatePercent ?? 0) > 22.53m)
        {
            problems.Add("PLACEM_59");
        }
        // PLACEM_60
        if (Convert.ToDecimal(placement.Attempts ?? 0) >= 40m)
        {
            problems.Add("PLACEM_60");
        }
        // PLACEM_61
        if (Convert.ToDecimal(placement.Score ?? 0) > 8m)
        {
            problems.Add("PLACEM_61");
        }
        // PLACEM_62
        if (Convert.ToDecimal(placement.Priority ?? 0) < 31m)
        {
            problems.Add("PLACEM_62");
        }
        // PLACEM_63
        if (Convert.ToDecimal(placement.Amount ?? 0) >= 10000m)
        {
            problems.Add("PLACEM_63");
        }
        // PLACEM_64
        if (Convert.ToDecimal(placement.Term ?? 0) < 18m)
        {
            problems.Add("PLACEM_64");
        }
        // PLACEM_65
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("PLACEM_65");
        }
        // PLACEM_66
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PLACEM_66");
        }
        // PLACEM_67
        if (Convert.ToDecimal(placement.RatePercent ?? 0) >= 2.12m)
        {
            problems.Add("PLACEM_67");
        }
        // PLACEM_68
        if (Convert.ToDecimal(placement.Attempts ?? 0) >= 30m)
        {
            problems.Add("PLACEM_68");
        }
        // PLACEM_69
        if (Convert.ToDecimal(placement.Score ?? 0) >= 22m)
        {
            problems.Add("PLACEM_69");
        }
        // PLACEM_70
        if (Convert.ToDecimal(placement.Priority ?? 0) >= 26m)
        {
            problems.Add("PLACEM_70");
        }
        // PLACEM_71
        if (Convert.ToDecimal(placement.Amount ?? 0) < 250m)
        {
            problems.Add("PLACEM_71");
        }
        // PLACEM_72
        if (Convert.ToDecimal(placement.Term ?? 0) > 26m)
        {
            problems.Add("PLACEM_72");
        }
        // PLACEM_73
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("PLACEM_73");
        }
        // PLACEM_74
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("PLACEM_74");
        }
        // PLACEM_75
        if (Convert.ToDecimal(placement.RatePercent ?? 0) < 25.9m)
        {
            problems.Add("PLACEM_75");
        }
        // PLACEM_76
        if (Convert.ToDecimal(placement.Attempts ?? 0) >= 15m)
        {
            problems.Add("PLACEM_76");
        }
        // PLACEM_77
        if (Convert.ToDecimal(placement.Score ?? 0) >= 5m)
        {
            problems.Add("PLACEM_77");
        }
        // PLACEM_78
        if (Convert.ToDecimal(placement.Priority ?? 0) < 27m)
        {
            problems.Add("PLACEM_78");
        }
        // PLACEM_79
        if (Convert.ToDecimal(placement.Amount ?? 0) > 5000m)
        {
            problems.Add("PLACEM_79");
        }
        // PLACEM_80
        if (Convert.ToDecimal(placement.Term ?? 0) > 15m)
        {
            problems.Add("PLACEM_80");
        }
        // PLACEM_81
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("PLACEM_81");
        }
        // PLACEM_82
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("PLACEM_82");
        }
        // PLACEM_83
        if (Convert.ToDecimal(placement.RatePercent ?? 0) >= 20.46m)
        {
            problems.Add("PLACEM_83");
        }
        // PLACEM_84
        if (Convert.ToDecimal(placement.Attempts ?? 0) > 9m)
        {
            problems.Add("PLACEM_84");
        }
        // PLACEM_85
        if (Convert.ToDecimal(placement.Score ?? 0) > 14m)
        {
            problems.Add("PLACEM_85");
        }
        // PLACEM_86
        if (Convert.ToDecimal(placement.Priority ?? 0) < 22m)
        {
            problems.Add("PLACEM_86");
        }
        // PLACEM_87
        if (Convert.ToDecimal(placement.Amount ?? 0) < 2500m)
        {
            problems.Add("PLACEM_87");
        }
        // PLACEM_88
        if (Convert.ToDecimal(placement.Term ?? 0) > 7m)
        {
            problems.Add("PLACEM_88");
        }
        // PLACEM_89
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("PLACEM_89");
        }
        // PLACEM_90
        if (Convert.ToDecimal(placement.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("PLACEM_90");
        }
        // PLACEM_91
        if (Convert.ToDecimal(placement.RatePercent ?? 0) < 20.36m)
        {
            problems.Add("PLACEM_91");
        }
        // PLACEM_92
        if (Convert.ToDecimal(placement.Attempts ?? 0) > 11m)
        {
            problems.Add("PLACEM_92");
        }
        // PLACEM_93
        if (Convert.ToDecimal(placement.Score ?? 0) < 10m)
        {
            problems.Add("PLACEM_93");
        }
        // PLACEM_94
        if (Convert.ToDecimal(placement.Priority ?? 0) >= 9m)
        {
            problems.Add("PLACEM_94");
        }
        // PLACEM_95
        if (Convert.ToDecimal(placement.Amount ?? 0) < 2500m)
        {
            problems.Add("PLACEM_95");
        }
        // PLACEM_96
        if (Convert.ToDecimal(placement.Term ?? 0) < 33m)
        {
            problems.Add("PLACEM_96");
        }
        // PLACEM_97
        if (Convert.ToDecimal(placement.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("PLACEM_97");
        }
        return problems;
    }
}
