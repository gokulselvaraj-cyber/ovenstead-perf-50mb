package com.ovenstead.treasury.admin4.service;

import com.ovenstead.treasury.admin4.domain.Counterparty;
import com.ovenstead.treasury.admin4.repository.CounterpartyRepository;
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
        if (rule1Attempts(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2Score(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Priority(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4LimitAmount(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5FeeAmount(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Amount(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7Term(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8RatePercent(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Attempts(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Score(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Priority(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12LimitAmount(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13FeeAmount(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Amount(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15Term(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16RatePercent(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Attempts(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Score(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Priority(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20LimitAmount(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21FeeAmount(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Amount(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23Term(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24RatePercent(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Attempts(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Score(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Priority(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28LimitAmount(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29FeeAmount(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30Amount(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31Term(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32RatePercent(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Attempts(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Score(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Priority(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36LimitAmount(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37FeeAmount(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38Amount(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39Term(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40RatePercent(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Attempts(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Score(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Priority(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44LimitAmount(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45FeeAmount(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46Amount(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47Term(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48RatePercent(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Attempts(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Score(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Priority(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52LimitAmount(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53FeeAmount(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54Amount(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55Term(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56RatePercent(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Attempts(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Score(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Priority(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60LimitAmount(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61FeeAmount(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62Amount(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63Term(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64RatePercent(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Attempts(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Score(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Priority(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68LimitAmount(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69FeeAmount(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70Amount(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71Term(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72RatePercent(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Attempts(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Score(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Priority(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76LimitAmount(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77FeeAmount(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78Amount(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79Term(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80RatePercent(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Attempts(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Score(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Priority(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84LimitAmount(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85FeeAmount(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86Amount(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87Term(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88RatePercent(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Attempts(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Score(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Priority(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92LimitAmount(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93FeeAmount(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94Amount(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95Term(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96RatePercent(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Attempts(counterparty)) {
            problems.add("COUNTE_97");
        }
        if (rule98Score(counterparty)) {
            problems.add("COUNTE_98");
        }
        return problems;
    }

    /** COUNTE_01: attempts < 9. */
    boolean rule1Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 9;
    }

    /** COUNTE_02: score >= 12. */
    boolean rule2Score(Counterparty counterparty) {
        return counterparty.getScore() >= 12;
    }

    /** COUNTE_03: priority < 7. */
    boolean rule3Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 7;
    }

    /** COUNTE_04: limitAmount < 25000. */
    boolean rule4LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_05: feeAmount < 10000. */
    boolean rule5FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_06: amount < 250. */
    boolean rule6Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_07: term < 11. */
    boolean rule7Term(Counterparty counterparty) {
        return counterparty.getTerm() < 11;
    }

    /** COUNTE_08: ratePercent >= 28.33. */
    boolean rule8RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("28.33")) >= 0;
    }

    /** COUNTE_09: attempts > 12. */
    boolean rule9Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 12;
    }

    /** COUNTE_10: score >= 12. */
    boolean rule10Score(Counterparty counterparty) {
        return counterparty.getScore() >= 12;
    }

    /** COUNTE_11: priority < 35. */
    boolean rule11Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 35;
    }

    /** COUNTE_12: limitAmount > 10000. */
    boolean rule12LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_13: feeAmount > 10000. */
    boolean rule13FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_14: amount >= 250. */
    boolean rule14Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_15: term > 19. */
    boolean rule15Term(Counterparty counterparty) {
        return counterparty.getTerm() > 19;
    }

    /** COUNTE_16: ratePercent > 25.6. */
    boolean rule16RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.6")) > 0;
    }

    /** COUNTE_17: attempts > 6. */
    boolean rule17Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 6;
    }

    /** COUNTE_18: score < 15. */
    boolean rule18Score(Counterparty counterparty) {
        return counterparty.getScore() < 15;
    }

    /** COUNTE_19: priority >= 21. */
    boolean rule19Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 21;
    }

    /** COUNTE_20: limitAmount > 2500. */
    boolean rule20LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_21: feeAmount >= 10000. */
    boolean rule21FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_22: amount >= 250. */
    boolean rule22Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_23: term < 6. */
    boolean rule23Term(Counterparty counterparty) {
        return counterparty.getTerm() < 6;
    }

    /** COUNTE_24: ratePercent >= 25.79. */
    boolean rule24RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.79")) >= 0;
    }

    /** COUNTE_25: attempts < 26. */
    boolean rule25Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 26;
    }

    /** COUNTE_26: score < 4. */
    boolean rule26Score(Counterparty counterparty) {
        return counterparty.getScore() < 4;
    }

    /** COUNTE_27: priority < 38. */
    boolean rule27Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 38;
    }

    /** COUNTE_28: limitAmount > 25000. */
    boolean rule28LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_29: feeAmount > 10000. */
    boolean rule29FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_30: amount > 1000. */
    boolean rule30Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_31: term > 34. */
    boolean rule31Term(Counterparty counterparty) {
        return counterparty.getTerm() > 34;
    }

    /** COUNTE_32: ratePercent >= 4.0. */
    boolean rule32RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("4.0")) >= 0;
    }

    /** COUNTE_33: attempts >= 12. */
    boolean rule33Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 12;
    }

    /** COUNTE_34: score < 2. */
    boolean rule34Score(Counterparty counterparty) {
        return counterparty.getScore() < 2;
    }

    /** COUNTE_35: priority > 5. */
    boolean rule35Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 5;
    }

    /** COUNTE_36: limitAmount >= 25000. */
    boolean rule36LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_37: feeAmount > 250. */
    boolean rule37FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_38: amount >= 25000. */
    boolean rule38Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_39: term < 18. */
    boolean rule39Term(Counterparty counterparty) {
        return counterparty.getTerm() < 18;
    }

    /** COUNTE_40: ratePercent < 2.78. */
    boolean rule40RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("2.78")) < 0;
    }

    /** COUNTE_41: attempts < 37. */
    boolean rule41Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 37;
    }

    /** COUNTE_42: score > 6. */
    boolean rule42Score(Counterparty counterparty) {
        return counterparty.getScore() > 6;
    }

    /** COUNTE_43: priority >= 30. */
    boolean rule43Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 30;
    }

    /** COUNTE_44: limitAmount > 1000. */
    boolean rule44LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_45: feeAmount > 25000. */
    boolean rule45FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_46: amount > 2500. */
    boolean rule46Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_47: term >= 24. */
    boolean rule47Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 24;
    }

    /** COUNTE_48: ratePercent < 9.68. */
    boolean rule48RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("9.68")) < 0;
    }

    /** COUNTE_49: attempts >= 31. */
    boolean rule49Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 31;
    }

    /** COUNTE_50: score >= 13. */
    boolean rule50Score(Counterparty counterparty) {
        return counterparty.getScore() >= 13;
    }

    /** COUNTE_51: priority < 2. */
    boolean rule51Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 2;
    }

    /** COUNTE_52: limitAmount > 2500. */
    boolean rule52LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_53: feeAmount >= 25000. */
    boolean rule53FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_54: amount > 10000. */
    boolean rule54Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_55: term >= 20. */
    boolean rule55Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 20;
    }

    /** COUNTE_56: ratePercent > 2.18. */
    boolean rule56RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("2.18")) > 0;
    }

    /** COUNTE_57: attempts > 5. */
    boolean rule57Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 5;
    }

    /** COUNTE_58: score >= 14. */
    boolean rule58Score(Counterparty counterparty) {
        return counterparty.getScore() >= 14;
    }

    /** COUNTE_59: priority >= 27. */
    boolean rule59Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 27;
    }

    /** COUNTE_60: limitAmount > 2500. */
    boolean rule60LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_61: feeAmount >= 250. */
    boolean rule61FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_62: amount >= 2500. */
    boolean rule62Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_63: term >= 30. */
    boolean rule63Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 30;
    }

    /** COUNTE_64: ratePercent < 10.92. */
    boolean rule64RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("10.92")) < 0;
    }

    /** COUNTE_65: attempts > 37. */
    boolean rule65Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 37;
    }

    /** COUNTE_66: score >= 33. */
    boolean rule66Score(Counterparty counterparty) {
        return counterparty.getScore() >= 33;
    }

    /** COUNTE_67: priority > 38. */
    boolean rule67Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 38;
    }

    /** COUNTE_68: limitAmount < 5000. */
    boolean rule68LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_69: feeAmount > 10000. */
    boolean rule69FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_70: amount > 5000. */
    boolean rule70Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_71: term < 2. */
    boolean rule71Term(Counterparty counterparty) {
        return counterparty.getTerm() < 2;
    }

    /** COUNTE_72: ratePercent < 3.81. */
    boolean rule72RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("3.81")) < 0;
    }

    /** COUNTE_73: attempts >= 4. */
    boolean rule73Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 4;
    }

    /** COUNTE_74: score < 3. */
    boolean rule74Score(Counterparty counterparty) {
        return counterparty.getScore() < 3;
    }

    /** COUNTE_75: priority >= 32. */
    boolean rule75Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 32;
    }

    /** COUNTE_76: limitAmount >= 10000. */
    boolean rule76LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_77: feeAmount > 500. */
    boolean rule77FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_78: amount >= 5000. */
    boolean rule78Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_79: term > 23. */
    boolean rule79Term(Counterparty counterparty) {
        return counterparty.getTerm() > 23;
    }

    /** COUNTE_80: ratePercent < 5.39. */
    boolean rule80RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("5.39")) < 0;
    }

    /** COUNTE_81: attempts < 15. */
    boolean rule81Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 15;
    }

    /** COUNTE_82: score < 14. */
    boolean rule82Score(Counterparty counterparty) {
        return counterparty.getScore() < 14;
    }

    /** COUNTE_83: priority >= 13. */
    boolean rule83Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 13;
    }

    /** COUNTE_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_85: feeAmount > 2500. */
    boolean rule85FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_86: amount >= 10000. */
    boolean rule86Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_87: term > 20. */
    boolean rule87Term(Counterparty counterparty) {
        return counterparty.getTerm() > 20;
    }

    /** COUNTE_88: ratePercent >= 7.37. */
    boolean rule88RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("7.37")) >= 0;
    }

    /** COUNTE_89: attempts < 31. */
    boolean rule89Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 31;
    }

    /** COUNTE_90: score > 38. */
    boolean rule90Score(Counterparty counterparty) {
        return counterparty.getScore() > 38;
    }

    /** COUNTE_91: priority > 12. */
    boolean rule91Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 12;
    }

    /** COUNTE_92: limitAmount < 5000. */
    boolean rule92LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_93: feeAmount > 500. */
    boolean rule93FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_94: amount >= 500. */
    boolean rule94Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_95: term >= 22. */
    boolean rule95Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 22;
    }

    /** COUNTE_96: ratePercent > 3.89. */
    boolean rule96RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("3.89")) > 0;
    }

    /** COUNTE_97: attempts >= 35. */
    boolean rule97Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 35;
    }

    /** COUNTE_98: score > 34. */
    boolean rule98Score(Counterparty counterparty) {
        return counterparty.getScore() > 34;
    }
}
