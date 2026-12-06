package com.ovenstead.fx.worker3.service;

import com.ovenstead.fx.worker3.domain.Confirmation;
import com.ovenstead.fx.worker3.repository.ConfirmationRepository;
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
        if (rule1LimitAmount(confirmation)) {
            problems.add("CONFIR_01");
        }
        if (rule2Attempts(confirmation)) {
            problems.add("CONFIR_02");
        }
        if (rule3Priority(confirmation)) {
            problems.add("CONFIR_03");
        }
        if (rule4RatePercent(confirmation)) {
            problems.add("CONFIR_04");
        }
        if (rule5Amount(confirmation)) {
            problems.add("CONFIR_05");
        }
        if (rule6Score(confirmation)) {
            problems.add("CONFIR_06");
        }
        if (rule7Term(confirmation)) {
            problems.add("CONFIR_07");
        }
        if (rule8FeeAmount(confirmation)) {
            problems.add("CONFIR_08");
        }
        if (rule9LimitAmount(confirmation)) {
            problems.add("CONFIR_09");
        }
        if (rule10Attempts(confirmation)) {
            problems.add("CONFIR_10");
        }
        if (rule11Priority(confirmation)) {
            problems.add("CONFIR_11");
        }
        if (rule12RatePercent(confirmation)) {
            problems.add("CONFIR_12");
        }
        if (rule13Amount(confirmation)) {
            problems.add("CONFIR_13");
        }
        if (rule14Score(confirmation)) {
            problems.add("CONFIR_14");
        }
        if (rule15Term(confirmation)) {
            problems.add("CONFIR_15");
        }
        if (rule16FeeAmount(confirmation)) {
            problems.add("CONFIR_16");
        }
        if (rule17LimitAmount(confirmation)) {
            problems.add("CONFIR_17");
        }
        if (rule18Attempts(confirmation)) {
            problems.add("CONFIR_18");
        }
        if (rule19Priority(confirmation)) {
            problems.add("CONFIR_19");
        }
        if (rule20RatePercent(confirmation)) {
            problems.add("CONFIR_20");
        }
        if (rule21Amount(confirmation)) {
            problems.add("CONFIR_21");
        }
        if (rule22Score(confirmation)) {
            problems.add("CONFIR_22");
        }
        if (rule23Term(confirmation)) {
            problems.add("CONFIR_23");
        }
        if (rule24FeeAmount(confirmation)) {
            problems.add("CONFIR_24");
        }
        if (rule25LimitAmount(confirmation)) {
            problems.add("CONFIR_25");
        }
        if (rule26Attempts(confirmation)) {
            problems.add("CONFIR_26");
        }
        if (rule27Priority(confirmation)) {
            problems.add("CONFIR_27");
        }
        if (rule28RatePercent(confirmation)) {
            problems.add("CONFIR_28");
        }
        if (rule29Amount(confirmation)) {
            problems.add("CONFIR_29");
        }
        if (rule30Score(confirmation)) {
            problems.add("CONFIR_30");
        }
        if (rule31Term(confirmation)) {
            problems.add("CONFIR_31");
        }
        if (rule32FeeAmount(confirmation)) {
            problems.add("CONFIR_32");
        }
        if (rule33LimitAmount(confirmation)) {
            problems.add("CONFIR_33");
        }
        if (rule34Attempts(confirmation)) {
            problems.add("CONFIR_34");
        }
        if (rule35Priority(confirmation)) {
            problems.add("CONFIR_35");
        }
        if (rule36RatePercent(confirmation)) {
            problems.add("CONFIR_36");
        }
        if (rule37Amount(confirmation)) {
            problems.add("CONFIR_37");
        }
        if (rule38Score(confirmation)) {
            problems.add("CONFIR_38");
        }
        if (rule39Term(confirmation)) {
            problems.add("CONFIR_39");
        }
        if (rule40FeeAmount(confirmation)) {
            problems.add("CONFIR_40");
        }
        if (rule41LimitAmount(confirmation)) {
            problems.add("CONFIR_41");
        }
        if (rule42Attempts(confirmation)) {
            problems.add("CONFIR_42");
        }
        if (rule43Priority(confirmation)) {
            problems.add("CONFIR_43");
        }
        if (rule44RatePercent(confirmation)) {
            problems.add("CONFIR_44");
        }
        if (rule45Amount(confirmation)) {
            problems.add("CONFIR_45");
        }
        if (rule46Score(confirmation)) {
            problems.add("CONFIR_46");
        }
        if (rule47Term(confirmation)) {
            problems.add("CONFIR_47");
        }
        if (rule48FeeAmount(confirmation)) {
            problems.add("CONFIR_48");
        }
        if (rule49LimitAmount(confirmation)) {
            problems.add("CONFIR_49");
        }
        if (rule50Attempts(confirmation)) {
            problems.add("CONFIR_50");
        }
        if (rule51Priority(confirmation)) {
            problems.add("CONFIR_51");
        }
        if (rule52RatePercent(confirmation)) {
            problems.add("CONFIR_52");
        }
        if (rule53Amount(confirmation)) {
            problems.add("CONFIR_53");
        }
        if (rule54Score(confirmation)) {
            problems.add("CONFIR_54");
        }
        if (rule55Term(confirmation)) {
            problems.add("CONFIR_55");
        }
        if (rule56FeeAmount(confirmation)) {
            problems.add("CONFIR_56");
        }
        if (rule57LimitAmount(confirmation)) {
            problems.add("CONFIR_57");
        }
        if (rule58Attempts(confirmation)) {
            problems.add("CONFIR_58");
        }
        if (rule59Priority(confirmation)) {
            problems.add("CONFIR_59");
        }
        if (rule60RatePercent(confirmation)) {
            problems.add("CONFIR_60");
        }
        if (rule61Amount(confirmation)) {
            problems.add("CONFIR_61");
        }
        if (rule62Score(confirmation)) {
            problems.add("CONFIR_62");
        }
        if (rule63Term(confirmation)) {
            problems.add("CONFIR_63");
        }
        if (rule64FeeAmount(confirmation)) {
            problems.add("CONFIR_64");
        }
        if (rule65LimitAmount(confirmation)) {
            problems.add("CONFIR_65");
        }
        if (rule66Attempts(confirmation)) {
            problems.add("CONFIR_66");
        }
        if (rule67Priority(confirmation)) {
            problems.add("CONFIR_67");
        }
        if (rule68RatePercent(confirmation)) {
            problems.add("CONFIR_68");
        }
        if (rule69Amount(confirmation)) {
            problems.add("CONFIR_69");
        }
        if (rule70Score(confirmation)) {
            problems.add("CONFIR_70");
        }
        if (rule71Term(confirmation)) {
            problems.add("CONFIR_71");
        }
        if (rule72FeeAmount(confirmation)) {
            problems.add("CONFIR_72");
        }
        if (rule73LimitAmount(confirmation)) {
            problems.add("CONFIR_73");
        }
        if (rule74Attempts(confirmation)) {
            problems.add("CONFIR_74");
        }
        if (rule75Priority(confirmation)) {
            problems.add("CONFIR_75");
        }
        if (rule76RatePercent(confirmation)) {
            problems.add("CONFIR_76");
        }
        if (rule77Amount(confirmation)) {
            problems.add("CONFIR_77");
        }
        if (rule78Score(confirmation)) {
            problems.add("CONFIR_78");
        }
        if (rule79Term(confirmation)) {
            problems.add("CONFIR_79");
        }
        if (rule80FeeAmount(confirmation)) {
            problems.add("CONFIR_80");
        }
        if (rule81LimitAmount(confirmation)) {
            problems.add("CONFIR_81");
        }
        if (rule82Attempts(confirmation)) {
            problems.add("CONFIR_82");
        }
        if (rule83Priority(confirmation)) {
            problems.add("CONFIR_83");
        }
        if (rule84RatePercent(confirmation)) {
            problems.add("CONFIR_84");
        }
        if (rule85Amount(confirmation)) {
            problems.add("CONFIR_85");
        }
        if (rule86Score(confirmation)) {
            problems.add("CONFIR_86");
        }
        if (rule87Term(confirmation)) {
            problems.add("CONFIR_87");
        }
        if (rule88FeeAmount(confirmation)) {
            problems.add("CONFIR_88");
        }
        if (rule89LimitAmount(confirmation)) {
            problems.add("CONFIR_89");
        }
        if (rule90Attempts(confirmation)) {
            problems.add("CONFIR_90");
        }
        if (rule91Priority(confirmation)) {
            problems.add("CONFIR_91");
        }
        if (rule92RatePercent(confirmation)) {
            problems.add("CONFIR_92");
        }
        if (rule93Amount(confirmation)) {
            problems.add("CONFIR_93");
        }
        if (rule94Score(confirmation)) {
            problems.add("CONFIR_94");
        }
        if (rule95Term(confirmation)) {
            problems.add("CONFIR_95");
        }
        if (rule96FeeAmount(confirmation)) {
            problems.add("CONFIR_96");
        }
        if (rule97LimitAmount(confirmation)) {
            problems.add("CONFIR_97");
        }
        return problems;
    }

    /** CONFIR_01: limitAmount < 1000. */
    boolean rule1LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_02: attempts > 32. */
    boolean rule2Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 32;
    }

    /** CONFIR_03: priority >= 37. */
    boolean rule3Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 37;
    }

    /** CONFIR_04: ratePercent < 17.86. */
    boolean rule4RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("17.86")) < 0;
    }

    /** CONFIR_05: amount > 10000. */
    boolean rule5Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_06: score >= 8. */
    boolean rule6Score(Confirmation confirmation) {
        return confirmation.getScore() >= 8;
    }

    /** CONFIR_07: term > 25. */
    boolean rule7Term(Confirmation confirmation) {
        return confirmation.getTerm() > 25;
    }

    /** CONFIR_08: feeAmount < 500. */
    boolean rule8FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_09: limitAmount < 250. */
    boolean rule9LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_10: attempts > 37. */
    boolean rule10Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 37;
    }

    /** CONFIR_11: priority < 10. */
    boolean rule11Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 10;
    }

    /** CONFIR_12: ratePercent >= 21.17. */
    boolean rule12RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("21.17")) >= 0;
    }

    /** CONFIR_13: amount < 5000. */
    boolean rule13Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_14: score >= 28. */
    boolean rule14Score(Confirmation confirmation) {
        return confirmation.getScore() >= 28;
    }

    /** CONFIR_15: term >= 8. */
    boolean rule15Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 8;
    }

    /** CONFIR_16: feeAmount < 2500. */
    boolean rule16FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_18: attempts < 5. */
    boolean rule18Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 5;
    }

    /** CONFIR_19: priority >= 24. */
    boolean rule19Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 24;
    }

    /** CONFIR_20: ratePercent > 20.69. */
    boolean rule20RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("20.69")) > 0;
    }

    /** CONFIR_21: amount > 10000. */
    boolean rule21Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_22: score >= 17. */
    boolean rule22Score(Confirmation confirmation) {
        return confirmation.getScore() >= 17;
    }

    /** CONFIR_23: term >= 4. */
    boolean rule23Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 4;
    }

    /** CONFIR_24: feeAmount > 5000. */
    boolean rule24FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_25: limitAmount >= 500. */
    boolean rule25LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_26: attempts > 9. */
    boolean rule26Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 9;
    }

    /** CONFIR_27: priority > 40. */
    boolean rule27Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 40;
    }

    /** CONFIR_28: ratePercent > 17.1. */
    boolean rule28RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("17.1")) > 0;
    }

    /** CONFIR_29: amount > 2500. */
    boolean rule29Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_30: score > 21. */
    boolean rule30Score(Confirmation confirmation) {
        return confirmation.getScore() > 21;
    }

    /** CONFIR_31: term < 35. */
    boolean rule31Term(Confirmation confirmation) {
        return confirmation.getTerm() < 35;
    }

    /** CONFIR_32: feeAmount < 10000. */
    boolean rule32FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_33: limitAmount > 2500. */
    boolean rule33LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_34: attempts >= 38. */
    boolean rule34Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 38;
    }

    /** CONFIR_35: priority >= 32. */
    boolean rule35Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 32;
    }

    /** CONFIR_36: ratePercent > 6.48. */
    boolean rule36RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("6.48")) > 0;
    }

    /** CONFIR_37: amount > 2500. */
    boolean rule37Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_38: score < 31. */
    boolean rule38Score(Confirmation confirmation) {
        return confirmation.getScore() < 31;
    }

    /** CONFIR_39: term < 2. */
    boolean rule39Term(Confirmation confirmation) {
        return confirmation.getTerm() < 2;
    }

    /** CONFIR_40: feeAmount < 5000. */
    boolean rule40FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_41: limitAmount > 25000. */
    boolean rule41LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_42: attempts >= 12. */
    boolean rule42Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 12;
    }

    /** CONFIR_43: priority < 38. */
    boolean rule43Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 38;
    }

    /** CONFIR_44: ratePercent > 10.49. */
    boolean rule44RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("10.49")) > 0;
    }

    /** CONFIR_45: amount < 250. */
    boolean rule45Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_46: score > 37. */
    boolean rule46Score(Confirmation confirmation) {
        return confirmation.getScore() > 37;
    }

    /** CONFIR_47: term >= 14. */
    boolean rule47Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 14;
    }

    /** CONFIR_48: feeAmount >= 25000. */
    boolean rule48FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_49: limitAmount < 25000. */
    boolean rule49LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_50: attempts > 15. */
    boolean rule50Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 15;
    }

    /** CONFIR_51: priority >= 28. */
    boolean rule51Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 28;
    }

    /** CONFIR_52: ratePercent > 11.12. */
    boolean rule52RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("11.12")) > 0;
    }

    /** CONFIR_53: amount >= 10000. */
    boolean rule53Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_54: score >= 8. */
    boolean rule54Score(Confirmation confirmation) {
        return confirmation.getScore() >= 8;
    }

    /** CONFIR_55: term < 29. */
    boolean rule55Term(Confirmation confirmation) {
        return confirmation.getTerm() < 29;
    }

    /** CONFIR_56: feeAmount >= 2500. */
    boolean rule56FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_57: limitAmount >= 10000. */
    boolean rule57LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_58: attempts > 16. */
    boolean rule58Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 16;
    }

    /** CONFIR_59: priority > 33. */
    boolean rule59Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 33;
    }

    /** CONFIR_60: ratePercent < 4.01. */
    boolean rule60RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("4.01")) < 0;
    }

    /** CONFIR_61: amount >= 2500. */
    boolean rule61Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_62: score > 20. */
    boolean rule62Score(Confirmation confirmation) {
        return confirmation.getScore() > 20;
    }

    /** CONFIR_63: term >= 3. */
    boolean rule63Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 3;
    }

    /** CONFIR_64: feeAmount > 5000. */
    boolean rule64FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_65: limitAmount < 25000. */
    boolean rule65LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_66: attempts > 21. */
    boolean rule66Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 21;
    }

    /** CONFIR_67: priority >= 34. */
    boolean rule67Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 34;
    }

    /** CONFIR_68: ratePercent < 6.55. */
    boolean rule68RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("6.55")) < 0;
    }

    /** CONFIR_69: amount < 25000. */
    boolean rule69Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_70: score < 25. */
    boolean rule70Score(Confirmation confirmation) {
        return confirmation.getScore() < 25;
    }

    /** CONFIR_71: term < 29. */
    boolean rule71Term(Confirmation confirmation) {
        return confirmation.getTerm() < 29;
    }

    /** CONFIR_72: feeAmount < 250. */
    boolean rule72FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_73: limitAmount >= 2500. */
    boolean rule73LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_74: attempts >= 14. */
    boolean rule74Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 14;
    }

    /** CONFIR_75: priority > 40. */
    boolean rule75Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 40;
    }

    /** CONFIR_76: ratePercent > 5.53. */
    boolean rule76RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("5.53")) > 0;
    }

    /** CONFIR_77: amount >= 5000. */
    boolean rule77Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_78: score > 36. */
    boolean rule78Score(Confirmation confirmation) {
        return confirmation.getScore() > 36;
    }

    /** CONFIR_79: term > 26. */
    boolean rule79Term(Confirmation confirmation) {
        return confirmation.getTerm() > 26;
    }

    /** CONFIR_80: feeAmount < 1000. */
    boolean rule80FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_81: limitAmount >= 10000. */
    boolean rule81LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_82: attempts >= 11. */
    boolean rule82Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 11;
    }

    /** CONFIR_83: priority > 26. */
    boolean rule83Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 26;
    }

    /** CONFIR_84: ratePercent < 11.94. */
    boolean rule84RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("11.94")) < 0;
    }

    /** CONFIR_85: amount > 10000. */
    boolean rule85Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_86: score >= 12. */
    boolean rule86Score(Confirmation confirmation) {
        return confirmation.getScore() >= 12;
    }

    /** CONFIR_87: term < 34. */
    boolean rule87Term(Confirmation confirmation) {
        return confirmation.getTerm() < 34;
    }

    /** CONFIR_88: feeAmount < 250. */
    boolean rule88FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_89: limitAmount < 250. */
    boolean rule89LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_90: attempts < 37. */
    boolean rule90Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 37;
    }

    /** CONFIR_91: priority < 17. */
    boolean rule91Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 17;
    }

    /** CONFIR_92: ratePercent >= 21.22. */
    boolean rule92RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("21.22")) >= 0;
    }

    /** CONFIR_93: amount > 250. */
    boolean rule93Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_94: score < 37. */
    boolean rule94Score(Confirmation confirmation) {
        return confirmation.getScore() < 37;
    }

    /** CONFIR_95: term >= 7. */
    boolean rule95Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 7;
    }

    /** CONFIR_96: feeAmount < 2500. */
    boolean rule96FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_97: limitAmount > 10000. */
    boolean rule97LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
