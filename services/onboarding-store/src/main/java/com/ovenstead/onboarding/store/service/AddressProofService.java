package com.ovenstead.onboarding.store.service;

import com.ovenstead.onboarding.store.domain.AddressProof;
import com.ovenstead.onboarding.store.repository.AddressProofRepository;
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
        if (rule3Term(addressProof)) {
            problems.add("ADDRES_03");
        }
        if (rule4Score(addressProof)) {
            problems.add("ADDRES_04");
        }
        if (rule5Priority(addressProof)) {
            problems.add("ADDRES_05");
        }
        if (rule6Attempts(addressProof)) {
            problems.add("ADDRES_06");
        }
        if (rule7RatePercent(addressProof)) {
            problems.add("ADDRES_07");
        }
        if (rule8Amount(addressProof)) {
            problems.add("ADDRES_08");
        }
        if (rule9FeeAmount(addressProof)) {
            problems.add("ADDRES_09");
        }
        if (rule10LimitAmount(addressProof)) {
            problems.add("ADDRES_10");
        }
        if (rule11Term(addressProof)) {
            problems.add("ADDRES_11");
        }
        if (rule12Score(addressProof)) {
            problems.add("ADDRES_12");
        }
        if (rule13Priority(addressProof)) {
            problems.add("ADDRES_13");
        }
        if (rule14Attempts(addressProof)) {
            problems.add("ADDRES_14");
        }
        if (rule15RatePercent(addressProof)) {
            problems.add("ADDRES_15");
        }
        if (rule16Amount(addressProof)) {
            problems.add("ADDRES_16");
        }
        if (rule17FeeAmount(addressProof)) {
            problems.add("ADDRES_17");
        }
        if (rule18LimitAmount(addressProof)) {
            problems.add("ADDRES_18");
        }
        if (rule19Term(addressProof)) {
            problems.add("ADDRES_19");
        }
        if (rule20Score(addressProof)) {
            problems.add("ADDRES_20");
        }
        if (rule21Priority(addressProof)) {
            problems.add("ADDRES_21");
        }
        if (rule22Attempts(addressProof)) {
            problems.add("ADDRES_22");
        }
        if (rule23RatePercent(addressProof)) {
            problems.add("ADDRES_23");
        }
        if (rule24Amount(addressProof)) {
            problems.add("ADDRES_24");
        }
        if (rule25FeeAmount(addressProof)) {
            problems.add("ADDRES_25");
        }
        if (rule26LimitAmount(addressProof)) {
            problems.add("ADDRES_26");
        }
        if (rule27Term(addressProof)) {
            problems.add("ADDRES_27");
        }
        if (rule28Score(addressProof)) {
            problems.add("ADDRES_28");
        }
        if (rule29Priority(addressProof)) {
            problems.add("ADDRES_29");
        }
        if (rule30Attempts(addressProof)) {
            problems.add("ADDRES_30");
        }
        if (rule31RatePercent(addressProof)) {
            problems.add("ADDRES_31");
        }
        if (rule32Amount(addressProof)) {
            problems.add("ADDRES_32");
        }
        if (rule33FeeAmount(addressProof)) {
            problems.add("ADDRES_33");
        }
        if (rule34LimitAmount(addressProof)) {
            problems.add("ADDRES_34");
        }
        if (rule35Term(addressProof)) {
            problems.add("ADDRES_35");
        }
        if (rule36Score(addressProof)) {
            problems.add("ADDRES_36");
        }
        if (rule37Priority(addressProof)) {
            problems.add("ADDRES_37");
        }
        if (rule38Attempts(addressProof)) {
            problems.add("ADDRES_38");
        }
        if (rule39RatePercent(addressProof)) {
            problems.add("ADDRES_39");
        }
        if (rule40Amount(addressProof)) {
            problems.add("ADDRES_40");
        }
        if (rule41FeeAmount(addressProof)) {
            problems.add("ADDRES_41");
        }
        if (rule42LimitAmount(addressProof)) {
            problems.add("ADDRES_42");
        }
        if (rule43Term(addressProof)) {
            problems.add("ADDRES_43");
        }
        if (rule44Score(addressProof)) {
            problems.add("ADDRES_44");
        }
        if (rule45Priority(addressProof)) {
            problems.add("ADDRES_45");
        }
        if (rule46Attempts(addressProof)) {
            problems.add("ADDRES_46");
        }
        if (rule47RatePercent(addressProof)) {
            problems.add("ADDRES_47");
        }
        if (rule48Amount(addressProof)) {
            problems.add("ADDRES_48");
        }
        if (rule49FeeAmount(addressProof)) {
            problems.add("ADDRES_49");
        }
        if (rule50LimitAmount(addressProof)) {
            problems.add("ADDRES_50");
        }
        if (rule51Term(addressProof)) {
            problems.add("ADDRES_51");
        }
        if (rule52Score(addressProof)) {
            problems.add("ADDRES_52");
        }
        if (rule53Priority(addressProof)) {
            problems.add("ADDRES_53");
        }
        if (rule54Attempts(addressProof)) {
            problems.add("ADDRES_54");
        }
        if (rule55RatePercent(addressProof)) {
            problems.add("ADDRES_55");
        }
        if (rule56Amount(addressProof)) {
            problems.add("ADDRES_56");
        }
        if (rule57FeeAmount(addressProof)) {
            problems.add("ADDRES_57");
        }
        if (rule58LimitAmount(addressProof)) {
            problems.add("ADDRES_58");
        }
        if (rule59Term(addressProof)) {
            problems.add("ADDRES_59");
        }
        if (rule60Score(addressProof)) {
            problems.add("ADDRES_60");
        }
        if (rule61Priority(addressProof)) {
            problems.add("ADDRES_61");
        }
        if (rule62Attempts(addressProof)) {
            problems.add("ADDRES_62");
        }
        if (rule63RatePercent(addressProof)) {
            problems.add("ADDRES_63");
        }
        if (rule64Amount(addressProof)) {
            problems.add("ADDRES_64");
        }
        if (rule65FeeAmount(addressProof)) {
            problems.add("ADDRES_65");
        }
        if (rule66LimitAmount(addressProof)) {
            problems.add("ADDRES_66");
        }
        if (rule67Term(addressProof)) {
            problems.add("ADDRES_67");
        }
        if (rule68Score(addressProof)) {
            problems.add("ADDRES_68");
        }
        if (rule69Priority(addressProof)) {
            problems.add("ADDRES_69");
        }
        if (rule70Attempts(addressProof)) {
            problems.add("ADDRES_70");
        }
        if (rule71RatePercent(addressProof)) {
            problems.add("ADDRES_71");
        }
        if (rule72Amount(addressProof)) {
            problems.add("ADDRES_72");
        }
        if (rule73FeeAmount(addressProof)) {
            problems.add("ADDRES_73");
        }
        if (rule74LimitAmount(addressProof)) {
            problems.add("ADDRES_74");
        }
        if (rule75Term(addressProof)) {
            problems.add("ADDRES_75");
        }
        if (rule76Score(addressProof)) {
            problems.add("ADDRES_76");
        }
        if (rule77Priority(addressProof)) {
            problems.add("ADDRES_77");
        }
        if (rule78Attempts(addressProof)) {
            problems.add("ADDRES_78");
        }
        if (rule79RatePercent(addressProof)) {
            problems.add("ADDRES_79");
        }
        if (rule80Amount(addressProof)) {
            problems.add("ADDRES_80");
        }
        if (rule81FeeAmount(addressProof)) {
            problems.add("ADDRES_81");
        }
        if (rule82LimitAmount(addressProof)) {
            problems.add("ADDRES_82");
        }
        if (rule83Term(addressProof)) {
            problems.add("ADDRES_83");
        }
        if (rule84Score(addressProof)) {
            problems.add("ADDRES_84");
        }
        if (rule85Priority(addressProof)) {
            problems.add("ADDRES_85");
        }
        if (rule86Attempts(addressProof)) {
            problems.add("ADDRES_86");
        }
        if (rule87RatePercent(addressProof)) {
            problems.add("ADDRES_87");
        }
        if (rule88Amount(addressProof)) {
            problems.add("ADDRES_88");
        }
        if (rule89FeeAmount(addressProof)) {
            problems.add("ADDRES_89");
        }
        if (rule90LimitAmount(addressProof)) {
            problems.add("ADDRES_90");
        }
        if (rule91Term(addressProof)) {
            problems.add("ADDRES_91");
        }
        if (rule92Score(addressProof)) {
            problems.add("ADDRES_92");
        }
        if (rule93Priority(addressProof)) {
            problems.add("ADDRES_93");
        }
        if (rule94Attempts(addressProof)) {
            problems.add("ADDRES_94");
        }
        if (rule95RatePercent(addressProof)) {
            problems.add("ADDRES_95");
        }
        if (rule96Amount(addressProof)) {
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

    /** ADDRES_01: feeAmount >= 10000. */
    boolean rule1FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_03: term >= 16. */
    boolean rule3Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 16;
    }

    /** ADDRES_04: score >= 36. */
    boolean rule4Score(AddressProof addressProof) {
        return addressProof.getScore() >= 36;
    }

    /** ADDRES_05: priority < 27. */
    boolean rule5Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 27;
    }

    /** ADDRES_06: attempts < 7. */
    boolean rule6Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 7;
    }

    /** ADDRES_07: ratePercent >= 22.51. */
    boolean rule7RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("22.51")) >= 0;
    }

    /** ADDRES_08: amount >= 1000. */
    boolean rule8Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADDRES_09: feeAmount < 250. */
    boolean rule9FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_11: term > 6. */
    boolean rule11Term(AddressProof addressProof) {
        return addressProof.getTerm() > 6;
    }

    /** ADDRES_12: score > 13. */
    boolean rule12Score(AddressProof addressProof) {
        return addressProof.getScore() > 13;
    }

    /** ADDRES_13: priority > 39. */
    boolean rule13Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 39;
    }

    /** ADDRES_14: attempts >= 20. */
    boolean rule14Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() >= 20;
    }

    /** ADDRES_15: ratePercent >= 17.71. */
    boolean rule15RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("17.71")) >= 0;
    }

    /** ADDRES_16: amount >= 5000. */
    boolean rule16Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADDRES_17: feeAmount >= 5000. */
    boolean rule17FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADDRES_18: limitAmount > 250. */
    boolean rule18LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADDRES_19: term >= 14. */
    boolean rule19Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 14;
    }

    /** ADDRES_20: score > 10. */
    boolean rule20Score(AddressProof addressProof) {
        return addressProof.getScore() > 10;
    }

    /** ADDRES_21: priority > 9. */
    boolean rule21Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 9;
    }

    /** ADDRES_22: attempts < 22. */
    boolean rule22Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 22;
    }

    /** ADDRES_23: ratePercent < 26.38. */
    boolean rule23RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("26.38")) < 0;
    }

    /** ADDRES_24: amount > 5000. */
    boolean rule24Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_25: feeAmount >= 250. */
    boolean rule25FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADDRES_26: limitAmount > 500. */
    boolean rule26LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_27: term > 39. */
    boolean rule27Term(AddressProof addressProof) {
        return addressProof.getTerm() > 39;
    }

    /** ADDRES_28: score >= 40. */
    boolean rule28Score(AddressProof addressProof) {
        return addressProof.getScore() >= 40;
    }

    /** ADDRES_29: priority > 3. */
    boolean rule29Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 3;
    }

    /** ADDRES_30: attempts < 21. */
    boolean rule30Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 21;
    }

    /** ADDRES_31: ratePercent > 6.85. */
    boolean rule31RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("6.85")) > 0;
    }

    /** ADDRES_32: amount < 1000. */
    boolean rule32Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADDRES_33: feeAmount < 25000. */
    boolean rule33FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_34: limitAmount >= 2500. */
    boolean rule34LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADDRES_35: term < 35. */
    boolean rule35Term(AddressProof addressProof) {
        return addressProof.getTerm() < 35;
    }

    /** ADDRES_36: score > 19. */
    boolean rule36Score(AddressProof addressProof) {
        return addressProof.getScore() > 19;
    }

    /** ADDRES_37: priority < 28. */
    boolean rule37Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 28;
    }

    /** ADDRES_38: attempts < 16. */
    boolean rule38Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 16;
    }

    /** ADDRES_39: ratePercent > 5.39. */
    boolean rule39RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("5.39")) > 0;
    }

    /** ADDRES_40: amount >= 10000. */
    boolean rule40Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADDRES_41: feeAmount > 500. */
    boolean rule41FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADDRES_42: limitAmount > 2500. */
    boolean rule42LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_43: term < 18. */
    boolean rule43Term(AddressProof addressProof) {
        return addressProof.getTerm() < 18;
    }

    /** ADDRES_44: score > 5. */
    boolean rule44Score(AddressProof addressProof) {
        return addressProof.getScore() > 5;
    }

    /** ADDRES_45: priority >= 27. */
    boolean rule45Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 27;
    }

    /** ADDRES_46: attempts > 36. */
    boolean rule46Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 36;
    }

    /** ADDRES_47: ratePercent > 28.95. */
    boolean rule47RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("28.95")) > 0;
    }

    /** ADDRES_48: amount >= 25000. */
    boolean rule48Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADDRES_49: feeAmount < 1000. */
    boolean rule49FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADDRES_50: limitAmount < 10000. */
    boolean rule50LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_51: term > 18. */
    boolean rule51Term(AddressProof addressProof) {
        return addressProof.getTerm() > 18;
    }

    /** ADDRES_52: score < 28. */
    boolean rule52Score(AddressProof addressProof) {
        return addressProof.getScore() < 28;
    }

    /** ADDRES_53: priority > 3. */
    boolean rule53Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 3;
    }

    /** ADDRES_54: attempts < 13. */
    boolean rule54Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 13;
    }

    /** ADDRES_55: ratePercent < 23.68. */
    boolean rule55RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("23.68")) < 0;
    }

    /** ADDRES_56: amount < 250. */
    boolean rule56Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_57: feeAmount > 10000. */
    boolean rule57FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_58: limitAmount < 25000. */
    boolean rule58LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_59: term > 32. */
    boolean rule59Term(AddressProof addressProof) {
        return addressProof.getTerm() > 32;
    }

    /** ADDRES_60: score < 29. */
    boolean rule60Score(AddressProof addressProof) {
        return addressProof.getScore() < 29;
    }

    /** ADDRES_61: priority > 12. */
    boolean rule61Priority(AddressProof addressProof) {
        return addressProof.getPriority() > 12;
    }

    /** ADDRES_62: attempts > 5. */
    boolean rule62Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 5;
    }

    /** ADDRES_63: ratePercent >= 7.6. */
    boolean rule63RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("7.6")) >= 0;
    }

    /** ADDRES_64: amount > 2500. */
    boolean rule64Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADDRES_65: feeAmount > 10000. */
    boolean rule65FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_66: limitAmount < 2500. */
    boolean rule66LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ADDRES_67: term < 24. */
    boolean rule67Term(AddressProof addressProof) {
        return addressProof.getTerm() < 24;
    }

    /** ADDRES_68: score < 21. */
    boolean rule68Score(AddressProof addressProof) {
        return addressProof.getScore() < 21;
    }

    /** ADDRES_69: priority >= 7. */
    boolean rule69Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 7;
    }

    /** ADDRES_70: attempts > 22. */
    boolean rule70Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 22;
    }

    /** ADDRES_71: ratePercent > 13.07. */
    boolean rule71RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("13.07")) > 0;
    }

    /** ADDRES_72: amount >= 1000. */
    boolean rule72Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADDRES_73: feeAmount > 5000. */
    boolean rule73FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADDRES_74: limitAmount > 10000. */
    boolean rule74LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADDRES_75: term >= 3. */
    boolean rule75Term(AddressProof addressProof) {
        return addressProof.getTerm() >= 3;
    }

    /** ADDRES_76: score > 31. */
    boolean rule76Score(AddressProof addressProof) {
        return addressProof.getScore() > 31;
    }

    /** ADDRES_77: priority < 13. */
    boolean rule77Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 13;
    }

    /** ADDRES_78: attempts < 22. */
    boolean rule78Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() < 22;
    }

    /** ADDRES_79: ratePercent > 28.68. */
    boolean rule79RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("28.68")) > 0;
    }

    /** ADDRES_80: amount < 1000. */
    boolean rule80Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADDRES_81: feeAmount < 250. */
    boolean rule81FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADDRES_82: limitAmount >= 500. */
    boolean rule82LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_83: term < 10. */
    boolean rule83Term(AddressProof addressProof) {
        return addressProof.getTerm() < 10;
    }

    /** ADDRES_84: score >= 8. */
    boolean rule84Score(AddressProof addressProof) {
        return addressProof.getScore() >= 8;
    }

    /** ADDRES_85: priority < 9. */
    boolean rule85Priority(AddressProof addressProof) {
        return addressProof.getPriority() < 9;
    }

    /** ADDRES_86: attempts > 23. */
    boolean rule86Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 23;
    }

    /** ADDRES_87: ratePercent > 7.54. */
    boolean rule87RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("7.54")) > 0;
    }

    /** ADDRES_88: amount >= 500. */
    boolean rule88Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADDRES_89: feeAmount < 25000. */
    boolean rule89FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADDRES_90: limitAmount > 25000. */
    boolean rule90LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADDRES_91: term < 30. */
    boolean rule91Term(AddressProof addressProof) {
        return addressProof.getTerm() < 30;
    }

    /** ADDRES_92: score > 29. */
    boolean rule92Score(AddressProof addressProof) {
        return addressProof.getScore() > 29;
    }

    /** ADDRES_93: priority >= 22. */
    boolean rule93Priority(AddressProof addressProof) {
        return addressProof.getPriority() >= 22;
    }

    /** ADDRES_94: attempts > 34. */
    boolean rule94Attempts(AddressProof addressProof) {
        return addressProof.getAttempts() > 34;
    }

    /** ADDRES_95: ratePercent >= 23.04. */
    boolean rule95RatePercent(AddressProof addressProof) {
        return addressProof.getRatePercent() != null && addressProof.getRatePercent().compareTo(new BigDecimal("23.04")) >= 0;
    }

    /** ADDRES_96: amount < 10000. */
    boolean rule96Amount(AddressProof addressProof) {
        return addressProof.getAmount() != null && addressProof.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADDRES_97: feeAmount >= 250. */
    boolean rule97FeeAmount(AddressProof addressProof) {
        return addressProof.getFeeAmount() != null && addressProof.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADDRES_98: limitAmount >= 2500. */
    boolean rule98LimitAmount(AddressProof addressProof) {
        return addressProof.getLimitAmount() != null && addressProof.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}
