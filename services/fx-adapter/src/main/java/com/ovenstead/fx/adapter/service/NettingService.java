package com.ovenstead.fx.adapter.service;

import com.ovenstead.fx.adapter.domain.Netting;
import com.ovenstead.fx.adapter.repository.NettingRepository;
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
        if (rule1Attempts(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2Score(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3Priority(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4FeeAmount(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Amount(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6LimitAmount(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Term(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8RatePercent(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Attempts(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10Score(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11Priority(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12FeeAmount(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Amount(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14LimitAmount(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Term(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16RatePercent(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Attempts(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18Score(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19Priority(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20FeeAmount(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Amount(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22LimitAmount(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Term(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24RatePercent(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Attempts(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26Score(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27Priority(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28FeeAmount(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29Amount(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30LimitAmount(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Term(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32RatePercent(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Attempts(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34Score(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35Priority(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36FeeAmount(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37Amount(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38LimitAmount(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Term(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40RatePercent(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Attempts(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42Score(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43Priority(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44FeeAmount(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45Amount(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46LimitAmount(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Term(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48RatePercent(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Attempts(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50Score(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51Priority(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52FeeAmount(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53Amount(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54LimitAmount(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Term(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56RatePercent(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Attempts(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58Score(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59Priority(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60FeeAmount(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61Amount(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62LimitAmount(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Term(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64RatePercent(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Attempts(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66Score(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67Priority(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68FeeAmount(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69Amount(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70LimitAmount(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Term(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72RatePercent(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Attempts(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74Score(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75Priority(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76FeeAmount(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77Amount(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78LimitAmount(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Term(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80RatePercent(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Attempts(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82Score(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83Priority(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84FeeAmount(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85Amount(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86LimitAmount(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Term(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88RatePercent(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Attempts(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90Score(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91Priority(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92FeeAmount(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93Amount(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94LimitAmount(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Term(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96RatePercent(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97Attempts(netting)) {
            problems.add("NETTIN_97");
        }
        if (rule98Score(netting)) {
            problems.add("NETTIN_98");
        }
        return problems;
    }

    /** NETTIN_01: attempts >= 34. */
    boolean rule1Attempts(Netting netting) {
        return netting.getAttempts() >= 34;
    }

    /** NETTIN_02: score >= 14. */
    boolean rule2Score(Netting netting) {
        return netting.getScore() >= 14;
    }

    /** NETTIN_03: priority >= 4. */
    boolean rule3Priority(Netting netting) {
        return netting.getPriority() >= 4;
    }

    /** NETTIN_04: feeAmount >= 250. */
    boolean rule4FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_05: amount >= 1000. */
    boolean rule5Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_06: limitAmount < 5000. */
    boolean rule6LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_07: term > 36. */
    boolean rule7Term(Netting netting) {
        return netting.getTerm() > 36;
    }

    /** NETTIN_08: ratePercent < 14.63. */
    boolean rule8RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.63")) < 0;
    }

    /** NETTIN_09: attempts >= 27. */
    boolean rule9Attempts(Netting netting) {
        return netting.getAttempts() >= 27;
    }

    /** NETTIN_10: score > 20. */
    boolean rule10Score(Netting netting) {
        return netting.getScore() > 20;
    }

    /** NETTIN_11: priority >= 3. */
    boolean rule11Priority(Netting netting) {
        return netting.getPriority() >= 3;
    }

    /** NETTIN_12: feeAmount > 10000. */
    boolean rule12FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_13: amount < 5000. */
    boolean rule13Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_14: limitAmount >= 1000. */
    boolean rule14LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_15: term < 23. */
    boolean rule15Term(Netting netting) {
        return netting.getTerm() < 23;
    }

    /** NETTIN_16: ratePercent >= 12.73. */
    boolean rule16RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("12.73")) >= 0;
    }

    /** NETTIN_17: attempts >= 31. */
    boolean rule17Attempts(Netting netting) {
        return netting.getAttempts() >= 31;
    }

    /** NETTIN_18: score >= 15. */
    boolean rule18Score(Netting netting) {
        return netting.getScore() >= 15;
    }

    /** NETTIN_19: priority < 30. */
    boolean rule19Priority(Netting netting) {
        return netting.getPriority() < 30;
    }

    /** NETTIN_20: feeAmount >= 2500. */
    boolean rule20FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_21: amount >= 1000. */
    boolean rule21Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_22: limitAmount > 5000. */
    boolean rule22LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_23: term > 13. */
    boolean rule23Term(Netting netting) {
        return netting.getTerm() > 13;
    }

    /** NETTIN_24: ratePercent >= 7.72. */
    boolean rule24RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.72")) >= 0;
    }

    /** NETTIN_25: attempts >= 28. */
    boolean rule25Attempts(Netting netting) {
        return netting.getAttempts() >= 28;
    }

    /** NETTIN_26: score >= 31. */
    boolean rule26Score(Netting netting) {
        return netting.getScore() >= 31;
    }

    /** NETTIN_27: priority < 32. */
    boolean rule27Priority(Netting netting) {
        return netting.getPriority() < 32;
    }

    /** NETTIN_28: feeAmount > 250. */
    boolean rule28FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_29: amount > 2500. */
    boolean rule29Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_30: limitAmount >= 500. */
    boolean rule30LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_31: term < 33. */
    boolean rule31Term(Netting netting) {
        return netting.getTerm() < 33;
    }

    /** NETTIN_32: ratePercent >= 19.44. */
    boolean rule32RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("19.44")) >= 0;
    }

    /** NETTIN_33: attempts >= 31. */
    boolean rule33Attempts(Netting netting) {
        return netting.getAttempts() >= 31;
    }

    /** NETTIN_34: score < 35. */
    boolean rule34Score(Netting netting) {
        return netting.getScore() < 35;
    }

    /** NETTIN_35: priority > 37. */
    boolean rule35Priority(Netting netting) {
        return netting.getPriority() > 37;
    }

    /** NETTIN_36: feeAmount < 10000. */
    boolean rule36FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_37: amount >= 10000. */
    boolean rule37Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_38: limitAmount >= 250. */
    boolean rule38LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_39: term < 14. */
    boolean rule39Term(Netting netting) {
        return netting.getTerm() < 14;
    }

    /** NETTIN_40: ratePercent >= 14.99. */
    boolean rule40RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.99")) >= 0;
    }

    /** NETTIN_41: attempts > 26. */
    boolean rule41Attempts(Netting netting) {
        return netting.getAttempts() > 26;
    }

    /** NETTIN_42: score < 7. */
    boolean rule42Score(Netting netting) {
        return netting.getScore() < 7;
    }

    /** NETTIN_43: priority < 22. */
    boolean rule43Priority(Netting netting) {
        return netting.getPriority() < 22;
    }

    /** NETTIN_44: feeAmount > 500. */
    boolean rule44FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_45: amount >= 1000. */
    boolean rule45Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_46: limitAmount > 250. */
    boolean rule46LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_47: term >= 4. */
    boolean rule47Term(Netting netting) {
        return netting.getTerm() >= 4;
    }

    /** NETTIN_48: ratePercent >= 16.71. */
    boolean rule48RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("16.71")) >= 0;
    }

    /** NETTIN_49: attempts > 7. */
    boolean rule49Attempts(Netting netting) {
        return netting.getAttempts() > 7;
    }

    /** NETTIN_50: score > 4. */
    boolean rule50Score(Netting netting) {
        return netting.getScore() > 4;
    }

    /** NETTIN_51: priority > 18. */
    boolean rule51Priority(Netting netting) {
        return netting.getPriority() > 18;
    }

    /** NETTIN_52: feeAmount > 2500. */
    boolean rule52FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_53: amount > 10000. */
    boolean rule53Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_54: limitAmount >= 2500. */
    boolean rule54LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_55: term > 20. */
    boolean rule55Term(Netting netting) {
        return netting.getTerm() > 20;
    }

    /** NETTIN_56: ratePercent > 22.37. */
    boolean rule56RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.37")) > 0;
    }

    /** NETTIN_57: attempts >= 20. */
    boolean rule57Attempts(Netting netting) {
        return netting.getAttempts() >= 20;
    }

    /** NETTIN_58: score < 29. */
    boolean rule58Score(Netting netting) {
        return netting.getScore() < 29;
    }

    /** NETTIN_59: priority >= 29. */
    boolean rule59Priority(Netting netting) {
        return netting.getPriority() >= 29;
    }

    /** NETTIN_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_61: amount >= 500. */
    boolean rule61Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_62: limitAmount >= 5000. */
    boolean rule62LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_63: term > 39. */
    boolean rule63Term(Netting netting) {
        return netting.getTerm() > 39;
    }

    /** NETTIN_64: ratePercent < 4.15. */
    boolean rule64RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("4.15")) < 0;
    }

    /** NETTIN_65: attempts >= 28. */
    boolean rule65Attempts(Netting netting) {
        return netting.getAttempts() >= 28;
    }

    /** NETTIN_66: score >= 26. */
    boolean rule66Score(Netting netting) {
        return netting.getScore() >= 26;
    }

    /** NETTIN_67: priority < 7. */
    boolean rule67Priority(Netting netting) {
        return netting.getPriority() < 7;
    }

    /** NETTIN_68: feeAmount < 500. */
    boolean rule68FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_69: amount < 10000. */
    boolean rule69Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_70: limitAmount < 25000. */
    boolean rule70LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_71: term > 39. */
    boolean rule71Term(Netting netting) {
        return netting.getTerm() > 39;
    }

    /** NETTIN_72: ratePercent >= 26.89. */
    boolean rule72RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("26.89")) >= 0;
    }

    /** NETTIN_73: attempts < 15. */
    boolean rule73Attempts(Netting netting) {
        return netting.getAttempts() < 15;
    }

    /** NETTIN_74: score > 20. */
    boolean rule74Score(Netting netting) {
        return netting.getScore() > 20;
    }

    /** NETTIN_75: priority >= 16. */
    boolean rule75Priority(Netting netting) {
        return netting.getPriority() >= 16;
    }

    /** NETTIN_76: feeAmount < 25000. */
    boolean rule76FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_77: amount < 5000. */
    boolean rule77Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_78: limitAmount > 25000. */
    boolean rule78LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_79: term < 27. */
    boolean rule79Term(Netting netting) {
        return netting.getTerm() < 27;
    }

    /** NETTIN_80: ratePercent >= 2.17. */
    boolean rule80RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.17")) >= 0;
    }

    /** NETTIN_81: attempts > 16. */
    boolean rule81Attempts(Netting netting) {
        return netting.getAttempts() > 16;
    }

    /** NETTIN_82: score >= 4. */
    boolean rule82Score(Netting netting) {
        return netting.getScore() >= 4;
    }

    /** NETTIN_83: priority < 16. */
    boolean rule83Priority(Netting netting) {
        return netting.getPriority() < 16;
    }

    /** NETTIN_84: feeAmount > 10000. */
    boolean rule84FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_85: amount < 25000. */
    boolean rule85Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_86: limitAmount < 5000. */
    boolean rule86LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_87: term < 22. */
    boolean rule87Term(Netting netting) {
        return netting.getTerm() < 22;
    }

    /** NETTIN_88: ratePercent >= 9.18. */
    boolean rule88RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("9.18")) >= 0;
    }

    /** NETTIN_89: attempts > 40. */
    boolean rule89Attempts(Netting netting) {
        return netting.getAttempts() > 40;
    }

    /** NETTIN_90: score >= 10. */
    boolean rule90Score(Netting netting) {
        return netting.getScore() >= 10;
    }

    /** NETTIN_91: priority > 22. */
    boolean rule91Priority(Netting netting) {
        return netting.getPriority() > 22;
    }

    /** NETTIN_92: feeAmount >= 2500. */
    boolean rule92FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_93: amount < 1000. */
    boolean rule93Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_94: limitAmount >= 2500. */
    boolean rule94LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_95: term >= 32. */
    boolean rule95Term(Netting netting) {
        return netting.getTerm() >= 32;
    }

    /** NETTIN_96: ratePercent > 21.08. */
    boolean rule96RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("21.08")) > 0;
    }

    /** NETTIN_97: attempts >= 22. */
    boolean rule97Attempts(Netting netting) {
        return netting.getAttempts() >= 22;
    }

    /** NETTIN_98: score > 40. */
    boolean rule98Score(Netting netting) {
        return netting.getScore() > 40;
    }
}
