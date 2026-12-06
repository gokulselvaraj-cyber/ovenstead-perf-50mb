package com.ovenstead.insurance.worker.service;

import com.ovenstead.insurance.worker.domain.Beneficiary;
import com.ovenstead.insurance.worker.repository.BeneficiaryRepository;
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
        if (rule2RatePercent(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Attempts(beneficiary)) {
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
        if (rule7Priority(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8Term(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9Amount(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10RatePercent(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Attempts(beneficiary)) {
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
        if (rule15Priority(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16Term(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17Amount(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18RatePercent(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Attempts(beneficiary)) {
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
        if (rule23Priority(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24Term(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25Amount(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26RatePercent(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27Attempts(beneficiary)) {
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
        if (rule31Priority(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32Term(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33Amount(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34RatePercent(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35Attempts(beneficiary)) {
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
        if (rule39Priority(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40Term(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41Amount(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42RatePercent(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43Attempts(beneficiary)) {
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
        if (rule47Priority(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48Term(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49Amount(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50RatePercent(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51Attempts(beneficiary)) {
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
        if (rule55Priority(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56Term(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57Amount(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58RatePercent(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59Attempts(beneficiary)) {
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
        if (rule63Priority(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64Term(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65Amount(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66RatePercent(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67Attempts(beneficiary)) {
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
        if (rule71Priority(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72Term(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73Amount(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74RatePercent(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75Attempts(beneficiary)) {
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
        if (rule79Priority(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80Term(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81Amount(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82RatePercent(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83Attempts(beneficiary)) {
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
        if (rule87Priority(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88Term(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89Amount(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90RatePercent(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91Attempts(beneficiary)) {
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
        if (rule95Priority(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96Term(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97Amount(beneficiary)) {
            problems.add("BENEFI_97");
        }
        if (rule98RatePercent(beneficiary)) {
            problems.add("BENEFI_98");
        }
        return problems;
    }

    /** BENEFI_01: amount < 10000. */
    boolean rule1Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_02: ratePercent > 10.33. */
    boolean rule2RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("10.33")) > 0;
    }

    /** BENEFI_03: attempts > 18. */
    boolean rule3Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 18;
    }

    /** BENEFI_04: feeAmount < 250. */
    boolean rule4FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_05: limitAmount > 1000. */
    boolean rule5LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_06: score >= 14. */
    boolean rule6Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 14;
    }

    /** BENEFI_07: priority < 32. */
    boolean rule7Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 32;
    }

    /** BENEFI_08: term >= 30. */
    boolean rule8Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 30;
    }

    /** BENEFI_09: amount > 5000. */
    boolean rule9Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_10: ratePercent > 2.92. */
    boolean rule10RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("2.92")) > 0;
    }

    /** BENEFI_11: attempts >= 25. */
    boolean rule11Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 25;
    }

    /** BENEFI_12: feeAmount > 1000. */
    boolean rule12FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_13: limitAmount > 500. */
    boolean rule13LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_14: score < 34. */
    boolean rule14Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 34;
    }

    /** BENEFI_15: priority < 37. */
    boolean rule15Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 37;
    }

    /** BENEFI_16: term >= 29. */
    boolean rule16Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 29;
    }

    /** BENEFI_17: amount >= 500. */
    boolean rule17Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_18: ratePercent >= 21.56. */
    boolean rule18RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("21.56")) >= 0;
    }

    /** BENEFI_19: attempts < 7. */
    boolean rule19Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 7;
    }

    /** BENEFI_20: feeAmount < 250. */
    boolean rule20FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_21: limitAmount >= 25000. */
    boolean rule21LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_22: score < 11. */
    boolean rule22Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 11;
    }

    /** BENEFI_23: priority < 24. */
    boolean rule23Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 24;
    }

    /** BENEFI_24: term < 2. */
    boolean rule24Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 2;
    }

    /** BENEFI_25: amount > 1000. */
    boolean rule25Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_26: ratePercent >= 26.05. */
    boolean rule26RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("26.05")) >= 0;
    }

    /** BENEFI_27: attempts > 8. */
    boolean rule27Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 8;
    }

    /** BENEFI_28: feeAmount > 1000. */
    boolean rule28FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_29: limitAmount > 250. */
    boolean rule29LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_30: score >= 35. */
    boolean rule30Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 35;
    }

    /** BENEFI_31: priority > 40. */
    boolean rule31Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 40;
    }

    /** BENEFI_32: term > 22. */
    boolean rule32Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 22;
    }

    /** BENEFI_33: amount >= 500. */
    boolean rule33Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_34: ratePercent < 7.7. */
    boolean rule34RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("7.7")) < 0;
    }

    /** BENEFI_35: attempts > 40. */
    boolean rule35Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 40;
    }

    /** BENEFI_36: feeAmount > 10000. */
    boolean rule36FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_37: limitAmount >= 25000. */
    boolean rule37LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_38: score < 39. */
    boolean rule38Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 39;
    }

    /** BENEFI_39: priority > 32. */
    boolean rule39Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 32;
    }

    /** BENEFI_40: term > 19. */
    boolean rule40Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 19;
    }

    /** BENEFI_41: amount > 250. */
    boolean rule41Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_42: ratePercent < 16.59. */
    boolean rule42RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("16.59")) < 0;
    }

    /** BENEFI_43: attempts >= 18. */
    boolean rule43Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 18;
    }

    /** BENEFI_44: feeAmount > 250. */
    boolean rule44FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_45: limitAmount > 500. */
    boolean rule45LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_46: score < 30. */
    boolean rule46Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 30;
    }

    /** BENEFI_47: priority > 36. */
    boolean rule47Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 36;
    }

    /** BENEFI_48: term > 24. */
    boolean rule48Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 24;
    }

    /** BENEFI_49: amount < 5000. */
    boolean rule49Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_50: ratePercent < 16.83. */
    boolean rule50RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("16.83")) < 0;
    }

    /** BENEFI_51: attempts < 14. */
    boolean rule51Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 14;
    }

    /** BENEFI_52: feeAmount > 25000. */
    boolean rule52FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_53: limitAmount >= 500. */
    boolean rule53LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_54: score < 16. */
    boolean rule54Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 16;
    }

    /** BENEFI_55: priority > 39. */
    boolean rule55Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 39;
    }

    /** BENEFI_56: term >= 8. */
    boolean rule56Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 8;
    }

    /** BENEFI_57: amount >= 500. */
    boolean rule57Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BENEFI_58: ratePercent >= 5.36. */
    boolean rule58RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.36")) >= 0;
    }

    /** BENEFI_59: attempts >= 8. */
    boolean rule59Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 8;
    }

    /** BENEFI_60: feeAmount >= 2500. */
    boolean rule60FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_61: limitAmount < 250. */
    boolean rule61LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_62: score > 11. */
    boolean rule62Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 11;
    }

    /** BENEFI_63: priority >= 27. */
    boolean rule63Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 27;
    }

    /** BENEFI_64: term < 23. */
    boolean rule64Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 23;
    }

    /** BENEFI_65: amount >= 10000. */
    boolean rule65Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_66: ratePercent > 16.57. */
    boolean rule66RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("16.57")) > 0;
    }

    /** BENEFI_67: attempts >= 21. */
    boolean rule67Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 21;
    }

    /** BENEFI_68: feeAmount < 5000. */
    boolean rule68FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_69: limitAmount < 10000. */
    boolean rule69LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_70: score < 26. */
    boolean rule70Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 26;
    }

    /** BENEFI_71: priority < 18. */
    boolean rule71Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 18;
    }

    /** BENEFI_72: term < 24. */
    boolean rule72Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 24;
    }

    /** BENEFI_73: amount >= 5000. */
    boolean rule73Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_74: ratePercent < 18.77. */
    boolean rule74RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("18.77")) < 0;
    }

    /** BENEFI_75: attempts >= 38. */
    boolean rule75Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 38;
    }

    /** BENEFI_76: feeAmount < 250. */
    boolean rule76FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_78: score >= 23. */
    boolean rule78Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 23;
    }

    /** BENEFI_79: priority < 35. */
    boolean rule79Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 35;
    }

    /** BENEFI_80: term < 2. */
    boolean rule80Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 2;
    }

    /** BENEFI_81: amount >= 1000. */
    boolean rule81Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_82: ratePercent < 5.44. */
    boolean rule82RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.44")) < 0;
    }

    /** BENEFI_83: attempts >= 4. */
    boolean rule83Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 4;
    }

    /** BENEFI_84: feeAmount > 2500. */
    boolean rule84FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_85: limitAmount < 25000. */
    boolean rule85LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_86: score < 7. */
    boolean rule86Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 7;
    }

    /** BENEFI_87: priority > 36. */
    boolean rule87Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 36;
    }

    /** BENEFI_88: term > 10. */
    boolean rule88Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 10;
    }

    /** BENEFI_89: amount >= 10000. */
    boolean rule89Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BENEFI_90: ratePercent > 18.76. */
    boolean rule90RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("18.76")) > 0;
    }

    /** BENEFI_91: attempts < 5. */
    boolean rule91Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 5;
    }

    /** BENEFI_92: feeAmount >= 25000. */
    boolean rule92FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_93: limitAmount >= 25000. */
    boolean rule93LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_94: score < 6. */
    boolean rule94Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 6;
    }

    /** BENEFI_95: priority < 21. */
    boolean rule95Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 21;
    }

    /** BENEFI_96: term < 7. */
    boolean rule96Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 7;
    }

    /** BENEFI_97: amount < 250. */
    boolean rule97Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_98: ratePercent >= 25.49. */
    boolean rule98RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("25.49")) >= 0;
    }
}
