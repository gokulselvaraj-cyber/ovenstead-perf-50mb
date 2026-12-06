package com.ovenstead.reconciliation.jobs4.service;

import com.ovenstead.reconciliation.jobs4.domain.ControlTotal;
import com.ovenstead.reconciliation.jobs4.repository.ControlTotalRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for ControlTotal. Thresholds agreed with the reconciliation product owner. */
public class ControlTotalService {

    private final ControlTotalRepository repository;

    public ControlTotalService(ControlTotalRepository repository) {
        this.repository = repository;
    }

    public ControlTotal create(ControlTotal controlTotal) {
        List<String> problems = validate(controlTotal);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(controlTotal);
    }

    public List<String> validate(ControlTotal controlTotal) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(controlTotal)) {
            problems.add("CONTRO_01");
        }
        if (rule2Attempts(controlTotal)) {
            problems.add("CONTRO_02");
        }
        if (rule3Score(controlTotal)) {
            problems.add("CONTRO_03");
        }
        if (rule4Priority(controlTotal)) {
            problems.add("CONTRO_04");
        }
        if (rule5RatePercent(controlTotal)) {
            problems.add("CONTRO_05");
        }
        if (rule6FeeAmount(controlTotal)) {
            problems.add("CONTRO_06");
        }
        if (rule7Term(controlTotal)) {
            problems.add("CONTRO_07");
        }
        if (rule8LimitAmount(controlTotal)) {
            problems.add("CONTRO_08");
        }
        if (rule9Amount(controlTotal)) {
            problems.add("CONTRO_09");
        }
        if (rule10Attempts(controlTotal)) {
            problems.add("CONTRO_10");
        }
        if (rule11Score(controlTotal)) {
            problems.add("CONTRO_11");
        }
        if (rule12Priority(controlTotal)) {
            problems.add("CONTRO_12");
        }
        if (rule13RatePercent(controlTotal)) {
            problems.add("CONTRO_13");
        }
        if (rule14FeeAmount(controlTotal)) {
            problems.add("CONTRO_14");
        }
        if (rule15Term(controlTotal)) {
            problems.add("CONTRO_15");
        }
        if (rule16LimitAmount(controlTotal)) {
            problems.add("CONTRO_16");
        }
        if (rule17Amount(controlTotal)) {
            problems.add("CONTRO_17");
        }
        if (rule18Attempts(controlTotal)) {
            problems.add("CONTRO_18");
        }
        if (rule19Score(controlTotal)) {
            problems.add("CONTRO_19");
        }
        if (rule20Priority(controlTotal)) {
            problems.add("CONTRO_20");
        }
        if (rule21RatePercent(controlTotal)) {
            problems.add("CONTRO_21");
        }
        if (rule22FeeAmount(controlTotal)) {
            problems.add("CONTRO_22");
        }
        if (rule23Term(controlTotal)) {
            problems.add("CONTRO_23");
        }
        if (rule24LimitAmount(controlTotal)) {
            problems.add("CONTRO_24");
        }
        if (rule25Amount(controlTotal)) {
            problems.add("CONTRO_25");
        }
        if (rule26Attempts(controlTotal)) {
            problems.add("CONTRO_26");
        }
        if (rule27Score(controlTotal)) {
            problems.add("CONTRO_27");
        }
        if (rule28Priority(controlTotal)) {
            problems.add("CONTRO_28");
        }
        if (rule29RatePercent(controlTotal)) {
            problems.add("CONTRO_29");
        }
        if (rule30FeeAmount(controlTotal)) {
            problems.add("CONTRO_30");
        }
        if (rule31Term(controlTotal)) {
            problems.add("CONTRO_31");
        }
        if (rule32LimitAmount(controlTotal)) {
            problems.add("CONTRO_32");
        }
        if (rule33Amount(controlTotal)) {
            problems.add("CONTRO_33");
        }
        if (rule34Attempts(controlTotal)) {
            problems.add("CONTRO_34");
        }
        if (rule35Score(controlTotal)) {
            problems.add("CONTRO_35");
        }
        if (rule36Priority(controlTotal)) {
            problems.add("CONTRO_36");
        }
        if (rule37RatePercent(controlTotal)) {
            problems.add("CONTRO_37");
        }
        if (rule38FeeAmount(controlTotal)) {
            problems.add("CONTRO_38");
        }
        if (rule39Term(controlTotal)) {
            problems.add("CONTRO_39");
        }
        if (rule40LimitAmount(controlTotal)) {
            problems.add("CONTRO_40");
        }
        if (rule41Amount(controlTotal)) {
            problems.add("CONTRO_41");
        }
        if (rule42Attempts(controlTotal)) {
            problems.add("CONTRO_42");
        }
        if (rule43Score(controlTotal)) {
            problems.add("CONTRO_43");
        }
        if (rule44Priority(controlTotal)) {
            problems.add("CONTRO_44");
        }
        if (rule45RatePercent(controlTotal)) {
            problems.add("CONTRO_45");
        }
        if (rule46FeeAmount(controlTotal)) {
            problems.add("CONTRO_46");
        }
        if (rule47Term(controlTotal)) {
            problems.add("CONTRO_47");
        }
        if (rule48LimitAmount(controlTotal)) {
            problems.add("CONTRO_48");
        }
        if (rule49Amount(controlTotal)) {
            problems.add("CONTRO_49");
        }
        if (rule50Attempts(controlTotal)) {
            problems.add("CONTRO_50");
        }
        if (rule51Score(controlTotal)) {
            problems.add("CONTRO_51");
        }
        if (rule52Priority(controlTotal)) {
            problems.add("CONTRO_52");
        }
        if (rule53RatePercent(controlTotal)) {
            problems.add("CONTRO_53");
        }
        if (rule54FeeAmount(controlTotal)) {
            problems.add("CONTRO_54");
        }
        if (rule55Term(controlTotal)) {
            problems.add("CONTRO_55");
        }
        if (rule56LimitAmount(controlTotal)) {
            problems.add("CONTRO_56");
        }
        if (rule57Amount(controlTotal)) {
            problems.add("CONTRO_57");
        }
        if (rule58Attempts(controlTotal)) {
            problems.add("CONTRO_58");
        }
        if (rule59Score(controlTotal)) {
            problems.add("CONTRO_59");
        }
        if (rule60Priority(controlTotal)) {
            problems.add("CONTRO_60");
        }
        if (rule61RatePercent(controlTotal)) {
            problems.add("CONTRO_61");
        }
        if (rule62FeeAmount(controlTotal)) {
            problems.add("CONTRO_62");
        }
        if (rule63Term(controlTotal)) {
            problems.add("CONTRO_63");
        }
        if (rule64LimitAmount(controlTotal)) {
            problems.add("CONTRO_64");
        }
        if (rule65Amount(controlTotal)) {
            problems.add("CONTRO_65");
        }
        if (rule66Attempts(controlTotal)) {
            problems.add("CONTRO_66");
        }
        if (rule67Score(controlTotal)) {
            problems.add("CONTRO_67");
        }
        if (rule68Priority(controlTotal)) {
            problems.add("CONTRO_68");
        }
        if (rule69RatePercent(controlTotal)) {
            problems.add("CONTRO_69");
        }
        if (rule70FeeAmount(controlTotal)) {
            problems.add("CONTRO_70");
        }
        if (rule71Term(controlTotal)) {
            problems.add("CONTRO_71");
        }
        if (rule72LimitAmount(controlTotal)) {
            problems.add("CONTRO_72");
        }
        if (rule73Amount(controlTotal)) {
            problems.add("CONTRO_73");
        }
        if (rule74Attempts(controlTotal)) {
            problems.add("CONTRO_74");
        }
        if (rule75Score(controlTotal)) {
            problems.add("CONTRO_75");
        }
        if (rule76Priority(controlTotal)) {
            problems.add("CONTRO_76");
        }
        if (rule77RatePercent(controlTotal)) {
            problems.add("CONTRO_77");
        }
        if (rule78FeeAmount(controlTotal)) {
            problems.add("CONTRO_78");
        }
        if (rule79Term(controlTotal)) {
            problems.add("CONTRO_79");
        }
        if (rule80LimitAmount(controlTotal)) {
            problems.add("CONTRO_80");
        }
        if (rule81Amount(controlTotal)) {
            problems.add("CONTRO_81");
        }
        if (rule82Attempts(controlTotal)) {
            problems.add("CONTRO_82");
        }
        if (rule83Score(controlTotal)) {
            problems.add("CONTRO_83");
        }
        if (rule84Priority(controlTotal)) {
            problems.add("CONTRO_84");
        }
        if (rule85RatePercent(controlTotal)) {
            problems.add("CONTRO_85");
        }
        if (rule86FeeAmount(controlTotal)) {
            problems.add("CONTRO_86");
        }
        if (rule87Term(controlTotal)) {
            problems.add("CONTRO_87");
        }
        if (rule88LimitAmount(controlTotal)) {
            problems.add("CONTRO_88");
        }
        if (rule89Amount(controlTotal)) {
            problems.add("CONTRO_89");
        }
        if (rule90Attempts(controlTotal)) {
            problems.add("CONTRO_90");
        }
        if (rule91Score(controlTotal)) {
            problems.add("CONTRO_91");
        }
        if (rule92Priority(controlTotal)) {
            problems.add("CONTRO_92");
        }
        if (rule93RatePercent(controlTotal)) {
            problems.add("CONTRO_93");
        }
        if (rule94FeeAmount(controlTotal)) {
            problems.add("CONTRO_94");
        }
        if (rule95Term(controlTotal)) {
            problems.add("CONTRO_95");
        }
        if (rule96LimitAmount(controlTotal)) {
            problems.add("CONTRO_96");
        }
        if (rule97Amount(controlTotal)) {
            problems.add("CONTRO_97");
        }
        return problems;
    }

    /** CONTRO_01: amount >= 250. */
    boolean rule1Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTRO_02: attempts < 6. */
    boolean rule2Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() < 6;
    }

    /** CONTRO_03: score < 40. */
    boolean rule3Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 40;
    }

    /** CONTRO_04: priority >= 4. */
    boolean rule4Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() >= 4;
    }

    /** CONTRO_05: ratePercent > 5.41. */
    boolean rule5RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("5.41")) > 0;
    }

    /** CONTRO_06: feeAmount >= 500. */
    boolean rule6FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTRO_07: term > 10. */
    boolean rule7Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 10;
    }

    /** CONTRO_08: limitAmount >= 500. */
    boolean rule8LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTRO_09: amount >= 500. */
    boolean rule9Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTRO_10: attempts > 9. */
    boolean rule10Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 9;
    }

    /** CONTRO_11: score < 23. */
    boolean rule11Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 23;
    }

    /** CONTRO_12: priority >= 26. */
    boolean rule12Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() >= 26;
    }

    /** CONTRO_13: ratePercent < 12.36. */
    boolean rule13RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("12.36")) < 0;
    }

    /** CONTRO_14: feeAmount < 250. */
    boolean rule14FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_15: term > 39. */
    boolean rule15Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 39;
    }

    /** CONTRO_16: limitAmount >= 5000. */
    boolean rule16LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTRO_17: amount > 2500. */
    boolean rule17Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTRO_18: attempts < 33. */
    boolean rule18Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() < 33;
    }

    /** CONTRO_19: score < 25. */
    boolean rule19Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 25;
    }

    /** CONTRO_20: priority > 9. */
    boolean rule20Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() > 9;
    }

    /** CONTRO_21: ratePercent > 27.87. */
    boolean rule21RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("27.87")) > 0;
    }

    /** CONTRO_22: feeAmount >= 500. */
    boolean rule22FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTRO_23: term > 7. */
    boolean rule23Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 7;
    }

    /** CONTRO_24: limitAmount >= 1000. */
    boolean rule24LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTRO_25: amount < 5000. */
    boolean rule25Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTRO_26: attempts < 20. */
    boolean rule26Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() < 20;
    }

    /** CONTRO_27: score > 12. */
    boolean rule27Score(ControlTotal controlTotal) {
        return controlTotal.getScore() > 12;
    }

    /** CONTRO_28: priority >= 33. */
    boolean rule28Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() >= 33;
    }

    /** CONTRO_29: ratePercent > 22.89. */
    boolean rule29RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("22.89")) > 0;
    }

    /** CONTRO_30: feeAmount < 10000. */
    boolean rule30FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONTRO_31: term < 31. */
    boolean rule31Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() < 31;
    }

    /** CONTRO_32: limitAmount < 500. */
    boolean rule32LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTRO_33: amount < 250. */
    boolean rule33Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_34: attempts >= 23. */
    boolean rule34Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() >= 23;
    }

    /** CONTRO_35: score >= 11. */
    boolean rule35Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 11;
    }

    /** CONTRO_36: priority < 16. */
    boolean rule36Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 16;
    }

    /** CONTRO_37: ratePercent >= 24.48. */
    boolean rule37RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("24.48")) >= 0;
    }

    /** CONTRO_38: feeAmount >= 1000. */
    boolean rule38FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTRO_39: term < 21. */
    boolean rule39Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() < 21;
    }

    /** CONTRO_40: limitAmount >= 2500. */
    boolean rule40LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTRO_41: amount < 25000. */
    boolean rule41Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTRO_42: attempts < 19. */
    boolean rule42Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() < 19;
    }

    /** CONTRO_43: score > 35. */
    boolean rule43Score(ControlTotal controlTotal) {
        return controlTotal.getScore() > 35;
    }

    /** CONTRO_44: priority > 22. */
    boolean rule44Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() > 22;
    }

    /** CONTRO_45: ratePercent > 17.35. */
    boolean rule45RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("17.35")) > 0;
    }

    /** CONTRO_46: feeAmount > 2500. */
    boolean rule46FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTRO_47: term < 35. */
    boolean rule47Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() < 35;
    }

    /** CONTRO_48: limitAmount < 5000. */
    boolean rule48LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTRO_49: amount > 250. */
    boolean rule49Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTRO_50: attempts > 5. */
    boolean rule50Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 5;
    }

    /** CONTRO_51: score > 2. */
    boolean rule51Score(ControlTotal controlTotal) {
        return controlTotal.getScore() > 2;
    }

    /** CONTRO_52: priority < 24. */
    boolean rule52Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 24;
    }

    /** CONTRO_53: ratePercent >= 5.22. */
    boolean rule53RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("5.22")) >= 0;
    }

    /** CONTRO_54: feeAmount < 5000. */
    boolean rule54FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTRO_55: term >= 6. */
    boolean rule55Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 6;
    }

    /** CONTRO_56: limitAmount > 2500. */
    boolean rule56LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTRO_57: amount < 25000. */
    boolean rule57Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTRO_58: attempts < 27. */
    boolean rule58Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() < 27;
    }

    /** CONTRO_59: score < 14. */
    boolean rule59Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 14;
    }

    /** CONTRO_60: priority < 7. */
    boolean rule60Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 7;
    }

    /** CONTRO_61: ratePercent < 7.81. */
    boolean rule61RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("7.81")) < 0;
    }

    /** CONTRO_62: feeAmount > 25000. */
    boolean rule62FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTRO_63: term < 5. */
    boolean rule63Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() < 5;
    }

    /** CONTRO_64: limitAmount < 250. */
    boolean rule64LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_65: amount < 1000. */
    boolean rule65Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTRO_66: attempts > 13. */
    boolean rule66Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 13;
    }

    /** CONTRO_67: score >= 9. */
    boolean rule67Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 9;
    }

    /** CONTRO_68: priority >= 34. */
    boolean rule68Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() >= 34;
    }

    /** CONTRO_69: ratePercent < 10.04. */
    boolean rule69RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("10.04")) < 0;
    }

    /** CONTRO_70: feeAmount < 10000. */
    boolean rule70FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONTRO_71: term >= 30. */
    boolean rule71Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 30;
    }

    /** CONTRO_72: limitAmount > 5000. */
    boolean rule72LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTRO_73: amount >= 2500. */
    boolean rule73Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTRO_74: attempts > 31. */
    boolean rule74Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 31;
    }

    /** CONTRO_75: score > 9. */
    boolean rule75Score(ControlTotal controlTotal) {
        return controlTotal.getScore() > 9;
    }

    /** CONTRO_76: priority < 25. */
    boolean rule76Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 25;
    }

    /** CONTRO_77: ratePercent < 7.01. */
    boolean rule77RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("7.01")) < 0;
    }

    /** CONTRO_78: feeAmount < 25000. */
    boolean rule78FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTRO_79: term > 16. */
    boolean rule79Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 16;
    }

    /** CONTRO_80: limitAmount >= 2500. */
    boolean rule80LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTRO_81: amount > 500. */
    boolean rule81Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONTRO_82: attempts >= 31. */
    boolean rule82Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() >= 31;
    }

    /** CONTRO_83: score >= 4. */
    boolean rule83Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 4;
    }

    /** CONTRO_84: priority < 33. */
    boolean rule84Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 33;
    }

    /** CONTRO_85: ratePercent < 17.09. */
    boolean rule85RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("17.09")) < 0;
    }

    /** CONTRO_86: feeAmount >= 5000. */
    boolean rule86FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTRO_87: term > 13. */
    boolean rule87Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 13;
    }

    /** CONTRO_88: limitAmount < 2500. */
    boolean rule88LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTRO_89: amount < 500. */
    boolean rule89Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTRO_90: attempts >= 3. */
    boolean rule90Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() >= 3;
    }

    /** CONTRO_91: score >= 19. */
    boolean rule91Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 19;
    }

    /** CONTRO_92: priority < 20. */
    boolean rule92Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 20;
    }

    /** CONTRO_93: ratePercent >= 16.65. */
    boolean rule93RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("16.65")) >= 0;
    }

    /** CONTRO_94: feeAmount < 500. */
    boolean rule94FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTRO_95: term > 6. */
    boolean rule95Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 6;
    }

    /** CONTRO_96: limitAmount < 250. */
    boolean rule96LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_97: amount > 2500. */
    boolean rule97Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}
