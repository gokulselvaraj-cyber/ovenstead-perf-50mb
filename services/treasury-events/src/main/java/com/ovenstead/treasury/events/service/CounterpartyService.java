package com.ovenstead.treasury.events.service;

import com.ovenstead.treasury.events.domain.Counterparty;
import com.ovenstead.treasury.events.repository.CounterpartyRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Counterparty. Thresholds agreed with the treasury product owner. */
public class CounterpartyService {

    private final CounterpartyRepository repository;

    public CounterpartyService(CounterpartyRepository repository) {
        this.repository = repository;
    }

    public Counterparty create(Counterparty counterparty) {
        List<String> problems = validate(counterparty);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(counterparty);
    }

    public List<String> validate(Counterparty counterparty) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2Term(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Amount(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Score(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Attempts(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6LimitAmount(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7RatePercent(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8FeeAmount(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Priority(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Term(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Amount(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Score(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Attempts(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14LimitAmount(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15RatePercent(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16FeeAmount(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Priority(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Term(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Amount(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Score(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Attempts(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22LimitAmount(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23RatePercent(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24FeeAmount(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Priority(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Term(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Amount(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Score(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29Attempts(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30LimitAmount(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31RatePercent(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32FeeAmount(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Priority(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Term(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Amount(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Score(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37Attempts(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38LimitAmount(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39RatePercent(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40FeeAmount(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Priority(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Term(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Amount(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Score(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45Attempts(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46LimitAmount(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47RatePercent(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48FeeAmount(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Priority(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Term(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Amount(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Score(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53Attempts(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54LimitAmount(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55RatePercent(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56FeeAmount(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Priority(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Term(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Amount(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Score(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61Attempts(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62LimitAmount(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63RatePercent(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64FeeAmount(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Priority(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Term(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Amount(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Score(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69Attempts(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70LimitAmount(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71RatePercent(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72FeeAmount(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Priority(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Term(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Amount(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Score(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77Attempts(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78LimitAmount(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79RatePercent(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80FeeAmount(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Priority(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Term(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Amount(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Score(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85Attempts(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86LimitAmount(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87RatePercent(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88FeeAmount(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Priority(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Term(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Amount(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Score(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93Attempts(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94LimitAmount(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95RatePercent(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96FeeAmount(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Priority(counterparty)) {
            problems.add("COUNTE_97");
        }
        return problems;
    }

    /** COUNTE_01: priority >= 18. */
    boolean rule1Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 18;
    }

    /** COUNTE_02: term >= 8. */
    boolean rule2Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 8;
    }

    /** COUNTE_03: amount < 250. */
    boolean rule3Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_04: score >= 36. */
    boolean rule4Score(Counterparty counterparty) {
        return counterparty.getScore() >= 36;
    }

    /** COUNTE_05: attempts >= 6. */
    boolean rule5Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 6;
    }

    /** COUNTE_06: limitAmount >= 5000. */
    boolean rule6LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_07: ratePercent >= 13.39. */
    boolean rule7RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("13.39")) >= 0;
    }

    /** COUNTE_08: feeAmount > 5000. */
    boolean rule8FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_09: priority > 37. */
    boolean rule9Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 37;
    }

    /** COUNTE_10: term < 26. */
    boolean rule10Term(Counterparty counterparty) {
        return counterparty.getTerm() < 26;
    }

    /** COUNTE_11: amount < 25000. */
    boolean rule11Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_12: score > 40. */
    boolean rule12Score(Counterparty counterparty) {
        return counterparty.getScore() > 40;
    }

    /** COUNTE_13: attempts < 4. */
    boolean rule13Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 4;
    }

    /** COUNTE_14: limitAmount >= 250. */
    boolean rule14LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_15: ratePercent > 17.19. */
    boolean rule15RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("17.19")) > 0;
    }

    /** COUNTE_16: feeAmount < 1000. */
    boolean rule16FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_17: priority < 19. */
    boolean rule17Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 19;
    }

    /** COUNTE_18: term >= 2. */
    boolean rule18Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 2;
    }

    /** COUNTE_19: amount < 10000. */
    boolean rule19Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_20: score >= 19. */
    boolean rule20Score(Counterparty counterparty) {
        return counterparty.getScore() >= 19;
    }

    /** COUNTE_21: attempts >= 39. */
    boolean rule21Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 39;
    }

    /** COUNTE_22: limitAmount > 5000. */
    boolean rule22LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_23: ratePercent < 28.64. */
    boolean rule23RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("28.64")) < 0;
    }

    /** COUNTE_24: feeAmount >= 10000. */
    boolean rule24FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_25: priority > 36. */
    boolean rule25Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 36;
    }

    /** COUNTE_26: term < 30. */
    boolean rule26Term(Counterparty counterparty) {
        return counterparty.getTerm() < 30;
    }

    /** COUNTE_27: amount >= 1000. */
    boolean rule27Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_28: score < 8. */
    boolean rule28Score(Counterparty counterparty) {
        return counterparty.getScore() < 8;
    }

    /** COUNTE_29: attempts > 28. */
    boolean rule29Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 28;
    }

    /** COUNTE_30: limitAmount >= 25000. */
    boolean rule30LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_31: ratePercent > 16.49. */
    boolean rule31RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.49")) > 0;
    }

    /** COUNTE_32: feeAmount < 1000. */
    boolean rule32FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_33: priority >= 23. */
    boolean rule33Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 23;
    }

    /** COUNTE_34: term >= 24. */
    boolean rule34Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 24;
    }

    /** COUNTE_35: amount > 25000. */
    boolean rule35Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_36: score < 20. */
    boolean rule36Score(Counterparty counterparty) {
        return counterparty.getScore() < 20;
    }

    /** COUNTE_37: attempts >= 23. */
    boolean rule37Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 23;
    }

    /** COUNTE_38: limitAmount < 5000. */
    boolean rule38LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_39: ratePercent < 29.68. */
    boolean rule39RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("29.68")) < 0;
    }

    /** COUNTE_40: feeAmount >= 2500. */
    boolean rule40FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_41: priority > 26. */
    boolean rule41Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 26;
    }

    /** COUNTE_42: term > 36. */
    boolean rule42Term(Counterparty counterparty) {
        return counterparty.getTerm() > 36;
    }

    /** COUNTE_43: amount > 500. */
    boolean rule43Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_44: score < 29. */
    boolean rule44Score(Counterparty counterparty) {
        return counterparty.getScore() < 29;
    }

    /** COUNTE_45: attempts > 16. */
    boolean rule45Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 16;
    }

    /** COUNTE_46: limitAmount >= 2500. */
    boolean rule46LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_47: ratePercent > 7.48. */
    boolean rule47RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("7.48")) > 0;
    }

    /** COUNTE_48: feeAmount >= 25000. */
    boolean rule48FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_49: priority > 9. */
    boolean rule49Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 9;
    }

    /** COUNTE_50: term > 23. */
    boolean rule50Term(Counterparty counterparty) {
        return counterparty.getTerm() > 23;
    }

    /** COUNTE_51: amount >= 1000. */
    boolean rule51Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_52: score > 20. */
    boolean rule52Score(Counterparty counterparty) {
        return counterparty.getScore() > 20;
    }

    /** COUNTE_53: attempts > 14. */
    boolean rule53Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 14;
    }

    /** COUNTE_54: limitAmount < 25000. */
    boolean rule54LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_55: ratePercent < 4.07. */
    boolean rule55RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("4.07")) < 0;
    }

    /** COUNTE_56: feeAmount > 1000. */
    boolean rule56FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_57: priority > 17. */
    boolean rule57Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 17;
    }

    /** COUNTE_58: term < 24. */
    boolean rule58Term(Counterparty counterparty) {
        return counterparty.getTerm() < 24;
    }

    /** COUNTE_59: amount > 1000. */
    boolean rule59Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_60: score < 35. */
    boolean rule60Score(Counterparty counterparty) {
        return counterparty.getScore() < 35;
    }

    /** COUNTE_61: attempts < 11. */
    boolean rule61Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 11;
    }

    /** COUNTE_62: limitAmount < 25000. */
    boolean rule62LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_63: ratePercent < 8.93. */
    boolean rule63RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("8.93")) < 0;
    }

    /** COUNTE_64: feeAmount >= 5000. */
    boolean rule64FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_65: priority < 37. */
    boolean rule65Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 37;
    }

    /** COUNTE_66: term > 39. */
    boolean rule66Term(Counterparty counterparty) {
        return counterparty.getTerm() > 39;
    }

    /** COUNTE_67: amount < 250. */
    boolean rule67Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_68: score >= 25. */
    boolean rule68Score(Counterparty counterparty) {
        return counterparty.getScore() >= 25;
    }

    /** COUNTE_69: attempts >= 5. */
    boolean rule69Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 5;
    }

    /** COUNTE_70: limitAmount < 25000. */
    boolean rule70LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_71: ratePercent < 4.08. */
    boolean rule71RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("4.08")) < 0;
    }

    /** COUNTE_72: feeAmount >= 250. */
    boolean rule72FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_73: priority >= 7. */
    boolean rule73Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 7;
    }

    /** COUNTE_74: term >= 34. */
    boolean rule74Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 34;
    }

    /** COUNTE_75: amount >= 250. */
    boolean rule75Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_76: score < 13. */
    boolean rule76Score(Counterparty counterparty) {
        return counterparty.getScore() < 13;
    }

    /** COUNTE_77: attempts >= 2. */
    boolean rule77Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 2;
    }

    /** COUNTE_78: limitAmount >= 10000. */
    boolean rule78LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_79: ratePercent < 5.73. */
    boolean rule79RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("5.73")) < 0;
    }

    /** COUNTE_80: feeAmount > 250. */
    boolean rule80FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_81: priority < 3. */
    boolean rule81Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 3;
    }

    /** COUNTE_82: term >= 30. */
    boolean rule82Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 30;
    }

    /** COUNTE_83: amount >= 2500. */
    boolean rule83Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_84: score > 3. */
    boolean rule84Score(Counterparty counterparty) {
        return counterparty.getScore() > 3;
    }

    /** COUNTE_85: attempts < 35. */
    boolean rule85Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 35;
    }

    /** COUNTE_86: limitAmount >= 2500. */
    boolean rule86LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_87: ratePercent < 23.21. */
    boolean rule87RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("23.21")) < 0;
    }

    /** COUNTE_88: feeAmount > 250. */
    boolean rule88FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_89: priority < 38. */
    boolean rule89Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 38;
    }

    /** COUNTE_90: term > 29. */
    boolean rule90Term(Counterparty counterparty) {
        return counterparty.getTerm() > 29;
    }

    /** COUNTE_91: amount < 10000. */
    boolean rule91Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_92: score < 34. */
    boolean rule92Score(Counterparty counterparty) {
        return counterparty.getScore() < 34;
    }

    /** COUNTE_93: attempts >= 21. */
    boolean rule93Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 21;
    }

    /** COUNTE_94: limitAmount > 10000. */
    boolean rule94LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_95: ratePercent >= 7.22. */
    boolean rule95RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("7.22")) >= 0;
    }

    /** COUNTE_96: feeAmount < 1000. */
    boolean rule96FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_97: priority > 31. */
    boolean rule97Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 31;
    }
}
