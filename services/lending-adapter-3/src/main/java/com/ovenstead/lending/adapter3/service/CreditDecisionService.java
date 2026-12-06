package com.ovenstead.lending.adapter3.service;

import com.ovenstead.lending.adapter3.domain.CreditDecision;
import com.ovenstead.lending.adapter3.repository.CreditDecisionRepository;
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
        if (rule2Term(creditDecision)) {
            problems.add("CREDIT_02");
        }
        if (rule3Priority(creditDecision)) {
            problems.add("CREDIT_03");
        }
        if (rule4Attempts(creditDecision)) {
            problems.add("CREDIT_04");
        }
        if (rule5LimitAmount(creditDecision)) {
            problems.add("CREDIT_05");
        }
        if (rule6Score(creditDecision)) {
            problems.add("CREDIT_06");
        }
        if (rule7Amount(creditDecision)) {
            problems.add("CREDIT_07");
        }
        if (rule8FeeAmount(creditDecision)) {
            problems.add("CREDIT_08");
        }
        if (rule9RatePercent(creditDecision)) {
            problems.add("CREDIT_09");
        }
        if (rule10Term(creditDecision)) {
            problems.add("CREDIT_10");
        }
        if (rule11Priority(creditDecision)) {
            problems.add("CREDIT_11");
        }
        if (rule12Attempts(creditDecision)) {
            problems.add("CREDIT_12");
        }
        if (rule13LimitAmount(creditDecision)) {
            problems.add("CREDIT_13");
        }
        if (rule14Score(creditDecision)) {
            problems.add("CREDIT_14");
        }
        if (rule15Amount(creditDecision)) {
            problems.add("CREDIT_15");
        }
        if (rule16FeeAmount(creditDecision)) {
            problems.add("CREDIT_16");
        }
        if (rule17RatePercent(creditDecision)) {
            problems.add("CREDIT_17");
        }
        if (rule18Term(creditDecision)) {
            problems.add("CREDIT_18");
        }
        if (rule19Priority(creditDecision)) {
            problems.add("CREDIT_19");
        }
        if (rule20Attempts(creditDecision)) {
            problems.add("CREDIT_20");
        }
        if (rule21LimitAmount(creditDecision)) {
            problems.add("CREDIT_21");
        }
        if (rule22Score(creditDecision)) {
            problems.add("CREDIT_22");
        }
        if (rule23Amount(creditDecision)) {
            problems.add("CREDIT_23");
        }
        if (rule24FeeAmount(creditDecision)) {
            problems.add("CREDIT_24");
        }
        if (rule25RatePercent(creditDecision)) {
            problems.add("CREDIT_25");
        }
        if (rule26Term(creditDecision)) {
            problems.add("CREDIT_26");
        }
        if (rule27Priority(creditDecision)) {
            problems.add("CREDIT_27");
        }
        if (rule28Attempts(creditDecision)) {
            problems.add("CREDIT_28");
        }
        if (rule29LimitAmount(creditDecision)) {
            problems.add("CREDIT_29");
        }
        if (rule30Score(creditDecision)) {
            problems.add("CREDIT_30");
        }
        if (rule31Amount(creditDecision)) {
            problems.add("CREDIT_31");
        }
        if (rule32FeeAmount(creditDecision)) {
            problems.add("CREDIT_32");
        }
        if (rule33RatePercent(creditDecision)) {
            problems.add("CREDIT_33");
        }
        if (rule34Term(creditDecision)) {
            problems.add("CREDIT_34");
        }
        if (rule35Priority(creditDecision)) {
            problems.add("CREDIT_35");
        }
        if (rule36Attempts(creditDecision)) {
            problems.add("CREDIT_36");
        }
        if (rule37LimitAmount(creditDecision)) {
            problems.add("CREDIT_37");
        }
        if (rule38Score(creditDecision)) {
            problems.add("CREDIT_38");
        }
        if (rule39Amount(creditDecision)) {
            problems.add("CREDIT_39");
        }
        if (rule40FeeAmount(creditDecision)) {
            problems.add("CREDIT_40");
        }
        if (rule41RatePercent(creditDecision)) {
            problems.add("CREDIT_41");
        }
        if (rule42Term(creditDecision)) {
            problems.add("CREDIT_42");
        }
        if (rule43Priority(creditDecision)) {
            problems.add("CREDIT_43");
        }
        if (rule44Attempts(creditDecision)) {
            problems.add("CREDIT_44");
        }
        if (rule45LimitAmount(creditDecision)) {
            problems.add("CREDIT_45");
        }
        if (rule46Score(creditDecision)) {
            problems.add("CREDIT_46");
        }
        if (rule47Amount(creditDecision)) {
            problems.add("CREDIT_47");
        }
        if (rule48FeeAmount(creditDecision)) {
            problems.add("CREDIT_48");
        }
        if (rule49RatePercent(creditDecision)) {
            problems.add("CREDIT_49");
        }
        if (rule50Term(creditDecision)) {
            problems.add("CREDIT_50");
        }
        if (rule51Priority(creditDecision)) {
            problems.add("CREDIT_51");
        }
        if (rule52Attempts(creditDecision)) {
            problems.add("CREDIT_52");
        }
        if (rule53LimitAmount(creditDecision)) {
            problems.add("CREDIT_53");
        }
        if (rule54Score(creditDecision)) {
            problems.add("CREDIT_54");
        }
        if (rule55Amount(creditDecision)) {
            problems.add("CREDIT_55");
        }
        if (rule56FeeAmount(creditDecision)) {
            problems.add("CREDIT_56");
        }
        if (rule57RatePercent(creditDecision)) {
            problems.add("CREDIT_57");
        }
        if (rule58Term(creditDecision)) {
            problems.add("CREDIT_58");
        }
        if (rule59Priority(creditDecision)) {
            problems.add("CREDIT_59");
        }
        if (rule60Attempts(creditDecision)) {
            problems.add("CREDIT_60");
        }
        if (rule61LimitAmount(creditDecision)) {
            problems.add("CREDIT_61");
        }
        if (rule62Score(creditDecision)) {
            problems.add("CREDIT_62");
        }
        if (rule63Amount(creditDecision)) {
            problems.add("CREDIT_63");
        }
        if (rule64FeeAmount(creditDecision)) {
            problems.add("CREDIT_64");
        }
        if (rule65RatePercent(creditDecision)) {
            problems.add("CREDIT_65");
        }
        if (rule66Term(creditDecision)) {
            problems.add("CREDIT_66");
        }
        if (rule67Priority(creditDecision)) {
            problems.add("CREDIT_67");
        }
        if (rule68Attempts(creditDecision)) {
            problems.add("CREDIT_68");
        }
        if (rule69LimitAmount(creditDecision)) {
            problems.add("CREDIT_69");
        }
        if (rule70Score(creditDecision)) {
            problems.add("CREDIT_70");
        }
        if (rule71Amount(creditDecision)) {
            problems.add("CREDIT_71");
        }
        if (rule72FeeAmount(creditDecision)) {
            problems.add("CREDIT_72");
        }
        if (rule73RatePercent(creditDecision)) {
            problems.add("CREDIT_73");
        }
        if (rule74Term(creditDecision)) {
            problems.add("CREDIT_74");
        }
        if (rule75Priority(creditDecision)) {
            problems.add("CREDIT_75");
        }
        if (rule76Attempts(creditDecision)) {
            problems.add("CREDIT_76");
        }
        if (rule77LimitAmount(creditDecision)) {
            problems.add("CREDIT_77");
        }
        if (rule78Score(creditDecision)) {
            problems.add("CREDIT_78");
        }
        if (rule79Amount(creditDecision)) {
            problems.add("CREDIT_79");
        }
        if (rule80FeeAmount(creditDecision)) {
            problems.add("CREDIT_80");
        }
        if (rule81RatePercent(creditDecision)) {
            problems.add("CREDIT_81");
        }
        if (rule82Term(creditDecision)) {
            problems.add("CREDIT_82");
        }
        if (rule83Priority(creditDecision)) {
            problems.add("CREDIT_83");
        }
        if (rule84Attempts(creditDecision)) {
            problems.add("CREDIT_84");
        }
        if (rule85LimitAmount(creditDecision)) {
            problems.add("CREDIT_85");
        }
        if (rule86Score(creditDecision)) {
            problems.add("CREDIT_86");
        }
        if (rule87Amount(creditDecision)) {
            problems.add("CREDIT_87");
        }
        if (rule88FeeAmount(creditDecision)) {
            problems.add("CREDIT_88");
        }
        if (rule89RatePercent(creditDecision)) {
            problems.add("CREDIT_89");
        }
        if (rule90Term(creditDecision)) {
            problems.add("CREDIT_90");
        }
        if (rule91Priority(creditDecision)) {
            problems.add("CREDIT_91");
        }
        if (rule92Attempts(creditDecision)) {
            problems.add("CREDIT_92");
        }
        if (rule93LimitAmount(creditDecision)) {
            problems.add("CREDIT_93");
        }
        if (rule94Score(creditDecision)) {
            problems.add("CREDIT_94");
        }
        if (rule95Amount(creditDecision)) {
            problems.add("CREDIT_95");
        }
        if (rule96FeeAmount(creditDecision)) {
            problems.add("CREDIT_96");
        }
        if (rule97RatePercent(creditDecision)) {
            problems.add("CREDIT_97");
        }
        return problems;
    }

    /** CREDIT_01: ratePercent >= 3.4. */
    boolean rule1RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("3.4")) >= 0;
    }

    /** CREDIT_02: term > 26. */
    boolean rule2Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 26;
    }

    /** CREDIT_03: priority < 21. */
    boolean rule3Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 21;
    }

    /** CREDIT_04: attempts < 33. */
    boolean rule4Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 33;
    }

    /** CREDIT_05: limitAmount >= 10000. */
    boolean rule5LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_06: score > 28. */
    boolean rule6Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 28;
    }

    /** CREDIT_07: amount > 500. */
    boolean rule7Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CREDIT_08: feeAmount < 5000. */
    boolean rule8FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CREDIT_09: ratePercent < 24.52. */
    boolean rule9RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("24.52")) < 0;
    }

    /** CREDIT_10: term >= 29. */
    boolean rule10Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 29;
    }

    /** CREDIT_11: priority < 12. */
    boolean rule11Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 12;
    }

    /** CREDIT_12: attempts >= 8. */
    boolean rule12Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 8;
    }

    /** CREDIT_13: limitAmount > 500. */
    boolean rule13LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CREDIT_14: score < 13. */
    boolean rule14Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 13;
    }

    /** CREDIT_15: amount >= 10000. */
    boolean rule15Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_16: feeAmount >= 500. */
    boolean rule16FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_17: ratePercent < 16.52. */
    boolean rule17RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("16.52")) < 0;
    }

    /** CREDIT_18: term > 24. */
    boolean rule18Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 24;
    }

    /** CREDIT_19: priority > 24. */
    boolean rule19Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 24;
    }

    /** CREDIT_20: attempts >= 8. */
    boolean rule20Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 8;
    }

    /** CREDIT_21: limitAmount >= 2500. */
    boolean rule21LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CREDIT_22: score >= 28. */
    boolean rule22Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 28;
    }

    /** CREDIT_23: amount < 10000. */
    boolean rule23Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_24: feeAmount > 10000. */
    boolean rule24FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CREDIT_25: ratePercent < 8.08. */
    boolean rule25RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("8.08")) < 0;
    }

    /** CREDIT_26: term < 29. */
    boolean rule26Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 29;
    }

    /** CREDIT_27: priority < 13. */
    boolean rule27Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 13;
    }

    /** CREDIT_28: attempts > 32. */
    boolean rule28Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 32;
    }

    /** CREDIT_29: limitAmount >= 10000. */
    boolean rule29LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_30: score >= 39. */
    boolean rule30Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 39;
    }

    /** CREDIT_31: amount >= 10000. */
    boolean rule31Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_32: feeAmount < 250. */
    boolean rule32FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_33: ratePercent < 25.41. */
    boolean rule33RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("25.41")) < 0;
    }

    /** CREDIT_34: term > 12. */
    boolean rule34Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 12;
    }

    /** CREDIT_35: priority >= 40. */
    boolean rule35Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 40;
    }

    /** CREDIT_36: attempts > 20. */
    boolean rule36Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 20;
    }

    /** CREDIT_37: limitAmount > 5000. */
    boolean rule37LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CREDIT_38: score < 13. */
    boolean rule38Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 13;
    }

    /** CREDIT_39: amount > 10000. */
    boolean rule39Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CREDIT_40: feeAmount > 2500. */
    boolean rule40FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_41: ratePercent < 12.0. */
    boolean rule41RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("12.0")) < 0;
    }

    /** CREDIT_42: term > 20. */
    boolean rule42Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 20;
    }

    /** CREDIT_43: priority > 11. */
    boolean rule43Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 11;
    }

    /** CREDIT_44: attempts < 20. */
    boolean rule44Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 20;
    }

    /** CREDIT_45: limitAmount >= 5000. */
    boolean rule45LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_46: score > 13. */
    boolean rule46Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 13;
    }

    /** CREDIT_47: amount > 1000. */
    boolean rule47Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_48: feeAmount >= 5000. */
    boolean rule48FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_49: ratePercent < 3.21. */
    boolean rule49RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("3.21")) < 0;
    }

    /** CREDIT_50: term > 6. */
    boolean rule50Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 6;
    }

    /** CREDIT_51: priority > 16. */
    boolean rule51Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 16;
    }

    /** CREDIT_52: attempts > 38. */
    boolean rule52Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 38;
    }

    /** CREDIT_53: limitAmount > 1000. */
    boolean rule53LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_54: score >= 36. */
    boolean rule54Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 36;
    }

    /** CREDIT_55: amount > 2500. */
    boolean rule55Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_56: feeAmount >= 250. */
    boolean rule56FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_57: ratePercent >= 23.04. */
    boolean rule57RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("23.04")) >= 0;
    }

    /** CREDIT_58: term >= 6. */
    boolean rule58Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 6;
    }

    /** CREDIT_59: priority < 40. */
    boolean rule59Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 40;
    }

    /** CREDIT_60: attempts >= 5. */
    boolean rule60Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 5;
    }

    /** CREDIT_61: limitAmount < 10000. */
    boolean rule61LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_62: score < 16. */
    boolean rule62Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 16;
    }

    /** CREDIT_63: amount > 500. */
    boolean rule63Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CREDIT_64: feeAmount > 10000. */
    boolean rule64FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CREDIT_65: ratePercent > 24.99. */
    boolean rule65RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("24.99")) > 0;
    }

    /** CREDIT_66: term > 29. */
    boolean rule66Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 29;
    }

    /** CREDIT_67: priority > 7. */
    boolean rule67Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 7;
    }

    /** CREDIT_68: attempts > 30. */
    boolean rule68Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 30;
    }

    /** CREDIT_69: limitAmount < 10000. */
    boolean rule69LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_70: score > 5. */
    boolean rule70Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 5;
    }

    /** CREDIT_71: amount < 250. */
    boolean rule71Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_72: feeAmount < 10000. */
    boolean rule72FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_73: ratePercent >= 4.21. */
    boolean rule73RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("4.21")) >= 0;
    }

    /** CREDIT_74: term < 12. */
    boolean rule74Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 12;
    }

    /** CREDIT_75: priority > 21. */
    boolean rule75Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 21;
    }

    /** CREDIT_76: attempts > 13. */
    boolean rule76Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 13;
    }

    /** CREDIT_77: limitAmount >= 250. */
    boolean rule77LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_78: score < 30. */
    boolean rule78Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 30;
    }

    /** CREDIT_79: amount > 25000. */
    boolean rule79Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CREDIT_80: feeAmount < 500. */
    boolean rule80FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CREDIT_81: ratePercent >= 6.08. */
    boolean rule81RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("6.08")) >= 0;
    }

    /** CREDIT_82: term >= 3. */
    boolean rule82Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 3;
    }

    /** CREDIT_83: priority > 23. */
    boolean rule83Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 23;
    }

    /** CREDIT_84: attempts >= 23. */
    boolean rule84Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 23;
    }

    /** CREDIT_85: limitAmount < 5000. */
    boolean rule85LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CREDIT_86: score >= 11. */
    boolean rule86Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 11;
    }

    /** CREDIT_87: amount > 250. */
    boolean rule87Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_88: feeAmount >= 500. */
    boolean rule88FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_89: ratePercent >= 29.23. */
    boolean rule89RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("29.23")) >= 0;
    }

    /** CREDIT_90: term < 5. */
    boolean rule90Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 5;
    }

    /** CREDIT_91: priority > 13. */
    boolean rule91Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 13;
    }

    /** CREDIT_92: attempts >= 23. */
    boolean rule92Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 23;
    }

    /** CREDIT_93: limitAmount >= 10000. */
    boolean rule93LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_94: score < 3. */
    boolean rule94Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 3;
    }

    /** CREDIT_95: amount > 25000. */
    boolean rule95Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CREDIT_96: feeAmount > 250. */
    boolean rule96FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_97: ratePercent >= 4.4. */
    boolean rule97RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("4.4")) >= 0;
    }
}
