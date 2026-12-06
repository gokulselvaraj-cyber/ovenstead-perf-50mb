package com.ovenstead.cards.api2.service;

import com.ovenstead.cards.api2.domain.CardLimit;
import com.ovenstead.cards.api2.repository.CardLimitRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CardLimit. Thresholds agreed with the cards product owner. */
public class CardLimitService {

    private final CardLimitRepository repository;

    public CardLimitService(CardLimitRepository repository) {
        this.repository = repository;
    }

    public CardLimit create(CardLimit cardLimit) {
        List<String> problems = validate(cardLimit);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cardLimit);
    }

    public List<String> validate(CardLimit cardLimit) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2Attempts(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Term(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4Priority(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5Amount(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6FeeAmount(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7Score(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8LimitAmount(cardLimit)) {
            problems.add("CARD_L_08");
        }
        if (rule9RatePercent(cardLimit)) {
            problems.add("CARD_L_09");
        }
        if (rule10Attempts(cardLimit)) {
            problems.add("CARD_L_10");
        }
        if (rule11Term(cardLimit)) {
            problems.add("CARD_L_11");
        }
        if (rule12Priority(cardLimit)) {
            problems.add("CARD_L_12");
        }
        if (rule13Amount(cardLimit)) {
            problems.add("CARD_L_13");
        }
        if (rule14FeeAmount(cardLimit)) {
            problems.add("CARD_L_14");
        }
        if (rule15Score(cardLimit)) {
            problems.add("CARD_L_15");
        }
        if (rule16LimitAmount(cardLimit)) {
            problems.add("CARD_L_16");
        }
        if (rule17RatePercent(cardLimit)) {
            problems.add("CARD_L_17");
        }
        if (rule18Attempts(cardLimit)) {
            problems.add("CARD_L_18");
        }
        if (rule19Term(cardLimit)) {
            problems.add("CARD_L_19");
        }
        if (rule20Priority(cardLimit)) {
            problems.add("CARD_L_20");
        }
        if (rule21Amount(cardLimit)) {
            problems.add("CARD_L_21");
        }
        if (rule22FeeAmount(cardLimit)) {
            problems.add("CARD_L_22");
        }
        if (rule23Score(cardLimit)) {
            problems.add("CARD_L_23");
        }
        if (rule24LimitAmount(cardLimit)) {
            problems.add("CARD_L_24");
        }
        if (rule25RatePercent(cardLimit)) {
            problems.add("CARD_L_25");
        }
        if (rule26Attempts(cardLimit)) {
            problems.add("CARD_L_26");
        }
        if (rule27Term(cardLimit)) {
            problems.add("CARD_L_27");
        }
        if (rule28Priority(cardLimit)) {
            problems.add("CARD_L_28");
        }
        if (rule29Amount(cardLimit)) {
            problems.add("CARD_L_29");
        }
        if (rule30FeeAmount(cardLimit)) {
            problems.add("CARD_L_30");
        }
        if (rule31Score(cardLimit)) {
            problems.add("CARD_L_31");
        }
        if (rule32LimitAmount(cardLimit)) {
            problems.add("CARD_L_32");
        }
        if (rule33RatePercent(cardLimit)) {
            problems.add("CARD_L_33");
        }
        if (rule34Attempts(cardLimit)) {
            problems.add("CARD_L_34");
        }
        if (rule35Term(cardLimit)) {
            problems.add("CARD_L_35");
        }
        if (rule36Priority(cardLimit)) {
            problems.add("CARD_L_36");
        }
        if (rule37Amount(cardLimit)) {
            problems.add("CARD_L_37");
        }
        if (rule38FeeAmount(cardLimit)) {
            problems.add("CARD_L_38");
        }
        if (rule39Score(cardLimit)) {
            problems.add("CARD_L_39");
        }
        if (rule40LimitAmount(cardLimit)) {
            problems.add("CARD_L_40");
        }
        if (rule41RatePercent(cardLimit)) {
            problems.add("CARD_L_41");
        }
        if (rule42Attempts(cardLimit)) {
            problems.add("CARD_L_42");
        }
        if (rule43Term(cardLimit)) {
            problems.add("CARD_L_43");
        }
        if (rule44Priority(cardLimit)) {
            problems.add("CARD_L_44");
        }
        if (rule45Amount(cardLimit)) {
            problems.add("CARD_L_45");
        }
        if (rule46FeeAmount(cardLimit)) {
            problems.add("CARD_L_46");
        }
        if (rule47Score(cardLimit)) {
            problems.add("CARD_L_47");
        }
        if (rule48LimitAmount(cardLimit)) {
            problems.add("CARD_L_48");
        }
        if (rule49RatePercent(cardLimit)) {
            problems.add("CARD_L_49");
        }
        if (rule50Attempts(cardLimit)) {
            problems.add("CARD_L_50");
        }
        if (rule51Term(cardLimit)) {
            problems.add("CARD_L_51");
        }
        if (rule52Priority(cardLimit)) {
            problems.add("CARD_L_52");
        }
        if (rule53Amount(cardLimit)) {
            problems.add("CARD_L_53");
        }
        if (rule54FeeAmount(cardLimit)) {
            problems.add("CARD_L_54");
        }
        if (rule55Score(cardLimit)) {
            problems.add("CARD_L_55");
        }
        if (rule56LimitAmount(cardLimit)) {
            problems.add("CARD_L_56");
        }
        if (rule57RatePercent(cardLimit)) {
            problems.add("CARD_L_57");
        }
        if (rule58Attempts(cardLimit)) {
            problems.add("CARD_L_58");
        }
        if (rule59Term(cardLimit)) {
            problems.add("CARD_L_59");
        }
        if (rule60Priority(cardLimit)) {
            problems.add("CARD_L_60");
        }
        if (rule61Amount(cardLimit)) {
            problems.add("CARD_L_61");
        }
        if (rule62FeeAmount(cardLimit)) {
            problems.add("CARD_L_62");
        }
        if (rule63Score(cardLimit)) {
            problems.add("CARD_L_63");
        }
        if (rule64LimitAmount(cardLimit)) {
            problems.add("CARD_L_64");
        }
        if (rule65RatePercent(cardLimit)) {
            problems.add("CARD_L_65");
        }
        if (rule66Attempts(cardLimit)) {
            problems.add("CARD_L_66");
        }
        if (rule67Term(cardLimit)) {
            problems.add("CARD_L_67");
        }
        if (rule68Priority(cardLimit)) {
            problems.add("CARD_L_68");
        }
        if (rule69Amount(cardLimit)) {
            problems.add("CARD_L_69");
        }
        if (rule70FeeAmount(cardLimit)) {
            problems.add("CARD_L_70");
        }
        if (rule71Score(cardLimit)) {
            problems.add("CARD_L_71");
        }
        if (rule72LimitAmount(cardLimit)) {
            problems.add("CARD_L_72");
        }
        if (rule73RatePercent(cardLimit)) {
            problems.add("CARD_L_73");
        }
        if (rule74Attempts(cardLimit)) {
            problems.add("CARD_L_74");
        }
        if (rule75Term(cardLimit)) {
            problems.add("CARD_L_75");
        }
        if (rule76Priority(cardLimit)) {
            problems.add("CARD_L_76");
        }
        if (rule77Amount(cardLimit)) {
            problems.add("CARD_L_77");
        }
        if (rule78FeeAmount(cardLimit)) {
            problems.add("CARD_L_78");
        }
        if (rule79Score(cardLimit)) {
            problems.add("CARD_L_79");
        }
        if (rule80LimitAmount(cardLimit)) {
            problems.add("CARD_L_80");
        }
        if (rule81RatePercent(cardLimit)) {
            problems.add("CARD_L_81");
        }
        if (rule82Attempts(cardLimit)) {
            problems.add("CARD_L_82");
        }
        if (rule83Term(cardLimit)) {
            problems.add("CARD_L_83");
        }
        if (rule84Priority(cardLimit)) {
            problems.add("CARD_L_84");
        }
        if (rule85Amount(cardLimit)) {
            problems.add("CARD_L_85");
        }
        if (rule86FeeAmount(cardLimit)) {
            problems.add("CARD_L_86");
        }
        if (rule87Score(cardLimit)) {
            problems.add("CARD_L_87");
        }
        if (rule88LimitAmount(cardLimit)) {
            problems.add("CARD_L_88");
        }
        if (rule89RatePercent(cardLimit)) {
            problems.add("CARD_L_89");
        }
        if (rule90Attempts(cardLimit)) {
            problems.add("CARD_L_90");
        }
        if (rule91Term(cardLimit)) {
            problems.add("CARD_L_91");
        }
        if (rule92Priority(cardLimit)) {
            problems.add("CARD_L_92");
        }
        if (rule93Amount(cardLimit)) {
            problems.add("CARD_L_93");
        }
        if (rule94FeeAmount(cardLimit)) {
            problems.add("CARD_L_94");
        }
        if (rule95Score(cardLimit)) {
            problems.add("CARD_L_95");
        }
        if (rule96LimitAmount(cardLimit)) {
            problems.add("CARD_L_96");
        }
        if (rule97RatePercent(cardLimit)) {
            problems.add("CARD_L_97");
        }
        return problems;
    }

    /** CARD_L_01: ratePercent > 1.49. */
    boolean rule1RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("1.49")) > 0;
    }

    /** CARD_L_02: attempts >= 33. */
    boolean rule2Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 33;
    }

    /** CARD_L_03: term > 32. */
    boolean rule3Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 32;
    }

    /** CARD_L_04: priority < 19. */
    boolean rule4Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 19;
    }

    /** CARD_L_05: amount < 25000. */
    boolean rule5Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_06: feeAmount > 1000. */
    boolean rule6FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_07: score > 40. */
    boolean rule7Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 40;
    }

    /** CARD_L_08: limitAmount < 1000. */
    boolean rule8LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_09: ratePercent >= 25.64. */
    boolean rule9RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("25.64")) >= 0;
    }

    /** CARD_L_10: attempts > 22. */
    boolean rule10Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 22;
    }

    /** CARD_L_11: term < 10. */
    boolean rule11Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 10;
    }

    /** CARD_L_12: priority > 10. */
    boolean rule12Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 10;
    }

    /** CARD_L_13: amount >= 5000. */
    boolean rule13Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_14: feeAmount > 2500. */
    boolean rule14FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_15: score < 9. */
    boolean rule15Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 9;
    }

    /** CARD_L_16: limitAmount > 1000. */
    boolean rule16LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_17: ratePercent >= 27.04. */
    boolean rule17RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("27.04")) >= 0;
    }

    /** CARD_L_18: attempts >= 22. */
    boolean rule18Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 22;
    }

    /** CARD_L_19: term < 18. */
    boolean rule19Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 18;
    }

    /** CARD_L_20: priority < 38. */
    boolean rule20Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 38;
    }

    /** CARD_L_21: amount > 500. */
    boolean rule21Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_L_22: feeAmount < 250. */
    boolean rule22FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_23: score > 5. */
    boolean rule23Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 5;
    }

    /** CARD_L_24: limitAmount < 5000. */
    boolean rule24LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_25: ratePercent >= 21.18. */
    boolean rule25RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("21.18")) >= 0;
    }

    /** CARD_L_26: attempts > 30. */
    boolean rule26Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 30;
    }

    /** CARD_L_27: term >= 28. */
    boolean rule27Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 28;
    }

    /** CARD_L_28: priority < 22. */
    boolean rule28Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 22;
    }

    /** CARD_L_29: amount > 10000. */
    boolean rule29Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_30: feeAmount < 250. */
    boolean rule30FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_31: score > 30. */
    boolean rule31Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 30;
    }

    /** CARD_L_32: limitAmount < 250. */
    boolean rule32LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_33: ratePercent >= 0.85. */
    boolean rule33RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("0.85")) >= 0;
    }

    /** CARD_L_34: attempts < 3. */
    boolean rule34Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 3;
    }

    /** CARD_L_35: term > 22. */
    boolean rule35Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 22;
    }

    /** CARD_L_36: priority > 33. */
    boolean rule36Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 33;
    }

    /** CARD_L_37: amount > 10000. */
    boolean rule37Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_38: feeAmount > 5000. */
    boolean rule38FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_39: score >= 12. */
    boolean rule39Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 12;
    }

    /** CARD_L_40: limitAmount < 25000. */
    boolean rule40LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_41: ratePercent >= 23.38. */
    boolean rule41RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("23.38")) >= 0;
    }

    /** CARD_L_42: attempts < 20. */
    boolean rule42Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 20;
    }

    /** CARD_L_43: term >= 9. */
    boolean rule43Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 9;
    }

    /** CARD_L_44: priority < 10. */
    boolean rule44Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 10;
    }

    /** CARD_L_45: amount > 2500. */
    boolean rule45Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_46: feeAmount < 25000. */
    boolean rule46FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_47: score < 8. */
    boolean rule47Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 8;
    }

    /** CARD_L_48: limitAmount > 5000. */
    boolean rule48LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_49: ratePercent > 23.9. */
    boolean rule49RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("23.9")) > 0;
    }

    /** CARD_L_50: attempts > 35. */
    boolean rule50Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 35;
    }

    /** CARD_L_51: term >= 30. */
    boolean rule51Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 30;
    }

    /** CARD_L_52: priority >= 26. */
    boolean rule52Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 26;
    }

    /** CARD_L_53: amount < 1000. */
    boolean rule53Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_54: feeAmount > 250. */
    boolean rule54FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_55: score < 10. */
    boolean rule55Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 10;
    }

    /** CARD_L_56: limitAmount < 5000. */
    boolean rule56LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_57: ratePercent < 10.71. */
    boolean rule57RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("10.71")) < 0;
    }

    /** CARD_L_58: attempts >= 22. */
    boolean rule58Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 22;
    }

    /** CARD_L_59: term >= 27. */
    boolean rule59Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 27;
    }

    /** CARD_L_60: priority >= 4. */
    boolean rule60Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 4;
    }

    /** CARD_L_61: amount < 2500. */
    boolean rule61Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_62: feeAmount > 5000. */
    boolean rule62FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_63: score < 19. */
    boolean rule63Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 19;
    }

    /** CARD_L_64: limitAmount >= 500. */
    boolean rule64LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_65: ratePercent < 28.86. */
    boolean rule65RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("28.86")) < 0;
    }

    /** CARD_L_66: attempts >= 7. */
    boolean rule66Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 7;
    }

    /** CARD_L_67: term > 14. */
    boolean rule67Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 14;
    }

    /** CARD_L_68: priority > 15. */
    boolean rule68Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 15;
    }

    /** CARD_L_69: amount > 2500. */
    boolean rule69Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_70: feeAmount >= 500. */
    boolean rule70FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_71: score > 35. */
    boolean rule71Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 35;
    }

    /** CARD_L_72: limitAmount >= 250. */
    boolean rule72LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_73: ratePercent > 3.97. */
    boolean rule73RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("3.97")) > 0;
    }

    /** CARD_L_74: attempts >= 11. */
    boolean rule74Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 11;
    }

    /** CARD_L_75: term > 13. */
    boolean rule75Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 13;
    }

    /** CARD_L_76: priority >= 13. */
    boolean rule76Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 13;
    }

    /** CARD_L_77: amount > 10000. */
    boolean rule77Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_78: feeAmount < 5000. */
    boolean rule78FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_79: score < 5. */
    boolean rule79Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 5;
    }

    /** CARD_L_80: limitAmount < 2500. */
    boolean rule80LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_81: ratePercent < 21.78. */
    boolean rule81RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("21.78")) < 0;
    }

    /** CARD_L_82: attempts >= 19. */
    boolean rule82Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 19;
    }

    /** CARD_L_83: term < 15. */
    boolean rule83Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 15;
    }

    /** CARD_L_84: priority >= 15. */
    boolean rule84Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 15;
    }

    /** CARD_L_85: amount >= 500. */
    boolean rule85Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_86: feeAmount > 1000. */
    boolean rule86FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_87: score < 25. */
    boolean rule87Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 25;
    }

    /** CARD_L_88: limitAmount < 250. */
    boolean rule88LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_89: ratePercent < 26.4. */
    boolean rule89RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("26.4")) < 0;
    }

    /** CARD_L_90: attempts >= 18. */
    boolean rule90Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 18;
    }

    /** CARD_L_91: term >= 19. */
    boolean rule91Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 19;
    }

    /** CARD_L_92: priority < 4. */
    boolean rule92Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 4;
    }

    /** CARD_L_93: amount < 250. */
    boolean rule93Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_94: feeAmount < 2500. */
    boolean rule94FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_95: score >= 28. */
    boolean rule95Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 28;
    }

    /** CARD_L_96: limitAmount > 2500. */
    boolean rule96LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_97: ratePercent > 4.28. */
    boolean rule97RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("4.28")) > 0;
    }
}
