package com.ovenstead.cards.ops.service;

import com.ovenstead.cards.ops.domain.CardLimit;
import com.ovenstead.cards.ops.repository.CardLimitRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CardLimit. Thresholds agreed with the cards product owner. */
public class CardLimitService {

    private final CardLimitRepository repository;

    public CardLimitService(CardLimitRepository repository) {
        this.repository = repository;
    }

    public CardLimit create(CardLimit cardLimit) {
        List<String> problems = validate(cardLimit);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cardLimit);
    }

    public List<String> validate(CardLimit cardLimit) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2Term(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3LimitAmount(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4Priority(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5Amount(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6FeeAmount(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7Attempts(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8Score(cardLimit)) {
            problems.add("CARD_L_08");
        }
        if (rule9RatePercent(cardLimit)) {
            problems.add("CARD_L_09");
        }
        if (rule10Term(cardLimit)) {
            problems.add("CARD_L_10");
        }
        if (rule11LimitAmount(cardLimit)) {
            problems.add("CARD_L_11");
        }
        if (rule12Priority(cardLimit)) {
            problems.add("CARD_L_12");
        }
        if (rule13Amount(cardLimit)) {
            problems.add("CARD_L_13");
        }
        if (rule14FeeAmount(cardLimit)) {
            problems.add("CARD_L_14");
        }
        if (rule15Attempts(cardLimit)) {
            problems.add("CARD_L_15");
        }
        if (rule16Score(cardLimit)) {
            problems.add("CARD_L_16");
        }
        if (rule17RatePercent(cardLimit)) {
            problems.add("CARD_L_17");
        }
        if (rule18Term(cardLimit)) {
            problems.add("CARD_L_18");
        }
        if (rule19LimitAmount(cardLimit)) {
            problems.add("CARD_L_19");
        }
        if (rule20Priority(cardLimit)) {
            problems.add("CARD_L_20");
        }
        if (rule21Amount(cardLimit)) {
            problems.add("CARD_L_21");
        }
        if (rule22FeeAmount(cardLimit)) {
            problems.add("CARD_L_22");
        }
        if (rule23Attempts(cardLimit)) {
            problems.add("CARD_L_23");
        }
        if (rule24Score(cardLimit)) {
            problems.add("CARD_L_24");
        }
        if (rule25RatePercent(cardLimit)) {
            problems.add("CARD_L_25");
        }
        if (rule26Term(cardLimit)) {
            problems.add("CARD_L_26");
        }
        if (rule27LimitAmount(cardLimit)) {
            problems.add("CARD_L_27");
        }
        if (rule28Priority(cardLimit)) {
            problems.add("CARD_L_28");
        }
        if (rule29Amount(cardLimit)) {
            problems.add("CARD_L_29");
        }
        if (rule30FeeAmount(cardLimit)) {
            problems.add("CARD_L_30");
        }
        if (rule31Attempts(cardLimit)) {
            problems.add("CARD_L_31");
        }
        if (rule32Score(cardLimit)) {
            problems.add("CARD_L_32");
        }
        if (rule33RatePercent(cardLimit)) {
            problems.add("CARD_L_33");
        }
        if (rule34Term(cardLimit)) {
            problems.add("CARD_L_34");
        }
        if (rule35LimitAmount(cardLimit)) {
            problems.add("CARD_L_35");
        }
        if (rule36Priority(cardLimit)) {
            problems.add("CARD_L_36");
        }
        if (rule37Amount(cardLimit)) {
            problems.add("CARD_L_37");
        }
        if (rule38FeeAmount(cardLimit)) {
            problems.add("CARD_L_38");
        }
        if (rule39Attempts(cardLimit)) {
            problems.add("CARD_L_39");
        }
        if (rule40Score(cardLimit)) {
            problems.add("CARD_L_40");
        }
        if (rule41RatePercent(cardLimit)) {
            problems.add("CARD_L_41");
        }
        if (rule42Term(cardLimit)) {
            problems.add("CARD_L_42");
        }
        if (rule43LimitAmount(cardLimit)) {
            problems.add("CARD_L_43");
        }
        if (rule44Priority(cardLimit)) {
            problems.add("CARD_L_44");
        }
        if (rule45Amount(cardLimit)) {
            problems.add("CARD_L_45");
        }
        if (rule46FeeAmount(cardLimit)) {
            problems.add("CARD_L_46");
        }
        if (rule47Attempts(cardLimit)) {
            problems.add("CARD_L_47");
        }
        if (rule48Score(cardLimit)) {
            problems.add("CARD_L_48");
        }
        if (rule49RatePercent(cardLimit)) {
            problems.add("CARD_L_49");
        }
        if (rule50Term(cardLimit)) {
            problems.add("CARD_L_50");
        }
        if (rule51LimitAmount(cardLimit)) {
            problems.add("CARD_L_51");
        }
        if (rule52Priority(cardLimit)) {
            problems.add("CARD_L_52");
        }
        if (rule53Amount(cardLimit)) {
            problems.add("CARD_L_53");
        }
        if (rule54FeeAmount(cardLimit)) {
            problems.add("CARD_L_54");
        }
        if (rule55Attempts(cardLimit)) {
            problems.add("CARD_L_55");
        }
        if (rule56Score(cardLimit)) {
            problems.add("CARD_L_56");
        }
        if (rule57RatePercent(cardLimit)) {
            problems.add("CARD_L_57");
        }
        if (rule58Term(cardLimit)) {
            problems.add("CARD_L_58");
        }
        if (rule59LimitAmount(cardLimit)) {
            problems.add("CARD_L_59");
        }
        if (rule60Priority(cardLimit)) {
            problems.add("CARD_L_60");
        }
        if (rule61Amount(cardLimit)) {
            problems.add("CARD_L_61");
        }
        if (rule62FeeAmount(cardLimit)) {
            problems.add("CARD_L_62");
        }
        if (rule63Attempts(cardLimit)) {
            problems.add("CARD_L_63");
        }
        if (rule64Score(cardLimit)) {
            problems.add("CARD_L_64");
        }
        if (rule65RatePercent(cardLimit)) {
            problems.add("CARD_L_65");
        }
        if (rule66Term(cardLimit)) {
            problems.add("CARD_L_66");
        }
        if (rule67LimitAmount(cardLimit)) {
            problems.add("CARD_L_67");
        }
        if (rule68Priority(cardLimit)) {
            problems.add("CARD_L_68");
        }
        if (rule69Amount(cardLimit)) {
            problems.add("CARD_L_69");
        }
        if (rule70FeeAmount(cardLimit)) {
            problems.add("CARD_L_70");
        }
        if (rule71Attempts(cardLimit)) {
            problems.add("CARD_L_71");
        }
        if (rule72Score(cardLimit)) {
            problems.add("CARD_L_72");
        }
        if (rule73RatePercent(cardLimit)) {
            problems.add("CARD_L_73");
        }
        if (rule74Term(cardLimit)) {
            problems.add("CARD_L_74");
        }
        if (rule75LimitAmount(cardLimit)) {
            problems.add("CARD_L_75");
        }
        if (rule76Priority(cardLimit)) {
            problems.add("CARD_L_76");
        }
        if (rule77Amount(cardLimit)) {
            problems.add("CARD_L_77");
        }
        if (rule78FeeAmount(cardLimit)) {
            problems.add("CARD_L_78");
        }
        if (rule79Attempts(cardLimit)) {
            problems.add("CARD_L_79");
        }
        if (rule80Score(cardLimit)) {
            problems.add("CARD_L_80");
        }
        if (rule81RatePercent(cardLimit)) {
            problems.add("CARD_L_81");
        }
        if (rule82Term(cardLimit)) {
            problems.add("CARD_L_82");
        }
        if (rule83LimitAmount(cardLimit)) {
            problems.add("CARD_L_83");
        }
        if (rule84Priority(cardLimit)) {
            problems.add("CARD_L_84");
        }
        if (rule85Amount(cardLimit)) {
            problems.add("CARD_L_85");
        }
        if (rule86FeeAmount(cardLimit)) {
            problems.add("CARD_L_86");
        }
        if (rule87Attempts(cardLimit)) {
            problems.add("CARD_L_87");
        }
        if (rule88Score(cardLimit)) {
            problems.add("CARD_L_88");
        }
        if (rule89RatePercent(cardLimit)) {
            problems.add("CARD_L_89");
        }
        if (rule90Term(cardLimit)) {
            problems.add("CARD_L_90");
        }
        if (rule91LimitAmount(cardLimit)) {
            problems.add("CARD_L_91");
        }
        if (rule92Priority(cardLimit)) {
            problems.add("CARD_L_92");
        }
        if (rule93Amount(cardLimit)) {
            problems.add("CARD_L_93");
        }
        if (rule94FeeAmount(cardLimit)) {
            problems.add("CARD_L_94");
        }
        if (rule95Attempts(cardLimit)) {
            problems.add("CARD_L_95");
        }
        if (rule96Score(cardLimit)) {
            problems.add("CARD_L_96");
        }
        if (rule97RatePercent(cardLimit)) {
            problems.add("CARD_L_97");
        }
        if (rule98Term(cardLimit)) {
            problems.add("CARD_L_98");
        }
        return problems;
    }

    /** CARD_L_01: ratePercent >= 23.39. */
    boolean rule1RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("23.39")) >= 0;
    }

    /** CARD_L_02: term >= 39. */
    boolean rule2Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 39;
    }

    /** CARD_L_03: limitAmount > 25000. */
    boolean rule3LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_04: priority > 16. */
    boolean rule4Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 16;
    }

    /** CARD_L_05: amount > 10000. */
    boolean rule5Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_06: feeAmount > 2500. */
    boolean rule6FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_07: attempts < 23. */
    boolean rule7Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 23;
    }

    /** CARD_L_08: score < 37. */
    boolean rule8Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 37;
    }

    /** CARD_L_09: ratePercent < 13.35. */
    boolean rule9RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("13.35")) < 0;
    }

    /** CARD_L_10: term < 27. */
    boolean rule10Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 27;
    }

    /** CARD_L_11: limitAmount < 25000. */
    boolean rule11LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_12: priority >= 30. */
    boolean rule12Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 30;
    }

    /** CARD_L_13: amount < 10000. */
    boolean rule13Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_14: feeAmount < 2500. */
    boolean rule14FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_15: attempts < 29. */
    boolean rule15Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 29;
    }

    /** CARD_L_16: score < 13. */
    boolean rule16Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 13;
    }

    /** CARD_L_17: ratePercent < 26.71. */
    boolean rule17RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("26.71")) < 0;
    }

    /** CARD_L_18: term < 10. */
    boolean rule18Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 10;
    }

    /** CARD_L_19: limitAmount > 1000. */
    boolean rule19LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_20: priority > 38. */
    boolean rule20Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 38;
    }

    /** CARD_L_21: amount < 1000. */
    boolean rule21Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_22: feeAmount > 1000. */
    boolean rule22FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_23: attempts >= 36. */
    boolean rule23Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 36;
    }

    /** CARD_L_24: score >= 27. */
    boolean rule24Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 27;
    }

    /** CARD_L_25: ratePercent > 22.5. */
    boolean rule25RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("22.5")) > 0;
    }

    /** CARD_L_26: term >= 30. */
    boolean rule26Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 30;
    }

    /** CARD_L_27: limitAmount < 1000. */
    boolean rule27LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_28: priority >= 26. */
    boolean rule28Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 26;
    }

    /** CARD_L_29: amount > 250. */
    boolean rule29Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_30: feeAmount > 25000. */
    boolean rule30FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_31: attempts < 11. */
    boolean rule31Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 11;
    }

    /** CARD_L_32: score < 27. */
    boolean rule32Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 27;
    }

    /** CARD_L_33: ratePercent > 27.82. */
    boolean rule33RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("27.82")) > 0;
    }

    /** CARD_L_34: term < 30. */
    boolean rule34Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 30;
    }

    /** CARD_L_35: limitAmount >= 250. */
    boolean rule35LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_36: priority < 40. */
    boolean rule36Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 40;
    }

    /** CARD_L_37: amount < 2500. */
    boolean rule37Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_38: feeAmount >= 5000. */
    boolean rule38FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_39: attempts >= 28. */
    boolean rule39Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 28;
    }

    /** CARD_L_40: score < 14. */
    boolean rule40Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 14;
    }

    /** CARD_L_41: ratePercent >= 5.49. */
    boolean rule41RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("5.49")) >= 0;
    }

    /** CARD_L_42: term < 24. */
    boolean rule42Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 24;
    }

    /** CARD_L_43: limitAmount < 2500. */
    boolean rule43LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_44: priority >= 19. */
    boolean rule44Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 19;
    }

    /** CARD_L_45: amount > 10000. */
    boolean rule45Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_46: feeAmount < 25000. */
    boolean rule46FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_47: attempts >= 4. */
    boolean rule47Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 4;
    }

    /** CARD_L_48: score < 6. */
    boolean rule48Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 6;
    }

    /** CARD_L_49: ratePercent >= 27.99. */
    boolean rule49RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("27.99")) >= 0;
    }

    /** CARD_L_50: term > 23. */
    boolean rule50Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 23;
    }

    /** CARD_L_51: limitAmount >= 250. */
    boolean rule51LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_52: priority < 19. */
    boolean rule52Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 19;
    }

    /** CARD_L_53: amount > 10000. */
    boolean rule53Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_54: feeAmount >= 1000. */
    boolean rule54FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_55: attempts > 23. */
    boolean rule55Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 23;
    }

    /** CARD_L_56: score >= 8. */
    boolean rule56Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 8;
    }

    /** CARD_L_57: ratePercent > 19.46. */
    boolean rule57RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("19.46")) > 0;
    }

    /** CARD_L_58: term < 16. */
    boolean rule58Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 16;
    }

    /** CARD_L_59: limitAmount < 25000. */
    boolean rule59LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_60: priority >= 3. */
    boolean rule60Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 3;
    }

    /** CARD_L_61: amount > 25000. */
    boolean rule61Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_62: feeAmount < 1000. */
    boolean rule62FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_63: attempts >= 5. */
    boolean rule63Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 5;
    }

    /** CARD_L_64: score < 19. */
    boolean rule64Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 19;
    }

    /** CARD_L_65: ratePercent >= 8.34. */
    boolean rule65RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("8.34")) >= 0;
    }

    /** CARD_L_66: term >= 3. */
    boolean rule66Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 3;
    }

    /** CARD_L_67: limitAmount >= 250. */
    boolean rule67LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_68: priority > 3. */
    boolean rule68Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 3;
    }

    /** CARD_L_69: amount < 500. */
    boolean rule69Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_70: feeAmount < 25000. */
    boolean rule70FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_71: attempts > 7. */
    boolean rule71Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 7;
    }

    /** CARD_L_72: score > 38. */
    boolean rule72Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 38;
    }

    /** CARD_L_73: ratePercent < 8.48. */
    boolean rule73RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("8.48")) < 0;
    }

    /** CARD_L_74: term < 10. */
    boolean rule74Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 10;
    }

    /** CARD_L_75: limitAmount < 1000. */
    boolean rule75LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_76: priority > 34. */
    boolean rule76Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 34;
    }

    /** CARD_L_77: amount > 250. */
    boolean rule77Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_78: feeAmount > 2500. */
    boolean rule78FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_79: attempts > 26. */
    boolean rule79Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 26;
    }

    /** CARD_L_80: score >= 22. */
    boolean rule80Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 22;
    }

    /** CARD_L_81: ratePercent < 5.15. */
    boolean rule81RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("5.15")) < 0;
    }

    /** CARD_L_82: term > 23. */
    boolean rule82Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 23;
    }

    /** CARD_L_83: limitAmount > 2500. */
    boolean rule83LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_84: priority >= 15. */
    boolean rule84Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 15;
    }

    /** CARD_L_85: amount < 5000. */
    boolean rule85Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_86: feeAmount < 500. */
    boolean rule86FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_87: attempts < 32. */
    boolean rule87Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 32;
    }

    /** CARD_L_88: score >= 12. */
    boolean rule88Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 12;
    }

    /** CARD_L_89: ratePercent > 14.12. */
    boolean rule89RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("14.12")) > 0;
    }

    /** CARD_L_90: term < 28. */
    boolean rule90Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 28;
    }

    /** CARD_L_91: limitAmount >= 250. */
    boolean rule91LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_92: priority < 18. */
    boolean rule92Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 18;
    }

    /** CARD_L_93: amount < 5000. */
    boolean rule93Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_94: feeAmount < 1000. */
    boolean rule94FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_95: attempts > 8. */
    boolean rule95Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 8;
    }

    /** CARD_L_96: score > 10. */
    boolean rule96Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 10;
    }

    /** CARD_L_97: ratePercent >= 1.4. */
    boolean rule97RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("1.4")) >= 0;
    }

    /** CARD_L_98: term > 19. */
    boolean rule98Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 19;
    }
}
