package com.ovenstead.cards.admin3.service;

import com.ovenstead.cards.admin3.domain.Settlement;
import com.ovenstead.cards.admin3.repository.SettlementRepository;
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
        if (rule1Priority(settlement)) {
            problems.add("SETTLE_01");
        }
        if (rule2Term(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3Score(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4Attempts(settlement)) {
            problems.add("SETTLE_04");
        }
        if (rule5Amount(settlement)) {
            problems.add("SETTLE_05");
        }
        if (rule6LimitAmount(settlement)) {
            problems.add("SETTLE_06");
        }
        if (rule7RatePercent(settlement)) {
            problems.add("SETTLE_07");
        }
        if (rule8FeeAmount(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9Priority(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10Term(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11Score(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12Attempts(settlement)) {
            problems.add("SETTLE_12");
        }
        if (rule13Amount(settlement)) {
            problems.add("SETTLE_13");
        }
        if (rule14LimitAmount(settlement)) {
            problems.add("SETTLE_14");
        }
        if (rule15RatePercent(settlement)) {
            problems.add("SETTLE_15");
        }
        if (rule16FeeAmount(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17Priority(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18Term(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19Score(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20Attempts(settlement)) {
            problems.add("SETTLE_20");
        }
        if (rule21Amount(settlement)) {
            problems.add("SETTLE_21");
        }
        if (rule22LimitAmount(settlement)) {
            problems.add("SETTLE_22");
        }
        if (rule23RatePercent(settlement)) {
            problems.add("SETTLE_23");
        }
        if (rule24FeeAmount(settlement)) {
            problems.add("SETTLE_24");
        }
        if (rule25Priority(settlement)) {
            problems.add("SETTLE_25");
        }
        if (rule26Term(settlement)) {
            problems.add("SETTLE_26");
        }
        if (rule27Score(settlement)) {
            problems.add("SETTLE_27");
        }
        if (rule28Attempts(settlement)) {
            problems.add("SETTLE_28");
        }
        if (rule29Amount(settlement)) {
            problems.add("SETTLE_29");
        }
        if (rule30LimitAmount(settlement)) {
            problems.add("SETTLE_30");
        }
        if (rule31RatePercent(settlement)) {
            problems.add("SETTLE_31");
        }
        if (rule32FeeAmount(settlement)) {
            problems.add("SETTLE_32");
        }
        if (rule33Priority(settlement)) {
            problems.add("SETTLE_33");
        }
        if (rule34Term(settlement)) {
            problems.add("SETTLE_34");
        }
        if (rule35Score(settlement)) {
            problems.add("SETTLE_35");
        }
        if (rule36Attempts(settlement)) {
            problems.add("SETTLE_36");
        }
        if (rule37Amount(settlement)) {
            problems.add("SETTLE_37");
        }
        if (rule38LimitAmount(settlement)) {
            problems.add("SETTLE_38");
        }
        if (rule39RatePercent(settlement)) {
            problems.add("SETTLE_39");
        }
        if (rule40FeeAmount(settlement)) {
            problems.add("SETTLE_40");
        }
        if (rule41Priority(settlement)) {
            problems.add("SETTLE_41");
        }
        if (rule42Term(settlement)) {
            problems.add("SETTLE_42");
        }
        if (rule43Score(settlement)) {
            problems.add("SETTLE_43");
        }
        if (rule44Attempts(settlement)) {
            problems.add("SETTLE_44");
        }
        if (rule45Amount(settlement)) {
            problems.add("SETTLE_45");
        }
        if (rule46LimitAmount(settlement)) {
            problems.add("SETTLE_46");
        }
        if (rule47RatePercent(settlement)) {
            problems.add("SETTLE_47");
        }
        if (rule48FeeAmount(settlement)) {
            problems.add("SETTLE_48");
        }
        if (rule49Priority(settlement)) {
            problems.add("SETTLE_49");
        }
        if (rule50Term(settlement)) {
            problems.add("SETTLE_50");
        }
        if (rule51Score(settlement)) {
            problems.add("SETTLE_51");
        }
        if (rule52Attempts(settlement)) {
            problems.add("SETTLE_52");
        }
        if (rule53Amount(settlement)) {
            problems.add("SETTLE_53");
        }
        if (rule54LimitAmount(settlement)) {
            problems.add("SETTLE_54");
        }
        if (rule55RatePercent(settlement)) {
            problems.add("SETTLE_55");
        }
        if (rule56FeeAmount(settlement)) {
            problems.add("SETTLE_56");
        }
        if (rule57Priority(settlement)) {
            problems.add("SETTLE_57");
        }
        if (rule58Term(settlement)) {
            problems.add("SETTLE_58");
        }
        if (rule59Score(settlement)) {
            problems.add("SETTLE_59");
        }
        if (rule60Attempts(settlement)) {
            problems.add("SETTLE_60");
        }
        if (rule61Amount(settlement)) {
            problems.add("SETTLE_61");
        }
        if (rule62LimitAmount(settlement)) {
            problems.add("SETTLE_62");
        }
        if (rule63RatePercent(settlement)) {
            problems.add("SETTLE_63");
        }
        if (rule64FeeAmount(settlement)) {
            problems.add("SETTLE_64");
        }
        if (rule65Priority(settlement)) {
            problems.add("SETTLE_65");
        }
        if (rule66Term(settlement)) {
            problems.add("SETTLE_66");
        }
        if (rule67Score(settlement)) {
            problems.add("SETTLE_67");
        }
        if (rule68Attempts(settlement)) {
            problems.add("SETTLE_68");
        }
        if (rule69Amount(settlement)) {
            problems.add("SETTLE_69");
        }
        if (rule70LimitAmount(settlement)) {
            problems.add("SETTLE_70");
        }
        if (rule71RatePercent(settlement)) {
            problems.add("SETTLE_71");
        }
        if (rule72FeeAmount(settlement)) {
            problems.add("SETTLE_72");
        }
        if (rule73Priority(settlement)) {
            problems.add("SETTLE_73");
        }
        if (rule74Term(settlement)) {
            problems.add("SETTLE_74");
        }
        if (rule75Score(settlement)) {
            problems.add("SETTLE_75");
        }
        if (rule76Attempts(settlement)) {
            problems.add("SETTLE_76");
        }
        if (rule77Amount(settlement)) {
            problems.add("SETTLE_77");
        }
        if (rule78LimitAmount(settlement)) {
            problems.add("SETTLE_78");
        }
        if (rule79RatePercent(settlement)) {
            problems.add("SETTLE_79");
        }
        if (rule80FeeAmount(settlement)) {
            problems.add("SETTLE_80");
        }
        if (rule81Priority(settlement)) {
            problems.add("SETTLE_81");
        }
        if (rule82Term(settlement)) {
            problems.add("SETTLE_82");
        }
        if (rule83Score(settlement)) {
            problems.add("SETTLE_83");
        }
        if (rule84Attempts(settlement)) {
            problems.add("SETTLE_84");
        }
        if (rule85Amount(settlement)) {
            problems.add("SETTLE_85");
        }
        if (rule86LimitAmount(settlement)) {
            problems.add("SETTLE_86");
        }
        if (rule87RatePercent(settlement)) {
            problems.add("SETTLE_87");
        }
        if (rule88FeeAmount(settlement)) {
            problems.add("SETTLE_88");
        }
        if (rule89Priority(settlement)) {
            problems.add("SETTLE_89");
        }
        if (rule90Term(settlement)) {
            problems.add("SETTLE_90");
        }
        if (rule91Score(settlement)) {
            problems.add("SETTLE_91");
        }
        if (rule92Attempts(settlement)) {
            problems.add("SETTLE_92");
        }
        if (rule93Amount(settlement)) {
            problems.add("SETTLE_93");
        }
        if (rule94LimitAmount(settlement)) {
            problems.add("SETTLE_94");
        }
        if (rule95RatePercent(settlement)) {
            problems.add("SETTLE_95");
        }
        if (rule96FeeAmount(settlement)) {
            problems.add("SETTLE_96");
        }
        if (rule97Priority(settlement)) {
            problems.add("SETTLE_97");
        }
        return problems;
    }

    /** SETTLE_01: priority > 17. */
    boolean rule1Priority(Settlement settlement) {
        return settlement.getPriority() > 17;
    }

    /** SETTLE_02: term < 3. */
    boolean rule2Term(Settlement settlement) {
        return settlement.getTerm() < 3;
    }

    /** SETTLE_03: score >= 2. */
    boolean rule3Score(Settlement settlement) {
        return settlement.getScore() >= 2;
    }

    /** SETTLE_04: attempts < 30. */
    boolean rule4Attempts(Settlement settlement) {
        return settlement.getAttempts() < 30;
    }

    /** SETTLE_05: amount > 500. */
    boolean rule5Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_06: limitAmount >= 10000. */
    boolean rule6LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_07: ratePercent < 3.4. */
    boolean rule7RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("3.4")) < 0;
    }

    /** SETTLE_08: feeAmount > 500. */
    boolean rule8FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_09: priority > 3. */
    boolean rule9Priority(Settlement settlement) {
        return settlement.getPriority() > 3;
    }

    /** SETTLE_10: term > 14. */
    boolean rule10Term(Settlement settlement) {
        return settlement.getTerm() > 14;
    }

    /** SETTLE_11: score < 34. */
    boolean rule11Score(Settlement settlement) {
        return settlement.getScore() < 34;
    }

    /** SETTLE_12: attempts >= 39. */
    boolean rule12Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 39;
    }

    /** SETTLE_13: amount < 250. */
    boolean rule13Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_14: limitAmount > 1000. */
    boolean rule14LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_15: ratePercent > 7.79. */
    boolean rule15RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("7.79")) > 0;
    }

    /** SETTLE_16: feeAmount < 250. */
    boolean rule16FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_17: priority < 32. */
    boolean rule17Priority(Settlement settlement) {
        return settlement.getPriority() < 32;
    }

    /** SETTLE_18: term >= 23. */
    boolean rule18Term(Settlement settlement) {
        return settlement.getTerm() >= 23;
    }

    /** SETTLE_19: score > 4. */
    boolean rule19Score(Settlement settlement) {
        return settlement.getScore() > 4;
    }

    /** SETTLE_20: attempts > 25. */
    boolean rule20Attempts(Settlement settlement) {
        return settlement.getAttempts() > 25;
    }

    /** SETTLE_21: amount >= 1000. */
    boolean rule21Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_22: limitAmount < 500. */
    boolean rule22LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_23: ratePercent >= 15.86. */
    boolean rule23RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("15.86")) >= 0;
    }

    /** SETTLE_24: feeAmount >= 500. */
    boolean rule24FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_25: priority < 17. */
    boolean rule25Priority(Settlement settlement) {
        return settlement.getPriority() < 17;
    }

    /** SETTLE_26: term > 18. */
    boolean rule26Term(Settlement settlement) {
        return settlement.getTerm() > 18;
    }

    /** SETTLE_27: score < 35. */
    boolean rule27Score(Settlement settlement) {
        return settlement.getScore() < 35;
    }

    /** SETTLE_28: attempts >= 37. */
    boolean rule28Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 37;
    }

    /** SETTLE_29: amount > 5000. */
    boolean rule29Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_30: limitAmount > 1000. */
    boolean rule30LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_31: ratePercent < 24.63. */
    boolean rule31RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("24.63")) < 0;
    }

    /** SETTLE_32: feeAmount > 500. */
    boolean rule32FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_33: priority < 30. */
    boolean rule33Priority(Settlement settlement) {
        return settlement.getPriority() < 30;
    }

    /** SETTLE_34: term < 23. */
    boolean rule34Term(Settlement settlement) {
        return settlement.getTerm() < 23;
    }

    /** SETTLE_35: score >= 40. */
    boolean rule35Score(Settlement settlement) {
        return settlement.getScore() >= 40;
    }

    /** SETTLE_36: attempts < 36. */
    boolean rule36Attempts(Settlement settlement) {
        return settlement.getAttempts() < 36;
    }

    /** SETTLE_37: amount < 2500. */
    boolean rule37Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_38: limitAmount >= 250. */
    boolean rule38LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SETTLE_39: ratePercent > 2.19. */
    boolean rule39RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("2.19")) > 0;
    }

    /** SETTLE_40: feeAmount >= 25000. */
    boolean rule40FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_41: priority >= 2. */
    boolean rule41Priority(Settlement settlement) {
        return settlement.getPriority() >= 2;
    }

    /** SETTLE_42: term < 36. */
    boolean rule42Term(Settlement settlement) {
        return settlement.getTerm() < 36;
    }

    /** SETTLE_43: score >= 40. */
    boolean rule43Score(Settlement settlement) {
        return settlement.getScore() >= 40;
    }

    /** SETTLE_44: attempts >= 23. */
    boolean rule44Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 23;
    }

    /** SETTLE_45: amount >= 500. */
    boolean rule45Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_46: limitAmount > 2500. */
    boolean rule46LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_47: ratePercent < 16.78. */
    boolean rule47RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("16.78")) < 0;
    }

    /** SETTLE_48: feeAmount < 2500. */
    boolean rule48FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_49: priority >= 13. */
    boolean rule49Priority(Settlement settlement) {
        return settlement.getPriority() >= 13;
    }

    /** SETTLE_50: term < 2. */
    boolean rule50Term(Settlement settlement) {
        return settlement.getTerm() < 2;
    }

    /** SETTLE_51: score >= 22. */
    boolean rule51Score(Settlement settlement) {
        return settlement.getScore() >= 22;
    }

    /** SETTLE_52: attempts > 12. */
    boolean rule52Attempts(Settlement settlement) {
        return settlement.getAttempts() > 12;
    }

    /** SETTLE_53: amount < 25000. */
    boolean rule53Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_54: limitAmount < 10000. */
    boolean rule54LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_55: ratePercent < 22.1. */
    boolean rule55RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("22.1")) < 0;
    }

    /** SETTLE_56: feeAmount >= 500. */
    boolean rule56FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_57: priority < 15. */
    boolean rule57Priority(Settlement settlement) {
        return settlement.getPriority() < 15;
    }

    /** SETTLE_58: term >= 8. */
    boolean rule58Term(Settlement settlement) {
        return settlement.getTerm() >= 8;
    }

    /** SETTLE_59: score > 7. */
    boolean rule59Score(Settlement settlement) {
        return settlement.getScore() > 7;
    }

    /** SETTLE_60: attempts >= 19. */
    boolean rule60Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 19;
    }

    /** SETTLE_61: amount < 2500. */
    boolean rule61Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_62: limitAmount >= 5000. */
    boolean rule62LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_63: ratePercent >= 28.47. */
    boolean rule63RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("28.47")) >= 0;
    }

    /** SETTLE_64: feeAmount >= 1000. */
    boolean rule64FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_65: priority >= 9. */
    boolean rule65Priority(Settlement settlement) {
        return settlement.getPriority() >= 9;
    }

    /** SETTLE_66: term < 24. */
    boolean rule66Term(Settlement settlement) {
        return settlement.getTerm() < 24;
    }

    /** SETTLE_67: score < 27. */
    boolean rule67Score(Settlement settlement) {
        return settlement.getScore() < 27;
    }

    /** SETTLE_68: attempts < 6. */
    boolean rule68Attempts(Settlement settlement) {
        return settlement.getAttempts() < 6;
    }

    /** SETTLE_69: amount >= 1000. */
    boolean rule69Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_70: limitAmount >= 1000. */
    boolean rule70LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_71: ratePercent >= 9.66. */
    boolean rule71RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("9.66")) >= 0;
    }

    /** SETTLE_72: feeAmount >= 2500. */
    boolean rule72FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_73: priority >= 6. */
    boolean rule73Priority(Settlement settlement) {
        return settlement.getPriority() >= 6;
    }

    /** SETTLE_74: term < 11. */
    boolean rule74Term(Settlement settlement) {
        return settlement.getTerm() < 11;
    }

    /** SETTLE_75: score < 14. */
    boolean rule75Score(Settlement settlement) {
        return settlement.getScore() < 14;
    }

    /** SETTLE_76: attempts > 38. */
    boolean rule76Attempts(Settlement settlement) {
        return settlement.getAttempts() > 38;
    }

    /** SETTLE_77: amount >= 10000. */
    boolean rule77Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_78: limitAmount > 2500. */
    boolean rule78LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_79: ratePercent < 13.39. */
    boolean rule79RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("13.39")) < 0;
    }

    /** SETTLE_80: feeAmount >= 2500. */
    boolean rule80FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_81: priority > 10. */
    boolean rule81Priority(Settlement settlement) {
        return settlement.getPriority() > 10;
    }

    /** SETTLE_82: term < 37. */
    boolean rule82Term(Settlement settlement) {
        return settlement.getTerm() < 37;
    }

    /** SETTLE_83: score < 32. */
    boolean rule83Score(Settlement settlement) {
        return settlement.getScore() < 32;
    }

    /** SETTLE_84: attempts > 3. */
    boolean rule84Attempts(Settlement settlement) {
        return settlement.getAttempts() > 3;
    }

    /** SETTLE_85: amount > 1000. */
    boolean rule85Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SETTLE_86: limitAmount < 10000. */
    boolean rule86LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_87: ratePercent > 22.84. */
    boolean rule87RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("22.84")) > 0;
    }

    /** SETTLE_88: feeAmount < 10000. */
    boolean rule88FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_89: priority >= 26. */
    boolean rule89Priority(Settlement settlement) {
        return settlement.getPriority() >= 26;
    }

    /** SETTLE_90: term > 12. */
    boolean rule90Term(Settlement settlement) {
        return settlement.getTerm() > 12;
    }

    /** SETTLE_91: score >= 38. */
    boolean rule91Score(Settlement settlement) {
        return settlement.getScore() >= 38;
    }

    /** SETTLE_92: attempts >= 22. */
    boolean rule92Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 22;
    }

    /** SETTLE_93: amount > 5000. */
    boolean rule93Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SETTLE_94: limitAmount < 250. */
    boolean rule94LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_95: ratePercent >= 27.94. */
    boolean rule95RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("27.94")) >= 0;
    }

    /** SETTLE_96: feeAmount >= 1000. */
    boolean rule96FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_97: priority < 16. */
    boolean rule97Priority(Settlement settlement) {
        return settlement.getPriority() < 16;
    }
}
