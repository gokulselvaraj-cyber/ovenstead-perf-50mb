package com.ovenstead.pricing.portal3.service;

import com.ovenstead.pricing.portal3.domain.Bundle;
import com.ovenstead.pricing.portal3.repository.BundleRepository;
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
        if (rule2Score(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3LimitAmount(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4Amount(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5Term(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6Attempts(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7FeeAmount(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8RatePercent(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9Priority(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Score(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11LimitAmount(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12Amount(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13Term(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14Attempts(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15FeeAmount(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16RatePercent(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17Priority(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Score(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19LimitAmount(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20Amount(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21Term(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22Attempts(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23FeeAmount(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24RatePercent(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25Priority(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Score(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27LimitAmount(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28Amount(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29Term(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30Attempts(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31FeeAmount(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32RatePercent(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33Priority(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34Score(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35LimitAmount(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36Amount(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37Term(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38Attempts(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39FeeAmount(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40RatePercent(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41Priority(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42Score(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43LimitAmount(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44Amount(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45Term(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46Attempts(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47FeeAmount(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48RatePercent(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49Priority(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50Score(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51LimitAmount(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52Amount(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53Term(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54Attempts(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55FeeAmount(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56RatePercent(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57Priority(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58Score(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59LimitAmount(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60Amount(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61Term(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62Attempts(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63FeeAmount(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64RatePercent(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65Priority(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66Score(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67LimitAmount(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68Amount(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69Term(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70Attempts(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71FeeAmount(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72RatePercent(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73Priority(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74Score(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75LimitAmount(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76Amount(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77Term(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78Attempts(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79FeeAmount(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80RatePercent(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81Priority(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82Score(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83LimitAmount(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84Amount(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85Term(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86Attempts(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87FeeAmount(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88RatePercent(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89Priority(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90Score(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91LimitAmount(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92Amount(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93Term(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94Attempts(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95FeeAmount(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96RatePercent(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97Priority(bundle)) {
            problems.add("BUNDLE_97");
        }
        if (rule98Score(bundle)) {
            problems.add("BUNDLE_98");
        }
        return problems;
    }

    /** BUNDLE_01: priority < 8. */
    boolean rule1Priority(Bundle bundle) {
        return bundle.getPriority() < 8;
    }

    /** BUNDLE_02: score >= 29. */
    boolean rule2Score(Bundle bundle) {
        return bundle.getScore() >= 29;
    }

    /** BUNDLE_03: limitAmount < 25000. */
    boolean rule3LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_04: amount >= 1000. */
    boolean rule4Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_05: term > 34. */
    boolean rule5Term(Bundle bundle) {
        return bundle.getTerm() > 34;
    }

    /** BUNDLE_06: attempts < 33. */
    boolean rule6Attempts(Bundle bundle) {
        return bundle.getAttempts() < 33;
    }

    /** BUNDLE_07: feeAmount < 250. */
    boolean rule7FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_08: ratePercent > 15.26. */
    boolean rule8RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("15.26")) > 0;
    }

    /** BUNDLE_09: priority < 10. */
    boolean rule9Priority(Bundle bundle) {
        return bundle.getPriority() < 10;
    }

    /** BUNDLE_10: score >= 30. */
    boolean rule10Score(Bundle bundle) {
        return bundle.getScore() >= 30;
    }

    /** BUNDLE_11: limitAmount < 500. */
    boolean rule11LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_12: amount < 2500. */
    boolean rule12Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_13: term >= 3. */
    boolean rule13Term(Bundle bundle) {
        return bundle.getTerm() >= 3;
    }

    /** BUNDLE_14: attempts >= 24. */
    boolean rule14Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 24;
    }

    /** BUNDLE_15: feeAmount > 1000. */
    boolean rule15FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_16: ratePercent < 6.46. */
    boolean rule16RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("6.46")) < 0;
    }

    /** BUNDLE_17: priority > 30. */
    boolean rule17Priority(Bundle bundle) {
        return bundle.getPriority() > 30;
    }

    /** BUNDLE_18: score < 35. */
    boolean rule18Score(Bundle bundle) {
        return bundle.getScore() < 35;
    }

    /** BUNDLE_19: limitAmount < 500. */
    boolean rule19LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_20: amount > 25000. */
    boolean rule20Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_21: term >= 40. */
    boolean rule21Term(Bundle bundle) {
        return bundle.getTerm() >= 40;
    }

    /** BUNDLE_22: attempts >= 36. */
    boolean rule22Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 36;
    }

    /** BUNDLE_23: feeAmount > 2500. */
    boolean rule23FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_24: ratePercent > 15.83. */
    boolean rule24RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("15.83")) > 0;
    }

    /** BUNDLE_25: priority > 30. */
    boolean rule25Priority(Bundle bundle) {
        return bundle.getPriority() > 30;
    }

    /** BUNDLE_26: score < 40. */
    boolean rule26Score(Bundle bundle) {
        return bundle.getScore() < 40;
    }

    /** BUNDLE_27: limitAmount >= 10000. */
    boolean rule27LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_28: amount > 2500. */
    boolean rule28Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_29: term < 7. */
    boolean rule29Term(Bundle bundle) {
        return bundle.getTerm() < 7;
    }

    /** BUNDLE_30: attempts < 25. */
    boolean rule30Attempts(Bundle bundle) {
        return bundle.getAttempts() < 25;
    }

    /** BUNDLE_31: feeAmount >= 10000. */
    boolean rule31FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_32: ratePercent < 20.86. */
    boolean rule32RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("20.86")) < 0;
    }

    /** BUNDLE_33: priority >= 4. */
    boolean rule33Priority(Bundle bundle) {
        return bundle.getPriority() >= 4;
    }

    /** BUNDLE_34: score < 28. */
    boolean rule34Score(Bundle bundle) {
        return bundle.getScore() < 28;
    }

    /** BUNDLE_35: limitAmount >= 500. */
    boolean rule35LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_36: amount >= 500. */
    boolean rule36Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_37: term >= 15. */
    boolean rule37Term(Bundle bundle) {
        return bundle.getTerm() >= 15;
    }

    /** BUNDLE_38: attempts < 8. */
    boolean rule38Attempts(Bundle bundle) {
        return bundle.getAttempts() < 8;
    }

    /** BUNDLE_39: feeAmount > 2500. */
    boolean rule39FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_40: ratePercent >= 3.14. */
    boolean rule40RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("3.14")) >= 0;
    }

    /** BUNDLE_41: priority >= 27. */
    boolean rule41Priority(Bundle bundle) {
        return bundle.getPriority() >= 27;
    }

    /** BUNDLE_42: score >= 14. */
    boolean rule42Score(Bundle bundle) {
        return bundle.getScore() >= 14;
    }

    /** BUNDLE_43: limitAmount < 25000. */
    boolean rule43LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_44: amount > 2500. */
    boolean rule44Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_45: term >= 30. */
    boolean rule45Term(Bundle bundle) {
        return bundle.getTerm() >= 30;
    }

    /** BUNDLE_46: attempts >= 19. */
    boolean rule46Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 19;
    }

    /** BUNDLE_47: feeAmount < 5000. */
    boolean rule47FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_48: ratePercent < 28.63. */
    boolean rule48RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("28.63")) < 0;
    }

    /** BUNDLE_49: priority >= 23. */
    boolean rule49Priority(Bundle bundle) {
        return bundle.getPriority() >= 23;
    }

    /** BUNDLE_50: score > 30. */
    boolean rule50Score(Bundle bundle) {
        return bundle.getScore() > 30;
    }

    /** BUNDLE_51: limitAmount >= 2500. */
    boolean rule51LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_52: amount > 250. */
    boolean rule52Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_53: term >= 31. */
    boolean rule53Term(Bundle bundle) {
        return bundle.getTerm() >= 31;
    }

    /** BUNDLE_54: attempts < 14. */
    boolean rule54Attempts(Bundle bundle) {
        return bundle.getAttempts() < 14;
    }

    /** BUNDLE_55: feeAmount > 2500. */
    boolean rule55FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_56: ratePercent >= 17.89. */
    boolean rule56RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("17.89")) >= 0;
    }

    /** BUNDLE_57: priority >= 26. */
    boolean rule57Priority(Bundle bundle) {
        return bundle.getPriority() >= 26;
    }

    /** BUNDLE_58: score < 28. */
    boolean rule58Score(Bundle bundle) {
        return bundle.getScore() < 28;
    }

    /** BUNDLE_59: limitAmount >= 2500. */
    boolean rule59LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_60: amount < 10000. */
    boolean rule60Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_61: term < 4. */
    boolean rule61Term(Bundle bundle) {
        return bundle.getTerm() < 4;
    }

    /** BUNDLE_62: attempts > 22. */
    boolean rule62Attempts(Bundle bundle) {
        return bundle.getAttempts() > 22;
    }

    /** BUNDLE_63: feeAmount >= 1000. */
    boolean rule63FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_64: ratePercent >= 29.25. */
    boolean rule64RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("29.25")) >= 0;
    }

    /** BUNDLE_65: priority >= 21. */
    boolean rule65Priority(Bundle bundle) {
        return bundle.getPriority() >= 21;
    }

    /** BUNDLE_66: score > 11. */
    boolean rule66Score(Bundle bundle) {
        return bundle.getScore() > 11;
    }

    /** BUNDLE_67: limitAmount < 250. */
    boolean rule67LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_68: amount >= 2500. */
    boolean rule68Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_69: term >= 12. */
    boolean rule69Term(Bundle bundle) {
        return bundle.getTerm() >= 12;
    }

    /** BUNDLE_70: attempts >= 35. */
    boolean rule70Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 35;
    }

    /** BUNDLE_71: feeAmount > 250. */
    boolean rule71FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_72: ratePercent >= 27.08. */
    boolean rule72RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("27.08")) >= 0;
    }

    /** BUNDLE_73: priority > 17. */
    boolean rule73Priority(Bundle bundle) {
        return bundle.getPriority() > 17;
    }

    /** BUNDLE_74: score < 24. */
    boolean rule74Score(Bundle bundle) {
        return bundle.getScore() < 24;
    }

    /** BUNDLE_75: limitAmount < 250. */
    boolean rule75LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_76: amount > 500. */
    boolean rule76Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_77: term < 38. */
    boolean rule77Term(Bundle bundle) {
        return bundle.getTerm() < 38;
    }

    /** BUNDLE_78: attempts < 33. */
    boolean rule78Attempts(Bundle bundle) {
        return bundle.getAttempts() < 33;
    }

    /** BUNDLE_79: feeAmount > 1000. */
    boolean rule79FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_80: ratePercent > 29.68. */
    boolean rule80RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("29.68")) > 0;
    }

    /** BUNDLE_81: priority < 18. */
    boolean rule81Priority(Bundle bundle) {
        return bundle.getPriority() < 18;
    }

    /** BUNDLE_82: score > 36. */
    boolean rule82Score(Bundle bundle) {
        return bundle.getScore() > 36;
    }

    /** BUNDLE_83: limitAmount > 10000. */
    boolean rule83LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_84: amount >= 2500. */
    boolean rule84Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_85: term > 18. */
    boolean rule85Term(Bundle bundle) {
        return bundle.getTerm() > 18;
    }

    /** BUNDLE_86: attempts >= 20. */
    boolean rule86Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 20;
    }

    /** BUNDLE_87: feeAmount > 250. */
    boolean rule87FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_88: ratePercent > 14.18. */
    boolean rule88RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("14.18")) > 0;
    }

    /** BUNDLE_89: priority < 15. */
    boolean rule89Priority(Bundle bundle) {
        return bundle.getPriority() < 15;
    }

    /** BUNDLE_90: score > 39. */
    boolean rule90Score(Bundle bundle) {
        return bundle.getScore() > 39;
    }

    /** BUNDLE_91: limitAmount > 250. */
    boolean rule91LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_92: amount >= 25000. */
    boolean rule92Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_93: term > 26. */
    boolean rule93Term(Bundle bundle) {
        return bundle.getTerm() > 26;
    }

    /** BUNDLE_94: attempts < 3. */
    boolean rule94Attempts(Bundle bundle) {
        return bundle.getAttempts() < 3;
    }

    /** BUNDLE_95: feeAmount >= 5000. */
    boolean rule95FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_96: ratePercent < 14.58. */
    boolean rule96RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("14.58")) < 0;
    }

    /** BUNDLE_97: priority < 3. */
    boolean rule97Priority(Bundle bundle) {
        return bundle.getPriority() < 3;
    }

    /** BUNDLE_98: score >= 17. */
    boolean rule98Score(Bundle bundle) {
        return bundle.getScore() >= 17;
    }
}
