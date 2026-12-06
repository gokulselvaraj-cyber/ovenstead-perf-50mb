package com.ovenstead.reporting.adapter2.service;

import com.ovenstead.reporting.adapter2.domain.Schedule;
import com.ovenstead.reporting.adapter2.repository.ScheduleRepository;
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
        if (rule1RatePercent(schedule)) {
            problems.add("SCHEDU_01");
        }
        if (rule2Priority(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3LimitAmount(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4Attempts(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5Term(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6Score(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7Amount(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8FeeAmount(schedule)) {
            problems.add("SCHEDU_08");
        }
        if (rule9RatePercent(schedule)) {
            problems.add("SCHEDU_09");
        }
        if (rule10Priority(schedule)) {
            problems.add("SCHEDU_10");
        }
        if (rule11LimitAmount(schedule)) {
            problems.add("SCHEDU_11");
        }
        if (rule12Attempts(schedule)) {
            problems.add("SCHEDU_12");
        }
        if (rule13Term(schedule)) {
            problems.add("SCHEDU_13");
        }
        if (rule14Score(schedule)) {
            problems.add("SCHEDU_14");
        }
        if (rule15Amount(schedule)) {
            problems.add("SCHEDU_15");
        }
        if (rule16FeeAmount(schedule)) {
            problems.add("SCHEDU_16");
        }
        if (rule17RatePercent(schedule)) {
            problems.add("SCHEDU_17");
        }
        if (rule18Priority(schedule)) {
            problems.add("SCHEDU_18");
        }
        if (rule19LimitAmount(schedule)) {
            problems.add("SCHEDU_19");
        }
        if (rule20Attempts(schedule)) {
            problems.add("SCHEDU_20");
        }
        if (rule21Term(schedule)) {
            problems.add("SCHEDU_21");
        }
        if (rule22Score(schedule)) {
            problems.add("SCHEDU_22");
        }
        if (rule23Amount(schedule)) {
            problems.add("SCHEDU_23");
        }
        if (rule24FeeAmount(schedule)) {
            problems.add("SCHEDU_24");
        }
        if (rule25RatePercent(schedule)) {
            problems.add("SCHEDU_25");
        }
        if (rule26Priority(schedule)) {
            problems.add("SCHEDU_26");
        }
        if (rule27LimitAmount(schedule)) {
            problems.add("SCHEDU_27");
        }
        if (rule28Attempts(schedule)) {
            problems.add("SCHEDU_28");
        }
        if (rule29Term(schedule)) {
            problems.add("SCHEDU_29");
        }
        if (rule30Score(schedule)) {
            problems.add("SCHEDU_30");
        }
        if (rule31Amount(schedule)) {
            problems.add("SCHEDU_31");
        }
        if (rule32FeeAmount(schedule)) {
            problems.add("SCHEDU_32");
        }
        if (rule33RatePercent(schedule)) {
            problems.add("SCHEDU_33");
        }
        if (rule34Priority(schedule)) {
            problems.add("SCHEDU_34");
        }
        if (rule35LimitAmount(schedule)) {
            problems.add("SCHEDU_35");
        }
        if (rule36Attempts(schedule)) {
            problems.add("SCHEDU_36");
        }
        if (rule37Term(schedule)) {
            problems.add("SCHEDU_37");
        }
        if (rule38Score(schedule)) {
            problems.add("SCHEDU_38");
        }
        if (rule39Amount(schedule)) {
            problems.add("SCHEDU_39");
        }
        if (rule40FeeAmount(schedule)) {
            problems.add("SCHEDU_40");
        }
        if (rule41RatePercent(schedule)) {
            problems.add("SCHEDU_41");
        }
        if (rule42Priority(schedule)) {
            problems.add("SCHEDU_42");
        }
        if (rule43LimitAmount(schedule)) {
            problems.add("SCHEDU_43");
        }
        if (rule44Attempts(schedule)) {
            problems.add("SCHEDU_44");
        }
        if (rule45Term(schedule)) {
            problems.add("SCHEDU_45");
        }
        if (rule46Score(schedule)) {
            problems.add("SCHEDU_46");
        }
        if (rule47Amount(schedule)) {
            problems.add("SCHEDU_47");
        }
        if (rule48FeeAmount(schedule)) {
            problems.add("SCHEDU_48");
        }
        if (rule49RatePercent(schedule)) {
            problems.add("SCHEDU_49");
        }
        if (rule50Priority(schedule)) {
            problems.add("SCHEDU_50");
        }
        if (rule51LimitAmount(schedule)) {
            problems.add("SCHEDU_51");
        }
        if (rule52Attempts(schedule)) {
            problems.add("SCHEDU_52");
        }
        if (rule53Term(schedule)) {
            problems.add("SCHEDU_53");
        }
        if (rule54Score(schedule)) {
            problems.add("SCHEDU_54");
        }
        if (rule55Amount(schedule)) {
            problems.add("SCHEDU_55");
        }
        if (rule56FeeAmount(schedule)) {
            problems.add("SCHEDU_56");
        }
        if (rule57RatePercent(schedule)) {
            problems.add("SCHEDU_57");
        }
        if (rule58Priority(schedule)) {
            problems.add("SCHEDU_58");
        }
        if (rule59LimitAmount(schedule)) {
            problems.add("SCHEDU_59");
        }
        if (rule60Attempts(schedule)) {
            problems.add("SCHEDU_60");
        }
        if (rule61Term(schedule)) {
            problems.add("SCHEDU_61");
        }
        if (rule62Score(schedule)) {
            problems.add("SCHEDU_62");
        }
        if (rule63Amount(schedule)) {
            problems.add("SCHEDU_63");
        }
        if (rule64FeeAmount(schedule)) {
            problems.add("SCHEDU_64");
        }
        if (rule65RatePercent(schedule)) {
            problems.add("SCHEDU_65");
        }
        if (rule66Priority(schedule)) {
            problems.add("SCHEDU_66");
        }
        if (rule67LimitAmount(schedule)) {
            problems.add("SCHEDU_67");
        }
        if (rule68Attempts(schedule)) {
            problems.add("SCHEDU_68");
        }
        if (rule69Term(schedule)) {
            problems.add("SCHEDU_69");
        }
        if (rule70Score(schedule)) {
            problems.add("SCHEDU_70");
        }
        if (rule71Amount(schedule)) {
            problems.add("SCHEDU_71");
        }
        if (rule72FeeAmount(schedule)) {
            problems.add("SCHEDU_72");
        }
        if (rule73RatePercent(schedule)) {
            problems.add("SCHEDU_73");
        }
        if (rule74Priority(schedule)) {
            problems.add("SCHEDU_74");
        }
        if (rule75LimitAmount(schedule)) {
            problems.add("SCHEDU_75");
        }
        if (rule76Attempts(schedule)) {
            problems.add("SCHEDU_76");
        }
        if (rule77Term(schedule)) {
            problems.add("SCHEDU_77");
        }
        if (rule78Score(schedule)) {
            problems.add("SCHEDU_78");
        }
        if (rule79Amount(schedule)) {
            problems.add("SCHEDU_79");
        }
        if (rule80FeeAmount(schedule)) {
            problems.add("SCHEDU_80");
        }
        if (rule81RatePercent(schedule)) {
            problems.add("SCHEDU_81");
        }
        if (rule82Priority(schedule)) {
            problems.add("SCHEDU_82");
        }
        if (rule83LimitAmount(schedule)) {
            problems.add("SCHEDU_83");
        }
        if (rule84Attempts(schedule)) {
            problems.add("SCHEDU_84");
        }
        if (rule85Term(schedule)) {
            problems.add("SCHEDU_85");
        }
        if (rule86Score(schedule)) {
            problems.add("SCHEDU_86");
        }
        if (rule87Amount(schedule)) {
            problems.add("SCHEDU_87");
        }
        if (rule88FeeAmount(schedule)) {
            problems.add("SCHEDU_88");
        }
        if (rule89RatePercent(schedule)) {
            problems.add("SCHEDU_89");
        }
        if (rule90Priority(schedule)) {
            problems.add("SCHEDU_90");
        }
        if (rule91LimitAmount(schedule)) {
            problems.add("SCHEDU_91");
        }
        if (rule92Attempts(schedule)) {
            problems.add("SCHEDU_92");
        }
        if (rule93Term(schedule)) {
            problems.add("SCHEDU_93");
        }
        if (rule94Score(schedule)) {
            problems.add("SCHEDU_94");
        }
        if (rule95Amount(schedule)) {
            problems.add("SCHEDU_95");
        }
        if (rule96FeeAmount(schedule)) {
            problems.add("SCHEDU_96");
        }
        if (rule97RatePercent(schedule)) {
            problems.add("SCHEDU_97");
        }
        return problems;
    }

    /** SCHEDU_01: ratePercent >= 12.87. */
    boolean rule1RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("12.87")) >= 0;
    }

    /** SCHEDU_02: priority < 5. */
    boolean rule2Priority(Schedule schedule) {
        return schedule.getPriority() < 5;
    }

    /** SCHEDU_03: limitAmount > 250. */
    boolean rule3LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_04: attempts >= 33. */
    boolean rule4Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 33;
    }

    /** SCHEDU_05: term > 38. */
    boolean rule5Term(Schedule schedule) {
        return schedule.getTerm() > 38;
    }

    /** SCHEDU_06: score > 39. */
    boolean rule6Score(Schedule schedule) {
        return schedule.getScore() > 39;
    }

    /** SCHEDU_07: amount > 5000. */
    boolean rule7Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_08: feeAmount < 5000. */
    boolean rule8FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_09: ratePercent > 13.27. */
    boolean rule9RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("13.27")) > 0;
    }

    /** SCHEDU_10: priority > 28. */
    boolean rule10Priority(Schedule schedule) {
        return schedule.getPriority() > 28;
    }

    /** SCHEDU_11: limitAmount > 25000. */
    boolean rule11LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_12: attempts > 14. */
    boolean rule12Attempts(Schedule schedule) {
        return schedule.getAttempts() > 14;
    }

    /** SCHEDU_13: term >= 30. */
    boolean rule13Term(Schedule schedule) {
        return schedule.getTerm() >= 30;
    }

    /** SCHEDU_14: score > 39. */
    boolean rule14Score(Schedule schedule) {
        return schedule.getScore() > 39;
    }

    /** SCHEDU_15: amount >= 10000. */
    boolean rule15Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_16: feeAmount >= 500. */
    boolean rule16FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_17: ratePercent < 26.13. */
    boolean rule17RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("26.13")) < 0;
    }

    /** SCHEDU_18: priority >= 18. */
    boolean rule18Priority(Schedule schedule) {
        return schedule.getPriority() >= 18;
    }

    /** SCHEDU_19: limitAmount > 10000. */
    boolean rule19LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_20: attempts < 33. */
    boolean rule20Attempts(Schedule schedule) {
        return schedule.getAttempts() < 33;
    }

    /** SCHEDU_21: term > 10. */
    boolean rule21Term(Schedule schedule) {
        return schedule.getTerm() > 10;
    }

    /** SCHEDU_22: score > 39. */
    boolean rule22Score(Schedule schedule) {
        return schedule.getScore() > 39;
    }

    /** SCHEDU_23: amount >= 25000. */
    boolean rule23Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_24: feeAmount >= 250. */
    boolean rule24FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_25: ratePercent >= 17.2. */
    boolean rule25RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("17.2")) >= 0;
    }

    /** SCHEDU_26: priority < 22. */
    boolean rule26Priority(Schedule schedule) {
        return schedule.getPriority() < 22;
    }

    /** SCHEDU_27: limitAmount < 250. */
    boolean rule27LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_28: attempts >= 17. */
    boolean rule28Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 17;
    }

    /** SCHEDU_29: term > 16. */
    boolean rule29Term(Schedule schedule) {
        return schedule.getTerm() > 16;
    }

    /** SCHEDU_30: score < 20. */
    boolean rule30Score(Schedule schedule) {
        return schedule.getScore() < 20;
    }

    /** SCHEDU_31: amount >= 250. */
    boolean rule31Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_32: feeAmount < 250. */
    boolean rule32FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_33: ratePercent >= 26.54. */
    boolean rule33RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("26.54")) >= 0;
    }

    /** SCHEDU_34: priority >= 40. */
    boolean rule34Priority(Schedule schedule) {
        return schedule.getPriority() >= 40;
    }

    /** SCHEDU_35: limitAmount >= 500. */
    boolean rule35LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_36: attempts >= 20. */
    boolean rule36Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 20;
    }

    /** SCHEDU_37: term < 2. */
    boolean rule37Term(Schedule schedule) {
        return schedule.getTerm() < 2;
    }

    /** SCHEDU_38: score >= 32. */
    boolean rule38Score(Schedule schedule) {
        return schedule.getScore() >= 32;
    }

    /** SCHEDU_39: amount >= 500. */
    boolean rule39Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_40: feeAmount > 1000. */
    boolean rule40FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SCHEDU_41: ratePercent > 26.97. */
    boolean rule41RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("26.97")) > 0;
    }

    /** SCHEDU_42: priority < 22. */
    boolean rule42Priority(Schedule schedule) {
        return schedule.getPriority() < 22;
    }

    /** SCHEDU_43: limitAmount >= 2500. */
    boolean rule43LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SCHEDU_44: attempts >= 10. */
    boolean rule44Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 10;
    }

    /** SCHEDU_45: term >= 20. */
    boolean rule45Term(Schedule schedule) {
        return schedule.getTerm() >= 20;
    }

    /** SCHEDU_46: score >= 34. */
    boolean rule46Score(Schedule schedule) {
        return schedule.getScore() >= 34;
    }

    /** SCHEDU_47: amount >= 25000. */
    boolean rule47Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SCHEDU_48: feeAmount < 1000. */
    boolean rule48FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_49: ratePercent > 22.5. */
    boolean rule49RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.5")) > 0;
    }

    /** SCHEDU_50: priority < 37. */
    boolean rule50Priority(Schedule schedule) {
        return schedule.getPriority() < 37;
    }

    /** SCHEDU_51: limitAmount < 2500. */
    boolean rule51LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_52: attempts > 31. */
    boolean rule52Attempts(Schedule schedule) {
        return schedule.getAttempts() > 31;
    }

    /** SCHEDU_53: term < 13. */
    boolean rule53Term(Schedule schedule) {
        return schedule.getTerm() < 13;
    }

    /** SCHEDU_54: score >= 37. */
    boolean rule54Score(Schedule schedule) {
        return schedule.getScore() >= 37;
    }

    /** SCHEDU_55: amount < 250. */
    boolean rule55Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_56: feeAmount < 500. */
    boolean rule56FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_57: ratePercent > 15.27. */
    boolean rule57RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("15.27")) > 0;
    }

    /** SCHEDU_58: priority >= 31. */
    boolean rule58Priority(Schedule schedule) {
        return schedule.getPriority() >= 31;
    }

    /** SCHEDU_59: limitAmount > 500. */
    boolean rule59LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_60: attempts > 19. */
    boolean rule60Attempts(Schedule schedule) {
        return schedule.getAttempts() > 19;
    }

    /** SCHEDU_61: term > 29. */
    boolean rule61Term(Schedule schedule) {
        return schedule.getTerm() > 29;
    }

    /** SCHEDU_62: score > 5. */
    boolean rule62Score(Schedule schedule) {
        return schedule.getScore() > 5;
    }

    /** SCHEDU_63: amount > 10000. */
    boolean rule63Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_64: feeAmount > 1000. */
    boolean rule64FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SCHEDU_65: ratePercent < 7.99. */
    boolean rule65RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("7.99")) < 0;
    }

    /** SCHEDU_66: priority >= 36. */
    boolean rule66Priority(Schedule schedule) {
        return schedule.getPriority() >= 36;
    }

    /** SCHEDU_67: limitAmount > 1000. */
    boolean rule67LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SCHEDU_68: attempts < 31. */
    boolean rule68Attempts(Schedule schedule) {
        return schedule.getAttempts() < 31;
    }

    /** SCHEDU_69: term < 13. */
    boolean rule69Term(Schedule schedule) {
        return schedule.getTerm() < 13;
    }

    /** SCHEDU_70: score >= 11. */
    boolean rule70Score(Schedule schedule) {
        return schedule.getScore() >= 11;
    }

    /** SCHEDU_71: amount >= 10000. */
    boolean rule71Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_72: feeAmount < 10000. */
    boolean rule72FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_73: ratePercent < 5.79. */
    boolean rule73RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("5.79")) < 0;
    }

    /** SCHEDU_74: priority < 11. */
    boolean rule74Priority(Schedule schedule) {
        return schedule.getPriority() < 11;
    }

    /** SCHEDU_75: limitAmount < 500. */
    boolean rule75LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SCHEDU_76: attempts > 35. */
    boolean rule76Attempts(Schedule schedule) {
        return schedule.getAttempts() > 35;
    }

    /** SCHEDU_77: term < 5. */
    boolean rule77Term(Schedule schedule) {
        return schedule.getTerm() < 5;
    }

    /** SCHEDU_78: score > 30. */
    boolean rule78Score(Schedule schedule) {
        return schedule.getScore() > 30;
    }

    /** SCHEDU_79: amount < 10000. */
    boolean rule79Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_80: feeAmount >= 1000. */
    boolean rule80FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_81: ratePercent > 24.06. */
    boolean rule81RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("24.06")) > 0;
    }

    /** SCHEDU_82: priority >= 17. */
    boolean rule82Priority(Schedule schedule) {
        return schedule.getPriority() >= 17;
    }

    /** SCHEDU_83: limitAmount > 2500. */
    boolean rule83LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SCHEDU_84: attempts >= 30. */
    boolean rule84Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 30;
    }

    /** SCHEDU_85: term > 12. */
    boolean rule85Term(Schedule schedule) {
        return schedule.getTerm() > 12;
    }

    /** SCHEDU_86: score >= 4. */
    boolean rule86Score(Schedule schedule) {
        return schedule.getScore() >= 4;
    }

    /** SCHEDU_87: amount > 1000. */
    boolean rule87Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SCHEDU_88: feeAmount < 250. */
    boolean rule88FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_89: ratePercent < 27.41. */
    boolean rule89RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("27.41")) < 0;
    }

    /** SCHEDU_90: priority >= 26. */
    boolean rule90Priority(Schedule schedule) {
        return schedule.getPriority() >= 26;
    }

    /** SCHEDU_91: limitAmount >= 5000. */
    boolean rule91LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_92: attempts >= 36. */
    boolean rule92Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 36;
    }

    /** SCHEDU_93: term > 15. */
    boolean rule93Term(Schedule schedule) {
        return schedule.getTerm() > 15;
    }

    /** SCHEDU_94: score > 24. */
    boolean rule94Score(Schedule schedule) {
        return schedule.getScore() > 24;
    }

    /** SCHEDU_95: amount < 1000. */
    boolean rule95Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_96: feeAmount < 25000. */
    boolean rule96FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_97: ratePercent >= 22.95. */
    boolean rule97RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.95")) >= 0;
    }
}
