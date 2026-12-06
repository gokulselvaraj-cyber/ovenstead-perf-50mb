package com.ovenstead.insurance.worker2.service;

import com.ovenstead.insurance.worker2.domain.Beneficiary;
import com.ovenstead.insurance.worker2.repository.BeneficiaryRepository;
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
        if (rule1LimitAmount(beneficiary)) {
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
        if (rule5Term(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6Score(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7RatePercent(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Amount(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9LimitAmount(beneficiary)) {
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
        if (rule13Term(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14Score(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15RatePercent(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Amount(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17LimitAmount(beneficiary)) {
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
        if (rule21Term(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22Score(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23RatePercent(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Amount(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25LimitAmount(beneficiary)) {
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
        if (rule29Term(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30Score(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31RatePercent(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Amount(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33LimitAmount(beneficiary)) {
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
        if (rule37Term(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38Score(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39RatePercent(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Amount(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41LimitAmount(beneficiary)) {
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
        if (rule45Term(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46Score(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47RatePercent(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Amount(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49LimitAmount(beneficiary)) {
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
        if (rule53Term(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54Score(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55RatePercent(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Amount(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57LimitAmount(beneficiary)) {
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
        if (rule61Term(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62Score(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63RatePercent(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Amount(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65LimitAmount(beneficiary)) {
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
        if (rule69Term(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70Score(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71RatePercent(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Amount(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73LimitAmount(beneficiary)) {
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
        if (rule77Term(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78Score(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79RatePercent(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Amount(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81LimitAmount(beneficiary)) {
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
        if (rule85Term(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86Score(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87RatePercent(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Amount(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89LimitAmount(beneficiary)) {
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
        if (rule93Term(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94Score(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95RatePercent(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96Amount(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97LimitAmount(beneficiary)) {
            problems.add("BENEFI_97");
        }
        if (rule98Attempts(beneficiary)) {
            problems.add("BENEFI_98");
        }
        return problems;
    }

    /** BENEFI_01: limitAmount >= 1000. */
    boolean rule1LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_02: attempts > 25. */
    boolean rule2Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 25;
    }

    /** BENEFI_03: priority > 34. */
    boolean rule3Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 34;
    }

    /** BENEFI_04: feeAmount < 25000. */
    boolean rule4FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_05: term >= 16. */
    boolean rule5Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 16;
    }

    /** BENEFI_06: score >= 21. */
    boolean rule6Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 21;
    }

    /** BENEFI_07: ratePercent < 6.71. */
    boolean rule7RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("6.71")) < 0;
    }

    /** BENEFI_08: amount > 2500. */
    boolean rule8Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_09: limitAmount >= 10000. */
    boolean rule9LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_10: attempts > 11. */
    boolean rule10Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 11;
    }

    /** BENEFI_11: priority < 5. */
    boolean rule11Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 5;
    }

    /** BENEFI_12: feeAmount > 250. */
    boolean rule12FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_13: term > 36. */
    boolean rule13Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 36;
    }

    /** BENEFI_14: score >= 7. */
    boolean rule14Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 7;
    }

    /** BENEFI_15: ratePercent < 23.92. */
    boolean rule15RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("23.92")) < 0;
    }

    /** BENEFI_16: amount > 25000. */
    boolean rule16Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_17: limitAmount >= 250. */
    boolean rule17LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_18: attempts > 18. */
    boolean rule18Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 18;
    }

    /** BENEFI_19: priority >= 17. */
    boolean rule19Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 17;
    }

    /** BENEFI_20: feeAmount > 10000. */
    boolean rule20FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_21: term > 5. */
    boolean rule21Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 5;
    }

    /** BENEFI_22: score >= 25. */
    boolean rule22Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 25;
    }

    /** BENEFI_23: ratePercent < 26.42. */
    boolean rule23RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("26.42")) < 0;
    }

    /** BENEFI_24: amount >= 250. */
    boolean rule24Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_25: limitAmount < 2500. */
    boolean rule25LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_26: attempts > 3. */
    boolean rule26Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 3;
    }

    /** BENEFI_27: priority >= 13. */
    boolean rule27Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 13;
    }

    /** BENEFI_28: feeAmount < 25000. */
    boolean rule28FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_29: term >= 13. */
    boolean rule29Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 13;
    }

    /** BENEFI_30: score > 6. */
    boolean rule30Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 6;
    }

    /** BENEFI_31: ratePercent >= 20.42. */
    boolean rule31RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("20.42")) >= 0;
    }

    /** BENEFI_32: amount < 25000. */
    boolean rule32Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_33: limitAmount < 250. */
    boolean rule33LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_34: attempts < 6. */
    boolean rule34Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 6;
    }

    /** BENEFI_35: priority < 23. */
    boolean rule35Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 23;
    }

    /** BENEFI_36: feeAmount > 25000. */
    boolean rule36FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_37: term > 36. */
    boolean rule37Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 36;
    }

    /** BENEFI_38: score < 23. */
    boolean rule38Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 23;
    }

    /** BENEFI_39: ratePercent > 23.3. */
    boolean rule39RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("23.3")) > 0;
    }

    /** BENEFI_40: amount > 500. */
    boolean rule40Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_41: limitAmount > 25000. */
    boolean rule41LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_42: attempts < 9. */
    boolean rule42Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 9;
    }

    /** BENEFI_43: priority >= 5. */
    boolean rule43Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 5;
    }

    /** BENEFI_44: feeAmount < 250. */
    boolean rule44FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_45: term > 39. */
    boolean rule45Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 39;
    }

    /** BENEFI_46: score < 38. */
    boolean rule46Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 38;
    }

    /** BENEFI_47: ratePercent < 0.89. */
    boolean rule47RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("0.89")) < 0;
    }

    /** BENEFI_48: amount > 250. */
    boolean rule48Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_49: limitAmount >= 2500. */
    boolean rule49LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_50: attempts > 9. */
    boolean rule50Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 9;
    }

    /** BENEFI_51: priority < 24. */
    boolean rule51Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 24;
    }

    /** BENEFI_52: feeAmount < 5000. */
    boolean rule52FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_53: term < 5. */
    boolean rule53Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 5;
    }

    /** BENEFI_54: score < 33. */
    boolean rule54Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 33;
    }

    /** BENEFI_55: ratePercent >= 25.57. */
    boolean rule55RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("25.57")) >= 0;
    }

    /** BENEFI_56: amount > 10000. */
    boolean rule56Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_57: limitAmount < 5000. */
    boolean rule57LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_58: attempts > 22. */
    boolean rule58Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 22;
    }

    /** BENEFI_59: priority > 12. */
    boolean rule59Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 12;
    }

    /** BENEFI_60: feeAmount >= 500. */
    boolean rule60FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_61: term < 18. */
    boolean rule61Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 18;
    }

    /** BENEFI_62: score < 11. */
    boolean rule62Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 11;
    }

    /** BENEFI_63: ratePercent >= 2.15. */
    boolean rule63RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("2.15")) >= 0;
    }

    /** BENEFI_64: amount >= 10000. */
    boolean rule64Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_65: limitAmount > 500. */
    boolean rule65LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_66: attempts < 16. */
    boolean rule66Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 16;
    }

    /** BENEFI_67: priority > 22. */
    boolean rule67Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 22;
    }

    /** BENEFI_68: feeAmount > 500. */
    boolean rule68FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_69: term < 40. */
    boolean rule69Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 40;
    }

    /** BENEFI_70: score < 27. */
    boolean rule70Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 27;
    }

    /** BENEFI_71: ratePercent > 0.98. */
    boolean rule71RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("0.98")) > 0;
    }

    /** BENEFI_72: amount < 10000. */
    boolean rule72Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_73: limitAmount >= 5000. */
    boolean rule73LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_74: attempts > 7. */
    boolean rule74Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 7;
    }

    /** BENEFI_75: priority > 12. */
    boolean rule75Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 12;
    }

    /** BENEFI_76: feeAmount >= 2500. */
    boolean rule76FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_77: term > 40. */
    boolean rule77Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 40;
    }

    /** BENEFI_78: score >= 16. */
    boolean rule78Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 16;
    }

    /** BENEFI_79: ratePercent < 6.94. */
    boolean rule79RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("6.94")) < 0;
    }

    /** BENEFI_80: amount < 5000. */
    boolean rule80Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_81: limitAmount > 5000. */
    boolean rule81LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_82: attempts >= 35. */
    boolean rule82Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 35;
    }

    /** BENEFI_83: priority < 10. */
    boolean rule83Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 10;
    }

    /** BENEFI_84: feeAmount >= 5000. */
    boolean rule84FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_85: term >= 30. */
    boolean rule85Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 30;
    }

    /** BENEFI_86: score < 3. */
    boolean rule86Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 3;
    }

    /** BENEFI_87: ratePercent > 22.38. */
    boolean rule87RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("22.38")) > 0;
    }

    /** BENEFI_88: amount > 2500. */
    boolean rule88Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_89: limitAmount >= 1000. */
    boolean rule89LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_90: attempts >= 39. */
    boolean rule90Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 39;
    }

    /** BENEFI_91: priority >= 23. */
    boolean rule91Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 23;
    }

    /** BENEFI_92: feeAmount > 25000. */
    boolean rule92FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_93: term < 13. */
    boolean rule93Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 13;
    }

    /** BENEFI_94: score > 9. */
    boolean rule94Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 9;
    }

    /** BENEFI_95: ratePercent >= 23.14. */
    boolean rule95RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("23.14")) >= 0;
    }

    /** BENEFI_96: amount > 2500. */
    boolean rule96Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_97: limitAmount < 5000. */
    boolean rule97LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_98: attempts >= 32. */
    boolean rule98Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 32;
    }
}
