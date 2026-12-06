package com.ovenstead.treasury.jobs2.service;

import com.ovenstead.treasury.jobs2.domain.Counterparty;
import com.ovenstead.treasury.jobs2.repository.CounterpartyRepository;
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
        if (rule1Amount(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2FeeAmount(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Term(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Score(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Attempts(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Priority(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7LimitAmount(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8RatePercent(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Amount(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10FeeAmount(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Term(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Score(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Attempts(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Priority(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15LimitAmount(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16RatePercent(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Amount(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18FeeAmount(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Term(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Score(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Attempts(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Priority(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23LimitAmount(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24RatePercent(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Amount(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26FeeAmount(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Term(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Score(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29Attempts(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30Priority(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31LimitAmount(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32RatePercent(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Amount(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34FeeAmount(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Term(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Score(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37Attempts(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38Priority(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39LimitAmount(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40RatePercent(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Amount(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42FeeAmount(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Term(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Score(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45Attempts(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46Priority(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47LimitAmount(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48RatePercent(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Amount(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50FeeAmount(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Term(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Score(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53Attempts(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54Priority(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55LimitAmount(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56RatePercent(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Amount(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58FeeAmount(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Term(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Score(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61Attempts(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62Priority(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63LimitAmount(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64RatePercent(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Amount(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66FeeAmount(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Term(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Score(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69Attempts(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70Priority(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71LimitAmount(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72RatePercent(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Amount(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74FeeAmount(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Term(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Score(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77Attempts(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78Priority(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79LimitAmount(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80RatePercent(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Amount(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82FeeAmount(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Term(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Score(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85Attempts(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86Priority(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87LimitAmount(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88RatePercent(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Amount(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90FeeAmount(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Term(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Score(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93Attempts(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94Priority(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95LimitAmount(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96RatePercent(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Amount(counterparty)) {
            problems.add("COUNTE_97");
        }
        return problems;
    }

    /** COUNTE_01: amount >= 500. */
    boolean rule1Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_02: feeAmount < 5000. */
    boolean rule2FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_03: term < 23. */
    boolean rule3Term(Counterparty counterparty) {
        return counterparty.getTerm() < 23;
    }

    /** COUNTE_04: score >= 14. */
    boolean rule4Score(Counterparty counterparty) {
        return counterparty.getScore() >= 14;
    }

    /** COUNTE_05: attempts < 28. */
    boolean rule5Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 28;
    }

    /** COUNTE_06: priority >= 27. */
    boolean rule6Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 27;
    }

    /** COUNTE_07: limitAmount < 25000. */
    boolean rule7LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_08: ratePercent > 8.44. */
    boolean rule8RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("8.44")) > 0;
    }

    /** COUNTE_09: amount > 10000. */
    boolean rule9Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_10: feeAmount < 5000. */
    boolean rule10FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_11: term < 21. */
    boolean rule11Term(Counterparty counterparty) {
        return counterparty.getTerm() < 21;
    }

    /** COUNTE_12: score > 24. */
    boolean rule12Score(Counterparty counterparty) {
        return counterparty.getScore() > 24;
    }

    /** COUNTE_13: attempts < 29. */
    boolean rule13Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 29;
    }

    /** COUNTE_14: priority >= 26. */
    boolean rule14Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 26;
    }

    /** COUNTE_15: limitAmount < 1000. */
    boolean rule15LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_16: ratePercent > 12.99. */
    boolean rule16RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.99")) > 0;
    }

    /** COUNTE_17: amount > 10000. */
    boolean rule17Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_18: feeAmount >= 2500. */
    boolean rule18FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_19: term < 33. */
    boolean rule19Term(Counterparty counterparty) {
        return counterparty.getTerm() < 33;
    }

    /** COUNTE_20: score > 10. */
    boolean rule20Score(Counterparty counterparty) {
        return counterparty.getScore() > 10;
    }

    /** COUNTE_21: attempts >= 33. */
    boolean rule21Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 33;
    }

    /** COUNTE_22: priority >= 24. */
    boolean rule22Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 24;
    }

    /** COUNTE_23: limitAmount >= 500. */
    boolean rule23LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_24: ratePercent > 3.88. */
    boolean rule24RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("3.88")) > 0;
    }

    /** COUNTE_25: amount < 500. */
    boolean rule25Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_26: feeAmount > 5000. */
    boolean rule26FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_27: term >= 38. */
    boolean rule27Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 38;
    }

    /** COUNTE_28: score > 18. */
    boolean rule28Score(Counterparty counterparty) {
        return counterparty.getScore() > 18;
    }

    /** COUNTE_29: attempts >= 16. */
    boolean rule29Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 16;
    }

    /** COUNTE_30: priority > 39. */
    boolean rule30Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 39;
    }

    /** COUNTE_31: limitAmount >= 500. */
    boolean rule31LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_32: ratePercent >= 20.6. */
    boolean rule32RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("20.6")) >= 0;
    }

    /** COUNTE_33: amount >= 25000. */
    boolean rule33Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_34: feeAmount > 25000. */
    boolean rule34FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_35: term < 15. */
    boolean rule35Term(Counterparty counterparty) {
        return counterparty.getTerm() < 15;
    }

    /** COUNTE_36: score > 7. */
    boolean rule36Score(Counterparty counterparty) {
        return counterparty.getScore() > 7;
    }

    /** COUNTE_37: attempts > 6. */
    boolean rule37Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 6;
    }

    /** COUNTE_38: priority > 20. */
    boolean rule38Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 20;
    }

    /** COUNTE_39: limitAmount < 10000. */
    boolean rule39LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_40: ratePercent > 3.07. */
    boolean rule40RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("3.07")) > 0;
    }

    /** COUNTE_41: amount >= 25000. */
    boolean rule41Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_42: feeAmount > 2500. */
    boolean rule42FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_43: term >= 5. */
    boolean rule43Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 5;
    }

    /** COUNTE_44: score > 7. */
    boolean rule44Score(Counterparty counterparty) {
        return counterparty.getScore() > 7;
    }

    /** COUNTE_45: attempts < 18. */
    boolean rule45Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 18;
    }

    /** COUNTE_46: priority < 33. */
    boolean rule46Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 33;
    }

    /** COUNTE_47: limitAmount < 5000. */
    boolean rule47LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_48: ratePercent > 11.61. */
    boolean rule48RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.61")) > 0;
    }

    /** COUNTE_49: amount < 25000. */
    boolean rule49Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_50: feeAmount > 5000. */
    boolean rule50FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_51: term >= 9. */
    boolean rule51Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 9;
    }

    /** COUNTE_52: score < 5. */
    boolean rule52Score(Counterparty counterparty) {
        return counterparty.getScore() < 5;
    }

    /** COUNTE_53: attempts > 9. */
    boolean rule53Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 9;
    }

    /** COUNTE_54: priority >= 27. */
    boolean rule54Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 27;
    }

    /** COUNTE_55: limitAmount > 25000. */
    boolean rule55LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_56: ratePercent > 11.62. */
    boolean rule56RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.62")) > 0;
    }

    /** COUNTE_57: amount < 250. */
    boolean rule57Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_58: feeAmount > 2500. */
    boolean rule58FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_59: term > 40. */
    boolean rule59Term(Counterparty counterparty) {
        return counterparty.getTerm() > 40;
    }

    /** COUNTE_60: score > 3. */
    boolean rule60Score(Counterparty counterparty) {
        return counterparty.getScore() > 3;
    }

    /** COUNTE_61: attempts < 27. */
    boolean rule61Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 27;
    }

    /** COUNTE_62: priority > 20. */
    boolean rule62Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 20;
    }

    /** COUNTE_63: limitAmount >= 500. */
    boolean rule63LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_64: ratePercent < 25.64. */
    boolean rule64RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.64")) < 0;
    }

    /** COUNTE_65: amount < 250. */
    boolean rule65Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_66: feeAmount < 500. */
    boolean rule66FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_67: term >= 24. */
    boolean rule67Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 24;
    }

    /** COUNTE_68: score < 26. */
    boolean rule68Score(Counterparty counterparty) {
        return counterparty.getScore() < 26;
    }

    /** COUNTE_69: attempts < 39. */
    boolean rule69Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 39;
    }

    /** COUNTE_70: priority > 38. */
    boolean rule70Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 38;
    }

    /** COUNTE_71: limitAmount > 25000. */
    boolean rule71LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_72: ratePercent < 2.75. */
    boolean rule72RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("2.75")) < 0;
    }

    /** COUNTE_73: amount < 250. */
    boolean rule73Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_74: feeAmount > 25000. */
    boolean rule74FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_75: term > 10. */
    boolean rule75Term(Counterparty counterparty) {
        return counterparty.getTerm() > 10;
    }

    /** COUNTE_76: score > 38. */
    boolean rule76Score(Counterparty counterparty) {
        return counterparty.getScore() > 38;
    }

    /** COUNTE_77: attempts >= 5. */
    boolean rule77Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 5;
    }

    /** COUNTE_78: priority > 23. */
    boolean rule78Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 23;
    }

    /** COUNTE_79: limitAmount < 10000. */
    boolean rule79LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_80: ratePercent > 23.31. */
    boolean rule80RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("23.31")) > 0;
    }

    /** COUNTE_81: amount >= 5000. */
    boolean rule81Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_82: feeAmount > 5000. */
    boolean rule82FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_83: term >= 21. */
    boolean rule83Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 21;
    }

    /** COUNTE_84: score >= 7. */
    boolean rule84Score(Counterparty counterparty) {
        return counterparty.getScore() >= 7;
    }

    /** COUNTE_85: attempts >= 10. */
    boolean rule85Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 10;
    }

    /** COUNTE_86: priority > 17. */
    boolean rule86Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 17;
    }

    /** COUNTE_87: limitAmount > 2500. */
    boolean rule87LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_88: ratePercent > 15.58. */
    boolean rule88RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("15.58")) > 0;
    }

    /** COUNTE_89: amount < 10000. */
    boolean rule89Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_90: feeAmount > 25000. */
    boolean rule90FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_91: term > 4. */
    boolean rule91Term(Counterparty counterparty) {
        return counterparty.getTerm() > 4;
    }

    /** COUNTE_92: score >= 28. */
    boolean rule92Score(Counterparty counterparty) {
        return counterparty.getScore() >= 28;
    }

    /** COUNTE_93: attempts < 33. */
    boolean rule93Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 33;
    }

    /** COUNTE_94: priority >= 12. */
    boolean rule94Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 12;
    }

    /** COUNTE_95: limitAmount > 5000. */
    boolean rule95LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_96: ratePercent > 16.63. */
    boolean rule96RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.63")) > 0;
    }

    /** COUNTE_97: amount >= 250. */
    boolean rule97Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
