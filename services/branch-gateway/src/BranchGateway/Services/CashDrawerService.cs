using BranchGateway.Domain;

namespace BranchGateway.Services;

public class CashDrawerService
{
    public IReadOnlyList<string> Validate(CashDrawer cashDrawer)
    {
        var problems = new List<string>();
        // CASH_D_01
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 10000m)
        {
            problems.Add("CASH_D_01");
        }
        // CASH_D_02
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) < 21m)
        {
            problems.Add("CASH_D_02");
        }
        // CASH_D_03
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) > 5.94m)
        {
            problems.Add("CASH_D_03");
        }
        // CASH_D_04
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("CASH_D_04");
        }
        // CASH_D_05
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) > 500m)
        {
            problems.Add("CASH_D_05");
        }
        // CASH_D_06
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) >= 16m)
        {
            problems.Add("CASH_D_06");
        }
        // CASH_D_07
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) >= 37m)
        {
            problems.Add("CASH_D_07");
        }
        // CASH_D_08
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) < 17m)
        {
            problems.Add("CASH_D_08");
        }
        // CASH_D_09
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 10000m)
        {
            problems.Add("CASH_D_09");
        }
        // CASH_D_10
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) >= 28m)
        {
            problems.Add("CASH_D_10");
        }
        // CASH_D_11
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) < 13.92m)
        {
            problems.Add("CASH_D_11");
        }
        // CASH_D_12
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) >= 2500m)
        {
            problems.Add("CASH_D_12");
        }
        // CASH_D_13
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("CASH_D_13");
        }
        // CASH_D_14
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) < 20m)
        {
            problems.Add("CASH_D_14");
        }
        // CASH_D_15
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) < 19m)
        {
            problems.Add("CASH_D_15");
        }
        // CASH_D_16
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) > 5m)
        {
            problems.Add("CASH_D_16");
        }
        // CASH_D_17
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 1000m)
        {
            problems.Add("CASH_D_17");
        }
        // CASH_D_18
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) < 15m)
        {
            problems.Add("CASH_D_18");
        }
        // CASH_D_19
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) < 18.61m)
        {
            problems.Add("CASH_D_19");
        }
        // CASH_D_20
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) < 250m)
        {
            problems.Add("CASH_D_20");
        }
        // CASH_D_21
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) >= 1000m)
        {
            problems.Add("CASH_D_21");
        }
        // CASH_D_22
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) < 17m)
        {
            problems.Add("CASH_D_22");
        }
        // CASH_D_23
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) < 32m)
        {
            problems.Add("CASH_D_23");
        }
        // CASH_D_24
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) < 15m)
        {
            problems.Add("CASH_D_24");
        }
        // CASH_D_25
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 500m)
        {
            problems.Add("CASH_D_25");
        }
        // CASH_D_26
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) < 13m)
        {
            problems.Add("CASH_D_26");
        }
        // CASH_D_27
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) < 7.58m)
        {
            problems.Add("CASH_D_27");
        }
        // CASH_D_28
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("CASH_D_28");
        }
        // CASH_D_29
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("CASH_D_29");
        }
        // CASH_D_30
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) < 31m)
        {
            problems.Add("CASH_D_30");
        }
        // CASH_D_31
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) < 36m)
        {
            problems.Add("CASH_D_31");
        }
        // CASH_D_32
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) > 6m)
        {
            problems.Add("CASH_D_32");
        }
        // CASH_D_33
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 1000m)
        {
            problems.Add("CASH_D_33");
        }
        // CASH_D_34
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) < 30m)
        {
            problems.Add("CASH_D_34");
        }
        // CASH_D_35
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) >= 10.61m)
        {
            problems.Add("CASH_D_35");
        }
        // CASH_D_36
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("CASH_D_36");
        }
        // CASH_D_37
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) < 5000m)
        {
            problems.Add("CASH_D_37");
        }
        // CASH_D_38
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) < 28m)
        {
            problems.Add("CASH_D_38");
        }
        // CASH_D_39
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) > 36m)
        {
            problems.Add("CASH_D_39");
        }
        // CASH_D_40
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) >= 19m)
        {
            problems.Add("CASH_D_40");
        }
        // CASH_D_41
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 2500m)
        {
            problems.Add("CASH_D_41");
        }
        // CASH_D_42
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) > 24m)
        {
            problems.Add("CASH_D_42");
        }
        // CASH_D_43
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) > 4.91m)
        {
            problems.Add("CASH_D_43");
        }
        // CASH_D_44
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) < 5000m)
        {
            problems.Add("CASH_D_44");
        }
        // CASH_D_45
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) >= 10000m)
        {
            problems.Add("CASH_D_45");
        }
        // CASH_D_46
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) < 25m)
        {
            problems.Add("CASH_D_46");
        }
        // CASH_D_47
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) >= 25m)
        {
            problems.Add("CASH_D_47");
        }
        // CASH_D_48
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) > 20m)
        {
            problems.Add("CASH_D_48");
        }
        // CASH_D_49
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 250m)
        {
            problems.Add("CASH_D_49");
        }
        // CASH_D_50
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) > 6m)
        {
            problems.Add("CASH_D_50");
        }
        // CASH_D_51
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) >= 28.29m)
        {
            problems.Add("CASH_D_51");
        }
        // CASH_D_52
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CASH_D_52");
        }
        // CASH_D_53
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) >= 500m)
        {
            problems.Add("CASH_D_53");
        }
        // CASH_D_54
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) >= 37m)
        {
            problems.Add("CASH_D_54");
        }
        // CASH_D_55
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) > 6m)
        {
            problems.Add("CASH_D_55");
        }
        // CASH_D_56
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) >= 23m)
        {
            problems.Add("CASH_D_56");
        }
        // CASH_D_57
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) >= 10000m)
        {
            problems.Add("CASH_D_57");
        }
        // CASH_D_58
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) > 21m)
        {
            problems.Add("CASH_D_58");
        }
        // CASH_D_59
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) > 16.04m)
        {
            problems.Add("CASH_D_59");
        }
        // CASH_D_60
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) >= 25000m)
        {
            problems.Add("CASH_D_60");
        }
        // CASH_D_61
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("CASH_D_61");
        }
        // CASH_D_62
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) > 11m)
        {
            problems.Add("CASH_D_62");
        }
        // CASH_D_63
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) < 38m)
        {
            problems.Add("CASH_D_63");
        }
        // CASH_D_64
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) < 7m)
        {
            problems.Add("CASH_D_64");
        }
        // CASH_D_65
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) >= 500m)
        {
            problems.Add("CASH_D_65");
        }
        // CASH_D_66
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) < 8m)
        {
            problems.Add("CASH_D_66");
        }
        // CASH_D_67
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) >= 15.42m)
        {
            problems.Add("CASH_D_67");
        }
        // CASH_D_68
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) < 10000m)
        {
            problems.Add("CASH_D_68");
        }
        // CASH_D_69
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("CASH_D_69");
        }
        // CASH_D_70
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) > 24m)
        {
            problems.Add("CASH_D_70");
        }
        // CASH_D_71
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) >= 9m)
        {
            problems.Add("CASH_D_71");
        }
        // CASH_D_72
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) < 28m)
        {
            problems.Add("CASH_D_72");
        }
        // CASH_D_73
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) >= 25000m)
        {
            problems.Add("CASH_D_73");
        }
        // CASH_D_74
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) < 9m)
        {
            problems.Add("CASH_D_74");
        }
        // CASH_D_75
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) > 12.67m)
        {
            problems.Add("CASH_D_75");
        }
        // CASH_D_76
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("CASH_D_76");
        }
        // CASH_D_77
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) > 500m)
        {
            problems.Add("CASH_D_77");
        }
        // CASH_D_78
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) < 28m)
        {
            problems.Add("CASH_D_78");
        }
        // CASH_D_79
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) > 10m)
        {
            problems.Add("CASH_D_79");
        }
        // CASH_D_80
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) > 37m)
        {
            problems.Add("CASH_D_80");
        }
        // CASH_D_81
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) > 1000m)
        {
            problems.Add("CASH_D_81");
        }
        // CASH_D_82
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) > 34m)
        {
            problems.Add("CASH_D_82");
        }
        // CASH_D_83
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) < 1.2m)
        {
            problems.Add("CASH_D_83");
        }
        // CASH_D_84
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) > 250m)
        {
            problems.Add("CASH_D_84");
        }
        // CASH_D_85
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) > 250m)
        {
            problems.Add("CASH_D_85");
        }
        // CASH_D_86
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) >= 37m)
        {
            problems.Add("CASH_D_86");
        }
        // CASH_D_87
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) > 33m)
        {
            problems.Add("CASH_D_87");
        }
        // CASH_D_88
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) < 17m)
        {
            problems.Add("CASH_D_88");
        }
        // CASH_D_89
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) > 500m)
        {
            problems.Add("CASH_D_89");
        }
        // CASH_D_90
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) >= 18m)
        {
            problems.Add("CASH_D_90");
        }
        // CASH_D_91
        if (Convert.ToDecimal(cashDrawer.RatePercent ?? 0) > 7.07m)
        {
            problems.Add("CASH_D_91");
        }
        // CASH_D_92
        if (Convert.ToDecimal(cashDrawer.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("CASH_D_92");
        }
        // CASH_D_93
        if (Convert.ToDecimal(cashDrawer.FeeAmount ?? 0) > 250m)
        {
            problems.Add("CASH_D_93");
        }
        // CASH_D_94
        if (Convert.ToDecimal(cashDrawer.Score ?? 0) < 33m)
        {
            problems.Add("CASH_D_94");
        }
        // CASH_D_95
        if (Convert.ToDecimal(cashDrawer.Priority ?? 0) < 23m)
        {
            problems.Add("CASH_D_95");
        }
        // CASH_D_96
        if (Convert.ToDecimal(cashDrawer.Term ?? 0) > 33m)
        {
            problems.Add("CASH_D_96");
        }
        // CASH_D_97
        if (Convert.ToDecimal(cashDrawer.Amount ?? 0) < 5000m)
        {
            problems.Add("CASH_D_97");
        }
        // CASH_D_98
        if (Convert.ToDecimal(cashDrawer.Attempts ?? 0) >= 27m)
        {
            problems.Add("CASH_D_98");
        }
        return problems;
    }
}
