package com.ovenstead.treasury.admin.service;

import com.ovenstead.treasury.admin.domain.Placement;
import com.ovenstead.treasury.admin.repository.PlacementRepository;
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
        if (rule1RatePercent(placement)) {
            problems.add("PLACEM_01");
        }
        if (rule2Amount(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3FeeAmount(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4LimitAmount(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Score(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6Term(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Attempts(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Priority(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9RatePercent(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Amount(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11FeeAmount(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12LimitAmount(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Score(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14Term(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Attempts(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Priority(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17RatePercent(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Amount(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19FeeAmount(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20LimitAmount(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Score(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22Term(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Attempts(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Priority(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25RatePercent(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Amount(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27FeeAmount(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28LimitAmount(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Score(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30Term(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Attempts(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Priority(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33RatePercent(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Amount(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35FeeAmount(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36LimitAmount(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Score(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38Term(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Attempts(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Priority(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41RatePercent(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Amount(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43FeeAmount(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44LimitAmount(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Score(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46Term(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Attempts(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Priority(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49RatePercent(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Amount(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51FeeAmount(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52LimitAmount(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Score(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54Term(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Attempts(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Priority(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57RatePercent(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Amount(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59FeeAmount(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60LimitAmount(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Score(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62Term(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Attempts(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Priority(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65RatePercent(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Amount(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67FeeAmount(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68LimitAmount(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Score(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70Term(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Attempts(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Priority(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73RatePercent(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Amount(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75FeeAmount(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76LimitAmount(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Score(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78Term(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Attempts(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Priority(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81RatePercent(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Amount(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83FeeAmount(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84LimitAmount(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Score(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86Term(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Attempts(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Priority(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89RatePercent(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Amount(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91FeeAmount(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92LimitAmount(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Score(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94Term(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Attempts(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Priority(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97RatePercent(placement)) {
            problems.add("PLACEM_97");
        }
        return problems;
    }

    /** PLACEM_01: ratePercent >= 9.63. */
    boolean rule1RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("9.63")) >= 0;
    }

    /** PLACEM_02: amount >= 500. */
    boolean rule2Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_03: feeAmount >= 5000. */
    boolean rule3FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_04: limitAmount >= 5000. */
    boolean rule4LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_05: score < 36. */
    boolean rule5Score(Placement placement) {
        return placement.getScore() < 36;
    }

    /** PLACEM_06: term > 40. */
    boolean rule6Term(Placement placement) {
        return placement.getTerm() > 40;
    }

    /** PLACEM_07: attempts > 3. */
    boolean rule7Attempts(Placement placement) {
        return placement.getAttempts() > 3;
    }

    /** PLACEM_08: priority >= 37. */
    boolean rule8Priority(Placement placement) {
        return placement.getPriority() >= 37;
    }

    /** PLACEM_09: ratePercent < 21.5. */
    boolean rule9RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("21.5")) < 0;
    }

    /** PLACEM_10: amount > 1000. */
    boolean rule10Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_11: feeAmount < 25000. */
    boolean rule11FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_12: limitAmount >= 1000. */
    boolean rule12LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_13: score >= 13. */
    boolean rule13Score(Placement placement) {
        return placement.getScore() >= 13;
    }

    /** PLACEM_14: term > 8. */
    boolean rule14Term(Placement placement) {
        return placement.getTerm() > 8;
    }

    /** PLACEM_15: attempts < 38. */
    boolean rule15Attempts(Placement placement) {
        return placement.getAttempts() < 38;
    }

    /** PLACEM_16: priority >= 34. */
    boolean rule16Priority(Placement placement) {
        return placement.getPriority() >= 34;
    }

    /** PLACEM_17: ratePercent < 27.01. */
    boolean rule17RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.01")) < 0;
    }

    /** PLACEM_18: amount < 250. */
    boolean rule18Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_19: feeAmount >= 500. */
    boolean rule19FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_20: limitAmount < 2500. */
    boolean rule20LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_21: score < 25. */
    boolean rule21Score(Placement placement) {
        return placement.getScore() < 25;
    }

    /** PLACEM_22: term > 10. */
    boolean rule22Term(Placement placement) {
        return placement.getTerm() > 10;
    }

    /** PLACEM_23: attempts < 31. */
    boolean rule23Attempts(Placement placement) {
        return placement.getAttempts() < 31;
    }

    /** PLACEM_24: priority < 34. */
    boolean rule24Priority(Placement placement) {
        return placement.getPriority() < 34;
    }

    /** PLACEM_25: ratePercent > 27.52. */
    boolean rule25RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.52")) > 0;
    }

    /** PLACEM_26: amount >= 1000. */
    boolean rule26Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_27: feeAmount > 500. */
    boolean rule27FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_28: limitAmount < 25000. */
    boolean rule28LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_29: score < 18. */
    boolean rule29Score(Placement placement) {
        return placement.getScore() < 18;
    }

    /** PLACEM_30: term < 6. */
    boolean rule30Term(Placement placement) {
        return placement.getTerm() < 6;
    }

    /** PLACEM_31: attempts < 37. */
    boolean rule31Attempts(Placement placement) {
        return placement.getAttempts() < 37;
    }

    /** PLACEM_32: priority > 7. */
    boolean rule32Priority(Placement placement) {
        return placement.getPriority() > 7;
    }

    /** PLACEM_33: ratePercent < 12.24. */
    boolean rule33RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("12.24")) < 0;
    }

    /** PLACEM_34: amount > 500. */
    boolean rule34Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_35: feeAmount < 2500. */
    boolean rule35FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_36: limitAmount >= 2500. */
    boolean rule36LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_37: score >= 11. */
    boolean rule37Score(Placement placement) {
        return placement.getScore() >= 11;
    }

    /** PLACEM_38: term > 32. */
    boolean rule38Term(Placement placement) {
        return placement.getTerm() > 32;
    }

    /** PLACEM_39: attempts > 34. */
    boolean rule39Attempts(Placement placement) {
        return placement.getAttempts() > 34;
    }

    /** PLACEM_40: priority > 25. */
    boolean rule40Priority(Placement placement) {
        return placement.getPriority() > 25;
    }

    /** PLACEM_41: ratePercent < 17.06. */
    boolean rule41RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.06")) < 0;
    }

    /** PLACEM_42: amount < 1000. */
    boolean rule42Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_43: feeAmount > 1000. */
    boolean rule43FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_44: limitAmount > 2500. */
    boolean rule44LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_45: score >= 19. */
    boolean rule45Score(Placement placement) {
        return placement.getScore() >= 19;
    }

    /** PLACEM_46: term >= 33. */
    boolean rule46Term(Placement placement) {
        return placement.getTerm() >= 33;
    }

    /** PLACEM_47: attempts > 36. */
    boolean rule47Attempts(Placement placement) {
        return placement.getAttempts() > 36;
    }

    /** PLACEM_48: priority > 24. */
    boolean rule48Priority(Placement placement) {
        return placement.getPriority() > 24;
    }

    /** PLACEM_49: ratePercent < 20.31. */
    boolean rule49RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.31")) < 0;
    }

    /** PLACEM_50: amount >= 250. */
    boolean rule50Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_51: feeAmount < 25000. */
    boolean rule51FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_52: limitAmount >= 25000. */
    boolean rule52LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_53: score > 19. */
    boolean rule53Score(Placement placement) {
        return placement.getScore() > 19;
    }

    /** PLACEM_54: term < 3. */
    boolean rule54Term(Placement placement) {
        return placement.getTerm() < 3;
    }

    /** PLACEM_55: attempts < 12. */
    boolean rule55Attempts(Placement placement) {
        return placement.getAttempts() < 12;
    }

    /** PLACEM_56: priority > 24. */
    boolean rule56Priority(Placement placement) {
        return placement.getPriority() > 24;
    }

    /** PLACEM_57: ratePercent >= 27.35. */
    boolean rule57RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.35")) >= 0;
    }

    /** PLACEM_58: amount > 5000. */
    boolean rule58Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_59: feeAmount < 250. */
    boolean rule59FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_60: limitAmount >= 500. */
    boolean rule60LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_61: score >= 5. */
    boolean rule61Score(Placement placement) {
        return placement.getScore() >= 5;
    }

    /** PLACEM_62: term >= 23. */
    boolean rule62Term(Placement placement) {
        return placement.getTerm() >= 23;
    }

    /** PLACEM_63: attempts > 6. */
    boolean rule63Attempts(Placement placement) {
        return placement.getAttempts() > 6;
    }

    /** PLACEM_64: priority < 14. */
    boolean rule64Priority(Placement placement) {
        return placement.getPriority() < 14;
    }

    /** PLACEM_65: ratePercent > 22.85. */
    boolean rule65RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.85")) > 0;
    }

    /** PLACEM_66: amount < 10000. */
    boolean rule66Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_67: feeAmount >= 250. */
    boolean rule67FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_68: limitAmount < 500. */
    boolean rule68LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_69: score >= 17. */
    boolean rule69Score(Placement placement) {
        return placement.getScore() >= 17;
    }

    /** PLACEM_70: term > 27. */
    boolean rule70Term(Placement placement) {
        return placement.getTerm() > 27;
    }

    /** PLACEM_71: attempts < 12. */
    boolean rule71Attempts(Placement placement) {
        return placement.getAttempts() < 12;
    }

    /** PLACEM_72: priority > 3. */
    boolean rule72Priority(Placement placement) {
        return placement.getPriority() > 3;
    }

    /** PLACEM_73: ratePercent > 5.45. */
    boolean rule73RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.45")) > 0;
    }

    /** PLACEM_74: amount > 5000. */
    boolean rule74Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_75: feeAmount > 2500. */
    boolean rule75FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_76: limitAmount >= 5000. */
    boolean rule76LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_77: score < 28. */
    boolean rule77Score(Placement placement) {
        return placement.getScore() < 28;
    }

    /** PLACEM_78: term > 20. */
    boolean rule78Term(Placement placement) {
        return placement.getTerm() > 20;
    }

    /** PLACEM_79: attempts < 3. */
    boolean rule79Attempts(Placement placement) {
        return placement.getAttempts() < 3;
    }

    /** PLACEM_80: priority > 23. */
    boolean rule80Priority(Placement placement) {
        return placement.getPriority() > 23;
    }

    /** PLACEM_81: ratePercent >= 22.32. */
    boolean rule81RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.32")) >= 0;
    }

    /** PLACEM_82: amount < 10000. */
    boolean rule82Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_83: feeAmount < 5000. */
    boolean rule83FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_84: limitAmount >= 500. */
    boolean rule84LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_85: score < 2. */
    boolean rule85Score(Placement placement) {
        return placement.getScore() < 2;
    }

    /** PLACEM_86: term < 5. */
    boolean rule86Term(Placement placement) {
        return placement.getTerm() < 5;
    }

    /** PLACEM_87: attempts < 11. */
    boolean rule87Attempts(Placement placement) {
        return placement.getAttempts() < 11;
    }

    /** PLACEM_88: priority < 18. */
    boolean rule88Priority(Placement placement) {
        return placement.getPriority() < 18;
    }

    /** PLACEM_89: ratePercent < 20.3. */
    boolean rule89RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.3")) < 0;
    }

    /** PLACEM_90: amount < 10000. */
    boolean rule90Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_91: feeAmount >= 10000. */
    boolean rule91FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_92: limitAmount >= 25000. */
    boolean rule92LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_93: score < 32. */
    boolean rule93Score(Placement placement) {
        return placement.getScore() < 32;
    }

    /** PLACEM_94: term < 3. */
    boolean rule94Term(Placement placement) {
        return placement.getTerm() < 3;
    }

    /** PLACEM_95: attempts < 8. */
    boolean rule95Attempts(Placement placement) {
        return placement.getAttempts() < 8;
    }

    /** PLACEM_96: priority >= 25. */
    boolean rule96Priority(Placement placement) {
        return placement.getPriority() >= 25;
    }

    /** PLACEM_97: ratePercent < 4.98. */
    boolean rule97RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("4.98")) < 0;
    }
}
