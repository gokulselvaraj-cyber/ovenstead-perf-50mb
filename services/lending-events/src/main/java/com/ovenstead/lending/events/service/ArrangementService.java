package com.ovenstead.lending.events.service;

import com.ovenstead.lending.events.domain.Arrangement;
import com.ovenstead.lending.events.repository.ArrangementRepository;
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
        if (rule1Attempts(arrangement)) {
            problems.add("ARRANG_01");
        }
        if (rule2FeeAmount(arrangement)) {
            problems.add("ARRANG_02");
        }
        if (rule3RatePercent(arrangement)) {
            problems.add("ARRANG_03");
        }
        if (rule4Priority(arrangement)) {
            problems.add("ARRANG_04");
        }
        if (rule5Score(arrangement)) {
            problems.add("ARRANG_05");
        }
        if (rule6Amount(arrangement)) {
            problems.add("ARRANG_06");
        }
        if (rule7Term(arrangement)) {
            problems.add("ARRANG_07");
        }
        if (rule8LimitAmount(arrangement)) {
            problems.add("ARRANG_08");
        }
        if (rule9Attempts(arrangement)) {
            problems.add("ARRANG_09");
        }
        if (rule10FeeAmount(arrangement)) {
            problems.add("ARRANG_10");
        }
        if (rule11RatePercent(arrangement)) {
            problems.add("ARRANG_11");
        }
        if (rule12Priority(arrangement)) {
            problems.add("ARRANG_12");
        }
        if (rule13Score(arrangement)) {
            problems.add("ARRANG_13");
        }
        if (rule14Amount(arrangement)) {
            problems.add("ARRANG_14");
        }
        if (rule15Term(arrangement)) {
            problems.add("ARRANG_15");
        }
        if (rule16LimitAmount(arrangement)) {
            problems.add("ARRANG_16");
        }
        if (rule17Attempts(arrangement)) {
            problems.add("ARRANG_17");
        }
        if (rule18FeeAmount(arrangement)) {
            problems.add("ARRANG_18");
        }
        if (rule19RatePercent(arrangement)) {
            problems.add("ARRANG_19");
        }
        if (rule20Priority(arrangement)) {
            problems.add("ARRANG_20");
        }
        if (rule21Score(arrangement)) {
            problems.add("ARRANG_21");
        }
        if (rule22Amount(arrangement)) {
            problems.add("ARRANG_22");
        }
        if (rule23Term(arrangement)) {
            problems.add("ARRANG_23");
        }
        if (rule24LimitAmount(arrangement)) {
            problems.add("ARRANG_24");
        }
        if (rule25Attempts(arrangement)) {
            problems.add("ARRANG_25");
        }
        if (rule26FeeAmount(arrangement)) {
            problems.add("ARRANG_26");
        }
        if (rule27RatePercent(arrangement)) {
            problems.add("ARRANG_27");
        }
        if (rule28Priority(arrangement)) {
            problems.add("ARRANG_28");
        }
        if (rule29Score(arrangement)) {
            problems.add("ARRANG_29");
        }
        if (rule30Amount(arrangement)) {
            problems.add("ARRANG_30");
        }
        if (rule31Term(arrangement)) {
            problems.add("ARRANG_31");
        }
        if (rule32LimitAmount(arrangement)) {
            problems.add("ARRANG_32");
        }
        if (rule33Attempts(arrangement)) {
            problems.add("ARRANG_33");
        }
        if (rule34FeeAmount(arrangement)) {
            problems.add("ARRANG_34");
        }
        if (rule35RatePercent(arrangement)) {
            problems.add("ARRANG_35");
        }
        if (rule36Priority(arrangement)) {
            problems.add("ARRANG_36");
        }
        if (rule37Score(arrangement)) {
            problems.add("ARRANG_37");
        }
        if (rule38Amount(arrangement)) {
            problems.add("ARRANG_38");
        }
        if (rule39Term(arrangement)) {
            problems.add("ARRANG_39");
        }
        if (rule40LimitAmount(arrangement)) {
            problems.add("ARRANG_40");
        }
        if (rule41Attempts(arrangement)) {
            problems.add("ARRANG_41");
        }
        if (rule42FeeAmount(arrangement)) {
            problems.add("ARRANG_42");
        }
        if (rule43RatePercent(arrangement)) {
            problems.add("ARRANG_43");
        }
        if (rule44Priority(arrangement)) {
            problems.add("ARRANG_44");
        }
        if (rule45Score(arrangement)) {
            problems.add("ARRANG_45");
        }
        if (rule46Amount(arrangement)) {
            problems.add("ARRANG_46");
        }
        if (rule47Term(arrangement)) {
            problems.add("ARRANG_47");
        }
        if (rule48LimitAmount(arrangement)) {
            problems.add("ARRANG_48");
        }
        if (rule49Attempts(arrangement)) {
            problems.add("ARRANG_49");
        }
        if (rule50FeeAmount(arrangement)) {
            problems.add("ARRANG_50");
        }
        if (rule51RatePercent(arrangement)) {
            problems.add("ARRANG_51");
        }
        if (rule52Priority(arrangement)) {
            problems.add("ARRANG_52");
        }
        if (rule53Score(arrangement)) {
            problems.add("ARRANG_53");
        }
        if (rule54Amount(arrangement)) {
            problems.add("ARRANG_54");
        }
        if (rule55Term(arrangement)) {
            problems.add("ARRANG_55");
        }
        if (rule56LimitAmount(arrangement)) {
            problems.add("ARRANG_56");
        }
        if (rule57Attempts(arrangement)) {
            problems.add("ARRANG_57");
        }
        if (rule58FeeAmount(arrangement)) {
            problems.add("ARRANG_58");
        }
        if (rule59RatePercent(arrangement)) {
            problems.add("ARRANG_59");
        }
        if (rule60Priority(arrangement)) {
            problems.add("ARRANG_60");
        }
        if (rule61Score(arrangement)) {
            problems.add("ARRANG_61");
        }
        if (rule62Amount(arrangement)) {
            problems.add("ARRANG_62");
        }
        if (rule63Term(arrangement)) {
            problems.add("ARRANG_63");
        }
        if (rule64LimitAmount(arrangement)) {
            problems.add("ARRANG_64");
        }
        if (rule65Attempts(arrangement)) {
            problems.add("ARRANG_65");
        }
        if (rule66FeeAmount(arrangement)) {
            problems.add("ARRANG_66");
        }
        if (rule67RatePercent(arrangement)) {
            problems.add("ARRANG_67");
        }
        if (rule68Priority(arrangement)) {
            problems.add("ARRANG_68");
        }
        if (rule69Score(arrangement)) {
            problems.add("ARRANG_69");
        }
        if (rule70Amount(arrangement)) {
            problems.add("ARRANG_70");
        }
        if (rule71Term(arrangement)) {
            problems.add("ARRANG_71");
        }
        if (rule72LimitAmount(arrangement)) {
            problems.add("ARRANG_72");
        }
        if (rule73Attempts(arrangement)) {
            problems.add("ARRANG_73");
        }
        if (rule74FeeAmount(arrangement)) {
            problems.add("ARRANG_74");
        }
        if (rule75RatePercent(arrangement)) {
            problems.add("ARRANG_75");
        }
        if (rule76Priority(arrangement)) {
            problems.add("ARRANG_76");
        }
        if (rule77Score(arrangement)) {
            problems.add("ARRANG_77");
        }
        if (rule78Amount(arrangement)) {
            problems.add("ARRANG_78");
        }
        if (rule79Term(arrangement)) {
            problems.add("ARRANG_79");
        }
        if (rule80LimitAmount(arrangement)) {
            problems.add("ARRANG_80");
        }
        if (rule81Attempts(arrangement)) {
            problems.add("ARRANG_81");
        }
        if (rule82FeeAmount(arrangement)) {
            problems.add("ARRANG_82");
        }
        if (rule83RatePercent(arrangement)) {
            problems.add("ARRANG_83");
        }
        if (rule84Priority(arrangement)) {
            problems.add("ARRANG_84");
        }
        if (rule85Score(arrangement)) {
            problems.add("ARRANG_85");
        }
        if (rule86Amount(arrangement)) {
            problems.add("ARRANG_86");
        }
        if (rule87Term(arrangement)) {
            problems.add("ARRANG_87");
        }
        if (rule88LimitAmount(arrangement)) {
            problems.add("ARRANG_88");
        }
        if (rule89Attempts(arrangement)) {
            problems.add("ARRANG_89");
        }
        if (rule90FeeAmount(arrangement)) {
            problems.add("ARRANG_90");
        }
        if (rule91RatePercent(arrangement)) {
            problems.add("ARRANG_91");
        }
        if (rule92Priority(arrangement)) {
            problems.add("ARRANG_92");
        }
        if (rule93Score(arrangement)) {
            problems.add("ARRANG_93");
        }
        if (rule94Amount(arrangement)) {
            problems.add("ARRANG_94");
        }
        if (rule95Term(arrangement)) {
            problems.add("ARRANG_95");
        }
        if (rule96LimitAmount(arrangement)) {
            problems.add("ARRANG_96");
        }
        if (rule97Attempts(arrangement)) {
            problems.add("ARRANG_97");
        }
        return problems;
    }

    /** ARRANG_01: attempts >= 5. */
    boolean rule1Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 5;
    }

    /** ARRANG_02: feeAmount > 1000. */
    boolean rule2FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_03: ratePercent < 22.04. */
    boolean rule3RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("22.04")) < 0;
    }

    /** ARRANG_04: priority >= 36. */
    boolean rule4Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 36;
    }

    /** ARRANG_05: score < 35. */
    boolean rule5Score(Arrangement arrangement) {
        return arrangement.getScore() < 35;
    }

    /** ARRANG_06: amount > 25000. */
    boolean rule6Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_07: term < 16. */
    boolean rule7Term(Arrangement arrangement) {
        return arrangement.getTerm() < 16;
    }

    /** ARRANG_08: limitAmount > 2500. */
    boolean rule8LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ARRANG_09: attempts >= 18. */
    boolean rule9Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 18;
    }

    /** ARRANG_10: feeAmount >= 250. */
    boolean rule10FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_11: ratePercent > 29.27. */
    boolean rule11RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("29.27")) > 0;
    }

    /** ARRANG_12: priority < 25. */
    boolean rule12Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 25;
    }

    /** ARRANG_13: score < 15. */
    boolean rule13Score(Arrangement arrangement) {
        return arrangement.getScore() < 15;
    }

    /** ARRANG_14: amount >= 500. */
    boolean rule14Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_15: term >= 6. */
    boolean rule15Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 6;
    }

    /** ARRANG_16: limitAmount > 10000. */
    boolean rule16LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ARRANG_17: attempts > 19. */
    boolean rule17Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 19;
    }

    /** ARRANG_18: feeAmount < 10000. */
    boolean rule18FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_19: ratePercent > 8.68. */
    boolean rule19RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("8.68")) > 0;
    }

    /** ARRANG_20: priority < 20. */
    boolean rule20Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 20;
    }

    /** ARRANG_21: score < 2. */
    boolean rule21Score(Arrangement arrangement) {
        return arrangement.getScore() < 2;
    }

    /** ARRANG_22: amount < 10000. */
    boolean rule22Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_23: term >= 36. */
    boolean rule23Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 36;
    }

    /** ARRANG_24: limitAmount > 1000. */
    boolean rule24LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_25: attempts < 14. */
    boolean rule25Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 14;
    }

    /** ARRANG_26: feeAmount >= 1000. */
    boolean rule26FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_27: ratePercent >= 13.06. */
    boolean rule27RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("13.06")) >= 0;
    }

    /** ARRANG_28: priority >= 25. */
    boolean rule28Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 25;
    }

    /** ARRANG_29: score < 17. */
    boolean rule29Score(Arrangement arrangement) {
        return arrangement.getScore() < 17;
    }

    /** ARRANG_30: amount < 2500. */
    boolean rule30Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ARRANG_31: term >= 10. */
    boolean rule31Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 10;
    }

    /** ARRANG_32: limitAmount < 25000. */
    boolean rule32LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_33: attempts < 29. */
    boolean rule33Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 29;
    }

    /** ARRANG_34: feeAmount < 250. */
    boolean rule34FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ARRANG_35: ratePercent > 11.14. */
    boolean rule35RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("11.14")) > 0;
    }

    /** ARRANG_36: priority > 15. */
    boolean rule36Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 15;
    }

    /** ARRANG_37: score > 10. */
    boolean rule37Score(Arrangement arrangement) {
        return arrangement.getScore() > 10;
    }

    /** ARRANG_38: amount > 25000. */
    boolean rule38Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ARRANG_39: term > 9. */
    boolean rule39Term(Arrangement arrangement) {
        return arrangement.getTerm() > 9;
    }

    /** ARRANG_40: limitAmount > 500. */
    boolean rule40LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ARRANG_41: attempts >= 26. */
    boolean rule41Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 26;
    }

    /** ARRANG_42: feeAmount >= 1000. */
    boolean rule42FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_43: ratePercent > 17.34. */
    boolean rule43RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("17.34")) > 0;
    }

    /** ARRANG_44: priority > 38. */
    boolean rule44Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 38;
    }

    /** ARRANG_45: score > 15. */
    boolean rule45Score(Arrangement arrangement) {
        return arrangement.getScore() > 15;
    }

    /** ARRANG_46: amount > 1000. */
    boolean rule46Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_47: term >= 9. */
    boolean rule47Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 9;
    }

    /** ARRANG_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARRANG_49: attempts >= 34. */
    boolean rule49Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() >= 34;
    }

    /** ARRANG_50: feeAmount >= 5000. */
    boolean rule50FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ARRANG_51: ratePercent < 25.31. */
    boolean rule51RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("25.31")) < 0;
    }

    /** ARRANG_52: priority >= 20. */
    boolean rule52Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 20;
    }

    /** ARRANG_53: score >= 37. */
    boolean rule53Score(Arrangement arrangement) {
        return arrangement.getScore() >= 37;
    }

    /** ARRANG_54: amount > 5000. */
    boolean rule54Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_55: term >= 34. */
    boolean rule55Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 34;
    }

    /** ARRANG_56: limitAmount >= 25000. */
    boolean rule56LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ARRANG_57: attempts < 7. */
    boolean rule57Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 7;
    }

    /** ARRANG_58: feeAmount >= 1000. */
    boolean rule58FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_59: ratePercent > 1.2. */
    boolean rule59RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("1.2")) > 0;
    }

    /** ARRANG_60: priority > 36. */
    boolean rule60Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 36;
    }

    /** ARRANG_61: score >= 33. */
    boolean rule61Score(Arrangement arrangement) {
        return arrangement.getScore() >= 33;
    }

    /** ARRANG_62: amount < 25000. */
    boolean rule62Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_63: term < 27. */
    boolean rule63Term(Arrangement arrangement) {
        return arrangement.getTerm() < 27;
    }

    /** ARRANG_64: limitAmount >= 250. */
    boolean rule64LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ARRANG_65: attempts < 21. */
    boolean rule65Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 21;
    }

    /** ARRANG_66: feeAmount >= 1000. */
    boolean rule66FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_67: ratePercent < 14.12. */
    boolean rule67RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("14.12")) < 0;
    }

    /** ARRANG_68: priority >= 33. */
    boolean rule68Priority(Arrangement arrangement) {
        return arrangement.getPriority() >= 33;
    }

    /** ARRANG_69: score > 14. */
    boolean rule69Score(Arrangement arrangement) {
        return arrangement.getScore() > 14;
    }

    /** ARRANG_70: amount < 5000. */
    boolean rule70Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_71: term >= 15. */
    boolean rule71Term(Arrangement arrangement) {
        return arrangement.getTerm() >= 15;
    }

    /** ARRANG_72: limitAmount >= 500. */
    boolean rule72LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_73: attempts < 19. */
    boolean rule73Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 19;
    }

    /** ARRANG_74: feeAmount > 1000. */
    boolean rule74FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_75: ratePercent > 8.46. */
    boolean rule75RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("8.46")) > 0;
    }

    /** ARRANG_76: priority > 20. */
    boolean rule76Priority(Arrangement arrangement) {
        return arrangement.getPriority() > 20;
    }

    /** ARRANG_77: score < 11. */
    boolean rule77Score(Arrangement arrangement) {
        return arrangement.getScore() < 11;
    }

    /** ARRANG_78: amount < 10000. */
    boolean rule78Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ARRANG_79: term > 19. */
    boolean rule79Term(Arrangement arrangement) {
        return arrangement.getTerm() > 19;
    }

    /** ARRANG_80: limitAmount >= 500. */
    boolean rule80LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ARRANG_81: attempts > 5. */
    boolean rule81Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 5;
    }

    /** ARRANG_82: feeAmount < 5000. */
    boolean rule82FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ARRANG_83: ratePercent >= 17.62. */
    boolean rule83RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("17.62")) >= 0;
    }

    /** ARRANG_84: priority < 18. */
    boolean rule84Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 18;
    }

    /** ARRANG_85: score < 5. */
    boolean rule85Score(Arrangement arrangement) {
        return arrangement.getScore() < 5;
    }

    /** ARRANG_86: amount >= 1000. */
    boolean rule86Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ARRANG_87: term < 38. */
    boolean rule87Term(Arrangement arrangement) {
        return arrangement.getTerm() < 38;
    }

    /** ARRANG_88: limitAmount > 1000. */
    boolean rule88LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ARRANG_89: attempts < 29. */
    boolean rule89Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() < 29;
    }

    /** ARRANG_90: feeAmount > 5000. */
    boolean rule90FeeAmount(Arrangement arrangement) {
        return arrangement.getFeeAmount() != null && arrangement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ARRANG_91: ratePercent > 22.94. */
    boolean rule91RatePercent(Arrangement arrangement) {
        return arrangement.getRatePercent() != null && arrangement.getRatePercent().compareTo(new BigDecimal("22.94")) > 0;
    }

    /** ARRANG_92: priority < 18. */
    boolean rule92Priority(Arrangement arrangement) {
        return arrangement.getPriority() < 18;
    }

    /** ARRANG_93: score < 11. */
    boolean rule93Score(Arrangement arrangement) {
        return arrangement.getScore() < 11;
    }

    /** ARRANG_94: amount >= 2500. */
    boolean rule94Amount(Arrangement arrangement) {
        return arrangement.getAmount() != null && arrangement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ARRANG_95: term < 17. */
    boolean rule95Term(Arrangement arrangement) {
        return arrangement.getTerm() < 17;
    }

    /** ARRANG_96: limitAmount < 25000. */
    boolean rule96LimitAmount(Arrangement arrangement) {
        return arrangement.getLimitAmount() != null && arrangement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ARRANG_97: attempts > 6. */
    boolean rule97Attempts(Arrangement arrangement) {
        return arrangement.getAttempts() > 6;
    }
}
