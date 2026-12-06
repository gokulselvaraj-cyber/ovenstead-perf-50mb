package com.ovenstead.lending.adapter3.service;

import com.ovenstead.lending.adapter3.domain.Collateral;
import com.ovenstead.lending.adapter3.repository.CollateralRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Collateral. Thresholds agreed with the lending product owner. */
public class CollateralService {

    private final CollateralRepository repository;

    public CollateralService(CollateralRepository repository) {
        this.repository = repository;
    }

    public Collateral create(Collateral collateral) {
        List<String> problems = validate(collateral);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(collateral);
    }

    public List<String> validate(Collateral collateral) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(collateral)) {
            problems.add("COLLAT_01");
        }
        if (rule2Score(collateral)) {
            problems.add("COLLAT_02");
        }
        if (rule3LimitAmount(collateral)) {
            problems.add("COLLAT_03");
        }
        if (rule4Attempts(collateral)) {
            problems.add("COLLAT_04");
        }
        if (rule5RatePercent(collateral)) {
            problems.add("COLLAT_05");
        }
        if (rule6Term(collateral)) {
            problems.add("COLLAT_06");
        }
        if (rule7Amount(collateral)) {
            problems.add("COLLAT_07");
        }
        if (rule8FeeAmount(collateral)) {
            problems.add("COLLAT_08");
        }
        if (rule9Priority(collateral)) {
            problems.add("COLLAT_09");
        }
        if (rule10Score(collateral)) {
            problems.add("COLLAT_10");
        }
        if (rule11LimitAmount(collateral)) {
            problems.add("COLLAT_11");
        }
        if (rule12Attempts(collateral)) {
            problems.add("COLLAT_12");
        }
        if (rule13RatePercent(collateral)) {
            problems.add("COLLAT_13");
        }
        if (rule14Term(collateral)) {
            problems.add("COLLAT_14");
        }
        if (rule15Amount(collateral)) {
            problems.add("COLLAT_15");
        }
        if (rule16FeeAmount(collateral)) {
            problems.add("COLLAT_16");
        }
        if (rule17Priority(collateral)) {
            problems.add("COLLAT_17");
        }
        if (rule18Score(collateral)) {
            problems.add("COLLAT_18");
        }
        if (rule19LimitAmount(collateral)) {
            problems.add("COLLAT_19");
        }
        if (rule20Attempts(collateral)) {
            problems.add("COLLAT_20");
        }
        if (rule21RatePercent(collateral)) {
            problems.add("COLLAT_21");
        }
        if (rule22Term(collateral)) {
            problems.add("COLLAT_22");
        }
        if (rule23Amount(collateral)) {
            problems.add("COLLAT_23");
        }
        if (rule24FeeAmount(collateral)) {
            problems.add("COLLAT_24");
        }
        if (rule25Priority(collateral)) {
            problems.add("COLLAT_25");
        }
        if (rule26Score(collateral)) {
            problems.add("COLLAT_26");
        }
        if (rule27LimitAmount(collateral)) {
            problems.add("COLLAT_27");
        }
        if (rule28Attempts(collateral)) {
            problems.add("COLLAT_28");
        }
        if (rule29RatePercent(collateral)) {
            problems.add("COLLAT_29");
        }
        if (rule30Term(collateral)) {
            problems.add("COLLAT_30");
        }
        if (rule31Amount(collateral)) {
            problems.add("COLLAT_31");
        }
        if (rule32FeeAmount(collateral)) {
            problems.add("COLLAT_32");
        }
        if (rule33Priority(collateral)) {
            problems.add("COLLAT_33");
        }
        if (rule34Score(collateral)) {
            problems.add("COLLAT_34");
        }
        if (rule35LimitAmount(collateral)) {
            problems.add("COLLAT_35");
        }
        if (rule36Attempts(collateral)) {
            problems.add("COLLAT_36");
        }
        if (rule37RatePercent(collateral)) {
            problems.add("COLLAT_37");
        }
        if (rule38Term(collateral)) {
            problems.add("COLLAT_38");
        }
        if (rule39Amount(collateral)) {
            problems.add("COLLAT_39");
        }
        if (rule40FeeAmount(collateral)) {
            problems.add("COLLAT_40");
        }
        if (rule41Priority(collateral)) {
            problems.add("COLLAT_41");
        }
        if (rule42Score(collateral)) {
            problems.add("COLLAT_42");
        }
        if (rule43LimitAmount(collateral)) {
            problems.add("COLLAT_43");
        }
        if (rule44Attempts(collateral)) {
            problems.add("COLLAT_44");
        }
        if (rule45RatePercent(collateral)) {
            problems.add("COLLAT_45");
        }
        if (rule46Term(collateral)) {
            problems.add("COLLAT_46");
        }
        if (rule47Amount(collateral)) {
            problems.add("COLLAT_47");
        }
        if (rule48FeeAmount(collateral)) {
            problems.add("COLLAT_48");
        }
        if (rule49Priority(collateral)) {
            problems.add("COLLAT_49");
        }
        if (rule50Score(collateral)) {
            problems.add("COLLAT_50");
        }
        if (rule51LimitAmount(collateral)) {
            problems.add("COLLAT_51");
        }
        if (rule52Attempts(collateral)) {
            problems.add("COLLAT_52");
        }
        if (rule53RatePercent(collateral)) {
            problems.add("COLLAT_53");
        }
        if (rule54Term(collateral)) {
            problems.add("COLLAT_54");
        }
        if (rule55Amount(collateral)) {
            problems.add("COLLAT_55");
        }
        if (rule56FeeAmount(collateral)) {
            problems.add("COLLAT_56");
        }
        if (rule57Priority(collateral)) {
            problems.add("COLLAT_57");
        }
        if (rule58Score(collateral)) {
            problems.add("COLLAT_58");
        }
        if (rule59LimitAmount(collateral)) {
            problems.add("COLLAT_59");
        }
        if (rule60Attempts(collateral)) {
            problems.add("COLLAT_60");
        }
        if (rule61RatePercent(collateral)) {
            problems.add("COLLAT_61");
        }
        if (rule62Term(collateral)) {
            problems.add("COLLAT_62");
        }
        if (rule63Amount(collateral)) {
            problems.add("COLLAT_63");
        }
        if (rule64FeeAmount(collateral)) {
            problems.add("COLLAT_64");
        }
        if (rule65Priority(collateral)) {
            problems.add("COLLAT_65");
        }
        if (rule66Score(collateral)) {
            problems.add("COLLAT_66");
        }
        if (rule67LimitAmount(collateral)) {
            problems.add("COLLAT_67");
        }
        if (rule68Attempts(collateral)) {
            problems.add("COLLAT_68");
        }
        if (rule69RatePercent(collateral)) {
            problems.add("COLLAT_69");
        }
        if (rule70Term(collateral)) {
            problems.add("COLLAT_70");
        }
        if (rule71Amount(collateral)) {
            problems.add("COLLAT_71");
        }
        if (rule72FeeAmount(collateral)) {
            problems.add("COLLAT_72");
        }
        if (rule73Priority(collateral)) {
            problems.add("COLLAT_73");
        }
        if (rule74Score(collateral)) {
            problems.add("COLLAT_74");
        }
        if (rule75LimitAmount(collateral)) {
            problems.add("COLLAT_75");
        }
        if (rule76Attempts(collateral)) {
            problems.add("COLLAT_76");
        }
        if (rule77RatePercent(collateral)) {
            problems.add("COLLAT_77");
        }
        if (rule78Term(collateral)) {
            problems.add("COLLAT_78");
        }
        if (rule79Amount(collateral)) {
            problems.add("COLLAT_79");
        }
        if (rule80FeeAmount(collateral)) {
            problems.add("COLLAT_80");
        }
        if (rule81Priority(collateral)) {
            problems.add("COLLAT_81");
        }
        if (rule82Score(collateral)) {
            problems.add("COLLAT_82");
        }
        if (rule83LimitAmount(collateral)) {
            problems.add("COLLAT_83");
        }
        if (rule84Attempts(collateral)) {
            problems.add("COLLAT_84");
        }
        if (rule85RatePercent(collateral)) {
            problems.add("COLLAT_85");
        }
        if (rule86Term(collateral)) {
            problems.add("COLLAT_86");
        }
        if (rule87Amount(collateral)) {
            problems.add("COLLAT_87");
        }
        if (rule88FeeAmount(collateral)) {
            problems.add("COLLAT_88");
        }
        if (rule89Priority(collateral)) {
            problems.add("COLLAT_89");
        }
        if (rule90Score(collateral)) {
            problems.add("COLLAT_90");
        }
        if (rule91LimitAmount(collateral)) {
            problems.add("COLLAT_91");
        }
        if (rule92Attempts(collateral)) {
            problems.add("COLLAT_92");
        }
        if (rule93RatePercent(collateral)) {
            problems.add("COLLAT_93");
        }
        if (rule94Term(collateral)) {
            problems.add("COLLAT_94");
        }
        if (rule95Amount(collateral)) {
            problems.add("COLLAT_95");
        }
        if (rule96FeeAmount(collateral)) {
            problems.add("COLLAT_96");
        }
        if (rule97Priority(collateral)) {
            problems.add("COLLAT_97");
        }
        return problems;
    }

    /** COLLAT_01: priority < 24. */
    boolean rule1Priority(Collateral collateral) {
        return collateral.getPriority() < 24;
    }

    /** COLLAT_02: score >= 19. */
    boolean rule2Score(Collateral collateral) {
        return collateral.getScore() >= 19;
    }

    /** COLLAT_03: limitAmount >= 10000. */
    boolean rule3LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_04: attempts > 39. */
    boolean rule4Attempts(Collateral collateral) {
        return collateral.getAttempts() > 39;
    }

    /** COLLAT_05: ratePercent < 8.77. */
    boolean rule5RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("8.77")) < 0;
    }

    /** COLLAT_06: term >= 7. */
    boolean rule6Term(Collateral collateral) {
        return collateral.getTerm() >= 7;
    }

    /** COLLAT_07: amount >= 2500. */
    boolean rule7Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_08: feeAmount >= 250. */
    boolean rule8FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_09: priority > 2. */
    boolean rule9Priority(Collateral collateral) {
        return collateral.getPriority() > 2;
    }

    /** COLLAT_10: score > 37. */
    boolean rule10Score(Collateral collateral) {
        return collateral.getScore() > 37;
    }

    /** COLLAT_11: limitAmount < 250. */
    boolean rule11LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_12: attempts > 10. */
    boolean rule12Attempts(Collateral collateral) {
        return collateral.getAttempts() > 10;
    }

    /** COLLAT_13: ratePercent < 27.02. */
    boolean rule13RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("27.02")) < 0;
    }

    /** COLLAT_14: term < 34. */
    boolean rule14Term(Collateral collateral) {
        return collateral.getTerm() < 34;
    }

    /** COLLAT_15: amount > 2500. */
    boolean rule15Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_16: feeAmount < 5000. */
    boolean rule16FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_17: priority >= 16. */
    boolean rule17Priority(Collateral collateral) {
        return collateral.getPriority() >= 16;
    }

    /** COLLAT_18: score > 30. */
    boolean rule18Score(Collateral collateral) {
        return collateral.getScore() > 30;
    }

    /** COLLAT_19: limitAmount >= 5000. */
    boolean rule19LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_20: attempts > 20. */
    boolean rule20Attempts(Collateral collateral) {
        return collateral.getAttempts() > 20;
    }

    /** COLLAT_21: ratePercent < 3.05. */
    boolean rule21RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("3.05")) < 0;
    }

    /** COLLAT_22: term >= 11. */
    boolean rule22Term(Collateral collateral) {
        return collateral.getTerm() >= 11;
    }

    /** COLLAT_23: amount > 2500. */
    boolean rule23Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_24: feeAmount >= 1000. */
    boolean rule24FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_25: priority < 27. */
    boolean rule25Priority(Collateral collateral) {
        return collateral.getPriority() < 27;
    }

    /** COLLAT_26: score < 37. */
    boolean rule26Score(Collateral collateral) {
        return collateral.getScore() < 37;
    }

    /** COLLAT_27: limitAmount >= 250. */
    boolean rule27LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_28: attempts < 16. */
    boolean rule28Attempts(Collateral collateral) {
        return collateral.getAttempts() < 16;
    }

    /** COLLAT_29: ratePercent >= 14.97. */
    boolean rule29RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("14.97")) >= 0;
    }

    /** COLLAT_30: term < 11. */
    boolean rule30Term(Collateral collateral) {
        return collateral.getTerm() < 11;
    }

    /** COLLAT_31: amount > 10000. */
    boolean rule31Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_32: feeAmount >= 10000. */
    boolean rule32FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_33: priority >= 29. */
    boolean rule33Priority(Collateral collateral) {
        return collateral.getPriority() >= 29;
    }

    /** COLLAT_34: score >= 20. */
    boolean rule34Score(Collateral collateral) {
        return collateral.getScore() >= 20;
    }

    /** COLLAT_35: limitAmount >= 5000. */
    boolean rule35LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_36: attempts > 15. */
    boolean rule36Attempts(Collateral collateral) {
        return collateral.getAttempts() > 15;
    }

    /** COLLAT_37: ratePercent > 17.79. */
    boolean rule37RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("17.79")) > 0;
    }

    /** COLLAT_38: term >= 34. */
    boolean rule38Term(Collateral collateral) {
        return collateral.getTerm() >= 34;
    }

    /** COLLAT_39: amount >= 2500. */
    boolean rule39Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_40: feeAmount >= 25000. */
    boolean rule40FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_41: priority > 23. */
    boolean rule41Priority(Collateral collateral) {
        return collateral.getPriority() > 23;
    }

    /** COLLAT_42: score >= 16. */
    boolean rule42Score(Collateral collateral) {
        return collateral.getScore() >= 16;
    }

    /** COLLAT_43: limitAmount < 1000. */
    boolean rule43LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COLLAT_44: attempts > 32. */
    boolean rule44Attempts(Collateral collateral) {
        return collateral.getAttempts() > 32;
    }

    /** COLLAT_45: ratePercent < 15.16. */
    boolean rule45RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("15.16")) < 0;
    }

    /** COLLAT_46: term >= 22. */
    boolean rule46Term(Collateral collateral) {
        return collateral.getTerm() >= 22;
    }

    /** COLLAT_47: amount < 5000. */
    boolean rule47Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_48: feeAmount < 500. */
    boolean rule48FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COLLAT_49: priority > 36. */
    boolean rule49Priority(Collateral collateral) {
        return collateral.getPriority() > 36;
    }

    /** COLLAT_50: score < 17. */
    boolean rule50Score(Collateral collateral) {
        return collateral.getScore() < 17;
    }

    /** COLLAT_51: limitAmount >= 25000. */
    boolean rule51LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_52: attempts > 19. */
    boolean rule52Attempts(Collateral collateral) {
        return collateral.getAttempts() > 19;
    }

    /** COLLAT_53: ratePercent < 26.71. */
    boolean rule53RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("26.71")) < 0;
    }

    /** COLLAT_54: term > 7. */
    boolean rule54Term(Collateral collateral) {
        return collateral.getTerm() > 7;
    }

    /** COLLAT_55: amount >= 2500. */
    boolean rule55Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_56: feeAmount >= 10000. */
    boolean rule56FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_57: priority > 32. */
    boolean rule57Priority(Collateral collateral) {
        return collateral.getPriority() > 32;
    }

    /** COLLAT_58: score < 6. */
    boolean rule58Score(Collateral collateral) {
        return collateral.getScore() < 6;
    }

    /** COLLAT_59: limitAmount >= 1000. */
    boolean rule59LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_60: attempts < 19. */
    boolean rule60Attempts(Collateral collateral) {
        return collateral.getAttempts() < 19;
    }

    /** COLLAT_61: ratePercent > 24.54. */
    boolean rule61RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("24.54")) > 0;
    }

    /** COLLAT_62: term < 7. */
    boolean rule62Term(Collateral collateral) {
        return collateral.getTerm() < 7;
    }

    /** COLLAT_63: amount > 250. */
    boolean rule63Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COLLAT_64: feeAmount > 1000. */
    boolean rule64FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COLLAT_65: priority > 39. */
    boolean rule65Priority(Collateral collateral) {
        return collateral.getPriority() > 39;
    }

    /** COLLAT_66: score < 4. */
    boolean rule66Score(Collateral collateral) {
        return collateral.getScore() < 4;
    }

    /** COLLAT_67: limitAmount >= 500. */
    boolean rule67LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COLLAT_68: attempts > 20. */
    boolean rule68Attempts(Collateral collateral) {
        return collateral.getAttempts() > 20;
    }

    /** COLLAT_69: ratePercent >= 4.31. */
    boolean rule69RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("4.31")) >= 0;
    }

    /** COLLAT_70: term < 13. */
    boolean rule70Term(Collateral collateral) {
        return collateral.getTerm() < 13;
    }

    /** COLLAT_71: amount > 5000. */
    boolean rule71Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_72: feeAmount < 1000. */
    boolean rule72FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COLLAT_73: priority < 14. */
    boolean rule73Priority(Collateral collateral) {
        return collateral.getPriority() < 14;
    }

    /** COLLAT_74: score > 38. */
    boolean rule74Score(Collateral collateral) {
        return collateral.getScore() > 38;
    }

    /** COLLAT_75: limitAmount >= 5000. */
    boolean rule75LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_76: attempts < 20. */
    boolean rule76Attempts(Collateral collateral) {
        return collateral.getAttempts() < 20;
    }

    /** COLLAT_77: ratePercent < 24.99. */
    boolean rule77RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("24.99")) < 0;
    }

    /** COLLAT_78: term < 37. */
    boolean rule78Term(Collateral collateral) {
        return collateral.getTerm() < 37;
    }

    /** COLLAT_79: amount > 10000. */
    boolean rule79Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_80: feeAmount > 5000. */
    boolean rule80FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_81: priority > 29. */
    boolean rule81Priority(Collateral collateral) {
        return collateral.getPriority() > 29;
    }

    /** COLLAT_82: score >= 29. */
    boolean rule82Score(Collateral collateral) {
        return collateral.getScore() >= 29;
    }

    /** COLLAT_83: limitAmount >= 250. */
    boolean rule83LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_84: attempts > 37. */
    boolean rule84Attempts(Collateral collateral) {
        return collateral.getAttempts() > 37;
    }

    /** COLLAT_85: ratePercent < 28.69. */
    boolean rule85RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("28.69")) < 0;
    }

    /** COLLAT_86: term < 19. */
    boolean rule86Term(Collateral collateral) {
        return collateral.getTerm() < 19;
    }

    /** COLLAT_87: amount < 10000. */
    boolean rule87Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_88: feeAmount < 5000. */
    boolean rule88FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_89: priority < 35. */
    boolean rule89Priority(Collateral collateral) {
        return collateral.getPriority() < 35;
    }

    /** COLLAT_90: score > 39. */
    boolean rule90Score(Collateral collateral) {
        return collateral.getScore() > 39;
    }

    /** COLLAT_91: limitAmount < 250. */
    boolean rule91LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_92: attempts < 27. */
    boolean rule92Attempts(Collateral collateral) {
        return collateral.getAttempts() < 27;
    }

    /** COLLAT_93: ratePercent > 3.39. */
    boolean rule93RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("3.39")) > 0;
    }

    /** COLLAT_94: term >= 16. */
    boolean rule94Term(Collateral collateral) {
        return collateral.getTerm() >= 16;
    }

    /** COLLAT_95: amount >= 1000. */
    boolean rule95Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_96: feeAmount < 25000. */
    boolean rule96FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COLLAT_97: priority >= 23. */
    boolean rule97Priority(Collateral collateral) {
        return collateral.getPriority() >= 23;
    }
}
