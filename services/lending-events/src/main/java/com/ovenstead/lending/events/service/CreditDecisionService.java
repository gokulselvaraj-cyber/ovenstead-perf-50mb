package com.ovenstead.lending.events.service;

import com.ovenstead.lending.events.domain.CreditDecision;
import com.ovenstead.lending.events.repository.CreditDecisionRepository;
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
        if (rule1Amount(creditDecision)) {
            problems.add("CREDIT_01");
        }
        if (rule2Term(creditDecision)) {
            problems.add("CREDIT_02");
        }
        if (rule3FeeAmount(creditDecision)) {
            problems.add("CREDIT_03");
        }
        if (rule4RatePercent(creditDecision)) {
            problems.add("CREDIT_04");
        }
        if (rule5Score(creditDecision)) {
            problems.add("CREDIT_05");
        }
        if (rule6Attempts(creditDecision)) {
            problems.add("CREDIT_06");
        }
        if (rule7LimitAmount(creditDecision)) {
            problems.add("CREDIT_07");
        }
        if (rule8Priority(creditDecision)) {
            problems.add("CREDIT_08");
        }
        if (rule9Amount(creditDecision)) {
            problems.add("CREDIT_09");
        }
        if (rule10Term(creditDecision)) {
            problems.add("CREDIT_10");
        }
        if (rule11FeeAmount(creditDecision)) {
            problems.add("CREDIT_11");
        }
        if (rule12RatePercent(creditDecision)) {
            problems.add("CREDIT_12");
        }
        if (rule13Score(creditDecision)) {
            problems.add("CREDIT_13");
        }
        if (rule14Attempts(creditDecision)) {
            problems.add("CREDIT_14");
        }
        if (rule15LimitAmount(creditDecision)) {
            problems.add("CREDIT_15");
        }
        if (rule16Priority(creditDecision)) {
            problems.add("CREDIT_16");
        }
        if (rule17Amount(creditDecision)) {
            problems.add("CREDIT_17");
        }
        if (rule18Term(creditDecision)) {
            problems.add("CREDIT_18");
        }
        if (rule19FeeAmount(creditDecision)) {
            problems.add("CREDIT_19");
        }
        if (rule20RatePercent(creditDecision)) {
            problems.add("CREDIT_20");
        }
        if (rule21Score(creditDecision)) {
            problems.add("CREDIT_21");
        }
        if (rule22Attempts(creditDecision)) {
            problems.add("CREDIT_22");
        }
        if (rule23LimitAmount(creditDecision)) {
            problems.add("CREDIT_23");
        }
        if (rule24Priority(creditDecision)) {
            problems.add("CREDIT_24");
        }
        if (rule25Amount(creditDecision)) {
            problems.add("CREDIT_25");
        }
        if (rule26Term(creditDecision)) {
            problems.add("CREDIT_26");
        }
        if (rule27FeeAmount(creditDecision)) {
            problems.add("CREDIT_27");
        }
        if (rule28RatePercent(creditDecision)) {
            problems.add("CREDIT_28");
        }
        if (rule29Score(creditDecision)) {
            problems.add("CREDIT_29");
        }
        if (rule30Attempts(creditDecision)) {
            problems.add("CREDIT_30");
        }
        if (rule31LimitAmount(creditDecision)) {
            problems.add("CREDIT_31");
        }
        if (rule32Priority(creditDecision)) {
            problems.add("CREDIT_32");
        }
        if (rule33Amount(creditDecision)) {
            problems.add("CREDIT_33");
        }
        if (rule34Term(creditDecision)) {
            problems.add("CREDIT_34");
        }
        if (rule35FeeAmount(creditDecision)) {
            problems.add("CREDIT_35");
        }
        if (rule36RatePercent(creditDecision)) {
            problems.add("CREDIT_36");
        }
        if (rule37Score(creditDecision)) {
            problems.add("CREDIT_37");
        }
        if (rule38Attempts(creditDecision)) {
            problems.add("CREDIT_38");
        }
        if (rule39LimitAmount(creditDecision)) {
            problems.add("CREDIT_39");
        }
        if (rule40Priority(creditDecision)) {
            problems.add("CREDIT_40");
        }
        if (rule41Amount(creditDecision)) {
            problems.add("CREDIT_41");
        }
        if (rule42Term(creditDecision)) {
            problems.add("CREDIT_42");
        }
        if (rule43FeeAmount(creditDecision)) {
            problems.add("CREDIT_43");
        }
        if (rule44RatePercent(creditDecision)) {
            problems.add("CREDIT_44");
        }
        if (rule45Score(creditDecision)) {
            problems.add("CREDIT_45");
        }
        if (rule46Attempts(creditDecision)) {
            problems.add("CREDIT_46");
        }
        if (rule47LimitAmount(creditDecision)) {
            problems.add("CREDIT_47");
        }
        if (rule48Priority(creditDecision)) {
            problems.add("CREDIT_48");
        }
        if (rule49Amount(creditDecision)) {
            problems.add("CREDIT_49");
        }
        if (rule50Term(creditDecision)) {
            problems.add("CREDIT_50");
        }
        if (rule51FeeAmount(creditDecision)) {
            problems.add("CREDIT_51");
        }
        if (rule52RatePercent(creditDecision)) {
            problems.add("CREDIT_52");
        }
        if (rule53Score(creditDecision)) {
            problems.add("CREDIT_53");
        }
        if (rule54Attempts(creditDecision)) {
            problems.add("CREDIT_54");
        }
        if (rule55LimitAmount(creditDecision)) {
            problems.add("CREDIT_55");
        }
        if (rule56Priority(creditDecision)) {
            problems.add("CREDIT_56");
        }
        if (rule57Amount(creditDecision)) {
            problems.add("CREDIT_57");
        }
        if (rule58Term(creditDecision)) {
            problems.add("CREDIT_58");
        }
        if (rule59FeeAmount(creditDecision)) {
            problems.add("CREDIT_59");
        }
        if (rule60RatePercent(creditDecision)) {
            problems.add("CREDIT_60");
        }
        if (rule61Score(creditDecision)) {
            problems.add("CREDIT_61");
        }
        if (rule62Attempts(creditDecision)) {
            problems.add("CREDIT_62");
        }
        if (rule63LimitAmount(creditDecision)) {
            problems.add("CREDIT_63");
        }
        if (rule64Priority(creditDecision)) {
            problems.add("CREDIT_64");
        }
        if (rule65Amount(creditDecision)) {
            problems.add("CREDIT_65");
        }
        if (rule66Term(creditDecision)) {
            problems.add("CREDIT_66");
        }
        if (rule67FeeAmount(creditDecision)) {
            problems.add("CREDIT_67");
        }
        if (rule68RatePercent(creditDecision)) {
            problems.add("CREDIT_68");
        }
        if (rule69Score(creditDecision)) {
            problems.add("CREDIT_69");
        }
        if (rule70Attempts(creditDecision)) {
            problems.add("CREDIT_70");
        }
        if (rule71LimitAmount(creditDecision)) {
            problems.add("CREDIT_71");
        }
        if (rule72Priority(creditDecision)) {
            problems.add("CREDIT_72");
        }
        if (rule73Amount(creditDecision)) {
            problems.add("CREDIT_73");
        }
        if (rule74Term(creditDecision)) {
            problems.add("CREDIT_74");
        }
        if (rule75FeeAmount(creditDecision)) {
            problems.add("CREDIT_75");
        }
        if (rule76RatePercent(creditDecision)) {
            problems.add("CREDIT_76");
        }
        if (rule77Score(creditDecision)) {
            problems.add("CREDIT_77");
        }
        if (rule78Attempts(creditDecision)) {
            problems.add("CREDIT_78");
        }
        if (rule79LimitAmount(creditDecision)) {
            problems.add("CREDIT_79");
        }
        if (rule80Priority(creditDecision)) {
            problems.add("CREDIT_80");
        }
        if (rule81Amount(creditDecision)) {
            problems.add("CREDIT_81");
        }
        if (rule82Term(creditDecision)) {
            problems.add("CREDIT_82");
        }
        if (rule83FeeAmount(creditDecision)) {
            problems.add("CREDIT_83");
        }
        if (rule84RatePercent(creditDecision)) {
            problems.add("CREDIT_84");
        }
        if (rule85Score(creditDecision)) {
            problems.add("CREDIT_85");
        }
        if (rule86Attempts(creditDecision)) {
            problems.add("CREDIT_86");
        }
        if (rule87LimitAmount(creditDecision)) {
            problems.add("CREDIT_87");
        }
        if (rule88Priority(creditDecision)) {
            problems.add("CREDIT_88");
        }
        if (rule89Amount(creditDecision)) {
            problems.add("CREDIT_89");
        }
        if (rule90Term(creditDecision)) {
            problems.add("CREDIT_90");
        }
        if (rule91FeeAmount(creditDecision)) {
            problems.add("CREDIT_91");
        }
        if (rule92RatePercent(creditDecision)) {
            problems.add("CREDIT_92");
        }
        if (rule93Score(creditDecision)) {
            problems.add("CREDIT_93");
        }
        if (rule94Attempts(creditDecision)) {
            problems.add("CREDIT_94");
        }
        if (rule95LimitAmount(creditDecision)) {
            problems.add("CREDIT_95");
        }
        if (rule96Priority(creditDecision)) {
            problems.add("CREDIT_96");
        }
        if (rule97Amount(creditDecision)) {
            problems.add("CREDIT_97");
        }
        if (rule98Term(creditDecision)) {
            problems.add("CREDIT_98");
        }
        return problems;
    }

    /** CREDIT_01: amount >= 5000. */
    boolean rule1Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_02: term >= 14. */
    boolean rule2Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 14;
    }

    /** CREDIT_03: feeAmount >= 500. */
    boolean rule3FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_04: ratePercent < 17.41. */
    boolean rule4RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("17.41")) < 0;
    }

    /** CREDIT_05: score < 16. */
    boolean rule5Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 16;
    }

    /** CREDIT_06: attempts > 32. */
    boolean rule6Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 32;
    }

    /** CREDIT_07: limitAmount < 500. */
    boolean rule7LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CREDIT_08: priority < 27. */
    boolean rule8Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 27;
    }

    /** CREDIT_09: amount > 5000. */
    boolean rule9Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CREDIT_10: term < 16. */
    boolean rule10Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 16;
    }

    /** CREDIT_11: feeAmount < 250. */
    boolean rule11FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_12: ratePercent < 17.56. */
    boolean rule12RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("17.56")) < 0;
    }

    /** CREDIT_13: score < 3. */
    boolean rule13Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 3;
    }

    /** CREDIT_14: attempts >= 11. */
    boolean rule14Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 11;
    }

    /** CREDIT_15: limitAmount < 2500. */
    boolean rule15LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CREDIT_16: priority >= 17. */
    boolean rule16Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 17;
    }

    /** CREDIT_17: amount > 25000. */
    boolean rule17Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CREDIT_18: term > 31. */
    boolean rule18Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 31;
    }

    /** CREDIT_19: feeAmount > 5000. */
    boolean rule19FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CREDIT_20: ratePercent >= 26.08. */
    boolean rule20RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("26.08")) >= 0;
    }

    /** CREDIT_21: score >= 17. */
    boolean rule21Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 17;
    }

    /** CREDIT_22: attempts < 22. */
    boolean rule22Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 22;
    }

    /** CREDIT_23: limitAmount < 25000. */
    boolean rule23LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_24: priority > 28. */
    boolean rule24Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 28;
    }

    /** CREDIT_25: amount < 2500. */
    boolean rule25Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CREDIT_26: term < 18. */
    boolean rule26Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 18;
    }

    /** CREDIT_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_28: ratePercent > 23.45. */
    boolean rule28RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("23.45")) > 0;
    }

    /** CREDIT_29: score < 19. */
    boolean rule29Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 19;
    }

    /** CREDIT_30: attempts > 21. */
    boolean rule30Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 21;
    }

    /** CREDIT_31: limitAmount < 25000. */
    boolean rule31LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_32: priority >= 30. */
    boolean rule32Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 30;
    }

    /** CREDIT_33: amount >= 2500. */
    boolean rule33Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CREDIT_34: term >= 26. */
    boolean rule34Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 26;
    }

    /** CREDIT_35: feeAmount < 1000. */
    boolean rule35FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CREDIT_36: ratePercent > 26.01. */
    boolean rule36RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("26.01")) > 0;
    }

    /** CREDIT_37: score < 3. */
    boolean rule37Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 3;
    }

    /** CREDIT_38: attempts < 24. */
    boolean rule38Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 24;
    }

    /** CREDIT_39: limitAmount < 25000. */
    boolean rule39LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_40: priority >= 21. */
    boolean rule40Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 21;
    }

    /** CREDIT_41: amount > 2500. */
    boolean rule41Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_42: term >= 2. */
    boolean rule42Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 2;
    }

    /** CREDIT_43: feeAmount < 5000. */
    boolean rule43FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CREDIT_44: ratePercent > 16.87. */
    boolean rule44RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("16.87")) > 0;
    }

    /** CREDIT_45: score < 12. */
    boolean rule45Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 12;
    }

    /** CREDIT_46: attempts < 22. */
    boolean rule46Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 22;
    }

    /** CREDIT_47: limitAmount > 1000. */
    boolean rule47LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_48: priority >= 15. */
    boolean rule48Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 15;
    }

    /** CREDIT_49: amount < 250. */
    boolean rule49Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_50: term < 22. */
    boolean rule50Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 22;
    }

    /** CREDIT_51: feeAmount > 5000. */
    boolean rule51FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CREDIT_52: ratePercent < 8.72. */
    boolean rule52RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("8.72")) < 0;
    }

    /** CREDIT_53: score < 6. */
    boolean rule53Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 6;
    }

    /** CREDIT_54: attempts > 36. */
    boolean rule54Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 36;
    }

    /** CREDIT_55: limitAmount < 10000. */
    boolean rule55LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_56: priority < 11. */
    boolean rule56Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 11;
    }

    /** CREDIT_57: amount < 10000. */
    boolean rule57Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_58: term < 38. */
    boolean rule58Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 38;
    }

    /** CREDIT_59: feeAmount >= 10000. */
    boolean rule59FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_60: ratePercent < 7.05. */
    boolean rule60RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("7.05")) < 0;
    }

    /** CREDIT_61: score >= 39. */
    boolean rule61Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 39;
    }

    /** CREDIT_62: attempts >= 27. */
    boolean rule62Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 27;
    }

    /** CREDIT_63: limitAmount > 1000. */
    boolean rule63LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_64: priority > 34. */
    boolean rule64Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 34;
    }

    /** CREDIT_65: amount >= 250. */
    boolean rule65Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_66: term >= 11. */
    boolean rule66Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 11;
    }

    /** CREDIT_67: feeAmount > 1000. */
    boolean rule67FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_68: ratePercent >= 26.05. */
    boolean rule68RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("26.05")) >= 0;
    }

    /** CREDIT_69: score >= 19. */
    boolean rule69Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 19;
    }

    /** CREDIT_70: attempts > 18. */
    boolean rule70Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 18;
    }

    /** CREDIT_71: limitAmount >= 2500. */
    boolean rule71LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CREDIT_72: priority < 19. */
    boolean rule72Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 19;
    }

    /** CREDIT_73: amount > 250. */
    boolean rule73Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_74: term < 23. */
    boolean rule74Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 23;
    }

    /** CREDIT_75: feeAmount > 1000. */
    boolean rule75FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_76: ratePercent > 13.37. */
    boolean rule76RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("13.37")) > 0;
    }

    /** CREDIT_77: score < 22. */
    boolean rule77Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 22;
    }

    /** CREDIT_78: attempts < 29. */
    boolean rule78Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 29;
    }

    /** CREDIT_79: limitAmount < 250. */
    boolean rule79LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_80: priority >= 22. */
    boolean rule80Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 22;
    }

    /** CREDIT_81: amount < 25000. */
    boolean rule81Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_82: term >= 23. */
    boolean rule82Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 23;
    }

    /** CREDIT_83: feeAmount > 1000. */
    boolean rule83FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_84: ratePercent >= 7.1. */
    boolean rule84RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("7.1")) >= 0;
    }

    /** CREDIT_85: score > 6. */
    boolean rule85Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 6;
    }

    /** CREDIT_86: attempts >= 25. */
    boolean rule86Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 25;
    }

    /** CREDIT_87: limitAmount >= 25000. */
    boolean rule87LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CREDIT_88: priority < 36. */
    boolean rule88Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 36;
    }

    /** CREDIT_89: amount > 25000. */
    boolean rule89Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CREDIT_90: term >= 12. */
    boolean rule90Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 12;
    }

    /** CREDIT_91: feeAmount >= 250. */
    boolean rule91FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_92: ratePercent >= 29.82. */
    boolean rule92RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("29.82")) >= 0;
    }

    /** CREDIT_93: score < 17. */
    boolean rule93Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 17;
    }

    /** CREDIT_94: attempts > 22. */
    boolean rule94Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 22;
    }

    /** CREDIT_95: limitAmount >= 1000. */
    boolean rule95LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CREDIT_96: priority >= 31. */
    boolean rule96Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 31;
    }

    /** CREDIT_97: amount < 25000. */
    boolean rule97Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CREDIT_98: term < 22. */
    boolean rule98Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 22;
    }
}
