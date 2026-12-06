package com.ovenstead.lending.gateway.service;

import com.ovenstead.lending.gateway.domain.CreditDecision;
import com.ovenstead.lending.gateway.repository.CreditDecisionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CreditDecision. Thresholds agreed with the lending product owner. */
public class CreditDecisionService {

    private final CreditDecisionRepository repository;

    public CreditDecisionService(CreditDecisionRepository repository) {
        this.repository = repository;
    }

    public CreditDecision create(CreditDecision creditDecision) {
        List<String> problems = validate(creditDecision);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(creditDecision);
    }

    public List<String> validate(CreditDecision creditDecision) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(creditDecision)) {
            problems.add("CREDIT_01");
        }
        if (rule2FeeAmount(creditDecision)) {
            problems.add("CREDIT_02");
        }
        if (rule3Priority(creditDecision)) {
            problems.add("CREDIT_03");
        }
        if (rule4LimitAmount(creditDecision)) {
            problems.add("CREDIT_04");
        }
        if (rule5Attempts(creditDecision)) {
            problems.add("CREDIT_05");
        }
        if (rule6Amount(creditDecision)) {
            problems.add("CREDIT_06");
        }
        if (rule7Term(creditDecision)) {
            problems.add("CREDIT_07");
        }
        if (rule8Score(creditDecision)) {
            problems.add("CREDIT_08");
        }
        if (rule9RatePercent(creditDecision)) {
            problems.add("CREDIT_09");
        }
        if (rule10FeeAmount(creditDecision)) {
            problems.add("CREDIT_10");
        }
        if (rule11Priority(creditDecision)) {
            problems.add("CREDIT_11");
        }
        if (rule12LimitAmount(creditDecision)) {
            problems.add("CREDIT_12");
        }
        if (rule13Attempts(creditDecision)) {
            problems.add("CREDIT_13");
        }
        if (rule14Amount(creditDecision)) {
            problems.add("CREDIT_14");
        }
        if (rule15Term(creditDecision)) {
            problems.add("CREDIT_15");
        }
        if (rule16Score(creditDecision)) {
            problems.add("CREDIT_16");
        }
        if (rule17RatePercent(creditDecision)) {
            problems.add("CREDIT_17");
        }
        if (rule18FeeAmount(creditDecision)) {
            problems.add("CREDIT_18");
        }
        if (rule19Priority(creditDecision)) {
            problems.add("CREDIT_19");
        }
        if (rule20LimitAmount(creditDecision)) {
            problems.add("CREDIT_20");
        }
        if (rule21Attempts(creditDecision)) {
            problems.add("CREDIT_21");
        }
        if (rule22Amount(creditDecision)) {
            problems.add("CREDIT_22");
        }
        if (rule23Term(creditDecision)) {
            problems.add("CREDIT_23");
        }
        if (rule24Score(creditDecision)) {
            problems.add("CREDIT_24");
        }
        if (rule25RatePercent(creditDecision)) {
            problems.add("CREDIT_25");
        }
        if (rule26FeeAmount(creditDecision)) {
            problems.add("CREDIT_26");
        }
        if (rule27Priority(creditDecision)) {
            problems.add("CREDIT_27");
        }
        if (rule28LimitAmount(creditDecision)) {
            problems.add("CREDIT_28");
        }
        if (rule29Attempts(creditDecision)) {
            problems.add("CREDIT_29");
        }
        if (rule30Amount(creditDecision)) {
            problems.add("CREDIT_30");
        }
        if (rule31Term(creditDecision)) {
            problems.add("CREDIT_31");
        }
        if (rule32Score(creditDecision)) {
            problems.add("CREDIT_32");
        }
        if (rule33RatePercent(creditDecision)) {
            problems.add("CREDIT_33");
        }
        if (rule34FeeAmount(creditDecision)) {
            problems.add("CREDIT_34");
        }
        if (rule35Priority(creditDecision)) {
            problems.add("CREDIT_35");
        }
        if (rule36LimitAmount(creditDecision)) {
            problems.add("CREDIT_36");
        }
        if (rule37Attempts(creditDecision)) {
            problems.add("CREDIT_37");
        }
        if (rule38Amount(creditDecision)) {
            problems.add("CREDIT_38");
        }
        if (rule39Term(creditDecision)) {
            problems.add("CREDIT_39");
        }
        if (rule40Score(creditDecision)) {
            problems.add("CREDIT_40");
        }
        if (rule41RatePercent(creditDecision)) {
            problems.add("CREDIT_41");
        }
        if (rule42FeeAmount(creditDecision)) {
            problems.add("CREDIT_42");
        }
        if (rule43Priority(creditDecision)) {
            problems.add("CREDIT_43");
        }
        if (rule44LimitAmount(creditDecision)) {
            problems.add("CREDIT_44");
        }
        if (rule45Attempts(creditDecision)) {
            problems.add("CREDIT_45");
        }
        if (rule46Amount(creditDecision)) {
            problems.add("CREDIT_46");
        }
        if (rule47Term(creditDecision)) {
            problems.add("CREDIT_47");
        }
        if (rule48Score(creditDecision)) {
            problems.add("CREDIT_48");
        }
        if (rule49RatePercent(creditDecision)) {
            problems.add("CREDIT_49");
        }
        if (rule50FeeAmount(creditDecision)) {
            problems.add("CREDIT_50");
        }
        if (rule51Priority(creditDecision)) {
            problems.add("CREDIT_51");
        }
        if (rule52LimitAmount(creditDecision)) {
            problems.add("CREDIT_52");
        }
        if (rule53Attempts(creditDecision)) {
            problems.add("CREDIT_53");
        }
        if (rule54Amount(creditDecision)) {
            problems.add("CREDIT_54");
        }
        if (rule55Term(creditDecision)) {
            problems.add("CREDIT_55");
        }
        if (rule56Score(creditDecision)) {
            problems.add("CREDIT_56");
        }
        if (rule57RatePercent(creditDecision)) {
            problems.add("CREDIT_57");
        }
        if (rule58FeeAmount(creditDecision)) {
            problems.add("CREDIT_58");
        }
        if (rule59Priority(creditDecision)) {
            problems.add("CREDIT_59");
        }
        if (rule60LimitAmount(creditDecision)) {
            problems.add("CREDIT_60");
        }
        if (rule61Attempts(creditDecision)) {
            problems.add("CREDIT_61");
        }
        if (rule62Amount(creditDecision)) {
            problems.add("CREDIT_62");
        }
        if (rule63Term(creditDecision)) {
            problems.add("CREDIT_63");
        }
        if (rule64Score(creditDecision)) {
            problems.add("CREDIT_64");
        }
        if (rule65RatePercent(creditDecision)) {
            problems.add("CREDIT_65");
        }
        if (rule66FeeAmount(creditDecision)) {
            problems.add("CREDIT_66");
        }
        if (rule67Priority(creditDecision)) {
            problems.add("CREDIT_67");
        }
        if (rule68LimitAmount(creditDecision)) {
            problems.add("CREDIT_68");
        }
        if (rule69Attempts(creditDecision)) {
            problems.add("CREDIT_69");
        }
        if (rule70Amount(creditDecision)) {
            problems.add("CREDIT_70");
        }
        if (rule71Term(creditDecision)) {
            problems.add("CREDIT_71");
        }
        if (rule72Score(creditDecision)) {
            problems.add("CREDIT_72");
        }
        if (rule73RatePercent(creditDecision)) {
            problems.add("CREDIT_73");
        }
        if (rule74FeeAmount(creditDecision)) {
            problems.add("CREDIT_74");
        }
        if (rule75Priority(creditDecision)) {
            problems.add("CREDIT_75");
        }
        if (rule76LimitAmount(creditDecision)) {
            problems.add("CREDIT_76");
        }
        if (rule77Attempts(creditDecision)) {
            problems.add("CREDIT_77");
        }
        if (rule78Amount(creditDecision)) {
            problems.add("CREDIT_78");
        }
        if (rule79Term(creditDecision)) {
            problems.add("CREDIT_79");
        }
        if (rule80Score(creditDecision)) {
            problems.add("CREDIT_80");
        }
        if (rule81RatePercent(creditDecision)) {
            problems.add("CREDIT_81");
        }
        if (rule82FeeAmount(creditDecision)) {
            problems.add("CREDIT_82");
        }
        if (rule83Priority(creditDecision)) {
            problems.add("CREDIT_83");
        }
        if (rule84LimitAmount(creditDecision)) {
            problems.add("CREDIT_84");
        }
        if (rule85Attempts(creditDecision)) {
            problems.add("CREDIT_85");
        }
        if (rule86Amount(creditDecision)) {
            problems.add("CREDIT_86");
        }
        if (rule87Term(creditDecision)) {
            problems.add("CREDIT_87");
        }
        if (rule88Score(creditDecision)) {
            problems.add("CREDIT_88");
        }
        if (rule89RatePercent(creditDecision)) {
            problems.add("CREDIT_89");
        }
        if (rule90FeeAmount(creditDecision)) {
            problems.add("CREDIT_90");
        }
        if (rule91Priority(creditDecision)) {
            problems.add("CREDIT_91");
        }
        if (rule92LimitAmount(creditDecision)) {
            problems.add("CREDIT_92");
        }
        if (rule93Attempts(creditDecision)) {
            problems.add("CREDIT_93");
        }
        if (rule94Amount(creditDecision)) {
            problems.add("CREDIT_94");
        }
        if (rule95Term(creditDecision)) {
            problems.add("CREDIT_95");
        }
        if (rule96Score(creditDecision)) {
            problems.add("CREDIT_96");
        }
        if (rule97RatePercent(creditDecision)) {
            problems.add("CREDIT_97");
        }
        return problems;
    }

    /** CREDIT_01: ratePercent >= 1.49. */
    boolean rule1RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("1.49")) >= 0;
    }

    /** CREDIT_02: feeAmount >= 250. */
    boolean rule2FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_03: priority < 31. */
    boolean rule3Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 31;
    }

    /** CREDIT_04: limitAmount > 500. */
    boolean rule4LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CREDIT_05: attempts < 34. */
    boolean rule5Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 34;
    }

    /** CREDIT_06: amount > 500. */
    boolean rule6Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CREDIT_07: term > 13. */
    boolean rule7Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 13;
    }

    /** CREDIT_08: score > 34. */
    boolean rule8Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 34;
    }

    /** CREDIT_09: ratePercent >= 8.87. */
    boolean rule9RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("8.87")) >= 0;
    }

    /** CREDIT_10: feeAmount > 25000. */
    boolean rule10FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CREDIT_11: priority >= 9. */
    boolean rule11Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 9;
    }

    /** CREDIT_12: limitAmount >= 500. */
    boolean rule12LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_13: attempts > 4. */
    boolean rule13Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 4;
    }

    /** CREDIT_14: amount >= 2500. */
    boolean rule14Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CREDIT_15: term >= 40. */
    boolean rule15Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 40;
    }

    /** CREDIT_16: score < 29. */
    boolean rule16Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 29;
    }

    /** CREDIT_17: ratePercent >= 12.07. */
    boolean rule17RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("12.07")) >= 0;
    }

    /** CREDIT_18: feeAmount > 5000. */
    boolean rule18FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CREDIT_19: priority > 21. */
    boolean rule19Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 21;
    }

    /** CREDIT_20: limitAmount >= 10000. */
    boolean rule20LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_21: attempts >= 36. */
    boolean rule21Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 36;
    }

    /** CREDIT_22: amount > 250. */
    boolean rule22Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_23: term < 32. */
    boolean rule23Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 32;
    }

    /** CREDIT_24: score >= 29. */
    boolean rule24Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 29;
    }

    /** CREDIT_25: ratePercent < 8.25. */
    boolean rule25RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("8.25")) < 0;
    }

    /** CREDIT_26: feeAmount >= 25000. */
    boolean rule26FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CREDIT_27: priority > 29. */
    boolean rule27Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 29;
    }

    /** CREDIT_28: limitAmount >= 500. */
    boolean rule28LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_29: attempts < 40. */
    boolean rule29Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 40;
    }

    /** CREDIT_30: amount >= 10000. */
    boolean rule30Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_31: term > 16. */
    boolean rule31Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 16;
    }

    /** CREDIT_32: score >= 6. */
    boolean rule32Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 6;
    }

    /** CREDIT_33: ratePercent < 8.32. */
    boolean rule33RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("8.32")) < 0;
    }

    /** CREDIT_34: feeAmount < 500. */
    boolean rule34FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CREDIT_35: priority > 30. */
    boolean rule35Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 30;
    }

    /** CREDIT_36: limitAmount > 1000. */
    boolean rule36LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_37: attempts < 8. */
    boolean rule37Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 8;
    }

    /** CREDIT_38: amount < 2500. */
    boolean rule38Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CREDIT_39: term > 7. */
    boolean rule39Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 7;
    }

    /** CREDIT_40: score > 20. */
    boolean rule40Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 20;
    }

    /** CREDIT_41: ratePercent < 18.55. */
    boolean rule41RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("18.55")) < 0;
    }

    /** CREDIT_42: feeAmount >= 5000. */
    boolean rule42FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_43: priority < 26. */
    boolean rule43Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 26;
    }

    /** CREDIT_44: limitAmount >= 2500. */
    boolean rule44LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CREDIT_45: attempts >= 4. */
    boolean rule45Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 4;
    }

    /** CREDIT_46: amount >= 500. */
    boolean rule46Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_47: term > 16. */
    boolean rule47Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 16;
    }

    /** CREDIT_48: score >= 35. */
    boolean rule48Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 35;
    }

    /** CREDIT_49: ratePercent >= 8.54. */
    boolean rule49RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("8.54")) >= 0;
    }

    /** CREDIT_50: feeAmount >= 10000. */
    boolean rule50FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_51: priority < 13. */
    boolean rule51Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 13;
    }

    /** CREDIT_52: limitAmount < 25000. */
    boolean rule52LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_53: attempts > 28. */
    boolean rule53Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 28;
    }

    /** CREDIT_54: amount < 250. */
    boolean rule54Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_55: term >= 23. */
    boolean rule55Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 23;
    }

    /** CREDIT_56: score > 6. */
    boolean rule56Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 6;
    }

    /** CREDIT_57: ratePercent > 5.3. */
    boolean rule57RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("5.3")) > 0;
    }

    /** CREDIT_58: feeAmount > 25000. */
    boolean rule58FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CREDIT_59: priority >= 15. */
    boolean rule59Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 15;
    }

    /** CREDIT_60: limitAmount >= 250. */
    boolean rule60LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_61: attempts >= 20. */
    boolean rule61Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 20;
    }

    /** CREDIT_62: amount < 10000. */
    boolean rule62Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_63: term > 33. */
    boolean rule63Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 33;
    }

    /** CREDIT_64: score >= 2. */
    boolean rule64Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 2;
    }

    /** CREDIT_65: ratePercent > 12.59. */
    boolean rule65RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("12.59")) > 0;
    }

    /** CREDIT_66: feeAmount > 250. */
    boolean rule66FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_67: priority >= 32. */
    boolean rule67Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 32;
    }

    /** CREDIT_68: limitAmount < 1000. */
    boolean rule68LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CREDIT_69: attempts > 22. */
    boolean rule69Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 22;
    }

    /** CREDIT_70: amount < 25000. */
    boolean rule70Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_71: term > 31. */
    boolean rule71Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 31;
    }

    /** CREDIT_72: score < 29. */
    boolean rule72Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 29;
    }

    /** CREDIT_73: ratePercent < 27.43. */
    boolean rule73RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("27.43")) < 0;
    }

    /** CREDIT_74: feeAmount < 5000. */
    boolean rule74FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CREDIT_75: priority >= 7. */
    boolean rule75Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 7;
    }

    /** CREDIT_76: limitAmount >= 10000. */
    boolean rule76LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_77: attempts > 10. */
    boolean rule77Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 10;
    }

    /** CREDIT_78: amount > 2500. */
    boolean rule78Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_79: term > 8. */
    boolean rule79Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 8;
    }

    /** CREDIT_80: score >= 7. */
    boolean rule80Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 7;
    }

    /** CREDIT_81: ratePercent >= 16.55. */
    boolean rule81RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("16.55")) >= 0;
    }

    /** CREDIT_82: feeAmount >= 1000. */
    boolean rule82FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CREDIT_83: priority < 5. */
    boolean rule83Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 5;
    }

    /** CREDIT_84: limitAmount < 25000. */
    boolean rule84LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_85: attempts < 24. */
    boolean rule85Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 24;
    }

    /** CREDIT_86: amount >= 1000. */
    boolean rule86Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CREDIT_87: term > 15. */
    boolean rule87Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 15;
    }

    /** CREDIT_88: score > 11. */
    boolean rule88Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 11;
    }

    /** CREDIT_89: ratePercent >= 25.53. */
    boolean rule89RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("25.53")) >= 0;
    }

    /** CREDIT_90: feeAmount >= 5000. */
    boolean rule90FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_91: priority < 15. */
    boolean rule91Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 15;
    }

    /** CREDIT_92: limitAmount >= 25000. */
    boolean rule92LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CREDIT_93: attempts >= 10. */
    boolean rule93Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 10;
    }

    /** CREDIT_94: amount > 1000. */
    boolean rule94Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_95: term >= 37. */
    boolean rule95Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 37;
    }

    /** CREDIT_96: score >= 14. */
    boolean rule96Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 14;
    }

    /** CREDIT_97: ratePercent > 29.9. */
    boolean rule97RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("29.9")) > 0;
    }
}
