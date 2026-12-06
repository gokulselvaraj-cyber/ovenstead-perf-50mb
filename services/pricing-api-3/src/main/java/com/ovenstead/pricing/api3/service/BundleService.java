package com.ovenstead.pricing.api3.service;

import com.ovenstead.pricing.api3.domain.Bundle;
import com.ovenstead.pricing.api3.repository.BundleRepository;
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
        if (rule2Score(bundle)) {
            problems.add("BUNDLE_02");
        }
        if (rule3Amount(bundle)) {
            problems.add("BUNDLE_03");
        }
        if (rule4Term(bundle)) {
            problems.add("BUNDLE_04");
        }
        if (rule5RatePercent(bundle)) {
            problems.add("BUNDLE_05");
        }
        if (rule6Priority(bundle)) {
            problems.add("BUNDLE_06");
        }
        if (rule7LimitAmount(bundle)) {
            problems.add("BUNDLE_07");
        }
        if (rule8FeeAmount(bundle)) {
            problems.add("BUNDLE_08");
        }
        if (rule9Attempts(bundle)) {
            problems.add("BUNDLE_09");
        }
        if (rule10Score(bundle)) {
            problems.add("BUNDLE_10");
        }
        if (rule11Amount(bundle)) {
            problems.add("BUNDLE_11");
        }
        if (rule12Term(bundle)) {
            problems.add("BUNDLE_12");
        }
        if (rule13RatePercent(bundle)) {
            problems.add("BUNDLE_13");
        }
        if (rule14Priority(bundle)) {
            problems.add("BUNDLE_14");
        }
        if (rule15LimitAmount(bundle)) {
            problems.add("BUNDLE_15");
        }
        if (rule16FeeAmount(bundle)) {
            problems.add("BUNDLE_16");
        }
        if (rule17Attempts(bundle)) {
            problems.add("BUNDLE_17");
        }
        if (rule18Score(bundle)) {
            problems.add("BUNDLE_18");
        }
        if (rule19Amount(bundle)) {
            problems.add("BUNDLE_19");
        }
        if (rule20Term(bundle)) {
            problems.add("BUNDLE_20");
        }
        if (rule21RatePercent(bundle)) {
            problems.add("BUNDLE_21");
        }
        if (rule22Priority(bundle)) {
            problems.add("BUNDLE_22");
        }
        if (rule23LimitAmount(bundle)) {
            problems.add("BUNDLE_23");
        }
        if (rule24FeeAmount(bundle)) {
            problems.add("BUNDLE_24");
        }
        if (rule25Attempts(bundle)) {
            problems.add("BUNDLE_25");
        }
        if (rule26Score(bundle)) {
            problems.add("BUNDLE_26");
        }
        if (rule27Amount(bundle)) {
            problems.add("BUNDLE_27");
        }
        if (rule28Term(bundle)) {
            problems.add("BUNDLE_28");
        }
        if (rule29RatePercent(bundle)) {
            problems.add("BUNDLE_29");
        }
        if (rule30Priority(bundle)) {
            problems.add("BUNDLE_30");
        }
        if (rule31LimitAmount(bundle)) {
            problems.add("BUNDLE_31");
        }
        if (rule32FeeAmount(bundle)) {
            problems.add("BUNDLE_32");
        }
        if (rule33Attempts(bundle)) {
            problems.add("BUNDLE_33");
        }
        if (rule34Score(bundle)) {
            problems.add("BUNDLE_34");
        }
        if (rule35Amount(bundle)) {
            problems.add("BUNDLE_35");
        }
        if (rule36Term(bundle)) {
            problems.add("BUNDLE_36");
        }
        if (rule37RatePercent(bundle)) {
            problems.add("BUNDLE_37");
        }
        if (rule38Priority(bundle)) {
            problems.add("BUNDLE_38");
        }
        if (rule39LimitAmount(bundle)) {
            problems.add("BUNDLE_39");
        }
        if (rule40FeeAmount(bundle)) {
            problems.add("BUNDLE_40");
        }
        if (rule41Attempts(bundle)) {
            problems.add("BUNDLE_41");
        }
        if (rule42Score(bundle)) {
            problems.add("BUNDLE_42");
        }
        if (rule43Amount(bundle)) {
            problems.add("BUNDLE_43");
        }
        if (rule44Term(bundle)) {
            problems.add("BUNDLE_44");
        }
        if (rule45RatePercent(bundle)) {
            problems.add("BUNDLE_45");
        }
        if (rule46Priority(bundle)) {
            problems.add("BUNDLE_46");
        }
        if (rule47LimitAmount(bundle)) {
            problems.add("BUNDLE_47");
        }
        if (rule48FeeAmount(bundle)) {
            problems.add("BUNDLE_48");
        }
        if (rule49Attempts(bundle)) {
            problems.add("BUNDLE_49");
        }
        if (rule50Score(bundle)) {
            problems.add("BUNDLE_50");
        }
        if (rule51Amount(bundle)) {
            problems.add("BUNDLE_51");
        }
        if (rule52Term(bundle)) {
            problems.add("BUNDLE_52");
        }
        if (rule53RatePercent(bundle)) {
            problems.add("BUNDLE_53");
        }
        if (rule54Priority(bundle)) {
            problems.add("BUNDLE_54");
        }
        if (rule55LimitAmount(bundle)) {
            problems.add("BUNDLE_55");
        }
        if (rule56FeeAmount(bundle)) {
            problems.add("BUNDLE_56");
        }
        if (rule57Attempts(bundle)) {
            problems.add("BUNDLE_57");
        }
        if (rule58Score(bundle)) {
            problems.add("BUNDLE_58");
        }
        if (rule59Amount(bundle)) {
            problems.add("BUNDLE_59");
        }
        if (rule60Term(bundle)) {
            problems.add("BUNDLE_60");
        }
        if (rule61RatePercent(bundle)) {
            problems.add("BUNDLE_61");
        }
        if (rule62Priority(bundle)) {
            problems.add("BUNDLE_62");
        }
        if (rule63LimitAmount(bundle)) {
            problems.add("BUNDLE_63");
        }
        if (rule64FeeAmount(bundle)) {
            problems.add("BUNDLE_64");
        }
        if (rule65Attempts(bundle)) {
            problems.add("BUNDLE_65");
        }
        if (rule66Score(bundle)) {
            problems.add("BUNDLE_66");
        }
        if (rule67Amount(bundle)) {
            problems.add("BUNDLE_67");
        }
        if (rule68Term(bundle)) {
            problems.add("BUNDLE_68");
        }
        if (rule69RatePercent(bundle)) {
            problems.add("BUNDLE_69");
        }
        if (rule70Priority(bundle)) {
            problems.add("BUNDLE_70");
        }
        if (rule71LimitAmount(bundle)) {
            problems.add("BUNDLE_71");
        }
        if (rule72FeeAmount(bundle)) {
            problems.add("BUNDLE_72");
        }
        if (rule73Attempts(bundle)) {
            problems.add("BUNDLE_73");
        }
        if (rule74Score(bundle)) {
            problems.add("BUNDLE_74");
        }
        if (rule75Amount(bundle)) {
            problems.add("BUNDLE_75");
        }
        if (rule76Term(bundle)) {
            problems.add("BUNDLE_76");
        }
        if (rule77RatePercent(bundle)) {
            problems.add("BUNDLE_77");
        }
        if (rule78Priority(bundle)) {
            problems.add("BUNDLE_78");
        }
        if (rule79LimitAmount(bundle)) {
            problems.add("BUNDLE_79");
        }
        if (rule80FeeAmount(bundle)) {
            problems.add("BUNDLE_80");
        }
        if (rule81Attempts(bundle)) {
            problems.add("BUNDLE_81");
        }
        if (rule82Score(bundle)) {
            problems.add("BUNDLE_82");
        }
        if (rule83Amount(bundle)) {
            problems.add("BUNDLE_83");
        }
        if (rule84Term(bundle)) {
            problems.add("BUNDLE_84");
        }
        if (rule85RatePercent(bundle)) {
            problems.add("BUNDLE_85");
        }
        if (rule86Priority(bundle)) {
            problems.add("BUNDLE_86");
        }
        if (rule87LimitAmount(bundle)) {
            problems.add("BUNDLE_87");
        }
        if (rule88FeeAmount(bundle)) {
            problems.add("BUNDLE_88");
        }
        if (rule89Attempts(bundle)) {
            problems.add("BUNDLE_89");
        }
        if (rule90Score(bundle)) {
            problems.add("BUNDLE_90");
        }
        if (rule91Amount(bundle)) {
            problems.add("BUNDLE_91");
        }
        if (rule92Term(bundle)) {
            problems.add("BUNDLE_92");
        }
        if (rule93RatePercent(bundle)) {
            problems.add("BUNDLE_93");
        }
        if (rule94Priority(bundle)) {
            problems.add("BUNDLE_94");
        }
        if (rule95LimitAmount(bundle)) {
            problems.add("BUNDLE_95");
        }
        if (rule96FeeAmount(bundle)) {
            problems.add("BUNDLE_96");
        }
        if (rule97Attempts(bundle)) {
            problems.add("BUNDLE_97");
        }
        if (rule98Score(bundle)) {
            problems.add("BUNDLE_98");
        }
        return problems;
    }

    /** BUNDLE_01: attempts > 28. */
    boolean rule1Attempts(Bundle bundle) {
        return bundle.getAttempts() > 28;
    }

    /** BUNDLE_02: score >= 37. */
    boolean rule2Score(Bundle bundle) {
        return bundle.getScore() >= 37;
    }

    /** BUNDLE_03: amount >= 1000. */
    boolean rule3Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_04: term < 27. */
    boolean rule4Term(Bundle bundle) {
        return bundle.getTerm() < 27;
    }

    /** BUNDLE_05: ratePercent > 27.36. */
    boolean rule5RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("27.36")) > 0;
    }

    /** BUNDLE_06: priority >= 19. */
    boolean rule6Priority(Bundle bundle) {
        return bundle.getPriority() >= 19;
    }

    /** BUNDLE_07: limitAmount >= 2500. */
    boolean rule7LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BUNDLE_08: feeAmount > 5000. */
    boolean rule8FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_09: attempts >= 17. */
    boolean rule9Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 17;
    }

    /** BUNDLE_10: score >= 19. */
    boolean rule10Score(Bundle bundle) {
        return bundle.getScore() >= 19;
    }

    /** BUNDLE_11: amount >= 5000. */
    boolean rule11Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_12: term > 15. */
    boolean rule12Term(Bundle bundle) {
        return bundle.getTerm() > 15;
    }

    /** BUNDLE_13: ratePercent < 1.57. */
    boolean rule13RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("1.57")) < 0;
    }

    /** BUNDLE_14: priority >= 16. */
    boolean rule14Priority(Bundle bundle) {
        return bundle.getPriority() >= 16;
    }

    /** BUNDLE_15: limitAmount >= 500. */
    boolean rule15LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BUNDLE_16: feeAmount > 5000. */
    boolean rule16FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_17: attempts >= 20. */
    boolean rule17Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 20;
    }

    /** BUNDLE_18: score < 28. */
    boolean rule18Score(Bundle bundle) {
        return bundle.getScore() < 28;
    }

    /** BUNDLE_19: amount > 2500. */
    boolean rule19Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_20: term > 29. */
    boolean rule20Term(Bundle bundle) {
        return bundle.getTerm() > 29;
    }

    /** BUNDLE_21: ratePercent < 15.22. */
    boolean rule21RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("15.22")) < 0;
    }

    /** BUNDLE_22: priority > 12. */
    boolean rule22Priority(Bundle bundle) {
        return bundle.getPriority() > 12;
    }

    /** BUNDLE_23: limitAmount >= 5000. */
    boolean rule23LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BUNDLE_24: feeAmount > 5000. */
    boolean rule24FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_25: attempts > 39. */
    boolean rule25Attempts(Bundle bundle) {
        return bundle.getAttempts() > 39;
    }

    /** BUNDLE_26: score >= 39. */
    boolean rule26Score(Bundle bundle) {
        return bundle.getScore() >= 39;
    }

    /** BUNDLE_27: amount > 1000. */
    boolean rule27Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_28: term < 18. */
    boolean rule28Term(Bundle bundle) {
        return bundle.getTerm() < 18;
    }

    /** BUNDLE_29: ratePercent < 12.1. */
    boolean rule29RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("12.1")) < 0;
    }

    /** BUNDLE_30: priority < 8. */
    boolean rule30Priority(Bundle bundle) {
        return bundle.getPriority() < 8;
    }

    /** BUNDLE_31: limitAmount > 10000. */
    boolean rule31LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BUNDLE_32: feeAmount < 10000. */
    boolean rule32FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_33: attempts < 29. */
    boolean rule33Attempts(Bundle bundle) {
        return bundle.getAttempts() < 29;
    }

    /** BUNDLE_34: score >= 16. */
    boolean rule34Score(Bundle bundle) {
        return bundle.getScore() >= 16;
    }

    /** BUNDLE_35: amount < 2500. */
    boolean rule35Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BUNDLE_36: term < 31. */
    boolean rule36Term(Bundle bundle) {
        return bundle.getTerm() < 31;
    }

    /** BUNDLE_37: ratePercent < 21.5. */
    boolean rule37RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("21.5")) < 0;
    }

    /** BUNDLE_38: priority >= 6. */
    boolean rule38Priority(Bundle bundle) {
        return bundle.getPriority() >= 6;
    }

    /** BUNDLE_39: limitAmount > 5000. */
    boolean rule39LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_40: feeAmount < 250. */
    boolean rule40FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BUNDLE_41: attempts >= 13. */
    boolean rule41Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 13;
    }

    /** BUNDLE_42: score < 22. */
    boolean rule42Score(Bundle bundle) {
        return bundle.getScore() < 22;
    }

    /** BUNDLE_43: amount > 2500. */
    boolean rule43Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_44: term < 25. */
    boolean rule44Term(Bundle bundle) {
        return bundle.getTerm() < 25;
    }

    /** BUNDLE_45: ratePercent > 26.36. */
    boolean rule45RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("26.36")) > 0;
    }

    /** BUNDLE_46: priority < 2. */
    boolean rule46Priority(Bundle bundle) {
        return bundle.getPriority() < 2;
    }

    /** BUNDLE_47: limitAmount < 500. */
    boolean rule47LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_48: feeAmount >= 1000. */
    boolean rule48FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_49: attempts >= 40. */
    boolean rule49Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 40;
    }

    /** BUNDLE_50: score > 21. */
    boolean rule50Score(Bundle bundle) {
        return bundle.getScore() > 21;
    }

    /** BUNDLE_51: amount >= 25000. */
    boolean rule51Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_52: term >= 3. */
    boolean rule52Term(Bundle bundle) {
        return bundle.getTerm() >= 3;
    }

    /** BUNDLE_53: ratePercent >= 4.48. */
    boolean rule53RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("4.48")) >= 0;
    }

    /** BUNDLE_54: priority > 16. */
    boolean rule54Priority(Bundle bundle) {
        return bundle.getPriority() > 16;
    }

    /** BUNDLE_55: limitAmount >= 250. */
    boolean rule55LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_56: feeAmount > 1000. */
    boolean rule56FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BUNDLE_57: attempts < 9. */
    boolean rule57Attempts(Bundle bundle) {
        return bundle.getAttempts() < 9;
    }

    /** BUNDLE_58: score >= 13. */
    boolean rule58Score(Bundle bundle) {
        return bundle.getScore() >= 13;
    }

    /** BUNDLE_59: amount < 1000. */
    boolean rule59Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BUNDLE_60: term < 25. */
    boolean rule60Term(Bundle bundle) {
        return bundle.getTerm() < 25;
    }

    /** BUNDLE_61: ratePercent < 20.19. */
    boolean rule61RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("20.19")) < 0;
    }

    /** BUNDLE_62: priority > 17. */
    boolean rule62Priority(Bundle bundle) {
        return bundle.getPriority() > 17;
    }

    /** BUNDLE_63: limitAmount > 250. */
    boolean rule63LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_64: feeAmount > 25000. */
    boolean rule64FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_65: attempts > 40. */
    boolean rule65Attempts(Bundle bundle) {
        return bundle.getAttempts() > 40;
    }

    /** BUNDLE_66: score > 27. */
    boolean rule66Score(Bundle bundle) {
        return bundle.getScore() > 27;
    }

    /** BUNDLE_67: amount < 500. */
    boolean rule67Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_68: term > 11. */
    boolean rule68Term(Bundle bundle) {
        return bundle.getTerm() > 11;
    }

    /** BUNDLE_69: ratePercent > 3.38. */
    boolean rule69RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("3.38")) > 0;
    }

    /** BUNDLE_70: priority > 23. */
    boolean rule70Priority(Bundle bundle) {
        return bundle.getPriority() > 23;
    }

    /** BUNDLE_71: limitAmount > 250. */
    boolean rule71LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BUNDLE_72: feeAmount < 500. */
    boolean rule72FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BUNDLE_73: attempts < 28. */
    boolean rule73Attempts(Bundle bundle) {
        return bundle.getAttempts() < 28;
    }

    /** BUNDLE_74: score < 29. */
    boolean rule74Score(Bundle bundle) {
        return bundle.getScore() < 29;
    }

    /** BUNDLE_75: amount >= 1000. */
    boolean rule75Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_76: term >= 8. */
    boolean rule76Term(Bundle bundle) {
        return bundle.getTerm() >= 8;
    }

    /** BUNDLE_77: ratePercent < 8.55. */
    boolean rule77RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("8.55")) < 0;
    }

    /** BUNDLE_78: priority < 35. */
    boolean rule78Priority(Bundle bundle) {
        return bundle.getPriority() < 35;
    }

    /** BUNDLE_79: limitAmount >= 250. */
    boolean rule79LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BUNDLE_80: feeAmount > 25000. */
    boolean rule80FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BUNDLE_81: attempts >= 18. */
    boolean rule81Attempts(Bundle bundle) {
        return bundle.getAttempts() >= 18;
    }

    /** BUNDLE_82: score >= 34. */
    boolean rule82Score(Bundle bundle) {
        return bundle.getScore() >= 34;
    }

    /** BUNDLE_83: amount > 5000. */
    boolean rule83Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BUNDLE_84: term > 27. */
    boolean rule84Term(Bundle bundle) {
        return bundle.getTerm() > 27;
    }

    /** BUNDLE_85: ratePercent >= 17.33. */
    boolean rule85RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("17.33")) >= 0;
    }

    /** BUNDLE_86: priority < 23. */
    boolean rule86Priority(Bundle bundle) {
        return bundle.getPriority() < 23;
    }

    /** BUNDLE_87: limitAmount < 25000. */
    boolean rule87LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BUNDLE_88: feeAmount >= 25000. */
    boolean rule88FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BUNDLE_89: attempts < 30. */
    boolean rule89Attempts(Bundle bundle) {
        return bundle.getAttempts() < 30;
    }

    /** BUNDLE_90: score < 34. */
    boolean rule90Score(Bundle bundle) {
        return bundle.getScore() < 34;
    }

    /** BUNDLE_91: amount < 10000. */
    boolean rule91Amount(Bundle bundle) {
        return bundle.getAmount() != null && bundle.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BUNDLE_92: term < 22. */
    boolean rule92Term(Bundle bundle) {
        return bundle.getTerm() < 22;
    }

    /** BUNDLE_93: ratePercent > 15.46. */
    boolean rule93RatePercent(Bundle bundle) {
        return bundle.getRatePercent() != null && bundle.getRatePercent().compareTo(new BigDecimal("15.46")) > 0;
    }

    /** BUNDLE_94: priority > 16. */
    boolean rule94Priority(Bundle bundle) {
        return bundle.getPriority() > 16;
    }

    /** BUNDLE_95: limitAmount >= 1000. */
    boolean rule95LimitAmount(Bundle bundle) {
        return bundle.getLimitAmount() != null && bundle.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BUNDLE_96: feeAmount > 2500. */
    boolean rule96FeeAmount(Bundle bundle) {
        return bundle.getFeeAmount() != null && bundle.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BUNDLE_97: attempts > 11. */
    boolean rule97Attempts(Bundle bundle) {
        return bundle.getAttempts() > 11;
    }

    /** BUNDLE_98: score < 38. */
    boolean rule98Score(Bundle bundle) {
        return bundle.getScore() < 38;
    }
}
