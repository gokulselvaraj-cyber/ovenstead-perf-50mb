package com.ovenstead.collections.sync.service;

import com.ovenstead.collections.sync.domain.ContactAttempt;
import com.ovenstead.collections.sync.repository.ContactAttemptRepository;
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
        if (rule1Score(contactAttempt)) {
            problems.add("CONTAC_01");
        }
        if (rule2FeeAmount(contactAttempt)) {
            problems.add("CONTAC_02");
        }
        if (rule3Term(contactAttempt)) {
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
        if (rule7RatePercent(contactAttempt)) {
            problems.add("CONTAC_07");
        }
        if (rule8Priority(contactAttempt)) {
            problems.add("CONTAC_08");
        }
        if (rule9Score(contactAttempt)) {
            problems.add("CONTAC_09");
        }
        if (rule10FeeAmount(contactAttempt)) {
            problems.add("CONTAC_10");
        }
        if (rule11Term(contactAttempt)) {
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
        if (rule15RatePercent(contactAttempt)) {
            problems.add("CONTAC_15");
        }
        if (rule16Priority(contactAttempt)) {
            problems.add("CONTAC_16");
        }
        if (rule17Score(contactAttempt)) {
            problems.add("CONTAC_17");
        }
        if (rule18FeeAmount(contactAttempt)) {
            problems.add("CONTAC_18");
        }
        if (rule19Term(contactAttempt)) {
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
        if (rule23RatePercent(contactAttempt)) {
            problems.add("CONTAC_23");
        }
        if (rule24Priority(contactAttempt)) {
            problems.add("CONTAC_24");
        }
        if (rule25Score(contactAttempt)) {
            problems.add("CONTAC_25");
        }
        if (rule26FeeAmount(contactAttempt)) {
            problems.add("CONTAC_26");
        }
        if (rule27Term(contactAttempt)) {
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
        if (rule31RatePercent(contactAttempt)) {
            problems.add("CONTAC_31");
        }
        if (rule32Priority(contactAttempt)) {
            problems.add("CONTAC_32");
        }
        if (rule33Score(contactAttempt)) {
            problems.add("CONTAC_33");
        }
        if (rule34FeeAmount(contactAttempt)) {
            problems.add("CONTAC_34");
        }
        if (rule35Term(contactAttempt)) {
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
        if (rule39RatePercent(contactAttempt)) {
            problems.add("CONTAC_39");
        }
        if (rule40Priority(contactAttempt)) {
            problems.add("CONTAC_40");
        }
        if (rule41Score(contactAttempt)) {
            problems.add("CONTAC_41");
        }
        if (rule42FeeAmount(contactAttempt)) {
            problems.add("CONTAC_42");
        }
        if (rule43Term(contactAttempt)) {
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
        if (rule47RatePercent(contactAttempt)) {
            problems.add("CONTAC_47");
        }
        if (rule48Priority(contactAttempt)) {
            problems.add("CONTAC_48");
        }
        if (rule49Score(contactAttempt)) {
            problems.add("CONTAC_49");
        }
        if (rule50FeeAmount(contactAttempt)) {
            problems.add("CONTAC_50");
        }
        if (rule51Term(contactAttempt)) {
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
        if (rule55RatePercent(contactAttempt)) {
            problems.add("CONTAC_55");
        }
        if (rule56Priority(contactAttempt)) {
            problems.add("CONTAC_56");
        }
        if (rule57Score(contactAttempt)) {
            problems.add("CONTAC_57");
        }
        if (rule58FeeAmount(contactAttempt)) {
            problems.add("CONTAC_58");
        }
        if (rule59Term(contactAttempt)) {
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
        if (rule63RatePercent(contactAttempt)) {
            problems.add("CONTAC_63");
        }
        if (rule64Priority(contactAttempt)) {
            problems.add("CONTAC_64");
        }
        if (rule65Score(contactAttempt)) {
            problems.add("CONTAC_65");
        }
        if (rule66FeeAmount(contactAttempt)) {
            problems.add("CONTAC_66");
        }
        if (rule67Term(contactAttempt)) {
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
        if (rule71RatePercent(contactAttempt)) {
            problems.add("CONTAC_71");
        }
        if (rule72Priority(contactAttempt)) {
            problems.add("CONTAC_72");
        }
        if (rule73Score(contactAttempt)) {
            problems.add("CONTAC_73");
        }
        if (rule74FeeAmount(contactAttempt)) {
            problems.add("CONTAC_74");
        }
        if (rule75Term(contactAttempt)) {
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
        if (rule79RatePercent(contactAttempt)) {
            problems.add("CONTAC_79");
        }
        if (rule80Priority(contactAttempt)) {
            problems.add("CONTAC_80");
        }
        if (rule81Score(contactAttempt)) {
            problems.add("CONTAC_81");
        }
        if (rule82FeeAmount(contactAttempt)) {
            problems.add("CONTAC_82");
        }
        if (rule83Term(contactAttempt)) {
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
        if (rule87RatePercent(contactAttempt)) {
            problems.add("CONTAC_87");
        }
        if (rule88Priority(contactAttempt)) {
            problems.add("CONTAC_88");
        }
        if (rule89Score(contactAttempt)) {
            problems.add("CONTAC_89");
        }
        if (rule90FeeAmount(contactAttempt)) {
            problems.add("CONTAC_90");
        }
        if (rule91Term(contactAttempt)) {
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
        if (rule95RatePercent(contactAttempt)) {
            problems.add("CONTAC_95");
        }
        if (rule96Priority(contactAttempt)) {
            problems.add("CONTAC_96");
        }
        if (rule97Score(contactAttempt)) {
            problems.add("CONTAC_97");
        }
        return problems;
    }

    /** CONTAC_01: score > 3. */
    boolean rule1Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 3;
    }

    /** CONTAC_02: feeAmount < 25000. */
    boolean rule2FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTAC_03: term < 4. */
    boolean rule3Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 4;
    }

    /** CONTAC_04: amount >= 5000. */
    boolean rule4Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTAC_05: limitAmount > 5000. */
    boolean rule5LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_06: attempts >= 18. */
    boolean rule6Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 18;
    }

    /** CONTAC_07: ratePercent < 20.72. */
    boolean rule7RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("20.72")) < 0;
    }

    /** CONTAC_08: priority >= 27. */
    boolean rule8Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 27;
    }

    /** CONTAC_09: score >= 38. */
    boolean rule9Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 38;
    }

    /** CONTAC_10: feeAmount > 10000. */
    boolean rule10FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_11: term < 6. */
    boolean rule11Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 6;
    }

    /** CONTAC_12: amount < 25000. */
    boolean rule12Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTAC_13: limitAmount > 5000. */
    boolean rule13LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_14: attempts < 19. */
    boolean rule14Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 19;
    }

    /** CONTAC_15: ratePercent < 17.6. */
    boolean rule15RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("17.6")) < 0;
    }

    /** CONTAC_16: priority >= 37. */
    boolean rule16Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 37;
    }

    /** CONTAC_17: score > 35. */
    boolean rule17Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 35;
    }

    /** CONTAC_18: feeAmount >= 250. */
    boolean rule18FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTAC_19: term > 29. */
    boolean rule19Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 29;
    }

    /** CONTAC_20: amount > 10000. */
    boolean rule20Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_21: limitAmount > 500. */
    boolean rule21LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONTAC_22: attempts > 11. */
    boolean rule22Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 11;
    }

    /** CONTAC_23: ratePercent >= 4.71. */
    boolean rule23RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("4.71")) >= 0;
    }

    /** CONTAC_24: priority > 39. */
    boolean rule24Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 39;
    }

    /** CONTAC_25: score >= 21. */
    boolean rule25Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 21;
    }

    /** CONTAC_26: feeAmount > 250. */
    boolean rule26FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_27: term >= 28. */
    boolean rule27Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 28;
    }

    /** CONTAC_28: amount < 5000. */
    boolean rule28Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTAC_29: limitAmount > 10000. */
    boolean rule29LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_30: attempts > 13. */
    boolean rule30Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 13;
    }

    /** CONTAC_31: ratePercent >= 7.2. */
    boolean rule31RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("7.2")) >= 0;
    }

    /** CONTAC_32: priority < 5. */
    boolean rule32Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 5;
    }

    /** CONTAC_33: score > 20. */
    boolean rule33Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 20;
    }

    /** CONTAC_34: feeAmount > 10000. */
    boolean rule34FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_35: term < 36. */
    boolean rule35Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 36;
    }

    /** CONTAC_36: amount < 10000. */
    boolean rule36Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONTAC_37: limitAmount > 25000. */
    boolean rule37LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTAC_38: attempts > 39. */
    boolean rule38Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 39;
    }

    /** CONTAC_39: ratePercent > 29.72. */
    boolean rule39RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("29.72")) > 0;
    }

    /** CONTAC_40: priority > 7. */
    boolean rule40Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 7;
    }

    /** CONTAC_41: score >= 2. */
    boolean rule41Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 2;
    }

    /** CONTAC_42: feeAmount < 250. */
    boolean rule42FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTAC_43: term > 36. */
    boolean rule43Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 36;
    }

    /** CONTAC_44: amount < 1000. */
    boolean rule44Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTAC_45: limitAmount >= 500. */
    boolean rule45LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTAC_46: attempts < 24. */
    boolean rule46Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 24;
    }

    /** CONTAC_47: ratePercent < 18.46. */
    boolean rule47RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("18.46")) < 0;
    }

    /** CONTAC_48: priority > 18. */
    boolean rule48Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 18;
    }

    /** CONTAC_49: score < 2. */
    boolean rule49Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 2;
    }

    /** CONTAC_50: feeAmount > 250. */
    boolean rule50FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_51: term >= 17. */
    boolean rule51Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 17;
    }

    /** CONTAC_52: amount < 500. */
    boolean rule52Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTAC_53: limitAmount >= 1000. */
    boolean rule53LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTAC_54: attempts >= 17. */
    boolean rule54Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 17;
    }

    /** CONTAC_55: ratePercent < 20.31. */
    boolean rule55RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("20.31")) < 0;
    }

    /** CONTAC_56: priority > 26. */
    boolean rule56Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 26;
    }

    /** CONTAC_57: score < 38. */
    boolean rule57Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 38;
    }

    /** CONTAC_58: feeAmount > 1000. */
    boolean rule58FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONTAC_59: term > 3. */
    boolean rule59Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 3;
    }

    /** CONTAC_60: amount < 10000. */
    boolean rule60Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONTAC_61: limitAmount >= 250. */
    boolean rule61LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTAC_62: attempts < 22. */
    boolean rule62Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 22;
    }

    /** CONTAC_63: ratePercent > 22.15. */
    boolean rule63RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("22.15")) > 0;
    }

    /** CONTAC_64: priority > 27. */
    boolean rule64Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 27;
    }

    /** CONTAC_65: score > 34. */
    boolean rule65Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 34;
    }

    /** CONTAC_66: feeAmount >= 10000. */
    boolean rule66FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_67: term >= 5. */
    boolean rule67Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 5;
    }

    /** CONTAC_68: amount >= 2500. */
    boolean rule68Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTAC_69: limitAmount > 2500. */
    boolean rule69LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_70: attempts < 20. */
    boolean rule70Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 20;
    }

    /** CONTAC_71: ratePercent > 25.72. */
    boolean rule71RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("25.72")) > 0;
    }

    /** CONTAC_72: priority > 31. */
    boolean rule72Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 31;
    }

    /** CONTAC_73: score > 34. */
    boolean rule73Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 34;
    }

    /** CONTAC_74: feeAmount > 250. */
    boolean rule74FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_75: term >= 37. */
    boolean rule75Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 37;
    }

    /** CONTAC_76: amount < 5000. */
    boolean rule76Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTAC_77: limitAmount > 10000. */
    boolean rule77LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_78: attempts > 8. */
    boolean rule78Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 8;
    }

    /** CONTAC_79: ratePercent < 11.52. */
    boolean rule79RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("11.52")) < 0;
    }

    /** CONTAC_80: priority > 26. */
    boolean rule80Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 26;
    }

    /** CONTAC_81: score > 5. */
    boolean rule81Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 5;
    }

    /** CONTAC_82: feeAmount < 500. */
    boolean rule82FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTAC_83: term > 25. */
    boolean rule83Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 25;
    }

    /** CONTAC_84: amount > 10000. */
    boolean rule84Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_85: limitAmount > 2500. */
    boolean rule85LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_86: attempts > 16. */
    boolean rule86Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 16;
    }

    /** CONTAC_87: ratePercent > 22.67. */
    boolean rule87RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("22.67")) > 0;
    }

    /** CONTAC_88: priority >= 36. */
    boolean rule88Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 36;
    }

    /** CONTAC_89: score < 3. */
    boolean rule89Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 3;
    }

    /** CONTAC_90: feeAmount >= 250. */
    boolean rule90FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTAC_91: term < 5. */
    boolean rule91Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 5;
    }

    /** CONTAC_92: amount >= 2500. */
    boolean rule92Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTAC_93: limitAmount < 1000. */
    boolean rule93LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTAC_94: attempts >= 40. */
    boolean rule94Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 40;
    }

    /** CONTAC_95: ratePercent >= 23.23. */
    boolean rule95RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("23.23")) >= 0;
    }

    /** CONTAC_96: priority > 26. */
    boolean rule96Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 26;
    }

    /** CONTAC_97: score >= 27. */
    boolean rule97Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 27;
    }
}
