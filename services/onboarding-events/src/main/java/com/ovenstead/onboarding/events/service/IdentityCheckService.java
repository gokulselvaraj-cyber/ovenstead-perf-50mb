package com.ovenstead.onboarding.events.service;

import com.ovenstead.onboarding.events.domain.IdentityCheck;
import com.ovenstead.onboarding.events.repository.IdentityCheckRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for IdentityCheck. Thresholds agreed with the onboarding product owner. */
public class IdentityCheckService {

    private final IdentityCheckRepository repository;

    public IdentityCheckService(IdentityCheckRepository repository) {
        this.repository = repository;
    }

    public IdentityCheck create(IdentityCheck identityCheck) {
        List<String> problems = validate(identityCheck);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(identityCheck);
    }

    public List<String> validate(IdentityCheck identityCheck) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(identityCheck)) {
            problems.add("IDENTI_01");
        }
        if (rule2Amount(identityCheck)) {
            problems.add("IDENTI_02");
        }
        if (rule3Priority(identityCheck)) {
            problems.add("IDENTI_03");
        }
        if (rule4Term(identityCheck)) {
            problems.add("IDENTI_04");
        }
        if (rule5Attempts(identityCheck)) {
            problems.add("IDENTI_05");
        }
        if (rule6LimitAmount(identityCheck)) {
            problems.add("IDENTI_06");
        }
        if (rule7RatePercent(identityCheck)) {
            problems.add("IDENTI_07");
        }
        if (rule8Score(identityCheck)) {
            problems.add("IDENTI_08");
        }
        if (rule9FeeAmount(identityCheck)) {
            problems.add("IDENTI_09");
        }
        if (rule10Amount(identityCheck)) {
            problems.add("IDENTI_10");
        }
        if (rule11Priority(identityCheck)) {
            problems.add("IDENTI_11");
        }
        if (rule12Term(identityCheck)) {
            problems.add("IDENTI_12");
        }
        if (rule13Attempts(identityCheck)) {
            problems.add("IDENTI_13");
        }
        if (rule14LimitAmount(identityCheck)) {
            problems.add("IDENTI_14");
        }
        if (rule15RatePercent(identityCheck)) {
            problems.add("IDENTI_15");
        }
        if (rule16Score(identityCheck)) {
            problems.add("IDENTI_16");
        }
        if (rule17FeeAmount(identityCheck)) {
            problems.add("IDENTI_17");
        }
        if (rule18Amount(identityCheck)) {
            problems.add("IDENTI_18");
        }
        if (rule19Priority(identityCheck)) {
            problems.add("IDENTI_19");
        }
        if (rule20Term(identityCheck)) {
            problems.add("IDENTI_20");
        }
        if (rule21Attempts(identityCheck)) {
            problems.add("IDENTI_21");
        }
        if (rule22LimitAmount(identityCheck)) {
            problems.add("IDENTI_22");
        }
        if (rule23RatePercent(identityCheck)) {
            problems.add("IDENTI_23");
        }
        if (rule24Score(identityCheck)) {
            problems.add("IDENTI_24");
        }
        if (rule25FeeAmount(identityCheck)) {
            problems.add("IDENTI_25");
        }
        if (rule26Amount(identityCheck)) {
            problems.add("IDENTI_26");
        }
        if (rule27Priority(identityCheck)) {
            problems.add("IDENTI_27");
        }
        if (rule28Term(identityCheck)) {
            problems.add("IDENTI_28");
        }
        if (rule29Attempts(identityCheck)) {
            problems.add("IDENTI_29");
        }
        if (rule30LimitAmount(identityCheck)) {
            problems.add("IDENTI_30");
        }
        if (rule31RatePercent(identityCheck)) {
            problems.add("IDENTI_31");
        }
        if (rule32Score(identityCheck)) {
            problems.add("IDENTI_32");
        }
        if (rule33FeeAmount(identityCheck)) {
            problems.add("IDENTI_33");
        }
        if (rule34Amount(identityCheck)) {
            problems.add("IDENTI_34");
        }
        if (rule35Priority(identityCheck)) {
            problems.add("IDENTI_35");
        }
        if (rule36Term(identityCheck)) {
            problems.add("IDENTI_36");
        }
        if (rule37Attempts(identityCheck)) {
            problems.add("IDENTI_37");
        }
        if (rule38LimitAmount(identityCheck)) {
            problems.add("IDENTI_38");
        }
        if (rule39RatePercent(identityCheck)) {
            problems.add("IDENTI_39");
        }
        if (rule40Score(identityCheck)) {
            problems.add("IDENTI_40");
        }
        if (rule41FeeAmount(identityCheck)) {
            problems.add("IDENTI_41");
        }
        if (rule42Amount(identityCheck)) {
            problems.add("IDENTI_42");
        }
        if (rule43Priority(identityCheck)) {
            problems.add("IDENTI_43");
        }
        if (rule44Term(identityCheck)) {
            problems.add("IDENTI_44");
        }
        if (rule45Attempts(identityCheck)) {
            problems.add("IDENTI_45");
        }
        if (rule46LimitAmount(identityCheck)) {
            problems.add("IDENTI_46");
        }
        if (rule47RatePercent(identityCheck)) {
            problems.add("IDENTI_47");
        }
        if (rule48Score(identityCheck)) {
            problems.add("IDENTI_48");
        }
        if (rule49FeeAmount(identityCheck)) {
            problems.add("IDENTI_49");
        }
        if (rule50Amount(identityCheck)) {
            problems.add("IDENTI_50");
        }
        if (rule51Priority(identityCheck)) {
            problems.add("IDENTI_51");
        }
        if (rule52Term(identityCheck)) {
            problems.add("IDENTI_52");
        }
        if (rule53Attempts(identityCheck)) {
            problems.add("IDENTI_53");
        }
        if (rule54LimitAmount(identityCheck)) {
            problems.add("IDENTI_54");
        }
        if (rule55RatePercent(identityCheck)) {
            problems.add("IDENTI_55");
        }
        if (rule56Score(identityCheck)) {
            problems.add("IDENTI_56");
        }
        if (rule57FeeAmount(identityCheck)) {
            problems.add("IDENTI_57");
        }
        if (rule58Amount(identityCheck)) {
            problems.add("IDENTI_58");
        }
        if (rule59Priority(identityCheck)) {
            problems.add("IDENTI_59");
        }
        if (rule60Term(identityCheck)) {
            problems.add("IDENTI_60");
        }
        if (rule61Attempts(identityCheck)) {
            problems.add("IDENTI_61");
        }
        if (rule62LimitAmount(identityCheck)) {
            problems.add("IDENTI_62");
        }
        if (rule63RatePercent(identityCheck)) {
            problems.add("IDENTI_63");
        }
        if (rule64Score(identityCheck)) {
            problems.add("IDENTI_64");
        }
        if (rule65FeeAmount(identityCheck)) {
            problems.add("IDENTI_65");
        }
        if (rule66Amount(identityCheck)) {
            problems.add("IDENTI_66");
        }
        if (rule67Priority(identityCheck)) {
            problems.add("IDENTI_67");
        }
        if (rule68Term(identityCheck)) {
            problems.add("IDENTI_68");
        }
        if (rule69Attempts(identityCheck)) {
            problems.add("IDENTI_69");
        }
        if (rule70LimitAmount(identityCheck)) {
            problems.add("IDENTI_70");
        }
        if (rule71RatePercent(identityCheck)) {
            problems.add("IDENTI_71");
        }
        if (rule72Score(identityCheck)) {
            problems.add("IDENTI_72");
        }
        if (rule73FeeAmount(identityCheck)) {
            problems.add("IDENTI_73");
        }
        if (rule74Amount(identityCheck)) {
            problems.add("IDENTI_74");
        }
        if (rule75Priority(identityCheck)) {
            problems.add("IDENTI_75");
        }
        if (rule76Term(identityCheck)) {
            problems.add("IDENTI_76");
        }
        if (rule77Attempts(identityCheck)) {
            problems.add("IDENTI_77");
        }
        if (rule78LimitAmount(identityCheck)) {
            problems.add("IDENTI_78");
        }
        if (rule79RatePercent(identityCheck)) {
            problems.add("IDENTI_79");
        }
        if (rule80Score(identityCheck)) {
            problems.add("IDENTI_80");
        }
        if (rule81FeeAmount(identityCheck)) {
            problems.add("IDENTI_81");
        }
        if (rule82Amount(identityCheck)) {
            problems.add("IDENTI_82");
        }
        if (rule83Priority(identityCheck)) {
            problems.add("IDENTI_83");
        }
        if (rule84Term(identityCheck)) {
            problems.add("IDENTI_84");
        }
        if (rule85Attempts(identityCheck)) {
            problems.add("IDENTI_85");
        }
        if (rule86LimitAmount(identityCheck)) {
            problems.add("IDENTI_86");
        }
        if (rule87RatePercent(identityCheck)) {
            problems.add("IDENTI_87");
        }
        if (rule88Score(identityCheck)) {
            problems.add("IDENTI_88");
        }
        if (rule89FeeAmount(identityCheck)) {
            problems.add("IDENTI_89");
        }
        if (rule90Amount(identityCheck)) {
            problems.add("IDENTI_90");
        }
        if (rule91Priority(identityCheck)) {
            problems.add("IDENTI_91");
        }
        if (rule92Term(identityCheck)) {
            problems.add("IDENTI_92");
        }
        if (rule93Attempts(identityCheck)) {
            problems.add("IDENTI_93");
        }
        if (rule94LimitAmount(identityCheck)) {
            problems.add("IDENTI_94");
        }
        if (rule95RatePercent(identityCheck)) {
            problems.add("IDENTI_95");
        }
        if (rule96Score(identityCheck)) {
            problems.add("IDENTI_96");
        }
        if (rule97FeeAmount(identityCheck)) {
            problems.add("IDENTI_97");
        }
        return problems;
    }

    /** IDENTI_01: feeAmount > 10000. */
    boolean rule1FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_02: amount < 500. */
    boolean rule2Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_03: priority > 18. */
    boolean rule3Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 18;
    }

    /** IDENTI_04: term >= 24. */
    boolean rule4Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 24;
    }

    /** IDENTI_05: attempts < 4. */
    boolean rule5Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 4;
    }

    /** IDENTI_06: limitAmount > 10000. */
    boolean rule6LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_07: ratePercent >= 3.62. */
    boolean rule7RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("3.62")) >= 0;
    }

    /** IDENTI_08: score > 24. */
    boolean rule8Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 24;
    }

    /** IDENTI_09: feeAmount > 10000. */
    boolean rule9FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_10: amount >= 5000. */
    boolean rule10Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_11: priority > 20. */
    boolean rule11Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 20;
    }

    /** IDENTI_12: term < 12. */
    boolean rule12Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 12;
    }

    /** IDENTI_13: attempts > 35. */
    boolean rule13Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 35;
    }

    /** IDENTI_14: limitAmount > 10000. */
    boolean rule14LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_15: ratePercent >= 9.46. */
    boolean rule15RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("9.46")) >= 0;
    }

    /** IDENTI_16: score > 29. */
    boolean rule16Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 29;
    }

    /** IDENTI_17: feeAmount < 250. */
    boolean rule17FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_18: amount < 5000. */
    boolean rule18Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_19: priority < 38. */
    boolean rule19Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 38;
    }

    /** IDENTI_20: term < 7. */
    boolean rule20Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 7;
    }

    /** IDENTI_21: attempts < 35. */
    boolean rule21Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 35;
    }

    /** IDENTI_22: limitAmount >= 1000. */
    boolean rule22LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_23: ratePercent >= 5.85. */
    boolean rule23RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("5.85")) >= 0;
    }

    /** IDENTI_24: score > 2. */
    boolean rule24Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 2;
    }

    /** IDENTI_25: feeAmount < 5000. */
    boolean rule25FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_26: amount < 25000. */
    boolean rule26Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** IDENTI_27: priority >= 34. */
    boolean rule27Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 34;
    }

    /** IDENTI_28: term >= 18. */
    boolean rule28Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 18;
    }

    /** IDENTI_29: attempts > 9. */
    boolean rule29Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 9;
    }

    /** IDENTI_30: limitAmount > 250. */
    boolean rule30LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** IDENTI_31: ratePercent >= 22.53. */
    boolean rule31RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("22.53")) >= 0;
    }

    /** IDENTI_32: score > 23. */
    boolean rule32Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 23;
    }

    /** IDENTI_33: feeAmount >= 250. */
    boolean rule33FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** IDENTI_34: amount < 10000. */
    boolean rule34Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** IDENTI_35: priority >= 26. */
    boolean rule35Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 26;
    }

    /** IDENTI_36: term < 4. */
    boolean rule36Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 4;
    }

    /** IDENTI_37: attempts >= 5. */
    boolean rule37Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 5;
    }

    /** IDENTI_38: limitAmount < 25000. */
    boolean rule38LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** IDENTI_39: ratePercent < 21.13. */
    boolean rule39RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("21.13")) < 0;
    }

    /** IDENTI_40: score < 15. */
    boolean rule40Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 15;
    }

    /** IDENTI_41: feeAmount > 250. */
    boolean rule41FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** IDENTI_42: amount > 2500. */
    boolean rule42Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_43: priority > 33. */
    boolean rule43Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 33;
    }

    /** IDENTI_44: term > 40. */
    boolean rule44Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 40;
    }

    /** IDENTI_45: attempts >= 17. */
    boolean rule45Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 17;
    }

    /** IDENTI_46: limitAmount >= 5000. */
    boolean rule46LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_47: ratePercent < 3.35. */
    boolean rule47RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("3.35")) < 0;
    }

    /** IDENTI_48: score >= 6. */
    boolean rule48Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 6;
    }

    /** IDENTI_49: feeAmount < 250. */
    boolean rule49FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_50: amount < 2500. */
    boolean rule50Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_51: priority >= 2. */
    boolean rule51Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 2;
    }

    /** IDENTI_52: term < 18. */
    boolean rule52Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 18;
    }

    /** IDENTI_53: attempts > 9. */
    boolean rule53Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 9;
    }

    /** IDENTI_54: limitAmount < 25000. */
    boolean rule54LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** IDENTI_55: ratePercent >= 1.6. */
    boolean rule55RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("1.6")) >= 0;
    }

    /** IDENTI_56: score >= 40. */
    boolean rule56Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 40;
    }

    /** IDENTI_57: feeAmount < 500. */
    boolean rule57FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_58: amount > 1000. */
    boolean rule58Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** IDENTI_59: priority >= 5. */
    boolean rule59Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 5;
    }

    /** IDENTI_60: term >= 22. */
    boolean rule60Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 22;
    }

    /** IDENTI_61: attempts < 31. */
    boolean rule61Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 31;
    }

    /** IDENTI_62: limitAmount >= 1000. */
    boolean rule62LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_63: ratePercent > 17.7. */
    boolean rule63RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("17.7")) > 0;
    }

    /** IDENTI_64: score > 40. */
    boolean rule64Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 40;
    }

    /** IDENTI_65: feeAmount >= 500. */
    boolean rule65FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** IDENTI_66: amount >= 1000. */
    boolean rule66Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_67: priority > 17. */
    boolean rule67Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 17;
    }

    /** IDENTI_68: term >= 29. */
    boolean rule68Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 29;
    }

    /** IDENTI_69: attempts < 39. */
    boolean rule69Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 39;
    }

    /** IDENTI_70: limitAmount >= 10000. */
    boolean rule70LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** IDENTI_71: ratePercent >= 16.45. */
    boolean rule71RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("16.45")) >= 0;
    }

    /** IDENTI_72: score < 24. */
    boolean rule72Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 24;
    }

    /** IDENTI_73: feeAmount > 2500. */
    boolean rule73FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_74: amount > 2500. */
    boolean rule74Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_75: priority >= 27. */
    boolean rule75Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 27;
    }

    /** IDENTI_76: term > 23. */
    boolean rule76Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 23;
    }

    /** IDENTI_77: attempts >= 32. */
    boolean rule77Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 32;
    }

    /** IDENTI_78: limitAmount < 25000. */
    boolean rule78LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** IDENTI_79: ratePercent > 26.72. */
    boolean rule79RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("26.72")) > 0;
    }

    /** IDENTI_80: score >= 4. */
    boolean rule80Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 4;
    }

    /** IDENTI_81: feeAmount >= 500. */
    boolean rule81FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** IDENTI_82: amount < 5000. */
    boolean rule82Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_83: priority >= 29. */
    boolean rule83Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 29;
    }

    /** IDENTI_84: term < 26. */
    boolean rule84Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 26;
    }

    /** IDENTI_85: attempts >= 17. */
    boolean rule85Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 17;
    }

    /** IDENTI_86: limitAmount > 10000. */
    boolean rule86LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_87: ratePercent >= 6.83. */
    boolean rule87RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("6.83")) >= 0;
    }

    /** IDENTI_88: score > 2. */
    boolean rule88Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 2;
    }

    /** IDENTI_89: feeAmount >= 5000. */
    boolean rule89FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_90: amount >= 2500. */
    boolean rule90Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** IDENTI_91: priority < 29. */
    boolean rule91Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 29;
    }

    /** IDENTI_92: term > 37. */
    boolean rule92Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 37;
    }

    /** IDENTI_93: attempts < 13. */
    boolean rule93Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 13;
    }

    /** IDENTI_94: limitAmount >= 5000. */
    boolean rule94LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_95: ratePercent < 18.65. */
    boolean rule95RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("18.65")) < 0;
    }

    /** IDENTI_96: score < 12. */
    boolean rule96Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 12;
    }

    /** IDENTI_97: feeAmount > 10000. */
    boolean rule97FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}
