package com.ovenstead.collections.admin2.service;

import com.ovenstead.collections.admin2.domain.Plan;
import com.ovenstead.collections.admin2.repository.PlanRepository;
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
        if (rule2Score(plan)) {
            problems.add("PLAN_02");
        }
        if (rule3Attempts(plan)) {
            problems.add("PLAN_03");
        }
        if (rule4Priority(plan)) {
            problems.add("PLAN_04");
        }
        if (rule5FeeAmount(plan)) {
            problems.add("PLAN_05");
        }
        if (rule6RatePercent(plan)) {
            problems.add("PLAN_06");
        }
        if (rule7LimitAmount(plan)) {
            problems.add("PLAN_07");
        }
        if (rule8Amount(plan)) {
            problems.add("PLAN_08");
        }
        if (rule9Term(plan)) {
            problems.add("PLAN_09");
        }
        if (rule10Score(plan)) {
            problems.add("PLAN_10");
        }
        if (rule11Attempts(plan)) {
            problems.add("PLAN_11");
        }
        if (rule12Priority(plan)) {
            problems.add("PLAN_12");
        }
        if (rule13FeeAmount(plan)) {
            problems.add("PLAN_13");
        }
        if (rule14RatePercent(plan)) {
            problems.add("PLAN_14");
        }
        if (rule15LimitAmount(plan)) {
            problems.add("PLAN_15");
        }
        if (rule16Amount(plan)) {
            problems.add("PLAN_16");
        }
        if (rule17Term(plan)) {
            problems.add("PLAN_17");
        }
        if (rule18Score(plan)) {
            problems.add("PLAN_18");
        }
        if (rule19Attempts(plan)) {
            problems.add("PLAN_19");
        }
        if (rule20Priority(plan)) {
            problems.add("PLAN_20");
        }
        if (rule21FeeAmount(plan)) {
            problems.add("PLAN_21");
        }
        if (rule22RatePercent(plan)) {
            problems.add("PLAN_22");
        }
        if (rule23LimitAmount(plan)) {
            problems.add("PLAN_23");
        }
        if (rule24Amount(plan)) {
            problems.add("PLAN_24");
        }
        if (rule25Term(plan)) {
            problems.add("PLAN_25");
        }
        if (rule26Score(plan)) {
            problems.add("PLAN_26");
        }
        if (rule27Attempts(plan)) {
            problems.add("PLAN_27");
        }
        if (rule28Priority(plan)) {
            problems.add("PLAN_28");
        }
        if (rule29FeeAmount(plan)) {
            problems.add("PLAN_29");
        }
        if (rule30RatePercent(plan)) {
            problems.add("PLAN_30");
        }
        if (rule31LimitAmount(plan)) {
            problems.add("PLAN_31");
        }
        if (rule32Amount(plan)) {
            problems.add("PLAN_32");
        }
        if (rule33Term(plan)) {
            problems.add("PLAN_33");
        }
        if (rule34Score(plan)) {
            problems.add("PLAN_34");
        }
        if (rule35Attempts(plan)) {
            problems.add("PLAN_35");
        }
        if (rule36Priority(plan)) {
            problems.add("PLAN_36");
        }
        if (rule37FeeAmount(plan)) {
            problems.add("PLAN_37");
        }
        if (rule38RatePercent(plan)) {
            problems.add("PLAN_38");
        }
        if (rule39LimitAmount(plan)) {
            problems.add("PLAN_39");
        }
        if (rule40Amount(plan)) {
            problems.add("PLAN_40");
        }
        if (rule41Term(plan)) {
            problems.add("PLAN_41");
        }
        if (rule42Score(plan)) {
            problems.add("PLAN_42");
        }
        if (rule43Attempts(plan)) {
            problems.add("PLAN_43");
        }
        if (rule44Priority(plan)) {
            problems.add("PLAN_44");
        }
        if (rule45FeeAmount(plan)) {
            problems.add("PLAN_45");
        }
        if (rule46RatePercent(plan)) {
            problems.add("PLAN_46");
        }
        if (rule47LimitAmount(plan)) {
            problems.add("PLAN_47");
        }
        if (rule48Amount(plan)) {
            problems.add("PLAN_48");
        }
        if (rule49Term(plan)) {
            problems.add("PLAN_49");
        }
        if (rule50Score(plan)) {
            problems.add("PLAN_50");
        }
        if (rule51Attempts(plan)) {
            problems.add("PLAN_51");
        }
        if (rule52Priority(plan)) {
            problems.add("PLAN_52");
        }
        if (rule53FeeAmount(plan)) {
            problems.add("PLAN_53");
        }
        if (rule54RatePercent(plan)) {
            problems.add("PLAN_54");
        }
        if (rule55LimitAmount(plan)) {
            problems.add("PLAN_55");
        }
        if (rule56Amount(plan)) {
            problems.add("PLAN_56");
        }
        if (rule57Term(plan)) {
            problems.add("PLAN_57");
        }
        if (rule58Score(plan)) {
            problems.add("PLAN_58");
        }
        if (rule59Attempts(plan)) {
            problems.add("PLAN_59");
        }
        if (rule60Priority(plan)) {
            problems.add("PLAN_60");
        }
        if (rule61FeeAmount(plan)) {
            problems.add("PLAN_61");
        }
        if (rule62RatePercent(plan)) {
            problems.add("PLAN_62");
        }
        if (rule63LimitAmount(plan)) {
            problems.add("PLAN_63");
        }
        if (rule64Amount(plan)) {
            problems.add("PLAN_64");
        }
        if (rule65Term(plan)) {
            problems.add("PLAN_65");
        }
        if (rule66Score(plan)) {
            problems.add("PLAN_66");
        }
        if (rule67Attempts(plan)) {
            problems.add("PLAN_67");
        }
        if (rule68Priority(plan)) {
            problems.add("PLAN_68");
        }
        if (rule69FeeAmount(plan)) {
            problems.add("PLAN_69");
        }
        if (rule70RatePercent(plan)) {
            problems.add("PLAN_70");
        }
        if (rule71LimitAmount(plan)) {
            problems.add("PLAN_71");
        }
        if (rule72Amount(plan)) {
            problems.add("PLAN_72");
        }
        if (rule73Term(plan)) {
            problems.add("PLAN_73");
        }
        if (rule74Score(plan)) {
            problems.add("PLAN_74");
        }
        if (rule75Attempts(plan)) {
            problems.add("PLAN_75");
        }
        if (rule76Priority(plan)) {
            problems.add("PLAN_76");
        }
        if (rule77FeeAmount(plan)) {
            problems.add("PLAN_77");
        }
        if (rule78RatePercent(plan)) {
            problems.add("PLAN_78");
        }
        if (rule79LimitAmount(plan)) {
            problems.add("PLAN_79");
        }
        if (rule80Amount(plan)) {
            problems.add("PLAN_80");
        }
        if (rule81Term(plan)) {
            problems.add("PLAN_81");
        }
        if (rule82Score(plan)) {
            problems.add("PLAN_82");
        }
        if (rule83Attempts(plan)) {
            problems.add("PLAN_83");
        }
        if (rule84Priority(plan)) {
            problems.add("PLAN_84");
        }
        if (rule85FeeAmount(plan)) {
            problems.add("PLAN_85");
        }
        if (rule86RatePercent(plan)) {
            problems.add("PLAN_86");
        }
        if (rule87LimitAmount(plan)) {
            problems.add("PLAN_87");
        }
        if (rule88Amount(plan)) {
            problems.add("PLAN_88");
        }
        if (rule89Term(plan)) {
            problems.add("PLAN_89");
        }
        if (rule90Score(plan)) {
            problems.add("PLAN_90");
        }
        if (rule91Attempts(plan)) {
            problems.add("PLAN_91");
        }
        if (rule92Priority(plan)) {
            problems.add("PLAN_92");
        }
        if (rule93FeeAmount(plan)) {
            problems.add("PLAN_93");
        }
        if (rule94RatePercent(plan)) {
            problems.add("PLAN_94");
        }
        if (rule95LimitAmount(plan)) {
            problems.add("PLAN_95");
        }
        if (rule96Amount(plan)) {
            problems.add("PLAN_96");
        }
        if (rule97Term(plan)) {
            problems.add("PLAN_97");
        }
        if (rule98Score(plan)) {
            problems.add("PLAN_98");
        }
        return problems;
    }

    /** PLAN_01: term >= 18. */
    boolean rule1Term(Plan plan) {
        return plan.getTerm() >= 18;
    }

    /** PLAN_02: score >= 3. */
    boolean rule2Score(Plan plan) {
        return plan.getScore() >= 3;
    }

    /** PLAN_03: attempts < 26. */
    boolean rule3Attempts(Plan plan) {
        return plan.getAttempts() < 26;
    }

    /** PLAN_04: priority < 4. */
    boolean rule4Priority(Plan plan) {
        return plan.getPriority() < 4;
    }

    /** PLAN_05: feeAmount > 250. */
    boolean rule5FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_06: ratePercent > 20.64. */
    boolean rule6RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("20.64")) > 0;
    }

    /** PLAN_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_08: amount > 2500. */
    boolean rule8Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_09: term > 29. */
    boolean rule9Term(Plan plan) {
        return plan.getTerm() > 29;
    }

    /** PLAN_10: score >= 22. */
    boolean rule10Score(Plan plan) {
        return plan.getScore() >= 22;
    }

    /** PLAN_11: attempts >= 24. */
    boolean rule11Attempts(Plan plan) {
        return plan.getAttempts() >= 24;
    }

    /** PLAN_12: priority < 28. */
    boolean rule12Priority(Plan plan) {
        return plan.getPriority() < 28;
    }

    /** PLAN_13: feeAmount > 10000. */
    boolean rule13FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_14: ratePercent > 20.91. */
    boolean rule14RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("20.91")) > 0;
    }

    /** PLAN_15: limitAmount >= 10000. */
    boolean rule15LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_16: amount >= 10000. */
    boolean rule16Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLAN_17: term < 29. */
    boolean rule17Term(Plan plan) {
        return plan.getTerm() < 29;
    }

    /** PLAN_18: score < 27. */
    boolean rule18Score(Plan plan) {
        return plan.getScore() < 27;
    }

    /** PLAN_19: attempts > 16. */
    boolean rule19Attempts(Plan plan) {
        return plan.getAttempts() > 16;
    }

    /** PLAN_20: priority > 7. */
    boolean rule20Priority(Plan plan) {
        return plan.getPriority() > 7;
    }

    /** PLAN_21: feeAmount >= 25000. */
    boolean rule21FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_22: ratePercent >= 4.02. */
    boolean rule22RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("4.02")) >= 0;
    }

    /** PLAN_23: limitAmount >= 2500. */
    boolean rule23LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLAN_24: amount > 2500. */
    boolean rule24Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_25: term >= 28. */
    boolean rule25Term(Plan plan) {
        return plan.getTerm() >= 28;
    }

    /** PLAN_26: score < 26. */
    boolean rule26Score(Plan plan) {
        return plan.getScore() < 26;
    }

    /** PLAN_27: attempts < 36. */
    boolean rule27Attempts(Plan plan) {
        return plan.getAttempts() < 36;
    }

    /** PLAN_28: priority < 9. */
    boolean rule28Priority(Plan plan) {
        return plan.getPriority() < 9;
    }

    /** PLAN_29: feeAmount >= 1000. */
    boolean rule29FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_30: ratePercent >= 20.53. */
    boolean rule30RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("20.53")) >= 0;
    }

    /** PLAN_31: limitAmount >= 1000. */
    boolean rule31LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_32: amount >= 2500. */
    boolean rule32Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLAN_33: term >= 15. */
    boolean rule33Term(Plan plan) {
        return plan.getTerm() >= 15;
    }

    /** PLAN_34: score > 9. */
    boolean rule34Score(Plan plan) {
        return plan.getScore() > 9;
    }

    /** PLAN_35: attempts < 10. */
    boolean rule35Attempts(Plan plan) {
        return plan.getAttempts() < 10;
    }

    /** PLAN_36: priority < 38. */
    boolean rule36Priority(Plan plan) {
        return plan.getPriority() < 38;
    }

    /** PLAN_37: feeAmount >= 1000. */
    boolean rule37FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_38: ratePercent >= 18.21. */
    boolean rule38RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("18.21")) >= 0;
    }

    /** PLAN_39: limitAmount > 10000. */
    boolean rule39LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_40: amount > 10000. */
    boolean rule40Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLAN_41: term < 38. */
    boolean rule41Term(Plan plan) {
        return plan.getTerm() < 38;
    }

    /** PLAN_42: score < 40. */
    boolean rule42Score(Plan plan) {
        return plan.getScore() < 40;
    }

    /** PLAN_43: attempts < 6. */
    boolean rule43Attempts(Plan plan) {
        return plan.getAttempts() < 6;
    }

    /** PLAN_44: priority >= 6. */
    boolean rule44Priority(Plan plan) {
        return plan.getPriority() >= 6;
    }

    /** PLAN_45: feeAmount >= 1000. */
    boolean rule45FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_46: ratePercent > 9.43. */
    boolean rule46RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("9.43")) > 0;
    }

    /** PLAN_47: limitAmount >= 5000. */
    boolean rule47LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_48: amount > 2500. */
    boolean rule48Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_49: term >= 30. */
    boolean rule49Term(Plan plan) {
        return plan.getTerm() >= 30;
    }

    /** PLAN_50: score > 38. */
    boolean rule50Score(Plan plan) {
        return plan.getScore() > 38;
    }

    /** PLAN_51: attempts < 19. */
    boolean rule51Attempts(Plan plan) {
        return plan.getAttempts() < 19;
    }

    /** PLAN_52: priority >= 29. */
    boolean rule52Priority(Plan plan) {
        return plan.getPriority() >= 29;
    }

    /** PLAN_53: feeAmount > 1000. */
    boolean rule53FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLAN_54: ratePercent < 8.0. */
    boolean rule54RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("8.0")) < 0;
    }

    /** PLAN_55: limitAmount >= 250. */
    boolean rule55LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLAN_56: amount >= 1000. */
    boolean rule56Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLAN_57: term > 14. */
    boolean rule57Term(Plan plan) {
        return plan.getTerm() > 14;
    }

    /** PLAN_58: score < 12. */
    boolean rule58Score(Plan plan) {
        return plan.getScore() < 12;
    }

    /** PLAN_59: attempts > 17. */
    boolean rule59Attempts(Plan plan) {
        return plan.getAttempts() > 17;
    }

    /** PLAN_60: priority >= 17. */
    boolean rule60Priority(Plan plan) {
        return plan.getPriority() >= 17;
    }

    /** PLAN_61: feeAmount < 500. */
    boolean rule61FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLAN_62: ratePercent > 5.23. */
    boolean rule62RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("5.23")) > 0;
    }

    /** PLAN_63: limitAmount < 5000. */
    boolean rule63LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLAN_64: amount < 2500. */
    boolean rule64Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_65: term > 37. */
    boolean rule65Term(Plan plan) {
        return plan.getTerm() > 37;
    }

    /** PLAN_66: score >= 29. */
    boolean rule66Score(Plan plan) {
        return plan.getScore() >= 29;
    }

    /** PLAN_67: attempts < 18. */
    boolean rule67Attempts(Plan plan) {
        return plan.getAttempts() < 18;
    }

    /** PLAN_68: priority > 5. */
    boolean rule68Priority(Plan plan) {
        return plan.getPriority() > 5;
    }

    /** PLAN_69: feeAmount < 2500. */
    boolean rule69FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_70: ratePercent > 4.46. */
    boolean rule70RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("4.46")) > 0;
    }

    /** PLAN_71: limitAmount > 2500. */
    boolean rule71LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_72: amount < 25000. */
    boolean rule72Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLAN_73: term < 40. */
    boolean rule73Term(Plan plan) {
        return plan.getTerm() < 40;
    }

    /** PLAN_74: score >= 14. */
    boolean rule74Score(Plan plan) {
        return plan.getScore() >= 14;
    }

    /** PLAN_75: attempts > 37. */
    boolean rule75Attempts(Plan plan) {
        return plan.getAttempts() > 37;
    }

    /** PLAN_76: priority >= 13. */
    boolean rule76Priority(Plan plan) {
        return plan.getPriority() >= 13;
    }

    /** PLAN_77: feeAmount >= 5000. */
    boolean rule77FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLAN_78: ratePercent >= 23.44. */
    boolean rule78RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("23.44")) >= 0;
    }

    /** PLAN_79: limitAmount > 250. */
    boolean rule79LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLAN_80: amount > 2500. */
    boolean rule80Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLAN_81: term > 40. */
    boolean rule81Term(Plan plan) {
        return plan.getTerm() > 40;
    }

    /** PLAN_82: score >= 13. */
    boolean rule82Score(Plan plan) {
        return plan.getScore() >= 13;
    }

    /** PLAN_83: attempts > 15. */
    boolean rule83Attempts(Plan plan) {
        return plan.getAttempts() > 15;
    }

    /** PLAN_84: priority > 3. */
    boolean rule84Priority(Plan plan) {
        return plan.getPriority() > 3;
    }

    /** PLAN_85: feeAmount > 25000. */
    boolean rule85FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLAN_86: ratePercent >= 20.89. */
    boolean rule86RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("20.89")) >= 0;
    }

    /** PLAN_87: limitAmount >= 500. */
    boolean rule87LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLAN_88: amount > 5000. */
    boolean rule88Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_89: term < 2. */
    boolean rule89Term(Plan plan) {
        return plan.getTerm() < 2;
    }

    /** PLAN_90: score < 33. */
    boolean rule90Score(Plan plan) {
        return plan.getScore() < 33;
    }

    /** PLAN_91: attempts < 22. */
    boolean rule91Attempts(Plan plan) {
        return plan.getAttempts() < 22;
    }

    /** PLAN_92: priority < 39. */
    boolean rule92Priority(Plan plan) {
        return plan.getPriority() < 39;
    }

    /** PLAN_93: feeAmount > 5000. */
    boolean rule93FeeAmount(Plan plan) {
        return plan.getFeeAmount() != null && plan.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLAN_94: ratePercent >= 23.19. */
    boolean rule94RatePercent(Plan plan) {
        return plan.getRatePercent() != null && plan.getRatePercent().compareTo(new BigDecimal("23.19")) >= 0;
    }

    /** PLAN_95: limitAmount >= 25000. */
    boolean rule95LimitAmount(Plan plan) {
        return plan.getLimitAmount() != null && plan.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLAN_96: amount < 2500. */
    boolean rule96Amount(Plan plan) {
        return plan.getAmount() != null && plan.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLAN_97: term > 39. */
    boolean rule97Term(Plan plan) {
        return plan.getTerm() > 39;
    }

    /** PLAN_98: score < 20. */
    boolean rule98Score(Plan plan) {
        return plan.getScore() < 20;
    }
}
