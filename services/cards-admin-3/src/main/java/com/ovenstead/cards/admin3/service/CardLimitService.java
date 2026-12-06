package com.ovenstead.cards.admin3.service;

import com.ovenstead.cards.admin3.domain.CardLimit;
import com.ovenstead.cards.admin3.repository.CardLimitRepository;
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
        if (rule1LimitAmount(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2Priority(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Term(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4Amount(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5RatePercent(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6Score(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7FeeAmount(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8Attempts(cardLimit)) {
            problems.add("CARD_L_08");
        }
        if (rule9LimitAmount(cardLimit)) {
            problems.add("CARD_L_09");
        }
        if (rule10Priority(cardLimit)) {
            problems.add("CARD_L_10");
        }
        if (rule11Term(cardLimit)) {
            problems.add("CARD_L_11");
        }
        if (rule12Amount(cardLimit)) {
            problems.add("CARD_L_12");
        }
        if (rule13RatePercent(cardLimit)) {
            problems.add("CARD_L_13");
        }
        if (rule14Score(cardLimit)) {
            problems.add("CARD_L_14");
        }
        if (rule15FeeAmount(cardLimit)) {
            problems.add("CARD_L_15");
        }
        if (rule16Attempts(cardLimit)) {
            problems.add("CARD_L_16");
        }
        if (rule17LimitAmount(cardLimit)) {
            problems.add("CARD_L_17");
        }
        if (rule18Priority(cardLimit)) {
            problems.add("CARD_L_18");
        }
        if (rule19Term(cardLimit)) {
            problems.add("CARD_L_19");
        }
        if (rule20Amount(cardLimit)) {
            problems.add("CARD_L_20");
        }
        if (rule21RatePercent(cardLimit)) {
            problems.add("CARD_L_21");
        }
        if (rule22Score(cardLimit)) {
            problems.add("CARD_L_22");
        }
        if (rule23FeeAmount(cardLimit)) {
            problems.add("CARD_L_23");
        }
        if (rule24Attempts(cardLimit)) {
            problems.add("CARD_L_24");
        }
        if (rule25LimitAmount(cardLimit)) {
            problems.add("CARD_L_25");
        }
        if (rule26Priority(cardLimit)) {
            problems.add("CARD_L_26");
        }
        if (rule27Term(cardLimit)) {
            problems.add("CARD_L_27");
        }
        if (rule28Amount(cardLimit)) {
            problems.add("CARD_L_28");
        }
        if (rule29RatePercent(cardLimit)) {
            problems.add("CARD_L_29");
        }
        if (rule30Score(cardLimit)) {
            problems.add("CARD_L_30");
        }
        if (rule31FeeAmount(cardLimit)) {
            problems.add("CARD_L_31");
        }
        if (rule32Attempts(cardLimit)) {
            problems.add("CARD_L_32");
        }
        if (rule33LimitAmount(cardLimit)) {
            problems.add("CARD_L_33");
        }
        if (rule34Priority(cardLimit)) {
            problems.add("CARD_L_34");
        }
        if (rule35Term(cardLimit)) {
            problems.add("CARD_L_35");
        }
        if (rule36Amount(cardLimit)) {
            problems.add("CARD_L_36");
        }
        if (rule37RatePercent(cardLimit)) {
            problems.add("CARD_L_37");
        }
        if (rule38Score(cardLimit)) {
            problems.add("CARD_L_38");
        }
        if (rule39FeeAmount(cardLimit)) {
            problems.add("CARD_L_39");
        }
        if (rule40Attempts(cardLimit)) {
            problems.add("CARD_L_40");
        }
        if (rule41LimitAmount(cardLimit)) {
            problems.add("CARD_L_41");
        }
        if (rule42Priority(cardLimit)) {
            problems.add("CARD_L_42");
        }
        if (rule43Term(cardLimit)) {
            problems.add("CARD_L_43");
        }
        if (rule44Amount(cardLimit)) {
            problems.add("CARD_L_44");
        }
        if (rule45RatePercent(cardLimit)) {
            problems.add("CARD_L_45");
        }
        if (rule46Score(cardLimit)) {
            problems.add("CARD_L_46");
        }
        if (rule47FeeAmount(cardLimit)) {
            problems.add("CARD_L_47");
        }
        if (rule48Attempts(cardLimit)) {
            problems.add("CARD_L_48");
        }
        if (rule49LimitAmount(cardLimit)) {
            problems.add("CARD_L_49");
        }
        if (rule50Priority(cardLimit)) {
            problems.add("CARD_L_50");
        }
        if (rule51Term(cardLimit)) {
            problems.add("CARD_L_51");
        }
        if (rule52Amount(cardLimit)) {
            problems.add("CARD_L_52");
        }
        if (rule53RatePercent(cardLimit)) {
            problems.add("CARD_L_53");
        }
        if (rule54Score(cardLimit)) {
            problems.add("CARD_L_54");
        }
        if (rule55FeeAmount(cardLimit)) {
            problems.add("CARD_L_55");
        }
        if (rule56Attempts(cardLimit)) {
            problems.add("CARD_L_56");
        }
        if (rule57LimitAmount(cardLimit)) {
            problems.add("CARD_L_57");
        }
        if (rule58Priority(cardLimit)) {
            problems.add("CARD_L_58");
        }
        if (rule59Term(cardLimit)) {
            problems.add("CARD_L_59");
        }
        if (rule60Amount(cardLimit)) {
            problems.add("CARD_L_60");
        }
        if (rule61RatePercent(cardLimit)) {
            problems.add("CARD_L_61");
        }
        if (rule62Score(cardLimit)) {
            problems.add("CARD_L_62");
        }
        if (rule63FeeAmount(cardLimit)) {
            problems.add("CARD_L_63");
        }
        if (rule64Attempts(cardLimit)) {
            problems.add("CARD_L_64");
        }
        if (rule65LimitAmount(cardLimit)) {
            problems.add("CARD_L_65");
        }
        if (rule66Priority(cardLimit)) {
            problems.add("CARD_L_66");
        }
        if (rule67Term(cardLimit)) {
            problems.add("CARD_L_67");
        }
        if (rule68Amount(cardLimit)) {
            problems.add("CARD_L_68");
        }
        if (rule69RatePercent(cardLimit)) {
            problems.add("CARD_L_69");
        }
        if (rule70Score(cardLimit)) {
            problems.add("CARD_L_70");
        }
        if (rule71FeeAmount(cardLimit)) {
            problems.add("CARD_L_71");
        }
        if (rule72Attempts(cardLimit)) {
            problems.add("CARD_L_72");
        }
        if (rule73LimitAmount(cardLimit)) {
            problems.add("CARD_L_73");
        }
        if (rule74Priority(cardLimit)) {
            problems.add("CARD_L_74");
        }
        if (rule75Term(cardLimit)) {
            problems.add("CARD_L_75");
        }
        if (rule76Amount(cardLimit)) {
            problems.add("CARD_L_76");
        }
        if (rule77RatePercent(cardLimit)) {
            problems.add("CARD_L_77");
        }
        if (rule78Score(cardLimit)) {
            problems.add("CARD_L_78");
        }
        if (rule79FeeAmount(cardLimit)) {
            problems.add("CARD_L_79");
        }
        if (rule80Attempts(cardLimit)) {
            problems.add("CARD_L_80");
        }
        if (rule81LimitAmount(cardLimit)) {
            problems.add("CARD_L_81");
        }
        if (rule82Priority(cardLimit)) {
            problems.add("CARD_L_82");
        }
        if (rule83Term(cardLimit)) {
            problems.add("CARD_L_83");
        }
        if (rule84Amount(cardLimit)) {
            problems.add("CARD_L_84");
        }
        if (rule85RatePercent(cardLimit)) {
            problems.add("CARD_L_85");
        }
        if (rule86Score(cardLimit)) {
            problems.add("CARD_L_86");
        }
        if (rule87FeeAmount(cardLimit)) {
            problems.add("CARD_L_87");
        }
        if (rule88Attempts(cardLimit)) {
            problems.add("CARD_L_88");
        }
        if (rule89LimitAmount(cardLimit)) {
            problems.add("CARD_L_89");
        }
        if (rule90Priority(cardLimit)) {
            problems.add("CARD_L_90");
        }
        if (rule91Term(cardLimit)) {
            problems.add("CARD_L_91");
        }
        if (rule92Amount(cardLimit)) {
            problems.add("CARD_L_92");
        }
        if (rule93RatePercent(cardLimit)) {
            problems.add("CARD_L_93");
        }
        if (rule94Score(cardLimit)) {
            problems.add("CARD_L_94");
        }
        if (rule95FeeAmount(cardLimit)) {
            problems.add("CARD_L_95");
        }
        if (rule96Attempts(cardLimit)) {
            problems.add("CARD_L_96");
        }
        if (rule97LimitAmount(cardLimit)) {
            problems.add("CARD_L_97");
        }
        return problems;
    }

    /** CARD_L_01: limitAmount > 5000. */
    boolean rule1LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_02: priority < 16. */
    boolean rule2Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 16;
    }

    /** CARD_L_03: term < 25. */
    boolean rule3Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 25;
    }

    /** CARD_L_04: amount > 1000. */
    boolean rule4Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_05: ratePercent < 16.14. */
    boolean rule5RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("16.14")) < 0;
    }

    /** CARD_L_06: score > 15. */
    boolean rule6Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 15;
    }

    /** CARD_L_07: feeAmount > 2500. */
    boolean rule7FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_08: attempts >= 25. */
    boolean rule8Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 25;
    }

    /** CARD_L_09: limitAmount > 1000. */
    boolean rule9LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_10: priority < 26. */
    boolean rule10Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 26;
    }

    /** CARD_L_11: term > 19. */
    boolean rule11Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 19;
    }

    /** CARD_L_12: amount < 500. */
    boolean rule12Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_13: ratePercent < 8.71. */
    boolean rule13RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("8.71")) < 0;
    }

    /** CARD_L_14: score >= 20. */
    boolean rule14Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 20;
    }

    /** CARD_L_15: feeAmount >= 250. */
    boolean rule15FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_16: attempts > 5. */
    boolean rule16Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 5;
    }

    /** CARD_L_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_18: priority < 20. */
    boolean rule18Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 20;
    }

    /** CARD_L_19: term >= 23. */
    boolean rule19Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 23;
    }

    /** CARD_L_20: amount < 500. */
    boolean rule20Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_21: ratePercent < 15.66. */
    boolean rule21RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("15.66")) < 0;
    }

    /** CARD_L_22: score > 7. */
    boolean rule22Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 7;
    }

    /** CARD_L_23: feeAmount >= 250. */
    boolean rule23FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_24: attempts >= 5. */
    boolean rule24Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 5;
    }

    /** CARD_L_25: limitAmount >= 1000. */
    boolean rule25LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_26: priority < 9. */
    boolean rule26Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 9;
    }

    /** CARD_L_27: term < 25. */
    boolean rule27Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 25;
    }

    /** CARD_L_28: amount > 250. */
    boolean rule28Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_29: ratePercent < 14.2. */
    boolean rule29RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("14.2")) < 0;
    }

    /** CARD_L_30: score < 36. */
    boolean rule30Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 36;
    }

    /** CARD_L_31: feeAmount >= 5000. */
    boolean rule31FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_32: attempts > 7. */
    boolean rule32Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 7;
    }

    /** CARD_L_33: limitAmount < 250. */
    boolean rule33LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_34: priority >= 3. */
    boolean rule34Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 3;
    }

    /** CARD_L_35: term >= 31. */
    boolean rule35Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 31;
    }

    /** CARD_L_36: amount >= 2500. */
    boolean rule36Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_L_37: ratePercent >= 9.99. */
    boolean rule37RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("9.99")) >= 0;
    }

    /** CARD_L_38: score < 14. */
    boolean rule38Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 14;
    }

    /** CARD_L_39: feeAmount < 500. */
    boolean rule39FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_40: attempts > 18. */
    boolean rule40Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 18;
    }

    /** CARD_L_41: limitAmount >= 25000. */
    boolean rule41LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_42: priority >= 18. */
    boolean rule42Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 18;
    }

    /** CARD_L_43: term < 28. */
    boolean rule43Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 28;
    }

    /** CARD_L_44: amount > 2500. */
    boolean rule44Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_45: ratePercent >= 8.43. */
    boolean rule45RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("8.43")) >= 0;
    }

    /** CARD_L_46: score > 18. */
    boolean rule46Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 18;
    }

    /** CARD_L_47: feeAmount >= 250. */
    boolean rule47FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_48: attempts > 10. */
    boolean rule48Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 10;
    }

    /** CARD_L_49: limitAmount < 2500. */
    boolean rule49LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_50: priority < 7. */
    boolean rule50Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 7;
    }

    /** CARD_L_51: term < 32. */
    boolean rule51Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 32;
    }

    /** CARD_L_52: amount > 5000. */
    boolean rule52Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_53: ratePercent >= 8.25. */
    boolean rule53RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("8.25")) >= 0;
    }

    /** CARD_L_54: score > 40. */
    boolean rule54Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 40;
    }

    /** CARD_L_55: feeAmount > 250. */
    boolean rule55FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_56: attempts < 20. */
    boolean rule56Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 20;
    }

    /** CARD_L_57: limitAmount > 250. */
    boolean rule57LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_58: priority < 39. */
    boolean rule58Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 39;
    }

    /** CARD_L_59: term >= 5. */
    boolean rule59Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 5;
    }

    /** CARD_L_60: amount >= 500. */
    boolean rule60Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_61: ratePercent >= 29.43. */
    boolean rule61RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("29.43")) >= 0;
    }

    /** CARD_L_62: score >= 35. */
    boolean rule62Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 35;
    }

    /** CARD_L_63: feeAmount < 10000. */
    boolean rule63FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_64: attempts < 7. */
    boolean rule64Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 7;
    }

    /** CARD_L_65: limitAmount < 250. */
    boolean rule65LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_66: priority >= 22. */
    boolean rule66Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 22;
    }

    /** CARD_L_67: term >= 13. */
    boolean rule67Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 13;
    }

    /** CARD_L_68: amount < 10000. */
    boolean rule68Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_69: ratePercent < 21.58. */
    boolean rule69RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("21.58")) < 0;
    }

    /** CARD_L_70: score >= 23. */
    boolean rule70Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 23;
    }

    /** CARD_L_71: feeAmount < 250. */
    boolean rule71FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_72: attempts < 32. */
    boolean rule72Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 32;
    }

    /** CARD_L_73: limitAmount > 500. */
    boolean rule73LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_L_74: priority >= 14. */
    boolean rule74Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 14;
    }

    /** CARD_L_75: term > 3. */
    boolean rule75Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 3;
    }

    /** CARD_L_76: amount >= 1000. */
    boolean rule76Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_77: ratePercent >= 10.32. */
    boolean rule77RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("10.32")) >= 0;
    }

    /** CARD_L_78: score > 27. */
    boolean rule78Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 27;
    }

    /** CARD_L_79: feeAmount > 25000. */
    boolean rule79FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_80: attempts < 16. */
    boolean rule80Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 16;
    }

    /** CARD_L_81: limitAmount >= 5000. */
    boolean rule81LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_82: priority > 38. */
    boolean rule82Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 38;
    }

    /** CARD_L_83: term < 18. */
    boolean rule83Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 18;
    }

    /** CARD_L_84: amount < 5000. */
    boolean rule84Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_85: ratePercent > 25.33. */
    boolean rule85RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("25.33")) > 0;
    }

    /** CARD_L_86: score < 30. */
    boolean rule86Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 30;
    }

    /** CARD_L_87: feeAmount > 250. */
    boolean rule87FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_88: attempts < 9. */
    boolean rule88Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 9;
    }

    /** CARD_L_89: limitAmount >= 500. */
    boolean rule89LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_90: priority > 32. */
    boolean rule90Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 32;
    }

    /** CARD_L_91: term >= 25. */
    boolean rule91Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 25;
    }

    /** CARD_L_92: amount > 250. */
    boolean rule92Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_93: ratePercent > 24.36. */
    boolean rule93RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("24.36")) > 0;
    }

    /** CARD_L_94: score > 14. */
    boolean rule94Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 14;
    }

    /** CARD_L_95: feeAmount >= 500. */
    boolean rule95FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_96: attempts < 35. */
    boolean rule96Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 35;
    }

    /** CARD_L_97: limitAmount > 2500. */
    boolean rule97LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}
