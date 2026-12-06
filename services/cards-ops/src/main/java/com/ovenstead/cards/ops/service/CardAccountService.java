package com.ovenstead.cards.ops.service;

import com.ovenstead.cards.ops.domain.CardAccount;
import com.ovenstead.cards.ops.repository.CardAccountRepository;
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
        if (rule1RatePercent(cardAccount)) {
            problems.add("CARD_A_01");
        }
        if (rule2Priority(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3FeeAmount(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4Attempts(cardAccount)) {
            problems.add("CARD_A_04");
        }
        if (rule5LimitAmount(cardAccount)) {
            problems.add("CARD_A_05");
        }
        if (rule6Term(cardAccount)) {
            problems.add("CARD_A_06");
        }
        if (rule7Amount(cardAccount)) {
            problems.add("CARD_A_07");
        }
        if (rule8Score(cardAccount)) {
            problems.add("CARD_A_08");
        }
        if (rule9RatePercent(cardAccount)) {
            problems.add("CARD_A_09");
        }
        if (rule10Priority(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11FeeAmount(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12Attempts(cardAccount)) {
            problems.add("CARD_A_12");
        }
        if (rule13LimitAmount(cardAccount)) {
            problems.add("CARD_A_13");
        }
        if (rule14Term(cardAccount)) {
            problems.add("CARD_A_14");
        }
        if (rule15Amount(cardAccount)) {
            problems.add("CARD_A_15");
        }
        if (rule16Score(cardAccount)) {
            problems.add("CARD_A_16");
        }
        if (rule17RatePercent(cardAccount)) {
            problems.add("CARD_A_17");
        }
        if (rule18Priority(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19FeeAmount(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20Attempts(cardAccount)) {
            problems.add("CARD_A_20");
        }
        if (rule21LimitAmount(cardAccount)) {
            problems.add("CARD_A_21");
        }
        if (rule22Term(cardAccount)) {
            problems.add("CARD_A_22");
        }
        if (rule23Amount(cardAccount)) {
            problems.add("CARD_A_23");
        }
        if (rule24Score(cardAccount)) {
            problems.add("CARD_A_24");
        }
        if (rule25RatePercent(cardAccount)) {
            problems.add("CARD_A_25");
        }
        if (rule26Priority(cardAccount)) {
            problems.add("CARD_A_26");
        }
        if (rule27FeeAmount(cardAccount)) {
            problems.add("CARD_A_27");
        }
        if (rule28Attempts(cardAccount)) {
            problems.add("CARD_A_28");
        }
        if (rule29LimitAmount(cardAccount)) {
            problems.add("CARD_A_29");
        }
        if (rule30Term(cardAccount)) {
            problems.add("CARD_A_30");
        }
        if (rule31Amount(cardAccount)) {
            problems.add("CARD_A_31");
        }
        if (rule32Score(cardAccount)) {
            problems.add("CARD_A_32");
        }
        if (rule33RatePercent(cardAccount)) {
            problems.add("CARD_A_33");
        }
        if (rule34Priority(cardAccount)) {
            problems.add("CARD_A_34");
        }
        if (rule35FeeAmount(cardAccount)) {
            problems.add("CARD_A_35");
        }
        if (rule36Attempts(cardAccount)) {
            problems.add("CARD_A_36");
        }
        if (rule37LimitAmount(cardAccount)) {
            problems.add("CARD_A_37");
        }
        if (rule38Term(cardAccount)) {
            problems.add("CARD_A_38");
        }
        if (rule39Amount(cardAccount)) {
            problems.add("CARD_A_39");
        }
        if (rule40Score(cardAccount)) {
            problems.add("CARD_A_40");
        }
        if (rule41RatePercent(cardAccount)) {
            problems.add("CARD_A_41");
        }
        if (rule42Priority(cardAccount)) {
            problems.add("CARD_A_42");
        }
        if (rule43FeeAmount(cardAccount)) {
            problems.add("CARD_A_43");
        }
        if (rule44Attempts(cardAccount)) {
            problems.add("CARD_A_44");
        }
        if (rule45LimitAmount(cardAccount)) {
            problems.add("CARD_A_45");
        }
        if (rule46Term(cardAccount)) {
            problems.add("CARD_A_46");
        }
        if (rule47Amount(cardAccount)) {
            problems.add("CARD_A_47");
        }
        if (rule48Score(cardAccount)) {
            problems.add("CARD_A_48");
        }
        if (rule49RatePercent(cardAccount)) {
            problems.add("CARD_A_49");
        }
        if (rule50Priority(cardAccount)) {
            problems.add("CARD_A_50");
        }
        if (rule51FeeAmount(cardAccount)) {
            problems.add("CARD_A_51");
        }
        if (rule52Attempts(cardAccount)) {
            problems.add("CARD_A_52");
        }
        if (rule53LimitAmount(cardAccount)) {
            problems.add("CARD_A_53");
        }
        if (rule54Term(cardAccount)) {
            problems.add("CARD_A_54");
        }
        if (rule55Amount(cardAccount)) {
            problems.add("CARD_A_55");
        }
        if (rule56Score(cardAccount)) {
            problems.add("CARD_A_56");
        }
        if (rule57RatePercent(cardAccount)) {
            problems.add("CARD_A_57");
        }
        if (rule58Priority(cardAccount)) {
            problems.add("CARD_A_58");
        }
        if (rule59FeeAmount(cardAccount)) {
            problems.add("CARD_A_59");
        }
        if (rule60Attempts(cardAccount)) {
            problems.add("CARD_A_60");
        }
        if (rule61LimitAmount(cardAccount)) {
            problems.add("CARD_A_61");
        }
        if (rule62Term(cardAccount)) {
            problems.add("CARD_A_62");
        }
        if (rule63Amount(cardAccount)) {
            problems.add("CARD_A_63");
        }
        if (rule64Score(cardAccount)) {
            problems.add("CARD_A_64");
        }
        if (rule65RatePercent(cardAccount)) {
            problems.add("CARD_A_65");
        }
        if (rule66Priority(cardAccount)) {
            problems.add("CARD_A_66");
        }
        if (rule67FeeAmount(cardAccount)) {
            problems.add("CARD_A_67");
        }
        if (rule68Attempts(cardAccount)) {
            problems.add("CARD_A_68");
        }
        if (rule69LimitAmount(cardAccount)) {
            problems.add("CARD_A_69");
        }
        if (rule70Term(cardAccount)) {
            problems.add("CARD_A_70");
        }
        if (rule71Amount(cardAccount)) {
            problems.add("CARD_A_71");
        }
        if (rule72Score(cardAccount)) {
            problems.add("CARD_A_72");
        }
        if (rule73RatePercent(cardAccount)) {
            problems.add("CARD_A_73");
        }
        if (rule74Priority(cardAccount)) {
            problems.add("CARD_A_74");
        }
        if (rule75FeeAmount(cardAccount)) {
            problems.add("CARD_A_75");
        }
        if (rule76Attempts(cardAccount)) {
            problems.add("CARD_A_76");
        }
        if (rule77LimitAmount(cardAccount)) {
            problems.add("CARD_A_77");
        }
        if (rule78Term(cardAccount)) {
            problems.add("CARD_A_78");
        }
        if (rule79Amount(cardAccount)) {
            problems.add("CARD_A_79");
        }
        if (rule80Score(cardAccount)) {
            problems.add("CARD_A_80");
        }
        if (rule81RatePercent(cardAccount)) {
            problems.add("CARD_A_81");
        }
        if (rule82Priority(cardAccount)) {
            problems.add("CARD_A_82");
        }
        if (rule83FeeAmount(cardAccount)) {
            problems.add("CARD_A_83");
        }
        if (rule84Attempts(cardAccount)) {
            problems.add("CARD_A_84");
        }
        if (rule85LimitAmount(cardAccount)) {
            problems.add("CARD_A_85");
        }
        if (rule86Term(cardAccount)) {
            problems.add("CARD_A_86");
        }
        if (rule87Amount(cardAccount)) {
            problems.add("CARD_A_87");
        }
        if (rule88Score(cardAccount)) {
            problems.add("CARD_A_88");
        }
        if (rule89RatePercent(cardAccount)) {
            problems.add("CARD_A_89");
        }
        if (rule90Priority(cardAccount)) {
            problems.add("CARD_A_90");
        }
        if (rule91FeeAmount(cardAccount)) {
            problems.add("CARD_A_91");
        }
        if (rule92Attempts(cardAccount)) {
            problems.add("CARD_A_92");
        }
        if (rule93LimitAmount(cardAccount)) {
            problems.add("CARD_A_93");
        }
        if (rule94Term(cardAccount)) {
            problems.add("CARD_A_94");
        }
        if (rule95Amount(cardAccount)) {
            problems.add("CARD_A_95");
        }
        if (rule96Score(cardAccount)) {
            problems.add("CARD_A_96");
        }
        if (rule97RatePercent(cardAccount)) {
            problems.add("CARD_A_97");
        }
        if (rule98Priority(cardAccount)) {
            problems.add("CARD_A_98");
        }
        return problems;
    }

    /** CARD_A_01: ratePercent >= 7.8. */
    boolean rule1RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("7.8")) >= 0;
    }

    /** CARD_A_02: priority < 29. */
    boolean rule2Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 29;
    }

    /** CARD_A_03: feeAmount < 5000. */
    boolean rule3FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_A_04: attempts < 4. */
    boolean rule4Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 4;
    }

    /** CARD_A_05: limitAmount > 1000. */
    boolean rule5LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_06: term >= 38. */
    boolean rule6Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 38;
    }

    /** CARD_A_07: amount > 500. */
    boolean rule7Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_08: score > 20. */
    boolean rule8Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 20;
    }

    /** CARD_A_09: ratePercent > 15.73. */
    boolean rule9RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("15.73")) > 0;
    }

    /** CARD_A_10: priority > 22. */
    boolean rule10Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 22;
    }

    /** CARD_A_11: feeAmount >= 10000. */
    boolean rule11FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_12: attempts >= 22. */
    boolean rule12Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 22;
    }

    /** CARD_A_13: limitAmount > 1000. */
    boolean rule13LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_14: term < 12. */
    boolean rule14Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 12;
    }

    /** CARD_A_15: amount < 25000. */
    boolean rule15Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_16: score >= 35. */
    boolean rule16Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 35;
    }

    /** CARD_A_17: ratePercent < 6.19. */
    boolean rule17RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("6.19")) < 0;
    }

    /** CARD_A_18: priority > 6. */
    boolean rule18Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 6;
    }

    /** CARD_A_19: feeAmount > 10000. */
    boolean rule19FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_A_20: attempts < 20. */
    boolean rule20Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 20;
    }

    /** CARD_A_21: limitAmount < 10000. */
    boolean rule21LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_22: term >= 32. */
    boolean rule22Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 32;
    }

    /** CARD_A_23: amount > 1000. */
    boolean rule23Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_24: score >= 2. */
    boolean rule24Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 2;
    }

    /** CARD_A_25: ratePercent > 21.65. */
    boolean rule25RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("21.65")) > 0;
    }

    /** CARD_A_26: priority >= 4. */
    boolean rule26Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 4;
    }

    /** CARD_A_27: feeAmount >= 1000. */
    boolean rule27FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_28: attempts < 30. */
    boolean rule28Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 30;
    }

    /** CARD_A_29: limitAmount >= 2500. */
    boolean rule29LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_30: term >= 36. */
    boolean rule30Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 36;
    }

    /** CARD_A_31: amount < 250. */
    boolean rule31Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_A_32: score < 7. */
    boolean rule32Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 7;
    }

    /** CARD_A_33: ratePercent > 20.74. */
    boolean rule33RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("20.74")) > 0;
    }

    /** CARD_A_34: priority >= 15. */
    boolean rule34Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 15;
    }

    /** CARD_A_35: feeAmount < 25000. */
    boolean rule35FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_36: attempts < 16. */
    boolean rule36Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 16;
    }

    /** CARD_A_37: limitAmount >= 10000. */
    boolean rule37LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_38: term < 11. */
    boolean rule38Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 11;
    }

    /** CARD_A_39: amount < 1000. */
    boolean rule39Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_40: score > 4. */
    boolean rule40Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 4;
    }

    /** CARD_A_41: ratePercent < 21.49. */
    boolean rule41RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("21.49")) < 0;
    }

    /** CARD_A_42: priority < 27. */
    boolean rule42Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 27;
    }

    /** CARD_A_43: feeAmount >= 5000. */
    boolean rule43FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_44: attempts > 19. */
    boolean rule44Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 19;
    }

    /** CARD_A_45: limitAmount >= 5000. */
    boolean rule45LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_46: term >= 4. */
    boolean rule46Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 4;
    }

    /** CARD_A_47: amount > 25000. */
    boolean rule47Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_A_48: score < 27. */
    boolean rule48Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 27;
    }

    /** CARD_A_49: ratePercent >= 22.13. */
    boolean rule49RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("22.13")) >= 0;
    }

    /** CARD_A_50: priority >= 9. */
    boolean rule50Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 9;
    }

    /** CARD_A_51: feeAmount < 2500. */
    boolean rule51FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_52: attempts < 33. */
    boolean rule52Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 33;
    }

    /** CARD_A_53: limitAmount >= 500. */
    boolean rule53LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_54: term > 11. */
    boolean rule54Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 11;
    }

    /** CARD_A_55: amount < 10000. */
    boolean rule55Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_56: score >= 37. */
    boolean rule56Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 37;
    }

    /** CARD_A_57: ratePercent > 4.75. */
    boolean rule57RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("4.75")) > 0;
    }

    /** CARD_A_58: priority > 20. */
    boolean rule58Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 20;
    }

    /** CARD_A_59: feeAmount < 2500. */
    boolean rule59FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_60: attempts >= 33. */
    boolean rule60Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 33;
    }

    /** CARD_A_61: limitAmount > 250. */
    boolean rule61LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_62: term >= 29. */
    boolean rule62Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 29;
    }

    /** CARD_A_63: amount > 10000. */
    boolean rule63Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_A_64: score >= 38. */
    boolean rule64Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 38;
    }

    /** CARD_A_65: ratePercent >= 21.95. */
    boolean rule65RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("21.95")) >= 0;
    }

    /** CARD_A_66: priority < 16. */
    boolean rule66Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 16;
    }

    /** CARD_A_67: feeAmount < 10000. */
    boolean rule67FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_68: attempts >= 28. */
    boolean rule68Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 28;
    }

    /** CARD_A_69: limitAmount < 500. */
    boolean rule69LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_70: term >= 24. */
    boolean rule70Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 24;
    }

    /** CARD_A_71: amount >= 25000. */
    boolean rule71Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_72: score >= 22. */
    boolean rule72Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 22;
    }

    /** CARD_A_73: ratePercent >= 16.65. */
    boolean rule73RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("16.65")) >= 0;
    }

    /** CARD_A_74: priority >= 14. */
    boolean rule74Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 14;
    }

    /** CARD_A_75: feeAmount < 10000. */
    boolean rule75FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_76: attempts < 30. */
    boolean rule76Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 30;
    }

    /** CARD_A_77: limitAmount >= 1000. */
    boolean rule77LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_78: term >= 4. */
    boolean rule78Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 4;
    }

    /** CARD_A_79: amount > 500. */
    boolean rule79Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_A_80: score >= 17. */
    boolean rule80Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 17;
    }

    /** CARD_A_81: ratePercent > 27.75. */
    boolean rule81RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("27.75")) > 0;
    }

    /** CARD_A_82: priority > 12. */
    boolean rule82Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 12;
    }

    /** CARD_A_83: feeAmount < 10000. */
    boolean rule83FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_84: attempts > 8. */
    boolean rule84Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 8;
    }

    /** CARD_A_85: limitAmount >= 250. */
    boolean rule85LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_A_86: term > 7. */
    boolean rule86Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 7;
    }

    /** CARD_A_87: amount > 250. */
    boolean rule87Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_88: score < 14. */
    boolean rule88Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 14;
    }

    /** CARD_A_89: ratePercent < 5.09. */
    boolean rule89RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("5.09")) < 0;
    }

    /** CARD_A_90: priority > 16. */
    boolean rule90Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 16;
    }

    /** CARD_A_91: feeAmount < 2500. */
    boolean rule91FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_92: attempts < 13. */
    boolean rule92Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 13;
    }

    /** CARD_A_93: limitAmount < 1000. */
    boolean rule93LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_94: term < 30. */
    boolean rule94Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 30;
    }

    /** CARD_A_95: amount < 500. */
    boolean rule95Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_96: score > 6. */
    boolean rule96Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 6;
    }

    /** CARD_A_97: ratePercent > 19.1. */
    boolean rule97RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("19.1")) > 0;
    }

    /** CARD_A_98: priority > 28. */
    boolean rule98Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 28;
    }
}
