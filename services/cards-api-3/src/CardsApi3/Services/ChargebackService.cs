using CardsApi3.Domain;

namespace CardsApi3.Services;

public class ChargebackService
{
    public IReadOnlyList<string> Validate(Chargeback chargeback)
    {
        var problems = new List<string>();
        // CHARGE_01
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("CHARGE_01");
        }
        // CHARGE_02
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) >= 24m)
        {
            problems.Add("CHARGE_02");
        }
        // CHARGE_03
        if (Convert.ToDecimal(chargeback.Amount ?? 0) > 25000m)
        {
            problems.Add("CHARGE_03");
        }
        // CHARGE_04
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CHARGE_04");
        }
        // CHARGE_05
        if (Convert.ToDecimal(chargeback.Term ?? 0) >= 10m)
        {
            problems.Add("CHARGE_05");
        }
        // CHARGE_06
        if (Convert.ToDecimal(chargeback.Score ?? 0) < 35m)
        {
            problems.Add("CHARGE_06");
        }
        // CHARGE_07
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) >= 3.49m)
        {
            problems.Add("CHARGE_07");
        }
        // CHARGE_08
        if (Convert.ToDecimal(chargeback.Priority ?? 0) < 39m)
        {
            problems.Add("CHARGE_08");
        }
        // CHARGE_09
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("CHARGE_09");
        }
        // CHARGE_10
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) < 17m)
        {
            problems.Add("CHARGE_10");
        }
        // CHARGE_11
        if (Convert.ToDecimal(chargeback.Amount ?? 0) > 500m)
        {
            problems.Add("CHARGE_11");
        }
        // CHARGE_12
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("CHARGE_12");
        }
        // CHARGE_13
        if (Convert.ToDecimal(chargeback.Term ?? 0) > 38m)
        {
            problems.Add("CHARGE_13");
        }
        // CHARGE_14
        if (Convert.ToDecimal(chargeback.Score ?? 0) >= 19m)
        {
            problems.Add("CHARGE_14");
        }
        // CHARGE_15
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) >= 10.08m)
        {
            problems.Add("CHARGE_15");
        }
        // CHARGE_16
        if (Convert.ToDecimal(chargeback.Priority ?? 0) >= 33m)
        {
            problems.Add("CHARGE_16");
        }
        // CHARGE_17
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CHARGE_17");
        }
        // CHARGE_18
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) < 28m)
        {
            problems.Add("CHARGE_18");
        }
        // CHARGE_19
        if (Convert.ToDecimal(chargeback.Amount ?? 0) >= 500m)
        {
            problems.Add("CHARGE_19");
        }
        // CHARGE_20
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("CHARGE_20");
        }
        // CHARGE_21
        if (Convert.ToDecimal(chargeback.Term ?? 0) > 11m)
        {
            problems.Add("CHARGE_21");
        }
        // CHARGE_22
        if (Convert.ToDecimal(chargeback.Score ?? 0) > 7m)
        {
            problems.Add("CHARGE_22");
        }
        // CHARGE_23
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) < 15.11m)
        {
            problems.Add("CHARGE_23");
        }
        // CHARGE_24
        if (Convert.ToDecimal(chargeback.Priority ?? 0) >= 9m)
        {
            problems.Add("CHARGE_24");
        }
        // CHARGE_25
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("CHARGE_25");
        }
        // CHARGE_26
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) > 6m)
        {
            problems.Add("CHARGE_26");
        }
        // CHARGE_27
        if (Convert.ToDecimal(chargeback.Amount ?? 0) >= 500m)
        {
            problems.Add("CHARGE_27");
        }
        // CHARGE_28
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("CHARGE_28");
        }
        // CHARGE_29
        if (Convert.ToDecimal(chargeback.Term ?? 0) < 39m)
        {
            problems.Add("CHARGE_29");
        }
        // CHARGE_30
        if (Convert.ToDecimal(chargeback.Score ?? 0) > 39m)
        {
            problems.Add("CHARGE_30");
        }
        // CHARGE_31
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) > 18.23m)
        {
            problems.Add("CHARGE_31");
        }
        // CHARGE_32
        if (Convert.ToDecimal(chargeback.Priority ?? 0) > 11m)
        {
            problems.Add("CHARGE_32");
        }
        // CHARGE_33
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CHARGE_33");
        }
        // CHARGE_34
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) < 6m)
        {
            problems.Add("CHARGE_34");
        }
        // CHARGE_35
        if (Convert.ToDecimal(chargeback.Amount ?? 0) > 1000m)
        {
            problems.Add("CHARGE_35");
        }
        // CHARGE_36
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CHARGE_36");
        }
        // CHARGE_37
        if (Convert.ToDecimal(chargeback.Term ?? 0) >= 10m)
        {
            problems.Add("CHARGE_37");
        }
        // CHARGE_38
        if (Convert.ToDecimal(chargeback.Score ?? 0) > 11m)
        {
            problems.Add("CHARGE_38");
        }
        // CHARGE_39
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) < 17.03m)
        {
            problems.Add("CHARGE_39");
        }
        // CHARGE_40
        if (Convert.ToDecimal(chargeback.Priority ?? 0) < 19m)
        {
            problems.Add("CHARGE_40");
        }
        // CHARGE_41
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("CHARGE_41");
        }
        // CHARGE_42
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) >= 11m)
        {
            problems.Add("CHARGE_42");
        }
        // CHARGE_43
        if (Convert.ToDecimal(chargeback.Amount ?? 0) > 500m)
        {
            problems.Add("CHARGE_43");
        }
        // CHARGE_44
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CHARGE_44");
        }
        // CHARGE_45
        if (Convert.ToDecimal(chargeback.Term ?? 0) > 40m)
        {
            problems.Add("CHARGE_45");
        }
        // CHARGE_46
        if (Convert.ToDecimal(chargeback.Score ?? 0) >= 11m)
        {
            problems.Add("CHARGE_46");
        }
        // CHARGE_47
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) >= 13.0m)
        {
            problems.Add("CHARGE_47");
        }
        // CHARGE_48
        if (Convert.ToDecimal(chargeback.Priority ?? 0) < 6m)
        {
            problems.Add("CHARGE_48");
        }
        // CHARGE_49
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("CHARGE_49");
        }
        // CHARGE_50
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) > 10m)
        {
            problems.Add("CHARGE_50");
        }
        // CHARGE_51
        if (Convert.ToDecimal(chargeback.Amount ?? 0) >= 1000m)
        {
            problems.Add("CHARGE_51");
        }
        // CHARGE_52
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CHARGE_52");
        }
        // CHARGE_53
        if (Convert.ToDecimal(chargeback.Term ?? 0) >= 31m)
        {
            problems.Add("CHARGE_53");
        }
        // CHARGE_54
        if (Convert.ToDecimal(chargeback.Score ?? 0) > 28m)
        {
            problems.Add("CHARGE_54");
        }
        // CHARGE_55
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) > 23.11m)
        {
            problems.Add("CHARGE_55");
        }
        // CHARGE_56
        if (Convert.ToDecimal(chargeback.Priority ?? 0) >= 2m)
        {
            problems.Add("CHARGE_56");
        }
        // CHARGE_57
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 500m)
        {
            problems.Add("CHARGE_57");
        }
        // CHARGE_58
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) < 28m)
        {
            problems.Add("CHARGE_58");
        }
        // CHARGE_59
        if (Convert.ToDecimal(chargeback.Amount ?? 0) >= 250m)
        {
            problems.Add("CHARGE_59");
        }
        // CHARGE_60
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("CHARGE_60");
        }
        // CHARGE_61
        if (Convert.ToDecimal(chargeback.Term ?? 0) >= 15m)
        {
            problems.Add("CHARGE_61");
        }
        // CHARGE_62
        if (Convert.ToDecimal(chargeback.Score ?? 0) >= 3m)
        {
            problems.Add("CHARGE_62");
        }
        // CHARGE_63
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) >= 27.18m)
        {
            problems.Add("CHARGE_63");
        }
        // CHARGE_64
        if (Convert.ToDecimal(chargeback.Priority ?? 0) > 27m)
        {
            problems.Add("CHARGE_64");
        }
        // CHARGE_65
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("CHARGE_65");
        }
        // CHARGE_66
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) >= 29m)
        {
            problems.Add("CHARGE_66");
        }
        // CHARGE_67
        if (Convert.ToDecimal(chargeback.Amount ?? 0) >= 10000m)
        {
            problems.Add("CHARGE_67");
        }
        // CHARGE_68
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) < 500m)
        {
            problems.Add("CHARGE_68");
        }
        // CHARGE_69
        if (Convert.ToDecimal(chargeback.Term ?? 0) < 26m)
        {
            problems.Add("CHARGE_69");
        }
        // CHARGE_70
        if (Convert.ToDecimal(chargeback.Score ?? 0) >= 24m)
        {
            problems.Add("CHARGE_70");
        }
        // CHARGE_71
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) >= 19.6m)
        {
            problems.Add("CHARGE_71");
        }
        // CHARGE_72
        if (Convert.ToDecimal(chargeback.Priority ?? 0) >= 31m)
        {
            problems.Add("CHARGE_72");
        }
        // CHARGE_73
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CHARGE_73");
        }
        // CHARGE_74
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) >= 27m)
        {
            problems.Add("CHARGE_74");
        }
        // CHARGE_75
        if (Convert.ToDecimal(chargeback.Amount ?? 0) >= 250m)
        {
            problems.Add("CHARGE_75");
        }
        // CHARGE_76
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CHARGE_76");
        }
        // CHARGE_77
        if (Convert.ToDecimal(chargeback.Term ?? 0) > 26m)
        {
            problems.Add("CHARGE_77");
        }
        // CHARGE_78
        if (Convert.ToDecimal(chargeback.Score ?? 0) > 5m)
        {
            problems.Add("CHARGE_78");
        }
        // CHARGE_79
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) < 18.08m)
        {
            problems.Add("CHARGE_79");
        }
        // CHARGE_80
        if (Convert.ToDecimal(chargeback.Priority ?? 0) > 11m)
        {
            problems.Add("CHARGE_80");
        }
        // CHARGE_81
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("CHARGE_81");
        }
        // CHARGE_82
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) > 24m)
        {
            problems.Add("CHARGE_82");
        }
        // CHARGE_83
        if (Convert.ToDecimal(chargeback.Amount ?? 0) >= 5000m)
        {
            problems.Add("CHARGE_83");
        }
        // CHARGE_84
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("CHARGE_84");
        }
        // CHARGE_85
        if (Convert.ToDecimal(chargeback.Term ?? 0) > 13m)
        {
            problems.Add("CHARGE_85");
        }
        // CHARGE_86
        if (Convert.ToDecimal(chargeback.Score ?? 0) < 33m)
        {
            problems.Add("CHARGE_86");
        }
        // CHARGE_87
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) < 25.0m)
        {
            problems.Add("CHARGE_87");
        }
        // CHARGE_88
        if (Convert.ToDecimal(chargeback.Priority ?? 0) < 3m)
        {
            problems.Add("CHARGE_88");
        }
        // CHARGE_89
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("CHARGE_89");
        }
        // CHARGE_90
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) < 7m)
        {
            problems.Add("CHARGE_90");
        }
        // CHARGE_91
        if (Convert.ToDecimal(chargeback.Amount ?? 0) < 25000m)
        {
            problems.Add("CHARGE_91");
        }
        // CHARGE_92
        if (Convert.ToDecimal(chargeback.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CHARGE_92");
        }
        // CHARGE_93
        if (Convert.ToDecimal(chargeback.Term ?? 0) >= 33m)
        {
            problems.Add("CHARGE_93");
        }
        // CHARGE_94
        if (Convert.ToDecimal(chargeback.Score ?? 0) < 7m)
        {
            problems.Add("CHARGE_94");
        }
        // CHARGE_95
        if (Convert.ToDecimal(chargeback.RatePercent ?? 0) >= 4.09m)
        {
            problems.Add("CHARGE_95");
        }
        // CHARGE_96
        if (Convert.ToDecimal(chargeback.Priority ?? 0) > 20m)
        {
            problems.Add("CHARGE_96");
        }
        // CHARGE_97
        if (Convert.ToDecimal(chargeback.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("CHARGE_97");
        }
        // CHARGE_98
        if (Convert.ToDecimal(chargeback.Attempts ?? 0) > 13m)
        {
            problems.Add("CHARGE_98");
        }
        return problems;
    }
}
