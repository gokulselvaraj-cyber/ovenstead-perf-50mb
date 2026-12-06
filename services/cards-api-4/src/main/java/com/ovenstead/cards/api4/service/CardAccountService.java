package com.ovenstead.cards.api4.service;

import com.ovenstead.cards.api4.domain.CardAccount;
import com.ovenstead.cards.api4.repository.CardAccountRepository;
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
        if (rule2LimitAmount(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3FeeAmount(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4RatePercent(cardAccount)) {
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
        if (rule10LimitAmount(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11FeeAmount(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12RatePercent(cardAccount)) {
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
        if (rule18LimitAmount(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19FeeAmount(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20RatePercent(cardAccount)) {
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
        if (rule26LimitAmount(cardAccount)) {
            problems.add("CARD_A_26");
        }
        if (rule27FeeAmount(cardAccount)) {
            problems.add("CARD_A_27");
        }
        if (rule28RatePercent(cardAccount)) {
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
        if (rule34LimitAmount(cardAccount)) {
            problems.add("CARD_A_34");
        }
        if (rule35FeeAmount(cardAccount)) {
            problems.add("CARD_A_35");
        }
        if (rule36RatePercent(cardAccount)) {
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
        if (rule42LimitAmount(cardAccount)) {
            problems.add("CARD_A_42");
        }
        if (rule43FeeAmount(cardAccount)) {
            problems.add("CARD_A_43");
        }
        if (rule44RatePercent(cardAccount)) {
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
        if (rule50LimitAmount(cardAccount)) {
            problems.add("CARD_A_50");
        }
        if (rule51FeeAmount(cardAccount)) {
            problems.add("CARD_A_51");
        }
        if (rule52RatePercent(cardAccount)) {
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
        if (rule58LimitAmount(cardAccount)) {
            problems.add("CARD_A_58");
        }
        if (rule59FeeAmount(cardAccount)) {
            problems.add("CARD_A_59");
        }
        if (rule60RatePercent(cardAccount)) {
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
        if (rule66LimitAmount(cardAccount)) {
            problems.add("CARD_A_66");
        }
        if (rule67FeeAmount(cardAccount)) {
            problems.add("CARD_A_67");
        }
        if (rule68RatePercent(cardAccount)) {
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
        if (rule74LimitAmount(cardAccount)) {
            problems.add("CARD_A_74");
        }
        if (rule75FeeAmount(cardAccount)) {
            problems.add("CARD_A_75");
        }
        if (rule76RatePercent(cardAccount)) {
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
        if (rule82LimitAmount(cardAccount)) {
            problems.add("CARD_A_82");
        }
        if (rule83FeeAmount(cardAccount)) {
            problems.add("CARD_A_83");
        }
        if (rule84RatePercent(cardAccount)) {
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
        if (rule90LimitAmount(cardAccount)) {
            problems.add("CARD_A_90");
        }
        if (rule91FeeAmount(cardAccount)) {
            problems.add("CARD_A_91");
        }
        if (rule92RatePercent(cardAccount)) {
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
        if (rule98LimitAmount(cardAccount)) {
            problems.add("CARD_A_98");
        }
        return problems;
    }

    /** CARD_A_01: attempts < 22. */
    boolean rule1Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 22;
    }

    /** CARD_A_02: limitAmount < 25000. */
    boolean rule2LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_03: feeAmount < 500. */
    boolean rule3FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_04: ratePercent > 26.1. */
    boolean rule4RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("26.1")) > 0;
    }

    /** CARD_A_05: amount < 500. */
    boolean rule5Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_06: term > 10. */
    boolean rule6Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 10;
    }

    /** CARD_A_07: priority > 20. */
    boolean rule7Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 20;
    }

    /** CARD_A_08: score >= 18. */
    boolean rule8Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 18;
    }

    /** CARD_A_09: attempts < 31. */
    boolean rule9Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 31;
    }

    /** CARD_A_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_11: feeAmount < 25000. */
    boolean rule11FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_12: ratePercent < 12.79. */
    boolean rule12RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("12.79")) < 0;
    }

    /** CARD_A_13: amount < 10000. */
    boolean rule13Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_14: term > 15. */
    boolean rule14Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 15;
    }

    /** CARD_A_15: priority >= 19. */
    boolean rule15Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 19;
    }

    /** CARD_A_16: score >= 28. */
    boolean rule16Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 28;
    }

    /** CARD_A_17: attempts > 10. */
    boolean rule17Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 10;
    }

    /** CARD_A_18: limitAmount >= 250. */
    boolean rule18LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_19: feeAmount >= 10000. */
    boolean rule19FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_20: ratePercent >= 4.35. */
    boolean rule20RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("4.35")) >= 0;
    }

    /** CARD_A_21: amount > 2500. */
    boolean rule21Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_22: term > 32. */
    boolean rule22Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 32;
    }

    /** CARD_A_23: priority < 24. */
    boolean rule23Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 24;
    }

    /** CARD_A_24: score >= 27. */
    boolean rule24Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 27;
    }

    /** CARD_A_25: attempts >= 4. */
    boolean rule25Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 4;
    }

    /** CARD_A_26: limitAmount > 250. */
    boolean rule26LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_27: feeAmount < 500. */
    boolean rule27FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_28: ratePercent >= 12.27. */
    boolean rule28RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("12.27")) >= 0;
    }

    /** CARD_A_29: amount >= 2500. */
    boolean rule29Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_30: term > 4. */
    boolean rule30Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 4;
    }

    /** CARD_A_31: priority >= 31. */
    boolean rule31Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 31;
    }

    /** CARD_A_32: score >= 19. */
    boolean rule32Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 19;
    }

    /** CARD_A_33: attempts >= 13. */
    boolean rule33Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 13;
    }

    /** CARD_A_34: limitAmount >= 500. */
    boolean rule34LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_35: feeAmount > 2500. */
    boolean rule35FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_36: ratePercent > 29.22. */
    boolean rule36RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("29.22")) > 0;
    }

    /** CARD_A_37: amount < 5000. */
    boolean rule37Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_38: term >= 25. */
    boolean rule38Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 25;
    }

    /** CARD_A_39: priority < 36. */
    boolean rule39Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 36;
    }

    /** CARD_A_40: score >= 34. */
    boolean rule40Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 34;
    }

    /** CARD_A_41: attempts < 12. */
    boolean rule41Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 12;
    }

    /** CARD_A_42: limitAmount >= 2500. */
    boolean rule42LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_43: feeAmount > 25000. */
    boolean rule43FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_A_44: ratePercent > 27.41. */
    boolean rule44RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("27.41")) > 0;
    }

    /** CARD_A_45: amount > 500. */
    boolean rule45Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_46: term >= 3. */
    boolean rule46Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 3;
    }

    /** CARD_A_47: priority < 19. */
    boolean rule47Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 19;
    }

    /** CARD_A_48: score > 28. */
    boolean rule48Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 28;
    }

    /** CARD_A_49: attempts > 21. */
    boolean rule49Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 21;
    }

    /** CARD_A_50: limitAmount > 500. */
    boolean rule50LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_51: feeAmount > 25000. */
    boolean rule51FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_A_52: ratePercent > 29.1. */
    boolean rule52RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("29.1")) > 0;
    }

    /** CARD_A_53: amount < 500. */
    boolean rule53Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_54: term > 33. */
    boolean rule54Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 33;
    }

    /** CARD_A_55: priority > 19. */
    boolean rule55Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 19;
    }

    /** CARD_A_56: score > 19. */
    boolean rule56Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 19;
    }

    /** CARD_A_57: attempts >= 15. */
    boolean rule57Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 15;
    }

    /** CARD_A_58: limitAmount > 2500. */
    boolean rule58LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_59: feeAmount >= 250. */
    boolean rule59FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_60: ratePercent > 9.17. */
    boolean rule60RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("9.17")) > 0;
    }

    /** CARD_A_61: amount < 500. */
    boolean rule61Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_62: term > 38. */
    boolean rule62Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 38;
    }

    /** CARD_A_63: priority < 31. */
    boolean rule63Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 31;
    }

    /** CARD_A_64: score < 19. */
    boolean rule64Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 19;
    }

    /** CARD_A_65: attempts > 11. */
    boolean rule65Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 11;
    }

    /** CARD_A_66: limitAmount > 5000. */
    boolean rule66LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_67: feeAmount >= 250. */
    boolean rule67FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_68: ratePercent < 29.77. */
    boolean rule68RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("29.77")) < 0;
    }

    /** CARD_A_69: amount > 2500. */
    boolean rule69Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_70: term > 5. */
    boolean rule70Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 5;
    }

    /** CARD_A_71: priority > 17. */
    boolean rule71Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 17;
    }

    /** CARD_A_72: score >= 20. */
    boolean rule72Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 20;
    }

    /** CARD_A_73: attempts < 21. */
    boolean rule73Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 21;
    }

    /** CARD_A_74: limitAmount < 25000. */
    boolean rule74LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_75: feeAmount > 500. */
    boolean rule75FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_76: ratePercent < 7.86. */
    boolean rule76RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("7.86")) < 0;
    }

    /** CARD_A_77: amount > 5000. */
    boolean rule77Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_78: term > 6. */
    boolean rule78Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 6;
    }

    /** CARD_A_79: priority < 14. */
    boolean rule79Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 14;
    }

    /** CARD_A_80: score >= 9. */
    boolean rule80Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 9;
    }

    /** CARD_A_81: attempts >= 24. */
    boolean rule81Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 24;
    }

    /** CARD_A_82: limitAmount < 2500. */
    boolean rule82LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_83: feeAmount >= 1000. */
    boolean rule83FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_84: ratePercent >= 21.92. */
    boolean rule84RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("21.92")) >= 0;
    }

    /** CARD_A_85: amount >= 2500. */
    boolean rule85Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_86: term >= 18. */
    boolean rule86Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 18;
    }

    /** CARD_A_87: priority > 8. */
    boolean rule87Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 8;
    }

    /** CARD_A_88: score >= 9. */
    boolean rule88Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 9;
    }

    /** CARD_A_89: attempts > 24. */
    boolean rule89Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 24;
    }

    /** CARD_A_90: limitAmount >= 5000. */
    boolean rule90LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_91: feeAmount > 1000. */
    boolean rule91FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_92: ratePercent >= 8.37. */
    boolean rule92RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("8.37")) >= 0;
    }

    /** CARD_A_93: amount >= 250. */
    boolean rule93Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_94: term >= 7. */
    boolean rule94Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 7;
    }

    /** CARD_A_95: priority >= 15. */
    boolean rule95Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 15;
    }

    /** CARD_A_96: score > 25. */
    boolean rule96Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 25;
    }

    /** CARD_A_97: attempts > 11. */
    boolean rule97Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 11;
    }

    /** CARD_A_98: limitAmount < 25000. */
    boolean rule98LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}
