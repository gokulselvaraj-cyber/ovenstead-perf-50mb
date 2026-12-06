package com.ovenstead.cards.jobs.service;

import com.ovenstead.cards.jobs.domain.Chargeback;
import com.ovenstead.cards.jobs.repository.ChargebackRepository;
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
        if (rule1Term(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2RatePercent(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3Priority(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4FeeAmount(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5Amount(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6LimitAmount(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7Attempts(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8Score(chargeback)) {
            problems.add("CHARGE_08");
        }
        if (rule9Term(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10RatePercent(chargeback)) {
            problems.add("CHARGE_10");
        }
        if (rule11Priority(chargeback)) {
            problems.add("CHARGE_11");
        }
        if (rule12FeeAmount(chargeback)) {
            problems.add("CHARGE_12");
        }
        if (rule13Amount(chargeback)) {
            problems.add("CHARGE_13");
        }
        if (rule14LimitAmount(chargeback)) {
            problems.add("CHARGE_14");
        }
        if (rule15Attempts(chargeback)) {
            problems.add("CHARGE_15");
        }
        if (rule16Score(chargeback)) {
            problems.add("CHARGE_16");
        }
        if (rule17Term(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18RatePercent(chargeback)) {
            problems.add("CHARGE_18");
        }
        if (rule19Priority(chargeback)) {
            problems.add("CHARGE_19");
        }
        if (rule20FeeAmount(chargeback)) {
            problems.add("CHARGE_20");
        }
        if (rule21Amount(chargeback)) {
            problems.add("CHARGE_21");
        }
        if (rule22LimitAmount(chargeback)) {
            problems.add("CHARGE_22");
        }
        if (rule23Attempts(chargeback)) {
            problems.add("CHARGE_23");
        }
        if (rule24Score(chargeback)) {
            problems.add("CHARGE_24");
        }
        if (rule25Term(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26RatePercent(chargeback)) {
            problems.add("CHARGE_26");
        }
        if (rule27Priority(chargeback)) {
            problems.add("CHARGE_27");
        }
        if (rule28FeeAmount(chargeback)) {
            problems.add("CHARGE_28");
        }
        if (rule29Amount(chargeback)) {
            problems.add("CHARGE_29");
        }
        if (rule30LimitAmount(chargeback)) {
            problems.add("CHARGE_30");
        }
        if (rule31Attempts(chargeback)) {
            problems.add("CHARGE_31");
        }
        if (rule32Score(chargeback)) {
            problems.add("CHARGE_32");
        }
        if (rule33Term(chargeback)) {
            problems.add("CHARGE_33");
        }
        if (rule34RatePercent(chargeback)) {
            problems.add("CHARGE_34");
        }
        if (rule35Priority(chargeback)) {
            problems.add("CHARGE_35");
        }
        if (rule36FeeAmount(chargeback)) {
            problems.add("CHARGE_36");
        }
        if (rule37Amount(chargeback)) {
            problems.add("CHARGE_37");
        }
        if (rule38LimitAmount(chargeback)) {
            problems.add("CHARGE_38");
        }
        if (rule39Attempts(chargeback)) {
            problems.add("CHARGE_39");
        }
        if (rule40Score(chargeback)) {
            problems.add("CHARGE_40");
        }
        if (rule41Term(chargeback)) {
            problems.add("CHARGE_41");
        }
        if (rule42RatePercent(chargeback)) {
            problems.add("CHARGE_42");
        }
        if (rule43Priority(chargeback)) {
            problems.add("CHARGE_43");
        }
        if (rule44FeeAmount(chargeback)) {
            problems.add("CHARGE_44");
        }
        if (rule45Amount(chargeback)) {
            problems.add("CHARGE_45");
        }
        if (rule46LimitAmount(chargeback)) {
            problems.add("CHARGE_46");
        }
        if (rule47Attempts(chargeback)) {
            problems.add("CHARGE_47");
        }
        if (rule48Score(chargeback)) {
            problems.add("CHARGE_48");
        }
        if (rule49Term(chargeback)) {
            problems.add("CHARGE_49");
        }
        if (rule50RatePercent(chargeback)) {
            problems.add("CHARGE_50");
        }
        if (rule51Priority(chargeback)) {
            problems.add("CHARGE_51");
        }
        if (rule52FeeAmount(chargeback)) {
            problems.add("CHARGE_52");
        }
        if (rule53Amount(chargeback)) {
            problems.add("CHARGE_53");
        }
        if (rule54LimitAmount(chargeback)) {
            problems.add("CHARGE_54");
        }
        if (rule55Attempts(chargeback)) {
            problems.add("CHARGE_55");
        }
        if (rule56Score(chargeback)) {
            problems.add("CHARGE_56");
        }
        if (rule57Term(chargeback)) {
            problems.add("CHARGE_57");
        }
        if (rule58RatePercent(chargeback)) {
            problems.add("CHARGE_58");
        }
        if (rule59Priority(chargeback)) {
            problems.add("CHARGE_59");
        }
        if (rule60FeeAmount(chargeback)) {
            problems.add("CHARGE_60");
        }
        if (rule61Amount(chargeback)) {
            problems.add("CHARGE_61");
        }
        if (rule62LimitAmount(chargeback)) {
            problems.add("CHARGE_62");
        }
        if (rule63Attempts(chargeback)) {
            problems.add("CHARGE_63");
        }
        if (rule64Score(chargeback)) {
            problems.add("CHARGE_64");
        }
        if (rule65Term(chargeback)) {
            problems.add("CHARGE_65");
        }
        if (rule66RatePercent(chargeback)) {
            problems.add("CHARGE_66");
        }
        if (rule67Priority(chargeback)) {
            problems.add("CHARGE_67");
        }
        if (rule68FeeAmount(chargeback)) {
            problems.add("CHARGE_68");
        }
        if (rule69Amount(chargeback)) {
            problems.add("CHARGE_69");
        }
        if (rule70LimitAmount(chargeback)) {
            problems.add("CHARGE_70");
        }
        if (rule71Attempts(chargeback)) {
            problems.add("CHARGE_71");
        }
        if (rule72Score(chargeback)) {
            problems.add("CHARGE_72");
        }
        if (rule73Term(chargeback)) {
            problems.add("CHARGE_73");
        }
        if (rule74RatePercent(chargeback)) {
            problems.add("CHARGE_74");
        }
        if (rule75Priority(chargeback)) {
            problems.add("CHARGE_75");
        }
        if (rule76FeeAmount(chargeback)) {
            problems.add("CHARGE_76");
        }
        if (rule77Amount(chargeback)) {
            problems.add("CHARGE_77");
        }
        if (rule78LimitAmount(chargeback)) {
            problems.add("CHARGE_78");
        }
        if (rule79Attempts(chargeback)) {
            problems.add("CHARGE_79");
        }
        if (rule80Score(chargeback)) {
            problems.add("CHARGE_80");
        }
        if (rule81Term(chargeback)) {
            problems.add("CHARGE_81");
        }
        if (rule82RatePercent(chargeback)) {
            problems.add("CHARGE_82");
        }
        if (rule83Priority(chargeback)) {
            problems.add("CHARGE_83");
        }
        if (rule84FeeAmount(chargeback)) {
            problems.add("CHARGE_84");
        }
        if (rule85Amount(chargeback)) {
            problems.add("CHARGE_85");
        }
        if (rule86LimitAmount(chargeback)) {
            problems.add("CHARGE_86");
        }
        if (rule87Attempts(chargeback)) {
            problems.add("CHARGE_87");
        }
        if (rule88Score(chargeback)) {
            problems.add("CHARGE_88");
        }
        if (rule89Term(chargeback)) {
            problems.add("CHARGE_89");
        }
        if (rule90RatePercent(chargeback)) {
            problems.add("CHARGE_90");
        }
        if (rule91Priority(chargeback)) {
            problems.add("CHARGE_91");
        }
        if (rule92FeeAmount(chargeback)) {
            problems.add("CHARGE_92");
        }
        if (rule93Amount(chargeback)) {
            problems.add("CHARGE_93");
        }
        if (rule94LimitAmount(chargeback)) {
            problems.add("CHARGE_94");
        }
        if (rule95Attempts(chargeback)) {
            problems.add("CHARGE_95");
        }
        if (rule96Score(chargeback)) {
            problems.add("CHARGE_96");
        }
        if (rule97Term(chargeback)) {
            problems.add("CHARGE_97");
        }
        return problems;
    }

    /** CHARGE_01: term < 24. */
    boolean rule1Term(Chargeback chargeback) {
        return chargeback.getTerm() < 24;
    }

    /** CHARGE_02: ratePercent > 3.23. */
    boolean rule2RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("3.23")) > 0;
    }

    /** CHARGE_03: priority < 11. */
    boolean rule3Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 11;
    }

    /** CHARGE_04: feeAmount > 250. */
    boolean rule4FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_05: amount > 250. */
    boolean rule5Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_06: limitAmount < 25000. */
    boolean rule6LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_07: attempts > 6. */
    boolean rule7Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 6;
    }

    /** CHARGE_08: score < 13. */
    boolean rule8Score(Chargeback chargeback) {
        return chargeback.getScore() < 13;
    }

    /** CHARGE_09: term > 17. */
    boolean rule9Term(Chargeback chargeback) {
        return chargeback.getTerm() > 17;
    }

    /** CHARGE_10: ratePercent < 29.38. */
    boolean rule10RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("29.38")) < 0;
    }

    /** CHARGE_11: priority < 5. */
    boolean rule11Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 5;
    }

    /** CHARGE_12: feeAmount < 5000. */
    boolean rule12FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_13: amount >= 2500. */
    boolean rule13Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_14: limitAmount > 10000. */
    boolean rule14LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_15: attempts >= 3. */
    boolean rule15Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 3;
    }

    /** CHARGE_16: score < 23. */
    boolean rule16Score(Chargeback chargeback) {
        return chargeback.getScore() < 23;
    }

    /** CHARGE_17: term < 2. */
    boolean rule17Term(Chargeback chargeback) {
        return chargeback.getTerm() < 2;
    }

    /** CHARGE_18: ratePercent > 1.45. */
    boolean rule18RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("1.45")) > 0;
    }

    /** CHARGE_19: priority > 39. */
    boolean rule19Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 39;
    }

    /** CHARGE_20: feeAmount < 2500. */
    boolean rule20FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_21: amount > 10000. */
    boolean rule21Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_22: limitAmount < 250. */
    boolean rule22LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_23: attempts > 30. */
    boolean rule23Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 30;
    }

    /** CHARGE_24: score < 22. */
    boolean rule24Score(Chargeback chargeback) {
        return chargeback.getScore() < 22;
    }

    /** CHARGE_25: term >= 28. */
    boolean rule25Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 28;
    }

    /** CHARGE_26: ratePercent < 28.81. */
    boolean rule26RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("28.81")) < 0;
    }

    /** CHARGE_27: priority < 21. */
    boolean rule27Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 21;
    }

    /** CHARGE_28: feeAmount > 250. */
    boolean rule28FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_29: amount >= 2500. */
    boolean rule29Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_30: limitAmount > 1000. */
    boolean rule30LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_31: attempts >= 15. */
    boolean rule31Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 15;
    }

    /** CHARGE_32: score > 38. */
    boolean rule32Score(Chargeback chargeback) {
        return chargeback.getScore() > 38;
    }

    /** CHARGE_33: term >= 23. */
    boolean rule33Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 23;
    }

    /** CHARGE_34: ratePercent > 10.6. */
    boolean rule34RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("10.6")) > 0;
    }

    /** CHARGE_35: priority >= 5. */
    boolean rule35Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 5;
    }

    /** CHARGE_36: feeAmount < 250. */
    boolean rule36FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_37: amount < 500. */
    boolean rule37Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_38: limitAmount < 25000. */
    boolean rule38LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_39: attempts >= 21. */
    boolean rule39Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 21;
    }

    /** CHARGE_40: score < 40. */
    boolean rule40Score(Chargeback chargeback) {
        return chargeback.getScore() < 40;
    }

    /** CHARGE_41: term > 22. */
    boolean rule41Term(Chargeback chargeback) {
        return chargeback.getTerm() > 22;
    }

    /** CHARGE_42: ratePercent >= 26.45. */
    boolean rule42RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("26.45")) >= 0;
    }

    /** CHARGE_43: priority > 20. */
    boolean rule43Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 20;
    }

    /** CHARGE_44: feeAmount < 1000. */
    boolean rule44FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_45: amount >= 10000. */
    boolean rule45Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_46: limitAmount >= 10000. */
    boolean rule46LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_47: attempts > 10. */
    boolean rule47Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 10;
    }

    /** CHARGE_48: score > 24. */
    boolean rule48Score(Chargeback chargeback) {
        return chargeback.getScore() > 24;
    }

    /** CHARGE_49: term > 4. */
    boolean rule49Term(Chargeback chargeback) {
        return chargeback.getTerm() > 4;
    }

    /** CHARGE_50: ratePercent < 2.06. */
    boolean rule50RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("2.06")) < 0;
    }

    /** CHARGE_51: priority > 4. */
    boolean rule51Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 4;
    }

    /** CHARGE_52: feeAmount > 10000. */
    boolean rule52FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_53: amount < 2500. */
    boolean rule53Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_54: limitAmount >= 1000. */
    boolean rule54LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_55: attempts > 5. */
    boolean rule55Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 5;
    }

    /** CHARGE_56: score < 7. */
    boolean rule56Score(Chargeback chargeback) {
        return chargeback.getScore() < 7;
    }

    /** CHARGE_57: term >= 36. */
    boolean rule57Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 36;
    }

    /** CHARGE_58: ratePercent >= 2.27. */
    boolean rule58RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("2.27")) >= 0;
    }

    /** CHARGE_59: priority >= 24. */
    boolean rule59Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 24;
    }

    /** CHARGE_60: feeAmount > 5000. */
    boolean rule60FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_61: amount >= 500. */
    boolean rule61Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_62: limitAmount > 5000. */
    boolean rule62LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_63: attempts >= 31. */
    boolean rule63Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 31;
    }

    /** CHARGE_64: score >= 16. */
    boolean rule64Score(Chargeback chargeback) {
        return chargeback.getScore() >= 16;
    }

    /** CHARGE_65: term >= 8. */
    boolean rule65Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 8;
    }

    /** CHARGE_66: ratePercent >= 22.44. */
    boolean rule66RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("22.44")) >= 0;
    }

    /** CHARGE_67: priority > 6. */
    boolean rule67Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 6;
    }

    /** CHARGE_68: feeAmount >= 5000. */
    boolean rule68FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_69: amount < 250. */
    boolean rule69Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_70: limitAmount < 500. */
    boolean rule70LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_71: attempts >= 36. */
    boolean rule71Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 36;
    }

    /** CHARGE_72: score >= 21. */
    boolean rule72Score(Chargeback chargeback) {
        return chargeback.getScore() >= 21;
    }

    /** CHARGE_73: term < 32. */
    boolean rule73Term(Chargeback chargeback) {
        return chargeback.getTerm() < 32;
    }

    /** CHARGE_74: ratePercent < 23.45. */
    boolean rule74RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("23.45")) < 0;
    }

    /** CHARGE_75: priority < 17. */
    boolean rule75Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 17;
    }

    /** CHARGE_76: feeAmount > 250. */
    boolean rule76FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_77: amount >= 1000. */
    boolean rule77Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_78: limitAmount > 25000. */
    boolean rule78LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_79: attempts < 37. */
    boolean rule79Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 37;
    }

    /** CHARGE_80: score >= 31. */
    boolean rule80Score(Chargeback chargeback) {
        return chargeback.getScore() >= 31;
    }

    /** CHARGE_81: term >= 36. */
    boolean rule81Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 36;
    }

    /** CHARGE_82: ratePercent > 19.79. */
    boolean rule82RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("19.79")) > 0;
    }

    /** CHARGE_83: priority > 38. */
    boolean rule83Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 38;
    }

    /** CHARGE_84: feeAmount > 1000. */
    boolean rule84FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_85: amount >= 250. */
    boolean rule85Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_86: limitAmount < 2500. */
    boolean rule86LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_87: attempts >= 7. */
    boolean rule87Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 7;
    }

    /** CHARGE_88: score > 18. */
    boolean rule88Score(Chargeback chargeback) {
        return chargeback.getScore() > 18;
    }

    /** CHARGE_89: term > 2. */
    boolean rule89Term(Chargeback chargeback) {
        return chargeback.getTerm() > 2;
    }

    /** CHARGE_90: ratePercent > 6.06. */
    boolean rule90RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("6.06")) > 0;
    }

    /** CHARGE_91: priority >= 38. */
    boolean rule91Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 38;
    }

    /** CHARGE_92: feeAmount < 250. */
    boolean rule92FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_93: amount > 10000. */
    boolean rule93Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_94: limitAmount >= 25000. */
    boolean rule94LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_95: attempts > 26. */
    boolean rule95Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 26;
    }

    /** CHARGE_96: score >= 36. */
    boolean rule96Score(Chargeback chargeback) {
        return chargeback.getScore() >= 36;
    }

    /** CHARGE_97: term < 9. */
    boolean rule97Term(Chargeback chargeback) {
        return chargeback.getTerm() < 9;
    }
}
