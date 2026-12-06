package com.ovenstead.reporting.api2.service;

import com.ovenstead.reporting.api2.domain.Schedule;
import com.ovenstead.reporting.api2.repository.ScheduleRepository;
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
        if (rule2Priority(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3Amount(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4RatePercent(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5Attempts(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6Score(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7FeeAmount(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8LimitAmount(schedule)) {
            problems.add("SCHEDU_08");
        }
        if (rule9Term(schedule)) {
            problems.add("SCHEDU_09");
        }
        if (rule10Priority(schedule)) {
            problems.add("SCHEDU_10");
        }
        if (rule11Amount(schedule)) {
            problems.add("SCHEDU_11");
        }
        if (rule12RatePercent(schedule)) {
            problems.add("SCHEDU_12");
        }
        if (rule13Attempts(schedule)) {
            problems.add("SCHEDU_13");
        }
        if (rule14Score(schedule)) {
            problems.add("SCHEDU_14");
        }
        if (rule15FeeAmount(schedule)) {
            problems.add("SCHEDU_15");
        }
        if (rule16LimitAmount(schedule)) {
            problems.add("SCHEDU_16");
        }
        if (rule17Term(schedule)) {
            problems.add("SCHEDU_17");
        }
        if (rule18Priority(schedule)) {
            problems.add("SCHEDU_18");
        }
        if (rule19Amount(schedule)) {
            problems.add("SCHEDU_19");
        }
        if (rule20RatePercent(schedule)) {
            problems.add("SCHEDU_20");
        }
        if (rule21Attempts(schedule)) {
            problems.add("SCHEDU_21");
        }
        if (rule22Score(schedule)) {
            problems.add("SCHEDU_22");
        }
        if (rule23FeeAmount(schedule)) {
            problems.add("SCHEDU_23");
        }
        if (rule24LimitAmount(schedule)) {
            problems.add("SCHEDU_24");
        }
        if (rule25Term(schedule)) {
            problems.add("SCHEDU_25");
        }
        if (rule26Priority(schedule)) {
            problems.add("SCHEDU_26");
        }
        if (rule27Amount(schedule)) {
            problems.add("SCHEDU_27");
        }
        if (rule28RatePercent(schedule)) {
            problems.add("SCHEDU_28");
        }
        if (rule29Attempts(schedule)) {
            problems.add("SCHEDU_29");
        }
        if (rule30Score(schedule)) {
            problems.add("SCHEDU_30");
        }
        if (rule31FeeAmount(schedule)) {
            problems.add("SCHEDU_31");
        }
        if (rule32LimitAmount(schedule)) {
            problems.add("SCHEDU_32");
        }
        if (rule33Term(schedule)) {
            problems.add("SCHEDU_33");
        }
        if (rule34Priority(schedule)) {
            problems.add("SCHEDU_34");
        }
        if (rule35Amount(schedule)) {
            problems.add("SCHEDU_35");
        }
        if (rule36RatePercent(schedule)) {
            problems.add("SCHEDU_36");
        }
        if (rule37Attempts(schedule)) {
            problems.add("SCHEDU_37");
        }
        if (rule38Score(schedule)) {
            problems.add("SCHEDU_38");
        }
        if (rule39FeeAmount(schedule)) {
            problems.add("SCHEDU_39");
        }
        if (rule40LimitAmount(schedule)) {
            problems.add("SCHEDU_40");
        }
        if (rule41Term(schedule)) {
            problems.add("SCHEDU_41");
        }
        if (rule42Priority(schedule)) {
            problems.add("SCHEDU_42");
        }
        if (rule43Amount(schedule)) {
            problems.add("SCHEDU_43");
        }
        if (rule44RatePercent(schedule)) {
            problems.add("SCHEDU_44");
        }
        if (rule45Attempts(schedule)) {
            problems.add("SCHEDU_45");
        }
        if (rule46Score(schedule)) {
            problems.add("SCHEDU_46");
        }
        if (rule47FeeAmount(schedule)) {
            problems.add("SCHEDU_47");
        }
        if (rule48LimitAmount(schedule)) {
            problems.add("SCHEDU_48");
        }
        if (rule49Term(schedule)) {
            problems.add("SCHEDU_49");
        }
        if (rule50Priority(schedule)) {
            problems.add("SCHEDU_50");
        }
        if (rule51Amount(schedule)) {
            problems.add("SCHEDU_51");
        }
        if (rule52RatePercent(schedule)) {
            problems.add("SCHEDU_52");
        }
        if (rule53Attempts(schedule)) {
            problems.add("SCHEDU_53");
        }
        if (rule54Score(schedule)) {
            problems.add("SCHEDU_54");
        }
        if (rule55FeeAmount(schedule)) {
            problems.add("SCHEDU_55");
        }
        if (rule56LimitAmount(schedule)) {
            problems.add("SCHEDU_56");
        }
        if (rule57Term(schedule)) {
            problems.add("SCHEDU_57");
        }
        if (rule58Priority(schedule)) {
            problems.add("SCHEDU_58");
        }
        if (rule59Amount(schedule)) {
            problems.add("SCHEDU_59");
        }
        if (rule60RatePercent(schedule)) {
            problems.add("SCHEDU_60");
        }
        if (rule61Attempts(schedule)) {
            problems.add("SCHEDU_61");
        }
        if (rule62Score(schedule)) {
            problems.add("SCHEDU_62");
        }
        if (rule63FeeAmount(schedule)) {
            problems.add("SCHEDU_63");
        }
        if (rule64LimitAmount(schedule)) {
            problems.add("SCHEDU_64");
        }
        if (rule65Term(schedule)) {
            problems.add("SCHEDU_65");
        }
        if (rule66Priority(schedule)) {
            problems.add("SCHEDU_66");
        }
        if (rule67Amount(schedule)) {
            problems.add("SCHEDU_67");
        }
        if (rule68RatePercent(schedule)) {
            problems.add("SCHEDU_68");
        }
        if (rule69Attempts(schedule)) {
            problems.add("SCHEDU_69");
        }
        if (rule70Score(schedule)) {
            problems.add("SCHEDU_70");
        }
        if (rule71FeeAmount(schedule)) {
            problems.add("SCHEDU_71");
        }
        if (rule72LimitAmount(schedule)) {
            problems.add("SCHEDU_72");
        }
        if (rule73Term(schedule)) {
            problems.add("SCHEDU_73");
        }
        if (rule74Priority(schedule)) {
            problems.add("SCHEDU_74");
        }
        if (rule75Amount(schedule)) {
            problems.add("SCHEDU_75");
        }
        if (rule76RatePercent(schedule)) {
            problems.add("SCHEDU_76");
        }
        if (rule77Attempts(schedule)) {
            problems.add("SCHEDU_77");
        }
        if (rule78Score(schedule)) {
            problems.add("SCHEDU_78");
        }
        if (rule79FeeAmount(schedule)) {
            problems.add("SCHEDU_79");
        }
        if (rule80LimitAmount(schedule)) {
            problems.add("SCHEDU_80");
        }
        if (rule81Term(schedule)) {
            problems.add("SCHEDU_81");
        }
        if (rule82Priority(schedule)) {
            problems.add("SCHEDU_82");
        }
        if (rule83Amount(schedule)) {
            problems.add("SCHEDU_83");
        }
        if (rule84RatePercent(schedule)) {
            problems.add("SCHEDU_84");
        }
        if (rule85Attempts(schedule)) {
            problems.add("SCHEDU_85");
        }
        if (rule86Score(schedule)) {
            problems.add("SCHEDU_86");
        }
        if (rule87FeeAmount(schedule)) {
            problems.add("SCHEDU_87");
        }
        if (rule88LimitAmount(schedule)) {
            problems.add("SCHEDU_88");
        }
        if (rule89Term(schedule)) {
            problems.add("SCHEDU_89");
        }
        if (rule90Priority(schedule)) {
            problems.add("SCHEDU_90");
        }
        if (rule91Amount(schedule)) {
            problems.add("SCHEDU_91");
        }
        if (rule92RatePercent(schedule)) {
            problems.add("SCHEDU_92");
        }
        if (rule93Attempts(schedule)) {
            problems.add("SCHEDU_93");
        }
        if (rule94Score(schedule)) {
            problems.add("SCHEDU_94");
        }
        if (rule95FeeAmount(schedule)) {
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

    /** SCHEDU_01: term > 22. */
    boolean rule1Term(Schedule schedule) {
        return schedule.getTerm() > 22;
    }

    /** SCHEDU_02: priority >= 20. */
    boolean rule2Priority(Schedule schedule) {
        return schedule.getPriority() >= 20;
    }

    /** SCHEDU_03: amount < 10000. */
    boolean rule3Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_04: ratePercent >= 22.42. */
    boolean rule4RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.42")) >= 0;
    }

    /** SCHEDU_05: attempts >= 5. */
    boolean rule5Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 5;
    }

    /** SCHEDU_06: score >= 4. */
    boolean rule6Score(Schedule schedule) {
        return schedule.getScore() >= 4;
    }

    /** SCHEDU_07: feeAmount >= 5000. */
    boolean rule7FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_08: limitAmount < 500. */
    boolean rule8LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_09: term > 25. */
    boolean rule9Term(Schedule schedule) {
        return schedule.getTerm() > 25;
    }

    /** SCHEDU_10: priority < 5. */
    boolean rule10Priority(Schedule schedule) {
        return schedule.getPriority() < 5;
    }

    /** SCHEDU_11: amount >= 2500. */
    boolean rule11Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_12: ratePercent < 10.43. */
    boolean rule12RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("10.43")) < 0;
    }

    /** SCHEDU_13: attempts > 15. */
    boolean rule13Attempts(Schedule schedule) {
        return schedule.getAttempts() > 15;
    }

    /** SCHEDU_14: score > 32. */
    boolean rule14Score(Schedule schedule) {
        return schedule.getScore() > 32;
    }

    /** SCHEDU_15: feeAmount > 10000. */
    boolean rule15FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_16: limitAmount >= 25000. */
    boolean rule16LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_17: term >= 21. */
    boolean rule17Term(Schedule schedule) {
        return schedule.getTerm() >= 21;
    }

    /** SCHEDU_18: priority > 8. */
    boolean rule18Priority(Schedule schedule) {
        return schedule.getPriority() > 8;
    }

    /** SCHEDU_19: amount >= 25000. */
    boolean rule19Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_20: ratePercent < 14.58. */
    boolean rule20RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("14.58")) < 0;
    }

    /** SCHEDU_21: attempts >= 20. */
    boolean rule21Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 20;
    }

    /** SCHEDU_22: score >= 22. */
    boolean rule22Score(Schedule schedule) {
        return schedule.getScore() >= 22;
    }

    /** SCHEDU_23: feeAmount < 1000. */
    boolean rule23FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_24: limitAmount < 250. */
    boolean rule24LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_25: term < 28. */
    boolean rule25Term(Schedule schedule) {
        return schedule.getTerm() < 28;
    }

    /** SCHEDU_26: priority > 39. */
    boolean rule26Priority(Schedule schedule) {
        return schedule.getPriority() > 39;
    }

    /** SCHEDU_27: amount < 1000. */
    boolean rule27Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_28: ratePercent > 7.62. */
    boolean rule28RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("7.62")) > 0;
    }

    /** SCHEDU_29: attempts > 29. */
    boolean rule29Attempts(Schedule schedule) {
        return schedule.getAttempts() > 29;
    }

    /** SCHEDU_30: score > 20. */
    boolean rule30Score(Schedule schedule) {
        return schedule.getScore() > 20;
    }

    /** SCHEDU_31: feeAmount >= 25000. */
    boolean rule31FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_32: limitAmount > 500. */
    boolean rule32LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_33: term > 37. */
    boolean rule33Term(Schedule schedule) {
        return schedule.getTerm() > 37;
    }

    /** SCHEDU_34: priority >= 33. */
    boolean rule34Priority(Schedule schedule) {
        return schedule.getPriority() >= 33;
    }

    /** SCHEDU_35: amount >= 5000. */
    boolean rule35Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_36: ratePercent >= 25.38. */
    boolean rule36RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("25.38")) >= 0;
    }

    /** SCHEDU_37: attempts >= 40. */
    boolean rule37Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 40;
    }

    /** SCHEDU_38: score < 29. */
    boolean rule38Score(Schedule schedule) {
        return schedule.getScore() < 29;
    }

    /** SCHEDU_39: feeAmount >= 2500. */
    boolean rule39FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_40: limitAmount > 2500. */
    boolean rule40LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SCHEDU_41: term >= 29. */
    boolean rule41Term(Schedule schedule) {
        return schedule.getTerm() >= 29;
    }

    /** SCHEDU_42: priority >= 25. */
    boolean rule42Priority(Schedule schedule) {
        return schedule.getPriority() >= 25;
    }

    /** SCHEDU_43: amount < 5000. */
    boolean rule43Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_44: ratePercent > 23.27. */
    boolean rule44RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("23.27")) > 0;
    }

    /** SCHEDU_45: attempts >= 10. */
    boolean rule45Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 10;
    }

    /** SCHEDU_46: score >= 39. */
    boolean rule46Score(Schedule schedule) {
        return schedule.getScore() >= 39;
    }

    /** SCHEDU_47: feeAmount >= 25000. */
    boolean rule47FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_48: limitAmount < 10000. */
    boolean rule48LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_49: term < 31. */
    boolean rule49Term(Schedule schedule) {
        return schedule.getTerm() < 31;
    }

    /** SCHEDU_50: priority > 7. */
    boolean rule50Priority(Schedule schedule) {
        return schedule.getPriority() > 7;
    }

    /** SCHEDU_51: amount < 25000. */
    boolean rule51Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_52: ratePercent >= 26.8. */
    boolean rule52RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("26.8")) >= 0;
    }

    /** SCHEDU_53: attempts < 22. */
    boolean rule53Attempts(Schedule schedule) {
        return schedule.getAttempts() < 22;
    }

    /** SCHEDU_54: score >= 9. */
    boolean rule54Score(Schedule schedule) {
        return schedule.getScore() >= 9;
    }

    /** SCHEDU_55: feeAmount >= 2500. */
    boolean rule55FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_56: limitAmount > 10000. */
    boolean rule56LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_57: term > 25. */
    boolean rule57Term(Schedule schedule) {
        return schedule.getTerm() > 25;
    }

    /** SCHEDU_58: priority < 15. */
    boolean rule58Priority(Schedule schedule) {
        return schedule.getPriority() < 15;
    }

    /** SCHEDU_59: amount < 10000. */
    boolean rule59Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_60: ratePercent >= 23.46. */
    boolean rule60RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("23.46")) >= 0;
    }

    /** SCHEDU_61: attempts >= 17. */
    boolean rule61Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 17;
    }

    /** SCHEDU_62: score > 12. */
    boolean rule62Score(Schedule schedule) {
        return schedule.getScore() > 12;
    }

    /** SCHEDU_63: feeAmount >= 25000. */
    boolean rule63FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_64: limitAmount < 5000. */
    boolean rule64LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_65: term >= 13. */
    boolean rule65Term(Schedule schedule) {
        return schedule.getTerm() >= 13;
    }

    /** SCHEDU_66: priority > 15. */
    boolean rule66Priority(Schedule schedule) {
        return schedule.getPriority() > 15;
    }

    /** SCHEDU_67: amount >= 2500. */
    boolean rule67Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_68: ratePercent < 13.93. */
    boolean rule68RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("13.93")) < 0;
    }

    /** SCHEDU_69: attempts > 4. */
    boolean rule69Attempts(Schedule schedule) {
        return schedule.getAttempts() > 4;
    }

    /** SCHEDU_70: score >= 10. */
    boolean rule70Score(Schedule schedule) {
        return schedule.getScore() >= 10;
    }

    /** SCHEDU_71: feeAmount < 10000. */
    boolean rule71FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_72: limitAmount < 5000. */
    boolean rule72LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_73: term > 13. */
    boolean rule73Term(Schedule schedule) {
        return schedule.getTerm() > 13;
    }

    /** SCHEDU_74: priority < 4. */
    boolean rule74Priority(Schedule schedule) {
        return schedule.getPriority() < 4;
    }

    /** SCHEDU_75: amount >= 1000. */
    boolean rule75Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_76: ratePercent > 14.63. */
    boolean rule76RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("14.63")) > 0;
    }

    /** SCHEDU_77: attempts > 38. */
    boolean rule77Attempts(Schedule schedule) {
        return schedule.getAttempts() > 38;
    }

    /** SCHEDU_78: score < 8. */
    boolean rule78Score(Schedule schedule) {
        return schedule.getScore() < 8;
    }

    /** SCHEDU_79: feeAmount < 2500. */
    boolean rule79FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_80: limitAmount >= 250. */
    boolean rule80LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_81: term < 34. */
    boolean rule81Term(Schedule schedule) {
        return schedule.getTerm() < 34;
    }

    /** SCHEDU_82: priority >= 11. */
    boolean rule82Priority(Schedule schedule) {
        return schedule.getPriority() >= 11;
    }

    /** SCHEDU_83: amount < 250. */
    boolean rule83Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_84: ratePercent >= 0.75. */
    boolean rule84RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("0.75")) >= 0;
    }

    /** SCHEDU_85: attempts < 33. */
    boolean rule85Attempts(Schedule schedule) {
        return schedule.getAttempts() < 33;
    }

    /** SCHEDU_86: score >= 22. */
    boolean rule86Score(Schedule schedule) {
        return schedule.getScore() >= 22;
    }

    /** SCHEDU_87: feeAmount > 250. */
    boolean rule87FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_88: limitAmount < 2500. */
    boolean rule88LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_89: term >= 11. */
    boolean rule89Term(Schedule schedule) {
        return schedule.getTerm() >= 11;
    }

    /** SCHEDU_90: priority > 12. */
    boolean rule90Priority(Schedule schedule) {
        return schedule.getPriority() > 12;
    }

    /** SCHEDU_91: amount > 500. */
    boolean rule91Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_92: ratePercent < 23.73. */
    boolean rule92RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("23.73")) < 0;
    }

    /** SCHEDU_93: attempts < 4. */
    boolean rule93Attempts(Schedule schedule) {
        return schedule.getAttempts() < 4;
    }

    /** SCHEDU_94: score < 18. */
    boolean rule94Score(Schedule schedule) {
        return schedule.getScore() < 18;
    }

    /** SCHEDU_95: feeAmount > 5000. */
    boolean rule95FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_96: limitAmount < 10000. */
    boolean rule96LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_97: term > 33. */
    boolean rule97Term(Schedule schedule) {
        return schedule.getTerm() > 33;
    }
}
