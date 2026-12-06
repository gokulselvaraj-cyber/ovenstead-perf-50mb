package com.ovenstead.collections.admin2.service;

import com.ovenstead.collections.admin2.domain.ContactAttempt;
import com.ovenstead.collections.admin2.repository.ContactAttemptRepository;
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
        if (rule1FeeAmount(contactAttempt)) {
            problems.add("CONTAC_01");
        }
        if (rule2Priority(contactAttempt)) {
            problems.add("CONTAC_02");
        }
        if (rule3LimitAmount(contactAttempt)) {
            problems.add("CONTAC_03");
        }
        if (rule4Attempts(contactAttempt)) {
            problems.add("CONTAC_04");
        }
        if (rule5Amount(contactAttempt)) {
            problems.add("CONTAC_05");
        }
        if (rule6Term(contactAttempt)) {
            problems.add("CONTAC_06");
        }
        if (rule7RatePercent(contactAttempt)) {
            problems.add("CONTAC_07");
        }
        if (rule8Score(contactAttempt)) {
            problems.add("CONTAC_08");
        }
        if (rule9FeeAmount(contactAttempt)) {
            problems.add("CONTAC_09");
        }
        if (rule10Priority(contactAttempt)) {
            problems.add("CONTAC_10");
        }
        if (rule11LimitAmount(contactAttempt)) {
            problems.add("CONTAC_11");
        }
        if (rule12Attempts(contactAttempt)) {
            problems.add("CONTAC_12");
        }
        if (rule13Amount(contactAttempt)) {
            problems.add("CONTAC_13");
        }
        if (rule14Term(contactAttempt)) {
            problems.add("CONTAC_14");
        }
        if (rule15RatePercent(contactAttempt)) {
            problems.add("CONTAC_15");
        }
        if (rule16Score(contactAttempt)) {
            problems.add("CONTAC_16");
        }
        if (rule17FeeAmount(contactAttempt)) {
            problems.add("CONTAC_17");
        }
        if (rule18Priority(contactAttempt)) {
            problems.add("CONTAC_18");
        }
        if (rule19LimitAmount(contactAttempt)) {
            problems.add("CONTAC_19");
        }
        if (rule20Attempts(contactAttempt)) {
            problems.add("CONTAC_20");
        }
        if (rule21Amount(contactAttempt)) {
            problems.add("CONTAC_21");
        }
        if (rule22Term(contactAttempt)) {
            problems.add("CONTAC_22");
        }
        if (rule23RatePercent(contactAttempt)) {
            problems.add("CONTAC_23");
        }
        if (rule24Score(contactAttempt)) {
            problems.add("CONTAC_24");
        }
        if (rule25FeeAmount(contactAttempt)) {
            problems.add("CONTAC_25");
        }
        if (rule26Priority(contactAttempt)) {
            problems.add("CONTAC_26");
        }
        if (rule27LimitAmount(contactAttempt)) {
            problems.add("CONTAC_27");
        }
        if (rule28Attempts(contactAttempt)) {
            problems.add("CONTAC_28");
        }
        if (rule29Amount(contactAttempt)) {
            problems.add("CONTAC_29");
        }
        if (rule30Term(contactAttempt)) {
            problems.add("CONTAC_30");
        }
        if (rule31RatePercent(contactAttempt)) {
            problems.add("CONTAC_31");
        }
        if (rule32Score(contactAttempt)) {
            problems.add("CONTAC_32");
        }
        if (rule33FeeAmount(contactAttempt)) {
            problems.add("CONTAC_33");
        }
        if (rule34Priority(contactAttempt)) {
            problems.add("CONTAC_34");
        }
        if (rule35LimitAmount(contactAttempt)) {
            problems.add("CONTAC_35");
        }
        if (rule36Attempts(contactAttempt)) {
            problems.add("CONTAC_36");
        }
        if (rule37Amount(contactAttempt)) {
            problems.add("CONTAC_37");
        }
        if (rule38Term(contactAttempt)) {
            problems.add("CONTAC_38");
        }
        if (rule39RatePercent(contactAttempt)) {
            problems.add("CONTAC_39");
        }
        if (rule40Score(contactAttempt)) {
            problems.add("CONTAC_40");
        }
        if (rule41FeeAmount(contactAttempt)) {
            problems.add("CONTAC_41");
        }
        if (rule42Priority(contactAttempt)) {
            problems.add("CONTAC_42");
        }
        if (rule43LimitAmount(contactAttempt)) {
            problems.add("CONTAC_43");
        }
        if (rule44Attempts(contactAttempt)) {
            problems.add("CONTAC_44");
        }
        if (rule45Amount(contactAttempt)) {
            problems.add("CONTAC_45");
        }
        if (rule46Term(contactAttempt)) {
            problems.add("CONTAC_46");
        }
        if (rule47RatePercent(contactAttempt)) {
            problems.add("CONTAC_47");
        }
        if (rule48Score(contactAttempt)) {
            problems.add("CONTAC_48");
        }
        if (rule49FeeAmount(contactAttempt)) {
            problems.add("CONTAC_49");
        }
        if (rule50Priority(contactAttempt)) {
            problems.add("CONTAC_50");
        }
        if (rule51LimitAmount(contactAttempt)) {
            problems.add("CONTAC_51");
        }
        if (rule52Attempts(contactAttempt)) {
            problems.add("CONTAC_52");
        }
        if (rule53Amount(contactAttempt)) {
            problems.add("CONTAC_53");
        }
        if (rule54Term(contactAttempt)) {
            problems.add("CONTAC_54");
        }
        if (rule55RatePercent(contactAttempt)) {
            problems.add("CONTAC_55");
        }
        if (rule56Score(contactAttempt)) {
            problems.add("CONTAC_56");
        }
        if (rule57FeeAmount(contactAttempt)) {
            problems.add("CONTAC_57");
        }
        if (rule58Priority(contactAttempt)) {
            problems.add("CONTAC_58");
        }
        if (rule59LimitAmount(contactAttempt)) {
            problems.add("CONTAC_59");
        }
        if (rule60Attempts(contactAttempt)) {
            problems.add("CONTAC_60");
        }
        if (rule61Amount(contactAttempt)) {
            problems.add("CONTAC_61");
        }
        if (rule62Term(contactAttempt)) {
            problems.add("CONTAC_62");
        }
        if (rule63RatePercent(contactAttempt)) {
            problems.add("CONTAC_63");
        }
        if (rule64Score(contactAttempt)) {
            problems.add("CONTAC_64");
        }
        if (rule65FeeAmount(contactAttempt)) {
            problems.add("CONTAC_65");
        }
        if (rule66Priority(contactAttempt)) {
            problems.add("CONTAC_66");
        }
        if (rule67LimitAmount(contactAttempt)) {
            problems.add("CONTAC_67");
        }
        if (rule68Attempts(contactAttempt)) {
            problems.add("CONTAC_68");
        }
        if (rule69Amount(contactAttempt)) {
            problems.add("CONTAC_69");
        }
        if (rule70Term(contactAttempt)) {
            problems.add("CONTAC_70");
        }
        if (rule71RatePercent(contactAttempt)) {
            problems.add("CONTAC_71");
        }
        if (rule72Score(contactAttempt)) {
            problems.add("CONTAC_72");
        }
        if (rule73FeeAmount(contactAttempt)) {
            problems.add("CONTAC_73");
        }
        if (rule74Priority(contactAttempt)) {
            problems.add("CONTAC_74");
        }
        if (rule75LimitAmount(contactAttempt)) {
            problems.add("CONTAC_75");
        }
        if (rule76Attempts(contactAttempt)) {
            problems.add("CONTAC_76");
        }
        if (rule77Amount(contactAttempt)) {
            problems.add("CONTAC_77");
        }
        if (rule78Term(contactAttempt)) {
            problems.add("CONTAC_78");
        }
        if (rule79RatePercent(contactAttempt)) {
            problems.add("CONTAC_79");
        }
        if (rule80Score(contactAttempt)) {
            problems.add("CONTAC_80");
        }
        if (rule81FeeAmount(contactAttempt)) {
            problems.add("CONTAC_81");
        }
        if (rule82Priority(contactAttempt)) {
            problems.add("CONTAC_82");
        }
        if (rule83LimitAmount(contactAttempt)) {
            problems.add("CONTAC_83");
        }
        if (rule84Attempts(contactAttempt)) {
            problems.add("CONTAC_84");
        }
        if (rule85Amount(contactAttempt)) {
            problems.add("CONTAC_85");
        }
        if (rule86Term(contactAttempt)) {
            problems.add("CONTAC_86");
        }
        if (rule87RatePercent(contactAttempt)) {
            problems.add("CONTAC_87");
        }
        if (rule88Score(contactAttempt)) {
            problems.add("CONTAC_88");
        }
        if (rule89FeeAmount(contactAttempt)) {
            problems.add("CONTAC_89");
        }
        if (rule90Priority(contactAttempt)) {
            problems.add("CONTAC_90");
        }
        if (rule91LimitAmount(contactAttempt)) {
            problems.add("CONTAC_91");
        }
        if (rule92Attempts(contactAttempt)) {
            problems.add("CONTAC_92");
        }
        if (rule93Amount(contactAttempt)) {
            problems.add("CONTAC_93");
        }
        if (rule94Term(contactAttempt)) {
            problems.add("CONTAC_94");
        }
        if (rule95RatePercent(contactAttempt)) {
            problems.add("CONTAC_95");
        }
        if (rule96Score(contactAttempt)) {
            problems.add("CONTAC_96");
        }
        if (rule97FeeAmount(contactAttempt)) {
            problems.add("CONTAC_97");
        }
        return problems;
    }

    /** CONTAC_01: feeAmount >= 500. */
    boolean rule1FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTAC_02: priority >= 20. */
    boolean rule2Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 20;
    }

    /** CONTAC_03: limitAmount > 500. */
    boolean rule3LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONTAC_04: attempts >= 5. */
    boolean rule4Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 5;
    }

    /** CONTAC_05: amount >= 2500. */
    boolean rule5Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTAC_06: term < 10. */
    boolean rule6Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 10;
    }

    /** CONTAC_07: ratePercent >= 6.69. */
    boolean rule7RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("6.69")) >= 0;
    }

    /** CONTAC_08: score > 31. */
    boolean rule8Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 31;
    }

    /** CONTAC_09: feeAmount >= 10000. */
    boolean rule9FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_10: priority >= 29. */
    boolean rule10Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 29;
    }

    /** CONTAC_11: limitAmount < 500. */
    boolean rule11LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONTAC_12: attempts >= 17. */
    boolean rule12Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 17;
    }

    /** CONTAC_13: amount > 2500. */
    boolean rule13Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONTAC_14: term >= 29. */
    boolean rule14Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 29;
    }

    /** CONTAC_15: ratePercent >= 26.03. */
    boolean rule15RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("26.03")) >= 0;
    }

    /** CONTAC_16: score < 16. */
    boolean rule16Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 16;
    }

    /** CONTAC_17: feeAmount < 5000. */
    boolean rule17FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTAC_18: priority >= 5. */
    boolean rule18Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 5;
    }

    /** CONTAC_19: limitAmount < 1000. */
    boolean rule19LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTAC_20: attempts < 7. */
    boolean rule20Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 7;
    }

    /** CONTAC_21: amount >= 5000. */
    boolean rule21Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONTAC_22: term < 26. */
    boolean rule22Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 26;
    }

    /** CONTAC_23: ratePercent > 20.38. */
    boolean rule23RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("20.38")) > 0;
    }

    /** CONTAC_24: score > 10. */
    boolean rule24Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 10;
    }

    /** CONTAC_25: feeAmount < 1000. */
    boolean rule25FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONTAC_26: priority > 31. */
    boolean rule26Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 31;
    }

    /** CONTAC_27: limitAmount < 10000. */
    boolean rule27LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONTAC_28: attempts < 35. */
    boolean rule28Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 35;
    }

    /** CONTAC_29: amount < 25000. */
    boolean rule29Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONTAC_30: term < 33. */
    boolean rule30Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() < 33;
    }

    /** CONTAC_31: ratePercent < 9.03. */
    boolean rule31RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("9.03")) < 0;
    }

    /** CONTAC_32: score >= 37. */
    boolean rule32Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 37;
    }

    /** CONTAC_33: feeAmount > 250. */
    boolean rule33FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_34: priority >= 14. */
    boolean rule34Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 14;
    }

    /** CONTAC_35: limitAmount > 5000. */
    boolean rule35LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_36: attempts >= 38. */
    boolean rule36Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 38;
    }

    /** CONTAC_37: amount >= 2500. */
    boolean rule37Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONTAC_38: term >= 3. */
    boolean rule38Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 3;
    }

    /** CONTAC_39: ratePercent >= 23.03. */
    boolean rule39RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("23.03")) >= 0;
    }

    /** CONTAC_40: score >= 35. */
    boolean rule40Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 35;
    }

    /** CONTAC_41: feeAmount < 5000. */
    boolean rule41FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTAC_42: priority < 9. */
    boolean rule42Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 9;
    }

    /** CONTAC_43: limitAmount > 25000. */
    boolean rule43LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTAC_44: attempts < 16. */
    boolean rule44Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 16;
    }

    /** CONTAC_45: amount < 2500. */
    boolean rule45Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONTAC_46: term > 13. */
    boolean rule46Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 13;
    }

    /** CONTAC_47: ratePercent >= 19.21. */
    boolean rule47RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("19.21")) >= 0;
    }

    /** CONTAC_48: score > 15. */
    boolean rule48Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 15;
    }

    /** CONTAC_49: feeAmount > 5000. */
    boolean rule49FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONTAC_50: priority > 9. */
    boolean rule50Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 9;
    }

    /** CONTAC_51: limitAmount >= 500. */
    boolean rule51LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTAC_52: attempts > 30. */
    boolean rule52Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 30;
    }

    /** CONTAC_53: amount >= 250. */
    boolean rule53Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTAC_54: term >= 35. */
    boolean rule54Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 35;
    }

    /** CONTAC_55: ratePercent >= 4.45. */
    boolean rule55RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("4.45")) >= 0;
    }

    /** CONTAC_56: score < 15. */
    boolean rule56Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() < 15;
    }

    /** CONTAC_57: feeAmount < 250. */
    boolean rule57FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONTAC_58: priority > 14. */
    boolean rule58Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() > 14;
    }

    /** CONTAC_59: limitAmount > 1000. */
    boolean rule59LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONTAC_60: attempts > 25. */
    boolean rule60Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 25;
    }

    /** CONTAC_61: amount > 25000. */
    boolean rule61Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTAC_62: term >= 10. */
    boolean rule62Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 10;
    }

    /** CONTAC_63: ratePercent >= 5.16. */
    boolean rule63RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("5.16")) >= 0;
    }

    /** CONTAC_64: score >= 20. */
    boolean rule64Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() >= 20;
    }

    /** CONTAC_65: feeAmount > 250. */
    boolean rule65FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONTAC_66: priority >= 34. */
    boolean rule66Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 34;
    }

    /** CONTAC_67: limitAmount >= 500. */
    boolean rule67LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTAC_68: attempts >= 7. */
    boolean rule68Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 7;
    }

    /** CONTAC_69: amount >= 250. */
    boolean rule69Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONTAC_70: term > 7. */
    boolean rule70Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 7;
    }

    /** CONTAC_71: ratePercent < 24.46. */
    boolean rule71RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("24.46")) < 0;
    }

    /** CONTAC_72: score > 5. */
    boolean rule72Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 5;
    }

    /** CONTAC_73: feeAmount >= 500. */
    boolean rule73FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONTAC_74: priority < 4. */
    boolean rule74Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 4;
    }

    /** CONTAC_75: limitAmount >= 1000. */
    boolean rule75LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTAC_76: attempts < 31. */
    boolean rule76Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() < 31;
    }

    /** CONTAC_77: amount > 10000. */
    boolean rule77Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_78: term > 4. */
    boolean rule78Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 4;
    }

    /** CONTAC_79: ratePercent < 15.61. */
    boolean rule79RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("15.61")) < 0;
    }

    /** CONTAC_80: score > 36. */
    boolean rule80Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 36;
    }

    /** CONTAC_81: feeAmount > 25000. */
    boolean rule81FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONTAC_82: priority >= 35. */
    boolean rule82Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() >= 35;
    }

    /** CONTAC_83: limitAmount < 5000. */
    boolean rule83LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONTAC_84: attempts >= 36. */
    boolean rule84Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() >= 36;
    }

    /** CONTAC_85: amount >= 25000. */
    boolean rule85Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONTAC_86: term >= 19. */
    boolean rule86Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() >= 19;
    }

    /** CONTAC_87: ratePercent >= 8.85. */
    boolean rule87RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("8.85")) >= 0;
    }

    /** CONTAC_88: score > 3. */
    boolean rule88Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 3;
    }

    /** CONTAC_89: feeAmount > 10000. */
    boolean rule89FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONTAC_90: priority < 3. */
    boolean rule90Priority(ContactAttempt contactAttempt) {
        return contactAttempt.getPriority() < 3;
    }

    /** CONTAC_91: limitAmount >= 10000. */
    boolean rule91LimitAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getLimitAmount() != null && contactAttempt.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONTAC_92: attempts > 26. */
    boolean rule92Attempts(ContactAttempt contactAttempt) {
        return contactAttempt.getAttempts() > 26;
    }

    /** CONTAC_93: amount >= 1000. */
    boolean rule93Amount(ContactAttempt contactAttempt) {
        return contactAttempt.getAmount() != null && contactAttempt.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONTAC_94: term > 23. */
    boolean rule94Term(ContactAttempt contactAttempt) {
        return contactAttempt.getTerm() > 23;
    }

    /** CONTAC_95: ratePercent > 6.79. */
    boolean rule95RatePercent(ContactAttempt contactAttempt) {
        return contactAttempt.getRatePercent() != null && contactAttempt.getRatePercent().compareTo(new BigDecimal("6.79")) > 0;
    }

    /** CONTAC_96: score > 15. */
    boolean rule96Score(ContactAttempt contactAttempt) {
        return contactAttempt.getScore() > 15;
    }

    /** CONTAC_97: feeAmount > 500. */
    boolean rule97FeeAmount(ContactAttempt contactAttempt) {
        return contactAttempt.getFeeAmount() != null && contactAttempt.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }
}
