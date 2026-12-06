package com.ovenstead.cards.insights2.service;

import com.ovenstead.cards.insights2.domain.Settlement;
import com.ovenstead.cards.insights2.repository.SettlementRepository;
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
        if (rule1Score(settlement)) {
            problems.add("SETTLE_01");
        }
        if (rule2Priority(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3FeeAmount(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4Attempts(settlement)) {
            problems.add("SETTLE_04");
        }
        if (rule5LimitAmount(settlement)) {
            problems.add("SETTLE_05");
        }
        if (rule6Term(settlement)) {
            problems.add("SETTLE_06");
        }
        if (rule7RatePercent(settlement)) {
            problems.add("SETTLE_07");
        }
        if (rule8Amount(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9Score(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10Priority(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11FeeAmount(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12Attempts(settlement)) {
            problems.add("SETTLE_12");
        }
        if (rule13LimitAmount(settlement)) {
            problems.add("SETTLE_13");
        }
        if (rule14Term(settlement)) {
            problems.add("SETTLE_14");
        }
        if (rule15RatePercent(settlement)) {
            problems.add("SETTLE_15");
        }
        if (rule16Amount(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17Score(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18Priority(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19FeeAmount(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20Attempts(settlement)) {
            problems.add("SETTLE_20");
        }
        if (rule21LimitAmount(settlement)) {
            problems.add("SETTLE_21");
        }
        if (rule22Term(settlement)) {
            problems.add("SETTLE_22");
        }
        if (rule23RatePercent(settlement)) {
            problems.add("SETTLE_23");
        }
        if (rule24Amount(settlement)) {
            problems.add("SETTLE_24");
        }
        if (rule25Score(settlement)) {
            problems.add("SETTLE_25");
        }
        if (rule26Priority(settlement)) {
            problems.add("SETTLE_26");
        }
        if (rule27FeeAmount(settlement)) {
            problems.add("SETTLE_27");
        }
        if (rule28Attempts(settlement)) {
            problems.add("SETTLE_28");
        }
        if (rule29LimitAmount(settlement)) {
            problems.add("SETTLE_29");
        }
        if (rule30Term(settlement)) {
            problems.add("SETTLE_30");
        }
        if (rule31RatePercent(settlement)) {
            problems.add("SETTLE_31");
        }
        if (rule32Amount(settlement)) {
            problems.add("SETTLE_32");
        }
        if (rule33Score(settlement)) {
            problems.add("SETTLE_33");
        }
        if (rule34Priority(settlement)) {
            problems.add("SETTLE_34");
        }
        if (rule35FeeAmount(settlement)) {
            problems.add("SETTLE_35");
        }
        if (rule36Attempts(settlement)) {
            problems.add("SETTLE_36");
        }
        if (rule37LimitAmount(settlement)) {
            problems.add("SETTLE_37");
        }
        if (rule38Term(settlement)) {
            problems.add("SETTLE_38");
        }
        if (rule39RatePercent(settlement)) {
            problems.add("SETTLE_39");
        }
        if (rule40Amount(settlement)) {
            problems.add("SETTLE_40");
        }
        if (rule41Score(settlement)) {
            problems.add("SETTLE_41");
        }
        if (rule42Priority(settlement)) {
            problems.add("SETTLE_42");
        }
        if (rule43FeeAmount(settlement)) {
            problems.add("SETTLE_43");
        }
        if (rule44Attempts(settlement)) {
            problems.add("SETTLE_44");
        }
        if (rule45LimitAmount(settlement)) {
            problems.add("SETTLE_45");
        }
        if (rule46Term(settlement)) {
            problems.add("SETTLE_46");
        }
        if (rule47RatePercent(settlement)) {
            problems.add("SETTLE_47");
        }
        if (rule48Amount(settlement)) {
            problems.add("SETTLE_48");
        }
        if (rule49Score(settlement)) {
            problems.add("SETTLE_49");
        }
        if (rule50Priority(settlement)) {
            problems.add("SETTLE_50");
        }
        if (rule51FeeAmount(settlement)) {
            problems.add("SETTLE_51");
        }
        if (rule52Attempts(settlement)) {
            problems.add("SETTLE_52");
        }
        if (rule53LimitAmount(settlement)) {
            problems.add("SETTLE_53");
        }
        if (rule54Term(settlement)) {
            problems.add("SETTLE_54");
        }
        if (rule55RatePercent(settlement)) {
            problems.add("SETTLE_55");
        }
        if (rule56Amount(settlement)) {
            problems.add("SETTLE_56");
        }
        if (rule57Score(settlement)) {
            problems.add("SETTLE_57");
        }
        if (rule58Priority(settlement)) {
            problems.add("SETTLE_58");
        }
        if (rule59FeeAmount(settlement)) {
            problems.add("SETTLE_59");
        }
        if (rule60Attempts(settlement)) {
            problems.add("SETTLE_60");
        }
        if (rule61LimitAmount(settlement)) {
            problems.add("SETTLE_61");
        }
        if (rule62Term(settlement)) {
            problems.add("SETTLE_62");
        }
        if (rule63RatePercent(settlement)) {
            problems.add("SETTLE_63");
        }
        if (rule64Amount(settlement)) {
            problems.add("SETTLE_64");
        }
        if (rule65Score(settlement)) {
            problems.add("SETTLE_65");
        }
        if (rule66Priority(settlement)) {
            problems.add("SETTLE_66");
        }
        if (rule67FeeAmount(settlement)) {
            problems.add("SETTLE_67");
        }
        if (rule68Attempts(settlement)) {
            problems.add("SETTLE_68");
        }
        if (rule69LimitAmount(settlement)) {
            problems.add("SETTLE_69");
        }
        if (rule70Term(settlement)) {
            problems.add("SETTLE_70");
        }
        if (rule71RatePercent(settlement)) {
            problems.add("SETTLE_71");
        }
        if (rule72Amount(settlement)) {
            problems.add("SETTLE_72");
        }
        if (rule73Score(settlement)) {
            problems.add("SETTLE_73");
        }
        if (rule74Priority(settlement)) {
            problems.add("SETTLE_74");
        }
        if (rule75FeeAmount(settlement)) {
            problems.add("SETTLE_75");
        }
        if (rule76Attempts(settlement)) {
            problems.add("SETTLE_76");
        }
        if (rule77LimitAmount(settlement)) {
            problems.add("SETTLE_77");
        }
        if (rule78Term(settlement)) {
            problems.add("SETTLE_78");
        }
        if (rule79RatePercent(settlement)) {
            problems.add("SETTLE_79");
        }
        if (rule80Amount(settlement)) {
            problems.add("SETTLE_80");
        }
        if (rule81Score(settlement)) {
            problems.add("SETTLE_81");
        }
        if (rule82Priority(settlement)) {
            problems.add("SETTLE_82");
        }
        if (rule83FeeAmount(settlement)) {
            problems.add("SETTLE_83");
        }
        if (rule84Attempts(settlement)) {
            problems.add("SETTLE_84");
        }
        if (rule85LimitAmount(settlement)) {
            problems.add("SETTLE_85");
        }
        if (rule86Term(settlement)) {
            problems.add("SETTLE_86");
        }
        if (rule87RatePercent(settlement)) {
            problems.add("SETTLE_87");
        }
        if (rule88Amount(settlement)) {
            problems.add("SETTLE_88");
        }
        if (rule89Score(settlement)) {
            problems.add("SETTLE_89");
        }
        if (rule90Priority(settlement)) {
            problems.add("SETTLE_90");
        }
        if (rule91FeeAmount(settlement)) {
            problems.add("SETTLE_91");
        }
        if (rule92Attempts(settlement)) {
            problems.add("SETTLE_92");
        }
        if (rule93LimitAmount(settlement)) {
            problems.add("SETTLE_93");
        }
        if (rule94Term(settlement)) {
            problems.add("SETTLE_94");
        }
        if (rule95RatePercent(settlement)) {
            problems.add("SETTLE_95");
        }
        if (rule96Amount(settlement)) {
            problems.add("SETTLE_96");
        }
        if (rule97Score(settlement)) {
            problems.add("SETTLE_97");
        }
        if (rule98Priority(settlement)) {
            problems.add("SETTLE_98");
        }
        return problems;
    }

    /** SETTLE_01: score > 7. */
    boolean rule1Score(Settlement settlement) {
        return settlement.getScore() > 7;
    }

    /** SETTLE_02: priority >= 19. */
    boolean rule2Priority(Settlement settlement) {
        return settlement.getPriority() >= 19;
    }

    /** SETTLE_03: feeAmount > 25000. */
    boolean rule3FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_04: attempts >= 9. */
    boolean rule4Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 9;
    }

    /** SETTLE_05: limitAmount >= 500. */
    boolean rule5LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_06: term > 18. */
    boolean rule6Term(Settlement settlement) {
        return settlement.getTerm() > 18;
    }

    /** SETTLE_07: ratePercent > 9.74. */
    boolean rule7RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("9.74")) > 0;
    }

    /** SETTLE_08: amount < 5000. */
    boolean rule8Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_09: score >= 25. */
    boolean rule9Score(Settlement settlement) {
        return settlement.getScore() >= 25;
    }

    /** SETTLE_10: priority > 31. */
    boolean rule10Priority(Settlement settlement) {
        return settlement.getPriority() > 31;
    }

    /** SETTLE_11: feeAmount > 10000. */
    boolean rule11FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SETTLE_12: attempts > 13. */
    boolean rule12Attempts(Settlement settlement) {
        return settlement.getAttempts() > 13;
    }

    /** SETTLE_13: limitAmount >= 25000. */
    boolean rule13LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_14: term < 24. */
    boolean rule14Term(Settlement settlement) {
        return settlement.getTerm() < 24;
    }

    /** SETTLE_15: ratePercent >= 1.96. */
    boolean rule15RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("1.96")) >= 0;
    }

    /** SETTLE_16: amount < 250. */
    boolean rule16Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_17: score < 28. */
    boolean rule17Score(Settlement settlement) {
        return settlement.getScore() < 28;
    }

    /** SETTLE_18: priority >= 5. */
    boolean rule18Priority(Settlement settlement) {
        return settlement.getPriority() >= 5;
    }

    /** SETTLE_19: feeAmount >= 2500. */
    boolean rule19FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_20: attempts < 27. */
    boolean rule20Attempts(Settlement settlement) {
        return settlement.getAttempts() < 27;
    }

    /** SETTLE_21: limitAmount >= 5000. */
    boolean rule21LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_22: term >= 29. */
    boolean rule22Term(Settlement settlement) {
        return settlement.getTerm() >= 29;
    }

    /** SETTLE_23: ratePercent >= 12.98. */
    boolean rule23RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("12.98")) >= 0;
    }

    /** SETTLE_24: amount >= 25000. */
    boolean rule24Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_25: score > 21. */
    boolean rule25Score(Settlement settlement) {
        return settlement.getScore() > 21;
    }

    /** SETTLE_26: priority < 22. */
    boolean rule26Priority(Settlement settlement) {
        return settlement.getPriority() < 22;
    }

    /** SETTLE_27: feeAmount < 25000. */
    boolean rule27FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_28: attempts > 24. */
    boolean rule28Attempts(Settlement settlement) {
        return settlement.getAttempts() > 24;
    }

    /** SETTLE_29: limitAmount >= 2500. */
    boolean rule29LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_30: term > 4. */
    boolean rule30Term(Settlement settlement) {
        return settlement.getTerm() > 4;
    }

    /** SETTLE_31: ratePercent > 18.04. */
    boolean rule31RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("18.04")) > 0;
    }

    /** SETTLE_32: amount >= 500. */
    boolean rule32Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_33: score < 14. */
    boolean rule33Score(Settlement settlement) {
        return settlement.getScore() < 14;
    }

    /** SETTLE_34: priority >= 34. */
    boolean rule34Priority(Settlement settlement) {
        return settlement.getPriority() >= 34;
    }

    /** SETTLE_35: feeAmount < 250. */
    boolean rule35FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_36: attempts > 25. */
    boolean rule36Attempts(Settlement settlement) {
        return settlement.getAttempts() > 25;
    }

    /** SETTLE_37: limitAmount >= 1000. */
    boolean rule37LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_38: term >= 26. */
    boolean rule38Term(Settlement settlement) {
        return settlement.getTerm() >= 26;
    }

    /** SETTLE_39: ratePercent < 24.49. */
    boolean rule39RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("24.49")) < 0;
    }

    /** SETTLE_40: amount > 25000. */
    boolean rule40Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_41: score > 31. */
    boolean rule41Score(Settlement settlement) {
        return settlement.getScore() > 31;
    }

    /** SETTLE_42: priority > 31. */
    boolean rule42Priority(Settlement settlement) {
        return settlement.getPriority() > 31;
    }

    /** SETTLE_43: feeAmount >= 250. */
    boolean rule43FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SETTLE_44: attempts > 38. */
    boolean rule44Attempts(Settlement settlement) {
        return settlement.getAttempts() > 38;
    }

    /** SETTLE_45: limitAmount < 2500. */
    boolean rule45LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_46: term >= 7. */
    boolean rule46Term(Settlement settlement) {
        return settlement.getTerm() >= 7;
    }

    /** SETTLE_47: ratePercent >= 17.66. */
    boolean rule47RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("17.66")) >= 0;
    }

    /** SETTLE_48: amount > 250. */
    boolean rule48Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_49: score > 29. */
    boolean rule49Score(Settlement settlement) {
        return settlement.getScore() > 29;
    }

    /** SETTLE_50: priority >= 22. */
    boolean rule50Priority(Settlement settlement) {
        return settlement.getPriority() >= 22;
    }

    /** SETTLE_51: feeAmount >= 10000. */
    boolean rule51FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_52: attempts < 37. */
    boolean rule52Attempts(Settlement settlement) {
        return settlement.getAttempts() < 37;
    }

    /** SETTLE_53: limitAmount >= 1000. */
    boolean rule53LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_54: term < 17. */
    boolean rule54Term(Settlement settlement) {
        return settlement.getTerm() < 17;
    }

    /** SETTLE_55: ratePercent > 1.97. */
    boolean rule55RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("1.97")) > 0;
    }

    /** SETTLE_56: amount >= 500. */
    boolean rule56Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_57: score > 13. */
    boolean rule57Score(Settlement settlement) {
        return settlement.getScore() > 13;
    }

    /** SETTLE_58: priority < 7. */
    boolean rule58Priority(Settlement settlement) {
        return settlement.getPriority() < 7;
    }

    /** SETTLE_59: feeAmount < 2500. */
    boolean rule59FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_60: attempts < 26. */
    boolean rule60Attempts(Settlement settlement) {
        return settlement.getAttempts() < 26;
    }

    /** SETTLE_61: limitAmount < 500. */
    boolean rule61LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_62: term >= 5. */
    boolean rule62Term(Settlement settlement) {
        return settlement.getTerm() >= 5;
    }

    /** SETTLE_63: ratePercent < 6.26. */
    boolean rule63RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("6.26")) < 0;
    }

    /** SETTLE_64: amount >= 10000. */
    boolean rule64Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_65: score >= 14. */
    boolean rule65Score(Settlement settlement) {
        return settlement.getScore() >= 14;
    }

    /** SETTLE_66: priority > 27. */
    boolean rule66Priority(Settlement settlement) {
        return settlement.getPriority() > 27;
    }

    /** SETTLE_67: feeAmount >= 5000. */
    boolean rule67FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_68: attempts > 24. */
    boolean rule68Attempts(Settlement settlement) {
        return settlement.getAttempts() > 24;
    }

    /** SETTLE_69: limitAmount >= 500. */
    boolean rule69LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_70: term < 32. */
    boolean rule70Term(Settlement settlement) {
        return settlement.getTerm() < 32;
    }

    /** SETTLE_71: ratePercent >= 7.87. */
    boolean rule71RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("7.87")) >= 0;
    }

    /** SETTLE_72: amount < 500. */
    boolean rule72Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_73: score < 36. */
    boolean rule73Score(Settlement settlement) {
        return settlement.getScore() < 36;
    }

    /** SETTLE_74: priority >= 33. */
    boolean rule74Priority(Settlement settlement) {
        return settlement.getPriority() >= 33;
    }

    /** SETTLE_75: feeAmount < 250. */
    boolean rule75FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SETTLE_76: attempts < 10. */
    boolean rule76Attempts(Settlement settlement) {
        return settlement.getAttempts() < 10;
    }

    /** SETTLE_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_78: term > 32. */
    boolean rule78Term(Settlement settlement) {
        return settlement.getTerm() > 32;
    }

    /** SETTLE_79: ratePercent >= 13.73. */
    boolean rule79RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("13.73")) >= 0;
    }

    /** SETTLE_80: amount < 500. */
    boolean rule80Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_81: score >= 7. */
    boolean rule81Score(Settlement settlement) {
        return settlement.getScore() >= 7;
    }

    /** SETTLE_82: priority < 3. */
    boolean rule82Priority(Settlement settlement) {
        return settlement.getPriority() < 3;
    }

    /** SETTLE_83: feeAmount >= 2500. */
    boolean rule83FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_84: attempts >= 33. */
    boolean rule84Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 33;
    }

    /** SETTLE_85: limitAmount >= 2500. */
    boolean rule85LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_86: term >= 22. */
    boolean rule86Term(Settlement settlement) {
        return settlement.getTerm() >= 22;
    }

    /** SETTLE_87: ratePercent < 23.11. */
    boolean rule87RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("23.11")) < 0;
    }

    /** SETTLE_88: amount > 10000. */
    boolean rule88Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SETTLE_89: score >= 15. */
    boolean rule89Score(Settlement settlement) {
        return settlement.getScore() >= 15;
    }

    /** SETTLE_90: priority >= 18. */
    boolean rule90Priority(Settlement settlement) {
        return settlement.getPriority() >= 18;
    }

    /** SETTLE_91: feeAmount >= 1000. */
    boolean rule91FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_92: attempts > 11. */
    boolean rule92Attempts(Settlement settlement) {
        return settlement.getAttempts() > 11;
    }

    /** SETTLE_93: limitAmount < 500. */
    boolean rule93LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_94: term >= 20. */
    boolean rule94Term(Settlement settlement) {
        return settlement.getTerm() >= 20;
    }

    /** SETTLE_95: ratePercent < 28.83. */
    boolean rule95RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("28.83")) < 0;
    }

    /** SETTLE_96: amount > 500. */
    boolean rule96Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_97: score > 16. */
    boolean rule97Score(Settlement settlement) {
        return settlement.getScore() > 16;
    }

    /** SETTLE_98: priority >= 35. */
    boolean rule98Priority(Settlement settlement) {
        return settlement.getPriority() >= 35;
    }
}
