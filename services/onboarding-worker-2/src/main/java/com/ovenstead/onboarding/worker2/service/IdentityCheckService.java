package com.ovenstead.onboarding.worker2.service;

import com.ovenstead.onboarding.worker2.domain.IdentityCheck;
import com.ovenstead.onboarding.worker2.repository.IdentityCheckRepository;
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
        if (rule1Attempts(identityCheck)) {
            problems.add("IDENTI_01");
        }
        if (rule2Score(identityCheck)) {
            problems.add("IDENTI_02");
        }
        if (rule3LimitAmount(identityCheck)) {
            problems.add("IDENTI_03");
        }
        if (rule4RatePercent(identityCheck)) {
            problems.add("IDENTI_04");
        }
        if (rule5Amount(identityCheck)) {
            problems.add("IDENTI_05");
        }
        if (rule6Term(identityCheck)) {
            problems.add("IDENTI_06");
        }
        if (rule7FeeAmount(identityCheck)) {
            problems.add("IDENTI_07");
        }
        if (rule8Priority(identityCheck)) {
            problems.add("IDENTI_08");
        }
        if (rule9Attempts(identityCheck)) {
            problems.add("IDENTI_09");
        }
        if (rule10Score(identityCheck)) {
            problems.add("IDENTI_10");
        }
        if (rule11LimitAmount(identityCheck)) {
            problems.add("IDENTI_11");
        }
        if (rule12RatePercent(identityCheck)) {
            problems.add("IDENTI_12");
        }
        if (rule13Amount(identityCheck)) {
            problems.add("IDENTI_13");
        }
        if (rule14Term(identityCheck)) {
            problems.add("IDENTI_14");
        }
        if (rule15FeeAmount(identityCheck)) {
            problems.add("IDENTI_15");
        }
        if (rule16Priority(identityCheck)) {
            problems.add("IDENTI_16");
        }
        if (rule17Attempts(identityCheck)) {
            problems.add("IDENTI_17");
        }
        if (rule18Score(identityCheck)) {
            problems.add("IDENTI_18");
        }
        if (rule19LimitAmount(identityCheck)) {
            problems.add("IDENTI_19");
        }
        if (rule20RatePercent(identityCheck)) {
            problems.add("IDENTI_20");
        }
        if (rule21Amount(identityCheck)) {
            problems.add("IDENTI_21");
        }
        if (rule22Term(identityCheck)) {
            problems.add("IDENTI_22");
        }
        if (rule23FeeAmount(identityCheck)) {
            problems.add("IDENTI_23");
        }
        if (rule24Priority(identityCheck)) {
            problems.add("IDENTI_24");
        }
        if (rule25Attempts(identityCheck)) {
            problems.add("IDENTI_25");
        }
        if (rule26Score(identityCheck)) {
            problems.add("IDENTI_26");
        }
        if (rule27LimitAmount(identityCheck)) {
            problems.add("IDENTI_27");
        }
        if (rule28RatePercent(identityCheck)) {
            problems.add("IDENTI_28");
        }
        if (rule29Amount(identityCheck)) {
            problems.add("IDENTI_29");
        }
        if (rule30Term(identityCheck)) {
            problems.add("IDENTI_30");
        }
        if (rule31FeeAmount(identityCheck)) {
            problems.add("IDENTI_31");
        }
        if (rule32Priority(identityCheck)) {
            problems.add("IDENTI_32");
        }
        if (rule33Attempts(identityCheck)) {
            problems.add("IDENTI_33");
        }
        if (rule34Score(identityCheck)) {
            problems.add("IDENTI_34");
        }
        if (rule35LimitAmount(identityCheck)) {
            problems.add("IDENTI_35");
        }
        if (rule36RatePercent(identityCheck)) {
            problems.add("IDENTI_36");
        }
        if (rule37Amount(identityCheck)) {
            problems.add("IDENTI_37");
        }
        if (rule38Term(identityCheck)) {
            problems.add("IDENTI_38");
        }
        if (rule39FeeAmount(identityCheck)) {
            problems.add("IDENTI_39");
        }
        if (rule40Priority(identityCheck)) {
            problems.add("IDENTI_40");
        }
        if (rule41Attempts(identityCheck)) {
            problems.add("IDENTI_41");
        }
        if (rule42Score(identityCheck)) {
            problems.add("IDENTI_42");
        }
        if (rule43LimitAmount(identityCheck)) {
            problems.add("IDENTI_43");
        }
        if (rule44RatePercent(identityCheck)) {
            problems.add("IDENTI_44");
        }
        if (rule45Amount(identityCheck)) {
            problems.add("IDENTI_45");
        }
        if (rule46Term(identityCheck)) {
            problems.add("IDENTI_46");
        }
        if (rule47FeeAmount(identityCheck)) {
            problems.add("IDENTI_47");
        }
        if (rule48Priority(identityCheck)) {
            problems.add("IDENTI_48");
        }
        if (rule49Attempts(identityCheck)) {
            problems.add("IDENTI_49");
        }
        if (rule50Score(identityCheck)) {
            problems.add("IDENTI_50");
        }
        if (rule51LimitAmount(identityCheck)) {
            problems.add("IDENTI_51");
        }
        if (rule52RatePercent(identityCheck)) {
            problems.add("IDENTI_52");
        }
        if (rule53Amount(identityCheck)) {
            problems.add("IDENTI_53");
        }
        if (rule54Term(identityCheck)) {
            problems.add("IDENTI_54");
        }
        if (rule55FeeAmount(identityCheck)) {
            problems.add("IDENTI_55");
        }
        if (rule56Priority(identityCheck)) {
            problems.add("IDENTI_56");
        }
        if (rule57Attempts(identityCheck)) {
            problems.add("IDENTI_57");
        }
        if (rule58Score(identityCheck)) {
            problems.add("IDENTI_58");
        }
        if (rule59LimitAmount(identityCheck)) {
            problems.add("IDENTI_59");
        }
        if (rule60RatePercent(identityCheck)) {
            problems.add("IDENTI_60");
        }
        if (rule61Amount(identityCheck)) {
            problems.add("IDENTI_61");
        }
        if (rule62Term(identityCheck)) {
            problems.add("IDENTI_62");
        }
        if (rule63FeeAmount(identityCheck)) {
            problems.add("IDENTI_63");
        }
        if (rule64Priority(identityCheck)) {
            problems.add("IDENTI_64");
        }
        if (rule65Attempts(identityCheck)) {
            problems.add("IDENTI_65");
        }
        if (rule66Score(identityCheck)) {
            problems.add("IDENTI_66");
        }
        if (rule67LimitAmount(identityCheck)) {
            problems.add("IDENTI_67");
        }
        if (rule68RatePercent(identityCheck)) {
            problems.add("IDENTI_68");
        }
        if (rule69Amount(identityCheck)) {
            problems.add("IDENTI_69");
        }
        if (rule70Term(identityCheck)) {
            problems.add("IDENTI_70");
        }
        if (rule71FeeAmount(identityCheck)) {
            problems.add("IDENTI_71");
        }
        if (rule72Priority(identityCheck)) {
            problems.add("IDENTI_72");
        }
        if (rule73Attempts(identityCheck)) {
            problems.add("IDENTI_73");
        }
        if (rule74Score(identityCheck)) {
            problems.add("IDENTI_74");
        }
        if (rule75LimitAmount(identityCheck)) {
            problems.add("IDENTI_75");
        }
        if (rule76RatePercent(identityCheck)) {
            problems.add("IDENTI_76");
        }
        if (rule77Amount(identityCheck)) {
            problems.add("IDENTI_77");
        }
        if (rule78Term(identityCheck)) {
            problems.add("IDENTI_78");
        }
        if (rule79FeeAmount(identityCheck)) {
            problems.add("IDENTI_79");
        }
        if (rule80Priority(identityCheck)) {
            problems.add("IDENTI_80");
        }
        if (rule81Attempts(identityCheck)) {
            problems.add("IDENTI_81");
        }
        if (rule82Score(identityCheck)) {
            problems.add("IDENTI_82");
        }
        if (rule83LimitAmount(identityCheck)) {
            problems.add("IDENTI_83");
        }
        if (rule84RatePercent(identityCheck)) {
            problems.add("IDENTI_84");
        }
        if (rule85Amount(identityCheck)) {
            problems.add("IDENTI_85");
        }
        if (rule86Term(identityCheck)) {
            problems.add("IDENTI_86");
        }
        if (rule87FeeAmount(identityCheck)) {
            problems.add("IDENTI_87");
        }
        if (rule88Priority(identityCheck)) {
            problems.add("IDENTI_88");
        }
        if (rule89Attempts(identityCheck)) {
            problems.add("IDENTI_89");
        }
        if (rule90Score(identityCheck)) {
            problems.add("IDENTI_90");
        }
        if (rule91LimitAmount(identityCheck)) {
            problems.add("IDENTI_91");
        }
        if (rule92RatePercent(identityCheck)) {
            problems.add("IDENTI_92");
        }
        if (rule93Amount(identityCheck)) {
            problems.add("IDENTI_93");
        }
        if (rule94Term(identityCheck)) {
            problems.add("IDENTI_94");
        }
        if (rule95FeeAmount(identityCheck)) {
            problems.add("IDENTI_95");
        }
        if (rule96Priority(identityCheck)) {
            problems.add("IDENTI_96");
        }
        if (rule97Attempts(identityCheck)) {
            problems.add("IDENTI_97");
        }
        return problems;
    }

    /** IDENTI_01: attempts >= 33. */
    boolean rule1Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 33;
    }

    /** IDENTI_02: score > 6. */
    boolean rule2Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 6;
    }

    /** IDENTI_03: limitAmount < 500. */
    boolean rule3LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_04: ratePercent > 7.35. */
    boolean rule4RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("7.35")) > 0;
    }

    /** IDENTI_05: amount < 2500. */
    boolean rule5Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_06: term >= 7. */
    boolean rule6Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 7;
    }

    /** IDENTI_07: feeAmount >= 250. */
    boolean rule7FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** IDENTI_08: priority >= 31. */
    boolean rule8Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 31;
    }

    /** IDENTI_09: attempts < 37. */
    boolean rule9Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 37;
    }

    /** IDENTI_10: score >= 33. */
    boolean rule10Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 33;
    }

    /** IDENTI_11: limitAmount < 1000. */
    boolean rule11LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** IDENTI_12: ratePercent < 14.5. */
    boolean rule12RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("14.5")) < 0;
    }

    /** IDENTI_13: amount > 5000. */
    boolean rule13Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** IDENTI_14: term < 20. */
    boolean rule14Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 20;
    }

    /** IDENTI_15: feeAmount >= 1000. */
    boolean rule15FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_16: priority < 15. */
    boolean rule16Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 15;
    }

    /** IDENTI_17: attempts < 26. */
    boolean rule17Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 26;
    }

    /** IDENTI_18: score > 32. */
    boolean rule18Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 32;
    }

    /** IDENTI_19: limitAmount < 1000. */
    boolean rule19LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** IDENTI_20: ratePercent > 28.57. */
    boolean rule20RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("28.57")) > 0;
    }

    /** IDENTI_21: amount >= 10000. */
    boolean rule21Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** IDENTI_22: term < 36. */
    boolean rule22Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 36;
    }

    /** IDENTI_23: feeAmount < 10000. */
    boolean rule23FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** IDENTI_24: priority < 25. */
    boolean rule24Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 25;
    }

    /** IDENTI_25: attempts < 24. */
    boolean rule25Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 24;
    }

    /** IDENTI_26: score > 37. */
    boolean rule26Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 37;
    }

    /** IDENTI_27: limitAmount < 250. */
    boolean rule27LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_28: ratePercent > 22.57. */
    boolean rule28RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("22.57")) > 0;
    }

    /** IDENTI_29: amount < 250. */
    boolean rule29Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_30: term > 8. */
    boolean rule30Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 8;
    }

    /** IDENTI_31: feeAmount >= 25000. */
    boolean rule31FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** IDENTI_32: priority < 34. */
    boolean rule32Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 34;
    }

    /** IDENTI_33: attempts < 34. */
    boolean rule33Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 34;
    }

    /** IDENTI_34: score >= 26. */
    boolean rule34Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 26;
    }

    /** IDENTI_35: limitAmount >= 10000. */
    boolean rule35LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** IDENTI_36: ratePercent < 26.02. */
    boolean rule36RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("26.02")) < 0;
    }

    /** IDENTI_37: amount >= 25000. */
    boolean rule37Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** IDENTI_38: term > 24. */
    boolean rule38Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 24;
    }

    /** IDENTI_39: feeAmount < 10000. */
    boolean rule39FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** IDENTI_40: priority < 18. */
    boolean rule40Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 18;
    }

    /** IDENTI_41: attempts >= 18. */
    boolean rule41Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 18;
    }

    /** IDENTI_42: score >= 21. */
    boolean rule42Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 21;
    }

    /** IDENTI_43: limitAmount > 5000. */
    boolean rule43LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** IDENTI_44: ratePercent >= 26.53. */
    boolean rule44RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("26.53")) >= 0;
    }

    /** IDENTI_45: amount >= 25000. */
    boolean rule45Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** IDENTI_46: term < 40. */
    boolean rule46Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 40;
    }

    /** IDENTI_47: feeAmount >= 5000. */
    boolean rule47FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_48: priority < 27. */
    boolean rule48Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 27;
    }

    /** IDENTI_49: attempts > 31. */
    boolean rule49Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 31;
    }

    /** IDENTI_50: score > 23. */
    boolean rule50Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 23;
    }

    /** IDENTI_51: limitAmount < 25000. */
    boolean rule51LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** IDENTI_52: ratePercent < 25.99. */
    boolean rule52RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("25.99")) < 0;
    }

    /** IDENTI_53: amount > 2500. */
    boolean rule53Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_54: term > 40. */
    boolean rule54Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 40;
    }

    /** IDENTI_55: feeAmount >= 1000. */
    boolean rule55FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_56: priority > 23. */
    boolean rule56Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 23;
    }

    /** IDENTI_57: attempts >= 34. */
    boolean rule57Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 34;
    }

    /** IDENTI_58: score < 15. */
    boolean rule58Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 15;
    }

    /** IDENTI_59: limitAmount >= 2500. */
    boolean rule59LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** IDENTI_60: ratePercent < 12.35. */
    boolean rule60RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("12.35")) < 0;
    }

    /** IDENTI_61: amount < 250. */
    boolean rule61Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_62: term < 30. */
    boolean rule62Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 30;
    }

    /** IDENTI_63: feeAmount < 25000. */
    boolean rule63FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** IDENTI_64: priority >= 38. */
    boolean rule64Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 38;
    }

    /** IDENTI_65: attempts > 4. */
    boolean rule65Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 4;
    }

    /** IDENTI_66: score > 2. */
    boolean rule66Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 2;
    }

    /** IDENTI_67: limitAmount < 250. */
    boolean rule67LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_68: ratePercent > 14.9. */
    boolean rule68RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("14.9")) > 0;
    }

    /** IDENTI_69: amount > 250. */
    boolean rule69Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** IDENTI_70: term > 22. */
    boolean rule70Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 22;
    }

    /** IDENTI_71: feeAmount > 2500. */
    boolean rule71FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_72: priority > 31. */
    boolean rule72Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 31;
    }

    /** IDENTI_73: attempts >= 14. */
    boolean rule73Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 14;
    }

    /** IDENTI_74: score >= 21. */
    boolean rule74Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 21;
    }

    /** IDENTI_75: limitAmount >= 5000. */
    boolean rule75LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_76: ratePercent > 26.08. */
    boolean rule76RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("26.08")) > 0;
    }

    /** IDENTI_77: amount > 500. */
    boolean rule77Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** IDENTI_78: term > 20. */
    boolean rule78Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 20;
    }

    /** IDENTI_79: feeAmount < 10000. */
    boolean rule79FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** IDENTI_80: priority > 38. */
    boolean rule80Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 38;
    }

    /** IDENTI_81: attempts < 31. */
    boolean rule81Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 31;
    }

    /** IDENTI_82: score >= 10. */
    boolean rule82Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 10;
    }

    /** IDENTI_83: limitAmount < 5000. */
    boolean rule83LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_84: ratePercent > 15.92. */
    boolean rule84RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("15.92")) > 0;
    }

    /** IDENTI_85: amount < 5000. */
    boolean rule85Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_86: term < 16. */
    boolean rule86Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 16;
    }

    /** IDENTI_87: feeAmount >= 2500. */
    boolean rule87FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** IDENTI_88: priority >= 9. */
    boolean rule88Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 9;
    }

    /** IDENTI_89: attempts < 33. */
    boolean rule89Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 33;
    }

    /** IDENTI_90: score < 19. */
    boolean rule90Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 19;
    }

    /** IDENTI_91: limitAmount >= 250. */
    boolean rule91LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** IDENTI_92: ratePercent >= 20.55. */
    boolean rule92RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("20.55")) >= 0;
    }

    /** IDENTI_93: amount > 25000. */
    boolean rule93Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_94: term >= 30. */
    boolean rule94Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 30;
    }

    /** IDENTI_95: feeAmount > 25000. */
    boolean rule95FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_96: priority < 40. */
    boolean rule96Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 40;
    }

    /** IDENTI_97: attempts < 39. */
    boolean rule97Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 39;
    }
}
