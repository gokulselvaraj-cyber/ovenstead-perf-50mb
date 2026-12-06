package com.ovenstead.treasury.admin.service;

import com.ovenstead.treasury.admin.domain.Counterparty;
import com.ovenstead.treasury.admin.repository.CounterpartyRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Counterparty. Thresholds agreed with the treasury product owner. */
public class CounterpartyService {

    private final CounterpartyRepository repository;

    public CounterpartyService(CounterpartyRepository repository) {
        this.repository = repository;
    }

    public Counterparty create(Counterparty counterparty) {
        List<String> problems = validate(counterparty);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(counterparty);
    }

    public List<String> validate(Counterparty counterparty) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2Attempts(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Amount(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Priority(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5LimitAmount(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Score(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7Term(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8RatePercent(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9FeeAmount(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Attempts(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Amount(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Priority(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13LimitAmount(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Score(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15Term(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16RatePercent(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17FeeAmount(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Attempts(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Amount(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Priority(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21LimitAmount(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Score(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23Term(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24RatePercent(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25FeeAmount(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Attempts(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Amount(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Priority(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29LimitAmount(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30Score(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31Term(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32RatePercent(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33FeeAmount(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Attempts(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Amount(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Priority(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37LimitAmount(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38Score(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39Term(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40RatePercent(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41FeeAmount(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Attempts(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Amount(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Priority(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45LimitAmount(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46Score(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47Term(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48RatePercent(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49FeeAmount(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Attempts(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Amount(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Priority(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53LimitAmount(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54Score(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55Term(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56RatePercent(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57FeeAmount(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Attempts(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Amount(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Priority(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61LimitAmount(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62Score(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63Term(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64RatePercent(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65FeeAmount(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Attempts(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Amount(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Priority(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69LimitAmount(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70Score(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71Term(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72RatePercent(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73FeeAmount(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Attempts(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Amount(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Priority(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77LimitAmount(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78Score(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79Term(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80RatePercent(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81FeeAmount(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Attempts(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Amount(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Priority(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85LimitAmount(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86Score(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87Term(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88RatePercent(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89FeeAmount(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Attempts(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Amount(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Priority(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93LimitAmount(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94Score(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95Term(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96RatePercent(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97FeeAmount(counterparty)) {
            problems.add("COUNTE_97");
        }
        if (rule98Attempts(counterparty)) {
            problems.add("COUNTE_98");
        }
        return problems;
    }

    /** COUNTE_01: feeAmount > 1000. */
    boolean rule1FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_02: attempts > 7. */
    boolean rule2Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 7;
    }

    /** COUNTE_03: amount > 500. */
    boolean rule3Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_04: priority > 36. */
    boolean rule4Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 36;
    }

    /** COUNTE_05: limitAmount < 25000. */
    boolean rule5LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_06: score > 8. */
    boolean rule6Score(Counterparty counterparty) {
        return counterparty.getScore() > 8;
    }

    /** COUNTE_07: term < 17. */
    boolean rule7Term(Counterparty counterparty) {
        return counterparty.getTerm() < 17;
    }

    /** COUNTE_08: ratePercent >= 18.95. */
    boolean rule8RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("18.95")) >= 0;
    }

    /** COUNTE_09: feeAmount > 25000. */
    boolean rule9FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_10: attempts >= 30. */
    boolean rule10Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 30;
    }

    /** COUNTE_11: amount > 25000. */
    boolean rule11Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_12: priority >= 11. */
    boolean rule12Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 11;
    }

    /** COUNTE_13: limitAmount < 250. */
    boolean rule13LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_14: score >= 11. */
    boolean rule14Score(Counterparty counterparty) {
        return counterparty.getScore() >= 11;
    }

    /** COUNTE_15: term >= 10. */
    boolean rule15Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 10;
    }

    /** COUNTE_16: ratePercent > 12.34. */
    boolean rule16RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.34")) > 0;
    }

    /** COUNTE_17: feeAmount > 10000. */
    boolean rule17FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_18: attempts >= 35. */
    boolean rule18Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 35;
    }

    /** COUNTE_19: amount < 1000. */
    boolean rule19Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_20: priority < 31. */
    boolean rule20Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 31;
    }

    /** COUNTE_21: limitAmount > 2500. */
    boolean rule21LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_22: score < 25. */
    boolean rule22Score(Counterparty counterparty) {
        return counterparty.getScore() < 25;
    }

    /** COUNTE_23: term < 8. */
    boolean rule23Term(Counterparty counterparty) {
        return counterparty.getTerm() < 8;
    }

    /** COUNTE_24: ratePercent < 11.58. */
    boolean rule24RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.58")) < 0;
    }

    /** COUNTE_25: feeAmount < 25000. */
    boolean rule25FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_26: attempts < 17. */
    boolean rule26Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 17;
    }

    /** COUNTE_27: amount < 2500. */
    boolean rule27Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_28: priority >= 5. */
    boolean rule28Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 5;
    }

    /** COUNTE_29: limitAmount > 500. */
    boolean rule29LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_30: score < 15. */
    boolean rule30Score(Counterparty counterparty) {
        return counterparty.getScore() < 15;
    }

    /** COUNTE_31: term >= 24. */
    boolean rule31Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 24;
    }

    /** COUNTE_32: ratePercent >= 20.62. */
    boolean rule32RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("20.62")) >= 0;
    }

    /** COUNTE_33: feeAmount >= 5000. */
    boolean rule33FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_34: attempts >= 7. */
    boolean rule34Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 7;
    }

    /** COUNTE_35: amount < 25000. */
    boolean rule35Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_36: priority < 12. */
    boolean rule36Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 12;
    }

    /** COUNTE_37: limitAmount > 10000. */
    boolean rule37LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_38: score < 5. */
    boolean rule38Score(Counterparty counterparty) {
        return counterparty.getScore() < 5;
    }

    /** COUNTE_39: term > 33. */
    boolean rule39Term(Counterparty counterparty) {
        return counterparty.getTerm() > 33;
    }

    /** COUNTE_40: ratePercent >= 15.44. */
    boolean rule40RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("15.44")) >= 0;
    }

    /** COUNTE_41: feeAmount < 2500. */
    boolean rule41FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_42: attempts > 6. */
    boolean rule42Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 6;
    }

    /** COUNTE_43: amount >= 2500. */
    boolean rule43Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_44: priority < 18. */
    boolean rule44Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 18;
    }

    /** COUNTE_45: limitAmount >= 25000. */
    boolean rule45LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_46: score >= 39. */
    boolean rule46Score(Counterparty counterparty) {
        return counterparty.getScore() >= 39;
    }

    /** COUNTE_47: term >= 9. */
    boolean rule47Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 9;
    }

    /** COUNTE_48: ratePercent >= 23.72. */
    boolean rule48RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("23.72")) >= 0;
    }

    /** COUNTE_49: feeAmount > 2500. */
    boolean rule49FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_50: attempts > 37. */
    boolean rule50Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 37;
    }

    /** COUNTE_51: amount < 5000. */
    boolean rule51Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_52: priority > 5. */
    boolean rule52Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 5;
    }

    /** COUNTE_53: limitAmount > 5000. */
    boolean rule53LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_54: score < 4. */
    boolean rule54Score(Counterparty counterparty) {
        return counterparty.getScore() < 4;
    }

    /** COUNTE_55: term >= 17. */
    boolean rule55Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 17;
    }

    /** COUNTE_56: ratePercent > 12.74. */
    boolean rule56RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.74")) > 0;
    }

    /** COUNTE_57: feeAmount < 2500. */
    boolean rule57FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_58: attempts < 29. */
    boolean rule58Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 29;
    }

    /** COUNTE_59: amount > 250. */
    boolean rule59Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_60: priority >= 38. */
    boolean rule60Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 38;
    }

    /** COUNTE_61: limitAmount > 1000. */
    boolean rule61LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_62: score > 14. */
    boolean rule62Score(Counterparty counterparty) {
        return counterparty.getScore() > 14;
    }

    /** COUNTE_63: term >= 13. */
    boolean rule63Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 13;
    }

    /** COUNTE_64: ratePercent < 26.79. */
    boolean rule64RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("26.79")) < 0;
    }

    /** COUNTE_65: feeAmount > 250. */
    boolean rule65FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_66: attempts >= 29. */
    boolean rule66Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 29;
    }

    /** COUNTE_67: amount >= 5000. */
    boolean rule67Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_68: priority >= 6. */
    boolean rule68Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 6;
    }

    /** COUNTE_69: limitAmount >= 1000. */
    boolean rule69LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_70: score > 38. */
    boolean rule70Score(Counterparty counterparty) {
        return counterparty.getScore() > 38;
    }

    /** COUNTE_71: term > 31. */
    boolean rule71Term(Counterparty counterparty) {
        return counterparty.getTerm() > 31;
    }

    /** COUNTE_72: ratePercent < 25.49. */
    boolean rule72RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.49")) < 0;
    }

    /** COUNTE_73: feeAmount < 2500. */
    boolean rule73FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_74: attempts > 7. */
    boolean rule74Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 7;
    }

    /** COUNTE_75: amount < 2500. */
    boolean rule75Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_76: priority > 24. */
    boolean rule76Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 24;
    }

    /** COUNTE_77: limitAmount >= 250. */
    boolean rule77LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_78: score > 11. */
    boolean rule78Score(Counterparty counterparty) {
        return counterparty.getScore() > 11;
    }

    /** COUNTE_79: term < 3. */
    boolean rule79Term(Counterparty counterparty) {
        return counterparty.getTerm() < 3;
    }

    /** COUNTE_80: ratePercent < 21.71. */
    boolean rule80RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("21.71")) < 0;
    }

    /** COUNTE_81: feeAmount > 250. */
    boolean rule81FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_82: attempts > 28. */
    boolean rule82Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 28;
    }

    /** COUNTE_83: amount > 2500. */
    boolean rule83Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_84: priority >= 39. */
    boolean rule84Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 39;
    }

    /** COUNTE_85: limitAmount > 10000. */
    boolean rule85LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_86: score < 12. */
    boolean rule86Score(Counterparty counterparty) {
        return counterparty.getScore() < 12;
    }

    /** COUNTE_87: term > 4. */
    boolean rule87Term(Counterparty counterparty) {
        return counterparty.getTerm() > 4;
    }

    /** COUNTE_88: ratePercent > 29.52. */
    boolean rule88RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("29.52")) > 0;
    }

    /** COUNTE_89: feeAmount < 2500. */
    boolean rule89FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_90: attempts >= 20. */
    boolean rule90Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 20;
    }

    /** COUNTE_91: amount < 500. */
    boolean rule91Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_92: priority >= 3. */
    boolean rule92Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 3;
    }

    /** COUNTE_93: limitAmount < 1000. */
    boolean rule93LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_94: score < 36. */
    boolean rule94Score(Counterparty counterparty) {
        return counterparty.getScore() < 36;
    }

    /** COUNTE_95: term < 32. */
    boolean rule95Term(Counterparty counterparty) {
        return counterparty.getTerm() < 32;
    }

    /** COUNTE_96: ratePercent < 1.66. */
    boolean rule96RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("1.66")) < 0;
    }

    /** COUNTE_97: feeAmount > 5000. */
    boolean rule97FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_98: attempts > 7. */
    boolean rule98Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 7;
    }
}
