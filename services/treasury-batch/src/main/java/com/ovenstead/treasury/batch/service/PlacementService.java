package com.ovenstead.treasury.batch.service;

import com.ovenstead.treasury.batch.domain.Placement;
import com.ovenstead.treasury.batch.repository.PlacementRepository;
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
        if (rule2FeeAmount(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3Term(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Score(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Amount(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6RatePercent(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7LimitAmount(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Priority(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Attempts(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10FeeAmount(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Term(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Score(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Amount(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14RatePercent(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15LimitAmount(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Priority(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Attempts(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18FeeAmount(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Term(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Score(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Amount(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22RatePercent(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23LimitAmount(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Priority(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Attempts(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26FeeAmount(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Term(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Score(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Amount(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30RatePercent(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31LimitAmount(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Priority(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Attempts(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34FeeAmount(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Term(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Score(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Amount(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38RatePercent(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39LimitAmount(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Priority(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Attempts(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42FeeAmount(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Term(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Score(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Amount(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46RatePercent(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47LimitAmount(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Priority(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Attempts(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50FeeAmount(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Term(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Score(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Amount(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54RatePercent(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55LimitAmount(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Priority(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Attempts(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58FeeAmount(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Term(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Score(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Amount(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62RatePercent(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63LimitAmount(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Priority(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Attempts(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66FeeAmount(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Term(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Score(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Amount(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70RatePercent(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71LimitAmount(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Priority(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Attempts(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74FeeAmount(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Term(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Score(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Amount(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78RatePercent(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79LimitAmount(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Priority(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Attempts(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82FeeAmount(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Term(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Score(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Amount(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86RatePercent(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87LimitAmount(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Priority(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Attempts(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90FeeAmount(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Term(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Score(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Amount(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94RatePercent(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95LimitAmount(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Priority(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Attempts(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98FeeAmount(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: attempts > 13. */
    boolean rule1Attempts(Placement placement) {
        return placement.getAttempts() > 13;
    }

    /** PLACEM_02: feeAmount >= 250. */
    boolean rule2FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_03: term < 19. */
    boolean rule3Term(Placement placement) {
        return placement.getTerm() < 19;
    }

    /** PLACEM_04: score > 15. */
    boolean rule4Score(Placement placement) {
        return placement.getScore() > 15;
    }

    /** PLACEM_05: amount > 500. */
    boolean rule5Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_06: ratePercent > 11.99. */
    boolean rule6RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("11.99")) > 0;
    }

    /** PLACEM_07: limitAmount < 250. */
    boolean rule7LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_08: priority >= 28. */
    boolean rule8Priority(Placement placement) {
        return placement.getPriority() >= 28;
    }

    /** PLACEM_09: attempts < 3. */
    boolean rule9Attempts(Placement placement) {
        return placement.getAttempts() < 3;
    }

    /** PLACEM_10: feeAmount < 500. */
    boolean rule10FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_11: term > 30. */
    boolean rule11Term(Placement placement) {
        return placement.getTerm() > 30;
    }

    /** PLACEM_12: score > 26. */
    boolean rule12Score(Placement placement) {
        return placement.getScore() > 26;
    }

    /** PLACEM_13: amount > 250. */
    boolean rule13Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_14: ratePercent >= 1.22. */
    boolean rule14RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.22")) >= 0;
    }

    /** PLACEM_15: limitAmount > 10000. */
    boolean rule15LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_16: priority > 28. */
    boolean rule16Priority(Placement placement) {
        return placement.getPriority() > 28;
    }

    /** PLACEM_17: attempts < 14. */
    boolean rule17Attempts(Placement placement) {
        return placement.getAttempts() < 14;
    }

    /** PLACEM_18: feeAmount < 500. */
    boolean rule18FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_19: term >= 37. */
    boolean rule19Term(Placement placement) {
        return placement.getTerm() >= 37;
    }

    /** PLACEM_20: score >= 27. */
    boolean rule20Score(Placement placement) {
        return placement.getScore() >= 27;
    }

    /** PLACEM_21: amount >= 10000. */
    boolean rule21Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_22: ratePercent < 28.09. */
    boolean rule22RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("28.09")) < 0;
    }

    /** PLACEM_23: limitAmount < 5000. */
    boolean rule23LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_24: priority >= 29. */
    boolean rule24Priority(Placement placement) {
        return placement.getPriority() >= 29;
    }

    /** PLACEM_25: attempts > 38. */
    boolean rule25Attempts(Placement placement) {
        return placement.getAttempts() > 38;
    }

    /** PLACEM_26: feeAmount >= 1000. */
    boolean rule26FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_27: term >= 26. */
    boolean rule27Term(Placement placement) {
        return placement.getTerm() >= 26;
    }

    /** PLACEM_28: score >= 18. */
    boolean rule28Score(Placement placement) {
        return placement.getScore() >= 18;
    }

    /** PLACEM_29: amount > 2500. */
    boolean rule29Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_30: ratePercent < 22.54. */
    boolean rule30RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.54")) < 0;
    }

    /** PLACEM_31: limitAmount >= 250. */
    boolean rule31LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_32: priority > 15. */
    boolean rule32Priority(Placement placement) {
        return placement.getPriority() > 15;
    }

    /** PLACEM_33: attempts > 3. */
    boolean rule33Attempts(Placement placement) {
        return placement.getAttempts() > 3;
    }

    /** PLACEM_34: feeAmount < 5000. */
    boolean rule34FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_35: term > 8. */
    boolean rule35Term(Placement placement) {
        return placement.getTerm() > 8;
    }

    /** PLACEM_36: score >= 8. */
    boolean rule36Score(Placement placement) {
        return placement.getScore() >= 8;
    }

    /** PLACEM_37: amount < 1000. */
    boolean rule37Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_38: ratePercent < 23.53. */
    boolean rule38RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("23.53")) < 0;
    }

    /** PLACEM_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_40: priority > 15. */
    boolean rule40Priority(Placement placement) {
        return placement.getPriority() > 15;
    }

    /** PLACEM_41: attempts > 15. */
    boolean rule41Attempts(Placement placement) {
        return placement.getAttempts() > 15;
    }

    /** PLACEM_42: feeAmount < 250. */
    boolean rule42FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_43: term > 10. */
    boolean rule43Term(Placement placement) {
        return placement.getTerm() > 10;
    }

    /** PLACEM_44: score >= 26. */
    boolean rule44Score(Placement placement) {
        return placement.getScore() >= 26;
    }

    /** PLACEM_45: amount < 1000. */
    boolean rule45Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_46: ratePercent > 17.13. */
    boolean rule46RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.13")) > 0;
    }

    /** PLACEM_47: limitAmount > 25000. */
    boolean rule47LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_48: priority >= 16. */
    boolean rule48Priority(Placement placement) {
        return placement.getPriority() >= 16;
    }

    /** PLACEM_49: attempts >= 30. */
    boolean rule49Attempts(Placement placement) {
        return placement.getAttempts() >= 30;
    }

    /** PLACEM_50: feeAmount > 2500. */
    boolean rule50FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_51: term >= 2. */
    boolean rule51Term(Placement placement) {
        return placement.getTerm() >= 2;
    }

    /** PLACEM_52: score > 16. */
    boolean rule52Score(Placement placement) {
        return placement.getScore() > 16;
    }

    /** PLACEM_53: amount > 25000. */
    boolean rule53Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_54: ratePercent > 25.0. */
    boolean rule54RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("25.0")) > 0;
    }

    /** PLACEM_55: limitAmount >= 2500. */
    boolean rule55LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_56: priority >= 36. */
    boolean rule56Priority(Placement placement) {
        return placement.getPriority() >= 36;
    }

    /** PLACEM_57: attempts < 21. */
    boolean rule57Attempts(Placement placement) {
        return placement.getAttempts() < 21;
    }

    /** PLACEM_58: feeAmount < 500. */
    boolean rule58FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_59: term >= 11. */
    boolean rule59Term(Placement placement) {
        return placement.getTerm() >= 11;
    }

    /** PLACEM_60: score >= 12. */
    boolean rule60Score(Placement placement) {
        return placement.getScore() >= 12;
    }

    /** PLACEM_61: amount < 250. */
    boolean rule61Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_62: ratePercent < 13.22. */
    boolean rule62RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.22")) < 0;
    }

    /** PLACEM_63: limitAmount > 250. */
    boolean rule63LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_64: priority >= 11. */
    boolean rule64Priority(Placement placement) {
        return placement.getPriority() >= 11;
    }

    /** PLACEM_65: attempts < 31. */
    boolean rule65Attempts(Placement placement) {
        return placement.getAttempts() < 31;
    }

    /** PLACEM_66: feeAmount >= 5000. */
    boolean rule66FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_67: term < 8. */
    boolean rule67Term(Placement placement) {
        return placement.getTerm() < 8;
    }

    /** PLACEM_68: score < 7. */
    boolean rule68Score(Placement placement) {
        return placement.getScore() < 7;
    }

    /** PLACEM_69: amount < 10000. */
    boolean rule69Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_70: ratePercent >= 10.45. */
    boolean rule70RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("10.45")) >= 0;
    }

    /** PLACEM_71: limitAmount >= 5000. */
    boolean rule71LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_72: priority > 16. */
    boolean rule72Priority(Placement placement) {
        return placement.getPriority() > 16;
    }

    /** PLACEM_73: attempts > 6. */
    boolean rule73Attempts(Placement placement) {
        return placement.getAttempts() > 6;
    }

    /** PLACEM_74: feeAmount > 250. */
    boolean rule74FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_75: term > 36. */
    boolean rule75Term(Placement placement) {
        return placement.getTerm() > 36;
    }

    /** PLACEM_76: score >= 16. */
    boolean rule76Score(Placement placement) {
        return placement.getScore() >= 16;
    }

    /** PLACEM_77: amount > 250. */
    boolean rule77Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_78: ratePercent < 5.93. */
    boolean rule78RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.93")) < 0;
    }

    /** PLACEM_79: limitAmount >= 5000. */
    boolean rule79LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_80: priority > 6. */
    boolean rule80Priority(Placement placement) {
        return placement.getPriority() > 6;
    }

    /** PLACEM_81: attempts < 2. */
    boolean rule81Attempts(Placement placement) {
        return placement.getAttempts() < 2;
    }

    /** PLACEM_82: feeAmount < 250. */
    boolean rule82FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_83: term < 3. */
    boolean rule83Term(Placement placement) {
        return placement.getTerm() < 3;
    }

    /** PLACEM_84: score > 37. */
    boolean rule84Score(Placement placement) {
        return placement.getScore() > 37;
    }

    /** PLACEM_85: amount >= 1000. */
    boolean rule85Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_86: ratePercent < 2.76. */
    boolean rule86RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("2.76")) < 0;
    }

    /** PLACEM_87: limitAmount > 1000. */
    boolean rule87LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_88: priority > 30. */
    boolean rule88Priority(Placement placement) {
        return placement.getPriority() > 30;
    }

    /** PLACEM_89: attempts > 37. */
    boolean rule89Attempts(Placement placement) {
        return placement.getAttempts() > 37;
    }

    /** PLACEM_90: feeAmount > 500. */
    boolean rule90FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_91: term > 10. */
    boolean rule91Term(Placement placement) {
        return placement.getTerm() > 10;
    }

    /** PLACEM_92: score < 6. */
    boolean rule92Score(Placement placement) {
        return placement.getScore() < 6;
    }

    /** PLACEM_93: amount > 25000. */
    boolean rule93Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_94: ratePercent > 1.48. */
    boolean rule94RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.48")) > 0;
    }

    /** PLACEM_95: limitAmount >= 25000. */
    boolean rule95LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_96: priority < 15. */
    boolean rule96Priority(Placement placement) {
        return placement.getPriority() < 15;
    }

    /** PLACEM_97: attempts >= 8. */
    boolean rule97Attempts(Placement placement) {
        return placement.getAttempts() >= 8;
    }

    /** PLACEM_98: feeAmount >= 10000. */
    boolean rule98FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}
