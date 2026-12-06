package com.ovenstead.reporting.core.service;

import com.ovenstead.reporting.core.domain.Report;
import com.ovenstead.reporting.core.repository.ReportRepository;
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
        if (rule1FeeAmount(report)) {
            problems.add("REPORT_01");
        }
        if (rule2Priority(report)) {
            problems.add("REPORT_02");
        }
        if (rule3RatePercent(report)) {
            problems.add("REPORT_03");
        }
        if (rule4LimitAmount(report)) {
            problems.add("REPORT_04");
        }
        if (rule5Amount(report)) {
            problems.add("REPORT_05");
        }
        if (rule6Attempts(report)) {
            problems.add("REPORT_06");
        }
        if (rule7Term(report)) {
            problems.add("REPORT_07");
        }
        if (rule8Score(report)) {
            problems.add("REPORT_08");
        }
        if (rule9FeeAmount(report)) {
            problems.add("REPORT_09");
        }
        if (rule10Priority(report)) {
            problems.add("REPORT_10");
        }
        if (rule11RatePercent(report)) {
            problems.add("REPORT_11");
        }
        if (rule12LimitAmount(report)) {
            problems.add("REPORT_12");
        }
        if (rule13Amount(report)) {
            problems.add("REPORT_13");
        }
        if (rule14Attempts(report)) {
            problems.add("REPORT_14");
        }
        if (rule15Term(report)) {
            problems.add("REPORT_15");
        }
        if (rule16Score(report)) {
            problems.add("REPORT_16");
        }
        if (rule17FeeAmount(report)) {
            problems.add("REPORT_17");
        }
        if (rule18Priority(report)) {
            problems.add("REPORT_18");
        }
        if (rule19RatePercent(report)) {
            problems.add("REPORT_19");
        }
        if (rule20LimitAmount(report)) {
            problems.add("REPORT_20");
        }
        if (rule21Amount(report)) {
            problems.add("REPORT_21");
        }
        if (rule22Attempts(report)) {
            problems.add("REPORT_22");
        }
        if (rule23Term(report)) {
            problems.add("REPORT_23");
        }
        if (rule24Score(report)) {
            problems.add("REPORT_24");
        }
        if (rule25FeeAmount(report)) {
            problems.add("REPORT_25");
        }
        if (rule26Priority(report)) {
            problems.add("REPORT_26");
        }
        if (rule27RatePercent(report)) {
            problems.add("REPORT_27");
        }
        if (rule28LimitAmount(report)) {
            problems.add("REPORT_28");
        }
        if (rule29Amount(report)) {
            problems.add("REPORT_29");
        }
        if (rule30Attempts(report)) {
            problems.add("REPORT_30");
        }
        if (rule31Term(report)) {
            problems.add("REPORT_31");
        }
        if (rule32Score(report)) {
            problems.add("REPORT_32");
        }
        if (rule33FeeAmount(report)) {
            problems.add("REPORT_33");
        }
        if (rule34Priority(report)) {
            problems.add("REPORT_34");
        }
        if (rule35RatePercent(report)) {
            problems.add("REPORT_35");
        }
        if (rule36LimitAmount(report)) {
            problems.add("REPORT_36");
        }
        if (rule37Amount(report)) {
            problems.add("REPORT_37");
        }
        if (rule38Attempts(report)) {
            problems.add("REPORT_38");
        }
        if (rule39Term(report)) {
            problems.add("REPORT_39");
        }
        if (rule40Score(report)) {
            problems.add("REPORT_40");
        }
        if (rule41FeeAmount(report)) {
            problems.add("REPORT_41");
        }
        if (rule42Priority(report)) {
            problems.add("REPORT_42");
        }
        if (rule43RatePercent(report)) {
            problems.add("REPORT_43");
        }
        if (rule44LimitAmount(report)) {
            problems.add("REPORT_44");
        }
        if (rule45Amount(report)) {
            problems.add("REPORT_45");
        }
        if (rule46Attempts(report)) {
            problems.add("REPORT_46");
        }
        if (rule47Term(report)) {
            problems.add("REPORT_47");
        }
        if (rule48Score(report)) {
            problems.add("REPORT_48");
        }
        if (rule49FeeAmount(report)) {
            problems.add("REPORT_49");
        }
        if (rule50Priority(report)) {
            problems.add("REPORT_50");
        }
        if (rule51RatePercent(report)) {
            problems.add("REPORT_51");
        }
        if (rule52LimitAmount(report)) {
            problems.add("REPORT_52");
        }
        if (rule53Amount(report)) {
            problems.add("REPORT_53");
        }
        if (rule54Attempts(report)) {
            problems.add("REPORT_54");
        }
        if (rule55Term(report)) {
            problems.add("REPORT_55");
        }
        if (rule56Score(report)) {
            problems.add("REPORT_56");
        }
        if (rule57FeeAmount(report)) {
            problems.add("REPORT_57");
        }
        if (rule58Priority(report)) {
            problems.add("REPORT_58");
        }
        if (rule59RatePercent(report)) {
            problems.add("REPORT_59");
        }
        if (rule60LimitAmount(report)) {
            problems.add("REPORT_60");
        }
        if (rule61Amount(report)) {
            problems.add("REPORT_61");
        }
        if (rule62Attempts(report)) {
            problems.add("REPORT_62");
        }
        if (rule63Term(report)) {
            problems.add("REPORT_63");
        }
        if (rule64Score(report)) {
            problems.add("REPORT_64");
        }
        if (rule65FeeAmount(report)) {
            problems.add("REPORT_65");
        }
        if (rule66Priority(report)) {
            problems.add("REPORT_66");
        }
        if (rule67RatePercent(report)) {
            problems.add("REPORT_67");
        }
        if (rule68LimitAmount(report)) {
            problems.add("REPORT_68");
        }
        if (rule69Amount(report)) {
            problems.add("REPORT_69");
        }
        if (rule70Attempts(report)) {
            problems.add("REPORT_70");
        }
        if (rule71Term(report)) {
            problems.add("REPORT_71");
        }
        if (rule72Score(report)) {
            problems.add("REPORT_72");
        }
        if (rule73FeeAmount(report)) {
            problems.add("REPORT_73");
        }
        if (rule74Priority(report)) {
            problems.add("REPORT_74");
        }
        if (rule75RatePercent(report)) {
            problems.add("REPORT_75");
        }
        if (rule76LimitAmount(report)) {
            problems.add("REPORT_76");
        }
        if (rule77Amount(report)) {
            problems.add("REPORT_77");
        }
        if (rule78Attempts(report)) {
            problems.add("REPORT_78");
        }
        if (rule79Term(report)) {
            problems.add("REPORT_79");
        }
        if (rule80Score(report)) {
            problems.add("REPORT_80");
        }
        if (rule81FeeAmount(report)) {
            problems.add("REPORT_81");
        }
        if (rule82Priority(report)) {
            problems.add("REPORT_82");
        }
        if (rule83RatePercent(report)) {
            problems.add("REPORT_83");
        }
        if (rule84LimitAmount(report)) {
            problems.add("REPORT_84");
        }
        if (rule85Amount(report)) {
            problems.add("REPORT_85");
        }
        if (rule86Attempts(report)) {
            problems.add("REPORT_86");
        }
        if (rule87Term(report)) {
            problems.add("REPORT_87");
        }
        if (rule88Score(report)) {
            problems.add("REPORT_88");
        }
        if (rule89FeeAmount(report)) {
            problems.add("REPORT_89");
        }
        if (rule90Priority(report)) {
            problems.add("REPORT_90");
        }
        if (rule91RatePercent(report)) {
            problems.add("REPORT_91");
        }
        if (rule92LimitAmount(report)) {
            problems.add("REPORT_92");
        }
        if (rule93Amount(report)) {
            problems.add("REPORT_93");
        }
        if (rule94Attempts(report)) {
            problems.add("REPORT_94");
        }
        if (rule95Term(report)) {
            problems.add("REPORT_95");
        }
        if (rule96Score(report)) {
            problems.add("REPORT_96");
        }
        if (rule97FeeAmount(report)) {
            problems.add("REPORT_97");
        }
        return problems;
    }

    /** REPORT_01: feeAmount < 2500. */
    boolean rule1FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_02: priority < 15. */
    boolean rule2Priority(Report report) {
        return report.getPriority() < 15;
    }

    /** REPORT_03: ratePercent >= 8.65. */
    boolean rule3RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("8.65")) >= 0;
    }

    /** REPORT_04: limitAmount < 5000. */
    boolean rule4LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_05: amount < 250. */
    boolean rule5Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_06: attempts < 2. */
    boolean rule6Attempts(Report report) {
        return report.getAttempts() < 2;
    }

    /** REPORT_07: term > 39. */
    boolean rule7Term(Report report) {
        return report.getTerm() > 39;
    }

    /** REPORT_08: score < 8. */
    boolean rule8Score(Report report) {
        return report.getScore() < 8;
    }

    /** REPORT_09: feeAmount < 250. */
    boolean rule9FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_10: priority < 39. */
    boolean rule10Priority(Report report) {
        return report.getPriority() < 39;
    }

    /** REPORT_11: ratePercent >= 24.02. */
    boolean rule11RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("24.02")) >= 0;
    }

    /** REPORT_12: limitAmount < 250. */
    boolean rule12LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_13: amount > 250. */
    boolean rule13Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_14: attempts >= 29. */
    boolean rule14Attempts(Report report) {
        return report.getAttempts() >= 29;
    }

    /** REPORT_15: term > 16. */
    boolean rule15Term(Report report) {
        return report.getTerm() > 16;
    }

    /** REPORT_16: score > 35. */
    boolean rule16Score(Report report) {
        return report.getScore() > 35;
    }

    /** REPORT_17: feeAmount > 10000. */
    boolean rule17FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_18: priority > 23. */
    boolean rule18Priority(Report report) {
        return report.getPriority() > 23;
    }

    /** REPORT_19: ratePercent < 28.32. */
    boolean rule19RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("28.32")) < 0;
    }

    /** REPORT_20: limitAmount >= 2500. */
    boolean rule20LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_21: amount >= 5000. */
    boolean rule21Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_22: attempts < 32. */
    boolean rule22Attempts(Report report) {
        return report.getAttempts() < 32;
    }

    /** REPORT_23: term >= 10. */
    boolean rule23Term(Report report) {
        return report.getTerm() >= 10;
    }

    /** REPORT_24: score > 17. */
    boolean rule24Score(Report report) {
        return report.getScore() > 17;
    }

    /** REPORT_25: feeAmount < 5000. */
    boolean rule25FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_26: priority < 32. */
    boolean rule26Priority(Report report) {
        return report.getPriority() < 32;
    }

    /** REPORT_27: ratePercent < 18.53. */
    boolean rule27RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("18.53")) < 0;
    }

    /** REPORT_28: limitAmount < 10000. */
    boolean rule28LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_29: amount < 25000. */
    boolean rule29Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_30: attempts < 6. */
    boolean rule30Attempts(Report report) {
        return report.getAttempts() < 6;
    }

    /** REPORT_31: term < 37. */
    boolean rule31Term(Report report) {
        return report.getTerm() < 37;
    }

    /** REPORT_32: score >= 10. */
    boolean rule32Score(Report report) {
        return report.getScore() >= 10;
    }

    /** REPORT_33: feeAmount < 5000. */
    boolean rule33FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_34: priority < 9. */
    boolean rule34Priority(Report report) {
        return report.getPriority() < 9;
    }

    /** REPORT_35: ratePercent >= 8.14. */
    boolean rule35RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("8.14")) >= 0;
    }

    /** REPORT_36: limitAmount > 250. */
    boolean rule36LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_37: amount > 5000. */
    boolean rule37Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_38: attempts < 37. */
    boolean rule38Attempts(Report report) {
        return report.getAttempts() < 37;
    }

    /** REPORT_39: term > 17. */
    boolean rule39Term(Report report) {
        return report.getTerm() > 17;
    }

    /** REPORT_40: score >= 18. */
    boolean rule40Score(Report report) {
        return report.getScore() >= 18;
    }

    /** REPORT_41: feeAmount < 250. */
    boolean rule41FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_42: priority > 19. */
    boolean rule42Priority(Report report) {
        return report.getPriority() > 19;
    }

    /** REPORT_43: ratePercent < 25.11. */
    boolean rule43RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("25.11")) < 0;
    }

    /** REPORT_44: limitAmount < 10000. */
    boolean rule44LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_45: amount < 500. */
    boolean rule45Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_46: attempts >= 6. */
    boolean rule46Attempts(Report report) {
        return report.getAttempts() >= 6;
    }

    /** REPORT_47: term > 32. */
    boolean rule47Term(Report report) {
        return report.getTerm() > 32;
    }

    /** REPORT_48: score < 5. */
    boolean rule48Score(Report report) {
        return report.getScore() < 5;
    }

    /** REPORT_49: feeAmount > 250. */
    boolean rule49FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_50: priority < 37. */
    boolean rule50Priority(Report report) {
        return report.getPriority() < 37;
    }

    /** REPORT_51: ratePercent > 28.63. */
    boolean rule51RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("28.63")) > 0;
    }

    /** REPORT_52: limitAmount > 500. */
    boolean rule52LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_53: amount >= 250. */
    boolean rule53Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_54: attempts > 29. */
    boolean rule54Attempts(Report report) {
        return report.getAttempts() > 29;
    }

    /** REPORT_55: term >= 5. */
    boolean rule55Term(Report report) {
        return report.getTerm() >= 5;
    }

    /** REPORT_56: score < 21. */
    boolean rule56Score(Report report) {
        return report.getScore() < 21;
    }

    /** REPORT_57: feeAmount > 250. */
    boolean rule57FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_58: priority >= 8. */
    boolean rule58Priority(Report report) {
        return report.getPriority() >= 8;
    }

    /** REPORT_59: ratePercent < 5.1. */
    boolean rule59RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("5.1")) < 0;
    }

    /** REPORT_60: limitAmount > 2500. */
    boolean rule60LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_61: amount >= 250. */
    boolean rule61Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_62: attempts < 26. */
    boolean rule62Attempts(Report report) {
        return report.getAttempts() < 26;
    }

    /** REPORT_63: term > 34. */
    boolean rule63Term(Report report) {
        return report.getTerm() > 34;
    }

    /** REPORT_64: score < 9. */
    boolean rule64Score(Report report) {
        return report.getScore() < 9;
    }

    /** REPORT_65: feeAmount < 1000. */
    boolean rule65FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_66: priority >= 23. */
    boolean rule66Priority(Report report) {
        return report.getPriority() >= 23;
    }

    /** REPORT_67: ratePercent > 21.22. */
    boolean rule67RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("21.22")) > 0;
    }

    /** REPORT_68: limitAmount >= 1000. */
    boolean rule68LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_69: amount > 10000. */
    boolean rule69Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_70: attempts >= 7. */
    boolean rule70Attempts(Report report) {
        return report.getAttempts() >= 7;
    }

    /** REPORT_71: term >= 28. */
    boolean rule71Term(Report report) {
        return report.getTerm() >= 28;
    }

    /** REPORT_72: score > 10. */
    boolean rule72Score(Report report) {
        return report.getScore() > 10;
    }

    /** REPORT_73: feeAmount >= 25000. */
    boolean rule73FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_74: priority < 35. */
    boolean rule74Priority(Report report) {
        return report.getPriority() < 35;
    }

    /** REPORT_75: ratePercent >= 12.7. */
    boolean rule75RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("12.7")) >= 0;
    }

    /** REPORT_76: limitAmount >= 2500. */
    boolean rule76LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_77: amount < 5000. */
    boolean rule77Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_78: attempts > 20. */
    boolean rule78Attempts(Report report) {
        return report.getAttempts() > 20;
    }

    /** REPORT_79: term > 19. */
    boolean rule79Term(Report report) {
        return report.getTerm() > 19;
    }

    /** REPORT_80: score >= 34. */
    boolean rule80Score(Report report) {
        return report.getScore() >= 34;
    }

    /** REPORT_81: feeAmount > 25000. */
    boolean rule81FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_82: priority >= 40. */
    boolean rule82Priority(Report report) {
        return report.getPriority() >= 40;
    }

    /** REPORT_83: ratePercent < 18.15. */
    boolean rule83RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("18.15")) < 0;
    }

    /** REPORT_84: limitAmount >= 1000. */
    boolean rule84LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPORT_85: amount < 1000. */
    boolean rule85Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_86: attempts < 22. */
    boolean rule86Attempts(Report report) {
        return report.getAttempts() < 22;
    }

    /** REPORT_87: term < 35. */
    boolean rule87Term(Report report) {
        return report.getTerm() < 35;
    }

    /** REPORT_88: score > 25. */
    boolean rule88Score(Report report) {
        return report.getScore() > 25;
    }

    /** REPORT_89: feeAmount < 5000. */
    boolean rule89FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_90: priority > 2. */
    boolean rule90Priority(Report report) {
        return report.getPriority() > 2;
    }

    /** REPORT_91: ratePercent >= 2.2. */
    boolean rule91RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("2.2")) >= 0;
    }

    /** REPORT_92: limitAmount > 250. */
    boolean rule92LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_93: amount < 1000. */
    boolean rule93Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_94: attempts < 14. */
    boolean rule94Attempts(Report report) {
        return report.getAttempts() < 14;
    }

    /** REPORT_95: term < 39. */
    boolean rule95Term(Report report) {
        return report.getTerm() < 39;
    }

    /** REPORT_96: score < 26. */
    boolean rule96Score(Report report) {
        return report.getScore() < 26;
    }

    /** REPORT_97: feeAmount > 10000. */
    boolean rule97FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
