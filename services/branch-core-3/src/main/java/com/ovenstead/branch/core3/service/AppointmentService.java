package com.ovenstead.branch.core3.service;

import com.ovenstead.branch.core3.domain.Appointment;
import com.ovenstead.branch.core3.repository.AppointmentRepository;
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
        if (rule1FeeAmount(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2Amount(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3LimitAmount(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4RatePercent(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5Term(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6Priority(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7Score(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8Attempts(appointment)) {
            problems.add("APPOIN_08");
        }
        if (rule9FeeAmount(appointment)) {
            problems.add("APPOIN_09");
        }
        if (rule10Amount(appointment)) {
            problems.add("APPOIN_10");
        }
        if (rule11LimitAmount(appointment)) {
            problems.add("APPOIN_11");
        }
        if (rule12RatePercent(appointment)) {
            problems.add("APPOIN_12");
        }
        if (rule13Term(appointment)) {
            problems.add("APPOIN_13");
        }
        if (rule14Priority(appointment)) {
            problems.add("APPOIN_14");
        }
        if (rule15Score(appointment)) {
            problems.add("APPOIN_15");
        }
        if (rule16Attempts(appointment)) {
            problems.add("APPOIN_16");
        }
        if (rule17FeeAmount(appointment)) {
            problems.add("APPOIN_17");
        }
        if (rule18Amount(appointment)) {
            problems.add("APPOIN_18");
        }
        if (rule19LimitAmount(appointment)) {
            problems.add("APPOIN_19");
        }
        if (rule20RatePercent(appointment)) {
            problems.add("APPOIN_20");
        }
        if (rule21Term(appointment)) {
            problems.add("APPOIN_21");
        }
        if (rule22Priority(appointment)) {
            problems.add("APPOIN_22");
        }
        if (rule23Score(appointment)) {
            problems.add("APPOIN_23");
        }
        if (rule24Attempts(appointment)) {
            problems.add("APPOIN_24");
        }
        if (rule25FeeAmount(appointment)) {
            problems.add("APPOIN_25");
        }
        if (rule26Amount(appointment)) {
            problems.add("APPOIN_26");
        }
        if (rule27LimitAmount(appointment)) {
            problems.add("APPOIN_27");
        }
        if (rule28RatePercent(appointment)) {
            problems.add("APPOIN_28");
        }
        if (rule29Term(appointment)) {
            problems.add("APPOIN_29");
        }
        if (rule30Priority(appointment)) {
            problems.add("APPOIN_30");
        }
        if (rule31Score(appointment)) {
            problems.add("APPOIN_31");
        }
        if (rule32Attempts(appointment)) {
            problems.add("APPOIN_32");
        }
        if (rule33FeeAmount(appointment)) {
            problems.add("APPOIN_33");
        }
        if (rule34Amount(appointment)) {
            problems.add("APPOIN_34");
        }
        if (rule35LimitAmount(appointment)) {
            problems.add("APPOIN_35");
        }
        if (rule36RatePercent(appointment)) {
            problems.add("APPOIN_36");
        }
        if (rule37Term(appointment)) {
            problems.add("APPOIN_37");
        }
        if (rule38Priority(appointment)) {
            problems.add("APPOIN_38");
        }
        if (rule39Score(appointment)) {
            problems.add("APPOIN_39");
        }
        if (rule40Attempts(appointment)) {
            problems.add("APPOIN_40");
        }
        if (rule41FeeAmount(appointment)) {
            problems.add("APPOIN_41");
        }
        if (rule42Amount(appointment)) {
            problems.add("APPOIN_42");
        }
        if (rule43LimitAmount(appointment)) {
            problems.add("APPOIN_43");
        }
        if (rule44RatePercent(appointment)) {
            problems.add("APPOIN_44");
        }
        if (rule45Term(appointment)) {
            problems.add("APPOIN_45");
        }
        if (rule46Priority(appointment)) {
            problems.add("APPOIN_46");
        }
        if (rule47Score(appointment)) {
            problems.add("APPOIN_47");
        }
        if (rule48Attempts(appointment)) {
            problems.add("APPOIN_48");
        }
        if (rule49FeeAmount(appointment)) {
            problems.add("APPOIN_49");
        }
        if (rule50Amount(appointment)) {
            problems.add("APPOIN_50");
        }
        if (rule51LimitAmount(appointment)) {
            problems.add("APPOIN_51");
        }
        if (rule52RatePercent(appointment)) {
            problems.add("APPOIN_52");
        }
        if (rule53Term(appointment)) {
            problems.add("APPOIN_53");
        }
        if (rule54Priority(appointment)) {
            problems.add("APPOIN_54");
        }
        if (rule55Score(appointment)) {
            problems.add("APPOIN_55");
        }
        if (rule56Attempts(appointment)) {
            problems.add("APPOIN_56");
        }
        if (rule57FeeAmount(appointment)) {
            problems.add("APPOIN_57");
        }
        if (rule58Amount(appointment)) {
            problems.add("APPOIN_58");
        }
        if (rule59LimitAmount(appointment)) {
            problems.add("APPOIN_59");
        }
        if (rule60RatePercent(appointment)) {
            problems.add("APPOIN_60");
        }
        if (rule61Term(appointment)) {
            problems.add("APPOIN_61");
        }
        if (rule62Priority(appointment)) {
            problems.add("APPOIN_62");
        }
        if (rule63Score(appointment)) {
            problems.add("APPOIN_63");
        }
        if (rule64Attempts(appointment)) {
            problems.add("APPOIN_64");
        }
        if (rule65FeeAmount(appointment)) {
            problems.add("APPOIN_65");
        }
        if (rule66Amount(appointment)) {
            problems.add("APPOIN_66");
        }
        if (rule67LimitAmount(appointment)) {
            problems.add("APPOIN_67");
        }
        if (rule68RatePercent(appointment)) {
            problems.add("APPOIN_68");
        }
        if (rule69Term(appointment)) {
            problems.add("APPOIN_69");
        }
        if (rule70Priority(appointment)) {
            problems.add("APPOIN_70");
        }
        if (rule71Score(appointment)) {
            problems.add("APPOIN_71");
        }
        if (rule72Attempts(appointment)) {
            problems.add("APPOIN_72");
        }
        if (rule73FeeAmount(appointment)) {
            problems.add("APPOIN_73");
        }
        if (rule74Amount(appointment)) {
            problems.add("APPOIN_74");
        }
        if (rule75LimitAmount(appointment)) {
            problems.add("APPOIN_75");
        }
        if (rule76RatePercent(appointment)) {
            problems.add("APPOIN_76");
        }
        if (rule77Term(appointment)) {
            problems.add("APPOIN_77");
        }
        if (rule78Priority(appointment)) {
            problems.add("APPOIN_78");
        }
        if (rule79Score(appointment)) {
            problems.add("APPOIN_79");
        }
        if (rule80Attempts(appointment)) {
            problems.add("APPOIN_80");
        }
        if (rule81FeeAmount(appointment)) {
            problems.add("APPOIN_81");
        }
        if (rule82Amount(appointment)) {
            problems.add("APPOIN_82");
        }
        if (rule83LimitAmount(appointment)) {
            problems.add("APPOIN_83");
        }
        if (rule84RatePercent(appointment)) {
            problems.add("APPOIN_84");
        }
        if (rule85Term(appointment)) {
            problems.add("APPOIN_85");
        }
        if (rule86Priority(appointment)) {
            problems.add("APPOIN_86");
        }
        if (rule87Score(appointment)) {
            problems.add("APPOIN_87");
        }
        if (rule88Attempts(appointment)) {
            problems.add("APPOIN_88");
        }
        if (rule89FeeAmount(appointment)) {
            problems.add("APPOIN_89");
        }
        if (rule90Amount(appointment)) {
            problems.add("APPOIN_90");
        }
        if (rule91LimitAmount(appointment)) {
            problems.add("APPOIN_91");
        }
        if (rule92RatePercent(appointment)) {
            problems.add("APPOIN_92");
        }
        if (rule93Term(appointment)) {
            problems.add("APPOIN_93");
        }
        if (rule94Priority(appointment)) {
            problems.add("APPOIN_94");
        }
        if (rule95Score(appointment)) {
            problems.add("APPOIN_95");
        }
        if (rule96Attempts(appointment)) {
            problems.add("APPOIN_96");
        }
        if (rule97FeeAmount(appointment)) {
            problems.add("APPOIN_97");
        }
        if (rule98Amount(appointment)) {
            problems.add("APPOIN_98");
        }
        return problems;
    }

    /** APPOIN_01: feeAmount >= 2500. */
    boolean rule1FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_02: amount >= 2500. */
    boolean rule2Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_03: limitAmount >= 250. */
    boolean rule3LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_04: ratePercent >= 6.48. */
    boolean rule4RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("6.48")) >= 0;
    }

    /** APPOIN_05: term >= 6. */
    boolean rule5Term(Appointment appointment) {
        return appointment.getTerm() >= 6;
    }

    /** APPOIN_06: priority >= 40. */
    boolean rule6Priority(Appointment appointment) {
        return appointment.getPriority() >= 40;
    }

    /** APPOIN_07: score < 34. */
    boolean rule7Score(Appointment appointment) {
        return appointment.getScore() < 34;
    }

    /** APPOIN_08: attempts > 2. */
    boolean rule8Attempts(Appointment appointment) {
        return appointment.getAttempts() > 2;
    }

    /** APPOIN_09: feeAmount < 2500. */
    boolean rule9FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPOIN_10: amount > 5000. */
    boolean rule10Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_11: limitAmount < 2500. */
    boolean rule11LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPOIN_12: ratePercent > 6.32. */
    boolean rule12RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("6.32")) > 0;
    }

    /** APPOIN_13: term < 25. */
    boolean rule13Term(Appointment appointment) {
        return appointment.getTerm() < 25;
    }

    /** APPOIN_14: priority >= 23. */
    boolean rule14Priority(Appointment appointment) {
        return appointment.getPriority() >= 23;
    }

    /** APPOIN_15: score >= 13. */
    boolean rule15Score(Appointment appointment) {
        return appointment.getScore() >= 13;
    }

    /** APPOIN_16: attempts < 21. */
    boolean rule16Attempts(Appointment appointment) {
        return appointment.getAttempts() < 21;
    }

    /** APPOIN_17: feeAmount > 5000. */
    boolean rule17FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_18: amount < 2500. */
    boolean rule18Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPOIN_19: limitAmount > 25000. */
    boolean rule19LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_20: ratePercent < 14.0. */
    boolean rule20RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("14.0")) < 0;
    }

    /** APPOIN_21: term < 25. */
    boolean rule21Term(Appointment appointment) {
        return appointment.getTerm() < 25;
    }

    /** APPOIN_22: priority >= 6. */
    boolean rule22Priority(Appointment appointment) {
        return appointment.getPriority() >= 6;
    }

    /** APPOIN_23: score < 31. */
    boolean rule23Score(Appointment appointment) {
        return appointment.getScore() < 31;
    }

    /** APPOIN_24: attempts < 8. */
    boolean rule24Attempts(Appointment appointment) {
        return appointment.getAttempts() < 8;
    }

    /** APPOIN_25: feeAmount > 250. */
    boolean rule25FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_26: amount < 1000. */
    boolean rule26Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_27: limitAmount > 5000. */
    boolean rule27LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_28: ratePercent < 20.42. */
    boolean rule28RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("20.42")) < 0;
    }

    /** APPOIN_29: term > 5. */
    boolean rule29Term(Appointment appointment) {
        return appointment.getTerm() > 5;
    }

    /** APPOIN_30: priority >= 40. */
    boolean rule30Priority(Appointment appointment) {
        return appointment.getPriority() >= 40;
    }

    /** APPOIN_31: score < 33. */
    boolean rule31Score(Appointment appointment) {
        return appointment.getScore() < 33;
    }

    /** APPOIN_32: attempts >= 29. */
    boolean rule32Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 29;
    }

    /** APPOIN_33: feeAmount > 2500. */
    boolean rule33FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_34: amount >= 25000. */
    boolean rule34Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_35: limitAmount < 5000. */
    boolean rule35LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_36: ratePercent > 26.86. */
    boolean rule36RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("26.86")) > 0;
    }

    /** APPOIN_37: term >= 8. */
    boolean rule37Term(Appointment appointment) {
        return appointment.getTerm() >= 8;
    }

    /** APPOIN_38: priority > 31. */
    boolean rule38Priority(Appointment appointment) {
        return appointment.getPriority() > 31;
    }

    /** APPOIN_39: score > 3. */
    boolean rule39Score(Appointment appointment) {
        return appointment.getScore() > 3;
    }

    /** APPOIN_40: attempts >= 37. */
    boolean rule40Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 37;
    }

    /** APPOIN_41: feeAmount < 1000. */
    boolean rule41FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_42: amount < 5000. */
    boolean rule42Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_43: limitAmount >= 10000. */
    boolean rule43LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_44: ratePercent >= 9.01. */
    boolean rule44RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("9.01")) >= 0;
    }

    /** APPOIN_45: term > 27. */
    boolean rule45Term(Appointment appointment) {
        return appointment.getTerm() > 27;
    }

    /** APPOIN_46: priority >= 37. */
    boolean rule46Priority(Appointment appointment) {
        return appointment.getPriority() >= 37;
    }

    /** APPOIN_47: score > 34. */
    boolean rule47Score(Appointment appointment) {
        return appointment.getScore() > 34;
    }

    /** APPOIN_48: attempts > 21. */
    boolean rule48Attempts(Appointment appointment) {
        return appointment.getAttempts() > 21;
    }

    /** APPOIN_49: feeAmount < 2500. */
    boolean rule49FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPOIN_50: amount < 500. */
    boolean rule50Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_51: limitAmount < 500. */
    boolean rule51LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_52: ratePercent >= 10.98. */
    boolean rule52RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("10.98")) >= 0;
    }

    /** APPOIN_53: term > 40. */
    boolean rule53Term(Appointment appointment) {
        return appointment.getTerm() > 40;
    }

    /** APPOIN_54: priority > 23. */
    boolean rule54Priority(Appointment appointment) {
        return appointment.getPriority() > 23;
    }

    /** APPOIN_55: score < 25. */
    boolean rule55Score(Appointment appointment) {
        return appointment.getScore() < 25;
    }

    /** APPOIN_56: attempts > 30. */
    boolean rule56Attempts(Appointment appointment) {
        return appointment.getAttempts() > 30;
    }

    /** APPOIN_57: feeAmount < 5000. */
    boolean rule57FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_58: amount < 500. */
    boolean rule58Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_59: limitAmount < 500. */
    boolean rule59LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_60: ratePercent > 11.66. */
    boolean rule60RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("11.66")) > 0;
    }

    /** APPOIN_61: term > 2. */
    boolean rule61Term(Appointment appointment) {
        return appointment.getTerm() > 2;
    }

    /** APPOIN_62: priority > 8. */
    boolean rule62Priority(Appointment appointment) {
        return appointment.getPriority() > 8;
    }

    /** APPOIN_63: score >= 2. */
    boolean rule63Score(Appointment appointment) {
        return appointment.getScore() >= 2;
    }

    /** APPOIN_64: attempts < 31. */
    boolean rule64Attempts(Appointment appointment) {
        return appointment.getAttempts() < 31;
    }

    /** APPOIN_65: feeAmount < 5000. */
    boolean rule65FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_66: amount >= 5000. */
    boolean rule66Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_67: limitAmount > 10000. */
    boolean rule67LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_68: ratePercent > 21.92. */
    boolean rule68RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("21.92")) > 0;
    }

    /** APPOIN_69: term > 10. */
    boolean rule69Term(Appointment appointment) {
        return appointment.getTerm() > 10;
    }

    /** APPOIN_70: priority < 31. */
    boolean rule70Priority(Appointment appointment) {
        return appointment.getPriority() < 31;
    }

    /** APPOIN_71: score < 8. */
    boolean rule71Score(Appointment appointment) {
        return appointment.getScore() < 8;
    }

    /** APPOIN_72: attempts > 12. */
    boolean rule72Attempts(Appointment appointment) {
        return appointment.getAttempts() > 12;
    }

    /** APPOIN_73: feeAmount > 1000. */
    boolean rule73FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPOIN_74: amount > 500. */
    boolean rule74Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_75: limitAmount > 500. */
    boolean rule75LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_76: ratePercent > 29.81. */
    boolean rule76RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("29.81")) > 0;
    }

    /** APPOIN_77: term < 25. */
    boolean rule77Term(Appointment appointment) {
        return appointment.getTerm() < 25;
    }

    /** APPOIN_78: priority >= 31. */
    boolean rule78Priority(Appointment appointment) {
        return appointment.getPriority() >= 31;
    }

    /** APPOIN_79: score < 26. */
    boolean rule79Score(Appointment appointment) {
        return appointment.getScore() < 26;
    }

    /** APPOIN_80: attempts < 19. */
    boolean rule80Attempts(Appointment appointment) {
        return appointment.getAttempts() < 19;
    }

    /** APPOIN_81: feeAmount >= 25000. */
    boolean rule81FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_82: amount >= 5000. */
    boolean rule82Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_83: limitAmount < 500. */
    boolean rule83LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_84: ratePercent >= 2.1. */
    boolean rule84RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("2.1")) >= 0;
    }

    /** APPOIN_85: term < 11. */
    boolean rule85Term(Appointment appointment) {
        return appointment.getTerm() < 11;
    }

    /** APPOIN_86: priority >= 8. */
    boolean rule86Priority(Appointment appointment) {
        return appointment.getPriority() >= 8;
    }

    /** APPOIN_87: score > 8. */
    boolean rule87Score(Appointment appointment) {
        return appointment.getScore() > 8;
    }

    /** APPOIN_88: attempts < 4. */
    boolean rule88Attempts(Appointment appointment) {
        return appointment.getAttempts() < 4;
    }

    /** APPOIN_89: feeAmount >= 2500. */
    boolean rule89FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_90: amount > 25000. */
    boolean rule90Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_91: limitAmount > 250. */
    boolean rule91LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_92: ratePercent >= 3.6. */
    boolean rule92RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("3.6")) >= 0;
    }

    /** APPOIN_93: term > 37. */
    boolean rule93Term(Appointment appointment) {
        return appointment.getTerm() > 37;
    }

    /** APPOIN_94: priority > 35. */
    boolean rule94Priority(Appointment appointment) {
        return appointment.getPriority() > 35;
    }

    /** APPOIN_95: score >= 2. */
    boolean rule95Score(Appointment appointment) {
        return appointment.getScore() >= 2;
    }

    /** APPOIN_96: attempts < 38. */
    boolean rule96Attempts(Appointment appointment) {
        return appointment.getAttempts() < 38;
    }

    /** APPOIN_97: feeAmount >= 500. */
    boolean rule97FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPOIN_98: amount < 1000. */
    boolean rule98Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
