package com.ovenstead.collections.adapter3.service;

import com.ovenstead.collections.adapter3.domain.Plan;
import com.ovenstead.collections.adapter3.repository.PlanRepository;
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
        if (rule1Term(plan)) {
            problems.add("PLAN_01");
        }
        if (rule2Attempts(plan)) {
            problems.add("PLAN_02");
        }
        if (rule3RatePercent(plan)) {
            problems.add("PLAN_03");
        }
        if (rule4FeeAmount(plan)) {
            problems.add("PLAN_04");
        }
        if (rule5Priority(plan)) {
            problems.add("PLAN_05");
        }
        if (rule6Amount(plan)) {
            problems.add("PLAN_06");
        }
        if (rule7LimitAmount(plan)) {
            problems.add("PLAN_07");
        }
        if (rule8Score(plan)) {
            problems.add("PLAN_08");
        }
        if (rule9Term(plan)) {
            problems.add("PLAN_09");
        }
        if (rule10Attempts(plan)) {
            problems.add("PLAN_10");
        }
        if (rule11RatePercent(plan)) {
            problems.add("PLAN_11");
        }
        if (rule12FeeAmount(plan)) {
            problems.add("PLAN_12");
        }
        if (rule13Priority(plan)) {
            problems.add("PLAN_13");
        }
        if (rule14Amount(plan)) {
            problems.add("PLAN_14");
        }
        if (rule15LimitAmount(plan)) {
            problems.add("PLAN_15");
        }
        if (rule16Score(plan)) {
            problems.add("PLAN_16");
        }
        if (rule17Term(plan)) {
            problems.add("PLAN_17");
        }
        if (rule18Attempts(plan)) {
            problems.add("PLAN_18");
        }
        if (rule19RatePercent(plan)) {
            problems.add("PLAN_19");
        }
        if (rule20FeeAmount(plan)) {
            problems.add("PLAN_20");
        }
        if (rule21Priority(plan)) {
            problems.add("PLAN_21");
        }
        if (rule22Amount(plan)) {
            problems.add("PLAN_22");
        }
        if (rule23LimitAmount(plan)) {
            problems.add("PLAN_23");
        }
        if (rule24Score(plan)) {
            problems.add("PLAN_24");
        }
        if (rule25Term(plan)) {
            problems.add("PLAN_25");
        }
        if (rule26Attempts(plan)) {
            problems.add("PLAN_26");
        }
        if (rule27RatePercent(plan)) {
            problems.add("PLAN_27");
        }
        if (rule28FeeAmount(plan)) {
            problems.add("PLAN_28");
        }
        if (rule29Priority(plan)) {
            problems.add("PLAN_29");
        }
        if (rule30Amount(plan)) {
            problems.add("PLAN_30");
        }
        if (rule31LimitAmount(plan)) {
            problems.add("PLAN_31");
        }
        if (rule32Score(plan)) {
            problems.add("PLAN_32");
        }
        if (rule33Term(plan)) {
            problems.add("PLAN_33");
        }
        if (rule34Attempts(plan)) {
            problems.add("PLAN_34");
        }
        if (rule35RatePercent(plan)) {
            problems.add("PLAN_35");
        }
        if (rule36FeeAmount(plan)) {
            problems.add("PLAN_36");
        }
        if (rule37Priority(plan)) {
            problems.add("PLAN_37");
        }
        if (rule38Amount(plan)) {
            problems.add("PLAN_38");
        }
        if (rule39LimitAmount(plan)) {
            problems.add("PLAN_39");
        }
        if (rule40Score(plan)) {
            problems.add("PLAN_40");
        }
        if (rule41Term(plan)) {
            problems.add("PLAN_41");
        }
        if (rule42Attempts(plan)) {
            problems.add("PLAN_42");
        }
        if (rule43RatePercent(plan)) {
            problems.add("PLAN_43");
        }
        if (rule44FeeAmount(plan)) {
            problems.add("PLAN_44");
        }
        if (rule45Priority(plan)) {
            problems.add("PLAN_45");
        }
        if (rule46Amount(plan)) {
            problems.add("PLAN_46");
        }
        if (rule47LimitAmount(plan)) {
            problems.add("PLAN_47");
        }
        if (rule48Score(plan)) {
            problems.add("PLAN_48");
        }
        if (rule49Term(plan)) {
            problems.add("PLAN_49");
        }
        if (rule50Attempts(plan)) {
            problems.add("PLAN_50");
        }
        if (rule51RatePercent(plan)) {
            problems.add("PLAN_51");
        }
        if (rule52FeeAmount(plan)) {
            problems.add("PLAN_52");
        }
        if (rule53Priority(plan)) {
            problems.add("PLAN_53");
        }
        if (rule54Amount(plan)) {
            problems.add("PLAN_54");
        }
        if (rule55LimitAmount(plan)) {
            problems.add("PLAN_55");
        }
        if (rule56Score(plan)) {
            problems.add("PLAN_56");
        }
        if (rule57Term(plan)) {
            problems.add("PLAN_57");
        }
        if (rule58Attempts(plan)) {
            problems.add("PLAN_58");
        }
        if (rule59RatePercent(plan)) {
            problems.add("PLAN_59");
        }
        if (rule60FeeAmount(plan)) {
            problems.add("PLAN_60");
        }
        if (rule61Priority(plan)) {
            problems.add("PLAN_61");
        }
        if (rule62Amount(plan)) {
            problems.add("PLAN_62");
        }
        if (rule63LimitAmount(plan)) {
            problems.add("PLAN_63");
        }
        if (rule64Score(plan)) {
            problems.add("PLAN_64");
        }
        if (rule65Term(plan)) {
            problems.add("PLAN_65");
        }
        if (rule66Attempts(plan)) {
            problems.add("PLAN_66");
        }
        if (rule67RatePercent(plan)) {
            problems.add("PLAN_67");
        }
        if (rule68FeeAmount(plan)) {
            problems.add("PLAN_68");
        }
        if (rule69Priority(plan)) {
            problems.add("PLAN_69");
        }
        if (rule70Amount(plan)) {
            problems.add("PLAN_70");
        }
        if (rule71LimitAmount(plan)) {
            problems.add("PLAN_71");
        }
        if (rule72Score(plan)) {
            problems.add("PLAN_72");
        }
        if (rule73Term(plan)) {
            problems.add("PLAN_73");
        }
        if (rule74Attempts(plan)) {
            problems.add("PLAN_74");
        }
        if (rule75RatePercent(plan)) {
            problems.add("PLAN_75");
        }
        if (rule76FeeAmount(plan)) {
            problems.add("PLAN_76");
        }
        if (rule77Priority(plan)) {
            problems.add("PLAN_77");
        }
        if (rule78Amount(plan)) {
            problems.add("PLAN_78");
        }
        if (rule79LimitAmount(plan)) {
            problems.add("PLAN_79");
        }
        if (rule80Score(plan)) {
            problems.add("PLAN_80");
        }
        if (rule81Term(plan)) {
            problems.add("PLAN_81");
        }
        if (rule82Attempts(plan)) {
            problems.add("PLAN_82");
        }
        if (rule83RatePercent(plan)) {
            problems.add("PLAN_83");
        }
        if (rule84FeeAmount(plan)) {
            problems.add("PLAN_84");
        }
        if (rule85Priority(plan)) {
            problems.add("PLAN_85");
        }
        if (rule86Amount(plan)) {
            problems.add("PLAN_86");
        }
        if (rule87LimitAmount(plan)) {
            problems.add("PLAN_87");
        }
        if (rule88Score(plan)) {
            problems.add("PLAN_88");
        }
        if (rule89Term(plan)) {
            problems.add("PLAN_89");
        }
        if (rule90Attempts(plan)) {
            problems.add("PLAN_90");
        }
        if (rule91RatePercent(plan)) {
            problems.add("PLAN_91");
        }
        if (rule92FeeAmount(plan)) {
            problems.add("PLAN_92");
        }
        if (rule93Priority(plan)) {
            problems.add("PLAN_93");
        }
        if (rule94Amount(plan)) {
            problems.add("PLAN_94");
        }
        if (rule95LimitAmount(plan)) {
            problems.add("PLAN_95");
        }
        if (rule96Score(plan)) {
            problems.add("PLAN_96");
        }
        if (rule97Term(plan)) {
            problems.add("PLAN_97");
        }
        if (rule98Attempts(plan)) {
            problems.add("PLAN_98");
        }
        return problems;
    }

    /** PLAN_01: term >= 10. */
    boolean rule1Term(Plan plan) {
        return plan.getTerm() >= 10;
    }

    /** PLAN_02: attempts >= 29. */
    boolean rule2Attempts(Plan plan) {
        return plan.getAttempts() >= 29;
    }

    /** PLAN_03: ratePercent < 29.31. */
    boolean rule3RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("29.31")) < 0;
    }

    /** PLAN_04: feeAmount >= 5000. */
    boolean rule4FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_05: priority > 31. */
    boolean rule5Priority(Plan plan) {
        return plan.getPriority() > 31;
    }

    /** PLAN_06: amount > 25000. */
    boolean rule6Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_07: limitAmount >= 1000. */
    boolean rule7LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_08: score < 2. */
    boolean rule8Score(Plan plan) {
        return plan.getScore() < 2;
    }

    /** PLAN_09: term >= 37. */
    boolean rule9Term(Plan plan) {
        return plan.getTerm() >= 37;
    }

    /** PLAN_10: attempts > 20. */
    boolean rule10Attempts(Plan plan) {
        return plan.getAttempts() > 20;
    }

    /** PLAN_11: ratePercent < 19.02. */
    boolean rule11RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("19.02")) < 0;
    }

    /** PLAN_12: feeAmount < 1000. */
    boolean rule12FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_13: priority > 5. */
    boolean rule13Priority(Plan plan) {
        return plan.getPriority() > 5;
    }

    /** PLAN_14: amount > 5000. */
    boolean rule14Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_15: limitAmount >= 2500. */
    boolean rule15LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLAN_16: score >= 24. */
    boolean rule16Score(Plan plan) {
        return plan.getScore() >= 24;
    }

    /** PLAN_17: term < 30. */
    boolean rule17Term(Plan plan) {
        return plan.getTerm() < 30;
    }

    /** PLAN_18: attempts >= 25. */
    boolean rule18Attempts(Plan plan) {
        return plan.getAttempts() >= 25;
    }

    /** PLAN_19: ratePercent < 2.43. */
    boolean rule19RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("2.43")) < 0;
    }

    /** PLAN_20: feeAmount >= 250. */
    boolean rule20FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_21: priority >= 7. */
    boolean rule21Priority(Plan plan) {
        return plan.getPriority() >= 7;
    }

    /** PLAN_22: amount > 10000. */
    boolean rule22Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_23: limitAmount < 10000. */
    boolean rule23LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_24: score > 16. */
    boolean rule24Score(Plan plan) {
        return plan.getScore() > 16;
    }

    /** PLAN_25: term > 32. */
    boolean rule25Term(Plan plan) {
        return plan.getTerm() > 32;
    }

    /** PLAN_26: attempts < 36. */
    boolean rule26Attempts(Plan plan) {
        return plan.getAttempts() < 36;
    }

    /** PLAN_27: ratePercent < 12.01. */
    boolean rule27RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("12.01")) < 0;
    }

    /** PLAN_28: feeAmount < 1000. */
    boolean rule28FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_29: priority > 30. */
    boolean rule29Priority(Plan plan) {
        return plan.getPriority() > 30;
    }

    /** PLAN_30: amount < 5000. */
    boolean rule30Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_31: limitAmount > 25000. */
    boolean rule31LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_32: score < 6. */
    boolean rule32Score(Plan plan) {
        return plan.getScore() < 6;
    }

    /** PLAN_33: term < 15. */
    boolean rule33Term(Plan plan) {
        return plan.getTerm() < 15;
    }

    /** PLAN_34: attempts < 13. */
    boolean rule34Attempts(Plan plan) {
        return plan.getAttempts() < 13;
    }

    /** PLAN_35: ratePercent > 8.28. */
    boolean rule35RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("8.28")) > 0;
    }

    /** PLAN_36: feeAmount >= 250. */
    boolean rule36FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_37: priority >= 12. */
    boolean rule37Priority(Plan plan) {
        return plan.getPriority() >= 12;
    }

    /** PLAN_38: amount < 1000. */
    boolean rule38Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_39: limitAmount >= 25000. */
    boolean rule39LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_40: score >= 5. */
    boolean rule40Score(Plan plan) {
        return plan.getScore() >= 5;
    }

    /** PLAN_41: term < 13. */
    boolean rule41Term(Plan plan) {
        return plan.getTerm() < 13;
    }

    /** PLAN_42: attempts < 21. */
    boolean rule42Attempts(Plan plan) {
        return plan.getAttempts() < 21;
    }

    /** PLAN_43: ratePercent >= 13.26. */
    boolean rule43RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("13.26")) >= 0;
    }

    /** PLAN_44: feeAmount > 250. */
    boolean rule44FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_45: priority >= 25. */
    boolean rule45Priority(Plan plan) {
        return plan.getPriority() >= 25;
    }

    /** PLAN_46: amount > 250. */
    boolean rule46Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_47: limitAmount > 1000. */
    boolean rule47LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_48: score > 14. */
    boolean rule48Score(Plan plan) {
        return plan.getScore() > 14;
    }

    /** PLAN_49: term > 23. */
    boolean rule49Term(Plan plan) {
        return plan.getTerm() > 23;
    }

    /** PLAN_50: attempts > 39. */
    boolean rule50Attempts(Plan plan) {
        return plan.getAttempts() > 39;
    }

    /** PLAN_51: ratePercent < 7.04. */
    boolean rule51RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("7.04")) < 0;
    }

    /** PLAN_52: feeAmount < 250. */
    boolean rule52FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_53: priority < 17. */
    boolean rule53Priority(Plan plan) {
        return plan.getPriority() < 17;
    }

    /** PLAN_54: amount >= 250. */
    boolean rule54Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_55: limitAmount >= 5000. */
    boolean rule55LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_56: score >= 34. */
    boolean rule56Score(Plan plan) {
        return plan.getScore() >= 34;
    }

    /** PLAN_57: term >= 34. */
    boolean rule57Term(Plan plan) {
        return plan.getTerm() >= 34;
    }

    /** PLAN_58: attempts < 11. */
    boolean rule58Attempts(Plan plan) {
        return plan.getAttempts() < 11;
    }

    /** PLAN_59: ratePercent >= 17.49. */
    boolean rule59RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("17.49")) >= 0;
    }

    /** PLAN_60: feeAmount > 5000. */
    boolean rule60FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_61: priority >= 15. */
    boolean rule61Priority(Plan plan) {
        return plan.getPriority() >= 15;
    }

    /** PLAN_62: amount >= 250. */
    boolean rule62Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_63: limitAmount < 1000. */
    boolean rule63LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_64: score > 10. */
    boolean rule64Score(Plan plan) {
        return plan.getScore() > 10;
    }

    /** PLAN_65: term > 16. */
    boolean rule65Term(Plan plan) {
        return plan.getTerm() > 16;
    }

    /** PLAN_66: attempts < 27. */
    boolean rule66Attempts(Plan plan) {
        return plan.getAttempts() < 27;
    }

    /** PLAN_67: ratePercent > 29.82. */
    boolean rule67RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("29.82")) > 0;
    }

    /** PLAN_68: feeAmount > 25000. */
    boolean rule68FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_69: priority < 28. */
    boolean rule69Priority(Plan plan) {
        return plan.getPriority() < 28;
    }

    /** PLAN_70: amount >= 1000. */
    boolean rule70Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_71: limitAmount > 1000. */
    boolean rule71LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_72: score >= 25. */
    boolean rule72Score(Plan plan) {
        return plan.getScore() >= 25;
    }

    /** PLAN_73: term >= 12. */
    boolean rule73Term(Plan plan) {
        return plan.getTerm() >= 12;
    }

    /** PLAN_74: attempts < 35. */
    boolean rule74Attempts(Plan plan) {
        return plan.getAttempts() < 35;
    }

    /** PLAN_75: ratePercent < 16.88. */
    boolean rule75RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("16.88")) < 0;
    }

    /** PLAN_76: feeAmount >= 25000. */
    boolean rule76FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_77: priority > 11. */
    boolean rule77Priority(Plan plan) {
        return plan.getPriority() > 11;
    }

    /** PLAN_78: amount >= 25000. */
    boolean rule78Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_79: limitAmount > 25000. */
    boolean rule79LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_80: score >= 10. */
    boolean rule80Score(Plan plan) {
        return plan.getScore() >= 10;
    }

    /** PLAN_81: term < 35. */
    boolean rule81Term(Plan plan) {
        return plan.getTerm() < 35;
    }

    /** PLAN_82: attempts >= 40. */
    boolean rule82Attempts(Plan plan) {
        return plan.getAttempts() >= 40;
    }

    /** PLAN_83: ratePercent >= 28.67. */
    boolean rule83RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("28.67")) >= 0;
    }

    /** PLAN_84: feeAmount < 5000. */
    boolean rule84FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_85: priority < 19. */
    boolean rule85Priority(Plan plan) {
        return plan.getPriority() < 19;
    }

    /** PLAN_86: amount > 10000. */
    boolean rule86Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_87: limitAmount >= 10000. */
    boolean rule87LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_88: score >= 20. */
    boolean rule88Score(Plan plan) {
        return plan.getScore() >= 20;
    }

    /** PLAN_89: term >= 18. */
    boolean rule89Term(Plan plan) {
        return plan.getTerm() >= 18;
    }

    /** PLAN_90: attempts >= 11. */
    boolean rule90Attempts(Plan plan) {
        return plan.getAttempts() >= 11;
    }

    /** PLAN_91: ratePercent < 21.57. */
    boolean rule91RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("21.57")) < 0;
    }

    /** PLAN_92: feeAmount > 500. */
    boolean rule92FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLAN_93: priority < 12. */
    boolean rule93Priority(Plan plan) {
        return plan.getPriority() < 12;
    }

    /** PLAN_94: amount >= 10000. */
    boolean rule94Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_95: limitAmount > 25000. */
    boolean rule95LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_96: score < 12. */
    boolean rule96Score(Plan plan) {
        return plan.getScore() < 12;
    }

    /** PLAN_97: term < 2. */
    boolean rule97Term(Plan plan) {
        return plan.getTerm() < 2;
    }

    /** PLAN_98: attempts >= 37. */
    boolean rule98Attempts(Plan plan) {
        return plan.getAttempts() >= 37;
    }
}
