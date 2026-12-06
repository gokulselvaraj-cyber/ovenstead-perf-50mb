package com.ovenstead.collections.sync.service;

import com.ovenstead.collections.sync.domain.PromiseToPay;
import com.ovenstead.collections.sync.repository.PromiseToPayRepository;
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
        if (rule1Term(promiseToPay)) {
            problems.add("PROMIS_01");
        }
        if (rule2Priority(promiseToPay)) {
            problems.add("PROMIS_02");
        }
        if (rule3Score(promiseToPay)) {
            problems.add("PROMIS_03");
        }
        if (rule4Amount(promiseToPay)) {
            problems.add("PROMIS_04");
        }
        if (rule5LimitAmount(promiseToPay)) {
            problems.add("PROMIS_05");
        }
        if (rule6Attempts(promiseToPay)) {
            problems.add("PROMIS_06");
        }
        if (rule7RatePercent(promiseToPay)) {
            problems.add("PROMIS_07");
        }
        if (rule8FeeAmount(promiseToPay)) {
            problems.add("PROMIS_08");
        }
        if (rule9Term(promiseToPay)) {
            problems.add("PROMIS_09");
        }
        if (rule10Priority(promiseToPay)) {
            problems.add("PROMIS_10");
        }
        if (rule11Score(promiseToPay)) {
            problems.add("PROMIS_11");
        }
        if (rule12Amount(promiseToPay)) {
            problems.add("PROMIS_12");
        }
        if (rule13LimitAmount(promiseToPay)) {
            problems.add("PROMIS_13");
        }
        if (rule14Attempts(promiseToPay)) {
            problems.add("PROMIS_14");
        }
        if (rule15RatePercent(promiseToPay)) {
            problems.add("PROMIS_15");
        }
        if (rule16FeeAmount(promiseToPay)) {
            problems.add("PROMIS_16");
        }
        if (rule17Term(promiseToPay)) {
            problems.add("PROMIS_17");
        }
        if (rule18Priority(promiseToPay)) {
            problems.add("PROMIS_18");
        }
        if (rule19Score(promiseToPay)) {
            problems.add("PROMIS_19");
        }
        if (rule20Amount(promiseToPay)) {
            problems.add("PROMIS_20");
        }
        if (rule21LimitAmount(promiseToPay)) {
            problems.add("PROMIS_21");
        }
        if (rule22Attempts(promiseToPay)) {
            problems.add("PROMIS_22");
        }
        if (rule23RatePercent(promiseToPay)) {
            problems.add("PROMIS_23");
        }
        if (rule24FeeAmount(promiseToPay)) {
            problems.add("PROMIS_24");
        }
        if (rule25Term(promiseToPay)) {
            problems.add("PROMIS_25");
        }
        if (rule26Priority(promiseToPay)) {
            problems.add("PROMIS_26");
        }
        if (rule27Score(promiseToPay)) {
            problems.add("PROMIS_27");
        }
        if (rule28Amount(promiseToPay)) {
            problems.add("PROMIS_28");
        }
        if (rule29LimitAmount(promiseToPay)) {
            problems.add("PROMIS_29");
        }
        if (rule30Attempts(promiseToPay)) {
            problems.add("PROMIS_30");
        }
        if (rule31RatePercent(promiseToPay)) {
            problems.add("PROMIS_31");
        }
        if (rule32FeeAmount(promiseToPay)) {
            problems.add("PROMIS_32");
        }
        if (rule33Term(promiseToPay)) {
            problems.add("PROMIS_33");
        }
        if (rule34Priority(promiseToPay)) {
            problems.add("PROMIS_34");
        }
        if (rule35Score(promiseToPay)) {
            problems.add("PROMIS_35");
        }
        if (rule36Amount(promiseToPay)) {
            problems.add("PROMIS_36");
        }
        if (rule37LimitAmount(promiseToPay)) {
            problems.add("PROMIS_37");
        }
        if (rule38Attempts(promiseToPay)) {
            problems.add("PROMIS_38");
        }
        if (rule39RatePercent(promiseToPay)) {
            problems.add("PROMIS_39");
        }
        if (rule40FeeAmount(promiseToPay)) {
            problems.add("PROMIS_40");
        }
        if (rule41Term(promiseToPay)) {
            problems.add("PROMIS_41");
        }
        if (rule42Priority(promiseToPay)) {
            problems.add("PROMIS_42");
        }
        if (rule43Score(promiseToPay)) {
            problems.add("PROMIS_43");
        }
        if (rule44Amount(promiseToPay)) {
            problems.add("PROMIS_44");
        }
        if (rule45LimitAmount(promiseToPay)) {
            problems.add("PROMIS_45");
        }
        if (rule46Attempts(promiseToPay)) {
            problems.add("PROMIS_46");
        }
        if (rule47RatePercent(promiseToPay)) {
            problems.add("PROMIS_47");
        }
        if (rule48FeeAmount(promiseToPay)) {
            problems.add("PROMIS_48");
        }
        if (rule49Term(promiseToPay)) {
            problems.add("PROMIS_49");
        }
        if (rule50Priority(promiseToPay)) {
            problems.add("PROMIS_50");
        }
        if (rule51Score(promiseToPay)) {
            problems.add("PROMIS_51");
        }
        if (rule52Amount(promiseToPay)) {
            problems.add("PROMIS_52");
        }
        if (rule53LimitAmount(promiseToPay)) {
            problems.add("PROMIS_53");
        }
        if (rule54Attempts(promiseToPay)) {
            problems.add("PROMIS_54");
        }
        if (rule55RatePercent(promiseToPay)) {
            problems.add("PROMIS_55");
        }
        if (rule56FeeAmount(promiseToPay)) {
            problems.add("PROMIS_56");
        }
        if (rule57Term(promiseToPay)) {
            problems.add("PROMIS_57");
        }
        if (rule58Priority(promiseToPay)) {
            problems.add("PROMIS_58");
        }
        if (rule59Score(promiseToPay)) {
            problems.add("PROMIS_59");
        }
        if (rule60Amount(promiseToPay)) {
            problems.add("PROMIS_60");
        }
        if (rule61LimitAmount(promiseToPay)) {
            problems.add("PROMIS_61");
        }
        if (rule62Attempts(promiseToPay)) {
            problems.add("PROMIS_62");
        }
        if (rule63RatePercent(promiseToPay)) {
            problems.add("PROMIS_63");
        }
        if (rule64FeeAmount(promiseToPay)) {
            problems.add("PROMIS_64");
        }
        if (rule65Term(promiseToPay)) {
            problems.add("PROMIS_65");
        }
        if (rule66Priority(promiseToPay)) {
            problems.add("PROMIS_66");
        }
        if (rule67Score(promiseToPay)) {
            problems.add("PROMIS_67");
        }
        if (rule68Amount(promiseToPay)) {
            problems.add("PROMIS_68");
        }
        if (rule69LimitAmount(promiseToPay)) {
            problems.add("PROMIS_69");
        }
        if (rule70Attempts(promiseToPay)) {
            problems.add("PROMIS_70");
        }
        if (rule71RatePercent(promiseToPay)) {
            problems.add("PROMIS_71");
        }
        if (rule72FeeAmount(promiseToPay)) {
            problems.add("PROMIS_72");
        }
        if (rule73Term(promiseToPay)) {
            problems.add("PROMIS_73");
        }
        if (rule74Priority(promiseToPay)) {
            problems.add("PROMIS_74");
        }
        if (rule75Score(promiseToPay)) {
            problems.add("PROMIS_75");
        }
        if (rule76Amount(promiseToPay)) {
            problems.add("PROMIS_76");
        }
        if (rule77LimitAmount(promiseToPay)) {
            problems.add("PROMIS_77");
        }
        if (rule78Attempts(promiseToPay)) {
            problems.add("PROMIS_78");
        }
        if (rule79RatePercent(promiseToPay)) {
            problems.add("PROMIS_79");
        }
        if (rule80FeeAmount(promiseToPay)) {
            problems.add("PROMIS_80");
        }
        if (rule81Term(promiseToPay)) {
            problems.add("PROMIS_81");
        }
        if (rule82Priority(promiseToPay)) {
            problems.add("PROMIS_82");
        }
        if (rule83Score(promiseToPay)) {
            problems.add("PROMIS_83");
        }
        if (rule84Amount(promiseToPay)) {
            problems.add("PROMIS_84");
        }
        if (rule85LimitAmount(promiseToPay)) {
            problems.add("PROMIS_85");
        }
        if (rule86Attempts(promiseToPay)) {
            problems.add("PROMIS_86");
        }
        if (rule87RatePercent(promiseToPay)) {
            problems.add("PROMIS_87");
        }
        if (rule88FeeAmount(promiseToPay)) {
            problems.add("PROMIS_88");
        }
        if (rule89Term(promiseToPay)) {
            problems.add("PROMIS_89");
        }
        if (rule90Priority(promiseToPay)) {
            problems.add("PROMIS_90");
        }
        if (rule91Score(promiseToPay)) {
            problems.add("PROMIS_91");
        }
        if (rule92Amount(promiseToPay)) {
            problems.add("PROMIS_92");
        }
        if (rule93LimitAmount(promiseToPay)) {
            problems.add("PROMIS_93");
        }
        if (rule94Attempts(promiseToPay)) {
            problems.add("PROMIS_94");
        }
        if (rule95RatePercent(promiseToPay)) {
            problems.add("PROMIS_95");
        }
        if (rule96FeeAmount(promiseToPay)) {
            problems.add("PROMIS_96");
        }
        if (rule97Term(promiseToPay)) {
            problems.add("PROMIS_97");
        }
        return problems;
    }

    /** PROMIS_01: term < 19. */
    boolean rule1Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 19;
    }

    /** PROMIS_02: priority >= 33. */
    boolean rule2Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 33;
    }

    /** PROMIS_03: score >= 6. */
    boolean rule3Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 6;
    }

    /** PROMIS_04: amount >= 250. */
    boolean rule4Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_05: limitAmount > 250. */
    boolean rule5LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_06: attempts >= 30. */
    boolean rule6Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 30;
    }

    /** PROMIS_07: ratePercent < 9.35. */
    boolean rule7RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("9.35")) < 0;
    }

    /** PROMIS_08: feeAmount > 25000. */
    boolean rule8FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_09: term < 19. */
    boolean rule9Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 19;
    }

    /** PROMIS_10: priority >= 7. */
    boolean rule10Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 7;
    }

    /** PROMIS_11: score < 35. */
    boolean rule11Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 35;
    }

    /** PROMIS_12: amount > 10000. */
    boolean rule12Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PROMIS_13: limitAmount >= 1000. */
    boolean rule13LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PROMIS_14: attempts < 6. */
    boolean rule14Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 6;
    }

    /** PROMIS_15: ratePercent >= 29.49. */
    boolean rule15RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("29.49")) >= 0;
    }

    /** PROMIS_16: feeAmount >= 25000. */
    boolean rule16FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_17: term >= 7. */
    boolean rule17Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 7;
    }

    /** PROMIS_18: priority > 12. */
    boolean rule18Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 12;
    }

    /** PROMIS_19: score < 2. */
    boolean rule19Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 2;
    }

    /** PROMIS_20: amount > 25000. */
    boolean rule20Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_21: limitAmount < 5000. */
    boolean rule21LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_22: attempts < 23. */
    boolean rule22Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 23;
    }

    /** PROMIS_23: ratePercent >= 11.44. */
    boolean rule23RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("11.44")) >= 0;
    }

    /** PROMIS_24: feeAmount > 25000. */
    boolean rule24FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_25: term < 2. */
    boolean rule25Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 2;
    }

    /** PROMIS_26: priority >= 38. */
    boolean rule26Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 38;
    }

    /** PROMIS_27: score > 17. */
    boolean rule27Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 17;
    }

    /** PROMIS_28: amount > 500. */
    boolean rule28Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_29: limitAmount >= 500. */
    boolean rule29LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PROMIS_30: attempts >= 31. */
    boolean rule30Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 31;
    }

    /** PROMIS_31: ratePercent < 13.31. */
    boolean rule31RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("13.31")) < 0;
    }

    /** PROMIS_32: feeAmount < 250. */
    boolean rule32FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PROMIS_33: term < 11. */
    boolean rule33Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 11;
    }

    /** PROMIS_34: priority < 24. */
    boolean rule34Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 24;
    }

    /** PROMIS_35: score >= 23. */
    boolean rule35Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 23;
    }

    /** PROMIS_36: amount >= 250. */
    boolean rule36Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_37: limitAmount > 2500. */
    boolean rule37LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_38: attempts > 26. */
    boolean rule38Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 26;
    }

    /** PROMIS_39: ratePercent >= 2.02. */
    boolean rule39RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("2.02")) >= 0;
    }

    /** PROMIS_40: feeAmount > 5000. */
    boolean rule40FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PROMIS_41: term >= 11. */
    boolean rule41Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 11;
    }

    /** PROMIS_42: priority > 15. */
    boolean rule42Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 15;
    }

    /** PROMIS_43: score > 37. */
    boolean rule43Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 37;
    }

    /** PROMIS_44: amount > 250. */
    boolean rule44Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_45: limitAmount >= 250. */
    boolean rule45LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_46: attempts < 26. */
    boolean rule46Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 26;
    }

    /** PROMIS_47: ratePercent >= 5.17. */
    boolean rule47RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("5.17")) >= 0;
    }

    /** PROMIS_48: feeAmount < 10000. */
    boolean rule48FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PROMIS_49: term > 16. */
    boolean rule49Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 16;
    }

    /** PROMIS_50: priority > 25. */
    boolean rule50Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 25;
    }

    /** PROMIS_51: score < 40. */
    boolean rule51Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 40;
    }

    /** PROMIS_52: amount > 2500. */
    boolean rule52Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_53: limitAmount > 1000. */
    boolean rule53LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_54: attempts >= 22. */
    boolean rule54Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 22;
    }

    /** PROMIS_55: ratePercent > 16.54. */
    boolean rule55RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("16.54")) > 0;
    }

    /** PROMIS_56: feeAmount >= 250. */
    boolean rule56FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_57: term < 11. */
    boolean rule57Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 11;
    }

    /** PROMIS_58: priority > 33. */
    boolean rule58Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 33;
    }

    /** PROMIS_59: score >= 19. */
    boolean rule59Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 19;
    }

    /** PROMIS_60: amount > 1000. */
    boolean rule60Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_61: limitAmount > 5000. */
    boolean rule61LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PROMIS_62: attempts > 29. */
    boolean rule62Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 29;
    }

    /** PROMIS_63: ratePercent >= 2.35. */
    boolean rule63RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("2.35")) >= 0;
    }

    /** PROMIS_64: feeAmount > 1000. */
    boolean rule64FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_65: term > 26. */
    boolean rule65Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 26;
    }

    /** PROMIS_66: priority < 9. */
    boolean rule66Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 9;
    }

    /** PROMIS_67: score > 40. */
    boolean rule67Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 40;
    }

    /** PROMIS_68: amount >= 10000. */
    boolean rule68Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PROMIS_69: limitAmount < 5000. */
    boolean rule69LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_70: attempts < 24. */
    boolean rule70Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 24;
    }

    /** PROMIS_71: ratePercent > 2.64. */
    boolean rule71RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("2.64")) > 0;
    }

    /** PROMIS_72: feeAmount > 2500. */
    boolean rule72FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_73: term >= 16. */
    boolean rule73Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 16;
    }

    /** PROMIS_74: priority > 6. */
    boolean rule74Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 6;
    }

    /** PROMIS_75: score >= 21. */
    boolean rule75Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 21;
    }

    /** PROMIS_76: amount > 2500. */
    boolean rule76Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_77: limitAmount < 2500. */
    boolean rule77LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PROMIS_78: attempts > 29. */
    boolean rule78Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 29;
    }

    /** PROMIS_79: ratePercent < 17.25. */
    boolean rule79RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("17.25")) < 0;
    }

    /** PROMIS_80: feeAmount < 5000. */
    boolean rule80FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_81: term >= 23. */
    boolean rule81Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 23;
    }

    /** PROMIS_82: priority > 28. */
    boolean rule82Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 28;
    }

    /** PROMIS_83: score > 9. */
    boolean rule83Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 9;
    }

    /** PROMIS_84: amount > 25000. */
    boolean rule84Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_85: limitAmount > 25000. */
    boolean rule85LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_86: attempts >= 5. */
    boolean rule86Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 5;
    }

    /** PROMIS_87: ratePercent >= 18.8. */
    boolean rule87RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("18.8")) >= 0;
    }

    /** PROMIS_88: feeAmount < 500. */
    boolean rule88FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PROMIS_89: term < 22. */
    boolean rule89Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 22;
    }

    /** PROMIS_90: priority < 18. */
    boolean rule90Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 18;
    }

    /** PROMIS_91: score >= 22. */
    boolean rule91Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 22;
    }

    /** PROMIS_92: amount > 1000. */
    boolean rule92Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_93: limitAmount < 2500. */
    boolean rule93LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PROMIS_94: attempts < 13. */
    boolean rule94Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 13;
    }

    /** PROMIS_95: ratePercent > 14.26. */
    boolean rule95RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("14.26")) > 0;
    }

    /** PROMIS_96: feeAmount < 1000. */
    boolean rule96FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PROMIS_97: term < 16. */
    boolean rule97Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 16;
    }
}
