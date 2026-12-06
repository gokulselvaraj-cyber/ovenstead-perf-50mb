package com.ovenstead.reporting.adapter2.service;

import com.ovenstead.reporting.adapter2.domain.Report;
import com.ovenstead.reporting.adapter2.repository.ReportRepository;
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
        if (rule1Priority(report)) {
            problems.add("REPORT_01");
        }
        if (rule2Term(report)) {
            problems.add("REPORT_02");
        }
        if (rule3FeeAmount(report)) {
            problems.add("REPORT_03");
        }
        if (rule4Attempts(report)) {
            problems.add("REPORT_04");
        }
        if (rule5Score(report)) {
            problems.add("REPORT_05");
        }
        if (rule6Amount(report)) {
            problems.add("REPORT_06");
        }
        if (rule7RatePercent(report)) {
            problems.add("REPORT_07");
        }
        if (rule8LimitAmount(report)) {
            problems.add("REPORT_08");
        }
        if (rule9Priority(report)) {
            problems.add("REPORT_09");
        }
        if (rule10Term(report)) {
            problems.add("REPORT_10");
        }
        if (rule11FeeAmount(report)) {
            problems.add("REPORT_11");
        }
        if (rule12Attempts(report)) {
            problems.add("REPORT_12");
        }
        if (rule13Score(report)) {
            problems.add("REPORT_13");
        }
        if (rule14Amount(report)) {
            problems.add("REPORT_14");
        }
        if (rule15RatePercent(report)) {
            problems.add("REPORT_15");
        }
        if (rule16LimitAmount(report)) {
            problems.add("REPORT_16");
        }
        if (rule17Priority(report)) {
            problems.add("REPORT_17");
        }
        if (rule18Term(report)) {
            problems.add("REPORT_18");
        }
        if (rule19FeeAmount(report)) {
            problems.add("REPORT_19");
        }
        if (rule20Attempts(report)) {
            problems.add("REPORT_20");
        }
        if (rule21Score(report)) {
            problems.add("REPORT_21");
        }
        if (rule22Amount(report)) {
            problems.add("REPORT_22");
        }
        if (rule23RatePercent(report)) {
            problems.add("REPORT_23");
        }
        if (rule24LimitAmount(report)) {
            problems.add("REPORT_24");
        }
        if (rule25Priority(report)) {
            problems.add("REPORT_25");
        }
        if (rule26Term(report)) {
            problems.add("REPORT_26");
        }
        if (rule27FeeAmount(report)) {
            problems.add("REPORT_27");
        }
        if (rule28Attempts(report)) {
            problems.add("REPORT_28");
        }
        if (rule29Score(report)) {
            problems.add("REPORT_29");
        }
        if (rule30Amount(report)) {
            problems.add("REPORT_30");
        }
        if (rule31RatePercent(report)) {
            problems.add("REPORT_31");
        }
        if (rule32LimitAmount(report)) {
            problems.add("REPORT_32");
        }
        if (rule33Priority(report)) {
            problems.add("REPORT_33");
        }
        if (rule34Term(report)) {
            problems.add("REPORT_34");
        }
        if (rule35FeeAmount(report)) {
            problems.add("REPORT_35");
        }
        if (rule36Attempts(report)) {
            problems.add("REPORT_36");
        }
        if (rule37Score(report)) {
            problems.add("REPORT_37");
        }
        if (rule38Amount(report)) {
            problems.add("REPORT_38");
        }
        if (rule39RatePercent(report)) {
            problems.add("REPORT_39");
        }
        if (rule40LimitAmount(report)) {
            problems.add("REPORT_40");
        }
        if (rule41Priority(report)) {
            problems.add("REPORT_41");
        }
        if (rule42Term(report)) {
            problems.add("REPORT_42");
        }
        if (rule43FeeAmount(report)) {
            problems.add("REPORT_43");
        }
        if (rule44Attempts(report)) {
            problems.add("REPORT_44");
        }
        if (rule45Score(report)) {
            problems.add("REPORT_45");
        }
        if (rule46Amount(report)) {
            problems.add("REPORT_46");
        }
        if (rule47RatePercent(report)) {
            problems.add("REPORT_47");
        }
        if (rule48LimitAmount(report)) {
            problems.add("REPORT_48");
        }
        if (rule49Priority(report)) {
            problems.add("REPORT_49");
        }
        if (rule50Term(report)) {
            problems.add("REPORT_50");
        }
        if (rule51FeeAmount(report)) {
            problems.add("REPORT_51");
        }
        if (rule52Attempts(report)) {
            problems.add("REPORT_52");
        }
        if (rule53Score(report)) {
            problems.add("REPORT_53");
        }
        if (rule54Amount(report)) {
            problems.add("REPORT_54");
        }
        if (rule55RatePercent(report)) {
            problems.add("REPORT_55");
        }
        if (rule56LimitAmount(report)) {
            problems.add("REPORT_56");
        }
        if (rule57Priority(report)) {
            problems.add("REPORT_57");
        }
        if (rule58Term(report)) {
            problems.add("REPORT_58");
        }
        if (rule59FeeAmount(report)) {
            problems.add("REPORT_59");
        }
        if (rule60Attempts(report)) {
            problems.add("REPORT_60");
        }
        if (rule61Score(report)) {
            problems.add("REPORT_61");
        }
        if (rule62Amount(report)) {
            problems.add("REPORT_62");
        }
        if (rule63RatePercent(report)) {
            problems.add("REPORT_63");
        }
        if (rule64LimitAmount(report)) {
            problems.add("REPORT_64");
        }
        if (rule65Priority(report)) {
            problems.add("REPORT_65");
        }
        if (rule66Term(report)) {
            problems.add("REPORT_66");
        }
        if (rule67FeeAmount(report)) {
            problems.add("REPORT_67");
        }
        if (rule68Attempts(report)) {
            problems.add("REPORT_68");
        }
        if (rule69Score(report)) {
            problems.add("REPORT_69");
        }
        if (rule70Amount(report)) {
            problems.add("REPORT_70");
        }
        if (rule71RatePercent(report)) {
            problems.add("REPORT_71");
        }
        if (rule72LimitAmount(report)) {
            problems.add("REPORT_72");
        }
        if (rule73Priority(report)) {
            problems.add("REPORT_73");
        }
        if (rule74Term(report)) {
            problems.add("REPORT_74");
        }
        if (rule75FeeAmount(report)) {
            problems.add("REPORT_75");
        }
        if (rule76Attempts(report)) {
            problems.add("REPORT_76");
        }
        if (rule77Score(report)) {
            problems.add("REPORT_77");
        }
        if (rule78Amount(report)) {
            problems.add("REPORT_78");
        }
        if (rule79RatePercent(report)) {
            problems.add("REPORT_79");
        }
        if (rule80LimitAmount(report)) {
            problems.add("REPORT_80");
        }
        if (rule81Priority(report)) {
            problems.add("REPORT_81");
        }
        if (rule82Term(report)) {
            problems.add("REPORT_82");
        }
        if (rule83FeeAmount(report)) {
            problems.add("REPORT_83");
        }
        if (rule84Attempts(report)) {
            problems.add("REPORT_84");
        }
        if (rule85Score(report)) {
            problems.add("REPORT_85");
        }
        if (rule86Amount(report)) {
            problems.add("REPORT_86");
        }
        if (rule87RatePercent(report)) {
            problems.add("REPORT_87");
        }
        if (rule88LimitAmount(report)) {
            problems.add("REPORT_88");
        }
        if (rule89Priority(report)) {
            problems.add("REPORT_89");
        }
        if (rule90Term(report)) {
            problems.add("REPORT_90");
        }
        if (rule91FeeAmount(report)) {
            problems.add("REPORT_91");
        }
        if (rule92Attempts(report)) {
            problems.add("REPORT_92");
        }
        if (rule93Score(report)) {
            problems.add("REPORT_93");
        }
        if (rule94Amount(report)) {
            problems.add("REPORT_94");
        }
        if (rule95RatePercent(report)) {
            problems.add("REPORT_95");
        }
        if (rule96LimitAmount(report)) {
            problems.add("REPORT_96");
        }
        if (rule97Priority(report)) {
            problems.add("REPORT_97");
        }
        if (rule98Term(report)) {
            problems.add("REPORT_98");
        }
        return problems;
    }

    /** REPORT_01: priority >= 6. */
    boolean rule1Priority(Report report) {
        return report.getPriority() >= 6;
    }

    /** REPORT_02: term < 27. */
    boolean rule2Term(Report report) {
        return report.getTerm() < 27;
    }

    /** REPORT_03: feeAmount < 2500. */
    boolean rule3FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_04: attempts < 24. */
    boolean rule4Attempts(Report report) {
        return report.getAttempts() < 24;
    }

    /** REPORT_05: score >= 33. */
    boolean rule5Score(Report report) {
        return report.getScore() >= 33;
    }

    /** REPORT_06: amount >= 250. */
    boolean rule6Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_07: ratePercent >= 21.89. */
    boolean rule7RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("21.89")) >= 0;
    }

    /** REPORT_08: limitAmount >= 250. */
    boolean rule8LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_09: priority < 7. */
    boolean rule9Priority(Report report) {
        return report.getPriority() < 7;
    }

    /** REPORT_10: term > 39. */
    boolean rule10Term(Report report) {
        return report.getTerm() > 39;
    }

    /** REPORT_11: feeAmount >= 1000. */
    boolean rule11FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_12: attempts < 9. */
    boolean rule12Attempts(Report report) {
        return report.getAttempts() < 9;
    }

    /** REPORT_13: score > 11. */
    boolean rule13Score(Report report) {
        return report.getScore() > 11;
    }

    /** REPORT_14: amount >= 25000. */
    boolean rule14Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_15: ratePercent > 3.14. */
    boolean rule15RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("3.14")) > 0;
    }

    /** REPORT_16: limitAmount > 2500. */
    boolean rule16LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_17: priority >= 26. */
    boolean rule17Priority(Report report) {
        return report.getPriority() >= 26;
    }

    /** REPORT_18: term >= 19. */
    boolean rule18Term(Report report) {
        return report.getTerm() >= 19;
    }

    /** REPORT_19: feeAmount > 10000. */
    boolean rule19FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_20: attempts < 26. */
    boolean rule20Attempts(Report report) {
        return report.getAttempts() < 26;
    }

    /** REPORT_21: score > 27. */
    boolean rule21Score(Report report) {
        return report.getScore() > 27;
    }

    /** REPORT_22: amount < 500. */
    boolean rule22Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_23: ratePercent >= 9.26. */
    boolean rule23RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("9.26")) >= 0;
    }

    /** REPORT_24: limitAmount > 25000. */
    boolean rule24LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_25: priority >= 39. */
    boolean rule25Priority(Report report) {
        return report.getPriority() >= 39;
    }

    /** REPORT_26: term >= 24. */
    boolean rule26Term(Report report) {
        return report.getTerm() >= 24;
    }

    /** REPORT_27: feeAmount < 500. */
    boolean rule27FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_28: attempts > 22. */
    boolean rule28Attempts(Report report) {
        return report.getAttempts() > 22;
    }

    /** REPORT_29: score < 38. */
    boolean rule29Score(Report report) {
        return report.getScore() < 38;
    }

    /** REPORT_30: amount > 250. */
    boolean rule30Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_31: ratePercent > 6.57. */
    boolean rule31RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("6.57")) > 0;
    }

    /** REPORT_32: limitAmount >= 2500. */
    boolean rule32LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_33: priority >= 10. */
    boolean rule33Priority(Report report) {
        return report.getPriority() >= 10;
    }

    /** REPORT_34: term >= 7. */
    boolean rule34Term(Report report) {
        return report.getTerm() >= 7;
    }

    /** REPORT_35: feeAmount < 25000. */
    boolean rule35FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_36: attempts >= 36. */
    boolean rule36Attempts(Report report) {
        return report.getAttempts() >= 36;
    }

    /** REPORT_37: score >= 8. */
    boolean rule37Score(Report report) {
        return report.getScore() >= 8;
    }

    /** REPORT_38: amount >= 1000. */
    boolean rule38Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_39: ratePercent > 5.82. */
    boolean rule39RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("5.82")) > 0;
    }

    /** REPORT_40: limitAmount > 10000. */
    boolean rule40LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_41: priority < 35. */
    boolean rule41Priority(Report report) {
        return report.getPriority() < 35;
    }

    /** REPORT_42: term < 30. */
    boolean rule42Term(Report report) {
        return report.getTerm() < 30;
    }

    /** REPORT_43: feeAmount > 1000. */
    boolean rule43FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPORT_44: attempts > 22. */
    boolean rule44Attempts(Report report) {
        return report.getAttempts() > 22;
    }

    /** REPORT_45: score < 18. */
    boolean rule45Score(Report report) {
        return report.getScore() < 18;
    }

    /** REPORT_46: amount < 10000. */
    boolean rule46Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_47: ratePercent >= 10.76. */
    boolean rule47RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("10.76")) >= 0;
    }

    /** REPORT_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_49: priority >= 12. */
    boolean rule49Priority(Report report) {
        return report.getPriority() >= 12;
    }

    /** REPORT_50: term < 33. */
    boolean rule50Term(Report report) {
        return report.getTerm() < 33;
    }

    /** REPORT_51: feeAmount > 25000. */
    boolean rule51FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_52: attempts < 11. */
    boolean rule52Attempts(Report report) {
        return report.getAttempts() < 11;
    }

    /** REPORT_53: score > 9. */
    boolean rule53Score(Report report) {
        return report.getScore() > 9;
    }

    /** REPORT_54: amount > 250. */
    boolean rule54Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_55: ratePercent > 23.17. */
    boolean rule55RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.17")) > 0;
    }

    /** REPORT_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_57: priority >= 30. */
    boolean rule57Priority(Report report) {
        return report.getPriority() >= 30;
    }

    /** REPORT_58: term > 38. */
    boolean rule58Term(Report report) {
        return report.getTerm() > 38;
    }

    /** REPORT_59: feeAmount < 1000. */
    boolean rule59FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_60: attempts >= 22. */
    boolean rule60Attempts(Report report) {
        return report.getAttempts() >= 22;
    }

    /** REPORT_61: score < 28. */
    boolean rule61Score(Report report) {
        return report.getScore() < 28;
    }

    /** REPORT_62: amount < 10000. */
    boolean rule62Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_63: ratePercent > 6.95. */
    boolean rule63RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("6.95")) > 0;
    }

    /** REPORT_64: limitAmount > 250. */
    boolean rule64LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_65: priority > 18. */
    boolean rule65Priority(Report report) {
        return report.getPriority() > 18;
    }

    /** REPORT_66: term > 30. */
    boolean rule66Term(Report report) {
        return report.getTerm() > 30;
    }

    /** REPORT_67: feeAmount >= 10000. */
    boolean rule67FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_68: attempts >= 18. */
    boolean rule68Attempts(Report report) {
        return report.getAttempts() >= 18;
    }

    /** REPORT_69: score > 4. */
    boolean rule69Score(Report report) {
        return report.getScore() > 4;
    }

    /** REPORT_70: amount >= 500. */
    boolean rule70Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_71: ratePercent >= 21.28. */
    boolean rule71RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("21.28")) >= 0;
    }

    /** REPORT_72: limitAmount < 250. */
    boolean rule72LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_73: priority < 17. */
    boolean rule73Priority(Report report) {
        return report.getPriority() < 17;
    }

    /** REPORT_74: term < 17. */
    boolean rule74Term(Report report) {
        return report.getTerm() < 17;
    }

    /** REPORT_75: feeAmount < 10000. */
    boolean rule75FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_76: attempts < 26. */
    boolean rule76Attempts(Report report) {
        return report.getAttempts() < 26;
    }

    /** REPORT_77: score < 32. */
    boolean rule77Score(Report report) {
        return report.getScore() < 32;
    }

    /** REPORT_78: amount >= 5000. */
    boolean rule78Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_79: ratePercent >= 17.04. */
    boolean rule79RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("17.04")) >= 0;
    }

    /** REPORT_80: limitAmount < 250. */
    boolean rule80LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_81: priority > 9. */
    boolean rule81Priority(Report report) {
        return report.getPriority() > 9;
    }

    /** REPORT_82: term >= 23. */
    boolean rule82Term(Report report) {
        return report.getTerm() >= 23;
    }

    /** REPORT_83: feeAmount < 1000. */
    boolean rule83FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_84: attempts > 10. */
    boolean rule84Attempts(Report report) {
        return report.getAttempts() > 10;
    }

    /** REPORT_85: score < 3. */
    boolean rule85Score(Report report) {
        return report.getScore() < 3;
    }

    /** REPORT_86: amount < 500. */
    boolean rule86Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_87: ratePercent < 28.03. */
    boolean rule87RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("28.03")) < 0;
    }

    /** REPORT_88: limitAmount < 500. */
    boolean rule88LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_89: priority < 26. */
    boolean rule89Priority(Report report) {
        return report.getPriority() < 26;
    }

    /** REPORT_90: term >= 33. */
    boolean rule90Term(Report report) {
        return report.getTerm() >= 33;
    }

    /** REPORT_91: feeAmount >= 2500. */
    boolean rule91FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_92: attempts < 19. */
    boolean rule92Attempts(Report report) {
        return report.getAttempts() < 19;
    }

    /** REPORT_93: score >= 28. */
    boolean rule93Score(Report report) {
        return report.getScore() >= 28;
    }

    /** REPORT_94: amount >= 250. */
    boolean rule94Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_95: ratePercent > 1.55. */
    boolean rule95RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("1.55")) > 0;
    }

    /** REPORT_96: limitAmount < 5000. */
    boolean rule96LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_97: priority < 14. */
    boolean rule97Priority(Report report) {
        return report.getPriority() < 14;
    }

    /** REPORT_98: term >= 32. */
    boolean rule98Term(Report report) {
        return report.getTerm() >= 32;
    }
}
