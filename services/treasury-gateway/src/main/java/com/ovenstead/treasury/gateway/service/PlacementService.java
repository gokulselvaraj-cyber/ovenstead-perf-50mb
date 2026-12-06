package com.ovenstead.treasury.gateway.service;

import com.ovenstead.treasury.gateway.domain.Placement;
import com.ovenstead.treasury.gateway.repository.PlacementRepository;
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
        if (rule1Attempts(placement)) {
            problems.add("PLACEM_01");
        }
        if (rule2Term(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3FeeAmount(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Priority(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5RatePercent(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6LimitAmount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Amount(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Score(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Attempts(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Term(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11FeeAmount(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Priority(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13RatePercent(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14LimitAmount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Amount(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Score(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Attempts(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Term(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19FeeAmount(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Priority(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21RatePercent(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22LimitAmount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Amount(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Score(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Attempts(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Term(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27FeeAmount(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Priority(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29RatePercent(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30LimitAmount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Amount(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Score(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Attempts(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Term(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35FeeAmount(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Priority(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37RatePercent(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38LimitAmount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Amount(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Score(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Attempts(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Term(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43FeeAmount(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Priority(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45RatePercent(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46LimitAmount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Amount(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Score(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Attempts(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Term(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51FeeAmount(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Priority(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53RatePercent(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54LimitAmount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Amount(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Score(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Attempts(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Term(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59FeeAmount(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Priority(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61RatePercent(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62LimitAmount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Amount(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Score(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Attempts(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Term(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67FeeAmount(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Priority(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69RatePercent(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70LimitAmount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Amount(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Score(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Attempts(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Term(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75FeeAmount(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Priority(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77RatePercent(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78LimitAmount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Amount(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Score(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Attempts(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Term(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83FeeAmount(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Priority(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85RatePercent(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86LimitAmount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Amount(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Score(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Attempts(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Term(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91FeeAmount(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Priority(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93RatePercent(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94LimitAmount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Amount(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Score(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Attempts(placement)) {
            problems.add("PLACEM_97");
        }
        return problems;
    }

    /** PLACEM_01: attempts > 34. */
    boolean rule1Attempts(Placement placement) {
        return placement.getAttempts() > 34;
    }

    /** PLACEM_02: term >= 12. */
    boolean rule2Term(Placement placement) {
        return placement.getTerm() >= 12;
    }

    /** PLACEM_03: feeAmount < 10000. */
    boolean rule3FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_04: priority >= 39. */
    boolean rule4Priority(Placement placement) {
        return placement.getPriority() >= 39;
    }

    /** PLACEM_05: ratePercent >= 13.22. */
    boolean rule5RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.22")) >= 0;
    }

    /** PLACEM_06: limitAmount > 5000. */
    boolean rule6LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_07: amount >= 10000. */
    boolean rule7Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_08: score < 6. */
    boolean rule8Score(Placement placement) {
        return placement.getScore() < 6;
    }

    /** PLACEM_09: attempts >= 9. */
    boolean rule9Attempts(Placement placement) {
        return placement.getAttempts() >= 9;
    }

    /** PLACEM_10: term >= 4. */
    boolean rule10Term(Placement placement) {
        return placement.getTerm() >= 4;
    }

    /** PLACEM_11: feeAmount >= 10000. */
    boolean rule11FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_12: priority > 15. */
    boolean rule12Priority(Placement placement) {
        return placement.getPriority() > 15;
    }

    /** PLACEM_13: ratePercent >= 14.13. */
    boolean rule13RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("14.13")) >= 0;
    }

    /** PLACEM_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_15: amount >= 1000. */
    boolean rule15Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_16: score >= 21. */
    boolean rule16Score(Placement placement) {
        return placement.getScore() >= 21;
    }

    /** PLACEM_17: attempts < 2. */
    boolean rule17Attempts(Placement placement) {
        return placement.getAttempts() < 2;
    }

    /** PLACEM_18: term > 8. */
    boolean rule18Term(Placement placement) {
        return placement.getTerm() > 8;
    }

    /** PLACEM_19: feeAmount >= 500. */
    boolean rule19FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_20: priority >= 28. */
    boolean rule20Priority(Placement placement) {
        return placement.getPriority() >= 28;
    }

    /** PLACEM_21: ratePercent >= 13.32. */
    boolean rule21RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.32")) >= 0;
    }

    /** PLACEM_22: limitAmount < 5000. */
    boolean rule22LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_23: amount > 1000. */
    boolean rule23Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_24: score > 14. */
    boolean rule24Score(Placement placement) {
        return placement.getScore() > 14;
    }

    /** PLACEM_25: attempts < 32. */
    boolean rule25Attempts(Placement placement) {
        return placement.getAttempts() < 32;
    }

    /** PLACEM_26: term < 24. */
    boolean rule26Term(Placement placement) {
        return placement.getTerm() < 24;
    }

    /** PLACEM_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_28: priority < 2. */
    boolean rule28Priority(Placement placement) {
        return placement.getPriority() < 2;
    }

    /** PLACEM_29: ratePercent > 14.42. */
    boolean rule29RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("14.42")) > 0;
    }

    /** PLACEM_30: limitAmount >= 25000. */
    boolean rule30LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_31: amount >= 1000. */
    boolean rule31Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_32: score < 40. */
    boolean rule32Score(Placement placement) {
        return placement.getScore() < 40;
    }

    /** PLACEM_33: attempts > 4. */
    boolean rule33Attempts(Placement placement) {
        return placement.getAttempts() > 4;
    }

    /** PLACEM_34: term >= 37. */
    boolean rule34Term(Placement placement) {
        return placement.getTerm() >= 37;
    }

    /** PLACEM_35: feeAmount > 1000. */
    boolean rule35FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_36: priority < 34. */
    boolean rule36Priority(Placement placement) {
        return placement.getPriority() < 34;
    }

    /** PLACEM_37: ratePercent >= 29.35. */
    boolean rule37RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("29.35")) >= 0;
    }

    /** PLACEM_38: limitAmount > 1000. */
    boolean rule38LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_39: amount > 1000. */
    boolean rule39Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_40: score > 24. */
    boolean rule40Score(Placement placement) {
        return placement.getScore() > 24;
    }

    /** PLACEM_41: attempts > 26. */
    boolean rule41Attempts(Placement placement) {
        return placement.getAttempts() > 26;
    }

    /** PLACEM_42: term >= 30. */
    boolean rule42Term(Placement placement) {
        return placement.getTerm() >= 30;
    }

    /** PLACEM_43: feeAmount > 1000. */
    boolean rule43FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_44: priority >= 29. */
    boolean rule44Priority(Placement placement) {
        return placement.getPriority() >= 29;
    }

    /** PLACEM_45: ratePercent >= 20.93. */
    boolean rule45RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.93")) >= 0;
    }

    /** PLACEM_46: limitAmount > 250. */
    boolean rule46LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_47: amount > 250. */
    boolean rule47Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_48: score >= 22. */
    boolean rule48Score(Placement placement) {
        return placement.getScore() >= 22;
    }

    /** PLACEM_49: attempts >= 36. */
    boolean rule49Attempts(Placement placement) {
        return placement.getAttempts() >= 36;
    }

    /** PLACEM_50: term < 11. */
    boolean rule50Term(Placement placement) {
        return placement.getTerm() < 11;
    }

    /** PLACEM_51: feeAmount >= 2500. */
    boolean rule51FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_52: priority >= 19. */
    boolean rule52Priority(Placement placement) {
        return placement.getPriority() >= 19;
    }

    /** PLACEM_53: ratePercent > 20.43. */
    boolean rule53RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.43")) > 0;
    }

    /** PLACEM_54: limitAmount > 250. */
    boolean rule54LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_55: amount >= 2500. */
    boolean rule55Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_56: score < 8. */
    boolean rule56Score(Placement placement) {
        return placement.getScore() < 8;
    }

    /** PLACEM_57: attempts > 26. */
    boolean rule57Attempts(Placement placement) {
        return placement.getAttempts() > 26;
    }

    /** PLACEM_58: term > 29. */
    boolean rule58Term(Placement placement) {
        return placement.getTerm() > 29;
    }

    /** PLACEM_59: feeAmount < 5000. */
    boolean rule59FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_60: priority > 36. */
    boolean rule60Priority(Placement placement) {
        return placement.getPriority() > 36;
    }

    /** PLACEM_61: ratePercent >= 24.57. */
    boolean rule61RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("24.57")) >= 0;
    }

    /** PLACEM_62: limitAmount > 25000. */
    boolean rule62LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_63: amount >= 250. */
    boolean rule63Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_64: score > 11. */
    boolean rule64Score(Placement placement) {
        return placement.getScore() > 11;
    }

    /** PLACEM_65: attempts < 10. */
    boolean rule65Attempts(Placement placement) {
        return placement.getAttempts() < 10;
    }

    /** PLACEM_66: term >= 29. */
    boolean rule66Term(Placement placement) {
        return placement.getTerm() >= 29;
    }

    /** PLACEM_67: feeAmount >= 500. */
    boolean rule67FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_68: priority > 12. */
    boolean rule68Priority(Placement placement) {
        return placement.getPriority() > 12;
    }

    /** PLACEM_69: ratePercent < 17.25. */
    boolean rule69RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.25")) < 0;
    }

    /** PLACEM_70: limitAmount < 10000. */
    boolean rule70LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_71: amount >= 1000. */
    boolean rule71Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_72: score < 36. */
    boolean rule72Score(Placement placement) {
        return placement.getScore() < 36;
    }

    /** PLACEM_73: attempts >= 28. */
    boolean rule73Attempts(Placement placement) {
        return placement.getAttempts() >= 28;
    }

    /** PLACEM_74: term >= 36. */
    boolean rule74Term(Placement placement) {
        return placement.getTerm() >= 36;
    }

    /** PLACEM_75: feeAmount < 1000. */
    boolean rule75FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_76: priority >= 31. */
    boolean rule76Priority(Placement placement) {
        return placement.getPriority() >= 31;
    }

    /** PLACEM_77: ratePercent > 20.28. */
    boolean rule77RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.28")) > 0;
    }

    /** PLACEM_78: limitAmount < 1000. */
    boolean rule78LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_79: amount > 1000. */
    boolean rule79Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_80: score >= 25. */
    boolean rule80Score(Placement placement) {
        return placement.getScore() >= 25;
    }

    /** PLACEM_81: attempts < 20. */
    boolean rule81Attempts(Placement placement) {
        return placement.getAttempts() < 20;
    }

    /** PLACEM_82: term > 11. */
    boolean rule82Term(Placement placement) {
        return placement.getTerm() > 11;
    }

    /** PLACEM_83: feeAmount >= 1000. */
    boolean rule83FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_84: priority < 39. */
    boolean rule84Priority(Placement placement) {
        return placement.getPriority() < 39;
    }

    /** PLACEM_85: ratePercent >= 1.77. */
    boolean rule85RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.77")) >= 0;
    }

    /** PLACEM_86: limitAmount >= 500. */
    boolean rule86LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_87: amount < 2500. */
    boolean rule87Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_88: score < 38. */
    boolean rule88Score(Placement placement) {
        return placement.getScore() < 38;
    }

    /** PLACEM_89: attempts > 8. */
    boolean rule89Attempts(Placement placement) {
        return placement.getAttempts() > 8;
    }

    /** PLACEM_90: term >= 39. */
    boolean rule90Term(Placement placement) {
        return placement.getTerm() >= 39;
    }

    /** PLACEM_91: feeAmount >= 25000. */
    boolean rule91FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_92: priority > 31. */
    boolean rule92Priority(Placement placement) {
        return placement.getPriority() > 31;
    }

    /** PLACEM_93: ratePercent >= 7.12. */
    boolean rule93RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("7.12")) >= 0;
    }

    /** PLACEM_94: limitAmount > 10000. */
    boolean rule94LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_95: amount >= 1000. */
    boolean rule95Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_96: score < 5. */
    boolean rule96Score(Placement placement) {
        return placement.getScore() < 5;
    }

    /** PLACEM_97: attempts < 16. */
    boolean rule97Attempts(Placement placement) {
        return placement.getAttempts() < 16;
    }
}
