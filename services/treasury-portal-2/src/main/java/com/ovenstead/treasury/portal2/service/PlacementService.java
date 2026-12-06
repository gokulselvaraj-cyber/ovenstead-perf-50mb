package com.ovenstead.treasury.portal2.service;

import com.ovenstead.treasury.portal2.domain.Placement;
import com.ovenstead.treasury.portal2.repository.PlacementRepository;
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
        if (rule3Term(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Priority(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5LimitAmount(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6RatePercent(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Attempts(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Amount(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9FeeAmount(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Score(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Term(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Priority(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13LimitAmount(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14RatePercent(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Attempts(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Amount(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17FeeAmount(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Score(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Term(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Priority(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21LimitAmount(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22RatePercent(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Attempts(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Amount(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25FeeAmount(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Score(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Term(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Priority(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29LimitAmount(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30RatePercent(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Attempts(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Amount(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33FeeAmount(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Score(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Term(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Priority(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37LimitAmount(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38RatePercent(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Attempts(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Amount(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41FeeAmount(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Score(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Term(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Priority(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45LimitAmount(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46RatePercent(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Attempts(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Amount(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49FeeAmount(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Score(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Term(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Priority(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53LimitAmount(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54RatePercent(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Attempts(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Amount(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57FeeAmount(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Score(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Term(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Priority(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61LimitAmount(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62RatePercent(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Attempts(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Amount(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65FeeAmount(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Score(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Term(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Priority(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69LimitAmount(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70RatePercent(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Attempts(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Amount(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73FeeAmount(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Score(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Term(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Priority(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77LimitAmount(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78RatePercent(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Attempts(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Amount(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81FeeAmount(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Score(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Term(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Priority(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85LimitAmount(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86RatePercent(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Attempts(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Amount(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89FeeAmount(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Score(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Term(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Priority(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93LimitAmount(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94RatePercent(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Attempts(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Amount(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97FeeAmount(placement)) {
            problems.add("PLACEM_97");
        }
        return problems;
    }

    /** PLACEM_01: feeAmount >= 5000. */
    boolean rule1FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_02: score >= 23. */
    boolean rule2Score(Placement placement) {
        return placement.getScore() >= 23;
    }

    /** PLACEM_03: term >= 8. */
    boolean rule3Term(Placement placement) {
        return placement.getTerm() >= 8;
    }

    /** PLACEM_04: priority >= 30. */
    boolean rule4Priority(Placement placement) {
        return placement.getPriority() >= 30;
    }

    /** PLACEM_05: limitAmount > 250. */
    boolean rule5LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_06: ratePercent > 16.21. */
    boolean rule6RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("16.21")) > 0;
    }

    /** PLACEM_07: attempts >= 20. */
    boolean rule7Attempts(Placement placement) {
        return placement.getAttempts() >= 20;
    }

    /** PLACEM_08: amount < 2500. */
    boolean rule8Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_09: feeAmount > 1000. */
    boolean rule9FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_10: score > 10. */
    boolean rule10Score(Placement placement) {
        return placement.getScore() > 10;
    }

    /** PLACEM_11: term >= 30. */
    boolean rule11Term(Placement placement) {
        return placement.getTerm() >= 30;
    }

    /** PLACEM_12: priority > 29. */
    boolean rule12Priority(Placement placement) {
        return placement.getPriority() > 29;
    }

    /** PLACEM_13: limitAmount >= 500. */
    boolean rule13LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_14: ratePercent >= 15.39. */
    boolean rule14RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("15.39")) >= 0;
    }

    /** PLACEM_15: attempts >= 27. */
    boolean rule15Attempts(Placement placement) {
        return placement.getAttempts() >= 27;
    }

    /** PLACEM_16: amount >= 500. */
    boolean rule16Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_17: feeAmount >= 10000. */
    boolean rule17FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_18: score > 14. */
    boolean rule18Score(Placement placement) {
        return placement.getScore() > 14;
    }

    /** PLACEM_19: term >= 33. */
    boolean rule19Term(Placement placement) {
        return placement.getTerm() >= 33;
    }

    /** PLACEM_20: priority > 34. */
    boolean rule20Priority(Placement placement) {
        return placement.getPriority() > 34;
    }

    /** PLACEM_21: limitAmount > 25000. */
    boolean rule21LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_22: ratePercent < 4.74. */
    boolean rule22RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("4.74")) < 0;
    }

    /** PLACEM_23: attempts > 21. */
    boolean rule23Attempts(Placement placement) {
        return placement.getAttempts() > 21;
    }

    /** PLACEM_24: amount < 5000. */
    boolean rule24Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_25: feeAmount >= 250. */
    boolean rule25FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_26: score < 27. */
    boolean rule26Score(Placement placement) {
        return placement.getScore() < 27;
    }

    /** PLACEM_27: term >= 40. */
    boolean rule27Term(Placement placement) {
        return placement.getTerm() >= 40;
    }

    /** PLACEM_28: priority >= 19. */
    boolean rule28Priority(Placement placement) {
        return placement.getPriority() >= 19;
    }

    /** PLACEM_29: limitAmount < 1000. */
    boolean rule29LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_30: ratePercent > 9.31. */
    boolean rule30RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("9.31")) > 0;
    }

    /** PLACEM_31: attempts > 23. */
    boolean rule31Attempts(Placement placement) {
        return placement.getAttempts() > 23;
    }

    /** PLACEM_32: amount >= 25000. */
    boolean rule32Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_33: feeAmount >= 500. */
    boolean rule33FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_34: score < 4. */
    boolean rule34Score(Placement placement) {
        return placement.getScore() < 4;
    }

    /** PLACEM_35: term > 29. */
    boolean rule35Term(Placement placement) {
        return placement.getTerm() > 29;
    }

    /** PLACEM_36: priority < 31. */
    boolean rule36Priority(Placement placement) {
        return placement.getPriority() < 31;
    }

    /** PLACEM_37: limitAmount >= 2500. */
    boolean rule37LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_38: ratePercent < 19.1. */
    boolean rule38RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("19.1")) < 0;
    }

    /** PLACEM_39: attempts > 38. */
    boolean rule39Attempts(Placement placement) {
        return placement.getAttempts() > 38;
    }

    /** PLACEM_40: amount > 1000. */
    boolean rule40Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_41: feeAmount > 2500. */
    boolean rule41FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_42: score > 9. */
    boolean rule42Score(Placement placement) {
        return placement.getScore() > 9;
    }

    /** PLACEM_43: term > 13. */
    boolean rule43Term(Placement placement) {
        return placement.getTerm() > 13;
    }

    /** PLACEM_44: priority < 40. */
    boolean rule44Priority(Placement placement) {
        return placement.getPriority() < 40;
    }

    /** PLACEM_45: limitAmount < 500. */
    boolean rule45LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_46: ratePercent >= 11.96. */
    boolean rule46RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("11.96")) >= 0;
    }

    /** PLACEM_47: attempts > 18. */
    boolean rule47Attempts(Placement placement) {
        return placement.getAttempts() > 18;
    }

    /** PLACEM_48: amount < 500. */
    boolean rule48Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_49: feeAmount >= 5000. */
    boolean rule49FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_50: score >= 23. */
    boolean rule50Score(Placement placement) {
        return placement.getScore() >= 23;
    }

    /** PLACEM_51: term < 38. */
    boolean rule51Term(Placement placement) {
        return placement.getTerm() < 38;
    }

    /** PLACEM_52: priority > 31. */
    boolean rule52Priority(Placement placement) {
        return placement.getPriority() > 31;
    }

    /** PLACEM_53: limitAmount < 1000. */
    boolean rule53LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_54: ratePercent >= 2.48. */
    boolean rule54RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("2.48")) >= 0;
    }

    /** PLACEM_55: attempts >= 24. */
    boolean rule55Attempts(Placement placement) {
        return placement.getAttempts() >= 24;
    }

    /** PLACEM_56: amount < 500. */
    boolean rule56Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_57: feeAmount > 250. */
    boolean rule57FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_58: score < 36. */
    boolean rule58Score(Placement placement) {
        return placement.getScore() < 36;
    }

    /** PLACEM_59: term > 10. */
    boolean rule59Term(Placement placement) {
        return placement.getTerm() > 10;
    }

    /** PLACEM_60: priority >= 29. */
    boolean rule60Priority(Placement placement) {
        return placement.getPriority() >= 29;
    }

    /** PLACEM_61: limitAmount > 250. */
    boolean rule61LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_62: ratePercent < 19.26. */
    boolean rule62RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("19.26")) < 0;
    }

    /** PLACEM_63: attempts > 23. */
    boolean rule63Attempts(Placement placement) {
        return placement.getAttempts() > 23;
    }

    /** PLACEM_64: amount < 5000. */
    boolean rule64Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_65: feeAmount < 250. */
    boolean rule65FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_66: score >= 23. */
    boolean rule66Score(Placement placement) {
        return placement.getScore() >= 23;
    }

    /** PLACEM_67: term < 24. */
    boolean rule67Term(Placement placement) {
        return placement.getTerm() < 24;
    }

    /** PLACEM_68: priority < 14. */
    boolean rule68Priority(Placement placement) {
        return placement.getPriority() < 14;
    }

    /** PLACEM_69: limitAmount > 5000. */
    boolean rule69LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_70: ratePercent < 24.63. */
    boolean rule70RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("24.63")) < 0;
    }

    /** PLACEM_71: attempts > 8. */
    boolean rule71Attempts(Placement placement) {
        return placement.getAttempts() > 8;
    }

    /** PLACEM_72: amount > 1000. */
    boolean rule72Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_73: feeAmount >= 25000. */
    boolean rule73FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_74: score < 28. */
    boolean rule74Score(Placement placement) {
        return placement.getScore() < 28;
    }

    /** PLACEM_75: term > 17. */
    boolean rule75Term(Placement placement) {
        return placement.getTerm() > 17;
    }

    /** PLACEM_76: priority > 30. */
    boolean rule76Priority(Placement placement) {
        return placement.getPriority() > 30;
    }

    /** PLACEM_77: limitAmount < 250. */
    boolean rule77LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_78: ratePercent > 26.66. */
    boolean rule78RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("26.66")) > 0;
    }

    /** PLACEM_79: attempts >= 34. */
    boolean rule79Attempts(Placement placement) {
        return placement.getAttempts() >= 34;
    }

    /** PLACEM_80: amount > 25000. */
    boolean rule80Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_81: feeAmount < 1000. */
    boolean rule81FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_82: score >= 39. */
    boolean rule82Score(Placement placement) {
        return placement.getScore() >= 39;
    }

    /** PLACEM_83: term > 6. */
    boolean rule83Term(Placement placement) {
        return placement.getTerm() > 6;
    }

    /** PLACEM_84: priority > 16. */
    boolean rule84Priority(Placement placement) {
        return placement.getPriority() > 16;
    }

    /** PLACEM_85: limitAmount >= 2500. */
    boolean rule85LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_86: ratePercent > 26.94. */
    boolean rule86RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("26.94")) > 0;
    }

    /** PLACEM_87: attempts > 11. */
    boolean rule87Attempts(Placement placement) {
        return placement.getAttempts() > 11;
    }

    /** PLACEM_88: amount < 10000. */
    boolean rule88Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_89: feeAmount < 1000. */
    boolean rule89FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_90: score < 26. */
    boolean rule90Score(Placement placement) {
        return placement.getScore() < 26;
    }

    /** PLACEM_91: term >= 14. */
    boolean rule91Term(Placement placement) {
        return placement.getTerm() >= 14;
    }

    /** PLACEM_92: priority < 14. */
    boolean rule92Priority(Placement placement) {
        return placement.getPriority() < 14;
    }

    /** PLACEM_93: limitAmount > 25000. */
    boolean rule93LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_94: ratePercent >= 23.42. */
    boolean rule94RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("23.42")) >= 0;
    }

    /** PLACEM_95: attempts > 3. */
    boolean rule95Attempts(Placement placement) {
        return placement.getAttempts() > 3;
    }

    /** PLACEM_96: amount > 25000. */
    boolean rule96Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}
