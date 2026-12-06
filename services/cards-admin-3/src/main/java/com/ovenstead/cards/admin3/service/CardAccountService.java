package com.ovenstead.cards.admin3.service;

import com.ovenstead.cards.admin3.domain.CardAccount;
import com.ovenstead.cards.admin3.repository.CardAccountRepository;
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
        if (rule1Score(cardAccount)) {
            problems.add("CARD_A_01");
        }
        if (rule2Amount(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3Attempts(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4FeeAmount(cardAccount)) {
            problems.add("CARD_A_04");
        }
        if (rule5Term(cardAccount)) {
            problems.add("CARD_A_05");
        }
        if (rule6RatePercent(cardAccount)) {
            problems.add("CARD_A_06");
        }
        if (rule7LimitAmount(cardAccount)) {
            problems.add("CARD_A_07");
        }
        if (rule8Priority(cardAccount)) {
            problems.add("CARD_A_08");
        }
        if (rule9Score(cardAccount)) {
            problems.add("CARD_A_09");
        }
        if (rule10Amount(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11Attempts(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12FeeAmount(cardAccount)) {
            problems.add("CARD_A_12");
        }
        if (rule13Term(cardAccount)) {
            problems.add("CARD_A_13");
        }
        if (rule14RatePercent(cardAccount)) {
            problems.add("CARD_A_14");
        }
        if (rule15LimitAmount(cardAccount)) {
            problems.add("CARD_A_15");
        }
        if (rule16Priority(cardAccount)) {
            problems.add("CARD_A_16");
        }
        if (rule17Score(cardAccount)) {
            problems.add("CARD_A_17");
        }
        if (rule18Amount(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19Attempts(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20FeeAmount(cardAccount)) {
            problems.add("CARD_A_20");
        }
        if (rule21Term(cardAccount)) {
            problems.add("CARD_A_21");
        }
        if (rule22RatePercent(cardAccount)) {
            problems.add("CARD_A_22");
        }
        if (rule23LimitAmount(cardAccount)) {
            problems.add("CARD_A_23");
        }
        if (rule24Priority(cardAccount)) {
            problems.add("CARD_A_24");
        }
        if (rule25Score(cardAccount)) {
            problems.add("CARD_A_25");
        }
        if (rule26Amount(cardAccount)) {
            problems.add("CARD_A_26");
        }
        if (rule27Attempts(cardAccount)) {
            problems.add("CARD_A_27");
        }
        if (rule28FeeAmount(cardAccount)) {
            problems.add("CARD_A_28");
        }
        if (rule29Term(cardAccount)) {
            problems.add("CARD_A_29");
        }
        if (rule30RatePercent(cardAccount)) {
            problems.add("CARD_A_30");
        }
        if (rule31LimitAmount(cardAccount)) {
            problems.add("CARD_A_31");
        }
        if (rule32Priority(cardAccount)) {
            problems.add("CARD_A_32");
        }
        if (rule33Score(cardAccount)) {
            problems.add("CARD_A_33");
        }
        if (rule34Amount(cardAccount)) {
            problems.add("CARD_A_34");
        }
        if (rule35Attempts(cardAccount)) {
            problems.add("CARD_A_35");
        }
        if (rule36FeeAmount(cardAccount)) {
            problems.add("CARD_A_36");
        }
        if (rule37Term(cardAccount)) {
            problems.add("CARD_A_37");
        }
        if (rule38RatePercent(cardAccount)) {
            problems.add("CARD_A_38");
        }
        if (rule39LimitAmount(cardAccount)) {
            problems.add("CARD_A_39");
        }
        if (rule40Priority(cardAccount)) {
            problems.add("CARD_A_40");
        }
        if (rule41Score(cardAccount)) {
            problems.add("CARD_A_41");
        }
        if (rule42Amount(cardAccount)) {
            problems.add("CARD_A_42");
        }
        if (rule43Attempts(cardAccount)) {
            problems.add("CARD_A_43");
        }
        if (rule44FeeAmount(cardAccount)) {
            problems.add("CARD_A_44");
        }
        if (rule45Term(cardAccount)) {
            problems.add("CARD_A_45");
        }
        if (rule46RatePercent(cardAccount)) {
            problems.add("CARD_A_46");
        }
        if (rule47LimitAmount(cardAccount)) {
            problems.add("CARD_A_47");
        }
        if (rule48Priority(cardAccount)) {
            problems.add("CARD_A_48");
        }
        if (rule49Score(cardAccount)) {
            problems.add("CARD_A_49");
        }
        if (rule50Amount(cardAccount)) {
            problems.add("CARD_A_50");
        }
        if (rule51Attempts(cardAccount)) {
            problems.add("CARD_A_51");
        }
        if (rule52FeeAmount(cardAccount)) {
            problems.add("CARD_A_52");
        }
        if (rule53Term(cardAccount)) {
            problems.add("CARD_A_53");
        }
        if (rule54RatePercent(cardAccount)) {
            problems.add("CARD_A_54");
        }
        if (rule55LimitAmount(cardAccount)) {
            problems.add("CARD_A_55");
        }
        if (rule56Priority(cardAccount)) {
            problems.add("CARD_A_56");
        }
        if (rule57Score(cardAccount)) {
            problems.add("CARD_A_57");
        }
        if (rule58Amount(cardAccount)) {
            problems.add("CARD_A_58");
        }
        if (rule59Attempts(cardAccount)) {
            problems.add("CARD_A_59");
        }
        if (rule60FeeAmount(cardAccount)) {
            problems.add("CARD_A_60");
        }
        if (rule61Term(cardAccount)) {
            problems.add("CARD_A_61");
        }
        if (rule62RatePercent(cardAccount)) {
            problems.add("CARD_A_62");
        }
        if (rule63LimitAmount(cardAccount)) {
            problems.add("CARD_A_63");
        }
        if (rule64Priority(cardAccount)) {
            problems.add("CARD_A_64");
        }
        if (rule65Score(cardAccount)) {
            problems.add("CARD_A_65");
        }
        if (rule66Amount(cardAccount)) {
            problems.add("CARD_A_66");
        }
        if (rule67Attempts(cardAccount)) {
            problems.add("CARD_A_67");
        }
        if (rule68FeeAmount(cardAccount)) {
            problems.add("CARD_A_68");
        }
        if (rule69Term(cardAccount)) {
            problems.add("CARD_A_69");
        }
        if (rule70RatePercent(cardAccount)) {
            problems.add("CARD_A_70");
        }
        if (rule71LimitAmount(cardAccount)) {
            problems.add("CARD_A_71");
        }
        if (rule72Priority(cardAccount)) {
            problems.add("CARD_A_72");
        }
        if (rule73Score(cardAccount)) {
            problems.add("CARD_A_73");
        }
        if (rule74Amount(cardAccount)) {
            problems.add("CARD_A_74");
        }
        if (rule75Attempts(cardAccount)) {
            problems.add("CARD_A_75");
        }
        if (rule76FeeAmount(cardAccount)) {
            problems.add("CARD_A_76");
        }
        if (rule77Term(cardAccount)) {
            problems.add("CARD_A_77");
        }
        if (rule78RatePercent(cardAccount)) {
            problems.add("CARD_A_78");
        }
        if (rule79LimitAmount(cardAccount)) {
            problems.add("CARD_A_79");
        }
        if (rule80Priority(cardAccount)) {
            problems.add("CARD_A_80");
        }
        if (rule81Score(cardAccount)) {
            problems.add("CARD_A_81");
        }
        if (rule82Amount(cardAccount)) {
            problems.add("CARD_A_82");
        }
        if (rule83Attempts(cardAccount)) {
            problems.add("CARD_A_83");
        }
        if (rule84FeeAmount(cardAccount)) {
            problems.add("CARD_A_84");
        }
        if (rule85Term(cardAccount)) {
            problems.add("CARD_A_85");
        }
        if (rule86RatePercent(cardAccount)) {
            problems.add("CARD_A_86");
        }
        if (rule87LimitAmount(cardAccount)) {
            problems.add("CARD_A_87");
        }
        if (rule88Priority(cardAccount)) {
            problems.add("CARD_A_88");
        }
        if (rule89Score(cardAccount)) {
            problems.add("CARD_A_89");
        }
        if (rule90Amount(cardAccount)) {
            problems.add("CARD_A_90");
        }
        if (rule91Attempts(cardAccount)) {
            problems.add("CARD_A_91");
        }
        if (rule92FeeAmount(cardAccount)) {
            problems.add("CARD_A_92");
        }
        if (rule93Term(cardAccount)) {
            problems.add("CARD_A_93");
        }
        if (rule94RatePercent(cardAccount)) {
            problems.add("CARD_A_94");
        }
        if (rule95LimitAmount(cardAccount)) {
            problems.add("CARD_A_95");
        }
        if (rule96Priority(cardAccount)) {
            problems.add("CARD_A_96");
        }
        if (rule97Score(cardAccount)) {
            problems.add("CARD_A_97");
        }
        return problems;
    }

    /** CARD_A_01: score >= 38. */
    boolean rule1Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 38;
    }

    /** CARD_A_02: amount > 1000. */
    boolean rule2Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_03: attempts >= 6. */
    boolean rule3Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 6;
    }

    /** CARD_A_04: feeAmount >= 250. */
    boolean rule4FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_05: term < 9. */
    boolean rule5Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 9;
    }

    /** CARD_A_06: ratePercent < 20.97. */
    boolean rule6RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("20.97")) < 0;
    }

    /** CARD_A_07: limitAmount < 2500. */
    boolean rule7LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_08: priority >= 17. */
    boolean rule8Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 17;
    }

    /** CARD_A_09: score >= 7. */
    boolean rule9Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 7;
    }

    /** CARD_A_10: amount > 1000. */
    boolean rule10Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_11: attempts > 35. */
    boolean rule11Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 35;
    }

    /** CARD_A_12: feeAmount > 5000. */
    boolean rule12FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_13: term < 13. */
    boolean rule13Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 13;
    }

    /** CARD_A_14: ratePercent > 12.95. */
    boolean rule14RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("12.95")) > 0;
    }

    /** CARD_A_15: limitAmount >= 10000. */
    boolean rule15LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_16: priority > 15. */
    boolean rule16Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 15;
    }

    /** CARD_A_17: score >= 15. */
    boolean rule17Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 15;
    }

    /** CARD_A_18: amount > 250. */
    boolean rule18Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_19: attempts > 29. */
    boolean rule19Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 29;
    }

    /** CARD_A_20: feeAmount >= 1000. */
    boolean rule20FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_21: term >= 32. */
    boolean rule21Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 32;
    }

    /** CARD_A_22: ratePercent >= 18.32. */
    boolean rule22RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("18.32")) >= 0;
    }

    /** CARD_A_23: limitAmount >= 5000. */
    boolean rule23LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_24: priority < 28. */
    boolean rule24Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 28;
    }

    /** CARD_A_25: score < 38. */
    boolean rule25Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 38;
    }

    /** CARD_A_26: amount > 1000. */
    boolean rule26Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_27: attempts > 39. */
    boolean rule27Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 39;
    }

    /** CARD_A_28: feeAmount < 5000. */
    boolean rule28FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_29: term > 38. */
    boolean rule29Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 38;
    }

    /** CARD_A_30: ratePercent >= 9.03. */
    boolean rule30RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("9.03")) >= 0;
    }

    /** CARD_A_31: limitAmount > 250. */
    boolean rule31LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_32: priority >= 10. */
    boolean rule32Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 10;
    }

    /** CARD_A_33: score >= 7. */
    boolean rule33Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 7;
    }

    /** CARD_A_34: amount < 25000. */
    boolean rule34Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_35: attempts < 13. */
    boolean rule35Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 13;
    }

    /** CARD_A_36: feeAmount >= 250. */
    boolean rule36FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_37: term < 27. */
    boolean rule37Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 27;
    }

    /** CARD_A_38: ratePercent >= 23.91. */
    boolean rule38RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("23.91")) >= 0;
    }

    /** CARD_A_39: limitAmount > 25000. */
    boolean rule39LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_A_40: priority < 16. */
    boolean rule40Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 16;
    }

    /** CARD_A_41: score >= 23. */
    boolean rule41Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 23;
    }

    /** CARD_A_42: amount < 2500. */
    boolean rule42Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_43: attempts > 37. */
    boolean rule43Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 37;
    }

    /** CARD_A_44: feeAmount >= 25000. */
    boolean rule44FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_45: term < 3. */
    boolean rule45Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 3;
    }

    /** CARD_A_46: ratePercent < 10.31. */
    boolean rule46RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("10.31")) < 0;
    }

    /** CARD_A_47: limitAmount < 5000. */
    boolean rule47LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_48: priority > 36. */
    boolean rule48Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 36;
    }

    /** CARD_A_49: score >= 19. */
    boolean rule49Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 19;
    }

    /** CARD_A_50: amount < 5000. */
    boolean rule50Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_51: attempts < 26. */
    boolean rule51Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 26;
    }

    /** CARD_A_52: feeAmount > 1000. */
    boolean rule52FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_53: term >= 22. */
    boolean rule53Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 22;
    }

    /** CARD_A_54: ratePercent >= 15.35. */
    boolean rule54RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("15.35")) >= 0;
    }

    /** CARD_A_55: limitAmount < 10000. */
    boolean rule55LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_56: priority > 19. */
    boolean rule56Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 19;
    }

    /** CARD_A_57: score >= 5. */
    boolean rule57Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 5;
    }

    /** CARD_A_58: amount >= 500. */
    boolean rule58Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_59: attempts >= 27. */
    boolean rule59Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 27;
    }

    /** CARD_A_60: feeAmount > 5000. */
    boolean rule60FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_61: term > 6. */
    boolean rule61Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 6;
    }

    /** CARD_A_62: ratePercent >= 25.29. */
    boolean rule62RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("25.29")) >= 0;
    }

    /** CARD_A_63: limitAmount >= 1000. */
    boolean rule63LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_64: priority >= 15. */
    boolean rule64Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 15;
    }

    /** CARD_A_65: score < 29. */
    boolean rule65Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 29;
    }

    /** CARD_A_66: amount > 500. */
    boolean rule66Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_67: attempts >= 12. */
    boolean rule67Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 12;
    }

    /** CARD_A_68: feeAmount < 500. */
    boolean rule68FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_69: term >= 29. */
    boolean rule69Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 29;
    }

    /** CARD_A_70: ratePercent < 26.31. */
    boolean rule70RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("26.31")) < 0;
    }

    /** CARD_A_71: limitAmount < 500. */
    boolean rule71LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_72: priority >= 26. */
    boolean rule72Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 26;
    }

    /** CARD_A_73: score < 5. */
    boolean rule73Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 5;
    }

    /** CARD_A_74: amount < 25000. */
    boolean rule74Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_75: attempts < 2. */
    boolean rule75Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 2;
    }

    /** CARD_A_76: feeAmount > 2500. */
    boolean rule76FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_77: term < 40. */
    boolean rule77Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 40;
    }

    /** CARD_A_78: ratePercent < 12.8. */
    boolean rule78RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("12.8")) < 0;
    }

    /** CARD_A_79: limitAmount >= 1000. */
    boolean rule79LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_80: priority > 28. */
    boolean rule80Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 28;
    }

    /** CARD_A_81: score >= 34. */
    boolean rule81Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 34;
    }

    /** CARD_A_82: amount >= 250. */
    boolean rule82Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_83: attempts > 2. */
    boolean rule83Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 2;
    }

    /** CARD_A_84: feeAmount >= 2500. */
    boolean rule84FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_85: term >= 13. */
    boolean rule85Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 13;
    }

    /** CARD_A_86: ratePercent < 23.71. */
    boolean rule86RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("23.71")) < 0;
    }

    /** CARD_A_87: limitAmount > 250. */
    boolean rule87LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_88: priority < 20. */
    boolean rule88Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 20;
    }

    /** CARD_A_89: score > 38. */
    boolean rule89Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 38;
    }

    /** CARD_A_90: amount > 250. */
    boolean rule90Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_91: attempts < 34. */
    boolean rule91Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 34;
    }

    /** CARD_A_92: feeAmount >= 10000. */
    boolean rule92FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_93: term > 24. */
    boolean rule93Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 24;
    }

    /** CARD_A_94: ratePercent < 18.06. */
    boolean rule94RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("18.06")) < 0;
    }

    /** CARD_A_95: limitAmount > 250. */
    boolean rule95LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_96: priority > 34. */
    boolean rule96Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 34;
    }

    /** CARD_A_97: score >= 30. */
    boolean rule97Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 30;
    }
}
