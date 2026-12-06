package com.ovenstead.branch.batch2.service;

import com.ovenstead.branch.batch2.domain.Appointment;
import com.ovenstead.branch.batch2.repository.AppointmentRepository;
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
        if (rule2Term(appointment)) {
            problems.add("APPOIN_02");
        }
        if (rule3Amount(appointment)) {
            problems.add("APPOIN_03");
        }
        if (rule4RatePercent(appointment)) {
            problems.add("APPOIN_04");
        }
        if (rule5LimitAmount(appointment)) {
            problems.add("APPOIN_05");
        }
        if (rule6Attempts(appointment)) {
            problems.add("APPOIN_06");
        }
        if (rule7Priority(appointment)) {
            problems.add("APPOIN_07");
        }
        if (rule8FeeAmount(appointment)) {
            problems.add("APPOIN_08");
        }
        if (rule9Score(appointment)) {
            problems.add("APPOIN_09");
        }
        if (rule10Term(appointment)) {
            problems.add("APPOIN_10");
        }
        if (rule11Amount(appointment)) {
            problems.add("APPOIN_11");
        }
        if (rule12RatePercent(appointment)) {
            problems.add("APPOIN_12");
        }
        if (rule13LimitAmount(appointment)) {
            problems.add("APPOIN_13");
        }
        if (rule14Attempts(appointment)) {
            problems.add("APPOIN_14");
        }
        if (rule15Priority(appointment)) {
            problems.add("APPOIN_15");
        }
        if (rule16FeeAmount(appointment)) {
            problems.add("APPOIN_16");
        }
        if (rule17Score(appointment)) {
            problems.add("APPOIN_17");
        }
        if (rule18Term(appointment)) {
            problems.add("APPOIN_18");
        }
        if (rule19Amount(appointment)) {
            problems.add("APPOIN_19");
        }
        if (rule20RatePercent(appointment)) {
            problems.add("APPOIN_20");
        }
        if (rule21LimitAmount(appointment)) {
            problems.add("APPOIN_21");
        }
        if (rule22Attempts(appointment)) {
            problems.add("APPOIN_22");
        }
        if (rule23Priority(appointment)) {
            problems.add("APPOIN_23");
        }
        if (rule24FeeAmount(appointment)) {
            problems.add("APPOIN_24");
        }
        if (rule25Score(appointment)) {
            problems.add("APPOIN_25");
        }
        if (rule26Term(appointment)) {
            problems.add("APPOIN_26");
        }
        if (rule27Amount(appointment)) {
            problems.add("APPOIN_27");
        }
        if (rule28RatePercent(appointment)) {
            problems.add("APPOIN_28");
        }
        if (rule29LimitAmount(appointment)) {
            problems.add("APPOIN_29");
        }
        if (rule30Attempts(appointment)) {
            problems.add("APPOIN_30");
        }
        if (rule31Priority(appointment)) {
            problems.add("APPOIN_31");
        }
        if (rule32FeeAmount(appointment)) {
            problems.add("APPOIN_32");
        }
        if (rule33Score(appointment)) {
            problems.add("APPOIN_33");
        }
        if (rule34Term(appointment)) {
            problems.add("APPOIN_34");
        }
        if (rule35Amount(appointment)) {
            problems.add("APPOIN_35");
        }
        if (rule36RatePercent(appointment)) {
            problems.add("APPOIN_36");
        }
        if (rule37LimitAmount(appointment)) {
            problems.add("APPOIN_37");
        }
        if (rule38Attempts(appointment)) {
            problems.add("APPOIN_38");
        }
        if (rule39Priority(appointment)) {
            problems.add("APPOIN_39");
        }
        if (rule40FeeAmount(appointment)) {
            problems.add("APPOIN_40");
        }
        if (rule41Score(appointment)) {
            problems.add("APPOIN_41");
        }
        if (rule42Term(appointment)) {
            problems.add("APPOIN_42");
        }
        if (rule43Amount(appointment)) {
            problems.add("APPOIN_43");
        }
        if (rule44RatePercent(appointment)) {
            problems.add("APPOIN_44");
        }
        if (rule45LimitAmount(appointment)) {
            problems.add("APPOIN_45");
        }
        if (rule46Attempts(appointment)) {
            problems.add("APPOIN_46");
        }
        if (rule47Priority(appointment)) {
            problems.add("APPOIN_47");
        }
        if (rule48FeeAmount(appointment)) {
            problems.add("APPOIN_48");
        }
        if (rule49Score(appointment)) {
            problems.add("APPOIN_49");
        }
        if (rule50Term(appointment)) {
            problems.add("APPOIN_50");
        }
        if (rule51Amount(appointment)) {
            problems.add("APPOIN_51");
        }
        if (rule52RatePercent(appointment)) {
            problems.add("APPOIN_52");
        }
        if (rule53LimitAmount(appointment)) {
            problems.add("APPOIN_53");
        }
        if (rule54Attempts(appointment)) {
            problems.add("APPOIN_54");
        }
        if (rule55Priority(appointment)) {
            problems.add("APPOIN_55");
        }
        if (rule56FeeAmount(appointment)) {
            problems.add("APPOIN_56");
        }
        if (rule57Score(appointment)) {
            problems.add("APPOIN_57");
        }
        if (rule58Term(appointment)) {
            problems.add("APPOIN_58");
        }
        if (rule59Amount(appointment)) {
            problems.add("APPOIN_59");
        }
        if (rule60RatePercent(appointment)) {
            problems.add("APPOIN_60");
        }
        if (rule61LimitAmount(appointment)) {
            problems.add("APPOIN_61");
        }
        if (rule62Attempts(appointment)) {
            problems.add("APPOIN_62");
        }
        if (rule63Priority(appointment)) {
            problems.add("APPOIN_63");
        }
        if (rule64FeeAmount(appointment)) {
            problems.add("APPOIN_64");
        }
        if (rule65Score(appointment)) {
            problems.add("APPOIN_65");
        }
        if (rule66Term(appointment)) {
            problems.add("APPOIN_66");
        }
        if (rule67Amount(appointment)) {
            problems.add("APPOIN_67");
        }
        if (rule68RatePercent(appointment)) {
            problems.add("APPOIN_68");
        }
        if (rule69LimitAmount(appointment)) {
            problems.add("APPOIN_69");
        }
        if (rule70Attempts(appointment)) {
            problems.add("APPOIN_70");
        }
        if (rule71Priority(appointment)) {
            problems.add("APPOIN_71");
        }
        if (rule72FeeAmount(appointment)) {
            problems.add("APPOIN_72");
        }
        if (rule73Score(appointment)) {
            problems.add("APPOIN_73");
        }
        if (rule74Term(appointment)) {
            problems.add("APPOIN_74");
        }
        if (rule75Amount(appointment)) {
            problems.add("APPOIN_75");
        }
        if (rule76RatePercent(appointment)) {
            problems.add("APPOIN_76");
        }
        if (rule77LimitAmount(appointment)) {
            problems.add("APPOIN_77");
        }
        if (rule78Attempts(appointment)) {
            problems.add("APPOIN_78");
        }
        if (rule79Priority(appointment)) {
            problems.add("APPOIN_79");
        }
        if (rule80FeeAmount(appointment)) {
            problems.add("APPOIN_80");
        }
        if (rule81Score(appointment)) {
            problems.add("APPOIN_81");
        }
        if (rule82Term(appointment)) {
            problems.add("APPOIN_82");
        }
        if (rule83Amount(appointment)) {
            problems.add("APPOIN_83");
        }
        if (rule84RatePercent(appointment)) {
            problems.add("APPOIN_84");
        }
        if (rule85LimitAmount(appointment)) {
            problems.add("APPOIN_85");
        }
        if (rule86Attempts(appointment)) {
            problems.add("APPOIN_86");
        }
        if (rule87Priority(appointment)) {
            problems.add("APPOIN_87");
        }
        if (rule88FeeAmount(appointment)) {
            problems.add("APPOIN_88");
        }
        if (rule89Score(appointment)) {
            problems.add("APPOIN_89");
        }
        if (rule90Term(appointment)) {
            problems.add("APPOIN_90");
        }
        if (rule91Amount(appointment)) {
            problems.add("APPOIN_91");
        }
        if (rule92RatePercent(appointment)) {
            problems.add("APPOIN_92");
        }
        if (rule93LimitAmount(appointment)) {
            problems.add("APPOIN_93");
        }
        if (rule94Attempts(appointment)) {
            problems.add("APPOIN_94");
        }
        if (rule95Priority(appointment)) {
            problems.add("APPOIN_95");
        }
        if (rule96FeeAmount(appointment)) {
            problems.add("APPOIN_96");
        }
        if (rule97Score(appointment)) {
            problems.add("APPOIN_97");
        }
        return problems;
    }

    /** APPOIN_01: score > 19. */
    boolean rule1Score(Appointment appointment) {
        return appointment.getScore() > 19;
    }

    /** APPOIN_02: term < 25. */
    boolean rule2Term(Appointment appointment) {
        return appointment.getTerm() < 25;
    }

    /** APPOIN_03: amount < 1000. */
    boolean rule3Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_04: ratePercent > 16.04. */
    boolean rule4RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("16.04")) > 0;
    }

    /** APPOIN_05: limitAmount > 500. */
    boolean rule5LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_06: attempts >= 38. */
    boolean rule6Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 38;
    }

    /** APPOIN_07: priority < 8. */
    boolean rule7Priority(Appointment appointment) {
        return appointment.getPriority() < 8;
    }

    /** APPOIN_08: feeAmount > 1000. */
    boolean rule8FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPOIN_09: score < 2. */
    boolean rule9Score(Appointment appointment) {
        return appointment.getScore() < 2;
    }

    /** APPOIN_10: term < 29. */
    boolean rule10Term(Appointment appointment) {
        return appointment.getTerm() < 29;
    }

    /** APPOIN_11: amount >= 10000. */
    boolean rule11Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_12: ratePercent >= 3.97. */
    boolean rule12RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("3.97")) >= 0;
    }

    /** APPOIN_13: limitAmount > 10000. */
    boolean rule13LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_14: attempts < 30. */
    boolean rule14Attempts(Appointment appointment) {
        return appointment.getAttempts() < 30;
    }

    /** APPOIN_15: priority >= 38. */
    boolean rule15Priority(Appointment appointment) {
        return appointment.getPriority() >= 38;
    }

    /** APPOIN_16: feeAmount >= 5000. */
    boolean rule16FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_17: score < 9. */
    boolean rule17Score(Appointment appointment) {
        return appointment.getScore() < 9;
    }

    /** APPOIN_18: term >= 14. */
    boolean rule18Term(Appointment appointment) {
        return appointment.getTerm() >= 14;
    }

    /** APPOIN_19: amount > 1000. */
    boolean rule19Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPOIN_20: ratePercent < 14.77. */
    boolean rule20RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("14.77")) < 0;
    }

    /** APPOIN_21: limitAmount > 10000. */
    boolean rule21LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPOIN_22: attempts >= 40. */
    boolean rule22Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 40;
    }

    /** APPOIN_23: priority >= 38. */
    boolean rule23Priority(Appointment appointment) {
        return appointment.getPriority() >= 38;
    }

    /** APPOIN_24: feeAmount < 500. */
    boolean rule24FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_25: score >= 13. */
    boolean rule25Score(Appointment appointment) {
        return appointment.getScore() >= 13;
    }

    /** APPOIN_26: term >= 10. */
    boolean rule26Term(Appointment appointment) {
        return appointment.getTerm() >= 10;
    }

    /** APPOIN_27: amount > 500. */
    boolean rule27Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPOIN_28: ratePercent < 4.47. */
    boolean rule28RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("4.47")) < 0;
    }

    /** APPOIN_29: limitAmount < 1000. */
    boolean rule29LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_30: attempts > 30. */
    boolean rule30Attempts(Appointment appointment) {
        return appointment.getAttempts() > 30;
    }

    /** APPOIN_31: priority < 14. */
    boolean rule31Priority(Appointment appointment) {
        return appointment.getPriority() < 14;
    }

    /** APPOIN_32: feeAmount >= 5000. */
    boolean rule32FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_33: score >= 20. */
    boolean rule33Score(Appointment appointment) {
        return appointment.getScore() >= 20;
    }

    /** APPOIN_34: term >= 19. */
    boolean rule34Term(Appointment appointment) {
        return appointment.getTerm() >= 19;
    }

    /** APPOIN_35: amount >= 250. */
    boolean rule35Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPOIN_36: ratePercent >= 25.22. */
    boolean rule36RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("25.22")) >= 0;
    }

    /** APPOIN_37: limitAmount >= 2500. */
    boolean rule37LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_38: attempts > 26. */
    boolean rule38Attempts(Appointment appointment) {
        return appointment.getAttempts() > 26;
    }

    /** APPOIN_39: priority < 7. */
    boolean rule39Priority(Appointment appointment) {
        return appointment.getPriority() < 7;
    }

    /** APPOIN_40: feeAmount < 1000. */
    boolean rule40FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_41: score < 39. */
    boolean rule41Score(Appointment appointment) {
        return appointment.getScore() < 39;
    }

    /** APPOIN_42: term < 17. */
    boolean rule42Term(Appointment appointment) {
        return appointment.getTerm() < 17;
    }

    /** APPOIN_43: amount > 250. */
    boolean rule43Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_44: ratePercent >= 19.03. */
    boolean rule44RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("19.03")) >= 0;
    }

    /** APPOIN_45: limitAmount < 25000. */
    boolean rule45LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_46: attempts >= 22. */
    boolean rule46Attempts(Appointment appointment) {
        return appointment.getAttempts() >= 22;
    }

    /** APPOIN_47: priority >= 5. */
    boolean rule47Priority(Appointment appointment) {
        return appointment.getPriority() >= 5;
    }

    /** APPOIN_48: feeAmount >= 1000. */
    boolean rule48FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPOIN_49: score >= 32. */
    boolean rule49Score(Appointment appointment) {
        return appointment.getScore() >= 32;
    }

    /** APPOIN_50: term > 3. */
    boolean rule50Term(Appointment appointment) {
        return appointment.getTerm() > 3;
    }

    /** APPOIN_51: amount < 1000. */
    boolean rule51Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_52: ratePercent < 14.56. */
    boolean rule52RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("14.56")) < 0;
    }

    /** APPOIN_53: limitAmount < 10000. */
    boolean rule53LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPOIN_54: attempts < 23. */
    boolean rule54Attempts(Appointment appointment) {
        return appointment.getAttempts() < 23;
    }

    /** APPOIN_55: priority > 9. */
    boolean rule55Priority(Appointment appointment) {
        return appointment.getPriority() > 9;
    }

    /** APPOIN_56: feeAmount >= 500. */
    boolean rule56FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPOIN_57: score > 7. */
    boolean rule57Score(Appointment appointment) {
        return appointment.getScore() > 7;
    }

    /** APPOIN_58: term >= 13. */
    boolean rule58Term(Appointment appointment) {
        return appointment.getTerm() >= 13;
    }

    /** APPOIN_59: amount >= 10000. */
    boolean rule59Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_60: ratePercent > 3.23. */
    boolean rule60RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("3.23")) > 0;
    }

    /** APPOIN_61: limitAmount >= 5000. */
    boolean rule61LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_62: attempts > 26. */
    boolean rule62Attempts(Appointment appointment) {
        return appointment.getAttempts() > 26;
    }

    /** APPOIN_63: priority >= 4. */
    boolean rule63Priority(Appointment appointment) {
        return appointment.getPriority() >= 4;
    }

    /** APPOIN_64: feeAmount >= 1000. */
    boolean rule64FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPOIN_65: score < 10. */
    boolean rule65Score(Appointment appointment) {
        return appointment.getScore() < 10;
    }

    /** APPOIN_66: term > 2. */
    boolean rule66Term(Appointment appointment) {
        return appointment.getTerm() > 2;
    }

    /** APPOIN_67: amount < 250. */
    boolean rule67Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPOIN_68: ratePercent >= 23.98. */
    boolean rule68RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("23.98")) >= 0;
    }

    /** APPOIN_69: limitAmount > 250. */
    boolean rule69LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPOIN_70: attempts > 17. */
    boolean rule70Attempts(Appointment appointment) {
        return appointment.getAttempts() > 17;
    }

    /** APPOIN_71: priority > 3. */
    boolean rule71Priority(Appointment appointment) {
        return appointment.getPriority() > 3;
    }

    /** APPOIN_72: feeAmount < 500. */
    boolean rule72FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPOIN_73: score >= 24. */
    boolean rule73Score(Appointment appointment) {
        return appointment.getScore() >= 24;
    }

    /** APPOIN_74: term < 19. */
    boolean rule74Term(Appointment appointment) {
        return appointment.getTerm() < 19;
    }

    /** APPOIN_75: amount >= 10000. */
    boolean rule75Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPOIN_76: ratePercent >= 12.28. */
    boolean rule76RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("12.28")) >= 0;
    }

    /** APPOIN_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPOIN_78: attempts > 7. */
    boolean rule78Attempts(Appointment appointment) {
        return appointment.getAttempts() > 7;
    }

    /** APPOIN_79: priority > 26. */
    boolean rule79Priority(Appointment appointment) {
        return appointment.getPriority() > 26;
    }

    /** APPOIN_80: feeAmount < 25000. */
    boolean rule80FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPOIN_81: score > 10. */
    boolean rule81Score(Appointment appointment) {
        return appointment.getScore() > 10;
    }

    /** APPOIN_82: term > 9. */
    boolean rule82Term(Appointment appointment) {
        return appointment.getTerm() > 9;
    }

    /** APPOIN_83: amount < 5000. */
    boolean rule83Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPOIN_84: ratePercent < 27.58. */
    boolean rule84RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("27.58")) < 0;
    }

    /** APPOIN_85: limitAmount >= 500. */
    boolean rule85LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPOIN_86: attempts < 6. */
    boolean rule86Attempts(Appointment appointment) {
        return appointment.getAttempts() < 6;
    }

    /** APPOIN_87: priority < 23. */
    boolean rule87Priority(Appointment appointment) {
        return appointment.getPriority() < 23;
    }

    /** APPOIN_88: feeAmount > 1000. */
    boolean rule88FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPOIN_89: score > 34. */
    boolean rule89Score(Appointment appointment) {
        return appointment.getScore() > 34;
    }

    /** APPOIN_90: term > 4. */
    boolean rule90Term(Appointment appointment) {
        return appointment.getTerm() > 4;
    }

    /** APPOIN_91: amount < 1000. */
    boolean rule91Amount(Appointment appointment) {
        return appointment.getAmount() != null && appointment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_92: ratePercent >= 17.41. */
    boolean rule92RatePercent(Appointment appointment) {
        return appointment.getRatePercent() != null && appointment.getRatePercent().compareTo(new BigDecimal("17.41")) >= 0;
    }

    /** APPOIN_93: limitAmount >= 5000. */
    boolean rule93LimitAmount(Appointment appointment) {
        return appointment.getLimitAmount() != null && appointment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPOIN_94: attempts < 11. */
    boolean rule94Attempts(Appointment appointment) {
        return appointment.getAttempts() < 11;
    }

    /** APPOIN_95: priority < 38. */
    boolean rule95Priority(Appointment appointment) {
        return appointment.getPriority() < 38;
    }

    /** APPOIN_96: feeAmount < 1000. */
    boolean rule96FeeAmount(Appointment appointment) {
        return appointment.getFeeAmount() != null && appointment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPOIN_97: score >= 3. */
    boolean rule97Score(Appointment appointment) {
        return appointment.getScore() >= 3;
    }
}
