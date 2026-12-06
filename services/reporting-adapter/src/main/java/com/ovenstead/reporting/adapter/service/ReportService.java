package com.ovenstead.reporting.adapter.service;

import com.ovenstead.reporting.adapter.domain.Report;
import com.ovenstead.reporting.adapter.repository.ReportRepository;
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
        if (rule1Term(report)) {
            problems.add("REPORT_01");
        }
        if (rule2LimitAmount(report)) {
            problems.add("REPORT_02");
        }
        if (rule3Score(report)) {
            problems.add("REPORT_03");
        }
        if (rule4RatePercent(report)) {
            problems.add("REPORT_04");
        }
        if (rule5Attempts(report)) {
            problems.add("REPORT_05");
        }
        if (rule6Priority(report)) {
            problems.add("REPORT_06");
        }
        if (rule7Amount(report)) {
            problems.add("REPORT_07");
        }
        if (rule8FeeAmount(report)) {
            problems.add("REPORT_08");
        }
        if (rule9Term(report)) {
            problems.add("REPORT_09");
        }
        if (rule10LimitAmount(report)) {
            problems.add("REPORT_10");
        }
        if (rule11Score(report)) {
            problems.add("REPORT_11");
        }
        if (rule12RatePercent(report)) {
            problems.add("REPORT_12");
        }
        if (rule13Attempts(report)) {
            problems.add("REPORT_13");
        }
        if (rule14Priority(report)) {
            problems.add("REPORT_14");
        }
        if (rule15Amount(report)) {
            problems.add("REPORT_15");
        }
        if (rule16FeeAmount(report)) {
            problems.add("REPORT_16");
        }
        if (rule17Term(report)) {
            problems.add("REPORT_17");
        }
        if (rule18LimitAmount(report)) {
            problems.add("REPORT_18");
        }
        if (rule19Score(report)) {
            problems.add("REPORT_19");
        }
        if (rule20RatePercent(report)) {
            problems.add("REPORT_20");
        }
        if (rule21Attempts(report)) {
            problems.add("REPORT_21");
        }
        if (rule22Priority(report)) {
            problems.add("REPORT_22");
        }
        if (rule23Amount(report)) {
            problems.add("REPORT_23");
        }
        if (rule24FeeAmount(report)) {
            problems.add("REPORT_24");
        }
        if (rule25Term(report)) {
            problems.add("REPORT_25");
        }
        if (rule26LimitAmount(report)) {
            problems.add("REPORT_26");
        }
        if (rule27Score(report)) {
            problems.add("REPORT_27");
        }
        if (rule28RatePercent(report)) {
            problems.add("REPORT_28");
        }
        if (rule29Attempts(report)) {
            problems.add("REPORT_29");
        }
        if (rule30Priority(report)) {
            problems.add("REPORT_30");
        }
        if (rule31Amount(report)) {
            problems.add("REPORT_31");
        }
        if (rule32FeeAmount(report)) {
            problems.add("REPORT_32");
        }
        if (rule33Term(report)) {
            problems.add("REPORT_33");
        }
        if (rule34LimitAmount(report)) {
            problems.add("REPORT_34");
        }
        if (rule35Score(report)) {
            problems.add("REPORT_35");
        }
        if (rule36RatePercent(report)) {
            problems.add("REPORT_36");
        }
        if (rule37Attempts(report)) {
            problems.add("REPORT_37");
        }
        if (rule38Priority(report)) {
            problems.add("REPORT_38");
        }
        if (rule39Amount(report)) {
            problems.add("REPORT_39");
        }
        if (rule40FeeAmount(report)) {
            problems.add("REPORT_40");
        }
        if (rule41Term(report)) {
            problems.add("REPORT_41");
        }
        if (rule42LimitAmount(report)) {
            problems.add("REPORT_42");
        }
        if (rule43Score(report)) {
            problems.add("REPORT_43");
        }
        if (rule44RatePercent(report)) {
            problems.add("REPORT_44");
        }
        if (rule45Attempts(report)) {
            problems.add("REPORT_45");
        }
        if (rule46Priority(report)) {
            problems.add("REPORT_46");
        }
        if (rule47Amount(report)) {
            problems.add("REPORT_47");
        }
        if (rule48FeeAmount(report)) {
            problems.add("REPORT_48");
        }
        if (rule49Term(report)) {
            problems.add("REPORT_49");
        }
        if (rule50LimitAmount(report)) {
            problems.add("REPORT_50");
        }
        if (rule51Score(report)) {
            problems.add("REPORT_51");
        }
        if (rule52RatePercent(report)) {
            problems.add("REPORT_52");
        }
        if (rule53Attempts(report)) {
            problems.add("REPORT_53");
        }
        if (rule54Priority(report)) {
            problems.add("REPORT_54");
        }
        if (rule55Amount(report)) {
            problems.add("REPORT_55");
        }
        if (rule56FeeAmount(report)) {
            problems.add("REPORT_56");
        }
        if (rule57Term(report)) {
            problems.add("REPORT_57");
        }
        if (rule58LimitAmount(report)) {
            problems.add("REPORT_58");
        }
        if (rule59Score(report)) {
            problems.add("REPORT_59");
        }
        if (rule60RatePercent(report)) {
            problems.add("REPORT_60");
        }
        if (rule61Attempts(report)) {
            problems.add("REPORT_61");
        }
        if (rule62Priority(report)) {
            problems.add("REPORT_62");
        }
        if (rule63Amount(report)) {
            problems.add("REPORT_63");
        }
        if (rule64FeeAmount(report)) {
            problems.add("REPORT_64");
        }
        if (rule65Term(report)) {
            problems.add("REPORT_65");
        }
        if (rule66LimitAmount(report)) {
            problems.add("REPORT_66");
        }
        if (rule67Score(report)) {
            problems.add("REPORT_67");
        }
        if (rule68RatePercent(report)) {
            problems.add("REPORT_68");
        }
        if (rule69Attempts(report)) {
            problems.add("REPORT_69");
        }
        if (rule70Priority(report)) {
            problems.add("REPORT_70");
        }
        if (rule71Amount(report)) {
            problems.add("REPORT_71");
        }
        if (rule72FeeAmount(report)) {
            problems.add("REPORT_72");
        }
        if (rule73Term(report)) {
            problems.add("REPORT_73");
        }
        if (rule74LimitAmount(report)) {
            problems.add("REPORT_74");
        }
        if (rule75Score(report)) {
            problems.add("REPORT_75");
        }
        if (rule76RatePercent(report)) {
            problems.add("REPORT_76");
        }
        if (rule77Attempts(report)) {
            problems.add("REPORT_77");
        }
        if (rule78Priority(report)) {
            problems.add("REPORT_78");
        }
        if (rule79Amount(report)) {
            problems.add("REPORT_79");
        }
        if (rule80FeeAmount(report)) {
            problems.add("REPORT_80");
        }
        if (rule81Term(report)) {
            problems.add("REPORT_81");
        }
        if (rule82LimitAmount(report)) {
            problems.add("REPORT_82");
        }
        if (rule83Score(report)) {
            problems.add("REPORT_83");
        }
        if (rule84RatePercent(report)) {
            problems.add("REPORT_84");
        }
        if (rule85Attempts(report)) {
            problems.add("REPORT_85");
        }
        if (rule86Priority(report)) {
            problems.add("REPORT_86");
        }
        if (rule87Amount(report)) {
            problems.add("REPORT_87");
        }
        if (rule88FeeAmount(report)) {
            problems.add("REPORT_88");
        }
        if (rule89Term(report)) {
            problems.add("REPORT_89");
        }
        if (rule90LimitAmount(report)) {
            problems.add("REPORT_90");
        }
        if (rule91Score(report)) {
            problems.add("REPORT_91");
        }
        if (rule92RatePercent(report)) {
            problems.add("REPORT_92");
        }
        if (rule93Attempts(report)) {
            problems.add("REPORT_93");
        }
        if (rule94Priority(report)) {
            problems.add("REPORT_94");
        }
        if (rule95Amount(report)) {
            problems.add("REPORT_95");
        }
        if (rule96FeeAmount(report)) {
            problems.add("REPORT_96");
        }
        if (rule97Term(report)) {
            problems.add("REPORT_97");
        }
        if (rule98LimitAmount(report)) {
            problems.add("REPORT_98");
        }
        return problems;
    }

    /** REPORT_01: term > 32. */
    boolean rule1Term(Report report) {
        return report.getTerm() > 32;
    }

    /** REPORT_02: limitAmount >= 10000. */
    boolean rule2LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_03: score < 26. */
    boolean rule3Score(Report report) {
        return report.getScore() < 26;
    }

    /** REPORT_04: ratePercent > 24.44. */
    boolean rule4RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("24.44")) > 0;
    }

    /** REPORT_05: attempts < 6. */
    boolean rule5Attempts(Report report) {
        return report.getAttempts() < 6;
    }

    /** REPORT_06: priority < 28. */
    boolean rule6Priority(Report report) {
        return report.getPriority() < 28;
    }

    /** REPORT_07: amount >= 2500. */
    boolean rule7Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_08: feeAmount >= 5000. */
    boolean rule8FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_09: term > 10. */
    boolean rule9Term(Report report) {
        return report.getTerm() > 10;
    }

    /** REPORT_10: limitAmount >= 5000. */
    boolean rule10LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_11: score > 16. */
    boolean rule11Score(Report report) {
        return report.getScore() > 16;
    }

    /** REPORT_12: ratePercent < 13.32. */
    boolean rule12RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("13.32")) < 0;
    }

    /** REPORT_13: attempts > 17. */
    boolean rule13Attempts(Report report) {
        return report.getAttempts() > 17;
    }

    /** REPORT_14: priority < 15. */
    boolean rule14Priority(Report report) {
        return report.getPriority() < 15;
    }

    /** REPORT_15: amount >= 5000. */
    boolean rule15Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_16: feeAmount >= 500. */
    boolean rule16FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_17: term > 18. */
    boolean rule17Term(Report report) {
        return report.getTerm() > 18;
    }

    /** REPORT_18: limitAmount >= 25000. */
    boolean rule18LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_19: score >= 17. */
    boolean rule19Score(Report report) {
        return report.getScore() >= 17;
    }

    /** REPORT_20: ratePercent > 21.16. */
    boolean rule20RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("21.16")) > 0;
    }

    /** REPORT_21: attempts >= 7. */
    boolean rule21Attempts(Report report) {
        return report.getAttempts() >= 7;
    }

    /** REPORT_22: priority < 27. */
    boolean rule22Priority(Report report) {
        return report.getPriority() < 27;
    }

    /** REPORT_23: amount > 250. */
    boolean rule23Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_24: feeAmount > 25000. */
    boolean rule24FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPORT_25: term < 22. */
    boolean rule25Term(Report report) {
        return report.getTerm() < 22;
    }

    /** REPORT_26: limitAmount >= 250. */
    boolean rule26LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_27: score >= 20. */
    boolean rule27Score(Report report) {
        return report.getScore() >= 20;
    }

    /** REPORT_28: ratePercent < 20.22. */
    boolean rule28RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("20.22")) < 0;
    }

    /** REPORT_29: attempts >= 25. */
    boolean rule29Attempts(Report report) {
        return report.getAttempts() >= 25;
    }

    /** REPORT_30: priority >= 25. */
    boolean rule30Priority(Report report) {
        return report.getPriority() >= 25;
    }

    /** REPORT_31: amount < 1000. */
    boolean rule31Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_32: feeAmount < 5000. */
    boolean rule32FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_33: term >= 2. */
    boolean rule33Term(Report report) {
        return report.getTerm() >= 2;
    }

    /** REPORT_34: limitAmount < 1000. */
    boolean rule34LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_35: score < 37. */
    boolean rule35Score(Report report) {
        return report.getScore() < 37;
    }

    /** REPORT_36: ratePercent > 17.06. */
    boolean rule36RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("17.06")) > 0;
    }

    /** REPORT_37: attempts < 17. */
    boolean rule37Attempts(Report report) {
        return report.getAttempts() < 17;
    }

    /** REPORT_38: priority < 8. */
    boolean rule38Priority(Report report) {
        return report.getPriority() < 8;
    }

    /** REPORT_39: amount < 250. */
    boolean rule39Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_40: feeAmount < 5000. */
    boolean rule40FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_41: term >= 6. */
    boolean rule41Term(Report report) {
        return report.getTerm() >= 6;
    }

    /** REPORT_42: limitAmount >= 500. */
    boolean rule42LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_43: score > 29. */
    boolean rule43Score(Report report) {
        return report.getScore() > 29;
    }

    /** REPORT_44: ratePercent >= 2.92. */
    boolean rule44RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("2.92")) >= 0;
    }

    /** REPORT_45: attempts < 20. */
    boolean rule45Attempts(Report report) {
        return report.getAttempts() < 20;
    }

    /** REPORT_46: priority >= 11. */
    boolean rule46Priority(Report report) {
        return report.getPriority() >= 11;
    }

    /** REPORT_47: amount < 500. */
    boolean rule47Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_48: feeAmount < 250. */
    boolean rule48FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_49: term > 8. */
    boolean rule49Term(Report report) {
        return report.getTerm() > 8;
    }

    /** REPORT_50: limitAmount > 2500. */
    boolean rule50LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_51: score > 14. */
    boolean rule51Score(Report report) {
        return report.getScore() > 14;
    }

    /** REPORT_52: ratePercent > 23.37. */
    boolean rule52RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.37")) > 0;
    }

    /** REPORT_53: attempts > 24. */
    boolean rule53Attempts(Report report) {
        return report.getAttempts() > 24;
    }

    /** REPORT_54: priority < 33. */
    boolean rule54Priority(Report report) {
        return report.getPriority() < 33;
    }

    /** REPORT_55: amount > 5000. */
    boolean rule55Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_56: feeAmount < 500. */
    boolean rule56FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_57: term < 14. */
    boolean rule57Term(Report report) {
        return report.getTerm() < 14;
    }

    /** REPORT_58: limitAmount < 1000. */
    boolean rule58LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_59: score > 19. */
    boolean rule59Score(Report report) {
        return report.getScore() > 19;
    }

    /** REPORT_60: ratePercent >= 26.19. */
    boolean rule60RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("26.19")) >= 0;
    }

    /** REPORT_61: attempts > 7. */
    boolean rule61Attempts(Report report) {
        return report.getAttempts() > 7;
    }

    /** REPORT_62: priority < 12. */
    boolean rule62Priority(Report report) {
        return report.getPriority() < 12;
    }

    /** REPORT_63: amount >= 10000. */
    boolean rule63Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_64: feeAmount < 2500. */
    boolean rule64FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_65: term > 2. */
    boolean rule65Term(Report report) {
        return report.getTerm() > 2;
    }

    /** REPORT_66: limitAmount > 250. */
    boolean rule66LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_67: score >= 12. */
    boolean rule67Score(Report report) {
        return report.getScore() >= 12;
    }

    /** REPORT_68: ratePercent >= 17.76. */
    boolean rule68RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("17.76")) >= 0;
    }

    /** REPORT_69: attempts >= 18. */
    boolean rule69Attempts(Report report) {
        return report.getAttempts() >= 18;
    }

    /** REPORT_70: priority < 22. */
    boolean rule70Priority(Report report) {
        return report.getPriority() < 22;
    }

    /** REPORT_71: amount >= 2500. */
    boolean rule71Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPORT_72: feeAmount >= 5000. */
    boolean rule72FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_73: term >= 6. */
    boolean rule73Term(Report report) {
        return report.getTerm() >= 6;
    }

    /** REPORT_74: limitAmount >= 250. */
    boolean rule74LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_75: score < 34. */
    boolean rule75Score(Report report) {
        return report.getScore() < 34;
    }

    /** REPORT_76: ratePercent > 23.95. */
    boolean rule76RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.95")) > 0;
    }

    /** REPORT_77: attempts > 6. */
    boolean rule77Attempts(Report report) {
        return report.getAttempts() > 6;
    }

    /** REPORT_78: priority < 9. */
    boolean rule78Priority(Report report) {
        return report.getPriority() < 9;
    }

    /** REPORT_79: amount >= 500. */
    boolean rule79Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_80: feeAmount > 5000. */
    boolean rule80FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_81: term >= 4. */
    boolean rule81Term(Report report) {
        return report.getTerm() >= 4;
    }

    /** REPORT_82: limitAmount >= 25000. */
    boolean rule82LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_83: score > 24. */
    boolean rule83Score(Report report) {
        return report.getScore() > 24;
    }

    /** REPORT_84: ratePercent < 17.17. */
    boolean rule84RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("17.17")) < 0;
    }

    /** REPORT_85: attempts > 8. */
    boolean rule85Attempts(Report report) {
        return report.getAttempts() > 8;
    }

    /** REPORT_86: priority >= 18. */
    boolean rule86Priority(Report report) {
        return report.getPriority() >= 18;
    }

    /** REPORT_87: amount >= 250. */
    boolean rule87Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_88: feeAmount < 5000. */
    boolean rule88FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_89: term >= 14. */
    boolean rule89Term(Report report) {
        return report.getTerm() >= 14;
    }

    /** REPORT_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_91: score < 35. */
    boolean rule91Score(Report report) {
        return report.getScore() < 35;
    }

    /** REPORT_92: ratePercent < 22.2. */
    boolean rule92RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("22.2")) < 0;
    }

    /** REPORT_93: attempts >= 30. */
    boolean rule93Attempts(Report report) {
        return report.getAttempts() >= 30;
    }

    /** REPORT_94: priority < 19. */
    boolean rule94Priority(Report report) {
        return report.getPriority() < 19;
    }

    /** REPORT_95: amount < 500. */
    boolean rule95Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_96: feeAmount > 10000. */
    boolean rule96FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REPORT_97: term > 21. */
    boolean rule97Term(Report report) {
        return report.getTerm() > 21;
    }

    /** REPORT_98: limitAmount > 5000. */
    boolean rule98LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
