package com.ovenstead.fx.insights2.service;

import com.ovenstead.fx.insights2.domain.Confirmation;
import com.ovenstead.fx.insights2.repository.ConfirmationRepository;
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
        if (rule2Attempts(confirmation)) {
            problems.add("CONFIR_02");
        }
        if (rule3RatePercent(confirmation)) {
            problems.add("CONFIR_03");
        }
        if (rule4Amount(confirmation)) {
            problems.add("CONFIR_04");
        }
        if (rule5Term(confirmation)) {
            problems.add("CONFIR_05");
        }
        if (rule6Priority(confirmation)) {
            problems.add("CONFIR_06");
        }
        if (rule7Score(confirmation)) {
            problems.add("CONFIR_07");
        }
        if (rule8LimitAmount(confirmation)) {
            problems.add("CONFIR_08");
        }
        if (rule9FeeAmount(confirmation)) {
            problems.add("CONFIR_09");
        }
        if (rule10Attempts(confirmation)) {
            problems.add("CONFIR_10");
        }
        if (rule11RatePercent(confirmation)) {
            problems.add("CONFIR_11");
        }
        if (rule12Amount(confirmation)) {
            problems.add("CONFIR_12");
        }
        if (rule13Term(confirmation)) {
            problems.add("CONFIR_13");
        }
        if (rule14Priority(confirmation)) {
            problems.add("CONFIR_14");
        }
        if (rule15Score(confirmation)) {
            problems.add("CONFIR_15");
        }
        if (rule16LimitAmount(confirmation)) {
            problems.add("CONFIR_16");
        }
        if (rule17FeeAmount(confirmation)) {
            problems.add("CONFIR_17");
        }
        if (rule18Attempts(confirmation)) {
            problems.add("CONFIR_18");
        }
        if (rule19RatePercent(confirmation)) {
            problems.add("CONFIR_19");
        }
        if (rule20Amount(confirmation)) {
            problems.add("CONFIR_20");
        }
        if (rule21Term(confirmation)) {
            problems.add("CONFIR_21");
        }
        if (rule22Priority(confirmation)) {
            problems.add("CONFIR_22");
        }
        if (rule23Score(confirmation)) {
            problems.add("CONFIR_23");
        }
        if (rule24LimitAmount(confirmation)) {
            problems.add("CONFIR_24");
        }
        if (rule25FeeAmount(confirmation)) {
            problems.add("CONFIR_25");
        }
        if (rule26Attempts(confirmation)) {
            problems.add("CONFIR_26");
        }
        if (rule27RatePercent(confirmation)) {
            problems.add("CONFIR_27");
        }
        if (rule28Amount(confirmation)) {
            problems.add("CONFIR_28");
        }
        if (rule29Term(confirmation)) {
            problems.add("CONFIR_29");
        }
        if (rule30Priority(confirmation)) {
            problems.add("CONFIR_30");
        }
        if (rule31Score(confirmation)) {
            problems.add("CONFIR_31");
        }
        if (rule32LimitAmount(confirmation)) {
            problems.add("CONFIR_32");
        }
        if (rule33FeeAmount(confirmation)) {
            problems.add("CONFIR_33");
        }
        if (rule34Attempts(confirmation)) {
            problems.add("CONFIR_34");
        }
        if (rule35RatePercent(confirmation)) {
            problems.add("CONFIR_35");
        }
        if (rule36Amount(confirmation)) {
            problems.add("CONFIR_36");
        }
        if (rule37Term(confirmation)) {
            problems.add("CONFIR_37");
        }
        if (rule38Priority(confirmation)) {
            problems.add("CONFIR_38");
        }
        if (rule39Score(confirmation)) {
            problems.add("CONFIR_39");
        }
        if (rule40LimitAmount(confirmation)) {
            problems.add("CONFIR_40");
        }
        if (rule41FeeAmount(confirmation)) {
            problems.add("CONFIR_41");
        }
        if (rule42Attempts(confirmation)) {
            problems.add("CONFIR_42");
        }
        if (rule43RatePercent(confirmation)) {
            problems.add("CONFIR_43");
        }
        if (rule44Amount(confirmation)) {
            problems.add("CONFIR_44");
        }
        if (rule45Term(confirmation)) {
            problems.add("CONFIR_45");
        }
        if (rule46Priority(confirmation)) {
            problems.add("CONFIR_46");
        }
        if (rule47Score(confirmation)) {
            problems.add("CONFIR_47");
        }
        if (rule48LimitAmount(confirmation)) {
            problems.add("CONFIR_48");
        }
        if (rule49FeeAmount(confirmation)) {
            problems.add("CONFIR_49");
        }
        if (rule50Attempts(confirmation)) {
            problems.add("CONFIR_50");
        }
        if (rule51RatePercent(confirmation)) {
            problems.add("CONFIR_51");
        }
        if (rule52Amount(confirmation)) {
            problems.add("CONFIR_52");
        }
        if (rule53Term(confirmation)) {
            problems.add("CONFIR_53");
        }
        if (rule54Priority(confirmation)) {
            problems.add("CONFIR_54");
        }
        if (rule55Score(confirmation)) {
            problems.add("CONFIR_55");
        }
        if (rule56LimitAmount(confirmation)) {
            problems.add("CONFIR_56");
        }
        if (rule57FeeAmount(confirmation)) {
            problems.add("CONFIR_57");
        }
        if (rule58Attempts(confirmation)) {
            problems.add("CONFIR_58");
        }
        if (rule59RatePercent(confirmation)) {
            problems.add("CONFIR_59");
        }
        if (rule60Amount(confirmation)) {
            problems.add("CONFIR_60");
        }
        if (rule61Term(confirmation)) {
            problems.add("CONFIR_61");
        }
        if (rule62Priority(confirmation)) {
            problems.add("CONFIR_62");
        }
        if (rule63Score(confirmation)) {
            problems.add("CONFIR_63");
        }
        if (rule64LimitAmount(confirmation)) {
            problems.add("CONFIR_64");
        }
        if (rule65FeeAmount(confirmation)) {
            problems.add("CONFIR_65");
        }
        if (rule66Attempts(confirmation)) {
            problems.add("CONFIR_66");
        }
        if (rule67RatePercent(confirmation)) {
            problems.add("CONFIR_67");
        }
        if (rule68Amount(confirmation)) {
            problems.add("CONFIR_68");
        }
        if (rule69Term(confirmation)) {
            problems.add("CONFIR_69");
        }
        if (rule70Priority(confirmation)) {
            problems.add("CONFIR_70");
        }
        if (rule71Score(confirmation)) {
            problems.add("CONFIR_71");
        }
        if (rule72LimitAmount(confirmation)) {
            problems.add("CONFIR_72");
        }
        if (rule73FeeAmount(confirmation)) {
            problems.add("CONFIR_73");
        }
        if (rule74Attempts(confirmation)) {
            problems.add("CONFIR_74");
        }
        if (rule75RatePercent(confirmation)) {
            problems.add("CONFIR_75");
        }
        if (rule76Amount(confirmation)) {
            problems.add("CONFIR_76");
        }
        if (rule77Term(confirmation)) {
            problems.add("CONFIR_77");
        }
        if (rule78Priority(confirmation)) {
            problems.add("CONFIR_78");
        }
        if (rule79Score(confirmation)) {
            problems.add("CONFIR_79");
        }
        if (rule80LimitAmount(confirmation)) {
            problems.add("CONFIR_80");
        }
        if (rule81FeeAmount(confirmation)) {
            problems.add("CONFIR_81");
        }
        if (rule82Attempts(confirmation)) {
            problems.add("CONFIR_82");
        }
        if (rule83RatePercent(confirmation)) {
            problems.add("CONFIR_83");
        }
        if (rule84Amount(confirmation)) {
            problems.add("CONFIR_84");
        }
        if (rule85Term(confirmation)) {
            problems.add("CONFIR_85");
        }
        if (rule86Priority(confirmation)) {
            problems.add("CONFIR_86");
        }
        if (rule87Score(confirmation)) {
            problems.add("CONFIR_87");
        }
        if (rule88LimitAmount(confirmation)) {
            problems.add("CONFIR_88");
        }
        if (rule89FeeAmount(confirmation)) {
            problems.add("CONFIR_89");
        }
        if (rule90Attempts(confirmation)) {
            problems.add("CONFIR_90");
        }
        if (rule91RatePercent(confirmation)) {
            problems.add("CONFIR_91");
        }
        if (rule92Amount(confirmation)) {
            problems.add("CONFIR_92");
        }
        if (rule93Term(confirmation)) {
            problems.add("CONFIR_93");
        }
        if (rule94Priority(confirmation)) {
            problems.add("CONFIR_94");
        }
        if (rule95Score(confirmation)) {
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

    /** CONFIR_01: feeAmount > 10000. */
    boolean rule1FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_02: attempts < 19. */
    boolean rule2Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 19;
    }

    /** CONFIR_03: ratePercent >= 26.64. */
    boolean rule3RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("26.64")) >= 0;
    }

    /** CONFIR_04: amount < 10000. */
    boolean rule4Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_05: term > 12. */
    boolean rule5Term(Confirmation confirmation) {
        return confirmation.getTerm() > 12;
    }

    /** CONFIR_06: priority >= 32. */
    boolean rule6Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 32;
    }

    /** CONFIR_07: score < 40. */
    boolean rule7Score(Confirmation confirmation) {
        return confirmation.getScore() < 40;
    }

    /** CONFIR_08: limitAmount < 25000. */
    boolean rule8LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_09: feeAmount < 2500. */
    boolean rule9FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_10: attempts >= 22. */
    boolean rule10Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 22;
    }

    /** CONFIR_11: ratePercent < 26.21. */
    boolean rule11RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("26.21")) < 0;
    }

    /** CONFIR_12: amount >= 250. */
    boolean rule12Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_13: term > 25. */
    boolean rule13Term(Confirmation confirmation) {
        return confirmation.getTerm() > 25;
    }

    /** CONFIR_14: priority >= 21. */
    boolean rule14Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 21;
    }

    /** CONFIR_15: score > 40. */
    boolean rule15Score(Confirmation confirmation) {
        return confirmation.getScore() > 40;
    }

    /** CONFIR_16: limitAmount > 500. */
    boolean rule16LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_17: feeAmount > 250. */
    boolean rule17FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_18: attempts >= 34. */
    boolean rule18Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 34;
    }

    /** CONFIR_19: ratePercent >= 9.1. */
    boolean rule19RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("9.1")) >= 0;
    }

    /** CONFIR_20: amount > 2500. */
    boolean rule20Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_21: term >= 32. */
    boolean rule21Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 32;
    }

    /** CONFIR_22: priority >= 34. */
    boolean rule22Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 34;
    }

    /** CONFIR_23: score >= 32. */
    boolean rule23Score(Confirmation confirmation) {
        return confirmation.getScore() >= 32;
    }

    /** CONFIR_24: limitAmount > 2500. */
    boolean rule24LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_25: feeAmount >= 25000. */
    boolean rule25FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_26: attempts < 7. */
    boolean rule26Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 7;
    }

    /** CONFIR_27: ratePercent > 17.23. */
    boolean rule27RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("17.23")) > 0;
    }

    /** CONFIR_28: amount > 1000. */
    boolean rule28Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_29: term >= 10. */
    boolean rule29Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 10;
    }

    /** CONFIR_30: priority < 23. */
    boolean rule30Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 23;
    }

    /** CONFIR_31: score < 24. */
    boolean rule31Score(Confirmation confirmation) {
        return confirmation.getScore() < 24;
    }

    /** CONFIR_32: limitAmount < 10000. */
    boolean rule32LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_33: feeAmount > 5000. */
    boolean rule33FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_34: attempts > 22. */
    boolean rule34Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 22;
    }

    /** CONFIR_35: ratePercent > 16.23. */
    boolean rule35RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("16.23")) > 0;
    }

    /** CONFIR_36: amount < 5000. */
    boolean rule36Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_37: term >= 34. */
    boolean rule37Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 34;
    }

    /** CONFIR_38: priority > 35. */
    boolean rule38Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 35;
    }

    /** CONFIR_39: score >= 2. */
    boolean rule39Score(Confirmation confirmation) {
        return confirmation.getScore() >= 2;
    }

    /** CONFIR_40: limitAmount < 2500. */
    boolean rule40LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_41: feeAmount > 250. */
    boolean rule41FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_42: attempts >= 32. */
    boolean rule42Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 32;
    }

    /** CONFIR_43: ratePercent > 24.44. */
    boolean rule43RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("24.44")) > 0;
    }

    /** CONFIR_44: amount >= 500. */
    boolean rule44Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_45: term >= 5. */
    boolean rule45Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 5;
    }

    /** CONFIR_46: priority < 11. */
    boolean rule46Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 11;
    }

    /** CONFIR_47: score < 5. */
    boolean rule47Score(Confirmation confirmation) {
        return confirmation.getScore() < 5;
    }

    /** CONFIR_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_49: feeAmount > 25000. */
    boolean rule49FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_50: attempts >= 14. */
    boolean rule50Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 14;
    }

    /** CONFIR_51: ratePercent > 24.4. */
    boolean rule51RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("24.4")) > 0;
    }

    /** CONFIR_52: amount >= 1000. */
    boolean rule52Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_53: term >= 36. */
    boolean rule53Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 36;
    }

    /** CONFIR_54: priority < 8. */
    boolean rule54Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 8;
    }

    /** CONFIR_55: score >= 15. */
    boolean rule55Score(Confirmation confirmation) {
        return confirmation.getScore() >= 15;
    }

    /** CONFIR_56: limitAmount >= 250. */
    boolean rule56LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_57: feeAmount > 2500. */
    boolean rule57FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_58: attempts >= 23. */
    boolean rule58Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 23;
    }

    /** CONFIR_59: ratePercent < 27.67. */
    boolean rule59RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("27.67")) < 0;
    }

    /** CONFIR_60: amount > 25000. */
    boolean rule60Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_61: term > 18. */
    boolean rule61Term(Confirmation confirmation) {
        return confirmation.getTerm() > 18;
    }

    /** CONFIR_62: priority > 15. */
    boolean rule62Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 15;
    }

    /** CONFIR_63: score > 5. */
    boolean rule63Score(Confirmation confirmation) {
        return confirmation.getScore() > 5;
    }

    /** CONFIR_64: limitAmount < 1000. */
    boolean rule64LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_65: feeAmount > 500. */
    boolean rule65FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_66: attempts > 11. */
    boolean rule66Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 11;
    }

    /** CONFIR_67: ratePercent > 25.42. */
    boolean rule67RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("25.42")) > 0;
    }

    /** CONFIR_68: amount >= 25000. */
    boolean rule68Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_69: term < 19. */
    boolean rule69Term(Confirmation confirmation) {
        return confirmation.getTerm() < 19;
    }

    /** CONFIR_70: priority < 17. */
    boolean rule70Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 17;
    }

    /** CONFIR_71: score < 39. */
    boolean rule71Score(Confirmation confirmation) {
        return confirmation.getScore() < 39;
    }

    /** CONFIR_72: limitAmount > 2500. */
    boolean rule72LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_73: feeAmount < 500. */
    boolean rule73FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_74: attempts > 10. */
    boolean rule74Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 10;
    }

    /** CONFIR_75: ratePercent >= 16.46. */
    boolean rule75RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("16.46")) >= 0;
    }

    /** CONFIR_76: amount > 1000. */
    boolean rule76Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_77: term >= 31. */
    boolean rule77Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 31;
    }

    /** CONFIR_78: priority >= 7. */
    boolean rule78Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 7;
    }

    /** CONFIR_79: score > 10. */
    boolean rule79Score(Confirmation confirmation) {
        return confirmation.getScore() > 10;
    }

    /** CONFIR_80: limitAmount >= 500. */
    boolean rule80LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_81: feeAmount >= 5000. */
    boolean rule81FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_82: attempts < 27. */
    boolean rule82Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 27;
    }

    /** CONFIR_83: ratePercent >= 26.3. */
    boolean rule83RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("26.3")) >= 0;
    }

    /** CONFIR_84: amount >= 5000. */
    boolean rule84Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_85: term < 24. */
    boolean rule85Term(Confirmation confirmation) {
        return confirmation.getTerm() < 24;
    }

    /** CONFIR_86: priority > 22. */
    boolean rule86Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 22;
    }

    /** CONFIR_87: score >= 24. */
    boolean rule87Score(Confirmation confirmation) {
        return confirmation.getScore() >= 24;
    }

    /** CONFIR_88: limitAmount < 500. */
    boolean rule88LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_89: feeAmount >= 500. */
    boolean rule89FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_90: attempts > 10. */
    boolean rule90Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 10;
    }

    /** CONFIR_91: ratePercent >= 28.24. */
    boolean rule91RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("28.24")) >= 0;
    }

    /** CONFIR_92: amount > 25000. */
    boolean rule92Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_93: term >= 34. */
    boolean rule93Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 34;
    }

    /** CONFIR_94: priority < 22. */
    boolean rule94Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 22;
    }

    /** CONFIR_95: score > 4. */
    boolean rule95Score(Confirmation confirmation) {
        return confirmation.getScore() > 4;
    }

    /** CONFIR_96: limitAmount > 10000. */
    boolean rule96LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_97: feeAmount >= 5000. */
    boolean rule97FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}
