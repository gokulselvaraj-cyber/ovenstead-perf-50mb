package com.ovenstead.cards.ops2.service;

import com.ovenstead.cards.ops2.domain.CardLimit;
import com.ovenstead.cards.ops2.repository.CardLimitRepository;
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
        if (rule1Score(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2LimitAmount(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Term(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4RatePercent(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5Priority(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6Amount(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7Attempts(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8FeeAmount(cardLimit)) {
            problems.add("CARD_L_08");
        }
        if (rule9Score(cardLimit)) {
            problems.add("CARD_L_09");
        }
        if (rule10LimitAmount(cardLimit)) {
            problems.add("CARD_L_10");
        }
        if (rule11Term(cardLimit)) {
            problems.add("CARD_L_11");
        }
        if (rule12RatePercent(cardLimit)) {
            problems.add("CARD_L_12");
        }
        if (rule13Priority(cardLimit)) {
            problems.add("CARD_L_13");
        }
        if (rule14Amount(cardLimit)) {
            problems.add("CARD_L_14");
        }
        if (rule15Attempts(cardLimit)) {
            problems.add("CARD_L_15");
        }
        if (rule16FeeAmount(cardLimit)) {
            problems.add("CARD_L_16");
        }
        if (rule17Score(cardLimit)) {
            problems.add("CARD_L_17");
        }
        if (rule18LimitAmount(cardLimit)) {
            problems.add("CARD_L_18");
        }
        if (rule19Term(cardLimit)) {
            problems.add("CARD_L_19");
        }
        if (rule20RatePercent(cardLimit)) {
            problems.add("CARD_L_20");
        }
        if (rule21Priority(cardLimit)) {
            problems.add("CARD_L_21");
        }
        if (rule22Amount(cardLimit)) {
            problems.add("CARD_L_22");
        }
        if (rule23Attempts(cardLimit)) {
            problems.add("CARD_L_23");
        }
        if (rule24FeeAmount(cardLimit)) {
            problems.add("CARD_L_24");
        }
        if (rule25Score(cardLimit)) {
            problems.add("CARD_L_25");
        }
        if (rule26LimitAmount(cardLimit)) {
            problems.add("CARD_L_26");
        }
        if (rule27Term(cardLimit)) {
            problems.add("CARD_L_27");
        }
        if (rule28RatePercent(cardLimit)) {
            problems.add("CARD_L_28");
        }
        if (rule29Priority(cardLimit)) {
            problems.add("CARD_L_29");
        }
        if (rule30Amount(cardLimit)) {
            problems.add("CARD_L_30");
        }
        if (rule31Attempts(cardLimit)) {
            problems.add("CARD_L_31");
        }
        if (rule32FeeAmount(cardLimit)) {
            problems.add("CARD_L_32");
        }
        if (rule33Score(cardLimit)) {
            problems.add("CARD_L_33");
        }
        if (rule34LimitAmount(cardLimit)) {
            problems.add("CARD_L_34");
        }
        if (rule35Term(cardLimit)) {
            problems.add("CARD_L_35");
        }
        if (rule36RatePercent(cardLimit)) {
            problems.add("CARD_L_36");
        }
        if (rule37Priority(cardLimit)) {
            problems.add("CARD_L_37");
        }
        if (rule38Amount(cardLimit)) {
            problems.add("CARD_L_38");
        }
        if (rule39Attempts(cardLimit)) {
            problems.add("CARD_L_39");
        }
        if (rule40FeeAmount(cardLimit)) {
            problems.add("CARD_L_40");
        }
        if (rule41Score(cardLimit)) {
            problems.add("CARD_L_41");
        }
        if (rule42LimitAmount(cardLimit)) {
            problems.add("CARD_L_42");
        }
        if (rule43Term(cardLimit)) {
            problems.add("CARD_L_43");
        }
        if (rule44RatePercent(cardLimit)) {
            problems.add("CARD_L_44");
        }
        if (rule45Priority(cardLimit)) {
            problems.add("CARD_L_45");
        }
        if (rule46Amount(cardLimit)) {
            problems.add("CARD_L_46");
        }
        if (rule47Attempts(cardLimit)) {
            problems.add("CARD_L_47");
        }
        if (rule48FeeAmount(cardLimit)) {
            problems.add("CARD_L_48");
        }
        if (rule49Score(cardLimit)) {
            problems.add("CARD_L_49");
        }
        if (rule50LimitAmount(cardLimit)) {
            problems.add("CARD_L_50");
        }
        if (rule51Term(cardLimit)) {
            problems.add("CARD_L_51");
        }
        if (rule52RatePercent(cardLimit)) {
            problems.add("CARD_L_52");
        }
        if (rule53Priority(cardLimit)) {
            problems.add("CARD_L_53");
        }
        if (rule54Amount(cardLimit)) {
            problems.add("CARD_L_54");
        }
        if (rule55Attempts(cardLimit)) {
            problems.add("CARD_L_55");
        }
        if (rule56FeeAmount(cardLimit)) {
            problems.add("CARD_L_56");
        }
        if (rule57Score(cardLimit)) {
            problems.add("CARD_L_57");
        }
        if (rule58LimitAmount(cardLimit)) {
            problems.add("CARD_L_58");
        }
        if (rule59Term(cardLimit)) {
            problems.add("CARD_L_59");
        }
        if (rule60RatePercent(cardLimit)) {
            problems.add("CARD_L_60");
        }
        if (rule61Priority(cardLimit)) {
            problems.add("CARD_L_61");
        }
        if (rule62Amount(cardLimit)) {
            problems.add("CARD_L_62");
        }
        if (rule63Attempts(cardLimit)) {
            problems.add("CARD_L_63");
        }
        if (rule64FeeAmount(cardLimit)) {
            problems.add("CARD_L_64");
        }
        if (rule65Score(cardLimit)) {
            problems.add("CARD_L_65");
        }
        if (rule66LimitAmount(cardLimit)) {
            problems.add("CARD_L_66");
        }
        if (rule67Term(cardLimit)) {
            problems.add("CARD_L_67");
        }
        if (rule68RatePercent(cardLimit)) {
            problems.add("CARD_L_68");
        }
        if (rule69Priority(cardLimit)) {
            problems.add("CARD_L_69");
        }
        if (rule70Amount(cardLimit)) {
            problems.add("CARD_L_70");
        }
        if (rule71Attempts(cardLimit)) {
            problems.add("CARD_L_71");
        }
        if (rule72FeeAmount(cardLimit)) {
            problems.add("CARD_L_72");
        }
        if (rule73Score(cardLimit)) {
            problems.add("CARD_L_73");
        }
        if (rule74LimitAmount(cardLimit)) {
            problems.add("CARD_L_74");
        }
        if (rule75Term(cardLimit)) {
            problems.add("CARD_L_75");
        }
        if (rule76RatePercent(cardLimit)) {
            problems.add("CARD_L_76");
        }
        if (rule77Priority(cardLimit)) {
            problems.add("CARD_L_77");
        }
        if (rule78Amount(cardLimit)) {
            problems.add("CARD_L_78");
        }
        if (rule79Attempts(cardLimit)) {
            problems.add("CARD_L_79");
        }
        if (rule80FeeAmount(cardLimit)) {
            problems.add("CARD_L_80");
        }
        if (rule81Score(cardLimit)) {
            problems.add("CARD_L_81");
        }
        if (rule82LimitAmount(cardLimit)) {
            problems.add("CARD_L_82");
        }
        if (rule83Term(cardLimit)) {
            problems.add("CARD_L_83");
        }
        if (rule84RatePercent(cardLimit)) {
            problems.add("CARD_L_84");
        }
        if (rule85Priority(cardLimit)) {
            problems.add("CARD_L_85");
        }
        if (rule86Amount(cardLimit)) {
            problems.add("CARD_L_86");
        }
        if (rule87Attempts(cardLimit)) {
            problems.add("CARD_L_87");
        }
        if (rule88FeeAmount(cardLimit)) {
            problems.add("CARD_L_88");
        }
        if (rule89Score(cardLimit)) {
            problems.add("CARD_L_89");
        }
        if (rule90LimitAmount(cardLimit)) {
            problems.add("CARD_L_90");
        }
        if (rule91Term(cardLimit)) {
            problems.add("CARD_L_91");
        }
        if (rule92RatePercent(cardLimit)) {
            problems.add("CARD_L_92");
        }
        if (rule93Priority(cardLimit)) {
            problems.add("CARD_L_93");
        }
        if (rule94Amount(cardLimit)) {
            problems.add("CARD_L_94");
        }
        if (rule95Attempts(cardLimit)) {
            problems.add("CARD_L_95");
        }
        if (rule96FeeAmount(cardLimit)) {
            problems.add("CARD_L_96");
        }
        if (rule97Score(cardLimit)) {
            problems.add("CARD_L_97");
        }
        return problems;
    }

    /** CARD_L_01: score < 8. */
    boolean rule1Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 8;
    }

    /** CARD_L_02: limitAmount > 1000. */
    boolean rule2LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_03: term >= 20. */
    boolean rule3Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 20;
    }

    /** CARD_L_04: ratePercent > 21.26. */
    boolean rule4RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("21.26")) > 0;
    }

    /** CARD_L_05: priority > 3. */
    boolean rule5Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 3;
    }

    /** CARD_L_06: amount >= 500. */
    boolean rule6Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_07: attempts >= 36. */
    boolean rule7Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 36;
    }

    /** CARD_L_08: feeAmount > 25000. */
    boolean rule8FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_09: score > 8. */
    boolean rule9Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 8;
    }

    /** CARD_L_10: limitAmount >= 1000. */
    boolean rule10LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_11: term >= 37. */
    boolean rule11Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 37;
    }

    /** CARD_L_12: ratePercent >= 2.04. */
    boolean rule12RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("2.04")) >= 0;
    }

    /** CARD_L_13: priority >= 36. */
    boolean rule13Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 36;
    }

    /** CARD_L_14: amount > 250. */
    boolean rule14Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_15: attempts < 36. */
    boolean rule15Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 36;
    }

    /** CARD_L_16: feeAmount > 250. */
    boolean rule16FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_17: score > 10. */
    boolean rule17Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 10;
    }

    /** CARD_L_18: limitAmount > 1000. */
    boolean rule18LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_19: term >= 33. */
    boolean rule19Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 33;
    }

    /** CARD_L_20: ratePercent < 7.61. */
    boolean rule20RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("7.61")) < 0;
    }

    /** CARD_L_21: priority >= 9. */
    boolean rule21Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 9;
    }

    /** CARD_L_22: amount >= 500. */
    boolean rule22Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_23: attempts > 31. */
    boolean rule23Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 31;
    }

    /** CARD_L_24: feeAmount < 2500. */
    boolean rule24FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_25: score >= 35. */
    boolean rule25Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 35;
    }

    /** CARD_L_26: limitAmount < 25000. */
    boolean rule26LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_27: term > 18. */
    boolean rule27Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 18;
    }

    /** CARD_L_28: ratePercent >= 28.59. */
    boolean rule28RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("28.59")) >= 0;
    }

    /** CARD_L_29: priority < 24. */
    boolean rule29Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 24;
    }

    /** CARD_L_30: amount >= 5000. */
    boolean rule30Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_31: attempts >= 34. */
    boolean rule31Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 34;
    }

    /** CARD_L_32: feeAmount < 250. */
    boolean rule32FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_33: score >= 34. */
    boolean rule33Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 34;
    }

    /** CARD_L_34: limitAmount < 25000. */
    boolean rule34LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_35: term > 5. */
    boolean rule35Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 5;
    }

    /** CARD_L_36: ratePercent < 1.85. */
    boolean rule36RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("1.85")) < 0;
    }

    /** CARD_L_37: priority < 15. */
    boolean rule37Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 15;
    }

    /** CARD_L_38: amount < 250. */
    boolean rule38Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_39: attempts > 37. */
    boolean rule39Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 37;
    }

    /** CARD_L_40: feeAmount >= 1000. */
    boolean rule40FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_41: score > 35. */
    boolean rule41Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 35;
    }

    /** CARD_L_42: limitAmount < 10000. */
    boolean rule42LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_43: term > 37. */
    boolean rule43Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 37;
    }

    /** CARD_L_44: ratePercent >= 10.23. */
    boolean rule44RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("10.23")) >= 0;
    }

    /** CARD_L_45: priority >= 40. */
    boolean rule45Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 40;
    }

    /** CARD_L_46: amount > 2500. */
    boolean rule46Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_47: attempts > 17. */
    boolean rule47Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 17;
    }

    /** CARD_L_48: feeAmount < 1000. */
    boolean rule48FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_49: score > 31. */
    boolean rule49Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 31;
    }

    /** CARD_L_50: limitAmount >= 2500. */
    boolean rule50LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_L_51: term < 32. */
    boolean rule51Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 32;
    }

    /** CARD_L_52: ratePercent > 15.05. */
    boolean rule52RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("15.05")) > 0;
    }

    /** CARD_L_53: priority < 33. */
    boolean rule53Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 33;
    }

    /** CARD_L_54: amount > 25000. */
    boolean rule54Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_55: attempts >= 15. */
    boolean rule55Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 15;
    }

    /** CARD_L_56: feeAmount < 250. */
    boolean rule56FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_57: score > 35. */
    boolean rule57Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 35;
    }

    /** CARD_L_58: limitAmount < 500. */
    boolean rule58LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_59: term > 7. */
    boolean rule59Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 7;
    }

    /** CARD_L_60: ratePercent < 29.72. */
    boolean rule60RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("29.72")) < 0;
    }

    /** CARD_L_61: priority >= 18. */
    boolean rule61Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 18;
    }

    /** CARD_L_62: amount < 2500. */
    boolean rule62Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_63: attempts >= 14. */
    boolean rule63Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 14;
    }

    /** CARD_L_64: feeAmount > 2500. */
    boolean rule64FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_65: score < 18. */
    boolean rule65Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 18;
    }

    /** CARD_L_66: limitAmount > 1000. */
    boolean rule66LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_67: term >= 6. */
    boolean rule67Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 6;
    }

    /** CARD_L_68: ratePercent >= 6.69. */
    boolean rule68RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("6.69")) >= 0;
    }

    /** CARD_L_69: priority >= 20. */
    boolean rule69Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 20;
    }

    /** CARD_L_70: amount < 10000. */
    boolean rule70Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_71: attempts < 23. */
    boolean rule71Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 23;
    }

    /** CARD_L_72: feeAmount >= 10000. */
    boolean rule72FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_L_73: score < 35. */
    boolean rule73Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 35;
    }

    /** CARD_L_74: limitAmount >= 10000. */
    boolean rule74LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_L_75: term > 13. */
    boolean rule75Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 13;
    }

    /** CARD_L_76: ratePercent < 16.17. */
    boolean rule76RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("16.17")) < 0;
    }

    /** CARD_L_77: priority >= 17. */
    boolean rule77Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 17;
    }

    /** CARD_L_78: amount >= 250. */
    boolean rule78Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_79: attempts > 13. */
    boolean rule79Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 13;
    }

    /** CARD_L_80: feeAmount < 25000. */
    boolean rule80FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_81: score >= 34. */
    boolean rule81Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 34;
    }

    /** CARD_L_82: limitAmount < 1000. */
    boolean rule82LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_83: term < 35. */
    boolean rule83Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 35;
    }

    /** CARD_L_84: ratePercent > 6.87. */
    boolean rule84RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("6.87")) > 0;
    }

    /** CARD_L_85: priority >= 4. */
    boolean rule85Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 4;
    }

    /** CARD_L_86: amount > 10000. */
    boolean rule86Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_87: attempts < 25. */
    boolean rule87Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 25;
    }

    /** CARD_L_88: feeAmount < 25000. */
    boolean rule88FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_89: score > 25. */
    boolean rule89Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 25;
    }

    /** CARD_L_90: limitAmount >= 5000. */
    boolean rule90LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_91: term < 14. */
    boolean rule91Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 14;
    }

    /** CARD_L_92: ratePercent < 15.29. */
    boolean rule92RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("15.29")) < 0;
    }

    /** CARD_L_93: priority >= 37. */
    boolean rule93Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 37;
    }

    /** CARD_L_94: amount < 5000. */
    boolean rule94Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_95: attempts > 12. */
    boolean rule95Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 12;
    }

    /** CARD_L_96: feeAmount < 500. */
    boolean rule96FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_97: score < 19. */
    boolean rule97Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 19;
    }
}
