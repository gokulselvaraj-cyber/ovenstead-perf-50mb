package com.ovenstead.mortgages.core.service;

import com.ovenstead.mortgages.core.domain.Redemption;
import com.ovenstead.mortgages.core.repository.RedemptionRepository;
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
        if (rule2Priority(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3FeeAmount(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Score(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Term(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6RatePercent(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Amount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8LimitAmount(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Attempts(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Priority(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11FeeAmount(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Score(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13Term(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14RatePercent(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15Amount(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16LimitAmount(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Attempts(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Priority(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19FeeAmount(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20Score(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21Term(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22RatePercent(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23Amount(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24LimitAmount(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Attempts(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Priority(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27FeeAmount(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28Score(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29Term(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30RatePercent(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31Amount(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32LimitAmount(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Attempts(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Priority(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35FeeAmount(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36Score(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37Term(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38RatePercent(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39Amount(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40LimitAmount(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Attempts(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Priority(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43FeeAmount(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44Score(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45Term(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46RatePercent(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47Amount(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48LimitAmount(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Attempts(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Priority(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51FeeAmount(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52Score(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53Term(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54RatePercent(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55Amount(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56LimitAmount(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Attempts(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Priority(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59FeeAmount(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60Score(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61Term(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62RatePercent(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63Amount(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64LimitAmount(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Attempts(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Priority(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67FeeAmount(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68Score(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69Term(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70RatePercent(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71Amount(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72LimitAmount(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Attempts(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Priority(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75FeeAmount(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76Score(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77Term(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78RatePercent(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79Amount(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80LimitAmount(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Attempts(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Priority(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83FeeAmount(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84Score(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85Term(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86RatePercent(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87Amount(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88LimitAmount(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Attempts(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Priority(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91FeeAmount(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92Score(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93Term(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94RatePercent(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95Amount(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96LimitAmount(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Attempts(redemption)) {
            problems.add("REDEMP_97");
        }
        if (rule98Priority(redemption)) {
            problems.add("REDEMP_98");
        }
        return problems;
    }

    /** REDEMP_01: attempts >= 32. */
    boolean rule1Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 32;
    }

    /** REDEMP_02: priority > 35. */
    boolean rule2Priority(Redemption redemption) {
        return redemption.getPriority() > 35;
    }

    /** REDEMP_03: feeAmount > 10000. */
    boolean rule3FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_04: score >= 14. */
    boolean rule4Score(Redemption redemption) {
        return redemption.getScore() >= 14;
    }

    /** REDEMP_05: term > 32. */
    boolean rule5Term(Redemption redemption) {
        return redemption.getTerm() > 32;
    }

    /** REDEMP_06: ratePercent > 21.71. */
    boolean rule6RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.71")) > 0;
    }

    /** REDEMP_07: amount < 250. */
    boolean rule7Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_08: limitAmount >= 5000. */
    boolean rule8LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_09: attempts < 34. */
    boolean rule9Attempts(Redemption redemption) {
        return redemption.getAttempts() < 34;
    }

    /** REDEMP_10: priority >= 22. */
    boolean rule10Priority(Redemption redemption) {
        return redemption.getPriority() >= 22;
    }

    /** REDEMP_11: feeAmount > 1000. */
    boolean rule11FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_12: score < 4. */
    boolean rule12Score(Redemption redemption) {
        return redemption.getScore() < 4;
    }

    /** REDEMP_13: term < 6. */
    boolean rule13Term(Redemption redemption) {
        return redemption.getTerm() < 6;
    }

    /** REDEMP_14: ratePercent < 9.06. */
    boolean rule14RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("9.06")) < 0;
    }

    /** REDEMP_15: amount >= 500. */
    boolean rule15Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_16: limitAmount < 25000. */
    boolean rule16LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_17: attempts >= 35. */
    boolean rule17Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 35;
    }

    /** REDEMP_18: priority >= 33. */
    boolean rule18Priority(Redemption redemption) {
        return redemption.getPriority() >= 33;
    }

    /** REDEMP_19: feeAmount > 5000. */
    boolean rule19FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_20: score >= 28. */
    boolean rule20Score(Redemption redemption) {
        return redemption.getScore() >= 28;
    }

    /** REDEMP_21: term >= 12. */
    boolean rule21Term(Redemption redemption) {
        return redemption.getTerm() >= 12;
    }

    /** REDEMP_22: ratePercent < 5.49. */
    boolean rule22RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.49")) < 0;
    }

    /** REDEMP_23: amount > 10000. */
    boolean rule23Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_24: limitAmount >= 500. */
    boolean rule24LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_25: attempts >= 32. */
    boolean rule25Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 32;
    }

    /** REDEMP_26: priority >= 30. */
    boolean rule26Priority(Redemption redemption) {
        return redemption.getPriority() >= 30;
    }

    /** REDEMP_27: feeAmount < 500. */
    boolean rule27FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_28: score >= 13. */
    boolean rule28Score(Redemption redemption) {
        return redemption.getScore() >= 13;
    }

    /** REDEMP_29: term >= 23. */
    boolean rule29Term(Redemption redemption) {
        return redemption.getTerm() >= 23;
    }

    /** REDEMP_30: ratePercent > 14.91. */
    boolean rule30RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("14.91")) > 0;
    }

    /** REDEMP_31: amount > 25000. */
    boolean rule31Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_32: limitAmount > 250. */
    boolean rule32LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_33: attempts >= 37. */
    boolean rule33Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 37;
    }

    /** REDEMP_34: priority >= 39. */
    boolean rule34Priority(Redemption redemption) {
        return redemption.getPriority() >= 39;
    }

    /** REDEMP_35: feeAmount < 25000. */
    boolean rule35FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_36: score >= 31. */
    boolean rule36Score(Redemption redemption) {
        return redemption.getScore() >= 31;
    }

    /** REDEMP_37: term < 8. */
    boolean rule37Term(Redemption redemption) {
        return redemption.getTerm() < 8;
    }

    /** REDEMP_38: ratePercent < 2.51. */
    boolean rule38RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("2.51")) < 0;
    }

    /** REDEMP_39: amount < 2500. */
    boolean rule39Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_40: limitAmount < 25000. */
    boolean rule40LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_41: attempts < 22. */
    boolean rule41Attempts(Redemption redemption) {
        return redemption.getAttempts() < 22;
    }

    /** REDEMP_42: priority < 5. */
    boolean rule42Priority(Redemption redemption) {
        return redemption.getPriority() < 5;
    }

    /** REDEMP_43: feeAmount >= 1000. */
    boolean rule43FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_44: score < 5. */
    boolean rule44Score(Redemption redemption) {
        return redemption.getScore() < 5;
    }

    /** REDEMP_45: term > 11. */
    boolean rule45Term(Redemption redemption) {
        return redemption.getTerm() > 11;
    }

    /** REDEMP_46: ratePercent < 5.16. */
    boolean rule46RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.16")) < 0;
    }

    /** REDEMP_47: amount < 500. */
    boolean rule47Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_48: limitAmount > 250. */
    boolean rule48LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_49: attempts < 34. */
    boolean rule49Attempts(Redemption redemption) {
        return redemption.getAttempts() < 34;
    }

    /** REDEMP_50: priority >= 23. */
    boolean rule50Priority(Redemption redemption) {
        return redemption.getPriority() >= 23;
    }

    /** REDEMP_51: feeAmount > 1000. */
    boolean rule51FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_52: score > 6. */
    boolean rule52Score(Redemption redemption) {
        return redemption.getScore() > 6;
    }

    /** REDEMP_53: term >= 10. */
    boolean rule53Term(Redemption redemption) {
        return redemption.getTerm() >= 10;
    }

    /** REDEMP_54: ratePercent < 3.55. */
    boolean rule54RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.55")) < 0;
    }

    /** REDEMP_55: amount < 5000. */
    boolean rule55Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_56: limitAmount > 10000. */
    boolean rule56LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_57: attempts < 31. */
    boolean rule57Attempts(Redemption redemption) {
        return redemption.getAttempts() < 31;
    }

    /** REDEMP_58: priority < 26. */
    boolean rule58Priority(Redemption redemption) {
        return redemption.getPriority() < 26;
    }

    /** REDEMP_59: feeAmount < 1000. */
    boolean rule59FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_60: score >= 29. */
    boolean rule60Score(Redemption redemption) {
        return redemption.getScore() >= 29;
    }

    /** REDEMP_61: term > 21. */
    boolean rule61Term(Redemption redemption) {
        return redemption.getTerm() > 21;
    }

    /** REDEMP_62: ratePercent >= 0.69. */
    boolean rule62RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("0.69")) >= 0;
    }

    /** REDEMP_63: amount >= 2500. */
    boolean rule63Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_64: limitAmount < 25000. */
    boolean rule64LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_65: attempts > 7. */
    boolean rule65Attempts(Redemption redemption) {
        return redemption.getAttempts() > 7;
    }

    /** REDEMP_66: priority >= 21. */
    boolean rule66Priority(Redemption redemption) {
        return redemption.getPriority() >= 21;
    }

    /** REDEMP_67: feeAmount < 1000. */
    boolean rule67FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_68: score >= 30. */
    boolean rule68Score(Redemption redemption) {
        return redemption.getScore() >= 30;
    }

    /** REDEMP_69: term > 37. */
    boolean rule69Term(Redemption redemption) {
        return redemption.getTerm() > 37;
    }

    /** REDEMP_70: ratePercent > 12.8. */
    boolean rule70RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("12.8")) > 0;
    }

    /** REDEMP_71: amount >= 5000. */
    boolean rule71Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_72: limitAmount >= 250. */
    boolean rule72LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_73: attempts >= 14. */
    boolean rule73Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 14;
    }

    /** REDEMP_74: priority >= 14. */
    boolean rule74Priority(Redemption redemption) {
        return redemption.getPriority() >= 14;
    }

    /** REDEMP_75: feeAmount < 10000. */
    boolean rule75FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_76: score >= 28. */
    boolean rule76Score(Redemption redemption) {
        return redemption.getScore() >= 28;
    }

    /** REDEMP_77: term < 6. */
    boolean rule77Term(Redemption redemption) {
        return redemption.getTerm() < 6;
    }

    /** REDEMP_78: ratePercent < 8.45. */
    boolean rule78RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.45")) < 0;
    }

    /** REDEMP_79: amount >= 1000. */
    boolean rule79Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_80: limitAmount < 250. */
    boolean rule80LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_81: attempts >= 40. */
    boolean rule81Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 40;
    }

    /** REDEMP_82: priority < 6. */
    boolean rule82Priority(Redemption redemption) {
        return redemption.getPriority() < 6;
    }

    /** REDEMP_83: feeAmount >= 250. */
    boolean rule83FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_84: score >= 19. */
    boolean rule84Score(Redemption redemption) {
        return redemption.getScore() >= 19;
    }

    /** REDEMP_85: term >= 20. */
    boolean rule85Term(Redemption redemption) {
        return redemption.getTerm() >= 20;
    }

    /** REDEMP_86: ratePercent > 6.96. */
    boolean rule86RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("6.96")) > 0;
    }

    /** REDEMP_87: amount >= 1000. */
    boolean rule87Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_88: limitAmount < 10000. */
    boolean rule88LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_89: attempts < 38. */
    boolean rule89Attempts(Redemption redemption) {
        return redemption.getAttempts() < 38;
    }

    /** REDEMP_90: priority > 13. */
    boolean rule90Priority(Redemption redemption) {
        return redemption.getPriority() > 13;
    }

    /** REDEMP_91: feeAmount > 250. */
    boolean rule91FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_92: score > 25. */
    boolean rule92Score(Redemption redemption) {
        return redemption.getScore() > 25;
    }

    /** REDEMP_93: term > 35. */
    boolean rule93Term(Redemption redemption) {
        return redemption.getTerm() > 35;
    }

    /** REDEMP_94: ratePercent < 14.52. */
    boolean rule94RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("14.52")) < 0;
    }

    /** REDEMP_95: amount < 250. */
    boolean rule95Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_96: limitAmount < 5000. */
    boolean rule96LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_97: attempts > 37. */
    boolean rule97Attempts(Redemption redemption) {
        return redemption.getAttempts() > 37;
    }

    /** REDEMP_98: priority > 11. */
    boolean rule98Priority(Redemption redemption) {
        return redemption.getPriority() > 11;
    }
}
