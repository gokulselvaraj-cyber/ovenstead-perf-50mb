package com.ovenstead.fx.rules4.service;

import com.ovenstead.fx.rules4.domain.Netting;
import com.ovenstead.fx.rules4.repository.NettingRepository;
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
        if (rule2LimitAmount(netting)) {
            problems.add("NETTIN_02");
        }
        if (rule3Term(netting)) {
            problems.add("NETTIN_03");
        }
        if (rule4Priority(netting)) {
            problems.add("NETTIN_04");
        }
        if (rule5RatePercent(netting)) {
            problems.add("NETTIN_05");
        }
        if (rule6Attempts(netting)) {
            problems.add("NETTIN_06");
        }
        if (rule7Amount(netting)) {
            problems.add("NETTIN_07");
        }
        if (rule8FeeAmount(netting)) {
            problems.add("NETTIN_08");
        }
        if (rule9Score(netting)) {
            problems.add("NETTIN_09");
        }
        if (rule10LimitAmount(netting)) {
            problems.add("NETTIN_10");
        }
        if (rule11Term(netting)) {
            problems.add("NETTIN_11");
        }
        if (rule12Priority(netting)) {
            problems.add("NETTIN_12");
        }
        if (rule13RatePercent(netting)) {
            problems.add("NETTIN_13");
        }
        if (rule14Attempts(netting)) {
            problems.add("NETTIN_14");
        }
        if (rule15Amount(netting)) {
            problems.add("NETTIN_15");
        }
        if (rule16FeeAmount(netting)) {
            problems.add("NETTIN_16");
        }
        if (rule17Score(netting)) {
            problems.add("NETTIN_17");
        }
        if (rule18LimitAmount(netting)) {
            problems.add("NETTIN_18");
        }
        if (rule19Term(netting)) {
            problems.add("NETTIN_19");
        }
        if (rule20Priority(netting)) {
            problems.add("NETTIN_20");
        }
        if (rule21RatePercent(netting)) {
            problems.add("NETTIN_21");
        }
        if (rule22Attempts(netting)) {
            problems.add("NETTIN_22");
        }
        if (rule23Amount(netting)) {
            problems.add("NETTIN_23");
        }
        if (rule24FeeAmount(netting)) {
            problems.add("NETTIN_24");
        }
        if (rule25Score(netting)) {
            problems.add("NETTIN_25");
        }
        if (rule26LimitAmount(netting)) {
            problems.add("NETTIN_26");
        }
        if (rule27Term(netting)) {
            problems.add("NETTIN_27");
        }
        if (rule28Priority(netting)) {
            problems.add("NETTIN_28");
        }
        if (rule29RatePercent(netting)) {
            problems.add("NETTIN_29");
        }
        if (rule30Attempts(netting)) {
            problems.add("NETTIN_30");
        }
        if (rule31Amount(netting)) {
            problems.add("NETTIN_31");
        }
        if (rule32FeeAmount(netting)) {
            problems.add("NETTIN_32");
        }
        if (rule33Score(netting)) {
            problems.add("NETTIN_33");
        }
        if (rule34LimitAmount(netting)) {
            problems.add("NETTIN_34");
        }
        if (rule35Term(netting)) {
            problems.add("NETTIN_35");
        }
        if (rule36Priority(netting)) {
            problems.add("NETTIN_36");
        }
        if (rule37RatePercent(netting)) {
            problems.add("NETTIN_37");
        }
        if (rule38Attempts(netting)) {
            problems.add("NETTIN_38");
        }
        if (rule39Amount(netting)) {
            problems.add("NETTIN_39");
        }
        if (rule40FeeAmount(netting)) {
            problems.add("NETTIN_40");
        }
        if (rule41Score(netting)) {
            problems.add("NETTIN_41");
        }
        if (rule42LimitAmount(netting)) {
            problems.add("NETTIN_42");
        }
        if (rule43Term(netting)) {
            problems.add("NETTIN_43");
        }
        if (rule44Priority(netting)) {
            problems.add("NETTIN_44");
        }
        if (rule45RatePercent(netting)) {
            problems.add("NETTIN_45");
        }
        if (rule46Attempts(netting)) {
            problems.add("NETTIN_46");
        }
        if (rule47Amount(netting)) {
            problems.add("NETTIN_47");
        }
        if (rule48FeeAmount(netting)) {
            problems.add("NETTIN_48");
        }
        if (rule49Score(netting)) {
            problems.add("NETTIN_49");
        }
        if (rule50LimitAmount(netting)) {
            problems.add("NETTIN_50");
        }
        if (rule51Term(netting)) {
            problems.add("NETTIN_51");
        }
        if (rule52Priority(netting)) {
            problems.add("NETTIN_52");
        }
        if (rule53RatePercent(netting)) {
            problems.add("NETTIN_53");
        }
        if (rule54Attempts(netting)) {
            problems.add("NETTIN_54");
        }
        if (rule55Amount(netting)) {
            problems.add("NETTIN_55");
        }
        if (rule56FeeAmount(netting)) {
            problems.add("NETTIN_56");
        }
        if (rule57Score(netting)) {
            problems.add("NETTIN_57");
        }
        if (rule58LimitAmount(netting)) {
            problems.add("NETTIN_58");
        }
        if (rule59Term(netting)) {
            problems.add("NETTIN_59");
        }
        if (rule60Priority(netting)) {
            problems.add("NETTIN_60");
        }
        if (rule61RatePercent(netting)) {
            problems.add("NETTIN_61");
        }
        if (rule62Attempts(netting)) {
            problems.add("NETTIN_62");
        }
        if (rule63Amount(netting)) {
            problems.add("NETTIN_63");
        }
        if (rule64FeeAmount(netting)) {
            problems.add("NETTIN_64");
        }
        if (rule65Score(netting)) {
            problems.add("NETTIN_65");
        }
        if (rule66LimitAmount(netting)) {
            problems.add("NETTIN_66");
        }
        if (rule67Term(netting)) {
            problems.add("NETTIN_67");
        }
        if (rule68Priority(netting)) {
            problems.add("NETTIN_68");
        }
        if (rule69RatePercent(netting)) {
            problems.add("NETTIN_69");
        }
        if (rule70Attempts(netting)) {
            problems.add("NETTIN_70");
        }
        if (rule71Amount(netting)) {
            problems.add("NETTIN_71");
        }
        if (rule72FeeAmount(netting)) {
            problems.add("NETTIN_72");
        }
        if (rule73Score(netting)) {
            problems.add("NETTIN_73");
        }
        if (rule74LimitAmount(netting)) {
            problems.add("NETTIN_74");
        }
        if (rule75Term(netting)) {
            problems.add("NETTIN_75");
        }
        if (rule76Priority(netting)) {
            problems.add("NETTIN_76");
        }
        if (rule77RatePercent(netting)) {
            problems.add("NETTIN_77");
        }
        if (rule78Attempts(netting)) {
            problems.add("NETTIN_78");
        }
        if (rule79Amount(netting)) {
            problems.add("NETTIN_79");
        }
        if (rule80FeeAmount(netting)) {
            problems.add("NETTIN_80");
        }
        if (rule81Score(netting)) {
            problems.add("NETTIN_81");
        }
        if (rule82LimitAmount(netting)) {
            problems.add("NETTIN_82");
        }
        if (rule83Term(netting)) {
            problems.add("NETTIN_83");
        }
        if (rule84Priority(netting)) {
            problems.add("NETTIN_84");
        }
        if (rule85RatePercent(netting)) {
            problems.add("NETTIN_85");
        }
        if (rule86Attempts(netting)) {
            problems.add("NETTIN_86");
        }
        if (rule87Amount(netting)) {
            problems.add("NETTIN_87");
        }
        if (rule88FeeAmount(netting)) {
            problems.add("NETTIN_88");
        }
        if (rule89Score(netting)) {
            problems.add("NETTIN_89");
        }
        if (rule90LimitAmount(netting)) {
            problems.add("NETTIN_90");
        }
        if (rule91Term(netting)) {
            problems.add("NETTIN_91");
        }
        if (rule92Priority(netting)) {
            problems.add("NETTIN_92");
        }
        if (rule93RatePercent(netting)) {
            problems.add("NETTIN_93");
        }
        if (rule94Attempts(netting)) {
            problems.add("NETTIN_94");
        }
        if (rule95Amount(netting)) {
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

    /** NETTIN_01: score > 25. */
    boolean rule1Score(Netting netting) {
        return netting.getScore() > 25;
    }

    /** NETTIN_02: limitAmount < 5000. */
    boolean rule2LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_03: term > 11. */
    boolean rule3Term(Netting netting) {
        return netting.getTerm() > 11;
    }

    /** NETTIN_04: priority < 2. */
    boolean rule4Priority(Netting netting) {
        return netting.getPriority() < 2;
    }

    /** NETTIN_05: ratePercent < 14.0. */
    boolean rule5RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("14.0")) < 0;
    }

    /** NETTIN_06: attempts >= 28. */
    boolean rule6Attempts(Netting netting) {
        return netting.getAttempts() >= 28;
    }

    /** NETTIN_07: amount >= 10000. */
    boolean rule7Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** NETTIN_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** NETTIN_09: score > 2. */
    boolean rule9Score(Netting netting) {
        return netting.getScore() > 2;
    }

    /** NETTIN_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_11: term >= 26. */
    boolean rule11Term(Netting netting) {
        return netting.getTerm() >= 26;
    }

    /** NETTIN_12: priority < 38. */
    boolean rule12Priority(Netting netting) {
        return netting.getPriority() < 38;
    }

    /** NETTIN_13: ratePercent > 21.64. */
    boolean rule13RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("21.64")) > 0;
    }

    /** NETTIN_14: attempts >= 12. */
    boolean rule14Attempts(Netting netting) {
        return netting.getAttempts() >= 12;
    }

    /** NETTIN_15: amount >= 2500. */
    boolean rule15Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_16: feeAmount >= 25000. */
    boolean rule16FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_17: score > 22. */
    boolean rule17Score(Netting netting) {
        return netting.getScore() > 22;
    }

    /** NETTIN_18: limitAmount >= 25000. */
    boolean rule18LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_19: term >= 21. */
    boolean rule19Term(Netting netting) {
        return netting.getTerm() >= 21;
    }

    /** NETTIN_20: priority < 27. */
    boolean rule20Priority(Netting netting) {
        return netting.getPriority() < 27;
    }

    /** NETTIN_21: ratePercent < 5.43. */
    boolean rule21RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("5.43")) < 0;
    }

    /** NETTIN_22: attempts < 29. */
    boolean rule22Attempts(Netting netting) {
        return netting.getAttempts() < 29;
    }

    /** NETTIN_23: amount > 2500. */
    boolean rule23Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** NETTIN_24: feeAmount > 500. */
    boolean rule24FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** NETTIN_25: score >= 24. */
    boolean rule25Score(Netting netting) {
        return netting.getScore() >= 24;
    }

    /** NETTIN_26: limitAmount < 5000. */
    boolean rule26LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_27: term >= 38. */
    boolean rule27Term(Netting netting) {
        return netting.getTerm() >= 38;
    }

    /** NETTIN_28: priority > 21. */
    boolean rule28Priority(Netting netting) {
        return netting.getPriority() > 21;
    }

    /** NETTIN_29: ratePercent > 19.62. */
    boolean rule29RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("19.62")) > 0;
    }

    /** NETTIN_30: attempts > 25. */
    boolean rule30Attempts(Netting netting) {
        return netting.getAttempts() > 25;
    }

    /** NETTIN_31: amount >= 500. */
    boolean rule31Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_32: feeAmount >= 250. */
    boolean rule32FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** NETTIN_33: score >= 22. */
    boolean rule33Score(Netting netting) {
        return netting.getScore() >= 22;
    }

    /** NETTIN_34: limitAmount < 5000. */
    boolean rule34LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_35: term >= 13. */
    boolean rule35Term(Netting netting) {
        return netting.getTerm() >= 13;
    }

    /** NETTIN_36: priority < 18. */
    boolean rule36Priority(Netting netting) {
        return netting.getPriority() < 18;
    }

    /** NETTIN_37: ratePercent > 2.21. */
    boolean rule37RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("2.21")) > 0;
    }

    /** NETTIN_38: attempts > 5. */
    boolean rule38Attempts(Netting netting) {
        return netting.getAttempts() > 5;
    }

    /** NETTIN_39: amount < 2500. */
    boolean rule39Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_40: feeAmount > 25000. */
    boolean rule40FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_41: score > 37. */
    boolean rule41Score(Netting netting) {
        return netting.getScore() > 37;
    }

    /** NETTIN_42: limitAmount < 2500. */
    boolean rule42LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_43: term < 18. */
    boolean rule43Term(Netting netting) {
        return netting.getTerm() < 18;
    }

    /** NETTIN_44: priority >= 23. */
    boolean rule44Priority(Netting netting) {
        return netting.getPriority() >= 23;
    }

    /** NETTIN_45: ratePercent > 13.34. */
    boolean rule45RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("13.34")) > 0;
    }

    /** NETTIN_46: attempts < 25. */
    boolean rule46Attempts(Netting netting) {
        return netting.getAttempts() < 25;
    }

    /** NETTIN_47: amount < 2500. */
    boolean rule47Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** NETTIN_48: feeAmount >= 500. */
    boolean rule48FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** NETTIN_49: score >= 23. */
    boolean rule49Score(Netting netting) {
        return netting.getScore() >= 23;
    }

    /** NETTIN_50: limitAmount < 10000. */
    boolean rule50LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_51: term >= 27. */
    boolean rule51Term(Netting netting) {
        return netting.getTerm() >= 27;
    }

    /** NETTIN_52: priority >= 15. */
    boolean rule52Priority(Netting netting) {
        return netting.getPriority() >= 15;
    }

    /** NETTIN_53: ratePercent > 21.22. */
    boolean rule53RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("21.22")) > 0;
    }

    /** NETTIN_54: attempts < 32. */
    boolean rule54Attempts(Netting netting) {
        return netting.getAttempts() < 32;
    }

    /** NETTIN_55: amount < 5000. */
    boolean rule55Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_56: feeAmount < 1000. */
    boolean rule56FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** NETTIN_57: score > 10. */
    boolean rule57Score(Netting netting) {
        return netting.getScore() > 10;
    }

    /** NETTIN_58: limitAmount > 250. */
    boolean rule58LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** NETTIN_59: term >= 25. */
    boolean rule59Term(Netting netting) {
        return netting.getTerm() >= 25;
    }

    /** NETTIN_60: priority > 23. */
    boolean rule60Priority(Netting netting) {
        return netting.getPriority() > 23;
    }

    /** NETTIN_61: ratePercent < 10.21. */
    boolean rule61RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("10.21")) < 0;
    }

    /** NETTIN_62: attempts < 38. */
    boolean rule62Attempts(Netting netting) {
        return netting.getAttempts() < 38;
    }

    /** NETTIN_63: amount < 250. */
    boolean rule63Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_64: feeAmount < 500. */
    boolean rule64FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** NETTIN_65: score < 35. */
    boolean rule65Score(Netting netting) {
        return netting.getScore() < 35;
    }

    /** NETTIN_66: limitAmount < 250. */
    boolean rule66LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** NETTIN_67: term < 5. */
    boolean rule67Term(Netting netting) {
        return netting.getTerm() < 5;
    }

    /** NETTIN_68: priority < 13. */
    boolean rule68Priority(Netting netting) {
        return netting.getPriority() < 13;
    }

    /** NETTIN_69: ratePercent >= 9.6. */
    boolean rule69RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("9.6")) >= 0;
    }

    /** NETTIN_70: attempts >= 20. */
    boolean rule70Attempts(Netting netting) {
        return netting.getAttempts() >= 20;
    }

    /** NETTIN_71: amount >= 25000. */
    boolean rule71Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_72: feeAmount >= 2500. */
    boolean rule72FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** NETTIN_73: score > 21. */
    boolean rule73Score(Netting netting) {
        return netting.getScore() > 21;
    }

    /** NETTIN_74: limitAmount < 5000. */
    boolean rule74LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_75: term > 16. */
    boolean rule75Term(Netting netting) {
        return netting.getTerm() > 16;
    }

    /** NETTIN_76: priority > 5. */
    boolean rule76Priority(Netting netting) {
        return netting.getPriority() > 5;
    }

    /** NETTIN_77: ratePercent > 7.21. */
    boolean rule77RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("7.21")) > 0;
    }

    /** NETTIN_78: attempts >= 6. */
    boolean rule78Attempts(Netting netting) {
        return netting.getAttempts() >= 6;
    }

    /** NETTIN_79: amount >= 1000. */
    boolean rule79Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** NETTIN_80: feeAmount >= 25000. */
    boolean rule80FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_81: score >= 14. */
    boolean rule81Score(Netting netting) {
        return netting.getScore() >= 14;
    }

    /** NETTIN_82: limitAmount < 10000. */
    boolean rule82LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** NETTIN_83: term >= 7. */
    boolean rule83Term(Netting netting) {
        return netting.getTerm() >= 7;
    }

    /** NETTIN_84: priority >= 4. */
    boolean rule84Priority(Netting netting) {
        return netting.getPriority() >= 4;
    }

    /** NETTIN_85: ratePercent >= 21.69. */
    boolean rule85RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("21.69")) >= 0;
    }

    /** NETTIN_86: attempts >= 22. */
    boolean rule86Attempts(Netting netting) {
        return netting.getAttempts() >= 22;
    }

    /** NETTIN_87: amount < 5000. */
    boolean rule87Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** NETTIN_88: feeAmount >= 25000. */
    boolean rule88FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** NETTIN_89: score > 16. */
    boolean rule89Score(Netting netting) {
        return netting.getScore() > 16;
    }

    /** NETTIN_90: limitAmount > 25000. */
    boolean rule90LimitAmount(Netting netting) {
        return netting.getLimitAmount() != null && netting.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** NETTIN_91: term > 34. */
    boolean rule91Term(Netting netting) {
        return netting.getTerm() > 34;
    }

    /** NETTIN_92: priority > 2. */
    boolean rule92Priority(Netting netting) {
        return netting.getPriority() > 2;
    }

    /** NETTIN_93: ratePercent < 19.18. */
    boolean rule93RatePercent(Netting netting) {
        return netting.getRatePercent() != null && netting.getRatePercent().compareTo(new BigDecimal("19.18")) < 0;
    }

    /** NETTIN_94: attempts >= 23. */
    boolean rule94Attempts(Netting netting) {
        return netting.getAttempts() >= 23;
    }

    /** NETTIN_95: amount >= 5000. */
    boolean rule95Amount(Netting netting) {
        return netting.getAmount() != null && netting.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** NETTIN_96: feeAmount < 25000. */
    boolean rule96FeeAmount(Netting netting) {
        return netting.getFeeAmount() != null && netting.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** NETTIN_97: score > 24. */
    boolean rule97Score(Netting netting) {
        return netting.getScore() > 24;
    }
}
