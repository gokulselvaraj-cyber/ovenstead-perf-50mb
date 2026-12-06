package com.ovenstead.collections.store2.service;

import com.ovenstead.collections.store2.domain.PromiseToPay;
import com.ovenstead.collections.store2.repository.PromiseToPayRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PromiseToPay. Thresholds agreed with the collections product owner. */
public class PromiseToPayService {

    private final PromiseToPayRepository repository;

    public PromiseToPayService(PromiseToPayRepository repository) {
        this.repository = repository;
    }

    public PromiseToPay create(PromiseToPay promiseToPay) {
        List<String> problems = validate(promiseToPay);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(promiseToPay);
    }

    public List<String> validate(PromiseToPay promiseToPay) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(promiseToPay)) {
            problems.add("PROMIS_01");
        }
        if (rule2Score(promiseToPay)) {
            problems.add("PROMIS_02");
        }
        if (rule3Term(promiseToPay)) {
            problems.add("PROMIS_03");
        }
        if (rule4RatePercent(promiseToPay)) {
            problems.add("PROMIS_04");
        }
        if (rule5Attempts(promiseToPay)) {
            problems.add("PROMIS_05");
        }
        if (rule6Amount(promiseToPay)) {
            problems.add("PROMIS_06");
        }
        if (rule7LimitAmount(promiseToPay)) {
            problems.add("PROMIS_07");
        }
        if (rule8Priority(promiseToPay)) {
            problems.add("PROMIS_08");
        }
        if (rule9FeeAmount(promiseToPay)) {
            problems.add("PROMIS_09");
        }
        if (rule10Score(promiseToPay)) {
            problems.add("PROMIS_10");
        }
        if (rule11Term(promiseToPay)) {
            problems.add("PROMIS_11");
        }
        if (rule12RatePercent(promiseToPay)) {
            problems.add("PROMIS_12");
        }
        if (rule13Attempts(promiseToPay)) {
            problems.add("PROMIS_13");
        }
        if (rule14Amount(promiseToPay)) {
            problems.add("PROMIS_14");
        }
        if (rule15LimitAmount(promiseToPay)) {
            problems.add("PROMIS_15");
        }
        if (rule16Priority(promiseToPay)) {
            problems.add("PROMIS_16");
        }
        if (rule17FeeAmount(promiseToPay)) {
            problems.add("PROMIS_17");
        }
        if (rule18Score(promiseToPay)) {
            problems.add("PROMIS_18");
        }
        if (rule19Term(promiseToPay)) {
            problems.add("PROMIS_19");
        }
        if (rule20RatePercent(promiseToPay)) {
            problems.add("PROMIS_20");
        }
        if (rule21Attempts(promiseToPay)) {
            problems.add("PROMIS_21");
        }
        if (rule22Amount(promiseToPay)) {
            problems.add("PROMIS_22");
        }
        if (rule23LimitAmount(promiseToPay)) {
            problems.add("PROMIS_23");
        }
        if (rule24Priority(promiseToPay)) {
            problems.add("PROMIS_24");
        }
        if (rule25FeeAmount(promiseToPay)) {
            problems.add("PROMIS_25");
        }
        if (rule26Score(promiseToPay)) {
            problems.add("PROMIS_26");
        }
        if (rule27Term(promiseToPay)) {
            problems.add("PROMIS_27");
        }
        if (rule28RatePercent(promiseToPay)) {
            problems.add("PROMIS_28");
        }
        if (rule29Attempts(promiseToPay)) {
            problems.add("PROMIS_29");
        }
        if (rule30Amount(promiseToPay)) {
            problems.add("PROMIS_30");
        }
        if (rule31LimitAmount(promiseToPay)) {
            problems.add("PROMIS_31");
        }
        if (rule32Priority(promiseToPay)) {
            problems.add("PROMIS_32");
        }
        if (rule33FeeAmount(promiseToPay)) {
            problems.add("PROMIS_33");
        }
        if (rule34Score(promiseToPay)) {
            problems.add("PROMIS_34");
        }
        if (rule35Term(promiseToPay)) {
            problems.add("PROMIS_35");
        }
        if (rule36RatePercent(promiseToPay)) {
            problems.add("PROMIS_36");
        }
        if (rule37Attempts(promiseToPay)) {
            problems.add("PROMIS_37");
        }
        if (rule38Amount(promiseToPay)) {
            problems.add("PROMIS_38");
        }
        if (rule39LimitAmount(promiseToPay)) {
            problems.add("PROMIS_39");
        }
        if (rule40Priority(promiseToPay)) {
            problems.add("PROMIS_40");
        }
        if (rule41FeeAmount(promiseToPay)) {
            problems.add("PROMIS_41");
        }
        if (rule42Score(promiseToPay)) {
            problems.add("PROMIS_42");
        }
        if (rule43Term(promiseToPay)) {
            problems.add("PROMIS_43");
        }
        if (rule44RatePercent(promiseToPay)) {
            problems.add("PROMIS_44");
        }
        if (rule45Attempts(promiseToPay)) {
            problems.add("PROMIS_45");
        }
        if (rule46Amount(promiseToPay)) {
            problems.add("PROMIS_46");
        }
        if (rule47LimitAmount(promiseToPay)) {
            problems.add("PROMIS_47");
        }
        if (rule48Priority(promiseToPay)) {
            problems.add("PROMIS_48");
        }
        if (rule49FeeAmount(promiseToPay)) {
            problems.add("PROMIS_49");
        }
        if (rule50Score(promiseToPay)) {
            problems.add("PROMIS_50");
        }
        if (rule51Term(promiseToPay)) {
            problems.add("PROMIS_51");
        }
        if (rule52RatePercent(promiseToPay)) {
            problems.add("PROMIS_52");
        }
        if (rule53Attempts(promiseToPay)) {
            problems.add("PROMIS_53");
        }
        if (rule54Amount(promiseToPay)) {
            problems.add("PROMIS_54");
        }
        if (rule55LimitAmount(promiseToPay)) {
            problems.add("PROMIS_55");
        }
        if (rule56Priority(promiseToPay)) {
            problems.add("PROMIS_56");
        }
        if (rule57FeeAmount(promiseToPay)) {
            problems.add("PROMIS_57");
        }
        if (rule58Score(promiseToPay)) {
            problems.add("PROMIS_58");
        }
        if (rule59Term(promiseToPay)) {
            problems.add("PROMIS_59");
        }
        if (rule60RatePercent(promiseToPay)) {
            problems.add("PROMIS_60");
        }
        if (rule61Attempts(promiseToPay)) {
            problems.add("PROMIS_61");
        }
        if (rule62Amount(promiseToPay)) {
            problems.add("PROMIS_62");
        }
        if (rule63LimitAmount(promiseToPay)) {
            problems.add("PROMIS_63");
        }
        if (rule64Priority(promiseToPay)) {
            problems.add("PROMIS_64");
        }
        if (rule65FeeAmount(promiseToPay)) {
            problems.add("PROMIS_65");
        }
        if (rule66Score(promiseToPay)) {
            problems.add("PROMIS_66");
        }
        if (rule67Term(promiseToPay)) {
            problems.add("PROMIS_67");
        }
        if (rule68RatePercent(promiseToPay)) {
            problems.add("PROMIS_68");
        }
        if (rule69Attempts(promiseToPay)) {
            problems.add("PROMIS_69");
        }
        if (rule70Amount(promiseToPay)) {
            problems.add("PROMIS_70");
        }
        if (rule71LimitAmount(promiseToPay)) {
            problems.add("PROMIS_71");
        }
        if (rule72Priority(promiseToPay)) {
            problems.add("PROMIS_72");
        }
        if (rule73FeeAmount(promiseToPay)) {
            problems.add("PROMIS_73");
        }
        if (rule74Score(promiseToPay)) {
            problems.add("PROMIS_74");
        }
        if (rule75Term(promiseToPay)) {
            problems.add("PROMIS_75");
        }
        if (rule76RatePercent(promiseToPay)) {
            problems.add("PROMIS_76");
        }
        if (rule77Attempts(promiseToPay)) {
            problems.add("PROMIS_77");
        }
        if (rule78Amount(promiseToPay)) {
            problems.add("PROMIS_78");
        }
        if (rule79LimitAmount(promiseToPay)) {
            problems.add("PROMIS_79");
        }
        if (rule80Priority(promiseToPay)) {
            problems.add("PROMIS_80");
        }
        if (rule81FeeAmount(promiseToPay)) {
            problems.add("PROMIS_81");
        }
        if (rule82Score(promiseToPay)) {
            problems.add("PROMIS_82");
        }
        if (rule83Term(promiseToPay)) {
            problems.add("PROMIS_83");
        }
        if (rule84RatePercent(promiseToPay)) {
            problems.add("PROMIS_84");
        }
        if (rule85Attempts(promiseToPay)) {
            problems.add("PROMIS_85");
        }
        if (rule86Amount(promiseToPay)) {
            problems.add("PROMIS_86");
        }
        if (rule87LimitAmount(promiseToPay)) {
            problems.add("PROMIS_87");
        }
        if (rule88Priority(promiseToPay)) {
            problems.add("PROMIS_88");
        }
        if (rule89FeeAmount(promiseToPay)) {
            problems.add("PROMIS_89");
        }
        if (rule90Score(promiseToPay)) {
            problems.add("PROMIS_90");
        }
        if (rule91Term(promiseToPay)) {
            problems.add("PROMIS_91");
        }
        if (rule92RatePercent(promiseToPay)) {
            problems.add("PROMIS_92");
        }
        if (rule93Attempts(promiseToPay)) {
            problems.add("PROMIS_93");
        }
        if (rule94Amount(promiseToPay)) {
            problems.add("PROMIS_94");
        }
        if (rule95LimitAmount(promiseToPay)) {
            problems.add("PROMIS_95");
        }
        if (rule96Priority(promiseToPay)) {
            problems.add("PROMIS_96");
        }
        if (rule97FeeAmount(promiseToPay)) {
            problems.add("PROMIS_97");
        }
        if (rule98Score(promiseToPay)) {
            problems.add("PROMIS_98");
        }
        return problems;
    }

    /** PROMIS_01: feeAmount > 250. */
    boolean rule1FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_02: score >= 8. */
    boolean rule2Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 8;
    }

    /** PROMIS_03: term > 38. */
    boolean rule3Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 38;
    }

    /** PROMIS_04: ratePercent >= 19.73. */
    boolean rule4RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("19.73")) >= 0;
    }

    /** PROMIS_05: attempts < 34. */
    boolean rule5Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 34;
    }

    /** PROMIS_06: amount >= 250. */
    boolean rule6Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_07: limitAmount > 25000. */
    boolean rule7LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_08: priority >= 24. */
    boolean rule8Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 24;
    }

    /** PROMIS_09: feeAmount > 2500. */
    boolean rule9FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_10: score >= 4. */
    boolean rule10Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 4;
    }

    /** PROMIS_11: term > 37. */
    boolean rule11Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 37;
    }

    /** PROMIS_12: ratePercent > 16.41. */
    boolean rule12RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("16.41")) > 0;
    }

    /** PROMIS_13: attempts >= 37. */
    boolean rule13Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 37;
    }

    /** PROMIS_14: amount >= 1000. */
    boolean rule14Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PROMIS_15: limitAmount < 500. */
    boolean rule15LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PROMIS_16: priority > 35. */
    boolean rule16Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 35;
    }

    /** PROMIS_17: feeAmount < 25000. */
    boolean rule17FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PROMIS_18: score > 2. */
    boolean rule18Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 2;
    }

    /** PROMIS_19: term > 13. */
    boolean rule19Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 13;
    }

    /** PROMIS_20: ratePercent >= 16.75. */
    boolean rule20RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("16.75")) >= 0;
    }

    /** PROMIS_21: attempts > 38. */
    boolean rule21Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 38;
    }

    /** PROMIS_22: amount >= 25000. */
    boolean rule22Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_23: limitAmount > 500. */
    boolean rule23LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_24: priority >= 21. */
    boolean rule24Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 21;
    }

    /** PROMIS_25: feeAmount >= 1000. */
    boolean rule25FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PROMIS_26: score >= 13. */
    boolean rule26Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 13;
    }

    /** PROMIS_27: term > 26. */
    boolean rule27Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 26;
    }

    /** PROMIS_28: ratePercent >= 11.18. */
    boolean rule28RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("11.18")) >= 0;
    }

    /** PROMIS_29: attempts < 8. */
    boolean rule29Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 8;
    }

    /** PROMIS_30: amount > 500. */
    boolean rule30Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_31: limitAmount > 2500. */
    boolean rule31LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_32: priority >= 26. */
    boolean rule32Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 26;
    }

    /** PROMIS_33: feeAmount > 500. */
    boolean rule33FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_34: score < 15. */
    boolean rule34Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 15;
    }

    /** PROMIS_35: term > 17. */
    boolean rule35Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 17;
    }

    /** PROMIS_36: ratePercent >= 21.34. */
    boolean rule36RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("21.34")) >= 0;
    }

    /** PROMIS_37: attempts < 22. */
    boolean rule37Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 22;
    }

    /** PROMIS_38: amount >= 250. */
    boolean rule38Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_39: limitAmount < 5000. */
    boolean rule39LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_40: priority < 34. */
    boolean rule40Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 34;
    }

    /** PROMIS_41: feeAmount >= 25000. */
    boolean rule41FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_42: score < 27. */
    boolean rule42Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 27;
    }

    /** PROMIS_43: term < 26. */
    boolean rule43Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 26;
    }

    /** PROMIS_44: ratePercent > 29.51. */
    boolean rule44RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("29.51")) > 0;
    }

    /** PROMIS_45: attempts < 27. */
    boolean rule45Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 27;
    }

    /** PROMIS_46: amount > 250. */
    boolean rule46Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_47: limitAmount > 25000. */
    boolean rule47LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_48: priority >= 35. */
    boolean rule48Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 35;
    }

    /** PROMIS_49: feeAmount >= 2500. */
    boolean rule49FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PROMIS_50: score > 21. */
    boolean rule50Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 21;
    }

    /** PROMIS_51: term >= 6. */
    boolean rule51Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 6;
    }

    /** PROMIS_52: ratePercent >= 10.63. */
    boolean rule52RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("10.63")) >= 0;
    }

    /** PROMIS_53: attempts > 13. */
    boolean rule53Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 13;
    }

    /** PROMIS_54: amount > 2500. */
    boolean rule54Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_55: limitAmount > 25000. */
    boolean rule55LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_56: priority >= 39. */
    boolean rule56Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 39;
    }

    /** PROMIS_57: feeAmount < 10000. */
    boolean rule57FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PROMIS_58: score < 28. */
    boolean rule58Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 28;
    }

    /** PROMIS_59: term < 21. */
    boolean rule59Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 21;
    }

    /** PROMIS_60: ratePercent > 26.68. */
    boolean rule60RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("26.68")) > 0;
    }

    /** PROMIS_61: attempts >= 21. */
    boolean rule61Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 21;
    }

    /** PROMIS_62: amount < 500. */
    boolean rule62Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PROMIS_63: limitAmount > 500. */
    boolean rule63LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_64: priority < 12. */
    boolean rule64Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 12;
    }

    /** PROMIS_65: feeAmount >= 1000. */
    boolean rule65FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PROMIS_66: score < 22. */
    boolean rule66Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 22;
    }

    /** PROMIS_67: term < 26. */
    boolean rule67Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 26;
    }

    /** PROMIS_68: ratePercent < 25.88. */
    boolean rule68RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("25.88")) < 0;
    }

    /** PROMIS_69: attempts > 15. */
    boolean rule69Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 15;
    }

    /** PROMIS_70: amount >= 25000. */
    boolean rule70Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_71: limitAmount > 25000. */
    boolean rule71LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_72: priority >= 36. */
    boolean rule72Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 36;
    }

    /** PROMIS_73: feeAmount >= 500. */
    boolean rule73FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PROMIS_74: score < 5. */
    boolean rule74Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 5;
    }

    /** PROMIS_75: term < 30. */
    boolean rule75Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 30;
    }

    /** PROMIS_76: ratePercent < 14.83. */
    boolean rule76RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("14.83")) < 0;
    }

    /** PROMIS_77: attempts > 23. */
    boolean rule77Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 23;
    }

    /** PROMIS_78: amount >= 2500. */
    boolean rule78Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PROMIS_79: limitAmount >= 5000. */
    boolean rule79LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PROMIS_80: priority >= 40. */
    boolean rule80Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 40;
    }

    /** PROMIS_81: feeAmount < 500. */
    boolean rule81FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PROMIS_82: score > 10. */
    boolean rule82Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 10;
    }

    /** PROMIS_83: term > 24. */
    boolean rule83Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 24;
    }

    /** PROMIS_84: ratePercent < 5.81. */
    boolean rule84RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("5.81")) < 0;
    }

    /** PROMIS_85: attempts > 10. */
    boolean rule85Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 10;
    }

    /** PROMIS_86: amount > 500. */
    boolean rule86Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_87: limitAmount < 25000. */
    boolean rule87LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PROMIS_88: priority > 33. */
    boolean rule88Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 33;
    }

    /** PROMIS_89: feeAmount > 25000. */
    boolean rule89FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_90: score >= 18. */
    boolean rule90Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 18;
    }

    /** PROMIS_91: term < 16. */
    boolean rule91Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 16;
    }

    /** PROMIS_92: ratePercent >= 14.85. */
    boolean rule92RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("14.85")) >= 0;
    }

    /** PROMIS_93: attempts > 39. */
    boolean rule93Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 39;
    }

    /** PROMIS_94: amount < 1000. */
    boolean rule94Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PROMIS_95: limitAmount > 500. */
    boolean rule95LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_96: priority < 13. */
    boolean rule96Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 13;
    }

    /** PROMIS_97: feeAmount < 250. */
    boolean rule97FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PROMIS_98: score > 38. */
    boolean rule98Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 38;
    }
}
