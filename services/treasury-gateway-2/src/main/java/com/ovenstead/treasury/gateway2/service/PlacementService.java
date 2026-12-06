package com.ovenstead.treasury.gateway2.service;

import com.ovenstead.treasury.gateway2.domain.Placement;
import com.ovenstead.treasury.gateway2.repository.PlacementRepository;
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
        if (rule1Priority(placement)) {
            problems.add("PLACEM_01");
        }
        if (rule2LimitAmount(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3RatePercent(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Term(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Score(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6FeeAmount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Attempts(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Amount(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Priority(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10LimitAmount(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11RatePercent(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Term(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Score(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14FeeAmount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Attempts(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Amount(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Priority(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18LimitAmount(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19RatePercent(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Term(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Score(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22FeeAmount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Attempts(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Amount(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Priority(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26LimitAmount(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27RatePercent(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Term(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Score(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30FeeAmount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Attempts(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Amount(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Priority(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34LimitAmount(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35RatePercent(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Term(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Score(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38FeeAmount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Attempts(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Amount(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Priority(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42LimitAmount(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43RatePercent(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Term(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Score(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46FeeAmount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Attempts(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Amount(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Priority(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50LimitAmount(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51RatePercent(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Term(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Score(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54FeeAmount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Attempts(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Amount(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Priority(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58LimitAmount(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59RatePercent(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Term(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Score(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62FeeAmount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Attempts(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Amount(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Priority(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66LimitAmount(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67RatePercent(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Term(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Score(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70FeeAmount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Attempts(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Amount(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Priority(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74LimitAmount(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75RatePercent(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Term(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Score(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78FeeAmount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Attempts(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Amount(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Priority(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82LimitAmount(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83RatePercent(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Term(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Score(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86FeeAmount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Attempts(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Amount(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Priority(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90LimitAmount(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91RatePercent(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Term(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Score(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94FeeAmount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Attempts(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Amount(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Priority(placement)) {
            problems.add("PLACEM_97");
        }
        return problems;
    }

    /** PLACEM_01: priority > 28. */
    boolean rule1Priority(Placement placement) {
        return placement.getPriority() > 28;
    }

    /** PLACEM_02: limitAmount < 1000. */
    boolean rule2LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_03: ratePercent >= 17.17. */
    boolean rule3RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.17")) >= 0;
    }

    /** PLACEM_04: term >= 21. */
    boolean rule4Term(Placement placement) {
        return placement.getTerm() >= 21;
    }

    /** PLACEM_05: score >= 15. */
    boolean rule5Score(Placement placement) {
        return placement.getScore() >= 15;
    }

    /** PLACEM_06: feeAmount > 500. */
    boolean rule6FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_07: attempts > 22. */
    boolean rule7Attempts(Placement placement) {
        return placement.getAttempts() > 22;
    }

    /** PLACEM_08: amount >= 25000. */
    boolean rule8Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_09: priority < 22. */
    boolean rule9Priority(Placement placement) {
        return placement.getPriority() < 22;
    }

    /** PLACEM_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_11: ratePercent < 11.73. */
    boolean rule11RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("11.73")) < 0;
    }

    /** PLACEM_12: term > 32. */
    boolean rule12Term(Placement placement) {
        return placement.getTerm() > 32;
    }

    /** PLACEM_13: score >= 3. */
    boolean rule13Score(Placement placement) {
        return placement.getScore() >= 3;
    }

    /** PLACEM_14: feeAmount > 250. */
    boolean rule14FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_15: attempts < 4. */
    boolean rule15Attempts(Placement placement) {
        return placement.getAttempts() < 4;
    }

    /** PLACEM_16: amount < 25000. */
    boolean rule16Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_17: priority < 37. */
    boolean rule17Priority(Placement placement) {
        return placement.getPriority() < 37;
    }

    /** PLACEM_18: limitAmount >= 10000. */
    boolean rule18LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_19: ratePercent > 22.19. */
    boolean rule19RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.19")) > 0;
    }

    /** PLACEM_20: term < 10. */
    boolean rule20Term(Placement placement) {
        return placement.getTerm() < 10;
    }

    /** PLACEM_21: score < 3. */
    boolean rule21Score(Placement placement) {
        return placement.getScore() < 3;
    }

    /** PLACEM_22: feeAmount > 1000. */
    boolean rule22FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_23: attempts >= 17. */
    boolean rule23Attempts(Placement placement) {
        return placement.getAttempts() >= 17;
    }

    /** PLACEM_24: amount >= 5000. */
    boolean rule24Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_25: priority >= 23. */
    boolean rule25Priority(Placement placement) {
        return placement.getPriority() >= 23;
    }

    /** PLACEM_26: limitAmount < 10000. */
    boolean rule26LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_27: ratePercent < 15.8. */
    boolean rule27RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("15.8")) < 0;
    }

    /** PLACEM_28: term < 27. */
    boolean rule28Term(Placement placement) {
        return placement.getTerm() < 27;
    }

    /** PLACEM_29: score >= 7. */
    boolean rule29Score(Placement placement) {
        return placement.getScore() >= 7;
    }

    /** PLACEM_30: feeAmount < 1000. */
    boolean rule30FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_31: attempts >= 31. */
    boolean rule31Attempts(Placement placement) {
        return placement.getAttempts() >= 31;
    }

    /** PLACEM_32: amount > 10000. */
    boolean rule32Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_33: priority > 21. */
    boolean rule33Priority(Placement placement) {
        return placement.getPriority() > 21;
    }

    /** PLACEM_34: limitAmount < 1000. */
    boolean rule34LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_35: ratePercent > 5.43. */
    boolean rule35RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.43")) > 0;
    }

    /** PLACEM_36: term < 31. */
    boolean rule36Term(Placement placement) {
        return placement.getTerm() < 31;
    }

    /** PLACEM_37: score < 34. */
    boolean rule37Score(Placement placement) {
        return placement.getScore() < 34;
    }

    /** PLACEM_38: feeAmount >= 2500. */
    boolean rule38FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_39: attempts < 25. */
    boolean rule39Attempts(Placement placement) {
        return placement.getAttempts() < 25;
    }

    /** PLACEM_40: amount >= 1000. */
    boolean rule40Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_41: priority >= 4. */
    boolean rule41Priority(Placement placement) {
        return placement.getPriority() >= 4;
    }

    /** PLACEM_42: limitAmount >= 500. */
    boolean rule42LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_43: ratePercent >= 22.89. */
    boolean rule43RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.89")) >= 0;
    }

    /** PLACEM_44: term < 20. */
    boolean rule44Term(Placement placement) {
        return placement.getTerm() < 20;
    }

    /** PLACEM_45: score < 3. */
    boolean rule45Score(Placement placement) {
        return placement.getScore() < 3;
    }

    /** PLACEM_46: feeAmount > 25000. */
    boolean rule46FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_47: attempts >= 20. */
    boolean rule47Attempts(Placement placement) {
        return placement.getAttempts() >= 20;
    }

    /** PLACEM_48: amount < 500. */
    boolean rule48Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_49: priority < 29. */
    boolean rule49Priority(Placement placement) {
        return placement.getPriority() < 29;
    }

    /** PLACEM_50: limitAmount >= 25000. */
    boolean rule50LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_51: ratePercent > 3.73. */
    boolean rule51RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("3.73")) > 0;
    }

    /** PLACEM_52: term < 32. */
    boolean rule52Term(Placement placement) {
        return placement.getTerm() < 32;
    }

    /** PLACEM_53: score > 37. */
    boolean rule53Score(Placement placement) {
        return placement.getScore() > 37;
    }

    /** PLACEM_54: feeAmount > 250. */
    boolean rule54FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_55: attempts > 38. */
    boolean rule55Attempts(Placement placement) {
        return placement.getAttempts() > 38;
    }

    /** PLACEM_56: amount < 1000. */
    boolean rule56Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_57: priority < 3. */
    boolean rule57Priority(Placement placement) {
        return placement.getPriority() < 3;
    }

    /** PLACEM_58: limitAmount >= 2500. */
    boolean rule58LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_59: ratePercent > 4.47. */
    boolean rule59RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("4.47")) > 0;
    }

    /** PLACEM_60: term > 28. */
    boolean rule60Term(Placement placement) {
        return placement.getTerm() > 28;
    }

    /** PLACEM_61: score >= 14. */
    boolean rule61Score(Placement placement) {
        return placement.getScore() >= 14;
    }

    /** PLACEM_62: feeAmount < 250. */
    boolean rule62FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_63: attempts > 24. */
    boolean rule63Attempts(Placement placement) {
        return placement.getAttempts() > 24;
    }

    /** PLACEM_64: amount >= 2500. */
    boolean rule64Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_65: priority > 20. */
    boolean rule65Priority(Placement placement) {
        return placement.getPriority() > 20;
    }

    /** PLACEM_66: limitAmount < 250. */
    boolean rule66LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_67: ratePercent > 29.0. */
    boolean rule67RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("29.0")) > 0;
    }

    /** PLACEM_68: term < 9. */
    boolean rule68Term(Placement placement) {
        return placement.getTerm() < 9;
    }

    /** PLACEM_69: score > 15. */
    boolean rule69Score(Placement placement) {
        return placement.getScore() > 15;
    }

    /** PLACEM_70: feeAmount < 25000. */
    boolean rule70FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_71: attempts < 22. */
    boolean rule71Attempts(Placement placement) {
        return placement.getAttempts() < 22;
    }

    /** PLACEM_72: amount > 500. */
    boolean rule72Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_73: priority >= 12. */
    boolean rule73Priority(Placement placement) {
        return placement.getPriority() >= 12;
    }

    /** PLACEM_74: limitAmount >= 5000. */
    boolean rule74LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_75: ratePercent < 14.23. */
    boolean rule75RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("14.23")) < 0;
    }

    /** PLACEM_76: term < 4. */
    boolean rule76Term(Placement placement) {
        return placement.getTerm() < 4;
    }

    /** PLACEM_77: score < 3. */
    boolean rule77Score(Placement placement) {
        return placement.getScore() < 3;
    }

    /** PLACEM_78: feeAmount > 5000. */
    boolean rule78FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_79: attempts >= 13. */
    boolean rule79Attempts(Placement placement) {
        return placement.getAttempts() >= 13;
    }

    /** PLACEM_80: amount > 1000. */
    boolean rule80Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_81: priority > 9. */
    boolean rule81Priority(Placement placement) {
        return placement.getPriority() > 9;
    }

    /** PLACEM_82: limitAmount > 10000. */
    boolean rule82LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_83: ratePercent >= 5.98. */
    boolean rule83RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.98")) >= 0;
    }

    /** PLACEM_84: term < 32. */
    boolean rule84Term(Placement placement) {
        return placement.getTerm() < 32;
    }

    /** PLACEM_85: score > 11. */
    boolean rule85Score(Placement placement) {
        return placement.getScore() > 11;
    }

    /** PLACEM_86: feeAmount > 5000. */
    boolean rule86FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_87: attempts < 40. */
    boolean rule87Attempts(Placement placement) {
        return placement.getAttempts() < 40;
    }

    /** PLACEM_88: amount < 1000. */
    boolean rule88Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_89: priority > 28. */
    boolean rule89Priority(Placement placement) {
        return placement.getPriority() > 28;
    }

    /** PLACEM_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_91: ratePercent >= 4.2. */
    boolean rule91RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("4.2")) >= 0;
    }

    /** PLACEM_92: term >= 10. */
    boolean rule92Term(Placement placement) {
        return placement.getTerm() >= 10;
    }

    /** PLACEM_93: score < 29. */
    boolean rule93Score(Placement placement) {
        return placement.getScore() < 29;
    }

    /** PLACEM_94: feeAmount < 25000. */
    boolean rule94FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_95: attempts < 26. */
    boolean rule95Attempts(Placement placement) {
        return placement.getAttempts() < 26;
    }

    /** PLACEM_96: amount > 5000. */
    boolean rule96Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_97: priority >= 5. */
    boolean rule97Priority(Placement placement) {
        return placement.getPriority() >= 5;
    }
}
