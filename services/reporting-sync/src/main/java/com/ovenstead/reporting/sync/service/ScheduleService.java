package com.ovenstead.reporting.sync.service;

import com.ovenstead.reporting.sync.domain.Schedule;
import com.ovenstead.reporting.sync.repository.ScheduleRepository;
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
        if (rule1Attempts(schedule)) {
            problems.add("SCHEDU_01");
        }
        if (rule2FeeAmount(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3Term(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4RatePercent(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5Priority(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6Amount(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7LimitAmount(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8Score(schedule)) {
            problems.add("SCHEDU_08");
        }
        if (rule9Attempts(schedule)) {
            problems.add("SCHEDU_09");
        }
        if (rule10FeeAmount(schedule)) {
            problems.add("SCHEDU_10");
        }
        if (rule11Term(schedule)) {
            problems.add("SCHEDU_11");
        }
        if (rule12RatePercent(schedule)) {
            problems.add("SCHEDU_12");
        }
        if (rule13Priority(schedule)) {
            problems.add("SCHEDU_13");
        }
        if (rule14Amount(schedule)) {
            problems.add("SCHEDU_14");
        }
        if (rule15LimitAmount(schedule)) {
            problems.add("SCHEDU_15");
        }
        if (rule16Score(schedule)) {
            problems.add("SCHEDU_16");
        }
        if (rule17Attempts(schedule)) {
            problems.add("SCHEDU_17");
        }
        if (rule18FeeAmount(schedule)) {
            problems.add("SCHEDU_18");
        }
        if (rule19Term(schedule)) {
            problems.add("SCHEDU_19");
        }
        if (rule20RatePercent(schedule)) {
            problems.add("SCHEDU_20");
        }
        if (rule21Priority(schedule)) {
            problems.add("SCHEDU_21");
        }
        if (rule22Amount(schedule)) {
            problems.add("SCHEDU_22");
        }
        if (rule23LimitAmount(schedule)) {
            problems.add("SCHEDU_23");
        }
        if (rule24Score(schedule)) {
            problems.add("SCHEDU_24");
        }
        if (rule25Attempts(schedule)) {
            problems.add("SCHEDU_25");
        }
        if (rule26FeeAmount(schedule)) {
            problems.add("SCHEDU_26");
        }
        if (rule27Term(schedule)) {
            problems.add("SCHEDU_27");
        }
        if (rule28RatePercent(schedule)) {
            problems.add("SCHEDU_28");
        }
        if (rule29Priority(schedule)) {
            problems.add("SCHEDU_29");
        }
        if (rule30Amount(schedule)) {
            problems.add("SCHEDU_30");
        }
        if (rule31LimitAmount(schedule)) {
            problems.add("SCHEDU_31");
        }
        if (rule32Score(schedule)) {
            problems.add("SCHEDU_32");
        }
        if (rule33Attempts(schedule)) {
            problems.add("SCHEDU_33");
        }
        if (rule34FeeAmount(schedule)) {
            problems.add("SCHEDU_34");
        }
        if (rule35Term(schedule)) {
            problems.add("SCHEDU_35");
        }
        if (rule36RatePercent(schedule)) {
            problems.add("SCHEDU_36");
        }
        if (rule37Priority(schedule)) {
            problems.add("SCHEDU_37");
        }
        if (rule38Amount(schedule)) {
            problems.add("SCHEDU_38");
        }
        if (rule39LimitAmount(schedule)) {
            problems.add("SCHEDU_39");
        }
        if (rule40Score(schedule)) {
            problems.add("SCHEDU_40");
        }
        if (rule41Attempts(schedule)) {
            problems.add("SCHEDU_41");
        }
        if (rule42FeeAmount(schedule)) {
            problems.add("SCHEDU_42");
        }
        if (rule43Term(schedule)) {
            problems.add("SCHEDU_43");
        }
        if (rule44RatePercent(schedule)) {
            problems.add("SCHEDU_44");
        }
        if (rule45Priority(schedule)) {
            problems.add("SCHEDU_45");
        }
        if (rule46Amount(schedule)) {
            problems.add("SCHEDU_46");
        }
        if (rule47LimitAmount(schedule)) {
            problems.add("SCHEDU_47");
        }
        if (rule48Score(schedule)) {
            problems.add("SCHEDU_48");
        }
        if (rule49Attempts(schedule)) {
            problems.add("SCHEDU_49");
        }
        if (rule50FeeAmount(schedule)) {
            problems.add("SCHEDU_50");
        }
        if (rule51Term(schedule)) {
            problems.add("SCHEDU_51");
        }
        if (rule52RatePercent(schedule)) {
            problems.add("SCHEDU_52");
        }
        if (rule53Priority(schedule)) {
            problems.add("SCHEDU_53");
        }
        if (rule54Amount(schedule)) {
            problems.add("SCHEDU_54");
        }
        if (rule55LimitAmount(schedule)) {
            problems.add("SCHEDU_55");
        }
        if (rule56Score(schedule)) {
            problems.add("SCHEDU_56");
        }
        if (rule57Attempts(schedule)) {
            problems.add("SCHEDU_57");
        }
        if (rule58FeeAmount(schedule)) {
            problems.add("SCHEDU_58");
        }
        if (rule59Term(schedule)) {
            problems.add("SCHEDU_59");
        }
        if (rule60RatePercent(schedule)) {
            problems.add("SCHEDU_60");
        }
        if (rule61Priority(schedule)) {
            problems.add("SCHEDU_61");
        }
        if (rule62Amount(schedule)) {
            problems.add("SCHEDU_62");
        }
        if (rule63LimitAmount(schedule)) {
            problems.add("SCHEDU_63");
        }
        if (rule64Score(schedule)) {
            problems.add("SCHEDU_64");
        }
        if (rule65Attempts(schedule)) {
            problems.add("SCHEDU_65");
        }
        if (rule66FeeAmount(schedule)) {
            problems.add("SCHEDU_66");
        }
        if (rule67Term(schedule)) {
            problems.add("SCHEDU_67");
        }
        if (rule68RatePercent(schedule)) {
            problems.add("SCHEDU_68");
        }
        if (rule69Priority(schedule)) {
            problems.add("SCHEDU_69");
        }
        if (rule70Amount(schedule)) {
            problems.add("SCHEDU_70");
        }
        if (rule71LimitAmount(schedule)) {
            problems.add("SCHEDU_71");
        }
        if (rule72Score(schedule)) {
            problems.add("SCHEDU_72");
        }
        if (rule73Attempts(schedule)) {
            problems.add("SCHEDU_73");
        }
        if (rule74FeeAmount(schedule)) {
            problems.add("SCHEDU_74");
        }
        if (rule75Term(schedule)) {
            problems.add("SCHEDU_75");
        }
        if (rule76RatePercent(schedule)) {
            problems.add("SCHEDU_76");
        }
        if (rule77Priority(schedule)) {
            problems.add("SCHEDU_77");
        }
        if (rule78Amount(schedule)) {
            problems.add("SCHEDU_78");
        }
        if (rule79LimitAmount(schedule)) {
            problems.add("SCHEDU_79");
        }
        if (rule80Score(schedule)) {
            problems.add("SCHEDU_80");
        }
        if (rule81Attempts(schedule)) {
            problems.add("SCHEDU_81");
        }
        if (rule82FeeAmount(schedule)) {
            problems.add("SCHEDU_82");
        }
        if (rule83Term(schedule)) {
            problems.add("SCHEDU_83");
        }
        if (rule84RatePercent(schedule)) {
            problems.add("SCHEDU_84");
        }
        if (rule85Priority(schedule)) {
            problems.add("SCHEDU_85");
        }
        if (rule86Amount(schedule)) {
            problems.add("SCHEDU_86");
        }
        if (rule87LimitAmount(schedule)) {
            problems.add("SCHEDU_87");
        }
        if (rule88Score(schedule)) {
            problems.add("SCHEDU_88");
        }
        if (rule89Attempts(schedule)) {
            problems.add("SCHEDU_89");
        }
        if (rule90FeeAmount(schedule)) {
            problems.add("SCHEDU_90");
        }
        if (rule91Term(schedule)) {
            problems.add("SCHEDU_91");
        }
        if (rule92RatePercent(schedule)) {
            problems.add("SCHEDU_92");
        }
        if (rule93Priority(schedule)) {
            problems.add("SCHEDU_93");
        }
        if (rule94Amount(schedule)) {
            problems.add("SCHEDU_94");
        }
        if (rule95LimitAmount(schedule)) {
            problems.add("SCHEDU_95");
        }
        if (rule96Score(schedule)) {
            problems.add("SCHEDU_96");
        }
        if (rule97Attempts(schedule)) {
            problems.add("SCHEDU_97");
        }
        if (rule98FeeAmount(schedule)) {
            problems.add("SCHEDU_98");
        }
        return problems;
    }

    /** SCHEDU_01: attempts < 14. */
    boolean rule1Attempts(Schedule schedule) {
        return schedule.getAttempts() < 14;
    }

    /** SCHEDU_02: feeAmount > 500. */
    boolean rule2FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_03: term >= 8. */
    boolean rule3Term(Schedule schedule) {
        return schedule.getTerm() >= 8;
    }

    /** SCHEDU_04: ratePercent > 25.21. */
    boolean rule4RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("25.21")) > 0;
    }

    /** SCHEDU_05: priority >= 31. */
    boolean rule5Priority(Schedule schedule) {
        return schedule.getPriority() >= 31;
    }

    /** SCHEDU_06: amount < 25000. */
    boolean rule6Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_07: limitAmount < 250. */
    boolean rule7LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_08: score > 40. */
    boolean rule8Score(Schedule schedule) {
        return schedule.getScore() > 40;
    }

    /** SCHEDU_09: attempts < 36. */
    boolean rule9Attempts(Schedule schedule) {
        return schedule.getAttempts() < 36;
    }

    /** SCHEDU_10: feeAmount >= 10000. */
    boolean rule10FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_11: term > 12. */
    boolean rule11Term(Schedule schedule) {
        return schedule.getTerm() > 12;
    }

    /** SCHEDU_12: ratePercent < 22.61. */
    boolean rule12RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.61")) < 0;
    }

    /** SCHEDU_13: priority >= 12. */
    boolean rule13Priority(Schedule schedule) {
        return schedule.getPriority() >= 12;
    }

    /** SCHEDU_14: amount >= 1000. */
    boolean rule14Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_15: limitAmount > 25000. */
    boolean rule15LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_16: score < 14. */
    boolean rule16Score(Schedule schedule) {
        return schedule.getScore() < 14;
    }

    /** SCHEDU_17: attempts < 34. */
    boolean rule17Attempts(Schedule schedule) {
        return schedule.getAttempts() < 34;
    }

    /** SCHEDU_18: feeAmount < 5000. */
    boolean rule18FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_19: term < 6. */
    boolean rule19Term(Schedule schedule) {
        return schedule.getTerm() < 6;
    }

    /** SCHEDU_20: ratePercent >= 24.7. */
    boolean rule20RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("24.7")) >= 0;
    }

    /** SCHEDU_21: priority > 11. */
    boolean rule21Priority(Schedule schedule) {
        return schedule.getPriority() > 11;
    }

    /** SCHEDU_22: amount < 10000. */
    boolean rule22Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_23: limitAmount > 10000. */
    boolean rule23LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_24: score < 31. */
    boolean rule24Score(Schedule schedule) {
        return schedule.getScore() < 31;
    }

    /** SCHEDU_25: attempts > 17. */
    boolean rule25Attempts(Schedule schedule) {
        return schedule.getAttempts() > 17;
    }

    /** SCHEDU_26: feeAmount >= 250. */
    boolean rule26FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_27: term >= 7. */
    boolean rule27Term(Schedule schedule) {
        return schedule.getTerm() >= 7;
    }

    /** SCHEDU_28: ratePercent >= 1.0. */
    boolean rule28RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("1.0")) >= 0;
    }

    /** SCHEDU_29: priority < 25. */
    boolean rule29Priority(Schedule schedule) {
        return schedule.getPriority() < 25;
    }

    /** SCHEDU_30: amount > 1000. */
    boolean rule30Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SCHEDU_31: limitAmount < 10000. */
    boolean rule31LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_32: score > 31. */
    boolean rule32Score(Schedule schedule) {
        return schedule.getScore() > 31;
    }

    /** SCHEDU_33: attempts > 5. */
    boolean rule33Attempts(Schedule schedule) {
        return schedule.getAttempts() > 5;
    }

    /** SCHEDU_34: feeAmount > 500. */
    boolean rule34FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_35: term < 20. */
    boolean rule35Term(Schedule schedule) {
        return schedule.getTerm() < 20;
    }

    /** SCHEDU_36: ratePercent >= 13.06. */
    boolean rule36RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("13.06")) >= 0;
    }

    /** SCHEDU_37: priority > 37. */
    boolean rule37Priority(Schedule schedule) {
        return schedule.getPriority() > 37;
    }

    /** SCHEDU_38: amount < 25000. */
    boolean rule38Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_39: limitAmount >= 250. */
    boolean rule39LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_40: score >= 10. */
    boolean rule40Score(Schedule schedule) {
        return schedule.getScore() >= 10;
    }

    /** SCHEDU_41: attempts < 3. */
    boolean rule41Attempts(Schedule schedule) {
        return schedule.getAttempts() < 3;
    }

    /** SCHEDU_42: feeAmount < 2500. */
    boolean rule42FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_43: term > 19. */
    boolean rule43Term(Schedule schedule) {
        return schedule.getTerm() > 19;
    }

    /** SCHEDU_44: ratePercent < 12.77. */
    boolean rule44RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("12.77")) < 0;
    }

    /** SCHEDU_45: priority >= 15. */
    boolean rule45Priority(Schedule schedule) {
        return schedule.getPriority() >= 15;
    }

    /** SCHEDU_46: amount > 2500. */
    boolean rule46Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SCHEDU_47: limitAmount > 5000. */
    boolean rule47LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_48: score < 25. */
    boolean rule48Score(Schedule schedule) {
        return schedule.getScore() < 25;
    }

    /** SCHEDU_49: attempts >= 4. */
    boolean rule49Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 4;
    }

    /** SCHEDU_50: feeAmount > 5000. */
    boolean rule50FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_51: term > 7. */
    boolean rule51Term(Schedule schedule) {
        return schedule.getTerm() > 7;
    }

    /** SCHEDU_52: ratePercent < 13.5. */
    boolean rule52RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("13.5")) < 0;
    }

    /** SCHEDU_53: priority > 38. */
    boolean rule53Priority(Schedule schedule) {
        return schedule.getPriority() > 38;
    }

    /** SCHEDU_54: amount > 500. */
    boolean rule54Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_55: limitAmount < 250. */
    boolean rule55LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_56: score > 2. */
    boolean rule56Score(Schedule schedule) {
        return schedule.getScore() > 2;
    }

    /** SCHEDU_57: attempts >= 20. */
    boolean rule57Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 20;
    }

    /** SCHEDU_58: feeAmount >= 10000. */
    boolean rule58FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_59: term > 29. */
    boolean rule59Term(Schedule schedule) {
        return schedule.getTerm() > 29;
    }

    /** SCHEDU_60: ratePercent >= 11.71. */
    boolean rule60RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("11.71")) >= 0;
    }

    /** SCHEDU_61: priority < 13. */
    boolean rule61Priority(Schedule schedule) {
        return schedule.getPriority() < 13;
    }

    /** SCHEDU_62: amount < 500. */
    boolean rule62Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_63: limitAmount > 10000. */
    boolean rule63LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_64: score >= 31. */
    boolean rule64Score(Schedule schedule) {
        return schedule.getScore() >= 31;
    }

    /** SCHEDU_65: attempts >= 28. */
    boolean rule65Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 28;
    }

    /** SCHEDU_66: feeAmount < 1000. */
    boolean rule66FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_67: term > 2. */
    boolean rule67Term(Schedule schedule) {
        return schedule.getTerm() > 2;
    }

    /** SCHEDU_68: ratePercent >= 22.13. */
    boolean rule68RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.13")) >= 0;
    }

    /** SCHEDU_69: priority >= 4. */
    boolean rule69Priority(Schedule schedule) {
        return schedule.getPriority() >= 4;
    }

    /** SCHEDU_70: amount >= 500. */
    boolean rule70Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_71: limitAmount >= 250. */
    boolean rule71LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_72: score >= 25. */
    boolean rule72Score(Schedule schedule) {
        return schedule.getScore() >= 25;
    }

    /** SCHEDU_73: attempts < 31. */
    boolean rule73Attempts(Schedule schedule) {
        return schedule.getAttempts() < 31;
    }

    /** SCHEDU_74: feeAmount >= 2500. */
    boolean rule74FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_75: term >= 37. */
    boolean rule75Term(Schedule schedule) {
        return schedule.getTerm() >= 37;
    }

    /** SCHEDU_76: ratePercent >= 10.89. */
    boolean rule76RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("10.89")) >= 0;
    }

    /** SCHEDU_77: priority >= 3. */
    boolean rule77Priority(Schedule schedule) {
        return schedule.getPriority() >= 3;
    }

    /** SCHEDU_78: amount >= 25000. */
    boolean rule78Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_79: limitAmount < 25000. */
    boolean rule79LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_80: score > 4. */
    boolean rule80Score(Schedule schedule) {
        return schedule.getScore() > 4;
    }

    /** SCHEDU_81: attempts < 6. */
    boolean rule81Attempts(Schedule schedule) {
        return schedule.getAttempts() < 6;
    }

    /** SCHEDU_82: feeAmount < 250. */
    boolean rule82FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_83: term > 23. */
    boolean rule83Term(Schedule schedule) {
        return schedule.getTerm() > 23;
    }

    /** SCHEDU_84: ratePercent > 21.04. */
    boolean rule84RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("21.04")) > 0;
    }

    /** SCHEDU_85: priority >= 13. */
    boolean rule85Priority(Schedule schedule) {
        return schedule.getPriority() >= 13;
    }

    /** SCHEDU_86: amount >= 5000. */
    boolean rule86Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_87: limitAmount >= 10000. */
    boolean rule87LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_88: score > 16. */
    boolean rule88Score(Schedule schedule) {
        return schedule.getScore() > 16;
    }

    /** SCHEDU_89: attempts > 4. */
    boolean rule89Attempts(Schedule schedule) {
        return schedule.getAttempts() > 4;
    }

    /** SCHEDU_90: feeAmount < 250. */
    boolean rule90FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_91: term < 6. */
    boolean rule91Term(Schedule schedule) {
        return schedule.getTerm() < 6;
    }

    /** SCHEDU_92: ratePercent < 8.42. */
    boolean rule92RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("8.42")) < 0;
    }

    /** SCHEDU_93: priority >= 26. */
    boolean rule93Priority(Schedule schedule) {
        return schedule.getPriority() >= 26;
    }

    /** SCHEDU_94: amount > 25000. */
    boolean rule94Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_95: limitAmount >= 250. */
    boolean rule95LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_96: score > 29. */
    boolean rule96Score(Schedule schedule) {
        return schedule.getScore() > 29;
    }

    /** SCHEDU_97: attempts >= 26. */
    boolean rule97Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 26;
    }

    /** SCHEDU_98: feeAmount >= 25000. */
    boolean rule98FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}
