package com.ovenstead.rewards.sync.service;

import com.ovenstead.rewards.sync.domain.Offer;
import com.ovenstead.rewards.sync.repository.OfferRepository;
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
        if (rule2RatePercent(offer)) {
            problems.add("OFFER_02");
        }
        if (rule3Attempts(offer)) {
            problems.add("OFFER_03");
        }
        if (rule4FeeAmount(offer)) {
            problems.add("OFFER_04");
        }
        if (rule5Term(offer)) {
            problems.add("OFFER_05");
        }
        if (rule6Amount(offer)) {
            problems.add("OFFER_06");
        }
        if (rule7Priority(offer)) {
            problems.add("OFFER_07");
        }
        if (rule8Score(offer)) {
            problems.add("OFFER_08");
        }
        if (rule9LimitAmount(offer)) {
            problems.add("OFFER_09");
        }
        if (rule10RatePercent(offer)) {
            problems.add("OFFER_10");
        }
        if (rule11Attempts(offer)) {
            problems.add("OFFER_11");
        }
        if (rule12FeeAmount(offer)) {
            problems.add("OFFER_12");
        }
        if (rule13Term(offer)) {
            problems.add("OFFER_13");
        }
        if (rule14Amount(offer)) {
            problems.add("OFFER_14");
        }
        if (rule15Priority(offer)) {
            problems.add("OFFER_15");
        }
        if (rule16Score(offer)) {
            problems.add("OFFER_16");
        }
        if (rule17LimitAmount(offer)) {
            problems.add("OFFER_17");
        }
        if (rule18RatePercent(offer)) {
            problems.add("OFFER_18");
        }
        if (rule19Attempts(offer)) {
            problems.add("OFFER_19");
        }
        if (rule20FeeAmount(offer)) {
            problems.add("OFFER_20");
        }
        if (rule21Term(offer)) {
            problems.add("OFFER_21");
        }
        if (rule22Amount(offer)) {
            problems.add("OFFER_22");
        }
        if (rule23Priority(offer)) {
            problems.add("OFFER_23");
        }
        if (rule24Score(offer)) {
            problems.add("OFFER_24");
        }
        if (rule25LimitAmount(offer)) {
            problems.add("OFFER_25");
        }
        if (rule26RatePercent(offer)) {
            problems.add("OFFER_26");
        }
        if (rule27Attempts(offer)) {
            problems.add("OFFER_27");
        }
        if (rule28FeeAmount(offer)) {
            problems.add("OFFER_28");
        }
        if (rule29Term(offer)) {
            problems.add("OFFER_29");
        }
        if (rule30Amount(offer)) {
            problems.add("OFFER_30");
        }
        if (rule31Priority(offer)) {
            problems.add("OFFER_31");
        }
        if (rule32Score(offer)) {
            problems.add("OFFER_32");
        }
        if (rule33LimitAmount(offer)) {
            problems.add("OFFER_33");
        }
        if (rule34RatePercent(offer)) {
            problems.add("OFFER_34");
        }
        if (rule35Attempts(offer)) {
            problems.add("OFFER_35");
        }
        if (rule36FeeAmount(offer)) {
            problems.add("OFFER_36");
        }
        if (rule37Term(offer)) {
            problems.add("OFFER_37");
        }
        if (rule38Amount(offer)) {
            problems.add("OFFER_38");
        }
        if (rule39Priority(offer)) {
            problems.add("OFFER_39");
        }
        if (rule40Score(offer)) {
            problems.add("OFFER_40");
        }
        if (rule41LimitAmount(offer)) {
            problems.add("OFFER_41");
        }
        if (rule42RatePercent(offer)) {
            problems.add("OFFER_42");
        }
        if (rule43Attempts(offer)) {
            problems.add("OFFER_43");
        }
        if (rule44FeeAmount(offer)) {
            problems.add("OFFER_44");
        }
        if (rule45Term(offer)) {
            problems.add("OFFER_45");
        }
        if (rule46Amount(offer)) {
            problems.add("OFFER_46");
        }
        if (rule47Priority(offer)) {
            problems.add("OFFER_47");
        }
        if (rule48Score(offer)) {
            problems.add("OFFER_48");
        }
        if (rule49LimitAmount(offer)) {
            problems.add("OFFER_49");
        }
        if (rule50RatePercent(offer)) {
            problems.add("OFFER_50");
        }
        if (rule51Attempts(offer)) {
            problems.add("OFFER_51");
        }
        if (rule52FeeAmount(offer)) {
            problems.add("OFFER_52");
        }
        if (rule53Term(offer)) {
            problems.add("OFFER_53");
        }
        if (rule54Amount(offer)) {
            problems.add("OFFER_54");
        }
        if (rule55Priority(offer)) {
            problems.add("OFFER_55");
        }
        if (rule56Score(offer)) {
            problems.add("OFFER_56");
        }
        if (rule57LimitAmount(offer)) {
            problems.add("OFFER_57");
        }
        if (rule58RatePercent(offer)) {
            problems.add("OFFER_58");
        }
        if (rule59Attempts(offer)) {
            problems.add("OFFER_59");
        }
        if (rule60FeeAmount(offer)) {
            problems.add("OFFER_60");
        }
        if (rule61Term(offer)) {
            problems.add("OFFER_61");
        }
        if (rule62Amount(offer)) {
            problems.add("OFFER_62");
        }
        if (rule63Priority(offer)) {
            problems.add("OFFER_63");
        }
        if (rule64Score(offer)) {
            problems.add("OFFER_64");
        }
        if (rule65LimitAmount(offer)) {
            problems.add("OFFER_65");
        }
        if (rule66RatePercent(offer)) {
            problems.add("OFFER_66");
        }
        if (rule67Attempts(offer)) {
            problems.add("OFFER_67");
        }
        if (rule68FeeAmount(offer)) {
            problems.add("OFFER_68");
        }
        if (rule69Term(offer)) {
            problems.add("OFFER_69");
        }
        if (rule70Amount(offer)) {
            problems.add("OFFER_70");
        }
        if (rule71Priority(offer)) {
            problems.add("OFFER_71");
        }
        if (rule72Score(offer)) {
            problems.add("OFFER_72");
        }
        if (rule73LimitAmount(offer)) {
            problems.add("OFFER_73");
        }
        if (rule74RatePercent(offer)) {
            problems.add("OFFER_74");
        }
        if (rule75Attempts(offer)) {
            problems.add("OFFER_75");
        }
        if (rule76FeeAmount(offer)) {
            problems.add("OFFER_76");
        }
        if (rule77Term(offer)) {
            problems.add("OFFER_77");
        }
        if (rule78Amount(offer)) {
            problems.add("OFFER_78");
        }
        if (rule79Priority(offer)) {
            problems.add("OFFER_79");
        }
        if (rule80Score(offer)) {
            problems.add("OFFER_80");
        }
        if (rule81LimitAmount(offer)) {
            problems.add("OFFER_81");
        }
        if (rule82RatePercent(offer)) {
            problems.add("OFFER_82");
        }
        if (rule83Attempts(offer)) {
            problems.add("OFFER_83");
        }
        if (rule84FeeAmount(offer)) {
            problems.add("OFFER_84");
        }
        if (rule85Term(offer)) {
            problems.add("OFFER_85");
        }
        if (rule86Amount(offer)) {
            problems.add("OFFER_86");
        }
        if (rule87Priority(offer)) {
            problems.add("OFFER_87");
        }
        if (rule88Score(offer)) {
            problems.add("OFFER_88");
        }
        if (rule89LimitAmount(offer)) {
            problems.add("OFFER_89");
        }
        if (rule90RatePercent(offer)) {
            problems.add("OFFER_90");
        }
        if (rule91Attempts(offer)) {
            problems.add("OFFER_91");
        }
        if (rule92FeeAmount(offer)) {
            problems.add("OFFER_92");
        }
        if (rule93Term(offer)) {
            problems.add("OFFER_93");
        }
        if (rule94Amount(offer)) {
            problems.add("OFFER_94");
        }
        if (rule95Priority(offer)) {
            problems.add("OFFER_95");
        }
        if (rule96Score(offer)) {
            problems.add("OFFER_96");
        }
        if (rule97LimitAmount(offer)) {
            problems.add("OFFER_97");
        }
        if (rule98RatePercent(offer)) {
            problems.add("OFFER_98");
        }
        return problems;
    }

    /** OFFER_01: limitAmount < 500. */
    boolean rule1LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_02: ratePercent >= 27.54. */
    boolean rule2RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("27.54")) >= 0;
    }

    /** OFFER_03: attempts > 11. */
    boolean rule3Attempts(Offer offer) {
        return offer.getAttempts() > 11;
    }

    /** OFFER_04: feeAmount < 10000. */
    boolean rule4FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_05: term > 9. */
    boolean rule5Term(Offer offer) {
        return offer.getTerm() > 9;
    }

    /** OFFER_06: amount > 5000. */
    boolean rule6Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_07: priority > 38. */
    boolean rule7Priority(Offer offer) {
        return offer.getPriority() > 38;
    }

    /** OFFER_08: score > 33. */
    boolean rule8Score(Offer offer) {
        return offer.getScore() > 33;
    }

    /** OFFER_09: limitAmount < 25000. */
    boolean rule9LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_10: ratePercent > 21.4. */
    boolean rule10RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("21.4")) > 0;
    }

    /** OFFER_11: attempts >= 19. */
    boolean rule11Attempts(Offer offer) {
        return offer.getAttempts() >= 19;
    }

    /** OFFER_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_13: term < 35. */
    boolean rule13Term(Offer offer) {
        return offer.getTerm() < 35;
    }

    /** OFFER_14: amount >= 500. */
    boolean rule14Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_15: priority > 7. */
    boolean rule15Priority(Offer offer) {
        return offer.getPriority() > 7;
    }

    /** OFFER_16: score >= 28. */
    boolean rule16Score(Offer offer) {
        return offer.getScore() >= 28;
    }

    /** OFFER_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** OFFER_18: ratePercent < 22.17. */
    boolean rule18RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.17")) < 0;
    }

    /** OFFER_19: attempts >= 3. */
    boolean rule19Attempts(Offer offer) {
        return offer.getAttempts() >= 3;
    }

    /** OFFER_20: feeAmount > 250. */
    boolean rule20FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_21: term >= 13. */
    boolean rule21Term(Offer offer) {
        return offer.getTerm() >= 13;
    }

    /** OFFER_22: amount < 10000. */
    boolean rule22Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_23: priority > 28. */
    boolean rule23Priority(Offer offer) {
        return offer.getPriority() > 28;
    }

    /** OFFER_24: score < 22. */
    boolean rule24Score(Offer offer) {
        return offer.getScore() < 22;
    }

    /** OFFER_25: limitAmount >= 500. */
    boolean rule25LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_26: ratePercent < 22.36. */
    boolean rule26RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("22.36")) < 0;
    }

    /** OFFER_27: attempts >= 20. */
    boolean rule27Attempts(Offer offer) {
        return offer.getAttempts() >= 20;
    }

    /** OFFER_28: feeAmount > 25000. */
    boolean rule28FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_29: term > 8. */
    boolean rule29Term(Offer offer) {
        return offer.getTerm() > 8;
    }

    /** OFFER_30: amount < 250. */
    boolean rule30Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_31: priority > 33. */
    boolean rule31Priority(Offer offer) {
        return offer.getPriority() > 33;
    }

    /** OFFER_32: score > 25. */
    boolean rule32Score(Offer offer) {
        return offer.getScore() > 25;
    }

    /** OFFER_33: limitAmount > 250. */
    boolean rule33LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** OFFER_34: ratePercent < 23.93. */
    boolean rule34RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("23.93")) < 0;
    }

    /** OFFER_35: attempts >= 34. */
    boolean rule35Attempts(Offer offer) {
        return offer.getAttempts() >= 34;
    }

    /** OFFER_36: feeAmount > 5000. */
    boolean rule36FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_37: term > 12. */
    boolean rule37Term(Offer offer) {
        return offer.getTerm() > 12;
    }

    /** OFFER_38: amount > 5000. */
    boolean rule38Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_39: priority >= 21. */
    boolean rule39Priority(Offer offer) {
        return offer.getPriority() >= 21;
    }

    /** OFFER_40: score >= 9. */
    boolean rule40Score(Offer offer) {
        return offer.getScore() >= 9;
    }

    /** OFFER_41: limitAmount < 5000. */
    boolean rule41LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** OFFER_42: ratePercent < 29.21. */
    boolean rule42RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("29.21")) < 0;
    }

    /** OFFER_43: attempts > 40. */
    boolean rule43Attempts(Offer offer) {
        return offer.getAttempts() > 40;
    }

    /** OFFER_44: feeAmount >= 1000. */
    boolean rule44FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_45: term < 22. */
    boolean rule45Term(Offer offer) {
        return offer.getTerm() < 22;
    }

    /** OFFER_46: amount > 5000. */
    boolean rule46Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** OFFER_47: priority > 12. */
    boolean rule47Priority(Offer offer) {
        return offer.getPriority() > 12;
    }

    /** OFFER_48: score >= 15. */
    boolean rule48Score(Offer offer) {
        return offer.getScore() >= 15;
    }

    /** OFFER_49: limitAmount >= 500. */
    boolean rule49LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_50: ratePercent >= 3.04. */
    boolean rule50RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("3.04")) >= 0;
    }

    /** OFFER_51: attempts >= 11. */
    boolean rule51Attempts(Offer offer) {
        return offer.getAttempts() >= 11;
    }

    /** OFFER_52: feeAmount > 1000. */
    boolean rule52FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** OFFER_53: term < 30. */
    boolean rule53Term(Offer offer) {
        return offer.getTerm() < 30;
    }

    /** OFFER_54: amount < 250. */
    boolean rule54Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_55: priority < 29. */
    boolean rule55Priority(Offer offer) {
        return offer.getPriority() < 29;
    }

    /** OFFER_56: score >= 32. */
    boolean rule56Score(Offer offer) {
        return offer.getScore() >= 32;
    }

    /** OFFER_57: limitAmount < 5000. */
    boolean rule57LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** OFFER_58: ratePercent < 29.11. */
    boolean rule58RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("29.11")) < 0;
    }

    /** OFFER_59: attempts >= 11. */
    boolean rule59Attempts(Offer offer) {
        return offer.getAttempts() >= 11;
    }

    /** OFFER_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_61: term >= 2. */
    boolean rule61Term(Offer offer) {
        return offer.getTerm() >= 2;
    }

    /** OFFER_62: amount < 5000. */
    boolean rule62Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** OFFER_63: priority > 25. */
    boolean rule63Priority(Offer offer) {
        return offer.getPriority() > 25;
    }

    /** OFFER_64: score >= 2. */
    boolean rule64Score(Offer offer) {
        return offer.getScore() >= 2;
    }

    /** OFFER_65: limitAmount < 10000. */
    boolean rule65LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** OFFER_66: ratePercent < 24.74. */
    boolean rule66RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("24.74")) < 0;
    }

    /** OFFER_67: attempts < 18. */
    boolean rule67Attempts(Offer offer) {
        return offer.getAttempts() < 18;
    }

    /** OFFER_68: feeAmount >= 25000. */
    boolean rule68FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** OFFER_69: term >= 12. */
    boolean rule69Term(Offer offer) {
        return offer.getTerm() >= 12;
    }

    /** OFFER_70: amount >= 1000. */
    boolean rule70Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_71: priority >= 25. */
    boolean rule71Priority(Offer offer) {
        return offer.getPriority() >= 25;
    }

    /** OFFER_72: score > 39. */
    boolean rule72Score(Offer offer) {
        return offer.getScore() > 39;
    }

    /** OFFER_73: limitAmount > 25000. */
    boolean rule73LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** OFFER_74: ratePercent < 5.17. */
    boolean rule74RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("5.17")) < 0;
    }

    /** OFFER_75: attempts >= 23. */
    boolean rule75Attempts(Offer offer) {
        return offer.getAttempts() >= 23;
    }

    /** OFFER_76: feeAmount >= 1000. */
    boolean rule76FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** OFFER_77: term >= 12. */
    boolean rule77Term(Offer offer) {
        return offer.getTerm() >= 12;
    }

    /** OFFER_78: amount < 1000. */
    boolean rule78Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_79: priority < 14. */
    boolean rule79Priority(Offer offer) {
        return offer.getPriority() < 14;
    }

    /** OFFER_80: score < 26. */
    boolean rule80Score(Offer offer) {
        return offer.getScore() < 26;
    }

    /** OFFER_81: limitAmount < 250. */
    boolean rule81LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** OFFER_82: ratePercent >= 1.47. */
    boolean rule82RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("1.47")) >= 0;
    }

    /** OFFER_83: attempts > 17. */
    boolean rule83Attempts(Offer offer) {
        return offer.getAttempts() > 17;
    }

    /** OFFER_84: feeAmount < 1000. */
    boolean rule84FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** OFFER_85: term >= 26. */
    boolean rule85Term(Offer offer) {
        return offer.getTerm() >= 26;
    }

    /** OFFER_86: amount < 500. */
    boolean rule86Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** OFFER_87: priority >= 12. */
    boolean rule87Priority(Offer offer) {
        return offer.getPriority() >= 12;
    }

    /** OFFER_88: score < 27. */
    boolean rule88Score(Offer offer) {
        return offer.getScore() < 27;
    }

    /** OFFER_89: limitAmount < 25000. */
    boolean rule89LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** OFFER_90: ratePercent > 8.12. */
    boolean rule90RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("8.12")) > 0;
    }

    /** OFFER_91: attempts >= 12. */
    boolean rule91Attempts(Offer offer) {
        return offer.getAttempts() >= 12;
    }

    /** OFFER_92: feeAmount >= 500. */
    boolean rule92FeeAmount(Offer offer) {
        return offer.getFeeAmount() != null && offer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** OFFER_93: term > 5. */
    boolean rule93Term(Offer offer) {
        return offer.getTerm() > 5;
    }

    /** OFFER_94: amount > 2500. */
    boolean rule94Amount(Offer offer) {
        return offer.getAmount() != null && offer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** OFFER_95: priority > 26. */
    boolean rule95Priority(Offer offer) {
        return offer.getPriority() > 26;
    }

    /** OFFER_96: score < 28. */
    boolean rule96Score(Offer offer) {
        return offer.getScore() < 28;
    }

    /** OFFER_97: limitAmount > 10000. */
    boolean rule97LimitAmount(Offer offer) {
        return offer.getLimitAmount() != null && offer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** OFFER_98: ratePercent > 10.66. */
    boolean rule98RatePercent(Offer offer) {
        return offer.getRatePercent() != null && offer.getRatePercent().compareTo(new BigDecimal("10.66")) > 0;
    }
}
