package com.ovenstead.cards.events.service;

import com.ovenstead.cards.events.domain.Token;
import com.ovenstead.cards.events.repository.TokenRepository;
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
        if (rule1Score(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2FeeAmount(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3Amount(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4LimitAmount(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5RatePercent(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Attempts(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Priority(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Term(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9Score(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10FeeAmount(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11Amount(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12LimitAmount(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13RatePercent(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Attempts(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15Priority(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Term(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17Score(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18FeeAmount(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19Amount(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20LimitAmount(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21RatePercent(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Attempts(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23Priority(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Term(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25Score(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26FeeAmount(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27Amount(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28LimitAmount(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29RatePercent(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30Attempts(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31Priority(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32Term(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33Score(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34FeeAmount(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35Amount(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36LimitAmount(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37RatePercent(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38Attempts(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39Priority(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40Term(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41Score(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42FeeAmount(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43Amount(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44LimitAmount(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45RatePercent(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46Attempts(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47Priority(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48Term(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49Score(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50FeeAmount(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51Amount(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52LimitAmount(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53RatePercent(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54Attempts(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55Priority(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56Term(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57Score(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58FeeAmount(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59Amount(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60LimitAmount(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61RatePercent(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62Attempts(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63Priority(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64Term(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65Score(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66FeeAmount(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67Amount(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68LimitAmount(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69RatePercent(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70Attempts(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71Priority(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72Term(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73Score(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74FeeAmount(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75Amount(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76LimitAmount(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77RatePercent(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78Attempts(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79Priority(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80Term(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81Score(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82FeeAmount(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83Amount(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84LimitAmount(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85RatePercent(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86Attempts(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87Priority(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88Term(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89Score(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90FeeAmount(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91Amount(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92LimitAmount(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93RatePercent(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94Attempts(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95Priority(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96Term(token)) {
            problems.add("TOKEN_96");
        }
        if (rule97Score(token)) {
            problems.add("TOKEN_97");
        }
        return problems;
    }

    /** TOKEN_01: score < 7. */
    boolean rule1Score(Token token) {
        return token.getScore() < 7;
    }

    /** TOKEN_02: feeAmount >= 1000. */
    boolean rule2FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_03: amount > 25000. */
    boolean rule3Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_04: limitAmount > 500. */
    boolean rule4LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_05: ratePercent >= 21.66. */
    boolean rule5RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("21.66")) >= 0;
    }

    /** TOKEN_06: attempts > 7. */
    boolean rule6Attempts(Token token) {
        return token.getAttempts() > 7;
    }

    /** TOKEN_07: priority > 18. */
    boolean rule7Priority(Token token) {
        return token.getPriority() > 18;
    }

    /** TOKEN_08: term < 9. */
    boolean rule8Term(Token token) {
        return token.getTerm() < 9;
    }

    /** TOKEN_09: score > 17. */
    boolean rule9Score(Token token) {
        return token.getScore() > 17;
    }

    /** TOKEN_10: feeAmount > 10000. */
    boolean rule10FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_11: amount > 2500. */
    boolean rule11Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_12: limitAmount > 25000. */
    boolean rule12LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_13: ratePercent >= 21.1. */
    boolean rule13RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("21.1")) >= 0;
    }

    /** TOKEN_14: attempts > 15. */
    boolean rule14Attempts(Token token) {
        return token.getAttempts() > 15;
    }

    /** TOKEN_15: priority >= 39. */
    boolean rule15Priority(Token token) {
        return token.getPriority() >= 39;
    }

    /** TOKEN_16: term >= 28. */
    boolean rule16Term(Token token) {
        return token.getTerm() >= 28;
    }

    /** TOKEN_17: score > 10. */
    boolean rule17Score(Token token) {
        return token.getScore() > 10;
    }

    /** TOKEN_18: feeAmount > 10000. */
    boolean rule18FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_19: amount < 500. */
    boolean rule19Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_20: limitAmount > 1000. */
    boolean rule20LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_21: ratePercent > 8.69. */
    boolean rule21RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("8.69")) > 0;
    }

    /** TOKEN_22: attempts >= 34. */
    boolean rule22Attempts(Token token) {
        return token.getAttempts() >= 34;
    }

    /** TOKEN_23: priority < 17. */
    boolean rule23Priority(Token token) {
        return token.getPriority() < 17;
    }

    /** TOKEN_24: term >= 19. */
    boolean rule24Term(Token token) {
        return token.getTerm() >= 19;
    }

    /** TOKEN_25: score < 2. */
    boolean rule25Score(Token token) {
        return token.getScore() < 2;
    }

    /** TOKEN_26: feeAmount > 10000. */
    boolean rule26FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_27: amount >= 5000. */
    boolean rule27Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_28: limitAmount < 1000. */
    boolean rule28LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_29: ratePercent > 7.55. */
    boolean rule29RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("7.55")) > 0;
    }

    /** TOKEN_30: attempts > 25. */
    boolean rule30Attempts(Token token) {
        return token.getAttempts() > 25;
    }

    /** TOKEN_31: priority < 40. */
    boolean rule31Priority(Token token) {
        return token.getPriority() < 40;
    }

    /** TOKEN_32: term < 10. */
    boolean rule32Term(Token token) {
        return token.getTerm() < 10;
    }

    /** TOKEN_33: score > 29. */
    boolean rule33Score(Token token) {
        return token.getScore() > 29;
    }

    /** TOKEN_34: feeAmount > 5000. */
    boolean rule34FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_35: amount >= 5000. */
    boolean rule35Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_36: limitAmount < 500. */
    boolean rule36LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_37: ratePercent >= 26.44. */
    boolean rule37RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("26.44")) >= 0;
    }

    /** TOKEN_38: attempts < 11. */
    boolean rule38Attempts(Token token) {
        return token.getAttempts() < 11;
    }

    /** TOKEN_39: priority >= 22. */
    boolean rule39Priority(Token token) {
        return token.getPriority() >= 22;
    }

    /** TOKEN_40: term >= 24. */
    boolean rule40Term(Token token) {
        return token.getTerm() >= 24;
    }

    /** TOKEN_41: score > 36. */
    boolean rule41Score(Token token) {
        return token.getScore() > 36;
    }

    /** TOKEN_42: feeAmount < 1000. */
    boolean rule42FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_43: amount >= 250. */
    boolean rule43Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_44: limitAmount < 1000. */
    boolean rule44LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_45: ratePercent >= 8.41. */
    boolean rule45RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("8.41")) >= 0;
    }

    /** TOKEN_46: attempts > 2. */
    boolean rule46Attempts(Token token) {
        return token.getAttempts() > 2;
    }

    /** TOKEN_47: priority < 5. */
    boolean rule47Priority(Token token) {
        return token.getPriority() < 5;
    }

    /** TOKEN_48: term >= 13. */
    boolean rule48Term(Token token) {
        return token.getTerm() >= 13;
    }

    /** TOKEN_49: score > 40. */
    boolean rule49Score(Token token) {
        return token.getScore() > 40;
    }

    /** TOKEN_50: feeAmount < 500. */
    boolean rule50FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_51: amount >= 250. */
    boolean rule51Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_52: limitAmount < 10000. */
    boolean rule52LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_53: ratePercent >= 18.44. */
    boolean rule53RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("18.44")) >= 0;
    }

    /** TOKEN_54: attempts > 39. */
    boolean rule54Attempts(Token token) {
        return token.getAttempts() > 39;
    }

    /** TOKEN_55: priority < 11. */
    boolean rule55Priority(Token token) {
        return token.getPriority() < 11;
    }

    /** TOKEN_56: term < 19. */
    boolean rule56Term(Token token) {
        return token.getTerm() < 19;
    }

    /** TOKEN_57: score >= 3. */
    boolean rule57Score(Token token) {
        return token.getScore() >= 3;
    }

    /** TOKEN_58: feeAmount < 2500. */
    boolean rule58FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_59: amount >= 25000. */
    boolean rule59Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_60: limitAmount >= 5000. */
    boolean rule60LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_61: ratePercent > 7.87. */
    boolean rule61RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("7.87")) > 0;
    }

    /** TOKEN_62: attempts < 36. */
    boolean rule62Attempts(Token token) {
        return token.getAttempts() < 36;
    }

    /** TOKEN_63: priority < 38. */
    boolean rule63Priority(Token token) {
        return token.getPriority() < 38;
    }

    /** TOKEN_64: term > 31. */
    boolean rule64Term(Token token) {
        return token.getTerm() > 31;
    }

    /** TOKEN_65: score < 30. */
    boolean rule65Score(Token token) {
        return token.getScore() < 30;
    }

    /** TOKEN_66: feeAmount < 1000. */
    boolean rule66FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_67: amount > 25000. */
    boolean rule67Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_68: limitAmount > 25000. */
    boolean rule68LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_69: ratePercent >= 7.32. */
    boolean rule69RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("7.32")) >= 0;
    }

    /** TOKEN_70: attempts > 21. */
    boolean rule70Attempts(Token token) {
        return token.getAttempts() > 21;
    }

    /** TOKEN_71: priority > 21. */
    boolean rule71Priority(Token token) {
        return token.getPriority() > 21;
    }

    /** TOKEN_72: term >= 37. */
    boolean rule72Term(Token token) {
        return token.getTerm() >= 37;
    }

    /** TOKEN_73: score >= 35. */
    boolean rule73Score(Token token) {
        return token.getScore() >= 35;
    }

    /** TOKEN_74: feeAmount > 5000. */
    boolean rule74FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_75: amount < 5000. */
    boolean rule75Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_76: limitAmount < 250. */
    boolean rule76LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_77: ratePercent < 8.66. */
    boolean rule77RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("8.66")) < 0;
    }

    /** TOKEN_78: attempts > 14. */
    boolean rule78Attempts(Token token) {
        return token.getAttempts() > 14;
    }

    /** TOKEN_79: priority >= 19. */
    boolean rule79Priority(Token token) {
        return token.getPriority() >= 19;
    }

    /** TOKEN_80: term >= 8. */
    boolean rule80Term(Token token) {
        return token.getTerm() >= 8;
    }

    /** TOKEN_81: score < 4. */
    boolean rule81Score(Token token) {
        return token.getScore() < 4;
    }

    /** TOKEN_82: feeAmount >= 25000. */
    boolean rule82FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_83: amount < 25000. */
    boolean rule83Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_84: limitAmount >= 2500. */
    boolean rule84LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_85: ratePercent < 5.96. */
    boolean rule85RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("5.96")) < 0;
    }

    /** TOKEN_86: attempts < 24. */
    boolean rule86Attempts(Token token) {
        return token.getAttempts() < 24;
    }

    /** TOKEN_87: priority >= 23. */
    boolean rule87Priority(Token token) {
        return token.getPriority() >= 23;
    }

    /** TOKEN_88: term < 22. */
    boolean rule88Term(Token token) {
        return token.getTerm() < 22;
    }

    /** TOKEN_89: score < 27. */
    boolean rule89Score(Token token) {
        return token.getScore() < 27;
    }

    /** TOKEN_90: feeAmount >= 2500. */
    boolean rule90FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_91: amount >= 250. */
    boolean rule91Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_92: limitAmount >= 250. */
    boolean rule92LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_93: ratePercent < 3.4. */
    boolean rule93RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("3.4")) < 0;
    }

    /** TOKEN_94: attempts > 39. */
    boolean rule94Attempts(Token token) {
        return token.getAttempts() > 39;
    }

    /** TOKEN_95: priority > 14. */
    boolean rule95Priority(Token token) {
        return token.getPriority() > 14;
    }

    /** TOKEN_96: term < 7. */
    boolean rule96Term(Token token) {
        return token.getTerm() < 7;
    }

    /** TOKEN_97: score >= 40. */
    boolean rule97Score(Token token) {
        return token.getScore() >= 40;
    }
}
