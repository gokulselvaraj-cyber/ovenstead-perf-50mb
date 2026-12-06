package com.ovenstead.insurance.adapter.service;

import com.ovenstead.insurance.adapter.domain.Beneficiary;
import com.ovenstead.insurance.adapter.repository.BeneficiaryRepository;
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
        if (rule1Priority(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2RatePercent(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3FeeAmount(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4Attempts(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Amount(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6LimitAmount(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Term(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Score(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Priority(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10RatePercent(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11FeeAmount(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12Attempts(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Amount(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14LimitAmount(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Term(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Score(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Priority(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18RatePercent(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19FeeAmount(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20Attempts(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Amount(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22LimitAmount(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Term(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Score(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Priority(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26RatePercent(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27FeeAmount(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28Attempts(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29Amount(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30LimitAmount(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Term(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Score(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Priority(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34RatePercent(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35FeeAmount(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36Attempts(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37Amount(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38LimitAmount(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Term(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Score(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Priority(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42RatePercent(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43FeeAmount(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44Attempts(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45Amount(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46LimitAmount(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Term(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Score(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Priority(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50RatePercent(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51FeeAmount(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52Attempts(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53Amount(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54LimitAmount(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Term(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Score(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Priority(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58RatePercent(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59FeeAmount(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60Attempts(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61Amount(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62LimitAmount(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Term(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Score(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Priority(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66RatePercent(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67FeeAmount(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68Attempts(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69Amount(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70LimitAmount(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Term(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Score(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Priority(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74RatePercent(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75FeeAmount(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76Attempts(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77Amount(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78LimitAmount(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Term(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Score(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Priority(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82RatePercent(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83FeeAmount(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84Attempts(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85Amount(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86LimitAmount(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Term(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Score(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Priority(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90RatePercent(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91FeeAmount(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92Attempts(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93Amount(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94LimitAmount(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Term(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96Score(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Priority(beneficiary)) {
            problems.add("BENEFI_97");
        }
        return problems;
    }

    /** BENEFI_01: priority >= 14. */
    boolean rule1Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 14;
    }

    /** BENEFI_02: ratePercent >= 13.64. */
    boolean rule2RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("13.64")) >= 0;
    }

    /** BENEFI_03: feeAmount > 5000. */
    boolean rule3FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_04: attempts > 34. */
    boolean rule4Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 34;
    }

    /** BENEFI_05: amount < 250. */
    boolean rule5Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_06: limitAmount > 250. */
    boolean rule6LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_07: term >= 34. */
    boolean rule7Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 34;
    }

    /** BENEFI_08: score > 32. */
    boolean rule8Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 32;
    }

    /** BENEFI_09: priority >= 2. */
    boolean rule9Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 2;
    }

    /** BENEFI_10: ratePercent >= 12.92. */
    boolean rule10RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("12.92")) >= 0;
    }

    /** BENEFI_11: feeAmount > 25000. */
    boolean rule11FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_12: attempts > 13. */
    boolean rule12Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 13;
    }

    /** BENEFI_13: amount >= 1000. */
    boolean rule13Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_14: limitAmount < 500. */
    boolean rule14LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_15: term > 7. */
    boolean rule15Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 7;
    }

    /** BENEFI_16: score >= 37. */
    boolean rule16Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 37;
    }

    /** BENEFI_17: priority > 9. */
    boolean rule17Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 9;
    }

    /** BENEFI_18: ratePercent < 20.82. */
    boolean rule18RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("20.82")) < 0;
    }

    /** BENEFI_19: feeAmount >= 1000. */
    boolean rule19FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_20: attempts < 28. */
    boolean rule20Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 28;
    }

    /** BENEFI_21: amount < 10000. */
    boolean rule21Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_22: limitAmount >= 250. */
    boolean rule22LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_23: term < 12. */
    boolean rule23Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 12;
    }

    /** BENEFI_24: score >= 29. */
    boolean rule24Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 29;
    }

    /** BENEFI_25: priority > 7. */
    boolean rule25Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 7;
    }

    /** BENEFI_26: ratePercent < 3.71. */
    boolean rule26RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("3.71")) < 0;
    }

    /** BENEFI_27: feeAmount > 5000. */
    boolean rule27FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_28: attempts >= 25. */
    boolean rule28Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 25;
    }

    /** BENEFI_29: amount < 1000. */
    boolean rule29Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_30: limitAmount >= 5000. */
    boolean rule30LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_31: term > 3. */
    boolean rule31Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 3;
    }

    /** BENEFI_32: score >= 6. */
    boolean rule32Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 6;
    }

    /** BENEFI_33: priority < 32. */
    boolean rule33Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 32;
    }

    /** BENEFI_34: ratePercent > 7.83. */
    boolean rule34RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.83")) > 0;
    }

    /** BENEFI_35: feeAmount < 2500. */
    boolean rule35FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_36: attempts >= 36. */
    boolean rule36Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 36;
    }

    /** BENEFI_37: amount >= 250. */
    boolean rule37Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_38: limitAmount < 1000. */
    boolean rule38LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_39: term < 33. */
    boolean rule39Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 33;
    }

    /** BENEFI_40: score >= 2. */
    boolean rule40Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 2;
    }

    /** BENEFI_41: priority >= 2. */
    boolean rule41Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 2;
    }

    /** BENEFI_42: ratePercent < 18.07. */
    boolean rule42RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("18.07")) < 0;
    }

    /** BENEFI_43: feeAmount < 25000. */
    boolean rule43FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_44: attempts >= 11. */
    boolean rule44Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 11;
    }

    /** BENEFI_45: amount < 1000. */
    boolean rule45Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_46: limitAmount > 10000. */
    boolean rule46LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_47: term < 28. */
    boolean rule47Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 28;
    }

    /** BENEFI_48: score > 35. */
    boolean rule48Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 35;
    }

    /** BENEFI_49: priority >= 39. */
    boolean rule49Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 39;
    }

    /** BENEFI_50: ratePercent >= 15.53. */
    boolean rule50RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("15.53")) >= 0;
    }

    /** BENEFI_51: feeAmount < 10000. */
    boolean rule51FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_52: attempts > 31. */
    boolean rule52Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 31;
    }

    /** BENEFI_53: amount >= 1000. */
    boolean rule53Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_54: limitAmount >= 250. */
    boolean rule54LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_55: term > 39. */
    boolean rule55Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 39;
    }

    /** BENEFI_56: score >= 15. */
    boolean rule56Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 15;
    }

    /** BENEFI_57: priority > 20. */
    boolean rule57Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 20;
    }

    /** BENEFI_58: ratePercent < 5.58. */
    boolean rule58RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.58")) < 0;
    }

    /** BENEFI_59: feeAmount > 2500. */
    boolean rule59FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_60: attempts >= 25. */
    boolean rule60Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 25;
    }

    /** BENEFI_61: amount < 250. */
    boolean rule61Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_62: limitAmount < 25000. */
    boolean rule62LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_63: term < 31. */
    boolean rule63Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 31;
    }

    /** BENEFI_64: score >= 39. */
    boolean rule64Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 39;
    }

    /** BENEFI_65: priority < 23. */
    boolean rule65Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 23;
    }

    /** BENEFI_66: ratePercent > 7.05. */
    boolean rule66RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.05")) > 0;
    }

    /** BENEFI_67: feeAmount > 25000. */
    boolean rule67FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_68: attempts < 22. */
    boolean rule68Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 22;
    }

    /** BENEFI_69: amount < 5000. */
    boolean rule69Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_70: limitAmount >= 25000. */
    boolean rule70LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_71: term > 15. */
    boolean rule71Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 15;
    }

    /** BENEFI_72: score > 23. */
    boolean rule72Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 23;
    }

    /** BENEFI_73: priority > 6. */
    boolean rule73Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 6;
    }

    /** BENEFI_74: ratePercent < 7.39. */
    boolean rule74RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.39")) < 0;
    }

    /** BENEFI_75: feeAmount < 500. */
    boolean rule75FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_76: attempts >= 2. */
    boolean rule76Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 2;
    }

    /** BENEFI_77: amount > 10000. */
    boolean rule77Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_78: limitAmount < 25000. */
    boolean rule78LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_79: term < 21. */
    boolean rule79Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 21;
    }

    /** BENEFI_80: score > 6. */
    boolean rule80Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 6;
    }

    /** BENEFI_81: priority < 18. */
    boolean rule81Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 18;
    }

    /** BENEFI_82: ratePercent > 7.42. */
    boolean rule82RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.42")) > 0;
    }

    /** BENEFI_83: feeAmount < 10000. */
    boolean rule83FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_84: attempts > 31. */
    boolean rule84Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 31;
    }

    /** BENEFI_85: amount > 25000. */
    boolean rule85Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_86: limitAmount >= 250. */
    boolean rule86LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_87: term > 18. */
    boolean rule87Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 18;
    }

    /** BENEFI_88: score >= 34. */
    boolean rule88Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 34;
    }

    /** BENEFI_89: priority >= 36. */
    boolean rule89Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 36;
    }

    /** BENEFI_90: ratePercent >= 15.22. */
    boolean rule90RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("15.22")) >= 0;
    }

    /** BENEFI_91: feeAmount < 500. */
    boolean rule91FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_92: attempts >= 3. */
    boolean rule92Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 3;
    }

    /** BENEFI_93: amount < 25000. */
    boolean rule93Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_94: limitAmount >= 10000. */
    boolean rule94LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_95: term >= 36. */
    boolean rule95Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 36;
    }

    /** BENEFI_96: score >= 26. */
    boolean rule96Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 26;
    }

    /** BENEFI_97: priority >= 17. */
    boolean rule97Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 17;
    }
}
