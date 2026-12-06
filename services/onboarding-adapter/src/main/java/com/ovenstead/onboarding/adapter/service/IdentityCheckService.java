package com.ovenstead.onboarding.adapter.service;

import com.ovenstead.onboarding.adapter.domain.IdentityCheck;
import com.ovenstead.onboarding.adapter.repository.IdentityCheckRepository;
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
        if (rule1Priority(identityCheck)) {
            problems.add("IDENTI_01");
        }
        if (rule2Term(identityCheck)) {
            problems.add("IDENTI_02");
        }
        if (rule3LimitAmount(identityCheck)) {
            problems.add("IDENTI_03");
        }
        if (rule4Attempts(identityCheck)) {
            problems.add("IDENTI_04");
        }
        if (rule5RatePercent(identityCheck)) {
            problems.add("IDENTI_05");
        }
        if (rule6FeeAmount(identityCheck)) {
            problems.add("IDENTI_06");
        }
        if (rule7Amount(identityCheck)) {
            problems.add("IDENTI_07");
        }
        if (rule8Score(identityCheck)) {
            problems.add("IDENTI_08");
        }
        if (rule9Priority(identityCheck)) {
            problems.add("IDENTI_09");
        }
        if (rule10Term(identityCheck)) {
            problems.add("IDENTI_10");
        }
        if (rule11LimitAmount(identityCheck)) {
            problems.add("IDENTI_11");
        }
        if (rule12Attempts(identityCheck)) {
            problems.add("IDENTI_12");
        }
        if (rule13RatePercent(identityCheck)) {
            problems.add("IDENTI_13");
        }
        if (rule14FeeAmount(identityCheck)) {
            problems.add("IDENTI_14");
        }
        if (rule15Amount(identityCheck)) {
            problems.add("IDENTI_15");
        }
        if (rule16Score(identityCheck)) {
            problems.add("IDENTI_16");
        }
        if (rule17Priority(identityCheck)) {
            problems.add("IDENTI_17");
        }
        if (rule18Term(identityCheck)) {
            problems.add("IDENTI_18");
        }
        if (rule19LimitAmount(identityCheck)) {
            problems.add("IDENTI_19");
        }
        if (rule20Attempts(identityCheck)) {
            problems.add("IDENTI_20");
        }
        if (rule21RatePercent(identityCheck)) {
            problems.add("IDENTI_21");
        }
        if (rule22FeeAmount(identityCheck)) {
            problems.add("IDENTI_22");
        }
        if (rule23Amount(identityCheck)) {
            problems.add("IDENTI_23");
        }
        if (rule24Score(identityCheck)) {
            problems.add("IDENTI_24");
        }
        if (rule25Priority(identityCheck)) {
            problems.add("IDENTI_25");
        }
        if (rule26Term(identityCheck)) {
            problems.add("IDENTI_26");
        }
        if (rule27LimitAmount(identityCheck)) {
            problems.add("IDENTI_27");
        }
        if (rule28Attempts(identityCheck)) {
            problems.add("IDENTI_28");
        }
        if (rule29RatePercent(identityCheck)) {
            problems.add("IDENTI_29");
        }
        if (rule30FeeAmount(identityCheck)) {
            problems.add("IDENTI_30");
        }
        if (rule31Amount(identityCheck)) {
            problems.add("IDENTI_31");
        }
        if (rule32Score(identityCheck)) {
            problems.add("IDENTI_32");
        }
        if (rule33Priority(identityCheck)) {
            problems.add("IDENTI_33");
        }
        if (rule34Term(identityCheck)) {
            problems.add("IDENTI_34");
        }
        if (rule35LimitAmount(identityCheck)) {
            problems.add("IDENTI_35");
        }
        if (rule36Attempts(identityCheck)) {
            problems.add("IDENTI_36");
        }
        if (rule37RatePercent(identityCheck)) {
            problems.add("IDENTI_37");
        }
        if (rule38FeeAmount(identityCheck)) {
            problems.add("IDENTI_38");
        }
        if (rule39Amount(identityCheck)) {
            problems.add("IDENTI_39");
        }
        if (rule40Score(identityCheck)) {
            problems.add("IDENTI_40");
        }
        if (rule41Priority(identityCheck)) {
            problems.add("IDENTI_41");
        }
        if (rule42Term(identityCheck)) {
            problems.add("IDENTI_42");
        }
        if (rule43LimitAmount(identityCheck)) {
            problems.add("IDENTI_43");
        }
        if (rule44Attempts(identityCheck)) {
            problems.add("IDENTI_44");
        }
        if (rule45RatePercent(identityCheck)) {
            problems.add("IDENTI_45");
        }
        if (rule46FeeAmount(identityCheck)) {
            problems.add("IDENTI_46");
        }
        if (rule47Amount(identityCheck)) {
            problems.add("IDENTI_47");
        }
        if (rule48Score(identityCheck)) {
            problems.add("IDENTI_48");
        }
        if (rule49Priority(identityCheck)) {
            problems.add("IDENTI_49");
        }
        if (rule50Term(identityCheck)) {
            problems.add("IDENTI_50");
        }
        if (rule51LimitAmount(identityCheck)) {
            problems.add("IDENTI_51");
        }
        if (rule52Attempts(identityCheck)) {
            problems.add("IDENTI_52");
        }
        if (rule53RatePercent(identityCheck)) {
            problems.add("IDENTI_53");
        }
        if (rule54FeeAmount(identityCheck)) {
            problems.add("IDENTI_54");
        }
        if (rule55Amount(identityCheck)) {
            problems.add("IDENTI_55");
        }
        if (rule56Score(identityCheck)) {
            problems.add("IDENTI_56");
        }
        if (rule57Priority(identityCheck)) {
            problems.add("IDENTI_57");
        }
        if (rule58Term(identityCheck)) {
            problems.add("IDENTI_58");
        }
        if (rule59LimitAmount(identityCheck)) {
            problems.add("IDENTI_59");
        }
        if (rule60Attempts(identityCheck)) {
            problems.add("IDENTI_60");
        }
        if (rule61RatePercent(identityCheck)) {
            problems.add("IDENTI_61");
        }
        if (rule62FeeAmount(identityCheck)) {
            problems.add("IDENTI_62");
        }
        if (rule63Amount(identityCheck)) {
            problems.add("IDENTI_63");
        }
        if (rule64Score(identityCheck)) {
            problems.add("IDENTI_64");
        }
        if (rule65Priority(identityCheck)) {
            problems.add("IDENTI_65");
        }
        if (rule66Term(identityCheck)) {
            problems.add("IDENTI_66");
        }
        if (rule67LimitAmount(identityCheck)) {
            problems.add("IDENTI_67");
        }
        if (rule68Attempts(identityCheck)) {
            problems.add("IDENTI_68");
        }
        if (rule69RatePercent(identityCheck)) {
            problems.add("IDENTI_69");
        }
        if (rule70FeeAmount(identityCheck)) {
            problems.add("IDENTI_70");
        }
        if (rule71Amount(identityCheck)) {
            problems.add("IDENTI_71");
        }
        if (rule72Score(identityCheck)) {
            problems.add("IDENTI_72");
        }
        if (rule73Priority(identityCheck)) {
            problems.add("IDENTI_73");
        }
        if (rule74Term(identityCheck)) {
            problems.add("IDENTI_74");
        }
        if (rule75LimitAmount(identityCheck)) {
            problems.add("IDENTI_75");
        }
        if (rule76Attempts(identityCheck)) {
            problems.add("IDENTI_76");
        }
        if (rule77RatePercent(identityCheck)) {
            problems.add("IDENTI_77");
        }
        if (rule78FeeAmount(identityCheck)) {
            problems.add("IDENTI_78");
        }
        if (rule79Amount(identityCheck)) {
            problems.add("IDENTI_79");
        }
        if (rule80Score(identityCheck)) {
            problems.add("IDENTI_80");
        }
        if (rule81Priority(identityCheck)) {
            problems.add("IDENTI_81");
        }
        if (rule82Term(identityCheck)) {
            problems.add("IDENTI_82");
        }
        if (rule83LimitAmount(identityCheck)) {
            problems.add("IDENTI_83");
        }
        if (rule84Attempts(identityCheck)) {
            problems.add("IDENTI_84");
        }
        if (rule85RatePercent(identityCheck)) {
            problems.add("IDENTI_85");
        }
        if (rule86FeeAmount(identityCheck)) {
            problems.add("IDENTI_86");
        }
        if (rule87Amount(identityCheck)) {
            problems.add("IDENTI_87");
        }
        if (rule88Score(identityCheck)) {
            problems.add("IDENTI_88");
        }
        if (rule89Priority(identityCheck)) {
            problems.add("IDENTI_89");
        }
        if (rule90Term(identityCheck)) {
            problems.add("IDENTI_90");
        }
        if (rule91LimitAmount(identityCheck)) {
            problems.add("IDENTI_91");
        }
        if (rule92Attempts(identityCheck)) {
            problems.add("IDENTI_92");
        }
        if (rule93RatePercent(identityCheck)) {
            problems.add("IDENTI_93");
        }
        if (rule94FeeAmount(identityCheck)) {
            problems.add("IDENTI_94");
        }
        if (rule95Amount(identityCheck)) {
            problems.add("IDENTI_95");
        }
        if (rule96Score(identityCheck)) {
            problems.add("IDENTI_96");
        }
        if (rule97Priority(identityCheck)) {
            problems.add("IDENTI_97");
        }
        if (rule98Term(identityCheck)) {
            problems.add("IDENTI_98");
        }
        return problems;
    }

    /** IDENTI_01: priority < 22. */
    boolean rule1Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 22;
    }

    /** IDENTI_02: term > 3. */
    boolean rule2Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 3;
    }

    /** IDENTI_03: limitAmount >= 2500. */
    boolean rule3LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** IDENTI_04: attempts >= 5. */
    boolean rule4Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 5;
    }

    /** IDENTI_05: ratePercent > 9.62. */
    boolean rule5RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("9.62")) > 0;
    }

    /** IDENTI_06: feeAmount >= 25000. */
    boolean rule6FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** IDENTI_07: amount >= 2500. */
    boolean rule7Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** IDENTI_08: score < 25. */
    boolean rule8Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 25;
    }

    /** IDENTI_09: priority >= 12. */
    boolean rule9Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 12;
    }

    /** IDENTI_10: term < 3. */
    boolean rule10Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 3;
    }

    /** IDENTI_11: limitAmount > 25000. */
    boolean rule11LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_12: attempts < 37. */
    boolean rule12Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 37;
    }

    /** IDENTI_13: ratePercent < 28.93. */
    boolean rule13RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("28.93")) < 0;
    }

    /** IDENTI_14: feeAmount < 5000. */
    boolean rule14FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_15: amount >= 1000. */
    boolean rule15Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_16: score > 8. */
    boolean rule16Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 8;
    }

    /** IDENTI_17: priority > 32. */
    boolean rule17Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 32;
    }

    /** IDENTI_18: term >= 6. */
    boolean rule18Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 6;
    }

    /** IDENTI_19: limitAmount < 500. */
    boolean rule19LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_20: attempts >= 31. */
    boolean rule20Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 31;
    }

    /** IDENTI_21: ratePercent >= 22.34. */
    boolean rule21RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("22.34")) >= 0;
    }

    /** IDENTI_22: feeAmount >= 10000. */
    boolean rule22FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** IDENTI_23: amount > 25000. */
    boolean rule23Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_24: score >= 38. */
    boolean rule24Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 38;
    }

    /** IDENTI_25: priority < 18. */
    boolean rule25Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 18;
    }

    /** IDENTI_26: term >= 20. */
    boolean rule26Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 20;
    }

    /** IDENTI_27: limitAmount >= 5000. */
    boolean rule27LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_28: attempts < 5. */
    boolean rule28Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 5;
    }

    /** IDENTI_29: ratePercent < 10.45. */
    boolean rule29RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("10.45")) < 0;
    }

    /** IDENTI_30: feeAmount > 10000. */
    boolean rule30FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_31: amount > 10000. */
    boolean rule31Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_32: score < 31. */
    boolean rule32Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 31;
    }

    /** IDENTI_33: priority > 8. */
    boolean rule33Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 8;
    }

    /** IDENTI_34: term >= 29. */
    boolean rule34Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 29;
    }

    /** IDENTI_35: limitAmount >= 2500. */
    boolean rule35LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** IDENTI_36: attempts < 34. */
    boolean rule36Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 34;
    }

    /** IDENTI_37: ratePercent > 26.81. */
    boolean rule37RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("26.81")) > 0;
    }

    /** IDENTI_38: feeAmount < 500. */
    boolean rule38FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_39: amount > 2500. */
    boolean rule39Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_40: score < 9. */
    boolean rule40Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 9;
    }

    /** IDENTI_41: priority >= 18. */
    boolean rule41Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 18;
    }

    /** IDENTI_42: term >= 38. */
    boolean rule42Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 38;
    }

    /** IDENTI_43: limitAmount >= 1000. */
    boolean rule43LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_44: attempts < 17. */
    boolean rule44Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 17;
    }

    /** IDENTI_45: ratePercent > 15.51. */
    boolean rule45RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("15.51")) > 0;
    }

    /** IDENTI_46: feeAmount > 500. */
    boolean rule46FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** IDENTI_47: amount < 1000. */
    boolean rule47Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** IDENTI_48: score > 14. */
    boolean rule48Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 14;
    }

    /** IDENTI_49: priority > 24. */
    boolean rule49Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 24;
    }

    /** IDENTI_50: term < 28. */
    boolean rule50Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 28;
    }

    /** IDENTI_51: limitAmount < 500. */
    boolean rule51LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_52: attempts >= 23. */
    boolean rule52Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 23;
    }

    /** IDENTI_53: ratePercent > 19.7. */
    boolean rule53RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("19.7")) > 0;
    }

    /** IDENTI_54: feeAmount < 10000. */
    boolean rule54FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** IDENTI_55: amount >= 2500. */
    boolean rule55Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** IDENTI_56: score >= 32. */
    boolean rule56Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 32;
    }

    /** IDENTI_57: priority > 24. */
    boolean rule57Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 24;
    }

    /** IDENTI_58: term < 33. */
    boolean rule58Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 33;
    }

    /** IDENTI_59: limitAmount >= 5000. */
    boolean rule59LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_60: attempts > 21. */
    boolean rule60Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 21;
    }

    /** IDENTI_61: ratePercent >= 19.21. */
    boolean rule61RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("19.21")) >= 0;
    }

    /** IDENTI_62: feeAmount >= 1000. */
    boolean rule62FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_63: amount > 1000. */
    boolean rule63Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** IDENTI_64: score >= 33. */
    boolean rule64Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 33;
    }

    /** IDENTI_65: priority < 30. */
    boolean rule65Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 30;
    }

    /** IDENTI_66: term < 30. */
    boolean rule66Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 30;
    }

    /** IDENTI_67: limitAmount > 10000. */
    boolean rule67LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_68: attempts > 13. */
    boolean rule68Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 13;
    }

    /** IDENTI_69: ratePercent > 3.53. */
    boolean rule69RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("3.53")) > 0;
    }

    /** IDENTI_70: feeAmount < 5000. */
    boolean rule70FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_71: amount < 250. */
    boolean rule71Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_72: score >= 29. */
    boolean rule72Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 29;
    }

    /** IDENTI_73: priority > 26. */
    boolean rule73Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 26;
    }

    /** IDENTI_74: term > 10. */
    boolean rule74Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 10;
    }

    /** IDENTI_75: limitAmount > 5000. */
    boolean rule75LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** IDENTI_76: attempts > 37. */
    boolean rule76Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 37;
    }

    /** IDENTI_77: ratePercent > 0.52. */
    boolean rule77RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("0.52")) > 0;
    }

    /** IDENTI_78: feeAmount >= 25000. */
    boolean rule78FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** IDENTI_79: amount > 500. */
    boolean rule79Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** IDENTI_80: score > 36. */
    boolean rule80Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 36;
    }

    /** IDENTI_81: priority > 28. */
    boolean rule81Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 28;
    }

    /** IDENTI_82: term < 37. */
    boolean rule82Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 37;
    }

    /** IDENTI_83: limitAmount > 25000. */
    boolean rule83LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_84: attempts < 14. */
    boolean rule84Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 14;
    }

    /** IDENTI_85: ratePercent > 17.85. */
    boolean rule85RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("17.85")) > 0;
    }

    /** IDENTI_86: feeAmount > 1000. */
    boolean rule86FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** IDENTI_87: amount > 25000. */
    boolean rule87Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_88: score < 40. */
    boolean rule88Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 40;
    }

    /** IDENTI_89: priority >= 6. */
    boolean rule89Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 6;
    }

    /** IDENTI_90: term >= 25. */
    boolean rule90Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 25;
    }

    /** IDENTI_91: limitAmount > 1000. */
    boolean rule91LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** IDENTI_92: attempts >= 22. */
    boolean rule92Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 22;
    }

    /** IDENTI_93: ratePercent > 11.77. */
    boolean rule93RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("11.77")) > 0;
    }

    /** IDENTI_94: feeAmount > 2500. */
    boolean rule94FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_95: amount > 2500. */
    boolean rule95Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_96: score >= 25. */
    boolean rule96Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 25;
    }

    /** IDENTI_97: priority > 24. */
    boolean rule97Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 24;
    }

    /** IDENTI_98: term > 2. */
    boolean rule98Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 2;
    }
}
