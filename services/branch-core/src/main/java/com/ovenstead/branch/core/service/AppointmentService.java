package com.ovenstead.branch.core.service;

import com.ovenstead.branch.core.domain.Appointment;
import com.ovenstead.branch.core.repository.AppointmentRepository;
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
        if (rule1Term(appointment)) {
            problems.add("APPOIN_01");
        }
        if (rule2RatePercent(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3Amount(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4Priority(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5Attempts(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6Score(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7FeeAmount(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8LimitAmount(appointment)) {
            problems.add("APPOIN_08");
        }
        if (rule9Term(appointment)) {
            problems.add("APPOIN_09");
        }
        if (rule10RatePercent(appointment)) {
            problems.add("APPOIN_10");
        }
        if (rule11Amount(appointment)) {
            problems.add("APPOIN_11");
        }
        if (rule12Priority(appointment)) {
            problems.add("APPOIN_12");
        }
        if (rule13Attempts(appointment)) {
            problems.add("APPOIN_13");
        }
        if (rule14Score(appointment)) {
            problems.add("APPOIN_14");
        }
        if (rule15FeeAmount(appointment)) {
            problems.add("APPOIN_15");
        }
        if (rule16LimitAmount(appointment)) {
            problems.add("APPOIN_16");
        }
        if (rule17Term(appointment)) {
            problems.add("APPOIN_17");
        }
        if (rule18RatePercent(appointment)) {
            problems.add("APPOIN_18");
        }
        if (rule19Amount(appointment)) {
            problems.add("APPOIN_19");
        }
        if (rule20Priority(appointment)) {
            problems.add("APPOIN_20");
        }
        if (rule21Attempts(appointment)) {
            problems.add("APPOIN_21");
        }
        if (rule22Score(appointment)) {
            problems.add("APPOIN_22");
        }
        if (rule23FeeAmount(appointment)) {
            problems.add("APPOIN_23");
        }
        if (rule24LimitAmount(appointment)) {
            problems.add("APPOIN_24");
        }
        if (rule25Term(appointment)) {
            problems.add("APPOIN_25");
        }
        if (rule26RatePercent(appointment)) {
            problems.add("APPOIN_26");
        }
        if (rule27Amount(appointment)) {
            problems.add("APPOIN_27");
        }
        if (rule28Priority(appointment)) {
            problems.add("APPOIN_28");
        }
        if (rule29Attempts(appointment)) {
            problems.add("APPOIN_29");
        }
        if (rule30Score(appointment)) {
            problems.add("APPOIN_30");
        }
        if (rule31FeeAmount(appointment)) {
            problems.add("APPOIN_31");
        }
        if (rule32LimitAmount(appointment)) {
            problems.add("APPOIN_32");
        }
        if (rule33Term(appointment)) {
            problems.add("APPOIN_33");
        }
        if (rule34RatePercent(appointment)) {
            problems.add("APPOIN_34");
        }
        if (rule35Amount(appointment)) {
            problems.add("APPOIN_35");
        }
        if (rule36Priority(appointment)) {
            problems.add("APPOIN_36");
        }
        if (rule37Attempts(appointment)) {
            problems.add("APPOIN_37");
        }
        if (rule38Score(appointment)) {
            problems.add("APPOIN_38");
        }
        if (rule39FeeAmount(appointment)) {
            problems.add("APPOIN_39");
        }
        if (rule40LimitAmount(appointment)) {
            problems.add("APPOIN_40");
        }
        if (rule41Term(appointment)) {
            problems.add("APPOIN_41");
        }
        if (rule42RatePercent(appointment)) {
            problems.add("APPOIN_42");
        }
        if (rule43Amount(appointment)) {
            problems.add("APPOIN_43");
        }
        if (rule44Priority(appointment)) {
            problems.add("APPOIN_44");
        }
        if (rule45Attempts(appointment)) {
            problems.add("APPOIN_45");
        }
        if (rule46Score(appointment)) {
            problems.add("APPOIN_46");
        }
        if (rule47FeeAmount(appointment)) {
            problems.add("APPOIN_47");
        }
        if (rule48LimitAmount(appointment)) {
            problems.add("APPOIN_48");
        }
        if (rule49Term(appointment)) {
            problems.add("APPOIN_49");
        }
        if (rule50RatePercent(appointment)) {
            problems.add("APPOIN_50");
        }
        if (rule51Amount(appointment)) {
            problems.add("APPOIN_51");
        }
        if (rule52Priority(appointment)) {
            problems.add("APPOIN_52");
        }
        if (rule53Attempts(appointment)) {
            problems.add("APPOIN_53");
        }
        if (rule54Score(appointment)) {
            problems.add("APPOIN_54");
        }
        if (rule55FeeAmount(appointment)) {
            problems.add("APPOIN_55");
        }
        if (rule56LimitAmount(appointment)) {
            problems.add("APPOIN_56");
        }
        if (rule57Term(appointment)) {
            problems.add("APPOIN_57");
        }
        if (rule58RatePercent(appointment)) {
            problems.add("APPOIN_58");
        }
        if (rule59Amount(appointment)) {
            problems.add("APPOIN_59");
        }
        if (rule60Priority(appointment)) {
            problems.add("APPOIN_60");
        }
        if (rule61Attempts(appointment)) {
            problems.add("APPOIN_61");
        }
        if (rule62Score(appointment)) {
            problems.add("APPOIN_62");
        }
        if (rule63FeeAmount(appointment)) {
            problems.add("APPOIN_63");
        }
        if (rule64LimitAmount(appointment)) {
            problems.add("APPOIN_64");
        }
        if (rule65Term(appointment)) {
            problems.add("APPOIN_65");
        }
        if (rule66RatePercent(appointment)) {
            problems.add("APPOIN_66");
        }
        if (rule67Amount(appointment)) {
            problems.add("APPOIN_67");
        }
        if (rule68Priority(appointment)) {
            problems.add("APPOIN_68");
        }
        if (rule69Attempts(appointment)) {
            problems.add("APPOIN_69");
        }
        if (rule70Score(appointment)) {
            problems.add("APPOIN_70");
        }
        if (rule71FeeAmount(appointment)) {
            problems.add("APPOIN_71");
        }
        if (rule72LimitAmount(appointment)) {
            problems.add("APPOIN_72");
        }
        if (rule73Term(appointment)) {
            problems.add("APPOIN_73");
        }
        if (rule74RatePercent(appointment)) {
            problems.add("APPOIN_74");
        }
        if (rule75Amount(appointment)) {
            problems.add("APPOIN_75");
        }
        if (rule76Priority(appointment)) {
            problems.add("APPOIN_76");
        }
        if (rule77Attempts(appointment)) {
            problems.add("APPOIN_77");
        }
        if (rule78Score(appointment)) {
            problems.add("APPOIN_78");
        }
        if (rule79FeeAmount(appointment)) {
            problems.add("APPOIN_79");
        }
        if (rule80LimitAmount(appointment)) {
            problems.add("APPOIN_80");
        }
        if (rule81Term(appointment)) {
            problems.add("APPOIN_81");
        }
        if (rule82RatePercent(appointment)) {
            problems.add("APPOIN_82");
        }
        if (rule83Amount(appointment)) {
            problems.add("APPOIN_83");
        }
        if (rule84Priority(appointment)) {
            problems.add("APPOIN_84");
        }
        if (rule85Attempts(appointment)) {
            problems.add("APPOIN_85");
        }
        if (rule86Score(appointment)) {
            problems.add("APPOIN_86");
        }
        if (rule87FeeAmount(appointment)) {
            problems.add("APPOIN_87");
        }
        if (rule88LimitAmount(appointment)) {
            problems.add("APPOIN_88");
        }
        if (rule89Term(appointment)) {
            problems.add("APPOIN_89");
        }
        if (rule90RatePercent(appointment)) {
            problems.add("APPOIN_90");
        }
        if (rule91Amount(appointment)) {
            problems.add("APPOIN_91");
        }
        if (rule92Priority(appointment)) {
            problems.add("APPOIN_92");
        }
        if (rule93Attempts(appointment)) {
            problems.add("APPOIN_93");
        }
        if (rule94Score(appointment)) {
            problems.add("APPOIN_94");
        }
        if (rule95FeeAmount(appointment)) {
            problems.add("APPOIN_95");
        }
        if (rule96LimitAmount(appointment)) {
            problems.add("APPOIN_96");
        }
        if (rule97Term(appointment)) {
            problems.add("APPOIN_97");
        }
        return problems;
    }

    /** APPOIN_01: term >= 11. */
    boolean rule1Term(Appointment appointment) {
        return appointment.getTerm() >= 11;
    }

    /** APPOIN_02: ratePercent >= 29.8. */
    boolean rule2RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("29.8")) >= 0;
    }

    /** APPOIN_03: amount >= 250. */
    boolean rule3Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_04: priority > 28. */
    boolean rule4Priority(Appointment appointment) {
        return appointment.getPriority() > 28;
    }

    /** APPOIN_05: attempts > 40. */
    boolean rule5Attempts(Appointment appointment) {
        return appointment.getAttempts() > 40;
    }

    /** APPOIN_06: score > 8. */
    boolean rule6Score(Appointment appointment) {
        return appointment.getScore() > 8;
    }

    /** APPOIN_07: feeAmount >= 250. */
    boolean rule7FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_08: limitAmount >= 250. */
    boolean rule8LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_09: term < 12. */
    boolean rule9Term(Appointment appointment) {
        return appointment.getTerm() < 12;
    }

    /** APPOIN_10: ratePercent >= 7.34. */
    boolean rule10RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("7.34")) >= 0;
    }

    /** APPOIN_11: amount > 5000. */
    boolean rule11Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPOIN_12: priority < 11. */
    boolean rule12Priority(Appointment appointment) {
        return appointment.getPriority() < 11;
    }

    /** APPOIN_13: attempts > 21. */
    boolean rule13Attempts(Appointment appointment) {
        return appointment.getAttempts() > 21;
    }

    /** APPOIN_14: score > 31. */
    boolean rule14Score(Appointment appointment) {
        return appointment.getScore() > 31;
    }

    /** APPOIN_15: feeAmount >= 1000. */
    boolean rule15FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPOIN_16: limitAmount < 25000. */
    boolean rule16LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_17: term > 6. */
    boolean rule17Term(Appointment appointment) {
        return appointment.getTerm() > 6;
    }

    /** APPOIN_18: ratePercent > 6.26. */
    boolean rule18RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("6.26")) > 0;
    }

    /** APPOIN_19: amount >= 10000. */
    boolean rule19Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_20: priority >= 9. */
    boolean rule20Priority(Appointment appointment) {
        return appointment.getPriority() >= 9;
    }

    /** APPOIN_21: attempts < 23. */
    boolean rule21Attempts(Appointment appointment) {
        return appointment.getAttempts() < 23;
    }

    /** APPOIN_22: score >= 39. */
    boolean rule22Score(Appointment appointment) {
        return appointment.getScore() >= 39;
    }

    /** APPOIN_23: feeAmount < 10000. */
    boolean rule23FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_24: limitAmount < 25000. */
    boolean rule24LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_25: term < 32. */
    boolean rule25Term(Appointment appointment) {
        return appointment.getTerm() < 32;
    }

    /** APPOIN_26: ratePercent < 17.27. */
    boolean rule26RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("17.27")) < 0;
    }

    /** APPOIN_27: amount >= 10000. */
    boolean rule27Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_28: priority >= 4. */
    boolean rule28Priority(Appointment appointment) {
        return appointment.getPriority() >= 4;
    }

    /** APPOIN_29: attempts >= 22. */
    boolean rule29Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 22;
    }

    /** APPOIN_30: score < 5. */
    boolean rule30Score(Appointment appointment) {
        return appointment.getScore() < 5;
    }

    /** APPOIN_31: feeAmount >= 500. */
    boolean rule31FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPOIN_32: limitAmount > 2500. */
    boolean rule32LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_33: term >= 29. */
    boolean rule33Term(Appointment appointment) {
        return appointment.getTerm() >= 29;
    }

    /** APPOIN_34: ratePercent < 17.06. */
    boolean rule34RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("17.06")) < 0;
    }

    /** APPOIN_35: amount < 10000. */
    boolean rule35Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_36: priority > 6. */
    boolean rule36Priority(Appointment appointment) {
        return appointment.getPriority() > 6;
    }

    /** APPOIN_37: attempts < 19. */
    boolean rule37Attempts(Appointment appointment) {
        return appointment.getAttempts() < 19;
    }

    /** APPOIN_38: score > 31. */
    boolean rule38Score(Appointment appointment) {
        return appointment.getScore() > 31;
    }

    /** APPOIN_39: feeAmount > 500. */
    boolean rule39FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_40: limitAmount >= 2500. */
    boolean rule40LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_41: term < 34. */
    boolean rule41Term(Appointment appointment) {
        return appointment.getTerm() < 34;
    }

    /** APPOIN_42: ratePercent > 0.52. */
    boolean rule42RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("0.52")) > 0;
    }

    /** APPOIN_43: amount < 250. */
    boolean rule43Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_44: priority < 8. */
    boolean rule44Priority(Appointment appointment) {
        return appointment.getPriority() < 8;
    }

    /** APPOIN_45: attempts < 14. */
    boolean rule45Attempts(Appointment appointment) {
        return appointment.getAttempts() < 14;
    }

    /** APPOIN_46: score >= 11. */
    boolean rule46Score(Appointment appointment) {
        return appointment.getScore() >= 11;
    }

    /** APPOIN_47: feeAmount >= 250. */
    boolean rule47FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_48: limitAmount < 25000. */
    boolean rule48LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_49: term > 8. */
    boolean rule49Term(Appointment appointment) {
        return appointment.getTerm() > 8;
    }

    /** APPOIN_50: ratePercent < 22.57. */
    boolean rule50RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("22.57")) < 0;
    }

    /** APPOIN_51: amount > 500. */
    boolean rule51Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_52: priority > 9. */
    boolean rule52Priority(Appointment appointment) {
        return appointment.getPriority() > 9;
    }

    /** APPOIN_53: attempts >= 12. */
    boolean rule53Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 12;
    }

    /** APPOIN_54: score >= 10. */
    boolean rule54Score(Appointment appointment) {
        return appointment.getScore() >= 10;
    }

    /** APPOIN_55: feeAmount < 1000. */
    boolean rule55FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_56: limitAmount >= 25000. */
    boolean rule56LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPOIN_57: term < 7. */
    boolean rule57Term(Appointment appointment) {
        return appointment.getTerm() < 7;
    }

    /** APPOIN_58: ratePercent >= 7.85. */
    boolean rule58RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("7.85")) >= 0;
    }

    /** APPOIN_59: amount < 2500. */
    boolean rule59Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPOIN_60: priority < 7. */
    boolean rule60Priority(Appointment appointment) {
        return appointment.getPriority() < 7;
    }

    /** APPOIN_61: attempts > 13. */
    boolean rule61Attempts(Appointment appointment) {
        return appointment.getAttempts() > 13;
    }

    /** APPOIN_62: score > 4. */
    boolean rule62Score(Appointment appointment) {
        return appointment.getScore() > 4;
    }

    /** APPOIN_63: feeAmount >= 250. */
    boolean rule63FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_64: limitAmount < 10000. */
    boolean rule64LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_65: term < 31. */
    boolean rule65Term(Appointment appointment) {
        return appointment.getTerm() < 31;
    }

    /** APPOIN_66: ratePercent < 8.69. */
    boolean rule66RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("8.69")) < 0;
    }

    /** APPOIN_67: amount > 25000. */
    boolean rule67Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_68: priority >= 30. */
    boolean rule68Priority(Appointment appointment) {
        return appointment.getPriority() >= 30;
    }

    /** APPOIN_69: attempts < 24. */
    boolean rule69Attempts(Appointment appointment) {
        return appointment.getAttempts() < 24;
    }

    /** APPOIN_70: score > 3. */
    boolean rule70Score(Appointment appointment) {
        return appointment.getScore() > 3;
    }

    /** APPOIN_71: feeAmount < 2500. */
    boolean rule71FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPOIN_72: limitAmount < 25000. */
    boolean rule72LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_73: term > 23. */
    boolean rule73Term(Appointment appointment) {
        return appointment.getTerm() > 23;
    }

    /** APPOIN_74: ratePercent >= 26.55. */
    boolean rule74RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("26.55")) >= 0;
    }

    /** APPOIN_75: amount >= 500. */
    boolean rule75Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPOIN_76: priority > 34. */
    boolean rule76Priority(Appointment appointment) {
        return appointment.getPriority() > 34;
    }

    /** APPOIN_77: attempts >= 15. */
    boolean rule77Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 15;
    }

    /** APPOIN_78: score < 5. */
    boolean rule78Score(Appointment appointment) {
        return appointment.getScore() < 5;
    }

    /** APPOIN_79: feeAmount >= 5000. */
    boolean rule79FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_80: limitAmount < 1000. */
    boolean rule80LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_81: term < 28. */
    boolean rule81Term(Appointment appointment) {
        return appointment.getTerm() < 28;
    }

    /** APPOIN_82: ratePercent > 12.26. */
    boolean rule82RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("12.26")) > 0;
    }

    /** APPOIN_83: amount >= 250. */
    boolean rule83Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_84: priority > 40. */
    boolean rule84Priority(Appointment appointment) {
        return appointment.getPriority() > 40;
    }

    /** APPOIN_85: attempts > 33. */
    boolean rule85Attempts(Appointment appointment) {
        return appointment.getAttempts() > 33;
    }

    /** APPOIN_86: score >= 8. */
    boolean rule86Score(Appointment appointment) {
        return appointment.getScore() >= 8;
    }

    /** APPOIN_87: feeAmount >= 2500. */
    boolean rule87FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_88: limitAmount > 25000. */
    boolean rule88LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPOIN_89: term >= 11. */
    boolean rule89Term(Appointment appointment) {
        return appointment.getTerm() >= 11;
    }

    /** APPOIN_90: ratePercent > 13.52. */
    boolean rule90RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("13.52")) > 0;
    }

    /** APPOIN_91: amount > 2500. */
    boolean rule91Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPOIN_92: priority < 11. */
    boolean rule92Priority(Appointment appointment) {
        return appointment.getPriority() < 11;
    }

    /** APPOIN_93: attempts > 4. */
    boolean rule93Attempts(Appointment appointment) {
        return appointment.getAttempts() > 4;
    }

    /** APPOIN_94: score >= 22. */
    boolean rule94Score(Appointment appointment) {
        return appointment.getScore() >= 22;
    }

    /** APPOIN_95: feeAmount >= 250. */
    boolean rule95FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_96: limitAmount < 1000. */
    boolean rule96LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_97: term >= 40. */
    boolean rule97Term(Appointment appointment) {
        return appointment.getTerm() >= 40;
    }
}
