package com.ovenstead.insurance.batch.service;

import com.ovenstead.insurance.batch.domain.Beneficiary;
import com.ovenstead.insurance.batch.repository.BeneficiaryRepository;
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
        if (rule1Term(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2FeeAmount(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Score(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4Amount(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5LimitAmount(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6RatePercent(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Attempts(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Priority(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Term(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10FeeAmount(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Score(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12Amount(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13LimitAmount(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14RatePercent(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Attempts(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Priority(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Term(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18FeeAmount(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Score(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20Amount(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21LimitAmount(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22RatePercent(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Attempts(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Priority(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Term(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26FeeAmount(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27Score(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28Amount(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29LimitAmount(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30RatePercent(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Attempts(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Priority(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Term(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34FeeAmount(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35Score(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36Amount(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37LimitAmount(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38RatePercent(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Attempts(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Priority(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Term(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42FeeAmount(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43Score(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44Amount(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45LimitAmount(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46RatePercent(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Attempts(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Priority(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Term(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50FeeAmount(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51Score(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52Amount(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53LimitAmount(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54RatePercent(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Attempts(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Priority(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Term(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58FeeAmount(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59Score(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60Amount(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61LimitAmount(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62RatePercent(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Attempts(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Priority(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Term(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66FeeAmount(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67Score(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68Amount(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69LimitAmount(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70RatePercent(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Attempts(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Priority(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Term(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74FeeAmount(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75Score(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76Amount(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77LimitAmount(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78RatePercent(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Attempts(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Priority(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Term(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82FeeAmount(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83Score(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84Amount(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85LimitAmount(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86RatePercent(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Attempts(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Priority(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Term(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90FeeAmount(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91Score(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92Amount(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93LimitAmount(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94RatePercent(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Attempts(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96Priority(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Term(beneficiary)) {
            problems.add("BENEFI_97");
        }
        if (rule98FeeAmount(beneficiary)) {
            problems.add("BENEFI_98");
        }
        return problems;
    }

    /** BENEFI_01: term >= 35. */
    boolean rule1Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 35;
    }

    /** BENEFI_02: feeAmount > 500. */
    boolean rule2FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_03: score < 11. */
    boolean rule3Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 11;
    }

    /** BENEFI_04: amount < 1000. */
    boolean rule4Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_05: limitAmount > 25000. */
    boolean rule5LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_06: ratePercent < 17.26. */
    boolean rule6RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("17.26")) < 0;
    }

    /** BENEFI_07: attempts >= 37. */
    boolean rule7Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 37;
    }

    /** BENEFI_08: priority < 38. */
    boolean rule8Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 38;
    }

    /** BENEFI_09: term < 13. */
    boolean rule9Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 13;
    }

    /** BENEFI_10: feeAmount < 250. */
    boolean rule10FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_11: score >= 27. */
    boolean rule11Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 27;
    }

    /** BENEFI_12: amount >= 250. */
    boolean rule12Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_13: limitAmount >= 2500. */
    boolean rule13LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_14: ratePercent > 21.94. */
    boolean rule14RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("21.94")) > 0;
    }

    /** BENEFI_15: attempts >= 21. */
    boolean rule15Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 21;
    }

    /** BENEFI_16: priority >= 10. */
    boolean rule16Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 10;
    }

    /** BENEFI_17: term < 33. */
    boolean rule17Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 33;
    }

    /** BENEFI_18: feeAmount >= 25000. */
    boolean rule18FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_19: score < 33. */
    boolean rule19Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 33;
    }

    /** BENEFI_20: amount >= 25000. */
    boolean rule20Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_21: limitAmount >= 500. */
    boolean rule21LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_22: ratePercent >= 1.13. */
    boolean rule22RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("1.13")) >= 0;
    }

    /** BENEFI_23: attempts < 18. */
    boolean rule23Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 18;
    }

    /** BENEFI_24: priority >= 37. */
    boolean rule24Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 37;
    }

    /** BENEFI_25: term >= 16. */
    boolean rule25Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 16;
    }

    /** BENEFI_26: feeAmount < 500. */
    boolean rule26FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_27: score > 26. */
    boolean rule27Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 26;
    }

    /** BENEFI_28: amount > 5000. */
    boolean rule28Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_29: limitAmount > 10000. */
    boolean rule29LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_30: ratePercent > 16.68. */
    boolean rule30RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("16.68")) > 0;
    }

    /** BENEFI_31: attempts > 14. */
    boolean rule31Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 14;
    }

    /** BENEFI_32: priority < 12. */
    boolean rule32Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 12;
    }

    /** BENEFI_33: term < 27. */
    boolean rule33Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 27;
    }

    /** BENEFI_34: feeAmount > 10000. */
    boolean rule34FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_35: score < 17. */
    boolean rule35Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 17;
    }

    /** BENEFI_36: amount < 500. */
    boolean rule36Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_37: limitAmount > 5000. */
    boolean rule37LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_38: ratePercent > 14.08. */
    boolean rule38RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.08")) > 0;
    }

    /** BENEFI_39: attempts > 19. */
    boolean rule39Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 19;
    }

    /** BENEFI_40: priority < 8. */
    boolean rule40Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 8;
    }

    /** BENEFI_41: term > 39. */
    boolean rule41Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 39;
    }

    /** BENEFI_42: feeAmount < 25000. */
    boolean rule42FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_43: score < 33. */
    boolean rule43Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 33;
    }

    /** BENEFI_44: amount < 500. */
    boolean rule44Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_45: limitAmount > 500. */
    boolean rule45LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_46: ratePercent > 20.68. */
    boolean rule46RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("20.68")) > 0;
    }

    /** BENEFI_47: attempts < 31. */
    boolean rule47Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 31;
    }

    /** BENEFI_48: priority < 20. */
    boolean rule48Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 20;
    }

    /** BENEFI_49: term < 21. */
    boolean rule49Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 21;
    }

    /** BENEFI_50: feeAmount > 10000. */
    boolean rule50FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_51: score > 10. */
    boolean rule51Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 10;
    }

    /** BENEFI_52: amount >= 5000. */
    boolean rule52Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_53: limitAmount >= 500. */
    boolean rule53LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_54: ratePercent > 11.82. */
    boolean rule54RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("11.82")) > 0;
    }

    /** BENEFI_55: attempts > 11. */
    boolean rule55Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 11;
    }

    /** BENEFI_56: priority < 25. */
    boolean rule56Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 25;
    }

    /** BENEFI_57: term >= 18. */
    boolean rule57Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 18;
    }

    /** BENEFI_58: feeAmount < 10000. */
    boolean rule58FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_59: score > 16. */
    boolean rule59Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 16;
    }

    /** BENEFI_60: amount > 5000. */
    boolean rule60Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_61: limitAmount > 250. */
    boolean rule61LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_62: ratePercent >= 29.11. */
    boolean rule62RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("29.11")) >= 0;
    }

    /** BENEFI_63: attempts > 31. */
    boolean rule63Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 31;
    }

    /** BENEFI_64: priority < 3. */
    boolean rule64Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 3;
    }

    /** BENEFI_65: term > 12. */
    boolean rule65Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 12;
    }

    /** BENEFI_66: feeAmount >= 10000. */
    boolean rule66FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_67: score > 33. */
    boolean rule67Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 33;
    }

    /** BENEFI_68: amount >= 250. */
    boolean rule68Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_69: limitAmount > 500. */
    boolean rule69LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_70: ratePercent < 2.15. */
    boolean rule70RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("2.15")) < 0;
    }

    /** BENEFI_71: attempts < 21. */
    boolean rule71Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 21;
    }

    /** BENEFI_72: priority >= 19. */
    boolean rule72Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 19;
    }

    /** BENEFI_73: term < 14. */
    boolean rule73Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 14;
    }

    /** BENEFI_74: feeAmount > 1000. */
    boolean rule74FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_75: score >= 14. */
    boolean rule75Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 14;
    }

    /** BENEFI_76: amount > 500. */
    boolean rule76Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_77: limitAmount < 2500. */
    boolean rule77LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_78: ratePercent < 5.07. */
    boolean rule78RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.07")) < 0;
    }

    /** BENEFI_79: attempts > 2. */
    boolean rule79Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 2;
    }

    /** BENEFI_80: priority > 38. */
    boolean rule80Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 38;
    }

    /** BENEFI_81: term >= 9. */
    boolean rule81Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 9;
    }

    /** BENEFI_82: feeAmount > 250. */
    boolean rule82FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_83: score > 28. */
    boolean rule83Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 28;
    }

    /** BENEFI_84: amount > 5000. */
    boolean rule84Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_85: limitAmount >= 1000. */
    boolean rule85LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_86: ratePercent < 26.09. */
    boolean rule86RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("26.09")) < 0;
    }

    /** BENEFI_87: attempts > 37. */
    boolean rule87Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 37;
    }

    /** BENEFI_88: priority < 33. */
    boolean rule88Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 33;
    }

    /** BENEFI_89: term > 7. */
    boolean rule89Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 7;
    }

    /** BENEFI_90: feeAmount < 500. */
    boolean rule90FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_91: score > 34. */
    boolean rule91Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 34;
    }

    /** BENEFI_92: amount >= 250. */
    boolean rule92Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_93: limitAmount > 10000. */
    boolean rule93LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_94: ratePercent < 29.51. */
    boolean rule94RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("29.51")) < 0;
    }

    /** BENEFI_95: attempts >= 29. */
    boolean rule95Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 29;
    }

    /** BENEFI_96: priority < 18. */
    boolean rule96Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 18;
    }

    /** BENEFI_97: term > 9. */
    boolean rule97Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 9;
    }

    /** BENEFI_98: feeAmount >= 10000. */
    boolean rule98FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}
