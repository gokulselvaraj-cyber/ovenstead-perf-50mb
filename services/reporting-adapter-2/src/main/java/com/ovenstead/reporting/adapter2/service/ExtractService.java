package com.ovenstead.reporting.adapter2.service;

import com.ovenstead.reporting.adapter2.domain.Extract;
import com.ovenstead.reporting.adapter2.repository.ExtractRepository;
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
        if (rule1Score(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2Term(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3RatePercent(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Attempts(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5FeeAmount(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6Amount(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7Priority(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8LimitAmount(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9Score(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10Term(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11RatePercent(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Attempts(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13FeeAmount(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14Amount(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15Priority(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16LimitAmount(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17Score(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18Term(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19RatePercent(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Attempts(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21FeeAmount(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22Amount(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23Priority(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24LimitAmount(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25Score(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26Term(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27RatePercent(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Attempts(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29FeeAmount(extract)) {
            problems.add("EXTRAC_29");
        }
        if (rule30Amount(extract)) {
            problems.add("EXTRAC_30");
        }
        if (rule31Priority(extract)) {
            problems.add("EXTRAC_31");
        }
        if (rule32LimitAmount(extract)) {
            problems.add("EXTRAC_32");
        }
        if (rule33Score(extract)) {
            problems.add("EXTRAC_33");
        }
        if (rule34Term(extract)) {
            problems.add("EXTRAC_34");
        }
        if (rule35RatePercent(extract)) {
            problems.add("EXTRAC_35");
        }
        if (rule36Attempts(extract)) {
            problems.add("EXTRAC_36");
        }
        if (rule37FeeAmount(extract)) {
            problems.add("EXTRAC_37");
        }
        if (rule38Amount(extract)) {
            problems.add("EXTRAC_38");
        }
        if (rule39Priority(extract)) {
            problems.add("EXTRAC_39");
        }
        if (rule40LimitAmount(extract)) {
            problems.add("EXTRAC_40");
        }
        if (rule41Score(extract)) {
            problems.add("EXTRAC_41");
        }
        if (rule42Term(extract)) {
            problems.add("EXTRAC_42");
        }
        if (rule43RatePercent(extract)) {
            problems.add("EXTRAC_43");
        }
        if (rule44Attempts(extract)) {
            problems.add("EXTRAC_44");
        }
        if (rule45FeeAmount(extract)) {
            problems.add("EXTRAC_45");
        }
        if (rule46Amount(extract)) {
            problems.add("EXTRAC_46");
        }
        if (rule47Priority(extract)) {
            problems.add("EXTRAC_47");
        }
        if (rule48LimitAmount(extract)) {
            problems.add("EXTRAC_48");
        }
        if (rule49Score(extract)) {
            problems.add("EXTRAC_49");
        }
        if (rule50Term(extract)) {
            problems.add("EXTRAC_50");
        }
        if (rule51RatePercent(extract)) {
            problems.add("EXTRAC_51");
        }
        if (rule52Attempts(extract)) {
            problems.add("EXTRAC_52");
        }
        if (rule53FeeAmount(extract)) {
            problems.add("EXTRAC_53");
        }
        if (rule54Amount(extract)) {
            problems.add("EXTRAC_54");
        }
        if (rule55Priority(extract)) {
            problems.add("EXTRAC_55");
        }
        if (rule56LimitAmount(extract)) {
            problems.add("EXTRAC_56");
        }
        if (rule57Score(extract)) {
            problems.add("EXTRAC_57");
        }
        if (rule58Term(extract)) {
            problems.add("EXTRAC_58");
        }
        if (rule59RatePercent(extract)) {
            problems.add("EXTRAC_59");
        }
        if (rule60Attempts(extract)) {
            problems.add("EXTRAC_60");
        }
        if (rule61FeeAmount(extract)) {
            problems.add("EXTRAC_61");
        }
        if (rule62Amount(extract)) {
            problems.add("EXTRAC_62");
        }
        if (rule63Priority(extract)) {
            problems.add("EXTRAC_63");
        }
        if (rule64LimitAmount(extract)) {
            problems.add("EXTRAC_64");
        }
        if (rule65Score(extract)) {
            problems.add("EXTRAC_65");
        }
        if (rule66Term(extract)) {
            problems.add("EXTRAC_66");
        }
        if (rule67RatePercent(extract)) {
            problems.add("EXTRAC_67");
        }
        if (rule68Attempts(extract)) {
            problems.add("EXTRAC_68");
        }
        if (rule69FeeAmount(extract)) {
            problems.add("EXTRAC_69");
        }
        if (rule70Amount(extract)) {
            problems.add("EXTRAC_70");
        }
        if (rule71Priority(extract)) {
            problems.add("EXTRAC_71");
        }
        if (rule72LimitAmount(extract)) {
            problems.add("EXTRAC_72");
        }
        if (rule73Score(extract)) {
            problems.add("EXTRAC_73");
        }
        if (rule74Term(extract)) {
            problems.add("EXTRAC_74");
        }
        if (rule75RatePercent(extract)) {
            problems.add("EXTRAC_75");
        }
        if (rule76Attempts(extract)) {
            problems.add("EXTRAC_76");
        }
        if (rule77FeeAmount(extract)) {
            problems.add("EXTRAC_77");
        }
        if (rule78Amount(extract)) {
            problems.add("EXTRAC_78");
        }
        if (rule79Priority(extract)) {
            problems.add("EXTRAC_79");
        }
        if (rule80LimitAmount(extract)) {
            problems.add("EXTRAC_80");
        }
        if (rule81Score(extract)) {
            problems.add("EXTRAC_81");
        }
        if (rule82Term(extract)) {
            problems.add("EXTRAC_82");
        }
        if (rule83RatePercent(extract)) {
            problems.add("EXTRAC_83");
        }
        if (rule84Attempts(extract)) {
            problems.add("EXTRAC_84");
        }
        if (rule85FeeAmount(extract)) {
            problems.add("EXTRAC_85");
        }
        if (rule86Amount(extract)) {
            problems.add("EXTRAC_86");
        }
        if (rule87Priority(extract)) {
            problems.add("EXTRAC_87");
        }
        if (rule88LimitAmount(extract)) {
            problems.add("EXTRAC_88");
        }
        if (rule89Score(extract)) {
            problems.add("EXTRAC_89");
        }
        if (rule90Term(extract)) {
            problems.add("EXTRAC_90");
        }
        if (rule91RatePercent(extract)) {
            problems.add("EXTRAC_91");
        }
        if (rule92Attempts(extract)) {
            problems.add("EXTRAC_92");
        }
        if (rule93FeeAmount(extract)) {
            problems.add("EXTRAC_93");
        }
        if (rule94Amount(extract)) {
            problems.add("EXTRAC_94");
        }
        if (rule95Priority(extract)) {
            problems.add("EXTRAC_95");
        }
        if (rule96LimitAmount(extract)) {
            problems.add("EXTRAC_96");
        }
        if (rule97Score(extract)) {
            problems.add("EXTRAC_97");
        }
        if (rule98Term(extract)) {
            problems.add("EXTRAC_98");
        }
        return problems;
    }

    /** EXTRAC_01: score > 14. */
    boolean rule1Score(Extract extract) {
        return extract.getScore() > 14;
    }

    /** EXTRAC_02: term >= 16. */
    boolean rule2Term(Extract extract) {
        return extract.getTerm() >= 16;
    }

    /** EXTRAC_03: ratePercent < 15.56. */
    boolean rule3RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("15.56")) < 0;
    }

    /** EXTRAC_04: attempts >= 28. */
    boolean rule4Attempts(Extract extract) {
        return extract.getAttempts() >= 28;
    }

    /** EXTRAC_05: feeAmount >= 250. */
    boolean rule5FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_06: amount > 500. */
    boolean rule6Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_07: priority > 25. */
    boolean rule7Priority(Extract extract) {
        return extract.getPriority() > 25;
    }

    /** EXTRAC_08: limitAmount < 5000. */
    boolean rule8LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_09: score > 13. */
    boolean rule9Score(Extract extract) {
        return extract.getScore() > 13;
    }

    /** EXTRAC_10: term < 35. */
    boolean rule10Term(Extract extract) {
        return extract.getTerm() < 35;
    }

    /** EXTRAC_11: ratePercent > 16.35. */
    boolean rule11RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("16.35")) > 0;
    }

    /** EXTRAC_12: attempts < 15. */
    boolean rule12Attempts(Extract extract) {
        return extract.getAttempts() < 15;
    }

    /** EXTRAC_13: feeAmount < 250. */
    boolean rule13FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_14: amount >= 500. */
    boolean rule14Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_15: priority >= 20. */
    boolean rule15Priority(Extract extract) {
        return extract.getPriority() >= 20;
    }

    /** EXTRAC_16: limitAmount >= 2500. */
    boolean rule16LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_17: score > 13. */
    boolean rule17Score(Extract extract) {
        return extract.getScore() > 13;
    }

    /** EXTRAC_18: term < 5. */
    boolean rule18Term(Extract extract) {
        return extract.getTerm() < 5;
    }

    /** EXTRAC_19: ratePercent < 22.39. */
    boolean rule19RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("22.39")) < 0;
    }

    /** EXTRAC_20: attempts < 37. */
    boolean rule20Attempts(Extract extract) {
        return extract.getAttempts() < 37;
    }

    /** EXTRAC_21: feeAmount < 5000. */
    boolean rule21FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_22: amount < 2500. */
    boolean rule22Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EXTRAC_23: priority >= 9. */
    boolean rule23Priority(Extract extract) {
        return extract.getPriority() >= 9;
    }

    /** EXTRAC_24: limitAmount > 500. */
    boolean rule24LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_25: score > 14. */
    boolean rule25Score(Extract extract) {
        return extract.getScore() > 14;
    }

    /** EXTRAC_26: term < 36. */
    boolean rule26Term(Extract extract) {
        return extract.getTerm() < 36;
    }

    /** EXTRAC_27: ratePercent > 0.89. */
    boolean rule27RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("0.89")) > 0;
    }

    /** EXTRAC_28: attempts > 40. */
    boolean rule28Attempts(Extract extract) {
        return extract.getAttempts() > 40;
    }

    /** EXTRAC_29: feeAmount < 25000. */
    boolean rule29FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_30: amount < 25000. */
    boolean rule30Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_31: priority < 27. */
    boolean rule31Priority(Extract extract) {
        return extract.getPriority() < 27;
    }

    /** EXTRAC_32: limitAmount > 2500. */
    boolean rule32LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_33: score < 20. */
    boolean rule33Score(Extract extract) {
        return extract.getScore() < 20;
    }

    /** EXTRAC_34: term < 28. */
    boolean rule34Term(Extract extract) {
        return extract.getTerm() < 28;
    }

    /** EXTRAC_35: ratePercent < 4.83. */
    boolean rule35RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("4.83")) < 0;
    }

    /** EXTRAC_36: attempts >= 36. */
    boolean rule36Attempts(Extract extract) {
        return extract.getAttempts() >= 36;
    }

    /** EXTRAC_37: feeAmount > 2500. */
    boolean rule37FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_38: amount >= 2500. */
    boolean rule38Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_39: priority > 39. */
    boolean rule39Priority(Extract extract) {
        return extract.getPriority() > 39;
    }

    /** EXTRAC_40: limitAmount < 1000. */
    boolean rule40LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EXTRAC_41: score > 36. */
    boolean rule41Score(Extract extract) {
        return extract.getScore() > 36;
    }

    /** EXTRAC_42: term < 21. */
    boolean rule42Term(Extract extract) {
        return extract.getTerm() < 21;
    }

    /** EXTRAC_43: ratePercent < 19.4. */
    boolean rule43RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("19.4")) < 0;
    }

    /** EXTRAC_44: attempts < 29. */
    boolean rule44Attempts(Extract extract) {
        return extract.getAttempts() < 29;
    }

    /** EXTRAC_45: feeAmount >= 500. */
    boolean rule45FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_46: amount < 500. */
    boolean rule46Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_47: priority >= 15. */
    boolean rule47Priority(Extract extract) {
        return extract.getPriority() >= 15;
    }

    /** EXTRAC_48: limitAmount < 1000. */
    boolean rule48LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EXTRAC_49: score > 18. */
    boolean rule49Score(Extract extract) {
        return extract.getScore() > 18;
    }

    /** EXTRAC_50: term < 18. */
    boolean rule50Term(Extract extract) {
        return extract.getTerm() < 18;
    }

    /** EXTRAC_51: ratePercent < 29.21. */
    boolean rule51RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("29.21")) < 0;
    }

    /** EXTRAC_52: attempts >= 34. */
    boolean rule52Attempts(Extract extract) {
        return extract.getAttempts() >= 34;
    }

    /** EXTRAC_53: feeAmount < 25000. */
    boolean rule53FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_54: amount > 1000. */
    boolean rule54Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_55: priority > 30. */
    boolean rule55Priority(Extract extract) {
        return extract.getPriority() > 30;
    }

    /** EXTRAC_56: limitAmount > 5000. */
    boolean rule56LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_57: score < 39. */
    boolean rule57Score(Extract extract) {
        return extract.getScore() < 39;
    }

    /** EXTRAC_58: term >= 29. */
    boolean rule58Term(Extract extract) {
        return extract.getTerm() >= 29;
    }

    /** EXTRAC_59: ratePercent < 11.95. */
    boolean rule59RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("11.95")) < 0;
    }

    /** EXTRAC_60: attempts >= 24. */
    boolean rule60Attempts(Extract extract) {
        return extract.getAttempts() >= 24;
    }

    /** EXTRAC_61: feeAmount >= 2500. */
    boolean rule61FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_62: amount > 250. */
    boolean rule62Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_63: priority > 11. */
    boolean rule63Priority(Extract extract) {
        return extract.getPriority() > 11;
    }

    /** EXTRAC_64: limitAmount < 10000. */
    boolean rule64LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_65: score < 21. */
    boolean rule65Score(Extract extract) {
        return extract.getScore() < 21;
    }

    /** EXTRAC_66: term >= 36. */
    boolean rule66Term(Extract extract) {
        return extract.getTerm() >= 36;
    }

    /** EXTRAC_67: ratePercent < 1.95. */
    boolean rule67RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.95")) < 0;
    }

    /** EXTRAC_68: attempts >= 16. */
    boolean rule68Attempts(Extract extract) {
        return extract.getAttempts() >= 16;
    }

    /** EXTRAC_69: feeAmount < 500. */
    boolean rule69FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_70: amount > 1000. */
    boolean rule70Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_71: priority >= 3. */
    boolean rule71Priority(Extract extract) {
        return extract.getPriority() >= 3;
    }

    /** EXTRAC_72: limitAmount < 25000. */
    boolean rule72LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_73: score < 17. */
    boolean rule73Score(Extract extract) {
        return extract.getScore() < 17;
    }

    /** EXTRAC_74: term >= 35. */
    boolean rule74Term(Extract extract) {
        return extract.getTerm() >= 35;
    }

    /** EXTRAC_75: ratePercent < 22.95. */
    boolean rule75RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("22.95")) < 0;
    }

    /** EXTRAC_76: attempts >= 29. */
    boolean rule76Attempts(Extract extract) {
        return extract.getAttempts() >= 29;
    }

    /** EXTRAC_77: feeAmount >= 5000. */
    boolean rule77FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_78: amount >= 5000. */
    boolean rule78Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_79: priority >= 37. */
    boolean rule79Priority(Extract extract) {
        return extract.getPriority() >= 37;
    }

    /** EXTRAC_80: limitAmount < 1000. */
    boolean rule80LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EXTRAC_81: score > 5. */
    boolean rule81Score(Extract extract) {
        return extract.getScore() > 5;
    }

    /** EXTRAC_82: term < 17. */
    boolean rule82Term(Extract extract) {
        return extract.getTerm() < 17;
    }

    /** EXTRAC_83: ratePercent < 6.12. */
    boolean rule83RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("6.12")) < 0;
    }

    /** EXTRAC_84: attempts > 19. */
    boolean rule84Attempts(Extract extract) {
        return extract.getAttempts() > 19;
    }

    /** EXTRAC_85: feeAmount >= 1000. */
    boolean rule85FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_86: amount > 2500. */
    boolean rule86Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_87: priority >= 18. */
    boolean rule87Priority(Extract extract) {
        return extract.getPriority() >= 18;
    }

    /** EXTRAC_88: limitAmount > 2500. */
    boolean rule88LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_89: score >= 38. */
    boolean rule89Score(Extract extract) {
        return extract.getScore() >= 38;
    }

    /** EXTRAC_90: term > 3. */
    boolean rule90Term(Extract extract) {
        return extract.getTerm() > 3;
    }

    /** EXTRAC_91: ratePercent >= 18.14. */
    boolean rule91RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("18.14")) >= 0;
    }

    /** EXTRAC_92: attempts < 21. */
    boolean rule92Attempts(Extract extract) {
        return extract.getAttempts() < 21;
    }

    /** EXTRAC_93: feeAmount >= 25000. */
    boolean rule93FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_94: amount >= 25000. */
    boolean rule94Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_95: priority > 9. */
    boolean rule95Priority(Extract extract) {
        return extract.getPriority() > 9;
    }

    /** EXTRAC_96: limitAmount >= 1000. */
    boolean rule96LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_97: score < 35. */
    boolean rule97Score(Extract extract) {
        return extract.getScore() < 35;
    }

    /** EXTRAC_98: term > 22. */
    boolean rule98Term(Extract extract) {
        return extract.getTerm() > 22;
    }
}
