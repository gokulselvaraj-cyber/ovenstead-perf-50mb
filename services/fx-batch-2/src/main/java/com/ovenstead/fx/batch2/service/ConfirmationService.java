package com.ovenstead.fx.batch2.service;

import com.ovenstead.fx.batch2.domain.Confirmation;
import com.ovenstead.fx.batch2.repository.ConfirmationRepository;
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
        if (rule1FeeAmount(confirmation)) {
            problems.add("CONFIR_01");
        }
        if (rule2RatePercent(confirmation)) {
            problems.add("CONFIR_02");
        }
        if (rule3Attempts(confirmation)) {
            problems.add("CONFIR_03");
        }
        if (rule4Term(confirmation)) {
            problems.add("CONFIR_04");
        }
        if (rule5Amount(confirmation)) {
            problems.add("CONFIR_05");
        }
        if (rule6Score(confirmation)) {
            problems.add("CONFIR_06");
        }
        if (rule7Priority(confirmation)) {
            problems.add("CONFIR_07");
        }
        if (rule8LimitAmount(confirmation)) {
            problems.add("CONFIR_08");
        }
        if (rule9FeeAmount(confirmation)) {
            problems.add("CONFIR_09");
        }
        if (rule10RatePercent(confirmation)) {
            problems.add("CONFIR_10");
        }
        if (rule11Attempts(confirmation)) {
            problems.add("CONFIR_11");
        }
        if (rule12Term(confirmation)) {
            problems.add("CONFIR_12");
        }
        if (rule13Amount(confirmation)) {
            problems.add("CONFIR_13");
        }
        if (rule14Score(confirmation)) {
            problems.add("CONFIR_14");
        }
        if (rule15Priority(confirmation)) {
            problems.add("CONFIR_15");
        }
        if (rule16LimitAmount(confirmation)) {
            problems.add("CONFIR_16");
        }
        if (rule17FeeAmount(confirmation)) {
            problems.add("CONFIR_17");
        }
        if (rule18RatePercent(confirmation)) {
            problems.add("CONFIR_18");
        }
        if (rule19Attempts(confirmation)) {
            problems.add("CONFIR_19");
        }
        if (rule20Term(confirmation)) {
            problems.add("CONFIR_20");
        }
        if (rule21Amount(confirmation)) {
            problems.add("CONFIR_21");
        }
        if (rule22Score(confirmation)) {
            problems.add("CONFIR_22");
        }
        if (rule23Priority(confirmation)) {
            problems.add("CONFIR_23");
        }
        if (rule24LimitAmount(confirmation)) {
            problems.add("CONFIR_24");
        }
        if (rule25FeeAmount(confirmation)) {
            problems.add("CONFIR_25");
        }
        if (rule26RatePercent(confirmation)) {
            problems.add("CONFIR_26");
        }
        if (rule27Attempts(confirmation)) {
            problems.add("CONFIR_27");
        }
        if (rule28Term(confirmation)) {
            problems.add("CONFIR_28");
        }
        if (rule29Amount(confirmation)) {
            problems.add("CONFIR_29");
        }
        if (rule30Score(confirmation)) {
            problems.add("CONFIR_30");
        }
        if (rule31Priority(confirmation)) {
            problems.add("CONFIR_31");
        }
        if (rule32LimitAmount(confirmation)) {
            problems.add("CONFIR_32");
        }
        if (rule33FeeAmount(confirmation)) {
            problems.add("CONFIR_33");
        }
        if (rule34RatePercent(confirmation)) {
            problems.add("CONFIR_34");
        }
        if (rule35Attempts(confirmation)) {
            problems.add("CONFIR_35");
        }
        if (rule36Term(confirmation)) {
            problems.add("CONFIR_36");
        }
        if (rule37Amount(confirmation)) {
            problems.add("CONFIR_37");
        }
        if (rule38Score(confirmation)) {
            problems.add("CONFIR_38");
        }
        if (rule39Priority(confirmation)) {
            problems.add("CONFIR_39");
        }
        if (rule40LimitAmount(confirmation)) {
            problems.add("CONFIR_40");
        }
        if (rule41FeeAmount(confirmation)) {
            problems.add("CONFIR_41");
        }
        if (rule42RatePercent(confirmation)) {
            problems.add("CONFIR_42");
        }
        if (rule43Attempts(confirmation)) {
            problems.add("CONFIR_43");
        }
        if (rule44Term(confirmation)) {
            problems.add("CONFIR_44");
        }
        if (rule45Amount(confirmation)) {
            problems.add("CONFIR_45");
        }
        if (rule46Score(confirmation)) {
            problems.add("CONFIR_46");
        }
        if (rule47Priority(confirmation)) {
            problems.add("CONFIR_47");
        }
        if (rule48LimitAmount(confirmation)) {
            problems.add("CONFIR_48");
        }
        if (rule49FeeAmount(confirmation)) {
            problems.add("CONFIR_49");
        }
        if (rule50RatePercent(confirmation)) {
            problems.add("CONFIR_50");
        }
        if (rule51Attempts(confirmation)) {
            problems.add("CONFIR_51");
        }
        if (rule52Term(confirmation)) {
            problems.add("CONFIR_52");
        }
        if (rule53Amount(confirmation)) {
            problems.add("CONFIR_53");
        }
        if (rule54Score(confirmation)) {
            problems.add("CONFIR_54");
        }
        if (rule55Priority(confirmation)) {
            problems.add("CONFIR_55");
        }
        if (rule56LimitAmount(confirmation)) {
            problems.add("CONFIR_56");
        }
        if (rule57FeeAmount(confirmation)) {
            problems.add("CONFIR_57");
        }
        if (rule58RatePercent(confirmation)) {
            problems.add("CONFIR_58");
        }
        if (rule59Attempts(confirmation)) {
            problems.add("CONFIR_59");
        }
        if (rule60Term(confirmation)) {
            problems.add("CONFIR_60");
        }
        if (rule61Amount(confirmation)) {
            problems.add("CONFIR_61");
        }
        if (rule62Score(confirmation)) {
            problems.add("CONFIR_62");
        }
        if (rule63Priority(confirmation)) {
            problems.add("CONFIR_63");
        }
        if (rule64LimitAmount(confirmation)) {
            problems.add("CONFIR_64");
        }
        if (rule65FeeAmount(confirmation)) {
            problems.add("CONFIR_65");
        }
        if (rule66RatePercent(confirmation)) {
            problems.add("CONFIR_66");
        }
        if (rule67Attempts(confirmation)) {
            problems.add("CONFIR_67");
        }
        if (rule68Term(confirmation)) {
            problems.add("CONFIR_68");
        }
        if (rule69Amount(confirmation)) {
            problems.add("CONFIR_69");
        }
        if (rule70Score(confirmation)) {
            problems.add("CONFIR_70");
        }
        if (rule71Priority(confirmation)) {
            problems.add("CONFIR_71");
        }
        if (rule72LimitAmount(confirmation)) {
            problems.add("CONFIR_72");
        }
        if (rule73FeeAmount(confirmation)) {
            problems.add("CONFIR_73");
        }
        if (rule74RatePercent(confirmation)) {
            problems.add("CONFIR_74");
        }
        if (rule75Attempts(confirmation)) {
            problems.add("CONFIR_75");
        }
        if (rule76Term(confirmation)) {
            problems.add("CONFIR_76");
        }
        if (rule77Amount(confirmation)) {
            problems.add("CONFIR_77");
        }
        if (rule78Score(confirmation)) {
            problems.add("CONFIR_78");
        }
        if (rule79Priority(confirmation)) {
            problems.add("CONFIR_79");
        }
        if (rule80LimitAmount(confirmation)) {
            problems.add("CONFIR_80");
        }
        if (rule81FeeAmount(confirmation)) {
            problems.add("CONFIR_81");
        }
        if (rule82RatePercent(confirmation)) {
            problems.add("CONFIR_82");
        }
        if (rule83Attempts(confirmation)) {
            problems.add("CONFIR_83");
        }
        if (rule84Term(confirmation)) {
            problems.add("CONFIR_84");
        }
        if (rule85Amount(confirmation)) {
            problems.add("CONFIR_85");
        }
        if (rule86Score(confirmation)) {
            problems.add("CONFIR_86");
        }
        if (rule87Priority(confirmation)) {
            problems.add("CONFIR_87");
        }
        if (rule88LimitAmount(confirmation)) {
            problems.add("CONFIR_88");
        }
        if (rule89FeeAmount(confirmation)) {
            problems.add("CONFIR_89");
        }
        if (rule90RatePercent(confirmation)) {
            problems.add("CONFIR_90");
        }
        if (rule91Attempts(confirmation)) {
            problems.add("CONFIR_91");
        }
        if (rule92Term(confirmation)) {
            problems.add("CONFIR_92");
        }
        if (rule93Amount(confirmation)) {
            problems.add("CONFIR_93");
        }
        if (rule94Score(confirmation)) {
            problems.add("CONFIR_94");
        }
        if (rule95Priority(confirmation)) {
            problems.add("CONFIR_95");
        }
        if (rule96LimitAmount(confirmation)) {
            problems.add("CONFIR_96");
        }
        if (rule97FeeAmount(confirmation)) {
            problems.add("CONFIR_97");
        }
        return problems;
    }

    /** CONFIR_01: feeAmount < 250. */
    boolean rule1FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_02: ratePercent < 1.71. */
    boolean rule2RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("1.71")) < 0;
    }

    /** CONFIR_03: attempts < 18. */
    boolean rule3Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 18;
    }

    /** CONFIR_04: term >= 23. */
    boolean rule4Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 23;
    }

    /** CONFIR_05: amount < 1000. */
    boolean rule5Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_06: score > 8. */
    boolean rule6Score(Confirmation confirmation) {
        return confirmation.getScore() > 8;
    }

    /** CONFIR_07: priority > 22. */
    boolean rule7Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 22;
    }

    /** CONFIR_08: limitAmount >= 1000. */
    boolean rule8LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_09: feeAmount < 10000. */
    boolean rule9FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_10: ratePercent < 3.74. */
    boolean rule10RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("3.74")) < 0;
    }

    /** CONFIR_11: attempts >= 30. */
    boolean rule11Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 30;
    }

    /** CONFIR_12: term > 29. */
    boolean rule12Term(Confirmation confirmation) {
        return confirmation.getTerm() > 29;
    }

    /** CONFIR_13: amount >= 2500. */
    boolean rule13Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_14: score > 23. */
    boolean rule14Score(Confirmation confirmation) {
        return confirmation.getScore() > 23;
    }

    /** CONFIR_15: priority >= 33. */
    boolean rule15Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 33;
    }

    /** CONFIR_16: limitAmount >= 10000. */
    boolean rule16LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_17: feeAmount > 10000. */
    boolean rule17FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_18: ratePercent > 20.66. */
    boolean rule18RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("20.66")) > 0;
    }

    /** CONFIR_19: attempts > 21. */
    boolean rule19Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 21;
    }

    /** CONFIR_20: term < 9. */
    boolean rule20Term(Confirmation confirmation) {
        return confirmation.getTerm() < 9;
    }

    /** CONFIR_21: amount >= 1000. */
    boolean rule21Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_22: score > 11. */
    boolean rule22Score(Confirmation confirmation) {
        return confirmation.getScore() > 11;
    }

    /** CONFIR_23: priority > 28. */
    boolean rule23Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 28;
    }

    /** CONFIR_24: limitAmount >= 5000. */
    boolean rule24LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_25: feeAmount > 1000. */
    boolean rule25FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_26: ratePercent < 13.2. */
    boolean rule26RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("13.2")) < 0;
    }

    /** CONFIR_27: attempts > 23. */
    boolean rule27Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 23;
    }

    /** CONFIR_28: term >= 3. */
    boolean rule28Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 3;
    }

    /** CONFIR_29: amount > 25000. */
    boolean rule29Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_30: score >= 15. */
    boolean rule30Score(Confirmation confirmation) {
        return confirmation.getScore() >= 15;
    }

    /** CONFIR_31: priority > 8. */
    boolean rule31Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 8;
    }

    /** CONFIR_32: limitAmount > 2500. */
    boolean rule32LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_33: feeAmount >= 250. */
    boolean rule33FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_34: ratePercent < 19.66. */
    boolean rule34RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("19.66")) < 0;
    }

    /** CONFIR_35: attempts > 30. */
    boolean rule35Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 30;
    }

    /** CONFIR_36: term >= 15. */
    boolean rule36Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 15;
    }

    /** CONFIR_37: amount < 10000. */
    boolean rule37Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_38: score < 11. */
    boolean rule38Score(Confirmation confirmation) {
        return confirmation.getScore() < 11;
    }

    /** CONFIR_39: priority < 21. */
    boolean rule39Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 21;
    }

    /** CONFIR_40: limitAmount < 5000. */
    boolean rule40LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_41: feeAmount > 25000. */
    boolean rule41FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_42: ratePercent >= 1.34. */
    boolean rule42RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("1.34")) >= 0;
    }

    /** CONFIR_43: attempts > 33. */
    boolean rule43Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 33;
    }

    /** CONFIR_44: term < 34. */
    boolean rule44Term(Confirmation confirmation) {
        return confirmation.getTerm() < 34;
    }

    /** CONFIR_45: amount < 10000. */
    boolean rule45Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_46: score < 28. */
    boolean rule46Score(Confirmation confirmation) {
        return confirmation.getScore() < 28;
    }

    /** CONFIR_47: priority >= 17. */
    boolean rule47Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 17;
    }

    /** CONFIR_48: limitAmount < 25000. */
    boolean rule48LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_49: feeAmount > 1000. */
    boolean rule49FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_50: ratePercent < 8.24. */
    boolean rule50RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("8.24")) < 0;
    }

    /** CONFIR_51: attempts < 25. */
    boolean rule51Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 25;
    }

    /** CONFIR_52: term >= 14. */
    boolean rule52Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 14;
    }

    /** CONFIR_53: amount > 500. */
    boolean rule53Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_54: score >= 12. */
    boolean rule54Score(Confirmation confirmation) {
        return confirmation.getScore() >= 12;
    }

    /** CONFIR_55: priority > 15. */
    boolean rule55Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 15;
    }

    /** CONFIR_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_57: feeAmount < 500. */
    boolean rule57FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_58: ratePercent < 1.17. */
    boolean rule58RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("1.17")) < 0;
    }

    /** CONFIR_59: attempts < 20. */
    boolean rule59Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 20;
    }

    /** CONFIR_60: term > 16. */
    boolean rule60Term(Confirmation confirmation) {
        return confirmation.getTerm() > 16;
    }

    /** CONFIR_61: amount >= 5000. */
    boolean rule61Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_62: score < 21. */
    boolean rule62Score(Confirmation confirmation) {
        return confirmation.getScore() < 21;
    }

    /** CONFIR_63: priority >= 13. */
    boolean rule63Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 13;
    }

    /** CONFIR_64: limitAmount < 5000. */
    boolean rule64LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_65: feeAmount < 250. */
    boolean rule65FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_66: ratePercent >= 24.9. */
    boolean rule66RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("24.9")) >= 0;
    }

    /** CONFIR_67: attempts < 8. */
    boolean rule67Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 8;
    }

    /** CONFIR_68: term >= 11. */
    boolean rule68Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 11;
    }

    /** CONFIR_69: amount >= 2500. */
    boolean rule69Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_70: score < 4. */
    boolean rule70Score(Confirmation confirmation) {
        return confirmation.getScore() < 4;
    }

    /** CONFIR_71: priority > 40. */
    boolean rule71Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 40;
    }

    /** CONFIR_72: limitAmount < 25000. */
    boolean rule72LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_73: feeAmount >= 1000. */
    boolean rule73FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_74: ratePercent < 16.04. */
    boolean rule74RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("16.04")) < 0;
    }

    /** CONFIR_75: attempts > 4. */
    boolean rule75Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 4;
    }

    /** CONFIR_76: term >= 4. */
    boolean rule76Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 4;
    }

    /** CONFIR_77: amount > 500. */
    boolean rule77Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_78: score >= 23. */
    boolean rule78Score(Confirmation confirmation) {
        return confirmation.getScore() >= 23;
    }

    /** CONFIR_79: priority < 19. */
    boolean rule79Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 19;
    }

    /** CONFIR_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_81: feeAmount >= 25000. */
    boolean rule81FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_82: ratePercent < 4.87. */
    boolean rule82RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("4.87")) < 0;
    }

    /** CONFIR_83: attempts > 22. */
    boolean rule83Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 22;
    }

    /** CONFIR_84: term < 20. */
    boolean rule84Term(Confirmation confirmation) {
        return confirmation.getTerm() < 20;
    }

    /** CONFIR_85: amount > 2500. */
    boolean rule85Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_86: score > 34. */
    boolean rule86Score(Confirmation confirmation) {
        return confirmation.getScore() > 34;
    }

    /** CONFIR_87: priority < 27. */
    boolean rule87Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 27;
    }

    /** CONFIR_88: limitAmount > 2500. */
    boolean rule88LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_89: feeAmount < 1000. */
    boolean rule89FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_90: ratePercent >= 23.49. */
    boolean rule90RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("23.49")) >= 0;
    }

    /** CONFIR_91: attempts > 15. */
    boolean rule91Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 15;
    }

    /** CONFIR_92: term >= 37. */
    boolean rule92Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 37;
    }

    /** CONFIR_93: amount > 10000. */
    boolean rule93Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_94: score > 5. */
    boolean rule94Score(Confirmation confirmation) {
        return confirmation.getScore() > 5;
    }

    /** CONFIR_95: priority > 10. */
    boolean rule95Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 10;
    }

    /** CONFIR_96: limitAmount > 500. */
    boolean rule96LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_97: feeAmount > 2500. */
    boolean rule97FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}
