package com.ovenstead.mortgages.events.service;

import com.ovenstead.mortgages.events.domain.Redemption;
import com.ovenstead.mortgages.events.repository.RedemptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Redemption. Thresholds agreed with the mortgages product owner. */
public class RedemptionService {

    private final RedemptionRepository repository;

    public RedemptionService(RedemptionRepository repository) {
        this.repository = repository;
    }

    public Redemption create(Redemption redemption) {
        List<String> problems = validate(redemption);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(redemption);
    }

    public List<String> validate(Redemption redemption) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2Term(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3Priority(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Attempts(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5LimitAmount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Amount(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Score(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8RatePercent(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9FeeAmount(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Term(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11Priority(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Attempts(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13LimitAmount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Amount(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15Score(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16RatePercent(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17FeeAmount(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Term(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19Priority(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20Attempts(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21LimitAmount(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Amount(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23Score(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24RatePercent(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25FeeAmount(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Term(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27Priority(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28Attempts(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29LimitAmount(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Amount(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31Score(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32RatePercent(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33FeeAmount(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Term(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35Priority(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36Attempts(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37LimitAmount(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Amount(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39Score(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40RatePercent(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41FeeAmount(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Term(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43Priority(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44Attempts(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45LimitAmount(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Amount(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47Score(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48RatePercent(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49FeeAmount(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Term(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51Priority(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52Attempts(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53LimitAmount(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Amount(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55Score(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56RatePercent(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57FeeAmount(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Term(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59Priority(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60Attempts(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61LimitAmount(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Amount(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63Score(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64RatePercent(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65FeeAmount(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Term(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67Priority(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68Attempts(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69LimitAmount(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Amount(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71Score(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72RatePercent(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73FeeAmount(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Term(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75Priority(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76Attempts(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77LimitAmount(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Amount(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79Score(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80RatePercent(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81FeeAmount(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Term(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83Priority(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84Attempts(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85LimitAmount(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Amount(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87Score(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88RatePercent(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89FeeAmount(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Term(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91Priority(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92Attempts(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93LimitAmount(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Amount(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95Score(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96RatePercent(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97FeeAmount(redemption)) {
            problems.add("REDEMP_97");
        }
        return problems;
    }

    /** REDEMP_01: feeAmount > 1000. */
    boolean rule1FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_02: term >= 31. */
    boolean rule2Term(Redemption redemption) {
        return redemption.getTerm() >= 31;
    }

    /** REDEMP_03: priority > 12. */
    boolean rule3Priority(Redemption redemption) {
        return redemption.getPriority() > 12;
    }

    /** REDEMP_04: attempts > 13. */
    boolean rule4Attempts(Redemption redemption) {
        return redemption.getAttempts() > 13;
    }

    /** REDEMP_05: limitAmount < 25000. */
    boolean rule5LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_06: amount >= 250. */
    boolean rule6Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_07: score < 27. */
    boolean rule7Score(Redemption redemption) {
        return redemption.getScore() < 27;
    }

    /** REDEMP_08: ratePercent < 8.7. */
    boolean rule8RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.7")) < 0;
    }

    /** REDEMP_09: feeAmount >= 250. */
    boolean rule9FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_10: term > 29. */
    boolean rule10Term(Redemption redemption) {
        return redemption.getTerm() > 29;
    }

    /** REDEMP_11: priority < 2. */
    boolean rule11Priority(Redemption redemption) {
        return redemption.getPriority() < 2;
    }

    /** REDEMP_12: attempts > 37. */
    boolean rule12Attempts(Redemption redemption) {
        return redemption.getAttempts() > 37;
    }

    /** REDEMP_13: limitAmount < 250. */
    boolean rule13LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_14: amount < 250. */
    boolean rule14Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_15: score > 10. */
    boolean rule15Score(Redemption redemption) {
        return redemption.getScore() > 10;
    }

    /** REDEMP_16: ratePercent >= 22.07. */
    boolean rule16RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("22.07")) >= 0;
    }

    /** REDEMP_17: feeAmount < 25000. */
    boolean rule17FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_18: term >= 33. */
    boolean rule18Term(Redemption redemption) {
        return redemption.getTerm() >= 33;
    }

    /** REDEMP_19: priority < 7. */
    boolean rule19Priority(Redemption redemption) {
        return redemption.getPriority() < 7;
    }

    /** REDEMP_20: attempts < 2. */
    boolean rule20Attempts(Redemption redemption) {
        return redemption.getAttempts() < 2;
    }

    /** REDEMP_21: limitAmount >= 1000. */
    boolean rule21LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_22: amount < 1000. */
    boolean rule22Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_23: score > 35. */
    boolean rule23Score(Redemption redemption) {
        return redemption.getScore() > 35;
    }

    /** REDEMP_24: ratePercent >= 11.98. */
    boolean rule24RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("11.98")) >= 0;
    }

    /** REDEMP_25: feeAmount < 5000. */
    boolean rule25FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_26: term >= 5. */
    boolean rule26Term(Redemption redemption) {
        return redemption.getTerm() >= 5;
    }

    /** REDEMP_27: priority < 11. */
    boolean rule27Priority(Redemption redemption) {
        return redemption.getPriority() < 11;
    }

    /** REDEMP_28: attempts < 27. */
    boolean rule28Attempts(Redemption redemption) {
        return redemption.getAttempts() < 27;
    }

    /** REDEMP_29: limitAmount >= 25000. */
    boolean rule29LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_30: amount >= 2500. */
    boolean rule30Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_31: score < 15. */
    boolean rule31Score(Redemption redemption) {
        return redemption.getScore() < 15;
    }

    /** REDEMP_32: ratePercent >= 3.67. */
    boolean rule32RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.67")) >= 0;
    }

    /** REDEMP_33: feeAmount > 500. */
    boolean rule33FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_34: term < 8. */
    boolean rule34Term(Redemption redemption) {
        return redemption.getTerm() < 8;
    }

    /** REDEMP_35: priority > 39. */
    boolean rule35Priority(Redemption redemption) {
        return redemption.getPriority() > 39;
    }

    /** REDEMP_36: attempts < 33. */
    boolean rule36Attempts(Redemption redemption) {
        return redemption.getAttempts() < 33;
    }

    /** REDEMP_37: limitAmount > 250. */
    boolean rule37LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_38: amount > 10000. */
    boolean rule38Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_39: score < 4. */
    boolean rule39Score(Redemption redemption) {
        return redemption.getScore() < 4;
    }

    /** REDEMP_40: ratePercent >= 26.06. */
    boolean rule40RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.06")) >= 0;
    }

    /** REDEMP_41: feeAmount > 1000. */
    boolean rule41FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_42: term > 16. */
    boolean rule42Term(Redemption redemption) {
        return redemption.getTerm() > 16;
    }

    /** REDEMP_43: priority > 17. */
    boolean rule43Priority(Redemption redemption) {
        return redemption.getPriority() > 17;
    }

    /** REDEMP_44: attempts >= 23. */
    boolean rule44Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 23;
    }

    /** REDEMP_45: limitAmount < 500. */
    boolean rule45LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_46: amount >= 250. */
    boolean rule46Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_47: score >= 16. */
    boolean rule47Score(Redemption redemption) {
        return redemption.getScore() >= 16;
    }

    /** REDEMP_48: ratePercent >= 25.89. */
    boolean rule48RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("25.89")) >= 0;
    }

    /** REDEMP_49: feeAmount >= 500. */
    boolean rule49FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_50: term > 37. */
    boolean rule50Term(Redemption redemption) {
        return redemption.getTerm() > 37;
    }

    /** REDEMP_51: priority > 22. */
    boolean rule51Priority(Redemption redemption) {
        return redemption.getPriority() > 22;
    }

    /** REDEMP_52: attempts < 32. */
    boolean rule52Attempts(Redemption redemption) {
        return redemption.getAttempts() < 32;
    }

    /** REDEMP_53: limitAmount > 10000. */
    boolean rule53LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_54: amount < 5000. */
    boolean rule54Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_55: score > 29. */
    boolean rule55Score(Redemption redemption) {
        return redemption.getScore() > 29;
    }

    /** REDEMP_56: ratePercent >= 25.98. */
    boolean rule56RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("25.98")) >= 0;
    }

    /** REDEMP_57: feeAmount >= 2500. */
    boolean rule57FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_58: term > 31. */
    boolean rule58Term(Redemption redemption) {
        return redemption.getTerm() > 31;
    }

    /** REDEMP_59: priority >= 15. */
    boolean rule59Priority(Redemption redemption) {
        return redemption.getPriority() >= 15;
    }

    /** REDEMP_60: attempts < 27. */
    boolean rule60Attempts(Redemption redemption) {
        return redemption.getAttempts() < 27;
    }

    /** REDEMP_61: limitAmount >= 5000. */
    boolean rule61LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_62: amount < 2500. */
    boolean rule62Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_63: score < 7. */
    boolean rule63Score(Redemption redemption) {
        return redemption.getScore() < 7;
    }

    /** REDEMP_64: ratePercent > 26.99. */
    boolean rule64RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.99")) > 0;
    }

    /** REDEMP_65: feeAmount > 25000. */
    boolean rule65FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_66: term >= 6. */
    boolean rule66Term(Redemption redemption) {
        return redemption.getTerm() >= 6;
    }

    /** REDEMP_67: priority < 29. */
    boolean rule67Priority(Redemption redemption) {
        return redemption.getPriority() < 29;
    }

    /** REDEMP_68: attempts >= 18. */
    boolean rule68Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 18;
    }

    /** REDEMP_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_70: amount > 5000. */
    boolean rule70Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_71: score < 7. */
    boolean rule71Score(Redemption redemption) {
        return redemption.getScore() < 7;
    }

    /** REDEMP_72: ratePercent < 18.53. */
    boolean rule72RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("18.53")) < 0;
    }

    /** REDEMP_73: feeAmount < 5000. */
    boolean rule73FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_74: term > 24. */
    boolean rule74Term(Redemption redemption) {
        return redemption.getTerm() > 24;
    }

    /** REDEMP_75: priority > 22. */
    boolean rule75Priority(Redemption redemption) {
        return redemption.getPriority() > 22;
    }

    /** REDEMP_76: attempts >= 35. */
    boolean rule76Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 35;
    }

    /** REDEMP_77: limitAmount > 250. */
    boolean rule77LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_78: amount > 1000. */
    boolean rule78Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_79: score >= 27. */
    boolean rule79Score(Redemption redemption) {
        return redemption.getScore() >= 27;
    }

    /** REDEMP_80: ratePercent >= 26.82. */
    boolean rule80RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.82")) >= 0;
    }

    /** REDEMP_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_82: term >= 8. */
    boolean rule82Term(Redemption redemption) {
        return redemption.getTerm() >= 8;
    }

    /** REDEMP_83: priority >= 31. */
    boolean rule83Priority(Redemption redemption) {
        return redemption.getPriority() >= 31;
    }

    /** REDEMP_84: attempts >= 11. */
    boolean rule84Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 11;
    }

    /** REDEMP_85: limitAmount > 2500. */
    boolean rule85LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_86: amount > 5000. */
    boolean rule86Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_87: score > 32. */
    boolean rule87Score(Redemption redemption) {
        return redemption.getScore() > 32;
    }

    /** REDEMP_88: ratePercent > 5.79. */
    boolean rule88RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.79")) > 0;
    }

    /** REDEMP_89: feeAmount < 25000. */
    boolean rule89FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_90: term > 31. */
    boolean rule90Term(Redemption redemption) {
        return redemption.getTerm() > 31;
    }

    /** REDEMP_91: priority < 5. */
    boolean rule91Priority(Redemption redemption) {
        return redemption.getPriority() < 5;
    }

    /** REDEMP_92: attempts > 3. */
    boolean rule92Attempts(Redemption redemption) {
        return redemption.getAttempts() > 3;
    }

    /** REDEMP_93: limitAmount >= 500. */
    boolean rule93LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_94: amount >= 500. */
    boolean rule94Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_95: score >= 7. */
    boolean rule95Score(Redemption redemption) {
        return redemption.getScore() >= 7;
    }

    /** REDEMP_96: ratePercent < 26.2. */
    boolean rule96RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.2")) < 0;
    }

    /** REDEMP_97: feeAmount < 2500. */
    boolean rule97FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
