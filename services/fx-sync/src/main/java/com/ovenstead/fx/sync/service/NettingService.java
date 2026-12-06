package com.ovenstead.fx.sync.service;

import com.ovenstead.fx.sync.domain.Netting;
import com.ovenstead.fx.sync.repository.NettingRepository;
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
        if (rule3LimitAmount(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4Amount(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Priority(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6RatePercent(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7FeeAmount(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8Term(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Attempts(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10Score(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11LimitAmount(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12Amount(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Priority(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14RatePercent(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15FeeAmount(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16Term(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Attempts(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18Score(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19LimitAmount(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20Amount(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Priority(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22RatePercent(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23FeeAmount(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24Term(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Attempts(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26Score(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27LimitAmount(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28Amount(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29Priority(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30RatePercent(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31FeeAmount(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32Term(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Attempts(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34Score(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35LimitAmount(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36Amount(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37Priority(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38RatePercent(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39FeeAmount(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40Term(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Attempts(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42Score(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43LimitAmount(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44Amount(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45Priority(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46RatePercent(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47FeeAmount(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48Term(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Attempts(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50Score(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51LimitAmount(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52Amount(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53Priority(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54RatePercent(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55FeeAmount(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56Term(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Attempts(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58Score(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59LimitAmount(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60Amount(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61Priority(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62RatePercent(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63FeeAmount(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64Term(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Attempts(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66Score(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67LimitAmount(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68Amount(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69Priority(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70RatePercent(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71FeeAmount(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72Term(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Attempts(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74Score(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75LimitAmount(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76Amount(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77Priority(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78RatePercent(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79FeeAmount(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80Term(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Attempts(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82Score(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83LimitAmount(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84Amount(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85Priority(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86RatePercent(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87FeeAmount(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88Term(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Attempts(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90Score(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91LimitAmount(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92Amount(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93Priority(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94RatePercent(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95FeeAmount(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96Term(netting)) {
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

    /** NETTIN_01: attempts >= 35. */
    boolean rule1Attempts(Netting netting) {
        return netting.getAttempts() >= 35;
    }

    /** NETTIN_02: score >= 6. */
    boolean rule2Score(Netting netting) {
        return netting.getScore() >= 6;
    }

    /** NETTIN_03: limitAmount >= 250. */
    boolean rule3LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_04: amount < 10000. */
    boolean rule4Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_05: priority > 31. */
    boolean rule5Priority(Netting netting) {
        return netting.getPriority() > 31;
    }

    /** NETTIN_06: ratePercent < 9.96. */
    boolean rule6RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("9.96")) < 0;
    }

    /** NETTIN_07: feeAmount >= 250. */
    boolean rule7FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_08: term > 33. */
    boolean rule8Term(Netting netting) {
        return netting.getTerm() > 33;
    }

    /** NETTIN_09: attempts >= 35. */
    boolean rule9Attempts(Netting netting) {
        return netting.getAttempts() >= 35;
    }

    /** NETTIN_10: score < 4. */
    boolean rule10Score(Netting netting) {
        return netting.getScore() < 4;
    }

    /** NETTIN_11: limitAmount < 250. */
    boolean rule11LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_12: amount >= 25000. */
    boolean rule12Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_13: priority < 38. */
    boolean rule13Priority(Netting netting) {
        return netting.getPriority() < 38;
    }

    /** NETTIN_14: ratePercent < 14.4. */
    boolean rule14RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.4")) < 0;
    }

    /** NETTIN_15: feeAmount > 250. */
    boolean rule15FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_16: term > 11. */
    boolean rule16Term(Netting netting) {
        return netting.getTerm() > 11;
    }

    /** NETTIN_17: attempts < 14. */
    boolean rule17Attempts(Netting netting) {
        return netting.getAttempts() < 14;
    }

    /** NETTIN_18: score < 12. */
    boolean rule18Score(Netting netting) {
        return netting.getScore() < 12;
    }

    /** NETTIN_19: limitAmount >= 10000. */
    boolean rule19LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_20: amount < 5000. */
    boolean rule20Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_21: priority > 20. */
    boolean rule21Priority(Netting netting) {
        return netting.getPriority() > 20;
    }

    /** NETTIN_22: ratePercent > 18.93. */
    boolean rule22RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("18.93")) > 0;
    }

    /** NETTIN_23: feeAmount > 1000. */
    boolean rule23FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_24: term < 13. */
    boolean rule24Term(Netting netting) {
        return netting.getTerm() < 13;
    }

    /** NETTIN_25: attempts >= 14. */
    boolean rule25Attempts(Netting netting) {
        return netting.getAttempts() >= 14;
    }

    /** NETTIN_26: score >= 23. */
    boolean rule26Score(Netting netting) {
        return netting.getScore() >= 23;
    }

    /** NETTIN_27: limitAmount > 1000. */
    boolean rule27LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_28: amount >= 10000. */
    boolean rule28Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_29: priority < 37. */
    boolean rule29Priority(Netting netting) {
        return netting.getPriority() < 37;
    }

    /** NETTIN_30: ratePercent >= 16.82. */
    boolean rule30RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("16.82")) >= 0;
    }

    /** NETTIN_31: feeAmount >= 500. */
    boolean rule31FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_32: term >= 21. */
    boolean rule32Term(Netting netting) {
        return netting.getTerm() >= 21;
    }

    /** NETTIN_33: attempts > 38. */
    boolean rule33Attempts(Netting netting) {
        return netting.getAttempts() > 38;
    }

    /** NETTIN_34: score >= 40. */
    boolean rule34Score(Netting netting) {
        return netting.getScore() >= 40;
    }

    /** NETTIN_35: limitAmount >= 5000. */
    boolean rule35LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_36: amount >= 1000. */
    boolean rule36Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_37: priority >= 24. */
    boolean rule37Priority(Netting netting) {
        return netting.getPriority() >= 24;
    }

    /** NETTIN_38: ratePercent >= 6.73. */
    boolean rule38RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("6.73")) >= 0;
    }

    /** NETTIN_39: feeAmount < 10000. */
    boolean rule39FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_40: term > 21. */
    boolean rule40Term(Netting netting) {
        return netting.getTerm() > 21;
    }

    /** NETTIN_41: attempts < 38. */
    boolean rule41Attempts(Netting netting) {
        return netting.getAttempts() < 38;
    }

    /** NETTIN_42: score >= 4. */
    boolean rule42Score(Netting netting) {
        return netting.getScore() >= 4;
    }

    /** NETTIN_43: limitAmount > 250. */
    boolean rule43LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_44: amount < 2500. */
    boolean rule44Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_45: priority > 13. */
    boolean rule45Priority(Netting netting) {
        return netting.getPriority() > 13;
    }

    /** NETTIN_46: ratePercent >= 7.85. */
    boolean rule46RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.85")) >= 0;
    }

    /** NETTIN_47: feeAmount >= 1000. */
    boolean rule47FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_48: term > 5. */
    boolean rule48Term(Netting netting) {
        return netting.getTerm() > 5;
    }

    /** NETTIN_49: attempts < 3. */
    boolean rule49Attempts(Netting netting) {
        return netting.getAttempts() < 3;
    }

    /** NETTIN_50: score >= 38. */
    boolean rule50Score(Netting netting) {
        return netting.getScore() >= 38;
    }

    /** NETTIN_51: limitAmount < 2500. */
    boolean rule51LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_52: amount > 1000. */
    boolean rule52Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_53: priority < 9. */
    boolean rule53Priority(Netting netting) {
        return netting.getPriority() < 9;
    }

    /** NETTIN_54: ratePercent > 7.47. */
    boolean rule54RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.47")) > 0;
    }

    /** NETTIN_55: feeAmount < 1000. */
    boolean rule55FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_56: term > 18. */
    boolean rule56Term(Netting netting) {
        return netting.getTerm() > 18;
    }

    /** NETTIN_57: attempts > 19. */
    boolean rule57Attempts(Netting netting) {
        return netting.getAttempts() > 19;
    }

    /** NETTIN_58: score < 40. */
    boolean rule58Score(Netting netting) {
        return netting.getScore() < 40;
    }

    /** NETTIN_59: limitAmount < 10000. */
    boolean rule59LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_60: amount >= 25000. */
    boolean rule60Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_61: priority >= 38. */
    boolean rule61Priority(Netting netting) {
        return netting.getPriority() >= 38;
    }

    /** NETTIN_62: ratePercent > 26.91. */
    boolean rule62RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("26.91")) > 0;
    }

    /** NETTIN_63: feeAmount < 500. */
    boolean rule63FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_64: term >= 27. */
    boolean rule64Term(Netting netting) {
        return netting.getTerm() >= 27;
    }

    /** NETTIN_65: attempts < 22. */
    boolean rule65Attempts(Netting netting) {
        return netting.getAttempts() < 22;
    }

    /** NETTIN_66: score < 17. */
    boolean rule66Score(Netting netting) {
        return netting.getScore() < 17;
    }

    /** NETTIN_67: limitAmount > 1000. */
    boolean rule67LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_68: amount < 10000. */
    boolean rule68Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_69: priority > 36. */
    boolean rule69Priority(Netting netting) {
        return netting.getPriority() > 36;
    }

    /** NETTIN_70: ratePercent >= 26.15. */
    boolean rule70RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("26.15")) >= 0;
    }

    /** NETTIN_71: feeAmount < 25000. */
    boolean rule71FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_72: term >= 16. */
    boolean rule72Term(Netting netting) {
        return netting.getTerm() >= 16;
    }

    /** NETTIN_73: attempts < 33. */
    boolean rule73Attempts(Netting netting) {
        return netting.getAttempts() < 33;
    }

    /** NETTIN_74: score < 37. */
    boolean rule74Score(Netting netting) {
        return netting.getScore() < 37;
    }

    /** NETTIN_75: limitAmount < 5000. */
    boolean rule75LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_76: amount >= 250. */
    boolean rule76Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_77: priority > 7. */
    boolean rule77Priority(Netting netting) {
        return netting.getPriority() > 7;
    }

    /** NETTIN_78: ratePercent < 22.16. */
    boolean rule78RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.16")) < 0;
    }

    /** NETTIN_79: feeAmount >= 1000. */
    boolean rule79FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_80: term >= 32. */
    boolean rule80Term(Netting netting) {
        return netting.getTerm() >= 32;
    }

    /** NETTIN_81: attempts >= 32. */
    boolean rule81Attempts(Netting netting) {
        return netting.getAttempts() >= 32;
    }

    /** NETTIN_82: score < 12. */
    boolean rule82Score(Netting netting) {
        return netting.getScore() < 12;
    }

    /** NETTIN_83: limitAmount < 250. */
    boolean rule83LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_84: amount < 10000. */
    boolean rule84Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_85: priority >= 13. */
    boolean rule85Priority(Netting netting) {
        return netting.getPriority() >= 13;
    }

    /** NETTIN_86: ratePercent > 27.38. */
    boolean rule86RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("27.38")) > 0;
    }

    /** NETTIN_87: feeAmount > 25000. */
    boolean rule87FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_88: term < 21. */
    boolean rule88Term(Netting netting) {
        return netting.getTerm() < 21;
    }

    /** NETTIN_89: attempts > 30. */
    boolean rule89Attempts(Netting netting) {
        return netting.getAttempts() > 30;
    }

    /** NETTIN_90: score > 14. */
    boolean rule90Score(Netting netting) {
        return netting.getScore() > 14;
    }

    /** NETTIN_91: limitAmount >= 250. */
    boolean rule91LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_92: amount > 25000. */
    boolean rule92Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_93: priority > 31. */
    boolean rule93Priority(Netting netting) {
        return netting.getPriority() > 31;
    }

    /** NETTIN_94: ratePercent >= 7.68. */
    boolean rule94RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.68")) >= 0;
    }

    /** NETTIN_95: feeAmount < 10000. */
    boolean rule95FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_96: term < 11. */
    boolean rule96Term(Netting netting) {
        return netting.getTerm() < 11;
    }

    /** NETTIN_97: attempts > 9. */
    boolean rule97Attempts(Netting netting) {
        return netting.getAttempts() > 9;
    }

    /** NETTIN_98: score > 39. */
    boolean rule98Score(Netting netting) {
        return netting.getScore() > 39;
    }
}
