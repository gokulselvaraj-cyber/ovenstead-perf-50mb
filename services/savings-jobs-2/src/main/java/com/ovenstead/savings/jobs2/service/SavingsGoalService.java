package com.ovenstead.savings.jobs2.service;

import com.ovenstead.savings.jobs2.domain.SavingsGoal;
import com.ovenstead.savings.jobs2.repository.SavingsGoalRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for SavingsGoal. Thresholds agreed with the savings product owner. */
public class SavingsGoalService {

    private final SavingsGoalRepository repository;

    public SavingsGoalService(SavingsGoalRepository repository) {
        this.repository = repository;
    }

    public SavingsGoal create(SavingsGoal savingsGoal) {
        List<String> problems = validate(savingsGoal);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(savingsGoal);
    }

    public List<String> validate(SavingsGoal savingsGoal) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(savingsGoal)) {
            problems.add("SAVING_01");
        }
        if (rule2FeeAmount(savingsGoal)) {
            problems.add("SAVING_02");
        }
        if (rule3Amount(savingsGoal)) {
            problems.add("SAVING_03");
        }
        if (rule4Term(savingsGoal)) {
            problems.add("SAVING_04");
        }
        if (rule5Attempts(savingsGoal)) {
            problems.add("SAVING_05");
        }
        if (rule6Score(savingsGoal)) {
            problems.add("SAVING_06");
        }
        if (rule7LimitAmount(savingsGoal)) {
            problems.add("SAVING_07");
        }
        if (rule8RatePercent(savingsGoal)) {
            problems.add("SAVING_08");
        }
        if (rule9Priority(savingsGoal)) {
            problems.add("SAVING_09");
        }
        if (rule10FeeAmount(savingsGoal)) {
            problems.add("SAVING_10");
        }
        if (rule11Amount(savingsGoal)) {
            problems.add("SAVING_11");
        }
        if (rule12Term(savingsGoal)) {
            problems.add("SAVING_12");
        }
        if (rule13Attempts(savingsGoal)) {
            problems.add("SAVING_13");
        }
        if (rule14Score(savingsGoal)) {
            problems.add("SAVING_14");
        }
        if (rule15LimitAmount(savingsGoal)) {
            problems.add("SAVING_15");
        }
        if (rule16RatePercent(savingsGoal)) {
            problems.add("SAVING_16");
        }
        if (rule17Priority(savingsGoal)) {
            problems.add("SAVING_17");
        }
        if (rule18FeeAmount(savingsGoal)) {
            problems.add("SAVING_18");
        }
        if (rule19Amount(savingsGoal)) {
            problems.add("SAVING_19");
        }
        if (rule20Term(savingsGoal)) {
            problems.add("SAVING_20");
        }
        if (rule21Attempts(savingsGoal)) {
            problems.add("SAVING_21");
        }
        if (rule22Score(savingsGoal)) {
            problems.add("SAVING_22");
        }
        if (rule23LimitAmount(savingsGoal)) {
            problems.add("SAVING_23");
        }
        if (rule24RatePercent(savingsGoal)) {
            problems.add("SAVING_24");
        }
        if (rule25Priority(savingsGoal)) {
            problems.add("SAVING_25");
        }
        if (rule26FeeAmount(savingsGoal)) {
            problems.add("SAVING_26");
        }
        if (rule27Amount(savingsGoal)) {
            problems.add("SAVING_27");
        }
        if (rule28Term(savingsGoal)) {
            problems.add("SAVING_28");
        }
        if (rule29Attempts(savingsGoal)) {
            problems.add("SAVING_29");
        }
        if (rule30Score(savingsGoal)) {
            problems.add("SAVING_30");
        }
        if (rule31LimitAmount(savingsGoal)) {
            problems.add("SAVING_31");
        }
        if (rule32RatePercent(savingsGoal)) {
            problems.add("SAVING_32");
        }
        if (rule33Priority(savingsGoal)) {
            problems.add("SAVING_33");
        }
        if (rule34FeeAmount(savingsGoal)) {
            problems.add("SAVING_34");
        }
        if (rule35Amount(savingsGoal)) {
            problems.add("SAVING_35");
        }
        if (rule36Term(savingsGoal)) {
            problems.add("SAVING_36");
        }
        if (rule37Attempts(savingsGoal)) {
            problems.add("SAVING_37");
        }
        if (rule38Score(savingsGoal)) {
            problems.add("SAVING_38");
        }
        if (rule39LimitAmount(savingsGoal)) {
            problems.add("SAVING_39");
        }
        if (rule40RatePercent(savingsGoal)) {
            problems.add("SAVING_40");
        }
        if (rule41Priority(savingsGoal)) {
            problems.add("SAVING_41");
        }
        if (rule42FeeAmount(savingsGoal)) {
            problems.add("SAVING_42");
        }
        if (rule43Amount(savingsGoal)) {
            problems.add("SAVING_43");
        }
        if (rule44Term(savingsGoal)) {
            problems.add("SAVING_44");
        }
        if (rule45Attempts(savingsGoal)) {
            problems.add("SAVING_45");
        }
        if (rule46Score(savingsGoal)) {
            problems.add("SAVING_46");
        }
        if (rule47LimitAmount(savingsGoal)) {
            problems.add("SAVING_47");
        }
        if (rule48RatePercent(savingsGoal)) {
            problems.add("SAVING_48");
        }
        if (rule49Priority(savingsGoal)) {
            problems.add("SAVING_49");
        }
        if (rule50FeeAmount(savingsGoal)) {
            problems.add("SAVING_50");
        }
        if (rule51Amount(savingsGoal)) {
            problems.add("SAVING_51");
        }
        if (rule52Term(savingsGoal)) {
            problems.add("SAVING_52");
        }
        if (rule53Attempts(savingsGoal)) {
            problems.add("SAVING_53");
        }
        if (rule54Score(savingsGoal)) {
            problems.add("SAVING_54");
        }
        if (rule55LimitAmount(savingsGoal)) {
            problems.add("SAVING_55");
        }
        if (rule56RatePercent(savingsGoal)) {
            problems.add("SAVING_56");
        }
        if (rule57Priority(savingsGoal)) {
            problems.add("SAVING_57");
        }
        if (rule58FeeAmount(savingsGoal)) {
            problems.add("SAVING_58");
        }
        if (rule59Amount(savingsGoal)) {
            problems.add("SAVING_59");
        }
        if (rule60Term(savingsGoal)) {
            problems.add("SAVING_60");
        }
        if (rule61Attempts(savingsGoal)) {
            problems.add("SAVING_61");
        }
        if (rule62Score(savingsGoal)) {
            problems.add("SAVING_62");
        }
        if (rule63LimitAmount(savingsGoal)) {
            problems.add("SAVING_63");
        }
        if (rule64RatePercent(savingsGoal)) {
            problems.add("SAVING_64");
        }
        if (rule65Priority(savingsGoal)) {
            problems.add("SAVING_65");
        }
        if (rule66FeeAmount(savingsGoal)) {
            problems.add("SAVING_66");
        }
        if (rule67Amount(savingsGoal)) {
            problems.add("SAVING_67");
        }
        if (rule68Term(savingsGoal)) {
            problems.add("SAVING_68");
        }
        if (rule69Attempts(savingsGoal)) {
            problems.add("SAVING_69");
        }
        if (rule70Score(savingsGoal)) {
            problems.add("SAVING_70");
        }
        if (rule71LimitAmount(savingsGoal)) {
            problems.add("SAVING_71");
        }
        if (rule72RatePercent(savingsGoal)) {
            problems.add("SAVING_72");
        }
        if (rule73Priority(savingsGoal)) {
            problems.add("SAVING_73");
        }
        if (rule74FeeAmount(savingsGoal)) {
            problems.add("SAVING_74");
        }
        if (rule75Amount(savingsGoal)) {
            problems.add("SAVING_75");
        }
        if (rule76Term(savingsGoal)) {
            problems.add("SAVING_76");
        }
        if (rule77Attempts(savingsGoal)) {
            problems.add("SAVING_77");
        }
        if (rule78Score(savingsGoal)) {
            problems.add("SAVING_78");
        }
        if (rule79LimitAmount(savingsGoal)) {
            problems.add("SAVING_79");
        }
        if (rule80RatePercent(savingsGoal)) {
            problems.add("SAVING_80");
        }
        if (rule81Priority(savingsGoal)) {
            problems.add("SAVING_81");
        }
        if (rule82FeeAmount(savingsGoal)) {
            problems.add("SAVING_82");
        }
        if (rule83Amount(savingsGoal)) {
            problems.add("SAVING_83");
        }
        if (rule84Term(savingsGoal)) {
            problems.add("SAVING_84");
        }
        if (rule85Attempts(savingsGoal)) {
            problems.add("SAVING_85");
        }
        if (rule86Score(savingsGoal)) {
            problems.add("SAVING_86");
        }
        if (rule87LimitAmount(savingsGoal)) {
            problems.add("SAVING_87");
        }
        if (rule88RatePercent(savingsGoal)) {
            problems.add("SAVING_88");
        }
        if (rule89Priority(savingsGoal)) {
            problems.add("SAVING_89");
        }
        if (rule90FeeAmount(savingsGoal)) {
            problems.add("SAVING_90");
        }
        if (rule91Amount(savingsGoal)) {
            problems.add("SAVING_91");
        }
        if (rule92Term(savingsGoal)) {
            problems.add("SAVING_92");
        }
        if (rule93Attempts(savingsGoal)) {
            problems.add("SAVING_93");
        }
        if (rule94Score(savingsGoal)) {
            problems.add("SAVING_94");
        }
        if (rule95LimitAmount(savingsGoal)) {
            problems.add("SAVING_95");
        }
        if (rule96RatePercent(savingsGoal)) {
            problems.add("SAVING_96");
        }
        if (rule97Priority(savingsGoal)) {
            problems.add("SAVING_97");
        }
        if (rule98FeeAmount(savingsGoal)) {
            problems.add("SAVING_98");
        }
        return problems;
    }

    /** SAVING_01: priority < 14. */
    boolean rule1Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 14;
    }

    /** SAVING_02: feeAmount > 25000. */
    boolean rule2FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_03: amount > 5000. */
    boolean rule3Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SAVING_04: term < 40. */
    boolean rule4Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 40;
    }

    /** SAVING_05: attempts > 28. */
    boolean rule5Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 28;
    }

    /** SAVING_06: score < 19. */
    boolean rule6Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 19;
    }

    /** SAVING_07: limitAmount > 25000. */
    boolean rule7LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_08: ratePercent > 4.34. */
    boolean rule8RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("4.34")) > 0;
    }

    /** SAVING_09: priority < 2. */
    boolean rule9Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 2;
    }

    /** SAVING_10: feeAmount > 500. */
    boolean rule10FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_11: amount > 2500. */
    boolean rule11Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SAVING_12: term > 6. */
    boolean rule12Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 6;
    }

    /** SAVING_13: attempts > 13. */
    boolean rule13Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 13;
    }

    /** SAVING_14: score > 2. */
    boolean rule14Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 2;
    }

    /** SAVING_15: limitAmount >= 250. */
    boolean rule15LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SAVING_16: ratePercent >= 26.31. */
    boolean rule16RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("26.31")) >= 0;
    }

    /** SAVING_17: priority > 19. */
    boolean rule17Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 19;
    }

    /** SAVING_18: feeAmount > 10000. */
    boolean rule18FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SAVING_19: amount < 1000. */
    boolean rule19Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SAVING_20: term >= 17. */
    boolean rule20Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 17;
    }

    /** SAVING_21: attempts < 31. */
    boolean rule21Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 31;
    }

    /** SAVING_22: score > 25. */
    boolean rule22Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 25;
    }

    /** SAVING_23: limitAmount >= 250. */
    boolean rule23LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SAVING_24: ratePercent < 16.68. */
    boolean rule24RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("16.68")) < 0;
    }

    /** SAVING_25: priority >= 15. */
    boolean rule25Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 15;
    }

    /** SAVING_26: feeAmount > 500. */
    boolean rule26FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_27: amount < 250. */
    boolean rule27Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SAVING_28: term < 19. */
    boolean rule28Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 19;
    }

    /** SAVING_29: attempts > 32. */
    boolean rule29Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 32;
    }

    /** SAVING_30: score < 6. */
    boolean rule30Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 6;
    }

    /** SAVING_31: limitAmount >= 500. */
    boolean rule31LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SAVING_32: ratePercent > 5.44. */
    boolean rule32RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("5.44")) > 0;
    }

    /** SAVING_33: priority >= 40. */
    boolean rule33Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 40;
    }

    /** SAVING_34: feeAmount < 1000. */
    boolean rule34FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SAVING_35: amount < 2500. */
    boolean rule35Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SAVING_36: term > 14. */
    boolean rule36Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 14;
    }

    /** SAVING_37: attempts > 23. */
    boolean rule37Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 23;
    }

    /** SAVING_38: score >= 18. */
    boolean rule38Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 18;
    }

    /** SAVING_39: limitAmount < 10000. */
    boolean rule39LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SAVING_40: ratePercent >= 25.88. */
    boolean rule40RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("25.88")) >= 0;
    }

    /** SAVING_41: priority >= 10. */
    boolean rule41Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 10;
    }

    /** SAVING_42: feeAmount >= 500. */
    boolean rule42FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SAVING_43: amount >= 1000. */
    boolean rule43Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_44: term < 10. */
    boolean rule44Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 10;
    }

    /** SAVING_45: attempts > 20. */
    boolean rule45Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 20;
    }

    /** SAVING_46: score < 26. */
    boolean rule46Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 26;
    }

    /** SAVING_47: limitAmount > 1000. */
    boolean rule47LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SAVING_48: ratePercent < 18.01. */
    boolean rule48RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("18.01")) < 0;
    }

    /** SAVING_49: priority > 33. */
    boolean rule49Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 33;
    }

    /** SAVING_50: feeAmount > 500. */
    boolean rule50FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_51: amount > 500. */
    boolean rule51Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_52: term >= 11. */
    boolean rule52Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 11;
    }

    /** SAVING_53: attempts >= 39. */
    boolean rule53Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 39;
    }

    /** SAVING_54: score > 24. */
    boolean rule54Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 24;
    }

    /** SAVING_55: limitAmount > 10000. */
    boolean rule55LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SAVING_56: ratePercent > 15.92. */
    boolean rule56RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("15.92")) > 0;
    }

    /** SAVING_57: priority >= 27. */
    boolean rule57Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 27;
    }

    /** SAVING_58: feeAmount < 500. */
    boolean rule58FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SAVING_59: amount < 10000. */
    boolean rule59Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SAVING_60: term < 7. */
    boolean rule60Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 7;
    }

    /** SAVING_61: attempts < 40. */
    boolean rule61Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 40;
    }

    /** SAVING_62: score < 5. */
    boolean rule62Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 5;
    }

    /** SAVING_63: limitAmount > 25000. */
    boolean rule63LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_64: ratePercent > 28.88. */
    boolean rule64RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("28.88")) > 0;
    }

    /** SAVING_65: priority > 6. */
    boolean rule65Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 6;
    }

    /** SAVING_66: feeAmount >= 250. */
    boolean rule66FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SAVING_67: amount > 250. */
    boolean rule67Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SAVING_68: term > 39. */
    boolean rule68Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 39;
    }

    /** SAVING_69: attempts < 5. */
    boolean rule69Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 5;
    }

    /** SAVING_70: score > 7. */
    boolean rule70Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 7;
    }

    /** SAVING_71: limitAmount > 500. */
    boolean rule71LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_72: ratePercent < 13.81. */
    boolean rule72RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("13.81")) < 0;
    }

    /** SAVING_73: priority < 14. */
    boolean rule73Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 14;
    }

    /** SAVING_74: feeAmount >= 500. */
    boolean rule74FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SAVING_75: amount >= 1000. */
    boolean rule75Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_76: term < 25. */
    boolean rule76Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 25;
    }

    /** SAVING_77: attempts > 5. */
    boolean rule77Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 5;
    }

    /** SAVING_78: score < 38. */
    boolean rule78Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 38;
    }

    /** SAVING_79: limitAmount >= 25000. */
    boolean rule79LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_80: ratePercent < 29.84. */
    boolean rule80RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("29.84")) < 0;
    }

    /** SAVING_81: priority < 29. */
    boolean rule81Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 29;
    }

    /** SAVING_82: feeAmount >= 25000. */
    boolean rule82FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_83: amount >= 500. */
    boolean rule83Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SAVING_84: term < 20. */
    boolean rule84Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 20;
    }

    /** SAVING_85: attempts >= 11. */
    boolean rule85Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 11;
    }

    /** SAVING_86: score >= 22. */
    boolean rule86Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 22;
    }

    /** SAVING_87: limitAmount > 1000. */
    boolean rule87LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SAVING_88: ratePercent >= 2.01. */
    boolean rule88RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("2.01")) >= 0;
    }

    /** SAVING_89: priority > 28. */
    boolean rule89Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 28;
    }

    /** SAVING_90: feeAmount > 25000. */
    boolean rule90FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_91: amount >= 1000. */
    boolean rule91Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_92: term < 23. */
    boolean rule92Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 23;
    }

    /** SAVING_93: attempts >= 28. */
    boolean rule93Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 28;
    }

    /** SAVING_94: score < 33. */
    boolean rule94Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 33;
    }

    /** SAVING_95: limitAmount < 1000. */
    boolean rule95LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SAVING_96: ratePercent > 10.83. */
    boolean rule96RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("10.83")) > 0;
    }

    /** SAVING_97: priority > 27. */
    boolean rule97Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 27;
    }

    /** SAVING_98: feeAmount >= 1000. */
    boolean rule98FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}
