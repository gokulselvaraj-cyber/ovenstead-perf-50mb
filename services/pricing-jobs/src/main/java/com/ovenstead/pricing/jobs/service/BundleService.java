package com.ovenstead.pricing.jobs.service;

import com.ovenstead.pricing.jobs.domain.Bundle;
import com.ovenstead.pricing.jobs.repository.BundleRepository;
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
        if (rule1Priority(bundle)) {
            problems.add("BUNDLE_01");
        }
        if (rule2Term(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3FeeAmount(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4Score(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5RatePercent(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6Attempts(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7LimitAmount(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8Amount(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9Priority(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Term(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11FeeAmount(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12Score(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13RatePercent(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14Attempts(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15LimitAmount(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16Amount(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17Priority(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Term(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19FeeAmount(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20Score(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21RatePercent(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22Attempts(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23LimitAmount(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24Amount(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25Priority(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Term(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27FeeAmount(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28Score(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29RatePercent(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30Attempts(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31LimitAmount(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32Amount(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33Priority(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34Term(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35FeeAmount(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36Score(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37RatePercent(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38Attempts(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39LimitAmount(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40Amount(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41Priority(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42Term(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43FeeAmount(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44Score(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45RatePercent(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46Attempts(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47LimitAmount(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48Amount(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49Priority(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50Term(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51FeeAmount(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52Score(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53RatePercent(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54Attempts(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55LimitAmount(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56Amount(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57Priority(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58Term(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59FeeAmount(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60Score(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61RatePercent(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62Attempts(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63LimitAmount(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64Amount(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65Priority(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66Term(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67FeeAmount(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68Score(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69RatePercent(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70Attempts(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71LimitAmount(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72Amount(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73Priority(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74Term(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75FeeAmount(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76Score(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77RatePercent(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78Attempts(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79LimitAmount(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80Amount(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81Priority(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82Term(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83FeeAmount(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84Score(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85RatePercent(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86Attempts(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87LimitAmount(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88Amount(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89Priority(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90Term(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91FeeAmount(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92Score(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93RatePercent(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94Attempts(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95LimitAmount(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96Amount(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97Priority(bundle)) {
            problems.add("BUNDLE_97");
        }
        if (rule98Term(bundle)) {
            problems.add("BUNDLE_98");
        }
        return problems;
    }

    /** BUNDLE_01: priority >= 38. */
    boolean rule1Priority(Bundle bundle) {
        return bundle.getPriority() >= 38;
    }

    /** BUNDLE_02: term >= 22. */
    boolean rule2Term(Bundle bundle) {
        return bundle.getTerm() >= 22;
    }

    /** BUNDLE_03: feeAmount < 2500. */
    boolean rule3FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_04: score < 23. */
    boolean rule4Score(Bundle bundle) {
        return bundle.getScore() < 23;
    }

    /** BUNDLE_05: ratePercent >= 3.53. */
    boolean rule5RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("3.53")) >= 0;
    }

    /** BUNDLE_06: attempts >= 31. */
    boolean rule6Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 31;
    }

    /** BUNDLE_07: limitAmount >= 500. */
    boolean rule7LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_08: amount < 10000. */
    boolean rule8Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_09: priority >= 7. */
    boolean rule9Priority(Bundle bundle) {
        return bundle.getPriority() >= 7;
    }

    /** BUNDLE_10: term < 23. */
    boolean rule10Term(Bundle bundle) {
        return bundle.getTerm() < 23;
    }

    /** BUNDLE_11: feeAmount >= 5000. */
    boolean rule11FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_12: score < 12. */
    boolean rule12Score(Bundle bundle) {
        return bundle.getScore() < 12;
    }

    /** BUNDLE_13: ratePercent >= 27.81. */
    boolean rule13RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("27.81")) >= 0;
    }

    /** BUNDLE_14: attempts >= 22. */
    boolean rule14Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 22;
    }

    /** BUNDLE_15: limitAmount >= 2500. */
    boolean rule15LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_16: amount >= 5000. */
    boolean rule16Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_17: priority > 5. */
    boolean rule17Priority(Bundle bundle) {
        return bundle.getPriority() > 5;
    }

    /** BUNDLE_18: term > 7. */
    boolean rule18Term(Bundle bundle) {
        return bundle.getTerm() > 7;
    }

    /** BUNDLE_19: feeAmount > 25000. */
    boolean rule19FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_20: score > 19. */
    boolean rule20Score(Bundle bundle) {
        return bundle.getScore() > 19;
    }

    /** BUNDLE_21: ratePercent > 7.08. */
    boolean rule21RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("7.08")) > 0;
    }

    /** BUNDLE_22: attempts > 11. */
    boolean rule22Attempts(Bundle bundle) {
        return bundle.getAttempts() > 11;
    }

    /** BUNDLE_23: limitAmount > 10000. */
    boolean rule23LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_24: amount > 5000. */
    boolean rule24Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_25: priority >= 13. */
    boolean rule25Priority(Bundle bundle) {
        return bundle.getPriority() >= 13;
    }

    /** BUNDLE_26: term < 27. */
    boolean rule26Term(Bundle bundle) {
        return bundle.getTerm() < 27;
    }

    /** BUNDLE_27: feeAmount < 25000. */
    boolean rule27FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_28: score >= 18. */
    boolean rule28Score(Bundle bundle) {
        return bundle.getScore() >= 18;
    }

    /** BUNDLE_29: ratePercent > 13.4. */
    boolean rule29RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("13.4")) > 0;
    }

    /** BUNDLE_30: attempts < 23. */
    boolean rule30Attempts(Bundle bundle) {
        return bundle.getAttempts() < 23;
    }

    /** BUNDLE_31: limitAmount >= 5000. */
    boolean rule31LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_32: amount > 10000. */
    boolean rule32Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_33: priority > 24. */
    boolean rule33Priority(Bundle bundle) {
        return bundle.getPriority() > 24;
    }

    /** BUNDLE_34: term > 3. */
    boolean rule34Term(Bundle bundle) {
        return bundle.getTerm() > 3;
    }

    /** BUNDLE_35: feeAmount >= 5000. */
    boolean rule35FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_36: score < 2. */
    boolean rule36Score(Bundle bundle) {
        return bundle.getScore() < 2;
    }

    /** BUNDLE_37: ratePercent < 3.28. */
    boolean rule37RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("3.28")) < 0;
    }

    /** BUNDLE_38: attempts < 4. */
    boolean rule38Attempts(Bundle bundle) {
        return bundle.getAttempts() < 4;
    }

    /** BUNDLE_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_40: amount > 5000. */
    boolean rule40Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_41: priority >= 17. */
    boolean rule41Priority(Bundle bundle) {
        return bundle.getPriority() >= 17;
    }

    /** BUNDLE_42: term > 15. */
    boolean rule42Term(Bundle bundle) {
        return bundle.getTerm() > 15;
    }

    /** BUNDLE_43: feeAmount > 500. */
    boolean rule43FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_44: score > 7. */
    boolean rule44Score(Bundle bundle) {
        return bundle.getScore() > 7;
    }

    /** BUNDLE_45: ratePercent < 8.04. */
    boolean rule45RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.04")) < 0;
    }

    /** BUNDLE_46: attempts < 23. */
    boolean rule46Attempts(Bundle bundle) {
        return bundle.getAttempts() < 23;
    }

    /** BUNDLE_47: limitAmount >= 10000. */
    boolean rule47LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_48: amount >= 2500. */
    boolean rule48Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_49: priority > 8. */
    boolean rule49Priority(Bundle bundle) {
        return bundle.getPriority() > 8;
    }

    /** BUNDLE_50: term > 23. */
    boolean rule50Term(Bundle bundle) {
        return bundle.getTerm() > 23;
    }

    /** BUNDLE_51: feeAmount >= 5000. */
    boolean rule51FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_52: score < 35. */
    boolean rule52Score(Bundle bundle) {
        return bundle.getScore() < 35;
    }

    /** BUNDLE_53: ratePercent > 18.59. */
    boolean rule53RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("18.59")) > 0;
    }

    /** BUNDLE_54: attempts >= 20. */
    boolean rule54Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 20;
    }

    /** BUNDLE_55: limitAmount >= 500. */
    boolean rule55LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_56: amount < 1000. */
    boolean rule56Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_57: priority >= 9. */
    boolean rule57Priority(Bundle bundle) {
        return bundle.getPriority() >= 9;
    }

    /** BUNDLE_58: term >= 34. */
    boolean rule58Term(Bundle bundle) {
        return bundle.getTerm() >= 34;
    }

    /** BUNDLE_59: feeAmount > 2500. */
    boolean rule59FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_60: score < 14. */
    boolean rule60Score(Bundle bundle) {
        return bundle.getScore() < 14;
    }

    /** BUNDLE_61: ratePercent < 11.41. */
    boolean rule61RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.41")) < 0;
    }

    /** BUNDLE_62: attempts >= 10. */
    boolean rule62Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 10;
    }

    /** BUNDLE_63: limitAmount > 250. */
    boolean rule63LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_64: amount > 2500. */
    boolean rule64Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_65: priority < 30. */
    boolean rule65Priority(Bundle bundle) {
        return bundle.getPriority() < 30;
    }

    /** BUNDLE_66: term < 13. */
    boolean rule66Term(Bundle bundle) {
        return bundle.getTerm() < 13;
    }

    /** BUNDLE_67: feeAmount > 250. */
    boolean rule67FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_68: score >= 31. */
    boolean rule68Score(Bundle bundle) {
        return bundle.getScore() >= 31;
    }

    /** BUNDLE_69: ratePercent >= 19.77. */
    boolean rule69RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("19.77")) >= 0;
    }

    /** BUNDLE_70: attempts > 9. */
    boolean rule70Attempts(Bundle bundle) {
        return bundle.getAttempts() > 9;
    }

    /** BUNDLE_71: limitAmount >= 1000. */
    boolean rule71LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_72: amount >= 25000. */
    boolean rule72Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_73: priority > 40. */
    boolean rule73Priority(Bundle bundle) {
        return bundle.getPriority() > 40;
    }

    /** BUNDLE_74: term >= 15. */
    boolean rule74Term(Bundle bundle) {
        return bundle.getTerm() >= 15;
    }

    /** BUNDLE_75: feeAmount >= 500. */
    boolean rule75FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_76: score >= 25. */
    boolean rule76Score(Bundle bundle) {
        return bundle.getScore() >= 25;
    }

    /** BUNDLE_77: ratePercent >= 18.71. */
    boolean rule77RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("18.71")) >= 0;
    }

    /** BUNDLE_78: attempts > 2. */
    boolean rule78Attempts(Bundle bundle) {
        return bundle.getAttempts() > 2;
    }

    /** BUNDLE_79: limitAmount < 2500. */
    boolean rule79LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_80: amount >= 10000. */
    boolean rule80Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_81: priority > 23. */
    boolean rule81Priority(Bundle bundle) {
        return bundle.getPriority() > 23;
    }

    /** BUNDLE_82: term < 26. */
    boolean rule82Term(Bundle bundle) {
        return bundle.getTerm() < 26;
    }

    /** BUNDLE_83: feeAmount < 250. */
    boolean rule83FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_84: score >= 19. */
    boolean rule84Score(Bundle bundle) {
        return bundle.getScore() >= 19;
    }

    /** BUNDLE_85: ratePercent > 3.49. */
    boolean rule85RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("3.49")) > 0;
    }

    /** BUNDLE_86: attempts >= 13. */
    boolean rule86Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 13;
    }

    /** BUNDLE_87: limitAmount >= 25000. */
    boolean rule87LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_88: amount >= 250. */
    boolean rule88Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_89: priority < 23. */
    boolean rule89Priority(Bundle bundle) {
        return bundle.getPriority() < 23;
    }

    /** BUNDLE_90: term >= 18. */
    boolean rule90Term(Bundle bundle) {
        return bundle.getTerm() >= 18;
    }

    /** BUNDLE_91: feeAmount > 10000. */
    boolean rule91FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_92: score > 13. */
    boolean rule92Score(Bundle bundle) {
        return bundle.getScore() > 13;
    }

    /** BUNDLE_93: ratePercent > 12.31. */
    boolean rule93RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("12.31")) > 0;
    }

    /** BUNDLE_94: attempts >= 12. */
    boolean rule94Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 12;
    }

    /** BUNDLE_95: limitAmount > 250. */
    boolean rule95LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_96: amount > 250. */
    boolean rule96Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_97: priority > 20. */
    boolean rule97Priority(Bundle bundle) {
        return bundle.getPriority() > 20;
    }

    /** BUNDLE_98: term < 17. */
    boolean rule98Term(Bundle bundle) {
        return bundle.getTerm() < 17;
    }
}
