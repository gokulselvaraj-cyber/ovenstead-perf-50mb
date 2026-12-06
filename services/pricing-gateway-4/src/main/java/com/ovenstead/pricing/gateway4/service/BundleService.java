package com.ovenstead.pricing.gateway4.service;

import com.ovenstead.pricing.gateway4.domain.Bundle;
import com.ovenstead.pricing.gateway4.repository.BundleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Bundle. Thresholds agreed with the pricing product owner. */
public class BundleService {

    private final BundleRepository repository;

    public BundleService(BundleRepository repository) {
        this.repository = repository;
    }

    public Bundle create(Bundle bundle) {
        List<String> problems = validate(bundle);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(bundle);
    }

    public List<String> validate(Bundle bundle) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(bundle)) {
            problems.add("BUNDLE_01");
        }
        if (rule2Term(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3Priority(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4LimitAmount(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5Attempts(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6RatePercent(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7Score(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8Amount(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9FeeAmount(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Term(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11Priority(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12LimitAmount(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13Attempts(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14RatePercent(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15Score(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16Amount(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17FeeAmount(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Term(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19Priority(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20LimitAmount(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21Attempts(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22RatePercent(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23Score(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24Amount(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25FeeAmount(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Term(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27Priority(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28LimitAmount(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29Attempts(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30RatePercent(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31Score(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32Amount(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33FeeAmount(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34Term(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35Priority(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36LimitAmount(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37Attempts(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38RatePercent(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39Score(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40Amount(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41FeeAmount(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42Term(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43Priority(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44LimitAmount(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45Attempts(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46RatePercent(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47Score(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48Amount(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49FeeAmount(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50Term(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51Priority(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52LimitAmount(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53Attempts(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54RatePercent(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55Score(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56Amount(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57FeeAmount(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58Term(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59Priority(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60LimitAmount(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61Attempts(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62RatePercent(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63Score(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64Amount(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65FeeAmount(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66Term(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67Priority(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68LimitAmount(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69Attempts(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70RatePercent(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71Score(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72Amount(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73FeeAmount(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74Term(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75Priority(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76LimitAmount(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77Attempts(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78RatePercent(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79Score(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80Amount(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81FeeAmount(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82Term(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83Priority(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84LimitAmount(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85Attempts(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86RatePercent(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87Score(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88Amount(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89FeeAmount(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90Term(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91Priority(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92LimitAmount(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93Attempts(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94RatePercent(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95Score(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96Amount(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97FeeAmount(bundle)) {
            problems.add("BUNDLE_97");
        }
        if (rule98Term(bundle)) {
            problems.add("BUNDLE_98");
        }
        return problems;
    }

    /** BUNDLE_01: feeAmount < 10000. */
    boolean rule1FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_02: term < 31. */
    boolean rule2Term(Bundle bundle) {
        return bundle.getTerm() < 31;
    }

    /** BUNDLE_03: priority > 30. */
    boolean rule3Priority(Bundle bundle) {
        return bundle.getPriority() > 30;
    }

    /** BUNDLE_04: limitAmount >= 25000. */
    boolean rule4LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_05: attempts < 20. */
    boolean rule5Attempts(Bundle bundle) {
        return bundle.getAttempts() < 20;
    }

    /** BUNDLE_06: ratePercent < 7.89. */
    boolean rule6RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("7.89")) < 0;
    }

    /** BUNDLE_07: score > 25. */
    boolean rule7Score(Bundle bundle) {
        return bundle.getScore() > 25;
    }

    /** BUNDLE_08: amount < 250. */
    boolean rule8Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_09: feeAmount < 25000. */
    boolean rule9FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_10: term >= 39. */
    boolean rule10Term(Bundle bundle) {
        return bundle.getTerm() >= 39;
    }

    /** BUNDLE_11: priority >= 38. */
    boolean rule11Priority(Bundle bundle) {
        return bundle.getPriority() >= 38;
    }

    /** BUNDLE_12: limitAmount > 2500. */
    boolean rule12LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_13: attempts > 39. */
    boolean rule13Attempts(Bundle bundle) {
        return bundle.getAttempts() > 39;
    }

    /** BUNDLE_14: ratePercent > 17.47. */
    boolean rule14RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("17.47")) > 0;
    }

    /** BUNDLE_15: score < 11. */
    boolean rule15Score(Bundle bundle) {
        return bundle.getScore() < 11;
    }

    /** BUNDLE_16: amount > 10000. */
    boolean rule16Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_18: term >= 14. */
    boolean rule18Term(Bundle bundle) {
        return bundle.getTerm() >= 14;
    }

    /** BUNDLE_19: priority >= 4. */
    boolean rule19Priority(Bundle bundle) {
        return bundle.getPriority() >= 4;
    }

    /** BUNDLE_20: limitAmount > 500. */
    boolean rule20LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_21: attempts < 12. */
    boolean rule21Attempts(Bundle bundle) {
        return bundle.getAttempts() < 12;
    }

    /** BUNDLE_22: ratePercent >= 11.65. */
    boolean rule22RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.65")) >= 0;
    }

    /** BUNDLE_23: score >= 13. */
    boolean rule23Score(Bundle bundle) {
        return bundle.getScore() >= 13;
    }

    /** BUNDLE_24: amount > 500. */
    boolean rule24Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_25: feeAmount > 5000. */
    boolean rule25FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_26: term > 32. */
    boolean rule26Term(Bundle bundle) {
        return bundle.getTerm() > 32;
    }

    /** BUNDLE_27: priority >= 3. */
    boolean rule27Priority(Bundle bundle) {
        return bundle.getPriority() >= 3;
    }

    /** BUNDLE_28: limitAmount >= 10000. */
    boolean rule28LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_29: attempts < 3. */
    boolean rule29Attempts(Bundle bundle) {
        return bundle.getAttempts() < 3;
    }

    /** BUNDLE_30: ratePercent > 12.44. */
    boolean rule30RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("12.44")) > 0;
    }

    /** BUNDLE_31: score >= 11. */
    boolean rule31Score(Bundle bundle) {
        return bundle.getScore() >= 11;
    }

    /** BUNDLE_32: amount < 1000. */
    boolean rule32Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_33: feeAmount >= 1000. */
    boolean rule33FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_34: term < 25. */
    boolean rule34Term(Bundle bundle) {
        return bundle.getTerm() < 25;
    }

    /** BUNDLE_35: priority > 37. */
    boolean rule35Priority(Bundle bundle) {
        return bundle.getPriority() > 37;
    }

    /** BUNDLE_36: limitAmount >= 2500. */
    boolean rule36LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_37: attempts >= 32. */
    boolean rule37Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 32;
    }

    /** BUNDLE_38: ratePercent < 29.49. */
    boolean rule38RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("29.49")) < 0;
    }

    /** BUNDLE_39: score < 13. */
    boolean rule39Score(Bundle bundle) {
        return bundle.getScore() < 13;
    }

    /** BUNDLE_40: amount >= 1000. */
    boolean rule40Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_41: feeAmount > 10000. */
    boolean rule41FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_42: term > 21. */
    boolean rule42Term(Bundle bundle) {
        return bundle.getTerm() > 21;
    }

    /** BUNDLE_43: priority < 39. */
    boolean rule43Priority(Bundle bundle) {
        return bundle.getPriority() < 39;
    }

    /** BUNDLE_44: limitAmount >= 1000. */
    boolean rule44LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_45: attempts < 25. */
    boolean rule45Attempts(Bundle bundle) {
        return bundle.getAttempts() < 25;
    }

    /** BUNDLE_46: ratePercent >= 2.21. */
    boolean rule46RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("2.21")) >= 0;
    }

    /** BUNDLE_47: score >= 33. */
    boolean rule47Score(Bundle bundle) {
        return bundle.getScore() >= 33;
    }

    /** BUNDLE_48: amount >= 500. */
    boolean rule48Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_49: feeAmount > 2500. */
    boolean rule49FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_50: term > 21. */
    boolean rule50Term(Bundle bundle) {
        return bundle.getTerm() > 21;
    }

    /** BUNDLE_51: priority >= 26. */
    boolean rule51Priority(Bundle bundle) {
        return bundle.getPriority() >= 26;
    }

    /** BUNDLE_52: limitAmount > 2500. */
    boolean rule52LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_53: attempts > 16. */
    boolean rule53Attempts(Bundle bundle) {
        return bundle.getAttempts() > 16;
    }

    /** BUNDLE_54: ratePercent > 16.73. */
    boolean rule54RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("16.73")) > 0;
    }

    /** BUNDLE_55: score >= 36. */
    boolean rule55Score(Bundle bundle) {
        return bundle.getScore() >= 36;
    }

    /** BUNDLE_56: amount >= 1000. */
    boolean rule56Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_57: feeAmount >= 10000. */
    boolean rule57FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_58: term >= 7. */
    boolean rule58Term(Bundle bundle) {
        return bundle.getTerm() >= 7;
    }

    /** BUNDLE_59: priority > 8. */
    boolean rule59Priority(Bundle bundle) {
        return bundle.getPriority() > 8;
    }

    /** BUNDLE_60: limitAmount >= 500. */
    boolean rule60LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_61: attempts >= 8. */
    boolean rule61Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 8;
    }

    /** BUNDLE_62: ratePercent > 25.42. */
    boolean rule62RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("25.42")) > 0;
    }

    /** BUNDLE_63: score > 11. */
    boolean rule63Score(Bundle bundle) {
        return bundle.getScore() > 11;
    }

    /** BUNDLE_64: amount < 500. */
    boolean rule64Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_65: feeAmount < 1000. */
    boolean rule65FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_66: term >= 14. */
    boolean rule66Term(Bundle bundle) {
        return bundle.getTerm() >= 14;
    }

    /** BUNDLE_67: priority < 37. */
    boolean rule67Priority(Bundle bundle) {
        return bundle.getPriority() < 37;
    }

    /** BUNDLE_68: limitAmount < 25000. */
    boolean rule68LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_69: attempts >= 31. */
    boolean rule69Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 31;
    }

    /** BUNDLE_70: ratePercent >= 10.1. */
    boolean rule70RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("10.1")) >= 0;
    }

    /** BUNDLE_71: score >= 2. */
    boolean rule71Score(Bundle bundle) {
        return bundle.getScore() >= 2;
    }

    /** BUNDLE_72: amount < 2500. */
    boolean rule72Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_73: feeAmount >= 1000. */
    boolean rule73FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_74: term >= 38. */
    boolean rule74Term(Bundle bundle) {
        return bundle.getTerm() >= 38;
    }

    /** BUNDLE_75: priority > 17. */
    boolean rule75Priority(Bundle bundle) {
        return bundle.getPriority() > 17;
    }

    /** BUNDLE_76: limitAmount < 25000. */
    boolean rule76LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_77: attempts > 17. */
    boolean rule77Attempts(Bundle bundle) {
        return bundle.getAttempts() > 17;
    }

    /** BUNDLE_78: ratePercent > 17.66. */
    boolean rule78RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("17.66")) > 0;
    }

    /** BUNDLE_79: score >= 4. */
    boolean rule79Score(Bundle bundle) {
        return bundle.getScore() >= 4;
    }

    /** BUNDLE_80: amount < 10000. */
    boolean rule80Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_81: feeAmount > 500. */
    boolean rule81FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_82: term > 25. */
    boolean rule82Term(Bundle bundle) {
        return bundle.getTerm() > 25;
    }

    /** BUNDLE_83: priority > 30. */
    boolean rule83Priority(Bundle bundle) {
        return bundle.getPriority() > 30;
    }

    /** BUNDLE_84: limitAmount >= 250. */
    boolean rule84LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_85: attempts > 25. */
    boolean rule85Attempts(Bundle bundle) {
        return bundle.getAttempts() > 25;
    }

    /** BUNDLE_86: ratePercent < 13.71. */
    boolean rule86RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("13.71")) < 0;
    }

    /** BUNDLE_87: score < 35. */
    boolean rule87Score(Bundle bundle) {
        return bundle.getScore() < 35;
    }

    /** BUNDLE_88: amount > 2500. */
    boolean rule88Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_89: feeAmount < 1000. */
    boolean rule89FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_90: term > 6. */
    boolean rule90Term(Bundle bundle) {
        return bundle.getTerm() > 6;
    }

    /** BUNDLE_91: priority < 23. */
    boolean rule91Priority(Bundle bundle) {
        return bundle.getPriority() < 23;
    }

    /** BUNDLE_92: limitAmount > 500. */
    boolean rule92LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_93: attempts >= 30. */
    boolean rule93Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 30;
    }

    /** BUNDLE_94: ratePercent >= 16.39. */
    boolean rule94RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("16.39")) >= 0;
    }

    /** BUNDLE_95: score < 36. */
    boolean rule95Score(Bundle bundle) {
        return bundle.getScore() < 36;
    }

    /** BUNDLE_96: amount >= 500. */
    boolean rule96Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_98: term > 10. */
    boolean rule98Term(Bundle bundle) {
        return bundle.getTerm() > 10;
    }
}
