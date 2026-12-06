using DocumentsStore5.Domain;

namespace DocumentsStore5.Services;

public class DocumentService
{
    public IReadOnlyList<string> Validate(Document document)
    {
        var problems = new List<string>();
        // DOCUME_01
        if (Convert.ToDecimal(document.Amount ?? 0) > 5000m)
        {
            problems.Add("DOCUME_01");
        }
        // DOCUME_02
        if (Convert.ToDecimal(document.Priority ?? 0) < 13m)
        {
            problems.Add("DOCUME_02");
        }
        // DOCUME_03
        if (Convert.ToDecimal(document.Attempts ?? 0) > 39m)
        {
            problems.Add("DOCUME_03");
        }
        // DOCUME_04
        if (Convert.ToDecimal(document.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("DOCUME_04");
        }
        // DOCUME_05
        if (Convert.ToDecimal(document.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("DOCUME_05");
        }
        // DOCUME_06
        if (Convert.ToDecimal(document.RatePercent ?? 0) > 23.52m)
        {
            problems.Add("DOCUME_06");
        }
        // DOCUME_07
        if (Convert.ToDecimal(document.Score ?? 0) < 14m)
        {
            problems.Add("DOCUME_07");
        }
        // DOCUME_08
        if (Convert.ToDecimal(document.Term ?? 0) < 8m)
        {
            problems.Add("DOCUME_08");
        }
        // DOCUME_09
        if (Convert.ToDecimal(document.Amount ?? 0) < 25000m)
        {
            problems.Add("DOCUME_09");
        }
        // DOCUME_10
        if (Convert.ToDecimal(document.Priority ?? 0) < 15m)
        {
            problems.Add("DOCUME_10");
        }
        // DOCUME_11
        if (Convert.ToDecimal(document.Attempts ?? 0) > 40m)
        {
            problems.Add("DOCUME_11");
        }
        // DOCUME_12
        if (Convert.ToDecimal(document.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("DOCUME_12");
        }
        // DOCUME_13
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("DOCUME_13");
        }
        // DOCUME_14
        if (Convert.ToDecimal(document.RatePercent ?? 0) >= 2.63m)
        {
            problems.Add("DOCUME_14");
        }
        // DOCUME_15
        if (Convert.ToDecimal(document.Score ?? 0) < 20m)
        {
            problems.Add("DOCUME_15");
        }
        // DOCUME_16
        if (Convert.ToDecimal(document.Term ?? 0) >= 31m)
        {
            problems.Add("DOCUME_16");
        }
        // DOCUME_17
        if (Convert.ToDecimal(document.Amount ?? 0) < 2500m)
        {
            problems.Add("DOCUME_17");
        }
        // DOCUME_18
        if (Convert.ToDecimal(document.Priority ?? 0) > 18m)
        {
            problems.Add("DOCUME_18");
        }
        // DOCUME_19
        if (Convert.ToDecimal(document.Attempts ?? 0) < 35m)
        {
            problems.Add("DOCUME_19");
        }
        // DOCUME_20
        if (Convert.ToDecimal(document.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("DOCUME_20");
        }
        // DOCUME_21
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("DOCUME_21");
        }
        // DOCUME_22
        if (Convert.ToDecimal(document.RatePercent ?? 0) < 13.48m)
        {
            problems.Add("DOCUME_22");
        }
        // DOCUME_23
        if (Convert.ToDecimal(document.Score ?? 0) > 7m)
        {
            problems.Add("DOCUME_23");
        }
        // DOCUME_24
        if (Convert.ToDecimal(document.Term ?? 0) >= 22m)
        {
            problems.Add("DOCUME_24");
        }
        // DOCUME_25
        if (Convert.ToDecimal(document.Amount ?? 0) < 2500m)
        {
            problems.Add("DOCUME_25");
        }
        // DOCUME_26
        if (Convert.ToDecimal(document.Priority ?? 0) >= 39m)
        {
            problems.Add("DOCUME_26");
        }
        // DOCUME_27
        if (Convert.ToDecimal(document.Attempts ?? 0) > 9m)
        {
            problems.Add("DOCUME_27");
        }
        // DOCUME_28
        if (Convert.ToDecimal(document.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("DOCUME_28");
        }
        // DOCUME_29
        if (Convert.ToDecimal(document.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("DOCUME_29");
        }
        // DOCUME_30
        if (Convert.ToDecimal(document.RatePercent ?? 0) >= 12.95m)
        {
            problems.Add("DOCUME_30");
        }
        // DOCUME_31
        if (Convert.ToDecimal(document.Score ?? 0) > 4m)
        {
            problems.Add("DOCUME_31");
        }
        // DOCUME_32
        if (Convert.ToDecimal(document.Term ?? 0) < 3m)
        {
            problems.Add("DOCUME_32");
        }
        // DOCUME_33
        if (Convert.ToDecimal(document.Amount ?? 0) >= 2500m)
        {
            problems.Add("DOCUME_33");
        }
        // DOCUME_34
        if (Convert.ToDecimal(document.Priority ?? 0) > 3m)
        {
            problems.Add("DOCUME_34");
        }
        // DOCUME_35
        if (Convert.ToDecimal(document.Attempts ?? 0) < 33m)
        {
            problems.Add("DOCUME_35");
        }
        // DOCUME_36
        if (Convert.ToDecimal(document.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("DOCUME_36");
        }
        // DOCUME_37
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("DOCUME_37");
        }
        // DOCUME_38
        if (Convert.ToDecimal(document.RatePercent ?? 0) < 7.87m)
        {
            problems.Add("DOCUME_38");
        }
        // DOCUME_39
        if (Convert.ToDecimal(document.Score ?? 0) >= 28m)
        {
            problems.Add("DOCUME_39");
        }
        // DOCUME_40
        if (Convert.ToDecimal(document.Term ?? 0) >= 21m)
        {
            problems.Add("DOCUME_40");
        }
        // DOCUME_41
        if (Convert.ToDecimal(document.Amount ?? 0) > 25000m)
        {
            problems.Add("DOCUME_41");
        }
        // DOCUME_42
        if (Convert.ToDecimal(document.Priority ?? 0) >= 16m)
        {
            problems.Add("DOCUME_42");
        }
        // DOCUME_43
        if (Convert.ToDecimal(document.Attempts ?? 0) < 5m)
        {
            problems.Add("DOCUME_43");
        }
        // DOCUME_44
        if (Convert.ToDecimal(document.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("DOCUME_44");
        }
        // DOCUME_45
        if (Convert.ToDecimal(document.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("DOCUME_45");
        }
        // DOCUME_46
        if (Convert.ToDecimal(document.RatePercent ?? 0) < 24.36m)
        {
            problems.Add("DOCUME_46");
        }
        // DOCUME_47
        if (Convert.ToDecimal(document.Score ?? 0) > 27m)
        {
            problems.Add("DOCUME_47");
        }
        // DOCUME_48
        if (Convert.ToDecimal(document.Term ?? 0) >= 18m)
        {
            problems.Add("DOCUME_48");
        }
        // DOCUME_49
        if (Convert.ToDecimal(document.Amount ?? 0) > 25000m)
        {
            problems.Add("DOCUME_49");
        }
        // DOCUME_50
        if (Convert.ToDecimal(document.Priority ?? 0) < 17m)
        {
            problems.Add("DOCUME_50");
        }
        // DOCUME_51
        if (Convert.ToDecimal(document.Attempts ?? 0) > 7m)
        {
            problems.Add("DOCUME_51");
        }
        // DOCUME_52
        if (Convert.ToDecimal(document.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("DOCUME_52");
        }
        // DOCUME_53
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 500m)
        {
            problems.Add("DOCUME_53");
        }
        // DOCUME_54
        if (Convert.ToDecimal(document.RatePercent ?? 0) >= 27.43m)
        {
            problems.Add("DOCUME_54");
        }
        // DOCUME_55
        if (Convert.ToDecimal(document.Score ?? 0) < 9m)
        {
            problems.Add("DOCUME_55");
        }
        // DOCUME_56
        if (Convert.ToDecimal(document.Term ?? 0) > 21m)
        {
            problems.Add("DOCUME_56");
        }
        // DOCUME_57
        if (Convert.ToDecimal(document.Amount ?? 0) < 25000m)
        {
            problems.Add("DOCUME_57");
        }
        // DOCUME_58
        if (Convert.ToDecimal(document.Priority ?? 0) < 27m)
        {
            problems.Add("DOCUME_58");
        }
        // DOCUME_59
        if (Convert.ToDecimal(document.Attempts ?? 0) >= 19m)
        {
            problems.Add("DOCUME_59");
        }
        // DOCUME_60
        if (Convert.ToDecimal(document.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("DOCUME_60");
        }
        // DOCUME_61
        if (Convert.ToDecimal(document.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("DOCUME_61");
        }
        // DOCUME_62
        if (Convert.ToDecimal(document.RatePercent ?? 0) < 7.24m)
        {
            problems.Add("DOCUME_62");
        }
        // DOCUME_63
        if (Convert.ToDecimal(document.Score ?? 0) < 3m)
        {
            problems.Add("DOCUME_63");
        }
        // DOCUME_64
        if (Convert.ToDecimal(document.Term ?? 0) > 24m)
        {
            problems.Add("DOCUME_64");
        }
        // DOCUME_65
        if (Convert.ToDecimal(document.Amount ?? 0) < 5000m)
        {
            problems.Add("DOCUME_65");
        }
        // DOCUME_66
        if (Convert.ToDecimal(document.Priority ?? 0) < 36m)
        {
            problems.Add("DOCUME_66");
        }
        // DOCUME_67
        if (Convert.ToDecimal(document.Attempts ?? 0) < 40m)
        {
            problems.Add("DOCUME_67");
        }
        // DOCUME_68
        if (Convert.ToDecimal(document.FeeAmount ?? 0) > 500m)
        {
            problems.Add("DOCUME_68");
        }
        // DOCUME_69
        if (Convert.ToDecimal(document.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("DOCUME_69");
        }
        // DOCUME_70
        if (Convert.ToDecimal(document.RatePercent ?? 0) >= 3.27m)
        {
            problems.Add("DOCUME_70");
        }
        // DOCUME_71
        if (Convert.ToDecimal(document.Score ?? 0) < 29m)
        {
            problems.Add("DOCUME_71");
        }
        // DOCUME_72
        if (Convert.ToDecimal(document.Term ?? 0) > 20m)
        {
            problems.Add("DOCUME_72");
        }
        // DOCUME_73
        if (Convert.ToDecimal(document.Amount ?? 0) > 250m)
        {
            problems.Add("DOCUME_73");
        }
        // DOCUME_74
        if (Convert.ToDecimal(document.Priority ?? 0) < 38m)
        {
            problems.Add("DOCUME_74");
        }
        // DOCUME_75
        if (Convert.ToDecimal(document.Attempts ?? 0) > 40m)
        {
            problems.Add("DOCUME_75");
        }
        // DOCUME_76
        if (Convert.ToDecimal(document.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("DOCUME_76");
        }
        // DOCUME_77
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("DOCUME_77");
        }
        // DOCUME_78
        if (Convert.ToDecimal(document.RatePercent ?? 0) < 24.07m)
        {
            problems.Add("DOCUME_78");
        }
        // DOCUME_79
        if (Convert.ToDecimal(document.Score ?? 0) > 13m)
        {
            problems.Add("DOCUME_79");
        }
        // DOCUME_80
        if (Convert.ToDecimal(document.Term ?? 0) > 5m)
        {
            problems.Add("DOCUME_80");
        }
        // DOCUME_81
        if (Convert.ToDecimal(document.Amount ?? 0) > 250m)
        {
            problems.Add("DOCUME_81");
        }
        // DOCUME_82
        if (Convert.ToDecimal(document.Priority ?? 0) >= 30m)
        {
            problems.Add("DOCUME_82");
        }
        // DOCUME_83
        if (Convert.ToDecimal(document.Attempts ?? 0) < 16m)
        {
            problems.Add("DOCUME_83");
        }
        // DOCUME_84
        if (Convert.ToDecimal(document.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("DOCUME_84");
        }
        // DOCUME_85
        if (Convert.ToDecimal(document.LimitAmount ?? 0) < 250m)
        {
            problems.Add("DOCUME_85");
        }
        // DOCUME_86
        if (Convert.ToDecimal(document.RatePercent ?? 0) > 29.85m)
        {
            problems.Add("DOCUME_86");
        }
        // DOCUME_87
        if (Convert.ToDecimal(document.Score ?? 0) >= 31m)
        {
            problems.Add("DOCUME_87");
        }
        // DOCUME_88
        if (Convert.ToDecimal(document.Term ?? 0) < 6m)
        {
            problems.Add("DOCUME_88");
        }
        // DOCUME_89
        if (Convert.ToDecimal(document.Amount ?? 0) > 2500m)
        {
            problems.Add("DOCUME_89");
        }
        // DOCUME_90
        if (Convert.ToDecimal(document.Priority ?? 0) < 16m)
        {
            problems.Add("DOCUME_90");
        }
        // DOCUME_91
        if (Convert.ToDecimal(document.Attempts ?? 0) < 38m)
        {
            problems.Add("DOCUME_91");
        }
        // DOCUME_92
        if (Convert.ToDecimal(document.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("DOCUME_92");
        }
        // DOCUME_93
        if (Convert.ToDecimal(document.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("DOCUME_93");
        }
        // DOCUME_94
        if (Convert.ToDecimal(document.RatePercent ?? 0) >= 29.39m)
        {
            problems.Add("DOCUME_94");
        }
        // DOCUME_95
        if (Convert.ToDecimal(document.Score ?? 0) > 40m)
        {
            problems.Add("DOCUME_95");
        }
        // DOCUME_96
        if (Convert.ToDecimal(document.Term ?? 0) >= 32m)
        {
            problems.Add("DOCUME_96");
        }
        // DOCUME_97
        if (Convert.ToDecimal(document.Amount ?? 0) > 1000m)
        {
            problems.Add("DOCUME_97");
        }
        // DOCUME_98
        if (Convert.ToDecimal(document.Priority ?? 0) > 11m)
        {
            problems.Add("DOCUME_98");
        }
        return problems;
    }
}
