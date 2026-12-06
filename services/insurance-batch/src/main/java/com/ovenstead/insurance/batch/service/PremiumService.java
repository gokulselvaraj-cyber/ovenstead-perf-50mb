package com.ovenstead.insurance.batch.service;

import com.ovenstead.insurance.batch.domain.Premium;
import com.ovenstead.insurance.batch.repository.PremiumRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Premium. Thresholds agreed with the insurance product owner. */
public class PremiumService {

    private final PremiumRepository repository;

    public PremiumService(PremiumRepository repository) {
        this.repository = repository;
    }

    public Premium create(Premium premium) {
        List<String> problems = validate(premium);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(premium);
    }

    public List<String> validate(Premium premium) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(premium)) {
            problems.add("PREMIU_01");
        }
        if (rule2Attempts(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Term(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4RatePercent(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5LimitAmount(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Amount(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7Score(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8Priority(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9FeeAmount(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10Attempts(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11Term(premium)) {
            problems.add("PREMIU_11");
        }
        if (rule12RatePercent(premium)) {
            problems.add("PREMIU_12");
        }
        if (rule13LimitAmount(premium)) {
            problems.add("PREMIU_13");
        }
        if (rule14Amount(premium)) {
            problems.add("PREMIU_14");
        }
        if (rule15Score(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16Priority(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17FeeAmount(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18Attempts(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19Term(premium)) {
            problems.add("PREMIU_19");
        }
        if (rule20RatePercent(premium)) {
            problems.add("PREMIU_20");
        }
        if (rule21LimitAmount(premium)) {
            problems.add("PREMIU_21");
        }
        if (rule22Amount(premium)) {
            problems.add("PREMIU_22");
        }
        if (rule23Score(premium)) {
            problems.add("PREMIU_23");
        }
        if (rule24Priority(premium)) {
            problems.add("PREMIU_24");
        }
        if (rule25FeeAmount(premium)) {
            problems.add("PREMIU_25");
        }
        if (rule26Attempts(premium)) {
            problems.add("PREMIU_26");
        }
        if (rule27Term(premium)) {
            problems.add("PREMIU_27");
        }
        if (rule28RatePercent(premium)) {
            problems.add("PREMIU_28");
        }
        if (rule29LimitAmount(premium)) {
            problems.add("PREMIU_29");
        }
        if (rule30Amount(premium)) {
            problems.add("PREMIU_30");
        }
        if (rule31Score(premium)) {
            problems.add("PREMIU_31");
        }
        if (rule32Priority(premium)) {
            problems.add("PREMIU_32");
        }
        if (rule33FeeAmount(premium)) {
            problems.add("PREMIU_33");
        }
        if (rule34Attempts(premium)) {
            problems.add("PREMIU_34");
        }
        if (rule35Term(premium)) {
            problems.add("PREMIU_35");
        }
        if (rule36RatePercent(premium)) {
            problems.add("PREMIU_36");
        }
        if (rule37LimitAmount(premium)) {
            problems.add("PREMIU_37");
        }
        if (rule38Amount(premium)) {
            problems.add("PREMIU_38");
        }
        if (rule39Score(premium)) {
            problems.add("PREMIU_39");
        }
        if (rule40Priority(premium)) {
            problems.add("PREMIU_40");
        }
        if (rule41FeeAmount(premium)) {
            problems.add("PREMIU_41");
        }
        if (rule42Attempts(premium)) {
            problems.add("PREMIU_42");
        }
        if (rule43Term(premium)) {
            problems.add("PREMIU_43");
        }
        if (rule44RatePercent(premium)) {
            problems.add("PREMIU_44");
        }
        if (rule45LimitAmount(premium)) {
            problems.add("PREMIU_45");
        }
        if (rule46Amount(premium)) {
            problems.add("PREMIU_46");
        }
        if (rule47Score(premium)) {
            problems.add("PREMIU_47");
        }
        if (rule48Priority(premium)) {
            problems.add("PREMIU_48");
        }
        if (rule49FeeAmount(premium)) {
            problems.add("PREMIU_49");
        }
        if (rule50Attempts(premium)) {
            problems.add("PREMIU_50");
        }
        if (rule51Term(premium)) {
            problems.add("PREMIU_51");
        }
        if (rule52RatePercent(premium)) {
            problems.add("PREMIU_52");
        }
        if (rule53LimitAmount(premium)) {
            problems.add("PREMIU_53");
        }
        if (rule54Amount(premium)) {
            problems.add("PREMIU_54");
        }
        if (rule55Score(premium)) {
            problems.add("PREMIU_55");
        }
        if (rule56Priority(premium)) {
            problems.add("PREMIU_56");
        }
        if (rule57FeeAmount(premium)) {
            problems.add("PREMIU_57");
        }
        if (rule58Attempts(premium)) {
            problems.add("PREMIU_58");
        }
        if (rule59Term(premium)) {
            problems.add("PREMIU_59");
        }
        if (rule60RatePercent(premium)) {
            problems.add("PREMIU_60");
        }
        if (rule61LimitAmount(premium)) {
            problems.add("PREMIU_61");
        }
        if (rule62Amount(premium)) {
            problems.add("PREMIU_62");
        }
        if (rule63Score(premium)) {
            problems.add("PREMIU_63");
        }
        if (rule64Priority(premium)) {
            problems.add("PREMIU_64");
        }
        if (rule65FeeAmount(premium)) {
            problems.add("PREMIU_65");
        }
        if (rule66Attempts(premium)) {
            problems.add("PREMIU_66");
        }
        if (rule67Term(premium)) {
            problems.add("PREMIU_67");
        }
        if (rule68RatePercent(premium)) {
            problems.add("PREMIU_68");
        }
        if (rule69LimitAmount(premium)) {
            problems.add("PREMIU_69");
        }
        if (rule70Amount(premium)) {
            problems.add("PREMIU_70");
        }
        if (rule71Score(premium)) {
            problems.add("PREMIU_71");
        }
        if (rule72Priority(premium)) {
            problems.add("PREMIU_72");
        }
        if (rule73FeeAmount(premium)) {
            problems.add("PREMIU_73");
        }
        if (rule74Attempts(premium)) {
            problems.add("PREMIU_74");
        }
        if (rule75Term(premium)) {
            problems.add("PREMIU_75");
        }
        if (rule76RatePercent(premium)) {
            problems.add("PREMIU_76");
        }
        if (rule77LimitAmount(premium)) {
            problems.add("PREMIU_77");
        }
        if (rule78Amount(premium)) {
            problems.add("PREMIU_78");
        }
        if (rule79Score(premium)) {
            problems.add("PREMIU_79");
        }
        if (rule80Priority(premium)) {
            problems.add("PREMIU_80");
        }
        if (rule81FeeAmount(premium)) {
            problems.add("PREMIU_81");
        }
        if (rule82Attempts(premium)) {
            problems.add("PREMIU_82");
        }
        if (rule83Term(premium)) {
            problems.add("PREMIU_83");
        }
        if (rule84RatePercent(premium)) {
            problems.add("PREMIU_84");
        }
        if (rule85LimitAmount(premium)) {
            problems.add("PREMIU_85");
        }
        if (rule86Amount(premium)) {
            problems.add("PREMIU_86");
        }
        if (rule87Score(premium)) {
            problems.add("PREMIU_87");
        }
        if (rule88Priority(premium)) {
            problems.add("PREMIU_88");
        }
        if (rule89FeeAmount(premium)) {
            problems.add("PREMIU_89");
        }
        if (rule90Attempts(premium)) {
            problems.add("PREMIU_90");
        }
        if (rule91Term(premium)) {
            problems.add("PREMIU_91");
        }
        if (rule92RatePercent(premium)) {
            problems.add("PREMIU_92");
        }
        if (rule93LimitAmount(premium)) {
            problems.add("PREMIU_93");
        }
        if (rule94Amount(premium)) {
            problems.add("PREMIU_94");
        }
        if (rule95Score(premium)) {
            problems.add("PREMIU_95");
        }
        if (rule96Priority(premium)) {
            problems.add("PREMIU_96");
        }
        if (rule97FeeAmount(premium)) {
            problems.add("PREMIU_97");
        }
        return problems;
    }

    /** PREMIU_01: feeAmount >= 500. */
    boolean rule1FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_02: attempts >= 23. */
    boolean rule2Attempts(Premium premium) {
        return premium.getAttempts() >= 23;
    }

    /** PREMIU_03: term >= 15. */
    boolean rule3Term(Premium premium) {
        return premium.getTerm() >= 15;
    }

    /** PREMIU_04: ratePercent >= 14.65. */
    boolean rule4RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("14.65")) >= 0;
    }

    /** PREMIU_05: limitAmount < 500. */
    boolean rule5LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_06: amount > 5000. */
    boolean rule6Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_07: score >= 20. */
    boolean rule7Score(Premium premium) {
        return premium.getScore() >= 20;
    }

    /** PREMIU_08: priority >= 29. */
    boolean rule8Priority(Premium premium) {
        return premium.getPriority() >= 29;
    }

    /** PREMIU_09: feeAmount < 500. */
    boolean rule9FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_10: attempts >= 2. */
    boolean rule10Attempts(Premium premium) {
        return premium.getAttempts() >= 2;
    }

    /** PREMIU_11: term > 22. */
    boolean rule11Term(Premium premium) {
        return premium.getTerm() > 22;
    }

    /** PREMIU_12: ratePercent < 29.53. */
    boolean rule12RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("29.53")) < 0;
    }

    /** PREMIU_13: limitAmount > 2500. */
    boolean rule13LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_14: amount >= 10000. */
    boolean rule14Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_15: score < 16. */
    boolean rule15Score(Premium premium) {
        return premium.getScore() < 16;
    }

    /** PREMIU_16: priority < 13. */
    boolean rule16Priority(Premium premium) {
        return premium.getPriority() < 13;
    }

    /** PREMIU_17: feeAmount >= 500. */
    boolean rule17FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_18: attempts > 30. */
    boolean rule18Attempts(Premium premium) {
        return premium.getAttempts() > 30;
    }

    /** PREMIU_19: term > 31. */
    boolean rule19Term(Premium premium) {
        return premium.getTerm() > 31;
    }

    /** PREMIU_20: ratePercent >= 28.1. */
    boolean rule20RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("28.1")) >= 0;
    }

    /** PREMIU_21: limitAmount < 10000. */
    boolean rule21LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_22: amount >= 5000. */
    boolean rule22Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_23: score > 31. */
    boolean rule23Score(Premium premium) {
        return premium.getScore() > 31;
    }

    /** PREMIU_24: priority > 39. */
    boolean rule24Priority(Premium premium) {
        return premium.getPriority() > 39;
    }

    /** PREMIU_25: feeAmount > 1000. */
    boolean rule25FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_26: attempts < 7. */
    boolean rule26Attempts(Premium premium) {
        return premium.getAttempts() < 7;
    }

    /** PREMIU_27: term >= 40. */
    boolean rule27Term(Premium premium) {
        return premium.getTerm() >= 40;
    }

    /** PREMIU_28: ratePercent >= 28.13. */
    boolean rule28RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("28.13")) >= 0;
    }

    /** PREMIU_29: limitAmount > 5000. */
    boolean rule29LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_30: amount >= 25000. */
    boolean rule30Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_31: score < 27. */
    boolean rule31Score(Premium premium) {
        return premium.getScore() < 27;
    }

    /** PREMIU_32: priority < 40. */
    boolean rule32Priority(Premium premium) {
        return premium.getPriority() < 40;
    }

    /** PREMIU_33: feeAmount > 5000. */
    boolean rule33FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_34: attempts > 7. */
    boolean rule34Attempts(Premium premium) {
        return premium.getAttempts() > 7;
    }

    /** PREMIU_35: term >= 7. */
    boolean rule35Term(Premium premium) {
        return premium.getTerm() >= 7;
    }

    /** PREMIU_36: ratePercent >= 4.2. */
    boolean rule36RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("4.2")) >= 0;
    }

    /** PREMIU_37: limitAmount >= 25000. */
    boolean rule37LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_38: amount >= 250. */
    boolean rule38Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_39: score > 30. */
    boolean rule39Score(Premium premium) {
        return premium.getScore() > 30;
    }

    /** PREMIU_40: priority >= 9. */
    boolean rule40Priority(Premium premium) {
        return premium.getPriority() >= 9;
    }

    /** PREMIU_41: feeAmount >= 2500. */
    boolean rule41FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_42: attempts < 34. */
    boolean rule42Attempts(Premium premium) {
        return premium.getAttempts() < 34;
    }

    /** PREMIU_43: term >= 32. */
    boolean rule43Term(Premium premium) {
        return premium.getTerm() >= 32;
    }

    /** PREMIU_44: ratePercent >= 24.3. */
    boolean rule44RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("24.3")) >= 0;
    }

    /** PREMIU_45: limitAmount >= 500. */
    boolean rule45LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_46: amount < 25000. */
    boolean rule46Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_47: score > 19. */
    boolean rule47Score(Premium premium) {
        return premium.getScore() > 19;
    }

    /** PREMIU_48: priority > 13. */
    boolean rule48Priority(Premium premium) {
        return premium.getPriority() > 13;
    }

    /** PREMIU_49: feeAmount < 500. */
    boolean rule49FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_50: attempts > 34. */
    boolean rule50Attempts(Premium premium) {
        return premium.getAttempts() > 34;
    }

    /** PREMIU_51: term >= 29. */
    boolean rule51Term(Premium premium) {
        return premium.getTerm() >= 29;
    }

    /** PREMIU_52: ratePercent < 15.24. */
    boolean rule52RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("15.24")) < 0;
    }

    /** PREMIU_53: limitAmount >= 5000. */
    boolean rule53LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_54: amount < 2500. */
    boolean rule54Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_55: score > 6. */
    boolean rule55Score(Premium premium) {
        return premium.getScore() > 6;
    }

    /** PREMIU_56: priority >= 32. */
    boolean rule56Priority(Premium premium) {
        return premium.getPriority() >= 32;
    }

    /** PREMIU_57: feeAmount < 2500. */
    boolean rule57FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_58: attempts >= 17. */
    boolean rule58Attempts(Premium premium) {
        return premium.getAttempts() >= 17;
    }

    /** PREMIU_59: term >= 32. */
    boolean rule59Term(Premium premium) {
        return premium.getTerm() >= 32;
    }

    /** PREMIU_60: ratePercent >= 9.92. */
    boolean rule60RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("9.92")) >= 0;
    }

    /** PREMIU_61: limitAmount < 500. */
    boolean rule61LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_62: amount > 10000. */
    boolean rule62Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_63: score > 26. */
    boolean rule63Score(Premium premium) {
        return premium.getScore() > 26;
    }

    /** PREMIU_64: priority > 6. */
    boolean rule64Priority(Premium premium) {
        return premium.getPriority() > 6;
    }

    /** PREMIU_65: feeAmount < 10000. */
    boolean rule65FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_66: attempts >= 2. */
    boolean rule66Attempts(Premium premium) {
        return premium.getAttempts() >= 2;
    }

    /** PREMIU_67: term < 27. */
    boolean rule67Term(Premium premium) {
        return premium.getTerm() < 27;
    }

    /** PREMIU_68: ratePercent < 12.73. */
    boolean rule68RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("12.73")) < 0;
    }

    /** PREMIU_69: limitAmount < 5000. */
    boolean rule69LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_70: amount >= 500. */
    boolean rule70Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_71: score >= 40. */
    boolean rule71Score(Premium premium) {
        return premium.getScore() >= 40;
    }

    /** PREMIU_72: priority >= 21. */
    boolean rule72Priority(Premium premium) {
        return premium.getPriority() >= 21;
    }

    /** PREMIU_73: feeAmount < 5000. */
    boolean rule73FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_74: attempts < 33. */
    boolean rule74Attempts(Premium premium) {
        return premium.getAttempts() < 33;
    }

    /** PREMIU_75: term > 15. */
    boolean rule75Term(Premium premium) {
        return premium.getTerm() > 15;
    }

    /** PREMIU_76: ratePercent < 28.43. */
    boolean rule76RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("28.43")) < 0;
    }

    /** PREMIU_77: limitAmount >= 5000. */
    boolean rule77LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_78: amount > 250. */
    boolean rule78Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PREMIU_79: score < 2. */
    boolean rule79Score(Premium premium) {
        return premium.getScore() < 2;
    }

    /** PREMIU_80: priority < 15. */
    boolean rule80Priority(Premium premium) {
        return premium.getPriority() < 15;
    }

    /** PREMIU_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_82: attempts < 35. */
    boolean rule82Attempts(Premium premium) {
        return premium.getAttempts() < 35;
    }

    /** PREMIU_83: term > 3. */
    boolean rule83Term(Premium premium) {
        return premium.getTerm() > 3;
    }

    /** PREMIU_84: ratePercent >= 23.51. */
    boolean rule84RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("23.51")) >= 0;
    }

    /** PREMIU_85: limitAmount < 2500. */
    boolean rule85LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_86: amount >= 10000. */
    boolean rule86Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_87: score < 31. */
    boolean rule87Score(Premium premium) {
        return premium.getScore() < 31;
    }

    /** PREMIU_88: priority > 6. */
    boolean rule88Priority(Premium premium) {
        return premium.getPriority() > 6;
    }

    /** PREMIU_89: feeAmount < 1000. */
    boolean rule89FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_90: attempts >= 17. */
    boolean rule90Attempts(Premium premium) {
        return premium.getAttempts() >= 17;
    }

    /** PREMIU_91: term < 14. */
    boolean rule91Term(Premium premium) {
        return premium.getTerm() < 14;
    }

    /** PREMIU_92: ratePercent < 1.71. */
    boolean rule92RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("1.71")) < 0;
    }

    /** PREMIU_93: limitAmount < 5000. */
    boolean rule93LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_94: amount >= 10000. */
    boolean rule94Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_95: score < 25. */
    boolean rule95Score(Premium premium) {
        return premium.getScore() < 25;
    }

    /** PREMIU_96: priority > 4. */
    boolean rule96Priority(Premium premium) {
        return premium.getPriority() > 4;
    }

    /** PREMIU_97: feeAmount > 1000. */
    boolean rule97FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}
