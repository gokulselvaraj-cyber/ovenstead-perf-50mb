package com.ovenstead.reporting.api.service;

import com.ovenstead.reporting.api.domain.Schedule;
import com.ovenstead.reporting.api.repository.ScheduleRepository;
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
        if (rule1Amount(schedule)) {
            problems.add("SCHEDU_01");
        }
        if (rule2Attempts(schedule)) {
            problems.add("SCHEDU_02");
        }
        if (rule3RatePercent(schedule)) {
            problems.add("SCHEDU_03");
        }
        if (rule4LimitAmount(schedule)) {
            problems.add("SCHEDU_04");
        }
        if (rule5FeeAmount(schedule)) {
            problems.add("SCHEDU_05");
        }
        if (rule6Term(schedule)) {
            problems.add("SCHEDU_06");
        }
        if (rule7Priority(schedule)) {
            problems.add("SCHEDU_07");
        }
        if (rule8Score(schedule)) {
            problems.add("SCHEDU_08");
        }
        if (rule9Amount(schedule)) {
            problems.add("SCHEDU_09");
        }
        if (rule10Attempts(schedule)) {
            problems.add("SCHEDU_10");
        }
        if (rule11RatePercent(schedule)) {
            problems.add("SCHEDU_11");
        }
        if (rule12LimitAmount(schedule)) {
            problems.add("SCHEDU_12");
        }
        if (rule13FeeAmount(schedule)) {
            problems.add("SCHEDU_13");
        }
        if (rule14Term(schedule)) {
            problems.add("SCHEDU_14");
        }
        if (rule15Priority(schedule)) {
            problems.add("SCHEDU_15");
        }
        if (rule16Score(schedule)) {
            problems.add("SCHEDU_16");
        }
        if (rule17Amount(schedule)) {
            problems.add("SCHEDU_17");
        }
        if (rule18Attempts(schedule)) {
            problems.add("SCHEDU_18");
        }
        if (rule19RatePercent(schedule)) {
            problems.add("SCHEDU_19");
        }
        if (rule20LimitAmount(schedule)) {
            problems.add("SCHEDU_20");
        }
        if (rule21FeeAmount(schedule)) {
            problems.add("SCHEDU_21");
        }
        if (rule22Term(schedule)) {
            problems.add("SCHEDU_22");
        }
        if (rule23Priority(schedule)) {
            problems.add("SCHEDU_23");
        }
        if (rule24Score(schedule)) {
            problems.add("SCHEDU_24");
        }
        if (rule25Amount(schedule)) {
            problems.add("SCHEDU_25");
        }
        if (rule26Attempts(schedule)) {
            problems.add("SCHEDU_26");
        }
        if (rule27RatePercent(schedule)) {
            problems.add("SCHEDU_27");
        }
        if (rule28LimitAmount(schedule)) {
            problems.add("SCHEDU_28");
        }
        if (rule29FeeAmount(schedule)) {
            problems.add("SCHEDU_29");
        }
        if (rule30Term(schedule)) {
            problems.add("SCHEDU_30");
        }
        if (rule31Priority(schedule)) {
            problems.add("SCHEDU_31");
        }
        if (rule32Score(schedule)) {
            problems.add("SCHEDU_32");
        }
        if (rule33Amount(schedule)) {
            problems.add("SCHEDU_33");
        }
        if (rule34Attempts(schedule)) {
            problems.add("SCHEDU_34");
        }
        if (rule35RatePercent(schedule)) {
            problems.add("SCHEDU_35");
        }
        if (rule36LimitAmount(schedule)) {
            problems.add("SCHEDU_36");
        }
        if (rule37FeeAmount(schedule)) {
            problems.add("SCHEDU_37");
        }
        if (rule38Term(schedule)) {
            problems.add("SCHEDU_38");
        }
        if (rule39Priority(schedule)) {
            problems.add("SCHEDU_39");
        }
        if (rule40Score(schedule)) {
            problems.add("SCHEDU_40");
        }
        if (rule41Amount(schedule)) {
            problems.add("SCHEDU_41");
        }
        if (rule42Attempts(schedule)) {
            problems.add("SCHEDU_42");
        }
        if (rule43RatePercent(schedule)) {
            problems.add("SCHEDU_43");
        }
        if (rule44LimitAmount(schedule)) {
            problems.add("SCHEDU_44");
        }
        if (rule45FeeAmount(schedule)) {
            problems.add("SCHEDU_45");
        }
        if (rule46Term(schedule)) {
            problems.add("SCHEDU_46");
        }
        if (rule47Priority(schedule)) {
            problems.add("SCHEDU_47");
        }
        if (rule48Score(schedule)) {
            problems.add("SCHEDU_48");
        }
        if (rule49Amount(schedule)) {
            problems.add("SCHEDU_49");
        }
        if (rule50Attempts(schedule)) {
            problems.add("SCHEDU_50");
        }
        if (rule51RatePercent(schedule)) {
            problems.add("SCHEDU_51");
        }
        if (rule52LimitAmount(schedule)) {
            problems.add("SCHEDU_52");
        }
        if (rule53FeeAmount(schedule)) {
            problems.add("SCHEDU_53");
        }
        if (rule54Term(schedule)) {
            problems.add("SCHEDU_54");
        }
        if (rule55Priority(schedule)) {
            problems.add("SCHEDU_55");
        }
        if (rule56Score(schedule)) {
            problems.add("SCHEDU_56");
        }
        if (rule57Amount(schedule)) {
            problems.add("SCHEDU_57");
        }
        if (rule58Attempts(schedule)) {
            problems.add("SCHEDU_58");
        }
        if (rule59RatePercent(schedule)) {
            problems.add("SCHEDU_59");
        }
        if (rule60LimitAmount(schedule)) {
            problems.add("SCHEDU_60");
        }
        if (rule61FeeAmount(schedule)) {
            problems.add("SCHEDU_61");
        }
        if (rule62Term(schedule)) {
            problems.add("SCHEDU_62");
        }
        if (rule63Priority(schedule)) {
            problems.add("SCHEDU_63");
        }
        if (rule64Score(schedule)) {
            problems.add("SCHEDU_64");
        }
        if (rule65Amount(schedule)) {
            problems.add("SCHEDU_65");
        }
        if (rule66Attempts(schedule)) {
            problems.add("SCHEDU_66");
        }
        if (rule67RatePercent(schedule)) {
            problems.add("SCHEDU_67");
        }
        if (rule68LimitAmount(schedule)) {
            problems.add("SCHEDU_68");
        }
        if (rule69FeeAmount(schedule)) {
            problems.add("SCHEDU_69");
        }
        if (rule70Term(schedule)) {
            problems.add("SCHEDU_70");
        }
        if (rule71Priority(schedule)) {
            problems.add("SCHEDU_71");
        }
        if (rule72Score(schedule)) {
            problems.add("SCHEDU_72");
        }
        if (rule73Amount(schedule)) {
            problems.add("SCHEDU_73");
        }
        if (rule74Attempts(schedule)) {
            problems.add("SCHEDU_74");
        }
        if (rule75RatePercent(schedule)) {
            problems.add("SCHEDU_75");
        }
        if (rule76LimitAmount(schedule)) {
            problems.add("SCHEDU_76");
        }
        if (rule77FeeAmount(schedule)) {
            problems.add("SCHEDU_77");
        }
        if (rule78Term(schedule)) {
            problems.add("SCHEDU_78");
        }
        if (rule79Priority(schedule)) {
            problems.add("SCHEDU_79");
        }
        if (rule80Score(schedule)) {
            problems.add("SCHEDU_80");
        }
        if (rule81Amount(schedule)) {
            problems.add("SCHEDU_81");
        }
        if (rule82Attempts(schedule)) {
            problems.add("SCHEDU_82");
        }
        if (rule83RatePercent(schedule)) {
            problems.add("SCHEDU_83");
        }
        if (rule84LimitAmount(schedule)) {
            problems.add("SCHEDU_84");
        }
        if (rule85FeeAmount(schedule)) {
            problems.add("SCHEDU_85");
        }
        if (rule86Term(schedule)) {
            problems.add("SCHEDU_86");
        }
        if (rule87Priority(schedule)) {
            problems.add("SCHEDU_87");
        }
        if (rule88Score(schedule)) {
            problems.add("SCHEDU_88");
        }
        if (rule89Amount(schedule)) {
            problems.add("SCHEDU_89");
        }
        if (rule90Attempts(schedule)) {
            problems.add("SCHEDU_90");
        }
        if (rule91RatePercent(schedule)) {
            problems.add("SCHEDU_91");
        }
        if (rule92LimitAmount(schedule)) {
            problems.add("SCHEDU_92");
        }
        if (rule93FeeAmount(schedule)) {
            problems.add("SCHEDU_93");
        }
        if (rule94Term(schedule)) {
            problems.add("SCHEDU_94");
        }
        if (rule95Priority(schedule)) {
            problems.add("SCHEDU_95");
        }
        if (rule96Score(schedule)) {
            problems.add("SCHEDU_96");
        }
        if (rule97Amount(schedule)) {
            problems.add("SCHEDU_97");
        }
        return problems;
    }

    /** SCHEDU_01: amount >= 10000. */
    boolean rule1Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_02: attempts >= 18. */
    boolean rule2Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 18;
    }

    /** SCHEDU_03: ratePercent < 18.17. */
    boolean rule3RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("18.17")) < 0;
    }

    /** SCHEDU_04: limitAmount < 2500. */
    boolean rule4LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SCHEDU_05: feeAmount >= 5000. */
    boolean rule5FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SCHEDU_06: term >= 30. */
    boolean rule6Term(Schedule schedule) {
        return schedule.getTerm() >= 30;
    }

    /** SCHEDU_07: priority < 4. */
    boolean rule7Priority(Schedule schedule) {
        return schedule.getPriority() < 4;
    }

    /** SCHEDU_08: score > 33. */
    boolean rule8Score(Schedule schedule) {
        return schedule.getScore() > 33;
    }

    /** SCHEDU_09: amount >= 500. */
    boolean rule9Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_10: attempts < 14. */
    boolean rule10Attempts(Schedule schedule) {
        return schedule.getAttempts() < 14;
    }

    /** SCHEDU_11: ratePercent < 4.03. */
    boolean rule11RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("4.03")) < 0;
    }

    /** SCHEDU_12: limitAmount < 10000. */
    boolean rule12LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_13: feeAmount < 10000. */
    boolean rule13FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_14: term >= 22. */
    boolean rule14Term(Schedule schedule) {
        return schedule.getTerm() >= 22;
    }

    /** SCHEDU_15: priority < 20. */
    boolean rule15Priority(Schedule schedule) {
        return schedule.getPriority() < 20;
    }

    /** SCHEDU_16: score < 10. */
    boolean rule16Score(Schedule schedule) {
        return schedule.getScore() < 10;
    }

    /** SCHEDU_17: amount >= 250. */
    boolean rule17Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SCHEDU_18: attempts < 38. */
    boolean rule18Attempts(Schedule schedule) {
        return schedule.getAttempts() < 38;
    }

    /** SCHEDU_19: ratePercent < 2.67. */
    boolean rule19RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("2.67")) < 0;
    }

    /** SCHEDU_20: limitAmount < 1000. */
    boolean rule20LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_21: feeAmount < 1000. */
    boolean rule21FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SCHEDU_22: term < 15. */
    boolean rule22Term(Schedule schedule) {
        return schedule.getTerm() < 15;
    }

    /** SCHEDU_23: priority > 5. */
    boolean rule23Priority(Schedule schedule) {
        return schedule.getPriority() > 5;
    }

    /** SCHEDU_24: score < 10. */
    boolean rule24Score(Schedule schedule) {
        return schedule.getScore() < 10;
    }

    /** SCHEDU_25: amount >= 500. */
    boolean rule25Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_26: attempts < 26. */
    boolean rule26Attempts(Schedule schedule) {
        return schedule.getAttempts() < 26;
    }

    /** SCHEDU_27: ratePercent < 22.63. */
    boolean rule27RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("22.63")) < 0;
    }

    /** SCHEDU_28: limitAmount < 25000. */
    boolean rule28LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_29: feeAmount >= 10000. */
    boolean rule29FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SCHEDU_30: term >= 14. */
    boolean rule30Term(Schedule schedule) {
        return schedule.getTerm() >= 14;
    }

    /** SCHEDU_31: priority >= 40. */
    boolean rule31Priority(Schedule schedule) {
        return schedule.getPriority() >= 40;
    }

    /** SCHEDU_32: score > 12. */
    boolean rule32Score(Schedule schedule) {
        return schedule.getScore() > 12;
    }

    /** SCHEDU_33: amount >= 500. */
    boolean rule33Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_34: attempts > 27. */
    boolean rule34Attempts(Schedule schedule) {
        return schedule.getAttempts() > 27;
    }

    /** SCHEDU_35: ratePercent >= 4.69. */
    boolean rule35RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("4.69")) >= 0;
    }

    /** SCHEDU_36: limitAmount > 2500. */
    boolean rule36LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SCHEDU_37: feeAmount >= 1000. */
    boolean rule37FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_38: term > 18. */
    boolean rule38Term(Schedule schedule) {
        return schedule.getTerm() > 18;
    }

    /** SCHEDU_39: priority < 36. */
    boolean rule39Priority(Schedule schedule) {
        return schedule.getPriority() < 36;
    }

    /** SCHEDU_40: score >= 8. */
    boolean rule40Score(Schedule schedule) {
        return schedule.getScore() >= 8;
    }

    /** SCHEDU_41: amount > 10000. */
    boolean rule41Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_42: attempts > 38. */
    boolean rule42Attempts(Schedule schedule) {
        return schedule.getAttempts() > 38;
    }

    /** SCHEDU_43: ratePercent >= 20.03. */
    boolean rule43RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("20.03")) >= 0;
    }

    /** SCHEDU_44: limitAmount > 10000. */
    boolean rule44LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_45: feeAmount > 10000. */
    boolean rule45FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_46: term >= 35. */
    boolean rule46Term(Schedule schedule) {
        return schedule.getTerm() >= 35;
    }

    /** SCHEDU_47: priority >= 20. */
    boolean rule47Priority(Schedule schedule) {
        return schedule.getPriority() >= 20;
    }

    /** SCHEDU_48: score >= 9. */
    boolean rule48Score(Schedule schedule) {
        return schedule.getScore() >= 9;
    }

    /** SCHEDU_49: amount > 500. */
    boolean rule49Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SCHEDU_50: attempts >= 6. */
    boolean rule50Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 6;
    }

    /** SCHEDU_51: ratePercent >= 8.55. */
    boolean rule51RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("8.55")) >= 0;
    }

    /** SCHEDU_52: limitAmount > 250. */
    boolean rule52LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_53: feeAmount > 2500. */
    boolean rule53FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SCHEDU_54: term < 19. */
    boolean rule54Term(Schedule schedule) {
        return schedule.getTerm() < 19;
    }

    /** SCHEDU_55: priority > 19. */
    boolean rule55Priority(Schedule schedule) {
        return schedule.getPriority() > 19;
    }

    /** SCHEDU_56: score >= 6. */
    boolean rule56Score(Schedule schedule) {
        return schedule.getScore() >= 6;
    }

    /** SCHEDU_57: amount >= 1000. */
    boolean rule57Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_58: attempts > 11. */
    boolean rule58Attempts(Schedule schedule) {
        return schedule.getAttempts() > 11;
    }

    /** SCHEDU_59: ratePercent >= 27.48. */
    boolean rule59RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("27.48")) >= 0;
    }

    /** SCHEDU_60: limitAmount > 250. */
    boolean rule60LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_61: feeAmount < 25000. */
    boolean rule61FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SCHEDU_62: term >= 25. */
    boolean rule62Term(Schedule schedule) {
        return schedule.getTerm() >= 25;
    }

    /** SCHEDU_63: priority >= 10. */
    boolean rule63Priority(Schedule schedule) {
        return schedule.getPriority() >= 10;
    }

    /** SCHEDU_64: score > 27. */
    boolean rule64Score(Schedule schedule) {
        return schedule.getScore() > 27;
    }

    /** SCHEDU_65: amount < 5000. */
    boolean rule65Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_66: attempts > 28. */
    boolean rule66Attempts(Schedule schedule) {
        return schedule.getAttempts() > 28;
    }

    /** SCHEDU_67: ratePercent >= 1.94. */
    boolean rule67RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("1.94")) >= 0;
    }

    /** SCHEDU_68: limitAmount > 250. */
    boolean rule68LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SCHEDU_69: feeAmount < 10000. */
    boolean rule69FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_70: term > 18. */
    boolean rule70Term(Schedule schedule) {
        return schedule.getTerm() > 18;
    }

    /** SCHEDU_71: priority < 36. */
    boolean rule71Priority(Schedule schedule) {
        return schedule.getPriority() < 36;
    }

    /** SCHEDU_72: score < 11. */
    boolean rule72Score(Schedule schedule) {
        return schedule.getScore() < 11;
    }

    /** SCHEDU_73: amount > 10000. */
    boolean rule73Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SCHEDU_74: attempts >= 3. */
    boolean rule74Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 3;
    }

    /** SCHEDU_75: ratePercent > 26.91. */
    boolean rule75RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("26.91")) > 0;
    }

    /** SCHEDU_76: limitAmount < 250. */
    boolean rule76LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SCHEDU_77: feeAmount > 5000. */
    boolean rule77FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SCHEDU_78: term < 30. */
    boolean rule78Term(Schedule schedule) {
        return schedule.getTerm() < 30;
    }

    /** SCHEDU_79: priority >= 35. */
    boolean rule79Priority(Schedule schedule) {
        return schedule.getPriority() >= 35;
    }

    /** SCHEDU_80: score < 30. */
    boolean rule80Score(Schedule schedule) {
        return schedule.getScore() < 30;
    }

    /** SCHEDU_81: amount < 10000. */
    boolean rule81Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SCHEDU_82: attempts < 3. */
    boolean rule82Attempts(Schedule schedule) {
        return schedule.getAttempts() < 3;
    }

    /** SCHEDU_83: ratePercent < 28.84. */
    boolean rule83RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("28.84")) < 0;
    }

    /** SCHEDU_84: limitAmount >= 1000. */
    boolean rule84LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_85: feeAmount >= 500. */
    boolean rule85FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SCHEDU_86: term > 12. */
    boolean rule86Term(Schedule schedule) {
        return schedule.getTerm() > 12;
    }

    /** SCHEDU_87: priority >= 18. */
    boolean rule87Priority(Schedule schedule) {
        return schedule.getPriority() >= 18;
    }

    /** SCHEDU_88: score < 14. */
    boolean rule88Score(Schedule schedule) {
        return schedule.getScore() < 14;
    }

    /** SCHEDU_89: amount < 5000. */
    boolean rule89Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SCHEDU_90: attempts >= 17. */
    boolean rule90Attempts(Schedule schedule) {
        return schedule.getAttempts() >= 17;
    }

    /** SCHEDU_91: ratePercent < 21.41. */
    boolean rule91RatePercent(Schedule schedule) {
        return schedule.getRatePercent() != null && schedule.getRatePercent().compareTo(new BigDecimal("21.41")) < 0;
    }

    /** SCHEDU_92: limitAmount >= 1000. */
    boolean rule92LimitAmount(Schedule schedule) {
        return schedule.getLimitAmount() != null && schedule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SCHEDU_93: feeAmount > 25000. */
    boolean rule93FeeAmount(Schedule schedule) {
        return schedule.getFeeAmount() != null && schedule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SCHEDU_94: term > 8. */
    boolean rule94Term(Schedule schedule) {
        return schedule.getTerm() > 8;
    }

    /** SCHEDU_95: priority >= 12. */
    boolean rule95Priority(Schedule schedule) {
        return schedule.getPriority() >= 12;
    }

    /** SCHEDU_96: score > 32. */
    boolean rule96Score(Schedule schedule) {
        return schedule.getScore() > 32;
    }

    /** SCHEDU_97: amount < 1000. */
    boolean rule97Amount(Schedule schedule) {
        return schedule.getAmount() != null && schedule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
