package com.ovenstead.fx.rules3.service;

import com.ovenstead.fx.rules3.domain.Netting;
import com.ovenstead.fx.rules3.repository.NettingRepository;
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
        if (rule1Amount(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2FeeAmount(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3Attempts(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4Term(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5RatePercent(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Score(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7LimitAmount(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8Priority(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Amount(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10FeeAmount(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11Attempts(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12Term(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13RatePercent(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14Score(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15LimitAmount(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16Priority(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Amount(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18FeeAmount(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19Attempts(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20Term(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21RatePercent(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22Score(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23LimitAmount(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24Priority(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Amount(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26FeeAmount(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27Attempts(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28Term(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29RatePercent(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30Score(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31LimitAmount(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32Priority(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Amount(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34FeeAmount(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35Attempts(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36Term(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37RatePercent(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38Score(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39LimitAmount(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40Priority(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Amount(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42FeeAmount(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43Attempts(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44Term(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45RatePercent(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46Score(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47LimitAmount(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48Priority(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Amount(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50FeeAmount(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51Attempts(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52Term(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53RatePercent(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54Score(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55LimitAmount(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56Priority(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Amount(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58FeeAmount(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59Attempts(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60Term(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61RatePercent(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62Score(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63LimitAmount(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64Priority(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Amount(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66FeeAmount(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67Attempts(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68Term(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69RatePercent(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70Score(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71LimitAmount(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72Priority(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Amount(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74FeeAmount(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75Attempts(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76Term(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77RatePercent(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78Score(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79LimitAmount(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80Priority(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Amount(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82FeeAmount(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83Attempts(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84Term(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85RatePercent(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86Score(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87LimitAmount(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88Priority(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Amount(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90FeeAmount(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91Attempts(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92Term(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93RatePercent(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94Score(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95LimitAmount(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96Priority(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97Amount(netting)) {
            problems.add("NETTIN_97");
        }
        return problems;
    }

    /** NETTIN_01: amount < 1000. */
    boolean rule1Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_02: feeAmount < 2500. */
    boolean rule2FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_03: attempts >= 31. */
    boolean rule3Attempts(Netting netting) {
        return netting.getAttempts() >= 31;
    }

    /** NETTIN_04: term >= 7. */
    boolean rule4Term(Netting netting) {
        return netting.getTerm() >= 7;
    }

    /** NETTIN_05: ratePercent < 18.51. */
    boolean rule5RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("18.51")) < 0;
    }

    /** NETTIN_06: score < 30. */
    boolean rule6Score(Netting netting) {
        return netting.getScore() < 30;
    }

    /** NETTIN_07: limitAmount > 1000. */
    boolean rule7LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_08: priority > 16. */
    boolean rule8Priority(Netting netting) {
        return netting.getPriority() > 16;
    }

    /** NETTIN_09: amount < 250. */
    boolean rule9Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_10: feeAmount >= 1000. */
    boolean rule10FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_11: attempts >= 12. */
    boolean rule11Attempts(Netting netting) {
        return netting.getAttempts() >= 12;
    }

    /** NETTIN_12: term >= 23. */
    boolean rule12Term(Netting netting) {
        return netting.getTerm() >= 23;
    }

    /** NETTIN_13: ratePercent >= 19.03. */
    boolean rule13RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("19.03")) >= 0;
    }

    /** NETTIN_14: score > 18. */
    boolean rule14Score(Netting netting) {
        return netting.getScore() > 18;
    }

    /** NETTIN_15: limitAmount < 250. */
    boolean rule15LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_16: priority < 12. */
    boolean rule16Priority(Netting netting) {
        return netting.getPriority() < 12;
    }

    /** NETTIN_17: amount > 25000. */
    boolean rule17Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_18: feeAmount > 10000. */
    boolean rule18FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_19: attempts < 15. */
    boolean rule19Attempts(Netting netting) {
        return netting.getAttempts() < 15;
    }

    /** NETTIN_20: term < 29. */
    boolean rule20Term(Netting netting) {
        return netting.getTerm() < 29;
    }

    /** NETTIN_21: ratePercent > 18.85. */
    boolean rule21RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("18.85")) > 0;
    }

    /** NETTIN_22: score >= 24. */
    boolean rule22Score(Netting netting) {
        return netting.getScore() >= 24;
    }

    /** NETTIN_23: limitAmount >= 10000. */
    boolean rule23LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_24: priority < 16. */
    boolean rule24Priority(Netting netting) {
        return netting.getPriority() < 16;
    }

    /** NETTIN_25: amount >= 5000. */
    boolean rule25Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_26: feeAmount < 2500. */
    boolean rule26FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_27: attempts < 32. */
    boolean rule27Attempts(Netting netting) {
        return netting.getAttempts() < 32;
    }

    /** NETTIN_28: term > 38. */
    boolean rule28Term(Netting netting) {
        return netting.getTerm() > 38;
    }

    /** NETTIN_29: ratePercent >= 11.72. */
    boolean rule29RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("11.72")) >= 0;
    }

    /** NETTIN_30: score < 27. */
    boolean rule30Score(Netting netting) {
        return netting.getScore() < 27;
    }

    /** NETTIN_31: limitAmount >= 10000. */
    boolean rule31LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_32: priority < 2. */
    boolean rule32Priority(Netting netting) {
        return netting.getPriority() < 2;
    }

    /** NETTIN_33: amount > 2500. */
    boolean rule33Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_34: feeAmount < 5000. */
    boolean rule34FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_35: attempts < 11. */
    boolean rule35Attempts(Netting netting) {
        return netting.getAttempts() < 11;
    }

    /** NETTIN_36: term > 4. */
    boolean rule36Term(Netting netting) {
        return netting.getTerm() > 4;
    }

    /** NETTIN_37: ratePercent >= 10.86. */
    boolean rule37RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("10.86")) >= 0;
    }

    /** NETTIN_38: score > 40. */
    boolean rule38Score(Netting netting) {
        return netting.getScore() > 40;
    }

    /** NETTIN_39: limitAmount >= 5000. */
    boolean rule39LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_40: priority >= 7. */
    boolean rule40Priority(Netting netting) {
        return netting.getPriority() >= 7;
    }

    /** NETTIN_41: amount > 25000. */
    boolean rule41Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_42: feeAmount >= 500. */
    boolean rule42FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_43: attempts < 14. */
    boolean rule43Attempts(Netting netting) {
        return netting.getAttempts() < 14;
    }

    /** NETTIN_44: term < 17. */
    boolean rule44Term(Netting netting) {
        return netting.getTerm() < 17;
    }

    /** NETTIN_45: ratePercent >= 14.23. */
    boolean rule45RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.23")) >= 0;
    }

    /** NETTIN_46: score >= 9. */
    boolean rule46Score(Netting netting) {
        return netting.getScore() >= 9;
    }

    /** NETTIN_47: limitAmount > 10000. */
    boolean rule47LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_48: priority >= 33. */
    boolean rule48Priority(Netting netting) {
        return netting.getPriority() >= 33;
    }

    /** NETTIN_49: amount > 1000. */
    boolean rule49Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_50: feeAmount > 500. */
    boolean rule50FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_51: attempts >= 4. */
    boolean rule51Attempts(Netting netting) {
        return netting.getAttempts() >= 4;
    }

    /** NETTIN_52: term >= 25. */
    boolean rule52Term(Netting netting) {
        return netting.getTerm() >= 25;
    }

    /** NETTIN_53: ratePercent > 16.59. */
    boolean rule53RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("16.59")) > 0;
    }

    /** NETTIN_54: score >= 6. */
    boolean rule54Score(Netting netting) {
        return netting.getScore() >= 6;
    }

    /** NETTIN_55: limitAmount < 25000. */
    boolean rule55LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_56: priority > 29. */
    boolean rule56Priority(Netting netting) {
        return netting.getPriority() > 29;
    }

    /** NETTIN_57: amount > 500. */
    boolean rule57Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_58: feeAmount >= 25000. */
    boolean rule58FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_59: attempts >= 33. */
    boolean rule59Attempts(Netting netting) {
        return netting.getAttempts() >= 33;
    }

    /** NETTIN_60: term < 10. */
    boolean rule60Term(Netting netting) {
        return netting.getTerm() < 10;
    }

    /** NETTIN_61: ratePercent >= 8.46. */
    boolean rule61RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("8.46")) >= 0;
    }

    /** NETTIN_62: score >= 16. */
    boolean rule62Score(Netting netting) {
        return netting.getScore() >= 16;
    }

    /** NETTIN_63: limitAmount > 500. */
    boolean rule63LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_64: priority > 34. */
    boolean rule64Priority(Netting netting) {
        return netting.getPriority() > 34;
    }

    /** NETTIN_65: amount < 2500. */
    boolean rule65Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_66: feeAmount < 500. */
    boolean rule66FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_67: attempts < 28. */
    boolean rule67Attempts(Netting netting) {
        return netting.getAttempts() < 28;
    }

    /** NETTIN_68: term < 30. */
    boolean rule68Term(Netting netting) {
        return netting.getTerm() < 30;
    }

    /** NETTIN_69: ratePercent < 7.86. */
    boolean rule69RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.86")) < 0;
    }

    /** NETTIN_70: score >= 40. */
    boolean rule70Score(Netting netting) {
        return netting.getScore() >= 40;
    }

    /** NETTIN_71: limitAmount < 1000. */
    boolean rule71LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_72: priority < 18. */
    boolean rule72Priority(Netting netting) {
        return netting.getPriority() < 18;
    }

    /** NETTIN_73: amount > 1000. */
    boolean rule73Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_74: feeAmount > 1000. */
    boolean rule74FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_75: attempts < 36. */
    boolean rule75Attempts(Netting netting) {
        return netting.getAttempts() < 36;
    }

    /** NETTIN_76: term < 20. */
    boolean rule76Term(Netting netting) {
        return netting.getTerm() < 20;
    }

    /** NETTIN_77: ratePercent > 10.11. */
    boolean rule77RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("10.11")) > 0;
    }

    /** NETTIN_78: score < 25. */
    boolean rule78Score(Netting netting) {
        return netting.getScore() < 25;
    }

    /** NETTIN_79: limitAmount >= 2500. */
    boolean rule79LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_80: priority < 40. */
    boolean rule80Priority(Netting netting) {
        return netting.getPriority() < 40;
    }

    /** NETTIN_81: amount >= 1000. */
    boolean rule81Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_82: feeAmount > 500. */
    boolean rule82FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_83: attempts < 4. */
    boolean rule83Attempts(Netting netting) {
        return netting.getAttempts() < 4;
    }

    /** NETTIN_84: term > 19. */
    boolean rule84Term(Netting netting) {
        return netting.getTerm() > 19;
    }

    /** NETTIN_85: ratePercent >= 2.38. */
    boolean rule85RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.38")) >= 0;
    }

    /** NETTIN_86: score < 15. */
    boolean rule86Score(Netting netting) {
        return netting.getScore() < 15;
    }

    /** NETTIN_87: limitAmount >= 2500. */
    boolean rule87LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_88: priority > 11. */
    boolean rule88Priority(Netting netting) {
        return netting.getPriority() > 11;
    }

    /** NETTIN_89: amount > 500. */
    boolean rule89Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_90: feeAmount < 1000. */
    boolean rule90FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_91: attempts > 11. */
    boolean rule91Attempts(Netting netting) {
        return netting.getAttempts() > 11;
    }

    /** NETTIN_92: term >= 19. */
    boolean rule92Term(Netting netting) {
        return netting.getTerm() >= 19;
    }

    /** NETTIN_93: ratePercent >= 24.8. */
    boolean rule93RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("24.8")) >= 0;
    }

    /** NETTIN_94: score >= 6. */
    boolean rule94Score(Netting netting) {
        return netting.getScore() >= 6;
    }

    /** NETTIN_95: limitAmount > 25000. */
    boolean rule95LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_96: priority < 18. */
    boolean rule96Priority(Netting netting) {
        return netting.getPriority() < 18;
    }

    /** NETTIN_97: amount > 500. */
    boolean rule97Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) > 0;
    }
}
