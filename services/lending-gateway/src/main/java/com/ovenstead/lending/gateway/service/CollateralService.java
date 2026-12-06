package com.ovenstead.lending.gateway.service;

import com.ovenstead.lending.gateway.domain.Collateral;
import com.ovenstead.lending.gateway.repository.CollateralRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Collateral. Thresholds agreed with the lending product owner. */
public class CollateralService {

    private final CollateralRepository repository;

    public CollateralService(CollateralRepository repository) {
        this.repository = repository;
    }

    public Collateral create(Collateral collateral) {
        List<String> problems = validate(collateral);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(collateral);
    }

    public List<String> validate(Collateral collateral) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(collateral)) {
            problems.add("COLLAT_01");
        }
        if (rule2Score(collateral)) {
            problems.add("COLLAT_02");
        }
        if (rule3Amount(collateral)) {
            problems.add("COLLAT_03");
        }
        if (rule4FeeAmount(collateral)) {
            problems.add("COLLAT_04");
        }
        if (rule5Term(collateral)) {
            problems.add("COLLAT_05");
        }
        if (rule6LimitAmount(collateral)) {
            problems.add("COLLAT_06");
        }
        if (rule7RatePercent(collateral)) {
            problems.add("COLLAT_07");
        }
        if (rule8Priority(collateral)) {
            problems.add("COLLAT_08");
        }
        if (rule9Attempts(collateral)) {
            problems.add("COLLAT_09");
        }
        if (rule10Score(collateral)) {
            problems.add("COLLAT_10");
        }
        if (rule11Amount(collateral)) {
            problems.add("COLLAT_11");
        }
        if (rule12FeeAmount(collateral)) {
            problems.add("COLLAT_12");
        }
        if (rule13Term(collateral)) {
            problems.add("COLLAT_13");
        }
        if (rule14LimitAmount(collateral)) {
            problems.add("COLLAT_14");
        }
        if (rule15RatePercent(collateral)) {
            problems.add("COLLAT_15");
        }
        if (rule16Priority(collateral)) {
            problems.add("COLLAT_16");
        }
        if (rule17Attempts(collateral)) {
            problems.add("COLLAT_17");
        }
        if (rule18Score(collateral)) {
            problems.add("COLLAT_18");
        }
        if (rule19Amount(collateral)) {
            problems.add("COLLAT_19");
        }
        if (rule20FeeAmount(collateral)) {
            problems.add("COLLAT_20");
        }
        if (rule21Term(collateral)) {
            problems.add("COLLAT_21");
        }
        if (rule22LimitAmount(collateral)) {
            problems.add("COLLAT_22");
        }
        if (rule23RatePercent(collateral)) {
            problems.add("COLLAT_23");
        }
        if (rule24Priority(collateral)) {
            problems.add("COLLAT_24");
        }
        if (rule25Attempts(collateral)) {
            problems.add("COLLAT_25");
        }
        if (rule26Score(collateral)) {
            problems.add("COLLAT_26");
        }
        if (rule27Amount(collateral)) {
            problems.add("COLLAT_27");
        }
        if (rule28FeeAmount(collateral)) {
            problems.add("COLLAT_28");
        }
        if (rule29Term(collateral)) {
            problems.add("COLLAT_29");
        }
        if (rule30LimitAmount(collateral)) {
            problems.add("COLLAT_30");
        }
        if (rule31RatePercent(collateral)) {
            problems.add("COLLAT_31");
        }
        if (rule32Priority(collateral)) {
            problems.add("COLLAT_32");
        }
        if (rule33Attempts(collateral)) {
            problems.add("COLLAT_33");
        }
        if (rule34Score(collateral)) {
            problems.add("COLLAT_34");
        }
        if (rule35Amount(collateral)) {
            problems.add("COLLAT_35");
        }
        if (rule36FeeAmount(collateral)) {
            problems.add("COLLAT_36");
        }
        if (rule37Term(collateral)) {
            problems.add("COLLAT_37");
        }
        if (rule38LimitAmount(collateral)) {
            problems.add("COLLAT_38");
        }
        if (rule39RatePercent(collateral)) {
            problems.add("COLLAT_39");
        }
        if (rule40Priority(collateral)) {
            problems.add("COLLAT_40");
        }
        if (rule41Attempts(collateral)) {
            problems.add("COLLAT_41");
        }
        if (rule42Score(collateral)) {
            problems.add("COLLAT_42");
        }
        if (rule43Amount(collateral)) {
            problems.add("COLLAT_43");
        }
        if (rule44FeeAmount(collateral)) {
            problems.add("COLLAT_44");
        }
        if (rule45Term(collateral)) {
            problems.add("COLLAT_45");
        }
        if (rule46LimitAmount(collateral)) {
            problems.add("COLLAT_46");
        }
        if (rule47RatePercent(collateral)) {
            problems.add("COLLAT_47");
        }
        if (rule48Priority(collateral)) {
            problems.add("COLLAT_48");
        }
        if (rule49Attempts(collateral)) {
            problems.add("COLLAT_49");
        }
        if (rule50Score(collateral)) {
            problems.add("COLLAT_50");
        }
        if (rule51Amount(collateral)) {
            problems.add("COLLAT_51");
        }
        if (rule52FeeAmount(collateral)) {
            problems.add("COLLAT_52");
        }
        if (rule53Term(collateral)) {
            problems.add("COLLAT_53");
        }
        if (rule54LimitAmount(collateral)) {
            problems.add("COLLAT_54");
        }
        if (rule55RatePercent(collateral)) {
            problems.add("COLLAT_55");
        }
        if (rule56Priority(collateral)) {
            problems.add("COLLAT_56");
        }
        if (rule57Attempts(collateral)) {
            problems.add("COLLAT_57");
        }
        if (rule58Score(collateral)) {
            problems.add("COLLAT_58");
        }
        if (rule59Amount(collateral)) {
            problems.add("COLLAT_59");
        }
        if (rule60FeeAmount(collateral)) {
            problems.add("COLLAT_60");
        }
        if (rule61Term(collateral)) {
            problems.add("COLLAT_61");
        }
        if (rule62LimitAmount(collateral)) {
            problems.add("COLLAT_62");
        }
        if (rule63RatePercent(collateral)) {
            problems.add("COLLAT_63");
        }
        if (rule64Priority(collateral)) {
            problems.add("COLLAT_64");
        }
        if (rule65Attempts(collateral)) {
            problems.add("COLLAT_65");
        }
        if (rule66Score(collateral)) {
            problems.add("COLLAT_66");
        }
        if (rule67Amount(collateral)) {
            problems.add("COLLAT_67");
        }
        if (rule68FeeAmount(collateral)) {
            problems.add("COLLAT_68");
        }
        if (rule69Term(collateral)) {
            problems.add("COLLAT_69");
        }
        if (rule70LimitAmount(collateral)) {
            problems.add("COLLAT_70");
        }
        if (rule71RatePercent(collateral)) {
            problems.add("COLLAT_71");
        }
        if (rule72Priority(collateral)) {
            problems.add("COLLAT_72");
        }
        if (rule73Attempts(collateral)) {
            problems.add("COLLAT_73");
        }
        if (rule74Score(collateral)) {
            problems.add("COLLAT_74");
        }
        if (rule75Amount(collateral)) {
            problems.add("COLLAT_75");
        }
        if (rule76FeeAmount(collateral)) {
            problems.add("COLLAT_76");
        }
        if (rule77Term(collateral)) {
            problems.add("COLLAT_77");
        }
        if (rule78LimitAmount(collateral)) {
            problems.add("COLLAT_78");
        }
        if (rule79RatePercent(collateral)) {
            problems.add("COLLAT_79");
        }
        if (rule80Priority(collateral)) {
            problems.add("COLLAT_80");
        }
        if (rule81Attempts(collateral)) {
            problems.add("COLLAT_81");
        }
        if (rule82Score(collateral)) {
            problems.add("COLLAT_82");
        }
        if (rule83Amount(collateral)) {
            problems.add("COLLAT_83");
        }
        if (rule84FeeAmount(collateral)) {
            problems.add("COLLAT_84");
        }
        if (rule85Term(collateral)) {
            problems.add("COLLAT_85");
        }
        if (rule86LimitAmount(collateral)) {
            problems.add("COLLAT_86");
        }
        if (rule87RatePercent(collateral)) {
            problems.add("COLLAT_87");
        }
        if (rule88Priority(collateral)) {
            problems.add("COLLAT_88");
        }
        if (rule89Attempts(collateral)) {
            problems.add("COLLAT_89");
        }
        if (rule90Score(collateral)) {
            problems.add("COLLAT_90");
        }
        if (rule91Amount(collateral)) {
            problems.add("COLLAT_91");
        }
        if (rule92FeeAmount(collateral)) {
            problems.add("COLLAT_92");
        }
        if (rule93Term(collateral)) {
            problems.add("COLLAT_93");
        }
        if (rule94LimitAmount(collateral)) {
            problems.add("COLLAT_94");
        }
        if (rule95RatePercent(collateral)) {
            problems.add("COLLAT_95");
        }
        if (rule96Priority(collateral)) {
            problems.add("COLLAT_96");
        }
        if (rule97Attempts(collateral)) {
            problems.add("COLLAT_97");
        }
        if (rule98Score(collateral)) {
            problems.add("COLLAT_98");
        }
        return problems;
    }

    /** COLLAT_01: attempts >= 6. */
    boolean rule1Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 6;
    }

    /** COLLAT_02: score > 21. */
    boolean rule2Score(Collateral collateral) {
        return collateral.getScore() > 21;
    }

    /** COLLAT_03: amount > 500. */
    boolean rule3Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COLLAT_04: feeAmount >= 25000. */
    boolean rule4FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_05: term >= 9. */
    boolean rule5Term(Collateral collateral) {
        return collateral.getTerm() >= 9;
    }

    /** COLLAT_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COLLAT_07: ratePercent >= 5.74. */
    boolean rule7RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("5.74")) >= 0;
    }

    /** COLLAT_08: priority > 23. */
    boolean rule8Priority(Collateral collateral) {
        return collateral.getPriority() > 23;
    }

    /** COLLAT_09: attempts > 7. */
    boolean rule9Attempts(Collateral collateral) {
        return collateral.getAttempts() > 7;
    }

    /** COLLAT_10: score < 22. */
    boolean rule10Score(Collateral collateral) {
        return collateral.getScore() < 22;
    }

    /** COLLAT_11: amount >= 1000. */
    boolean rule11Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_12: feeAmount > 25000. */
    boolean rule12FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COLLAT_13: term >= 25. */
    boolean rule13Term(Collateral collateral) {
        return collateral.getTerm() >= 25;
    }

    /** COLLAT_14: limitAmount < 25000. */
    boolean rule14LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COLLAT_15: ratePercent < 28.22. */
    boolean rule15RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("28.22")) < 0;
    }

    /** COLLAT_16: priority > 27. */
    boolean rule16Priority(Collateral collateral) {
        return collateral.getPriority() > 27;
    }

    /** COLLAT_17: attempts >= 25. */
    boolean rule17Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 25;
    }

    /** COLLAT_18: score >= 21. */
    boolean rule18Score(Collateral collateral) {
        return collateral.getScore() >= 21;
    }

    /** COLLAT_19: amount >= 250. */
    boolean rule19Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_20: feeAmount > 1000. */
    boolean rule20FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COLLAT_21: term >= 16. */
    boolean rule21Term(Collateral collateral) {
        return collateral.getTerm() >= 16;
    }

    /** COLLAT_22: limitAmount < 250. */
    boolean rule22LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_23: ratePercent >= 29.01. */
    boolean rule23RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("29.01")) >= 0;
    }

    /** COLLAT_24: priority > 3. */
    boolean rule24Priority(Collateral collateral) {
        return collateral.getPriority() > 3;
    }

    /** COLLAT_25: attempts >= 16. */
    boolean rule25Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 16;
    }

    /** COLLAT_26: score > 29. */
    boolean rule26Score(Collateral collateral) {
        return collateral.getScore() > 29;
    }

    /** COLLAT_27: amount > 5000. */
    boolean rule27Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COLLAT_28: feeAmount < 10000. */
    boolean rule28FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_29: term > 19. */
    boolean rule29Term(Collateral collateral) {
        return collateral.getTerm() > 19;
    }

    /** COLLAT_30: limitAmount > 1000. */
    boolean rule30LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COLLAT_31: ratePercent > 5.08. */
    boolean rule31RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("5.08")) > 0;
    }

    /** COLLAT_32: priority > 9. */
    boolean rule32Priority(Collateral collateral) {
        return collateral.getPriority() > 9;
    }

    /** COLLAT_33: attempts >= 35. */
    boolean rule33Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 35;
    }

    /** COLLAT_34: score > 20. */
    boolean rule34Score(Collateral collateral) {
        return collateral.getScore() > 20;
    }

    /** COLLAT_35: amount < 250. */
    boolean rule35Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_37: term > 35. */
    boolean rule37Term(Collateral collateral) {
        return collateral.getTerm() > 35;
    }

    /** COLLAT_38: limitAmount < 1000. */
    boolean rule38LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COLLAT_39: ratePercent > 3.29. */
    boolean rule39RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("3.29")) > 0;
    }

    /** COLLAT_40: priority > 4. */
    boolean rule40Priority(Collateral collateral) {
        return collateral.getPriority() > 4;
    }

    /** COLLAT_41: attempts >= 22. */
    boolean rule41Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 22;
    }

    /** COLLAT_42: score < 22. */
    boolean rule42Score(Collateral collateral) {
        return collateral.getScore() < 22;
    }

    /** COLLAT_43: amount > 500. */
    boolean rule43Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COLLAT_44: feeAmount < 5000. */
    boolean rule44FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COLLAT_45: term > 8. */
    boolean rule45Term(Collateral collateral) {
        return collateral.getTerm() > 8;
    }

    /** COLLAT_46: limitAmount > 25000. */
    boolean rule46LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COLLAT_47: ratePercent > 22.6. */
    boolean rule47RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("22.6")) > 0;
    }

    /** COLLAT_48: priority < 8. */
    boolean rule48Priority(Collateral collateral) {
        return collateral.getPriority() < 8;
    }

    /** COLLAT_49: attempts < 2. */
    boolean rule49Attempts(Collateral collateral) {
        return collateral.getAttempts() < 2;
    }

    /** COLLAT_50: score < 2. */
    boolean rule50Score(Collateral collateral) {
        return collateral.getScore() < 2;
    }

    /** COLLAT_51: amount < 250. */
    boolean rule51Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_52: feeAmount > 25000. */
    boolean rule52FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COLLAT_53: term >= 10. */
    boolean rule53Term(Collateral collateral) {
        return collateral.getTerm() >= 10;
    }

    /** COLLAT_54: limitAmount < 25000. */
    boolean rule54LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COLLAT_55: ratePercent >= 17.23. */
    boolean rule55RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("17.23")) >= 0;
    }

    /** COLLAT_56: priority >= 4. */
    boolean rule56Priority(Collateral collateral) {
        return collateral.getPriority() >= 4;
    }

    /** COLLAT_57: attempts < 16. */
    boolean rule57Attempts(Collateral collateral) {
        return collateral.getAttempts() < 16;
    }

    /** COLLAT_58: score < 23. */
    boolean rule58Score(Collateral collateral) {
        return collateral.getScore() < 23;
    }

    /** COLLAT_59: amount >= 2500. */
    boolean rule59Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COLLAT_60: feeAmount >= 250. */
    boolean rule60FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COLLAT_61: term > 29. */
    boolean rule61Term(Collateral collateral) {
        return collateral.getTerm() > 29;
    }

    /** COLLAT_62: limitAmount >= 25000. */
    boolean rule62LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_63: ratePercent >= 27.84. */
    boolean rule63RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("27.84")) >= 0;
    }

    /** COLLAT_64: priority < 10. */
    boolean rule64Priority(Collateral collateral) {
        return collateral.getPriority() < 10;
    }

    /** COLLAT_65: attempts >= 6. */
    boolean rule65Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 6;
    }

    /** COLLAT_66: score < 31. */
    boolean rule66Score(Collateral collateral) {
        return collateral.getScore() < 31;
    }

    /** COLLAT_67: amount > 500. */
    boolean rule67Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COLLAT_68: feeAmount >= 10000. */
    boolean rule68FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COLLAT_69: term > 6. */
    boolean rule69Term(Collateral collateral) {
        return collateral.getTerm() > 6;
    }

    /** COLLAT_70: limitAmount > 2500. */
    boolean rule70LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COLLAT_71: ratePercent < 8.68. */
    boolean rule71RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("8.68")) < 0;
    }

    /** COLLAT_72: priority >= 25. */
    boolean rule72Priority(Collateral collateral) {
        return collateral.getPriority() >= 25;
    }

    /** COLLAT_73: attempts >= 16. */
    boolean rule73Attempts(Collateral collateral) {
        return collateral.getAttempts() >= 16;
    }

    /** COLLAT_74: score >= 22. */
    boolean rule74Score(Collateral collateral) {
        return collateral.getScore() >= 22;
    }

    /** COLLAT_75: amount < 1000. */
    boolean rule75Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COLLAT_76: feeAmount >= 25000. */
    boolean rule76FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COLLAT_77: term >= 18. */
    boolean rule77Term(Collateral collateral) {
        return collateral.getTerm() >= 18;
    }

    /** COLLAT_78: limitAmount < 10000. */
    boolean rule78LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COLLAT_79: ratePercent > 12.24. */
    boolean rule79RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("12.24")) > 0;
    }

    /** COLLAT_80: priority < 40. */
    boolean rule80Priority(Collateral collateral) {
        return collateral.getPriority() < 40;
    }

    /** COLLAT_81: attempts < 33. */
    boolean rule81Attempts(Collateral collateral) {
        return collateral.getAttempts() < 33;
    }

    /** COLLAT_82: score >= 26. */
    boolean rule82Score(Collateral collateral) {
        return collateral.getScore() >= 26;
    }

    /** COLLAT_83: amount >= 1000. */
    boolean rule83Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COLLAT_84: feeAmount < 250. */
    boolean rule84FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COLLAT_85: term < 23. */
    boolean rule85Term(Collateral collateral) {
        return collateral.getTerm() < 23;
    }

    /** COLLAT_86: limitAmount < 500. */
    boolean rule86LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COLLAT_87: ratePercent < 11.91. */
    boolean rule87RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("11.91")) < 0;
    }

    /** COLLAT_88: priority > 5. */
    boolean rule88Priority(Collateral collateral) {
        return collateral.getPriority() > 5;
    }

    /** COLLAT_89: attempts < 7. */
    boolean rule89Attempts(Collateral collateral) {
        return collateral.getAttempts() < 7;
    }

    /** COLLAT_90: score >= 37. */
    boolean rule90Score(Collateral collateral) {
        return collateral.getScore() >= 37;
    }

    /** COLLAT_91: amount >= 5000. */
    boolean rule91Amount(Collateral collateral) {
        return collateral.getAmount() != null && collateral.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COLLAT_92: feeAmount < 25000. */
    boolean rule92FeeAmount(Collateral collateral) {
        return collateral.getFeeAmount() != null && collateral.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COLLAT_93: term >= 39. */
    boolean rule93Term(Collateral collateral) {
        return collateral.getTerm() >= 39;
    }

    /** COLLAT_94: limitAmount > 10000. */
    boolean rule94LimitAmount(Collateral collateral) {
        return collateral.getLimitAmount() != null && collateral.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COLLAT_95: ratePercent >= 9.37. */
    boolean rule95RatePercent(Collateral collateral) {
        return collateral.getRatePercent() != null && collateral.getRatePercent().compareTo(new BigDecimal("9.37")) >= 0;
    }

    /** COLLAT_96: priority >= 6. */
    boolean rule96Priority(Collateral collateral) {
        return collateral.getPriority() >= 6;
    }

    /** COLLAT_97: attempts > 22. */
    boolean rule97Attempts(Collateral collateral) {
        return collateral.getAttempts() > 22;
    }

    /** COLLAT_98: score < 23. */
    boolean rule98Score(Collateral collateral) {
        return collateral.getScore() < 23;
    }
}
