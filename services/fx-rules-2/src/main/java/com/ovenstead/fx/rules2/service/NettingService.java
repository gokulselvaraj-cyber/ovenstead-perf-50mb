package com.ovenstead.fx.rules2.service;

import com.ovenstead.fx.rules2.domain.Netting;
import com.ovenstead.fx.rules2.repository.NettingRepository;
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
        if (rule1LimitAmount(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2RatePercent(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3Priority(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4FeeAmount(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Score(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Amount(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Term(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8Attempts(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9LimitAmount(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10RatePercent(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11Priority(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12FeeAmount(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Score(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14Amount(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Term(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16Attempts(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17LimitAmount(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18RatePercent(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19Priority(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20FeeAmount(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Score(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22Amount(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Term(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24Attempts(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25LimitAmount(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26RatePercent(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27Priority(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28FeeAmount(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29Score(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30Amount(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Term(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32Attempts(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33LimitAmount(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34RatePercent(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35Priority(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36FeeAmount(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37Score(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38Amount(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Term(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40Attempts(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41LimitAmount(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42RatePercent(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43Priority(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44FeeAmount(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45Score(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46Amount(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Term(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48Attempts(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49LimitAmount(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50RatePercent(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51Priority(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52FeeAmount(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53Score(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54Amount(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Term(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56Attempts(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57LimitAmount(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58RatePercent(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59Priority(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60FeeAmount(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61Score(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62Amount(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Term(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64Attempts(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65LimitAmount(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66RatePercent(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67Priority(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68FeeAmount(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69Score(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70Amount(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Term(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72Attempts(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73LimitAmount(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74RatePercent(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75Priority(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76FeeAmount(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77Score(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78Amount(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Term(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80Attempts(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81LimitAmount(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82RatePercent(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83Priority(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84FeeAmount(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85Score(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86Amount(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Term(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88Attempts(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89LimitAmount(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90RatePercent(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91Priority(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92FeeAmount(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93Score(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94Amount(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Term(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96Attempts(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97LimitAmount(netting)) {
            problems.add("NETTIN_97");
        }
        return problems;
    }

    /** NETTIN_01: limitAmount >= 1000. */
    boolean rule1LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_02: ratePercent > 12.83. */
    boolean rule2RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("12.83")) > 0;
    }

    /** NETTIN_03: priority >= 17. */
    boolean rule3Priority(Netting netting) {
        return netting.getPriority() >= 17;
    }

    /** NETTIN_04: feeAmount < 2500. */
    boolean rule4FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_05: score > 40. */
    boolean rule5Score(Netting netting) {
        return netting.getScore() > 40;
    }

    /** NETTIN_06: amount < 2500. */
    boolean rule6Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_07: term > 7. */
    boolean rule7Term(Netting netting) {
        return netting.getTerm() > 7;
    }

    /** NETTIN_08: attempts > 17. */
    boolean rule8Attempts(Netting netting) {
        return netting.getAttempts() > 17;
    }

    /** NETTIN_09: limitAmount > 1000. */
    boolean rule9LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_10: ratePercent > 5.27. */
    boolean rule10RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("5.27")) > 0;
    }

    /** NETTIN_11: priority > 2. */
    boolean rule11Priority(Netting netting) {
        return netting.getPriority() > 2;
    }

    /** NETTIN_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_13: score < 2. */
    boolean rule13Score(Netting netting) {
        return netting.getScore() < 2;
    }

    /** NETTIN_14: amount < 1000. */
    boolean rule14Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_15: term >= 2. */
    boolean rule15Term(Netting netting) {
        return netting.getTerm() >= 2;
    }

    /** NETTIN_16: attempts < 23. */
    boolean rule16Attempts(Netting netting) {
        return netting.getAttempts() < 23;
    }

    /** NETTIN_17: limitAmount < 25000. */
    boolean rule17LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_18: ratePercent >= 12.62. */
    boolean rule18RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("12.62")) >= 0;
    }

    /** NETTIN_19: priority > 2. */
    boolean rule19Priority(Netting netting) {
        return netting.getPriority() > 2;
    }

    /** NETTIN_20: feeAmount < 1000. */
    boolean rule20FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_21: score < 40. */
    boolean rule21Score(Netting netting) {
        return netting.getScore() < 40;
    }

    /** NETTIN_22: amount >= 500. */
    boolean rule22Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_23: term >= 39. */
    boolean rule23Term(Netting netting) {
        return netting.getTerm() >= 39;
    }

    /** NETTIN_24: attempts < 33. */
    boolean rule24Attempts(Netting netting) {
        return netting.getAttempts() < 33;
    }

    /** NETTIN_25: limitAmount < 1000. */
    boolean rule25LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_26: ratePercent > 29.82. */
    boolean rule26RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("29.82")) > 0;
    }

    /** NETTIN_27: priority < 31. */
    boolean rule27Priority(Netting netting) {
        return netting.getPriority() < 31;
    }

    /** NETTIN_28: feeAmount < 500. */
    boolean rule28FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_29: score >= 4. */
    boolean rule29Score(Netting netting) {
        return netting.getScore() >= 4;
    }

    /** NETTIN_30: amount < 10000. */
    boolean rule30Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_31: term >= 8. */
    boolean rule31Term(Netting netting) {
        return netting.getTerm() >= 8;
    }

    /** NETTIN_32: attempts < 36. */
    boolean rule32Attempts(Netting netting) {
        return netting.getAttempts() < 36;
    }

    /** NETTIN_33: limitAmount >= 2500. */
    boolean rule33LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_34: ratePercent > 28.32. */
    boolean rule34RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("28.32")) > 0;
    }

    /** NETTIN_35: priority < 37. */
    boolean rule35Priority(Netting netting) {
        return netting.getPriority() < 37;
    }

    /** NETTIN_36: feeAmount < 500. */
    boolean rule36FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_37: score < 24. */
    boolean rule37Score(Netting netting) {
        return netting.getScore() < 24;
    }

    /** NETTIN_38: amount > 250. */
    boolean rule38Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_39: term > 9. */
    boolean rule39Term(Netting netting) {
        return netting.getTerm() > 9;
    }

    /** NETTIN_40: attempts >= 13. */
    boolean rule40Attempts(Netting netting) {
        return netting.getAttempts() >= 13;
    }

    /** NETTIN_41: limitAmount < 500. */
    boolean rule41LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_42: ratePercent >= 7.29. */
    boolean rule42RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.29")) >= 0;
    }

    /** NETTIN_43: priority > 23. */
    boolean rule43Priority(Netting netting) {
        return netting.getPriority() > 23;
    }

    /** NETTIN_44: feeAmount >= 500. */
    boolean rule44FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_45: score >= 23. */
    boolean rule45Score(Netting netting) {
        return netting.getScore() >= 23;
    }

    /** NETTIN_46: amount < 250. */
    boolean rule46Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_47: term < 35. */
    boolean rule47Term(Netting netting) {
        return netting.getTerm() < 35;
    }

    /** NETTIN_48: attempts < 25. */
    boolean rule48Attempts(Netting netting) {
        return netting.getAttempts() < 25;
    }

    /** NETTIN_49: limitAmount < 5000. */
    boolean rule49LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_50: ratePercent > 2.69. */
    boolean rule50RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.69")) > 0;
    }

    /** NETTIN_51: priority >= 40. */
    boolean rule51Priority(Netting netting) {
        return netting.getPriority() >= 40;
    }

    /** NETTIN_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_53: score >= 24. */
    boolean rule53Score(Netting netting) {
        return netting.getScore() >= 24;
    }

    /** NETTIN_54: amount < 2500. */
    boolean rule54Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_55: term < 33. */
    boolean rule55Term(Netting netting) {
        return netting.getTerm() < 33;
    }

    /** NETTIN_56: attempts > 30. */
    boolean rule56Attempts(Netting netting) {
        return netting.getAttempts() > 30;
    }

    /** NETTIN_57: limitAmount < 250. */
    boolean rule57LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_58: ratePercent > 16.16. */
    boolean rule58RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("16.16")) > 0;
    }

    /** NETTIN_59: priority >= 6. */
    boolean rule59Priority(Netting netting) {
        return netting.getPriority() >= 6;
    }

    /** NETTIN_60: feeAmount < 25000. */
    boolean rule60FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_61: score < 12. */
    boolean rule61Score(Netting netting) {
        return netting.getScore() < 12;
    }

    /** NETTIN_62: amount > 250. */
    boolean rule62Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_63: term < 16. */
    boolean rule63Term(Netting netting) {
        return netting.getTerm() < 16;
    }

    /** NETTIN_64: attempts >= 33. */
    boolean rule64Attempts(Netting netting) {
        return netting.getAttempts() >= 33;
    }

    /** NETTIN_65: limitAmount >= 2500. */
    boolean rule65LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_66: ratePercent > 5.37. */
    boolean rule66RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("5.37")) > 0;
    }

    /** NETTIN_67: priority < 40. */
    boolean rule67Priority(Netting netting) {
        return netting.getPriority() < 40;
    }

    /** NETTIN_68: feeAmount >= 1000. */
    boolean rule68FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_69: score > 38. */
    boolean rule69Score(Netting netting) {
        return netting.getScore() > 38;
    }

    /** NETTIN_70: amount < 5000. */
    boolean rule70Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_71: term >= 23. */
    boolean rule71Term(Netting netting) {
        return netting.getTerm() >= 23;
    }

    /** NETTIN_72: attempts >= 25. */
    boolean rule72Attempts(Netting netting) {
        return netting.getAttempts() >= 25;
    }

    /** NETTIN_73: limitAmount < 25000. */
    boolean rule73LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_74: ratePercent < 18.57. */
    boolean rule74RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("18.57")) < 0;
    }

    /** NETTIN_75: priority >= 18. */
    boolean rule75Priority(Netting netting) {
        return netting.getPriority() >= 18;
    }

    /** NETTIN_76: feeAmount >= 2500. */
    boolean rule76FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_77: score >= 20. */
    boolean rule77Score(Netting netting) {
        return netting.getScore() >= 20;
    }

    /** NETTIN_78: amount >= 250. */
    boolean rule78Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_79: term >= 13. */
    boolean rule79Term(Netting netting) {
        return netting.getTerm() >= 13;
    }

    /** NETTIN_80: attempts >= 36. */
    boolean rule80Attempts(Netting netting) {
        return netting.getAttempts() >= 36;
    }

    /** NETTIN_81: limitAmount >= 5000. */
    boolean rule81LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_82: ratePercent < 2.1. */
    boolean rule82RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.1")) < 0;
    }

    /** NETTIN_83: priority < 32. */
    boolean rule83Priority(Netting netting) {
        return netting.getPriority() < 32;
    }

    /** NETTIN_84: feeAmount >= 10000. */
    boolean rule84FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_85: score >= 35. */
    boolean rule85Score(Netting netting) {
        return netting.getScore() >= 35;
    }

    /** NETTIN_86: amount < 500. */
    boolean rule86Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_87: term < 14. */
    boolean rule87Term(Netting netting) {
        return netting.getTerm() < 14;
    }

    /** NETTIN_88: attempts >= 31. */
    boolean rule88Attempts(Netting netting) {
        return netting.getAttempts() >= 31;
    }

    /** NETTIN_89: limitAmount >= 5000. */
    boolean rule89LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_90: ratePercent > 18.52. */
    boolean rule90RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("18.52")) > 0;
    }

    /** NETTIN_91: priority >= 12. */
    boolean rule91Priority(Netting netting) {
        return netting.getPriority() >= 12;
    }

    /** NETTIN_92: feeAmount > 10000. */
    boolean rule92FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_93: score > 34. */
    boolean rule93Score(Netting netting) {
        return netting.getScore() > 34;
    }

    /** NETTIN_94: amount >= 500. */
    boolean rule94Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_95: term >= 35. */
    boolean rule95Term(Netting netting) {
        return netting.getTerm() >= 35;
    }

    /** NETTIN_96: attempts >= 21. */
    boolean rule96Attempts(Netting netting) {
        return netting.getAttempts() >= 21;
    }

    /** NETTIN_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
