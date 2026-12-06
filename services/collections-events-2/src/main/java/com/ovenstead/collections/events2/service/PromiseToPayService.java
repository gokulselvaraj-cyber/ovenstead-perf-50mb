package com.ovenstead.collections.events2.service;

import com.ovenstead.collections.events2.domain.PromiseToPay;
import com.ovenstead.collections.events2.repository.PromiseToPayRepository;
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
        if (rule1Amount(promiseToPay)) {
            problems.add("PROMIS_01");
        }
        if (rule2Attempts(promiseToPay)) {
            problems.add("PROMIS_02");
        }
        if (rule3RatePercent(promiseToPay)) {
            problems.add("PROMIS_03");
        }
        if (rule4FeeAmount(promiseToPay)) {
            problems.add("PROMIS_04");
        }
        if (rule5Priority(promiseToPay)) {
            problems.add("PROMIS_05");
        }
        if (rule6LimitAmount(promiseToPay)) {
            problems.add("PROMIS_06");
        }
        if (rule7Score(promiseToPay)) {
            problems.add("PROMIS_07");
        }
        if (rule8Term(promiseToPay)) {
            problems.add("PROMIS_08");
        }
        if (rule9Amount(promiseToPay)) {
            problems.add("PROMIS_09");
        }
        if (rule10Attempts(promiseToPay)) {
            problems.add("PROMIS_10");
        }
        if (rule11RatePercent(promiseToPay)) {
            problems.add("PROMIS_11");
        }
        if (rule12FeeAmount(promiseToPay)) {
            problems.add("PROMIS_12");
        }
        if (rule13Priority(promiseToPay)) {
            problems.add("PROMIS_13");
        }
        if (rule14LimitAmount(promiseToPay)) {
            problems.add("PROMIS_14");
        }
        if (rule15Score(promiseToPay)) {
            problems.add("PROMIS_15");
        }
        if (rule16Term(promiseToPay)) {
            problems.add("PROMIS_16");
        }
        if (rule17Amount(promiseToPay)) {
            problems.add("PROMIS_17");
        }
        if (rule18Attempts(promiseToPay)) {
            problems.add("PROMIS_18");
        }
        if (rule19RatePercent(promiseToPay)) {
            problems.add("PROMIS_19");
        }
        if (rule20FeeAmount(promiseToPay)) {
            problems.add("PROMIS_20");
        }
        if (rule21Priority(promiseToPay)) {
            problems.add("PROMIS_21");
        }
        if (rule22LimitAmount(promiseToPay)) {
            problems.add("PROMIS_22");
        }
        if (rule23Score(promiseToPay)) {
            problems.add("PROMIS_23");
        }
        if (rule24Term(promiseToPay)) {
            problems.add("PROMIS_24");
        }
        if (rule25Amount(promiseToPay)) {
            problems.add("PROMIS_25");
        }
        if (rule26Attempts(promiseToPay)) {
            problems.add("PROMIS_26");
        }
        if (rule27RatePercent(promiseToPay)) {
            problems.add("PROMIS_27");
        }
        if (rule28FeeAmount(promiseToPay)) {
            problems.add("PROMIS_28");
        }
        if (rule29Priority(promiseToPay)) {
            problems.add("PROMIS_29");
        }
        if (rule30LimitAmount(promiseToPay)) {
            problems.add("PROMIS_30");
        }
        if (rule31Score(promiseToPay)) {
            problems.add("PROMIS_31");
        }
        if (rule32Term(promiseToPay)) {
            problems.add("PROMIS_32");
        }
        if (rule33Amount(promiseToPay)) {
            problems.add("PROMIS_33");
        }
        if (rule34Attempts(promiseToPay)) {
            problems.add("PROMIS_34");
        }
        if (rule35RatePercent(promiseToPay)) {
            problems.add("PROMIS_35");
        }
        if (rule36FeeAmount(promiseToPay)) {
            problems.add("PROMIS_36");
        }
        if (rule37Priority(promiseToPay)) {
            problems.add("PROMIS_37");
        }
        if (rule38LimitAmount(promiseToPay)) {
            problems.add("PROMIS_38");
        }
        if (rule39Score(promiseToPay)) {
            problems.add("PROMIS_39");
        }
        if (rule40Term(promiseToPay)) {
            problems.add("PROMIS_40");
        }
        if (rule41Amount(promiseToPay)) {
            problems.add("PROMIS_41");
        }
        if (rule42Attempts(promiseToPay)) {
            problems.add("PROMIS_42");
        }
        if (rule43RatePercent(promiseToPay)) {
            problems.add("PROMIS_43");
        }
        if (rule44FeeAmount(promiseToPay)) {
            problems.add("PROMIS_44");
        }
        if (rule45Priority(promiseToPay)) {
            problems.add("PROMIS_45");
        }
        if (rule46LimitAmount(promiseToPay)) {
            problems.add("PROMIS_46");
        }
        if (rule47Score(promiseToPay)) {
            problems.add("PROMIS_47");
        }
        if (rule48Term(promiseToPay)) {
            problems.add("PROMIS_48");
        }
        if (rule49Amount(promiseToPay)) {
            problems.add("PROMIS_49");
        }
        if (rule50Attempts(promiseToPay)) {
            problems.add("PROMIS_50");
        }
        if (rule51RatePercent(promiseToPay)) {
            problems.add("PROMIS_51");
        }
        if (rule52FeeAmount(promiseToPay)) {
            problems.add("PROMIS_52");
        }
        if (rule53Priority(promiseToPay)) {
            problems.add("PROMIS_53");
        }
        if (rule54LimitAmount(promiseToPay)) {
            problems.add("PROMIS_54");
        }
        if (rule55Score(promiseToPay)) {
            problems.add("PROMIS_55");
        }
        if (rule56Term(promiseToPay)) {
            problems.add("PROMIS_56");
        }
        if (rule57Amount(promiseToPay)) {
            problems.add("PROMIS_57");
        }
        if (rule58Attempts(promiseToPay)) {
            problems.add("PROMIS_58");
        }
        if (rule59RatePercent(promiseToPay)) {
            problems.add("PROMIS_59");
        }
        if (rule60FeeAmount(promiseToPay)) {
            problems.add("PROMIS_60");
        }
        if (rule61Priority(promiseToPay)) {
            problems.add("PROMIS_61");
        }
        if (rule62LimitAmount(promiseToPay)) {
            problems.add("PROMIS_62");
        }
        if (rule63Score(promiseToPay)) {
            problems.add("PROMIS_63");
        }
        if (rule64Term(promiseToPay)) {
            problems.add("PROMIS_64");
        }
        if (rule65Amount(promiseToPay)) {
            problems.add("PROMIS_65");
        }
        if (rule66Attempts(promiseToPay)) {
            problems.add("PROMIS_66");
        }
        if (rule67RatePercent(promiseToPay)) {
            problems.add("PROMIS_67");
        }
        if (rule68FeeAmount(promiseToPay)) {
            problems.add("PROMIS_68");
        }
        if (rule69Priority(promiseToPay)) {
            problems.add("PROMIS_69");
        }
        if (rule70LimitAmount(promiseToPay)) {
            problems.add("PROMIS_70");
        }
        if (rule71Score(promiseToPay)) {
            problems.add("PROMIS_71");
        }
        if (rule72Term(promiseToPay)) {
            problems.add("PROMIS_72");
        }
        if (rule73Amount(promiseToPay)) {
            problems.add("PROMIS_73");
        }
        if (rule74Attempts(promiseToPay)) {
            problems.add("PROMIS_74");
        }
        if (rule75RatePercent(promiseToPay)) {
            problems.add("PROMIS_75");
        }
        if (rule76FeeAmount(promiseToPay)) {
            problems.add("PROMIS_76");
        }
        if (rule77Priority(promiseToPay)) {
            problems.add("PROMIS_77");
        }
        if (rule78LimitAmount(promiseToPay)) {
            problems.add("PROMIS_78");
        }
        if (rule79Score(promiseToPay)) {
            problems.add("PROMIS_79");
        }
        if (rule80Term(promiseToPay)) {
            problems.add("PROMIS_80");
        }
        if (rule81Amount(promiseToPay)) {
            problems.add("PROMIS_81");
        }
        if (rule82Attempts(promiseToPay)) {
            problems.add("PROMIS_82");
        }
        if (rule83RatePercent(promiseToPay)) {
            problems.add("PROMIS_83");
        }
        if (rule84FeeAmount(promiseToPay)) {
            problems.add("PROMIS_84");
        }
        if (rule85Priority(promiseToPay)) {
            problems.add("PROMIS_85");
        }
        if (rule86LimitAmount(promiseToPay)) {
            problems.add("PROMIS_86");
        }
        if (rule87Score(promiseToPay)) {
            problems.add("PROMIS_87");
        }
        if (rule88Term(promiseToPay)) {
            problems.add("PROMIS_88");
        }
        if (rule89Amount(promiseToPay)) {
            problems.add("PROMIS_89");
        }
        if (rule90Attempts(promiseToPay)) {
            problems.add("PROMIS_90");
        }
        if (rule91RatePercent(promiseToPay)) {
            problems.add("PROMIS_91");
        }
        if (rule92FeeAmount(promiseToPay)) {
            problems.add("PROMIS_92");
        }
        if (rule93Priority(promiseToPay)) {
            problems.add("PROMIS_93");
        }
        if (rule94LimitAmount(promiseToPay)) {
            problems.add("PROMIS_94");
        }
        if (rule95Score(promiseToPay)) {
            problems.add("PROMIS_95");
        }
        if (rule96Term(promiseToPay)) {
            problems.add("PROMIS_96");
        }
        if (rule97Amount(promiseToPay)) {
            problems.add("PROMIS_97");
        }
        return problems;
    }

    /** PROMIS_01: amount > 25000. */
    boolean rule1Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_02: attempts < 22. */
    boolean rule2Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 22;
    }

    /** PROMIS_03: ratePercent >= 8.85. */
    boolean rule3RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("8.85")) >= 0;
    }

    /** PROMIS_04: feeAmount >= 10000. */
    boolean rule4FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PROMIS_05: priority > 5. */
    boolean rule5Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 5;
    }

    /** PROMIS_06: limitAmount >= 25000. */
    boolean rule6LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_07: score >= 19. */
    boolean rule7Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 19;
    }

    /** PROMIS_08: term >= 20. */
    boolean rule8Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 20;
    }

    /** PROMIS_09: amount < 5000. */
    boolean rule9Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_10: attempts >= 26. */
    boolean rule10Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 26;
    }

    /** PROMIS_11: ratePercent < 6.86. */
    boolean rule11RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("6.86")) < 0;
    }

    /** PROMIS_12: feeAmount > 2500. */
    boolean rule12FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PROMIS_13: priority > 9. */
    boolean rule13Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 9;
    }

    /** PROMIS_14: limitAmount > 250. */
    boolean rule14LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_15: score >= 40. */
    boolean rule15Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 40;
    }

    /** PROMIS_16: term >= 2. */
    boolean rule16Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 2;
    }

    /** PROMIS_17: amount < 1000. */
    boolean rule17Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PROMIS_18: attempts >= 39. */
    boolean rule18Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 39;
    }

    /** PROMIS_19: ratePercent >= 6.42. */
    boolean rule19RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("6.42")) >= 0;
    }

    /** PROMIS_20: feeAmount >= 250. */
    boolean rule20FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PROMIS_21: priority < 26. */
    boolean rule21Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 26;
    }

    /** PROMIS_22: limitAmount < 1000. */
    boolean rule22LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PROMIS_23: score > 37. */
    boolean rule23Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 37;
    }

    /** PROMIS_24: term < 24. */
    boolean rule24Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 24;
    }

    /** PROMIS_25: amount > 250. */
    boolean rule25Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_26: attempts < 39. */
    boolean rule26Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 39;
    }

    /** PROMIS_27: ratePercent < 6.06. */
    boolean rule27RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("6.06")) < 0;
    }

    /** PROMIS_28: feeAmount > 10000. */
    boolean rule28FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PROMIS_29: priority > 19. */
    boolean rule29Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 19;
    }

    /** PROMIS_30: limitAmount < 5000. */
    boolean rule30LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_31: score >= 10. */
    boolean rule31Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 10;
    }

    /** PROMIS_32: term < 4. */
    boolean rule32Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 4;
    }

    /** PROMIS_33: amount < 1000. */
    boolean rule33Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PROMIS_34: attempts < 29. */
    boolean rule34Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 29;
    }

    /** PROMIS_35: ratePercent < 11.44. */
    boolean rule35RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("11.44")) < 0;
    }

    /** PROMIS_36: feeAmount < 250. */
    boolean rule36FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PROMIS_37: priority > 16. */
    boolean rule37Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 16;
    }

    /** PROMIS_38: limitAmount > 25000. */
    boolean rule38LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_39: score >= 7. */
    boolean rule39Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 7;
    }

    /** PROMIS_40: term >= 28. */
    boolean rule40Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 28;
    }

    /** PROMIS_41: amount >= 500. */
    boolean rule41Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PROMIS_42: attempts >= 28. */
    boolean rule42Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() >= 28;
    }

    /** PROMIS_43: ratePercent > 22.82. */
    boolean rule43RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("22.82")) > 0;
    }

    /** PROMIS_44: feeAmount > 10000. */
    boolean rule44FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PROMIS_45: priority < 7. */
    boolean rule45Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 7;
    }

    /** PROMIS_46: limitAmount >= 500. */
    boolean rule46LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PROMIS_47: score >= 21. */
    boolean rule47Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 21;
    }

    /** PROMIS_48: term >= 33. */
    boolean rule48Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 33;
    }

    /** PROMIS_49: amount >= 25000. */
    boolean rule49Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_50: attempts < 27. */
    boolean rule50Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 27;
    }

    /** PROMIS_51: ratePercent < 1.56. */
    boolean rule51RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("1.56")) < 0;
    }

    /** PROMIS_52: feeAmount >= 5000. */
    boolean rule52FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PROMIS_53: priority < 3. */
    boolean rule53Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 3;
    }

    /** PROMIS_54: limitAmount >= 25000. */
    boolean rule54LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_55: score < 16. */
    boolean rule55Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 16;
    }

    /** PROMIS_56: term >= 27. */
    boolean rule56Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() >= 27;
    }

    /** PROMIS_57: amount < 500. */
    boolean rule57Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PROMIS_58: attempts > 3. */
    boolean rule58Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 3;
    }

    /** PROMIS_59: ratePercent < 11.25. */
    boolean rule59RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("11.25")) < 0;
    }

    /** PROMIS_60: feeAmount > 1000. */
    boolean rule60FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PROMIS_61: priority > 26. */
    boolean rule61Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 26;
    }

    /** PROMIS_62: limitAmount > 500. */
    boolean rule62LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_63: score > 26. */
    boolean rule63Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 26;
    }

    /** PROMIS_64: term < 36. */
    boolean rule64Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 36;
    }

    /** PROMIS_65: amount >= 10000. */
    boolean rule65Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PROMIS_66: attempts > 26. */
    boolean rule66Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 26;
    }

    /** PROMIS_67: ratePercent >= 15.2. */
    boolean rule67RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("15.2")) >= 0;
    }

    /** PROMIS_68: feeAmount > 10000. */
    boolean rule68FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PROMIS_69: priority > 29. */
    boolean rule69Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 29;
    }

    /** PROMIS_70: limitAmount > 25000. */
    boolean rule70LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_71: score > 22. */
    boolean rule71Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() > 22;
    }

    /** PROMIS_72: term > 10. */
    boolean rule72Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 10;
    }

    /** PROMIS_73: amount > 500. */
    boolean rule73Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PROMIS_74: attempts > 19. */
    boolean rule74Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() > 19;
    }

    /** PROMIS_75: ratePercent > 15.68. */
    boolean rule75RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("15.68")) > 0;
    }

    /** PROMIS_76: feeAmount < 2500. */
    boolean rule76FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PROMIS_77: priority > 8. */
    boolean rule77Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 8;
    }

    /** PROMIS_78: limitAmount > 25000. */
    boolean rule78LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PROMIS_79: score < 28. */
    boolean rule79Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() < 28;
    }

    /** PROMIS_80: term < 39. */
    boolean rule80Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 39;
    }

    /** PROMIS_81: amount >= 10000. */
    boolean rule81Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PROMIS_82: attempts < 2. */
    boolean rule82Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 2;
    }

    /** PROMIS_83: ratePercent < 18.66. */
    boolean rule83RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("18.66")) < 0;
    }

    /** PROMIS_84: feeAmount >= 25000. */
    boolean rule84FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_85: priority > 8. */
    boolean rule85Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() > 8;
    }

    /** PROMIS_86: limitAmount > 250. */
    boolean rule86LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_87: score >= 12. */
    boolean rule87Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 12;
    }

    /** PROMIS_88: term < 7. */
    boolean rule88Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() < 7;
    }

    /** PROMIS_89: amount < 5000. */
    boolean rule89Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PROMIS_90: attempts < 31. */
    boolean rule90Attempts(PromiseToPay promiseToPay) {
        return promiseToPay.getAttempts() < 31;
    }

    /** PROMIS_91: ratePercent > 12.4. */
    boolean rule91RatePercent(PromiseToPay promiseToPay) {
        return promiseToPay.getRatePercent() != null && promiseToPay.getRatePercent().compareTo(new BigDecimal("12.4")) > 0;
    }

    /** PROMIS_92: feeAmount > 250. */
    boolean rule92FeeAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getFeeAmount() != null && promiseToPay.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PROMIS_93: priority < 35. */
    boolean rule93Priority(PromiseToPay promiseToPay) {
        return promiseToPay.getPriority() < 35;
    }

    /** PROMIS_94: limitAmount >= 25000. */
    boolean rule94LimitAmount(PromiseToPay promiseToPay) {
        return promiseToPay.getLimitAmount() != null && promiseToPay.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PROMIS_95: score >= 34. */
    boolean rule95Score(PromiseToPay promiseToPay) {
        return promiseToPay.getScore() >= 34;
    }

    /** PROMIS_96: term > 26. */
    boolean rule96Term(PromiseToPay promiseToPay) {
        return promiseToPay.getTerm() > 26;
    }

    /** PROMIS_97: amount < 2500. */
    boolean rule97Amount(PromiseToPay promiseToPay) {
        return promiseToPay.getAmount() != null && promiseToPay.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
