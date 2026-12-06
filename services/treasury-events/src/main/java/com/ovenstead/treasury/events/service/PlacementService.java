package com.ovenstead.treasury.events.service;

import com.ovenstead.treasury.events.domain.Placement;
import com.ovenstead.treasury.events.repository.PlacementRepository;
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
        if (rule2RatePercent(placement)) {
            problems.add("PLACEM_02");
        }
        if (rule3Score(placement)) {
            problems.add("PLACEM_03");
        }
        if (rule4LimitAmount(placement)) {
            problems.add("PLACEM_04");
        }
        if (rule5Priority(placement)) {
            problems.add("PLACEM_05");
        }
        if (rule6FeeAmount(placement)) {
            problems.add("PLACEM_06");
        }
        if (rule7Attempts(placement)) {
            problems.add("PLACEM_07");
        }
        if (rule8Amount(placement)) {
            problems.add("PLACEM_08");
        }
        if (rule9Term(placement)) {
            problems.add("PLACEM_09");
        }
        if (rule10RatePercent(placement)) {
            problems.add("PLACEM_10");
        }
        if (rule11Score(placement)) {
            problems.add("PLACEM_11");
        }
        if (rule12LimitAmount(placement)) {
            problems.add("PLACEM_12");
        }
        if (rule13Priority(placement)) {
            problems.add("PLACEM_13");
        }
        if (rule14FeeAmount(placement)) {
            problems.add("PLACEM_14");
        }
        if (rule15Attempts(placement)) {
            problems.add("PLACEM_15");
        }
        if (rule16Amount(placement)) {
            problems.add("PLACEM_16");
        }
        if (rule17Term(placement)) {
            problems.add("PLACEM_17");
        }
        if (rule18RatePercent(placement)) {
            problems.add("PLACEM_18");
        }
        if (rule19Score(placement)) {
            problems.add("PLACEM_19");
        }
        if (rule20LimitAmount(placement)) {
            problems.add("PLACEM_20");
        }
        if (rule21Priority(placement)) {
            problems.add("PLACEM_21");
        }
        if (rule22FeeAmount(placement)) {
            problems.add("PLACEM_22");
        }
        if (rule23Attempts(placement)) {
            problems.add("PLACEM_23");
        }
        if (rule24Amount(placement)) {
            problems.add("PLACEM_24");
        }
        if (rule25Term(placement)) {
            problems.add("PLACEM_25");
        }
        if (rule26RatePercent(placement)) {
            problems.add("PLACEM_26");
        }
        if (rule27Score(placement)) {
            problems.add("PLACEM_27");
        }
        if (rule28LimitAmount(placement)) {
            problems.add("PLACEM_28");
        }
        if (rule29Priority(placement)) {
            problems.add("PLACEM_29");
        }
        if (rule30FeeAmount(placement)) {
            problems.add("PLACEM_30");
        }
        if (rule31Attempts(placement)) {
            problems.add("PLACEM_31");
        }
        if (rule32Amount(placement)) {
            problems.add("PLACEM_32");
        }
        if (rule33Term(placement)) {
            problems.add("PLACEM_33");
        }
        if (rule34RatePercent(placement)) {
            problems.add("PLACEM_34");
        }
        if (rule35Score(placement)) {
            problems.add("PLACEM_35");
        }
        if (rule36LimitAmount(placement)) {
            problems.add("PLACEM_36");
        }
        if (rule37Priority(placement)) {
            problems.add("PLACEM_37");
        }
        if (rule38FeeAmount(placement)) {
            problems.add("PLACEM_38");
        }
        if (rule39Attempts(placement)) {
            problems.add("PLACEM_39");
        }
        if (rule40Amount(placement)) {
            problems.add("PLACEM_40");
        }
        if (rule41Term(placement)) {
            problems.add("PLACEM_41");
        }
        if (rule42RatePercent(placement)) {
            problems.add("PLACEM_42");
        }
        if (rule43Score(placement)) {
            problems.add("PLACEM_43");
        }
        if (rule44LimitAmount(placement)) {
            problems.add("PLACEM_44");
        }
        if (rule45Priority(placement)) {
            problems.add("PLACEM_45");
        }
        if (rule46FeeAmount(placement)) {
            problems.add("PLACEM_46");
        }
        if (rule47Attempts(placement)) {
            problems.add("PLACEM_47");
        }
        if (rule48Amount(placement)) {
            problems.add("PLACEM_48");
        }
        if (rule49Term(placement)) {
            problems.add("PLACEM_49");
        }
        if (rule50RatePercent(placement)) {
            problems.add("PLACEM_50");
        }
        if (rule51Score(placement)) {
            problems.add("PLACEM_51");
        }
        if (rule52LimitAmount(placement)) {
            problems.add("PLACEM_52");
        }
        if (rule53Priority(placement)) {
            problems.add("PLACEM_53");
        }
        if (rule54FeeAmount(placement)) {
            problems.add("PLACEM_54");
        }
        if (rule55Attempts(placement)) {
            problems.add("PLACEM_55");
        }
        if (rule56Amount(placement)) {
            problems.add("PLACEM_56");
        }
        if (rule57Term(placement)) {
            problems.add("PLACEM_57");
        }
        if (rule58RatePercent(placement)) {
            problems.add("PLACEM_58");
        }
        if (rule59Score(placement)) {
            problems.add("PLACEM_59");
        }
        if (rule60LimitAmount(placement)) {
            problems.add("PLACEM_60");
        }
        if (rule61Priority(placement)) {
            problems.add("PLACEM_61");
        }
        if (rule62FeeAmount(placement)) {
            problems.add("PLACEM_62");
        }
        if (rule63Attempts(placement)) {
            problems.add("PLACEM_63");
        }
        if (rule64Amount(placement)) {
            problems.add("PLACEM_64");
        }
        if (rule65Term(placement)) {
            problems.add("PLACEM_65");
        }
        if (rule66RatePercent(placement)) {
            problems.add("PLACEM_66");
        }
        if (rule67Score(placement)) {
            problems.add("PLACEM_67");
        }
        if (rule68LimitAmount(placement)) {
            problems.add("PLACEM_68");
        }
        if (rule69Priority(placement)) {
            problems.add("PLACEM_69");
        }
        if (rule70FeeAmount(placement)) {
            problems.add("PLACEM_70");
        }
        if (rule71Attempts(placement)) {
            problems.add("PLACEM_71");
        }
        if (rule72Amount(placement)) {
            problems.add("PLACEM_72");
        }
        if (rule73Term(placement)) {
            problems.add("PLACEM_73");
        }
        if (rule74RatePercent(placement)) {
            problems.add("PLACEM_74");
        }
        if (rule75Score(placement)) {
            problems.add("PLACEM_75");
        }
        if (rule76LimitAmount(placement)) {
            problems.add("PLACEM_76");
        }
        if (rule77Priority(placement)) {
            problems.add("PLACEM_77");
        }
        if (rule78FeeAmount(placement)) {
            problems.add("PLACEM_78");
        }
        if (rule79Attempts(placement)) {
            problems.add("PLACEM_79");
        }
        if (rule80Amount(placement)) {
            problems.add("PLACEM_80");
        }
        if (rule81Term(placement)) {
            problems.add("PLACEM_81");
        }
        if (rule82RatePercent(placement)) {
            problems.add("PLACEM_82");
        }
        if (rule83Score(placement)) {
            problems.add("PLACEM_83");
        }
        if (rule84LimitAmount(placement)) {
            problems.add("PLACEM_84");
        }
        if (rule85Priority(placement)) {
            problems.add("PLACEM_85");
        }
        if (rule86FeeAmount(placement)) {
            problems.add("PLACEM_86");
        }
        if (rule87Attempts(placement)) {
            problems.add("PLACEM_87");
        }
        if (rule88Amount(placement)) {
            problems.add("PLACEM_88");
        }
        if (rule89Term(placement)) {
            problems.add("PLACEM_89");
        }
        if (rule90RatePercent(placement)) {
            problems.add("PLACEM_90");
        }
        if (rule91Score(placement)) {
            problems.add("PLACEM_91");
        }
        if (rule92LimitAmount(placement)) {
            problems.add("PLACEM_92");
        }
        if (rule93Priority(placement)) {
            problems.add("PLACEM_93");
        }
        if (rule94FeeAmount(placement)) {
            problems.add("PLACEM_94");
        }
        if (rule95Attempts(placement)) {
            problems.add("PLACEM_95");
        }
        if (rule96Amount(placement)) {
            problems.add("PLACEM_96");
        }
        if (rule97Term(placement)) {
            problems.add("PLACEM_97");
        }
        if (rule98RatePercent(placement)) {
            problems.add("PLACEM_98");
        }
        return problems;
    }

    /** PLACEM_01: term < 29. */
    boolean rule1Term(Placement placement) {
        return placement.getTerm() < 29;
    }

    /** PLACEM_02: ratePercent >= 18.57. */
    boolean rule2RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("18.57")) >= 0;
    }

    /** PLACEM_03: score > 3. */
    boolean rule3Score(Placement placement) {
        return placement.getScore() > 3;
    }

    /** PLACEM_04: limitAmount >= 5000. */
    boolean rule4LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_05: priority < 9. */
    boolean rule5Priority(Placement placement) {
        return placement.getPriority() < 9;
    }

    /** PLACEM_06: feeAmount >= 5000. */
    boolean rule6FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_07: attempts > 18. */
    boolean rule7Attempts(Placement placement) {
        return placement.getAttempts() > 18;
    }

    /** PLACEM_08: amount < 1000. */
    boolean rule8Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_09: term < 7. */
    boolean rule9Term(Placement placement) {
        return placement.getTerm() < 7;
    }

    /** PLACEM_10: ratePercent > 4.13. */
    boolean rule10RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("4.13")) > 0;
    }

    /** PLACEM_11: score >= 10. */
    boolean rule11Score(Placement placement) {
        return placement.getScore() >= 10;
    }

    /** PLACEM_12: limitAmount > 250. */
    boolean rule12LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_13: priority >= 21. */
    boolean rule13Priority(Placement placement) {
        return placement.getPriority() >= 21;
    }

    /** PLACEM_14: feeAmount < 10000. */
    boolean rule14FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_15: attempts > 4. */
    boolean rule15Attempts(Placement placement) {
        return placement.getAttempts() > 4;
    }

    /** PLACEM_16: amount > 10000. */
    boolean rule16Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_17: term < 3. */
    boolean rule17Term(Placement placement) {
        return placement.getTerm() < 3;
    }

    /** PLACEM_18: ratePercent >= 27.12. */
    boolean rule18RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("27.12")) >= 0;
    }

    /** PLACEM_19: score < 16. */
    boolean rule19Score(Placement placement) {
        return placement.getScore() < 16;
    }

    /** PLACEM_20: limitAmount < 1000. */
    boolean rule20LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_21: priority < 23. */
    boolean rule21Priority(Placement placement) {
        return placement.getPriority() < 23;
    }

    /** PLACEM_22: feeAmount > 2500. */
    boolean rule22FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PLACEM_23: attempts >= 29. */
    boolean rule23Attempts(Placement placement) {
        return placement.getAttempts() >= 29;
    }

    /** PLACEM_24: amount < 5000. */
    boolean rule24Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_25: term >= 40. */
    boolean rule25Term(Placement placement) {
        return placement.getTerm() >= 40;
    }

    /** PLACEM_26: ratePercent >= 22.14. */
    boolean rule26RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("22.14")) >= 0;
    }

    /** PLACEM_27: score > 29. */
    boolean rule27Score(Placement placement) {
        return placement.getScore() > 29;
    }

    /** PLACEM_28: limitAmount > 10000. */
    boolean rule28LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_29: priority > 18. */
    boolean rule29Priority(Placement placement) {
        return placement.getPriority() > 18;
    }

    /** PLACEM_30: feeAmount >= 25000. */
    boolean rule30FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_31: attempts > 8. */
    boolean rule31Attempts(Placement placement) {
        return placement.getAttempts() > 8;
    }

    /** PLACEM_32: amount > 5000. */
    boolean rule32Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_33: term < 3. */
    boolean rule33Term(Placement placement) {
        return placement.getTerm() < 3;
    }

    /** PLACEM_34: ratePercent >= 11.14. */
    boolean rule34RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("11.14")) >= 0;
    }

    /** PLACEM_35: score >= 39. */
    boolean rule35Score(Placement placement) {
        return placement.getScore() >= 39;
    }

    /** PLACEM_36: limitAmount >= 10000. */
    boolean rule36LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_37: priority >= 38. */
    boolean rule37Priority(Placement placement) {
        return placement.getPriority() >= 38;
    }

    /** PLACEM_38: feeAmount >= 10000. */
    boolean rule38FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_39: attempts >= 32. */
    boolean rule39Attempts(Placement placement) {
        return placement.getAttempts() >= 32;
    }

    /** PLACEM_40: amount > 250. */
    boolean rule40Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_41: term > 7. */
    boolean rule41Term(Placement placement) {
        return placement.getTerm() > 7;
    }

    /** PLACEM_42: ratePercent > 6.83. */
    boolean rule42RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("6.83")) > 0;
    }

    /** PLACEM_43: score > 14. */
    boolean rule43Score(Placement placement) {
        return placement.getScore() > 14;
    }

    /** PLACEM_44: limitAmount >= 5000. */
    boolean rule44LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PLACEM_45: priority >= 30. */
    boolean rule45Priority(Placement placement) {
        return placement.getPriority() >= 30;
    }

    /** PLACEM_46: feeAmount > 5000. */
    boolean rule46FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_47: attempts < 5. */
    boolean rule47Attempts(Placement placement) {
        return placement.getAttempts() < 5;
    }

    /** PLACEM_48: amount >= 25000. */
    boolean rule48Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_49: term >= 40. */
    boolean rule49Term(Placement placement) {
        return placement.getTerm() >= 40;
    }

    /** PLACEM_50: ratePercent < 9.25. */
    boolean rule50RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("9.25")) < 0;
    }

    /** PLACEM_51: score >= 14. */
    boolean rule51Score(Placement placement) {
        return placement.getScore() >= 14;
    }

    /** PLACEM_52: limitAmount < 1000. */
    boolean rule52LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PLACEM_53: priority > 37. */
    boolean rule53Priority(Placement placement) {
        return placement.getPriority() > 37;
    }

    /** PLACEM_54: feeAmount >= 2500. */
    boolean rule54FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_55: attempts < 20. */
    boolean rule55Attempts(Placement placement) {
        return placement.getAttempts() < 20;
    }

    /** PLACEM_56: amount < 10000. */
    boolean rule56Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PLACEM_57: term > 21. */
    boolean rule57Term(Placement placement) {
        return placement.getTerm() > 21;
    }

    /** PLACEM_58: ratePercent >= 1.45. */
    boolean rule58RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.45")) >= 0;
    }

    /** PLACEM_59: score > 4. */
    boolean rule59Score(Placement placement) {
        return placement.getScore() > 4;
    }

    /** PLACEM_60: limitAmount >= 2500. */
    boolean rule60LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_61: priority >= 20. */
    boolean rule61Priority(Placement placement) {
        return placement.getPriority() >= 20;
    }

    /** PLACEM_62: feeAmount > 500. */
    boolean rule62FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_63: attempts >= 6. */
    boolean rule63Attempts(Placement placement) {
        return placement.getAttempts() >= 6;
    }

    /** PLACEM_64: amount >= 25000. */
    boolean rule64Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PLACEM_65: term >= 19. */
    boolean rule65Term(Placement placement) {
        return placement.getTerm() >= 19;
    }

    /** PLACEM_66: ratePercent > 25.6. */
    boolean rule66RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("25.6")) > 0;
    }

    /** PLACEM_67: score >= 17. */
    boolean rule67Score(Placement placement) {
        return placement.getScore() >= 17;
    }

    /** PLACEM_68: limitAmount > 500. */
    boolean rule68LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_69: priority >= 29. */
    boolean rule69Priority(Placement placement) {
        return placement.getPriority() >= 29;
    }

    /** PLACEM_70: feeAmount < 2500. */
    boolean rule70FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_71: attempts < 4. */
    boolean rule71Attempts(Placement placement) {
        return placement.getAttempts() < 4;
    }

    /** PLACEM_72: amount >= 500. */
    boolean rule72Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PLACEM_73: term < 26. */
    boolean rule73Term(Placement placement) {
        return placement.getTerm() < 26;
    }

    /** PLACEM_74: ratePercent >= 1.62. */
    boolean rule74RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("1.62")) >= 0;
    }

    /** PLACEM_75: score > 4. */
    boolean rule75Score(Placement placement) {
        return placement.getScore() > 4;
    }

    /** PLACEM_76: limitAmount < 2500. */
    boolean rule76LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PLACEM_77: priority >= 21. */
    boolean rule77Priority(Placement placement) {
        return placement.getPriority() >= 21;
    }

    /** PLACEM_78: feeAmount > 10000. */
    boolean rule78FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PLACEM_79: attempts > 28. */
    boolean rule79Attempts(Placement placement) {
        return placement.getAttempts() > 28;
    }

    /** PLACEM_80: amount >= 2500. */
    boolean rule80Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PLACEM_81: term >= 21. */
    boolean rule81Term(Placement placement) {
        return placement.getTerm() >= 21;
    }

    /** PLACEM_82: ratePercent < 4.2. */
    boolean rule82RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("4.2")) < 0;
    }

    /** PLACEM_83: score >= 26. */
    boolean rule83Score(Placement placement) {
        return placement.getScore() >= 26;
    }

    /** PLACEM_84: limitAmount > 5000. */
    boolean rule84LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_85: priority >= 3. */
    boolean rule85Priority(Placement placement) {
        return placement.getPriority() >= 3;
    }

    /** PLACEM_86: feeAmount > 5000. */
    boolean rule86FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PLACEM_87: attempts < 6. */
    boolean rule87Attempts(Placement placement) {
        return placement.getAttempts() < 6;
    }

    /** PLACEM_88: amount < 5000. */
    boolean rule88Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PLACEM_89: term > 11. */
    boolean rule89Term(Placement placement) {
        return placement.getTerm() > 11;
    }

    /** PLACEM_90: ratePercent >= 20.93. */
    boolean rule90RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("20.93")) >= 0;
    }

    /** PLACEM_91: score < 15. */
    boolean rule91Score(Placement placement) {
        return placement.getScore() < 15;
    }

    /** PLACEM_92: limitAmount > 500. */
    boolean rule92LimitAmount(Placement placement) {
        return placement.getLimitAmount() != null && placement.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PLACEM_93: priority < 18. */
    boolean rule93Priority(Placement placement) {
        return placement.getPriority() < 18;
    }

    /** PLACEM_94: feeAmount > 250. */
    boolean rule94FeeAmount(Placement placement) {
        return placement.getFeeAmount() != null && placement.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PLACEM_95: attempts >= 27. */
    boolean rule95Attempts(Placement placement) {
        return placement.getAttempts() >= 27;
    }

    /** PLACEM_96: amount >= 10000. */
    boolean rule96Amount(Placement placement) {
        return placement.getAmount() != null && placement.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PLACEM_97: term > 31. */
    boolean rule97Term(Placement placement) {
        return placement.getTerm() > 31;
    }

    /** PLACEM_98: ratePercent < 13.36. */
    boolean rule98RatePercent(Placement placement) {
        return placement.getRatePercent() != null && placement.getRatePercent().compareTo(new BigDecimal("13.36")) < 0;
    }
}
