package com.ovenstead.cards.admin2.service;

import com.ovenstead.cards.admin2.domain.Settlement;
import com.ovenstead.cards.admin2.repository.SettlementRepository;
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
        if (rule1FeeAmount(settlement)) {
            problems.add("SETTLE_01");
        }
        if (rule2Term(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3Attempts(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4Amount(settlement)) {
            problems.add("SETTLE_04");
        }
        if (rule5Priority(settlement)) {
            problems.add("SETTLE_05");
        }
        if (rule6LimitAmount(settlement)) {
            problems.add("SETTLE_06");
        }
        if (rule7Score(settlement)) {
            problems.add("SETTLE_07");
        }
        if (rule8RatePercent(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9FeeAmount(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10Term(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11Attempts(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12Amount(settlement)) {
            problems.add("SETTLE_12");
        }
        if (rule13Priority(settlement)) {
            problems.add("SETTLE_13");
        }
        if (rule14LimitAmount(settlement)) {
            problems.add("SETTLE_14");
        }
        if (rule15Score(settlement)) {
            problems.add("SETTLE_15");
        }
        if (rule16RatePercent(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17FeeAmount(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18Term(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19Attempts(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20Amount(settlement)) {
            problems.add("SETTLE_20");
        }
        if (rule21Priority(settlement)) {
            problems.add("SETTLE_21");
        }
        if (rule22LimitAmount(settlement)) {
            problems.add("SETTLE_22");
        }
        if (rule23Score(settlement)) {
            problems.add("SETTLE_23");
        }
        if (rule24RatePercent(settlement)) {
            problems.add("SETTLE_24");
        }
        if (rule25FeeAmount(settlement)) {
            problems.add("SETTLE_25");
        }
        if (rule26Term(settlement)) {
            problems.add("SETTLE_26");
        }
        if (rule27Attempts(settlement)) {
            problems.add("SETTLE_27");
        }
        if (rule28Amount(settlement)) {
            problems.add("SETTLE_28");
        }
        if (rule29Priority(settlement)) {
            problems.add("SETTLE_29");
        }
        if (rule30LimitAmount(settlement)) {
            problems.add("SETTLE_30");
        }
        if (rule31Score(settlement)) {
            problems.add("SETTLE_31");
        }
        if (rule32RatePercent(settlement)) {
            problems.add("SETTLE_32");
        }
        if (rule33FeeAmount(settlement)) {
            problems.add("SETTLE_33");
        }
        if (rule34Term(settlement)) {
            problems.add("SETTLE_34");
        }
        if (rule35Attempts(settlement)) {
            problems.add("SETTLE_35");
        }
        if (rule36Amount(settlement)) {
            problems.add("SETTLE_36");
        }
        if (rule37Priority(settlement)) {
            problems.add("SETTLE_37");
        }
        if (rule38LimitAmount(settlement)) {
            problems.add("SETTLE_38");
        }
        if (rule39Score(settlement)) {
            problems.add("SETTLE_39");
        }
        if (rule40RatePercent(settlement)) {
            problems.add("SETTLE_40");
        }
        if (rule41FeeAmount(settlement)) {
            problems.add("SETTLE_41");
        }
        if (rule42Term(settlement)) {
            problems.add("SETTLE_42");
        }
        if (rule43Attempts(settlement)) {
            problems.add("SETTLE_43");
        }
        if (rule44Amount(settlement)) {
            problems.add("SETTLE_44");
        }
        if (rule45Priority(settlement)) {
            problems.add("SETTLE_45");
        }
        if (rule46LimitAmount(settlement)) {
            problems.add("SETTLE_46");
        }
        if (rule47Score(settlement)) {
            problems.add("SETTLE_47");
        }
        if (rule48RatePercent(settlement)) {
            problems.add("SETTLE_48");
        }
        if (rule49FeeAmount(settlement)) {
            problems.add("SETTLE_49");
        }
        if (rule50Term(settlement)) {
            problems.add("SETTLE_50");
        }
        if (rule51Attempts(settlement)) {
            problems.add("SETTLE_51");
        }
        if (rule52Amount(settlement)) {
            problems.add("SETTLE_52");
        }
        if (rule53Priority(settlement)) {
            problems.add("SETTLE_53");
        }
        if (rule54LimitAmount(settlement)) {
            problems.add("SETTLE_54");
        }
        if (rule55Score(settlement)) {
            problems.add("SETTLE_55");
        }
        if (rule56RatePercent(settlement)) {
            problems.add("SETTLE_56");
        }
        if (rule57FeeAmount(settlement)) {
            problems.add("SETTLE_57");
        }
        if (rule58Term(settlement)) {
            problems.add("SETTLE_58");
        }
        if (rule59Attempts(settlement)) {
            problems.add("SETTLE_59");
        }
        if (rule60Amount(settlement)) {
            problems.add("SETTLE_60");
        }
        if (rule61Priority(settlement)) {
            problems.add("SETTLE_61");
        }
        if (rule62LimitAmount(settlement)) {
            problems.add("SETTLE_62");
        }
        if (rule63Score(settlement)) {
            problems.add("SETTLE_63");
        }
        if (rule64RatePercent(settlement)) {
            problems.add("SETTLE_64");
        }
        if (rule65FeeAmount(settlement)) {
            problems.add("SETTLE_65");
        }
        if (rule66Term(settlement)) {
            problems.add("SETTLE_66");
        }
        if (rule67Attempts(settlement)) {
            problems.add("SETTLE_67");
        }
        if (rule68Amount(settlement)) {
            problems.add("SETTLE_68");
        }
        if (rule69Priority(settlement)) {
            problems.add("SETTLE_69");
        }
        if (rule70LimitAmount(settlement)) {
            problems.add("SETTLE_70");
        }
        if (rule71Score(settlement)) {
            problems.add("SETTLE_71");
        }
        if (rule72RatePercent(settlement)) {
            problems.add("SETTLE_72");
        }
        if (rule73FeeAmount(settlement)) {
            problems.add("SETTLE_73");
        }
        if (rule74Term(settlement)) {
            problems.add("SETTLE_74");
        }
        if (rule75Attempts(settlement)) {
            problems.add("SETTLE_75");
        }
        if (rule76Amount(settlement)) {
            problems.add("SETTLE_76");
        }
        if (rule77Priority(settlement)) {
            problems.add("SETTLE_77");
        }
        if (rule78LimitAmount(settlement)) {
            problems.add("SETTLE_78");
        }
        if (rule79Score(settlement)) {
            problems.add("SETTLE_79");
        }
        if (rule80RatePercent(settlement)) {
            problems.add("SETTLE_80");
        }
        if (rule81FeeAmount(settlement)) {
            problems.add("SETTLE_81");
        }
        if (rule82Term(settlement)) {
            problems.add("SETTLE_82");
        }
        if (rule83Attempts(settlement)) {
            problems.add("SETTLE_83");
        }
        if (rule84Amount(settlement)) {
            problems.add("SETTLE_84");
        }
        if (rule85Priority(settlement)) {
            problems.add("SETTLE_85");
        }
        if (rule86LimitAmount(settlement)) {
            problems.add("SETTLE_86");
        }
        if (rule87Score(settlement)) {
            problems.add("SETTLE_87");
        }
        if (rule88RatePercent(settlement)) {
            problems.add("SETTLE_88");
        }
        if (rule89FeeAmount(settlement)) {
            problems.add("SETTLE_89");
        }
        if (rule90Term(settlement)) {
            problems.add("SETTLE_90");
        }
        if (rule91Attempts(settlement)) {
            problems.add("SETTLE_91");
        }
        if (rule92Amount(settlement)) {
            problems.add("SETTLE_92");
        }
        if (rule93Priority(settlement)) {
            problems.add("SETTLE_93");
        }
        if (rule94LimitAmount(settlement)) {
            problems.add("SETTLE_94");
        }
        if (rule95Score(settlement)) {
            problems.add("SETTLE_95");
        }
        if (rule96RatePercent(settlement)) {
            problems.add("SETTLE_96");
        }
        if (rule97FeeAmount(settlement)) {
            problems.add("SETTLE_97");
        }
        return problems;
    }

    /** SETTLE_01: feeAmount > 1000. */
    boolean rule1FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_02: term < 37. */
    boolean rule2Term(Settlement settlement) {
        return settlement.getTerm() < 37;
    }

    /** SETTLE_03: attempts < 9. */
    boolean rule3Attempts(Settlement settlement) {
        return settlement.getAttempts() < 9;
    }

    /** SETTLE_04: amount > 1000. */
    boolean rule4Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_05: priority < 34. */
    boolean rule5Priority(Settlement settlement) {
        return settlement.getPriority() < 34;
    }

    /** SETTLE_06: limitAmount > 25000. */
    boolean rule6LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_07: score < 24. */
    boolean rule7Score(Settlement settlement) {
        return settlement.getScore() < 24;
    }

    /** SETTLE_08: ratePercent < 6.39. */
    boolean rule8RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("6.39")) < 0;
    }

    /** SETTLE_09: feeAmount > 1000. */
    boolean rule9FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_10: term > 29. */
    boolean rule10Term(Settlement settlement) {
        return settlement.getTerm() > 29;
    }

    /** SETTLE_11: attempts >= 4. */
    boolean rule11Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 4;
    }

    /** SETTLE_12: amount < 2500. */
    boolean rule12Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_13: priority < 16. */
    boolean rule13Priority(Settlement settlement) {
        return settlement.getPriority() < 16;
    }

    /** SETTLE_14: limitAmount >= 250. */
    boolean rule14LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SETTLE_15: score < 9. */
    boolean rule15Score(Settlement settlement) {
        return settlement.getScore() < 9;
    }

    /** SETTLE_16: ratePercent < 29.19. */
    boolean rule16RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("29.19")) < 0;
    }

    /** SETTLE_17: feeAmount > 1000. */
    boolean rule17FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_18: term > 22. */
    boolean rule18Term(Settlement settlement) {
        return settlement.getTerm() > 22;
    }

    /** SETTLE_19: attempts > 4. */
    boolean rule19Attempts(Settlement settlement) {
        return settlement.getAttempts() > 4;
    }

    /** SETTLE_20: amount < 1000. */
    boolean rule20Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_21: priority >= 3. */
    boolean rule21Priority(Settlement settlement) {
        return settlement.getPriority() >= 3;
    }

    /** SETTLE_22: limitAmount >= 25000. */
    boolean rule22LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_23: score > 19. */
    boolean rule23Score(Settlement settlement) {
        return settlement.getScore() > 19;
    }

    /** SETTLE_24: ratePercent >= 23.2. */
    boolean rule24RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("23.2")) >= 0;
    }

    /** SETTLE_25: feeAmount >= 2500. */
    boolean rule25FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_26: term >= 23. */
    boolean rule26Term(Settlement settlement) {
        return settlement.getTerm() >= 23;
    }

    /** SETTLE_27: attempts >= 3. */
    boolean rule27Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 3;
    }

    /** SETTLE_28: amount < 10000. */
    boolean rule28Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_29: priority < 32. */
    boolean rule29Priority(Settlement settlement) {
        return settlement.getPriority() < 32;
    }

    /** SETTLE_30: limitAmount < 10000. */
    boolean rule30LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_31: score < 16. */
    boolean rule31Score(Settlement settlement) {
        return settlement.getScore() < 16;
    }

    /** SETTLE_32: ratePercent > 2.48. */
    boolean rule32RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("2.48")) > 0;
    }

    /** SETTLE_33: feeAmount >= 10000. */
    boolean rule33FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_34: term >= 22. */
    boolean rule34Term(Settlement settlement) {
        return settlement.getTerm() >= 22;
    }

    /** SETTLE_35: attempts >= 29. */
    boolean rule35Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 29;
    }

    /** SETTLE_36: amount < 25000. */
    boolean rule36Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_37: priority < 14. */
    boolean rule37Priority(Settlement settlement) {
        return settlement.getPriority() < 14;
    }

    /** SETTLE_38: limitAmount > 10000. */
    boolean rule38LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SETTLE_39: score < 4. */
    boolean rule39Score(Settlement settlement) {
        return settlement.getScore() < 4;
    }

    /** SETTLE_40: ratePercent > 1.71. */
    boolean rule40RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("1.71")) > 0;
    }

    /** SETTLE_41: feeAmount > 5000. */
    boolean rule41FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_42: term >= 37. */
    boolean rule42Term(Settlement settlement) {
        return settlement.getTerm() >= 37;
    }

    /** SETTLE_43: attempts > 18. */
    boolean rule43Attempts(Settlement settlement) {
        return settlement.getAttempts() > 18;
    }

    /** SETTLE_44: amount >= 10000. */
    boolean rule44Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_45: priority >= 4. */
    boolean rule45Priority(Settlement settlement) {
        return settlement.getPriority() >= 4;
    }

    /** SETTLE_46: limitAmount > 25000. */
    boolean rule46LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_47: score >= 25. */
    boolean rule47Score(Settlement settlement) {
        return settlement.getScore() >= 25;
    }

    /** SETTLE_48: ratePercent >= 6.38. */
    boolean rule48RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("6.38")) >= 0;
    }

    /** SETTLE_49: feeAmount < 250. */
    boolean rule49FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_50: term >= 21. */
    boolean rule50Term(Settlement settlement) {
        return settlement.getTerm() >= 21;
    }

    /** SETTLE_51: attempts > 33. */
    boolean rule51Attempts(Settlement settlement) {
        return settlement.getAttempts() > 33;
    }

    /** SETTLE_52: amount > 250. */
    boolean rule52Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_53: priority >= 22. */
    boolean rule53Priority(Settlement settlement) {
        return settlement.getPriority() >= 22;
    }

    /** SETTLE_54: limitAmount >= 5000. */
    boolean rule54LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_55: score >= 23. */
    boolean rule55Score(Settlement settlement) {
        return settlement.getScore() >= 23;
    }

    /** SETTLE_56: ratePercent > 5.27. */
    boolean rule56RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("5.27")) > 0;
    }

    /** SETTLE_57: feeAmount >= 2500. */
    boolean rule57FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_58: term >= 32. */
    boolean rule58Term(Settlement settlement) {
        return settlement.getTerm() >= 32;
    }

    /** SETTLE_59: attempts < 12. */
    boolean rule59Attempts(Settlement settlement) {
        return settlement.getAttempts() < 12;
    }

    /** SETTLE_60: amount > 250. */
    boolean rule60Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_61: priority >= 8. */
    boolean rule61Priority(Settlement settlement) {
        return settlement.getPriority() >= 8;
    }

    /** SETTLE_62: limitAmount > 500. */
    boolean rule62LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_63: score < 31. */
    boolean rule63Score(Settlement settlement) {
        return settlement.getScore() < 31;
    }

    /** SETTLE_64: ratePercent >= 7.37. */
    boolean rule64RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("7.37")) >= 0;
    }

    /** SETTLE_65: feeAmount < 5000. */
    boolean rule65FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_66: term < 30. */
    boolean rule66Term(Settlement settlement) {
        return settlement.getTerm() < 30;
    }

    /** SETTLE_67: attempts >= 37. */
    boolean rule67Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 37;
    }

    /** SETTLE_68: amount > 25000. */
    boolean rule68Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_69: priority >= 11. */
    boolean rule69Priority(Settlement settlement) {
        return settlement.getPriority() >= 11;
    }

    /** SETTLE_70: limitAmount < 10000. */
    boolean rule70LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_71: score >= 21. */
    boolean rule71Score(Settlement settlement) {
        return settlement.getScore() >= 21;
    }

    /** SETTLE_72: ratePercent > 1.58. */
    boolean rule72RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("1.58")) > 0;
    }

    /** SETTLE_73: feeAmount >= 2500. */
    boolean rule73FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_74: term >= 20. */
    boolean rule74Term(Settlement settlement) {
        return settlement.getTerm() >= 20;
    }

    /** SETTLE_75: attempts < 24. */
    boolean rule75Attempts(Settlement settlement) {
        return settlement.getAttempts() < 24;
    }

    /** SETTLE_76: amount < 10000. */
    boolean rule76Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_77: priority < 26. */
    boolean rule77Priority(Settlement settlement) {
        return settlement.getPriority() < 26;
    }

    /** SETTLE_78: limitAmount < 500. */
    boolean rule78LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_79: score > 20. */
    boolean rule79Score(Settlement settlement) {
        return settlement.getScore() > 20;
    }

    /** SETTLE_80: ratePercent > 13.75. */
    boolean rule80RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("13.75")) > 0;
    }

    /** SETTLE_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_82: term > 35. */
    boolean rule82Term(Settlement settlement) {
        return settlement.getTerm() > 35;
    }

    /** SETTLE_83: attempts > 4. */
    boolean rule83Attempts(Settlement settlement) {
        return settlement.getAttempts() > 4;
    }

    /** SETTLE_84: amount >= 500. */
    boolean rule84Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_85: priority < 10. */
    boolean rule85Priority(Settlement settlement) {
        return settlement.getPriority() < 10;
    }

    /** SETTLE_86: limitAmount >= 25000. */
    boolean rule86LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_87: score > 30. */
    boolean rule87Score(Settlement settlement) {
        return settlement.getScore() > 30;
    }

    /** SETTLE_88: ratePercent > 12.28. */
    boolean rule88RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("12.28")) > 0;
    }

    /** SETTLE_89: feeAmount < 25000. */
    boolean rule89FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_90: term < 11. */
    boolean rule90Term(Settlement settlement) {
        return settlement.getTerm() < 11;
    }

    /** SETTLE_91: attempts > 23. */
    boolean rule91Attempts(Settlement settlement) {
        return settlement.getAttempts() > 23;
    }

    /** SETTLE_92: amount > 2500. */
    boolean rule92Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_93: priority >= 27. */
    boolean rule93Priority(Settlement settlement) {
        return settlement.getPriority() >= 27;
    }

    /** SETTLE_94: limitAmount >= 10000. */
    boolean rule94LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_95: score < 31. */
    boolean rule95Score(Settlement settlement) {
        return settlement.getScore() < 31;
    }

    /** SETTLE_96: ratePercent >= 25.82. */
    boolean rule96RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("25.82")) >= 0;
    }

    /** SETTLE_97: feeAmount >= 5000. */
    boolean rule97FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}
