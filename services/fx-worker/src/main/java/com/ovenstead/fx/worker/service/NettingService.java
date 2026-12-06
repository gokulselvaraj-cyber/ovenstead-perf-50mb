package com.ovenstead.fx.worker.service;

import com.ovenstead.fx.worker.domain.Netting;
import com.ovenstead.fx.worker.repository.NettingRepository;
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
        if (rule1Priority(netting)) {
            problems.add("NETTIN_01");
        }
        if (rule2LimitAmount(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3Term(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4FeeAmount(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5RatePercent(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Amount(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Attempts(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8Score(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Priority(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10LimitAmount(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11Term(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12FeeAmount(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13RatePercent(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14Amount(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Attempts(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16Score(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Priority(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18LimitAmount(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19Term(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20FeeAmount(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21RatePercent(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22Amount(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Attempts(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24Score(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Priority(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26LimitAmount(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27Term(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28FeeAmount(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29RatePercent(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30Amount(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Attempts(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32Score(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Priority(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34LimitAmount(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35Term(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36FeeAmount(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37RatePercent(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38Amount(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Attempts(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40Score(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Priority(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42LimitAmount(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43Term(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44FeeAmount(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45RatePercent(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46Amount(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Attempts(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48Score(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Priority(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50LimitAmount(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51Term(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52FeeAmount(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53RatePercent(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54Amount(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Attempts(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56Score(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Priority(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58LimitAmount(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59Term(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60FeeAmount(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61RatePercent(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62Amount(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Attempts(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64Score(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Priority(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66LimitAmount(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67Term(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68FeeAmount(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69RatePercent(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70Amount(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Attempts(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72Score(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Priority(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74LimitAmount(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75Term(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76FeeAmount(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77RatePercent(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78Amount(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Attempts(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80Score(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Priority(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82LimitAmount(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83Term(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84FeeAmount(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85RatePercent(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86Amount(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Attempts(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88Score(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Priority(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90LimitAmount(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91Term(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92FeeAmount(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93RatePercent(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94Amount(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Attempts(netting)) {
            problems.add("NETTIN_95");
        }
        if (rule96Score(netting)) {
            problems.add("NETTIN_96");
        }
        if (rule97Priority(netting)) {
            problems.add("NETTIN_97");
        }
        if (rule98LimitAmount(netting)) {
            problems.add("NETTIN_98");
        }
        return problems;
    }

    /** NETTIN_01: priority > 13. */
    boolean rule1Priority(Netting netting) {
        return netting.getPriority() > 13;
    }

    /** NETTIN_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_03: term < 4. */
    boolean rule3Term(Netting netting) {
        return netting.getTerm() < 4;
    }

    /** NETTIN_04: feeAmount < 25000. */
    boolean rule4FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_05: ratePercent >= 25.5. */
    boolean rule5RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("25.5")) >= 0;
    }

    /** NETTIN_06: amount > 2500. */
    boolean rule6Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_07: attempts < 23. */
    boolean rule7Attempts(Netting netting) {
        return netting.getAttempts() < 23;
    }

    /** NETTIN_08: score < 4. */
    boolean rule8Score(Netting netting) {
        return netting.getScore() < 4;
    }

    /** NETTIN_09: priority < 22. */
    boolean rule9Priority(Netting netting) {
        return netting.getPriority() < 22;
    }

    /** NETTIN_10: limitAmount > 5000. */
    boolean rule10LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_11: term > 23. */
    boolean rule11Term(Netting netting) {
        return netting.getTerm() > 23;
    }

    /** NETTIN_12: feeAmount > 25000. */
    boolean rule12FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_13: ratePercent > 13.22. */
    boolean rule13RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("13.22")) > 0;
    }

    /** NETTIN_14: amount < 1000. */
    boolean rule14Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_15: attempts > 19. */
    boolean rule15Attempts(Netting netting) {
        return netting.getAttempts() > 19;
    }

    /** NETTIN_16: score > 9. */
    boolean rule16Score(Netting netting) {
        return netting.getScore() > 9;
    }

    /** NETTIN_17: priority > 36. */
    boolean rule17Priority(Netting netting) {
        return netting.getPriority() > 36;
    }

    /** NETTIN_18: limitAmount >= 1000. */
    boolean rule18LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_19: term < 36. */
    boolean rule19Term(Netting netting) {
        return netting.getTerm() < 36;
    }

    /** NETTIN_20: feeAmount > 1000. */
    boolean rule20FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** NETTIN_21: ratePercent > 14.21. */
    boolean rule21RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.21")) > 0;
    }

    /** NETTIN_22: amount > 500. */
    boolean rule22Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_23: attempts < 25. */
    boolean rule23Attempts(Netting netting) {
        return netting.getAttempts() < 25;
    }

    /** NETTIN_24: score > 5. */
    boolean rule24Score(Netting netting) {
        return netting.getScore() > 5;
    }

    /** NETTIN_25: priority >= 12. */
    boolean rule25Priority(Netting netting) {
        return netting.getPriority() >= 12;
    }

    /** NETTIN_26: limitAmount >= 2500. */
    boolean rule26LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_27: term > 4. */
    boolean rule27Term(Netting netting) {
        return netting.getTerm() > 4;
    }

    /** NETTIN_28: feeAmount < 10000. */
    boolean rule28FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_29: ratePercent < 3.31. */
    boolean rule29RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("3.31")) < 0;
    }

    /** NETTIN_30: amount >= 1000. */
    boolean rule30Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_31: attempts > 21. */
    boolean rule31Attempts(Netting netting) {
        return netting.getAttempts() > 21;
    }

    /** NETTIN_32: score >= 16. */
    boolean rule32Score(Netting netting) {
        return netting.getScore() >= 16;
    }

    /** NETTIN_33: priority >= 12. */
    boolean rule33Priority(Netting netting) {
        return netting.getPriority() >= 12;
    }

    /** NETTIN_34: limitAmount >= 2500. */
    boolean rule34LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_35: term < 24. */
    boolean rule35Term(Netting netting) {
        return netting.getTerm() < 24;
    }

    /** NETTIN_36: feeAmount > 10000. */
    boolean rule36FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_37: ratePercent > 9.26. */
    boolean rule37RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("9.26")) > 0;
    }

    /** NETTIN_38: amount >= 2500. */
    boolean rule38Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_39: attempts >= 25. */
    boolean rule39Attempts(Netting netting) {
        return netting.getAttempts() >= 25;
    }

    /** NETTIN_40: score >= 2. */
    boolean rule40Score(Netting netting) {
        return netting.getScore() >= 2;
    }

    /** NETTIN_41: priority > 9. */
    boolean rule41Priority(Netting netting) {
        return netting.getPriority() > 9;
    }

    /** NETTIN_42: limitAmount > 25000. */
    boolean rule42LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_43: term > 20. */
    boolean rule43Term(Netting netting) {
        return netting.getTerm() > 20;
    }

    /** NETTIN_44: feeAmount >= 1000. */
    boolean rule44FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_45: ratePercent < 3.94. */
    boolean rule45RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("3.94")) < 0;
    }

    /** NETTIN_46: amount >= 1000. */
    boolean rule46Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_47: attempts >= 34. */
    boolean rule47Attempts(Netting netting) {
        return netting.getAttempts() >= 34;
    }

    /** NETTIN_48: score > 7. */
    boolean rule48Score(Netting netting) {
        return netting.getScore() > 7;
    }

    /** NETTIN_49: priority >= 13. */
    boolean rule49Priority(Netting netting) {
        return netting.getPriority() >= 13;
    }

    /** NETTIN_50: limitAmount >= 5000. */
    boolean rule50LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_51: term > 34. */
    boolean rule51Term(Netting netting) {
        return netting.getTerm() > 34;
    }

    /** NETTIN_52: feeAmount < 250. */
    boolean rule52FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_53: ratePercent < 4.81. */
    boolean rule53RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("4.81")) < 0;
    }

    /** NETTIN_54: amount < 1000. */
    boolean rule54Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_55: attempts > 30. */
    boolean rule55Attempts(Netting netting) {
        return netting.getAttempts() > 30;
    }

    /** NETTIN_56: score < 14. */
    boolean rule56Score(Netting netting) {
        return netting.getScore() < 14;
    }

    /** NETTIN_57: priority > 24. */
    boolean rule57Priority(Netting netting) {
        return netting.getPriority() > 24;
    }

    /** NETTIN_58: limitAmount > 10000. */
    boolean rule58LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_59: term < 20. */
    boolean rule59Term(Netting netting) {
        return netting.getTerm() < 20;
    }

    /** NETTIN_60: feeAmount > 5000. */
    boolean rule60FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_61: ratePercent >= 3.89. */
    boolean rule61RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("3.89")) >= 0;
    }

    /** NETTIN_62: amount >= 5000. */
    boolean rule62Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_63: attempts > 13. */
    boolean rule63Attempts(Netting netting) {
        return netting.getAttempts() > 13;
    }

    /** NETTIN_64: score < 26. */
    boolean rule64Score(Netting netting) {
        return netting.getScore() < 26;
    }

    /** NETTIN_65: priority < 20. */
    boolean rule65Priority(Netting netting) {
        return netting.getPriority() < 20;
    }

    /** NETTIN_66: limitAmount >= 10000. */
    boolean rule66LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_67: term < 6. */
    boolean rule67Term(Netting netting) {
        return netting.getTerm() < 6;
    }

    /** NETTIN_68: feeAmount < 1000. */
    boolean rule68FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_69: ratePercent > 3.44. */
    boolean rule69RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("3.44")) > 0;
    }

    /** NETTIN_70: amount > 250. */
    boolean rule70Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_71: attempts < 38. */
    boolean rule71Attempts(Netting netting) {
        return netting.getAttempts() < 38;
    }

    /** NETTIN_72: score < 37. */
    boolean rule72Score(Netting netting) {
        return netting.getScore() < 37;
    }

    /** NETTIN_73: priority > 9. */
    boolean rule73Priority(Netting netting) {
        return netting.getPriority() > 9;
    }

    /** NETTIN_74: limitAmount < 10000. */
    boolean rule74LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_75: term >= 4. */
    boolean rule75Term(Netting netting) {
        return netting.getTerm() >= 4;
    }

    /** NETTIN_76: feeAmount < 5000. */
    boolean rule76FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_77: ratePercent < 18.68. */
    boolean rule77RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("18.68")) < 0;
    }

    /** NETTIN_78: amount < 500. */
    boolean rule78Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_79: attempts > 9. */
    boolean rule79Attempts(Netting netting) {
        return netting.getAttempts() > 9;
    }

    /** NETTIN_80: score < 17. */
    boolean rule80Score(Netting netting) {
        return netting.getScore() < 17;
    }

    /** NETTIN_81: priority > 15. */
    boolean rule81Priority(Netting netting) {
        return netting.getPriority() > 15;
    }

    /** NETTIN_82: limitAmount < 5000. */
    boolean rule82LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_83: term >= 34. */
    boolean rule83Term(Netting netting) {
        return netting.getTerm() >= 34;
    }

    /** NETTIN_84: feeAmount > 5000. */
    boolean rule84FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_85: ratePercent >= 6.4. */
    boolean rule85RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("6.4")) >= 0;
    }

    /** NETTIN_86: amount >= 10000. */
    boolean rule86Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_87: attempts < 24. */
    boolean rule87Attempts(Netting netting) {
        return netting.getAttempts() < 24;
    }

    /** NETTIN_88: score >= 12. */
    boolean rule88Score(Netting netting) {
        return netting.getScore() >= 12;
    }

    /** NETTIN_89: priority < 32. */
    boolean rule89Priority(Netting netting) {
        return netting.getPriority() < 32;
    }

    /** NETTIN_90: limitAmount < 25000. */
    boolean rule90LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_91: term >= 21. */
    boolean rule91Term(Netting netting) {
        return netting.getTerm() >= 21;
    }

    /** NETTIN_92: feeAmount > 5000. */
    boolean rule92FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** NETTIN_93: ratePercent > 13.03. */
    boolean rule93RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("13.03")) > 0;
    }

    /** NETTIN_94: amount < 10000. */
    boolean rule94Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_95: attempts >= 26. */
    boolean rule95Attempts(Netting netting) {
        return netting.getAttempts() >= 26;
    }

    /** NETTIN_96: score < 8. */
    boolean rule96Score(Netting netting) {
        return netting.getScore() < 8;
    }

    /** NETTIN_97: priority >= 13. */
    boolean rule97Priority(Netting netting) {
        return netting.getPriority() >= 13;
    }

    /** NETTIN_98: limitAmount < 2500. */
    boolean rule98LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
