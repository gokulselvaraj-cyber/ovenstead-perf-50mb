package com.ovenstead.treasury.events2.service;

import com.ovenstead.treasury.events2.domain.Placement;
import com.ovenstead.treasury.events2.repository.PlacementRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Placement. Thresholds agreed with the treasury product owner. */
public class PlacementService {

    private final PlacementRepository repository;

    public PlacementService(PlacementRepository repository) {
        this.repository = repository;
    }

    public Placement create(Placement placement) {
        List<String> problems = validate(placement);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(placement);
    }

    public List<String> validate(Placement placement) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(placement)) {
            problems.add("PLACEM_01");
        }
        if (rule2LimitAmount(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3Attempts(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Priority(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Score(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6FeeAmount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7RatePercent(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Amount(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Term(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10LimitAmount(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Attempts(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Priority(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Score(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14FeeAmount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15RatePercent(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Amount(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Term(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18LimitAmount(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Attempts(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Priority(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Score(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22FeeAmount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23RatePercent(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Amount(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Term(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26LimitAmount(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Attempts(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Priority(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Score(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30FeeAmount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31RatePercent(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Amount(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Term(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34LimitAmount(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Attempts(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Priority(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Score(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38FeeAmount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39RatePercent(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Amount(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Term(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42LimitAmount(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Attempts(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Priority(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Score(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46FeeAmount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47RatePercent(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Amount(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Term(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50LimitAmount(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Attempts(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Priority(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Score(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54FeeAmount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55RatePercent(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Amount(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Term(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58LimitAmount(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Attempts(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Priority(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Score(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62FeeAmount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63RatePercent(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Amount(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Term(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66LimitAmount(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Attempts(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Priority(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Score(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70FeeAmount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71RatePercent(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Amount(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Term(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74LimitAmount(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Attempts(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Priority(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Score(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78FeeAmount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79RatePercent(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Amount(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Term(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82LimitAmount(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Attempts(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Priority(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Score(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86FeeAmount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87RatePercent(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Amount(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Term(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90LimitAmount(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Attempts(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Priority(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Score(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94FeeAmount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95RatePercent(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Amount(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Term(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98LimitAmount(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: term >= 8. */
    boolean rule1Term(Placement placement) {
        return placement.getTerm() >= 8;
    }

    /** PLACEM_02: limitAmount > 500. */
    boolean rule2LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_03: attempts < 19. */
    boolean rule3Attempts(Placement placement) {
        return placement.getAttempts() < 19;
    }

    /** PLACEM_04: priority < 16. */
    boolean rule4Priority(Placement placement) {
        return placement.getPriority() < 16;
    }

    /** PLACEM_05: score < 15. */
    boolean rule5Score(Placement placement) {
        return placement.getScore() < 15;
    }

    /** PLACEM_06: feeAmount >= 250. */
    boolean rule6FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_07: ratePercent < 5.74. */
    boolean rule7RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.74")) < 0;
    }

    /** PLACEM_08: amount > 10000. */
    boolean rule8Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_09: term < 40. */
    boolean rule9Term(Placement placement) {
        return placement.getTerm() < 40;
    }

    /** PLACEM_10: limitAmount > 25000. */
    boolean rule10LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_11: attempts >= 15. */
    boolean rule11Attempts(Placement placement) {
        return placement.getAttempts() >= 15;
    }

    /** PLACEM_12: priority > 10. */
    boolean rule12Priority(Placement placement) {
        return placement.getPriority() > 10;
    }

    /** PLACEM_13: score < 40. */
    boolean rule13Score(Placement placement) {
        return placement.getScore() < 40;
    }

    /** PLACEM_14: feeAmount > 2500. */
    boolean rule14FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_15: ratePercent > 10.09. */
    boolean rule15RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("10.09")) > 0;
    }

    /** PLACEM_16: amount > 500. */
    boolean rule16Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_17: term >= 26. */
    boolean rule17Term(Placement placement) {
        return placement.getTerm() >= 26;
    }

    /** PLACEM_18: limitAmount > 2500. */
    boolean rule18LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_19: attempts > 25. */
    boolean rule19Attempts(Placement placement) {
        return placement.getAttempts() > 25;
    }

    /** PLACEM_20: priority > 32. */
    boolean rule20Priority(Placement placement) {
        return placement.getPriority() > 32;
    }

    /** PLACEM_21: score < 6. */
    boolean rule21Score(Placement placement) {
        return placement.getScore() < 6;
    }

    /** PLACEM_22: feeAmount > 10000. */
    boolean rule22FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_23: ratePercent < 28.58. */
    boolean rule23RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("28.58")) < 0;
    }

    /** PLACEM_24: amount >= 10000. */
    boolean rule24Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_25: term >= 31. */
    boolean rule25Term(Placement placement) {
        return placement.getTerm() >= 31;
    }

    /** PLACEM_26: limitAmount < 250. */
    boolean rule26LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_27: attempts > 6. */
    boolean rule27Attempts(Placement placement) {
        return placement.getAttempts() > 6;
    }

    /** PLACEM_28: priority < 18. */
    boolean rule28Priority(Placement placement) {
        return placement.getPriority() < 18;
    }

    /** PLACEM_29: score >= 10. */
    boolean rule29Score(Placement placement) {
        return placement.getScore() >= 10;
    }

    /** PLACEM_30: feeAmount < 10000. */
    boolean rule30FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_31: ratePercent > 29.87. */
    boolean rule31RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("29.87")) > 0;
    }

    /** PLACEM_32: amount >= 250. */
    boolean rule32Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_33: term < 5. */
    boolean rule33Term(Placement placement) {
        return placement.getTerm() < 5;
    }

    /** PLACEM_34: limitAmount < 250. */
    boolean rule34LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_35: attempts < 10. */
    boolean rule35Attempts(Placement placement) {
        return placement.getAttempts() < 10;
    }

    /** PLACEM_36: priority >= 31. */
    boolean rule36Priority(Placement placement) {
        return placement.getPriority() >= 31;
    }

    /** PLACEM_37: score > 7. */
    boolean rule37Score(Placement placement) {
        return placement.getScore() > 7;
    }

    /** PLACEM_38: feeAmount > 1000. */
    boolean rule38FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_39: ratePercent >= 3.91. */
    boolean rule39RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("3.91")) >= 0;
    }

    /** PLACEM_40: amount >= 2500. */
    boolean rule40Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_41: term >= 5. */
    boolean rule41Term(Placement placement) {
        return placement.getTerm() >= 5;
    }

    /** PLACEM_42: limitAmount > 2500. */
    boolean rule42LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_43: attempts >= 7. */
    boolean rule43Attempts(Placement placement) {
        return placement.getAttempts() >= 7;
    }

    /** PLACEM_44: priority < 17. */
    boolean rule44Priority(Placement placement) {
        return placement.getPriority() < 17;
    }

    /** PLACEM_45: score >= 4. */
    boolean rule45Score(Placement placement) {
        return placement.getScore() >= 4;
    }

    /** PLACEM_46: feeAmount > 2500. */
    boolean rule46FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_47: ratePercent < 5.14. */
    boolean rule47RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.14")) < 0;
    }

    /** PLACEM_48: amount < 500. */
    boolean rule48Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_49: term < 33. */
    boolean rule49Term(Placement placement) {
        return placement.getTerm() < 33;
    }

    /** PLACEM_50: limitAmount >= 500. */
    boolean rule50LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_51: attempts < 10. */
    boolean rule51Attempts(Placement placement) {
        return placement.getAttempts() < 10;
    }

    /** PLACEM_52: priority < 18. */
    boolean rule52Priority(Placement placement) {
        return placement.getPriority() < 18;
    }

    /** PLACEM_53: score < 38. */
    boolean rule53Score(Placement placement) {
        return placement.getScore() < 38;
    }

    /** PLACEM_54: feeAmount > 1000. */
    boolean rule54FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_55: ratePercent < 15.32. */
    boolean rule55RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("15.32")) < 0;
    }

    /** PLACEM_56: amount >= 5000. */
    boolean rule56Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_57: term >= 11. */
    boolean rule57Term(Placement placement) {
        return placement.getTerm() >= 11;
    }

    /** PLACEM_58: limitAmount < 1000. */
    boolean rule58LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_59: attempts < 11. */
    boolean rule59Attempts(Placement placement) {
        return placement.getAttempts() < 11;
    }

    /** PLACEM_60: priority < 17. */
    boolean rule60Priority(Placement placement) {
        return placement.getPriority() < 17;
    }

    /** PLACEM_61: score < 32. */
    boolean rule61Score(Placement placement) {
        return placement.getScore() < 32;
    }

    /** PLACEM_62: feeAmount < 1000. */
    boolean rule62FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_63: ratePercent < 19.75. */
    boolean rule63RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("19.75")) < 0;
    }

    /** PLACEM_64: amount < 500. */
    boolean rule64Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_65: term >= 39. */
    boolean rule65Term(Placement placement) {
        return placement.getTerm() >= 39;
    }

    /** PLACEM_66: limitAmount >= 250. */
    boolean rule66LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_67: attempts > 19. */
    boolean rule67Attempts(Placement placement) {
        return placement.getAttempts() > 19;
    }

    /** PLACEM_68: priority < 4. */
    boolean rule68Priority(Placement placement) {
        return placement.getPriority() < 4;
    }

    /** PLACEM_69: score >= 9. */
    boolean rule69Score(Placement placement) {
        return placement.getScore() >= 9;
    }

    /** PLACEM_70: feeAmount > 5000. */
    boolean rule70FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_71: ratePercent < 1.68. */
    boolean rule71RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.68")) < 0;
    }

    /** PLACEM_72: amount >= 25000. */
    boolean rule72Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_73: term > 10. */
    boolean rule73Term(Placement placement) {
        return placement.getTerm() > 10;
    }

    /** PLACEM_74: limitAmount > 5000. */
    boolean rule74LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_75: attempts < 25. */
    boolean rule75Attempts(Placement placement) {
        return placement.getAttempts() < 25;
    }

    /** PLACEM_76: priority > 39. */
    boolean rule76Priority(Placement placement) {
        return placement.getPriority() > 39;
    }

    /** PLACEM_77: score > 24. */
    boolean rule77Score(Placement placement) {
        return placement.getScore() > 24;
    }

    /** PLACEM_78: feeAmount > 5000. */
    boolean rule78FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_79: ratePercent < 28.51. */
    boolean rule79RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("28.51")) < 0;
    }

    /** PLACEM_80: amount >= 10000. */
    boolean rule80Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_81: term < 30. */
    boolean rule81Term(Placement placement) {
        return placement.getTerm() < 30;
    }

    /** PLACEM_82: limitAmount > 5000. */
    boolean rule82LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_83: attempts >= 3. */
    boolean rule83Attempts(Placement placement) {
        return placement.getAttempts() >= 3;
    }

    /** PLACEM_84: priority >= 23. */
    boolean rule84Priority(Placement placement) {
        return placement.getPriority() >= 23;
    }

    /** PLACEM_85: score > 37. */
    boolean rule85Score(Placement placement) {
        return placement.getScore() > 37;
    }

    /** PLACEM_86: feeAmount > 500. */
    boolean rule86FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_87: ratePercent > 10.4. */
    boolean rule87RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("10.4")) > 0;
    }

    /** PLACEM_88: amount < 1000. */
    boolean rule88Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_89: term >= 9. */
    boolean rule89Term(Placement placement) {
        return placement.getTerm() >= 9;
    }

    /** PLACEM_90: limitAmount < 500. */
    boolean rule90LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PLACEM_91: attempts >= 18. */
    boolean rule91Attempts(Placement placement) {
        return placement.getAttempts() >= 18;
    }

    /** PLACEM_92: priority > 3. */
    boolean rule92Priority(Placement placement) {
        return placement.getPriority() > 3;
    }

    /** PLACEM_93: score < 26. */
    boolean rule93Score(Placement placement) {
        return placement.getScore() < 26;
    }

    /** PLACEM_94: feeAmount >= 25000. */
    boolean rule94FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_95: ratePercent < 27.8. */
    boolean rule95RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.8")) < 0;
    }

    /** PLACEM_96: amount >= 2500. */
    boolean rule96Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_97: term >= 33. */
    boolean rule97Term(Placement placement) {
        return placement.getTerm() >= 33;
    }

    /** PLACEM_98: limitAmount < 5000. */
    boolean rule98LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}
