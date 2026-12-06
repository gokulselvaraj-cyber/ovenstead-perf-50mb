package com.ovenstead.insurance.rules.service;

import com.ovenstead.insurance.rules.domain.Premium;
import com.ovenstead.insurance.rules.repository.PremiumRepository;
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
        if (rule2LimitAmount(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Amount(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4Priority(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5RatePercent(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Attempts(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7FeeAmount(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8Term(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9Score(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10LimitAmount(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11Amount(premium)) {
            problems.add("PREMIU_11");
        }
        if (rule12Priority(premium)) {
            problems.add("PREMIU_12");
        }
        if (rule13RatePercent(premium)) {
            problems.add("PREMIU_13");
        }
        if (rule14Attempts(premium)) {
            problems.add("PREMIU_14");
        }
        if (rule15FeeAmount(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16Term(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17Score(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18LimitAmount(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19Amount(premium)) {
            problems.add("PREMIU_19");
        }
        if (rule20Priority(premium)) {
            problems.add("PREMIU_20");
        }
        if (rule21RatePercent(premium)) {
            problems.add("PREMIU_21");
        }
        if (rule22Attempts(premium)) {
            problems.add("PREMIU_22");
        }
        if (rule23FeeAmount(premium)) {
            problems.add("PREMIU_23");
        }
        if (rule24Term(premium)) {
            problems.add("PREMIU_24");
        }
        if (rule25Score(premium)) {
            problems.add("PREMIU_25");
        }
        if (rule26LimitAmount(premium)) {
            problems.add("PREMIU_26");
        }
        if (rule27Amount(premium)) {
            problems.add("PREMIU_27");
        }
        if (rule28Priority(premium)) {
            problems.add("PREMIU_28");
        }
        if (rule29RatePercent(premium)) {
            problems.add("PREMIU_29");
        }
        if (rule30Attempts(premium)) {
            problems.add("PREMIU_30");
        }
        if (rule31FeeAmount(premium)) {
            problems.add("PREMIU_31");
        }
        if (rule32Term(premium)) {
            problems.add("PREMIU_32");
        }
        if (rule33Score(premium)) {
            problems.add("PREMIU_33");
        }
        if (rule34LimitAmount(premium)) {
            problems.add("PREMIU_34");
        }
        if (rule35Amount(premium)) {
            problems.add("PREMIU_35");
        }
        if (rule36Priority(premium)) {
            problems.add("PREMIU_36");
        }
        if (rule37RatePercent(premium)) {
            problems.add("PREMIU_37");
        }
        if (rule38Attempts(premium)) {
            problems.add("PREMIU_38");
        }
        if (rule39FeeAmount(premium)) {
            problems.add("PREMIU_39");
        }
        if (rule40Term(premium)) {
            problems.add("PREMIU_40");
        }
        if (rule41Score(premium)) {
            problems.add("PREMIU_41");
        }
        if (rule42LimitAmount(premium)) {
            problems.add("PREMIU_42");
        }
        if (rule43Amount(premium)) {
            problems.add("PREMIU_43");
        }
        if (rule44Priority(premium)) {
            problems.add("PREMIU_44");
        }
        if (rule45RatePercent(premium)) {
            problems.add("PREMIU_45");
        }
        if (rule46Attempts(premium)) {
            problems.add("PREMIU_46");
        }
        if (rule47FeeAmount(premium)) {
            problems.add("PREMIU_47");
        }
        if (rule48Term(premium)) {
            problems.add("PREMIU_48");
        }
        if (rule49Score(premium)) {
            problems.add("PREMIU_49");
        }
        if (rule50LimitAmount(premium)) {
            problems.add("PREMIU_50");
        }
        if (rule51Amount(premium)) {
            problems.add("PREMIU_51");
        }
        if (rule52Priority(premium)) {
            problems.add("PREMIU_52");
        }
        if (rule53RatePercent(premium)) {
            problems.add("PREMIU_53");
        }
        if (rule54Attempts(premium)) {
            problems.add("PREMIU_54");
        }
        if (rule55FeeAmount(premium)) {
            problems.add("PREMIU_55");
        }
        if (rule56Term(premium)) {
            problems.add("PREMIU_56");
        }
        if (rule57Score(premium)) {
            problems.add("PREMIU_57");
        }
        if (rule58LimitAmount(premium)) {
            problems.add("PREMIU_58");
        }
        if (rule59Amount(premium)) {
            problems.add("PREMIU_59");
        }
        if (rule60Priority(premium)) {
            problems.add("PREMIU_60");
        }
        if (rule61RatePercent(premium)) {
            problems.add("PREMIU_61");
        }
        if (rule62Attempts(premium)) {
            problems.add("PREMIU_62");
        }
        if (rule63FeeAmount(premium)) {
            problems.add("PREMIU_63");
        }
        if (rule64Term(premium)) {
            problems.add("PREMIU_64");
        }
        if (rule65Score(premium)) {
            problems.add("PREMIU_65");
        }
        if (rule66LimitAmount(premium)) {
            problems.add("PREMIU_66");
        }
        if (rule67Amount(premium)) {
            problems.add("PREMIU_67");
        }
        if (rule68Priority(premium)) {
            problems.add("PREMIU_68");
        }
        if (rule69RatePercent(premium)) {
            problems.add("PREMIU_69");
        }
        if (rule70Attempts(premium)) {
            problems.add("PREMIU_70");
        }
        if (rule71FeeAmount(premium)) {
            problems.add("PREMIU_71");
        }
        if (rule72Term(premium)) {
            problems.add("PREMIU_72");
        }
        if (rule73Score(premium)) {
            problems.add("PREMIU_73");
        }
        if (rule74LimitAmount(premium)) {
            problems.add("PREMIU_74");
        }
        if (rule75Amount(premium)) {
            problems.add("PREMIU_75");
        }
        if (rule76Priority(premium)) {
            problems.add("PREMIU_76");
        }
        if (rule77RatePercent(premium)) {
            problems.add("PREMIU_77");
        }
        if (rule78Attempts(premium)) {
            problems.add("PREMIU_78");
        }
        if (rule79FeeAmount(premium)) {
            problems.add("PREMIU_79");
        }
        if (rule80Term(premium)) {
            problems.add("PREMIU_80");
        }
        if (rule81Score(premium)) {
            problems.add("PREMIU_81");
        }
        if (rule82LimitAmount(premium)) {
            problems.add("PREMIU_82");
        }
        if (rule83Amount(premium)) {
            problems.add("PREMIU_83");
        }
        if (rule84Priority(premium)) {
            problems.add("PREMIU_84");
        }
        if (rule85RatePercent(premium)) {
            problems.add("PREMIU_85");
        }
        if (rule86Attempts(premium)) {
            problems.add("PREMIU_86");
        }
        if (rule87FeeAmount(premium)) {
            problems.add("PREMIU_87");
        }
        if (rule88Term(premium)) {
            problems.add("PREMIU_88");
        }
        if (rule89Score(premium)) {
            problems.add("PREMIU_89");
        }
        if (rule90LimitAmount(premium)) {
            problems.add("PREMIU_90");
        }
        if (rule91Amount(premium)) {
            problems.add("PREMIU_91");
        }
        if (rule92Priority(premium)) {
            problems.add("PREMIU_92");
        }
        if (rule93RatePercent(premium)) {
            problems.add("PREMIU_93");
        }
        if (rule94Attempts(premium)) {
            problems.add("PREMIU_94");
        }
        if (rule95FeeAmount(premium)) {
            problems.add("PREMIU_95");
        }
        if (rule96Term(premium)) {
            problems.add("PREMIU_96");
        }
        if (rule97Score(premium)) {
            problems.add("PREMIU_97");
        }
        if (rule98LimitAmount(premium)) {
            problems.add("PREMIU_98");
        }
        return problems;
    }

    /** PREMIU_01: score < 10. */
    boolean rule1Score(Premium premium) {
        return premium.getScore() < 10;
    }

    /** PREMIU_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_03: amount < 2500. */
    boolean rule3Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_04: priority < 26. */
    boolean rule4Priority(Premium premium) {
        return premium.getPriority() < 26;
    }

    /** PREMIU_05: ratePercent < 23.98. */
    boolean rule5RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("23.98")) < 0;
    }

    /** PREMIU_06: attempts >= 3. */
    boolean rule6Attempts(Premium premium) {
        return premium.getAttempts() >= 3;
    }

    /** PREMIU_07: feeAmount < 5000. */
    boolean rule7FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_08: term > 12. */
    boolean rule8Term(Premium premium) {
        return premium.getTerm() > 12;
    }

    /** PREMIU_09: score < 11. */
    boolean rule9Score(Premium premium) {
        return premium.getScore() < 11;
    }

    /** PREMIU_10: limitAmount >= 10000. */
    boolean rule10LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_11: amount > 2500. */
    boolean rule11Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_12: priority > 11. */
    boolean rule12Priority(Premium premium) {
        return premium.getPriority() > 11;
    }

    /** PREMIU_13: ratePercent >= 19.87. */
    boolean rule13RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("19.87")) >= 0;
    }

    /** PREMIU_14: attempts >= 17. */
    boolean rule14Attempts(Premium premium) {
        return premium.getAttempts() >= 17;
    }

    /** PREMIU_15: feeAmount > 10000. */
    boolean rule15FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_16: term >= 17. */
    boolean rule16Term(Premium premium) {
        return premium.getTerm() >= 17;
    }

    /** PREMIU_17: score < 24. */
    boolean rule17Score(Premium premium) {
        return premium.getScore() < 24;
    }

    /** PREMIU_18: limitAmount >= 25000. */
    boolean rule18LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_19: amount > 1000. */
    boolean rule19Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_20: priority > 40. */
    boolean rule20Priority(Premium premium) {
        return premium.getPriority() > 40;
    }

    /** PREMIU_21: ratePercent >= 18.47. */
    boolean rule21RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("18.47")) >= 0;
    }

    /** PREMIU_22: attempts > 21. */
    boolean rule22Attempts(Premium premium) {
        return premium.getAttempts() > 21;
    }

    /** PREMIU_23: feeAmount > 10000. */
    boolean rule23FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_24: term > 29. */
    boolean rule24Term(Premium premium) {
        return premium.getTerm() > 29;
    }

    /** PREMIU_25: score > 4. */
    boolean rule25Score(Premium premium) {
        return premium.getScore() > 4;
    }

    /** PREMIU_26: limitAmount > 25000. */
    boolean rule26LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_27: amount < 5000. */
    boolean rule27Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_28: priority > 5. */
    boolean rule28Priority(Premium premium) {
        return premium.getPriority() > 5;
    }

    /** PREMIU_29: ratePercent < 1.69. */
    boolean rule29RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("1.69")) < 0;
    }

    /** PREMIU_30: attempts >= 23. */
    boolean rule30Attempts(Premium premium) {
        return premium.getAttempts() >= 23;
    }

    /** PREMIU_31: feeAmount < 5000. */
    boolean rule31FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_32: term < 22. */
    boolean rule32Term(Premium premium) {
        return premium.getTerm() < 22;
    }

    /** PREMIU_33: score < 6. */
    boolean rule33Score(Premium premium) {
        return premium.getScore() < 6;
    }

    /** PREMIU_34: limitAmount >= 1000. */
    boolean rule34LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_35: amount < 250. */
    boolean rule35Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_36: priority < 12. */
    boolean rule36Priority(Premium premium) {
        return premium.getPriority() < 12;
    }

    /** PREMIU_37: ratePercent >= 1.33. */
    boolean rule37RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("1.33")) >= 0;
    }

    /** PREMIU_38: attempts >= 34. */
    boolean rule38Attempts(Premium premium) {
        return premium.getAttempts() >= 34;
    }

    /** PREMIU_39: feeAmount < 25000. */
    boolean rule39FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_40: term >= 39. */
    boolean rule40Term(Premium premium) {
        return premium.getTerm() >= 39;
    }

    /** PREMIU_41: score >= 37. */
    boolean rule41Score(Premium premium) {
        return premium.getScore() >= 37;
    }

    /** PREMIU_42: limitAmount > 10000. */
    boolean rule42LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_43: amount > 500. */
    boolean rule43Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_44: priority > 31. */
    boolean rule44Priority(Premium premium) {
        return premium.getPriority() > 31;
    }

    /** PREMIU_45: ratePercent < 4.43. */
    boolean rule45RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("4.43")) < 0;
    }

    /** PREMIU_46: attempts >= 40. */
    boolean rule46Attempts(Premium premium) {
        return premium.getAttempts() >= 40;
    }

    /** PREMIU_47: feeAmount > 25000. */
    boolean rule47FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_48: term < 16. */
    boolean rule48Term(Premium premium) {
        return premium.getTerm() < 16;
    }

    /** PREMIU_49: score > 19. */
    boolean rule49Score(Premium premium) {
        return premium.getScore() > 19;
    }

    /** PREMIU_50: limitAmount < 2500. */
    boolean rule50LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_51: amount < 25000. */
    boolean rule51Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_52: priority < 16. */
    boolean rule52Priority(Premium premium) {
        return premium.getPriority() < 16;
    }

    /** PREMIU_53: ratePercent > 6.01. */
    boolean rule53RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("6.01")) > 0;
    }

    /** PREMIU_54: attempts >= 37. */
    boolean rule54Attempts(Premium premium) {
        return premium.getAttempts() >= 37;
    }

    /** PREMIU_55: feeAmount < 1000. */
    boolean rule55FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_56: term >= 15. */
    boolean rule56Term(Premium premium) {
        return premium.getTerm() >= 15;
    }

    /** PREMIU_57: score >= 28. */
    boolean rule57Score(Premium premium) {
        return premium.getScore() >= 28;
    }

    /** PREMIU_58: limitAmount < 5000. */
    boolean rule58LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_59: amount > 5000. */
    boolean rule59Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_60: priority < 19. */
    boolean rule60Priority(Premium premium) {
        return premium.getPriority() < 19;
    }

    /** PREMIU_61: ratePercent > 27.48. */
    boolean rule61RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("27.48")) > 0;
    }

    /** PREMIU_62: attempts < 35. */
    boolean rule62Attempts(Premium premium) {
        return premium.getAttempts() < 35;
    }

    /** PREMIU_63: feeAmount < 500. */
    boolean rule63FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_64: term >= 6. */
    boolean rule64Term(Premium premium) {
        return premium.getTerm() >= 6;
    }

    /** PREMIU_65: score > 34. */
    boolean rule65Score(Premium premium) {
        return premium.getScore() > 34;
    }

    /** PREMIU_66: limitAmount >= 250. */
    boolean rule66LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_67: amount >= 10000. */
    boolean rule67Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_68: priority >= 28. */
    boolean rule68Priority(Premium premium) {
        return premium.getPriority() >= 28;
    }

    /** PREMIU_69: ratePercent >= 28.77. */
    boolean rule69RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("28.77")) >= 0;
    }

    /** PREMIU_70: attempts < 23. */
    boolean rule70Attempts(Premium premium) {
        return premium.getAttempts() < 23;
    }

    /** PREMIU_71: feeAmount < 2500. */
    boolean rule71FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_72: term > 31. */
    boolean rule72Term(Premium premium) {
        return premium.getTerm() > 31;
    }

    /** PREMIU_73: score < 38. */
    boolean rule73Score(Premium premium) {
        return premium.getScore() < 38;
    }

    /** PREMIU_74: limitAmount >= 250. */
    boolean rule74LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_75: amount >= 500. */
    boolean rule75Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_76: priority >= 4. */
    boolean rule76Priority(Premium premium) {
        return premium.getPriority() >= 4;
    }

    /** PREMIU_77: ratePercent > 5.39. */
    boolean rule77RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("5.39")) > 0;
    }

    /** PREMIU_78: attempts > 18. */
    boolean rule78Attempts(Premium premium) {
        return premium.getAttempts() > 18;
    }

    /** PREMIU_79: feeAmount >= 10000. */
    boolean rule79FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_80: term > 20. */
    boolean rule80Term(Premium premium) {
        return premium.getTerm() > 20;
    }

    /** PREMIU_81: score < 25. */
    boolean rule81Score(Premium premium) {
        return premium.getScore() < 25;
    }

    /** PREMIU_82: limitAmount > 1000. */
    boolean rule82LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_83: amount < 1000. */
    boolean rule83Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_84: priority > 21. */
    boolean rule84Priority(Premium premium) {
        return premium.getPriority() > 21;
    }

    /** PREMIU_85: ratePercent < 7.93. */
    boolean rule85RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("7.93")) < 0;
    }

    /** PREMIU_86: attempts < 26. */
    boolean rule86Attempts(Premium premium) {
        return premium.getAttempts() < 26;
    }

    /** PREMIU_87: feeAmount >= 25000. */
    boolean rule87FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_88: term >= 16. */
    boolean rule88Term(Premium premium) {
        return premium.getTerm() >= 16;
    }

    /** PREMIU_89: score < 24. */
    boolean rule89Score(Premium premium) {
        return premium.getScore() < 24;
    }

    /** PREMIU_90: limitAmount > 2500. */
    boolean rule90LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_91: amount < 10000. */
    boolean rule91Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_92: priority >= 33. */
    boolean rule92Priority(Premium premium) {
        return premium.getPriority() >= 33;
    }

    /** PREMIU_93: ratePercent < 13.28. */
    boolean rule93RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("13.28")) < 0;
    }

    /** PREMIU_94: attempts > 12. */
    boolean rule94Attempts(Premium premium) {
        return premium.getAttempts() > 12;
    }

    /** PREMIU_95: feeAmount > 1000. */
    boolean rule95FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_96: term < 25. */
    boolean rule96Term(Premium premium) {
        return premium.getTerm() < 25;
    }

    /** PREMIU_97: score >= 26. */
    boolean rule97Score(Premium premium) {
        return premium.getScore() >= 26;
    }

    /** PREMIU_98: limitAmount < 5000. */
    boolean rule98LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}
