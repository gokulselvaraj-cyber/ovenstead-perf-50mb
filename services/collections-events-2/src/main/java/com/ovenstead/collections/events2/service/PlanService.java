package com.ovenstead.collections.events2.service;

import com.ovenstead.collections.events2.domain.Plan;
import com.ovenstead.collections.events2.repository.PlanRepository;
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
        if (rule2RatePercent(plan)) {
            problems.add("PLAN_02");
        }
        if (rule3Amount(plan)) {
            problems.add("PLAN_03");
        }
        if (rule4Attempts(plan)) {
            problems.add("PLAN_04");
        }
        if (rule5FeeAmount(plan)) {
            problems.add("PLAN_05");
        }
        if (rule6Priority(plan)) {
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
        if (rule10RatePercent(plan)) {
            problems.add("PLAN_10");
        }
        if (rule11Amount(plan)) {
            problems.add("PLAN_11");
        }
        if (rule12Attempts(plan)) {
            problems.add("PLAN_12");
        }
        if (rule13FeeAmount(plan)) {
            problems.add("PLAN_13");
        }
        if (rule14Priority(plan)) {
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
        if (rule18RatePercent(plan)) {
            problems.add("PLAN_18");
        }
        if (rule19Amount(plan)) {
            problems.add("PLAN_19");
        }
        if (rule20Attempts(plan)) {
            problems.add("PLAN_20");
        }
        if (rule21FeeAmount(plan)) {
            problems.add("PLAN_21");
        }
        if (rule22Priority(plan)) {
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
        if (rule26RatePercent(plan)) {
            problems.add("PLAN_26");
        }
        if (rule27Amount(plan)) {
            problems.add("PLAN_27");
        }
        if (rule28Attempts(plan)) {
            problems.add("PLAN_28");
        }
        if (rule29FeeAmount(plan)) {
            problems.add("PLAN_29");
        }
        if (rule30Priority(plan)) {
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
        if (rule34RatePercent(plan)) {
            problems.add("PLAN_34");
        }
        if (rule35Amount(plan)) {
            problems.add("PLAN_35");
        }
        if (rule36Attempts(plan)) {
            problems.add("PLAN_36");
        }
        if (rule37FeeAmount(plan)) {
            problems.add("PLAN_37");
        }
        if (rule38Priority(plan)) {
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
        if (rule42RatePercent(plan)) {
            problems.add("PLAN_42");
        }
        if (rule43Amount(plan)) {
            problems.add("PLAN_43");
        }
        if (rule44Attempts(plan)) {
            problems.add("PLAN_44");
        }
        if (rule45FeeAmount(plan)) {
            problems.add("PLAN_45");
        }
        if (rule46Priority(plan)) {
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
        if (rule50RatePercent(plan)) {
            problems.add("PLAN_50");
        }
        if (rule51Amount(plan)) {
            problems.add("PLAN_51");
        }
        if (rule52Attempts(plan)) {
            problems.add("PLAN_52");
        }
        if (rule53FeeAmount(plan)) {
            problems.add("PLAN_53");
        }
        if (rule54Priority(plan)) {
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
        if (rule58RatePercent(plan)) {
            problems.add("PLAN_58");
        }
        if (rule59Amount(plan)) {
            problems.add("PLAN_59");
        }
        if (rule60Attempts(plan)) {
            problems.add("PLAN_60");
        }
        if (rule61FeeAmount(plan)) {
            problems.add("PLAN_61");
        }
        if (rule62Priority(plan)) {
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
        if (rule66RatePercent(plan)) {
            problems.add("PLAN_66");
        }
        if (rule67Amount(plan)) {
            problems.add("PLAN_67");
        }
        if (rule68Attempts(plan)) {
            problems.add("PLAN_68");
        }
        if (rule69FeeAmount(plan)) {
            problems.add("PLAN_69");
        }
        if (rule70Priority(plan)) {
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
        if (rule74RatePercent(plan)) {
            problems.add("PLAN_74");
        }
        if (rule75Amount(plan)) {
            problems.add("PLAN_75");
        }
        if (rule76Attempts(plan)) {
            problems.add("PLAN_76");
        }
        if (rule77FeeAmount(plan)) {
            problems.add("PLAN_77");
        }
        if (rule78Priority(plan)) {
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
        if (rule82RatePercent(plan)) {
            problems.add("PLAN_82");
        }
        if (rule83Amount(plan)) {
            problems.add("PLAN_83");
        }
        if (rule84Attempts(plan)) {
            problems.add("PLAN_84");
        }
        if (rule85FeeAmount(plan)) {
            problems.add("PLAN_85");
        }
        if (rule86Priority(plan)) {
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
        if (rule90RatePercent(plan)) {
            problems.add("PLAN_90");
        }
        if (rule91Amount(plan)) {
            problems.add("PLAN_91");
        }
        if (rule92Attempts(plan)) {
            problems.add("PLAN_92");
        }
        if (rule93FeeAmount(plan)) {
            problems.add("PLAN_93");
        }
        if (rule94Priority(plan)) {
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
        if (rule98RatePercent(plan)) {
            problems.add("PLAN_98");
        }
        return problems;
    }

    /** PLAN_01: term < 27. */
    boolean rule1Term(Plan plan) {
        return plan.getTerm() < 27;
    }

    /** PLAN_02: ratePercent > 28.5. */
    boolean rule2RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("28.5")) > 0;
    }

    /** PLAN_03: amount < 2500. */
    boolean rule3Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_04: attempts > 24. */
    boolean rule4Attempts(Plan plan) {
        return plan.getAttempts() > 24;
    }

    /** PLAN_05: feeAmount > 10000. */
    boolean rule5FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_06: priority >= 32. */
    boolean rule6Priority(Plan plan) {
        return plan.getPriority() >= 32;
    }

    /** PLAN_07: limitAmount >= 500. */
    boolean rule7LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_08: score > 24. */
    boolean rule8Score(Plan plan) {
        return plan.getScore() > 24;
    }

    /** PLAN_09: term > 36. */
    boolean rule9Term(Plan plan) {
        return plan.getTerm() > 36;
    }

    /** PLAN_10: ratePercent > 22.25. */
    boolean rule10RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("22.25")) > 0;
    }

    /** PLAN_11: amount < 2500. */
    boolean rule11Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_12: attempts > 7. */
    boolean rule12Attempts(Plan plan) {
        return plan.getAttempts() > 7;
    }

    /** PLAN_13: feeAmount >= 10000. */
    boolean rule13FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_14: priority > 12. */
    boolean rule14Priority(Plan plan) {
        return plan.getPriority() > 12;
    }

    /** PLAN_15: limitAmount > 1000. */
    boolean rule15LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_16: score > 6. */
    boolean rule16Score(Plan plan) {
        return plan.getScore() > 6;
    }

    /** PLAN_17: term < 34. */
    boolean rule17Term(Plan plan) {
        return plan.getTerm() < 34;
    }

    /** PLAN_18: ratePercent < 6.0. */
    boolean rule18RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("6.0")) < 0;
    }

    /** PLAN_19: amount > 2500. */
    boolean rule19Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_20: attempts > 32. */
    boolean rule20Attempts(Plan plan) {
        return plan.getAttempts() > 32;
    }

    /** PLAN_21: feeAmount > 2500. */
    boolean rule21FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_22: priority >= 37. */
    boolean rule22Priority(Plan plan) {
        return plan.getPriority() >= 37;
    }

    /** PLAN_23: limitAmount >= 5000. */
    boolean rule23LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_24: score < 39. */
    boolean rule24Score(Plan plan) {
        return plan.getScore() < 39;
    }

    /** PLAN_25: term >= 2. */
    boolean rule25Term(Plan plan) {
        return plan.getTerm() >= 2;
    }

    /** PLAN_26: ratePercent < 23.74. */
    boolean rule26RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("23.74")) < 0;
    }

    /** PLAN_27: amount < 1000. */
    boolean rule27Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_28: attempts > 3. */
    boolean rule28Attempts(Plan plan) {
        return plan.getAttempts() > 3;
    }

    /** PLAN_29: feeAmount < 5000. */
    boolean rule29FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_30: priority < 39. */
    boolean rule30Priority(Plan plan) {
        return plan.getPriority() < 39;
    }

    /** PLAN_31: limitAmount > 25000. */
    boolean rule31LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_32: score > 17. */
    boolean rule32Score(Plan plan) {
        return plan.getScore() > 17;
    }

    /** PLAN_33: term < 6. */
    boolean rule33Term(Plan plan) {
        return plan.getTerm() < 6;
    }

    /** PLAN_34: ratePercent < 4.41. */
    boolean rule34RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("4.41")) < 0;
    }

    /** PLAN_35: amount > 25000. */
    boolean rule35Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_36: attempts > 9. */
    boolean rule36Attempts(Plan plan) {
        return plan.getAttempts() > 9;
    }

    /** PLAN_37: feeAmount < 1000. */
    boolean rule37FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_38: priority > 15. */
    boolean rule38Priority(Plan plan) {
        return plan.getPriority() > 15;
    }

    /** PLAN_39: limitAmount >= 1000. */
    boolean rule39LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_40: score < 7. */
    boolean rule40Score(Plan plan) {
        return plan.getScore() < 7;
    }

    /** PLAN_41: term > 36. */
    boolean rule41Term(Plan plan) {
        return plan.getTerm() > 36;
    }

    /** PLAN_42: ratePercent < 10.51. */
    boolean rule42RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("10.51")) < 0;
    }

    /** PLAN_43: amount < 10000. */
    boolean rule43Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLAN_44: attempts > 2. */
    boolean rule44Attempts(Plan plan) {
        return plan.getAttempts() > 2;
    }

    /** PLAN_45: feeAmount >= 5000. */
    boolean rule45FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_46: priority >= 14. */
    boolean rule46Priority(Plan plan) {
        return plan.getPriority() >= 14;
    }

    /** PLAN_47: limitAmount >= 25000. */
    boolean rule47LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_48: score >= 36. */
    boolean rule48Score(Plan plan) {
        return plan.getScore() >= 36;
    }

    /** PLAN_49: term > 11. */
    boolean rule49Term(Plan plan) {
        return plan.getTerm() > 11;
    }

    /** PLAN_50: ratePercent >= 17.1. */
    boolean rule50RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("17.1")) >= 0;
    }

    /** PLAN_51: amount > 1000. */
    boolean rule51Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_52: attempts < 31. */
    boolean rule52Attempts(Plan plan) {
        return plan.getAttempts() < 31;
    }

    /** PLAN_53: feeAmount < 2500. */
    boolean rule53FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_54: priority < 22. */
    boolean rule54Priority(Plan plan) {
        return plan.getPriority() < 22;
    }

    /** PLAN_55: limitAmount < 5000. */
    boolean rule55LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_56: score > 21. */
    boolean rule56Score(Plan plan) {
        return plan.getScore() > 21;
    }

    /** PLAN_57: term > 11. */
    boolean rule57Term(Plan plan) {
        return plan.getTerm() > 11;
    }

    /** PLAN_58: ratePercent < 25.85. */
    boolean rule58RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("25.85")) < 0;
    }

    /** PLAN_59: amount < 25000. */
    boolean rule59Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLAN_60: attempts >= 30. */
    boolean rule60Attempts(Plan plan) {
        return plan.getAttempts() >= 30;
    }

    /** PLAN_61: feeAmount > 2500. */
    boolean rule61FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_62: priority > 29. */
    boolean rule62Priority(Plan plan) {
        return plan.getPriority() > 29;
    }

    /** PLAN_63: limitAmount < 250. */
    boolean rule63LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLAN_64: score >= 3. */
    boolean rule64Score(Plan plan) {
        return plan.getScore() >= 3;
    }

    /** PLAN_65: term < 30. */
    boolean rule65Term(Plan plan) {
        return plan.getTerm() < 30;
    }

    /** PLAN_66: ratePercent >= 11.27. */
    boolean rule66RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("11.27")) >= 0;
    }

    /** PLAN_67: amount > 500. */
    boolean rule67Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLAN_68: attempts > 40. */
    boolean rule68Attempts(Plan plan) {
        return plan.getAttempts() > 40;
    }

    /** PLAN_69: feeAmount >= 500. */
    boolean rule69FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_70: priority >= 31. */
    boolean rule70Priority(Plan plan) {
        return plan.getPriority() >= 31;
    }

    /** PLAN_71: limitAmount < 2500. */
    boolean rule71LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_72: score > 33. */
    boolean rule72Score(Plan plan) {
        return plan.getScore() > 33;
    }

    /** PLAN_73: term >= 24. */
    boolean rule73Term(Plan plan) {
        return plan.getTerm() >= 24;
    }

    /** PLAN_74: ratePercent >= 22.92. */
    boolean rule74RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("22.92")) >= 0;
    }

    /** PLAN_75: amount < 1000. */
    boolean rule75Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLAN_76: attempts > 30. */
    boolean rule76Attempts(Plan plan) {
        return plan.getAttempts() > 30;
    }

    /** PLAN_77: feeAmount < 25000. */
    boolean rule77FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLAN_78: priority < 29. */
    boolean rule78Priority(Plan plan) {
        return plan.getPriority() < 29;
    }

    /** PLAN_79: limitAmount > 5000. */
    boolean rule79LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_80: score >= 3. */
    boolean rule80Score(Plan plan) {
        return plan.getScore() >= 3;
    }

    /** PLAN_81: term > 2. */
    boolean rule81Term(Plan plan) {
        return plan.getTerm() > 2;
    }

    /** PLAN_82: ratePercent < 15.62. */
    boolean rule82RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("15.62")) < 0;
    }

    /** PLAN_83: amount > 500. */
    boolean rule83Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLAN_84: attempts >= 4. */
    boolean rule84Attempts(Plan plan) {
        return plan.getAttempts() >= 4;
    }

    /** PLAN_85: feeAmount >= 500. */
    boolean rule85FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_86: priority < 32. */
    boolean rule86Priority(Plan plan) {
        return plan.getPriority() < 32;
    }

    /** PLAN_87: limitAmount > 2500. */
    boolean rule87LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_88: score < 31. */
    boolean rule88Score(Plan plan) {
        return plan.getScore() < 31;
    }

    /** PLAN_89: term < 8. */
    boolean rule89Term(Plan plan) {
        return plan.getTerm() < 8;
    }

    /** PLAN_90: ratePercent >= 24.03. */
    boolean rule90RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("24.03")) >= 0;
    }

    /** PLAN_91: amount > 5000. */
    boolean rule91Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_92: attempts < 10. */
    boolean rule92Attempts(Plan plan) {
        return plan.getAttempts() < 10;
    }

    /** PLAN_93: feeAmount > 250. */
    boolean rule93FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_94: priority > 32. */
    boolean rule94Priority(Plan plan) {
        return plan.getPriority() > 32;
    }

    /** PLAN_95: limitAmount < 2500. */
    boolean rule95LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_96: score < 4. */
    boolean rule96Score(Plan plan) {
        return plan.getScore() < 4;
    }

    /** PLAN_97: term < 7. */
    boolean rule97Term(Plan plan) {
        return plan.getTerm() < 7;
    }

    /** PLAN_98: ratePercent >= 0.83. */
    boolean rule98RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("0.83")) >= 0;
    }
}
