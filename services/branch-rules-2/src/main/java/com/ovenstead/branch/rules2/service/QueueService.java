package com.ovenstead.branch.rules2.service;

import com.ovenstead.branch.rules2.domain.Queue;
import com.ovenstead.branch.rules2.repository.QueueRepository;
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
        if (rule2FeeAmount(queue)) {
            problems.add("QUEUE_02");
        }
        if (rule3RatePercent(queue)) {
            problems.add("QUEUE_03");
        }
        if (rule4Term(queue)) {
            problems.add("QUEUE_04");
        }
        if (rule5LimitAmount(queue)) {
            problems.add("QUEUE_05");
        }
        if (rule6Priority(queue)) {
            problems.add("QUEUE_06");
        }
        if (rule7Amount(queue)) {
            problems.add("QUEUE_07");
        }
        if (rule8Attempts(queue)) {
            problems.add("QUEUE_08");
        }
        if (rule9Score(queue)) {
            problems.add("QUEUE_09");
        }
        if (rule10FeeAmount(queue)) {
            problems.add("QUEUE_10");
        }
        if (rule11RatePercent(queue)) {
            problems.add("QUEUE_11");
        }
        if (rule12Term(queue)) {
            problems.add("QUEUE_12");
        }
        if (rule13LimitAmount(queue)) {
            problems.add("QUEUE_13");
        }
        if (rule14Priority(queue)) {
            problems.add("QUEUE_14");
        }
        if (rule15Amount(queue)) {
            problems.add("QUEUE_15");
        }
        if (rule16Attempts(queue)) {
            problems.add("QUEUE_16");
        }
        if (rule17Score(queue)) {
            problems.add("QUEUE_17");
        }
        if (rule18FeeAmount(queue)) {
            problems.add("QUEUE_18");
        }
        if (rule19RatePercent(queue)) {
            problems.add("QUEUE_19");
        }
        if (rule20Term(queue)) {
            problems.add("QUEUE_20");
        }
        if (rule21LimitAmount(queue)) {
            problems.add("QUEUE_21");
        }
        if (rule22Priority(queue)) {
            problems.add("QUEUE_22");
        }
        if (rule23Amount(queue)) {
            problems.add("QUEUE_23");
        }
        if (rule24Attempts(queue)) {
            problems.add("QUEUE_24");
        }
        if (rule25Score(queue)) {
            problems.add("QUEUE_25");
        }
        if (rule26FeeAmount(queue)) {
            problems.add("QUEUE_26");
        }
        if (rule27RatePercent(queue)) {
            problems.add("QUEUE_27");
        }
        if (rule28Term(queue)) {
            problems.add("QUEUE_28");
        }
        if (rule29LimitAmount(queue)) {
            problems.add("QUEUE_29");
        }
        if (rule30Priority(queue)) {
            problems.add("QUEUE_30");
        }
        if (rule31Amount(queue)) {
            problems.add("QUEUE_31");
        }
        if (rule32Attempts(queue)) {
            problems.add("QUEUE_32");
        }
        if (rule33Score(queue)) {
            problems.add("QUEUE_33");
        }
        if (rule34FeeAmount(queue)) {
            problems.add("QUEUE_34");
        }
        if (rule35RatePercent(queue)) {
            problems.add("QUEUE_35");
        }
        if (rule36Term(queue)) {
            problems.add("QUEUE_36");
        }
        if (rule37LimitAmount(queue)) {
            problems.add("QUEUE_37");
        }
        if (rule38Priority(queue)) {
            problems.add("QUEUE_38");
        }
        if (rule39Amount(queue)) {
            problems.add("QUEUE_39");
        }
        if (rule40Attempts(queue)) {
            problems.add("QUEUE_40");
        }
        if (rule41Score(queue)) {
            problems.add("QUEUE_41");
        }
        if (rule42FeeAmount(queue)) {
            problems.add("QUEUE_42");
        }
        if (rule43RatePercent(queue)) {
            problems.add("QUEUE_43");
        }
        if (rule44Term(queue)) {
            problems.add("QUEUE_44");
        }
        if (rule45LimitAmount(queue)) {
            problems.add("QUEUE_45");
        }
        if (rule46Priority(queue)) {
            problems.add("QUEUE_46");
        }
        if (rule47Amount(queue)) {
            problems.add("QUEUE_47");
        }
        if (rule48Attempts(queue)) {
            problems.add("QUEUE_48");
        }
        if (rule49Score(queue)) {
            problems.add("QUEUE_49");
        }
        if (rule50FeeAmount(queue)) {
            problems.add("QUEUE_50");
        }
        if (rule51RatePercent(queue)) {
            problems.add("QUEUE_51");
        }
        if (rule52Term(queue)) {
            problems.add("QUEUE_52");
        }
        if (rule53LimitAmount(queue)) {
            problems.add("QUEUE_53");
        }
        if (rule54Priority(queue)) {
            problems.add("QUEUE_54");
        }
        if (rule55Amount(queue)) {
            problems.add("QUEUE_55");
        }
        if (rule56Attempts(queue)) {
            problems.add("QUEUE_56");
        }
        if (rule57Score(queue)) {
            problems.add("QUEUE_57");
        }
        if (rule58FeeAmount(queue)) {
            problems.add("QUEUE_58");
        }
        if (rule59RatePercent(queue)) {
            problems.add("QUEUE_59");
        }
        if (rule60Term(queue)) {
            problems.add("QUEUE_60");
        }
        if (rule61LimitAmount(queue)) {
            problems.add("QUEUE_61");
        }
        if (rule62Priority(queue)) {
            problems.add("QUEUE_62");
        }
        if (rule63Amount(queue)) {
            problems.add("QUEUE_63");
        }
        if (rule64Attempts(queue)) {
            problems.add("QUEUE_64");
        }
        if (rule65Score(queue)) {
            problems.add("QUEUE_65");
        }
        if (rule66FeeAmount(queue)) {
            problems.add("QUEUE_66");
        }
        if (rule67RatePercent(queue)) {
            problems.add("QUEUE_67");
        }
        if (rule68Term(queue)) {
            problems.add("QUEUE_68");
        }
        if (rule69LimitAmount(queue)) {
            problems.add("QUEUE_69");
        }
        if (rule70Priority(queue)) {
            problems.add("QUEUE_70");
        }
        if (rule71Amount(queue)) {
            problems.add("QUEUE_71");
        }
        if (rule72Attempts(queue)) {
            problems.add("QUEUE_72");
        }
        if (rule73Score(queue)) {
            problems.add("QUEUE_73");
        }
        if (rule74FeeAmount(queue)) {
            problems.add("QUEUE_74");
        }
        if (rule75RatePercent(queue)) {
            problems.add("QUEUE_75");
        }
        if (rule76Term(queue)) {
            problems.add("QUEUE_76");
        }
        if (rule77LimitAmount(queue)) {
            problems.add("QUEUE_77");
        }
        if (rule78Priority(queue)) {
            problems.add("QUEUE_78");
        }
        if (rule79Amount(queue)) {
            problems.add("QUEUE_79");
        }
        if (rule80Attempts(queue)) {
            problems.add("QUEUE_80");
        }
        if (rule81Score(queue)) {
            problems.add("QUEUE_81");
        }
        if (rule82FeeAmount(queue)) {
            problems.add("QUEUE_82");
        }
        if (rule83RatePercent(queue)) {
            problems.add("QUEUE_83");
        }
        if (rule84Term(queue)) {
            problems.add("QUEUE_84");
        }
        if (rule85LimitAmount(queue)) {
            problems.add("QUEUE_85");
        }
        if (rule86Priority(queue)) {
            problems.add("QUEUE_86");
        }
        if (rule87Amount(queue)) {
            problems.add("QUEUE_87");
        }
        if (rule88Attempts(queue)) {
            problems.add("QUEUE_88");
        }
        if (rule89Score(queue)) {
            problems.add("QUEUE_89");
        }
        if (rule90FeeAmount(queue)) {
            problems.add("QUEUE_90");
        }
        if (rule91RatePercent(queue)) {
            problems.add("QUEUE_91");
        }
        if (rule92Term(queue)) {
            problems.add("QUEUE_92");
        }
        if (rule93LimitAmount(queue)) {
            problems.add("QUEUE_93");
        }
        if (rule94Priority(queue)) {
            problems.add("QUEUE_94");
        }
        if (rule95Amount(queue)) {
            problems.add("QUEUE_95");
        }
        if (rule96Attempts(queue)) {
            problems.add("QUEUE_96");
        }
        if (rule97Score(queue)) {
            problems.add("QUEUE_97");
        }
        if (rule98FeeAmount(queue)) {
            problems.add("QUEUE_98");
        }
        return problems;
    }

    /** QUEUE_01: score > 13. */
    boolean rule1Score(Queue queue) {
        return queue.getScore() > 13;
    }

    /** QUEUE_02: feeAmount > 1000. */
    boolean rule2FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** QUEUE_03: ratePercent > 5.62. */
    boolean rule3RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("5.62")) > 0;
    }

    /** QUEUE_04: term > 37. */
    boolean rule4Term(Queue queue) {
        return queue.getTerm() > 37;
    }

    /** QUEUE_05: limitAmount >= 250. */
    boolean rule5LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_06: priority < 19. */
    boolean rule6Priority(Queue queue) {
        return queue.getPriority() < 19;
    }

    /** QUEUE_07: amount >= 1000. */
    boolean rule7Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** QUEUE_08: attempts < 17. */
    boolean rule8Attempts(Queue queue) {
        return queue.getAttempts() < 17;
    }

    /** QUEUE_09: score < 29. */
    boolean rule9Score(Queue queue) {
        return queue.getScore() < 29;
    }

    /** QUEUE_10: feeAmount > 2500. */
    boolean rule10FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_11: ratePercent < 0.71. */
    boolean rule11RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("0.71")) < 0;
    }

    /** QUEUE_12: term < 25. */
    boolean rule12Term(Queue queue) {
        return queue.getTerm() < 25;
    }

    /** QUEUE_13: limitAmount > 2500. */
    boolean rule13LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_14: priority > 8. */
    boolean rule14Priority(Queue queue) {
        return queue.getPriority() > 8;
    }

    /** QUEUE_15: amount > 2500. */
    boolean rule15Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_16: attempts >= 2. */
    boolean rule16Attempts(Queue queue) {
        return queue.getAttempts() >= 2;
    }

    /** QUEUE_17: score > 37. */
    boolean rule17Score(Queue queue) {
        return queue.getScore() > 37;
    }

    /** QUEUE_18: feeAmount < 25000. */
    boolean rule18FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_19: ratePercent < 24.6. */
    boolean rule19RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("24.6")) < 0;
    }

    /** QUEUE_20: term >= 29. */
    boolean rule20Term(Queue queue) {
        return queue.getTerm() >= 29;
    }

    /** QUEUE_21: limitAmount >= 500. */
    boolean rule21LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** QUEUE_22: priority < 25. */
    boolean rule22Priority(Queue queue) {
        return queue.getPriority() < 25;
    }

    /** QUEUE_23: amount < 5000. */
    boolean rule23Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** QUEUE_24: attempts > 9. */
    boolean rule24Attempts(Queue queue) {
        return queue.getAttempts() > 9;
    }

    /** QUEUE_25: score > 33. */
    boolean rule25Score(Queue queue) {
        return queue.getScore() > 33;
    }

    /** QUEUE_26: feeAmount > 250. */
    boolean rule26FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_27: ratePercent > 19.14. */
    boolean rule27RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("19.14")) > 0;
    }

    /** QUEUE_28: term < 16. */
    boolean rule28Term(Queue queue) {
        return queue.getTerm() < 16;
    }

    /** QUEUE_29: limitAmount < 1000. */
    boolean rule29LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_30: priority >= 39. */
    boolean rule30Priority(Queue queue) {
        return queue.getPriority() >= 39;
    }

    /** QUEUE_31: amount > 2500. */
    boolean rule31Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_32: attempts > 33. */
    boolean rule32Attempts(Queue queue) {
        return queue.getAttempts() > 33;
    }

    /** QUEUE_33: score > 36. */
    boolean rule33Score(Queue queue) {
        return queue.getScore() > 36;
    }

    /** QUEUE_34: feeAmount < 2500. */
    boolean rule34FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_35: ratePercent >= 22.98. */
    boolean rule35RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("22.98")) >= 0;
    }

    /** QUEUE_36: term > 11. */
    boolean rule36Term(Queue queue) {
        return queue.getTerm() > 11;
    }

    /** QUEUE_37: limitAmount > 10000. */
    boolean rule37LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_38: priority >= 12. */
    boolean rule38Priority(Queue queue) {
        return queue.getPriority() >= 12;
    }

    /** QUEUE_39: amount < 2500. */
    boolean rule39Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_40: attempts < 27. */
    boolean rule40Attempts(Queue queue) {
        return queue.getAttempts() < 27;
    }

    /** QUEUE_41: score >= 11. */
    boolean rule41Score(Queue queue) {
        return queue.getScore() >= 11;
    }

    /** QUEUE_42: feeAmount < 10000. */
    boolean rule42FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** QUEUE_43: ratePercent > 24.37. */
    boolean rule43RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("24.37")) > 0;
    }

    /** QUEUE_44: term > 34. */
    boolean rule44Term(Queue queue) {
        return queue.getTerm() > 34;
    }

    /** QUEUE_45: limitAmount < 2500. */
    boolean rule45LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_46: priority < 11. */
    boolean rule46Priority(Queue queue) {
        return queue.getPriority() < 11;
    }

    /** QUEUE_47: amount > 250. */
    boolean rule47Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_48: attempts > 31. */
    boolean rule48Attempts(Queue queue) {
        return queue.getAttempts() > 31;
    }

    /** QUEUE_49: score < 4. */
    boolean rule49Score(Queue queue) {
        return queue.getScore() < 4;
    }

    /** QUEUE_50: feeAmount < 10000. */
    boolean rule50FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** QUEUE_51: ratePercent < 24.03. */
    boolean rule51RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("24.03")) < 0;
    }

    /** QUEUE_52: term > 35. */
    boolean rule52Term(Queue queue) {
        return queue.getTerm() > 35;
    }

    /** QUEUE_53: limitAmount < 25000. */
    boolean rule53LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** QUEUE_54: priority > 22. */
    boolean rule54Priority(Queue queue) {
        return queue.getPriority() > 22;
    }

    /** QUEUE_55: amount > 2500. */
    boolean rule55Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_56: attempts >= 4. */
    boolean rule56Attempts(Queue queue) {
        return queue.getAttempts() >= 4;
    }

    /** QUEUE_57: score > 36. */
    boolean rule57Score(Queue queue) {
        return queue.getScore() > 36;
    }

    /** QUEUE_58: feeAmount >= 10000. */
    boolean rule58FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_59: ratePercent < 10.1. */
    boolean rule59RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("10.1")) < 0;
    }

    /** QUEUE_60: term < 17. */
    boolean rule60Term(Queue queue) {
        return queue.getTerm() < 17;
    }

    /** QUEUE_61: limitAmount > 10000. */
    boolean rule61LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_62: priority > 30. */
    boolean rule62Priority(Queue queue) {
        return queue.getPriority() > 30;
    }

    /** QUEUE_63: amount >= 25000. */
    boolean rule63Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_64: attempts >= 25. */
    boolean rule64Attempts(Queue queue) {
        return queue.getAttempts() >= 25;
    }

    /** QUEUE_65: score < 26. */
    boolean rule65Score(Queue queue) {
        return queue.getScore() < 26;
    }

    /** QUEUE_66: feeAmount > 250. */
    boolean rule66FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** QUEUE_67: ratePercent >= 26.0. */
    boolean rule67RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("26.0")) >= 0;
    }

    /** QUEUE_68: term < 19. */
    boolean rule68Term(Queue queue) {
        return queue.getTerm() < 19;
    }

    /** QUEUE_69: limitAmount < 2500. */
    boolean rule69LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** QUEUE_70: priority < 10. */
    boolean rule70Priority(Queue queue) {
        return queue.getPriority() < 10;
    }

    /** QUEUE_71: amount < 1000. */
    boolean rule71Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_72: attempts > 29. */
    boolean rule72Attempts(Queue queue) {
        return queue.getAttempts() > 29;
    }

    /** QUEUE_73: score >= 36. */
    boolean rule73Score(Queue queue) {
        return queue.getScore() >= 36;
    }

    /** QUEUE_74: feeAmount > 10000. */
    boolean rule74FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_75: ratePercent < 24.22. */
    boolean rule75RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("24.22")) < 0;
    }

    /** QUEUE_76: term < 17. */
    boolean rule76Term(Queue queue) {
        return queue.getTerm() < 17;
    }

    /** QUEUE_77: limitAmount >= 25000. */
    boolean rule77LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** QUEUE_78: priority > 38. */
    boolean rule78Priority(Queue queue) {
        return queue.getPriority() > 38;
    }

    /** QUEUE_79: amount < 1000. */
    boolean rule79Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_80: attempts < 21. */
    boolean rule80Attempts(Queue queue) {
        return queue.getAttempts() < 21;
    }

    /** QUEUE_81: score >= 24. */
    boolean rule81Score(Queue queue) {
        return queue.getScore() >= 24;
    }

    /** QUEUE_82: feeAmount < 250. */
    boolean rule82FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** QUEUE_83: ratePercent > 11.46. */
    boolean rule83RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("11.46")) > 0;
    }

    /** QUEUE_84: term < 31. */
    boolean rule84Term(Queue queue) {
        return queue.getTerm() < 31;
    }

    /** QUEUE_85: limitAmount > 2500. */
    boolean rule85LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** QUEUE_86: priority >= 9. */
    boolean rule86Priority(Queue queue) {
        return queue.getPriority() >= 9;
    }

    /** QUEUE_87: amount >= 250. */
    boolean rule87Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** QUEUE_88: attempts < 40. */
    boolean rule88Attempts(Queue queue) {
        return queue.getAttempts() < 40;
    }

    /** QUEUE_89: score < 23. */
    boolean rule89Score(Queue queue) {
        return queue.getScore() < 23;
    }

    /** QUEUE_90: feeAmount < 1000. */
    boolean rule90FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** QUEUE_91: ratePercent < 6.24. */
    boolean rule91RatePercent(Queue queue) {
        return queue.getRatePercent() != null && queue.getRatePercent().compareTo(new BigDecimal("6.24")) < 0;
    }

    /** QUEUE_92: term >= 3. */
    boolean rule92Term(Queue queue) {
        return queue.getTerm() >= 3;
    }

    /** QUEUE_93: limitAmount > 10000. */
    boolean rule93LimitAmount(Queue queue) {
        return queue.getLimitAmount() != null && queue.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** QUEUE_94: priority > 40. */
    boolean rule94Priority(Queue queue) {
        return queue.getPriority() > 40;
    }

    /** QUEUE_95: amount >= 10000. */
    boolean rule95Amount(Queue queue) {
        return queue.getAmount() != null && queue.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** QUEUE_96: attempts >= 10. */
    boolean rule96Attempts(Queue queue) {
        return queue.getAttempts() >= 10;
    }

    /** QUEUE_97: score > 33. */
    boolean rule97Score(Queue queue) {
        return queue.getScore() > 33;
    }

    /** QUEUE_98: feeAmount >= 1000. */
    boolean rule98FeeAmount(Queue queue) {
        return queue.getFeeAmount() != null && queue.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}
