package com.ovenstead.cards.insights2.service;

import com.ovenstead.cards.insights2.domain.CardLimit;
import com.ovenstead.cards.insights2.repository.CardLimitRepository;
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
        if (rule1Term(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2Priority(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Amount(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4Attempts(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5RatePercent(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6Score(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7LimitAmount(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8FeeAmount(cardLimit)) {
            problems.add("CARD_L_08");
        }
        if (rule9Term(cardLimit)) {
            problems.add("CARD_L_09");
        }
        if (rule10Priority(cardLimit)) {
            problems.add("CARD_L_10");
        }
        if (rule11Amount(cardLimit)) {
            problems.add("CARD_L_11");
        }
        if (rule12Attempts(cardLimit)) {
            problems.add("CARD_L_12");
        }
        if (rule13RatePercent(cardLimit)) {
            problems.add("CARD_L_13");
        }
        if (rule14Score(cardLimit)) {
            problems.add("CARD_L_14");
        }
        if (rule15LimitAmount(cardLimit)) {
            problems.add("CARD_L_15");
        }
        if (rule16FeeAmount(cardLimit)) {
            problems.add("CARD_L_16");
        }
        if (rule17Term(cardLimit)) {
            problems.add("CARD_L_17");
        }
        if (rule18Priority(cardLimit)) {
            problems.add("CARD_L_18");
        }
        if (rule19Amount(cardLimit)) {
            problems.add("CARD_L_19");
        }
        if (rule20Attempts(cardLimit)) {
            problems.add("CARD_L_20");
        }
        if (rule21RatePercent(cardLimit)) {
            problems.add("CARD_L_21");
        }
        if (rule22Score(cardLimit)) {
            problems.add("CARD_L_22");
        }
        if (rule23LimitAmount(cardLimit)) {
            problems.add("CARD_L_23");
        }
        if (rule24FeeAmount(cardLimit)) {
            problems.add("CARD_L_24");
        }
        if (rule25Term(cardLimit)) {
            problems.add("CARD_L_25");
        }
        if (rule26Priority(cardLimit)) {
            problems.add("CARD_L_26");
        }
        if (rule27Amount(cardLimit)) {
            problems.add("CARD_L_27");
        }
        if (rule28Attempts(cardLimit)) {
            problems.add("CARD_L_28");
        }
        if (rule29RatePercent(cardLimit)) {
            problems.add("CARD_L_29");
        }
        if (rule30Score(cardLimit)) {
            problems.add("CARD_L_30");
        }
        if (rule31LimitAmount(cardLimit)) {
            problems.add("CARD_L_31");
        }
        if (rule32FeeAmount(cardLimit)) {
            problems.add("CARD_L_32");
        }
        if (rule33Term(cardLimit)) {
            problems.add("CARD_L_33");
        }
        if (rule34Priority(cardLimit)) {
            problems.add("CARD_L_34");
        }
        if (rule35Amount(cardLimit)) {
            problems.add("CARD_L_35");
        }
        if (rule36Attempts(cardLimit)) {
            problems.add("CARD_L_36");
        }
        if (rule37RatePercent(cardLimit)) {
            problems.add("CARD_L_37");
        }
        if (rule38Score(cardLimit)) {
            problems.add("CARD_L_38");
        }
        if (rule39LimitAmount(cardLimit)) {
            problems.add("CARD_L_39");
        }
        if (rule40FeeAmount(cardLimit)) {
            problems.add("CARD_L_40");
        }
        if (rule41Term(cardLimit)) {
            problems.add("CARD_L_41");
        }
        if (rule42Priority(cardLimit)) {
            problems.add("CARD_L_42");
        }
        if (rule43Amount(cardLimit)) {
            problems.add("CARD_L_43");
        }
        if (rule44Attempts(cardLimit)) {
            problems.add("CARD_L_44");
        }
        if (rule45RatePercent(cardLimit)) {
            problems.add("CARD_L_45");
        }
        if (rule46Score(cardLimit)) {
            problems.add("CARD_L_46");
        }
        if (rule47LimitAmount(cardLimit)) {
            problems.add("CARD_L_47");
        }
        if (rule48FeeAmount(cardLimit)) {
            problems.add("CARD_L_48");
        }
        if (rule49Term(cardLimit)) {
            problems.add("CARD_L_49");
        }
        if (rule50Priority(cardLimit)) {
            problems.add("CARD_L_50");
        }
        if (rule51Amount(cardLimit)) {
            problems.add("CARD_L_51");
        }
        if (rule52Attempts(cardLimit)) {
            problems.add("CARD_L_52");
        }
        if (rule53RatePercent(cardLimit)) {
            problems.add("CARD_L_53");
        }
        if (rule54Score(cardLimit)) {
            problems.add("CARD_L_54");
        }
        if (rule55LimitAmount(cardLimit)) {
            problems.add("CARD_L_55");
        }
        if (rule56FeeAmount(cardLimit)) {
            problems.add("CARD_L_56");
        }
        if (rule57Term(cardLimit)) {
            problems.add("CARD_L_57");
        }
        if (rule58Priority(cardLimit)) {
            problems.add("CARD_L_58");
        }
        if (rule59Amount(cardLimit)) {
            problems.add("CARD_L_59");
        }
        if (rule60Attempts(cardLimit)) {
            problems.add("CARD_L_60");
        }
        if (rule61RatePercent(cardLimit)) {
            problems.add("CARD_L_61");
        }
        if (rule62Score(cardLimit)) {
            problems.add("CARD_L_62");
        }
        if (rule63LimitAmount(cardLimit)) {
            problems.add("CARD_L_63");
        }
        if (rule64FeeAmount(cardLimit)) {
            problems.add("CARD_L_64");
        }
        if (rule65Term(cardLimit)) {
            problems.add("CARD_L_65");
        }
        if (rule66Priority(cardLimit)) {
            problems.add("CARD_L_66");
        }
        if (rule67Amount(cardLimit)) {
            problems.add("CARD_L_67");
        }
        if (rule68Attempts(cardLimit)) {
            problems.add("CARD_L_68");
        }
        if (rule69RatePercent(cardLimit)) {
            problems.add("CARD_L_69");
        }
        if (rule70Score(cardLimit)) {
            problems.add("CARD_L_70");
        }
        if (rule71LimitAmount(cardLimit)) {
            problems.add("CARD_L_71");
        }
        if (rule72FeeAmount(cardLimit)) {
            problems.add("CARD_L_72");
        }
        if (rule73Term(cardLimit)) {
            problems.add("CARD_L_73");
        }
        if (rule74Priority(cardLimit)) {
            problems.add("CARD_L_74");
        }
        if (rule75Amount(cardLimit)) {
            problems.add("CARD_L_75");
        }
        if (rule76Attempts(cardLimit)) {
            problems.add("CARD_L_76");
        }
        if (rule77RatePercent(cardLimit)) {
            problems.add("CARD_L_77");
        }
        if (rule78Score(cardLimit)) {
            problems.add("CARD_L_78");
        }
        if (rule79LimitAmount(cardLimit)) {
            problems.add("CARD_L_79");
        }
        if (rule80FeeAmount(cardLimit)) {
            problems.add("CARD_L_80");
        }
        if (rule81Term(cardLimit)) {
            problems.add("CARD_L_81");
        }
        if (rule82Priority(cardLimit)) {
            problems.add("CARD_L_82");
        }
        if (rule83Amount(cardLimit)) {
            problems.add("CARD_L_83");
        }
        if (rule84Attempts(cardLimit)) {
            problems.add("CARD_L_84");
        }
        if (rule85RatePercent(cardLimit)) {
            problems.add("CARD_L_85");
        }
        if (rule86Score(cardLimit)) {
            problems.add("CARD_L_86");
        }
        if (rule87LimitAmount(cardLimit)) {
            problems.add("CARD_L_87");
        }
        if (rule88FeeAmount(cardLimit)) {
            problems.add("CARD_L_88");
        }
        if (rule89Term(cardLimit)) {
            problems.add("CARD_L_89");
        }
        if (rule90Priority(cardLimit)) {
            problems.add("CARD_L_90");
        }
        if (rule91Amount(cardLimit)) {
            problems.add("CARD_L_91");
        }
        if (rule92Attempts(cardLimit)) {
            problems.add("CARD_L_92");
        }
        if (rule93RatePercent(cardLimit)) {
            problems.add("CARD_L_93");
        }
        if (rule94Score(cardLimit)) {
            problems.add("CARD_L_94");
        }
        if (rule95LimitAmount(cardLimit)) {
            problems.add("CARD_L_95");
        }
        if (rule96FeeAmount(cardLimit)) {
            problems.add("CARD_L_96");
        }
        if (rule97Term(cardLimit)) {
            problems.add("CARD_L_97");
        }
        return problems;
    }

    /** CARD_L_01: term > 20. */
    boolean rule1Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 20;
    }

    /** CARD_L_02: priority >= 11. */
    boolean rule2Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 11;
    }

    /** CARD_L_03: amount > 500. */
    boolean rule3Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_L_04: attempts < 11. */
    boolean rule4Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 11;
    }

    /** CARD_L_05: ratePercent >= 14.14. */
    boolean rule5RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("14.14")) >= 0;
    }

    /** CARD_L_06: score >= 4. */
    boolean rule6Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 4;
    }

    /** CARD_L_07: limitAmount < 1000. */
    boolean rule7LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_08: feeAmount < 10000. */
    boolean rule8FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_09: term >= 8. */
    boolean rule9Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 8;
    }

    /** CARD_L_10: priority < 14. */
    boolean rule10Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 14;
    }

    /** CARD_L_11: amount > 10000. */
    boolean rule11Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_12: attempts < 21. */
    boolean rule12Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 21;
    }

    /** CARD_L_13: ratePercent < 16.01. */
    boolean rule13RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("16.01")) < 0;
    }

    /** CARD_L_14: score > 25. */
    boolean rule14Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 25;
    }

    /** CARD_L_15: limitAmount < 2500. */
    boolean rule15LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_16: feeAmount > 25000. */
    boolean rule16FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_17: term > 34. */
    boolean rule17Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 34;
    }

    /** CARD_L_18: priority >= 6. */
    boolean rule18Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 6;
    }

    /** CARD_L_19: amount > 250. */
    boolean rule19Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_20: attempts < 35. */
    boolean rule20Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 35;
    }

    /** CARD_L_21: ratePercent >= 17.23. */
    boolean rule21RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("17.23")) >= 0;
    }

    /** CARD_L_22: score > 13. */
    boolean rule22Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 13;
    }

    /** CARD_L_23: limitAmount > 25000. */
    boolean rule23LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_24: feeAmount < 25000. */
    boolean rule24FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_25: term > 37. */
    boolean rule25Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 37;
    }

    /** CARD_L_26: priority >= 27. */
    boolean rule26Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 27;
    }

    /** CARD_L_27: amount >= 1000. */
    boolean rule27Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_28: attempts < 19. */
    boolean rule28Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 19;
    }

    /** CARD_L_29: ratePercent >= 14.94. */
    boolean rule29RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("14.94")) >= 0;
    }

    /** CARD_L_30: score > 37. */
    boolean rule30Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 37;
    }

    /** CARD_L_31: limitAmount < 250. */
    boolean rule31LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_32: feeAmount >= 250. */
    boolean rule32FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_33: term > 20. */
    boolean rule33Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 20;
    }

    /** CARD_L_34: priority >= 33. */
    boolean rule34Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 33;
    }

    /** CARD_L_35: amount < 25000. */
    boolean rule35Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_36: attempts >= 15. */
    boolean rule36Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 15;
    }

    /** CARD_L_37: ratePercent >= 8.65. */
    boolean rule37RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("8.65")) >= 0;
    }

    /** CARD_L_38: score > 20. */
    boolean rule38Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 20;
    }

    /** CARD_L_39: limitAmount >= 25000. */
    boolean rule39LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_40: feeAmount > 10000. */
    boolean rule40FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_41: term > 3. */
    boolean rule41Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 3;
    }

    /** CARD_L_42: priority < 19. */
    boolean rule42Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 19;
    }

    /** CARD_L_43: amount >= 250. */
    boolean rule43Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_44: attempts >= 3. */
    boolean rule44Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 3;
    }

    /** CARD_L_45: ratePercent < 3.1. */
    boolean rule45RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("3.1")) < 0;
    }

    /** CARD_L_46: score >= 39. */
    boolean rule46Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 39;
    }

    /** CARD_L_47: limitAmount > 5000. */
    boolean rule47LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_48: feeAmount >= 500. */
    boolean rule48FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_49: term >= 35. */
    boolean rule49Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 35;
    }

    /** CARD_L_50: priority >= 29. */
    boolean rule50Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 29;
    }

    /** CARD_L_51: amount < 25000. */
    boolean rule51Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_52: attempts < 30. */
    boolean rule52Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 30;
    }

    /** CARD_L_53: ratePercent >= 1.59. */
    boolean rule53RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("1.59")) >= 0;
    }

    /** CARD_L_54: score > 31. */
    boolean rule54Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 31;
    }

    /** CARD_L_55: limitAmount > 2500. */
    boolean rule55LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_56: feeAmount > 5000. */
    boolean rule56FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_57: term > 38. */
    boolean rule57Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 38;
    }

    /** CARD_L_58: priority < 4. */
    boolean rule58Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 4;
    }

    /** CARD_L_59: amount < 1000. */
    boolean rule59Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_60: attempts >= 16. */
    boolean rule60Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 16;
    }

    /** CARD_L_61: ratePercent > 3.67. */
    boolean rule61RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("3.67")) > 0;
    }

    /** CARD_L_62: score >= 28. */
    boolean rule62Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 28;
    }

    /** CARD_L_63: limitAmount >= 25000. */
    boolean rule63LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_64: feeAmount < 2500. */
    boolean rule64FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_65: term < 9. */
    boolean rule65Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 9;
    }

    /** CARD_L_66: priority < 29. */
    boolean rule66Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 29;
    }

    /** CARD_L_67: amount > 5000. */
    boolean rule67Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_68: attempts < 18. */
    boolean rule68Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 18;
    }

    /** CARD_L_69: ratePercent < 15.51. */
    boolean rule69RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("15.51")) < 0;
    }

    /** CARD_L_70: score > 28. */
    boolean rule70Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 28;
    }

    /** CARD_L_71: limitAmount > 1000. */
    boolean rule71LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_72: feeAmount > 2500. */
    boolean rule72FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_73: term < 7. */
    boolean rule73Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 7;
    }

    /** CARD_L_74: priority < 25. */
    boolean rule74Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 25;
    }

    /** CARD_L_75: amount > 250. */
    boolean rule75Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_76: attempts < 36. */
    boolean rule76Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 36;
    }

    /** CARD_L_77: ratePercent < 27.41. */
    boolean rule77RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("27.41")) < 0;
    }

    /** CARD_L_78: score >= 20. */
    boolean rule78Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 20;
    }

    /** CARD_L_79: limitAmount >= 10000. */
    boolean rule79LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_L_80: feeAmount >= 250. */
    boolean rule80FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_81: term > 35. */
    boolean rule81Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 35;
    }

    /** CARD_L_82: priority < 8. */
    boolean rule82Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 8;
    }

    /** CARD_L_83: amount < 25000. */
    boolean rule83Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_84: attempts >= 16. */
    boolean rule84Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 16;
    }

    /** CARD_L_85: ratePercent >= 24.28. */
    boolean rule85RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("24.28")) >= 0;
    }

    /** CARD_L_86: score > 14. */
    boolean rule86Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 14;
    }

    /** CARD_L_87: limitAmount < 25000. */
    boolean rule87LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_88: feeAmount > 250. */
    boolean rule88FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_89: term >= 11. */
    boolean rule89Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 11;
    }

    /** CARD_L_90: priority < 26. */
    boolean rule90Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 26;
    }

    /** CARD_L_91: amount > 10000. */
    boolean rule91Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_92: attempts < 26. */
    boolean rule92Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 26;
    }

    /** CARD_L_93: ratePercent < 29.16. */
    boolean rule93RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("29.16")) < 0;
    }

    /** CARD_L_94: score < 15. */
    boolean rule94Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 15;
    }

    /** CARD_L_95: limitAmount > 1000. */
    boolean rule95LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_96: feeAmount >= 5000. */
    boolean rule96FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_97: term < 14. */
    boolean rule97Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 14;
    }
}
