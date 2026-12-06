package com.ovenstead.rewards.store2.service;

import com.ovenstead.rewards.store2.domain.Offer;
import com.ovenstead.rewards.store2.repository.OfferRepository;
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
        if (rule2Amount(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3FeeAmount(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4LimitAmount(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5Attempts(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6Term(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7Priority(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8Score(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9RatePercent(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10Amount(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11FeeAmount(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12LimitAmount(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13Attempts(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14Term(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15Priority(offer)) {
            problems.add("OFFER_15");
        }
        if (rule16Score(offer)) {
            problems.add("OFFER_16");
        }
        if (rule17RatePercent(offer)) {
            problems.add("OFFER_17");
        }
        if (rule18Amount(offer)) {
            problems.add("OFFER_18");
        }
        if (rule19FeeAmount(offer)) {
            problems.add("OFFER_19");
        }
        if (rule20LimitAmount(offer)) {
            problems.add("OFFER_20");
        }
        if (rule21Attempts(offer)) {
            problems.add("OFFER_21");
        }
        if (rule22Term(offer)) {
            problems.add("OFFER_22");
        }
        if (rule23Priority(offer)) {
            problems.add("OFFER_23");
        }
        if (rule24Score(offer)) {
            problems.add("OFFER_24");
        }
        if (rule25RatePercent(offer)) {
            problems.add("OFFER_25");
        }
        if (rule26Amount(offer)) {
            problems.add("OFFER_26");
        }
        if (rule27FeeAmount(offer)) {
            problems.add("OFFER_27");
        }
        if (rule28LimitAmount(offer)) {
            problems.add("OFFER_28");
        }
        if (rule29Attempts(offer)) {
            problems.add("OFFER_29");
        }
        if (rule30Term(offer)) {
            problems.add("OFFER_30");
        }
        if (rule31Priority(offer)) {
            problems.add("OFFER_31");
        }
        if (rule32Score(offer)) {
            problems.add("OFFER_32");
        }
        if (rule33RatePercent(offer)) {
            problems.add("OFFER_33");
        }
        if (rule34Amount(offer)) {
            problems.add("OFFER_34");
        }
        if (rule35FeeAmount(offer)) {
            problems.add("OFFER_35");
        }
        if (rule36LimitAmount(offer)) {
            problems.add("OFFER_36");
        }
        if (rule37Attempts(offer)) {
            problems.add("OFFER_37");
        }
        if (rule38Term(offer)) {
            problems.add("OFFER_38");
        }
        if (rule39Priority(offer)) {
            problems.add("OFFER_39");
        }
        if (rule40Score(offer)) {
            problems.add("OFFER_40");
        }
        if (rule41RatePercent(offer)) {
            problems.add("OFFER_41");
        }
        if (rule42Amount(offer)) {
            problems.add("OFFER_42");
        }
        if (rule43FeeAmount(offer)) {
            problems.add("OFFER_43");
        }
        if (rule44LimitAmount(offer)) {
            problems.add("OFFER_44");
        }
        if (rule45Attempts(offer)) {
            problems.add("OFFER_45");
        }
        if (rule46Term(offer)) {
            problems.add("OFFER_46");
        }
        if (rule47Priority(offer)) {
            problems.add("OFFER_47");
        }
        if (rule48Score(offer)) {
            problems.add("OFFER_48");
        }
        if (rule49RatePercent(offer)) {
            problems.add("OFFER_49");
        }
        if (rule50Amount(offer)) {
            problems.add("OFFER_50");
        }
        if (rule51FeeAmount(offer)) {
            problems.add("OFFER_51");
        }
        if (rule52LimitAmount(offer)) {
            problems.add("OFFER_52");
        }
        if (rule53Attempts(offer)) {
            problems.add("OFFER_53");
        }
        if (rule54Term(offer)) {
            problems.add("OFFER_54");
        }
        if (rule55Priority(offer)) {
            problems.add("OFFER_55");
        }
        if (rule56Score(offer)) {
            problems.add("OFFER_56");
        }
        if (rule57RatePercent(offer)) {
            problems.add("OFFER_57");
        }
        if (rule58Amount(offer)) {
            problems.add("OFFER_58");
        }
        if (rule59FeeAmount(offer)) {
            problems.add("OFFER_59");
        }
        if (rule60LimitAmount(offer)) {
            problems.add("OFFER_60");
        }
        if (rule61Attempts(offer)) {
            problems.add("OFFER_61");
        }
        if (rule62Term(offer)) {
            problems.add("OFFER_62");
        }
        if (rule63Priority(offer)) {
            problems.add("OFFER_63");
        }
        if (rule64Score(offer)) {
            problems.add("OFFER_64");
        }
        if (rule65RatePercent(offer)) {
            problems.add("OFFER_65");
        }
        if (rule66Amount(offer)) {
            problems.add("OFFER_66");
        }
        if (rule67FeeAmount(offer)) {
            problems.add("OFFER_67");
        }
        if (rule68LimitAmount(offer)) {
            problems.add("OFFER_68");
        }
        if (rule69Attempts(offer)) {
            problems.add("OFFER_69");
        }
        if (rule70Term(offer)) {
            problems.add("OFFER_70");
        }
        if (rule71Priority(offer)) {
            problems.add("OFFER_71");
        }
        if (rule72Score(offer)) {
            problems.add("OFFER_72");
        }
        if (rule73RatePercent(offer)) {
            problems.add("OFFER_73");
        }
        if (rule74Amount(offer)) {
            problems.add("OFFER_74");
        }
        if (rule75FeeAmount(offer)) {
            problems.add("OFFER_75");
        }
        if (rule76LimitAmount(offer)) {
            problems.add("OFFER_76");
        }
        if (rule77Attempts(offer)) {
            problems.add("OFFER_77");
        }
        if (rule78Term(offer)) {
            problems.add("OFFER_78");
        }
        if (rule79Priority(offer)) {
            problems.add("OFFER_79");
        }
        if (rule80Score(offer)) {
            problems.add("OFFER_80");
        }
        if (rule81RatePercent(offer)) {
            problems.add("OFFER_81");
        }
        if (rule82Amount(offer)) {
            problems.add("OFFER_82");
        }
        if (rule83FeeAmount(offer)) {
            problems.add("OFFER_83");
        }
        if (rule84LimitAmount(offer)) {
            problems.add("OFFER_84");
        }
        if (rule85Attempts(offer)) {
            problems.add("OFFER_85");
        }
        if (rule86Term(offer)) {
            problems.add("OFFER_86");
        }
        if (rule87Priority(offer)) {
            problems.add("OFFER_87");
        }
        if (rule88Score(offer)) {
            problems.add("OFFER_88");
        }
        if (rule89RatePercent(offer)) {
            problems.add("OFFER_89");
        }
        if (rule90Amount(offer)) {
            problems.add("OFFER_90");
        }
        if (rule91FeeAmount(offer)) {
            problems.add("OFFER_91");
        }
        if (rule92LimitAmount(offer)) {
            problems.add("OFFER_92");
        }
        if (rule93Attempts(offer)) {
            problems.add("OFFER_93");
        }
        if (rule94Term(offer)) {
            problems.add("OFFER_94");
        }
        if (rule95Priority(offer)) {
            problems.add("OFFER_95");
        }
        if (rule96Score(offer)) {
            problems.add("OFFER_96");
        }
        if (rule97RatePercent(offer)) {
            problems.add("OFFER_97");
        }
        return problems;
    }

    /** OFFER_01: ratePercent >= 27.67. */
    boolean rule1RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("27.67")) >= 0;
    }

    /** OFFER_02: amount >= 2500. */
    boolean rule2Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** OFFER_03: feeAmount < 10000. */
    boolean rule3FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_04: limitAmount > 10000. */
    boolean rule4LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_05: attempts > 39. */
    boolean rule5Attempts(Offer offer) {
        return offer.getAttempts() > 39;
    }

    /** OFFER_06: term >= 38. */
    boolean rule6Term(Offer offer) {
        return offer.getTerm() >= 38;
    }

    /** OFFER_07: priority < 12. */
    boolean rule7Priority(Offer offer) {
        return offer.getPriority() < 12;
    }

    /** OFFER_08: score >= 21. */
    boolean rule8Score(Offer offer) {
        return offer.getScore() >= 21;
    }

    /** OFFER_09: ratePercent >= 5.02. */
    boolean rule9RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("5.02")) >= 0;
    }

    /** OFFER_10: amount < 5000. */
    boolean rule10Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** OFFER_11: feeAmount > 10000. */
    boolean rule11FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_12: limitAmount < 25000. */
    boolean rule12LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_13: attempts >= 30. */
    boolean rule13Attempts(Offer offer) {
        return offer.getAttempts() >= 30;
    }

    /** OFFER_14: term < 17. */
    boolean rule14Term(Offer offer) {
        return offer.getTerm() < 17;
    }

    /** OFFER_15: priority < 40. */
    boolean rule15Priority(Offer offer) {
        return offer.getPriority() < 40;
    }

    /** OFFER_16: score >= 13. */
    boolean rule16Score(Offer offer) {
        return offer.getScore() >= 13;
    }

    /** OFFER_17: ratePercent >= 19.73. */
    boolean rule17RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("19.73")) >= 0;
    }

    /** OFFER_18: amount < 1000. */
    boolean rule18Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_19: feeAmount > 25000. */
    boolean rule19FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_20: limitAmount > 1000. */
    boolean rule20LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_21: attempts >= 20. */
    boolean rule21Attempts(Offer offer) {
        return offer.getAttempts() >= 20;
    }

    /** OFFER_22: term > 36. */
    boolean rule22Term(Offer offer) {
        return offer.getTerm() > 36;
    }

    /** OFFER_23: priority > 25. */
    boolean rule23Priority(Offer offer) {
        return offer.getPriority() > 25;
    }

    /** OFFER_24: score >= 14. */
    boolean rule24Score(Offer offer) {
        return offer.getScore() >= 14;
    }

    /** OFFER_25: ratePercent >= 5.87. */
    boolean rule25RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("5.87")) >= 0;
    }

    /** OFFER_26: amount < 500. */
    boolean rule26Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_27: feeAmount > 250. */
    boolean rule27FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_28: limitAmount >= 25000. */
    boolean rule28LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_29: attempts > 24. */
    boolean rule29Attempts(Offer offer) {
        return offer.getAttempts() > 24;
    }

    /** OFFER_30: term < 16. */
    boolean rule30Term(Offer offer) {
        return offer.getTerm() < 16;
    }

    /** OFFER_31: priority > 37. */
    boolean rule31Priority(Offer offer) {
        return offer.getPriority() > 37;
    }

    /** OFFER_32: score > 6. */
    boolean rule32Score(Offer offer) {
        return offer.getScore() > 6;
    }

    /** OFFER_33: ratePercent < 28.74. */
    boolean rule33RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("28.74")) < 0;
    }

    /** OFFER_34: amount < 10000. */
    boolean rule34Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_35: feeAmount < 10000. */
    boolean rule35FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_36: limitAmount >= 25000. */
    boolean rule36LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_37: attempts > 12. */
    boolean rule37Attempts(Offer offer) {
        return offer.getAttempts() > 12;
    }

    /** OFFER_38: term < 16. */
    boolean rule38Term(Offer offer) {
        return offer.getTerm() < 16;
    }

    /** OFFER_39: priority < 2. */
    boolean rule39Priority(Offer offer) {
        return offer.getPriority() < 2;
    }

    /** OFFER_40: score >= 18. */
    boolean rule40Score(Offer offer) {
        return offer.getScore() >= 18;
    }

    /** OFFER_41: ratePercent > 21.48. */
    boolean rule41RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("21.48")) > 0;
    }

    /** OFFER_42: amount > 5000. */
    boolean rule42Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_43: feeAmount < 2500. */
    boolean rule43FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_44: limitAmount > 5000. */
    boolean rule44LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_45: attempts > 3. */
    boolean rule45Attempts(Offer offer) {
        return offer.getAttempts() > 3;
    }

    /** OFFER_46: term >= 12. */
    boolean rule46Term(Offer offer) {
        return offer.getTerm() >= 12;
    }

    /** OFFER_47: priority > 40. */
    boolean rule47Priority(Offer offer) {
        return offer.getPriority() > 40;
    }

    /** OFFER_48: score < 29. */
    boolean rule48Score(Offer offer) {
        return offer.getScore() < 29;
    }

    /** OFFER_49: ratePercent >= 10.05. */
    boolean rule49RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("10.05")) >= 0;
    }

    /** OFFER_50: amount >= 500. */
    boolean rule50Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_51: feeAmount > 10000. */
    boolean rule51FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_52: limitAmount >= 5000. */
    boolean rule52LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_53: attempts > 5. */
    boolean rule53Attempts(Offer offer) {
        return offer.getAttempts() > 5;
    }

    /** OFFER_54: term < 35. */
    boolean rule54Term(Offer offer) {
        return offer.getTerm() < 35;
    }

    /** OFFER_55: priority > 7. */
    boolean rule55Priority(Offer offer) {
        return offer.getPriority() > 7;
    }

    /** OFFER_56: score >= 31. */
    boolean rule56Score(Offer offer) {
        return offer.getScore() >= 31;
    }

    /** OFFER_57: ratePercent > 26.05. */
    boolean rule57RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("26.05")) > 0;
    }

    /** OFFER_58: amount > 250. */
    boolean rule58Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_59: feeAmount >= 25000. */
    boolean rule59FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_60: limitAmount < 250. */
    boolean rule60LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_61: attempts > 22. */
    boolean rule61Attempts(Offer offer) {
        return offer.getAttempts() > 22;
    }

    /** OFFER_62: term > 6. */
    boolean rule62Term(Offer offer) {
        return offer.getTerm() > 6;
    }

    /** OFFER_63: priority > 8. */
    boolean rule63Priority(Offer offer) {
        return offer.getPriority() > 8;
    }

    /** OFFER_64: score < 36. */
    boolean rule64Score(Offer offer) {
        return offer.getScore() < 36;
    }

    /** OFFER_65: ratePercent > 7.58. */
    boolean rule65RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("7.58")) > 0;
    }

    /** OFFER_66: amount >= 5000. */
    boolean rule66Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_67: feeAmount > 2500. */
    boolean rule67FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** OFFER_68: limitAmount < 250. */
    boolean rule68LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_69: attempts < 20. */
    boolean rule69Attempts(Offer offer) {
        return offer.getAttempts() < 20;
    }

    /** OFFER_70: term > 6. */
    boolean rule70Term(Offer offer) {
        return offer.getTerm() > 6;
    }

    /** OFFER_71: priority > 9. */
    boolean rule71Priority(Offer offer) {
        return offer.getPriority() > 9;
    }

    /** OFFER_72: score > 27. */
    boolean rule72Score(Offer offer) {
        return offer.getScore() > 27;
    }

    /** OFFER_73: ratePercent >= 17.5. */
    boolean rule73RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("17.5")) >= 0;
    }

    /** OFFER_74: amount < 500. */
    boolean rule74Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_75: feeAmount < 1000. */
    boolean rule75FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_76: limitAmount > 25000. */
    boolean rule76LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_77: attempts < 26. */
    boolean rule77Attempts(Offer offer) {
        return offer.getAttempts() < 26;
    }

    /** OFFER_78: term < 4. */
    boolean rule78Term(Offer offer) {
        return offer.getTerm() < 4;
    }

    /** OFFER_79: priority < 24. */
    boolean rule79Priority(Offer offer) {
        return offer.getPriority() < 24;
    }

    /** OFFER_80: score < 14. */
    boolean rule80Score(Offer offer) {
        return offer.getScore() < 14;
    }

    /** OFFER_81: ratePercent < 13.31. */
    boolean rule81RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("13.31")) < 0;
    }

    /** OFFER_82: amount < 1000. */
    boolean rule82Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_83: feeAmount > 1000. */
    boolean rule83FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_84: limitAmount >= 25000. */
    boolean rule84LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_85: attempts > 23. */
    boolean rule85Attempts(Offer offer) {
        return offer.getAttempts() > 23;
    }

    /** OFFER_86: term > 25. */
    boolean rule86Term(Offer offer) {
        return offer.getTerm() > 25;
    }

    /** OFFER_87: priority > 5. */
    boolean rule87Priority(Offer offer) {
        return offer.getPriority() > 5;
    }

    /** OFFER_88: score >= 16. */
    boolean rule88Score(Offer offer) {
        return offer.getScore() >= 16;
    }

    /** OFFER_89: ratePercent < 22.47. */
    boolean rule89RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.47")) < 0;
    }

    /** OFFER_90: amount > 25000. */
    boolean rule90Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_91: feeAmount >= 250. */
    boolean rule91FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_92: limitAmount < 250. */
    boolean rule92LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_93: attempts >= 33. */
    boolean rule93Attempts(Offer offer) {
        return offer.getAttempts() >= 33;
    }

    /** OFFER_94: term < 6. */
    boolean rule94Term(Offer offer) {
        return offer.getTerm() < 6;
    }

    /** OFFER_95: priority >= 26. */
    boolean rule95Priority(Offer offer) {
        return offer.getPriority() >= 26;
    }

    /** OFFER_96: score < 40. */
    boolean rule96Score(Offer offer) {
        return offer.getScore() < 40;
    }

    /** OFFER_97: ratePercent >= 23.74. */
    boolean rule97RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("23.74")) >= 0;
    }
}
