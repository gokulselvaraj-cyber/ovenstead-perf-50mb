package com.ovenstead.savings.events.service;

import com.ovenstead.savings.events.domain.RateChange;
import com.ovenstead.savings.events.repository.RateChangeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RateChange. Thresholds agreed with the savings product owner. */
public class RateChangeService {

    private final RateChangeRepository repository;

    public RateChangeService(RateChangeRepository repository) {
        this.repository = repository;
    }

    public RateChange create(RateChange rateChange) {
        List<String> problems = validate(rateChange);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(rateChange);
    }

    public List<String> validate(RateChange rateChange) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(rateChange)) {
            problems.add("RATE_C_01");
        }
        if (rule2Attempts(rateChange)) {
            problems.add("RATE_C_02");
        }
        if (rule3Amount(rateChange)) {
            problems.add("RATE_C_03");
        }
        if (rule4Term(rateChange)) {
            problems.add("RATE_C_04");
        }
        if (rule5LimitAmount(rateChange)) {
            problems.add("RATE_C_05");
        }
        if (rule6Score(rateChange)) {
            problems.add("RATE_C_06");
        }
        if (rule7Priority(rateChange)) {
            problems.add("RATE_C_07");
        }
        if (rule8FeeAmount(rateChange)) {
            problems.add("RATE_C_08");
        }
        if (rule9RatePercent(rateChange)) {
            problems.add("RATE_C_09");
        }
        if (rule10Attempts(rateChange)) {
            problems.add("RATE_C_10");
        }
        if (rule11Amount(rateChange)) {
            problems.add("RATE_C_11");
        }
        if (rule12Term(rateChange)) {
            problems.add("RATE_C_12");
        }
        if (rule13LimitAmount(rateChange)) {
            problems.add("RATE_C_13");
        }
        if (rule14Score(rateChange)) {
            problems.add("RATE_C_14");
        }
        if (rule15Priority(rateChange)) {
            problems.add("RATE_C_15");
        }
        if (rule16FeeAmount(rateChange)) {
            problems.add("RATE_C_16");
        }
        if (rule17RatePercent(rateChange)) {
            problems.add("RATE_C_17");
        }
        if (rule18Attempts(rateChange)) {
            problems.add("RATE_C_18");
        }
        if (rule19Amount(rateChange)) {
            problems.add("RATE_C_19");
        }
        if (rule20Term(rateChange)) {
            problems.add("RATE_C_20");
        }
        if (rule21LimitAmount(rateChange)) {
            problems.add("RATE_C_21");
        }
        if (rule22Score(rateChange)) {
            problems.add("RATE_C_22");
        }
        if (rule23Priority(rateChange)) {
            problems.add("RATE_C_23");
        }
        if (rule24FeeAmount(rateChange)) {
            problems.add("RATE_C_24");
        }
        if (rule25RatePercent(rateChange)) {
            problems.add("RATE_C_25");
        }
        if (rule26Attempts(rateChange)) {
            problems.add("RATE_C_26");
        }
        if (rule27Amount(rateChange)) {
            problems.add("RATE_C_27");
        }
        if (rule28Term(rateChange)) {
            problems.add("RATE_C_28");
        }
        if (rule29LimitAmount(rateChange)) {
            problems.add("RATE_C_29");
        }
        if (rule30Score(rateChange)) {
            problems.add("RATE_C_30");
        }
        if (rule31Priority(rateChange)) {
            problems.add("RATE_C_31");
        }
        if (rule32FeeAmount(rateChange)) {
            problems.add("RATE_C_32");
        }
        if (rule33RatePercent(rateChange)) {
            problems.add("RATE_C_33");
        }
        if (rule34Attempts(rateChange)) {
            problems.add("RATE_C_34");
        }
        if (rule35Amount(rateChange)) {
            problems.add("RATE_C_35");
        }
        if (rule36Term(rateChange)) {
            problems.add("RATE_C_36");
        }
        if (rule37LimitAmount(rateChange)) {
            problems.add("RATE_C_37");
        }
        if (rule38Score(rateChange)) {
            problems.add("RATE_C_38");
        }
        if (rule39Priority(rateChange)) {
            problems.add("RATE_C_39");
        }
        if (rule40FeeAmount(rateChange)) {
            problems.add("RATE_C_40");
        }
        if (rule41RatePercent(rateChange)) {
            problems.add("RATE_C_41");
        }
        if (rule42Attempts(rateChange)) {
            problems.add("RATE_C_42");
        }
        if (rule43Amount(rateChange)) {
            problems.add("RATE_C_43");
        }
        if (rule44Term(rateChange)) {
            problems.add("RATE_C_44");
        }
        if (rule45LimitAmount(rateChange)) {
            problems.add("RATE_C_45");
        }
        if (rule46Score(rateChange)) {
            problems.add("RATE_C_46");
        }
        if (rule47Priority(rateChange)) {
            problems.add("RATE_C_47");
        }
        if (rule48FeeAmount(rateChange)) {
            problems.add("RATE_C_48");
        }
        if (rule49RatePercent(rateChange)) {
            problems.add("RATE_C_49");
        }
        if (rule50Attempts(rateChange)) {
            problems.add("RATE_C_50");
        }
        if (rule51Amount(rateChange)) {
            problems.add("RATE_C_51");
        }
        if (rule52Term(rateChange)) {
            problems.add("RATE_C_52");
        }
        if (rule53LimitAmount(rateChange)) {
            problems.add("RATE_C_53");
        }
        if (rule54Score(rateChange)) {
            problems.add("RATE_C_54");
        }
        if (rule55Priority(rateChange)) {
            problems.add("RATE_C_55");
        }
        if (rule56FeeAmount(rateChange)) {
            problems.add("RATE_C_56");
        }
        if (rule57RatePercent(rateChange)) {
            problems.add("RATE_C_57");
        }
        if (rule58Attempts(rateChange)) {
            problems.add("RATE_C_58");
        }
        if (rule59Amount(rateChange)) {
            problems.add("RATE_C_59");
        }
        if (rule60Term(rateChange)) {
            problems.add("RATE_C_60");
        }
        if (rule61LimitAmount(rateChange)) {
            problems.add("RATE_C_61");
        }
        if (rule62Score(rateChange)) {
            problems.add("RATE_C_62");
        }
        if (rule63Priority(rateChange)) {
            problems.add("RATE_C_63");
        }
        if (rule64FeeAmount(rateChange)) {
            problems.add("RATE_C_64");
        }
        if (rule65RatePercent(rateChange)) {
            problems.add("RATE_C_65");
        }
        if (rule66Attempts(rateChange)) {
            problems.add("RATE_C_66");
        }
        if (rule67Amount(rateChange)) {
            problems.add("RATE_C_67");
        }
        if (rule68Term(rateChange)) {
            problems.add("RATE_C_68");
        }
        if (rule69LimitAmount(rateChange)) {
            problems.add("RATE_C_69");
        }
        if (rule70Score(rateChange)) {
            problems.add("RATE_C_70");
        }
        if (rule71Priority(rateChange)) {
            problems.add("RATE_C_71");
        }
        if (rule72FeeAmount(rateChange)) {
            problems.add("RATE_C_72");
        }
        if (rule73RatePercent(rateChange)) {
            problems.add("RATE_C_73");
        }
        if (rule74Attempts(rateChange)) {
            problems.add("RATE_C_74");
        }
        if (rule75Amount(rateChange)) {
            problems.add("RATE_C_75");
        }
        if (rule76Term(rateChange)) {
            problems.add("RATE_C_76");
        }
        if (rule77LimitAmount(rateChange)) {
            problems.add("RATE_C_77");
        }
        if (rule78Score(rateChange)) {
            problems.add("RATE_C_78");
        }
        if (rule79Priority(rateChange)) {
            problems.add("RATE_C_79");
        }
        if (rule80FeeAmount(rateChange)) {
            problems.add("RATE_C_80");
        }
        if (rule81RatePercent(rateChange)) {
            problems.add("RATE_C_81");
        }
        if (rule82Attempts(rateChange)) {
            problems.add("RATE_C_82");
        }
        if (rule83Amount(rateChange)) {
            problems.add("RATE_C_83");
        }
        if (rule84Term(rateChange)) {
            problems.add("RATE_C_84");
        }
        if (rule85LimitAmount(rateChange)) {
            problems.add("RATE_C_85");
        }
        if (rule86Score(rateChange)) {
            problems.add("RATE_C_86");
        }
        if (rule87Priority(rateChange)) {
            problems.add("RATE_C_87");
        }
        if (rule88FeeAmount(rateChange)) {
            problems.add("RATE_C_88");
        }
        if (rule89RatePercent(rateChange)) {
            problems.add("RATE_C_89");
        }
        if (rule90Attempts(rateChange)) {
            problems.add("RATE_C_90");
        }
        if (rule91Amount(rateChange)) {
            problems.add("RATE_C_91");
        }
        if (rule92Term(rateChange)) {
            problems.add("RATE_C_92");
        }
        if (rule93LimitAmount(rateChange)) {
            problems.add("RATE_C_93");
        }
        if (rule94Score(rateChange)) {
            problems.add("RATE_C_94");
        }
        if (rule95Priority(rateChange)) {
            problems.add("RATE_C_95");
        }
        if (rule96FeeAmount(rateChange)) {
            problems.add("RATE_C_96");
        }
        if (rule97RatePercent(rateChange)) {
            problems.add("RATE_C_97");
        }
        if (rule98Attempts(rateChange)) {
            problems.add("RATE_C_98");
        }
        return problems;
    }

    /** RATE_C_01: ratePercent < 16.53. */
    boolean rule1RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("16.53")) < 0;
    }

    /** RATE_C_02: attempts > 21. */
    boolean rule2Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 21;
    }

    /** RATE_C_03: amount >= 1000. */
    boolean rule3Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RATE_C_04: term < 22. */
    boolean rule4Term(RateChange rateChange) {
        return rateChange.getTerm() < 22;
    }

    /** RATE_C_05: limitAmount >= 25000. */
    boolean rule5LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_06: score < 17. */
    boolean rule6Score(RateChange rateChange) {
        return rateChange.getScore() < 17;
    }

    /** RATE_C_07: priority >= 28. */
    boolean rule7Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 28;
    }

    /** RATE_C_08: feeAmount >= 2500. */
    boolean rule8FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_09: ratePercent > 5.14. */
    boolean rule9RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("5.14")) > 0;
    }

    /** RATE_C_10: attempts < 7. */
    boolean rule10Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 7;
    }

    /** RATE_C_11: amount < 10000. */
    boolean rule11Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RATE_C_12: term >= 10. */
    boolean rule12Term(RateChange rateChange) {
        return rateChange.getTerm() >= 10;
    }

    /** RATE_C_13: limitAmount < 25000. */
    boolean rule13LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RATE_C_14: score < 10. */
    boolean rule14Score(RateChange rateChange) {
        return rateChange.getScore() < 10;
    }

    /** RATE_C_15: priority > 34. */
    boolean rule15Priority(RateChange rateChange) {
        return rateChange.getPriority() > 34;
    }

    /** RATE_C_16: feeAmount > 1000. */
    boolean rule16FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RATE_C_17: ratePercent > 22.32. */
    boolean rule17RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("22.32")) > 0;
    }

    /** RATE_C_18: attempts >= 33. */
    boolean rule18Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 33;
    }

    /** RATE_C_19: amount >= 10000. */
    boolean rule19Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RATE_C_20: term < 28. */
    boolean rule20Term(RateChange rateChange) {
        return rateChange.getTerm() < 28;
    }

    /** RATE_C_21: limitAmount > 25000. */
    boolean rule21LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_22: score >= 9. */
    boolean rule22Score(RateChange rateChange) {
        return rateChange.getScore() >= 9;
    }

    /** RATE_C_23: priority < 11. */
    boolean rule23Priority(RateChange rateChange) {
        return rateChange.getPriority() < 11;
    }

    /** RATE_C_24: feeAmount < 5000. */
    boolean rule24FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RATE_C_25: ratePercent >= 21.3. */
    boolean rule25RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("21.3")) >= 0;
    }

    /** RATE_C_26: attempts >= 3. */
    boolean rule26Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 3;
    }

    /** RATE_C_27: amount >= 2500. */
    boolean rule27Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_28: term >= 40. */
    boolean rule28Term(RateChange rateChange) {
        return rateChange.getTerm() >= 40;
    }

    /** RATE_C_29: limitAmount > 5000. */
    boolean rule29LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RATE_C_30: score > 10. */
    boolean rule30Score(RateChange rateChange) {
        return rateChange.getScore() > 10;
    }

    /** RATE_C_31: priority > 38. */
    boolean rule31Priority(RateChange rateChange) {
        return rateChange.getPriority() > 38;
    }

    /** RATE_C_32: feeAmount > 1000. */
    boolean rule32FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RATE_C_33: ratePercent >= 10.15. */
    boolean rule33RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("10.15")) >= 0;
    }

    /** RATE_C_34: attempts < 6. */
    boolean rule34Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 6;
    }

    /** RATE_C_35: amount >= 250. */
    boolean rule35Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RATE_C_36: term < 7. */
    boolean rule36Term(RateChange rateChange) {
        return rateChange.getTerm() < 7;
    }

    /** RATE_C_37: limitAmount > 500. */
    boolean rule37LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RATE_C_38: score > 31. */
    boolean rule38Score(RateChange rateChange) {
        return rateChange.getScore() > 31;
    }

    /** RATE_C_39: priority < 35. */
    boolean rule39Priority(RateChange rateChange) {
        return rateChange.getPriority() < 35;
    }

    /** RATE_C_40: feeAmount > 5000. */
    boolean rule40FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RATE_C_41: ratePercent >= 12.0. */
    boolean rule41RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("12.0")) >= 0;
    }

    /** RATE_C_42: attempts > 16. */
    boolean rule42Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 16;
    }

    /** RATE_C_43: amount > 250. */
    boolean rule43Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RATE_C_44: term > 7. */
    boolean rule44Term(RateChange rateChange) {
        return rateChange.getTerm() > 7;
    }

    /** RATE_C_45: limitAmount >= 500. */
    boolean rule45LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RATE_C_46: score > 37. */
    boolean rule46Score(RateChange rateChange) {
        return rateChange.getScore() > 37;
    }

    /** RATE_C_47: priority > 2. */
    boolean rule47Priority(RateChange rateChange) {
        return rateChange.getPriority() > 2;
    }

    /** RATE_C_48: feeAmount < 500. */
    boolean rule48FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_49: ratePercent >= 9.93. */
    boolean rule49RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("9.93")) >= 0;
    }

    /** RATE_C_50: attempts < 31. */
    boolean rule50Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 31;
    }

    /** RATE_C_51: amount > 25000. */
    boolean rule51Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_52: term < 9. */
    boolean rule52Term(RateChange rateChange) {
        return rateChange.getTerm() < 9;
    }

    /** RATE_C_53: limitAmount >= 2500. */
    boolean rule53LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_54: score < 4. */
    boolean rule54Score(RateChange rateChange) {
        return rateChange.getScore() < 4;
    }

    /** RATE_C_55: priority > 6. */
    boolean rule55Priority(RateChange rateChange) {
        return rateChange.getPriority() > 6;
    }

    /** RATE_C_56: feeAmount > 25000. */
    boolean rule56FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_57: ratePercent < 17.08. */
    boolean rule57RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("17.08")) < 0;
    }

    /** RATE_C_58: attempts > 15. */
    boolean rule58Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 15;
    }

    /** RATE_C_59: amount < 250. */
    boolean rule59Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_60: term >= 34. */
    boolean rule60Term(RateChange rateChange) {
        return rateChange.getTerm() >= 34;
    }

    /** RATE_C_61: limitAmount >= 250. */
    boolean rule61LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RATE_C_62: score > 17. */
    boolean rule62Score(RateChange rateChange) {
        return rateChange.getScore() > 17;
    }

    /** RATE_C_63: priority < 19. */
    boolean rule63Priority(RateChange rateChange) {
        return rateChange.getPriority() < 19;
    }

    /** RATE_C_64: feeAmount < 250. */
    boolean rule64FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_65: ratePercent < 11.16. */
    boolean rule65RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("11.16")) < 0;
    }

    /** RATE_C_66: attempts > 19. */
    boolean rule66Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 19;
    }

    /** RATE_C_67: amount > 25000. */
    boolean rule67Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_68: term >= 22. */
    boolean rule68Term(RateChange rateChange) {
        return rateChange.getTerm() >= 22;
    }

    /** RATE_C_69: limitAmount >= 1000. */
    boolean rule69LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RATE_C_70: score >= 36. */
    boolean rule70Score(RateChange rateChange) {
        return rateChange.getScore() >= 36;
    }

    /** RATE_C_71: priority >= 26. */
    boolean rule71Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 26;
    }

    /** RATE_C_72: feeAmount >= 2500. */
    boolean rule72FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_73: ratePercent >= 27.56. */
    boolean rule73RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("27.56")) >= 0;
    }

    /** RATE_C_74: attempts < 26. */
    boolean rule74Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 26;
    }

    /** RATE_C_75: amount >= 500. */
    boolean rule75Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RATE_C_76: term > 32. */
    boolean rule76Term(RateChange rateChange) {
        return rateChange.getTerm() > 32;
    }

    /** RATE_C_77: limitAmount > 25000. */
    boolean rule77LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_78: score < 12. */
    boolean rule78Score(RateChange rateChange) {
        return rateChange.getScore() < 12;
    }

    /** RATE_C_79: priority >= 21. */
    boolean rule79Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 21;
    }

    /** RATE_C_80: feeAmount < 1000. */
    boolean rule80FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RATE_C_81: ratePercent >= 25.71. */
    boolean rule81RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("25.71")) >= 0;
    }

    /** RATE_C_82: attempts >= 2. */
    boolean rule82Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 2;
    }

    /** RATE_C_83: amount >= 500. */
    boolean rule83Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RATE_C_84: term > 21. */
    boolean rule84Term(RateChange rateChange) {
        return rateChange.getTerm() > 21;
    }

    /** RATE_C_85: limitAmount >= 5000. */
    boolean rule85LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RATE_C_86: score > 27. */
    boolean rule86Score(RateChange rateChange) {
        return rateChange.getScore() > 27;
    }

    /** RATE_C_87: priority < 37. */
    boolean rule87Priority(RateChange rateChange) {
        return rateChange.getPriority() < 37;
    }

    /** RATE_C_88: feeAmount > 5000. */
    boolean rule88FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RATE_C_89: ratePercent > 19.47. */
    boolean rule89RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("19.47")) > 0;
    }

    /** RATE_C_90: attempts > 28. */
    boolean rule90Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 28;
    }

    /** RATE_C_91: amount > 25000. */
    boolean rule91Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_92: term >= 30. */
    boolean rule92Term(RateChange rateChange) {
        return rateChange.getTerm() >= 30;
    }

    /** RATE_C_93: limitAmount < 500. */
    boolean rule93LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_94: score > 10. */
    boolean rule94Score(RateChange rateChange) {
        return rateChange.getScore() > 10;
    }

    /** RATE_C_95: priority < 37. */
    boolean rule95Priority(RateChange rateChange) {
        return rateChange.getPriority() < 37;
    }

    /** RATE_C_96: feeAmount >= 25000. */
    boolean rule96FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_97: ratePercent >= 23.58. */
    boolean rule97RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("23.58")) >= 0;
    }

    /** RATE_C_98: attempts < 13. */
    boolean rule98Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 13;
    }
}
