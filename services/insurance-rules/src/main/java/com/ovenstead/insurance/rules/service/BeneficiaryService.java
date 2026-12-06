package com.ovenstead.insurance.rules.service;

import com.ovenstead.insurance.rules.domain.Beneficiary;
import com.ovenstead.insurance.rules.repository.BeneficiaryRepository;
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
        if (rule3LimitAmount(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4Attempts(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Score(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6FeeAmount(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Term(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Amount(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Priority(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10RatePercent(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11LimitAmount(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12Attempts(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Score(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14FeeAmount(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Term(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Amount(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Priority(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18RatePercent(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19LimitAmount(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20Attempts(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Score(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22FeeAmount(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Term(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Amount(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Priority(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26RatePercent(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27LimitAmount(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28Attempts(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29Score(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30FeeAmount(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Term(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Amount(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Priority(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34RatePercent(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35LimitAmount(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36Attempts(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37Score(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38FeeAmount(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Term(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Amount(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Priority(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42RatePercent(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43LimitAmount(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44Attempts(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45Score(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46FeeAmount(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Term(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Amount(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Priority(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50RatePercent(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51LimitAmount(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52Attempts(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53Score(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54FeeAmount(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Term(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Amount(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Priority(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58RatePercent(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59LimitAmount(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60Attempts(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61Score(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62FeeAmount(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Term(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Amount(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Priority(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66RatePercent(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67LimitAmount(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68Attempts(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69Score(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70FeeAmount(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Term(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Amount(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Priority(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74RatePercent(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75LimitAmount(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76Attempts(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77Score(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78FeeAmount(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Term(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Amount(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Priority(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82RatePercent(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83LimitAmount(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84Attempts(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85Score(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86FeeAmount(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Term(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Amount(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Priority(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90RatePercent(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91LimitAmount(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92Attempts(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93Score(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94FeeAmount(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Term(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96Amount(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Priority(beneficiary)) {
            problems.add("BENEFI_97");
        }
        return problems;
    }

    /** BENEFI_01: priority < 11. */
    boolean rule1Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 11;
    }

    /** BENEFI_02: ratePercent >= 5.96. */
    boolean rule2RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.96")) >= 0;
    }

    /** BENEFI_03: limitAmount > 500. */
    boolean rule3LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_04: attempts < 34. */
    boolean rule4Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 34;
    }

    /** BENEFI_05: score < 14. */
    boolean rule5Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 14;
    }

    /** BENEFI_06: feeAmount < 250. */
    boolean rule6FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_07: term > 15. */
    boolean rule7Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 15;
    }

    /** BENEFI_08: amount > 2500. */
    boolean rule8Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_09: priority < 13. */
    boolean rule9Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 13;
    }

    /** BENEFI_10: ratePercent >= 13.58. */
    boolean rule10RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("13.58")) >= 0;
    }

    /** BENEFI_11: limitAmount < 2500. */
    boolean rule11LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_12: attempts > 4. */
    boolean rule12Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 4;
    }

    /** BENEFI_13: score < 26. */
    boolean rule13Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 26;
    }

    /** BENEFI_14: feeAmount > 500. */
    boolean rule14FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_15: term >= 13. */
    boolean rule15Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 13;
    }

    /** BENEFI_16: amount > 10000. */
    boolean rule16Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_17: priority < 10. */
    boolean rule17Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 10;
    }

    /** BENEFI_18: ratePercent >= 13.04. */
    boolean rule18RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("13.04")) >= 0;
    }

    /** BENEFI_19: limitAmount > 10000. */
    boolean rule19LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_20: attempts >= 24. */
    boolean rule20Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 24;
    }

    /** BENEFI_21: score > 35. */
    boolean rule21Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 35;
    }

    /** BENEFI_22: feeAmount < 250. */
    boolean rule22FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_23: term < 8. */
    boolean rule23Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 8;
    }

    /** BENEFI_24: amount < 250. */
    boolean rule24Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_25: priority >= 3. */
    boolean rule25Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 3;
    }

    /** BENEFI_26: ratePercent >= 6.18. */
    boolean rule26RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("6.18")) >= 0;
    }

    /** BENEFI_27: limitAmount >= 25000. */
    boolean rule27LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_28: attempts >= 17. */
    boolean rule28Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 17;
    }

    /** BENEFI_29: score < 21. */
    boolean rule29Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 21;
    }

    /** BENEFI_30: feeAmount >= 500. */
    boolean rule30FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_31: term > 22. */
    boolean rule31Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 22;
    }

    /** BENEFI_32: amount >= 500. */
    boolean rule32Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_33: priority > 28. */
    boolean rule33Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 28;
    }

    /** BENEFI_34: ratePercent >= 11.43. */
    boolean rule34RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("11.43")) >= 0;
    }

    /** BENEFI_35: limitAmount >= 1000. */
    boolean rule35LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_36: attempts < 3. */
    boolean rule36Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 3;
    }

    /** BENEFI_37: score >= 9. */
    boolean rule37Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 9;
    }

    /** BENEFI_38: feeAmount >= 250. */
    boolean rule38FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_39: term > 39. */
    boolean rule39Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 39;
    }

    /** BENEFI_40: amount > 500. */
    boolean rule40Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_41: priority < 25. */
    boolean rule41Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 25;
    }

    /** BENEFI_42: ratePercent < 1.06. */
    boolean rule42RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("1.06")) < 0;
    }

    /** BENEFI_43: limitAmount > 25000. */
    boolean rule43LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_44: attempts >= 34. */
    boolean rule44Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 34;
    }

    /** BENEFI_45: score > 25. */
    boolean rule45Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 25;
    }

    /** BENEFI_46: feeAmount > 1000. */
    boolean rule46FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_47: term < 18. */
    boolean rule47Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 18;
    }

    /** BENEFI_48: amount > 10000. */
    boolean rule48Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_49: priority > 25. */
    boolean rule49Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 25;
    }

    /** BENEFI_50: ratePercent > 23.64. */
    boolean rule50RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("23.64")) > 0;
    }

    /** BENEFI_51: limitAmount >= 25000. */
    boolean rule51LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_52: attempts < 19. */
    boolean rule52Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 19;
    }

    /** BENEFI_53: score > 24. */
    boolean rule53Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 24;
    }

    /** BENEFI_54: feeAmount < 25000. */
    boolean rule54FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_55: term < 19. */
    boolean rule55Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 19;
    }

    /** BENEFI_56: amount > 250. */
    boolean rule56Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_57: priority >= 13. */
    boolean rule57Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 13;
    }

    /** BENEFI_58: ratePercent >= 14.88. */
    boolean rule58RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.88")) >= 0;
    }

    /** BENEFI_59: limitAmount < 2500. */
    boolean rule59LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_60: attempts >= 33. */
    boolean rule60Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 33;
    }

    /** BENEFI_61: score >= 26. */
    boolean rule61Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 26;
    }

    /** BENEFI_62: feeAmount >= 5000. */
    boolean rule62FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_63: term < 3. */
    boolean rule63Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 3;
    }

    /** BENEFI_64: amount > 25000. */
    boolean rule64Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_65: priority >= 29. */
    boolean rule65Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 29;
    }

    /** BENEFI_66: ratePercent > 4.39. */
    boolean rule66RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("4.39")) > 0;
    }

    /** BENEFI_67: limitAmount < 250. */
    boolean rule67LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_68: attempts > 11. */
    boolean rule68Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 11;
    }

    /** BENEFI_69: score < 10. */
    boolean rule69Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 10;
    }

    /** BENEFI_70: feeAmount >= 250. */
    boolean rule70FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_71: term > 24. */
    boolean rule71Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 24;
    }

    /** BENEFI_72: amount < 2500. */
    boolean rule72Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_73: priority > 21. */
    boolean rule73Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 21;
    }

    /** BENEFI_74: ratePercent > 14.95. */
    boolean rule74RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.95")) > 0;
    }

    /** BENEFI_75: limitAmount < 10000. */
    boolean rule75LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_76: attempts >= 33. */
    boolean rule76Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 33;
    }

    /** BENEFI_77: score >= 33. */
    boolean rule77Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 33;
    }

    /** BENEFI_78: feeAmount > 500. */
    boolean rule78FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_79: term >= 31. */
    boolean rule79Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 31;
    }

    /** BENEFI_80: amount > 5000. */
    boolean rule80Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_81: priority < 24. */
    boolean rule81Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 24;
    }

    /** BENEFI_82: ratePercent > 2.49. */
    boolean rule82RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("2.49")) > 0;
    }

    /** BENEFI_83: limitAmount > 2500. */
    boolean rule83LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_84: attempts < 9. */
    boolean rule84Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 9;
    }

    /** BENEFI_85: score >= 33. */
    boolean rule85Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 33;
    }

    /** BENEFI_86: feeAmount >= 500. */
    boolean rule86FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_87: term > 8. */
    boolean rule87Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 8;
    }

    /** BENEFI_88: amount > 500. */
    boolean rule88Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_89: priority < 5. */
    boolean rule89Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 5;
    }

    /** BENEFI_90: ratePercent >= 22.53. */
    boolean rule90RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("22.53")) >= 0;
    }

    /** BENEFI_91: limitAmount < 5000. */
    boolean rule91LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_92: attempts > 33. */
    boolean rule92Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 33;
    }

    /** BENEFI_93: score < 17. */
    boolean rule93Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 17;
    }

    /** BENEFI_94: feeAmount < 500. */
    boolean rule94FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_95: term > 30. */
    boolean rule95Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 30;
    }

    /** BENEFI_96: amount > 2500. */
    boolean rule96Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_97: priority < 7. */
    boolean rule97Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 7;
    }
}
