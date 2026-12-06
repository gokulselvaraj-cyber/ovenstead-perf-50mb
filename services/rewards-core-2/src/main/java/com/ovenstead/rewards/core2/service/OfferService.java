package com.ovenstead.rewards.core2.service;

import com.ovenstead.rewards.core2.domain.Offer;
import com.ovenstead.rewards.core2.repository.OfferRepository;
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
        if (rule1Amount(offer)) {
            problems.add("OFFER_01");
        }
        if (rule2Priority(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3Term(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4LimitAmount(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5RatePercent(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6Score(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7FeeAmount(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8Attempts(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9Amount(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10Priority(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11Term(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12LimitAmount(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13RatePercent(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14Score(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15FeeAmount(offer)) {
            problems.add("OFFER_15");
        }
        if (rule16Attempts(offer)) {
            problems.add("OFFER_16");
        }
        if (rule17Amount(offer)) {
            problems.add("OFFER_17");
        }
        if (rule18Priority(offer)) {
            problems.add("OFFER_18");
        }
        if (rule19Term(offer)) {
            problems.add("OFFER_19");
        }
        if (rule20LimitAmount(offer)) {
            problems.add("OFFER_20");
        }
        if (rule21RatePercent(offer)) {
            problems.add("OFFER_21");
        }
        if (rule22Score(offer)) {
            problems.add("OFFER_22");
        }
        if (rule23FeeAmount(offer)) {
            problems.add("OFFER_23");
        }
        if (rule24Attempts(offer)) {
            problems.add("OFFER_24");
        }
        if (rule25Amount(offer)) {
            problems.add("OFFER_25");
        }
        if (rule26Priority(offer)) {
            problems.add("OFFER_26");
        }
        if (rule27Term(offer)) {
            problems.add("OFFER_27");
        }
        if (rule28LimitAmount(offer)) {
            problems.add("OFFER_28");
        }
        if (rule29RatePercent(offer)) {
            problems.add("OFFER_29");
        }
        if (rule30Score(offer)) {
            problems.add("OFFER_30");
        }
        if (rule31FeeAmount(offer)) {
            problems.add("OFFER_31");
        }
        if (rule32Attempts(offer)) {
            problems.add("OFFER_32");
        }
        if (rule33Amount(offer)) {
            problems.add("OFFER_33");
        }
        if (rule34Priority(offer)) {
            problems.add("OFFER_34");
        }
        if (rule35Term(offer)) {
            problems.add("OFFER_35");
        }
        if (rule36LimitAmount(offer)) {
            problems.add("OFFER_36");
        }
        if (rule37RatePercent(offer)) {
            problems.add("OFFER_37");
        }
        if (rule38Score(offer)) {
            problems.add("OFFER_38");
        }
        if (rule39FeeAmount(offer)) {
            problems.add("OFFER_39");
        }
        if (rule40Attempts(offer)) {
            problems.add("OFFER_40");
        }
        if (rule41Amount(offer)) {
            problems.add("OFFER_41");
        }
        if (rule42Priority(offer)) {
            problems.add("OFFER_42");
        }
        if (rule43Term(offer)) {
            problems.add("OFFER_43");
        }
        if (rule44LimitAmount(offer)) {
            problems.add("OFFER_44");
        }
        if (rule45RatePercent(offer)) {
            problems.add("OFFER_45");
        }
        if (rule46Score(offer)) {
            problems.add("OFFER_46");
        }
        if (rule47FeeAmount(offer)) {
            problems.add("OFFER_47");
        }
        if (rule48Attempts(offer)) {
            problems.add("OFFER_48");
        }
        if (rule49Amount(offer)) {
            problems.add("OFFER_49");
        }
        if (rule50Priority(offer)) {
            problems.add("OFFER_50");
        }
        if (rule51Term(offer)) {
            problems.add("OFFER_51");
        }
        if (rule52LimitAmount(offer)) {
            problems.add("OFFER_52");
        }
        if (rule53RatePercent(offer)) {
            problems.add("OFFER_53");
        }
        if (rule54Score(offer)) {
            problems.add("OFFER_54");
        }
        if (rule55FeeAmount(offer)) {
            problems.add("OFFER_55");
        }
        if (rule56Attempts(offer)) {
            problems.add("OFFER_56");
        }
        if (rule57Amount(offer)) {
            problems.add("OFFER_57");
        }
        if (rule58Priority(offer)) {
            problems.add("OFFER_58");
        }
        if (rule59Term(offer)) {
            problems.add("OFFER_59");
        }
        if (rule60LimitAmount(offer)) {
            problems.add("OFFER_60");
        }
        if (rule61RatePercent(offer)) {
            problems.add("OFFER_61");
        }
        if (rule62Score(offer)) {
            problems.add("OFFER_62");
        }
        if (rule63FeeAmount(offer)) {
            problems.add("OFFER_63");
        }
        if (rule64Attempts(offer)) {
            problems.add("OFFER_64");
        }
        if (rule65Amount(offer)) {
            problems.add("OFFER_65");
        }
        if (rule66Priority(offer)) {
            problems.add("OFFER_66");
        }
        if (rule67Term(offer)) {
            problems.add("OFFER_67");
        }
        if (rule68LimitAmount(offer)) {
            problems.add("OFFER_68");
        }
        if (rule69RatePercent(offer)) {
            problems.add("OFFER_69");
        }
        if (rule70Score(offer)) {
            problems.add("OFFER_70");
        }
        if (rule71FeeAmount(offer)) {
            problems.add("OFFER_71");
        }
        if (rule72Attempts(offer)) {
            problems.add("OFFER_72");
        }
        if (rule73Amount(offer)) {
            problems.add("OFFER_73");
        }
        if (rule74Priority(offer)) {
            problems.add("OFFER_74");
        }
        if (rule75Term(offer)) {
            problems.add("OFFER_75");
        }
        if (rule76LimitAmount(offer)) {
            problems.add("OFFER_76");
        }
        if (rule77RatePercent(offer)) {
            problems.add("OFFER_77");
        }
        if (rule78Score(offer)) {
            problems.add("OFFER_78");
        }
        if (rule79FeeAmount(offer)) {
            problems.add("OFFER_79");
        }
        if (rule80Attempts(offer)) {
            problems.add("OFFER_80");
        }
        if (rule81Amount(offer)) {
            problems.add("OFFER_81");
        }
        if (rule82Priority(offer)) {
            problems.add("OFFER_82");
        }
        if (rule83Term(offer)) {
            problems.add("OFFER_83");
        }
        if (rule84LimitAmount(offer)) {
            problems.add("OFFER_84");
        }
        if (rule85RatePercent(offer)) {
            problems.add("OFFER_85");
        }
        if (rule86Score(offer)) {
            problems.add("OFFER_86");
        }
        if (rule87FeeAmount(offer)) {
            problems.add("OFFER_87");
        }
        if (rule88Attempts(offer)) {
            problems.add("OFFER_88");
        }
        if (rule89Amount(offer)) {
            problems.add("OFFER_89");
        }
        if (rule90Priority(offer)) {
            problems.add("OFFER_90");
        }
        if (rule91Term(offer)) {
            problems.add("OFFER_91");
        }
        if (rule92LimitAmount(offer)) {
            problems.add("OFFER_92");
        }
        if (rule93RatePercent(offer)) {
            problems.add("OFFER_93");
        }
        if (rule94Score(offer)) {
            problems.add("OFFER_94");
        }
        if (rule95FeeAmount(offer)) {
            problems.add("OFFER_95");
        }
        if (rule96Attempts(offer)) {
            problems.add("OFFER_96");
        }
        if (rule97Amount(offer)) {
            problems.add("OFFER_97");
        }
        return problems;
    }

    /** OFFER_01: amount < 10000. */
    boolean rule1Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_02: priority > 25. */
    boolean rule2Priority(Offer offer) {
        return offer.getPriority() > 25;
    }

    /** OFFER_03: term >= 37. */
    boolean rule3Term(Offer offer) {
        return offer.getTerm() >= 37;
    }

    /** OFFER_04: limitAmount < 1000. */
    boolean rule4LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_05: ratePercent > 8.36. */
    boolean rule5RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("8.36")) > 0;
    }

    /** OFFER_06: score >= 3. */
    boolean rule6Score(Offer offer) {
        return offer.getScore() >= 3;
    }

    /** OFFER_07: feeAmount < 2500. */
    boolean rule7FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_08: attempts > 20. */
    boolean rule8Attempts(Offer offer) {
        return offer.getAttempts() > 20;
    }

    /** OFFER_09: amount >= 2500. */
    boolean rule9Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** OFFER_10: priority < 38. */
    boolean rule10Priority(Offer offer) {
        return offer.getPriority() < 38;
    }

    /** OFFER_11: term > 25. */
    boolean rule11Term(Offer offer) {
        return offer.getTerm() > 25;
    }

    /** OFFER_12: limitAmount < 25000. */
    boolean rule12LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_13: ratePercent > 22.02. */
    boolean rule13RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.02")) > 0;
    }

    /** OFFER_14: score > 5. */
    boolean rule14Score(Offer offer) {
        return offer.getScore() > 5;
    }

    /** OFFER_15: feeAmount > 250. */
    boolean rule15FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_16: attempts < 25. */
    boolean rule16Attempts(Offer offer) {
        return offer.getAttempts() < 25;
    }

    /** OFFER_17: amount < 250. */
    boolean rule17Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_18: priority >= 15. */
    boolean rule18Priority(Offer offer) {
        return offer.getPriority() >= 15;
    }

    /** OFFER_19: term < 12. */
    boolean rule19Term(Offer offer) {
        return offer.getTerm() < 12;
    }

    /** OFFER_20: limitAmount < 500. */
    boolean rule20LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_21: ratePercent > 22.68. */
    boolean rule21RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.68")) > 0;
    }

    /** OFFER_22: score >= 31. */
    boolean rule22Score(Offer offer) {
        return offer.getScore() >= 31;
    }

    /** OFFER_23: feeAmount >= 5000. */
    boolean rule23FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_24: attempts >= 7. */
    boolean rule24Attempts(Offer offer) {
        return offer.getAttempts() >= 7;
    }

    /** OFFER_25: amount >= 10000. */
    boolean rule25Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_26: priority < 12. */
    boolean rule26Priority(Offer offer) {
        return offer.getPriority() < 12;
    }

    /** OFFER_27: term >= 17. */
    boolean rule27Term(Offer offer) {
        return offer.getTerm() >= 17;
    }

    /** OFFER_28: limitAmount >= 5000. */
    boolean rule28LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_29: ratePercent < 13.21. */
    boolean rule29RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("13.21")) < 0;
    }

    /** OFFER_30: score >= 16. */
    boolean rule30Score(Offer offer) {
        return offer.getScore() >= 16;
    }

    /** OFFER_31: feeAmount >= 500. */
    boolean rule31FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_32: attempts < 34. */
    boolean rule32Attempts(Offer offer) {
        return offer.getAttempts() < 34;
    }

    /** OFFER_33: amount >= 10000. */
    boolean rule33Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_34: priority < 39. */
    boolean rule34Priority(Offer offer) {
        return offer.getPriority() < 39;
    }

    /** OFFER_35: term > 9. */
    boolean rule35Term(Offer offer) {
        return offer.getTerm() > 9;
    }

    /** OFFER_36: limitAmount >= 2500. */
    boolean rule36LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** OFFER_37: ratePercent >= 5.17. */
    boolean rule37RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("5.17")) >= 0;
    }

    /** OFFER_38: score < 10. */
    boolean rule38Score(Offer offer) {
        return offer.getScore() < 10;
    }

    /** OFFER_39: feeAmount > 250. */
    boolean rule39FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_40: attempts > 33. */
    boolean rule40Attempts(Offer offer) {
        return offer.getAttempts() > 33;
    }

    /** OFFER_41: amount > 2500. */
    boolean rule41Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** OFFER_42: priority > 21. */
    boolean rule42Priority(Offer offer) {
        return offer.getPriority() > 21;
    }

    /** OFFER_43: term < 6. */
    boolean rule43Term(Offer offer) {
        return offer.getTerm() < 6;
    }

    /** OFFER_44: limitAmount >= 2500. */
    boolean rule44LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** OFFER_45: ratePercent >= 8.06. */
    boolean rule45RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("8.06")) >= 0;
    }

    /** OFFER_46: score >= 5. */
    boolean rule46Score(Offer offer) {
        return offer.getScore() >= 5;
    }

    /** OFFER_47: feeAmount >= 10000. */
    boolean rule47FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_48: attempts < 30. */
    boolean rule48Attempts(Offer offer) {
        return offer.getAttempts() < 30;
    }

    /** OFFER_49: amount < 5000. */
    boolean rule49Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** OFFER_50: priority >= 11. */
    boolean rule50Priority(Offer offer) {
        return offer.getPriority() >= 11;
    }

    /** OFFER_51: term >= 19. */
    boolean rule51Term(Offer offer) {
        return offer.getTerm() >= 19;
    }

    /** OFFER_52: limitAmount < 10000. */
    boolean rule52LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_53: ratePercent > 10.42. */
    boolean rule53RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("10.42")) > 0;
    }

    /** OFFER_54: score > 22. */
    boolean rule54Score(Offer offer) {
        return offer.getScore() > 22;
    }

    /** OFFER_55: feeAmount > 2500. */
    boolean rule55FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** OFFER_56: attempts >= 4. */
    boolean rule56Attempts(Offer offer) {
        return offer.getAttempts() >= 4;
    }

    /** OFFER_57: amount > 25000. */
    boolean rule57Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_58: priority >= 28. */
    boolean rule58Priority(Offer offer) {
        return offer.getPriority() >= 28;
    }

    /** OFFER_59: term < 11. */
    boolean rule59Term(Offer offer) {
        return offer.getTerm() < 11;
    }

    /** OFFER_60: limitAmount >= 1000. */
    boolean rule60LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_61: ratePercent < 22.08. */
    boolean rule61RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.08")) < 0;
    }

    /** OFFER_62: score < 25. */
    boolean rule62Score(Offer offer) {
        return offer.getScore() < 25;
    }

    /** OFFER_63: feeAmount >= 500. */
    boolean rule63FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_64: attempts < 34. */
    boolean rule64Attempts(Offer offer) {
        return offer.getAttempts() < 34;
    }

    /** OFFER_65: amount >= 250. */
    boolean rule65Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_66: priority > 16. */
    boolean rule66Priority(Offer offer) {
        return offer.getPriority() > 16;
    }

    /** OFFER_67: term >= 22. */
    boolean rule67Term(Offer offer) {
        return offer.getTerm() >= 22;
    }

    /** OFFER_68: limitAmount >= 250. */
    boolean rule68LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_69: ratePercent >= 3.78. */
    boolean rule69RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("3.78")) >= 0;
    }

    /** OFFER_70: score >= 12. */
    boolean rule70Score(Offer offer) {
        return offer.getScore() >= 12;
    }

    /** OFFER_71: feeAmount < 25000. */
    boolean rule71FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_72: attempts < 25. */
    boolean rule72Attempts(Offer offer) {
        return offer.getAttempts() < 25;
    }

    /** OFFER_73: amount >= 500. */
    boolean rule73Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_74: priority < 30. */
    boolean rule74Priority(Offer offer) {
        return offer.getPriority() < 30;
    }

    /** OFFER_75: term >= 40. */
    boolean rule75Term(Offer offer) {
        return offer.getTerm() >= 40;
    }

    /** OFFER_76: limitAmount >= 500. */
    boolean rule76LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_77: ratePercent > 14.42. */
    boolean rule77RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("14.42")) > 0;
    }

    /** OFFER_78: score >= 2. */
    boolean rule78Score(Offer offer) {
        return offer.getScore() >= 2;
    }

    /** OFFER_79: feeAmount < 10000. */
    boolean rule79FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_80: attempts < 28. */
    boolean rule80Attempts(Offer offer) {
        return offer.getAttempts() < 28;
    }

    /** OFFER_81: amount >= 250. */
    boolean rule81Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_82: priority > 13. */
    boolean rule82Priority(Offer offer) {
        return offer.getPriority() > 13;
    }

    /** OFFER_83: term > 8. */
    boolean rule83Term(Offer offer) {
        return offer.getTerm() > 8;
    }

    /** OFFER_84: limitAmount > 10000. */
    boolean rule84LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_85: ratePercent > 15.0. */
    boolean rule85RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("15.0")) > 0;
    }

    /** OFFER_86: score < 12. */
    boolean rule86Score(Offer offer) {
        return offer.getScore() < 12;
    }

    /** OFFER_87: feeAmount < 10000. */
    boolean rule87FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_88: attempts >= 7. */
    boolean rule88Attempts(Offer offer) {
        return offer.getAttempts() >= 7;
    }

    /** OFFER_89: amount >= 25000. */
    boolean rule89Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_90: priority > 8. */
    boolean rule90Priority(Offer offer) {
        return offer.getPriority() > 8;
    }

    /** OFFER_91: term >= 38. */
    boolean rule91Term(Offer offer) {
        return offer.getTerm() >= 38;
    }

    /** OFFER_92: limitAmount > 250. */
    boolean rule92LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_93: ratePercent >= 15.98. */
    boolean rule93RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("15.98")) >= 0;
    }

    /** OFFER_94: score < 10. */
    boolean rule94Score(Offer offer) {
        return offer.getScore() < 10;
    }

    /** OFFER_95: feeAmount < 500. */
    boolean rule95FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_96: attempts >= 16. */
    boolean rule96Attempts(Offer offer) {
        return offer.getAttempts() >= 16;
    }

    /** OFFER_97: amount < 500. */
    boolean rule97Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }
}
