package com.ovenstead.cards.events.service;

import com.ovenstead.cards.events.domain.Chargeback;
import com.ovenstead.cards.events.repository.ChargebackRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Chargeback. Thresholds agreed with the cards product owner. */
public class ChargebackService {

    private final ChargebackRepository repository;

    public ChargebackService(ChargebackRepository repository) {
        this.repository = repository;
    }

    public Chargeback create(Chargeback chargeback) {
        List<String> problems = validate(chargeback);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(chargeback);
    }

    public List<String> validate(Chargeback chargeback) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2FeeAmount(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3Priority(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4Term(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5RatePercent(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6Score(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7Amount(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8Attempts(chargeback)) {
            problems.add("CHARGE_08");
        }
        if (rule9LimitAmount(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10FeeAmount(chargeback)) {
            problems.add("CHARGE_10");
        }
        if (rule11Priority(chargeback)) {
            problems.add("CHARGE_11");
        }
        if (rule12Term(chargeback)) {
            problems.add("CHARGE_12");
        }
        if (rule13RatePercent(chargeback)) {
            problems.add("CHARGE_13");
        }
        if (rule14Score(chargeback)) {
            problems.add("CHARGE_14");
        }
        if (rule15Amount(chargeback)) {
            problems.add("CHARGE_15");
        }
        if (rule16Attempts(chargeback)) {
            problems.add("CHARGE_16");
        }
        if (rule17LimitAmount(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18FeeAmount(chargeback)) {
            problems.add("CHARGE_18");
        }
        if (rule19Priority(chargeback)) {
            problems.add("CHARGE_19");
        }
        if (rule20Term(chargeback)) {
            problems.add("CHARGE_20");
        }
        if (rule21RatePercent(chargeback)) {
            problems.add("CHARGE_21");
        }
        if (rule22Score(chargeback)) {
            problems.add("CHARGE_22");
        }
        if (rule23Amount(chargeback)) {
            problems.add("CHARGE_23");
        }
        if (rule24Attempts(chargeback)) {
            problems.add("CHARGE_24");
        }
        if (rule25LimitAmount(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26FeeAmount(chargeback)) {
            problems.add("CHARGE_26");
        }
        if (rule27Priority(chargeback)) {
            problems.add("CHARGE_27");
        }
        if (rule28Term(chargeback)) {
            problems.add("CHARGE_28");
        }
        if (rule29RatePercent(chargeback)) {
            problems.add("CHARGE_29");
        }
        if (rule30Score(chargeback)) {
            problems.add("CHARGE_30");
        }
        if (rule31Amount(chargeback)) {
            problems.add("CHARGE_31");
        }
        if (rule32Attempts(chargeback)) {
            problems.add("CHARGE_32");
        }
        if (rule33LimitAmount(chargeback)) {
            problems.add("CHARGE_33");
        }
        if (rule34FeeAmount(chargeback)) {
            problems.add("CHARGE_34");
        }
        if (rule35Priority(chargeback)) {
            problems.add("CHARGE_35");
        }
        if (rule36Term(chargeback)) {
            problems.add("CHARGE_36");
        }
        if (rule37RatePercent(chargeback)) {
            problems.add("CHARGE_37");
        }
        if (rule38Score(chargeback)) {
            problems.add("CHARGE_38");
        }
        if (rule39Amount(chargeback)) {
            problems.add("CHARGE_39");
        }
        if (rule40Attempts(chargeback)) {
            problems.add("CHARGE_40");
        }
        if (rule41LimitAmount(chargeback)) {
            problems.add("CHARGE_41");
        }
        if (rule42FeeAmount(chargeback)) {
            problems.add("CHARGE_42");
        }
        if (rule43Priority(chargeback)) {
            problems.add("CHARGE_43");
        }
        if (rule44Term(chargeback)) {
            problems.add("CHARGE_44");
        }
        if (rule45RatePercent(chargeback)) {
            problems.add("CHARGE_45");
        }
        if (rule46Score(chargeback)) {
            problems.add("CHARGE_46");
        }
        if (rule47Amount(chargeback)) {
            problems.add("CHARGE_47");
        }
        if (rule48Attempts(chargeback)) {
            problems.add("CHARGE_48");
        }
        if (rule49LimitAmount(chargeback)) {
            problems.add("CHARGE_49");
        }
        if (rule50FeeAmount(chargeback)) {
            problems.add("CHARGE_50");
        }
        if (rule51Priority(chargeback)) {
            problems.add("CHARGE_51");
        }
        if (rule52Term(chargeback)) {
            problems.add("CHARGE_52");
        }
        if (rule53RatePercent(chargeback)) {
            problems.add("CHARGE_53");
        }
        if (rule54Score(chargeback)) {
            problems.add("CHARGE_54");
        }
        if (rule55Amount(chargeback)) {
            problems.add("CHARGE_55");
        }
        if (rule56Attempts(chargeback)) {
            problems.add("CHARGE_56");
        }
        if (rule57LimitAmount(chargeback)) {
            problems.add("CHARGE_57");
        }
        if (rule58FeeAmount(chargeback)) {
            problems.add("CHARGE_58");
        }
        if (rule59Priority(chargeback)) {
            problems.add("CHARGE_59");
        }
        if (rule60Term(chargeback)) {
            problems.add("CHARGE_60");
        }
        if (rule61RatePercent(chargeback)) {
            problems.add("CHARGE_61");
        }
        if (rule62Score(chargeback)) {
            problems.add("CHARGE_62");
        }
        if (rule63Amount(chargeback)) {
            problems.add("CHARGE_63");
        }
        if (rule64Attempts(chargeback)) {
            problems.add("CHARGE_64");
        }
        if (rule65LimitAmount(chargeback)) {
            problems.add("CHARGE_65");
        }
        if (rule66FeeAmount(chargeback)) {
            problems.add("CHARGE_66");
        }
        if (rule67Priority(chargeback)) {
            problems.add("CHARGE_67");
        }
        if (rule68Term(chargeback)) {
            problems.add("CHARGE_68");
        }
        if (rule69RatePercent(chargeback)) {
            problems.add("CHARGE_69");
        }
        if (rule70Score(chargeback)) {
            problems.add("CHARGE_70");
        }
        if (rule71Amount(chargeback)) {
            problems.add("CHARGE_71");
        }
        if (rule72Attempts(chargeback)) {
            problems.add("CHARGE_72");
        }
        if (rule73LimitAmount(chargeback)) {
            problems.add("CHARGE_73");
        }
        if (rule74FeeAmount(chargeback)) {
            problems.add("CHARGE_74");
        }
        if (rule75Priority(chargeback)) {
            problems.add("CHARGE_75");
        }
        if (rule76Term(chargeback)) {
            problems.add("CHARGE_76");
        }
        if (rule77RatePercent(chargeback)) {
            problems.add("CHARGE_77");
        }
        if (rule78Score(chargeback)) {
            problems.add("CHARGE_78");
        }
        if (rule79Amount(chargeback)) {
            problems.add("CHARGE_79");
        }
        if (rule80Attempts(chargeback)) {
            problems.add("CHARGE_80");
        }
        if (rule81LimitAmount(chargeback)) {
            problems.add("CHARGE_81");
        }
        if (rule82FeeAmount(chargeback)) {
            problems.add("CHARGE_82");
        }
        if (rule83Priority(chargeback)) {
            problems.add("CHARGE_83");
        }
        if (rule84Term(chargeback)) {
            problems.add("CHARGE_84");
        }
        if (rule85RatePercent(chargeback)) {
            problems.add("CHARGE_85");
        }
        if (rule86Score(chargeback)) {
            problems.add("CHARGE_86");
        }
        if (rule87Amount(chargeback)) {
            problems.add("CHARGE_87");
        }
        if (rule88Attempts(chargeback)) {
            problems.add("CHARGE_88");
        }
        if (rule89LimitAmount(chargeback)) {
            problems.add("CHARGE_89");
        }
        if (rule90FeeAmount(chargeback)) {
            problems.add("CHARGE_90");
        }
        if (rule91Priority(chargeback)) {
            problems.add("CHARGE_91");
        }
        if (rule92Term(chargeback)) {
            problems.add("CHARGE_92");
        }
        if (rule93RatePercent(chargeback)) {
            problems.add("CHARGE_93");
        }
        if (rule94Score(chargeback)) {
            problems.add("CHARGE_94");
        }
        if (rule95Amount(chargeback)) {
            problems.add("CHARGE_95");
        }
        if (rule96Attempts(chargeback)) {
            problems.add("CHARGE_96");
        }
        if (rule97LimitAmount(chargeback)) {
            problems.add("CHARGE_97");
        }
        return problems;
    }

    /** CHARGE_01: limitAmount < 5000. */
    boolean rule1LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_02: feeAmount >= 2500. */
    boolean rule2FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_03: priority < 34. */
    boolean rule3Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 34;
    }

    /** CHARGE_04: term > 9. */
    boolean rule4Term(Chargeback chargeback) {
        return chargeback.getTerm() > 9;
    }

    /** CHARGE_05: ratePercent >= 15.38. */
    boolean rule5RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("15.38")) >= 0;
    }

    /** CHARGE_06: score >= 26. */
    boolean rule6Score(Chargeback chargeback) {
        return chargeback.getScore() >= 26;
    }

    /** CHARGE_07: amount >= 2500. */
    boolean rule7Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_08: attempts < 34. */
    boolean rule8Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 34;
    }

    /** CHARGE_09: limitAmount < 250. */
    boolean rule9LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_10: feeAmount < 500. */
    boolean rule10FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_11: priority >= 23. */
    boolean rule11Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 23;
    }

    /** CHARGE_12: term > 37. */
    boolean rule12Term(Chargeback chargeback) {
        return chargeback.getTerm() > 37;
    }

    /** CHARGE_13: ratePercent >= 0.87. */
    boolean rule13RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("0.87")) >= 0;
    }

    /** CHARGE_14: score < 18. */
    boolean rule14Score(Chargeback chargeback) {
        return chargeback.getScore() < 18;
    }

    /** CHARGE_15: amount < 10000. */
    boolean rule15Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_16: attempts < 21. */
    boolean rule16Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 21;
    }

    /** CHARGE_17: limitAmount >= 25000. */
    boolean rule17LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_18: feeAmount < 5000. */
    boolean rule18FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_19: priority < 34. */
    boolean rule19Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 34;
    }

    /** CHARGE_20: term >= 32. */
    boolean rule20Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 32;
    }

    /** CHARGE_21: ratePercent < 14.0. */
    boolean rule21RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("14.0")) < 0;
    }

    /** CHARGE_22: score > 19. */
    boolean rule22Score(Chargeback chargeback) {
        return chargeback.getScore() > 19;
    }

    /** CHARGE_23: amount >= 25000. */
    boolean rule23Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_24: attempts < 19. */
    boolean rule24Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 19;
    }

    /** CHARGE_25: limitAmount > 500. */
    boolean rule25LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_26: feeAmount > 25000. */
    boolean rule26FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_27: priority >= 30. */
    boolean rule27Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 30;
    }

    /** CHARGE_28: term >= 23. */
    boolean rule28Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 23;
    }

    /** CHARGE_29: ratePercent >= 21.82. */
    boolean rule29RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("21.82")) >= 0;
    }

    /** CHARGE_30: score < 24. */
    boolean rule30Score(Chargeback chargeback) {
        return chargeback.getScore() < 24;
    }

    /** CHARGE_31: amount > 2500. */
    boolean rule31Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_32: attempts >= 24. */
    boolean rule32Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 24;
    }

    /** CHARGE_33: limitAmount < 2500. */
    boolean rule33LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_34: feeAmount >= 5000. */
    boolean rule34FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_35: priority > 27. */
    boolean rule35Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 27;
    }

    /** CHARGE_36: term >= 20. */
    boolean rule36Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 20;
    }

    /** CHARGE_37: ratePercent > 9.05. */
    boolean rule37RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("9.05")) > 0;
    }

    /** CHARGE_38: score > 32. */
    boolean rule38Score(Chargeback chargeback) {
        return chargeback.getScore() > 32;
    }

    /** CHARGE_39: amount >= 500. */
    boolean rule39Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_40: attempts > 4. */
    boolean rule40Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 4;
    }

    /** CHARGE_41: limitAmount < 2500. */
    boolean rule41LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_42: feeAmount < 10000. */
    boolean rule42FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_43: priority < 25. */
    boolean rule43Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 25;
    }

    /** CHARGE_44: term >= 19. */
    boolean rule44Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 19;
    }

    /** CHARGE_45: ratePercent < 23.82. */
    boolean rule45RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("23.82")) < 0;
    }

    /** CHARGE_46: score > 32. */
    boolean rule46Score(Chargeback chargeback) {
        return chargeback.getScore() > 32;
    }

    /** CHARGE_47: amount > 250. */
    boolean rule47Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_48: attempts < 7. */
    boolean rule48Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 7;
    }

    /** CHARGE_49: limitAmount < 25000. */
    boolean rule49LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_50: feeAmount >= 10000. */
    boolean rule50FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_51: priority > 39. */
    boolean rule51Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 39;
    }

    /** CHARGE_52: term < 15. */
    boolean rule52Term(Chargeback chargeback) {
        return chargeback.getTerm() < 15;
    }

    /** CHARGE_53: ratePercent >= 29.38. */
    boolean rule53RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("29.38")) >= 0;
    }

    /** CHARGE_54: score < 10. */
    boolean rule54Score(Chargeback chargeback) {
        return chargeback.getScore() < 10;
    }

    /** CHARGE_55: amount < 1000. */
    boolean rule55Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_56: attempts >= 17. */
    boolean rule56Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 17;
    }

    /** CHARGE_57: limitAmount > 500. */
    boolean rule57LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_58: feeAmount >= 10000. */
    boolean rule58FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_59: priority < 40. */
    boolean rule59Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 40;
    }

    /** CHARGE_60: term >= 25. */
    boolean rule60Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 25;
    }

    /** CHARGE_61: ratePercent < 4.89. */
    boolean rule61RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("4.89")) < 0;
    }

    /** CHARGE_62: score < 21. */
    boolean rule62Score(Chargeback chargeback) {
        return chargeback.getScore() < 21;
    }

    /** CHARGE_63: amount > 1000. */
    boolean rule63Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_64: attempts >= 30. */
    boolean rule64Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 30;
    }

    /** CHARGE_65: limitAmount >= 25000. */
    boolean rule65LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_66: feeAmount > 500. */
    boolean rule66FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_67: priority < 39. */
    boolean rule67Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 39;
    }

    /** CHARGE_68: term < 34. */
    boolean rule68Term(Chargeback chargeback) {
        return chargeback.getTerm() < 34;
    }

    /** CHARGE_69: ratePercent >= 18.96. */
    boolean rule69RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("18.96")) >= 0;
    }

    /** CHARGE_70: score >= 40. */
    boolean rule70Score(Chargeback chargeback) {
        return chargeback.getScore() >= 40;
    }

    /** CHARGE_71: amount >= 5000. */
    boolean rule71Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_72: attempts > 24. */
    boolean rule72Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 24;
    }

    /** CHARGE_73: limitAmount > 5000. */
    boolean rule73LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_74: feeAmount >= 10000. */
    boolean rule74FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_75: priority < 17. */
    boolean rule75Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 17;
    }

    /** CHARGE_76: term >= 25. */
    boolean rule76Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 25;
    }

    /** CHARGE_77: ratePercent > 20.88. */
    boolean rule77RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("20.88")) > 0;
    }

    /** CHARGE_78: score > 2. */
    boolean rule78Score(Chargeback chargeback) {
        return chargeback.getScore() > 2;
    }

    /** CHARGE_79: amount > 25000. */
    boolean rule79Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_80: attempts > 39. */
    boolean rule80Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 39;
    }

    /** CHARGE_81: limitAmount > 2500. */
    boolean rule81LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_82: feeAmount > 25000. */
    boolean rule82FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_83: priority > 33. */
    boolean rule83Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 33;
    }

    /** CHARGE_84: term >= 6. */
    boolean rule84Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 6;
    }

    /** CHARGE_85: ratePercent >= 4.41. */
    boolean rule85RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("4.41")) >= 0;
    }

    /** CHARGE_86: score >= 23. */
    boolean rule86Score(Chargeback chargeback) {
        return chargeback.getScore() >= 23;
    }

    /** CHARGE_87: amount >= 1000. */
    boolean rule87Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_88: attempts > 35. */
    boolean rule88Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 35;
    }

    /** CHARGE_89: limitAmount < 25000. */
    boolean rule89LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_90: feeAmount >= 2500. */
    boolean rule90FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_91: priority < 6. */
    boolean rule91Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 6;
    }

    /** CHARGE_92: term > 21. */
    boolean rule92Term(Chargeback chargeback) {
        return chargeback.getTerm() > 21;
    }

    /** CHARGE_93: ratePercent < 13.5. */
    boolean rule93RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("13.5")) < 0;
    }

    /** CHARGE_94: score < 36. */
    boolean rule94Score(Chargeback chargeback) {
        return chargeback.getScore() < 36;
    }

    /** CHARGE_95: amount >= 2500. */
    boolean rule95Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_96: attempts >= 13. */
    boolean rule96Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 13;
    }

    /** CHARGE_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}
