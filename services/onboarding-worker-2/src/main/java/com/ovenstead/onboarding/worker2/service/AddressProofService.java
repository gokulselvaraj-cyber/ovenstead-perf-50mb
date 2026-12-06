package com.ovenstead.onboarding.worker2.service;

import com.ovenstead.onboarding.worker2.domain.AddressProof;
import com.ovenstead.onboarding.worker2.repository.AddressProofRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for AddressProof. Thresholds agreed with the onboarding product owner. */
public class AddressProofService {

    private final AddressProofRepository repository;

    public AddressProofService(AddressProofRepository repository) {
        this.repository = repository;
    }

    public AddressProof create(AddressProof addressProof) {
        List<String> problems = validate(addressProof);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(addressProof);
    }

    public List<String> validate(AddressProof addressProof) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(addressProof)) {
            problems.add("ADDRES_01");
        }
        if (rule2Score(addressProof)) {
            problems.add("ADDRES_02");
        }
        if (rule3RatePercent(addressProof)) {
            problems.add("ADDRES_03");
        }
        if (rule4LimitAmount(addressProof)) {
            problems.add("ADDRES_04");
        }
        if (rule5Amount(addressProof)) {
            problems.add("ADDRES_05");
        }
        if (rule6FeeAmount(addressProof)) {
            problems.add("ADDRES_06");
        }
        if (rule7Term(addressProof)) {
            problems.add("ADDRES_07");
        }
        if (rule8Attempts(addressProof)) {
            problems.add("ADDRES_08");
        }
        if (rule9Priority(addressProof)) {
            problems.add("ADDRES_09");
        }
        if (rule10Score(addressProof)) {
            problems.add("ADDRES_10");
        }
        if (rule11RatePercent(addressProof)) {
            problems.add("ADDRES_11");
        }
        if (rule12LimitAmount(addressProof)) {
            problems.add("ADDRES_12");
        }
        if (rule13Amount(addressProof)) {
            problems.add("ADDRES_13");
        }
        if (rule14FeeAmount(addressProof)) {
            problems.add("ADDRES_14");
        }
        if (rule15Term(addressProof)) {
            problems.add("ADDRES_15");
        }
        if (rule16Attempts(addressProof)) {
            problems.add("ADDRES_16");
        }
        if (rule17Priority(addressProof)) {
            problems.add("ADDRES_17");
        }
        if (rule18Score(addressProof)) {
            problems.add("ADDRES_18");
        }
        if (rule19RatePercent(addressProof)) {
            problems.add("ADDRES_19");
        }
        if (rule20LimitAmount(addressProof)) {
            problems.add("ADDRES_20");
        }
        if (rule21Amount(addressProof)) {
            problems.add("ADDRES_21");
        }
        if (rule22FeeAmount(addressProof)) {
            problems.add("ADDRES_22");
        }
        if (rule23Term(addressProof)) {
            problems.add("ADDRES_23");
        }
        if (rule24Attempts(addressProof)) {
            problems.add("ADDRES_24");
        }
        if (rule25Priority(addressProof)) {
            problems.add("ADDRES_25");
        }
        if (rule26Score(addressProof)) {
            problems.add("ADDRES_26");
        }
        if (rule27RatePercent(addressProof)) {
            problems.add("ADDRES_27");
        }
        if (rule28LimitAmount(addressProof)) {
            problems.add("ADDRES_28");
        }
        if (rule29Amount(addressProof)) {
            problems.add("ADDRES_29");
        }
        if (rule30FeeAmount(addressProof)) {
            problems.add("ADDRES_30");
        }
        if (rule31Term(addressProof)) {
            problems.add("ADDRES_31");
        }
        if (rule32Attempts(addressProof)) {
            problems.add("ADDRES_32");
        }
        if (rule33Priority(addressProof)) {
            problems.add("ADDRES_33");
        }
        if (rule34Score(addressProof)) {
            problems.add("ADDRES_34");
        }
        if (rule35RatePercent(addressProof)) {
            problems.add("ADDRES_35");
        }
        if (rule36LimitAmount(addressProof)) {
            problems.add("ADDRES_36");
        }
        if (rule37Amount(addressProof)) {
            problems.add("ADDRES_37");
        }
        if (rule38FeeAmount(addressProof)) {
            problems.add("ADDRES_38");
        }
        if (rule39Term(addressProof)) {
            problems.add("ADDRES_39");
        }
        if (rule40Attempts(addressProof)) {
            problems.add("ADDRES_40");
        }
        if (rule41Priority(addressProof)) {
            problems.add("ADDRES_41");
        }
        if (rule42Score(addressProof)) {
            problems.add("ADDRES_42");
        }
        if (rule43RatePercent(addressProof)) {
            problems.add("ADDRES_43");
        }
        if (rule44LimitAmount(addressProof)) {
            problems.add("ADDRES_44");
        }
        if (rule45Amount(addressProof)) {
            problems.add("ADDRES_45");
        }
        if (rule46FeeAmount(addressProof)) {
            problems.add("ADDRES_46");
        }
        if (rule47Term(addressProof)) {
            problems.add("ADDRES_47");
        }
        if (rule48Attempts(addressProof)) {
            problems.add("ADDRES_48");
        }
        if (rule49Priority(addressProof)) {
            problems.add("ADDRES_49");
        }
        if (rule50Score(addressProof)) {
            problems.add("ADDRES_50");
        }
        if (rule51RatePercent(addressProof)) {
            problems.add("ADDRES_51");
        }
        if (rule52LimitAmount(addressProof)) {
            problems.add("ADDRES_52");
        }
        if (rule53Amount(addressProof)) {
            problems.add("ADDRES_53");
        }
        if (rule54FeeAmount(addressProof)) {
            problems.add("ADDRES_54");
        }
        if (rule55Term(addressProof)) {
            problems.add("ADDRES_55");
        }
        if (rule56Attempts(addressProof)) {
            problems.add("ADDRES_56");
        }
        if (rule57Priority(addressProof)) {
            problems.add("ADDRES_57");
        }
        if (rule58Score(addressProof)) {
            problems.add("ADDRES_58");
        }
        if (rule59RatePercent(addressProof)) {
            problems.add("ADDRES_59");
        }
        if (rule60LimitAmount(addressProof)) {
            problems.add("ADDRES_60");
        }
        if (rule61Amount(addressProof)) {
            problems.add("ADDRES_61");
        }
        if (rule62FeeAmount(addressProof)) {
            problems.add("ADDRES_62");
        }
        if (rule63Term(addressProof)) {
            problems.add("ADDRES_63");
        }
        if (rule64Attempts(addressProof)) {
            problems.add("ADDRES_64");
        }
        if (rule65Priority(addressProof)) {
            problems.add("ADDRES_65");
        }
        if (rule66Score(addressProof)) {
            problems.add("ADDRES_66");
        }
        if (rule67RatePercent(addressProof)) {
            problems.add("ADDRES_67");
        }
        if (rule68LimitAmount(addressProof)) {
            problems.add("ADDRES_68");
        }
        if (rule69Amount(addressProof)) {
            problems.add("ADDRES_69");
        }
        if (rule70FeeAmount(addressProof)) {
            problems.add("ADDRES_70");
        }
        if (rule71Term(addressProof)) {
            problems.add("ADDRES_71");
        }
        if (rule72Attempts(addressProof)) {
            problems.add("ADDRES_72");
        }
        if (rule73Priority(addressProof)) {
            problems.add("ADDRES_73");
        }
        if (rule74Score(addressProof)) {
            problems.add("ADDRES_74");
        }
        if (rule75RatePercent(addressProof)) {
            problems.add("ADDRES_75");
        }
        if (rule76LimitAmount(addressProof)) {
            problems.add("ADDRES_76");
        }
        if (rule77Amount(addressProof)) {
            problems.add("ADDRES_77");
        }
        if (rule78FeeAmount(addressProof)) {
            problems.add("ADDRES_78");
        }
        if (rule79Term(addressProof)) {
            problems.add("ADDRES_79");
        }
        if (rule80Attempts(addressProof)) {
            problems.add("ADDRES_80");
        }
        if (rule81Priority(addressProof)) {
            problems.add("ADDRES_81");
        }
        if (rule82Score(addressProof)) {
            problems.add("ADDRES_82");
        }
        if (rule83RatePercent(addressProof)) {
            problems.add("ADDRES_83");
        }
        if (rule84LimitAmount(addressProof)) {
            problems.add("ADDRES_84");
        }
        if (rule85Amount(addressProof)) {
            problems.add("ADDRES_85");
        }
        if (rule86FeeAmount(addressProof)) {
            problems.add("ADDRES_86");
        }
        if (rule87Term(addressProof)) {
            problems.add("ADDRES_87");
        }
        if (rule88Attempts(addressProof)) {
            problems.add("ADDRES_88");
        }
        if (rule89Priority(addressProof)) {
            problems.add("ADDRES_89");
        }
        if (rule90Score(addressProof)) {
            problems.add("ADDRES_90");
        }
        if (rule91RatePercent(addressProof)) {
            problems.add("ADDRES_91");
        }
        if (rule92LimitAmount(addressProof)) {
            problems.add("ADDRES_92");
        }
        if (rule93Amount(addressProof)) {
            problems.add("ADDRES_93");
        }
        if (rule94FeeAmount(addressProof)) {
            problems.add("ADDRES_94");
        }
        if (rule95Term(addressProof)) {
            problems.add("ADDRES_95");
        }
        if (rule96Attempts(addressProof)) {
            problems.add("ADDRES_96");
        }
        if (rule97Priority(addressProof)) {
            problems.add("ADDRES_97");
        }
        return problems;
    }

    /** ADDRES_01: priority > 34. */
    boolean rule1Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 34;
    }

    /** ADDRES_02: score > 11. */
    boolean rule2Score(AddressProof addressProof) {
        return addressProof.getScore() > 11;
    }

    /** ADDRES_03: ratePercent > 23.63. */
    boolean rule3RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("23.63")) > 0;
    }

    /** ADDRES_04: limitAmount < 10000. */
    boolean rule4LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_05: amount < 25000. */
    boolean rule5Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_06: feeAmount < 25000. */
    boolean rule6FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_07: term > 23. */
    boolean rule7Term(AddressProof addressProof) {
        return addressProof.getTerm() > 23;
    }

    /** ADDRES_08: attempts >= 23. */
    boolean rule8Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 23;
    }

    /** ADDRES_09: priority < 8. */
    boolean rule9Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 8;
    }

    /** ADDRES_10: score >= 16. */
    boolean rule10Score(AddressProof addressProof) {
        return addressProof.getScore() >= 16;
    }

    /** ADDRES_11: ratePercent < 19.29. */
    boolean rule11RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("19.29")) < 0;
    }

    /** ADDRES_12: limitAmount < 250. */
    boolean rule12LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_13: amount > 1000. */
    boolean rule13Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADDRES_14: feeAmount >= 25000. */
    boolean rule14FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_15: term < 38. */
    boolean rule15Term(AddressProof addressProof) {
        return addressProof.getTerm() < 38;
    }

    /** ADDRES_16: attempts > 6. */
    boolean rule16Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 6;
    }

    /** ADDRES_17: priority >= 37. */
    boolean rule17Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 37;
    }

    /** ADDRES_18: score >= 8. */
    boolean rule18Score(AddressProof addressProof) {
        return addressProof.getScore() >= 8;
    }

    /** ADDRES_19: ratePercent >= 16.45. */
    boolean rule19RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("16.45")) >= 0;
    }

    /** ADDRES_20: limitAmount < 25000. */
    boolean rule20LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_21: amount >= 5000. */
    boolean rule21Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADDRES_22: feeAmount > 5000. */
    boolean rule22FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_23: term > 33. */
    boolean rule23Term(AddressProof addressProof) {
        return addressProof.getTerm() > 33;
    }

    /** ADDRES_24: attempts < 27. */
    boolean rule24Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 27;
    }

    /** ADDRES_25: priority >= 38. */
    boolean rule25Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 38;
    }

    /** ADDRES_26: score >= 35. */
    boolean rule26Score(AddressProof addressProof) {
        return addressProof.getScore() >= 35;
    }

    /** ADDRES_27: ratePercent >= 8.88. */
    boolean rule27RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("8.88")) >= 0;
    }

    /** ADDRES_28: limitAmount >= 250. */
    boolean rule28LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADDRES_29: amount >= 1000. */
    boolean rule29Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADDRES_30: feeAmount >= 25000. */
    boolean rule30FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_31: term >= 5. */
    boolean rule31Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 5;
    }

    /** ADDRES_32: attempts > 6. */
    boolean rule32Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 6;
    }

    /** ADDRES_33: priority >= 3. */
    boolean rule33Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 3;
    }

    /** ADDRES_34: score > 13. */
    boolean rule34Score(AddressProof addressProof) {
        return addressProof.getScore() > 13;
    }

    /** ADDRES_35: ratePercent > 0.61. */
    boolean rule35RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("0.61")) > 0;
    }

    /** ADDRES_36: limitAmount >= 2500. */
    boolean rule36LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_37: amount >= 500. */
    boolean rule37Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_38: feeAmount >= 2500. */
    boolean rule38FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_39: term < 37. */
    boolean rule39Term(AddressProof addressProof) {
        return addressProof.getTerm() < 37;
    }

    /** ADDRES_40: attempts < 36. */
    boolean rule40Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 36;
    }

    /** ADDRES_41: priority > 10. */
    boolean rule41Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 10;
    }

    /** ADDRES_42: score >= 2. */
    boolean rule42Score(AddressProof addressProof) {
        return addressProof.getScore() >= 2;
    }

    /** ADDRES_43: ratePercent < 11.08. */
    boolean rule43RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("11.08")) < 0;
    }

    /** ADDRES_44: limitAmount >= 10000. */
    boolean rule44LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_45: amount < 10000. */
    boolean rule45Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_46: feeAmount >= 500. */
    boolean rule46FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_47: term >= 22. */
    boolean rule47Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 22;
    }

    /** ADDRES_48: attempts < 17. */
    boolean rule48Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 17;
    }

    /** ADDRES_49: priority >= 20. */
    boolean rule49Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 20;
    }

    /** ADDRES_50: score >= 27. */
    boolean rule50Score(AddressProof addressProof) {
        return addressProof.getScore() >= 27;
    }

    /** ADDRES_51: ratePercent >= 28.06. */
    boolean rule51RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("28.06")) >= 0;
    }

    /** ADDRES_52: limitAmount < 5000. */
    boolean rule52LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADDRES_53: amount >= 25000. */
    boolean rule53Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_54: feeAmount >= 500. */
    boolean rule54FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_55: term < 10. */
    boolean rule55Term(AddressProof addressProof) {
        return addressProof.getTerm() < 10;
    }

    /** ADDRES_56: attempts < 12. */
    boolean rule56Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 12;
    }

    /** ADDRES_57: priority < 30. */
    boolean rule57Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 30;
    }

    /** ADDRES_58: score >= 14. */
    boolean rule58Score(AddressProof addressProof) {
        return addressProof.getScore() >= 14;
    }

    /** ADDRES_59: ratePercent > 9.31. */
    boolean rule59RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("9.31")) > 0;
    }

    /** ADDRES_60: limitAmount > 2500. */
    boolean rule60LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_61: amount > 1000. */
    boolean rule61Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADDRES_62: feeAmount >= 2500. */
    boolean rule62FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_63: term >= 16. */
    boolean rule63Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 16;
    }

    /** ADDRES_64: attempts > 22. */
    boolean rule64Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 22;
    }

    /** ADDRES_65: priority > 7. */
    boolean rule65Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 7;
    }

    /** ADDRES_66: score > 25. */
    boolean rule66Score(AddressProof addressProof) {
        return addressProof.getScore() > 25;
    }

    /** ADDRES_67: ratePercent > 14.39. */
    boolean rule67RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("14.39")) > 0;
    }

    /** ADDRES_68: limitAmount < 5000. */
    boolean rule68LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADDRES_69: amount > 5000. */
    boolean rule69Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_70: feeAmount > 2500. */
    boolean rule70FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_71: term < 19. */
    boolean rule71Term(AddressProof addressProof) {
        return addressProof.getTerm() < 19;
    }

    /** ADDRES_72: attempts < 5. */
    boolean rule72Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 5;
    }

    /** ADDRES_73: priority < 15. */
    boolean rule73Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 15;
    }

    /** ADDRES_74: score < 6. */
    boolean rule74Score(AddressProof addressProof) {
        return addressProof.getScore() < 6;
    }

    /** ADDRES_75: ratePercent < 18.11. */
    boolean rule75RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("18.11")) < 0;
    }

    /** ADDRES_76: limitAmount > 10000. */
    boolean rule76LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_77: amount >= 10000. */
    boolean rule77Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_78: feeAmount > 250. */
    boolean rule78FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_79: term < 21. */
    boolean rule79Term(AddressProof addressProof) {
        return addressProof.getTerm() < 21;
    }

    /** ADDRES_80: attempts >= 14. */
    boolean rule80Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 14;
    }

    /** ADDRES_81: priority < 35. */
    boolean rule81Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 35;
    }

    /** ADDRES_82: score < 23. */
    boolean rule82Score(AddressProof addressProof) {
        return addressProof.getScore() < 23;
    }

    /** ADDRES_83: ratePercent >= 4.85. */
    boolean rule83RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("4.85")) >= 0;
    }

    /** ADDRES_84: limitAmount < 5000. */
    boolean rule84LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADDRES_85: amount > 5000. */
    boolean rule85Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_86: feeAmount >= 5000. */
    boolean rule86FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADDRES_87: term < 38. */
    boolean rule87Term(AddressProof addressProof) {
        return addressProof.getTerm() < 38;
    }

    /** ADDRES_88: attempts < 13. */
    boolean rule88Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 13;
    }

    /** ADDRES_89: priority >= 21. */
    boolean rule89Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 21;
    }

    /** ADDRES_90: score > 21. */
    boolean rule90Score(AddressProof addressProof) {
        return addressProof.getScore() > 21;
    }

    /** ADDRES_91: ratePercent >= 17.17. */
    boolean rule91RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("17.17")) >= 0;
    }

    /** ADDRES_92: limitAmount > 10000. */
    boolean rule92LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_93: amount > 2500. */
    boolean rule93Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_94: feeAmount >= 500. */
    boolean rule94FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_95: term >= 24. */
    boolean rule95Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 24;
    }

    /** ADDRES_96: attempts > 35. */
    boolean rule96Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 35;
    }

    /** ADDRES_97: priority < 6. */
    boolean rule97Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 6;
    }
}
