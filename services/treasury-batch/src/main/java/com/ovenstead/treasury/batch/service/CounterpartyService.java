package com.ovenstead.treasury.batch.service;

import com.ovenstead.treasury.batch.domain.Counterparty;
import com.ovenstead.treasury.batch.repository.CounterpartyRepository;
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
        if (rule2Priority(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Attempts(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Score(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Amount(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6RatePercent(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7LimitAmount(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8Term(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9FeeAmount(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10Priority(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Attempts(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Score(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Amount(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14RatePercent(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15LimitAmount(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16Term(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17FeeAmount(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18Priority(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Attempts(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Score(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Amount(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22RatePercent(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23LimitAmount(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24Term(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25FeeAmount(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26Priority(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Attempts(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Score(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29Amount(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30RatePercent(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31LimitAmount(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32Term(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33FeeAmount(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34Priority(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Attempts(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Score(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37Amount(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38RatePercent(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39LimitAmount(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40Term(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41FeeAmount(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42Priority(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Attempts(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Score(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45Amount(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46RatePercent(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47LimitAmount(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48Term(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49FeeAmount(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50Priority(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Attempts(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Score(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53Amount(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54RatePercent(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55LimitAmount(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56Term(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57FeeAmount(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58Priority(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Attempts(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Score(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61Amount(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62RatePercent(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63LimitAmount(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64Term(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65FeeAmount(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66Priority(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Attempts(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Score(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69Amount(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70RatePercent(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71LimitAmount(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72Term(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73FeeAmount(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74Priority(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Attempts(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Score(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77Amount(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78RatePercent(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79LimitAmount(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80Term(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81FeeAmount(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82Priority(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Attempts(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Score(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85Amount(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86RatePercent(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87LimitAmount(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88Term(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89FeeAmount(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90Priority(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Attempts(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Score(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93Amount(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94RatePercent(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95LimitAmount(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96Term(counterparty)) {
            problems.add("COUNTE_96");
        }
        if (rule97FeeAmount(counterparty)) {
            problems.add("COUNTE_97");
        }
        return problems;
    }

    /** COUNTE_01: feeAmount >= 250. */
    boolean rule1FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_02: priority >= 7. */
    boolean rule2Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 7;
    }

    /** COUNTE_03: attempts > 20. */
    boolean rule3Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 20;
    }

    /** COUNTE_04: score >= 14. */
    boolean rule4Score(Counterparty counterparty) {
        return counterparty.getScore() >= 14;
    }

    /** COUNTE_05: amount >= 25000. */
    boolean rule5Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_06: ratePercent > 19.43. */
    boolean rule6RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("19.43")) > 0;
    }

    /** COUNTE_07: limitAmount < 250. */
    boolean rule7LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_08: term >= 23. */
    boolean rule8Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 23;
    }

    /** COUNTE_09: feeAmount >= 500. */
    boolean rule9FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_10: priority > 29. */
    boolean rule10Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 29;
    }

    /** COUNTE_11: attempts >= 6. */
    boolean rule11Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 6;
    }

    /** COUNTE_12: score > 18. */
    boolean rule12Score(Counterparty counterparty) {
        return counterparty.getScore() > 18;
    }

    /** COUNTE_13: amount > 25000. */
    boolean rule13Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_14: ratePercent > 19.96. */
    boolean rule14RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("19.96")) > 0;
    }

    /** COUNTE_15: limitAmount < 25000. */
    boolean rule15LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_16: term < 22. */
    boolean rule16Term(Counterparty counterparty) {
        return counterparty.getTerm() < 22;
    }

    /** COUNTE_17: feeAmount > 10000. */
    boolean rule17FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_18: priority > 4. */
    boolean rule18Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 4;
    }

    /** COUNTE_19: attempts < 33. */
    boolean rule19Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 33;
    }

    /** COUNTE_20: score > 35. */
    boolean rule20Score(Counterparty counterparty) {
        return counterparty.getScore() > 35;
    }

    /** COUNTE_21: amount < 500. */
    boolean rule21Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_22: ratePercent < 10.18. */
    boolean rule22RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("10.18")) < 0;
    }

    /** COUNTE_23: limitAmount >= 10000. */
    boolean rule23LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_24: term < 30. */
    boolean rule24Term(Counterparty counterparty) {
        return counterparty.getTerm() < 30;
    }

    /** COUNTE_25: feeAmount >= 2500. */
    boolean rule25FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_26: priority > 6. */
    boolean rule26Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 6;
    }

    /** COUNTE_27: attempts < 5. */
    boolean rule27Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 5;
    }

    /** COUNTE_28: score >= 20. */
    boolean rule28Score(Counterparty counterparty) {
        return counterparty.getScore() >= 20;
    }

    /** COUNTE_29: amount > 10000. */
    boolean rule29Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_30: ratePercent >= 28.51. */
    boolean rule30RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("28.51")) >= 0;
    }

    /** COUNTE_31: limitAmount > 1000. */
    boolean rule31LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_32: term < 4. */
    boolean rule32Term(Counterparty counterparty) {
        return counterparty.getTerm() < 4;
    }

    /** COUNTE_33: feeAmount >= 500. */
    boolean rule33FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_34: priority >= 14. */
    boolean rule34Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 14;
    }

    /** COUNTE_35: attempts >= 28. */
    boolean rule35Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 28;
    }

    /** COUNTE_36: score > 18. */
    boolean rule36Score(Counterparty counterparty) {
        return counterparty.getScore() > 18;
    }

    /** COUNTE_37: amount < 250. */
    boolean rule37Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_38: ratePercent < 25.04. */
    boolean rule38RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.04")) < 0;
    }

    /** COUNTE_39: limitAmount > 25000. */
    boolean rule39LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_40: term < 33. */
    boolean rule40Term(Counterparty counterparty) {
        return counterparty.getTerm() < 33;
    }

    /** COUNTE_41: feeAmount < 500. */
    boolean rule41FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_42: priority < 38. */
    boolean rule42Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 38;
    }

    /** COUNTE_43: attempts > 11. */
    boolean rule43Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 11;
    }

    /** COUNTE_44: score > 2. */
    boolean rule44Score(Counterparty counterparty) {
        return counterparty.getScore() > 2;
    }

    /** COUNTE_45: amount >= 1000. */
    boolean rule45Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_46: ratePercent >= 4.12. */
    boolean rule46RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("4.12")) >= 0;
    }

    /** COUNTE_47: limitAmount >= 5000. */
    boolean rule47LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_48: term >= 5. */
    boolean rule48Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 5;
    }

    /** COUNTE_49: feeAmount > 5000. */
    boolean rule49FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_50: priority < 31. */
    boolean rule50Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 31;
    }

    /** COUNTE_51: attempts < 19. */
    boolean rule51Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 19;
    }

    /** COUNTE_52: score >= 2. */
    boolean rule52Score(Counterparty counterparty) {
        return counterparty.getScore() >= 2;
    }

    /** COUNTE_53: amount >= 500. */
    boolean rule53Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_54: ratePercent >= 5.68. */
    boolean rule54RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("5.68")) >= 0;
    }

    /** COUNTE_55: limitAmount > 25000. */
    boolean rule55LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_56: term < 31. */
    boolean rule56Term(Counterparty counterparty) {
        return counterparty.getTerm() < 31;
    }

    /** COUNTE_57: feeAmount >= 5000. */
    boolean rule57FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_58: priority < 9. */
    boolean rule58Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 9;
    }

    /** COUNTE_59: attempts > 34. */
    boolean rule59Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 34;
    }

    /** COUNTE_60: score < 10. */
    boolean rule60Score(Counterparty counterparty) {
        return counterparty.getScore() < 10;
    }

    /** COUNTE_61: amount > 500. */
    boolean rule61Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_62: ratePercent < 16.13. */
    boolean rule62RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.13")) < 0;
    }

    /** COUNTE_63: limitAmount > 500. */
    boolean rule63LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_64: term < 24. */
    boolean rule64Term(Counterparty counterparty) {
        return counterparty.getTerm() < 24;
    }

    /** COUNTE_65: feeAmount >= 250. */
    boolean rule65FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_66: priority >= 33. */
    boolean rule66Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 33;
    }

    /** COUNTE_67: attempts >= 32. */
    boolean rule67Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 32;
    }

    /** COUNTE_68: score > 22. */
    boolean rule68Score(Counterparty counterparty) {
        return counterparty.getScore() > 22;
    }

    /** COUNTE_69: amount < 10000. */
    boolean rule69Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_70: ratePercent > 16.96. */
    boolean rule70RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("16.96")) > 0;
    }

    /** COUNTE_71: limitAmount >= 1000. */
    boolean rule71LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_72: term > 6. */
    boolean rule72Term(Counterparty counterparty) {
        return counterparty.getTerm() > 6;
    }

    /** COUNTE_73: feeAmount >= 1000. */
    boolean rule73FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_74: priority > 40. */
    boolean rule74Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 40;
    }

    /** COUNTE_75: attempts > 5. */
    boolean rule75Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 5;
    }

    /** COUNTE_76: score > 9. */
    boolean rule76Score(Counterparty counterparty) {
        return counterparty.getScore() > 9;
    }

    /** COUNTE_77: amount >= 25000. */
    boolean rule77Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_78: ratePercent > 12.05. */
    boolean rule78RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.05")) > 0;
    }

    /** COUNTE_79: limitAmount >= 250. */
    boolean rule79LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_80: term >= 38. */
    boolean rule80Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 38;
    }

    /** COUNTE_81: feeAmount < 5000. */
    boolean rule81FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** COUNTE_82: priority > 21. */
    boolean rule82Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 21;
    }

    /** COUNTE_83: attempts >= 9. */
    boolean rule83Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 9;
    }

    /** COUNTE_84: score > 10. */
    boolean rule84Score(Counterparty counterparty) {
        return counterparty.getScore() > 10;
    }

    /** COUNTE_85: amount < 500. */
    boolean rule85Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_86: ratePercent < 12.25. */
    boolean rule86RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("12.25")) < 0;
    }

    /** COUNTE_87: limitAmount >= 10000. */
    boolean rule87LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_88: term >= 31. */
    boolean rule88Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 31;
    }

    /** COUNTE_89: feeAmount >= 2500. */
    boolean rule89FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_90: priority < 27. */
    boolean rule90Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 27;
    }

    /** COUNTE_91: attempts >= 29. */
    boolean rule91Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 29;
    }

    /** COUNTE_92: score >= 16. */
    boolean rule92Score(Counterparty counterparty) {
        return counterparty.getScore() >= 16;
    }

    /** COUNTE_93: amount > 25000. */
    boolean rule93Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** COUNTE_94: ratePercent > 23.29. */
    boolean rule94RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("23.29")) > 0;
    }

    /** COUNTE_95: limitAmount >= 500. */
    boolean rule95LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** COUNTE_96: term > 28. */
    boolean rule96Term(Counterparty counterparty) {
        return counterparty.getTerm() > 28;
    }

    /** COUNTE_97: feeAmount >= 2500. */
    boolean rule97FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}
