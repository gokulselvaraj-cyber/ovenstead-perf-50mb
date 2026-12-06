package com.ovenstead.cards.gateway2.service;

import com.ovenstead.cards.gateway2.domain.CardAccount;
import com.ovenstead.cards.gateway2.repository.CardAccountRepository;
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
        if (rule1Attempts(cardAccount)) {
            problems.add("CARD_A_01");
        }
        if (rule2FeeAmount(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3RatePercent(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4LimitAmount(cardAccount)) {
            problems.add("CARD_A_04");
        }
        if (rule5Amount(cardAccount)) {
            problems.add("CARD_A_05");
        }
        if (rule6Term(cardAccount)) {
            problems.add("CARD_A_06");
        }
        if (rule7Priority(cardAccount)) {
            problems.add("CARD_A_07");
        }
        if (rule8Score(cardAccount)) {
            problems.add("CARD_A_08");
        }
        if (rule9Attempts(cardAccount)) {
            problems.add("CARD_A_09");
        }
        if (rule10FeeAmount(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11RatePercent(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12LimitAmount(cardAccount)) {
            problems.add("CARD_A_12");
        }
        if (rule13Amount(cardAccount)) {
            problems.add("CARD_A_13");
        }
        if (rule14Term(cardAccount)) {
            problems.add("CARD_A_14");
        }
        if (rule15Priority(cardAccount)) {
            problems.add("CARD_A_15");
        }
        if (rule16Score(cardAccount)) {
            problems.add("CARD_A_16");
        }
        if (rule17Attempts(cardAccount)) {
            problems.add("CARD_A_17");
        }
        if (rule18FeeAmount(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19RatePercent(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20LimitAmount(cardAccount)) {
            problems.add("CARD_A_20");
        }
        if (rule21Amount(cardAccount)) {
            problems.add("CARD_A_21");
        }
        if (rule22Term(cardAccount)) {
            problems.add("CARD_A_22");
        }
        if (rule23Priority(cardAccount)) {
            problems.add("CARD_A_23");
        }
        if (rule24Score(cardAccount)) {
            problems.add("CARD_A_24");
        }
        if (rule25Attempts(cardAccount)) {
            problems.add("CARD_A_25");
        }
        if (rule26FeeAmount(cardAccount)) {
            problems.add("CARD_A_26");
        }
        if (rule27RatePercent(cardAccount)) {
            problems.add("CARD_A_27");
        }
        if (rule28LimitAmount(cardAccount)) {
            problems.add("CARD_A_28");
        }
        if (rule29Amount(cardAccount)) {
            problems.add("CARD_A_29");
        }
        if (rule30Term(cardAccount)) {
            problems.add("CARD_A_30");
        }
        if (rule31Priority(cardAccount)) {
            problems.add("CARD_A_31");
        }
        if (rule32Score(cardAccount)) {
            problems.add("CARD_A_32");
        }
        if (rule33Attempts(cardAccount)) {
            problems.add("CARD_A_33");
        }
        if (rule34FeeAmount(cardAccount)) {
            problems.add("CARD_A_34");
        }
        if (rule35RatePercent(cardAccount)) {
            problems.add("CARD_A_35");
        }
        if (rule36LimitAmount(cardAccount)) {
            problems.add("CARD_A_36");
        }
        if (rule37Amount(cardAccount)) {
            problems.add("CARD_A_37");
        }
        if (rule38Term(cardAccount)) {
            problems.add("CARD_A_38");
        }
        if (rule39Priority(cardAccount)) {
            problems.add("CARD_A_39");
        }
        if (rule40Score(cardAccount)) {
            problems.add("CARD_A_40");
        }
        if (rule41Attempts(cardAccount)) {
            problems.add("CARD_A_41");
        }
        if (rule42FeeAmount(cardAccount)) {
            problems.add("CARD_A_42");
        }
        if (rule43RatePercent(cardAccount)) {
            problems.add("CARD_A_43");
        }
        if (rule44LimitAmount(cardAccount)) {
            problems.add("CARD_A_44");
        }
        if (rule45Amount(cardAccount)) {
            problems.add("CARD_A_45");
        }
        if (rule46Term(cardAccount)) {
            problems.add("CARD_A_46");
        }
        if (rule47Priority(cardAccount)) {
            problems.add("CARD_A_47");
        }
        if (rule48Score(cardAccount)) {
            problems.add("CARD_A_48");
        }
        if (rule49Attempts(cardAccount)) {
            problems.add("CARD_A_49");
        }
        if (rule50FeeAmount(cardAccount)) {
            problems.add("CARD_A_50");
        }
        if (rule51RatePercent(cardAccount)) {
            problems.add("CARD_A_51");
        }
        if (rule52LimitAmount(cardAccount)) {
            problems.add("CARD_A_52");
        }
        if (rule53Amount(cardAccount)) {
            problems.add("CARD_A_53");
        }
        if (rule54Term(cardAccount)) {
            problems.add("CARD_A_54");
        }
        if (rule55Priority(cardAccount)) {
            problems.add("CARD_A_55");
        }
        if (rule56Score(cardAccount)) {
            problems.add("CARD_A_56");
        }
        if (rule57Attempts(cardAccount)) {
            problems.add("CARD_A_57");
        }
        if (rule58FeeAmount(cardAccount)) {
            problems.add("CARD_A_58");
        }
        if (rule59RatePercent(cardAccount)) {
            problems.add("CARD_A_59");
        }
        if (rule60LimitAmount(cardAccount)) {
            problems.add("CARD_A_60");
        }
        if (rule61Amount(cardAccount)) {
            problems.add("CARD_A_61");
        }
        if (rule62Term(cardAccount)) {
            problems.add("CARD_A_62");
        }
        if (rule63Priority(cardAccount)) {
            problems.add("CARD_A_63");
        }
        if (rule64Score(cardAccount)) {
            problems.add("CARD_A_64");
        }
        if (rule65Attempts(cardAccount)) {
            problems.add("CARD_A_65");
        }
        if (rule66FeeAmount(cardAccount)) {
            problems.add("CARD_A_66");
        }
        if (rule67RatePercent(cardAccount)) {
            problems.add("CARD_A_67");
        }
        if (rule68LimitAmount(cardAccount)) {
            problems.add("CARD_A_68");
        }
        if (rule69Amount(cardAccount)) {
            problems.add("CARD_A_69");
        }
        if (rule70Term(cardAccount)) {
            problems.add("CARD_A_70");
        }
        if (rule71Priority(cardAccount)) {
            problems.add("CARD_A_71");
        }
        if (rule72Score(cardAccount)) {
            problems.add("CARD_A_72");
        }
        if (rule73Attempts(cardAccount)) {
            problems.add("CARD_A_73");
        }
        if (rule74FeeAmount(cardAccount)) {
            problems.add("CARD_A_74");
        }
        if (rule75RatePercent(cardAccount)) {
            problems.add("CARD_A_75");
        }
        if (rule76LimitAmount(cardAccount)) {
            problems.add("CARD_A_76");
        }
        if (rule77Amount(cardAccount)) {
            problems.add("CARD_A_77");
        }
        if (rule78Term(cardAccount)) {
            problems.add("CARD_A_78");
        }
        if (rule79Priority(cardAccount)) {
            problems.add("CARD_A_79");
        }
        if (rule80Score(cardAccount)) {
            problems.add("CARD_A_80");
        }
        if (rule81Attempts(cardAccount)) {
            problems.add("CARD_A_81");
        }
        if (rule82FeeAmount(cardAccount)) {
            problems.add("CARD_A_82");
        }
        if (rule83RatePercent(cardAccount)) {
            problems.add("CARD_A_83");
        }
        if (rule84LimitAmount(cardAccount)) {
            problems.add("CARD_A_84");
        }
        if (rule85Amount(cardAccount)) {
            problems.add("CARD_A_85");
        }
        if (rule86Term(cardAccount)) {
            problems.add("CARD_A_86");
        }
        if (rule87Priority(cardAccount)) {
            problems.add("CARD_A_87");
        }
        if (rule88Score(cardAccount)) {
            problems.add("CARD_A_88");
        }
        if (rule89Attempts(cardAccount)) {
            problems.add("CARD_A_89");
        }
        if (rule90FeeAmount(cardAccount)) {
            problems.add("CARD_A_90");
        }
        if (rule91RatePercent(cardAccount)) {
            problems.add("CARD_A_91");
        }
        if (rule92LimitAmount(cardAccount)) {
            problems.add("CARD_A_92");
        }
        if (rule93Amount(cardAccount)) {
            problems.add("CARD_A_93");
        }
        if (rule94Term(cardAccount)) {
            problems.add("CARD_A_94");
        }
        if (rule95Priority(cardAccount)) {
            problems.add("CARD_A_95");
        }
        if (rule96Score(cardAccount)) {
            problems.add("CARD_A_96");
        }
        if (rule97Attempts(cardAccount)) {
            problems.add("CARD_A_97");
        }
        return problems;
    }

    /** CARD_A_01: attempts > 26. */
    boolean rule1Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 26;
    }

    /** CARD_A_02: feeAmount >= 250. */
    boolean rule2FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_03: ratePercent < 15.96. */
    boolean rule3RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("15.96")) < 0;
    }

    /** CARD_A_04: limitAmount > 250. */
    boolean rule4LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_05: amount > 2500. */
    boolean rule5Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_06: term >= 18. */
    boolean rule6Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 18;
    }

    /** CARD_A_07: priority > 33. */
    boolean rule7Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 33;
    }

    /** CARD_A_08: score >= 6. */
    boolean rule8Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 6;
    }

    /** CARD_A_09: attempts > 22. */
    boolean rule9Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 22;
    }

    /** CARD_A_10: feeAmount >= 25000. */
    boolean rule10FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_11: ratePercent < 14.39. */
    boolean rule11RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("14.39")) < 0;
    }

    /** CARD_A_12: limitAmount >= 1000. */
    boolean rule12LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_13: amount > 2500. */
    boolean rule13Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_14: term > 3. */
    boolean rule14Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 3;
    }

    /** CARD_A_15: priority < 2. */
    boolean rule15Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 2;
    }

    /** CARD_A_16: score >= 21. */
    boolean rule16Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 21;
    }

    /** CARD_A_17: attempts > 35. */
    boolean rule17Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 35;
    }

    /** CARD_A_18: feeAmount < 2500. */
    boolean rule18FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_19: ratePercent >= 27.97. */
    boolean rule19RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("27.97")) >= 0;
    }

    /** CARD_A_20: limitAmount > 1000. */
    boolean rule20LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_21: amount > 500. */
    boolean rule21Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_22: term > 23. */
    boolean rule22Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 23;
    }

    /** CARD_A_23: priority < 2. */
    boolean rule23Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 2;
    }

    /** CARD_A_24: score >= 9. */
    boolean rule24Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 9;
    }

    /** CARD_A_25: attempts > 40. */
    boolean rule25Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 40;
    }

    /** CARD_A_26: feeAmount >= 250. */
    boolean rule26FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_27: ratePercent < 11.69. */
    boolean rule27RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("11.69")) < 0;
    }

    /** CARD_A_28: limitAmount > 1000. */
    boolean rule28LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_29: amount >= 1000. */
    boolean rule29Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_30: term >= 37. */
    boolean rule30Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 37;
    }

    /** CARD_A_31: priority < 20. */
    boolean rule31Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 20;
    }

    /** CARD_A_32: score < 24. */
    boolean rule32Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 24;
    }

    /** CARD_A_33: attempts >= 24. */
    boolean rule33Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 24;
    }

    /** CARD_A_34: feeAmount < 5000. */
    boolean rule34FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_35: ratePercent >= 25.68. */
    boolean rule35RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("25.68")) >= 0;
    }

    /** CARD_A_36: limitAmount >= 5000. */
    boolean rule36LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_37: amount > 5000. */
    boolean rule37Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_38: term < 26. */
    boolean rule38Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 26;
    }

    /** CARD_A_39: priority > 10. */
    boolean rule39Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 10;
    }

    /** CARD_A_40: score > 12. */
    boolean rule40Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 12;
    }

    /** CARD_A_41: attempts >= 8. */
    boolean rule41Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 8;
    }

    /** CARD_A_42: feeAmount >= 500. */
    boolean rule42FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_43: ratePercent < 13.39. */
    boolean rule43RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("13.39")) < 0;
    }

    /** CARD_A_44: limitAmount >= 500. */
    boolean rule44LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_45: amount < 5000. */
    boolean rule45Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_46: term < 17. */
    boolean rule46Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 17;
    }

    /** CARD_A_47: priority > 29. */
    boolean rule47Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 29;
    }

    /** CARD_A_48: score >= 27. */
    boolean rule48Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 27;
    }

    /** CARD_A_49: attempts >= 34. */
    boolean rule49Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 34;
    }

    /** CARD_A_50: feeAmount < 1000. */
    boolean rule50FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_51: ratePercent >= 6.69. */
    boolean rule51RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("6.69")) >= 0;
    }

    /** CARD_A_52: limitAmount < 500. */
    boolean rule52LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_53: amount >= 2500. */
    boolean rule53Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_54: term > 15. */
    boolean rule54Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 15;
    }

    /** CARD_A_55: priority > 23. */
    boolean rule55Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 23;
    }

    /** CARD_A_56: score >= 25. */
    boolean rule56Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 25;
    }

    /** CARD_A_57: attempts < 19. */
    boolean rule57Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 19;
    }

    /** CARD_A_58: feeAmount < 1000. */
    boolean rule58FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_59: ratePercent >= 25.01. */
    boolean rule59RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("25.01")) >= 0;
    }

    /** CARD_A_60: limitAmount > 250. */
    boolean rule60LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_61: amount >= 25000. */
    boolean rule61Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_62: term < 20. */
    boolean rule62Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 20;
    }

    /** CARD_A_63: priority > 4. */
    boolean rule63Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 4;
    }

    /** CARD_A_64: score > 21. */
    boolean rule64Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 21;
    }

    /** CARD_A_65: attempts < 29. */
    boolean rule65Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 29;
    }

    /** CARD_A_66: feeAmount >= 500. */
    boolean rule66FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_67: ratePercent >= 24.7. */
    boolean rule67RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("24.7")) >= 0;
    }

    /** CARD_A_68: limitAmount > 25000. */
    boolean rule68LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_A_69: amount > 250. */
    boolean rule69Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_70: term >= 23. */
    boolean rule70Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 23;
    }

    /** CARD_A_71: priority >= 14. */
    boolean rule71Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 14;
    }

    /** CARD_A_72: score > 29. */
    boolean rule72Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 29;
    }

    /** CARD_A_73: attempts < 23. */
    boolean rule73Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 23;
    }

    /** CARD_A_74: feeAmount >= 10000. */
    boolean rule74FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_75: ratePercent >= 28.68. */
    boolean rule75RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("28.68")) >= 0;
    }

    /** CARD_A_76: limitAmount < 1000. */
    boolean rule76LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_77: amount < 25000. */
    boolean rule77Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_78: term >= 6. */
    boolean rule78Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 6;
    }

    /** CARD_A_79: priority >= 14. */
    boolean rule79Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 14;
    }

    /** CARD_A_80: score > 17. */
    boolean rule80Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 17;
    }

    /** CARD_A_81: attempts < 33. */
    boolean rule81Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 33;
    }

    /** CARD_A_82: feeAmount < 500. */
    boolean rule82FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_83: ratePercent < 11.92. */
    boolean rule83RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("11.92")) < 0;
    }

    /** CARD_A_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_85: amount >= 500. */
    boolean rule85Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_86: term > 4. */
    boolean rule86Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 4;
    }

    /** CARD_A_87: priority < 20. */
    boolean rule87Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 20;
    }

    /** CARD_A_88: score > 14. */
    boolean rule88Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 14;
    }

    /** CARD_A_89: attempts >= 27. */
    boolean rule89Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 27;
    }

    /** CARD_A_90: feeAmount < 25000. */
    boolean rule90FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_91: ratePercent >= 14.76. */
    boolean rule91RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("14.76")) >= 0;
    }

    /** CARD_A_92: limitAmount > 500. */
    boolean rule92LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_93: amount >= 1000. */
    boolean rule93Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_94: term > 15. */
    boolean rule94Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 15;
    }

    /** CARD_A_95: priority > 16. */
    boolean rule95Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 16;
    }

    /** CARD_A_96: score >= 5. */
    boolean rule96Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 5;
    }

    /** CARD_A_97: attempts < 16. */
    boolean rule97Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 16;
    }
}
