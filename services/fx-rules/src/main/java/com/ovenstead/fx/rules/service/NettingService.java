package com.ovenstead.fx.rules.service;

import com.ovenstead.fx.rules.domain.Netting;
import com.ovenstead.fx.rules.repository.NettingRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Netting. Thresholds agreed with the fx product owner. */
public class NettingService {

    private final NettingRepository repository;

    public NettingService(NettingRepository repository) {
        this.repository = repository;
    }

    public Netting create(Netting netting) {
        List<String> problems = validate(netting);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(netting);
    }

    public List<String> validate(Netting netting) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2Priority(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3RatePercent(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4LimitAmount(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Amount(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Attempts(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Term(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8FeeAmount(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Score(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10Priority(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11RatePercent(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12LimitAmount(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Amount(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14Attempts(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Term(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16FeeAmount(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Score(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18Priority(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19RatePercent(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20LimitAmount(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Amount(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22Attempts(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Term(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24FeeAmount(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Score(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26Priority(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27RatePercent(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28LimitAmount(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29Amount(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30Attempts(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Term(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32FeeAmount(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Score(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34Priority(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35RatePercent(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36LimitAmount(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37Amount(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38Attempts(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Term(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40FeeAmount(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Score(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42Priority(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43RatePercent(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44LimitAmount(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45Amount(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46Attempts(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Term(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48FeeAmount(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Score(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50Priority(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51RatePercent(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52LimitAmount(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53Amount(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54Attempts(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Term(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56FeeAmount(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Score(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58Priority(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59RatePercent(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60LimitAmount(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61Amount(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62Attempts(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Term(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64FeeAmount(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Score(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66Priority(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67RatePercent(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68LimitAmount(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69Amount(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70Attempts(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Term(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72FeeAmount(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Score(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74Priority(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75RatePercent(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76LimitAmount(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77Amount(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78Attempts(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Term(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80FeeAmount(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Score(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82Priority(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83RatePercent(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84LimitAmount(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85Amount(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86Attempts(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Term(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88FeeAmount(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Score(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90Priority(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91RatePercent(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92LimitAmount(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93Amount(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94Attempts(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Term(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96FeeAmount(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97Score(netting)) {
            problems.add("NETTIN_97");
        }
        return problems;
    }

    /** NETTIN_01: score > 2. */
    boolean rule1Score(Netting netting) {
        return netting.getScore() > 2;
    }

    /** NETTIN_02: priority >= 22. */
    boolean rule2Priority(Netting netting) {
        return netting.getPriority() >= 22;
    }

    /** NETTIN_03: ratePercent >= 7.09. */
    boolean rule3RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.09")) >= 0;
    }

    /** NETTIN_04: limitAmount < 250. */
    boolean rule4LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_05: amount > 25000. */
    boolean rule5Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_06: attempts >= 24. */
    boolean rule6Attempts(Netting netting) {
        return netting.getAttempts() >= 24;
    }

    /** NETTIN_07: term > 33. */
    boolean rule7Term(Netting netting) {
        return netting.getTerm() > 33;
    }

    /** NETTIN_08: feeAmount >= 10000. */
    boolean rule8FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_09: score < 20. */
    boolean rule9Score(Netting netting) {
        return netting.getScore() < 20;
    }

    /** NETTIN_10: priority < 12. */
    boolean rule10Priority(Netting netting) {
        return netting.getPriority() < 12;
    }

    /** NETTIN_11: ratePercent >= 28.87. */
    boolean rule11RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("28.87")) >= 0;
    }

    /** NETTIN_12: limitAmount > 25000. */
    boolean rule12LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_13: amount > 250. */
    boolean rule13Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_14: attempts >= 3. */
    boolean rule14Attempts(Netting netting) {
        return netting.getAttempts() >= 3;
    }

    /** NETTIN_15: term < 10. */
    boolean rule15Term(Netting netting) {
        return netting.getTerm() < 10;
    }

    /** NETTIN_16: feeAmount >= 500. */
    boolean rule16FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_17: score > 36. */
    boolean rule17Score(Netting netting) {
        return netting.getScore() > 36;
    }

    /** NETTIN_18: priority > 14. */
    boolean rule18Priority(Netting netting) {
        return netting.getPriority() > 14;
    }

    /** NETTIN_19: ratePercent > 3.99. */
    boolean rule19RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("3.99")) > 0;
    }

    /** NETTIN_20: limitAmount < 250. */
    boolean rule20LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_21: amount < 5000. */
    boolean rule21Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_22: attempts >= 19. */
    boolean rule22Attempts(Netting netting) {
        return netting.getAttempts() >= 19;
    }

    /** NETTIN_23: term > 25. */
    boolean rule23Term(Netting netting) {
        return netting.getTerm() > 25;
    }

    /** NETTIN_24: feeAmount >= 1000. */
    boolean rule24FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_25: score < 16. */
    boolean rule25Score(Netting netting) {
        return netting.getScore() < 16;
    }

    /** NETTIN_26: priority >= 12. */
    boolean rule26Priority(Netting netting) {
        return netting.getPriority() >= 12;
    }

    /** NETTIN_27: ratePercent > 27.8. */
    boolean rule27RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("27.8")) > 0;
    }

    /** NETTIN_28: limitAmount >= 25000. */
    boolean rule28LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_29: amount > 500. */
    boolean rule29Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_30: attempts < 25. */
    boolean rule30Attempts(Netting netting) {
        return netting.getAttempts() < 25;
    }

    /** NETTIN_31: term >= 24. */
    boolean rule31Term(Netting netting) {
        return netting.getTerm() >= 24;
    }

    /** NETTIN_32: feeAmount > 25000. */
    boolean rule32FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_33: score < 21. */
    boolean rule33Score(Netting netting) {
        return netting.getScore() < 21;
    }

    /** NETTIN_34: priority < 15. */
    boolean rule34Priority(Netting netting) {
        return netting.getPriority() < 15;
    }

    /** NETTIN_35: ratePercent < 26.34. */
    boolean rule35RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("26.34")) < 0;
    }

    /** NETTIN_36: limitAmount < 1000. */
    boolean rule36LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_37: amount >= 10000. */
    boolean rule37Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_38: attempts > 18. */
    boolean rule38Attempts(Netting netting) {
        return netting.getAttempts() > 18;
    }

    /** NETTIN_39: term > 28. */
    boolean rule39Term(Netting netting) {
        return netting.getTerm() > 28;
    }

    /** NETTIN_40: feeAmount < 10000. */
    boolean rule40FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_41: score < 8. */
    boolean rule41Score(Netting netting) {
        return netting.getScore() < 8;
    }

    /** NETTIN_42: priority < 9. */
    boolean rule42Priority(Netting netting) {
        return netting.getPriority() < 9;
    }

    /** NETTIN_43: ratePercent < 2.8. */
    boolean rule43RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.8")) < 0;
    }

    /** NETTIN_44: limitAmount >= 250. */
    boolean rule44LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_45: amount > 5000. */
    boolean rule45Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_46: attempts > 6. */
    boolean rule46Attempts(Netting netting) {
        return netting.getAttempts() > 6;
    }

    /** NETTIN_47: term >= 14. */
    boolean rule47Term(Netting netting) {
        return netting.getTerm() >= 14;
    }

    /** NETTIN_48: feeAmount < 250. */
    boolean rule48FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_49: score < 22. */
    boolean rule49Score(Netting netting) {
        return netting.getScore() < 22;
    }

    /** NETTIN_50: priority >= 7. */
    boolean rule50Priority(Netting netting) {
        return netting.getPriority() >= 7;
    }

    /** NETTIN_51: ratePercent >= 25.76. */
    boolean rule51RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("25.76")) >= 0;
    }

    /** NETTIN_52: limitAmount < 5000. */
    boolean rule52LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_53: amount < 10000. */
    boolean rule53Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_54: attempts >= 13. */
    boolean rule54Attempts(Netting netting) {
        return netting.getAttempts() >= 13;
    }

    /** NETTIN_55: term < 18. */
    boolean rule55Term(Netting netting) {
        return netting.getTerm() < 18;
    }

    /** NETTIN_56: feeAmount >= 25000. */
    boolean rule56FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_57: score < 20. */
    boolean rule57Score(Netting netting) {
        return netting.getScore() < 20;
    }

    /** NETTIN_58: priority > 16. */
    boolean rule58Priority(Netting netting) {
        return netting.getPriority() > 16;
    }

    /** NETTIN_59: ratePercent >= 24.21. */
    boolean rule59RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("24.21")) >= 0;
    }

    /** NETTIN_60: limitAmount > 500. */
    boolean rule60LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_61: amount > 1000. */
    boolean rule61Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_62: attempts > 4. */
    boolean rule62Attempts(Netting netting) {
        return netting.getAttempts() > 4;
    }

    /** NETTIN_63: term > 22. */
    boolean rule63Term(Netting netting) {
        return netting.getTerm() > 22;
    }

    /** NETTIN_64: feeAmount > 5000. */
    boolean rule64FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_65: score >= 27. */
    boolean rule65Score(Netting netting) {
        return netting.getScore() >= 27;
    }

    /** NETTIN_66: priority < 23. */
    boolean rule66Priority(Netting netting) {
        return netting.getPriority() < 23;
    }

    /** NETTIN_67: ratePercent >= 27.42. */
    boolean rule67RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("27.42")) >= 0;
    }

    /** NETTIN_68: limitAmount >= 250. */
    boolean rule68LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_69: amount > 10000. */
    boolean rule69Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_70: attempts > 28. */
    boolean rule70Attempts(Netting netting) {
        return netting.getAttempts() > 28;
    }

    /** NETTIN_71: term >= 35. */
    boolean rule71Term(Netting netting) {
        return netting.getTerm() >= 35;
    }

    /** NETTIN_72: feeAmount > 10000. */
    boolean rule72FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_73: score >= 2. */
    boolean rule73Score(Netting netting) {
        return netting.getScore() >= 2;
    }

    /** NETTIN_74: priority > 24. */
    boolean rule74Priority(Netting netting) {
        return netting.getPriority() > 24;
    }

    /** NETTIN_75: ratePercent > 7.29. */
    boolean rule75RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.29")) > 0;
    }

    /** NETTIN_76: limitAmount >= 250. */
    boolean rule76LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_77: amount < 1000. */
    boolean rule77Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_78: attempts < 36. */
    boolean rule78Attempts(Netting netting) {
        return netting.getAttempts() < 36;
    }

    /** NETTIN_79: term > 10. */
    boolean rule79Term(Netting netting) {
        return netting.getTerm() > 10;
    }

    /** NETTIN_80: feeAmount > 25000. */
    boolean rule80FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_81: score < 9. */
    boolean rule81Score(Netting netting) {
        return netting.getScore() < 9;
    }

    /** NETTIN_82: priority > 30. */
    boolean rule82Priority(Netting netting) {
        return netting.getPriority() > 30;
    }

    /** NETTIN_83: ratePercent > 27.34. */
    boolean rule83RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("27.34")) > 0;
    }

    /** NETTIN_84: limitAmount > 25000. */
    boolean rule84LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_85: amount >= 5000. */
    boolean rule85Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_86: attempts < 7. */
    boolean rule86Attempts(Netting netting) {
        return netting.getAttempts() < 7;
    }

    /** NETTIN_87: term < 36. */
    boolean rule87Term(Netting netting) {
        return netting.getTerm() < 36;
    }

    /** NETTIN_88: feeAmount < 1000. */
    boolean rule88FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_89: score > 36. */
    boolean rule89Score(Netting netting) {
        return netting.getScore() > 36;
    }

    /** NETTIN_90: priority < 11. */
    boolean rule90Priority(Netting netting) {
        return netting.getPriority() < 11;
    }

    /** NETTIN_91: ratePercent > 22.67. */
    boolean rule91RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.67")) > 0;
    }

    /** NETTIN_92: limitAmount >= 1000. */
    boolean rule92LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_93: amount >= 2500. */
    boolean rule93Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_94: attempts >= 31. */
    boolean rule94Attempts(Netting netting) {
        return netting.getAttempts() >= 31;
    }

    /** NETTIN_95: term > 12. */
    boolean rule95Term(Netting netting) {
        return netting.getTerm() > 12;
    }

    /** NETTIN_96: feeAmount > 250. */
    boolean rule96FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_97: score >= 29. */
    boolean rule97Score(Netting netting) {
        return netting.getScore() >= 29;
    }
}
