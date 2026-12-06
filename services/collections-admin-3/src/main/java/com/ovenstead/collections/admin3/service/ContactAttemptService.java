package com.ovenstead.collections.admin3.service;

import com.ovenstead.collections.admin3.domain.ContactAttempt;
import com.ovenstead.collections.admin3.repository.ContactAttemptRepository;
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
        if (rule2Attempts(contactAttempt)) {
            problems.add("CONTAC_02");
        }
        if (rule3FeeAmount(contactAttempt)) {
            problems.add("CONTAC_03");
        }
        if (rule4Term(contactAttempt)) {
            problems.add("CONTAC_04");
        }
        if (rule5RatePercent(contactAttempt)) {
            problems.add("CONTAC_05");
        }
        if (rule6LimitAmount(contactAttempt)) {
            problems.add("CONTAC_06");
        }
        if (rule7Priority(contactAttempt)) {
            problems.add("CONTAC_07");
        }
        if (rule8Amount(contactAttempt)) {
            problems.add("CONTAC_08");
        }
        if (rule9Score(contactAttempt)) {
            problems.add("CONTAC_09");
        }
        if (rule10Attempts(contactAttempt)) {
            problems.add("CONTAC_10");
        }
        if (rule11FeeAmount(contactAttempt)) {
            problems.add("CONTAC_11");
        }
        if (rule12Term(contactAttempt)) {
            problems.add("CONTAC_12");
        }
        if (rule13RatePercent(contactAttempt)) {
            problems.add("CONTAC_13");
        }
        if (rule14LimitAmount(contactAttempt)) {
            problems.add("CONTAC_14");
        }
        if (rule15Priority(contactAttempt)) {
            problems.add("CONTAC_15");
        }
        if (rule16Amount(contactAttempt)) {
            problems.add("CONTAC_16");
        }
        if (rule17Score(contactAttempt)) {
            problems.add("CONTAC_17");
        }
        if (rule18Attempts(contactAttempt)) {
            problems.add("CONTAC_18");
        }
        if (rule19FeeAmount(contactAttempt)) {
            problems.add("CONTAC_19");
        }
        if (rule20Term(contactAttempt)) {
            problems.add("CONTAC_20");
        }
        if (rule21RatePercent(contactAttempt)) {
            problems.add("CONTAC_21");
        }
        if (rule22LimitAmount(contactAttempt)) {
            problems.add("CONTAC_22");
        }
        if (rule23Priority(contactAttempt)) {
            problems.add("CONTAC_23");
        }
        if (rule24Amount(contactAttempt)) {
            problems.add("CONTAC_24");
        }
        if (rule25Score(contactAttempt)) {
            problems.add("CONTAC_25");
        }
        if (rule26Attempts(contactAttempt)) {
            problems.add("CONTAC_26");
        }
        if (rule27FeeAmount(contactAttempt)) {
            problems.add("CONTAC_27");
        }
        if (rule28Term(contactAttempt)) {
            problems.add("CONTAC_28");
        }
        if (rule29RatePercent(contactAttempt)) {
            problems.add("CONTAC_29");
        }
        if (rule30LimitAmount(contactAttempt)) {
            problems.add("CONTAC_30");
        }
        if (rule31Priority(contactAttempt)) {
            problems.add("CONTAC_31");
        }
        if (rule32Amount(contactAttempt)) {
            problems.add("CONTAC_32");
        }
        if (rule33Score(contactAttempt)) {
            problems.add("CONTAC_33");
        }
        if (rule34Attempts(contactAttempt)) {
            problems.add("CONTAC_34");
        }
        if (rule35FeeAmount(contactAttempt)) {
            problems.add("CONTAC_35");
        }
        if (rule36Term(contactAttempt)) {
            problems.add("CONTAC_36");
        }
        if (rule37RatePercent(contactAttempt)) {
            problems.add("CONTAC_37");
        }
        if (rule38LimitAmount(contactAttempt)) {
            problems.add("CONTAC_38");
        }
        if (rule39Priority(contactAttempt)) {
            problems.add("CONTAC_39");
        }
        if (rule40Amount(contactAttempt)) {
            problems.add("CONTAC_40");
        }
        if (rule41Score(contactAttempt)) {
            problems.add("CONTAC_41");
        }
        if (rule42Attempts(contactAttempt)) {
            problems.add("CONTAC_42");
        }
        if (rule43FeeAmount(contactAttempt)) {
            problems.add("CONTAC_43");
        }
        if (rule44Term(contactAttempt)) {
            problems.add("CONTAC_44");
        }
        if (rule45RatePercent(contactAttempt)) {
            problems.add("CONTAC_45");
        }
        if (rule46LimitAmount(contactAttempt)) {
            problems.add("CONTAC_46");
        }
        if (rule47Priority(contactAttempt)) {
            problems.add("CONTAC_47");
        }
        if (rule48Amount(contactAttempt)) {
            problems.add("CONTAC_48");
        }
        if (rule49Score(contactAttempt)) {
            problems.add("CONTAC_49");
        }
        if (rule50Attempts(contactAttempt)) {
            problems.add("CONTAC_50");
        }
        if (rule51FeeAmount(contactAttempt)) {
            problems.add("CONTAC_51");
        }
        if (rule52Term(contactAttempt)) {
            problems.add("CONTAC_52");
        }
        if (rule53RatePercent(contactAttempt)) {
            problems.add("CONTAC_53");
        }
        if (rule54LimitAmount(contactAttempt)) {
            problems.add("CONTAC_54");
        }
        if (rule55Priority(contactAttempt)) {
            problems.add("CONTAC_55");
        }
        if (rule56Amount(contactAttempt)) {
            problems.add("CONTAC_56");
        }
        if (rule57Score(contactAttempt)) {
            problems.add("CONTAC_57");
        }
        if (rule58Attempts(contactAttempt)) {
            problems.add("CONTAC_58");
        }
        if (rule59FeeAmount(contactAttempt)) {
            problems.add("CONTAC_59");
        }
        if (rule60Term(contactAttempt)) {
            problems.add("CONTAC_60");
        }
        if (rule61RatePercent(contactAttempt)) {
            problems.add("CONTAC_61");
        }
        if (rule62LimitAmount(contactAttempt)) {
            problems.add("CONTAC_62");
        }
        if (rule63Priority(contactAttempt)) {
            problems.add("CONTAC_63");
        }
        if (rule64Amount(contactAttempt)) {
            problems.add("CONTAC_64");
        }
        if (rule65Score(contactAttempt)) {
            problems.add("CONTAC_65");
        }
        if (rule66Attempts(contactAttempt)) {
            problems.add("CONTAC_66");
        }
        if (rule67FeeAmount(contactAttempt)) {
            problems.add("CONTAC_67");
        }
        if (rule68Term(contactAttempt)) {
            problems.add("CONTAC_68");
        }
        if (rule69RatePercent(contactAttempt)) {
            problems.add("CONTAC_69");
        }
        if (rule70LimitAmount(contactAttempt)) {
            problems.add("CONTAC_70");
        }
        if (rule71Priority(contactAttempt)) {
            problems.add("CONTAC_71");
        }
        if (rule72Amount(contactAttempt)) {
            problems.add("CONTAC_72");
        }
        if (rule73Score(contactAttempt)) {
            problems.add("CONTAC_73");
        }
        if (rule74Attempts(contactAttempt)) {
            problems.add("CONTAC_74");
        }
        if (rule75FeeAmount(contactAttempt)) {
            problems.add("CONTAC_75");
        }
        if (rule76Term(contactAttempt)) {
            problems.add("CONTAC_76");
        }
        if (rule77RatePercent(contactAttempt)) {
            problems.add("CONTAC_77");
        }
        if (rule78LimitAmount(contactAttempt)) {
            problems.add("CONTAC_78");
        }
        if (rule79Priority(contactAttempt)) {
            problems.add("CONTAC_79");
        }
        if (rule80Amount(contactAttempt)) {
            problems.add("CONTAC_80");
        }
        if (rule81Score(contactAttempt)) {
            problems.add("CONTAC_81");
        }
        if (rule82Attempts(contactAttempt)) {
            problems.add("CONTAC_82");
        }
        if (rule83FeeAmount(contactAttempt)) {
            problems.add("CONTAC_83");
        }
        if (rule84Term(contactAttempt)) {
            problems.add("CONTAC_84");
        }
        if (rule85RatePercent(contactAttempt)) {
            problems.add("CONTAC_85");
        }
        if (rule86LimitAmount(contactAttempt)) {
            problems.add("CONTAC_86");
        }
        if (rule87Priority(contactAttempt)) {
            problems.add("CONTAC_87");
        }
        if (rule88Amount(contactAttempt)) {
            problems.add("CONTAC_88");
        }
        if (rule89Score(contactAttempt)) {
            problems.add("CONTAC_89");
        }
        if (rule90Attempts(contactAttempt)) {
            problems.add("CONTAC_90");
        }
        if (rule91FeeAmount(contactAttempt)) {
            problems.add("CONTAC_91");
        }
        if (rule92Term(contactAttempt)) {
            problems.add("CONTAC_92");
        }
        if (rule93RatePercent(contactAttempt)) {
            problems.add("CONTAC_93");
        }
        if (rule94LimitAmount(contactAttempt)) {
            problems.add("CONTAC_94");
        }
        if (rule95Priority(contactAttempt)) {
            problems.add("CONTAC_95");
        }
        if (rule96Amount(contactAttempt)) {
            problems.add("CONTAC_96");
        }
        if (rule97Score(contactAttempt)) {
            problems.add("CONTAC_97");
        }
        if (rule98Attempts(contactAttempt)) {
            problems.add("CONTAC_98");
        }
        return problems;
    }

    /** CONTAC_01: score > 34. */
    boolean rule1Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 34;
    }

    /** CONTAC_02: attempts > 16. */
    boolean rule2Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 16;
    }

    /** CONTAC_03: feeAmount > 5000. */
    boolean rule3FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_04: term >= 39. */
    boolean rule4Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 39;
    }

    /** CONTAC_05: ratePercent >= 22.31. */
    boolean rule5RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("22.31")) >= 0;
    }

    /** CONTAC_06: limitAmount > 10000. */
    boolean rule6LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_07: priority < 16. */
    boolean rule7Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 16;
    }

    /** CONTAC_08: amount < 250. */
    boolean rule8Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTAC_09: score < 31. */
    boolean rule9Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 31;
    }

    /** CONTAC_10: attempts > 39. */
    boolean rule10Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 39;
    }

    /** CONTAC_11: feeAmount > 25000. */
    boolean rule11FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTAC_12: term > 8. */
    boolean rule12Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 8;
    }

    /** CONTAC_13: ratePercent >= 26.16. */
    boolean rule13RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("26.16")) >= 0;
    }

    /** CONTAC_14: limitAmount < 2500. */
    boolean rule14LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTAC_15: priority > 23. */
    boolean rule15Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 23;
    }

    /** CONTAC_16: amount > 1000. */
    boolean rule16Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONTAC_17: score < 38. */
    boolean rule17Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 38;
    }

    /** CONTAC_18: attempts >= 18. */
    boolean rule18Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 18;
    }

    /** CONTAC_19: feeAmount > 1000. */
    boolean rule19FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONTAC_20: term >= 32. */
    boolean rule20Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 32;
    }

    /** CONTAC_21: ratePercent >= 6.42. */
    boolean rule21RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("6.42")) >= 0;
    }

    /** CONTAC_22: limitAmount > 10000. */
    boolean rule22LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_23: priority < 18. */
    boolean rule23Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 18;
    }

    /** CONTAC_24: amount >= 500. */
    boolean rule24Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTAC_25: score > 12. */
    boolean rule25Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 12;
    }

    /** CONTAC_26: attempts >= 16. */
    boolean rule26Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 16;
    }

    /** CONTAC_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_28: term >= 9. */
    boolean rule28Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 9;
    }

    /** CONTAC_29: ratePercent >= 16.31. */
    boolean rule29RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("16.31")) >= 0;
    }

    /** CONTAC_30: limitAmount > 2500. */
    boolean rule30LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_31: priority >= 15. */
    boolean rule31Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 15;
    }

    /** CONTAC_32: amount < 500. */
    boolean rule32Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTAC_33: score >= 8. */
    boolean rule33Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 8;
    }

    /** CONTAC_34: attempts < 14. */
    boolean rule34Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 14;
    }

    /** CONTAC_35: feeAmount >= 25000. */
    boolean rule35FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONTAC_36: term < 16. */
    boolean rule36Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 16;
    }

    /** CONTAC_37: ratePercent > 0.98. */
    boolean rule37RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("0.98")) > 0;
    }

    /** CONTAC_38: limitAmount >= 250. */
    boolean rule38LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTAC_39: priority >= 37. */
    boolean rule39Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 37;
    }

    /** CONTAC_40: amount >= 25000. */
    boolean rule40Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONTAC_41: score >= 20. */
    boolean rule41Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 20;
    }

    /** CONTAC_42: attempts > 35. */
    boolean rule42Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 35;
    }

    /** CONTAC_43: feeAmount > 250. */
    boolean rule43FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_44: term >= 20. */
    boolean rule44Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 20;
    }

    /** CONTAC_45: ratePercent >= 3.31. */
    boolean rule45RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("3.31")) >= 0;
    }

    /** CONTAC_46: limitAmount > 5000. */
    boolean rule46LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_47: priority > 4. */
    boolean rule47Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 4;
    }

    /** CONTAC_48: amount < 2500. */
    boolean rule48Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTAC_49: score < 10. */
    boolean rule49Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 10;
    }

    /** CONTAC_50: attempts < 22. */
    boolean rule50Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 22;
    }

    /** CONTAC_51: feeAmount > 500. */
    boolean rule51FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONTAC_52: term < 38. */
    boolean rule52Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 38;
    }

    /** CONTAC_53: ratePercent > 10.01. */
    boolean rule53RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("10.01")) > 0;
    }

    /** CONTAC_54: limitAmount > 25000. */
    boolean rule54LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTAC_55: priority >= 22. */
    boolean rule55Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 22;
    }

    /** CONTAC_56: amount >= 5000. */
    boolean rule56Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTAC_57: score >= 37. */
    boolean rule57Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 37;
    }

    /** CONTAC_58: attempts < 18. */
    boolean rule58Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 18;
    }

    /** CONTAC_59: feeAmount >= 10000. */
    boolean rule59FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_60: term < 7. */
    boolean rule60Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 7;
    }

    /** CONTAC_61: ratePercent > 14.01. */
    boolean rule61RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("14.01")) > 0;
    }

    /** CONTAC_62: limitAmount > 5000. */
    boolean rule62LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_63: priority > 40. */
    boolean rule63Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 40;
    }

    /** CONTAC_64: amount >= 10000. */
    boolean rule64Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_65: score >= 19. */
    boolean rule65Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 19;
    }

    /** CONTAC_66: attempts < 31. */
    boolean rule66Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 31;
    }

    /** CONTAC_67: feeAmount >= 10000. */
    boolean rule67FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_68: term >= 35. */
    boolean rule68Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 35;
    }

    /** CONTAC_69: ratePercent >= 2.14. */
    boolean rule69RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("2.14")) >= 0;
    }

    /** CONTAC_70: limitAmount > 1000. */
    boolean rule70LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONTAC_71: priority >= 15. */
    boolean rule71Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 15;
    }

    /** CONTAC_72: amount < 250. */
    boolean rule72Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTAC_73: score > 2. */
    boolean rule73Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 2;
    }

    /** CONTAC_74: attempts >= 12. */
    boolean rule74Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 12;
    }

    /** CONTAC_75: feeAmount < 5000. */
    boolean rule75FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTAC_76: term > 18. */
    boolean rule76Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 18;
    }

    /** CONTAC_77: ratePercent > 2.57. */
    boolean rule77RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("2.57")) > 0;
    }

    /** CONTAC_78: limitAmount > 2500. */
    boolean rule78LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_79: priority >= 22. */
    boolean rule79Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 22;
    }

    /** CONTAC_80: amount >= 10000. */
    boolean rule80Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_81: score > 6. */
    boolean rule81Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 6;
    }

    /** CONTAC_82: attempts > 29. */
    boolean rule82Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 29;
    }

    /** CONTAC_83: feeAmount >= 1000. */
    boolean rule83FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTAC_84: term < 10. */
    boolean rule84Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 10;
    }

    /** CONTAC_85: ratePercent < 27.79. */
    boolean rule85RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("27.79")) < 0;
    }

    /** CONTAC_86: limitAmount > 250. */
    boolean rule86LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_87: priority > 11. */
    boolean rule87Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 11;
    }

    /** CONTAC_88: amount < 500. */
    boolean rule88Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTAC_89: score >= 16. */
    boolean rule89Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 16;
    }

    /** CONTAC_90: attempts >= 28. */
    boolean rule90Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 28;
    }

    /** CONTAC_91: feeAmount >= 10000. */
    boolean rule91FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_92: term >= 11. */
    boolean rule92Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 11;
    }

    /** CONTAC_93: ratePercent >= 1.01. */
    boolean rule93RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("1.01")) >= 0;
    }

    /** CONTAC_94: limitAmount < 1000. */
    boolean rule94LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTAC_95: priority < 4. */
    boolean rule95Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 4;
    }

    /** CONTAC_96: amount < 500. */
    boolean rule96Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTAC_97: score >= 27. */
    boolean rule97Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 27;
    }

    /** CONTAC_98: attempts > 9. */
    boolean rule98Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 9;
    }
}
