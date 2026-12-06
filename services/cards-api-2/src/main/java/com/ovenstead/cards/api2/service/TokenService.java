package com.ovenstead.cards.api2.service;

import com.ovenstead.cards.api2.domain.Token;
import com.ovenstead.cards.api2.repository.TokenRepository;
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
        if (rule3Term(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4RatePercent(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5Priority(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6Amount(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Score(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Attempts(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9LimitAmount(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10FeeAmount(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11Term(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12RatePercent(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13Priority(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14Amount(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15Score(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Attempts(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17LimitAmount(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18FeeAmount(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19Term(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20RatePercent(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21Priority(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22Amount(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23Score(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Attempts(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25LimitAmount(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26FeeAmount(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27Term(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28RatePercent(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29Priority(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30Amount(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31Score(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32Attempts(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33LimitAmount(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34FeeAmount(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35Term(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36RatePercent(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37Priority(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38Amount(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39Score(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40Attempts(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41LimitAmount(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42FeeAmount(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43Term(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44RatePercent(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45Priority(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46Amount(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47Score(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48Attempts(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49LimitAmount(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50FeeAmount(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51Term(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52RatePercent(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53Priority(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54Amount(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55Score(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56Attempts(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57LimitAmount(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58FeeAmount(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59Term(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60RatePercent(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61Priority(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62Amount(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63Score(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64Attempts(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65LimitAmount(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66FeeAmount(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67Term(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68RatePercent(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69Priority(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70Amount(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71Score(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72Attempts(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73LimitAmount(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74FeeAmount(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75Term(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76RatePercent(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77Priority(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78Amount(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79Score(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80Attempts(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81LimitAmount(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82FeeAmount(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83Term(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84RatePercent(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85Priority(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86Amount(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87Score(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88Attempts(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89LimitAmount(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90FeeAmount(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91Term(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92RatePercent(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93Priority(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94Amount(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95Score(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96Attempts(token)) {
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

    /** TOKEN_03: term >= 10. */
    boolean rule3Term(Token token) {
        return token.getTerm() >= 10;
    }

    /** TOKEN_04: ratePercent > 23.65. */
    boolean rule4RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("23.65")) > 0;
    }

    /** TOKEN_05: priority < 8. */
    boolean rule5Priority(Token token) {
        return token.getPriority() < 8;
    }

    /** TOKEN_06: amount < 500. */
    boolean rule6Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_07: score < 30. */
    boolean rule7Score(Token token) {
        return token.getScore() < 30;
    }

    /** TOKEN_08: attempts < 34. */
    boolean rule8Attempts(Token token) {
        return token.getAttempts() < 34;
    }

    /** TOKEN_09: limitAmount > 2500. */
    boolean rule9LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_10: feeAmount >= 25000. */
    boolean rule10FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_11: term > 23. */
    boolean rule11Term(Token token) {
        return token.getTerm() > 23;
    }

    /** TOKEN_12: ratePercent >= 13.18. */
    boolean rule12RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("13.18")) >= 0;
    }

    /** TOKEN_13: priority > 28. */
    boolean rule13Priority(Token token) {
        return token.getPriority() > 28;
    }

    /** TOKEN_14: amount > 1000. */
    boolean rule14Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_15: score > 33. */
    boolean rule15Score(Token token) {
        return token.getScore() > 33;
    }

    /** TOKEN_16: attempts >= 32. */
    boolean rule16Attempts(Token token) {
        return token.getAttempts() >= 32;
    }

    /** TOKEN_17: limitAmount < 250. */
    boolean rule17LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_18: feeAmount > 25000. */
    boolean rule18FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_19: term > 39. */
    boolean rule19Term(Token token) {
        return token.getTerm() > 39;
    }

    /** TOKEN_20: ratePercent > 13.9. */
    boolean rule20RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("13.9")) > 0;
    }

    /** TOKEN_21: priority > 23. */
    boolean rule21Priority(Token token) {
        return token.getPriority() > 23;
    }

    /** TOKEN_22: amount >= 250. */
    boolean rule22Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_23: score >= 21. */
    boolean rule23Score(Token token) {
        return token.getScore() >= 21;
    }

    /** TOKEN_24: attempts > 9. */
    boolean rule24Attempts(Token token) {
        return token.getAttempts() > 9;
    }

    /** TOKEN_25: limitAmount > 500. */
    boolean rule25LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_26: feeAmount > 25000. */
    boolean rule26FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_27: term > 4. */
    boolean rule27Term(Token token) {
        return token.getTerm() > 4;
    }

    /** TOKEN_28: ratePercent > 26.29. */
    boolean rule28RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("26.29")) > 0;
    }

    /** TOKEN_29: priority > 3. */
    boolean rule29Priority(Token token) {
        return token.getPriority() > 3;
    }

    /** TOKEN_30: amount >= 25000. */
    boolean rule30Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_31: score < 13. */
    boolean rule31Score(Token token) {
        return token.getScore() < 13;
    }

    /** TOKEN_32: attempts > 8. */
    boolean rule32Attempts(Token token) {
        return token.getAttempts() > 8;
    }

    /** TOKEN_33: limitAmount < 1000. */
    boolean rule33LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_34: feeAmount >= 25000. */
    boolean rule34FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_35: term >= 8. */
    boolean rule35Term(Token token) {
        return token.getTerm() >= 8;
    }

    /** TOKEN_36: ratePercent >= 20.31. */
    boolean rule36RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("20.31")) >= 0;
    }

    /** TOKEN_37: priority < 2. */
    boolean rule37Priority(Token token) {
        return token.getPriority() < 2;
    }

    /** TOKEN_38: amount >= 5000. */
    boolean rule38Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_39: score < 21. */
    boolean rule39Score(Token token) {
        return token.getScore() < 21;
    }

    /** TOKEN_40: attempts < 8. */
    boolean rule40Attempts(Token token) {
        return token.getAttempts() < 8;
    }

    /** TOKEN_41: limitAmount < 1000. */
    boolean rule41LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_42: feeAmount < 1000. */
    boolean rule42FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_43: term < 36. */
    boolean rule43Term(Token token) {
        return token.getTerm() < 36;
    }

    /** TOKEN_44: ratePercent >= 16.16. */
    boolean rule44RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("16.16")) >= 0;
    }

    /** TOKEN_45: priority >= 28. */
    boolean rule45Priority(Token token) {
        return token.getPriority() >= 28;
    }

    /** TOKEN_46: amount >= 500. */
    boolean rule46Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_47: score >= 31. */
    boolean rule47Score(Token token) {
        return token.getScore() >= 31;
    }

    /** TOKEN_48: attempts > 8. */
    boolean rule48Attempts(Token token) {
        return token.getAttempts() > 8;
    }

    /** TOKEN_49: limitAmount > 250. */
    boolean rule49LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_50: feeAmount >= 1000. */
    boolean rule50FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_51: term > 35. */
    boolean rule51Term(Token token) {
        return token.getTerm() > 35;
    }

    /** TOKEN_52: ratePercent < 21.65. */
    boolean rule52RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("21.65")) < 0;
    }

    /** TOKEN_53: priority > 5. */
    boolean rule53Priority(Token token) {
        return token.getPriority() > 5;
    }

    /** TOKEN_54: amount > 10000. */
    boolean rule54Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_55: score > 8. */
    boolean rule55Score(Token token) {
        return token.getScore() > 8;
    }

    /** TOKEN_56: attempts >= 11. */
    boolean rule56Attempts(Token token) {
        return token.getAttempts() >= 11;
    }

    /** TOKEN_57: limitAmount >= 500. */
    boolean rule57LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_58: feeAmount >= 1000. */
    boolean rule58FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TOKEN_59: term >= 14. */
    boolean rule59Term(Token token) {
        return token.getTerm() >= 14;
    }

    /** TOKEN_60: ratePercent < 25.83. */
    boolean rule60RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("25.83")) < 0;
    }

    /** TOKEN_61: priority < 14. */
    boolean rule61Priority(Token token) {
        return token.getPriority() < 14;
    }

    /** TOKEN_62: amount > 10000. */
    boolean rule62Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_63: score >= 10. */
    boolean rule63Score(Token token) {
        return token.getScore() >= 10;
    }

    /** TOKEN_64: attempts > 29. */
    boolean rule64Attempts(Token token) {
        return token.getAttempts() > 29;
    }

    /** TOKEN_65: limitAmount < 5000. */
    boolean rule65LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_66: feeAmount < 2500. */
    boolean rule66FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_67: term >= 21. */
    boolean rule67Term(Token token) {
        return token.getTerm() >= 21;
    }

    /** TOKEN_68: ratePercent < 1.67. */
    boolean rule68RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("1.67")) < 0;
    }

    /** TOKEN_69: priority < 14. */
    boolean rule69Priority(Token token) {
        return token.getPriority() < 14;
    }

    /** TOKEN_70: amount > 2500. */
    boolean rule70Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_71: score >= 18. */
    boolean rule71Score(Token token) {
        return token.getScore() >= 18;
    }

    /** TOKEN_72: attempts > 39. */
    boolean rule72Attempts(Token token) {
        return token.getAttempts() > 39;
    }

    /** TOKEN_73: limitAmount >= 10000. */
    boolean rule73LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TOKEN_74: feeAmount >= 25000. */
    boolean rule74FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_75: term < 18. */
    boolean rule75Term(Token token) {
        return token.getTerm() < 18;
    }

    /** TOKEN_76: ratePercent < 23.0. */
    boolean rule76RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("23.0")) < 0;
    }

    /** TOKEN_77: priority < 18. */
    boolean rule77Priority(Token token) {
        return token.getPriority() < 18;
    }

    /** TOKEN_78: amount < 250. */
    boolean rule78Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_79: score > 33. */
    boolean rule79Score(Token token) {
        return token.getScore() > 33;
    }

    /** TOKEN_80: attempts < 10. */
    boolean rule80Attempts(Token token) {
        return token.getAttempts() < 10;
    }

    /** TOKEN_81: limitAmount > 250. */
    boolean rule81LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_82: feeAmount < 1000. */
    boolean rule82FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_83: term >= 7. */
    boolean rule83Term(Token token) {
        return token.getTerm() >= 7;
    }

    /** TOKEN_84: ratePercent > 24.31. */
    boolean rule84RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("24.31")) > 0;
    }

    /** TOKEN_85: priority > 11. */
    boolean rule85Priority(Token token) {
        return token.getPriority() > 11;
    }

    /** TOKEN_86: amount >= 5000. */
    boolean rule86Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_87: score > 23. */
    boolean rule87Score(Token token) {
        return token.getScore() > 23;
    }

    /** TOKEN_88: attempts > 15. */
    boolean rule88Attempts(Token token) {
        return token.getAttempts() > 15;
    }

    /** TOKEN_89: limitAmount >= 5000. */
    boolean rule89LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_90: feeAmount >= 500. */
    boolean rule90FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_91: term < 39. */
    boolean rule91Term(Token token) {
        return token.getTerm() < 39;
    }

    /** TOKEN_92: ratePercent > 17.53. */
    boolean rule92RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("17.53")) > 0;
    }

    /** TOKEN_93: priority >= 9. */
    boolean rule93Priority(Token token) {
        return token.getPriority() >= 9;
    }

    /** TOKEN_94: amount < 1000. */
    boolean rule94Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_95: score > 28. */
    boolean rule95Score(Token token) {
        return token.getScore() > 28;
    }

    /** TOKEN_96: attempts < 22. */
    boolean rule96Attempts(Token token) {
        return token.getAttempts() < 22;
    }

    /** TOKEN_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_98: feeAmount >= 1000. */
    boolean rule98FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}
