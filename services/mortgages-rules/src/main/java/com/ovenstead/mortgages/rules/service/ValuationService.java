package com.ovenstead.mortgages.rules.service;

import com.ovenstead.mortgages.rules.domain.Valuation;
import com.ovenstead.mortgages.rules.repository.ValuationRepository;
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
        if (rule1FeeAmount(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2LimitAmount(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Priority(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4Term(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Amount(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Attempts(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Score(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8RatePercent(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9FeeAmount(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10LimitAmount(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11Priority(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12Term(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Amount(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Attempts(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15Score(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16RatePercent(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17FeeAmount(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18LimitAmount(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19Priority(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20Term(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Amount(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22Attempts(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23Score(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24RatePercent(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25FeeAmount(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26LimitAmount(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27Priority(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28Term(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Amount(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30Attempts(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31Score(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32RatePercent(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33FeeAmount(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34LimitAmount(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35Priority(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36Term(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Amount(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38Attempts(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39Score(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40RatePercent(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41FeeAmount(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42LimitAmount(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43Priority(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44Term(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Amount(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46Attempts(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47Score(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48RatePercent(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49FeeAmount(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50LimitAmount(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51Priority(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52Term(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Amount(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54Attempts(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55Score(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56RatePercent(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57FeeAmount(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58LimitAmount(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59Priority(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60Term(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Amount(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62Attempts(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63Score(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64RatePercent(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65FeeAmount(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66LimitAmount(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67Priority(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68Term(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Amount(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70Attempts(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71Score(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72RatePercent(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73FeeAmount(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74LimitAmount(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75Priority(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76Term(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Amount(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78Attempts(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79Score(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80RatePercent(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81FeeAmount(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82LimitAmount(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83Priority(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84Term(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Amount(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86Attempts(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87Score(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88RatePercent(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89FeeAmount(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90LimitAmount(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91Priority(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92Term(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Amount(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94Attempts(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95Score(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96RatePercent(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97FeeAmount(valuation)) {
            problems.add("VALUAT_97");
        }
        if (rule98LimitAmount(valuation)) {
            problems.add("VALUAT_98");
        }
        return problems;
    }

    /** VALUAT_01: feeAmount < 250. */
    boolean rule1FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_02: limitAmount < 25000. */
    boolean rule2LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_03: priority < 10. */
    boolean rule3Priority(Valuation valuation) {
        return valuation.getPriority() < 10;
    }

    /** VALUAT_04: term > 12. */
    boolean rule4Term(Valuation valuation) {
        return valuation.getTerm() > 12;
    }

    /** VALUAT_05: amount < 10000. */
    boolean rule5Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_06: attempts > 15. */
    boolean rule6Attempts(Valuation valuation) {
        return valuation.getAttempts() > 15;
    }

    /** VALUAT_07: score > 6. */
    boolean rule7Score(Valuation valuation) {
        return valuation.getScore() > 6;
    }

    /** VALUAT_08: ratePercent >= 18.75. */
    boolean rule8RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("18.75")) >= 0;
    }

    /** VALUAT_09: feeAmount < 250. */
    boolean rule9FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_10: limitAmount < 10000. */
    boolean rule10LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_11: priority > 25. */
    boolean rule11Priority(Valuation valuation) {
        return valuation.getPriority() > 25;
    }

    /** VALUAT_12: term < 38. */
    boolean rule12Term(Valuation valuation) {
        return valuation.getTerm() < 38;
    }

    /** VALUAT_13: amount < 500. */
    boolean rule13Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_14: attempts > 20. */
    boolean rule14Attempts(Valuation valuation) {
        return valuation.getAttempts() > 20;
    }

    /** VALUAT_15: score < 30. */
    boolean rule15Score(Valuation valuation) {
        return valuation.getScore() < 30;
    }

    /** VALUAT_16: ratePercent >= 5.37. */
    boolean rule16RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("5.37")) >= 0;
    }

    /** VALUAT_17: feeAmount < 250. */
    boolean rule17FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_18: limitAmount >= 5000. */
    boolean rule18LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_19: priority >= 6. */
    boolean rule19Priority(Valuation valuation) {
        return valuation.getPriority() >= 6;
    }

    /** VALUAT_20: term < 34. */
    boolean rule20Term(Valuation valuation) {
        return valuation.getTerm() < 34;
    }

    /** VALUAT_21: amount < 25000. */
    boolean rule21Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_22: attempts >= 22. */
    boolean rule22Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 22;
    }

    /** VALUAT_23: score > 34. */
    boolean rule23Score(Valuation valuation) {
        return valuation.getScore() > 34;
    }

    /** VALUAT_24: ratePercent >= 26.16. */
    boolean rule24RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("26.16")) >= 0;
    }

    /** VALUAT_25: feeAmount > 250. */
    boolean rule25FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_26: limitAmount >= 5000. */
    boolean rule26LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_27: priority >= 18. */
    boolean rule27Priority(Valuation valuation) {
        return valuation.getPriority() >= 18;
    }

    /** VALUAT_28: term > 34. */
    boolean rule28Term(Valuation valuation) {
        return valuation.getTerm() > 34;
    }

    /** VALUAT_29: amount < 1000. */
    boolean rule29Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_30: attempts < 3. */
    boolean rule30Attempts(Valuation valuation) {
        return valuation.getAttempts() < 3;
    }

    /** VALUAT_31: score >= 37. */
    boolean rule31Score(Valuation valuation) {
        return valuation.getScore() >= 37;
    }

    /** VALUAT_32: ratePercent >= 11.04. */
    boolean rule32RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("11.04")) >= 0;
    }

    /** VALUAT_33: feeAmount > 2500. */
    boolean rule33FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_34: limitAmount > 25000. */
    boolean rule34LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_35: priority >= 9. */
    boolean rule35Priority(Valuation valuation) {
        return valuation.getPriority() >= 9;
    }

    /** VALUAT_36: term < 33. */
    boolean rule36Term(Valuation valuation) {
        return valuation.getTerm() < 33;
    }

    /** VALUAT_37: amount >= 500. */
    boolean rule37Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_38: attempts >= 33. */
    boolean rule38Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 33;
    }

    /** VALUAT_39: score >= 21. */
    boolean rule39Score(Valuation valuation) {
        return valuation.getScore() >= 21;
    }

    /** VALUAT_40: ratePercent >= 18.78. */
    boolean rule40RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("18.78")) >= 0;
    }

    /** VALUAT_41: feeAmount < 1000. */
    boolean rule41FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_42: limitAmount >= 10000. */
    boolean rule42LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_43: priority >= 23. */
    boolean rule43Priority(Valuation valuation) {
        return valuation.getPriority() >= 23;
    }

    /** VALUAT_44: term > 18. */
    boolean rule44Term(Valuation valuation) {
        return valuation.getTerm() > 18;
    }

    /** VALUAT_45: amount >= 2500. */
    boolean rule45Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_46: attempts >= 24. */
    boolean rule46Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 24;
    }

    /** VALUAT_47: score > 5. */
    boolean rule47Score(Valuation valuation) {
        return valuation.getScore() > 5;
    }

    /** VALUAT_48: ratePercent >= 24.76. */
    boolean rule48RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("24.76")) >= 0;
    }

    /** VALUAT_49: feeAmount < 2500. */
    boolean rule49FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_50: limitAmount > 250. */
    boolean rule50LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_51: priority >= 29. */
    boolean rule51Priority(Valuation valuation) {
        return valuation.getPriority() >= 29;
    }

    /** VALUAT_52: term >= 26. */
    boolean rule52Term(Valuation valuation) {
        return valuation.getTerm() >= 26;
    }

    /** VALUAT_53: amount < 1000. */
    boolean rule53Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_54: attempts >= 6. */
    boolean rule54Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 6;
    }

    /** VALUAT_55: score >= 25. */
    boolean rule55Score(Valuation valuation) {
        return valuation.getScore() >= 25;
    }

    /** VALUAT_56: ratePercent >= 4.32. */
    boolean rule56RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("4.32")) >= 0;
    }

    /** VALUAT_57: feeAmount < 10000. */
    boolean rule57FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_58: limitAmount >= 250. */
    boolean rule58LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_59: priority >= 30. */
    boolean rule59Priority(Valuation valuation) {
        return valuation.getPriority() >= 30;
    }

    /** VALUAT_60: term >= 35. */
    boolean rule60Term(Valuation valuation) {
        return valuation.getTerm() >= 35;
    }

    /** VALUAT_61: amount < 10000. */
    boolean rule61Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_62: attempts < 7. */
    boolean rule62Attempts(Valuation valuation) {
        return valuation.getAttempts() < 7;
    }

    /** VALUAT_63: score < 6. */
    boolean rule63Score(Valuation valuation) {
        return valuation.getScore() < 6;
    }

    /** VALUAT_64: ratePercent < 2.42. */
    boolean rule64RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("2.42")) < 0;
    }

    /** VALUAT_65: feeAmount > 2500. */
    boolean rule65FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_66: limitAmount > 500. */
    boolean rule66LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_67: priority > 15. */
    boolean rule67Priority(Valuation valuation) {
        return valuation.getPriority() > 15;
    }

    /** VALUAT_68: term > 8. */
    boolean rule68Term(Valuation valuation) {
        return valuation.getTerm() > 8;
    }

    /** VALUAT_69: amount < 2500. */
    boolean rule69Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_70: attempts >= 16. */
    boolean rule70Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 16;
    }

    /** VALUAT_71: score >= 16. */
    boolean rule71Score(Valuation valuation) {
        return valuation.getScore() >= 16;
    }

    /** VALUAT_72: ratePercent >= 14.85. */
    boolean rule72RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("14.85")) >= 0;
    }

    /** VALUAT_73: feeAmount >= 5000. */
    boolean rule73FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_74: limitAmount < 25000. */
    boolean rule74LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_75: priority < 2. */
    boolean rule75Priority(Valuation valuation) {
        return valuation.getPriority() < 2;
    }

    /** VALUAT_76: term >= 36. */
    boolean rule76Term(Valuation valuation) {
        return valuation.getTerm() >= 36;
    }

    /** VALUAT_77: amount > 25000. */
    boolean rule77Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_78: attempts > 28. */
    boolean rule78Attempts(Valuation valuation) {
        return valuation.getAttempts() > 28;
    }

    /** VALUAT_79: score >= 9. */
    boolean rule79Score(Valuation valuation) {
        return valuation.getScore() >= 9;
    }

    /** VALUAT_80: ratePercent > 24.44. */
    boolean rule80RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("24.44")) > 0;
    }

    /** VALUAT_81: feeAmount >= 5000. */
    boolean rule81FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_82: limitAmount > 10000. */
    boolean rule82LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_83: priority < 22. */
    boolean rule83Priority(Valuation valuation) {
        return valuation.getPriority() < 22;
    }

    /** VALUAT_84: term > 24. */
    boolean rule84Term(Valuation valuation) {
        return valuation.getTerm() > 24;
    }

    /** VALUAT_85: amount >= 500. */
    boolean rule85Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_86: attempts < 30. */
    boolean rule86Attempts(Valuation valuation) {
        return valuation.getAttempts() < 30;
    }

    /** VALUAT_87: score > 7. */
    boolean rule87Score(Valuation valuation) {
        return valuation.getScore() > 7;
    }

    /** VALUAT_88: ratePercent < 9.62. */
    boolean rule88RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("9.62")) < 0;
    }

    /** VALUAT_89: feeAmount > 2500. */
    boolean rule89FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_90: limitAmount > 1000. */
    boolean rule90LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_91: priority >= 25. */
    boolean rule91Priority(Valuation valuation) {
        return valuation.getPriority() >= 25;
    }

    /** VALUAT_92: term < 15. */
    boolean rule92Term(Valuation valuation) {
        return valuation.getTerm() < 15;
    }

    /** VALUAT_93: amount >= 500. */
    boolean rule93Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_94: attempts < 9. */
    boolean rule94Attempts(Valuation valuation) {
        return valuation.getAttempts() < 9;
    }

    /** VALUAT_95: score > 40. */
    boolean rule95Score(Valuation valuation) {
        return valuation.getScore() > 40;
    }

    /** VALUAT_96: ratePercent >= 6.19. */
    boolean rule96RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("6.19")) >= 0;
    }

    /** VALUAT_97: feeAmount >= 500. */
    boolean rule97FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_98: limitAmount >= 250. */
    boolean rule98LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
