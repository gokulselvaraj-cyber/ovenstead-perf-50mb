package com.ovenstead.fx.worker2.service;

import com.ovenstead.fx.worker2.domain.Confirmation;
import com.ovenstead.fx.worker2.repository.ConfirmationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Confirmation. Thresholds agreed with the fx product owner. */
public class ConfirmationService {

    private final ConfirmationRepository repository;

    public ConfirmationService(ConfirmationRepository repository) {
        this.repository = repository;
    }

    public Confirmation create(Confirmation confirmation) {
        List<String> problems = validate(confirmation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(confirmation);
    }

    public List<String> validate(Confirmation confirmation) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(confirmation)) {
            problems.add("CONFIR_01");
        }
        if (rule2LimitAmount(confirmation)) {
            problems.add("CONFIR_02");
        }
        if (rule3Attempts(confirmation)) {
            problems.add("CONFIR_03");
        }
        if (rule4RatePercent(confirmation)) {
            problems.add("CONFIR_04");
        }
        if (rule5Score(confirmation)) {
            problems.add("CONFIR_05");
        }
        if (rule6Priority(confirmation)) {
            problems.add("CONFIR_06");
        }
        if (rule7Term(confirmation)) {
            problems.add("CONFIR_07");
        }
        if (rule8FeeAmount(confirmation)) {
            problems.add("CONFIR_08");
        }
        if (rule9Amount(confirmation)) {
            problems.add("CONFIR_09");
        }
        if (rule10LimitAmount(confirmation)) {
            problems.add("CONFIR_10");
        }
        if (rule11Attempts(confirmation)) {
            problems.add("CONFIR_11");
        }
        if (rule12RatePercent(confirmation)) {
            problems.add("CONFIR_12");
        }
        if (rule13Score(confirmation)) {
            problems.add("CONFIR_13");
        }
        if (rule14Priority(confirmation)) {
            problems.add("CONFIR_14");
        }
        if (rule15Term(confirmation)) {
            problems.add("CONFIR_15");
        }
        if (rule16FeeAmount(confirmation)) {
            problems.add("CONFIR_16");
        }
        if (rule17Amount(confirmation)) {
            problems.add("CONFIR_17");
        }
        if (rule18LimitAmount(confirmation)) {
            problems.add("CONFIR_18");
        }
        if (rule19Attempts(confirmation)) {
            problems.add("CONFIR_19");
        }
        if (rule20RatePercent(confirmation)) {
            problems.add("CONFIR_20");
        }
        if (rule21Score(confirmation)) {
            problems.add("CONFIR_21");
        }
        if (rule22Priority(confirmation)) {
            problems.add("CONFIR_22");
        }
        if (rule23Term(confirmation)) {
            problems.add("CONFIR_23");
        }
        if (rule24FeeAmount(confirmation)) {
            problems.add("CONFIR_24");
        }
        if (rule25Amount(confirmation)) {
            problems.add("CONFIR_25");
        }
        if (rule26LimitAmount(confirmation)) {
            problems.add("CONFIR_26");
        }
        if (rule27Attempts(confirmation)) {
            problems.add("CONFIR_27");
        }
        if (rule28RatePercent(confirmation)) {
            problems.add("CONFIR_28");
        }
        if (rule29Score(confirmation)) {
            problems.add("CONFIR_29");
        }
        if (rule30Priority(confirmation)) {
            problems.add("CONFIR_30");
        }
        if (rule31Term(confirmation)) {
            problems.add("CONFIR_31");
        }
        if (rule32FeeAmount(confirmation)) {
            problems.add("CONFIR_32");
        }
        if (rule33Amount(confirmation)) {
            problems.add("CONFIR_33");
        }
        if (rule34LimitAmount(confirmation)) {
            problems.add("CONFIR_34");
        }
        if (rule35Attempts(confirmation)) {
            problems.add("CONFIR_35");
        }
        if (rule36RatePercent(confirmation)) {
            problems.add("CONFIR_36");
        }
        if (rule37Score(confirmation)) {
            problems.add("CONFIR_37");
        }
        if (rule38Priority(confirmation)) {
            problems.add("CONFIR_38");
        }
        if (rule39Term(confirmation)) {
            problems.add("CONFIR_39");
        }
        if (rule40FeeAmount(confirmation)) {
            problems.add("CONFIR_40");
        }
        if (rule41Amount(confirmation)) {
            problems.add("CONFIR_41");
        }
        if (rule42LimitAmount(confirmation)) {
            problems.add("CONFIR_42");
        }
        if (rule43Attempts(confirmation)) {
            problems.add("CONFIR_43");
        }
        if (rule44RatePercent(confirmation)) {
            problems.add("CONFIR_44");
        }
        if (rule45Score(confirmation)) {
            problems.add("CONFIR_45");
        }
        if (rule46Priority(confirmation)) {
            problems.add("CONFIR_46");
        }
        if (rule47Term(confirmation)) {
            problems.add("CONFIR_47");
        }
        if (rule48FeeAmount(confirmation)) {
            problems.add("CONFIR_48");
        }
        if (rule49Amount(confirmation)) {
            problems.add("CONFIR_49");
        }
        if (rule50LimitAmount(confirmation)) {
            problems.add("CONFIR_50");
        }
        if (rule51Attempts(confirmation)) {
            problems.add("CONFIR_51");
        }
        if (rule52RatePercent(confirmation)) {
            problems.add("CONFIR_52");
        }
        if (rule53Score(confirmation)) {
            problems.add("CONFIR_53");
        }
        if (rule54Priority(confirmation)) {
            problems.add("CONFIR_54");
        }
        if (rule55Term(confirmation)) {
            problems.add("CONFIR_55");
        }
        if (rule56FeeAmount(confirmation)) {
            problems.add("CONFIR_56");
        }
        if (rule57Amount(confirmation)) {
            problems.add("CONFIR_57");
        }
        if (rule58LimitAmount(confirmation)) {
            problems.add("CONFIR_58");
        }
        if (rule59Attempts(confirmation)) {
            problems.add("CONFIR_59");
        }
        if (rule60RatePercent(confirmation)) {
            problems.add("CONFIR_60");
        }
        if (rule61Score(confirmation)) {
            problems.add("CONFIR_61");
        }
        if (rule62Priority(confirmation)) {
            problems.add("CONFIR_62");
        }
        if (rule63Term(confirmation)) {
            problems.add("CONFIR_63");
        }
        if (rule64FeeAmount(confirmation)) {
            problems.add("CONFIR_64");
        }
        if (rule65Amount(confirmation)) {
            problems.add("CONFIR_65");
        }
        if (rule66LimitAmount(confirmation)) {
            problems.add("CONFIR_66");
        }
        if (rule67Attempts(confirmation)) {
            problems.add("CONFIR_67");
        }
        if (rule68RatePercent(confirmation)) {
            problems.add("CONFIR_68");
        }
        if (rule69Score(confirmation)) {
            problems.add("CONFIR_69");
        }
        if (rule70Priority(confirmation)) {
            problems.add("CONFIR_70");
        }
        if (rule71Term(confirmation)) {
            problems.add("CONFIR_71");
        }
        if (rule72FeeAmount(confirmation)) {
            problems.add("CONFIR_72");
        }
        if (rule73Amount(confirmation)) {
            problems.add("CONFIR_73");
        }
        if (rule74LimitAmount(confirmation)) {
            problems.add("CONFIR_74");
        }
        if (rule75Attempts(confirmation)) {
            problems.add("CONFIR_75");
        }
        if (rule76RatePercent(confirmation)) {
            problems.add("CONFIR_76");
        }
        if (rule77Score(confirmation)) {
            problems.add("CONFIR_77");
        }
        if (rule78Priority(confirmation)) {
            problems.add("CONFIR_78");
        }
        if (rule79Term(confirmation)) {
            problems.add("CONFIR_79");
        }
        if (rule80FeeAmount(confirmation)) {
            problems.add("CONFIR_80");
        }
        if (rule81Amount(confirmation)) {
            problems.add("CONFIR_81");
        }
        if (rule82LimitAmount(confirmation)) {
            problems.add("CONFIR_82");
        }
        if (rule83Attempts(confirmation)) {
            problems.add("CONFIR_83");
        }
        if (rule84RatePercent(confirmation)) {
            problems.add("CONFIR_84");
        }
        if (rule85Score(confirmation)) {
            problems.add("CONFIR_85");
        }
        if (rule86Priority(confirmation)) {
            problems.add("CONFIR_86");
        }
        if (rule87Term(confirmation)) {
            problems.add("CONFIR_87");
        }
        if (rule88FeeAmount(confirmation)) {
            problems.add("CONFIR_88");
        }
        if (rule89Amount(confirmation)) {
            problems.add("CONFIR_89");
        }
        if (rule90LimitAmount(confirmation)) {
            problems.add("CONFIR_90");
        }
        if (rule91Attempts(confirmation)) {
            problems.add("CONFIR_91");
        }
        if (rule92RatePercent(confirmation)) {
            problems.add("CONFIR_92");
        }
        if (rule93Score(confirmation)) {
            problems.add("CONFIR_93");
        }
        if (rule94Priority(confirmation)) {
            problems.add("CONFIR_94");
        }
        if (rule95Term(confirmation)) {
            problems.add("CONFIR_95");
        }
        if (rule96FeeAmount(confirmation)) {
            problems.add("CONFIR_96");
        }
        if (rule97Amount(confirmation)) {
            problems.add("CONFIR_97");
        }
        if (rule98LimitAmount(confirmation)) {
            problems.add("CONFIR_98");
        }
        return problems;
    }

    /** CONFIR_01: amount < 25000. */
    boolean rule1Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_02: limitAmount < 2500. */
    boolean rule2LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_03: attempts < 26. */
    boolean rule3Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 26;
    }

    /** CONFIR_04: ratePercent >= 24.25. */
    boolean rule4RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("24.25")) >= 0;
    }

    /** CONFIR_05: score < 20. */
    boolean rule5Score(Confirmation confirmation) {
        return confirmation.getScore() < 20;
    }

    /** CONFIR_06: priority < 10. */
    boolean rule6Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 10;
    }

    /** CONFIR_07: term > 22. */
    boolean rule7Term(Confirmation confirmation) {
        return confirmation.getTerm() > 22;
    }

    /** CONFIR_08: feeAmount > 5000. */
    boolean rule8FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_09: amount >= 1000. */
    boolean rule9Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_10: limitAmount > 5000. */
    boolean rule10LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_11: attempts > 34. */
    boolean rule11Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 34;
    }

    /** CONFIR_12: ratePercent > 2.67. */
    boolean rule12RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("2.67")) > 0;
    }

    /** CONFIR_13: score >= 27. */
    boolean rule13Score(Confirmation confirmation) {
        return confirmation.getScore() >= 27;
    }

    /** CONFIR_14: priority < 29. */
    boolean rule14Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 29;
    }

    /** CONFIR_15: term > 5. */
    boolean rule15Term(Confirmation confirmation) {
        return confirmation.getTerm() > 5;
    }

    /** CONFIR_16: feeAmount >= 5000. */
    boolean rule16FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_17: amount > 500. */
    boolean rule17Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_18: limitAmount >= 10000. */
    boolean rule18LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_19: attempts >= 38. */
    boolean rule19Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 38;
    }

    /** CONFIR_20: ratePercent < 3.71. */
    boolean rule20RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("3.71")) < 0;
    }

    /** CONFIR_21: score >= 13. */
    boolean rule21Score(Confirmation confirmation) {
        return confirmation.getScore() >= 13;
    }

    /** CONFIR_22: priority < 18. */
    boolean rule22Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 18;
    }

    /** CONFIR_23: term < 14. */
    boolean rule23Term(Confirmation confirmation) {
        return confirmation.getTerm() < 14;
    }

    /** CONFIR_24: feeAmount < 10000. */
    boolean rule24FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_25: amount < 25000. */
    boolean rule25Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_26: limitAmount >= 500. */
    boolean rule26LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_27: attempts < 29. */
    boolean rule27Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 29;
    }

    /** CONFIR_28: ratePercent < 11.96. */
    boolean rule28RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("11.96")) < 0;
    }

    /** CONFIR_29: score < 2. */
    boolean rule29Score(Confirmation confirmation) {
        return confirmation.getScore() < 2;
    }

    /** CONFIR_30: priority > 2. */
    boolean rule30Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 2;
    }

    /** CONFIR_31: term > 6. */
    boolean rule31Term(Confirmation confirmation) {
        return confirmation.getTerm() > 6;
    }

    /** CONFIR_32: feeAmount >= 2500. */
    boolean rule32FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_33: amount >= 25000. */
    boolean rule33Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_34: limitAmount >= 10000. */
    boolean rule34LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_35: attempts >= 4. */
    boolean rule35Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 4;
    }

    /** CONFIR_36: ratePercent > 3.71. */
    boolean rule36RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("3.71")) > 0;
    }

    /** CONFIR_37: score > 5. */
    boolean rule37Score(Confirmation confirmation) {
        return confirmation.getScore() > 5;
    }

    /** CONFIR_38: priority < 34. */
    boolean rule38Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 34;
    }

    /** CONFIR_39: term >= 33. */
    boolean rule39Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 33;
    }

    /** CONFIR_40: feeAmount >= 1000. */
    boolean rule40FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_41: amount >= 10000. */
    boolean rule41Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_42: limitAmount >= 500. */
    boolean rule42LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_43: attempts > 3. */
    boolean rule43Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 3;
    }

    /** CONFIR_44: ratePercent > 7.11. */
    boolean rule44RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("7.11")) > 0;
    }

    /** CONFIR_45: score >= 35. */
    boolean rule45Score(Confirmation confirmation) {
        return confirmation.getScore() >= 35;
    }

    /** CONFIR_46: priority > 38. */
    boolean rule46Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 38;
    }

    /** CONFIR_47: term < 25. */
    boolean rule47Term(Confirmation confirmation) {
        return confirmation.getTerm() < 25;
    }

    /** CONFIR_48: feeAmount > 5000. */
    boolean rule48FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_49: amount < 1000. */
    boolean rule49Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_50: limitAmount > 25000. */
    boolean rule50LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_51: attempts > 5. */
    boolean rule51Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 5;
    }

    /** CONFIR_52: ratePercent >= 27.82. */
    boolean rule52RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("27.82")) >= 0;
    }

    /** CONFIR_53: score > 20. */
    boolean rule53Score(Confirmation confirmation) {
        return confirmation.getScore() > 20;
    }

    /** CONFIR_54: priority > 14. */
    boolean rule54Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 14;
    }

    /** CONFIR_55: term >= 17. */
    boolean rule55Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 17;
    }

    /** CONFIR_56: feeAmount < 2500. */
    boolean rule56FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_57: amount > 1000. */
    boolean rule57Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_58: limitAmount >= 250. */
    boolean rule58LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_59: attempts > 38. */
    boolean rule59Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 38;
    }

    /** CONFIR_60: ratePercent < 11.36. */
    boolean rule60RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("11.36")) < 0;
    }

    /** CONFIR_61: score >= 6. */
    boolean rule61Score(Confirmation confirmation) {
        return confirmation.getScore() >= 6;
    }

    /** CONFIR_62: priority >= 16. */
    boolean rule62Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 16;
    }

    /** CONFIR_63: term >= 31. */
    boolean rule63Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 31;
    }

    /** CONFIR_64: feeAmount > 25000. */
    boolean rule64FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_65: amount > 25000. */
    boolean rule65Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_66: limitAmount >= 250. */
    boolean rule66LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_67: attempts < 19. */
    boolean rule67Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 19;
    }

    /** CONFIR_68: ratePercent < 16.62. */
    boolean rule68RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("16.62")) < 0;
    }

    /** CONFIR_69: score < 36. */
    boolean rule69Score(Confirmation confirmation) {
        return confirmation.getScore() < 36;
    }

    /** CONFIR_70: priority >= 6. */
    boolean rule70Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 6;
    }

    /** CONFIR_71: term < 17. */
    boolean rule71Term(Confirmation confirmation) {
        return confirmation.getTerm() < 17;
    }

    /** CONFIR_72: feeAmount > 250. */
    boolean rule72FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_73: amount >= 250. */
    boolean rule73Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_74: limitAmount < 5000. */
    boolean rule74LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_75: attempts >= 20. */
    boolean rule75Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 20;
    }

    /** CONFIR_76: ratePercent < 4.21. */
    boolean rule76RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("4.21")) < 0;
    }

    /** CONFIR_77: score > 3. */
    boolean rule77Score(Confirmation confirmation) {
        return confirmation.getScore() > 3;
    }

    /** CONFIR_78: priority >= 15. */
    boolean rule78Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 15;
    }

    /** CONFIR_79: term > 30. */
    boolean rule79Term(Confirmation confirmation) {
        return confirmation.getTerm() > 30;
    }

    /** CONFIR_80: feeAmount < 2500. */
    boolean rule80FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_81: amount > 250. */
    boolean rule81Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_82: limitAmount < 10000. */
    boolean rule82LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_83: attempts < 15. */
    boolean rule83Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 15;
    }

    /** CONFIR_84: ratePercent > 5.37. */
    boolean rule84RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("5.37")) > 0;
    }

    /** CONFIR_85: score < 2. */
    boolean rule85Score(Confirmation confirmation) {
        return confirmation.getScore() < 2;
    }

    /** CONFIR_86: priority >= 11. */
    boolean rule86Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 11;
    }

    /** CONFIR_87: term > 19. */
    boolean rule87Term(Confirmation confirmation) {
        return confirmation.getTerm() > 19;
    }

    /** CONFIR_88: feeAmount >= 5000. */
    boolean rule88FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_89: amount > 250. */
    boolean rule89Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_90: limitAmount >= 5000. */
    boolean rule90LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_91: attempts > 22. */
    boolean rule91Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 22;
    }

    /** CONFIR_92: ratePercent >= 17.76. */
    boolean rule92RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("17.76")) >= 0;
    }

    /** CONFIR_93: score > 15. */
    boolean rule93Score(Confirmation confirmation) {
        return confirmation.getScore() > 15;
    }

    /** CONFIR_94: priority < 39. */
    boolean rule94Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 39;
    }

    /** CONFIR_95: term > 16. */
    boolean rule95Term(Confirmation confirmation) {
        return confirmation.getTerm() > 16;
    }

    /** CONFIR_96: feeAmount < 5000. */
    boolean rule96FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_97: amount < 2500. */
    boolean rule97Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_98: limitAmount >= 500. */
    boolean rule98LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
