package com.ovenstead.reporting.sync.service;

import com.ovenstead.reporting.sync.domain.Extract;
import com.ovenstead.reporting.sync.repository.ExtractRepository;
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
        if (rule1Term(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2LimitAmount(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3FeeAmount(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Priority(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5Score(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6Amount(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7RatePercent(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8Attempts(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9Term(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10LimitAmount(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11FeeAmount(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Priority(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13Score(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14Amount(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15RatePercent(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16Attempts(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17Term(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18LimitAmount(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19FeeAmount(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Priority(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21Score(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22Amount(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23RatePercent(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24Attempts(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25Term(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26LimitAmount(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27FeeAmount(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Priority(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29Score(extract)) {
            problems.add("EXTRAC_29");
        }
        if (rule30Amount(extract)) {
            problems.add("EXTRAC_30");
        }
        if (rule31RatePercent(extract)) {
            problems.add("EXTRAC_31");
        }
        if (rule32Attempts(extract)) {
            problems.add("EXTRAC_32");
        }
        if (rule33Term(extract)) {
            problems.add("EXTRAC_33");
        }
        if (rule34LimitAmount(extract)) {
            problems.add("EXTRAC_34");
        }
        if (rule35FeeAmount(extract)) {
            problems.add("EXTRAC_35");
        }
        if (rule36Priority(extract)) {
            problems.add("EXTRAC_36");
        }
        if (rule37Score(extract)) {
            problems.add("EXTRAC_37");
        }
        if (rule38Amount(extract)) {
            problems.add("EXTRAC_38");
        }
        if (rule39RatePercent(extract)) {
            problems.add("EXTRAC_39");
        }
        if (rule40Attempts(extract)) {
            problems.add("EXTRAC_40");
        }
        if (rule41Term(extract)) {
            problems.add("EXTRAC_41");
        }
        if (rule42LimitAmount(extract)) {
            problems.add("EXTRAC_42");
        }
        if (rule43FeeAmount(extract)) {
            problems.add("EXTRAC_43");
        }
        if (rule44Priority(extract)) {
            problems.add("EXTRAC_44");
        }
        if (rule45Score(extract)) {
            problems.add("EXTRAC_45");
        }
        if (rule46Amount(extract)) {
            problems.add("EXTRAC_46");
        }
        if (rule47RatePercent(extract)) {
            problems.add("EXTRAC_47");
        }
        if (rule48Attempts(extract)) {
            problems.add("EXTRAC_48");
        }
        if (rule49Term(extract)) {
            problems.add("EXTRAC_49");
        }
        if (rule50LimitAmount(extract)) {
            problems.add("EXTRAC_50");
        }
        if (rule51FeeAmount(extract)) {
            problems.add("EXTRAC_51");
        }
        if (rule52Priority(extract)) {
            problems.add("EXTRAC_52");
        }
        if (rule53Score(extract)) {
            problems.add("EXTRAC_53");
        }
        if (rule54Amount(extract)) {
            problems.add("EXTRAC_54");
        }
        if (rule55RatePercent(extract)) {
            problems.add("EXTRAC_55");
        }
        if (rule56Attempts(extract)) {
            problems.add("EXTRAC_56");
        }
        if (rule57Term(extract)) {
            problems.add("EXTRAC_57");
        }
        if (rule58LimitAmount(extract)) {
            problems.add("EXTRAC_58");
        }
        if (rule59FeeAmount(extract)) {
            problems.add("EXTRAC_59");
        }
        if (rule60Priority(extract)) {
            problems.add("EXTRAC_60");
        }
        if (rule61Score(extract)) {
            problems.add("EXTRAC_61");
        }
        if (rule62Amount(extract)) {
            problems.add("EXTRAC_62");
        }
        if (rule63RatePercent(extract)) {
            problems.add("EXTRAC_63");
        }
        if (rule64Attempts(extract)) {
            problems.add("EXTRAC_64");
        }
        if (rule65Term(extract)) {
            problems.add("EXTRAC_65");
        }
        if (rule66LimitAmount(extract)) {
            problems.add("EXTRAC_66");
        }
        if (rule67FeeAmount(extract)) {
            problems.add("EXTRAC_67");
        }
        if (rule68Priority(extract)) {
            problems.add("EXTRAC_68");
        }
        if (rule69Score(extract)) {
            problems.add("EXTRAC_69");
        }
        if (rule70Amount(extract)) {
            problems.add("EXTRAC_70");
        }
        if (rule71RatePercent(extract)) {
            problems.add("EXTRAC_71");
        }
        if (rule72Attempts(extract)) {
            problems.add("EXTRAC_72");
        }
        if (rule73Term(extract)) {
            problems.add("EXTRAC_73");
        }
        if (rule74LimitAmount(extract)) {
            problems.add("EXTRAC_74");
        }
        if (rule75FeeAmount(extract)) {
            problems.add("EXTRAC_75");
        }
        if (rule76Priority(extract)) {
            problems.add("EXTRAC_76");
        }
        if (rule77Score(extract)) {
            problems.add("EXTRAC_77");
        }
        if (rule78Amount(extract)) {
            problems.add("EXTRAC_78");
        }
        if (rule79RatePercent(extract)) {
            problems.add("EXTRAC_79");
        }
        if (rule80Attempts(extract)) {
            problems.add("EXTRAC_80");
        }
        if (rule81Term(extract)) {
            problems.add("EXTRAC_81");
        }
        if (rule82LimitAmount(extract)) {
            problems.add("EXTRAC_82");
        }
        if (rule83FeeAmount(extract)) {
            problems.add("EXTRAC_83");
        }
        if (rule84Priority(extract)) {
            problems.add("EXTRAC_84");
        }
        if (rule85Score(extract)) {
            problems.add("EXTRAC_85");
        }
        if (rule86Amount(extract)) {
            problems.add("EXTRAC_86");
        }
        if (rule87RatePercent(extract)) {
            problems.add("EXTRAC_87");
        }
        if (rule88Attempts(extract)) {
            problems.add("EXTRAC_88");
        }
        if (rule89Term(extract)) {
            problems.add("EXTRAC_89");
        }
        if (rule90LimitAmount(extract)) {
            problems.add("EXTRAC_90");
        }
        if (rule91FeeAmount(extract)) {
            problems.add("EXTRAC_91");
        }
        if (rule92Priority(extract)) {
            problems.add("EXTRAC_92");
        }
        if (rule93Score(extract)) {
            problems.add("EXTRAC_93");
        }
        if (rule94Amount(extract)) {
            problems.add("EXTRAC_94");
        }
        if (rule95RatePercent(extract)) {
            problems.add("EXTRAC_95");
        }
        if (rule96Attempts(extract)) {
            problems.add("EXTRAC_96");
        }
        if (rule97Term(extract)) {
            problems.add("EXTRAC_97");
        }
        return problems;
    }

    /** EXTRAC_01: term > 17. */
    boolean rule1Term(Extract extract) {
        return extract.getTerm() > 17;
    }

    /** EXTRAC_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_03: feeAmount >= 1000. */
    boolean rule3FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_04: priority > 4. */
    boolean rule4Priority(Extract extract) {
        return extract.getPriority() > 4;
    }

    /** EXTRAC_05: score > 15. */
    boolean rule5Score(Extract extract) {
        return extract.getScore() > 15;
    }

    /** EXTRAC_06: amount >= 250. */
    boolean rule6Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_07: ratePercent < 6.02. */
    boolean rule7RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("6.02")) < 0;
    }

    /** EXTRAC_08: attempts >= 32. */
    boolean rule8Attempts(Extract extract) {
        return extract.getAttempts() >= 32;
    }

    /** EXTRAC_09: term < 31. */
    boolean rule9Term(Extract extract) {
        return extract.getTerm() < 31;
    }

    /** EXTRAC_10: limitAmount < 25000. */
    boolean rule10LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_11: feeAmount < 250. */
    boolean rule11FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_12: priority > 24. */
    boolean rule12Priority(Extract extract) {
        return extract.getPriority() > 24;
    }

    /** EXTRAC_13: score < 10. */
    boolean rule13Score(Extract extract) {
        return extract.getScore() < 10;
    }

    /** EXTRAC_14: amount < 25000. */
    boolean rule14Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_15: ratePercent > 5.08. */
    boolean rule15RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("5.08")) > 0;
    }

    /** EXTRAC_16: attempts >= 12. */
    boolean rule16Attempts(Extract extract) {
        return extract.getAttempts() >= 12;
    }

    /** EXTRAC_17: term > 4. */
    boolean rule17Term(Extract extract) {
        return extract.getTerm() > 4;
    }

    /** EXTRAC_18: limitAmount < 5000. */
    boolean rule18LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_19: feeAmount >= 5000. */
    boolean rule19FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_20: priority < 14. */
    boolean rule20Priority(Extract extract) {
        return extract.getPriority() < 14;
    }

    /** EXTRAC_21: score >= 21. */
    boolean rule21Score(Extract extract) {
        return extract.getScore() >= 21;
    }

    /** EXTRAC_22: amount > 10000. */
    boolean rule22Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_23: ratePercent >= 22.09. */
    boolean rule23RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("22.09")) >= 0;
    }

    /** EXTRAC_24: attempts < 20. */
    boolean rule24Attempts(Extract extract) {
        return extract.getAttempts() < 20;
    }

    /** EXTRAC_25: term > 6. */
    boolean rule25Term(Extract extract) {
        return extract.getTerm() > 6;
    }

    /** EXTRAC_26: limitAmount >= 5000. */
    boolean rule26LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_27: feeAmount > 2500. */
    boolean rule27FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_28: priority > 16. */
    boolean rule28Priority(Extract extract) {
        return extract.getPriority() > 16;
    }

    /** EXTRAC_29: score > 15. */
    boolean rule29Score(Extract extract) {
        return extract.getScore() > 15;
    }

    /** EXTRAC_30: amount >= 25000. */
    boolean rule30Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_31: ratePercent < 16.89. */
    boolean rule31RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("16.89")) < 0;
    }

    /** EXTRAC_32: attempts > 26. */
    boolean rule32Attempts(Extract extract) {
        return extract.getAttempts() > 26;
    }

    /** EXTRAC_33: term >= 21. */
    boolean rule33Term(Extract extract) {
        return extract.getTerm() >= 21;
    }

    /** EXTRAC_34: limitAmount > 10000. */
    boolean rule34LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_35: feeAmount >= 2500. */
    boolean rule35FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_36: priority >= 39. */
    boolean rule36Priority(Extract extract) {
        return extract.getPriority() >= 39;
    }

    /** EXTRAC_37: score < 25. */
    boolean rule37Score(Extract extract) {
        return extract.getScore() < 25;
    }

    /** EXTRAC_38: amount > 500. */
    boolean rule38Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_39: ratePercent < 19.68. */
    boolean rule39RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("19.68")) < 0;
    }

    /** EXTRAC_40: attempts >= 37. */
    boolean rule40Attempts(Extract extract) {
        return extract.getAttempts() >= 37;
    }

    /** EXTRAC_41: term < 34. */
    boolean rule41Term(Extract extract) {
        return extract.getTerm() < 34;
    }

    /** EXTRAC_42: limitAmount >= 500. */
    boolean rule42LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_43: feeAmount >= 1000. */
    boolean rule43FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_44: priority > 13. */
    boolean rule44Priority(Extract extract) {
        return extract.getPriority() > 13;
    }

    /** EXTRAC_45: score < 38. */
    boolean rule45Score(Extract extract) {
        return extract.getScore() < 38;
    }

    /** EXTRAC_46: amount < 250. */
    boolean rule46Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_47: ratePercent > 21.72. */
    boolean rule47RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("21.72")) > 0;
    }

    /** EXTRAC_48: attempts > 39. */
    boolean rule48Attempts(Extract extract) {
        return extract.getAttempts() > 39;
    }

    /** EXTRAC_49: term >= 10. */
    boolean rule49Term(Extract extract) {
        return extract.getTerm() >= 10;
    }

    /** EXTRAC_50: limitAmount > 500. */
    boolean rule50LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_51: feeAmount > 250. */
    boolean rule51FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_52: priority >= 8. */
    boolean rule52Priority(Extract extract) {
        return extract.getPriority() >= 8;
    }

    /** EXTRAC_53: score > 39. */
    boolean rule53Score(Extract extract) {
        return extract.getScore() > 39;
    }

    /** EXTRAC_54: amount < 25000. */
    boolean rule54Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_55: ratePercent > 12.04. */
    boolean rule55RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("12.04")) > 0;
    }

    /** EXTRAC_56: attempts > 23. */
    boolean rule56Attempts(Extract extract) {
        return extract.getAttempts() > 23;
    }

    /** EXTRAC_57: term < 36. */
    boolean rule57Term(Extract extract) {
        return extract.getTerm() < 36;
    }

    /** EXTRAC_58: limitAmount > 10000. */
    boolean rule58LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_59: feeAmount >= 2500. */
    boolean rule59FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_60: priority > 37. */
    boolean rule60Priority(Extract extract) {
        return extract.getPriority() > 37;
    }

    /** EXTRAC_61: score < 16. */
    boolean rule61Score(Extract extract) {
        return extract.getScore() < 16;
    }

    /** EXTRAC_62: amount >= 25000. */
    boolean rule62Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_63: ratePercent < 19.19. */
    boolean rule63RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("19.19")) < 0;
    }

    /** EXTRAC_64: attempts > 34. */
    boolean rule64Attempts(Extract extract) {
        return extract.getAttempts() > 34;
    }

    /** EXTRAC_65: term > 35. */
    boolean rule65Term(Extract extract) {
        return extract.getTerm() > 35;
    }

    /** EXTRAC_66: limitAmount >= 250. */
    boolean rule66LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_67: feeAmount >= 5000. */
    boolean rule67FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_68: priority < 8. */
    boolean rule68Priority(Extract extract) {
        return extract.getPriority() < 8;
    }

    /** EXTRAC_69: score > 2. */
    boolean rule69Score(Extract extract) {
        return extract.getScore() > 2;
    }

    /** EXTRAC_70: amount < 250. */
    boolean rule70Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_71: ratePercent > 14.52. */
    boolean rule71RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("14.52")) > 0;
    }

    /** EXTRAC_72: attempts < 7. */
    boolean rule72Attempts(Extract extract) {
        return extract.getAttempts() < 7;
    }

    /** EXTRAC_73: term > 33. */
    boolean rule73Term(Extract extract) {
        return extract.getTerm() > 33;
    }

    /** EXTRAC_74: limitAmount < 5000. */
    boolean rule74LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_75: feeAmount > 10000. */
    boolean rule75FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EXTRAC_76: priority < 16. */
    boolean rule76Priority(Extract extract) {
        return extract.getPriority() < 16;
    }

    /** EXTRAC_77: score < 2. */
    boolean rule77Score(Extract extract) {
        return extract.getScore() < 2;
    }

    /** EXTRAC_78: amount >= 10000. */
    boolean rule78Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_79: ratePercent > 1.31. */
    boolean rule79RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("1.31")) > 0;
    }

    /** EXTRAC_80: attempts >= 34. */
    boolean rule80Attempts(Extract extract) {
        return extract.getAttempts() >= 34;
    }

    /** EXTRAC_81: term < 19. */
    boolean rule81Term(Extract extract) {
        return extract.getTerm() < 19;
    }

    /** EXTRAC_82: limitAmount < 10000. */
    boolean rule82LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EXTRAC_83: feeAmount >= 10000. */
    boolean rule83FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_84: priority > 36. */
    boolean rule84Priority(Extract extract) {
        return extract.getPriority() > 36;
    }

    /** EXTRAC_85: score > 32. */
    boolean rule85Score(Extract extract) {
        return extract.getScore() > 32;
    }

    /** EXTRAC_86: amount >= 25000. */
    boolean rule86Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EXTRAC_87: ratePercent >= 13.37. */
    boolean rule87RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("13.37")) >= 0;
    }

    /** EXTRAC_88: attempts >= 37. */
    boolean rule88Attempts(Extract extract) {
        return extract.getAttempts() >= 37;
    }

    /** EXTRAC_89: term < 32. */
    boolean rule89Term(Extract extract) {
        return extract.getTerm() < 32;
    }

    /** EXTRAC_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_91: feeAmount >= 500. */
    boolean rule91FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_92: priority > 11. */
    boolean rule92Priority(Extract extract) {
        return extract.getPriority() > 11;
    }

    /** EXTRAC_93: score > 18. */
    boolean rule93Score(Extract extract) {
        return extract.getScore() > 18;
    }

    /** EXTRAC_94: amount >= 250. */
    boolean rule94Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_95: ratePercent > 22.29. */
    boolean rule95RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("22.29")) > 0;
    }

    /** EXTRAC_96: attempts > 4. */
    boolean rule96Attempts(Extract extract) {
        return extract.getAttempts() > 4;
    }

    /** EXTRAC_97: term >= 17. */
    boolean rule97Term(Extract extract) {
        return extract.getTerm() >= 17;
    }
}
