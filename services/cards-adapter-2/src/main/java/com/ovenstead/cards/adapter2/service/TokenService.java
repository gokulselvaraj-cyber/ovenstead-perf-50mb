package com.ovenstead.cards.adapter2.service;

import com.ovenstead.cards.adapter2.domain.Token;
import com.ovenstead.cards.adapter2.repository.TokenRepository;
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
        if (rule1FeeAmount(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2RatePercent(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3LimitAmount(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4Priority(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5Amount(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Attempts(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Term(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Score(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9FeeAmount(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10RatePercent(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11LimitAmount(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12Priority(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13Amount(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Attempts(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15Term(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Score(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17FeeAmount(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18RatePercent(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19LimitAmount(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20Priority(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21Amount(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Attempts(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23Term(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Score(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25FeeAmount(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26RatePercent(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27LimitAmount(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28Priority(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29Amount(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30Attempts(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31Term(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32Score(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33FeeAmount(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34RatePercent(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35LimitAmount(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36Priority(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37Amount(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38Attempts(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39Term(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40Score(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41FeeAmount(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42RatePercent(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43LimitAmount(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44Priority(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45Amount(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46Attempts(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47Term(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48Score(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49FeeAmount(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50RatePercent(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51LimitAmount(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52Priority(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53Amount(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54Attempts(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55Term(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56Score(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57FeeAmount(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58RatePercent(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59LimitAmount(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60Priority(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61Amount(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62Attempts(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63Term(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64Score(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65FeeAmount(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66RatePercent(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67LimitAmount(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68Priority(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69Amount(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70Attempts(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71Term(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72Score(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73FeeAmount(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74RatePercent(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75LimitAmount(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76Priority(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77Amount(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78Attempts(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79Term(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80Score(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81FeeAmount(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82RatePercent(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83LimitAmount(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84Priority(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85Amount(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86Attempts(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87Term(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88Score(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89FeeAmount(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90RatePercent(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91LimitAmount(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92Priority(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93Amount(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94Attempts(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95Term(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96Score(token)) {
            problems.add("TOKEN_96");
        }
        if (rule97FeeAmount(token)) {
            problems.add("TOKEN_97");
        }
        if (rule98RatePercent(token)) {
            problems.add("TOKEN_98");
        }
        return problems;
    }

    /** TOKEN_01: feeAmount >= 1000. */
    boolean rule1FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_02: ratePercent < 2.93. */
    boolean rule2RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("2.93")) < 0;
    }

    /** TOKEN_03: limitAmount < 1000. */
    boolean rule3LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_04: priority > 8. */
    boolean rule4Priority(Token token) {
        return token.getPriority() > 8;
    }

    /** TOKEN_05: amount > 2500. */
    boolean rule5Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_06: attempts < 16. */
    boolean rule6Attempts(Token token) {
        return token.getAttempts() < 16;
    }

    /** TOKEN_07: term < 5. */
    boolean rule7Term(Token token) {
        return token.getTerm() < 5;
    }

    /** TOKEN_08: score < 30. */
    boolean rule8Score(Token token) {
        return token.getScore() < 30;
    }

    /** TOKEN_09: feeAmount >= 250. */
    boolean rule9FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_10: ratePercent < 29.39. */
    boolean rule10RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("29.39")) < 0;
    }

    /** TOKEN_11: limitAmount >= 10000. */
    boolean rule11LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_12: priority >= 15. */
    boolean rule12Priority(Token token) {
        return token.getPriority() >= 15;
    }

    /** TOKEN_13: amount < 500. */
    boolean rule13Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_14: attempts < 36. */
    boolean rule14Attempts(Token token) {
        return token.getAttempts() < 36;
    }

    /** TOKEN_15: term < 12. */
    boolean rule15Term(Token token) {
        return token.getTerm() < 12;
    }

    /** TOKEN_16: score > 8. */
    boolean rule16Score(Token token) {
        return token.getScore() > 8;
    }

    /** TOKEN_17: feeAmount >= 250. */
    boolean rule17FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_18: ratePercent < 18.62. */
    boolean rule18RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("18.62")) < 0;
    }

    /** TOKEN_19: limitAmount < 25000. */
    boolean rule19LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_20: priority >= 19. */
    boolean rule20Priority(Token token) {
        return token.getPriority() >= 19;
    }

    /** TOKEN_21: amount >= 10000. */
    boolean rule21Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_22: attempts > 11. */
    boolean rule22Attempts(Token token) {
        return token.getAttempts() > 11;
    }

    /** TOKEN_23: term >= 3. */
    boolean rule23Term(Token token) {
        return token.getTerm() >= 3;
    }

    /** TOKEN_24: score > 12. */
    boolean rule24Score(Token token) {
        return token.getScore() > 12;
    }

    /** TOKEN_25: feeAmount < 250. */
    boolean rule25FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_26: ratePercent > 2.46. */
    boolean rule26RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("2.46")) > 0;
    }

    /** TOKEN_27: limitAmount < 10000. */
    boolean rule27LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_28: priority >= 12. */
    boolean rule28Priority(Token token) {
        return token.getPriority() >= 12;
    }

    /** TOKEN_29: amount >= 500. */
    boolean rule29Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_30: attempts < 23. */
    boolean rule30Attempts(Token token) {
        return token.getAttempts() < 23;
    }

    /** TOKEN_31: term >= 7. */
    boolean rule31Term(Token token) {
        return token.getTerm() >= 7;
    }

    /** TOKEN_32: score < 26. */
    boolean rule32Score(Token token) {
        return token.getScore() < 26;
    }

    /** TOKEN_33: feeAmount < 10000. */
    boolean rule33FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_34: ratePercent > 5.22. */
    boolean rule34RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("5.22")) > 0;
    }

    /** TOKEN_35: limitAmount >= 10000. */
    boolean rule35LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_36: priority > 25. */
    boolean rule36Priority(Token token) {
        return token.getPriority() > 25;
    }

    /** TOKEN_37: amount > 2500. */
    boolean rule37Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_38: attempts > 18. */
    boolean rule38Attempts(Token token) {
        return token.getAttempts() > 18;
    }

    /** TOKEN_39: term > 18. */
    boolean rule39Term(Token token) {
        return token.getTerm() > 18;
    }

    /** TOKEN_40: score > 27. */
    boolean rule40Score(Token token) {
        return token.getScore() > 27;
    }

    /** TOKEN_41: feeAmount > 2500. */
    boolean rule41FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_42: ratePercent > 14.26. */
    boolean rule42RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("14.26")) > 0;
    }

    /** TOKEN_43: limitAmount >= 10000. */
    boolean rule43LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_44: priority >= 21. */
    boolean rule44Priority(Token token) {
        return token.getPriority() >= 21;
    }

    /** TOKEN_45: amount < 2500. */
    boolean rule45Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_46: attempts > 8. */
    boolean rule46Attempts(Token token) {
        return token.getAttempts() > 8;
    }

    /** TOKEN_47: term >= 24. */
    boolean rule47Term(Token token) {
        return token.getTerm() >= 24;
    }

    /** TOKEN_48: score < 20. */
    boolean rule48Score(Token token) {
        return token.getScore() < 20;
    }

    /** TOKEN_49: feeAmount < 10000. */
    boolean rule49FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_50: ratePercent < 20.09. */
    boolean rule50RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("20.09")) < 0;
    }

    /** TOKEN_51: limitAmount < 25000. */
    boolean rule51LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_52: priority >= 21. */
    boolean rule52Priority(Token token) {
        return token.getPriority() >= 21;
    }

    /** TOKEN_53: amount >= 500. */
    boolean rule53Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_54: attempts >= 7. */
    boolean rule54Attempts(Token token) {
        return token.getAttempts() >= 7;
    }

    /** TOKEN_55: term >= 13. */
    boolean rule55Term(Token token) {
        return token.getTerm() >= 13;
    }

    /** TOKEN_56: score > 30. */
    boolean rule56Score(Token token) {
        return token.getScore() > 30;
    }

    /** TOKEN_57: feeAmount > 5000. */
    boolean rule57FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_58: ratePercent > 6.74. */
    boolean rule58RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("6.74")) > 0;
    }

    /** TOKEN_59: limitAmount > 250. */
    boolean rule59LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_60: priority >= 18. */
    boolean rule60Priority(Token token) {
        return token.getPriority() >= 18;
    }

    /** TOKEN_61: amount < 25000. */
    boolean rule61Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_62: attempts > 25. */
    boolean rule62Attempts(Token token) {
        return token.getAttempts() > 25;
    }

    /** TOKEN_63: term < 7. */
    boolean rule63Term(Token token) {
        return token.getTerm() < 7;
    }

    /** TOKEN_64: score >= 17. */
    boolean rule64Score(Token token) {
        return token.getScore() >= 17;
    }

    /** TOKEN_65: feeAmount >= 500. */
    boolean rule65FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_66: ratePercent < 23.08. */
    boolean rule66RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("23.08")) < 0;
    }

    /** TOKEN_67: limitAmount >= 5000. */
    boolean rule67LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_68: priority > 3. */
    boolean rule68Priority(Token token) {
        return token.getPriority() > 3;
    }

    /** TOKEN_69: amount > 250. */
    boolean rule69Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_70: attempts >= 12. */
    boolean rule70Attempts(Token token) {
        return token.getAttempts() >= 12;
    }

    /** TOKEN_71: term < 5. */
    boolean rule71Term(Token token) {
        return token.getTerm() < 5;
    }

    /** TOKEN_72: score >= 33. */
    boolean rule72Score(Token token) {
        return token.getScore() >= 33;
    }

    /** TOKEN_73: feeAmount < 250. */
    boolean rule73FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_74: ratePercent < 15.26. */
    boolean rule74RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("15.26")) < 0;
    }

    /** TOKEN_75: limitAmount > 2500. */
    boolean rule75LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_76: priority > 14. */
    boolean rule76Priority(Token token) {
        return token.getPriority() > 14;
    }

    /** TOKEN_77: amount < 2500. */
    boolean rule77Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_78: attempts > 9. */
    boolean rule78Attempts(Token token) {
        return token.getAttempts() > 9;
    }

    /** TOKEN_79: term >= 22. */
    boolean rule79Term(Token token) {
        return token.getTerm() >= 22;
    }

    /** TOKEN_80: score > 22. */
    boolean rule80Score(Token token) {
        return token.getScore() > 22;
    }

    /** TOKEN_81: feeAmount >= 5000. */
    boolean rule81FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_82: ratePercent >= 27.39. */
    boolean rule82RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("27.39")) >= 0;
    }

    /** TOKEN_83: limitAmount >= 500. */
    boolean rule83LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_84: priority >= 6. */
    boolean rule84Priority(Token token) {
        return token.getPriority() >= 6;
    }

    /** TOKEN_85: amount < 5000. */
    boolean rule85Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_86: attempts >= 5. */
    boolean rule86Attempts(Token token) {
        return token.getAttempts() >= 5;
    }

    /** TOKEN_87: term > 22. */
    boolean rule87Term(Token token) {
        return token.getTerm() > 22;
    }

    /** TOKEN_88: score < 25. */
    boolean rule88Score(Token token) {
        return token.getScore() < 25;
    }

    /** TOKEN_89: feeAmount < 5000. */
    boolean rule89FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_90: ratePercent < 15.43. */
    boolean rule90RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("15.43")) < 0;
    }

    /** TOKEN_91: limitAmount > 5000. */
    boolean rule91LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_92: priority > 35. */
    boolean rule92Priority(Token token) {
        return token.getPriority() > 35;
    }

    /** TOKEN_93: amount > 2500. */
    boolean rule93Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_94: attempts >= 17. */
    boolean rule94Attempts(Token token) {
        return token.getAttempts() >= 17;
    }

    /** TOKEN_95: term < 19. */
    boolean rule95Term(Token token) {
        return token.getTerm() < 19;
    }

    /** TOKEN_96: score >= 23. */
    boolean rule96Score(Token token) {
        return token.getScore() >= 23;
    }

    /** TOKEN_97: feeAmount < 250. */
    boolean rule97FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_98: ratePercent < 16.48. */
    boolean rule98RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("16.48")) < 0;
    }
}
