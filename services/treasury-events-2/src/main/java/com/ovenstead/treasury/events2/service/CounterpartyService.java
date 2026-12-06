package com.ovenstead.treasury.events2.service;

import com.ovenstead.treasury.events2.domain.Counterparty;
import com.ovenstead.treasury.events2.repository.CounterpartyRepository;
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
        if (rule1Amount(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2Score(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3LimitAmount(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Priority(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5FeeAmount(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Attempts(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7Term(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8RatePercent(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Amount(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Score(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11LimitAmount(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Priority(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13FeeAmount(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Attempts(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15Term(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16RatePercent(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Amount(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Score(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19LimitAmount(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Priority(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21FeeAmount(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Attempts(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23Term(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24RatePercent(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Amount(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Score(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27LimitAmount(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Priority(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29FeeAmount(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30Attempts(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31Term(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32RatePercent(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Amount(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Score(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35LimitAmount(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Priority(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37FeeAmount(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38Attempts(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39Term(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40RatePercent(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Amount(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Score(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43LimitAmount(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Priority(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45FeeAmount(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46Attempts(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47Term(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48RatePercent(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Amount(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Score(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51LimitAmount(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Priority(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53FeeAmount(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54Attempts(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55Term(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56RatePercent(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Amount(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Score(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59LimitAmount(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Priority(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61FeeAmount(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62Attempts(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63Term(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64RatePercent(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Amount(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Score(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67LimitAmount(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Priority(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69FeeAmount(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70Attempts(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71Term(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72RatePercent(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Amount(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Score(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75LimitAmount(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Priority(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77FeeAmount(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78Attempts(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79Term(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80RatePercent(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Amount(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Score(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83LimitAmount(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Priority(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85FeeAmount(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86Attempts(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87Term(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88RatePercent(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Amount(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Score(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91LimitAmount(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Priority(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93FeeAmount(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94Attempts(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95Term(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96RatePercent(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Amount(counterparty)) {
            problems.add("COUNTE_97");
        }
        return problems;
    }

    /** COUNTE_01: amount < 5000. */
    boolean rule1Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_02: score > 37. */
    boolean rule2Score(Counterparty counterparty) {
        return counterparty.getScore() > 37;
    }

    /** COUNTE_03: limitAmount >= 25000. */
    boolean rule3LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_04: priority >= 32. */
    boolean rule4Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 32;
    }

    /** COUNTE_05: feeAmount > 5000. */
    boolean rule5FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_06: attempts > 22. */
    boolean rule6Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 22;
    }

    /** COUNTE_07: term < 22. */
    boolean rule7Term(Counterparty counterparty) {
        return counterparty.getTerm() < 22;
    }

    /** COUNTE_08: ratePercent < 20.2. */
    boolean rule8RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("20.2")) < 0;
    }

    /** COUNTE_09: amount >= 5000. */
    boolean rule9Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_10: score >= 22. */
    boolean rule10Score(Counterparty counterparty) {
        return counterparty.getScore() >= 22;
    }

    /** COUNTE_11: limitAmount >= 25000. */
    boolean rule11LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_12: priority >= 36. */
    boolean rule12Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 36;
    }

    /** COUNTE_13: feeAmount >= 25000. */
    boolean rule13FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_14: attempts < 6. */
    boolean rule14Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 6;
    }

    /** COUNTE_15: term > 14. */
    boolean rule15Term(Counterparty counterparty) {
        return counterparty.getTerm() > 14;
    }

    /** COUNTE_16: ratePercent < 22.59. */
    boolean rule16RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("22.59")) < 0;
    }

    /** COUNTE_17: amount < 25000. */
    boolean rule17Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_18: score >= 22. */
    boolean rule18Score(Counterparty counterparty) {
        return counterparty.getScore() >= 22;
    }

    /** COUNTE_19: limitAmount < 1000. */
    boolean rule19LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_20: priority < 30. */
    boolean rule20Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 30;
    }

    /** COUNTE_21: feeAmount < 250. */
    boolean rule21FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_22: attempts < 29. */
    boolean rule22Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 29;
    }

    /** COUNTE_23: term > 29. */
    boolean rule23Term(Counterparty counterparty) {
        return counterparty.getTerm() > 29;
    }

    /** COUNTE_24: ratePercent < 14.92. */
    boolean rule24RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("14.92")) < 0;
    }

    /** COUNTE_25: amount < 25000. */
    boolean rule25Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_26: score < 13. */
    boolean rule26Score(Counterparty counterparty) {
        return counterparty.getScore() < 13;
    }

    /** COUNTE_27: limitAmount < 500. */
    boolean rule27LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_28: priority < 10. */
    boolean rule28Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 10;
    }

    /** COUNTE_29: feeAmount > 1000. */
    boolean rule29FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_30: attempts >= 11. */
    boolean rule30Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 11;
    }

    /** COUNTE_31: term > 16. */
    boolean rule31Term(Counterparty counterparty) {
        return counterparty.getTerm() > 16;
    }

    /** COUNTE_32: ratePercent > 24.15. */
    boolean rule32RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("24.15")) > 0;
    }

    /** COUNTE_33: amount > 1000. */
    boolean rule33Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_34: score >= 2. */
    boolean rule34Score(Counterparty counterparty) {
        return counterparty.getScore() >= 2;
    }

    /** COUNTE_35: limitAmount < 1000. */
    boolean rule35LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_36: priority < 20. */
    boolean rule36Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 20;
    }

    /** COUNTE_37: feeAmount < 250. */
    boolean rule37FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_38: attempts < 20. */
    boolean rule38Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 20;
    }

    /** COUNTE_39: term >= 30. */
    boolean rule39Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 30;
    }

    /** COUNTE_40: ratePercent < 24.68. */
    boolean rule40RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("24.68")) < 0;
    }

    /** COUNTE_41: amount < 25000. */
    boolean rule41Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_42: score > 24. */
    boolean rule42Score(Counterparty counterparty) {
        return counterparty.getScore() > 24;
    }

    /** COUNTE_43: limitAmount >= 1000. */
    boolean rule43LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_44: priority >= 6. */
    boolean rule44Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 6;
    }

    /** COUNTE_45: feeAmount < 250. */
    boolean rule45FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_46: attempts > 30. */
    boolean rule46Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 30;
    }

    /** COUNTE_47: term < 24. */
    boolean rule47Term(Counterparty counterparty) {
        return counterparty.getTerm() < 24;
    }

    /** COUNTE_48: ratePercent >= 9.62. */
    boolean rule48RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("9.62")) >= 0;
    }

    /** COUNTE_49: amount >= 2500. */
    boolean rule49Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_50: score > 40. */
    boolean rule50Score(Counterparty counterparty) {
        return counterparty.getScore() > 40;
    }

    /** COUNTE_51: limitAmount < 250. */
    boolean rule51LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_52: priority >= 12. */
    boolean rule52Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 12;
    }

    /** COUNTE_53: feeAmount >= 250. */
    boolean rule53FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_54: attempts < 2. */
    boolean rule54Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 2;
    }

    /** COUNTE_55: term >= 31. */
    boolean rule55Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 31;
    }

    /** COUNTE_56: ratePercent < 11.56. */
    boolean rule56RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.56")) < 0;
    }

    /** COUNTE_57: amount > 10000. */
    boolean rule57Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_58: score >= 28. */
    boolean rule58Score(Counterparty counterparty) {
        return counterparty.getScore() >= 28;
    }

    /** COUNTE_59: limitAmount > 2500. */
    boolean rule59LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_60: priority < 36. */
    boolean rule60Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 36;
    }

    /** COUNTE_61: feeAmount < 500. */
    boolean rule61FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_62: attempts < 29. */
    boolean rule62Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 29;
    }

    /** COUNTE_63: term > 13. */
    boolean rule63Term(Counterparty counterparty) {
        return counterparty.getTerm() > 13;
    }

    /** COUNTE_64: ratePercent >= 23.83. */
    boolean rule64RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("23.83")) >= 0;
    }

    /** COUNTE_65: amount > 5000. */
    boolean rule65Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_66: score > 22. */
    boolean rule66Score(Counterparty counterparty) {
        return counterparty.getScore() > 22;
    }

    /** COUNTE_67: limitAmount >= 25000. */
    boolean rule67LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_68: priority < 8. */
    boolean rule68Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 8;
    }

    /** COUNTE_69: feeAmount > 250. */
    boolean rule69FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_70: attempts >= 16. */
    boolean rule70Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 16;
    }

    /** COUNTE_71: term >= 6. */
    boolean rule71Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 6;
    }

    /** COUNTE_72: ratePercent < 28.02. */
    boolean rule72RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("28.02")) < 0;
    }

    /** COUNTE_73: amount >= 1000. */
    boolean rule73Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_74: score > 4. */
    boolean rule74Score(Counterparty counterparty) {
        return counterparty.getScore() > 4;
    }

    /** COUNTE_75: limitAmount >= 25000. */
    boolean rule75LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_76: priority < 33. */
    boolean rule76Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 33;
    }

    /** COUNTE_77: feeAmount >= 250. */
    boolean rule77FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_78: attempts < 36. */
    boolean rule78Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 36;
    }

    /** COUNTE_79: term < 35. */
    boolean rule79Term(Counterparty counterparty) {
        return counterparty.getTerm() < 35;
    }

    /** COUNTE_80: ratePercent > 27.25. */
    boolean rule80RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.25")) > 0;
    }

    /** COUNTE_81: amount >= 250. */
    boolean rule81Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_82: score < 28. */
    boolean rule82Score(Counterparty counterparty) {
        return counterparty.getScore() < 28;
    }

    /** COUNTE_83: limitAmount >= 10000. */
    boolean rule83LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_84: priority > 22. */
    boolean rule84Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 22;
    }

    /** COUNTE_85: feeAmount > 2500. */
    boolean rule85FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_86: attempts > 39. */
    boolean rule86Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 39;
    }

    /** COUNTE_87: term < 19. */
    boolean rule87Term(Counterparty counterparty) {
        return counterparty.getTerm() < 19;
    }

    /** COUNTE_88: ratePercent >= 9.52. */
    boolean rule88RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("9.52")) >= 0;
    }

    /** COUNTE_89: amount > 25000. */
    boolean rule89Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_90: score < 33. */
    boolean rule90Score(Counterparty counterparty) {
        return counterparty.getScore() < 33;
    }

    /** COUNTE_91: limitAmount < 250. */
    boolean rule91LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_92: priority < 20. */
    boolean rule92Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 20;
    }

    /** COUNTE_93: feeAmount < 500. */
    boolean rule93FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_94: attempts > 7. */
    boolean rule94Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 7;
    }

    /** COUNTE_95: term >= 23. */
    boolean rule95Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 23;
    }

    /** COUNTE_96: ratePercent > 29.33. */
    boolean rule96RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("29.33")) > 0;
    }

    /** COUNTE_97: amount >= 10000. */
    boolean rule97Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}
