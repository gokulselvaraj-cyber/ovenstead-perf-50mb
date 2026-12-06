package com.ovenstead.insurance.store.service;

import com.ovenstead.insurance.store.domain.Premium;
import com.ovenstead.insurance.store.repository.PremiumRepository;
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
        if (rule1Score(premium)) {
            problems.add("PREMIU_01");
        }
        if (rule2Attempts(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Priority(premium)) {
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
        if (rule7Term(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8FeeAmount(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9Score(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10Attempts(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11Priority(premium)) {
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
        if (rule15Term(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16FeeAmount(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17Score(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18Attempts(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19Priority(premium)) {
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
        if (rule23Term(premium)) {
            problems.add("PREMIU_23");
        }
        if (rule24FeeAmount(premium)) {
            problems.add("PREMIU_24");
        }
        if (rule25Score(premium)) {
            problems.add("PREMIU_25");
        }
        if (rule26Attempts(premium)) {
            problems.add("PREMIU_26");
        }
        if (rule27Priority(premium)) {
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
        if (rule31Term(premium)) {
            problems.add("PREMIU_31");
        }
        if (rule32FeeAmount(premium)) {
            problems.add("PREMIU_32");
        }
        if (rule33Score(premium)) {
            problems.add("PREMIU_33");
        }
        if (rule34Attempts(premium)) {
            problems.add("PREMIU_34");
        }
        if (rule35Priority(premium)) {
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
        if (rule39Term(premium)) {
            problems.add("PREMIU_39");
        }
        if (rule40FeeAmount(premium)) {
            problems.add("PREMIU_40");
        }
        if (rule41Score(premium)) {
            problems.add("PREMIU_41");
        }
        if (rule42Attempts(premium)) {
            problems.add("PREMIU_42");
        }
        if (rule43Priority(premium)) {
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
        if (rule47Term(premium)) {
            problems.add("PREMIU_47");
        }
        if (rule48FeeAmount(premium)) {
            problems.add("PREMIU_48");
        }
        if (rule49Score(premium)) {
            problems.add("PREMIU_49");
        }
        if (rule50Attempts(premium)) {
            problems.add("PREMIU_50");
        }
        if (rule51Priority(premium)) {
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
        if (rule55Term(premium)) {
            problems.add("PREMIU_55");
        }
        if (rule56FeeAmount(premium)) {
            problems.add("PREMIU_56");
        }
        if (rule57Score(premium)) {
            problems.add("PREMIU_57");
        }
        if (rule58Attempts(premium)) {
            problems.add("PREMIU_58");
        }
        if (rule59Priority(premium)) {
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
        if (rule63Term(premium)) {
            problems.add("PREMIU_63");
        }
        if (rule64FeeAmount(premium)) {
            problems.add("PREMIU_64");
        }
        if (rule65Score(premium)) {
            problems.add("PREMIU_65");
        }
        if (rule66Attempts(premium)) {
            problems.add("PREMIU_66");
        }
        if (rule67Priority(premium)) {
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
        if (rule71Term(premium)) {
            problems.add("PREMIU_71");
        }
        if (rule72FeeAmount(premium)) {
            problems.add("PREMIU_72");
        }
        if (rule73Score(premium)) {
            problems.add("PREMIU_73");
        }
        if (rule74Attempts(premium)) {
            problems.add("PREMIU_74");
        }
        if (rule75Priority(premium)) {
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
        if (rule79Term(premium)) {
            problems.add("PREMIU_79");
        }
        if (rule80FeeAmount(premium)) {
            problems.add("PREMIU_80");
        }
        if (rule81Score(premium)) {
            problems.add("PREMIU_81");
        }
        if (rule82Attempts(premium)) {
            problems.add("PREMIU_82");
        }
        if (rule83Priority(premium)) {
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
        if (rule87Term(premium)) {
            problems.add("PREMIU_87");
        }
        if (rule88FeeAmount(premium)) {
            problems.add("PREMIU_88");
        }
        if (rule89Score(premium)) {
            problems.add("PREMIU_89");
        }
        if (rule90Attempts(premium)) {
            problems.add("PREMIU_90");
        }
        if (rule91Priority(premium)) {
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
        if (rule95Term(premium)) {
            problems.add("PREMIU_95");
        }
        if (rule96FeeAmount(premium)) {
            problems.add("PREMIU_96");
        }
        if (rule97Score(premium)) {
            problems.add("PREMIU_97");
        }
        if (rule98Attempts(premium)) {
            problems.add("PREMIU_98");
        }
        return problems;
    }

    /** PREMIU_01: score > 15. */
    boolean rule1Score(Premium premium) {
        return premium.getScore() > 15;
    }

    /** PREMIU_02: attempts > 24. */
    boolean rule2Attempts(Premium premium) {
        return premium.getAttempts() > 24;
    }

    /** PREMIU_03: priority >= 38. */
    boolean rule3Priority(Premium premium) {
        return premium.getPriority() >= 38;
    }

    /** PREMIU_04: ratePercent >= 15.87. */
    boolean rule4RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("15.87")) >= 0;
    }

    /** PREMIU_05: limitAmount >= 1000. */
    boolean rule5LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_06: amount >= 1000. */
    boolean rule6Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_07: term >= 2. */
    boolean rule7Term(Premium premium) {
        return premium.getTerm() >= 2;
    }

    /** PREMIU_08: feeAmount < 5000. */
    boolean rule8FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_09: score >= 8. */
    boolean rule9Score(Premium premium) {
        return premium.getScore() >= 8;
    }

    /** PREMIU_10: attempts > 25. */
    boolean rule10Attempts(Premium premium) {
        return premium.getAttempts() > 25;
    }

    /** PREMIU_11: priority > 8. */
    boolean rule11Priority(Premium premium) {
        return premium.getPriority() > 8;
    }

    /** PREMIU_12: ratePercent < 26.13. */
    boolean rule12RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("26.13")) < 0;
    }

    /** PREMIU_13: limitAmount > 1000. */
    boolean rule13LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_14: amount > 500. */
    boolean rule14Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_15: term < 37. */
    boolean rule15Term(Premium premium) {
        return premium.getTerm() < 37;
    }

    /** PREMIU_16: feeAmount < 10000. */
    boolean rule16FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_17: score > 7. */
    boolean rule17Score(Premium premium) {
        return premium.getScore() > 7;
    }

    /** PREMIU_18: attempts < 6. */
    boolean rule18Attempts(Premium premium) {
        return premium.getAttempts() < 6;
    }

    /** PREMIU_19: priority > 24. */
    boolean rule19Priority(Premium premium) {
        return premium.getPriority() > 24;
    }

    /** PREMIU_20: ratePercent > 5.34. */
    boolean rule20RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("5.34")) > 0;
    }

    /** PREMIU_21: limitAmount < 250. */
    boolean rule21LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_22: amount >= 250. */
    boolean rule22Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_23: term < 4. */
    boolean rule23Term(Premium premium) {
        return premium.getTerm() < 4;
    }

    /** PREMIU_24: feeAmount < 250. */
    boolean rule24FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_25: score > 20. */
    boolean rule25Score(Premium premium) {
        return premium.getScore() > 20;
    }

    /** PREMIU_26: attempts >= 7. */
    boolean rule26Attempts(Premium premium) {
        return premium.getAttempts() >= 7;
    }

    /** PREMIU_27: priority > 25. */
    boolean rule27Priority(Premium premium) {
        return premium.getPriority() > 25;
    }

    /** PREMIU_28: ratePercent > 24.43. */
    boolean rule28RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("24.43")) > 0;
    }

    /** PREMIU_29: limitAmount < 1000. */
    boolean rule29LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_30: amount >= 10000. */
    boolean rule30Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_31: term > 31. */
    boolean rule31Term(Premium premium) {
        return premium.getTerm() > 31;
    }

    /** PREMIU_32: feeAmount >= 5000. */
    boolean rule32FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_33: score < 34. */
    boolean rule33Score(Premium premium) {
        return premium.getScore() < 34;
    }

    /** PREMIU_34: attempts > 8. */
    boolean rule34Attempts(Premium premium) {
        return premium.getAttempts() > 8;
    }

    /** PREMIU_35: priority < 3. */
    boolean rule35Priority(Premium premium) {
        return premium.getPriority() < 3;
    }

    /** PREMIU_36: ratePercent >= 26.92. */
    boolean rule36RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("26.92")) >= 0;
    }

    /** PREMIU_37: limitAmount > 25000. */
    boolean rule37LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_38: amount < 10000. */
    boolean rule38Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_39: term > 3. */
    boolean rule39Term(Premium premium) {
        return premium.getTerm() > 3;
    }

    /** PREMIU_40: feeAmount < 1000. */
    boolean rule40FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_41: score < 26. */
    boolean rule41Score(Premium premium) {
        return premium.getScore() < 26;
    }

    /** PREMIU_42: attempts < 7. */
    boolean rule42Attempts(Premium premium) {
        return premium.getAttempts() < 7;
    }

    /** PREMIU_43: priority < 33. */
    boolean rule43Priority(Premium premium) {
        return premium.getPriority() < 33;
    }

    /** PREMIU_44: ratePercent > 8.2. */
    boolean rule44RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("8.2")) > 0;
    }

    /** PREMIU_45: limitAmount >= 500. */
    boolean rule45LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_46: amount >= 10000. */
    boolean rule46Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_47: term > 17. */
    boolean rule47Term(Premium premium) {
        return premium.getTerm() > 17;
    }

    /** PREMIU_48: feeAmount > 250. */
    boolean rule48FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PREMIU_49: score > 21. */
    boolean rule49Score(Premium premium) {
        return premium.getScore() > 21;
    }

    /** PREMIU_50: attempts > 25. */
    boolean rule50Attempts(Premium premium) {
        return premium.getAttempts() > 25;
    }

    /** PREMIU_51: priority >= 20. */
    boolean rule51Priority(Premium premium) {
        return premium.getPriority() >= 20;
    }

    /** PREMIU_52: ratePercent >= 8.89. */
    boolean rule52RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("8.89")) >= 0;
    }

    /** PREMIU_53: limitAmount >= 10000. */
    boolean rule53LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_54: amount >= 500. */
    boolean rule54Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_55: term > 27. */
    boolean rule55Term(Premium premium) {
        return premium.getTerm() > 27;
    }

    /** PREMIU_56: feeAmount >= 2500. */
    boolean rule56FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_57: score < 33. */
    boolean rule57Score(Premium premium) {
        return premium.getScore() < 33;
    }

    /** PREMIU_58: attempts >= 12. */
    boolean rule58Attempts(Premium premium) {
        return premium.getAttempts() >= 12;
    }

    /** PREMIU_59: priority >= 10. */
    boolean rule59Priority(Premium premium) {
        return premium.getPriority() >= 10;
    }

    /** PREMIU_60: ratePercent < 11.86. */
    boolean rule60RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("11.86")) < 0;
    }

    /** PREMIU_61: limitAmount < 10000. */
    boolean rule61LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_62: amount < 25000. */
    boolean rule62Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_63: term > 29. */
    boolean rule63Term(Premium premium) {
        return premium.getTerm() > 29;
    }

    /** PREMIU_64: feeAmount < 10000. */
    boolean rule64FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_65: score >= 26. */
    boolean rule65Score(Premium premium) {
        return premium.getScore() >= 26;
    }

    /** PREMIU_66: attempts > 30. */
    boolean rule66Attempts(Premium premium) {
        return premium.getAttempts() > 30;
    }

    /** PREMIU_67: priority >= 10. */
    boolean rule67Priority(Premium premium) {
        return premium.getPriority() >= 10;
    }

    /** PREMIU_68: ratePercent < 29.2. */
    boolean rule68RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("29.2")) < 0;
    }

    /** PREMIU_69: limitAmount >= 2500. */
    boolean rule69LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_70: amount < 2500. */
    boolean rule70Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_71: term >= 33. */
    boolean rule71Term(Premium premium) {
        return premium.getTerm() >= 33;
    }

    /** PREMIU_72: feeAmount >= 5000. */
    boolean rule72FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_73: score >= 2. */
    boolean rule73Score(Premium premium) {
        return premium.getScore() >= 2;
    }

    /** PREMIU_74: attempts >= 36. */
    boolean rule74Attempts(Premium premium) {
        return premium.getAttempts() >= 36;
    }

    /** PREMIU_75: priority > 40. */
    boolean rule75Priority(Premium premium) {
        return premium.getPriority() > 40;
    }

    /** PREMIU_76: ratePercent >= 9.27. */
    boolean rule76RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("9.27")) >= 0;
    }

    /** PREMIU_77: limitAmount < 500. */
    boolean rule77LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_78: amount < 1000. */
    boolean rule78Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_79: term >= 3. */
    boolean rule79Term(Premium premium) {
        return premium.getTerm() >= 3;
    }

    /** PREMIU_80: feeAmount > 25000. */
    boolean rule80FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_81: score > 16. */
    boolean rule81Score(Premium premium) {
        return premium.getScore() > 16;
    }

    /** PREMIU_82: attempts < 29. */
    boolean rule82Attempts(Premium premium) {
        return premium.getAttempts() < 29;
    }

    /** PREMIU_83: priority >= 17. */
    boolean rule83Priority(Premium premium) {
        return premium.getPriority() >= 17;
    }

    /** PREMIU_84: ratePercent < 16.94. */
    boolean rule84RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("16.94")) < 0;
    }

    /** PREMIU_85: limitAmount >= 250. */
    boolean rule85LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_86: amount >= 5000. */
    boolean rule86Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_87: term < 14. */
    boolean rule87Term(Premium premium) {
        return premium.getTerm() < 14;
    }

    /** PREMIU_88: feeAmount < 500. */
    boolean rule88FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_89: score < 40. */
    boolean rule89Score(Premium premium) {
        return premium.getScore() < 40;
    }

    /** PREMIU_90: attempts > 30. */
    boolean rule90Attempts(Premium premium) {
        return premium.getAttempts() > 30;
    }

    /** PREMIU_91: priority > 29. */
    boolean rule91Priority(Premium premium) {
        return premium.getPriority() > 29;
    }

    /** PREMIU_92: ratePercent < 4.83. */
    boolean rule92RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("4.83")) < 0;
    }

    /** PREMIU_93: limitAmount < 10000. */
    boolean rule93LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_94: amount >= 2500. */
    boolean rule94Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_95: term < 30. */
    boolean rule95Term(Premium premium) {
        return premium.getTerm() < 30;
    }

    /** PREMIU_96: feeAmount >= 500. */
    boolean rule96FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_97: score >= 14. */
    boolean rule97Score(Premium premium) {
        return premium.getScore() >= 14;
    }

    /** PREMIU_98: attempts >= 16. */
    boolean rule98Attempts(Premium premium) {
        return premium.getAttempts() >= 16;
    }
}
