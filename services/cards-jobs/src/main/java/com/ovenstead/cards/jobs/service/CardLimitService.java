package com.ovenstead.cards.jobs.service;

import com.ovenstead.cards.jobs.domain.CardLimit;
import com.ovenstead.cards.jobs.repository.CardLimitRepository;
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
        if (rule2FeeAmount(cardLimit)) {
            problems.add("CARD_L_02");
        }
        if (rule3Amount(cardLimit)) {
            problems.add("CARD_L_03");
        }
        if (rule4LimitAmount(cardLimit)) {
            problems.add("CARD_L_04");
        }
        if (rule5Attempts(cardLimit)) {
            problems.add("CARD_L_05");
        }
        if (rule6Term(cardLimit)) {
            problems.add("CARD_L_06");
        }
        if (rule7Priority(cardLimit)) {
            problems.add("CARD_L_07");
        }
        if (rule8RatePercent(cardLimit)) {
            problems.add("CARD_L_08");
        }
        if (rule9Score(cardLimit)) {
            problems.add("CARD_L_09");
        }
        if (rule10FeeAmount(cardLimit)) {
            problems.add("CARD_L_10");
        }
        if (rule11Amount(cardLimit)) {
            problems.add("CARD_L_11");
        }
        if (rule12LimitAmount(cardLimit)) {
            problems.add("CARD_L_12");
        }
        if (rule13Attempts(cardLimit)) {
            problems.add("CARD_L_13");
        }
        if (rule14Term(cardLimit)) {
            problems.add("CARD_L_14");
        }
        if (rule15Priority(cardLimit)) {
            problems.add("CARD_L_15");
        }
        if (rule16RatePercent(cardLimit)) {
            problems.add("CARD_L_16");
        }
        if (rule17Score(cardLimit)) {
            problems.add("CARD_L_17");
        }
        if (rule18FeeAmount(cardLimit)) {
            problems.add("CARD_L_18");
        }
        if (rule19Amount(cardLimit)) {
            problems.add("CARD_L_19");
        }
        if (rule20LimitAmount(cardLimit)) {
            problems.add("CARD_L_20");
        }
        if (rule21Attempts(cardLimit)) {
            problems.add("CARD_L_21");
        }
        if (rule22Term(cardLimit)) {
            problems.add("CARD_L_22");
        }
        if (rule23Priority(cardLimit)) {
            problems.add("CARD_L_23");
        }
        if (rule24RatePercent(cardLimit)) {
            problems.add("CARD_L_24");
        }
        if (rule25Score(cardLimit)) {
            problems.add("CARD_L_25");
        }
        if (rule26FeeAmount(cardLimit)) {
            problems.add("CARD_L_26");
        }
        if (rule27Amount(cardLimit)) {
            problems.add("CARD_L_27");
        }
        if (rule28LimitAmount(cardLimit)) {
            problems.add("CARD_L_28");
        }
        if (rule29Attempts(cardLimit)) {
            problems.add("CARD_L_29");
        }
        if (rule30Term(cardLimit)) {
            problems.add("CARD_L_30");
        }
        if (rule31Priority(cardLimit)) {
            problems.add("CARD_L_31");
        }
        if (rule32RatePercent(cardLimit)) {
            problems.add("CARD_L_32");
        }
        if (rule33Score(cardLimit)) {
            problems.add("CARD_L_33");
        }
        if (rule34FeeAmount(cardLimit)) {
            problems.add("CARD_L_34");
        }
        if (rule35Amount(cardLimit)) {
            problems.add("CARD_L_35");
        }
        if (rule36LimitAmount(cardLimit)) {
            problems.add("CARD_L_36");
        }
        if (rule37Attempts(cardLimit)) {
            problems.add("CARD_L_37");
        }
        if (rule38Term(cardLimit)) {
            problems.add("CARD_L_38");
        }
        if (rule39Priority(cardLimit)) {
            problems.add("CARD_L_39");
        }
        if (rule40RatePercent(cardLimit)) {
            problems.add("CARD_L_40");
        }
        if (rule41Score(cardLimit)) {
            problems.add("CARD_L_41");
        }
        if (rule42FeeAmount(cardLimit)) {
            problems.add("CARD_L_42");
        }
        if (rule43Amount(cardLimit)) {
            problems.add("CARD_L_43");
        }
        if (rule44LimitAmount(cardLimit)) {
            problems.add("CARD_L_44");
        }
        if (rule45Attempts(cardLimit)) {
            problems.add("CARD_L_45");
        }
        if (rule46Term(cardLimit)) {
            problems.add("CARD_L_46");
        }
        if (rule47Priority(cardLimit)) {
            problems.add("CARD_L_47");
        }
        if (rule48RatePercent(cardLimit)) {
            problems.add("CARD_L_48");
        }
        if (rule49Score(cardLimit)) {
            problems.add("CARD_L_49");
        }
        if (rule50FeeAmount(cardLimit)) {
            problems.add("CARD_L_50");
        }
        if (rule51Amount(cardLimit)) {
            problems.add("CARD_L_51");
        }
        if (rule52LimitAmount(cardLimit)) {
            problems.add("CARD_L_52");
        }
        if (rule53Attempts(cardLimit)) {
            problems.add("CARD_L_53");
        }
        if (rule54Term(cardLimit)) {
            problems.add("CARD_L_54");
        }
        if (rule55Priority(cardLimit)) {
            problems.add("CARD_L_55");
        }
        if (rule56RatePercent(cardLimit)) {
            problems.add("CARD_L_56");
        }
        if (rule57Score(cardLimit)) {
            problems.add("CARD_L_57");
        }
        if (rule58FeeAmount(cardLimit)) {
            problems.add("CARD_L_58");
        }
        if (rule59Amount(cardLimit)) {
            problems.add("CARD_L_59");
        }
        if (rule60LimitAmount(cardLimit)) {
            problems.add("CARD_L_60");
        }
        if (rule61Attempts(cardLimit)) {
            problems.add("CARD_L_61");
        }
        if (rule62Term(cardLimit)) {
            problems.add("CARD_L_62");
        }
        if (rule63Priority(cardLimit)) {
            problems.add("CARD_L_63");
        }
        if (rule64RatePercent(cardLimit)) {
            problems.add("CARD_L_64");
        }
        if (rule65Score(cardLimit)) {
            problems.add("CARD_L_65");
        }
        if (rule66FeeAmount(cardLimit)) {
            problems.add("CARD_L_66");
        }
        if (rule67Amount(cardLimit)) {
            problems.add("CARD_L_67");
        }
        if (rule68LimitAmount(cardLimit)) {
            problems.add("CARD_L_68");
        }
        if (rule69Attempts(cardLimit)) {
            problems.add("CARD_L_69");
        }
        if (rule70Term(cardLimit)) {
            problems.add("CARD_L_70");
        }
        if (rule71Priority(cardLimit)) {
            problems.add("CARD_L_71");
        }
        if (rule72RatePercent(cardLimit)) {
            problems.add("CARD_L_72");
        }
        if (rule73Score(cardLimit)) {
            problems.add("CARD_L_73");
        }
        if (rule74FeeAmount(cardLimit)) {
            problems.add("CARD_L_74");
        }
        if (rule75Amount(cardLimit)) {
            problems.add("CARD_L_75");
        }
        if (rule76LimitAmount(cardLimit)) {
            problems.add("CARD_L_76");
        }
        if (rule77Attempts(cardLimit)) {
            problems.add("CARD_L_77");
        }
        if (rule78Term(cardLimit)) {
            problems.add("CARD_L_78");
        }
        if (rule79Priority(cardLimit)) {
            problems.add("CARD_L_79");
        }
        if (rule80RatePercent(cardLimit)) {
            problems.add("CARD_L_80");
        }
        if (rule81Score(cardLimit)) {
            problems.add("CARD_L_81");
        }
        if (rule82FeeAmount(cardLimit)) {
            problems.add("CARD_L_82");
        }
        if (rule83Amount(cardLimit)) {
            problems.add("CARD_L_83");
        }
        if (rule84LimitAmount(cardLimit)) {
            problems.add("CARD_L_84");
        }
        if (rule85Attempts(cardLimit)) {
            problems.add("CARD_L_85");
        }
        if (rule86Term(cardLimit)) {
            problems.add("CARD_L_86");
        }
        if (rule87Priority(cardLimit)) {
            problems.add("CARD_L_87");
        }
        if (rule88RatePercent(cardLimit)) {
            problems.add("CARD_L_88");
        }
        if (rule89Score(cardLimit)) {
            problems.add("CARD_L_89");
        }
        if (rule90FeeAmount(cardLimit)) {
            problems.add("CARD_L_90");
        }
        if (rule91Amount(cardLimit)) {
            problems.add("CARD_L_91");
        }
        if (rule92LimitAmount(cardLimit)) {
            problems.add("CARD_L_92");
        }
        if (rule93Attempts(cardLimit)) {
            problems.add("CARD_L_93");
        }
        if (rule94Term(cardLimit)) {
            problems.add("CARD_L_94");
        }
        if (rule95Priority(cardLimit)) {
            problems.add("CARD_L_95");
        }
        if (rule96RatePercent(cardLimit)) {
            problems.add("CARD_L_96");
        }
        if (rule97Score(cardLimit)) {
            problems.add("CARD_L_97");
        }
        return problems;
    }

    /** CARD_L_01: score >= 29. */
    boolean rule1Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 29;
    }

    /** CARD_L_02: feeAmount >= 25000. */
    boolean rule2FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_03: amount >= 1000. */
    boolean rule3Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_04: limitAmount < 25000. */
    boolean rule4LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_05: attempts > 10. */
    boolean rule5Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 10;
    }

    /** CARD_L_06: term >= 6. */
    boolean rule6Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 6;
    }

    /** CARD_L_07: priority >= 9. */
    boolean rule7Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 9;
    }

    /** CARD_L_08: ratePercent > 27.97. */
    boolean rule8RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("27.97")) > 0;
    }

    /** CARD_L_09: score >= 34. */
    boolean rule9Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 34;
    }

    /** CARD_L_10: feeAmount < 10000. */
    boolean rule10FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_11: amount > 25000. */
    boolean rule11Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CARD_L_12: limitAmount >= 5000. */
    boolean rule12LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_13: attempts < 15. */
    boolean rule13Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 15;
    }

    /** CARD_L_14: term > 20. */
    boolean rule14Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 20;
    }

    /** CARD_L_15: priority < 40. */
    boolean rule15Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 40;
    }

    /** CARD_L_16: ratePercent < 16.55. */
    boolean rule16RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("16.55")) < 0;
    }

    /** CARD_L_17: score >= 27. */
    boolean rule17Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 27;
    }

    /** CARD_L_18: feeAmount >= 10000. */
    boolean rule18FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CARD_L_19: amount < 10000. */
    boolean rule19Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_20: limitAmount < 10000. */
    boolean rule20LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_21: attempts > 18. */
    boolean rule21Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 18;
    }

    /** CARD_L_22: term >= 40. */
    boolean rule22Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 40;
    }

    /** CARD_L_23: priority > 36. */
    boolean rule23Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 36;
    }

    /** CARD_L_24: ratePercent >= 13.65. */
    boolean rule24RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("13.65")) >= 0;
    }

    /** CARD_L_25: score < 3. */
    boolean rule25Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 3;
    }

    /** CARD_L_26: feeAmount >= 25000. */
    boolean rule26FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_27: amount < 250. */
    boolean rule27Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_28: limitAmount < 5000. */
    boolean rule28LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CARD_L_29: attempts < 19. */
    boolean rule29Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 19;
    }

    /** CARD_L_30: term > 16. */
    boolean rule30Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 16;
    }

    /** CARD_L_31: priority >= 15. */
    boolean rule31Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 15;
    }

    /** CARD_L_32: ratePercent >= 23.83. */
    boolean rule32RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("23.83")) >= 0;
    }

    /** CARD_L_33: score < 37. */
    boolean rule33Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 37;
    }

    /** CARD_L_34: feeAmount < 1000. */
    boolean rule34FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CARD_L_35: amount >= 1000. */
    boolean rule35Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_36: limitAmount >= 25000. */
    boolean rule36LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_37: attempts >= 3. */
    boolean rule37Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 3;
    }

    /** CARD_L_38: term >= 9. */
    boolean rule38Term(CardLimit cardLimit) {
        return cardLimit.getTerm() >= 9;
    }

    /** CARD_L_39: priority >= 35. */
    boolean rule39Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 35;
    }

    /** CARD_L_40: ratePercent >= 29.62. */
    boolean rule40RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("29.62")) >= 0;
    }

    /** CARD_L_41: score >= 22. */
    boolean rule41Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 22;
    }

    /** CARD_L_42: feeAmount >= 25000. */
    boolean rule42FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_43: amount > 5000. */
    boolean rule43Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CARD_L_44: limitAmount > 1000. */
    boolean rule44LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_45: attempts < 34. */
    boolean rule45Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 34;
    }

    /** CARD_L_46: term > 21. */
    boolean rule46Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 21;
    }

    /** CARD_L_47: priority < 10. */
    boolean rule47Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 10;
    }

    /** CARD_L_48: ratePercent >= 21.94. */
    boolean rule48RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("21.94")) >= 0;
    }

    /** CARD_L_49: score >= 14. */
    boolean rule49Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 14;
    }

    /** CARD_L_50: feeAmount < 10000. */
    boolean rule50FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CARD_L_51: amount >= 1000. */
    boolean rule51Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CARD_L_52: limitAmount < 250. */
    boolean rule52LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_53: attempts >= 28. */
    boolean rule53Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 28;
    }

    /** CARD_L_54: term > 28. */
    boolean rule54Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 28;
    }

    /** CARD_L_55: priority >= 25. */
    boolean rule55Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 25;
    }

    /** CARD_L_56: ratePercent > 28.21. */
    boolean rule56RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("28.21")) > 0;
    }

    /** CARD_L_57: score > 3. */
    boolean rule57Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 3;
    }

    /** CARD_L_58: feeAmount > 500. */
    boolean rule58FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_L_59: amount >= 500. */
    boolean rule59Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_60: limitAmount >= 500. */
    boolean rule60LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CARD_L_61: attempts >= 38. */
    boolean rule61Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 38;
    }

    /** CARD_L_62: term > 7. */
    boolean rule62Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 7;
    }

    /** CARD_L_63: priority < 5. */
    boolean rule63Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 5;
    }

    /** CARD_L_64: ratePercent >= 14.38. */
    boolean rule64RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("14.38")) >= 0;
    }

    /** CARD_L_65: score > 27. */
    boolean rule65Score(CardLimit cardLimit) {
        return cardLimit.getScore() > 27;
    }

    /** CARD_L_66: feeAmount < 2500. */
    boolean rule66FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_67: amount < 250. */
    boolean rule67Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CARD_L_68: limitAmount > 10000. */
    boolean rule68LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CARD_L_69: attempts < 4. */
    boolean rule69Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 4;
    }

    /** CARD_L_70: term > 29. */
    boolean rule70Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 29;
    }

    /** CARD_L_71: priority >= 7. */
    boolean rule71Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 7;
    }

    /** CARD_L_72: ratePercent >= 24.12. */
    boolean rule72RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("24.12")) >= 0;
    }

    /** CARD_L_73: score < 3. */
    boolean rule73Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 3;
    }

    /** CARD_L_74: feeAmount < 2500. */
    boolean rule74FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CARD_L_75: amount >= 5000. */
    boolean rule75Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_76: limitAmount < 25000. */
    boolean rule76LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CARD_L_77: attempts > 24. */
    boolean rule77Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() > 24;
    }

    /** CARD_L_78: term > 19. */
    boolean rule78Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 19;
    }

    /** CARD_L_79: priority < 12. */
    boolean rule79Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() < 12;
    }

    /** CARD_L_80: ratePercent < 21.37. */
    boolean rule80RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("21.37")) < 0;
    }

    /** CARD_L_81: score >= 22. */
    boolean rule81Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 22;
    }

    /** CARD_L_82: feeAmount >= 25000. */
    boolean rule82FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CARD_L_83: amount > 1000. */
    boolean rule83Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_84: limitAmount > 500. */
    boolean rule84LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CARD_L_85: attempts >= 34. */
    boolean rule85Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() >= 34;
    }

    /** CARD_L_86: term < 37. */
    boolean rule86Term(CardLimit cardLimit) {
        return cardLimit.getTerm() < 37;
    }

    /** CARD_L_87: priority > 12. */
    boolean rule87Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() > 12;
    }

    /** CARD_L_88: ratePercent >= 20.31. */
    boolean rule88RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("20.31")) >= 0;
    }

    /** CARD_L_89: score >= 30. */
    boolean rule89Score(CardLimit cardLimit) {
        return cardLimit.getScore() >= 30;
    }

    /** CARD_L_90: feeAmount >= 2500. */
    boolean rule90FeeAmount(CardLimit cardLimit) {
        return cardLimit.getFeeAmount() != null && cardLimit.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CARD_L_91: amount >= 5000. */
    boolean rule91Amount(CardLimit cardLimit) {
        return cardLimit.getAmount() != null && cardLimit.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CARD_L_92: limitAmount > 1000. */
    boolean rule92LimitAmount(CardLimit cardLimit) {
        return cardLimit.getLimitAmount() != null && cardLimit.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CARD_L_93: attempts < 14. */
    boolean rule93Attempts(CardLimit cardLimit) {
        return cardLimit.getAttempts() < 14;
    }

    /** CARD_L_94: term > 31. */
    boolean rule94Term(CardLimit cardLimit) {
        return cardLimit.getTerm() > 31;
    }

    /** CARD_L_95: priority >= 3. */
    boolean rule95Priority(CardLimit cardLimit) {
        return cardLimit.getPriority() >= 3;
    }

    /** CARD_L_96: ratePercent > 18.67. */
    boolean rule96RatePercent(CardLimit cardLimit) {
        return cardLimit.getRatePercent() != null && cardLimit.getRatePercent().compareTo(new BigDecimal("18.67")) > 0;
    }

    /** CARD_L_97: score < 36. */
    boolean rule97Score(CardLimit cardLimit) {
        return cardLimit.getScore() < 36;
    }
}
