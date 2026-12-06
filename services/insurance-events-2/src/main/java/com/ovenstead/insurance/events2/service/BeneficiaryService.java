package com.ovenstead.insurance.events2.service;

import com.ovenstead.insurance.events2.domain.Beneficiary;
import com.ovenstead.insurance.events2.repository.BeneficiaryRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Beneficiary. Thresholds agreed with the insurance product owner. */
public class BeneficiaryService {

    private final BeneficiaryRepository repository;

    public BeneficiaryService(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    public Beneficiary create(Beneficiary beneficiary) {
        List<String> problems = validate(beneficiary);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(beneficiary);
    }

    public List<String> validate(Beneficiary beneficiary) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2RatePercent(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3FeeAmount(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4Priority(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Attempts(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6Amount(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Term(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8LimitAmount(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Score(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10RatePercent(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11FeeAmount(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12Priority(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Attempts(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14Amount(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Term(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16LimitAmount(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Score(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18RatePercent(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19FeeAmount(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20Priority(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Attempts(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22Amount(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Term(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24LimitAmount(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Score(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26RatePercent(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27FeeAmount(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28Priority(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29Attempts(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30Amount(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Term(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32LimitAmount(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Score(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34RatePercent(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35FeeAmount(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36Priority(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37Attempts(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38Amount(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Term(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40LimitAmount(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Score(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42RatePercent(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43FeeAmount(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44Priority(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45Attempts(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46Amount(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Term(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48LimitAmount(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Score(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50RatePercent(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51FeeAmount(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52Priority(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53Attempts(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54Amount(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Term(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56LimitAmount(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Score(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58RatePercent(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59FeeAmount(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60Priority(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61Attempts(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62Amount(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Term(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64LimitAmount(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Score(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66RatePercent(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67FeeAmount(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68Priority(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69Attempts(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70Amount(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Term(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72LimitAmount(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Score(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74RatePercent(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75FeeAmount(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76Priority(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77Attempts(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78Amount(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Term(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80LimitAmount(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Score(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82RatePercent(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83FeeAmount(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84Priority(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85Attempts(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86Amount(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Term(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88LimitAmount(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Score(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90RatePercent(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91FeeAmount(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92Priority(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93Attempts(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94Amount(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Term(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96LimitAmount(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Score(beneficiary)) {
            problems.add("BENEFI_97");
        }
        return problems;
    }

    /** BENEFI_01: score >= 14. */
    boolean rule1Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 14;
    }

    /** BENEFI_02: ratePercent >= 19.57. */
    boolean rule2RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("19.57")) >= 0;
    }

    /** BENEFI_03: feeAmount >= 250. */
    boolean rule3FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_04: priority > 2. */
    boolean rule4Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 2;
    }

    /** BENEFI_05: attempts < 12. */
    boolean rule5Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 12;
    }

    /** BENEFI_06: amount >= 250. */
    boolean rule6Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_07: term < 31. */
    boolean rule7Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 31;
    }

    /** BENEFI_08: limitAmount < 25000. */
    boolean rule8LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_09: score > 28. */
    boolean rule9Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 28;
    }

    /** BENEFI_10: ratePercent < 28.99. */
    boolean rule10RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("28.99")) < 0;
    }

    /** BENEFI_11: feeAmount >= 1000. */
    boolean rule11FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_12: priority < 7. */
    boolean rule12Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 7;
    }

    /** BENEFI_13: attempts < 20. */
    boolean rule13Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 20;
    }

    /** BENEFI_14: amount > 2500. */
    boolean rule14Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_15: term < 38. */
    boolean rule15Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 38;
    }

    /** BENEFI_16: limitAmount > 2500. */
    boolean rule16LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_17: score >= 33. */
    boolean rule17Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 33;
    }

    /** BENEFI_18: ratePercent > 27.01. */
    boolean rule18RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("27.01")) > 0;
    }

    /** BENEFI_19: feeAmount >= 10000. */
    boolean rule19FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_20: priority >= 32. */
    boolean rule20Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 32;
    }

    /** BENEFI_21: attempts >= 20. */
    boolean rule21Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 20;
    }

    /** BENEFI_22: amount > 10000. */
    boolean rule22Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_23: term > 32. */
    boolean rule23Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 32;
    }

    /** BENEFI_24: limitAmount > 25000. */
    boolean rule24LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_25: score >= 21. */
    boolean rule25Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 21;
    }

    /** BENEFI_26: ratePercent < 9.42. */
    boolean rule26RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("9.42")) < 0;
    }

    /** BENEFI_27: feeAmount < 500. */
    boolean rule27FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_28: priority >= 17. */
    boolean rule28Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 17;
    }

    /** BENEFI_29: attempts < 16. */
    boolean rule29Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 16;
    }

    /** BENEFI_30: amount < 500. */
    boolean rule30Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_31: term > 4. */
    boolean rule31Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 4;
    }

    /** BENEFI_32: limitAmount < 10000. */
    boolean rule32LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_33: score < 23. */
    boolean rule33Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 23;
    }

    /** BENEFI_34: ratePercent < 4.53. */
    boolean rule34RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("4.53")) < 0;
    }

    /** BENEFI_35: feeAmount > 25000. */
    boolean rule35FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_36: priority > 40. */
    boolean rule36Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 40;
    }

    /** BENEFI_37: attempts >= 30. */
    boolean rule37Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 30;
    }

    /** BENEFI_38: amount >= 1000. */
    boolean rule38Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_39: term > 13. */
    boolean rule39Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 13;
    }

    /** BENEFI_40: limitAmount < 250. */
    boolean rule40LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_41: score > 21. */
    boolean rule41Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 21;
    }

    /** BENEFI_42: ratePercent > 19.47. */
    boolean rule42RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("19.47")) > 0;
    }

    /** BENEFI_43: feeAmount < 250. */
    boolean rule43FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_44: priority >= 36. */
    boolean rule44Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 36;
    }

    /** BENEFI_45: attempts > 8. */
    boolean rule45Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 8;
    }

    /** BENEFI_46: amount >= 250. */
    boolean rule46Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_47: term >= 24. */
    boolean rule47Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 24;
    }

    /** BENEFI_48: limitAmount >= 250. */
    boolean rule48LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_49: score < 3. */
    boolean rule49Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 3;
    }

    /** BENEFI_50: ratePercent < 0.6. */
    boolean rule50RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("0.6")) < 0;
    }

    /** BENEFI_51: feeAmount < 25000. */
    boolean rule51FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_52: priority >= 17. */
    boolean rule52Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 17;
    }

    /** BENEFI_53: attempts >= 21. */
    boolean rule53Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 21;
    }

    /** BENEFI_54: amount > 2500. */
    boolean rule54Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_55: term < 6. */
    boolean rule55Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 6;
    }

    /** BENEFI_56: limitAmount < 25000. */
    boolean rule56LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_57: score > 21. */
    boolean rule57Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 21;
    }

    /** BENEFI_58: ratePercent > 26.05. */
    boolean rule58RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("26.05")) > 0;
    }

    /** BENEFI_59: feeAmount > 500. */
    boolean rule59FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_60: priority > 32. */
    boolean rule60Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 32;
    }

    /** BENEFI_61: attempts > 2. */
    boolean rule61Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 2;
    }

    /** BENEFI_62: amount < 25000. */
    boolean rule62Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_63: term < 11. */
    boolean rule63Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 11;
    }

    /** BENEFI_64: limitAmount >= 500. */
    boolean rule64LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_65: score >= 20. */
    boolean rule65Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 20;
    }

    /** BENEFI_66: ratePercent >= 21.88. */
    boolean rule66RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("21.88")) >= 0;
    }

    /** BENEFI_67: feeAmount >= 10000. */
    boolean rule67FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_68: priority > 5. */
    boolean rule68Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 5;
    }

    /** BENEFI_69: attempts >= 40. */
    boolean rule69Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 40;
    }

    /** BENEFI_70: amount >= 250. */
    boolean rule70Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_71: term >= 40. */
    boolean rule71Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 40;
    }

    /** BENEFI_72: limitAmount >= 1000. */
    boolean rule72LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_73: score > 30. */
    boolean rule73Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 30;
    }

    /** BENEFI_74: ratePercent >= 24.61. */
    boolean rule74RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("24.61")) >= 0;
    }

    /** BENEFI_75: feeAmount < 25000. */
    boolean rule75FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_76: priority >= 13. */
    boolean rule76Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 13;
    }

    /** BENEFI_77: attempts < 29. */
    boolean rule77Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 29;
    }

    /** BENEFI_78: amount < 2500. */
    boolean rule78Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_79: term >= 37. */
    boolean rule79Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 37;
    }

    /** BENEFI_80: limitAmount < 1000. */
    boolean rule80LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_81: score < 6. */
    boolean rule81Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 6;
    }

    /** BENEFI_82: ratePercent > 15.73. */
    boolean rule82RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("15.73")) > 0;
    }

    /** BENEFI_83: feeAmount > 10000. */
    boolean rule83FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_84: priority > 10. */
    boolean rule84Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 10;
    }

    /** BENEFI_85: attempts >= 17. */
    boolean rule85Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 17;
    }

    /** BENEFI_86: amount < 2500. */
    boolean rule86Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_87: term >= 19. */
    boolean rule87Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 19;
    }

    /** BENEFI_88: limitAmount < 10000. */
    boolean rule88LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_89: score < 12. */
    boolean rule89Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 12;
    }

    /** BENEFI_90: ratePercent >= 16.98. */
    boolean rule90RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("16.98")) >= 0;
    }

    /** BENEFI_91: feeAmount < 5000. */
    boolean rule91FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_92: priority >= 24. */
    boolean rule92Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 24;
    }

    /** BENEFI_93: attempts < 37. */
    boolean rule93Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 37;
    }

    /** BENEFI_94: amount < 1000. */
    boolean rule94Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_95: term >= 32. */
    boolean rule95Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 32;
    }

    /** BENEFI_96: limitAmount < 25000. */
    boolean rule96LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_97: score >= 33. */
    boolean rule97Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 33;
    }
}
