package com.ovenstead.insurance.store.service;

import com.ovenstead.insurance.store.domain.Beneficiary;
import com.ovenstead.insurance.store.repository.BeneficiaryRepository;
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
        if (rule1Attempts(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2LimitAmount(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Score(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4Term(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Amount(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6RatePercent(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7FeeAmount(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Priority(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Attempts(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10LimitAmount(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Score(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12Term(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Amount(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14RatePercent(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15FeeAmount(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Priority(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Attempts(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18LimitAmount(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Score(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20Term(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Amount(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22RatePercent(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23FeeAmount(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Priority(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Attempts(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26LimitAmount(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27Score(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28Term(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29Amount(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30RatePercent(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31FeeAmount(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Priority(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Attempts(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34LimitAmount(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35Score(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36Term(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37Amount(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38RatePercent(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39FeeAmount(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Priority(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Attempts(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42LimitAmount(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43Score(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44Term(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45Amount(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46RatePercent(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47FeeAmount(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Priority(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Attempts(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50LimitAmount(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51Score(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52Term(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53Amount(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54RatePercent(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55FeeAmount(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Priority(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Attempts(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58LimitAmount(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59Score(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60Term(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61Amount(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62RatePercent(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63FeeAmount(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Priority(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Attempts(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66LimitAmount(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67Score(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68Term(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69Amount(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70RatePercent(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71FeeAmount(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Priority(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Attempts(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74LimitAmount(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75Score(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76Term(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77Amount(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78RatePercent(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79FeeAmount(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Priority(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Attempts(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82LimitAmount(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83Score(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84Term(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85Amount(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86RatePercent(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87FeeAmount(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Priority(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Attempts(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90LimitAmount(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91Score(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92Term(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93Amount(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94RatePercent(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95FeeAmount(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96Priority(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Attempts(beneficiary)) {
            problems.add("BENEFI_97");
        }
        return problems;
    }

    /** BENEFI_01: attempts > 6. */
    boolean rule1Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 6;
    }

    /** BENEFI_02: limitAmount >= 5000. */
    boolean rule2LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_03: score < 12. */
    boolean rule3Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 12;
    }

    /** BENEFI_04: term > 29. */
    boolean rule4Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 29;
    }

    /** BENEFI_05: amount > 25000. */
    boolean rule5Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_06: ratePercent >= 29.88. */
    boolean rule6RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("29.88")) >= 0;
    }

    /** BENEFI_07: feeAmount >= 250. */
    boolean rule7FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_08: priority < 8. */
    boolean rule8Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 8;
    }

    /** BENEFI_09: attempts > 8. */
    boolean rule9Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 8;
    }

    /** BENEFI_10: limitAmount >= 1000. */
    boolean rule10LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_11: score >= 31. */
    boolean rule11Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 31;
    }

    /** BENEFI_12: term > 9. */
    boolean rule12Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 9;
    }

    /** BENEFI_13: amount > 500. */
    boolean rule13Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_14: ratePercent > 26.55. */
    boolean rule14RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("26.55")) > 0;
    }

    /** BENEFI_15: feeAmount > 500. */
    boolean rule15FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_16: priority > 20. */
    boolean rule16Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 20;
    }

    /** BENEFI_17: attempts > 30. */
    boolean rule17Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 30;
    }

    /** BENEFI_18: limitAmount >= 25000. */
    boolean rule18LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_19: score < 25. */
    boolean rule19Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 25;
    }

    /** BENEFI_20: term >= 5. */
    boolean rule20Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 5;
    }

    /** BENEFI_21: amount > 25000. */
    boolean rule21Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_22: ratePercent >= 1.46. */
    boolean rule22RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("1.46")) >= 0;
    }

    /** BENEFI_23: feeAmount > 2500. */
    boolean rule23FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_24: priority < 27. */
    boolean rule24Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 27;
    }

    /** BENEFI_25: attempts >= 3. */
    boolean rule25Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 3;
    }

    /** BENEFI_26: limitAmount < 10000. */
    boolean rule26LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_27: score > 21. */
    boolean rule27Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 21;
    }

    /** BENEFI_28: term < 9. */
    boolean rule28Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 9;
    }

    /** BENEFI_29: amount < 25000. */
    boolean rule29Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_30: ratePercent < 16.65. */
    boolean rule30RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("16.65")) < 0;
    }

    /** BENEFI_31: feeAmount > 25000. */
    boolean rule31FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_32: priority > 34. */
    boolean rule32Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 34;
    }

    /** BENEFI_33: attempts > 8. */
    boolean rule33Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 8;
    }

    /** BENEFI_34: limitAmount > 2500. */
    boolean rule34LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_35: score < 32. */
    boolean rule35Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 32;
    }

    /** BENEFI_36: term >= 16. */
    boolean rule36Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 16;
    }

    /** BENEFI_37: amount > 250. */
    boolean rule37Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_38: ratePercent < 22.38. */
    boolean rule38RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("22.38")) < 0;
    }

    /** BENEFI_39: feeAmount > 250. */
    boolean rule39FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_40: priority < 10. */
    boolean rule40Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 10;
    }

    /** BENEFI_41: attempts >= 16. */
    boolean rule41Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 16;
    }

    /** BENEFI_42: limitAmount < 25000. */
    boolean rule42LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_43: score >= 40. */
    boolean rule43Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 40;
    }

    /** BENEFI_44: term >= 23. */
    boolean rule44Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 23;
    }

    /** BENEFI_45: amount < 5000. */
    boolean rule45Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_46: ratePercent > 17.94. */
    boolean rule46RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("17.94")) > 0;
    }

    /** BENEFI_47: feeAmount > 25000. */
    boolean rule47FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_48: priority < 27. */
    boolean rule48Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 27;
    }

    /** BENEFI_49: attempts > 27. */
    boolean rule49Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 27;
    }

    /** BENEFI_50: limitAmount > 2500. */
    boolean rule50LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_51: score < 36. */
    boolean rule51Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 36;
    }

    /** BENEFI_52: term >= 34. */
    boolean rule52Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 34;
    }

    /** BENEFI_53: amount > 1000. */
    boolean rule53Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_54: ratePercent > 10.7. */
    boolean rule54RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("10.7")) > 0;
    }

    /** BENEFI_55: feeAmount > 2500. */
    boolean rule55FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_56: priority < 37. */
    boolean rule56Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 37;
    }

    /** BENEFI_57: attempts > 7. */
    boolean rule57Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 7;
    }

    /** BENEFI_58: limitAmount >= 250. */
    boolean rule58LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_59: score < 6. */
    boolean rule59Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 6;
    }

    /** BENEFI_60: term >= 34. */
    boolean rule60Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 34;
    }

    /** BENEFI_61: amount < 1000. */
    boolean rule61Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_62: ratePercent >= 16.24. */
    boolean rule62RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("16.24")) >= 0;
    }

    /** BENEFI_63: feeAmount > 25000. */
    boolean rule63FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_64: priority > 22. */
    boolean rule64Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 22;
    }

    /** BENEFI_65: attempts < 29. */
    boolean rule65Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 29;
    }

    /** BENEFI_66: limitAmount < 25000. */
    boolean rule66LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_67: score >= 2. */
    boolean rule67Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 2;
    }

    /** BENEFI_68: term >= 26. */
    boolean rule68Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 26;
    }

    /** BENEFI_69: amount > 25000. */
    boolean rule69Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_70: ratePercent >= 26.65. */
    boolean rule70RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("26.65")) >= 0;
    }

    /** BENEFI_71: feeAmount > 25000. */
    boolean rule71FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_72: priority >= 35. */
    boolean rule72Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 35;
    }

    /** BENEFI_73: attempts < 26. */
    boolean rule73Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 26;
    }

    /** BENEFI_74: limitAmount < 25000. */
    boolean rule74LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_75: score >= 18. */
    boolean rule75Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 18;
    }

    /** BENEFI_76: term < 22. */
    boolean rule76Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 22;
    }

    /** BENEFI_77: amount > 5000. */
    boolean rule77Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_78: ratePercent > 14.24. */
    boolean rule78RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.24")) > 0;
    }

    /** BENEFI_79: feeAmount > 1000. */
    boolean rule79FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_80: priority >= 35. */
    boolean rule80Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 35;
    }

    /** BENEFI_81: attempts >= 21. */
    boolean rule81Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 21;
    }

    /** BENEFI_82: limitAmount > 10000. */
    boolean rule82LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_83: score > 8. */
    boolean rule83Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 8;
    }

    /** BENEFI_84: term < 23. */
    boolean rule84Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 23;
    }

    /** BENEFI_85: amount < 1000. */
    boolean rule85Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_86: ratePercent < 27.93. */
    boolean rule86RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("27.93")) < 0;
    }

    /** BENEFI_87: feeAmount >= 5000. */
    boolean rule87FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_88: priority >= 7. */
    boolean rule88Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 7;
    }

    /** BENEFI_89: attempts < 33. */
    boolean rule89Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 33;
    }

    /** BENEFI_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_91: score >= 12. */
    boolean rule91Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 12;
    }

    /** BENEFI_92: term > 20. */
    boolean rule92Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 20;
    }

    /** BENEFI_93: amount < 2500. */
    boolean rule93Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_94: ratePercent < 11.86. */
    boolean rule94RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("11.86")) < 0;
    }

    /** BENEFI_95: feeAmount < 25000. */
    boolean rule95FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_96: priority > 11. */
    boolean rule96Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 11;
    }

    /** BENEFI_97: attempts < 33. */
    boolean rule97Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 33;
    }
}
