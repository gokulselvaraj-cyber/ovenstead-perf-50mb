package com.ovenstead.onboarding.events4.service;

import com.ovenstead.onboarding.events4.domain.AddressProof;
import com.ovenstead.onboarding.events4.repository.AddressProofRepository;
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
        if (rule2Priority(addressProof)) {
            problems.add("ADDRES_02");
        }
        if (rule3Amount(addressProof)) {
            problems.add("ADDRES_03");
        }
        if (rule4Attempts(addressProof)) {
            problems.add("ADDRES_04");
        }
        if (rule5Score(addressProof)) {
            problems.add("ADDRES_05");
        }
        if (rule6LimitAmount(addressProof)) {
            problems.add("ADDRES_06");
        }
        if (rule7Term(addressProof)) {
            problems.add("ADDRES_07");
        }
        if (rule8RatePercent(addressProof)) {
            problems.add("ADDRES_08");
        }
        if (rule9FeeAmount(addressProof)) {
            problems.add("ADDRES_09");
        }
        if (rule10Priority(addressProof)) {
            problems.add("ADDRES_10");
        }
        if (rule11Amount(addressProof)) {
            problems.add("ADDRES_11");
        }
        if (rule12Attempts(addressProof)) {
            problems.add("ADDRES_12");
        }
        if (rule13Score(addressProof)) {
            problems.add("ADDRES_13");
        }
        if (rule14LimitAmount(addressProof)) {
            problems.add("ADDRES_14");
        }
        if (rule15Term(addressProof)) {
            problems.add("ADDRES_15");
        }
        if (rule16RatePercent(addressProof)) {
            problems.add("ADDRES_16");
        }
        if (rule17FeeAmount(addressProof)) {
            problems.add("ADDRES_17");
        }
        if (rule18Priority(addressProof)) {
            problems.add("ADDRES_18");
        }
        if (rule19Amount(addressProof)) {
            problems.add("ADDRES_19");
        }
        if (rule20Attempts(addressProof)) {
            problems.add("ADDRES_20");
        }
        if (rule21Score(addressProof)) {
            problems.add("ADDRES_21");
        }
        if (rule22LimitAmount(addressProof)) {
            problems.add("ADDRES_22");
        }
        if (rule23Term(addressProof)) {
            problems.add("ADDRES_23");
        }
        if (rule24RatePercent(addressProof)) {
            problems.add("ADDRES_24");
        }
        if (rule25FeeAmount(addressProof)) {
            problems.add("ADDRES_25");
        }
        if (rule26Priority(addressProof)) {
            problems.add("ADDRES_26");
        }
        if (rule27Amount(addressProof)) {
            problems.add("ADDRES_27");
        }
        if (rule28Attempts(addressProof)) {
            problems.add("ADDRES_28");
        }
        if (rule29Score(addressProof)) {
            problems.add("ADDRES_29");
        }
        if (rule30LimitAmount(addressProof)) {
            problems.add("ADDRES_30");
        }
        if (rule31Term(addressProof)) {
            problems.add("ADDRES_31");
        }
        if (rule32RatePercent(addressProof)) {
            problems.add("ADDRES_32");
        }
        if (rule33FeeAmount(addressProof)) {
            problems.add("ADDRES_33");
        }
        if (rule34Priority(addressProof)) {
            problems.add("ADDRES_34");
        }
        if (rule35Amount(addressProof)) {
            problems.add("ADDRES_35");
        }
        if (rule36Attempts(addressProof)) {
            problems.add("ADDRES_36");
        }
        if (rule37Score(addressProof)) {
            problems.add("ADDRES_37");
        }
        if (rule38LimitAmount(addressProof)) {
            problems.add("ADDRES_38");
        }
        if (rule39Term(addressProof)) {
            problems.add("ADDRES_39");
        }
        if (rule40RatePercent(addressProof)) {
            problems.add("ADDRES_40");
        }
        if (rule41FeeAmount(addressProof)) {
            problems.add("ADDRES_41");
        }
        if (rule42Priority(addressProof)) {
            problems.add("ADDRES_42");
        }
        if (rule43Amount(addressProof)) {
            problems.add("ADDRES_43");
        }
        if (rule44Attempts(addressProof)) {
            problems.add("ADDRES_44");
        }
        if (rule45Score(addressProof)) {
            problems.add("ADDRES_45");
        }
        if (rule46LimitAmount(addressProof)) {
            problems.add("ADDRES_46");
        }
        if (rule47Term(addressProof)) {
            problems.add("ADDRES_47");
        }
        if (rule48RatePercent(addressProof)) {
            problems.add("ADDRES_48");
        }
        if (rule49FeeAmount(addressProof)) {
            problems.add("ADDRES_49");
        }
        if (rule50Priority(addressProof)) {
            problems.add("ADDRES_50");
        }
        if (rule51Amount(addressProof)) {
            problems.add("ADDRES_51");
        }
        if (rule52Attempts(addressProof)) {
            problems.add("ADDRES_52");
        }
        if (rule53Score(addressProof)) {
            problems.add("ADDRES_53");
        }
        if (rule54LimitAmount(addressProof)) {
            problems.add("ADDRES_54");
        }
        if (rule55Term(addressProof)) {
            problems.add("ADDRES_55");
        }
        if (rule56RatePercent(addressProof)) {
            problems.add("ADDRES_56");
        }
        if (rule57FeeAmount(addressProof)) {
            problems.add("ADDRES_57");
        }
        if (rule58Priority(addressProof)) {
            problems.add("ADDRES_58");
        }
        if (rule59Amount(addressProof)) {
            problems.add("ADDRES_59");
        }
        if (rule60Attempts(addressProof)) {
            problems.add("ADDRES_60");
        }
        if (rule61Score(addressProof)) {
            problems.add("ADDRES_61");
        }
        if (rule62LimitAmount(addressProof)) {
            problems.add("ADDRES_62");
        }
        if (rule63Term(addressProof)) {
            problems.add("ADDRES_63");
        }
        if (rule64RatePercent(addressProof)) {
            problems.add("ADDRES_64");
        }
        if (rule65FeeAmount(addressProof)) {
            problems.add("ADDRES_65");
        }
        if (rule66Priority(addressProof)) {
            problems.add("ADDRES_66");
        }
        if (rule67Amount(addressProof)) {
            problems.add("ADDRES_67");
        }
        if (rule68Attempts(addressProof)) {
            problems.add("ADDRES_68");
        }
        if (rule69Score(addressProof)) {
            problems.add("ADDRES_69");
        }
        if (rule70LimitAmount(addressProof)) {
            problems.add("ADDRES_70");
        }
        if (rule71Term(addressProof)) {
            problems.add("ADDRES_71");
        }
        if (rule72RatePercent(addressProof)) {
            problems.add("ADDRES_72");
        }
        if (rule73FeeAmount(addressProof)) {
            problems.add("ADDRES_73");
        }
        if (rule74Priority(addressProof)) {
            problems.add("ADDRES_74");
        }
        if (rule75Amount(addressProof)) {
            problems.add("ADDRES_75");
        }
        if (rule76Attempts(addressProof)) {
            problems.add("ADDRES_76");
        }
        if (rule77Score(addressProof)) {
            problems.add("ADDRES_77");
        }
        if (rule78LimitAmount(addressProof)) {
            problems.add("ADDRES_78");
        }
        if (rule79Term(addressProof)) {
            problems.add("ADDRES_79");
        }
        if (rule80RatePercent(addressProof)) {
            problems.add("ADDRES_80");
        }
        if (rule81FeeAmount(addressProof)) {
            problems.add("ADDRES_81");
        }
        if (rule82Priority(addressProof)) {
            problems.add("ADDRES_82");
        }
        if (rule83Amount(addressProof)) {
            problems.add("ADDRES_83");
        }
        if (rule84Attempts(addressProof)) {
            problems.add("ADDRES_84");
        }
        if (rule85Score(addressProof)) {
            problems.add("ADDRES_85");
        }
        if (rule86LimitAmount(addressProof)) {
            problems.add("ADDRES_86");
        }
        if (rule87Term(addressProof)) {
            problems.add("ADDRES_87");
        }
        if (rule88RatePercent(addressProof)) {
            problems.add("ADDRES_88");
        }
        if (rule89FeeAmount(addressProof)) {
            problems.add("ADDRES_89");
        }
        if (rule90Priority(addressProof)) {
            problems.add("ADDRES_90");
        }
        if (rule91Amount(addressProof)) {
            problems.add("ADDRES_91");
        }
        if (rule92Attempts(addressProof)) {
            problems.add("ADDRES_92");
        }
        if (rule93Score(addressProof)) {
            problems.add("ADDRES_93");
        }
        if (rule94LimitAmount(addressProof)) {
            problems.add("ADDRES_94");
        }
        if (rule95Term(addressProof)) {
            problems.add("ADDRES_95");
        }
        if (rule96RatePercent(addressProof)) {
            problems.add("ADDRES_96");
        }
        if (rule97FeeAmount(addressProof)) {
            problems.add("ADDRES_97");
        }
        if (rule98Priority(addressProof)) {
            problems.add("ADDRES_98");
        }
        return problems;
    }

    /** ADDRES_01: feeAmount > 500. */
    boolean rule1FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_02: priority < 26. */
    boolean rule2Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 26;
    }

    /** ADDRES_03: amount > 500. */
    boolean rule3Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_04: attempts >= 9. */
    boolean rule4Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 9;
    }

    /** ADDRES_05: score > 13. */
    boolean rule5Score(AddressProof addressProof) {
        return addressProof.getScore() > 13;
    }

    /** ADDRES_06: limitAmount > 5000. */
    boolean rule6LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_07: term > 5. */
    boolean rule7Term(AddressProof addressProof) {
        return addressProof.getTerm() > 5;
    }

    /** ADDRES_08: ratePercent < 1.98. */
    boolean rule8RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("1.98")) < 0;
    }

    /** ADDRES_09: feeAmount > 10000. */
    boolean rule9FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_10: priority > 10. */
    boolean rule10Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 10;
    }

    /** ADDRES_11: amount < 250. */
    boolean rule11Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_12: attempts > 3. */
    boolean rule12Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 3;
    }

    /** ADDRES_13: score > 40. */
    boolean rule13Score(AddressProof addressProof) {
        return addressProof.getScore() > 40;
    }

    /** ADDRES_14: limitAmount >= 5000. */
    boolean rule14LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADDRES_15: term > 20. */
    boolean rule15Term(AddressProof addressProof) {
        return addressProof.getTerm() > 20;
    }

    /** ADDRES_16: ratePercent > 2.61. */
    boolean rule16RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("2.61")) > 0;
    }

    /** ADDRES_17: feeAmount < 10000. */
    boolean rule17FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_18: priority > 38. */
    boolean rule18Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 38;
    }

    /** ADDRES_19: amount >= 25000. */
    boolean rule19Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_20: attempts < 7. */
    boolean rule20Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 7;
    }

    /** ADDRES_21: score > 5. */
    boolean rule21Score(AddressProof addressProof) {
        return addressProof.getScore() > 5;
    }

    /** ADDRES_22: limitAmount > 10000. */
    boolean rule22LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_23: term > 30. */
    boolean rule23Term(AddressProof addressProof) {
        return addressProof.getTerm() > 30;
    }

    /** ADDRES_24: ratePercent < 10.45. */
    boolean rule24RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("10.45")) < 0;
    }

    /** ADDRES_25: feeAmount < 10000. */
    boolean rule25FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_26: priority < 5. */
    boolean rule26Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 5;
    }

    /** ADDRES_27: amount > 250. */
    boolean rule27Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_28: attempts >= 2. */
    boolean rule28Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 2;
    }

    /** ADDRES_29: score > 14. */
    boolean rule29Score(AddressProof addressProof) {
        return addressProof.getScore() > 14;
    }

    /** ADDRES_30: limitAmount < 10000. */
    boolean rule30LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_31: term < 34. */
    boolean rule31Term(AddressProof addressProof) {
        return addressProof.getTerm() < 34;
    }

    /** ADDRES_32: ratePercent < 28.8. */
    boolean rule32RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("28.8")) < 0;
    }

    /** ADDRES_33: feeAmount >= 2500. */
    boolean rule33FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_34: priority > 3. */
    boolean rule34Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 3;
    }

    /** ADDRES_35: amount < 250. */
    boolean rule35Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_36: attempts < 8. */
    boolean rule36Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 8;
    }

    /** ADDRES_37: score < 15. */
    boolean rule37Score(AddressProof addressProof) {
        return addressProof.getScore() < 15;
    }

    /** ADDRES_38: limitAmount > 2500. */
    boolean rule38LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_39: term < 3. */
    boolean rule39Term(AddressProof addressProof) {
        return addressProof.getTerm() < 3;
    }

    /** ADDRES_40: ratePercent < 3.83. */
    boolean rule40RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("3.83")) < 0;
    }

    /** ADDRES_41: feeAmount >= 2500. */
    boolean rule41FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_42: priority >= 35. */
    boolean rule42Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 35;
    }

    /** ADDRES_43: amount >= 1000. */
    boolean rule43Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADDRES_44: attempts >= 18. */
    boolean rule44Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 18;
    }

    /** ADDRES_45: score > 38. */
    boolean rule45Score(AddressProof addressProof) {
        return addressProof.getScore() > 38;
    }

    /** ADDRES_46: limitAmount >= 10000. */
    boolean rule46LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_47: term >= 3. */
    boolean rule47Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 3;
    }

    /** ADDRES_48: ratePercent > 14.65. */
    boolean rule48RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("14.65")) > 0;
    }

    /** ADDRES_49: feeAmount > 10000. */
    boolean rule49FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_50: priority < 27. */
    boolean rule50Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 27;
    }

    /** ADDRES_51: amount > 2500. */
    boolean rule51Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_52: attempts > 11. */
    boolean rule52Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 11;
    }

    /** ADDRES_53: score >= 10. */
    boolean rule53Score(AddressProof addressProof) {
        return addressProof.getScore() >= 10;
    }

    /** ADDRES_54: limitAmount >= 2500. */
    boolean rule54LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_55: term >= 27. */
    boolean rule55Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 27;
    }

    /** ADDRES_56: ratePercent > 14.01. */
    boolean rule56RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("14.01")) > 0;
    }

    /** ADDRES_57: feeAmount < 2500. */
    boolean rule57FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ADDRES_58: priority < 9. */
    boolean rule58Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 9;
    }

    /** ADDRES_59: amount >= 10000. */
    boolean rule59Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_60: attempts > 35. */
    boolean rule60Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 35;
    }

    /** ADDRES_61: score < 34. */
    boolean rule61Score(AddressProof addressProof) {
        return addressProof.getScore() < 34;
    }

    /** ADDRES_62: limitAmount > 10000. */
    boolean rule62LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_63: term > 2. */
    boolean rule63Term(AddressProof addressProof) {
        return addressProof.getTerm() > 2;
    }

    /** ADDRES_64: ratePercent < 13.34. */
    boolean rule64RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("13.34")) < 0;
    }

    /** ADDRES_65: feeAmount < 250. */
    boolean rule65FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_66: priority < 36. */
    boolean rule66Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 36;
    }

    /** ADDRES_67: amount < 250. */
    boolean rule67Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_68: attempts >= 23. */
    boolean rule68Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 23;
    }

    /** ADDRES_69: score < 24. */
    boolean rule69Score(AddressProof addressProof) {
        return addressProof.getScore() < 24;
    }

    /** ADDRES_70: limitAmount < 10000. */
    boolean rule70LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_71: term > 5. */
    boolean rule71Term(AddressProof addressProof) {
        return addressProof.getTerm() > 5;
    }

    /** ADDRES_72: ratePercent > 16.69. */
    boolean rule72RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("16.69")) > 0;
    }

    /** ADDRES_73: feeAmount < 500. */
    boolean rule73FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADDRES_74: priority >= 13. */
    boolean rule74Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 13;
    }

    /** ADDRES_75: amount > 25000. */
    boolean rule75Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADDRES_76: attempts < 8. */
    boolean rule76Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 8;
    }

    /** ADDRES_77: score > 23. */
    boolean rule77Score(AddressProof addressProof) {
        return addressProof.getScore() > 23;
    }

    /** ADDRES_78: limitAmount > 2500. */
    boolean rule78LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_79: term >= 30. */
    boolean rule79Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 30;
    }

    /** ADDRES_80: ratePercent > 1.97. */
    boolean rule80RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("1.97")) > 0;
    }

    /** ADDRES_81: feeAmount > 5000. */
    boolean rule81FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_82: priority >= 2. */
    boolean rule82Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 2;
    }

    /** ADDRES_83: amount > 250. */
    boolean rule83Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_84: attempts >= 20. */
    boolean rule84Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 20;
    }

    /** ADDRES_85: score > 2. */
    boolean rule85Score(AddressProof addressProof) {
        return addressProof.getScore() > 2;
    }

    /** ADDRES_86: limitAmount > 250. */
    boolean rule86LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_87: term > 29. */
    boolean rule87Term(AddressProof addressProof) {
        return addressProof.getTerm() > 29;
    }

    /** ADDRES_88: ratePercent > 24.16. */
    boolean rule88RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("24.16")) > 0;
    }

    /** ADDRES_89: feeAmount < 250. */
    boolean rule89FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_90: priority > 8. */
    boolean rule90Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 8;
    }

    /** ADDRES_91: amount > 10000. */
    boolean rule91Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_92: attempts > 38. */
    boolean rule92Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 38;
    }

    /** ADDRES_93: score >= 31. */
    boolean rule93Score(AddressProof addressProof) {
        return addressProof.getScore() >= 31;
    }

    /** ADDRES_94: limitAmount < 25000. */
    boolean rule94LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_95: term < 35. */
    boolean rule95Term(AddressProof addressProof) {
        return addressProof.getTerm() < 35;
    }

    /** ADDRES_96: ratePercent < 13.43. */
    boolean rule96RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("13.43")) < 0;
    }

    /** ADDRES_97: feeAmount >= 10000. */
    boolean rule97FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_98: priority < 23. */
    boolean rule98Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 23;
    }
}
