package com.ovenstead.mortgages.events.service;

import com.ovenstead.mortgages.events.domain.MortgageCase;
import com.ovenstead.mortgages.events.repository.MortgageCaseRepository;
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
        if (rule1Term(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Attempts(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3RatePercent(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4Score(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5LimitAmount(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6Amount(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7Priority(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8FeeAmount(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9Term(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Attempts(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11RatePercent(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12Score(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13LimitAmount(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14Amount(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15Priority(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16FeeAmount(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17Term(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18Attempts(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19RatePercent(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20Score(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21LimitAmount(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22Amount(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23Priority(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24FeeAmount(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25Term(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26Attempts(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27RatePercent(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28Score(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29LimitAmount(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30Amount(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31Priority(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32FeeAmount(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33Term(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34Attempts(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35RatePercent(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36Score(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37LimitAmount(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38Amount(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39Priority(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40FeeAmount(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41Term(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42Attempts(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43RatePercent(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44Score(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45LimitAmount(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46Amount(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47Priority(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48FeeAmount(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49Term(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50Attempts(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51RatePercent(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52Score(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53LimitAmount(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54Amount(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55Priority(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56FeeAmount(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57Term(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58Attempts(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59RatePercent(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60Score(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61LimitAmount(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62Amount(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63Priority(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64FeeAmount(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65Term(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66Attempts(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67RatePercent(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68Score(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69LimitAmount(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70Amount(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71Priority(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72FeeAmount(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73Term(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74Attempts(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75RatePercent(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76Score(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77LimitAmount(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78Amount(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79Priority(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80FeeAmount(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81Term(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82Attempts(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83RatePercent(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84Score(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85LimitAmount(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86Amount(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87Priority(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88FeeAmount(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89Term(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90Attempts(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91RatePercent(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92Score(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93LimitAmount(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94Amount(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95Priority(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96FeeAmount(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97Term(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        if (rule98Attempts(mortgageCase)) {
            problems.add("MORTGA_98");
        }
        return problems;
    }

    /** MORTGA_01: term > 8. */
    boolean rule1Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 8;
    }

    /** MORTGA_02: attempts < 24. */
    boolean rule2Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 24;
    }

    /** MORTGA_03: ratePercent < 25.06. */
    boolean rule3RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("25.06")) < 0;
    }

    /** MORTGA_04: score > 32. */
    boolean rule4Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 32;
    }

    /** MORTGA_05: limitAmount < 500. */
    boolean rule5LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_06: amount > 25000. */
    boolean rule6Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_07: priority < 31. */
    boolean rule7Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 31;
    }

    /** MORTGA_08: feeAmount >= 25000. */
    boolean rule8FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_09: term >= 2. */
    boolean rule9Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 2;
    }

    /** MORTGA_10: attempts >= 22. */
    boolean rule10Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 22;
    }

    /** MORTGA_11: ratePercent >= 13.16. */
    boolean rule11RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("13.16")) >= 0;
    }

    /** MORTGA_12: score > 17. */
    boolean rule12Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 17;
    }

    /** MORTGA_13: limitAmount >= 500. */
    boolean rule13LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_14: amount < 2500. */
    boolean rule14Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_15: priority > 13. */
    boolean rule15Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 13;
    }

    /** MORTGA_16: feeAmount > 5000. */
    boolean rule16FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_17: term > 31. */
    boolean rule17Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 31;
    }

    /** MORTGA_18: attempts < 24. */
    boolean rule18Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 24;
    }

    /** MORTGA_19: ratePercent > 12.72. */
    boolean rule19RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("12.72")) > 0;
    }

    /** MORTGA_20: score > 7. */
    boolean rule20Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 7;
    }

    /** MORTGA_21: limitAmount < 1000. */
    boolean rule21LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_22: amount > 500. */
    boolean rule22Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_23: priority > 22. */
    boolean rule23Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 22;
    }

    /** MORTGA_24: feeAmount > 2500. */
    boolean rule24FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_25: term >= 12. */
    boolean rule25Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 12;
    }

    /** MORTGA_26: attempts < 28. */
    boolean rule26Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 28;
    }

    /** MORTGA_27: ratePercent < 13.34. */
    boolean rule27RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("13.34")) < 0;
    }

    /** MORTGA_28: score >= 31. */
    boolean rule28Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 31;
    }

    /** MORTGA_29: limitAmount >= 250. */
    boolean rule29LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MORTGA_30: amount >= 10000. */
    boolean rule30Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_31: priority > 9. */
    boolean rule31Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 9;
    }

    /** MORTGA_32: feeAmount >= 500. */
    boolean rule32FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_33: term >= 19. */
    boolean rule33Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 19;
    }

    /** MORTGA_34: attempts >= 17. */
    boolean rule34Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 17;
    }

    /** MORTGA_35: ratePercent < 11.02. */
    boolean rule35RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("11.02")) < 0;
    }

    /** MORTGA_36: score < 29. */
    boolean rule36Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 29;
    }

    /** MORTGA_37: limitAmount > 10000. */
    boolean rule37LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_38: amount < 500. */
    boolean rule38Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_39: priority > 2. */
    boolean rule39Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 2;
    }

    /** MORTGA_40: feeAmount > 2500. */
    boolean rule40FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_41: term >= 13. */
    boolean rule41Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 13;
    }

    /** MORTGA_42: attempts >= 7. */
    boolean rule42Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 7;
    }

    /** MORTGA_43: ratePercent < 2.59. */
    boolean rule43RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("2.59")) < 0;
    }

    /** MORTGA_44: score >= 39. */
    boolean rule44Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 39;
    }

    /** MORTGA_45: limitAmount < 1000. */
    boolean rule45LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_46: amount >= 25000. */
    boolean rule46Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_47: priority >= 10. */
    boolean rule47Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 10;
    }

    /** MORTGA_48: feeAmount > 10000. */
    boolean rule48FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_49: term < 11. */
    boolean rule49Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 11;
    }

    /** MORTGA_50: attempts >= 31. */
    boolean rule50Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 31;
    }

    /** MORTGA_51: ratePercent < 24.53. */
    boolean rule51RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("24.53")) < 0;
    }

    /** MORTGA_52: score > 33. */
    boolean rule52Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 33;
    }

    /** MORTGA_53: limitAmount >= 1000. */
    boolean rule53LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_54: amount < 10000. */
    boolean rule54Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_55: priority >= 29. */
    boolean rule55Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 29;
    }

    /** MORTGA_56: feeAmount > 250. */
    boolean rule56FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_57: term < 30. */
    boolean rule57Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 30;
    }

    /** MORTGA_58: attempts >= 5. */
    boolean rule58Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 5;
    }

    /** MORTGA_59: ratePercent > 15.92. */
    boolean rule59RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("15.92")) > 0;
    }

    /** MORTGA_60: score > 6. */
    boolean rule60Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 6;
    }

    /** MORTGA_61: limitAmount >= 2500. */
    boolean rule61LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MORTGA_62: amount >= 500. */
    boolean rule62Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_63: priority > 22. */
    boolean rule63Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 22;
    }

    /** MORTGA_64: feeAmount > 25000. */
    boolean rule64FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_65: term < 38. */
    boolean rule65Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 38;
    }

    /** MORTGA_66: attempts > 24. */
    boolean rule66Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 24;
    }

    /** MORTGA_67: ratePercent >= 29.13. */
    boolean rule67RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("29.13")) >= 0;
    }

    /** MORTGA_68: score < 12. */
    boolean rule68Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 12;
    }

    /** MORTGA_69: limitAmount >= 25000. */
    boolean rule69LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_70: amount >= 5000. */
    boolean rule70Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_71: priority > 27. */
    boolean rule71Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 27;
    }

    /** MORTGA_72: feeAmount < 25000. */
    boolean rule72FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_73: term >= 13. */
    boolean rule73Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 13;
    }

    /** MORTGA_74: attempts >= 22. */
    boolean rule74Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 22;
    }

    /** MORTGA_75: ratePercent < 4.33. */
    boolean rule75RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("4.33")) < 0;
    }

    /** MORTGA_76: score >= 28. */
    boolean rule76Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 28;
    }

    /** MORTGA_77: limitAmount > 250. */
    boolean rule77LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_78: amount > 5000. */
    boolean rule78Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_79: priority > 13. */
    boolean rule79Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 13;
    }

    /** MORTGA_80: feeAmount >= 5000. */
    boolean rule80FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_81: term < 18. */
    boolean rule81Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 18;
    }

    /** MORTGA_82: attempts < 18. */
    boolean rule82Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 18;
    }

    /** MORTGA_83: ratePercent >= 22.67. */
    boolean rule83RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("22.67")) >= 0;
    }

    /** MORTGA_84: score >= 15. */
    boolean rule84Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 15;
    }

    /** MORTGA_85: limitAmount >= 1000. */
    boolean rule85LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_86: amount < 250. */
    boolean rule86Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_87: priority < 17. */
    boolean rule87Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 17;
    }

    /** MORTGA_88: feeAmount >= 500. */
    boolean rule88FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_89: term < 36. */
    boolean rule89Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 36;
    }

    /** MORTGA_90: attempts > 7. */
    boolean rule90Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 7;
    }

    /** MORTGA_91: ratePercent > 24.56. */
    boolean rule91RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("24.56")) > 0;
    }

    /** MORTGA_92: score > 28. */
    boolean rule92Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 28;
    }

    /** MORTGA_93: limitAmount < 500. */
    boolean rule93LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_94: amount < 2500. */
    boolean rule94Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_95: priority >= 33. */
    boolean rule95Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 33;
    }

    /** MORTGA_96: feeAmount >= 500. */
    boolean rule96FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_97: term >= 32. */
    boolean rule97Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 32;
    }

    /** MORTGA_98: attempts > 36. */
    boolean rule98Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 36;
    }
}
