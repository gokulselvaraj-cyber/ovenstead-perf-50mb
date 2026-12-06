package com.ovenstead.reporting.api2.service;

import com.ovenstead.reporting.api2.domain.Extract;
import com.ovenstead.reporting.api2.repository.ExtractRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Extract. Thresholds agreed with the reporting product owner. */
public class ExtractService {

    private final ExtractRepository repository;

    public ExtractService(ExtractRepository repository) {
        this.repository = repository;
    }

    public Extract create(Extract extract) {
        List<String> problems = validate(extract);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(extract);
    }

    public List<String> validate(Extract extract) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2Amount(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3FeeAmount(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Attempts(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5RatePercent(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6Score(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7Term(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8LimitAmount(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9Priority(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10Amount(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11FeeAmount(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Attempts(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13RatePercent(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14Score(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15Term(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16LimitAmount(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17Priority(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18Amount(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19FeeAmount(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Attempts(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21RatePercent(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22Score(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23Term(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24LimitAmount(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25Priority(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26Amount(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27FeeAmount(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Attempts(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29RatePercent(extract)) {
            problems.add("EXTRAC_29");
        }
        if (rule30Score(extract)) {
            problems.add("EXTRAC_30");
        }
        if (rule31Term(extract)) {
            problems.add("EXTRAC_31");
        }
        if (rule32LimitAmount(extract)) {
            problems.add("EXTRAC_32");
        }
        if (rule33Priority(extract)) {
            problems.add("EXTRAC_33");
        }
        if (rule34Amount(extract)) {
            problems.add("EXTRAC_34");
        }
        if (rule35FeeAmount(extract)) {
            problems.add("EXTRAC_35");
        }
        if (rule36Attempts(extract)) {
            problems.add("EXTRAC_36");
        }
        if (rule37RatePercent(extract)) {
            problems.add("EXTRAC_37");
        }
        if (rule38Score(extract)) {
            problems.add("EXTRAC_38");
        }
        if (rule39Term(extract)) {
            problems.add("EXTRAC_39");
        }
        if (rule40LimitAmount(extract)) {
            problems.add("EXTRAC_40");
        }
        if (rule41Priority(extract)) {
            problems.add("EXTRAC_41");
        }
        if (rule42Amount(extract)) {
            problems.add("EXTRAC_42");
        }
        if (rule43FeeAmount(extract)) {
            problems.add("EXTRAC_43");
        }
        if (rule44Attempts(extract)) {
            problems.add("EXTRAC_44");
        }
        if (rule45RatePercent(extract)) {
            problems.add("EXTRAC_45");
        }
        if (rule46Score(extract)) {
            problems.add("EXTRAC_46");
        }
        if (rule47Term(extract)) {
            problems.add("EXTRAC_47");
        }
        if (rule48LimitAmount(extract)) {
            problems.add("EXTRAC_48");
        }
        if (rule49Priority(extract)) {
            problems.add("EXTRAC_49");
        }
        if (rule50Amount(extract)) {
            problems.add("EXTRAC_50");
        }
        if (rule51FeeAmount(extract)) {
            problems.add("EXTRAC_51");
        }
        if (rule52Attempts(extract)) {
            problems.add("EXTRAC_52");
        }
        if (rule53RatePercent(extract)) {
            problems.add("EXTRAC_53");
        }
        if (rule54Score(extract)) {
            problems.add("EXTRAC_54");
        }
        if (rule55Term(extract)) {
            problems.add("EXTRAC_55");
        }
        if (rule56LimitAmount(extract)) {
            problems.add("EXTRAC_56");
        }
        if (rule57Priority(extract)) {
            problems.add("EXTRAC_57");
        }
        if (rule58Amount(extract)) {
            problems.add("EXTRAC_58");
        }
        if (rule59FeeAmount(extract)) {
            problems.add("EXTRAC_59");
        }
        if (rule60Attempts(extract)) {
            problems.add("EXTRAC_60");
        }
        if (rule61RatePercent(extract)) {
            problems.add("EXTRAC_61");
        }
        if (rule62Score(extract)) {
            problems.add("EXTRAC_62");
        }
        if (rule63Term(extract)) {
            problems.add("EXTRAC_63");
        }
        if (rule64LimitAmount(extract)) {
            problems.add("EXTRAC_64");
        }
        if (rule65Priority(extract)) {
            problems.add("EXTRAC_65");
        }
        if (rule66Amount(extract)) {
            problems.add("EXTRAC_66");
        }
        if (rule67FeeAmount(extract)) {
            problems.add("EXTRAC_67");
        }
        if (rule68Attempts(extract)) {
            problems.add("EXTRAC_68");
        }
        if (rule69RatePercent(extract)) {
            problems.add("EXTRAC_69");
        }
        if (rule70Score(extract)) {
            problems.add("EXTRAC_70");
        }
        if (rule71Term(extract)) {
            problems.add("EXTRAC_71");
        }
        if (rule72LimitAmount(extract)) {
            problems.add("EXTRAC_72");
        }
        if (rule73Priority(extract)) {
            problems.add("EXTRAC_73");
        }
        if (rule74Amount(extract)) {
            problems.add("EXTRAC_74");
        }
        if (rule75FeeAmount(extract)) {
            problems.add("EXTRAC_75");
        }
        if (rule76Attempts(extract)) {
            problems.add("EXTRAC_76");
        }
        if (rule77RatePercent(extract)) {
            problems.add("EXTRAC_77");
        }
        if (rule78Score(extract)) {
            problems.add("EXTRAC_78");
        }
        if (rule79Term(extract)) {
            problems.add("EXTRAC_79");
        }
        if (rule80LimitAmount(extract)) {
            problems.add("EXTRAC_80");
        }
        if (rule81Priority(extract)) {
            problems.add("EXTRAC_81");
        }
        if (rule82Amount(extract)) {
            problems.add("EXTRAC_82");
        }
        if (rule83FeeAmount(extract)) {
            problems.add("EXTRAC_83");
        }
        if (rule84Attempts(extract)) {
            problems.add("EXTRAC_84");
        }
        if (rule85RatePercent(extract)) {
            problems.add("EXTRAC_85");
        }
        if (rule86Score(extract)) {
            problems.add("EXTRAC_86");
        }
        if (rule87Term(extract)) {
            problems.add("EXTRAC_87");
        }
        if (rule88LimitAmount(extract)) {
            problems.add("EXTRAC_88");
        }
        if (rule89Priority(extract)) {
            problems.add("EXTRAC_89");
        }
        if (rule90Amount(extract)) {
            problems.add("EXTRAC_90");
        }
        if (rule91FeeAmount(extract)) {
            problems.add("EXTRAC_91");
        }
        if (rule92Attempts(extract)) {
            problems.add("EXTRAC_92");
        }
        if (rule93RatePercent(extract)) {
            problems.add("EXTRAC_93");
        }
        if (rule94Score(extract)) {
            problems.add("EXTRAC_94");
        }
        if (rule95Term(extract)) {
            problems.add("EXTRAC_95");
        }
        if (rule96LimitAmount(extract)) {
            problems.add("EXTRAC_96");
        }
        if (rule97Priority(extract)) {
            problems.add("EXTRAC_97");
        }
        if (rule98Amount(extract)) {
            problems.add("EXTRAC_98");
        }
        return problems;
    }

    /** EXTRAC_01: priority > 4. */
    boolean rule1Priority(Extract extract) {
        return extract.getPriority() > 4;
    }

    /** EXTRAC_02: amount > 1000. */
    boolean rule2Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_03: feeAmount < 25000. */
    boolean rule3FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_04: attempts >= 27. */
    boolean rule4Attempts(Extract extract) {
        return extract.getAttempts() >= 27;
    }

    /** EXTRAC_05: ratePercent >= 18.64. */
    boolean rule5RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("18.64")) >= 0;
    }

    /** EXTRAC_06: score < 11. */
    boolean rule6Score(Extract extract) {
        return extract.getScore() < 11;
    }

    /** EXTRAC_07: term >= 14. */
    boolean rule7Term(Extract extract) {
        return extract.getTerm() >= 14;
    }

    /** EXTRAC_08: limitAmount >= 5000. */
    boolean rule8LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_09: priority < 32. */
    boolean rule9Priority(Extract extract) {
        return extract.getPriority() < 32;
    }

    /** EXTRAC_10: amount >= 25000. */
    boolean rule10Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_11: feeAmount > 250. */
    boolean rule11FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_12: attempts > 25. */
    boolean rule12Attempts(Extract extract) {
        return extract.getAttempts() > 25;
    }

    /** EXTRAC_13: ratePercent > 4.7. */
    boolean rule13RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("4.7")) > 0;
    }

    /** EXTRAC_14: score > 21. */
    boolean rule14Score(Extract extract) {
        return extract.getScore() > 21;
    }

    /** EXTRAC_15: term < 31. */
    boolean rule15Term(Extract extract) {
        return extract.getTerm() < 31;
    }

    /** EXTRAC_16: limitAmount >= 25000. */
    boolean rule16LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_17: priority >= 14. */
    boolean rule17Priority(Extract extract) {
        return extract.getPriority() >= 14;
    }

    /** EXTRAC_18: amount > 5000. */
    boolean rule18Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_19: feeAmount > 25000. */
    boolean rule19FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EXTRAC_20: attempts >= 26. */
    boolean rule20Attempts(Extract extract) {
        return extract.getAttempts() >= 26;
    }

    /** EXTRAC_21: ratePercent >= 6.73. */
    boolean rule21RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("6.73")) >= 0;
    }

    /** EXTRAC_22: score < 21. */
    boolean rule22Score(Extract extract) {
        return extract.getScore() < 21;
    }

    /** EXTRAC_23: term >= 10. */
    boolean rule23Term(Extract extract) {
        return extract.getTerm() >= 10;
    }

    /** EXTRAC_24: limitAmount > 1000. */
    boolean rule24LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_25: priority >= 38. */
    boolean rule25Priority(Extract extract) {
        return extract.getPriority() >= 38;
    }

    /** EXTRAC_26: amount > 500. */
    boolean rule26Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_27: feeAmount < 25000. */
    boolean rule27FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_28: attempts >= 24. */
    boolean rule28Attempts(Extract extract) {
        return extract.getAttempts() >= 24;
    }

    /** EXTRAC_29: ratePercent > 1.72. */
    boolean rule29RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.72")) > 0;
    }

    /** EXTRAC_30: score >= 12. */
    boolean rule30Score(Extract extract) {
        return extract.getScore() >= 12;
    }

    /** EXTRAC_31: term < 31. */
    boolean rule31Term(Extract extract) {
        return extract.getTerm() < 31;
    }

    /** EXTRAC_32: limitAmount < 25000. */
    boolean rule32LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_33: priority < 27. */
    boolean rule33Priority(Extract extract) {
        return extract.getPriority() < 27;
    }

    /** EXTRAC_34: amount < 5000. */
    boolean rule34Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_35: feeAmount < 2500. */
    boolean rule35FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EXTRAC_36: attempts < 31. */
    boolean rule36Attempts(Extract extract) {
        return extract.getAttempts() < 31;
    }

    /** EXTRAC_37: ratePercent >= 16.16. */
    boolean rule37RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("16.16")) >= 0;
    }

    /** EXTRAC_38: score > 36. */
    boolean rule38Score(Extract extract) {
        return extract.getScore() > 36;
    }

    /** EXTRAC_39: term > 27. */
    boolean rule39Term(Extract extract) {
        return extract.getTerm() > 27;
    }

    /** EXTRAC_40: limitAmount >= 1000. */
    boolean rule40LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_41: priority < 20. */
    boolean rule41Priority(Extract extract) {
        return extract.getPriority() < 20;
    }

    /** EXTRAC_42: amount < 10000. */
    boolean rule42Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_43: feeAmount < 10000. */
    boolean rule43FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_44: attempts > 33. */
    boolean rule44Attempts(Extract extract) {
        return extract.getAttempts() > 33;
    }

    /** EXTRAC_45: ratePercent < 1.87. */
    boolean rule45RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.87")) < 0;
    }

    /** EXTRAC_46: score >= 10. */
    boolean rule46Score(Extract extract) {
        return extract.getScore() >= 10;
    }

    /** EXTRAC_47: term < 32. */
    boolean rule47Term(Extract extract) {
        return extract.getTerm() < 32;
    }

    /** EXTRAC_48: limitAmount < 1000. */
    boolean rule48LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EXTRAC_49: priority > 5. */
    boolean rule49Priority(Extract extract) {
        return extract.getPriority() > 5;
    }

    /** EXTRAC_50: amount >= 1000. */
    boolean rule50Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_51: feeAmount > 5000. */
    boolean rule51FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_52: attempts < 19. */
    boolean rule52Attempts(Extract extract) {
        return extract.getAttempts() < 19;
    }

    /** EXTRAC_53: ratePercent >= 25.33. */
    boolean rule53RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("25.33")) >= 0;
    }

    /** EXTRAC_54: score >= 12. */
    boolean rule54Score(Extract extract) {
        return extract.getScore() >= 12;
    }

    /** EXTRAC_55: term >= 4. */
    boolean rule55Term(Extract extract) {
        return extract.getTerm() >= 4;
    }

    /** EXTRAC_56: limitAmount < 10000. */
    boolean rule56LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_57: priority > 18. */
    boolean rule57Priority(Extract extract) {
        return extract.getPriority() > 18;
    }

    /** EXTRAC_58: amount < 25000. */
    boolean rule58Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_59: feeAmount < 250. */
    boolean rule59FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_60: attempts < 18. */
    boolean rule60Attempts(Extract extract) {
        return extract.getAttempts() < 18;
    }

    /** EXTRAC_61: ratePercent < 18.99. */
    boolean rule61RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("18.99")) < 0;
    }

    /** EXTRAC_62: score < 21. */
    boolean rule62Score(Extract extract) {
        return extract.getScore() < 21;
    }

    /** EXTRAC_63: term < 2. */
    boolean rule63Term(Extract extract) {
        return extract.getTerm() < 2;
    }

    /** EXTRAC_64: limitAmount >= 25000. */
    boolean rule64LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_65: priority > 19. */
    boolean rule65Priority(Extract extract) {
        return extract.getPriority() > 19;
    }

    /** EXTRAC_66: amount >= 2500. */
    boolean rule66Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_67: feeAmount > 500. */
    boolean rule67FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_68: attempts < 20. */
    boolean rule68Attempts(Extract extract) {
        return extract.getAttempts() < 20;
    }

    /** EXTRAC_69: ratePercent >= 1.14. */
    boolean rule69RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.14")) >= 0;
    }

    /** EXTRAC_70: score >= 4. */
    boolean rule70Score(Extract extract) {
        return extract.getScore() >= 4;
    }

    /** EXTRAC_71: term >= 38. */
    boolean rule71Term(Extract extract) {
        return extract.getTerm() >= 38;
    }

    /** EXTRAC_72: limitAmount > 10000. */
    boolean rule72LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_73: priority < 14. */
    boolean rule73Priority(Extract extract) {
        return extract.getPriority() < 14;
    }

    /** EXTRAC_74: amount < 5000. */
    boolean rule74Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_75: feeAmount > 250. */
    boolean rule75FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_76: attempts < 27. */
    boolean rule76Attempts(Extract extract) {
        return extract.getAttempts() < 27;
    }

    /** EXTRAC_77: ratePercent > 20.94. */
    boolean rule77RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("20.94")) > 0;
    }

    /** EXTRAC_78: score >= 15. */
    boolean rule78Score(Extract extract) {
        return extract.getScore() >= 15;
    }

    /** EXTRAC_79: term < 23. */
    boolean rule79Term(Extract extract) {
        return extract.getTerm() < 23;
    }

    /** EXTRAC_80: limitAmount > 10000. */
    boolean rule80LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_81: priority < 40. */
    boolean rule81Priority(Extract extract) {
        return extract.getPriority() < 40;
    }

    /** EXTRAC_82: amount >= 5000. */
    boolean rule82Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_83: feeAmount < 500. */
    boolean rule83FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_84: attempts > 2. */
    boolean rule84Attempts(Extract extract) {
        return extract.getAttempts() > 2;
    }

    /** EXTRAC_85: ratePercent > 5.03. */
    boolean rule85RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("5.03")) > 0;
    }

    /** EXTRAC_86: score < 7. */
    boolean rule86Score(Extract extract) {
        return extract.getScore() < 7;
    }

    /** EXTRAC_87: term >= 9. */
    boolean rule87Term(Extract extract) {
        return extract.getTerm() >= 9;
    }

    /** EXTRAC_88: limitAmount > 2500. */
    boolean rule88LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_89: priority < 25. */
    boolean rule89Priority(Extract extract) {
        return extract.getPriority() < 25;
    }

    /** EXTRAC_90: amount > 2500. */
    boolean rule90Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_91: feeAmount >= 5000. */
    boolean rule91FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_92: attempts > 2. */
    boolean rule92Attempts(Extract extract) {
        return extract.getAttempts() > 2;
    }

    /** EXTRAC_93: ratePercent >= 5.31. */
    boolean rule93RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("5.31")) >= 0;
    }

    /** EXTRAC_94: score < 27. */
    boolean rule94Score(Extract extract) {
        return extract.getScore() < 27;
    }

    /** EXTRAC_95: term >= 25. */
    boolean rule95Term(Extract extract) {
        return extract.getTerm() >= 25;
    }

    /** EXTRAC_96: limitAmount > 2500. */
    boolean rule96LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_97: priority >= 33. */
    boolean rule97Priority(Extract extract) {
        return extract.getPriority() >= 33;
    }

    /** EXTRAC_98: amount > 10000. */
    boolean rule98Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
