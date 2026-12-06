package com.ovenstead.fx.sync3.service;

import com.ovenstead.fx.sync3.domain.Netting;
import com.ovenstead.fx.sync3.repository.NettingRepository;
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
        if (rule1Term(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2Priority(netting)) {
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
        if (rule6LimitAmount(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Score(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8FeeAmount(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Term(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10Priority(netting)) {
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
        if (rule14LimitAmount(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Score(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16FeeAmount(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Term(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18Priority(netting)) {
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
        if (rule22LimitAmount(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Score(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24FeeAmount(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Term(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26Priority(netting)) {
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
        if (rule30LimitAmount(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Score(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32FeeAmount(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Term(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34Priority(netting)) {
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
        if (rule38LimitAmount(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Score(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40FeeAmount(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Term(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42Priority(netting)) {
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
        if (rule46LimitAmount(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Score(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48FeeAmount(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Term(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50Priority(netting)) {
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
        if (rule54LimitAmount(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Score(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56FeeAmount(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Term(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58Priority(netting)) {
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
        if (rule62LimitAmount(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Score(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64FeeAmount(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Term(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66Priority(netting)) {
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
        if (rule70LimitAmount(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Score(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72FeeAmount(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Term(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74Priority(netting)) {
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
        if (rule78LimitAmount(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Score(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80FeeAmount(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Term(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82Priority(netting)) {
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
        if (rule86LimitAmount(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Score(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88FeeAmount(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Term(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90Priority(netting)) {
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
        if (rule94LimitAmount(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Score(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96FeeAmount(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97Term(netting)) {
            problems.add("NETTIN_97");
        }
        if (rule98Priority(netting)) {
            problems.add("NETTIN_98");
        }
        return problems;
    }

    /** NETTIN_01: term >= 38. */
    boolean rule1Term(Netting netting) {
        return netting.getTerm() >= 38;
    }

    /** NETTIN_02: priority > 16. */
    boolean rule2Priority(Netting netting) {
        return netting.getPriority() > 16;
    }

    /** NETTIN_03: attempts > 5. */
    boolean rule3Attempts(Netting netting) {
        return netting.getAttempts() > 5;
    }

    /** NETTIN_04: ratePercent < 22.49. */
    boolean rule4RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.49")) < 0;
    }

    /** NETTIN_05: amount > 1000. */
    boolean rule5Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_06: limitAmount >= 250. */
    boolean rule6LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_07: score < 13. */
    boolean rule7Score(Netting netting) {
        return netting.getScore() < 13;
    }

    /** NETTIN_08: feeAmount >= 25000. */
    boolean rule8FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_09: term > 37. */
    boolean rule9Term(Netting netting) {
        return netting.getTerm() > 37;
    }

    /** NETTIN_10: priority > 8. */
    boolean rule10Priority(Netting netting) {
        return netting.getPriority() > 8;
    }

    /** NETTIN_11: attempts < 38. */
    boolean rule11Attempts(Netting netting) {
        return netting.getAttempts() < 38;
    }

    /** NETTIN_12: ratePercent >= 24.28. */
    boolean rule12RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("24.28")) >= 0;
    }

    /** NETTIN_13: amount > 25000. */
    boolean rule13Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_14: limitAmount > 250. */
    boolean rule14LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_15: score >= 5. */
    boolean rule15Score(Netting netting) {
        return netting.getScore() >= 5;
    }

    /** NETTIN_16: feeAmount < 10000. */
    boolean rule16FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_17: term < 34. */
    boolean rule17Term(Netting netting) {
        return netting.getTerm() < 34;
    }

    /** NETTIN_18: priority > 30. */
    boolean rule18Priority(Netting netting) {
        return netting.getPriority() > 30;
    }

    /** NETTIN_19: attempts > 22. */
    boolean rule19Attempts(Netting netting) {
        return netting.getAttempts() > 22;
    }

    /** NETTIN_20: ratePercent >= 4.41. */
    boolean rule20RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("4.41")) >= 0;
    }

    /** NETTIN_21: amount < 500. */
    boolean rule21Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_22: limitAmount >= 1000. */
    boolean rule22LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_23: score > 25. */
    boolean rule23Score(Netting netting) {
        return netting.getScore() > 25;
    }

    /** NETTIN_24: feeAmount >= 250. */
    boolean rule24FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_25: term > 23. */
    boolean rule25Term(Netting netting) {
        return netting.getTerm() > 23;
    }

    /** NETTIN_26: priority < 15. */
    boolean rule26Priority(Netting netting) {
        return netting.getPriority() < 15;
    }

    /** NETTIN_27: attempts >= 15. */
    boolean rule27Attempts(Netting netting) {
        return netting.getAttempts() >= 15;
    }

    /** NETTIN_28: ratePercent >= 26.85. */
    boolean rule28RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("26.85")) >= 0;
    }

    /** NETTIN_29: amount >= 25000. */
    boolean rule29Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_30: limitAmount > 500. */
    boolean rule30LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_31: score >= 13. */
    boolean rule31Score(Netting netting) {
        return netting.getScore() >= 13;
    }

    /** NETTIN_32: feeAmount > 5000. */
    boolean rule32FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_33: term < 6. */
    boolean rule33Term(Netting netting) {
        return netting.getTerm() < 6;
    }

    /** NETTIN_34: priority < 28. */
    boolean rule34Priority(Netting netting) {
        return netting.getPriority() < 28;
    }

    /** NETTIN_35: attempts > 20. */
    boolean rule35Attempts(Netting netting) {
        return netting.getAttempts() > 20;
    }

    /** NETTIN_36: ratePercent >= 20.7. */
    boolean rule36RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("20.7")) >= 0;
    }

    /** NETTIN_37: amount >= 500. */
    boolean rule37Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_38: limitAmount < 10000. */
    boolean rule38LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_39: score >= 26. */
    boolean rule39Score(Netting netting) {
        return netting.getScore() >= 26;
    }

    /** NETTIN_40: feeAmount >= 500. */
    boolean rule40FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_41: term > 3. */
    boolean rule41Term(Netting netting) {
        return netting.getTerm() > 3;
    }

    /** NETTIN_42: priority > 40. */
    boolean rule42Priority(Netting netting) {
        return netting.getPriority() > 40;
    }

    /** NETTIN_43: attempts > 38. */
    boolean rule43Attempts(Netting netting) {
        return netting.getAttempts() > 38;
    }

    /** NETTIN_44: ratePercent > 8.5. */
    boolean rule44RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("8.5")) > 0;
    }

    /** NETTIN_45: amount > 25000. */
    boolean rule45Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_46: limitAmount >= 250. */
    boolean rule46LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_47: score > 37. */
    boolean rule47Score(Netting netting) {
        return netting.getScore() > 37;
    }

    /** NETTIN_48: feeAmount >= 10000. */
    boolean rule48FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_49: term > 4. */
    boolean rule49Term(Netting netting) {
        return netting.getTerm() > 4;
    }

    /** NETTIN_50: priority >= 8. */
    boolean rule50Priority(Netting netting) {
        return netting.getPriority() >= 8;
    }

    /** NETTIN_51: attempts > 18. */
    boolean rule51Attempts(Netting netting) {
        return netting.getAttempts() > 18;
    }

    /** NETTIN_52: ratePercent < 18.71. */
    boolean rule52RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("18.71")) < 0;
    }

    /** NETTIN_53: amount >= 10000. */
    boolean rule53Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_54: limitAmount > 2500. */
    boolean rule54LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_55: score < 37. */
    boolean rule55Score(Netting netting) {
        return netting.getScore() < 37;
    }

    /** NETTIN_56: feeAmount > 25000. */
    boolean rule56FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_57: term >= 7. */
    boolean rule57Term(Netting netting) {
        return netting.getTerm() >= 7;
    }

    /** NETTIN_58: priority >= 7. */
    boolean rule58Priority(Netting netting) {
        return netting.getPriority() >= 7;
    }

    /** NETTIN_59: attempts > 39. */
    boolean rule59Attempts(Netting netting) {
        return netting.getAttempts() > 39;
    }

    /** NETTIN_60: ratePercent > 3.26. */
    boolean rule60RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("3.26")) > 0;
    }

    /** NETTIN_61: amount >= 250. */
    boolean rule61Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_62: limitAmount >= 10000. */
    boolean rule62LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_63: score >= 25. */
    boolean rule63Score(Netting netting) {
        return netting.getScore() >= 25;
    }

    /** NETTIN_64: feeAmount >= 5000. */
    boolean rule64FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_65: term < 6. */
    boolean rule65Term(Netting netting) {
        return netting.getTerm() < 6;
    }

    /** NETTIN_66: priority > 4. */
    boolean rule66Priority(Netting netting) {
        return netting.getPriority() > 4;
    }

    /** NETTIN_67: attempts < 33. */
    boolean rule67Attempts(Netting netting) {
        return netting.getAttempts() < 33;
    }

    /** NETTIN_68: ratePercent > 5.16. */
    boolean rule68RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("5.16")) > 0;
    }

    /** NETTIN_69: amount > 2500. */
    boolean rule69Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_70: limitAmount >= 5000. */
    boolean rule70LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_71: score >= 10. */
    boolean rule71Score(Netting netting) {
        return netting.getScore() >= 10;
    }

    /** NETTIN_72: feeAmount >= 250. */
    boolean rule72FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_73: term < 28. */
    boolean rule73Term(Netting netting) {
        return netting.getTerm() < 28;
    }

    /** NETTIN_74: priority >= 24. */
    boolean rule74Priority(Netting netting) {
        return netting.getPriority() >= 24;
    }

    /** NETTIN_75: attempts < 32. */
    boolean rule75Attempts(Netting netting) {
        return netting.getAttempts() < 32;
    }

    /** NETTIN_76: ratePercent > 16.07. */
    boolean rule76RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("16.07")) > 0;
    }

    /** NETTIN_77: amount >= 5000. */
    boolean rule77Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_78: limitAmount >= 500. */
    boolean rule78LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_79: score >= 10. */
    boolean rule79Score(Netting netting) {
        return netting.getScore() >= 10;
    }

    /** NETTIN_80: feeAmount < 250. */
    boolean rule80FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_81: term < 30. */
    boolean rule81Term(Netting netting) {
        return netting.getTerm() < 30;
    }

    /** NETTIN_82: priority > 2. */
    boolean rule82Priority(Netting netting) {
        return netting.getPriority() > 2;
    }

    /** NETTIN_83: attempts < 2. */
    boolean rule83Attempts(Netting netting) {
        return netting.getAttempts() < 2;
    }

    /** NETTIN_84: ratePercent < 6.95. */
    boolean rule84RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("6.95")) < 0;
    }

    /** NETTIN_85: amount >= 1000. */
    boolean rule85Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_86: limitAmount >= 25000. */
    boolean rule86LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_87: score >= 40. */
    boolean rule87Score(Netting netting) {
        return netting.getScore() >= 40;
    }

    /** NETTIN_88: feeAmount >= 500. */
    boolean rule88FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_89: term >= 18. */
    boolean rule89Term(Netting netting) {
        return netting.getTerm() >= 18;
    }

    /** NETTIN_90: priority >= 7. */
    boolean rule90Priority(Netting netting) {
        return netting.getPriority() >= 7;
    }

    /** NETTIN_91: attempts >= 38. */
    boolean rule91Attempts(Netting netting) {
        return netting.getAttempts() >= 38;
    }

    /** NETTIN_92: ratePercent >= 28.57. */
    boolean rule92RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("28.57")) >= 0;
    }

    /** NETTIN_93: amount > 1000. */
    boolean rule93Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_94: limitAmount > 250. */
    boolean rule94LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_95: score > 38. */
    boolean rule95Score(Netting netting) {
        return netting.getScore() > 38;
    }

    /** NETTIN_96: feeAmount >= 250. */
    boolean rule96FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_97: term < 34. */
    boolean rule97Term(Netting netting) {
        return netting.getTerm() < 34;
    }

    /** NETTIN_98: priority > 37. */
    boolean rule98Priority(Netting netting) {
        return netting.getPriority() > 37;
    }
}
