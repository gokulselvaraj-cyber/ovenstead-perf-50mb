package com.ovenstead.pricing.gateway2.service;

import com.ovenstead.pricing.gateway2.domain.Bundle;
import com.ovenstead.pricing.gateway2.repository.BundleRepository;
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
        if (rule2LimitAmount(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3RatePercent(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4Score(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5Priority(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6Term(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7Attempts(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8Amount(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9FeeAmount(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10LimitAmount(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11RatePercent(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12Score(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13Priority(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14Term(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15Attempts(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16Amount(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17FeeAmount(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18LimitAmount(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19RatePercent(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20Score(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21Priority(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22Term(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23Attempts(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24Amount(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25FeeAmount(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26LimitAmount(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27RatePercent(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28Score(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29Priority(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30Term(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31Attempts(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32Amount(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33FeeAmount(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34LimitAmount(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35RatePercent(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36Score(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37Priority(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38Term(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39Attempts(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40Amount(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41FeeAmount(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42LimitAmount(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43RatePercent(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44Score(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45Priority(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46Term(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47Attempts(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48Amount(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49FeeAmount(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50LimitAmount(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51RatePercent(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52Score(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53Priority(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54Term(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55Attempts(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56Amount(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57FeeAmount(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58LimitAmount(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59RatePercent(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60Score(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61Priority(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62Term(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63Attempts(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64Amount(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65FeeAmount(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66LimitAmount(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67RatePercent(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68Score(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69Priority(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70Term(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71Attempts(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72Amount(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73FeeAmount(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74LimitAmount(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75RatePercent(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76Score(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77Priority(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78Term(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79Attempts(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80Amount(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81FeeAmount(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82LimitAmount(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83RatePercent(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84Score(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85Priority(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86Term(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87Attempts(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88Amount(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89FeeAmount(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90LimitAmount(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91RatePercent(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92Score(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93Priority(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94Term(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95Attempts(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96Amount(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97FeeAmount(bundle)) {
            problems.add("BUNDLE_97");
        }
        return problems;
    }

    /** BUNDLE_01: feeAmount > 10000. */
    boolean rule1FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_02: limitAmount > 250. */
    boolean rule2LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_03: ratePercent >= 27.41. */
    boolean rule3RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("27.41")) >= 0;
    }

    /** BUNDLE_04: score >= 28. */
    boolean rule4Score(Bundle bundle) {
        return bundle.getScore() >= 28;
    }

    /** BUNDLE_05: priority < 7. */
    boolean rule5Priority(Bundle bundle) {
        return bundle.getPriority() < 7;
    }

    /** BUNDLE_06: term > 37. */
    boolean rule6Term(Bundle bundle) {
        return bundle.getTerm() > 37;
    }

    /** BUNDLE_07: attempts > 13. */
    boolean rule7Attempts(Bundle bundle) {
        return bundle.getAttempts() > 13;
    }

    /** BUNDLE_08: amount < 5000. */
    boolean rule8Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_09: feeAmount >= 5000. */
    boolean rule9FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_10: limitAmount < 1000. */
    boolean rule10LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_11: ratePercent < 23.84. */
    boolean rule11RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("23.84")) < 0;
    }

    /** BUNDLE_12: score > 20. */
    boolean rule12Score(Bundle bundle) {
        return bundle.getScore() > 20;
    }

    /** BUNDLE_13: priority >= 22. */
    boolean rule13Priority(Bundle bundle) {
        return bundle.getPriority() >= 22;
    }

    /** BUNDLE_14: term >= 38. */
    boolean rule14Term(Bundle bundle) {
        return bundle.getTerm() >= 38;
    }

    /** BUNDLE_15: attempts < 20. */
    boolean rule15Attempts(Bundle bundle) {
        return bundle.getAttempts() < 20;
    }

    /** BUNDLE_16: amount > 25000. */
    boolean rule16Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_17: feeAmount > 250. */
    boolean rule17FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_18: limitAmount >= 1000. */
    boolean rule18LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_19: ratePercent >= 15.88. */
    boolean rule19RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("15.88")) >= 0;
    }

    /** BUNDLE_20: score >= 38. */
    boolean rule20Score(Bundle bundle) {
        return bundle.getScore() >= 38;
    }

    /** BUNDLE_21: priority >= 3. */
    boolean rule21Priority(Bundle bundle) {
        return bundle.getPriority() >= 3;
    }

    /** BUNDLE_22: term < 33. */
    boolean rule22Term(Bundle bundle) {
        return bundle.getTerm() < 33;
    }

    /** BUNDLE_23: attempts > 9. */
    boolean rule23Attempts(Bundle bundle) {
        return bundle.getAttempts() > 9;
    }

    /** BUNDLE_24: amount >= 1000. */
    boolean rule24Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_25: feeAmount >= 250. */
    boolean rule25FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_26: limitAmount < 10000. */
    boolean rule26LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_27: ratePercent > 25.25. */
    boolean rule27RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("25.25")) > 0;
    }

    /** BUNDLE_28: score > 4. */
    boolean rule28Score(Bundle bundle) {
        return bundle.getScore() > 4;
    }

    /** BUNDLE_29: priority >= 27. */
    boolean rule29Priority(Bundle bundle) {
        return bundle.getPriority() >= 27;
    }

    /** BUNDLE_30: term >= 4. */
    boolean rule30Term(Bundle bundle) {
        return bundle.getTerm() >= 4;
    }

    /** BUNDLE_31: attempts > 36. */
    boolean rule31Attempts(Bundle bundle) {
        return bundle.getAttempts() > 36;
    }

    /** BUNDLE_32: amount > 10000. */
    boolean rule32Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_33: feeAmount > 10000. */
    boolean rule33FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_34: limitAmount >= 2500. */
    boolean rule34LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_35: ratePercent >= 8.52. */
    boolean rule35RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.52")) >= 0;
    }

    /** BUNDLE_36: score >= 17. */
    boolean rule36Score(Bundle bundle) {
        return bundle.getScore() >= 17;
    }

    /** BUNDLE_37: priority < 5. */
    boolean rule37Priority(Bundle bundle) {
        return bundle.getPriority() < 5;
    }

    /** BUNDLE_38: term < 27. */
    boolean rule38Term(Bundle bundle) {
        return bundle.getTerm() < 27;
    }

    /** BUNDLE_39: attempts > 9. */
    boolean rule39Attempts(Bundle bundle) {
        return bundle.getAttempts() > 9;
    }

    /** BUNDLE_40: amount < 1000. */
    boolean rule40Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_41: feeAmount >= 2500. */
    boolean rule41FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_42: limitAmount < 1000. */
    boolean rule42LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_43: ratePercent >= 4.89. */
    boolean rule43RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("4.89")) >= 0;
    }

    /** BUNDLE_44: score >= 18. */
    boolean rule44Score(Bundle bundle) {
        return bundle.getScore() >= 18;
    }

    /** BUNDLE_45: priority > 26. */
    boolean rule45Priority(Bundle bundle) {
        return bundle.getPriority() > 26;
    }

    /** BUNDLE_46: term > 2. */
    boolean rule46Term(Bundle bundle) {
        return bundle.getTerm() > 2;
    }

    /** BUNDLE_47: attempts >= 26. */
    boolean rule47Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 26;
    }

    /** BUNDLE_48: amount > 10000. */
    boolean rule48Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_49: feeAmount < 25000. */
    boolean rule49FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_50: limitAmount > 2500. */
    boolean rule50LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_51: ratePercent >= 28.35. */
    boolean rule51RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("28.35")) >= 0;
    }

    /** BUNDLE_52: score > 32. */
    boolean rule52Score(Bundle bundle) {
        return bundle.getScore() > 32;
    }

    /** BUNDLE_53: priority < 18. */
    boolean rule53Priority(Bundle bundle) {
        return bundle.getPriority() < 18;
    }

    /** BUNDLE_54: term > 36. */
    boolean rule54Term(Bundle bundle) {
        return bundle.getTerm() > 36;
    }

    /** BUNDLE_55: attempts < 37. */
    boolean rule55Attempts(Bundle bundle) {
        return bundle.getAttempts() < 37;
    }

    /** BUNDLE_56: amount > 250. */
    boolean rule56Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_57: feeAmount < 1000. */
    boolean rule57FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_58: limitAmount < 5000. */
    boolean rule58LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BUNDLE_59: ratePercent > 26.07. */
    boolean rule59RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("26.07")) > 0;
    }

    /** BUNDLE_60: score >= 26. */
    boolean rule60Score(Bundle bundle) {
        return bundle.getScore() >= 26;
    }

    /** BUNDLE_61: priority >= 29. */
    boolean rule61Priority(Bundle bundle) {
        return bundle.getPriority() >= 29;
    }

    /** BUNDLE_62: term >= 32. */
    boolean rule62Term(Bundle bundle) {
        return bundle.getTerm() >= 32;
    }

    /** BUNDLE_63: attempts > 3. */
    boolean rule63Attempts(Bundle bundle) {
        return bundle.getAttempts() > 3;
    }

    /** BUNDLE_64: amount >= 1000. */
    boolean rule64Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_65: feeAmount > 500. */
    boolean rule65FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BUNDLE_66: limitAmount < 2500. */
    boolean rule66LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_67: ratePercent > 9.38. */
    boolean rule67RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("9.38")) > 0;
    }

    /** BUNDLE_68: score > 23. */
    boolean rule68Score(Bundle bundle) {
        return bundle.getScore() > 23;
    }

    /** BUNDLE_69: priority > 28. */
    boolean rule69Priority(Bundle bundle) {
        return bundle.getPriority() > 28;
    }

    /** BUNDLE_70: term >= 11. */
    boolean rule70Term(Bundle bundle) {
        return bundle.getTerm() >= 11;
    }

    /** BUNDLE_71: attempts > 4. */
    boolean rule71Attempts(Bundle bundle) {
        return bundle.getAttempts() > 4;
    }

    /** BUNDLE_72: amount < 2500. */
    boolean rule72Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_73: feeAmount >= 2500. */
    boolean rule73FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_74: limitAmount >= 5000. */
    boolean rule74LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_75: ratePercent >= 9.74. */
    boolean rule75RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("9.74")) >= 0;
    }

    /** BUNDLE_76: score >= 14. */
    boolean rule76Score(Bundle bundle) {
        return bundle.getScore() >= 14;
    }

    /** BUNDLE_77: priority > 39. */
    boolean rule77Priority(Bundle bundle) {
        return bundle.getPriority() > 39;
    }

    /** BUNDLE_78: term >= 25. */
    boolean rule78Term(Bundle bundle) {
        return bundle.getTerm() >= 25;
    }

    /** BUNDLE_79: attempts >= 13. */
    boolean rule79Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 13;
    }

    /** BUNDLE_80: amount >= 5000. */
    boolean rule80Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BUNDLE_82: limitAmount >= 2500. */
    boolean rule82LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_83: ratePercent < 20.72. */
    boolean rule83RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("20.72")) < 0;
    }

    /** BUNDLE_84: score > 30. */
    boolean rule84Score(Bundle bundle) {
        return bundle.getScore() > 30;
    }

    /** BUNDLE_85: priority < 40. */
    boolean rule85Priority(Bundle bundle) {
        return bundle.getPriority() < 40;
    }

    /** BUNDLE_86: term < 4. */
    boolean rule86Term(Bundle bundle) {
        return bundle.getTerm() < 4;
    }

    /** BUNDLE_87: attempts > 11. */
    boolean rule87Attempts(Bundle bundle) {
        return bundle.getAttempts() > 11;
    }

    /** BUNDLE_88: amount >= 1000. */
    boolean rule88Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_89: feeAmount > 10000. */
    boolean rule89FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_90: limitAmount > 25000. */
    boolean rule90LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_91: ratePercent < 11.35. */
    boolean rule91RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("11.35")) < 0;
    }

    /** BUNDLE_92: score < 23. */
    boolean rule92Score(Bundle bundle) {
        return bundle.getScore() < 23;
    }

    /** BUNDLE_93: priority >= 38. */
    boolean rule93Priority(Bundle bundle) {
        return bundle.getPriority() >= 38;
    }

    /** BUNDLE_94: term > 12. */
    boolean rule94Term(Bundle bundle) {
        return bundle.getTerm() > 12;
    }

    /** BUNDLE_95: attempts > 36. */
    boolean rule95Attempts(Bundle bundle) {
        return bundle.getAttempts() > 36;
    }

    /** BUNDLE_96: amount > 5000. */
    boolean rule96Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_97: feeAmount >= 5000. */
    boolean rule97FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}
