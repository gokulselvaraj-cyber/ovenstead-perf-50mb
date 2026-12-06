package com.ovenstead.insurance.events3.service;

import com.ovenstead.insurance.events3.domain.Premium;
import com.ovenstead.insurance.events3.repository.PremiumRepository;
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
        if (rule2LimitAmount(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Amount(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4Score(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5Attempts(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Term(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7RatePercent(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8Priority(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9FeeAmount(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10LimitAmount(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11Amount(premium)) {
            problems.add("PREMIU_11");
        }
        if (rule12Score(premium)) {
            problems.add("PREMIU_12");
        }
        if (rule13Attempts(premium)) {
            problems.add("PREMIU_13");
        }
        if (rule14Term(premium)) {
            problems.add("PREMIU_14");
        }
        if (rule15RatePercent(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16Priority(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17FeeAmount(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18LimitAmount(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19Amount(premium)) {
            problems.add("PREMIU_19");
        }
        if (rule20Score(premium)) {
            problems.add("PREMIU_20");
        }
        if (rule21Attempts(premium)) {
            problems.add("PREMIU_21");
        }
        if (rule22Term(premium)) {
            problems.add("PREMIU_22");
        }
        if (rule23RatePercent(premium)) {
            problems.add("PREMIU_23");
        }
        if (rule24Priority(premium)) {
            problems.add("PREMIU_24");
        }
        if (rule25FeeAmount(premium)) {
            problems.add("PREMIU_25");
        }
        if (rule26LimitAmount(premium)) {
            problems.add("PREMIU_26");
        }
        if (rule27Amount(premium)) {
            problems.add("PREMIU_27");
        }
        if (rule28Score(premium)) {
            problems.add("PREMIU_28");
        }
        if (rule29Attempts(premium)) {
            problems.add("PREMIU_29");
        }
        if (rule30Term(premium)) {
            problems.add("PREMIU_30");
        }
        if (rule31RatePercent(premium)) {
            problems.add("PREMIU_31");
        }
        if (rule32Priority(premium)) {
            problems.add("PREMIU_32");
        }
        if (rule33FeeAmount(premium)) {
            problems.add("PREMIU_33");
        }
        if (rule34LimitAmount(premium)) {
            problems.add("PREMIU_34");
        }
        if (rule35Amount(premium)) {
            problems.add("PREMIU_35");
        }
        if (rule36Score(premium)) {
            problems.add("PREMIU_36");
        }
        if (rule37Attempts(premium)) {
            problems.add("PREMIU_37");
        }
        if (rule38Term(premium)) {
            problems.add("PREMIU_38");
        }
        if (rule39RatePercent(premium)) {
            problems.add("PREMIU_39");
        }
        if (rule40Priority(premium)) {
            problems.add("PREMIU_40");
        }
        if (rule41FeeAmount(premium)) {
            problems.add("PREMIU_41");
        }
        if (rule42LimitAmount(premium)) {
            problems.add("PREMIU_42");
        }
        if (rule43Amount(premium)) {
            problems.add("PREMIU_43");
        }
        if (rule44Score(premium)) {
            problems.add("PREMIU_44");
        }
        if (rule45Attempts(premium)) {
            problems.add("PREMIU_45");
        }
        if (rule46Term(premium)) {
            problems.add("PREMIU_46");
        }
        if (rule47RatePercent(premium)) {
            problems.add("PREMIU_47");
        }
        if (rule48Priority(premium)) {
            problems.add("PREMIU_48");
        }
        if (rule49FeeAmount(premium)) {
            problems.add("PREMIU_49");
        }
        if (rule50LimitAmount(premium)) {
            problems.add("PREMIU_50");
        }
        if (rule51Amount(premium)) {
            problems.add("PREMIU_51");
        }
        if (rule52Score(premium)) {
            problems.add("PREMIU_52");
        }
        if (rule53Attempts(premium)) {
            problems.add("PREMIU_53");
        }
        if (rule54Term(premium)) {
            problems.add("PREMIU_54");
        }
        if (rule55RatePercent(premium)) {
            problems.add("PREMIU_55");
        }
        if (rule56Priority(premium)) {
            problems.add("PREMIU_56");
        }
        if (rule57FeeAmount(premium)) {
            problems.add("PREMIU_57");
        }
        if (rule58LimitAmount(premium)) {
            problems.add("PREMIU_58");
        }
        if (rule59Amount(premium)) {
            problems.add("PREMIU_59");
        }
        if (rule60Score(premium)) {
            problems.add("PREMIU_60");
        }
        if (rule61Attempts(premium)) {
            problems.add("PREMIU_61");
        }
        if (rule62Term(premium)) {
            problems.add("PREMIU_62");
        }
        if (rule63RatePercent(premium)) {
            problems.add("PREMIU_63");
        }
        if (rule64Priority(premium)) {
            problems.add("PREMIU_64");
        }
        if (rule65FeeAmount(premium)) {
            problems.add("PREMIU_65");
        }
        if (rule66LimitAmount(premium)) {
            problems.add("PREMIU_66");
        }
        if (rule67Amount(premium)) {
            problems.add("PREMIU_67");
        }
        if (rule68Score(premium)) {
            problems.add("PREMIU_68");
        }
        if (rule69Attempts(premium)) {
            problems.add("PREMIU_69");
        }
        if (rule70Term(premium)) {
            problems.add("PREMIU_70");
        }
        if (rule71RatePercent(premium)) {
            problems.add("PREMIU_71");
        }
        if (rule72Priority(premium)) {
            problems.add("PREMIU_72");
        }
        if (rule73FeeAmount(premium)) {
            problems.add("PREMIU_73");
        }
        if (rule74LimitAmount(premium)) {
            problems.add("PREMIU_74");
        }
        if (rule75Amount(premium)) {
            problems.add("PREMIU_75");
        }
        if (rule76Score(premium)) {
            problems.add("PREMIU_76");
        }
        if (rule77Attempts(premium)) {
            problems.add("PREMIU_77");
        }
        if (rule78Term(premium)) {
            problems.add("PREMIU_78");
        }
        if (rule79RatePercent(premium)) {
            problems.add("PREMIU_79");
        }
        if (rule80Priority(premium)) {
            problems.add("PREMIU_80");
        }
        if (rule81FeeAmount(premium)) {
            problems.add("PREMIU_81");
        }
        if (rule82LimitAmount(premium)) {
            problems.add("PREMIU_82");
        }
        if (rule83Amount(premium)) {
            problems.add("PREMIU_83");
        }
        if (rule84Score(premium)) {
            problems.add("PREMIU_84");
        }
        if (rule85Attempts(premium)) {
            problems.add("PREMIU_85");
        }
        if (rule86Term(premium)) {
            problems.add("PREMIU_86");
        }
        if (rule87RatePercent(premium)) {
            problems.add("PREMIU_87");
        }
        if (rule88Priority(premium)) {
            problems.add("PREMIU_88");
        }
        if (rule89FeeAmount(premium)) {
            problems.add("PREMIU_89");
        }
        if (rule90LimitAmount(premium)) {
            problems.add("PREMIU_90");
        }
        if (rule91Amount(premium)) {
            problems.add("PREMIU_91");
        }
        if (rule92Score(premium)) {
            problems.add("PREMIU_92");
        }
        if (rule93Attempts(premium)) {
            problems.add("PREMIU_93");
        }
        if (rule94Term(premium)) {
            problems.add("PREMIU_94");
        }
        if (rule95RatePercent(premium)) {
            problems.add("PREMIU_95");
        }
        if (rule96Priority(premium)) {
            problems.add("PREMIU_96");
        }
        if (rule97FeeAmount(premium)) {
            problems.add("PREMIU_97");
        }
        if (rule98LimitAmount(premium)) {
            problems.add("PREMIU_98");
        }
        return problems;
    }

    /** PREMIU_01: feeAmount < 1000. */
    boolean rule1FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_02: limitAmount >= 500. */
    boolean rule2LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_03: amount >= 5000. */
    boolean rule3Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_04: score < 30. */
    boolean rule4Score(Premium premium) {
        return premium.getScore() < 30;
    }

    /** PREMIU_05: attempts >= 8. */
    boolean rule5Attempts(Premium premium) {
        return premium.getAttempts() >= 8;
    }

    /** PREMIU_06: term >= 24. */
    boolean rule6Term(Premium premium) {
        return premium.getTerm() >= 24;
    }

    /** PREMIU_07: ratePercent >= 25.88. */
    boolean rule7RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("25.88")) >= 0;
    }

    /** PREMIU_08: priority >= 37. */
    boolean rule8Priority(Premium premium) {
        return premium.getPriority() >= 37;
    }

    /** PREMIU_09: feeAmount < 500. */
    boolean rule9FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_10: limitAmount < 25000. */
    boolean rule10LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_11: amount < 5000. */
    boolean rule11Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_12: score < 17. */
    boolean rule12Score(Premium premium) {
        return premium.getScore() < 17;
    }

    /** PREMIU_13: attempts < 26. */
    boolean rule13Attempts(Premium premium) {
        return premium.getAttempts() < 26;
    }

    /** PREMIU_14: term >= 30. */
    boolean rule14Term(Premium premium) {
        return premium.getTerm() >= 30;
    }

    /** PREMIU_15: ratePercent < 29.65. */
    boolean rule15RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("29.65")) < 0;
    }

    /** PREMIU_16: priority > 3. */
    boolean rule16Priority(Premium premium) {
        return premium.getPriority() > 3;
    }

    /** PREMIU_17: feeAmount >= 1000. */
    boolean rule17FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_18: limitAmount < 1000. */
    boolean rule18LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_19: amount < 2500. */
    boolean rule19Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_20: score >= 17. */
    boolean rule20Score(Premium premium) {
        return premium.getScore() >= 17;
    }

    /** PREMIU_21: attempts > 20. */
    boolean rule21Attempts(Premium premium) {
        return premium.getAttempts() > 20;
    }

    /** PREMIU_22: term < 3. */
    boolean rule22Term(Premium premium) {
        return premium.getTerm() < 3;
    }

    /** PREMIU_23: ratePercent < 29.53. */
    boolean rule23RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("29.53")) < 0;
    }

    /** PREMIU_24: priority >= 30. */
    boolean rule24Priority(Premium premium) {
        return premium.getPriority() >= 30;
    }

    /** PREMIU_25: feeAmount >= 25000. */
    boolean rule25FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_26: limitAmount < 2500. */
    boolean rule26LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_27: amount > 1000. */
    boolean rule27Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_28: score > 30. */
    boolean rule28Score(Premium premium) {
        return premium.getScore() > 30;
    }

    /** PREMIU_29: attempts >= 32. */
    boolean rule29Attempts(Premium premium) {
        return premium.getAttempts() >= 32;
    }

    /** PREMIU_30: term < 9. */
    boolean rule30Term(Premium premium) {
        return premium.getTerm() < 9;
    }

    /** PREMIU_31: ratePercent < 23.19. */
    boolean rule31RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("23.19")) < 0;
    }

    /** PREMIU_32: priority >= 14. */
    boolean rule32Priority(Premium premium) {
        return premium.getPriority() >= 14;
    }

    /** PREMIU_33: feeAmount >= 500. */
    boolean rule33FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_34: limitAmount < 25000. */
    boolean rule34LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_35: amount < 2500. */
    boolean rule35Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_36: score >= 9. */
    boolean rule36Score(Premium premium) {
        return premium.getScore() >= 9;
    }

    /** PREMIU_37: attempts < 26. */
    boolean rule37Attempts(Premium premium) {
        return premium.getAttempts() < 26;
    }

    /** PREMIU_38: term < 4. */
    boolean rule38Term(Premium premium) {
        return premium.getTerm() < 4;
    }

    /** PREMIU_39: ratePercent >= 1.44. */
    boolean rule39RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("1.44")) >= 0;
    }

    /** PREMIU_40: priority > 26. */
    boolean rule40Priority(Premium premium) {
        return premium.getPriority() > 26;
    }

    /** PREMIU_41: feeAmount < 250. */
    boolean rule41FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_42: limitAmount >= 500. */
    boolean rule42LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_43: amount >= 25000. */
    boolean rule43Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_44: score >= 21. */
    boolean rule44Score(Premium premium) {
        return premium.getScore() >= 21;
    }

    /** PREMIU_45: attempts >= 35. */
    boolean rule45Attempts(Premium premium) {
        return premium.getAttempts() >= 35;
    }

    /** PREMIU_46: term > 28. */
    boolean rule46Term(Premium premium) {
        return premium.getTerm() > 28;
    }

    /** PREMIU_47: ratePercent >= 14.21. */
    boolean rule47RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("14.21")) >= 0;
    }

    /** PREMIU_48: priority < 38. */
    boolean rule48Priority(Premium premium) {
        return premium.getPriority() < 38;
    }

    /** PREMIU_49: feeAmount >= 5000. */
    boolean rule49FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_50: limitAmount < 5000. */
    boolean rule50LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_51: amount >= 500. */
    boolean rule51Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_52: score < 38. */
    boolean rule52Score(Premium premium) {
        return premium.getScore() < 38;
    }

    /** PREMIU_53: attempts < 2. */
    boolean rule53Attempts(Premium premium) {
        return premium.getAttempts() < 2;
    }

    /** PREMIU_54: term > 28. */
    boolean rule54Term(Premium premium) {
        return premium.getTerm() > 28;
    }

    /** PREMIU_55: ratePercent > 0.94. */
    boolean rule55RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("0.94")) > 0;
    }

    /** PREMIU_56: priority >= 40. */
    boolean rule56Priority(Premium premium) {
        return premium.getPriority() >= 40;
    }

    /** PREMIU_57: feeAmount > 10000. */
    boolean rule57FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_58: limitAmount >= 1000. */
    boolean rule58LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_59: amount < 2500. */
    boolean rule59Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_60: score >= 5. */
    boolean rule60Score(Premium premium) {
        return premium.getScore() >= 5;
    }

    /** PREMIU_61: attempts < 14. */
    boolean rule61Attempts(Premium premium) {
        return premium.getAttempts() < 14;
    }

    /** PREMIU_62: term < 18. */
    boolean rule62Term(Premium premium) {
        return premium.getTerm() < 18;
    }

    /** PREMIU_63: ratePercent > 14.35. */
    boolean rule63RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("14.35")) > 0;
    }

    /** PREMIU_64: priority >= 30. */
    boolean rule64Priority(Premium premium) {
        return premium.getPriority() >= 30;
    }

    /** PREMIU_65: feeAmount < 5000. */
    boolean rule65FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_66: limitAmount >= 1000. */
    boolean rule66LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_67: amount >= 5000. */
    boolean rule67Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_68: score >= 35. */
    boolean rule68Score(Premium premium) {
        return premium.getScore() >= 35;
    }

    /** PREMIU_69: attempts > 18. */
    boolean rule69Attempts(Premium premium) {
        return premium.getAttempts() > 18;
    }

    /** PREMIU_70: term >= 8. */
    boolean rule70Term(Premium premium) {
        return premium.getTerm() >= 8;
    }

    /** PREMIU_71: ratePercent > 12.25. */
    boolean rule71RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("12.25")) > 0;
    }

    /** PREMIU_72: priority >= 31. */
    boolean rule72Priority(Premium premium) {
        return premium.getPriority() >= 31;
    }

    /** PREMIU_73: feeAmount < 5000. */
    boolean rule73FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_74: limitAmount < 5000. */
    boolean rule74LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_75: amount >= 2500. */
    boolean rule75Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_76: score < 33. */
    boolean rule76Score(Premium premium) {
        return premium.getScore() < 33;
    }

    /** PREMIU_77: attempts > 27. */
    boolean rule77Attempts(Premium premium) {
        return premium.getAttempts() > 27;
    }

    /** PREMIU_78: term > 29. */
    boolean rule78Term(Premium premium) {
        return premium.getTerm() > 29;
    }

    /** PREMIU_79: ratePercent < 9.77. */
    boolean rule79RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("9.77")) < 0;
    }

    /** PREMIU_80: priority < 22. */
    boolean rule80Priority(Premium premium) {
        return premium.getPriority() < 22;
    }

    /** PREMIU_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_82: limitAmount >= 5000. */
    boolean rule82LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_83: amount > 25000. */
    boolean rule83Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_84: score < 8. */
    boolean rule84Score(Premium premium) {
        return premium.getScore() < 8;
    }

    /** PREMIU_85: attempts >= 18. */
    boolean rule85Attempts(Premium premium) {
        return premium.getAttempts() >= 18;
    }

    /** PREMIU_86: term < 21. */
    boolean rule86Term(Premium premium) {
        return premium.getTerm() < 21;
    }

    /** PREMIU_87: ratePercent >= 25.79. */
    boolean rule87RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("25.79")) >= 0;
    }

    /** PREMIU_88: priority < 32. */
    boolean rule88Priority(Premium premium) {
        return premium.getPriority() < 32;
    }

    /** PREMIU_89: feeAmount >= 250. */
    boolean rule89FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_90: limitAmount >= 5000. */
    boolean rule90LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_91: amount >= 500. */
    boolean rule91Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_92: score > 31. */
    boolean rule92Score(Premium premium) {
        return premium.getScore() > 31;
    }

    /** PREMIU_93: attempts > 30. */
    boolean rule93Attempts(Premium premium) {
        return premium.getAttempts() > 30;
    }

    /** PREMIU_94: term >= 9. */
    boolean rule94Term(Premium premium) {
        return premium.getTerm() >= 9;
    }

    /** PREMIU_95: ratePercent >= 8.96. */
    boolean rule95RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("8.96")) >= 0;
    }

    /** PREMIU_96: priority > 20. */
    boolean rule96Priority(Premium premium) {
        return premium.getPriority() > 20;
    }

    /** PREMIU_97: feeAmount > 2500. */
    boolean rule97FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_98: limitAmount > 25000. */
    boolean rule98LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}
