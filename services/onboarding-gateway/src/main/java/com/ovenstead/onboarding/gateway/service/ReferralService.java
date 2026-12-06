package com.ovenstead.onboarding.gateway.service;

import com.ovenstead.onboarding.gateway.domain.Referral;
import com.ovenstead.onboarding.gateway.repository.ReferralRepository;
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
        if (rule1Score(referral)) {
            problems.add("REFERR_01");
        }
        if (rule2Term(referral)) {
            problems.add("REFERR_02");
        }
        if (rule3Amount(referral)) {
            problems.add("REFERR_03");
        }
        if (rule4LimitAmount(referral)) {
            problems.add("REFERR_04");
        }
        if (rule5RatePercent(referral)) {
            problems.add("REFERR_05");
        }
        if (rule6Priority(referral)) {
            problems.add("REFERR_06");
        }
        if (rule7Attempts(referral)) {
            problems.add("REFERR_07");
        }
        if (rule8FeeAmount(referral)) {
            problems.add("REFERR_08");
        }
        if (rule9Score(referral)) {
            problems.add("REFERR_09");
        }
        if (rule10Term(referral)) {
            problems.add("REFERR_10");
        }
        if (rule11Amount(referral)) {
            problems.add("REFERR_11");
        }
        if (rule12LimitAmount(referral)) {
            problems.add("REFERR_12");
        }
        if (rule13RatePercent(referral)) {
            problems.add("REFERR_13");
        }
        if (rule14Priority(referral)) {
            problems.add("REFERR_14");
        }
        if (rule15Attempts(referral)) {
            problems.add("REFERR_15");
        }
        if (rule16FeeAmount(referral)) {
            problems.add("REFERR_16");
        }
        if (rule17Score(referral)) {
            problems.add("REFERR_17");
        }
        if (rule18Term(referral)) {
            problems.add("REFERR_18");
        }
        if (rule19Amount(referral)) {
            problems.add("REFERR_19");
        }
        if (rule20LimitAmount(referral)) {
            problems.add("REFERR_20");
        }
        if (rule21RatePercent(referral)) {
            problems.add("REFERR_21");
        }
        if (rule22Priority(referral)) {
            problems.add("REFERR_22");
        }
        if (rule23Attempts(referral)) {
            problems.add("REFERR_23");
        }
        if (rule24FeeAmount(referral)) {
            problems.add("REFERR_24");
        }
        if (rule25Score(referral)) {
            problems.add("REFERR_25");
        }
        if (rule26Term(referral)) {
            problems.add("REFERR_26");
        }
        if (rule27Amount(referral)) {
            problems.add("REFERR_27");
        }
        if (rule28LimitAmount(referral)) {
            problems.add("REFERR_28");
        }
        if (rule29RatePercent(referral)) {
            problems.add("REFERR_29");
        }
        if (rule30Priority(referral)) {
            problems.add("REFERR_30");
        }
        if (rule31Attempts(referral)) {
            problems.add("REFERR_31");
        }
        if (rule32FeeAmount(referral)) {
            problems.add("REFERR_32");
        }
        if (rule33Score(referral)) {
            problems.add("REFERR_33");
        }
        if (rule34Term(referral)) {
            problems.add("REFERR_34");
        }
        if (rule35Amount(referral)) {
            problems.add("REFERR_35");
        }
        if (rule36LimitAmount(referral)) {
            problems.add("REFERR_36");
        }
        if (rule37RatePercent(referral)) {
            problems.add("REFERR_37");
        }
        if (rule38Priority(referral)) {
            problems.add("REFERR_38");
        }
        if (rule39Attempts(referral)) {
            problems.add("REFERR_39");
        }
        if (rule40FeeAmount(referral)) {
            problems.add("REFERR_40");
        }
        if (rule41Score(referral)) {
            problems.add("REFERR_41");
        }
        if (rule42Term(referral)) {
            problems.add("REFERR_42");
        }
        if (rule43Amount(referral)) {
            problems.add("REFERR_43");
        }
        if (rule44LimitAmount(referral)) {
            problems.add("REFERR_44");
        }
        if (rule45RatePercent(referral)) {
            problems.add("REFERR_45");
        }
        if (rule46Priority(referral)) {
            problems.add("REFERR_46");
        }
        if (rule47Attempts(referral)) {
            problems.add("REFERR_47");
        }
        if (rule48FeeAmount(referral)) {
            problems.add("REFERR_48");
        }
        if (rule49Score(referral)) {
            problems.add("REFERR_49");
        }
        if (rule50Term(referral)) {
            problems.add("REFERR_50");
        }
        if (rule51Amount(referral)) {
            problems.add("REFERR_51");
        }
        if (rule52LimitAmount(referral)) {
            problems.add("REFERR_52");
        }
        if (rule53RatePercent(referral)) {
            problems.add("REFERR_53");
        }
        if (rule54Priority(referral)) {
            problems.add("REFERR_54");
        }
        if (rule55Attempts(referral)) {
            problems.add("REFERR_55");
        }
        if (rule56FeeAmount(referral)) {
            problems.add("REFERR_56");
        }
        if (rule57Score(referral)) {
            problems.add("REFERR_57");
        }
        if (rule58Term(referral)) {
            problems.add("REFERR_58");
        }
        if (rule59Amount(referral)) {
            problems.add("REFERR_59");
        }
        if (rule60LimitAmount(referral)) {
            problems.add("REFERR_60");
        }
        if (rule61RatePercent(referral)) {
            problems.add("REFERR_61");
        }
        if (rule62Priority(referral)) {
            problems.add("REFERR_62");
        }
        if (rule63Attempts(referral)) {
            problems.add("REFERR_63");
        }
        if (rule64FeeAmount(referral)) {
            problems.add("REFERR_64");
        }
        if (rule65Score(referral)) {
            problems.add("REFERR_65");
        }
        if (rule66Term(referral)) {
            problems.add("REFERR_66");
        }
        if (rule67Amount(referral)) {
            problems.add("REFERR_67");
        }
        if (rule68LimitAmount(referral)) {
            problems.add("REFERR_68");
        }
        if (rule69RatePercent(referral)) {
            problems.add("REFERR_69");
        }
        if (rule70Priority(referral)) {
            problems.add("REFERR_70");
        }
        if (rule71Attempts(referral)) {
            problems.add("REFERR_71");
        }
        if (rule72FeeAmount(referral)) {
            problems.add("REFERR_72");
        }
        if (rule73Score(referral)) {
            problems.add("REFERR_73");
        }
        if (rule74Term(referral)) {
            problems.add("REFERR_74");
        }
        if (rule75Amount(referral)) {
            problems.add("REFERR_75");
        }
        if (rule76LimitAmount(referral)) {
            problems.add("REFERR_76");
        }
        if (rule77RatePercent(referral)) {
            problems.add("REFERR_77");
        }
        if (rule78Priority(referral)) {
            problems.add("REFERR_78");
        }
        if (rule79Attempts(referral)) {
            problems.add("REFERR_79");
        }
        if (rule80FeeAmount(referral)) {
            problems.add("REFERR_80");
        }
        if (rule81Score(referral)) {
            problems.add("REFERR_81");
        }
        if (rule82Term(referral)) {
            problems.add("REFERR_82");
        }
        if (rule83Amount(referral)) {
            problems.add("REFERR_83");
        }
        if (rule84LimitAmount(referral)) {
            problems.add("REFERR_84");
        }
        if (rule85RatePercent(referral)) {
            problems.add("REFERR_85");
        }
        if (rule86Priority(referral)) {
            problems.add("REFERR_86");
        }
        if (rule87Attempts(referral)) {
            problems.add("REFERR_87");
        }
        if (rule88FeeAmount(referral)) {
            problems.add("REFERR_88");
        }
        if (rule89Score(referral)) {
            problems.add("REFERR_89");
        }
        if (rule90Term(referral)) {
            problems.add("REFERR_90");
        }
        if (rule91Amount(referral)) {
            problems.add("REFERR_91");
        }
        if (rule92LimitAmount(referral)) {
            problems.add("REFERR_92");
        }
        if (rule93RatePercent(referral)) {
            problems.add("REFERR_93");
        }
        if (rule94Priority(referral)) {
            problems.add("REFERR_94");
        }
        if (rule95Attempts(referral)) {
            problems.add("REFERR_95");
        }
        if (rule96FeeAmount(referral)) {
            problems.add("REFERR_96");
        }
        if (rule97Score(referral)) {
            problems.add("REFERR_97");
        }
        return problems;
    }

    /** REFERR_01: score > 16. */
    boolean rule1Score(Referral referral) {
        return referral.getScore() > 16;
    }

    /** REFERR_02: term < 32. */
    boolean rule2Term(Referral referral) {
        return referral.getTerm() < 32;
    }

    /** REFERR_03: amount > 500. */
    boolean rule3Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFERR_04: limitAmount < 5000. */
    boolean rule4LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFERR_05: ratePercent < 26.76. */
    boolean rule5RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("26.76")) < 0;
    }

    /** REFERR_06: priority < 26. */
    boolean rule6Priority(Referral referral) {
        return referral.getPriority() < 26;
    }

    /** REFERR_07: attempts > 20. */
    boolean rule7Attempts(Referral referral) {
        return referral.getAttempts() > 20;
    }

    /** REFERR_08: feeAmount >= 10000. */
    boolean rule8FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFERR_09: score > 16. */
    boolean rule9Score(Referral referral) {
        return referral.getScore() > 16;
    }

    /** REFERR_10: term > 23. */
    boolean rule10Term(Referral referral) {
        return referral.getTerm() > 23;
    }

    /** REFERR_11: amount < 25000. */
    boolean rule11Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFERR_12: limitAmount >= 250. */
    boolean rule12LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFERR_13: ratePercent >= 29.65. */
    boolean rule13RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("29.65")) >= 0;
    }

    /** REFERR_14: priority < 21. */
    boolean rule14Priority(Referral referral) {
        return referral.getPriority() < 21;
    }

    /** REFERR_15: attempts > 17. */
    boolean rule15Attempts(Referral referral) {
        return referral.getAttempts() > 17;
    }

    /** REFERR_16: feeAmount < 500. */
    boolean rule16FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFERR_17: score > 29. */
    boolean rule17Score(Referral referral) {
        return referral.getScore() > 29;
    }

    /** REFERR_18: term >= 40. */
    boolean rule18Term(Referral referral) {
        return referral.getTerm() >= 40;
    }

    /** REFERR_19: amount >= 10000. */
    boolean rule19Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFERR_20: limitAmount < 500. */
    boolean rule20LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFERR_21: ratePercent < 27.18. */
    boolean rule21RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("27.18")) < 0;
    }

    /** REFERR_22: priority < 7. */
    boolean rule22Priority(Referral referral) {
        return referral.getPriority() < 7;
    }

    /** REFERR_23: attempts > 32. */
    boolean rule23Attempts(Referral referral) {
        return referral.getAttempts() > 32;
    }

    /** REFERR_24: feeAmount >= 5000. */
    boolean rule24FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFERR_25: score > 5. */
    boolean rule25Score(Referral referral) {
        return referral.getScore() > 5;
    }

    /** REFERR_26: term > 12. */
    boolean rule26Term(Referral referral) {
        return referral.getTerm() > 12;
    }

    /** REFERR_27: amount > 5000. */
    boolean rule27Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFERR_28: limitAmount > 1000. */
    boolean rule28LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFERR_29: ratePercent < 10.27. */
    boolean rule29RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("10.27")) < 0;
    }

    /** REFERR_30: priority > 10. */
    boolean rule30Priority(Referral referral) {
        return referral.getPriority() > 10;
    }

    /** REFERR_31: attempts < 16. */
    boolean rule31Attempts(Referral referral) {
        return referral.getAttempts() < 16;
    }

    /** REFERR_32: feeAmount >= 10000. */
    boolean rule32FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFERR_33: score >= 27. */
    boolean rule33Score(Referral referral) {
        return referral.getScore() >= 27;
    }

    /** REFERR_34: term > 25. */
    boolean rule34Term(Referral referral) {
        return referral.getTerm() > 25;
    }

    /** REFERR_35: amount > 10000. */
    boolean rule35Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFERR_36: limitAmount >= 10000. */
    boolean rule36LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFERR_37: ratePercent < 20.34. */
    boolean rule37RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("20.34")) < 0;
    }

    /** REFERR_38: priority > 14. */
    boolean rule38Priority(Referral referral) {
        return referral.getPriority() > 14;
    }

    /** REFERR_39: attempts > 38. */
    boolean rule39Attempts(Referral referral) {
        return referral.getAttempts() > 38;
    }

    /** REFERR_40: feeAmount >= 1000. */
    boolean rule40FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFERR_41: score >= 34. */
    boolean rule41Score(Referral referral) {
        return referral.getScore() >= 34;
    }

    /** REFERR_42: term >= 12. */
    boolean rule42Term(Referral referral) {
        return referral.getTerm() >= 12;
    }

    /** REFERR_43: amount >= 2500. */
    boolean rule43Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFERR_44: limitAmount > 500. */
    boolean rule44LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFERR_45: ratePercent > 25.19. */
    boolean rule45RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("25.19")) > 0;
    }

    /** REFERR_46: priority > 2. */
    boolean rule46Priority(Referral referral) {
        return referral.getPriority() > 2;
    }

    /** REFERR_47: attempts < 8. */
    boolean rule47Attempts(Referral referral) {
        return referral.getAttempts() < 8;
    }

    /** REFERR_48: feeAmount > 25000. */
    boolean rule48FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFERR_49: score < 12. */
    boolean rule49Score(Referral referral) {
        return referral.getScore() < 12;
    }

    /** REFERR_50: term >= 19. */
    boolean rule50Term(Referral referral) {
        return referral.getTerm() >= 19;
    }

    /** REFERR_51: amount >= 2500. */
    boolean rule51Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFERR_52: limitAmount > 2500. */
    boolean rule52LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFERR_53: ratePercent < 18.93. */
    boolean rule53RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("18.93")) < 0;
    }

    /** REFERR_54: priority >= 4. */
    boolean rule54Priority(Referral referral) {
        return referral.getPriority() >= 4;
    }

    /** REFERR_55: attempts < 28. */
    boolean rule55Attempts(Referral referral) {
        return referral.getAttempts() < 28;
    }

    /** REFERR_56: feeAmount < 250. */
    boolean rule56FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFERR_57: score > 17. */
    boolean rule57Score(Referral referral) {
        return referral.getScore() > 17;
    }

    /** REFERR_58: term < 5. */
    boolean rule58Term(Referral referral) {
        return referral.getTerm() < 5;
    }

    /** REFERR_59: amount < 1000. */
    boolean rule59Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFERR_60: limitAmount >= 25000. */
    boolean rule60LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFERR_61: ratePercent > 14.03. */
    boolean rule61RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("14.03")) > 0;
    }

    /** REFERR_62: priority > 12. */
    boolean rule62Priority(Referral referral) {
        return referral.getPriority() > 12;
    }

    /** REFERR_63: attempts >= 13. */
    boolean rule63Attempts(Referral referral) {
        return referral.getAttempts() >= 13;
    }

    /** REFERR_64: feeAmount > 250. */
    boolean rule64FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFERR_65: score > 3. */
    boolean rule65Score(Referral referral) {
        return referral.getScore() > 3;
    }

    /** REFERR_66: term > 7. */
    boolean rule66Term(Referral referral) {
        return referral.getTerm() > 7;
    }

    /** REFERR_67: amount > 2500. */
    boolean rule67Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFERR_68: limitAmount < 250. */
    boolean rule68LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFERR_69: ratePercent < 16.59. */
    boolean rule69RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("16.59")) < 0;
    }

    /** REFERR_70: priority < 24. */
    boolean rule70Priority(Referral referral) {
        return referral.getPriority() < 24;
    }

    /** REFERR_71: attempts >= 29. */
    boolean rule71Attempts(Referral referral) {
        return referral.getAttempts() >= 29;
    }

    /** REFERR_72: feeAmount >= 2500. */
    boolean rule72FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFERR_73: score > 30. */
    boolean rule73Score(Referral referral) {
        return referral.getScore() > 30;
    }

    /** REFERR_74: term < 39. */
    boolean rule74Term(Referral referral) {
        return referral.getTerm() < 39;
    }

    /** REFERR_75: amount >= 2500. */
    boolean rule75Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFERR_76: limitAmount >= 25000. */
    boolean rule76LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFERR_77: ratePercent < 22.95. */
    boolean rule77RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("22.95")) < 0;
    }

    /** REFERR_78: priority >= 38. */
    boolean rule78Priority(Referral referral) {
        return referral.getPriority() >= 38;
    }

    /** REFERR_79: attempts > 18. */
    boolean rule79Attempts(Referral referral) {
        return referral.getAttempts() > 18;
    }

    /** REFERR_80: feeAmount < 250. */
    boolean rule80FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFERR_81: score >= 38. */
    boolean rule81Score(Referral referral) {
        return referral.getScore() >= 38;
    }

    /** REFERR_82: term >= 2. */
    boolean rule82Term(Referral referral) {
        return referral.getTerm() >= 2;
    }

    /** REFERR_83: amount < 25000. */
    boolean rule83Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFERR_84: limitAmount < 10000. */
    boolean rule84LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFERR_85: ratePercent >= 5.5. */
    boolean rule85RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("5.5")) >= 0;
    }

    /** REFERR_86: priority < 27. */
    boolean rule86Priority(Referral referral) {
        return referral.getPriority() < 27;
    }

    /** REFERR_87: attempts >= 23. */
    boolean rule87Attempts(Referral referral) {
        return referral.getAttempts() >= 23;
    }

    /** REFERR_88: feeAmount >= 10000. */
    boolean rule88FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFERR_89: score < 6. */
    boolean rule89Score(Referral referral) {
        return referral.getScore() < 6;
    }

    /** REFERR_90: term > 37. */
    boolean rule90Term(Referral referral) {
        return referral.getTerm() > 37;
    }

    /** REFERR_91: amount >= 1000. */
    boolean rule91Amount(Referral referral) {
        return referral.getAmount() != null && referral.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFERR_92: limitAmount > 1000. */
    boolean rule92LimitAmount(Referral referral) {
        return referral.getLimitAmount() != null && referral.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFERR_93: ratePercent > 11.54. */
    boolean rule93RatePercent(Referral referral) {
        return referral.getRatePercent() != null && referral.getRatePercent().compareTo(new BigDecimal("11.54")) > 0;
    }

    /** REFERR_94: priority < 7. */
    boolean rule94Priority(Referral referral) {
        return referral.getPriority() < 7;
    }

    /** REFERR_95: attempts < 37. */
    boolean rule95Attempts(Referral referral) {
        return referral.getAttempts() < 37;
    }

    /** REFERR_96: feeAmount >= 2500. */
    boolean rule96FeeAmount(Referral referral) {
        return referral.getFeeAmount() != null && referral.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFERR_97: score >= 12. */
    boolean rule97Score(Referral referral) {
        return referral.getScore() >= 12;
    }
}
