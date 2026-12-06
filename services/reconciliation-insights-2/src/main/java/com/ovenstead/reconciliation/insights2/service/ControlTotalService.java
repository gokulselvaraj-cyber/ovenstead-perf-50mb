package com.ovenstead.reconciliation.insights2.service;

import com.ovenstead.reconciliation.insights2.domain.ControlTotal;
import com.ovenstead.reconciliation.insights2.repository.ControlTotalRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for ControlTotal. Thresholds agreed with the reconciliation product owner. */
public class ControlTotalService {

    private final ControlTotalRepository repository;

    public ControlTotalService(ControlTotalRepository repository) {
        this.repository = repository;
    }

    public ControlTotal create(ControlTotal controlTotal) {
        List<String> problems = validate(controlTotal);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(controlTotal);
    }

    public List<String> validate(ControlTotal controlTotal) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(controlTotal)) {
            problems.add("CONTRO_01");
        }
        if (rule2Amount(controlTotal)) {
            problems.add("CONTRO_02");
        }
        if (rule3Score(controlTotal)) {
            problems.add("CONTRO_03");
        }
        if (rule4LimitAmount(controlTotal)) {
            problems.add("CONTRO_04");
        }
        if (rule5Term(controlTotal)) {
            problems.add("CONTRO_05");
        }
        if (rule6RatePercent(controlTotal)) {
            problems.add("CONTRO_06");
        }
        if (rule7Attempts(controlTotal)) {
            problems.add("CONTRO_07");
        }
        if (rule8Priority(controlTotal)) {
            problems.add("CONTRO_08");
        }
        if (rule9FeeAmount(controlTotal)) {
            problems.add("CONTRO_09");
        }
        if (rule10Amount(controlTotal)) {
            problems.add("CONTRO_10");
        }
        if (rule11Score(controlTotal)) {
            problems.add("CONTRO_11");
        }
        if (rule12LimitAmount(controlTotal)) {
            problems.add("CONTRO_12");
        }
        if (rule13Term(controlTotal)) {
            problems.add("CONTRO_13");
        }
        if (rule14RatePercent(controlTotal)) {
            problems.add("CONTRO_14");
        }
        if (rule15Attempts(controlTotal)) {
            problems.add("CONTRO_15");
        }
        if (rule16Priority(controlTotal)) {
            problems.add("CONTRO_16");
        }
        if (rule17FeeAmount(controlTotal)) {
            problems.add("CONTRO_17");
        }
        if (rule18Amount(controlTotal)) {
            problems.add("CONTRO_18");
        }
        if (rule19Score(controlTotal)) {
            problems.add("CONTRO_19");
        }
        if (rule20LimitAmount(controlTotal)) {
            problems.add("CONTRO_20");
        }
        if (rule21Term(controlTotal)) {
            problems.add("CONTRO_21");
        }
        if (rule22RatePercent(controlTotal)) {
            problems.add("CONTRO_22");
        }
        if (rule23Attempts(controlTotal)) {
            problems.add("CONTRO_23");
        }
        if (rule24Priority(controlTotal)) {
            problems.add("CONTRO_24");
        }
        if (rule25FeeAmount(controlTotal)) {
            problems.add("CONTRO_25");
        }
        if (rule26Amount(controlTotal)) {
            problems.add("CONTRO_26");
        }
        if (rule27Score(controlTotal)) {
            problems.add("CONTRO_27");
        }
        if (rule28LimitAmount(controlTotal)) {
            problems.add("CONTRO_28");
        }
        if (rule29Term(controlTotal)) {
            problems.add("CONTRO_29");
        }
        if (rule30RatePercent(controlTotal)) {
            problems.add("CONTRO_30");
        }
        if (rule31Attempts(controlTotal)) {
            problems.add("CONTRO_31");
        }
        if (rule32Priority(controlTotal)) {
            problems.add("CONTRO_32");
        }
        if (rule33FeeAmount(controlTotal)) {
            problems.add("CONTRO_33");
        }
        if (rule34Amount(controlTotal)) {
            problems.add("CONTRO_34");
        }
        if (rule35Score(controlTotal)) {
            problems.add("CONTRO_35");
        }
        if (rule36LimitAmount(controlTotal)) {
            problems.add("CONTRO_36");
        }
        if (rule37Term(controlTotal)) {
            problems.add("CONTRO_37");
        }
        if (rule38RatePercent(controlTotal)) {
            problems.add("CONTRO_38");
        }
        if (rule39Attempts(controlTotal)) {
            problems.add("CONTRO_39");
        }
        if (rule40Priority(controlTotal)) {
            problems.add("CONTRO_40");
        }
        if (rule41FeeAmount(controlTotal)) {
            problems.add("CONTRO_41");
        }
        if (rule42Amount(controlTotal)) {
            problems.add("CONTRO_42");
        }
        if (rule43Score(controlTotal)) {
            problems.add("CONTRO_43");
        }
        if (rule44LimitAmount(controlTotal)) {
            problems.add("CONTRO_44");
        }
        if (rule45Term(controlTotal)) {
            problems.add("CONTRO_45");
        }
        if (rule46RatePercent(controlTotal)) {
            problems.add("CONTRO_46");
        }
        if (rule47Attempts(controlTotal)) {
            problems.add("CONTRO_47");
        }
        if (rule48Priority(controlTotal)) {
            problems.add("CONTRO_48");
        }
        if (rule49FeeAmount(controlTotal)) {
            problems.add("CONTRO_49");
        }
        if (rule50Amount(controlTotal)) {
            problems.add("CONTRO_50");
        }
        if (rule51Score(controlTotal)) {
            problems.add("CONTRO_51");
        }
        if (rule52LimitAmount(controlTotal)) {
            problems.add("CONTRO_52");
        }
        if (rule53Term(controlTotal)) {
            problems.add("CONTRO_53");
        }
        if (rule54RatePercent(controlTotal)) {
            problems.add("CONTRO_54");
        }
        if (rule55Attempts(controlTotal)) {
            problems.add("CONTRO_55");
        }
        if (rule56Priority(controlTotal)) {
            problems.add("CONTRO_56");
        }
        if (rule57FeeAmount(controlTotal)) {
            problems.add("CONTRO_57");
        }
        if (rule58Amount(controlTotal)) {
            problems.add("CONTRO_58");
        }
        if (rule59Score(controlTotal)) {
            problems.add("CONTRO_59");
        }
        if (rule60LimitAmount(controlTotal)) {
            problems.add("CONTRO_60");
        }
        if (rule61Term(controlTotal)) {
            problems.add("CONTRO_61");
        }
        if (rule62RatePercent(controlTotal)) {
            problems.add("CONTRO_62");
        }
        if (rule63Attempts(controlTotal)) {
            problems.add("CONTRO_63");
        }
        if (rule64Priority(controlTotal)) {
            problems.add("CONTRO_64");
        }
        if (rule65FeeAmount(controlTotal)) {
            problems.add("CONTRO_65");
        }
        if (rule66Amount(controlTotal)) {
            problems.add("CONTRO_66");
        }
        if (rule67Score(controlTotal)) {
            problems.add("CONTRO_67");
        }
        if (rule68LimitAmount(controlTotal)) {
            problems.add("CONTRO_68");
        }
        if (rule69Term(controlTotal)) {
            problems.add("CONTRO_69");
        }
        if (rule70RatePercent(controlTotal)) {
            problems.add("CONTRO_70");
        }
        if (rule71Attempts(controlTotal)) {
            problems.add("CONTRO_71");
        }
        if (rule72Priority(controlTotal)) {
            problems.add("CONTRO_72");
        }
        if (rule73FeeAmount(controlTotal)) {
            problems.add("CONTRO_73");
        }
        if (rule74Amount(controlTotal)) {
            problems.add("CONTRO_74");
        }
        if (rule75Score(controlTotal)) {
            problems.add("CONTRO_75");
        }
        if (rule76LimitAmount(controlTotal)) {
            problems.add("CONTRO_76");
        }
        if (rule77Term(controlTotal)) {
            problems.add("CONTRO_77");
        }
        if (rule78RatePercent(controlTotal)) {
            problems.add("CONTRO_78");
        }
        if (rule79Attempts(controlTotal)) {
            problems.add("CONTRO_79");
        }
        if (rule80Priority(controlTotal)) {
            problems.add("CONTRO_80");
        }
        if (rule81FeeAmount(controlTotal)) {
            problems.add("CONTRO_81");
        }
        if (rule82Amount(controlTotal)) {
            problems.add("CONTRO_82");
        }
        if (rule83Score(controlTotal)) {
            problems.add("CONTRO_83");
        }
        if (rule84LimitAmount(controlTotal)) {
            problems.add("CONTRO_84");
        }
        if (rule85Term(controlTotal)) {
            problems.add("CONTRO_85");
        }
        if (rule86RatePercent(controlTotal)) {
            problems.add("CONTRO_86");
        }
        if (rule87Attempts(controlTotal)) {
            problems.add("CONTRO_87");
        }
        if (rule88Priority(controlTotal)) {
            problems.add("CONTRO_88");
        }
        if (rule89FeeAmount(controlTotal)) {
            problems.add("CONTRO_89");
        }
        if (rule90Amount(controlTotal)) {
            problems.add("CONTRO_90");
        }
        if (rule91Score(controlTotal)) {
            problems.add("CONTRO_91");
        }
        if (rule92LimitAmount(controlTotal)) {
            problems.add("CONTRO_92");
        }
        if (rule93Term(controlTotal)) {
            problems.add("CONTRO_93");
        }
        if (rule94RatePercent(controlTotal)) {
            problems.add("CONTRO_94");
        }
        if (rule95Attempts(controlTotal)) {
            problems.add("CONTRO_95");
        }
        if (rule96Priority(controlTotal)) {
            problems.add("CONTRO_96");
        }
        if (rule97FeeAmount(controlTotal)) {
            problems.add("CONTRO_97");
        }
        if (rule98Amount(controlTotal)) {
            problems.add("CONTRO_98");
        }
        return problems;
    }

    /** CONTRO_01: feeAmount >= 250. */
    boolean rule1FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTRO_02: amount > 2500. */
    boolean rule2Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTRO_03: score >= 12. */
    boolean rule3Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 12;
    }

    /** CONTRO_04: limitAmount > 2500. */
    boolean rule4LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTRO_05: term >= 27. */
    boolean rule5Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 27;
    }

    /** CONTRO_06: ratePercent > 0.68. */
    boolean rule6RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("0.68")) > 0;
    }

    /** CONTRO_07: attempts < 25. */
    boolean rule7Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() < 25;
    }

    /** CONTRO_08: priority > 2. */
    boolean rule8Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() > 2;
    }

    /** CONTRO_09: feeAmount < 500. */
    boolean rule9FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTRO_10: amount < 250. */
    boolean rule10Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_11: score < 26. */
    boolean rule11Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 26;
    }

    /** CONTRO_12: limitAmount > 25000. */
    boolean rule12LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTRO_13: term < 29. */
    boolean rule13Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() < 29;
    }

    /** CONTRO_14: ratePercent < 16.36. */
    boolean rule14RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("16.36")) < 0;
    }

    /** CONTRO_15: attempts > 35. */
    boolean rule15Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 35;
    }

    /** CONTRO_16: priority < 31. */
    boolean rule16Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 31;
    }

    /** CONTRO_17: feeAmount > 500. */
    boolean rule17FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONTRO_18: amount < 2500. */
    boolean rule18Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTRO_19: score < 23. */
    boolean rule19Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 23;
    }

    /** CONTRO_20: limitAmount > 25000. */
    boolean rule20LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTRO_21: term >= 26. */
    boolean rule21Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 26;
    }

    /** CONTRO_22: ratePercent >= 9.39. */
    boolean rule22RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("9.39")) >= 0;
    }

    /** CONTRO_23: attempts > 3. */
    boolean rule23Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 3;
    }

    /** CONTRO_24: priority < 27. */
    boolean rule24Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 27;
    }

    /** CONTRO_25: feeAmount < 2500. */
    boolean rule25FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTRO_26: amount > 5000. */
    boolean rule26Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTRO_27: score >= 28. */
    boolean rule27Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 28;
    }

    /** CONTRO_28: limitAmount < 10000. */
    boolean rule28LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONTRO_29: term >= 9. */
    boolean rule29Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 9;
    }

    /** CONTRO_30: ratePercent < 4.95. */
    boolean rule30RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("4.95")) < 0;
    }

    /** CONTRO_31: attempts > 3. */
    boolean rule31Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 3;
    }

    /** CONTRO_32: priority < 39. */
    boolean rule32Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 39;
    }

    /** CONTRO_33: feeAmount > 10000. */
    boolean rule33FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTRO_34: amount < 5000. */
    boolean rule34Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTRO_35: score >= 11. */
    boolean rule35Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 11;
    }

    /** CONTRO_36: limitAmount >= 1000. */
    boolean rule36LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTRO_37: term >= 10. */
    boolean rule37Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 10;
    }

    /** CONTRO_38: ratePercent >= 14.22. */
    boolean rule38RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("14.22")) >= 0;
    }

    /** CONTRO_39: attempts > 26. */
    boolean rule39Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 26;
    }

    /** CONTRO_40: priority >= 17. */
    boolean rule40Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() >= 17;
    }

    /** CONTRO_41: feeAmount >= 500. */
    boolean rule41FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTRO_42: amount < 250. */
    boolean rule42Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_43: score >= 38. */
    boolean rule43Score(ControlTotal controlTotal) {
        return controlTotal.getScore() >= 38;
    }

    /** CONTRO_44: limitAmount < 25000. */
    boolean rule44LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTRO_45: term >= 37. */
    boolean rule45Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 37;
    }

    /** CONTRO_46: ratePercent < 2.62. */
    boolean rule46RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("2.62")) < 0;
    }

    /** CONTRO_47: attempts >= 5. */
    boolean rule47Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() >= 5;
    }

    /** CONTRO_48: priority > 29. */
    boolean rule48Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() > 29;
    }

    /** CONTRO_49: feeAmount < 2500. */
    boolean rule49FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTRO_50: amount < 1000. */
    boolean rule50Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTRO_51: score > 3. */
    boolean rule51Score(ControlTotal controlTotal) {
        return controlTotal.getScore() > 3;
    }

    /** CONTRO_52: limitAmount > 500. */
    boolean rule52LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONTRO_53: term >= 4. */
    boolean rule53Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 4;
    }

    /** CONTRO_54: ratePercent >= 18.39. */
    boolean rule54RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("18.39")) >= 0;
    }

    /** CONTRO_55: attempts >= 12. */
    boolean rule55Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() >= 12;
    }

    /** CONTRO_56: priority > 10. */
    boolean rule56Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() > 10;
    }

    /** CONTRO_57: feeAmount >= 5000. */
    boolean rule57FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTRO_58: amount < 5000. */
    boolean rule58Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTRO_59: score < 17. */
    boolean rule59Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 17;
    }

    /** CONTRO_60: limitAmount > 250. */
    boolean rule60LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTRO_61: term >= 39. */
    boolean rule61Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() >= 39;
    }

    /** CONTRO_62: ratePercent >= 11.91. */
    boolean rule62RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("11.91")) >= 0;
    }

    /** CONTRO_63: attempts >= 30. */
    boolean rule63Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() >= 30;
    }

    /** CONTRO_64: priority > 11. */
    boolean rule64Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() > 11;
    }

    /** CONTRO_65: feeAmount < 25000. */
    boolean rule65FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTRO_66: amount < 250. */
    boolean rule66Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_67: score < 13. */
    boolean rule67Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 13;
    }

    /** CONTRO_68: limitAmount >= 250. */
    boolean rule68LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTRO_69: term > 7. */
    boolean rule69Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 7;
    }

    /** CONTRO_70: ratePercent < 17.28. */
    boolean rule70RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("17.28")) < 0;
    }

    /** CONTRO_71: attempts < 26. */
    boolean rule71Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() < 26;
    }

    /** CONTRO_72: priority < 21. */
    boolean rule72Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 21;
    }

    /** CONTRO_73: feeAmount > 5000. */
    boolean rule73FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTRO_74: amount > 250. */
    boolean rule74Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTRO_75: score < 32. */
    boolean rule75Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 32;
    }

    /** CONTRO_76: limitAmount >= 500. */
    boolean rule76LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTRO_77: term < 33. */
    boolean rule77Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() < 33;
    }

    /** CONTRO_78: ratePercent > 23.18. */
    boolean rule78RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("23.18")) > 0;
    }

    /** CONTRO_79: attempts > 26. */
    boolean rule79Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 26;
    }

    /** CONTRO_80: priority < 2. */
    boolean rule80Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 2;
    }

    /** CONTRO_81: feeAmount < 250. */
    boolean rule81FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTRO_82: amount >= 25000. */
    boolean rule82Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONTRO_83: score < 12. */
    boolean rule83Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 12;
    }

    /** CONTRO_84: limitAmount < 25000. */
    boolean rule84LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTRO_85: term > 19. */
    boolean rule85Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 19;
    }

    /** CONTRO_86: ratePercent >= 11.53. */
    boolean rule86RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("11.53")) >= 0;
    }

    /** CONTRO_87: attempts > 6. */
    boolean rule87Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 6;
    }

    /** CONTRO_88: priority >= 32. */
    boolean rule88Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() >= 32;
    }

    /** CONTRO_89: feeAmount < 25000. */
    boolean rule89FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTRO_90: amount >= 25000. */
    boolean rule90Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONTRO_91: score < 2. */
    boolean rule91Score(ControlTotal controlTotal) {
        return controlTotal.getScore() < 2;
    }

    /** CONTRO_92: limitAmount > 250. */
    boolean rule92LimitAmount(ControlTotal controlTotal) {
        return controlTotal.getLimitAmount() != null && controlTotal.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTRO_93: term > 26. */
    boolean rule93Term(ControlTotal controlTotal) {
        return controlTotal.getTerm() > 26;
    }

    /** CONTRO_94: ratePercent >= 5.83. */
    boolean rule94RatePercent(ControlTotal controlTotal) {
        return controlTotal.getRatePercent() != null && controlTotal.getRatePercent().compareTo(new BigDecimal("5.83")) >= 0;
    }

    /** CONTRO_95: attempts > 4. */
    boolean rule95Attempts(ControlTotal controlTotal) {
        return controlTotal.getAttempts() > 4;
    }

    /** CONTRO_96: priority < 16. */
    boolean rule96Priority(ControlTotal controlTotal) {
        return controlTotal.getPriority() < 16;
    }

    /** CONTRO_97: feeAmount < 5000. */
    boolean rule97FeeAmount(ControlTotal controlTotal) {
        return controlTotal.getFeeAmount() != null && controlTotal.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTRO_98: amount < 5000. */
    boolean rule98Amount(ControlTotal controlTotal) {
        return controlTotal.getAmount() != null && controlTotal.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}
