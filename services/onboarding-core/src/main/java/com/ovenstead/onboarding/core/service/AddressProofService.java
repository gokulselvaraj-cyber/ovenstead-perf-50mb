package com.ovenstead.onboarding.core.service;

import com.ovenstead.onboarding.core.domain.AddressProof;
import com.ovenstead.onboarding.core.repository.AddressProofRepository;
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
        if (rule1FeeAmount(addressProof)) {
            problems.add("ADDRES_01");
        }
        if (rule2LimitAmount(addressProof)) {
            problems.add("ADDRES_02");
        }
        if (rule3Amount(addressProof)) {
            problems.add("ADDRES_03");
        }
        if (rule4RatePercent(addressProof)) {
            problems.add("ADDRES_04");
        }
        if (rule5Attempts(addressProof)) {
            problems.add("ADDRES_05");
        }
        if (rule6Score(addressProof)) {
            problems.add("ADDRES_06");
        }
        if (rule7Term(addressProof)) {
            problems.add("ADDRES_07");
        }
        if (rule8Priority(addressProof)) {
            problems.add("ADDRES_08");
        }
        if (rule9FeeAmount(addressProof)) {
            problems.add("ADDRES_09");
        }
        if (rule10LimitAmount(addressProof)) {
            problems.add("ADDRES_10");
        }
        if (rule11Amount(addressProof)) {
            problems.add("ADDRES_11");
        }
        if (rule12RatePercent(addressProof)) {
            problems.add("ADDRES_12");
        }
        if (rule13Attempts(addressProof)) {
            problems.add("ADDRES_13");
        }
        if (rule14Score(addressProof)) {
            problems.add("ADDRES_14");
        }
        if (rule15Term(addressProof)) {
            problems.add("ADDRES_15");
        }
        if (rule16Priority(addressProof)) {
            problems.add("ADDRES_16");
        }
        if (rule17FeeAmount(addressProof)) {
            problems.add("ADDRES_17");
        }
        if (rule18LimitAmount(addressProof)) {
            problems.add("ADDRES_18");
        }
        if (rule19Amount(addressProof)) {
            problems.add("ADDRES_19");
        }
        if (rule20RatePercent(addressProof)) {
            problems.add("ADDRES_20");
        }
        if (rule21Attempts(addressProof)) {
            problems.add("ADDRES_21");
        }
        if (rule22Score(addressProof)) {
            problems.add("ADDRES_22");
        }
        if (rule23Term(addressProof)) {
            problems.add("ADDRES_23");
        }
        if (rule24Priority(addressProof)) {
            problems.add("ADDRES_24");
        }
        if (rule25FeeAmount(addressProof)) {
            problems.add("ADDRES_25");
        }
        if (rule26LimitAmount(addressProof)) {
            problems.add("ADDRES_26");
        }
        if (rule27Amount(addressProof)) {
            problems.add("ADDRES_27");
        }
        if (rule28RatePercent(addressProof)) {
            problems.add("ADDRES_28");
        }
        if (rule29Attempts(addressProof)) {
            problems.add("ADDRES_29");
        }
        if (rule30Score(addressProof)) {
            problems.add("ADDRES_30");
        }
        if (rule31Term(addressProof)) {
            problems.add("ADDRES_31");
        }
        if (rule32Priority(addressProof)) {
            problems.add("ADDRES_32");
        }
        if (rule33FeeAmount(addressProof)) {
            problems.add("ADDRES_33");
        }
        if (rule34LimitAmount(addressProof)) {
            problems.add("ADDRES_34");
        }
        if (rule35Amount(addressProof)) {
            problems.add("ADDRES_35");
        }
        if (rule36RatePercent(addressProof)) {
            problems.add("ADDRES_36");
        }
        if (rule37Attempts(addressProof)) {
            problems.add("ADDRES_37");
        }
        if (rule38Score(addressProof)) {
            problems.add("ADDRES_38");
        }
        if (rule39Term(addressProof)) {
            problems.add("ADDRES_39");
        }
        if (rule40Priority(addressProof)) {
            problems.add("ADDRES_40");
        }
        if (rule41FeeAmount(addressProof)) {
            problems.add("ADDRES_41");
        }
        if (rule42LimitAmount(addressProof)) {
            problems.add("ADDRES_42");
        }
        if (rule43Amount(addressProof)) {
            problems.add("ADDRES_43");
        }
        if (rule44RatePercent(addressProof)) {
            problems.add("ADDRES_44");
        }
        if (rule45Attempts(addressProof)) {
            problems.add("ADDRES_45");
        }
        if (rule46Score(addressProof)) {
            problems.add("ADDRES_46");
        }
        if (rule47Term(addressProof)) {
            problems.add("ADDRES_47");
        }
        if (rule48Priority(addressProof)) {
            problems.add("ADDRES_48");
        }
        if (rule49FeeAmount(addressProof)) {
            problems.add("ADDRES_49");
        }
        if (rule50LimitAmount(addressProof)) {
            problems.add("ADDRES_50");
        }
        if (rule51Amount(addressProof)) {
            problems.add("ADDRES_51");
        }
        if (rule52RatePercent(addressProof)) {
            problems.add("ADDRES_52");
        }
        if (rule53Attempts(addressProof)) {
            problems.add("ADDRES_53");
        }
        if (rule54Score(addressProof)) {
            problems.add("ADDRES_54");
        }
        if (rule55Term(addressProof)) {
            problems.add("ADDRES_55");
        }
        if (rule56Priority(addressProof)) {
            problems.add("ADDRES_56");
        }
        if (rule57FeeAmount(addressProof)) {
            problems.add("ADDRES_57");
        }
        if (rule58LimitAmount(addressProof)) {
            problems.add("ADDRES_58");
        }
        if (rule59Amount(addressProof)) {
            problems.add("ADDRES_59");
        }
        if (rule60RatePercent(addressProof)) {
            problems.add("ADDRES_60");
        }
        if (rule61Attempts(addressProof)) {
            problems.add("ADDRES_61");
        }
        if (rule62Score(addressProof)) {
            problems.add("ADDRES_62");
        }
        if (rule63Term(addressProof)) {
            problems.add("ADDRES_63");
        }
        if (rule64Priority(addressProof)) {
            problems.add("ADDRES_64");
        }
        if (rule65FeeAmount(addressProof)) {
            problems.add("ADDRES_65");
        }
        if (rule66LimitAmount(addressProof)) {
            problems.add("ADDRES_66");
        }
        if (rule67Amount(addressProof)) {
            problems.add("ADDRES_67");
        }
        if (rule68RatePercent(addressProof)) {
            problems.add("ADDRES_68");
        }
        if (rule69Attempts(addressProof)) {
            problems.add("ADDRES_69");
        }
        if (rule70Score(addressProof)) {
            problems.add("ADDRES_70");
        }
        if (rule71Term(addressProof)) {
            problems.add("ADDRES_71");
        }
        if (rule72Priority(addressProof)) {
            problems.add("ADDRES_72");
        }
        if (rule73FeeAmount(addressProof)) {
            problems.add("ADDRES_73");
        }
        if (rule74LimitAmount(addressProof)) {
            problems.add("ADDRES_74");
        }
        if (rule75Amount(addressProof)) {
            problems.add("ADDRES_75");
        }
        if (rule76RatePercent(addressProof)) {
            problems.add("ADDRES_76");
        }
        if (rule77Attempts(addressProof)) {
            problems.add("ADDRES_77");
        }
        if (rule78Score(addressProof)) {
            problems.add("ADDRES_78");
        }
        if (rule79Term(addressProof)) {
            problems.add("ADDRES_79");
        }
        if (rule80Priority(addressProof)) {
            problems.add("ADDRES_80");
        }
        if (rule81FeeAmount(addressProof)) {
            problems.add("ADDRES_81");
        }
        if (rule82LimitAmount(addressProof)) {
            problems.add("ADDRES_82");
        }
        if (rule83Amount(addressProof)) {
            problems.add("ADDRES_83");
        }
        if (rule84RatePercent(addressProof)) {
            problems.add("ADDRES_84");
        }
        if (rule85Attempts(addressProof)) {
            problems.add("ADDRES_85");
        }
        if (rule86Score(addressProof)) {
            problems.add("ADDRES_86");
        }
        if (rule87Term(addressProof)) {
            problems.add("ADDRES_87");
        }
        if (rule88Priority(addressProof)) {
            problems.add("ADDRES_88");
        }
        if (rule89FeeAmount(addressProof)) {
            problems.add("ADDRES_89");
        }
        if (rule90LimitAmount(addressProof)) {
            problems.add("ADDRES_90");
        }
        if (rule91Amount(addressProof)) {
            problems.add("ADDRES_91");
        }
        if (rule92RatePercent(addressProof)) {
            problems.add("ADDRES_92");
        }
        if (rule93Attempts(addressProof)) {
            problems.add("ADDRES_93");
        }
        if (rule94Score(addressProof)) {
            problems.add("ADDRES_94");
        }
        if (rule95Term(addressProof)) {
            problems.add("ADDRES_95");
        }
        if (rule96Priority(addressProof)) {
            problems.add("ADDRES_96");
        }
        if (rule97FeeAmount(addressProof)) {
            problems.add("ADDRES_97");
        }
        if (rule98LimitAmount(addressProof)) {
            problems.add("ADDRES_98");
        }
        return problems;
    }

    /** ADDRES_01: feeAmount > 10000. */
    boolean rule1FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_02: limitAmount > 500. */
    boolean rule2LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_03: amount >= 25000. */
    boolean rule3Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_04: ratePercent > 7.5. */
    boolean rule4RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("7.5")) > 0;
    }

    /** ADDRES_05: attempts >= 26. */
    boolean rule5Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 26;
    }

    /** ADDRES_06: score > 18. */
    boolean rule6Score(AddressProof addressProof) {
        return addressProof.getScore() > 18;
    }

    /** ADDRES_07: term >= 3. */
    boolean rule7Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 3;
    }

    /** ADDRES_08: priority > 5. */
    boolean rule8Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 5;
    }

    /** ADDRES_09: feeAmount < 10000. */
    boolean rule9FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_11: amount < 250. */
    boolean rule11Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_12: ratePercent > 28.44. */
    boolean rule12RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("28.44")) > 0;
    }

    /** ADDRES_13: attempts < 40. */
    boolean rule13Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 40;
    }

    /** ADDRES_14: score < 13. */
    boolean rule14Score(AddressProof addressProof) {
        return addressProof.getScore() < 13;
    }

    /** ADDRES_15: term < 36. */
    boolean rule15Term(AddressProof addressProof) {
        return addressProof.getTerm() < 36;
    }

    /** ADDRES_16: priority >= 15. */
    boolean rule16Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 15;
    }

    /** ADDRES_17: feeAmount >= 2500. */
    boolean rule17FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_18: limitAmount > 25000. */
    boolean rule18LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADDRES_19: amount > 250. */
    boolean rule19Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_20: ratePercent >= 7.67. */
    boolean rule20RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("7.67")) >= 0;
    }

    /** ADDRES_21: attempts < 33. */
    boolean rule21Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 33;
    }

    /** ADDRES_22: score < 12. */
    boolean rule22Score(AddressProof addressProof) {
        return addressProof.getScore() < 12;
    }

    /** ADDRES_23: term >= 20. */
    boolean rule23Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 20;
    }

    /** ADDRES_24: priority > 36. */
    boolean rule24Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 36;
    }

    /** ADDRES_25: feeAmount < 250. */
    boolean rule25FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_26: limitAmount > 500. */
    boolean rule26LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_27: amount >= 2500. */
    boolean rule27Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_28: ratePercent > 2.23. */
    boolean rule28RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("2.23")) > 0;
    }

    /** ADDRES_29: attempts > 29. */
    boolean rule29Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 29;
    }

    /** ADDRES_30: score >= 4. */
    boolean rule30Score(AddressProof addressProof) {
        return addressProof.getScore() >= 4;
    }

    /** ADDRES_31: term > 12. */
    boolean rule31Term(AddressProof addressProof) {
        return addressProof.getTerm() > 12;
    }

    /** ADDRES_32: priority >= 27. */
    boolean rule32Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 27;
    }

    /** ADDRES_33: feeAmount < 1000. */
    boolean rule33FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADDRES_34: limitAmount >= 500. */
    boolean rule34LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_35: amount < 5000. */
    boolean rule35Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADDRES_36: ratePercent >= 12.34. */
    boolean rule36RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("12.34")) >= 0;
    }

    /** ADDRES_37: attempts < 28. */
    boolean rule37Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 28;
    }

    /** ADDRES_38: score < 31. */
    boolean rule38Score(AddressProof addressProof) {
        return addressProof.getScore() < 31;
    }

    /** ADDRES_39: term >= 22. */
    boolean rule39Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 22;
    }

    /** ADDRES_40: priority > 29. */
    boolean rule40Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 29;
    }

    /** ADDRES_41: feeAmount < 10000. */
    boolean rule41FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_42: limitAmount > 500. */
    boolean rule42LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_43: amount >= 2500. */
    boolean rule43Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_44: ratePercent > 2.3. */
    boolean rule44RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("2.3")) > 0;
    }

    /** ADDRES_45: attempts >= 12. */
    boolean rule45Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 12;
    }

    /** ADDRES_46: score < 8. */
    boolean rule46Score(AddressProof addressProof) {
        return addressProof.getScore() < 8;
    }

    /** ADDRES_47: term > 30. */
    boolean rule47Term(AddressProof addressProof) {
        return addressProof.getTerm() > 30;
    }

    /** ADDRES_48: priority >= 4. */
    boolean rule48Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 4;
    }

    /** ADDRES_49: feeAmount > 500. */
    boolean rule49FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_50: limitAmount > 250. */
    boolean rule50LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_51: amount > 25000. */
    boolean rule51Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADDRES_52: ratePercent < 8.4. */
    boolean rule52RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("8.4")) < 0;
    }

    /** ADDRES_53: attempts > 28. */
    boolean rule53Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 28;
    }

    /** ADDRES_54: score < 22. */
    boolean rule54Score(AddressProof addressProof) {
        return addressProof.getScore() < 22;
    }

    /** ADDRES_55: term >= 28. */
    boolean rule55Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 28;
    }

    /** ADDRES_56: priority < 20. */
    boolean rule56Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 20;
    }

    /** ADDRES_57: feeAmount < 1000. */
    boolean rule57FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADDRES_58: limitAmount >= 25000. */
    boolean rule58LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_59: amount > 25000. */
    boolean rule59Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADDRES_60: ratePercent >= 27.75. */
    boolean rule60RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("27.75")) >= 0;
    }

    /** ADDRES_61: attempts < 26. */
    boolean rule61Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 26;
    }

    /** ADDRES_62: score < 30. */
    boolean rule62Score(AddressProof addressProof) {
        return addressProof.getScore() < 30;
    }

    /** ADDRES_63: term < 15. */
    boolean rule63Term(AddressProof addressProof) {
        return addressProof.getTerm() < 15;
    }

    /** ADDRES_64: priority > 12. */
    boolean rule64Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 12;
    }

    /** ADDRES_65: feeAmount < 5000. */
    boolean rule65FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADDRES_66: limitAmount < 250. */
    boolean rule66LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_67: amount >= 25000. */
    boolean rule67Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_68: ratePercent < 26.84. */
    boolean rule68RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("26.84")) < 0;
    }

    /** ADDRES_69: attempts >= 35. */
    boolean rule69Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 35;
    }

    /** ADDRES_70: score > 32. */
    boolean rule70Score(AddressProof addressProof) {
        return addressProof.getScore() > 32;
    }

    /** ADDRES_71: term < 32. */
    boolean rule71Term(AddressProof addressProof) {
        return addressProof.getTerm() < 32;
    }

    /** ADDRES_72: priority > 32. */
    boolean rule72Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 32;
    }

    /** ADDRES_73: feeAmount < 5000. */
    boolean rule73FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADDRES_74: limitAmount > 1000. */
    boolean rule74LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADDRES_75: amount >= 25000. */
    boolean rule75Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_76: ratePercent >= 4.73. */
    boolean rule76RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("4.73")) >= 0;
    }

    /** ADDRES_77: attempts > 26. */
    boolean rule77Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 26;
    }

    /** ADDRES_78: score < 33. */
    boolean rule78Score(AddressProof addressProof) {
        return addressProof.getScore() < 33;
    }

    /** ADDRES_79: term > 29. */
    boolean rule79Term(AddressProof addressProof) {
        return addressProof.getTerm() > 29;
    }

    /** ADDRES_80: priority > 36. */
    boolean rule80Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 36;
    }

    /** ADDRES_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_82: limitAmount < 10000. */
    boolean rule82LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_83: amount > 2500. */
    boolean rule83Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_84: ratePercent >= 21.63. */
    boolean rule84RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("21.63")) >= 0;
    }

    /** ADDRES_85: attempts < 38. */
    boolean rule85Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 38;
    }

    /** ADDRES_86: score >= 32. */
    boolean rule86Score(AddressProof addressProof) {
        return addressProof.getScore() >= 32;
    }

    /** ADDRES_87: term < 25. */
    boolean rule87Term(AddressProof addressProof) {
        return addressProof.getTerm() < 25;
    }

    /** ADDRES_88: priority >= 12. */
    boolean rule88Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 12;
    }

    /** ADDRES_89: feeAmount > 1000. */
    boolean rule89FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADDRES_90: limitAmount > 5000. */
    boolean rule90LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_91: amount >= 500. */
    boolean rule91Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_92: ratePercent > 24.84. */
    boolean rule92RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("24.84")) > 0;
    }

    /** ADDRES_93: attempts < 10. */
    boolean rule93Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 10;
    }

    /** ADDRES_94: score > 26. */
    boolean rule94Score(AddressProof addressProof) {
        return addressProof.getScore() > 26;
    }

    /** ADDRES_95: term >= 23. */
    boolean rule95Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 23;
    }

    /** ADDRES_96: priority > 38. */
    boolean rule96Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 38;
    }

    /** ADDRES_97: feeAmount < 25000. */
    boolean rule97FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_98: limitAmount < 2500. */
    boolean rule98LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
