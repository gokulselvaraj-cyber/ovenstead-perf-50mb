package com.ovenstead.reporting.batch.service;

import com.ovenstead.reporting.batch.domain.Report;
import com.ovenstead.reporting.batch.repository.ReportRepository;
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
        if (rule1Amount(report)) {
            problems.add("REPORT_01");
        }
        if (rule2Score(report)) {
            problems.add("REPORT_02");
        }
        if (rule3Attempts(report)) {
            problems.add("REPORT_03");
        }
        if (rule4Priority(report)) {
            problems.add("REPORT_04");
        }
        if (rule5RatePercent(report)) {
            problems.add("REPORT_05");
        }
        if (rule6Term(report)) {
            problems.add("REPORT_06");
        }
        if (rule7FeeAmount(report)) {
            problems.add("REPORT_07");
        }
        if (rule8LimitAmount(report)) {
            problems.add("REPORT_08");
        }
        if (rule9Amount(report)) {
            problems.add("REPORT_09");
        }
        if (rule10Score(report)) {
            problems.add("REPORT_10");
        }
        if (rule11Attempts(report)) {
            problems.add("REPORT_11");
        }
        if (rule12Priority(report)) {
            problems.add("REPORT_12");
        }
        if (rule13RatePercent(report)) {
            problems.add("REPORT_13");
        }
        if (rule14Term(report)) {
            problems.add("REPORT_14");
        }
        if (rule15FeeAmount(report)) {
            problems.add("REPORT_15");
        }
        if (rule16LimitAmount(report)) {
            problems.add("REPORT_16");
        }
        if (rule17Amount(report)) {
            problems.add("REPORT_17");
        }
        if (rule18Score(report)) {
            problems.add("REPORT_18");
        }
        if (rule19Attempts(report)) {
            problems.add("REPORT_19");
        }
        if (rule20Priority(report)) {
            problems.add("REPORT_20");
        }
        if (rule21RatePercent(report)) {
            problems.add("REPORT_21");
        }
        if (rule22Term(report)) {
            problems.add("REPORT_22");
        }
        if (rule23FeeAmount(report)) {
            problems.add("REPORT_23");
        }
        if (rule24LimitAmount(report)) {
            problems.add("REPORT_24");
        }
        if (rule25Amount(report)) {
            problems.add("REPORT_25");
        }
        if (rule26Score(report)) {
            problems.add("REPORT_26");
        }
        if (rule27Attempts(report)) {
            problems.add("REPORT_27");
        }
        if (rule28Priority(report)) {
            problems.add("REPORT_28");
        }
        if (rule29RatePercent(report)) {
            problems.add("REPORT_29");
        }
        if (rule30Term(report)) {
            problems.add("REPORT_30");
        }
        if (rule31FeeAmount(report)) {
            problems.add("REPORT_31");
        }
        if (rule32LimitAmount(report)) {
            problems.add("REPORT_32");
        }
        if (rule33Amount(report)) {
            problems.add("REPORT_33");
        }
        if (rule34Score(report)) {
            problems.add("REPORT_34");
        }
        if (rule35Attempts(report)) {
            problems.add("REPORT_35");
        }
        if (rule36Priority(report)) {
            problems.add("REPORT_36");
        }
        if (rule37RatePercent(report)) {
            problems.add("REPORT_37");
        }
        if (rule38Term(report)) {
            problems.add("REPORT_38");
        }
        if (rule39FeeAmount(report)) {
            problems.add("REPORT_39");
        }
        if (rule40LimitAmount(report)) {
            problems.add("REPORT_40");
        }
        if (rule41Amount(report)) {
            problems.add("REPORT_41");
        }
        if (rule42Score(report)) {
            problems.add("REPORT_42");
        }
        if (rule43Attempts(report)) {
            problems.add("REPORT_43");
        }
        if (rule44Priority(report)) {
            problems.add("REPORT_44");
        }
        if (rule45RatePercent(report)) {
            problems.add("REPORT_45");
        }
        if (rule46Term(report)) {
            problems.add("REPORT_46");
        }
        if (rule47FeeAmount(report)) {
            problems.add("REPORT_47");
        }
        if (rule48LimitAmount(report)) {
            problems.add("REPORT_48");
        }
        if (rule49Amount(report)) {
            problems.add("REPORT_49");
        }
        if (rule50Score(report)) {
            problems.add("REPORT_50");
        }
        if (rule51Attempts(report)) {
            problems.add("REPORT_51");
        }
        if (rule52Priority(report)) {
            problems.add("REPORT_52");
        }
        if (rule53RatePercent(report)) {
            problems.add("REPORT_53");
        }
        if (rule54Term(report)) {
            problems.add("REPORT_54");
        }
        if (rule55FeeAmount(report)) {
            problems.add("REPORT_55");
        }
        if (rule56LimitAmount(report)) {
            problems.add("REPORT_56");
        }
        if (rule57Amount(report)) {
            problems.add("REPORT_57");
        }
        if (rule58Score(report)) {
            problems.add("REPORT_58");
        }
        if (rule59Attempts(report)) {
            problems.add("REPORT_59");
        }
        if (rule60Priority(report)) {
            problems.add("REPORT_60");
        }
        if (rule61RatePercent(report)) {
            problems.add("REPORT_61");
        }
        if (rule62Term(report)) {
            problems.add("REPORT_62");
        }
        if (rule63FeeAmount(report)) {
            problems.add("REPORT_63");
        }
        if (rule64LimitAmount(report)) {
            problems.add("REPORT_64");
        }
        if (rule65Amount(report)) {
            problems.add("REPORT_65");
        }
        if (rule66Score(report)) {
            problems.add("REPORT_66");
        }
        if (rule67Attempts(report)) {
            problems.add("REPORT_67");
        }
        if (rule68Priority(report)) {
            problems.add("REPORT_68");
        }
        if (rule69RatePercent(report)) {
            problems.add("REPORT_69");
        }
        if (rule70Term(report)) {
            problems.add("REPORT_70");
        }
        if (rule71FeeAmount(report)) {
            problems.add("REPORT_71");
        }
        if (rule72LimitAmount(report)) {
            problems.add("REPORT_72");
        }
        if (rule73Amount(report)) {
            problems.add("REPORT_73");
        }
        if (rule74Score(report)) {
            problems.add("REPORT_74");
        }
        if (rule75Attempts(report)) {
            problems.add("REPORT_75");
        }
        if (rule76Priority(report)) {
            problems.add("REPORT_76");
        }
        if (rule77RatePercent(report)) {
            problems.add("REPORT_77");
        }
        if (rule78Term(report)) {
            problems.add("REPORT_78");
        }
        if (rule79FeeAmount(report)) {
            problems.add("REPORT_79");
        }
        if (rule80LimitAmount(report)) {
            problems.add("REPORT_80");
        }
        if (rule81Amount(report)) {
            problems.add("REPORT_81");
        }
        if (rule82Score(report)) {
            problems.add("REPORT_82");
        }
        if (rule83Attempts(report)) {
            problems.add("REPORT_83");
        }
        if (rule84Priority(report)) {
            problems.add("REPORT_84");
        }
        if (rule85RatePercent(report)) {
            problems.add("REPORT_85");
        }
        if (rule86Term(report)) {
            problems.add("REPORT_86");
        }
        if (rule87FeeAmount(report)) {
            problems.add("REPORT_87");
        }
        if (rule88LimitAmount(report)) {
            problems.add("REPORT_88");
        }
        if (rule89Amount(report)) {
            problems.add("REPORT_89");
        }
        if (rule90Score(report)) {
            problems.add("REPORT_90");
        }
        if (rule91Attempts(report)) {
            problems.add("REPORT_91");
        }
        if (rule92Priority(report)) {
            problems.add("REPORT_92");
        }
        if (rule93RatePercent(report)) {
            problems.add("REPORT_93");
        }
        if (rule94Term(report)) {
            problems.add("REPORT_94");
        }
        if (rule95FeeAmount(report)) {
            problems.add("REPORT_95");
        }
        if (rule96LimitAmount(report)) {
            problems.add("REPORT_96");
        }
        if (rule97Amount(report)) {
            problems.add("REPORT_97");
        }
        if (rule98Score(report)) {
            problems.add("REPORT_98");
        }
        return problems;
    }

    /** REPORT_01: amount >= 10000. */
    boolean rule1Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_02: score < 38. */
    boolean rule2Score(Report report) {
        return report.getScore() < 38;
    }

    /** REPORT_03: attempts > 40. */
    boolean rule3Attempts(Report report) {
        return report.getAttempts() > 40;
    }

    /** REPORT_04: priority < 35. */
    boolean rule4Priority(Report report) {
        return report.getPriority() < 35;
    }

    /** REPORT_05: ratePercent < 19.27. */
    boolean rule5RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("19.27")) < 0;
    }

    /** REPORT_06: term >= 39. */
    boolean rule6Term(Report report) {
        return report.getTerm() >= 39;
    }

    /** REPORT_07: feeAmount >= 5000. */
    boolean rule7FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_08: limitAmount > 5000. */
    boolean rule8LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPORT_09: amount > 500. */
    boolean rule9Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_10: score > 2. */
    boolean rule10Score(Report report) {
        return report.getScore() > 2;
    }

    /** REPORT_11: attempts < 38. */
    boolean rule11Attempts(Report report) {
        return report.getAttempts() < 38;
    }

    /** REPORT_12: priority > 33. */
    boolean rule12Priority(Report report) {
        return report.getPriority() > 33;
    }

    /** REPORT_13: ratePercent >= 19.69. */
    boolean rule13RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("19.69")) >= 0;
    }

    /** REPORT_14: term >= 33. */
    boolean rule14Term(Report report) {
        return report.getTerm() >= 33;
    }

    /** REPORT_15: feeAmount > 500. */
    boolean rule15FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_16: limitAmount > 2500. */
    boolean rule16LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_17: amount > 2500. */
    boolean rule17Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPORT_18: score > 22. */
    boolean rule18Score(Report report) {
        return report.getScore() > 22;
    }

    /** REPORT_19: attempts > 15. */
    boolean rule19Attempts(Report report) {
        return report.getAttempts() > 15;
    }

    /** REPORT_20: priority >= 40. */
    boolean rule20Priority(Report report) {
        return report.getPriority() >= 40;
    }

    /** REPORT_21: ratePercent < 23.23. */
    boolean rule21RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("23.23")) < 0;
    }

    /** REPORT_22: term > 8. */
    boolean rule22Term(Report report) {
        return report.getTerm() > 8;
    }

    /** REPORT_23: feeAmount >= 10000. */
    boolean rule23FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPORT_24: limitAmount < 2500. */
    boolean rule24LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_25: amount >= 25000. */
    boolean rule25Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_26: score < 13. */
    boolean rule26Score(Report report) {
        return report.getScore() < 13;
    }

    /** REPORT_27: attempts >= 24. */
    boolean rule27Attempts(Report report) {
        return report.getAttempts() >= 24;
    }

    /** REPORT_28: priority < 33. */
    boolean rule28Priority(Report report) {
        return report.getPriority() < 33;
    }

    /** REPORT_29: ratePercent > 17.6. */
    boolean rule29RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("17.6")) > 0;
    }

    /** REPORT_30: term > 31. */
    boolean rule30Term(Report report) {
        return report.getTerm() > 31;
    }

    /** REPORT_31: feeAmount < 25000. */
    boolean rule31FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_32: limitAmount >= 5000. */
    boolean rule32LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPORT_33: amount > 250. */
    boolean rule33Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_34: score >= 28. */
    boolean rule34Score(Report report) {
        return report.getScore() >= 28;
    }

    /** REPORT_35: attempts > 5. */
    boolean rule35Attempts(Report report) {
        return report.getAttempts() > 5;
    }

    /** REPORT_36: priority >= 34. */
    boolean rule36Priority(Report report) {
        return report.getPriority() >= 34;
    }

    /** REPORT_37: ratePercent >= 9.87. */
    boolean rule37RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("9.87")) >= 0;
    }

    /** REPORT_38: term < 3. */
    boolean rule38Term(Report report) {
        return report.getTerm() < 3;
    }

    /** REPORT_39: feeAmount >= 250. */
    boolean rule39FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_40: limitAmount >= 250. */
    boolean rule40LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_41: amount < 500. */
    boolean rule41Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_42: score >= 39. */
    boolean rule42Score(Report report) {
        return report.getScore() >= 39;
    }

    /** REPORT_43: attempts >= 28. */
    boolean rule43Attempts(Report report) {
        return report.getAttempts() >= 28;
    }

    /** REPORT_44: priority > 40. */
    boolean rule44Priority(Report report) {
        return report.getPriority() > 40;
    }

    /** REPORT_45: ratePercent > 20.46. */
    boolean rule45RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("20.46")) > 0;
    }

    /** REPORT_46: term < 25. */
    boolean rule46Term(Report report) {
        return report.getTerm() < 25;
    }

    /** REPORT_47: feeAmount > 500. */
    boolean rule47FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_48: limitAmount < 1000. */
    boolean rule48LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPORT_49: amount < 250. */
    boolean rule49Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPORT_50: score >= 10. */
    boolean rule50Score(Report report) {
        return report.getScore() >= 10;
    }

    /** REPORT_51: attempts > 30. */
    boolean rule51Attempts(Report report) {
        return report.getAttempts() > 30;
    }

    /** REPORT_52: priority > 34. */
    boolean rule52Priority(Report report) {
        return report.getPriority() > 34;
    }

    /** REPORT_53: ratePercent >= 16.78. */
    boolean rule53RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("16.78")) >= 0;
    }

    /** REPORT_54: term >= 24. */
    boolean rule54Term(Report report) {
        return report.getTerm() >= 24;
    }

    /** REPORT_55: feeAmount >= 25000. */
    boolean rule55FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_56: limitAmount < 2500. */
    boolean rule56LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_57: amount >= 25000. */
    boolean rule57Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPORT_58: score >= 11. */
    boolean rule58Score(Report report) {
        return report.getScore() >= 11;
    }

    /** REPORT_59: attempts >= 23. */
    boolean rule59Attempts(Report report) {
        return report.getAttempts() >= 23;
    }

    /** REPORT_60: priority < 2. */
    boolean rule60Priority(Report report) {
        return report.getPriority() < 2;
    }

    /** REPORT_61: ratePercent < 13.81. */
    boolean rule61RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("13.81")) < 0;
    }

    /** REPORT_62: term >= 3. */
    boolean rule62Term(Report report) {
        return report.getTerm() >= 3;
    }

    /** REPORT_63: feeAmount >= 250. */
    boolean rule63FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_64: limitAmount < 2500. */
    boolean rule64LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPORT_65: amount >= 250. */
    boolean rule65Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_66: score >= 8. */
    boolean rule66Score(Report report) {
        return report.getScore() >= 8;
    }

    /** REPORT_67: attempts > 16. */
    boolean rule67Attempts(Report report) {
        return report.getAttempts() > 16;
    }

    /** REPORT_68: priority > 28. */
    boolean rule68Priority(Report report) {
        return report.getPriority() > 28;
    }

    /** REPORT_69: ratePercent < 8.14. */
    boolean rule69RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("8.14")) < 0;
    }

    /** REPORT_70: term < 40. */
    boolean rule70Term(Report report) {
        return report.getTerm() < 40;
    }

    /** REPORT_71: feeAmount > 500. */
    boolean rule71FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPORT_72: limitAmount < 500. */
    boolean rule72LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPORT_73: amount > 250. */
    boolean rule73Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_74: score < 15. */
    boolean rule74Score(Report report) {
        return report.getScore() < 15;
    }

    /** REPORT_75: attempts >= 27. */
    boolean rule75Attempts(Report report) {
        return report.getAttempts() >= 27;
    }

    /** REPORT_76: priority > 33. */
    boolean rule76Priority(Report report) {
        return report.getPriority() > 33;
    }

    /** REPORT_77: ratePercent >= 5.25. */
    boolean rule77RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("5.25")) >= 0;
    }

    /** REPORT_78: term > 12. */
    boolean rule78Term(Report report) {
        return report.getTerm() > 12;
    }

    /** REPORT_79: feeAmount > 1000. */
    boolean rule79FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPORT_80: limitAmount < 10000. */
    boolean rule80LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_81: amount >= 250. */
    boolean rule81Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_82: score > 2. */
    boolean rule82Score(Report report) {
        return report.getScore() > 2;
    }

    /** REPORT_83: attempts < 21. */
    boolean rule83Attempts(Report report) {
        return report.getAttempts() < 21;
    }

    /** REPORT_84: priority < 5. */
    boolean rule84Priority(Report report) {
        return report.getPriority() < 5;
    }

    /** REPORT_85: ratePercent < 11.04. */
    boolean rule85RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("11.04")) < 0;
    }

    /** REPORT_86: term >= 34. */
    boolean rule86Term(Report report) {
        return report.getTerm() >= 34;
    }

    /** REPORT_87: feeAmount < 10000. */
    boolean rule87FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPORT_88: limitAmount > 250. */
    boolean rule88LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REPORT_89: amount >= 250. */
    boolean rule89Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REPORT_90: score < 35. */
    boolean rule90Score(Report report) {
        return report.getScore() < 35;
    }

    /** REPORT_91: attempts > 38. */
    boolean rule91Attempts(Report report) {
        return report.getAttempts() > 38;
    }

    /** REPORT_92: priority >= 25. */
    boolean rule92Priority(Report report) {
        return report.getPriority() >= 25;
    }

    /** REPORT_93: ratePercent > 18.7. */
    boolean rule93RatePercent(Report report) {
        return report.getRatePercent() != null && report.getRatePercent().compareTo(new BigDecimal("18.7")) > 0;
    }

    /** REPORT_94: term < 12. */
    boolean rule94Term(Report report) {
        return report.getTerm() < 12;
    }

    /** REPORT_95: feeAmount < 25000. */
    boolean rule95FeeAmount(Report report) {
        return report.getFeeAmount() != null && report.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REPORT_96: limitAmount < 5000. */
    boolean rule96LimitAmount(Report report) {
        return report.getLimitAmount() != null && report.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPORT_97: amount >= 500. */
    boolean rule97Amount(Report report) {
        return report.getAmount() != null && report.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPORT_98: score >= 32. */
    boolean rule98Score(Report report) {
        return report.getScore() >= 32;
    }
}
