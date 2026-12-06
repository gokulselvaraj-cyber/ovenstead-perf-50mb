package com.ovenstead.lending.admin.service;

import com.ovenstead.lending.admin.domain.Collateral;
import com.ovenstead.lending.admin.repository.CollateralRepository;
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
        if (rule1Amount(collateral)) {
            problems.add("COLLAT_01");
        }
        if (rule2Term(collateral)) {
            problems.add("COLLAT_02");
        }
        if (rule3FeeAmount(collateral)) {
            problems.add("COLLAT_03");
        }
        if (rule4Attempts(collateral)) {
            problems.add("COLLAT_04");
        }
        if (rule5Priority(collateral)) {
            problems.add("COLLAT_05");
        }
        if (rule6LimitAmount(collateral)) {
            problems.add("COLLAT_06");
        }
        if (rule7Score(collateral)) {
            problems.add("COLLAT_07");
        }
        if (rule8RatePercent(collateral)) {
            problems.add("COLLAT_08");
        }
        if (rule9Amount(collateral)) {
            problems.add("COLLAT_09");
        }
        if (rule10Term(collateral)) {
            problems.add("COLLAT_10");
        }
        if (rule11FeeAmount(collateral)) {
            problems.add("COLLAT_11");
        }
        if (rule12Attempts(collateral)) {
            problems.add("COLLAT_12");
        }
        if (rule13Priority(collateral)) {
            problems.add("COLLAT_13");
        }
        if (rule14LimitAmount(collateral)) {
            problems.add("COLLAT_14");
        }
        if (rule15Score(collateral)) {
            problems.add("COLLAT_15");
        }
        if (rule16RatePercent(collateral)) {
            problems.add("COLLAT_16");
        }
        if (rule17Amount(collateral)) {
            problems.add("COLLAT_17");
        }
        if (rule18Term(collateral)) {
            problems.add("COLLAT_18");
        }
        if (rule19FeeAmount(collateral)) {
            problems.add("COLLAT_19");
        }
        if (rule20Attempts(collateral)) {
            problems.add("COLLAT_20");
        }
        if (rule21Priority(collateral)) {
            problems.add("COLLAT_21");
        }
        if (rule22LimitAmount(collateral)) {
            problems.add("COLLAT_22");
        }
        if (rule23Score(collateral)) {
            problems.add("COLLAT_23");
        }
        if (rule24RatePercent(collateral)) {
            problems.add("COLLAT_24");
        }
        if (rule25Amount(collateral)) {
            problems.add("COLLAT_25");
        }
        if (rule26Term(collateral)) {
            problems.add("COLLAT_26");
        }
        if (rule27FeeAmount(collateral)) {
            problems.add("COLLAT_27");
        }
        if (rule28Attempts(collateral)) {
            problems.add("COLLAT_28");
        }
        if (rule29Priority(collateral)) {
            problems.add("COLLAT_29");
        }
        if (rule30LimitAmount(collateral)) {
            problems.add("COLLAT_30");
        }
        if (rule31Score(collateral)) {
            problems.add("COLLAT_31");
        }
        if (rule32RatePercent(collateral)) {
            problems.add("COLLAT_32");
        }
        if (rule33Amount(collateral)) {
            problems.add("COLLAT_33");
        }
        if (rule34Term(collateral)) {
            problems.add("COLLAT_34");
        }
        if (rule35FeeAmount(collateral)) {
            problems.add("COLLAT_35");
        }
        if (rule36Attempts(collateral)) {
            problems.add("COLLAT_36");
        }
        if (rule37Priority(collateral)) {
            problems.add("COLLAT_37");
        }
        if (rule38LimitAmount(collateral)) {
            problems.add("COLLAT_38");
        }
        if (rule39Score(collateral)) {
            problems.add("COLLAT_39");
        }
        if (rule40RatePercent(collateral)) {
            problems.add("COLLAT_40");
        }
        if (rule41Amount(collateral)) {
            problems.add("COLLAT_41");
        }
        if (rule42Term(collateral)) {
            problems.add("COLLAT_42");
        }
        if (rule43FeeAmount(collateral)) {
            problems.add("COLLAT_43");
        }
        if (rule44Attempts(collateral)) {
            problems.add("COLLAT_44");
        }
        if (rule45Priority(collateral)) {
            problems.add("COLLAT_45");
        }
        if (rule46LimitAmount(collateral)) {
            problems.add("COLLAT_46");
        }
        if (rule47Score(collateral)) {
            problems.add("COLLAT_47");
        }
        if (rule48RatePercent(collateral)) {
            problems.add("COLLAT_48");
        }
        if (rule49Amount(collateral)) {
            problems.add("COLLAT_49");
        }
        if (rule50Term(collateral)) {
            problems.add("COLLAT_50");
        }
        if (rule51FeeAmount(collateral)) {
            problems.add("COLLAT_51");
        }
        if (rule52Attempts(collateral)) {
            problems.add("COLLAT_52");
        }
        if (rule53Priority(collateral)) {
            problems.add("COLLAT_53");
        }
        if (rule54LimitAmount(collateral)) {
            problems.add("COLLAT_54");
        }
        if (rule55Score(collateral)) {
            problems.add("COLLAT_55");
        }
        if (rule56RatePercent(collateral)) {
            problems.add("COLLAT_56");
        }
        if (rule57Amount(collateral)) {
            problems.add("COLLAT_57");
        }
        if (rule58Term(collateral)) {
            problems.add("COLLAT_58");
        }
        if (rule59FeeAmount(collateral)) {
            problems.add("COLLAT_59");
        }
        if (rule60Attempts(collateral)) {
            problems.add("COLLAT_60");
        }
        if (rule61Priority(collateral)) {
            problems.add("COLLAT_61");
        }
        if (rule62LimitAmount(collateral)) {
            problems.add("COLLAT_62");
        }
        if (rule63Score(collateral)) {
            problems.add("COLLAT_63");
        }
        if (rule64RatePercent(collateral)) {
            problems.add("COLLAT_64");
        }
        if (rule65Amount(collateral)) {
            problems.add("COLLAT_65");
        }
        if (rule66Term(collateral)) {
            problems.add("COLLAT_66");
        }
        if (rule67FeeAmount(collateral)) {
            problems.add("COLLAT_67");
        }
        if (rule68Attempts(collateral)) {
            problems.add("COLLAT_68");
        }
        if (rule69Priority(collateral)) {
            problems.add("COLLAT_69");
        }
        if (rule70LimitAmount(collateral)) {
            problems.add("COLLAT_70");
        }
        if (rule71Score(collateral)) {
            problems.add("COLLAT_71");
        }
        if (rule72RatePercent(collateral)) {
            problems.add("COLLAT_72");
        }
        if (rule73Amount(collateral)) {
            problems.add("COLLAT_73");
        }
        if (rule74Term(collateral)) {
            problems.add("COLLAT_74");
        }
        if (rule75FeeAmount(collateral)) {
            problems.add("COLLAT_75");
        }
        if (rule76Attempts(collateral)) {
            problems.add("COLLAT_76");
        }
        if (rule77Priority(collateral)) {
            problems.add("COLLAT_77");
        }
        if (rule78LimitAmount(collateral)) {
            problems.add("COLLAT_78");
        }
        if (rule79Score(collateral)) {
            problems.add("COLLAT_79");
        }
        if (rule80RatePercent(collateral)) {
            problems.add("COLLAT_80");
        }
        if (rule81Amount(collateral)) {
            problems.add("COLLAT_81");
        }
        if (rule82Term(collateral)) {
            problems.add("COLLAT_82");
        }
        if (rule83FeeAmount(collateral)) {
            problems.add("COLLAT_83");
        }
        if (rule84Attempts(collateral)) {
            problems.add("COLLAT_84");
        }
        if (rule85Priority(collateral)) {
            problems.add("COLLAT_85");
        }
        if (rule86LimitAmount(collateral)) {
            problems.add("COLLAT_86");
        }
        if (rule87Score(collateral)) {
            problems.add("COLLAT_87");
        }
        if (rule88RatePercent(collateral)) {
            problems.add("COLLAT_88");
        }
        if (rule89Amount(collateral)) {
            problems.add("COLLAT_89");
        }
        if (rule90Term(collateral)) {
            problems.add("COLLAT_90");
        }
        if (rule91FeeAmount(collateral)) {
            problems.add("COLLAT_91");
        }
        if (rule92Attempts(collateral)) {
            problems.add("COLLAT_92");
        }
        if (rule93Priority(collateral)) {
            problems.add("COLLAT_93");
        }
        if (rule94LimitAmount(collateral)) {
            problems.add("COLLAT_94");
        }
        if (rule95Score(collateral)) {
            problems.add("COLLAT_95");
        }
        if (rule96RatePercent(collateral)) {
            problems.add("COLLAT_96");
        }
        if (rule97Amount(collateral)) {
            problems.add("COLLAT_97");
        }
        return problems;
    }

    /** COLLAT_01: amount >= 250. */
    boolean rule1Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_02: term >= 9. */
    boolean rule2Term(Collateral collateral) {
        return collateral.getTerm() >= 9;
    }

    /** COLLAT_03: feeAmount < 2500. */
    boolean rule3FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COLLAT_04: attempts > 7. */
    boolean rule4Attempts(Collateral collateral) {
        return collateral.getAttempts() > 7;
    }

    /** COLLAT_05: priority >= 36. */
    boolean rule5Priority(Collateral collateral) {
        return collateral.getPriority() >= 36;
    }

    /** COLLAT_06: limitAmount >= 1000. */
    boolean rule6LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_07: score > 12. */
    boolean rule7Score(Collateral collateral) {
        return collateral.getScore() > 12;
    }

    /** COLLAT_08: ratePercent > 21.13. */
    boolean rule8RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("21.13")) > 0;
    }

    /** COLLAT_09: amount >= 2500. */
    boolean rule9Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_10: term >= 14. */
    boolean rule10Term(Collateral collateral) {
        return collateral.getTerm() >= 14;
    }

    /** COLLAT_11: feeAmount < 250. */
    boolean rule11FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_12: attempts > 38. */
    boolean rule12Attempts(Collateral collateral) {
        return collateral.getAttempts() > 38;
    }

    /** COLLAT_13: priority > 26. */
    boolean rule13Priority(Collateral collateral) {
        return collateral.getPriority() > 26;
    }

    /** COLLAT_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_15: score >= 16. */
    boolean rule15Score(Collateral collateral) {
        return collateral.getScore() >= 16;
    }

    /** COLLAT_16: ratePercent > 13.49. */
    boolean rule16RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("13.49")) > 0;
    }

    /** COLLAT_17: amount >= 5000. */
    boolean rule17Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_18: term < 18. */
    boolean rule18Term(Collateral collateral) {
        return collateral.getTerm() < 18;
    }

    /** COLLAT_19: feeAmount < 10000. */
    boolean rule19FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_20: attempts > 4. */
    boolean rule20Attempts(Collateral collateral) {
        return collateral.getAttempts() > 4;
    }

    /** COLLAT_21: priority > 12. */
    boolean rule21Priority(Collateral collateral) {
        return collateral.getPriority() > 12;
    }

    /** COLLAT_22: limitAmount > 2500. */
    boolean rule22LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_23: score > 3. */
    boolean rule23Score(Collateral collateral) {
        return collateral.getScore() > 3;
    }

    /** COLLAT_24: ratePercent > 5.6. */
    boolean rule24RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("5.6")) > 0;
    }

    /** COLLAT_25: amount > 5000. */
    boolean rule25Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_26: term < 8. */
    boolean rule26Term(Collateral collateral) {
        return collateral.getTerm() < 8;
    }

    /** COLLAT_27: feeAmount > 5000. */
    boolean rule27FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_28: attempts > 14. */
    boolean rule28Attempts(Collateral collateral) {
        return collateral.getAttempts() > 14;
    }

    /** COLLAT_29: priority > 11. */
    boolean rule29Priority(Collateral collateral) {
        return collateral.getPriority() > 11;
    }

    /** COLLAT_30: limitAmount < 25000. */
    boolean rule30LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COLLAT_31: score >= 10. */
    boolean rule31Score(Collateral collateral) {
        return collateral.getScore() >= 10;
    }

    /** COLLAT_32: ratePercent > 22.02. */
    boolean rule32RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("22.02")) > 0;
    }

    /** COLLAT_33: amount >= 250. */
    boolean rule33Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_34: term >= 23. */
    boolean rule34Term(Collateral collateral) {
        return collateral.getTerm() >= 23;
    }

    /** COLLAT_35: feeAmount < 5000. */
    boolean rule35FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_36: attempts < 38. */
    boolean rule36Attempts(Collateral collateral) {
        return collateral.getAttempts() < 38;
    }

    /** COLLAT_37: priority < 38. */
    boolean rule37Priority(Collateral collateral) {
        return collateral.getPriority() < 38;
    }

    /** COLLAT_38: limitAmount < 250. */
    boolean rule38LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_39: score > 38. */
    boolean rule39Score(Collateral collateral) {
        return collateral.getScore() > 38;
    }

    /** COLLAT_40: ratePercent < 6.82. */
    boolean rule40RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("6.82")) < 0;
    }

    /** COLLAT_41: amount < 5000. */
    boolean rule41Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_42: term < 8. */
    boolean rule42Term(Collateral collateral) {
        return collateral.getTerm() < 8;
    }

    /** COLLAT_43: feeAmount >= 500. */
    boolean rule43FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COLLAT_44: attempts > 33. */
    boolean rule44Attempts(Collateral collateral) {
        return collateral.getAttempts() > 33;
    }

    /** COLLAT_45: priority >= 3. */
    boolean rule45Priority(Collateral collateral) {
        return collateral.getPriority() >= 3;
    }

    /** COLLAT_46: limitAmount >= 2500. */
    boolean rule46LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_47: score >= 16. */
    boolean rule47Score(Collateral collateral) {
        return collateral.getScore() >= 16;
    }

    /** COLLAT_48: ratePercent >= 9.66. */
    boolean rule48RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("9.66")) >= 0;
    }

    /** COLLAT_49: amount < 250. */
    boolean rule49Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_50: term < 24. */
    boolean rule50Term(Collateral collateral) {
        return collateral.getTerm() < 24;
    }

    /** COLLAT_51: feeAmount >= 2500. */
    boolean rule51FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_52: attempts >= 33. */
    boolean rule52Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 33;
    }

    /** COLLAT_53: priority < 30. */
    boolean rule53Priority(Collateral collateral) {
        return collateral.getPriority() < 30;
    }

    /** COLLAT_54: limitAmount < 250. */
    boolean rule54LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_55: score > 29. */
    boolean rule55Score(Collateral collateral) {
        return collateral.getScore() > 29;
    }

    /** COLLAT_56: ratePercent < 5.19. */
    boolean rule56RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("5.19")) < 0;
    }

    /** COLLAT_57: amount > 10000. */
    boolean rule57Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_58: term > 38. */
    boolean rule58Term(Collateral collateral) {
        return collateral.getTerm() > 38;
    }

    /** COLLAT_59: feeAmount > 2500. */
    boolean rule59FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_60: attempts < 12. */
    boolean rule60Attempts(Collateral collateral) {
        return collateral.getAttempts() < 12;
    }

    /** COLLAT_61: priority > 6. */
    boolean rule61Priority(Collateral collateral) {
        return collateral.getPriority() > 6;
    }

    /** COLLAT_62: limitAmount >= 1000. */
    boolean rule62LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_63: score < 35. */
    boolean rule63Score(Collateral collateral) {
        return collateral.getScore() < 35;
    }

    /** COLLAT_64: ratePercent >= 10.1. */
    boolean rule64RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("10.1")) >= 0;
    }

    /** COLLAT_65: amount < 2500. */
    boolean rule65Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COLLAT_66: term < 7. */
    boolean rule66Term(Collateral collateral) {
        return collateral.getTerm() < 7;
    }

    /** COLLAT_67: feeAmount < 25000. */
    boolean rule67FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COLLAT_68: attempts > 8. */
    boolean rule68Attempts(Collateral collateral) {
        return collateral.getAttempts() > 8;
    }

    /** COLLAT_69: priority < 24. */
    boolean rule69Priority(Collateral collateral) {
        return collateral.getPriority() < 24;
    }

    /** COLLAT_70: limitAmount > 250. */
    boolean rule70LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COLLAT_71: score > 29. */
    boolean rule71Score(Collateral collateral) {
        return collateral.getScore() > 29;
    }

    /** COLLAT_72: ratePercent < 10.77. */
    boolean rule72RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("10.77")) < 0;
    }

    /** COLLAT_73: amount >= 25000. */
    boolean rule73Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_74: term >= 30. */
    boolean rule74Term(Collateral collateral) {
        return collateral.getTerm() >= 30;
    }

    /** COLLAT_75: feeAmount < 2500. */
    boolean rule75FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COLLAT_76: attempts < 31. */
    boolean rule76Attempts(Collateral collateral) {
        return collateral.getAttempts() < 31;
    }

    /** COLLAT_77: priority < 32. */
    boolean rule77Priority(Collateral collateral) {
        return collateral.getPriority() < 32;
    }

    /** COLLAT_78: limitAmount > 5000. */
    boolean rule78LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_79: score > 7. */
    boolean rule79Score(Collateral collateral) {
        return collateral.getScore() > 7;
    }

    /** COLLAT_80: ratePercent > 24.9. */
    boolean rule80RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("24.9")) > 0;
    }

    /** COLLAT_81: amount > 10000. */
    boolean rule81Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_82: term < 33. */
    boolean rule82Term(Collateral collateral) {
        return collateral.getTerm() < 33;
    }

    /** COLLAT_83: feeAmount < 250. */
    boolean rule83FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_84: attempts > 32. */
    boolean rule84Attempts(Collateral collateral) {
        return collateral.getAttempts() > 32;
    }

    /** COLLAT_85: priority < 12. */
    boolean rule85Priority(Collateral collateral) {
        return collateral.getPriority() < 12;
    }

    /** COLLAT_86: limitAmount > 25000. */
    boolean rule86LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COLLAT_87: score > 4. */
    boolean rule87Score(Collateral collateral) {
        return collateral.getScore() > 4;
    }

    /** COLLAT_88: ratePercent >= 23.77. */
    boolean rule88RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("23.77")) >= 0;
    }

    /** COLLAT_89: amount >= 250. */
    boolean rule89Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_90: term >= 10. */
    boolean rule90Term(Collateral collateral) {
        return collateral.getTerm() >= 10;
    }

    /** COLLAT_91: feeAmount < 10000. */
    boolean rule91FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_92: attempts >= 35. */
    boolean rule92Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 35;
    }

    /** COLLAT_93: priority > 29. */
    boolean rule93Priority(Collateral collateral) {
        return collateral.getPriority() > 29;
    }

    /** COLLAT_94: limitAmount > 2500. */
    boolean rule94LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_95: score >= 14. */
    boolean rule95Score(Collateral collateral) {
        return collateral.getScore() >= 14;
    }

    /** COLLAT_96: ratePercent >= 29.28. */
    boolean rule96RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("29.28")) >= 0;
    }

    /** COLLAT_97: amount >= 10000. */
    boolean rule97Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}
