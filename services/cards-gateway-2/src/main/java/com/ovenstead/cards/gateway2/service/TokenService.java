package com.ovenstead.cards.gateway2.service;

import com.ovenstead.cards.gateway2.domain.Token;
import com.ovenstead.cards.gateway2.repository.TokenRepository;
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
        if (rule2Term(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3RatePercent(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4Attempts(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5FeeAmount(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Priority(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7LimitAmount(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Score(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9Amount(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10Term(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11RatePercent(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12Attempts(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13FeeAmount(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Priority(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15LimitAmount(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Score(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17Amount(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18Term(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19RatePercent(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20Attempts(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21FeeAmount(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Priority(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23LimitAmount(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Score(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25Amount(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26Term(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27RatePercent(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28Attempts(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29FeeAmount(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30Priority(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31LimitAmount(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32Score(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33Amount(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34Term(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35RatePercent(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36Attempts(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37FeeAmount(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38Priority(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39LimitAmount(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40Score(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41Amount(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42Term(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43RatePercent(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44Attempts(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45FeeAmount(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46Priority(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47LimitAmount(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48Score(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49Amount(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50Term(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51RatePercent(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52Attempts(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53FeeAmount(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54Priority(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55LimitAmount(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56Score(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57Amount(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58Term(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59RatePercent(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60Attempts(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61FeeAmount(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62Priority(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63LimitAmount(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64Score(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65Amount(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66Term(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67RatePercent(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68Attempts(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69FeeAmount(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70Priority(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71LimitAmount(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72Score(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73Amount(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74Term(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75RatePercent(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76Attempts(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77FeeAmount(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78Priority(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79LimitAmount(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80Score(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81Amount(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82Term(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83RatePercent(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84Attempts(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85FeeAmount(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86Priority(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87LimitAmount(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88Score(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89Amount(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90Term(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91RatePercent(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92Attempts(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93FeeAmount(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94Priority(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95LimitAmount(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96Score(token)) {
            problems.add("TOKEN_96");
        }
        if (rule97Amount(token)) {
            problems.add("TOKEN_97");
        }
        return problems;
    }

    /** TOKEN_01: amount > 2500. */
    boolean rule1Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_02: term >= 27. */
    boolean rule2Term(Token token) {
        return token.getTerm() >= 27;
    }

    /** TOKEN_03: ratePercent < 21.11. */
    boolean rule3RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("21.11")) < 0;
    }

    /** TOKEN_04: attempts < 37. */
    boolean rule4Attempts(Token token) {
        return token.getAttempts() < 37;
    }

    /** TOKEN_05: feeAmount < 5000. */
    boolean rule5FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_06: priority > 36. */
    boolean rule6Priority(Token token) {
        return token.getPriority() > 36;
    }

    /** TOKEN_07: limitAmount >= 250. */
    boolean rule7LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_08: score < 6. */
    boolean rule8Score(Token token) {
        return token.getScore() < 6;
    }

    /** TOKEN_09: amount < 5000. */
    boolean rule9Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_10: term > 21. */
    boolean rule10Term(Token token) {
        return token.getTerm() > 21;
    }

    /** TOKEN_11: ratePercent > 18.69. */
    boolean rule11RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("18.69")) > 0;
    }

    /** TOKEN_12: attempts > 8. */
    boolean rule12Attempts(Token token) {
        return token.getAttempts() > 8;
    }

    /** TOKEN_13: feeAmount > 10000. */
    boolean rule13FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_14: priority > 9. */
    boolean rule14Priority(Token token) {
        return token.getPriority() > 9;
    }

    /** TOKEN_15: limitAmount >= 5000. */
    boolean rule15LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_16: score > 39. */
    boolean rule16Score(Token token) {
        return token.getScore() > 39;
    }

    /** TOKEN_17: amount < 5000. */
    boolean rule17Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_18: term < 10. */
    boolean rule18Term(Token token) {
        return token.getTerm() < 10;
    }

    /** TOKEN_19: ratePercent >= 18.15. */
    boolean rule19RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("18.15")) >= 0;
    }

    /** TOKEN_20: attempts > 6. */
    boolean rule20Attempts(Token token) {
        return token.getAttempts() > 6;
    }

    /** TOKEN_21: feeAmount < 25000. */
    boolean rule21FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_22: priority < 32. */
    boolean rule22Priority(Token token) {
        return token.getPriority() < 32;
    }

    /** TOKEN_23: limitAmount >= 2500. */
    boolean rule23LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_24: score >= 17. */
    boolean rule24Score(Token token) {
        return token.getScore() >= 17;
    }

    /** TOKEN_25: amount < 250. */
    boolean rule25Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_26: term < 25. */
    boolean rule26Term(Token token) {
        return token.getTerm() < 25;
    }

    /** TOKEN_27: ratePercent > 4.25. */
    boolean rule27RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("4.25")) > 0;
    }

    /** TOKEN_28: attempts >= 18. */
    boolean rule28Attempts(Token token) {
        return token.getAttempts() >= 18;
    }

    /** TOKEN_29: feeAmount >= 10000. */
    boolean rule29FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_30: priority >= 19. */
    boolean rule30Priority(Token token) {
        return token.getPriority() >= 19;
    }

    /** TOKEN_31: limitAmount >= 1000. */
    boolean rule31LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_32: score < 32. */
    boolean rule32Score(Token token) {
        return token.getScore() < 32;
    }

    /** TOKEN_33: amount > 2500. */
    boolean rule33Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_34: term < 33. */
    boolean rule34Term(Token token) {
        return token.getTerm() < 33;
    }

    /** TOKEN_35: ratePercent >= 3.83. */
    boolean rule35RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("3.83")) >= 0;
    }

    /** TOKEN_36: attempts >= 27. */
    boolean rule36Attempts(Token token) {
        return token.getAttempts() >= 27;
    }

    /** TOKEN_37: feeAmount >= 250. */
    boolean rule37FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_38: priority < 31. */
    boolean rule38Priority(Token token) {
        return token.getPriority() < 31;
    }

    /** TOKEN_39: limitAmount < 5000. */
    boolean rule39LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_40: score >= 8. */
    boolean rule40Score(Token token) {
        return token.getScore() >= 8;
    }

    /** TOKEN_41: amount < 2500. */
    boolean rule41Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_42: term >= 20. */
    boolean rule42Term(Token token) {
        return token.getTerm() >= 20;
    }

    /** TOKEN_43: ratePercent < 10.99. */
    boolean rule43RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("10.99")) < 0;
    }

    /** TOKEN_44: attempts > 8. */
    boolean rule44Attempts(Token token) {
        return token.getAttempts() > 8;
    }

    /** TOKEN_45: feeAmount >= 500. */
    boolean rule45FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_46: priority > 19. */
    boolean rule46Priority(Token token) {
        return token.getPriority() > 19;
    }

    /** TOKEN_47: limitAmount >= 5000. */
    boolean rule47LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_48: score >= 27. */
    boolean rule48Score(Token token) {
        return token.getScore() >= 27;
    }

    /** TOKEN_49: amount > 1000. */
    boolean rule49Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_50: term < 7. */
    boolean rule50Term(Token token) {
        return token.getTerm() < 7;
    }

    /** TOKEN_51: ratePercent < 18.98. */
    boolean rule51RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("18.98")) < 0;
    }

    /** TOKEN_52: attempts < 19. */
    boolean rule52Attempts(Token token) {
        return token.getAttempts() < 19;
    }

    /** TOKEN_53: feeAmount < 10000. */
    boolean rule53FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_54: priority >= 32. */
    boolean rule54Priority(Token token) {
        return token.getPriority() >= 32;
    }

    /** TOKEN_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_56: score >= 38. */
    boolean rule56Score(Token token) {
        return token.getScore() >= 38;
    }

    /** TOKEN_57: amount < 25000. */
    boolean rule57Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_58: term >= 28. */
    boolean rule58Term(Token token) {
        return token.getTerm() >= 28;
    }

    /** TOKEN_59: ratePercent > 11.62. */
    boolean rule59RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("11.62")) > 0;
    }

    /** TOKEN_60: attempts > 27. */
    boolean rule60Attempts(Token token) {
        return token.getAttempts() > 27;
    }

    /** TOKEN_61: feeAmount > 5000. */
    boolean rule61FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_62: priority > 23. */
    boolean rule62Priority(Token token) {
        return token.getPriority() > 23;
    }

    /** TOKEN_63: limitAmount >= 25000. */
    boolean rule63LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_64: score > 9. */
    boolean rule64Score(Token token) {
        return token.getScore() > 9;
    }

    /** TOKEN_65: amount >= 500. */
    boolean rule65Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_66: term > 7. */
    boolean rule66Term(Token token) {
        return token.getTerm() > 7;
    }

    /** TOKEN_67: ratePercent >= 20.57. */
    boolean rule67RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("20.57")) >= 0;
    }

    /** TOKEN_68: attempts > 27. */
    boolean rule68Attempts(Token token) {
        return token.getAttempts() > 27;
    }

    /** TOKEN_69: feeAmount < 10000. */
    boolean rule69FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_70: priority > 17. */
    boolean rule70Priority(Token token) {
        return token.getPriority() > 17;
    }

    /** TOKEN_71: limitAmount >= 250. */
    boolean rule71LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_72: score >= 3. */
    boolean rule72Score(Token token) {
        return token.getScore() >= 3;
    }

    /** TOKEN_73: amount > 250. */
    boolean rule73Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_74: term < 28. */
    boolean rule74Term(Token token) {
        return token.getTerm() < 28;
    }

    /** TOKEN_75: ratePercent < 4.93. */
    boolean rule75RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("4.93")) < 0;
    }

    /** TOKEN_76: attempts >= 21. */
    boolean rule76Attempts(Token token) {
        return token.getAttempts() >= 21;
    }

    /** TOKEN_77: feeAmount < 500. */
    boolean rule77FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_78: priority > 18. */
    boolean rule78Priority(Token token) {
        return token.getPriority() > 18;
    }

    /** TOKEN_79: limitAmount > 1000. */
    boolean rule79LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_80: score >= 19. */
    boolean rule80Score(Token token) {
        return token.getScore() >= 19;
    }

    /** TOKEN_81: amount > 10000. */
    boolean rule81Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_82: term > 22. */
    boolean rule82Term(Token token) {
        return token.getTerm() > 22;
    }

    /** TOKEN_83: ratePercent < 19.28. */
    boolean rule83RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("19.28")) < 0;
    }

    /** TOKEN_84: attempts < 36. */
    boolean rule84Attempts(Token token) {
        return token.getAttempts() < 36;
    }

    /** TOKEN_85: feeAmount >= 250. */
    boolean rule85FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_86: priority > 24. */
    boolean rule86Priority(Token token) {
        return token.getPriority() > 24;
    }

    /** TOKEN_87: limitAmount >= 1000. */
    boolean rule87LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_88: score < 4. */
    boolean rule88Score(Token token) {
        return token.getScore() < 4;
    }

    /** TOKEN_89: amount < 10000. */
    boolean rule89Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_90: term >= 40. */
    boolean rule90Term(Token token) {
        return token.getTerm() >= 40;
    }

    /** TOKEN_91: ratePercent >= 29.5. */
    boolean rule91RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("29.5")) >= 0;
    }

    /** TOKEN_92: attempts >= 5. */
    boolean rule92Attempts(Token token) {
        return token.getAttempts() >= 5;
    }

    /** TOKEN_93: feeAmount > 25000. */
    boolean rule93FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_94: priority < 33. */
    boolean rule94Priority(Token token) {
        return token.getPriority() < 33;
    }

    /** TOKEN_95: limitAmount < 25000. */
    boolean rule95LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_96: score < 5. */
    boolean rule96Score(Token token) {
        return token.getScore() < 5;
    }

    /** TOKEN_97: amount >= 10000. */
    boolean rule97Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}
