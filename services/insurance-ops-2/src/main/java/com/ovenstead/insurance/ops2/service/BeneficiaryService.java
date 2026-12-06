package com.ovenstead.insurance.ops2.service;

import com.ovenstead.insurance.ops2.domain.Beneficiary;
import com.ovenstead.insurance.ops2.repository.BeneficiaryRepository;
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
        if (rule2RatePercent(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Term(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4FeeAmount(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Amount(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6LimitAmount(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Score(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Priority(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Attempts(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10RatePercent(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Term(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12FeeAmount(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Amount(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14LimitAmount(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Score(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Priority(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Attempts(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18RatePercent(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Term(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20FeeAmount(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Amount(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22LimitAmount(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Score(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Priority(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Attempts(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26RatePercent(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27Term(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28FeeAmount(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29Amount(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30LimitAmount(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Score(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Priority(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Attempts(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34RatePercent(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35Term(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36FeeAmount(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37Amount(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38LimitAmount(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Score(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Priority(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Attempts(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42RatePercent(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43Term(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44FeeAmount(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45Amount(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46LimitAmount(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Score(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Priority(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Attempts(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50RatePercent(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51Term(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52FeeAmount(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53Amount(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54LimitAmount(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Score(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Priority(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Attempts(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58RatePercent(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59Term(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60FeeAmount(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61Amount(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62LimitAmount(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Score(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Priority(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Attempts(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66RatePercent(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67Term(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68FeeAmount(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69Amount(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70LimitAmount(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Score(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Priority(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Attempts(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74RatePercent(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75Term(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76FeeAmount(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77Amount(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78LimitAmount(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Score(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Priority(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Attempts(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82RatePercent(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83Term(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84FeeAmount(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85Amount(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86LimitAmount(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Score(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Priority(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Attempts(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90RatePercent(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91Term(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92FeeAmount(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93Amount(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94LimitAmount(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Score(beneficiary)) {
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

    /** BENEFI_01: attempts < 3. */
    boolean rule1Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 3;
    }

    /** BENEFI_02: ratePercent < 20.18. */
    boolean rule2RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("20.18")) < 0;
    }

    /** BENEFI_03: term >= 12. */
    boolean rule3Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 12;
    }

    /** BENEFI_04: feeAmount < 25000. */
    boolean rule4FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_05: amount > 2500. */
    boolean rule5Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_07: score > 7. */
    boolean rule7Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 7;
    }

    /** BENEFI_08: priority < 39. */
    boolean rule8Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 39;
    }

    /** BENEFI_09: attempts > 17. */
    boolean rule9Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 17;
    }

    /** BENEFI_10: ratePercent >= 17.83. */
    boolean rule10RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("17.83")) >= 0;
    }

    /** BENEFI_11: term < 32. */
    boolean rule11Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 32;
    }

    /** BENEFI_12: feeAmount >= 25000. */
    boolean rule12FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_13: amount < 1000. */
    boolean rule13Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_14: limitAmount < 2500. */
    boolean rule14LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_15: score < 31. */
    boolean rule15Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 31;
    }

    /** BENEFI_16: priority < 21. */
    boolean rule16Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 21;
    }

    /** BENEFI_17: attempts >= 12. */
    boolean rule17Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 12;
    }

    /** BENEFI_18: ratePercent > 13.22. */
    boolean rule18RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("13.22")) > 0;
    }

    /** BENEFI_19: term >= 22. */
    boolean rule19Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 22;
    }

    /** BENEFI_20: feeAmount >= 500. */
    boolean rule20FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_21: amount < 250. */
    boolean rule21Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_22: limitAmount >= 25000. */
    boolean rule22LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_23: score > 16. */
    boolean rule23Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 16;
    }

    /** BENEFI_24: priority >= 28. */
    boolean rule24Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 28;
    }

    /** BENEFI_25: attempts > 16. */
    boolean rule25Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 16;
    }

    /** BENEFI_26: ratePercent > 26.37. */
    boolean rule26RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("26.37")) > 0;
    }

    /** BENEFI_27: term > 13. */
    boolean rule27Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 13;
    }

    /** BENEFI_28: feeAmount >= 10000. */
    boolean rule28FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_29: amount >= 2500. */
    boolean rule29Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_30: limitAmount > 500. */
    boolean rule30LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_31: score >= 3. */
    boolean rule31Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 3;
    }

    /** BENEFI_32: priority < 22. */
    boolean rule32Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 22;
    }

    /** BENEFI_33: attempts > 25. */
    boolean rule33Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 25;
    }

    /** BENEFI_34: ratePercent > 6.89. */
    boolean rule34RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("6.89")) > 0;
    }

    /** BENEFI_35: term >= 24. */
    boolean rule35Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 24;
    }

    /** BENEFI_36: feeAmount < 500. */
    boolean rule36FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_37: amount >= 1000. */
    boolean rule37Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_38: limitAmount >= 10000. */
    boolean rule38LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_39: score > 17. */
    boolean rule39Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 17;
    }

    /** BENEFI_40: priority > 9. */
    boolean rule40Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 9;
    }

    /** BENEFI_41: attempts > 36. */
    boolean rule41Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 36;
    }

    /** BENEFI_42: ratePercent >= 3.82. */
    boolean rule42RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("3.82")) >= 0;
    }

    /** BENEFI_43: term > 23. */
    boolean rule43Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 23;
    }

    /** BENEFI_44: feeAmount < 5000. */
    boolean rule44FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_45: amount > 500. */
    boolean rule45Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_46: limitAmount >= 10000. */
    boolean rule46LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_47: score < 34. */
    boolean rule47Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 34;
    }

    /** BENEFI_48: priority > 10. */
    boolean rule48Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 10;
    }

    /** BENEFI_49: attempts > 13. */
    boolean rule49Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 13;
    }

    /** BENEFI_50: ratePercent >= 10.94. */
    boolean rule50RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("10.94")) >= 0;
    }

    /** BENEFI_51: term >= 17. */
    boolean rule51Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 17;
    }

    /** BENEFI_52: feeAmount >= 250. */
    boolean rule52FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_53: amount >= 10000. */
    boolean rule53Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_54: limitAmount > 1000. */
    boolean rule54LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_55: score > 9. */
    boolean rule55Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 9;
    }

    /** BENEFI_56: priority < 8. */
    boolean rule56Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 8;
    }

    /** BENEFI_57: attempts < 37. */
    boolean rule57Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 37;
    }

    /** BENEFI_58: ratePercent < 24.46. */
    boolean rule58RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("24.46")) < 0;
    }

    /** BENEFI_59: term < 11. */
    boolean rule59Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 11;
    }

    /** BENEFI_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_61: amount >= 5000. */
    boolean rule61Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_62: limitAmount >= 250. */
    boolean rule62LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_63: score > 11. */
    boolean rule63Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 11;
    }

    /** BENEFI_64: priority >= 40. */
    boolean rule64Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 40;
    }

    /** BENEFI_65: attempts > 20. */
    boolean rule65Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 20;
    }

    /** BENEFI_66: ratePercent < 3.63. */
    boolean rule66RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("3.63")) < 0;
    }

    /** BENEFI_67: term < 10. */
    boolean rule67Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 10;
    }

    /** BENEFI_68: feeAmount >= 25000. */
    boolean rule68FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_69: amount >= 5000. */
    boolean rule69Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_70: limitAmount >= 2500. */
    boolean rule70LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_71: score < 13. */
    boolean rule71Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 13;
    }

    /** BENEFI_72: priority > 34. */
    boolean rule72Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 34;
    }

    /** BENEFI_73: attempts >= 26. */
    boolean rule73Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 26;
    }

    /** BENEFI_74: ratePercent > 21.09. */
    boolean rule74RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("21.09")) > 0;
    }

    /** BENEFI_75: term >= 17. */
    boolean rule75Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 17;
    }

    /** BENEFI_76: feeAmount < 1000. */
    boolean rule76FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BENEFI_77: amount >= 500. */
    boolean rule77Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_78: limitAmount >= 2500. */
    boolean rule78LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_79: score > 30. */
    boolean rule79Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 30;
    }

    /** BENEFI_80: priority >= 31. */
    boolean rule80Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 31;
    }

    /** BENEFI_81: attempts > 36. */
    boolean rule81Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 36;
    }

    /** BENEFI_82: ratePercent < 7.97. */
    boolean rule82RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.97")) < 0;
    }

    /** BENEFI_83: term > 32. */
    boolean rule83Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 32;
    }

    /** BENEFI_84: feeAmount >= 25000. */
    boolean rule84FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_85: amount < 5000. */
    boolean rule85Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_86: limitAmount >= 250. */
    boolean rule86LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_87: score < 38. */
    boolean rule87Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 38;
    }

    /** BENEFI_88: priority > 29. */
    boolean rule88Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 29;
    }

    /** BENEFI_89: attempts >= 30. */
    boolean rule89Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 30;
    }

    /** BENEFI_90: ratePercent < 14.99. */
    boolean rule90RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.99")) < 0;
    }

    /** BENEFI_91: term < 30. */
    boolean rule91Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 30;
    }

    /** BENEFI_92: feeAmount < 250. */
    boolean rule92FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_93: amount >= 500. */
    boolean rule93Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_94: limitAmount < 2500. */
    boolean rule94LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BENEFI_95: score > 2. */
    boolean rule95Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 2;
    }

    /** BENEFI_96: priority < 25. */
    boolean rule96Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 25;
    }

    /** BENEFI_97: attempts < 37. */
    boolean rule97Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 37;
    }
}
