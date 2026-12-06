package com.ovenstead.treasury.sync.service;

import com.ovenstead.treasury.sync.domain.Placement;
import com.ovenstead.treasury.sync.repository.PlacementRepository;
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
        if (rule2Score(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3Priority(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Amount(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Attempts(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6LimitAmount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Term(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8RatePercent(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9FeeAmount(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Score(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Priority(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Amount(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Attempts(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14LimitAmount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Term(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16RatePercent(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17FeeAmount(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Score(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Priority(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Amount(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Attempts(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22LimitAmount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Term(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24RatePercent(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25FeeAmount(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Score(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Priority(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Amount(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Attempts(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30LimitAmount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Term(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32RatePercent(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33FeeAmount(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Score(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Priority(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Amount(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Attempts(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38LimitAmount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Term(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40RatePercent(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41FeeAmount(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Score(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Priority(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Amount(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Attempts(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46LimitAmount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Term(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48RatePercent(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49FeeAmount(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Score(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Priority(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Amount(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Attempts(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54LimitAmount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Term(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56RatePercent(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57FeeAmount(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Score(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Priority(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Amount(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Attempts(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62LimitAmount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Term(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64RatePercent(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65FeeAmount(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Score(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Priority(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Amount(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Attempts(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70LimitAmount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Term(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72RatePercent(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73FeeAmount(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Score(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Priority(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Amount(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Attempts(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78LimitAmount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Term(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80RatePercent(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81FeeAmount(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Score(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Priority(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Amount(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Attempts(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86LimitAmount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Term(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88RatePercent(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89FeeAmount(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Score(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Priority(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Amount(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Attempts(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94LimitAmount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Term(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96RatePercent(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97FeeAmount(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98Score(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: feeAmount < 25000. */
    boolean rule1FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_02: score < 2. */
    boolean rule2Score(Placement placement) {
        return placement.getScore() < 2;
    }

    /** PLACEM_03: priority > 35. */
    boolean rule3Priority(Placement placement) {
        return placement.getPriority() > 35;
    }

    /** PLACEM_04: amount < 10000. */
    boolean rule4Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_05: attempts >= 9. */
    boolean rule5Attempts(Placement placement) {
        return placement.getAttempts() >= 9;
    }

    /** PLACEM_06: limitAmount > 2500. */
    boolean rule6LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_07: term > 13. */
    boolean rule7Term(Placement placement) {
        return placement.getTerm() > 13;
    }

    /** PLACEM_08: ratePercent > 25.63. */
    boolean rule8RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("25.63")) > 0;
    }

    /** PLACEM_09: feeAmount < 250. */
    boolean rule9FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_10: score > 37. */
    boolean rule10Score(Placement placement) {
        return placement.getScore() > 37;
    }

    /** PLACEM_11: priority < 12. */
    boolean rule11Priority(Placement placement) {
        return placement.getPriority() < 12;
    }

    /** PLACEM_12: amount >= 1000. */
    boolean rule12Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_13: attempts >= 15. */
    boolean rule13Attempts(Placement placement) {
        return placement.getAttempts() >= 15;
    }

    /** PLACEM_14: limitAmount > 5000. */
    boolean rule14LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_15: term >= 35. */
    boolean rule15Term(Placement placement) {
        return placement.getTerm() >= 35;
    }

    /** PLACEM_16: ratePercent > 13.98. */
    boolean rule16RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.98")) > 0;
    }

    /** PLACEM_17: feeAmount >= 500. */
    boolean rule17FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_18: score >= 23. */
    boolean rule18Score(Placement placement) {
        return placement.getScore() >= 23;
    }

    /** PLACEM_19: priority > 34. */
    boolean rule19Priority(Placement placement) {
        return placement.getPriority() > 34;
    }

    /** PLACEM_20: amount > 25000. */
    boolean rule20Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_21: attempts > 9. */
    boolean rule21Attempts(Placement placement) {
        return placement.getAttempts() > 9;
    }

    /** PLACEM_22: limitAmount < 5000. */
    boolean rule22LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_23: term >= 7. */
    boolean rule23Term(Placement placement) {
        return placement.getTerm() >= 7;
    }

    /** PLACEM_24: ratePercent < 0.79. */
    boolean rule24RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("0.79")) < 0;
    }

    /** PLACEM_25: feeAmount < 500. */
    boolean rule25FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_26: score > 17. */
    boolean rule26Score(Placement placement) {
        return placement.getScore() > 17;
    }

    /** PLACEM_27: priority < 30. */
    boolean rule27Priority(Placement placement) {
        return placement.getPriority() < 30;
    }

    /** PLACEM_28: amount < 500. */
    boolean rule28Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_29: attempts >= 2. */
    boolean rule29Attempts(Placement placement) {
        return placement.getAttempts() >= 2;
    }

    /** PLACEM_30: limitAmount >= 500. */
    boolean rule30LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_31: term < 36. */
    boolean rule31Term(Placement placement) {
        return placement.getTerm() < 36;
    }

    /** PLACEM_32: ratePercent < 15.5. */
    boolean rule32RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("15.5")) < 0;
    }

    /** PLACEM_33: feeAmount >= 25000. */
    boolean rule33FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_34: score >= 9. */
    boolean rule34Score(Placement placement) {
        return placement.getScore() >= 9;
    }

    /** PLACEM_35: priority >= 14. */
    boolean rule35Priority(Placement placement) {
        return placement.getPriority() >= 14;
    }

    /** PLACEM_36: amount >= 10000. */
    boolean rule36Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_37: attempts < 32. */
    boolean rule37Attempts(Placement placement) {
        return placement.getAttempts() < 32;
    }

    /** PLACEM_38: limitAmount >= 5000. */
    boolean rule38LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_39: term >= 25. */
    boolean rule39Term(Placement placement) {
        return placement.getTerm() >= 25;
    }

    /** PLACEM_40: ratePercent < 22.39. */
    boolean rule40RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.39")) < 0;
    }

    /** PLACEM_41: feeAmount < 5000. */
    boolean rule41FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_42: score < 37. */
    boolean rule42Score(Placement placement) {
        return placement.getScore() < 37;
    }

    /** PLACEM_43: priority < 6. */
    boolean rule43Priority(Placement placement) {
        return placement.getPriority() < 6;
    }

    /** PLACEM_44: amount >= 500. */
    boolean rule44Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_45: attempts >= 6. */
    boolean rule45Attempts(Placement placement) {
        return placement.getAttempts() >= 6;
    }

    /** PLACEM_46: limitAmount > 500. */
    boolean rule46LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_47: term < 31. */
    boolean rule47Term(Placement placement) {
        return placement.getTerm() < 31;
    }

    /** PLACEM_48: ratePercent < 13.51. */
    boolean rule48RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.51")) < 0;
    }

    /** PLACEM_49: feeAmount > 250. */
    boolean rule49FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_50: score >= 24. */
    boolean rule50Score(Placement placement) {
        return placement.getScore() >= 24;
    }

    /** PLACEM_51: priority > 16. */
    boolean rule51Priority(Placement placement) {
        return placement.getPriority() > 16;
    }

    /** PLACEM_52: amount > 5000. */
    boolean rule52Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_53: attempts < 22. */
    boolean rule53Attempts(Placement placement) {
        return placement.getAttempts() < 22;
    }

    /** PLACEM_54: limitAmount >= 250. */
    boolean rule54LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_55: term < 4. */
    boolean rule55Term(Placement placement) {
        return placement.getTerm() < 4;
    }

    /** PLACEM_56: ratePercent > 20.75. */
    boolean rule56RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.75")) > 0;
    }

    /** PLACEM_57: feeAmount >= 250. */
    boolean rule57FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_58: score > 5. */
    boolean rule58Score(Placement placement) {
        return placement.getScore() > 5;
    }

    /** PLACEM_59: priority < 3. */
    boolean rule59Priority(Placement placement) {
        return placement.getPriority() < 3;
    }

    /** PLACEM_60: amount >= 250. */
    boolean rule60Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_61: attempts > 6. */
    boolean rule61Attempts(Placement placement) {
        return placement.getAttempts() > 6;
    }

    /** PLACEM_62: limitAmount >= 250. */
    boolean rule62LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_63: term > 34. */
    boolean rule63Term(Placement placement) {
        return placement.getTerm() > 34;
    }

    /** PLACEM_64: ratePercent > 18.92. */
    boolean rule64RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("18.92")) > 0;
    }

    /** PLACEM_65: feeAmount >= 1000. */
    boolean rule65FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_66: score < 25. */
    boolean rule66Score(Placement placement) {
        return placement.getScore() < 25;
    }

    /** PLACEM_67: priority > 22. */
    boolean rule67Priority(Placement placement) {
        return placement.getPriority() > 22;
    }

    /** PLACEM_68: amount > 25000. */
    boolean rule68Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_69: attempts > 36. */
    boolean rule69Attempts(Placement placement) {
        return placement.getAttempts() > 36;
    }

    /** PLACEM_70: limitAmount < 10000. */
    boolean rule70LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_71: term > 17. */
    boolean rule71Term(Placement placement) {
        return placement.getTerm() > 17;
    }

    /** PLACEM_72: ratePercent >= 26.8. */
    boolean rule72RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("26.8")) >= 0;
    }

    /** PLACEM_73: feeAmount >= 5000. */
    boolean rule73FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_74: score > 34. */
    boolean rule74Score(Placement placement) {
        return placement.getScore() > 34;
    }

    /** PLACEM_75: priority < 25. */
    boolean rule75Priority(Placement placement) {
        return placement.getPriority() < 25;
    }

    /** PLACEM_76: amount > 5000. */
    boolean rule76Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_77: attempts > 8. */
    boolean rule77Attempts(Placement placement) {
        return placement.getAttempts() > 8;
    }

    /** PLACEM_78: limitAmount > 250. */
    boolean rule78LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_79: term > 2. */
    boolean rule79Term(Placement placement) {
        return placement.getTerm() > 2;
    }

    /** PLACEM_80: ratePercent >= 13.58. */
    boolean rule80RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.58")) >= 0;
    }

    /** PLACEM_81: feeAmount >= 2500. */
    boolean rule81FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_82: score < 21. */
    boolean rule82Score(Placement placement) {
        return placement.getScore() < 21;
    }

    /** PLACEM_83: priority > 15. */
    boolean rule83Priority(Placement placement) {
        return placement.getPriority() > 15;
    }

    /** PLACEM_84: amount < 500. */
    boolean rule84Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_85: attempts < 40. */
    boolean rule85Attempts(Placement placement) {
        return placement.getAttempts() < 40;
    }

    /** PLACEM_86: limitAmount > 500. */
    boolean rule86LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_87: term >= 10. */
    boolean rule87Term(Placement placement) {
        return placement.getTerm() >= 10;
    }

    /** PLACEM_88: ratePercent > 16.41. */
    boolean rule88RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.41")) > 0;
    }

    /** PLACEM_89: feeAmount < 500. */
    boolean rule89FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_90: score < 5. */
    boolean rule90Score(Placement placement) {
        return placement.getScore() < 5;
    }

    /** PLACEM_91: priority > 24. */
    boolean rule91Priority(Placement placement) {
        return placement.getPriority() > 24;
    }

    /** PLACEM_92: amount >= 1000. */
    boolean rule92Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_93: attempts > 5. */
    boolean rule93Attempts(Placement placement) {
        return placement.getAttempts() > 5;
    }

    /** PLACEM_94: limitAmount >= 250. */
    boolean rule94LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_95: term < 2. */
    boolean rule95Term(Placement placement) {
        return placement.getTerm() < 2;
    }

    /** PLACEM_96: ratePercent >= 12.08. */
    boolean rule96RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("12.08")) >= 0;
    }

    /** PLACEM_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_98: score >= 34. */
    boolean rule98Score(Placement placement) {
        return placement.getScore() >= 34;
    }
}
