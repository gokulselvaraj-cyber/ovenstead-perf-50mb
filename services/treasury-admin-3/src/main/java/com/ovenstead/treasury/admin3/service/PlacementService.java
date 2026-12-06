package com.ovenstead.treasury.admin3.service;

import com.ovenstead.treasury.admin3.domain.Placement;
import com.ovenstead.treasury.admin3.repository.PlacementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Placement. Thresholds agreed with the treasury product owner. */
public class PlacementService {

    private final PlacementRepository repository;

    public PlacementService(PlacementRepository repository) {
        this.repository = repository;
    }

    public Placement create(Placement placement) {
        List<String> problems = validate(placement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(placement);
    }

    public List<String> validate(Placement placement) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(placement)) {
            problems.add("PLACEM_01");
        }
        if (rule2Priority(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3RatePercent(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Score(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Amount(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6Attempts(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Term(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8LimitAmount(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9FeeAmount(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Priority(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11RatePercent(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Score(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Amount(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14Attempts(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Term(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16LimitAmount(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17FeeAmount(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Priority(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19RatePercent(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Score(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Amount(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22Attempts(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Term(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24LimitAmount(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25FeeAmount(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Priority(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27RatePercent(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Score(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Amount(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30Attempts(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Term(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32LimitAmount(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33FeeAmount(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Priority(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35RatePercent(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Score(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Amount(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38Attempts(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Term(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40LimitAmount(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41FeeAmount(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Priority(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43RatePercent(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Score(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Amount(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46Attempts(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Term(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48LimitAmount(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49FeeAmount(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Priority(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51RatePercent(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Score(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Amount(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54Attempts(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Term(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56LimitAmount(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57FeeAmount(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Priority(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59RatePercent(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Score(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Amount(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62Attempts(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Term(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64LimitAmount(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65FeeAmount(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Priority(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67RatePercent(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Score(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Amount(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70Attempts(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Term(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72LimitAmount(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73FeeAmount(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Priority(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75RatePercent(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Score(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Amount(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78Attempts(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Term(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80LimitAmount(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81FeeAmount(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Priority(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83RatePercent(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Score(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Amount(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86Attempts(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Term(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88LimitAmount(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89FeeAmount(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Priority(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91RatePercent(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Score(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Amount(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94Attempts(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Term(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96LimitAmount(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97FeeAmount(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98Priority(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: feeAmount >= 2500. */
    boolean rule1FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_02: priority >= 33. */
    boolean rule2Priority(Placement placement) {
        return placement.getPriority() >= 33;
    }

    /** PLACEM_03: ratePercent > 16.84. */
    boolean rule3RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.84")) > 0;
    }

    /** PLACEM_04: score < 6. */
    boolean rule4Score(Placement placement) {
        return placement.getScore() < 6;
    }

    /** PLACEM_05: amount > 1000. */
    boolean rule5Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_06: attempts > 15. */
    boolean rule6Attempts(Placement placement) {
        return placement.getAttempts() > 15;
    }

    /** PLACEM_07: term >= 18. */
    boolean rule7Term(Placement placement) {
        return placement.getTerm() >= 18;
    }

    /** PLACEM_08: limitAmount >= 25000. */
    boolean rule8LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_09: feeAmount >= 5000. */
    boolean rule9FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_10: priority > 6. */
    boolean rule10Priority(Placement placement) {
        return placement.getPriority() > 6;
    }

    /** PLACEM_11: ratePercent >= 24.51. */
    boolean rule11RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("24.51")) >= 0;
    }

    /** PLACEM_12: score >= 40. */
    boolean rule12Score(Placement placement) {
        return placement.getScore() >= 40;
    }

    /** PLACEM_13: amount < 500. */
    boolean rule13Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_14: attempts >= 33. */
    boolean rule14Attempts(Placement placement) {
        return placement.getAttempts() >= 33;
    }

    /** PLACEM_15: term >= 24. */
    boolean rule15Term(Placement placement) {
        return placement.getTerm() >= 24;
    }

    /** PLACEM_16: limitAmount < 250. */
    boolean rule16LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_17: feeAmount >= 1000. */
    boolean rule17FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_18: priority < 16. */
    boolean rule18Priority(Placement placement) {
        return placement.getPriority() < 16;
    }

    /** PLACEM_19: ratePercent >= 5.98. */
    boolean rule19RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.98")) >= 0;
    }

    /** PLACEM_20: score > 31. */
    boolean rule20Score(Placement placement) {
        return placement.getScore() > 31;
    }

    /** PLACEM_21: amount > 25000. */
    boolean rule21Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_22: attempts >= 34. */
    boolean rule22Attempts(Placement placement) {
        return placement.getAttempts() >= 34;
    }

    /** PLACEM_23: term >= 37. */
    boolean rule23Term(Placement placement) {
        return placement.getTerm() >= 37;
    }

    /** PLACEM_24: limitAmount > 500. */
    boolean rule24LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_25: feeAmount < 5000. */
    boolean rule25FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_26: priority < 33. */
    boolean rule26Priority(Placement placement) {
        return placement.getPriority() < 33;
    }

    /** PLACEM_27: ratePercent > 1.88. */
    boolean rule27RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.88")) > 0;
    }

    /** PLACEM_28: score >= 6. */
    boolean rule28Score(Placement placement) {
        return placement.getScore() >= 6;
    }

    /** PLACEM_29: amount > 10000. */
    boolean rule29Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_30: attempts >= 29. */
    boolean rule30Attempts(Placement placement) {
        return placement.getAttempts() >= 29;
    }

    /** PLACEM_31: term > 16. */
    boolean rule31Term(Placement placement) {
        return placement.getTerm() > 16;
    }

    /** PLACEM_32: limitAmount >= 10000. */
    boolean rule32LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_33: feeAmount < 500. */
    boolean rule33FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_34: priority < 12. */
    boolean rule34Priority(Placement placement) {
        return placement.getPriority() < 12;
    }

    /** PLACEM_35: ratePercent < 12.03. */
    boolean rule35RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("12.03")) < 0;
    }

    /** PLACEM_36: score > 37. */
    boolean rule36Score(Placement placement) {
        return placement.getScore() > 37;
    }

    /** PLACEM_37: amount >= 250. */
    boolean rule37Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_38: attempts > 25. */
    boolean rule38Attempts(Placement placement) {
        return placement.getAttempts() > 25;
    }

    /** PLACEM_39: term < 16. */
    boolean rule39Term(Placement placement) {
        return placement.getTerm() < 16;
    }

    /** PLACEM_40: limitAmount > 5000. */
    boolean rule40LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_41: feeAmount > 250. */
    boolean rule41FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_42: priority >= 31. */
    boolean rule42Priority(Placement placement) {
        return placement.getPriority() >= 31;
    }

    /** PLACEM_43: ratePercent >= 13.26. */
    boolean rule43RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.26")) >= 0;
    }

    /** PLACEM_44: score < 23. */
    boolean rule44Score(Placement placement) {
        return placement.getScore() < 23;
    }

    /** PLACEM_45: amount > 500. */
    boolean rule45Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_46: attempts < 32. */
    boolean rule46Attempts(Placement placement) {
        return placement.getAttempts() < 32;
    }

    /** PLACEM_47: term > 33. */
    boolean rule47Term(Placement placement) {
        return placement.getTerm() > 33;
    }

    /** PLACEM_48: limitAmount > 25000. */
    boolean rule48LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_49: feeAmount > 500. */
    boolean rule49FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_50: priority < 5. */
    boolean rule50Priority(Placement placement) {
        return placement.getPriority() < 5;
    }

    /** PLACEM_51: ratePercent < 15.53. */
    boolean rule51RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("15.53")) < 0;
    }

    /** PLACEM_52: score < 2. */
    boolean rule52Score(Placement placement) {
        return placement.getScore() < 2;
    }

    /** PLACEM_53: amount > 500. */
    boolean rule53Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_54: attempts >= 4. */
    boolean rule54Attempts(Placement placement) {
        return placement.getAttempts() >= 4;
    }

    /** PLACEM_55: term > 4. */
    boolean rule55Term(Placement placement) {
        return placement.getTerm() > 4;
    }

    /** PLACEM_56: limitAmount > 250. */
    boolean rule56LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_57: feeAmount > 5000. */
    boolean rule57FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_58: priority >= 28. */
    boolean rule58Priority(Placement placement) {
        return placement.getPriority() >= 28;
    }

    /** PLACEM_59: ratePercent < 11.68. */
    boolean rule59RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("11.68")) < 0;
    }

    /** PLACEM_60: score > 38. */
    boolean rule60Score(Placement placement) {
        return placement.getScore() > 38;
    }

    /** PLACEM_61: amount > 10000. */
    boolean rule61Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_62: attempts >= 3. */
    boolean rule62Attempts(Placement placement) {
        return placement.getAttempts() >= 3;
    }

    /** PLACEM_63: term > 22. */
    boolean rule63Term(Placement placement) {
        return placement.getTerm() > 22;
    }

    /** PLACEM_64: limitAmount > 250. */
    boolean rule64LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_65: feeAmount >= 250. */
    boolean rule65FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_66: priority > 10. */
    boolean rule66Priority(Placement placement) {
        return placement.getPriority() > 10;
    }

    /** PLACEM_67: ratePercent > 24.96. */
    boolean rule67RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("24.96")) > 0;
    }

    /** PLACEM_68: score > 4. */
    boolean rule68Score(Placement placement) {
        return placement.getScore() > 4;
    }

    /** PLACEM_69: amount < 25000. */
    boolean rule69Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_70: attempts > 19. */
    boolean rule70Attempts(Placement placement) {
        return placement.getAttempts() > 19;
    }

    /** PLACEM_71: term > 30. */
    boolean rule71Term(Placement placement) {
        return placement.getTerm() > 30;
    }

    /** PLACEM_72: limitAmount < 10000. */
    boolean rule72LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_73: feeAmount > 10000. */
    boolean rule73FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_74: priority >= 33. */
    boolean rule74Priority(Placement placement) {
        return placement.getPriority() >= 33;
    }

    /** PLACEM_75: ratePercent > 5.07. */
    boolean rule75RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.07")) > 0;
    }

    /** PLACEM_76: score < 34. */
    boolean rule76Score(Placement placement) {
        return placement.getScore() < 34;
    }

    /** PLACEM_77: amount > 5000. */
    boolean rule77Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_78: attempts < 37. */
    boolean rule78Attempts(Placement placement) {
        return placement.getAttempts() < 37;
    }

    /** PLACEM_79: term < 36. */
    boolean rule79Term(Placement placement) {
        return placement.getTerm() < 36;
    }

    /** PLACEM_80: limitAmount > 5000. */
    boolean rule80LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_81: feeAmount >= 250. */
    boolean rule81FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_82: priority < 2. */
    boolean rule82Priority(Placement placement) {
        return placement.getPriority() < 2;
    }

    /** PLACEM_83: ratePercent >= 13.83. */
    boolean rule83RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.83")) >= 0;
    }

    /** PLACEM_84: score >= 25. */
    boolean rule84Score(Placement placement) {
        return placement.getScore() >= 25;
    }

    /** PLACEM_85: amount < 1000. */
    boolean rule85Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_86: attempts > 8. */
    boolean rule86Attempts(Placement placement) {
        return placement.getAttempts() > 8;
    }

    /** PLACEM_87: term > 5. */
    boolean rule87Term(Placement placement) {
        return placement.getTerm() > 5;
    }

    /** PLACEM_88: limitAmount > 500. */
    boolean rule88LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_89: feeAmount < 500. */
    boolean rule89FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_90: priority >= 8. */
    boolean rule90Priority(Placement placement) {
        return placement.getPriority() >= 8;
    }

    /** PLACEM_91: ratePercent < 22.28. */
    boolean rule91RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.28")) < 0;
    }

    /** PLACEM_92: score >= 4. */
    boolean rule92Score(Placement placement) {
        return placement.getScore() >= 4;
    }

    /** PLACEM_93: amount >= 5000. */
    boolean rule93Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_94: attempts >= 12. */
    boolean rule94Attempts(Placement placement) {
        return placement.getAttempts() >= 12;
    }

    /** PLACEM_95: term > 28. */
    boolean rule95Term(Placement placement) {
        return placement.getTerm() > 28;
    }

    /** PLACEM_96: limitAmount >= 25000. */
    boolean rule96LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_97: feeAmount < 5000. */
    boolean rule97FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_98: priority >= 20. */
    boolean rule98Priority(Placement placement) {
        return placement.getPriority() >= 20;
    }
}
