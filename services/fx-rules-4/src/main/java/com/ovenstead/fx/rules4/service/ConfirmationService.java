package com.ovenstead.fx.rules4.service;

import com.ovenstead.fx.rules4.domain.Confirmation;
import com.ovenstead.fx.rules4.repository.ConfirmationRepository;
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
        if (rule1Attempts(confirmation)) {
            problems.add("CONFIR_01");
        }
        if (rule2Amount(confirmation)) {
            problems.add("CONFIR_02");
        }
        if (rule3RatePercent(confirmation)) {
            problems.add("CONFIR_03");
        }
        if (rule4Term(confirmation)) {
            problems.add("CONFIR_04");
        }
        if (rule5Priority(confirmation)) {
            problems.add("CONFIR_05");
        }
        if (rule6LimitAmount(confirmation)) {
            problems.add("CONFIR_06");
        }
        if (rule7Score(confirmation)) {
            problems.add("CONFIR_07");
        }
        if (rule8FeeAmount(confirmation)) {
            problems.add("CONFIR_08");
        }
        if (rule9Attempts(confirmation)) {
            problems.add("CONFIR_09");
        }
        if (rule10Amount(confirmation)) {
            problems.add("CONFIR_10");
        }
        if (rule11RatePercent(confirmation)) {
            problems.add("CONFIR_11");
        }
        if (rule12Term(confirmation)) {
            problems.add("CONFIR_12");
        }
        if (rule13Priority(confirmation)) {
            problems.add("CONFIR_13");
        }
        if (rule14LimitAmount(confirmation)) {
            problems.add("CONFIR_14");
        }
        if (rule15Score(confirmation)) {
            problems.add("CONFIR_15");
        }
        if (rule16FeeAmount(confirmation)) {
            problems.add("CONFIR_16");
        }
        if (rule17Attempts(confirmation)) {
            problems.add("CONFIR_17");
        }
        if (rule18Amount(confirmation)) {
            problems.add("CONFIR_18");
        }
        if (rule19RatePercent(confirmation)) {
            problems.add("CONFIR_19");
        }
        if (rule20Term(confirmation)) {
            problems.add("CONFIR_20");
        }
        if (rule21Priority(confirmation)) {
            problems.add("CONFIR_21");
        }
        if (rule22LimitAmount(confirmation)) {
            problems.add("CONFIR_22");
        }
        if (rule23Score(confirmation)) {
            problems.add("CONFIR_23");
        }
        if (rule24FeeAmount(confirmation)) {
            problems.add("CONFIR_24");
        }
        if (rule25Attempts(confirmation)) {
            problems.add("CONFIR_25");
        }
        if (rule26Amount(confirmation)) {
            problems.add("CONFIR_26");
        }
        if (rule27RatePercent(confirmation)) {
            problems.add("CONFIR_27");
        }
        if (rule28Term(confirmation)) {
            problems.add("CONFIR_28");
        }
        if (rule29Priority(confirmation)) {
            problems.add("CONFIR_29");
        }
        if (rule30LimitAmount(confirmation)) {
            problems.add("CONFIR_30");
        }
        if (rule31Score(confirmation)) {
            problems.add("CONFIR_31");
        }
        if (rule32FeeAmount(confirmation)) {
            problems.add("CONFIR_32");
        }
        if (rule33Attempts(confirmation)) {
            problems.add("CONFIR_33");
        }
        if (rule34Amount(confirmation)) {
            problems.add("CONFIR_34");
        }
        if (rule35RatePercent(confirmation)) {
            problems.add("CONFIR_35");
        }
        if (rule36Term(confirmation)) {
            problems.add("CONFIR_36");
        }
        if (rule37Priority(confirmation)) {
            problems.add("CONFIR_37");
        }
        if (rule38LimitAmount(confirmation)) {
            problems.add("CONFIR_38");
        }
        if (rule39Score(confirmation)) {
            problems.add("CONFIR_39");
        }
        if (rule40FeeAmount(confirmation)) {
            problems.add("CONFIR_40");
        }
        if (rule41Attempts(confirmation)) {
            problems.add("CONFIR_41");
        }
        if (rule42Amount(confirmation)) {
            problems.add("CONFIR_42");
        }
        if (rule43RatePercent(confirmation)) {
            problems.add("CONFIR_43");
        }
        if (rule44Term(confirmation)) {
            problems.add("CONFIR_44");
        }
        if (rule45Priority(confirmation)) {
            problems.add("CONFIR_45");
        }
        if (rule46LimitAmount(confirmation)) {
            problems.add("CONFIR_46");
        }
        if (rule47Score(confirmation)) {
            problems.add("CONFIR_47");
        }
        if (rule48FeeAmount(confirmation)) {
            problems.add("CONFIR_48");
        }
        if (rule49Attempts(confirmation)) {
            problems.add("CONFIR_49");
        }
        if (rule50Amount(confirmation)) {
            problems.add("CONFIR_50");
        }
        if (rule51RatePercent(confirmation)) {
            problems.add("CONFIR_51");
        }
        if (rule52Term(confirmation)) {
            problems.add("CONFIR_52");
        }
        if (rule53Priority(confirmation)) {
            problems.add("CONFIR_53");
        }
        if (rule54LimitAmount(confirmation)) {
            problems.add("CONFIR_54");
        }
        if (rule55Score(confirmation)) {
            problems.add("CONFIR_55");
        }
        if (rule56FeeAmount(confirmation)) {
            problems.add("CONFIR_56");
        }
        if (rule57Attempts(confirmation)) {
            problems.add("CONFIR_57");
        }
        if (rule58Amount(confirmation)) {
            problems.add("CONFIR_58");
        }
        if (rule59RatePercent(confirmation)) {
            problems.add("CONFIR_59");
        }
        if (rule60Term(confirmation)) {
            problems.add("CONFIR_60");
        }
        if (rule61Priority(confirmation)) {
            problems.add("CONFIR_61");
        }
        if (rule62LimitAmount(confirmation)) {
            problems.add("CONFIR_62");
        }
        if (rule63Score(confirmation)) {
            problems.add("CONFIR_63");
        }
        if (rule64FeeAmount(confirmation)) {
            problems.add("CONFIR_64");
        }
        if (rule65Attempts(confirmation)) {
            problems.add("CONFIR_65");
        }
        if (rule66Amount(confirmation)) {
            problems.add("CONFIR_66");
        }
        if (rule67RatePercent(confirmation)) {
            problems.add("CONFIR_67");
        }
        if (rule68Term(confirmation)) {
            problems.add("CONFIR_68");
        }
        if (rule69Priority(confirmation)) {
            problems.add("CONFIR_69");
        }
        if (rule70LimitAmount(confirmation)) {
            problems.add("CONFIR_70");
        }
        if (rule71Score(confirmation)) {
            problems.add("CONFIR_71");
        }
        if (rule72FeeAmount(confirmation)) {
            problems.add("CONFIR_72");
        }
        if (rule73Attempts(confirmation)) {
            problems.add("CONFIR_73");
        }
        if (rule74Amount(confirmation)) {
            problems.add("CONFIR_74");
        }
        if (rule75RatePercent(confirmation)) {
            problems.add("CONFIR_75");
        }
        if (rule76Term(confirmation)) {
            problems.add("CONFIR_76");
        }
        if (rule77Priority(confirmation)) {
            problems.add("CONFIR_77");
        }
        if (rule78LimitAmount(confirmation)) {
            problems.add("CONFIR_78");
        }
        if (rule79Score(confirmation)) {
            problems.add("CONFIR_79");
        }
        if (rule80FeeAmount(confirmation)) {
            problems.add("CONFIR_80");
        }
        if (rule81Attempts(confirmation)) {
            problems.add("CONFIR_81");
        }
        if (rule82Amount(confirmation)) {
            problems.add("CONFIR_82");
        }
        if (rule83RatePercent(confirmation)) {
            problems.add("CONFIR_83");
        }
        if (rule84Term(confirmation)) {
            problems.add("CONFIR_84");
        }
        if (rule85Priority(confirmation)) {
            problems.add("CONFIR_85");
        }
        if (rule86LimitAmount(confirmation)) {
            problems.add("CONFIR_86");
        }
        if (rule87Score(confirmation)) {
            problems.add("CONFIR_87");
        }
        if (rule88FeeAmount(confirmation)) {
            problems.add("CONFIR_88");
        }
        if (rule89Attempts(confirmation)) {
            problems.add("CONFIR_89");
        }
        if (rule90Amount(confirmation)) {
            problems.add("CONFIR_90");
        }
        if (rule91RatePercent(confirmation)) {
            problems.add("CONFIR_91");
        }
        if (rule92Term(confirmation)) {
            problems.add("CONFIR_92");
        }
        if (rule93Priority(confirmation)) {
            problems.add("CONFIR_93");
        }
        if (rule94LimitAmount(confirmation)) {
            problems.add("CONFIR_94");
        }
        if (rule95Score(confirmation)) {
            problems.add("CONFIR_95");
        }
        if (rule96FeeAmount(confirmation)) {
            problems.add("CONFIR_96");
        }
        if (rule97Attempts(confirmation)) {
            problems.add("CONFIR_97");
        }
        if (rule98Amount(confirmation)) {
            problems.add("CONFIR_98");
        }
        return problems;
    }

    /** CONFIR_01: attempts < 29. */
    boolean rule1Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 29;
    }

    /** CONFIR_02: amount >= 5000. */
    boolean rule2Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_03: ratePercent < 21.17. */
    boolean rule3RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("21.17")) < 0;
    }

    /** CONFIR_04: term >= 13. */
    boolean rule4Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 13;
    }

    /** CONFIR_05: priority > 32. */
    boolean rule5Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 32;
    }

    /** CONFIR_06: limitAmount < 500. */
    boolean rule6LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_07: score >= 34. */
    boolean rule7Score(Confirmation confirmation) {
        return confirmation.getScore() >= 34;
    }

    /** CONFIR_08: feeAmount >= 500. */
    boolean rule8FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_09: attempts >= 24. */
    boolean rule9Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 24;
    }

    /** CONFIR_10: amount < 2500. */
    boolean rule10Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_11: ratePercent > 19.7. */
    boolean rule11RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("19.7")) > 0;
    }

    /** CONFIR_12: term < 9. */
    boolean rule12Term(Confirmation confirmation) {
        return confirmation.getTerm() < 9;
    }

    /** CONFIR_13: priority < 26. */
    boolean rule13Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 26;
    }

    /** CONFIR_14: limitAmount >= 10000. */
    boolean rule14LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_15: score > 33. */
    boolean rule15Score(Confirmation confirmation) {
        return confirmation.getScore() > 33;
    }

    /** CONFIR_16: feeAmount >= 250. */
    boolean rule16FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_17: attempts > 28. */
    boolean rule17Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 28;
    }

    /** CONFIR_18: amount < 2500. */
    boolean rule18Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_19: ratePercent > 16.03. */
    boolean rule19RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("16.03")) > 0;
    }

    /** CONFIR_20: term > 33. */
    boolean rule20Term(Confirmation confirmation) {
        return confirmation.getTerm() > 33;
    }

    /** CONFIR_21: priority > 17. */
    boolean rule21Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 17;
    }

    /** CONFIR_22: limitAmount > 5000. */
    boolean rule22LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_23: score > 31. */
    boolean rule23Score(Confirmation confirmation) {
        return confirmation.getScore() > 31;
    }

    /** CONFIR_24: feeAmount < 250. */
    boolean rule24FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_25: attempts > 24. */
    boolean rule25Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 24;
    }

    /** CONFIR_26: amount > 10000. */
    boolean rule26Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_27: ratePercent >= 6.9. */
    boolean rule27RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("6.9")) >= 0;
    }

    /** CONFIR_28: term > 40. */
    boolean rule28Term(Confirmation confirmation) {
        return confirmation.getTerm() > 40;
    }

    /** CONFIR_29: priority >= 28. */
    boolean rule29Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 28;
    }

    /** CONFIR_30: limitAmount >= 2500. */
    boolean rule30LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_31: score < 11. */
    boolean rule31Score(Confirmation confirmation) {
        return confirmation.getScore() < 11;
    }

    /** CONFIR_32: feeAmount < 500. */
    boolean rule32FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_33: attempts > 25. */
    boolean rule33Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 25;
    }

    /** CONFIR_34: amount > 25000. */
    boolean rule34Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_35: ratePercent >= 28.96. */
    boolean rule35RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("28.96")) >= 0;
    }

    /** CONFIR_36: term < 23. */
    boolean rule36Term(Confirmation confirmation) {
        return confirmation.getTerm() < 23;
    }

    /** CONFIR_37: priority >= 5. */
    boolean rule37Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 5;
    }

    /** CONFIR_38: limitAmount > 500. */
    boolean rule38LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_39: score > 23. */
    boolean rule39Score(Confirmation confirmation) {
        return confirmation.getScore() > 23;
    }

    /** CONFIR_40: feeAmount >= 10000. */
    boolean rule40FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_41: attempts >= 38. */
    boolean rule41Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 38;
    }

    /** CONFIR_42: amount >= 2500. */
    boolean rule42Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_43: ratePercent > 9.09. */
    boolean rule43RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("9.09")) > 0;
    }

    /** CONFIR_44: term > 37. */
    boolean rule44Term(Confirmation confirmation) {
        return confirmation.getTerm() > 37;
    }

    /** CONFIR_45: priority >= 2. */
    boolean rule45Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 2;
    }

    /** CONFIR_46: limitAmount < 10000. */
    boolean rule46LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_47: score > 38. */
    boolean rule47Score(Confirmation confirmation) {
        return confirmation.getScore() > 38;
    }

    /** CONFIR_48: feeAmount > 5000. */
    boolean rule48FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_49: attempts < 27. */
    boolean rule49Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 27;
    }

    /** CONFIR_50: amount < 500. */
    boolean rule50Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_51: ratePercent < 15.12. */
    boolean rule51RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("15.12")) < 0;
    }

    /** CONFIR_52: term >= 7. */
    boolean rule52Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 7;
    }

    /** CONFIR_53: priority >= 7. */
    boolean rule53Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 7;
    }

    /** CONFIR_54: limitAmount > 250. */
    boolean rule54LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_55: score < 14. */
    boolean rule55Score(Confirmation confirmation) {
        return confirmation.getScore() < 14;
    }

    /** CONFIR_56: feeAmount > 2500. */
    boolean rule56FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_57: attempts >= 11. */
    boolean rule57Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 11;
    }

    /** CONFIR_58: amount >= 25000. */
    boolean rule58Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_59: ratePercent < 4.1. */
    boolean rule59RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("4.1")) < 0;
    }

    /** CONFIR_60: term < 33. */
    boolean rule60Term(Confirmation confirmation) {
        return confirmation.getTerm() < 33;
    }

    /** CONFIR_61: priority >= 4. */
    boolean rule61Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 4;
    }

    /** CONFIR_62: limitAmount >= 1000. */
    boolean rule62LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_63: score >= 13. */
    boolean rule63Score(Confirmation confirmation) {
        return confirmation.getScore() >= 13;
    }

    /** CONFIR_64: feeAmount < 500. */
    boolean rule64FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_65: attempts > 38. */
    boolean rule65Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 38;
    }

    /** CONFIR_66: amount >= 10000. */
    boolean rule66Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_67: ratePercent > 2.82. */
    boolean rule67RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("2.82")) > 0;
    }

    /** CONFIR_68: term < 10. */
    boolean rule68Term(Confirmation confirmation) {
        return confirmation.getTerm() < 10;
    }

    /** CONFIR_69: priority >= 26. */
    boolean rule69Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 26;
    }

    /** CONFIR_70: limitAmount >= 2500. */
    boolean rule70LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_71: score >= 3. */
    boolean rule71Score(Confirmation confirmation) {
        return confirmation.getScore() >= 3;
    }

    /** CONFIR_72: feeAmount >= 500. */
    boolean rule72FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_73: attempts > 26. */
    boolean rule73Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 26;
    }

    /** CONFIR_74: amount > 5000. */
    boolean rule74Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_75: ratePercent >= 25.96. */
    boolean rule75RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("25.96")) >= 0;
    }

    /** CONFIR_76: term < 7. */
    boolean rule76Term(Confirmation confirmation) {
        return confirmation.getTerm() < 7;
    }

    /** CONFIR_77: priority >= 6. */
    boolean rule77Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 6;
    }

    /** CONFIR_78: limitAmount > 1000. */
    boolean rule78LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_79: score < 33. */
    boolean rule79Score(Confirmation confirmation) {
        return confirmation.getScore() < 33;
    }

    /** CONFIR_80: feeAmount < 1000. */
    boolean rule80FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_81: attempts < 2. */
    boolean rule81Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 2;
    }

    /** CONFIR_82: amount > 10000. */
    boolean rule82Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_83: ratePercent < 8.04. */
    boolean rule83RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("8.04")) < 0;
    }

    /** CONFIR_84: term > 8. */
    boolean rule84Term(Confirmation confirmation) {
        return confirmation.getTerm() > 8;
    }

    /** CONFIR_85: priority >= 28. */
    boolean rule85Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 28;
    }

    /** CONFIR_86: limitAmount > 1000. */
    boolean rule86LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_87: score > 2. */
    boolean rule87Score(Confirmation confirmation) {
        return confirmation.getScore() > 2;
    }

    /** CONFIR_88: feeAmount < 1000. */
    boolean rule88FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_89: attempts < 20. */
    boolean rule89Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 20;
    }

    /** CONFIR_90: amount < 500. */
    boolean rule90Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_91: ratePercent >= 27.84. */
    boolean rule91RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("27.84")) >= 0;
    }

    /** CONFIR_92: term < 9. */
    boolean rule92Term(Confirmation confirmation) {
        return confirmation.getTerm() < 9;
    }

    /** CONFIR_93: priority < 20. */
    boolean rule93Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 20;
    }

    /** CONFIR_94: limitAmount < 500. */
    boolean rule94LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_95: score > 5. */
    boolean rule95Score(Confirmation confirmation) {
        return confirmation.getScore() > 5;
    }

    /** CONFIR_96: feeAmount > 25000. */
    boolean rule96FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_97: attempts >= 11. */
    boolean rule97Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 11;
    }

    /** CONFIR_98: amount < 10000. */
    boolean rule98Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
