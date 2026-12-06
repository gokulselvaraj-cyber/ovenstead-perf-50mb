package com.ovenstead.branch.rules2.service;

import com.ovenstead.branch.rules2.domain.Appointment;
import com.ovenstead.branch.rules2.repository.AppointmentRepository;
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
        if (rule1RatePercent(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2Priority(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3LimitAmount(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4Attempts(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5Term(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6FeeAmount(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7Score(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8Amount(appointment)) {
            problems.add("APPOIN_08");
        }
        if (rule9RatePercent(appointment)) {
            problems.add("APPOIN_09");
        }
        if (rule10Priority(appointment)) {
            problems.add("APPOIN_10");
        }
        if (rule11LimitAmount(appointment)) {
            problems.add("APPOIN_11");
        }
        if (rule12Attempts(appointment)) {
            problems.add("APPOIN_12");
        }
        if (rule13Term(appointment)) {
            problems.add("APPOIN_13");
        }
        if (rule14FeeAmount(appointment)) {
            problems.add("APPOIN_14");
        }
        if (rule15Score(appointment)) {
            problems.add("APPOIN_15");
        }
        if (rule16Amount(appointment)) {
            problems.add("APPOIN_16");
        }
        if (rule17RatePercent(appointment)) {
            problems.add("APPOIN_17");
        }
        if (rule18Priority(appointment)) {
            problems.add("APPOIN_18");
        }
        if (rule19LimitAmount(appointment)) {
            problems.add("APPOIN_19");
        }
        if (rule20Attempts(appointment)) {
            problems.add("APPOIN_20");
        }
        if (rule21Term(appointment)) {
            problems.add("APPOIN_21");
        }
        if (rule22FeeAmount(appointment)) {
            problems.add("APPOIN_22");
        }
        if (rule23Score(appointment)) {
            problems.add("APPOIN_23");
        }
        if (rule24Amount(appointment)) {
            problems.add("APPOIN_24");
        }
        if (rule25RatePercent(appointment)) {
            problems.add("APPOIN_25");
        }
        if (rule26Priority(appointment)) {
            problems.add("APPOIN_26");
        }
        if (rule27LimitAmount(appointment)) {
            problems.add("APPOIN_27");
        }
        if (rule28Attempts(appointment)) {
            problems.add("APPOIN_28");
        }
        if (rule29Term(appointment)) {
            problems.add("APPOIN_29");
        }
        if (rule30FeeAmount(appointment)) {
            problems.add("APPOIN_30");
        }
        if (rule31Score(appointment)) {
            problems.add("APPOIN_31");
        }
        if (rule32Amount(appointment)) {
            problems.add("APPOIN_32");
        }
        if (rule33RatePercent(appointment)) {
            problems.add("APPOIN_33");
        }
        if (rule34Priority(appointment)) {
            problems.add("APPOIN_34");
        }
        if (rule35LimitAmount(appointment)) {
            problems.add("APPOIN_35");
        }
        if (rule36Attempts(appointment)) {
            problems.add("APPOIN_36");
        }
        if (rule37Term(appointment)) {
            problems.add("APPOIN_37");
        }
        if (rule38FeeAmount(appointment)) {
            problems.add("APPOIN_38");
        }
        if (rule39Score(appointment)) {
            problems.add("APPOIN_39");
        }
        if (rule40Amount(appointment)) {
            problems.add("APPOIN_40");
        }
        if (rule41RatePercent(appointment)) {
            problems.add("APPOIN_41");
        }
        if (rule42Priority(appointment)) {
            problems.add("APPOIN_42");
        }
        if (rule43LimitAmount(appointment)) {
            problems.add("APPOIN_43");
        }
        if (rule44Attempts(appointment)) {
            problems.add("APPOIN_44");
        }
        if (rule45Term(appointment)) {
            problems.add("APPOIN_45");
        }
        if (rule46FeeAmount(appointment)) {
            problems.add("APPOIN_46");
        }
        if (rule47Score(appointment)) {
            problems.add("APPOIN_47");
        }
        if (rule48Amount(appointment)) {
            problems.add("APPOIN_48");
        }
        if (rule49RatePercent(appointment)) {
            problems.add("APPOIN_49");
        }
        if (rule50Priority(appointment)) {
            problems.add("APPOIN_50");
        }
        if (rule51LimitAmount(appointment)) {
            problems.add("APPOIN_51");
        }
        if (rule52Attempts(appointment)) {
            problems.add("APPOIN_52");
        }
        if (rule53Term(appointment)) {
            problems.add("APPOIN_53");
        }
        if (rule54FeeAmount(appointment)) {
            problems.add("APPOIN_54");
        }
        if (rule55Score(appointment)) {
            problems.add("APPOIN_55");
        }
        if (rule56Amount(appointment)) {
            problems.add("APPOIN_56");
        }
        if (rule57RatePercent(appointment)) {
            problems.add("APPOIN_57");
        }
        if (rule58Priority(appointment)) {
            problems.add("APPOIN_58");
        }
        if (rule59LimitAmount(appointment)) {
            problems.add("APPOIN_59");
        }
        if (rule60Attempts(appointment)) {
            problems.add("APPOIN_60");
        }
        if (rule61Term(appointment)) {
            problems.add("APPOIN_61");
        }
        if (rule62FeeAmount(appointment)) {
            problems.add("APPOIN_62");
        }
        if (rule63Score(appointment)) {
            problems.add("APPOIN_63");
        }
        if (rule64Amount(appointment)) {
            problems.add("APPOIN_64");
        }
        if (rule65RatePercent(appointment)) {
            problems.add("APPOIN_65");
        }
        if (rule66Priority(appointment)) {
            problems.add("APPOIN_66");
        }
        if (rule67LimitAmount(appointment)) {
            problems.add("APPOIN_67");
        }
        if (rule68Attempts(appointment)) {
            problems.add("APPOIN_68");
        }
        if (rule69Term(appointment)) {
            problems.add("APPOIN_69");
        }
        if (rule70FeeAmount(appointment)) {
            problems.add("APPOIN_70");
        }
        if (rule71Score(appointment)) {
            problems.add("APPOIN_71");
        }
        if (rule72Amount(appointment)) {
            problems.add("APPOIN_72");
        }
        if (rule73RatePercent(appointment)) {
            problems.add("APPOIN_73");
        }
        if (rule74Priority(appointment)) {
            problems.add("APPOIN_74");
        }
        if (rule75LimitAmount(appointment)) {
            problems.add("APPOIN_75");
        }
        if (rule76Attempts(appointment)) {
            problems.add("APPOIN_76");
        }
        if (rule77Term(appointment)) {
            problems.add("APPOIN_77");
        }
        if (rule78FeeAmount(appointment)) {
            problems.add("APPOIN_78");
        }
        if (rule79Score(appointment)) {
            problems.add("APPOIN_79");
        }
        if (rule80Amount(appointment)) {
            problems.add("APPOIN_80");
        }
        if (rule81RatePercent(appointment)) {
            problems.add("APPOIN_81");
        }
        if (rule82Priority(appointment)) {
            problems.add("APPOIN_82");
        }
        if (rule83LimitAmount(appointment)) {
            problems.add("APPOIN_83");
        }
        if (rule84Attempts(appointment)) {
            problems.add("APPOIN_84");
        }
        if (rule85Term(appointment)) {
            problems.add("APPOIN_85");
        }
        if (rule86FeeAmount(appointment)) {
            problems.add("APPOIN_86");
        }
        if (rule87Score(appointment)) {
            problems.add("APPOIN_87");
        }
        if (rule88Amount(appointment)) {
            problems.add("APPOIN_88");
        }
        if (rule89RatePercent(appointment)) {
            problems.add("APPOIN_89");
        }
        if (rule90Priority(appointment)) {
            problems.add("APPOIN_90");
        }
        if (rule91LimitAmount(appointment)) {
            problems.add("APPOIN_91");
        }
        if (rule92Attempts(appointment)) {
            problems.add("APPOIN_92");
        }
        if (rule93Term(appointment)) {
            problems.add("APPOIN_93");
        }
        if (rule94FeeAmount(appointment)) {
            problems.add("APPOIN_94");
        }
        if (rule95Score(appointment)) {
            problems.add("APPOIN_95");
        }
        if (rule96Amount(appointment)) {
            problems.add("APPOIN_96");
        }
        if (rule97RatePercent(appointment)) {
            problems.add("APPOIN_97");
        }
        return problems;
    }

    /** APPOIN_01: ratePercent >= 10.98. */
    boolean rule1RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("10.98")) >= 0;
    }

    /** APPOIN_02: priority > 7. */
    boolean rule2Priority(Appointment appointment) {
        return appointment.getPriority() > 7;
    }

    /** APPOIN_03: limitAmount > 25000. */
    boolean rule3LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_04: attempts >= 19. */
    boolean rule4Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 19;
    }

    /** APPOIN_05: term < 16. */
    boolean rule5Term(Appointment appointment) {
        return appointment.getTerm() < 16;
    }

    /** APPOIN_06: feeAmount < 500. */
    boolean rule6FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_07: score < 2. */
    boolean rule7Score(Appointment appointment) {
        return appointment.getScore() < 2;
    }

    /** APPOIN_08: amount > 25000. */
    boolean rule8Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_09: ratePercent >= 10.73. */
    boolean rule9RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("10.73")) >= 0;
    }

    /** APPOIN_10: priority > 29. */
    boolean rule10Priority(Appointment appointment) {
        return appointment.getPriority() > 29;
    }

    /** APPOIN_11: limitAmount >= 250. */
    boolean rule11LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_12: attempts < 7. */
    boolean rule12Attempts(Appointment appointment) {
        return appointment.getAttempts() < 7;
    }

    /** APPOIN_13: term < 28. */
    boolean rule13Term(Appointment appointment) {
        return appointment.getTerm() < 28;
    }

    /** APPOIN_14: feeAmount > 10000. */
    boolean rule14FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_15: score >= 33. */
    boolean rule15Score(Appointment appointment) {
        return appointment.getScore() >= 33;
    }

    /** APPOIN_16: amount < 250. */
    boolean rule16Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_17: ratePercent >= 18.52. */
    boolean rule17RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("18.52")) >= 0;
    }

    /** APPOIN_18: priority < 2. */
    boolean rule18Priority(Appointment appointment) {
        return appointment.getPriority() < 2;
    }

    /** APPOIN_19: limitAmount >= 2500. */
    boolean rule19LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_20: attempts > 24. */
    boolean rule20Attempts(Appointment appointment) {
        return appointment.getAttempts() > 24;
    }

    /** APPOIN_21: term > 30. */
    boolean rule21Term(Appointment appointment) {
        return appointment.getTerm() > 30;
    }

    /** APPOIN_22: feeAmount < 250. */
    boolean rule22FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_23: score > 34. */
    boolean rule23Score(Appointment appointment) {
        return appointment.getScore() > 34;
    }

    /** APPOIN_24: amount > 10000. */
    boolean rule24Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_25: ratePercent < 5.04. */
    boolean rule25RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("5.04")) < 0;
    }

    /** APPOIN_26: priority >= 19. */
    boolean rule26Priority(Appointment appointment) {
        return appointment.getPriority() >= 19;
    }

    /** APPOIN_27: limitAmount < 250. */
    boolean rule27LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_28: attempts > 26. */
    boolean rule28Attempts(Appointment appointment) {
        return appointment.getAttempts() > 26;
    }

    /** APPOIN_29: term < 38. */
    boolean rule29Term(Appointment appointment) {
        return appointment.getTerm() < 38;
    }

    /** APPOIN_30: feeAmount < 500. */
    boolean rule30FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_31: score > 24. */
    boolean rule31Score(Appointment appointment) {
        return appointment.getScore() > 24;
    }

    /** APPOIN_32: amount >= 5000. */
    boolean rule32Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_33: ratePercent > 29.21. */
    boolean rule33RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("29.21")) > 0;
    }

    /** APPOIN_34: priority < 26. */
    boolean rule34Priority(Appointment appointment) {
        return appointment.getPriority() < 26;
    }

    /** APPOIN_35: limitAmount < 500. */
    boolean rule35LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_36: attempts < 7. */
    boolean rule36Attempts(Appointment appointment) {
        return appointment.getAttempts() < 7;
    }

    /** APPOIN_37: term < 10. */
    boolean rule37Term(Appointment appointment) {
        return appointment.getTerm() < 10;
    }

    /** APPOIN_38: feeAmount > 250. */
    boolean rule38FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_39: score >= 3. */
    boolean rule39Score(Appointment appointment) {
        return appointment.getScore() >= 3;
    }

    /** APPOIN_40: amount >= 25000. */
    boolean rule40Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_41: ratePercent > 7.97. */
    boolean rule41RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("7.97")) > 0;
    }

    /** APPOIN_42: priority > 36. */
    boolean rule42Priority(Appointment appointment) {
        return appointment.getPriority() > 36;
    }

    /** APPOIN_43: limitAmount > 500. */
    boolean rule43LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_44: attempts > 3. */
    boolean rule44Attempts(Appointment appointment) {
        return appointment.getAttempts() > 3;
    }

    /** APPOIN_45: term > 40. */
    boolean rule45Term(Appointment appointment) {
        return appointment.getTerm() > 40;
    }

    /** APPOIN_46: feeAmount < 250. */
    boolean rule46FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_47: score > 21. */
    boolean rule47Score(Appointment appointment) {
        return appointment.getScore() > 21;
    }

    /** APPOIN_48: amount < 1000. */
    boolean rule48Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_49: ratePercent < 13.18. */
    boolean rule49RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("13.18")) < 0;
    }

    /** APPOIN_50: priority < 31. */
    boolean rule50Priority(Appointment appointment) {
        return appointment.getPriority() < 31;
    }

    /** APPOIN_51: limitAmount < 250. */
    boolean rule51LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_52: attempts > 26. */
    boolean rule52Attempts(Appointment appointment) {
        return appointment.getAttempts() > 26;
    }

    /** APPOIN_53: term < 35. */
    boolean rule53Term(Appointment appointment) {
        return appointment.getTerm() < 35;
    }

    /** APPOIN_54: feeAmount > 250. */
    boolean rule54FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_55: score >= 3. */
    boolean rule55Score(Appointment appointment) {
        return appointment.getScore() >= 3;
    }

    /** APPOIN_56: amount >= 5000. */
    boolean rule56Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_57: ratePercent < 25.36. */
    boolean rule57RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("25.36")) < 0;
    }

    /** APPOIN_58: priority >= 9. */
    boolean rule58Priority(Appointment appointment) {
        return appointment.getPriority() >= 9;
    }

    /** APPOIN_59: limitAmount >= 2500. */
    boolean rule59LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_60: attempts < 30. */
    boolean rule60Attempts(Appointment appointment) {
        return appointment.getAttempts() < 30;
    }

    /** APPOIN_61: term < 28. */
    boolean rule61Term(Appointment appointment) {
        return appointment.getTerm() < 28;
    }

    /** APPOIN_62: feeAmount < 10000. */
    boolean rule62FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_63: score > 37. */
    boolean rule63Score(Appointment appointment) {
        return appointment.getScore() > 37;
    }

    /** APPOIN_64: amount < 1000. */
    boolean rule64Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_65: ratePercent >= 29.1. */
    boolean rule65RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("29.1")) >= 0;
    }

    /** APPOIN_66: priority < 34. */
    boolean rule66Priority(Appointment appointment) {
        return appointment.getPriority() < 34;
    }

    /** APPOIN_67: limitAmount >= 25000. */
    boolean rule67LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_68: attempts >= 10. */
    boolean rule68Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 10;
    }

    /** APPOIN_69: term > 4. */
    boolean rule69Term(Appointment appointment) {
        return appointment.getTerm() > 4;
    }

    /** APPOIN_70: feeAmount >= 500. */
    boolean rule70FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPOIN_71: score < 14. */
    boolean rule71Score(Appointment appointment) {
        return appointment.getScore() < 14;
    }

    /** APPOIN_72: amount >= 2500. */
    boolean rule72Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_73: ratePercent > 5.1. */
    boolean rule73RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("5.1")) > 0;
    }

    /** APPOIN_74: priority < 37. */
    boolean rule74Priority(Appointment appointment) {
        return appointment.getPriority() < 37;
    }

    /** APPOIN_75: limitAmount >= 25000. */
    boolean rule75LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_76: attempts > 6. */
    boolean rule76Attempts(Appointment appointment) {
        return appointment.getAttempts() > 6;
    }

    /** APPOIN_77: term >= 2. */
    boolean rule77Term(Appointment appointment) {
        return appointment.getTerm() >= 2;
    }

    /** APPOIN_78: feeAmount > 25000. */
    boolean rule78FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_79: score < 36. */
    boolean rule79Score(Appointment appointment) {
        return appointment.getScore() < 36;
    }

    /** APPOIN_80: amount > 250. */
    boolean rule80Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_81: ratePercent >= 12.11. */
    boolean rule81RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("12.11")) >= 0;
    }

    /** APPOIN_82: priority > 13. */
    boolean rule82Priority(Appointment appointment) {
        return appointment.getPriority() > 13;
    }

    /** APPOIN_83: limitAmount >= 1000. */
    boolean rule83LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPOIN_84: attempts >= 25. */
    boolean rule84Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 25;
    }

    /** APPOIN_85: term >= 12. */
    boolean rule85Term(Appointment appointment) {
        return appointment.getTerm() >= 12;
    }

    /** APPOIN_86: feeAmount > 2500. */
    boolean rule86FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_87: score > 6. */
    boolean rule87Score(Appointment appointment) {
        return appointment.getScore() > 6;
    }

    /** APPOIN_88: amount >= 2500. */
    boolean rule88Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_89: ratePercent >= 23.33. */
    boolean rule89RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("23.33")) >= 0;
    }

    /** APPOIN_90: priority < 36. */
    boolean rule90Priority(Appointment appointment) {
        return appointment.getPriority() < 36;
    }

    /** APPOIN_91: limitAmount < 500. */
    boolean rule91LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_92: attempts < 28. */
    boolean rule92Attempts(Appointment appointment) {
        return appointment.getAttempts() < 28;
    }

    /** APPOIN_93: term >= 14. */
    boolean rule93Term(Appointment appointment) {
        return appointment.getTerm() >= 14;
    }

    /** APPOIN_94: feeAmount < 250. */
    boolean rule94FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_95: score > 26. */
    boolean rule95Score(Appointment appointment) {
        return appointment.getScore() > 26;
    }

    /** APPOIN_96: amount < 5000. */
    boolean rule96Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_97: ratePercent >= 15.17. */
    boolean rule97RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("15.17")) >= 0;
    }
}
