package com.ovenstead.cards.adapter2.service;

import com.ovenstead.cards.adapter2.domain.Settlement;
import com.ovenstead.cards.adapter2.repository.SettlementRepository;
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
        if (rule2RatePercent(settlement)) {
            problems.add("SETTLE_02");
        }
        if (rule3Amount(settlement)) {
            problems.add("SETTLE_03");
        }
        if (rule4Score(settlement)) {
            problems.add("SETTLE_04");
        }
        if (rule5Term(settlement)) {
            problems.add("SETTLE_05");
        }
        if (rule6FeeAmount(settlement)) {
            problems.add("SETTLE_06");
        }
        if (rule7LimitAmount(settlement)) {
            problems.add("SETTLE_07");
        }
        if (rule8Priority(settlement)) {
            problems.add("SETTLE_08");
        }
        if (rule9Attempts(settlement)) {
            problems.add("SETTLE_09");
        }
        if (rule10RatePercent(settlement)) {
            problems.add("SETTLE_10");
        }
        if (rule11Amount(settlement)) {
            problems.add("SETTLE_11");
        }
        if (rule12Score(settlement)) {
            problems.add("SETTLE_12");
        }
        if (rule13Term(settlement)) {
            problems.add("SETTLE_13");
        }
        if (rule14FeeAmount(settlement)) {
            problems.add("SETTLE_14");
        }
        if (rule15LimitAmount(settlement)) {
            problems.add("SETTLE_15");
        }
        if (rule16Priority(settlement)) {
            problems.add("SETTLE_16");
        }
        if (rule17Attempts(settlement)) {
            problems.add("SETTLE_17");
        }
        if (rule18RatePercent(settlement)) {
            problems.add("SETTLE_18");
        }
        if (rule19Amount(settlement)) {
            problems.add("SETTLE_19");
        }
        if (rule20Score(settlement)) {
            problems.add("SETTLE_20");
        }
        if (rule21Term(settlement)) {
            problems.add("SETTLE_21");
        }
        if (rule22FeeAmount(settlement)) {
            problems.add("SETTLE_22");
        }
        if (rule23LimitAmount(settlement)) {
            problems.add("SETTLE_23");
        }
        if (rule24Priority(settlement)) {
            problems.add("SETTLE_24");
        }
        if (rule25Attempts(settlement)) {
            problems.add("SETTLE_25");
        }
        if (rule26RatePercent(settlement)) {
            problems.add("SETTLE_26");
        }
        if (rule27Amount(settlement)) {
            problems.add("SETTLE_27");
        }
        if (rule28Score(settlement)) {
            problems.add("SETTLE_28");
        }
        if (rule29Term(settlement)) {
            problems.add("SETTLE_29");
        }
        if (rule30FeeAmount(settlement)) {
            problems.add("SETTLE_30");
        }
        if (rule31LimitAmount(settlement)) {
            problems.add("SETTLE_31");
        }
        if (rule32Priority(settlement)) {
            problems.add("SETTLE_32");
        }
        if (rule33Attempts(settlement)) {
            problems.add("SETTLE_33");
        }
        if (rule34RatePercent(settlement)) {
            problems.add("SETTLE_34");
        }
        if (rule35Amount(settlement)) {
            problems.add("SETTLE_35");
        }
        if (rule36Score(settlement)) {
            problems.add("SETTLE_36");
        }
        if (rule37Term(settlement)) {
            problems.add("SETTLE_37");
        }
        if (rule38FeeAmount(settlement)) {
            problems.add("SETTLE_38");
        }
        if (rule39LimitAmount(settlement)) {
            problems.add("SETTLE_39");
        }
        if (rule40Priority(settlement)) {
            problems.add("SETTLE_40");
        }
        if (rule41Attempts(settlement)) {
            problems.add("SETTLE_41");
        }
        if (rule42RatePercent(settlement)) {
            problems.add("SETTLE_42");
        }
        if (rule43Amount(settlement)) {
            problems.add("SETTLE_43");
        }
        if (rule44Score(settlement)) {
            problems.add("SETTLE_44");
        }
        if (rule45Term(settlement)) {
            problems.add("SETTLE_45");
        }
        if (rule46FeeAmount(settlement)) {
            problems.add("SETTLE_46");
        }
        if (rule47LimitAmount(settlement)) {
            problems.add("SETTLE_47");
        }
        if (rule48Priority(settlement)) {
            problems.add("SETTLE_48");
        }
        if (rule49Attempts(settlement)) {
            problems.add("SETTLE_49");
        }
        if (rule50RatePercent(settlement)) {
            problems.add("SETTLE_50");
        }
        if (rule51Amount(settlement)) {
            problems.add("SETTLE_51");
        }
        if (rule52Score(settlement)) {
            problems.add("SETTLE_52");
        }
        if (rule53Term(settlement)) {
            problems.add("SETTLE_53");
        }
        if (rule54FeeAmount(settlement)) {
            problems.add("SETTLE_54");
        }
        if (rule55LimitAmount(settlement)) {
            problems.add("SETTLE_55");
        }
        if (rule56Priority(settlement)) {
            problems.add("SETTLE_56");
        }
        if (rule57Attempts(settlement)) {
            problems.add("SETTLE_57");
        }
        if (rule58RatePercent(settlement)) {
            problems.add("SETTLE_58");
        }
        if (rule59Amount(settlement)) {
            problems.add("SETTLE_59");
        }
        if (rule60Score(settlement)) {
            problems.add("SETTLE_60");
        }
        if (rule61Term(settlement)) {
            problems.add("SETTLE_61");
        }
        if (rule62FeeAmount(settlement)) {
            problems.add("SETTLE_62");
        }
        if (rule63LimitAmount(settlement)) {
            problems.add("SETTLE_63");
        }
        if (rule64Priority(settlement)) {
            problems.add("SETTLE_64");
        }
        if (rule65Attempts(settlement)) {
            problems.add("SETTLE_65");
        }
        if (rule66RatePercent(settlement)) {
            problems.add("SETTLE_66");
        }
        if (rule67Amount(settlement)) {
            problems.add("SETTLE_67");
        }
        if (rule68Score(settlement)) {
            problems.add("SETTLE_68");
        }
        if (rule69Term(settlement)) {
            problems.add("SETTLE_69");
        }
        if (rule70FeeAmount(settlement)) {
            problems.add("SETTLE_70");
        }
        if (rule71LimitAmount(settlement)) {
            problems.add("SETTLE_71");
        }
        if (rule72Priority(settlement)) {
            problems.add("SETTLE_72");
        }
        if (rule73Attempts(settlement)) {
            problems.add("SETTLE_73");
        }
        if (rule74RatePercent(settlement)) {
            problems.add("SETTLE_74");
        }
        if (rule75Amount(settlement)) {
            problems.add("SETTLE_75");
        }
        if (rule76Score(settlement)) {
            problems.add("SETTLE_76");
        }
        if (rule77Term(settlement)) {
            problems.add("SETTLE_77");
        }
        if (rule78FeeAmount(settlement)) {
            problems.add("SETTLE_78");
        }
        if (rule79LimitAmount(settlement)) {
            problems.add("SETTLE_79");
        }
        if (rule80Priority(settlement)) {
            problems.add("SETTLE_80");
        }
        if (rule81Attempts(settlement)) {
            problems.add("SETTLE_81");
        }
        if (rule82RatePercent(settlement)) {
            problems.add("SETTLE_82");
        }
        if (rule83Amount(settlement)) {
            problems.add("SETTLE_83");
        }
        if (rule84Score(settlement)) {
            problems.add("SETTLE_84");
        }
        if (rule85Term(settlement)) {
            problems.add("SETTLE_85");
        }
        if (rule86FeeAmount(settlement)) {
            problems.add("SETTLE_86");
        }
        if (rule87LimitAmount(settlement)) {
            problems.add("SETTLE_87");
        }
        if (rule88Priority(settlement)) {
            problems.add("SETTLE_88");
        }
        if (rule89Attempts(settlement)) {
            problems.add("SETTLE_89");
        }
        if (rule90RatePercent(settlement)) {
            problems.add("SETTLE_90");
        }
        if (rule91Amount(settlement)) {
            problems.add("SETTLE_91");
        }
        if (rule92Score(settlement)) {
            problems.add("SETTLE_92");
        }
        if (rule93Term(settlement)) {
            problems.add("SETTLE_93");
        }
        if (rule94FeeAmount(settlement)) {
            problems.add("SETTLE_94");
        }
        if (rule95LimitAmount(settlement)) {
            problems.add("SETTLE_95");
        }
        if (rule96Priority(settlement)) {
            problems.add("SETTLE_96");
        }
        if (rule97Attempts(settlement)) {
            problems.add("SETTLE_97");
        }
        if (rule98RatePercent(settlement)) {
            problems.add("SETTLE_98");
        }
        return problems;
    }

    /** SETTLE_01: attempts < 22. */
    boolean rule1Attempts(Settlement settlement) {
        return settlement.getAttempts() < 22;
    }

    /** SETTLE_02: ratePercent >= 14.34. */
    boolean rule2RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("14.34")) >= 0;
    }

    /** SETTLE_03: amount >= 5000. */
    boolean rule3Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_04: score >= 24. */
    boolean rule4Score(Settlement settlement) {
        return settlement.getScore() >= 24;
    }

    /** SETTLE_05: term < 35. */
    boolean rule5Term(Settlement settlement) {
        return settlement.getTerm() < 35;
    }

    /** SETTLE_06: feeAmount < 2500. */
    boolean rule6FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SETTLE_07: limitAmount > 250. */
    boolean rule7LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_08: priority < 40. */
    boolean rule8Priority(Settlement settlement) {
        return settlement.getPriority() < 40;
    }

    /** SETTLE_09: attempts >= 2. */
    boolean rule9Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 2;
    }

    /** SETTLE_10: ratePercent >= 29.29. */
    boolean rule10RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("29.29")) >= 0;
    }

    /** SETTLE_11: amount < 500. */
    boolean rule11Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_12: score > 23. */
    boolean rule12Score(Settlement settlement) {
        return settlement.getScore() > 23;
    }

    /** SETTLE_13: term < 8. */
    boolean rule13Term(Settlement settlement) {
        return settlement.getTerm() < 8;
    }

    /** SETTLE_14: feeAmount < 1000. */
    boolean rule14FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SETTLE_15: limitAmount > 25000. */
    boolean rule15LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_16: priority >= 22. */
    boolean rule16Priority(Settlement settlement) {
        return settlement.getPriority() >= 22;
    }

    /** SETTLE_17: attempts < 28. */
    boolean rule17Attempts(Settlement settlement) {
        return settlement.getAttempts() < 28;
    }

    /** SETTLE_18: ratePercent > 21.25. */
    boolean rule18RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("21.25")) > 0;
    }

    /** SETTLE_19: amount >= 1000. */
    boolean rule19Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_20: score >= 9. */
    boolean rule20Score(Settlement settlement) {
        return settlement.getScore() >= 9;
    }

    /** SETTLE_21: term < 27. */
    boolean rule21Term(Settlement settlement) {
        return settlement.getTerm() < 27;
    }

    /** SETTLE_22: feeAmount > 250. */
    boolean rule22FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SETTLE_23: limitAmount >= 500. */
    boolean rule23LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_24: priority >= 35. */
    boolean rule24Priority(Settlement settlement) {
        return settlement.getPriority() >= 35;
    }

    /** SETTLE_25: attempts > 21. */
    boolean rule25Attempts(Settlement settlement) {
        return settlement.getAttempts() > 21;
    }

    /** SETTLE_26: ratePercent < 13.61. */
    boolean rule26RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("13.61")) < 0;
    }

    /** SETTLE_27: amount >= 5000. */
    boolean rule27Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_28: score >= 13. */
    boolean rule28Score(Settlement settlement) {
        return settlement.getScore() >= 13;
    }

    /** SETTLE_29: term > 19. */
    boolean rule29Term(Settlement settlement) {
        return settlement.getTerm() > 19;
    }

    /** SETTLE_30: feeAmount > 25000. */
    boolean rule30FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SETTLE_31: limitAmount >= 1000. */
    boolean rule31LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_32: priority > 14. */
    boolean rule32Priority(Settlement settlement) {
        return settlement.getPriority() > 14;
    }

    /** SETTLE_33: attempts >= 39. */
    boolean rule33Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 39;
    }

    /** SETTLE_34: ratePercent < 26.51. */
    boolean rule34RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("26.51")) < 0;
    }

    /** SETTLE_35: amount < 5000. */
    boolean rule35Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SETTLE_36: score >= 9. */
    boolean rule36Score(Settlement settlement) {
        return settlement.getScore() >= 9;
    }

    /** SETTLE_37: term >= 16. */
    boolean rule37Term(Settlement settlement) {
        return settlement.getTerm() >= 16;
    }

    /** SETTLE_38: feeAmount < 10000. */
    boolean rule38FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_40: priority >= 34. */
    boolean rule40Priority(Settlement settlement) {
        return settlement.getPriority() >= 34;
    }

    /** SETTLE_41: attempts >= 29. */
    boolean rule41Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 29;
    }

    /** SETTLE_42: ratePercent > 4.62. */
    boolean rule42RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("4.62")) > 0;
    }

    /** SETTLE_43: amount > 10000. */
    boolean rule43Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SETTLE_44: score > 33. */
    boolean rule44Score(Settlement settlement) {
        return settlement.getScore() > 33;
    }

    /** SETTLE_45: term > 14. */
    boolean rule45Term(Settlement settlement) {
        return settlement.getTerm() > 14;
    }

    /** SETTLE_46: feeAmount >= 2500. */
    boolean rule46FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_47: limitAmount >= 10000. */
    boolean rule47LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_48: priority > 25. */
    boolean rule48Priority(Settlement settlement) {
        return settlement.getPriority() > 25;
    }

    /** SETTLE_49: attempts < 18. */
    boolean rule49Attempts(Settlement settlement) {
        return settlement.getAttempts() < 18;
    }

    /** SETTLE_50: ratePercent > 16.13. */
    boolean rule50RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("16.13")) > 0;
    }

    /** SETTLE_51: amount < 10000. */
    boolean rule51Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_52: score < 21. */
    boolean rule52Score(Settlement settlement) {
        return settlement.getScore() < 21;
    }

    /** SETTLE_53: term >= 36. */
    boolean rule53Term(Settlement settlement) {
        return settlement.getTerm() >= 36;
    }

    /** SETTLE_54: feeAmount >= 25000. */
    boolean rule54FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_55: limitAmount >= 5000. */
    boolean rule55LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SETTLE_56: priority < 39. */
    boolean rule56Priority(Settlement settlement) {
        return settlement.getPriority() < 39;
    }

    /** SETTLE_57: attempts < 2. */
    boolean rule57Attempts(Settlement settlement) {
        return settlement.getAttempts() < 2;
    }

    /** SETTLE_58: ratePercent > 29.16. */
    boolean rule58RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("29.16")) > 0;
    }

    /** SETTLE_59: amount < 500. */
    boolean rule59Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SETTLE_60: score >= 23. */
    boolean rule60Score(Settlement settlement) {
        return settlement.getScore() >= 23;
    }

    /** SETTLE_61: term > 26. */
    boolean rule61Term(Settlement settlement) {
        return settlement.getTerm() > 26;
    }

    /** SETTLE_62: feeAmount >= 500. */
    boolean rule62FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_63: limitAmount < 25000. */
    boolean rule63LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_64: priority < 21. */
    boolean rule64Priority(Settlement settlement) {
        return settlement.getPriority() < 21;
    }

    /** SETTLE_65: attempts >= 16. */
    boolean rule65Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 16;
    }

    /** SETTLE_66: ratePercent >= 11.34. */
    boolean rule66RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("11.34")) >= 0;
    }

    /** SETTLE_67: amount >= 1000. */
    boolean rule67Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_68: score >= 35. */
    boolean rule68Score(Settlement settlement) {
        return settlement.getScore() >= 35;
    }

    /** SETTLE_69: term >= 23. */
    boolean rule69Term(Settlement settlement) {
        return settlement.getTerm() >= 23;
    }

    /** SETTLE_70: feeAmount > 2500. */
    boolean rule70FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SETTLE_71: limitAmount >= 500. */
    boolean rule71LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_72: priority < 23. */
    boolean rule72Priority(Settlement settlement) {
        return settlement.getPriority() < 23;
    }

    /** SETTLE_73: attempts > 27. */
    boolean rule73Attempts(Settlement settlement) {
        return settlement.getAttempts() > 27;
    }

    /** SETTLE_74: ratePercent >= 6.42. */
    boolean rule74RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("6.42")) >= 0;
    }

    /** SETTLE_75: amount > 500. */
    boolean rule75Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SETTLE_76: score > 28. */
    boolean rule76Score(Settlement settlement) {
        return settlement.getScore() > 28;
    }

    /** SETTLE_77: term >= 38. */
    boolean rule77Term(Settlement settlement) {
        return settlement.getTerm() >= 38;
    }

    /** SETTLE_78: feeAmount >= 25000. */
    boolean rule78FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_79: limitAmount < 25000. */
    boolean rule79LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SETTLE_80: priority < 27. */
    boolean rule80Priority(Settlement settlement) {
        return settlement.getPriority() < 27;
    }

    /** SETTLE_81: attempts > 13. */
    boolean rule81Attempts(Settlement settlement) {
        return settlement.getAttempts() > 13;
    }

    /** SETTLE_82: ratePercent >= 14.56. */
    boolean rule82RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("14.56")) >= 0;
    }

    /** SETTLE_83: amount >= 1000. */
    boolean rule83Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SETTLE_84: score > 35. */
    boolean rule84Score(Settlement settlement) {
        return settlement.getScore() > 35;
    }

    /** SETTLE_85: term >= 29. */
    boolean rule85Term(Settlement settlement) {
        return settlement.getTerm() >= 29;
    }

    /** SETTLE_86: feeAmount >= 2500. */
    boolean rule86FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SETTLE_87: limitAmount < 10000. */
    boolean rule87LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SETTLE_88: priority >= 37. */
    boolean rule88Priority(Settlement settlement) {
        return settlement.getPriority() >= 37;
    }

    /** SETTLE_89: attempts >= 23. */
    boolean rule89Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 23;
    }

    /** SETTLE_90: ratePercent > 12.89. */
    boolean rule90RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("12.89")) > 0;
    }

    /** SETTLE_91: amount >= 500. */
    boolean rule91Amount(Settlement settlement) {
        return settlement.getAmount() != null && settlement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SETTLE_92: score >= 31. */
    boolean rule92Score(Settlement settlement) {
        return settlement.getScore() >= 31;
    }

    /** SETTLE_93: term < 40. */
    boolean rule93Term(Settlement settlement) {
        return settlement.getTerm() < 40;
    }

    /** SETTLE_94: feeAmount >= 25000. */
    boolean rule94FeeAmount(Settlement settlement) {
        return settlement.getFeeAmount() != null && settlement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SETTLE_95: limitAmount >= 10000. */
    boolean rule95LimitAmount(Settlement settlement) {
        return settlement.getLimitAmount() != null && settlement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SETTLE_96: priority > 36. */
    boolean rule96Priority(Settlement settlement) {
        return settlement.getPriority() > 36;
    }

    /** SETTLE_97: attempts >= 34. */
    boolean rule97Attempts(Settlement settlement) {
        return settlement.getAttempts() >= 34;
    }

    /** SETTLE_98: ratePercent > 0.79. */
    boolean rule98RatePercent(Settlement settlement) {
        return settlement.getRatePercent() != null && settlement.getRatePercent().compareTo(new BigDecimal("0.79")) > 0;
    }
}
