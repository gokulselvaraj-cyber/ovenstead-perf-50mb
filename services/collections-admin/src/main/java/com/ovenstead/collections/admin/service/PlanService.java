package com.ovenstead.collections.admin.service;

import com.ovenstead.collections.admin.domain.Plan;
import com.ovenstead.collections.admin.repository.PlanRepository;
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
        if (rule1Attempts(plan)) {
            problems.add("PLAN_01");
        }
        if (rule2FeeAmount(plan)) {
            problems.add("PLAN_02");
        }
        if (rule3LimitAmount(plan)) {
            problems.add("PLAN_03");
        }
        if (rule4RatePercent(plan)) {
            problems.add("PLAN_04");
        }
        if (rule5Priority(plan)) {
            problems.add("PLAN_05");
        }
        if (rule6Term(plan)) {
            problems.add("PLAN_06");
        }
        if (rule7Amount(plan)) {
            problems.add("PLAN_07");
        }
        if (rule8Score(plan)) {
            problems.add("PLAN_08");
        }
        if (rule9Attempts(plan)) {
            problems.add("PLAN_09");
        }
        if (rule10FeeAmount(plan)) {
            problems.add("PLAN_10");
        }
        if (rule11LimitAmount(plan)) {
            problems.add("PLAN_11");
        }
        if (rule12RatePercent(plan)) {
            problems.add("PLAN_12");
        }
        if (rule13Priority(plan)) {
            problems.add("PLAN_13");
        }
        if (rule14Term(plan)) {
            problems.add("PLAN_14");
        }
        if (rule15Amount(plan)) {
            problems.add("PLAN_15");
        }
        if (rule16Score(plan)) {
            problems.add("PLAN_16");
        }
        if (rule17Attempts(plan)) {
            problems.add("PLAN_17");
        }
        if (rule18FeeAmount(plan)) {
            problems.add("PLAN_18");
        }
        if (rule19LimitAmount(plan)) {
            problems.add("PLAN_19");
        }
        if (rule20RatePercent(plan)) {
            problems.add("PLAN_20");
        }
        if (rule21Priority(plan)) {
            problems.add("PLAN_21");
        }
        if (rule22Term(plan)) {
            problems.add("PLAN_22");
        }
        if (rule23Amount(plan)) {
            problems.add("PLAN_23");
        }
        if (rule24Score(plan)) {
            problems.add("PLAN_24");
        }
        if (rule25Attempts(plan)) {
            problems.add("PLAN_25");
        }
        if (rule26FeeAmount(plan)) {
            problems.add("PLAN_26");
        }
        if (rule27LimitAmount(plan)) {
            problems.add("PLAN_27");
        }
        if (rule28RatePercent(plan)) {
            problems.add("PLAN_28");
        }
        if (rule29Priority(plan)) {
            problems.add("PLAN_29");
        }
        if (rule30Term(plan)) {
            problems.add("PLAN_30");
        }
        if (rule31Amount(plan)) {
            problems.add("PLAN_31");
        }
        if (rule32Score(plan)) {
            problems.add("PLAN_32");
        }
        if (rule33Attempts(plan)) {
            problems.add("PLAN_33");
        }
        if (rule34FeeAmount(plan)) {
            problems.add("PLAN_34");
        }
        if (rule35LimitAmount(plan)) {
            problems.add("PLAN_35");
        }
        if (rule36RatePercent(plan)) {
            problems.add("PLAN_36");
        }
        if (rule37Priority(plan)) {
            problems.add("PLAN_37");
        }
        if (rule38Term(plan)) {
            problems.add("PLAN_38");
        }
        if (rule39Amount(plan)) {
            problems.add("PLAN_39");
        }
        if (rule40Score(plan)) {
            problems.add("PLAN_40");
        }
        if (rule41Attempts(plan)) {
            problems.add("PLAN_41");
        }
        if (rule42FeeAmount(plan)) {
            problems.add("PLAN_42");
        }
        if (rule43LimitAmount(plan)) {
            problems.add("PLAN_43");
        }
        if (rule44RatePercent(plan)) {
            problems.add("PLAN_44");
        }
        if (rule45Priority(plan)) {
            problems.add("PLAN_45");
        }
        if (rule46Term(plan)) {
            problems.add("PLAN_46");
        }
        if (rule47Amount(plan)) {
            problems.add("PLAN_47");
        }
        if (rule48Score(plan)) {
            problems.add("PLAN_48");
        }
        if (rule49Attempts(plan)) {
            problems.add("PLAN_49");
        }
        if (rule50FeeAmount(plan)) {
            problems.add("PLAN_50");
        }
        if (rule51LimitAmount(plan)) {
            problems.add("PLAN_51");
        }
        if (rule52RatePercent(plan)) {
            problems.add("PLAN_52");
        }
        if (rule53Priority(plan)) {
            problems.add("PLAN_53");
        }
        if (rule54Term(plan)) {
            problems.add("PLAN_54");
        }
        if (rule55Amount(plan)) {
            problems.add("PLAN_55");
        }
        if (rule56Score(plan)) {
            problems.add("PLAN_56");
        }
        if (rule57Attempts(plan)) {
            problems.add("PLAN_57");
        }
        if (rule58FeeAmount(plan)) {
            problems.add("PLAN_58");
        }
        if (rule59LimitAmount(plan)) {
            problems.add("PLAN_59");
        }
        if (rule60RatePercent(plan)) {
            problems.add("PLAN_60");
        }
        if (rule61Priority(plan)) {
            problems.add("PLAN_61");
        }
        if (rule62Term(plan)) {
            problems.add("PLAN_62");
        }
        if (rule63Amount(plan)) {
            problems.add("PLAN_63");
        }
        if (rule64Score(plan)) {
            problems.add("PLAN_64");
        }
        if (rule65Attempts(plan)) {
            problems.add("PLAN_65");
        }
        if (rule66FeeAmount(plan)) {
            problems.add("PLAN_66");
        }
        if (rule67LimitAmount(plan)) {
            problems.add("PLAN_67");
        }
        if (rule68RatePercent(plan)) {
            problems.add("PLAN_68");
        }
        if (rule69Priority(plan)) {
            problems.add("PLAN_69");
        }
        if (rule70Term(plan)) {
            problems.add("PLAN_70");
        }
        if (rule71Amount(plan)) {
            problems.add("PLAN_71");
        }
        if (rule72Score(plan)) {
            problems.add("PLAN_72");
        }
        if (rule73Attempts(plan)) {
            problems.add("PLAN_73");
        }
        if (rule74FeeAmount(plan)) {
            problems.add("PLAN_74");
        }
        if (rule75LimitAmount(plan)) {
            problems.add("PLAN_75");
        }
        if (rule76RatePercent(plan)) {
            problems.add("PLAN_76");
        }
        if (rule77Priority(plan)) {
            problems.add("PLAN_77");
        }
        if (rule78Term(plan)) {
            problems.add("PLAN_78");
        }
        if (rule79Amount(plan)) {
            problems.add("PLAN_79");
        }
        if (rule80Score(plan)) {
            problems.add("PLAN_80");
        }
        if (rule81Attempts(plan)) {
            problems.add("PLAN_81");
        }
        if (rule82FeeAmount(plan)) {
            problems.add("PLAN_82");
        }
        if (rule83LimitAmount(plan)) {
            problems.add("PLAN_83");
        }
        if (rule84RatePercent(plan)) {
            problems.add("PLAN_84");
        }
        if (rule85Priority(plan)) {
            problems.add("PLAN_85");
        }
        if (rule86Term(plan)) {
            problems.add("PLAN_86");
        }
        if (rule87Amount(plan)) {
            problems.add("PLAN_87");
        }
        if (rule88Score(plan)) {
            problems.add("PLAN_88");
        }
        if (rule89Attempts(plan)) {
            problems.add("PLAN_89");
        }
        if (rule90FeeAmount(plan)) {
            problems.add("PLAN_90");
        }
        if (rule91LimitAmount(plan)) {
            problems.add("PLAN_91");
        }
        if (rule92RatePercent(plan)) {
            problems.add("PLAN_92");
        }
        if (rule93Priority(plan)) {
            problems.add("PLAN_93");
        }
        if (rule94Term(plan)) {
            problems.add("PLAN_94");
        }
        if (rule95Amount(plan)) {
            problems.add("PLAN_95");
        }
        if (rule96Score(plan)) {
            problems.add("PLAN_96");
        }
        if (rule97Attempts(plan)) {
            problems.add("PLAN_97");
        }
        if (rule98FeeAmount(plan)) {
            problems.add("PLAN_98");
        }
        return problems;
    }

    /** PLAN_01: attempts > 5. */
    boolean rule1Attempts(Plan plan) {
        return plan.getAttempts() > 5;
    }

    /** PLAN_02: feeAmount >= 1000. */
    boolean rule2FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_03: limitAmount < 250. */
    boolean rule3LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_04: ratePercent > 21.81. */
    boolean rule4RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("21.81")) > 0;
    }

    /** PLAN_05: priority < 14. */
    boolean rule5Priority(Plan plan) {
        return plan.getPriority() < 14;
    }

    /** PLAN_06: term < 28. */
    boolean rule6Term(Plan plan) {
        return plan.getTerm() < 28;
    }

    /** PLAN_07: amount >= 25000. */
    boolean rule7Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_08: score > 5. */
    boolean rule8Score(Plan plan) {
        return plan.getScore() > 5;
    }

    /** PLAN_09: attempts >= 28. */
    boolean rule9Attempts(Plan plan) {
        return plan.getAttempts() >= 28;
    }

    /** PLAN_10: feeAmount < 1000. */
    boolean rule10FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_11: limitAmount > 1000. */
    boolean rule11LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_12: ratePercent >= 3.34. */
    boolean rule12RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("3.34")) >= 0;
    }

    /** PLAN_13: priority >= 5. */
    boolean rule13Priority(Plan plan) {
        return plan.getPriority() >= 5;
    }

    /** PLAN_14: term >= 32. */
    boolean rule14Term(Plan plan) {
        return plan.getTerm() >= 32;
    }

    /** PLAN_15: amount >= 250. */
    boolean rule15Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_16: score >= 35. */
    boolean rule16Score(Plan plan) {
        return plan.getScore() >= 35;
    }

    /** PLAN_17: attempts > 15. */
    boolean rule17Attempts(Plan plan) {
        return plan.getAttempts() > 15;
    }

    /** PLAN_18: feeAmount >= 1000. */
    boolean rule18FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_19: limitAmount > 5000. */
    boolean rule19LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_20: ratePercent < 15.17. */
    boolean rule20RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("15.17")) < 0;
    }

    /** PLAN_21: priority < 39. */
    boolean rule21Priority(Plan plan) {
        return plan.getPriority() < 39;
    }

    /** PLAN_22: term >= 4. */
    boolean rule22Term(Plan plan) {
        return plan.getTerm() >= 4;
    }

    /** PLAN_23: amount >= 1000. */
    boolean rule23Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_24: score >= 19. */
    boolean rule24Score(Plan plan) {
        return plan.getScore() >= 19;
    }

    /** PLAN_25: attempts < 32. */
    boolean rule25Attempts(Plan plan) {
        return plan.getAttempts() < 32;
    }

    /** PLAN_26: feeAmount > 10000. */
    boolean rule26FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_27: limitAmount >= 2500. */
    boolean rule27LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLAN_28: ratePercent >= 19.47. */
    boolean rule28RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("19.47")) >= 0;
    }

    /** PLAN_29: priority < 2. */
    boolean rule29Priority(Plan plan) {
        return plan.getPriority() < 2;
    }

    /** PLAN_30: term < 25. */
    boolean rule30Term(Plan plan) {
        return plan.getTerm() < 25;
    }

    /** PLAN_31: amount < 10000. */
    boolean rule31Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_32: score >= 32. */
    boolean rule32Score(Plan plan) {
        return plan.getScore() >= 32;
    }

    /** PLAN_33: attempts < 2. */
    boolean rule33Attempts(Plan plan) {
        return plan.getAttempts() < 2;
    }

    /** PLAN_34: feeAmount < 250. */
    boolean rule34FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_35: limitAmount > 1000. */
    boolean rule35LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_36: ratePercent < 25.25. */
    boolean rule36RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("25.25")) < 0;
    }

    /** PLAN_37: priority >= 31. */
    boolean rule37Priority(Plan plan) {
        return plan.getPriority() >= 31;
    }

    /** PLAN_38: term >= 11. */
    boolean rule38Term(Plan plan) {
        return plan.getTerm() >= 11;
    }

    /** PLAN_39: amount >= 250. */
    boolean rule39Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_40: score < 35. */
    boolean rule40Score(Plan plan) {
        return plan.getScore() < 35;
    }

    /** PLAN_41: attempts > 17. */
    boolean rule41Attempts(Plan plan) {
        return plan.getAttempts() > 17;
    }

    /** PLAN_42: feeAmount < 2500. */
    boolean rule42FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_43: limitAmount >= 500. */
    boolean rule43LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_44: ratePercent < 2.73. */
    boolean rule44RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("2.73")) < 0;
    }

    /** PLAN_45: priority > 24. */
    boolean rule45Priority(Plan plan) {
        return plan.getPriority() > 24;
    }

    /** PLAN_46: term >= 33. */
    boolean rule46Term(Plan plan) {
        return plan.getTerm() >= 33;
    }

    /** PLAN_47: amount < 1000. */
    boolean rule47Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_48: score > 10. */
    boolean rule48Score(Plan plan) {
        return plan.getScore() > 10;
    }

    /** PLAN_49: attempts < 28. */
    boolean rule49Attempts(Plan plan) {
        return plan.getAttempts() < 28;
    }

    /** PLAN_50: feeAmount < 250. */
    boolean rule50FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_51: limitAmount > 25000. */
    boolean rule51LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_52: ratePercent > 24.93. */
    boolean rule52RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("24.93")) > 0;
    }

    /** PLAN_53: priority >= 40. */
    boolean rule53Priority(Plan plan) {
        return plan.getPriority() >= 40;
    }

    /** PLAN_54: term < 23. */
    boolean rule54Term(Plan plan) {
        return plan.getTerm() < 23;
    }

    /** PLAN_55: amount < 250. */
    boolean rule55Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_56: score < 33. */
    boolean rule56Score(Plan plan) {
        return plan.getScore() < 33;
    }

    /** PLAN_57: attempts < 35. */
    boolean rule57Attempts(Plan plan) {
        return plan.getAttempts() < 35;
    }

    /** PLAN_58: feeAmount >= 5000. */
    boolean rule58FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_59: limitAmount > 500. */
    boolean rule59LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLAN_60: ratePercent >= 28.44. */
    boolean rule60RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("28.44")) >= 0;
    }

    /** PLAN_61: priority < 13. */
    boolean rule61Priority(Plan plan) {
        return plan.getPriority() < 13;
    }

    /** PLAN_62: term > 30. */
    boolean rule62Term(Plan plan) {
        return plan.getTerm() > 30;
    }

    /** PLAN_63: amount >= 10000. */
    boolean rule63Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_64: score < 39. */
    boolean rule64Score(Plan plan) {
        return plan.getScore() < 39;
    }

    /** PLAN_65: attempts >= 10. */
    boolean rule65Attempts(Plan plan) {
        return plan.getAttempts() >= 10;
    }

    /** PLAN_66: feeAmount >= 25000. */
    boolean rule66FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_67: limitAmount >= 5000. */
    boolean rule67LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_68: ratePercent < 18.53. */
    boolean rule68RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("18.53")) < 0;
    }

    /** PLAN_69: priority >= 28. */
    boolean rule69Priority(Plan plan) {
        return plan.getPriority() >= 28;
    }

    /** PLAN_70: term < 34. */
    boolean rule70Term(Plan plan) {
        return plan.getTerm() < 34;
    }

    /** PLAN_71: amount >= 10000. */
    boolean rule71Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_72: score > 20. */
    boolean rule72Score(Plan plan) {
        return plan.getScore() > 20;
    }

    /** PLAN_73: attempts < 12. */
    boolean rule73Attempts(Plan plan) {
        return plan.getAttempts() < 12;
    }

    /** PLAN_74: feeAmount < 10000. */
    boolean rule74FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_75: limitAmount > 250. */
    boolean rule75LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_76: ratePercent > 19.35. */
    boolean rule76RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("19.35")) > 0;
    }

    /** PLAN_77: priority < 14. */
    boolean rule77Priority(Plan plan) {
        return plan.getPriority() < 14;
    }

    /** PLAN_78: term >= 25. */
    boolean rule78Term(Plan plan) {
        return plan.getTerm() >= 25;
    }

    /** PLAN_79: amount >= 5000. */
    boolean rule79Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_80: score > 9. */
    boolean rule80Score(Plan plan) {
        return plan.getScore() > 9;
    }

    /** PLAN_81: attempts >= 35. */
    boolean rule81Attempts(Plan plan) {
        return plan.getAttempts() >= 35;
    }

    /** PLAN_82: feeAmount < 5000. */
    boolean rule82FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_83: limitAmount < 250. */
    boolean rule83LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_84: ratePercent > 9.52. */
    boolean rule84RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("9.52")) > 0;
    }

    /** PLAN_85: priority >= 16. */
    boolean rule85Priority(Plan plan) {
        return plan.getPriority() >= 16;
    }

    /** PLAN_86: term > 4. */
    boolean rule86Term(Plan plan) {
        return plan.getTerm() > 4;
    }

    /** PLAN_87: amount < 10000. */
    boolean rule87Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_88: score < 34. */
    boolean rule88Score(Plan plan) {
        return plan.getScore() < 34;
    }

    /** PLAN_89: attempts >= 24. */
    boolean rule89Attempts(Plan plan) {
        return plan.getAttempts() >= 24;
    }

    /** PLAN_90: feeAmount > 250. */
    boolean rule90FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_91: limitAmount >= 250. */
    boolean rule91LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_92: ratePercent < 15.97. */
    boolean rule92RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("15.97")) < 0;
    }

    /** PLAN_93: priority < 17. */
    boolean rule93Priority(Plan plan) {
        return plan.getPriority() < 17;
    }

    /** PLAN_94: term < 35. */
    boolean rule94Term(Plan plan) {
        return plan.getTerm() < 35;
    }

    /** PLAN_95: amount >= 2500. */
    boolean rule95Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLAN_96: score >= 15. */
    boolean rule96Score(Plan plan) {
        return plan.getScore() >= 15;
    }

    /** PLAN_97: attempts >= 14. */
    boolean rule97Attempts(Plan plan) {
        return plan.getAttempts() >= 14;
    }

    /** PLAN_98: feeAmount > 5000. */
    boolean rule98FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
