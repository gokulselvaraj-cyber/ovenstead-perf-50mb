package com.ovenstead.cards.admin2.service;

import com.ovenstead.cards.admin2.domain.Chargeback;
import com.ovenstead.cards.admin2.repository.ChargebackRepository;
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
        if (rule1Attempts(chargeback)) {
            problems.add("CHARGE_01");
        }
        if (rule2Priority(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3Term(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4LimitAmount(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5Score(chargeback)) {
            problems.add("CHARGE_05");
        }
        if (rule6FeeAmount(chargeback)) {
            problems.add("CHARGE_06");
        }
        if (rule7RatePercent(chargeback)) {
            problems.add("CHARGE_07");
        }
        if (rule8Amount(chargeback)) {
            problems.add("CHARGE_08");
        }
        if (rule9Attempts(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10Priority(chargeback)) {
            problems.add("CHARGE_10");
        }
        if (rule11Term(chargeback)) {
            problems.add("CHARGE_11");
        }
        if (rule12LimitAmount(chargeback)) {
            problems.add("CHARGE_12");
        }
        if (rule13Score(chargeback)) {
            problems.add("CHARGE_13");
        }
        if (rule14FeeAmount(chargeback)) {
            problems.add("CHARGE_14");
        }
        if (rule15RatePercent(chargeback)) {
            problems.add("CHARGE_15");
        }
        if (rule16Amount(chargeback)) {
            problems.add("CHARGE_16");
        }
        if (rule17Attempts(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18Priority(chargeback)) {
            problems.add("CHARGE_18");
        }
        if (rule19Term(chargeback)) {
            problems.add("CHARGE_19");
        }
        if (rule20LimitAmount(chargeback)) {
            problems.add("CHARGE_20");
        }
        if (rule21Score(chargeback)) {
            problems.add("CHARGE_21");
        }
        if (rule22FeeAmount(chargeback)) {
            problems.add("CHARGE_22");
        }
        if (rule23RatePercent(chargeback)) {
            problems.add("CHARGE_23");
        }
        if (rule24Amount(chargeback)) {
            problems.add("CHARGE_24");
        }
        if (rule25Attempts(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26Priority(chargeback)) {
            problems.add("CHARGE_26");
        }
        if (rule27Term(chargeback)) {
            problems.add("CHARGE_27");
        }
        if (rule28LimitAmount(chargeback)) {
            problems.add("CHARGE_28");
        }
        if (rule29Score(chargeback)) {
            problems.add("CHARGE_29");
        }
        if (rule30FeeAmount(chargeback)) {
            problems.add("CHARGE_30");
        }
        if (rule31RatePercent(chargeback)) {
            problems.add("CHARGE_31");
        }
        if (rule32Amount(chargeback)) {
            problems.add("CHARGE_32");
        }
        if (rule33Attempts(chargeback)) {
            problems.add("CHARGE_33");
        }
        if (rule34Priority(chargeback)) {
            problems.add("CHARGE_34");
        }
        if (rule35Term(chargeback)) {
            problems.add("CHARGE_35");
        }
        if (rule36LimitAmount(chargeback)) {
            problems.add("CHARGE_36");
        }
        if (rule37Score(chargeback)) {
            problems.add("CHARGE_37");
        }
        if (rule38FeeAmount(chargeback)) {
            problems.add("CHARGE_38");
        }
        if (rule39RatePercent(chargeback)) {
            problems.add("CHARGE_39");
        }
        if (rule40Amount(chargeback)) {
            problems.add("CHARGE_40");
        }
        if (rule41Attempts(chargeback)) {
            problems.add("CHARGE_41");
        }
        if (rule42Priority(chargeback)) {
            problems.add("CHARGE_42");
        }
        if (rule43Term(chargeback)) {
            problems.add("CHARGE_43");
        }
        if (rule44LimitAmount(chargeback)) {
            problems.add("CHARGE_44");
        }
        if (rule45Score(chargeback)) {
            problems.add("CHARGE_45");
        }
        if (rule46FeeAmount(chargeback)) {
            problems.add("CHARGE_46");
        }
        if (rule47RatePercent(chargeback)) {
            problems.add("CHARGE_47");
        }
        if (rule48Amount(chargeback)) {
            problems.add("CHARGE_48");
        }
        if (rule49Attempts(chargeback)) {
            problems.add("CHARGE_49");
        }
        if (rule50Priority(chargeback)) {
            problems.add("CHARGE_50");
        }
        if (rule51Term(chargeback)) {
            problems.add("CHARGE_51");
        }
        if (rule52LimitAmount(chargeback)) {
            problems.add("CHARGE_52");
        }
        if (rule53Score(chargeback)) {
            problems.add("CHARGE_53");
        }
        if (rule54FeeAmount(chargeback)) {
            problems.add("CHARGE_54");
        }
        if (rule55RatePercent(chargeback)) {
            problems.add("CHARGE_55");
        }
        if (rule56Amount(chargeback)) {
            problems.add("CHARGE_56");
        }
        if (rule57Attempts(chargeback)) {
            problems.add("CHARGE_57");
        }
        if (rule58Priority(chargeback)) {
            problems.add("CHARGE_58");
        }
        if (rule59Term(chargeback)) {
            problems.add("CHARGE_59");
        }
        if (rule60LimitAmount(chargeback)) {
            problems.add("CHARGE_60");
        }
        if (rule61Score(chargeback)) {
            problems.add("CHARGE_61");
        }
        if (rule62FeeAmount(chargeback)) {
            problems.add("CHARGE_62");
        }
        if (rule63RatePercent(chargeback)) {
            problems.add("CHARGE_63");
        }
        if (rule64Amount(chargeback)) {
            problems.add("CHARGE_64");
        }
        if (rule65Attempts(chargeback)) {
            problems.add("CHARGE_65");
        }
        if (rule66Priority(chargeback)) {
            problems.add("CHARGE_66");
        }
        if (rule67Term(chargeback)) {
            problems.add("CHARGE_67");
        }
        if (rule68LimitAmount(chargeback)) {
            problems.add("CHARGE_68");
        }
        if (rule69Score(chargeback)) {
            problems.add("CHARGE_69");
        }
        if (rule70FeeAmount(chargeback)) {
            problems.add("CHARGE_70");
        }
        if (rule71RatePercent(chargeback)) {
            problems.add("CHARGE_71");
        }
        if (rule72Amount(chargeback)) {
            problems.add("CHARGE_72");
        }
        if (rule73Attempts(chargeback)) {
            problems.add("CHARGE_73");
        }
        if (rule74Priority(chargeback)) {
            problems.add("CHARGE_74");
        }
        if (rule75Term(chargeback)) {
            problems.add("CHARGE_75");
        }
        if (rule76LimitAmount(chargeback)) {
            problems.add("CHARGE_76");
        }
        if (rule77Score(chargeback)) {
            problems.add("CHARGE_77");
        }
        if (rule78FeeAmount(chargeback)) {
            problems.add("CHARGE_78");
        }
        if (rule79RatePercent(chargeback)) {
            problems.add("CHARGE_79");
        }
        if (rule80Amount(chargeback)) {
            problems.add("CHARGE_80");
        }
        if (rule81Attempts(chargeback)) {
            problems.add("CHARGE_81");
        }
        if (rule82Priority(chargeback)) {
            problems.add("CHARGE_82");
        }
        if (rule83Term(chargeback)) {
            problems.add("CHARGE_83");
        }
        if (rule84LimitAmount(chargeback)) {
            problems.add("CHARGE_84");
        }
        if (rule85Score(chargeback)) {
            problems.add("CHARGE_85");
        }
        if (rule86FeeAmount(chargeback)) {
            problems.add("CHARGE_86");
        }
        if (rule87RatePercent(chargeback)) {
            problems.add("CHARGE_87");
        }
        if (rule88Amount(chargeback)) {
            problems.add("CHARGE_88");
        }
        if (rule89Attempts(chargeback)) {
            problems.add("CHARGE_89");
        }
        if (rule90Priority(chargeback)) {
            problems.add("CHARGE_90");
        }
        if (rule91Term(chargeback)) {
            problems.add("CHARGE_91");
        }
        if (rule92LimitAmount(chargeback)) {
            problems.add("CHARGE_92");
        }
        if (rule93Score(chargeback)) {
            problems.add("CHARGE_93");
        }
        if (rule94FeeAmount(chargeback)) {
            problems.add("CHARGE_94");
        }
        if (rule95RatePercent(chargeback)) {
            problems.add("CHARGE_95");
        }
        if (rule96Amount(chargeback)) {
            problems.add("CHARGE_96");
        }
        if (rule97Attempts(chargeback)) {
            problems.add("CHARGE_97");
        }
        if (rule98Priority(chargeback)) {
            problems.add("CHARGE_98");
        }
        return problems;
    }

    /** CHARGE_01: attempts >= 19. */
    boolean rule1Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 19;
    }

    /** CHARGE_02: priority < 33. */
    boolean rule2Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 33;
    }

    /** CHARGE_03: term >= 37. */
    boolean rule3Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 37;
    }

    /** CHARGE_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_05: score > 33. */
    boolean rule5Score(Chargeback chargeback) {
        return chargeback.getScore() > 33;
    }

    /** CHARGE_06: feeAmount >= 5000. */
    boolean rule6FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_07: ratePercent > 28.41. */
    boolean rule7RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("28.41")) > 0;
    }

    /** CHARGE_08: amount >= 1000. */
    boolean rule8Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_09: attempts < 30. */
    boolean rule9Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 30;
    }

    /** CHARGE_10: priority > 24. */
    boolean rule10Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 24;
    }

    /** CHARGE_11: term > 12. */
    boolean rule11Term(Chargeback chargeback) {
        return chargeback.getTerm() > 12;
    }

    /** CHARGE_12: limitAmount < 25000. */
    boolean rule12LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_13: score > 26. */
    boolean rule13Score(Chargeback chargeback) {
        return chargeback.getScore() > 26;
    }

    /** CHARGE_14: feeAmount > 2500. */
    boolean rule14FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_15: ratePercent < 24.47. */
    boolean rule15RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("24.47")) < 0;
    }

    /** CHARGE_16: amount > 250. */
    boolean rule16Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_17: attempts < 3. */
    boolean rule17Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 3;
    }

    /** CHARGE_18: priority >= 22. */
    boolean rule18Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 22;
    }

    /** CHARGE_19: term < 15. */
    boolean rule19Term(Chargeback chargeback) {
        return chargeback.getTerm() < 15;
    }

    /** CHARGE_20: limitAmount >= 250. */
    boolean rule20LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_21: score >= 26. */
    boolean rule21Score(Chargeback chargeback) {
        return chargeback.getScore() >= 26;
    }

    /** CHARGE_22: feeAmount > 10000. */
    boolean rule22FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_23: ratePercent >= 27.99. */
    boolean rule23RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("27.99")) >= 0;
    }

    /** CHARGE_24: amount >= 10000. */
    boolean rule24Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_25: attempts < 39. */
    boolean rule25Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 39;
    }

    /** CHARGE_26: priority < 27. */
    boolean rule26Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 27;
    }

    /** CHARGE_27: term > 22. */
    boolean rule27Term(Chargeback chargeback) {
        return chargeback.getTerm() > 22;
    }

    /** CHARGE_28: limitAmount >= 5000. */
    boolean rule28LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_29: score >= 2. */
    boolean rule29Score(Chargeback chargeback) {
        return chargeback.getScore() >= 2;
    }

    /** CHARGE_30: feeAmount > 25000. */
    boolean rule30FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_31: ratePercent > 20.25. */
    boolean rule31RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("20.25")) > 0;
    }

    /** CHARGE_32: amount >= 25000. */
    boolean rule32Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_33: attempts > 7. */
    boolean rule33Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 7;
    }

    /** CHARGE_34: priority > 16. */
    boolean rule34Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 16;
    }

    /** CHARGE_35: term >= 20. */
    boolean rule35Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 20;
    }

    /** CHARGE_36: limitAmount < 25000. */
    boolean rule36LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_37: score > 35. */
    boolean rule37Score(Chargeback chargeback) {
        return chargeback.getScore() > 35;
    }

    /** CHARGE_38: feeAmount > 2500. */
    boolean rule38FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_39: ratePercent >= 15.85. */
    boolean rule39RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("15.85")) >= 0;
    }

    /** CHARGE_40: amount > 2500. */
    boolean rule40Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_41: attempts >= 37. */
    boolean rule41Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 37;
    }

    /** CHARGE_42: priority >= 9. */
    boolean rule42Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 9;
    }

    /** CHARGE_43: term > 20. */
    boolean rule43Term(Chargeback chargeback) {
        return chargeback.getTerm() > 20;
    }

    /** CHARGE_44: limitAmount >= 2500. */
    boolean rule44LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CHARGE_45: score > 36. */
    boolean rule45Score(Chargeback chargeback) {
        return chargeback.getScore() > 36;
    }

    /** CHARGE_46: feeAmount >= 5000. */
    boolean rule46FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_47: ratePercent < 19.99. */
    boolean rule47RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("19.99")) < 0;
    }

    /** CHARGE_48: amount < 2500. */
    boolean rule48Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_49: attempts > 21. */
    boolean rule49Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 21;
    }

    /** CHARGE_50: priority >= 21. */
    boolean rule50Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 21;
    }

    /** CHARGE_51: term >= 36. */
    boolean rule51Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 36;
    }

    /** CHARGE_52: limitAmount < 250. */
    boolean rule52LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_53: score >= 14. */
    boolean rule53Score(Chargeback chargeback) {
        return chargeback.getScore() >= 14;
    }

    /** CHARGE_54: feeAmount > 5000. */
    boolean rule54FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_55: ratePercent < 15.2. */
    boolean rule55RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("15.2")) < 0;
    }

    /** CHARGE_56: amount >= 10000. */
    boolean rule56Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CHARGE_57: attempts > 4. */
    boolean rule57Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 4;
    }

    /** CHARGE_58: priority < 28. */
    boolean rule58Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 28;
    }

    /** CHARGE_59: term >= 8. */
    boolean rule59Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 8;
    }

    /** CHARGE_60: limitAmount > 5000. */
    boolean rule60LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_61: score > 16. */
    boolean rule61Score(Chargeback chargeback) {
        return chargeback.getScore() > 16;
    }

    /** CHARGE_62: feeAmount < 250. */
    boolean rule62FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_63: ratePercent > 16.84. */
    boolean rule63RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("16.84")) > 0;
    }

    /** CHARGE_64: amount > 25000. */
    boolean rule64Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_65: attempts >= 31. */
    boolean rule65Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 31;
    }

    /** CHARGE_66: priority > 4. */
    boolean rule66Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 4;
    }

    /** CHARGE_67: term > 39. */
    boolean rule67Term(Chargeback chargeback) {
        return chargeback.getTerm() > 39;
    }

    /** CHARGE_68: limitAmount > 250. */
    boolean rule68LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_69: score < 32. */
    boolean rule69Score(Chargeback chargeback) {
        return chargeback.getScore() < 32;
    }

    /** CHARGE_70: feeAmount > 10000. */
    boolean rule70FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CHARGE_71: ratePercent > 12.17. */
    boolean rule71RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("12.17")) > 0;
    }

    /** CHARGE_72: amount < 2500. */
    boolean rule72Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_73: attempts > 10. */
    boolean rule73Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 10;
    }

    /** CHARGE_74: priority >= 21. */
    boolean rule74Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 21;
    }

    /** CHARGE_75: term > 37. */
    boolean rule75Term(Chargeback chargeback) {
        return chargeback.getTerm() > 37;
    }

    /** CHARGE_76: limitAmount > 500. */
    boolean rule76LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_77: score < 27. */
    boolean rule77Score(Chargeback chargeback) {
        return chargeback.getScore() < 27;
    }

    /** CHARGE_78: feeAmount < 10000. */
    boolean rule78FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_79: ratePercent > 28.67. */
    boolean rule79RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("28.67")) > 0;
    }

    /** CHARGE_80: amount < 250. */
    boolean rule80Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_81: attempts < 11. */
    boolean rule81Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 11;
    }

    /** CHARGE_82: priority < 32. */
    boolean rule82Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 32;
    }

    /** CHARGE_83: term < 34. */
    boolean rule83Term(Chargeback chargeback) {
        return chargeback.getTerm() < 34;
    }

    /** CHARGE_84: limitAmount < 500. */
    boolean rule84LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_85: score > 21. */
    boolean rule85Score(Chargeback chargeback) {
        return chargeback.getScore() > 21;
    }

    /** CHARGE_86: feeAmount < 250. */
    boolean rule86FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_87: ratePercent < 8.86. */
    boolean rule87RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("8.86")) < 0;
    }

    /** CHARGE_88: amount > 25000. */
    boolean rule88Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CHARGE_89: attempts > 22. */
    boolean rule89Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 22;
    }

    /** CHARGE_90: priority < 33. */
    boolean rule90Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 33;
    }

    /** CHARGE_91: term < 13. */
    boolean rule91Term(Chargeback chargeback) {
        return chargeback.getTerm() < 13;
    }

    /** CHARGE_92: limitAmount < 250. */
    boolean rule92LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_93: score >= 32. */
    boolean rule93Score(Chargeback chargeback) {
        return chargeback.getScore() >= 32;
    }

    /** CHARGE_94: feeAmount < 5000. */
    boolean rule94FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_95: ratePercent < 7.57. */
    boolean rule95RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("7.57")) < 0;
    }

    /** CHARGE_96: amount > 2500. */
    boolean rule96Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_97: attempts >= 32. */
    boolean rule97Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 32;
    }

    /** CHARGE_98: priority > 3. */
    boolean rule98Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 3;
    }
}
