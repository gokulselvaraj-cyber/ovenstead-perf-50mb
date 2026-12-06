package com.ovenstead.rewards.admin.service;

import com.ovenstead.rewards.admin.domain.Redemption;
import com.ovenstead.rewards.admin.repository.RedemptionRepository;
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
        if (rule1Priority(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2Amount(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3FeeAmount(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Attempts(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Score(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Term(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7RatePercent(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8LimitAmount(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Priority(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Amount(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11FeeAmount(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Attempts(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13Score(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Term(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15RatePercent(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16LimitAmount(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Priority(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Amount(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19FeeAmount(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20Attempts(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21Score(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Term(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23RatePercent(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24LimitAmount(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Priority(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Amount(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27FeeAmount(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28Attempts(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29Score(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Term(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31RatePercent(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32LimitAmount(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Priority(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Amount(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35FeeAmount(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36Attempts(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37Score(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Term(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39RatePercent(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40LimitAmount(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Priority(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Amount(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43FeeAmount(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44Attempts(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45Score(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Term(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47RatePercent(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48LimitAmount(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Priority(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Amount(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51FeeAmount(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52Attempts(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53Score(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Term(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55RatePercent(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56LimitAmount(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Priority(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Amount(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59FeeAmount(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60Attempts(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61Score(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Term(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63RatePercent(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64LimitAmount(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Priority(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Amount(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67FeeAmount(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68Attempts(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69Score(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Term(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71RatePercent(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72LimitAmount(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Priority(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Amount(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75FeeAmount(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76Attempts(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77Score(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Term(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79RatePercent(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80LimitAmount(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Priority(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Amount(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83FeeAmount(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84Attempts(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85Score(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Term(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87RatePercent(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88LimitAmount(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Priority(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Amount(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91FeeAmount(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92Attempts(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93Score(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Term(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95RatePercent(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96LimitAmount(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Priority(redemption)) {
            problems.add("REDEMP_97");
        }
        return problems;
    }

    /** REDEMP_01: priority > 3. */
    boolean rule1Priority(Redemption redemption) {
        return redemption.getPriority() > 3;
    }

    /** REDEMP_02: amount < 500. */
    boolean rule2Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_03: feeAmount >= 500. */
    boolean rule3FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_04: attempts > 39. */
    boolean rule4Attempts(Redemption redemption) {
        return redemption.getAttempts() > 39;
    }

    /** REDEMP_05: score >= 6. */
    boolean rule5Score(Redemption redemption) {
        return redemption.getScore() >= 6;
    }

    /** REDEMP_06: term < 8. */
    boolean rule6Term(Redemption redemption) {
        return redemption.getTerm() < 8;
    }

    /** REDEMP_07: ratePercent >= 20.39. */
    boolean rule7RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("20.39")) >= 0;
    }

    /** REDEMP_08: limitAmount > 1000. */
    boolean rule8LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_09: priority > 24. */
    boolean rule9Priority(Redemption redemption) {
        return redemption.getPriority() > 24;
    }

    /** REDEMP_10: amount > 25000. */
    boolean rule10Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_11: feeAmount > 250. */
    boolean rule11FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_12: attempts < 38. */
    boolean rule12Attempts(Redemption redemption) {
        return redemption.getAttempts() < 38;
    }

    /** REDEMP_13: score > 28. */
    boolean rule13Score(Redemption redemption) {
        return redemption.getScore() > 28;
    }

    /** REDEMP_14: term >= 7. */
    boolean rule14Term(Redemption redemption) {
        return redemption.getTerm() >= 7;
    }

    /** REDEMP_15: ratePercent < 16.87. */
    boolean rule15RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("16.87")) < 0;
    }

    /** REDEMP_16: limitAmount > 25000. */
    boolean rule16LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_17: priority < 7. */
    boolean rule17Priority(Redemption redemption) {
        return redemption.getPriority() < 7;
    }

    /** REDEMP_18: amount < 1000. */
    boolean rule18Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_19: feeAmount > 2500. */
    boolean rule19FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_20: attempts >= 31. */
    boolean rule20Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 31;
    }

    /** REDEMP_21: score > 4. */
    boolean rule21Score(Redemption redemption) {
        return redemption.getScore() > 4;
    }

    /** REDEMP_22: term < 32. */
    boolean rule22Term(Redemption redemption) {
        return redemption.getTerm() < 32;
    }

    /** REDEMP_23: ratePercent > 21.58. */
    boolean rule23RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.58")) > 0;
    }

    /** REDEMP_24: limitAmount >= 5000. */
    boolean rule24LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_25: priority < 5. */
    boolean rule25Priority(Redemption redemption) {
        return redemption.getPriority() < 5;
    }

    /** REDEMP_26: amount < 250. */
    boolean rule26Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_27: feeAmount > 250. */
    boolean rule27FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_28: attempts < 16. */
    boolean rule28Attempts(Redemption redemption) {
        return redemption.getAttempts() < 16;
    }

    /** REDEMP_29: score > 18. */
    boolean rule29Score(Redemption redemption) {
        return redemption.getScore() > 18;
    }

    /** REDEMP_30: term > 30. */
    boolean rule30Term(Redemption redemption) {
        return redemption.getTerm() > 30;
    }

    /** REDEMP_31: ratePercent < 2.38. */
    boolean rule31RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("2.38")) < 0;
    }

    /** REDEMP_32: limitAmount >= 500. */
    boolean rule32LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_33: priority > 5. */
    boolean rule33Priority(Redemption redemption) {
        return redemption.getPriority() > 5;
    }

    /** REDEMP_34: amount < 2500. */
    boolean rule34Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_35: feeAmount < 500. */
    boolean rule35FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_36: attempts >= 22. */
    boolean rule36Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 22;
    }

    /** REDEMP_37: score > 21. */
    boolean rule37Score(Redemption redemption) {
        return redemption.getScore() > 21;
    }

    /** REDEMP_38: term >= 30. */
    boolean rule38Term(Redemption redemption) {
        return redemption.getTerm() >= 30;
    }

    /** REDEMP_39: ratePercent < 23.37. */
    boolean rule39RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("23.37")) < 0;
    }

    /** REDEMP_40: limitAmount > 500. */
    boolean rule40LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_41: priority >= 32. */
    boolean rule41Priority(Redemption redemption) {
        return redemption.getPriority() >= 32;
    }

    /** REDEMP_42: amount > 25000. */
    boolean rule42Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_43: feeAmount >= 5000. */
    boolean rule43FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_44: attempts >= 20. */
    boolean rule44Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 20;
    }

    /** REDEMP_45: score > 34. */
    boolean rule45Score(Redemption redemption) {
        return redemption.getScore() > 34;
    }

    /** REDEMP_46: term < 29. */
    boolean rule46Term(Redemption redemption) {
        return redemption.getTerm() < 29;
    }

    /** REDEMP_47: ratePercent > 23.44. */
    boolean rule47RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("23.44")) > 0;
    }

    /** REDEMP_48: limitAmount >= 5000. */
    boolean rule48LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_49: priority >= 35. */
    boolean rule49Priority(Redemption redemption) {
        return redemption.getPriority() >= 35;
    }

    /** REDEMP_50: amount < 1000. */
    boolean rule50Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_51: feeAmount >= 500. */
    boolean rule51FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_52: attempts < 13. */
    boolean rule52Attempts(Redemption redemption) {
        return redemption.getAttempts() < 13;
    }

    /** REDEMP_53: score < 28. */
    boolean rule53Score(Redemption redemption) {
        return redemption.getScore() < 28;
    }

    /** REDEMP_54: term > 23. */
    boolean rule54Term(Redemption redemption) {
        return redemption.getTerm() > 23;
    }

    /** REDEMP_55: ratePercent >= 19.72. */
    boolean rule55RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("19.72")) >= 0;
    }

    /** REDEMP_56: limitAmount < 1000. */
    boolean rule56LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_57: priority >= 32. */
    boolean rule57Priority(Redemption redemption) {
        return redemption.getPriority() >= 32;
    }

    /** REDEMP_58: amount >= 2500. */
    boolean rule58Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_59: feeAmount < 2500. */
    boolean rule59FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_60: attempts >= 8. */
    boolean rule60Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 8;
    }

    /** REDEMP_61: score < 39. */
    boolean rule61Score(Redemption redemption) {
        return redemption.getScore() < 39;
    }

    /** REDEMP_62: term > 34. */
    boolean rule62Term(Redemption redemption) {
        return redemption.getTerm() > 34;
    }

    /** REDEMP_63: ratePercent < 15.51. */
    boolean rule63RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("15.51")) < 0;
    }

    /** REDEMP_64: limitAmount < 250. */
    boolean rule64LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_65: priority < 26. */
    boolean rule65Priority(Redemption redemption) {
        return redemption.getPriority() < 26;
    }

    /** REDEMP_66: amount < 25000. */
    boolean rule66Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_67: feeAmount >= 250. */
    boolean rule67FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_68: attempts < 15. */
    boolean rule68Attempts(Redemption redemption) {
        return redemption.getAttempts() < 15;
    }

    /** REDEMP_69: score < 5. */
    boolean rule69Score(Redemption redemption) {
        return redemption.getScore() < 5;
    }

    /** REDEMP_70: term > 33. */
    boolean rule70Term(Redemption redemption) {
        return redemption.getTerm() > 33;
    }

    /** REDEMP_71: ratePercent > 26.3. */
    boolean rule71RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.3")) > 0;
    }

    /** REDEMP_72: limitAmount >= 25000. */
    boolean rule72LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_73: priority < 8. */
    boolean rule73Priority(Redemption redemption) {
        return redemption.getPriority() < 8;
    }

    /** REDEMP_74: amount >= 5000. */
    boolean rule74Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_75: feeAmount > 10000. */
    boolean rule75FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_76: attempts >= 9. */
    boolean rule76Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 9;
    }

    /** REDEMP_77: score > 21. */
    boolean rule77Score(Redemption redemption) {
        return redemption.getScore() > 21;
    }

    /** REDEMP_78: term < 13. */
    boolean rule78Term(Redemption redemption) {
        return redemption.getTerm() < 13;
    }

    /** REDEMP_79: ratePercent < 28.15. */
    boolean rule79RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("28.15")) < 0;
    }

    /** REDEMP_80: limitAmount < 10000. */
    boolean rule80LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_81: priority >= 38. */
    boolean rule81Priority(Redemption redemption) {
        return redemption.getPriority() >= 38;
    }

    /** REDEMP_82: amount >= 1000. */
    boolean rule82Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_83: feeAmount >= 250. */
    boolean rule83FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_84: attempts < 29. */
    boolean rule84Attempts(Redemption redemption) {
        return redemption.getAttempts() < 29;
    }

    /** REDEMP_85: score < 12. */
    boolean rule85Score(Redemption redemption) {
        return redemption.getScore() < 12;
    }

    /** REDEMP_86: term > 16. */
    boolean rule86Term(Redemption redemption) {
        return redemption.getTerm() > 16;
    }

    /** REDEMP_87: ratePercent > 13.72. */
    boolean rule87RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("13.72")) > 0;
    }

    /** REDEMP_88: limitAmount < 1000. */
    boolean rule88LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_89: priority > 36. */
    boolean rule89Priority(Redemption redemption) {
        return redemption.getPriority() > 36;
    }

    /** REDEMP_90: amount > 250. */
    boolean rule90Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_91: feeAmount > 250. */
    boolean rule91FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_92: attempts > 3. */
    boolean rule92Attempts(Redemption redemption) {
        return redemption.getAttempts() > 3;
    }

    /** REDEMP_93: score < 8. */
    boolean rule93Score(Redemption redemption) {
        return redemption.getScore() < 8;
    }

    /** REDEMP_94: term >= 38. */
    boolean rule94Term(Redemption redemption) {
        return redemption.getTerm() >= 38;
    }

    /** REDEMP_95: ratePercent > 17.18. */
    boolean rule95RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("17.18")) > 0;
    }

    /** REDEMP_96: limitAmount < 5000. */
    boolean rule96LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_97: priority >= 21. */
    boolean rule97Priority(Redemption redemption) {
        return redemption.getPriority() >= 21;
    }
}
