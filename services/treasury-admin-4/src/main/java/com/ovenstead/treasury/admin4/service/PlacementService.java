package com.ovenstead.treasury.admin4.service;

import com.ovenstead.treasury.admin4.domain.Placement;
import com.ovenstead.treasury.admin4.repository.PlacementRepository;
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
        if (rule1Term(placement)) {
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
        if (rule5LimitAmount(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6Attempts(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7FeeAmount(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8RatePercent(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Term(placement)) {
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
        if (rule13LimitAmount(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14Attempts(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15FeeAmount(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16RatePercent(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Term(placement)) {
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
        if (rule21LimitAmount(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22Attempts(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23FeeAmount(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24RatePercent(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Term(placement)) {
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
        if (rule29LimitAmount(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30Attempts(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31FeeAmount(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32RatePercent(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Term(placement)) {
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
        if (rule37LimitAmount(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38Attempts(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39FeeAmount(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40RatePercent(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Term(placement)) {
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
        if (rule45LimitAmount(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46Attempts(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47FeeAmount(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48RatePercent(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Term(placement)) {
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
        if (rule53LimitAmount(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54Attempts(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55FeeAmount(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56RatePercent(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Term(placement)) {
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
        if (rule61LimitAmount(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62Attempts(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63FeeAmount(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64RatePercent(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Term(placement)) {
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
        if (rule69LimitAmount(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70Attempts(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71FeeAmount(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72RatePercent(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Term(placement)) {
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
        if (rule77LimitAmount(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78Attempts(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79FeeAmount(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80RatePercent(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Term(placement)) {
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
        if (rule85LimitAmount(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86Attempts(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87FeeAmount(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88RatePercent(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Term(placement)) {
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
        if (rule93LimitAmount(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94Attempts(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95FeeAmount(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96RatePercent(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Term(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98Score(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: term > 37. */
    boolean rule1Term(Placement placement) {
        return placement.getTerm() > 37;
    }

    /** PLACEM_02: score < 19. */
    boolean rule2Score(Placement placement) {
        return placement.getScore() < 19;
    }

    /** PLACEM_03: priority > 15. */
    boolean rule3Priority(Placement placement) {
        return placement.getPriority() > 15;
    }

    /** PLACEM_04: amount >= 5000. */
    boolean rule4Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_05: limitAmount < 5000. */
    boolean rule5LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_06: attempts >= 40. */
    boolean rule6Attempts(Placement placement) {
        return placement.getAttempts() >= 40;
    }

    /** PLACEM_07: feeAmount > 25000. */
    boolean rule7FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_08: ratePercent >= 8.83. */
    boolean rule8RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("8.83")) >= 0;
    }

    /** PLACEM_09: term >= 20. */
    boolean rule9Term(Placement placement) {
        return placement.getTerm() >= 20;
    }

    /** PLACEM_10: score > 16. */
    boolean rule10Score(Placement placement) {
        return placement.getScore() > 16;
    }

    /** PLACEM_11: priority >= 37. */
    boolean rule11Priority(Placement placement) {
        return placement.getPriority() >= 37;
    }

    /** PLACEM_12: amount >= 2500. */
    boolean rule12Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_13: limitAmount < 1000. */
    boolean rule13LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_14: attempts > 15. */
    boolean rule14Attempts(Placement placement) {
        return placement.getAttempts() > 15;
    }

    /** PLACEM_15: feeAmount < 250. */
    boolean rule15FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_16: ratePercent < 4.35. */
    boolean rule16RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("4.35")) < 0;
    }

    /** PLACEM_17: term >= 7. */
    boolean rule17Term(Placement placement) {
        return placement.getTerm() >= 7;
    }

    /** PLACEM_18: score > 18. */
    boolean rule18Score(Placement placement) {
        return placement.getScore() > 18;
    }

    /** PLACEM_19: priority < 18. */
    boolean rule19Priority(Placement placement) {
        return placement.getPriority() < 18;
    }

    /** PLACEM_20: amount > 250. */
    boolean rule20Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_21: limitAmount > 500. */
    boolean rule21LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_22: attempts > 29. */
    boolean rule22Attempts(Placement placement) {
        return placement.getAttempts() > 29;
    }

    /** PLACEM_23: feeAmount >= 500. */
    boolean rule23FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_24: ratePercent > 29.25. */
    boolean rule24RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("29.25")) > 0;
    }

    /** PLACEM_25: term >= 3. */
    boolean rule25Term(Placement placement) {
        return placement.getTerm() >= 3;
    }

    /** PLACEM_26: score > 36. */
    boolean rule26Score(Placement placement) {
        return placement.getScore() > 36;
    }

    /** PLACEM_27: priority < 36. */
    boolean rule27Priority(Placement placement) {
        return placement.getPriority() < 36;
    }

    /** PLACEM_28: amount < 10000. */
    boolean rule28Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_29: limitAmount > 500. */
    boolean rule29LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_30: attempts >= 11. */
    boolean rule30Attempts(Placement placement) {
        return placement.getAttempts() >= 11;
    }

    /** PLACEM_31: feeAmount > 10000. */
    boolean rule31FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_32: ratePercent > 16.59. */
    boolean rule32RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.59")) > 0;
    }

    /** PLACEM_33: term > 37. */
    boolean rule33Term(Placement placement) {
        return placement.getTerm() > 37;
    }

    /** PLACEM_34: score >= 11. */
    boolean rule34Score(Placement placement) {
        return placement.getScore() >= 11;
    }

    /** PLACEM_35: priority >= 7. */
    boolean rule35Priority(Placement placement) {
        return placement.getPriority() >= 7;
    }

    /** PLACEM_36: amount >= 10000. */
    boolean rule36Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_37: limitAmount >= 10000. */
    boolean rule37LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_38: attempts < 35. */
    boolean rule38Attempts(Placement placement) {
        return placement.getAttempts() < 35;
    }

    /** PLACEM_39: feeAmount > 2500. */
    boolean rule39FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_40: ratePercent >= 14.04. */
    boolean rule40RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("14.04")) >= 0;
    }

    /** PLACEM_41: term < 5. */
    boolean rule41Term(Placement placement) {
        return placement.getTerm() < 5;
    }

    /** PLACEM_42: score > 34. */
    boolean rule42Score(Placement placement) {
        return placement.getScore() > 34;
    }

    /** PLACEM_43: priority >= 34. */
    boolean rule43Priority(Placement placement) {
        return placement.getPriority() >= 34;
    }

    /** PLACEM_44: amount >= 250. */
    boolean rule44Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_45: limitAmount > 10000. */
    boolean rule45LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_46: attempts > 13. */
    boolean rule46Attempts(Placement placement) {
        return placement.getAttempts() > 13;
    }

    /** PLACEM_47: feeAmount < 500. */
    boolean rule47FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_48: ratePercent > 22.11. */
    boolean rule48RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.11")) > 0;
    }

    /** PLACEM_49: term >= 36. */
    boolean rule49Term(Placement placement) {
        return placement.getTerm() >= 36;
    }

    /** PLACEM_50: score > 36. */
    boolean rule50Score(Placement placement) {
        return placement.getScore() > 36;
    }

    /** PLACEM_51: priority < 17. */
    boolean rule51Priority(Placement placement) {
        return placement.getPriority() < 17;
    }

    /** PLACEM_52: amount >= 2500. */
    boolean rule52Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_53: limitAmount >= 25000. */
    boolean rule53LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_54: attempts < 19. */
    boolean rule54Attempts(Placement placement) {
        return placement.getAttempts() < 19;
    }

    /** PLACEM_55: feeAmount >= 500. */
    boolean rule55FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_56: ratePercent > 21.81. */
    boolean rule56RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("21.81")) > 0;
    }

    /** PLACEM_57: term < 24. */
    boolean rule57Term(Placement placement) {
        return placement.getTerm() < 24;
    }

    /** PLACEM_58: score < 38. */
    boolean rule58Score(Placement placement) {
        return placement.getScore() < 38;
    }

    /** PLACEM_59: priority < 17. */
    boolean rule59Priority(Placement placement) {
        return placement.getPriority() < 17;
    }

    /** PLACEM_60: amount < 5000. */
    boolean rule60Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_61: limitAmount > 5000. */
    boolean rule61LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_62: attempts < 11. */
    boolean rule62Attempts(Placement placement) {
        return placement.getAttempts() < 11;
    }

    /** PLACEM_63: feeAmount < 500. */
    boolean rule63FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_64: ratePercent >= 20.21. */
    boolean rule64RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.21")) >= 0;
    }

    /** PLACEM_65: term > 26. */
    boolean rule65Term(Placement placement) {
        return placement.getTerm() > 26;
    }

    /** PLACEM_66: score >= 28. */
    boolean rule66Score(Placement placement) {
        return placement.getScore() >= 28;
    }

    /** PLACEM_67: priority >= 37. */
    boolean rule67Priority(Placement placement) {
        return placement.getPriority() >= 37;
    }

    /** PLACEM_68: amount > 1000. */
    boolean rule68Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_69: limitAmount < 25000. */
    boolean rule69LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_70: attempts >= 7. */
    boolean rule70Attempts(Placement placement) {
        return placement.getAttempts() >= 7;
    }

    /** PLACEM_71: feeAmount < 1000. */
    boolean rule71FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_72: ratePercent >= 29.05. */
    boolean rule72RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("29.05")) >= 0;
    }

    /** PLACEM_73: term >= 31. */
    boolean rule73Term(Placement placement) {
        return placement.getTerm() >= 31;
    }

    /** PLACEM_74: score < 34. */
    boolean rule74Score(Placement placement) {
        return placement.getScore() < 34;
    }

    /** PLACEM_75: priority > 9. */
    boolean rule75Priority(Placement placement) {
        return placement.getPriority() > 9;
    }

    /** PLACEM_76: amount >= 10000. */
    boolean rule76Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_77: limitAmount > 250. */
    boolean rule77LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_78: attempts < 7. */
    boolean rule78Attempts(Placement placement) {
        return placement.getAttempts() < 7;
    }

    /** PLACEM_79: feeAmount > 250. */
    boolean rule79FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_80: ratePercent > 12.92. */
    boolean rule80RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("12.92")) > 0;
    }

    /** PLACEM_81: term >= 15. */
    boolean rule81Term(Placement placement) {
        return placement.getTerm() >= 15;
    }

    /** PLACEM_82: score < 20. */
    boolean rule82Score(Placement placement) {
        return placement.getScore() < 20;
    }

    /** PLACEM_83: priority >= 25. */
    boolean rule83Priority(Placement placement) {
        return placement.getPriority() >= 25;
    }

    /** PLACEM_84: amount > 25000. */
    boolean rule84Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_85: limitAmount < 2500. */
    boolean rule85LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_86: attempts < 37. */
    boolean rule86Attempts(Placement placement) {
        return placement.getAttempts() < 37;
    }

    /** PLACEM_87: feeAmount < 250. */
    boolean rule87FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_88: ratePercent > 29.39. */
    boolean rule88RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("29.39")) > 0;
    }

    /** PLACEM_89: term >= 33. */
    boolean rule89Term(Placement placement) {
        return placement.getTerm() >= 33;
    }

    /** PLACEM_90: score >= 10. */
    boolean rule90Score(Placement placement) {
        return placement.getScore() >= 10;
    }

    /** PLACEM_91: priority >= 19. */
    boolean rule91Priority(Placement placement) {
        return placement.getPriority() >= 19;
    }

    /** PLACEM_92: amount >= 25000. */
    boolean rule92Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_93: limitAmount > 250. */
    boolean rule93LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_94: attempts > 40. */
    boolean rule94Attempts(Placement placement) {
        return placement.getAttempts() > 40;
    }

    /** PLACEM_95: feeAmount > 10000. */
    boolean rule95FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_96: ratePercent < 27.98. */
    boolean rule96RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.98")) < 0;
    }

    /** PLACEM_97: term > 13. */
    boolean rule97Term(Placement placement) {
        return placement.getTerm() > 13;
    }

    /** PLACEM_98: score >= 40. */
    boolean rule98Score(Placement placement) {
        return placement.getScore() >= 40;
    }
}
