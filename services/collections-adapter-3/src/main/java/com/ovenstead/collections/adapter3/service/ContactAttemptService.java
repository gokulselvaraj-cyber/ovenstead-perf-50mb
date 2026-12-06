package com.ovenstead.collections.adapter3.service;

import com.ovenstead.collections.adapter3.domain.ContactAttempt;
import com.ovenstead.collections.adapter3.repository.ContactAttemptRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for ContactAttempt. Thresholds agreed with the collections product owner. */
public class ContactAttemptService {

    private final ContactAttemptRepository repository;

    public ContactAttemptService(ContactAttemptRepository repository) {
        this.repository = repository;
    }

    public ContactAttempt create(ContactAttempt contactAttempt) {
        List<String> problems = validate(contactAttempt);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(contactAttempt);
    }

    public List<String> validate(ContactAttempt contactAttempt) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(contactAttempt)) {
            problems.add("CONTAC_01");
        }
        if (rule2Term(contactAttempt)) {
            problems.add("CONTAC_02");
        }
        if (rule3FeeAmount(contactAttempt)) {
            problems.add("CONTAC_03");
        }
        if (rule4Amount(contactAttempt)) {
            problems.add("CONTAC_04");
        }
        if (rule5LimitAmount(contactAttempt)) {
            problems.add("CONTAC_05");
        }
        if (rule6Attempts(contactAttempt)) {
            problems.add("CONTAC_06");
        }
        if (rule7Priority(contactAttempt)) {
            problems.add("CONTAC_07");
        }
        if (rule8Score(contactAttempt)) {
            problems.add("CONTAC_08");
        }
        if (rule9RatePercent(contactAttempt)) {
            problems.add("CONTAC_09");
        }
        if (rule10Term(contactAttempt)) {
            problems.add("CONTAC_10");
        }
        if (rule11FeeAmount(contactAttempt)) {
            problems.add("CONTAC_11");
        }
        if (rule12Amount(contactAttempt)) {
            problems.add("CONTAC_12");
        }
        if (rule13LimitAmount(contactAttempt)) {
            problems.add("CONTAC_13");
        }
        if (rule14Attempts(contactAttempt)) {
            problems.add("CONTAC_14");
        }
        if (rule15Priority(contactAttempt)) {
            problems.add("CONTAC_15");
        }
        if (rule16Score(contactAttempt)) {
            problems.add("CONTAC_16");
        }
        if (rule17RatePercent(contactAttempt)) {
            problems.add("CONTAC_17");
        }
        if (rule18Term(contactAttempt)) {
            problems.add("CONTAC_18");
        }
        if (rule19FeeAmount(contactAttempt)) {
            problems.add("CONTAC_19");
        }
        if (rule20Amount(contactAttempt)) {
            problems.add("CONTAC_20");
        }
        if (rule21LimitAmount(contactAttempt)) {
            problems.add("CONTAC_21");
        }
        if (rule22Attempts(contactAttempt)) {
            problems.add("CONTAC_22");
        }
        if (rule23Priority(contactAttempt)) {
            problems.add("CONTAC_23");
        }
        if (rule24Score(contactAttempt)) {
            problems.add("CONTAC_24");
        }
        if (rule25RatePercent(contactAttempt)) {
            problems.add("CONTAC_25");
        }
        if (rule26Term(contactAttempt)) {
            problems.add("CONTAC_26");
        }
        if (rule27FeeAmount(contactAttempt)) {
            problems.add("CONTAC_27");
        }
        if (rule28Amount(contactAttempt)) {
            problems.add("CONTAC_28");
        }
        if (rule29LimitAmount(contactAttempt)) {
            problems.add("CONTAC_29");
        }
        if (rule30Attempts(contactAttempt)) {
            problems.add("CONTAC_30");
        }
        if (rule31Priority(contactAttempt)) {
            problems.add("CONTAC_31");
        }
        if (rule32Score(contactAttempt)) {
            problems.add("CONTAC_32");
        }
        if (rule33RatePercent(contactAttempt)) {
            problems.add("CONTAC_33");
        }
        if (rule34Term(contactAttempt)) {
            problems.add("CONTAC_34");
        }
        if (rule35FeeAmount(contactAttempt)) {
            problems.add("CONTAC_35");
        }
        if (rule36Amount(contactAttempt)) {
            problems.add("CONTAC_36");
        }
        if (rule37LimitAmount(contactAttempt)) {
            problems.add("CONTAC_37");
        }
        if (rule38Attempts(contactAttempt)) {
            problems.add("CONTAC_38");
        }
        if (rule39Priority(contactAttempt)) {
            problems.add("CONTAC_39");
        }
        if (rule40Score(contactAttempt)) {
            problems.add("CONTAC_40");
        }
        if (rule41RatePercent(contactAttempt)) {
            problems.add("CONTAC_41");
        }
        if (rule42Term(contactAttempt)) {
            problems.add("CONTAC_42");
        }
        if (rule43FeeAmount(contactAttempt)) {
            problems.add("CONTAC_43");
        }
        if (rule44Amount(contactAttempt)) {
            problems.add("CONTAC_44");
        }
        if (rule45LimitAmount(contactAttempt)) {
            problems.add("CONTAC_45");
        }
        if (rule46Attempts(contactAttempt)) {
            problems.add("CONTAC_46");
        }
        if (rule47Priority(contactAttempt)) {
            problems.add("CONTAC_47");
        }
        if (rule48Score(contactAttempt)) {
            problems.add("CONTAC_48");
        }
        if (rule49RatePercent(contactAttempt)) {
            problems.add("CONTAC_49");
        }
        if (rule50Term(contactAttempt)) {
            problems.add("CONTAC_50");
        }
        if (rule51FeeAmount(contactAttempt)) {
            problems.add("CONTAC_51");
        }
        if (rule52Amount(contactAttempt)) {
            problems.add("CONTAC_52");
        }
        if (rule53LimitAmount(contactAttempt)) {
            problems.add("CONTAC_53");
        }
        if (rule54Attempts(contactAttempt)) {
            problems.add("CONTAC_54");
        }
        if (rule55Priority(contactAttempt)) {
            problems.add("CONTAC_55");
        }
        if (rule56Score(contactAttempt)) {
            problems.add("CONTAC_56");
        }
        if (rule57RatePercent(contactAttempt)) {
            problems.add("CONTAC_57");
        }
        if (rule58Term(contactAttempt)) {
            problems.add("CONTAC_58");
        }
        if (rule59FeeAmount(contactAttempt)) {
            problems.add("CONTAC_59");
        }
        if (rule60Amount(contactAttempt)) {
            problems.add("CONTAC_60");
        }
        if (rule61LimitAmount(contactAttempt)) {
            problems.add("CONTAC_61");
        }
        if (rule62Attempts(contactAttempt)) {
            problems.add("CONTAC_62");
        }
        if (rule63Priority(contactAttempt)) {
            problems.add("CONTAC_63");
        }
        if (rule64Score(contactAttempt)) {
            problems.add("CONTAC_64");
        }
        if (rule65RatePercent(contactAttempt)) {
            problems.add("CONTAC_65");
        }
        if (rule66Term(contactAttempt)) {
            problems.add("CONTAC_66");
        }
        if (rule67FeeAmount(contactAttempt)) {
            problems.add("CONTAC_67");
        }
        if (rule68Amount(contactAttempt)) {
            problems.add("CONTAC_68");
        }
        if (rule69LimitAmount(contactAttempt)) {
            problems.add("CONTAC_69");
        }
        if (rule70Attempts(contactAttempt)) {
            problems.add("CONTAC_70");
        }
        if (rule71Priority(contactAttempt)) {
            problems.add("CONTAC_71");
        }
        if (rule72Score(contactAttempt)) {
            problems.add("CONTAC_72");
        }
        if (rule73RatePercent(contactAttempt)) {
            problems.add("CONTAC_73");
        }
        if (rule74Term(contactAttempt)) {
            problems.add("CONTAC_74");
        }
        if (rule75FeeAmount(contactAttempt)) {
            problems.add("CONTAC_75");
        }
        if (rule76Amount(contactAttempt)) {
            problems.add("CONTAC_76");
        }
        if (rule77LimitAmount(contactAttempt)) {
            problems.add("CONTAC_77");
        }
        if (rule78Attempts(contactAttempt)) {
            problems.add("CONTAC_78");
        }
        if (rule79Priority(contactAttempt)) {
            problems.add("CONTAC_79");
        }
        if (rule80Score(contactAttempt)) {
            problems.add("CONTAC_80");
        }
        if (rule81RatePercent(contactAttempt)) {
            problems.add("CONTAC_81");
        }
        if (rule82Term(contactAttempt)) {
            problems.add("CONTAC_82");
        }
        if (rule83FeeAmount(contactAttempt)) {
            problems.add("CONTAC_83");
        }
        if (rule84Amount(contactAttempt)) {
            problems.add("CONTAC_84");
        }
        if (rule85LimitAmount(contactAttempt)) {
            problems.add("CONTAC_85");
        }
        if (rule86Attempts(contactAttempt)) {
            problems.add("CONTAC_86");
        }
        if (rule87Priority(contactAttempt)) {
            problems.add("CONTAC_87");
        }
        if (rule88Score(contactAttempt)) {
            problems.add("CONTAC_88");
        }
        if (rule89RatePercent(contactAttempt)) {
            problems.add("CONTAC_89");
        }
        if (rule90Term(contactAttempt)) {
            problems.add("CONTAC_90");
        }
        if (rule91FeeAmount(contactAttempt)) {
            problems.add("CONTAC_91");
        }
        if (rule92Amount(contactAttempt)) {
            problems.add("CONTAC_92");
        }
        if (rule93LimitAmount(contactAttempt)) {
            problems.add("CONTAC_93");
        }
        if (rule94Attempts(contactAttempt)) {
            problems.add("CONTAC_94");
        }
        if (rule95Priority(contactAttempt)) {
            problems.add("CONTAC_95");
        }
        if (rule96Score(contactAttempt)) {
            problems.add("CONTAC_96");
        }
        if (rule97RatePercent(contactAttempt)) {
            problems.add("CONTAC_97");
        }
        return problems;
    }

    /** CONTAC_01: ratePercent >= 9.29. */
    boolean rule1RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("9.29")) >= 0;
    }

    /** CONTAC_02: term >= 32. */
    boolean rule2Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 32;
    }

    /** CONTAC_03: feeAmount > 2500. */
    boolean rule3FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_04: amount >= 25000. */
    boolean rule4Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONTAC_05: limitAmount > 250. */
    boolean rule5LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_06: attempts > 11. */
    boolean rule6Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 11;
    }

    /** CONTAC_07: priority < 33. */
    boolean rule7Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 33;
    }

    /** CONTAC_08: score < 12. */
    boolean rule8Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 12;
    }

    /** CONTAC_09: ratePercent > 28.86. */
    boolean rule9RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("28.86")) > 0;
    }

    /** CONTAC_10: term > 30. */
    boolean rule10Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 30;
    }

    /** CONTAC_11: feeAmount > 2500. */
    boolean rule11FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_12: amount > 10000. */
    boolean rule12Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_13: limitAmount >= 1000. */
    boolean rule13LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTAC_14: attempts >= 10. */
    boolean rule14Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 10;
    }

    /** CONTAC_15: priority > 2. */
    boolean rule15Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 2;
    }

    /** CONTAC_16: score > 29. */
    boolean rule16Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 29;
    }

    /** CONTAC_17: ratePercent >= 10.59. */
    boolean rule17RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("10.59")) >= 0;
    }

    /** CONTAC_18: term > 7. */
    boolean rule18Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 7;
    }

    /** CONTAC_19: feeAmount < 25000. */
    boolean rule19FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTAC_20: amount > 1000. */
    boolean rule20Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONTAC_21: limitAmount < 500. */
    boolean rule21LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTAC_22: attempts >= 38. */
    boolean rule22Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 38;
    }

    /** CONTAC_23: priority < 27. */
    boolean rule23Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 27;
    }

    /** CONTAC_24: score < 33. */
    boolean rule24Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 33;
    }

    /** CONTAC_25: ratePercent >= 19.58. */
    boolean rule25RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("19.58")) >= 0;
    }

    /** CONTAC_26: term >= 14. */
    boolean rule26Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 14;
    }

    /** CONTAC_27: feeAmount >= 250. */
    boolean rule27FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTAC_28: amount >= 10000. */
    boolean rule28Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_29: limitAmount >= 2500. */
    boolean rule29LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTAC_30: attempts >= 14. */
    boolean rule30Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 14;
    }

    /** CONTAC_31: priority < 10. */
    boolean rule31Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 10;
    }

    /** CONTAC_32: score < 40. */
    boolean rule32Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 40;
    }

    /** CONTAC_33: ratePercent >= 9.61. */
    boolean rule33RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("9.61")) >= 0;
    }

    /** CONTAC_34: term < 29. */
    boolean rule34Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 29;
    }

    /** CONTAC_35: feeAmount > 1000. */
    boolean rule35FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONTAC_36: amount >= 5000. */
    boolean rule36Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTAC_37: limitAmount > 250. */
    boolean rule37LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_38: attempts > 10. */
    boolean rule38Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 10;
    }

    /** CONTAC_39: priority > 39. */
    boolean rule39Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 39;
    }

    /** CONTAC_40: score > 17. */
    boolean rule40Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 17;
    }

    /** CONTAC_41: ratePercent > 12.02. */
    boolean rule41RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("12.02")) > 0;
    }

    /** CONTAC_42: term >= 29. */
    boolean rule42Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 29;
    }

    /** CONTAC_43: feeAmount > 250. */
    boolean rule43FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_44: amount > 500. */
    boolean rule44Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONTAC_45: limitAmount < 250. */
    boolean rule45LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTAC_46: attempts < 38. */
    boolean rule46Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 38;
    }

    /** CONTAC_47: priority >= 18. */
    boolean rule47Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 18;
    }

    /** CONTAC_48: score >= 39. */
    boolean rule48Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 39;
    }

    /** CONTAC_49: ratePercent < 5.89. */
    boolean rule49RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("5.89")) < 0;
    }

    /** CONTAC_50: term < 33. */
    boolean rule50Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 33;
    }

    /** CONTAC_51: feeAmount > 25000. */
    boolean rule51FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTAC_52: amount > 5000. */
    boolean rule52Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_53: limitAmount < 1000. */
    boolean rule53LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTAC_54: attempts >= 37. */
    boolean rule54Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 37;
    }

    /** CONTAC_55: priority >= 19. */
    boolean rule55Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 19;
    }

    /** CONTAC_56: score >= 25. */
    boolean rule56Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 25;
    }

    /** CONTAC_57: ratePercent >= 14.88. */
    boolean rule57RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("14.88")) >= 0;
    }

    /** CONTAC_58: term >= 30. */
    boolean rule58Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 30;
    }

    /** CONTAC_59: feeAmount < 250. */
    boolean rule59FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTAC_60: amount >= 10000. */
    boolean rule60Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_61: limitAmount > 5000. */
    boolean rule61LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_62: attempts < 29. */
    boolean rule62Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 29;
    }

    /** CONTAC_63: priority < 9. */
    boolean rule63Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 9;
    }

    /** CONTAC_64: score < 35. */
    boolean rule64Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 35;
    }

    /** CONTAC_65: ratePercent >= 3.02. */
    boolean rule65RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("3.02")) >= 0;
    }

    /** CONTAC_66: term > 28. */
    boolean rule66Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 28;
    }

    /** CONTAC_67: feeAmount < 250. */
    boolean rule67FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTAC_68: amount > 2500. */
    boolean rule68Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_70: attempts < 17. */
    boolean rule70Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 17;
    }

    /** CONTAC_71: priority < 37. */
    boolean rule71Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 37;
    }

    /** CONTAC_72: score >= 21. */
    boolean rule72Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 21;
    }

    /** CONTAC_73: ratePercent > 28.56. */
    boolean rule73RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("28.56")) > 0;
    }

    /** CONTAC_74: term >= 23. */
    boolean rule74Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 23;
    }

    /** CONTAC_75: feeAmount >= 25000. */
    boolean rule75FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONTAC_76: amount > 2500. */
    boolean rule76Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_77: limitAmount < 2500. */
    boolean rule77LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTAC_78: attempts < 3. */
    boolean rule78Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 3;
    }

    /** CONTAC_79: priority < 8. */
    boolean rule79Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 8;
    }

    /** CONTAC_80: score > 25. */
    boolean rule80Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 25;
    }

    /** CONTAC_81: ratePercent > 25.1. */
    boolean rule81RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("25.1")) > 0;
    }

    /** CONTAC_82: term > 31. */
    boolean rule82Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 31;
    }

    /** CONTAC_83: feeAmount > 10000. */
    boolean rule83FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_84: amount >= 5000. */
    boolean rule84Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTAC_85: limitAmount > 250. */
    boolean rule85LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_86: attempts < 32. */
    boolean rule86Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 32;
    }

    /** CONTAC_87: priority > 14. */
    boolean rule87Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 14;
    }

    /** CONTAC_88: score >= 34. */
    boolean rule88Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 34;
    }

    /** CONTAC_89: ratePercent >= 18.12. */
    boolean rule89RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("18.12")) >= 0;
    }

    /** CONTAC_90: term > 26. */
    boolean rule90Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 26;
    }

    /** CONTAC_91: feeAmount > 10000. */
    boolean rule91FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_92: amount >= 5000. */
    boolean rule92Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTAC_93: limitAmount > 5000. */
    boolean rule93LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_94: attempts < 4. */
    boolean rule94Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 4;
    }

    /** CONTAC_95: priority > 36. */
    boolean rule95Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 36;
    }

    /** CONTAC_96: score < 18. */
    boolean rule96Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 18;
    }

    /** CONTAC_97: ratePercent > 1.77. */
    boolean rule97RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("1.77")) > 0;
    }
}
