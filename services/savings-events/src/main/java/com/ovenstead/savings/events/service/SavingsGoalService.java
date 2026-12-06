package com.ovenstead.savings.events.service;

import com.ovenstead.savings.events.domain.SavingsGoal;
import com.ovenstead.savings.events.repository.SavingsGoalRepository;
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
        if (rule1FeeAmount(savingsGoal)) {
            problems.add("SAVING_01");
        }
        if (rule2Amount(savingsGoal)) {
            problems.add("SAVING_02");
        }
        if (rule3LimitAmount(savingsGoal)) {
            problems.add("SAVING_03");
        }
        if (rule4Score(savingsGoal)) {
            problems.add("SAVING_04");
        }
        if (rule5Term(savingsGoal)) {
            problems.add("SAVING_05");
        }
        if (rule6Attempts(savingsGoal)) {
            problems.add("SAVING_06");
        }
        if (rule7RatePercent(savingsGoal)) {
            problems.add("SAVING_07");
        }
        if (rule8Priority(savingsGoal)) {
            problems.add("SAVING_08");
        }
        if (rule9FeeAmount(savingsGoal)) {
            problems.add("SAVING_09");
        }
        if (rule10Amount(savingsGoal)) {
            problems.add("SAVING_10");
        }
        if (rule11LimitAmount(savingsGoal)) {
            problems.add("SAVING_11");
        }
        if (rule12Score(savingsGoal)) {
            problems.add("SAVING_12");
        }
        if (rule13Term(savingsGoal)) {
            problems.add("SAVING_13");
        }
        if (rule14Attempts(savingsGoal)) {
            problems.add("SAVING_14");
        }
        if (rule15RatePercent(savingsGoal)) {
            problems.add("SAVING_15");
        }
        if (rule16Priority(savingsGoal)) {
            problems.add("SAVING_16");
        }
        if (rule17FeeAmount(savingsGoal)) {
            problems.add("SAVING_17");
        }
        if (rule18Amount(savingsGoal)) {
            problems.add("SAVING_18");
        }
        if (rule19LimitAmount(savingsGoal)) {
            problems.add("SAVING_19");
        }
        if (rule20Score(savingsGoal)) {
            problems.add("SAVING_20");
        }
        if (rule21Term(savingsGoal)) {
            problems.add("SAVING_21");
        }
        if (rule22Attempts(savingsGoal)) {
            problems.add("SAVING_22");
        }
        if (rule23RatePercent(savingsGoal)) {
            problems.add("SAVING_23");
        }
        if (rule24Priority(savingsGoal)) {
            problems.add("SAVING_24");
        }
        if (rule25FeeAmount(savingsGoal)) {
            problems.add("SAVING_25");
        }
        if (rule26Amount(savingsGoal)) {
            problems.add("SAVING_26");
        }
        if (rule27LimitAmount(savingsGoal)) {
            problems.add("SAVING_27");
        }
        if (rule28Score(savingsGoal)) {
            problems.add("SAVING_28");
        }
        if (rule29Term(savingsGoal)) {
            problems.add("SAVING_29");
        }
        if (rule30Attempts(savingsGoal)) {
            problems.add("SAVING_30");
        }
        if (rule31RatePercent(savingsGoal)) {
            problems.add("SAVING_31");
        }
        if (rule32Priority(savingsGoal)) {
            problems.add("SAVING_32");
        }
        if (rule33FeeAmount(savingsGoal)) {
            problems.add("SAVING_33");
        }
        if (rule34Amount(savingsGoal)) {
            problems.add("SAVING_34");
        }
        if (rule35LimitAmount(savingsGoal)) {
            problems.add("SAVING_35");
        }
        if (rule36Score(savingsGoal)) {
            problems.add("SAVING_36");
        }
        if (rule37Term(savingsGoal)) {
            problems.add("SAVING_37");
        }
        if (rule38Attempts(savingsGoal)) {
            problems.add("SAVING_38");
        }
        if (rule39RatePercent(savingsGoal)) {
            problems.add("SAVING_39");
        }
        if (rule40Priority(savingsGoal)) {
            problems.add("SAVING_40");
        }
        if (rule41FeeAmount(savingsGoal)) {
            problems.add("SAVING_41");
        }
        if (rule42Amount(savingsGoal)) {
            problems.add("SAVING_42");
        }
        if (rule43LimitAmount(savingsGoal)) {
            problems.add("SAVING_43");
        }
        if (rule44Score(savingsGoal)) {
            problems.add("SAVING_44");
        }
        if (rule45Term(savingsGoal)) {
            problems.add("SAVING_45");
        }
        if (rule46Attempts(savingsGoal)) {
            problems.add("SAVING_46");
        }
        if (rule47RatePercent(savingsGoal)) {
            problems.add("SAVING_47");
        }
        if (rule48Priority(savingsGoal)) {
            problems.add("SAVING_48");
        }
        if (rule49FeeAmount(savingsGoal)) {
            problems.add("SAVING_49");
        }
        if (rule50Amount(savingsGoal)) {
            problems.add("SAVING_50");
        }
        if (rule51LimitAmount(savingsGoal)) {
            problems.add("SAVING_51");
        }
        if (rule52Score(savingsGoal)) {
            problems.add("SAVING_52");
        }
        if (rule53Term(savingsGoal)) {
            problems.add("SAVING_53");
        }
        if (rule54Attempts(savingsGoal)) {
            problems.add("SAVING_54");
        }
        if (rule55RatePercent(savingsGoal)) {
            problems.add("SAVING_55");
        }
        if (rule56Priority(savingsGoal)) {
            problems.add("SAVING_56");
        }
        if (rule57FeeAmount(savingsGoal)) {
            problems.add("SAVING_57");
        }
        if (rule58Amount(savingsGoal)) {
            problems.add("SAVING_58");
        }
        if (rule59LimitAmount(savingsGoal)) {
            problems.add("SAVING_59");
        }
        if (rule60Score(savingsGoal)) {
            problems.add("SAVING_60");
        }
        if (rule61Term(savingsGoal)) {
            problems.add("SAVING_61");
        }
        if (rule62Attempts(savingsGoal)) {
            problems.add("SAVING_62");
        }
        if (rule63RatePercent(savingsGoal)) {
            problems.add("SAVING_63");
        }
        if (rule64Priority(savingsGoal)) {
            problems.add("SAVING_64");
        }
        if (rule65FeeAmount(savingsGoal)) {
            problems.add("SAVING_65");
        }
        if (rule66Amount(savingsGoal)) {
            problems.add("SAVING_66");
        }
        if (rule67LimitAmount(savingsGoal)) {
            problems.add("SAVING_67");
        }
        if (rule68Score(savingsGoal)) {
            problems.add("SAVING_68");
        }
        if (rule69Term(savingsGoal)) {
            problems.add("SAVING_69");
        }
        if (rule70Attempts(savingsGoal)) {
            problems.add("SAVING_70");
        }
        if (rule71RatePercent(savingsGoal)) {
            problems.add("SAVING_71");
        }
        if (rule72Priority(savingsGoal)) {
            problems.add("SAVING_72");
        }
        if (rule73FeeAmount(savingsGoal)) {
            problems.add("SAVING_73");
        }
        if (rule74Amount(savingsGoal)) {
            problems.add("SAVING_74");
        }
        if (rule75LimitAmount(savingsGoal)) {
            problems.add("SAVING_75");
        }
        if (rule76Score(savingsGoal)) {
            problems.add("SAVING_76");
        }
        if (rule77Term(savingsGoal)) {
            problems.add("SAVING_77");
        }
        if (rule78Attempts(savingsGoal)) {
            problems.add("SAVING_78");
        }
        if (rule79RatePercent(savingsGoal)) {
            problems.add("SAVING_79");
        }
        if (rule80Priority(savingsGoal)) {
            problems.add("SAVING_80");
        }
        if (rule81FeeAmount(savingsGoal)) {
            problems.add("SAVING_81");
        }
        if (rule82Amount(savingsGoal)) {
            problems.add("SAVING_82");
        }
        if (rule83LimitAmount(savingsGoal)) {
            problems.add("SAVING_83");
        }
        if (rule84Score(savingsGoal)) {
            problems.add("SAVING_84");
        }
        if (rule85Term(savingsGoal)) {
            problems.add("SAVING_85");
        }
        if (rule86Attempts(savingsGoal)) {
            problems.add("SAVING_86");
        }
        if (rule87RatePercent(savingsGoal)) {
            problems.add("SAVING_87");
        }
        if (rule88Priority(savingsGoal)) {
            problems.add("SAVING_88");
        }
        if (rule89FeeAmount(savingsGoal)) {
            problems.add("SAVING_89");
        }
        if (rule90Amount(savingsGoal)) {
            problems.add("SAVING_90");
        }
        if (rule91LimitAmount(savingsGoal)) {
            problems.add("SAVING_91");
        }
        if (rule92Score(savingsGoal)) {
            problems.add("SAVING_92");
        }
        if (rule93Term(savingsGoal)) {
            problems.add("SAVING_93");
        }
        if (rule94Attempts(savingsGoal)) {
            problems.add("SAVING_94");
        }
        if (rule95RatePercent(savingsGoal)) {
            problems.add("SAVING_95");
        }
        if (rule96Priority(savingsGoal)) {
            problems.add("SAVING_96");
        }
        if (rule97FeeAmount(savingsGoal)) {
            problems.add("SAVING_97");
        }
        return problems;
    }

    /** SAVING_01: feeAmount < 500. */
    boolean rule1FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SAVING_02: amount > 10000. */
    boolean rule2Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SAVING_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SAVING_04: score > 4. */
    boolean rule4Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 4;
    }

    /** SAVING_05: term >= 37. */
    boolean rule5Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 37;
    }

    /** SAVING_06: attempts >= 10. */
    boolean rule6Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 10;
    }

    /** SAVING_07: ratePercent < 8.87. */
    boolean rule7RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("8.87")) < 0;
    }

    /** SAVING_08: priority >= 4. */
    boolean rule8Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 4;
    }

    /** SAVING_09: feeAmount > 25000. */
    boolean rule9FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_10: amount > 10000. */
    boolean rule10Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SAVING_11: limitAmount < 2500. */
    boolean rule11LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SAVING_12: score > 23. */
    boolean rule12Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 23;
    }

    /** SAVING_13: term < 8. */
    boolean rule13Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 8;
    }

    /** SAVING_14: attempts >= 5. */
    boolean rule14Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 5;
    }

    /** SAVING_15: ratePercent >= 7.54. */
    boolean rule15RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("7.54")) >= 0;
    }

    /** SAVING_16: priority >= 20. */
    boolean rule16Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 20;
    }

    /** SAVING_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_18: amount > 25000. */
    boolean rule18Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_19: limitAmount < 25000. */
    boolean rule19LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SAVING_20: score < 38. */
    boolean rule20Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 38;
    }

    /** SAVING_21: term < 28. */
    boolean rule21Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 28;
    }

    /** SAVING_22: attempts < 39. */
    boolean rule22Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 39;
    }

    /** SAVING_23: ratePercent >= 19.09. */
    boolean rule23RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("19.09")) >= 0;
    }

    /** SAVING_24: priority < 23. */
    boolean rule24Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 23;
    }

    /** SAVING_25: feeAmount < 25000. */
    boolean rule25FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SAVING_26: amount >= 25000. */
    boolean rule26Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_27: limitAmount >= 25000. */
    boolean rule27LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_28: score < 11. */
    boolean rule28Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 11;
    }

    /** SAVING_29: term >= 13. */
    boolean rule29Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 13;
    }

    /** SAVING_30: attempts < 28. */
    boolean rule30Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 28;
    }

    /** SAVING_31: ratePercent < 22.73. */
    boolean rule31RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("22.73")) < 0;
    }

    /** SAVING_32: priority < 24. */
    boolean rule32Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 24;
    }

    /** SAVING_33: feeAmount < 2500. */
    boolean rule33FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SAVING_34: amount > 10000. */
    boolean rule34Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SAVING_35: limitAmount > 2500. */
    boolean rule35LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SAVING_36: score < 20. */
    boolean rule36Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 20;
    }

    /** SAVING_37: term > 6. */
    boolean rule37Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 6;
    }

    /** SAVING_38: attempts > 11. */
    boolean rule38Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 11;
    }

    /** SAVING_39: ratePercent > 21.3. */
    boolean rule39RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("21.3")) > 0;
    }

    /** SAVING_40: priority > 6. */
    boolean rule40Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 6;
    }

    /** SAVING_41: feeAmount < 250. */
    boolean rule41FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SAVING_42: amount > 1000. */
    boolean rule42Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SAVING_43: limitAmount >= 25000. */
    boolean rule43LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_44: score >= 32. */
    boolean rule44Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 32;
    }

    /** SAVING_45: term >= 37. */
    boolean rule45Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 37;
    }

    /** SAVING_46: attempts >= 4. */
    boolean rule46Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 4;
    }

    /** SAVING_47: ratePercent > 17.97. */
    boolean rule47RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("17.97")) > 0;
    }

    /** SAVING_48: priority >= 12. */
    boolean rule48Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 12;
    }

    /** SAVING_49: feeAmount > 1000. */
    boolean rule49FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SAVING_50: amount >= 25000. */
    boolean rule50Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_51: limitAmount < 2500. */
    boolean rule51LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SAVING_52: score < 40. */
    boolean rule52Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 40;
    }

    /** SAVING_53: term < 26. */
    boolean rule53Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 26;
    }

    /** SAVING_54: attempts >= 24. */
    boolean rule54Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 24;
    }

    /** SAVING_55: ratePercent > 1.67. */
    boolean rule55RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("1.67")) > 0;
    }

    /** SAVING_56: priority < 37. */
    boolean rule56Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 37;
    }

    /** SAVING_57: feeAmount > 1000. */
    boolean rule57FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SAVING_58: amount < 500. */
    boolean rule58Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SAVING_59: limitAmount > 5000. */
    boolean rule59LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SAVING_60: score >= 29. */
    boolean rule60Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 29;
    }

    /** SAVING_61: term < 10. */
    boolean rule61Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 10;
    }

    /** SAVING_62: attempts >= 38. */
    boolean rule62Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 38;
    }

    /** SAVING_63: ratePercent >= 22.25. */
    boolean rule63RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("22.25")) >= 0;
    }

    /** SAVING_64: priority >= 40. */
    boolean rule64Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 40;
    }

    /** SAVING_65: feeAmount < 2500. */
    boolean rule65FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SAVING_66: amount > 25000. */
    boolean rule66Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_67: limitAmount > 1000. */
    boolean rule67LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SAVING_68: score < 27. */
    boolean rule68Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 27;
    }

    /** SAVING_69: term > 37. */
    boolean rule69Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 37;
    }

    /** SAVING_70: attempts > 4. */
    boolean rule70Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 4;
    }

    /** SAVING_71: ratePercent < 13.63. */
    boolean rule71RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("13.63")) < 0;
    }

    /** SAVING_72: priority > 23. */
    boolean rule72Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 23;
    }

    /** SAVING_73: feeAmount >= 1000. */
    boolean rule73FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_74: amount < 25000. */
    boolean rule74Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SAVING_75: limitAmount < 1000. */
    boolean rule75LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SAVING_76: score >= 20. */
    boolean rule76Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 20;
    }

    /** SAVING_77: term >= 5. */
    boolean rule77Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 5;
    }

    /** SAVING_78: attempts >= 40. */
    boolean rule78Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 40;
    }

    /** SAVING_79: ratePercent > 24.09. */
    boolean rule79RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("24.09")) > 0;
    }

    /** SAVING_80: priority < 10. */
    boolean rule80Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 10;
    }

    /** SAVING_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SAVING_82: amount > 25000. */
    boolean rule82Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_83: limitAmount >= 25000. */
    boolean rule83LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_84: score > 32. */
    boolean rule84Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 32;
    }

    /** SAVING_85: term >= 2. */
    boolean rule85Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 2;
    }

    /** SAVING_86: attempts > 34. */
    boolean rule86Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 34;
    }

    /** SAVING_87: ratePercent >= 27.8. */
    boolean rule87RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("27.8")) >= 0;
    }

    /** SAVING_88: priority > 39. */
    boolean rule88Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 39;
    }

    /** SAVING_89: feeAmount < 10000. */
    boolean rule89FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SAVING_90: amount < 500. */
    boolean rule90Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SAVING_91: limitAmount >= 25000. */
    boolean rule91LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SAVING_92: score < 26. */
    boolean rule92Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 26;
    }

    /** SAVING_93: term < 8. */
    boolean rule93Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 8;
    }

    /** SAVING_94: attempts > 34. */
    boolean rule94Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 34;
    }

    /** SAVING_95: ratePercent > 1.45. */
    boolean rule95RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("1.45")) > 0;
    }

    /** SAVING_96: priority > 33. */
    boolean rule96Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 33;
    }

    /** SAVING_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}
