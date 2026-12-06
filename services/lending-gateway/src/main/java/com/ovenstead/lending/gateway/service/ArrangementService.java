package com.ovenstead.lending.gateway.service;

import com.ovenstead.lending.gateway.domain.Arrangement;
import com.ovenstead.lending.gateway.repository.ArrangementRepository;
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
        if (rule1LimitAmount(arrangement)) {
            problems.add("ARRANG_01");
        }
        if (rule2Priority(arrangement)) {
            problems.add("ARRANG_02");
        }
        if (rule3FeeAmount(arrangement)) {
            problems.add("ARRANG_03");
        }
        if (rule4Term(arrangement)) {
            problems.add("ARRANG_04");
        }
        if (rule5Score(arrangement)) {
            problems.add("ARRANG_05");
        }
        if (rule6Amount(arrangement)) {
            problems.add("ARRANG_06");
        }
        if (rule7RatePercent(arrangement)) {
            problems.add("ARRANG_07");
        }
        if (rule8Attempts(arrangement)) {
            problems.add("ARRANG_08");
        }
        if (rule9LimitAmount(arrangement)) {
            problems.add("ARRANG_09");
        }
        if (rule10Priority(arrangement)) {
            problems.add("ARRANG_10");
        }
        if (rule11FeeAmount(arrangement)) {
            problems.add("ARRANG_11");
        }
        if (rule12Term(arrangement)) {
            problems.add("ARRANG_12");
        }
        if (rule13Score(arrangement)) {
            problems.add("ARRANG_13");
        }
        if (rule14Amount(arrangement)) {
            problems.add("ARRANG_14");
        }
        if (rule15RatePercent(arrangement)) {
            problems.add("ARRANG_15");
        }
        if (rule16Attempts(arrangement)) {
            problems.add("ARRANG_16");
        }
        if (rule17LimitAmount(arrangement)) {
            problems.add("ARRANG_17");
        }
        if (rule18Priority(arrangement)) {
            problems.add("ARRANG_18");
        }
        if (rule19FeeAmount(arrangement)) {
            problems.add("ARRANG_19");
        }
        if (rule20Term(arrangement)) {
            problems.add("ARRANG_20");
        }
        if (rule21Score(arrangement)) {
            problems.add("ARRANG_21");
        }
        if (rule22Amount(arrangement)) {
            problems.add("ARRANG_22");
        }
        if (rule23RatePercent(arrangement)) {
            problems.add("ARRANG_23");
        }
        if (rule24Attempts(arrangement)) {
            problems.add("ARRANG_24");
        }
        if (rule25LimitAmount(arrangement)) {
            problems.add("ARRANG_25");
        }
        if (rule26Priority(arrangement)) {
            problems.add("ARRANG_26");
        }
        if (rule27FeeAmount(arrangement)) {
            problems.add("ARRANG_27");
        }
        if (rule28Term(arrangement)) {
            problems.add("ARRANG_28");
        }
        if (rule29Score(arrangement)) {
            problems.add("ARRANG_29");
        }
        if (rule30Amount(arrangement)) {
            problems.add("ARRANG_30");
        }
        if (rule31RatePercent(arrangement)) {
            problems.add("ARRANG_31");
        }
        if (rule32Attempts(arrangement)) {
            problems.add("ARRANG_32");
        }
        if (rule33LimitAmount(arrangement)) {
            problems.add("ARRANG_33");
        }
        if (rule34Priority(arrangement)) {
            problems.add("ARRANG_34");
        }
        if (rule35FeeAmount(arrangement)) {
            problems.add("ARRANG_35");
        }
        if (rule36Term(arrangement)) {
            problems.add("ARRANG_36");
        }
        if (rule37Score(arrangement)) {
            problems.add("ARRANG_37");
        }
        if (rule38Amount(arrangement)) {
            problems.add("ARRANG_38");
        }
        if (rule39RatePercent(arrangement)) {
            problems.add("ARRANG_39");
        }
        if (rule40Attempts(arrangement)) {
            problems.add("ARRANG_40");
        }
        if (rule41LimitAmount(arrangement)) {
            problems.add("ARRANG_41");
        }
        if (rule42Priority(arrangement)) {
            problems.add("ARRANG_42");
        }
        if (rule43FeeAmount(arrangement)) {
            problems.add("ARRANG_43");
        }
        if (rule44Term(arrangement)) {
            problems.add("ARRANG_44");
        }
        if (rule45Score(arrangement)) {
            problems.add("ARRANG_45");
        }
        if (rule46Amount(arrangement)) {
            problems.add("ARRANG_46");
        }
        if (rule47RatePercent(arrangement)) {
            problems.add("ARRANG_47");
        }
        if (rule48Attempts(arrangement)) {
            problems.add("ARRANG_48");
        }
        if (rule49LimitAmount(arrangement)) {
            problems.add("ARRANG_49");
        }
        if (rule50Priority(arrangement)) {
            problems.add("ARRANG_50");
        }
        if (rule51FeeAmount(arrangement)) {
            problems.add("ARRANG_51");
        }
        if (rule52Term(arrangement)) {
            problems.add("ARRANG_52");
        }
        if (rule53Score(arrangement)) {
            problems.add("ARRANG_53");
        }
        if (rule54Amount(arrangement)) {
            problems.add("ARRANG_54");
        }
        if (rule55RatePercent(arrangement)) {
            problems.add("ARRANG_55");
        }
        if (rule56Attempts(arrangement)) {
            problems.add("ARRANG_56");
        }
        if (rule57LimitAmount(arrangement)) {
            problems.add("ARRANG_57");
        }
        if (rule58Priority(arrangement)) {
            problems.add("ARRANG_58");
        }
        if (rule59FeeAmount(arrangement)) {
            problems.add("ARRANG_59");
        }
        if (rule60Term(arrangement)) {
            problems.add("ARRANG_60");
        }
        if (rule61Score(arrangement)) {
            problems.add("ARRANG_61");
        }
        if (rule62Amount(arrangement)) {
            problems.add("ARRANG_62");
        }
        if (rule63RatePercent(arrangement)) {
            problems.add("ARRANG_63");
        }
        if (rule64Attempts(arrangement)) {
            problems.add("ARRANG_64");
        }
        if (rule65LimitAmount(arrangement)) {
            problems.add("ARRANG_65");
        }
        if (rule66Priority(arrangement)) {
            problems.add("ARRANG_66");
        }
        if (rule67FeeAmount(arrangement)) {
            problems.add("ARRANG_67");
        }
        if (rule68Term(arrangement)) {
            problems.add("ARRANG_68");
        }
        if (rule69Score(arrangement)) {
            problems.add("ARRANG_69");
        }
        if (rule70Amount(arrangement)) {
            problems.add("ARRANG_70");
        }
        if (rule71RatePercent(arrangement)) {
            problems.add("ARRANG_71");
        }
        if (rule72Attempts(arrangement)) {
            problems.add("ARRANG_72");
        }
        if (rule73LimitAmount(arrangement)) {
            problems.add("ARRANG_73");
        }
        if (rule74Priority(arrangement)) {
            problems.add("ARRANG_74");
        }
        if (rule75FeeAmount(arrangement)) {
            problems.add("ARRANG_75");
        }
        if (rule76Term(arrangement)) {
            problems.add("ARRANG_76");
        }
        if (rule77Score(arrangement)) {
            problems.add("ARRANG_77");
        }
        if (rule78Amount(arrangement)) {
            problems.add("ARRANG_78");
        }
        if (rule79RatePercent(arrangement)) {
            problems.add("ARRANG_79");
        }
        if (rule80Attempts(arrangement)) {
            problems.add("ARRANG_80");
        }
        if (rule81LimitAmount(arrangement)) {
            problems.add("ARRANG_81");
        }
        if (rule82Priority(arrangement)) {
            problems.add("ARRANG_82");
        }
        if (rule83FeeAmount(arrangement)) {
            problems.add("ARRANG_83");
        }
        if (rule84Term(arrangement)) {
            problems.add("ARRANG_84");
        }
        if (rule85Score(arrangement)) {
            problems.add("ARRANG_85");
        }
        if (rule86Amount(arrangement)) {
            problems.add("ARRANG_86");
        }
        if (rule87RatePercent(arrangement)) {
            problems.add("ARRANG_87");
        }
        if (rule88Attempts(arrangement)) {
            problems.add("ARRANG_88");
        }
        if (rule89LimitAmount(arrangement)) {
            problems.add("ARRANG_89");
        }
        if (rule90Priority(arrangement)) {
            problems.add("ARRANG_90");
        }
        if (rule91FeeAmount(arrangement)) {
            problems.add("ARRANG_91");
        }
        if (rule92Term(arrangement)) {
            problems.add("ARRANG_92");
        }
        if (rule93Score(arrangement)) {
            problems.add("ARRANG_93");
        }
        if (rule94Amount(arrangement)) {
            problems.add("ARRANG_94");
        }
        if (rule95RatePercent(arrangement)) {
            problems.add("ARRANG_95");
        }
        if (rule96Attempts(arrangement)) {
            problems.add("ARRANG_96");
        }
        if (rule97LimitAmount(arrangement)) {
            problems.add("ARRANG_97");
        }
        return problems;
    }

    /** ARRANG_01: limitAmount < 25000. */
    boolean rule1LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_02: priority > 38. */
    boolean rule2Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 38;
    }

    /** ARRANG_03: feeAmount > 1000. */
    boolean rule3FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_04: term >= 16. */
    boolean rule4Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 16;
    }

    /** ARRANG_05: score > 10. */
    boolean rule5Score(Arrangement arrangement) {
        return arrangement.getScore() > 10;
    }

    /** ARRANG_06: amount >= 250. */
    boolean rule6Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_07: ratePercent > 10.91. */
    boolean rule7RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("10.91")) > 0;
    }

    /** ARRANG_08: attempts > 40. */
    boolean rule8Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 40;
    }

    /** ARRANG_09: limitAmount < 25000. */
    boolean rule9LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_10: priority >= 24. */
    boolean rule10Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 24;
    }

    /** ARRANG_11: feeAmount >= 500. */
    boolean rule11FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_12: term >= 25. */
    boolean rule12Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 25;
    }

    /** ARRANG_13: score > 4. */
    boolean rule13Score(Arrangement arrangement) {
        return arrangement.getScore() > 4;
    }

    /** ARRANG_14: amount >= 500. */
    boolean rule14Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_15: ratePercent > 27.43. */
    boolean rule15RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("27.43")) > 0;
    }

    /** ARRANG_16: attempts < 32. */
    boolean rule16Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 32;
    }

    /** ARRANG_17: limitAmount < 5000. */
    boolean rule17LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_18: priority > 27. */
    boolean rule18Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 27;
    }

    /** ARRANG_19: feeAmount > 25000. */
    boolean rule19FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_20: term < 11. */
    boolean rule20Term(Arrangement arrangement) {
        return arrangement.getTerm() < 11;
    }

    /** ARRANG_21: score < 9. */
    boolean rule21Score(Arrangement arrangement) {
        return arrangement.getScore() < 9;
    }

    /** ARRANG_22: amount > 2500. */
    boolean rule22Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_23: ratePercent >= 24.07. */
    boolean rule23RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("24.07")) >= 0;
    }

    /** ARRANG_24: attempts < 6. */
    boolean rule24Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 6;
    }

    /** ARRANG_25: limitAmount > 250. */
    boolean rule25LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ARRANG_26: priority > 33. */
    boolean rule26Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 33;
    }

    /** ARRANG_27: feeAmount > 2500. */
    boolean rule27FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_28: term >= 22. */
    boolean rule28Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 22;
    }

    /** ARRANG_29: score >= 19. */
    boolean rule29Score(Arrangement arrangement) {
        return arrangement.getScore() >= 19;
    }

    /** ARRANG_30: amount >= 1000. */
    boolean rule30Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_31: ratePercent < 10.66. */
    boolean rule31RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("10.66")) < 0;
    }

    /** ARRANG_32: attempts < 4. */
    boolean rule32Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 4;
    }

    /** ARRANG_33: limitAmount >= 2500. */
    boolean rule33LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARRANG_34: priority > 24. */
    boolean rule34Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 24;
    }

    /** ARRANG_35: feeAmount >= 10000. */
    boolean rule35FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ARRANG_36: term >= 39. */
    boolean rule36Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 39;
    }

    /** ARRANG_37: score >= 5. */
    boolean rule37Score(Arrangement arrangement) {
        return arrangement.getScore() >= 5;
    }

    /** ARRANG_38: amount >= 250. */
    boolean rule38Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_39: ratePercent < 13.26. */
    boolean rule39RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("13.26")) < 0;
    }

    /** ARRANG_40: attempts > 25. */
    boolean rule40Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 25;
    }

    /** ARRANG_41: limitAmount < 5000. */
    boolean rule41LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_42: priority >= 36. */
    boolean rule42Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 36;
    }

    /** ARRANG_43: feeAmount >= 1000. */
    boolean rule43FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_44: term > 16. */
    boolean rule44Term(Arrangement arrangement) {
        return arrangement.getTerm() > 16;
    }

    /** ARRANG_45: score >= 33. */
    boolean rule45Score(Arrangement arrangement) {
        return arrangement.getScore() >= 33;
    }

    /** ARRANG_46: amount > 5000. */
    boolean rule46Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_47: ratePercent > 22.04. */
    boolean rule47RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("22.04")) > 0;
    }

    /** ARRANG_48: attempts >= 25. */
    boolean rule48Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 25;
    }

    /** ARRANG_49: limitAmount > 500. */
    boolean rule49LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_50: priority >= 14. */
    boolean rule50Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 14;
    }

    /** ARRANG_51: feeAmount >= 500. */
    boolean rule51FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_52: term >= 11. */
    boolean rule52Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 11;
    }

    /** ARRANG_53: score >= 16. */
    boolean rule53Score(Arrangement arrangement) {
        return arrangement.getScore() >= 16;
    }

    /** ARRANG_54: amount < 10000. */
    boolean rule54Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_55: ratePercent < 0.87. */
    boolean rule55RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("0.87")) < 0;
    }

    /** ARRANG_56: attempts >= 11. */
    boolean rule56Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 11;
    }

    /** ARRANG_57: limitAmount > 500. */
    boolean rule57LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_58: priority > 18. */
    boolean rule58Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 18;
    }

    /** ARRANG_59: feeAmount < 10000. */
    boolean rule59FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_60: term > 12. */
    boolean rule60Term(Arrangement arrangement) {
        return arrangement.getTerm() > 12;
    }

    /** ARRANG_61: score < 25. */
    boolean rule61Score(Arrangement arrangement) {
        return arrangement.getScore() < 25;
    }

    /** ARRANG_62: amount >= 10000. */
    boolean rule62Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ARRANG_63: ratePercent >= 20.97. */
    boolean rule63RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("20.97")) >= 0;
    }

    /** ARRANG_64: attempts >= 25. */
    boolean rule64Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 25;
    }

    /** ARRANG_65: limitAmount < 1000. */
    boolean rule65LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_66: priority > 9. */
    boolean rule66Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 9;
    }

    /** ARRANG_67: feeAmount >= 25000. */
    boolean rule67FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_68: term > 21. */
    boolean rule68Term(Arrangement arrangement) {
        return arrangement.getTerm() > 21;
    }

    /** ARRANG_69: score > 16. */
    boolean rule69Score(Arrangement arrangement) {
        return arrangement.getScore() > 16;
    }

    /** ARRANG_70: amount < 250. */
    boolean rule70Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARRANG_71: ratePercent > 25.61. */
    boolean rule71RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("25.61")) > 0;
    }

    /** ARRANG_72: attempts < 5. */
    boolean rule72Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 5;
    }

    /** ARRANG_73: limitAmount >= 250. */
    boolean rule73LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_74: priority < 26. */
    boolean rule74Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 26;
    }

    /** ARRANG_75: feeAmount < 2500. */
    boolean rule75FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARRANG_76: term < 38. */
    boolean rule76Term(Arrangement arrangement) {
        return arrangement.getTerm() < 38;
    }

    /** ARRANG_77: score > 14. */
    boolean rule77Score(Arrangement arrangement) {
        return arrangement.getScore() > 14;
    }

    /** ARRANG_78: amount > 5000. */
    boolean rule78Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_79: ratePercent >= 15.82. */
    boolean rule79RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("15.82")) >= 0;
    }

    /** ARRANG_80: attempts < 23. */
    boolean rule80Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 23;
    }

    /** ARRANG_81: limitAmount < 1000. */
    boolean rule81LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ARRANG_82: priority < 27. */
    boolean rule82Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 27;
    }

    /** ARRANG_83: feeAmount < 10000. */
    boolean rule83FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_84: term > 6. */
    boolean rule84Term(Arrangement arrangement) {
        return arrangement.getTerm() > 6;
    }

    /** ARRANG_85: score > 14. */
    boolean rule85Score(Arrangement arrangement) {
        return arrangement.getScore() > 14;
    }

    /** ARRANG_86: amount > 5000. */
    boolean rule86Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_87: ratePercent >= 14.12. */
    boolean rule87RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("14.12")) >= 0;
    }

    /** ARRANG_88: attempts > 16. */
    boolean rule88Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 16;
    }

    /** ARRANG_89: limitAmount >= 25000. */
    boolean rule89LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_90: priority >= 33. */
    boolean rule90Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 33;
    }

    /** ARRANG_91: feeAmount < 250. */
    boolean rule91FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARRANG_92: term < 35. */
    boolean rule92Term(Arrangement arrangement) {
        return arrangement.getTerm() < 35;
    }

    /** ARRANG_93: score < 40. */
    boolean rule93Score(Arrangement arrangement) {
        return arrangement.getScore() < 40;
    }

    /** ARRANG_94: amount < 2500. */
    boolean rule94Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARRANG_95: ratePercent < 1.01. */
    boolean rule95RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("1.01")) < 0;
    }

    /** ARRANG_96: attempts < 30. */
    boolean rule96Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 30;
    }

    /** ARRANG_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
