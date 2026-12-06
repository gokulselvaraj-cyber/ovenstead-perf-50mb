package com.ovenstead.fx.api.service;

import com.ovenstead.fx.api.domain.Netting;
import com.ovenstead.fx.api.repository.NettingRepository;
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
        if (rule2Priority(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3FeeAmount(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4LimitAmount(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5Term(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6RatePercent(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Attempts(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8Score(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Amount(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10Priority(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11FeeAmount(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12LimitAmount(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13Term(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14RatePercent(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Attempts(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16Score(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Amount(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18Priority(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19FeeAmount(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20LimitAmount(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21Term(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22RatePercent(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Attempts(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24Score(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Amount(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26Priority(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27FeeAmount(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28LimitAmount(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29Term(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30RatePercent(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Attempts(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32Score(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Amount(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34Priority(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35FeeAmount(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36LimitAmount(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37Term(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38RatePercent(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Attempts(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40Score(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Amount(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42Priority(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43FeeAmount(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44LimitAmount(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45Term(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46RatePercent(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Attempts(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48Score(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Amount(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50Priority(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51FeeAmount(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52LimitAmount(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53Term(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54RatePercent(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Attempts(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56Score(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Amount(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58Priority(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59FeeAmount(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60LimitAmount(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61Term(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62RatePercent(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Attempts(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64Score(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Amount(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66Priority(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67FeeAmount(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68LimitAmount(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69Term(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70RatePercent(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Attempts(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72Score(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Amount(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74Priority(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75FeeAmount(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76LimitAmount(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77Term(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78RatePercent(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Attempts(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80Score(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Amount(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82Priority(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83FeeAmount(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84LimitAmount(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85Term(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86RatePercent(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Attempts(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88Score(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Amount(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90Priority(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91FeeAmount(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92LimitAmount(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93Term(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94RatePercent(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Attempts(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96Score(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97Amount(netting)) {
            problems.add("NETTIN_97");
        }
        if (rule98Priority(netting)) {
            problems.add("NETTIN_98");
        }
        return problems;
    }

    /** NETTIN_01: amount < 1000. */
    boolean rule1Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_02: priority > 2. */
    boolean rule2Priority(Netting netting) {
        return netting.getPriority() > 2;
    }

    /** NETTIN_03: feeAmount < 25000. */
    boolean rule3FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_05: term > 35. */
    boolean rule5Term(Netting netting) {
        return netting.getTerm() > 35;
    }

    /** NETTIN_06: ratePercent >= 14.56. */
    boolean rule6RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.56")) >= 0;
    }

    /** NETTIN_07: attempts >= 18. */
    boolean rule7Attempts(Netting netting) {
        return netting.getAttempts() >= 18;
    }

    /** NETTIN_08: score < 8. */
    boolean rule8Score(Netting netting) {
        return netting.getScore() < 8;
    }

    /** NETTIN_09: amount > 5000. */
    boolean rule9Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_10: priority < 7. */
    boolean rule10Priority(Netting netting) {
        return netting.getPriority() < 7;
    }

    /** NETTIN_11: feeAmount > 25000. */
    boolean rule11FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_12: limitAmount > 1000. */
    boolean rule12LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_13: term > 10. */
    boolean rule13Term(Netting netting) {
        return netting.getTerm() > 10;
    }

    /** NETTIN_14: ratePercent > 14.47. */
    boolean rule14RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.47")) > 0;
    }

    /** NETTIN_15: attempts < 13. */
    boolean rule15Attempts(Netting netting) {
        return netting.getAttempts() < 13;
    }

    /** NETTIN_16: score > 10. */
    boolean rule16Score(Netting netting) {
        return netting.getScore() > 10;
    }

    /** NETTIN_17: amount < 1000. */
    boolean rule17Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_18: priority > 38. */
    boolean rule18Priority(Netting netting) {
        return netting.getPriority() > 38;
    }

    /** NETTIN_19: feeAmount > 250. */
    boolean rule19FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_20: limitAmount < 25000. */
    boolean rule20LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_21: term > 28. */
    boolean rule21Term(Netting netting) {
        return netting.getTerm() > 28;
    }

    /** NETTIN_22: ratePercent >= 28.4. */
    boolean rule22RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("28.4")) >= 0;
    }

    /** NETTIN_23: attempts > 10. */
    boolean rule23Attempts(Netting netting) {
        return netting.getAttempts() > 10;
    }

    /** NETTIN_24: score < 39. */
    boolean rule24Score(Netting netting) {
        return netting.getScore() < 39;
    }

    /** NETTIN_25: amount < 5000. */
    boolean rule25Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_26: priority < 8. */
    boolean rule26Priority(Netting netting) {
        return netting.getPriority() < 8;
    }

    /** NETTIN_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_28: limitAmount > 500. */
    boolean rule28LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_29: term >= 4. */
    boolean rule29Term(Netting netting) {
        return netting.getTerm() >= 4;
    }

    /** NETTIN_30: ratePercent > 10.99. */
    boolean rule30RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("10.99")) > 0;
    }

    /** NETTIN_31: attempts < 28. */
    boolean rule31Attempts(Netting netting) {
        return netting.getAttempts() < 28;
    }

    /** NETTIN_32: score >= 19. */
    boolean rule32Score(Netting netting) {
        return netting.getScore() >= 19;
    }

    /** NETTIN_33: amount >= 5000. */
    boolean rule33Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_34: priority < 17. */
    boolean rule34Priority(Netting netting) {
        return netting.getPriority() < 17;
    }

    /** NETTIN_35: feeAmount < 10000. */
    boolean rule35FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_36: limitAmount > 1000. */
    boolean rule36LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_37: term >= 10. */
    boolean rule37Term(Netting netting) {
        return netting.getTerm() >= 10;
    }

    /** NETTIN_38: ratePercent >= 15.16. */
    boolean rule38RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("15.16")) >= 0;
    }

    /** NETTIN_39: attempts > 9. */
    boolean rule39Attempts(Netting netting) {
        return netting.getAttempts() > 9;
    }

    /** NETTIN_40: score >= 7. */
    boolean rule40Score(Netting netting) {
        return netting.getScore() >= 7;
    }

    /** NETTIN_41: amount > 5000. */
    boolean rule41Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_42: priority > 4. */
    boolean rule42Priority(Netting netting) {
        return netting.getPriority() > 4;
    }

    /** NETTIN_43: feeAmount >= 500. */
    boolean rule43FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_44: limitAmount > 500. */
    boolean rule44LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_45: term < 29. */
    boolean rule45Term(Netting netting) {
        return netting.getTerm() < 29;
    }

    /** NETTIN_46: ratePercent >= 23.77. */
    boolean rule46RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("23.77")) >= 0;
    }

    /** NETTIN_47: attempts > 18. */
    boolean rule47Attempts(Netting netting) {
        return netting.getAttempts() > 18;
    }

    /** NETTIN_48: score > 30. */
    boolean rule48Score(Netting netting) {
        return netting.getScore() > 30;
    }

    /** NETTIN_49: amount >= 25000. */
    boolean rule49Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_50: priority < 7. */
    boolean rule50Priority(Netting netting) {
        return netting.getPriority() < 7;
    }

    /** NETTIN_51: feeAmount > 250. */
    boolean rule51FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_52: limitAmount >= 250. */
    boolean rule52LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_53: term >= 20. */
    boolean rule53Term(Netting netting) {
        return netting.getTerm() >= 20;
    }

    /** NETTIN_54: ratePercent >= 29.07. */
    boolean rule54RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("29.07")) >= 0;
    }

    /** NETTIN_55: attempts >= 26. */
    boolean rule55Attempts(Netting netting) {
        return netting.getAttempts() >= 26;
    }

    /** NETTIN_56: score >= 31. */
    boolean rule56Score(Netting netting) {
        return netting.getScore() >= 31;
    }

    /** NETTIN_57: amount >= 5000. */
    boolean rule57Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_58: priority >= 23. */
    boolean rule58Priority(Netting netting) {
        return netting.getPriority() >= 23;
    }

    /** NETTIN_59: feeAmount >= 500. */
    boolean rule59FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_60: limitAmount >= 2500. */
    boolean rule60LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_61: term > 34. */
    boolean rule61Term(Netting netting) {
        return netting.getTerm() > 34;
    }

    /** NETTIN_62: ratePercent > 1.11. */
    boolean rule62RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("1.11")) > 0;
    }

    /** NETTIN_63: attempts >= 16. */
    boolean rule63Attempts(Netting netting) {
        return netting.getAttempts() >= 16;
    }

    /** NETTIN_64: score >= 37. */
    boolean rule64Score(Netting netting) {
        return netting.getScore() >= 37;
    }

    /** NETTIN_65: amount < 500. */
    boolean rule65Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_66: priority >= 14. */
    boolean rule66Priority(Netting netting) {
        return netting.getPriority() >= 14;
    }

    /** NETTIN_67: feeAmount >= 5000. */
    boolean rule67FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_68: limitAmount < 25000. */
    boolean rule68LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_69: term >= 16. */
    boolean rule69Term(Netting netting) {
        return netting.getTerm() >= 16;
    }

    /** NETTIN_70: ratePercent < 29.68. */
    boolean rule70RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("29.68")) < 0;
    }

    /** NETTIN_71: attempts > 15. */
    boolean rule71Attempts(Netting netting) {
        return netting.getAttempts() > 15;
    }

    /** NETTIN_72: score > 25. */
    boolean rule72Score(Netting netting) {
        return netting.getScore() > 25;
    }

    /** NETTIN_73: amount > 5000. */
    boolean rule73Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_74: priority >= 19. */
    boolean rule74Priority(Netting netting) {
        return netting.getPriority() >= 19;
    }

    /** NETTIN_75: feeAmount < 5000. */
    boolean rule75FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_76: limitAmount >= 500. */
    boolean rule76LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_77: term < 39. */
    boolean rule77Term(Netting netting) {
        return netting.getTerm() < 39;
    }

    /** NETTIN_78: ratePercent < 16.37. */
    boolean rule78RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("16.37")) < 0;
    }

    /** NETTIN_79: attempts > 35. */
    boolean rule79Attempts(Netting netting) {
        return netting.getAttempts() > 35;
    }

    /** NETTIN_80: score < 24. */
    boolean rule80Score(Netting netting) {
        return netting.getScore() < 24;
    }

    /** NETTIN_81: amount >= 10000. */
    boolean rule81Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_82: priority < 37. */
    boolean rule82Priority(Netting netting) {
        return netting.getPriority() < 37;
    }

    /** NETTIN_83: feeAmount > 25000. */
    boolean rule83FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_84: limitAmount > 250. */
    boolean rule84LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_85: term > 35. */
    boolean rule85Term(Netting netting) {
        return netting.getTerm() > 35;
    }

    /** NETTIN_86: ratePercent > 22.55. */
    boolean rule86RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("22.55")) > 0;
    }

    /** NETTIN_87: attempts < 18. */
    boolean rule87Attempts(Netting netting) {
        return netting.getAttempts() < 18;
    }

    /** NETTIN_88: score >= 38. */
    boolean rule88Score(Netting netting) {
        return netting.getScore() >= 38;
    }

    /** NETTIN_89: amount >= 500. */
    boolean rule89Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_90: priority > 7. */
    boolean rule90Priority(Netting netting) {
        return netting.getPriority() > 7;
    }

    /** NETTIN_91: feeAmount < 5000. */
    boolean rule91FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_92: limitAmount < 25000. */
    boolean rule92LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_93: term < 6. */
    boolean rule93Term(Netting netting) {
        return netting.getTerm() < 6;
    }

    /** NETTIN_94: ratePercent >= 24.69. */
    boolean rule94RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("24.69")) >= 0;
    }

    /** NETTIN_95: attempts > 11. */
    boolean rule95Attempts(Netting netting) {
        return netting.getAttempts() > 11;
    }

    /** NETTIN_96: score < 4. */
    boolean rule96Score(Netting netting) {
        return netting.getScore() < 4;
    }

    /** NETTIN_97: amount >= 5000. */
    boolean rule97Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_98: priority > 2. */
    boolean rule98Priority(Netting netting) {
        return netting.getPriority() > 2;
    }
}
