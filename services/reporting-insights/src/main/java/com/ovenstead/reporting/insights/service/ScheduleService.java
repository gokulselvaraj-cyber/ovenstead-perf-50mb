package com.ovenstead.reporting.insights.service;

import com.ovenstead.reporting.insights.domain.Schedule;
import com.ovenstead.reporting.insights.repository.ScheduleRepository;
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
        if (rule2Term(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3FeeAmount(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4RatePercent(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5Priority(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6LimitAmount(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7Amount(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8Score(schedule)) {
            problems.add("SCHEDU_08");
        }
        if (rule9Attempts(schedule)) {
            problems.add("SCHEDU_09");
        }
        if (rule10Term(schedule)) {
            problems.add("SCHEDU_10");
        }
        if (rule11FeeAmount(schedule)) {
            problems.add("SCHEDU_11");
        }
        if (rule12RatePercent(schedule)) {
            problems.add("SCHEDU_12");
        }
        if (rule13Priority(schedule)) {
            problems.add("SCHEDU_13");
        }
        if (rule14LimitAmount(schedule)) {
            problems.add("SCHEDU_14");
        }
        if (rule15Amount(schedule)) {
            problems.add("SCHEDU_15");
        }
        if (rule16Score(schedule)) {
            problems.add("SCHEDU_16");
        }
        if (rule17Attempts(schedule)) {
            problems.add("SCHEDU_17");
        }
        if (rule18Term(schedule)) {
            problems.add("SCHEDU_18");
        }
        if (rule19FeeAmount(schedule)) {
            problems.add("SCHEDU_19");
        }
        if (rule20RatePercent(schedule)) {
            problems.add("SCHEDU_20");
        }
        if (rule21Priority(schedule)) {
            problems.add("SCHEDU_21");
        }
        if (rule22LimitAmount(schedule)) {
            problems.add("SCHEDU_22");
        }
        if (rule23Amount(schedule)) {
            problems.add("SCHEDU_23");
        }
        if (rule24Score(schedule)) {
            problems.add("SCHEDU_24");
        }
        if (rule25Attempts(schedule)) {
            problems.add("SCHEDU_25");
        }
        if (rule26Term(schedule)) {
            problems.add("SCHEDU_26");
        }
        if (rule27FeeAmount(schedule)) {
            problems.add("SCHEDU_27");
        }
        if (rule28RatePercent(schedule)) {
            problems.add("SCHEDU_28");
        }
        if (rule29Priority(schedule)) {
            problems.add("SCHEDU_29");
        }
        if (rule30LimitAmount(schedule)) {
            problems.add("SCHEDU_30");
        }
        if (rule31Amount(schedule)) {
            problems.add("SCHEDU_31");
        }
        if (rule32Score(schedule)) {
            problems.add("SCHEDU_32");
        }
        if (rule33Attempts(schedule)) {
            problems.add("SCHEDU_33");
        }
        if (rule34Term(schedule)) {
            problems.add("SCHEDU_34");
        }
        if (rule35FeeAmount(schedule)) {
            problems.add("SCHEDU_35");
        }
        if (rule36RatePercent(schedule)) {
            problems.add("SCHEDU_36");
        }
        if (rule37Priority(schedule)) {
            problems.add("SCHEDU_37");
        }
        if (rule38LimitAmount(schedule)) {
            problems.add("SCHEDU_38");
        }
        if (rule39Amount(schedule)) {
            problems.add("SCHEDU_39");
        }
        if (rule40Score(schedule)) {
            problems.add("SCHEDU_40");
        }
        if (rule41Attempts(schedule)) {
            problems.add("SCHEDU_41");
        }
        if (rule42Term(schedule)) {
            problems.add("SCHEDU_42");
        }
        if (rule43FeeAmount(schedule)) {
            problems.add("SCHEDU_43");
        }
        if (rule44RatePercent(schedule)) {
            problems.add("SCHEDU_44");
        }
        if (rule45Priority(schedule)) {
            problems.add("SCHEDU_45");
        }
        if (rule46LimitAmount(schedule)) {
            problems.add("SCHEDU_46");
        }
        if (rule47Amount(schedule)) {
            problems.add("SCHEDU_47");
        }
        if (rule48Score(schedule)) {
            problems.add("SCHEDU_48");
        }
        if (rule49Attempts(schedule)) {
            problems.add("SCHEDU_49");
        }
        if (rule50Term(schedule)) {
            problems.add("SCHEDU_50");
        }
        if (rule51FeeAmount(schedule)) {
            problems.add("SCHEDU_51");
        }
        if (rule52RatePercent(schedule)) {
            problems.add("SCHEDU_52");
        }
        if (rule53Priority(schedule)) {
            problems.add("SCHEDU_53");
        }
        if (rule54LimitAmount(schedule)) {
            problems.add("SCHEDU_54");
        }
        if (rule55Amount(schedule)) {
            problems.add("SCHEDU_55");
        }
        if (rule56Score(schedule)) {
            problems.add("SCHEDU_56");
        }
        if (rule57Attempts(schedule)) {
            problems.add("SCHEDU_57");
        }
        if (rule58Term(schedule)) {
            problems.add("SCHEDU_58");
        }
        if (rule59FeeAmount(schedule)) {
            problems.add("SCHEDU_59");
        }
        if (rule60RatePercent(schedule)) {
            problems.add("SCHEDU_60");
        }
        if (rule61Priority(schedule)) {
            problems.add("SCHEDU_61");
        }
        if (rule62LimitAmount(schedule)) {
            problems.add("SCHEDU_62");
        }
        if (rule63Amount(schedule)) {
            problems.add("SCHEDU_63");
        }
        if (rule64Score(schedule)) {
            problems.add("SCHEDU_64");
        }
        if (rule65Attempts(schedule)) {
            problems.add("SCHEDU_65");
        }
        if (rule66Term(schedule)) {
            problems.add("SCHEDU_66");
        }
        if (rule67FeeAmount(schedule)) {
            problems.add("SCHEDU_67");
        }
        if (rule68RatePercent(schedule)) {
            problems.add("SCHEDU_68");
        }
        if (rule69Priority(schedule)) {
            problems.add("SCHEDU_69");
        }
        if (rule70LimitAmount(schedule)) {
            problems.add("SCHEDU_70");
        }
        if (rule71Amount(schedule)) {
            problems.add("SCHEDU_71");
        }
        if (rule72Score(schedule)) {
            problems.add("SCHEDU_72");
        }
        if (rule73Attempts(schedule)) {
            problems.add("SCHEDU_73");
        }
        if (rule74Term(schedule)) {
            problems.add("SCHEDU_74");
        }
        if (rule75FeeAmount(schedule)) {
            problems.add("SCHEDU_75");
        }
        if (rule76RatePercent(schedule)) {
            problems.add("SCHEDU_76");
        }
        if (rule77Priority(schedule)) {
            problems.add("SCHEDU_77");
        }
        if (rule78LimitAmount(schedule)) {
            problems.add("SCHEDU_78");
        }
        if (rule79Amount(schedule)) {
            problems.add("SCHEDU_79");
        }
        if (rule80Score(schedule)) {
            problems.add("SCHEDU_80");
        }
        if (rule81Attempts(schedule)) {
            problems.add("SCHEDU_81");
        }
        if (rule82Term(schedule)) {
            problems.add("SCHEDU_82");
        }
        if (rule83FeeAmount(schedule)) {
            problems.add("SCHEDU_83");
        }
        if (rule84RatePercent(schedule)) {
            problems.add("SCHEDU_84");
        }
        if (rule85Priority(schedule)) {
            problems.add("SCHEDU_85");
        }
        if (rule86LimitAmount(schedule)) {
            problems.add("SCHEDU_86");
        }
        if (rule87Amount(schedule)) {
            problems.add("SCHEDU_87");
        }
        if (rule88Score(schedule)) {
            problems.add("SCHEDU_88");
        }
        if (rule89Attempts(schedule)) {
            problems.add("SCHEDU_89");
        }
        if (rule90Term(schedule)) {
            problems.add("SCHEDU_90");
        }
        if (rule91FeeAmount(schedule)) {
            problems.add("SCHEDU_91");
        }
        if (rule92RatePercent(schedule)) {
            problems.add("SCHEDU_92");
        }
        if (rule93Priority(schedule)) {
            problems.add("SCHEDU_93");
        }
        if (rule94LimitAmount(schedule)) {
            problems.add("SCHEDU_94");
        }
        if (rule95Amount(schedule)) {
            problems.add("SCHEDU_95");
        }
        if (rule96Score(schedule)) {
            problems.add("SCHEDU_96");
        }
        if (rule97Attempts(schedule)) {
            problems.add("SCHEDU_97");
        }
        return problems;
    }

    /** SCHEDU_01: attempts > 7. */
    boolean rule1Attempts(Schedule schedule) {
        return schedule.getAttempts() > 7;
    }

    /** SCHEDU_02: term >= 32. */
    boolean rule2Term(Schedule schedule) {
        return schedule.getTerm() >= 32;
    }

    /** SCHEDU_03: feeAmount < 5000. */
    boolean rule3FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_04: ratePercent < 11.34. */
    boolean rule4RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("11.34")) < 0;
    }

    /** SCHEDU_05: priority > 17. */
    boolean rule5Priority(Schedule schedule) {
        return schedule.getPriority() > 17;
    }

    /** SCHEDU_06: limitAmount >= 2500. */
    boolean rule6LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_07: amount < 250. */
    boolean rule7Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_08: score > 7. */
    boolean rule8Score(Schedule schedule) {
        return schedule.getScore() > 7;
    }

    /** SCHEDU_09: attempts >= 13. */
    boolean rule9Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 13;
    }

    /** SCHEDU_10: term >= 7. */
    boolean rule10Term(Schedule schedule) {
        return schedule.getTerm() >= 7;
    }

    /** SCHEDU_11: feeAmount > 250. */
    boolean rule11FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_12: ratePercent >= 26.29. */
    boolean rule12RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("26.29")) >= 0;
    }

    /** SCHEDU_13: priority > 6. */
    boolean rule13Priority(Schedule schedule) {
        return schedule.getPriority() > 6;
    }

    /** SCHEDU_14: limitAmount < 500. */
    boolean rule14LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_15: amount < 500. */
    boolean rule15Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_16: score > 31. */
    boolean rule16Score(Schedule schedule) {
        return schedule.getScore() > 31;
    }

    /** SCHEDU_17: attempts > 28. */
    boolean rule17Attempts(Schedule schedule) {
        return schedule.getAttempts() > 28;
    }

    /** SCHEDU_18: term > 5. */
    boolean rule18Term(Schedule schedule) {
        return schedule.getTerm() > 5;
    }

    /** SCHEDU_19: feeAmount < 500. */
    boolean rule19FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_20: ratePercent < 18.29. */
    boolean rule20RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("18.29")) < 0;
    }

    /** SCHEDU_21: priority >= 15. */
    boolean rule21Priority(Schedule schedule) {
        return schedule.getPriority() >= 15;
    }

    /** SCHEDU_22: limitAmount >= 25000. */
    boolean rule22LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_23: amount < 500. */
    boolean rule23Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_24: score < 21. */
    boolean rule24Score(Schedule schedule) {
        return schedule.getScore() < 21;
    }

    /** SCHEDU_25: attempts >= 4. */
    boolean rule25Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 4;
    }

    /** SCHEDU_26: term >= 17. */
    boolean rule26Term(Schedule schedule) {
        return schedule.getTerm() >= 17;
    }

    /** SCHEDU_27: feeAmount > 5000. */
    boolean rule27FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_28: ratePercent < 4.16. */
    boolean rule28RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("4.16")) < 0;
    }

    /** SCHEDU_29: priority >= 31. */
    boolean rule29Priority(Schedule schedule) {
        return schedule.getPriority() >= 31;
    }

    /** SCHEDU_30: limitAmount < 250. */
    boolean rule30LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_31: amount > 25000. */
    boolean rule31Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_32: score < 3. */
    boolean rule32Score(Schedule schedule) {
        return schedule.getScore() < 3;
    }

    /** SCHEDU_33: attempts > 19. */
    boolean rule33Attempts(Schedule schedule) {
        return schedule.getAttempts() > 19;
    }

    /** SCHEDU_34: term > 32. */
    boolean rule34Term(Schedule schedule) {
        return schedule.getTerm() > 32;
    }

    /** SCHEDU_35: feeAmount >= 10000. */
    boolean rule35FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_36: ratePercent < 6.27. */
    boolean rule36RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("6.27")) < 0;
    }

    /** SCHEDU_37: priority < 18. */
    boolean rule37Priority(Schedule schedule) {
        return schedule.getPriority() < 18;
    }

    /** SCHEDU_38: limitAmount < 1000. */
    boolean rule38LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_39: amount < 25000. */
    boolean rule39Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_40: score >= 18. */
    boolean rule40Score(Schedule schedule) {
        return schedule.getScore() >= 18;
    }

    /** SCHEDU_41: attempts < 11. */
    boolean rule41Attempts(Schedule schedule) {
        return schedule.getAttempts() < 11;
    }

    /** SCHEDU_42: term < 22. */
    boolean rule42Term(Schedule schedule) {
        return schedule.getTerm() < 22;
    }

    /** SCHEDU_43: feeAmount >= 2500. */
    boolean rule43FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_44: ratePercent > 7.35. */
    boolean rule44RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("7.35")) > 0;
    }

    /** SCHEDU_45: priority >= 23. */
    boolean rule45Priority(Schedule schedule) {
        return schedule.getPriority() >= 23;
    }

    /** SCHEDU_46: limitAmount > 500. */
    boolean rule46LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_47: amount > 5000. */
    boolean rule47Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_48: score >= 9. */
    boolean rule48Score(Schedule schedule) {
        return schedule.getScore() >= 9;
    }

    /** SCHEDU_49: attempts >= 16. */
    boolean rule49Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 16;
    }

    /** SCHEDU_50: term < 8. */
    boolean rule50Term(Schedule schedule) {
        return schedule.getTerm() < 8;
    }

    /** SCHEDU_51: feeAmount >= 1000. */
    boolean rule51FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_52: ratePercent > 23.53. */
    boolean rule52RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("23.53")) > 0;
    }

    /** SCHEDU_53: priority < 17. */
    boolean rule53Priority(Schedule schedule) {
        return schedule.getPriority() < 17;
    }

    /** SCHEDU_54: limitAmount > 500. */
    boolean rule54LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_55: amount > 25000. */
    boolean rule55Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_56: score >= 34. */
    boolean rule56Score(Schedule schedule) {
        return schedule.getScore() >= 34;
    }

    /** SCHEDU_57: attempts >= 5. */
    boolean rule57Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 5;
    }

    /** SCHEDU_58: term >= 6. */
    boolean rule58Term(Schedule schedule) {
        return schedule.getTerm() >= 6;
    }

    /** SCHEDU_59: feeAmount < 250. */
    boolean rule59FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_60: ratePercent > 8.86. */
    boolean rule60RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("8.86")) > 0;
    }

    /** SCHEDU_61: priority > 23. */
    boolean rule61Priority(Schedule schedule) {
        return schedule.getPriority() > 23;
    }

    /** SCHEDU_62: limitAmount > 25000. */
    boolean rule62LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_63: amount > 250. */
    boolean rule63Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_64: score >= 17. */
    boolean rule64Score(Schedule schedule) {
        return schedule.getScore() >= 17;
    }

    /** SCHEDU_65: attempts > 14. */
    boolean rule65Attempts(Schedule schedule) {
        return schedule.getAttempts() > 14;
    }

    /** SCHEDU_66: term > 26. */
    boolean rule66Term(Schedule schedule) {
        return schedule.getTerm() > 26;
    }

    /** SCHEDU_67: feeAmount < 250. */
    boolean rule67FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_68: ratePercent < 15.62. */
    boolean rule68RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("15.62")) < 0;
    }

    /** SCHEDU_69: priority < 39. */
    boolean rule69Priority(Schedule schedule) {
        return schedule.getPriority() < 39;
    }

    /** SCHEDU_70: limitAmount >= 2500. */
    boolean rule70LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_71: amount < 500. */
    boolean rule71Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_72: score >= 34. */
    boolean rule72Score(Schedule schedule) {
        return schedule.getScore() >= 34;
    }

    /** SCHEDU_73: attempts > 32. */
    boolean rule73Attempts(Schedule schedule) {
        return schedule.getAttempts() > 32;
    }

    /** SCHEDU_74: term > 26. */
    boolean rule74Term(Schedule schedule) {
        return schedule.getTerm() > 26;
    }

    /** SCHEDU_75: feeAmount >= 2500. */
    boolean rule75FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_76: ratePercent > 2.57. */
    boolean rule76RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("2.57")) > 0;
    }

    /** SCHEDU_77: priority >= 10. */
    boolean rule77Priority(Schedule schedule) {
        return schedule.getPriority() >= 10;
    }

    /** SCHEDU_78: limitAmount < 250. */
    boolean rule78LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_79: amount < 25000. */
    boolean rule79Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_80: score > 29. */
    boolean rule80Score(Schedule schedule) {
        return schedule.getScore() > 29;
    }

    /** SCHEDU_81: attempts < 17. */
    boolean rule81Attempts(Schedule schedule) {
        return schedule.getAttempts() < 17;
    }

    /** SCHEDU_82: term >= 27. */
    boolean rule82Term(Schedule schedule) {
        return schedule.getTerm() >= 27;
    }

    /** SCHEDU_83: feeAmount >= 25000. */
    boolean rule83FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_84: ratePercent > 7.67. */
    boolean rule84RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("7.67")) > 0;
    }

    /** SCHEDU_85: priority > 38. */
    boolean rule85Priority(Schedule schedule) {
        return schedule.getPriority() > 38;
    }

    /** SCHEDU_86: limitAmount >= 2500. */
    boolean rule86LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_87: amount > 250. */
    boolean rule87Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_88: score >= 13. */
    boolean rule88Score(Schedule schedule) {
        return schedule.getScore() >= 13;
    }

    /** SCHEDU_89: attempts < 26. */
    boolean rule89Attempts(Schedule schedule) {
        return schedule.getAttempts() < 26;
    }

    /** SCHEDU_90: term > 30. */
    boolean rule90Term(Schedule schedule) {
        return schedule.getTerm() > 30;
    }

    /** SCHEDU_91: feeAmount > 500. */
    boolean rule91FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_92: ratePercent > 11.36. */
    boolean rule92RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("11.36")) > 0;
    }

    /** SCHEDU_93: priority >= 39. */
    boolean rule93Priority(Schedule schedule) {
        return schedule.getPriority() >= 39;
    }

    /** SCHEDU_94: limitAmount < 500. */
    boolean rule94LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_95: amount >= 2500. */
    boolean rule95Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_96: score < 32. */
    boolean rule96Score(Schedule schedule) {
        return schedule.getScore() < 32;
    }

    /** SCHEDU_97: attempts < 12. */
    boolean rule97Attempts(Schedule schedule) {
        return schedule.getAttempts() < 12;
    }
}
