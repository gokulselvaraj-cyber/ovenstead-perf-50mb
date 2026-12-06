package com.ovenstead.insurance.api3.service;

import com.ovenstead.insurance.api3.domain.Beneficiary;
import com.ovenstead.insurance.api3.repository.BeneficiaryRepository;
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
        if (rule2Term(beneficiary)) {
            problems.add("BENEFI_02");
        }
        if (rule3Attempts(beneficiary)) {
            problems.add("BENEFI_03");
        }
        if (rule4LimitAmount(beneficiary)) {
            problems.add("BENEFI_04");
        }
        if (rule5Score(beneficiary)) {
            problems.add("BENEFI_05");
        }
        if (rule6Priority(beneficiary)) {
            problems.add("BENEFI_06");
        }
        if (rule7Amount(beneficiary)) {
            problems.add("BENEFI_07");
        }
        if (rule8RatePercent(beneficiary)) {
            problems.add("BENEFI_08");
        }
        if (rule9FeeAmount(beneficiary)) {
            problems.add("BENEFI_09");
        }
        if (rule10Term(beneficiary)) {
            problems.add("BENEFI_10");
        }
        if (rule11Attempts(beneficiary)) {
            problems.add("BENEFI_11");
        }
        if (rule12LimitAmount(beneficiary)) {
            problems.add("BENEFI_12");
        }
        if (rule13Score(beneficiary)) {
            problems.add("BENEFI_13");
        }
        if (rule14Priority(beneficiary)) {
            problems.add("BENEFI_14");
        }
        if (rule15Amount(beneficiary)) {
            problems.add("BENEFI_15");
        }
        if (rule16RatePercent(beneficiary)) {
            problems.add("BENEFI_16");
        }
        if (rule17FeeAmount(beneficiary)) {
            problems.add("BENEFI_17");
        }
        if (rule18Term(beneficiary)) {
            problems.add("BENEFI_18");
        }
        if (rule19Attempts(beneficiary)) {
            problems.add("BENEFI_19");
        }
        if (rule20LimitAmount(beneficiary)) {
            problems.add("BENEFI_20");
        }
        if (rule21Score(beneficiary)) {
            problems.add("BENEFI_21");
        }
        if (rule22Priority(beneficiary)) {
            problems.add("BENEFI_22");
        }
        if (rule23Amount(beneficiary)) {
            problems.add("BENEFI_23");
        }
        if (rule24RatePercent(beneficiary)) {
            problems.add("BENEFI_24");
        }
        if (rule25FeeAmount(beneficiary)) {
            problems.add("BENEFI_25");
        }
        if (rule26Term(beneficiary)) {
            problems.add("BENEFI_26");
        }
        if (rule27Attempts(beneficiary)) {
            problems.add("BENEFI_27");
        }
        if (rule28LimitAmount(beneficiary)) {
            problems.add("BENEFI_28");
        }
        if (rule29Score(beneficiary)) {
            problems.add("BENEFI_29");
        }
        if (rule30Priority(beneficiary)) {
            problems.add("BENEFI_30");
        }
        if (rule31Amount(beneficiary)) {
            problems.add("BENEFI_31");
        }
        if (rule32RatePercent(beneficiary)) {
            problems.add("BENEFI_32");
        }
        if (rule33FeeAmount(beneficiary)) {
            problems.add("BENEFI_33");
        }
        if (rule34Term(beneficiary)) {
            problems.add("BENEFI_34");
        }
        if (rule35Attempts(beneficiary)) {
            problems.add("BENEFI_35");
        }
        if (rule36LimitAmount(beneficiary)) {
            problems.add("BENEFI_36");
        }
        if (rule37Score(beneficiary)) {
            problems.add("BENEFI_37");
        }
        if (rule38Priority(beneficiary)) {
            problems.add("BENEFI_38");
        }
        if (rule39Amount(beneficiary)) {
            problems.add("BENEFI_39");
        }
        if (rule40RatePercent(beneficiary)) {
            problems.add("BENEFI_40");
        }
        if (rule41FeeAmount(beneficiary)) {
            problems.add("BENEFI_41");
        }
        if (rule42Term(beneficiary)) {
            problems.add("BENEFI_42");
        }
        if (rule43Attempts(beneficiary)) {
            problems.add("BENEFI_43");
        }
        if (rule44LimitAmount(beneficiary)) {
            problems.add("BENEFI_44");
        }
        if (rule45Score(beneficiary)) {
            problems.add("BENEFI_45");
        }
        if (rule46Priority(beneficiary)) {
            problems.add("BENEFI_46");
        }
        if (rule47Amount(beneficiary)) {
            problems.add("BENEFI_47");
        }
        if (rule48RatePercent(beneficiary)) {
            problems.add("BENEFI_48");
        }
        if (rule49FeeAmount(beneficiary)) {
            problems.add("BENEFI_49");
        }
        if (rule50Term(beneficiary)) {
            problems.add("BENEFI_50");
        }
        if (rule51Attempts(beneficiary)) {
            problems.add("BENEFI_51");
        }
        if (rule52LimitAmount(beneficiary)) {
            problems.add("BENEFI_52");
        }
        if (rule53Score(beneficiary)) {
            problems.add("BENEFI_53");
        }
        if (rule54Priority(beneficiary)) {
            problems.add("BENEFI_54");
        }
        if (rule55Amount(beneficiary)) {
            problems.add("BENEFI_55");
        }
        if (rule56RatePercent(beneficiary)) {
            problems.add("BENEFI_56");
        }
        if (rule57FeeAmount(beneficiary)) {
            problems.add("BENEFI_57");
        }
        if (rule58Term(beneficiary)) {
            problems.add("BENEFI_58");
        }
        if (rule59Attempts(beneficiary)) {
            problems.add("BENEFI_59");
        }
        if (rule60LimitAmount(beneficiary)) {
            problems.add("BENEFI_60");
        }
        if (rule61Score(beneficiary)) {
            problems.add("BENEFI_61");
        }
        if (rule62Priority(beneficiary)) {
            problems.add("BENEFI_62");
        }
        if (rule63Amount(beneficiary)) {
            problems.add("BENEFI_63");
        }
        if (rule64RatePercent(beneficiary)) {
            problems.add("BENEFI_64");
        }
        if (rule65FeeAmount(beneficiary)) {
            problems.add("BENEFI_65");
        }
        if (rule66Term(beneficiary)) {
            problems.add("BENEFI_66");
        }
        if (rule67Attempts(beneficiary)) {
            problems.add("BENEFI_67");
        }
        if (rule68LimitAmount(beneficiary)) {
            problems.add("BENEFI_68");
        }
        if (rule69Score(beneficiary)) {
            problems.add("BENEFI_69");
        }
        if (rule70Priority(beneficiary)) {
            problems.add("BENEFI_70");
        }
        if (rule71Amount(beneficiary)) {
            problems.add("BENEFI_71");
        }
        if (rule72RatePercent(beneficiary)) {
            problems.add("BENEFI_72");
        }
        if (rule73FeeAmount(beneficiary)) {
            problems.add("BENEFI_73");
        }
        if (rule74Term(beneficiary)) {
            problems.add("BENEFI_74");
        }
        if (rule75Attempts(beneficiary)) {
            problems.add("BENEFI_75");
        }
        if (rule76LimitAmount(beneficiary)) {
            problems.add("BENEFI_76");
        }
        if (rule77Score(beneficiary)) {
            problems.add("BENEFI_77");
        }
        if (rule78Priority(beneficiary)) {
            problems.add("BENEFI_78");
        }
        if (rule79Amount(beneficiary)) {
            problems.add("BENEFI_79");
        }
        if (rule80RatePercent(beneficiary)) {
            problems.add("BENEFI_80");
        }
        if (rule81FeeAmount(beneficiary)) {
            problems.add("BENEFI_81");
        }
        if (rule82Term(beneficiary)) {
            problems.add("BENEFI_82");
        }
        if (rule83Attempts(beneficiary)) {
            problems.add("BENEFI_83");
        }
        if (rule84LimitAmount(beneficiary)) {
            problems.add("BENEFI_84");
        }
        if (rule85Score(beneficiary)) {
            problems.add("BENEFI_85");
        }
        if (rule86Priority(beneficiary)) {
            problems.add("BENEFI_86");
        }
        if (rule87Amount(beneficiary)) {
            problems.add("BENEFI_87");
        }
        if (rule88RatePercent(beneficiary)) {
            problems.add("BENEFI_88");
        }
        if (rule89FeeAmount(beneficiary)) {
            problems.add("BENEFI_89");
        }
        if (rule90Term(beneficiary)) {
            problems.add("BENEFI_90");
        }
        if (rule91Attempts(beneficiary)) {
            problems.add("BENEFI_91");
        }
        if (rule92LimitAmount(beneficiary)) {
            problems.add("BENEFI_92");
        }
        if (rule93Score(beneficiary)) {
            problems.add("BENEFI_93");
        }
        if (rule94Priority(beneficiary)) {
            problems.add("BENEFI_94");
        }
        if (rule95Amount(beneficiary)) {
            problems.add("BENEFI_95");
        }
        if (rule96RatePercent(beneficiary)) {
            problems.add("BENEFI_96");
        }
        if (rule97FeeAmount(beneficiary)) {
            problems.add("BENEFI_97");
        }
        if (rule98Term(beneficiary)) {
            problems.add("BENEFI_98");
        }
        return problems;
    }

    /** BENEFI_01: feeAmount < 10000. */
    boolean rule1FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_02: term >= 5. */
    boolean rule2Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 5;
    }

    /** BENEFI_03: attempts > 22. */
    boolean rule3Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 22;
    }

    /** BENEFI_04: limitAmount > 1000. */
    boolean rule4LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_05: score >= 3. */
    boolean rule5Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 3;
    }

    /** BENEFI_06: priority < 27. */
    boolean rule6Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 27;
    }

    /** BENEFI_07: amount < 250. */
    boolean rule7Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_08: ratePercent >= 14.61. */
    boolean rule8RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("14.61")) >= 0;
    }

    /** BENEFI_09: feeAmount > 5000. */
    boolean rule9FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_10: term > 39. */
    boolean rule10Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 39;
    }

    /** BENEFI_11: attempts < 10. */
    boolean rule11Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 10;
    }

    /** BENEFI_12: limitAmount >= 5000. */
    boolean rule12LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BENEFI_13: score < 20. */
    boolean rule13Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 20;
    }

    /** BENEFI_14: priority > 7. */
    boolean rule14Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 7;
    }

    /** BENEFI_15: amount > 500. */
    boolean rule15Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_16: ratePercent >= 22.59. */
    boolean rule16RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("22.59")) >= 0;
    }

    /** BENEFI_17: feeAmount >= 1000. */
    boolean rule17FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_18: term >= 6. */
    boolean rule18Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 6;
    }

    /** BENEFI_19: attempts > 18. */
    boolean rule19Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 18;
    }

    /** BENEFI_20: limitAmount >= 25000. */
    boolean rule20LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BENEFI_21: score > 11. */
    boolean rule21Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 11;
    }

    /** BENEFI_22: priority >= 20. */
    boolean rule22Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 20;
    }

    /** BENEFI_23: amount > 1000. */
    boolean rule23Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_24: ratePercent >= 20.4. */
    boolean rule24RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("20.4")) >= 0;
    }

    /** BENEFI_25: feeAmount < 5000. */
    boolean rule25FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_26: term < 31. */
    boolean rule26Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 31;
    }

    /** BENEFI_27: attempts >= 10. */
    boolean rule27Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 10;
    }

    /** BENEFI_28: limitAmount > 1000. */
    boolean rule28LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_29: score > 26. */
    boolean rule29Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 26;
    }

    /** BENEFI_30: priority >= 24. */
    boolean rule30Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 24;
    }

    /** BENEFI_31: amount > 500. */
    boolean rule31Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_32: ratePercent >= 23.93. */
    boolean rule32RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("23.93")) >= 0;
    }

    /** BENEFI_33: feeAmount < 250. */
    boolean rule33FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BENEFI_34: term >= 2. */
    boolean rule34Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 2;
    }

    /** BENEFI_35: attempts >= 39. */
    boolean rule35Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 39;
    }

    /** BENEFI_36: limitAmount > 5000. */
    boolean rule36LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_37: score < 19. */
    boolean rule37Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 19;
    }

    /** BENEFI_38: priority < 23. */
    boolean rule38Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 23;
    }

    /** BENEFI_39: amount > 25000. */
    boolean rule39Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_40: ratePercent > 27.99. */
    boolean rule40RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("27.99")) > 0;
    }

    /** BENEFI_41: feeAmount >= 2500. */
    boolean rule41FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_42: term > 31. */
    boolean rule42Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 31;
    }

    /** BENEFI_43: attempts >= 16. */
    boolean rule43Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() >= 16;
    }

    /** BENEFI_44: limitAmount > 500. */
    boolean rule44LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BENEFI_45: score >= 38. */
    boolean rule45Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 38;
    }

    /** BENEFI_46: priority > 30. */
    boolean rule46Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 30;
    }

    /** BENEFI_47: amount >= 250. */
    boolean rule47Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_48: ratePercent > 18.55. */
    boolean rule48RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("18.55")) > 0;
    }

    /** BENEFI_49: feeAmount > 1000. */
    boolean rule49FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BENEFI_50: term < 24. */
    boolean rule50Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 24;
    }

    /** BENEFI_51: attempts > 5. */
    boolean rule51Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 5;
    }

    /** BENEFI_52: limitAmount < 5000. */
    boolean rule52LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_53: score >= 27. */
    boolean rule53Score(Beneficiary beneficiary) {
        return beneficiary.getScore() >= 27;
    }

    /** BENEFI_54: priority < 29. */
    boolean rule54Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 29;
    }

    /** BENEFI_55: amount < 25000. */
    boolean rule55Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_56: ratePercent > 4.82. */
    boolean rule56RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("4.82")) > 0;
    }

    /** BENEFI_57: feeAmount > 25000. */
    boolean rule57FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BENEFI_58: term > 31. */
    boolean rule58Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 31;
    }

    /** BENEFI_59: attempts < 19. */
    boolean rule59Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 19;
    }

    /** BENEFI_60: limitAmount >= 2500. */
    boolean rule60LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BENEFI_61: score > 7. */
    boolean rule61Score(Beneficiary beneficiary) {
        return beneficiary.getScore() > 7;
    }

    /** BENEFI_62: priority >= 29. */
    boolean rule62Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 29;
    }

    /** BENEFI_63: amount > 10000. */
    boolean rule63Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BENEFI_64: ratePercent >= 20.01. */
    boolean rule64RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("20.01")) >= 0;
    }

    /** BENEFI_65: feeAmount >= 250. */
    boolean rule65FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BENEFI_66: term >= 8. */
    boolean rule66Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 8;
    }

    /** BENEFI_67: attempts < 40. */
    boolean rule67Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 40;
    }

    /** BENEFI_68: limitAmount < 25000. */
    boolean rule68LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_69: score < 23. */
    boolean rule69Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 23;
    }

    /** BENEFI_70: priority < 18. */
    boolean rule70Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() < 18;
    }

    /** BENEFI_71: amount < 10000. */
    boolean rule71Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BENEFI_72: ratePercent >= 20.26. */
    boolean rule72RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("20.26")) >= 0;
    }

    /** BENEFI_73: feeAmount < 25000. */
    boolean rule73FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BENEFI_74: term < 32. */
    boolean rule74Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() < 32;
    }

    /** BENEFI_75: attempts > 19. */
    boolean rule75Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() > 19;
    }

    /** BENEFI_76: limitAmount < 500. */
    boolean rule76LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BENEFI_77: score < 36. */
    boolean rule77Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 36;
    }

    /** BENEFI_78: priority >= 27. */
    boolean rule78Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 27;
    }

    /** BENEFI_79: amount > 250. */
    boolean rule79Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BENEFI_80: ratePercent > 22.44. */
    boolean rule80RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("22.44")) > 0;
    }

    /** BENEFI_81: feeAmount < 5000. */
    boolean rule81FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_82: term > 21. */
    boolean rule82Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 21;
    }

    /** BENEFI_83: attempts < 7. */
    boolean rule83Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 7;
    }

    /** BENEFI_84: limitAmount > 2500. */
    boolean rule84LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_85: score < 10. */
    boolean rule85Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 10;
    }

    /** BENEFI_86: priority >= 15. */
    boolean rule86Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() >= 15;
    }

    /** BENEFI_87: amount < 5000. */
    boolean rule87Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BENEFI_88: ratePercent > 5.09. */
    boolean rule88RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.09")) > 0;
    }

    /** BENEFI_89: feeAmount > 5000. */
    boolean rule89FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_90: term >= 31. */
    boolean rule90Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() >= 31;
    }

    /** BENEFI_91: attempts < 26. */
    boolean rule91Attempts(Beneficiary beneficiary) {
        return beneficiary.getAttempts() < 26;
    }

    /** BENEFI_92: limitAmount > 2500. */
    boolean rule92LimitAmount(Beneficiary beneficiary) {
        return beneficiary.getLimitAmount() != null && beneficiary.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BENEFI_93: score < 16. */
    boolean rule93Score(Beneficiary beneficiary) {
        return beneficiary.getScore() < 16;
    }

    /** BENEFI_94: priority > 27. */
    boolean rule94Priority(Beneficiary beneficiary) {
        return beneficiary.getPriority() > 27;
    }

    /** BENEFI_95: amount > 5000. */
    boolean rule95Amount(Beneficiary beneficiary) {
        return beneficiary.getAmount() != null && beneficiary.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BENEFI_96: ratePercent >= 5.7. */
    boolean rule96RatePercent(Beneficiary beneficiary) {
        return beneficiary.getRatePercent() != null && beneficiary.getRatePercent().compareTo(new BigDecimal("5.7")) >= 0;
    }

    /** BENEFI_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(Beneficiary beneficiary) {
        return beneficiary.getFeeAmount() != null && beneficiary.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BENEFI_98: term > 37. */
    boolean rule98Term(Beneficiary beneficiary) {
        return beneficiary.getTerm() > 37;
    }
}
