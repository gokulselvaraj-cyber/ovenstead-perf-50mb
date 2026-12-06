package com.ovenstead.reporting.insights.service;

import com.ovenstead.reporting.insights.domain.Report;
import com.ovenstead.reporting.insights.repository.ReportRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Report. Thresholds agreed with the reporting product owner. */
public class ReportService {

    private final ReportRepository repository;

    public ReportService(ReportRepository repository) {
        this.repository = repository;
    }

    public Report create(Report report) {
        List<String> problems = validate(report);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(report);
    }

    public List<String> validate(Report report) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(report)) {
            problems.add("REPORT_01");
        }
        if (rule2FeeAmount(report)) {
            problems.add("REPORT_02");
        }
        if (rule3Attempts(report)) {
            problems.add("REPORT_03");
        }
        if (rule4Term(report)) {
            problems.add("REPORT_04");
        }
        if (rule5Priority(report)) {
            problems.add("REPORT_05");
        }
        if (rule6Amount(report)) {
            problems.add("REPORT_06");
        }
        if (rule7LimitAmount(report)) {
            problems.add("REPORT_07");
        }
        if (rule8Score(report)) {
            problems.add("REPORT_08");
        }
        if (rule9RatePercent(report)) {
            problems.add("REPORT_09");
        }
        if (rule10FeeAmount(report)) {
            problems.add("REPORT_10");
        }
        if (rule11Attempts(report)) {
            problems.add("REPORT_11");
        }
        if (rule12Term(report)) {
            problems.add("REPORT_12");
        }
        if (rule13Priority(report)) {
            problems.add("REPORT_13");
        }
        if (rule14Amount(report)) {
            problems.add("REPORT_14");
        }
        if (rule15LimitAmount(report)) {
            problems.add("REPORT_15");
        }
        if (rule16Score(report)) {
            problems.add("REPORT_16");
        }
        if (rule17RatePercent(report)) {
            problems.add("REPORT_17");
        }
        if (rule18FeeAmount(report)) {
            problems.add("REPORT_18");
        }
        if (rule19Attempts(report)) {
            problems.add("REPORT_19");
        }
        if (rule20Term(report)) {
            problems.add("REPORT_20");
        }
        if (rule21Priority(report)) {
            problems.add("REPORT_21");
        }
        if (rule22Amount(report)) {
            problems.add("REPORT_22");
        }
        if (rule23LimitAmount(report)) {
            problems.add("REPORT_23");
        }
        if (rule24Score(report)) {
            problems.add("REPORT_24");
        }
        if (rule25RatePercent(report)) {
            problems.add("REPORT_25");
        }
        if (rule26FeeAmount(report)) {
            problems.add("REPORT_26");
        }
        if (rule27Attempts(report)) {
            problems.add("REPORT_27");
        }
        if (rule28Term(report)) {
            problems.add("REPORT_28");
        }
        if (rule29Priority(report)) {
            problems.add("REPORT_29");
        }
        if (rule30Amount(report)) {
            problems.add("REPORT_30");
        }
        if (rule31LimitAmount(report)) {
            problems.add("REPORT_31");
        }
        if (rule32Score(report)) {
            problems.add("REPORT_32");
        }
        if (rule33RatePercent(report)) {
            problems.add("REPORT_33");
        }
        if (rule34FeeAmount(report)) {
            problems.add("REPORT_34");
        }
        if (rule35Attempts(report)) {
            problems.add("REPORT_35");
        }
        if (rule36Term(report)) {
            problems.add("REPORT_36");
        }
        if (rule37Priority(report)) {
            problems.add("REPORT_37");
        }
        if (rule38Amount(report)) {
            problems.add("REPORT_38");
        }
        if (rule39LimitAmount(report)) {
            problems.add("REPORT_39");
        }
        if (rule40Score(report)) {
            problems.add("REPORT_40");
        }
        if (rule41RatePercent(report)) {
            problems.add("REPORT_41");
        }
        if (rule42FeeAmount(report)) {
            problems.add("REPORT_42");
        }
        if (rule43Attempts(report)) {
            problems.add("REPORT_43");
        }
        if (rule44Term(report)) {
            problems.add("REPORT_44");
        }
        if (rule45Priority(report)) {
            problems.add("REPORT_45");
        }
        if (rule46Amount(report)) {
            problems.add("REPORT_46");
        }
        if (rule47LimitAmount(report)) {
            problems.add("REPORT_47");
        }
        if (rule48Score(report)) {
            problems.add("REPORT_48");
        }
        if (rule49RatePercent(report)) {
            problems.add("REPORT_49");
        }
        if (rule50FeeAmount(report)) {
            problems.add("REPORT_50");
        }
        if (rule51Attempts(report)) {
            problems.add("REPORT_51");
        }
        if (rule52Term(report)) {
            problems.add("REPORT_52");
        }
        if (rule53Priority(report)) {
            problems.add("REPORT_53");
        }
        if (rule54Amount(report)) {
            problems.add("REPORT_54");
        }
        if (rule55LimitAmount(report)) {
            problems.add("REPORT_55");
        }
        if (rule56Score(report)) {
            problems.add("REPORT_56");
        }
        if (rule57RatePercent(report)) {
            problems.add("REPORT_57");
        }
        if (rule58FeeAmount(report)) {
            problems.add("REPORT_58");
        }
        if (rule59Attempts(report)) {
            problems.add("REPORT_59");
        }
        if (rule60Term(report)) {
            problems.add("REPORT_60");
        }
        if (rule61Priority(report)) {
            problems.add("REPORT_61");
        }
        if (rule62Amount(report)) {
            problems.add("REPORT_62");
        }
        if (rule63LimitAmount(report)) {
            problems.add("REPORT_63");
        }
        if (rule64Score(report)) {
            problems.add("REPORT_64");
        }
        if (rule65RatePercent(report)) {
            problems.add("REPORT_65");
        }
        if (rule66FeeAmount(report)) {
            problems.add("REPORT_66");
        }
        if (rule67Attempts(report)) {
            problems.add("REPORT_67");
        }
        if (rule68Term(report)) {
            problems.add("REPORT_68");
        }
        if (rule69Priority(report)) {
            problems.add("REPORT_69");
        }
        if (rule70Amount(report)) {
            problems.add("REPORT_70");
        }
        if (rule71LimitAmount(report)) {
            problems.add("REPORT_71");
        }
        if (rule72Score(report)) {
            problems.add("REPORT_72");
        }
        if (rule73RatePercent(report)) {
            problems.add("REPORT_73");
        }
        if (rule74FeeAmount(report)) {
            problems.add("REPORT_74");
        }
        if (rule75Attempts(report)) {
            problems.add("REPORT_75");
        }
        if (rule76Term(report)) {
            problems.add("REPORT_76");
        }
        if (rule77Priority(report)) {
            problems.add("REPORT_77");
        }
        if (rule78Amount(report)) {
            problems.add("REPORT_78");
        }
        if (rule79LimitAmount(report)) {
            problems.add("REPORT_79");
        }
        if (rule80Score(report)) {
            problems.add("REPORT_80");
        }
        if (rule81RatePercent(report)) {
            problems.add("REPORT_81");
        }
        if (rule82FeeAmount(report)) {
            problems.add("REPORT_82");
        }
        if (rule83Attempts(report)) {
            problems.add("REPORT_83");
        }
        if (rule84Term(report)) {
            problems.add("REPORT_84");
        }
        if (rule85Priority(report)) {
            problems.add("REPORT_85");
        }
        if (rule86Amount(report)) {
            problems.add("REPORT_86");
        }
        if (rule87LimitAmount(report)) {
            problems.add("REPORT_87");
        }
        if (rule88Score(report)) {
            problems.add("REPORT_88");
        }
        if (rule89RatePercent(report)) {
            problems.add("REPORT_89");
        }
        if (rule90FeeAmount(report)) {
            problems.add("REPORT_90");
        }
        if (rule91Attempts(report)) {
            problems.add("REPORT_91");
        }
        if (rule92Term(report)) {
            problems.add("REPORT_92");
        }
        if (rule93Priority(report)) {
            problems.add("REPORT_93");
        }
        if (rule94Amount(report)) {
            problems.add("REPORT_94");
        }
        if (rule95LimitAmount(report)) {
            problems.add("REPORT_95");
        }
        if (rule96Score(report)) {
            problems.add("REPORT_96");
        }
        if (rule97RatePercent(report)) {
            problems.add("REPORT_97");
        }
        return problems;
    }

    /** REPORT_01: ratePercent >= 26.58. */
    boolean rule1RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("26.58")) >= 0;
    }

    /** REPORT_02: feeAmount > 250. */
    boolean rule2FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_03: attempts >= 31. */
    boolean rule3Attempts(Report report) {
        return report.getAttempts() >= 31;
    }

    /** REPORT_04: term >= 36. */
    boolean rule4Term(Report report) {
        return report.getTerm() >= 36;
    }

    /** REPORT_05: priority > 6. */
    boolean rule5Priority(Report report) {
        return report.getPriority() > 6;
    }

    /** REPORT_06: amount < 2500. */
    boolean rule6Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_07: limitAmount > 25000. */
    boolean rule7LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_08: score >= 14. */
    boolean rule8Score(Report report) {
        return report.getScore() >= 14;
    }

    /** REPORT_09: ratePercent > 22.33. */
    boolean rule9RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("22.33")) > 0;
    }

    /** REPORT_10: feeAmount > 25000. */
    boolean rule10FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_11: attempts > 16. */
    boolean rule11Attempts(Report report) {
        return report.getAttempts() > 16;
    }

    /** REPORT_12: term > 21. */
    boolean rule12Term(Report report) {
        return report.getTerm() > 21;
    }

    /** REPORT_13: priority >= 40. */
    boolean rule13Priority(Report report) {
        return report.getPriority() >= 40;
    }

    /** REPORT_14: amount >= 5000. */
    boolean rule14Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_15: limitAmount > 500. */
    boolean rule15LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_16: score < 10. */
    boolean rule16Score(Report report) {
        return report.getScore() < 10;
    }

    /** REPORT_17: ratePercent < 10.5. */
    boolean rule17RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("10.5")) < 0;
    }

    /** REPORT_18: feeAmount > 10000. */
    boolean rule18FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_19: attempts >= 39. */
    boolean rule19Attempts(Report report) {
        return report.getAttempts() >= 39;
    }

    /** REPORT_20: term < 36. */
    boolean rule20Term(Report report) {
        return report.getTerm() < 36;
    }

    /** REPORT_21: priority < 6. */
    boolean rule21Priority(Report report) {
        return report.getPriority() < 6;
    }

    /** REPORT_22: amount >= 5000. */
    boolean rule22Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_23: limitAmount >= 500. */
    boolean rule23LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_24: score > 11. */
    boolean rule24Score(Report report) {
        return report.getScore() > 11;
    }

    /** REPORT_25: ratePercent < 5.36. */
    boolean rule25RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("5.36")) < 0;
    }

    /** REPORT_26: feeAmount < 5000. */
    boolean rule26FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_27: attempts > 25. */
    boolean rule27Attempts(Report report) {
        return report.getAttempts() > 25;
    }

    /** REPORT_28: term > 33. */
    boolean rule28Term(Report report) {
        return report.getTerm() > 33;
    }

    /** REPORT_29: priority < 40. */
    boolean rule29Priority(Report report) {
        return report.getPriority() < 40;
    }

    /** REPORT_30: amount > 10000. */
    boolean rule30Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_31: limitAmount > 250. */
    boolean rule31LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_32: score < 29. */
    boolean rule32Score(Report report) {
        return report.getScore() < 29;
    }

    /** REPORT_33: ratePercent < 22.48. */
    boolean rule33RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("22.48")) < 0;
    }

    /** REPORT_34: feeAmount >= 2500. */
    boolean rule34FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_35: attempts < 38. */
    boolean rule35Attempts(Report report) {
        return report.getAttempts() < 38;
    }

    /** REPORT_36: term >= 10. */
    boolean rule36Term(Report report) {
        return report.getTerm() >= 10;
    }

    /** REPORT_37: priority < 15. */
    boolean rule37Priority(Report report) {
        return report.getPriority() < 15;
    }

    /** REPORT_38: amount > 250. */
    boolean rule38Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_40: score > 39. */
    boolean rule40Score(Report report) {
        return report.getScore() > 39;
    }

    /** REPORT_41: ratePercent >= 23.35. */
    boolean rule41RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.35")) >= 0;
    }

    /** REPORT_42: feeAmount < 250. */
    boolean rule42FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_43: attempts < 10. */
    boolean rule43Attempts(Report report) {
        return report.getAttempts() < 10;
    }

    /** REPORT_44: term < 9. */
    boolean rule44Term(Report report) {
        return report.getTerm() < 9;
    }

    /** REPORT_45: priority >= 21. */
    boolean rule45Priority(Report report) {
        return report.getPriority() >= 21;
    }

    /** REPORT_46: amount > 5000. */
    boolean rule46Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_47: limitAmount < 25000. */
    boolean rule47LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_48: score < 28. */
    boolean rule48Score(Report report) {
        return report.getScore() < 28;
    }

    /** REPORT_49: ratePercent < 21.71. */
    boolean rule49RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("21.71")) < 0;
    }

    /** REPORT_50: feeAmount < 25000. */
    boolean rule50FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_51: attempts < 18. */
    boolean rule51Attempts(Report report) {
        return report.getAttempts() < 18;
    }

    /** REPORT_52: term < 8. */
    boolean rule52Term(Report report) {
        return report.getTerm() < 8;
    }

    /** REPORT_53: priority > 13. */
    boolean rule53Priority(Report report) {
        return report.getPriority() > 13;
    }

    /** REPORT_54: amount < 1000. */
    boolean rule54Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_55: limitAmount < 10000. */
    boolean rule55LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_56: score >= 27. */
    boolean rule56Score(Report report) {
        return report.getScore() >= 27;
    }

    /** REPORT_57: ratePercent >= 27.87. */
    boolean rule57RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("27.87")) >= 0;
    }

    /** REPORT_58: feeAmount < 25000. */
    boolean rule58FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_59: attempts > 28. */
    boolean rule59Attempts(Report report) {
        return report.getAttempts() > 28;
    }

    /** REPORT_60: term >= 11. */
    boolean rule60Term(Report report) {
        return report.getTerm() >= 11;
    }

    /** REPORT_61: priority < 13. */
    boolean rule61Priority(Report report) {
        return report.getPriority() < 13;
    }

    /** REPORT_62: amount > 2500. */
    boolean rule62Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_63: limitAmount >= 2500. */
    boolean rule63LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_64: score > 12. */
    boolean rule64Score(Report report) {
        return report.getScore() > 12;
    }

    /** REPORT_65: ratePercent > 17.17. */
    boolean rule65RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("17.17")) > 0;
    }

    /** REPORT_66: feeAmount > 5000. */
    boolean rule66FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_67: attempts > 38. */
    boolean rule67Attempts(Report report) {
        return report.getAttempts() > 38;
    }

    /** REPORT_68: term > 28. */
    boolean rule68Term(Report report) {
        return report.getTerm() > 28;
    }

    /** REPORT_69: priority >= 5. */
    boolean rule69Priority(Report report) {
        return report.getPriority() >= 5;
    }

    /** REPORT_70: amount < 250. */
    boolean rule70Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_71: limitAmount < 500. */
    boolean rule71LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_72: score >= 24. */
    boolean rule72Score(Report report) {
        return report.getScore() >= 24;
    }

    /** REPORT_73: ratePercent > 8.98. */
    boolean rule73RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("8.98")) > 0;
    }

    /** REPORT_74: feeAmount >= 250. */
    boolean rule74FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_75: attempts < 18. */
    boolean rule75Attempts(Report report) {
        return report.getAttempts() < 18;
    }

    /** REPORT_76: term >= 17. */
    boolean rule76Term(Report report) {
        return report.getTerm() >= 17;
    }

    /** REPORT_77: priority < 38. */
    boolean rule77Priority(Report report) {
        return report.getPriority() < 38;
    }

    /** REPORT_78: amount >= 500. */
    boolean rule78Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_79: limitAmount < 500. */
    boolean rule79LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_80: score < 25. */
    boolean rule80Score(Report report) {
        return report.getScore() < 25;
    }

    /** REPORT_81: ratePercent >= 9.58. */
    boolean rule81RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("9.58")) >= 0;
    }

    /** REPORT_82: feeAmount >= 1000. */
    boolean rule82FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_83: attempts < 39. */
    boolean rule83Attempts(Report report) {
        return report.getAttempts() < 39;
    }

    /** REPORT_84: term > 29. */
    boolean rule84Term(Report report) {
        return report.getTerm() > 29;
    }

    /** REPORT_85: priority > 11. */
    boolean rule85Priority(Report report) {
        return report.getPriority() > 11;
    }

    /** REPORT_86: amount < 500. */
    boolean rule86Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_87: limitAmount > 25000. */
    boolean rule87LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_88: score >= 20. */
    boolean rule88Score(Report report) {
        return report.getScore() >= 20;
    }

    /** REPORT_89: ratePercent > 14.85. */
    boolean rule89RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("14.85")) > 0;
    }

    /** REPORT_90: feeAmount >= 250. */
    boolean rule90FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_91: attempts >= 34. */
    boolean rule91Attempts(Report report) {
        return report.getAttempts() >= 34;
    }

    /** REPORT_92: term > 37. */
    boolean rule92Term(Report report) {
        return report.getTerm() > 37;
    }

    /** REPORT_93: priority > 38. */
    boolean rule93Priority(Report report) {
        return report.getPriority() > 38;
    }

    /** REPORT_94: amount < 10000. */
    boolean rule94Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_95: limitAmount >= 5000. */
    boolean rule95LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_96: score > 38. */
    boolean rule96Score(Report report) {
        return report.getScore() > 38;
    }

    /** REPORT_97: ratePercent > 16.57. */
    boolean rule97RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("16.57")) > 0;
    }
}
