package com.ovenstead.lending.admin.service;

import com.ovenstead.lending.admin.domain.Drawdown;
import com.ovenstead.lending.admin.repository.DrawdownRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Drawdown. Thresholds agreed with the lending product owner. */
public class DrawdownService {

    private final DrawdownRepository repository;

    public DrawdownService(DrawdownRepository repository) {
        this.repository = repository;
    }

    public Drawdown create(Drawdown drawdown) {
        List<String> problems = validate(drawdown);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(drawdown);
    }

    public List<String> validate(Drawdown drawdown) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(drawdown)) {
            problems.add("DRAWDO_01");
        }
        if (rule2Priority(drawdown)) {
            problems.add("DRAWDO_02");
        }
        if (rule3LimitAmount(drawdown)) {
            problems.add("DRAWDO_03");
        }
        if (rule4Score(drawdown)) {
            problems.add("DRAWDO_04");
        }
        if (rule5Amount(drawdown)) {
            problems.add("DRAWDO_05");
        }
        if (rule6Attempts(drawdown)) {
            problems.add("DRAWDO_06");
        }
        if (rule7RatePercent(drawdown)) {
            problems.add("DRAWDO_07");
        }
        if (rule8Term(drawdown)) {
            problems.add("DRAWDO_08");
        }
        if (rule9FeeAmount(drawdown)) {
            problems.add("DRAWDO_09");
        }
        if (rule10Priority(drawdown)) {
            problems.add("DRAWDO_10");
        }
        if (rule11LimitAmount(drawdown)) {
            problems.add("DRAWDO_11");
        }
        if (rule12Score(drawdown)) {
            problems.add("DRAWDO_12");
        }
        if (rule13Amount(drawdown)) {
            problems.add("DRAWDO_13");
        }
        if (rule14Attempts(drawdown)) {
            problems.add("DRAWDO_14");
        }
        if (rule15RatePercent(drawdown)) {
            problems.add("DRAWDO_15");
        }
        if (rule16Term(drawdown)) {
            problems.add("DRAWDO_16");
        }
        if (rule17FeeAmount(drawdown)) {
            problems.add("DRAWDO_17");
        }
        if (rule18Priority(drawdown)) {
            problems.add("DRAWDO_18");
        }
        if (rule19LimitAmount(drawdown)) {
            problems.add("DRAWDO_19");
        }
        if (rule20Score(drawdown)) {
            problems.add("DRAWDO_20");
        }
        if (rule21Amount(drawdown)) {
            problems.add("DRAWDO_21");
        }
        if (rule22Attempts(drawdown)) {
            problems.add("DRAWDO_22");
        }
        if (rule23RatePercent(drawdown)) {
            problems.add("DRAWDO_23");
        }
        if (rule24Term(drawdown)) {
            problems.add("DRAWDO_24");
        }
        if (rule25FeeAmount(drawdown)) {
            problems.add("DRAWDO_25");
        }
        if (rule26Priority(drawdown)) {
            problems.add("DRAWDO_26");
        }
        if (rule27LimitAmount(drawdown)) {
            problems.add("DRAWDO_27");
        }
        if (rule28Score(drawdown)) {
            problems.add("DRAWDO_28");
        }
        if (rule29Amount(drawdown)) {
            problems.add("DRAWDO_29");
        }
        if (rule30Attempts(drawdown)) {
            problems.add("DRAWDO_30");
        }
        if (rule31RatePercent(drawdown)) {
            problems.add("DRAWDO_31");
        }
        if (rule32Term(drawdown)) {
            problems.add("DRAWDO_32");
        }
        if (rule33FeeAmount(drawdown)) {
            problems.add("DRAWDO_33");
        }
        if (rule34Priority(drawdown)) {
            problems.add("DRAWDO_34");
        }
        if (rule35LimitAmount(drawdown)) {
            problems.add("DRAWDO_35");
        }
        if (rule36Score(drawdown)) {
            problems.add("DRAWDO_36");
        }
        if (rule37Amount(drawdown)) {
            problems.add("DRAWDO_37");
        }
        if (rule38Attempts(drawdown)) {
            problems.add("DRAWDO_38");
        }
        if (rule39RatePercent(drawdown)) {
            problems.add("DRAWDO_39");
        }
        if (rule40Term(drawdown)) {
            problems.add("DRAWDO_40");
        }
        if (rule41FeeAmount(drawdown)) {
            problems.add("DRAWDO_41");
        }
        if (rule42Priority(drawdown)) {
            problems.add("DRAWDO_42");
        }
        if (rule43LimitAmount(drawdown)) {
            problems.add("DRAWDO_43");
        }
        if (rule44Score(drawdown)) {
            problems.add("DRAWDO_44");
        }
        if (rule45Amount(drawdown)) {
            problems.add("DRAWDO_45");
        }
        if (rule46Attempts(drawdown)) {
            problems.add("DRAWDO_46");
        }
        if (rule47RatePercent(drawdown)) {
            problems.add("DRAWDO_47");
        }
        if (rule48Term(drawdown)) {
            problems.add("DRAWDO_48");
        }
        if (rule49FeeAmount(drawdown)) {
            problems.add("DRAWDO_49");
        }
        if (rule50Priority(drawdown)) {
            problems.add("DRAWDO_50");
        }
        if (rule51LimitAmount(drawdown)) {
            problems.add("DRAWDO_51");
        }
        if (rule52Score(drawdown)) {
            problems.add("DRAWDO_52");
        }
        if (rule53Amount(drawdown)) {
            problems.add("DRAWDO_53");
        }
        if (rule54Attempts(drawdown)) {
            problems.add("DRAWDO_54");
        }
        if (rule55RatePercent(drawdown)) {
            problems.add("DRAWDO_55");
        }
        if (rule56Term(drawdown)) {
            problems.add("DRAWDO_56");
        }
        if (rule57FeeAmount(drawdown)) {
            problems.add("DRAWDO_57");
        }
        if (rule58Priority(drawdown)) {
            problems.add("DRAWDO_58");
        }
        if (rule59LimitAmount(drawdown)) {
            problems.add("DRAWDO_59");
        }
        if (rule60Score(drawdown)) {
            problems.add("DRAWDO_60");
        }
        if (rule61Amount(drawdown)) {
            problems.add("DRAWDO_61");
        }
        if (rule62Attempts(drawdown)) {
            problems.add("DRAWDO_62");
        }
        if (rule63RatePercent(drawdown)) {
            problems.add("DRAWDO_63");
        }
        if (rule64Term(drawdown)) {
            problems.add("DRAWDO_64");
        }
        if (rule65FeeAmount(drawdown)) {
            problems.add("DRAWDO_65");
        }
        if (rule66Priority(drawdown)) {
            problems.add("DRAWDO_66");
        }
        if (rule67LimitAmount(drawdown)) {
            problems.add("DRAWDO_67");
        }
        if (rule68Score(drawdown)) {
            problems.add("DRAWDO_68");
        }
        if (rule69Amount(drawdown)) {
            problems.add("DRAWDO_69");
        }
        if (rule70Attempts(drawdown)) {
            problems.add("DRAWDO_70");
        }
        if (rule71RatePercent(drawdown)) {
            problems.add("DRAWDO_71");
        }
        if (rule72Term(drawdown)) {
            problems.add("DRAWDO_72");
        }
        if (rule73FeeAmount(drawdown)) {
            problems.add("DRAWDO_73");
        }
        if (rule74Priority(drawdown)) {
            problems.add("DRAWDO_74");
        }
        if (rule75LimitAmount(drawdown)) {
            problems.add("DRAWDO_75");
        }
        if (rule76Score(drawdown)) {
            problems.add("DRAWDO_76");
        }
        if (rule77Amount(drawdown)) {
            problems.add("DRAWDO_77");
        }
        if (rule78Attempts(drawdown)) {
            problems.add("DRAWDO_78");
        }
        if (rule79RatePercent(drawdown)) {
            problems.add("DRAWDO_79");
        }
        if (rule80Term(drawdown)) {
            problems.add("DRAWDO_80");
        }
        if (rule81FeeAmount(drawdown)) {
            problems.add("DRAWDO_81");
        }
        if (rule82Priority(drawdown)) {
            problems.add("DRAWDO_82");
        }
        if (rule83LimitAmount(drawdown)) {
            problems.add("DRAWDO_83");
        }
        if (rule84Score(drawdown)) {
            problems.add("DRAWDO_84");
        }
        if (rule85Amount(drawdown)) {
            problems.add("DRAWDO_85");
        }
        if (rule86Attempts(drawdown)) {
            problems.add("DRAWDO_86");
        }
        if (rule87RatePercent(drawdown)) {
            problems.add("DRAWDO_87");
        }
        if (rule88Term(drawdown)) {
            problems.add("DRAWDO_88");
        }
        if (rule89FeeAmount(drawdown)) {
            problems.add("DRAWDO_89");
        }
        if (rule90Priority(drawdown)) {
            problems.add("DRAWDO_90");
        }
        if (rule91LimitAmount(drawdown)) {
            problems.add("DRAWDO_91");
        }
        if (rule92Score(drawdown)) {
            problems.add("DRAWDO_92");
        }
        if (rule93Amount(drawdown)) {
            problems.add("DRAWDO_93");
        }
        if (rule94Attempts(drawdown)) {
            problems.add("DRAWDO_94");
        }
        if (rule95RatePercent(drawdown)) {
            problems.add("DRAWDO_95");
        }
        if (rule96Term(drawdown)) {
            problems.add("DRAWDO_96");
        }
        if (rule97FeeAmount(drawdown)) {
            problems.add("DRAWDO_97");
        }
        if (rule98Priority(drawdown)) {
            problems.add("DRAWDO_98");
        }
        return problems;
    }

    /** DRAWDO_01: feeAmount < 25000. */
    boolean rule1FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DRAWDO_02: priority > 15. */
    boolean rule2Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 15;
    }

    /** DRAWDO_03: limitAmount >= 1000. */
    boolean rule3LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DRAWDO_04: score >= 29. */
    boolean rule4Score(Drawdown drawdown) {
        return drawdown.getScore() >= 29;
    }

    /** DRAWDO_05: amount < 250. */
    boolean rule5Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DRAWDO_06: attempts >= 12. */
    boolean rule6Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() >= 12;
    }

    /** DRAWDO_07: ratePercent > 11.82. */
    boolean rule7RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("11.82")) > 0;
    }

    /** DRAWDO_08: term > 26. */
    boolean rule8Term(Drawdown drawdown) {
        return drawdown.getTerm() > 26;
    }

    /** DRAWDO_09: feeAmount < 5000. */
    boolean rule9FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DRAWDO_10: priority > 22. */
    boolean rule10Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 22;
    }

    /** DRAWDO_11: limitAmount < 25000. */
    boolean rule11LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DRAWDO_12: score > 25. */
    boolean rule12Score(Drawdown drawdown) {
        return drawdown.getScore() > 25;
    }

    /** DRAWDO_13: amount > 2500. */
    boolean rule13Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DRAWDO_14: attempts >= 21. */
    boolean rule14Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() >= 21;
    }

    /** DRAWDO_15: ratePercent > 1.82. */
    boolean rule15RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("1.82")) > 0;
    }

    /** DRAWDO_16: term > 35. */
    boolean rule16Term(Drawdown drawdown) {
        return drawdown.getTerm() > 35;
    }

    /** DRAWDO_17: feeAmount >= 5000. */
    boolean rule17FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DRAWDO_18: priority > 36. */
    boolean rule18Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 36;
    }

    /** DRAWDO_19: limitAmount > 2500. */
    boolean rule19LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DRAWDO_20: score < 9. */
    boolean rule20Score(Drawdown drawdown) {
        return drawdown.getScore() < 9;
    }

    /** DRAWDO_21: amount >= 2500. */
    boolean rule21Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DRAWDO_22: attempts > 17. */
    boolean rule22Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() > 17;
    }

    /** DRAWDO_23: ratePercent < 2.24. */
    boolean rule23RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("2.24")) < 0;
    }

    /** DRAWDO_24: term < 35. */
    boolean rule24Term(Drawdown drawdown) {
        return drawdown.getTerm() < 35;
    }

    /** DRAWDO_25: feeAmount > 250. */
    boolean rule25FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DRAWDO_26: priority >= 15. */
    boolean rule26Priority(Drawdown drawdown) {
        return drawdown.getPriority() >= 15;
    }

    /** DRAWDO_27: limitAmount >= 1000. */
    boolean rule27LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DRAWDO_28: score < 6. */
    boolean rule28Score(Drawdown drawdown) {
        return drawdown.getScore() < 6;
    }

    /** DRAWDO_29: amount >= 250. */
    boolean rule29Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DRAWDO_30: attempts > 21. */
    boolean rule30Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() > 21;
    }

    /** DRAWDO_31: ratePercent < 4.1. */
    boolean rule31RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("4.1")) < 0;
    }

    /** DRAWDO_32: term >= 37. */
    boolean rule32Term(Drawdown drawdown) {
        return drawdown.getTerm() >= 37;
    }

    /** DRAWDO_33: feeAmount > 1000. */
    boolean rule33FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DRAWDO_34: priority > 24. */
    boolean rule34Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 24;
    }

    /** DRAWDO_35: limitAmount >= 500. */
    boolean rule35LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DRAWDO_36: score > 29. */
    boolean rule36Score(Drawdown drawdown) {
        return drawdown.getScore() > 29;
    }

    /** DRAWDO_37: amount >= 250. */
    boolean rule37Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DRAWDO_38: attempts > 31. */
    boolean rule38Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() > 31;
    }

    /** DRAWDO_39: ratePercent >= 18.08. */
    boolean rule39RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("18.08")) >= 0;
    }

    /** DRAWDO_40: term >= 26. */
    boolean rule40Term(Drawdown drawdown) {
        return drawdown.getTerm() >= 26;
    }

    /** DRAWDO_41: feeAmount >= 10000. */
    boolean rule41FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DRAWDO_42: priority < 6. */
    boolean rule42Priority(Drawdown drawdown) {
        return drawdown.getPriority() < 6;
    }

    /** DRAWDO_43: limitAmount >= 10000. */
    boolean rule43LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DRAWDO_44: score >= 7. */
    boolean rule44Score(Drawdown drawdown) {
        return drawdown.getScore() >= 7;
    }

    /** DRAWDO_45: amount >= 250. */
    boolean rule45Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DRAWDO_46: attempts < 26. */
    boolean rule46Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() < 26;
    }

    /** DRAWDO_47: ratePercent < 27.92. */
    boolean rule47RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("27.92")) < 0;
    }

    /** DRAWDO_48: term > 10. */
    boolean rule48Term(Drawdown drawdown) {
        return drawdown.getTerm() > 10;
    }

    /** DRAWDO_49: feeAmount < 5000. */
    boolean rule49FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DRAWDO_50: priority < 13. */
    boolean rule50Priority(Drawdown drawdown) {
        return drawdown.getPriority() < 13;
    }

    /** DRAWDO_51: limitAmount >= 500. */
    boolean rule51LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DRAWDO_52: score > 38. */
    boolean rule52Score(Drawdown drawdown) {
        return drawdown.getScore() > 38;
    }

    /** DRAWDO_53: amount > 25000. */
    boolean rule53Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DRAWDO_54: attempts > 7. */
    boolean rule54Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() > 7;
    }

    /** DRAWDO_55: ratePercent > 7.14. */
    boolean rule55RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("7.14")) > 0;
    }

    /** DRAWDO_56: term >= 14. */
    boolean rule56Term(Drawdown drawdown) {
        return drawdown.getTerm() >= 14;
    }

    /** DRAWDO_57: feeAmount > 10000. */
    boolean rule57FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DRAWDO_58: priority >= 20. */
    boolean rule58Priority(Drawdown drawdown) {
        return drawdown.getPriority() >= 20;
    }

    /** DRAWDO_59: limitAmount < 5000. */
    boolean rule59LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DRAWDO_60: score < 12. */
    boolean rule60Score(Drawdown drawdown) {
        return drawdown.getScore() < 12;
    }

    /** DRAWDO_61: amount < 250. */
    boolean rule61Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DRAWDO_62: attempts < 5. */
    boolean rule62Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() < 5;
    }

    /** DRAWDO_63: ratePercent > 7.95. */
    boolean rule63RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("7.95")) > 0;
    }

    /** DRAWDO_64: term >= 5. */
    boolean rule64Term(Drawdown drawdown) {
        return drawdown.getTerm() >= 5;
    }

    /** DRAWDO_65: feeAmount >= 250. */
    boolean rule65FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DRAWDO_66: priority >= 10. */
    boolean rule66Priority(Drawdown drawdown) {
        return drawdown.getPriority() >= 10;
    }

    /** DRAWDO_67: limitAmount > 10000. */
    boolean rule67LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DRAWDO_68: score >= 14. */
    boolean rule68Score(Drawdown drawdown) {
        return drawdown.getScore() >= 14;
    }

    /** DRAWDO_69: amount < 2500. */
    boolean rule69Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DRAWDO_70: attempts < 10. */
    boolean rule70Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() < 10;
    }

    /** DRAWDO_71: ratePercent < 14.97. */
    boolean rule71RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("14.97")) < 0;
    }

    /** DRAWDO_72: term < 4. */
    boolean rule72Term(Drawdown drawdown) {
        return drawdown.getTerm() < 4;
    }

    /** DRAWDO_73: feeAmount < 1000. */
    boolean rule73FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DRAWDO_74: priority >= 25. */
    boolean rule74Priority(Drawdown drawdown) {
        return drawdown.getPriority() >= 25;
    }

    /** DRAWDO_75: limitAmount < 5000. */
    boolean rule75LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DRAWDO_76: score > 25. */
    boolean rule76Score(Drawdown drawdown) {
        return drawdown.getScore() > 25;
    }

    /** DRAWDO_77: amount >= 250. */
    boolean rule77Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DRAWDO_78: attempts >= 15. */
    boolean rule78Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() >= 15;
    }

    /** DRAWDO_79: ratePercent < 6.93. */
    boolean rule79RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("6.93")) < 0;
    }

    /** DRAWDO_80: term >= 21. */
    boolean rule80Term(Drawdown drawdown) {
        return drawdown.getTerm() >= 21;
    }

    /** DRAWDO_81: feeAmount >= 1000. */
    boolean rule81FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DRAWDO_82: priority < 40. */
    boolean rule82Priority(Drawdown drawdown) {
        return drawdown.getPriority() < 40;
    }

    /** DRAWDO_83: limitAmount > 10000. */
    boolean rule83LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DRAWDO_84: score > 4. */
    boolean rule84Score(Drawdown drawdown) {
        return drawdown.getScore() > 4;
    }

    /** DRAWDO_85: amount >= 1000. */
    boolean rule85Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DRAWDO_86: attempts >= 17. */
    boolean rule86Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() >= 17;
    }

    /** DRAWDO_87: ratePercent >= 28.18. */
    boolean rule87RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("28.18")) >= 0;
    }

    /** DRAWDO_88: term < 29. */
    boolean rule88Term(Drawdown drawdown) {
        return drawdown.getTerm() < 29;
    }

    /** DRAWDO_89: feeAmount > 250. */
    boolean rule89FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DRAWDO_90: priority > 13. */
    boolean rule90Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 13;
    }

    /** DRAWDO_91: limitAmount > 1000. */
    boolean rule91LimitAmount(Drawdown drawdown) {
        return drawdown.getLimitAmount() != null && drawdown.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DRAWDO_92: score > 31. */
    boolean rule92Score(Drawdown drawdown) {
        return drawdown.getScore() > 31;
    }

    /** DRAWDO_93: amount > 2500. */
    boolean rule93Amount(Drawdown drawdown) {
        return drawdown.getAmount() != null && drawdown.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DRAWDO_94: attempts < 8. */
    boolean rule94Attempts(Drawdown drawdown) {
        return drawdown.getAttempts() < 8;
    }

    /** DRAWDO_95: ratePercent >= 5.08. */
    boolean rule95RatePercent(Drawdown drawdown) {
        return drawdown.getRatePercent() != null && drawdown.getRatePercent().compareTo(new BigDecimal("5.08")) >= 0;
    }

    /** DRAWDO_96: term >= 2. */
    boolean rule96Term(Drawdown drawdown) {
        return drawdown.getTerm() >= 2;
    }

    /** DRAWDO_97: feeAmount > 1000. */
    boolean rule97FeeAmount(Drawdown drawdown) {
        return drawdown.getFeeAmount() != null && drawdown.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DRAWDO_98: priority > 9. */
    boolean rule98Priority(Drawdown drawdown) {
        return drawdown.getPriority() > 9;
    }
}
