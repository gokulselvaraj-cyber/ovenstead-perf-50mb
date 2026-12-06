package com.ovenstead.pricing.store2.service;

import com.ovenstead.pricing.store2.domain.Bundle;
import com.ovenstead.pricing.store2.repository.BundleRepository;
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
        if (rule1LimitAmount(bundle)) {
            problems.add("BUNDLE_01");
        }
        if (rule2Amount(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3RatePercent(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4Priority(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5Attempts(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6FeeAmount(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7Term(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8Score(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9LimitAmount(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Amount(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11RatePercent(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12Priority(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13Attempts(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14FeeAmount(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15Term(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16Score(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17LimitAmount(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Amount(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19RatePercent(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20Priority(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21Attempts(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22FeeAmount(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23Term(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24Score(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25LimitAmount(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Amount(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27RatePercent(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28Priority(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29Attempts(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30FeeAmount(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31Term(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32Score(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33LimitAmount(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34Amount(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35RatePercent(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36Priority(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37Attempts(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38FeeAmount(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39Term(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40Score(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41LimitAmount(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42Amount(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43RatePercent(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44Priority(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45Attempts(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46FeeAmount(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47Term(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48Score(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49LimitAmount(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50Amount(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51RatePercent(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52Priority(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53Attempts(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54FeeAmount(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55Term(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56Score(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57LimitAmount(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58Amount(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59RatePercent(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60Priority(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61Attempts(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62FeeAmount(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63Term(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64Score(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65LimitAmount(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66Amount(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67RatePercent(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68Priority(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69Attempts(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70FeeAmount(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71Term(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72Score(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73LimitAmount(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74Amount(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75RatePercent(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76Priority(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77Attempts(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78FeeAmount(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79Term(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80Score(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81LimitAmount(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82Amount(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83RatePercent(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84Priority(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85Attempts(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86FeeAmount(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87Term(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88Score(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89LimitAmount(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90Amount(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91RatePercent(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92Priority(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93Attempts(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94FeeAmount(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95Term(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96Score(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97LimitAmount(bundle)) {
            problems.add("BUNDLE_97");
        }
        return problems;
    }

    /** BUNDLE_01: limitAmount >= 1000. */
    boolean rule1LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_02: amount < 1000. */
    boolean rule2Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_03: ratePercent < 6.18. */
    boolean rule3RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("6.18")) < 0;
    }

    /** BUNDLE_04: priority > 16. */
    boolean rule4Priority(Bundle bundle) {
        return bundle.getPriority() > 16;
    }

    /** BUNDLE_05: attempts > 12. */
    boolean rule5Attempts(Bundle bundle) {
        return bundle.getAttempts() > 12;
    }

    /** BUNDLE_06: feeAmount >= 5000. */
    boolean rule6FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_07: term >= 4. */
    boolean rule7Term(Bundle bundle) {
        return bundle.getTerm() >= 4;
    }

    /** BUNDLE_08: score > 18. */
    boolean rule8Score(Bundle bundle) {
        return bundle.getScore() > 18;
    }

    /** BUNDLE_09: limitAmount > 500. */
    boolean rule9LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_10: amount < 500. */
    boolean rule10Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_11: ratePercent < 23.26. */
    boolean rule11RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("23.26")) < 0;
    }

    /** BUNDLE_12: priority > 39. */
    boolean rule12Priority(Bundle bundle) {
        return bundle.getPriority() > 39;
    }

    /** BUNDLE_13: attempts >= 8. */
    boolean rule13Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 8;
    }

    /** BUNDLE_14: feeAmount < 10000. */
    boolean rule14FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_15: term < 12. */
    boolean rule15Term(Bundle bundle) {
        return bundle.getTerm() < 12;
    }

    /** BUNDLE_16: score < 30. */
    boolean rule16Score(Bundle bundle) {
        return bundle.getScore() < 30;
    }

    /** BUNDLE_17: limitAmount > 25000. */
    boolean rule17LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_18: amount > 1000. */
    boolean rule18Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_19: ratePercent >= 6.59. */
    boolean rule19RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("6.59")) >= 0;
    }

    /** BUNDLE_20: priority > 17. */
    boolean rule20Priority(Bundle bundle) {
        return bundle.getPriority() > 17;
    }

    /** BUNDLE_21: attempts < 19. */
    boolean rule21Attempts(Bundle bundle) {
        return bundle.getAttempts() < 19;
    }

    /** BUNDLE_22: feeAmount >= 1000. */
    boolean rule22FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_23: term >= 15. */
    boolean rule23Term(Bundle bundle) {
        return bundle.getTerm() >= 15;
    }

    /** BUNDLE_24: score < 8. */
    boolean rule24Score(Bundle bundle) {
        return bundle.getScore() < 8;
    }

    /** BUNDLE_25: limitAmount < 1000. */
    boolean rule25LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_26: amount < 5000. */
    boolean rule26Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_27: ratePercent >= 21.51. */
    boolean rule27RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("21.51")) >= 0;
    }

    /** BUNDLE_28: priority > 23. */
    boolean rule28Priority(Bundle bundle) {
        return bundle.getPriority() > 23;
    }

    /** BUNDLE_29: attempts >= 36. */
    boolean rule29Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 36;
    }

    /** BUNDLE_30: feeAmount > 2500. */
    boolean rule30FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_31: term > 11. */
    boolean rule31Term(Bundle bundle) {
        return bundle.getTerm() > 11;
    }

    /** BUNDLE_32: score > 10. */
    boolean rule32Score(Bundle bundle) {
        return bundle.getScore() > 10;
    }

    /** BUNDLE_33: limitAmount < 10000. */
    boolean rule33LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_34: amount > 500. */
    boolean rule34Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_35: ratePercent < 7.05. */
    boolean rule35RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("7.05")) < 0;
    }

    /** BUNDLE_36: priority >= 24. */
    boolean rule36Priority(Bundle bundle) {
        return bundle.getPriority() >= 24;
    }

    /** BUNDLE_37: attempts >= 29. */
    boolean rule37Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 29;
    }

    /** BUNDLE_38: feeAmount < 25000. */
    boolean rule38FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_39: term < 10. */
    boolean rule39Term(Bundle bundle) {
        return bundle.getTerm() < 10;
    }

    /** BUNDLE_40: score >= 37. */
    boolean rule40Score(Bundle bundle) {
        return bundle.getScore() >= 37;
    }

    /** BUNDLE_41: limitAmount < 5000. */
    boolean rule41LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_42: amount > 25000. */
    boolean rule42Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_43: ratePercent > 1.35. */
    boolean rule43RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("1.35")) > 0;
    }

    /** BUNDLE_44: priority > 26. */
    boolean rule44Priority(Bundle bundle) {
        return bundle.getPriority() > 26;
    }

    /** BUNDLE_45: attempts > 14. */
    boolean rule45Attempts(Bundle bundle) {
        return bundle.getAttempts() > 14;
    }

    /** BUNDLE_46: feeAmount < 250. */
    boolean rule46FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_47: term < 14. */
    boolean rule47Term(Bundle bundle) {
        return bundle.getTerm() < 14;
    }

    /** BUNDLE_48: score < 40. */
    boolean rule48Score(Bundle bundle) {
        return bundle.getScore() < 40;
    }

    /** BUNDLE_49: limitAmount > 5000. */
    boolean rule49LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_50: amount >= 1000. */
    boolean rule50Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_51: ratePercent >= 10.41. */
    boolean rule51RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("10.41")) >= 0;
    }

    /** BUNDLE_52: priority < 33. */
    boolean rule52Priority(Bundle bundle) {
        return bundle.getPriority() < 33;
    }

    /** BUNDLE_53: attempts >= 35. */
    boolean rule53Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 35;
    }

    /** BUNDLE_54: feeAmount > 250. */
    boolean rule54FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_55: term > 11. */
    boolean rule55Term(Bundle bundle) {
        return bundle.getTerm() > 11;
    }

    /** BUNDLE_56: score < 23. */
    boolean rule56Score(Bundle bundle) {
        return bundle.getScore() < 23;
    }

    /** BUNDLE_57: limitAmount >= 5000. */
    boolean rule57LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_58: amount < 250. */
    boolean rule58Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_59: ratePercent > 27.46. */
    boolean rule59RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("27.46")) > 0;
    }

    /** BUNDLE_60: priority < 18. */
    boolean rule60Priority(Bundle bundle) {
        return bundle.getPriority() < 18;
    }

    /** BUNDLE_61: attempts >= 2. */
    boolean rule61Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 2;
    }

    /** BUNDLE_62: feeAmount >= 500. */
    boolean rule62FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_63: term >= 4. */
    boolean rule63Term(Bundle bundle) {
        return bundle.getTerm() >= 4;
    }

    /** BUNDLE_64: score >= 30. */
    boolean rule64Score(Bundle bundle) {
        return bundle.getScore() >= 30;
    }

    /** BUNDLE_65: limitAmount < 2500. */
    boolean rule65LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_66: amount < 10000. */
    boolean rule66Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_67: ratePercent > 17.68. */
    boolean rule67RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("17.68")) > 0;
    }

    /** BUNDLE_68: priority >= 13. */
    boolean rule68Priority(Bundle bundle) {
        return bundle.getPriority() >= 13;
    }

    /** BUNDLE_69: attempts < 34. */
    boolean rule69Attempts(Bundle bundle) {
        return bundle.getAttempts() < 34;
    }

    /** BUNDLE_70: feeAmount >= 25000. */
    boolean rule70FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_71: term > 29. */
    boolean rule71Term(Bundle bundle) {
        return bundle.getTerm() > 29;
    }

    /** BUNDLE_72: score < 15. */
    boolean rule72Score(Bundle bundle) {
        return bundle.getScore() < 15;
    }

    /** BUNDLE_73: limitAmount >= 5000. */
    boolean rule73LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_74: amount > 250. */
    boolean rule74Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_75: ratePercent < 8.94. */
    boolean rule75RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.94")) < 0;
    }

    /** BUNDLE_76: priority > 13. */
    boolean rule76Priority(Bundle bundle) {
        return bundle.getPriority() > 13;
    }

    /** BUNDLE_77: attempts >= 30. */
    boolean rule77Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 30;
    }

    /** BUNDLE_78: feeAmount > 2500. */
    boolean rule78FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_79: term > 23. */
    boolean rule79Term(Bundle bundle) {
        return bundle.getTerm() > 23;
    }

    /** BUNDLE_80: score >= 6. */
    boolean rule80Score(Bundle bundle) {
        return bundle.getScore() >= 6;
    }

    /** BUNDLE_81: limitAmount < 10000. */
    boolean rule81LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_82: amount < 5000. */
    boolean rule82Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_83: ratePercent >= 9.61. */
    boolean rule83RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("9.61")) >= 0;
    }

    /** BUNDLE_84: priority > 38. */
    boolean rule84Priority(Bundle bundle) {
        return bundle.getPriority() > 38;
    }

    /** BUNDLE_85: attempts > 20. */
    boolean rule85Attempts(Bundle bundle) {
        return bundle.getAttempts() > 20;
    }

    /** BUNDLE_86: feeAmount < 10000. */
    boolean rule86FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_87: term < 6. */
    boolean rule87Term(Bundle bundle) {
        return bundle.getTerm() < 6;
    }

    /** BUNDLE_88: score >= 29. */
    boolean rule88Score(Bundle bundle) {
        return bundle.getScore() >= 29;
    }

    /** BUNDLE_89: limitAmount >= 25000. */
    boolean rule89LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_90: amount < 1000. */
    boolean rule90Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_91: ratePercent >= 20.37. */
    boolean rule91RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("20.37")) >= 0;
    }

    /** BUNDLE_92: priority > 38. */
    boolean rule92Priority(Bundle bundle) {
        return bundle.getPriority() > 38;
    }

    /** BUNDLE_93: attempts < 30. */
    boolean rule93Attempts(Bundle bundle) {
        return bundle.getAttempts() < 30;
    }

    /** BUNDLE_94: feeAmount > 500. */
    boolean rule94FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_95: term < 31. */
    boolean rule95Term(Bundle bundle) {
        return bundle.getTerm() < 31;
    }

    /** BUNDLE_96: score < 5. */
    boolean rule96Score(Bundle bundle) {
        return bundle.getScore() < 5;
    }

    /** BUNDLE_97: limitAmount >= 25000. */
    boolean rule97LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}
