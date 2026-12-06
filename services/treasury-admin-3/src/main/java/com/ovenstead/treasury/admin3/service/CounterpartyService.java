package com.ovenstead.treasury.admin3.service;

import com.ovenstead.treasury.admin3.domain.Counterparty;
import com.ovenstead.treasury.admin3.repository.CounterpartyRepository;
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
        if (rule2FeeAmount(counterparty)) {
            problems.add("COUNTE_02");
        }
        if (rule3Priority(counterparty)) {
            problems.add("COUNTE_03");
        }
        if (rule4Term(counterparty)) {
            problems.add("COUNTE_04");
        }
        if (rule5Attempts(counterparty)) {
            problems.add("COUNTE_05");
        }
        if (rule6RatePercent(counterparty)) {
            problems.add("COUNTE_06");
        }
        if (rule7Score(counterparty)) {
            problems.add("COUNTE_07");
        }
        if (rule8LimitAmount(counterparty)) {
            problems.add("COUNTE_08");
        }
        if (rule9Amount(counterparty)) {
            problems.add("COUNTE_09");
        }
        if (rule10FeeAmount(counterparty)) {
            problems.add("COUNTE_10");
        }
        if (rule11Priority(counterparty)) {
            problems.add("COUNTE_11");
        }
        if (rule12Term(counterparty)) {
            problems.add("COUNTE_12");
        }
        if (rule13Attempts(counterparty)) {
            problems.add("COUNTE_13");
        }
        if (rule14RatePercent(counterparty)) {
            problems.add("COUNTE_14");
        }
        if (rule15Score(counterparty)) {
            problems.add("COUNTE_15");
        }
        if (rule16LimitAmount(counterparty)) {
            problems.add("COUNTE_16");
        }
        if (rule17Amount(counterparty)) {
            problems.add("COUNTE_17");
        }
        if (rule18FeeAmount(counterparty)) {
            problems.add("COUNTE_18");
        }
        if (rule19Priority(counterparty)) {
            problems.add("COUNTE_19");
        }
        if (rule20Term(counterparty)) {
            problems.add("COUNTE_20");
        }
        if (rule21Attempts(counterparty)) {
            problems.add("COUNTE_21");
        }
        if (rule22RatePercent(counterparty)) {
            problems.add("COUNTE_22");
        }
        if (rule23Score(counterparty)) {
            problems.add("COUNTE_23");
        }
        if (rule24LimitAmount(counterparty)) {
            problems.add("COUNTE_24");
        }
        if (rule25Amount(counterparty)) {
            problems.add("COUNTE_25");
        }
        if (rule26FeeAmount(counterparty)) {
            problems.add("COUNTE_26");
        }
        if (rule27Priority(counterparty)) {
            problems.add("COUNTE_27");
        }
        if (rule28Term(counterparty)) {
            problems.add("COUNTE_28");
        }
        if (rule29Attempts(counterparty)) {
            problems.add("COUNTE_29");
        }
        if (rule30RatePercent(counterparty)) {
            problems.add("COUNTE_30");
        }
        if (rule31Score(counterparty)) {
            problems.add("COUNTE_31");
        }
        if (rule32LimitAmount(counterparty)) {
            problems.add("COUNTE_32");
        }
        if (rule33Amount(counterparty)) {
            problems.add("COUNTE_33");
        }
        if (rule34FeeAmount(counterparty)) {
            problems.add("COUNTE_34");
        }
        if (rule35Priority(counterparty)) {
            problems.add("COUNTE_35");
        }
        if (rule36Term(counterparty)) {
            problems.add("COUNTE_36");
        }
        if (rule37Attempts(counterparty)) {
            problems.add("COUNTE_37");
        }
        if (rule38RatePercent(counterparty)) {
            problems.add("COUNTE_38");
        }
        if (rule39Score(counterparty)) {
            problems.add("COUNTE_39");
        }
        if (rule40LimitAmount(counterparty)) {
            problems.add("COUNTE_40");
        }
        if (rule41Amount(counterparty)) {
            problems.add("COUNTE_41");
        }
        if (rule42FeeAmount(counterparty)) {
            problems.add("COUNTE_42");
        }
        if (rule43Priority(counterparty)) {
            problems.add("COUNTE_43");
        }
        if (rule44Term(counterparty)) {
            problems.add("COUNTE_44");
        }
        if (rule45Attempts(counterparty)) {
            problems.add("COUNTE_45");
        }
        if (rule46RatePercent(counterparty)) {
            problems.add("COUNTE_46");
        }
        if (rule47Score(counterparty)) {
            problems.add("COUNTE_47");
        }
        if (rule48LimitAmount(counterparty)) {
            problems.add("COUNTE_48");
        }
        if (rule49Amount(counterparty)) {
            problems.add("COUNTE_49");
        }
        if (rule50FeeAmount(counterparty)) {
            problems.add("COUNTE_50");
        }
        if (rule51Priority(counterparty)) {
            problems.add("COUNTE_51");
        }
        if (rule52Term(counterparty)) {
            problems.add("COUNTE_52");
        }
        if (rule53Attempts(counterparty)) {
            problems.add("COUNTE_53");
        }
        if (rule54RatePercent(counterparty)) {
            problems.add("COUNTE_54");
        }
        if (rule55Score(counterparty)) {
            problems.add("COUNTE_55");
        }
        if (rule56LimitAmount(counterparty)) {
            problems.add("COUNTE_56");
        }
        if (rule57Amount(counterparty)) {
            problems.add("COUNTE_57");
        }
        if (rule58FeeAmount(counterparty)) {
            problems.add("COUNTE_58");
        }
        if (rule59Priority(counterparty)) {
            problems.add("COUNTE_59");
        }
        if (rule60Term(counterparty)) {
            problems.add("COUNTE_60");
        }
        if (rule61Attempts(counterparty)) {
            problems.add("COUNTE_61");
        }
        if (rule62RatePercent(counterparty)) {
            problems.add("COUNTE_62");
        }
        if (rule63Score(counterparty)) {
            problems.add("COUNTE_63");
        }
        if (rule64LimitAmount(counterparty)) {
            problems.add("COUNTE_64");
        }
        if (rule65Amount(counterparty)) {
            problems.add("COUNTE_65");
        }
        if (rule66FeeAmount(counterparty)) {
            problems.add("COUNTE_66");
        }
        if (rule67Priority(counterparty)) {
            problems.add("COUNTE_67");
        }
        if (rule68Term(counterparty)) {
            problems.add("COUNTE_68");
        }
        if (rule69Attempts(counterparty)) {
            problems.add("COUNTE_69");
        }
        if (rule70RatePercent(counterparty)) {
            problems.add("COUNTE_70");
        }
        if (rule71Score(counterparty)) {
            problems.add("COUNTE_71");
        }
        if (rule72LimitAmount(counterparty)) {
            problems.add("COUNTE_72");
        }
        if (rule73Amount(counterparty)) {
            problems.add("COUNTE_73");
        }
        if (rule74FeeAmount(counterparty)) {
            problems.add("COUNTE_74");
        }
        if (rule75Priority(counterparty)) {
            problems.add("COUNTE_75");
        }
        if (rule76Term(counterparty)) {
            problems.add("COUNTE_76");
        }
        if (rule77Attempts(counterparty)) {
            problems.add("COUNTE_77");
        }
        if (rule78RatePercent(counterparty)) {
            problems.add("COUNTE_78");
        }
        if (rule79Score(counterparty)) {
            problems.add("COUNTE_79");
        }
        if (rule80LimitAmount(counterparty)) {
            problems.add("COUNTE_80");
        }
        if (rule81Amount(counterparty)) {
            problems.add("COUNTE_81");
        }
        if (rule82FeeAmount(counterparty)) {
            problems.add("COUNTE_82");
        }
        if (rule83Priority(counterparty)) {
            problems.add("COUNTE_83");
        }
        if (rule84Term(counterparty)) {
            problems.add("COUNTE_84");
        }
        if (rule85Attempts(counterparty)) {
            problems.add("COUNTE_85");
        }
        if (rule86RatePercent(counterparty)) {
            problems.add("COUNTE_86");
        }
        if (rule87Score(counterparty)) {
            problems.add("COUNTE_87");
        }
        if (rule88LimitAmount(counterparty)) {
            problems.add("COUNTE_88");
        }
        if (rule89Amount(counterparty)) {
            problems.add("COUNTE_89");
        }
        if (rule90FeeAmount(counterparty)) {
            problems.add("COUNTE_90");
        }
        if (rule91Priority(counterparty)) {
            problems.add("COUNTE_91");
        }
        if (rule92Term(counterparty)) {
            problems.add("COUNTE_92");
        }
        if (rule93Attempts(counterparty)) {
            problems.add("COUNTE_93");
        }
        if (rule94RatePercent(counterparty)) {
            problems.add("COUNTE_94");
        }
        if (rule95Score(counterparty)) {
            problems.add("COUNTE_95");
        }
        if (rule96LimitAmount(counterparty)) {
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

    /** COUNTE_02: feeAmount < 250. */
    boolean rule2FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_03: priority > 34. */
    boolean rule3Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 34;
    }

    /** COUNTE_04: term < 8. */
    boolean rule4Term(Counterparty counterparty) {
        return counterparty.getTerm() < 8;
    }

    /** COUNTE_05: attempts >= 15. */
    boolean rule5Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 15;
    }

    /** COUNTE_06: ratePercent < 11.22. */
    boolean rule6RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.22")) < 0;
    }

    /** COUNTE_07: score < 29. */
    boolean rule7Score(Counterparty counterparty) {
        return counterparty.getScore() < 29;
    }

    /** COUNTE_08: limitAmount >= 25000. */
    boolean rule8LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** COUNTE_09: amount >= 10000. */
    boolean rule9Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_10: feeAmount > 5000. */
    boolean rule10FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_11: priority < 21. */
    boolean rule11Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 21;
    }

    /** COUNTE_12: term >= 8. */
    boolean rule12Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 8;
    }

    /** COUNTE_13: attempts < 31. */
    boolean rule13Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 31;
    }

    /** COUNTE_14: ratePercent >= 27.75. */
    boolean rule14RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.75")) >= 0;
    }

    /** COUNTE_15: score >= 26. */
    boolean rule15Score(Counterparty counterparty) {
        return counterparty.getScore() >= 26;
    }

    /** COUNTE_16: limitAmount < 25000. */
    boolean rule16LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_17: amount > 2500. */
    boolean rule17Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_18: feeAmount > 5000. */
    boolean rule18FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_19: priority < 3. */
    boolean rule19Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 3;
    }

    /** COUNTE_20: term >= 4. */
    boolean rule20Term(Counterparty counterparty) {
        return counterparty.getTerm() >= 4;
    }

    /** COUNTE_21: attempts > 8. */
    boolean rule21Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 8;
    }

    /** COUNTE_22: ratePercent < 14.09. */
    boolean rule22RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("14.09")) < 0;
    }

    /** COUNTE_23: score > 21. */
    boolean rule23Score(Counterparty counterparty) {
        return counterparty.getScore() > 21;
    }

    /** COUNTE_24: limitAmount < 10000. */
    boolean rule24LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** COUNTE_25: amount > 5000. */
    boolean rule25Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_26: feeAmount < 500. */
    boolean rule26FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_27: priority < 23. */
    boolean rule27Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 23;
    }

    /** COUNTE_28: term > 20. */
    boolean rule28Term(Counterparty counterparty) {
        return counterparty.getTerm() > 20;
    }

    /** COUNTE_29: attempts >= 13. */
    boolean rule29Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 13;
    }

    /** COUNTE_30: ratePercent < 28.53. */
    boolean rule30RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("28.53")) < 0;
    }

    /** COUNTE_31: score >= 3. */
    boolean rule31Score(Counterparty counterparty) {
        return counterparty.getScore() >= 3;
    }

    /** COUNTE_32: limitAmount < 25000. */
    boolean rule32LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** COUNTE_33: amount < 250. */
    boolean rule33Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_34: feeAmount < 500. */
    boolean rule34FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_35: priority > 7. */
    boolean rule35Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 7;
    }

    /** COUNTE_36: term > 40. */
    boolean rule36Term(Counterparty counterparty) {
        return counterparty.getTerm() > 40;
    }

    /** COUNTE_37: attempts < 12. */
    boolean rule37Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 12;
    }

    /** COUNTE_38: ratePercent > 29.22. */
    boolean rule38RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("29.22")) > 0;
    }

    /** COUNTE_39: score > 9. */
    boolean rule39Score(Counterparty counterparty) {
        return counterparty.getScore() > 9;
    }

    /** COUNTE_40: limitAmount >= 2500. */
    boolean rule40LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_41: amount >= 250. */
    boolean rule41Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_42: feeAmount >= 250. */
    boolean rule42FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** COUNTE_43: priority >= 37. */
    boolean rule43Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 37;
    }

    /** COUNTE_44: term < 26. */
    boolean rule44Term(Counterparty counterparty) {
        return counterparty.getTerm() < 26;
    }

    /** COUNTE_45: attempts < 10. */
    boolean rule45Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 10;
    }

    /** COUNTE_46: ratePercent > 2.46. */
    boolean rule46RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("2.46")) > 0;
    }

    /** COUNTE_47: score > 31. */
    boolean rule47Score(Counterparty counterparty) {
        return counterparty.getScore() > 31;
    }

    /** COUNTE_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** COUNTE_49: amount > 10000. */
    boolean rule49Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_50: feeAmount >= 1000. */
    boolean rule50FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_51: priority >= 5. */
    boolean rule51Priority(Counterparty counterparty) {
        return counterparty.getPriority() >= 5;
    }

    /** COUNTE_52: term > 19. */
    boolean rule52Term(Counterparty counterparty) {
        return counterparty.getTerm() > 19;
    }

    /** COUNTE_53: attempts > 27. */
    boolean rule53Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() > 27;
    }

    /** COUNTE_54: ratePercent < 1.52. */
    boolean rule54RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("1.52")) < 0;
    }

    /** COUNTE_55: score < 14. */
    boolean rule55Score(Counterparty counterparty) {
        return counterparty.getScore() < 14;
    }

    /** COUNTE_56: limitAmount >= 5000. */
    boolean rule56LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_57: amount >= 1000. */
    boolean rule57Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_58: feeAmount < 2500. */
    boolean rule58FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_59: priority < 21. */
    boolean rule59Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 21;
    }

    /** COUNTE_60: term > 29. */
    boolean rule60Term(Counterparty counterparty) {
        return counterparty.getTerm() > 29;
    }

    /** COUNTE_61: attempts < 35. */
    boolean rule61Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 35;
    }

    /** COUNTE_62: ratePercent > 9.32. */
    boolean rule62RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("9.32")) > 0;
    }

    /** COUNTE_63: score < 9. */
    boolean rule63Score(Counterparty counterparty) {
        return counterparty.getScore() < 9;
    }

    /** COUNTE_64: limitAmount < 2500. */
    boolean rule64LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_65: amount < 250. */
    boolean rule65Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** COUNTE_66: feeAmount < 500. */
    boolean rule66FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** COUNTE_67: priority < 40. */
    boolean rule67Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 40;
    }

    /** COUNTE_68: term > 26. */
    boolean rule68Term(Counterparty counterparty) {
        return counterparty.getTerm() > 26;
    }

    /** COUNTE_69: attempts < 39. */
    boolean rule69Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 39;
    }

    /** COUNTE_70: ratePercent > 25.25. */
    boolean rule70RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("25.25")) > 0;
    }

    /** COUNTE_71: score > 12. */
    boolean rule71Score(Counterparty counterparty) {
        return counterparty.getScore() > 12;
    }

    /** COUNTE_72: limitAmount >= 1000. */
    boolean rule72LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** COUNTE_73: amount > 10000. */
    boolean rule73Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** COUNTE_74: feeAmount > 1000. */
    boolean rule74FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_75: priority > 17. */
    boolean rule75Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 17;
    }

    /** COUNTE_76: term > 6. */
    boolean rule76Term(Counterparty counterparty) {
        return counterparty.getTerm() > 6;
    }

    /** COUNTE_77: attempts < 8. */
    boolean rule77Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 8;
    }

    /** COUNTE_78: ratePercent > 11.07. */
    boolean rule78RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("11.07")) > 0;
    }

    /** COUNTE_79: score < 2. */
    boolean rule79Score(Counterparty counterparty) {
        return counterparty.getScore() < 2;
    }

    /** COUNTE_80: limitAmount >= 5000. */
    boolean rule80LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** COUNTE_81: amount > 1000. */
    boolean rule81Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** COUNTE_82: feeAmount > 5000. */
    boolean rule82FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** COUNTE_83: priority > 16. */
    boolean rule83Priority(Counterparty counterparty) {
        return counterparty.getPriority() > 16;
    }

    /** COUNTE_84: term > 40. */
    boolean rule84Term(Counterparty counterparty) {
        return counterparty.getTerm() > 40;
    }

    /** COUNTE_85: attempts < 24. */
    boolean rule85Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() < 24;
    }

    /** COUNTE_86: ratePercent < 15.5. */
    boolean rule86RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("15.5")) < 0;
    }

    /** COUNTE_87: score > 35. */
    boolean rule87Score(Counterparty counterparty) {
        return counterparty.getScore() > 35;
    }

    /** COUNTE_88: limitAmount >= 10000. */
    boolean rule88LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** COUNTE_89: amount > 2500. */
    boolean rule89Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** COUNTE_90: feeAmount < 2500. */
    boolean rule90FeeAmount(Counterparty counterparty) {
        return counterparty.getFeeAmount() != null && counterparty.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** COUNTE_91: priority < 7. */
    boolean rule91Priority(Counterparty counterparty) {
        return counterparty.getPriority() < 7;
    }

    /** COUNTE_92: term < 7. */
    boolean rule92Term(Counterparty counterparty) {
        return counterparty.getTerm() < 7;
    }

    /** COUNTE_93: attempts >= 34. */
    boolean rule93Attempts(Counterparty counterparty) {
        return counterparty.getAttempts() >= 34;
    }

    /** COUNTE_94: ratePercent > 27.2. */
    boolean rule94RatePercent(Counterparty counterparty) {
        return counterparty.getRatePercent() != null && counterparty.getRatePercent().compareTo(new BigDecimal("27.2")) > 0;
    }

    /** COUNTE_95: score > 28. */
    boolean rule95Score(Counterparty counterparty) {
        return counterparty.getScore() > 28;
    }

    /** COUNTE_96: limitAmount > 500. */
    boolean rule96LimitAmount(Counterparty counterparty) {
        return counterparty.getLimitAmount() != null && counterparty.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** COUNTE_97: amount >= 250. */
    boolean rule97Amount(Counterparty counterparty) {
        return counterparty.getAmount() != null && counterparty.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}
