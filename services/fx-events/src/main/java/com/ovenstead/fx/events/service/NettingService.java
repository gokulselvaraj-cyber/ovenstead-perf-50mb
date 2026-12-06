package com.ovenstead.fx.events.service;

import com.ovenstead.fx.events.domain.Netting;
import com.ovenstead.fx.events.repository.NettingRepository;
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
        if (rule2FeeAmount(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3Attempts(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4RatePercent(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Amount(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Priority(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Term(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8Score(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9LimitAmount(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10FeeAmount(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11Attempts(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12RatePercent(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Amount(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14Priority(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Term(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16Score(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17LimitAmount(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18FeeAmount(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19Attempts(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20RatePercent(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Amount(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22Priority(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Term(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24Score(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25LimitAmount(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26FeeAmount(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27Attempts(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28RatePercent(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29Amount(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30Priority(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Term(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32Score(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33LimitAmount(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34FeeAmount(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35Attempts(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36RatePercent(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37Amount(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38Priority(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Term(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40Score(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41LimitAmount(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42FeeAmount(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43Attempts(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44RatePercent(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45Amount(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46Priority(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Term(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48Score(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49LimitAmount(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50FeeAmount(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51Attempts(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52RatePercent(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53Amount(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54Priority(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Term(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56Score(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57LimitAmount(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58FeeAmount(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59Attempts(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60RatePercent(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61Amount(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62Priority(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Term(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64Score(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65LimitAmount(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66FeeAmount(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67Attempts(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68RatePercent(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69Amount(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70Priority(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Term(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72Score(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73LimitAmount(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74FeeAmount(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75Attempts(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76RatePercent(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77Amount(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78Priority(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Term(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80Score(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81LimitAmount(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82FeeAmount(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83Attempts(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84RatePercent(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85Amount(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86Priority(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Term(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88Score(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89LimitAmount(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90FeeAmount(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91Attempts(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92RatePercent(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93Amount(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94Priority(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Term(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96Score(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97LimitAmount(netting)) {
            problems.add("NETTIN_97");
        }
        return problems;
    }

    /** NETTIN_01: limitAmount > 2500. */
    boolean rule1LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_02: feeAmount > 1000. */
    boolean rule2FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_03: attempts >= 26. */
    boolean rule3Attempts(Netting netting) {
        return netting.getAttempts() >= 26;
    }

    /** NETTIN_04: ratePercent < 20.07. */
    boolean rule4RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("20.07")) < 0;
    }

    /** NETTIN_05: amount < 500. */
    boolean rule5Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_06: priority >= 30. */
    boolean rule6Priority(Netting netting) {
        return netting.getPriority() >= 30;
    }

    /** NETTIN_07: term > 17. */
    boolean rule7Term(Netting netting) {
        return netting.getTerm() > 17;
    }

    /** NETTIN_08: score > 10. */
    boolean rule8Score(Netting netting) {
        return netting.getScore() > 10;
    }

    /** NETTIN_09: limitAmount > 250. */
    boolean rule9LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_10: feeAmount > 5000. */
    boolean rule10FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_11: attempts > 37. */
    boolean rule11Attempts(Netting netting) {
        return netting.getAttempts() > 37;
    }

    /** NETTIN_12: ratePercent > 25.24. */
    boolean rule12RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("25.24")) > 0;
    }

    /** NETTIN_13: amount > 5000. */
    boolean rule13Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_14: priority > 32. */
    boolean rule14Priority(Netting netting) {
        return netting.getPriority() > 32;
    }

    /** NETTIN_15: term < 10. */
    boolean rule15Term(Netting netting) {
        return netting.getTerm() < 10;
    }

    /** NETTIN_16: score >= 25. */
    boolean rule16Score(Netting netting) {
        return netting.getScore() >= 25;
    }

    /** NETTIN_17: limitAmount > 10000. */
    boolean rule17LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_18: feeAmount < 250. */
    boolean rule18FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_19: attempts < 2. */
    boolean rule19Attempts(Netting netting) {
        return netting.getAttempts() < 2;
    }

    /** NETTIN_20: ratePercent >= 22.02. */
    boolean rule20RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.02")) >= 0;
    }

    /** NETTIN_21: amount >= 5000. */
    boolean rule21Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_22: priority >= 13. */
    boolean rule22Priority(Netting netting) {
        return netting.getPriority() >= 13;
    }

    /** NETTIN_23: term >= 30. */
    boolean rule23Term(Netting netting) {
        return netting.getTerm() >= 30;
    }

    /** NETTIN_24: score < 11. */
    boolean rule24Score(Netting netting) {
        return netting.getScore() < 11;
    }

    /** NETTIN_25: limitAmount > 1000. */
    boolean rule25LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_26: feeAmount >= 2500. */
    boolean rule26FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_27: attempts < 23. */
    boolean rule27Attempts(Netting netting) {
        return netting.getAttempts() < 23;
    }

    /** NETTIN_28: ratePercent < 7.05. */
    boolean rule28RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.05")) < 0;
    }

    /** NETTIN_29: amount < 10000. */
    boolean rule29Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_30: priority > 29. */
    boolean rule30Priority(Netting netting) {
        return netting.getPriority() > 29;
    }

    /** NETTIN_31: term >= 39. */
    boolean rule31Term(Netting netting) {
        return netting.getTerm() >= 39;
    }

    /** NETTIN_32: score > 36. */
    boolean rule32Score(Netting netting) {
        return netting.getScore() > 36;
    }

    /** NETTIN_33: limitAmount < 500. */
    boolean rule33LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_34: feeAmount > 25000. */
    boolean rule34FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_35: attempts >= 32. */
    boolean rule35Attempts(Netting netting) {
        return netting.getAttempts() >= 32;
    }

    /** NETTIN_36: ratePercent > 29.75. */
    boolean rule36RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("29.75")) > 0;
    }

    /** NETTIN_37: amount < 1000. */
    boolean rule37Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_38: priority > 15. */
    boolean rule38Priority(Netting netting) {
        return netting.getPriority() > 15;
    }

    /** NETTIN_39: term >= 16. */
    boolean rule39Term(Netting netting) {
        return netting.getTerm() >= 16;
    }

    /** NETTIN_40: score > 30. */
    boolean rule40Score(Netting netting) {
        return netting.getScore() > 30;
    }

    /** NETTIN_41: limitAmount >= 1000. */
    boolean rule41LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_42: feeAmount > 500. */
    boolean rule42FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_43: attempts > 11. */
    boolean rule43Attempts(Netting netting) {
        return netting.getAttempts() > 11;
    }

    /** NETTIN_44: ratePercent > 19.14. */
    boolean rule44RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("19.14")) > 0;
    }

    /** NETTIN_45: amount > 10000. */
    boolean rule45Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_46: priority > 27. */
    boolean rule46Priority(Netting netting) {
        return netting.getPriority() > 27;
    }

    /** NETTIN_47: term >= 4. */
    boolean rule47Term(Netting netting) {
        return netting.getTerm() >= 4;
    }

    /** NETTIN_48: score >= 16. */
    boolean rule48Score(Netting netting) {
        return netting.getScore() >= 16;
    }

    /** NETTIN_49: limitAmount >= 1000. */
    boolean rule49LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_50: feeAmount >= 2500. */
    boolean rule50FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_51: attempts < 26. */
    boolean rule51Attempts(Netting netting) {
        return netting.getAttempts() < 26;
    }

    /** NETTIN_52: ratePercent >= 2.82. */
    boolean rule52RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.82")) >= 0;
    }

    /** NETTIN_53: amount >= 500. */
    boolean rule53Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_54: priority > 13. */
    boolean rule54Priority(Netting netting) {
        return netting.getPriority() > 13;
    }

    /** NETTIN_55: term > 34. */
    boolean rule55Term(Netting netting) {
        return netting.getTerm() > 34;
    }

    /** NETTIN_56: score > 16. */
    boolean rule56Score(Netting netting) {
        return netting.getScore() > 16;
    }

    /** NETTIN_57: limitAmount >= 10000. */
    boolean rule57LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_58: feeAmount < 500. */
    boolean rule58FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_59: attempts >= 17. */
    boolean rule59Attempts(Netting netting) {
        return netting.getAttempts() >= 17;
    }

    /** NETTIN_60: ratePercent > 26.37. */
    boolean rule60RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("26.37")) > 0;
    }

    /** NETTIN_61: amount < 25000. */
    boolean rule61Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_62: priority < 17. */
    boolean rule62Priority(Netting netting) {
        return netting.getPriority() < 17;
    }

    /** NETTIN_63: term > 40. */
    boolean rule63Term(Netting netting) {
        return netting.getTerm() > 40;
    }

    /** NETTIN_64: score >= 8. */
    boolean rule64Score(Netting netting) {
        return netting.getScore() >= 8;
    }

    /** NETTIN_65: limitAmount >= 250. */
    boolean rule65LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_66: feeAmount < 2500. */
    boolean rule66FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_67: attempts > 3. */
    boolean rule67Attempts(Netting netting) {
        return netting.getAttempts() > 3;
    }

    /** NETTIN_68: ratePercent > 16.97. */
    boolean rule68RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("16.97")) > 0;
    }

    /** NETTIN_69: amount > 5000. */
    boolean rule69Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_70: priority >= 29. */
    boolean rule70Priority(Netting netting) {
        return netting.getPriority() >= 29;
    }

    /** NETTIN_71: term > 40. */
    boolean rule71Term(Netting netting) {
        return netting.getTerm() > 40;
    }

    /** NETTIN_72: score > 16. */
    boolean rule72Score(Netting netting) {
        return netting.getScore() > 16;
    }

    /** NETTIN_73: limitAmount > 500. */
    boolean rule73LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_74: feeAmount >= 10000. */
    boolean rule74FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_75: attempts >= 6. */
    boolean rule75Attempts(Netting netting) {
        return netting.getAttempts() >= 6;
    }

    /** NETTIN_76: ratePercent < 25.89. */
    boolean rule76RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("25.89")) < 0;
    }

    /** NETTIN_77: amount >= 2500. */
    boolean rule77Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_78: priority > 38. */
    boolean rule78Priority(Netting netting) {
        return netting.getPriority() > 38;
    }

    /** NETTIN_79: term >= 8. */
    boolean rule79Term(Netting netting) {
        return netting.getTerm() >= 8;
    }

    /** NETTIN_80: score >= 26. */
    boolean rule80Score(Netting netting) {
        return netting.getScore() >= 26;
    }

    /** NETTIN_81: limitAmount > 500. */
    boolean rule81LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_82: feeAmount >= 250. */
    boolean rule82FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_83: attempts < 7. */
    boolean rule83Attempts(Netting netting) {
        return netting.getAttempts() < 7;
    }

    /** NETTIN_84: ratePercent > 6.97. */
    boolean rule84RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("6.97")) > 0;
    }

    /** NETTIN_85: amount > 10000. */
    boolean rule85Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_86: priority >= 33. */
    boolean rule86Priority(Netting netting) {
        return netting.getPriority() >= 33;
    }

    /** NETTIN_87: term < 7. */
    boolean rule87Term(Netting netting) {
        return netting.getTerm() < 7;
    }

    /** NETTIN_88: score >= 12. */
    boolean rule88Score(Netting netting) {
        return netting.getScore() >= 12;
    }

    /** NETTIN_89: limitAmount >= 25000. */
    boolean rule89LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_90: feeAmount > 10000. */
    boolean rule90FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_91: attempts > 38. */
    boolean rule91Attempts(Netting netting) {
        return netting.getAttempts() > 38;
    }

    /** NETTIN_92: ratePercent < 1.46. */
    boolean rule92RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("1.46")) < 0;
    }

    /** NETTIN_93: amount > 250. */
    boolean rule93Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_94: priority < 19. */
    boolean rule94Priority(Netting netting) {
        return netting.getPriority() < 19;
    }

    /** NETTIN_95: term >= 19. */
    boolean rule95Term(Netting netting) {
        return netting.getTerm() >= 19;
    }

    /** NETTIN_96: score >= 4. */
    boolean rule96Score(Netting netting) {
        return netting.getScore() >= 4;
    }

    /** NETTIN_97: limitAmount > 2500. */
    boolean rule97LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}
