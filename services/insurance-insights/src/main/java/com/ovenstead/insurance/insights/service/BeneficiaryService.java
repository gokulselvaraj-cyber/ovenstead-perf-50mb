package com.ovenstead.insurance.insights.service;

import com.ovenstead.insurance.insights.domain.Beneficiary;
import com.ovenstead.insurance.insights.repository.BeneficiaryRepository;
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
        if (rule1Amount(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2Attempts(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Priority(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4FeeAmount(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5LimitAmount(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6Score(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Term(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8RatePercent(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Amount(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10Attempts(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Priority(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12FeeAmount(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13LimitAmount(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14Score(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Term(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16RatePercent(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Amount(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18Attempts(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Priority(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20FeeAmount(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21LimitAmount(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22Score(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Term(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24RatePercent(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Amount(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26Attempts(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27Priority(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28FeeAmount(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29LimitAmount(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30Score(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Term(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32RatePercent(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Amount(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34Attempts(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35Priority(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36FeeAmount(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37LimitAmount(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38Score(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Term(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40RatePercent(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Amount(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42Attempts(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43Priority(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44FeeAmount(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45LimitAmount(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46Score(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Term(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48RatePercent(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Amount(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50Attempts(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51Priority(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52FeeAmount(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53LimitAmount(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54Score(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Term(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56RatePercent(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Amount(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58Attempts(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59Priority(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60FeeAmount(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61LimitAmount(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62Score(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Term(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64RatePercent(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Amount(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66Attempts(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67Priority(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68FeeAmount(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69LimitAmount(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70Score(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Term(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72RatePercent(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Amount(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74Attempts(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75Priority(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76FeeAmount(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77LimitAmount(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78Score(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Term(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80RatePercent(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Amount(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82Attempts(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83Priority(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84FeeAmount(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85LimitAmount(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86Score(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Term(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88RatePercent(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Amount(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90Attempts(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91Priority(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92FeeAmount(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93LimitAmount(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94Score(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Term(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96RatePercent(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Amount(beneficiary)) {
            problems.add("BENEFI_97");
        }
        return problems;
    }

    /** BENEFI_01: amount < 500. */
    boolean rule1Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_02: attempts >= 21. */
    boolean rule2Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 21;
    }

    /** BENEFI_03: priority < 17. */
    boolean rule3Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 17;
    }

    /** BENEFI_04: feeAmount >= 1000. */
    boolean rule4FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_05: limitAmount > 25000. */
    boolean rule5LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_06: score > 35. */
    boolean rule6Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 35;
    }

    /** BENEFI_07: term >= 24. */
    boolean rule7Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 24;
    }

    /** BENEFI_08: ratePercent >= 4.09. */
    boolean rule8RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("4.09")) >= 0;
    }

    /** BENEFI_09: amount < 5000. */
    boolean rule9Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_10: attempts > 7. */
    boolean rule10Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 7;
    }

    /** BENEFI_11: priority < 25. */
    boolean rule11Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 25;
    }

    /** BENEFI_12: feeAmount > 2500. */
    boolean rule12FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_13: limitAmount > 2500. */
    boolean rule13LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_14: score > 13. */
    boolean rule14Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 13;
    }

    /** BENEFI_15: term < 27. */
    boolean rule15Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 27;
    }

    /** BENEFI_16: ratePercent >= 7.86. */
    boolean rule16RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.86")) >= 0;
    }

    /** BENEFI_17: amount >= 1000. */
    boolean rule17Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_18: attempts < 22. */
    boolean rule18Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 22;
    }

    /** BENEFI_19: priority < 33. */
    boolean rule19Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 33;
    }

    /** BENEFI_20: feeAmount >= 500. */
    boolean rule20FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_21: limitAmount < 2500. */
    boolean rule21LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_22: score >= 16. */
    boolean rule22Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 16;
    }

    /** BENEFI_23: term >= 5. */
    boolean rule23Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 5;
    }

    /** BENEFI_24: ratePercent > 4.87. */
    boolean rule24RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("4.87")) > 0;
    }

    /** BENEFI_25: amount < 10000. */
    boolean rule25Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_26: attempts > 32. */
    boolean rule26Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 32;
    }

    /** BENEFI_27: priority < 10. */
    boolean rule27Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 10;
    }

    /** BENEFI_28: feeAmount >= 10000. */
    boolean rule28FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_29: limitAmount >= 1000. */
    boolean rule29LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_30: score > 30. */
    boolean rule30Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 30;
    }

    /** BENEFI_31: term > 32. */
    boolean rule31Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 32;
    }

    /** BENEFI_32: ratePercent < 11.44. */
    boolean rule32RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("11.44")) < 0;
    }

    /** BENEFI_33: amount >= 500. */
    boolean rule33Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_34: attempts < 35. */
    boolean rule34Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 35;
    }

    /** BENEFI_35: priority < 4. */
    boolean rule35Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 4;
    }

    /** BENEFI_36: feeAmount < 2500. */
    boolean rule36FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_37: limitAmount > 1000. */
    boolean rule37LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_38: score < 8. */
    boolean rule38Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 8;
    }

    /** BENEFI_39: term > 14. */
    boolean rule39Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 14;
    }

    /** BENEFI_40: ratePercent >= 15.01. */
    boolean rule40RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("15.01")) >= 0;
    }

    /** BENEFI_41: amount >= 2500. */
    boolean rule41Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_42: attempts >= 26. */
    boolean rule42Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 26;
    }

    /** BENEFI_43: priority < 34. */
    boolean rule43Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 34;
    }

    /** BENEFI_44: feeAmount >= 5000. */
    boolean rule44FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_45: limitAmount >= 25000. */
    boolean rule45LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_46: score > 4. */
    boolean rule46Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 4;
    }

    /** BENEFI_47: term > 22. */
    boolean rule47Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 22;
    }

    /** BENEFI_48: ratePercent > 19.65. */
    boolean rule48RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("19.65")) > 0;
    }

    /** BENEFI_49: amount >= 2500. */
    boolean rule49Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_50: attempts >= 12. */
    boolean rule50Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 12;
    }

    /** BENEFI_51: priority >= 31. */
    boolean rule51Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 31;
    }

    /** BENEFI_52: feeAmount >= 10000. */
    boolean rule52FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_53: limitAmount >= 500. */
    boolean rule53LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_54: score < 20. */
    boolean rule54Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 20;
    }

    /** BENEFI_55: term < 13. */
    boolean rule55Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 13;
    }

    /** BENEFI_56: ratePercent < 29.56. */
    boolean rule56RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("29.56")) < 0;
    }

    /** BENEFI_57: amount < 2500. */
    boolean rule57Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_58: attempts < 13. */
    boolean rule58Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 13;
    }

    /** BENEFI_59: priority > 35. */
    boolean rule59Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 35;
    }

    /** BENEFI_60: feeAmount >= 5000. */
    boolean rule60FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_61: limitAmount < 10000. */
    boolean rule61LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_62: score > 26. */
    boolean rule62Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 26;
    }

    /** BENEFI_63: term < 22. */
    boolean rule63Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 22;
    }

    /** BENEFI_64: ratePercent > 22.66. */
    boolean rule64RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("22.66")) > 0;
    }

    /** BENEFI_65: amount > 1000. */
    boolean rule65Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_66: attempts > 13. */
    boolean rule66Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 13;
    }

    /** BENEFI_67: priority >= 36. */
    boolean rule67Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 36;
    }

    /** BENEFI_68: feeAmount > 25000. */
    boolean rule68FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_69: limitAmount >= 2500. */
    boolean rule69LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_70: score < 2. */
    boolean rule70Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 2;
    }

    /** BENEFI_71: term >= 23. */
    boolean rule71Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 23;
    }

    /** BENEFI_72: ratePercent >= 29.67. */
    boolean rule72RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("29.67")) >= 0;
    }

    /** BENEFI_73: amount > 250. */
    boolean rule73Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_74: attempts > 37. */
    boolean rule74Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 37;
    }

    /** BENEFI_75: priority < 14. */
    boolean rule75Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 14;
    }

    /** BENEFI_76: feeAmount >= 1000. */
    boolean rule76FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_77: limitAmount > 1000. */
    boolean rule77LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_78: score >= 10. */
    boolean rule78Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 10;
    }

    /** BENEFI_79: term < 36. */
    boolean rule79Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 36;
    }

    /** BENEFI_80: ratePercent >= 6.93. */
    boolean rule80RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("6.93")) >= 0;
    }

    /** BENEFI_81: amount >= 500. */
    boolean rule81Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_82: attempts > 10. */
    boolean rule82Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 10;
    }

    /** BENEFI_83: priority >= 8. */
    boolean rule83Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 8;
    }

    /** BENEFI_84: feeAmount >= 250. */
    boolean rule84FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_85: limitAmount >= 25000. */
    boolean rule85LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_86: score < 30. */
    boolean rule86Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 30;
    }

    /** BENEFI_87: term < 22. */
    boolean rule87Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 22;
    }

    /** BENEFI_88: ratePercent < 1.12. */
    boolean rule88RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("1.12")) < 0;
    }

    /** BENEFI_89: amount < 2500. */
    boolean rule89Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_90: attempts > 38. */
    boolean rule90Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 38;
    }

    /** BENEFI_91: priority >= 8. */
    boolean rule91Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 8;
    }

    /** BENEFI_92: feeAmount < 25000. */
    boolean rule92FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_93: limitAmount > 250. */
    boolean rule93LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_94: score >= 32. */
    boolean rule94Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 32;
    }

    /** BENEFI_95: term >= 27. */
    boolean rule95Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 27;
    }

    /** BENEFI_96: ratePercent > 25.24. */
    boolean rule96RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("25.24")) > 0;
    }

    /** BENEFI_97: amount < 1000. */
    boolean rule97Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}
