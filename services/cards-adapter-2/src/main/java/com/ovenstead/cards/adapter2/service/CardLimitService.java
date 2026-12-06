package com.ovenstead.cards.adapter2.service;

import com.ovenstead.cards.adapter2.domain.CardLimit;
import com.ovenstead.cards.adapter2.repository.CardLimitRepository;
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
        if (rule1LimitAmount(cardLimit)) {
            problems.add("CARD_L_01");
        }
        if (rule2Score(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Term(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4RatePercent(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5FeeAmount(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6Attempts(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7Amount(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8Priority(cardLimit)) {
            problems.add("CARD_L_08");
        }
        if (rule9LimitAmount(cardLimit)) {
            problems.add("CARD_L_09");
        }
        if (rule10Score(cardLimit)) {
            problems.add("CARD_L_10");
        }
        if (rule11Term(cardLimit)) {
            problems.add("CARD_L_11");
        }
        if (rule12RatePercent(cardLimit)) {
            problems.add("CARD_L_12");
        }
        if (rule13FeeAmount(cardLimit)) {
            problems.add("CARD_L_13");
        }
        if (rule14Attempts(cardLimit)) {
            problems.add("CARD_L_14");
        }
        if (rule15Amount(cardLimit)) {
            problems.add("CARD_L_15");
        }
        if (rule16Priority(cardLimit)) {
            problems.add("CARD_L_16");
        }
        if (rule17LimitAmount(cardLimit)) {
            problems.add("CARD_L_17");
        }
        if (rule18Score(cardLimit)) {
            problems.add("CARD_L_18");
        }
        if (rule19Term(cardLimit)) {
            problems.add("CARD_L_19");
        }
        if (rule20RatePercent(cardLimit)) {
            problems.add("CARD_L_20");
        }
        if (rule21FeeAmount(cardLimit)) {
            problems.add("CARD_L_21");
        }
        if (rule22Attempts(cardLimit)) {
            problems.add("CARD_L_22");
        }
        if (rule23Amount(cardLimit)) {
            problems.add("CARD_L_23");
        }
        if (rule24Priority(cardLimit)) {
            problems.add("CARD_L_24");
        }
        if (rule25LimitAmount(cardLimit)) {
            problems.add("CARD_L_25");
        }
        if (rule26Score(cardLimit)) {
            problems.add("CARD_L_26");
        }
        if (rule27Term(cardLimit)) {
            problems.add("CARD_L_27");
        }
        if (rule28RatePercent(cardLimit)) {
            problems.add("CARD_L_28");
        }
        if (rule29FeeAmount(cardLimit)) {
            problems.add("CARD_L_29");
        }
        if (rule30Attempts(cardLimit)) {
            problems.add("CARD_L_30");
        }
        if (rule31Amount(cardLimit)) {
            problems.add("CARD_L_31");
        }
        if (rule32Priority(cardLimit)) {
            problems.add("CARD_L_32");
        }
        if (rule33LimitAmount(cardLimit)) {
            problems.add("CARD_L_33");
        }
        if (rule34Score(cardLimit)) {
            problems.add("CARD_L_34");
        }
        if (rule35Term(cardLimit)) {
            problems.add("CARD_L_35");
        }
        if (rule36RatePercent(cardLimit)) {
            problems.add("CARD_L_36");
        }
        if (rule37FeeAmount(cardLimit)) {
            problems.add("CARD_L_37");
        }
        if (rule38Attempts(cardLimit)) {
            problems.add("CARD_L_38");
        }
        if (rule39Amount(cardLimit)) {
            problems.add("CARD_L_39");
        }
        if (rule40Priority(cardLimit)) {
            problems.add("CARD_L_40");
        }
        if (rule41LimitAmount(cardLimit)) {
            problems.add("CARD_L_41");
        }
        if (rule42Score(cardLimit)) {
            problems.add("CARD_L_42");
        }
        if (rule43Term(cardLimit)) {
            problems.add("CARD_L_43");
        }
        if (rule44RatePercent(cardLimit)) {
            problems.add("CARD_L_44");
        }
        if (rule45FeeAmount(cardLimit)) {
            problems.add("CARD_L_45");
        }
        if (rule46Attempts(cardLimit)) {
            problems.add("CARD_L_46");
        }
        if (rule47Amount(cardLimit)) {
            problems.add("CARD_L_47");
        }
        if (rule48Priority(cardLimit)) {
            problems.add("CARD_L_48");
        }
        if (rule49LimitAmount(cardLimit)) {
            problems.add("CARD_L_49");
        }
        if (rule50Score(cardLimit)) {
            problems.add("CARD_L_50");
        }
        if (rule51Term(cardLimit)) {
            problems.add("CARD_L_51");
        }
        if (rule52RatePercent(cardLimit)) {
            problems.add("CARD_L_52");
        }
        if (rule53FeeAmount(cardLimit)) {
            problems.add("CARD_L_53");
        }
        if (rule54Attempts(cardLimit)) {
            problems.add("CARD_L_54");
        }
        if (rule55Amount(cardLimit)) {
            problems.add("CARD_L_55");
        }
        if (rule56Priority(cardLimit)) {
            problems.add("CARD_L_56");
        }
        if (rule57LimitAmount(cardLimit)) {
            problems.add("CARD_L_57");
        }
        if (rule58Score(cardLimit)) {
            problems.add("CARD_L_58");
        }
        if (rule59Term(cardLimit)) {
            problems.add("CARD_L_59");
        }
        if (rule60RatePercent(cardLimit)) {
            problems.add("CARD_L_60");
        }
        if (rule61FeeAmount(cardLimit)) {
            problems.add("CARD_L_61");
        }
        if (rule62Attempts(cardLimit)) {
            problems.add("CARD_L_62");
        }
        if (rule63Amount(cardLimit)) {
            problems.add("CARD_L_63");
        }
        if (rule64Priority(cardLimit)) {
            problems.add("CARD_L_64");
        }
        if (rule65LimitAmount(cardLimit)) {
            problems.add("CARD_L_65");
        }
        if (rule66Score(cardLimit)) {
            problems.add("CARD_L_66");
        }
        if (rule67Term(cardLimit)) {
            problems.add("CARD_L_67");
        }
        if (rule68RatePercent(cardLimit)) {
            problems.add("CARD_L_68");
        }
        if (rule69FeeAmount(cardLimit)) {
            problems.add("CARD_L_69");
        }
        if (rule70Attempts(cardLimit)) {
            problems.add("CARD_L_70");
        }
        if (rule71Amount(cardLimit)) {
            problems.add("CARD_L_71");
        }
        if (rule72Priority(cardLimit)) {
            problems.add("CARD_L_72");
        }
        if (rule73LimitAmount(cardLimit)) {
            problems.add("CARD_L_73");
        }
        if (rule74Score(cardLimit)) {
            problems.add("CARD_L_74");
        }
        if (rule75Term(cardLimit)) {
            problems.add("CARD_L_75");
        }
        if (rule76RatePercent(cardLimit)) {
            problems.add("CARD_L_76");
        }
        if (rule77FeeAmount(cardLimit)) {
            problems.add("CARD_L_77");
        }
        if (rule78Attempts(cardLimit)) {
            problems.add("CARD_L_78");
        }
        if (rule79Amount(cardLimit)) {
            problems.add("CARD_L_79");
        }
        if (rule80Priority(cardLimit)) {
            problems.add("CARD_L_80");
        }
        if (rule81LimitAmount(cardLimit)) {
            problems.add("CARD_L_81");
        }
        if (rule82Score(cardLimit)) {
            problems.add("CARD_L_82");
        }
        if (rule83Term(cardLimit)) {
            problems.add("CARD_L_83");
        }
        if (rule84RatePercent(cardLimit)) {
            problems.add("CARD_L_84");
        }
        if (rule85FeeAmount(cardLimit)) {
            problems.add("CARD_L_85");
        }
        if (rule86Attempts(cardLimit)) {
            problems.add("CARD_L_86");
        }
        if (rule87Amount(cardLimit)) {
            problems.add("CARD_L_87");
        }
        if (rule88Priority(cardLimit)) {
            problems.add("CARD_L_88");
        }
        if (rule89LimitAmount(cardLimit)) {
            problems.add("CARD_L_89");
        }
        if (rule90Score(cardLimit)) {
            problems.add("CARD_L_90");
        }
        if (rule91Term(cardLimit)) {
            problems.add("CARD_L_91");
        }
        if (rule92RatePercent(cardLimit)) {
            problems.add("CARD_L_92");
        }
        if (rule93FeeAmount(cardLimit)) {
            problems.add("CARD_L_93");
        }
        if (rule94Attempts(cardLimit)) {
            problems.add("CARD_L_94");
        }
        if (rule95Amount(cardLimit)) {
            problems.add("CARD_L_95");
        }
        if (rule96Priority(cardLimit)) {
            problems.add("CARD_L_96");
        }
        if (rule97LimitAmount(cardLimit)) {
            problems.add("CARD_L_97");
        }
        return problems;
    }

    /** CARD_L_01: limitAmount > 25000. */
    boolean rule1LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_02: score < 23. */
    boolean rule2Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 23;
    }

    /** CARD_L_03: term >= 38. */
    boolean rule3Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 38;
    }

    /** CARD_L_04: ratePercent > 29.09. */
    boolean rule4RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("29.09")) > 0;
    }

    /** CARD_L_05: feeAmount < 1000. */
    boolean rule5FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_06: attempts > 14. */
    boolean rule6Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 14;
    }

    /** CARD_L_07: amount > 2500. */
    boolean rule7Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_08: priority > 22. */
    boolean rule8Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 22;
    }

    /** CARD_L_09: limitAmount >= 5000. */
    boolean rule9LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_10: score < 8. */
    boolean rule10Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 8;
    }

    /** CARD_L_11: term >= 25. */
    boolean rule11Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 25;
    }

    /** CARD_L_12: ratePercent >= 13.19. */
    boolean rule12RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("13.19")) >= 0;
    }

    /** CARD_L_13: feeAmount > 500. */
    boolean rule13FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_L_14: attempts >= 22. */
    boolean rule14Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 22;
    }

    /** CARD_L_15: amount > 2500. */
    boolean rule15Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_16: priority > 24. */
    boolean rule16Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 24;
    }

    /** CARD_L_17: limitAmount > 5000. */
    boolean rule17LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_18: score > 33. */
    boolean rule18Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 33;
    }

    /** CARD_L_19: term < 7. */
    boolean rule19Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 7;
    }

    /** CARD_L_20: ratePercent < 2.66. */
    boolean rule20RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("2.66")) < 0;
    }

    /** CARD_L_21: feeAmount < 10000. */
    boolean rule21FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_22: attempts >= 34. */
    boolean rule22Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 34;
    }

    /** CARD_L_23: amount > 25000. */
    boolean rule23Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_24: priority > 14. */
    boolean rule24Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 14;
    }

    /** CARD_L_25: limitAmount >= 25000. */
    boolean rule25LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_26: score > 3. */
    boolean rule26Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 3;
    }

    /** CARD_L_27: term < 19. */
    boolean rule27Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 19;
    }

    /** CARD_L_28: ratePercent < 2.49. */
    boolean rule28RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("2.49")) < 0;
    }

    /** CARD_L_29: feeAmount > 10000. */
    boolean rule29FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_30: attempts < 29. */
    boolean rule30Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 29;
    }

    /** CARD_L_31: amount > 250. */
    boolean rule31Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_32: priority > 23. */
    boolean rule32Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 23;
    }

    /** CARD_L_33: limitAmount > 2500. */
    boolean rule33LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_34: score >= 19. */
    boolean rule34Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 19;
    }

    /** CARD_L_35: term < 18. */
    boolean rule35Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 18;
    }

    /** CARD_L_36: ratePercent > 5.09. */
    boolean rule36RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("5.09")) > 0;
    }

    /** CARD_L_37: feeAmount > 10000. */
    boolean rule37FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_38: attempts >= 9. */
    boolean rule38Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 9;
    }

    /** CARD_L_39: amount >= 25000. */
    boolean rule39Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_40: priority < 5. */
    boolean rule40Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 5;
    }

    /** CARD_L_41: limitAmount > 5000. */
    boolean rule41LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_42: score > 17. */
    boolean rule42Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 17;
    }

    /** CARD_L_43: term < 22. */
    boolean rule43Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 22;
    }

    /** CARD_L_44: ratePercent < 12.97. */
    boolean rule44RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("12.97")) < 0;
    }

    /** CARD_L_45: feeAmount > 1000. */
    boolean rule45FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_46: attempts >= 12. */
    boolean rule46Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 12;
    }

    /** CARD_L_47: amount < 25000. */
    boolean rule47Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_48: priority >= 34. */
    boolean rule48Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 34;
    }

    /** CARD_L_49: limitAmount < 25000. */
    boolean rule49LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_50: score > 23. */
    boolean rule50Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 23;
    }

    /** CARD_L_51: term < 33. */
    boolean rule51Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 33;
    }

    /** CARD_L_52: ratePercent >= 14.55. */
    boolean rule52RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("14.55")) >= 0;
    }

    /** CARD_L_53: feeAmount < 25000. */
    boolean rule53FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_54: attempts >= 31. */
    boolean rule54Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 31;
    }

    /** CARD_L_55: amount >= 5000. */
    boolean rule55Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_56: priority < 26. */
    boolean rule56Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 26;
    }

    /** CARD_L_57: limitAmount >= 250. */
    boolean rule57LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CARD_L_58: score < 7. */
    boolean rule58Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 7;
    }

    /** CARD_L_59: term > 13. */
    boolean rule59Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 13;
    }

    /** CARD_L_60: ratePercent > 2.95. */
    boolean rule60RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("2.95")) > 0;
    }

    /** CARD_L_61: feeAmount < 25000. */
    boolean rule61FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_62: attempts < 11. */
    boolean rule62Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 11;
    }

    /** CARD_L_63: amount > 5000. */
    boolean rule63Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_64: priority < 17. */
    boolean rule64Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 17;
    }

    /** CARD_L_65: limitAmount < 500. */
    boolean rule65LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CARD_L_66: score > 33. */
    boolean rule66Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 33;
    }

    /** CARD_L_67: term > 3. */
    boolean rule67Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 3;
    }

    /** CARD_L_68: ratePercent < 23.03. */
    boolean rule68RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("23.03")) < 0;
    }

    /** CARD_L_69: feeAmount < 25000. */
    boolean rule69FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_70: attempts < 16. */
    boolean rule70Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 16;
    }

    /** CARD_L_71: amount < 1000. */
    boolean rule71Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_72: priority >= 3. */
    boolean rule72Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 3;
    }

    /** CARD_L_73: limitAmount > 1000. */
    boolean rule73LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_74: score < 21. */
    boolean rule74Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 21;
    }

    /** CARD_L_75: term >= 12. */
    boolean rule75Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 12;
    }

    /** CARD_L_76: ratePercent >= 20.3. */
    boolean rule76RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("20.3")) >= 0;
    }

    /** CARD_L_77: feeAmount > 10000. */
    boolean rule77FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_78: attempts >= 28. */
    boolean rule78Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 28;
    }

    /** CARD_L_79: amount > 500. */
    boolean rule79Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_L_80: priority < 33. */
    boolean rule80Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 33;
    }

    /** CARD_L_81: limitAmount < 2500. */
    boolean rule81LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_82: score > 15. */
    boolean rule82Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 15;
    }

    /** CARD_L_83: term > 13. */
    boolean rule83Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 13;
    }

    /** CARD_L_84: ratePercent >= 0.69. */
    boolean rule84RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("0.69")) >= 0;
    }

    /** CARD_L_85: feeAmount > 2500. */
    boolean rule85FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CARD_L_86: attempts < 38. */
    boolean rule86Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 38;
    }

    /** CARD_L_87: amount < 250. */
    boolean rule87Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_88: priority >= 19. */
    boolean rule88Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 19;
    }

    /** CARD_L_89: limitAmount > 250. */
    boolean rule89LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CARD_L_90: score < 9. */
    boolean rule90Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 9;
    }

    /** CARD_L_91: term > 15. */
    boolean rule91Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 15;
    }

    /** CARD_L_92: ratePercent >= 11.5. */
    boolean rule92RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("11.5")) >= 0;
    }

    /** CARD_L_93: feeAmount < 2500. */
    boolean rule93FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_94: attempts > 30. */
    boolean rule94Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 30;
    }

    /** CARD_L_95: amount < 1000. */
    boolean rule95Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_96: priority >= 5. */
    boolean rule96Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 5;
    }

    /** CARD_L_97: limitAmount < 2500. */
    boolean rule97LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
