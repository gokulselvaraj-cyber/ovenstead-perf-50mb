package com.ovenstead.collections.store2.service;

import com.ovenstead.collections.store2.domain.Plan;
import com.ovenstead.collections.store2.repository.PlanRepository;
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
        if (rule1Priority(plan)) {
            problems.add("PLAN_01");
        }
        if (rule2Amount(plan)) {
            problems.add("PLAN_02");
        }
        if (rule3RatePercent(plan)) {
            problems.add("PLAN_03");
        }
        if (rule4Score(plan)) {
            problems.add("PLAN_04");
        }
        if (rule5FeeAmount(plan)) {
            problems.add("PLAN_05");
        }
        if (rule6LimitAmount(plan)) {
            problems.add("PLAN_06");
        }
        if (rule7Term(plan)) {
            problems.add("PLAN_07");
        }
        if (rule8Attempts(plan)) {
            problems.add("PLAN_08");
        }
        if (rule9Priority(plan)) {
            problems.add("PLAN_09");
        }
        if (rule10Amount(plan)) {
            problems.add("PLAN_10");
        }
        if (rule11RatePercent(plan)) {
            problems.add("PLAN_11");
        }
        if (rule12Score(plan)) {
            problems.add("PLAN_12");
        }
        if (rule13FeeAmount(plan)) {
            problems.add("PLAN_13");
        }
        if (rule14LimitAmount(plan)) {
            problems.add("PLAN_14");
        }
        if (rule15Term(plan)) {
            problems.add("PLAN_15");
        }
        if (rule16Attempts(plan)) {
            problems.add("PLAN_16");
        }
        if (rule17Priority(plan)) {
            problems.add("PLAN_17");
        }
        if (rule18Amount(plan)) {
            problems.add("PLAN_18");
        }
        if (rule19RatePercent(plan)) {
            problems.add("PLAN_19");
        }
        if (rule20Score(plan)) {
            problems.add("PLAN_20");
        }
        if (rule21FeeAmount(plan)) {
            problems.add("PLAN_21");
        }
        if (rule22LimitAmount(plan)) {
            problems.add("PLAN_22");
        }
        if (rule23Term(plan)) {
            problems.add("PLAN_23");
        }
        if (rule24Attempts(plan)) {
            problems.add("PLAN_24");
        }
        if (rule25Priority(plan)) {
            problems.add("PLAN_25");
        }
        if (rule26Amount(plan)) {
            problems.add("PLAN_26");
        }
        if (rule27RatePercent(plan)) {
            problems.add("PLAN_27");
        }
        if (rule28Score(plan)) {
            problems.add("PLAN_28");
        }
        if (rule29FeeAmount(plan)) {
            problems.add("PLAN_29");
        }
        if (rule30LimitAmount(plan)) {
            problems.add("PLAN_30");
        }
        if (rule31Term(plan)) {
            problems.add("PLAN_31");
        }
        if (rule32Attempts(plan)) {
            problems.add("PLAN_32");
        }
        if (rule33Priority(plan)) {
            problems.add("PLAN_33");
        }
        if (rule34Amount(plan)) {
            problems.add("PLAN_34");
        }
        if (rule35RatePercent(plan)) {
            problems.add("PLAN_35");
        }
        if (rule36Score(plan)) {
            problems.add("PLAN_36");
        }
        if (rule37FeeAmount(plan)) {
            problems.add("PLAN_37");
        }
        if (rule38LimitAmount(plan)) {
            problems.add("PLAN_38");
        }
        if (rule39Term(plan)) {
            problems.add("PLAN_39");
        }
        if (rule40Attempts(plan)) {
            problems.add("PLAN_40");
        }
        if (rule41Priority(plan)) {
            problems.add("PLAN_41");
        }
        if (rule42Amount(plan)) {
            problems.add("PLAN_42");
        }
        if (rule43RatePercent(plan)) {
            problems.add("PLAN_43");
        }
        if (rule44Score(plan)) {
            problems.add("PLAN_44");
        }
        if (rule45FeeAmount(plan)) {
            problems.add("PLAN_45");
        }
        if (rule46LimitAmount(plan)) {
            problems.add("PLAN_46");
        }
        if (rule47Term(plan)) {
            problems.add("PLAN_47");
        }
        if (rule48Attempts(plan)) {
            problems.add("PLAN_48");
        }
        if (rule49Priority(plan)) {
            problems.add("PLAN_49");
        }
        if (rule50Amount(plan)) {
            problems.add("PLAN_50");
        }
        if (rule51RatePercent(plan)) {
            problems.add("PLAN_51");
        }
        if (rule52Score(plan)) {
            problems.add("PLAN_52");
        }
        if (rule53FeeAmount(plan)) {
            problems.add("PLAN_53");
        }
        if (rule54LimitAmount(plan)) {
            problems.add("PLAN_54");
        }
        if (rule55Term(plan)) {
            problems.add("PLAN_55");
        }
        if (rule56Attempts(plan)) {
            problems.add("PLAN_56");
        }
        if (rule57Priority(plan)) {
            problems.add("PLAN_57");
        }
        if (rule58Amount(plan)) {
            problems.add("PLAN_58");
        }
        if (rule59RatePercent(plan)) {
            problems.add("PLAN_59");
        }
        if (rule60Score(plan)) {
            problems.add("PLAN_60");
        }
        if (rule61FeeAmount(plan)) {
            problems.add("PLAN_61");
        }
        if (rule62LimitAmount(plan)) {
            problems.add("PLAN_62");
        }
        if (rule63Term(plan)) {
            problems.add("PLAN_63");
        }
        if (rule64Attempts(plan)) {
            problems.add("PLAN_64");
        }
        if (rule65Priority(plan)) {
            problems.add("PLAN_65");
        }
        if (rule66Amount(plan)) {
            problems.add("PLAN_66");
        }
        if (rule67RatePercent(plan)) {
            problems.add("PLAN_67");
        }
        if (rule68Score(plan)) {
            problems.add("PLAN_68");
        }
        if (rule69FeeAmount(plan)) {
            problems.add("PLAN_69");
        }
        if (rule70LimitAmount(plan)) {
            problems.add("PLAN_70");
        }
        if (rule71Term(plan)) {
            problems.add("PLAN_71");
        }
        if (rule72Attempts(plan)) {
            problems.add("PLAN_72");
        }
        if (rule73Priority(plan)) {
            problems.add("PLAN_73");
        }
        if (rule74Amount(plan)) {
            problems.add("PLAN_74");
        }
        if (rule75RatePercent(plan)) {
            problems.add("PLAN_75");
        }
        if (rule76Score(plan)) {
            problems.add("PLAN_76");
        }
        if (rule77FeeAmount(plan)) {
            problems.add("PLAN_77");
        }
        if (rule78LimitAmount(plan)) {
            problems.add("PLAN_78");
        }
        if (rule79Term(plan)) {
            problems.add("PLAN_79");
        }
        if (rule80Attempts(plan)) {
            problems.add("PLAN_80");
        }
        if (rule81Priority(plan)) {
            problems.add("PLAN_81");
        }
        if (rule82Amount(plan)) {
            problems.add("PLAN_82");
        }
        if (rule83RatePercent(plan)) {
            problems.add("PLAN_83");
        }
        if (rule84Score(plan)) {
            problems.add("PLAN_84");
        }
        if (rule85FeeAmount(plan)) {
            problems.add("PLAN_85");
        }
        if (rule86LimitAmount(plan)) {
            problems.add("PLAN_86");
        }
        if (rule87Term(plan)) {
            problems.add("PLAN_87");
        }
        if (rule88Attempts(plan)) {
            problems.add("PLAN_88");
        }
        if (rule89Priority(plan)) {
            problems.add("PLAN_89");
        }
        if (rule90Amount(plan)) {
            problems.add("PLAN_90");
        }
        if (rule91RatePercent(plan)) {
            problems.add("PLAN_91");
        }
        if (rule92Score(plan)) {
            problems.add("PLAN_92");
        }
        if (rule93FeeAmount(plan)) {
            problems.add("PLAN_93");
        }
        if (rule94LimitAmount(plan)) {
            problems.add("PLAN_94");
        }
        if (rule95Term(plan)) {
            problems.add("PLAN_95");
        }
        if (rule96Attempts(plan)) {
            problems.add("PLAN_96");
        }
        if (rule97Priority(plan)) {
            problems.add("PLAN_97");
        }
        return problems;
    }

    /** PLAN_01: priority >= 37. */
    boolean rule1Priority(Plan plan) {
        return plan.getPriority() >= 37;
    }

    /** PLAN_02: amount < 2500. */
    boolean rule2Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_03: ratePercent > 25.16. */
    boolean rule3RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("25.16")) > 0;
    }

    /** PLAN_04: score < 38. */
    boolean rule4Score(Plan plan) {
        return plan.getScore() < 38;
    }

    /** PLAN_05: feeAmount >= 10000. */
    boolean rule5FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_06: limitAmount >= 1000. */
    boolean rule6LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_07: term >= 18. */
    boolean rule7Term(Plan plan) {
        return plan.getTerm() >= 18;
    }

    /** PLAN_08: attempts > 28. */
    boolean rule8Attempts(Plan plan) {
        return plan.getAttempts() > 28;
    }

    /** PLAN_09: priority > 18. */
    boolean rule9Priority(Plan plan) {
        return plan.getPriority() > 18;
    }

    /** PLAN_10: amount < 10000. */
    boolean rule10Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_11: ratePercent < 2.13. */
    boolean rule11RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("2.13")) < 0;
    }

    /** PLAN_12: score < 39. */
    boolean rule12Score(Plan plan) {
        return plan.getScore() < 39;
    }

    /** PLAN_13: feeAmount >= 5000. */
    boolean rule13FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_14: limitAmount < 5000. */
    boolean rule14LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_15: term > 14. */
    boolean rule15Term(Plan plan) {
        return plan.getTerm() > 14;
    }

    /** PLAN_16: attempts < 23. */
    boolean rule16Attempts(Plan plan) {
        return plan.getAttempts() < 23;
    }

    /** PLAN_17: priority >= 15. */
    boolean rule17Priority(Plan plan) {
        return plan.getPriority() >= 15;
    }

    /** PLAN_18: amount < 25000. */
    boolean rule18Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLAN_19: ratePercent >= 24.33. */
    boolean rule19RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("24.33")) >= 0;
    }

    /** PLAN_20: score < 20. */
    boolean rule20Score(Plan plan) {
        return plan.getScore() < 20;
    }

    /** PLAN_21: feeAmount >= 25000. */
    boolean rule21FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_22: limitAmount > 5000. */
    boolean rule22LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_23: term >= 29. */
    boolean rule23Term(Plan plan) {
        return plan.getTerm() >= 29;
    }

    /** PLAN_24: attempts >= 3. */
    boolean rule24Attempts(Plan plan) {
        return plan.getAttempts() >= 3;
    }

    /** PLAN_25: priority < 15. */
    boolean rule25Priority(Plan plan) {
        return plan.getPriority() < 15;
    }

    /** PLAN_26: amount < 5000. */
    boolean rule26Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_27: ratePercent > 14.68. */
    boolean rule27RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("14.68")) > 0;
    }

    /** PLAN_28: score > 17. */
    boolean rule28Score(Plan plan) {
        return plan.getScore() > 17;
    }

    /** PLAN_29: feeAmount >= 250. */
    boolean rule29FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_30: limitAmount >= 25000. */
    boolean rule30LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_31: term >= 15. */
    boolean rule31Term(Plan plan) {
        return plan.getTerm() >= 15;
    }

    /** PLAN_32: attempts > 24. */
    boolean rule32Attempts(Plan plan) {
        return plan.getAttempts() > 24;
    }

    /** PLAN_33: priority >= 6. */
    boolean rule33Priority(Plan plan) {
        return plan.getPriority() >= 6;
    }

    /** PLAN_34: amount >= 1000. */
    boolean rule34Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_35: ratePercent > 23.52. */
    boolean rule35RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("23.52")) > 0;
    }

    /** PLAN_36: score > 40. */
    boolean rule36Score(Plan plan) {
        return plan.getScore() > 40;
    }

    /** PLAN_37: feeAmount < 10000. */
    boolean rule37FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_38: limitAmount < 25000. */
    boolean rule38LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLAN_39: term > 14. */
    boolean rule39Term(Plan plan) {
        return plan.getTerm() > 14;
    }

    /** PLAN_40: attempts < 25. */
    boolean rule40Attempts(Plan plan) {
        return plan.getAttempts() < 25;
    }

    /** PLAN_41: priority > 17. */
    boolean rule41Priority(Plan plan) {
        return plan.getPriority() > 17;
    }

    /** PLAN_42: amount >= 2500. */
    boolean rule42Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLAN_43: ratePercent < 7.77. */
    boolean rule43RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("7.77")) < 0;
    }

    /** PLAN_44: score < 24. */
    boolean rule44Score(Plan plan) {
        return plan.getScore() < 24;
    }

    /** PLAN_45: feeAmount < 5000. */
    boolean rule45FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_46: limitAmount >= 25000. */
    boolean rule46LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_47: term >= 33. */
    boolean rule47Term(Plan plan) {
        return plan.getTerm() >= 33;
    }

    /** PLAN_48: attempts > 34. */
    boolean rule48Attempts(Plan plan) {
        return plan.getAttempts() > 34;
    }

    /** PLAN_49: priority >= 11. */
    boolean rule49Priority(Plan plan) {
        return plan.getPriority() >= 11;
    }

    /** PLAN_50: amount >= 25000. */
    boolean rule50Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_51: ratePercent < 15.56. */
    boolean rule51RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("15.56")) < 0;
    }

    /** PLAN_52: score > 34. */
    boolean rule52Score(Plan plan) {
        return plan.getScore() > 34;
    }

    /** PLAN_53: feeAmount >= 250. */
    boolean rule53FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_54: limitAmount > 500. */
    boolean rule54LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLAN_55: term > 10. */
    boolean rule55Term(Plan plan) {
        return plan.getTerm() > 10;
    }

    /** PLAN_56: attempts >= 10. */
    boolean rule56Attempts(Plan plan) {
        return plan.getAttempts() >= 10;
    }

    /** PLAN_57: priority < 17. */
    boolean rule57Priority(Plan plan) {
        return plan.getPriority() < 17;
    }

    /** PLAN_58: amount > 10000. */
    boolean rule58Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_59: ratePercent >= 17.83. */
    boolean rule59RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("17.83")) >= 0;
    }

    /** PLAN_60: score >= 40. */
    boolean rule60Score(Plan plan) {
        return plan.getScore() >= 40;
    }

    /** PLAN_61: feeAmount > 250. */
    boolean rule61FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_62: limitAmount < 10000. */
    boolean rule62LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_63: term >= 13. */
    boolean rule63Term(Plan plan) {
        return plan.getTerm() >= 13;
    }

    /** PLAN_64: attempts >= 35. */
    boolean rule64Attempts(Plan plan) {
        return plan.getAttempts() >= 35;
    }

    /** PLAN_65: priority < 7. */
    boolean rule65Priority(Plan plan) {
        return plan.getPriority() < 7;
    }

    /** PLAN_66: amount < 25000. */
    boolean rule66Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLAN_67: ratePercent >= 24.43. */
    boolean rule67RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("24.43")) >= 0;
    }

    /** PLAN_68: score >= 25. */
    boolean rule68Score(Plan plan) {
        return plan.getScore() >= 25;
    }

    /** PLAN_69: feeAmount >= 25000. */
    boolean rule69FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_70: limitAmount > 25000. */
    boolean rule70LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_71: term > 40. */
    boolean rule71Term(Plan plan) {
        return plan.getTerm() > 40;
    }

    /** PLAN_72: attempts >= 10. */
    boolean rule72Attempts(Plan plan) {
        return plan.getAttempts() >= 10;
    }

    /** PLAN_73: priority < 32. */
    boolean rule73Priority(Plan plan) {
        return plan.getPriority() < 32;
    }

    /** PLAN_74: amount < 1000. */
    boolean rule74Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_75: ratePercent > 1.76. */
    boolean rule75RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("1.76")) > 0;
    }

    /** PLAN_76: score > 21. */
    boolean rule76Score(Plan plan) {
        return plan.getScore() > 21;
    }

    /** PLAN_77: feeAmount > 2500. */
    boolean rule77FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_78: limitAmount > 25000. */
    boolean rule78LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_79: term < 35. */
    boolean rule79Term(Plan plan) {
        return plan.getTerm() < 35;
    }

    /** PLAN_80: attempts >= 23. */
    boolean rule80Attempts(Plan plan) {
        return plan.getAttempts() >= 23;
    }

    /** PLAN_81: priority >= 33. */
    boolean rule81Priority(Plan plan) {
        return plan.getPriority() >= 33;
    }

    /** PLAN_82: amount < 10000. */
    boolean rule82Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_83: ratePercent < 12.12. */
    boolean rule83RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("12.12")) < 0;
    }

    /** PLAN_84: score >= 21. */
    boolean rule84Score(Plan plan) {
        return plan.getScore() >= 21;
    }

    /** PLAN_85: feeAmount < 2500. */
    boolean rule85FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_86: limitAmount < 10000. */
    boolean rule86LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_87: term >= 18. */
    boolean rule87Term(Plan plan) {
        return plan.getTerm() >= 18;
    }

    /** PLAN_88: attempts < 30. */
    boolean rule88Attempts(Plan plan) {
        return plan.getAttempts() < 30;
    }

    /** PLAN_89: priority > 36. */
    boolean rule89Priority(Plan plan) {
        return plan.getPriority() > 36;
    }

    /** PLAN_90: amount > 1000. */
    boolean rule90Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_91: ratePercent >= 12.43. */
    boolean rule91RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("12.43")) >= 0;
    }

    /** PLAN_92: score > 4. */
    boolean rule92Score(Plan plan) {
        return plan.getScore() > 4;
    }

    /** PLAN_93: feeAmount > 500. */
    boolean rule93FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLAN_94: limitAmount < 5000. */
    boolean rule94LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_95: term > 4. */
    boolean rule95Term(Plan plan) {
        return plan.getTerm() > 4;
    }

    /** PLAN_96: attempts >= 16. */
    boolean rule96Attempts(Plan plan) {
        return plan.getAttempts() >= 16;
    }

    /** PLAN_97: priority > 9. */
    boolean rule97Priority(Plan plan) {
        return plan.getPriority() > 9;
    }
}
