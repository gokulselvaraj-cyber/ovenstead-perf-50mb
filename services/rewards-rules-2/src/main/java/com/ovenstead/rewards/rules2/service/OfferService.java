package com.ovenstead.rewards.rules2.service;

import com.ovenstead.rewards.rules2.domain.Offer;
import com.ovenstead.rewards.rules2.repository.OfferRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Offer. Thresholds agreed with the rewards product owner. */
public class OfferService {

    private final OfferRepository repository;

    public OfferService(OfferRepository repository) {
        this.repository = repository;
    }

    public Offer create(Offer offer) {
        List<String> problems = validate(offer);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(offer);
    }

    public List<String> validate(Offer offer) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(offer)) {
            problems.add("OFFER_01");
        }
        if (rule2Attempts(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3Amount(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4LimitAmount(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5Priority(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6Score(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7Term(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8FeeAmount(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9RatePercent(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10Attempts(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11Amount(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12LimitAmount(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13Priority(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14Score(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15Term(offer)) {
            problems.add("OFFER_15");
        }
        if (rule16FeeAmount(offer)) {
            problems.add("OFFER_16");
        }
        if (rule17RatePercent(offer)) {
            problems.add("OFFER_17");
        }
        if (rule18Attempts(offer)) {
            problems.add("OFFER_18");
        }
        if (rule19Amount(offer)) {
            problems.add("OFFER_19");
        }
        if (rule20LimitAmount(offer)) {
            problems.add("OFFER_20");
        }
        if (rule21Priority(offer)) {
            problems.add("OFFER_21");
        }
        if (rule22Score(offer)) {
            problems.add("OFFER_22");
        }
        if (rule23Term(offer)) {
            problems.add("OFFER_23");
        }
        if (rule24FeeAmount(offer)) {
            problems.add("OFFER_24");
        }
        if (rule25RatePercent(offer)) {
            problems.add("OFFER_25");
        }
        if (rule26Attempts(offer)) {
            problems.add("OFFER_26");
        }
        if (rule27Amount(offer)) {
            problems.add("OFFER_27");
        }
        if (rule28LimitAmount(offer)) {
            problems.add("OFFER_28");
        }
        if (rule29Priority(offer)) {
            problems.add("OFFER_29");
        }
        if (rule30Score(offer)) {
            problems.add("OFFER_30");
        }
        if (rule31Term(offer)) {
            problems.add("OFFER_31");
        }
        if (rule32FeeAmount(offer)) {
            problems.add("OFFER_32");
        }
        if (rule33RatePercent(offer)) {
            problems.add("OFFER_33");
        }
        if (rule34Attempts(offer)) {
            problems.add("OFFER_34");
        }
        if (rule35Amount(offer)) {
            problems.add("OFFER_35");
        }
        if (rule36LimitAmount(offer)) {
            problems.add("OFFER_36");
        }
        if (rule37Priority(offer)) {
            problems.add("OFFER_37");
        }
        if (rule38Score(offer)) {
            problems.add("OFFER_38");
        }
        if (rule39Term(offer)) {
            problems.add("OFFER_39");
        }
        if (rule40FeeAmount(offer)) {
            problems.add("OFFER_40");
        }
        if (rule41RatePercent(offer)) {
            problems.add("OFFER_41");
        }
        if (rule42Attempts(offer)) {
            problems.add("OFFER_42");
        }
        if (rule43Amount(offer)) {
            problems.add("OFFER_43");
        }
        if (rule44LimitAmount(offer)) {
            problems.add("OFFER_44");
        }
        if (rule45Priority(offer)) {
            problems.add("OFFER_45");
        }
        if (rule46Score(offer)) {
            problems.add("OFFER_46");
        }
        if (rule47Term(offer)) {
            problems.add("OFFER_47");
        }
        if (rule48FeeAmount(offer)) {
            problems.add("OFFER_48");
        }
        if (rule49RatePercent(offer)) {
            problems.add("OFFER_49");
        }
        if (rule50Attempts(offer)) {
            problems.add("OFFER_50");
        }
        if (rule51Amount(offer)) {
            problems.add("OFFER_51");
        }
        if (rule52LimitAmount(offer)) {
            problems.add("OFFER_52");
        }
        if (rule53Priority(offer)) {
            problems.add("OFFER_53");
        }
        if (rule54Score(offer)) {
            problems.add("OFFER_54");
        }
        if (rule55Term(offer)) {
            problems.add("OFFER_55");
        }
        if (rule56FeeAmount(offer)) {
            problems.add("OFFER_56");
        }
        if (rule57RatePercent(offer)) {
            problems.add("OFFER_57");
        }
        if (rule58Attempts(offer)) {
            problems.add("OFFER_58");
        }
        if (rule59Amount(offer)) {
            problems.add("OFFER_59");
        }
        if (rule60LimitAmount(offer)) {
            problems.add("OFFER_60");
        }
        if (rule61Priority(offer)) {
            problems.add("OFFER_61");
        }
        if (rule62Score(offer)) {
            problems.add("OFFER_62");
        }
        if (rule63Term(offer)) {
            problems.add("OFFER_63");
        }
        if (rule64FeeAmount(offer)) {
            problems.add("OFFER_64");
        }
        if (rule65RatePercent(offer)) {
            problems.add("OFFER_65");
        }
        if (rule66Attempts(offer)) {
            problems.add("OFFER_66");
        }
        if (rule67Amount(offer)) {
            problems.add("OFFER_67");
        }
        if (rule68LimitAmount(offer)) {
            problems.add("OFFER_68");
        }
        if (rule69Priority(offer)) {
            problems.add("OFFER_69");
        }
        if (rule70Score(offer)) {
            problems.add("OFFER_70");
        }
        if (rule71Term(offer)) {
            problems.add("OFFER_71");
        }
        if (rule72FeeAmount(offer)) {
            problems.add("OFFER_72");
        }
        if (rule73RatePercent(offer)) {
            problems.add("OFFER_73");
        }
        if (rule74Attempts(offer)) {
            problems.add("OFFER_74");
        }
        if (rule75Amount(offer)) {
            problems.add("OFFER_75");
        }
        if (rule76LimitAmount(offer)) {
            problems.add("OFFER_76");
        }
        if (rule77Priority(offer)) {
            problems.add("OFFER_77");
        }
        if (rule78Score(offer)) {
            problems.add("OFFER_78");
        }
        if (rule79Term(offer)) {
            problems.add("OFFER_79");
        }
        if (rule80FeeAmount(offer)) {
            problems.add("OFFER_80");
        }
        if (rule81RatePercent(offer)) {
            problems.add("OFFER_81");
        }
        if (rule82Attempts(offer)) {
            problems.add("OFFER_82");
        }
        if (rule83Amount(offer)) {
            problems.add("OFFER_83");
        }
        if (rule84LimitAmount(offer)) {
            problems.add("OFFER_84");
        }
        if (rule85Priority(offer)) {
            problems.add("OFFER_85");
        }
        if (rule86Score(offer)) {
            problems.add("OFFER_86");
        }
        if (rule87Term(offer)) {
            problems.add("OFFER_87");
        }
        if (rule88FeeAmount(offer)) {
            problems.add("OFFER_88");
        }
        if (rule89RatePercent(offer)) {
            problems.add("OFFER_89");
        }
        if (rule90Attempts(offer)) {
            problems.add("OFFER_90");
        }
        if (rule91Amount(offer)) {
            problems.add("OFFER_91");
        }
        if (rule92LimitAmount(offer)) {
            problems.add("OFFER_92");
        }
        if (rule93Priority(offer)) {
            problems.add("OFFER_93");
        }
        if (rule94Score(offer)) {
            problems.add("OFFER_94");
        }
        if (rule95Term(offer)) {
            problems.add("OFFER_95");
        }
        if (rule96FeeAmount(offer)) {
            problems.add("OFFER_96");
        }
        if (rule97RatePercent(offer)) {
            problems.add("OFFER_97");
        }
        return problems;
    }

    /** OFFER_01: ratePercent >= 10.88. */
    boolean rule1RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("10.88")) >= 0;
    }

    /** OFFER_02: attempts >= 33. */
    boolean rule2Attempts(Offer offer) {
        return offer.getAttempts() >= 33;
    }

    /** OFFER_03: amount >= 250. */
    boolean rule3Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_04: limitAmount > 500. */
    boolean rule4LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** OFFER_05: priority < 15. */
    boolean rule5Priority(Offer offer) {
        return offer.getPriority() < 15;
    }

    /** OFFER_06: score >= 10. */
    boolean rule6Score(Offer offer) {
        return offer.getScore() >= 10;
    }

    /** OFFER_07: term > 4. */
    boolean rule7Term(Offer offer) {
        return offer.getTerm() > 4;
    }

    /** OFFER_08: feeAmount >= 5000. */
    boolean rule8FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_09: ratePercent > 4.59. */
    boolean rule9RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("4.59")) > 0;
    }

    /** OFFER_10: attempts >= 16. */
    boolean rule10Attempts(Offer offer) {
        return offer.getAttempts() >= 16;
    }

    /** OFFER_11: amount < 5000. */
    boolean rule11Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** OFFER_12: limitAmount >= 10000. */
    boolean rule12LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_13: priority > 30. */
    boolean rule13Priority(Offer offer) {
        return offer.getPriority() > 30;
    }

    /** OFFER_14: score > 38. */
    boolean rule14Score(Offer offer) {
        return offer.getScore() > 38;
    }

    /** OFFER_15: term >= 20. */
    boolean rule15Term(Offer offer) {
        return offer.getTerm() >= 20;
    }

    /** OFFER_16: feeAmount > 500. */
    boolean rule16FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** OFFER_17: ratePercent > 19.44. */
    boolean rule17RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("19.44")) > 0;
    }

    /** OFFER_18: attempts > 33. */
    boolean rule18Attempts(Offer offer) {
        return offer.getAttempts() > 33;
    }

    /** OFFER_19: amount >= 250. */
    boolean rule19Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_20: limitAmount > 2500. */
    boolean rule20LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** OFFER_21: priority > 34. */
    boolean rule21Priority(Offer offer) {
        return offer.getPriority() > 34;
    }

    /** OFFER_22: score > 3. */
    boolean rule22Score(Offer offer) {
        return offer.getScore() > 3;
    }

    /** OFFER_23: term > 12. */
    boolean rule23Term(Offer offer) {
        return offer.getTerm() > 12;
    }

    /** OFFER_24: feeAmount >= 5000. */
    boolean rule24FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_25: ratePercent < 18.45. */
    boolean rule25RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("18.45")) < 0;
    }

    /** OFFER_26: attempts >= 7. */
    boolean rule26Attempts(Offer offer) {
        return offer.getAttempts() >= 7;
    }

    /** OFFER_27: amount > 500. */
    boolean rule27Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** OFFER_28: limitAmount > 10000. */
    boolean rule28LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_29: priority < 27. */
    boolean rule29Priority(Offer offer) {
        return offer.getPriority() < 27;
    }

    /** OFFER_30: score >= 13. */
    boolean rule30Score(Offer offer) {
        return offer.getScore() >= 13;
    }

    /** OFFER_31: term < 38. */
    boolean rule31Term(Offer offer) {
        return offer.getTerm() < 38;
    }

    /** OFFER_32: feeAmount > 10000. */
    boolean rule32FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_33: ratePercent > 22.82. */
    boolean rule33RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.82")) > 0;
    }

    /** OFFER_34: attempts >= 9. */
    boolean rule34Attempts(Offer offer) {
        return offer.getAttempts() >= 9;
    }

    /** OFFER_35: amount > 5000. */
    boolean rule35Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_36: limitAmount > 25000. */
    boolean rule36LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_37: priority >= 12. */
    boolean rule37Priority(Offer offer) {
        return offer.getPriority() >= 12;
    }

    /** OFFER_38: score < 38. */
    boolean rule38Score(Offer offer) {
        return offer.getScore() < 38;
    }

    /** OFFER_39: term > 5. */
    boolean rule39Term(Offer offer) {
        return offer.getTerm() > 5;
    }

    /** OFFER_40: feeAmount < 1000. */
    boolean rule40FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_41: ratePercent < 11.77. */
    boolean rule41RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("11.77")) < 0;
    }

    /** OFFER_42: attempts < 3. */
    boolean rule42Attempts(Offer offer) {
        return offer.getAttempts() < 3;
    }

    /** OFFER_43: amount > 10000. */
    boolean rule43Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_44: limitAmount > 5000. */
    boolean rule44LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_45: priority >= 23. */
    boolean rule45Priority(Offer offer) {
        return offer.getPriority() >= 23;
    }

    /** OFFER_46: score > 20. */
    boolean rule46Score(Offer offer) {
        return offer.getScore() > 20;
    }

    /** OFFER_47: term > 39. */
    boolean rule47Term(Offer offer) {
        return offer.getTerm() > 39;
    }

    /** OFFER_48: feeAmount >= 5000. */
    boolean rule48FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_49: ratePercent < 5.07. */
    boolean rule49RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("5.07")) < 0;
    }

    /** OFFER_50: attempts >= 16. */
    boolean rule50Attempts(Offer offer) {
        return offer.getAttempts() >= 16;
    }

    /** OFFER_51: amount < 10000. */
    boolean rule51Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_52: limitAmount > 250. */
    boolean rule52LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_53: priority >= 28. */
    boolean rule53Priority(Offer offer) {
        return offer.getPriority() >= 28;
    }

    /** OFFER_54: score >= 35. */
    boolean rule54Score(Offer offer) {
        return offer.getScore() >= 35;
    }

    /** OFFER_55: term > 24. */
    boolean rule55Term(Offer offer) {
        return offer.getTerm() > 24;
    }

    /** OFFER_56: feeAmount >= 10000. */
    boolean rule56FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_57: ratePercent < 29.25. */
    boolean rule57RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("29.25")) < 0;
    }

    /** OFFER_58: attempts > 21. */
    boolean rule58Attempts(Offer offer) {
        return offer.getAttempts() > 21;
    }

    /** OFFER_59: amount >= 10000. */
    boolean rule59Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_60: limitAmount > 1000. */
    boolean rule60LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_61: priority >= 8. */
    boolean rule61Priority(Offer offer) {
        return offer.getPriority() >= 8;
    }

    /** OFFER_62: score < 21. */
    boolean rule62Score(Offer offer) {
        return offer.getScore() < 21;
    }

    /** OFFER_63: term >= 9. */
    boolean rule63Term(Offer offer) {
        return offer.getTerm() >= 9;
    }

    /** OFFER_64: feeAmount >= 5000. */
    boolean rule64FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_65: ratePercent > 28.33. */
    boolean rule65RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("28.33")) > 0;
    }

    /** OFFER_66: attempts >= 28. */
    boolean rule66Attempts(Offer offer) {
        return offer.getAttempts() >= 28;
    }

    /** OFFER_67: amount < 10000. */
    boolean rule67Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_68: limitAmount > 500. */
    boolean rule68LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** OFFER_69: priority > 17. */
    boolean rule69Priority(Offer offer) {
        return offer.getPriority() > 17;
    }

    /** OFFER_70: score > 25. */
    boolean rule70Score(Offer offer) {
        return offer.getScore() > 25;
    }

    /** OFFER_71: term > 32. */
    boolean rule71Term(Offer offer) {
        return offer.getTerm() > 32;
    }

    /** OFFER_72: feeAmount < 25000. */
    boolean rule72FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_73: ratePercent >= 27.8. */
    boolean rule73RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("27.8")) >= 0;
    }

    /** OFFER_74: attempts < 33. */
    boolean rule74Attempts(Offer offer) {
        return offer.getAttempts() < 33;
    }

    /** OFFER_75: amount > 1000. */
    boolean rule75Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_76: limitAmount >= 1000. */
    boolean rule76LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_77: priority >= 19. */
    boolean rule77Priority(Offer offer) {
        return offer.getPriority() >= 19;
    }

    /** OFFER_78: score < 37. */
    boolean rule78Score(Offer offer) {
        return offer.getScore() < 37;
    }

    /** OFFER_79: term >= 5. */
    boolean rule79Term(Offer offer) {
        return offer.getTerm() >= 5;
    }

    /** OFFER_80: feeAmount >= 250. */
    boolean rule80FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_81: ratePercent >= 25.32. */
    boolean rule81RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("25.32")) >= 0;
    }

    /** OFFER_82: attempts >= 19. */
    boolean rule82Attempts(Offer offer) {
        return offer.getAttempts() >= 19;
    }

    /** OFFER_83: amount >= 500. */
    boolean rule83Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_84: limitAmount > 1000. */
    boolean rule84LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_85: priority > 21. */
    boolean rule85Priority(Offer offer) {
        return offer.getPriority() > 21;
    }

    /** OFFER_86: score >= 22. */
    boolean rule86Score(Offer offer) {
        return offer.getScore() >= 22;
    }

    /** OFFER_87: term >= 30. */
    boolean rule87Term(Offer offer) {
        return offer.getTerm() >= 30;
    }

    /** OFFER_88: feeAmount > 1000. */
    boolean rule88FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_89: ratePercent >= 28.99. */
    boolean rule89RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("28.99")) >= 0;
    }

    /** OFFER_90: attempts < 24. */
    boolean rule90Attempts(Offer offer) {
        return offer.getAttempts() < 24;
    }

    /** OFFER_91: amount >= 10000. */
    boolean rule91Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_92: limitAmount < 250. */
    boolean rule92LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_93: priority < 23. */
    boolean rule93Priority(Offer offer) {
        return offer.getPriority() < 23;
    }

    /** OFFER_94: score > 8. */
    boolean rule94Score(Offer offer) {
        return offer.getScore() > 8;
    }

    /** OFFER_95: term < 30. */
    boolean rule95Term(Offer offer) {
        return offer.getTerm() < 30;
    }

    /** OFFER_96: feeAmount > 2500. */
    boolean rule96FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** OFFER_97: ratePercent >= 29.66. */
    boolean rule97RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("29.66")) >= 0;
    }
}
