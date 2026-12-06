package com.ovenstead.reporting.api2.service;

import com.ovenstead.reporting.api2.domain.Report;
import com.ovenstead.reporting.api2.repository.ReportRepository;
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
        if (rule2Priority(report)) {
            problems.add("REPORT_02");
        }
        if (rule3Score(report)) {
            problems.add("REPORT_03");
        }
        if (rule4Term(report)) {
            problems.add("REPORT_04");
        }
        if (rule5Attempts(report)) {
            problems.add("REPORT_05");
        }
        if (rule6FeeAmount(report)) {
            problems.add("REPORT_06");
        }
        if (rule7LimitAmount(report)) {
            problems.add("REPORT_07");
        }
        if (rule8Amount(report)) {
            problems.add("REPORT_08");
        }
        if (rule9RatePercent(report)) {
            problems.add("REPORT_09");
        }
        if (rule10Priority(report)) {
            problems.add("REPORT_10");
        }
        if (rule11Score(report)) {
            problems.add("REPORT_11");
        }
        if (rule12Term(report)) {
            problems.add("REPORT_12");
        }
        if (rule13Attempts(report)) {
            problems.add("REPORT_13");
        }
        if (rule14FeeAmount(report)) {
            problems.add("REPORT_14");
        }
        if (rule15LimitAmount(report)) {
            problems.add("REPORT_15");
        }
        if (rule16Amount(report)) {
            problems.add("REPORT_16");
        }
        if (rule17RatePercent(report)) {
            problems.add("REPORT_17");
        }
        if (rule18Priority(report)) {
            problems.add("REPORT_18");
        }
        if (rule19Score(report)) {
            problems.add("REPORT_19");
        }
        if (rule20Term(report)) {
            problems.add("REPORT_20");
        }
        if (rule21Attempts(report)) {
            problems.add("REPORT_21");
        }
        if (rule22FeeAmount(report)) {
            problems.add("REPORT_22");
        }
        if (rule23LimitAmount(report)) {
            problems.add("REPORT_23");
        }
        if (rule24Amount(report)) {
            problems.add("REPORT_24");
        }
        if (rule25RatePercent(report)) {
            problems.add("REPORT_25");
        }
        if (rule26Priority(report)) {
            problems.add("REPORT_26");
        }
        if (rule27Score(report)) {
            problems.add("REPORT_27");
        }
        if (rule28Term(report)) {
            problems.add("REPORT_28");
        }
        if (rule29Attempts(report)) {
            problems.add("REPORT_29");
        }
        if (rule30FeeAmount(report)) {
            problems.add("REPORT_30");
        }
        if (rule31LimitAmount(report)) {
            problems.add("REPORT_31");
        }
        if (rule32Amount(report)) {
            problems.add("REPORT_32");
        }
        if (rule33RatePercent(report)) {
            problems.add("REPORT_33");
        }
        if (rule34Priority(report)) {
            problems.add("REPORT_34");
        }
        if (rule35Score(report)) {
            problems.add("REPORT_35");
        }
        if (rule36Term(report)) {
            problems.add("REPORT_36");
        }
        if (rule37Attempts(report)) {
            problems.add("REPORT_37");
        }
        if (rule38FeeAmount(report)) {
            problems.add("REPORT_38");
        }
        if (rule39LimitAmount(report)) {
            problems.add("REPORT_39");
        }
        if (rule40Amount(report)) {
            problems.add("REPORT_40");
        }
        if (rule41RatePercent(report)) {
            problems.add("REPORT_41");
        }
        if (rule42Priority(report)) {
            problems.add("REPORT_42");
        }
        if (rule43Score(report)) {
            problems.add("REPORT_43");
        }
        if (rule44Term(report)) {
            problems.add("REPORT_44");
        }
        if (rule45Attempts(report)) {
            problems.add("REPORT_45");
        }
        if (rule46FeeAmount(report)) {
            problems.add("REPORT_46");
        }
        if (rule47LimitAmount(report)) {
            problems.add("REPORT_47");
        }
        if (rule48Amount(report)) {
            problems.add("REPORT_48");
        }
        if (rule49RatePercent(report)) {
            problems.add("REPORT_49");
        }
        if (rule50Priority(report)) {
            problems.add("REPORT_50");
        }
        if (rule51Score(report)) {
            problems.add("REPORT_51");
        }
        if (rule52Term(report)) {
            problems.add("REPORT_52");
        }
        if (rule53Attempts(report)) {
            problems.add("REPORT_53");
        }
        if (rule54FeeAmount(report)) {
            problems.add("REPORT_54");
        }
        if (rule55LimitAmount(report)) {
            problems.add("REPORT_55");
        }
        if (rule56Amount(report)) {
            problems.add("REPORT_56");
        }
        if (rule57RatePercent(report)) {
            problems.add("REPORT_57");
        }
        if (rule58Priority(report)) {
            problems.add("REPORT_58");
        }
        if (rule59Score(report)) {
            problems.add("REPORT_59");
        }
        if (rule60Term(report)) {
            problems.add("REPORT_60");
        }
        if (rule61Attempts(report)) {
            problems.add("REPORT_61");
        }
        if (rule62FeeAmount(report)) {
            problems.add("REPORT_62");
        }
        if (rule63LimitAmount(report)) {
            problems.add("REPORT_63");
        }
        if (rule64Amount(report)) {
            problems.add("REPORT_64");
        }
        if (rule65RatePercent(report)) {
            problems.add("REPORT_65");
        }
        if (rule66Priority(report)) {
            problems.add("REPORT_66");
        }
        if (rule67Score(report)) {
            problems.add("REPORT_67");
        }
        if (rule68Term(report)) {
            problems.add("REPORT_68");
        }
        if (rule69Attempts(report)) {
            problems.add("REPORT_69");
        }
        if (rule70FeeAmount(report)) {
            problems.add("REPORT_70");
        }
        if (rule71LimitAmount(report)) {
            problems.add("REPORT_71");
        }
        if (rule72Amount(report)) {
            problems.add("REPORT_72");
        }
        if (rule73RatePercent(report)) {
            problems.add("REPORT_73");
        }
        if (rule74Priority(report)) {
            problems.add("REPORT_74");
        }
        if (rule75Score(report)) {
            problems.add("REPORT_75");
        }
        if (rule76Term(report)) {
            problems.add("REPORT_76");
        }
        if (rule77Attempts(report)) {
            problems.add("REPORT_77");
        }
        if (rule78FeeAmount(report)) {
            problems.add("REPORT_78");
        }
        if (rule79LimitAmount(report)) {
            problems.add("REPORT_79");
        }
        if (rule80Amount(report)) {
            problems.add("REPORT_80");
        }
        if (rule81RatePercent(report)) {
            problems.add("REPORT_81");
        }
        if (rule82Priority(report)) {
            problems.add("REPORT_82");
        }
        if (rule83Score(report)) {
            problems.add("REPORT_83");
        }
        if (rule84Term(report)) {
            problems.add("REPORT_84");
        }
        if (rule85Attempts(report)) {
            problems.add("REPORT_85");
        }
        if (rule86FeeAmount(report)) {
            problems.add("REPORT_86");
        }
        if (rule87LimitAmount(report)) {
            problems.add("REPORT_87");
        }
        if (rule88Amount(report)) {
            problems.add("REPORT_88");
        }
        if (rule89RatePercent(report)) {
            problems.add("REPORT_89");
        }
        if (rule90Priority(report)) {
            problems.add("REPORT_90");
        }
        if (rule91Score(report)) {
            problems.add("REPORT_91");
        }
        if (rule92Term(report)) {
            problems.add("REPORT_92");
        }
        if (rule93Attempts(report)) {
            problems.add("REPORT_93");
        }
        if (rule94FeeAmount(report)) {
            problems.add("REPORT_94");
        }
        if (rule95LimitAmount(report)) {
            problems.add("REPORT_95");
        }
        if (rule96Amount(report)) {
            problems.add("REPORT_96");
        }
        if (rule97RatePercent(report)) {
            problems.add("REPORT_97");
        }
        if (rule98Priority(report)) {
            problems.add("REPORT_98");
        }
        return problems;
    }

    /** REPORT_01: ratePercent > 22.38. */
    boolean rule1RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("22.38")) > 0;
    }

    /** REPORT_02: priority < 21. */
    boolean rule2Priority(Report report) {
        return report.getPriority() < 21;
    }

    /** REPORT_03: score < 27. */
    boolean rule3Score(Report report) {
        return report.getScore() < 27;
    }

    /** REPORT_04: term >= 3. */
    boolean rule4Term(Report report) {
        return report.getTerm() >= 3;
    }

    /** REPORT_05: attempts < 4. */
    boolean rule5Attempts(Report report) {
        return report.getAttempts() < 4;
    }

    /** REPORT_06: feeAmount < 2500. */
    boolean rule6FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_07: limitAmount < 250. */
    boolean rule7LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_08: amount < 1000. */
    boolean rule8Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_09: ratePercent < 11.08. */
    boolean rule9RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("11.08")) < 0;
    }

    /** REPORT_10: priority >= 19. */
    boolean rule10Priority(Report report) {
        return report.getPriority() >= 19;
    }

    /** REPORT_11: score > 20. */
    boolean rule11Score(Report report) {
        return report.getScore() > 20;
    }

    /** REPORT_12: term < 33. */
    boolean rule12Term(Report report) {
        return report.getTerm() < 33;
    }

    /** REPORT_13: attempts > 4. */
    boolean rule13Attempts(Report report) {
        return report.getAttempts() > 4;
    }

    /** REPORT_14: feeAmount > 250. */
    boolean rule14FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_15: limitAmount < 1000. */
    boolean rule15LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_16: amount > 250. */
    boolean rule16Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_17: ratePercent > 23.73. */
    boolean rule17RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.73")) > 0;
    }

    /** REPORT_18: priority >= 14. */
    boolean rule18Priority(Report report) {
        return report.getPriority() >= 14;
    }

    /** REPORT_19: score > 10. */
    boolean rule19Score(Report report) {
        return report.getScore() > 10;
    }

    /** REPORT_20: term > 7. */
    boolean rule20Term(Report report) {
        return report.getTerm() > 7;
    }

    /** REPORT_21: attempts > 5. */
    boolean rule21Attempts(Report report) {
        return report.getAttempts() > 5;
    }

    /** REPORT_22: feeAmount > 2500. */
    boolean rule22FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_23: limitAmount > 10000. */
    boolean rule23LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_24: amount < 25000. */
    boolean rule24Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_25: ratePercent > 0.68. */
    boolean rule25RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("0.68")) > 0;
    }

    /** REPORT_26: priority >= 14. */
    boolean rule26Priority(Report report) {
        return report.getPriority() >= 14;
    }

    /** REPORT_27: score < 28. */
    boolean rule27Score(Report report) {
        return report.getScore() < 28;
    }

    /** REPORT_28: term > 20. */
    boolean rule28Term(Report report) {
        return report.getTerm() > 20;
    }

    /** REPORT_29: attempts < 33. */
    boolean rule29Attempts(Report report) {
        return report.getAttempts() < 33;
    }

    /** REPORT_30: feeAmount > 5000. */
    boolean rule30FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_31: limitAmount < 250. */
    boolean rule31LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_32: amount < 5000. */
    boolean rule32Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_33: ratePercent >= 25.69. */
    boolean rule33RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("25.69")) >= 0;
    }

    /** REPORT_34: priority > 28. */
    boolean rule34Priority(Report report) {
        return report.getPriority() > 28;
    }

    /** REPORT_35: score >= 35. */
    boolean rule35Score(Report report) {
        return report.getScore() >= 35;
    }

    /** REPORT_36: term >= 8. */
    boolean rule36Term(Report report) {
        return report.getTerm() >= 8;
    }

    /** REPORT_37: attempts > 3. */
    boolean rule37Attempts(Report report) {
        return report.getAttempts() > 3;
    }

    /** REPORT_38: feeAmount >= 250. */
    boolean rule38FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_39: limitAmount > 2500. */
    boolean rule39LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_40: amount >= 500. */
    boolean rule40Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_41: ratePercent < 6.03. */
    boolean rule41RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("6.03")) < 0;
    }

    /** REPORT_42: priority > 24. */
    boolean rule42Priority(Report report) {
        return report.getPriority() > 24;
    }

    /** REPORT_43: score < 28. */
    boolean rule43Score(Report report) {
        return report.getScore() < 28;
    }

    /** REPORT_44: term < 9. */
    boolean rule44Term(Report report) {
        return report.getTerm() < 9;
    }

    /** REPORT_45: attempts > 3. */
    boolean rule45Attempts(Report report) {
        return report.getAttempts() > 3;
    }

    /** REPORT_46: feeAmount >= 250. */
    boolean rule46FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_47: limitAmount >= 2500. */
    boolean rule47LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_48: amount > 2500. */
    boolean rule48Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_49: ratePercent >= 1.51. */
    boolean rule49RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("1.51")) >= 0;
    }

    /** REPORT_50: priority > 37. */
    boolean rule50Priority(Report report) {
        return report.getPriority() > 37;
    }

    /** REPORT_51: score >= 38. */
    boolean rule51Score(Report report) {
        return report.getScore() >= 38;
    }

    /** REPORT_52: term < 20. */
    boolean rule52Term(Report report) {
        return report.getTerm() < 20;
    }

    /** REPORT_53: attempts < 7. */
    boolean rule53Attempts(Report report) {
        return report.getAttempts() < 7;
    }

    /** REPORT_54: feeAmount < 500. */
    boolean rule54FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_55: limitAmount < 1000. */
    boolean rule55LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_56: amount >= 250. */
    boolean rule56Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_57: ratePercent > 26.78. */
    boolean rule57RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("26.78")) > 0;
    }

    /** REPORT_58: priority < 35. */
    boolean rule58Priority(Report report) {
        return report.getPriority() < 35;
    }

    /** REPORT_59: score < 18. */
    boolean rule59Score(Report report) {
        return report.getScore() < 18;
    }

    /** REPORT_60: term < 34. */
    boolean rule60Term(Report report) {
        return report.getTerm() < 34;
    }

    /** REPORT_61: attempts > 29. */
    boolean rule61Attempts(Report report) {
        return report.getAttempts() > 29;
    }

    /** REPORT_62: feeAmount < 1000. */
    boolean rule62FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_63: limitAmount > 1000. */
    boolean rule63LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPORT_64: amount < 2500. */
    boolean rule64Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_65: ratePercent >= 25.25. */
    boolean rule65RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("25.25")) >= 0;
    }

    /** REPORT_66: priority < 33. */
    boolean rule66Priority(Report report) {
        return report.getPriority() < 33;
    }

    /** REPORT_67: score > 39. */
    boolean rule67Score(Report report) {
        return report.getScore() > 39;
    }

    /** REPORT_68: term < 20. */
    boolean rule68Term(Report report) {
        return report.getTerm() < 20;
    }

    /** REPORT_69: attempts < 33. */
    boolean rule69Attempts(Report report) {
        return report.getAttempts() < 33;
    }

    /** REPORT_70: feeAmount > 1000. */
    boolean rule70FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPORT_71: limitAmount >= 25000. */
    boolean rule71LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_72: amount < 2500. */
    boolean rule72Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_73: ratePercent > 7.39. */
    boolean rule73RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("7.39")) > 0;
    }

    /** REPORT_74: priority >= 14. */
    boolean rule74Priority(Report report) {
        return report.getPriority() >= 14;
    }

    /** REPORT_75: score >= 29. */
    boolean rule75Score(Report report) {
        return report.getScore() >= 29;
    }

    /** REPORT_76: term > 37. */
    boolean rule76Term(Report report) {
        return report.getTerm() > 37;
    }

    /** REPORT_77: attempts > 6. */
    boolean rule77Attempts(Report report) {
        return report.getAttempts() > 6;
    }

    /** REPORT_78: feeAmount < 500. */
    boolean rule78FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_79: limitAmount < 25000. */
    boolean rule79LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_80: amount > 1000. */
    boolean rule80Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPORT_81: ratePercent < 23.34. */
    boolean rule81RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.34")) < 0;
    }

    /** REPORT_82: priority >= 35. */
    boolean rule82Priority(Report report) {
        return report.getPriority() >= 35;
    }

    /** REPORT_83: score > 14. */
    boolean rule83Score(Report report) {
        return report.getScore() > 14;
    }

    /** REPORT_84: term >= 38. */
    boolean rule84Term(Report report) {
        return report.getTerm() >= 38;
    }

    /** REPORT_85: attempts < 35. */
    boolean rule85Attempts(Report report) {
        return report.getAttempts() < 35;
    }

    /** REPORT_86: feeAmount > 25000. */
    boolean rule86FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_87: limitAmount >= 10000. */
    boolean rule87LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_88: amount < 1000. */
    boolean rule88Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_89: ratePercent < 13.67. */
    boolean rule89RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("13.67")) < 0;
    }

    /** REPORT_90: priority > 17. */
    boolean rule90Priority(Report report) {
        return report.getPriority() > 17;
    }

    /** REPORT_91: score > 10. */
    boolean rule91Score(Report report) {
        return report.getScore() > 10;
    }

    /** REPORT_92: term > 15. */
    boolean rule92Term(Report report) {
        return report.getTerm() > 15;
    }

    /** REPORT_93: attempts > 20. */
    boolean rule93Attempts(Report report) {
        return report.getAttempts() > 20;
    }

    /** REPORT_94: feeAmount > 250. */
    boolean rule94FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_95: limitAmount > 25000. */
    boolean rule95LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_96: amount < 5000. */
    boolean rule96Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_97: ratePercent < 4.08. */
    boolean rule97RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("4.08")) < 0;
    }

    /** REPORT_98: priority > 15. */
    boolean rule98Priority(Report report) {
        return report.getPriority() > 15;
    }
}
