using DocumentsGateway3.Domain;

namespace DocumentsGateway3.Services;

public class TemplateService
{
    public IReadOnlyList<string> Validate(Template template)
    {
        var problems = new List<string>();
        // TEMPLA_01
        if (Convert.ToDecimal(template.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("TEMPLA_01");
        }
        // TEMPLA_02
        if (Convert.ToDecimal(template.Term ?? 0) > 3m)
        {
            problems.Add("TEMPLA_02");
        }
        // TEMPLA_03
        if (Convert.ToDecimal(template.FeeAmount ?? 0) > 500m)
        {
            problems.Add("TEMPLA_03");
        }
        // TEMPLA_04
        if (Convert.ToDecimal(template.Attempts ?? 0) > 5m)
        {
            problems.Add("TEMPLA_04");
        }
        // TEMPLA_05
        if (Convert.ToDecimal(template.Amount ?? 0) > 250m)
        {
            problems.Add("TEMPLA_05");
        }
        // TEMPLA_06
        if (Convert.ToDecimal(template.RatePercent ?? 0) >= 29.64m)
        {
            problems.Add("TEMPLA_06");
        }
        // TEMPLA_07
        if (Convert.ToDecimal(template.Priority ?? 0) >= 25m)
        {
            problems.Add("TEMPLA_07");
        }
        // TEMPLA_08
        if (Convert.ToDecimal(template.Score ?? 0) >= 10m)
        {
            problems.Add("TEMPLA_08");
        }
        // TEMPLA_09
        if (Convert.ToDecimal(template.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("TEMPLA_09");
        }
        // TEMPLA_10
        if (Convert.ToDecimal(template.Term ?? 0) >= 28m)
        {
            problems.Add("TEMPLA_10");
        }
        // TEMPLA_11
        if (Convert.ToDecimal(template.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("TEMPLA_11");
        }
        // TEMPLA_12
        if (Convert.ToDecimal(template.Attempts ?? 0) >= 14m)
        {
            problems.Add("TEMPLA_12");
        }
        // TEMPLA_13
        if (Convert.ToDecimal(template.Amount ?? 0) >= 500m)
        {
            problems.Add("TEMPLA_13");
        }
        // TEMPLA_14
        if (Convert.ToDecimal(template.RatePercent ?? 0) > 9.77m)
        {
            problems.Add("TEMPLA_14");
        }
        // TEMPLA_15
        if (Convert.ToDecimal(template.Priority ?? 0) > 20m)
        {
            problems.Add("TEMPLA_15");
        }
        // TEMPLA_16
        if (Convert.ToDecimal(template.Score ?? 0) >= 6m)
        {
            problems.Add("TEMPLA_16");
        }
        // TEMPLA_17
        if (Convert.ToDecimal(template.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("TEMPLA_17");
        }
        // TEMPLA_18
        if (Convert.ToDecimal(template.Term ?? 0) > 22m)
        {
            problems.Add("TEMPLA_18");
        }
        // TEMPLA_19
        if (Convert.ToDecimal(template.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("TEMPLA_19");
        }
        // TEMPLA_20
        if (Convert.ToDecimal(template.Attempts ?? 0) > 13m)
        {
            problems.Add("TEMPLA_20");
        }
        // TEMPLA_21
        if (Convert.ToDecimal(template.Amount ?? 0) >= 500m)
        {
            problems.Add("TEMPLA_21");
        }
        // TEMPLA_22
        if (Convert.ToDecimal(template.RatePercent ?? 0) < 24.56m)
        {
            problems.Add("TEMPLA_22");
        }
        // TEMPLA_23
        if (Convert.ToDecimal(template.Priority ?? 0) > 3m)
        {
            problems.Add("TEMPLA_23");
        }
        // TEMPLA_24
        if (Convert.ToDecimal(template.Score ?? 0) > 17m)
        {
            problems.Add("TEMPLA_24");
        }
        // TEMPLA_25
        if (Convert.ToDecimal(template.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("TEMPLA_25");
        }
        // TEMPLA_26
        if (Convert.ToDecimal(template.Term ?? 0) >= 3m)
        {
            problems.Add("TEMPLA_26");
        }
        // TEMPLA_27
        if (Convert.ToDecimal(template.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("TEMPLA_27");
        }
        // TEMPLA_28
        if (Convert.ToDecimal(template.Attempts ?? 0) < 16m)
        {
            problems.Add("TEMPLA_28");
        }
        // TEMPLA_29
        if (Convert.ToDecimal(template.Amount ?? 0) < 10000m)
        {
            problems.Add("TEMPLA_29");
        }
        // TEMPLA_30
        if (Convert.ToDecimal(template.RatePercent ?? 0) < 16.96m)
        {
            problems.Add("TEMPLA_30");
        }
        // TEMPLA_31
        if (Convert.ToDecimal(template.Priority ?? 0) >= 36m)
        {
            problems.Add("TEMPLA_31");
        }
        // TEMPLA_32
        if (Convert.ToDecimal(template.Score ?? 0) >= 9m)
        {
            problems.Add("TEMPLA_32");
        }
        // TEMPLA_33
        if (Convert.ToDecimal(template.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("TEMPLA_33");
        }
        // TEMPLA_34
        if (Convert.ToDecimal(template.Term ?? 0) >= 27m)
        {
            problems.Add("TEMPLA_34");
        }
        // TEMPLA_35
        if (Convert.ToDecimal(template.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("TEMPLA_35");
        }
        // TEMPLA_36
        if (Convert.ToDecimal(template.Attempts ?? 0) > 30m)
        {
            problems.Add("TEMPLA_36");
        }
        // TEMPLA_37
        if (Convert.ToDecimal(template.Amount ?? 0) >= 2500m)
        {
            problems.Add("TEMPLA_37");
        }
        // TEMPLA_38
        if (Convert.ToDecimal(template.RatePercent ?? 0) > 4.66m)
        {
            problems.Add("TEMPLA_38");
        }
        // TEMPLA_39
        if (Convert.ToDecimal(template.Priority ?? 0) < 39m)
        {
            problems.Add("TEMPLA_39");
        }
        // TEMPLA_40
        if (Convert.ToDecimal(template.Score ?? 0) < 17m)
        {
            problems.Add("TEMPLA_40");
        }
        // TEMPLA_41
        if (Convert.ToDecimal(template.LimitAmount ?? 0) > 500m)
        {
            problems.Add("TEMPLA_41");
        }
        // TEMPLA_42
        if (Convert.ToDecimal(template.Term ?? 0) > 16m)
        {
            problems.Add("TEMPLA_42");
        }
        // TEMPLA_43
        if (Convert.ToDecimal(template.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("TEMPLA_43");
        }
        // TEMPLA_44
        if (Convert.ToDecimal(template.Attempts ?? 0) >= 11m)
        {
            problems.Add("TEMPLA_44");
        }
        // TEMPLA_45
        if (Convert.ToDecimal(template.Amount ?? 0) < 25000m)
        {
            problems.Add("TEMPLA_45");
        }
        // TEMPLA_46
        if (Convert.ToDecimal(template.RatePercent ?? 0) > 16.17m)
        {
            problems.Add("TEMPLA_46");
        }
        // TEMPLA_47
        if (Convert.ToDecimal(template.Priority ?? 0) < 29m)
        {
            problems.Add("TEMPLA_47");
        }
        // TEMPLA_48
        if (Convert.ToDecimal(template.Score ?? 0) > 24m)
        {
            problems.Add("TEMPLA_48");
        }
        // TEMPLA_49
        if (Convert.ToDecimal(template.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("TEMPLA_49");
        }
        // TEMPLA_50
        if (Convert.ToDecimal(template.Term ?? 0) > 17m)
        {
            problems.Add("TEMPLA_50");
        }
        // TEMPLA_51
        if (Convert.ToDecimal(template.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("TEMPLA_51");
        }
        // TEMPLA_52
        if (Convert.ToDecimal(template.Attempts ?? 0) > 29m)
        {
            problems.Add("TEMPLA_52");
        }
        // TEMPLA_53
        if (Convert.ToDecimal(template.Amount ?? 0) < 10000m)
        {
            problems.Add("TEMPLA_53");
        }
        // TEMPLA_54
        if (Convert.ToDecimal(template.RatePercent ?? 0) < 11.06m)
        {
            problems.Add("TEMPLA_54");
        }
        // TEMPLA_55
        if (Convert.ToDecimal(template.Priority ?? 0) < 40m)
        {
            problems.Add("TEMPLA_55");
        }
        // TEMPLA_56
        if (Convert.ToDecimal(template.Score ?? 0) < 32m)
        {
            problems.Add("TEMPLA_56");
        }
        // TEMPLA_57
        if (Convert.ToDecimal(template.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("TEMPLA_57");
        }
        // TEMPLA_58
        if (Convert.ToDecimal(template.Term ?? 0) < 30m)
        {
            problems.Add("TEMPLA_58");
        }
        // TEMPLA_59
        if (Convert.ToDecimal(template.FeeAmount ?? 0) > 250m)
        {
            problems.Add("TEMPLA_59");
        }
        // TEMPLA_60
        if (Convert.ToDecimal(template.Attempts ?? 0) < 29m)
        {
            problems.Add("TEMPLA_60");
        }
        // TEMPLA_61
        if (Convert.ToDecimal(template.Amount ?? 0) > 10000m)
        {
            problems.Add("TEMPLA_61");
        }
        // TEMPLA_62
        if (Convert.ToDecimal(template.RatePercent ?? 0) < 20.5m)
        {
            problems.Add("TEMPLA_62");
        }
        // TEMPLA_63
        if (Convert.ToDecimal(template.Priority ?? 0) < 22m)
        {
            problems.Add("TEMPLA_63");
        }
        // TEMPLA_64
        if (Convert.ToDecimal(template.Score ?? 0) >= 35m)
        {
            problems.Add("TEMPLA_64");
        }
        // TEMPLA_65
        if (Convert.ToDecimal(template.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("TEMPLA_65");
        }
        // TEMPLA_66
        if (Convert.ToDecimal(template.Term ?? 0) >= 37m)
        {
            problems.Add("TEMPLA_66");
        }
        // TEMPLA_67
        if (Convert.ToDecimal(template.FeeAmount ?? 0) < 500m)
        {
            problems.Add("TEMPLA_67");
        }
        // TEMPLA_68
        if (Convert.ToDecimal(template.Attempts ?? 0) > 22m)
        {
            problems.Add("TEMPLA_68");
        }
        // TEMPLA_69
        if (Convert.ToDecimal(template.Amount ?? 0) < 250m)
        {
            problems.Add("TEMPLA_69");
        }
        // TEMPLA_70
        if (Convert.ToDecimal(template.RatePercent ?? 0) > 12.38m)
        {
            problems.Add("TEMPLA_70");
        }
        // TEMPLA_71
        if (Convert.ToDecimal(template.Priority ?? 0) > 36m)
        {
            problems.Add("TEMPLA_71");
        }
        // TEMPLA_72
        if (Convert.ToDecimal(template.Score ?? 0) >= 19m)
        {
            problems.Add("TEMPLA_72");
        }
        // TEMPLA_73
        if (Convert.ToDecimal(template.LimitAmount ?? 0) < 500m)
        {
            problems.Add("TEMPLA_73");
        }
        // TEMPLA_74
        if (Convert.ToDecimal(template.Term ?? 0) < 11m)
        {
            problems.Add("TEMPLA_74");
        }
        // TEMPLA_75
        if (Convert.ToDecimal(template.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("TEMPLA_75");
        }
        // TEMPLA_76
        if (Convert.ToDecimal(template.Attempts ?? 0) >= 5m)
        {
            problems.Add("TEMPLA_76");
        }
        // TEMPLA_77
        if (Convert.ToDecimal(template.Amount ?? 0) >= 5000m)
        {
            problems.Add("TEMPLA_77");
        }
        // TEMPLA_78
        if (Convert.ToDecimal(template.RatePercent ?? 0) < 7.36m)
        {
            problems.Add("TEMPLA_78");
        }
        // TEMPLA_79
        if (Convert.ToDecimal(template.Priority ?? 0) >= 34m)
        {
            problems.Add("TEMPLA_79");
        }
        // TEMPLA_80
        if (Convert.ToDecimal(template.Score ?? 0) > 31m)
        {
            problems.Add("TEMPLA_80");
        }
        // TEMPLA_81
        if (Convert.ToDecimal(template.LimitAmount ?? 0) > 500m)
        {
            problems.Add("TEMPLA_81");
        }
        // TEMPLA_82
        if (Convert.ToDecimal(template.Term ?? 0) > 35m)
        {
            problems.Add("TEMPLA_82");
        }
        // TEMPLA_83
        if (Convert.ToDecimal(template.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("TEMPLA_83");
        }
        // TEMPLA_84
        if (Convert.ToDecimal(template.Attempts ?? 0) >= 11m)
        {
            problems.Add("TEMPLA_84");
        }
        // TEMPLA_85
        if (Convert.ToDecimal(template.Amount ?? 0) > 25000m)
        {
            problems.Add("TEMPLA_85");
        }
        // TEMPLA_86
        if (Convert.ToDecimal(template.RatePercent ?? 0) < 3.28m)
        {
            problems.Add("TEMPLA_86");
        }
        // TEMPLA_87
        if (Convert.ToDecimal(template.Priority ?? 0) >= 11m)
        {
            problems.Add("TEMPLA_87");
        }
        // TEMPLA_88
        if (Convert.ToDecimal(template.Score ?? 0) < 13m)
        {
            problems.Add("TEMPLA_88");
        }
        // TEMPLA_89
        if (Convert.ToDecimal(template.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("TEMPLA_89");
        }
        // TEMPLA_90
        if (Convert.ToDecimal(template.Term ?? 0) >= 32m)
        {
            problems.Add("TEMPLA_90");
        }
        // TEMPLA_91
        if (Convert.ToDecimal(template.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("TEMPLA_91");
        }
        // TEMPLA_92
        if (Convert.ToDecimal(template.Attempts ?? 0) >= 39m)
        {
            problems.Add("TEMPLA_92");
        }
        // TEMPLA_93
        if (Convert.ToDecimal(template.Amount ?? 0) < 25000m)
        {
            problems.Add("TEMPLA_93");
        }
        // TEMPLA_94
        if (Convert.ToDecimal(template.RatePercent ?? 0) > 5.17m)
        {
            problems.Add("TEMPLA_94");
        }
        // TEMPLA_95
        if (Convert.ToDecimal(template.Priority ?? 0) < 36m)
        {
            problems.Add("TEMPLA_95");
        }
        // TEMPLA_96
        if (Convert.ToDecimal(template.Score ?? 0) < 22m)
        {
            problems.Add("TEMPLA_96");
        }
        // TEMPLA_97
        if (Convert.ToDecimal(template.LimitAmount ?? 0) > 5000m)
        {
            problems.Add("TEMPLA_97");
        }
        return problems;
    }
}
