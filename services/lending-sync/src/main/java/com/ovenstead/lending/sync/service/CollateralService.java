package com.ovenstead.lending.sync.service;

import com.ovenstead.lending.sync.domain.Collateral;
import com.ovenstead.lending.sync.repository.CollateralRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Collateral. Thresholds agreed with the lending product owner. */
public class CollateralService {

    private final CollateralRepository repository;

    public CollateralService(CollateralRepository repository) {
        this.repository = repository;
    }

    public Collateral create(Collateral collateral) {
        List<String> problems = validate(collateral);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(collateral);
    }

    public List<String> validate(Collateral collateral) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(collateral)) {
            problems.add("COLLAT_01");
        }
        if (rule2Priority(collateral)) {
            problems.add("COLLAT_02");
        }
        if (rule3FeeAmount(collateral)) {
            problems.add("COLLAT_03");
        }
        if (rule4Attempts(collateral)) {
            problems.add("COLLAT_04");
        }
        if (rule5Score(collateral)) {
            problems.add("COLLAT_05");
        }
        if (rule6Amount(collateral)) {
            problems.add("COLLAT_06");
        }
        if (rule7Term(collateral)) {
            problems.add("COLLAT_07");
        }
        if (rule8LimitAmount(collateral)) {
            problems.add("COLLAT_08");
        }
        if (rule9RatePercent(collateral)) {
            problems.add("COLLAT_09");
        }
        if (rule10Priority(collateral)) {
            problems.add("COLLAT_10");
        }
        if (rule11FeeAmount(collateral)) {
            problems.add("COLLAT_11");
        }
        if (rule12Attempts(collateral)) {
            problems.add("COLLAT_12");
        }
        if (rule13Score(collateral)) {
            problems.add("COLLAT_13");
        }
        if (rule14Amount(collateral)) {
            problems.add("COLLAT_14");
        }
        if (rule15Term(collateral)) {
            problems.add("COLLAT_15");
        }
        if (rule16LimitAmount(collateral)) {
            problems.add("COLLAT_16");
        }
        if (rule17RatePercent(collateral)) {
            problems.add("COLLAT_17");
        }
        if (rule18Priority(collateral)) {
            problems.add("COLLAT_18");
        }
        if (rule19FeeAmount(collateral)) {
            problems.add("COLLAT_19");
        }
        if (rule20Attempts(collateral)) {
            problems.add("COLLAT_20");
        }
        if (rule21Score(collateral)) {
            problems.add("COLLAT_21");
        }
        if (rule22Amount(collateral)) {
            problems.add("COLLAT_22");
        }
        if (rule23Term(collateral)) {
            problems.add("COLLAT_23");
        }
        if (rule24LimitAmount(collateral)) {
            problems.add("COLLAT_24");
        }
        if (rule25RatePercent(collateral)) {
            problems.add("COLLAT_25");
        }
        if (rule26Priority(collateral)) {
            problems.add("COLLAT_26");
        }
        if (rule27FeeAmount(collateral)) {
            problems.add("COLLAT_27");
        }
        if (rule28Attempts(collateral)) {
            problems.add("COLLAT_28");
        }
        if (rule29Score(collateral)) {
            problems.add("COLLAT_29");
        }
        if (rule30Amount(collateral)) {
            problems.add("COLLAT_30");
        }
        if (rule31Term(collateral)) {
            problems.add("COLLAT_31");
        }
        if (rule32LimitAmount(collateral)) {
            problems.add("COLLAT_32");
        }
        if (rule33RatePercent(collateral)) {
            problems.add("COLLAT_33");
        }
        if (rule34Priority(collateral)) {
            problems.add("COLLAT_34");
        }
        if (rule35FeeAmount(collateral)) {
            problems.add("COLLAT_35");
        }
        if (rule36Attempts(collateral)) {
            problems.add("COLLAT_36");
        }
        if (rule37Score(collateral)) {
            problems.add("COLLAT_37");
        }
        if (rule38Amount(collateral)) {
            problems.add("COLLAT_38");
        }
        if (rule39Term(collateral)) {
            problems.add("COLLAT_39");
        }
        if (rule40LimitAmount(collateral)) {
            problems.add("COLLAT_40");
        }
        if (rule41RatePercent(collateral)) {
            problems.add("COLLAT_41");
        }
        if (rule42Priority(collateral)) {
            problems.add("COLLAT_42");
        }
        if (rule43FeeAmount(collateral)) {
            problems.add("COLLAT_43");
        }
        if (rule44Attempts(collateral)) {
            problems.add("COLLAT_44");
        }
        if (rule45Score(collateral)) {
            problems.add("COLLAT_45");
        }
        if (rule46Amount(collateral)) {
            problems.add("COLLAT_46");
        }
        if (rule47Term(collateral)) {
            problems.add("COLLAT_47");
        }
        if (rule48LimitAmount(collateral)) {
            problems.add("COLLAT_48");
        }
        if (rule49RatePercent(collateral)) {
            problems.add("COLLAT_49");
        }
        if (rule50Priority(collateral)) {
            problems.add("COLLAT_50");
        }
        if (rule51FeeAmount(collateral)) {
            problems.add("COLLAT_51");
        }
        if (rule52Attempts(collateral)) {
            problems.add("COLLAT_52");
        }
        if (rule53Score(collateral)) {
            problems.add("COLLAT_53");
        }
        if (rule54Amount(collateral)) {
            problems.add("COLLAT_54");
        }
        if (rule55Term(collateral)) {
            problems.add("COLLAT_55");
        }
        if (rule56LimitAmount(collateral)) {
            problems.add("COLLAT_56");
        }
        if (rule57RatePercent(collateral)) {
            problems.add("COLLAT_57");
        }
        if (rule58Priority(collateral)) {
            problems.add("COLLAT_58");
        }
        if (rule59FeeAmount(collateral)) {
            problems.add("COLLAT_59");
        }
        if (rule60Attempts(collateral)) {
            problems.add("COLLAT_60");
        }
        if (rule61Score(collateral)) {
            problems.add("COLLAT_61");
        }
        if (rule62Amount(collateral)) {
            problems.add("COLLAT_62");
        }
        if (rule63Term(collateral)) {
            problems.add("COLLAT_63");
        }
        if (rule64LimitAmount(collateral)) {
            problems.add("COLLAT_64");
        }
        if (rule65RatePercent(collateral)) {
            problems.add("COLLAT_65");
        }
        if (rule66Priority(collateral)) {
            problems.add("COLLAT_66");
        }
        if (rule67FeeAmount(collateral)) {
            problems.add("COLLAT_67");
        }
        if (rule68Attempts(collateral)) {
            problems.add("COLLAT_68");
        }
        if (rule69Score(collateral)) {
            problems.add("COLLAT_69");
        }
        if (rule70Amount(collateral)) {
            problems.add("COLLAT_70");
        }
        if (rule71Term(collateral)) {
            problems.add("COLLAT_71");
        }
        if (rule72LimitAmount(collateral)) {
            problems.add("COLLAT_72");
        }
        if (rule73RatePercent(collateral)) {
            problems.add("COLLAT_73");
        }
        if (rule74Priority(collateral)) {
            problems.add("COLLAT_74");
        }
        if (rule75FeeAmount(collateral)) {
            problems.add("COLLAT_75");
        }
        if (rule76Attempts(collateral)) {
            problems.add("COLLAT_76");
        }
        if (rule77Score(collateral)) {
            problems.add("COLLAT_77");
        }
        if (rule78Amount(collateral)) {
            problems.add("COLLAT_78");
        }
        if (rule79Term(collateral)) {
            problems.add("COLLAT_79");
        }
        if (rule80LimitAmount(collateral)) {
            problems.add("COLLAT_80");
        }
        if (rule81RatePercent(collateral)) {
            problems.add("COLLAT_81");
        }
        if (rule82Priority(collateral)) {
            problems.add("COLLAT_82");
        }
        if (rule83FeeAmount(collateral)) {
            problems.add("COLLAT_83");
        }
        if (rule84Attempts(collateral)) {
            problems.add("COLLAT_84");
        }
        if (rule85Score(collateral)) {
            problems.add("COLLAT_85");
        }
        if (rule86Amount(collateral)) {
            problems.add("COLLAT_86");
        }
        if (rule87Term(collateral)) {
            problems.add("COLLAT_87");
        }
        if (rule88LimitAmount(collateral)) {
            problems.add("COLLAT_88");
        }
        if (rule89RatePercent(collateral)) {
            problems.add("COLLAT_89");
        }
        if (rule90Priority(collateral)) {
            problems.add("COLLAT_90");
        }
        if (rule91FeeAmount(collateral)) {
            problems.add("COLLAT_91");
        }
        if (rule92Attempts(collateral)) {
            problems.add("COLLAT_92");
        }
        if (rule93Score(collateral)) {
            problems.add("COLLAT_93");
        }
        if (rule94Amount(collateral)) {
            problems.add("COLLAT_94");
        }
        if (rule95Term(collateral)) {
            problems.add("COLLAT_95");
        }
        if (rule96LimitAmount(collateral)) {
            problems.add("COLLAT_96");
        }
        if (rule97RatePercent(collateral)) {
            problems.add("COLLAT_97");
        }
        return problems;
    }

    /** COLLAT_01: ratePercent >= 7.65. */
    boolean rule1RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("7.65")) >= 0;
    }

    /** COLLAT_02: priority > 35. */
    boolean rule2Priority(Collateral collateral) {
        return collateral.getPriority() > 35;
    }

    /** COLLAT_03: feeAmount < 5000. */
    boolean rule3FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_04: attempts < 22. */
    boolean rule4Attempts(Collateral collateral) {
        return collateral.getAttempts() < 22;
    }

    /** COLLAT_05: score >= 3. */
    boolean rule5Score(Collateral collateral) {
        return collateral.getScore() >= 3;
    }

    /** COLLAT_06: amount >= 10000. */
    boolean rule6Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_07: term > 12. */
    boolean rule7Term(Collateral collateral) {
        return collateral.getTerm() > 12;
    }

    /** COLLAT_08: limitAmount < 1000. */
    boolean rule8LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COLLAT_09: ratePercent < 6.22. */
    boolean rule9RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("6.22")) < 0;
    }

    /** COLLAT_10: priority >= 17. */
    boolean rule10Priority(Collateral collateral) {
        return collateral.getPriority() >= 17;
    }

    /** COLLAT_11: feeAmount < 10000. */
    boolean rule11FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_12: attempts >= 5. */
    boolean rule12Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 5;
    }

    /** COLLAT_13: score > 23. */
    boolean rule13Score(Collateral collateral) {
        return collateral.getScore() > 23;
    }

    /** COLLAT_14: amount >= 10000. */
    boolean rule14Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_15: term < 20. */
    boolean rule15Term(Collateral collateral) {
        return collateral.getTerm() < 20;
    }

    /** COLLAT_16: limitAmount > 25000. */
    boolean rule16LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COLLAT_17: ratePercent < 19.63. */
    boolean rule17RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("19.63")) < 0;
    }

    /** COLLAT_18: priority < 23. */
    boolean rule18Priority(Collateral collateral) {
        return collateral.getPriority() < 23;
    }

    /** COLLAT_19: feeAmount >= 500. */
    boolean rule19FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COLLAT_20: attempts >= 24. */
    boolean rule20Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 24;
    }

    /** COLLAT_21: score > 39. */
    boolean rule21Score(Collateral collateral) {
        return collateral.getScore() > 39;
    }

    /** COLLAT_22: amount > 1000. */
    boolean rule22Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COLLAT_23: term >= 29. */
    boolean rule23Term(Collateral collateral) {
        return collateral.getTerm() >= 29;
    }

    /** COLLAT_24: limitAmount > 500. */
    boolean rule24LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COLLAT_25: ratePercent > 16.56. */
    boolean rule25RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("16.56")) > 0;
    }

    /** COLLAT_26: priority > 22. */
    boolean rule26Priority(Collateral collateral) {
        return collateral.getPriority() > 22;
    }

    /** COLLAT_27: feeAmount >= 1000. */
    boolean rule27FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_28: attempts < 38. */
    boolean rule28Attempts(Collateral collateral) {
        return collateral.getAttempts() < 38;
    }

    /** COLLAT_29: score > 32. */
    boolean rule29Score(Collateral collateral) {
        return collateral.getScore() > 32;
    }

    /** COLLAT_30: amount >= 2500. */
    boolean rule30Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_31: term < 4. */
    boolean rule31Term(Collateral collateral) {
        return collateral.getTerm() < 4;
    }

    /** COLLAT_32: limitAmount >= 25000. */
    boolean rule32LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_33: ratePercent < 12.57. */
    boolean rule33RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("12.57")) < 0;
    }

    /** COLLAT_34: priority >= 33. */
    boolean rule34Priority(Collateral collateral) {
        return collateral.getPriority() >= 33;
    }

    /** COLLAT_35: feeAmount > 10000. */
    boolean rule35FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_36: attempts >= 17. */
    boolean rule36Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 17;
    }

    /** COLLAT_37: score >= 32. */
    boolean rule37Score(Collateral collateral) {
        return collateral.getScore() >= 32;
    }

    /** COLLAT_38: amount >= 10000. */
    boolean rule38Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_39: term > 28. */
    boolean rule39Term(Collateral collateral) {
        return collateral.getTerm() > 28;
    }

    /** COLLAT_40: limitAmount > 250. */
    boolean rule40LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COLLAT_41: ratePercent < 4.39. */
    boolean rule41RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("4.39")) < 0;
    }

    /** COLLAT_42: priority > 8. */
    boolean rule42Priority(Collateral collateral) {
        return collateral.getPriority() > 8;
    }

    /** COLLAT_43: feeAmount > 5000. */
    boolean rule43FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_44: attempts > 19. */
    boolean rule44Attempts(Collateral collateral) {
        return collateral.getAttempts() > 19;
    }

    /** COLLAT_45: score >= 3. */
    boolean rule45Score(Collateral collateral) {
        return collateral.getScore() >= 3;
    }

    /** COLLAT_46: amount < 10000. */
    boolean rule46Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_47: term < 25. */
    boolean rule47Term(Collateral collateral) {
        return collateral.getTerm() < 25;
    }

    /** COLLAT_48: limitAmount >= 500. */
    boolean rule48LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COLLAT_49: ratePercent >= 7.04. */
    boolean rule49RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("7.04")) >= 0;
    }

    /** COLLAT_50: priority > 24. */
    boolean rule50Priority(Collateral collateral) {
        return collateral.getPriority() > 24;
    }

    /** COLLAT_51: feeAmount > 1000. */
    boolean rule51FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COLLAT_52: attempts > 11. */
    boolean rule52Attempts(Collateral collateral) {
        return collateral.getAttempts() > 11;
    }

    /** COLLAT_53: score > 26. */
    boolean rule53Score(Collateral collateral) {
        return collateral.getScore() > 26;
    }

    /** COLLAT_54: amount >= 5000. */
    boolean rule54Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_55: term >= 38. */
    boolean rule55Term(Collateral collateral) {
        return collateral.getTerm() >= 38;
    }

    /** COLLAT_56: limitAmount > 5000. */
    boolean rule56LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_57: ratePercent < 4.56. */
    boolean rule57RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("4.56")) < 0;
    }

    /** COLLAT_58: priority > 32. */
    boolean rule58Priority(Collateral collateral) {
        return collateral.getPriority() > 32;
    }

    /** COLLAT_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_60: attempts >= 13. */
    boolean rule60Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 13;
    }

    /** COLLAT_61: score > 32. */
    boolean rule61Score(Collateral collateral) {
        return collateral.getScore() > 32;
    }

    /** COLLAT_62: amount >= 25000. */
    boolean rule62Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_63: term < 33. */
    boolean rule63Term(Collateral collateral) {
        return collateral.getTerm() < 33;
    }

    /** COLLAT_64: limitAmount < 1000. */
    boolean rule64LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COLLAT_65: ratePercent >= 23.19. */
    boolean rule65RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("23.19")) >= 0;
    }

    /** COLLAT_66: priority >= 30. */
    boolean rule66Priority(Collateral collateral) {
        return collateral.getPriority() >= 30;
    }

    /** COLLAT_67: feeAmount > 2500. */
    boolean rule67FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_68: attempts < 21. */
    boolean rule68Attempts(Collateral collateral) {
        return collateral.getAttempts() < 21;
    }

    /** COLLAT_69: score < 38. */
    boolean rule69Score(Collateral collateral) {
        return collateral.getScore() < 38;
    }

    /** COLLAT_70: amount >= 250. */
    boolean rule70Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_71: term >= 14. */
    boolean rule71Term(Collateral collateral) {
        return collateral.getTerm() >= 14;
    }

    /** COLLAT_72: limitAmount < 25000. */
    boolean rule72LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COLLAT_73: ratePercent >= 9.03. */
    boolean rule73RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("9.03")) >= 0;
    }

    /** COLLAT_74: priority < 6. */
    boolean rule74Priority(Collateral collateral) {
        return collateral.getPriority() < 6;
    }

    /** COLLAT_75: feeAmount > 500. */
    boolean rule75FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COLLAT_76: attempts < 38. */
    boolean rule76Attempts(Collateral collateral) {
        return collateral.getAttempts() < 38;
    }

    /** COLLAT_77: score < 16. */
    boolean rule77Score(Collateral collateral) {
        return collateral.getScore() < 16;
    }

    /** COLLAT_78: amount >= 2500. */
    boolean rule78Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_79: term >= 28. */
    boolean rule79Term(Collateral collateral) {
        return collateral.getTerm() >= 28;
    }

    /** COLLAT_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_81: ratePercent > 8.21. */
    boolean rule81RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("8.21")) > 0;
    }

    /** COLLAT_82: priority < 32. */
    boolean rule82Priority(Collateral collateral) {
        return collateral.getPriority() < 32;
    }

    /** COLLAT_83: feeAmount > 10000. */
    boolean rule83FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_84: attempts > 27. */
    boolean rule84Attempts(Collateral collateral) {
        return collateral.getAttempts() > 27;
    }

    /** COLLAT_85: score >= 4. */
    boolean rule85Score(Collateral collateral) {
        return collateral.getScore() >= 4;
    }

    /** COLLAT_86: amount >= 5000. */
    boolean rule86Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_87: term > 6. */
    boolean rule87Term(Collateral collateral) {
        return collateral.getTerm() > 6;
    }

    /** COLLAT_88: limitAmount < 5000. */
    boolean rule88LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_89: ratePercent >= 10.84. */
    boolean rule89RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("10.84")) >= 0;
    }

    /** COLLAT_90: priority > 38. */
    boolean rule90Priority(Collateral collateral) {
        return collateral.getPriority() > 38;
    }

    /** COLLAT_91: feeAmount >= 25000. */
    boolean rule91FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_92: attempts > 30. */
    boolean rule92Attempts(Collateral collateral) {
        return collateral.getAttempts() > 30;
    }

    /** COLLAT_93: score > 15. */
    boolean rule93Score(Collateral collateral) {
        return collateral.getScore() > 15;
    }

    /** COLLAT_94: amount > 250. */
    boolean rule94Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COLLAT_95: term < 6. */
    boolean rule95Term(Collateral collateral) {
        return collateral.getTerm() < 6;
    }

    /** COLLAT_96: limitAmount > 5000. */
    boolean rule96LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_97: ratePercent > 1.46. */
    boolean rule97RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("1.46")) > 0;
    }
}
