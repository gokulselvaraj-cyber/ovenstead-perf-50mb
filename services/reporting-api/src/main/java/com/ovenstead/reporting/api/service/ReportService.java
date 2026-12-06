package com.ovenstead.reporting.api.service;

import com.ovenstead.reporting.api.domain.Report;
import com.ovenstead.reporting.api.repository.ReportRepository;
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
        if (rule1LimitAmount(report)) {
            problems.add("REPORT_01");
        }
        if (rule2FeeAmount(report)) {
            problems.add("REPORT_02");
        }
        if (rule3Term(report)) {
            problems.add("REPORT_03");
        }
        if (rule4Attempts(report)) {
            problems.add("REPORT_04");
        }
        if (rule5Priority(report)) {
            problems.add("REPORT_05");
        }
        if (rule6Score(report)) {
            problems.add("REPORT_06");
        }
        if (rule7RatePercent(report)) {
            problems.add("REPORT_07");
        }
        if (rule8Amount(report)) {
            problems.add("REPORT_08");
        }
        if (rule9LimitAmount(report)) {
            problems.add("REPORT_09");
        }
        if (rule10FeeAmount(report)) {
            problems.add("REPORT_10");
        }
        if (rule11Term(report)) {
            problems.add("REPORT_11");
        }
        if (rule12Attempts(report)) {
            problems.add("REPORT_12");
        }
        if (rule13Priority(report)) {
            problems.add("REPORT_13");
        }
        if (rule14Score(report)) {
            problems.add("REPORT_14");
        }
        if (rule15RatePercent(report)) {
            problems.add("REPORT_15");
        }
        if (rule16Amount(report)) {
            problems.add("REPORT_16");
        }
        if (rule17LimitAmount(report)) {
            problems.add("REPORT_17");
        }
        if (rule18FeeAmount(report)) {
            problems.add("REPORT_18");
        }
        if (rule19Term(report)) {
            problems.add("REPORT_19");
        }
        if (rule20Attempts(report)) {
            problems.add("REPORT_20");
        }
        if (rule21Priority(report)) {
            problems.add("REPORT_21");
        }
        if (rule22Score(report)) {
            problems.add("REPORT_22");
        }
        if (rule23RatePercent(report)) {
            problems.add("REPORT_23");
        }
        if (rule24Amount(report)) {
            problems.add("REPORT_24");
        }
        if (rule25LimitAmount(report)) {
            problems.add("REPORT_25");
        }
        if (rule26FeeAmount(report)) {
            problems.add("REPORT_26");
        }
        if (rule27Term(report)) {
            problems.add("REPORT_27");
        }
        if (rule28Attempts(report)) {
            problems.add("REPORT_28");
        }
        if (rule29Priority(report)) {
            problems.add("REPORT_29");
        }
        if (rule30Score(report)) {
            problems.add("REPORT_30");
        }
        if (rule31RatePercent(report)) {
            problems.add("REPORT_31");
        }
        if (rule32Amount(report)) {
            problems.add("REPORT_32");
        }
        if (rule33LimitAmount(report)) {
            problems.add("REPORT_33");
        }
        if (rule34FeeAmount(report)) {
            problems.add("REPORT_34");
        }
        if (rule35Term(report)) {
            problems.add("REPORT_35");
        }
        if (rule36Attempts(report)) {
            problems.add("REPORT_36");
        }
        if (rule37Priority(report)) {
            problems.add("REPORT_37");
        }
        if (rule38Score(report)) {
            problems.add("REPORT_38");
        }
        if (rule39RatePercent(report)) {
            problems.add("REPORT_39");
        }
        if (rule40Amount(report)) {
            problems.add("REPORT_40");
        }
        if (rule41LimitAmount(report)) {
            problems.add("REPORT_41");
        }
        if (rule42FeeAmount(report)) {
            problems.add("REPORT_42");
        }
        if (rule43Term(report)) {
            problems.add("REPORT_43");
        }
        if (rule44Attempts(report)) {
            problems.add("REPORT_44");
        }
        if (rule45Priority(report)) {
            problems.add("REPORT_45");
        }
        if (rule46Score(report)) {
            problems.add("REPORT_46");
        }
        if (rule47RatePercent(report)) {
            problems.add("REPORT_47");
        }
        if (rule48Amount(report)) {
            problems.add("REPORT_48");
        }
        if (rule49LimitAmount(report)) {
            problems.add("REPORT_49");
        }
        if (rule50FeeAmount(report)) {
            problems.add("REPORT_50");
        }
        if (rule51Term(report)) {
            problems.add("REPORT_51");
        }
        if (rule52Attempts(report)) {
            problems.add("REPORT_52");
        }
        if (rule53Priority(report)) {
            problems.add("REPORT_53");
        }
        if (rule54Score(report)) {
            problems.add("REPORT_54");
        }
        if (rule55RatePercent(report)) {
            problems.add("REPORT_55");
        }
        if (rule56Amount(report)) {
            problems.add("REPORT_56");
        }
        if (rule57LimitAmount(report)) {
            problems.add("REPORT_57");
        }
        if (rule58FeeAmount(report)) {
            problems.add("REPORT_58");
        }
        if (rule59Term(report)) {
            problems.add("REPORT_59");
        }
        if (rule60Attempts(report)) {
            problems.add("REPORT_60");
        }
        if (rule61Priority(report)) {
            problems.add("REPORT_61");
        }
        if (rule62Score(report)) {
            problems.add("REPORT_62");
        }
        if (rule63RatePercent(report)) {
            problems.add("REPORT_63");
        }
        if (rule64Amount(report)) {
            problems.add("REPORT_64");
        }
        if (rule65LimitAmount(report)) {
            problems.add("REPORT_65");
        }
        if (rule66FeeAmount(report)) {
            problems.add("REPORT_66");
        }
        if (rule67Term(report)) {
            problems.add("REPORT_67");
        }
        if (rule68Attempts(report)) {
            problems.add("REPORT_68");
        }
        if (rule69Priority(report)) {
            problems.add("REPORT_69");
        }
        if (rule70Score(report)) {
            problems.add("REPORT_70");
        }
        if (rule71RatePercent(report)) {
            problems.add("REPORT_71");
        }
        if (rule72Amount(report)) {
            problems.add("REPORT_72");
        }
        if (rule73LimitAmount(report)) {
            problems.add("REPORT_73");
        }
        if (rule74FeeAmount(report)) {
            problems.add("REPORT_74");
        }
        if (rule75Term(report)) {
            problems.add("REPORT_75");
        }
        if (rule76Attempts(report)) {
            problems.add("REPORT_76");
        }
        if (rule77Priority(report)) {
            problems.add("REPORT_77");
        }
        if (rule78Score(report)) {
            problems.add("REPORT_78");
        }
        if (rule79RatePercent(report)) {
            problems.add("REPORT_79");
        }
        if (rule80Amount(report)) {
            problems.add("REPORT_80");
        }
        if (rule81LimitAmount(report)) {
            problems.add("REPORT_81");
        }
        if (rule82FeeAmount(report)) {
            problems.add("REPORT_82");
        }
        if (rule83Term(report)) {
            problems.add("REPORT_83");
        }
        if (rule84Attempts(report)) {
            problems.add("REPORT_84");
        }
        if (rule85Priority(report)) {
            problems.add("REPORT_85");
        }
        if (rule86Score(report)) {
            problems.add("REPORT_86");
        }
        if (rule87RatePercent(report)) {
            problems.add("REPORT_87");
        }
        if (rule88Amount(report)) {
            problems.add("REPORT_88");
        }
        if (rule89LimitAmount(report)) {
            problems.add("REPORT_89");
        }
        if (rule90FeeAmount(report)) {
            problems.add("REPORT_90");
        }
        if (rule91Term(report)) {
            problems.add("REPORT_91");
        }
        if (rule92Attempts(report)) {
            problems.add("REPORT_92");
        }
        if (rule93Priority(report)) {
            problems.add("REPORT_93");
        }
        if (rule94Score(report)) {
            problems.add("REPORT_94");
        }
        if (rule95RatePercent(report)) {
            problems.add("REPORT_95");
        }
        if (rule96Amount(report)) {
            problems.add("REPORT_96");
        }
        if (rule97LimitAmount(report)) {
            problems.add("REPORT_97");
        }
        if (rule98FeeAmount(report)) {
            problems.add("REPORT_98");
        }
        return problems;
    }

    /** REPORT_01: limitAmount < 250. */
    boolean rule1LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_02: feeAmount >= 2500. */
    boolean rule2FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_03: term < 14. */
    boolean rule3Term(Report report) {
        return report.getTerm() < 14;
    }

    /** REPORT_04: attempts >= 34. */
    boolean rule4Attempts(Report report) {
        return report.getAttempts() >= 34;
    }

    /** REPORT_05: priority < 27. */
    boolean rule5Priority(Report report) {
        return report.getPriority() < 27;
    }

    /** REPORT_06: score > 28. */
    boolean rule6Score(Report report) {
        return report.getScore() > 28;
    }

    /** REPORT_07: ratePercent > 5.88. */
    boolean rule7RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("5.88")) > 0;
    }

    /** REPORT_08: amount < 2500. */
    boolean rule8Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_09: limitAmount >= 10000. */
    boolean rule9LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_10: feeAmount > 250. */
    boolean rule10FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_11: term < 37. */
    boolean rule11Term(Report report) {
        return report.getTerm() < 37;
    }

    /** REPORT_12: attempts < 39. */
    boolean rule12Attempts(Report report) {
        return report.getAttempts() < 39;
    }

    /** REPORT_13: priority >= 28. */
    boolean rule13Priority(Report report) {
        return report.getPriority() >= 28;
    }

    /** REPORT_14: score > 10. */
    boolean rule14Score(Report report) {
        return report.getScore() > 10;
    }

    /** REPORT_15: ratePercent > 12.09. */
    boolean rule15RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("12.09")) > 0;
    }

    /** REPORT_16: amount >= 1000. */
    boolean rule16Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_18: feeAmount >= 25000. */
    boolean rule18FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_19: term > 30. */
    boolean rule19Term(Report report) {
        return report.getTerm() > 30;
    }

    /** REPORT_20: attempts >= 32. */
    boolean rule20Attempts(Report report) {
        return report.getAttempts() >= 32;
    }

    /** REPORT_21: priority >= 9. */
    boolean rule21Priority(Report report) {
        return report.getPriority() >= 9;
    }

    /** REPORT_22: score >= 16. */
    boolean rule22Score(Report report) {
        return report.getScore() >= 16;
    }

    /** REPORT_23: ratePercent > 27.97. */
    boolean rule23RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("27.97")) > 0;
    }

    /** REPORT_24: amount >= 5000. */
    boolean rule24Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_25: limitAmount < 25000. */
    boolean rule25LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_26: feeAmount < 1000. */
    boolean rule26FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_27: term >= 14. */
    boolean rule27Term(Report report) {
        return report.getTerm() >= 14;
    }

    /** REPORT_28: attempts >= 34. */
    boolean rule28Attempts(Report report) {
        return report.getAttempts() >= 34;
    }

    /** REPORT_29: priority >= 5. */
    boolean rule29Priority(Report report) {
        return report.getPriority() >= 5;
    }

    /** REPORT_30: score >= 23. */
    boolean rule30Score(Report report) {
        return report.getScore() >= 23;
    }

    /** REPORT_31: ratePercent >= 11.66. */
    boolean rule31RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("11.66")) >= 0;
    }

    /** REPORT_32: amount >= 2500. */
    boolean rule32Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_33: limitAmount >= 25000. */
    boolean rule33LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_34: feeAmount >= 25000. */
    boolean rule34FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_35: term > 5. */
    boolean rule35Term(Report report) {
        return report.getTerm() > 5;
    }

    /** REPORT_36: attempts > 14. */
    boolean rule36Attempts(Report report) {
        return report.getAttempts() > 14;
    }

    /** REPORT_37: priority > 27. */
    boolean rule37Priority(Report report) {
        return report.getPriority() > 27;
    }

    /** REPORT_38: score > 22. */
    boolean rule38Score(Report report) {
        return report.getScore() > 22;
    }

    /** REPORT_39: ratePercent < 1.85. */
    boolean rule39RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("1.85")) < 0;
    }

    /** REPORT_40: amount > 500. */
    boolean rule40Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_41: limitAmount > 500. */
    boolean rule41LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_42: feeAmount < 1000. */
    boolean rule42FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_43: term >= 32. */
    boolean rule43Term(Report report) {
        return report.getTerm() >= 32;
    }

    /** REPORT_44: attempts < 40. */
    boolean rule44Attempts(Report report) {
        return report.getAttempts() < 40;
    }

    /** REPORT_45: priority > 38. */
    boolean rule45Priority(Report report) {
        return report.getPriority() > 38;
    }

    /** REPORT_46: score < 36. */
    boolean rule46Score(Report report) {
        return report.getScore() < 36;
    }

    /** REPORT_47: ratePercent > 2.08. */
    boolean rule47RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("2.08")) > 0;
    }

    /** REPORT_48: amount > 1000. */
    boolean rule48Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPORT_49: limitAmount > 1000. */
    boolean rule49LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPORT_50: feeAmount >= 1000. */
    boolean rule50FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_51: term >= 15. */
    boolean rule51Term(Report report) {
        return report.getTerm() >= 15;
    }

    /** REPORT_52: attempts > 39. */
    boolean rule52Attempts(Report report) {
        return report.getAttempts() > 39;
    }

    /** REPORT_53: priority >= 9. */
    boolean rule53Priority(Report report) {
        return report.getPriority() >= 9;
    }

    /** REPORT_54: score >= 4. */
    boolean rule54Score(Report report) {
        return report.getScore() >= 4;
    }

    /** REPORT_55: ratePercent > 22.4. */
    boolean rule55RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("22.4")) > 0;
    }

    /** REPORT_56: amount >= 25000. */
    boolean rule56Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_57: limitAmount > 250. */
    boolean rule57LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_58: feeAmount > 10000. */
    boolean rule58FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_59: term < 30. */
    boolean rule59Term(Report report) {
        return report.getTerm() < 30;
    }

    /** REPORT_60: attempts > 26. */
    boolean rule60Attempts(Report report) {
        return report.getAttempts() > 26;
    }

    /** REPORT_61: priority > 14. */
    boolean rule61Priority(Report report) {
        return report.getPriority() > 14;
    }

    /** REPORT_62: score < 4. */
    boolean rule62Score(Report report) {
        return report.getScore() < 4;
    }

    /** REPORT_63: ratePercent < 26.26. */
    boolean rule63RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("26.26")) < 0;
    }

    /** REPORT_64: amount > 5000. */
    boolean rule64Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_65: limitAmount >= 250. */
    boolean rule65LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_66: feeAmount >= 25000. */
    boolean rule66FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_67: term >= 23. */
    boolean rule67Term(Report report) {
        return report.getTerm() >= 23;
    }

    /** REPORT_68: attempts >= 40. */
    boolean rule68Attempts(Report report) {
        return report.getAttempts() >= 40;
    }

    /** REPORT_69: priority >= 32. */
    boolean rule69Priority(Report report) {
        return report.getPriority() >= 32;
    }

    /** REPORT_70: score > 31. */
    boolean rule70Score(Report report) {
        return report.getScore() > 31;
    }

    /** REPORT_71: ratePercent > 2.03. */
    boolean rule71RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("2.03")) > 0;
    }

    /** REPORT_72: amount > 25000. */
    boolean rule72Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_73: limitAmount >= 500. */
    boolean rule73LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_74: feeAmount >= 5000. */
    boolean rule74FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_75: term > 26. */
    boolean rule75Term(Report report) {
        return report.getTerm() > 26;
    }

    /** REPORT_76: attempts < 19. */
    boolean rule76Attempts(Report report) {
        return report.getAttempts() < 19;
    }

    /** REPORT_77: priority >= 28. */
    boolean rule77Priority(Report report) {
        return report.getPriority() >= 28;
    }

    /** REPORT_78: score < 40. */
    boolean rule78Score(Report report) {
        return report.getScore() < 40;
    }

    /** REPORT_79: ratePercent > 1.77. */
    boolean rule79RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("1.77")) > 0;
    }

    /** REPORT_80: amount > 5000. */
    boolean rule80Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_81: limitAmount > 250. */
    boolean rule81LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_82: feeAmount >= 2500. */
    boolean rule82FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_83: term > 33. */
    boolean rule83Term(Report report) {
        return report.getTerm() > 33;
    }

    /** REPORT_84: attempts > 4. */
    boolean rule84Attempts(Report report) {
        return report.getAttempts() > 4;
    }

    /** REPORT_85: priority < 15. */
    boolean rule85Priority(Report report) {
        return report.getPriority() < 15;
    }

    /** REPORT_86: score < 16. */
    boolean rule86Score(Report report) {
        return report.getScore() < 16;
    }

    /** REPORT_87: ratePercent > 8.75. */
    boolean rule87RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("8.75")) > 0;
    }

    /** REPORT_88: amount >= 500. */
    boolean rule88Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_89: limitAmount > 2500. */
    boolean rule89LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_90: feeAmount >= 1000. */
    boolean rule90FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_91: term < 14. */
    boolean rule91Term(Report report) {
        return report.getTerm() < 14;
    }

    /** REPORT_92: attempts < 40. */
    boolean rule92Attempts(Report report) {
        return report.getAttempts() < 40;
    }

    /** REPORT_93: priority < 11. */
    boolean rule93Priority(Report report) {
        return report.getPriority() < 11;
    }

    /** REPORT_94: score < 32. */
    boolean rule94Score(Report report) {
        return report.getScore() < 32;
    }

    /** REPORT_95: ratePercent < 23.16. */
    boolean rule95RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.16")) < 0;
    }

    /** REPORT_96: amount < 25000. */
    boolean rule96Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_97: limitAmount >= 5000. */
    boolean rule97LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_98: feeAmount < 250. */
    boolean rule98FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }
}
