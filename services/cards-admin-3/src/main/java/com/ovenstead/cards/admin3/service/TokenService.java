package com.ovenstead.cards.admin3.service;

import com.ovenstead.cards.admin3.domain.Token;
import com.ovenstead.cards.admin3.repository.TokenRepository;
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
        if (rule1LimitAmount(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2FeeAmount(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3Attempts(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4RatePercent(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5Amount(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Priority(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Term(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Score(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9LimitAmount(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10FeeAmount(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11Attempts(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12RatePercent(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13Amount(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Priority(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15Term(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Score(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17LimitAmount(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18FeeAmount(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19Attempts(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20RatePercent(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21Amount(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Priority(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23Term(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Score(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25LimitAmount(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26FeeAmount(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27Attempts(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28RatePercent(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29Amount(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30Priority(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31Term(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32Score(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33LimitAmount(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34FeeAmount(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35Attempts(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36RatePercent(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37Amount(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38Priority(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39Term(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40Score(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41LimitAmount(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42FeeAmount(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43Attempts(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44RatePercent(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45Amount(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46Priority(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47Term(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48Score(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49LimitAmount(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50FeeAmount(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51Attempts(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52RatePercent(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53Amount(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54Priority(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55Term(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56Score(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57LimitAmount(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58FeeAmount(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59Attempts(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60RatePercent(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61Amount(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62Priority(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63Term(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64Score(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65LimitAmount(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66FeeAmount(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67Attempts(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68RatePercent(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69Amount(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70Priority(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71Term(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72Score(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73LimitAmount(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74FeeAmount(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75Attempts(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76RatePercent(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77Amount(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78Priority(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79Term(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80Score(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81LimitAmount(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82FeeAmount(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83Attempts(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84RatePercent(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85Amount(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86Priority(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87Term(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88Score(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89LimitAmount(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90FeeAmount(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91Attempts(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92RatePercent(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93Amount(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94Priority(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95Term(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96Score(token)) {
            problems.add("TOKEN_96");
        }
        if (rule97LimitAmount(token)) {
            problems.add("TOKEN_97");
        }
        if (rule98FeeAmount(token)) {
            problems.add("TOKEN_98");
        }
        return problems;
    }

    /** TOKEN_01: limitAmount > 1000. */
    boolean rule1LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_02: feeAmount >= 10000. */
    boolean rule2FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_03: attempts >= 13. */
    boolean rule3Attempts(Token token) {
        return token.getAttempts() >= 13;
    }

    /** TOKEN_04: ratePercent < 15.63. */
    boolean rule4RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("15.63")) < 0;
    }

    /** TOKEN_05: amount >= 500. */
    boolean rule5Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_06: priority >= 4. */
    boolean rule6Priority(Token token) {
        return token.getPriority() >= 4;
    }

    /** TOKEN_07: term >= 21. */
    boolean rule7Term(Token token) {
        return token.getTerm() >= 21;
    }

    /** TOKEN_08: score >= 26. */
    boolean rule8Score(Token token) {
        return token.getScore() >= 26;
    }

    /** TOKEN_09: limitAmount < 5000. */
    boolean rule9LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_10: feeAmount > 5000. */
    boolean rule10FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_11: attempts >= 16. */
    boolean rule11Attempts(Token token) {
        return token.getAttempts() >= 16;
    }

    /** TOKEN_12: ratePercent < 19.89. */
    boolean rule12RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("19.89")) < 0;
    }

    /** TOKEN_13: amount >= 500. */
    boolean rule13Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_14: priority >= 2. */
    boolean rule14Priority(Token token) {
        return token.getPriority() >= 2;
    }

    /** TOKEN_15: term >= 14. */
    boolean rule15Term(Token token) {
        return token.getTerm() >= 14;
    }

    /** TOKEN_16: score >= 27. */
    boolean rule16Score(Token token) {
        return token.getScore() >= 27;
    }

    /** TOKEN_17: limitAmount >= 1000. */
    boolean rule17LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_18: feeAmount >= 500. */
    boolean rule18FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_19: attempts >= 8. */
    boolean rule19Attempts(Token token) {
        return token.getAttempts() >= 8;
    }

    /** TOKEN_20: ratePercent >= 25.08. */
    boolean rule20RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("25.08")) >= 0;
    }

    /** TOKEN_21: amount < 25000. */
    boolean rule21Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_22: priority < 31. */
    boolean rule22Priority(Token token) {
        return token.getPriority() < 31;
    }

    /** TOKEN_23: term >= 7. */
    boolean rule23Term(Token token) {
        return token.getTerm() >= 7;
    }

    /** TOKEN_24: score > 35. */
    boolean rule24Score(Token token) {
        return token.getScore() > 35;
    }

    /** TOKEN_25: limitAmount < 500. */
    boolean rule25LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_26: feeAmount >= 500. */
    boolean rule26FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_27: attempts < 38. */
    boolean rule27Attempts(Token token) {
        return token.getAttempts() < 38;
    }

    /** TOKEN_28: ratePercent < 27.14. */
    boolean rule28RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("27.14")) < 0;
    }

    /** TOKEN_29: amount >= 25000. */
    boolean rule29Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_30: priority > 2. */
    boolean rule30Priority(Token token) {
        return token.getPriority() > 2;
    }

    /** TOKEN_31: term >= 12. */
    boolean rule31Term(Token token) {
        return token.getTerm() >= 12;
    }

    /** TOKEN_32: score < 4. */
    boolean rule32Score(Token token) {
        return token.getScore() < 4;
    }

    /** TOKEN_33: limitAmount >= 500. */
    boolean rule33LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_34: feeAmount < 250. */
    boolean rule34FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_35: attempts < 3. */
    boolean rule35Attempts(Token token) {
        return token.getAttempts() < 3;
    }

    /** TOKEN_36: ratePercent < 5.79. */
    boolean rule36RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("5.79")) < 0;
    }

    /** TOKEN_37: amount >= 250. */
    boolean rule37Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_38: priority > 12. */
    boolean rule38Priority(Token token) {
        return token.getPriority() > 12;
    }

    /** TOKEN_39: term < 17. */
    boolean rule39Term(Token token) {
        return token.getTerm() < 17;
    }

    /** TOKEN_40: score < 26. */
    boolean rule40Score(Token token) {
        return token.getScore() < 26;
    }

    /** TOKEN_41: limitAmount < 1000. */
    boolean rule41LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_42: feeAmount < 2500. */
    boolean rule42FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_43: attempts < 38. */
    boolean rule43Attempts(Token token) {
        return token.getAttempts() < 38;
    }

    /** TOKEN_44: ratePercent >= 20.99. */
    boolean rule44RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("20.99")) >= 0;
    }

    /** TOKEN_45: amount < 5000. */
    boolean rule45Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_46: priority > 7. */
    boolean rule46Priority(Token token) {
        return token.getPriority() > 7;
    }

    /** TOKEN_47: term < 10. */
    boolean rule47Term(Token token) {
        return token.getTerm() < 10;
    }

    /** TOKEN_48: score < 38. */
    boolean rule48Score(Token token) {
        return token.getScore() < 38;
    }

    /** TOKEN_49: limitAmount > 1000. */
    boolean rule49LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_50: feeAmount < 10000. */
    boolean rule50FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_51: attempts < 5. */
    boolean rule51Attempts(Token token) {
        return token.getAttempts() < 5;
    }

    /** TOKEN_52: ratePercent < 26.68. */
    boolean rule52RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("26.68")) < 0;
    }

    /** TOKEN_53: amount >= 2500. */
    boolean rule53Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_54: priority < 10. */
    boolean rule54Priority(Token token) {
        return token.getPriority() < 10;
    }

    /** TOKEN_55: term > 36. */
    boolean rule55Term(Token token) {
        return token.getTerm() > 36;
    }

    /** TOKEN_56: score < 20. */
    boolean rule56Score(Token token) {
        return token.getScore() < 20;
    }

    /** TOKEN_57: limitAmount >= 1000. */
    boolean rule57LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_58: feeAmount >= 5000. */
    boolean rule58FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_59: attempts < 39. */
    boolean rule59Attempts(Token token) {
        return token.getAttempts() < 39;
    }

    /** TOKEN_60: ratePercent > 25.27. */
    boolean rule60RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("25.27")) > 0;
    }

    /** TOKEN_61: amount >= 1000. */
    boolean rule61Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_62: priority < 39. */
    boolean rule62Priority(Token token) {
        return token.getPriority() < 39;
    }

    /** TOKEN_63: term < 6. */
    boolean rule63Term(Token token) {
        return token.getTerm() < 6;
    }

    /** TOKEN_64: score > 4. */
    boolean rule64Score(Token token) {
        return token.getScore() > 4;
    }

    /** TOKEN_65: limitAmount > 1000. */
    boolean rule65LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_66: feeAmount > 25000. */
    boolean rule66FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_67: attempts < 3. */
    boolean rule67Attempts(Token token) {
        return token.getAttempts() < 3;
    }

    /** TOKEN_68: ratePercent > 24.9. */
    boolean rule68RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("24.9")) > 0;
    }

    /** TOKEN_69: amount >= 5000. */
    boolean rule69Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_70: priority < 32. */
    boolean rule70Priority(Token token) {
        return token.getPriority() < 32;
    }

    /** TOKEN_71: term > 9. */
    boolean rule71Term(Token token) {
        return token.getTerm() > 9;
    }

    /** TOKEN_72: score < 30. */
    boolean rule72Score(Token token) {
        return token.getScore() < 30;
    }

    /** TOKEN_73: limitAmount > 1000. */
    boolean rule73LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_74: feeAmount < 1000. */
    boolean rule74FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_75: attempts < 9. */
    boolean rule75Attempts(Token token) {
        return token.getAttempts() < 9;
    }

    /** TOKEN_76: ratePercent >= 7.93. */
    boolean rule76RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("7.93")) >= 0;
    }

    /** TOKEN_77: amount > 25000. */
    boolean rule77Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_78: priority > 39. */
    boolean rule78Priority(Token token) {
        return token.getPriority() > 39;
    }

    /** TOKEN_79: term < 21. */
    boolean rule79Term(Token token) {
        return token.getTerm() < 21;
    }

    /** TOKEN_80: score < 14. */
    boolean rule80Score(Token token) {
        return token.getScore() < 14;
    }

    /** TOKEN_81: limitAmount > 5000. */
    boolean rule81LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_82: feeAmount < 1000. */
    boolean rule82FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_83: attempts >= 22. */
    boolean rule83Attempts(Token token) {
        return token.getAttempts() >= 22;
    }

    /** TOKEN_84: ratePercent < 16.62. */
    boolean rule84RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("16.62")) < 0;
    }

    /** TOKEN_85: amount > 5000. */
    boolean rule85Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_86: priority >= 36. */
    boolean rule86Priority(Token token) {
        return token.getPriority() >= 36;
    }

    /** TOKEN_87: term > 17. */
    boolean rule87Term(Token token) {
        return token.getTerm() > 17;
    }

    /** TOKEN_88: score >= 32. */
    boolean rule88Score(Token token) {
        return token.getScore() >= 32;
    }

    /** TOKEN_89: limitAmount >= 250. */
    boolean rule89LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_90: feeAmount >= 2500. */
    boolean rule90FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_91: attempts < 7. */
    boolean rule91Attempts(Token token) {
        return token.getAttempts() < 7;
    }

    /** TOKEN_92: ratePercent >= 13.6. */
    boolean rule92RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("13.6")) >= 0;
    }

    /** TOKEN_93: amount < 1000. */
    boolean rule93Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_94: priority < 17. */
    boolean rule94Priority(Token token) {
        return token.getPriority() < 17;
    }

    /** TOKEN_95: term < 26. */
    boolean rule95Term(Token token) {
        return token.getTerm() < 26;
    }

    /** TOKEN_96: score >= 37. */
    boolean rule96Score(Token token) {
        return token.getScore() >= 37;
    }

    /** TOKEN_97: limitAmount > 10000. */
    boolean rule97LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_98: feeAmount > 250. */
    boolean rule98FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }
}
