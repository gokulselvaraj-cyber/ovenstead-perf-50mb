package com.ovenstead.documents.gateway4.service;

import com.ovenstead.documents.gateway4.domain.RetentionRule;
import com.ovenstead.documents.gateway4.repository.RetentionRuleRepository;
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
        if (rule1Attempts(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2FeeAmount(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3RatePercent(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4LimitAmount(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Priority(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Term(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7Amount(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Score(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Attempts(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10FeeAmount(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11RatePercent(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12LimitAmount(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Priority(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Term(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15Amount(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Score(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Attempts(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18FeeAmount(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19RatePercent(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20LimitAmount(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Priority(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22Term(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23Amount(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Score(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Attempts(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26FeeAmount(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27RatePercent(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28LimitAmount(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Priority(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30Term(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31Amount(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Score(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Attempts(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34FeeAmount(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35RatePercent(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36LimitAmount(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Priority(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38Term(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39Amount(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Score(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Attempts(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42FeeAmount(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43RatePercent(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44LimitAmount(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Priority(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46Term(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47Amount(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Score(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Attempts(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50FeeAmount(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51RatePercent(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52LimitAmount(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Priority(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54Term(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55Amount(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Score(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Attempts(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58FeeAmount(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59RatePercent(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60LimitAmount(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Priority(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62Term(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63Amount(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Score(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Attempts(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66FeeAmount(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67RatePercent(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68LimitAmount(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Priority(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70Term(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71Amount(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Score(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Attempts(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74FeeAmount(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75RatePercent(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76LimitAmount(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Priority(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78Term(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79Amount(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Score(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Attempts(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82FeeAmount(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83RatePercent(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84LimitAmount(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Priority(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86Term(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87Amount(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Score(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Attempts(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90FeeAmount(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91RatePercent(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92LimitAmount(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Priority(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94Term(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95Amount(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Score(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Attempts(retentionRule)) {
            problems.add("RETENT_97");
        }
        if (rule98FeeAmount(retentionRule)) {
            problems.add("RETENT_98");
        }
        return problems;
    }

    /** RETENT_01: attempts >= 33. */
    boolean rule1Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 33;
    }

    /** RETENT_02: feeAmount >= 10000. */
    boolean rule2FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_03: ratePercent >= 26.32. */
    boolean rule3RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("26.32")) >= 0;
    }

    /** RETENT_04: limitAmount >= 2500. */
    boolean rule4LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_05: priority < 35. */
    boolean rule5Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 35;
    }

    /** RETENT_06: term >= 15. */
    boolean rule6Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 15;
    }

    /** RETENT_07: amount > 2500. */
    boolean rule7Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_08: score >= 26. */
    boolean rule8Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 26;
    }

    /** RETENT_09: attempts < 25. */
    boolean rule9Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 25;
    }

    /** RETENT_10: feeAmount >= 250. */
    boolean rule10FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_11: ratePercent < 0.99. */
    boolean rule11RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("0.99")) < 0;
    }

    /** RETENT_12: limitAmount >= 10000. */
    boolean rule12LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_13: priority < 25. */
    boolean rule13Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 25;
    }

    /** RETENT_14: term >= 33. */
    boolean rule14Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 33;
    }

    /** RETENT_15: amount >= 500. */
    boolean rule15Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_16: score < 23. */
    boolean rule16Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 23;
    }

    /** RETENT_17: attempts < 8. */
    boolean rule17Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 8;
    }

    /** RETENT_18: feeAmount >= 5000. */
    boolean rule18FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_19: ratePercent >= 2.42. */
    boolean rule19RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("2.42")) >= 0;
    }

    /** RETENT_20: limitAmount > 1000. */
    boolean rule20LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_21: priority < 20. */
    boolean rule21Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 20;
    }

    /** RETENT_22: term >= 10. */
    boolean rule22Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 10;
    }

    /** RETENT_23: amount < 10000. */
    boolean rule23Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_24: score > 4. */
    boolean rule24Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 4;
    }

    /** RETENT_25: attempts > 26. */
    boolean rule25Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 26;
    }

    /** RETENT_26: feeAmount > 25000. */
    boolean rule26FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_27: ratePercent >= 16.8. */
    boolean rule27RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("16.8")) >= 0;
    }

    /** RETENT_28: limitAmount < 25000. */
    boolean rule28LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_29: priority < 15. */
    boolean rule29Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 15;
    }

    /** RETENT_30: term > 17. */
    boolean rule30Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 17;
    }

    /** RETENT_31: amount >= 5000. */
    boolean rule31Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_32: score >= 38. */
    boolean rule32Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 38;
    }

    /** RETENT_33: attempts >= 30. */
    boolean rule33Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 30;
    }

    /** RETENT_34: feeAmount > 5000. */
    boolean rule34FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_35: ratePercent < 9.03. */
    boolean rule35RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.03")) < 0;
    }

    /** RETENT_36: limitAmount < 10000. */
    boolean rule36LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_37: priority < 9. */
    boolean rule37Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 9;
    }

    /** RETENT_38: term >= 33. */
    boolean rule38Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 33;
    }

    /** RETENT_39: amount < 10000. */
    boolean rule39Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_40: score > 31. */
    boolean rule40Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 31;
    }

    /** RETENT_41: attempts < 2. */
    boolean rule41Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 2;
    }

    /** RETENT_42: feeAmount >= 500. */
    boolean rule42FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_43: ratePercent > 18.64. */
    boolean rule43RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("18.64")) > 0;
    }

    /** RETENT_44: limitAmount < 1000. */
    boolean rule44LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_45: priority >= 17. */
    boolean rule45Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 17;
    }

    /** RETENT_46: term < 10. */
    boolean rule46Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 10;
    }

    /** RETENT_47: amount < 500. */
    boolean rule47Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_48: score >= 26. */
    boolean rule48Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 26;
    }

    /** RETENT_49: attempts >= 12. */
    boolean rule49Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 12;
    }

    /** RETENT_50: feeAmount < 2500. */
    boolean rule50FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_51: ratePercent > 20.57. */
    boolean rule51RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("20.57")) > 0;
    }

    /** RETENT_52: limitAmount < 10000. */
    boolean rule52LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_53: priority >= 38. */
    boolean rule53Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 38;
    }

    /** RETENT_54: term > 12. */
    boolean rule54Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 12;
    }

    /** RETENT_55: amount >= 1000. */
    boolean rule55Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_56: score > 19. */
    boolean rule56Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 19;
    }

    /** RETENT_57: attempts >= 32. */
    boolean rule57Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 32;
    }

    /** RETENT_58: feeAmount >= 250. */
    boolean rule58FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_59: ratePercent < 16.54. */
    boolean rule59RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("16.54")) < 0;
    }

    /** RETENT_60: limitAmount >= 250. */
    boolean rule60LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_61: priority > 18. */
    boolean rule61Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 18;
    }

    /** RETENT_62: term > 14. */
    boolean rule62Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 14;
    }

    /** RETENT_63: amount >= 250. */
    boolean rule63Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_64: score > 35. */
    boolean rule64Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 35;
    }

    /** RETENT_65: attempts > 7. */
    boolean rule65Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 7;
    }

    /** RETENT_66: feeAmount > 5000. */
    boolean rule66FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_67: ratePercent >= 27.04. */
    boolean rule67RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("27.04")) >= 0;
    }

    /** RETENT_68: limitAmount < 5000. */
    boolean rule68LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_69: priority >= 4. */
    boolean rule69Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 4;
    }

    /** RETENT_70: term >= 31. */
    boolean rule70Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 31;
    }

    /** RETENT_71: amount < 5000. */
    boolean rule71Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_72: score >= 32. */
    boolean rule72Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 32;
    }

    /** RETENT_73: attempts > 11. */
    boolean rule73Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 11;
    }

    /** RETENT_74: feeAmount >= 25000. */
    boolean rule74FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_75: ratePercent < 1.45. */
    boolean rule75RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("1.45")) < 0;
    }

    /** RETENT_76: limitAmount < 1000. */
    boolean rule76LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_77: priority > 2. */
    boolean rule77Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 2;
    }

    /** RETENT_78: term >= 31. */
    boolean rule78Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 31;
    }

    /** RETENT_79: amount >= 1000. */
    boolean rule79Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_80: score < 18. */
    boolean rule80Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 18;
    }

    /** RETENT_81: attempts >= 32. */
    boolean rule81Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 32;
    }

    /** RETENT_82: feeAmount > 250. */
    boolean rule82FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_83: ratePercent < 27.94. */
    boolean rule83RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("27.94")) < 0;
    }

    /** RETENT_84: limitAmount > 500. */
    boolean rule84LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_85: priority >= 22. */
    boolean rule85Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 22;
    }

    /** RETENT_86: term < 27. */
    boolean rule86Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 27;
    }

    /** RETENT_87: amount < 500. */
    boolean rule87Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_88: score > 3. */
    boolean rule88Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 3;
    }

    /** RETENT_89: attempts < 11. */
    boolean rule89Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 11;
    }

    /** RETENT_90: feeAmount < 1000. */
    boolean rule90FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_91: ratePercent >= 11.95. */
    boolean rule91RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("11.95")) >= 0;
    }

    /** RETENT_92: limitAmount > 2500. */
    boolean rule92LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_93: priority < 28. */
    boolean rule93Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 28;
    }

    /** RETENT_94: term < 28. */
    boolean rule94Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 28;
    }

    /** RETENT_95: amount > 250. */
    boolean rule95Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_96: score < 11. */
    boolean rule96Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 11;
    }

    /** RETENT_97: attempts >= 15. */
    boolean rule97Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 15;
    }

    /** RETENT_98: feeAmount < 10000. */
    boolean rule98FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
