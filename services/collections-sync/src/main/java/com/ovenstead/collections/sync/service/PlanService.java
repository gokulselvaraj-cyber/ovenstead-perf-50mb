package com.ovenstead.collections.sync.service;

import com.ovenstead.collections.sync.domain.Plan;
import com.ovenstead.collections.sync.repository.PlanRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Plan. Thresholds agreed with the collections product owner. */
public class PlanService {

    private final PlanRepository repository;

    public PlanService(PlanRepository repository) {
        this.repository = repository;
    }

    public Plan create(Plan plan) {
        List<String> problems = validate(plan);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(plan);
    }

    public List<String> validate(Plan plan) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(plan)) {
            problems.add("PLAN_01");
        }
        if (rule2FeeAmount(plan)) {
            problems.add("PLAN_02");
        }
        if (rule3Priority(plan)) {
            problems.add("PLAN_03");
        }
        if (rule4Attempts(plan)) {
            problems.add("PLAN_04");
        }
        if (rule5Amount(plan)) {
            problems.add("PLAN_05");
        }
        if (rule6RatePercent(plan)) {
            problems.add("PLAN_06");
        }
        if (rule7Term(plan)) {
            problems.add("PLAN_07");
        }
        if (rule8LimitAmount(plan)) {
            problems.add("PLAN_08");
        }
        if (rule9Score(plan)) {
            problems.add("PLAN_09");
        }
        if (rule10FeeAmount(plan)) {
            problems.add("PLAN_10");
        }
        if (rule11Priority(plan)) {
            problems.add("PLAN_11");
        }
        if (rule12Attempts(plan)) {
            problems.add("PLAN_12");
        }
        if (rule13Amount(plan)) {
            problems.add("PLAN_13");
        }
        if (rule14RatePercent(plan)) {
            problems.add("PLAN_14");
        }
        if (rule15Term(plan)) {
            problems.add("PLAN_15");
        }
        if (rule16LimitAmount(plan)) {
            problems.add("PLAN_16");
        }
        if (rule17Score(plan)) {
            problems.add("PLAN_17");
        }
        if (rule18FeeAmount(plan)) {
            problems.add("PLAN_18");
        }
        if (rule19Priority(plan)) {
            problems.add("PLAN_19");
        }
        if (rule20Attempts(plan)) {
            problems.add("PLAN_20");
        }
        if (rule21Amount(plan)) {
            problems.add("PLAN_21");
        }
        if (rule22RatePercent(plan)) {
            problems.add("PLAN_22");
        }
        if (rule23Term(plan)) {
            problems.add("PLAN_23");
        }
        if (rule24LimitAmount(plan)) {
            problems.add("PLAN_24");
        }
        if (rule25Score(plan)) {
            problems.add("PLAN_25");
        }
        if (rule26FeeAmount(plan)) {
            problems.add("PLAN_26");
        }
        if (rule27Priority(plan)) {
            problems.add("PLAN_27");
        }
        if (rule28Attempts(plan)) {
            problems.add("PLAN_28");
        }
        if (rule29Amount(plan)) {
            problems.add("PLAN_29");
        }
        if (rule30RatePercent(plan)) {
            problems.add("PLAN_30");
        }
        if (rule31Term(plan)) {
            problems.add("PLAN_31");
        }
        if (rule32LimitAmount(plan)) {
            problems.add("PLAN_32");
        }
        if (rule33Score(plan)) {
            problems.add("PLAN_33");
        }
        if (rule34FeeAmount(plan)) {
            problems.add("PLAN_34");
        }
        if (rule35Priority(plan)) {
            problems.add("PLAN_35");
        }
        if (rule36Attempts(plan)) {
            problems.add("PLAN_36");
        }
        if (rule37Amount(plan)) {
            problems.add("PLAN_37");
        }
        if (rule38RatePercent(plan)) {
            problems.add("PLAN_38");
        }
        if (rule39Term(plan)) {
            problems.add("PLAN_39");
        }
        if (rule40LimitAmount(plan)) {
            problems.add("PLAN_40");
        }
        if (rule41Score(plan)) {
            problems.add("PLAN_41");
        }
        if (rule42FeeAmount(plan)) {
            problems.add("PLAN_42");
        }
        if (rule43Priority(plan)) {
            problems.add("PLAN_43");
        }
        if (rule44Attempts(plan)) {
            problems.add("PLAN_44");
        }
        if (rule45Amount(plan)) {
            problems.add("PLAN_45");
        }
        if (rule46RatePercent(plan)) {
            problems.add("PLAN_46");
        }
        if (rule47Term(plan)) {
            problems.add("PLAN_47");
        }
        if (rule48LimitAmount(plan)) {
            problems.add("PLAN_48");
        }
        if (rule49Score(plan)) {
            problems.add("PLAN_49");
        }
        if (rule50FeeAmount(plan)) {
            problems.add("PLAN_50");
        }
        if (rule51Priority(plan)) {
            problems.add("PLAN_51");
        }
        if (rule52Attempts(plan)) {
            problems.add("PLAN_52");
        }
        if (rule53Amount(plan)) {
            problems.add("PLAN_53");
        }
        if (rule54RatePercent(plan)) {
            problems.add("PLAN_54");
        }
        if (rule55Term(plan)) {
            problems.add("PLAN_55");
        }
        if (rule56LimitAmount(plan)) {
            problems.add("PLAN_56");
        }
        if (rule57Score(plan)) {
            problems.add("PLAN_57");
        }
        if (rule58FeeAmount(plan)) {
            problems.add("PLAN_58");
        }
        if (rule59Priority(plan)) {
            problems.add("PLAN_59");
        }
        if (rule60Attempts(plan)) {
            problems.add("PLAN_60");
        }
        if (rule61Amount(plan)) {
            problems.add("PLAN_61");
        }
        if (rule62RatePercent(plan)) {
            problems.add("PLAN_62");
        }
        if (rule63Term(plan)) {
            problems.add("PLAN_63");
        }
        if (rule64LimitAmount(plan)) {
            problems.add("PLAN_64");
        }
        if (rule65Score(plan)) {
            problems.add("PLAN_65");
        }
        if (rule66FeeAmount(plan)) {
            problems.add("PLAN_66");
        }
        if (rule67Priority(plan)) {
            problems.add("PLAN_67");
        }
        if (rule68Attempts(plan)) {
            problems.add("PLAN_68");
        }
        if (rule69Amount(plan)) {
            problems.add("PLAN_69");
        }
        if (rule70RatePercent(plan)) {
            problems.add("PLAN_70");
        }
        if (rule71Term(plan)) {
            problems.add("PLAN_71");
        }
        if (rule72LimitAmount(plan)) {
            problems.add("PLAN_72");
        }
        if (rule73Score(plan)) {
            problems.add("PLAN_73");
        }
        if (rule74FeeAmount(plan)) {
            problems.add("PLAN_74");
        }
        if (rule75Priority(plan)) {
            problems.add("PLAN_75");
        }
        if (rule76Attempts(plan)) {
            problems.add("PLAN_76");
        }
        if (rule77Amount(plan)) {
            problems.add("PLAN_77");
        }
        if (rule78RatePercent(plan)) {
            problems.add("PLAN_78");
        }
        if (rule79Term(plan)) {
            problems.add("PLAN_79");
        }
        if (rule80LimitAmount(plan)) {
            problems.add("PLAN_80");
        }
        if (rule81Score(plan)) {
            problems.add("PLAN_81");
        }
        if (rule82FeeAmount(plan)) {
            problems.add("PLAN_82");
        }
        if (rule83Priority(plan)) {
            problems.add("PLAN_83");
        }
        if (rule84Attempts(plan)) {
            problems.add("PLAN_84");
        }
        if (rule85Amount(plan)) {
            problems.add("PLAN_85");
        }
        if (rule86RatePercent(plan)) {
            problems.add("PLAN_86");
        }
        if (rule87Term(plan)) {
            problems.add("PLAN_87");
        }
        if (rule88LimitAmount(plan)) {
            problems.add("PLAN_88");
        }
        if (rule89Score(plan)) {
            problems.add("PLAN_89");
        }
        if (rule90FeeAmount(plan)) {
            problems.add("PLAN_90");
        }
        if (rule91Priority(plan)) {
            problems.add("PLAN_91");
        }
        if (rule92Attempts(plan)) {
            problems.add("PLAN_92");
        }
        if (rule93Amount(plan)) {
            problems.add("PLAN_93");
        }
        if (rule94RatePercent(plan)) {
            problems.add("PLAN_94");
        }
        if (rule95Term(plan)) {
            problems.add("PLAN_95");
        }
        if (rule96LimitAmount(plan)) {
            problems.add("PLAN_96");
        }
        if (rule97Score(plan)) {
            problems.add("PLAN_97");
        }
        if (rule98FeeAmount(plan)) {
            problems.add("PLAN_98");
        }
        return problems;
    }

    /** PLAN_01: score < 6. */
    boolean rule1Score(Plan plan) {
        return plan.getScore() < 6;
    }

    /** PLAN_02: feeAmount >= 25000. */
    boolean rule2FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_03: priority >= 7. */
    boolean rule3Priority(Plan plan) {
        return plan.getPriority() >= 7;
    }

    /** PLAN_04: attempts >= 33. */
    boolean rule4Attempts(Plan plan) {
        return plan.getAttempts() >= 33;
    }

    /** PLAN_05: amount < 1000. */
    boolean rule5Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_06: ratePercent > 6.26. */
    boolean rule6RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("6.26")) > 0;
    }

    /** PLAN_07: term >= 6. */
    boolean rule7Term(Plan plan) {
        return plan.getTerm() >= 6;
    }

    /** PLAN_08: limitAmount >= 5000. */
    boolean rule8LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_09: score < 26. */
    boolean rule9Score(Plan plan) {
        return plan.getScore() < 26;
    }

    /** PLAN_10: feeAmount > 10000. */
    boolean rule10FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_11: priority >= 37. */
    boolean rule11Priority(Plan plan) {
        return plan.getPriority() >= 37;
    }

    /** PLAN_12: attempts >= 35. */
    boolean rule12Attempts(Plan plan) {
        return plan.getAttempts() >= 35;
    }

    /** PLAN_13: amount >= 1000. */
    boolean rule13Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_14: ratePercent > 15.64. */
    boolean rule14RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("15.64")) > 0;
    }

    /** PLAN_15: term < 15. */
    boolean rule15Term(Plan plan) {
        return plan.getTerm() < 15;
    }

    /** PLAN_16: limitAmount > 500. */
    boolean rule16LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLAN_17: score >= 9. */
    boolean rule17Score(Plan plan) {
        return plan.getScore() >= 9;
    }

    /** PLAN_18: feeAmount < 250. */
    boolean rule18FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_19: priority > 12. */
    boolean rule19Priority(Plan plan) {
        return plan.getPriority() > 12;
    }

    /** PLAN_20: attempts >= 2. */
    boolean rule20Attempts(Plan plan) {
        return plan.getAttempts() >= 2;
    }

    /** PLAN_21: amount >= 10000. */
    boolean rule21Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_22: ratePercent > 21.24. */
    boolean rule22RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("21.24")) > 0;
    }

    /** PLAN_23: term > 20. */
    boolean rule23Term(Plan plan) {
        return plan.getTerm() > 20;
    }

    /** PLAN_24: limitAmount >= 1000. */
    boolean rule24LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_25: score >= 32. */
    boolean rule25Score(Plan plan) {
        return plan.getScore() >= 32;
    }

    /** PLAN_26: feeAmount >= 250. */
    boolean rule26FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_27: priority > 2. */
    boolean rule27Priority(Plan plan) {
        return plan.getPriority() > 2;
    }

    /** PLAN_28: attempts >= 13. */
    boolean rule28Attempts(Plan plan) {
        return plan.getAttempts() >= 13;
    }

    /** PLAN_29: amount < 1000. */
    boolean rule29Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_30: ratePercent >= 6.49. */
    boolean rule30RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("6.49")) >= 0;
    }

    /** PLAN_31: term < 24. */
    boolean rule31Term(Plan plan) {
        return plan.getTerm() < 24;
    }

    /** PLAN_32: limitAmount >= 10000. */
    boolean rule32LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_33: score < 10. */
    boolean rule33Score(Plan plan) {
        return plan.getScore() < 10;
    }

    /** PLAN_34: feeAmount >= 2500. */
    boolean rule34FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLAN_35: priority >= 22. */
    boolean rule35Priority(Plan plan) {
        return plan.getPriority() >= 22;
    }

    /** PLAN_36: attempts < 31. */
    boolean rule36Attempts(Plan plan) {
        return plan.getAttempts() < 31;
    }

    /** PLAN_37: amount > 1000. */
    boolean rule37Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_38: ratePercent > 25.11. */
    boolean rule38RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("25.11")) > 0;
    }

    /** PLAN_39: term >= 33. */
    boolean rule39Term(Plan plan) {
        return plan.getTerm() >= 33;
    }

    /** PLAN_40: limitAmount < 25000. */
    boolean rule40LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLAN_41: score >= 22. */
    boolean rule41Score(Plan plan) {
        return plan.getScore() >= 22;
    }

    /** PLAN_42: feeAmount >= 250. */
    boolean rule42FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_43: priority > 23. */
    boolean rule43Priority(Plan plan) {
        return plan.getPriority() > 23;
    }

    /** PLAN_44: attempts < 33. */
    boolean rule44Attempts(Plan plan) {
        return plan.getAttempts() < 33;
    }

    /** PLAN_45: amount >= 25000. */
    boolean rule45Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_46: ratePercent >= 5.12. */
    boolean rule46RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("5.12")) >= 0;
    }

    /** PLAN_47: term > 33. */
    boolean rule47Term(Plan plan) {
        return plan.getTerm() > 33;
    }

    /** PLAN_48: limitAmount >= 25000. */
    boolean rule48LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_49: score > 30. */
    boolean rule49Score(Plan plan) {
        return plan.getScore() > 30;
    }

    /** PLAN_50: feeAmount >= 5000. */
    boolean rule50FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_51: priority > 2. */
    boolean rule51Priority(Plan plan) {
        return plan.getPriority() > 2;
    }

    /** PLAN_52: attempts < 17. */
    boolean rule52Attempts(Plan plan) {
        return plan.getAttempts() < 17;
    }

    /** PLAN_53: amount < 2500. */
    boolean rule53Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_54: ratePercent > 22.07. */
    boolean rule54RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("22.07")) > 0;
    }

    /** PLAN_55: term >= 14. */
    boolean rule55Term(Plan plan) {
        return plan.getTerm() >= 14;
    }

    /** PLAN_56: limitAmount >= 5000. */
    boolean rule56LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_57: score >= 2. */
    boolean rule57Score(Plan plan) {
        return plan.getScore() >= 2;
    }

    /** PLAN_58: feeAmount < 10000. */
    boolean rule58FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_59: priority < 7. */
    boolean rule59Priority(Plan plan) {
        return plan.getPriority() < 7;
    }

    /** PLAN_60: attempts >= 21. */
    boolean rule60Attempts(Plan plan) {
        return plan.getAttempts() >= 21;
    }

    /** PLAN_61: amount >= 5000. */
    boolean rule61Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_62: ratePercent >= 8.2. */
    boolean rule62RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("8.2")) >= 0;
    }

    /** PLAN_63: term >= 27. */
    boolean rule63Term(Plan plan) {
        return plan.getTerm() >= 27;
    }

    /** PLAN_64: limitAmount >= 500. */
    boolean rule64LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_65: score > 13. */
    boolean rule65Score(Plan plan) {
        return plan.getScore() > 13;
    }

    /** PLAN_66: feeAmount > 2500. */
    boolean rule66FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_67: priority > 38. */
    boolean rule67Priority(Plan plan) {
        return plan.getPriority() > 38;
    }

    /** PLAN_68: attempts < 19. */
    boolean rule68Attempts(Plan plan) {
        return plan.getAttempts() < 19;
    }

    /** PLAN_69: amount < 2500. */
    boolean rule69Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_70: ratePercent > 13.63. */
    boolean rule70RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("13.63")) > 0;
    }

    /** PLAN_71: term > 36. */
    boolean rule71Term(Plan plan) {
        return plan.getTerm() > 36;
    }

    /** PLAN_72: limitAmount > 25000. */
    boolean rule72LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_73: score > 19. */
    boolean rule73Score(Plan plan) {
        return plan.getScore() > 19;
    }

    /** PLAN_74: feeAmount < 1000. */
    boolean rule74FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_75: priority < 25. */
    boolean rule75Priority(Plan plan) {
        return plan.getPriority() < 25;
    }

    /** PLAN_76: attempts < 10. */
    boolean rule76Attempts(Plan plan) {
        return plan.getAttempts() < 10;
    }

    /** PLAN_77: amount > 2500. */
    boolean rule77Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_78: ratePercent < 28.97. */
    boolean rule78RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("28.97")) < 0;
    }

    /** PLAN_79: term >= 34. */
    boolean rule79Term(Plan plan) {
        return plan.getTerm() >= 34;
    }

    /** PLAN_80: limitAmount > 10000. */
    boolean rule80LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_81: score > 4. */
    boolean rule81Score(Plan plan) {
        return plan.getScore() > 4;
    }

    /** PLAN_82: feeAmount >= 500. */
    boolean rule82FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_83: priority < 12. */
    boolean rule83Priority(Plan plan) {
        return plan.getPriority() < 12;
    }

    /** PLAN_84: attempts >= 2. */
    boolean rule84Attempts(Plan plan) {
        return plan.getAttempts() >= 2;
    }

    /** PLAN_85: amount >= 1000. */
    boolean rule85Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_86: ratePercent < 20.44. */
    boolean rule86RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("20.44")) < 0;
    }

    /** PLAN_87: term < 26. */
    boolean rule87Term(Plan plan) {
        return plan.getTerm() < 26;
    }

    /** PLAN_88: limitAmount >= 500. */
    boolean rule88LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_89: score >= 20. */
    boolean rule89Score(Plan plan) {
        return plan.getScore() >= 20;
    }

    /** PLAN_90: feeAmount < 10000. */
    boolean rule90FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_91: priority > 20. */
    boolean rule91Priority(Plan plan) {
        return plan.getPriority() > 20;
    }

    /** PLAN_92: attempts >= 10. */
    boolean rule92Attempts(Plan plan) {
        return plan.getAttempts() >= 10;
    }

    /** PLAN_93: amount > 1000. */
    boolean rule93Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_94: ratePercent >= 24.18. */
    boolean rule94RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("24.18")) >= 0;
    }

    /** PLAN_95: term < 18. */
    boolean rule95Term(Plan plan) {
        return plan.getTerm() < 18;
    }

    /** PLAN_96: limitAmount > 5000. */
    boolean rule96LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_97: score >= 30. */
    boolean rule97Score(Plan plan) {
        return plan.getScore() >= 30;
    }

    /** PLAN_98: feeAmount >= 250. */
    boolean rule98FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
