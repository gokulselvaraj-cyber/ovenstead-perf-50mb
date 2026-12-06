package com.ovenstead.branch.api.service;

import com.ovenstead.branch.api.domain.Queue;
import com.ovenstead.branch.api.repository.QueueRepository;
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
        if (rule1LimitAmount(queue)) {
            problems.add("QUEUE_01");
        }
        if (rule2Term(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3Score(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4Amount(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5Attempts(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6FeeAmount(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7RatePercent(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8Priority(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9LimitAmount(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10Term(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11Score(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12Amount(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13Attempts(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14FeeAmount(queue)) {
            problems.add("QUEUE_14");
        }
        if (rule15RatePercent(queue)) {
            problems.add("QUEUE_15");
        }
        if (rule16Priority(queue)) {
            problems.add("QUEUE_16");
        }
        if (rule17LimitAmount(queue)) {
            problems.add("QUEUE_17");
        }
        if (rule18Term(queue)) {
            problems.add("QUEUE_18");
        }
        if (rule19Score(queue)) {
            problems.add("QUEUE_19");
        }
        if (rule20Amount(queue)) {
            problems.add("QUEUE_20");
        }
        if (rule21Attempts(queue)) {
            problems.add("QUEUE_21");
        }
        if (rule22FeeAmount(queue)) {
            problems.add("QUEUE_22");
        }
        if (rule23RatePercent(queue)) {
            problems.add("QUEUE_23");
        }
        if (rule24Priority(queue)) {
            problems.add("QUEUE_24");
        }
        if (rule25LimitAmount(queue)) {
            problems.add("QUEUE_25");
        }
        if (rule26Term(queue)) {
            problems.add("QUEUE_26");
        }
        if (rule27Score(queue)) {
            problems.add("QUEUE_27");
        }
        if (rule28Amount(queue)) {
            problems.add("QUEUE_28");
        }
        if (rule29Attempts(queue)) {
            problems.add("QUEUE_29");
        }
        if (rule30FeeAmount(queue)) {
            problems.add("QUEUE_30");
        }
        if (rule31RatePercent(queue)) {
            problems.add("QUEUE_31");
        }
        if (rule32Priority(queue)) {
            problems.add("QUEUE_32");
        }
        if (rule33LimitAmount(queue)) {
            problems.add("QUEUE_33");
        }
        if (rule34Term(queue)) {
            problems.add("QUEUE_34");
        }
        if (rule35Score(queue)) {
            problems.add("QUEUE_35");
        }
        if (rule36Amount(queue)) {
            problems.add("QUEUE_36");
        }
        if (rule37Attempts(queue)) {
            problems.add("QUEUE_37");
        }
        if (rule38FeeAmount(queue)) {
            problems.add("QUEUE_38");
        }
        if (rule39RatePercent(queue)) {
            problems.add("QUEUE_39");
        }
        if (rule40Priority(queue)) {
            problems.add("QUEUE_40");
        }
        if (rule41LimitAmount(queue)) {
            problems.add("QUEUE_41");
        }
        if (rule42Term(queue)) {
            problems.add("QUEUE_42");
        }
        if (rule43Score(queue)) {
            problems.add("QUEUE_43");
        }
        if (rule44Amount(queue)) {
            problems.add("QUEUE_44");
        }
        if (rule45Attempts(queue)) {
            problems.add("QUEUE_45");
        }
        if (rule46FeeAmount(queue)) {
            problems.add("QUEUE_46");
        }
        if (rule47RatePercent(queue)) {
            problems.add("QUEUE_47");
        }
        if (rule48Priority(queue)) {
            problems.add("QUEUE_48");
        }
        if (rule49LimitAmount(queue)) {
            problems.add("QUEUE_49");
        }
        if (rule50Term(queue)) {
            problems.add("QUEUE_50");
        }
        if (rule51Score(queue)) {
            problems.add("QUEUE_51");
        }
        if (rule52Amount(queue)) {
            problems.add("QUEUE_52");
        }
        if (rule53Attempts(queue)) {
            problems.add("QUEUE_53");
        }
        if (rule54FeeAmount(queue)) {
            problems.add("QUEUE_54");
        }
        if (rule55RatePercent(queue)) {
            problems.add("QUEUE_55");
        }
        if (rule56Priority(queue)) {
            problems.add("QUEUE_56");
        }
        if (rule57LimitAmount(queue)) {
            problems.add("QUEUE_57");
        }
        if (rule58Term(queue)) {
            problems.add("QUEUE_58");
        }
        if (rule59Score(queue)) {
            problems.add("QUEUE_59");
        }
        if (rule60Amount(queue)) {
            problems.add("QUEUE_60");
        }
        if (rule61Attempts(queue)) {
            problems.add("QUEUE_61");
        }
        if (rule62FeeAmount(queue)) {
            problems.add("QUEUE_62");
        }
        if (rule63RatePercent(queue)) {
            problems.add("QUEUE_63");
        }
        if (rule64Priority(queue)) {
            problems.add("QUEUE_64");
        }
        if (rule65LimitAmount(queue)) {
            problems.add("QUEUE_65");
        }
        if (rule66Term(queue)) {
            problems.add("QUEUE_66");
        }
        if (rule67Score(queue)) {
            problems.add("QUEUE_67");
        }
        if (rule68Amount(queue)) {
            problems.add("QUEUE_68");
        }
        if (rule69Attempts(queue)) {
            problems.add("QUEUE_69");
        }
        if (rule70FeeAmount(queue)) {
            problems.add("QUEUE_70");
        }
        if (rule71RatePercent(queue)) {
            problems.add("QUEUE_71");
        }
        if (rule72Priority(queue)) {
            problems.add("QUEUE_72");
        }
        if (rule73LimitAmount(queue)) {
            problems.add("QUEUE_73");
        }
        if (rule74Term(queue)) {
            problems.add("QUEUE_74");
        }
        if (rule75Score(queue)) {
            problems.add("QUEUE_75");
        }
        if (rule76Amount(queue)) {
            problems.add("QUEUE_76");
        }
        if (rule77Attempts(queue)) {
            problems.add("QUEUE_77");
        }
        if (rule78FeeAmount(queue)) {
            problems.add("QUEUE_78");
        }
        if (rule79RatePercent(queue)) {
            problems.add("QUEUE_79");
        }
        if (rule80Priority(queue)) {
            problems.add("QUEUE_80");
        }
        if (rule81LimitAmount(queue)) {
            problems.add("QUEUE_81");
        }
        if (rule82Term(queue)) {
            problems.add("QUEUE_82");
        }
        if (rule83Score(queue)) {
            problems.add("QUEUE_83");
        }
        if (rule84Amount(queue)) {
            problems.add("QUEUE_84");
        }
        if (rule85Attempts(queue)) {
            problems.add("QUEUE_85");
        }
        if (rule86FeeAmount(queue)) {
            problems.add("QUEUE_86");
        }
        if (rule87RatePercent(queue)) {
            problems.add("QUEUE_87");
        }
        if (rule88Priority(queue)) {
            problems.add("QUEUE_88");
        }
        if (rule89LimitAmount(queue)) {
            problems.add("QUEUE_89");
        }
        if (rule90Term(queue)) {
            problems.add("QUEUE_90");
        }
        if (rule91Score(queue)) {
            problems.add("QUEUE_91");
        }
        if (rule92Amount(queue)) {
            problems.add("QUEUE_92");
        }
        if (rule93Attempts(queue)) {
            problems.add("QUEUE_93");
        }
        if (rule94FeeAmount(queue)) {
            problems.add("QUEUE_94");
        }
        if (rule95RatePercent(queue)) {
            problems.add("QUEUE_95");
        }
        if (rule96Priority(queue)) {
            problems.add("QUEUE_96");
        }
        if (rule97LimitAmount(queue)) {
            problems.add("QUEUE_97");
        }
        if (rule98Term(queue)) {
            problems.add("QUEUE_98");
        }
        return problems;
    }

    /** QUEUE_01: limitAmount > 5000. */
    boolean rule1LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_02: term > 30. */
    boolean rule2Term(Queue queue) {
        return queue.getTerm() > 30;
    }

    /** QUEUE_03: score > 14. */
    boolean rule3Score(Queue queue) {
        return queue.getScore() > 14;
    }

    /** QUEUE_04: amount > 25000. */
    boolean rule4Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** QUEUE_05: attempts > 33. */
    boolean rule5Attempts(Queue queue) {
        return queue.getAttempts() > 33;
    }

    /** QUEUE_06: feeAmount >= 250. */
    boolean rule6FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_07: ratePercent < 21.59. */
    boolean rule7RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("21.59")) < 0;
    }

    /** QUEUE_08: priority > 35. */
    boolean rule8Priority(Queue queue) {
        return queue.getPriority() > 35;
    }

    /** QUEUE_09: limitAmount >= 500. */
    boolean rule9LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_10: term < 5. */
    boolean rule10Term(Queue queue) {
        return queue.getTerm() < 5;
    }

    /** QUEUE_11: score > 29. */
    boolean rule11Score(Queue queue) {
        return queue.getScore() > 29;
    }

    /** QUEUE_12: amount < 5000. */
    boolean rule12Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_13: attempts < 17. */
    boolean rule13Attempts(Queue queue) {
        return queue.getAttempts() < 17;
    }

    /** QUEUE_14: feeAmount > 10000. */
    boolean rule14FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_15: ratePercent >= 7.03. */
    boolean rule15RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("7.03")) >= 0;
    }

    /** QUEUE_16: priority < 34. */
    boolean rule16Priority(Queue queue) {
        return queue.getPriority() < 34;
    }

    /** QUEUE_17: limitAmount < 2500. */
    boolean rule17LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_18: term > 23. */
    boolean rule18Term(Queue queue) {
        return queue.getTerm() > 23;
    }

    /** QUEUE_19: score >= 15. */
    boolean rule19Score(Queue queue) {
        return queue.getScore() >= 15;
    }

    /** QUEUE_20: amount < 2500. */
    boolean rule20Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_21: attempts >= 21. */
    boolean rule21Attempts(Queue queue) {
        return queue.getAttempts() >= 21;
    }

    /** QUEUE_22: feeAmount > 1000. */
    boolean rule22FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_23: ratePercent < 23.57. */
    boolean rule23RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("23.57")) < 0;
    }

    /** QUEUE_24: priority < 7. */
    boolean rule24Priority(Queue queue) {
        return queue.getPriority() < 7;
    }

    /** QUEUE_25: limitAmount >= 25000. */
    boolean rule25LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_26: term > 23. */
    boolean rule26Term(Queue queue) {
        return queue.getTerm() > 23;
    }

    /** QUEUE_27: score < 8. */
    boolean rule27Score(Queue queue) {
        return queue.getScore() < 8;
    }

    /** QUEUE_28: amount < 5000. */
    boolean rule28Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_29: attempts >= 34. */
    boolean rule29Attempts(Queue queue) {
        return queue.getAttempts() >= 34;
    }

    /** QUEUE_30: feeAmount >= 10000. */
    boolean rule30FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_31: ratePercent >= 2.7. */
    boolean rule31RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("2.7")) >= 0;
    }

    /** QUEUE_32: priority < 22. */
    boolean rule32Priority(Queue queue) {
        return queue.getPriority() < 22;
    }

    /** QUEUE_33: limitAmount >= 500. */
    boolean rule33LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_34: term < 27. */
    boolean rule34Term(Queue queue) {
        return queue.getTerm() < 27;
    }

    /** QUEUE_35: score >= 40. */
    boolean rule35Score(Queue queue) {
        return queue.getScore() >= 40;
    }

    /** QUEUE_36: amount < 250. */
    boolean rule36Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_37: attempts >= 4. */
    boolean rule37Attempts(Queue queue) {
        return queue.getAttempts() >= 4;
    }

    /** QUEUE_38: feeAmount < 25000. */
    boolean rule38FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_39: ratePercent < 7.0. */
    boolean rule39RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("7.0")) < 0;
    }

    /** QUEUE_40: priority < 10. */
    boolean rule40Priority(Queue queue) {
        return queue.getPriority() < 10;
    }

    /** QUEUE_41: limitAmount > 2500. */
    boolean rule41LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_42: term < 40. */
    boolean rule42Term(Queue queue) {
        return queue.getTerm() < 40;
    }

    /** QUEUE_43: score > 10. */
    boolean rule43Score(Queue queue) {
        return queue.getScore() > 10;
    }

    /** QUEUE_44: amount >= 10000. */
    boolean rule44Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_45: attempts >= 22. */
    boolean rule45Attempts(Queue queue) {
        return queue.getAttempts() >= 22;
    }

    /** QUEUE_46: feeAmount > 10000. */
    boolean rule46FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_47: ratePercent > 8.37. */
    boolean rule47RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("8.37")) > 0;
    }

    /** QUEUE_48: priority > 38. */
    boolean rule48Priority(Queue queue) {
        return queue.getPriority() > 38;
    }

    /** QUEUE_49: limitAmount < 2500. */
    boolean rule49LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_50: term >= 6. */
    boolean rule50Term(Queue queue) {
        return queue.getTerm() >= 6;
    }

    /** QUEUE_51: score > 5. */
    boolean rule51Score(Queue queue) {
        return queue.getScore() > 5;
    }

    /** QUEUE_52: amount < 250. */
    boolean rule52Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_53: attempts < 32. */
    boolean rule53Attempts(Queue queue) {
        return queue.getAttempts() < 32;
    }

    /** QUEUE_54: feeAmount > 250. */
    boolean rule54FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_55: ratePercent < 19.15. */
    boolean rule55RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("19.15")) < 0;
    }

    /** QUEUE_56: priority > 11. */
    boolean rule56Priority(Queue queue) {
        return queue.getPriority() > 11;
    }

    /** QUEUE_57: limitAmount >= 5000. */
    boolean rule57LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** QUEUE_58: term >= 25. */
    boolean rule58Term(Queue queue) {
        return queue.getTerm() >= 25;
    }

    /** QUEUE_59: score >= 23. */
    boolean rule59Score(Queue queue) {
        return queue.getScore() >= 23;
    }

    /** QUEUE_60: amount >= 10000. */
    boolean rule60Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_61: attempts < 15. */
    boolean rule61Attempts(Queue queue) {
        return queue.getAttempts() < 15;
    }

    /** QUEUE_62: feeAmount > 10000. */
    boolean rule62FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_63: ratePercent >= 14.27. */
    boolean rule63RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("14.27")) >= 0;
    }

    /** QUEUE_64: priority > 23. */
    boolean rule64Priority(Queue queue) {
        return queue.getPriority() > 23;
    }

    /** QUEUE_65: limitAmount > 1000. */
    boolean rule65LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_66: term >= 27. */
    boolean rule66Term(Queue queue) {
        return queue.getTerm() >= 27;
    }

    /** QUEUE_67: score > 7. */
    boolean rule67Score(Queue queue) {
        return queue.getScore() > 7;
    }

    /** QUEUE_68: amount > 10000. */
    boolean rule68Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_69: attempts > 13. */
    boolean rule69Attempts(Queue queue) {
        return queue.getAttempts() > 13;
    }

    /** QUEUE_70: feeAmount > 2500. */
    boolean rule70FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_71: ratePercent < 6.53. */
    boolean rule71RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("6.53")) < 0;
    }

    /** QUEUE_72: priority > 16. */
    boolean rule72Priority(Queue queue) {
        return queue.getPriority() > 16;
    }

    /** QUEUE_73: limitAmount > 1000. */
    boolean rule73LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_74: term > 26. */
    boolean rule74Term(Queue queue) {
        return queue.getTerm() > 26;
    }

    /** QUEUE_75: score < 25. */
    boolean rule75Score(Queue queue) {
        return queue.getScore() < 25;
    }

    /** QUEUE_76: amount > 5000. */
    boolean rule76Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** QUEUE_77: attempts >= 33. */
    boolean rule77Attempts(Queue queue) {
        return queue.getAttempts() >= 33;
    }

    /** QUEUE_78: feeAmount < 1000. */
    boolean rule78FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_79: ratePercent > 15.97. */
    boolean rule79RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("15.97")) > 0;
    }

    /** QUEUE_80: priority > 25. */
    boolean rule80Priority(Queue queue) {
        return queue.getPriority() > 25;
    }

    /** QUEUE_81: limitAmount < 500. */
    boolean rule81LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** QUEUE_82: term > 12. */
    boolean rule82Term(Queue queue) {
        return queue.getTerm() > 12;
    }

    /** QUEUE_83: score < 12. */
    boolean rule83Score(Queue queue) {
        return queue.getScore() < 12;
    }

    /** QUEUE_84: amount < 5000. */
    boolean rule84Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_85: attempts >= 40. */
    boolean rule85Attempts(Queue queue) {
        return queue.getAttempts() >= 40;
    }

    /** QUEUE_86: feeAmount >= 1000. */
    boolean rule86FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_87: ratePercent > 11.19. */
    boolean rule87RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("11.19")) > 0;
    }

    /** QUEUE_88: priority > 32. */
    boolean rule88Priority(Queue queue) {
        return queue.getPriority() > 32;
    }

    /** QUEUE_89: limitAmount < 10000. */
    boolean rule89LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** QUEUE_90: term < 19. */
    boolean rule90Term(Queue queue) {
        return queue.getTerm() < 19;
    }

    /** QUEUE_91: score < 24. */
    boolean rule91Score(Queue queue) {
        return queue.getScore() < 24;
    }

    /** QUEUE_92: amount > 250. */
    boolean rule92Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_93: attempts > 4. */
    boolean rule93Attempts(Queue queue) {
        return queue.getAttempts() > 4;
    }

    /** QUEUE_94: feeAmount >= 10000. */
    boolean rule94FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_95: ratePercent >= 28.22. */
    boolean rule95RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("28.22")) >= 0;
    }

    /** QUEUE_96: priority < 38. */
    boolean rule96Priority(Queue queue) {
        return queue.getPriority() < 38;
    }

    /** QUEUE_97: limitAmount > 250. */
    boolean rule97LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_98: term > 18. */
    boolean rule98Term(Queue queue) {
        return queue.getTerm() > 18;
    }
}
