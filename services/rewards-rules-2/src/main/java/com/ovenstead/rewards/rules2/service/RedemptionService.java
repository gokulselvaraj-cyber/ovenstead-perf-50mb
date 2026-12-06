package com.ovenstead.rewards.rules2.service;

import com.ovenstead.rewards.rules2.domain.Redemption;
import com.ovenstead.rewards.rules2.repository.RedemptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Redemption. Thresholds agreed with the rewards product owner. */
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
        if (rule2Attempts(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3RatePercent(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4LimitAmount(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Priority(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Term(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7FeeAmount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8Amount(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Score(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Attempts(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11RatePercent(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12LimitAmount(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13Priority(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Term(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15FeeAmount(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16Amount(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Score(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Attempts(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19RatePercent(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20LimitAmount(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21Priority(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Term(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23FeeAmount(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24Amount(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Score(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Attempts(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27RatePercent(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28LimitAmount(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29Priority(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Term(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31FeeAmount(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32Amount(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Score(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Attempts(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35RatePercent(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36LimitAmount(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37Priority(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Term(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39FeeAmount(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40Amount(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Score(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Attempts(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43RatePercent(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44LimitAmount(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45Priority(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Term(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47FeeAmount(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48Amount(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Score(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Attempts(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51RatePercent(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52LimitAmount(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53Priority(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Term(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55FeeAmount(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56Amount(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Score(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Attempts(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59RatePercent(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60LimitAmount(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61Priority(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Term(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63FeeAmount(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64Amount(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Score(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Attempts(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67RatePercent(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68LimitAmount(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69Priority(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Term(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71FeeAmount(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72Amount(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Score(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Attempts(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75RatePercent(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76LimitAmount(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77Priority(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Term(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79FeeAmount(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80Amount(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Score(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Attempts(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83RatePercent(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84LimitAmount(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85Priority(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Term(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87FeeAmount(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88Amount(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Score(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Attempts(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91RatePercent(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92LimitAmount(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93Priority(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Term(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95FeeAmount(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96Amount(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Score(redemption)) {
            problems.add("REDEMP_97");
        }
        return problems;
    }

    /** REDEMP_01: score >= 4. */
    boolean rule1Score(Redemption redemption) {
        return redemption.getScore() >= 4;
    }

    /** REDEMP_02: attempts > 36. */
    boolean rule2Attempts(Redemption redemption) {
        return redemption.getAttempts() > 36;
    }

    /** REDEMP_03: ratePercent >= 1.55. */
    boolean rule3RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.55")) >= 0;
    }

    /** REDEMP_04: limitAmount < 250. */
    boolean rule4LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_05: priority > 22. */
    boolean rule5Priority(Redemption redemption) {
        return redemption.getPriority() > 22;
    }

    /** REDEMP_06: term > 30. */
    boolean rule6Term(Redemption redemption) {
        return redemption.getTerm() > 30;
    }

    /** REDEMP_07: feeAmount > 1000. */
    boolean rule7FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_08: amount > 2500. */
    boolean rule8Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_09: score > 37. */
    boolean rule9Score(Redemption redemption) {
        return redemption.getScore() > 37;
    }

    /** REDEMP_10: attempts >= 20. */
    boolean rule10Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 20;
    }

    /** REDEMP_11: ratePercent < 3.71. */
    boolean rule11RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.71")) < 0;
    }

    /** REDEMP_12: limitAmount >= 250. */
    boolean rule12LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_13: priority > 30. */
    boolean rule13Priority(Redemption redemption) {
        return redemption.getPriority() > 30;
    }

    /** REDEMP_14: term < 39. */
    boolean rule14Term(Redemption redemption) {
        return redemption.getTerm() < 39;
    }

    /** REDEMP_15: feeAmount >= 250. */
    boolean rule15FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_16: amount > 250. */
    boolean rule16Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_17: score > 39. */
    boolean rule17Score(Redemption redemption) {
        return redemption.getScore() > 39;
    }

    /** REDEMP_18: attempts >= 24. */
    boolean rule18Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 24;
    }

    /** REDEMP_19: ratePercent >= 5.5. */
    boolean rule19RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.5")) >= 0;
    }

    /** REDEMP_20: limitAmount < 5000. */
    boolean rule20LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_21: priority < 15. */
    boolean rule21Priority(Redemption redemption) {
        return redemption.getPriority() < 15;
    }

    /** REDEMP_22: term >= 37. */
    boolean rule22Term(Redemption redemption) {
        return redemption.getTerm() >= 37;
    }

    /** REDEMP_23: feeAmount > 250. */
    boolean rule23FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_24: amount < 1000. */
    boolean rule24Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_25: score < 31. */
    boolean rule25Score(Redemption redemption) {
        return redemption.getScore() < 31;
    }

    /** REDEMP_26: attempts >= 4. */
    boolean rule26Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 4;
    }

    /** REDEMP_27: ratePercent >= 12.16. */
    boolean rule27RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("12.16")) >= 0;
    }

    /** REDEMP_28: limitAmount > 500. */
    boolean rule28LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_29: priority < 11. */
    boolean rule29Priority(Redemption redemption) {
        return redemption.getPriority() < 11;
    }

    /** REDEMP_30: term < 40. */
    boolean rule30Term(Redemption redemption) {
        return redemption.getTerm() < 40;
    }

    /** REDEMP_31: feeAmount > 10000. */
    boolean rule31FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_32: amount >= 250. */
    boolean rule32Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_33: score > 8. */
    boolean rule33Score(Redemption redemption) {
        return redemption.getScore() > 8;
    }

    /** REDEMP_34: attempts < 7. */
    boolean rule34Attempts(Redemption redemption) {
        return redemption.getAttempts() < 7;
    }

    /** REDEMP_35: ratePercent >= 23.79. */
    boolean rule35RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("23.79")) >= 0;
    }

    /** REDEMP_36: limitAmount > 5000. */
    boolean rule36LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_37: priority > 9. */
    boolean rule37Priority(Redemption redemption) {
        return redemption.getPriority() > 9;
    }

    /** REDEMP_38: term > 37. */
    boolean rule38Term(Redemption redemption) {
        return redemption.getTerm() > 37;
    }

    /** REDEMP_39: feeAmount >= 2500. */
    boolean rule39FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_40: amount < 1000. */
    boolean rule40Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_41: score >= 7. */
    boolean rule41Score(Redemption redemption) {
        return redemption.getScore() >= 7;
    }

    /** REDEMP_42: attempts >= 9. */
    boolean rule42Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 9;
    }

    /** REDEMP_43: ratePercent >= 12.51. */
    boolean rule43RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("12.51")) >= 0;
    }

    /** REDEMP_44: limitAmount >= 10000. */
    boolean rule44LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_45: priority >= 27. */
    boolean rule45Priority(Redemption redemption) {
        return redemption.getPriority() >= 27;
    }

    /** REDEMP_46: term < 29. */
    boolean rule46Term(Redemption redemption) {
        return redemption.getTerm() < 29;
    }

    /** REDEMP_47: feeAmount >= 5000. */
    boolean rule47FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_48: amount < 2500. */
    boolean rule48Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_49: score < 29. */
    boolean rule49Score(Redemption redemption) {
        return redemption.getScore() < 29;
    }

    /** REDEMP_50: attempts < 29. */
    boolean rule50Attempts(Redemption redemption) {
        return redemption.getAttempts() < 29;
    }

    /** REDEMP_51: ratePercent > 1.36. */
    boolean rule51RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.36")) > 0;
    }

    /** REDEMP_52: limitAmount > 2500. */
    boolean rule52LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_53: priority < 21. */
    boolean rule53Priority(Redemption redemption) {
        return redemption.getPriority() < 21;
    }

    /** REDEMP_54: term >= 21. */
    boolean rule54Term(Redemption redemption) {
        return redemption.getTerm() >= 21;
    }

    /** REDEMP_55: feeAmount >= 25000. */
    boolean rule55FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_56: amount >= 25000. */
    boolean rule56Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_57: score > 16. */
    boolean rule57Score(Redemption redemption) {
        return redemption.getScore() > 16;
    }

    /** REDEMP_58: attempts >= 26. */
    boolean rule58Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 26;
    }

    /** REDEMP_59: ratePercent < 28.96. */
    boolean rule59RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("28.96")) < 0;
    }

    /** REDEMP_60: limitAmount < 25000. */
    boolean rule60LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_61: priority < 34. */
    boolean rule61Priority(Redemption redemption) {
        return redemption.getPriority() < 34;
    }

    /** REDEMP_62: term < 23. */
    boolean rule62Term(Redemption redemption) {
        return redemption.getTerm() < 23;
    }

    /** REDEMP_63: feeAmount >= 5000. */
    boolean rule63FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_64: amount < 2500. */
    boolean rule64Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_65: score >= 17. */
    boolean rule65Score(Redemption redemption) {
        return redemption.getScore() >= 17;
    }

    /** REDEMP_66: attempts >= 2. */
    boolean rule66Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 2;
    }

    /** REDEMP_67: ratePercent >= 4.7. */
    boolean rule67RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.7")) >= 0;
    }

    /** REDEMP_68: limitAmount >= 1000. */
    boolean rule68LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_69: priority < 22. */
    boolean rule69Priority(Redemption redemption) {
        return redemption.getPriority() < 22;
    }

    /** REDEMP_70: term < 36. */
    boolean rule70Term(Redemption redemption) {
        return redemption.getTerm() < 36;
    }

    /** REDEMP_71: feeAmount >= 250. */
    boolean rule71FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_72: amount < 500. */
    boolean rule72Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_73: score >= 18. */
    boolean rule73Score(Redemption redemption) {
        return redemption.getScore() >= 18;
    }

    /** REDEMP_74: attempts < 26. */
    boolean rule74Attempts(Redemption redemption) {
        return redemption.getAttempts() < 26;
    }

    /** REDEMP_75: ratePercent >= 27.42. */
    boolean rule75RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("27.42")) >= 0;
    }

    /** REDEMP_76: limitAmount >= 1000. */
    boolean rule76LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_77: priority >= 34. */
    boolean rule77Priority(Redemption redemption) {
        return redemption.getPriority() >= 34;
    }

    /** REDEMP_78: term >= 15. */
    boolean rule78Term(Redemption redemption) {
        return redemption.getTerm() >= 15;
    }

    /** REDEMP_79: feeAmount < 1000. */
    boolean rule79FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_80: amount >= 5000. */
    boolean rule80Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_81: score > 7. */
    boolean rule81Score(Redemption redemption) {
        return redemption.getScore() > 7;
    }

    /** REDEMP_82: attempts >= 4. */
    boolean rule82Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 4;
    }

    /** REDEMP_83: ratePercent > 13.52. */
    boolean rule83RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("13.52")) > 0;
    }

    /** REDEMP_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_85: priority > 31. */
    boolean rule85Priority(Redemption redemption) {
        return redemption.getPriority() > 31;
    }

    /** REDEMP_86: term >= 20. */
    boolean rule86Term(Redemption redemption) {
        return redemption.getTerm() >= 20;
    }

    /** REDEMP_87: feeAmount >= 10000. */
    boolean rule87FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_88: amount >= 250. */
    boolean rule88Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_89: score > 17. */
    boolean rule89Score(Redemption redemption) {
        return redemption.getScore() > 17;
    }

    /** REDEMP_90: attempts >= 4. */
    boolean rule90Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 4;
    }

    /** REDEMP_91: ratePercent < 15.18. */
    boolean rule91RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("15.18")) < 0;
    }

    /** REDEMP_92: limitAmount < 2500. */
    boolean rule92LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_93: priority > 36. */
    boolean rule93Priority(Redemption redemption) {
        return redemption.getPriority() > 36;
    }

    /** REDEMP_94: term > 40. */
    boolean rule94Term(Redemption redemption) {
        return redemption.getTerm() > 40;
    }

    /** REDEMP_95: feeAmount < 10000. */
    boolean rule95FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_96: amount < 25000. */
    boolean rule96Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_97: score >= 22. */
    boolean rule97Score(Redemption redemption) {
        return redemption.getScore() >= 22;
    }
}
