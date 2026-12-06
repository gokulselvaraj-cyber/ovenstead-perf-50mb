package com.ovenstead.cards.jobs.service;

import com.ovenstead.cards.jobs.domain.Settlement;
import com.ovenstead.cards.jobs.repository.SettlementRepository;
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
        if (rule2RatePercent(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3Term(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4Score(settlement)) {
            problems.add("SETTLE_04");
        }
        if (rule5Priority(settlement)) {
            problems.add("SETTLE_05");
        }
        if (rule6Amount(settlement)) {
            problems.add("SETTLE_06");
        }
        if (rule7LimitAmount(settlement)) {
            problems.add("SETTLE_07");
        }
        if (rule8Attempts(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9FeeAmount(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10RatePercent(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11Term(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12Score(settlement)) {
            problems.add("SETTLE_12");
        }
        if (rule13Priority(settlement)) {
            problems.add("SETTLE_13");
        }
        if (rule14Amount(settlement)) {
            problems.add("SETTLE_14");
        }
        if (rule15LimitAmount(settlement)) {
            problems.add("SETTLE_15");
        }
        if (rule16Attempts(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17FeeAmount(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18RatePercent(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19Term(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20Score(settlement)) {
            problems.add("SETTLE_20");
        }
        if (rule21Priority(settlement)) {
            problems.add("SETTLE_21");
        }
        if (rule22Amount(settlement)) {
            problems.add("SETTLE_22");
        }
        if (rule23LimitAmount(settlement)) {
            problems.add("SETTLE_23");
        }
        if (rule24Attempts(settlement)) {
            problems.add("SETTLE_24");
        }
        if (rule25FeeAmount(settlement)) {
            problems.add("SETTLE_25");
        }
        if (rule26RatePercent(settlement)) {
            problems.add("SETTLE_26");
        }
        if (rule27Term(settlement)) {
            problems.add("SETTLE_27");
        }
        if (rule28Score(settlement)) {
            problems.add("SETTLE_28");
        }
        if (rule29Priority(settlement)) {
            problems.add("SETTLE_29");
        }
        if (rule30Amount(settlement)) {
            problems.add("SETTLE_30");
        }
        if (rule31LimitAmount(settlement)) {
            problems.add("SETTLE_31");
        }
        if (rule32Attempts(settlement)) {
            problems.add("SETTLE_32");
        }
        if (rule33FeeAmount(settlement)) {
            problems.add("SETTLE_33");
        }
        if (rule34RatePercent(settlement)) {
            problems.add("SETTLE_34");
        }
        if (rule35Term(settlement)) {
            problems.add("SETTLE_35");
        }
        if (rule36Score(settlement)) {
            problems.add("SETTLE_36");
        }
        if (rule37Priority(settlement)) {
            problems.add("SETTLE_37");
        }
        if (rule38Amount(settlement)) {
            problems.add("SETTLE_38");
        }
        if (rule39LimitAmount(settlement)) {
            problems.add("SETTLE_39");
        }
        if (rule40Attempts(settlement)) {
            problems.add("SETTLE_40");
        }
        if (rule41FeeAmount(settlement)) {
            problems.add("SETTLE_41");
        }
        if (rule42RatePercent(settlement)) {
            problems.add("SETTLE_42");
        }
        if (rule43Term(settlement)) {
            problems.add("SETTLE_43");
        }
        if (rule44Score(settlement)) {
            problems.add("SETTLE_44");
        }
        if (rule45Priority(settlement)) {
            problems.add("SETTLE_45");
        }
        if (rule46Amount(settlement)) {
            problems.add("SETTLE_46");
        }
        if (rule47LimitAmount(settlement)) {
            problems.add("SETTLE_47");
        }
        if (rule48Attempts(settlement)) {
            problems.add("SETTLE_48");
        }
        if (rule49FeeAmount(settlement)) {
            problems.add("SETTLE_49");
        }
        if (rule50RatePercent(settlement)) {
            problems.add("SETTLE_50");
        }
        if (rule51Term(settlement)) {
            problems.add("SETTLE_51");
        }
        if (rule52Score(settlement)) {
            problems.add("SETTLE_52");
        }
        if (rule53Priority(settlement)) {
            problems.add("SETTLE_53");
        }
        if (rule54Amount(settlement)) {
            problems.add("SETTLE_54");
        }
        if (rule55LimitAmount(settlement)) {
            problems.add("SETTLE_55");
        }
        if (rule56Attempts(settlement)) {
            problems.add("SETTLE_56");
        }
        if (rule57FeeAmount(settlement)) {
            problems.add("SETTLE_57");
        }
        if (rule58RatePercent(settlement)) {
            problems.add("SETTLE_58");
        }
        if (rule59Term(settlement)) {
            problems.add("SETTLE_59");
        }
        if (rule60Score(settlement)) {
            problems.add("SETTLE_60");
        }
        if (rule61Priority(settlement)) {
            problems.add("SETTLE_61");
        }
        if (rule62Amount(settlement)) {
            problems.add("SETTLE_62");
        }
        if (rule63LimitAmount(settlement)) {
            problems.add("SETTLE_63");
        }
        if (rule64Attempts(settlement)) {
            problems.add("SETTLE_64");
        }
        if (rule65FeeAmount(settlement)) {
            problems.add("SETTLE_65");
        }
        if (rule66RatePercent(settlement)) {
            problems.add("SETTLE_66");
        }
        if (rule67Term(settlement)) {
            problems.add("SETTLE_67");
        }
        if (rule68Score(settlement)) {
            problems.add("SETTLE_68");
        }
        if (rule69Priority(settlement)) {
            problems.add("SETTLE_69");
        }
        if (rule70Amount(settlement)) {
            problems.add("SETTLE_70");
        }
        if (rule71LimitAmount(settlement)) {
            problems.add("SETTLE_71");
        }
        if (rule72Attempts(settlement)) {
            problems.add("SETTLE_72");
        }
        if (rule73FeeAmount(settlement)) {
            problems.add("SETTLE_73");
        }
        if (rule74RatePercent(settlement)) {
            problems.add("SETTLE_74");
        }
        if (rule75Term(settlement)) {
            problems.add("SETTLE_75");
        }
        if (rule76Score(settlement)) {
            problems.add("SETTLE_76");
        }
        if (rule77Priority(settlement)) {
            problems.add("SETTLE_77");
        }
        if (rule78Amount(settlement)) {
            problems.add("SETTLE_78");
        }
        if (rule79LimitAmount(settlement)) {
            problems.add("SETTLE_79");
        }
        if (rule80Attempts(settlement)) {
            problems.add("SETTLE_80");
        }
        if (rule81FeeAmount(settlement)) {
            problems.add("SETTLE_81");
        }
        if (rule82RatePercent(settlement)) {
            problems.add("SETTLE_82");
        }
        if (rule83Term(settlement)) {
            problems.add("SETTLE_83");
        }
        if (rule84Score(settlement)) {
            problems.add("SETTLE_84");
        }
        if (rule85Priority(settlement)) {
            problems.add("SETTLE_85");
        }
        if (rule86Amount(settlement)) {
            problems.add("SETTLE_86");
        }
        if (rule87LimitAmount(settlement)) {
            problems.add("SETTLE_87");
        }
        if (rule88Attempts(settlement)) {
            problems.add("SETTLE_88");
        }
        if (rule89FeeAmount(settlement)) {
            problems.add("SETTLE_89");
        }
        if (rule90RatePercent(settlement)) {
            problems.add("SETTLE_90");
        }
        if (rule91Term(settlement)) {
            problems.add("SETTLE_91");
        }
        if (rule92Score(settlement)) {
            problems.add("SETTLE_92");
        }
        if (rule93Priority(settlement)) {
            problems.add("SETTLE_93");
        }
        if (rule94Amount(settlement)) {
            problems.add("SETTLE_94");
        }
        if (rule95LimitAmount(settlement)) {
            problems.add("SETTLE_95");
        }
        if (rule96Attempts(settlement)) {
            problems.add("SETTLE_96");
        }
        if (rule97FeeAmount(settlement)) {
            problems.add("SETTLE_97");
        }
        if (rule98RatePercent(settlement)) {
            problems.add("SETTLE_98");
        }
        return problems;
    }

    /** SETTLE_01: feeAmount < 1000. */
    boolean rule1FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_02: ratePercent >= 12.29. */
    boolean rule2RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("12.29")) >= 0;
    }

    /** SETTLE_03: term < 4. */
    boolean rule3Term(Settlement settlement) {
        return settlement.getTerm() < 4;
    }

    /** SETTLE_04: score >= 6. */
    boolean rule4Score(Settlement settlement) {
        return settlement.getScore() >= 6;
    }

    /** SETTLE_05: priority > 17. */
    boolean rule5Priority(Settlement settlement) {
        return settlement.getPriority() > 17;
    }

    /** SETTLE_06: amount < 5000. */
    boolean rule6Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_07: limitAmount < 10000. */
    boolean rule7LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_08: attempts >= 36. */
    boolean rule8Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 36;
    }

    /** SETTLE_09: feeAmount > 2500. */
    boolean rule9FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_10: ratePercent >= 21.85. */
    boolean rule10RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("21.85")) >= 0;
    }

    /** SETTLE_11: term > 38. */
    boolean rule11Term(Settlement settlement) {
        return settlement.getTerm() > 38;
    }

    /** SETTLE_12: score < 36. */
    boolean rule12Score(Settlement settlement) {
        return settlement.getScore() < 36;
    }

    /** SETTLE_13: priority >= 31. */
    boolean rule13Priority(Settlement settlement) {
        return settlement.getPriority() >= 31;
    }

    /** SETTLE_14: amount < 10000. */
    boolean rule14Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_15: limitAmount > 25000. */
    boolean rule15LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_16: attempts > 21. */
    boolean rule16Attempts(Settlement settlement) {
        return settlement.getAttempts() > 21;
    }

    /** SETTLE_17: feeAmount > 25000. */
    boolean rule17FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_18: ratePercent > 10.81. */
    boolean rule18RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("10.81")) > 0;
    }

    /** SETTLE_19: term > 28. */
    boolean rule19Term(Settlement settlement) {
        return settlement.getTerm() > 28;
    }

    /** SETTLE_20: score < 27. */
    boolean rule20Score(Settlement settlement) {
        return settlement.getScore() < 27;
    }

    /** SETTLE_21: priority < 14. */
    boolean rule21Priority(Settlement settlement) {
        return settlement.getPriority() < 14;
    }

    /** SETTLE_22: amount > 1000. */
    boolean rule22Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_23: limitAmount < 5000. */
    boolean rule23LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_24: attempts < 6. */
    boolean rule24Attempts(Settlement settlement) {
        return settlement.getAttempts() < 6;
    }

    /** SETTLE_25: feeAmount > 5000. */
    boolean rule25FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_26: ratePercent > 6.73. */
    boolean rule26RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("6.73")) > 0;
    }

    /** SETTLE_27: term > 10. */
    boolean rule27Term(Settlement settlement) {
        return settlement.getTerm() > 10;
    }

    /** SETTLE_28: score < 34. */
    boolean rule28Score(Settlement settlement) {
        return settlement.getScore() < 34;
    }

    /** SETTLE_29: priority > 27. */
    boolean rule29Priority(Settlement settlement) {
        return settlement.getPriority() > 27;
    }

    /** SETTLE_30: amount > 25000. */
    boolean rule30Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_31: limitAmount < 1000. */
    boolean rule31LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_32: attempts < 6. */
    boolean rule32Attempts(Settlement settlement) {
        return settlement.getAttempts() < 6;
    }

    /** SETTLE_33: feeAmount >= 25000. */
    boolean rule33FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_34: ratePercent < 21.02. */
    boolean rule34RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("21.02")) < 0;
    }

    /** SETTLE_35: term > 20. */
    boolean rule35Term(Settlement settlement) {
        return settlement.getTerm() > 20;
    }

    /** SETTLE_36: score > 9. */
    boolean rule36Score(Settlement settlement) {
        return settlement.getScore() > 9;
    }

    /** SETTLE_37: priority < 19. */
    boolean rule37Priority(Settlement settlement) {
        return settlement.getPriority() < 19;
    }

    /** SETTLE_38: amount > 500. */
    boolean rule38Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_39: limitAmount < 2500. */
    boolean rule39LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_40: attempts < 3. */
    boolean rule40Attempts(Settlement settlement) {
        return settlement.getAttempts() < 3;
    }

    /** SETTLE_41: feeAmount < 500. */
    boolean rule41FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_42: ratePercent < 24.95. */
    boolean rule42RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("24.95")) < 0;
    }

    /** SETTLE_43: term > 7. */
    boolean rule43Term(Settlement settlement) {
        return settlement.getTerm() > 7;
    }

    /** SETTLE_44: score >= 16. */
    boolean rule44Score(Settlement settlement) {
        return settlement.getScore() >= 16;
    }

    /** SETTLE_45: priority >= 31. */
    boolean rule45Priority(Settlement settlement) {
        return settlement.getPriority() >= 31;
    }

    /** SETTLE_46: amount >= 5000. */
    boolean rule46Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_47: limitAmount >= 10000. */
    boolean rule47LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_48: attempts < 17. */
    boolean rule48Attempts(Settlement settlement) {
        return settlement.getAttempts() < 17;
    }

    /** SETTLE_49: feeAmount < 25000. */
    boolean rule49FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_50: ratePercent > 29.77. */
    boolean rule50RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("29.77")) > 0;
    }

    /** SETTLE_51: term >= 39. */
    boolean rule51Term(Settlement settlement) {
        return settlement.getTerm() >= 39;
    }

    /** SETTLE_52: score > 36. */
    boolean rule52Score(Settlement settlement) {
        return settlement.getScore() > 36;
    }

    /** SETTLE_53: priority >= 7. */
    boolean rule53Priority(Settlement settlement) {
        return settlement.getPriority() >= 7;
    }

    /** SETTLE_54: amount > 1000. */
    boolean rule54Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_55: limitAmount > 10000. */
    boolean rule55LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SETTLE_56: attempts < 4. */
    boolean rule56Attempts(Settlement settlement) {
        return settlement.getAttempts() < 4;
    }

    /** SETTLE_57: feeAmount > 1000. */
    boolean rule57FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_58: ratePercent > 7.26. */
    boolean rule58RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("7.26")) > 0;
    }

    /** SETTLE_59: term < 40. */
    boolean rule59Term(Settlement settlement) {
        return settlement.getTerm() < 40;
    }

    /** SETTLE_60: score < 3. */
    boolean rule60Score(Settlement settlement) {
        return settlement.getScore() < 3;
    }

    /** SETTLE_61: priority < 23. */
    boolean rule61Priority(Settlement settlement) {
        return settlement.getPriority() < 23;
    }

    /** SETTLE_62: amount > 2500. */
    boolean rule62Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_63: limitAmount > 10000. */
    boolean rule63LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SETTLE_64: attempts > 40. */
    boolean rule64Attempts(Settlement settlement) {
        return settlement.getAttempts() > 40;
    }

    /** SETTLE_65: feeAmount > 500. */
    boolean rule65FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_66: ratePercent >= 11.18. */
    boolean rule66RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("11.18")) >= 0;
    }

    /** SETTLE_67: term < 26. */
    boolean rule67Term(Settlement settlement) {
        return settlement.getTerm() < 26;
    }

    /** SETTLE_68: score < 22. */
    boolean rule68Score(Settlement settlement) {
        return settlement.getScore() < 22;
    }

    /** SETTLE_69: priority >= 22. */
    boolean rule69Priority(Settlement settlement) {
        return settlement.getPriority() >= 22;
    }

    /** SETTLE_70: amount < 2500. */
    boolean rule70Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_71: limitAmount >= 5000. */
    boolean rule71LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_72: attempts < 33. */
    boolean rule72Attempts(Settlement settlement) {
        return settlement.getAttempts() < 33;
    }

    /** SETTLE_73: feeAmount < 1000. */
    boolean rule73FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_74: ratePercent >= 0.62. */
    boolean rule74RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("0.62")) >= 0;
    }

    /** SETTLE_75: term < 29. */
    boolean rule75Term(Settlement settlement) {
        return settlement.getTerm() < 29;
    }

    /** SETTLE_76: score >= 36. */
    boolean rule76Score(Settlement settlement) {
        return settlement.getScore() >= 36;
    }

    /** SETTLE_77: priority > 15. */
    boolean rule77Priority(Settlement settlement) {
        return settlement.getPriority() > 15;
    }

    /** SETTLE_78: amount > 10000. */
    boolean rule78Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SETTLE_79: limitAmount >= 25000. */
    boolean rule79LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_80: attempts < 39. */
    boolean rule80Attempts(Settlement settlement) {
        return settlement.getAttempts() < 39;
    }

    /** SETTLE_81: feeAmount > 500. */
    boolean rule81FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_82: ratePercent > 6.96. */
    boolean rule82RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("6.96")) > 0;
    }

    /** SETTLE_83: term > 7. */
    boolean rule83Term(Settlement settlement) {
        return settlement.getTerm() > 7;
    }

    /** SETTLE_84: score < 6. */
    boolean rule84Score(Settlement settlement) {
        return settlement.getScore() < 6;
    }

    /** SETTLE_85: priority > 10. */
    boolean rule85Priority(Settlement settlement) {
        return settlement.getPriority() > 10;
    }

    /** SETTLE_86: amount >= 25000. */
    boolean rule86Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_87: limitAmount < 500. */
    boolean rule87LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_88: attempts < 37. */
    boolean rule88Attempts(Settlement settlement) {
        return settlement.getAttempts() < 37;
    }

    /** SETTLE_89: feeAmount < 1000. */
    boolean rule89FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_90: ratePercent >= 21.99. */
    boolean rule90RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("21.99")) >= 0;
    }

    /** SETTLE_91: term > 39. */
    boolean rule91Term(Settlement settlement) {
        return settlement.getTerm() > 39;
    }

    /** SETTLE_92: score >= 10. */
    boolean rule92Score(Settlement settlement) {
        return settlement.getScore() >= 10;
    }

    /** SETTLE_93: priority < 4. */
    boolean rule93Priority(Settlement settlement) {
        return settlement.getPriority() < 4;
    }

    /** SETTLE_94: amount < 25000. */
    boolean rule94Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_95: limitAmount >= 25000. */
    boolean rule95LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_96: attempts >= 31. */
    boolean rule96Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 31;
    }

    /** SETTLE_97: feeAmount < 10000. */
    boolean rule97FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_98: ratePercent >= 11.18. */
    boolean rule98RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("11.18")) >= 0;
    }
}
