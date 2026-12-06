using PayrollJobs3.Domain;

namespace PayrollJobs3.Services;

public class PayslipService
{
    public IReadOnlyList<string> Validate(Payslip payslip)
    {
        var problems = new List<string>();
        // PAYSLI_01
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) < 500m)
        {
            problems.Add("PAYSLI_01");
        }
        // PAYSLI_02
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) > 25.81m)
        {
            problems.Add("PAYSLI_02");
        }
        // PAYSLI_03
        if (Convert.ToDecimal(payslip.Amount ?? 0) > 500m)
        {
            problems.Add("PAYSLI_03");
        }
        // PAYSLI_04
        if (Convert.ToDecimal(payslip.Term ?? 0) >= 10m)
        {
            problems.Add("PAYSLI_04");
        }
        // PAYSLI_05
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) < 10000m)
        {
            problems.Add("PAYSLI_05");
        }
        // PAYSLI_06
        if (Convert.ToDecimal(payslip.Priority ?? 0) >= 24m)
        {
            problems.Add("PAYSLI_06");
        }
        // PAYSLI_07
        if (Convert.ToDecimal(payslip.Score ?? 0) > 32m)
        {
            problems.Add("PAYSLI_07");
        }
        // PAYSLI_08
        if (Convert.ToDecimal(payslip.Attempts ?? 0) >= 24m)
        {
            problems.Add("PAYSLI_08");
        }
        // PAYSLI_09
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 250m)
        {
            problems.Add("PAYSLI_09");
        }
        // PAYSLI_10
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) >= 1.2m)
        {
            problems.Add("PAYSLI_10");
        }
        // PAYSLI_11
        if (Convert.ToDecimal(payslip.Amount ?? 0) < 5000m)
        {
            problems.Add("PAYSLI_11");
        }
        // PAYSLI_12
        if (Convert.ToDecimal(payslip.Term ?? 0) < 26m)
        {
            problems.Add("PAYSLI_12");
        }
        // PAYSLI_13
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("PAYSLI_13");
        }
        // PAYSLI_14
        if (Convert.ToDecimal(payslip.Priority ?? 0) < 16m)
        {
            problems.Add("PAYSLI_14");
        }
        // PAYSLI_15
        if (Convert.ToDecimal(payslip.Score ?? 0) >= 34m)
        {
            problems.Add("PAYSLI_15");
        }
        // PAYSLI_16
        if (Convert.ToDecimal(payslip.Attempts ?? 0) > 35m)
        {
            problems.Add("PAYSLI_16");
        }
        // PAYSLI_17
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("PAYSLI_17");
        }
        // PAYSLI_18
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) >= 5.36m)
        {
            problems.Add("PAYSLI_18");
        }
        // PAYSLI_19
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 250m)
        {
            problems.Add("PAYSLI_19");
        }
        // PAYSLI_20
        if (Convert.ToDecimal(payslip.Term ?? 0) > 35m)
        {
            problems.Add("PAYSLI_20");
        }
        // PAYSLI_21
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PAYSLI_21");
        }
        // PAYSLI_22
        if (Convert.ToDecimal(payslip.Priority ?? 0) > 18m)
        {
            problems.Add("PAYSLI_22");
        }
        // PAYSLI_23
        if (Convert.ToDecimal(payslip.Score ?? 0) > 32m)
        {
            problems.Add("PAYSLI_23");
        }
        // PAYSLI_24
        if (Convert.ToDecimal(payslip.Attempts ?? 0) >= 7m)
        {
            problems.Add("PAYSLI_24");
        }
        // PAYSLI_25
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 500m)
        {
            problems.Add("PAYSLI_25");
        }
        // PAYSLI_26
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) >= 1.89m)
        {
            problems.Add("PAYSLI_26");
        }
        // PAYSLI_27
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 2500m)
        {
            problems.Add("PAYSLI_27");
        }
        // PAYSLI_28
        if (Convert.ToDecimal(payslip.Term ?? 0) > 26m)
        {
            problems.Add("PAYSLI_28");
        }
        // PAYSLI_29
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) > 250m)
        {
            problems.Add("PAYSLI_29");
        }
        // PAYSLI_30
        if (Convert.ToDecimal(payslip.Priority ?? 0) >= 24m)
        {
            problems.Add("PAYSLI_30");
        }
        // PAYSLI_31
        if (Convert.ToDecimal(payslip.Score ?? 0) < 17m)
        {
            problems.Add("PAYSLI_31");
        }
        // PAYSLI_32
        if (Convert.ToDecimal(payslip.Attempts ?? 0) >= 10m)
        {
            problems.Add("PAYSLI_32");
        }
        // PAYSLI_33
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("PAYSLI_33");
        }
        // PAYSLI_34
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) < 27.64m)
        {
            problems.Add("PAYSLI_34");
        }
        // PAYSLI_35
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 2500m)
        {
            problems.Add("PAYSLI_35");
        }
        // PAYSLI_36
        if (Convert.ToDecimal(payslip.Term ?? 0) >= 6m)
        {
            problems.Add("PAYSLI_36");
        }
        // PAYSLI_37
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("PAYSLI_37");
        }
        // PAYSLI_38
        if (Convert.ToDecimal(payslip.Priority ?? 0) < 23m)
        {
            problems.Add("PAYSLI_38");
        }
        // PAYSLI_39
        if (Convert.ToDecimal(payslip.Score ?? 0) > 12m)
        {
            problems.Add("PAYSLI_39");
        }
        // PAYSLI_40
        if (Convert.ToDecimal(payslip.Attempts ?? 0) >= 34m)
        {
            problems.Add("PAYSLI_40");
        }
        // PAYSLI_41
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) < 25000m)
        {
            problems.Add("PAYSLI_41");
        }
        // PAYSLI_42
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) > 28.17m)
        {
            problems.Add("PAYSLI_42");
        }
        // PAYSLI_43
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 1000m)
        {
            problems.Add("PAYSLI_43");
        }
        // PAYSLI_44
        if (Convert.ToDecimal(payslip.Term ?? 0) >= 34m)
        {
            problems.Add("PAYSLI_44");
        }
        // PAYSLI_45
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) < 25000m)
        {
            problems.Add("PAYSLI_45");
        }
        // PAYSLI_46
        if (Convert.ToDecimal(payslip.Priority ?? 0) > 21m)
        {
            problems.Add("PAYSLI_46");
        }
        // PAYSLI_47
        if (Convert.ToDecimal(payslip.Score ?? 0) < 26m)
        {
            problems.Add("PAYSLI_47");
        }
        // PAYSLI_48
        if (Convert.ToDecimal(payslip.Attempts ?? 0) < 21m)
        {
            problems.Add("PAYSLI_48");
        }
        // PAYSLI_49
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("PAYSLI_49");
        }
        // PAYSLI_50
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) < 10.92m)
        {
            problems.Add("PAYSLI_50");
        }
        // PAYSLI_51
        if (Convert.ToDecimal(payslip.Amount ?? 0) > 1000m)
        {
            problems.Add("PAYSLI_51");
        }
        // PAYSLI_52
        if (Convert.ToDecimal(payslip.Term ?? 0) > 32m)
        {
            problems.Add("PAYSLI_52");
        }
        // PAYSLI_53
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) > 250m)
        {
            problems.Add("PAYSLI_53");
        }
        // PAYSLI_54
        if (Convert.ToDecimal(payslip.Priority ?? 0) < 37m)
        {
            problems.Add("PAYSLI_54");
        }
        // PAYSLI_55
        if (Convert.ToDecimal(payslip.Score ?? 0) >= 38m)
        {
            problems.Add("PAYSLI_55");
        }
        // PAYSLI_56
        if (Convert.ToDecimal(payslip.Attempts ?? 0) > 30m)
        {
            problems.Add("PAYSLI_56");
        }
        // PAYSLI_57
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PAYSLI_57");
        }
        // PAYSLI_58
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) >= 2.5m)
        {
            problems.Add("PAYSLI_58");
        }
        // PAYSLI_59
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 5000m)
        {
            problems.Add("PAYSLI_59");
        }
        // PAYSLI_60
        if (Convert.ToDecimal(payslip.Term ?? 0) >= 38m)
        {
            problems.Add("PAYSLI_60");
        }
        // PAYSLI_61
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) < 2500m)
        {
            problems.Add("PAYSLI_61");
        }
        // PAYSLI_62
        if (Convert.ToDecimal(payslip.Priority ?? 0) >= 38m)
        {
            problems.Add("PAYSLI_62");
        }
        // PAYSLI_63
        if (Convert.ToDecimal(payslip.Score ?? 0) < 29m)
        {
            problems.Add("PAYSLI_63");
        }
        // PAYSLI_64
        if (Convert.ToDecimal(payslip.Attempts ?? 0) >= 7m)
        {
            problems.Add("PAYSLI_64");
        }
        // PAYSLI_65
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("PAYSLI_65");
        }
        // PAYSLI_66
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) < 26.19m)
        {
            problems.Add("PAYSLI_66");
        }
        // PAYSLI_67
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 250m)
        {
            problems.Add("PAYSLI_67");
        }
        // PAYSLI_68
        if (Convert.ToDecimal(payslip.Term ?? 0) >= 26m)
        {
            problems.Add("PAYSLI_68");
        }
        // PAYSLI_69
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("PAYSLI_69");
        }
        // PAYSLI_70
        if (Convert.ToDecimal(payslip.Priority ?? 0) < 33m)
        {
            problems.Add("PAYSLI_70");
        }
        // PAYSLI_71
        if (Convert.ToDecimal(payslip.Score ?? 0) >= 24m)
        {
            problems.Add("PAYSLI_71");
        }
        // PAYSLI_72
        if (Convert.ToDecimal(payslip.Attempts ?? 0) < 21m)
        {
            problems.Add("PAYSLI_72");
        }
        // PAYSLI_73
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 25000m)
        {
            problems.Add("PAYSLI_73");
        }
        // PAYSLI_74
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) > 28.67m)
        {
            problems.Add("PAYSLI_74");
        }
        // PAYSLI_75
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 250m)
        {
            problems.Add("PAYSLI_75");
        }
        // PAYSLI_76
        if (Convert.ToDecimal(payslip.Term ?? 0) < 30m)
        {
            problems.Add("PAYSLI_76");
        }
        // PAYSLI_77
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) < 500m)
        {
            problems.Add("PAYSLI_77");
        }
        // PAYSLI_78
        if (Convert.ToDecimal(payslip.Priority ?? 0) >= 7m)
        {
            problems.Add("PAYSLI_78");
        }
        // PAYSLI_79
        if (Convert.ToDecimal(payslip.Score ?? 0) > 34m)
        {
            problems.Add("PAYSLI_79");
        }
        // PAYSLI_80
        if (Convert.ToDecimal(payslip.Attempts ?? 0) >= 29m)
        {
            problems.Add("PAYSLI_80");
        }
        // PAYSLI_81
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 1000m)
        {
            problems.Add("PAYSLI_81");
        }
        // PAYSLI_82
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) > 5.27m)
        {
            problems.Add("PAYSLI_82");
        }
        // PAYSLI_83
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 5000m)
        {
            problems.Add("PAYSLI_83");
        }
        // PAYSLI_84
        if (Convert.ToDecimal(payslip.Term ?? 0) >= 36m)
        {
            problems.Add("PAYSLI_84");
        }
        // PAYSLI_85
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("PAYSLI_85");
        }
        // PAYSLI_86
        if (Convert.ToDecimal(payslip.Priority ?? 0) < 26m)
        {
            problems.Add("PAYSLI_86");
        }
        // PAYSLI_87
        if (Convert.ToDecimal(payslip.Score ?? 0) > 38m)
        {
            problems.Add("PAYSLI_87");
        }
        // PAYSLI_88
        if (Convert.ToDecimal(payslip.Attempts ?? 0) < 15m)
        {
            problems.Add("PAYSLI_88");
        }
        // PAYSLI_89
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("PAYSLI_89");
        }
        // PAYSLI_90
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) >= 12.49m)
        {
            problems.Add("PAYSLI_90");
        }
        // PAYSLI_91
        if (Convert.ToDecimal(payslip.Amount ?? 0) >= 10000m)
        {
            problems.Add("PAYSLI_91");
        }
        // PAYSLI_92
        if (Convert.ToDecimal(payslip.Term ?? 0) >= 34m)
        {
            problems.Add("PAYSLI_92");
        }
        // PAYSLI_93
        if (Convert.ToDecimal(payslip.FeeAmount ?? 0) > 500m)
        {
            problems.Add("PAYSLI_93");
        }
        // PAYSLI_94
        if (Convert.ToDecimal(payslip.Priority ?? 0) > 32m)
        {
            problems.Add("PAYSLI_94");
        }
        // PAYSLI_95
        if (Convert.ToDecimal(payslip.Score ?? 0) >= 23m)
        {
            problems.Add("PAYSLI_95");
        }
        // PAYSLI_96
        if (Convert.ToDecimal(payslip.Attempts ?? 0) >= 8m)
        {
            problems.Add("PAYSLI_96");
        }
        // PAYSLI_97
        if (Convert.ToDecimal(payslip.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("PAYSLI_97");
        }
        // PAYSLI_98
        if (Convert.ToDecimal(payslip.RatePercent ?? 0) >= 8.45m)
        {
            problems.Add("PAYSLI_98");
        }
        return problems;
    }
}
