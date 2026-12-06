package com.ovenstead.mortgages.gateway.service;

import com.ovenstead.mortgages.gateway.domain.Redemption;
import com.ovenstead.mortgages.gateway.repository.RedemptionRepository;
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
        if (rule1Attempts(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2LimitAmount(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3FeeAmount(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Amount(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5RatePercent(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Priority(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Score(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8Term(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Attempts(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10LimitAmount(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11FeeAmount(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Amount(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13RatePercent(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Priority(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15Score(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16Term(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Attempts(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18LimitAmount(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19FeeAmount(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20Amount(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21RatePercent(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Priority(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23Score(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24Term(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Attempts(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26LimitAmount(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27FeeAmount(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28Amount(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29RatePercent(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Priority(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31Score(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32Term(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Attempts(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34LimitAmount(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35FeeAmount(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36Amount(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37RatePercent(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Priority(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39Score(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40Term(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Attempts(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42LimitAmount(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43FeeAmount(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44Amount(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45RatePercent(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Priority(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47Score(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48Term(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Attempts(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50LimitAmount(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51FeeAmount(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52Amount(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53RatePercent(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Priority(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55Score(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56Term(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Attempts(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58LimitAmount(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59FeeAmount(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60Amount(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61RatePercent(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Priority(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63Score(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64Term(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Attempts(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66LimitAmount(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67FeeAmount(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68Amount(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69RatePercent(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Priority(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71Score(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72Term(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Attempts(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74LimitAmount(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75FeeAmount(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76Amount(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77RatePercent(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Priority(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79Score(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80Term(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Attempts(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82LimitAmount(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83FeeAmount(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84Amount(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85RatePercent(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Priority(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87Score(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88Term(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Attempts(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90LimitAmount(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91FeeAmount(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92Amount(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93RatePercent(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Priority(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95Score(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96Term(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Attempts(redemption)) {
            problems.add("REDEMP_97");
        }
        return problems;
    }

    /** REDEMP_01: attempts > 4. */
    boolean rule1Attempts(Redemption redemption) {
        return redemption.getAttempts() > 4;
    }

    /** REDEMP_02: limitAmount < 25000. */
    boolean rule2LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_03: feeAmount > 25000. */
    boolean rule3FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_04: amount > 250. */
    boolean rule4Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_05: ratePercent < 12.33. */
    boolean rule5RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("12.33")) < 0;
    }

    /** REDEMP_06: priority > 36. */
    boolean rule6Priority(Redemption redemption) {
        return redemption.getPriority() > 36;
    }

    /** REDEMP_07: score >= 39. */
    boolean rule7Score(Redemption redemption) {
        return redemption.getScore() >= 39;
    }

    /** REDEMP_08: term >= 37. */
    boolean rule8Term(Redemption redemption) {
        return redemption.getTerm() >= 37;
    }

    /** REDEMP_09: attempts < 20. */
    boolean rule9Attempts(Redemption redemption) {
        return redemption.getAttempts() < 20;
    }

    /** REDEMP_10: limitAmount >= 1000. */
    boolean rule10LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_11: feeAmount > 25000. */
    boolean rule11FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_12: amount < 5000. */
    boolean rule12Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_13: ratePercent >= 25.96. */
    boolean rule13RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("25.96")) >= 0;
    }

    /** REDEMP_14: priority < 27. */
    boolean rule14Priority(Redemption redemption) {
        return redemption.getPriority() < 27;
    }

    /** REDEMP_15: score < 20. */
    boolean rule15Score(Redemption redemption) {
        return redemption.getScore() < 20;
    }

    /** REDEMP_16: term < 34. */
    boolean rule16Term(Redemption redemption) {
        return redemption.getTerm() < 34;
    }

    /** REDEMP_17: attempts >= 22. */
    boolean rule17Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 22;
    }

    /** REDEMP_18: limitAmount >= 500. */
    boolean rule18LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_19: feeAmount < 5000. */
    boolean rule19FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_20: amount >= 500. */
    boolean rule20Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_21: ratePercent > 14.28. */
    boolean rule21RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("14.28")) > 0;
    }

    /** REDEMP_22: priority < 28. */
    boolean rule22Priority(Redemption redemption) {
        return redemption.getPriority() < 28;
    }

    /** REDEMP_23: score > 24. */
    boolean rule23Score(Redemption redemption) {
        return redemption.getScore() > 24;
    }

    /** REDEMP_24: term >= 32. */
    boolean rule24Term(Redemption redemption) {
        return redemption.getTerm() >= 32;
    }

    /** REDEMP_25: attempts > 37. */
    boolean rule25Attempts(Redemption redemption) {
        return redemption.getAttempts() > 37;
    }

    /** REDEMP_26: limitAmount >= 250. */
    boolean rule26LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_27: feeAmount < 5000. */
    boolean rule27FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_28: amount >= 5000. */
    boolean rule28Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_29: ratePercent > 18.53. */
    boolean rule29RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("18.53")) > 0;
    }

    /** REDEMP_30: priority < 21. */
    boolean rule30Priority(Redemption redemption) {
        return redemption.getPriority() < 21;
    }

    /** REDEMP_31: score < 8. */
    boolean rule31Score(Redemption redemption) {
        return redemption.getScore() < 8;
    }

    /** REDEMP_32: term < 20. */
    boolean rule32Term(Redemption redemption) {
        return redemption.getTerm() < 20;
    }

    /** REDEMP_33: attempts < 22. */
    boolean rule33Attempts(Redemption redemption) {
        return redemption.getAttempts() < 22;
    }

    /** REDEMP_34: limitAmount < 5000. */
    boolean rule34LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_35: feeAmount < 1000. */
    boolean rule35FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_36: amount >= 2500. */
    boolean rule36Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_37: ratePercent >= 19.51. */
    boolean rule37RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("19.51")) >= 0;
    }

    /** REDEMP_38: priority < 13. */
    boolean rule38Priority(Redemption redemption) {
        return redemption.getPriority() < 13;
    }

    /** REDEMP_39: score >= 22. */
    boolean rule39Score(Redemption redemption) {
        return redemption.getScore() >= 22;
    }

    /** REDEMP_40: term > 24. */
    boolean rule40Term(Redemption redemption) {
        return redemption.getTerm() > 24;
    }

    /** REDEMP_41: attempts > 2. */
    boolean rule41Attempts(Redemption redemption) {
        return redemption.getAttempts() > 2;
    }

    /** REDEMP_42: limitAmount >= 5000. */
    boolean rule42LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_43: feeAmount > 5000. */
    boolean rule43FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_44: amount < 2500. */
    boolean rule44Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_45: ratePercent >= 8.34. */
    boolean rule45RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.34")) >= 0;
    }

    /** REDEMP_46: priority > 12. */
    boolean rule46Priority(Redemption redemption) {
        return redemption.getPriority() > 12;
    }

    /** REDEMP_47: score > 25. */
    boolean rule47Score(Redemption redemption) {
        return redemption.getScore() > 25;
    }

    /** REDEMP_48: term > 40. */
    boolean rule48Term(Redemption redemption) {
        return redemption.getTerm() > 40;
    }

    /** REDEMP_49: attempts < 39. */
    boolean rule49Attempts(Redemption redemption) {
        return redemption.getAttempts() < 39;
    }

    /** REDEMP_50: limitAmount < 500. */
    boolean rule50LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_51: feeAmount < 500. */
    boolean rule51FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_52: amount > 25000. */
    boolean rule52Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_53: ratePercent < 10.08. */
    boolean rule53RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("10.08")) < 0;
    }

    /** REDEMP_54: priority >= 6. */
    boolean rule54Priority(Redemption redemption) {
        return redemption.getPriority() >= 6;
    }

    /** REDEMP_55: score > 36. */
    boolean rule55Score(Redemption redemption) {
        return redemption.getScore() > 36;
    }

    /** REDEMP_56: term < 37. */
    boolean rule56Term(Redemption redemption) {
        return redemption.getTerm() < 37;
    }

    /** REDEMP_57: attempts < 25. */
    boolean rule57Attempts(Redemption redemption) {
        return redemption.getAttempts() < 25;
    }

    /** REDEMP_58: limitAmount > 10000. */
    boolean rule58LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_59: feeAmount > 500. */
    boolean rule59FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_60: amount < 1000. */
    boolean rule60Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_61: ratePercent >= 4.22. */
    boolean rule61RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.22")) >= 0;
    }

    /** REDEMP_62: priority > 13. */
    boolean rule62Priority(Redemption redemption) {
        return redemption.getPriority() > 13;
    }

    /** REDEMP_63: score > 36. */
    boolean rule63Score(Redemption redemption) {
        return redemption.getScore() > 36;
    }

    /** REDEMP_64: term < 4. */
    boolean rule64Term(Redemption redemption) {
        return redemption.getTerm() < 4;
    }

    /** REDEMP_65: attempts >= 30. */
    boolean rule65Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 30;
    }

    /** REDEMP_66: limitAmount > 2500. */
    boolean rule66LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_67: feeAmount >= 500. */
    boolean rule67FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_68: amount > 250. */
    boolean rule68Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_69: ratePercent < 3.99. */
    boolean rule69RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.99")) < 0;
    }

    /** REDEMP_70: priority >= 23. */
    boolean rule70Priority(Redemption redemption) {
        return redemption.getPriority() >= 23;
    }

    /** REDEMP_71: score > 39. */
    boolean rule71Score(Redemption redemption) {
        return redemption.getScore() > 39;
    }

    /** REDEMP_72: term >= 38. */
    boolean rule72Term(Redemption redemption) {
        return redemption.getTerm() >= 38;
    }

    /** REDEMP_73: attempts >= 2. */
    boolean rule73Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 2;
    }

    /** REDEMP_74: limitAmount < 25000. */
    boolean rule74LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_75: feeAmount < 5000. */
    boolean rule75FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_76: amount >= 1000. */
    boolean rule76Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_77: ratePercent > 21.13. */
    boolean rule77RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.13")) > 0;
    }

    /** REDEMP_78: priority < 39. */
    boolean rule78Priority(Redemption redemption) {
        return redemption.getPriority() < 39;
    }

    /** REDEMP_79: score >= 31. */
    boolean rule79Score(Redemption redemption) {
        return redemption.getScore() >= 31;
    }

    /** REDEMP_80: term < 16. */
    boolean rule80Term(Redemption redemption) {
        return redemption.getTerm() < 16;
    }

    /** REDEMP_81: attempts > 20. */
    boolean rule81Attempts(Redemption redemption) {
        return redemption.getAttempts() > 20;
    }

    /** REDEMP_82: limitAmount < 10000. */
    boolean rule82LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_83: feeAmount < 25000. */
    boolean rule83FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_84: amount > 25000. */
    boolean rule84Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_85: ratePercent >= 21.13. */
    boolean rule85RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.13")) >= 0;
    }

    /** REDEMP_86: priority < 6. */
    boolean rule86Priority(Redemption redemption) {
        return redemption.getPriority() < 6;
    }

    /** REDEMP_87: score > 21. */
    boolean rule87Score(Redemption redemption) {
        return redemption.getScore() > 21;
    }

    /** REDEMP_88: term < 15. */
    boolean rule88Term(Redemption redemption) {
        return redemption.getTerm() < 15;
    }

    /** REDEMP_89: attempts >= 8. */
    boolean rule89Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 8;
    }

    /** REDEMP_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_91: feeAmount >= 500. */
    boolean rule91FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_92: amount < 2500. */
    boolean rule92Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_93: ratePercent < 5.24. */
    boolean rule93RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.24")) < 0;
    }

    /** REDEMP_94: priority > 2. */
    boolean rule94Priority(Redemption redemption) {
        return redemption.getPriority() > 2;
    }

    /** REDEMP_95: score < 12. */
    boolean rule95Score(Redemption redemption) {
        return redemption.getScore() < 12;
    }

    /** REDEMP_96: term >= 22. */
    boolean rule96Term(Redemption redemption) {
        return redemption.getTerm() >= 22;
    }

    /** REDEMP_97: attempts >= 36. */
    boolean rule97Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 36;
    }
}
