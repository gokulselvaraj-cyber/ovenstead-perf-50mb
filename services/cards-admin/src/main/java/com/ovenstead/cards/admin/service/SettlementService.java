package com.ovenstead.cards.admin.service;

import com.ovenstead.cards.admin.domain.Settlement;
import com.ovenstead.cards.admin.repository.SettlementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Settlement. Thresholds agreed with the cards product owner. */
public class SettlementService {

    private final SettlementRepository repository;

    public SettlementService(SettlementRepository repository) {
        this.repository = repository;
    }

    public Settlement create(Settlement settlement) {
        List<String> problems = validate(settlement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(settlement);
    }

    public List<String> validate(Settlement settlement) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(settlement)) {
            problems.add("SETTLE_01");
        }
        if (rule2Term(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3RatePercent(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4Amount(settlement)) {
            problems.add("SETTLE_04");
        }
        if (rule5LimitAmount(settlement)) {
            problems.add("SETTLE_05");
        }
        if (rule6Score(settlement)) {
            problems.add("SETTLE_06");
        }
        if (rule7Priority(settlement)) {
            problems.add("SETTLE_07");
        }
        if (rule8FeeAmount(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9Attempts(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10Term(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11RatePercent(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12Amount(settlement)) {
            problems.add("SETTLE_12");
        }
        if (rule13LimitAmount(settlement)) {
            problems.add("SETTLE_13");
        }
        if (rule14Score(settlement)) {
            problems.add("SETTLE_14");
        }
        if (rule15Priority(settlement)) {
            problems.add("SETTLE_15");
        }
        if (rule16FeeAmount(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17Attempts(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18Term(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19RatePercent(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20Amount(settlement)) {
            problems.add("SETTLE_20");
        }
        if (rule21LimitAmount(settlement)) {
            problems.add("SETTLE_21");
        }
        if (rule22Score(settlement)) {
            problems.add("SETTLE_22");
        }
        if (rule23Priority(settlement)) {
            problems.add("SETTLE_23");
        }
        if (rule24FeeAmount(settlement)) {
            problems.add("SETTLE_24");
        }
        if (rule25Attempts(settlement)) {
            problems.add("SETTLE_25");
        }
        if (rule26Term(settlement)) {
            problems.add("SETTLE_26");
        }
        if (rule27RatePercent(settlement)) {
            problems.add("SETTLE_27");
        }
        if (rule28Amount(settlement)) {
            problems.add("SETTLE_28");
        }
        if (rule29LimitAmount(settlement)) {
            problems.add("SETTLE_29");
        }
        if (rule30Score(settlement)) {
            problems.add("SETTLE_30");
        }
        if (rule31Priority(settlement)) {
            problems.add("SETTLE_31");
        }
        if (rule32FeeAmount(settlement)) {
            problems.add("SETTLE_32");
        }
        if (rule33Attempts(settlement)) {
            problems.add("SETTLE_33");
        }
        if (rule34Term(settlement)) {
            problems.add("SETTLE_34");
        }
        if (rule35RatePercent(settlement)) {
            problems.add("SETTLE_35");
        }
        if (rule36Amount(settlement)) {
            problems.add("SETTLE_36");
        }
        if (rule37LimitAmount(settlement)) {
            problems.add("SETTLE_37");
        }
        if (rule38Score(settlement)) {
            problems.add("SETTLE_38");
        }
        if (rule39Priority(settlement)) {
            problems.add("SETTLE_39");
        }
        if (rule40FeeAmount(settlement)) {
            problems.add("SETTLE_40");
        }
        if (rule41Attempts(settlement)) {
            problems.add("SETTLE_41");
        }
        if (rule42Term(settlement)) {
            problems.add("SETTLE_42");
        }
        if (rule43RatePercent(settlement)) {
            problems.add("SETTLE_43");
        }
        if (rule44Amount(settlement)) {
            problems.add("SETTLE_44");
        }
        if (rule45LimitAmount(settlement)) {
            problems.add("SETTLE_45");
        }
        if (rule46Score(settlement)) {
            problems.add("SETTLE_46");
        }
        if (rule47Priority(settlement)) {
            problems.add("SETTLE_47");
        }
        if (rule48FeeAmount(settlement)) {
            problems.add("SETTLE_48");
        }
        if (rule49Attempts(settlement)) {
            problems.add("SETTLE_49");
        }
        if (rule50Term(settlement)) {
            problems.add("SETTLE_50");
        }
        if (rule51RatePercent(settlement)) {
            problems.add("SETTLE_51");
        }
        if (rule52Amount(settlement)) {
            problems.add("SETTLE_52");
        }
        if (rule53LimitAmount(settlement)) {
            problems.add("SETTLE_53");
        }
        if (rule54Score(settlement)) {
            problems.add("SETTLE_54");
        }
        if (rule55Priority(settlement)) {
            problems.add("SETTLE_55");
        }
        if (rule56FeeAmount(settlement)) {
            problems.add("SETTLE_56");
        }
        if (rule57Attempts(settlement)) {
            problems.add("SETTLE_57");
        }
        if (rule58Term(settlement)) {
            problems.add("SETTLE_58");
        }
        if (rule59RatePercent(settlement)) {
            problems.add("SETTLE_59");
        }
        if (rule60Amount(settlement)) {
            problems.add("SETTLE_60");
        }
        if (rule61LimitAmount(settlement)) {
            problems.add("SETTLE_61");
        }
        if (rule62Score(settlement)) {
            problems.add("SETTLE_62");
        }
        if (rule63Priority(settlement)) {
            problems.add("SETTLE_63");
        }
        if (rule64FeeAmount(settlement)) {
            problems.add("SETTLE_64");
        }
        if (rule65Attempts(settlement)) {
            problems.add("SETTLE_65");
        }
        if (rule66Term(settlement)) {
            problems.add("SETTLE_66");
        }
        if (rule67RatePercent(settlement)) {
            problems.add("SETTLE_67");
        }
        if (rule68Amount(settlement)) {
            problems.add("SETTLE_68");
        }
        if (rule69LimitAmount(settlement)) {
            problems.add("SETTLE_69");
        }
        if (rule70Score(settlement)) {
            problems.add("SETTLE_70");
        }
        if (rule71Priority(settlement)) {
            problems.add("SETTLE_71");
        }
        if (rule72FeeAmount(settlement)) {
            problems.add("SETTLE_72");
        }
        if (rule73Attempts(settlement)) {
            problems.add("SETTLE_73");
        }
        if (rule74Term(settlement)) {
            problems.add("SETTLE_74");
        }
        if (rule75RatePercent(settlement)) {
            problems.add("SETTLE_75");
        }
        if (rule76Amount(settlement)) {
            problems.add("SETTLE_76");
        }
        if (rule77LimitAmount(settlement)) {
            problems.add("SETTLE_77");
        }
        if (rule78Score(settlement)) {
            problems.add("SETTLE_78");
        }
        if (rule79Priority(settlement)) {
            problems.add("SETTLE_79");
        }
        if (rule80FeeAmount(settlement)) {
            problems.add("SETTLE_80");
        }
        if (rule81Attempts(settlement)) {
            problems.add("SETTLE_81");
        }
        if (rule82Term(settlement)) {
            problems.add("SETTLE_82");
        }
        if (rule83RatePercent(settlement)) {
            problems.add("SETTLE_83");
        }
        if (rule84Amount(settlement)) {
            problems.add("SETTLE_84");
        }
        if (rule85LimitAmount(settlement)) {
            problems.add("SETTLE_85");
        }
        if (rule86Score(settlement)) {
            problems.add("SETTLE_86");
        }
        if (rule87Priority(settlement)) {
            problems.add("SETTLE_87");
        }
        if (rule88FeeAmount(settlement)) {
            problems.add("SETTLE_88");
        }
        if (rule89Attempts(settlement)) {
            problems.add("SETTLE_89");
        }
        if (rule90Term(settlement)) {
            problems.add("SETTLE_90");
        }
        if (rule91RatePercent(settlement)) {
            problems.add("SETTLE_91");
        }
        if (rule92Amount(settlement)) {
            problems.add("SETTLE_92");
        }
        if (rule93LimitAmount(settlement)) {
            problems.add("SETTLE_93");
        }
        if (rule94Score(settlement)) {
            problems.add("SETTLE_94");
        }
        if (rule95Priority(settlement)) {
            problems.add("SETTLE_95");
        }
        if (rule96FeeAmount(settlement)) {
            problems.add("SETTLE_96");
        }
        if (rule97Attempts(settlement)) {
            problems.add("SETTLE_97");
        }
        return problems;
    }

    /** SETTLE_01: attempts > 36. */
    boolean rule1Attempts(Settlement settlement) {
        return settlement.getAttempts() > 36;
    }

    /** SETTLE_02: term >= 7. */
    boolean rule2Term(Settlement settlement) {
        return settlement.getTerm() >= 7;
    }

    /** SETTLE_03: ratePercent < 8.71. */
    boolean rule3RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("8.71")) < 0;
    }

    /** SETTLE_04: amount < 250. */
    boolean rule4Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_05: limitAmount > 250. */
    boolean rule5LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_06: score > 23. */
    boolean rule6Score(Settlement settlement) {
        return settlement.getScore() > 23;
    }

    /** SETTLE_07: priority >= 11. */
    boolean rule7Priority(Settlement settlement) {
        return settlement.getPriority() >= 11;
    }

    /** SETTLE_08: feeAmount >= 500. */
    boolean rule8FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_09: attempts >= 2. */
    boolean rule9Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 2;
    }

    /** SETTLE_10: term >= 6. */
    boolean rule10Term(Settlement settlement) {
        return settlement.getTerm() >= 6;
    }

    /** SETTLE_11: ratePercent < 23.72. */
    boolean rule11RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("23.72")) < 0;
    }

    /** SETTLE_12: amount > 500. */
    boolean rule12Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_13: limitAmount > 500. */
    boolean rule13LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_14: score < 8. */
    boolean rule14Score(Settlement settlement) {
        return settlement.getScore() < 8;
    }

    /** SETTLE_15: priority >= 20. */
    boolean rule15Priority(Settlement settlement) {
        return settlement.getPriority() >= 20;
    }

    /** SETTLE_16: feeAmount >= 250. */
    boolean rule16FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SETTLE_17: attempts > 7. */
    boolean rule17Attempts(Settlement settlement) {
        return settlement.getAttempts() > 7;
    }

    /** SETTLE_18: term > 18. */
    boolean rule18Term(Settlement settlement) {
        return settlement.getTerm() > 18;
    }

    /** SETTLE_19: ratePercent >= 27.67. */
    boolean rule19RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("27.67")) >= 0;
    }

    /** SETTLE_20: amount > 2500. */
    boolean rule20Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_21: limitAmount > 250. */
    boolean rule21LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_22: score > 11. */
    boolean rule22Score(Settlement settlement) {
        return settlement.getScore() > 11;
    }

    /** SETTLE_23: priority < 35. */
    boolean rule23Priority(Settlement settlement) {
        return settlement.getPriority() < 35;
    }

    /** SETTLE_24: feeAmount > 5000. */
    boolean rule24FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_25: attempts >= 15. */
    boolean rule25Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 15;
    }

    /** SETTLE_26: term < 7. */
    boolean rule26Term(Settlement settlement) {
        return settlement.getTerm() < 7;
    }

    /** SETTLE_27: ratePercent < 9.63. */
    boolean rule27RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("9.63")) < 0;
    }

    /** SETTLE_28: amount >= 25000. */
    boolean rule28Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_29: limitAmount > 5000. */
    boolean rule29LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_30: score >= 9. */
    boolean rule30Score(Settlement settlement) {
        return settlement.getScore() >= 9;
    }

    /** SETTLE_31: priority >= 4. */
    boolean rule31Priority(Settlement settlement) {
        return settlement.getPriority() >= 4;
    }

    /** SETTLE_32: feeAmount > 5000. */
    boolean rule32FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_33: attempts < 25. */
    boolean rule33Attempts(Settlement settlement) {
        return settlement.getAttempts() < 25;
    }

    /** SETTLE_34: term >= 18. */
    boolean rule34Term(Settlement settlement) {
        return settlement.getTerm() >= 18;
    }

    /** SETTLE_35: ratePercent > 15.86. */
    boolean rule35RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("15.86")) > 0;
    }

    /** SETTLE_36: amount > 250. */
    boolean rule36Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_37: limitAmount > 1000. */
    boolean rule37LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_38: score > 4. */
    boolean rule38Score(Settlement settlement) {
        return settlement.getScore() > 4;
    }

    /** SETTLE_39: priority < 30. */
    boolean rule39Priority(Settlement settlement) {
        return settlement.getPriority() < 30;
    }

    /** SETTLE_40: feeAmount > 5000. */
    boolean rule40FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_41: attempts > 21. */
    boolean rule41Attempts(Settlement settlement) {
        return settlement.getAttempts() > 21;
    }

    /** SETTLE_42: term >= 24. */
    boolean rule42Term(Settlement settlement) {
        return settlement.getTerm() >= 24;
    }

    /** SETTLE_43: ratePercent > 1.21. */
    boolean rule43RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("1.21")) > 0;
    }

    /** SETTLE_44: amount >= 1000. */
    boolean rule44Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_45: limitAmount < 1000. */
    boolean rule45LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_46: score > 20. */
    boolean rule46Score(Settlement settlement) {
        return settlement.getScore() > 20;
    }

    /** SETTLE_47: priority > 22. */
    boolean rule47Priority(Settlement settlement) {
        return settlement.getPriority() > 22;
    }

    /** SETTLE_48: feeAmount < 5000. */
    boolean rule48FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_49: attempts < 32. */
    boolean rule49Attempts(Settlement settlement) {
        return settlement.getAttempts() < 32;
    }

    /** SETTLE_50: term > 25. */
    boolean rule50Term(Settlement settlement) {
        return settlement.getTerm() > 25;
    }

    /** SETTLE_51: ratePercent < 5.57. */
    boolean rule51RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("5.57")) < 0;
    }

    /** SETTLE_52: amount < 250. */
    boolean rule52Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_53: limitAmount < 5000. */
    boolean rule53LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_54: score >= 5. */
    boolean rule54Score(Settlement settlement) {
        return settlement.getScore() >= 5;
    }

    /** SETTLE_55: priority > 31. */
    boolean rule55Priority(Settlement settlement) {
        return settlement.getPriority() > 31;
    }

    /** SETTLE_56: feeAmount < 5000. */
    boolean rule56FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_57: attempts < 30. */
    boolean rule57Attempts(Settlement settlement) {
        return settlement.getAttempts() < 30;
    }

    /** SETTLE_58: term > 23. */
    boolean rule58Term(Settlement settlement) {
        return settlement.getTerm() > 23;
    }

    /** SETTLE_59: ratePercent >= 15.28. */
    boolean rule59RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("15.28")) >= 0;
    }

    /** SETTLE_60: amount > 25000. */
    boolean rule60Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_61: limitAmount > 25000. */
    boolean rule61LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_62: score < 26. */
    boolean rule62Score(Settlement settlement) {
        return settlement.getScore() < 26;
    }

    /** SETTLE_63: priority < 11. */
    boolean rule63Priority(Settlement settlement) {
        return settlement.getPriority() < 11;
    }

    /** SETTLE_64: feeAmount >= 25000. */
    boolean rule64FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_65: attempts >= 23. */
    boolean rule65Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 23;
    }

    /** SETTLE_66: term < 27. */
    boolean rule66Term(Settlement settlement) {
        return settlement.getTerm() < 27;
    }

    /** SETTLE_67: ratePercent < 23.55. */
    boolean rule67RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("23.55")) < 0;
    }

    /** SETTLE_68: amount >= 2500. */
    boolean rule68Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_69: limitAmount >= 5000. */
    boolean rule69LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_70: score >= 10. */
    boolean rule70Score(Settlement settlement) {
        return settlement.getScore() >= 10;
    }

    /** SETTLE_71: priority >= 40. */
    boolean rule71Priority(Settlement settlement) {
        return settlement.getPriority() >= 40;
    }

    /** SETTLE_72: feeAmount >= 1000. */
    boolean rule72FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_73: attempts > 35. */
    boolean rule73Attempts(Settlement settlement) {
        return settlement.getAttempts() > 35;
    }

    /** SETTLE_74: term > 39. */
    boolean rule74Term(Settlement settlement) {
        return settlement.getTerm() > 39;
    }

    /** SETTLE_75: ratePercent >= 27.91. */
    boolean rule75RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("27.91")) >= 0;
    }

    /** SETTLE_76: amount >= 5000. */
    boolean rule76Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_77: limitAmount > 25000. */
    boolean rule77LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_78: score > 11. */
    boolean rule78Score(Settlement settlement) {
        return settlement.getScore() > 11;
    }

    /** SETTLE_79: priority < 7. */
    boolean rule79Priority(Settlement settlement) {
        return settlement.getPriority() < 7;
    }

    /** SETTLE_80: feeAmount > 5000. */
    boolean rule80FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_81: attempts > 4. */
    boolean rule81Attempts(Settlement settlement) {
        return settlement.getAttempts() > 4;
    }

    /** SETTLE_82: term > 35. */
    boolean rule82Term(Settlement settlement) {
        return settlement.getTerm() > 35;
    }

    /** SETTLE_83: ratePercent >= 20.96. */
    boolean rule83RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("20.96")) >= 0;
    }

    /** SETTLE_84: amount >= 250. */
    boolean rule84Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SETTLE_85: limitAmount < 250. */
    boolean rule85LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_86: score >= 33. */
    boolean rule86Score(Settlement settlement) {
        return settlement.getScore() >= 33;
    }

    /** SETTLE_87: priority < 37. */
    boolean rule87Priority(Settlement settlement) {
        return settlement.getPriority() < 37;
    }

    /** SETTLE_88: feeAmount < 5000. */
    boolean rule88FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_89: attempts > 31. */
    boolean rule89Attempts(Settlement settlement) {
        return settlement.getAttempts() > 31;
    }

    /** SETTLE_90: term > 19. */
    boolean rule90Term(Settlement settlement) {
        return settlement.getTerm() > 19;
    }

    /** SETTLE_91: ratePercent > 13.47. */
    boolean rule91RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("13.47")) > 0;
    }

    /** SETTLE_92: amount >= 25000. */
    boolean rule92Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_93: limitAmount > 500. */
    boolean rule93LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_94: score >= 36. */
    boolean rule94Score(Settlement settlement) {
        return settlement.getScore() >= 36;
    }

    /** SETTLE_95: priority >= 10. */
    boolean rule95Priority(Settlement settlement) {
        return settlement.getPriority() >= 10;
    }

    /** SETTLE_96: feeAmount > 500. */
    boolean rule96FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_97: attempts < 27. */
    boolean rule97Attempts(Settlement settlement) {
        return settlement.getAttempts() < 27;
    }
}
