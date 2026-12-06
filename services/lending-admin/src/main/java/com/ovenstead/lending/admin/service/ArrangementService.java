package com.ovenstead.lending.admin.service;

import com.ovenstead.lending.admin.domain.Arrangement;
import com.ovenstead.lending.admin.repository.ArrangementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Arrangement. Thresholds agreed with the lending product owner. */
public class ArrangementService {

    private final ArrangementRepository repository;

    public ArrangementService(ArrangementRepository repository) {
        this.repository = repository;
    }

    public Arrangement create(Arrangement arrangement) {
        List<String> problems = validate(arrangement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(arrangement);
    }

    public List<String> validate(Arrangement arrangement) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(arrangement)) {
            problems.add("ARRANG_01");
        }
        if (rule2RatePercent(arrangement)) {
            problems.add("ARRANG_02");
        }
        if (rule3FeeAmount(arrangement)) {
            problems.add("ARRANG_03");
        }
        if (rule4Term(arrangement)) {
            problems.add("ARRANG_04");
        }
        if (rule5Priority(arrangement)) {
            problems.add("ARRANG_05");
        }
        if (rule6Attempts(arrangement)) {
            problems.add("ARRANG_06");
        }
        if (rule7LimitAmount(arrangement)) {
            problems.add("ARRANG_07");
        }
        if (rule8Amount(arrangement)) {
            problems.add("ARRANG_08");
        }
        if (rule9Score(arrangement)) {
            problems.add("ARRANG_09");
        }
        if (rule10RatePercent(arrangement)) {
            problems.add("ARRANG_10");
        }
        if (rule11FeeAmount(arrangement)) {
            problems.add("ARRANG_11");
        }
        if (rule12Term(arrangement)) {
            problems.add("ARRANG_12");
        }
        if (rule13Priority(arrangement)) {
            problems.add("ARRANG_13");
        }
        if (rule14Attempts(arrangement)) {
            problems.add("ARRANG_14");
        }
        if (rule15LimitAmount(arrangement)) {
            problems.add("ARRANG_15");
        }
        if (rule16Amount(arrangement)) {
            problems.add("ARRANG_16");
        }
        if (rule17Score(arrangement)) {
            problems.add("ARRANG_17");
        }
        if (rule18RatePercent(arrangement)) {
            problems.add("ARRANG_18");
        }
        if (rule19FeeAmount(arrangement)) {
            problems.add("ARRANG_19");
        }
        if (rule20Term(arrangement)) {
            problems.add("ARRANG_20");
        }
        if (rule21Priority(arrangement)) {
            problems.add("ARRANG_21");
        }
        if (rule22Attempts(arrangement)) {
            problems.add("ARRANG_22");
        }
        if (rule23LimitAmount(arrangement)) {
            problems.add("ARRANG_23");
        }
        if (rule24Amount(arrangement)) {
            problems.add("ARRANG_24");
        }
        if (rule25Score(arrangement)) {
            problems.add("ARRANG_25");
        }
        if (rule26RatePercent(arrangement)) {
            problems.add("ARRANG_26");
        }
        if (rule27FeeAmount(arrangement)) {
            problems.add("ARRANG_27");
        }
        if (rule28Term(arrangement)) {
            problems.add("ARRANG_28");
        }
        if (rule29Priority(arrangement)) {
            problems.add("ARRANG_29");
        }
        if (rule30Attempts(arrangement)) {
            problems.add("ARRANG_30");
        }
        if (rule31LimitAmount(arrangement)) {
            problems.add("ARRANG_31");
        }
        if (rule32Amount(arrangement)) {
            problems.add("ARRANG_32");
        }
        if (rule33Score(arrangement)) {
            problems.add("ARRANG_33");
        }
        if (rule34RatePercent(arrangement)) {
            problems.add("ARRANG_34");
        }
        if (rule35FeeAmount(arrangement)) {
            problems.add("ARRANG_35");
        }
        if (rule36Term(arrangement)) {
            problems.add("ARRANG_36");
        }
        if (rule37Priority(arrangement)) {
            problems.add("ARRANG_37");
        }
        if (rule38Attempts(arrangement)) {
            problems.add("ARRANG_38");
        }
        if (rule39LimitAmount(arrangement)) {
            problems.add("ARRANG_39");
        }
        if (rule40Amount(arrangement)) {
            problems.add("ARRANG_40");
        }
        if (rule41Score(arrangement)) {
            problems.add("ARRANG_41");
        }
        if (rule42RatePercent(arrangement)) {
            problems.add("ARRANG_42");
        }
        if (rule43FeeAmount(arrangement)) {
            problems.add("ARRANG_43");
        }
        if (rule44Term(arrangement)) {
            problems.add("ARRANG_44");
        }
        if (rule45Priority(arrangement)) {
            problems.add("ARRANG_45");
        }
        if (rule46Attempts(arrangement)) {
            problems.add("ARRANG_46");
        }
        if (rule47LimitAmount(arrangement)) {
            problems.add("ARRANG_47");
        }
        if (rule48Amount(arrangement)) {
            problems.add("ARRANG_48");
        }
        if (rule49Score(arrangement)) {
            problems.add("ARRANG_49");
        }
        if (rule50RatePercent(arrangement)) {
            problems.add("ARRANG_50");
        }
        if (rule51FeeAmount(arrangement)) {
            problems.add("ARRANG_51");
        }
        if (rule52Term(arrangement)) {
            problems.add("ARRANG_52");
        }
        if (rule53Priority(arrangement)) {
            problems.add("ARRANG_53");
        }
        if (rule54Attempts(arrangement)) {
            problems.add("ARRANG_54");
        }
        if (rule55LimitAmount(arrangement)) {
            problems.add("ARRANG_55");
        }
        if (rule56Amount(arrangement)) {
            problems.add("ARRANG_56");
        }
        if (rule57Score(arrangement)) {
            problems.add("ARRANG_57");
        }
        if (rule58RatePercent(arrangement)) {
            problems.add("ARRANG_58");
        }
        if (rule59FeeAmount(arrangement)) {
            problems.add("ARRANG_59");
        }
        if (rule60Term(arrangement)) {
            problems.add("ARRANG_60");
        }
        if (rule61Priority(arrangement)) {
            problems.add("ARRANG_61");
        }
        if (rule62Attempts(arrangement)) {
            problems.add("ARRANG_62");
        }
        if (rule63LimitAmount(arrangement)) {
            problems.add("ARRANG_63");
        }
        if (rule64Amount(arrangement)) {
            problems.add("ARRANG_64");
        }
        if (rule65Score(arrangement)) {
            problems.add("ARRANG_65");
        }
        if (rule66RatePercent(arrangement)) {
            problems.add("ARRANG_66");
        }
        if (rule67FeeAmount(arrangement)) {
            problems.add("ARRANG_67");
        }
        if (rule68Term(arrangement)) {
            problems.add("ARRANG_68");
        }
        if (rule69Priority(arrangement)) {
            problems.add("ARRANG_69");
        }
        if (rule70Attempts(arrangement)) {
            problems.add("ARRANG_70");
        }
        if (rule71LimitAmount(arrangement)) {
            problems.add("ARRANG_71");
        }
        if (rule72Amount(arrangement)) {
            problems.add("ARRANG_72");
        }
        if (rule73Score(arrangement)) {
            problems.add("ARRANG_73");
        }
        if (rule74RatePercent(arrangement)) {
            problems.add("ARRANG_74");
        }
        if (rule75FeeAmount(arrangement)) {
            problems.add("ARRANG_75");
        }
        if (rule76Term(arrangement)) {
            problems.add("ARRANG_76");
        }
        if (rule77Priority(arrangement)) {
            problems.add("ARRANG_77");
        }
        if (rule78Attempts(arrangement)) {
            problems.add("ARRANG_78");
        }
        if (rule79LimitAmount(arrangement)) {
            problems.add("ARRANG_79");
        }
        if (rule80Amount(arrangement)) {
            problems.add("ARRANG_80");
        }
        if (rule81Score(arrangement)) {
            problems.add("ARRANG_81");
        }
        if (rule82RatePercent(arrangement)) {
            problems.add("ARRANG_82");
        }
        if (rule83FeeAmount(arrangement)) {
            problems.add("ARRANG_83");
        }
        if (rule84Term(arrangement)) {
            problems.add("ARRANG_84");
        }
        if (rule85Priority(arrangement)) {
            problems.add("ARRANG_85");
        }
        if (rule86Attempts(arrangement)) {
            problems.add("ARRANG_86");
        }
        if (rule87LimitAmount(arrangement)) {
            problems.add("ARRANG_87");
        }
        if (rule88Amount(arrangement)) {
            problems.add("ARRANG_88");
        }
        if (rule89Score(arrangement)) {
            problems.add("ARRANG_89");
        }
        if (rule90RatePercent(arrangement)) {
            problems.add("ARRANG_90");
        }
        if (rule91FeeAmount(arrangement)) {
            problems.add("ARRANG_91");
        }
        if (rule92Term(arrangement)) {
            problems.add("ARRANG_92");
        }
        if (rule93Priority(arrangement)) {
            problems.add("ARRANG_93");
        }
        if (rule94Attempts(arrangement)) {
            problems.add("ARRANG_94");
        }
        if (rule95LimitAmount(arrangement)) {
            problems.add("ARRANG_95");
        }
        if (rule96Amount(arrangement)) {
            problems.add("ARRANG_96");
        }
        if (rule97Score(arrangement)) {
            problems.add("ARRANG_97");
        }
        return problems;
    }

    /** ARRANG_01: score > 17. */
    boolean rule1Score(Arrangement arrangement) {
        return arrangement.getScore() > 17;
    }

    /** ARRANG_02: ratePercent >= 17.07. */
    boolean rule2RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("17.07")) >= 0;
    }

    /** ARRANG_03: feeAmount < 1000. */
    boolean rule3FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_04: term < 37. */
    boolean rule4Term(Arrangement arrangement) {
        return arrangement.getTerm() < 37;
    }

    /** ARRANG_05: priority >= 29. */
    boolean rule5Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 29;
    }

    /** ARRANG_06: attempts < 3. */
    boolean rule6Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 3;
    }

    /** ARRANG_07: limitAmount >= 500. */
    boolean rule7LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_08: amount < 500. */
    boolean rule8Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARRANG_09: score > 30. */
    boolean rule9Score(Arrangement arrangement) {
        return arrangement.getScore() > 30;
    }

    /** ARRANG_10: ratePercent < 4.65. */
    boolean rule10RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("4.65")) < 0;
    }

    /** ARRANG_11: feeAmount > 2500. */
    boolean rule11FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_12: term > 10. */
    boolean rule12Term(Arrangement arrangement) {
        return arrangement.getTerm() > 10;
    }

    /** ARRANG_13: priority < 3. */
    boolean rule13Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 3;
    }

    /** ARRANG_14: attempts >= 23. */
    boolean rule14Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 23;
    }

    /** ARRANG_15: limitAmount > 500. */
    boolean rule15LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_16: amount >= 25000. */
    boolean rule16Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_17: score >= 18. */
    boolean rule17Score(Arrangement arrangement) {
        return arrangement.getScore() >= 18;
    }

    /** ARRANG_18: ratePercent >= 29.57. */
    boolean rule18RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("29.57")) >= 0;
    }

    /** ARRANG_19: feeAmount > 1000. */
    boolean rule19FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_20: term > 24. */
    boolean rule20Term(Arrangement arrangement) {
        return arrangement.getTerm() > 24;
    }

    /** ARRANG_21: priority > 21. */
    boolean rule21Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 21;
    }

    /** ARRANG_22: attempts > 20. */
    boolean rule22Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 20;
    }

    /** ARRANG_23: limitAmount < 25000. */
    boolean rule23LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_24: amount < 1000. */
    boolean rule24Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_25: score < 22. */
    boolean rule25Score(Arrangement arrangement) {
        return arrangement.getScore() < 22;
    }

    /** ARRANG_26: ratePercent < 7.96. */
    boolean rule26RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("7.96")) < 0;
    }

    /** ARRANG_27: feeAmount >= 250. */
    boolean rule27FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_28: term < 4. */
    boolean rule28Term(Arrangement arrangement) {
        return arrangement.getTerm() < 4;
    }

    /** ARRANG_29: priority < 36. */
    boolean rule29Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 36;
    }

    /** ARRANG_30: attempts >= 6. */
    boolean rule30Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 6;
    }

    /** ARRANG_31: limitAmount > 10000. */
    boolean rule31LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_32: amount > 25000. */
    boolean rule32Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_33: score >= 29. */
    boolean rule33Score(Arrangement arrangement) {
        return arrangement.getScore() >= 29;
    }

    /** ARRANG_34: ratePercent > 2.97. */
    boolean rule34RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("2.97")) > 0;
    }

    /** ARRANG_35: feeAmount >= 500. */
    boolean rule35FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_36: term >= 4. */
    boolean rule36Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 4;
    }

    /** ARRANG_37: priority < 39. */
    boolean rule37Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 39;
    }

    /** ARRANG_38: attempts < 2. */
    boolean rule38Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 2;
    }

    /** ARRANG_39: limitAmount > 25000. */
    boolean rule39LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_40: amount >= 5000. */
    boolean rule40Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARRANG_41: score > 38. */
    boolean rule41Score(Arrangement arrangement) {
        return arrangement.getScore() > 38;
    }

    /** ARRANG_42: ratePercent >= 27.92. */
    boolean rule42RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("27.92")) >= 0;
    }

    /** ARRANG_43: feeAmount < 5000. */
    boolean rule43FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_44: term >= 21. */
    boolean rule44Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 21;
    }

    /** ARRANG_45: priority < 36. */
    boolean rule45Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 36;
    }

    /** ARRANG_46: attempts > 13. */
    boolean rule46Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 13;
    }

    /** ARRANG_47: limitAmount > 5000. */
    boolean rule47LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_48: amount > 5000. */
    boolean rule48Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_49: score >= 18. */
    boolean rule49Score(Arrangement arrangement) {
        return arrangement.getScore() >= 18;
    }

    /** ARRANG_50: ratePercent >= 18.5. */
    boolean rule50RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("18.5")) >= 0;
    }

    /** ARRANG_51: feeAmount < 250. */
    boolean rule51FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARRANG_52: term >= 32. */
    boolean rule52Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 32;
    }

    /** ARRANG_53: priority >= 28. */
    boolean rule53Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 28;
    }

    /** ARRANG_54: attempts >= 26. */
    boolean rule54Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 26;
    }

    /** ARRANG_55: limitAmount >= 2500. */
    boolean rule55LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARRANG_56: amount > 10000. */
    boolean rule56Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_57: score < 36. */
    boolean rule57Score(Arrangement arrangement) {
        return arrangement.getScore() < 36;
    }

    /** ARRANG_58: ratePercent > 13.08. */
    boolean rule58RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("13.08")) > 0;
    }

    /** ARRANG_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_60: term > 24. */
    boolean rule60Term(Arrangement arrangement) {
        return arrangement.getTerm() > 24;
    }

    /** ARRANG_61: priority < 17. */
    boolean rule61Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 17;
    }

    /** ARRANG_62: attempts < 11. */
    boolean rule62Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 11;
    }

    /** ARRANG_63: limitAmount >= 1000. */
    boolean rule63LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_64: amount > 25000. */
    boolean rule64Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_65: score > 37. */
    boolean rule65Score(Arrangement arrangement) {
        return arrangement.getScore() > 37;
    }

    /** ARRANG_66: ratePercent < 18.23. */
    boolean rule66RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("18.23")) < 0;
    }

    /** ARRANG_67: feeAmount > 2500. */
    boolean rule67FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_68: term < 18. */
    boolean rule68Term(Arrangement arrangement) {
        return arrangement.getTerm() < 18;
    }

    /** ARRANG_69: priority > 7. */
    boolean rule69Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 7;
    }

    /** ARRANG_70: attempts > 20. */
    boolean rule70Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 20;
    }

    /** ARRANG_71: limitAmount > 1000. */
    boolean rule71LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_72: amount < 500. */
    boolean rule72Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARRANG_73: score < 14. */
    boolean rule73Score(Arrangement arrangement) {
        return arrangement.getScore() < 14;
    }

    /** ARRANG_74: ratePercent >= 28.2. */
    boolean rule74RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("28.2")) >= 0;
    }

    /** ARRANG_75: feeAmount < 500. */
    boolean rule75FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ARRANG_76: term > 21. */
    boolean rule76Term(Arrangement arrangement) {
        return arrangement.getTerm() > 21;
    }

    /** ARRANG_77: priority > 4. */
    boolean rule77Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 4;
    }

    /** ARRANG_78: attempts >= 29. */
    boolean rule78Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 29;
    }

    /** ARRANG_79: limitAmount >= 250. */
    boolean rule79LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_80: amount < 1000. */
    boolean rule80Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_81: score > 23. */
    boolean rule81Score(Arrangement arrangement) {
        return arrangement.getScore() > 23;
    }

    /** ARRANG_82: ratePercent > 5.96. */
    boolean rule82RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("5.96")) > 0;
    }

    /** ARRANG_83: feeAmount >= 250. */
    boolean rule83FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_84: term < 35. */
    boolean rule84Term(Arrangement arrangement) {
        return arrangement.getTerm() < 35;
    }

    /** ARRANG_85: priority >= 6. */
    boolean rule85Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 6;
    }

    /** ARRANG_86: attempts >= 22. */
    boolean rule86Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 22;
    }

    /** ARRANG_87: limitAmount >= 25000. */
    boolean rule87LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_88: amount > 1000. */
    boolean rule88Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_89: score >= 13. */
    boolean rule89Score(Arrangement arrangement) {
        return arrangement.getScore() >= 13;
    }

    /** ARRANG_90: ratePercent > 9.35. */
    boolean rule90RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("9.35")) > 0;
    }

    /** ARRANG_91: feeAmount >= 10000. */
    boolean rule91FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ARRANG_92: term < 22. */
    boolean rule92Term(Arrangement arrangement) {
        return arrangement.getTerm() < 22;
    }

    /** ARRANG_93: priority < 3. */
    boolean rule93Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 3;
    }

    /** ARRANG_94: attempts >= 20. */
    boolean rule94Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 20;
    }

    /** ARRANG_95: limitAmount < 10000. */
    boolean rule95LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_96: amount > 25000. */
    boolean rule96Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_97: score >= 28. */
    boolean rule97Score(Arrangement arrangement) {
        return arrangement.getScore() >= 28;
    }
}
