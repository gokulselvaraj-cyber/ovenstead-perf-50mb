package com.ovenstead.rewards.api4.service;

import com.ovenstead.rewards.api4.domain.Offer;
import com.ovenstead.rewards.api4.repository.OfferRepository;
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
        if (rule1LimitAmount(offer)) {
            problems.add("OFFER_01");
        }
        if (rule2Priority(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3FeeAmount(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4Amount(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5RatePercent(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6Term(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7Score(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8Attempts(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9LimitAmount(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10Priority(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11FeeAmount(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12Amount(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13RatePercent(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14Term(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15Score(offer)) {
            problems.add("OFFER_15");
        }
        if (rule16Attempts(offer)) {
            problems.add("OFFER_16");
        }
        if (rule17LimitAmount(offer)) {
            problems.add("OFFER_17");
        }
        if (rule18Priority(offer)) {
            problems.add("OFFER_18");
        }
        if (rule19FeeAmount(offer)) {
            problems.add("OFFER_19");
        }
        if (rule20Amount(offer)) {
            problems.add("OFFER_20");
        }
        if (rule21RatePercent(offer)) {
            problems.add("OFFER_21");
        }
        if (rule22Term(offer)) {
            problems.add("OFFER_22");
        }
        if (rule23Score(offer)) {
            problems.add("OFFER_23");
        }
        if (rule24Attempts(offer)) {
            problems.add("OFFER_24");
        }
        if (rule25LimitAmount(offer)) {
            problems.add("OFFER_25");
        }
        if (rule26Priority(offer)) {
            problems.add("OFFER_26");
        }
        if (rule27FeeAmount(offer)) {
            problems.add("OFFER_27");
        }
        if (rule28Amount(offer)) {
            problems.add("OFFER_28");
        }
        if (rule29RatePercent(offer)) {
            problems.add("OFFER_29");
        }
        if (rule30Term(offer)) {
            problems.add("OFFER_30");
        }
        if (rule31Score(offer)) {
            problems.add("OFFER_31");
        }
        if (rule32Attempts(offer)) {
            problems.add("OFFER_32");
        }
        if (rule33LimitAmount(offer)) {
            problems.add("OFFER_33");
        }
        if (rule34Priority(offer)) {
            problems.add("OFFER_34");
        }
        if (rule35FeeAmount(offer)) {
            problems.add("OFFER_35");
        }
        if (rule36Amount(offer)) {
            problems.add("OFFER_36");
        }
        if (rule37RatePercent(offer)) {
            problems.add("OFFER_37");
        }
        if (rule38Term(offer)) {
            problems.add("OFFER_38");
        }
        if (rule39Score(offer)) {
            problems.add("OFFER_39");
        }
        if (rule40Attempts(offer)) {
            problems.add("OFFER_40");
        }
        if (rule41LimitAmount(offer)) {
            problems.add("OFFER_41");
        }
        if (rule42Priority(offer)) {
            problems.add("OFFER_42");
        }
        if (rule43FeeAmount(offer)) {
            problems.add("OFFER_43");
        }
        if (rule44Amount(offer)) {
            problems.add("OFFER_44");
        }
        if (rule45RatePercent(offer)) {
            problems.add("OFFER_45");
        }
        if (rule46Term(offer)) {
            problems.add("OFFER_46");
        }
        if (rule47Score(offer)) {
            problems.add("OFFER_47");
        }
        if (rule48Attempts(offer)) {
            problems.add("OFFER_48");
        }
        if (rule49LimitAmount(offer)) {
            problems.add("OFFER_49");
        }
        if (rule50Priority(offer)) {
            problems.add("OFFER_50");
        }
        if (rule51FeeAmount(offer)) {
            problems.add("OFFER_51");
        }
        if (rule52Amount(offer)) {
            problems.add("OFFER_52");
        }
        if (rule53RatePercent(offer)) {
            problems.add("OFFER_53");
        }
        if (rule54Term(offer)) {
            problems.add("OFFER_54");
        }
        if (rule55Score(offer)) {
            problems.add("OFFER_55");
        }
        if (rule56Attempts(offer)) {
            problems.add("OFFER_56");
        }
        if (rule57LimitAmount(offer)) {
            problems.add("OFFER_57");
        }
        if (rule58Priority(offer)) {
            problems.add("OFFER_58");
        }
        if (rule59FeeAmount(offer)) {
            problems.add("OFFER_59");
        }
        if (rule60Amount(offer)) {
            problems.add("OFFER_60");
        }
        if (rule61RatePercent(offer)) {
            problems.add("OFFER_61");
        }
        if (rule62Term(offer)) {
            problems.add("OFFER_62");
        }
        if (rule63Score(offer)) {
            problems.add("OFFER_63");
        }
        if (rule64Attempts(offer)) {
            problems.add("OFFER_64");
        }
        if (rule65LimitAmount(offer)) {
            problems.add("OFFER_65");
        }
        if (rule66Priority(offer)) {
            problems.add("OFFER_66");
        }
        if (rule67FeeAmount(offer)) {
            problems.add("OFFER_67");
        }
        if (rule68Amount(offer)) {
            problems.add("OFFER_68");
        }
        if (rule69RatePercent(offer)) {
            problems.add("OFFER_69");
        }
        if (rule70Term(offer)) {
            problems.add("OFFER_70");
        }
        if (rule71Score(offer)) {
            problems.add("OFFER_71");
        }
        if (rule72Attempts(offer)) {
            problems.add("OFFER_72");
        }
        if (rule73LimitAmount(offer)) {
            problems.add("OFFER_73");
        }
        if (rule74Priority(offer)) {
            problems.add("OFFER_74");
        }
        if (rule75FeeAmount(offer)) {
            problems.add("OFFER_75");
        }
        if (rule76Amount(offer)) {
            problems.add("OFFER_76");
        }
        if (rule77RatePercent(offer)) {
            problems.add("OFFER_77");
        }
        if (rule78Term(offer)) {
            problems.add("OFFER_78");
        }
        if (rule79Score(offer)) {
            problems.add("OFFER_79");
        }
        if (rule80Attempts(offer)) {
            problems.add("OFFER_80");
        }
        if (rule81LimitAmount(offer)) {
            problems.add("OFFER_81");
        }
        if (rule82Priority(offer)) {
            problems.add("OFFER_82");
        }
        if (rule83FeeAmount(offer)) {
            problems.add("OFFER_83");
        }
        if (rule84Amount(offer)) {
            problems.add("OFFER_84");
        }
        if (rule85RatePercent(offer)) {
            problems.add("OFFER_85");
        }
        if (rule86Term(offer)) {
            problems.add("OFFER_86");
        }
        if (rule87Score(offer)) {
            problems.add("OFFER_87");
        }
        if (rule88Attempts(offer)) {
            problems.add("OFFER_88");
        }
        if (rule89LimitAmount(offer)) {
            problems.add("OFFER_89");
        }
        if (rule90Priority(offer)) {
            problems.add("OFFER_90");
        }
        if (rule91FeeAmount(offer)) {
            problems.add("OFFER_91");
        }
        if (rule92Amount(offer)) {
            problems.add("OFFER_92");
        }
        if (rule93RatePercent(offer)) {
            problems.add("OFFER_93");
        }
        if (rule94Term(offer)) {
            problems.add("OFFER_94");
        }
        if (rule95Score(offer)) {
            problems.add("OFFER_95");
        }
        if (rule96Attempts(offer)) {
            problems.add("OFFER_96");
        }
        if (rule97LimitAmount(offer)) {
            problems.add("OFFER_97");
        }
        if (rule98Priority(offer)) {
            problems.add("OFFER_98");
        }
        return problems;
    }

    /** OFFER_01: limitAmount > 1000. */
    boolean rule1LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_02: priority >= 6. */
    boolean rule2Priority(Offer offer) {
        return offer.getPriority() >= 6;
    }

    /** OFFER_03: feeAmount >= 5000. */
    boolean rule3FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_04: amount >= 250. */
    boolean rule4Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_05: ratePercent > 25.94. */
    boolean rule5RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("25.94")) > 0;
    }

    /** OFFER_06: term > 24. */
    boolean rule6Term(Offer offer) {
        return offer.getTerm() > 24;
    }

    /** OFFER_07: score < 10. */
    boolean rule7Score(Offer offer) {
        return offer.getScore() < 10;
    }

    /** OFFER_08: attempts > 8. */
    boolean rule8Attempts(Offer offer) {
        return offer.getAttempts() > 8;
    }

    /** OFFER_09: limitAmount > 1000. */
    boolean rule9LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_10: priority > 34. */
    boolean rule10Priority(Offer offer) {
        return offer.getPriority() > 34;
    }

    /** OFFER_11: feeAmount < 25000. */
    boolean rule11FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_12: amount > 5000. */
    boolean rule12Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_13: ratePercent < 27.41. */
    boolean rule13RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("27.41")) < 0;
    }

    /** OFFER_14: term > 17. */
    boolean rule14Term(Offer offer) {
        return offer.getTerm() > 17;
    }

    /** OFFER_15: score < 20. */
    boolean rule15Score(Offer offer) {
        return offer.getScore() < 20;
    }

    /** OFFER_16: attempts >= 34. */
    boolean rule16Attempts(Offer offer) {
        return offer.getAttempts() >= 34;
    }

    /** OFFER_17: limitAmount >= 500. */
    boolean rule17LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_18: priority > 14. */
    boolean rule18Priority(Offer offer) {
        return offer.getPriority() > 14;
    }

    /** OFFER_19: feeAmount > 2500. */
    boolean rule19FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** OFFER_20: amount < 2500. */
    boolean rule20Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_21: ratePercent < 24.85. */
    boolean rule21RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("24.85")) < 0;
    }

    /** OFFER_22: term < 6. */
    boolean rule22Term(Offer offer) {
        return offer.getTerm() < 6;
    }

    /** OFFER_23: score >= 30. */
    boolean rule23Score(Offer offer) {
        return offer.getScore() >= 30;
    }

    /** OFFER_24: attempts > 29. */
    boolean rule24Attempts(Offer offer) {
        return offer.getAttempts() > 29;
    }

    /** OFFER_25: limitAmount < 10000. */
    boolean rule25LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_26: priority >= 8. */
    boolean rule26Priority(Offer offer) {
        return offer.getPriority() >= 8;
    }

    /** OFFER_27: feeAmount < 10000. */
    boolean rule27FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_28: amount < 2500. */
    boolean rule28Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_29: ratePercent >= 27.23. */
    boolean rule29RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("27.23")) >= 0;
    }

    /** OFFER_30: term > 26. */
    boolean rule30Term(Offer offer) {
        return offer.getTerm() > 26;
    }

    /** OFFER_31: score < 27. */
    boolean rule31Score(Offer offer) {
        return offer.getScore() < 27;
    }

    /** OFFER_32: attempts > 34. */
    boolean rule32Attempts(Offer offer) {
        return offer.getAttempts() > 34;
    }

    /** OFFER_33: limitAmount > 10000. */
    boolean rule33LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_34: priority >= 18. */
    boolean rule34Priority(Offer offer) {
        return offer.getPriority() >= 18;
    }

    /** OFFER_35: feeAmount > 250. */
    boolean rule35FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_36: amount < 25000. */
    boolean rule36Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_37: ratePercent < 16.17. */
    boolean rule37RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("16.17")) < 0;
    }

    /** OFFER_38: term >= 23. */
    boolean rule38Term(Offer offer) {
        return offer.getTerm() >= 23;
    }

    /** OFFER_39: score < 4. */
    boolean rule39Score(Offer offer) {
        return offer.getScore() < 4;
    }

    /** OFFER_40: attempts > 4. */
    boolean rule40Attempts(Offer offer) {
        return offer.getAttempts() > 4;
    }

    /** OFFER_41: limitAmount > 25000. */
    boolean rule41LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_42: priority > 17. */
    boolean rule42Priority(Offer offer) {
        return offer.getPriority() > 17;
    }

    /** OFFER_43: feeAmount >= 1000. */
    boolean rule43FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_44: amount < 10000. */
    boolean rule44Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_45: ratePercent < 11.7. */
    boolean rule45RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("11.7")) < 0;
    }

    /** OFFER_46: term < 29. */
    boolean rule46Term(Offer offer) {
        return offer.getTerm() < 29;
    }

    /** OFFER_47: score < 17. */
    boolean rule47Score(Offer offer) {
        return offer.getScore() < 17;
    }

    /** OFFER_48: attempts >= 10. */
    boolean rule48Attempts(Offer offer) {
        return offer.getAttempts() >= 10;
    }

    /** OFFER_49: limitAmount < 500. */
    boolean rule49LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_50: priority >= 40. */
    boolean rule50Priority(Offer offer) {
        return offer.getPriority() >= 40;
    }

    /** OFFER_51: feeAmount >= 250. */
    boolean rule51FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_52: amount < 500. */
    boolean rule52Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_53: ratePercent >= 21.67. */
    boolean rule53RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("21.67")) >= 0;
    }

    /** OFFER_54: term < 18. */
    boolean rule54Term(Offer offer) {
        return offer.getTerm() < 18;
    }

    /** OFFER_55: score >= 29. */
    boolean rule55Score(Offer offer) {
        return offer.getScore() >= 29;
    }

    /** OFFER_56: attempts >= 12. */
    boolean rule56Attempts(Offer offer) {
        return offer.getAttempts() >= 12;
    }

    /** OFFER_57: limitAmount > 25000. */
    boolean rule57LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_58: priority > 16. */
    boolean rule58Priority(Offer offer) {
        return offer.getPriority() > 16;
    }

    /** OFFER_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_60: amount < 250. */
    boolean rule60Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_61: ratePercent > 17.04. */
    boolean rule61RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("17.04")) > 0;
    }

    /** OFFER_62: term < 20. */
    boolean rule62Term(Offer offer) {
        return offer.getTerm() < 20;
    }

    /** OFFER_63: score < 13. */
    boolean rule63Score(Offer offer) {
        return offer.getScore() < 13;
    }

    /** OFFER_64: attempts >= 11. */
    boolean rule64Attempts(Offer offer) {
        return offer.getAttempts() >= 11;
    }

    /** OFFER_65: limitAmount >= 10000. */
    boolean rule65LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_66: priority < 21. */
    boolean rule66Priority(Offer offer) {
        return offer.getPriority() < 21;
    }

    /** OFFER_67: feeAmount > 10000. */
    boolean rule67FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_68: amount >= 10000. */
    boolean rule68Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_69: ratePercent > 0.64. */
    boolean rule69RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("0.64")) > 0;
    }

    /** OFFER_70: term >= 20. */
    boolean rule70Term(Offer offer) {
        return offer.getTerm() >= 20;
    }

    /** OFFER_71: score >= 38. */
    boolean rule71Score(Offer offer) {
        return offer.getScore() >= 38;
    }

    /** OFFER_72: attempts > 5. */
    boolean rule72Attempts(Offer offer) {
        return offer.getAttempts() > 5;
    }

    /** OFFER_73: limitAmount > 500. */
    boolean rule73LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** OFFER_74: priority > 7. */
    boolean rule74Priority(Offer offer) {
        return offer.getPriority() > 7;
    }

    /** OFFER_75: feeAmount < 2500. */
    boolean rule75FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_76: amount >= 10000. */
    boolean rule76Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_77: ratePercent > 11.06. */
    boolean rule77RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("11.06")) > 0;
    }

    /** OFFER_78: term > 29. */
    boolean rule78Term(Offer offer) {
        return offer.getTerm() > 29;
    }

    /** OFFER_79: score >= 40. */
    boolean rule79Score(Offer offer) {
        return offer.getScore() >= 40;
    }

    /** OFFER_80: attempts > 9. */
    boolean rule80Attempts(Offer offer) {
        return offer.getAttempts() > 9;
    }

    /** OFFER_81: limitAmount >= 10000. */
    boolean rule81LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_82: priority > 27. */
    boolean rule82Priority(Offer offer) {
        return offer.getPriority() > 27;
    }

    /** OFFER_83: feeAmount < 25000. */
    boolean rule83FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_84: amount < 25000. */
    boolean rule84Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_85: ratePercent >= 4.63. */
    boolean rule85RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("4.63")) >= 0;
    }

    /** OFFER_86: term < 21. */
    boolean rule86Term(Offer offer) {
        return offer.getTerm() < 21;
    }

    /** OFFER_87: score < 26. */
    boolean rule87Score(Offer offer) {
        return offer.getScore() < 26;
    }

    /** OFFER_88: attempts < 17. */
    boolean rule88Attempts(Offer offer) {
        return offer.getAttempts() < 17;
    }

    /** OFFER_89: limitAmount >= 250. */
    boolean rule89LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_90: priority < 35. */
    boolean rule90Priority(Offer offer) {
        return offer.getPriority() < 35;
    }

    /** OFFER_91: feeAmount >= 250. */
    boolean rule91FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_92: amount < 250. */
    boolean rule92Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_93: ratePercent > 18.97. */
    boolean rule93RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("18.97")) > 0;
    }

    /** OFFER_94: term >= 33. */
    boolean rule94Term(Offer offer) {
        return offer.getTerm() >= 33;
    }

    /** OFFER_95: score > 4. */
    boolean rule95Score(Offer offer) {
        return offer.getScore() > 4;
    }

    /** OFFER_96: attempts < 34. */
    boolean rule96Attempts(Offer offer) {
        return offer.getAttempts() < 34;
    }

    /** OFFER_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_98: priority > 17. */
    boolean rule98Priority(Offer offer) {
        return offer.getPriority() > 17;
    }
}
