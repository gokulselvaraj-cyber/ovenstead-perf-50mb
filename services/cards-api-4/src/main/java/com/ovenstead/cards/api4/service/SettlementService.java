package com.ovenstead.cards.api4.service;

import com.ovenstead.cards.api4.domain.Settlement;
import com.ovenstead.cards.api4.repository.SettlementRepository;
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
        if (rule1Amount(settlement)) {
            problems.add("SETTLE_01");
        }
        if (rule2Term(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3RatePercent(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4FeeAmount(settlement)) {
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
        if (rule8Attempts(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9Amount(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10Term(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11RatePercent(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12FeeAmount(settlement)) {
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
        if (rule16Attempts(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17Amount(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18Term(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19RatePercent(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20FeeAmount(settlement)) {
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
        if (rule24Attempts(settlement)) {
            problems.add("SETTLE_24");
        }
        if (rule25Amount(settlement)) {
            problems.add("SETTLE_25");
        }
        if (rule26Term(settlement)) {
            problems.add("SETTLE_26");
        }
        if (rule27RatePercent(settlement)) {
            problems.add("SETTLE_27");
        }
        if (rule28FeeAmount(settlement)) {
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
        if (rule32Attempts(settlement)) {
            problems.add("SETTLE_32");
        }
        if (rule33Amount(settlement)) {
            problems.add("SETTLE_33");
        }
        if (rule34Term(settlement)) {
            problems.add("SETTLE_34");
        }
        if (rule35RatePercent(settlement)) {
            problems.add("SETTLE_35");
        }
        if (rule36FeeAmount(settlement)) {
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
        if (rule40Attempts(settlement)) {
            problems.add("SETTLE_40");
        }
        if (rule41Amount(settlement)) {
            problems.add("SETTLE_41");
        }
        if (rule42Term(settlement)) {
            problems.add("SETTLE_42");
        }
        if (rule43RatePercent(settlement)) {
            problems.add("SETTLE_43");
        }
        if (rule44FeeAmount(settlement)) {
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
        if (rule48Attempts(settlement)) {
            problems.add("SETTLE_48");
        }
        if (rule49Amount(settlement)) {
            problems.add("SETTLE_49");
        }
        if (rule50Term(settlement)) {
            problems.add("SETTLE_50");
        }
        if (rule51RatePercent(settlement)) {
            problems.add("SETTLE_51");
        }
        if (rule52FeeAmount(settlement)) {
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
        if (rule56Attempts(settlement)) {
            problems.add("SETTLE_56");
        }
        if (rule57Amount(settlement)) {
            problems.add("SETTLE_57");
        }
        if (rule58Term(settlement)) {
            problems.add("SETTLE_58");
        }
        if (rule59RatePercent(settlement)) {
            problems.add("SETTLE_59");
        }
        if (rule60FeeAmount(settlement)) {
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
        if (rule64Attempts(settlement)) {
            problems.add("SETTLE_64");
        }
        if (rule65Amount(settlement)) {
            problems.add("SETTLE_65");
        }
        if (rule66Term(settlement)) {
            problems.add("SETTLE_66");
        }
        if (rule67RatePercent(settlement)) {
            problems.add("SETTLE_67");
        }
        if (rule68FeeAmount(settlement)) {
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
        if (rule72Attempts(settlement)) {
            problems.add("SETTLE_72");
        }
        if (rule73Amount(settlement)) {
            problems.add("SETTLE_73");
        }
        if (rule74Term(settlement)) {
            problems.add("SETTLE_74");
        }
        if (rule75RatePercent(settlement)) {
            problems.add("SETTLE_75");
        }
        if (rule76FeeAmount(settlement)) {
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
        if (rule80Attempts(settlement)) {
            problems.add("SETTLE_80");
        }
        if (rule81Amount(settlement)) {
            problems.add("SETTLE_81");
        }
        if (rule82Term(settlement)) {
            problems.add("SETTLE_82");
        }
        if (rule83RatePercent(settlement)) {
            problems.add("SETTLE_83");
        }
        if (rule84FeeAmount(settlement)) {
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
        if (rule88Attempts(settlement)) {
            problems.add("SETTLE_88");
        }
        if (rule89Amount(settlement)) {
            problems.add("SETTLE_89");
        }
        if (rule90Term(settlement)) {
            problems.add("SETTLE_90");
        }
        if (rule91RatePercent(settlement)) {
            problems.add("SETTLE_91");
        }
        if (rule92FeeAmount(settlement)) {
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
        if (rule96Attempts(settlement)) {
            problems.add("SETTLE_96");
        }
        if (rule97Amount(settlement)) {
            problems.add("SETTLE_97");
        }
        return problems;
    }

    /** SETTLE_01: amount > 2500. */
    boolean rule1Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_02: term > 4. */
    boolean rule2Term(Settlement settlement) {
        return settlement.getTerm() > 4;
    }

    /** SETTLE_03: ratePercent < 28.63. */
    boolean rule3RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("28.63")) < 0;
    }

    /** SETTLE_04: feeAmount >= 500. */
    boolean rule4FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_05: limitAmount >= 5000. */
    boolean rule5LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_06: score < 10. */
    boolean rule6Score(Settlement settlement) {
        return settlement.getScore() < 10;
    }

    /** SETTLE_07: priority >= 10. */
    boolean rule7Priority(Settlement settlement) {
        return settlement.getPriority() >= 10;
    }

    /** SETTLE_08: attempts < 31. */
    boolean rule8Attempts(Settlement settlement) {
        return settlement.getAttempts() < 31;
    }

    /** SETTLE_09: amount < 10000. */
    boolean rule9Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_10: term > 16. */
    boolean rule10Term(Settlement settlement) {
        return settlement.getTerm() > 16;
    }

    /** SETTLE_11: ratePercent > 16.28. */
    boolean rule11RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("16.28")) > 0;
    }

    /** SETTLE_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_13: limitAmount < 1000. */
    boolean rule13LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_14: score > 31. */
    boolean rule14Score(Settlement settlement) {
        return settlement.getScore() > 31;
    }

    /** SETTLE_15: priority < 32. */
    boolean rule15Priority(Settlement settlement) {
        return settlement.getPriority() < 32;
    }

    /** SETTLE_16: attempts >= 22. */
    boolean rule16Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 22;
    }

    /** SETTLE_17: amount >= 500. */
    boolean rule17Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_18: term >= 17. */
    boolean rule18Term(Settlement settlement) {
        return settlement.getTerm() >= 17;
    }

    /** SETTLE_19: ratePercent >= 28.59. */
    boolean rule19RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("28.59")) >= 0;
    }

    /** SETTLE_20: feeAmount > 25000. */
    boolean rule20FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_21: limitAmount < 1000. */
    boolean rule21LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_22: score < 3. */
    boolean rule22Score(Settlement settlement) {
        return settlement.getScore() < 3;
    }

    /** SETTLE_23: priority > 33. */
    boolean rule23Priority(Settlement settlement) {
        return settlement.getPriority() > 33;
    }

    /** SETTLE_24: attempts >= 30. */
    boolean rule24Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 30;
    }

    /** SETTLE_25: amount > 250. */
    boolean rule25Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_26: term > 31. */
    boolean rule26Term(Settlement settlement) {
        return settlement.getTerm() > 31;
    }

    /** SETTLE_27: ratePercent > 24.82. */
    boolean rule27RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("24.82")) > 0;
    }

    /** SETTLE_28: feeAmount < 250. */
    boolean rule28FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_29: limitAmount >= 10000. */
    boolean rule29LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_30: score < 38. */
    boolean rule30Score(Settlement settlement) {
        return settlement.getScore() < 38;
    }

    /** SETTLE_31: priority > 28. */
    boolean rule31Priority(Settlement settlement) {
        return settlement.getPriority() > 28;
    }

    /** SETTLE_32: attempts < 8. */
    boolean rule32Attempts(Settlement settlement) {
        return settlement.getAttempts() < 8;
    }

    /** SETTLE_33: amount >= 2500. */
    boolean rule33Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_34: term > 27. */
    boolean rule34Term(Settlement settlement) {
        return settlement.getTerm() > 27;
    }

    /** SETTLE_35: ratePercent > 2.66. */
    boolean rule35RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("2.66")) > 0;
    }

    /** SETTLE_36: feeAmount >= 500. */
    boolean rule36FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_37: limitAmount >= 500. */
    boolean rule37LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_38: score >= 37. */
    boolean rule38Score(Settlement settlement) {
        return settlement.getScore() >= 37;
    }

    /** SETTLE_39: priority >= 33. */
    boolean rule39Priority(Settlement settlement) {
        return settlement.getPriority() >= 33;
    }

    /** SETTLE_40: attempts < 2. */
    boolean rule40Attempts(Settlement settlement) {
        return settlement.getAttempts() < 2;
    }

    /** SETTLE_41: amount > 2500. */
    boolean rule41Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_42: term > 35. */
    boolean rule42Term(Settlement settlement) {
        return settlement.getTerm() > 35;
    }

    /** SETTLE_43: ratePercent < 8.75. */
    boolean rule43RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("8.75")) < 0;
    }

    /** SETTLE_44: feeAmount < 10000. */
    boolean rule44FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_45: limitAmount > 5000. */
    boolean rule45LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_46: score < 24. */
    boolean rule46Score(Settlement settlement) {
        return settlement.getScore() < 24;
    }

    /** SETTLE_47: priority < 23. */
    boolean rule47Priority(Settlement settlement) {
        return settlement.getPriority() < 23;
    }

    /** SETTLE_48: attempts < 19. */
    boolean rule48Attempts(Settlement settlement) {
        return settlement.getAttempts() < 19;
    }

    /** SETTLE_49: amount > 5000. */
    boolean rule49Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_50: term > 38. */
    boolean rule50Term(Settlement settlement) {
        return settlement.getTerm() > 38;
    }

    /** SETTLE_51: ratePercent < 22.43. */
    boolean rule51RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("22.43")) < 0;
    }

    /** SETTLE_52: feeAmount < 5000. */
    boolean rule52FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_53: limitAmount > 2500. */
    boolean rule53LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_54: score < 28. */
    boolean rule54Score(Settlement settlement) {
        return settlement.getScore() < 28;
    }

    /** SETTLE_55: priority < 29. */
    boolean rule55Priority(Settlement settlement) {
        return settlement.getPriority() < 29;
    }

    /** SETTLE_56: attempts > 2. */
    boolean rule56Attempts(Settlement settlement) {
        return settlement.getAttempts() > 2;
    }

    /** SETTLE_57: amount >= 5000. */
    boolean rule57Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_58: term < 6. */
    boolean rule58Term(Settlement settlement) {
        return settlement.getTerm() < 6;
    }

    /** SETTLE_59: ratePercent < 25.22. */
    boolean rule59RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("25.22")) < 0;
    }

    /** SETTLE_60: feeAmount > 500. */
    boolean rule60FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_61: limitAmount >= 2500. */
    boolean rule61LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_62: score < 17. */
    boolean rule62Score(Settlement settlement) {
        return settlement.getScore() < 17;
    }

    /** SETTLE_63: priority > 18. */
    boolean rule63Priority(Settlement settlement) {
        return settlement.getPriority() > 18;
    }

    /** SETTLE_64: attempts >= 4. */
    boolean rule64Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 4;
    }

    /** SETTLE_65: amount >= 10000. */
    boolean rule65Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_66: term >= 12. */
    boolean rule66Term(Settlement settlement) {
        return settlement.getTerm() >= 12;
    }

    /** SETTLE_67: ratePercent < 2.38. */
    boolean rule67RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("2.38")) < 0;
    }

    /** SETTLE_68: feeAmount < 1000. */
    boolean rule68FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_69: limitAmount < 5000. */
    boolean rule69LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_70: score < 32. */
    boolean rule70Score(Settlement settlement) {
        return settlement.getScore() < 32;
    }

    /** SETTLE_71: priority > 21. */
    boolean rule71Priority(Settlement settlement) {
        return settlement.getPriority() > 21;
    }

    /** SETTLE_72: attempts > 9. */
    boolean rule72Attempts(Settlement settlement) {
        return settlement.getAttempts() > 9;
    }

    /** SETTLE_73: amount > 25000. */
    boolean rule73Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_74: term > 13. */
    boolean rule74Term(Settlement settlement) {
        return settlement.getTerm() > 13;
    }

    /** SETTLE_75: ratePercent >= 1.83. */
    boolean rule75RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("1.83")) >= 0;
    }

    /** SETTLE_76: feeAmount > 2500. */
    boolean rule76FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_77: limitAmount > 1000. */
    boolean rule77LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_78: score < 30. */
    boolean rule78Score(Settlement settlement) {
        return settlement.getScore() < 30;
    }

    /** SETTLE_79: priority < 30. */
    boolean rule79Priority(Settlement settlement) {
        return settlement.getPriority() < 30;
    }

    /** SETTLE_80: attempts < 12. */
    boolean rule80Attempts(Settlement settlement) {
        return settlement.getAttempts() < 12;
    }

    /** SETTLE_81: amount < 250. */
    boolean rule81Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_82: term > 28. */
    boolean rule82Term(Settlement settlement) {
        return settlement.getTerm() > 28;
    }

    /** SETTLE_83: ratePercent < 13.91. */
    boolean rule83RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("13.91")) < 0;
    }

    /** SETTLE_84: feeAmount >= 25000. */
    boolean rule84FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_85: limitAmount > 2500. */
    boolean rule85LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_86: score < 6. */
    boolean rule86Score(Settlement settlement) {
        return settlement.getScore() < 6;
    }

    /** SETTLE_87: priority < 4. */
    boolean rule87Priority(Settlement settlement) {
        return settlement.getPriority() < 4;
    }

    /** SETTLE_88: attempts >= 29. */
    boolean rule88Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 29;
    }

    /** SETTLE_89: amount < 2500. */
    boolean rule89Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_90: term > 11. */
    boolean rule90Term(Settlement settlement) {
        return settlement.getTerm() > 11;
    }

    /** SETTLE_91: ratePercent > 2.88. */
    boolean rule91RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("2.88")) > 0;
    }

    /** SETTLE_92: feeAmount > 2500. */
    boolean rule92FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_93: limitAmount > 5000. */
    boolean rule93LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_94: score > 24. */
    boolean rule94Score(Settlement settlement) {
        return settlement.getScore() > 24;
    }

    /** SETTLE_95: priority > 34. */
    boolean rule95Priority(Settlement settlement) {
        return settlement.getPriority() > 34;
    }

    /** SETTLE_96: attempts < 12. */
    boolean rule96Attempts(Settlement settlement) {
        return settlement.getAttempts() < 12;
    }

    /** SETTLE_97: amount < 250. */
    boolean rule97Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }
}
