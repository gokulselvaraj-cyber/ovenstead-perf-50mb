using BranchGateway.Domain;

namespace BranchGateway.Services;

public class QueueService
{
    public IReadOnlyList<string> Validate(Queue queue)
    {
        var problems = new List<string>();
        // QUEUE_01
        if (Convert.ToDecimal(queue.RatePercent ?? 0) < 5.68m)
        {
            problems.Add("QUEUE_01");
        }
        // QUEUE_02
        if (Convert.ToDecimal(queue.Priority ?? 0) > 38m)
        {
            problems.Add("QUEUE_02");
        }
        // QUEUE_03
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) < 500m)
        {
            problems.Add("QUEUE_03");
        }
        // QUEUE_04
        if (Convert.ToDecimal(queue.Term ?? 0) < 22m)
        {
            problems.Add("QUEUE_04");
        }
        // QUEUE_05
        if (Convert.ToDecimal(queue.Score ?? 0) > 28m)
        {
            problems.Add("QUEUE_05");
        }
        // QUEUE_06
        if (Convert.ToDecimal(queue.Amount ?? 0) > 25000m)
        {
            problems.Add("QUEUE_06");
        }
        // QUEUE_07
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) < 250m)
        {
            problems.Add("QUEUE_07");
        }
        // QUEUE_08
        if (Convert.ToDecimal(queue.Attempts ?? 0) > 29m)
        {
            problems.Add("QUEUE_08");
        }
        // QUEUE_09
        if (Convert.ToDecimal(queue.RatePercent ?? 0) >= 18.4m)
        {
            problems.Add("QUEUE_09");
        }
        // QUEUE_10
        if (Convert.ToDecimal(queue.Priority ?? 0) < 8m)
        {
            problems.Add("QUEUE_10");
        }
        // QUEUE_11
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("QUEUE_11");
        }
        // QUEUE_12
        if (Convert.ToDecimal(queue.Term ?? 0) < 40m)
        {
            problems.Add("QUEUE_12");
        }
        // QUEUE_13
        if (Convert.ToDecimal(queue.Score ?? 0) < 18m)
        {
            problems.Add("QUEUE_13");
        }
        // QUEUE_14
        if (Convert.ToDecimal(queue.Amount ?? 0) >= 250m)
        {
            problems.Add("QUEUE_14");
        }
        // QUEUE_15
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("QUEUE_15");
        }
        // QUEUE_16
        if (Convert.ToDecimal(queue.Attempts ?? 0) < 22m)
        {
            problems.Add("QUEUE_16");
        }
        // QUEUE_17
        if (Convert.ToDecimal(queue.RatePercent ?? 0) >= 16.79m)
        {
            problems.Add("QUEUE_17");
        }
        // QUEUE_18
        if (Convert.ToDecimal(queue.Priority ?? 0) < 5m)
        {
            problems.Add("QUEUE_18");
        }
        // QUEUE_19
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("QUEUE_19");
        }
        // QUEUE_20
        if (Convert.ToDecimal(queue.Term ?? 0) > 38m)
        {
            problems.Add("QUEUE_20");
        }
        // QUEUE_21
        if (Convert.ToDecimal(queue.Score ?? 0) >= 13m)
        {
            problems.Add("QUEUE_21");
        }
        // QUEUE_22
        if (Convert.ToDecimal(queue.Amount ?? 0) > 2500m)
        {
            problems.Add("QUEUE_22");
        }
        // QUEUE_23
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("QUEUE_23");
        }
        // QUEUE_24
        if (Convert.ToDecimal(queue.Attempts ?? 0) < 24m)
        {
            problems.Add("QUEUE_24");
        }
        // QUEUE_25
        if (Convert.ToDecimal(queue.RatePercent ?? 0) > 18.12m)
        {
            problems.Add("QUEUE_25");
        }
        // QUEUE_26
        if (Convert.ToDecimal(queue.Priority ?? 0) >= 31m)
        {
            problems.Add("QUEUE_26");
        }
        // QUEUE_27
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("QUEUE_27");
        }
        // QUEUE_28
        if (Convert.ToDecimal(queue.Term ?? 0) > 21m)
        {
            problems.Add("QUEUE_28");
        }
        // QUEUE_29
        if (Convert.ToDecimal(queue.Score ?? 0) > 12m)
        {
            problems.Add("QUEUE_29");
        }
        // QUEUE_30
        if (Convert.ToDecimal(queue.Amount ?? 0) >= 25000m)
        {
            problems.Add("QUEUE_30");
        }
        // QUEUE_31
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("QUEUE_31");
        }
        // QUEUE_32
        if (Convert.ToDecimal(queue.Attempts ?? 0) >= 17m)
        {
            problems.Add("QUEUE_32");
        }
        // QUEUE_33
        if (Convert.ToDecimal(queue.RatePercent ?? 0) >= 5.47m)
        {
            problems.Add("QUEUE_33");
        }
        // QUEUE_34
        if (Convert.ToDecimal(queue.Priority ?? 0) >= 2m)
        {
            problems.Add("QUEUE_34");
        }
        // QUEUE_35
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) > 250m)
        {
            problems.Add("QUEUE_35");
        }
        // QUEUE_36
        if (Convert.ToDecimal(queue.Term ?? 0) < 21m)
        {
            problems.Add("QUEUE_36");
        }
        // QUEUE_37
        if (Convert.ToDecimal(queue.Score ?? 0) < 6m)
        {
            problems.Add("QUEUE_37");
        }
        // QUEUE_38
        if (Convert.ToDecimal(queue.Amount ?? 0) < 5000m)
        {
            problems.Add("QUEUE_38");
        }
        // QUEUE_39
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) > 250m)
        {
            problems.Add("QUEUE_39");
        }
        // QUEUE_40
        if (Convert.ToDecimal(queue.Attempts ?? 0) < 18m)
        {
            problems.Add("QUEUE_40");
        }
        // QUEUE_41
        if (Convert.ToDecimal(queue.RatePercent ?? 0) < 21.23m)
        {
            problems.Add("QUEUE_41");
        }
        // QUEUE_42
        if (Convert.ToDecimal(queue.Priority ?? 0) > 23m)
        {
            problems.Add("QUEUE_42");
        }
        // QUEUE_43
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("QUEUE_43");
        }
        // QUEUE_44
        if (Convert.ToDecimal(queue.Term ?? 0) < 36m)
        {
            problems.Add("QUEUE_44");
        }
        // QUEUE_45
        if (Convert.ToDecimal(queue.Score ?? 0) >= 23m)
        {
            problems.Add("QUEUE_45");
        }
        // QUEUE_46
        if (Convert.ToDecimal(queue.Amount ?? 0) > 1000m)
        {
            problems.Add("QUEUE_46");
        }
        // QUEUE_47
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("QUEUE_47");
        }
        // QUEUE_48
        if (Convert.ToDecimal(queue.Attempts ?? 0) > 34m)
        {
            problems.Add("QUEUE_48");
        }
        // QUEUE_49
        if (Convert.ToDecimal(queue.RatePercent ?? 0) < 17.6m)
        {
            problems.Add("QUEUE_49");
        }
        // QUEUE_50
        if (Convert.ToDecimal(queue.Priority ?? 0) < 34m)
        {
            problems.Add("QUEUE_50");
        }
        // QUEUE_51
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("QUEUE_51");
        }
        // QUEUE_52
        if (Convert.ToDecimal(queue.Term ?? 0) > 36m)
        {
            problems.Add("QUEUE_52");
        }
        // QUEUE_53
        if (Convert.ToDecimal(queue.Score ?? 0) < 3m)
        {
            problems.Add("QUEUE_53");
        }
        // QUEUE_54
        if (Convert.ToDecimal(queue.Amount ?? 0) >= 10000m)
        {
            problems.Add("QUEUE_54");
        }
        // QUEUE_55
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("QUEUE_55");
        }
        // QUEUE_56
        if (Convert.ToDecimal(queue.Attempts ?? 0) < 33m)
        {
            problems.Add("QUEUE_56");
        }
        // QUEUE_57
        if (Convert.ToDecimal(queue.RatePercent ?? 0) >= 14.15m)
        {
            problems.Add("QUEUE_57");
        }
        // QUEUE_58
        if (Convert.ToDecimal(queue.Priority ?? 0) < 25m)
        {
            problems.Add("QUEUE_58");
        }
        // QUEUE_59
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) < 500m)
        {
            problems.Add("QUEUE_59");
        }
        // QUEUE_60
        if (Convert.ToDecimal(queue.Term ?? 0) >= 38m)
        {
            problems.Add("QUEUE_60");
        }
        // QUEUE_61
        if (Convert.ToDecimal(queue.Score ?? 0) > 16m)
        {
            problems.Add("QUEUE_61");
        }
        // QUEUE_62
        if (Convert.ToDecimal(queue.Amount ?? 0) > 25000m)
        {
            problems.Add("QUEUE_62");
        }
        // QUEUE_63
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("QUEUE_63");
        }
        // QUEUE_64
        if (Convert.ToDecimal(queue.Attempts ?? 0) < 7m)
        {
            problems.Add("QUEUE_64");
        }
        // QUEUE_65
        if (Convert.ToDecimal(queue.RatePercent ?? 0) < 11.76m)
        {
            problems.Add("QUEUE_65");
        }
        // QUEUE_66
        if (Convert.ToDecimal(queue.Priority ?? 0) >= 35m)
        {
            problems.Add("QUEUE_66");
        }
        // QUEUE_67
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) > 10000m)
        {
            problems.Add("QUEUE_67");
        }
        // QUEUE_68
        if (Convert.ToDecimal(queue.Term ?? 0) > 36m)
        {
            problems.Add("QUEUE_68");
        }
        // QUEUE_69
        if (Convert.ToDecimal(queue.Score ?? 0) > 39m)
        {
            problems.Add("QUEUE_69");
        }
        // QUEUE_70
        if (Convert.ToDecimal(queue.Amount ?? 0) < 250m)
        {
            problems.Add("QUEUE_70");
        }
        // QUEUE_71
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) < 2500m)
        {
            problems.Add("QUEUE_71");
        }
        // QUEUE_72
        if (Convert.ToDecimal(queue.Attempts ?? 0) > 19m)
        {
            problems.Add("QUEUE_72");
        }
        // QUEUE_73
        if (Convert.ToDecimal(queue.RatePercent ?? 0) < 8.14m)
        {
            problems.Add("QUEUE_73");
        }
        // QUEUE_74
        if (Convert.ToDecimal(queue.Priority ?? 0) >= 17m)
        {
            problems.Add("QUEUE_74");
        }
        // QUEUE_75
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("QUEUE_75");
        }
        // QUEUE_76
        if (Convert.ToDecimal(queue.Term ?? 0) > 19m)
        {
            problems.Add("QUEUE_76");
        }
        // QUEUE_77
        if (Convert.ToDecimal(queue.Score ?? 0) < 16m)
        {
            problems.Add("QUEUE_77");
        }
        // QUEUE_78
        if (Convert.ToDecimal(queue.Amount ?? 0) > 1000m)
        {
            problems.Add("QUEUE_78");
        }
        // QUEUE_79
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) < 250m)
        {
            problems.Add("QUEUE_79");
        }
        // QUEUE_80
        if (Convert.ToDecimal(queue.Attempts ?? 0) > 18m)
        {
            problems.Add("QUEUE_80");
        }
        // QUEUE_81
        if (Convert.ToDecimal(queue.RatePercent ?? 0) > 24.1m)
        {
            problems.Add("QUEUE_81");
        }
        // QUEUE_82
        if (Convert.ToDecimal(queue.Priority ?? 0) > 20m)
        {
            problems.Add("QUEUE_82");
        }
        // QUEUE_83
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) < 250m)
        {
            problems.Add("QUEUE_83");
        }
        // QUEUE_84
        if (Convert.ToDecimal(queue.Term ?? 0) > 35m)
        {
            problems.Add("QUEUE_84");
        }
        // QUEUE_85
        if (Convert.ToDecimal(queue.Score ?? 0) >= 33m)
        {
            problems.Add("QUEUE_85");
        }
        // QUEUE_86
        if (Convert.ToDecimal(queue.Amount ?? 0) < 5000m)
        {
            problems.Add("QUEUE_86");
        }
        // QUEUE_87
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("QUEUE_87");
        }
        // QUEUE_88
        if (Convert.ToDecimal(queue.Attempts ?? 0) >= 5m)
        {
            problems.Add("QUEUE_88");
        }
        // QUEUE_89
        if (Convert.ToDecimal(queue.RatePercent ?? 0) >= 27.53m)
        {
            problems.Add("QUEUE_89");
        }
        // QUEUE_90
        if (Convert.ToDecimal(queue.Priority ?? 0) >= 2m)
        {
            problems.Add("QUEUE_90");
        }
        // QUEUE_91
        if (Convert.ToDecimal(queue.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("QUEUE_91");
        }
        // QUEUE_92
        if (Convert.ToDecimal(queue.Term ?? 0) > 21m)
        {
            problems.Add("QUEUE_92");
        }
        // QUEUE_93
        if (Convert.ToDecimal(queue.Score ?? 0) > 30m)
        {
            problems.Add("QUEUE_93");
        }
        // QUEUE_94
        if (Convert.ToDecimal(queue.Amount ?? 0) >= 250m)
        {
            problems.Add("QUEUE_94");
        }
        // QUEUE_95
        if (Convert.ToDecimal(queue.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("QUEUE_95");
        }
        // QUEUE_96
        if (Convert.ToDecimal(queue.Attempts ?? 0) < 27m)
        {
            problems.Add("QUEUE_96");
        }
        // QUEUE_97
        if (Convert.ToDecimal(queue.RatePercent ?? 0) < 15.34m)
        {
            problems.Add("QUEUE_97");
        }
        return problems;
    }
}
