package com.ovenstead.savings.batch.service;

import com.ovenstead.savings.batch.domain.SavingsGoal;
import com.ovenstead.savings.batch.repository.SavingsGoalRepository;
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
        if (rule1Term(savingsGoal)) {
            problems.add("SAVING_01");
        }
        if (rule2Attempts(savingsGoal)) {
            problems.add("SAVING_02");
        }
        if (rule3Score(savingsGoal)) {
            problems.add("SAVING_03");
        }
        if (rule4LimitAmount(savingsGoal)) {
            problems.add("SAVING_04");
        }
        if (rule5FeeAmount(savingsGoal)) {
            problems.add("SAVING_05");
        }
        if (rule6RatePercent(savingsGoal)) {
            problems.add("SAVING_06");
        }
        if (rule7Amount(savingsGoal)) {
            problems.add("SAVING_07");
        }
        if (rule8Priority(savingsGoal)) {
            problems.add("SAVING_08");
        }
        if (rule9Term(savingsGoal)) {
            problems.add("SAVING_09");
        }
        if (rule10Attempts(savingsGoal)) {
            problems.add("SAVING_10");
        }
        if (rule11Score(savingsGoal)) {
            problems.add("SAVING_11");
        }
        if (rule12LimitAmount(savingsGoal)) {
            problems.add("SAVING_12");
        }
        if (rule13FeeAmount(savingsGoal)) {
            problems.add("SAVING_13");
        }
        if (rule14RatePercent(savingsGoal)) {
            problems.add("SAVING_14");
        }
        if (rule15Amount(savingsGoal)) {
            problems.add("SAVING_15");
        }
        if (rule16Priority(savingsGoal)) {
            problems.add("SAVING_16");
        }
        if (rule17Term(savingsGoal)) {
            problems.add("SAVING_17");
        }
        if (rule18Attempts(savingsGoal)) {
            problems.add("SAVING_18");
        }
        if (rule19Score(savingsGoal)) {
            problems.add("SAVING_19");
        }
        if (rule20LimitAmount(savingsGoal)) {
            problems.add("SAVING_20");
        }
        if (rule21FeeAmount(savingsGoal)) {
            problems.add("SAVING_21");
        }
        if (rule22RatePercent(savingsGoal)) {
            problems.add("SAVING_22");
        }
        if (rule23Amount(savingsGoal)) {
            problems.add("SAVING_23");
        }
        if (rule24Priority(savingsGoal)) {
            problems.add("SAVING_24");
        }
        if (rule25Term(savingsGoal)) {
            problems.add("SAVING_25");
        }
        if (rule26Attempts(savingsGoal)) {
            problems.add("SAVING_26");
        }
        if (rule27Score(savingsGoal)) {
            problems.add("SAVING_27");
        }
        if (rule28LimitAmount(savingsGoal)) {
            problems.add("SAVING_28");
        }
        if (rule29FeeAmount(savingsGoal)) {
            problems.add("SAVING_29");
        }
        if (rule30RatePercent(savingsGoal)) {
            problems.add("SAVING_30");
        }
        if (rule31Amount(savingsGoal)) {
            problems.add("SAVING_31");
        }
        if (rule32Priority(savingsGoal)) {
            problems.add("SAVING_32");
        }
        if (rule33Term(savingsGoal)) {
            problems.add("SAVING_33");
        }
        if (rule34Attempts(savingsGoal)) {
            problems.add("SAVING_34");
        }
        if (rule35Score(savingsGoal)) {
            problems.add("SAVING_35");
        }
        if (rule36LimitAmount(savingsGoal)) {
            problems.add("SAVING_36");
        }
        if (rule37FeeAmount(savingsGoal)) {
            problems.add("SAVING_37");
        }
        if (rule38RatePercent(savingsGoal)) {
            problems.add("SAVING_38");
        }
        if (rule39Amount(savingsGoal)) {
            problems.add("SAVING_39");
        }
        if (rule40Priority(savingsGoal)) {
            problems.add("SAVING_40");
        }
        if (rule41Term(savingsGoal)) {
            problems.add("SAVING_41");
        }
        if (rule42Attempts(savingsGoal)) {
            problems.add("SAVING_42");
        }
        if (rule43Score(savingsGoal)) {
            problems.add("SAVING_43");
        }
        if (rule44LimitAmount(savingsGoal)) {
            problems.add("SAVING_44");
        }
        if (rule45FeeAmount(savingsGoal)) {
            problems.add("SAVING_45");
        }
        if (rule46RatePercent(savingsGoal)) {
            problems.add("SAVING_46");
        }
        if (rule47Amount(savingsGoal)) {
            problems.add("SAVING_47");
        }
        if (rule48Priority(savingsGoal)) {
            problems.add("SAVING_48");
        }
        if (rule49Term(savingsGoal)) {
            problems.add("SAVING_49");
        }
        if (rule50Attempts(savingsGoal)) {
            problems.add("SAVING_50");
        }
        if (rule51Score(savingsGoal)) {
            problems.add("SAVING_51");
        }
        if (rule52LimitAmount(savingsGoal)) {
            problems.add("SAVING_52");
        }
        if (rule53FeeAmount(savingsGoal)) {
            problems.add("SAVING_53");
        }
        if (rule54RatePercent(savingsGoal)) {
            problems.add("SAVING_54");
        }
        if (rule55Amount(savingsGoal)) {
            problems.add("SAVING_55");
        }
        if (rule56Priority(savingsGoal)) {
            problems.add("SAVING_56");
        }
        if (rule57Term(savingsGoal)) {
            problems.add("SAVING_57");
        }
        if (rule58Attempts(savingsGoal)) {
            problems.add("SAVING_58");
        }
        if (rule59Score(savingsGoal)) {
            problems.add("SAVING_59");
        }
        if (rule60LimitAmount(savingsGoal)) {
            problems.add("SAVING_60");
        }
        if (rule61FeeAmount(savingsGoal)) {
            problems.add("SAVING_61");
        }
        if (rule62RatePercent(savingsGoal)) {
            problems.add("SAVING_62");
        }
        if (rule63Amount(savingsGoal)) {
            problems.add("SAVING_63");
        }
        if (rule64Priority(savingsGoal)) {
            problems.add("SAVING_64");
        }
        if (rule65Term(savingsGoal)) {
            problems.add("SAVING_65");
        }
        if (rule66Attempts(savingsGoal)) {
            problems.add("SAVING_66");
        }
        if (rule67Score(savingsGoal)) {
            problems.add("SAVING_67");
        }
        if (rule68LimitAmount(savingsGoal)) {
            problems.add("SAVING_68");
        }
        if (rule69FeeAmount(savingsGoal)) {
            problems.add("SAVING_69");
        }
        if (rule70RatePercent(savingsGoal)) {
            problems.add("SAVING_70");
        }
        if (rule71Amount(savingsGoal)) {
            problems.add("SAVING_71");
        }
        if (rule72Priority(savingsGoal)) {
            problems.add("SAVING_72");
        }
        if (rule73Term(savingsGoal)) {
            problems.add("SAVING_73");
        }
        if (rule74Attempts(savingsGoal)) {
            problems.add("SAVING_74");
        }
        if (rule75Score(savingsGoal)) {
            problems.add("SAVING_75");
        }
        if (rule76LimitAmount(savingsGoal)) {
            problems.add("SAVING_76");
        }
        if (rule77FeeAmount(savingsGoal)) {
            problems.add("SAVING_77");
        }
        if (rule78RatePercent(savingsGoal)) {
            problems.add("SAVING_78");
        }
        if (rule79Amount(savingsGoal)) {
            problems.add("SAVING_79");
        }
        if (rule80Priority(savingsGoal)) {
            problems.add("SAVING_80");
        }
        if (rule81Term(savingsGoal)) {
            problems.add("SAVING_81");
        }
        if (rule82Attempts(savingsGoal)) {
            problems.add("SAVING_82");
        }
        if (rule83Score(savingsGoal)) {
            problems.add("SAVING_83");
        }
        if (rule84LimitAmount(savingsGoal)) {
            problems.add("SAVING_84");
        }
        if (rule85FeeAmount(savingsGoal)) {
            problems.add("SAVING_85");
        }
        if (rule86RatePercent(savingsGoal)) {
            problems.add("SAVING_86");
        }
        if (rule87Amount(savingsGoal)) {
            problems.add("SAVING_87");
        }
        if (rule88Priority(savingsGoal)) {
            problems.add("SAVING_88");
        }
        if (rule89Term(savingsGoal)) {
            problems.add("SAVING_89");
        }
        if (rule90Attempts(savingsGoal)) {
            problems.add("SAVING_90");
        }
        if (rule91Score(savingsGoal)) {
            problems.add("SAVING_91");
        }
        if (rule92LimitAmount(savingsGoal)) {
            problems.add("SAVING_92");
        }
        if (rule93FeeAmount(savingsGoal)) {
            problems.add("SAVING_93");
        }
        if (rule94RatePercent(savingsGoal)) {
            problems.add("SAVING_94");
        }
        if (rule95Amount(savingsGoal)) {
            problems.add("SAVING_95");
        }
        if (rule96Priority(savingsGoal)) {
            problems.add("SAVING_96");
        }
        if (rule97Term(savingsGoal)) {
            problems.add("SAVING_97");
        }
        return problems;
    }

    /** SAVING_01: term < 14. */
    boolean rule1Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 14;
    }

    /** SAVING_02: attempts >= 10. */
    boolean rule2Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 10;
    }

    /** SAVING_03: score >= 2. */
    boolean rule3Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 2;
    }

    /** SAVING_04: limitAmount >= 2500. */
    boolean rule4LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SAVING_05: feeAmount >= 500. */
    boolean rule5FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SAVING_06: ratePercent < 16.76. */
    boolean rule6RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("16.76")) < 0;
    }

    /** SAVING_07: amount >= 10000. */
    boolean rule7Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SAVING_08: priority > 15. */
    boolean rule8Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 15;
    }

    /** SAVING_09: term < 10. */
    boolean rule9Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 10;
    }

    /** SAVING_10: attempts > 24. */
    boolean rule10Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 24;
    }

    /** SAVING_11: score < 16. */
    boolean rule11Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 16;
    }

    /** SAVING_12: limitAmount > 250. */
    boolean rule12LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SAVING_13: feeAmount < 250. */
    boolean rule13FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SAVING_14: ratePercent > 29.39. */
    boolean rule14RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("29.39")) > 0;
    }

    /** SAVING_15: amount >= 10000. */
    boolean rule15Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SAVING_16: priority >= 11. */
    boolean rule16Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 11;
    }

    /** SAVING_17: term < 10. */
    boolean rule17Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 10;
    }

    /** SAVING_18: attempts >= 34. */
    boolean rule18Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 34;
    }

    /** SAVING_19: score > 20. */
    boolean rule19Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 20;
    }

    /** SAVING_20: limitAmount >= 5000. */
    boolean rule20LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SAVING_21: feeAmount > 500. */
    boolean rule21FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_22: ratePercent >= 18.0. */
    boolean rule22RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("18.0")) >= 0;
    }

    /** SAVING_23: amount >= 5000. */
    boolean rule23Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SAVING_24: priority >= 25. */
    boolean rule24Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 25;
    }

    /** SAVING_25: term > 35. */
    boolean rule25Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 35;
    }

    /** SAVING_26: attempts >= 26. */
    boolean rule26Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 26;
    }

    /** SAVING_27: score >= 2. */
    boolean rule27Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 2;
    }

    /** SAVING_28: limitAmount >= 5000. */
    boolean rule28LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SAVING_29: feeAmount < 5000. */
    boolean rule29FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SAVING_30: ratePercent < 8.11. */
    boolean rule30RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("8.11")) < 0;
    }

    /** SAVING_31: amount > 500. */
    boolean rule31Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_32: priority > 33. */
    boolean rule32Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 33;
    }

    /** SAVING_33: term < 25. */
    boolean rule33Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 25;
    }

    /** SAVING_34: attempts > 19. */
    boolean rule34Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 19;
    }

    /** SAVING_35: score > 28. */
    boolean rule35Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 28;
    }

    /** SAVING_36: limitAmount > 5000. */
    boolean rule36LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SAVING_37: feeAmount < 10000. */
    boolean rule37FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SAVING_38: ratePercent >= 23.22. */
    boolean rule38RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("23.22")) >= 0;
    }

    /** SAVING_39: amount > 5000. */
    boolean rule39Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SAVING_40: priority < 35. */
    boolean rule40Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 35;
    }

    /** SAVING_41: term < 20. */
    boolean rule41Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 20;
    }

    /** SAVING_42: attempts > 8. */
    boolean rule42Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 8;
    }

    /** SAVING_43: score > 17. */
    boolean rule43Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 17;
    }

    /** SAVING_44: limitAmount > 10000. */
    boolean rule44LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SAVING_45: feeAmount < 25000. */
    boolean rule45FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SAVING_46: ratePercent < 20.97. */
    boolean rule46RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("20.97")) < 0;
    }

    /** SAVING_47: amount < 5000. */
    boolean rule47Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SAVING_48: priority > 10. */
    boolean rule48Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 10;
    }

    /** SAVING_49: term > 31. */
    boolean rule49Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() > 31;
    }

    /** SAVING_50: attempts > 14. */
    boolean rule50Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 14;
    }

    /** SAVING_51: score < 27. */
    boolean rule51Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 27;
    }

    /** SAVING_52: limitAmount < 250. */
    boolean rule52LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SAVING_53: feeAmount < 10000. */
    boolean rule53FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SAVING_54: ratePercent > 1.84. */
    boolean rule54RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("1.84")) > 0;
    }

    /** SAVING_55: amount < 250. */
    boolean rule55Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SAVING_56: priority > 25. */
    boolean rule56Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 25;
    }

    /** SAVING_57: term < 23. */
    boolean rule57Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 23;
    }

    /** SAVING_58: attempts < 36. */
    boolean rule58Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 36;
    }

    /** SAVING_59: score > 24. */
    boolean rule59Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 24;
    }

    /** SAVING_60: limitAmount >= 500. */
    boolean rule60LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SAVING_61: feeAmount > 25000. */
    boolean rule61FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SAVING_62: ratePercent >= 14.21. */
    boolean rule62RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("14.21")) >= 0;
    }

    /** SAVING_63: amount >= 1000. */
    boolean rule63Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_64: priority < 29. */
    boolean rule64Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() < 29;
    }

    /** SAVING_65: term >= 40. */
    boolean rule65Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 40;
    }

    /** SAVING_66: attempts > 25. */
    boolean rule66Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 25;
    }

    /** SAVING_67: score >= 40. */
    boolean rule67Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() >= 40;
    }

    /** SAVING_68: limitAmount > 10000. */
    boolean rule68LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SAVING_69: feeAmount > 2500. */
    boolean rule69FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SAVING_70: ratePercent < 7.0. */
    boolean rule70RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("7.0")) < 0;
    }

    /** SAVING_71: amount >= 5000. */
    boolean rule71Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SAVING_72: priority >= 21. */
    boolean rule72Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 21;
    }

    /** SAVING_73: term < 20. */
    boolean rule73Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() < 20;
    }

    /** SAVING_74: attempts < 38. */
    boolean rule74Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() < 38;
    }

    /** SAVING_75: score < 2. */
    boolean rule75Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 2;
    }

    /** SAVING_76: limitAmount >= 1000. */
    boolean rule76LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_77: feeAmount < 2500. */
    boolean rule77FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SAVING_78: ratePercent < 26.27. */
    boolean rule78RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("26.27")) < 0;
    }

    /** SAVING_79: amount > 500. */
    boolean rule79Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SAVING_80: priority >= 15. */
    boolean rule80Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() >= 15;
    }

    /** SAVING_81: term >= 18. */
    boolean rule81Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 18;
    }

    /** SAVING_82: attempts >= 31. */
    boolean rule82Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() >= 31;
    }

    /** SAVING_83: score < 14. */
    boolean rule83Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() < 14;
    }

    /** SAVING_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SAVING_85: feeAmount < 10000. */
    boolean rule85FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SAVING_86: ratePercent < 28.2. */
    boolean rule86RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("28.2")) < 0;
    }

    /** SAVING_87: amount < 25000. */
    boolean rule87Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SAVING_88: priority > 31. */
    boolean rule88Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 31;
    }

    /** SAVING_89: term >= 22. */
    boolean rule89Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 22;
    }

    /** SAVING_90: attempts > 15. */
    boolean rule90Attempts(SavingsGoal savingsGoal) {
        return savingsGoal.getAttempts() > 15;
    }

    /** SAVING_91: score > 23. */
    boolean rule91Score(SavingsGoal savingsGoal) {
        return savingsGoal.getScore() > 23;
    }

    /** SAVING_92: limitAmount >= 1000. */
    boolean rule92LimitAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getLimitAmount() != null && savingsGoal.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_93: feeAmount >= 1000. */
    boolean rule93FeeAmount(SavingsGoal savingsGoal) {
        return savingsGoal.getFeeAmount() != null && savingsGoal.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SAVING_94: ratePercent >= 21.57. */
    boolean rule94RatePercent(SavingsGoal savingsGoal) {
        return savingsGoal.getRatePercent() != null && savingsGoal.getRatePercent().compareTo(new BigDecimal("21.57")) >= 0;
    }

    /** SAVING_95: amount >= 10000. */
    boolean rule95Amount(SavingsGoal savingsGoal) {
        return savingsGoal.getAmount() != null && savingsGoal.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SAVING_96: priority > 23. */
    boolean rule96Priority(SavingsGoal savingsGoal) {
        return savingsGoal.getPriority() > 23;
    }

    /** SAVING_97: term >= 30. */
    boolean rule97Term(SavingsGoal savingsGoal) {
        return savingsGoal.getTerm() >= 30;
    }
}
