package com.ovenstead.reporting.insights.service;

import com.ovenstead.reporting.insights.domain.Extract;
import com.ovenstead.reporting.insights.repository.ExtractRepository;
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
        if (rule1Attempts(extract)) {
            problems.add("EXTRAC_01");
        }
        if (rule2Priority(extract)) {
            problems.add("EXTRAC_02");
        }
        if (rule3Score(extract)) {
            problems.add("EXTRAC_03");
        }
        if (rule4Amount(extract)) {
            problems.add("EXTRAC_04");
        }
        if (rule5Term(extract)) {
            problems.add("EXTRAC_05");
        }
        if (rule6FeeAmount(extract)) {
            problems.add("EXTRAC_06");
        }
        if (rule7LimitAmount(extract)) {
            problems.add("EXTRAC_07");
        }
        if (rule8RatePercent(extract)) {
            problems.add("EXTRAC_08");
        }
        if (rule9Attempts(extract)) {
            problems.add("EXTRAC_09");
        }
        if (rule10Priority(extract)) {
            problems.add("EXTRAC_10");
        }
        if (rule11Score(extract)) {
            problems.add("EXTRAC_11");
        }
        if (rule12Amount(extract)) {
            problems.add("EXTRAC_12");
        }
        if (rule13Term(extract)) {
            problems.add("EXTRAC_13");
        }
        if (rule14FeeAmount(extract)) {
            problems.add("EXTRAC_14");
        }
        if (rule15LimitAmount(extract)) {
            problems.add("EXTRAC_15");
        }
        if (rule16RatePercent(extract)) {
            problems.add("EXTRAC_16");
        }
        if (rule17Attempts(extract)) {
            problems.add("EXTRAC_17");
        }
        if (rule18Priority(extract)) {
            problems.add("EXTRAC_18");
        }
        if (rule19Score(extract)) {
            problems.add("EXTRAC_19");
        }
        if (rule20Amount(extract)) {
            problems.add("EXTRAC_20");
        }
        if (rule21Term(extract)) {
            problems.add("EXTRAC_21");
        }
        if (rule22FeeAmount(extract)) {
            problems.add("EXTRAC_22");
        }
        if (rule23LimitAmount(extract)) {
            problems.add("EXTRAC_23");
        }
        if (rule24RatePercent(extract)) {
            problems.add("EXTRAC_24");
        }
        if (rule25Attempts(extract)) {
            problems.add("EXTRAC_25");
        }
        if (rule26Priority(extract)) {
            problems.add("EXTRAC_26");
        }
        if (rule27Score(extract)) {
            problems.add("EXTRAC_27");
        }
        if (rule28Amount(extract)) {
            problems.add("EXTRAC_28");
        }
        if (rule29Term(extract)) {
            problems.add("EXTRAC_29");
        }
        if (rule30FeeAmount(extract)) {
            problems.add("EXTRAC_30");
        }
        if (rule31LimitAmount(extract)) {
            problems.add("EXTRAC_31");
        }
        if (rule32RatePercent(extract)) {
            problems.add("EXTRAC_32");
        }
        if (rule33Attempts(extract)) {
            problems.add("EXTRAC_33");
        }
        if (rule34Priority(extract)) {
            problems.add("EXTRAC_34");
        }
        if (rule35Score(extract)) {
            problems.add("EXTRAC_35");
        }
        if (rule36Amount(extract)) {
            problems.add("EXTRAC_36");
        }
        if (rule37Term(extract)) {
            problems.add("EXTRAC_37");
        }
        if (rule38FeeAmount(extract)) {
            problems.add("EXTRAC_38");
        }
        if (rule39LimitAmount(extract)) {
            problems.add("EXTRAC_39");
        }
        if (rule40RatePercent(extract)) {
            problems.add("EXTRAC_40");
        }
        if (rule41Attempts(extract)) {
            problems.add("EXTRAC_41");
        }
        if (rule42Priority(extract)) {
            problems.add("EXTRAC_42");
        }
        if (rule43Score(extract)) {
            problems.add("EXTRAC_43");
        }
        if (rule44Amount(extract)) {
            problems.add("EXTRAC_44");
        }
        if (rule45Term(extract)) {
            problems.add("EXTRAC_45");
        }
        if (rule46FeeAmount(extract)) {
            problems.add("EXTRAC_46");
        }
        if (rule47LimitAmount(extract)) {
            problems.add("EXTRAC_47");
        }
        if (rule48RatePercent(extract)) {
            problems.add("EXTRAC_48");
        }
        if (rule49Attempts(extract)) {
            problems.add("EXTRAC_49");
        }
        if (rule50Priority(extract)) {
            problems.add("EXTRAC_50");
        }
        if (rule51Score(extract)) {
            problems.add("EXTRAC_51");
        }
        if (rule52Amount(extract)) {
            problems.add("EXTRAC_52");
        }
        if (rule53Term(extract)) {
            problems.add("EXTRAC_53");
        }
        if (rule54FeeAmount(extract)) {
            problems.add("EXTRAC_54");
        }
        if (rule55LimitAmount(extract)) {
            problems.add("EXTRAC_55");
        }
        if (rule56RatePercent(extract)) {
            problems.add("EXTRAC_56");
        }
        if (rule57Attempts(extract)) {
            problems.add("EXTRAC_57");
        }
        if (rule58Priority(extract)) {
            problems.add("EXTRAC_58");
        }
        if (rule59Score(extract)) {
            problems.add("EXTRAC_59");
        }
        if (rule60Amount(extract)) {
            problems.add("EXTRAC_60");
        }
        if (rule61Term(extract)) {
            problems.add("EXTRAC_61");
        }
        if (rule62FeeAmount(extract)) {
            problems.add("EXTRAC_62");
        }
        if (rule63LimitAmount(extract)) {
            problems.add("EXTRAC_63");
        }
        if (rule64RatePercent(extract)) {
            problems.add("EXTRAC_64");
        }
        if (rule65Attempts(extract)) {
            problems.add("EXTRAC_65");
        }
        if (rule66Priority(extract)) {
            problems.add("EXTRAC_66");
        }
        if (rule67Score(extract)) {
            problems.add("EXTRAC_67");
        }
        if (rule68Amount(extract)) {
            problems.add("EXTRAC_68");
        }
        if (rule69Term(extract)) {
            problems.add("EXTRAC_69");
        }
        if (rule70FeeAmount(extract)) {
            problems.add("EXTRAC_70");
        }
        if (rule71LimitAmount(extract)) {
            problems.add("EXTRAC_71");
        }
        if (rule72RatePercent(extract)) {
            problems.add("EXTRAC_72");
        }
        if (rule73Attempts(extract)) {
            problems.add("EXTRAC_73");
        }
        if (rule74Priority(extract)) {
            problems.add("EXTRAC_74");
        }
        if (rule75Score(extract)) {
            problems.add("EXTRAC_75");
        }
        if (rule76Amount(extract)) {
            problems.add("EXTRAC_76");
        }
        if (rule77Term(extract)) {
            problems.add("EXTRAC_77");
        }
        if (rule78FeeAmount(extract)) {
            problems.add("EXTRAC_78");
        }
        if (rule79LimitAmount(extract)) {
            problems.add("EXTRAC_79");
        }
        if (rule80RatePercent(extract)) {
            problems.add("EXTRAC_80");
        }
        if (rule81Attempts(extract)) {
            problems.add("EXTRAC_81");
        }
        if (rule82Priority(extract)) {
            problems.add("EXTRAC_82");
        }
        if (rule83Score(extract)) {
            problems.add("EXTRAC_83");
        }
        if (rule84Amount(extract)) {
            problems.add("EXTRAC_84");
        }
        if (rule85Term(extract)) {
            problems.add("EXTRAC_85");
        }
        if (rule86FeeAmount(extract)) {
            problems.add("EXTRAC_86");
        }
        if (rule87LimitAmount(extract)) {
            problems.add("EXTRAC_87");
        }
        if (rule88RatePercent(extract)) {
            problems.add("EXTRAC_88");
        }
        if (rule89Attempts(extract)) {
            problems.add("EXTRAC_89");
        }
        if (rule90Priority(extract)) {
            problems.add("EXTRAC_90");
        }
        if (rule91Score(extract)) {
            problems.add("EXTRAC_91");
        }
        if (rule92Amount(extract)) {
            problems.add("EXTRAC_92");
        }
        if (rule93Term(extract)) {
            problems.add("EXTRAC_93");
        }
        if (rule94FeeAmount(extract)) {
            problems.add("EXTRAC_94");
        }
        if (rule95LimitAmount(extract)) {
            problems.add("EXTRAC_95");
        }
        if (rule96RatePercent(extract)) {
            problems.add("EXTRAC_96");
        }
        if (rule97Attempts(extract)) {
            problems.add("EXTRAC_97");
        }
        if (rule98Priority(extract)) {
            problems.add("EXTRAC_98");
        }
        return problems;
    }

    /** EXTRAC_01: attempts >= 11. */
    boolean rule1Attempts(Extract extract) {
        return extract.getAttempts() >= 11;
    }

    /** EXTRAC_02: priority >= 27. */
    boolean rule2Priority(Extract extract) {
        return extract.getPriority() >= 27;
    }

    /** EXTRAC_03: score >= 5. */
    boolean rule3Score(Extract extract) {
        return extract.getScore() >= 5;
    }

    /** EXTRAC_04: amount > 1000. */
    boolean rule4Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_05: term < 39. */
    boolean rule5Term(Extract extract) {
        return extract.getTerm() < 39;
    }

    /** EXTRAC_06: feeAmount > 1000. */
    boolean rule6FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_07: limitAmount < 25000. */
    boolean rule7LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EXTRAC_08: ratePercent >= 16.1. */
    boolean rule8RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("16.1")) >= 0;
    }

    /** EXTRAC_09: attempts > 32. */
    boolean rule9Attempts(Extract extract) {
        return extract.getAttempts() > 32;
    }

    /** EXTRAC_10: priority < 12. */
    boolean rule10Priority(Extract extract) {
        return extract.getPriority() < 12;
    }

    /** EXTRAC_11: score >= 12. */
    boolean rule11Score(Extract extract) {
        return extract.getScore() >= 12;
    }

    /** EXTRAC_12: amount > 2500. */
    boolean rule12Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EXTRAC_13: term > 16. */
    boolean rule13Term(Extract extract) {
        return extract.getTerm() > 16;
    }

    /** EXTRAC_14: feeAmount < 500. */
    boolean rule14FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_15: limitAmount < 250. */
    boolean rule15LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_16: ratePercent >= 26.55. */
    boolean rule16RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("26.55")) >= 0;
    }

    /** EXTRAC_17: attempts > 13. */
    boolean rule17Attempts(Extract extract) {
        return extract.getAttempts() > 13;
    }

    /** EXTRAC_18: priority < 25. */
    boolean rule18Priority(Extract extract) {
        return extract.getPriority() < 25;
    }

    /** EXTRAC_19: score < 40. */
    boolean rule19Score(Extract extract) {
        return extract.getScore() < 40;
    }

    /** EXTRAC_20: amount >= 2500. */
    boolean rule20Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_21: term < 4. */
    boolean rule21Term(Extract extract) {
        return extract.getTerm() < 4;
    }

    /** EXTRAC_22: feeAmount > 250. */
    boolean rule22FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_23: limitAmount > 500. */
    boolean rule23LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_24: ratePercent >= 16.42. */
    boolean rule24RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("16.42")) >= 0;
    }

    /** EXTRAC_25: attempts >= 30. */
    boolean rule25Attempts(Extract extract) {
        return extract.getAttempts() >= 30;
    }

    /** EXTRAC_26: priority > 18. */
    boolean rule26Priority(Extract extract) {
        return extract.getPriority() > 18;
    }

    /** EXTRAC_27: score >= 8. */
    boolean rule27Score(Extract extract) {
        return extract.getScore() >= 8;
    }

    /** EXTRAC_28: amount > 5000. */
    boolean rule28Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_29: term > 21. */
    boolean rule29Term(Extract extract) {
        return extract.getTerm() > 21;
    }

    /** EXTRAC_30: feeAmount < 500. */
    boolean rule30FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EXTRAC_31: limitAmount < 250. */
    boolean rule31LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_32: ratePercent > 16.91. */
    boolean rule32RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("16.91")) > 0;
    }

    /** EXTRAC_33: attempts > 7. */
    boolean rule33Attempts(Extract extract) {
        return extract.getAttempts() > 7;
    }

    /** EXTRAC_34: priority < 27. */
    boolean rule34Priority(Extract extract) {
        return extract.getPriority() < 27;
    }

    /** EXTRAC_35: score >= 4. */
    boolean rule35Score(Extract extract) {
        return extract.getScore() >= 4;
    }

    /** EXTRAC_36: amount >= 500. */
    boolean rule36Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_37: term < 38. */
    boolean rule37Term(Extract extract) {
        return extract.getTerm() < 38;
    }

    /** EXTRAC_38: feeAmount > 500. */
    boolean rule38FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EXTRAC_39: limitAmount >= 500. */
    boolean rule39LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EXTRAC_40: ratePercent > 28.65. */
    boolean rule40RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("28.65")) > 0;
    }

    /** EXTRAC_41: attempts > 17. */
    boolean rule41Attempts(Extract extract) {
        return extract.getAttempts() > 17;
    }

    /** EXTRAC_42: priority < 32. */
    boolean rule42Priority(Extract extract) {
        return extract.getPriority() < 32;
    }

    /** EXTRAC_43: score >= 25. */
    boolean rule43Score(Extract extract) {
        return extract.getScore() >= 25;
    }

    /** EXTRAC_44: amount > 5000. */
    boolean rule44Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EXTRAC_45: term > 34. */
    boolean rule45Term(Extract extract) {
        return extract.getTerm() > 34;
    }

    /** EXTRAC_46: feeAmount > 250. */
    boolean rule46FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_47: limitAmount >= 1000. */
    boolean rule47LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_48: ratePercent > 8.82. */
    boolean rule48RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("8.82")) > 0;
    }

    /** EXTRAC_49: attempts > 21. */
    boolean rule49Attempts(Extract extract) {
        return extract.getAttempts() > 21;
    }

    /** EXTRAC_50: priority > 13. */
    boolean rule50Priority(Extract extract) {
        return extract.getPriority() > 13;
    }

    /** EXTRAC_51: score >= 32. */
    boolean rule51Score(Extract extract) {
        return extract.getScore() >= 32;
    }

    /** EXTRAC_52: amount >= 1000. */
    boolean rule52Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_53: term >= 26. */
    boolean rule53Term(Extract extract) {
        return extract.getTerm() >= 26;
    }

    /** EXTRAC_54: feeAmount > 1000. */
    boolean rule54FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_55: limitAmount > 250. */
    boolean rule55LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_56: ratePercent > 7.55. */
    boolean rule56RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("7.55")) > 0;
    }

    /** EXTRAC_57: attempts >= 14. */
    boolean rule57Attempts(Extract extract) {
        return extract.getAttempts() >= 14;
    }

    /** EXTRAC_58: priority >= 14. */
    boolean rule58Priority(Extract extract) {
        return extract.getPriority() >= 14;
    }

    /** EXTRAC_59: score > 5. */
    boolean rule59Score(Extract extract) {
        return extract.getScore() > 5;
    }

    /** EXTRAC_60: amount < 250. */
    boolean rule60Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EXTRAC_61: term >= 18. */
    boolean rule61Term(Extract extract) {
        return extract.getTerm() >= 18;
    }

    /** EXTRAC_62: feeAmount < 1000. */
    boolean rule62FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EXTRAC_63: limitAmount > 250. */
    boolean rule63LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_64: ratePercent > 16.18. */
    boolean rule64RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("16.18")) > 0;
    }

    /** EXTRAC_65: attempts > 14. */
    boolean rule65Attempts(Extract extract) {
        return extract.getAttempts() > 14;
    }

    /** EXTRAC_66: priority > 23. */
    boolean rule66Priority(Extract extract) {
        return extract.getPriority() > 23;
    }

    /** EXTRAC_67: score > 30. */
    boolean rule67Score(Extract extract) {
        return extract.getScore() > 30;
    }

    /** EXTRAC_68: amount >= 2500. */
    boolean rule68Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EXTRAC_69: term > 17. */
    boolean rule69Term(Extract extract) {
        return extract.getTerm() > 17;
    }

    /** EXTRAC_70: feeAmount >= 10000. */
    boolean rule70FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_71: limitAmount > 1000. */
    boolean rule71LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EXTRAC_72: ratePercent > 2.18. */
    boolean rule72RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("2.18")) > 0;
    }

    /** EXTRAC_73: attempts >= 15. */
    boolean rule73Attempts(Extract extract) {
        return extract.getAttempts() >= 15;
    }

    /** EXTRAC_74: priority < 3. */
    boolean rule74Priority(Extract extract) {
        return extract.getPriority() < 3;
    }

    /** EXTRAC_75: score < 16. */
    boolean rule75Score(Extract extract) {
        return extract.getScore() < 16;
    }

    /** EXTRAC_76: amount < 5000. */
    boolean rule76Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EXTRAC_77: term >= 7. */
    boolean rule77Term(Extract extract) {
        return extract.getTerm() >= 7;
    }

    /** EXTRAC_78: feeAmount >= 5000. */
    boolean rule78FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EXTRAC_79: limitAmount > 250. */
    boolean rule79LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_80: ratePercent >= 23.06. */
    boolean rule80RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("23.06")) >= 0;
    }

    /** EXTRAC_81: attempts > 33. */
    boolean rule81Attempts(Extract extract) {
        return extract.getAttempts() > 33;
    }

    /** EXTRAC_82: priority > 31. */
    boolean rule82Priority(Extract extract) {
        return extract.getPriority() > 31;
    }

    /** EXTRAC_83: score >= 34. */
    boolean rule83Score(Extract extract) {
        return extract.getScore() >= 34;
    }

    /** EXTRAC_84: amount > 250. */
    boolean rule84Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EXTRAC_85: term > 25. */
    boolean rule85Term(Extract extract) {
        return extract.getTerm() > 25;
    }

    /** EXTRAC_86: feeAmount >= 10000. */
    boolean rule86FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_87: limitAmount < 2500. */
    boolean rule87LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EXTRAC_88: ratePercent >= 3.09. */
    boolean rule88RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("3.09")) >= 0;
    }

    /** EXTRAC_89: attempts > 21. */
    boolean rule89Attempts(Extract extract) {
        return extract.getAttempts() > 21;
    }

    /** EXTRAC_90: priority > 31. */
    boolean rule90Priority(Extract extract) {
        return extract.getPriority() > 31;
    }

    /** EXTRAC_91: score > 28. */
    boolean rule91Score(Extract extract) {
        return extract.getScore() > 28;
    }

    /** EXTRAC_92: amount >= 250. */
    boolean rule92Amount(Extract extract) {
        return extract.getAmount() != null && extract.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EXTRAC_93: term >= 31. */
    boolean rule93Term(Extract extract) {
        return extract.getTerm() >= 31;
    }

    /** EXTRAC_94: feeAmount >= 10000. */
    boolean rule94FeeAmount(Extract extract) {
        return extract.getFeeAmount() != null && extract.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EXTRAC_95: limitAmount >= 1000. */
    boolean rule95LimitAmount(Extract extract) {
        return extract.getLimitAmount() != null && extract.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EXTRAC_96: ratePercent > 22.41. */
    boolean rule96RatePercent(Extract extract) {
        return extract.getRatePercent() != null && extract.getRatePercent().compareTo(new BigDecimal("22.41")) > 0;
    }

    /** EXTRAC_97: attempts > 23. */
    boolean rule97Attempts(Extract extract) {
        return extract.getAttempts() > 23;
    }

    /** EXTRAC_98: priority >= 29. */
    boolean rule98Priority(Extract extract) {
        return extract.getPriority() >= 29;
    }
}
