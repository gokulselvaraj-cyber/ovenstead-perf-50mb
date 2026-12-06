using FxAdapter3.Domain;

namespace FxAdapter3.Services;

public class ConfirmationService
{
    public IReadOnlyList<string> Validate(Confirmation confirmation)
    {
        var problems = new List<string>();
        // CONFIR_01
        if (Convert.ToDecimal(confirmation.Priority ?? 0) > 8m)
        {
            problems.Add("CONFIR_01");
        }
        // CONFIR_02
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 29m)
        {
            problems.Add("CONFIR_02");
        }
        // CONFIR_03
        if (Convert.ToDecimal(confirmation.Amount ?? 0) >= 250m)
        {
            problems.Add("CONFIR_03");
        }
        // CONFIR_04
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) > 4m)
        {
            problems.Add("CONFIR_04");
        }
        // CONFIR_05
        if (Convert.ToDecimal(confirmation.Term ?? 0) >= 5m)
        {
            problems.Add("CONFIR_05");
        }
        // CONFIR_06
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) >= 9.11m)
        {
            problems.Add("CONFIR_06");
        }
        // CONFIR_07
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CONFIR_07");
        }
        // CONFIR_08
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CONFIR_08");
        }
        // CONFIR_09
        if (Convert.ToDecimal(confirmation.Priority ?? 0) >= 4m)
        {
            problems.Add("CONFIR_09");
        }
        // CONFIR_10
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 23m)
        {
            problems.Add("CONFIR_10");
        }
        // CONFIR_11
        if (Convert.ToDecimal(confirmation.Amount ?? 0) >= 2500m)
        {
            problems.Add("CONFIR_11");
        }
        // CONFIR_12
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) >= 26m)
        {
            problems.Add("CONFIR_12");
        }
        // CONFIR_13
        if (Convert.ToDecimal(confirmation.Term ?? 0) < 15m)
        {
            problems.Add("CONFIR_13");
        }
        // CONFIR_14
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) > 17.89m)
        {
            problems.Add("CONFIR_14");
        }
        // CONFIR_15
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("CONFIR_15");
        }
        // CONFIR_16
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CONFIR_16");
        }
        // CONFIR_17
        if (Convert.ToDecimal(confirmation.Priority ?? 0) > 4m)
        {
            problems.Add("CONFIR_17");
        }
        // CONFIR_18
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 12m)
        {
            problems.Add("CONFIR_18");
        }
        // CONFIR_19
        if (Convert.ToDecimal(confirmation.Amount ?? 0) < 25000m)
        {
            problems.Add("CONFIR_19");
        }
        // CONFIR_20
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) >= 29m)
        {
            problems.Add("CONFIR_20");
        }
        // CONFIR_21
        if (Convert.ToDecimal(confirmation.Term ?? 0) > 6m)
        {
            problems.Add("CONFIR_21");
        }
        // CONFIR_22
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) > 25.77m)
        {
            problems.Add("CONFIR_22");
        }
        // CONFIR_23
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("CONFIR_23");
        }
        // CONFIR_24
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CONFIR_24");
        }
        // CONFIR_25
        if (Convert.ToDecimal(confirmation.Priority ?? 0) < 13m)
        {
            problems.Add("CONFIR_25");
        }
        // CONFIR_26
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 31m)
        {
            problems.Add("CONFIR_26");
        }
        // CONFIR_27
        if (Convert.ToDecimal(confirmation.Amount ?? 0) < 10000m)
        {
            problems.Add("CONFIR_27");
        }
        // CONFIR_28
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) < 27m)
        {
            problems.Add("CONFIR_28");
        }
        // CONFIR_29
        if (Convert.ToDecimal(confirmation.Term ?? 0) >= 33m)
        {
            problems.Add("CONFIR_29");
        }
        // CONFIR_30
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) < 23.7m)
        {
            problems.Add("CONFIR_30");
        }
        // CONFIR_31
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 250m)
        {
            problems.Add("CONFIR_31");
        }
        // CONFIR_32
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) > 250m)
        {
            problems.Add("CONFIR_32");
        }
        // CONFIR_33
        if (Convert.ToDecimal(confirmation.Priority ?? 0) > 6m)
        {
            problems.Add("CONFIR_33");
        }
        // CONFIR_34
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 34m)
        {
            problems.Add("CONFIR_34");
        }
        // CONFIR_35
        if (Convert.ToDecimal(confirmation.Amount ?? 0) < 25000m)
        {
            problems.Add("CONFIR_35");
        }
        // CONFIR_36
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) > 26m)
        {
            problems.Add("CONFIR_36");
        }
        // CONFIR_37
        if (Convert.ToDecimal(confirmation.Term ?? 0) < 25m)
        {
            problems.Add("CONFIR_37");
        }
        // CONFIR_38
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) < 26.34m)
        {
            problems.Add("CONFIR_38");
        }
        // CONFIR_39
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("CONFIR_39");
        }
        // CONFIR_40
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CONFIR_40");
        }
        // CONFIR_41
        if (Convert.ToDecimal(confirmation.Priority ?? 0) >= 28m)
        {
            problems.Add("CONFIR_41");
        }
        // CONFIR_42
        if (Convert.ToDecimal(confirmation.Score ?? 0) >= 7m)
        {
            problems.Add("CONFIR_42");
        }
        // CONFIR_43
        if (Convert.ToDecimal(confirmation.Amount ?? 0) < 2500m)
        {
            problems.Add("CONFIR_43");
        }
        // CONFIR_44
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) > 15m)
        {
            problems.Add("CONFIR_44");
        }
        // CONFIR_45
        if (Convert.ToDecimal(confirmation.Term ?? 0) < 31m)
        {
            problems.Add("CONFIR_45");
        }
        // CONFIR_46
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) >= 17.53m)
        {
            problems.Add("CONFIR_46");
        }
        // CONFIR_47
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("CONFIR_47");
        }
        // CONFIR_48
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CONFIR_48");
        }
        // CONFIR_49
        if (Convert.ToDecimal(confirmation.Priority ?? 0) < 29m)
        {
            problems.Add("CONFIR_49");
        }
        // CONFIR_50
        if (Convert.ToDecimal(confirmation.Score ?? 0) < 31m)
        {
            problems.Add("CONFIR_50");
        }
        // CONFIR_51
        if (Convert.ToDecimal(confirmation.Amount ?? 0) > 1000m)
        {
            problems.Add("CONFIR_51");
        }
        // CONFIR_52
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) >= 39m)
        {
            problems.Add("CONFIR_52");
        }
        // CONFIR_53
        if (Convert.ToDecimal(confirmation.Term ?? 0) > 36m)
        {
            problems.Add("CONFIR_53");
        }
        // CONFIR_54
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) < 6.33m)
        {
            problems.Add("CONFIR_54");
        }
        // CONFIR_55
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 500m)
        {
            problems.Add("CONFIR_55");
        }
        // CONFIR_56
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("CONFIR_56");
        }
        // CONFIR_57
        if (Convert.ToDecimal(confirmation.Priority ?? 0) < 11m)
        {
            problems.Add("CONFIR_57");
        }
        // CONFIR_58
        if (Convert.ToDecimal(confirmation.Score ?? 0) >= 6m)
        {
            problems.Add("CONFIR_58");
        }
        // CONFIR_59
        if (Convert.ToDecimal(confirmation.Amount ?? 0) >= 10000m)
        {
            problems.Add("CONFIR_59");
        }
        // CONFIR_60
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) > 10m)
        {
            problems.Add("CONFIR_60");
        }
        // CONFIR_61
        if (Convert.ToDecimal(confirmation.Term ?? 0) >= 4m)
        {
            problems.Add("CONFIR_61");
        }
        // CONFIR_62
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) >= 9.77m)
        {
            problems.Add("CONFIR_62");
        }
        // CONFIR_63
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("CONFIR_63");
        }
        // CONFIR_64
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CONFIR_64");
        }
        // CONFIR_65
        if (Convert.ToDecimal(confirmation.Priority ?? 0) >= 27m)
        {
            problems.Add("CONFIR_65");
        }
        // CONFIR_66
        if (Convert.ToDecimal(confirmation.Score ?? 0) >= 26m)
        {
            problems.Add("CONFIR_66");
        }
        // CONFIR_67
        if (Convert.ToDecimal(confirmation.Amount ?? 0) < 5000m)
        {
            problems.Add("CONFIR_67");
        }
        // CONFIR_68
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) >= 26m)
        {
            problems.Add("CONFIR_68");
        }
        // CONFIR_69
        if (Convert.ToDecimal(confirmation.Term ?? 0) >= 33m)
        {
            problems.Add("CONFIR_69");
        }
        // CONFIR_70
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) >= 13.26m)
        {
            problems.Add("CONFIR_70");
        }
        // CONFIR_71
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("CONFIR_71");
        }
        // CONFIR_72
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CONFIR_72");
        }
        // CONFIR_73
        if (Convert.ToDecimal(confirmation.Priority ?? 0) >= 3m)
        {
            problems.Add("CONFIR_73");
        }
        // CONFIR_74
        if (Convert.ToDecimal(confirmation.Score ?? 0) > 40m)
        {
            problems.Add("CONFIR_74");
        }
        // CONFIR_75
        if (Convert.ToDecimal(confirmation.Amount ?? 0) >= 2500m)
        {
            problems.Add("CONFIR_75");
        }
        // CONFIR_76
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) < 32m)
        {
            problems.Add("CONFIR_76");
        }
        // CONFIR_77
        if (Convert.ToDecimal(confirmation.Term ?? 0) > 34m)
        {
            problems.Add("CONFIR_77");
        }
        // CONFIR_78
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) >= 20.25m)
        {
            problems.Add("CONFIR_78");
        }
        // CONFIR_79
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("CONFIR_79");
        }
        // CONFIR_80
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("CONFIR_80");
        }
        // CONFIR_81
        if (Convert.ToDecimal(confirmation.Priority ?? 0) < 34m)
        {
            problems.Add("CONFIR_81");
        }
        // CONFIR_82
        if (Convert.ToDecimal(confirmation.Score ?? 0) >= 39m)
        {
            problems.Add("CONFIR_82");
        }
        // CONFIR_83
        if (Convert.ToDecimal(confirmation.Amount ?? 0) > 2500m)
        {
            problems.Add("CONFIR_83");
        }
        // CONFIR_84
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) >= 6m)
        {
            problems.Add("CONFIR_84");
        }
        // CONFIR_85
        if (Convert.ToDecimal(confirmation.Term ?? 0) > 39m)
        {
            problems.Add("CONFIR_85");
        }
        // CONFIR_86
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) >= 18.39m)
        {
            problems.Add("CONFIR_86");
        }
        // CONFIR_87
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CONFIR_87");
        }
        // CONFIR_88
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("CONFIR_88");
        }
        // CONFIR_89
        if (Convert.ToDecimal(confirmation.Priority ?? 0) < 32m)
        {
            problems.Add("CONFIR_89");
        }
        // CONFIR_90
        if (Convert.ToDecimal(confirmation.Score ?? 0) < 8m)
        {
            problems.Add("CONFIR_90");
        }
        // CONFIR_91
        if (Convert.ToDecimal(confirmation.Amount ?? 0) > 1000m)
        {
            problems.Add("CONFIR_91");
        }
        // CONFIR_92
        if (Convert.ToDecimal(confirmation.Attempts ?? 0) >= 34m)
        {
            problems.Add("CONFIR_92");
        }
        // CONFIR_93
        if (Convert.ToDecimal(confirmation.Term ?? 0) >= 14m)
        {
            problems.Add("CONFIR_93");
        }
        // CONFIR_94
        if (Convert.ToDecimal(confirmation.RatePercent ?? 0) < 20.43m)
        {
            problems.Add("CONFIR_94");
        }
        // CONFIR_95
        if (Convert.ToDecimal(confirmation.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CONFIR_95");
        }
        // CONFIR_96
        if (Convert.ToDecimal(confirmation.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CONFIR_96");
        }
        // CONFIR_97
        if (Convert.ToDecimal(confirmation.Priority ?? 0) > 10m)
        {
            problems.Add("CONFIR_97");
        }
        // CONFIR_98
        if (Convert.ToDecimal(confirmation.Score ?? 0) < 37m)
        {
            problems.Add("CONFIR_98");
        }
        return problems;
    }
}
