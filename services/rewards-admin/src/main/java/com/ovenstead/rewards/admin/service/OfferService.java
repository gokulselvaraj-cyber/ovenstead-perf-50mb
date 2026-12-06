package com.ovenstead.rewards.admin.service;

import com.ovenstead.rewards.admin.domain.Offer;
import com.ovenstead.rewards.admin.repository.OfferRepository;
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
        if (rule1Score(offer)) {
            problems.add("OFFER_01");
        }
        if (rule2Term(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3Amount(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4Priority(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5RatePercent(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6LimitAmount(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7FeeAmount(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8Attempts(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9Score(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10Term(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11Amount(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12Priority(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13RatePercent(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14LimitAmount(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15FeeAmount(offer)) {
            problems.add("OFFER_15");
        }
        if (rule16Attempts(offer)) {
            problems.add("OFFER_16");
        }
        if (rule17Score(offer)) {
            problems.add("OFFER_17");
        }
        if (rule18Term(offer)) {
            problems.add("OFFER_18");
        }
        if (rule19Amount(offer)) {
            problems.add("OFFER_19");
        }
        if (rule20Priority(offer)) {
            problems.add("OFFER_20");
        }
        if (rule21RatePercent(offer)) {
            problems.add("OFFER_21");
        }
        if (rule22LimitAmount(offer)) {
            problems.add("OFFER_22");
        }
        if (rule23FeeAmount(offer)) {
            problems.add("OFFER_23");
        }
        if (rule24Attempts(offer)) {
            problems.add("OFFER_24");
        }
        if (rule25Score(offer)) {
            problems.add("OFFER_25");
        }
        if (rule26Term(offer)) {
            problems.add("OFFER_26");
        }
        if (rule27Amount(offer)) {
            problems.add("OFFER_27");
        }
        if (rule28Priority(offer)) {
            problems.add("OFFER_28");
        }
        if (rule29RatePercent(offer)) {
            problems.add("OFFER_29");
        }
        if (rule30LimitAmount(offer)) {
            problems.add("OFFER_30");
        }
        if (rule31FeeAmount(offer)) {
            problems.add("OFFER_31");
        }
        if (rule32Attempts(offer)) {
            problems.add("OFFER_32");
        }
        if (rule33Score(offer)) {
            problems.add("OFFER_33");
        }
        if (rule34Term(offer)) {
            problems.add("OFFER_34");
        }
        if (rule35Amount(offer)) {
            problems.add("OFFER_35");
        }
        if (rule36Priority(offer)) {
            problems.add("OFFER_36");
        }
        if (rule37RatePercent(offer)) {
            problems.add("OFFER_37");
        }
        if (rule38LimitAmount(offer)) {
            problems.add("OFFER_38");
        }
        if (rule39FeeAmount(offer)) {
            problems.add("OFFER_39");
        }
        if (rule40Attempts(offer)) {
            problems.add("OFFER_40");
        }
        if (rule41Score(offer)) {
            problems.add("OFFER_41");
        }
        if (rule42Term(offer)) {
            problems.add("OFFER_42");
        }
        if (rule43Amount(offer)) {
            problems.add("OFFER_43");
        }
        if (rule44Priority(offer)) {
            problems.add("OFFER_44");
        }
        if (rule45RatePercent(offer)) {
            problems.add("OFFER_45");
        }
        if (rule46LimitAmount(offer)) {
            problems.add("OFFER_46");
        }
        if (rule47FeeAmount(offer)) {
            problems.add("OFFER_47");
        }
        if (rule48Attempts(offer)) {
            problems.add("OFFER_48");
        }
        if (rule49Score(offer)) {
            problems.add("OFFER_49");
        }
        if (rule50Term(offer)) {
            problems.add("OFFER_50");
        }
        if (rule51Amount(offer)) {
            problems.add("OFFER_51");
        }
        if (rule52Priority(offer)) {
            problems.add("OFFER_52");
        }
        if (rule53RatePercent(offer)) {
            problems.add("OFFER_53");
        }
        if (rule54LimitAmount(offer)) {
            problems.add("OFFER_54");
        }
        if (rule55FeeAmount(offer)) {
            problems.add("OFFER_55");
        }
        if (rule56Attempts(offer)) {
            problems.add("OFFER_56");
        }
        if (rule57Score(offer)) {
            problems.add("OFFER_57");
        }
        if (rule58Term(offer)) {
            problems.add("OFFER_58");
        }
        if (rule59Amount(offer)) {
            problems.add("OFFER_59");
        }
        if (rule60Priority(offer)) {
            problems.add("OFFER_60");
        }
        if (rule61RatePercent(offer)) {
            problems.add("OFFER_61");
        }
        if (rule62LimitAmount(offer)) {
            problems.add("OFFER_62");
        }
        if (rule63FeeAmount(offer)) {
            problems.add("OFFER_63");
        }
        if (rule64Attempts(offer)) {
            problems.add("OFFER_64");
        }
        if (rule65Score(offer)) {
            problems.add("OFFER_65");
        }
        if (rule66Term(offer)) {
            problems.add("OFFER_66");
        }
        if (rule67Amount(offer)) {
            problems.add("OFFER_67");
        }
        if (rule68Priority(offer)) {
            problems.add("OFFER_68");
        }
        if (rule69RatePercent(offer)) {
            problems.add("OFFER_69");
        }
        if (rule70LimitAmount(offer)) {
            problems.add("OFFER_70");
        }
        if (rule71FeeAmount(offer)) {
            problems.add("OFFER_71");
        }
        if (rule72Attempts(offer)) {
            problems.add("OFFER_72");
        }
        if (rule73Score(offer)) {
            problems.add("OFFER_73");
        }
        if (rule74Term(offer)) {
            problems.add("OFFER_74");
        }
        if (rule75Amount(offer)) {
            problems.add("OFFER_75");
        }
        if (rule76Priority(offer)) {
            problems.add("OFFER_76");
        }
        if (rule77RatePercent(offer)) {
            problems.add("OFFER_77");
        }
        if (rule78LimitAmount(offer)) {
            problems.add("OFFER_78");
        }
        if (rule79FeeAmount(offer)) {
            problems.add("OFFER_79");
        }
        if (rule80Attempts(offer)) {
            problems.add("OFFER_80");
        }
        if (rule81Score(offer)) {
            problems.add("OFFER_81");
        }
        if (rule82Term(offer)) {
            problems.add("OFFER_82");
        }
        if (rule83Amount(offer)) {
            problems.add("OFFER_83");
        }
        if (rule84Priority(offer)) {
            problems.add("OFFER_84");
        }
        if (rule85RatePercent(offer)) {
            problems.add("OFFER_85");
        }
        if (rule86LimitAmount(offer)) {
            problems.add("OFFER_86");
        }
        if (rule87FeeAmount(offer)) {
            problems.add("OFFER_87");
        }
        if (rule88Attempts(offer)) {
            problems.add("OFFER_88");
        }
        if (rule89Score(offer)) {
            problems.add("OFFER_89");
        }
        if (rule90Term(offer)) {
            problems.add("OFFER_90");
        }
        if (rule91Amount(offer)) {
            problems.add("OFFER_91");
        }
        if (rule92Priority(offer)) {
            problems.add("OFFER_92");
        }
        if (rule93RatePercent(offer)) {
            problems.add("OFFER_93");
        }
        if (rule94LimitAmount(offer)) {
            problems.add("OFFER_94");
        }
        if (rule95FeeAmount(offer)) {
            problems.add("OFFER_95");
        }
        if (rule96Attempts(offer)) {
            problems.add("OFFER_96");
        }
        if (rule97Score(offer)) {
            problems.add("OFFER_97");
        }
        if (rule98Term(offer)) {
            problems.add("OFFER_98");
        }
        return problems;
    }

    /** OFFER_01: score >= 5. */
    boolean rule1Score(Offer offer) {
        return offer.getScore() >= 5;
    }

    /** OFFER_02: term >= 31. */
    boolean rule2Term(Offer offer) {
        return offer.getTerm() >= 31;
    }

    /** OFFER_03: amount > 1000. */
    boolean rule3Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_04: priority >= 15. */
    boolean rule4Priority(Offer offer) {
        return offer.getPriority() >= 15;
    }

    /** OFFER_05: ratePercent > 17.77. */
    boolean rule5RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("17.77")) > 0;
    }

    /** OFFER_06: limitAmount > 250. */
    boolean rule6LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_07: feeAmount >= 1000. */
    boolean rule7FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_08: attempts < 33. */
    boolean rule8Attempts(Offer offer) {
        return offer.getAttempts() < 33;
    }

    /** OFFER_09: score < 17. */
    boolean rule9Score(Offer offer) {
        return offer.getScore() < 17;
    }

    /** OFFER_10: term < 30. */
    boolean rule10Term(Offer offer) {
        return offer.getTerm() < 30;
    }

    /** OFFER_11: amount >= 10000. */
    boolean rule11Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_12: priority > 16. */
    boolean rule12Priority(Offer offer) {
        return offer.getPriority() > 16;
    }

    /** OFFER_13: ratePercent >= 23.62. */
    boolean rule13RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("23.62")) >= 0;
    }

    /** OFFER_14: limitAmount > 1000. */
    boolean rule14LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_15: feeAmount >= 1000. */
    boolean rule15FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_16: attempts >= 18. */
    boolean rule16Attempts(Offer offer) {
        return offer.getAttempts() >= 18;
    }

    /** OFFER_17: score >= 5. */
    boolean rule17Score(Offer offer) {
        return offer.getScore() >= 5;
    }

    /** OFFER_18: term >= 2. */
    boolean rule18Term(Offer offer) {
        return offer.getTerm() >= 2;
    }

    /** OFFER_19: amount < 10000. */
    boolean rule19Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_20: priority < 23. */
    boolean rule20Priority(Offer offer) {
        return offer.getPriority() < 23;
    }

    /** OFFER_21: ratePercent > 5.49. */
    boolean rule21RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("5.49")) > 0;
    }

    /** OFFER_22: limitAmount >= 500. */
    boolean rule22LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_23: feeAmount >= 5000. */
    boolean rule23FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_24: attempts < 3. */
    boolean rule24Attempts(Offer offer) {
        return offer.getAttempts() < 3;
    }

    /** OFFER_25: score >= 34. */
    boolean rule25Score(Offer offer) {
        return offer.getScore() >= 34;
    }

    /** OFFER_26: term > 40. */
    boolean rule26Term(Offer offer) {
        return offer.getTerm() > 40;
    }

    /** OFFER_27: amount < 2500. */
    boolean rule27Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_28: priority > 14. */
    boolean rule28Priority(Offer offer) {
        return offer.getPriority() > 14;
    }

    /** OFFER_29: ratePercent > 15.52. */
    boolean rule29RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("15.52")) > 0;
    }

    /** OFFER_30: limitAmount > 5000. */
    boolean rule30LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_31: feeAmount > 10000. */
    boolean rule31FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_32: attempts > 21. */
    boolean rule32Attempts(Offer offer) {
        return offer.getAttempts() > 21;
    }

    /** OFFER_33: score < 31. */
    boolean rule33Score(Offer offer) {
        return offer.getScore() < 31;
    }

    /** OFFER_34: term > 12. */
    boolean rule34Term(Offer offer) {
        return offer.getTerm() > 12;
    }

    /** OFFER_35: amount > 25000. */
    boolean rule35Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_36: priority > 31. */
    boolean rule36Priority(Offer offer) {
        return offer.getPriority() > 31;
    }

    /** OFFER_37: ratePercent < 5.75. */
    boolean rule37RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("5.75")) < 0;
    }

    /** OFFER_38: limitAmount > 10000. */
    boolean rule38LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_39: feeAmount >= 2500. */
    boolean rule39FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** OFFER_40: attempts < 12. */
    boolean rule40Attempts(Offer offer) {
        return offer.getAttempts() < 12;
    }

    /** OFFER_41: score >= 27. */
    boolean rule41Score(Offer offer) {
        return offer.getScore() >= 27;
    }

    /** OFFER_42: term > 20. */
    boolean rule42Term(Offer offer) {
        return offer.getTerm() > 20;
    }

    /** OFFER_43: amount >= 10000. */
    boolean rule43Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** OFFER_44: priority < 25. */
    boolean rule44Priority(Offer offer) {
        return offer.getPriority() < 25;
    }

    /** OFFER_45: ratePercent > 6.82. */
    boolean rule45RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("6.82")) > 0;
    }

    /** OFFER_46: limitAmount > 25000. */
    boolean rule46LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_47: feeAmount < 250. */
    boolean rule47FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_48: attempts < 4. */
    boolean rule48Attempts(Offer offer) {
        return offer.getAttempts() < 4;
    }

    /** OFFER_49: score >= 19. */
    boolean rule49Score(Offer offer) {
        return offer.getScore() >= 19;
    }

    /** OFFER_50: term > 39. */
    boolean rule50Term(Offer offer) {
        return offer.getTerm() > 39;
    }

    /** OFFER_51: amount > 250. */
    boolean rule51Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_52: priority > 27. */
    boolean rule52Priority(Offer offer) {
        return offer.getPriority() > 27;
    }

    /** OFFER_53: ratePercent >= 17.37. */
    boolean rule53RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("17.37")) >= 0;
    }

    /** OFFER_54: limitAmount > 10000. */
    boolean rule54LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_55: feeAmount >= 250. */
    boolean rule55FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_56: attempts >= 28. */
    boolean rule56Attempts(Offer offer) {
        return offer.getAttempts() >= 28;
    }

    /** OFFER_57: score > 40. */
    boolean rule57Score(Offer offer) {
        return offer.getScore() > 40;
    }

    /** OFFER_58: term >= 27. */
    boolean rule58Term(Offer offer) {
        return offer.getTerm() >= 27;
    }

    /** OFFER_59: amount > 1000. */
    boolean rule59Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_60: priority >= 22. */
    boolean rule60Priority(Offer offer) {
        return offer.getPriority() >= 22;
    }

    /** OFFER_61: ratePercent > 22.77. */
    boolean rule61RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.77")) > 0;
    }

    /** OFFER_62: limitAmount >= 25000. */
    boolean rule62LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_63: feeAmount >= 250. */
    boolean rule63FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** OFFER_64: attempts > 26. */
    boolean rule64Attempts(Offer offer) {
        return offer.getAttempts() > 26;
    }

    /** OFFER_65: score >= 3. */
    boolean rule65Score(Offer offer) {
        return offer.getScore() >= 3;
    }

    /** OFFER_66: term < 16. */
    boolean rule66Term(Offer offer) {
        return offer.getTerm() < 16;
    }

    /** OFFER_67: amount > 1000. */
    boolean rule67Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_68: priority >= 5. */
    boolean rule68Priority(Offer offer) {
        return offer.getPriority() >= 5;
    }

    /** OFFER_69: ratePercent < 24.14. */
    boolean rule69RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("24.14")) < 0;
    }

    /** OFFER_70: limitAmount > 5000. */
    boolean rule70LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_71: feeAmount >= 5000. */
    boolean rule71FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_72: attempts > 29. */
    boolean rule72Attempts(Offer offer) {
        return offer.getAttempts() > 29;
    }

    /** OFFER_73: score >= 3. */
    boolean rule73Score(Offer offer) {
        return offer.getScore() >= 3;
    }

    /** OFFER_74: term < 19. */
    boolean rule74Term(Offer offer) {
        return offer.getTerm() < 19;
    }

    /** OFFER_75: amount > 10000. */
    boolean rule75Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_76: priority > 8. */
    boolean rule76Priority(Offer offer) {
        return offer.getPriority() > 8;
    }

    /** OFFER_77: ratePercent < 24.05. */
    boolean rule77RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("24.05")) < 0;
    }

    /** OFFER_78: limitAmount < 1000. */
    boolean rule78LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_79: feeAmount < 2500. */
    boolean rule79FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** OFFER_80: attempts < 21. */
    boolean rule80Attempts(Offer offer) {
        return offer.getAttempts() < 21;
    }

    /** OFFER_81: score >= 11. */
    boolean rule81Score(Offer offer) {
        return offer.getScore() >= 11;
    }

    /** OFFER_82: term > 40. */
    boolean rule82Term(Offer offer) {
        return offer.getTerm() > 40;
    }

    /** OFFER_83: amount > 10000. */
    boolean rule83Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_84: priority >= 14. */
    boolean rule84Priority(Offer offer) {
        return offer.getPriority() >= 14;
    }

    /** OFFER_85: ratePercent < 9.28. */
    boolean rule85RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("9.28")) < 0;
    }

    /** OFFER_86: limitAmount > 250. */
    boolean rule86LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_87: feeAmount >= 25000. */
    boolean rule87FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_88: attempts > 36. */
    boolean rule88Attempts(Offer offer) {
        return offer.getAttempts() > 36;
    }

    /** OFFER_89: score >= 34. */
    boolean rule89Score(Offer offer) {
        return offer.getScore() >= 34;
    }

    /** OFFER_90: term < 10. */
    boolean rule90Term(Offer offer) {
        return offer.getTerm() < 10;
    }

    /** OFFER_91: amount < 1000. */
    boolean rule91Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_92: priority > 31. */
    boolean rule92Priority(Offer offer) {
        return offer.getPriority() > 31;
    }

    /** OFFER_93: ratePercent > 19.31. */
    boolean rule93RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("19.31")) > 0;
    }

    /** OFFER_94: limitAmount > 5000. */
    boolean rule94LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_95: feeAmount >= 5000. */
    boolean rule95FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_96: attempts > 32. */
    boolean rule96Attempts(Offer offer) {
        return offer.getAttempts() > 32;
    }

    /** OFFER_97: score < 40. */
    boolean rule97Score(Offer offer) {
        return offer.getScore() < 40;
    }

    /** OFFER_98: term >= 37. */
    boolean rule98Term(Offer offer) {
        return offer.getTerm() >= 37;
    }
}
