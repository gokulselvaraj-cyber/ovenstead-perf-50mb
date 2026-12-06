package com.ovenstead.pricing.portal.service;

import com.ovenstead.pricing.portal.domain.Bundle;
import com.ovenstead.pricing.portal.repository.BundleRepository;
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
        if (rule1RatePercent(bundle)) {
            problems.add("BUNDLE_01");
        }
        if (rule2Term(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3LimitAmount(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4Score(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5Amount(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6FeeAmount(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7Attempts(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8Priority(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9RatePercent(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Term(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11LimitAmount(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12Score(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13Amount(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14FeeAmount(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15Attempts(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16Priority(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17RatePercent(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Term(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19LimitAmount(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20Score(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21Amount(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22FeeAmount(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23Attempts(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24Priority(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25RatePercent(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Term(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27LimitAmount(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28Score(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29Amount(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30FeeAmount(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31Attempts(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32Priority(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33RatePercent(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34Term(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35LimitAmount(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36Score(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37Amount(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38FeeAmount(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39Attempts(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40Priority(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41RatePercent(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42Term(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43LimitAmount(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44Score(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45Amount(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46FeeAmount(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47Attempts(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48Priority(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49RatePercent(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50Term(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51LimitAmount(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52Score(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53Amount(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54FeeAmount(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55Attempts(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56Priority(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57RatePercent(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58Term(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59LimitAmount(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60Score(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61Amount(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62FeeAmount(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63Attempts(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64Priority(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65RatePercent(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66Term(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67LimitAmount(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68Score(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69Amount(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70FeeAmount(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71Attempts(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72Priority(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73RatePercent(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74Term(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75LimitAmount(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76Score(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77Amount(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78FeeAmount(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79Attempts(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80Priority(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81RatePercent(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82Term(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83LimitAmount(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84Score(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85Amount(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86FeeAmount(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87Attempts(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88Priority(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89RatePercent(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90Term(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91LimitAmount(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92Score(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93Amount(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94FeeAmount(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95Attempts(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96Priority(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97RatePercent(bundle)) {
            problems.add("BUNDLE_97");
        }
        return problems;
    }

    /** BUNDLE_01: ratePercent > 20.1. */
    boolean rule1RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("20.1")) > 0;
    }

    /** BUNDLE_02: term > 39. */
    boolean rule2Term(Bundle bundle) {
        return bundle.getTerm() > 39;
    }

    /** BUNDLE_03: limitAmount < 1000. */
    boolean rule3LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_04: score > 16. */
    boolean rule4Score(Bundle bundle) {
        return bundle.getScore() > 16;
    }

    /** BUNDLE_05: amount < 5000. */
    boolean rule5Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_06: feeAmount >= 250. */
    boolean rule6FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_07: attempts < 2. */
    boolean rule7Attempts(Bundle bundle) {
        return bundle.getAttempts() < 2;
    }

    /** BUNDLE_08: priority > 9. */
    boolean rule8Priority(Bundle bundle) {
        return bundle.getPriority() > 9;
    }

    /** BUNDLE_09: ratePercent > 1.13. */
    boolean rule9RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("1.13")) > 0;
    }

    /** BUNDLE_10: term >= 15. */
    boolean rule10Term(Bundle bundle) {
        return bundle.getTerm() >= 15;
    }

    /** BUNDLE_11: limitAmount >= 500. */
    boolean rule11LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_12: score > 31. */
    boolean rule12Score(Bundle bundle) {
        return bundle.getScore() > 31;
    }

    /** BUNDLE_13: amount >= 250. */
    boolean rule13Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_14: feeAmount < 250. */
    boolean rule14FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_15: attempts < 39. */
    boolean rule15Attempts(Bundle bundle) {
        return bundle.getAttempts() < 39;
    }

    /** BUNDLE_16: priority >= 8. */
    boolean rule16Priority(Bundle bundle) {
        return bundle.getPriority() >= 8;
    }

    /** BUNDLE_17: ratePercent >= 10.93. */
    boolean rule17RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("10.93")) >= 0;
    }

    /** BUNDLE_18: term >= 39. */
    boolean rule18Term(Bundle bundle) {
        return bundle.getTerm() >= 39;
    }

    /** BUNDLE_19: limitAmount > 25000. */
    boolean rule19LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_20: score > 2. */
    boolean rule20Score(Bundle bundle) {
        return bundle.getScore() > 2;
    }

    /** BUNDLE_21: amount < 5000. */
    boolean rule21Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_22: feeAmount >= 1000. */
    boolean rule22FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_23: attempts >= 38. */
    boolean rule23Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 38;
    }

    /** BUNDLE_24: priority >= 26. */
    boolean rule24Priority(Bundle bundle) {
        return bundle.getPriority() >= 26;
    }

    /** BUNDLE_25: ratePercent < 29.32. */
    boolean rule25RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("29.32")) < 0;
    }

    /** BUNDLE_26: term > 31. */
    boolean rule26Term(Bundle bundle) {
        return bundle.getTerm() > 31;
    }

    /** BUNDLE_27: limitAmount >= 1000. */
    boolean rule27LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_28: score < 22. */
    boolean rule28Score(Bundle bundle) {
        return bundle.getScore() < 22;
    }

    /** BUNDLE_29: amount >= 250. */
    boolean rule29Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_30: feeAmount < 250. */
    boolean rule30FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_31: attempts > 3. */
    boolean rule31Attempts(Bundle bundle) {
        return bundle.getAttempts() > 3;
    }

    /** BUNDLE_32: priority >= 37. */
    boolean rule32Priority(Bundle bundle) {
        return bundle.getPriority() >= 37;
    }

    /** BUNDLE_33: ratePercent >= 20.25. */
    boolean rule33RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("20.25")) >= 0;
    }

    /** BUNDLE_34: term < 10. */
    boolean rule34Term(Bundle bundle) {
        return bundle.getTerm() < 10;
    }

    /** BUNDLE_35: limitAmount < 1000. */
    boolean rule35LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_36: score >= 20. */
    boolean rule36Score(Bundle bundle) {
        return bundle.getScore() >= 20;
    }

    /** BUNDLE_37: amount < 250. */
    boolean rule37Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_38: feeAmount > 10000. */
    boolean rule38FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_39: attempts > 14. */
    boolean rule39Attempts(Bundle bundle) {
        return bundle.getAttempts() > 14;
    }

    /** BUNDLE_40: priority < 12. */
    boolean rule40Priority(Bundle bundle) {
        return bundle.getPriority() < 12;
    }

    /** BUNDLE_41: ratePercent < 21.37. */
    boolean rule41RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("21.37")) < 0;
    }

    /** BUNDLE_42: term >= 38. */
    boolean rule42Term(Bundle bundle) {
        return bundle.getTerm() >= 38;
    }

    /** BUNDLE_43: limitAmount < 5000. */
    boolean rule43LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_44: score >= 22. */
    boolean rule44Score(Bundle bundle) {
        return bundle.getScore() >= 22;
    }

    /** BUNDLE_45: amount >= 1000. */
    boolean rule45Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_46: feeAmount < 500. */
    boolean rule46FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_47: attempts < 4. */
    boolean rule47Attempts(Bundle bundle) {
        return bundle.getAttempts() < 4;
    }

    /** BUNDLE_48: priority >= 17. */
    boolean rule48Priority(Bundle bundle) {
        return bundle.getPriority() >= 17;
    }

    /** BUNDLE_49: ratePercent > 2.76. */
    boolean rule49RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("2.76")) > 0;
    }

    /** BUNDLE_50: term > 4. */
    boolean rule50Term(Bundle bundle) {
        return bundle.getTerm() > 4;
    }

    /** BUNDLE_51: limitAmount < 500. */
    boolean rule51LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_52: score < 32. */
    boolean rule52Score(Bundle bundle) {
        return bundle.getScore() < 32;
    }

    /** BUNDLE_53: amount < 2500. */
    boolean rule53Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_54: feeAmount < 2500. */
    boolean rule54FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_55: attempts > 2. */
    boolean rule55Attempts(Bundle bundle) {
        return bundle.getAttempts() > 2;
    }

    /** BUNDLE_56: priority < 18. */
    boolean rule56Priority(Bundle bundle) {
        return bundle.getPriority() < 18;
    }

    /** BUNDLE_57: ratePercent < 7.83. */
    boolean rule57RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("7.83")) < 0;
    }

    /** BUNDLE_58: term < 32. */
    boolean rule58Term(Bundle bundle) {
        return bundle.getTerm() < 32;
    }

    /** BUNDLE_59: limitAmount >= 1000. */
    boolean rule59LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_60: score > 31. */
    boolean rule60Score(Bundle bundle) {
        return bundle.getScore() > 31;
    }

    /** BUNDLE_61: amount > 500. */
    boolean rule61Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_62: feeAmount < 1000. */
    boolean rule62FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_63: attempts > 24. */
    boolean rule63Attempts(Bundle bundle) {
        return bundle.getAttempts() > 24;
    }

    /** BUNDLE_64: priority >= 40. */
    boolean rule64Priority(Bundle bundle) {
        return bundle.getPriority() >= 40;
    }

    /** BUNDLE_65: ratePercent < 29.81. */
    boolean rule65RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("29.81")) < 0;
    }

    /** BUNDLE_66: term > 13. */
    boolean rule66Term(Bundle bundle) {
        return bundle.getTerm() > 13;
    }

    /** BUNDLE_67: limitAmount < 1000. */
    boolean rule67LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_68: score >= 40. */
    boolean rule68Score(Bundle bundle) {
        return bundle.getScore() >= 40;
    }

    /** BUNDLE_69: amount >= 25000. */
    boolean rule69Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_70: feeAmount >= 2500. */
    boolean rule70FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_71: attempts >= 31. */
    boolean rule71Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 31;
    }

    /** BUNDLE_72: priority < 32. */
    boolean rule72Priority(Bundle bundle) {
        return bundle.getPriority() < 32;
    }

    /** BUNDLE_73: ratePercent < 11.56. */
    boolean rule73RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.56")) < 0;
    }

    /** BUNDLE_74: term >= 15. */
    boolean rule74Term(Bundle bundle) {
        return bundle.getTerm() >= 15;
    }

    /** BUNDLE_75: limitAmount < 500. */
    boolean rule75LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_76: score >= 37. */
    boolean rule76Score(Bundle bundle) {
        return bundle.getScore() >= 37;
    }

    /** BUNDLE_77: amount > 25000. */
    boolean rule77Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_78: feeAmount < 2500. */
    boolean rule78FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_79: attempts >= 22. */
    boolean rule79Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 22;
    }

    /** BUNDLE_80: priority > 27. */
    boolean rule80Priority(Bundle bundle) {
        return bundle.getPriority() > 27;
    }

    /** BUNDLE_81: ratePercent < 1.46. */
    boolean rule81RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("1.46")) < 0;
    }

    /** BUNDLE_82: term > 33. */
    boolean rule82Term(Bundle bundle) {
        return bundle.getTerm() > 33;
    }

    /** BUNDLE_83: limitAmount >= 1000. */
    boolean rule83LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_84: score > 37. */
    boolean rule84Score(Bundle bundle) {
        return bundle.getScore() > 37;
    }

    /** BUNDLE_85: amount > 2500. */
    boolean rule85Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_86: feeAmount < 250. */
    boolean rule86FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_87: attempts >= 30. */
    boolean rule87Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 30;
    }

    /** BUNDLE_88: priority >= 33. */
    boolean rule88Priority(Bundle bundle) {
        return bundle.getPriority() >= 33;
    }

    /** BUNDLE_89: ratePercent > 21.71. */
    boolean rule89RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("21.71")) > 0;
    }

    /** BUNDLE_90: term >= 19. */
    boolean rule90Term(Bundle bundle) {
        return bundle.getTerm() >= 19;
    }

    /** BUNDLE_91: limitAmount < 1000. */
    boolean rule91LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_92: score > 12. */
    boolean rule92Score(Bundle bundle) {
        return bundle.getScore() > 12;
    }

    /** BUNDLE_93: amount > 250. */
    boolean rule93Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_94: feeAmount >= 500. */
    boolean rule94FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_95: attempts < 4. */
    boolean rule95Attempts(Bundle bundle) {
        return bundle.getAttempts() < 4;
    }

    /** BUNDLE_96: priority < 2. */
    boolean rule96Priority(Bundle bundle) {
        return bundle.getPriority() < 2;
    }

    /** BUNDLE_97: ratePercent >= 11.21. */
    boolean rule97RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.21")) >= 0;
    }
}
