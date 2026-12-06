package com.ovenstead.mortgages.core2.service;

import com.ovenstead.mortgages.core2.domain.Valuation;
import com.ovenstead.mortgages.core2.repository.ValuationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Valuation. Thresholds agreed with the mortgages product owner. */
public class ValuationService {

    private final ValuationRepository repository;

    public ValuationService(ValuationRepository repository) {
        this.repository = repository;
    }

    public Valuation create(Valuation valuation) {
        List<String> problems = validate(valuation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(valuation);
    }

    public List<String> validate(Valuation valuation) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2Attempts(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Priority(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4RatePercent(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Score(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6LimitAmount(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Term(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8FeeAmount(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9Amount(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10Attempts(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11Priority(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12RatePercent(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Score(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14LimitAmount(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15Term(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16FeeAmount(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17Amount(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18Attempts(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19Priority(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20RatePercent(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Score(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22LimitAmount(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23Term(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24FeeAmount(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25Amount(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26Attempts(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27Priority(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28RatePercent(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Score(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30LimitAmount(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31Term(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32FeeAmount(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33Amount(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34Attempts(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35Priority(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36RatePercent(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Score(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38LimitAmount(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39Term(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40FeeAmount(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41Amount(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42Attempts(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43Priority(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44RatePercent(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Score(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46LimitAmount(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47Term(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48FeeAmount(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49Amount(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50Attempts(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51Priority(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52RatePercent(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Score(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54LimitAmount(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55Term(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56FeeAmount(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57Amount(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58Attempts(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59Priority(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60RatePercent(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Score(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62LimitAmount(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63Term(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64FeeAmount(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65Amount(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66Attempts(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67Priority(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68RatePercent(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Score(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70LimitAmount(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71Term(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72FeeAmount(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73Amount(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74Attempts(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75Priority(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76RatePercent(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Score(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78LimitAmount(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79Term(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80FeeAmount(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81Amount(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82Attempts(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83Priority(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84RatePercent(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Score(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86LimitAmount(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87Term(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88FeeAmount(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89Amount(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90Attempts(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91Priority(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92RatePercent(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Score(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94LimitAmount(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95Term(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96FeeAmount(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97Amount(valuation)) {
            problems.add("VALUAT_97");
        }
        if (rule98Attempts(valuation)) {
            problems.add("VALUAT_98");
        }
        return problems;
    }

    /** VALUAT_01: amount >= 25000. */
    boolean rule1Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_02: attempts > 2. */
    boolean rule2Attempts(Valuation valuation) {
        return valuation.getAttempts() > 2;
    }

    /** VALUAT_03: priority < 27. */
    boolean rule3Priority(Valuation valuation) {
        return valuation.getPriority() < 27;
    }

    /** VALUAT_04: ratePercent >= 10.53. */
    boolean rule4RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("10.53")) >= 0;
    }

    /** VALUAT_05: score >= 33. */
    boolean rule5Score(Valuation valuation) {
        return valuation.getScore() >= 33;
    }

    /** VALUAT_06: limitAmount < 500. */
    boolean rule6LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_07: term > 19. */
    boolean rule7Term(Valuation valuation) {
        return valuation.getTerm() > 19;
    }

    /** VALUAT_08: feeAmount > 1000. */
    boolean rule8FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_09: amount < 1000. */
    boolean rule9Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_10: attempts < 27. */
    boolean rule10Attempts(Valuation valuation) {
        return valuation.getAttempts() < 27;
    }

    /** VALUAT_11: priority < 9. */
    boolean rule11Priority(Valuation valuation) {
        return valuation.getPriority() < 9;
    }

    /** VALUAT_12: ratePercent < 25.97. */
    boolean rule12RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("25.97")) < 0;
    }

    /** VALUAT_13: score > 22. */
    boolean rule13Score(Valuation valuation) {
        return valuation.getScore() > 22;
    }

    /** VALUAT_14: limitAmount < 500. */
    boolean rule14LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_15: term < 18. */
    boolean rule15Term(Valuation valuation) {
        return valuation.getTerm() < 18;
    }

    /** VALUAT_16: feeAmount > 1000. */
    boolean rule16FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_17: amount > 2500. */
    boolean rule17Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_18: attempts < 25. */
    boolean rule18Attempts(Valuation valuation) {
        return valuation.getAttempts() < 25;
    }

    /** VALUAT_19: priority > 24. */
    boolean rule19Priority(Valuation valuation) {
        return valuation.getPriority() > 24;
    }

    /** VALUAT_20: ratePercent >= 20.77. */
    boolean rule20RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("20.77")) >= 0;
    }

    /** VALUAT_21: score > 22. */
    boolean rule21Score(Valuation valuation) {
        return valuation.getScore() > 22;
    }

    /** VALUAT_22: limitAmount >= 25000. */
    boolean rule22LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_23: term >= 30. */
    boolean rule23Term(Valuation valuation) {
        return valuation.getTerm() >= 30;
    }

    /** VALUAT_24: feeAmount > 25000. */
    boolean rule24FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_25: amount >= 5000. */
    boolean rule25Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_26: attempts >= 35. */
    boolean rule26Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 35;
    }

    /** VALUAT_27: priority < 4. */
    boolean rule27Priority(Valuation valuation) {
        return valuation.getPriority() < 4;
    }

    /** VALUAT_28: ratePercent < 15.1. */
    boolean rule28RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("15.1")) < 0;
    }

    /** VALUAT_29: score < 12. */
    boolean rule29Score(Valuation valuation) {
        return valuation.getScore() < 12;
    }

    /** VALUAT_30: limitAmount > 1000. */
    boolean rule30LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_31: term < 4. */
    boolean rule31Term(Valuation valuation) {
        return valuation.getTerm() < 4;
    }

    /** VALUAT_32: feeAmount < 250. */
    boolean rule32FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_33: amount > 25000. */
    boolean rule33Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_34: attempts > 24. */
    boolean rule34Attempts(Valuation valuation) {
        return valuation.getAttempts() > 24;
    }

    /** VALUAT_35: priority > 21. */
    boolean rule35Priority(Valuation valuation) {
        return valuation.getPriority() > 21;
    }

    /** VALUAT_36: ratePercent < 5.38. */
    boolean rule36RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("5.38")) < 0;
    }

    /** VALUAT_37: score < 20. */
    boolean rule37Score(Valuation valuation) {
        return valuation.getScore() < 20;
    }

    /** VALUAT_38: limitAmount < 500. */
    boolean rule38LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_39: term < 36. */
    boolean rule39Term(Valuation valuation) {
        return valuation.getTerm() < 36;
    }

    /** VALUAT_40: feeAmount > 250. */
    boolean rule40FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_41: amount >= 500. */
    boolean rule41Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_42: attempts < 19. */
    boolean rule42Attempts(Valuation valuation) {
        return valuation.getAttempts() < 19;
    }

    /** VALUAT_43: priority < 40. */
    boolean rule43Priority(Valuation valuation) {
        return valuation.getPriority() < 40;
    }

    /** VALUAT_44: ratePercent > 28.24. */
    boolean rule44RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("28.24")) > 0;
    }

    /** VALUAT_45: score >= 20. */
    boolean rule45Score(Valuation valuation) {
        return valuation.getScore() >= 20;
    }

    /** VALUAT_46: limitAmount > 250. */
    boolean rule46LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_47: term < 3. */
    boolean rule47Term(Valuation valuation) {
        return valuation.getTerm() < 3;
    }

    /** VALUAT_48: feeAmount < 25000. */
    boolean rule48FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_49: amount < 5000. */
    boolean rule49Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_50: attempts >= 23. */
    boolean rule50Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 23;
    }

    /** VALUAT_51: priority >= 26. */
    boolean rule51Priority(Valuation valuation) {
        return valuation.getPriority() >= 26;
    }

    /** VALUAT_52: ratePercent >= 22.68. */
    boolean rule52RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("22.68")) >= 0;
    }

    /** VALUAT_53: score >= 36. */
    boolean rule53Score(Valuation valuation) {
        return valuation.getScore() >= 36;
    }

    /** VALUAT_54: limitAmount >= 250. */
    boolean rule54LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_55: term >= 17. */
    boolean rule55Term(Valuation valuation) {
        return valuation.getTerm() >= 17;
    }

    /** VALUAT_56: feeAmount < 500. */
    boolean rule56FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_57: amount >= 10000. */
    boolean rule57Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_58: attempts >= 21. */
    boolean rule58Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 21;
    }

    /** VALUAT_59: priority < 33. */
    boolean rule59Priority(Valuation valuation) {
        return valuation.getPriority() < 33;
    }

    /** VALUAT_60: ratePercent < 8.86. */
    boolean rule60RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("8.86")) < 0;
    }

    /** VALUAT_61: score > 26. */
    boolean rule61Score(Valuation valuation) {
        return valuation.getScore() > 26;
    }

    /** VALUAT_62: limitAmount < 500. */
    boolean rule62LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_63: term > 6. */
    boolean rule63Term(Valuation valuation) {
        return valuation.getTerm() > 6;
    }

    /** VALUAT_64: feeAmount >= 1000. */
    boolean rule64FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_65: amount < 25000. */
    boolean rule65Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_66: attempts < 15. */
    boolean rule66Attempts(Valuation valuation) {
        return valuation.getAttempts() < 15;
    }

    /** VALUAT_67: priority > 20. */
    boolean rule67Priority(Valuation valuation) {
        return valuation.getPriority() > 20;
    }

    /** VALUAT_68: ratePercent >= 14.17. */
    boolean rule68RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("14.17")) >= 0;
    }

    /** VALUAT_69: score < 32. */
    boolean rule69Score(Valuation valuation) {
        return valuation.getScore() < 32;
    }

    /** VALUAT_70: limitAmount > 5000. */
    boolean rule70LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_71: term > 23. */
    boolean rule71Term(Valuation valuation) {
        return valuation.getTerm() > 23;
    }

    /** VALUAT_72: feeAmount >= 1000. */
    boolean rule72FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_73: amount < 25000. */
    boolean rule73Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_74: attempts >= 22. */
    boolean rule74Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 22;
    }

    /** VALUAT_75: priority < 36. */
    boolean rule75Priority(Valuation valuation) {
        return valuation.getPriority() < 36;
    }

    /** VALUAT_76: ratePercent < 7.07. */
    boolean rule76RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("7.07")) < 0;
    }

    /** VALUAT_77: score > 28. */
    boolean rule77Score(Valuation valuation) {
        return valuation.getScore() > 28;
    }

    /** VALUAT_78: limitAmount >= 250. */
    boolean rule78LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_79: term >= 5. */
    boolean rule79Term(Valuation valuation) {
        return valuation.getTerm() >= 5;
    }

    /** VALUAT_80: feeAmount >= 5000. */
    boolean rule80FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_81: amount < 2500. */
    boolean rule81Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_82: attempts >= 11. */
    boolean rule82Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 11;
    }

    /** VALUAT_83: priority > 30. */
    boolean rule83Priority(Valuation valuation) {
        return valuation.getPriority() > 30;
    }

    /** VALUAT_84: ratePercent < 7.62. */
    boolean rule84RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("7.62")) < 0;
    }

    /** VALUAT_85: score > 7. */
    boolean rule85Score(Valuation valuation) {
        return valuation.getScore() > 7;
    }

    /** VALUAT_86: limitAmount < 500. */
    boolean rule86LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_87: term < 12. */
    boolean rule87Term(Valuation valuation) {
        return valuation.getTerm() < 12;
    }

    /** VALUAT_88: feeAmount >= 2500. */
    boolean rule88FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_89: amount >= 5000. */
    boolean rule89Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_90: attempts > 38. */
    boolean rule90Attempts(Valuation valuation) {
        return valuation.getAttempts() > 38;
    }

    /** VALUAT_91: priority > 18. */
    boolean rule91Priority(Valuation valuation) {
        return valuation.getPriority() > 18;
    }

    /** VALUAT_92: ratePercent < 14.83. */
    boolean rule92RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("14.83")) < 0;
    }

    /** VALUAT_93: score > 20. */
    boolean rule93Score(Valuation valuation) {
        return valuation.getScore() > 20;
    }

    /** VALUAT_94: limitAmount < 2500. */
    boolean rule94LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_95: term >= 25. */
    boolean rule95Term(Valuation valuation) {
        return valuation.getTerm() >= 25;
    }

    /** VALUAT_96: feeAmount > 2500. */
    boolean rule96FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_97: amount >= 5000. */
    boolean rule97Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_98: attempts > 23. */
    boolean rule98Attempts(Valuation valuation) {
        return valuation.getAttempts() > 23;
    }
}
