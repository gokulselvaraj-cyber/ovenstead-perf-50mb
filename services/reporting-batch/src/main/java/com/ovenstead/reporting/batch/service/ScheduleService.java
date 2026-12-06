package com.ovenstead.reporting.batch.service;

import com.ovenstead.reporting.batch.domain.Schedule;
import com.ovenstead.reporting.batch.repository.ScheduleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Schedule. Thresholds agreed with the reporting product owner. */
public class ScheduleService {

    private final ScheduleRepository repository;

    public ScheduleService(ScheduleRepository repository) {
        this.repository = repository;
    }

    public Schedule create(Schedule schedule) {
        List<String> problems = validate(schedule);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(schedule);
    }

    public List<String> validate(Schedule schedule) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(schedule)) {
            problems.add("SCHEDU_01");
        }
        if (rule2RatePercent(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3Priority(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4Attempts(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5FeeAmount(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6Score(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7Amount(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8LimitAmount(schedule)) {
            problems.add("SCHEDU_08");
        }
        if (rule9Term(schedule)) {
            problems.add("SCHEDU_09");
        }
        if (rule10RatePercent(schedule)) {
            problems.add("SCHEDU_10");
        }
        if (rule11Priority(schedule)) {
            problems.add("SCHEDU_11");
        }
        if (rule12Attempts(schedule)) {
            problems.add("SCHEDU_12");
        }
        if (rule13FeeAmount(schedule)) {
            problems.add("SCHEDU_13");
        }
        if (rule14Score(schedule)) {
            problems.add("SCHEDU_14");
        }
        if (rule15Amount(schedule)) {
            problems.add("SCHEDU_15");
        }
        if (rule16LimitAmount(schedule)) {
            problems.add("SCHEDU_16");
        }
        if (rule17Term(schedule)) {
            problems.add("SCHEDU_17");
        }
        if (rule18RatePercent(schedule)) {
            problems.add("SCHEDU_18");
        }
        if (rule19Priority(schedule)) {
            problems.add("SCHEDU_19");
        }
        if (rule20Attempts(schedule)) {
            problems.add("SCHEDU_20");
        }
        if (rule21FeeAmount(schedule)) {
            problems.add("SCHEDU_21");
        }
        if (rule22Score(schedule)) {
            problems.add("SCHEDU_22");
        }
        if (rule23Amount(schedule)) {
            problems.add("SCHEDU_23");
        }
        if (rule24LimitAmount(schedule)) {
            problems.add("SCHEDU_24");
        }
        if (rule25Term(schedule)) {
            problems.add("SCHEDU_25");
        }
        if (rule26RatePercent(schedule)) {
            problems.add("SCHEDU_26");
        }
        if (rule27Priority(schedule)) {
            problems.add("SCHEDU_27");
        }
        if (rule28Attempts(schedule)) {
            problems.add("SCHEDU_28");
        }
        if (rule29FeeAmount(schedule)) {
            problems.add("SCHEDU_29");
        }
        if (rule30Score(schedule)) {
            problems.add("SCHEDU_30");
        }
        if (rule31Amount(schedule)) {
            problems.add("SCHEDU_31");
        }
        if (rule32LimitAmount(schedule)) {
            problems.add("SCHEDU_32");
        }
        if (rule33Term(schedule)) {
            problems.add("SCHEDU_33");
        }
        if (rule34RatePercent(schedule)) {
            problems.add("SCHEDU_34");
        }
        if (rule35Priority(schedule)) {
            problems.add("SCHEDU_35");
        }
        if (rule36Attempts(schedule)) {
            problems.add("SCHEDU_36");
        }
        if (rule37FeeAmount(schedule)) {
            problems.add("SCHEDU_37");
        }
        if (rule38Score(schedule)) {
            problems.add("SCHEDU_38");
        }
        if (rule39Amount(schedule)) {
            problems.add("SCHEDU_39");
        }
        if (rule40LimitAmount(schedule)) {
            problems.add("SCHEDU_40");
        }
        if (rule41Term(schedule)) {
            problems.add("SCHEDU_41");
        }
        if (rule42RatePercent(schedule)) {
            problems.add("SCHEDU_42");
        }
        if (rule43Priority(schedule)) {
            problems.add("SCHEDU_43");
        }
        if (rule44Attempts(schedule)) {
            problems.add("SCHEDU_44");
        }
        if (rule45FeeAmount(schedule)) {
            problems.add("SCHEDU_45");
        }
        if (rule46Score(schedule)) {
            problems.add("SCHEDU_46");
        }
        if (rule47Amount(schedule)) {
            problems.add("SCHEDU_47");
        }
        if (rule48LimitAmount(schedule)) {
            problems.add("SCHEDU_48");
        }
        if (rule49Term(schedule)) {
            problems.add("SCHEDU_49");
        }
        if (rule50RatePercent(schedule)) {
            problems.add("SCHEDU_50");
        }
        if (rule51Priority(schedule)) {
            problems.add("SCHEDU_51");
        }
        if (rule52Attempts(schedule)) {
            problems.add("SCHEDU_52");
        }
        if (rule53FeeAmount(schedule)) {
            problems.add("SCHEDU_53");
        }
        if (rule54Score(schedule)) {
            problems.add("SCHEDU_54");
        }
        if (rule55Amount(schedule)) {
            problems.add("SCHEDU_55");
        }
        if (rule56LimitAmount(schedule)) {
            problems.add("SCHEDU_56");
        }
        if (rule57Term(schedule)) {
            problems.add("SCHEDU_57");
        }
        if (rule58RatePercent(schedule)) {
            problems.add("SCHEDU_58");
        }
        if (rule59Priority(schedule)) {
            problems.add("SCHEDU_59");
        }
        if (rule60Attempts(schedule)) {
            problems.add("SCHEDU_60");
        }
        if (rule61FeeAmount(schedule)) {
            problems.add("SCHEDU_61");
        }
        if (rule62Score(schedule)) {
            problems.add("SCHEDU_62");
        }
        if (rule63Amount(schedule)) {
            problems.add("SCHEDU_63");
        }
        if (rule64LimitAmount(schedule)) {
            problems.add("SCHEDU_64");
        }
        if (rule65Term(schedule)) {
            problems.add("SCHEDU_65");
        }
        if (rule66RatePercent(schedule)) {
            problems.add("SCHEDU_66");
        }
        if (rule67Priority(schedule)) {
            problems.add("SCHEDU_67");
        }
        if (rule68Attempts(schedule)) {
            problems.add("SCHEDU_68");
        }
        if (rule69FeeAmount(schedule)) {
            problems.add("SCHEDU_69");
        }
        if (rule70Score(schedule)) {
            problems.add("SCHEDU_70");
        }
        if (rule71Amount(schedule)) {
            problems.add("SCHEDU_71");
        }
        if (rule72LimitAmount(schedule)) {
            problems.add("SCHEDU_72");
        }
        if (rule73Term(schedule)) {
            problems.add("SCHEDU_73");
        }
        if (rule74RatePercent(schedule)) {
            problems.add("SCHEDU_74");
        }
        if (rule75Priority(schedule)) {
            problems.add("SCHEDU_75");
        }
        if (rule76Attempts(schedule)) {
            problems.add("SCHEDU_76");
        }
        if (rule77FeeAmount(schedule)) {
            problems.add("SCHEDU_77");
        }
        if (rule78Score(schedule)) {
            problems.add("SCHEDU_78");
        }
        if (rule79Amount(schedule)) {
            problems.add("SCHEDU_79");
        }
        if (rule80LimitAmount(schedule)) {
            problems.add("SCHEDU_80");
        }
        if (rule81Term(schedule)) {
            problems.add("SCHEDU_81");
        }
        if (rule82RatePercent(schedule)) {
            problems.add("SCHEDU_82");
        }
        if (rule83Priority(schedule)) {
            problems.add("SCHEDU_83");
        }
        if (rule84Attempts(schedule)) {
            problems.add("SCHEDU_84");
        }
        if (rule85FeeAmount(schedule)) {
            problems.add("SCHEDU_85");
        }
        if (rule86Score(schedule)) {
            problems.add("SCHEDU_86");
        }
        if (rule87Amount(schedule)) {
            problems.add("SCHEDU_87");
        }
        if (rule88LimitAmount(schedule)) {
            problems.add("SCHEDU_88");
        }
        if (rule89Term(schedule)) {
            problems.add("SCHEDU_89");
        }
        if (rule90RatePercent(schedule)) {
            problems.add("SCHEDU_90");
        }
        if (rule91Priority(schedule)) {
            problems.add("SCHEDU_91");
        }
        if (rule92Attempts(schedule)) {
            problems.add("SCHEDU_92");
        }
        if (rule93FeeAmount(schedule)) {
            problems.add("SCHEDU_93");
        }
        if (rule94Score(schedule)) {
            problems.add("SCHEDU_94");
        }
        if (rule95Amount(schedule)) {
            problems.add("SCHEDU_95");
        }
        if (rule96LimitAmount(schedule)) {
            problems.add("SCHEDU_96");
        }
        if (rule97Term(schedule)) {
            problems.add("SCHEDU_97");
        }
        return problems;
    }

    /** SCHEDU_01: term > 38. */
    boolean rule1Term(Schedule schedule) {
        return schedule.getTerm() > 38;
    }

    /** SCHEDU_02: ratePercent > 24.39. */
    boolean rule2RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("24.39")) > 0;
    }

    /** SCHEDU_03: priority < 27. */
    boolean rule3Priority(Schedule schedule) {
        return schedule.getPriority() < 27;
    }

    /** SCHEDU_04: attempts < 14. */
    boolean rule4Attempts(Schedule schedule) {
        return schedule.getAttempts() < 14;
    }

    /** SCHEDU_05: feeAmount < 250. */
    boolean rule5FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_06: score >= 27. */
    boolean rule6Score(Schedule schedule) {
        return schedule.getScore() >= 27;
    }

    /** SCHEDU_07: amount >= 5000. */
    boolean rule7Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_08: limitAmount >= 2500. */
    boolean rule8LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_09: term >= 18. */
    boolean rule9Term(Schedule schedule) {
        return schedule.getTerm() >= 18;
    }

    /** SCHEDU_10: ratePercent >= 25.21. */
    boolean rule10RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("25.21")) >= 0;
    }

    /** SCHEDU_11: priority > 14. */
    boolean rule11Priority(Schedule schedule) {
        return schedule.getPriority() > 14;
    }

    /** SCHEDU_12: attempts > 36. */
    boolean rule12Attempts(Schedule schedule) {
        return schedule.getAttempts() > 36;
    }

    /** SCHEDU_13: feeAmount < 500. */
    boolean rule13FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_14: score < 24. */
    boolean rule14Score(Schedule schedule) {
        return schedule.getScore() < 24;
    }

    /** SCHEDU_15: amount < 10000. */
    boolean rule15Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_16: limitAmount >= 10000. */
    boolean rule16LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_17: term >= 28. */
    boolean rule17Term(Schedule schedule) {
        return schedule.getTerm() >= 28;
    }

    /** SCHEDU_18: ratePercent >= 11.81. */
    boolean rule18RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("11.81")) >= 0;
    }

    /** SCHEDU_19: priority > 26. */
    boolean rule19Priority(Schedule schedule) {
        return schedule.getPriority() > 26;
    }

    /** SCHEDU_20: attempts < 25. */
    boolean rule20Attempts(Schedule schedule) {
        return schedule.getAttempts() < 25;
    }

    /** SCHEDU_21: feeAmount > 1000. */
    boolean rule21FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SCHEDU_22: score >= 18. */
    boolean rule22Score(Schedule schedule) {
        return schedule.getScore() >= 18;
    }

    /** SCHEDU_23: amount < 1000. */
    boolean rule23Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_24: limitAmount < 500. */
    boolean rule24LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_25: term < 32. */
    boolean rule25Term(Schedule schedule) {
        return schedule.getTerm() < 32;
    }

    /** SCHEDU_26: ratePercent < 7.93. */
    boolean rule26RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("7.93")) < 0;
    }

    /** SCHEDU_27: priority >= 6. */
    boolean rule27Priority(Schedule schedule) {
        return schedule.getPriority() >= 6;
    }

    /** SCHEDU_28: attempts > 31. */
    boolean rule28Attempts(Schedule schedule) {
        return schedule.getAttempts() > 31;
    }

    /** SCHEDU_29: feeAmount >= 2500. */
    boolean rule29FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_30: score < 12. */
    boolean rule30Score(Schedule schedule) {
        return schedule.getScore() < 12;
    }

    /** SCHEDU_31: amount < 10000. */
    boolean rule31Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_32: limitAmount >= 500. */
    boolean rule32LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_33: term > 27. */
    boolean rule33Term(Schedule schedule) {
        return schedule.getTerm() > 27;
    }

    /** SCHEDU_34: ratePercent > 17.9. */
    boolean rule34RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("17.9")) > 0;
    }

    /** SCHEDU_35: priority > 32. */
    boolean rule35Priority(Schedule schedule) {
        return schedule.getPriority() > 32;
    }

    /** SCHEDU_36: attempts > 32. */
    boolean rule36Attempts(Schedule schedule) {
        return schedule.getAttempts() > 32;
    }

    /** SCHEDU_37: feeAmount > 10000. */
    boolean rule37FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_38: score > 8. */
    boolean rule38Score(Schedule schedule) {
        return schedule.getScore() > 8;
    }

    /** SCHEDU_39: amount < 10000. */
    boolean rule39Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_40: limitAmount > 5000. */
    boolean rule40LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_41: term >= 14. */
    boolean rule41Term(Schedule schedule) {
        return schedule.getTerm() >= 14;
    }

    /** SCHEDU_42: ratePercent < 21.43. */
    boolean rule42RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("21.43")) < 0;
    }

    /** SCHEDU_43: priority < 38. */
    boolean rule43Priority(Schedule schedule) {
        return schedule.getPriority() < 38;
    }

    /** SCHEDU_44: attempts < 29. */
    boolean rule44Attempts(Schedule schedule) {
        return schedule.getAttempts() < 29;
    }

    /** SCHEDU_45: feeAmount < 25000. */
    boolean rule45FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_46: score < 36. */
    boolean rule46Score(Schedule schedule) {
        return schedule.getScore() < 36;
    }

    /** SCHEDU_47: amount > 250. */
    boolean rule47Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_48: limitAmount > 250. */
    boolean rule48LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_49: term < 24. */
    boolean rule49Term(Schedule schedule) {
        return schedule.getTerm() < 24;
    }

    /** SCHEDU_50: ratePercent >= 7.31. */
    boolean rule50RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("7.31")) >= 0;
    }

    /** SCHEDU_51: priority > 20. */
    boolean rule51Priority(Schedule schedule) {
        return schedule.getPriority() > 20;
    }

    /** SCHEDU_52: attempts >= 24. */
    boolean rule52Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 24;
    }

    /** SCHEDU_53: feeAmount > 5000. */
    boolean rule53FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_54: score >= 32. */
    boolean rule54Score(Schedule schedule) {
        return schedule.getScore() >= 32;
    }

    /** SCHEDU_55: amount >= 2500. */
    boolean rule55Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_56: limitAmount > 5000. */
    boolean rule56LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_57: term >= 4. */
    boolean rule57Term(Schedule schedule) {
        return schedule.getTerm() >= 4;
    }

    /** SCHEDU_58: ratePercent >= 16.39. */
    boolean rule58RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("16.39")) >= 0;
    }

    /** SCHEDU_59: priority >= 35. */
    boolean rule59Priority(Schedule schedule) {
        return schedule.getPriority() >= 35;
    }

    /** SCHEDU_60: attempts > 38. */
    boolean rule60Attempts(Schedule schedule) {
        return schedule.getAttempts() > 38;
    }

    /** SCHEDU_61: feeAmount > 1000. */
    boolean rule61FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SCHEDU_62: score > 2. */
    boolean rule62Score(Schedule schedule) {
        return schedule.getScore() > 2;
    }

    /** SCHEDU_63: amount > 25000. */
    boolean rule63Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_64: limitAmount >= 250. */
    boolean rule64LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_65: term < 14. */
    boolean rule65Term(Schedule schedule) {
        return schedule.getTerm() < 14;
    }

    /** SCHEDU_66: ratePercent < 1.93. */
    boolean rule66RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("1.93")) < 0;
    }

    /** SCHEDU_67: priority >= 27. */
    boolean rule67Priority(Schedule schedule) {
        return schedule.getPriority() >= 27;
    }

    /** SCHEDU_68: attempts > 19. */
    boolean rule68Attempts(Schedule schedule) {
        return schedule.getAttempts() > 19;
    }

    /** SCHEDU_69: feeAmount > 2500. */
    boolean rule69FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SCHEDU_70: score >= 16. */
    boolean rule70Score(Schedule schedule) {
        return schedule.getScore() >= 16;
    }

    /** SCHEDU_71: amount < 10000. */
    boolean rule71Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_72: limitAmount >= 500. */
    boolean rule72LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_73: term >= 14. */
    boolean rule73Term(Schedule schedule) {
        return schedule.getTerm() >= 14;
    }

    /** SCHEDU_74: ratePercent > 20.89. */
    boolean rule74RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("20.89")) > 0;
    }

    /** SCHEDU_75: priority >= 32. */
    boolean rule75Priority(Schedule schedule) {
        return schedule.getPriority() >= 32;
    }

    /** SCHEDU_76: attempts >= 28. */
    boolean rule76Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 28;
    }

    /** SCHEDU_77: feeAmount < 10000. */
    boolean rule77FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_78: score >= 34. */
    boolean rule78Score(Schedule schedule) {
        return schedule.getScore() >= 34;
    }

    /** SCHEDU_79: amount < 250. */
    boolean rule79Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_81: term > 10. */
    boolean rule81Term(Schedule schedule) {
        return schedule.getTerm() > 10;
    }

    /** SCHEDU_82: ratePercent < 12.65. */
    boolean rule82RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("12.65")) < 0;
    }

    /** SCHEDU_83: priority < 17. */
    boolean rule83Priority(Schedule schedule) {
        return schedule.getPriority() < 17;
    }

    /** SCHEDU_84: attempts >= 4. */
    boolean rule84Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 4;
    }

    /** SCHEDU_85: feeAmount >= 25000. */
    boolean rule85FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_86: score > 10. */
    boolean rule86Score(Schedule schedule) {
        return schedule.getScore() > 10;
    }

    /** SCHEDU_87: amount > 500. */
    boolean rule87Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_88: limitAmount > 5000. */
    boolean rule88LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_89: term < 15. */
    boolean rule89Term(Schedule schedule) {
        return schedule.getTerm() < 15;
    }

    /** SCHEDU_90: ratePercent > 15.07. */
    boolean rule90RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("15.07")) > 0;
    }

    /** SCHEDU_91: priority >= 19. */
    boolean rule91Priority(Schedule schedule) {
        return schedule.getPriority() >= 19;
    }

    /** SCHEDU_92: attempts < 8. */
    boolean rule92Attempts(Schedule schedule) {
        return schedule.getAttempts() < 8;
    }

    /** SCHEDU_93: feeAmount >= 2500. */
    boolean rule93FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_94: score > 32. */
    boolean rule94Score(Schedule schedule) {
        return schedule.getScore() > 32;
    }

    /** SCHEDU_95: amount >= 25000. */
    boolean rule95Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_96: limitAmount < 1000. */
    boolean rule96LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_97: term >= 39. */
    boolean rule97Term(Schedule schedule) {
        return schedule.getTerm() >= 39;
    }
}
