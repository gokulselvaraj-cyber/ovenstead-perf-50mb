package com.ovenstead.documents.admin2.service;

import com.ovenstead.documents.admin2.domain.RetentionRule;
import com.ovenstead.documents.admin2.repository.RetentionRuleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RetentionRule. Thresholds agreed with the documents product owner. */
public class RetentionRuleService {

    private final RetentionRuleRepository repository;

    public RetentionRuleService(RetentionRuleRepository repository) {
        this.repository = repository;
    }

    public RetentionRule create(RetentionRule retentionRule) {
        List<String> problems = validate(retentionRule);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(retentionRule);
    }

    public List<String> validate(RetentionRule retentionRule) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2Score(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3LimitAmount(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Term(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Priority(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6RatePercent(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7FeeAmount(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Attempts(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Amount(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10Score(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11LimitAmount(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12Term(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Priority(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14RatePercent(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15FeeAmount(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Attempts(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Amount(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18Score(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19LimitAmount(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20Term(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Priority(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22RatePercent(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23FeeAmount(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Attempts(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Amount(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26Score(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27LimitAmount(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28Term(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Priority(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30RatePercent(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31FeeAmount(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Attempts(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Amount(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34Score(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35LimitAmount(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36Term(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Priority(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38RatePercent(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39FeeAmount(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Attempts(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Amount(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42Score(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43LimitAmount(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44Term(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Priority(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46RatePercent(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47FeeAmount(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Attempts(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Amount(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50Score(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51LimitAmount(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52Term(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Priority(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54RatePercent(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55FeeAmount(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Attempts(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Amount(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58Score(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59LimitAmount(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60Term(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Priority(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62RatePercent(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63FeeAmount(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Attempts(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Amount(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66Score(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67LimitAmount(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68Term(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Priority(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70RatePercent(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71FeeAmount(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Attempts(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Amount(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74Score(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75LimitAmount(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76Term(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Priority(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78RatePercent(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79FeeAmount(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Attempts(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Amount(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82Score(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83LimitAmount(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84Term(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Priority(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86RatePercent(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87FeeAmount(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Attempts(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Amount(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90Score(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91LimitAmount(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92Term(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Priority(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94RatePercent(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95FeeAmount(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Attempts(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Amount(retentionRule)) {
            problems.add("RETENT_97");
        }
        return problems;
    }

    /** RETENT_01: amount > 1000. */
    boolean rule1Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_02: score > 24. */
    boolean rule2Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 24;
    }

    /** RETENT_03: limitAmount < 5000. */
    boolean rule3LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_04: term < 29. */
    boolean rule4Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 29;
    }

    /** RETENT_05: priority < 33. */
    boolean rule5Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 33;
    }

    /** RETENT_06: ratePercent > 19.15. */
    boolean rule6RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("19.15")) > 0;
    }

    /** RETENT_07: feeAmount < 25000. */
    boolean rule7FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_08: attempts < 16. */
    boolean rule8Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 16;
    }

    /** RETENT_09: amount < 1000. */
    boolean rule9Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_10: score < 31. */
    boolean rule10Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 31;
    }

    /** RETENT_11: limitAmount >= 500. */
    boolean rule11LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_12: term >= 22. */
    boolean rule12Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 22;
    }

    /** RETENT_13: priority >= 3. */
    boolean rule13Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 3;
    }

    /** RETENT_14: ratePercent > 29.33. */
    boolean rule14RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("29.33")) > 0;
    }

    /** RETENT_15: feeAmount > 2500. */
    boolean rule15FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_16: attempts > 26. */
    boolean rule16Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 26;
    }

    /** RETENT_17: amount >= 25000. */
    boolean rule17Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_18: score > 33. */
    boolean rule18Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 33;
    }

    /** RETENT_19: limitAmount >= 2500. */
    boolean rule19LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_20: term >= 21. */
    boolean rule20Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 21;
    }

    /** RETENT_21: priority >= 14. */
    boolean rule21Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 14;
    }

    /** RETENT_22: ratePercent >= 23.14. */
    boolean rule22RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("23.14")) >= 0;
    }

    /** RETENT_23: feeAmount > 25000. */
    boolean rule23FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_24: attempts >= 39. */
    boolean rule24Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 39;
    }

    /** RETENT_25: amount > 10000. */
    boolean rule25Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_26: score > 17. */
    boolean rule26Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 17;
    }

    /** RETENT_27: limitAmount >= 5000. */
    boolean rule27LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_28: term < 30. */
    boolean rule28Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 30;
    }

    /** RETENT_29: priority < 33. */
    boolean rule29Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 33;
    }

    /** RETENT_30: ratePercent >= 2.09. */
    boolean rule30RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("2.09")) >= 0;
    }

    /** RETENT_31: feeAmount < 500. */
    boolean rule31FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_32: attempts < 11. */
    boolean rule32Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 11;
    }

    /** RETENT_33: amount >= 5000. */
    boolean rule33Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_34: score >= 36. */
    boolean rule34Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 36;
    }

    /** RETENT_35: limitAmount < 25000. */
    boolean rule35LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_36: term > 35. */
    boolean rule36Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 35;
    }

    /** RETENT_37: priority >= 30. */
    boolean rule37Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 30;
    }

    /** RETENT_38: ratePercent < 16.43. */
    boolean rule38RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("16.43")) < 0;
    }

    /** RETENT_39: feeAmount > 10000. */
    boolean rule39FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_40: attempts >= 28. */
    boolean rule40Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 28;
    }

    /** RETENT_41: amount < 25000. */
    boolean rule41Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_42: score >= 35. */
    boolean rule42Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 35;
    }

    /** RETENT_43: limitAmount > 1000. */
    boolean rule43LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_44: term < 23. */
    boolean rule44Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 23;
    }

    /** RETENT_45: priority < 26. */
    boolean rule45Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 26;
    }

    /** RETENT_46: ratePercent < 14.04. */
    boolean rule46RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("14.04")) < 0;
    }

    /** RETENT_47: feeAmount > 5000. */
    boolean rule47FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_48: attempts > 16. */
    boolean rule48Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 16;
    }

    /** RETENT_49: amount < 500. */
    boolean rule49Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_50: score < 14. */
    boolean rule50Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 14;
    }

    /** RETENT_51: limitAmount >= 5000. */
    boolean rule51LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_52: term > 8. */
    boolean rule52Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 8;
    }

    /** RETENT_53: priority >= 17. */
    boolean rule53Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 17;
    }

    /** RETENT_54: ratePercent > 17.54. */
    boolean rule54RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("17.54")) > 0;
    }

    /** RETENT_55: feeAmount > 1000. */
    boolean rule55FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_56: attempts > 33. */
    boolean rule56Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 33;
    }

    /** RETENT_57: amount < 250. */
    boolean rule57Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_58: score >= 30. */
    boolean rule58Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 30;
    }

    /** RETENT_59: limitAmount > 10000. */
    boolean rule59LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_60: term > 19. */
    boolean rule60Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 19;
    }

    /** RETENT_61: priority < 24. */
    boolean rule61Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 24;
    }

    /** RETENT_62: ratePercent >= 25.65. */
    boolean rule62RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.65")) >= 0;
    }

    /** RETENT_63: feeAmount < 500. */
    boolean rule63FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_64: attempts >= 5. */
    boolean rule64Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 5;
    }

    /** RETENT_65: amount >= 500. */
    boolean rule65Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_66: score > 12. */
    boolean rule66Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 12;
    }

    /** RETENT_67: limitAmount > 1000. */
    boolean rule67LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_68: term > 3. */
    boolean rule68Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 3;
    }

    /** RETENT_69: priority >= 21. */
    boolean rule69Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 21;
    }

    /** RETENT_70: ratePercent > 9.2. */
    boolean rule70RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.2")) > 0;
    }

    /** RETENT_71: feeAmount >= 2500. */
    boolean rule71FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_72: attempts >= 15. */
    boolean rule72Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 15;
    }

    /** RETENT_73: amount < 1000. */
    boolean rule73Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_74: score > 6. */
    boolean rule74Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 6;
    }

    /** RETENT_75: limitAmount < 5000. */
    boolean rule75LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_76: term > 30. */
    boolean rule76Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 30;
    }

    /** RETENT_77: priority >= 29. */
    boolean rule77Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 29;
    }

    /** RETENT_78: ratePercent < 15.35. */
    boolean rule78RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("15.35")) < 0;
    }

    /** RETENT_79: feeAmount < 500. */
    boolean rule79FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_80: attempts >= 35. */
    boolean rule80Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 35;
    }

    /** RETENT_81: amount < 500. */
    boolean rule81Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_82: score > 8. */
    boolean rule82Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 8;
    }

    /** RETENT_83: limitAmount >= 10000. */
    boolean rule83LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_84: term >= 40. */
    boolean rule84Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 40;
    }

    /** RETENT_85: priority >= 4. */
    boolean rule85Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 4;
    }

    /** RETENT_86: ratePercent >= 19.38. */
    boolean rule86RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("19.38")) >= 0;
    }

    /** RETENT_87: feeAmount < 250. */
    boolean rule87FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_88: attempts >= 36. */
    boolean rule88Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 36;
    }

    /** RETENT_89: amount >= 500. */
    boolean rule89Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_90: score >= 15. */
    boolean rule90Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 15;
    }

    /** RETENT_91: limitAmount >= 250. */
    boolean rule91LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_92: term >= 37. */
    boolean rule92Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 37;
    }

    /** RETENT_93: priority < 28. */
    boolean rule93Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 28;
    }

    /** RETENT_94: ratePercent > 22.62. */
    boolean rule94RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("22.62")) > 0;
    }

    /** RETENT_95: feeAmount < 250. */
    boolean rule95FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_96: attempts >= 13. */
    boolean rule96Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 13;
    }

    /** RETENT_97: amount >= 2500. */
    boolean rule97Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}
