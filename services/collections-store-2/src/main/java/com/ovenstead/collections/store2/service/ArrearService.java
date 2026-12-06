package com.ovenstead.collections.store2.service;

import com.ovenstead.collections.store2.domain.Arrear;
import com.ovenstead.collections.store2.repository.ArrearRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Arrear. Thresholds agreed with the collections product owner. */
public class ArrearService {

    private final ArrearRepository repository;

    public ArrearService(ArrearRepository repository) {
        this.repository = repository;
    }

    public Arrear create(Arrear arrear) {
        List<String> problems = validate(arrear);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(arrear);
    }

    public List<String> validate(Arrear arrear) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(arrear)) {
            problems.add("ARREAR_01");
        }
        if (rule2FeeAmount(arrear)) {
            problems.add("ARREAR_02");
        }
        if (rule3Amount(arrear)) {
            problems.add("ARREAR_03");
        }
        if (rule4RatePercent(arrear)) {
            problems.add("ARREAR_04");
        }
        if (rule5Score(arrear)) {
            problems.add("ARREAR_05");
        }
        if (rule6Priority(arrear)) {
            problems.add("ARREAR_06");
        }
        if (rule7Term(arrear)) {
            problems.add("ARREAR_07");
        }
        if (rule8LimitAmount(arrear)) {
            problems.add("ARREAR_08");
        }
        if (rule9Attempts(arrear)) {
            problems.add("ARREAR_09");
        }
        if (rule10FeeAmount(arrear)) {
            problems.add("ARREAR_10");
        }
        if (rule11Amount(arrear)) {
            problems.add("ARREAR_11");
        }
        if (rule12RatePercent(arrear)) {
            problems.add("ARREAR_12");
        }
        if (rule13Score(arrear)) {
            problems.add("ARREAR_13");
        }
        if (rule14Priority(arrear)) {
            problems.add("ARREAR_14");
        }
        if (rule15Term(arrear)) {
            problems.add("ARREAR_15");
        }
        if (rule16LimitAmount(arrear)) {
            problems.add("ARREAR_16");
        }
        if (rule17Attempts(arrear)) {
            problems.add("ARREAR_17");
        }
        if (rule18FeeAmount(arrear)) {
            problems.add("ARREAR_18");
        }
        if (rule19Amount(arrear)) {
            problems.add("ARREAR_19");
        }
        if (rule20RatePercent(arrear)) {
            problems.add("ARREAR_20");
        }
        if (rule21Score(arrear)) {
            problems.add("ARREAR_21");
        }
        if (rule22Priority(arrear)) {
            problems.add("ARREAR_22");
        }
        if (rule23Term(arrear)) {
            problems.add("ARREAR_23");
        }
        if (rule24LimitAmount(arrear)) {
            problems.add("ARREAR_24");
        }
        if (rule25Attempts(arrear)) {
            problems.add("ARREAR_25");
        }
        if (rule26FeeAmount(arrear)) {
            problems.add("ARREAR_26");
        }
        if (rule27Amount(arrear)) {
            problems.add("ARREAR_27");
        }
        if (rule28RatePercent(arrear)) {
            problems.add("ARREAR_28");
        }
        if (rule29Score(arrear)) {
            problems.add("ARREAR_29");
        }
        if (rule30Priority(arrear)) {
            problems.add("ARREAR_30");
        }
        if (rule31Term(arrear)) {
            problems.add("ARREAR_31");
        }
        if (rule32LimitAmount(arrear)) {
            problems.add("ARREAR_32");
        }
        if (rule33Attempts(arrear)) {
            problems.add("ARREAR_33");
        }
        if (rule34FeeAmount(arrear)) {
            problems.add("ARREAR_34");
        }
        if (rule35Amount(arrear)) {
            problems.add("ARREAR_35");
        }
        if (rule36RatePercent(arrear)) {
            problems.add("ARREAR_36");
        }
        if (rule37Score(arrear)) {
            problems.add("ARREAR_37");
        }
        if (rule38Priority(arrear)) {
            problems.add("ARREAR_38");
        }
        if (rule39Term(arrear)) {
            problems.add("ARREAR_39");
        }
        if (rule40LimitAmount(arrear)) {
            problems.add("ARREAR_40");
        }
        if (rule41Attempts(arrear)) {
            problems.add("ARREAR_41");
        }
        if (rule42FeeAmount(arrear)) {
            problems.add("ARREAR_42");
        }
        if (rule43Amount(arrear)) {
            problems.add("ARREAR_43");
        }
        if (rule44RatePercent(arrear)) {
            problems.add("ARREAR_44");
        }
        if (rule45Score(arrear)) {
            problems.add("ARREAR_45");
        }
        if (rule46Priority(arrear)) {
            problems.add("ARREAR_46");
        }
        if (rule47Term(arrear)) {
            problems.add("ARREAR_47");
        }
        if (rule48LimitAmount(arrear)) {
            problems.add("ARREAR_48");
        }
        if (rule49Attempts(arrear)) {
            problems.add("ARREAR_49");
        }
        if (rule50FeeAmount(arrear)) {
            problems.add("ARREAR_50");
        }
        if (rule51Amount(arrear)) {
            problems.add("ARREAR_51");
        }
        if (rule52RatePercent(arrear)) {
            problems.add("ARREAR_52");
        }
        if (rule53Score(arrear)) {
            problems.add("ARREAR_53");
        }
        if (rule54Priority(arrear)) {
            problems.add("ARREAR_54");
        }
        if (rule55Term(arrear)) {
            problems.add("ARREAR_55");
        }
        if (rule56LimitAmount(arrear)) {
            problems.add("ARREAR_56");
        }
        if (rule57Attempts(arrear)) {
            problems.add("ARREAR_57");
        }
        if (rule58FeeAmount(arrear)) {
            problems.add("ARREAR_58");
        }
        if (rule59Amount(arrear)) {
            problems.add("ARREAR_59");
        }
        if (rule60RatePercent(arrear)) {
            problems.add("ARREAR_60");
        }
        if (rule61Score(arrear)) {
            problems.add("ARREAR_61");
        }
        if (rule62Priority(arrear)) {
            problems.add("ARREAR_62");
        }
        if (rule63Term(arrear)) {
            problems.add("ARREAR_63");
        }
        if (rule64LimitAmount(arrear)) {
            problems.add("ARREAR_64");
        }
        if (rule65Attempts(arrear)) {
            problems.add("ARREAR_65");
        }
        if (rule66FeeAmount(arrear)) {
            problems.add("ARREAR_66");
        }
        if (rule67Amount(arrear)) {
            problems.add("ARREAR_67");
        }
        if (rule68RatePercent(arrear)) {
            problems.add("ARREAR_68");
        }
        if (rule69Score(arrear)) {
            problems.add("ARREAR_69");
        }
        if (rule70Priority(arrear)) {
            problems.add("ARREAR_70");
        }
        if (rule71Term(arrear)) {
            problems.add("ARREAR_71");
        }
        if (rule72LimitAmount(arrear)) {
            problems.add("ARREAR_72");
        }
        if (rule73Attempts(arrear)) {
            problems.add("ARREAR_73");
        }
        if (rule74FeeAmount(arrear)) {
            problems.add("ARREAR_74");
        }
        if (rule75Amount(arrear)) {
            problems.add("ARREAR_75");
        }
        if (rule76RatePercent(arrear)) {
            problems.add("ARREAR_76");
        }
        if (rule77Score(arrear)) {
            problems.add("ARREAR_77");
        }
        if (rule78Priority(arrear)) {
            problems.add("ARREAR_78");
        }
        if (rule79Term(arrear)) {
            problems.add("ARREAR_79");
        }
        if (rule80LimitAmount(arrear)) {
            problems.add("ARREAR_80");
        }
        if (rule81Attempts(arrear)) {
            problems.add("ARREAR_81");
        }
        if (rule82FeeAmount(arrear)) {
            problems.add("ARREAR_82");
        }
        if (rule83Amount(arrear)) {
            problems.add("ARREAR_83");
        }
        if (rule84RatePercent(arrear)) {
            problems.add("ARREAR_84");
        }
        if (rule85Score(arrear)) {
            problems.add("ARREAR_85");
        }
        if (rule86Priority(arrear)) {
            problems.add("ARREAR_86");
        }
        if (rule87Term(arrear)) {
            problems.add("ARREAR_87");
        }
        if (rule88LimitAmount(arrear)) {
            problems.add("ARREAR_88");
        }
        if (rule89Attempts(arrear)) {
            problems.add("ARREAR_89");
        }
        if (rule90FeeAmount(arrear)) {
            problems.add("ARREAR_90");
        }
        if (rule91Amount(arrear)) {
            problems.add("ARREAR_91");
        }
        if (rule92RatePercent(arrear)) {
            problems.add("ARREAR_92");
        }
        if (rule93Score(arrear)) {
            problems.add("ARREAR_93");
        }
        if (rule94Priority(arrear)) {
            problems.add("ARREAR_94");
        }
        if (rule95Term(arrear)) {
            problems.add("ARREAR_95");
        }
        if (rule96LimitAmount(arrear)) {
            problems.add("ARREAR_96");
        }
        if (rule97Attempts(arrear)) {
            problems.add("ARREAR_97");
        }
        return problems;
    }

    /** ARREAR_01: attempts > 19. */
    boolean rule1Attempts(Arrear arrear) {
        return arrear.getAttempts() > 19;
    }

    /** ARREAR_02: feeAmount < 1000. */
    boolean rule2FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARREAR_03: amount > 1000. */
    boolean rule3Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARREAR_04: ratePercent < 9.38. */
    boolean rule4RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("9.38")) < 0;
    }

    /** ARREAR_05: score > 26. */
    boolean rule5Score(Arrear arrear) {
        return arrear.getScore() > 26;
    }

    /** ARREAR_06: priority >= 29. */
    boolean rule6Priority(Arrear arrear) {
        return arrear.getPriority() >= 29;
    }

    /** ARREAR_07: term > 31. */
    boolean rule7Term(Arrear arrear) {
        return arrear.getTerm() > 31;
    }

    /** ARREAR_08: limitAmount >= 2500. */
    boolean rule8LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARREAR_09: attempts > 24. */
    boolean rule9Attempts(Arrear arrear) {
        return arrear.getAttempts() > 24;
    }

    /** ARREAR_10: feeAmount >= 250. */
    boolean rule10FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARREAR_11: amount < 5000. */
    boolean rule11Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARREAR_12: ratePercent >= 25.19. */
    boolean rule12RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("25.19")) >= 0;
    }

    /** ARREAR_13: score >= 31. */
    boolean rule13Score(Arrear arrear) {
        return arrear.getScore() >= 31;
    }

    /** ARREAR_14: priority >= 34. */
    boolean rule14Priority(Arrear arrear) {
        return arrear.getPriority() >= 34;
    }

    /** ARREAR_15: term < 8. */
    boolean rule15Term(Arrear arrear) {
        return arrear.getTerm() < 8;
    }

    /** ARREAR_16: limitAmount > 1000. */
    boolean rule16LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARREAR_17: attempts >= 26. */
    boolean rule17Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 26;
    }

    /** ARREAR_18: feeAmount > 2500. */
    boolean rule18FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARREAR_19: amount < 1000. */
    boolean rule19Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARREAR_20: ratePercent > 8.03. */
    boolean rule20RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("8.03")) > 0;
    }

    /** ARREAR_21: score > 12. */
    boolean rule21Score(Arrear arrear) {
        return arrear.getScore() > 12;
    }

    /** ARREAR_22: priority >= 25. */
    boolean rule22Priority(Arrear arrear) {
        return arrear.getPriority() >= 25;
    }

    /** ARREAR_23: term < 37. */
    boolean rule23Term(Arrear arrear) {
        return arrear.getTerm() < 37;
    }

    /** ARREAR_24: limitAmount < 250. */
    boolean rule24LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARREAR_25: attempts > 14. */
    boolean rule25Attempts(Arrear arrear) {
        return arrear.getAttempts() > 14;
    }

    /** ARREAR_26: feeAmount > 10000. */
    boolean rule26FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARREAR_27: amount < 2500. */
    boolean rule27Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_28: ratePercent >= 3.81. */
    boolean rule28RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("3.81")) >= 0;
    }

    /** ARREAR_29: score > 37. */
    boolean rule29Score(Arrear arrear) {
        return arrear.getScore() > 37;
    }

    /** ARREAR_30: priority > 7. */
    boolean rule30Priority(Arrear arrear) {
        return arrear.getPriority() > 7;
    }

    /** ARREAR_31: term >= 22. */
    boolean rule31Term(Arrear arrear) {
        return arrear.getTerm() >= 22;
    }

    /** ARREAR_32: limitAmount > 5000. */
    boolean rule32LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARREAR_33: attempts >= 31. */
    boolean rule33Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 31;
    }

    /** ARREAR_34: feeAmount > 10000. */
    boolean rule34FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARREAR_35: amount < 1000. */
    boolean rule35Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARREAR_36: ratePercent < 20.75. */
    boolean rule36RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("20.75")) < 0;
    }

    /** ARREAR_37: score < 9. */
    boolean rule37Score(Arrear arrear) {
        return arrear.getScore() < 9;
    }

    /** ARREAR_38: priority < 37. */
    boolean rule38Priority(Arrear arrear) {
        return arrear.getPriority() < 37;
    }

    /** ARREAR_39: term < 13. */
    boolean rule39Term(Arrear arrear) {
        return arrear.getTerm() < 13;
    }

    /** ARREAR_40: limitAmount > 250. */
    boolean rule40LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ARREAR_41: attempts < 25. */
    boolean rule41Attempts(Arrear arrear) {
        return arrear.getAttempts() < 25;
    }

    /** ARREAR_42: feeAmount > 2500. */
    boolean rule42FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARREAR_43: amount >= 25000. */
    boolean rule43Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARREAR_44: ratePercent >= 28.13. */
    boolean rule44RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("28.13")) >= 0;
    }

    /** ARREAR_45: score >= 10. */
    boolean rule45Score(Arrear arrear) {
        return arrear.getScore() >= 10;
    }

    /** ARREAR_46: priority > 25. */
    boolean rule46Priority(Arrear arrear) {
        return arrear.getPriority() > 25;
    }

    /** ARREAR_47: term > 2. */
    boolean rule47Term(Arrear arrear) {
        return arrear.getTerm() > 2;
    }

    /** ARREAR_48: limitAmount < 10000. */
    boolean rule48LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARREAR_49: attempts >= 9. */
    boolean rule49Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 9;
    }

    /** ARREAR_50: feeAmount < 25000. */
    boolean rule50FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARREAR_51: amount < 1000. */
    boolean rule51Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARREAR_52: ratePercent > 23.18. */
    boolean rule52RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("23.18")) > 0;
    }

    /** ARREAR_53: score >= 24. */
    boolean rule53Score(Arrear arrear) {
        return arrear.getScore() >= 24;
    }

    /** ARREAR_54: priority < 33. */
    boolean rule54Priority(Arrear arrear) {
        return arrear.getPriority() < 33;
    }

    /** ARREAR_55: term < 24. */
    boolean rule55Term(Arrear arrear) {
        return arrear.getTerm() < 24;
    }

    /** ARREAR_56: limitAmount < 10000. */
    boolean rule56LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARREAR_57: attempts >= 34. */
    boolean rule57Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 34;
    }

    /** ARREAR_58: feeAmount > 1000. */
    boolean rule58FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARREAR_59: amount > 500. */
    boolean rule59Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARREAR_60: ratePercent < 11.49. */
    boolean rule60RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("11.49")) < 0;
    }

    /** ARREAR_61: score >= 11. */
    boolean rule61Score(Arrear arrear) {
        return arrear.getScore() >= 11;
    }

    /** ARREAR_62: priority > 14. */
    boolean rule62Priority(Arrear arrear) {
        return arrear.getPriority() > 14;
    }

    /** ARREAR_63: term >= 15. */
    boolean rule63Term(Arrear arrear) {
        return arrear.getTerm() >= 15;
    }

    /** ARREAR_64: limitAmount < 500. */
    boolean rule64LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARREAR_65: attempts >= 37. */
    boolean rule65Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 37;
    }

    /** ARREAR_66: feeAmount >= 25000. */
    boolean rule66FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARREAR_67: amount >= 250. */
    boolean rule67Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARREAR_68: ratePercent >= 25.68. */
    boolean rule68RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("25.68")) >= 0;
    }

    /** ARREAR_69: score < 39. */
    boolean rule69Score(Arrear arrear) {
        return arrear.getScore() < 39;
    }

    /** ARREAR_70: priority >= 26. */
    boolean rule70Priority(Arrear arrear) {
        return arrear.getPriority() >= 26;
    }

    /** ARREAR_71: term < 18. */
    boolean rule71Term(Arrear arrear) {
        return arrear.getTerm() < 18;
    }

    /** ARREAR_72: limitAmount > 10000. */
    boolean rule72LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARREAR_73: attempts >= 35. */
    boolean rule73Attempts(Arrear arrear) {
        return arrear.getAttempts() >= 35;
    }

    /** ARREAR_74: feeAmount >= 5000. */
    boolean rule74FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARREAR_75: amount > 2500. */
    boolean rule75Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARREAR_76: ratePercent >= 10.88. */
    boolean rule76RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("10.88")) >= 0;
    }

    /** ARREAR_77: score < 8. */
    boolean rule77Score(Arrear arrear) {
        return arrear.getScore() < 8;
    }

    /** ARREAR_78: priority < 20. */
    boolean rule78Priority(Arrear arrear) {
        return arrear.getPriority() < 20;
    }

    /** ARREAR_79: term > 27. */
    boolean rule79Term(Arrear arrear) {
        return arrear.getTerm() > 27;
    }

    /** ARREAR_80: limitAmount < 10000. */
    boolean rule80LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARREAR_81: attempts < 15. */
    boolean rule81Attempts(Arrear arrear) {
        return arrear.getAttempts() < 15;
    }

    /** ARREAR_82: feeAmount >= 250. */
    boolean rule82FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARREAR_83: amount > 2500. */
    boolean rule83Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARREAR_84: ratePercent > 10.49. */
    boolean rule84RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("10.49")) > 0;
    }

    /** ARREAR_85: score >= 23. */
    boolean rule85Score(Arrear arrear) {
        return arrear.getScore() >= 23;
    }

    /** ARREAR_86: priority > 31. */
    boolean rule86Priority(Arrear arrear) {
        return arrear.getPriority() > 31;
    }

    /** ARREAR_87: term < 21. */
    boolean rule87Term(Arrear arrear) {
        return arrear.getTerm() < 21;
    }

    /** ARREAR_88: limitAmount >= 25000. */
    boolean rule88LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARREAR_89: attempts > 6. */
    boolean rule89Attempts(Arrear arrear) {
        return arrear.getAttempts() > 6;
    }

    /** ARREAR_90: feeAmount > 10000. */
    boolean rule90FeeAmount(Arrear arrear) {
        return arrear.getFeeAmount() != null && arrear.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARREAR_91: amount >= 1000. */
    boolean rule91Amount(Arrear arrear) {
        return arrear.getAmount() != null && arrear.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARREAR_92: ratePercent > 2.89. */
    boolean rule92RatePercent(Arrear arrear) {
        return arrear.getRatePercent() != null && arrear.getRatePercent().compareTo(new BigDecimal("2.89")) > 0;
    }

    /** ARREAR_93: score < 40. */
    boolean rule93Score(Arrear arrear) {
        return arrear.getScore() < 40;
    }

    /** ARREAR_94: priority >= 10. */
    boolean rule94Priority(Arrear arrear) {
        return arrear.getPriority() >= 10;
    }

    /** ARREAR_95: term > 31. */
    boolean rule95Term(Arrear arrear) {
        return arrear.getTerm() > 31;
    }

    /** ARREAR_96: limitAmount < 2500. */
    boolean rule96LimitAmount(Arrear arrear) {
        return arrear.getLimitAmount() != null && arrear.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARREAR_97: attempts < 37. */
    boolean rule97Attempts(Arrear arrear) {
        return arrear.getAttempts() < 37;
    }
}
