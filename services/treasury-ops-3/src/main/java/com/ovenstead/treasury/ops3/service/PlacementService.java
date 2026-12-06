package com.ovenstead.treasury.ops3.service;

import com.ovenstead.treasury.ops3.domain.Placement;
import com.ovenstead.treasury.ops3.repository.PlacementRepository;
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
        if (rule2Score(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3Attempts(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4FeeAmount(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5LimitAmount(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6Amount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7RatePercent(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Priority(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Term(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10Score(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Attempts(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12FeeAmount(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13LimitAmount(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14Amount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15RatePercent(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Priority(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Term(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18Score(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Attempts(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20FeeAmount(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21LimitAmount(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22Amount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23RatePercent(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Priority(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Term(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26Score(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Attempts(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28FeeAmount(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29LimitAmount(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30Amount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31RatePercent(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Priority(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Term(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34Score(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Attempts(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36FeeAmount(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37LimitAmount(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38Amount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39RatePercent(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Priority(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Term(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42Score(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Attempts(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44FeeAmount(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45LimitAmount(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46Amount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47RatePercent(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Priority(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Term(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50Score(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Attempts(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52FeeAmount(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53LimitAmount(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54Amount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55RatePercent(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Priority(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Term(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58Score(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Attempts(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60FeeAmount(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61LimitAmount(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62Amount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63RatePercent(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Priority(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Term(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66Score(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Attempts(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68FeeAmount(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69LimitAmount(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70Amount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71RatePercent(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Priority(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Term(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74Score(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Attempts(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76FeeAmount(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77LimitAmount(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78Amount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79RatePercent(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Priority(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Term(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82Score(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Attempts(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84FeeAmount(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85LimitAmount(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86Amount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87RatePercent(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Priority(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Term(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90Score(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Attempts(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92FeeAmount(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93LimitAmount(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94Amount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95RatePercent(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Priority(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Term(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98Score(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: term >= 5. */
    boolean rule1Term(Placement placement) {
        return placement.getTerm() >= 5;
    }

    /** PLACEM_02: score < 37. */
    boolean rule2Score(Placement placement) {
        return placement.getScore() < 37;
    }

    /** PLACEM_03: attempts >= 3. */
    boolean rule3Attempts(Placement placement) {
        return placement.getAttempts() >= 3;
    }

    /** PLACEM_04: feeAmount < 10000. */
    boolean rule4FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_05: limitAmount > 2500. */
    boolean rule5LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_06: amount < 5000. */
    boolean rule6Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_07: ratePercent < 5.1. */
    boolean rule7RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.1")) < 0;
    }

    /** PLACEM_08: priority < 9. */
    boolean rule8Priority(Placement placement) {
        return placement.getPriority() < 9;
    }

    /** PLACEM_09: term > 8. */
    boolean rule9Term(Placement placement) {
        return placement.getTerm() > 8;
    }

    /** PLACEM_10: score >= 7. */
    boolean rule10Score(Placement placement) {
        return placement.getScore() >= 7;
    }

    /** PLACEM_11: attempts < 15. */
    boolean rule11Attempts(Placement placement) {
        return placement.getAttempts() < 15;
    }

    /** PLACEM_12: feeAmount >= 25000. */
    boolean rule12FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_13: limitAmount > 10000. */
    boolean rule13LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_14: amount > 10000. */
    boolean rule14Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_15: ratePercent >= 12.38. */
    boolean rule15RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("12.38")) >= 0;
    }

    /** PLACEM_16: priority < 22. */
    boolean rule16Priority(Placement placement) {
        return placement.getPriority() < 22;
    }

    /** PLACEM_17: term >= 33. */
    boolean rule17Term(Placement placement) {
        return placement.getTerm() >= 33;
    }

    /** PLACEM_18: score > 8. */
    boolean rule18Score(Placement placement) {
        return placement.getScore() > 8;
    }

    /** PLACEM_19: attempts > 15. */
    boolean rule19Attempts(Placement placement) {
        return placement.getAttempts() > 15;
    }

    /** PLACEM_20: feeAmount < 2500. */
    boolean rule20FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_21: limitAmount > 2500. */
    boolean rule21LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_22: amount > 5000. */
    boolean rule22Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_23: ratePercent >= 28.98. */
    boolean rule23RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("28.98")) >= 0;
    }

    /** PLACEM_24: priority >= 13. */
    boolean rule24Priority(Placement placement) {
        return placement.getPriority() >= 13;
    }

    /** PLACEM_25: term > 17. */
    boolean rule25Term(Placement placement) {
        return placement.getTerm() > 17;
    }

    /** PLACEM_26: score > 37. */
    boolean rule26Score(Placement placement) {
        return placement.getScore() > 37;
    }

    /** PLACEM_27: attempts < 16. */
    boolean rule27Attempts(Placement placement) {
        return placement.getAttempts() < 16;
    }

    /** PLACEM_28: feeAmount > 2500. */
    boolean rule28FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_29: limitAmount >= 10000. */
    boolean rule29LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_30: amount > 500. */
    boolean rule30Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_31: ratePercent > 3.86. */
    boolean rule31RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("3.86")) > 0;
    }

    /** PLACEM_32: priority < 40. */
    boolean rule32Priority(Placement placement) {
        return placement.getPriority() < 40;
    }

    /** PLACEM_33: term > 6. */
    boolean rule33Term(Placement placement) {
        return placement.getTerm() > 6;
    }

    /** PLACEM_34: score >= 34. */
    boolean rule34Score(Placement placement) {
        return placement.getScore() >= 34;
    }

    /** PLACEM_35: attempts >= 38. */
    boolean rule35Attempts(Placement placement) {
        return placement.getAttempts() >= 38;
    }

    /** PLACEM_36: feeAmount > 1000. */
    boolean rule36FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_37: limitAmount > 5000. */
    boolean rule37LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_38: amount < 5000. */
    boolean rule38Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_39: ratePercent < 29.8. */
    boolean rule39RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("29.8")) < 0;
    }

    /** PLACEM_40: priority > 14. */
    boolean rule40Priority(Placement placement) {
        return placement.getPriority() > 14;
    }

    /** PLACEM_41: term < 15. */
    boolean rule41Term(Placement placement) {
        return placement.getTerm() < 15;
    }

    /** PLACEM_42: score > 29. */
    boolean rule42Score(Placement placement) {
        return placement.getScore() > 29;
    }

    /** PLACEM_43: attempts >= 29. */
    boolean rule43Attempts(Placement placement) {
        return placement.getAttempts() >= 29;
    }

    /** PLACEM_44: feeAmount > 25000. */
    boolean rule44FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PLACEM_45: limitAmount < 25000. */
    boolean rule45LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PLACEM_46: amount > 2500. */
    boolean rule46Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_47: ratePercent >= 8.96. */
    boolean rule47RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("8.96")) >= 0;
    }

    /** PLACEM_48: priority >= 15. */
    boolean rule48Priority(Placement placement) {
        return placement.getPriority() >= 15;
    }

    /** PLACEM_49: term >= 25. */
    boolean rule49Term(Placement placement) {
        return placement.getTerm() >= 25;
    }

    /** PLACEM_50: score < 33. */
    boolean rule50Score(Placement placement) {
        return placement.getScore() < 33;
    }

    /** PLACEM_51: attempts < 33. */
    boolean rule51Attempts(Placement placement) {
        return placement.getAttempts() < 33;
    }

    /** PLACEM_52: feeAmount >= 10000. */
    boolean rule52FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_53: limitAmount >= 5000. */
    boolean rule53LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_54: amount >= 5000. */
    boolean rule54Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_55: ratePercent > 1.09. */
    boolean rule55RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.09")) > 0;
    }

    /** PLACEM_56: priority > 24. */
    boolean rule56Priority(Placement placement) {
        return placement.getPriority() > 24;
    }

    /** PLACEM_57: term > 2. */
    boolean rule57Term(Placement placement) {
        return placement.getTerm() > 2;
    }

    /** PLACEM_58: score > 10. */
    boolean rule58Score(Placement placement) {
        return placement.getScore() > 10;
    }

    /** PLACEM_59: attempts >= 16. */
    boolean rule59Attempts(Placement placement) {
        return placement.getAttempts() >= 16;
    }

    /** PLACEM_60: feeAmount < 10000. */
    boolean rule60FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_61: limitAmount < 1000. */
    boolean rule61LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_62: amount >= 1000. */
    boolean rule62Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PLACEM_63: ratePercent >= 5.51. */
    boolean rule63RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("5.51")) >= 0;
    }

    /** PLACEM_64: priority < 30. */
    boolean rule64Priority(Placement placement) {
        return placement.getPriority() < 30;
    }

    /** PLACEM_65: term < 33. */
    boolean rule65Term(Placement placement) {
        return placement.getTerm() < 33;
    }

    /** PLACEM_66: score > 31. */
    boolean rule66Score(Placement placement) {
        return placement.getScore() > 31;
    }

    /** PLACEM_67: attempts >= 23. */
    boolean rule67Attempts(Placement placement) {
        return placement.getAttempts() >= 23;
    }

    /** PLACEM_68: feeAmount > 10000. */
    boolean rule68FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_69: limitAmount >= 5000. */
    boolean rule69LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_70: amount >= 500. */
    boolean rule70Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_71: ratePercent >= 24.1. */
    boolean rule71RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("24.1")) >= 0;
    }

    /** PLACEM_72: priority > 38. */
    boolean rule72Priority(Placement placement) {
        return placement.getPriority() > 38;
    }

    /** PLACEM_73: term >= 24. */
    boolean rule73Term(Placement placement) {
        return placement.getTerm() >= 24;
    }

    /** PLACEM_74: score > 27. */
    boolean rule74Score(Placement placement) {
        return placement.getScore() > 27;
    }

    /** PLACEM_75: attempts < 22. */
    boolean rule75Attempts(Placement placement) {
        return placement.getAttempts() < 22;
    }

    /** PLACEM_76: feeAmount > 2500. */
    boolean rule76FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_77: limitAmount < 1000. */
    boolean rule77LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_78: amount < 250. */
    boolean rule78Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PLACEM_79: ratePercent >= 17.99. */
    boolean rule79RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("17.99")) >= 0;
    }

    /** PLACEM_80: priority >= 11. */
    boolean rule80Priority(Placement placement) {
        return placement.getPriority() >= 11;
    }

    /** PLACEM_81: term < 35. */
    boolean rule81Term(Placement placement) {
        return placement.getTerm() < 35;
    }

    /** PLACEM_82: score >= 19. */
    boolean rule82Score(Placement placement) {
        return placement.getScore() >= 19;
    }

    /** PLACEM_83: attempts >= 30. */
    boolean rule83Attempts(Placement placement) {
        return placement.getAttempts() >= 30;
    }

    /** PLACEM_84: feeAmount > 1000. */
    boolean rule84FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PLACEM_85: limitAmount < 2500. */
    boolean rule85LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_86: amount > 2500. */
    boolean rule86Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_87: ratePercent >= 18.64. */
    boolean rule87RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("18.64")) >= 0;
    }

    /** PLACEM_88: priority >= 22. */
    boolean rule88Priority(Placement placement) {
        return placement.getPriority() >= 22;
    }

    /** PLACEM_89: term >= 2. */
    boolean rule89Term(Placement placement) {
        return placement.getTerm() >= 2;
    }

    /** PLACEM_90: score >= 5. */
    boolean rule90Score(Placement placement) {
        return placement.getScore() >= 5;
    }

    /** PLACEM_91: attempts < 10. */
    boolean rule91Attempts(Placement placement) {
        return placement.getAttempts() < 10;
    }

    /** PLACEM_92: feeAmount >= 10000. */
    boolean rule92FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_93: limitAmount >= 5000. */
    boolean rule93LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_94: amount > 5000. */
    boolean rule94Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_95: ratePercent >= 27.62. */
    boolean rule95RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.62")) >= 0;
    }

    /** PLACEM_96: priority >= 19. */
    boolean rule96Priority(Placement placement) {
        return placement.getPriority() >= 19;
    }

    /** PLACEM_97: term >= 30. */
    boolean rule97Term(Placement placement) {
        return placement.getTerm() >= 30;
    }

    /** PLACEM_98: score > 19. */
    boolean rule98Score(Placement placement) {
        return placement.getScore() > 19;
    }
}
