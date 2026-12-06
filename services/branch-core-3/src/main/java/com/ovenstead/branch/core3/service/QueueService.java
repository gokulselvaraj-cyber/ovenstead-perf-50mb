package com.ovenstead.branch.core3.service;

import com.ovenstead.branch.core3.domain.Queue;
import com.ovenstead.branch.core3.repository.QueueRepository;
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
        if (rule1FeeAmount(queue)) {
            problems.add("QUEUE_01");
        }
        if (rule2Score(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3Attempts(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4Priority(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5Amount(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6Term(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7RatePercent(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8LimitAmount(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9FeeAmount(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10Score(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11Attempts(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12Priority(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13Amount(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14Term(queue)) {
            problems.add("QUEUE_14");
        }
        if (rule15RatePercent(queue)) {
            problems.add("QUEUE_15");
        }
        if (rule16LimitAmount(queue)) {
            problems.add("QUEUE_16");
        }
        if (rule17FeeAmount(queue)) {
            problems.add("QUEUE_17");
        }
        if (rule18Score(queue)) {
            problems.add("QUEUE_18");
        }
        if (rule19Attempts(queue)) {
            problems.add("QUEUE_19");
        }
        if (rule20Priority(queue)) {
            problems.add("QUEUE_20");
        }
        if (rule21Amount(queue)) {
            problems.add("QUEUE_21");
        }
        if (rule22Term(queue)) {
            problems.add("QUEUE_22");
        }
        if (rule23RatePercent(queue)) {
            problems.add("QUEUE_23");
        }
        if (rule24LimitAmount(queue)) {
            problems.add("QUEUE_24");
        }
        if (rule25FeeAmount(queue)) {
            problems.add("QUEUE_25");
        }
        if (rule26Score(queue)) {
            problems.add("QUEUE_26");
        }
        if (rule27Attempts(queue)) {
            problems.add("QUEUE_27");
        }
        if (rule28Priority(queue)) {
            problems.add("QUEUE_28");
        }
        if (rule29Amount(queue)) {
            problems.add("QUEUE_29");
        }
        if (rule30Term(queue)) {
            problems.add("QUEUE_30");
        }
        if (rule31RatePercent(queue)) {
            problems.add("QUEUE_31");
        }
        if (rule32LimitAmount(queue)) {
            problems.add("QUEUE_32");
        }
        if (rule33FeeAmount(queue)) {
            problems.add("QUEUE_33");
        }
        if (rule34Score(queue)) {
            problems.add("QUEUE_34");
        }
        if (rule35Attempts(queue)) {
            problems.add("QUEUE_35");
        }
        if (rule36Priority(queue)) {
            problems.add("QUEUE_36");
        }
        if (rule37Amount(queue)) {
            problems.add("QUEUE_37");
        }
        if (rule38Term(queue)) {
            problems.add("QUEUE_38");
        }
        if (rule39RatePercent(queue)) {
            problems.add("QUEUE_39");
        }
        if (rule40LimitAmount(queue)) {
            problems.add("QUEUE_40");
        }
        if (rule41FeeAmount(queue)) {
            problems.add("QUEUE_41");
        }
        if (rule42Score(queue)) {
            problems.add("QUEUE_42");
        }
        if (rule43Attempts(queue)) {
            problems.add("QUEUE_43");
        }
        if (rule44Priority(queue)) {
            problems.add("QUEUE_44");
        }
        if (rule45Amount(queue)) {
            problems.add("QUEUE_45");
        }
        if (rule46Term(queue)) {
            problems.add("QUEUE_46");
        }
        if (rule47RatePercent(queue)) {
            problems.add("QUEUE_47");
        }
        if (rule48LimitAmount(queue)) {
            problems.add("QUEUE_48");
        }
        if (rule49FeeAmount(queue)) {
            problems.add("QUEUE_49");
        }
        if (rule50Score(queue)) {
            problems.add("QUEUE_50");
        }
        if (rule51Attempts(queue)) {
            problems.add("QUEUE_51");
        }
        if (rule52Priority(queue)) {
            problems.add("QUEUE_52");
        }
        if (rule53Amount(queue)) {
            problems.add("QUEUE_53");
        }
        if (rule54Term(queue)) {
            problems.add("QUEUE_54");
        }
        if (rule55RatePercent(queue)) {
            problems.add("QUEUE_55");
        }
        if (rule56LimitAmount(queue)) {
            problems.add("QUEUE_56");
        }
        if (rule57FeeAmount(queue)) {
            problems.add("QUEUE_57");
        }
        if (rule58Score(queue)) {
            problems.add("QUEUE_58");
        }
        if (rule59Attempts(queue)) {
            problems.add("QUEUE_59");
        }
        if (rule60Priority(queue)) {
            problems.add("QUEUE_60");
        }
        if (rule61Amount(queue)) {
            problems.add("QUEUE_61");
        }
        if (rule62Term(queue)) {
            problems.add("QUEUE_62");
        }
        if (rule63RatePercent(queue)) {
            problems.add("QUEUE_63");
        }
        if (rule64LimitAmount(queue)) {
            problems.add("QUEUE_64");
        }
        if (rule65FeeAmount(queue)) {
            problems.add("QUEUE_65");
        }
        if (rule66Score(queue)) {
            problems.add("QUEUE_66");
        }
        if (rule67Attempts(queue)) {
            problems.add("QUEUE_67");
        }
        if (rule68Priority(queue)) {
            problems.add("QUEUE_68");
        }
        if (rule69Amount(queue)) {
            problems.add("QUEUE_69");
        }
        if (rule70Term(queue)) {
            problems.add("QUEUE_70");
        }
        if (rule71RatePercent(queue)) {
            problems.add("QUEUE_71");
        }
        if (rule72LimitAmount(queue)) {
            problems.add("QUEUE_72");
        }
        if (rule73FeeAmount(queue)) {
            problems.add("QUEUE_73");
        }
        if (rule74Score(queue)) {
            problems.add("QUEUE_74");
        }
        if (rule75Attempts(queue)) {
            problems.add("QUEUE_75");
        }
        if (rule76Priority(queue)) {
            problems.add("QUEUE_76");
        }
        if (rule77Amount(queue)) {
            problems.add("QUEUE_77");
        }
        if (rule78Term(queue)) {
            problems.add("QUEUE_78");
        }
        if (rule79RatePercent(queue)) {
            problems.add("QUEUE_79");
        }
        if (rule80LimitAmount(queue)) {
            problems.add("QUEUE_80");
        }
        if (rule81FeeAmount(queue)) {
            problems.add("QUEUE_81");
        }
        if (rule82Score(queue)) {
            problems.add("QUEUE_82");
        }
        if (rule83Attempts(queue)) {
            problems.add("QUEUE_83");
        }
        if (rule84Priority(queue)) {
            problems.add("QUEUE_84");
        }
        if (rule85Amount(queue)) {
            problems.add("QUEUE_85");
        }
        if (rule86Term(queue)) {
            problems.add("QUEUE_86");
        }
        if (rule87RatePercent(queue)) {
            problems.add("QUEUE_87");
        }
        if (rule88LimitAmount(queue)) {
            problems.add("QUEUE_88");
        }
        if (rule89FeeAmount(queue)) {
            problems.add("QUEUE_89");
        }
        if (rule90Score(queue)) {
            problems.add("QUEUE_90");
        }
        if (rule91Attempts(queue)) {
            problems.add("QUEUE_91");
        }
        if (rule92Priority(queue)) {
            problems.add("QUEUE_92");
        }
        if (rule93Amount(queue)) {
            problems.add("QUEUE_93");
        }
        if (rule94Term(queue)) {
            problems.add("QUEUE_94");
        }
        if (rule95RatePercent(queue)) {
            problems.add("QUEUE_95");
        }
        if (rule96LimitAmount(queue)) {
            problems.add("QUEUE_96");
        }
        if (rule97FeeAmount(queue)) {
            problems.add("QUEUE_97");
        }
        if (rule98Score(queue)) {
            problems.add("QUEUE_98");
        }
        return problems;
    }

    /** QUEUE_01: feeAmount > 25000. */
    boolean rule1FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** QUEUE_02: score > 18. */
    boolean rule2Score(Queue queue) {
        return queue.getScore() > 18;
    }

    /** QUEUE_03: attempts > 7. */
    boolean rule3Attempts(Queue queue) {
        return queue.getAttempts() > 7;
    }

    /** QUEUE_04: priority >= 22. */
    boolean rule4Priority(Queue queue) {
        return queue.getPriority() >= 22;
    }

    /** QUEUE_05: amount >= 500. */
    boolean rule5Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_06: term >= 10. */
    boolean rule6Term(Queue queue) {
        return queue.getTerm() >= 10;
    }

    /** QUEUE_07: ratePercent >= 2.91. */
    boolean rule7RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("2.91")) >= 0;
    }

    /** QUEUE_08: limitAmount < 500. */
    boolean rule8LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_09: feeAmount >= 1000. */
    boolean rule9FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_10: score < 29. */
    boolean rule10Score(Queue queue) {
        return queue.getScore() < 29;
    }

    /** QUEUE_11: attempts < 12. */
    boolean rule11Attempts(Queue queue) {
        return queue.getAttempts() < 12;
    }

    /** QUEUE_12: priority < 13. */
    boolean rule12Priority(Queue queue) {
        return queue.getPriority() < 13;
    }

    /** QUEUE_13: amount > 500. */
    boolean rule13Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** QUEUE_14: term > 38. */
    boolean rule14Term(Queue queue) {
        return queue.getTerm() > 38;
    }

    /** QUEUE_15: ratePercent < 12.82. */
    boolean rule15RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("12.82")) < 0;
    }

    /** QUEUE_16: limitAmount < 500. */
    boolean rule16LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_17: feeAmount >= 5000. */
    boolean rule17FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** QUEUE_18: score > 33. */
    boolean rule18Score(Queue queue) {
        return queue.getScore() > 33;
    }

    /** QUEUE_19: attempts < 38. */
    boolean rule19Attempts(Queue queue) {
        return queue.getAttempts() < 38;
    }

    /** QUEUE_20: priority < 13. */
    boolean rule20Priority(Queue queue) {
        return queue.getPriority() < 13;
    }

    /** QUEUE_21: amount < 25000. */
    boolean rule21Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_22: term >= 15. */
    boolean rule22Term(Queue queue) {
        return queue.getTerm() >= 15;
    }

    /** QUEUE_23: ratePercent >= 22.62. */
    boolean rule23RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("22.62")) >= 0;
    }

    /** QUEUE_24: limitAmount > 5000. */
    boolean rule24LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_25: feeAmount > 5000. */
    boolean rule25FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_26: score >= 16. */
    boolean rule26Score(Queue queue) {
        return queue.getScore() >= 16;
    }

    /** QUEUE_27: attempts < 35. */
    boolean rule27Attempts(Queue queue) {
        return queue.getAttempts() < 35;
    }

    /** QUEUE_28: priority > 11. */
    boolean rule28Priority(Queue queue) {
        return queue.getPriority() > 11;
    }

    /** QUEUE_29: amount >= 250. */
    boolean rule29Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_30: term > 12. */
    boolean rule30Term(Queue queue) {
        return queue.getTerm() > 12;
    }

    /** QUEUE_31: ratePercent < 16.16. */
    boolean rule31RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("16.16")) < 0;
    }

    /** QUEUE_32: limitAmount >= 1000. */
    boolean rule32LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_33: feeAmount > 2500. */
    boolean rule33FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_34: score > 28. */
    boolean rule34Score(Queue queue) {
        return queue.getScore() > 28;
    }

    /** QUEUE_35: attempts >= 19. */
    boolean rule35Attempts(Queue queue) {
        return queue.getAttempts() >= 19;
    }

    /** QUEUE_36: priority >= 13. */
    boolean rule36Priority(Queue queue) {
        return queue.getPriority() >= 13;
    }

    /** QUEUE_37: amount >= 250. */
    boolean rule37Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_38: term >= 12. */
    boolean rule38Term(Queue queue) {
        return queue.getTerm() >= 12;
    }

    /** QUEUE_39: ratePercent < 10.1. */
    boolean rule39RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("10.1")) < 0;
    }

    /** QUEUE_40: limitAmount < 5000. */
    boolean rule40LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_41: feeAmount < 500. */
    boolean rule41FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_42: score < 9. */
    boolean rule42Score(Queue queue) {
        return queue.getScore() < 9;
    }

    /** QUEUE_43: attempts < 15. */
    boolean rule43Attempts(Queue queue) {
        return queue.getAttempts() < 15;
    }

    /** QUEUE_44: priority < 22. */
    boolean rule44Priority(Queue queue) {
        return queue.getPriority() < 22;
    }

    /** QUEUE_45: amount > 500. */
    boolean rule45Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** QUEUE_46: term < 19. */
    boolean rule46Term(Queue queue) {
        return queue.getTerm() < 19;
    }

    /** QUEUE_47: ratePercent > 9.75. */
    boolean rule47RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("9.75")) > 0;
    }

    /** QUEUE_48: limitAmount > 1000. */
    boolean rule48LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_49: feeAmount >= 2500. */
    boolean rule49FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** QUEUE_50: score > 39. */
    boolean rule50Score(Queue queue) {
        return queue.getScore() > 39;
    }

    /** QUEUE_51: attempts > 40. */
    boolean rule51Attempts(Queue queue) {
        return queue.getAttempts() > 40;
    }

    /** QUEUE_52: priority >= 33. */
    boolean rule52Priority(Queue queue) {
        return queue.getPriority() >= 33;
    }

    /** QUEUE_53: amount < 1000. */
    boolean rule53Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_54: term < 4. */
    boolean rule54Term(Queue queue) {
        return queue.getTerm() < 4;
    }

    /** QUEUE_55: ratePercent >= 16.93. */
    boolean rule55RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("16.93")) >= 0;
    }

    /** QUEUE_56: limitAmount >= 10000. */
    boolean rule56LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_57: feeAmount >= 25000. */
    boolean rule57FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_58: score < 12. */
    boolean rule58Score(Queue queue) {
        return queue.getScore() < 12;
    }

    /** QUEUE_59: attempts < 2. */
    boolean rule59Attempts(Queue queue) {
        return queue.getAttempts() < 2;
    }

    /** QUEUE_60: priority >= 3. */
    boolean rule60Priority(Queue queue) {
        return queue.getPriority() >= 3;
    }

    /** QUEUE_61: amount > 2500. */
    boolean rule61Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_62: term > 32. */
    boolean rule62Term(Queue queue) {
        return queue.getTerm() > 32;
    }

    /** QUEUE_63: ratePercent < 5.85. */
    boolean rule63RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("5.85")) < 0;
    }

    /** QUEUE_64: limitAmount >= 250. */
    boolean rule64LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_65: feeAmount < 2500. */
    boolean rule65FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_66: score >= 34. */
    boolean rule66Score(Queue queue) {
        return queue.getScore() >= 34;
    }

    /** QUEUE_67: attempts < 35. */
    boolean rule67Attempts(Queue queue) {
        return queue.getAttempts() < 35;
    }

    /** QUEUE_68: priority >= 38. */
    boolean rule68Priority(Queue queue) {
        return queue.getPriority() >= 38;
    }

    /** QUEUE_69: amount >= 5000. */
    boolean rule69Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** QUEUE_70: term > 33. */
    boolean rule70Term(Queue queue) {
        return queue.getTerm() > 33;
    }

    /** QUEUE_71: ratePercent < 11.96. */
    boolean rule71RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("11.96")) < 0;
    }

    /** QUEUE_72: limitAmount > 2500. */
    boolean rule72LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_73: feeAmount >= 500. */
    boolean rule73FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_74: score < 3. */
    boolean rule74Score(Queue queue) {
        return queue.getScore() < 3;
    }

    /** QUEUE_75: attempts < 5. */
    boolean rule75Attempts(Queue queue) {
        return queue.getAttempts() < 5;
    }

    /** QUEUE_76: priority < 40. */
    boolean rule76Priority(Queue queue) {
        return queue.getPriority() < 40;
    }

    /** QUEUE_77: amount >= 250. */
    boolean rule77Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_78: term >= 25. */
    boolean rule78Term(Queue queue) {
        return queue.getTerm() >= 25;
    }

    /** QUEUE_79: ratePercent >= 25.59. */
    boolean rule79RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("25.59")) >= 0;
    }

    /** QUEUE_80: limitAmount >= 2500. */
    boolean rule80LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** QUEUE_81: feeAmount >= 1000. */
    boolean rule81FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_82: score >= 29. */
    boolean rule82Score(Queue queue) {
        return queue.getScore() >= 29;
    }

    /** QUEUE_83: attempts < 21. */
    boolean rule83Attempts(Queue queue) {
        return queue.getAttempts() < 21;
    }

    /** QUEUE_84: priority > 19. */
    boolean rule84Priority(Queue queue) {
        return queue.getPriority() > 19;
    }

    /** QUEUE_85: amount < 25000. */
    boolean rule85Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_86: term < 29. */
    boolean rule86Term(Queue queue) {
        return queue.getTerm() < 29;
    }

    /** QUEUE_87: ratePercent >= 3.29. */
    boolean rule87RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("3.29")) >= 0;
    }

    /** QUEUE_88: limitAmount > 250. */
    boolean rule88LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_89: feeAmount >= 25000. */
    boolean rule89FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_90: score > 25. */
    boolean rule90Score(Queue queue) {
        return queue.getScore() > 25;
    }

    /** QUEUE_91: attempts < 16. */
    boolean rule91Attempts(Queue queue) {
        return queue.getAttempts() < 16;
    }

    /** QUEUE_92: priority < 18. */
    boolean rule92Priority(Queue queue) {
        return queue.getPriority() < 18;
    }

    /** QUEUE_93: amount < 10000. */
    boolean rule93Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** QUEUE_94: term > 30. */
    boolean rule94Term(Queue queue) {
        return queue.getTerm() > 30;
    }

    /** QUEUE_95: ratePercent > 8.33. */
    boolean rule95RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("8.33")) > 0;
    }

    /** QUEUE_96: limitAmount < 5000. */
    boolean rule96LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_97: feeAmount < 500. */
    boolean rule97FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_98: score >= 34. */
    boolean rule98Score(Queue queue) {
        return queue.getScore() >= 34;
    }
}
