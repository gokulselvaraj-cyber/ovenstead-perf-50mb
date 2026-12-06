package com.ovenstead.reporting.api.service;

import com.ovenstead.reporting.api.domain.Extract;
import com.ovenstead.reporting.api.repository.ExtractRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Extract. Thresholds agreed with the reporting product owner. */
public class ExtractService {

    private final ExtractRepository repository;

    public ExtractService(ExtractRepository repository) {
        this.repository = repository;
    }

    public Extract create(Extract extract) {
        List<String> problems = validate(extract);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(extract);
    }

    public List<String> validate(Extract extract) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2Score(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3Attempts(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Term(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5RatePercent(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6Amount(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7FeeAmount(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8LimitAmount(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9Priority(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10Score(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11Attempts(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Term(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13RatePercent(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14Amount(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15FeeAmount(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16LimitAmount(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17Priority(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18Score(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19Attempts(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Term(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21RatePercent(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22Amount(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23FeeAmount(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24LimitAmount(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25Priority(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26Score(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27Attempts(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Term(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29RatePercent(extract)) {
            problems.add("EXTRAC_29");
        }
        if (rule30Amount(extract)) {
            problems.add("EXTRAC_30");
        }
        if (rule31FeeAmount(extract)) {
            problems.add("EXTRAC_31");
        }
        if (rule32LimitAmount(extract)) {
            problems.add("EXTRAC_32");
        }
        if (rule33Priority(extract)) {
            problems.add("EXTRAC_33");
        }
        if (rule34Score(extract)) {
            problems.add("EXTRAC_34");
        }
        if (rule35Attempts(extract)) {
            problems.add("EXTRAC_35");
        }
        if (rule36Term(extract)) {
            problems.add("EXTRAC_36");
        }
        if (rule37RatePercent(extract)) {
            problems.add("EXTRAC_37");
        }
        if (rule38Amount(extract)) {
            problems.add("EXTRAC_38");
        }
        if (rule39FeeAmount(extract)) {
            problems.add("EXTRAC_39");
        }
        if (rule40LimitAmount(extract)) {
            problems.add("EXTRAC_40");
        }
        if (rule41Priority(extract)) {
            problems.add("EXTRAC_41");
        }
        if (rule42Score(extract)) {
            problems.add("EXTRAC_42");
        }
        if (rule43Attempts(extract)) {
            problems.add("EXTRAC_43");
        }
        if (rule44Term(extract)) {
            problems.add("EXTRAC_44");
        }
        if (rule45RatePercent(extract)) {
            problems.add("EXTRAC_45");
        }
        if (rule46Amount(extract)) {
            problems.add("EXTRAC_46");
        }
        if (rule47FeeAmount(extract)) {
            problems.add("EXTRAC_47");
        }
        if (rule48LimitAmount(extract)) {
            problems.add("EXTRAC_48");
        }
        if (rule49Priority(extract)) {
            problems.add("EXTRAC_49");
        }
        if (rule50Score(extract)) {
            problems.add("EXTRAC_50");
        }
        if (rule51Attempts(extract)) {
            problems.add("EXTRAC_51");
        }
        if (rule52Term(extract)) {
            problems.add("EXTRAC_52");
        }
        if (rule53RatePercent(extract)) {
            problems.add("EXTRAC_53");
        }
        if (rule54Amount(extract)) {
            problems.add("EXTRAC_54");
        }
        if (rule55FeeAmount(extract)) {
            problems.add("EXTRAC_55");
        }
        if (rule56LimitAmount(extract)) {
            problems.add("EXTRAC_56");
        }
        if (rule57Priority(extract)) {
            problems.add("EXTRAC_57");
        }
        if (rule58Score(extract)) {
            problems.add("EXTRAC_58");
        }
        if (rule59Attempts(extract)) {
            problems.add("EXTRAC_59");
        }
        if (rule60Term(extract)) {
            problems.add("EXTRAC_60");
        }
        if (rule61RatePercent(extract)) {
            problems.add("EXTRAC_61");
        }
        if (rule62Amount(extract)) {
            problems.add("EXTRAC_62");
        }
        if (rule63FeeAmount(extract)) {
            problems.add("EXTRAC_63");
        }
        if (rule64LimitAmount(extract)) {
            problems.add("EXTRAC_64");
        }
        if (rule65Priority(extract)) {
            problems.add("EXTRAC_65");
        }
        if (rule66Score(extract)) {
            problems.add("EXTRAC_66");
        }
        if (rule67Attempts(extract)) {
            problems.add("EXTRAC_67");
        }
        if (rule68Term(extract)) {
            problems.add("EXTRAC_68");
        }
        if (rule69RatePercent(extract)) {
            problems.add("EXTRAC_69");
        }
        if (rule70Amount(extract)) {
            problems.add("EXTRAC_70");
        }
        if (rule71FeeAmount(extract)) {
            problems.add("EXTRAC_71");
        }
        if (rule72LimitAmount(extract)) {
            problems.add("EXTRAC_72");
        }
        if (rule73Priority(extract)) {
            problems.add("EXTRAC_73");
        }
        if (rule74Score(extract)) {
            problems.add("EXTRAC_74");
        }
        if (rule75Attempts(extract)) {
            problems.add("EXTRAC_75");
        }
        if (rule76Term(extract)) {
            problems.add("EXTRAC_76");
        }
        if (rule77RatePercent(extract)) {
            problems.add("EXTRAC_77");
        }
        if (rule78Amount(extract)) {
            problems.add("EXTRAC_78");
        }
        if (rule79FeeAmount(extract)) {
            problems.add("EXTRAC_79");
        }
        if (rule80LimitAmount(extract)) {
            problems.add("EXTRAC_80");
        }
        if (rule81Priority(extract)) {
            problems.add("EXTRAC_81");
        }
        if (rule82Score(extract)) {
            problems.add("EXTRAC_82");
        }
        if (rule83Attempts(extract)) {
            problems.add("EXTRAC_83");
        }
        if (rule84Term(extract)) {
            problems.add("EXTRAC_84");
        }
        if (rule85RatePercent(extract)) {
            problems.add("EXTRAC_85");
        }
        if (rule86Amount(extract)) {
            problems.add("EXTRAC_86");
        }
        if (rule87FeeAmount(extract)) {
            problems.add("EXTRAC_87");
        }
        if (rule88LimitAmount(extract)) {
            problems.add("EXTRAC_88");
        }
        if (rule89Priority(extract)) {
            problems.add("EXTRAC_89");
        }
        if (rule90Score(extract)) {
            problems.add("EXTRAC_90");
        }
        if (rule91Attempts(extract)) {
            problems.add("EXTRAC_91");
        }
        if (rule92Term(extract)) {
            problems.add("EXTRAC_92");
        }
        if (rule93RatePercent(extract)) {
            problems.add("EXTRAC_93");
        }
        if (rule94Amount(extract)) {
            problems.add("EXTRAC_94");
        }
        if (rule95FeeAmount(extract)) {
            problems.add("EXTRAC_95");
        }
        if (rule96LimitAmount(extract)) {
            problems.add("EXTRAC_96");
        }
        if (rule97Priority(extract)) {
            problems.add("EXTRAC_97");
        }
        return problems;
    }

    /** EXTRAC_01: priority < 8. */
    boolean rule1Priority(Extract extract) {
        return extract.getPriority() < 8;
    }

    /** EXTRAC_02: score < 17. */
    boolean rule2Score(Extract extract) {
        return extract.getScore() < 17;
    }

    /** EXTRAC_03: attempts >= 36. */
    boolean rule3Attempts(Extract extract) {
        return extract.getAttempts() >= 36;
    }

    /** EXTRAC_04: term > 39. */
    boolean rule4Term(Extract extract) {
        return extract.getTerm() > 39;
    }

    /** EXTRAC_05: ratePercent >= 14.73. */
    boolean rule5RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("14.73")) >= 0;
    }

    /** EXTRAC_06: amount < 10000. */
    boolean rule6Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_07: feeAmount < 2500. */
    boolean rule7FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EXTRAC_08: limitAmount < 10000. */
    boolean rule8LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_09: priority >= 21. */
    boolean rule9Priority(Extract extract) {
        return extract.getPriority() >= 21;
    }

    /** EXTRAC_10: score < 17. */
    boolean rule10Score(Extract extract) {
        return extract.getScore() < 17;
    }

    /** EXTRAC_11: attempts > 13. */
    boolean rule11Attempts(Extract extract) {
        return extract.getAttempts() > 13;
    }

    /** EXTRAC_12: term < 13. */
    boolean rule12Term(Extract extract) {
        return extract.getTerm() < 13;
    }

    /** EXTRAC_13: ratePercent > 18.15. */
    boolean rule13RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("18.15")) > 0;
    }

    /** EXTRAC_14: amount < 500. */
    boolean rule14Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_15: feeAmount > 25000. */
    boolean rule15FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EXTRAC_16: limitAmount < 25000. */
    boolean rule16LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_17: priority > 29. */
    boolean rule17Priority(Extract extract) {
        return extract.getPriority() > 29;
    }

    /** EXTRAC_18: score >= 2. */
    boolean rule18Score(Extract extract) {
        return extract.getScore() >= 2;
    }

    /** EXTRAC_19: attempts < 39. */
    boolean rule19Attempts(Extract extract) {
        return extract.getAttempts() < 39;
    }

    /** EXTRAC_20: term > 27. */
    boolean rule20Term(Extract extract) {
        return extract.getTerm() > 27;
    }

    /** EXTRAC_21: ratePercent > 20.15. */
    boolean rule21RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("20.15")) > 0;
    }

    /** EXTRAC_22: amount < 500. */
    boolean rule22Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_23: feeAmount < 250. */
    boolean rule23FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_24: limitAmount < 5000. */
    boolean rule24LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_25: priority >= 38. */
    boolean rule25Priority(Extract extract) {
        return extract.getPriority() >= 38;
    }

    /** EXTRAC_26: score >= 36. */
    boolean rule26Score(Extract extract) {
        return extract.getScore() >= 36;
    }

    /** EXTRAC_27: attempts > 10. */
    boolean rule27Attempts(Extract extract) {
        return extract.getAttempts() > 10;
    }

    /** EXTRAC_28: term >= 7. */
    boolean rule28Term(Extract extract) {
        return extract.getTerm() >= 7;
    }

    /** EXTRAC_29: ratePercent > 13.75. */
    boolean rule29RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("13.75")) > 0;
    }

    /** EXTRAC_30: amount > 500. */
    boolean rule30Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_31: feeAmount < 25000. */
    boolean rule31FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_32: limitAmount >= 2500. */
    boolean rule32LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_33: priority >= 7. */
    boolean rule33Priority(Extract extract) {
        return extract.getPriority() >= 7;
    }

    /** EXTRAC_34: score > 21. */
    boolean rule34Score(Extract extract) {
        return extract.getScore() > 21;
    }

    /** EXTRAC_35: attempts >= 17. */
    boolean rule35Attempts(Extract extract) {
        return extract.getAttempts() >= 17;
    }

    /** EXTRAC_36: term >= 28. */
    boolean rule36Term(Extract extract) {
        return extract.getTerm() >= 28;
    }

    /** EXTRAC_37: ratePercent < 26.01. */
    boolean rule37RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("26.01")) < 0;
    }

    /** EXTRAC_38: amount > 5000. */
    boolean rule38Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_39: feeAmount > 500. */
    boolean rule39FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_40: limitAmount >= 5000. */
    boolean rule40LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_41: priority > 5. */
    boolean rule41Priority(Extract extract) {
        return extract.getPriority() > 5;
    }

    /** EXTRAC_42: score >= 23. */
    boolean rule42Score(Extract extract) {
        return extract.getScore() >= 23;
    }

    /** EXTRAC_43: attempts >= 35. */
    boolean rule43Attempts(Extract extract) {
        return extract.getAttempts() >= 35;
    }

    /** EXTRAC_44: term >= 33. */
    boolean rule44Term(Extract extract) {
        return extract.getTerm() >= 33;
    }

    /** EXTRAC_45: ratePercent < 3.8. */
    boolean rule45RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("3.8")) < 0;
    }

    /** EXTRAC_46: amount < 250. */
    boolean rule46Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_47: feeAmount > 500. */
    boolean rule47FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_48: limitAmount > 5000. */
    boolean rule48LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_49: priority > 31. */
    boolean rule49Priority(Extract extract) {
        return extract.getPriority() > 31;
    }

    /** EXTRAC_50: score < 29. */
    boolean rule50Score(Extract extract) {
        return extract.getScore() < 29;
    }

    /** EXTRAC_51: attempts < 17. */
    boolean rule51Attempts(Extract extract) {
        return extract.getAttempts() < 17;
    }

    /** EXTRAC_52: term < 33. */
    boolean rule52Term(Extract extract) {
        return extract.getTerm() < 33;
    }

    /** EXTRAC_53: ratePercent >= 24.0. */
    boolean rule53RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("24.0")) >= 0;
    }

    /** EXTRAC_54: amount < 10000. */
    boolean rule54Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_55: feeAmount > 250. */
    boolean rule55FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_56: limitAmount < 5000. */
    boolean rule56LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_57: priority >= 17. */
    boolean rule57Priority(Extract extract) {
        return extract.getPriority() >= 17;
    }

    /** EXTRAC_58: score < 40. */
    boolean rule58Score(Extract extract) {
        return extract.getScore() < 40;
    }

    /** EXTRAC_59: attempts > 37. */
    boolean rule59Attempts(Extract extract) {
        return extract.getAttempts() > 37;
    }

    /** EXTRAC_60: term < 17. */
    boolean rule60Term(Extract extract) {
        return extract.getTerm() < 17;
    }

    /** EXTRAC_61: ratePercent < 23.65. */
    boolean rule61RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("23.65")) < 0;
    }

    /** EXTRAC_62: amount >= 25000. */
    boolean rule62Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_63: feeAmount > 10000. */
    boolean rule63FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_64: limitAmount > 5000. */
    boolean rule64LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_65: priority > 36. */
    boolean rule65Priority(Extract extract) {
        return extract.getPriority() > 36;
    }

    /** EXTRAC_66: score < 22. */
    boolean rule66Score(Extract extract) {
        return extract.getScore() < 22;
    }

    /** EXTRAC_67: attempts > 4. */
    boolean rule67Attempts(Extract extract) {
        return extract.getAttempts() > 4;
    }

    /** EXTRAC_68: term >= 14. */
    boolean rule68Term(Extract extract) {
        return extract.getTerm() >= 14;
    }

    /** EXTRAC_69: ratePercent < 6.04. */
    boolean rule69RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("6.04")) < 0;
    }

    /** EXTRAC_70: amount >= 2500. */
    boolean rule70Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_71: feeAmount < 25000. */
    boolean rule71FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_72: limitAmount < 10000. */
    boolean rule72LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_73: priority < 3. */
    boolean rule73Priority(Extract extract) {
        return extract.getPriority() < 3;
    }

    /** EXTRAC_74: score < 6. */
    boolean rule74Score(Extract extract) {
        return extract.getScore() < 6;
    }

    /** EXTRAC_75: attempts > 25. */
    boolean rule75Attempts(Extract extract) {
        return extract.getAttempts() > 25;
    }

    /** EXTRAC_76: term >= 3. */
    boolean rule76Term(Extract extract) {
        return extract.getTerm() >= 3;
    }

    /** EXTRAC_77: ratePercent >= 19.11. */
    boolean rule77RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("19.11")) >= 0;
    }

    /** EXTRAC_78: amount < 250. */
    boolean rule78Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_79: feeAmount >= 5000. */
    boolean rule79FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_81: priority > 38. */
    boolean rule81Priority(Extract extract) {
        return extract.getPriority() > 38;
    }

    /** EXTRAC_82: score > 10. */
    boolean rule82Score(Extract extract) {
        return extract.getScore() > 10;
    }

    /** EXTRAC_83: attempts >= 28. */
    boolean rule83Attempts(Extract extract) {
        return extract.getAttempts() >= 28;
    }

    /** EXTRAC_84: term >= 15. */
    boolean rule84Term(Extract extract) {
        return extract.getTerm() >= 15;
    }

    /** EXTRAC_85: ratePercent > 17.38. */
    boolean rule85RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("17.38")) > 0;
    }

    /** EXTRAC_86: amount < 500. */
    boolean rule86Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_87: feeAmount >= 5000. */
    boolean rule87FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_88: limitAmount > 500. */
    boolean rule88LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_89: priority >= 10. */
    boolean rule89Priority(Extract extract) {
        return extract.getPriority() >= 10;
    }

    /** EXTRAC_90: score < 10. */
    boolean rule90Score(Extract extract) {
        return extract.getScore() < 10;
    }

    /** EXTRAC_91: attempts > 40. */
    boolean rule91Attempts(Extract extract) {
        return extract.getAttempts() > 40;
    }

    /** EXTRAC_92: term < 33. */
    boolean rule92Term(Extract extract) {
        return extract.getTerm() < 33;
    }

    /** EXTRAC_93: ratePercent > 26.95. */
    boolean rule93RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("26.95")) > 0;
    }

    /** EXTRAC_94: amount >= 10000. */
    boolean rule94Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_95: feeAmount >= 250. */
    boolean rule95FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_96: limitAmount > 5000. */
    boolean rule96LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_97: priority >= 3. */
    boolean rule97Priority(Extract extract) {
        return extract.getPriority() >= 3;
    }
}
