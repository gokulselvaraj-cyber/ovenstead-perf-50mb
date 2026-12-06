package com.ovenstead.lending.sync.service;

import com.ovenstead.lending.sync.domain.CreditDecision;
import com.ovenstead.lending.sync.repository.CreditDecisionRepository;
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
        if (rule1LimitAmount(creditDecision)) {
            problems.add("CREDIT_01");
        }
        if (rule2Score(creditDecision)) {
            problems.add("CREDIT_02");
        }
        if (rule3Term(creditDecision)) {
            problems.add("CREDIT_03");
        }
        if (rule4RatePercent(creditDecision)) {
            problems.add("CREDIT_04");
        }
        if (rule5Priority(creditDecision)) {
            problems.add("CREDIT_05");
        }
        if (rule6Attempts(creditDecision)) {
            problems.add("CREDIT_06");
        }
        if (rule7Amount(creditDecision)) {
            problems.add("CREDIT_07");
        }
        if (rule8FeeAmount(creditDecision)) {
            problems.add("CREDIT_08");
        }
        if (rule9LimitAmount(creditDecision)) {
            problems.add("CREDIT_09");
        }
        if (rule10Score(creditDecision)) {
            problems.add("CREDIT_10");
        }
        if (rule11Term(creditDecision)) {
            problems.add("CREDIT_11");
        }
        if (rule12RatePercent(creditDecision)) {
            problems.add("CREDIT_12");
        }
        if (rule13Priority(creditDecision)) {
            problems.add("CREDIT_13");
        }
        if (rule14Attempts(creditDecision)) {
            problems.add("CREDIT_14");
        }
        if (rule15Amount(creditDecision)) {
            problems.add("CREDIT_15");
        }
        if (rule16FeeAmount(creditDecision)) {
            problems.add("CREDIT_16");
        }
        if (rule17LimitAmount(creditDecision)) {
            problems.add("CREDIT_17");
        }
        if (rule18Score(creditDecision)) {
            problems.add("CREDIT_18");
        }
        if (rule19Term(creditDecision)) {
            problems.add("CREDIT_19");
        }
        if (rule20RatePercent(creditDecision)) {
            problems.add("CREDIT_20");
        }
        if (rule21Priority(creditDecision)) {
            problems.add("CREDIT_21");
        }
        if (rule22Attempts(creditDecision)) {
            problems.add("CREDIT_22");
        }
        if (rule23Amount(creditDecision)) {
            problems.add("CREDIT_23");
        }
        if (rule24FeeAmount(creditDecision)) {
            problems.add("CREDIT_24");
        }
        if (rule25LimitAmount(creditDecision)) {
            problems.add("CREDIT_25");
        }
        if (rule26Score(creditDecision)) {
            problems.add("CREDIT_26");
        }
        if (rule27Term(creditDecision)) {
            problems.add("CREDIT_27");
        }
        if (rule28RatePercent(creditDecision)) {
            problems.add("CREDIT_28");
        }
        if (rule29Priority(creditDecision)) {
            problems.add("CREDIT_29");
        }
        if (rule30Attempts(creditDecision)) {
            problems.add("CREDIT_30");
        }
        if (rule31Amount(creditDecision)) {
            problems.add("CREDIT_31");
        }
        if (rule32FeeAmount(creditDecision)) {
            problems.add("CREDIT_32");
        }
        if (rule33LimitAmount(creditDecision)) {
            problems.add("CREDIT_33");
        }
        if (rule34Score(creditDecision)) {
            problems.add("CREDIT_34");
        }
        if (rule35Term(creditDecision)) {
            problems.add("CREDIT_35");
        }
        if (rule36RatePercent(creditDecision)) {
            problems.add("CREDIT_36");
        }
        if (rule37Priority(creditDecision)) {
            problems.add("CREDIT_37");
        }
        if (rule38Attempts(creditDecision)) {
            problems.add("CREDIT_38");
        }
        if (rule39Amount(creditDecision)) {
            problems.add("CREDIT_39");
        }
        if (rule40FeeAmount(creditDecision)) {
            problems.add("CREDIT_40");
        }
        if (rule41LimitAmount(creditDecision)) {
            problems.add("CREDIT_41");
        }
        if (rule42Score(creditDecision)) {
            problems.add("CREDIT_42");
        }
        if (rule43Term(creditDecision)) {
            problems.add("CREDIT_43");
        }
        if (rule44RatePercent(creditDecision)) {
            problems.add("CREDIT_44");
        }
        if (rule45Priority(creditDecision)) {
            problems.add("CREDIT_45");
        }
        if (rule46Attempts(creditDecision)) {
            problems.add("CREDIT_46");
        }
        if (rule47Amount(creditDecision)) {
            problems.add("CREDIT_47");
        }
        if (rule48FeeAmount(creditDecision)) {
            problems.add("CREDIT_48");
        }
        if (rule49LimitAmount(creditDecision)) {
            problems.add("CREDIT_49");
        }
        if (rule50Score(creditDecision)) {
            problems.add("CREDIT_50");
        }
        if (rule51Term(creditDecision)) {
            problems.add("CREDIT_51");
        }
        if (rule52RatePercent(creditDecision)) {
            problems.add("CREDIT_52");
        }
        if (rule53Priority(creditDecision)) {
            problems.add("CREDIT_53");
        }
        if (rule54Attempts(creditDecision)) {
            problems.add("CREDIT_54");
        }
        if (rule55Amount(creditDecision)) {
            problems.add("CREDIT_55");
        }
        if (rule56FeeAmount(creditDecision)) {
            problems.add("CREDIT_56");
        }
        if (rule57LimitAmount(creditDecision)) {
            problems.add("CREDIT_57");
        }
        if (rule58Score(creditDecision)) {
            problems.add("CREDIT_58");
        }
        if (rule59Term(creditDecision)) {
            problems.add("CREDIT_59");
        }
        if (rule60RatePercent(creditDecision)) {
            problems.add("CREDIT_60");
        }
        if (rule61Priority(creditDecision)) {
            problems.add("CREDIT_61");
        }
        if (rule62Attempts(creditDecision)) {
            problems.add("CREDIT_62");
        }
        if (rule63Amount(creditDecision)) {
            problems.add("CREDIT_63");
        }
        if (rule64FeeAmount(creditDecision)) {
            problems.add("CREDIT_64");
        }
        if (rule65LimitAmount(creditDecision)) {
            problems.add("CREDIT_65");
        }
        if (rule66Score(creditDecision)) {
            problems.add("CREDIT_66");
        }
        if (rule67Term(creditDecision)) {
            problems.add("CREDIT_67");
        }
        if (rule68RatePercent(creditDecision)) {
            problems.add("CREDIT_68");
        }
        if (rule69Priority(creditDecision)) {
            problems.add("CREDIT_69");
        }
        if (rule70Attempts(creditDecision)) {
            problems.add("CREDIT_70");
        }
        if (rule71Amount(creditDecision)) {
            problems.add("CREDIT_71");
        }
        if (rule72FeeAmount(creditDecision)) {
            problems.add("CREDIT_72");
        }
        if (rule73LimitAmount(creditDecision)) {
            problems.add("CREDIT_73");
        }
        if (rule74Score(creditDecision)) {
            problems.add("CREDIT_74");
        }
        if (rule75Term(creditDecision)) {
            problems.add("CREDIT_75");
        }
        if (rule76RatePercent(creditDecision)) {
            problems.add("CREDIT_76");
        }
        if (rule77Priority(creditDecision)) {
            problems.add("CREDIT_77");
        }
        if (rule78Attempts(creditDecision)) {
            problems.add("CREDIT_78");
        }
        if (rule79Amount(creditDecision)) {
            problems.add("CREDIT_79");
        }
        if (rule80FeeAmount(creditDecision)) {
            problems.add("CREDIT_80");
        }
        if (rule81LimitAmount(creditDecision)) {
            problems.add("CREDIT_81");
        }
        if (rule82Score(creditDecision)) {
            problems.add("CREDIT_82");
        }
        if (rule83Term(creditDecision)) {
            problems.add("CREDIT_83");
        }
        if (rule84RatePercent(creditDecision)) {
            problems.add("CREDIT_84");
        }
        if (rule85Priority(creditDecision)) {
            problems.add("CREDIT_85");
        }
        if (rule86Attempts(creditDecision)) {
            problems.add("CREDIT_86");
        }
        if (rule87Amount(creditDecision)) {
            problems.add("CREDIT_87");
        }
        if (rule88FeeAmount(creditDecision)) {
            problems.add("CREDIT_88");
        }
        if (rule89LimitAmount(creditDecision)) {
            problems.add("CREDIT_89");
        }
        if (rule90Score(creditDecision)) {
            problems.add("CREDIT_90");
        }
        if (rule91Term(creditDecision)) {
            problems.add("CREDIT_91");
        }
        if (rule92RatePercent(creditDecision)) {
            problems.add("CREDIT_92");
        }
        if (rule93Priority(creditDecision)) {
            problems.add("CREDIT_93");
        }
        if (rule94Attempts(creditDecision)) {
            problems.add("CREDIT_94");
        }
        if (rule95Amount(creditDecision)) {
            problems.add("CREDIT_95");
        }
        if (rule96FeeAmount(creditDecision)) {
            problems.add("CREDIT_96");
        }
        if (rule97LimitAmount(creditDecision)) {
            problems.add("CREDIT_97");
        }
        if (rule98Score(creditDecision)) {
            problems.add("CREDIT_98");
        }
        return problems;
    }

    /** CREDIT_01: limitAmount > 250. */
    boolean rule1LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_02: score >= 25. */
    boolean rule2Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 25;
    }

    /** CREDIT_03: term > 26. */
    boolean rule3Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 26;
    }

    /** CREDIT_04: ratePercent < 21.95. */
    boolean rule4RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("21.95")) < 0;
    }

    /** CREDIT_05: priority >= 8. */
    boolean rule5Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 8;
    }

    /** CREDIT_06: attempts >= 29. */
    boolean rule6Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 29;
    }

    /** CREDIT_07: amount >= 5000. */
    boolean rule7Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_08: feeAmount > 2500. */
    boolean rule8FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_09: limitAmount < 250. */
    boolean rule9LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_10: score >= 9. */
    boolean rule10Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 9;
    }

    /** CREDIT_11: term >= 15. */
    boolean rule11Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 15;
    }

    /** CREDIT_12: ratePercent < 25.82. */
    boolean rule12RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("25.82")) < 0;
    }

    /** CREDIT_13: priority > 4. */
    boolean rule13Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 4;
    }

    /** CREDIT_14: attempts < 21. */
    boolean rule14Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 21;
    }

    /** CREDIT_15: amount < 500. */
    boolean rule15Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CREDIT_16: feeAmount < 10000. */
    boolean rule16FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CREDIT_17: limitAmount < 250. */
    boolean rule17LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CREDIT_18: score > 19. */
    boolean rule18Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 19;
    }

    /** CREDIT_19: term > 38. */
    boolean rule19Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 38;
    }

    /** CREDIT_20: ratePercent > 6.22. */
    boolean rule20RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("6.22")) > 0;
    }

    /** CREDIT_21: priority >= 8. */
    boolean rule21Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 8;
    }

    /** CREDIT_22: attempts >= 12. */
    boolean rule22Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 12;
    }

    /** CREDIT_23: amount > 1000. */
    boolean rule23Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_24: feeAmount >= 5000. */
    boolean rule24FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_25: limitAmount > 5000. */
    boolean rule25LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CREDIT_26: score < 23. */
    boolean rule26Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 23;
    }

    /** CREDIT_27: term < 10. */
    boolean rule27Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 10;
    }

    /** CREDIT_28: ratePercent < 11.67. */
    boolean rule28RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("11.67")) < 0;
    }

    /** CREDIT_29: priority > 13. */
    boolean rule29Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 13;
    }

    /** CREDIT_30: attempts >= 11. */
    boolean rule30Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 11;
    }

    /** CREDIT_31: amount >= 1000. */
    boolean rule31Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CREDIT_32: feeAmount > 2500. */
    boolean rule32FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_33: limitAmount < 1000. */
    boolean rule33LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CREDIT_34: score >= 4. */
    boolean rule34Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 4;
    }

    /** CREDIT_35: term > 9. */
    boolean rule35Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 9;
    }

    /** CREDIT_36: ratePercent < 4.77. */
    boolean rule36RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("4.77")) < 0;
    }

    /** CREDIT_37: priority < 38. */
    boolean rule37Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 38;
    }

    /** CREDIT_38: attempts < 18. */
    boolean rule38Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 18;
    }

    /** CREDIT_39: amount > 250. */
    boolean rule39Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_40: feeAmount >= 25000. */
    boolean rule40FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CREDIT_41: limitAmount < 2500. */
    boolean rule41LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CREDIT_42: score >= 25. */
    boolean rule42Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 25;
    }

    /** CREDIT_43: term > 9. */
    boolean rule43Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 9;
    }

    /** CREDIT_44: ratePercent >= 22.52. */
    boolean rule44RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("22.52")) >= 0;
    }

    /** CREDIT_45: priority < 35. */
    boolean rule45Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 35;
    }

    /** CREDIT_46: attempts > 38. */
    boolean rule46Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 38;
    }

    /** CREDIT_47: amount > 500. */
    boolean rule47Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CREDIT_48: feeAmount >= 500. */
    boolean rule48FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CREDIT_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_50: score >= 19. */
    boolean rule50Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 19;
    }

    /** CREDIT_51: term > 7. */
    boolean rule51Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 7;
    }

    /** CREDIT_52: ratePercent >= 10.34. */
    boolean rule52RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("10.34")) >= 0;
    }

    /** CREDIT_53: priority >= 13. */
    boolean rule53Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() >= 13;
    }

    /** CREDIT_54: attempts < 22. */
    boolean rule54Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 22;
    }

    /** CREDIT_55: amount >= 25000. */
    boolean rule55Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CREDIT_56: feeAmount > 2500. */
    boolean rule56FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_57: limitAmount > 10000. */
    boolean rule57LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CREDIT_58: score > 11. */
    boolean rule58Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 11;
    }

    /** CREDIT_59: term > 26. */
    boolean rule59Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 26;
    }

    /** CREDIT_60: ratePercent > 14.1. */
    boolean rule60RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("14.1")) > 0;
    }

    /** CREDIT_61: priority < 4. */
    boolean rule61Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 4;
    }

    /** CREDIT_62: attempts > 32. */
    boolean rule62Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() > 32;
    }

    /** CREDIT_63: amount > 1000. */
    boolean rule63Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CREDIT_64: feeAmount >= 10000. */
    boolean rule64FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_65: limitAmount > 250. */
    boolean rule65LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CREDIT_66: score >= 4. */
    boolean rule66Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 4;
    }

    /** CREDIT_67: term > 31. */
    boolean rule67Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() > 31;
    }

    /** CREDIT_68: ratePercent >= 28.74. */
    boolean rule68RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("28.74")) >= 0;
    }

    /** CREDIT_69: priority > 9. */
    boolean rule69Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 9;
    }

    /** CREDIT_70: attempts < 38. */
    boolean rule70Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 38;
    }

    /** CREDIT_71: amount >= 10000. */
    boolean rule71Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CREDIT_72: feeAmount >= 2500. */
    boolean rule72FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CREDIT_73: limitAmount >= 5000. */
    boolean rule73LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_74: score < 40. */
    boolean rule74Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 40;
    }

    /** CREDIT_75: term >= 11. */
    boolean rule75Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 11;
    }

    /** CREDIT_76: ratePercent > 10.99. */
    boolean rule76RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("10.99")) > 0;
    }

    /** CREDIT_77: priority < 26. */
    boolean rule77Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 26;
    }

    /** CREDIT_78: attempts < 21. */
    boolean rule78Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() < 21;
    }

    /** CREDIT_79: amount > 500. */
    boolean rule79Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CREDIT_80: feeAmount >= 25000. */
    boolean rule80FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CREDIT_81: limitAmount >= 250. */
    boolean rule81LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_82: score >= 34. */
    boolean rule82Score(CreditDecision creditDecision) {
        return creditDecision.getScore() >= 34;
    }

    /** CREDIT_83: term < 14. */
    boolean rule83Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() < 14;
    }

    /** CREDIT_84: ratePercent > 0.83. */
    boolean rule84RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("0.83")) > 0;
    }

    /** CREDIT_85: priority < 10. */
    boolean rule85Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() < 10;
    }

    /** CREDIT_86: attempts >= 11. */
    boolean rule86Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 11;
    }

    /** CREDIT_87: amount > 2500. */
    boolean rule87Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_88: feeAmount > 5000. */
    boolean rule88FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CREDIT_89: limitAmount > 2500. */
    boolean rule89LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CREDIT_90: score > 5. */
    boolean rule90Score(CreditDecision creditDecision) {
        return creditDecision.getScore() > 5;
    }

    /** CREDIT_91: term >= 33. */
    boolean rule91Term(CreditDecision creditDecision) {
        return creditDecision.getTerm() >= 33;
    }

    /** CREDIT_92: ratePercent >= 7.39. */
    boolean rule92RatePercent(CreditDecision creditDecision) {
        return creditDecision.getRatePercent() != null && creditDecision.getRatePercent().compareTo(new BigDecimal("7.39")) >= 0;
    }

    /** CREDIT_93: priority > 15. */
    boolean rule93Priority(CreditDecision creditDecision) {
        return creditDecision.getPriority() > 15;
    }

    /** CREDIT_94: attempts >= 37. */
    boolean rule94Attempts(CreditDecision creditDecision) {
        return creditDecision.getAttempts() >= 37;
    }

    /** CREDIT_95: amount >= 250. */
    boolean rule95Amount(CreditDecision creditDecision) {
        return creditDecision.getAmount() != null && creditDecision.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_96: feeAmount >= 250. */
    boolean rule96FeeAmount(CreditDecision creditDecision) {
        return creditDecision.getFeeAmount() != null && creditDecision.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CREDIT_97: limitAmount >= 5000. */
    boolean rule97LimitAmount(CreditDecision creditDecision) {
        return creditDecision.getLimitAmount() != null && creditDecision.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CREDIT_98: score < 35. */
    boolean rule98Score(CreditDecision creditDecision) {
        return creditDecision.getScore() < 35;
    }
}
