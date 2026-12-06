package com.ovenstead.insurance.events3.service;

import com.ovenstead.insurance.events3.domain.Beneficiary;
import com.ovenstead.insurance.events3.repository.BeneficiaryRepository;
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
        if (rule1FeeAmount(beneficiary)) {
            problems.add("BENEFI_01");
        }
        if (rule2Priority(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3LimitAmount(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4Term(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Amount(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6Score(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Attempts(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8RatePercent(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9FeeAmount(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10Priority(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11LimitAmount(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12Term(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Amount(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14Score(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Attempts(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16RatePercent(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17FeeAmount(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18Priority(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19LimitAmount(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20Term(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Amount(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22Score(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Attempts(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24RatePercent(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25FeeAmount(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26Priority(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27LimitAmount(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28Term(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29Amount(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30Score(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Attempts(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32RatePercent(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33FeeAmount(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34Priority(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35LimitAmount(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36Term(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37Amount(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38Score(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Attempts(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40RatePercent(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41FeeAmount(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42Priority(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43LimitAmount(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44Term(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45Amount(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46Score(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Attempts(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48RatePercent(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49FeeAmount(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50Priority(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51LimitAmount(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52Term(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53Amount(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54Score(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Attempts(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56RatePercent(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57FeeAmount(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58Priority(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59LimitAmount(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60Term(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61Amount(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62Score(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Attempts(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64RatePercent(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65FeeAmount(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66Priority(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67LimitAmount(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68Term(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69Amount(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70Score(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Attempts(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72RatePercent(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73FeeAmount(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74Priority(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75LimitAmount(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76Term(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77Amount(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78Score(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Attempts(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80RatePercent(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81FeeAmount(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82Priority(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83LimitAmount(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84Term(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85Amount(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86Score(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Attempts(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88RatePercent(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89FeeAmount(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90Priority(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91LimitAmount(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92Term(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93Amount(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94Score(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Attempts(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96RatePercent(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97FeeAmount(beneficiary)) {
            problems.add("BENEFI_97");
        }
        return problems;
    }

    /** BENEFI_01: feeAmount >= 500. */
    boolean rule1FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_02: priority < 23. */
    boolean rule2Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 23;
    }

    /** BENEFI_03: limitAmount >= 10000. */
    boolean rule3LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_04: term < 19. */
    boolean rule4Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 19;
    }

    /** BENEFI_05: amount > 1000. */
    boolean rule5Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_06: score >= 32. */
    boolean rule6Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 32;
    }

    /** BENEFI_07: attempts < 40. */
    boolean rule7Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 40;
    }

    /** BENEFI_08: ratePercent >= 13.12. */
    boolean rule8RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("13.12")) >= 0;
    }

    /** BENEFI_09: feeAmount < 500. */
    boolean rule9FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_10: priority > 31. */
    boolean rule10Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 31;
    }

    /** BENEFI_11: limitAmount >= 500. */
    boolean rule11LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_12: term >= 37. */
    boolean rule12Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 37;
    }

    /** BENEFI_13: amount > 10000. */
    boolean rule13Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_14: score >= 38. */
    boolean rule14Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 38;
    }

    /** BENEFI_15: attempts >= 3. */
    boolean rule15Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 3;
    }

    /** BENEFI_16: ratePercent > 23.13. */
    boolean rule16RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("23.13")) > 0;
    }

    /** BENEFI_17: feeAmount >= 250. */
    boolean rule17FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_18: priority < 27. */
    boolean rule18Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 27;
    }

    /** BENEFI_19: limitAmount >= 25000. */
    boolean rule19LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_20: term < 39. */
    boolean rule20Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 39;
    }

    /** BENEFI_21: amount >= 500. */
    boolean rule21Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_22: score > 40. */
    boolean rule22Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 40;
    }

    /** BENEFI_23: attempts >= 26. */
    boolean rule23Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 26;
    }

    /** BENEFI_24: ratePercent < 2.61. */
    boolean rule24RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("2.61")) < 0;
    }

    /** BENEFI_25: feeAmount >= 2500. */
    boolean rule25FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_26: priority > 38. */
    boolean rule26Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 38;
    }

    /** BENEFI_27: limitAmount < 1000. */
    boolean rule27LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_28: term > 21. */
    boolean rule28Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 21;
    }

    /** BENEFI_29: amount > 2500. */
    boolean rule29Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_30: score > 2. */
    boolean rule30Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 2;
    }

    /** BENEFI_31: attempts > 12. */
    boolean rule31Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 12;
    }

    /** BENEFI_32: ratePercent >= 18.23. */
    boolean rule32RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("18.23")) >= 0;
    }

    /** BENEFI_33: feeAmount > 10000. */
    boolean rule33FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_34: priority >= 11. */
    boolean rule34Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 11;
    }

    /** BENEFI_35: limitAmount > 250. */
    boolean rule35LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_36: term < 22. */
    boolean rule36Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 22;
    }

    /** BENEFI_37: amount < 1000. */
    boolean rule37Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_38: score > 2. */
    boolean rule38Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 2;
    }

    /** BENEFI_39: attempts > 13. */
    boolean rule39Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 13;
    }

    /** BENEFI_40: ratePercent > 24.49. */
    boolean rule40RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("24.49")) > 0;
    }

    /** BENEFI_41: feeAmount < 10000. */
    boolean rule41FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_42: priority > 5. */
    boolean rule42Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 5;
    }

    /** BENEFI_43: limitAmount >= 500. */
    boolean rule43LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_44: term >= 22. */
    boolean rule44Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 22;
    }

    /** BENEFI_45: amount >= 10000. */
    boolean rule45Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_46: score >= 3. */
    boolean rule46Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 3;
    }

    /** BENEFI_47: attempts >= 19. */
    boolean rule47Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 19;
    }

    /** BENEFI_48: ratePercent < 2.19. */
    boolean rule48RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("2.19")) < 0;
    }

    /** BENEFI_49: feeAmount < 2500. */
    boolean rule49FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_50: priority >= 5. */
    boolean rule50Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 5;
    }

    /** BENEFI_51: limitAmount > 10000. */
    boolean rule51LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_52: term > 22. */
    boolean rule52Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 22;
    }

    /** BENEFI_53: amount >= 1000. */
    boolean rule53Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_54: score >= 37. */
    boolean rule54Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 37;
    }

    /** BENEFI_55: attempts > 34. */
    boolean rule55Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 34;
    }

    /** BENEFI_56: ratePercent >= 8.73. */
    boolean rule56RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("8.73")) >= 0;
    }

    /** BENEFI_57: feeAmount >= 1000. */
    boolean rule57FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_58: priority < 30. */
    boolean rule58Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 30;
    }

    /** BENEFI_59: limitAmount < 250. */
    boolean rule59LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_60: term >= 3. */
    boolean rule60Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 3;
    }

    /** BENEFI_61: amount > 2500. */
    boolean rule61Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_62: score > 27. */
    boolean rule62Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 27;
    }

    /** BENEFI_63: attempts < 9. */
    boolean rule63Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 9;
    }

    /** BENEFI_64: ratePercent >= 18.9. */
    boolean rule64RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("18.9")) >= 0;
    }

    /** BENEFI_65: feeAmount > 250. */
    boolean rule65FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_66: priority < 17. */
    boolean rule66Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 17;
    }

    /** BENEFI_67: limitAmount > 250. */
    boolean rule67LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_68: term > 40. */
    boolean rule68Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 40;
    }

    /** BENEFI_69: amount > 1000. */
    boolean rule69Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_70: score > 10. */
    boolean rule70Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 10;
    }

    /** BENEFI_71: attempts >= 3. */
    boolean rule71Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 3;
    }

    /** BENEFI_72: ratePercent < 23.36. */
    boolean rule72RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("23.36")) < 0;
    }

    /** BENEFI_73: feeAmount < 5000. */
    boolean rule73FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_74: priority < 13. */
    boolean rule74Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 13;
    }

    /** BENEFI_75: limitAmount >= 25000. */
    boolean rule75LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_76: term < 26. */
    boolean rule76Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 26;
    }

    /** BENEFI_77: amount < 2500. */
    boolean rule77Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_78: score >= 21. */
    boolean rule78Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 21;
    }

    /** BENEFI_79: attempts < 39. */
    boolean rule79Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 39;
    }

    /** BENEFI_80: ratePercent > 12.88. */
    boolean rule80RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("12.88")) > 0;
    }

    /** BENEFI_81: feeAmount >= 1000. */
    boolean rule81FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_82: priority < 20. */
    boolean rule82Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 20;
    }

    /** BENEFI_83: limitAmount > 25000. */
    boolean rule83LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_84: term >= 36. */
    boolean rule84Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 36;
    }

    /** BENEFI_85: amount >= 10000. */
    boolean rule85Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_86: score >= 37. */
    boolean rule86Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 37;
    }

    /** BENEFI_87: attempts > 7. */
    boolean rule87Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 7;
    }

    /** BENEFI_88: ratePercent < 24.91. */
    boolean rule88RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("24.91")) < 0;
    }

    /** BENEFI_89: feeAmount < 2500. */
    boolean rule89FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_90: priority >= 28. */
    boolean rule90Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 28;
    }

    /** BENEFI_91: limitAmount >= 1000. */
    boolean rule91LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_92: term >= 2. */
    boolean rule92Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 2;
    }

    /** BENEFI_93: amount < 250. */
    boolean rule93Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_94: score < 15. */
    boolean rule94Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 15;
    }

    /** BENEFI_95: attempts >= 17. */
    boolean rule95Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 17;
    }

    /** BENEFI_96: ratePercent >= 13.29. */
    boolean rule96RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("13.29")) >= 0;
    }

    /** BENEFI_97: feeAmount >= 500. */
    boolean rule97FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
