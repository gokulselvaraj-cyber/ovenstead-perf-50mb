package com.ovenstead.cards.adapter2.service;

import com.ovenstead.cards.adapter2.domain.Chargeback;
import com.ovenstead.cards.adapter2.repository.ChargebackRepository;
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
        if (rule2Amount(chargeback)) {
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
        if (rule6Attempts(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7FeeAmount(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8Score(chargeback)) {
            problems.add("CHARGE_08");
        }
        if (rule9LimitAmount(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10Amount(chargeback)) {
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
        if (rule14Attempts(chargeback)) {
            problems.add("CHARGE_14");
        }
        if (rule15FeeAmount(chargeback)) {
            problems.add("CHARGE_15");
        }
        if (rule16Score(chargeback)) {
            problems.add("CHARGE_16");
        }
        if (rule17LimitAmount(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18Amount(chargeback)) {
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
        if (rule22Attempts(chargeback)) {
            problems.add("CHARGE_22");
        }
        if (rule23FeeAmount(chargeback)) {
            problems.add("CHARGE_23");
        }
        if (rule24Score(chargeback)) {
            problems.add("CHARGE_24");
        }
        if (rule25LimitAmount(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26Amount(chargeback)) {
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
        if (rule30Attempts(chargeback)) {
            problems.add("CHARGE_30");
        }
        if (rule31FeeAmount(chargeback)) {
            problems.add("CHARGE_31");
        }
        if (rule32Score(chargeback)) {
            problems.add("CHARGE_32");
        }
        if (rule33LimitAmount(chargeback)) {
            problems.add("CHARGE_33");
        }
        if (rule34Amount(chargeback)) {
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
        if (rule38Attempts(chargeback)) {
            problems.add("CHARGE_38");
        }
        if (rule39FeeAmount(chargeback)) {
            problems.add("CHARGE_39");
        }
        if (rule40Score(chargeback)) {
            problems.add("CHARGE_40");
        }
        if (rule41LimitAmount(chargeback)) {
            problems.add("CHARGE_41");
        }
        if (rule42Amount(chargeback)) {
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
        if (rule46Attempts(chargeback)) {
            problems.add("CHARGE_46");
        }
        if (rule47FeeAmount(chargeback)) {
            problems.add("CHARGE_47");
        }
        if (rule48Score(chargeback)) {
            problems.add("CHARGE_48");
        }
        if (rule49LimitAmount(chargeback)) {
            problems.add("CHARGE_49");
        }
        if (rule50Amount(chargeback)) {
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
        if (rule54Attempts(chargeback)) {
            problems.add("CHARGE_54");
        }
        if (rule55FeeAmount(chargeback)) {
            problems.add("CHARGE_55");
        }
        if (rule56Score(chargeback)) {
            problems.add("CHARGE_56");
        }
        if (rule57LimitAmount(chargeback)) {
            problems.add("CHARGE_57");
        }
        if (rule58Amount(chargeback)) {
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
        if (rule62Attempts(chargeback)) {
            problems.add("CHARGE_62");
        }
        if (rule63FeeAmount(chargeback)) {
            problems.add("CHARGE_63");
        }
        if (rule64Score(chargeback)) {
            problems.add("CHARGE_64");
        }
        if (rule65LimitAmount(chargeback)) {
            problems.add("CHARGE_65");
        }
        if (rule66Amount(chargeback)) {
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
        if (rule70Attempts(chargeback)) {
            problems.add("CHARGE_70");
        }
        if (rule71FeeAmount(chargeback)) {
            problems.add("CHARGE_71");
        }
        if (rule72Score(chargeback)) {
            problems.add("CHARGE_72");
        }
        if (rule73LimitAmount(chargeback)) {
            problems.add("CHARGE_73");
        }
        if (rule74Amount(chargeback)) {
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
        if (rule78Attempts(chargeback)) {
            problems.add("CHARGE_78");
        }
        if (rule79FeeAmount(chargeback)) {
            problems.add("CHARGE_79");
        }
        if (rule80Score(chargeback)) {
            problems.add("CHARGE_80");
        }
        if (rule81LimitAmount(chargeback)) {
            problems.add("CHARGE_81");
        }
        if (rule82Amount(chargeback)) {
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
        if (rule86Attempts(chargeback)) {
            problems.add("CHARGE_86");
        }
        if (rule87FeeAmount(chargeback)) {
            problems.add("CHARGE_87");
        }
        if (rule88Score(chargeback)) {
            problems.add("CHARGE_88");
        }
        if (rule89LimitAmount(chargeback)) {
            problems.add("CHARGE_89");
        }
        if (rule90Amount(chargeback)) {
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
        if (rule94Attempts(chargeback)) {
            problems.add("CHARGE_94");
        }
        if (rule95FeeAmount(chargeback)) {
            problems.add("CHARGE_95");
        }
        if (rule96Score(chargeback)) {
            problems.add("CHARGE_96");
        }
        if (rule97LimitAmount(chargeback)) {
            problems.add("CHARGE_97");
        }
        return problems;
    }

    /** CHARGE_01: limitAmount < 500. */
    boolean rule1LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_02: amount < 25000. */
    boolean rule2Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_03: priority >= 19. */
    boolean rule3Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 19;
    }

    /** CHARGE_04: term > 14. */
    boolean rule4Term(Chargeback chargeback) {
        return chargeback.getTerm() > 14;
    }

    /** CHARGE_05: ratePercent > 14.91. */
    boolean rule5RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("14.91")) > 0;
    }

    /** CHARGE_06: attempts > 17. */
    boolean rule6Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 17;
    }

    /** CHARGE_07: feeAmount >= 25000. */
    boolean rule7FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_08: score > 36. */
    boolean rule8Score(Chargeback chargeback) {
        return chargeback.getScore() > 36;
    }

    /** CHARGE_09: limitAmount >= 250. */
    boolean rule9LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_10: amount < 10000. */
    boolean rule10Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_11: priority >= 16. */
    boolean rule11Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 16;
    }

    /** CHARGE_12: term >= 30. */
    boolean rule12Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 30;
    }

    /** CHARGE_13: ratePercent >= 20.74. */
    boolean rule13RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("20.74")) >= 0;
    }

    /** CHARGE_14: attempts >= 32. */
    boolean rule14Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 32;
    }

    /** CHARGE_15: feeAmount < 250. */
    boolean rule15FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_16: score < 5. */
    boolean rule16Score(Chargeback chargeback) {
        return chargeback.getScore() < 5;
    }

    /** CHARGE_17: limitAmount >= 250. */
    boolean rule17LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_18: amount >= 5000. */
    boolean rule18Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_19: priority > 22. */
    boolean rule19Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 22;
    }

    /** CHARGE_20: term < 38. */
    boolean rule20Term(Chargeback chargeback) {
        return chargeback.getTerm() < 38;
    }

    /** CHARGE_21: ratePercent < 21.85. */
    boolean rule21RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("21.85")) < 0;
    }

    /** CHARGE_22: attempts < 23. */
    boolean rule22Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 23;
    }

    /** CHARGE_23: feeAmount > 5000. */
    boolean rule23FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_24: score < 17. */
    boolean rule24Score(Chargeback chargeback) {
        return chargeback.getScore() < 17;
    }

    /** CHARGE_25: limitAmount < 500. */
    boolean rule25LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_26: amount > 1000. */
    boolean rule26Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_27: priority >= 35. */
    boolean rule27Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 35;
    }

    /** CHARGE_28: term > 13. */
    boolean rule28Term(Chargeback chargeback) {
        return chargeback.getTerm() > 13;
    }

    /** CHARGE_29: ratePercent < 14.66. */
    boolean rule29RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("14.66")) < 0;
    }

    /** CHARGE_30: attempts >= 5. */
    boolean rule30Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 5;
    }

    /** CHARGE_31: feeAmount >= 10000. */
    boolean rule31FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_32: score > 2. */
    boolean rule32Score(Chargeback chargeback) {
        return chargeback.getScore() > 2;
    }

    /** CHARGE_33: limitAmount > 250. */
    boolean rule33LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_34: amount >= 250. */
    boolean rule34Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_35: priority < 11. */
    boolean rule35Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 11;
    }

    /** CHARGE_36: term >= 27. */
    boolean rule36Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 27;
    }

    /** CHARGE_37: ratePercent < 27.35. */
    boolean rule37RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("27.35")) < 0;
    }

    /** CHARGE_38: attempts > 5. */
    boolean rule38Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 5;
    }

    /** CHARGE_39: feeAmount < 25000. */
    boolean rule39FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_40: score < 5. */
    boolean rule40Score(Chargeback chargeback) {
        return chargeback.getScore() < 5;
    }

    /** CHARGE_41: limitAmount > 10000. */
    boolean rule41LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_42: amount > 5000. */
    boolean rule42Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_43: priority >= 16. */
    boolean rule43Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 16;
    }

    /** CHARGE_44: term > 40. */
    boolean rule44Term(Chargeback chargeback) {
        return chargeback.getTerm() > 40;
    }

    /** CHARGE_45: ratePercent > 26.59. */
    boolean rule45RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("26.59")) > 0;
    }

    /** CHARGE_46: attempts < 31. */
    boolean rule46Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 31;
    }

    /** CHARGE_47: feeAmount >= 1000. */
    boolean rule47FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_48: score > 29. */
    boolean rule48Score(Chargeback chargeback) {
        return chargeback.getScore() > 29;
    }

    /** CHARGE_49: limitAmount >= 10000. */
    boolean rule49LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_50: amount > 2500. */
    boolean rule50Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_51: priority > 36. */
    boolean rule51Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 36;
    }

    /** CHARGE_52: term >= 22. */
    boolean rule52Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 22;
    }

    /** CHARGE_53: ratePercent >= 19.27. */
    boolean rule53RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("19.27")) >= 0;
    }

    /** CHARGE_54: attempts > 35. */
    boolean rule54Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 35;
    }

    /** CHARGE_55: feeAmount > 5000. */
    boolean rule55FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_56: score >= 2. */
    boolean rule56Score(Chargeback chargeback) {
        return chargeback.getScore() >= 2;
    }

    /** CHARGE_57: limitAmount >= 25000. */
    boolean rule57LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_58: amount > 25000. */
    boolean rule58Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_59: priority < 40. */
    boolean rule59Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 40;
    }

    /** CHARGE_60: term < 23. */
    boolean rule60Term(Chargeback chargeback) {
        return chargeback.getTerm() < 23;
    }

    /** CHARGE_61: ratePercent >= 8.09. */
    boolean rule61RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("8.09")) >= 0;
    }

    /** CHARGE_62: attempts < 34. */
    boolean rule62Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 34;
    }

    /** CHARGE_63: feeAmount > 2500. */
    boolean rule63FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_64: score >= 31. */
    boolean rule64Score(Chargeback chargeback) {
        return chargeback.getScore() >= 31;
    }

    /** CHARGE_65: limitAmount < 25000. */
    boolean rule65LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_66: amount < 1000. */
    boolean rule66Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_67: priority >= 16. */
    boolean rule67Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 16;
    }

    /** CHARGE_68: term > 2. */
    boolean rule68Term(Chargeback chargeback) {
        return chargeback.getTerm() > 2;
    }

    /** CHARGE_69: ratePercent > 21.05. */
    boolean rule69RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("21.05")) > 0;
    }

    /** CHARGE_70: attempts < 16. */
    boolean rule70Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 16;
    }

    /** CHARGE_71: feeAmount >= 250. */
    boolean rule71FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_72: score < 28. */
    boolean rule72Score(Chargeback chargeback) {
        return chargeback.getScore() < 28;
    }

    /** CHARGE_73: limitAmount >= 10000. */
    boolean rule73LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_74: amount >= 10000. */
    boolean rule74Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_75: priority < 14. */
    boolean rule75Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 14;
    }

    /** CHARGE_76: term >= 27. */
    boolean rule76Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 27;
    }

    /** CHARGE_77: ratePercent >= 19.19. */
    boolean rule77RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("19.19")) >= 0;
    }

    /** CHARGE_78: attempts >= 19. */
    boolean rule78Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 19;
    }

    /** CHARGE_79: feeAmount < 500. */
    boolean rule79FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_80: score < 8. */
    boolean rule80Score(Chargeback chargeback) {
        return chargeback.getScore() < 8;
    }

    /** CHARGE_81: limitAmount < 250. */
    boolean rule81LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_82: amount >= 500. */
    boolean rule82Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_83: priority > 2. */
    boolean rule83Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 2;
    }

    /** CHARGE_84: term > 16. */
    boolean rule84Term(Chargeback chargeback) {
        return chargeback.getTerm() > 16;
    }

    /** CHARGE_85: ratePercent < 3.71. */
    boolean rule85RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("3.71")) < 0;
    }

    /** CHARGE_86: attempts >= 10. */
    boolean rule86Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 10;
    }

    /** CHARGE_87: feeAmount >= 2500. */
    boolean rule87FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_88: score > 34. */
    boolean rule88Score(Chargeback chargeback) {
        return chargeback.getScore() > 34;
    }

    /** CHARGE_89: limitAmount > 5000. */
    boolean rule89LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_90: amount >= 25000. */
    boolean rule90Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_91: priority > 26. */
    boolean rule91Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 26;
    }

    /** CHARGE_92: term > 40. */
    boolean rule92Term(Chargeback chargeback) {
        return chargeback.getTerm() > 40;
    }

    /** CHARGE_93: ratePercent < 3.3. */
    boolean rule93RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("3.3")) < 0;
    }

    /** CHARGE_94: attempts > 27. */
    boolean rule94Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 27;
    }

    /** CHARGE_95: feeAmount < 250. */
    boolean rule95FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_96: score > 26. */
    boolean rule96Score(Chargeback chargeback) {
        return chargeback.getScore() > 26;
    }

    /** CHARGE_97: limitAmount < 25000. */
    boolean rule97LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}
