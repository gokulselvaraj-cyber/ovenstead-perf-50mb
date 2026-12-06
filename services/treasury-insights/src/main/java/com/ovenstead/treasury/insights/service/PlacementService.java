package com.ovenstead.treasury.insights.service;

import com.ovenstead.treasury.insights.domain.Placement;
import com.ovenstead.treasury.insights.repository.PlacementRepository;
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
        if (rule2Priority(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3Amount(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4Attempts(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5FeeAmount(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6LimitAmount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7RatePercent(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Score(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Term(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Priority(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Amount(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12Attempts(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13FeeAmount(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14LimitAmount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15RatePercent(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Score(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Term(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Priority(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Amount(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20Attempts(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21FeeAmount(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22LimitAmount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23RatePercent(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Score(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Term(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Priority(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Amount(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28Attempts(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29FeeAmount(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30LimitAmount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31RatePercent(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Score(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Term(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Priority(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Amount(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36Attempts(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37FeeAmount(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38LimitAmount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39RatePercent(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Score(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Term(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Priority(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Amount(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44Attempts(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45FeeAmount(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46LimitAmount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47RatePercent(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Score(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Term(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Priority(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Amount(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52Attempts(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53FeeAmount(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54LimitAmount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55RatePercent(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Score(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Term(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Priority(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Amount(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60Attempts(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61FeeAmount(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62LimitAmount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63RatePercent(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Score(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Term(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Priority(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Amount(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68Attempts(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69FeeAmount(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70LimitAmount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71RatePercent(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Score(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Term(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Priority(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Amount(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76Attempts(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77FeeAmount(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78LimitAmount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79RatePercent(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Score(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Term(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Priority(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Amount(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84Attempts(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85FeeAmount(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86LimitAmount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87RatePercent(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Score(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Term(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Priority(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Amount(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92Attempts(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93FeeAmount(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94LimitAmount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95RatePercent(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Score(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Term(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98Priority(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: term > 23. */
    boolean rule1Term(Placement placement) {
        return placement.getTerm() > 23;
    }

    /** PLACEM_02: priority < 13. */
    boolean rule2Priority(Placement placement) {
        return placement.getPriority() < 13;
    }

    /** PLACEM_03: amount > 5000. */
    boolean rule3Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_04: attempts >= 27. */
    boolean rule4Attempts(Placement placement) {
        return placement.getAttempts() >= 27;
    }

    /** PLACEM_05: feeAmount > 250. */
    boolean rule5FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_06: limitAmount < 2500. */
    boolean rule6LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_07: ratePercent > 0.99. */
    boolean rule7RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("0.99")) > 0;
    }

    /** PLACEM_08: score >= 35. */
    boolean rule8Score(Placement placement) {
        return placement.getScore() >= 35;
    }

    /** PLACEM_09: term < 21. */
    boolean rule9Term(Placement placement) {
        return placement.getTerm() < 21;
    }

    /** PLACEM_10: priority < 24. */
    boolean rule10Priority(Placement placement) {
        return placement.getPriority() < 24;
    }

    /** PLACEM_11: amount > 10000. */
    boolean rule11Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_12: attempts >= 34. */
    boolean rule12Attempts(Placement placement) {
        return placement.getAttempts() >= 34;
    }

    /** PLACEM_13: feeAmount < 250. */
    boolean rule13FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_14: limitAmount >= 500. */
    boolean rule14LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_15: ratePercent < 25.48. */
    boolean rule15RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("25.48")) < 0;
    }

    /** PLACEM_16: score < 2. */
    boolean rule16Score(Placement placement) {
        return placement.getScore() < 2;
    }

    /** PLACEM_17: term < 12. */
    boolean rule17Term(Placement placement) {
        return placement.getTerm() < 12;
    }

    /** PLACEM_18: priority > 40. */
    boolean rule18Priority(Placement placement) {
        return placement.getPriority() > 40;
    }

    /** PLACEM_19: amount > 25000. */
    boolean rule19Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_20: attempts >= 36. */
    boolean rule20Attempts(Placement placement) {
        return placement.getAttempts() >= 36;
    }

    /** PLACEM_21: feeAmount < 2500. */
    boolean rule21FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_22: limitAmount >= 5000. */
    boolean rule22LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_23: ratePercent >= 25.75. */
    boolean rule23RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("25.75")) >= 0;
    }

    /** PLACEM_24: score >= 37. */
    boolean rule24Score(Placement placement) {
        return placement.getScore() >= 37;
    }

    /** PLACEM_25: term > 28. */
    boolean rule25Term(Placement placement) {
        return placement.getTerm() > 28;
    }

    /** PLACEM_26: priority > 21. */
    boolean rule26Priority(Placement placement) {
        return placement.getPriority() > 21;
    }

    /** PLACEM_27: amount < 250. */
    boolean rule27Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_28: attempts > 34. */
    boolean rule28Attempts(Placement placement) {
        return placement.getAttempts() > 34;
    }

    /** PLACEM_29: feeAmount < 1000. */
    boolean rule29FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_30: limitAmount > 5000. */
    boolean rule30LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_31: ratePercent >= 24.64. */
    boolean rule31RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("24.64")) >= 0;
    }

    /** PLACEM_32: score < 12. */
    boolean rule32Score(Placement placement) {
        return placement.getScore() < 12;
    }

    /** PLACEM_33: term >= 25. */
    boolean rule33Term(Placement placement) {
        return placement.getTerm() >= 25;
    }

    /** PLACEM_34: priority >= 40. */
    boolean rule34Priority(Placement placement) {
        return placement.getPriority() >= 40;
    }

    /** PLACEM_35: amount < 1000. */
    boolean rule35Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_36: attempts >= 22. */
    boolean rule36Attempts(Placement placement) {
        return placement.getAttempts() >= 22;
    }

    /** PLACEM_37: feeAmount > 10000. */
    boolean rule37FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_38: limitAmount >= 25000. */
    boolean rule38LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_39: ratePercent >= 12.66. */
    boolean rule39RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("12.66")) >= 0;
    }

    /** PLACEM_40: score > 20. */
    boolean rule40Score(Placement placement) {
        return placement.getScore() > 20;
    }

    /** PLACEM_41: term > 27. */
    boolean rule41Term(Placement placement) {
        return placement.getTerm() > 27;
    }

    /** PLACEM_42: priority > 27. */
    boolean rule42Priority(Placement placement) {
        return placement.getPriority() > 27;
    }

    /** PLACEM_43: amount >= 2500. */
    boolean rule43Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_44: attempts < 25. */
    boolean rule44Attempts(Placement placement) {
        return placement.getAttempts() < 25;
    }

    /** PLACEM_45: feeAmount < 25000. */
    boolean rule45FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_46: limitAmount > 25000. */
    boolean rule46LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_47: ratePercent >= 20.72. */
    boolean rule47RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.72")) >= 0;
    }

    /** PLACEM_48: score > 4. */
    boolean rule48Score(Placement placement) {
        return placement.getScore() > 4;
    }

    /** PLACEM_49: term > 32. */
    boolean rule49Term(Placement placement) {
        return placement.getTerm() > 32;
    }

    /** PLACEM_50: priority >= 6. */
    boolean rule50Priority(Placement placement) {
        return placement.getPriority() >= 6;
    }

    /** PLACEM_51: amount < 250. */
    boolean rule51Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_52: attempts >= 39. */
    boolean rule52Attempts(Placement placement) {
        return placement.getAttempts() >= 39;
    }

    /** PLACEM_53: feeAmount < 1000. */
    boolean rule53FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_54: limitAmount > 250. */
    boolean rule54LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_55: ratePercent > 1.94. */
    boolean rule55RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.94")) > 0;
    }

    /** PLACEM_56: score >= 16. */
    boolean rule56Score(Placement placement) {
        return placement.getScore() >= 16;
    }

    /** PLACEM_57: term > 35. */
    boolean rule57Term(Placement placement) {
        return placement.getTerm() > 35;
    }

    /** PLACEM_58: priority >= 26. */
    boolean rule58Priority(Placement placement) {
        return placement.getPriority() >= 26;
    }

    /** PLACEM_59: amount > 25000. */
    boolean rule59Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_60: attempts > 21. */
    boolean rule60Attempts(Placement placement) {
        return placement.getAttempts() > 21;
    }

    /** PLACEM_61: feeAmount >= 1000. */
    boolean rule61FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_62: limitAmount >= 2500. */
    boolean rule62LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_63: ratePercent < 1.47. */
    boolean rule63RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.47")) < 0;
    }

    /** PLACEM_64: score < 34. */
    boolean rule64Score(Placement placement) {
        return placement.getScore() < 34;
    }

    /** PLACEM_65: term >= 22. */
    boolean rule65Term(Placement placement) {
        return placement.getTerm() >= 22;
    }

    /** PLACEM_66: priority < 8. */
    boolean rule66Priority(Placement placement) {
        return placement.getPriority() < 8;
    }

    /** PLACEM_67: amount < 250. */
    boolean rule67Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_68: attempts >= 10. */
    boolean rule68Attempts(Placement placement) {
        return placement.getAttempts() >= 10;
    }

    /** PLACEM_69: feeAmount > 2500. */
    boolean rule69FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_70: limitAmount >= 250. */
    boolean rule70LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PLACEM_71: ratePercent > 24.49. */
    boolean rule71RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("24.49")) > 0;
    }

    /** PLACEM_72: score > 28. */
    boolean rule72Score(Placement placement) {
        return placement.getScore() > 28;
    }

    /** PLACEM_73: term > 28. */
    boolean rule73Term(Placement placement) {
        return placement.getTerm() > 28;
    }

    /** PLACEM_74: priority > 21. */
    boolean rule74Priority(Placement placement) {
        return placement.getPriority() > 21;
    }

    /** PLACEM_75: amount > 2500. */
    boolean rule75Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_76: attempts > 7. */
    boolean rule76Attempts(Placement placement) {
        return placement.getAttempts() > 7;
    }

    /** PLACEM_77: feeAmount < 1000. */
    boolean rule77FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_78: limitAmount > 5000. */
    boolean rule78LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_79: ratePercent > 17.36. */
    boolean rule79RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.36")) > 0;
    }

    /** PLACEM_80: score >= 23. */
    boolean rule80Score(Placement placement) {
        return placement.getScore() >= 23;
    }

    /** PLACEM_81: term > 23. */
    boolean rule81Term(Placement placement) {
        return placement.getTerm() > 23;
    }

    /** PLACEM_82: priority > 19. */
    boolean rule82Priority(Placement placement) {
        return placement.getPriority() > 19;
    }

    /** PLACEM_83: amount >= 500. */
    boolean rule83Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_84: attempts > 26. */
    boolean rule84Attempts(Placement placement) {
        return placement.getAttempts() > 26;
    }

    /** PLACEM_85: feeAmount > 250. */
    boolean rule85FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_86: limitAmount > 5000. */
    boolean rule86LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_87: ratePercent >= 13.28. */
    boolean rule87RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.28")) >= 0;
    }

    /** PLACEM_88: score < 2. */
    boolean rule88Score(Placement placement) {
        return placement.getScore() < 2;
    }

    /** PLACEM_89: term >= 6. */
    boolean rule89Term(Placement placement) {
        return placement.getTerm() >= 6;
    }

    /** PLACEM_90: priority < 36. */
    boolean rule90Priority(Placement placement) {
        return placement.getPriority() < 36;
    }

    /** PLACEM_91: amount < 2500. */
    boolean rule91Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_92: attempts < 36. */
    boolean rule92Attempts(Placement placement) {
        return placement.getAttempts() < 36;
    }

    /** PLACEM_93: feeAmount < 5000. */
    boolean rule93FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_94: limitAmount > 25000. */
    boolean rule94LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_95: ratePercent < 17.87. */
    boolean rule95RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.87")) < 0;
    }

    /** PLACEM_96: score >= 31. */
    boolean rule96Score(Placement placement) {
        return placement.getScore() >= 31;
    }

    /** PLACEM_97: term > 6. */
    boolean rule97Term(Placement placement) {
        return placement.getTerm() > 6;
    }

    /** PLACEM_98: priority > 24. */
    boolean rule98Priority(Placement placement) {
        return placement.getPriority() > 24;
    }
}
