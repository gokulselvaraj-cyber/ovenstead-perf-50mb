package com.ovenstead.onboarding.worker2.service;

import com.ovenstead.onboarding.worker2.domain.Referral;
import com.ovenstead.onboarding.worker2.repository.ReferralRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Referral. Thresholds agreed with the onboarding product owner. */
public class ReferralService {

    private final ReferralRepository repository;

    public ReferralService(ReferralRepository repository) {
        this.repository = repository;
    }

    public Referral create(Referral referral) {
        List<String> problems = validate(referral);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(referral);
    }

    public List<String> validate(Referral referral) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(referral)) {
            problems.add("REFERR_01");
        }
        if (rule2Term(referral)) {
            problems.add("REFERR_02");
        }
        if (rule3RatePercent(referral)) {
            problems.add("REFERR_03");
        }
        if (rule4Attempts(referral)) {
            problems.add("REFERR_04");
        }
        if (rule5Amount(referral)) {
            problems.add("REFERR_05");
        }
        if (rule6FeeAmount(referral)) {
            problems.add("REFERR_06");
        }
        if (rule7Score(referral)) {
            problems.add("REFERR_07");
        }
        if (rule8LimitAmount(referral)) {
            problems.add("REFERR_08");
        }
        if (rule9Priority(referral)) {
            problems.add("REFERR_09");
        }
        if (rule10Term(referral)) {
            problems.add("REFERR_10");
        }
        if (rule11RatePercent(referral)) {
            problems.add("REFERR_11");
        }
        if (rule12Attempts(referral)) {
            problems.add("REFERR_12");
        }
        if (rule13Amount(referral)) {
            problems.add("REFERR_13");
        }
        if (rule14FeeAmount(referral)) {
            problems.add("REFERR_14");
        }
        if (rule15Score(referral)) {
            problems.add("REFERR_15");
        }
        if (rule16LimitAmount(referral)) {
            problems.add("REFERR_16");
        }
        if (rule17Priority(referral)) {
            problems.add("REFERR_17");
        }
        if (rule18Term(referral)) {
            problems.add("REFERR_18");
        }
        if (rule19RatePercent(referral)) {
            problems.add("REFERR_19");
        }
        if (rule20Attempts(referral)) {
            problems.add("REFERR_20");
        }
        if (rule21Amount(referral)) {
            problems.add("REFERR_21");
        }
        if (rule22FeeAmount(referral)) {
            problems.add("REFERR_22");
        }
        if (rule23Score(referral)) {
            problems.add("REFERR_23");
        }
        if (rule24LimitAmount(referral)) {
            problems.add("REFERR_24");
        }
        if (rule25Priority(referral)) {
            problems.add("REFERR_25");
        }
        if (rule26Term(referral)) {
            problems.add("REFERR_26");
        }
        if (rule27RatePercent(referral)) {
            problems.add("REFERR_27");
        }
        if (rule28Attempts(referral)) {
            problems.add("REFERR_28");
        }
        if (rule29Amount(referral)) {
            problems.add("REFERR_29");
        }
        if (rule30FeeAmount(referral)) {
            problems.add("REFERR_30");
        }
        if (rule31Score(referral)) {
            problems.add("REFERR_31");
        }
        if (rule32LimitAmount(referral)) {
            problems.add("REFERR_32");
        }
        if (rule33Priority(referral)) {
            problems.add("REFERR_33");
        }
        if (rule34Term(referral)) {
            problems.add("REFERR_34");
        }
        if (rule35RatePercent(referral)) {
            problems.add("REFERR_35");
        }
        if (rule36Attempts(referral)) {
            problems.add("REFERR_36");
        }
        if (rule37Amount(referral)) {
            problems.add("REFERR_37");
        }
        if (rule38FeeAmount(referral)) {
            problems.add("REFERR_38");
        }
        if (rule39Score(referral)) {
            problems.add("REFERR_39");
        }
        if (rule40LimitAmount(referral)) {
            problems.add("REFERR_40");
        }
        if (rule41Priority(referral)) {
            problems.add("REFERR_41");
        }
        if (rule42Term(referral)) {
            problems.add("REFERR_42");
        }
        if (rule43RatePercent(referral)) {
            problems.add("REFERR_43");
        }
        if (rule44Attempts(referral)) {
            problems.add("REFERR_44");
        }
        if (rule45Amount(referral)) {
            problems.add("REFERR_45");
        }
        if (rule46FeeAmount(referral)) {
            problems.add("REFERR_46");
        }
        if (rule47Score(referral)) {
            problems.add("REFERR_47");
        }
        if (rule48LimitAmount(referral)) {
            problems.add("REFERR_48");
        }
        if (rule49Priority(referral)) {
            problems.add("REFERR_49");
        }
        if (rule50Term(referral)) {
            problems.add("REFERR_50");
        }
        if (rule51RatePercent(referral)) {
            problems.add("REFERR_51");
        }
        if (rule52Attempts(referral)) {
            problems.add("REFERR_52");
        }
        if (rule53Amount(referral)) {
            problems.add("REFERR_53");
        }
        if (rule54FeeAmount(referral)) {
            problems.add("REFERR_54");
        }
        if (rule55Score(referral)) {
            problems.add("REFERR_55");
        }
        if (rule56LimitAmount(referral)) {
            problems.add("REFERR_56");
        }
        if (rule57Priority(referral)) {
            problems.add("REFERR_57");
        }
        if (rule58Term(referral)) {
            problems.add("REFERR_58");
        }
        if (rule59RatePercent(referral)) {
            problems.add("REFERR_59");
        }
        if (rule60Attempts(referral)) {
            problems.add("REFERR_60");
        }
        if (rule61Amount(referral)) {
            problems.add("REFERR_61");
        }
        if (rule62FeeAmount(referral)) {
            problems.add("REFERR_62");
        }
        if (rule63Score(referral)) {
            problems.add("REFERR_63");
        }
        if (rule64LimitAmount(referral)) {
            problems.add("REFERR_64");
        }
        if (rule65Priority(referral)) {
            problems.add("REFERR_65");
        }
        if (rule66Term(referral)) {
            problems.add("REFERR_66");
        }
        if (rule67RatePercent(referral)) {
            problems.add("REFERR_67");
        }
        if (rule68Attempts(referral)) {
            problems.add("REFERR_68");
        }
        if (rule69Amount(referral)) {
            problems.add("REFERR_69");
        }
        if (rule70FeeAmount(referral)) {
            problems.add("REFERR_70");
        }
        if (rule71Score(referral)) {
            problems.add("REFERR_71");
        }
        if (rule72LimitAmount(referral)) {
            problems.add("REFERR_72");
        }
        if (rule73Priority(referral)) {
            problems.add("REFERR_73");
        }
        if (rule74Term(referral)) {
            problems.add("REFERR_74");
        }
        if (rule75RatePercent(referral)) {
            problems.add("REFERR_75");
        }
        if (rule76Attempts(referral)) {
            problems.add("REFERR_76");
        }
        if (rule77Amount(referral)) {
            problems.add("REFERR_77");
        }
        if (rule78FeeAmount(referral)) {
            problems.add("REFERR_78");
        }
        if (rule79Score(referral)) {
            problems.add("REFERR_79");
        }
        if (rule80LimitAmount(referral)) {
            problems.add("REFERR_80");
        }
        if (rule81Priority(referral)) {
            problems.add("REFERR_81");
        }
        if (rule82Term(referral)) {
            problems.add("REFERR_82");
        }
        if (rule83RatePercent(referral)) {
            problems.add("REFERR_83");
        }
        if (rule84Attempts(referral)) {
            problems.add("REFERR_84");
        }
        if (rule85Amount(referral)) {
            problems.add("REFERR_85");
        }
        if (rule86FeeAmount(referral)) {
            problems.add("REFERR_86");
        }
        if (rule87Score(referral)) {
            problems.add("REFERR_87");
        }
        if (rule88LimitAmount(referral)) {
            problems.add("REFERR_88");
        }
        if (rule89Priority(referral)) {
            problems.add("REFERR_89");
        }
        if (rule90Term(referral)) {
            problems.add("REFERR_90");
        }
        if (rule91RatePercent(referral)) {
            problems.add("REFERR_91");
        }
        if (rule92Attempts(referral)) {
            problems.add("REFERR_92");
        }
        if (rule93Amount(referral)) {
            problems.add("REFERR_93");
        }
        if (rule94FeeAmount(referral)) {
            problems.add("REFERR_94");
        }
        if (rule95Score(referral)) {
            problems.add("REFERR_95");
        }
        if (rule96LimitAmount(referral)) {
            problems.add("REFERR_96");
        }
        if (rule97Priority(referral)) {
            problems.add("REFERR_97");
        }
        return problems;
    }

    /** REFERR_01: priority >= 21. */
    boolean rule1Priority(Referral referral) {
        return referral.getPriority() >= 21;
    }

    /** REFERR_02: term < 19. */
    boolean rule2Term(Referral referral) {
        return referral.getTerm() < 19;
    }

    /** REFERR_03: ratePercent < 12.47. */
    boolean rule3RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("12.47")) < 0;
    }

    /** REFERR_04: attempts < 28. */
    boolean rule4Attempts(Referral referral) {
        return referral.getAttempts() < 28;
    }

    /** REFERR_05: amount < 250. */
    boolean rule5Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFERR_06: feeAmount < 10000. */
    boolean rule6FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFERR_07: score >= 17. */
    boolean rule7Score(Referral referral) {
        return referral.getScore() >= 17;
    }

    /** REFERR_08: limitAmount < 500. */
    boolean rule8LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFERR_09: priority < 11. */
    boolean rule9Priority(Referral referral) {
        return referral.getPriority() < 11;
    }

    /** REFERR_10: term > 29. */
    boolean rule10Term(Referral referral) {
        return referral.getTerm() > 29;
    }

    /** REFERR_11: ratePercent > 15.3. */
    boolean rule11RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("15.3")) > 0;
    }

    /** REFERR_12: attempts > 24. */
    boolean rule12Attempts(Referral referral) {
        return referral.getAttempts() > 24;
    }

    /** REFERR_13: amount > 10000. */
    boolean rule13Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFERR_14: feeAmount > 25000. */
    boolean rule14FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFERR_15: score < 40. */
    boolean rule15Score(Referral referral) {
        return referral.getScore() < 40;
    }

    /** REFERR_16: limitAmount < 10000. */
    boolean rule16LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFERR_17: priority >= 29. */
    boolean rule17Priority(Referral referral) {
        return referral.getPriority() >= 29;
    }

    /** REFERR_18: term < 31. */
    boolean rule18Term(Referral referral) {
        return referral.getTerm() < 31;
    }

    /** REFERR_19: ratePercent < 25.44. */
    boolean rule19RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("25.44")) < 0;
    }

    /** REFERR_20: attempts >= 38. */
    boolean rule20Attempts(Referral referral) {
        return referral.getAttempts() >= 38;
    }

    /** REFERR_21: amount < 10000. */
    boolean rule21Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFERR_22: feeAmount < 5000. */
    boolean rule22FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFERR_23: score < 3. */
    boolean rule23Score(Referral referral) {
        return referral.getScore() < 3;
    }

    /** REFERR_24: limitAmount >= 1000. */
    boolean rule24LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFERR_25: priority > 4. */
    boolean rule25Priority(Referral referral) {
        return referral.getPriority() > 4;
    }

    /** REFERR_26: term > 28. */
    boolean rule26Term(Referral referral) {
        return referral.getTerm() > 28;
    }

    /** REFERR_27: ratePercent > 17.43. */
    boolean rule27RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("17.43")) > 0;
    }

    /** REFERR_28: attempts >= 19. */
    boolean rule28Attempts(Referral referral) {
        return referral.getAttempts() >= 19;
    }

    /** REFERR_29: amount >= 1000. */
    boolean rule29Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFERR_30: feeAmount > 25000. */
    boolean rule30FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFERR_31: score > 6. */
    boolean rule31Score(Referral referral) {
        return referral.getScore() > 6;
    }

    /** REFERR_32: limitAmount >= 5000. */
    boolean rule32LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFERR_33: priority >= 15. */
    boolean rule33Priority(Referral referral) {
        return referral.getPriority() >= 15;
    }

    /** REFERR_34: term > 3. */
    boolean rule34Term(Referral referral) {
        return referral.getTerm() > 3;
    }

    /** REFERR_35: ratePercent > 20.6. */
    boolean rule35RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("20.6")) > 0;
    }

    /** REFERR_36: attempts > 19. */
    boolean rule36Attempts(Referral referral) {
        return referral.getAttempts() > 19;
    }

    /** REFERR_37: amount > 10000. */
    boolean rule37Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFERR_38: feeAmount > 5000. */
    boolean rule38FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFERR_39: score >= 30. */
    boolean rule39Score(Referral referral) {
        return referral.getScore() >= 30;
    }

    /** REFERR_40: limitAmount > 25000. */
    boolean rule40LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFERR_41: priority > 23. */
    boolean rule41Priority(Referral referral) {
        return referral.getPriority() > 23;
    }

    /** REFERR_42: term >= 13. */
    boolean rule42Term(Referral referral) {
        return referral.getTerm() >= 13;
    }

    /** REFERR_43: ratePercent > 28.05. */
    boolean rule43RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("28.05")) > 0;
    }

    /** REFERR_44: attempts >= 7. */
    boolean rule44Attempts(Referral referral) {
        return referral.getAttempts() >= 7;
    }

    /** REFERR_45: amount > 2500. */
    boolean rule45Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFERR_46: feeAmount < 5000. */
    boolean rule46FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFERR_47: score >= 10. */
    boolean rule47Score(Referral referral) {
        return referral.getScore() >= 10;
    }

    /** REFERR_48: limitAmount > 500. */
    boolean rule48LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFERR_49: priority < 14. */
    boolean rule49Priority(Referral referral) {
        return referral.getPriority() < 14;
    }

    /** REFERR_50: term > 33. */
    boolean rule50Term(Referral referral) {
        return referral.getTerm() > 33;
    }

    /** REFERR_51: ratePercent >= 0.79. */
    boolean rule51RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("0.79")) >= 0;
    }

    /** REFERR_52: attempts > 33. */
    boolean rule52Attempts(Referral referral) {
        return referral.getAttempts() > 33;
    }

    /** REFERR_53: amount < 2500. */
    boolean rule53Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFERR_54: feeAmount > 10000. */
    boolean rule54FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFERR_55: score > 6. */
    boolean rule55Score(Referral referral) {
        return referral.getScore() > 6;
    }

    /** REFERR_56: limitAmount > 2500. */
    boolean rule56LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFERR_57: priority >= 23. */
    boolean rule57Priority(Referral referral) {
        return referral.getPriority() >= 23;
    }

    /** REFERR_58: term < 25. */
    boolean rule58Term(Referral referral) {
        return referral.getTerm() < 25;
    }

    /** REFERR_59: ratePercent < 6.83. */
    boolean rule59RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("6.83")) < 0;
    }

    /** REFERR_60: attempts > 2. */
    boolean rule60Attempts(Referral referral) {
        return referral.getAttempts() > 2;
    }

    /** REFERR_61: amount > 2500. */
    boolean rule61Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFERR_62: feeAmount < 2500. */
    boolean rule62FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFERR_63: score > 24. */
    boolean rule63Score(Referral referral) {
        return referral.getScore() > 24;
    }

    /** REFERR_64: limitAmount < 10000. */
    boolean rule64LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFERR_65: priority >= 36. */
    boolean rule65Priority(Referral referral) {
        return referral.getPriority() >= 36;
    }

    /** REFERR_66: term >= 26. */
    boolean rule66Term(Referral referral) {
        return referral.getTerm() >= 26;
    }

    /** REFERR_67: ratePercent >= 16.21. */
    boolean rule67RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("16.21")) >= 0;
    }

    /** REFERR_68: attempts > 23. */
    boolean rule68Attempts(Referral referral) {
        return referral.getAttempts() > 23;
    }

    /** REFERR_69: amount >= 25000. */
    boolean rule69Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFERR_70: feeAmount > 500. */
    boolean rule70FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFERR_71: score >= 11. */
    boolean rule71Score(Referral referral) {
        return referral.getScore() >= 11;
    }

    /** REFERR_72: limitAmount > 250. */
    boolean rule72LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFERR_73: priority < 40. */
    boolean rule73Priority(Referral referral) {
        return referral.getPriority() < 40;
    }

    /** REFERR_74: term >= 3. */
    boolean rule74Term(Referral referral) {
        return referral.getTerm() >= 3;
    }

    /** REFERR_75: ratePercent >= 10.66. */
    boolean rule75RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("10.66")) >= 0;
    }

    /** REFERR_76: attempts >= 39. */
    boolean rule76Attempts(Referral referral) {
        return referral.getAttempts() >= 39;
    }

    /** REFERR_77: amount < 25000. */
    boolean rule77Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFERR_78: feeAmount < 500. */
    boolean rule78FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFERR_79: score < 34. */
    boolean rule79Score(Referral referral) {
        return referral.getScore() < 34;
    }

    /** REFERR_80: limitAmount >= 25000. */
    boolean rule80LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFERR_81: priority >= 16. */
    boolean rule81Priority(Referral referral) {
        return referral.getPriority() >= 16;
    }

    /** REFERR_82: term > 15. */
    boolean rule82Term(Referral referral) {
        return referral.getTerm() > 15;
    }

    /** REFERR_83: ratePercent < 15.23. */
    boolean rule83RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("15.23")) < 0;
    }

    /** REFERR_84: attempts >= 3. */
    boolean rule84Attempts(Referral referral) {
        return referral.getAttempts() >= 3;
    }

    /** REFERR_85: amount > 5000. */
    boolean rule85Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFERR_86: feeAmount > 10000. */
    boolean rule86FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFERR_87: score >= 34. */
    boolean rule87Score(Referral referral) {
        return referral.getScore() >= 34;
    }

    /** REFERR_88: limitAmount > 5000. */
    boolean rule88LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFERR_89: priority < 8. */
    boolean rule89Priority(Referral referral) {
        return referral.getPriority() < 8;
    }

    /** REFERR_90: term > 24. */
    boolean rule90Term(Referral referral) {
        return referral.getTerm() > 24;
    }

    /** REFERR_91: ratePercent >= 25.14. */
    boolean rule91RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("25.14")) >= 0;
    }

    /** REFERR_92: attempts >= 6. */
    boolean rule92Attempts(Referral referral) {
        return referral.getAttempts() >= 6;
    }

    /** REFERR_93: amount < 5000. */
    boolean rule93Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFERR_94: feeAmount < 2500. */
    boolean rule94FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFERR_95: score > 39. */
    boolean rule95Score(Referral referral) {
        return referral.getScore() > 39;
    }

    /** REFERR_96: limitAmount < 25000. */
    boolean rule96LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFERR_97: priority < 36. */
    boolean rule97Priority(Referral referral) {
        return referral.getPriority() < 36;
    }
}
