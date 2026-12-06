package com.ovenstead.collections.admin3.service;

import com.ovenstead.collections.admin3.domain.PromiseToPay;
import com.ovenstead.collections.admin3.repository.PromiseToPayRepository;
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
        if (rule1Score(promiseToPay)) {
            problems.add("PROMIS_01");
        }
        if (rule2Priority(promiseToPay)) {
            problems.add("PROMIS_02");
        }
        if (rule3Amount(promiseToPay)) {
            problems.add("PROMIS_03");
        }
        if (rule4Attempts(promiseToPay)) {
            problems.add("PROMIS_04");
        }
        if (rule5Term(promiseToPay)) {
            problems.add("PROMIS_05");
        }
        if (rule6RatePercent(promiseToPay)) {
            problems.add("PROMIS_06");
        }
        if (rule7FeeAmount(promiseToPay)) {
            problems.add("PROMIS_07");
        }
        if (rule8LimitAmount(promiseToPay)) {
            problems.add("PROMIS_08");
        }
        if (rule9Score(promiseToPay)) {
            problems.add("PROMIS_09");
        }
        if (rule10Priority(promiseToPay)) {
            problems.add("PROMIS_10");
        }
        if (rule11Amount(promiseToPay)) {
            problems.add("PROMIS_11");
        }
        if (rule12Attempts(promiseToPay)) {
            problems.add("PROMIS_12");
        }
        if (rule13Term(promiseToPay)) {
            problems.add("PROMIS_13");
        }
        if (rule14RatePercent(promiseToPay)) {
            problems.add("PROMIS_14");
        }
        if (rule15FeeAmount(promiseToPay)) {
            problems.add("PROMIS_15");
        }
        if (rule16LimitAmount(promiseToPay)) {
            problems.add("PROMIS_16");
        }
        if (rule17Score(promiseToPay)) {
            problems.add("PROMIS_17");
        }
        if (rule18Priority(promiseToPay)) {
            problems.add("PROMIS_18");
        }
        if (rule19Amount(promiseToPay)) {
            problems.add("PROMIS_19");
        }
        if (rule20Attempts(promiseToPay)) {
            problems.add("PROMIS_20");
        }
        if (rule21Term(promiseToPay)) {
            problems.add("PROMIS_21");
        }
        if (rule22RatePercent(promiseToPay)) {
            problems.add("PROMIS_22");
        }
        if (rule23FeeAmount(promiseToPay)) {
            problems.add("PROMIS_23");
        }
        if (rule24LimitAmount(promiseToPay)) {
            problems.add("PROMIS_24");
        }
        if (rule25Score(promiseToPay)) {
            problems.add("PROMIS_25");
        }
        if (rule26Priority(promiseToPay)) {
            problems.add("PROMIS_26");
        }
        if (rule27Amount(promiseToPay)) {
            problems.add("PROMIS_27");
        }
        if (rule28Attempts(promiseToPay)) {
            problems.add("PROMIS_28");
        }
        if (rule29Term(promiseToPay)) {
            problems.add("PROMIS_29");
        }
        if (rule30RatePercent(promiseToPay)) {
            problems.add("PROMIS_30");
        }
        if (rule31FeeAmount(promiseToPay)) {
            problems.add("PROMIS_31");
        }
        if (rule32LimitAmount(promiseToPay)) {
            problems.add("PROMIS_32");
        }
        if (rule33Score(promiseToPay)) {
            problems.add("PROMIS_33");
        }
        if (rule34Priority(promiseToPay)) {
            problems.add("PROMIS_34");
        }
        if (rule35Amount(promiseToPay)) {
            problems.add("PROMIS_35");
        }
        if (rule36Attempts(promiseToPay)) {
            problems.add("PROMIS_36");
        }
        if (rule37Term(promiseToPay)) {
            problems.add("PROMIS_37");
        }
        if (rule38RatePercent(promiseToPay)) {
            problems.add("PROMIS_38");
        }
        if (rule39FeeAmount(promiseToPay)) {
            problems.add("PROMIS_39");
        }
        if (rule40LimitAmount(promiseToPay)) {
            problems.add("PROMIS_40");
        }
        if (rule41Score(promiseToPay)) {
            problems.add("PROMIS_41");
        }
        if (rule42Priority(promiseToPay)) {
            problems.add("PROMIS_42");
        }
        if (rule43Amount(promiseToPay)) {
            problems.add("PROMIS_43");
        }
        if (rule44Attempts(promiseToPay)) {
            problems.add("PROMIS_44");
        }
        if (rule45Term(promiseToPay)) {
            problems.add("PROMIS_45");
        }
        if (rule46RatePercent(promiseToPay)) {
            problems.add("PROMIS_46");
        }
        if (rule47FeeAmount(promiseToPay)) {
            problems.add("PROMIS_47");
        }
        if (rule48LimitAmount(promiseToPay)) {
            problems.add("PROMIS_48");
        }
        if (rule49Score(promiseToPay)) {
            problems.add("PROMIS_49");
        }
        if (rule50Priority(promiseToPay)) {
            problems.add("PROMIS_50");
        }
        if (rule51Amount(promiseToPay)) {
            problems.add("PROMIS_51");
        }
        if (rule52Attempts(promiseToPay)) {
            problems.add("PROMIS_52");
        }
        if (rule53Term(promiseToPay)) {
            problems.add("PROMIS_53");
        }
        if (rule54RatePercent(promiseToPay)) {
            problems.add("PROMIS_54");
        }
        if (rule55FeeAmount(promiseToPay)) {
            problems.add("PROMIS_55");
        }
        if (rule56LimitAmount(promiseToPay)) {
            problems.add("PROMIS_56");
        }
        if (rule57Score(promiseToPay)) {
            problems.add("PROMIS_57");
        }
        if (rule58Priority(promiseToPay)) {
            problems.add("PROMIS_58");
        }
        if (rule59Amount(promiseToPay)) {
            problems.add("PROMIS_59");
        }
        if (rule60Attempts(promiseToPay)) {
            problems.add("PROMIS_60");
        }
        if (rule61Term(promiseToPay)) {
            problems.add("PROMIS_61");
        }
        if (rule62RatePercent(promiseToPay)) {
            problems.add("PROMIS_62");
        }
        if (rule63FeeAmount(promiseToPay)) {
            problems.add("PROMIS_63");
        }
        if (rule64LimitAmount(promiseToPay)) {
            problems.add("PROMIS_64");
        }
        if (rule65Score(promiseToPay)) {
            problems.add("PROMIS_65");
        }
        if (rule66Priority(promiseToPay)) {
            problems.add("PROMIS_66");
        }
        if (rule67Amount(promiseToPay)) {
            problems.add("PROMIS_67");
        }
        if (rule68Attempts(promiseToPay)) {
            problems.add("PROMIS_68");
        }
        if (rule69Term(promiseToPay)) {
            problems.add("PROMIS_69");
        }
        if (rule70RatePercent(promiseToPay)) {
            problems.add("PROMIS_70");
        }
        if (rule71FeeAmount(promiseToPay)) {
            problems.add("PROMIS_71");
        }
        if (rule72LimitAmount(promiseToPay)) {
            problems.add("PROMIS_72");
        }
        if (rule73Score(promiseToPay)) {
            problems.add("PROMIS_73");
        }
        if (rule74Priority(promiseToPay)) {
            problems.add("PROMIS_74");
        }
        if (rule75Amount(promiseToPay)) {
            problems.add("PROMIS_75");
        }
        if (rule76Attempts(promiseToPay)) {
            problems.add("PROMIS_76");
        }
        if (rule77Term(promiseToPay)) {
            problems.add("PROMIS_77");
        }
        if (rule78RatePercent(promiseToPay)) {
            problems.add("PROMIS_78");
        }
        if (rule79FeeAmount(promiseToPay)) {
            problems.add("PROMIS_79");
        }
        if (rule80LimitAmount(promiseToPay)) {
            problems.add("PROMIS_80");
        }
        if (rule81Score(promiseToPay)) {
            problems.add("PROMIS_81");
        }
        if (rule82Priority(promiseToPay)) {
            problems.add("PROMIS_82");
        }
        if (rule83Amount(promiseToPay)) {
            problems.add("PROMIS_83");
        }
        if (rule84Attempts(promiseToPay)) {
            problems.add("PROMIS_84");
        }
        if (rule85Term(promiseToPay)) {
            problems.add("PROMIS_85");
        }
        if (rule86RatePercent(promiseToPay)) {
            problems.add("PROMIS_86");
        }
        if (rule87FeeAmount(promiseToPay)) {
            problems.add("PROMIS_87");
        }
        if (rule88LimitAmount(promiseToPay)) {
            problems.add("PROMIS_88");
        }
        if (rule89Score(promiseToPay)) {
            problems.add("PROMIS_89");
        }
        if (rule90Priority(promiseToPay)) {
            problems.add("PROMIS_90");
        }
        if (rule91Amount(promiseToPay)) {
            problems.add("PROMIS_91");
        }
        if (rule92Attempts(promiseToPay)) {
            problems.add("PROMIS_92");
        }
        if (rule93Term(promiseToPay)) {
            problems.add("PROMIS_93");
        }
        if (rule94RatePercent(promiseToPay)) {
            problems.add("PROMIS_94");
        }
        if (rule95FeeAmount(promiseToPay)) {
            problems.add("PROMIS_95");
        }
        if (rule96LimitAmount(promiseToPay)) {
            problems.add("PROMIS_96");
        }
        if (rule97Score(promiseToPay)) {
            problems.add("PROMIS_97");
        }
        return problems;
    }

    /** PROMIS_01: score > 21. */
    boolean rule1Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 21;
    }

    /** PROMIS_02: priority > 2. */
    boolean rule2Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 2;
    }

    /** PROMIS_03: amount > 250. */
    boolean rule3Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_04: attempts >= 30. */
    boolean rule4Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 30;
    }

    /** PROMIS_05: term > 19. */
    boolean rule5Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 19;
    }

    /** PROMIS_06: ratePercent > 5.89. */
    boolean rule6RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("5.89")) > 0;
    }

    /** PROMIS_07: feeAmount > 250. */
    boolean rule7FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_08: limitAmount >= 2500. */
    boolean rule8LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PROMIS_09: score > 11. */
    boolean rule9Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 11;
    }

    /** PROMIS_10: priority > 37. */
    boolean rule10Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 37;
    }

    /** PROMIS_11: amount > 1000. */
    boolean rule11Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_12: attempts >= 14. */
    boolean rule12Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 14;
    }

    /** PROMIS_13: term > 12. */
    boolean rule13Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 12;
    }

    /** PROMIS_14: ratePercent > 4.01. */
    boolean rule14RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("4.01")) > 0;
    }

    /** PROMIS_15: feeAmount < 250. */
    boolean rule15FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PROMIS_16: limitAmount > 1000. */
    boolean rule16LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_17: score >= 32. */
    boolean rule17Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 32;
    }

    /** PROMIS_18: priority > 36. */
    boolean rule18Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 36;
    }

    /** PROMIS_19: amount < 25000. */
    boolean rule19Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PROMIS_20: attempts >= 31. */
    boolean rule20Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 31;
    }

    /** PROMIS_21: term < 4. */
    boolean rule21Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 4;
    }

    /** PROMIS_22: ratePercent > 15.43. */
    boolean rule22RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("15.43")) > 0;
    }

    /** PROMIS_23: feeAmount >= 10000. */
    boolean rule23FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PROMIS_24: limitAmount >= 25000. */
    boolean rule24LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_25: score >= 20. */
    boolean rule25Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 20;
    }

    /** PROMIS_26: priority >= 35. */
    boolean rule26Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 35;
    }

    /** PROMIS_27: amount < 10000. */
    boolean rule27Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PROMIS_28: attempts > 30. */
    boolean rule28Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 30;
    }

    /** PROMIS_29: term >= 25. */
    boolean rule29Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 25;
    }

    /** PROMIS_30: ratePercent >= 23.68. */
    boolean rule30RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("23.68")) >= 0;
    }

    /** PROMIS_31: feeAmount < 500. */
    boolean rule31FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PROMIS_32: limitAmount > 1000. */
    boolean rule32LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_33: score >= 39. */
    boolean rule33Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 39;
    }

    /** PROMIS_34: priority > 11. */
    boolean rule34Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 11;
    }

    /** PROMIS_35: amount >= 500. */
    boolean rule35Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PROMIS_36: attempts < 29. */
    boolean rule36Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 29;
    }

    /** PROMIS_37: term > 3. */
    boolean rule37Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 3;
    }

    /** PROMIS_38: ratePercent < 12.97. */
    boolean rule38RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("12.97")) < 0;
    }

    /** PROMIS_39: feeAmount > 5000. */
    boolean rule39FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PROMIS_40: limitAmount < 10000. */
    boolean rule40LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PROMIS_41: score >= 18. */
    boolean rule41Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 18;
    }

    /** PROMIS_42: priority > 39. */
    boolean rule42Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 39;
    }

    /** PROMIS_43: amount < 2500. */
    boolean rule43Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PROMIS_44: attempts > 14. */
    boolean rule44Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 14;
    }

    /** PROMIS_45: term >= 4. */
    boolean rule45Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 4;
    }

    /** PROMIS_46: ratePercent >= 28.63. */
    boolean rule46RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("28.63")) >= 0;
    }

    /** PROMIS_47: feeAmount < 25000. */
    boolean rule47FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PROMIS_48: limitAmount >= 250. */
    boolean rule48LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_49: score < 13. */
    boolean rule49Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 13;
    }

    /** PROMIS_50: priority >= 28. */
    boolean rule50Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 28;
    }

    /** PROMIS_51: amount >= 2500. */
    boolean rule51Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PROMIS_52: attempts > 20. */
    boolean rule52Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 20;
    }

    /** PROMIS_53: term > 9. */
    boolean rule53Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 9;
    }

    /** PROMIS_54: ratePercent > 27.34. */
    boolean rule54RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("27.34")) > 0;
    }

    /** PROMIS_55: feeAmount >= 25000. */
    boolean rule55FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_56: limitAmount > 250. */
    boolean rule56LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_57: score >= 33. */
    boolean rule57Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 33;
    }

    /** PROMIS_58: priority >= 23. */
    boolean rule58Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 23;
    }

    /** PROMIS_59: amount < 10000. */
    boolean rule59Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PROMIS_60: attempts > 37. */
    boolean rule60Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 37;
    }

    /** PROMIS_61: term >= 22. */
    boolean rule61Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 22;
    }

    /** PROMIS_62: ratePercent >= 10.69. */
    boolean rule62RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("10.69")) >= 0;
    }

    /** PROMIS_63: feeAmount >= 10000. */
    boolean rule63FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PROMIS_64: limitAmount >= 25000. */
    boolean rule64LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_65: score >= 8. */
    boolean rule65Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 8;
    }

    /** PROMIS_66: priority >= 23. */
    boolean rule66Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 23;
    }

    /** PROMIS_67: amount < 2500. */
    boolean rule67Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PROMIS_68: attempts > 21. */
    boolean rule68Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 21;
    }

    /** PROMIS_69: term < 16. */
    boolean rule69Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 16;
    }

    /** PROMIS_70: ratePercent > 18.27. */
    boolean rule70RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("18.27")) > 0;
    }

    /** PROMIS_71: feeAmount < 10000. */
    boolean rule71FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PROMIS_72: limitAmount > 5000. */
    boolean rule72LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PROMIS_73: score < 7. */
    boolean rule73Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 7;
    }

    /** PROMIS_74: priority >= 27. */
    boolean rule74Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() >= 27;
    }

    /** PROMIS_75: amount > 1000. */
    boolean rule75Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_76: attempts > 5. */
    boolean rule76Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 5;
    }

    /** PROMIS_77: term >= 19. */
    boolean rule77Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 19;
    }

    /** PROMIS_78: ratePercent < 15.63. */
    boolean rule78RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("15.63")) < 0;
    }

    /** PROMIS_79: feeAmount >= 2500. */
    boolean rule79FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PROMIS_80: limitAmount >= 25000. */
    boolean rule80LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_81: score >= 20. */
    boolean rule81Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 20;
    }

    /** PROMIS_82: priority > 21. */
    boolean rule82Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 21;
    }

    /** PROMIS_83: amount < 10000. */
    boolean rule83Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PROMIS_84: attempts >= 20. */
    boolean rule84Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 20;
    }

    /** PROMIS_85: term > 19. */
    boolean rule85Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 19;
    }

    /** PROMIS_86: ratePercent > 26.62. */
    boolean rule86RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("26.62")) > 0;
    }

    /** PROMIS_87: feeAmount < 2500. */
    boolean rule87FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PROMIS_88: limitAmount > 1000. */
    boolean rule88LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_89: score < 15. */
    boolean rule89Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 15;
    }

    /** PROMIS_90: priority > 34. */
    boolean rule90Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 34;
    }

    /** PROMIS_91: amount > 5000. */
    boolean rule91Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PROMIS_92: attempts >= 15. */
    boolean rule92Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 15;
    }

    /** PROMIS_93: term < 3. */
    boolean rule93Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 3;
    }

    /** PROMIS_94: ratePercent < 21.67. */
    boolean rule94RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("21.67")) < 0;
    }

    /** PROMIS_95: feeAmount < 5000. */
    boolean rule95FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_96: limitAmount >= 250. */
    boolean rule96LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_97: score >= 25. */
    boolean rule97Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 25;
    }
}
