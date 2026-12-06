using BranchGateway.Domain;

namespace BranchGateway.Services;

public class AppointmentService
{
    public IReadOnlyList<string> Validate(Appointment appointment)
    {
        var problems = new List<string>();
        // APPOIN_01
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) < 8.83m)
        {
            problems.Add("APPOIN_01");
        }
        // APPOIN_02
        if (Convert.ToDecimal(appointment.Term ?? 0) < 7m)
        {
            problems.Add("APPOIN_02");
        }
        // APPOIN_03
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) > 5000m)
        {
            problems.Add("APPOIN_03");
        }
        // APPOIN_04
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 30m)
        {
            problems.Add("APPOIN_04");
        }
        // APPOIN_05
        if (Convert.ToDecimal(appointment.Score ?? 0) < 10m)
        {
            problems.Add("APPOIN_05");
        }
        // APPOIN_06
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("APPOIN_06");
        }
        // APPOIN_07
        if (Convert.ToDecimal(appointment.Attempts ?? 0) > 30m)
        {
            problems.Add("APPOIN_07");
        }
        // APPOIN_08
        if (Convert.ToDecimal(appointment.Amount ?? 0) >= 10000m)
        {
            problems.Add("APPOIN_08");
        }
        // APPOIN_09
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) < 6.43m)
        {
            problems.Add("APPOIN_09");
        }
        // APPOIN_10
        if (Convert.ToDecimal(appointment.Term ?? 0) < 9m)
        {
            problems.Add("APPOIN_10");
        }
        // APPOIN_11
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) >= 25000m)
        {
            problems.Add("APPOIN_11");
        }
        // APPOIN_12
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 8m)
        {
            problems.Add("APPOIN_12");
        }
        // APPOIN_13
        if (Convert.ToDecimal(appointment.Score ?? 0) < 37m)
        {
            problems.Add("APPOIN_13");
        }
        // APPOIN_14
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("APPOIN_14");
        }
        // APPOIN_15
        if (Convert.ToDecimal(appointment.Attempts ?? 0) < 5m)
        {
            problems.Add("APPOIN_15");
        }
        // APPOIN_16
        if (Convert.ToDecimal(appointment.Amount ?? 0) >= 500m)
        {
            problems.Add("APPOIN_16");
        }
        // APPOIN_17
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) >= 9.88m)
        {
            problems.Add("APPOIN_17");
        }
        // APPOIN_18
        if (Convert.ToDecimal(appointment.Term ?? 0) >= 18m)
        {
            problems.Add("APPOIN_18");
        }
        // APPOIN_19
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) > 25000m)
        {
            problems.Add("APPOIN_19");
        }
        // APPOIN_20
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 5m)
        {
            problems.Add("APPOIN_20");
        }
        // APPOIN_21
        if (Convert.ToDecimal(appointment.Score ?? 0) > 29m)
        {
            problems.Add("APPOIN_21");
        }
        // APPOIN_22
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) >= 1000m)
        {
            problems.Add("APPOIN_22");
        }
        // APPOIN_23
        if (Convert.ToDecimal(appointment.Attempts ?? 0) >= 40m)
        {
            problems.Add("APPOIN_23");
        }
        // APPOIN_24
        if (Convert.ToDecimal(appointment.Amount ?? 0) >= 500m)
        {
            problems.Add("APPOIN_24");
        }
        // APPOIN_25
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) >= 12.64m)
        {
            problems.Add("APPOIN_25");
        }
        // APPOIN_26
        if (Convert.ToDecimal(appointment.Term ?? 0) > 26m)
        {
            problems.Add("APPOIN_26");
        }
        // APPOIN_27
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) > 2500m)
        {
            problems.Add("APPOIN_27");
        }
        // APPOIN_28
        if (Convert.ToDecimal(appointment.Priority ?? 0) >= 17m)
        {
            problems.Add("APPOIN_28");
        }
        // APPOIN_29
        if (Convert.ToDecimal(appointment.Score ?? 0) > 5m)
        {
            problems.Add("APPOIN_29");
        }
        // APPOIN_30
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("APPOIN_30");
        }
        // APPOIN_31
        if (Convert.ToDecimal(appointment.Attempts ?? 0) < 28m)
        {
            problems.Add("APPOIN_31");
        }
        // APPOIN_32
        if (Convert.ToDecimal(appointment.Amount ?? 0) >= 2500m)
        {
            problems.Add("APPOIN_32");
        }
        // APPOIN_33
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) < 13.03m)
        {
            problems.Add("APPOIN_33");
        }
        // APPOIN_34
        if (Convert.ToDecimal(appointment.Term ?? 0) > 29m)
        {
            problems.Add("APPOIN_34");
        }
        // APPOIN_35
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("APPOIN_35");
        }
        // APPOIN_36
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 20m)
        {
            problems.Add("APPOIN_36");
        }
        // APPOIN_37
        if (Convert.ToDecimal(appointment.Score ?? 0) > 37m)
        {
            problems.Add("APPOIN_37");
        }
        // APPOIN_38
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) < 1000m)
        {
            problems.Add("APPOIN_38");
        }
        // APPOIN_39
        if (Convert.ToDecimal(appointment.Attempts ?? 0) < 20m)
        {
            problems.Add("APPOIN_39");
        }
        // APPOIN_40
        if (Convert.ToDecimal(appointment.Amount ?? 0) < 5000m)
        {
            problems.Add("APPOIN_40");
        }
        // APPOIN_41
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) >= 16.38m)
        {
            problems.Add("APPOIN_41");
        }
        // APPOIN_42
        if (Convert.ToDecimal(appointment.Term ?? 0) >= 7m)
        {
            problems.Add("APPOIN_42");
        }
        // APPOIN_43
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) >= 250m)
        {
            problems.Add("APPOIN_43");
        }
        // APPOIN_44
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 11m)
        {
            problems.Add("APPOIN_44");
        }
        // APPOIN_45
        if (Convert.ToDecimal(appointment.Score ?? 0) < 30m)
        {
            problems.Add("APPOIN_45");
        }
        // APPOIN_46
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) < 500m)
        {
            problems.Add("APPOIN_46");
        }
        // APPOIN_47
        if (Convert.ToDecimal(appointment.Attempts ?? 0) >= 19m)
        {
            problems.Add("APPOIN_47");
        }
        // APPOIN_48
        if (Convert.ToDecimal(appointment.Amount ?? 0) < 25000m)
        {
            problems.Add("APPOIN_48");
        }
        // APPOIN_49
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) > 27.65m)
        {
            problems.Add("APPOIN_49");
        }
        // APPOIN_50
        if (Convert.ToDecimal(appointment.Term ?? 0) > 7m)
        {
            problems.Add("APPOIN_50");
        }
        // APPOIN_51
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) < 1000m)
        {
            problems.Add("APPOIN_51");
        }
        // APPOIN_52
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 10m)
        {
            problems.Add("APPOIN_52");
        }
        // APPOIN_53
        if (Convert.ToDecimal(appointment.Score ?? 0) > 40m)
        {
            problems.Add("APPOIN_53");
        }
        // APPOIN_54
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) >= 500m)
        {
            problems.Add("APPOIN_54");
        }
        // APPOIN_55
        if (Convert.ToDecimal(appointment.Attempts ?? 0) > 38m)
        {
            problems.Add("APPOIN_55");
        }
        // APPOIN_56
        if (Convert.ToDecimal(appointment.Amount ?? 0) < 500m)
        {
            problems.Add("APPOIN_56");
        }
        // APPOIN_57
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) >= 26.87m)
        {
            problems.Add("APPOIN_57");
        }
        // APPOIN_58
        if (Convert.ToDecimal(appointment.Term ?? 0) > 17m)
        {
            problems.Add("APPOIN_58");
        }
        // APPOIN_59
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) >= 5000m)
        {
            problems.Add("APPOIN_59");
        }
        // APPOIN_60
        if (Convert.ToDecimal(appointment.Priority ?? 0) > 30m)
        {
            problems.Add("APPOIN_60");
        }
        // APPOIN_61
        if (Convert.ToDecimal(appointment.Score ?? 0) < 32m)
        {
            problems.Add("APPOIN_61");
        }
        // APPOIN_62
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) > 2500m)
        {
            problems.Add("APPOIN_62");
        }
        // APPOIN_63
        if (Convert.ToDecimal(appointment.Attempts ?? 0) < 6m)
        {
            problems.Add("APPOIN_63");
        }
        // APPOIN_64
        if (Convert.ToDecimal(appointment.Amount ?? 0) < 2500m)
        {
            problems.Add("APPOIN_64");
        }
        // APPOIN_65
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) > 24.65m)
        {
            problems.Add("APPOIN_65");
        }
        // APPOIN_66
        if (Convert.ToDecimal(appointment.Term ?? 0) >= 12m)
        {
            problems.Add("APPOIN_66");
        }
        // APPOIN_67
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) > 250m)
        {
            problems.Add("APPOIN_67");
        }
        // APPOIN_68
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 37m)
        {
            problems.Add("APPOIN_68");
        }
        // APPOIN_69
        if (Convert.ToDecimal(appointment.Score ?? 0) < 23m)
        {
            problems.Add("APPOIN_69");
        }
        // APPOIN_70
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) >= 250m)
        {
            problems.Add("APPOIN_70");
        }
        // APPOIN_71
        if (Convert.ToDecimal(appointment.Attempts ?? 0) > 8m)
        {
            problems.Add("APPOIN_71");
        }
        // APPOIN_72
        if (Convert.ToDecimal(appointment.Amount ?? 0) < 500m)
        {
            problems.Add("APPOIN_72");
        }
        // APPOIN_73
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) >= 26.67m)
        {
            problems.Add("APPOIN_73");
        }
        // APPOIN_74
        if (Convert.ToDecimal(appointment.Term ?? 0) > 16m)
        {
            problems.Add("APPOIN_74");
        }
        // APPOIN_75
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) > 1000m)
        {
            problems.Add("APPOIN_75");
        }
        // APPOIN_76
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 4m)
        {
            problems.Add("APPOIN_76");
        }
        // APPOIN_77
        if (Convert.ToDecimal(appointment.Score ?? 0) < 25m)
        {
            problems.Add("APPOIN_77");
        }
        // APPOIN_78
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) > 10000m)
        {
            problems.Add("APPOIN_78");
        }
        // APPOIN_79
        if (Convert.ToDecimal(appointment.Attempts ?? 0) > 13m)
        {
            problems.Add("APPOIN_79");
        }
        // APPOIN_80
        if (Convert.ToDecimal(appointment.Amount ?? 0) > 5000m)
        {
            problems.Add("APPOIN_80");
        }
        // APPOIN_81
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) >= 14.84m)
        {
            problems.Add("APPOIN_81");
        }
        // APPOIN_82
        if (Convert.ToDecimal(appointment.Term ?? 0) < 35m)
        {
            problems.Add("APPOIN_82");
        }
        // APPOIN_83
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) >= 2500m)
        {
            problems.Add("APPOIN_83");
        }
        // APPOIN_84
        if (Convert.ToDecimal(appointment.Priority ?? 0) >= 6m)
        {
            problems.Add("APPOIN_84");
        }
        // APPOIN_85
        if (Convert.ToDecimal(appointment.Score ?? 0) > 3m)
        {
            problems.Add("APPOIN_85");
        }
        // APPOIN_86
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) < 250m)
        {
            problems.Add("APPOIN_86");
        }
        // APPOIN_87
        if (Convert.ToDecimal(appointment.Attempts ?? 0) >= 14m)
        {
            problems.Add("APPOIN_87");
        }
        // APPOIN_88
        if (Convert.ToDecimal(appointment.Amount ?? 0) < 500m)
        {
            problems.Add("APPOIN_88");
        }
        // APPOIN_89
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) < 6.22m)
        {
            problems.Add("APPOIN_89");
        }
        // APPOIN_90
        if (Convert.ToDecimal(appointment.Term ?? 0) < 14m)
        {
            problems.Add("APPOIN_90");
        }
        // APPOIN_91
        if (Convert.ToDecimal(appointment.FeeAmount ?? 0) > 500m)
        {
            problems.Add("APPOIN_91");
        }
        // APPOIN_92
        if (Convert.ToDecimal(appointment.Priority ?? 0) < 15m)
        {
            problems.Add("APPOIN_92");
        }
        // APPOIN_93
        if (Convert.ToDecimal(appointment.Score ?? 0) > 15m)
        {
            problems.Add("APPOIN_93");
        }
        // APPOIN_94
        if (Convert.ToDecimal(appointment.LimitAmount ?? 0) >= 10000m)
        {
            problems.Add("APPOIN_94");
        }
        // APPOIN_95
        if (Convert.ToDecimal(appointment.Attempts ?? 0) > 32m)
        {
            problems.Add("APPOIN_95");
        }
        // APPOIN_96
        if (Convert.ToDecimal(appointment.Amount ?? 0) > 500m)
        {
            problems.Add("APPOIN_96");
        }
        // APPOIN_97
        if (Convert.ToDecimal(appointment.RatePercent ?? 0) < 12.01m)
        {
            problems.Add("APPOIN_97");
        }
        return problems;
    }
}
