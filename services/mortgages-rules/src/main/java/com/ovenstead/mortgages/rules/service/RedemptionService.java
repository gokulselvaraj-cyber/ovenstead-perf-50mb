package com.ovenstead.mortgages.rules.service;

import com.ovenstead.mortgages.rules.domain.Redemption;
import com.ovenstead.mortgages.rules.repository.RedemptionRepository;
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
        if (rule2Amount(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3Priority(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Attempts(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5RatePercent(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6FeeAmount(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7LimitAmount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8Term(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Score(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Amount(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11Priority(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Attempts(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13RatePercent(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14FeeAmount(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15LimitAmount(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16Term(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Score(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Amount(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19Priority(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20Attempts(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21RatePercent(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22FeeAmount(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23LimitAmount(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24Term(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Score(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Amount(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27Priority(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28Attempts(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29RatePercent(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30FeeAmount(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31LimitAmount(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32Term(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Score(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Amount(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35Priority(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36Attempts(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37RatePercent(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38FeeAmount(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39LimitAmount(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40Term(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Score(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Amount(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43Priority(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44Attempts(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45RatePercent(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46FeeAmount(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47LimitAmount(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48Term(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Score(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Amount(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51Priority(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52Attempts(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53RatePercent(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54FeeAmount(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55LimitAmount(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56Term(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Score(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Amount(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59Priority(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60Attempts(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61RatePercent(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62FeeAmount(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63LimitAmount(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64Term(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Score(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Amount(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67Priority(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68Attempts(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69RatePercent(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70FeeAmount(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71LimitAmount(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72Term(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Score(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Amount(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75Priority(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76Attempts(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77RatePercent(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78FeeAmount(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79LimitAmount(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80Term(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Score(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Amount(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83Priority(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84Attempts(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85RatePercent(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86FeeAmount(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87LimitAmount(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88Term(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Score(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Amount(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91Priority(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92Attempts(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93RatePercent(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94FeeAmount(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95LimitAmount(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96Term(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Score(redemption)) {
            problems.add("REDEMP_97");
        }
        if (rule98Amount(redemption)) {
            problems.add("REDEMP_98");
        }
        return problems;
    }

    /** REDEMP_01: score >= 3. */
    boolean rule1Score(Redemption redemption) {
        return redemption.getScore() >= 3;
    }

    /** REDEMP_02: amount > 25000. */
    boolean rule2Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_03: priority < 13. */
    boolean rule3Priority(Redemption redemption) {
        return redemption.getPriority() < 13;
    }

    /** REDEMP_04: attempts > 32. */
    boolean rule4Attempts(Redemption redemption) {
        return redemption.getAttempts() > 32;
    }

    /** REDEMP_05: ratePercent > 14.78. */
    boolean rule5RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("14.78")) > 0;
    }

    /** REDEMP_06: feeAmount < 10000. */
    boolean rule6FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_07: limitAmount < 2500. */
    boolean rule7LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_08: term >= 19. */
    boolean rule8Term(Redemption redemption) {
        return redemption.getTerm() >= 19;
    }

    /** REDEMP_09: score < 8. */
    boolean rule9Score(Redemption redemption) {
        return redemption.getScore() < 8;
    }

    /** REDEMP_10: amount < 5000. */
    boolean rule10Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_11: priority > 39. */
    boolean rule11Priority(Redemption redemption) {
        return redemption.getPriority() > 39;
    }

    /** REDEMP_12: attempts >= 14. */
    boolean rule12Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 14;
    }

    /** REDEMP_13: ratePercent >= 5.49. */
    boolean rule13RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.49")) >= 0;
    }

    /** REDEMP_14: feeAmount < 250. */
    boolean rule14FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_15: limitAmount < 500. */
    boolean rule15LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_16: term >= 38. */
    boolean rule16Term(Redemption redemption) {
        return redemption.getTerm() >= 38;
    }

    /** REDEMP_17: score > 20. */
    boolean rule17Score(Redemption redemption) {
        return redemption.getScore() > 20;
    }

    /** REDEMP_18: amount < 5000. */
    boolean rule18Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_19: priority > 11. */
    boolean rule19Priority(Redemption redemption) {
        return redemption.getPriority() > 11;
    }

    /** REDEMP_20: attempts < 38. */
    boolean rule20Attempts(Redemption redemption) {
        return redemption.getAttempts() < 38;
    }

    /** REDEMP_21: ratePercent > 27.81. */
    boolean rule21RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("27.81")) > 0;
    }

    /** REDEMP_22: feeAmount > 250. */
    boolean rule22FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_23: limitAmount >= 2500. */
    boolean rule23LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_24: term > 34. */
    boolean rule24Term(Redemption redemption) {
        return redemption.getTerm() > 34;
    }

    /** REDEMP_25: score >= 31. */
    boolean rule25Score(Redemption redemption) {
        return redemption.getScore() >= 31;
    }

    /** REDEMP_26: amount > 250. */
    boolean rule26Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_27: priority < 32. */
    boolean rule27Priority(Redemption redemption) {
        return redemption.getPriority() < 32;
    }

    /** REDEMP_28: attempts > 25. */
    boolean rule28Attempts(Redemption redemption) {
        return redemption.getAttempts() > 25;
    }

    /** REDEMP_29: ratePercent > 1.54. */
    boolean rule29RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.54")) > 0;
    }

    /** REDEMP_30: feeAmount < 250. */
    boolean rule30FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_31: limitAmount < 1000. */
    boolean rule31LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_32: term >= 11. */
    boolean rule32Term(Redemption redemption) {
        return redemption.getTerm() >= 11;
    }

    /** REDEMP_33: score >= 12. */
    boolean rule33Score(Redemption redemption) {
        return redemption.getScore() >= 12;
    }

    /** REDEMP_34: amount > 5000. */
    boolean rule34Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_35: priority >= 15. */
    boolean rule35Priority(Redemption redemption) {
        return redemption.getPriority() >= 15;
    }

    /** REDEMP_36: attempts < 23. */
    boolean rule36Attempts(Redemption redemption) {
        return redemption.getAttempts() < 23;
    }

    /** REDEMP_37: ratePercent < 6.8. */
    boolean rule37RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("6.8")) < 0;
    }

    /** REDEMP_38: feeAmount >= 1000. */
    boolean rule38FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_39: limitAmount < 25000. */
    boolean rule39LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_40: term >= 32. */
    boolean rule40Term(Redemption redemption) {
        return redemption.getTerm() >= 32;
    }

    /** REDEMP_41: score >= 26. */
    boolean rule41Score(Redemption redemption) {
        return redemption.getScore() >= 26;
    }

    /** REDEMP_42: amount > 500. */
    boolean rule42Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_43: priority > 35. */
    boolean rule43Priority(Redemption redemption) {
        return redemption.getPriority() > 35;
    }

    /** REDEMP_44: attempts < 38. */
    boolean rule44Attempts(Redemption redemption) {
        return redemption.getAttempts() < 38;
    }

    /** REDEMP_45: ratePercent >= 14.59. */
    boolean rule45RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("14.59")) >= 0;
    }

    /** REDEMP_46: feeAmount > 250. */
    boolean rule46FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_47: limitAmount > 1000. */
    boolean rule47LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_48: term >= 10. */
    boolean rule48Term(Redemption redemption) {
        return redemption.getTerm() >= 10;
    }

    /** REDEMP_49: score > 15. */
    boolean rule49Score(Redemption redemption) {
        return redemption.getScore() > 15;
    }

    /** REDEMP_50: amount >= 5000. */
    boolean rule50Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_51: priority > 38. */
    boolean rule51Priority(Redemption redemption) {
        return redemption.getPriority() > 38;
    }

    /** REDEMP_52: attempts > 39. */
    boolean rule52Attempts(Redemption redemption) {
        return redemption.getAttempts() > 39;
    }

    /** REDEMP_53: ratePercent >= 8.28. */
    boolean rule53RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.28")) >= 0;
    }

    /** REDEMP_54: feeAmount >= 500. */
    boolean rule54FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_55: limitAmount < 2500. */
    boolean rule55LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_56: term < 3. */
    boolean rule56Term(Redemption redemption) {
        return redemption.getTerm() < 3;
    }

    /** REDEMP_57: score >= 26. */
    boolean rule57Score(Redemption redemption) {
        return redemption.getScore() >= 26;
    }

    /** REDEMP_58: amount > 2500. */
    boolean rule58Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_59: priority >= 16. */
    boolean rule59Priority(Redemption redemption) {
        return redemption.getPriority() >= 16;
    }

    /** REDEMP_60: attempts > 12. */
    boolean rule60Attempts(Redemption redemption) {
        return redemption.getAttempts() > 12;
    }

    /** REDEMP_61: ratePercent >= 10.48. */
    boolean rule61RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("10.48")) >= 0;
    }

    /** REDEMP_62: feeAmount < 500. */
    boolean rule62FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_63: limitAmount > 500. */
    boolean rule63LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_64: term >= 24. */
    boolean rule64Term(Redemption redemption) {
        return redemption.getTerm() >= 24;
    }

    /** REDEMP_65: score > 40. */
    boolean rule65Score(Redemption redemption) {
        return redemption.getScore() > 40;
    }

    /** REDEMP_66: amount < 500. */
    boolean rule66Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_67: priority >= 32. */
    boolean rule67Priority(Redemption redemption) {
        return redemption.getPriority() >= 32;
    }

    /** REDEMP_68: attempts < 32. */
    boolean rule68Attempts(Redemption redemption) {
        return redemption.getAttempts() < 32;
    }

    /** REDEMP_69: ratePercent >= 5.63. */
    boolean rule69RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.63")) >= 0;
    }

    /** REDEMP_70: feeAmount >= 5000. */
    boolean rule70FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_71: limitAmount < 5000. */
    boolean rule71LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_72: term > 39. */
    boolean rule72Term(Redemption redemption) {
        return redemption.getTerm() > 39;
    }

    /** REDEMP_73: score > 37. */
    boolean rule73Score(Redemption redemption) {
        return redemption.getScore() > 37;
    }

    /** REDEMP_74: amount > 25000. */
    boolean rule74Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_75: priority > 39. */
    boolean rule75Priority(Redemption redemption) {
        return redemption.getPriority() > 39;
    }

    /** REDEMP_76: attempts > 38. */
    boolean rule76Attempts(Redemption redemption) {
        return redemption.getAttempts() > 38;
    }

    /** REDEMP_77: ratePercent >= 11.8. */
    boolean rule77RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("11.8")) >= 0;
    }

    /** REDEMP_78: feeAmount > 250. */
    boolean rule78FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_79: limitAmount < 5000. */
    boolean rule79LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_80: term > 17. */
    boolean rule80Term(Redemption redemption) {
        return redemption.getTerm() > 17;
    }

    /** REDEMP_81: score >= 2. */
    boolean rule81Score(Redemption redemption) {
        return redemption.getScore() >= 2;
    }

    /** REDEMP_82: amount > 250. */
    boolean rule82Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_83: priority > 19. */
    boolean rule83Priority(Redemption redemption) {
        return redemption.getPriority() > 19;
    }

    /** REDEMP_84: attempts >= 38. */
    boolean rule84Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 38;
    }

    /** REDEMP_85: ratePercent >= 26.23. */
    boolean rule85RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.23")) >= 0;
    }

    /** REDEMP_86: feeAmount < 10000. */
    boolean rule86FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_87: limitAmount < 10000. */
    boolean rule87LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_88: term < 29. */
    boolean rule88Term(Redemption redemption) {
        return redemption.getTerm() < 29;
    }

    /** REDEMP_89: score < 19. */
    boolean rule89Score(Redemption redemption) {
        return redemption.getScore() < 19;
    }

    /** REDEMP_90: amount >= 10000. */
    boolean rule90Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_91: priority < 22. */
    boolean rule91Priority(Redemption redemption) {
        return redemption.getPriority() < 22;
    }

    /** REDEMP_92: attempts < 29. */
    boolean rule92Attempts(Redemption redemption) {
        return redemption.getAttempts() < 29;
    }

    /** REDEMP_93: ratePercent > 8.77. */
    boolean rule93RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.77")) > 0;
    }

    /** REDEMP_94: feeAmount >= 500. */
    boolean rule94FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_95: limitAmount < 5000. */
    boolean rule95LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_96: term < 40. */
    boolean rule96Term(Redemption redemption) {
        return redemption.getTerm() < 40;
    }

    /** REDEMP_97: score > 25. */
    boolean rule97Score(Redemption redemption) {
        return redemption.getScore() > 25;
    }

    /** REDEMP_98: amount < 250. */
    boolean rule98Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }
}
