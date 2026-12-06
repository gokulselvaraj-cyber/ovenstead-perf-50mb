package com.ovenstead.cards.ops.service;

import com.ovenstead.cards.ops.domain.Token;
import com.ovenstead.cards.ops.repository.TokenRepository;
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
        if (rule1Term(token)) {
            problems.add("TOKEN_01");
        }
        if (rule2Amount(token)) {
            problems.add("TOKEN_02");
        }
        if (rule3Priority(token)) {
            problems.add("TOKEN_03");
        }
        if (rule4LimitAmount(token)) {
            problems.add("TOKEN_04");
        }
        if (rule5FeeAmount(token)) {
            problems.add("TOKEN_05");
        }
        if (rule6RatePercent(token)) {
            problems.add("TOKEN_06");
        }
        if (rule7Score(token)) {
            problems.add("TOKEN_07");
        }
        if (rule8Attempts(token)) {
            problems.add("TOKEN_08");
        }
        if (rule9Term(token)) {
            problems.add("TOKEN_09");
        }
        if (rule10Amount(token)) {
            problems.add("TOKEN_10");
        }
        if (rule11Priority(token)) {
            problems.add("TOKEN_11");
        }
        if (rule12LimitAmount(token)) {
            problems.add("TOKEN_12");
        }
        if (rule13FeeAmount(token)) {
            problems.add("TOKEN_13");
        }
        if (rule14RatePercent(token)) {
            problems.add("TOKEN_14");
        }
        if (rule15Score(token)) {
            problems.add("TOKEN_15");
        }
        if (rule16Attempts(token)) {
            problems.add("TOKEN_16");
        }
        if (rule17Term(token)) {
            problems.add("TOKEN_17");
        }
        if (rule18Amount(token)) {
            problems.add("TOKEN_18");
        }
        if (rule19Priority(token)) {
            problems.add("TOKEN_19");
        }
        if (rule20LimitAmount(token)) {
            problems.add("TOKEN_20");
        }
        if (rule21FeeAmount(token)) {
            problems.add("TOKEN_21");
        }
        if (rule22RatePercent(token)) {
            problems.add("TOKEN_22");
        }
        if (rule23Score(token)) {
            problems.add("TOKEN_23");
        }
        if (rule24Attempts(token)) {
            problems.add("TOKEN_24");
        }
        if (rule25Term(token)) {
            problems.add("TOKEN_25");
        }
        if (rule26Amount(token)) {
            problems.add("TOKEN_26");
        }
        if (rule27Priority(token)) {
            problems.add("TOKEN_27");
        }
        if (rule28LimitAmount(token)) {
            problems.add("TOKEN_28");
        }
        if (rule29FeeAmount(token)) {
            problems.add("TOKEN_29");
        }
        if (rule30RatePercent(token)) {
            problems.add("TOKEN_30");
        }
        if (rule31Score(token)) {
            problems.add("TOKEN_31");
        }
        if (rule32Attempts(token)) {
            problems.add("TOKEN_32");
        }
        if (rule33Term(token)) {
            problems.add("TOKEN_33");
        }
        if (rule34Amount(token)) {
            problems.add("TOKEN_34");
        }
        if (rule35Priority(token)) {
            problems.add("TOKEN_35");
        }
        if (rule36LimitAmount(token)) {
            problems.add("TOKEN_36");
        }
        if (rule37FeeAmount(token)) {
            problems.add("TOKEN_37");
        }
        if (rule38RatePercent(token)) {
            problems.add("TOKEN_38");
        }
        if (rule39Score(token)) {
            problems.add("TOKEN_39");
        }
        if (rule40Attempts(token)) {
            problems.add("TOKEN_40");
        }
        if (rule41Term(token)) {
            problems.add("TOKEN_41");
        }
        if (rule42Amount(token)) {
            problems.add("TOKEN_42");
        }
        if (rule43Priority(token)) {
            problems.add("TOKEN_43");
        }
        if (rule44LimitAmount(token)) {
            problems.add("TOKEN_44");
        }
        if (rule45FeeAmount(token)) {
            problems.add("TOKEN_45");
        }
        if (rule46RatePercent(token)) {
            problems.add("TOKEN_46");
        }
        if (rule47Score(token)) {
            problems.add("TOKEN_47");
        }
        if (rule48Attempts(token)) {
            problems.add("TOKEN_48");
        }
        if (rule49Term(token)) {
            problems.add("TOKEN_49");
        }
        if (rule50Amount(token)) {
            problems.add("TOKEN_50");
        }
        if (rule51Priority(token)) {
            problems.add("TOKEN_51");
        }
        if (rule52LimitAmount(token)) {
            problems.add("TOKEN_52");
        }
        if (rule53FeeAmount(token)) {
            problems.add("TOKEN_53");
        }
        if (rule54RatePercent(token)) {
            problems.add("TOKEN_54");
        }
        if (rule55Score(token)) {
            problems.add("TOKEN_55");
        }
        if (rule56Attempts(token)) {
            problems.add("TOKEN_56");
        }
        if (rule57Term(token)) {
            problems.add("TOKEN_57");
        }
        if (rule58Amount(token)) {
            problems.add("TOKEN_58");
        }
        if (rule59Priority(token)) {
            problems.add("TOKEN_59");
        }
        if (rule60LimitAmount(token)) {
            problems.add("TOKEN_60");
        }
        if (rule61FeeAmount(token)) {
            problems.add("TOKEN_61");
        }
        if (rule62RatePercent(token)) {
            problems.add("TOKEN_62");
        }
        if (rule63Score(token)) {
            problems.add("TOKEN_63");
        }
        if (rule64Attempts(token)) {
            problems.add("TOKEN_64");
        }
        if (rule65Term(token)) {
            problems.add("TOKEN_65");
        }
        if (rule66Amount(token)) {
            problems.add("TOKEN_66");
        }
        if (rule67Priority(token)) {
            problems.add("TOKEN_67");
        }
        if (rule68LimitAmount(token)) {
            problems.add("TOKEN_68");
        }
        if (rule69FeeAmount(token)) {
            problems.add("TOKEN_69");
        }
        if (rule70RatePercent(token)) {
            problems.add("TOKEN_70");
        }
        if (rule71Score(token)) {
            problems.add("TOKEN_71");
        }
        if (rule72Attempts(token)) {
            problems.add("TOKEN_72");
        }
        if (rule73Term(token)) {
            problems.add("TOKEN_73");
        }
        if (rule74Amount(token)) {
            problems.add("TOKEN_74");
        }
        if (rule75Priority(token)) {
            problems.add("TOKEN_75");
        }
        if (rule76LimitAmount(token)) {
            problems.add("TOKEN_76");
        }
        if (rule77FeeAmount(token)) {
            problems.add("TOKEN_77");
        }
        if (rule78RatePercent(token)) {
            problems.add("TOKEN_78");
        }
        if (rule79Score(token)) {
            problems.add("TOKEN_79");
        }
        if (rule80Attempts(token)) {
            problems.add("TOKEN_80");
        }
        if (rule81Term(token)) {
            problems.add("TOKEN_81");
        }
        if (rule82Amount(token)) {
            problems.add("TOKEN_82");
        }
        if (rule83Priority(token)) {
            problems.add("TOKEN_83");
        }
        if (rule84LimitAmount(token)) {
            problems.add("TOKEN_84");
        }
        if (rule85FeeAmount(token)) {
            problems.add("TOKEN_85");
        }
        if (rule86RatePercent(token)) {
            problems.add("TOKEN_86");
        }
        if (rule87Score(token)) {
            problems.add("TOKEN_87");
        }
        if (rule88Attempts(token)) {
            problems.add("TOKEN_88");
        }
        if (rule89Term(token)) {
            problems.add("TOKEN_89");
        }
        if (rule90Amount(token)) {
            problems.add("TOKEN_90");
        }
        if (rule91Priority(token)) {
            problems.add("TOKEN_91");
        }
        if (rule92LimitAmount(token)) {
            problems.add("TOKEN_92");
        }
        if (rule93FeeAmount(token)) {
            problems.add("TOKEN_93");
        }
        if (rule94RatePercent(token)) {
            problems.add("TOKEN_94");
        }
        if (rule95Score(token)) {
            problems.add("TOKEN_95");
        }
        if (rule96Attempts(token)) {
            problems.add("TOKEN_96");
        }
        if (rule97Term(token)) {
            problems.add("TOKEN_97");
        }
        return problems;
    }

    /** TOKEN_01: term < 25. */
    boolean rule1Term(Token token) {
        return token.getTerm() < 25;
    }

    /** TOKEN_02: amount > 5000. */
    boolean rule2Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_03: priority > 31. */
    boolean rule3Priority(Token token) {
        return token.getPriority() > 31;
    }

    /** TOKEN_04: limitAmount > 250. */
    boolean rule4LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TOKEN_05: feeAmount >= 5000. */
    boolean rule5FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TOKEN_06: ratePercent > 3.76. */
    boolean rule6RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("3.76")) > 0;
    }

    /** TOKEN_07: score >= 25. */
    boolean rule7Score(Token token) {
        return token.getScore() >= 25;
    }

    /** TOKEN_08: attempts < 31. */
    boolean rule8Attempts(Token token) {
        return token.getAttempts() < 31;
    }

    /** TOKEN_09: term < 18. */
    boolean rule9Term(Token token) {
        return token.getTerm() < 18;
    }

    /** TOKEN_10: amount >= 2500. */
    boolean rule10Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_11: priority < 38. */
    boolean rule11Priority(Token token) {
        return token.getPriority() < 38;
    }

    /** TOKEN_12: limitAmount < 500. */
    boolean rule12LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_13: feeAmount < 250. */
    boolean rule13FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_14: ratePercent > 24.11. */
    boolean rule14RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("24.11")) > 0;
    }

    /** TOKEN_15: score > 17. */
    boolean rule15Score(Token token) {
        return token.getScore() > 17;
    }

    /** TOKEN_16: attempts < 32. */
    boolean rule16Attempts(Token token) {
        return token.getAttempts() < 32;
    }

    /** TOKEN_17: term >= 36. */
    boolean rule17Term(Token token) {
        return token.getTerm() >= 36;
    }

    /** TOKEN_18: amount > 25000. */
    boolean rule18Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_19: priority > 36. */
    boolean rule19Priority(Token token) {
        return token.getPriority() > 36;
    }

    /** TOKEN_20: limitAmount >= 500. */
    boolean rule20LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TOKEN_21: feeAmount >= 250. */
    boolean rule21FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_22: ratePercent >= 17.39. */
    boolean rule22RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("17.39")) >= 0;
    }

    /** TOKEN_23: score < 30. */
    boolean rule23Score(Token token) {
        return token.getScore() < 30;
    }

    /** TOKEN_24: attempts >= 13. */
    boolean rule24Attempts(Token token) {
        return token.getAttempts() >= 13;
    }

    /** TOKEN_25: term >= 27. */
    boolean rule25Term(Token token) {
        return token.getTerm() >= 27;
    }

    /** TOKEN_26: amount > 1000. */
    boolean rule26Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_27: priority < 35. */
    boolean rule27Priority(Token token) {
        return token.getPriority() < 35;
    }

    /** TOKEN_28: limitAmount >= 25000. */
    boolean rule28LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TOKEN_29: feeAmount > 25000. */
    boolean rule29FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_30: ratePercent > 11.13. */
    boolean rule30RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("11.13")) > 0;
    }

    /** TOKEN_31: score >= 39. */
    boolean rule31Score(Token token) {
        return token.getScore() >= 39;
    }

    /** TOKEN_32: attempts > 11. */
    boolean rule32Attempts(Token token) {
        return token.getAttempts() > 11;
    }

    /** TOKEN_33: term < 21. */
    boolean rule33Term(Token token) {
        return token.getTerm() < 21;
    }

    /** TOKEN_34: amount >= 2500. */
    boolean rule34Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_35: priority > 32. */
    boolean rule35Priority(Token token) {
        return token.getPriority() > 32;
    }

    /** TOKEN_36: limitAmount > 25000. */
    boolean rule36LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_37: feeAmount < 1000. */
    boolean rule37FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_38: ratePercent < 26.84. */
    boolean rule38RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("26.84")) < 0;
    }

    /** TOKEN_39: score >= 7. */
    boolean rule39Score(Token token) {
        return token.getScore() >= 7;
    }

    /** TOKEN_40: attempts >= 26. */
    boolean rule40Attempts(Token token) {
        return token.getAttempts() >= 26;
    }

    /** TOKEN_41: term >= 23. */
    boolean rule41Term(Token token) {
        return token.getTerm() >= 23;
    }

    /** TOKEN_42: amount > 25000. */
    boolean rule42Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TOKEN_43: priority >= 38. */
    boolean rule43Priority(Token token) {
        return token.getPriority() >= 38;
    }

    /** TOKEN_44: limitAmount < 5000. */
    boolean rule44LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_45: feeAmount < 2500. */
    boolean rule45FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TOKEN_46: ratePercent < 26.6. */
    boolean rule46RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("26.6")) < 0;
    }

    /** TOKEN_47: score < 34. */
    boolean rule47Score(Token token) {
        return token.getScore() < 34;
    }

    /** TOKEN_48: attempts >= 18. */
    boolean rule48Attempts(Token token) {
        return token.getAttempts() >= 18;
    }

    /** TOKEN_49: term > 8. */
    boolean rule49Term(Token token) {
        return token.getTerm() > 8;
    }

    /** TOKEN_50: amount > 5000. */
    boolean rule50Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TOKEN_51: priority >= 17. */
    boolean rule51Priority(Token token) {
        return token.getPriority() >= 17;
    }

    /** TOKEN_52: limitAmount >= 2500. */
    boolean rule52LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TOKEN_53: feeAmount < 250. */
    boolean rule53FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_54: ratePercent > 8.46. */
    boolean rule54RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("8.46")) > 0;
    }

    /** TOKEN_55: score >= 30. */
    boolean rule55Score(Token token) {
        return token.getScore() >= 30;
    }

    /** TOKEN_56: attempts > 4. */
    boolean rule56Attempts(Token token) {
        return token.getAttempts() > 4;
    }

    /** TOKEN_57: term > 32. */
    boolean rule57Term(Token token) {
        return token.getTerm() > 32;
    }

    /** TOKEN_58: amount < 10000. */
    boolean rule58Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TOKEN_59: priority > 26. */
    boolean rule59Priority(Token token) {
        return token.getPriority() > 26;
    }

    /** TOKEN_60: limitAmount < 1000. */
    boolean rule60LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TOKEN_61: feeAmount > 10000. */
    boolean rule61FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TOKEN_62: ratePercent > 13.97. */
    boolean rule62RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("13.97")) > 0;
    }

    /** TOKEN_63: score < 6. */
    boolean rule63Score(Token token) {
        return token.getScore() < 6;
    }

    /** TOKEN_64: attempts >= 8. */
    boolean rule64Attempts(Token token) {
        return token.getAttempts() >= 8;
    }

    /** TOKEN_65: term < 36. */
    boolean rule65Term(Token token) {
        return token.getTerm() < 36;
    }

    /** TOKEN_66: amount >= 250. */
    boolean rule66Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_67: priority > 40. */
    boolean rule67Priority(Token token) {
        return token.getPriority() > 40;
    }

    /** TOKEN_68: limitAmount < 500. */
    boolean rule68LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TOKEN_69: feeAmount > 2500. */
    boolean rule69FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TOKEN_70: ratePercent < 14.0. */
    boolean rule70RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("14.0")) < 0;
    }

    /** TOKEN_71: score > 21. */
    boolean rule71Score(Token token) {
        return token.getScore() > 21;
    }

    /** TOKEN_72: attempts > 30. */
    boolean rule72Attempts(Token token) {
        return token.getAttempts() > 30;
    }

    /** TOKEN_73: term >= 16. */
    boolean rule73Term(Token token) {
        return token.getTerm() >= 16;
    }

    /** TOKEN_74: amount < 250. */
    boolean rule74Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_75: priority > 12. */
    boolean rule75Priority(Token token) {
        return token.getPriority() > 12;
    }

    /** TOKEN_76: limitAmount >= 250. */
    boolean rule76LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TOKEN_77: feeAmount > 1000. */
    boolean rule77FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_78: ratePercent > 26.78. */
    boolean rule78RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("26.78")) > 0;
    }

    /** TOKEN_79: score < 24. */
    boolean rule79Score(Token token) {
        return token.getScore() < 24;
    }

    /** TOKEN_80: attempts >= 27. */
    boolean rule80Attempts(Token token) {
        return token.getAttempts() >= 27;
    }

    /** TOKEN_81: term > 38. */
    boolean rule81Term(Token token) {
        return token.getTerm() > 38;
    }

    /** TOKEN_82: amount < 250. */
    boolean rule82Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TOKEN_83: priority > 6. */
    boolean rule83Priority(Token token) {
        return token.getPriority() > 6;
    }

    /** TOKEN_84: limitAmount > 1000. */
    boolean rule84LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TOKEN_85: feeAmount < 5000. */
    boolean rule85FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TOKEN_86: ratePercent >= 14.91. */
    boolean rule86RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("14.91")) >= 0;
    }

    /** TOKEN_87: score >= 17. */
    boolean rule87Score(Token token) {
        return token.getScore() >= 17;
    }

    /** TOKEN_88: attempts > 17. */
    boolean rule88Attempts(Token token) {
        return token.getAttempts() > 17;
    }

    /** TOKEN_89: term > 38. */
    boolean rule89Term(Token token) {
        return token.getTerm() > 38;
    }

    /** TOKEN_90: amount < 25000. */
    boolean rule90Amount(Token token) {
        return token.getAmount() != null && token.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TOKEN_91: priority > 15. */
    boolean rule91Priority(Token token) {
        return token.getPriority() > 15;
    }

    /** TOKEN_92: limitAmount > 500. */
    boolean rule92LimitAmount(Token token) {
        return token.getLimitAmount() != null && token.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_93: feeAmount > 500. */
    boolean rule93FeeAmount(Token token) {
        return token.getFeeAmount() != null && token.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TOKEN_94: ratePercent >= 28.67. */
    boolean rule94RatePercent(Token token) {
        return token.getRatePercent() != null && token.getRatePercent().compareTo(new BigDecimal("28.67")) >= 0;
    }

    /** TOKEN_95: score >= 38. */
    boolean rule95Score(Token token) {
        return token.getScore() >= 38;
    }

    /** TOKEN_96: attempts < 10. */
    boolean rule96Attempts(Token token) {
        return token.getAttempts() < 10;
    }

    /** TOKEN_97: term < 17. */
    boolean rule97Term(Token token) {
        return token.getTerm() < 17;
    }
}
