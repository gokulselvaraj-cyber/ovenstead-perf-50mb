package com.ovenstead.treasury.ops3.service;

import com.ovenstead.treasury.ops3.domain.Counterparty;
import com.ovenstead.treasury.ops3.repository.CounterpartyRepository;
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
        if (rule1Term(counterparty)) {
            problems.add("COUNTE_01");
        }
        if (rule2Priority(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3LimitAmount(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Score(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5RatePercent(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6Attempts(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7Amount(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8FeeAmount(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Term(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Priority(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11LimitAmount(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Score(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13RatePercent(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14Attempts(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15Amount(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16FeeAmount(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Term(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Priority(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19LimitAmount(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Score(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21RatePercent(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22Attempts(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23Amount(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24FeeAmount(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Term(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Priority(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27LimitAmount(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Score(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29RatePercent(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30Attempts(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31Amount(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32FeeAmount(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Term(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Priority(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35LimitAmount(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Score(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37RatePercent(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38Attempts(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39Amount(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40FeeAmount(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Term(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Priority(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43LimitAmount(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Score(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45RatePercent(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46Attempts(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47Amount(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48FeeAmount(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Term(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Priority(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51LimitAmount(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Score(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53RatePercent(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54Attempts(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55Amount(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56FeeAmount(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Term(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Priority(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59LimitAmount(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Score(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61RatePercent(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62Attempts(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63Amount(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64FeeAmount(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Term(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Priority(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67LimitAmount(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Score(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69RatePercent(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70Attempts(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71Amount(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72FeeAmount(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Term(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Priority(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75LimitAmount(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Score(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77RatePercent(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78Attempts(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79Amount(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80FeeAmount(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Term(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Priority(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83LimitAmount(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Score(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85RatePercent(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86Attempts(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87Amount(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88FeeAmount(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Term(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Priority(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91LimitAmount(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Score(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93RatePercent(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94Attempts(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95Amount(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96FeeAmount(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97Term(counterparty)) {
            problems.add("COUNTE_97");
        }
        return problems;
    }

    /** COUNTE_01: term > 12. */
    boolean rule1Term(Counterparty counterparty) {
        return counterparty.getTerm() > 12;
    }

    /** COUNTE_02: priority > 18. */
    boolean rule2Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 18;
    }

    /** COUNTE_03: limitAmount > 2500. */
    boolean rule3LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_04: score > 30. */
    boolean rule4Score(Counterparty counterparty) {
        return counterparty.getScore() > 30;
    }

    /** COUNTE_05: ratePercent > 12.22. */
    boolean rule5RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.22")) > 0;
    }

    /** COUNTE_06: attempts < 35. */
    boolean rule6Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 35;
    }

    /** COUNTE_07: amount > 250. */
    boolean rule7Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_08: feeAmount < 10000. */
    boolean rule8FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_09: term >= 10. */
    boolean rule9Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 10;
    }

    /** COUNTE_10: priority > 11. */
    boolean rule10Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 11;
    }

    /** COUNTE_11: limitAmount < 10000. */
    boolean rule11LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_12: score > 25. */
    boolean rule12Score(Counterparty counterparty) {
        return counterparty.getScore() > 25;
    }

    /** COUNTE_13: ratePercent < 5.83. */
    boolean rule13RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("5.83")) < 0;
    }

    /** COUNTE_14: attempts < 25. */
    boolean rule14Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 25;
    }

    /** COUNTE_15: amount >= 10000. */
    boolean rule15Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_16: feeAmount > 500. */
    boolean rule16FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_17: term < 12. */
    boolean rule17Term(Counterparty counterparty) {
        return counterparty.getTerm() < 12;
    }

    /** COUNTE_18: priority < 15. */
    boolean rule18Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 15;
    }

    /** COUNTE_19: limitAmount >= 2500. */
    boolean rule19LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_20: score > 31. */
    boolean rule20Score(Counterparty counterparty) {
        return counterparty.getScore() > 31;
    }

    /** COUNTE_21: ratePercent >= 3.3. */
    boolean rule21RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("3.3")) >= 0;
    }

    /** COUNTE_22: attempts > 26. */
    boolean rule22Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 26;
    }

    /** COUNTE_23: amount < 1000. */
    boolean rule23Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_24: feeAmount > 10000. */
    boolean rule24FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_25: term > 5. */
    boolean rule25Term(Counterparty counterparty) {
        return counterparty.getTerm() > 5;
    }

    /** COUNTE_26: priority >= 29. */
    boolean rule26Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 29;
    }

    /** COUNTE_27: limitAmount < 250. */
    boolean rule27LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_28: score < 36. */
    boolean rule28Score(Counterparty counterparty) {
        return counterparty.getScore() < 36;
    }

    /** COUNTE_29: ratePercent >= 26.07. */
    boolean rule29RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("26.07")) >= 0;
    }

    /** COUNTE_30: attempts > 34. */
    boolean rule30Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 34;
    }

    /** COUNTE_31: amount < 2500. */
    boolean rule31Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_32: feeAmount > 2500. */
    boolean rule32FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_33: term < 5. */
    boolean rule33Term(Counterparty counterparty) {
        return counterparty.getTerm() < 5;
    }

    /** COUNTE_34: priority >= 33. */
    boolean rule34Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 33;
    }

    /** COUNTE_35: limitAmount > 250. */
    boolean rule35LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** COUNTE_36: score >= 18. */
    boolean rule36Score(Counterparty counterparty) {
        return counterparty.getScore() >= 18;
    }

    /** COUNTE_37: ratePercent < 12.67. */
    boolean rule37RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.67")) < 0;
    }

    /** COUNTE_38: attempts >= 15. */
    boolean rule38Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 15;
    }

    /** COUNTE_39: amount > 1000. */
    boolean rule39Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_40: feeAmount < 2500. */
    boolean rule40FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_41: term > 16. */
    boolean rule41Term(Counterparty counterparty) {
        return counterparty.getTerm() > 16;
    }

    /** COUNTE_42: priority > 7. */
    boolean rule42Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 7;
    }

    /** COUNTE_43: limitAmount >= 250. */
    boolean rule43LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_44: score >= 22. */
    boolean rule44Score(Counterparty counterparty) {
        return counterparty.getScore() >= 22;
    }

    /** COUNTE_45: ratePercent > 14.63. */
    boolean rule45RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("14.63")) > 0;
    }

    /** COUNTE_46: attempts < 26. */
    boolean rule46Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 26;
    }

    /** COUNTE_47: amount > 10000. */
    boolean rule47Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_48: feeAmount < 5000. */
    boolean rule48FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_49: term >= 35. */
    boolean rule49Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 35;
    }

    /** COUNTE_50: priority > 24. */
    boolean rule50Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 24;
    }

    /** COUNTE_51: limitAmount < 1000. */
    boolean rule51LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_52: score < 40. */
    boolean rule52Score(Counterparty counterparty) {
        return counterparty.getScore() < 40;
    }

    /** COUNTE_53: ratePercent < 19.26. */
    boolean rule53RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("19.26")) < 0;
    }

    /** COUNTE_54: attempts < 9. */
    boolean rule54Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 9;
    }

    /** COUNTE_55: amount > 10000. */
    boolean rule55Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_56: feeAmount < 2500. */
    boolean rule56FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_57: term > 6. */
    boolean rule57Term(Counterparty counterparty) {
        return counterparty.getTerm() > 6;
    }

    /** COUNTE_58: priority < 4. */
    boolean rule58Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 4;
    }

    /** COUNTE_59: limitAmount >= 25000. */
    boolean rule59LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_60: score < 9. */
    boolean rule60Score(Counterparty counterparty) {
        return counterparty.getScore() < 9;
    }

    /** COUNTE_61: ratePercent >= 14.88. */
    boolean rule61RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("14.88")) >= 0;
    }

    /** COUNTE_62: attempts >= 26. */
    boolean rule62Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 26;
    }

    /** COUNTE_63: amount > 500. */
    boolean rule63Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_64: feeAmount >= 2500. */
    boolean rule64FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_65: term > 23. */
    boolean rule65Term(Counterparty counterparty) {
        return counterparty.getTerm() > 23;
    }

    /** COUNTE_66: priority > 19. */
    boolean rule66Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 19;
    }

    /** COUNTE_67: limitAmount < 1000. */
    boolean rule67LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** COUNTE_68: score < 28. */
    boolean rule68Score(Counterparty counterparty) {
        return counterparty.getScore() < 28;
    }

    /** COUNTE_69: ratePercent >= 27.0. */
    boolean rule69RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.0")) >= 0;
    }

    /** COUNTE_70: attempts < 33. */
    boolean rule70Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 33;
    }

    /** COUNTE_71: amount < 2500. */
    boolean rule71Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_72: feeAmount < 2500. */
    boolean rule72FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_73: term >= 5. */
    boolean rule73Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 5;
    }

    /** COUNTE_74: priority >= 4. */
    boolean rule74Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 4;
    }

    /** COUNTE_75: limitAmount > 500. */
    boolean rule75LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_76: score >= 18. */
    boolean rule76Score(Counterparty counterparty) {
        return counterparty.getScore() >= 18;
    }

    /** COUNTE_77: ratePercent >= 4.87. */
    boolean rule77RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("4.87")) >= 0;
    }

    /** COUNTE_78: attempts > 13. */
    boolean rule78Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 13;
    }

    /** COUNTE_79: amount < 250. */
    boolean rule79Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_80: feeAmount > 5000. */
    boolean rule80FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_81: term >= 36. */
    boolean rule81Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 36;
    }

    /** COUNTE_82: priority < 16. */
    boolean rule82Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 16;
    }

    /** COUNTE_83: limitAmount > 10000. */
    boolean rule83LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_84: score > 22. */
    boolean rule84Score(Counterparty counterparty) {
        return counterparty.getScore() > 22;
    }

    /** COUNTE_85: ratePercent < 4.01. */
    boolean rule85RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("4.01")) < 0;
    }

    /** COUNTE_86: attempts < 27. */
    boolean rule86Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 27;
    }

    /** COUNTE_87: amount > 10000. */
    boolean rule87Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_88: feeAmount < 2500. */
    boolean rule88FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_89: term >= 7. */
    boolean rule89Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 7;
    }

    /** COUNTE_90: priority >= 2. */
    boolean rule90Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 2;
    }

    /** COUNTE_91: limitAmount > 5000. */
    boolean rule91LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_92: score >= 17. */
    boolean rule92Score(Counterparty counterparty) {
        return counterparty.getScore() >= 17;
    }

    /** COUNTE_93: ratePercent > 0.97. */
    boolean rule93RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("0.97")) > 0;
    }

    /** COUNTE_94: attempts > 35. */
    boolean rule94Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 35;
    }

    /** COUNTE_95: amount > 10000. */
    boolean rule95Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_96: feeAmount > 500. */
    boolean rule96FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_97: term > 17. */
    boolean rule97Term(Counterparty counterparty) {
        return counterparty.getTerm() > 17;
    }
}
