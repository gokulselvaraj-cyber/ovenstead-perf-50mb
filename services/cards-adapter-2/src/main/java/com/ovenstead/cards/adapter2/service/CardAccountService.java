package com.ovenstead.cards.adapter2.service;

import com.ovenstead.cards.adapter2.domain.CardAccount;
import com.ovenstead.cards.adapter2.repository.CardAccountRepository;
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
        if (rule2FeeAmount(cardAccount)) {
            problems.add("CARD_A_02");
        }
        if (rule3Priority(cardAccount)) {
            problems.add("CARD_A_03");
        }
        if (rule4Term(cardAccount)) {
            problems.add("CARD_A_04");
        }
        if (rule5LimitAmount(cardAccount)) {
            problems.add("CARD_A_05");
        }
        if (rule6Amount(cardAccount)) {
            problems.add("CARD_A_06");
        }
        if (rule7Score(cardAccount)) {
            problems.add("CARD_A_07");
        }
        if (rule8Attempts(cardAccount)) {
            problems.add("CARD_A_08");
        }
        if (rule9RatePercent(cardAccount)) {
            problems.add("CARD_A_09");
        }
        if (rule10FeeAmount(cardAccount)) {
            problems.add("CARD_A_10");
        }
        if (rule11Priority(cardAccount)) {
            problems.add("CARD_A_11");
        }
        if (rule12Term(cardAccount)) {
            problems.add("CARD_A_12");
        }
        if (rule13LimitAmount(cardAccount)) {
            problems.add("CARD_A_13");
        }
        if (rule14Amount(cardAccount)) {
            problems.add("CARD_A_14");
        }
        if (rule15Score(cardAccount)) {
            problems.add("CARD_A_15");
        }
        if (rule16Attempts(cardAccount)) {
            problems.add("CARD_A_16");
        }
        if (rule17RatePercent(cardAccount)) {
            problems.add("CARD_A_17");
        }
        if (rule18FeeAmount(cardAccount)) {
            problems.add("CARD_A_18");
        }
        if (rule19Priority(cardAccount)) {
            problems.add("CARD_A_19");
        }
        if (rule20Term(cardAccount)) {
            problems.add("CARD_A_20");
        }
        if (rule21LimitAmount(cardAccount)) {
            problems.add("CARD_A_21");
        }
        if (rule22Amount(cardAccount)) {
            problems.add("CARD_A_22");
        }
        if (rule23Score(cardAccount)) {
            problems.add("CARD_A_23");
        }
        if (rule24Attempts(cardAccount)) {
            problems.add("CARD_A_24");
        }
        if (rule25RatePercent(cardAccount)) {
            problems.add("CARD_A_25");
        }
        if (rule26FeeAmount(cardAccount)) {
            problems.add("CARD_A_26");
        }
        if (rule27Priority(cardAccount)) {
            problems.add("CARD_A_27");
        }
        if (rule28Term(cardAccount)) {
            problems.add("CARD_A_28");
        }
        if (rule29LimitAmount(cardAccount)) {
            problems.add("CARD_A_29");
        }
        if (rule30Amount(cardAccount)) {
            problems.add("CARD_A_30");
        }
        if (rule31Score(cardAccount)) {
            problems.add("CARD_A_31");
        }
        if (rule32Attempts(cardAccount)) {
            problems.add("CARD_A_32");
        }
        if (rule33RatePercent(cardAccount)) {
            problems.add("CARD_A_33");
        }
        if (rule34FeeAmount(cardAccount)) {
            problems.add("CARD_A_34");
        }
        if (rule35Priority(cardAccount)) {
            problems.add("CARD_A_35");
        }
        if (rule36Term(cardAccount)) {
            problems.add("CARD_A_36");
        }
        if (rule37LimitAmount(cardAccount)) {
            problems.add("CARD_A_37");
        }
        if (rule38Amount(cardAccount)) {
            problems.add("CARD_A_38");
        }
        if (rule39Score(cardAccount)) {
            problems.add("CARD_A_39");
        }
        if (rule40Attempts(cardAccount)) {
            problems.add("CARD_A_40");
        }
        if (rule41RatePercent(cardAccount)) {
            problems.add("CARD_A_41");
        }
        if (rule42FeeAmount(cardAccount)) {
            problems.add("CARD_A_42");
        }
        if (rule43Priority(cardAccount)) {
            problems.add("CARD_A_43");
        }
        if (rule44Term(cardAccount)) {
            problems.add("CARD_A_44");
        }
        if (rule45LimitAmount(cardAccount)) {
            problems.add("CARD_A_45");
        }
        if (rule46Amount(cardAccount)) {
            problems.add("CARD_A_46");
        }
        if (rule47Score(cardAccount)) {
            problems.add("CARD_A_47");
        }
        if (rule48Attempts(cardAccount)) {
            problems.add("CARD_A_48");
        }
        if (rule49RatePercent(cardAccount)) {
            problems.add("CARD_A_49");
        }
        if (rule50FeeAmount(cardAccount)) {
            problems.add("CARD_A_50");
        }
        if (rule51Priority(cardAccount)) {
            problems.add("CARD_A_51");
        }
        if (rule52Term(cardAccount)) {
            problems.add("CARD_A_52");
        }
        if (rule53LimitAmount(cardAccount)) {
            problems.add("CARD_A_53");
        }
        if (rule54Amount(cardAccount)) {
            problems.add("CARD_A_54");
        }
        if (rule55Score(cardAccount)) {
            problems.add("CARD_A_55");
        }
        if (rule56Attempts(cardAccount)) {
            problems.add("CARD_A_56");
        }
        if (rule57RatePercent(cardAccount)) {
            problems.add("CARD_A_57");
        }
        if (rule58FeeAmount(cardAccount)) {
            problems.add("CARD_A_58");
        }
        if (rule59Priority(cardAccount)) {
            problems.add("CARD_A_59");
        }
        if (rule60Term(cardAccount)) {
            problems.add("CARD_A_60");
        }
        if (rule61LimitAmount(cardAccount)) {
            problems.add("CARD_A_61");
        }
        if (rule62Amount(cardAccount)) {
            problems.add("CARD_A_62");
        }
        if (rule63Score(cardAccount)) {
            problems.add("CARD_A_63");
        }
        if (rule64Attempts(cardAccount)) {
            problems.add("CARD_A_64");
        }
        if (rule65RatePercent(cardAccount)) {
            problems.add("CARD_A_65");
        }
        if (rule66FeeAmount(cardAccount)) {
            problems.add("CARD_A_66");
        }
        if (rule67Priority(cardAccount)) {
            problems.add("CARD_A_67");
        }
        if (rule68Term(cardAccount)) {
            problems.add("CARD_A_68");
        }
        if (rule69LimitAmount(cardAccount)) {
            problems.add("CARD_A_69");
        }
        if (rule70Amount(cardAccount)) {
            problems.add("CARD_A_70");
        }
        if (rule71Score(cardAccount)) {
            problems.add("CARD_A_71");
        }
        if (rule72Attempts(cardAccount)) {
            problems.add("CARD_A_72");
        }
        if (rule73RatePercent(cardAccount)) {
            problems.add("CARD_A_73");
        }
        if (rule74FeeAmount(cardAccount)) {
            problems.add("CARD_A_74");
        }
        if (rule75Priority(cardAccount)) {
            problems.add("CARD_A_75");
        }
        if (rule76Term(cardAccount)) {
            problems.add("CARD_A_76");
        }
        if (rule77LimitAmount(cardAccount)) {
            problems.add("CARD_A_77");
        }
        if (rule78Amount(cardAccount)) {
            problems.add("CARD_A_78");
        }
        if (rule79Score(cardAccount)) {
            problems.add("CARD_A_79");
        }
        if (rule80Attempts(cardAccount)) {
            problems.add("CARD_A_80");
        }
        if (rule81RatePercent(cardAccount)) {
            problems.add("CARD_A_81");
        }
        if (rule82FeeAmount(cardAccount)) {
            problems.add("CARD_A_82");
        }
        if (rule83Priority(cardAccount)) {
            problems.add("CARD_A_83");
        }
        if (rule84Term(cardAccount)) {
            problems.add("CARD_A_84");
        }
        if (rule85LimitAmount(cardAccount)) {
            problems.add("CARD_A_85");
        }
        if (rule86Amount(cardAccount)) {
            problems.add("CARD_A_86");
        }
        if (rule87Score(cardAccount)) {
            problems.add("CARD_A_87");
        }
        if (rule88Attempts(cardAccount)) {
            problems.add("CARD_A_88");
        }
        if (rule89RatePercent(cardAccount)) {
            problems.add("CARD_A_89");
        }
        if (rule90FeeAmount(cardAccount)) {
            problems.add("CARD_A_90");
        }
        if (rule91Priority(cardAccount)) {
            problems.add("CARD_A_91");
        }
        if (rule92Term(cardAccount)) {
            problems.add("CARD_A_92");
        }
        if (rule93LimitAmount(cardAccount)) {
            problems.add("CARD_A_93");
        }
        if (rule94Amount(cardAccount)) {
            problems.add("CARD_A_94");
        }
        if (rule95Score(cardAccount)) {
            problems.add("CARD_A_95");
        }
        if (rule96Attempts(cardAccount)) {
            problems.add("CARD_A_96");
        }
        if (rule97RatePercent(cardAccount)) {
            problems.add("CARD_A_97");
        }
        return problems;
    }

    /** CARD_A_01: ratePercent > 27.53. */
    boolean rule1RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("27.53")) > 0;
    }

    /** CARD_A_02: feeAmount < 2500. */
    boolean rule2FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_03: priority < 38. */
    boolean rule3Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 38;
    }

    /** CARD_A_04: term < 32. */
    boolean rule4Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 32;
    }

    /** CARD_A_05: limitAmount >= 10000. */
    boolean rule5LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_06: amount < 25000. */
    boolean rule6Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_A_07: score > 22. */
    boolean rule7Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 22;
    }

    /** CARD_A_08: attempts < 4. */
    boolean rule8Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 4;
    }

    /** CARD_A_09: ratePercent < 24.49. */
    boolean rule9RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("24.49")) < 0;
    }

    /** CARD_A_10: feeAmount < 250. */
    boolean rule10FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_A_11: priority > 28. */
    boolean rule11Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 28;
    }

    /** CARD_A_12: term > 27. */
    boolean rule12Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 27;
    }

    /** CARD_A_13: limitAmount >= 5000. */
    boolean rule13LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_14: amount < 1000. */
    boolean rule14Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_15: score >= 28. */
    boolean rule15Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 28;
    }

    /** CARD_A_16: attempts >= 14. */
    boolean rule16Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 14;
    }

    /** CARD_A_17: ratePercent >= 18.55. */
    boolean rule17RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("18.55")) >= 0;
    }

    /** CARD_A_18: feeAmount > 250. */
    boolean rule18FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_A_19: priority >= 22. */
    boolean rule19Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 22;
    }

    /** CARD_A_20: term < 40. */
    boolean rule20Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 40;
    }

    /** CARD_A_21: limitAmount >= 1000. */
    boolean rule21LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_22: amount >= 2500. */
    boolean rule22Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_23: score > 17. */
    boolean rule23Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 17;
    }

    /** CARD_A_24: attempts >= 37. */
    boolean rule24Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 37;
    }

    /** CARD_A_25: ratePercent > 25.31. */
    boolean rule25RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("25.31")) > 0;
    }

    /** CARD_A_26: feeAmount < 250. */
    boolean rule26FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_A_27: priority < 19. */
    boolean rule27Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 19;
    }

    /** CARD_A_28: term >= 21. */
    boolean rule28Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 21;
    }

    /** CARD_A_29: limitAmount < 10000. */
    boolean rule29LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_30: amount >= 2500. */
    boolean rule30Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_31: score > 34. */
    boolean rule31Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 34;
    }

    /** CARD_A_32: attempts >= 26. */
    boolean rule32Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 26;
    }

    /** CARD_A_33: ratePercent < 5.6. */
    boolean rule33RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("5.6")) < 0;
    }

    /** CARD_A_34: feeAmount >= 5000. */
    boolean rule34FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_35: priority < 37. */
    boolean rule35Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 37;
    }

    /** CARD_A_36: term > 22. */
    boolean rule36Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 22;
    }

    /** CARD_A_37: limitAmount > 2500. */
    boolean rule37LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_A_38: amount < 500. */
    boolean rule38Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_A_39: score < 18. */
    boolean rule39Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 18;
    }

    /** CARD_A_40: attempts > 23. */
    boolean rule40Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 23;
    }

    /** CARD_A_41: ratePercent > 10.46. */
    boolean rule41RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("10.46")) > 0;
    }

    /** CARD_A_42: feeAmount < 10000. */
    boolean rule42FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_43: priority >= 17. */
    boolean rule43Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 17;
    }

    /** CARD_A_44: term >= 5. */
    boolean rule44Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 5;
    }

    /** CARD_A_45: limitAmount > 25000. */
    boolean rule45LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_A_46: amount < 10000. */
    boolean rule46Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_47: score < 4. */
    boolean rule47Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 4;
    }

    /** CARD_A_48: attempts >= 19. */
    boolean rule48Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 19;
    }

    /** CARD_A_49: ratePercent < 8.54. */
    boolean rule49RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("8.54")) < 0;
    }

    /** CARD_A_50: feeAmount < 2500. */
    boolean rule50FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_51: priority < 25. */
    boolean rule51Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 25;
    }

    /** CARD_A_52: term >= 37. */
    boolean rule52Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 37;
    }

    /** CARD_A_53: limitAmount >= 5000. */
    boolean rule53LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_A_54: amount >= 1000. */
    boolean rule54Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_A_55: score > 23. */
    boolean rule55Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 23;
    }

    /** CARD_A_56: attempts >= 20. */
    boolean rule56Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 20;
    }

    /** CARD_A_57: ratePercent > 26.12. */
    boolean rule57RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("26.12")) > 0;
    }

    /** CARD_A_58: feeAmount < 1000. */
    boolean rule58FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_A_59: priority < 16. */
    boolean rule59Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() < 16;
    }

    /** CARD_A_60: term > 8. */
    boolean rule60Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 8;
    }

    /** CARD_A_61: limitAmount > 5000. */
    boolean rule61LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_62: amount >= 10000. */
    boolean rule62Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_63: score < 26. */
    boolean rule63Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 26;
    }

    /** CARD_A_64: attempts < 29. */
    boolean rule64Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 29;
    }

    /** CARD_A_65: ratePercent > 1.03. */
    boolean rule65RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("1.03")) > 0;
    }

    /** CARD_A_66: feeAmount < 10000. */
    boolean rule66FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_67: priority >= 35. */
    boolean rule67Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 35;
    }

    /** CARD_A_68: term > 20. */
    boolean rule68Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 20;
    }

    /** CARD_A_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_A_70: amount >= 25000. */
    boolean rule70Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_A_71: score > 12. */
    boolean rule71Score(CardAccount cardAccount) {
        return cardAccount.getScore() > 12;
    }

    /** CARD_A_72: attempts > 26. */
    boolean rule72Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() > 26;
    }

    /** CARD_A_73: ratePercent >= 3.01. */
    boolean rule73RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("3.01")) >= 0;
    }

    /** CARD_A_74: feeAmount >= 2500. */
    boolean rule74FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_A_75: priority > 4. */
    boolean rule75Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() > 4;
    }

    /** CARD_A_76: term > 6. */
    boolean rule76Term(CardAccount cardAccount) {
        return cardAccount.getTerm() > 6;
    }

    /** CARD_A_77: limitAmount < 10000. */
    boolean rule77LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_A_78: amount > 1000. */
    boolean rule78Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_79: score >= 40. */
    boolean rule79Score(CardAccount cardAccount) {
        return cardAccount.getScore() >= 40;
    }

    /** CARD_A_80: attempts < 6. */
    boolean rule80Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 6;
    }

    /** CARD_A_81: ratePercent < 20.87. */
    boolean rule81RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("20.87")) < 0;
    }

    /** CARD_A_82: feeAmount < 2500. */
    boolean rule82FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_A_83: priority >= 25. */
    boolean rule83Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 25;
    }

    /** CARD_A_84: term >= 6. */
    boolean rule84Term(CardAccount cardAccount) {
        return cardAccount.getTerm() >= 6;
    }

    /** CARD_A_85: limitAmount > 1000. */
    boolean rule85LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_A_86: amount < 250. */
    boolean rule86Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_A_87: score < 23. */
    boolean rule87Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 23;
    }

    /** CARD_A_88: attempts >= 5. */
    boolean rule88Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() >= 5;
    }

    /** CARD_A_89: ratePercent >= 5.21. */
    boolean rule89RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("5.21")) >= 0;
    }

    /** CARD_A_90: feeAmount > 10000. */
    boolean rule90FeeAmount(CardAccount cardAccount) {
        return cardAccount.getFeeAmount() != null && cardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_A_91: priority >= 7. */
    boolean rule91Priority(CardAccount cardAccount) {
        return cardAccount.getPriority() >= 7;
    }

    /** CARD_A_92: term < 35. */
    boolean rule92Term(CardAccount cardAccount) {
        return cardAccount.getTerm() < 35;
    }

    /** CARD_A_93: limitAmount >= 500. */
    boolean rule93LimitAmount(CardAccount cardAccount) {
        return cardAccount.getLimitAmount() != null && cardAccount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_A_94: amount > 5000. */
    boolean rule94Amount(CardAccount cardAccount) {
        return cardAccount.getAmount() != null && cardAccount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_A_95: score < 31. */
    boolean rule95Score(CardAccount cardAccount) {
        return cardAccount.getScore() < 31;
    }

    /** CARD_A_96: attempts < 23. */
    boolean rule96Attempts(CardAccount cardAccount) {
        return cardAccount.getAttempts() < 23;
    }

    /** CARD_A_97: ratePercent > 13.02. */
    boolean rule97RatePercent(CardAccount cardAccount) {
        return cardAccount.getRatePercent() != null && cardAccount.getRatePercent().compareTo(new BigDecimal("13.02")) > 0;
    }
}
