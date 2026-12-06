package com.ovenstead.cards.ops.service;

import com.ovenstead.cards.ops.domain.Chargeback;
import com.ovenstead.cards.ops.repository.ChargebackRepository;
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
        if (rule2Term(chargeback)) {
            problems.add("CHARGE_02");
        }
        if (rule3Score(chargeback)) {
            problems.add("CHARGE_03");
        }
        if (rule4Priority(chargeback)) {
            problems.add("CHARGE_04");
        }
        if (rule5Attempts(chargeback)) {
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
        if (rule9LimitAmount(chargeback)) {
            problems.add("CHARGE_09");
        }
        if (rule10Term(chargeback)) {
            problems.add("CHARGE_10");
        }
        if (rule11Score(chargeback)) {
            problems.add("CHARGE_11");
        }
        if (rule12Priority(chargeback)) {
            problems.add("CHARGE_12");
        }
        if (rule13Attempts(chargeback)) {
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
        if (rule17LimitAmount(chargeback)) {
            problems.add("CHARGE_17");
        }
        if (rule18Term(chargeback)) {
            problems.add("CHARGE_18");
        }
        if (rule19Score(chargeback)) {
            problems.add("CHARGE_19");
        }
        if (rule20Priority(chargeback)) {
            problems.add("CHARGE_20");
        }
        if (rule21Attempts(chargeback)) {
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
        if (rule25LimitAmount(chargeback)) {
            problems.add("CHARGE_25");
        }
        if (rule26Term(chargeback)) {
            problems.add("CHARGE_26");
        }
        if (rule27Score(chargeback)) {
            problems.add("CHARGE_27");
        }
        if (rule28Priority(chargeback)) {
            problems.add("CHARGE_28");
        }
        if (rule29Attempts(chargeback)) {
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
        if (rule33LimitAmount(chargeback)) {
            problems.add("CHARGE_33");
        }
        if (rule34Term(chargeback)) {
            problems.add("CHARGE_34");
        }
        if (rule35Score(chargeback)) {
            problems.add("CHARGE_35");
        }
        if (rule36Priority(chargeback)) {
            problems.add("CHARGE_36");
        }
        if (rule37Attempts(chargeback)) {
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
        if (rule41LimitAmount(chargeback)) {
            problems.add("CHARGE_41");
        }
        if (rule42Term(chargeback)) {
            problems.add("CHARGE_42");
        }
        if (rule43Score(chargeback)) {
            problems.add("CHARGE_43");
        }
        if (rule44Priority(chargeback)) {
            problems.add("CHARGE_44");
        }
        if (rule45Attempts(chargeback)) {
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
        if (rule49LimitAmount(chargeback)) {
            problems.add("CHARGE_49");
        }
        if (rule50Term(chargeback)) {
            problems.add("CHARGE_50");
        }
        if (rule51Score(chargeback)) {
            problems.add("CHARGE_51");
        }
        if (rule52Priority(chargeback)) {
            problems.add("CHARGE_52");
        }
        if (rule53Attempts(chargeback)) {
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
        if (rule57LimitAmount(chargeback)) {
            problems.add("CHARGE_57");
        }
        if (rule58Term(chargeback)) {
            problems.add("CHARGE_58");
        }
        if (rule59Score(chargeback)) {
            problems.add("CHARGE_59");
        }
        if (rule60Priority(chargeback)) {
            problems.add("CHARGE_60");
        }
        if (rule61Attempts(chargeback)) {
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
        if (rule65LimitAmount(chargeback)) {
            problems.add("CHARGE_65");
        }
        if (rule66Term(chargeback)) {
            problems.add("CHARGE_66");
        }
        if (rule67Score(chargeback)) {
            problems.add("CHARGE_67");
        }
        if (rule68Priority(chargeback)) {
            problems.add("CHARGE_68");
        }
        if (rule69Attempts(chargeback)) {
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
        if (rule73LimitAmount(chargeback)) {
            problems.add("CHARGE_73");
        }
        if (rule74Term(chargeback)) {
            problems.add("CHARGE_74");
        }
        if (rule75Score(chargeback)) {
            problems.add("CHARGE_75");
        }
        if (rule76Priority(chargeback)) {
            problems.add("CHARGE_76");
        }
        if (rule77Attempts(chargeback)) {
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
        if (rule81LimitAmount(chargeback)) {
            problems.add("CHARGE_81");
        }
        if (rule82Term(chargeback)) {
            problems.add("CHARGE_82");
        }
        if (rule83Score(chargeback)) {
            problems.add("CHARGE_83");
        }
        if (rule84Priority(chargeback)) {
            problems.add("CHARGE_84");
        }
        if (rule85Attempts(chargeback)) {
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
        if (rule89LimitAmount(chargeback)) {
            problems.add("CHARGE_89");
        }
        if (rule90Term(chargeback)) {
            problems.add("CHARGE_90");
        }
        if (rule91Score(chargeback)) {
            problems.add("CHARGE_91");
        }
        if (rule92Priority(chargeback)) {
            problems.add("CHARGE_92");
        }
        if (rule93Attempts(chargeback)) {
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
        if (rule97LimitAmount(chargeback)) {
            problems.add("CHARGE_97");
        }
        return problems;
    }

    /** CHARGE_01: limitAmount < 1000. */
    boolean rule1LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_02: term >= 27. */
    boolean rule2Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 27;
    }

    /** CHARGE_03: score >= 2. */
    boolean rule3Score(Chargeback chargeback) {
        return chargeback.getScore() >= 2;
    }

    /** CHARGE_04: priority > 3. */
    boolean rule4Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 3;
    }

    /** CHARGE_05: attempts > 18. */
    boolean rule5Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 18;
    }

    /** CHARGE_06: feeAmount >= 500. */
    boolean rule6FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_07: ratePercent > 14.52. */
    boolean rule7RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("14.52")) > 0;
    }

    /** CHARGE_08: amount > 2500. */
    boolean rule8Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CHARGE_09: limitAmount > 500. */
    boolean rule9LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_10: term >= 25. */
    boolean rule10Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 25;
    }

    /** CHARGE_11: score >= 6. */
    boolean rule11Score(Chargeback chargeback) {
        return chargeback.getScore() >= 6;
    }

    /** CHARGE_12: priority < 14. */
    boolean rule12Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 14;
    }

    /** CHARGE_13: attempts > 32. */
    boolean rule13Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 32;
    }

    /** CHARGE_14: feeAmount > 250. */
    boolean rule14FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_15: ratePercent < 7.06. */
    boolean rule15RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("7.06")) < 0;
    }

    /** CHARGE_16: amount >= 25000. */
    boolean rule16Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CHARGE_17: limitAmount < 1000. */
    boolean rule17LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_18: term < 38. */
    boolean rule18Term(Chargeback chargeback) {
        return chargeback.getTerm() < 38;
    }

    /** CHARGE_19: score > 6. */
    boolean rule19Score(Chargeback chargeback) {
        return chargeback.getScore() > 6;
    }

    /** CHARGE_20: priority < 34. */
    boolean rule20Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 34;
    }

    /** CHARGE_21: attempts < 32. */
    boolean rule21Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 32;
    }

    /** CHARGE_22: feeAmount > 250. */
    boolean rule22FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_23: ratePercent < 27.52. */
    boolean rule23RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("27.52")) < 0;
    }

    /** CHARGE_24: amount >= 1000. */
    boolean rule24Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CHARGE_25: limitAmount > 250. */
    boolean rule25LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_26: term < 36. */
    boolean rule26Term(Chargeback chargeback) {
        return chargeback.getTerm() < 36;
    }

    /** CHARGE_27: score < 35. */
    boolean rule27Score(Chargeback chargeback) {
        return chargeback.getScore() < 35;
    }

    /** CHARGE_28: priority > 22. */
    boolean rule28Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 22;
    }

    /** CHARGE_29: attempts < 30. */
    boolean rule29Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 30;
    }

    /** CHARGE_30: feeAmount > 1000. */
    boolean rule30FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_31: ratePercent < 5.4. */
    boolean rule31RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("5.4")) < 0;
    }

    /** CHARGE_32: amount >= 250. */
    boolean rule32Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CHARGE_33: limitAmount < 250. */
    boolean rule33LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CHARGE_34: term >= 40. */
    boolean rule34Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 40;
    }

    /** CHARGE_35: score >= 23. */
    boolean rule35Score(Chargeback chargeback) {
        return chargeback.getScore() >= 23;
    }

    /** CHARGE_36: priority < 21. */
    boolean rule36Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 21;
    }

    /** CHARGE_37: attempts < 3. */
    boolean rule37Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 3;
    }

    /** CHARGE_38: feeAmount >= 5000. */
    boolean rule38FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CHARGE_39: ratePercent > 28.64. */
    boolean rule39RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("28.64")) > 0;
    }

    /** CHARGE_40: amount < 25000. */
    boolean rule40Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_41: limitAmount < 25000. */
    boolean rule41LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CHARGE_42: term > 16. */
    boolean rule42Term(Chargeback chargeback) {
        return chargeback.getTerm() > 16;
    }

    /** CHARGE_43: score < 2. */
    boolean rule43Score(Chargeback chargeback) {
        return chargeback.getScore() < 2;
    }

    /** CHARGE_44: priority >= 33. */
    boolean rule44Priority(Chargeback chargeback) {
        return chargeback.getPriority() >= 33;
    }

    /** CHARGE_45: attempts > 9. */
    boolean rule45Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 9;
    }

    /** CHARGE_46: feeAmount < 500. */
    boolean rule46FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_47: ratePercent >= 2.79. */
    boolean rule47RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("2.79")) >= 0;
    }

    /** CHARGE_48: amount < 5000. */
    boolean rule48Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_49: limitAmount > 1000. */
    boolean rule49LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_50: term < 38. */
    boolean rule50Term(Chargeback chargeback) {
        return chargeback.getTerm() < 38;
    }

    /** CHARGE_51: score > 11. */
    boolean rule51Score(Chargeback chargeback) {
        return chargeback.getScore() > 11;
    }

    /** CHARGE_52: priority < 40. */
    boolean rule52Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 40;
    }

    /** CHARGE_53: attempts < 13. */
    boolean rule53Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 13;
    }

    /** CHARGE_54: feeAmount >= 500. */
    boolean rule54FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_55: ratePercent >= 7.91. */
    boolean rule55RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("7.91")) >= 0;
    }

    /** CHARGE_56: amount > 5000. */
    boolean rule56Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_57: limitAmount > 5000. */
    boolean rule57LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CHARGE_58: term > 15. */
    boolean rule58Term(Chargeback chargeback) {
        return chargeback.getTerm() > 15;
    }

    /** CHARGE_59: score < 5. */
    boolean rule59Score(Chargeback chargeback) {
        return chargeback.getScore() < 5;
    }

    /** CHARGE_60: priority > 4. */
    boolean rule60Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 4;
    }

    /** CHARGE_61: attempts >= 28. */
    boolean rule61Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 28;
    }

    /** CHARGE_62: feeAmount < 2500. */
    boolean rule62FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_63: ratePercent > 22.54. */
    boolean rule63RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("22.54")) > 0;
    }

    /** CHARGE_64: amount < 10000. */
    boolean rule64Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CHARGE_65: limitAmount < 1000. */
    boolean rule65LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CHARGE_66: term >= 40. */
    boolean rule66Term(Chargeback chargeback) {
        return chargeback.getTerm() >= 40;
    }

    /** CHARGE_67: score < 16. */
    boolean rule67Score(Chargeback chargeback) {
        return chargeback.getScore() < 16;
    }

    /** CHARGE_68: priority < 22. */
    boolean rule68Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 22;
    }

    /** CHARGE_69: attempts >= 38. */
    boolean rule69Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() >= 38;
    }

    /** CHARGE_70: feeAmount > 1000. */
    boolean rule70FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CHARGE_71: ratePercent < 15.93. */
    boolean rule71RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("15.93")) < 0;
    }

    /** CHARGE_72: amount < 2500. */
    boolean rule72Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CHARGE_73: limitAmount >= 500. */
    boolean rule73LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_74: term < 7. */
    boolean rule74Term(Chargeback chargeback) {
        return chargeback.getTerm() < 7;
    }

    /** CHARGE_75: score < 7. */
    boolean rule75Score(Chargeback chargeback) {
        return chargeback.getScore() < 7;
    }

    /** CHARGE_76: priority < 4. */
    boolean rule76Priority(Chargeback chargeback) {
        return chargeback.getPriority() < 4;
    }

    /** CHARGE_77: attempts > 34. */
    boolean rule77Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 34;
    }

    /** CHARGE_78: feeAmount >= 500. */
    boolean rule78FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_79: ratePercent > 4.72. */
    boolean rule79RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("4.72")) > 0;
    }

    /** CHARGE_80: amount >= 500. */
    boolean rule80Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_81: limitAmount < 500. */
    boolean rule81LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_82: term < 4. */
    boolean rule82Term(Chargeback chargeback) {
        return chargeback.getTerm() < 4;
    }

    /** CHARGE_83: score < 22. */
    boolean rule83Score(Chargeback chargeback) {
        return chargeback.getScore() < 22;
    }

    /** CHARGE_84: priority > 32. */
    boolean rule84Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 32;
    }

    /** CHARGE_85: attempts > 17. */
    boolean rule85Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() > 17;
    }

    /** CHARGE_86: feeAmount > 250. */
    boolean rule86FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CHARGE_87: ratePercent >= 19.93. */
    boolean rule87RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("19.93")) >= 0;
    }

    /** CHARGE_88: amount >= 500. */
    boolean rule88Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CHARGE_89: limitAmount < 500. */
    boolean rule89LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CHARGE_90: term < 26. */
    boolean rule90Term(Chargeback chargeback) {
        return chargeback.getTerm() < 26;
    }

    /** CHARGE_91: score < 12. */
    boolean rule91Score(Chargeback chargeback) {
        return chargeback.getScore() < 12;
    }

    /** CHARGE_92: priority > 33. */
    boolean rule92Priority(Chargeback chargeback) {
        return chargeback.getPriority() > 33;
    }

    /** CHARGE_93: attempts < 2. */
    boolean rule93Attempts(Chargeback chargeback) {
        return chargeback.getAttempts() < 2;
    }

    /** CHARGE_94: feeAmount < 5000. */
    boolean rule94FeeAmount(Chargeback chargeback) {
        return chargeback.getFeeAmount() != null && chargeback.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CHARGE_95: ratePercent < 8.64. */
    boolean rule95RatePercent(Chargeback chargeback) {
        return chargeback.getRatePercent() != null && chargeback.getRatePercent().compareTo(new BigDecimal("8.64")) < 0;
    }

    /** CHARGE_96: amount > 500. */
    boolean rule96Amount(Chargeback chargeback) {
        return chargeback.getAmount() != null && chargeback.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CHARGE_97: limitAmount < 500. */
    boolean rule97LimitAmount(Chargeback chargeback) {
        return chargeback.getLimitAmount() != null && chargeback.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }
}
