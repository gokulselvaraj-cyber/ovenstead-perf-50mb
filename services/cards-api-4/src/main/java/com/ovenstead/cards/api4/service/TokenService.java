package com.ovenstead.cards.api4.service;

import com.ovenstead.cards.api4.domain.Token;
import com.ovenstead.cards.api4.repository.TokenRepository;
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
        if (rule1Attempts(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2LimitAmount(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3Term(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4Amount(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5RatePercent(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Score(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7FeeAmount(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Priority(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9Attempts(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10LimitAmount(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11Term(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12Amount(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13RatePercent(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Score(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15FeeAmount(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Priority(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17Attempts(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18LimitAmount(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19Term(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20Amount(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21RatePercent(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Score(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23FeeAmount(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Priority(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25Attempts(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26LimitAmount(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27Term(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28Amount(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29RatePercent(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30Score(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31FeeAmount(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32Priority(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33Attempts(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34LimitAmount(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35Term(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36Amount(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37RatePercent(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38Score(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39FeeAmount(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40Priority(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41Attempts(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42LimitAmount(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43Term(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44Amount(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45RatePercent(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46Score(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47FeeAmount(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48Priority(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49Attempts(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50LimitAmount(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51Term(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52Amount(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53RatePercent(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54Score(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55FeeAmount(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56Priority(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57Attempts(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58LimitAmount(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59Term(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60Amount(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61RatePercent(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62Score(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63FeeAmount(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64Priority(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65Attempts(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66LimitAmount(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67Term(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68Amount(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69RatePercent(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70Score(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71FeeAmount(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72Priority(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73Attempts(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74LimitAmount(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75Term(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76Amount(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77RatePercent(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78Score(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79FeeAmount(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80Priority(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81Attempts(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82LimitAmount(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83Term(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84Amount(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85RatePercent(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86Score(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87FeeAmount(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88Priority(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89Attempts(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90LimitAmount(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91Term(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92Amount(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93RatePercent(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94Score(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95FeeAmount(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96Priority(token)) {
            problems.add("TOKEN_96");
        }
        if (rule97Attempts(token)) {
            problems.add("TOKEN_97");
        }
        if (rule98LimitAmount(token)) {
            problems.add("TOKEN_98");
        }
        return problems;
    }

    /** TOKEN_01: attempts < 5. */
    boolean rule1Attempts(Token token) {
        return token.getAttempts() < 5;
    }

    /** TOKEN_02: limitAmount > 250. */
    boolean rule2LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_03: term < 37. */
    boolean rule3Term(Token token) {
        return token.getTerm() < 37;
    }

    /** TOKEN_04: amount >= 5000. */
    boolean rule4Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_05: ratePercent >= 27.53. */
    boolean rule5RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("27.53")) >= 0;
    }

    /** TOKEN_06: score > 23. */
    boolean rule6Score(Token token) {
        return token.getScore() > 23;
    }

    /** TOKEN_07: feeAmount >= 1000. */
    boolean rule7FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_08: priority < 26. */
    boolean rule8Priority(Token token) {
        return token.getPriority() < 26;
    }

    /** TOKEN_09: attempts >= 35. */
    boolean rule9Attempts(Token token) {
        return token.getAttempts() >= 35;
    }

    /** TOKEN_10: limitAmount < 500. */
    boolean rule10LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_11: term > 33. */
    boolean rule11Term(Token token) {
        return token.getTerm() > 33;
    }

    /** TOKEN_12: amount < 500. */
    boolean rule12Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_13: ratePercent < 19.81. */
    boolean rule13RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("19.81")) < 0;
    }

    /** TOKEN_14: score < 23. */
    boolean rule14Score(Token token) {
        return token.getScore() < 23;
    }

    /** TOKEN_15: feeAmount >= 250. */
    boolean rule15FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_16: priority < 15. */
    boolean rule16Priority(Token token) {
        return token.getPriority() < 15;
    }

    /** TOKEN_17: attempts < 36. */
    boolean rule17Attempts(Token token) {
        return token.getAttempts() < 36;
    }

    /** TOKEN_18: limitAmount >= 5000. */
    boolean rule18LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_19: term < 4. */
    boolean rule19Term(Token token) {
        return token.getTerm() < 4;
    }

    /** TOKEN_20: amount >= 1000. */
    boolean rule20Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_21: ratePercent >= 4.34. */
    boolean rule21RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("4.34")) >= 0;
    }

    /** TOKEN_22: score > 30. */
    boolean rule22Score(Token token) {
        return token.getScore() > 30;
    }

    /** TOKEN_23: feeAmount >= 25000. */
    boolean rule23FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_24: priority < 16. */
    boolean rule24Priority(Token token) {
        return token.getPriority() < 16;
    }

    /** TOKEN_25: attempts >= 34. */
    boolean rule25Attempts(Token token) {
        return token.getAttempts() >= 34;
    }

    /** TOKEN_26: limitAmount >= 2500. */
    boolean rule26LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_27: term < 25. */
    boolean rule27Term(Token token) {
        return token.getTerm() < 25;
    }

    /** TOKEN_28: amount < 5000. */
    boolean rule28Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_29: ratePercent >= 6.53. */
    boolean rule29RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("6.53")) >= 0;
    }

    /** TOKEN_30: score >= 31. */
    boolean rule30Score(Token token) {
        return token.getScore() >= 31;
    }

    /** TOKEN_31: feeAmount > 250. */
    boolean rule31FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_32: priority < 24. */
    boolean rule32Priority(Token token) {
        return token.getPriority() < 24;
    }

    /** TOKEN_33: attempts < 7. */
    boolean rule33Attempts(Token token) {
        return token.getAttempts() < 7;
    }

    /** TOKEN_34: limitAmount > 25000. */
    boolean rule34LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_35: term >= 16. */
    boolean rule35Term(Token token) {
        return token.getTerm() >= 16;
    }

    /** TOKEN_36: amount < 10000. */
    boolean rule36Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_37: ratePercent < 6.5. */
    boolean rule37RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("6.5")) < 0;
    }

    /** TOKEN_38: score < 28. */
    boolean rule38Score(Token token) {
        return token.getScore() < 28;
    }

    /** TOKEN_39: feeAmount > 500. */
    boolean rule39FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_40: priority < 40. */
    boolean rule40Priority(Token token) {
        return token.getPriority() < 40;
    }

    /** TOKEN_41: attempts > 4. */
    boolean rule41Attempts(Token token) {
        return token.getAttempts() > 4;
    }

    /** TOKEN_42: limitAmount >= 500. */
    boolean rule42LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_43: term > 9. */
    boolean rule43Term(Token token) {
        return token.getTerm() > 9;
    }

    /** TOKEN_44: amount > 500. */
    boolean rule44Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_45: ratePercent >= 23.44. */
    boolean rule45RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("23.44")) >= 0;
    }

    /** TOKEN_46: score >= 12. */
    boolean rule46Score(Token token) {
        return token.getScore() >= 12;
    }

    /** TOKEN_47: feeAmount < 1000. */
    boolean rule47FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_48: priority > 24. */
    boolean rule48Priority(Token token) {
        return token.getPriority() > 24;
    }

    /** TOKEN_49: attempts > 18. */
    boolean rule49Attempts(Token token) {
        return token.getAttempts() > 18;
    }

    /** TOKEN_50: limitAmount > 25000. */
    boolean rule50LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_51: term > 5. */
    boolean rule51Term(Token token) {
        return token.getTerm() > 5;
    }

    /** TOKEN_52: amount > 2500. */
    boolean rule52Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_53: ratePercent >= 25.86. */
    boolean rule53RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("25.86")) >= 0;
    }

    /** TOKEN_54: score >= 16. */
    boolean rule54Score(Token token) {
        return token.getScore() >= 16;
    }

    /** TOKEN_55: feeAmount > 2500. */
    boolean rule55FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_56: priority < 33. */
    boolean rule56Priority(Token token) {
        return token.getPriority() < 33;
    }

    /** TOKEN_57: attempts < 25. */
    boolean rule57Attempts(Token token) {
        return token.getAttempts() < 25;
    }

    /** TOKEN_58: limitAmount >= 500. */
    boolean rule58LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_59: term > 14. */
    boolean rule59Term(Token token) {
        return token.getTerm() > 14;
    }

    /** TOKEN_60: amount >= 2500. */
    boolean rule60Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_61: ratePercent >= 15.04. */
    boolean rule61RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("15.04")) >= 0;
    }

    /** TOKEN_62: score >= 14. */
    boolean rule62Score(Token token) {
        return token.getScore() >= 14;
    }

    /** TOKEN_63: feeAmount >= 1000. */
    boolean rule63FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_64: priority < 14. */
    boolean rule64Priority(Token token) {
        return token.getPriority() < 14;
    }

    /** TOKEN_65: attempts < 38. */
    boolean rule65Attempts(Token token) {
        return token.getAttempts() < 38;
    }

    /** TOKEN_66: limitAmount > 25000. */
    boolean rule66LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_67: term > 14. */
    boolean rule67Term(Token token) {
        return token.getTerm() > 14;
    }

    /** TOKEN_68: amount > 2500. */
    boolean rule68Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_69: ratePercent >= 1.69. */
    boolean rule69RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("1.69")) >= 0;
    }

    /** TOKEN_70: score > 18. */
    boolean rule70Score(Token token) {
        return token.getScore() > 18;
    }

    /** TOKEN_71: feeAmount >= 5000. */
    boolean rule71FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_72: priority < 5. */
    boolean rule72Priority(Token token) {
        return token.getPriority() < 5;
    }

    /** TOKEN_73: attempts > 20. */
    boolean rule73Attempts(Token token) {
        return token.getAttempts() > 20;
    }

    /** TOKEN_74: limitAmount < 500. */
    boolean rule74LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_75: term < 11. */
    boolean rule75Term(Token token) {
        return token.getTerm() < 11;
    }

    /** TOKEN_76: amount < 1000. */
    boolean rule76Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_77: ratePercent >= 25.47. */
    boolean rule77RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("25.47")) >= 0;
    }

    /** TOKEN_78: score < 15. */
    boolean rule78Score(Token token) {
        return token.getScore() < 15;
    }

    /** TOKEN_79: feeAmount >= 10000. */
    boolean rule79FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_80: priority > 30. */
    boolean rule80Priority(Token token) {
        return token.getPriority() > 30;
    }

    /** TOKEN_81: attempts > 24. */
    boolean rule81Attempts(Token token) {
        return token.getAttempts() > 24;
    }

    /** TOKEN_82: limitAmount > 25000. */
    boolean rule82LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_83: term > 25. */
    boolean rule83Term(Token token) {
        return token.getTerm() > 25;
    }

    /** TOKEN_84: amount > 250. */
    boolean rule84Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_85: ratePercent > 15.39. */
    boolean rule85RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("15.39")) > 0;
    }

    /** TOKEN_86: score >= 35. */
    boolean rule86Score(Token token) {
        return token.getScore() >= 35;
    }

    /** TOKEN_87: feeAmount >= 5000. */
    boolean rule87FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_88: priority >= 3. */
    boolean rule88Priority(Token token) {
        return token.getPriority() >= 3;
    }

    /** TOKEN_89: attempts > 5. */
    boolean rule89Attempts(Token token) {
        return token.getAttempts() > 5;
    }

    /** TOKEN_90: limitAmount < 250. */
    boolean rule90LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_91: term > 20. */
    boolean rule91Term(Token token) {
        return token.getTerm() > 20;
    }

    /** TOKEN_92: amount >= 250. */
    boolean rule92Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_93: ratePercent < 1.22. */
    boolean rule93RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("1.22")) < 0;
    }

    /** TOKEN_94: score < 20. */
    boolean rule94Score(Token token) {
        return token.getScore() < 20;
    }

    /** TOKEN_95: feeAmount >= 500. */
    boolean rule95FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_96: priority < 20. */
    boolean rule96Priority(Token token) {
        return token.getPriority() < 20;
    }

    /** TOKEN_97: attempts < 30. */
    boolean rule97Attempts(Token token) {
        return token.getAttempts() < 30;
    }

    /** TOKEN_98: limitAmount < 1000. */
    boolean rule98LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
