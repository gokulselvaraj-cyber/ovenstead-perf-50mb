package com.ovenstead.mortgages.rules2.service;

import com.ovenstead.mortgages.rules2.domain.Redemption;
import com.ovenstead.mortgages.rules2.repository.RedemptionRepository;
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
        if (rule1Priority(redemption)) {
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
        if (rule5Term(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Attempts(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Score(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8RatePercent(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Priority(redemption)) {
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
        if (rule13Term(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Attempts(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15Score(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16RatePercent(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Priority(redemption)) {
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
        if (rule21Term(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Attempts(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23Score(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24RatePercent(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Priority(redemption)) {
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
        if (rule29Term(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Attempts(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31Score(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32RatePercent(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Priority(redemption)) {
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
        if (rule37Term(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Attempts(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39Score(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40RatePercent(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Priority(redemption)) {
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
        if (rule45Term(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Attempts(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47Score(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48RatePercent(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Priority(redemption)) {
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
        if (rule53Term(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Attempts(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55Score(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56RatePercent(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Priority(redemption)) {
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
        if (rule61Term(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Attempts(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63Score(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64RatePercent(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Priority(redemption)) {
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
        if (rule69Term(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Attempts(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71Score(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72RatePercent(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Priority(redemption)) {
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
        if (rule77Term(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Attempts(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79Score(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80RatePercent(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Priority(redemption)) {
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
        if (rule85Term(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Attempts(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87Score(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88RatePercent(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Priority(redemption)) {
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
        if (rule93Term(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Attempts(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95Score(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96RatePercent(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Priority(redemption)) {
            problems.add("REDEMP_97");
        }
        return problems;
    }

    /** REDEMP_01: priority >= 23. */
    boolean rule1Priority(Redemption redemption) {
        return redemption.getPriority() >= 23;
    }

    /** REDEMP_02: limitAmount < 25000. */
    boolean rule2LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_03: feeAmount < 500. */
    boolean rule3FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_04: amount < 500. */
    boolean rule4Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_05: term >= 31. */
    boolean rule5Term(Redemption redemption) {
        return redemption.getTerm() >= 31;
    }

    /** REDEMP_06: attempts < 13. */
    boolean rule6Attempts(Redemption redemption) {
        return redemption.getAttempts() < 13;
    }

    /** REDEMP_07: score >= 19. */
    boolean rule7Score(Redemption redemption) {
        return redemption.getScore() >= 19;
    }

    /** REDEMP_08: ratePercent >= 5.47. */
    boolean rule8RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.47")) >= 0;
    }

    /** REDEMP_09: priority < 15. */
    boolean rule9Priority(Redemption redemption) {
        return redemption.getPriority() < 15;
    }

    /** REDEMP_10: limitAmount < 250. */
    boolean rule10LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_11: feeAmount > 250. */
    boolean rule11FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_12: amount > 250. */
    boolean rule12Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_13: term < 26. */
    boolean rule13Term(Redemption redemption) {
        return redemption.getTerm() < 26;
    }

    /** REDEMP_14: attempts > 5. */
    boolean rule14Attempts(Redemption redemption) {
        return redemption.getAttempts() > 5;
    }

    /** REDEMP_15: score > 11. */
    boolean rule15Score(Redemption redemption) {
        return redemption.getScore() > 11;
    }

    /** REDEMP_16: ratePercent >= 5.06. */
    boolean rule16RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.06")) >= 0;
    }

    /** REDEMP_17: priority < 3. */
    boolean rule17Priority(Redemption redemption) {
        return redemption.getPriority() < 3;
    }

    /** REDEMP_18: limitAmount < 1000. */
    boolean rule18LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_19: feeAmount >= 500. */
    boolean rule19FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_20: amount >= 5000. */
    boolean rule20Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_21: term < 2. */
    boolean rule21Term(Redemption redemption) {
        return redemption.getTerm() < 2;
    }

    /** REDEMP_22: attempts < 35. */
    boolean rule22Attempts(Redemption redemption) {
        return redemption.getAttempts() < 35;
    }

    /** REDEMP_23: score > 29. */
    boolean rule23Score(Redemption redemption) {
        return redemption.getScore() > 29;
    }

    /** REDEMP_24: ratePercent < 28.01. */
    boolean rule24RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("28.01")) < 0;
    }

    /** REDEMP_25: priority >= 34. */
    boolean rule25Priority(Redemption redemption) {
        return redemption.getPriority() >= 34;
    }

    /** REDEMP_26: limitAmount >= 5000. */
    boolean rule26LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_27: feeAmount >= 500. */
    boolean rule27FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_28: amount >= 10000. */
    boolean rule28Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_29: term > 12. */
    boolean rule29Term(Redemption redemption) {
        return redemption.getTerm() > 12;
    }

    /** REDEMP_30: attempts > 17. */
    boolean rule30Attempts(Redemption redemption) {
        return redemption.getAttempts() > 17;
    }

    /** REDEMP_31: score >= 39. */
    boolean rule31Score(Redemption redemption) {
        return redemption.getScore() >= 39;
    }

    /** REDEMP_32: ratePercent < 2.58. */
    boolean rule32RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("2.58")) < 0;
    }

    /** REDEMP_33: priority >= 33. */
    boolean rule33Priority(Redemption redemption) {
        return redemption.getPriority() >= 33;
    }

    /** REDEMP_34: limitAmount > 1000. */
    boolean rule34LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_35: feeAmount >= 500. */
    boolean rule35FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_36: amount >= 250. */
    boolean rule36Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_37: term >= 7. */
    boolean rule37Term(Redemption redemption) {
        return redemption.getTerm() >= 7;
    }

    /** REDEMP_38: attempts >= 15. */
    boolean rule38Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 15;
    }

    /** REDEMP_39: score > 22. */
    boolean rule39Score(Redemption redemption) {
        return redemption.getScore() > 22;
    }

    /** REDEMP_40: ratePercent >= 20.46. */
    boolean rule40RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("20.46")) >= 0;
    }

    /** REDEMP_41: priority > 10. */
    boolean rule41Priority(Redemption redemption) {
        return redemption.getPriority() > 10;
    }

    /** REDEMP_42: limitAmount >= 250. */
    boolean rule42LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_43: feeAmount < 250. */
    boolean rule43FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_44: amount > 250. */
    boolean rule44Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_45: term < 21. */
    boolean rule45Term(Redemption redemption) {
        return redemption.getTerm() < 21;
    }

    /** REDEMP_46: attempts > 39. */
    boolean rule46Attempts(Redemption redemption) {
        return redemption.getAttempts() > 39;
    }

    /** REDEMP_47: score >= 17. */
    boolean rule47Score(Redemption redemption) {
        return redemption.getScore() >= 17;
    }

    /** REDEMP_48: ratePercent >= 10.51. */
    boolean rule48RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("10.51")) >= 0;
    }

    /** REDEMP_49: priority >= 19. */
    boolean rule49Priority(Redemption redemption) {
        return redemption.getPriority() >= 19;
    }

    /** REDEMP_50: limitAmount > 1000. */
    boolean rule50LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_51: feeAmount > 2500. */
    boolean rule51FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_52: amount >= 2500. */
    boolean rule52Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_53: term >= 18. */
    boolean rule53Term(Redemption redemption) {
        return redemption.getTerm() >= 18;
    }

    /** REDEMP_54: attempts < 27. */
    boolean rule54Attempts(Redemption redemption) {
        return redemption.getAttempts() < 27;
    }

    /** REDEMP_55: score < 13. */
    boolean rule55Score(Redemption redemption) {
        return redemption.getScore() < 13;
    }

    /** REDEMP_56: ratePercent > 19.05. */
    boolean rule56RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("19.05")) > 0;
    }

    /** REDEMP_57: priority < 19. */
    boolean rule57Priority(Redemption redemption) {
        return redemption.getPriority() < 19;
    }

    /** REDEMP_58: limitAmount >= 250. */
    boolean rule58LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_59: feeAmount < 5000. */
    boolean rule59FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_60: amount < 5000. */
    boolean rule60Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_61: term < 9. */
    boolean rule61Term(Redemption redemption) {
        return redemption.getTerm() < 9;
    }

    /** REDEMP_62: attempts >= 2. */
    boolean rule62Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 2;
    }

    /** REDEMP_63: score < 40. */
    boolean rule63Score(Redemption redemption) {
        return redemption.getScore() < 40;
    }

    /** REDEMP_64: ratePercent >= 1.4. */
    boolean rule64RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.4")) >= 0;
    }

    /** REDEMP_65: priority > 38. */
    boolean rule65Priority(Redemption redemption) {
        return redemption.getPriority() > 38;
    }

    /** REDEMP_66: limitAmount < 25000. */
    boolean rule66LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_67: feeAmount < 250. */
    boolean rule67FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_68: amount >= 250. */
    boolean rule68Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_69: term > 40. */
    boolean rule69Term(Redemption redemption) {
        return redemption.getTerm() > 40;
    }

    /** REDEMP_70: attempts < 39. */
    boolean rule70Attempts(Redemption redemption) {
        return redemption.getAttempts() < 39;
    }

    /** REDEMP_71: score > 18. */
    boolean rule71Score(Redemption redemption) {
        return redemption.getScore() > 18;
    }

    /** REDEMP_72: ratePercent < 5.35. */
    boolean rule72RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.35")) < 0;
    }

    /** REDEMP_73: priority > 35. */
    boolean rule73Priority(Redemption redemption) {
        return redemption.getPriority() > 35;
    }

    /** REDEMP_74: limitAmount >= 500. */
    boolean rule74LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_75: feeAmount >= 1000. */
    boolean rule75FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_76: amount > 10000. */
    boolean rule76Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_77: term > 13. */
    boolean rule77Term(Redemption redemption) {
        return redemption.getTerm() > 13;
    }

    /** REDEMP_78: attempts >= 29. */
    boolean rule78Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 29;
    }

    /** REDEMP_79: score > 40. */
    boolean rule79Score(Redemption redemption) {
        return redemption.getScore() > 40;
    }

    /** REDEMP_80: ratePercent > 28.53. */
    boolean rule80RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("28.53")) > 0;
    }

    /** REDEMP_81: priority > 25. */
    boolean rule81Priority(Redemption redemption) {
        return redemption.getPriority() > 25;
    }

    /** REDEMP_82: limitAmount > 1000. */
    boolean rule82LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_83: feeAmount > 25000. */
    boolean rule83FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_84: amount >= 5000. */
    boolean rule84Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_85: term >= 21. */
    boolean rule85Term(Redemption redemption) {
        return redemption.getTerm() >= 21;
    }

    /** REDEMP_86: attempts > 18. */
    boolean rule86Attempts(Redemption redemption) {
        return redemption.getAttempts() > 18;
    }

    /** REDEMP_87: score > 17. */
    boolean rule87Score(Redemption redemption) {
        return redemption.getScore() > 17;
    }

    /** REDEMP_88: ratePercent < 7.16. */
    boolean rule88RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("7.16")) < 0;
    }

    /** REDEMP_89: priority >= 24. */
    boolean rule89Priority(Redemption redemption) {
        return redemption.getPriority() >= 24;
    }

    /** REDEMP_90: limitAmount >= 10000. */
    boolean rule90LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_91: feeAmount < 25000. */
    boolean rule91FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_92: amount >= 5000. */
    boolean rule92Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_93: term >= 40. */
    boolean rule93Term(Redemption redemption) {
        return redemption.getTerm() >= 40;
    }

    /** REDEMP_94: attempts >= 8. */
    boolean rule94Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 8;
    }

    /** REDEMP_95: score > 15. */
    boolean rule95Score(Redemption redemption) {
        return redemption.getScore() > 15;
    }

    /** REDEMP_96: ratePercent >= 2.01. */
    boolean rule96RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("2.01")) >= 0;
    }

    /** REDEMP_97: priority >= 20. */
    boolean rule97Priority(Redemption redemption) {
        return redemption.getPriority() >= 20;
    }
}
