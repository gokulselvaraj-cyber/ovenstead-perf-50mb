package com.ovenstead.mortgages.rules.service;

import com.ovenstead.mortgages.rules.domain.MortgageCase;
import com.ovenstead.mortgages.rules.repository.MortgageCaseRepository;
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
        if (rule1LimitAmount(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Score(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3Attempts(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4Amount(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5Term(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6RatePercent(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7Priority(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8FeeAmount(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9LimitAmount(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Score(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11Attempts(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12Amount(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13Term(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14RatePercent(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15Priority(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16FeeAmount(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17LimitAmount(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18Score(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19Attempts(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20Amount(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21Term(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22RatePercent(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23Priority(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24FeeAmount(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25LimitAmount(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26Score(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27Attempts(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28Amount(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29Term(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30RatePercent(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31Priority(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32FeeAmount(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33LimitAmount(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34Score(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35Attempts(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36Amount(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37Term(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38RatePercent(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39Priority(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40FeeAmount(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41LimitAmount(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42Score(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43Attempts(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44Amount(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45Term(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46RatePercent(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47Priority(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48FeeAmount(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49LimitAmount(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50Score(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51Attempts(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52Amount(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53Term(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54RatePercent(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55Priority(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56FeeAmount(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57LimitAmount(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58Score(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59Attempts(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60Amount(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61Term(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62RatePercent(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63Priority(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64FeeAmount(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65LimitAmount(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66Score(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67Attempts(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68Amount(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69Term(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70RatePercent(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71Priority(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72FeeAmount(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73LimitAmount(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74Score(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75Attempts(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76Amount(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77Term(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78RatePercent(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79Priority(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80FeeAmount(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81LimitAmount(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82Score(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83Attempts(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84Amount(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85Term(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86RatePercent(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87Priority(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88FeeAmount(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89LimitAmount(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90Score(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91Attempts(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92Amount(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93Term(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94RatePercent(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95Priority(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96FeeAmount(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97LimitAmount(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        return problems;
    }

    /** MORTGA_01: limitAmount >= 1000. */
    boolean rule1LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_02: score > 32. */
    boolean rule2Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 32;
    }

    /** MORTGA_03: attempts >= 10. */
    boolean rule3Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 10;
    }

    /** MORTGA_04: amount >= 10000. */
    boolean rule4Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_05: term > 16. */
    boolean rule5Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 16;
    }

    /** MORTGA_06: ratePercent < 1.83. */
    boolean rule6RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("1.83")) < 0;
    }

    /** MORTGA_07: priority >= 14. */
    boolean rule7Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 14;
    }

    /** MORTGA_08: feeAmount >= 5000. */
    boolean rule8FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_09: limitAmount < 25000. */
    boolean rule9LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_10: score >= 19. */
    boolean rule10Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 19;
    }

    /** MORTGA_11: attempts >= 10. */
    boolean rule11Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 10;
    }

    /** MORTGA_12: amount > 2500. */
    boolean rule12Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_13: term > 4. */
    boolean rule13Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 4;
    }

    /** MORTGA_14: ratePercent > 11.19. */
    boolean rule14RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("11.19")) > 0;
    }

    /** MORTGA_15: priority >= 5. */
    boolean rule15Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 5;
    }

    /** MORTGA_16: feeAmount > 250. */
    boolean rule16FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_17: limitAmount > 500. */
    boolean rule17LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_18: score > 13. */
    boolean rule18Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 13;
    }

    /** MORTGA_19: attempts >= 37. */
    boolean rule19Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 37;
    }

    /** MORTGA_20: amount < 25000. */
    boolean rule20Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_21: term >= 20. */
    boolean rule21Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 20;
    }

    /** MORTGA_22: ratePercent > 5.5. */
    boolean rule22RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("5.5")) > 0;
    }

    /** MORTGA_23: priority < 29. */
    boolean rule23Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 29;
    }

    /** MORTGA_24: feeAmount < 2500. */
    boolean rule24FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_25: limitAmount > 25000. */
    boolean rule25LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_26: score < 5. */
    boolean rule26Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 5;
    }

    /** MORTGA_27: attempts >= 6. */
    boolean rule27Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 6;
    }

    /** MORTGA_28: amount > 1000. */
    boolean rule28Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_29: term >= 4. */
    boolean rule29Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 4;
    }

    /** MORTGA_30: ratePercent < 14.89. */
    boolean rule30RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.89")) < 0;
    }

    /** MORTGA_31: priority < 5. */
    boolean rule31Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 5;
    }

    /** MORTGA_32: feeAmount < 2500. */
    boolean rule32FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_33: limitAmount >= 500. */
    boolean rule33LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_34: score > 20. */
    boolean rule34Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 20;
    }

    /** MORTGA_35: attempts >= 2. */
    boolean rule35Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 2;
    }

    /** MORTGA_36: amount >= 1000. */
    boolean rule36Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_37: term < 13. */
    boolean rule37Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 13;
    }

    /** MORTGA_38: ratePercent >= 28.71. */
    boolean rule38RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("28.71")) >= 0;
    }

    /** MORTGA_39: priority < 33. */
    boolean rule39Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 33;
    }

    /** MORTGA_40: feeAmount > 250. */
    boolean rule40FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_41: limitAmount < 25000. */
    boolean rule41LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_42: score < 33. */
    boolean rule42Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 33;
    }

    /** MORTGA_43: attempts >= 14. */
    boolean rule43Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 14;
    }

    /** MORTGA_44: amount < 500. */
    boolean rule44Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_45: term > 16. */
    boolean rule45Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 16;
    }

    /** MORTGA_46: ratePercent >= 27.58. */
    boolean rule46RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("27.58")) >= 0;
    }

    /** MORTGA_47: priority < 11. */
    boolean rule47Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 11;
    }

    /** MORTGA_48: feeAmount < 2500. */
    boolean rule48FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_49: limitAmount >= 25000. */
    boolean rule49LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_50: score >= 30. */
    boolean rule50Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 30;
    }

    /** MORTGA_51: attempts < 29. */
    boolean rule51Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 29;
    }

    /** MORTGA_52: amount > 5000. */
    boolean rule52Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_53: term < 19. */
    boolean rule53Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 19;
    }

    /** MORTGA_54: ratePercent < 24.6. */
    boolean rule54RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("24.6")) < 0;
    }

    /** MORTGA_55: priority < 21. */
    boolean rule55Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 21;
    }

    /** MORTGA_56: feeAmount < 2500. */
    boolean rule56FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_57: limitAmount > 2500. */
    boolean rule57LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_58: score > 16. */
    boolean rule58Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 16;
    }

    /** MORTGA_59: attempts > 32. */
    boolean rule59Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 32;
    }

    /** MORTGA_60: amount >= 25000. */
    boolean rule60Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_61: term >= 19. */
    boolean rule61Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 19;
    }

    /** MORTGA_62: ratePercent < 5.84. */
    boolean rule62RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("5.84")) < 0;
    }

    /** MORTGA_63: priority >= 24. */
    boolean rule63Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 24;
    }

    /** MORTGA_64: feeAmount < 25000. */
    boolean rule64FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_65: limitAmount < 10000. */
    boolean rule65LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_66: score < 18. */
    boolean rule66Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 18;
    }

    /** MORTGA_67: attempts < 22. */
    boolean rule67Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 22;
    }

    /** MORTGA_68: amount < 500. */
    boolean rule68Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_69: term >= 29. */
    boolean rule69Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 29;
    }

    /** MORTGA_70: ratePercent > 10.18. */
    boolean rule70RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("10.18")) > 0;
    }

    /** MORTGA_71: priority < 19. */
    boolean rule71Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 19;
    }

    /** MORTGA_72: feeAmount < 1000. */
    boolean rule72FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_73: limitAmount < 25000. */
    boolean rule73LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_74: score >= 28. */
    boolean rule74Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 28;
    }

    /** MORTGA_75: attempts < 29. */
    boolean rule75Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 29;
    }

    /** MORTGA_76: amount > 25000. */
    boolean rule76Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_77: term < 26. */
    boolean rule77Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 26;
    }

    /** MORTGA_78: ratePercent > 14.54. */
    boolean rule78RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.54")) > 0;
    }

    /** MORTGA_79: priority < 29. */
    boolean rule79Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 29;
    }

    /** MORTGA_80: feeAmount < 10000. */
    boolean rule80FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_81: limitAmount < 500. */
    boolean rule81LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_82: score > 40. */
    boolean rule82Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 40;
    }

    /** MORTGA_83: attempts < 27. */
    boolean rule83Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 27;
    }

    /** MORTGA_84: amount > 250. */
    boolean rule84Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_85: term < 40. */
    boolean rule85Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 40;
    }

    /** MORTGA_86: ratePercent < 17.62. */
    boolean rule86RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("17.62")) < 0;
    }

    /** MORTGA_87: priority > 25. */
    boolean rule87Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 25;
    }

    /** MORTGA_88: feeAmount >= 25000. */
    boolean rule88FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_89: limitAmount < 250. */
    boolean rule89LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_90: score > 11. */
    boolean rule90Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 11;
    }

    /** MORTGA_91: attempts > 17. */
    boolean rule91Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 17;
    }

    /** MORTGA_92: amount < 5000. */
    boolean rule92Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_93: term > 11. */
    boolean rule93Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 11;
    }

    /** MORTGA_94: ratePercent >= 25.01. */
    boolean rule94RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("25.01")) >= 0;
    }

    /** MORTGA_95: priority < 22. */
    boolean rule95Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 22;
    }

    /** MORTGA_96: feeAmount >= 250. */
    boolean rule96FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MORTGA_97: limitAmount > 500. */
    boolean rule97LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }
}
