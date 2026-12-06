package com.ovenstead.cards.ops2.service;

import com.ovenstead.cards.ops2.domain.CardAccount;
import com.ovenstead.cards.ops2.repository.CardAccountRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CardAccount. Thresholds agreed with the cards product owner. */
public class CardAccountService {

    private final CardAccountRepository repository;

    public CardAccountService(CardAccountRepository repository) {
        this.repository = repository;
    }

    public CardAccount create(CardAccount cardAccount) {
        List<String> problems = validate(cardAccount);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cardAccount);
    }

    public List<String> validate(CardAccount cardAccount) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(cardAccount)) {
            problems.add("CARD_A_01");
        }
        if (rule2RatePercent(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3LimitAmount(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4Score(cardAccount)) {
            problems.add("CARD_A_04");
        }
        if (rule5Amount(cardAccount)) {
            problems.add("CARD_A_05");
        }
        if (rule6FeeAmount(cardAccount)) {
            problems.add("CARD_A_06");
        }
        if (rule7Attempts(cardAccount)) {
            problems.add("CARD_A_07");
        }
        if (rule8Term(cardAccount)) {
            problems.add("CARD_A_08");
        }
        if (rule9Priority(cardAccount)) {
            problems.add("CARD_A_09");
        }
        if (rule10RatePercent(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11LimitAmount(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12Score(cardAccount)) {
            problems.add("CARD_A_12");
        }
        if (rule13Amount(cardAccount)) {
            problems.add("CARD_A_13");
        }
        if (rule14FeeAmount(cardAccount)) {
            problems.add("CARD_A_14");
        }
        if (rule15Attempts(cardAccount)) {
            problems.add("CARD_A_15");
        }
        if (rule16Term(cardAccount)) {
            problems.add("CARD_A_16");
        }
        if (rule17Priority(cardAccount)) {
            problems.add("CARD_A_17");
        }
        if (rule18RatePercent(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19LimitAmount(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20Score(cardAccount)) {
            problems.add("CARD_A_20");
        }
        if (rule21Amount(cardAccount)) {
            problems.add("CARD_A_21");
        }
        if (rule22FeeAmount(cardAccount)) {
            problems.add("CARD_A_22");
        }
        if (rule23Attempts(cardAccount)) {
            problems.add("CARD_A_23");
        }
        if (rule24Term(cardAccount)) {
            problems.add("CARD_A_24");
        }
        if (rule25Priority(cardAccount)) {
            problems.add("CARD_A_25");
        }
        if (rule26RatePercent(cardAccount)) {
            problems.add("CARD_A_26");
        }
        if (rule27LimitAmount(cardAccount)) {
            problems.add("CARD_A_27");
        }
        if (rule28Score(cardAccount)) {
            problems.add("CARD_A_28");
        }
        if (rule29Amount(cardAccount)) {
            problems.add("CARD_A_29");
        }
        if (rule30FeeAmount(cardAccount)) {
            problems.add("CARD_A_30");
        }
        if (rule31Attempts(cardAccount)) {
            problems.add("CARD_A_31");
        }
        if (rule32Term(cardAccount)) {
            problems.add("CARD_A_32");
        }
        if (rule33Priority(cardAccount)) {
            problems.add("CARD_A_33");
        }
        if (rule34RatePercent(cardAccount)) {
            problems.add("CARD_A_34");
        }
        if (rule35LimitAmount(cardAccount)) {
            problems.add("CARD_A_35");
        }
        if (rule36Score(cardAccount)) {
            problems.add("CARD_A_36");
        }
        if (rule37Amount(cardAccount)) {
            problems.add("CARD_A_37");
        }
        if (rule38FeeAmount(cardAccount)) {
            problems.add("CARD_A_38");
        }
        if (rule39Attempts(cardAccount)) {
            problems.add("CARD_A_39");
        }
        if (rule40Term(cardAccount)) {
            problems.add("CARD_A_40");
        }
        if (rule41Priority(cardAccount)) {
            problems.add("CARD_A_41");
        }
        if (rule42RatePercent(cardAccount)) {
            problems.add("CARD_A_42");
        }
        if (rule43LimitAmount(cardAccount)) {
            problems.add("CARD_A_43");
        }
        if (rule44Score(cardAccount)) {
            problems.add("CARD_A_44");
        }
        if (rule45Amount(cardAccount)) {
            problems.add("CARD_A_45");
        }
        if (rule46FeeAmount(cardAccount)) {
            problems.add("CARD_A_46");
        }
        if (rule47Attempts(cardAccount)) {
            problems.add("CARD_A_47");
        }
        if (rule48Term(cardAccount)) {
            problems.add("CARD_A_48");
        }
        if (rule49Priority(cardAccount)) {
            problems.add("CARD_A_49");
        }
        if (rule50RatePercent(cardAccount)) {
            problems.add("CARD_A_50");
        }
        if (rule51LimitAmount(cardAccount)) {
            problems.add("CARD_A_51");
        }
        if (rule52Score(cardAccount)) {
            problems.add("CARD_A_52");
        }
        if (rule53Amount(cardAccount)) {
            problems.add("CARD_A_53");
        }
        if (rule54FeeAmount(cardAccount)) {
            problems.add("CARD_A_54");
        }
        if (rule55Attempts(cardAccount)) {
            problems.add("CARD_A_55");
        }
        if (rule56Term(cardAccount)) {
            problems.add("CARD_A_56");
        }
        if (rule57Priority(cardAccount)) {
            problems.add("CARD_A_57");
        }
        if (rule58RatePercent(cardAccount)) {
            problems.add("CARD_A_58");
        }
        if (rule59LimitAmount(cardAccount)) {
            problems.add("CARD_A_59");
        }
        if (rule60Score(cardAccount)) {
            problems.add("CARD_A_60");
        }
        if (rule61Amount(cardAccount)) {
            problems.add("CARD_A_61");
        }
        if (rule62FeeAmount(cardAccount)) {
            problems.add("CARD_A_62");
        }
        if (rule63Attempts(cardAccount)) {
            problems.add("CARD_A_63");
        }
        if (rule64Term(cardAccount)) {
            problems.add("CARD_A_64");
        }
        if (rule65Priority(cardAccount)) {
            problems.add("CARD_A_65");
        }
        if (rule66RatePercent(cardAccount)) {
            problems.add("CARD_A_66");
        }
        if (rule67LimitAmount(cardAccount)) {
            problems.add("CARD_A_67");
        }
        if (rule68Score(cardAccount)) {
            problems.add("CARD_A_68");
        }
        if (rule69Amount(cardAccount)) {
            problems.add("CARD_A_69");
        }
        if (rule70FeeAmount(cardAccount)) {
            problems.add("CARD_A_70");
        }
        if (rule71Attempts(cardAccount)) {
            problems.add("CARD_A_71");
        }
        if (rule72Term(cardAccount)) {
            problems.add("CARD_A_72");
        }
        if (rule73Priority(cardAccount)) {
            problems.add("CARD_A_73");
        }
        if (rule74RatePercent(cardAccount)) {
            problems.add("CARD_A_74");
        }
        if (rule75LimitAmount(cardAccount)) {
            problems.add("CARD_A_75");
        }
        if (rule76Score(cardAccount)) {
            problems.add("CARD_A_76");
        }
        if (rule77Amount(cardAccount)) {
            problems.add("CARD_A_77");
        }
        if (rule78FeeAmount(cardAccount)) {
            problems.add("CARD_A_78");
        }
        if (rule79Attempts(cardAccount)) {
            problems.add("CARD_A_79");
        }
        if (rule80Term(cardAccount)) {
            problems.add("CARD_A_80");
        }
        if (rule81Priority(cardAccount)) {
            problems.add("CARD_A_81");
        }
        if (rule82RatePercent(cardAccount)) {
            problems.add("CARD_A_82");
        }
        if (rule83LimitAmount(cardAccount)) {
            problems.add("CARD_A_83");
        }
        if (rule84Score(cardAccount)) {
            problems.add("CARD_A_84");
        }
        if (rule85Amount(cardAccount)) {
            problems.add("CARD_A_85");
        }
        if (rule86FeeAmount(cardAccount)) {
            problems.add("CARD_A_86");
        }
        if (rule87Attempts(cardAccount)) {
            problems.add("CARD_A_87");
        }
        if (rule88Term(cardAccount)) {
            problems.add("CARD_A_88");
        }
        if (rule89Priority(cardAccount)) {
            problems.add("CARD_A_89");
        }
        if (rule90RatePercent(cardAccount)) {
            problems.add("CARD_A_90");
        }
        if (rule91LimitAmount(cardAccount)) {
            problems.add("CARD_A_91");
        }
        if (rule92Score(cardAccount)) {
            problems.add("CARD_A_92");
        }
        if (rule93Amount(cardAccount)) {
            problems.add("CARD_A_93");
        }
        if (rule94FeeAmount(cardAccount)) {
            problems.add("CARD_A_94");
        }
        if (rule95Attempts(cardAccount)) {
            problems.add("CARD_A_95");
        }
        if (rule96Term(cardAccount)) {
            problems.add("CARD_A_96");
        }
        if (rule97Priority(cardAccount)) {
            problems.add("CARD_A_97");
        }
        return problems;
    }

    /** CARD_A_01: priority > 8. */
    boolean rule1Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 8;
    }

    /** CARD_A_02: ratePercent > 19.62. */
    boolean rule2RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("19.62")) > 0;
    }

    /** CARD_A_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_04: score < 36. */
    boolean rule4Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 36;
    }

    /** CARD_A_05: amount < 10000. */
    boolean rule5Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_06: feeAmount >= 10000. */
    boolean rule6FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_07: attempts < 24. */
    boolean rule7Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 24;
    }

    /** CARD_A_08: term > 33. */
    boolean rule8Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 33;
    }

    /** CARD_A_09: priority > 24. */
    boolean rule9Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 24;
    }

    /** CARD_A_10: ratePercent >= 13.56. */
    boolean rule10RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("13.56")) >= 0;
    }

    /** CARD_A_11: limitAmount > 5000. */
    boolean rule11LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_12: score < 17. */
    boolean rule12Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 17;
    }

    /** CARD_A_13: amount > 2500. */
    boolean rule13Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_14: feeAmount >= 1000. */
    boolean rule14FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_15: attempts >= 40. */
    boolean rule15Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 40;
    }

    /** CARD_A_16: term < 38. */
    boolean rule16Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 38;
    }

    /** CARD_A_17: priority >= 7. */
    boolean rule17Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 7;
    }

    /** CARD_A_18: ratePercent >= 28.7. */
    boolean rule18RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("28.7")) >= 0;
    }

    /** CARD_A_19: limitAmount > 10000. */
    boolean rule19LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_A_20: score < 27. */
    boolean rule20Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 27;
    }

    /** CARD_A_21: amount < 10000. */
    boolean rule21Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_22: feeAmount > 25000. */
    boolean rule22FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_A_23: attempts > 3. */
    boolean rule23Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 3;
    }

    /** CARD_A_24: term < 27. */
    boolean rule24Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 27;
    }

    /** CARD_A_25: priority > 18. */
    boolean rule25Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 18;
    }

    /** CARD_A_26: ratePercent >= 15.08. */
    boolean rule26RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("15.08")) >= 0;
    }

    /** CARD_A_27: limitAmount >= 25000. */
    boolean rule27LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_28: score > 4. */
    boolean rule28Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 4;
    }

    /** CARD_A_29: amount >= 10000. */
    boolean rule29Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_30: feeAmount > 10000. */
    boolean rule30FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_A_31: attempts < 9. */
    boolean rule31Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 9;
    }

    /** CARD_A_32: term > 39. */
    boolean rule32Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 39;
    }

    /** CARD_A_33: priority > 19. */
    boolean rule33Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 19;
    }

    /** CARD_A_34: ratePercent < 3.81. */
    boolean rule34RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("3.81")) < 0;
    }

    /** CARD_A_35: limitAmount < 25000. */
    boolean rule35LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_36: score > 26. */
    boolean rule36Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 26;
    }

    /** CARD_A_37: amount < 1000. */
    boolean rule37Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_38: feeAmount > 1000. */
    boolean rule38FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_39: attempts < 39. */
    boolean rule39Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 39;
    }

    /** CARD_A_40: term > 30. */
    boolean rule40Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 30;
    }

    /** CARD_A_41: priority >= 24. */
    boolean rule41Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 24;
    }

    /** CARD_A_42: ratePercent > 4.65. */
    boolean rule42RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("4.65")) > 0;
    }

    /** CARD_A_43: limitAmount >= 2500. */
    boolean rule43LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_44: score >= 32. */
    boolean rule44Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 32;
    }

    /** CARD_A_45: amount < 10000. */
    boolean rule45Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_46: feeAmount >= 10000. */
    boolean rule46FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_47: attempts >= 25. */
    boolean rule47Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 25;
    }

    /** CARD_A_48: term < 9. */
    boolean rule48Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 9;
    }

    /** CARD_A_49: priority > 24. */
    boolean rule49Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 24;
    }

    /** CARD_A_50: ratePercent >= 4.77. */
    boolean rule50RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("4.77")) >= 0;
    }

    /** CARD_A_51: limitAmount >= 25000. */
    boolean rule51LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_52: score > 16. */
    boolean rule52Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 16;
    }

    /** CARD_A_53: amount >= 500. */
    boolean rule53Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_54: feeAmount > 250. */
    boolean rule54FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_55: attempts >= 7. */
    boolean rule55Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 7;
    }

    /** CARD_A_56: term < 10. */
    boolean rule56Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 10;
    }

    /** CARD_A_57: priority < 34. */
    boolean rule57Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 34;
    }

    /** CARD_A_58: ratePercent > 23.01. */
    boolean rule58RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("23.01")) > 0;
    }

    /** CARD_A_59: limitAmount > 250. */
    boolean rule59LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_60: score < 34. */
    boolean rule60Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 34;
    }

    /** CARD_A_61: amount >= 500. */
    boolean rule61Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_62: feeAmount < 10000. */
    boolean rule62FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_63: attempts >= 24. */
    boolean rule63Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 24;
    }

    /** CARD_A_64: term >= 4. */
    boolean rule64Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 4;
    }

    /** CARD_A_65: priority > 30. */
    boolean rule65Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 30;
    }

    /** CARD_A_66: ratePercent < 20.71. */
    boolean rule66RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("20.71")) < 0;
    }

    /** CARD_A_67: limitAmount >= 1000. */
    boolean rule67LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_68: score < 9. */
    boolean rule68Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 9;
    }

    /** CARD_A_69: amount >= 10000. */
    boolean rule69Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_70: feeAmount < 5000. */
    boolean rule70FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_71: attempts >= 29. */
    boolean rule71Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 29;
    }

    /** CARD_A_72: term > 20. */
    boolean rule72Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 20;
    }

    /** CARD_A_73: priority >= 31. */
    boolean rule73Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 31;
    }

    /** CARD_A_74: ratePercent >= 8.0. */
    boolean rule74RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("8.0")) >= 0;
    }

    /** CARD_A_75: limitAmount >= 1000. */
    boolean rule75LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_76: score >= 4. */
    boolean rule76Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 4;
    }

    /** CARD_A_77: amount < 1000. */
    boolean rule77Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_78: feeAmount >= 250. */
    boolean rule78FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_79: attempts >= 20. */
    boolean rule79Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 20;
    }

    /** CARD_A_80: term > 16. */
    boolean rule80Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 16;
    }

    /** CARD_A_81: priority >= 34. */
    boolean rule81Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 34;
    }

    /** CARD_A_82: ratePercent > 4.64. */
    boolean rule82RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("4.64")) > 0;
    }

    /** CARD_A_83: limitAmount > 2500. */
    boolean rule83LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_84: score > 29. */
    boolean rule84Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 29;
    }

    /** CARD_A_85: amount > 1000. */
    boolean rule85Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_86: feeAmount < 250. */
    boolean rule86FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_A_87: attempts > 16. */
    boolean rule87Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 16;
    }

    /** CARD_A_88: term < 20. */
    boolean rule88Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 20;
    }

    /** CARD_A_89: priority > 4. */
    boolean rule89Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 4;
    }

    /** CARD_A_90: ratePercent < 29.81. */
    boolean rule90RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("29.81")) < 0;
    }

    /** CARD_A_91: limitAmount < 500. */
    boolean rule91LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_92: score > 14. */
    boolean rule92Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 14;
    }

    /** CARD_A_93: amount >= 500. */
    boolean rule93Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_94: feeAmount > 5000. */
    boolean rule94FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_95: attempts >= 31. */
    boolean rule95Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 31;
    }

    /** CARD_A_96: term > 27. */
    boolean rule96Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 27;
    }

    /** CARD_A_97: priority < 26. */
    boolean rule97Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 26;
    }
}
