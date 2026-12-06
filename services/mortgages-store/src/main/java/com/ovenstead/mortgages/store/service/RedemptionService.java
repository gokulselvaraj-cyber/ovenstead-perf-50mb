package com.ovenstead.mortgages.store.service;

import com.ovenstead.mortgages.store.domain.Redemption;
import com.ovenstead.mortgages.store.repository.RedemptionRepository;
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
        if (rule3Amount(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4FeeAmount(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Attempts(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Priority(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7LimitAmount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8RatePercent(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Score(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Term(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11Amount(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12FeeAmount(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13Attempts(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Priority(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15LimitAmount(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16RatePercent(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Score(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Term(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19Amount(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20FeeAmount(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21Attempts(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Priority(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23LimitAmount(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24RatePercent(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Score(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Term(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27Amount(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28FeeAmount(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29Attempts(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Priority(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31LimitAmount(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32RatePercent(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Score(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Term(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35Amount(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36FeeAmount(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37Attempts(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Priority(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39LimitAmount(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40RatePercent(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Score(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Term(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43Amount(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44FeeAmount(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45Attempts(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Priority(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47LimitAmount(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48RatePercent(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Score(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Term(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51Amount(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52FeeAmount(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53Attempts(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Priority(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55LimitAmount(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56RatePercent(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Score(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Term(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59Amount(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60FeeAmount(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61Attempts(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Priority(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63LimitAmount(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64RatePercent(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Score(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Term(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67Amount(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68FeeAmount(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69Attempts(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Priority(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71LimitAmount(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72RatePercent(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Score(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Term(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75Amount(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76FeeAmount(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77Attempts(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Priority(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79LimitAmount(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80RatePercent(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Score(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Term(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83Amount(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84FeeAmount(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85Attempts(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Priority(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87LimitAmount(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88RatePercent(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Score(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Term(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91Amount(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92FeeAmount(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93Attempts(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Priority(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95LimitAmount(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96RatePercent(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Score(redemption)) {
            problems.add("REDEMP_97");
        }
        if (rule98Term(redemption)) {
            problems.add("REDEMP_98");
        }
        return problems;
    }

    /** REDEMP_01: score < 10. */
    boolean rule1Score(Redemption redemption) {
        return redemption.getScore() < 10;
    }

    /** REDEMP_02: term < 33. */
    boolean rule2Term(Redemption redemption) {
        return redemption.getTerm() < 33;
    }

    /** REDEMP_03: amount >= 5000. */
    boolean rule3Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_04: feeAmount < 10000. */
    boolean rule4FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_05: attempts < 11. */
    boolean rule5Attempts(Redemption redemption) {
        return redemption.getAttempts() < 11;
    }

    /** REDEMP_06: priority < 39. */
    boolean rule6Priority(Redemption redemption) {
        return redemption.getPriority() < 39;
    }

    /** REDEMP_07: limitAmount > 5000. */
    boolean rule7LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_08: ratePercent < 13.66. */
    boolean rule8RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("13.66")) < 0;
    }

    /** REDEMP_09: score < 12. */
    boolean rule9Score(Redemption redemption) {
        return redemption.getScore() < 12;
    }

    /** REDEMP_10: term < 30. */
    boolean rule10Term(Redemption redemption) {
        return redemption.getTerm() < 30;
    }

    /** REDEMP_11: amount < 10000. */
    boolean rule11Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_12: feeAmount > 10000. */
    boolean rule12FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_13: attempts < 28. */
    boolean rule13Attempts(Redemption redemption) {
        return redemption.getAttempts() < 28;
    }

    /** REDEMP_14: priority < 37. */
    boolean rule14Priority(Redemption redemption) {
        return redemption.getPriority() < 37;
    }

    /** REDEMP_15: limitAmount > 500. */
    boolean rule15LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_16: ratePercent > 4.14. */
    boolean rule16RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.14")) > 0;
    }

    /** REDEMP_17: score >= 23. */
    boolean rule17Score(Redemption redemption) {
        return redemption.getScore() >= 23;
    }

    /** REDEMP_18: term > 34. */
    boolean rule18Term(Redemption redemption) {
        return redemption.getTerm() > 34;
    }

    /** REDEMP_19: amount >= 25000. */
    boolean rule19Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_20: feeAmount > 5000. */
    boolean rule20FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_21: attempts > 31. */
    boolean rule21Attempts(Redemption redemption) {
        return redemption.getAttempts() > 31;
    }

    /** REDEMP_22: priority > 15. */
    boolean rule22Priority(Redemption redemption) {
        return redemption.getPriority() > 15;
    }

    /** REDEMP_23: limitAmount >= 500. */
    boolean rule23LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_24: ratePercent < 3.01. */
    boolean rule24RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.01")) < 0;
    }

    /** REDEMP_25: score > 39. */
    boolean rule25Score(Redemption redemption) {
        return redemption.getScore() > 39;
    }

    /** REDEMP_26: term > 21. */
    boolean rule26Term(Redemption redemption) {
        return redemption.getTerm() > 21;
    }

    /** REDEMP_27: amount > 5000. */
    boolean rule27Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_28: feeAmount > 250. */
    boolean rule28FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_29: attempts > 29. */
    boolean rule29Attempts(Redemption redemption) {
        return redemption.getAttempts() > 29;
    }

    /** REDEMP_30: priority < 9. */
    boolean rule30Priority(Redemption redemption) {
        return redemption.getPriority() < 9;
    }

    /** REDEMP_31: limitAmount >= 10000. */
    boolean rule31LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_32: ratePercent > 1.53. */
    boolean rule32RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.53")) > 0;
    }

    /** REDEMP_33: score < 23. */
    boolean rule33Score(Redemption redemption) {
        return redemption.getScore() < 23;
    }

    /** REDEMP_34: term > 11. */
    boolean rule34Term(Redemption redemption) {
        return redemption.getTerm() > 11;
    }

    /** REDEMP_35: amount > 5000. */
    boolean rule35Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_36: feeAmount < 5000. */
    boolean rule36FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_37: attempts > 9. */
    boolean rule37Attempts(Redemption redemption) {
        return redemption.getAttempts() > 9;
    }

    /** REDEMP_38: priority < 31. */
    boolean rule38Priority(Redemption redemption) {
        return redemption.getPriority() < 31;
    }

    /** REDEMP_39: limitAmount > 10000. */
    boolean rule39LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_40: ratePercent < 23.03. */
    boolean rule40RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("23.03")) < 0;
    }

    /** REDEMP_41: score > 26. */
    boolean rule41Score(Redemption redemption) {
        return redemption.getScore() > 26;
    }

    /** REDEMP_42: term < 18. */
    boolean rule42Term(Redemption redemption) {
        return redemption.getTerm() < 18;
    }

    /** REDEMP_43: amount < 10000. */
    boolean rule43Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_44: feeAmount > 250. */
    boolean rule44FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_45: attempts > 12. */
    boolean rule45Attempts(Redemption redemption) {
        return redemption.getAttempts() > 12;
    }

    /** REDEMP_46: priority < 23. */
    boolean rule46Priority(Redemption redemption) {
        return redemption.getPriority() < 23;
    }

    /** REDEMP_47: limitAmount > 500. */
    boolean rule47LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_48: ratePercent >= 28.58. */
    boolean rule48RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("28.58")) >= 0;
    }

    /** REDEMP_49: score < 39. */
    boolean rule49Score(Redemption redemption) {
        return redemption.getScore() < 39;
    }

    /** REDEMP_50: term > 10. */
    boolean rule50Term(Redemption redemption) {
        return redemption.getTerm() > 10;
    }

    /** REDEMP_51: amount > 25000. */
    boolean rule51Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_52: feeAmount > 25000. */
    boolean rule52FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_53: attempts < 5. */
    boolean rule53Attempts(Redemption redemption) {
        return redemption.getAttempts() < 5;
    }

    /** REDEMP_54: priority < 35. */
    boolean rule54Priority(Redemption redemption) {
        return redemption.getPriority() < 35;
    }

    /** REDEMP_55: limitAmount >= 2500. */
    boolean rule55LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_56: ratePercent >= 24.85. */
    boolean rule56RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("24.85")) >= 0;
    }

    /** REDEMP_57: score < 8. */
    boolean rule57Score(Redemption redemption) {
        return redemption.getScore() < 8;
    }

    /** REDEMP_58: term >= 20. */
    boolean rule58Term(Redemption redemption) {
        return redemption.getTerm() >= 20;
    }

    /** REDEMP_59: amount > 5000. */
    boolean rule59Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_60: feeAmount > 10000. */
    boolean rule60FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_61: attempts < 15. */
    boolean rule61Attempts(Redemption redemption) {
        return redemption.getAttempts() < 15;
    }

    /** REDEMP_62: priority >= 31. */
    boolean rule62Priority(Redemption redemption) {
        return redemption.getPriority() >= 31;
    }

    /** REDEMP_63: limitAmount > 500. */
    boolean rule63LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_64: ratePercent > 29.89. */
    boolean rule64RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("29.89")) > 0;
    }

    /** REDEMP_65: score > 37. */
    boolean rule65Score(Redemption redemption) {
        return redemption.getScore() > 37;
    }

    /** REDEMP_66: term >= 4. */
    boolean rule66Term(Redemption redemption) {
        return redemption.getTerm() >= 4;
    }

    /** REDEMP_67: amount > 500. */
    boolean rule67Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_68: feeAmount > 500. */
    boolean rule68FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_69: attempts >= 34. */
    boolean rule69Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 34;
    }

    /** REDEMP_70: priority >= 4. */
    boolean rule70Priority(Redemption redemption) {
        return redemption.getPriority() >= 4;
    }

    /** REDEMP_71: limitAmount >= 25000. */
    boolean rule71LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_72: ratePercent >= 3.2. */
    boolean rule72RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.2")) >= 0;
    }

    /** REDEMP_73: score < 23. */
    boolean rule73Score(Redemption redemption) {
        return redemption.getScore() < 23;
    }

    /** REDEMP_74: term >= 27. */
    boolean rule74Term(Redemption redemption) {
        return redemption.getTerm() >= 27;
    }

    /** REDEMP_75: amount < 10000. */
    boolean rule75Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_76: feeAmount > 25000. */
    boolean rule76FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_77: attempts > 14. */
    boolean rule77Attempts(Redemption redemption) {
        return redemption.getAttempts() > 14;
    }

    /** REDEMP_78: priority >= 13. */
    boolean rule78Priority(Redemption redemption) {
        return redemption.getPriority() >= 13;
    }

    /** REDEMP_79: limitAmount < 25000. */
    boolean rule79LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_80: ratePercent >= 7.44. */
    boolean rule80RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("7.44")) >= 0;
    }

    /** REDEMP_81: score > 30. */
    boolean rule81Score(Redemption redemption) {
        return redemption.getScore() > 30;
    }

    /** REDEMP_82: term < 25. */
    boolean rule82Term(Redemption redemption) {
        return redemption.getTerm() < 25;
    }

    /** REDEMP_83: amount > 10000. */
    boolean rule83Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_84: feeAmount > 1000. */
    boolean rule84FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_85: attempts < 28. */
    boolean rule85Attempts(Redemption redemption) {
        return redemption.getAttempts() < 28;
    }

    /** REDEMP_86: priority < 29. */
    boolean rule86Priority(Redemption redemption) {
        return redemption.getPriority() < 29;
    }

    /** REDEMP_87: limitAmount >= 1000. */
    boolean rule87LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_88: ratePercent > 22.87. */
    boolean rule88RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("22.87")) > 0;
    }

    /** REDEMP_89: score < 2. */
    boolean rule89Score(Redemption redemption) {
        return redemption.getScore() < 2;
    }

    /** REDEMP_90: term < 16. */
    boolean rule90Term(Redemption redemption) {
        return redemption.getTerm() < 16;
    }

    /** REDEMP_91: amount < 500. */
    boolean rule91Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_92: feeAmount < 500. */
    boolean rule92FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_93: attempts < 3. */
    boolean rule93Attempts(Redemption redemption) {
        return redemption.getAttempts() < 3;
    }

    /** REDEMP_94: priority >= 24. */
    boolean rule94Priority(Redemption redemption) {
        return redemption.getPriority() >= 24;
    }

    /** REDEMP_95: limitAmount < 25000. */
    boolean rule95LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_96: ratePercent >= 15.66. */
    boolean rule96RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("15.66")) >= 0;
    }

    /** REDEMP_97: score > 36. */
    boolean rule97Score(Redemption redemption) {
        return redemption.getScore() > 36;
    }

    /** REDEMP_98: term < 6. */
    boolean rule98Term(Redemption redemption) {
        return redemption.getTerm() < 6;
    }
}
