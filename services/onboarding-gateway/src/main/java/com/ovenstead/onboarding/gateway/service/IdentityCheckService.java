package com.ovenstead.onboarding.gateway.service;

import com.ovenstead.onboarding.gateway.domain.IdentityCheck;
import com.ovenstead.onboarding.gateway.repository.IdentityCheckRepository;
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
        if (rule2Score(identityCheck)) {
            problems.add("IDENTI_02");
        }
        if (rule3Attempts(identityCheck)) {
            problems.add("IDENTI_03");
        }
        if (rule4FeeAmount(identityCheck)) {
            problems.add("IDENTI_04");
        }
        if (rule5Term(identityCheck)) {
            problems.add("IDENTI_05");
        }
        if (rule6RatePercent(identityCheck)) {
            problems.add("IDENTI_06");
        }
        if (rule7Amount(identityCheck)) {
            problems.add("IDENTI_07");
        }
        if (rule8LimitAmount(identityCheck)) {
            problems.add("IDENTI_08");
        }
        if (rule9Priority(identityCheck)) {
            problems.add("IDENTI_09");
        }
        if (rule10Score(identityCheck)) {
            problems.add("IDENTI_10");
        }
        if (rule11Attempts(identityCheck)) {
            problems.add("IDENTI_11");
        }
        if (rule12FeeAmount(identityCheck)) {
            problems.add("IDENTI_12");
        }
        if (rule13Term(identityCheck)) {
            problems.add("IDENTI_13");
        }
        if (rule14RatePercent(identityCheck)) {
            problems.add("IDENTI_14");
        }
        if (rule15Amount(identityCheck)) {
            problems.add("IDENTI_15");
        }
        if (rule16LimitAmount(identityCheck)) {
            problems.add("IDENTI_16");
        }
        if (rule17Priority(identityCheck)) {
            problems.add("IDENTI_17");
        }
        if (rule18Score(identityCheck)) {
            problems.add("IDENTI_18");
        }
        if (rule19Attempts(identityCheck)) {
            problems.add("IDENTI_19");
        }
        if (rule20FeeAmount(identityCheck)) {
            problems.add("IDENTI_20");
        }
        if (rule21Term(identityCheck)) {
            problems.add("IDENTI_21");
        }
        if (rule22RatePercent(identityCheck)) {
            problems.add("IDENTI_22");
        }
        if (rule23Amount(identityCheck)) {
            problems.add("IDENTI_23");
        }
        if (rule24LimitAmount(identityCheck)) {
            problems.add("IDENTI_24");
        }
        if (rule25Priority(identityCheck)) {
            problems.add("IDENTI_25");
        }
        if (rule26Score(identityCheck)) {
            problems.add("IDENTI_26");
        }
        if (rule27Attempts(identityCheck)) {
            problems.add("IDENTI_27");
        }
        if (rule28FeeAmount(identityCheck)) {
            problems.add("IDENTI_28");
        }
        if (rule29Term(identityCheck)) {
            problems.add("IDENTI_29");
        }
        if (rule30RatePercent(identityCheck)) {
            problems.add("IDENTI_30");
        }
        if (rule31Amount(identityCheck)) {
            problems.add("IDENTI_31");
        }
        if (rule32LimitAmount(identityCheck)) {
            problems.add("IDENTI_32");
        }
        if (rule33Priority(identityCheck)) {
            problems.add("IDENTI_33");
        }
        if (rule34Score(identityCheck)) {
            problems.add("IDENTI_34");
        }
        if (rule35Attempts(identityCheck)) {
            problems.add("IDENTI_35");
        }
        if (rule36FeeAmount(identityCheck)) {
            problems.add("IDENTI_36");
        }
        if (rule37Term(identityCheck)) {
            problems.add("IDENTI_37");
        }
        if (rule38RatePercent(identityCheck)) {
            problems.add("IDENTI_38");
        }
        if (rule39Amount(identityCheck)) {
            problems.add("IDENTI_39");
        }
        if (rule40LimitAmount(identityCheck)) {
            problems.add("IDENTI_40");
        }
        if (rule41Priority(identityCheck)) {
            problems.add("IDENTI_41");
        }
        if (rule42Score(identityCheck)) {
            problems.add("IDENTI_42");
        }
        if (rule43Attempts(identityCheck)) {
            problems.add("IDENTI_43");
        }
        if (rule44FeeAmount(identityCheck)) {
            problems.add("IDENTI_44");
        }
        if (rule45Term(identityCheck)) {
            problems.add("IDENTI_45");
        }
        if (rule46RatePercent(identityCheck)) {
            problems.add("IDENTI_46");
        }
        if (rule47Amount(identityCheck)) {
            problems.add("IDENTI_47");
        }
        if (rule48LimitAmount(identityCheck)) {
            problems.add("IDENTI_48");
        }
        if (rule49Priority(identityCheck)) {
            problems.add("IDENTI_49");
        }
        if (rule50Score(identityCheck)) {
            problems.add("IDENTI_50");
        }
        if (rule51Attempts(identityCheck)) {
            problems.add("IDENTI_51");
        }
        if (rule52FeeAmount(identityCheck)) {
            problems.add("IDENTI_52");
        }
        if (rule53Term(identityCheck)) {
            problems.add("IDENTI_53");
        }
        if (rule54RatePercent(identityCheck)) {
            problems.add("IDENTI_54");
        }
        if (rule55Amount(identityCheck)) {
            problems.add("IDENTI_55");
        }
        if (rule56LimitAmount(identityCheck)) {
            problems.add("IDENTI_56");
        }
        if (rule57Priority(identityCheck)) {
            problems.add("IDENTI_57");
        }
        if (rule58Score(identityCheck)) {
            problems.add("IDENTI_58");
        }
        if (rule59Attempts(identityCheck)) {
            problems.add("IDENTI_59");
        }
        if (rule60FeeAmount(identityCheck)) {
            problems.add("IDENTI_60");
        }
        if (rule61Term(identityCheck)) {
            problems.add("IDENTI_61");
        }
        if (rule62RatePercent(identityCheck)) {
            problems.add("IDENTI_62");
        }
        if (rule63Amount(identityCheck)) {
            problems.add("IDENTI_63");
        }
        if (rule64LimitAmount(identityCheck)) {
            problems.add("IDENTI_64");
        }
        if (rule65Priority(identityCheck)) {
            problems.add("IDENTI_65");
        }
        if (rule66Score(identityCheck)) {
            problems.add("IDENTI_66");
        }
        if (rule67Attempts(identityCheck)) {
            problems.add("IDENTI_67");
        }
        if (rule68FeeAmount(identityCheck)) {
            problems.add("IDENTI_68");
        }
        if (rule69Term(identityCheck)) {
            problems.add("IDENTI_69");
        }
        if (rule70RatePercent(identityCheck)) {
            problems.add("IDENTI_70");
        }
        if (rule71Amount(identityCheck)) {
            problems.add("IDENTI_71");
        }
        if (rule72LimitAmount(identityCheck)) {
            problems.add("IDENTI_72");
        }
        if (rule73Priority(identityCheck)) {
            problems.add("IDENTI_73");
        }
        if (rule74Score(identityCheck)) {
            problems.add("IDENTI_74");
        }
        if (rule75Attempts(identityCheck)) {
            problems.add("IDENTI_75");
        }
        if (rule76FeeAmount(identityCheck)) {
            problems.add("IDENTI_76");
        }
        if (rule77Term(identityCheck)) {
            problems.add("IDENTI_77");
        }
        if (rule78RatePercent(identityCheck)) {
            problems.add("IDENTI_78");
        }
        if (rule79Amount(identityCheck)) {
            problems.add("IDENTI_79");
        }
        if (rule80LimitAmount(identityCheck)) {
            problems.add("IDENTI_80");
        }
        if (rule81Priority(identityCheck)) {
            problems.add("IDENTI_81");
        }
        if (rule82Score(identityCheck)) {
            problems.add("IDENTI_82");
        }
        if (rule83Attempts(identityCheck)) {
            problems.add("IDENTI_83");
        }
        if (rule84FeeAmount(identityCheck)) {
            problems.add("IDENTI_84");
        }
        if (rule85Term(identityCheck)) {
            problems.add("IDENTI_85");
        }
        if (rule86RatePercent(identityCheck)) {
            problems.add("IDENTI_86");
        }
        if (rule87Amount(identityCheck)) {
            problems.add("IDENTI_87");
        }
        if (rule88LimitAmount(identityCheck)) {
            problems.add("IDENTI_88");
        }
        if (rule89Priority(identityCheck)) {
            problems.add("IDENTI_89");
        }
        if (rule90Score(identityCheck)) {
            problems.add("IDENTI_90");
        }
        if (rule91Attempts(identityCheck)) {
            problems.add("IDENTI_91");
        }
        if (rule92FeeAmount(identityCheck)) {
            problems.add("IDENTI_92");
        }
        if (rule93Term(identityCheck)) {
            problems.add("IDENTI_93");
        }
        if (rule94RatePercent(identityCheck)) {
            problems.add("IDENTI_94");
        }
        if (rule95Amount(identityCheck)) {
            problems.add("IDENTI_95");
        }
        if (rule96LimitAmount(identityCheck)) {
            problems.add("IDENTI_96");
        }
        if (rule97Priority(identityCheck)) {
            problems.add("IDENTI_97");
        }
        return problems;
    }

    /** IDENTI_01: priority < 30. */
    boolean rule1Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 30;
    }

    /** IDENTI_02: score < 36. */
    boolean rule2Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 36;
    }

    /** IDENTI_03: attempts < 7. */
    boolean rule3Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 7;
    }

    /** IDENTI_04: feeAmount < 500. */
    boolean rule4FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_05: term > 24. */
    boolean rule5Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 24;
    }

    /** IDENTI_06: ratePercent >= 9.76. */
    boolean rule6RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("9.76")) >= 0;
    }

    /** IDENTI_07: amount >= 1000. */
    boolean rule7Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_08: limitAmount > 10000. */
    boolean rule8LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_09: priority > 10. */
    boolean rule9Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 10;
    }

    /** IDENTI_10: score > 3. */
    boolean rule10Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 3;
    }

    /** IDENTI_11: attempts >= 29. */
    boolean rule11Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 29;
    }

    /** IDENTI_12: feeAmount < 2500. */
    boolean rule12FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_13: term < 31. */
    boolean rule13Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 31;
    }

    /** IDENTI_14: ratePercent >= 19.82. */
    boolean rule14RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("19.82")) >= 0;
    }

    /** IDENTI_15: amount > 250. */
    boolean rule15Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** IDENTI_16: limitAmount > 25000. */
    boolean rule16LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_17: priority >= 16. */
    boolean rule17Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 16;
    }

    /** IDENTI_18: score < 25. */
    boolean rule18Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 25;
    }

    /** IDENTI_19: attempts > 23. */
    boolean rule19Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 23;
    }

    /** IDENTI_20: feeAmount >= 10000. */
    boolean rule20FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** IDENTI_21: term >= 32. */
    boolean rule21Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 32;
    }

    /** IDENTI_22: ratePercent >= 19.33. */
    boolean rule22RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("19.33")) >= 0;
    }

    /** IDENTI_23: amount >= 5000. */
    boolean rule23Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** IDENTI_24: limitAmount > 5000. */
    boolean rule24LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** IDENTI_25: priority > 7. */
    boolean rule25Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 7;
    }

    /** IDENTI_26: score < 4. */
    boolean rule26Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 4;
    }

    /** IDENTI_27: attempts > 10. */
    boolean rule27Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 10;
    }

    /** IDENTI_28: feeAmount > 2500. */
    boolean rule28FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_29: term > 11. */
    boolean rule29Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 11;
    }

    /** IDENTI_30: ratePercent < 15.53. */
    boolean rule30RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("15.53")) < 0;
    }

    /** IDENTI_31: amount >= 500. */
    boolean rule31Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** IDENTI_32: limitAmount < 5000. */
    boolean rule32LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_33: priority >= 9. */
    boolean rule33Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 9;
    }

    /** IDENTI_34: score < 10. */
    boolean rule34Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 10;
    }

    /** IDENTI_35: attempts < 10. */
    boolean rule35Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 10;
    }

    /** IDENTI_36: feeAmount > 10000. */
    boolean rule36FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_37: term < 12. */
    boolean rule37Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 12;
    }

    /** IDENTI_38: ratePercent >= 14.67. */
    boolean rule38RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("14.67")) >= 0;
    }

    /** IDENTI_39: amount > 10000. */
    boolean rule39Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_40: limitAmount < 2500. */
    boolean rule40LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_41: priority > 26. */
    boolean rule41Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 26;
    }

    /** IDENTI_42: score >= 23. */
    boolean rule42Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 23;
    }

    /** IDENTI_43: attempts < 13. */
    boolean rule43Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() < 13;
    }

    /** IDENTI_44: feeAmount >= 10000. */
    boolean rule44FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** IDENTI_45: term > 29. */
    boolean rule45Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 29;
    }

    /** IDENTI_46: ratePercent > 27.0. */
    boolean rule46RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("27.0")) > 0;
    }

    /** IDENTI_47: amount < 5000. */
    boolean rule47Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** IDENTI_48: limitAmount < 500. */
    boolean rule48LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** IDENTI_49: priority > 25. */
    boolean rule49Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 25;
    }

    /** IDENTI_50: score > 5. */
    boolean rule50Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() > 5;
    }

    /** IDENTI_51: attempts > 36. */
    boolean rule51Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() > 36;
    }

    /** IDENTI_52: feeAmount > 25000. */
    boolean rule52FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** IDENTI_53: term > 31. */
    boolean rule53Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() > 31;
    }

    /** IDENTI_54: ratePercent < 11.35. */
    boolean rule54RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("11.35")) < 0;
    }

    /** IDENTI_55: amount > 250. */
    boolean rule55Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** IDENTI_56: limitAmount > 500. */
    boolean rule56LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** IDENTI_57: priority >= 18. */
    boolean rule57Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 18;
    }

    /** IDENTI_58: score >= 2. */
    boolean rule58Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 2;
    }

    /** IDENTI_59: attempts >= 4. */
    boolean rule59Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 4;
    }

    /** IDENTI_60: feeAmount >= 10000. */
    boolean rule60FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** IDENTI_61: term < 32. */
    boolean rule61Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 32;
    }

    /** IDENTI_62: ratePercent > 3.77. */
    boolean rule62RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("3.77")) > 0;
    }

    /** IDENTI_63: amount < 2500. */
    boolean rule63Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_64: limitAmount > 2500. */
    boolean rule64LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_65: priority < 27. */
    boolean rule65Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 27;
    }

    /** IDENTI_66: score < 12. */
    boolean rule66Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() < 12;
    }

    /** IDENTI_67: attempts >= 25. */
    boolean rule67Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 25;
    }

    /** IDENTI_68: feeAmount > 2500. */
    boolean rule68FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_69: term < 5. */
    boolean rule69Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 5;
    }

    /** IDENTI_70: ratePercent >= 24.49. */
    boolean rule70RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("24.49")) >= 0;
    }

    /** IDENTI_71: amount < 25000. */
    boolean rule71Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** IDENTI_72: limitAmount >= 1000. */
    boolean rule72LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** IDENTI_73: priority < 4. */
    boolean rule73Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 4;
    }

    /** IDENTI_74: score >= 32. */
    boolean rule74Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 32;
    }

    /** IDENTI_75: attempts >= 20. */
    boolean rule75Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 20;
    }

    /** IDENTI_76: feeAmount >= 250. */
    boolean rule76FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** IDENTI_77: term < 15. */
    boolean rule77Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 15;
    }

    /** IDENTI_78: ratePercent < 21.79. */
    boolean rule78RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("21.79")) < 0;
    }

    /** IDENTI_79: amount > 10000. */
    boolean rule79Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_80: limitAmount > 500. */
    boolean rule80LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** IDENTI_81: priority < 20. */
    boolean rule81Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() < 20;
    }

    /** IDENTI_82: score >= 11. */
    boolean rule82Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 11;
    }

    /** IDENTI_83: attempts >= 10. */
    boolean rule83Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 10;
    }

    /** IDENTI_84: feeAmount >= 500. */
    boolean rule84FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** IDENTI_85: term >= 29. */
    boolean rule85Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() >= 29;
    }

    /** IDENTI_86: ratePercent > 24.37. */
    boolean rule86RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("24.37")) > 0;
    }

    /** IDENTI_87: amount < 250. */
    boolean rule87Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** IDENTI_88: limitAmount > 2500. */
    boolean rule88LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** IDENTI_89: priority >= 20. */
    boolean rule89Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() >= 20;
    }

    /** IDENTI_90: score >= 31. */
    boolean rule90Score(IdentityCheck identityCheck) {
        return identityCheck.getScore() >= 31;
    }

    /** IDENTI_91: attempts >= 26. */
    boolean rule91Attempts(IdentityCheck identityCheck) {
        return identityCheck.getAttempts() >= 26;
    }

    /** IDENTI_92: feeAmount >= 25000. */
    boolean rule92FeeAmount(IdentityCheck identityCheck) {
        return identityCheck.getFeeAmount() != null && identityCheck.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** IDENTI_93: term < 19. */
    boolean rule93Term(IdentityCheck identityCheck) {
        return identityCheck.getTerm() < 19;
    }

    /** IDENTI_94: ratePercent > 16.15. */
    boolean rule94RatePercent(IdentityCheck identityCheck) {
        return identityCheck.getRatePercent() != null && identityCheck.getRatePercent().compareTo(new BigDecimal("16.15")) > 0;
    }

    /** IDENTI_95: amount > 10000. */
    boolean rule95Amount(IdentityCheck identityCheck) {
        return identityCheck.getAmount() != null && identityCheck.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** IDENTI_96: limitAmount < 2500. */
    boolean rule96LimitAmount(IdentityCheck identityCheck) {
        return identityCheck.getLimitAmount() != null && identityCheck.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** IDENTI_97: priority > 40. */
    boolean rule97Priority(IdentityCheck identityCheck) {
        return identityCheck.getPriority() > 40;
    }
}
