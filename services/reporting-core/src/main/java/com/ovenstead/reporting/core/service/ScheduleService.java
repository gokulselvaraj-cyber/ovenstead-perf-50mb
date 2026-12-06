package com.ovenstead.reporting.core.service;

import com.ovenstead.reporting.core.domain.Schedule;
import com.ovenstead.reporting.core.repository.ScheduleRepository;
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
        if (rule2LimitAmount(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3RatePercent(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4Attempts(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5FeeAmount(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6Priority(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7Amount(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8Score(schedule)) {
            problems.add("SCHEDU_08");
        }
        if (rule9Term(schedule)) {
            problems.add("SCHEDU_09");
        }
        if (rule10LimitAmount(schedule)) {
            problems.add("SCHEDU_10");
        }
        if (rule11RatePercent(schedule)) {
            problems.add("SCHEDU_11");
        }
        if (rule12Attempts(schedule)) {
            problems.add("SCHEDU_12");
        }
        if (rule13FeeAmount(schedule)) {
            problems.add("SCHEDU_13");
        }
        if (rule14Priority(schedule)) {
            problems.add("SCHEDU_14");
        }
        if (rule15Amount(schedule)) {
            problems.add("SCHEDU_15");
        }
        if (rule16Score(schedule)) {
            problems.add("SCHEDU_16");
        }
        if (rule17Term(schedule)) {
            problems.add("SCHEDU_17");
        }
        if (rule18LimitAmount(schedule)) {
            problems.add("SCHEDU_18");
        }
        if (rule19RatePercent(schedule)) {
            problems.add("SCHEDU_19");
        }
        if (rule20Attempts(schedule)) {
            problems.add("SCHEDU_20");
        }
        if (rule21FeeAmount(schedule)) {
            problems.add("SCHEDU_21");
        }
        if (rule22Priority(schedule)) {
            problems.add("SCHEDU_22");
        }
        if (rule23Amount(schedule)) {
            problems.add("SCHEDU_23");
        }
        if (rule24Score(schedule)) {
            problems.add("SCHEDU_24");
        }
        if (rule25Term(schedule)) {
            problems.add("SCHEDU_25");
        }
        if (rule26LimitAmount(schedule)) {
            problems.add("SCHEDU_26");
        }
        if (rule27RatePercent(schedule)) {
            problems.add("SCHEDU_27");
        }
        if (rule28Attempts(schedule)) {
            problems.add("SCHEDU_28");
        }
        if (rule29FeeAmount(schedule)) {
            problems.add("SCHEDU_29");
        }
        if (rule30Priority(schedule)) {
            problems.add("SCHEDU_30");
        }
        if (rule31Amount(schedule)) {
            problems.add("SCHEDU_31");
        }
        if (rule32Score(schedule)) {
            problems.add("SCHEDU_32");
        }
        if (rule33Term(schedule)) {
            problems.add("SCHEDU_33");
        }
        if (rule34LimitAmount(schedule)) {
            problems.add("SCHEDU_34");
        }
        if (rule35RatePercent(schedule)) {
            problems.add("SCHEDU_35");
        }
        if (rule36Attempts(schedule)) {
            problems.add("SCHEDU_36");
        }
        if (rule37FeeAmount(schedule)) {
            problems.add("SCHEDU_37");
        }
        if (rule38Priority(schedule)) {
            problems.add("SCHEDU_38");
        }
        if (rule39Amount(schedule)) {
            problems.add("SCHEDU_39");
        }
        if (rule40Score(schedule)) {
            problems.add("SCHEDU_40");
        }
        if (rule41Term(schedule)) {
            problems.add("SCHEDU_41");
        }
        if (rule42LimitAmount(schedule)) {
            problems.add("SCHEDU_42");
        }
        if (rule43RatePercent(schedule)) {
            problems.add("SCHEDU_43");
        }
        if (rule44Attempts(schedule)) {
            problems.add("SCHEDU_44");
        }
        if (rule45FeeAmount(schedule)) {
            problems.add("SCHEDU_45");
        }
        if (rule46Priority(schedule)) {
            problems.add("SCHEDU_46");
        }
        if (rule47Amount(schedule)) {
            problems.add("SCHEDU_47");
        }
        if (rule48Score(schedule)) {
            problems.add("SCHEDU_48");
        }
        if (rule49Term(schedule)) {
            problems.add("SCHEDU_49");
        }
        if (rule50LimitAmount(schedule)) {
            problems.add("SCHEDU_50");
        }
        if (rule51RatePercent(schedule)) {
            problems.add("SCHEDU_51");
        }
        if (rule52Attempts(schedule)) {
            problems.add("SCHEDU_52");
        }
        if (rule53FeeAmount(schedule)) {
            problems.add("SCHEDU_53");
        }
        if (rule54Priority(schedule)) {
            problems.add("SCHEDU_54");
        }
        if (rule55Amount(schedule)) {
            problems.add("SCHEDU_55");
        }
        if (rule56Score(schedule)) {
            problems.add("SCHEDU_56");
        }
        if (rule57Term(schedule)) {
            problems.add("SCHEDU_57");
        }
        if (rule58LimitAmount(schedule)) {
            problems.add("SCHEDU_58");
        }
        if (rule59RatePercent(schedule)) {
            problems.add("SCHEDU_59");
        }
        if (rule60Attempts(schedule)) {
            problems.add("SCHEDU_60");
        }
        if (rule61FeeAmount(schedule)) {
            problems.add("SCHEDU_61");
        }
        if (rule62Priority(schedule)) {
            problems.add("SCHEDU_62");
        }
        if (rule63Amount(schedule)) {
            problems.add("SCHEDU_63");
        }
        if (rule64Score(schedule)) {
            problems.add("SCHEDU_64");
        }
        if (rule65Term(schedule)) {
            problems.add("SCHEDU_65");
        }
        if (rule66LimitAmount(schedule)) {
            problems.add("SCHEDU_66");
        }
        if (rule67RatePercent(schedule)) {
            problems.add("SCHEDU_67");
        }
        if (rule68Attempts(schedule)) {
            problems.add("SCHEDU_68");
        }
        if (rule69FeeAmount(schedule)) {
            problems.add("SCHEDU_69");
        }
        if (rule70Priority(schedule)) {
            problems.add("SCHEDU_70");
        }
        if (rule71Amount(schedule)) {
            problems.add("SCHEDU_71");
        }
        if (rule72Score(schedule)) {
            problems.add("SCHEDU_72");
        }
        if (rule73Term(schedule)) {
            problems.add("SCHEDU_73");
        }
        if (rule74LimitAmount(schedule)) {
            problems.add("SCHEDU_74");
        }
        if (rule75RatePercent(schedule)) {
            problems.add("SCHEDU_75");
        }
        if (rule76Attempts(schedule)) {
            problems.add("SCHEDU_76");
        }
        if (rule77FeeAmount(schedule)) {
            problems.add("SCHEDU_77");
        }
        if (rule78Priority(schedule)) {
            problems.add("SCHEDU_78");
        }
        if (rule79Amount(schedule)) {
            problems.add("SCHEDU_79");
        }
        if (rule80Score(schedule)) {
            problems.add("SCHEDU_80");
        }
        if (rule81Term(schedule)) {
            problems.add("SCHEDU_81");
        }
        if (rule82LimitAmount(schedule)) {
            problems.add("SCHEDU_82");
        }
        if (rule83RatePercent(schedule)) {
            problems.add("SCHEDU_83");
        }
        if (rule84Attempts(schedule)) {
            problems.add("SCHEDU_84");
        }
        if (rule85FeeAmount(schedule)) {
            problems.add("SCHEDU_85");
        }
        if (rule86Priority(schedule)) {
            problems.add("SCHEDU_86");
        }
        if (rule87Amount(schedule)) {
            problems.add("SCHEDU_87");
        }
        if (rule88Score(schedule)) {
            problems.add("SCHEDU_88");
        }
        if (rule89Term(schedule)) {
            problems.add("SCHEDU_89");
        }
        if (rule90LimitAmount(schedule)) {
            problems.add("SCHEDU_90");
        }
        if (rule91RatePercent(schedule)) {
            problems.add("SCHEDU_91");
        }
        if (rule92Attempts(schedule)) {
            problems.add("SCHEDU_92");
        }
        if (rule93FeeAmount(schedule)) {
            problems.add("SCHEDU_93");
        }
        if (rule94Priority(schedule)) {
            problems.add("SCHEDU_94");
        }
        if (rule95Amount(schedule)) {
            problems.add("SCHEDU_95");
        }
        if (rule96Score(schedule)) {
            problems.add("SCHEDU_96");
        }
        if (rule97Term(schedule)) {
            problems.add("SCHEDU_97");
        }
        return problems;
    }

    /** SCHEDU_01: term < 24. */
    boolean rule1Term(Schedule schedule) {
        return schedule.getTerm() < 24;
    }

    /** SCHEDU_02: limitAmount >= 1000. */
    boolean rule2LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_03: ratePercent > 12.9. */
    boolean rule3RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("12.9")) > 0;
    }

    /** SCHEDU_04: attempts > 12. */
    boolean rule4Attempts(Schedule schedule) {
        return schedule.getAttempts() > 12;
    }

    /** SCHEDU_05: feeAmount > 25000. */
    boolean rule5FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_06: priority > 30. */
    boolean rule6Priority(Schedule schedule) {
        return schedule.getPriority() > 30;
    }

    /** SCHEDU_07: amount >= 25000. */
    boolean rule7Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_08: score > 32. */
    boolean rule8Score(Schedule schedule) {
        return schedule.getScore() > 32;
    }

    /** SCHEDU_09: term < 20. */
    boolean rule9Term(Schedule schedule) {
        return schedule.getTerm() < 20;
    }

    /** SCHEDU_10: limitAmount < 2500. */
    boolean rule10LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_11: ratePercent >= 22.84. */
    boolean rule11RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.84")) >= 0;
    }

    /** SCHEDU_12: attempts >= 31. */
    boolean rule12Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 31;
    }

    /** SCHEDU_13: feeAmount < 500. */
    boolean rule13FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_14: priority >= 14. */
    boolean rule14Priority(Schedule schedule) {
        return schedule.getPriority() >= 14;
    }

    /** SCHEDU_15: amount < 25000. */
    boolean rule15Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_16: score > 19. */
    boolean rule16Score(Schedule schedule) {
        return schedule.getScore() > 19;
    }

    /** SCHEDU_17: term < 4. */
    boolean rule17Term(Schedule schedule) {
        return schedule.getTerm() < 4;
    }

    /** SCHEDU_18: limitAmount < 2500. */
    boolean rule18LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_19: ratePercent > 18.6. */
    boolean rule19RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("18.6")) > 0;
    }

    /** SCHEDU_20: attempts > 32. */
    boolean rule20Attempts(Schedule schedule) {
        return schedule.getAttempts() > 32;
    }

    /** SCHEDU_21: feeAmount > 25000. */
    boolean rule21FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_22: priority >= 27. */
    boolean rule22Priority(Schedule schedule) {
        return schedule.getPriority() >= 27;
    }

    /** SCHEDU_23: amount > 500. */
    boolean rule23Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_24: score >= 25. */
    boolean rule24Score(Schedule schedule) {
        return schedule.getScore() >= 25;
    }

    /** SCHEDU_25: term > 40. */
    boolean rule25Term(Schedule schedule) {
        return schedule.getTerm() > 40;
    }

    /** SCHEDU_26: limitAmount >= 10000. */
    boolean rule26LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_27: ratePercent < 12.05. */
    boolean rule27RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("12.05")) < 0;
    }

    /** SCHEDU_28: attempts < 31. */
    boolean rule28Attempts(Schedule schedule) {
        return schedule.getAttempts() < 31;
    }

    /** SCHEDU_29: feeAmount > 25000. */
    boolean rule29FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_30: priority < 11. */
    boolean rule30Priority(Schedule schedule) {
        return schedule.getPriority() < 11;
    }

    /** SCHEDU_31: amount > 250. */
    boolean rule31Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_32: score > 14. */
    boolean rule32Score(Schedule schedule) {
        return schedule.getScore() > 14;
    }

    /** SCHEDU_33: term < 15. */
    boolean rule33Term(Schedule schedule) {
        return schedule.getTerm() < 15;
    }

    /** SCHEDU_34: limitAmount < 25000. */
    boolean rule34LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_35: ratePercent >= 28.92. */
    boolean rule35RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("28.92")) >= 0;
    }

    /** SCHEDU_36: attempts < 26. */
    boolean rule36Attempts(Schedule schedule) {
        return schedule.getAttempts() < 26;
    }

    /** SCHEDU_37: feeAmount >= 2500. */
    boolean rule37FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_38: priority < 10. */
    boolean rule38Priority(Schedule schedule) {
        return schedule.getPriority() < 10;
    }

    /** SCHEDU_39: amount > 25000. */
    boolean rule39Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_40: score >= 12. */
    boolean rule40Score(Schedule schedule) {
        return schedule.getScore() >= 12;
    }

    /** SCHEDU_41: term >= 14. */
    boolean rule41Term(Schedule schedule) {
        return schedule.getTerm() >= 14;
    }

    /** SCHEDU_42: limitAmount > 5000. */
    boolean rule42LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_43: ratePercent < 5.09. */
    boolean rule43RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("5.09")) < 0;
    }

    /** SCHEDU_44: attempts >= 5. */
    boolean rule44Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 5;
    }

    /** SCHEDU_45: feeAmount >= 1000. */
    boolean rule45FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_46: priority >= 36. */
    boolean rule46Priority(Schedule schedule) {
        return schedule.getPriority() >= 36;
    }

    /** SCHEDU_47: amount >= 25000. */
    boolean rule47Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_48: score >= 38. */
    boolean rule48Score(Schedule schedule) {
        return schedule.getScore() >= 38;
    }

    /** SCHEDU_49: term >= 21. */
    boolean rule49Term(Schedule schedule) {
        return schedule.getTerm() >= 21;
    }

    /** SCHEDU_50: limitAmount > 10000. */
    boolean rule50LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_51: ratePercent < 29.07. */
    boolean rule51RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("29.07")) < 0;
    }

    /** SCHEDU_52: attempts > 32. */
    boolean rule52Attempts(Schedule schedule) {
        return schedule.getAttempts() > 32;
    }

    /** SCHEDU_53: feeAmount < 1000. */
    boolean rule53FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_54: priority < 28. */
    boolean rule54Priority(Schedule schedule) {
        return schedule.getPriority() < 28;
    }

    /** SCHEDU_55: amount >= 5000. */
    boolean rule55Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_56: score > 7. */
    boolean rule56Score(Schedule schedule) {
        return schedule.getScore() > 7;
    }

    /** SCHEDU_57: term > 8. */
    boolean rule57Term(Schedule schedule) {
        return schedule.getTerm() > 8;
    }

    /** SCHEDU_58: limitAmount >= 250. */
    boolean rule58LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_59: ratePercent >= 7.75. */
    boolean rule59RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("7.75")) >= 0;
    }

    /** SCHEDU_60: attempts > 23. */
    boolean rule60Attempts(Schedule schedule) {
        return schedule.getAttempts() > 23;
    }

    /** SCHEDU_61: feeAmount >= 1000. */
    boolean rule61FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_62: priority < 34. */
    boolean rule62Priority(Schedule schedule) {
        return schedule.getPriority() < 34;
    }

    /** SCHEDU_63: amount < 500. */
    boolean rule63Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_64: score >= 17. */
    boolean rule64Score(Schedule schedule) {
        return schedule.getScore() >= 17;
    }

    /** SCHEDU_65: term > 39. */
    boolean rule65Term(Schedule schedule) {
        return schedule.getTerm() > 39;
    }

    /** SCHEDU_66: limitAmount >= 10000. */
    boolean rule66LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_67: ratePercent >= 8.9. */
    boolean rule67RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("8.9")) >= 0;
    }

    /** SCHEDU_68: attempts < 15. */
    boolean rule68Attempts(Schedule schedule) {
        return schedule.getAttempts() < 15;
    }

    /** SCHEDU_69: feeAmount > 10000. */
    boolean rule69FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_70: priority < 3. */
    boolean rule70Priority(Schedule schedule) {
        return schedule.getPriority() < 3;
    }

    /** SCHEDU_71: amount >= 10000. */
    boolean rule71Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_72: score > 39. */
    boolean rule72Score(Schedule schedule) {
        return schedule.getScore() > 39;
    }

    /** SCHEDU_73: term > 3. */
    boolean rule73Term(Schedule schedule) {
        return schedule.getTerm() > 3;
    }

    /** SCHEDU_74: limitAmount >= 5000. */
    boolean rule74LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_75: ratePercent < 12.31. */
    boolean rule75RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("12.31")) < 0;
    }

    /** SCHEDU_76: attempts > 12. */
    boolean rule76Attempts(Schedule schedule) {
        return schedule.getAttempts() > 12;
    }

    /** SCHEDU_77: feeAmount > 250. */
    boolean rule77FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_78: priority >= 7. */
    boolean rule78Priority(Schedule schedule) {
        return schedule.getPriority() >= 7;
    }

    /** SCHEDU_79: amount < 2500. */
    boolean rule79Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_80: score < 32. */
    boolean rule80Score(Schedule schedule) {
        return schedule.getScore() < 32;
    }

    /** SCHEDU_81: term >= 21. */
    boolean rule81Term(Schedule schedule) {
        return schedule.getTerm() >= 21;
    }

    /** SCHEDU_82: limitAmount >= 250. */
    boolean rule82LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_83: ratePercent < 22.91. */
    boolean rule83RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.91")) < 0;
    }

    /** SCHEDU_84: attempts < 38. */
    boolean rule84Attempts(Schedule schedule) {
        return schedule.getAttempts() < 38;
    }

    /** SCHEDU_85: feeAmount >= 10000. */
    boolean rule85FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_86: priority < 24. */
    boolean rule86Priority(Schedule schedule) {
        return schedule.getPriority() < 24;
    }

    /** SCHEDU_87: amount >= 2500. */
    boolean rule87Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_88: score < 2. */
    boolean rule88Score(Schedule schedule) {
        return schedule.getScore() < 2;
    }

    /** SCHEDU_89: term < 4. */
    boolean rule89Term(Schedule schedule) {
        return schedule.getTerm() < 4;
    }

    /** SCHEDU_90: limitAmount < 5000. */
    boolean rule90LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_91: ratePercent > 13.19. */
    boolean rule91RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("13.19")) > 0;
    }

    /** SCHEDU_92: attempts > 28. */
    boolean rule92Attempts(Schedule schedule) {
        return schedule.getAttempts() > 28;
    }

    /** SCHEDU_93: feeAmount > 25000. */
    boolean rule93FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_94: priority > 23. */
    boolean rule94Priority(Schedule schedule) {
        return schedule.getPriority() > 23;
    }

    /** SCHEDU_95: amount >= 5000. */
    boolean rule95Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_96: score >= 16. */
    boolean rule96Score(Schedule schedule) {
        return schedule.getScore() >= 16;
    }

    /** SCHEDU_97: term > 3. */
    boolean rule97Term(Schedule schedule) {
        return schedule.getTerm() > 3;
    }
}
