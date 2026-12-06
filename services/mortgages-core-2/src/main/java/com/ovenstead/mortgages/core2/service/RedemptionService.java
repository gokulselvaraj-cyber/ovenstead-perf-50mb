package com.ovenstead.mortgages.core2.service;

import com.ovenstead.mortgages.core2.domain.Redemption;
import com.ovenstead.mortgages.core2.repository.RedemptionRepository;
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
        if (rule1Score(redemption)) {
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
        if (rule5Amount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6RatePercent(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7LimitAmount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8FeeAmount(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Score(redemption)) {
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
        if (rule13Amount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14RatePercent(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15LimitAmount(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16FeeAmount(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Score(redemption)) {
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
        if (rule21Amount(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22RatePercent(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23LimitAmount(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24FeeAmount(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Score(redemption)) {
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
        if (rule29Amount(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30RatePercent(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31LimitAmount(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32FeeAmount(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Score(redemption)) {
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
        if (rule37Amount(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38RatePercent(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39LimitAmount(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40FeeAmount(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Score(redemption)) {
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
        if (rule45Amount(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46RatePercent(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47LimitAmount(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48FeeAmount(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Score(redemption)) {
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
        if (rule53Amount(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54RatePercent(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55LimitAmount(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56FeeAmount(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Score(redemption)) {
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
        if (rule61Amount(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62RatePercent(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63LimitAmount(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64FeeAmount(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Score(redemption)) {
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
        if (rule69Amount(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70RatePercent(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71LimitAmount(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72FeeAmount(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Score(redemption)) {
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
        if (rule77Amount(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78RatePercent(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79LimitAmount(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80FeeAmount(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Score(redemption)) {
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
        if (rule85Amount(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86RatePercent(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87LimitAmount(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88FeeAmount(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Score(redemption)) {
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
        if (rule93Amount(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94RatePercent(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95LimitAmount(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96FeeAmount(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Score(redemption)) {
            problems.add("REDEMP_97");
        }
        return problems;
    }

    /** REDEMP_01: score > 39. */
    boolean rule1Score(Redemption redemption) {
        return redemption.getScore() > 39;
    }

    /** REDEMP_02: term >= 19. */
    boolean rule2Term(Redemption redemption) {
        return redemption.getTerm() >= 19;
    }

    /** REDEMP_03: priority < 14. */
    boolean rule3Priority(Redemption redemption) {
        return redemption.getPriority() < 14;
    }

    /** REDEMP_04: attempts > 38. */
    boolean rule4Attempts(Redemption redemption) {
        return redemption.getAttempts() > 38;
    }

    /** REDEMP_05: amount >= 25000. */
    boolean rule5Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_06: ratePercent < 4.19. */
    boolean rule6RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.19")) < 0;
    }

    /** REDEMP_07: limitAmount > 5000. */
    boolean rule7LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_08: feeAmount < 2500. */
    boolean rule8FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_09: score < 9. */
    boolean rule9Score(Redemption redemption) {
        return redemption.getScore() < 9;
    }

    /** REDEMP_10: term < 25. */
    boolean rule10Term(Redemption redemption) {
        return redemption.getTerm() < 25;
    }

    /** REDEMP_11: priority < 10. */
    boolean rule11Priority(Redemption redemption) {
        return redemption.getPriority() < 10;
    }

    /** REDEMP_12: attempts > 21. */
    boolean rule12Attempts(Redemption redemption) {
        return redemption.getAttempts() > 21;
    }

    /** REDEMP_13: amount > 250. */
    boolean rule13Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_14: ratePercent < 7.67. */
    boolean rule14RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("7.67")) < 0;
    }

    /** REDEMP_15: limitAmount < 500. */
    boolean rule15LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_16: feeAmount > 10000. */
    boolean rule16FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_17: score >= 37. */
    boolean rule17Score(Redemption redemption) {
        return redemption.getScore() >= 37;
    }

    /** REDEMP_18: term > 3. */
    boolean rule18Term(Redemption redemption) {
        return redemption.getTerm() > 3;
    }

    /** REDEMP_19: priority >= 18. */
    boolean rule19Priority(Redemption redemption) {
        return redemption.getPriority() >= 18;
    }

    /** REDEMP_20: attempts >= 37. */
    boolean rule20Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 37;
    }

    /** REDEMP_21: amount < 500. */
    boolean rule21Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_22: ratePercent > 17.34. */
    boolean rule22RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("17.34")) > 0;
    }

    /** REDEMP_23: limitAmount < 500. */
    boolean rule23LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_24: feeAmount > 5000. */
    boolean rule24FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_25: score > 38. */
    boolean rule25Score(Redemption redemption) {
        return redemption.getScore() > 38;
    }

    /** REDEMP_26: term >= 40. */
    boolean rule26Term(Redemption redemption) {
        return redemption.getTerm() >= 40;
    }

    /** REDEMP_27: priority > 23. */
    boolean rule27Priority(Redemption redemption) {
        return redemption.getPriority() > 23;
    }

    /** REDEMP_28: attempts < 25. */
    boolean rule28Attempts(Redemption redemption) {
        return redemption.getAttempts() < 25;
    }

    /** REDEMP_29: amount >= 25000. */
    boolean rule29Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_30: ratePercent >= 1.59. */
    boolean rule30RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.59")) >= 0;
    }

    /** REDEMP_31: limitAmount > 250. */
    boolean rule31LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_32: feeAmount >= 1000. */
    boolean rule32FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_33: score >= 40. */
    boolean rule33Score(Redemption redemption) {
        return redemption.getScore() >= 40;
    }

    /** REDEMP_34: term >= 38. */
    boolean rule34Term(Redemption redemption) {
        return redemption.getTerm() >= 38;
    }

    /** REDEMP_35: priority >= 8. */
    boolean rule35Priority(Redemption redemption) {
        return redemption.getPriority() >= 8;
    }

    /** REDEMP_36: attempts > 3. */
    boolean rule36Attempts(Redemption redemption) {
        return redemption.getAttempts() > 3;
    }

    /** REDEMP_37: amount < 25000. */
    boolean rule37Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_38: ratePercent > 26.07. */
    boolean rule38RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.07")) > 0;
    }

    /** REDEMP_39: limitAmount < 250. */
    boolean rule39LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_40: feeAmount < 10000. */
    boolean rule40FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_41: score < 30. */
    boolean rule41Score(Redemption redemption) {
        return redemption.getScore() < 30;
    }

    /** REDEMP_42: term < 19. */
    boolean rule42Term(Redemption redemption) {
        return redemption.getTerm() < 19;
    }

    /** REDEMP_43: priority < 4. */
    boolean rule43Priority(Redemption redemption) {
        return redemption.getPriority() < 4;
    }

    /** REDEMP_44: attempts > 5. */
    boolean rule44Attempts(Redemption redemption) {
        return redemption.getAttempts() > 5;
    }

    /** REDEMP_45: amount > 1000. */
    boolean rule45Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_46: ratePercent > 2.28. */
    boolean rule46RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("2.28")) > 0;
    }

    /** REDEMP_47: limitAmount < 250. */
    boolean rule47LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_48: feeAmount >= 25000. */
    boolean rule48FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_49: score > 16. */
    boolean rule49Score(Redemption redemption) {
        return redemption.getScore() > 16;
    }

    /** REDEMP_50: term >= 14. */
    boolean rule50Term(Redemption redemption) {
        return redemption.getTerm() >= 14;
    }

    /** REDEMP_51: priority >= 5. */
    boolean rule51Priority(Redemption redemption) {
        return redemption.getPriority() >= 5;
    }

    /** REDEMP_52: attempts < 37. */
    boolean rule52Attempts(Redemption redemption) {
        return redemption.getAttempts() < 37;
    }

    /** REDEMP_53: amount > 5000. */
    boolean rule53Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_54: ratePercent >= 10.7. */
    boolean rule54RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("10.7")) >= 0;
    }

    /** REDEMP_55: limitAmount > 250. */
    boolean rule55LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_56: feeAmount > 500. */
    boolean rule56FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_57: score > 8. */
    boolean rule57Score(Redemption redemption) {
        return redemption.getScore() > 8;
    }

    /** REDEMP_58: term < 19. */
    boolean rule58Term(Redemption redemption) {
        return redemption.getTerm() < 19;
    }

    /** REDEMP_59: priority < 23. */
    boolean rule59Priority(Redemption redemption) {
        return redemption.getPriority() < 23;
    }

    /** REDEMP_60: attempts > 10. */
    boolean rule60Attempts(Redemption redemption) {
        return redemption.getAttempts() > 10;
    }

    /** REDEMP_61: amount < 10000. */
    boolean rule61Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_62: ratePercent < 23.07. */
    boolean rule62RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("23.07")) < 0;
    }

    /** REDEMP_63: limitAmount > 500. */
    boolean rule63LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_64: feeAmount >= 500. */
    boolean rule64FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_65: score < 5. */
    boolean rule65Score(Redemption redemption) {
        return redemption.getScore() < 5;
    }

    /** REDEMP_66: term < 37. */
    boolean rule66Term(Redemption redemption) {
        return redemption.getTerm() < 37;
    }

    /** REDEMP_67: priority < 15. */
    boolean rule67Priority(Redemption redemption) {
        return redemption.getPriority() < 15;
    }

    /** REDEMP_68: attempts < 14. */
    boolean rule68Attempts(Redemption redemption) {
        return redemption.getAttempts() < 14;
    }

    /** REDEMP_69: amount < 1000. */
    boolean rule69Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_70: ratePercent > 7.88. */
    boolean rule70RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("7.88")) > 0;
    }

    /** REDEMP_71: limitAmount < 2500. */
    boolean rule71LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_72: feeAmount < 2500. */
    boolean rule72FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_73: score > 29. */
    boolean rule73Score(Redemption redemption) {
        return redemption.getScore() > 29;
    }

    /** REDEMP_74: term < 13. */
    boolean rule74Term(Redemption redemption) {
        return redemption.getTerm() < 13;
    }

    /** REDEMP_75: priority >= 38. */
    boolean rule75Priority(Redemption redemption) {
        return redemption.getPriority() >= 38;
    }

    /** REDEMP_76: attempts > 4. */
    boolean rule76Attempts(Redemption redemption) {
        return redemption.getAttempts() > 4;
    }

    /** REDEMP_77: amount < 500. */
    boolean rule77Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_78: ratePercent >= 21.18. */
    boolean rule78RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.18")) >= 0;
    }

    /** REDEMP_79: limitAmount < 2500. */
    boolean rule79LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_80: feeAmount < 1000. */
    boolean rule80FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_81: score > 20. */
    boolean rule81Score(Redemption redemption) {
        return redemption.getScore() > 20;
    }

    /** REDEMP_82: term >= 36. */
    boolean rule82Term(Redemption redemption) {
        return redemption.getTerm() >= 36;
    }

    /** REDEMP_83: priority > 5. */
    boolean rule83Priority(Redemption redemption) {
        return redemption.getPriority() > 5;
    }

    /** REDEMP_84: attempts < 5. */
    boolean rule84Attempts(Redemption redemption) {
        return redemption.getAttempts() < 5;
    }

    /** REDEMP_85: amount >= 500. */
    boolean rule85Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_86: ratePercent < 19.07. */
    boolean rule86RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("19.07")) < 0;
    }

    /** REDEMP_87: limitAmount < 250. */
    boolean rule87LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_88: feeAmount < 500. */
    boolean rule88FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_89: score > 7. */
    boolean rule89Score(Redemption redemption) {
        return redemption.getScore() > 7;
    }

    /** REDEMP_90: term < 40. */
    boolean rule90Term(Redemption redemption) {
        return redemption.getTerm() < 40;
    }

    /** REDEMP_91: priority < 21. */
    boolean rule91Priority(Redemption redemption) {
        return redemption.getPriority() < 21;
    }

    /** REDEMP_92: attempts < 18. */
    boolean rule92Attempts(Redemption redemption) {
        return redemption.getAttempts() < 18;
    }

    /** REDEMP_93: amount >= 10000. */
    boolean rule93Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_94: ratePercent > 21.25. */
    boolean rule94RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.25")) > 0;
    }

    /** REDEMP_95: limitAmount >= 1000. */
    boolean rule95LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_96: feeAmount > 5000. */
    boolean rule96FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_97: score >= 18. */
    boolean rule97Score(Redemption redemption) {
        return redemption.getScore() >= 18;
    }
}
