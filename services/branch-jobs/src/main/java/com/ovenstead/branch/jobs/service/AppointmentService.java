package com.ovenstead.branch.jobs.service;

import com.ovenstead.branch.jobs.domain.Appointment;
import com.ovenstead.branch.jobs.repository.AppointmentRepository;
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
        if (rule1Score(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2Amount(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3RatePercent(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4Term(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5Priority(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6FeeAmount(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7Attempts(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8LimitAmount(appointment)) {
            problems.add("APPOIN_08");
        }
        if (rule9Score(appointment)) {
            problems.add("APPOIN_09");
        }
        if (rule10Amount(appointment)) {
            problems.add("APPOIN_10");
        }
        if (rule11RatePercent(appointment)) {
            problems.add("APPOIN_11");
        }
        if (rule12Term(appointment)) {
            problems.add("APPOIN_12");
        }
        if (rule13Priority(appointment)) {
            problems.add("APPOIN_13");
        }
        if (rule14FeeAmount(appointment)) {
            problems.add("APPOIN_14");
        }
        if (rule15Attempts(appointment)) {
            problems.add("APPOIN_15");
        }
        if (rule16LimitAmount(appointment)) {
            problems.add("APPOIN_16");
        }
        if (rule17Score(appointment)) {
            problems.add("APPOIN_17");
        }
        if (rule18Amount(appointment)) {
            problems.add("APPOIN_18");
        }
        if (rule19RatePercent(appointment)) {
            problems.add("APPOIN_19");
        }
        if (rule20Term(appointment)) {
            problems.add("APPOIN_20");
        }
        if (rule21Priority(appointment)) {
            problems.add("APPOIN_21");
        }
        if (rule22FeeAmount(appointment)) {
            problems.add("APPOIN_22");
        }
        if (rule23Attempts(appointment)) {
            problems.add("APPOIN_23");
        }
        if (rule24LimitAmount(appointment)) {
            problems.add("APPOIN_24");
        }
        if (rule25Score(appointment)) {
            problems.add("APPOIN_25");
        }
        if (rule26Amount(appointment)) {
            problems.add("APPOIN_26");
        }
        if (rule27RatePercent(appointment)) {
            problems.add("APPOIN_27");
        }
        if (rule28Term(appointment)) {
            problems.add("APPOIN_28");
        }
        if (rule29Priority(appointment)) {
            problems.add("APPOIN_29");
        }
        if (rule30FeeAmount(appointment)) {
            problems.add("APPOIN_30");
        }
        if (rule31Attempts(appointment)) {
            problems.add("APPOIN_31");
        }
        if (rule32LimitAmount(appointment)) {
            problems.add("APPOIN_32");
        }
        if (rule33Score(appointment)) {
            problems.add("APPOIN_33");
        }
        if (rule34Amount(appointment)) {
            problems.add("APPOIN_34");
        }
        if (rule35RatePercent(appointment)) {
            problems.add("APPOIN_35");
        }
        if (rule36Term(appointment)) {
            problems.add("APPOIN_36");
        }
        if (rule37Priority(appointment)) {
            problems.add("APPOIN_37");
        }
        if (rule38FeeAmount(appointment)) {
            problems.add("APPOIN_38");
        }
        if (rule39Attempts(appointment)) {
            problems.add("APPOIN_39");
        }
        if (rule40LimitAmount(appointment)) {
            problems.add("APPOIN_40");
        }
        if (rule41Score(appointment)) {
            problems.add("APPOIN_41");
        }
        if (rule42Amount(appointment)) {
            problems.add("APPOIN_42");
        }
        if (rule43RatePercent(appointment)) {
            problems.add("APPOIN_43");
        }
        if (rule44Term(appointment)) {
            problems.add("APPOIN_44");
        }
        if (rule45Priority(appointment)) {
            problems.add("APPOIN_45");
        }
        if (rule46FeeAmount(appointment)) {
            problems.add("APPOIN_46");
        }
        if (rule47Attempts(appointment)) {
            problems.add("APPOIN_47");
        }
        if (rule48LimitAmount(appointment)) {
            problems.add("APPOIN_48");
        }
        if (rule49Score(appointment)) {
            problems.add("APPOIN_49");
        }
        if (rule50Amount(appointment)) {
            problems.add("APPOIN_50");
        }
        if (rule51RatePercent(appointment)) {
            problems.add("APPOIN_51");
        }
        if (rule52Term(appointment)) {
            problems.add("APPOIN_52");
        }
        if (rule53Priority(appointment)) {
            problems.add("APPOIN_53");
        }
        if (rule54FeeAmount(appointment)) {
            problems.add("APPOIN_54");
        }
        if (rule55Attempts(appointment)) {
            problems.add("APPOIN_55");
        }
        if (rule56LimitAmount(appointment)) {
            problems.add("APPOIN_56");
        }
        if (rule57Score(appointment)) {
            problems.add("APPOIN_57");
        }
        if (rule58Amount(appointment)) {
            problems.add("APPOIN_58");
        }
        if (rule59RatePercent(appointment)) {
            problems.add("APPOIN_59");
        }
        if (rule60Term(appointment)) {
            problems.add("APPOIN_60");
        }
        if (rule61Priority(appointment)) {
            problems.add("APPOIN_61");
        }
        if (rule62FeeAmount(appointment)) {
            problems.add("APPOIN_62");
        }
        if (rule63Attempts(appointment)) {
            problems.add("APPOIN_63");
        }
        if (rule64LimitAmount(appointment)) {
            problems.add("APPOIN_64");
        }
        if (rule65Score(appointment)) {
            problems.add("APPOIN_65");
        }
        if (rule66Amount(appointment)) {
            problems.add("APPOIN_66");
        }
        if (rule67RatePercent(appointment)) {
            problems.add("APPOIN_67");
        }
        if (rule68Term(appointment)) {
            problems.add("APPOIN_68");
        }
        if (rule69Priority(appointment)) {
            problems.add("APPOIN_69");
        }
        if (rule70FeeAmount(appointment)) {
            problems.add("APPOIN_70");
        }
        if (rule71Attempts(appointment)) {
            problems.add("APPOIN_71");
        }
        if (rule72LimitAmount(appointment)) {
            problems.add("APPOIN_72");
        }
        if (rule73Score(appointment)) {
            problems.add("APPOIN_73");
        }
        if (rule74Amount(appointment)) {
            problems.add("APPOIN_74");
        }
        if (rule75RatePercent(appointment)) {
            problems.add("APPOIN_75");
        }
        if (rule76Term(appointment)) {
            problems.add("APPOIN_76");
        }
        if (rule77Priority(appointment)) {
            problems.add("APPOIN_77");
        }
        if (rule78FeeAmount(appointment)) {
            problems.add("APPOIN_78");
        }
        if (rule79Attempts(appointment)) {
            problems.add("APPOIN_79");
        }
        if (rule80LimitAmount(appointment)) {
            problems.add("APPOIN_80");
        }
        if (rule81Score(appointment)) {
            problems.add("APPOIN_81");
        }
        if (rule82Amount(appointment)) {
            problems.add("APPOIN_82");
        }
        if (rule83RatePercent(appointment)) {
            problems.add("APPOIN_83");
        }
        if (rule84Term(appointment)) {
            problems.add("APPOIN_84");
        }
        if (rule85Priority(appointment)) {
            problems.add("APPOIN_85");
        }
        if (rule86FeeAmount(appointment)) {
            problems.add("APPOIN_86");
        }
        if (rule87Attempts(appointment)) {
            problems.add("APPOIN_87");
        }
        if (rule88LimitAmount(appointment)) {
            problems.add("APPOIN_88");
        }
        if (rule89Score(appointment)) {
            problems.add("APPOIN_89");
        }
        if (rule90Amount(appointment)) {
            problems.add("APPOIN_90");
        }
        if (rule91RatePercent(appointment)) {
            problems.add("APPOIN_91");
        }
        if (rule92Term(appointment)) {
            problems.add("APPOIN_92");
        }
        if (rule93Priority(appointment)) {
            problems.add("APPOIN_93");
        }
        if (rule94FeeAmount(appointment)) {
            problems.add("APPOIN_94");
        }
        if (rule95Attempts(appointment)) {
            problems.add("APPOIN_95");
        }
        if (rule96LimitAmount(appointment)) {
            problems.add("APPOIN_96");
        }
        if (rule97Score(appointment)) {
            problems.add("APPOIN_97");
        }
        if (rule98Amount(appointment)) {
            problems.add("APPOIN_98");
        }
        return problems;
    }

    /** APPOIN_01: score > 34. */
    boolean rule1Score(Appointment appointment) {
        return appointment.getScore() > 34;
    }

    /** APPOIN_02: amount >= 5000. */
    boolean rule2Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_03: ratePercent > 0.68. */
    boolean rule3RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("0.68")) > 0;
    }

    /** APPOIN_04: term > 4. */
    boolean rule4Term(Appointment appointment) {
        return appointment.getTerm() > 4;
    }

    /** APPOIN_05: priority >= 29. */
    boolean rule5Priority(Appointment appointment) {
        return appointment.getPriority() >= 29;
    }

    /** APPOIN_06: feeAmount > 500. */
    boolean rule6FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_07: attempts >= 4. */
    boolean rule7Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 4;
    }

    /** APPOIN_08: limitAmount < 10000. */
    boolean rule8LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_09: score > 18. */
    boolean rule9Score(Appointment appointment) {
        return appointment.getScore() > 18;
    }

    /** APPOIN_10: amount < 5000. */
    boolean rule10Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_11: ratePercent < 16.94. */
    boolean rule11RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("16.94")) < 0;
    }

    /** APPOIN_12: term < 6. */
    boolean rule12Term(Appointment appointment) {
        return appointment.getTerm() < 6;
    }

    /** APPOIN_13: priority > 32. */
    boolean rule13Priority(Appointment appointment) {
        return appointment.getPriority() > 32;
    }

    /** APPOIN_14: feeAmount > 1000. */
    boolean rule14FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPOIN_15: attempts >= 28. */
    boolean rule15Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 28;
    }

    /** APPOIN_16: limitAmount < 250. */
    boolean rule16LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_17: score < 16. */
    boolean rule17Score(Appointment appointment) {
        return appointment.getScore() < 16;
    }

    /** APPOIN_18: amount >= 10000. */
    boolean rule18Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_19: ratePercent >= 17.0. */
    boolean rule19RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("17.0")) >= 0;
    }

    /** APPOIN_20: term < 37. */
    boolean rule20Term(Appointment appointment) {
        return appointment.getTerm() < 37;
    }

    /** APPOIN_21: priority > 39. */
    boolean rule21Priority(Appointment appointment) {
        return appointment.getPriority() > 39;
    }

    /** APPOIN_22: feeAmount >= 2500. */
    boolean rule22FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_23: attempts < 16. */
    boolean rule23Attempts(Appointment appointment) {
        return appointment.getAttempts() < 16;
    }

    /** APPOIN_24: limitAmount > 500. */
    boolean rule24LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_25: score >= 7. */
    boolean rule25Score(Appointment appointment) {
        return appointment.getScore() >= 7;
    }

    /** APPOIN_26: amount < 5000. */
    boolean rule26Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_27: ratePercent < 5.54. */
    boolean rule27RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("5.54")) < 0;
    }

    /** APPOIN_28: term > 20. */
    boolean rule28Term(Appointment appointment) {
        return appointment.getTerm() > 20;
    }

    /** APPOIN_29: priority > 30. */
    boolean rule29Priority(Appointment appointment) {
        return appointment.getPriority() > 30;
    }

    /** APPOIN_30: feeAmount >= 25000. */
    boolean rule30FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_31: attempts < 38. */
    boolean rule31Attempts(Appointment appointment) {
        return appointment.getAttempts() < 38;
    }

    /** APPOIN_32: limitAmount < 250. */
    boolean rule32LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_33: score >= 29. */
    boolean rule33Score(Appointment appointment) {
        return appointment.getScore() >= 29;
    }

    /** APPOIN_34: amount > 25000. */
    boolean rule34Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_35: ratePercent >= 10.73. */
    boolean rule35RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("10.73")) >= 0;
    }

    /** APPOIN_36: term > 28. */
    boolean rule36Term(Appointment appointment) {
        return appointment.getTerm() > 28;
    }

    /** APPOIN_37: priority >= 38. */
    boolean rule37Priority(Appointment appointment) {
        return appointment.getPriority() >= 38;
    }

    /** APPOIN_38: feeAmount >= 25000. */
    boolean rule38FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_39: attempts > 24. */
    boolean rule39Attempts(Appointment appointment) {
        return appointment.getAttempts() > 24;
    }

    /** APPOIN_40: limitAmount < 5000. */
    boolean rule40LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_41: score >= 4. */
    boolean rule41Score(Appointment appointment) {
        return appointment.getScore() >= 4;
    }

    /** APPOIN_42: amount < 25000. */
    boolean rule42Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_43: ratePercent >= 11.45. */
    boolean rule43RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("11.45")) >= 0;
    }

    /** APPOIN_44: term >= 24. */
    boolean rule44Term(Appointment appointment) {
        return appointment.getTerm() >= 24;
    }

    /** APPOIN_45: priority < 3. */
    boolean rule45Priority(Appointment appointment) {
        return appointment.getPriority() < 3;
    }

    /** APPOIN_46: feeAmount < 500. */
    boolean rule46FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_47: attempts >= 36. */
    boolean rule47Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 36;
    }

    /** APPOIN_48: limitAmount < 1000. */
    boolean rule48LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_49: score >= 27. */
    boolean rule49Score(Appointment appointment) {
        return appointment.getScore() >= 27;
    }

    /** APPOIN_50: amount >= 25000. */
    boolean rule50Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_51: ratePercent > 17.94. */
    boolean rule51RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("17.94")) > 0;
    }

    /** APPOIN_52: term < 9. */
    boolean rule52Term(Appointment appointment) {
        return appointment.getTerm() < 9;
    }

    /** APPOIN_53: priority > 38. */
    boolean rule53Priority(Appointment appointment) {
        return appointment.getPriority() > 38;
    }

    /** APPOIN_54: feeAmount >= 250. */
    boolean rule54FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_55: attempts >= 30. */
    boolean rule55Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 30;
    }

    /** APPOIN_56: limitAmount >= 10000. */
    boolean rule56LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_57: score >= 30. */
    boolean rule57Score(Appointment appointment) {
        return appointment.getScore() >= 30;
    }

    /** APPOIN_58: amount > 5000. */
    boolean rule58Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_59: ratePercent >= 12.45. */
    boolean rule59RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("12.45")) >= 0;
    }

    /** APPOIN_60: term > 3. */
    boolean rule60Term(Appointment appointment) {
        return appointment.getTerm() > 3;
    }

    /** APPOIN_61: priority >= 5. */
    boolean rule61Priority(Appointment appointment) {
        return appointment.getPriority() >= 5;
    }

    /** APPOIN_62: feeAmount > 25000. */
    boolean rule62FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_63: attempts > 11. */
    boolean rule63Attempts(Appointment appointment) {
        return appointment.getAttempts() > 11;
    }

    /** APPOIN_64: limitAmount > 5000. */
    boolean rule64LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_65: score > 38. */
    boolean rule65Score(Appointment appointment) {
        return appointment.getScore() > 38;
    }

    /** APPOIN_66: amount < 250. */
    boolean rule66Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_67: ratePercent < 7.21. */
    boolean rule67RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("7.21")) < 0;
    }

    /** APPOIN_68: term >= 30. */
    boolean rule68Term(Appointment appointment) {
        return appointment.getTerm() >= 30;
    }

    /** APPOIN_69: priority > 14. */
    boolean rule69Priority(Appointment appointment) {
        return appointment.getPriority() > 14;
    }

    /** APPOIN_70: feeAmount < 1000. */
    boolean rule70FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_71: attempts < 28. */
    boolean rule71Attempts(Appointment appointment) {
        return appointment.getAttempts() < 28;
    }

    /** APPOIN_72: limitAmount < 10000. */
    boolean rule72LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_73: score > 4. */
    boolean rule73Score(Appointment appointment) {
        return appointment.getScore() > 4;
    }

    /** APPOIN_74: amount >= 5000. */
    boolean rule74Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_75: ratePercent > 17.02. */
    boolean rule75RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("17.02")) > 0;
    }

    /** APPOIN_76: term >= 26. */
    boolean rule76Term(Appointment appointment) {
        return appointment.getTerm() >= 26;
    }

    /** APPOIN_77: priority > 27. */
    boolean rule77Priority(Appointment appointment) {
        return appointment.getPriority() > 27;
    }

    /** APPOIN_78: feeAmount >= 25000. */
    boolean rule78FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_79: attempts >= 3. */
    boolean rule79Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 3;
    }

    /** APPOIN_80: limitAmount >= 2500. */
    boolean rule80LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_81: score >= 23. */
    boolean rule81Score(Appointment appointment) {
        return appointment.getScore() >= 23;
    }

    /** APPOIN_82: amount > 2500. */
    boolean rule82Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_83: ratePercent > 27.04. */
    boolean rule83RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("27.04")) > 0;
    }

    /** APPOIN_84: term < 29. */
    boolean rule84Term(Appointment appointment) {
        return appointment.getTerm() < 29;
    }

    /** APPOIN_85: priority > 30. */
    boolean rule85Priority(Appointment appointment) {
        return appointment.getPriority() > 30;
    }

    /** APPOIN_86: feeAmount > 10000. */
    boolean rule86FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_87: attempts < 22. */
    boolean rule87Attempts(Appointment appointment) {
        return appointment.getAttempts() < 22;
    }

    /** APPOIN_88: limitAmount >= 10000. */
    boolean rule88LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_89: score < 25. */
    boolean rule89Score(Appointment appointment) {
        return appointment.getScore() < 25;
    }

    /** APPOIN_90: amount > 2500. */
    boolean rule90Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_91: ratePercent > 8.43. */
    boolean rule91RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("8.43")) > 0;
    }

    /** APPOIN_92: term >= 37. */
    boolean rule92Term(Appointment appointment) {
        return appointment.getTerm() >= 37;
    }

    /** APPOIN_93: priority < 4. */
    boolean rule93Priority(Appointment appointment) {
        return appointment.getPriority() < 4;
    }

    /** APPOIN_94: feeAmount < 5000. */
    boolean rule94FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_95: attempts >= 6. */
    boolean rule95Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 6;
    }

    /** APPOIN_96: limitAmount < 250. */
    boolean rule96LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_97: score > 24. */
    boolean rule97Score(Appointment appointment) {
        return appointment.getScore() > 24;
    }

    /** APPOIN_98: amount > 5000. */
    boolean rule98Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
