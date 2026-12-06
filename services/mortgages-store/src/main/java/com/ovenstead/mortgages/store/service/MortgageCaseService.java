package com.ovenstead.mortgages.store.service;

import com.ovenstead.mortgages.store.domain.MortgageCase;
import com.ovenstead.mortgages.store.repository.MortgageCaseRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for MortgageCase. Thresholds agreed with the mortgages product owner. */
public class MortgageCaseService {

    private final MortgageCaseRepository repository;

    public MortgageCaseService(MortgageCaseRepository repository) {
        this.repository = repository;
    }

    public MortgageCase create(MortgageCase mortgageCase) {
        List<String> problems = validate(mortgageCase);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(mortgageCase);
    }

    public List<String> validate(MortgageCase mortgageCase) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Term(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3Amount(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4FeeAmount(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5Attempts(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6RatePercent(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7LimitAmount(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8Score(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9Priority(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Term(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11Amount(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12FeeAmount(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13Attempts(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14RatePercent(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15LimitAmount(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16Score(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17Priority(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18Term(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19Amount(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20FeeAmount(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21Attempts(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22RatePercent(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23LimitAmount(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24Score(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25Priority(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26Term(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27Amount(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28FeeAmount(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29Attempts(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30RatePercent(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31LimitAmount(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32Score(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33Priority(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34Term(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35Amount(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36FeeAmount(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37Attempts(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38RatePercent(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39LimitAmount(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40Score(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41Priority(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42Term(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43Amount(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44FeeAmount(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45Attempts(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46RatePercent(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47LimitAmount(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48Score(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49Priority(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50Term(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51Amount(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52FeeAmount(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53Attempts(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54RatePercent(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55LimitAmount(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56Score(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57Priority(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58Term(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59Amount(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60FeeAmount(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61Attempts(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62RatePercent(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63LimitAmount(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64Score(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65Priority(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66Term(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67Amount(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68FeeAmount(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69Attempts(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70RatePercent(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71LimitAmount(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72Score(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73Priority(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74Term(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75Amount(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76FeeAmount(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77Attempts(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78RatePercent(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79LimitAmount(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80Score(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81Priority(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82Term(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83Amount(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84FeeAmount(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85Attempts(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86RatePercent(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87LimitAmount(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88Score(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89Priority(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90Term(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91Amount(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92FeeAmount(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93Attempts(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94RatePercent(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95LimitAmount(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96Score(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97Priority(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        if (rule98Term(mortgageCase)) {
            problems.add("MORTGA_98");
        }
        return problems;
    }

    /** MORTGA_01: priority >= 37. */
    boolean rule1Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 37;
    }

    /** MORTGA_02: term > 18. */
    boolean rule2Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 18;
    }

    /** MORTGA_03: amount < 250. */
    boolean rule3Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_04: feeAmount > 1000. */
    boolean rule4FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_05: attempts > 27. */
    boolean rule5Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 27;
    }

    /** MORTGA_06: ratePercent >= 27.81. */
    boolean rule6RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("27.81")) >= 0;
    }

    /** MORTGA_07: limitAmount < 1000. */
    boolean rule7LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_08: score > 26. */
    boolean rule8Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 26;
    }

    /** MORTGA_09: priority < 22. */
    boolean rule9Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 22;
    }

    /** MORTGA_10: term > 40. */
    boolean rule10Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 40;
    }

    /** MORTGA_11: amount >= 25000. */
    boolean rule11Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_12: feeAmount < 5000. */
    boolean rule12FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_13: attempts < 8. */
    boolean rule13Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 8;
    }

    /** MORTGA_14: ratePercent >= 21.15. */
    boolean rule14RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("21.15")) >= 0;
    }

    /** MORTGA_15: limitAmount >= 250. */
    boolean rule15LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MORTGA_16: score >= 34. */
    boolean rule16Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 34;
    }

    /** MORTGA_17: priority >= 35. */
    boolean rule17Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 35;
    }

    /** MORTGA_18: term > 23. */
    boolean rule18Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 23;
    }

    /** MORTGA_19: amount < 25000. */
    boolean rule19Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_20: feeAmount < 1000. */
    boolean rule20FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_21: attempts < 29. */
    boolean rule21Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 29;
    }

    /** MORTGA_22: ratePercent < 14.99. */
    boolean rule22RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.99")) < 0;
    }

    /** MORTGA_23: limitAmount > 500. */
    boolean rule23LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_24: score < 38. */
    boolean rule24Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 38;
    }

    /** MORTGA_25: priority >= 10. */
    boolean rule25Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 10;
    }

    /** MORTGA_26: term >= 15. */
    boolean rule26Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 15;
    }

    /** MORTGA_27: amount > 5000. */
    boolean rule27Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_28: feeAmount >= 5000. */
    boolean rule28FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_29: attempts > 2. */
    boolean rule29Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 2;
    }

    /** MORTGA_30: ratePercent > 11.47. */
    boolean rule30RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("11.47")) > 0;
    }

    /** MORTGA_31: limitAmount > 25000. */
    boolean rule31LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_32: score >= 12. */
    boolean rule32Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 12;
    }

    /** MORTGA_33: priority < 39. */
    boolean rule33Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 39;
    }

    /** MORTGA_34: term >= 10. */
    boolean rule34Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 10;
    }

    /** MORTGA_35: amount > 500. */
    boolean rule35Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_36: feeAmount >= 1000. */
    boolean rule36FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_37: attempts < 29. */
    boolean rule37Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 29;
    }

    /** MORTGA_38: ratePercent < 21.94. */
    boolean rule38RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("21.94")) < 0;
    }

    /** MORTGA_39: limitAmount < 10000. */
    boolean rule39LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_40: score > 15. */
    boolean rule40Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 15;
    }

    /** MORTGA_41: priority < 17. */
    boolean rule41Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 17;
    }

    /** MORTGA_42: term >= 30. */
    boolean rule42Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 30;
    }

    /** MORTGA_43: amount > 5000. */
    boolean rule43Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_44: feeAmount > 5000. */
    boolean rule44FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_45: attempts < 26. */
    boolean rule45Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 26;
    }

    /** MORTGA_46: ratePercent < 29.77. */
    boolean rule46RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("29.77")) < 0;
    }

    /** MORTGA_47: limitAmount >= 1000. */
    boolean rule47LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_48: score > 25. */
    boolean rule48Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 25;
    }

    /** MORTGA_49: priority > 10. */
    boolean rule49Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 10;
    }

    /** MORTGA_50: term >= 40. */
    boolean rule50Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 40;
    }

    /** MORTGA_51: amount >= 2500. */
    boolean rule51Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MORTGA_52: feeAmount > 2500. */
    boolean rule52FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_53: attempts >= 34. */
    boolean rule53Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 34;
    }

    /** MORTGA_54: ratePercent < 6.3. */
    boolean rule54RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("6.3")) < 0;
    }

    /** MORTGA_55: limitAmount < 25000. */
    boolean rule55LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_56: score >= 21. */
    boolean rule56Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 21;
    }

    /** MORTGA_57: priority >= 38. */
    boolean rule57Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 38;
    }

    /** MORTGA_58: term > 6. */
    boolean rule58Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 6;
    }

    /** MORTGA_59: amount > 25000. */
    boolean rule59Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_60: feeAmount < 2500. */
    boolean rule60FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_61: attempts > 14. */
    boolean rule61Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 14;
    }

    /** MORTGA_62: ratePercent > 28.31. */
    boolean rule62RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("28.31")) > 0;
    }

    /** MORTGA_63: limitAmount < 1000. */
    boolean rule63LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_64: score > 20. */
    boolean rule64Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 20;
    }

    /** MORTGA_65: priority < 25. */
    boolean rule65Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 25;
    }

    /** MORTGA_66: term >= 40. */
    boolean rule66Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 40;
    }

    /** MORTGA_67: amount > 250. */
    boolean rule67Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_68: feeAmount < 25000. */
    boolean rule68FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_69: attempts > 40. */
    boolean rule69Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 40;
    }

    /** MORTGA_70: ratePercent >= 11.01. */
    boolean rule70RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("11.01")) >= 0;
    }

    /** MORTGA_71: limitAmount >= 25000. */
    boolean rule71LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_72: score < 31. */
    boolean rule72Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 31;
    }

    /** MORTGA_73: priority >= 4. */
    boolean rule73Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 4;
    }

    /** MORTGA_74: term > 8. */
    boolean rule74Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 8;
    }

    /** MORTGA_75: amount > 10000. */
    boolean rule75Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_76: feeAmount < 2500. */
    boolean rule76FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_77: attempts >= 19. */
    boolean rule77Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 19;
    }

    /** MORTGA_78: ratePercent > 6.1. */
    boolean rule78RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("6.1")) > 0;
    }

    /** MORTGA_79: limitAmount > 250. */
    boolean rule79LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_80: score < 22. */
    boolean rule80Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 22;
    }

    /** MORTGA_81: priority >= 37. */
    boolean rule81Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 37;
    }

    /** MORTGA_82: term >= 28. */
    boolean rule82Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 28;
    }

    /** MORTGA_83: amount >= 25000. */
    boolean rule83Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_84: feeAmount > 500. */
    boolean rule84FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_85: attempts >= 16. */
    boolean rule85Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 16;
    }

    /** MORTGA_86: ratePercent < 0.99. */
    boolean rule86RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("0.99")) < 0;
    }

    /** MORTGA_87: limitAmount >= 5000. */
    boolean rule87LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_88: score >= 13. */
    boolean rule88Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 13;
    }

    /** MORTGA_89: priority >= 4. */
    boolean rule89Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 4;
    }

    /** MORTGA_90: term < 15. */
    boolean rule90Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 15;
    }

    /** MORTGA_91: amount >= 5000. */
    boolean rule91Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_92: feeAmount < 1000. */
    boolean rule92FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_93: attempts > 8. */
    boolean rule93Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 8;
    }

    /** MORTGA_94: ratePercent < 27.29. */
    boolean rule94RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("27.29")) < 0;
    }

    /** MORTGA_95: limitAmount < 1000. */
    boolean rule95LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_96: score >= 13. */
    boolean rule96Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 13;
    }

    /** MORTGA_97: priority < 2. */
    boolean rule97Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 2;
    }

    /** MORTGA_98: term < 13. */
    boolean rule98Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 13;
    }
}
