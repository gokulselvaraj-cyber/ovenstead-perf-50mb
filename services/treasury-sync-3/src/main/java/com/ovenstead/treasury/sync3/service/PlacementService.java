package com.ovenstead.treasury.sync3.service;

import com.ovenstead.treasury.sync3.domain.Placement;
import com.ovenstead.treasury.sync3.repository.PlacementRepository;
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
        if (rule2Amount(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3Priority(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4RatePercent(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Term(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6Score(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7LimitAmount(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Attempts(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9FeeAmount(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Amount(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Priority(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12RatePercent(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Term(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14Score(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15LimitAmount(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Attempts(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17FeeAmount(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Amount(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Priority(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20RatePercent(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Term(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22Score(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23LimitAmount(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Attempts(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25FeeAmount(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Amount(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Priority(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28RatePercent(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Term(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30Score(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31LimitAmount(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Attempts(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33FeeAmount(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Amount(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Priority(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36RatePercent(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Term(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38Score(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39LimitAmount(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Attempts(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41FeeAmount(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Amount(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Priority(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44RatePercent(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Term(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46Score(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47LimitAmount(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Attempts(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49FeeAmount(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Amount(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Priority(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52RatePercent(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Term(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54Score(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55LimitAmount(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Attempts(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57FeeAmount(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Amount(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Priority(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60RatePercent(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Term(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62Score(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63LimitAmount(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Attempts(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65FeeAmount(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Amount(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Priority(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68RatePercent(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Term(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70Score(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71LimitAmount(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Attempts(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73FeeAmount(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Amount(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Priority(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76RatePercent(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Term(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78Score(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79LimitAmount(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Attempts(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81FeeAmount(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Amount(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Priority(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84RatePercent(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Term(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86Score(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87LimitAmount(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Attempts(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89FeeAmount(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Amount(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Priority(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92RatePercent(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Term(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94Score(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95LimitAmount(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Attempts(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97FeeAmount(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98Amount(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: feeAmount >= 5000. */
    boolean rule1FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_02: amount < 250. */
    boolean rule2Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_03: priority >= 19. */
    boolean rule3Priority(Placement placement) {
        return placement.getPriority() >= 19;
    }

    /** PLACEM_04: ratePercent >= 9.98. */
    boolean rule4RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("9.98")) >= 0;
    }

    /** PLACEM_05: term >= 5. */
    boolean rule5Term(Placement placement) {
        return placement.getTerm() >= 5;
    }

    /** PLACEM_06: score >= 26. */
    boolean rule6Score(Placement placement) {
        return placement.getScore() >= 26;
    }

    /** PLACEM_07: limitAmount > 2500. */
    boolean rule7LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_08: attempts > 39. */
    boolean rule8Attempts(Placement placement) {
        return placement.getAttempts() > 39;
    }

    /** PLACEM_09: feeAmount >= 10000. */
    boolean rule9FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_10: amount > 500. */
    boolean rule10Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_11: priority > 35. */
    boolean rule11Priority(Placement placement) {
        return placement.getPriority() > 35;
    }

    /** PLACEM_12: ratePercent > 12.99. */
    boolean rule12RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("12.99")) > 0;
    }

    /** PLACEM_13: term >= 27. */
    boolean rule13Term(Placement placement) {
        return placement.getTerm() >= 27;
    }

    /** PLACEM_14: score >= 24. */
    boolean rule14Score(Placement placement) {
        return placement.getScore() >= 24;
    }

    /** PLACEM_15: limitAmount >= 250. */
    boolean rule15LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_16: attempts >= 34. */
    boolean rule16Attempts(Placement placement) {
        return placement.getAttempts() >= 34;
    }

    /** PLACEM_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_18: amount > 2500. */
    boolean rule18Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_19: priority > 25. */
    boolean rule19Priority(Placement placement) {
        return placement.getPriority() > 25;
    }

    /** PLACEM_20: ratePercent < 16.07. */
    boolean rule20RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.07")) < 0;
    }

    /** PLACEM_21: term < 27. */
    boolean rule21Term(Placement placement) {
        return placement.getTerm() < 27;
    }

    /** PLACEM_22: score >= 2. */
    boolean rule22Score(Placement placement) {
        return placement.getScore() >= 2;
    }

    /** PLACEM_23: limitAmount > 500. */
    boolean rule23LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_24: attempts > 2. */
    boolean rule24Attempts(Placement placement) {
        return placement.getAttempts() > 2;
    }

    /** PLACEM_25: feeAmount < 250. */
    boolean rule25FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_26: amount < 5000. */
    boolean rule26Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_27: priority < 3. */
    boolean rule27Priority(Placement placement) {
        return placement.getPriority() < 3;
    }

    /** PLACEM_28: ratePercent >= 11.57. */
    boolean rule28RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("11.57")) >= 0;
    }

    /** PLACEM_29: term >= 9. */
    boolean rule29Term(Placement placement) {
        return placement.getTerm() >= 9;
    }

    /** PLACEM_30: score > 39. */
    boolean rule30Score(Placement placement) {
        return placement.getScore() > 39;
    }

    /** PLACEM_31: limitAmount < 10000. */
    boolean rule31LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_32: attempts < 31. */
    boolean rule32Attempts(Placement placement) {
        return placement.getAttempts() < 31;
    }

    /** PLACEM_33: feeAmount > 1000. */
    boolean rule33FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_34: amount < 5000. */
    boolean rule34Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_35: priority >= 25. */
    boolean rule35Priority(Placement placement) {
        return placement.getPriority() >= 25;
    }

    /** PLACEM_36: ratePercent >= 15.59. */
    boolean rule36RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("15.59")) >= 0;
    }

    /** PLACEM_37: term > 40. */
    boolean rule37Term(Placement placement) {
        return placement.getTerm() > 40;
    }

    /** PLACEM_38: score < 37. */
    boolean rule38Score(Placement placement) {
        return placement.getScore() < 37;
    }

    /** PLACEM_39: limitAmount > 250. */
    boolean rule39LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_40: attempts > 4. */
    boolean rule40Attempts(Placement placement) {
        return placement.getAttempts() > 4;
    }

    /** PLACEM_41: feeAmount > 5000. */
    boolean rule41FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_42: amount > 5000. */
    boolean rule42Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_43: priority >= 15. */
    boolean rule43Priority(Placement placement) {
        return placement.getPriority() >= 15;
    }

    /** PLACEM_44: ratePercent > 16.71. */
    boolean rule44RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.71")) > 0;
    }

    /** PLACEM_45: term >= 13. */
    boolean rule45Term(Placement placement) {
        return placement.getTerm() >= 13;
    }

    /** PLACEM_46: score > 26. */
    boolean rule46Score(Placement placement) {
        return placement.getScore() > 26;
    }

    /** PLACEM_47: limitAmount < 25000. */
    boolean rule47LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_48: attempts > 33. */
    boolean rule48Attempts(Placement placement) {
        return placement.getAttempts() > 33;
    }

    /** PLACEM_49: feeAmount >= 5000. */
    boolean rule49FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_50: amount > 500. */
    boolean rule50Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_51: priority >= 21. */
    boolean rule51Priority(Placement placement) {
        return placement.getPriority() >= 21;
    }

    /** PLACEM_52: ratePercent >= 14.59. */
    boolean rule52RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("14.59")) >= 0;
    }

    /** PLACEM_53: term > 9. */
    boolean rule53Term(Placement placement) {
        return placement.getTerm() > 9;
    }

    /** PLACEM_54: score > 12. */
    boolean rule54Score(Placement placement) {
        return placement.getScore() > 12;
    }

    /** PLACEM_55: limitAmount < 10000. */
    boolean rule55LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_56: attempts < 32. */
    boolean rule56Attempts(Placement placement) {
        return placement.getAttempts() < 32;
    }

    /** PLACEM_57: feeAmount >= 250. */
    boolean rule57FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_58: amount >= 25000. */
    boolean rule58Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_59: priority > 23. */
    boolean rule59Priority(Placement placement) {
        return placement.getPriority() > 23;
    }

    /** PLACEM_60: ratePercent >= 16.16. */
    boolean rule60RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.16")) >= 0;
    }

    /** PLACEM_61: term >= 5. */
    boolean rule61Term(Placement placement) {
        return placement.getTerm() >= 5;
    }

    /** PLACEM_62: score >= 30. */
    boolean rule62Score(Placement placement) {
        return placement.getScore() >= 30;
    }

    /** PLACEM_63: limitAmount < 2500. */
    boolean rule63LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_64: attempts < 28. */
    boolean rule64Attempts(Placement placement) {
        return placement.getAttempts() < 28;
    }

    /** PLACEM_65: feeAmount > 2500. */
    boolean rule65FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_66: amount >= 250. */
    boolean rule66Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_67: priority > 37. */
    boolean rule67Priority(Placement placement) {
        return placement.getPriority() > 37;
    }

    /** PLACEM_68: ratePercent < 16.97. */
    boolean rule68RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.97")) < 0;
    }

    /** PLACEM_69: term > 5. */
    boolean rule69Term(Placement placement) {
        return placement.getTerm() > 5;
    }

    /** PLACEM_70: score >= 27. */
    boolean rule70Score(Placement placement) {
        return placement.getScore() >= 27;
    }

    /** PLACEM_71: limitAmount < 25000. */
    boolean rule71LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_72: attempts > 34. */
    boolean rule72Attempts(Placement placement) {
        return placement.getAttempts() > 34;
    }

    /** PLACEM_73: feeAmount >= 500. */
    boolean rule73FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_74: amount >= 5000. */
    boolean rule74Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_75: priority < 15. */
    boolean rule75Priority(Placement placement) {
        return placement.getPriority() < 15;
    }

    /** PLACEM_76: ratePercent > 7.08. */
    boolean rule76RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("7.08")) > 0;
    }

    /** PLACEM_77: term < 16. */
    boolean rule77Term(Placement placement) {
        return placement.getTerm() < 16;
    }

    /** PLACEM_78: score >= 28. */
    boolean rule78Score(Placement placement) {
        return placement.getScore() >= 28;
    }

    /** PLACEM_79: limitAmount < 250. */
    boolean rule79LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_80: attempts < 17. */
    boolean rule80Attempts(Placement placement) {
        return placement.getAttempts() < 17;
    }

    /** PLACEM_81: feeAmount >= 1000. */
    boolean rule81FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_82: amount >= 250. */
    boolean rule82Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_83: priority > 36. */
    boolean rule83Priority(Placement placement) {
        return placement.getPriority() > 36;
    }

    /** PLACEM_84: ratePercent >= 17.48. */
    boolean rule84RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.48")) >= 0;
    }

    /** PLACEM_85: term < 4. */
    boolean rule85Term(Placement placement) {
        return placement.getTerm() < 4;
    }

    /** PLACEM_86: score > 35. */
    boolean rule86Score(Placement placement) {
        return placement.getScore() > 35;
    }

    /** PLACEM_87: limitAmount < 25000. */
    boolean rule87LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_88: attempts < 27. */
    boolean rule88Attempts(Placement placement) {
        return placement.getAttempts() < 27;
    }

    /** PLACEM_89: feeAmount > 2500. */
    boolean rule89FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_90: amount >= 10000. */
    boolean rule90Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_91: priority < 20. */
    boolean rule91Priority(Placement placement) {
        return placement.getPriority() < 20;
    }

    /** PLACEM_92: ratePercent >= 17.97. */
    boolean rule92RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.97")) >= 0;
    }

    /** PLACEM_93: term < 39. */
    boolean rule93Term(Placement placement) {
        return placement.getTerm() < 39;
    }

    /** PLACEM_94: score >= 9. */
    boolean rule94Score(Placement placement) {
        return placement.getScore() >= 9;
    }

    /** PLACEM_95: limitAmount > 250. */
    boolean rule95LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_96: attempts >= 20. */
    boolean rule96Attempts(Placement placement) {
        return placement.getAttempts() >= 20;
    }

    /** PLACEM_97: feeAmount >= 10000. */
    boolean rule97FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_98: amount >= 2500. */
    boolean rule98Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}
