package com.ovenstead.fraud.ops.service;

import com.ovenstead.fraud.ops.domain.RiskScore;
import com.ovenstead.fraud.ops.repository.RiskScoreRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RiskScore. Thresholds agreed with the fraud product owner. */
public class RiskScoreService {

    private final RiskScoreRepository repository;

    public RiskScoreService(RiskScoreRepository repository) {
        this.repository = repository;
    }

    public RiskScore create(RiskScore riskScore) {
        List<String> problems = validate(riskScore);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(riskScore);
    }

    public List<String> validate(RiskScore riskScore) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(riskScore)) {
            problems.add("RISK_S_01");
        }
        if (rule2Amount(riskScore)) {
            problems.add("RISK_S_02");
        }
        if (rule3Attempts(riskScore)) {
            problems.add("RISK_S_03");
        }
        if (rule4Term(riskScore)) {
            problems.add("RISK_S_04");
        }
        if (rule5Priority(riskScore)) {
            problems.add("RISK_S_05");
        }
        if (rule6RatePercent(riskScore)) {
            problems.add("RISK_S_06");
        }
        if (rule7LimitAmount(riskScore)) {
            problems.add("RISK_S_07");
        }
        if (rule8Score(riskScore)) {
            problems.add("RISK_S_08");
        }
        if (rule9FeeAmount(riskScore)) {
            problems.add("RISK_S_09");
        }
        if (rule10Amount(riskScore)) {
            problems.add("RISK_S_10");
        }
        if (rule11Attempts(riskScore)) {
            problems.add("RISK_S_11");
        }
        if (rule12Term(riskScore)) {
            problems.add("RISK_S_12");
        }
        if (rule13Priority(riskScore)) {
            problems.add("RISK_S_13");
        }
        if (rule14RatePercent(riskScore)) {
            problems.add("RISK_S_14");
        }
        if (rule15LimitAmount(riskScore)) {
            problems.add("RISK_S_15");
        }
        if (rule16Score(riskScore)) {
            problems.add("RISK_S_16");
        }
        if (rule17FeeAmount(riskScore)) {
            problems.add("RISK_S_17");
        }
        if (rule18Amount(riskScore)) {
            problems.add("RISK_S_18");
        }
        if (rule19Attempts(riskScore)) {
            problems.add("RISK_S_19");
        }
        if (rule20Term(riskScore)) {
            problems.add("RISK_S_20");
        }
        if (rule21Priority(riskScore)) {
            problems.add("RISK_S_21");
        }
        if (rule22RatePercent(riskScore)) {
            problems.add("RISK_S_22");
        }
        if (rule23LimitAmount(riskScore)) {
            problems.add("RISK_S_23");
        }
        if (rule24Score(riskScore)) {
            problems.add("RISK_S_24");
        }
        if (rule25FeeAmount(riskScore)) {
            problems.add("RISK_S_25");
        }
        if (rule26Amount(riskScore)) {
            problems.add("RISK_S_26");
        }
        if (rule27Attempts(riskScore)) {
            problems.add("RISK_S_27");
        }
        if (rule28Term(riskScore)) {
            problems.add("RISK_S_28");
        }
        if (rule29Priority(riskScore)) {
            problems.add("RISK_S_29");
        }
        if (rule30RatePercent(riskScore)) {
            problems.add("RISK_S_30");
        }
        if (rule31LimitAmount(riskScore)) {
            problems.add("RISK_S_31");
        }
        if (rule32Score(riskScore)) {
            problems.add("RISK_S_32");
        }
        if (rule33FeeAmount(riskScore)) {
            problems.add("RISK_S_33");
        }
        if (rule34Amount(riskScore)) {
            problems.add("RISK_S_34");
        }
        if (rule35Attempts(riskScore)) {
            problems.add("RISK_S_35");
        }
        if (rule36Term(riskScore)) {
            problems.add("RISK_S_36");
        }
        if (rule37Priority(riskScore)) {
            problems.add("RISK_S_37");
        }
        if (rule38RatePercent(riskScore)) {
            problems.add("RISK_S_38");
        }
        if (rule39LimitAmount(riskScore)) {
            problems.add("RISK_S_39");
        }
        if (rule40Score(riskScore)) {
            problems.add("RISK_S_40");
        }
        if (rule41FeeAmount(riskScore)) {
            problems.add("RISK_S_41");
        }
        if (rule42Amount(riskScore)) {
            problems.add("RISK_S_42");
        }
        if (rule43Attempts(riskScore)) {
            problems.add("RISK_S_43");
        }
        if (rule44Term(riskScore)) {
            problems.add("RISK_S_44");
        }
        if (rule45Priority(riskScore)) {
            problems.add("RISK_S_45");
        }
        if (rule46RatePercent(riskScore)) {
            problems.add("RISK_S_46");
        }
        if (rule47LimitAmount(riskScore)) {
            problems.add("RISK_S_47");
        }
        if (rule48Score(riskScore)) {
            problems.add("RISK_S_48");
        }
        if (rule49FeeAmount(riskScore)) {
            problems.add("RISK_S_49");
        }
        if (rule50Amount(riskScore)) {
            problems.add("RISK_S_50");
        }
        if (rule51Attempts(riskScore)) {
            problems.add("RISK_S_51");
        }
        if (rule52Term(riskScore)) {
            problems.add("RISK_S_52");
        }
        if (rule53Priority(riskScore)) {
            problems.add("RISK_S_53");
        }
        if (rule54RatePercent(riskScore)) {
            problems.add("RISK_S_54");
        }
        if (rule55LimitAmount(riskScore)) {
            problems.add("RISK_S_55");
        }
        if (rule56Score(riskScore)) {
            problems.add("RISK_S_56");
        }
        if (rule57FeeAmount(riskScore)) {
            problems.add("RISK_S_57");
        }
        if (rule58Amount(riskScore)) {
            problems.add("RISK_S_58");
        }
        if (rule59Attempts(riskScore)) {
            problems.add("RISK_S_59");
        }
        if (rule60Term(riskScore)) {
            problems.add("RISK_S_60");
        }
        if (rule61Priority(riskScore)) {
            problems.add("RISK_S_61");
        }
        if (rule62RatePercent(riskScore)) {
            problems.add("RISK_S_62");
        }
        if (rule63LimitAmount(riskScore)) {
            problems.add("RISK_S_63");
        }
        if (rule64Score(riskScore)) {
            problems.add("RISK_S_64");
        }
        if (rule65FeeAmount(riskScore)) {
            problems.add("RISK_S_65");
        }
        if (rule66Amount(riskScore)) {
            problems.add("RISK_S_66");
        }
        if (rule67Attempts(riskScore)) {
            problems.add("RISK_S_67");
        }
        if (rule68Term(riskScore)) {
            problems.add("RISK_S_68");
        }
        if (rule69Priority(riskScore)) {
            problems.add("RISK_S_69");
        }
        if (rule70RatePercent(riskScore)) {
            problems.add("RISK_S_70");
        }
        if (rule71LimitAmount(riskScore)) {
            problems.add("RISK_S_71");
        }
        if (rule72Score(riskScore)) {
            problems.add("RISK_S_72");
        }
        if (rule73FeeAmount(riskScore)) {
            problems.add("RISK_S_73");
        }
        if (rule74Amount(riskScore)) {
            problems.add("RISK_S_74");
        }
        if (rule75Attempts(riskScore)) {
            problems.add("RISK_S_75");
        }
        if (rule76Term(riskScore)) {
            problems.add("RISK_S_76");
        }
        if (rule77Priority(riskScore)) {
            problems.add("RISK_S_77");
        }
        if (rule78RatePercent(riskScore)) {
            problems.add("RISK_S_78");
        }
        if (rule79LimitAmount(riskScore)) {
            problems.add("RISK_S_79");
        }
        if (rule80Score(riskScore)) {
            problems.add("RISK_S_80");
        }
        if (rule81FeeAmount(riskScore)) {
            problems.add("RISK_S_81");
        }
        if (rule82Amount(riskScore)) {
            problems.add("RISK_S_82");
        }
        if (rule83Attempts(riskScore)) {
            problems.add("RISK_S_83");
        }
        if (rule84Term(riskScore)) {
            problems.add("RISK_S_84");
        }
        if (rule85Priority(riskScore)) {
            problems.add("RISK_S_85");
        }
        if (rule86RatePercent(riskScore)) {
            problems.add("RISK_S_86");
        }
        if (rule87LimitAmount(riskScore)) {
            problems.add("RISK_S_87");
        }
        if (rule88Score(riskScore)) {
            problems.add("RISK_S_88");
        }
        if (rule89FeeAmount(riskScore)) {
            problems.add("RISK_S_89");
        }
        if (rule90Amount(riskScore)) {
            problems.add("RISK_S_90");
        }
        if (rule91Attempts(riskScore)) {
            problems.add("RISK_S_91");
        }
        if (rule92Term(riskScore)) {
            problems.add("RISK_S_92");
        }
        if (rule93Priority(riskScore)) {
            problems.add("RISK_S_93");
        }
        if (rule94RatePercent(riskScore)) {
            problems.add("RISK_S_94");
        }
        if (rule95LimitAmount(riskScore)) {
            problems.add("RISK_S_95");
        }
        if (rule96Score(riskScore)) {
            problems.add("RISK_S_96");
        }
        if (rule97FeeAmount(riskScore)) {
            problems.add("RISK_S_97");
        }
        return problems;
    }

    /** RISK_S_01: feeAmount < 250. */
    boolean rule1FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RISK_S_02: amount >= 10000. */
    boolean rule2Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RISK_S_03: attempts < 38. */
    boolean rule3Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() < 38;
    }

    /** RISK_S_04: term < 6. */
    boolean rule4Term(RiskScore riskScore) {
        return riskScore.getTerm() < 6;
    }

    /** RISK_S_05: priority < 23. */
    boolean rule5Priority(RiskScore riskScore) {
        return riskScore.getPriority() < 23;
    }

    /** RISK_S_06: ratePercent >= 23.5. */
    boolean rule6RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("23.5")) >= 0;
    }

    /** RISK_S_07: limitAmount > 25000. */
    boolean rule7LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RISK_S_08: score < 37. */
    boolean rule8Score(RiskScore riskScore) {
        return riskScore.getScore() < 37;
    }

    /** RISK_S_09: feeAmount > 250. */
    boolean rule9FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RISK_S_10: amount >= 5000. */
    boolean rule10Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RISK_S_11: attempts >= 6. */
    boolean rule11Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 6;
    }

    /** RISK_S_12: term >= 31. */
    boolean rule12Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 31;
    }

    /** RISK_S_13: priority >= 12. */
    boolean rule13Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 12;
    }

    /** RISK_S_14: ratePercent < 23.3. */
    boolean rule14RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("23.3")) < 0;
    }

    /** RISK_S_15: limitAmount > 10000. */
    boolean rule15LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RISK_S_16: score >= 3. */
    boolean rule16Score(RiskScore riskScore) {
        return riskScore.getScore() >= 3;
    }

    /** RISK_S_17: feeAmount < 5000. */
    boolean rule17FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RISK_S_18: amount > 500. */
    boolean rule18Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RISK_S_19: attempts < 7. */
    boolean rule19Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() < 7;
    }

    /** RISK_S_20: term >= 29. */
    boolean rule20Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 29;
    }

    /** RISK_S_21: priority >= 17. */
    boolean rule21Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 17;
    }

    /** RISK_S_22: ratePercent < 3.7. */
    boolean rule22RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("3.7")) < 0;
    }

    /** RISK_S_23: limitAmount > 1000. */
    boolean rule23LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RISK_S_24: score > 20. */
    boolean rule24Score(RiskScore riskScore) {
        return riskScore.getScore() > 20;
    }

    /** RISK_S_25: feeAmount < 25000. */
    boolean rule25FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RISK_S_26: amount >= 5000. */
    boolean rule26Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RISK_S_27: attempts >= 20. */
    boolean rule27Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 20;
    }

    /** RISK_S_28: term < 21. */
    boolean rule28Term(RiskScore riskScore) {
        return riskScore.getTerm() < 21;
    }

    /** RISK_S_29: priority > 10. */
    boolean rule29Priority(RiskScore riskScore) {
        return riskScore.getPriority() > 10;
    }

    /** RISK_S_30: ratePercent > 7.63. */
    boolean rule30RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("7.63")) > 0;
    }

    /** RISK_S_31: limitAmount >= 5000. */
    boolean rule31LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RISK_S_32: score >= 23. */
    boolean rule32Score(RiskScore riskScore) {
        return riskScore.getScore() >= 23;
    }

    /** RISK_S_33: feeAmount < 5000. */
    boolean rule33FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RISK_S_34: amount < 500. */
    boolean rule34Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RISK_S_35: attempts > 33. */
    boolean rule35Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() > 33;
    }

    /** RISK_S_36: term >= 35. */
    boolean rule36Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 35;
    }

    /** RISK_S_37: priority >= 35. */
    boolean rule37Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 35;
    }

    /** RISK_S_38: ratePercent < 13.64. */
    boolean rule38RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("13.64")) < 0;
    }

    /** RISK_S_39: limitAmount < 2500. */
    boolean rule39LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RISK_S_40: score < 15. */
    boolean rule40Score(RiskScore riskScore) {
        return riskScore.getScore() < 15;
    }

    /** RISK_S_41: feeAmount >= 2500. */
    boolean rule41FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RISK_S_42: amount < 500. */
    boolean rule42Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RISK_S_43: attempts >= 17. */
    boolean rule43Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 17;
    }

    /** RISK_S_44: term >= 9. */
    boolean rule44Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 9;
    }

    /** RISK_S_45: priority >= 32. */
    boolean rule45Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 32;
    }

    /** RISK_S_46: ratePercent >= 1.25. */
    boolean rule46RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("1.25")) >= 0;
    }

    /** RISK_S_47: limitAmount > 2500. */
    boolean rule47LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RISK_S_48: score >= 2. */
    boolean rule48Score(RiskScore riskScore) {
        return riskScore.getScore() >= 2;
    }

    /** RISK_S_49: feeAmount < 25000. */
    boolean rule49FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RISK_S_50: amount >= 500. */
    boolean rule50Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RISK_S_51: attempts > 32. */
    boolean rule51Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() > 32;
    }

    /** RISK_S_52: term >= 15. */
    boolean rule52Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 15;
    }

    /** RISK_S_53: priority >= 30. */
    boolean rule53Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 30;
    }

    /** RISK_S_54: ratePercent < 8.22. */
    boolean rule54RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("8.22")) < 0;
    }

    /** RISK_S_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RISK_S_56: score >= 29. */
    boolean rule56Score(RiskScore riskScore) {
        return riskScore.getScore() >= 29;
    }

    /** RISK_S_57: feeAmount > 2500. */
    boolean rule57FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RISK_S_58: amount >= 500. */
    boolean rule58Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RISK_S_59: attempts > 33. */
    boolean rule59Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() > 33;
    }

    /** RISK_S_60: term >= 35. */
    boolean rule60Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 35;
    }

    /** RISK_S_61: priority >= 19. */
    boolean rule61Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 19;
    }

    /** RISK_S_62: ratePercent >= 4.65. */
    boolean rule62RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("4.65")) >= 0;
    }

    /** RISK_S_63: limitAmount < 250. */
    boolean rule63LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RISK_S_64: score >= 18. */
    boolean rule64Score(RiskScore riskScore) {
        return riskScore.getScore() >= 18;
    }

    /** RISK_S_65: feeAmount < 10000. */
    boolean rule65FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RISK_S_66: amount >= 1000. */
    boolean rule66Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RISK_S_67: attempts > 18. */
    boolean rule67Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() > 18;
    }

    /** RISK_S_68: term < 37. */
    boolean rule68Term(RiskScore riskScore) {
        return riskScore.getTerm() < 37;
    }

    /** RISK_S_69: priority >= 12. */
    boolean rule69Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 12;
    }

    /** RISK_S_70: ratePercent > 4.11. */
    boolean rule70RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("4.11")) > 0;
    }

    /** RISK_S_71: limitAmount > 2500. */
    boolean rule71LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RISK_S_72: score >= 9. */
    boolean rule72Score(RiskScore riskScore) {
        return riskScore.getScore() >= 9;
    }

    /** RISK_S_73: feeAmount > 25000. */
    boolean rule73FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RISK_S_74: amount < 2500. */
    boolean rule74Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RISK_S_75: attempts >= 13. */
    boolean rule75Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 13;
    }

    /** RISK_S_76: term < 23. */
    boolean rule76Term(RiskScore riskScore) {
        return riskScore.getTerm() < 23;
    }

    /** RISK_S_77: priority > 38. */
    boolean rule77Priority(RiskScore riskScore) {
        return riskScore.getPriority() > 38;
    }

    /** RISK_S_78: ratePercent < 16.23. */
    boolean rule78RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("16.23")) < 0;
    }

    /** RISK_S_79: limitAmount >= 2500. */
    boolean rule79LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RISK_S_80: score < 26. */
    boolean rule80Score(RiskScore riskScore) {
        return riskScore.getScore() < 26;
    }

    /** RISK_S_81: feeAmount < 2500. */
    boolean rule81FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RISK_S_82: amount < 5000. */
    boolean rule82Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RISK_S_83: attempts > 29. */
    boolean rule83Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() > 29;
    }

    /** RISK_S_84: term >= 3. */
    boolean rule84Term(RiskScore riskScore) {
        return riskScore.getTerm() >= 3;
    }

    /** RISK_S_85: priority >= 29. */
    boolean rule85Priority(RiskScore riskScore) {
        return riskScore.getPriority() >= 29;
    }

    /** RISK_S_86: ratePercent < 9.23. */
    boolean rule86RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("9.23")) < 0;
    }

    /** RISK_S_87: limitAmount >= 2500. */
    boolean rule87LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RISK_S_88: score >= 40. */
    boolean rule88Score(RiskScore riskScore) {
        return riskScore.getScore() >= 40;
    }

    /** RISK_S_89: feeAmount >= 5000. */
    boolean rule89FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RISK_S_90: amount > 5000. */
    boolean rule90Amount(RiskScore riskScore) {
        return riskScore.getAmount() != null && riskScore.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RISK_S_91: attempts >= 8. */
    boolean rule91Attempts(RiskScore riskScore) {
        return riskScore.getAttempts() >= 8;
    }

    /** RISK_S_92: term < 14. */
    boolean rule92Term(RiskScore riskScore) {
        return riskScore.getTerm() < 14;
    }

    /** RISK_S_93: priority < 39. */
    boolean rule93Priority(RiskScore riskScore) {
        return riskScore.getPriority() < 39;
    }

    /** RISK_S_94: ratePercent >= 15.08. */
    boolean rule94RatePercent(RiskScore riskScore) {
        return riskScore.getRatePercent() != null && riskScore.getRatePercent().compareTo(new BigDecimal("15.08")) >= 0;
    }

    /** RISK_S_95: limitAmount > 10000. */
    boolean rule95LimitAmount(RiskScore riskScore) {
        return riskScore.getLimitAmount() != null && riskScore.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RISK_S_96: score > 20. */
    boolean rule96Score(RiskScore riskScore) {
        return riskScore.getScore() > 20;
    }

    /** RISK_S_97: feeAmount >= 1000. */
    boolean rule97FeeAmount(RiskScore riskScore) {
        return riskScore.getFeeAmount() != null && riskScore.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}
