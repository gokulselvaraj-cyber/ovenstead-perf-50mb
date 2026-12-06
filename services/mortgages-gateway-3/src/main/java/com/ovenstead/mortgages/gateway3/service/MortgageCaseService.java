package com.ovenstead.mortgages.gateway3.service;

import com.ovenstead.mortgages.gateway3.domain.MortgageCase;
import com.ovenstead.mortgages.gateway3.repository.MortgageCaseRepository;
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
        if (rule1FeeAmount(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Amount(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3Attempts(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4RatePercent(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5Score(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6LimitAmount(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7Term(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8Priority(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9FeeAmount(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Amount(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11Attempts(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12RatePercent(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13Score(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14LimitAmount(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15Term(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16Priority(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17FeeAmount(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18Amount(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19Attempts(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20RatePercent(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21Score(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22LimitAmount(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23Term(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24Priority(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25FeeAmount(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26Amount(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27Attempts(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28RatePercent(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29Score(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30LimitAmount(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31Term(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32Priority(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33FeeAmount(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34Amount(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35Attempts(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36RatePercent(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37Score(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38LimitAmount(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39Term(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40Priority(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41FeeAmount(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42Amount(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43Attempts(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44RatePercent(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45Score(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46LimitAmount(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47Term(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48Priority(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49FeeAmount(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50Amount(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51Attempts(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52RatePercent(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53Score(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54LimitAmount(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55Term(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56Priority(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57FeeAmount(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58Amount(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59Attempts(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60RatePercent(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61Score(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62LimitAmount(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63Term(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64Priority(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65FeeAmount(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66Amount(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67Attempts(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68RatePercent(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69Score(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70LimitAmount(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71Term(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72Priority(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73FeeAmount(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74Amount(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75Attempts(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76RatePercent(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77Score(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78LimitAmount(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79Term(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80Priority(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81FeeAmount(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82Amount(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83Attempts(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84RatePercent(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85Score(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86LimitAmount(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87Term(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88Priority(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89FeeAmount(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90Amount(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91Attempts(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92RatePercent(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93Score(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94LimitAmount(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95Term(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96Priority(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97FeeAmount(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        return problems;
    }

    /** MORTGA_01: feeAmount > 500. */
    boolean rule1FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_02: amount >= 10000. */
    boolean rule2Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_03: attempts >= 33. */
    boolean rule3Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 33;
    }

    /** MORTGA_04: ratePercent >= 5.7. */
    boolean rule4RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("5.7")) >= 0;
    }

    /** MORTGA_05: score < 12. */
    boolean rule5Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 12;
    }

    /** MORTGA_06: limitAmount > 250. */
    boolean rule6LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_07: term > 8. */
    boolean rule7Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 8;
    }

    /** MORTGA_08: priority >= 12. */
    boolean rule8Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 12;
    }

    /** MORTGA_09: feeAmount < 500. */
    boolean rule9FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_10: amount < 250. */
    boolean rule10Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_11: attempts >= 22. */
    boolean rule11Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 22;
    }

    /** MORTGA_12: ratePercent > 2.29. */
    boolean rule12RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("2.29")) > 0;
    }

    /** MORTGA_13: score >= 20. */
    boolean rule13Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 20;
    }

    /** MORTGA_14: limitAmount < 1000. */
    boolean rule14LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_15: term < 12. */
    boolean rule15Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 12;
    }

    /** MORTGA_16: priority >= 19. */
    boolean rule16Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 19;
    }

    /** MORTGA_17: feeAmount > 5000. */
    boolean rule17FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_18: amount < 2500. */
    boolean rule18Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_19: attempts >= 21. */
    boolean rule19Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 21;
    }

    /** MORTGA_20: ratePercent >= 29.79. */
    boolean rule20RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("29.79")) >= 0;
    }

    /** MORTGA_21: score > 4. */
    boolean rule21Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 4;
    }

    /** MORTGA_22: limitAmount >= 1000. */
    boolean rule22LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_23: term > 34. */
    boolean rule23Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 34;
    }

    /** MORTGA_24: priority < 7. */
    boolean rule24Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 7;
    }

    /** MORTGA_25: feeAmount < 25000. */
    boolean rule25FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_26: amount < 25000. */
    boolean rule26Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_27: attempts > 8. */
    boolean rule27Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 8;
    }

    /** MORTGA_28: ratePercent < 13.08. */
    boolean rule28RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("13.08")) < 0;
    }

    /** MORTGA_29: score >= 29. */
    boolean rule29Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 29;
    }

    /** MORTGA_30: limitAmount < 5000. */
    boolean rule30LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_31: term > 24. */
    boolean rule31Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 24;
    }

    /** MORTGA_32: priority > 8. */
    boolean rule32Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 8;
    }

    /** MORTGA_33: feeAmount < 5000. */
    boolean rule33FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_34: amount > 25000. */
    boolean rule34Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_35: attempts < 34. */
    boolean rule35Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 34;
    }

    /** MORTGA_36: ratePercent < 28.86. */
    boolean rule36RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("28.86")) < 0;
    }

    /** MORTGA_37: score > 35. */
    boolean rule37Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 35;
    }

    /** MORTGA_38: limitAmount > 10000. */
    boolean rule38LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_39: term < 21. */
    boolean rule39Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 21;
    }

    /** MORTGA_40: priority < 2. */
    boolean rule40Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 2;
    }

    /** MORTGA_41: feeAmount < 5000. */
    boolean rule41FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_42: amount > 10000. */
    boolean rule42Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_43: attempts > 15. */
    boolean rule43Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 15;
    }

    /** MORTGA_44: ratePercent < 4.58. */
    boolean rule44RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("4.58")) < 0;
    }

    /** MORTGA_45: score < 14. */
    boolean rule45Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 14;
    }

    /** MORTGA_46: limitAmount >= 1000. */
    boolean rule46LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_47: term > 28. */
    boolean rule47Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 28;
    }

    /** MORTGA_48: priority >= 40. */
    boolean rule48Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 40;
    }

    /** MORTGA_49: feeAmount > 10000. */
    boolean rule49FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_50: amount < 10000. */
    boolean rule50Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_51: attempts >= 36. */
    boolean rule51Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 36;
    }

    /** MORTGA_52: ratePercent > 28.52. */
    boolean rule52RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("28.52")) > 0;
    }

    /** MORTGA_53: score < 19. */
    boolean rule53Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 19;
    }

    /** MORTGA_54: limitAmount < 2500. */
    boolean rule54LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_55: term > 15. */
    boolean rule55Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 15;
    }

    /** MORTGA_56: priority > 2. */
    boolean rule56Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 2;
    }

    /** MORTGA_57: feeAmount < 1000. */
    boolean rule57FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_58: amount < 25000. */
    boolean rule58Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_59: attempts < 14. */
    boolean rule59Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 14;
    }

    /** MORTGA_60: ratePercent < 6.02. */
    boolean rule60RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("6.02")) < 0;
    }

    /** MORTGA_61: score < 8. */
    boolean rule61Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 8;
    }

    /** MORTGA_62: limitAmount < 25000. */
    boolean rule62LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_63: term < 3. */
    boolean rule63Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 3;
    }

    /** MORTGA_64: priority > 35. */
    boolean rule64Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 35;
    }

    /** MORTGA_65: feeAmount > 1000. */
    boolean rule65FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_66: amount >= 1000. */
    boolean rule66Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_67: attempts > 24. */
    boolean rule67Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 24;
    }

    /** MORTGA_68: ratePercent >= 16.72. */
    boolean rule68RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("16.72")) >= 0;
    }

    /** MORTGA_69: score < 22. */
    boolean rule69Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 22;
    }

    /** MORTGA_70: limitAmount < 1000. */
    boolean rule70LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_71: term >= 27. */
    boolean rule71Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 27;
    }

    /** MORTGA_72: priority > 11. */
    boolean rule72Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 11;
    }

    /** MORTGA_73: feeAmount > 500. */
    boolean rule73FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_74: amount < 5000. */
    boolean rule74Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_75: attempts > 34. */
    boolean rule75Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 34;
    }

    /** MORTGA_76: ratePercent > 13.89. */
    boolean rule76RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("13.89")) > 0;
    }

    /** MORTGA_77: score >= 13. */
    boolean rule77Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 13;
    }

    /** MORTGA_78: limitAmount > 2500. */
    boolean rule78LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_79: term > 18. */
    boolean rule79Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 18;
    }

    /** MORTGA_80: priority >= 3. */
    boolean rule80Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 3;
    }

    /** MORTGA_81: feeAmount < 5000. */
    boolean rule81FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_82: amount < 250. */
    boolean rule82Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_83: attempts < 21. */
    boolean rule83Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 21;
    }

    /** MORTGA_84: ratePercent > 8.18. */
    boolean rule84RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("8.18")) > 0;
    }

    /** MORTGA_85: score >= 22. */
    boolean rule85Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 22;
    }

    /** MORTGA_86: limitAmount >= 1000. */
    boolean rule86LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_87: term > 21. */
    boolean rule87Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 21;
    }

    /** MORTGA_88: priority >= 30. */
    boolean rule88Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 30;
    }

    /** MORTGA_89: feeAmount < 2500. */
    boolean rule89FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_90: amount >= 10000. */
    boolean rule90Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_91: attempts >= 16. */
    boolean rule91Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 16;
    }

    /** MORTGA_92: ratePercent >= 16.07. */
    boolean rule92RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("16.07")) >= 0;
    }

    /** MORTGA_93: score >= 15. */
    boolean rule93Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 15;
    }

    /** MORTGA_94: limitAmount < 25000. */
    boolean rule94LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_95: term < 14. */
    boolean rule95Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 14;
    }

    /** MORTGA_96: priority >= 27. */
    boolean rule96Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 27;
    }

    /** MORTGA_97: feeAmount > 5000. */
    boolean rule97FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}
