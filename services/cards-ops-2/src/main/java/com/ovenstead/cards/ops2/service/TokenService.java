package com.ovenstead.cards.ops2.service;

import com.ovenstead.cards.ops2.domain.Token;
import com.ovenstead.cards.ops2.repository.TokenRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Token. Thresholds agreed with the cards product owner. */
public class TokenService {

    private final TokenRepository repository;

    public TokenService(TokenRepository repository) {
        this.repository = repository;
    }

    public Token create(Token token) {
        List<String> problems = validate(token);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(token);
    }

    public List<String> validate(Token token) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2Attempts(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3Priority(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4Term(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5FeeAmount(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Score(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7LimitAmount(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8RatePercent(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9Amount(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10Attempts(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11Priority(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12Term(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13FeeAmount(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Score(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15LimitAmount(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16RatePercent(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17Amount(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18Attempts(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19Priority(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20Term(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21FeeAmount(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Score(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23LimitAmount(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24RatePercent(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25Amount(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26Attempts(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27Priority(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28Term(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29FeeAmount(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30Score(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31LimitAmount(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32RatePercent(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33Amount(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34Attempts(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35Priority(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36Term(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37FeeAmount(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38Score(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39LimitAmount(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40RatePercent(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41Amount(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42Attempts(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43Priority(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44Term(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45FeeAmount(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46Score(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47LimitAmount(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48RatePercent(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49Amount(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50Attempts(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51Priority(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52Term(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53FeeAmount(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54Score(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55LimitAmount(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56RatePercent(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57Amount(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58Attempts(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59Priority(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60Term(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61FeeAmount(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62Score(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63LimitAmount(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64RatePercent(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65Amount(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66Attempts(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67Priority(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68Term(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69FeeAmount(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70Score(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71LimitAmount(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72RatePercent(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73Amount(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74Attempts(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75Priority(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76Term(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77FeeAmount(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78Score(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79LimitAmount(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80RatePercent(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81Amount(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82Attempts(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83Priority(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84Term(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85FeeAmount(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86Score(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87LimitAmount(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88RatePercent(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89Amount(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90Attempts(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91Priority(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92Term(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93FeeAmount(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94Score(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95LimitAmount(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96RatePercent(token)) {
            problems.add("TOKEN_96");
        }
        if (rule97Amount(token)) {
            problems.add("TOKEN_97");
        }
        if (rule98Attempts(token)) {
            problems.add("TOKEN_98");
        }
        return problems;
    }

    /** TOKEN_01: amount >= 250. */
    boolean rule1Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_02: attempts > 35. */
    boolean rule2Attempts(Token token) {
        return token.getAttempts() > 35;
    }

    /** TOKEN_03: priority >= 16. */
    boolean rule3Priority(Token token) {
        return token.getPriority() >= 16;
    }

    /** TOKEN_04: term < 2. */
    boolean rule4Term(Token token) {
        return token.getTerm() < 2;
    }

    /** TOKEN_05: feeAmount < 1000. */
    boolean rule5FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_06: score >= 29. */
    boolean rule6Score(Token token) {
        return token.getScore() >= 29;
    }

    /** TOKEN_07: limitAmount > 1000. */
    boolean rule7LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_08: ratePercent > 16.67. */
    boolean rule8RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("16.67")) > 0;
    }

    /** TOKEN_09: amount < 1000. */
    boolean rule9Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_10: attempts < 7. */
    boolean rule10Attempts(Token token) {
        return token.getAttempts() < 7;
    }

    /** TOKEN_11: priority > 25. */
    boolean rule11Priority(Token token) {
        return token.getPriority() > 25;
    }

    /** TOKEN_12: term >= 25. */
    boolean rule12Term(Token token) {
        return token.getTerm() >= 25;
    }

    /** TOKEN_13: feeAmount >= 2500. */
    boolean rule13FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_14: score < 20. */
    boolean rule14Score(Token token) {
        return token.getScore() < 20;
    }

    /** TOKEN_15: limitAmount >= 250. */
    boolean rule15LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_16: ratePercent > 7.38. */
    boolean rule16RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("7.38")) > 0;
    }

    /** TOKEN_17: amount < 5000. */
    boolean rule17Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_18: attempts > 20. */
    boolean rule18Attempts(Token token) {
        return token.getAttempts() > 20;
    }

    /** TOKEN_19: priority < 19. */
    boolean rule19Priority(Token token) {
        return token.getPriority() < 19;
    }

    /** TOKEN_20: term < 19. */
    boolean rule20Term(Token token) {
        return token.getTerm() < 19;
    }

    /** TOKEN_21: feeAmount > 250. */
    boolean rule21FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_22: score >= 28. */
    boolean rule22Score(Token token) {
        return token.getScore() >= 28;
    }

    /** TOKEN_23: limitAmount >= 25000. */
    boolean rule23LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_24: ratePercent < 17.47. */
    boolean rule24RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("17.47")) < 0;
    }

    /** TOKEN_25: amount < 25000. */
    boolean rule25Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_26: attempts > 12. */
    boolean rule26Attempts(Token token) {
        return token.getAttempts() > 12;
    }

    /** TOKEN_27: priority >= 29. */
    boolean rule27Priority(Token token) {
        return token.getPriority() >= 29;
    }

    /** TOKEN_28: term >= 25. */
    boolean rule28Term(Token token) {
        return token.getTerm() >= 25;
    }

    /** TOKEN_29: feeAmount >= 10000. */
    boolean rule29FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_30: score > 9. */
    boolean rule30Score(Token token) {
        return token.getScore() > 9;
    }

    /** TOKEN_31: limitAmount > 1000. */
    boolean rule31LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_32: ratePercent > 23.07. */
    boolean rule32RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("23.07")) > 0;
    }

    /** TOKEN_33: amount > 250. */
    boolean rule33Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_34: attempts > 31. */
    boolean rule34Attempts(Token token) {
        return token.getAttempts() > 31;
    }

    /** TOKEN_35: priority > 21. */
    boolean rule35Priority(Token token) {
        return token.getPriority() > 21;
    }

    /** TOKEN_36: term < 26. */
    boolean rule36Term(Token token) {
        return token.getTerm() < 26;
    }

    /** TOKEN_37: feeAmount >= 10000. */
    boolean rule37FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_38: score > 16. */
    boolean rule38Score(Token token) {
        return token.getScore() > 16;
    }

    /** TOKEN_39: limitAmount < 10000. */
    boolean rule39LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_40: ratePercent > 3.49. */
    boolean rule40RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("3.49")) > 0;
    }

    /** TOKEN_41: amount >= 250. */
    boolean rule41Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_42: attempts > 7. */
    boolean rule42Attempts(Token token) {
        return token.getAttempts() > 7;
    }

    /** TOKEN_43: priority > 7. */
    boolean rule43Priority(Token token) {
        return token.getPriority() > 7;
    }

    /** TOKEN_44: term >= 22. */
    boolean rule44Term(Token token) {
        return token.getTerm() >= 22;
    }

    /** TOKEN_45: feeAmount > 500. */
    boolean rule45FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_46: score >= 30. */
    boolean rule46Score(Token token) {
        return token.getScore() >= 30;
    }

    /** TOKEN_47: limitAmount < 25000. */
    boolean rule47LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_48: ratePercent >= 15.96. */
    boolean rule48RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("15.96")) >= 0;
    }

    /** TOKEN_49: amount < 10000. */
    boolean rule49Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_50: attempts > 20. */
    boolean rule50Attempts(Token token) {
        return token.getAttempts() > 20;
    }

    /** TOKEN_51: priority < 27. */
    boolean rule51Priority(Token token) {
        return token.getPriority() < 27;
    }

    /** TOKEN_52: term >= 12. */
    boolean rule52Term(Token token) {
        return token.getTerm() >= 12;
    }

    /** TOKEN_53: feeAmount >= 2500. */
    boolean rule53FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_54: score < 31. */
    boolean rule54Score(Token token) {
        return token.getScore() < 31;
    }

    /** TOKEN_55: limitAmount > 5000. */
    boolean rule55LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_56: ratePercent > 2.94. */
    boolean rule56RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("2.94")) > 0;
    }

    /** TOKEN_57: amount > 2500. */
    boolean rule57Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_58: attempts >= 11. */
    boolean rule58Attempts(Token token) {
        return token.getAttempts() >= 11;
    }

    /** TOKEN_59: priority < 39. */
    boolean rule59Priority(Token token) {
        return token.getPriority() < 39;
    }

    /** TOKEN_60: term >= 7. */
    boolean rule60Term(Token token) {
        return token.getTerm() >= 7;
    }

    /** TOKEN_61: feeAmount < 10000. */
    boolean rule61FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_62: score >= 22. */
    boolean rule62Score(Token token) {
        return token.getScore() >= 22;
    }

    /** TOKEN_63: limitAmount > 5000. */
    boolean rule63LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_64: ratePercent >= 3.36. */
    boolean rule64RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("3.36")) >= 0;
    }

    /** TOKEN_65: amount > 5000. */
    boolean rule65Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_66: attempts > 23. */
    boolean rule66Attempts(Token token) {
        return token.getAttempts() > 23;
    }

    /** TOKEN_67: priority < 36. */
    boolean rule67Priority(Token token) {
        return token.getPriority() < 36;
    }

    /** TOKEN_68: term >= 12. */
    boolean rule68Term(Token token) {
        return token.getTerm() >= 12;
    }

    /** TOKEN_69: feeAmount > 500. */
    boolean rule69FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_70: score >= 16. */
    boolean rule70Score(Token token) {
        return token.getScore() >= 16;
    }

    /** TOKEN_71: limitAmount > 500. */
    boolean rule71LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_72: ratePercent > 2.71. */
    boolean rule72RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("2.71")) > 0;
    }

    /** TOKEN_73: amount > 2500. */
    boolean rule73Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_74: attempts > 23. */
    boolean rule74Attempts(Token token) {
        return token.getAttempts() > 23;
    }

    /** TOKEN_75: priority >= 3. */
    boolean rule75Priority(Token token) {
        return token.getPriority() >= 3;
    }

    /** TOKEN_76: term >= 37. */
    boolean rule76Term(Token token) {
        return token.getTerm() >= 37;
    }

    /** TOKEN_77: feeAmount >= 250. */
    boolean rule77FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_78: score > 13. */
    boolean rule78Score(Token token) {
        return token.getScore() > 13;
    }

    /** TOKEN_79: limitAmount >= 10000. */
    boolean rule79LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_80: ratePercent < 2.0. */
    boolean rule80RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("2.0")) < 0;
    }

    /** TOKEN_81: amount > 2500. */
    boolean rule81Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_82: attempts >= 19. */
    boolean rule82Attempts(Token token) {
        return token.getAttempts() >= 19;
    }

    /** TOKEN_83: priority >= 19. */
    boolean rule83Priority(Token token) {
        return token.getPriority() >= 19;
    }

    /** TOKEN_84: term > 19. */
    boolean rule84Term(Token token) {
        return token.getTerm() > 19;
    }

    /** TOKEN_85: feeAmount > 1000. */
    boolean rule85FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_86: score > 6. */
    boolean rule86Score(Token token) {
        return token.getScore() > 6;
    }

    /** TOKEN_87: limitAmount > 250. */
    boolean rule87LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_88: ratePercent < 18.91. */
    boolean rule88RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("18.91")) < 0;
    }

    /** TOKEN_89: amount < 5000. */
    boolean rule89Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_90: attempts >= 13. */
    boolean rule90Attempts(Token token) {
        return token.getAttempts() >= 13;
    }

    /** TOKEN_91: priority > 22. */
    boolean rule91Priority(Token token) {
        return token.getPriority() > 22;
    }

    /** TOKEN_92: term > 36. */
    boolean rule92Term(Token token) {
        return token.getTerm() > 36;
    }

    /** TOKEN_93: feeAmount > 25000. */
    boolean rule93FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_94: score > 25. */
    boolean rule94Score(Token token) {
        return token.getScore() > 25;
    }

    /** TOKEN_95: limitAmount > 25000. */
    boolean rule95LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_96: ratePercent >= 2.4. */
    boolean rule96RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("2.4")) >= 0;
    }

    /** TOKEN_97: amount > 1000. */
    boolean rule97Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_98: attempts > 28. */
    boolean rule98Attempts(Token token) {
        return token.getAttempts() > 28;
    }
}
