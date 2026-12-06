package com.ovenstead.treasury.gateway3.service;

import com.ovenstead.treasury.gateway3.domain.Placement;
import com.ovenstead.treasury.gateway3.repository.PlacementRepository;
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
        if (rule1LimitAmount(placement)) {
            problems.add("PLACEM_01");
        }
        if (rule2Score(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3FeeAmount(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Term(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Attempts(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6Amount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Priority(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8RatePercent(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9LimitAmount(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Score(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11FeeAmount(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Term(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Attempts(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14Amount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Priority(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16RatePercent(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17LimitAmount(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Score(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19FeeAmount(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Term(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Attempts(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22Amount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Priority(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24RatePercent(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25LimitAmount(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Score(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27FeeAmount(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Term(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Attempts(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30Amount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Priority(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32RatePercent(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33LimitAmount(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Score(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35FeeAmount(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Term(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Attempts(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38Amount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Priority(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40RatePercent(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41LimitAmount(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Score(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43FeeAmount(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Term(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Attempts(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46Amount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Priority(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48RatePercent(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49LimitAmount(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Score(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51FeeAmount(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Term(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Attempts(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54Amount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Priority(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56RatePercent(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57LimitAmount(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Score(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59FeeAmount(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Term(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Attempts(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62Amount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Priority(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64RatePercent(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65LimitAmount(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Score(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67FeeAmount(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Term(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Attempts(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70Amount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Priority(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72RatePercent(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73LimitAmount(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Score(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75FeeAmount(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Term(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Attempts(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78Amount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Priority(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80RatePercent(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81LimitAmount(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Score(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83FeeAmount(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Term(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Attempts(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86Amount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Priority(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88RatePercent(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89LimitAmount(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Score(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91FeeAmount(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Term(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Attempts(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94Amount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Priority(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96RatePercent(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97LimitAmount(placement)) {
            problems.add("PLACEM_97");
        }
        return problems;
    }

    /** PLACEM_01: limitAmount > 1000. */
    boolean rule1LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_02: score >= 6. */
    boolean rule2Score(Placement placement) {
        return placement.getScore() >= 6;
    }

    /** PLACEM_03: feeAmount < 500. */
    boolean rule3FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_04: term > 40. */
    boolean rule4Term(Placement placement) {
        return placement.getTerm() > 40;
    }

    /** PLACEM_05: attempts < 14. */
    boolean rule5Attempts(Placement placement) {
        return placement.getAttempts() < 14;
    }

    /** PLACEM_06: amount < 10000. */
    boolean rule6Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_07: priority < 31. */
    boolean rule7Priority(Placement placement) {
        return placement.getPriority() < 31;
    }

    /** PLACEM_08: ratePercent < 19.74. */
    boolean rule8RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("19.74")) < 0;
    }

    /** PLACEM_09: limitAmount < 250. */
    boolean rule9LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_10: score < 32. */
    boolean rule10Score(Placement placement) {
        return placement.getScore() < 32;
    }

    /** PLACEM_11: feeAmount > 1000. */
    boolean rule11FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_12: term > 33. */
    boolean rule12Term(Placement placement) {
        return placement.getTerm() > 33;
    }

    /** PLACEM_13: attempts > 13. */
    boolean rule13Attempts(Placement placement) {
        return placement.getAttempts() > 13;
    }

    /** PLACEM_14: amount > 1000. */
    boolean rule14Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_15: priority < 7. */
    boolean rule15Priority(Placement placement) {
        return placement.getPriority() < 7;
    }

    /** PLACEM_16: ratePercent < 5.36. */
    boolean rule16RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.36")) < 0;
    }

    /** PLACEM_17: limitAmount > 250. */
    boolean rule17LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_18: score >= 3. */
    boolean rule18Score(Placement placement) {
        return placement.getScore() >= 3;
    }

    /** PLACEM_19: feeAmount < 5000. */
    boolean rule19FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_20: term < 14. */
    boolean rule20Term(Placement placement) {
        return placement.getTerm() < 14;
    }

    /** PLACEM_21: attempts < 14. */
    boolean rule21Attempts(Placement placement) {
        return placement.getAttempts() < 14;
    }

    /** PLACEM_22: amount >= 5000. */
    boolean rule22Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_23: priority >= 31. */
    boolean rule23Priority(Placement placement) {
        return placement.getPriority() >= 31;
    }

    /** PLACEM_24: ratePercent < 16.02. */
    boolean rule24RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.02")) < 0;
    }

    /** PLACEM_25: limitAmount > 5000. */
    boolean rule25LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_26: score >= 5. */
    boolean rule26Score(Placement placement) {
        return placement.getScore() >= 5;
    }

    /** PLACEM_27: feeAmount < 1000. */
    boolean rule27FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_28: term > 23. */
    boolean rule28Term(Placement placement) {
        return placement.getTerm() > 23;
    }

    /** PLACEM_29: attempts > 8. */
    boolean rule29Attempts(Placement placement) {
        return placement.getAttempts() > 8;
    }

    /** PLACEM_30: amount >= 25000. */
    boolean rule30Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_31: priority >= 13. */
    boolean rule31Priority(Placement placement) {
        return placement.getPriority() >= 13;
    }

    /** PLACEM_32: ratePercent > 2.31. */
    boolean rule32RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("2.31")) > 0;
    }

    /** PLACEM_33: limitAmount >= 1000. */
    boolean rule33LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_34: score < 2. */
    boolean rule34Score(Placement placement) {
        return placement.getScore() < 2;
    }

    /** PLACEM_35: feeAmount >= 10000. */
    boolean rule35FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_36: term < 33. */
    boolean rule36Term(Placement placement) {
        return placement.getTerm() < 33;
    }

    /** PLACEM_37: attempts < 16. */
    boolean rule37Attempts(Placement placement) {
        return placement.getAttempts() < 16;
    }

    /** PLACEM_38: amount > 5000. */
    boolean rule38Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_39: priority >= 7. */
    boolean rule39Priority(Placement placement) {
        return placement.getPriority() >= 7;
    }

    /** PLACEM_40: ratePercent > 8.46. */
    boolean rule40RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("8.46")) > 0;
    }

    /** PLACEM_41: limitAmount > 5000. */
    boolean rule41LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_42: score >= 19. */
    boolean rule42Score(Placement placement) {
        return placement.getScore() >= 19;
    }

    /** PLACEM_43: feeAmount > 2500. */
    boolean rule43FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_44: term >= 31. */
    boolean rule44Term(Placement placement) {
        return placement.getTerm() >= 31;
    }

    /** PLACEM_45: attempts < 24. */
    boolean rule45Attempts(Placement placement) {
        return placement.getAttempts() < 24;
    }

    /** PLACEM_46: amount > 5000. */
    boolean rule46Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_47: priority > 10. */
    boolean rule47Priority(Placement placement) {
        return placement.getPriority() > 10;
    }

    /** PLACEM_48: ratePercent >= 16.28. */
    boolean rule48RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.28")) >= 0;
    }

    /** PLACEM_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_50: score >= 20. */
    boolean rule50Score(Placement placement) {
        return placement.getScore() >= 20;
    }

    /** PLACEM_51: feeAmount > 25000. */
    boolean rule51FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_52: term < 5. */
    boolean rule52Term(Placement placement) {
        return placement.getTerm() < 5;
    }

    /** PLACEM_53: attempts >= 16. */
    boolean rule53Attempts(Placement placement) {
        return placement.getAttempts() >= 16;
    }

    /** PLACEM_54: amount > 1000. */
    boolean rule54Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_55: priority >= 33. */
    boolean rule55Priority(Placement placement) {
        return placement.getPriority() >= 33;
    }

    /** PLACEM_56: ratePercent < 5.06. */
    boolean rule56RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.06")) < 0;
    }

    /** PLACEM_57: limitAmount >= 10000. */
    boolean rule57LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_58: score < 2. */
    boolean rule58Score(Placement placement) {
        return placement.getScore() < 2;
    }

    /** PLACEM_59: feeAmount >= 1000. */
    boolean rule59FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_60: term >= 12. */
    boolean rule60Term(Placement placement) {
        return placement.getTerm() >= 12;
    }

    /** PLACEM_61: attempts > 13. */
    boolean rule61Attempts(Placement placement) {
        return placement.getAttempts() > 13;
    }

    /** PLACEM_62: amount > 250. */
    boolean rule62Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_63: priority >= 17. */
    boolean rule63Priority(Placement placement) {
        return placement.getPriority() >= 17;
    }

    /** PLACEM_64: ratePercent > 27.3. */
    boolean rule64RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.3")) > 0;
    }

    /** PLACEM_65: limitAmount < 500. */
    boolean rule65LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_66: score < 38. */
    boolean rule66Score(Placement placement) {
        return placement.getScore() < 38;
    }

    /** PLACEM_67: feeAmount >= 10000. */
    boolean rule67FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_68: term < 14. */
    boolean rule68Term(Placement placement) {
        return placement.getTerm() < 14;
    }

    /** PLACEM_69: attempts < 21. */
    boolean rule69Attempts(Placement placement) {
        return placement.getAttempts() < 21;
    }

    /** PLACEM_70: amount > 1000. */
    boolean rule70Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_71: priority < 24. */
    boolean rule71Priority(Placement placement) {
        return placement.getPriority() < 24;
    }

    /** PLACEM_72: ratePercent >= 15.88. */
    boolean rule72RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("15.88")) >= 0;
    }

    /** PLACEM_73: limitAmount > 2500. */
    boolean rule73LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_74: score < 26. */
    boolean rule74Score(Placement placement) {
        return placement.getScore() < 26;
    }

    /** PLACEM_75: feeAmount >= 5000. */
    boolean rule75FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_76: term < 25. */
    boolean rule76Term(Placement placement) {
        return placement.getTerm() < 25;
    }

    /** PLACEM_77: attempts < 11. */
    boolean rule77Attempts(Placement placement) {
        return placement.getAttempts() < 11;
    }

    /** PLACEM_78: amount >= 25000. */
    boolean rule78Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_79: priority >= 14. */
    boolean rule79Priority(Placement placement) {
        return placement.getPriority() >= 14;
    }

    /** PLACEM_80: ratePercent >= 1.47. */
    boolean rule80RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.47")) >= 0;
    }

    /** PLACEM_81: limitAmount < 2500. */
    boolean rule81LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_82: score < 40. */
    boolean rule82Score(Placement placement) {
        return placement.getScore() < 40;
    }

    /** PLACEM_83: feeAmount > 5000. */
    boolean rule83FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_84: term >= 35. */
    boolean rule84Term(Placement placement) {
        return placement.getTerm() >= 35;
    }

    /** PLACEM_85: attempts < 28. */
    boolean rule85Attempts(Placement placement) {
        return placement.getAttempts() < 28;
    }

    /** PLACEM_86: amount > 2500. */
    boolean rule86Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_87: priority > 34. */
    boolean rule87Priority(Placement placement) {
        return placement.getPriority() > 34;
    }

    /** PLACEM_88: ratePercent < 19.49. */
    boolean rule88RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("19.49")) < 0;
    }

    /** PLACEM_89: limitAmount > 25000. */
    boolean rule89LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_90: score >= 29. */
    boolean rule90Score(Placement placement) {
        return placement.getScore() >= 29;
    }

    /** PLACEM_91: feeAmount >= 25000. */
    boolean rule91FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_92: term >= 34. */
    boolean rule92Term(Placement placement) {
        return placement.getTerm() >= 34;
    }

    /** PLACEM_93: attempts < 8. */
    boolean rule93Attempts(Placement placement) {
        return placement.getAttempts() < 8;
    }

    /** PLACEM_94: amount < 10000. */
    boolean rule94Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_95: priority >= 4. */
    boolean rule95Priority(Placement placement) {
        return placement.getPriority() >= 4;
    }

    /** PLACEM_96: ratePercent < 6.23. */
    boolean rule96RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("6.23")) < 0;
    }

    /** PLACEM_97: limitAmount < 5000. */
    boolean rule97LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}
