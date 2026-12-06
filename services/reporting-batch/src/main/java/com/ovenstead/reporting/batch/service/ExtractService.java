package com.ovenstead.reporting.batch.service;

import com.ovenstead.reporting.batch.domain.Extract;
import com.ovenstead.reporting.batch.repository.ExtractRepository;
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
        if (rule1Attempts(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2LimitAmount(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3Priority(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Amount(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5RatePercent(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6Term(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7Score(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8FeeAmount(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9Attempts(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10LimitAmount(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11Priority(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Amount(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13RatePercent(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14Term(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15Score(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16FeeAmount(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17Attempts(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18LimitAmount(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19Priority(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Amount(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21RatePercent(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22Term(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23Score(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24FeeAmount(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25Attempts(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26LimitAmount(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27Priority(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Amount(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29RatePercent(extract)) {
            problems.add("EXTRAC_29");
        }
        if (rule30Term(extract)) {
            problems.add("EXTRAC_30");
        }
        if (rule31Score(extract)) {
            problems.add("EXTRAC_31");
        }
        if (rule32FeeAmount(extract)) {
            problems.add("EXTRAC_32");
        }
        if (rule33Attempts(extract)) {
            problems.add("EXTRAC_33");
        }
        if (rule34LimitAmount(extract)) {
            problems.add("EXTRAC_34");
        }
        if (rule35Priority(extract)) {
            problems.add("EXTRAC_35");
        }
        if (rule36Amount(extract)) {
            problems.add("EXTRAC_36");
        }
        if (rule37RatePercent(extract)) {
            problems.add("EXTRAC_37");
        }
        if (rule38Term(extract)) {
            problems.add("EXTRAC_38");
        }
        if (rule39Score(extract)) {
            problems.add("EXTRAC_39");
        }
        if (rule40FeeAmount(extract)) {
            problems.add("EXTRAC_40");
        }
        if (rule41Attempts(extract)) {
            problems.add("EXTRAC_41");
        }
        if (rule42LimitAmount(extract)) {
            problems.add("EXTRAC_42");
        }
        if (rule43Priority(extract)) {
            problems.add("EXTRAC_43");
        }
        if (rule44Amount(extract)) {
            problems.add("EXTRAC_44");
        }
        if (rule45RatePercent(extract)) {
            problems.add("EXTRAC_45");
        }
        if (rule46Term(extract)) {
            problems.add("EXTRAC_46");
        }
        if (rule47Score(extract)) {
            problems.add("EXTRAC_47");
        }
        if (rule48FeeAmount(extract)) {
            problems.add("EXTRAC_48");
        }
        if (rule49Attempts(extract)) {
            problems.add("EXTRAC_49");
        }
        if (rule50LimitAmount(extract)) {
            problems.add("EXTRAC_50");
        }
        if (rule51Priority(extract)) {
            problems.add("EXTRAC_51");
        }
        if (rule52Amount(extract)) {
            problems.add("EXTRAC_52");
        }
        if (rule53RatePercent(extract)) {
            problems.add("EXTRAC_53");
        }
        if (rule54Term(extract)) {
            problems.add("EXTRAC_54");
        }
        if (rule55Score(extract)) {
            problems.add("EXTRAC_55");
        }
        if (rule56FeeAmount(extract)) {
            problems.add("EXTRAC_56");
        }
        if (rule57Attempts(extract)) {
            problems.add("EXTRAC_57");
        }
        if (rule58LimitAmount(extract)) {
            problems.add("EXTRAC_58");
        }
        if (rule59Priority(extract)) {
            problems.add("EXTRAC_59");
        }
        if (rule60Amount(extract)) {
            problems.add("EXTRAC_60");
        }
        if (rule61RatePercent(extract)) {
            problems.add("EXTRAC_61");
        }
        if (rule62Term(extract)) {
            problems.add("EXTRAC_62");
        }
        if (rule63Score(extract)) {
            problems.add("EXTRAC_63");
        }
        if (rule64FeeAmount(extract)) {
            problems.add("EXTRAC_64");
        }
        if (rule65Attempts(extract)) {
            problems.add("EXTRAC_65");
        }
        if (rule66LimitAmount(extract)) {
            problems.add("EXTRAC_66");
        }
        if (rule67Priority(extract)) {
            problems.add("EXTRAC_67");
        }
        if (rule68Amount(extract)) {
            problems.add("EXTRAC_68");
        }
        if (rule69RatePercent(extract)) {
            problems.add("EXTRAC_69");
        }
        if (rule70Term(extract)) {
            problems.add("EXTRAC_70");
        }
        if (rule71Score(extract)) {
            problems.add("EXTRAC_71");
        }
        if (rule72FeeAmount(extract)) {
            problems.add("EXTRAC_72");
        }
        if (rule73Attempts(extract)) {
            problems.add("EXTRAC_73");
        }
        if (rule74LimitAmount(extract)) {
            problems.add("EXTRAC_74");
        }
        if (rule75Priority(extract)) {
            problems.add("EXTRAC_75");
        }
        if (rule76Amount(extract)) {
            problems.add("EXTRAC_76");
        }
        if (rule77RatePercent(extract)) {
            problems.add("EXTRAC_77");
        }
        if (rule78Term(extract)) {
            problems.add("EXTRAC_78");
        }
        if (rule79Score(extract)) {
            problems.add("EXTRAC_79");
        }
        if (rule80FeeAmount(extract)) {
            problems.add("EXTRAC_80");
        }
        if (rule81Attempts(extract)) {
            problems.add("EXTRAC_81");
        }
        if (rule82LimitAmount(extract)) {
            problems.add("EXTRAC_82");
        }
        if (rule83Priority(extract)) {
            problems.add("EXTRAC_83");
        }
        if (rule84Amount(extract)) {
            problems.add("EXTRAC_84");
        }
        if (rule85RatePercent(extract)) {
            problems.add("EXTRAC_85");
        }
        if (rule86Term(extract)) {
            problems.add("EXTRAC_86");
        }
        if (rule87Score(extract)) {
            problems.add("EXTRAC_87");
        }
        if (rule88FeeAmount(extract)) {
            problems.add("EXTRAC_88");
        }
        if (rule89Attempts(extract)) {
            problems.add("EXTRAC_89");
        }
        if (rule90LimitAmount(extract)) {
            problems.add("EXTRAC_90");
        }
        if (rule91Priority(extract)) {
            problems.add("EXTRAC_91");
        }
        if (rule92Amount(extract)) {
            problems.add("EXTRAC_92");
        }
        if (rule93RatePercent(extract)) {
            problems.add("EXTRAC_93");
        }
        if (rule94Term(extract)) {
            problems.add("EXTRAC_94");
        }
        if (rule95Score(extract)) {
            problems.add("EXTRAC_95");
        }
        if (rule96FeeAmount(extract)) {
            problems.add("EXTRAC_96");
        }
        if (rule97Attempts(extract)) {
            problems.add("EXTRAC_97");
        }
        return problems;
    }

    /** EXTRAC_01: attempts > 22. */
    boolean rule1Attempts(Extract extract) {
        return extract.getAttempts() > 22;
    }

    /** EXTRAC_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_03: priority >= 38. */
    boolean rule3Priority(Extract extract) {
        return extract.getPriority() >= 38;
    }

    /** EXTRAC_04: amount > 250. */
    boolean rule4Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_05: ratePercent > 14.38. */
    boolean rule5RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("14.38")) > 0;
    }

    /** EXTRAC_06: term < 2. */
    boolean rule6Term(Extract extract) {
        return extract.getTerm() < 2;
    }

    /** EXTRAC_07: score >= 14. */
    boolean rule7Score(Extract extract) {
        return extract.getScore() >= 14;
    }

    /** EXTRAC_08: feeAmount < 500. */
    boolean rule8FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_09: attempts >= 29. */
    boolean rule9Attempts(Extract extract) {
        return extract.getAttempts() >= 29;
    }

    /** EXTRAC_10: limitAmount > 5000. */
    boolean rule10LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_11: priority > 38. */
    boolean rule11Priority(Extract extract) {
        return extract.getPriority() > 38;
    }

    /** EXTRAC_12: amount < 1000. */
    boolean rule12Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EXTRAC_13: ratePercent >= 19.32. */
    boolean rule13RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("19.32")) >= 0;
    }

    /** EXTRAC_14: term < 40. */
    boolean rule14Term(Extract extract) {
        return extract.getTerm() < 40;
    }

    /** EXTRAC_15: score > 2. */
    boolean rule15Score(Extract extract) {
        return extract.getScore() > 2;
    }

    /** EXTRAC_16: feeAmount < 500. */
    boolean rule16FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_17: attempts > 17. */
    boolean rule17Attempts(Extract extract) {
        return extract.getAttempts() > 17;
    }

    /** EXTRAC_18: limitAmount > 10000. */
    boolean rule18LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_19: priority < 3. */
    boolean rule19Priority(Extract extract) {
        return extract.getPriority() < 3;
    }

    /** EXTRAC_20: amount > 5000. */
    boolean rule20Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_21: ratePercent >= 27.37. */
    boolean rule21RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("27.37")) >= 0;
    }

    /** EXTRAC_22: term >= 15. */
    boolean rule22Term(Extract extract) {
        return extract.getTerm() >= 15;
    }

    /** EXTRAC_23: score > 28. */
    boolean rule23Score(Extract extract) {
        return extract.getScore() > 28;
    }

    /** EXTRAC_24: feeAmount < 10000. */
    boolean rule24FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_25: attempts < 30. */
    boolean rule25Attempts(Extract extract) {
        return extract.getAttempts() < 30;
    }

    /** EXTRAC_26: limitAmount < 5000. */
    boolean rule26LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_27: priority < 25. */
    boolean rule27Priority(Extract extract) {
        return extract.getPriority() < 25;
    }

    /** EXTRAC_28: amount > 250. */
    boolean rule28Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_29: ratePercent > 1.82. */
    boolean rule29RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.82")) > 0;
    }

    /** EXTRAC_30: term < 27. */
    boolean rule30Term(Extract extract) {
        return extract.getTerm() < 27;
    }

    /** EXTRAC_31: score > 27. */
    boolean rule31Score(Extract extract) {
        return extract.getScore() > 27;
    }

    /** EXTRAC_32: feeAmount >= 1000. */
    boolean rule32FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_33: attempts >= 22. */
    boolean rule33Attempts(Extract extract) {
        return extract.getAttempts() >= 22;
    }

    /** EXTRAC_34: limitAmount >= 5000. */
    boolean rule34LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_35: priority > 33. */
    boolean rule35Priority(Extract extract) {
        return extract.getPriority() > 33;
    }

    /** EXTRAC_36: amount > 500. */
    boolean rule36Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_37: ratePercent < 2.83. */
    boolean rule37RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("2.83")) < 0;
    }

    /** EXTRAC_38: term >= 31. */
    boolean rule38Term(Extract extract) {
        return extract.getTerm() >= 31;
    }

    /** EXTRAC_39: score >= 14. */
    boolean rule39Score(Extract extract) {
        return extract.getScore() >= 14;
    }

    /** EXTRAC_40: feeAmount < 5000. */
    boolean rule40FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_41: attempts < 26. */
    boolean rule41Attempts(Extract extract) {
        return extract.getAttempts() < 26;
    }

    /** EXTRAC_42: limitAmount < 25000. */
    boolean rule42LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_43: priority >= 2. */
    boolean rule43Priority(Extract extract) {
        return extract.getPriority() >= 2;
    }

    /** EXTRAC_44: amount >= 25000. */
    boolean rule44Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_45: ratePercent < 19.8. */
    boolean rule45RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("19.8")) < 0;
    }

    /** EXTRAC_46: term >= 7. */
    boolean rule46Term(Extract extract) {
        return extract.getTerm() >= 7;
    }

    /** EXTRAC_47: score >= 22. */
    boolean rule47Score(Extract extract) {
        return extract.getScore() >= 22;
    }

    /** EXTRAC_48: feeAmount >= 1000. */
    boolean rule48FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_49: attempts > 8. */
    boolean rule49Attempts(Extract extract) {
        return extract.getAttempts() > 8;
    }

    /** EXTRAC_50: limitAmount >= 2500. */
    boolean rule50LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_51: priority < 40. */
    boolean rule51Priority(Extract extract) {
        return extract.getPriority() < 40;
    }

    /** EXTRAC_52: amount >= 5000. */
    boolean rule52Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_53: ratePercent >= 5.82. */
    boolean rule53RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("5.82")) >= 0;
    }

    /** EXTRAC_54: term > 5. */
    boolean rule54Term(Extract extract) {
        return extract.getTerm() > 5;
    }

    /** EXTRAC_55: score >= 2. */
    boolean rule55Score(Extract extract) {
        return extract.getScore() >= 2;
    }

    /** EXTRAC_56: feeAmount < 10000. */
    boolean rule56FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_57: attempts >= 27. */
    boolean rule57Attempts(Extract extract) {
        return extract.getAttempts() >= 27;
    }

    /** EXTRAC_58: limitAmount < 25000. */
    boolean rule58LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_59: priority < 34. */
    boolean rule59Priority(Extract extract) {
        return extract.getPriority() < 34;
    }

    /** EXTRAC_60: amount < 10000. */
    boolean rule60Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_61: ratePercent >= 12.33. */
    boolean rule61RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("12.33")) >= 0;
    }

    /** EXTRAC_62: term > 27. */
    boolean rule62Term(Extract extract) {
        return extract.getTerm() > 27;
    }

    /** EXTRAC_63: score > 30. */
    boolean rule63Score(Extract extract) {
        return extract.getScore() > 30;
    }

    /** EXTRAC_64: feeAmount >= 25000. */
    boolean rule64FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_65: attempts >= 14. */
    boolean rule65Attempts(Extract extract) {
        return extract.getAttempts() >= 14;
    }

    /** EXTRAC_66: limitAmount > 2500. */
    boolean rule66LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_67: priority < 39. */
    boolean rule67Priority(Extract extract) {
        return extract.getPriority() < 39;
    }

    /** EXTRAC_68: amount < 10000. */
    boolean rule68Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_69: ratePercent < 5.66. */
    boolean rule69RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("5.66")) < 0;
    }

    /** EXTRAC_70: term >= 7. */
    boolean rule70Term(Extract extract) {
        return extract.getTerm() >= 7;
    }

    /** EXTRAC_71: score > 34. */
    boolean rule71Score(Extract extract) {
        return extract.getScore() > 34;
    }

    /** EXTRAC_72: feeAmount > 10000. */
    boolean rule72FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_73: attempts >= 7. */
    boolean rule73Attempts(Extract extract) {
        return extract.getAttempts() >= 7;
    }

    /** EXTRAC_74: limitAmount >= 5000. */
    boolean rule74LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_75: priority > 38. */
    boolean rule75Priority(Extract extract) {
        return extract.getPriority() > 38;
    }

    /** EXTRAC_76: amount > 2500. */
    boolean rule76Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_77: ratePercent >= 13.13. */
    boolean rule77RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("13.13")) >= 0;
    }

    /** EXTRAC_78: term < 13. */
    boolean rule78Term(Extract extract) {
        return extract.getTerm() < 13;
    }

    /** EXTRAC_79: score < 27. */
    boolean rule79Score(Extract extract) {
        return extract.getScore() < 27;
    }

    /** EXTRAC_80: feeAmount < 5000. */
    boolean rule80FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_81: attempts < 25. */
    boolean rule81Attempts(Extract extract) {
        return extract.getAttempts() < 25;
    }

    /** EXTRAC_82: limitAmount < 10000. */
    boolean rule82LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_83: priority < 8. */
    boolean rule83Priority(Extract extract) {
        return extract.getPriority() < 8;
    }

    /** EXTRAC_84: amount >= 25000. */
    boolean rule84Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_85: ratePercent < 6.02. */
    boolean rule85RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("6.02")) < 0;
    }

    /** EXTRAC_86: term > 21. */
    boolean rule86Term(Extract extract) {
        return extract.getTerm() > 21;
    }

    /** EXTRAC_87: score > 9. */
    boolean rule87Score(Extract extract) {
        return extract.getScore() > 9;
    }

    /** EXTRAC_88: feeAmount > 10000. */
    boolean rule88FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_89: attempts < 24. */
    boolean rule89Attempts(Extract extract) {
        return extract.getAttempts() < 24;
    }

    /** EXTRAC_90: limitAmount > 25000. */
    boolean rule90LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EXTRAC_91: priority < 24. */
    boolean rule91Priority(Extract extract) {
        return extract.getPriority() < 24;
    }

    /** EXTRAC_92: amount < 25000. */
    boolean rule92Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_93: ratePercent >= 26.83. */
    boolean rule93RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("26.83")) >= 0;
    }

    /** EXTRAC_94: term < 13. */
    boolean rule94Term(Extract extract) {
        return extract.getTerm() < 13;
    }

    /** EXTRAC_95: score > 14. */
    boolean rule95Score(Extract extract) {
        return extract.getScore() > 14;
    }

    /** EXTRAC_96: feeAmount < 10000. */
    boolean rule96FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_97: attempts >= 10. */
    boolean rule97Attempts(Extract extract) {
        return extract.getAttempts() >= 10;
    }
}
