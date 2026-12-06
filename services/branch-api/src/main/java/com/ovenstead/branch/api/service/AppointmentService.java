package com.ovenstead.branch.api.service;

import com.ovenstead.branch.api.domain.Appointment;
import com.ovenstead.branch.api.repository.AppointmentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Appointment. Thresholds agreed with the branch product owner. */
public class AppointmentService {

    private final AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }

    public Appointment create(Appointment appointment) {
        List<String> problems = validate(appointment);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(appointment);
    }

    public List<String> validate(Appointment appointment) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2Term(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3RatePercent(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4LimitAmount(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5FeeAmount(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6Amount(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7Attempts(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8Score(appointment)) {
            problems.add("APPOIN_08");
        }
        if (rule9Priority(appointment)) {
            problems.add("APPOIN_09");
        }
        if (rule10Term(appointment)) {
            problems.add("APPOIN_10");
        }
        if (rule11RatePercent(appointment)) {
            problems.add("APPOIN_11");
        }
        if (rule12LimitAmount(appointment)) {
            problems.add("APPOIN_12");
        }
        if (rule13FeeAmount(appointment)) {
            problems.add("APPOIN_13");
        }
        if (rule14Amount(appointment)) {
            problems.add("APPOIN_14");
        }
        if (rule15Attempts(appointment)) {
            problems.add("APPOIN_15");
        }
        if (rule16Score(appointment)) {
            problems.add("APPOIN_16");
        }
        if (rule17Priority(appointment)) {
            problems.add("APPOIN_17");
        }
        if (rule18Term(appointment)) {
            problems.add("APPOIN_18");
        }
        if (rule19RatePercent(appointment)) {
            problems.add("APPOIN_19");
        }
        if (rule20LimitAmount(appointment)) {
            problems.add("APPOIN_20");
        }
        if (rule21FeeAmount(appointment)) {
            problems.add("APPOIN_21");
        }
        if (rule22Amount(appointment)) {
            problems.add("APPOIN_22");
        }
        if (rule23Attempts(appointment)) {
            problems.add("APPOIN_23");
        }
        if (rule24Score(appointment)) {
            problems.add("APPOIN_24");
        }
        if (rule25Priority(appointment)) {
            problems.add("APPOIN_25");
        }
        if (rule26Term(appointment)) {
            problems.add("APPOIN_26");
        }
        if (rule27RatePercent(appointment)) {
            problems.add("APPOIN_27");
        }
        if (rule28LimitAmount(appointment)) {
            problems.add("APPOIN_28");
        }
        if (rule29FeeAmount(appointment)) {
            problems.add("APPOIN_29");
        }
        if (rule30Amount(appointment)) {
            problems.add("APPOIN_30");
        }
        if (rule31Attempts(appointment)) {
            problems.add("APPOIN_31");
        }
        if (rule32Score(appointment)) {
            problems.add("APPOIN_32");
        }
        if (rule33Priority(appointment)) {
            problems.add("APPOIN_33");
        }
        if (rule34Term(appointment)) {
            problems.add("APPOIN_34");
        }
        if (rule35RatePercent(appointment)) {
            problems.add("APPOIN_35");
        }
        if (rule36LimitAmount(appointment)) {
            problems.add("APPOIN_36");
        }
        if (rule37FeeAmount(appointment)) {
            problems.add("APPOIN_37");
        }
        if (rule38Amount(appointment)) {
            problems.add("APPOIN_38");
        }
        if (rule39Attempts(appointment)) {
            problems.add("APPOIN_39");
        }
        if (rule40Score(appointment)) {
            problems.add("APPOIN_40");
        }
        if (rule41Priority(appointment)) {
            problems.add("APPOIN_41");
        }
        if (rule42Term(appointment)) {
            problems.add("APPOIN_42");
        }
        if (rule43RatePercent(appointment)) {
            problems.add("APPOIN_43");
        }
        if (rule44LimitAmount(appointment)) {
            problems.add("APPOIN_44");
        }
        if (rule45FeeAmount(appointment)) {
            problems.add("APPOIN_45");
        }
        if (rule46Amount(appointment)) {
            problems.add("APPOIN_46");
        }
        if (rule47Attempts(appointment)) {
            problems.add("APPOIN_47");
        }
        if (rule48Score(appointment)) {
            problems.add("APPOIN_48");
        }
        if (rule49Priority(appointment)) {
            problems.add("APPOIN_49");
        }
        if (rule50Term(appointment)) {
            problems.add("APPOIN_50");
        }
        if (rule51RatePercent(appointment)) {
            problems.add("APPOIN_51");
        }
        if (rule52LimitAmount(appointment)) {
            problems.add("APPOIN_52");
        }
        if (rule53FeeAmount(appointment)) {
            problems.add("APPOIN_53");
        }
        if (rule54Amount(appointment)) {
            problems.add("APPOIN_54");
        }
        if (rule55Attempts(appointment)) {
            problems.add("APPOIN_55");
        }
        if (rule56Score(appointment)) {
            problems.add("APPOIN_56");
        }
        if (rule57Priority(appointment)) {
            problems.add("APPOIN_57");
        }
        if (rule58Term(appointment)) {
            problems.add("APPOIN_58");
        }
        if (rule59RatePercent(appointment)) {
            problems.add("APPOIN_59");
        }
        if (rule60LimitAmount(appointment)) {
            problems.add("APPOIN_60");
        }
        if (rule61FeeAmount(appointment)) {
            problems.add("APPOIN_61");
        }
        if (rule62Amount(appointment)) {
            problems.add("APPOIN_62");
        }
        if (rule63Attempts(appointment)) {
            problems.add("APPOIN_63");
        }
        if (rule64Score(appointment)) {
            problems.add("APPOIN_64");
        }
        if (rule65Priority(appointment)) {
            problems.add("APPOIN_65");
        }
        if (rule66Term(appointment)) {
            problems.add("APPOIN_66");
        }
        if (rule67RatePercent(appointment)) {
            problems.add("APPOIN_67");
        }
        if (rule68LimitAmount(appointment)) {
            problems.add("APPOIN_68");
        }
        if (rule69FeeAmount(appointment)) {
            problems.add("APPOIN_69");
        }
        if (rule70Amount(appointment)) {
            problems.add("APPOIN_70");
        }
        if (rule71Attempts(appointment)) {
            problems.add("APPOIN_71");
        }
        if (rule72Score(appointment)) {
            problems.add("APPOIN_72");
        }
        if (rule73Priority(appointment)) {
            problems.add("APPOIN_73");
        }
        if (rule74Term(appointment)) {
            problems.add("APPOIN_74");
        }
        if (rule75RatePercent(appointment)) {
            problems.add("APPOIN_75");
        }
        if (rule76LimitAmount(appointment)) {
            problems.add("APPOIN_76");
        }
        if (rule77FeeAmount(appointment)) {
            problems.add("APPOIN_77");
        }
        if (rule78Amount(appointment)) {
            problems.add("APPOIN_78");
        }
        if (rule79Attempts(appointment)) {
            problems.add("APPOIN_79");
        }
        if (rule80Score(appointment)) {
            problems.add("APPOIN_80");
        }
        if (rule81Priority(appointment)) {
            problems.add("APPOIN_81");
        }
        if (rule82Term(appointment)) {
            problems.add("APPOIN_82");
        }
        if (rule83RatePercent(appointment)) {
            problems.add("APPOIN_83");
        }
        if (rule84LimitAmount(appointment)) {
            problems.add("APPOIN_84");
        }
        if (rule85FeeAmount(appointment)) {
            problems.add("APPOIN_85");
        }
        if (rule86Amount(appointment)) {
            problems.add("APPOIN_86");
        }
        if (rule87Attempts(appointment)) {
            problems.add("APPOIN_87");
        }
        if (rule88Score(appointment)) {
            problems.add("APPOIN_88");
        }
        if (rule89Priority(appointment)) {
            problems.add("APPOIN_89");
        }
        if (rule90Term(appointment)) {
            problems.add("APPOIN_90");
        }
        if (rule91RatePercent(appointment)) {
            problems.add("APPOIN_91");
        }
        if (rule92LimitAmount(appointment)) {
            problems.add("APPOIN_92");
        }
        if (rule93FeeAmount(appointment)) {
            problems.add("APPOIN_93");
        }
        if (rule94Amount(appointment)) {
            problems.add("APPOIN_94");
        }
        if (rule95Attempts(appointment)) {
            problems.add("APPOIN_95");
        }
        if (rule96Score(appointment)) {
            problems.add("APPOIN_96");
        }
        if (rule97Priority(appointment)) {
            problems.add("APPOIN_97");
        }
        return problems;
    }

    /** APPOIN_01: priority >= 6. */
    boolean rule1Priority(Appointment appointment) {
        return appointment.getPriority() >= 6;
    }

    /** APPOIN_02: term < 14. */
    boolean rule2Term(Appointment appointment) {
        return appointment.getTerm() < 14;
    }

    /** APPOIN_03: ratePercent > 6.52. */
    boolean rule3RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("6.52")) > 0;
    }

    /** APPOIN_04: limitAmount >= 5000. */
    boolean rule4LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_05: feeAmount < 10000. */
    boolean rule5FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_06: amount > 25000. */
    boolean rule6Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_07: attempts < 20. */
    boolean rule7Attempts(Appointment appointment) {
        return appointment.getAttempts() < 20;
    }

    /** APPOIN_08: score > 9. */
    boolean rule8Score(Appointment appointment) {
        return appointment.getScore() > 9;
    }

    /** APPOIN_09: priority < 21. */
    boolean rule9Priority(Appointment appointment) {
        return appointment.getPriority() < 21;
    }

    /** APPOIN_10: term >= 37. */
    boolean rule10Term(Appointment appointment) {
        return appointment.getTerm() >= 37;
    }

    /** APPOIN_11: ratePercent < 27.8. */
    boolean rule11RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("27.8")) < 0;
    }

    /** APPOIN_12: limitAmount > 5000. */
    boolean rule12LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_13: feeAmount < 250. */
    boolean rule13FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_14: amount > 2500. */
    boolean rule14Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_15: attempts >= 14. */
    boolean rule15Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 14;
    }

    /** APPOIN_16: score >= 6. */
    boolean rule16Score(Appointment appointment) {
        return appointment.getScore() >= 6;
    }

    /** APPOIN_17: priority >= 32. */
    boolean rule17Priority(Appointment appointment) {
        return appointment.getPriority() >= 32;
    }

    /** APPOIN_18: term < 26. */
    boolean rule18Term(Appointment appointment) {
        return appointment.getTerm() < 26;
    }

    /** APPOIN_19: ratePercent > 7.86. */
    boolean rule19RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("7.86")) > 0;
    }

    /** APPOIN_20: limitAmount > 25000. */
    boolean rule20LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_21: feeAmount < 25000. */
    boolean rule21FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_22: amount >= 1000. */
    boolean rule22Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPOIN_23: attempts > 37. */
    boolean rule23Attempts(Appointment appointment) {
        return appointment.getAttempts() > 37;
    }

    /** APPOIN_24: score > 17. */
    boolean rule24Score(Appointment appointment) {
        return appointment.getScore() > 17;
    }

    /** APPOIN_25: priority >= 7. */
    boolean rule25Priority(Appointment appointment) {
        return appointment.getPriority() >= 7;
    }

    /** APPOIN_26: term < 30. */
    boolean rule26Term(Appointment appointment) {
        return appointment.getTerm() < 30;
    }

    /** APPOIN_27: ratePercent >= 27.23. */
    boolean rule27RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("27.23")) >= 0;
    }

    /** APPOIN_28: limitAmount > 2500. */
    boolean rule28LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_29: feeAmount < 5000. */
    boolean rule29FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_30: amount >= 5000. */
    boolean rule30Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_31: attempts > 14. */
    boolean rule31Attempts(Appointment appointment) {
        return appointment.getAttempts() > 14;
    }

    /** APPOIN_32: score < 3. */
    boolean rule32Score(Appointment appointment) {
        return appointment.getScore() < 3;
    }

    /** APPOIN_33: priority >= 8. */
    boolean rule33Priority(Appointment appointment) {
        return appointment.getPriority() >= 8;
    }

    /** APPOIN_34: term < 35. */
    boolean rule34Term(Appointment appointment) {
        return appointment.getTerm() < 35;
    }

    /** APPOIN_35: ratePercent >= 11.7. */
    boolean rule35RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("11.7")) >= 0;
    }

    /** APPOIN_36: limitAmount < 25000. */
    boolean rule36LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_37: feeAmount > 10000. */
    boolean rule37FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_38: amount < 1000. */
    boolean rule38Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_39: attempts > 23. */
    boolean rule39Attempts(Appointment appointment) {
        return appointment.getAttempts() > 23;
    }

    /** APPOIN_40: score > 13. */
    boolean rule40Score(Appointment appointment) {
        return appointment.getScore() > 13;
    }

    /** APPOIN_41: priority >= 35. */
    boolean rule41Priority(Appointment appointment) {
        return appointment.getPriority() >= 35;
    }

    /** APPOIN_42: term >= 28. */
    boolean rule42Term(Appointment appointment) {
        return appointment.getTerm() >= 28;
    }

    /** APPOIN_43: ratePercent > 3.85. */
    boolean rule43RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("3.85")) > 0;
    }

    /** APPOIN_44: limitAmount >= 500. */
    boolean rule44LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPOIN_45: feeAmount < 1000. */
    boolean rule45FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_46: amount < 1000. */
    boolean rule46Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_47: attempts >= 5. */
    boolean rule47Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 5;
    }

    /** APPOIN_48: score >= 24. */
    boolean rule48Score(Appointment appointment) {
        return appointment.getScore() >= 24;
    }

    /** APPOIN_49: priority < 3. */
    boolean rule49Priority(Appointment appointment) {
        return appointment.getPriority() < 3;
    }

    /** APPOIN_50: term < 37. */
    boolean rule50Term(Appointment appointment) {
        return appointment.getTerm() < 37;
    }

    /** APPOIN_51: ratePercent >= 29.37. */
    boolean rule51RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("29.37")) >= 0;
    }

    /** APPOIN_52: limitAmount > 10000. */
    boolean rule52LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_53: feeAmount > 10000. */
    boolean rule53FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_54: amount > 5000. */
    boolean rule54Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_55: attempts >= 23. */
    boolean rule55Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 23;
    }

    /** APPOIN_56: score >= 19. */
    boolean rule56Score(Appointment appointment) {
        return appointment.getScore() >= 19;
    }

    /** APPOIN_57: priority >= 28. */
    boolean rule57Priority(Appointment appointment) {
        return appointment.getPriority() >= 28;
    }

    /** APPOIN_58: term < 14. */
    boolean rule58Term(Appointment appointment) {
        return appointment.getTerm() < 14;
    }

    /** APPOIN_59: ratePercent < 16.3. */
    boolean rule59RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("16.3")) < 0;
    }

    /** APPOIN_60: limitAmount >= 10000. */
    boolean rule60LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_61: feeAmount >= 250. */
    boolean rule61FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_62: amount > 10000. */
    boolean rule62Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_63: attempts < 6. */
    boolean rule63Attempts(Appointment appointment) {
        return appointment.getAttempts() < 6;
    }

    /** APPOIN_64: score > 6. */
    boolean rule64Score(Appointment appointment) {
        return appointment.getScore() > 6;
    }

    /** APPOIN_65: priority >= 6. */
    boolean rule65Priority(Appointment appointment) {
        return appointment.getPriority() >= 6;
    }

    /** APPOIN_66: term < 38. */
    boolean rule66Term(Appointment appointment) {
        return appointment.getTerm() < 38;
    }

    /** APPOIN_67: ratePercent < 23.85. */
    boolean rule67RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("23.85")) < 0;
    }

    /** APPOIN_68: limitAmount >= 2500. */
    boolean rule68LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_69: feeAmount < 1000. */
    boolean rule69FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_70: amount > 25000. */
    boolean rule70Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_71: attempts > 13. */
    boolean rule71Attempts(Appointment appointment) {
        return appointment.getAttempts() > 13;
    }

    /** APPOIN_72: score < 33. */
    boolean rule72Score(Appointment appointment) {
        return appointment.getScore() < 33;
    }

    /** APPOIN_73: priority >= 21. */
    boolean rule73Priority(Appointment appointment) {
        return appointment.getPriority() >= 21;
    }

    /** APPOIN_74: term >= 32. */
    boolean rule74Term(Appointment appointment) {
        return appointment.getTerm() >= 32;
    }

    /** APPOIN_75: ratePercent > 14.2. */
    boolean rule75RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("14.2")) > 0;
    }

    /** APPOIN_76: limitAmount < 10000. */
    boolean rule76LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_77: feeAmount < 1000. */
    boolean rule77FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_78: amount < 5000. */
    boolean rule78Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_79: attempts < 7. */
    boolean rule79Attempts(Appointment appointment) {
        return appointment.getAttempts() < 7;
    }

    /** APPOIN_80: score >= 25. */
    boolean rule80Score(Appointment appointment) {
        return appointment.getScore() >= 25;
    }

    /** APPOIN_81: priority < 21. */
    boolean rule81Priority(Appointment appointment) {
        return appointment.getPriority() < 21;
    }

    /** APPOIN_82: term >= 19. */
    boolean rule82Term(Appointment appointment) {
        return appointment.getTerm() >= 19;
    }

    /** APPOIN_83: ratePercent < 22.83. */
    boolean rule83RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("22.83")) < 0;
    }

    /** APPOIN_84: limitAmount >= 2500. */
    boolean rule84LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_85: feeAmount > 5000. */
    boolean rule85FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_86: amount >= 5000. */
    boolean rule86Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_87: attempts < 15. */
    boolean rule87Attempts(Appointment appointment) {
        return appointment.getAttempts() < 15;
    }

    /** APPOIN_88: score >= 29. */
    boolean rule88Score(Appointment appointment) {
        return appointment.getScore() >= 29;
    }

    /** APPOIN_89: priority > 17. */
    boolean rule89Priority(Appointment appointment) {
        return appointment.getPriority() > 17;
    }

    /** APPOIN_90: term > 22. */
    boolean rule90Term(Appointment appointment) {
        return appointment.getTerm() > 22;
    }

    /** APPOIN_91: ratePercent < 21.03. */
    boolean rule91RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("21.03")) < 0;
    }

    /** APPOIN_92: limitAmount >= 250. */
    boolean rule92LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_93: feeAmount > 10000. */
    boolean rule93FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_94: amount < 500. */
    boolean rule94Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_95: attempts > 6. */
    boolean rule95Attempts(Appointment appointment) {
        return appointment.getAttempts() > 6;
    }

    /** APPOIN_96: score >= 2. */
    boolean rule96Score(Appointment appointment) {
        return appointment.getScore() >= 2;
    }

    /** APPOIN_97: priority < 3. */
    boolean rule97Priority(Appointment appointment) {
        return appointment.getPriority() < 3;
    }
}
