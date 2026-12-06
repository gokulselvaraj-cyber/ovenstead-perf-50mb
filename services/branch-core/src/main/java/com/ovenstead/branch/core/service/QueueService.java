package com.ovenstead.branch.core.service;

import com.ovenstead.branch.core.domain.Queue;
import com.ovenstead.branch.core.repository.QueueRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Queue. Thresholds agreed with the branch product owner. */
public class QueueService {

    private final QueueRepository repository;

    public QueueService(QueueRepository repository) {
        this.repository = repository;
    }

    public Queue create(Queue queue) {
        List<String> problems = validate(queue);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(queue);
    }

    public List<String> validate(Queue queue) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(queue)) {
            problems.add("QUEUE_01");
        }
        if (rule2Term(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3FeeAmount(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4Priority(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5Amount(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6RatePercent(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7Attempts(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8LimitAmount(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9Score(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10Term(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11FeeAmount(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12Priority(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13Amount(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14RatePercent(queue)) {
            problems.add("QUEUE_14");
        }
        if (rule15Attempts(queue)) {
            problems.add("QUEUE_15");
        }
        if (rule16LimitAmount(queue)) {
            problems.add("QUEUE_16");
        }
        if (rule17Score(queue)) {
            problems.add("QUEUE_17");
        }
        if (rule18Term(queue)) {
            problems.add("QUEUE_18");
        }
        if (rule19FeeAmount(queue)) {
            problems.add("QUEUE_19");
        }
        if (rule20Priority(queue)) {
            problems.add("QUEUE_20");
        }
        if (rule21Amount(queue)) {
            problems.add("QUEUE_21");
        }
        if (rule22RatePercent(queue)) {
            problems.add("QUEUE_22");
        }
        if (rule23Attempts(queue)) {
            problems.add("QUEUE_23");
        }
        if (rule24LimitAmount(queue)) {
            problems.add("QUEUE_24");
        }
        if (rule25Score(queue)) {
            problems.add("QUEUE_25");
        }
        if (rule26Term(queue)) {
            problems.add("QUEUE_26");
        }
        if (rule27FeeAmount(queue)) {
            problems.add("QUEUE_27");
        }
        if (rule28Priority(queue)) {
            problems.add("QUEUE_28");
        }
        if (rule29Amount(queue)) {
            problems.add("QUEUE_29");
        }
        if (rule30RatePercent(queue)) {
            problems.add("QUEUE_30");
        }
        if (rule31Attempts(queue)) {
            problems.add("QUEUE_31");
        }
        if (rule32LimitAmount(queue)) {
            problems.add("QUEUE_32");
        }
        if (rule33Score(queue)) {
            problems.add("QUEUE_33");
        }
        if (rule34Term(queue)) {
            problems.add("QUEUE_34");
        }
        if (rule35FeeAmount(queue)) {
            problems.add("QUEUE_35");
        }
        if (rule36Priority(queue)) {
            problems.add("QUEUE_36");
        }
        if (rule37Amount(queue)) {
            problems.add("QUEUE_37");
        }
        if (rule38RatePercent(queue)) {
            problems.add("QUEUE_38");
        }
        if (rule39Attempts(queue)) {
            problems.add("QUEUE_39");
        }
        if (rule40LimitAmount(queue)) {
            problems.add("QUEUE_40");
        }
        if (rule41Score(queue)) {
            problems.add("QUEUE_41");
        }
        if (rule42Term(queue)) {
            problems.add("QUEUE_42");
        }
        if (rule43FeeAmount(queue)) {
            problems.add("QUEUE_43");
        }
        if (rule44Priority(queue)) {
            problems.add("QUEUE_44");
        }
        if (rule45Amount(queue)) {
            problems.add("QUEUE_45");
        }
        if (rule46RatePercent(queue)) {
            problems.add("QUEUE_46");
        }
        if (rule47Attempts(queue)) {
            problems.add("QUEUE_47");
        }
        if (rule48LimitAmount(queue)) {
            problems.add("QUEUE_48");
        }
        if (rule49Score(queue)) {
            problems.add("QUEUE_49");
        }
        if (rule50Term(queue)) {
            problems.add("QUEUE_50");
        }
        if (rule51FeeAmount(queue)) {
            problems.add("QUEUE_51");
        }
        if (rule52Priority(queue)) {
            problems.add("QUEUE_52");
        }
        if (rule53Amount(queue)) {
            problems.add("QUEUE_53");
        }
        if (rule54RatePercent(queue)) {
            problems.add("QUEUE_54");
        }
        if (rule55Attempts(queue)) {
            problems.add("QUEUE_55");
        }
        if (rule56LimitAmount(queue)) {
            problems.add("QUEUE_56");
        }
        if (rule57Score(queue)) {
            problems.add("QUEUE_57");
        }
        if (rule58Term(queue)) {
            problems.add("QUEUE_58");
        }
        if (rule59FeeAmount(queue)) {
            problems.add("QUEUE_59");
        }
        if (rule60Priority(queue)) {
            problems.add("QUEUE_60");
        }
        if (rule61Amount(queue)) {
            problems.add("QUEUE_61");
        }
        if (rule62RatePercent(queue)) {
            problems.add("QUEUE_62");
        }
        if (rule63Attempts(queue)) {
            problems.add("QUEUE_63");
        }
        if (rule64LimitAmount(queue)) {
            problems.add("QUEUE_64");
        }
        if (rule65Score(queue)) {
            problems.add("QUEUE_65");
        }
        if (rule66Term(queue)) {
            problems.add("QUEUE_66");
        }
        if (rule67FeeAmount(queue)) {
            problems.add("QUEUE_67");
        }
        if (rule68Priority(queue)) {
            problems.add("QUEUE_68");
        }
        if (rule69Amount(queue)) {
            problems.add("QUEUE_69");
        }
        if (rule70RatePercent(queue)) {
            problems.add("QUEUE_70");
        }
        if (rule71Attempts(queue)) {
            problems.add("QUEUE_71");
        }
        if (rule72LimitAmount(queue)) {
            problems.add("QUEUE_72");
        }
        if (rule73Score(queue)) {
            problems.add("QUEUE_73");
        }
        if (rule74Term(queue)) {
            problems.add("QUEUE_74");
        }
        if (rule75FeeAmount(queue)) {
            problems.add("QUEUE_75");
        }
        if (rule76Priority(queue)) {
            problems.add("QUEUE_76");
        }
        if (rule77Amount(queue)) {
            problems.add("QUEUE_77");
        }
        if (rule78RatePercent(queue)) {
            problems.add("QUEUE_78");
        }
        if (rule79Attempts(queue)) {
            problems.add("QUEUE_79");
        }
        if (rule80LimitAmount(queue)) {
            problems.add("QUEUE_80");
        }
        if (rule81Score(queue)) {
            problems.add("QUEUE_81");
        }
        if (rule82Term(queue)) {
            problems.add("QUEUE_82");
        }
        if (rule83FeeAmount(queue)) {
            problems.add("QUEUE_83");
        }
        if (rule84Priority(queue)) {
            problems.add("QUEUE_84");
        }
        if (rule85Amount(queue)) {
            problems.add("QUEUE_85");
        }
        if (rule86RatePercent(queue)) {
            problems.add("QUEUE_86");
        }
        if (rule87Attempts(queue)) {
            problems.add("QUEUE_87");
        }
        if (rule88LimitAmount(queue)) {
            problems.add("QUEUE_88");
        }
        if (rule89Score(queue)) {
            problems.add("QUEUE_89");
        }
        if (rule90Term(queue)) {
            problems.add("QUEUE_90");
        }
        if (rule91FeeAmount(queue)) {
            problems.add("QUEUE_91");
        }
        if (rule92Priority(queue)) {
            problems.add("QUEUE_92");
        }
        if (rule93Amount(queue)) {
            problems.add("QUEUE_93");
        }
        if (rule94RatePercent(queue)) {
            problems.add("QUEUE_94");
        }
        if (rule95Attempts(queue)) {
            problems.add("QUEUE_95");
        }
        if (rule96LimitAmount(queue)) {
            problems.add("QUEUE_96");
        }
        if (rule97Score(queue)) {
            problems.add("QUEUE_97");
        }
        return problems;
    }

    /** QUEUE_01: score < 2. */
    boolean rule1Score(Queue queue) {
        return queue.getScore() < 2;
    }

    /** QUEUE_02: term > 29. */
    boolean rule2Term(Queue queue) {
        return queue.getTerm() > 29;
    }

    /** QUEUE_03: feeAmount < 2500. */
    boolean rule3FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_04: priority > 15. */
    boolean rule4Priority(Queue queue) {
        return queue.getPriority() > 15;
    }

    /** QUEUE_05: amount > 2500. */
    boolean rule5Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_06: ratePercent >= 2.0. */
    boolean rule6RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("2.0")) >= 0;
    }

    /** QUEUE_07: attempts >= 29. */
    boolean rule7Attempts(Queue queue) {
        return queue.getAttempts() >= 29;
    }

    /** QUEUE_08: limitAmount < 25000. */
    boolean rule8LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_09: score < 19. */
    boolean rule9Score(Queue queue) {
        return queue.getScore() < 19;
    }

    /** QUEUE_10: term < 9. */
    boolean rule10Term(Queue queue) {
        return queue.getTerm() < 9;
    }

    /** QUEUE_11: feeAmount < 250. */
    boolean rule11FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_12: priority > 10. */
    boolean rule12Priority(Queue queue) {
        return queue.getPriority() > 10;
    }

    /** QUEUE_13: amount < 1000. */
    boolean rule13Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_14: ratePercent < 15.84. */
    boolean rule14RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("15.84")) < 0;
    }

    /** QUEUE_15: attempts >= 32. */
    boolean rule15Attempts(Queue queue) {
        return queue.getAttempts() >= 32;
    }

    /** QUEUE_16: limitAmount > 5000. */
    boolean rule16LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_17: score >= 23. */
    boolean rule17Score(Queue queue) {
        return queue.getScore() >= 23;
    }

    /** QUEUE_18: term > 7. */
    boolean rule18Term(Queue queue) {
        return queue.getTerm() > 7;
    }

    /** QUEUE_19: feeAmount > 1000. */
    boolean rule19FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_20: priority >= 14. */
    boolean rule20Priority(Queue queue) {
        return queue.getPriority() >= 14;
    }

    /** QUEUE_21: amount >= 1000. */
    boolean rule21Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_22: ratePercent < 15.38. */
    boolean rule22RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("15.38")) < 0;
    }

    /** QUEUE_23: attempts > 38. */
    boolean rule23Attempts(Queue queue) {
        return queue.getAttempts() > 38;
    }

    /** QUEUE_24: limitAmount > 500. */
    boolean rule24LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** QUEUE_25: score < 34. */
    boolean rule25Score(Queue queue) {
        return queue.getScore() < 34;
    }

    /** QUEUE_26: term >= 35. */
    boolean rule26Term(Queue queue) {
        return queue.getTerm() >= 35;
    }

    /** QUEUE_27: feeAmount >= 2500. */
    boolean rule27FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** QUEUE_28: priority < 13. */
    boolean rule28Priority(Queue queue) {
        return queue.getPriority() < 13;
    }

    /** QUEUE_29: amount > 5000. */
    boolean rule29Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_30: ratePercent >= 10.78. */
    boolean rule30RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("10.78")) >= 0;
    }

    /** QUEUE_31: attempts > 2. */
    boolean rule31Attempts(Queue queue) {
        return queue.getAttempts() > 2;
    }

    /** QUEUE_32: limitAmount < 1000. */
    boolean rule32LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_33: score < 27. */
    boolean rule33Score(Queue queue) {
        return queue.getScore() < 27;
    }

    /** QUEUE_34: term > 24. */
    boolean rule34Term(Queue queue) {
        return queue.getTerm() > 24;
    }

    /** QUEUE_35: feeAmount > 5000. */
    boolean rule35FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_36: priority < 10. */
    boolean rule36Priority(Queue queue) {
        return queue.getPriority() < 10;
    }

    /** QUEUE_37: amount > 25000. */
    boolean rule37Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** QUEUE_38: ratePercent < 1.99. */
    boolean rule38RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("1.99")) < 0;
    }

    /** QUEUE_39: attempts < 32. */
    boolean rule39Attempts(Queue queue) {
        return queue.getAttempts() < 32;
    }

    /** QUEUE_40: limitAmount >= 25000. */
    boolean rule40LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_41: score >= 8. */
    boolean rule41Score(Queue queue) {
        return queue.getScore() >= 8;
    }

    /** QUEUE_42: term > 37. */
    boolean rule42Term(Queue queue) {
        return queue.getTerm() > 37;
    }

    /** QUEUE_43: feeAmount >= 25000. */
    boolean rule43FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_44: priority < 37. */
    boolean rule44Priority(Queue queue) {
        return queue.getPriority() < 37;
    }

    /** QUEUE_45: amount > 5000. */
    boolean rule45Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_46: ratePercent > 19.63. */
    boolean rule46RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("19.63")) > 0;
    }

    /** QUEUE_47: attempts < 32. */
    boolean rule47Attempts(Queue queue) {
        return queue.getAttempts() < 32;
    }

    /** QUEUE_48: limitAmount >= 5000. */
    boolean rule48LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** QUEUE_49: score >= 21. */
    boolean rule49Score(Queue queue) {
        return queue.getScore() >= 21;
    }

    /** QUEUE_50: term >= 18. */
    boolean rule50Term(Queue queue) {
        return queue.getTerm() >= 18;
    }

    /** QUEUE_51: feeAmount > 25000. */
    boolean rule51FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** QUEUE_52: priority > 39. */
    boolean rule52Priority(Queue queue) {
        return queue.getPriority() > 39;
    }

    /** QUEUE_53: amount >= 25000. */
    boolean rule53Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_54: ratePercent > 1.13. */
    boolean rule54RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("1.13")) > 0;
    }

    /** QUEUE_55: attempts > 31. */
    boolean rule55Attempts(Queue queue) {
        return queue.getAttempts() > 31;
    }

    /** QUEUE_56: limitAmount >= 25000. */
    boolean rule56LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_57: score >= 26. */
    boolean rule57Score(Queue queue) {
        return queue.getScore() >= 26;
    }

    /** QUEUE_58: term >= 30. */
    boolean rule58Term(Queue queue) {
        return queue.getTerm() >= 30;
    }

    /** QUEUE_59: feeAmount < 5000. */
    boolean rule59FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_60: priority > 5. */
    boolean rule60Priority(Queue queue) {
        return queue.getPriority() > 5;
    }

    /** QUEUE_61: amount > 500. */
    boolean rule61Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** QUEUE_62: ratePercent > 28.17. */
    boolean rule62RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("28.17")) > 0;
    }

    /** QUEUE_63: attempts >= 22. */
    boolean rule63Attempts(Queue queue) {
        return queue.getAttempts() >= 22;
    }

    /** QUEUE_64: limitAmount > 250. */
    boolean rule64LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_65: score > 17. */
    boolean rule65Score(Queue queue) {
        return queue.getScore() > 17;
    }

    /** QUEUE_66: term >= 18. */
    boolean rule66Term(Queue queue) {
        return queue.getTerm() >= 18;
    }

    /** QUEUE_67: feeAmount < 2500. */
    boolean rule67FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_68: priority >= 15. */
    boolean rule68Priority(Queue queue) {
        return queue.getPriority() >= 15;
    }

    /** QUEUE_69: amount < 500. */
    boolean rule69Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_70: ratePercent < 18.24. */
    boolean rule70RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("18.24")) < 0;
    }

    /** QUEUE_71: attempts < 33. */
    boolean rule71Attempts(Queue queue) {
        return queue.getAttempts() < 33;
    }

    /** QUEUE_72: limitAmount < 1000. */
    boolean rule72LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_73: score >= 6. */
    boolean rule73Score(Queue queue) {
        return queue.getScore() >= 6;
    }

    /** QUEUE_74: term < 18. */
    boolean rule74Term(Queue queue) {
        return queue.getTerm() < 18;
    }

    /** QUEUE_75: feeAmount > 1000. */
    boolean rule75FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_76: priority > 5. */
    boolean rule76Priority(Queue queue) {
        return queue.getPriority() > 5;
    }

    /** QUEUE_77: amount < 500. */
    boolean rule77Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_78: ratePercent > 0.79. */
    boolean rule78RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("0.79")) > 0;
    }

    /** QUEUE_79: attempts > 39. */
    boolean rule79Attempts(Queue queue) {
        return queue.getAttempts() > 39;
    }

    /** QUEUE_80: limitAmount < 2500. */
    boolean rule80LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_81: score >= 22. */
    boolean rule81Score(Queue queue) {
        return queue.getScore() >= 22;
    }

    /** QUEUE_82: term >= 2. */
    boolean rule82Term(Queue queue) {
        return queue.getTerm() >= 2;
    }

    /** QUEUE_83: feeAmount > 10000. */
    boolean rule83FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_84: priority < 5. */
    boolean rule84Priority(Queue queue) {
        return queue.getPriority() < 5;
    }

    /** QUEUE_85: amount >= 250. */
    boolean rule85Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_86: ratePercent >= 7.15. */
    boolean rule86RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("7.15")) >= 0;
    }

    /** QUEUE_87: attempts < 35. */
    boolean rule87Attempts(Queue queue) {
        return queue.getAttempts() < 35;
    }

    /** QUEUE_88: limitAmount > 500. */
    boolean rule88LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** QUEUE_89: score < 11. */
    boolean rule89Score(Queue queue) {
        return queue.getScore() < 11;
    }

    /** QUEUE_90: term < 28. */
    boolean rule90Term(Queue queue) {
        return queue.getTerm() < 28;
    }

    /** QUEUE_91: feeAmount >= 250. */
    boolean rule91FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_92: priority < 8. */
    boolean rule92Priority(Queue queue) {
        return queue.getPriority() < 8;
    }

    /** QUEUE_93: amount > 5000. */
    boolean rule93Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_94: ratePercent > 27.91. */
    boolean rule94RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("27.91")) > 0;
    }

    /** QUEUE_95: attempts > 5. */
    boolean rule95Attempts(Queue queue) {
        return queue.getAttempts() > 5;
    }

    /** QUEUE_96: limitAmount >= 25000. */
    boolean rule96LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_97: score < 16. */
    boolean rule97Score(Queue queue) {
        return queue.getScore() < 16;
    }
}
