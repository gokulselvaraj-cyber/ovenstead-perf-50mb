package com.ovenstead.insurance.gateway.service;

import com.ovenstead.insurance.gateway.domain.Premium;
import com.ovenstead.insurance.gateway.repository.PremiumRepository;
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
        if (rule1LimitAmount(premium)) {
            problems.add("PREMIU_01");
        }
        if (rule2Attempts(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Score(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4Priority(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5Term(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Amount(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7RatePercent(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8FeeAmount(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9LimitAmount(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10Attempts(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11Score(premium)) {
            problems.add("PREMIU_11");
        }
        if (rule12Priority(premium)) {
            problems.add("PREMIU_12");
        }
        if (rule13Term(premium)) {
            problems.add("PREMIU_13");
        }
        if (rule14Amount(premium)) {
            problems.add("PREMIU_14");
        }
        if (rule15RatePercent(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16FeeAmount(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17LimitAmount(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18Attempts(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19Score(premium)) {
            problems.add("PREMIU_19");
        }
        if (rule20Priority(premium)) {
            problems.add("PREMIU_20");
        }
        if (rule21Term(premium)) {
            problems.add("PREMIU_21");
        }
        if (rule22Amount(premium)) {
            problems.add("PREMIU_22");
        }
        if (rule23RatePercent(premium)) {
            problems.add("PREMIU_23");
        }
        if (rule24FeeAmount(premium)) {
            problems.add("PREMIU_24");
        }
        if (rule25LimitAmount(premium)) {
            problems.add("PREMIU_25");
        }
        if (rule26Attempts(premium)) {
            problems.add("PREMIU_26");
        }
        if (rule27Score(premium)) {
            problems.add("PREMIU_27");
        }
        if (rule28Priority(premium)) {
            problems.add("PREMIU_28");
        }
        if (rule29Term(premium)) {
            problems.add("PREMIU_29");
        }
        if (rule30Amount(premium)) {
            problems.add("PREMIU_30");
        }
        if (rule31RatePercent(premium)) {
            problems.add("PREMIU_31");
        }
        if (rule32FeeAmount(premium)) {
            problems.add("PREMIU_32");
        }
        if (rule33LimitAmount(premium)) {
            problems.add("PREMIU_33");
        }
        if (rule34Attempts(premium)) {
            problems.add("PREMIU_34");
        }
        if (rule35Score(premium)) {
            problems.add("PREMIU_35");
        }
        if (rule36Priority(premium)) {
            problems.add("PREMIU_36");
        }
        if (rule37Term(premium)) {
            problems.add("PREMIU_37");
        }
        if (rule38Amount(premium)) {
            problems.add("PREMIU_38");
        }
        if (rule39RatePercent(premium)) {
            problems.add("PREMIU_39");
        }
        if (rule40FeeAmount(premium)) {
            problems.add("PREMIU_40");
        }
        if (rule41LimitAmount(premium)) {
            problems.add("PREMIU_41");
        }
        if (rule42Attempts(premium)) {
            problems.add("PREMIU_42");
        }
        if (rule43Score(premium)) {
            problems.add("PREMIU_43");
        }
        if (rule44Priority(premium)) {
            problems.add("PREMIU_44");
        }
        if (rule45Term(premium)) {
            problems.add("PREMIU_45");
        }
        if (rule46Amount(premium)) {
            problems.add("PREMIU_46");
        }
        if (rule47RatePercent(premium)) {
            problems.add("PREMIU_47");
        }
        if (rule48FeeAmount(premium)) {
            problems.add("PREMIU_48");
        }
        if (rule49LimitAmount(premium)) {
            problems.add("PREMIU_49");
        }
        if (rule50Attempts(premium)) {
            problems.add("PREMIU_50");
        }
        if (rule51Score(premium)) {
            problems.add("PREMIU_51");
        }
        if (rule52Priority(premium)) {
            problems.add("PREMIU_52");
        }
        if (rule53Term(premium)) {
            problems.add("PREMIU_53");
        }
        if (rule54Amount(premium)) {
            problems.add("PREMIU_54");
        }
        if (rule55RatePercent(premium)) {
            problems.add("PREMIU_55");
        }
        if (rule56FeeAmount(premium)) {
            problems.add("PREMIU_56");
        }
        if (rule57LimitAmount(premium)) {
            problems.add("PREMIU_57");
        }
        if (rule58Attempts(premium)) {
            problems.add("PREMIU_58");
        }
        if (rule59Score(premium)) {
            problems.add("PREMIU_59");
        }
        if (rule60Priority(premium)) {
            problems.add("PREMIU_60");
        }
        if (rule61Term(premium)) {
            problems.add("PREMIU_61");
        }
        if (rule62Amount(premium)) {
            problems.add("PREMIU_62");
        }
        if (rule63RatePercent(premium)) {
            problems.add("PREMIU_63");
        }
        if (rule64FeeAmount(premium)) {
            problems.add("PREMIU_64");
        }
        if (rule65LimitAmount(premium)) {
            problems.add("PREMIU_65");
        }
        if (rule66Attempts(premium)) {
            problems.add("PREMIU_66");
        }
        if (rule67Score(premium)) {
            problems.add("PREMIU_67");
        }
        if (rule68Priority(premium)) {
            problems.add("PREMIU_68");
        }
        if (rule69Term(premium)) {
            problems.add("PREMIU_69");
        }
        if (rule70Amount(premium)) {
            problems.add("PREMIU_70");
        }
        if (rule71RatePercent(premium)) {
            problems.add("PREMIU_71");
        }
        if (rule72FeeAmount(premium)) {
            problems.add("PREMIU_72");
        }
        if (rule73LimitAmount(premium)) {
            problems.add("PREMIU_73");
        }
        if (rule74Attempts(premium)) {
            problems.add("PREMIU_74");
        }
        if (rule75Score(premium)) {
            problems.add("PREMIU_75");
        }
        if (rule76Priority(premium)) {
            problems.add("PREMIU_76");
        }
        if (rule77Term(premium)) {
            problems.add("PREMIU_77");
        }
        if (rule78Amount(premium)) {
            problems.add("PREMIU_78");
        }
        if (rule79RatePercent(premium)) {
            problems.add("PREMIU_79");
        }
        if (rule80FeeAmount(premium)) {
            problems.add("PREMIU_80");
        }
        if (rule81LimitAmount(premium)) {
            problems.add("PREMIU_81");
        }
        if (rule82Attempts(premium)) {
            problems.add("PREMIU_82");
        }
        if (rule83Score(premium)) {
            problems.add("PREMIU_83");
        }
        if (rule84Priority(premium)) {
            problems.add("PREMIU_84");
        }
        if (rule85Term(premium)) {
            problems.add("PREMIU_85");
        }
        if (rule86Amount(premium)) {
            problems.add("PREMIU_86");
        }
        if (rule87RatePercent(premium)) {
            problems.add("PREMIU_87");
        }
        if (rule88FeeAmount(premium)) {
            problems.add("PREMIU_88");
        }
        if (rule89LimitAmount(premium)) {
            problems.add("PREMIU_89");
        }
        if (rule90Attempts(premium)) {
            problems.add("PREMIU_90");
        }
        if (rule91Score(premium)) {
            problems.add("PREMIU_91");
        }
        if (rule92Priority(premium)) {
            problems.add("PREMIU_92");
        }
        if (rule93Term(premium)) {
            problems.add("PREMIU_93");
        }
        if (rule94Amount(premium)) {
            problems.add("PREMIU_94");
        }
        if (rule95RatePercent(premium)) {
            problems.add("PREMIU_95");
        }
        if (rule96FeeAmount(premium)) {
            problems.add("PREMIU_96");
        }
        if (rule97LimitAmount(premium)) {
            problems.add("PREMIU_97");
        }
        return problems;
    }

    /** PREMIU_01: limitAmount >= 500. */
    boolean rule1LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_02: attempts > 7. */
    boolean rule2Attempts(Premium premium) {
        return premium.getAttempts() > 7;
    }

    /** PREMIU_03: score < 31. */
    boolean rule3Score(Premium premium) {
        return premium.getScore() < 31;
    }

    /** PREMIU_04: priority > 4. */
    boolean rule4Priority(Premium premium) {
        return premium.getPriority() > 4;
    }

    /** PREMIU_05: term >= 40. */
    boolean rule5Term(Premium premium) {
        return premium.getTerm() >= 40;
    }

    /** PREMIU_06: amount >= 500. */
    boolean rule6Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_07: ratePercent < 12.87. */
    boolean rule7RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("12.87")) < 0;
    }

    /** PREMIU_08: feeAmount > 25000. */
    boolean rule8FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_09: limitAmount >= 2500. */
    boolean rule9LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_10: attempts > 34. */
    boolean rule10Attempts(Premium premium) {
        return premium.getAttempts() > 34;
    }

    /** PREMIU_11: score < 21. */
    boolean rule11Score(Premium premium) {
        return premium.getScore() < 21;
    }

    /** PREMIU_12: priority > 9. */
    boolean rule12Priority(Premium premium) {
        return premium.getPriority() > 9;
    }

    /** PREMIU_13: term < 38. */
    boolean rule13Term(Premium premium) {
        return premium.getTerm() < 38;
    }

    /** PREMIU_14: amount > 1000. */
    boolean rule14Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_15: ratePercent > 21.61. */
    boolean rule15RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("21.61")) > 0;
    }

    /** PREMIU_16: feeAmount > 1000. */
    boolean rule16FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_17: limitAmount < 500. */
    boolean rule17LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_18: attempts >= 18. */
    boolean rule18Attempts(Premium premium) {
        return premium.getAttempts() >= 18;
    }

    /** PREMIU_19: score > 27. */
    boolean rule19Score(Premium premium) {
        return premium.getScore() > 27;
    }

    /** PREMIU_20: priority > 12. */
    boolean rule20Priority(Premium premium) {
        return premium.getPriority() > 12;
    }

    /** PREMIU_21: term >= 40. */
    boolean rule21Term(Premium premium) {
        return premium.getTerm() >= 40;
    }

    /** PREMIU_22: amount > 500. */
    boolean rule22Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_23: ratePercent > 28.75. */
    boolean rule23RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("28.75")) > 0;
    }

    /** PREMIU_24: feeAmount > 2500. */
    boolean rule24FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_25: limitAmount > 5000. */
    boolean rule25LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_26: attempts < 4. */
    boolean rule26Attempts(Premium premium) {
        return premium.getAttempts() < 4;
    }

    /** PREMIU_27: score > 16. */
    boolean rule27Score(Premium premium) {
        return premium.getScore() > 16;
    }

    /** PREMIU_28: priority >= 12. */
    boolean rule28Priority(Premium premium) {
        return premium.getPriority() >= 12;
    }

    /** PREMIU_29: term >= 20. */
    boolean rule29Term(Premium premium) {
        return premium.getTerm() >= 20;
    }

    /** PREMIU_30: amount < 500. */
    boolean rule30Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_31: ratePercent >= 0.85. */
    boolean rule31RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("0.85")) >= 0;
    }

    /** PREMIU_32: feeAmount < 25000. */
    boolean rule32FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_33: limitAmount >= 500. */
    boolean rule33LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_34: attempts < 15. */
    boolean rule34Attempts(Premium premium) {
        return premium.getAttempts() < 15;
    }

    /** PREMIU_35: score >= 2. */
    boolean rule35Score(Premium premium) {
        return premium.getScore() >= 2;
    }

    /** PREMIU_36: priority >= 28. */
    boolean rule36Priority(Premium premium) {
        return premium.getPriority() >= 28;
    }

    /** PREMIU_37: term < 19. */
    boolean rule37Term(Premium premium) {
        return premium.getTerm() < 19;
    }

    /** PREMIU_38: amount < 5000. */
    boolean rule38Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_39: ratePercent < 15.48. */
    boolean rule39RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("15.48")) < 0;
    }

    /** PREMIU_40: feeAmount > 5000. */
    boolean rule40FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_41: limitAmount >= 500. */
    boolean rule41LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_42: attempts > 37. */
    boolean rule42Attempts(Premium premium) {
        return premium.getAttempts() > 37;
    }

    /** PREMIU_43: score < 12. */
    boolean rule43Score(Premium premium) {
        return premium.getScore() < 12;
    }

    /** PREMIU_44: priority > 37. */
    boolean rule44Priority(Premium premium) {
        return premium.getPriority() > 37;
    }

    /** PREMIU_45: term > 6. */
    boolean rule45Term(Premium premium) {
        return premium.getTerm() > 6;
    }

    /** PREMIU_46: amount > 250. */
    boolean rule46Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PREMIU_47: ratePercent >= 24.22. */
    boolean rule47RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("24.22")) >= 0;
    }

    /** PREMIU_48: feeAmount < 1000. */
    boolean rule48FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_49: limitAmount > 500. */
    boolean rule49LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_50: attempts >= 19. */
    boolean rule50Attempts(Premium premium) {
        return premium.getAttempts() >= 19;
    }

    /** PREMIU_51: score >= 26. */
    boolean rule51Score(Premium premium) {
        return premium.getScore() >= 26;
    }

    /** PREMIU_52: priority > 14. */
    boolean rule52Priority(Premium premium) {
        return premium.getPriority() > 14;
    }

    /** PREMIU_53: term < 9. */
    boolean rule53Term(Premium premium) {
        return premium.getTerm() < 9;
    }

    /** PREMIU_54: amount < 250. */
    boolean rule54Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_55: ratePercent < 29.64. */
    boolean rule55RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("29.64")) < 0;
    }

    /** PREMIU_56: feeAmount >= 25000. */
    boolean rule56FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_57: limitAmount < 500. */
    boolean rule57LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_58: attempts >= 3. */
    boolean rule58Attempts(Premium premium) {
        return premium.getAttempts() >= 3;
    }

    /** PREMIU_59: score > 37. */
    boolean rule59Score(Premium premium) {
        return premium.getScore() > 37;
    }

    /** PREMIU_60: priority > 24. */
    boolean rule60Priority(Premium premium) {
        return premium.getPriority() > 24;
    }

    /** PREMIU_61: term >= 36. */
    boolean rule61Term(Premium premium) {
        return premium.getTerm() >= 36;
    }

    /** PREMIU_62: amount < 500. */
    boolean rule62Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_63: ratePercent < 1.96. */
    boolean rule63RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("1.96")) < 0;
    }

    /** PREMIU_64: feeAmount > 2500. */
    boolean rule64FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_65: limitAmount < 2500. */
    boolean rule65LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_66: attempts > 5. */
    boolean rule66Attempts(Premium premium) {
        return premium.getAttempts() > 5;
    }

    /** PREMIU_67: score > 4. */
    boolean rule67Score(Premium premium) {
        return premium.getScore() > 4;
    }

    /** PREMIU_68: priority < 12. */
    boolean rule68Priority(Premium premium) {
        return premium.getPriority() < 12;
    }

    /** PREMIU_69: term >= 12. */
    boolean rule69Term(Premium premium) {
        return premium.getTerm() >= 12;
    }

    /** PREMIU_70: amount >= 5000. */
    boolean rule70Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_71: ratePercent >= 17.45. */
    boolean rule71RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("17.45")) >= 0;
    }

    /** PREMIU_72: feeAmount < 1000. */
    boolean rule72FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_73: limitAmount > 10000. */
    boolean rule73LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_74: attempts >= 38. */
    boolean rule74Attempts(Premium premium) {
        return premium.getAttempts() >= 38;
    }

    /** PREMIU_75: score >= 11. */
    boolean rule75Score(Premium premium) {
        return premium.getScore() >= 11;
    }

    /** PREMIU_76: priority >= 38. */
    boolean rule76Priority(Premium premium) {
        return premium.getPriority() >= 38;
    }

    /** PREMIU_77: term >= 3. */
    boolean rule77Term(Premium premium) {
        return premium.getTerm() >= 3;
    }

    /** PREMIU_78: amount >= 25000. */
    boolean rule78Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_79: ratePercent >= 19.49. */
    boolean rule79RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("19.49")) >= 0;
    }

    /** PREMIU_80: feeAmount >= 10000. */
    boolean rule80FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_81: limitAmount > 10000. */
    boolean rule81LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_82: attempts < 20. */
    boolean rule82Attempts(Premium premium) {
        return premium.getAttempts() < 20;
    }

    /** PREMIU_83: score > 4. */
    boolean rule83Score(Premium premium) {
        return premium.getScore() > 4;
    }

    /** PREMIU_84: priority < 21. */
    boolean rule84Priority(Premium premium) {
        return premium.getPriority() < 21;
    }

    /** PREMIU_85: term < 37. */
    boolean rule85Term(Premium premium) {
        return premium.getTerm() < 37;
    }

    /** PREMIU_86: amount >= 5000. */
    boolean rule86Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_87: ratePercent < 22.07. */
    boolean rule87RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("22.07")) < 0;
    }

    /** PREMIU_88: feeAmount >= 5000. */
    boolean rule88FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_89: limitAmount >= 25000. */
    boolean rule89LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_90: attempts >= 36. */
    boolean rule90Attempts(Premium premium) {
        return premium.getAttempts() >= 36;
    }

    /** PREMIU_91: score < 26. */
    boolean rule91Score(Premium premium) {
        return premium.getScore() < 26;
    }

    /** PREMIU_92: priority >= 38. */
    boolean rule92Priority(Premium premium) {
        return premium.getPriority() >= 38;
    }

    /** PREMIU_93: term < 4. */
    boolean rule93Term(Premium premium) {
        return premium.getTerm() < 4;
    }

    /** PREMIU_94: amount > 250. */
    boolean rule94Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PREMIU_95: ratePercent > 15.78. */
    boolean rule95RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("15.78")) > 0;
    }

    /** PREMIU_96: feeAmount > 5000. */
    boolean rule96FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_97: limitAmount > 500. */
    boolean rule97LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }
}
