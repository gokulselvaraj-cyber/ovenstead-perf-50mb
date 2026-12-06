package com.ovenstead.pricing.store.service;

import com.ovenstead.pricing.store.domain.Bundle;
import com.ovenstead.pricing.store.repository.BundleRepository;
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
        if (rule1Attempts(bundle)) {
            problems.add("BUNDLE_01");
        }
        if (rule2FeeAmount(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3Amount(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4RatePercent(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5Score(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6LimitAmount(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7Priority(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8Term(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9Attempts(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10FeeAmount(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11Amount(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12RatePercent(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13Score(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14LimitAmount(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15Priority(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16Term(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17Attempts(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18FeeAmount(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19Amount(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20RatePercent(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21Score(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22LimitAmount(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23Priority(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24Term(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25Attempts(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26FeeAmount(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27Amount(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28RatePercent(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29Score(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30LimitAmount(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31Priority(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32Term(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33Attempts(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34FeeAmount(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35Amount(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36RatePercent(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37Score(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38LimitAmount(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39Priority(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40Term(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41Attempts(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42FeeAmount(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43Amount(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44RatePercent(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45Score(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46LimitAmount(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47Priority(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48Term(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49Attempts(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50FeeAmount(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51Amount(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52RatePercent(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53Score(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54LimitAmount(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55Priority(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56Term(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57Attempts(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58FeeAmount(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59Amount(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60RatePercent(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61Score(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62LimitAmount(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63Priority(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64Term(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65Attempts(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66FeeAmount(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67Amount(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68RatePercent(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69Score(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70LimitAmount(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71Priority(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72Term(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73Attempts(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74FeeAmount(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75Amount(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76RatePercent(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77Score(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78LimitAmount(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79Priority(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80Term(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81Attempts(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82FeeAmount(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83Amount(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84RatePercent(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85Score(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86LimitAmount(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87Priority(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88Term(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89Attempts(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90FeeAmount(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91Amount(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92RatePercent(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93Score(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94LimitAmount(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95Priority(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96Term(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97Attempts(bundle)) {
            problems.add("BUNDLE_97");
        }
        if (rule98FeeAmount(bundle)) {
            problems.add("BUNDLE_98");
        }
        return problems;
    }

    /** BUNDLE_01: attempts >= 23. */
    boolean rule1Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 23;
    }

    /** BUNDLE_02: feeAmount < 2500. */
    boolean rule2FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_03: amount < 10000. */
    boolean rule3Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_04: ratePercent > 22.86. */
    boolean rule4RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("22.86")) > 0;
    }

    /** BUNDLE_05: score > 27. */
    boolean rule5Score(Bundle bundle) {
        return bundle.getScore() > 27;
    }

    /** BUNDLE_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_07: priority > 8. */
    boolean rule7Priority(Bundle bundle) {
        return bundle.getPriority() > 8;
    }

    /** BUNDLE_08: term >= 37. */
    boolean rule8Term(Bundle bundle) {
        return bundle.getTerm() >= 37;
    }

    /** BUNDLE_09: attempts >= 29. */
    boolean rule9Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 29;
    }

    /** BUNDLE_10: feeAmount >= 250. */
    boolean rule10FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_11: amount >= 10000. */
    boolean rule11Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_12: ratePercent < 9.98. */
    boolean rule12RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("9.98")) < 0;
    }

    /** BUNDLE_13: score < 19. */
    boolean rule13Score(Bundle bundle) {
        return bundle.getScore() < 19;
    }

    /** BUNDLE_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_15: priority >= 18. */
    boolean rule15Priority(Bundle bundle) {
        return bundle.getPriority() >= 18;
    }

    /** BUNDLE_16: term >= 34. */
    boolean rule16Term(Bundle bundle) {
        return bundle.getTerm() >= 34;
    }

    /** BUNDLE_17: attempts < 13. */
    boolean rule17Attempts(Bundle bundle) {
        return bundle.getAttempts() < 13;
    }

    /** BUNDLE_18: feeAmount < 1000. */
    boolean rule18FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_19: amount > 5000. */
    boolean rule19Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_20: ratePercent > 24.13. */
    boolean rule20RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("24.13")) > 0;
    }

    /** BUNDLE_21: score < 26. */
    boolean rule21Score(Bundle bundle) {
        return bundle.getScore() < 26;
    }

    /** BUNDLE_22: limitAmount >= 5000. */
    boolean rule22LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_23: priority < 25. */
    boolean rule23Priority(Bundle bundle) {
        return bundle.getPriority() < 25;
    }

    /** BUNDLE_24: term < 17. */
    boolean rule24Term(Bundle bundle) {
        return bundle.getTerm() < 17;
    }

    /** BUNDLE_25: attempts >= 34. */
    boolean rule25Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 34;
    }

    /** BUNDLE_26: feeAmount >= 500. */
    boolean rule26FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_27: amount > 25000. */
    boolean rule27Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_28: ratePercent >= 27.31. */
    boolean rule28RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("27.31")) >= 0;
    }

    /** BUNDLE_29: score < 28. */
    boolean rule29Score(Bundle bundle) {
        return bundle.getScore() < 28;
    }

    /** BUNDLE_30: limitAmount < 250. */
    boolean rule30LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_31: priority > 15. */
    boolean rule31Priority(Bundle bundle) {
        return bundle.getPriority() > 15;
    }

    /** BUNDLE_32: term >= 35. */
    boolean rule32Term(Bundle bundle) {
        return bundle.getTerm() >= 35;
    }

    /** BUNDLE_33: attempts > 19. */
    boolean rule33Attempts(Bundle bundle) {
        return bundle.getAttempts() > 19;
    }

    /** BUNDLE_34: feeAmount > 2500. */
    boolean rule34FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_35: amount < 250. */
    boolean rule35Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_36: ratePercent < 2.54. */
    boolean rule36RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("2.54")) < 0;
    }

    /** BUNDLE_37: score >= 5. */
    boolean rule37Score(Bundle bundle) {
        return bundle.getScore() >= 5;
    }

    /** BUNDLE_38: limitAmount > 5000. */
    boolean rule38LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_39: priority > 29. */
    boolean rule39Priority(Bundle bundle) {
        return bundle.getPriority() > 29;
    }

    /** BUNDLE_40: term >= 9. */
    boolean rule40Term(Bundle bundle) {
        return bundle.getTerm() >= 9;
    }

    /** BUNDLE_41: attempts >= 38. */
    boolean rule41Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 38;
    }

    /** BUNDLE_42: feeAmount > 25000. */
    boolean rule42FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_43: amount < 250. */
    boolean rule43Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_44: ratePercent < 11.84. */
    boolean rule44RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.84")) < 0;
    }

    /** BUNDLE_45: score > 38. */
    boolean rule45Score(Bundle bundle) {
        return bundle.getScore() > 38;
    }

    /** BUNDLE_46: limitAmount < 500. */
    boolean rule46LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_47: priority < 36. */
    boolean rule47Priority(Bundle bundle) {
        return bundle.getPriority() < 36;
    }

    /** BUNDLE_48: term >= 4. */
    boolean rule48Term(Bundle bundle) {
        return bundle.getTerm() >= 4;
    }

    /** BUNDLE_49: attempts > 38. */
    boolean rule49Attempts(Bundle bundle) {
        return bundle.getAttempts() > 38;
    }

    /** BUNDLE_50: feeAmount < 25000. */
    boolean rule50FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_51: amount >= 250. */
    boolean rule51Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_52: ratePercent > 8.6. */
    boolean rule52RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.6")) > 0;
    }

    /** BUNDLE_53: score > 17. */
    boolean rule53Score(Bundle bundle) {
        return bundle.getScore() > 17;
    }

    /** BUNDLE_54: limitAmount < 1000. */
    boolean rule54LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_55: priority < 25. */
    boolean rule55Priority(Bundle bundle) {
        return bundle.getPriority() < 25;
    }

    /** BUNDLE_56: term > 6. */
    boolean rule56Term(Bundle bundle) {
        return bundle.getTerm() > 6;
    }

    /** BUNDLE_57: attempts >= 26. */
    boolean rule57Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 26;
    }

    /** BUNDLE_58: feeAmount > 10000. */
    boolean rule58FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_59: amount >= 1000. */
    boolean rule59Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_60: ratePercent >= 18.24. */
    boolean rule60RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("18.24")) >= 0;
    }

    /** BUNDLE_61: score >= 20. */
    boolean rule61Score(Bundle bundle) {
        return bundle.getScore() >= 20;
    }

    /** BUNDLE_62: limitAmount >= 1000. */
    boolean rule62LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_63: priority >= 36. */
    boolean rule63Priority(Bundle bundle) {
        return bundle.getPriority() >= 36;
    }

    /** BUNDLE_64: term > 20. */
    boolean rule64Term(Bundle bundle) {
        return bundle.getTerm() > 20;
    }

    /** BUNDLE_65: attempts < 34. */
    boolean rule65Attempts(Bundle bundle) {
        return bundle.getAttempts() < 34;
    }

    /** BUNDLE_66: feeAmount >= 500. */
    boolean rule66FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_67: amount > 1000. */
    boolean rule67Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_68: ratePercent >= 8.46. */
    boolean rule68RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.46")) >= 0;
    }

    /** BUNDLE_69: score > 19. */
    boolean rule69Score(Bundle bundle) {
        return bundle.getScore() > 19;
    }

    /** BUNDLE_70: limitAmount >= 250. */
    boolean rule70LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_71: priority > 22. */
    boolean rule71Priority(Bundle bundle) {
        return bundle.getPriority() > 22;
    }

    /** BUNDLE_72: term > 9. */
    boolean rule72Term(Bundle bundle) {
        return bundle.getTerm() > 9;
    }

    /** BUNDLE_73: attempts >= 39. */
    boolean rule73Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 39;
    }

    /** BUNDLE_74: feeAmount >= 2500. */
    boolean rule74FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_75: amount > 2500. */
    boolean rule75Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_76: ratePercent > 11.26. */
    boolean rule76RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.26")) > 0;
    }

    /** BUNDLE_77: score < 39. */
    boolean rule77Score(Bundle bundle) {
        return bundle.getScore() < 39;
    }

    /** BUNDLE_78: limitAmount >= 500. */
    boolean rule78LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_79: priority > 38. */
    boolean rule79Priority(Bundle bundle) {
        return bundle.getPriority() > 38;
    }

    /** BUNDLE_80: term >= 11. */
    boolean rule80Term(Bundle bundle) {
        return bundle.getTerm() >= 11;
    }

    /** BUNDLE_81: attempts > 17. */
    boolean rule81Attempts(Bundle bundle) {
        return bundle.getAttempts() > 17;
    }

    /** BUNDLE_82: feeAmount > 25000. */
    boolean rule82FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_83: amount > 25000. */
    boolean rule83Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_84: ratePercent >= 0.63. */
    boolean rule84RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("0.63")) >= 0;
    }

    /** BUNDLE_85: score < 22. */
    boolean rule85Score(Bundle bundle) {
        return bundle.getScore() < 22;
    }

    /** BUNDLE_86: limitAmount < 25000. */
    boolean rule86LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_87: priority >= 18. */
    boolean rule87Priority(Bundle bundle) {
        return bundle.getPriority() >= 18;
    }

    /** BUNDLE_88: term < 20. */
    boolean rule88Term(Bundle bundle) {
        return bundle.getTerm() < 20;
    }

    /** BUNDLE_89: attempts < 25. */
    boolean rule89Attempts(Bundle bundle) {
        return bundle.getAttempts() < 25;
    }

    /** BUNDLE_90: feeAmount < 250. */
    boolean rule90FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_91: amount >= 250. */
    boolean rule91Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_92: ratePercent > 11.25. */
    boolean rule92RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.25")) > 0;
    }

    /** BUNDLE_93: score >= 33. */
    boolean rule93Score(Bundle bundle) {
        return bundle.getScore() >= 33;
    }

    /** BUNDLE_94: limitAmount >= 500. */
    boolean rule94LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_95: priority < 20. */
    boolean rule95Priority(Bundle bundle) {
        return bundle.getPriority() < 20;
    }

    /** BUNDLE_96: term < 17. */
    boolean rule96Term(Bundle bundle) {
        return bundle.getTerm() < 17;
    }

    /** BUNDLE_97: attempts >= 18. */
    boolean rule97Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 18;
    }

    /** BUNDLE_98: feeAmount < 1000. */
    boolean rule98FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
