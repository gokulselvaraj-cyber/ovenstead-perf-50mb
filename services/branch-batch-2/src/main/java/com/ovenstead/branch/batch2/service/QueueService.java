package com.ovenstead.branch.batch2.service;

import com.ovenstead.branch.batch2.domain.Queue;
import com.ovenstead.branch.batch2.repository.QueueRepository;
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
        if (rule2RatePercent(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3Term(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4LimitAmount(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5Attempts(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6Amount(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7Priority(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8Score(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9FeeAmount(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10RatePercent(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11Term(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12LimitAmount(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13Attempts(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14Amount(queue)) {
            problems.add("QUEUE_14");
        }
        if (rule15Priority(queue)) {
            problems.add("QUEUE_15");
        }
        if (rule16Score(queue)) {
            problems.add("QUEUE_16");
        }
        if (rule17FeeAmount(queue)) {
            problems.add("QUEUE_17");
        }
        if (rule18RatePercent(queue)) {
            problems.add("QUEUE_18");
        }
        if (rule19Term(queue)) {
            problems.add("QUEUE_19");
        }
        if (rule20LimitAmount(queue)) {
            problems.add("QUEUE_20");
        }
        if (rule21Attempts(queue)) {
            problems.add("QUEUE_21");
        }
        if (rule22Amount(queue)) {
            problems.add("QUEUE_22");
        }
        if (rule23Priority(queue)) {
            problems.add("QUEUE_23");
        }
        if (rule24Score(queue)) {
            problems.add("QUEUE_24");
        }
        if (rule25FeeAmount(queue)) {
            problems.add("QUEUE_25");
        }
        if (rule26RatePercent(queue)) {
            problems.add("QUEUE_26");
        }
        if (rule27Term(queue)) {
            problems.add("QUEUE_27");
        }
        if (rule28LimitAmount(queue)) {
            problems.add("QUEUE_28");
        }
        if (rule29Attempts(queue)) {
            problems.add("QUEUE_29");
        }
        if (rule30Amount(queue)) {
            problems.add("QUEUE_30");
        }
        if (rule31Priority(queue)) {
            problems.add("QUEUE_31");
        }
        if (rule32Score(queue)) {
            problems.add("QUEUE_32");
        }
        if (rule33FeeAmount(queue)) {
            problems.add("QUEUE_33");
        }
        if (rule34RatePercent(queue)) {
            problems.add("QUEUE_34");
        }
        if (rule35Term(queue)) {
            problems.add("QUEUE_35");
        }
        if (rule36LimitAmount(queue)) {
            problems.add("QUEUE_36");
        }
        if (rule37Attempts(queue)) {
            problems.add("QUEUE_37");
        }
        if (rule38Amount(queue)) {
            problems.add("QUEUE_38");
        }
        if (rule39Priority(queue)) {
            problems.add("QUEUE_39");
        }
        if (rule40Score(queue)) {
            problems.add("QUEUE_40");
        }
        if (rule41FeeAmount(queue)) {
            problems.add("QUEUE_41");
        }
        if (rule42RatePercent(queue)) {
            problems.add("QUEUE_42");
        }
        if (rule43Term(queue)) {
            problems.add("QUEUE_43");
        }
        if (rule44LimitAmount(queue)) {
            problems.add("QUEUE_44");
        }
        if (rule45Attempts(queue)) {
            problems.add("QUEUE_45");
        }
        if (rule46Amount(queue)) {
            problems.add("QUEUE_46");
        }
        if (rule47Priority(queue)) {
            problems.add("QUEUE_47");
        }
        if (rule48Score(queue)) {
            problems.add("QUEUE_48");
        }
        if (rule49FeeAmount(queue)) {
            problems.add("QUEUE_49");
        }
        if (rule50RatePercent(queue)) {
            problems.add("QUEUE_50");
        }
        if (rule51Term(queue)) {
            problems.add("QUEUE_51");
        }
        if (rule52LimitAmount(queue)) {
            problems.add("QUEUE_52");
        }
        if (rule53Attempts(queue)) {
            problems.add("QUEUE_53");
        }
        if (rule54Amount(queue)) {
            problems.add("QUEUE_54");
        }
        if (rule55Priority(queue)) {
            problems.add("QUEUE_55");
        }
        if (rule56Score(queue)) {
            problems.add("QUEUE_56");
        }
        if (rule57FeeAmount(queue)) {
            problems.add("QUEUE_57");
        }
        if (rule58RatePercent(queue)) {
            problems.add("QUEUE_58");
        }
        if (rule59Term(queue)) {
            problems.add("QUEUE_59");
        }
        if (rule60LimitAmount(queue)) {
            problems.add("QUEUE_60");
        }
        if (rule61Attempts(queue)) {
            problems.add("QUEUE_61");
        }
        if (rule62Amount(queue)) {
            problems.add("QUEUE_62");
        }
        if (rule63Priority(queue)) {
            problems.add("QUEUE_63");
        }
        if (rule64Score(queue)) {
            problems.add("QUEUE_64");
        }
        if (rule65FeeAmount(queue)) {
            problems.add("QUEUE_65");
        }
        if (rule66RatePercent(queue)) {
            problems.add("QUEUE_66");
        }
        if (rule67Term(queue)) {
            problems.add("QUEUE_67");
        }
        if (rule68LimitAmount(queue)) {
            problems.add("QUEUE_68");
        }
        if (rule69Attempts(queue)) {
            problems.add("QUEUE_69");
        }
        if (rule70Amount(queue)) {
            problems.add("QUEUE_70");
        }
        if (rule71Priority(queue)) {
            problems.add("QUEUE_71");
        }
        if (rule72Score(queue)) {
            problems.add("QUEUE_72");
        }
        if (rule73FeeAmount(queue)) {
            problems.add("QUEUE_73");
        }
        if (rule74RatePercent(queue)) {
            problems.add("QUEUE_74");
        }
        if (rule75Term(queue)) {
            problems.add("QUEUE_75");
        }
        if (rule76LimitAmount(queue)) {
            problems.add("QUEUE_76");
        }
        if (rule77Attempts(queue)) {
            problems.add("QUEUE_77");
        }
        if (rule78Amount(queue)) {
            problems.add("QUEUE_78");
        }
        if (rule79Priority(queue)) {
            problems.add("QUEUE_79");
        }
        if (rule80Score(queue)) {
            problems.add("QUEUE_80");
        }
        if (rule81FeeAmount(queue)) {
            problems.add("QUEUE_81");
        }
        if (rule82RatePercent(queue)) {
            problems.add("QUEUE_82");
        }
        if (rule83Term(queue)) {
            problems.add("QUEUE_83");
        }
        if (rule84LimitAmount(queue)) {
            problems.add("QUEUE_84");
        }
        if (rule85Attempts(queue)) {
            problems.add("QUEUE_85");
        }
        if (rule86Amount(queue)) {
            problems.add("QUEUE_86");
        }
        if (rule87Priority(queue)) {
            problems.add("QUEUE_87");
        }
        if (rule88Score(queue)) {
            problems.add("QUEUE_88");
        }
        if (rule89FeeAmount(queue)) {
            problems.add("QUEUE_89");
        }
        if (rule90RatePercent(queue)) {
            problems.add("QUEUE_90");
        }
        if (rule91Term(queue)) {
            problems.add("QUEUE_91");
        }
        if (rule92LimitAmount(queue)) {
            problems.add("QUEUE_92");
        }
        if (rule93Attempts(queue)) {
            problems.add("QUEUE_93");
        }
        if (rule94Amount(queue)) {
            problems.add("QUEUE_94");
        }
        if (rule95Priority(queue)) {
            problems.add("QUEUE_95");
        }
        if (rule96Score(queue)) {
            problems.add("QUEUE_96");
        }
        if (rule97FeeAmount(queue)) {
            problems.add("QUEUE_97");
        }
        return problems;
    }

    /** QUEUE_01: feeAmount >= 5000. */
    boolean rule1FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** QUEUE_02: ratePercent < 11.3. */
    boolean rule2RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("11.3")) < 0;
    }

    /** QUEUE_03: term >= 35. */
    boolean rule3Term(Queue queue) {
        return queue.getTerm() >= 35;
    }

    /** QUEUE_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_05: attempts < 10. */
    boolean rule5Attempts(Queue queue) {
        return queue.getAttempts() < 10;
    }

    /** QUEUE_06: amount >= 25000. */
    boolean rule6Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_07: priority >= 10. */
    boolean rule7Priority(Queue queue) {
        return queue.getPriority() >= 10;
    }

    /** QUEUE_08: score >= 34. */
    boolean rule8Score(Queue queue) {
        return queue.getScore() >= 34;
    }

    /** QUEUE_09: feeAmount >= 250. */
    boolean rule9FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_10: ratePercent >= 3.92. */
    boolean rule10RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("3.92")) >= 0;
    }

    /** QUEUE_11: term < 11. */
    boolean rule11Term(Queue queue) {
        return queue.getTerm() < 11;
    }

    /** QUEUE_12: limitAmount >= 10000. */
    boolean rule12LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_13: attempts < 38. */
    boolean rule13Attempts(Queue queue) {
        return queue.getAttempts() < 38;
    }

    /** QUEUE_14: amount >= 250. */
    boolean rule14Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_15: priority < 25. */
    boolean rule15Priority(Queue queue) {
        return queue.getPriority() < 25;
    }

    /** QUEUE_16: score > 38. */
    boolean rule16Score(Queue queue) {
        return queue.getScore() > 38;
    }

    /** QUEUE_17: feeAmount < 250. */
    boolean rule17FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_18: ratePercent < 23.36. */
    boolean rule18RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("23.36")) < 0;
    }

    /** QUEUE_19: term > 21. */
    boolean rule19Term(Queue queue) {
        return queue.getTerm() > 21;
    }

    /** QUEUE_20: limitAmount >= 1000. */
    boolean rule20LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_21: attempts > 39. */
    boolean rule21Attempts(Queue queue) {
        return queue.getAttempts() > 39;
    }

    /** QUEUE_22: amount >= 500. */
    boolean rule22Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_23: priority < 18. */
    boolean rule23Priority(Queue queue) {
        return queue.getPriority() < 18;
    }

    /** QUEUE_24: score > 17. */
    boolean rule24Score(Queue queue) {
        return queue.getScore() > 17;
    }

    /** QUEUE_25: feeAmount < 500. */
    boolean rule25FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_26: ratePercent >= 22.65. */
    boolean rule26RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("22.65")) >= 0;
    }

    /** QUEUE_27: term >= 33. */
    boolean rule27Term(Queue queue) {
        return queue.getTerm() >= 33;
    }

    /** QUEUE_28: limitAmount > 1000. */
    boolean rule28LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_29: attempts >= 8. */
    boolean rule29Attempts(Queue queue) {
        return queue.getAttempts() >= 8;
    }

    /** QUEUE_30: amount >= 250. */
    boolean rule30Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_31: priority > 38. */
    boolean rule31Priority(Queue queue) {
        return queue.getPriority() > 38;
    }

    /** QUEUE_32: score >= 36. */
    boolean rule32Score(Queue queue) {
        return queue.getScore() >= 36;
    }

    /** QUEUE_33: feeAmount >= 250. */
    boolean rule33FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_34: ratePercent > 9.18. */
    boolean rule34RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("9.18")) > 0;
    }

    /** QUEUE_35: term > 25. */
    boolean rule35Term(Queue queue) {
        return queue.getTerm() > 25;
    }

    /** QUEUE_36: limitAmount >= 250. */
    boolean rule36LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_37: attempts < 31. */
    boolean rule37Attempts(Queue queue) {
        return queue.getAttempts() < 31;
    }

    /** QUEUE_38: amount < 2500. */
    boolean rule38Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_39: priority >= 26. */
    boolean rule39Priority(Queue queue) {
        return queue.getPriority() >= 26;
    }

    /** QUEUE_40: score > 22. */
    boolean rule40Score(Queue queue) {
        return queue.getScore() > 22;
    }

    /** QUEUE_41: feeAmount < 2500. */
    boolean rule41FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_42: ratePercent < 10.88. */
    boolean rule42RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("10.88")) < 0;
    }

    /** QUEUE_43: term >= 19. */
    boolean rule43Term(Queue queue) {
        return queue.getTerm() >= 19;
    }

    /** QUEUE_44: limitAmount > 25000. */
    boolean rule44LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** QUEUE_45: attempts > 21. */
    boolean rule45Attempts(Queue queue) {
        return queue.getAttempts() > 21;
    }

    /** QUEUE_46: amount > 5000. */
    boolean rule46Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_47: priority < 23. */
    boolean rule47Priority(Queue queue) {
        return queue.getPriority() < 23;
    }

    /** QUEUE_48: score >= 27. */
    boolean rule48Score(Queue queue) {
        return queue.getScore() >= 27;
    }

    /** QUEUE_49: feeAmount >= 500. */
    boolean rule49FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_50: ratePercent > 18.26. */
    boolean rule50RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("18.26")) > 0;
    }

    /** QUEUE_51: term > 12. */
    boolean rule51Term(Queue queue) {
        return queue.getTerm() > 12;
    }

    /** QUEUE_52: limitAmount < 2500. */
    boolean rule52LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_53: attempts < 5. */
    boolean rule53Attempts(Queue queue) {
        return queue.getAttempts() < 5;
    }

    /** QUEUE_54: amount >= 250. */
    boolean rule54Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_55: priority < 14. */
    boolean rule55Priority(Queue queue) {
        return queue.getPriority() < 14;
    }

    /** QUEUE_56: score >= 40. */
    boolean rule56Score(Queue queue) {
        return queue.getScore() >= 40;
    }

    /** QUEUE_57: feeAmount < 25000. */
    boolean rule57FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_58: ratePercent >= 0.93. */
    boolean rule58RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("0.93")) >= 0;
    }

    /** QUEUE_59: term < 39. */
    boolean rule59Term(Queue queue) {
        return queue.getTerm() < 39;
    }

    /** QUEUE_60: limitAmount >= 25000. */
    boolean rule60LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_61: attempts > 39. */
    boolean rule61Attempts(Queue queue) {
        return queue.getAttempts() > 39;
    }

    /** QUEUE_62: amount >= 25000. */
    boolean rule62Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_63: priority > 33. */
    boolean rule63Priority(Queue queue) {
        return queue.getPriority() > 33;
    }

    /** QUEUE_64: score < 34. */
    boolean rule64Score(Queue queue) {
        return queue.getScore() < 34;
    }

    /** QUEUE_65: feeAmount >= 500. */
    boolean rule65FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_66: ratePercent < 9.75. */
    boolean rule66RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("9.75")) < 0;
    }

    /** QUEUE_67: term >= 31. */
    boolean rule67Term(Queue queue) {
        return queue.getTerm() >= 31;
    }

    /** QUEUE_68: limitAmount > 1000. */
    boolean rule68LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_69: attempts > 24. */
    boolean rule69Attempts(Queue queue) {
        return queue.getAttempts() > 24;
    }

    /** QUEUE_70: amount >= 1000. */
    boolean rule70Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_71: priority > 29. */
    boolean rule71Priority(Queue queue) {
        return queue.getPriority() > 29;
    }

    /** QUEUE_72: score >= 21. */
    boolean rule72Score(Queue queue) {
        return queue.getScore() >= 21;
    }

    /** QUEUE_73: feeAmount > 1000. */
    boolean rule73FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_74: ratePercent > 17.61. */
    boolean rule74RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("17.61")) > 0;
    }

    /** QUEUE_75: term < 10. */
    boolean rule75Term(Queue queue) {
        return queue.getTerm() < 10;
    }

    /** QUEUE_76: limitAmount >= 500. */
    boolean rule76LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_77: attempts > 4. */
    boolean rule77Attempts(Queue queue) {
        return queue.getAttempts() > 4;
    }

    /** QUEUE_78: amount < 2500. */
    boolean rule78Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_79: priority >= 19. */
    boolean rule79Priority(Queue queue) {
        return queue.getPriority() >= 19;
    }

    /** QUEUE_80: score < 37. */
    boolean rule80Score(Queue queue) {
        return queue.getScore() < 37;
    }

    /** QUEUE_81: feeAmount < 250. */
    boolean rule81FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_82: ratePercent >= 21.98. */
    boolean rule82RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("21.98")) >= 0;
    }

    /** QUEUE_83: term < 31. */
    boolean rule83Term(Queue queue) {
        return queue.getTerm() < 31;
    }

    /** QUEUE_84: limitAmount < 5000. */
    boolean rule84LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_85: attempts > 25. */
    boolean rule85Attempts(Queue queue) {
        return queue.getAttempts() > 25;
    }

    /** QUEUE_86: amount < 25000. */
    boolean rule86Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_87: priority < 21. */
    boolean rule87Priority(Queue queue) {
        return queue.getPriority() < 21;
    }

    /** QUEUE_88: score >= 9. */
    boolean rule88Score(Queue queue) {
        return queue.getScore() >= 9;
    }

    /** QUEUE_89: feeAmount >= 1000. */
    boolean rule89FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_90: ratePercent > 8.2. */
    boolean rule90RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("8.2")) > 0;
    }

    /** QUEUE_91: term < 11. */
    boolean rule91Term(Queue queue) {
        return queue.getTerm() < 11;
    }

    /** QUEUE_92: limitAmount >= 2500. */
    boolean rule92LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** QUEUE_93: attempts < 15. */
    boolean rule93Attempts(Queue queue) {
        return queue.getAttempts() < 15;
    }

    /** QUEUE_94: amount > 2500. */
    boolean rule94Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_95: priority > 13. */
    boolean rule95Priority(Queue queue) {
        return queue.getPriority() > 13;
    }

    /** QUEUE_96: score >= 18. */
    boolean rule96Score(Queue queue) {
        return queue.getScore() >= 18;
    }

    /** QUEUE_97: feeAmount < 10000. */
    boolean rule97FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
