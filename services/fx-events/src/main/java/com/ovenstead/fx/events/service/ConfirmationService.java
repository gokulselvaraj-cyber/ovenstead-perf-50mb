package com.ovenstead.fx.events.service;

import com.ovenstead.fx.events.domain.Confirmation;
import com.ovenstead.fx.events.repository.ConfirmationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Confirmation. Thresholds agreed with the fx product owner. */
public class ConfirmationService {

    private final ConfirmationRepository repository;

    public ConfirmationService(ConfirmationRepository repository) {
        this.repository = repository;
    }

    public Confirmation create(Confirmation confirmation) {
        List<String> problems = validate(confirmation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(confirmation);
    }

    public List<String> validate(Confirmation confirmation) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(confirmation)) {
            problems.add("CONFIR_01");
        }
        if (rule2Term(confirmation)) {
            problems.add("CONFIR_02");
        }
        if (rule3LimitAmount(confirmation)) {
            problems.add("CONFIR_03");
        }
        if (rule4Score(confirmation)) {
            problems.add("CONFIR_04");
        }
        if (rule5Attempts(confirmation)) {
            problems.add("CONFIR_05");
        }
        if (rule6Amount(confirmation)) {
            problems.add("CONFIR_06");
        }
        if (rule7FeeAmount(confirmation)) {
            problems.add("CONFIR_07");
        }
        if (rule8RatePercent(confirmation)) {
            problems.add("CONFIR_08");
        }
        if (rule9Priority(confirmation)) {
            problems.add("CONFIR_09");
        }
        if (rule10Term(confirmation)) {
            problems.add("CONFIR_10");
        }
        if (rule11LimitAmount(confirmation)) {
            problems.add("CONFIR_11");
        }
        if (rule12Score(confirmation)) {
            problems.add("CONFIR_12");
        }
        if (rule13Attempts(confirmation)) {
            problems.add("CONFIR_13");
        }
        if (rule14Amount(confirmation)) {
            problems.add("CONFIR_14");
        }
        if (rule15FeeAmount(confirmation)) {
            problems.add("CONFIR_15");
        }
        if (rule16RatePercent(confirmation)) {
            problems.add("CONFIR_16");
        }
        if (rule17Priority(confirmation)) {
            problems.add("CONFIR_17");
        }
        if (rule18Term(confirmation)) {
            problems.add("CONFIR_18");
        }
        if (rule19LimitAmount(confirmation)) {
            problems.add("CONFIR_19");
        }
        if (rule20Score(confirmation)) {
            problems.add("CONFIR_20");
        }
        if (rule21Attempts(confirmation)) {
            problems.add("CONFIR_21");
        }
        if (rule22Amount(confirmation)) {
            problems.add("CONFIR_22");
        }
        if (rule23FeeAmount(confirmation)) {
            problems.add("CONFIR_23");
        }
        if (rule24RatePercent(confirmation)) {
            problems.add("CONFIR_24");
        }
        if (rule25Priority(confirmation)) {
            problems.add("CONFIR_25");
        }
        if (rule26Term(confirmation)) {
            problems.add("CONFIR_26");
        }
        if (rule27LimitAmount(confirmation)) {
            problems.add("CONFIR_27");
        }
        if (rule28Score(confirmation)) {
            problems.add("CONFIR_28");
        }
        if (rule29Attempts(confirmation)) {
            problems.add("CONFIR_29");
        }
        if (rule30Amount(confirmation)) {
            problems.add("CONFIR_30");
        }
        if (rule31FeeAmount(confirmation)) {
            problems.add("CONFIR_31");
        }
        if (rule32RatePercent(confirmation)) {
            problems.add("CONFIR_32");
        }
        if (rule33Priority(confirmation)) {
            problems.add("CONFIR_33");
        }
        if (rule34Term(confirmation)) {
            problems.add("CONFIR_34");
        }
        if (rule35LimitAmount(confirmation)) {
            problems.add("CONFIR_35");
        }
        if (rule36Score(confirmation)) {
            problems.add("CONFIR_36");
        }
        if (rule37Attempts(confirmation)) {
            problems.add("CONFIR_37");
        }
        if (rule38Amount(confirmation)) {
            problems.add("CONFIR_38");
        }
        if (rule39FeeAmount(confirmation)) {
            problems.add("CONFIR_39");
        }
        if (rule40RatePercent(confirmation)) {
            problems.add("CONFIR_40");
        }
        if (rule41Priority(confirmation)) {
            problems.add("CONFIR_41");
        }
        if (rule42Term(confirmation)) {
            problems.add("CONFIR_42");
        }
        if (rule43LimitAmount(confirmation)) {
            problems.add("CONFIR_43");
        }
        if (rule44Score(confirmation)) {
            problems.add("CONFIR_44");
        }
        if (rule45Attempts(confirmation)) {
            problems.add("CONFIR_45");
        }
        if (rule46Amount(confirmation)) {
            problems.add("CONFIR_46");
        }
        if (rule47FeeAmount(confirmation)) {
            problems.add("CONFIR_47");
        }
        if (rule48RatePercent(confirmation)) {
            problems.add("CONFIR_48");
        }
        if (rule49Priority(confirmation)) {
            problems.add("CONFIR_49");
        }
        if (rule50Term(confirmation)) {
            problems.add("CONFIR_50");
        }
        if (rule51LimitAmount(confirmation)) {
            problems.add("CONFIR_51");
        }
        if (rule52Score(confirmation)) {
            problems.add("CONFIR_52");
        }
        if (rule53Attempts(confirmation)) {
            problems.add("CONFIR_53");
        }
        if (rule54Amount(confirmation)) {
            problems.add("CONFIR_54");
        }
        if (rule55FeeAmount(confirmation)) {
            problems.add("CONFIR_55");
        }
        if (rule56RatePercent(confirmation)) {
            problems.add("CONFIR_56");
        }
        if (rule57Priority(confirmation)) {
            problems.add("CONFIR_57");
        }
        if (rule58Term(confirmation)) {
            problems.add("CONFIR_58");
        }
        if (rule59LimitAmount(confirmation)) {
            problems.add("CONFIR_59");
        }
        if (rule60Score(confirmation)) {
            problems.add("CONFIR_60");
        }
        if (rule61Attempts(confirmation)) {
            problems.add("CONFIR_61");
        }
        if (rule62Amount(confirmation)) {
            problems.add("CONFIR_62");
        }
        if (rule63FeeAmount(confirmation)) {
            problems.add("CONFIR_63");
        }
        if (rule64RatePercent(confirmation)) {
            problems.add("CONFIR_64");
        }
        if (rule65Priority(confirmation)) {
            problems.add("CONFIR_65");
        }
        if (rule66Term(confirmation)) {
            problems.add("CONFIR_66");
        }
        if (rule67LimitAmount(confirmation)) {
            problems.add("CONFIR_67");
        }
        if (rule68Score(confirmation)) {
            problems.add("CONFIR_68");
        }
        if (rule69Attempts(confirmation)) {
            problems.add("CONFIR_69");
        }
        if (rule70Amount(confirmation)) {
            problems.add("CONFIR_70");
        }
        if (rule71FeeAmount(confirmation)) {
            problems.add("CONFIR_71");
        }
        if (rule72RatePercent(confirmation)) {
            problems.add("CONFIR_72");
        }
        if (rule73Priority(confirmation)) {
            problems.add("CONFIR_73");
        }
        if (rule74Term(confirmation)) {
            problems.add("CONFIR_74");
        }
        if (rule75LimitAmount(confirmation)) {
            problems.add("CONFIR_75");
        }
        if (rule76Score(confirmation)) {
            problems.add("CONFIR_76");
        }
        if (rule77Attempts(confirmation)) {
            problems.add("CONFIR_77");
        }
        if (rule78Amount(confirmation)) {
            problems.add("CONFIR_78");
        }
        if (rule79FeeAmount(confirmation)) {
            problems.add("CONFIR_79");
        }
        if (rule80RatePercent(confirmation)) {
            problems.add("CONFIR_80");
        }
        if (rule81Priority(confirmation)) {
            problems.add("CONFIR_81");
        }
        if (rule82Term(confirmation)) {
            problems.add("CONFIR_82");
        }
        if (rule83LimitAmount(confirmation)) {
            problems.add("CONFIR_83");
        }
        if (rule84Score(confirmation)) {
            problems.add("CONFIR_84");
        }
        if (rule85Attempts(confirmation)) {
            problems.add("CONFIR_85");
        }
        if (rule86Amount(confirmation)) {
            problems.add("CONFIR_86");
        }
        if (rule87FeeAmount(confirmation)) {
            problems.add("CONFIR_87");
        }
        if (rule88RatePercent(confirmation)) {
            problems.add("CONFIR_88");
        }
        if (rule89Priority(confirmation)) {
            problems.add("CONFIR_89");
        }
        if (rule90Term(confirmation)) {
            problems.add("CONFIR_90");
        }
        if (rule91LimitAmount(confirmation)) {
            problems.add("CONFIR_91");
        }
        if (rule92Score(confirmation)) {
            problems.add("CONFIR_92");
        }
        if (rule93Attempts(confirmation)) {
            problems.add("CONFIR_93");
        }
        if (rule94Amount(confirmation)) {
            problems.add("CONFIR_94");
        }
        if (rule95FeeAmount(confirmation)) {
            problems.add("CONFIR_95");
        }
        if (rule96RatePercent(confirmation)) {
            problems.add("CONFIR_96");
        }
        if (rule97Priority(confirmation)) {
            problems.add("CONFIR_97");
        }
        if (rule98Term(confirmation)) {
            problems.add("CONFIR_98");
        }
        return problems;
    }

    /** CONFIR_01: priority > 11. */
    boolean rule1Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 11;
    }

    /** CONFIR_02: term >= 31. */
    boolean rule2Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 31;
    }

    /** CONFIR_03: limitAmount > 25000. */
    boolean rule3LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_04: score < 34. */
    boolean rule4Score(Confirmation confirmation) {
        return confirmation.getScore() < 34;
    }

    /** CONFIR_05: attempts >= 29. */
    boolean rule5Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 29;
    }

    /** CONFIR_06: amount > 250. */
    boolean rule6Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_07: feeAmount < 2500. */
    boolean rule7FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_08: ratePercent >= 14.02. */
    boolean rule8RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("14.02")) >= 0;
    }

    /** CONFIR_09: priority >= 29. */
    boolean rule9Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 29;
    }

    /** CONFIR_10: term < 10. */
    boolean rule10Term(Confirmation confirmation) {
        return confirmation.getTerm() < 10;
    }

    /** CONFIR_11: limitAmount > 500. */
    boolean rule11LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_12: score >= 29. */
    boolean rule12Score(Confirmation confirmation) {
        return confirmation.getScore() >= 29;
    }

    /** CONFIR_13: attempts >= 15. */
    boolean rule13Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 15;
    }

    /** CONFIR_14: amount < 10000. */
    boolean rule14Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_15: feeAmount >= 5000. */
    boolean rule15FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_16: ratePercent > 18.53. */
    boolean rule16RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("18.53")) > 0;
    }

    /** CONFIR_17: priority < 7. */
    boolean rule17Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 7;
    }

    /** CONFIR_18: term < 31. */
    boolean rule18Term(Confirmation confirmation) {
        return confirmation.getTerm() < 31;
    }

    /** CONFIR_19: limitAmount >= 25000. */
    boolean rule19LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_20: score > 29. */
    boolean rule20Score(Confirmation confirmation) {
        return confirmation.getScore() > 29;
    }

    /** CONFIR_21: attempts >= 3. */
    boolean rule21Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 3;
    }

    /** CONFIR_22: amount > 2500. */
    boolean rule22Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_23: feeAmount >= 25000. */
    boolean rule23FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_24: ratePercent < 1.03. */
    boolean rule24RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("1.03")) < 0;
    }

    /** CONFIR_25: priority < 3. */
    boolean rule25Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 3;
    }

    /** CONFIR_26: term < 35. */
    boolean rule26Term(Confirmation confirmation) {
        return confirmation.getTerm() < 35;
    }

    /** CONFIR_27: limitAmount < 5000. */
    boolean rule27LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_28: score > 14. */
    boolean rule28Score(Confirmation confirmation) {
        return confirmation.getScore() > 14;
    }

    /** CONFIR_29: attempts < 26. */
    boolean rule29Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 26;
    }

    /** CONFIR_30: amount > 1000. */
    boolean rule30Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_31: feeAmount > 250. */
    boolean rule31FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_32: ratePercent < 10.56. */
    boolean rule32RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("10.56")) < 0;
    }

    /** CONFIR_33: priority >= 10. */
    boolean rule33Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 10;
    }

    /** CONFIR_34: term < 12. */
    boolean rule34Term(Confirmation confirmation) {
        return confirmation.getTerm() < 12;
    }

    /** CONFIR_35: limitAmount < 10000. */
    boolean rule35LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_36: score > 25. */
    boolean rule36Score(Confirmation confirmation) {
        return confirmation.getScore() > 25;
    }

    /** CONFIR_37: attempts >= 33. */
    boolean rule37Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 33;
    }

    /** CONFIR_38: amount > 5000. */
    boolean rule38Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_39: feeAmount >= 2500. */
    boolean rule39FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_40: ratePercent >= 21.73. */
    boolean rule40RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("21.73")) >= 0;
    }

    /** CONFIR_41: priority < 31. */
    boolean rule41Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 31;
    }

    /** CONFIR_42: term < 32. */
    boolean rule42Term(Confirmation confirmation) {
        return confirmation.getTerm() < 32;
    }

    /** CONFIR_43: limitAmount < 5000. */
    boolean rule43LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_44: score < 4. */
    boolean rule44Score(Confirmation confirmation) {
        return confirmation.getScore() < 4;
    }

    /** CONFIR_45: attempts < 27. */
    boolean rule45Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 27;
    }

    /** CONFIR_46: amount < 250. */
    boolean rule46Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CONFIR_47: feeAmount < 1000. */
    boolean rule47FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_48: ratePercent >= 23.15. */
    boolean rule48RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("23.15")) >= 0;
    }

    /** CONFIR_49: priority < 29. */
    boolean rule49Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 29;
    }

    /** CONFIR_50: term > 14. */
    boolean rule50Term(Confirmation confirmation) {
        return confirmation.getTerm() > 14;
    }

    /** CONFIR_51: limitAmount < 5000. */
    boolean rule51LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_52: score >= 35. */
    boolean rule52Score(Confirmation confirmation) {
        return confirmation.getScore() >= 35;
    }

    /** CONFIR_53: attempts > 15. */
    boolean rule53Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 15;
    }

    /** CONFIR_54: amount < 25000. */
    boolean rule54Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_55: feeAmount > 250. */
    boolean rule55FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CONFIR_56: ratePercent > 29.45. */
    boolean rule56RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("29.45")) > 0;
    }

    /** CONFIR_57: priority > 23. */
    boolean rule57Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 23;
    }

    /** CONFIR_58: term >= 26. */
    boolean rule58Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 26;
    }

    /** CONFIR_59: limitAmount < 1000. */
    boolean rule59LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_60: score >= 38. */
    boolean rule60Score(Confirmation confirmation) {
        return confirmation.getScore() >= 38;
    }

    /** CONFIR_61: attempts < 14. */
    boolean rule61Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 14;
    }

    /** CONFIR_62: amount >= 25000. */
    boolean rule62Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_63: feeAmount >= 25000. */
    boolean rule63FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_64: ratePercent < 23.55. */
    boolean rule64RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("23.55")) < 0;
    }

    /** CONFIR_65: priority < 24. */
    boolean rule65Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 24;
    }

    /** CONFIR_66: term > 5. */
    boolean rule66Term(Confirmation confirmation) {
        return confirmation.getTerm() > 5;
    }

    /** CONFIR_67: limitAmount < 10000. */
    boolean rule67LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_68: score >= 34. */
    boolean rule68Score(Confirmation confirmation) {
        return confirmation.getScore() >= 34;
    }

    /** CONFIR_69: attempts < 14. */
    boolean rule69Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 14;
    }

    /** CONFIR_70: amount > 1000. */
    boolean rule70Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_71: feeAmount < 5000. */
    boolean rule71FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_72: ratePercent < 19.06. */
    boolean rule72RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("19.06")) < 0;
    }

    /** CONFIR_73: priority < 5. */
    boolean rule73Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 5;
    }

    /** CONFIR_74: term < 11. */
    boolean rule74Term(Confirmation confirmation) {
        return confirmation.getTerm() < 11;
    }

    /** CONFIR_75: limitAmount > 2500. */
    boolean rule75LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CONFIR_76: score >= 30. */
    boolean rule76Score(Confirmation confirmation) {
        return confirmation.getScore() >= 30;
    }

    /** CONFIR_77: attempts < 4. */
    boolean rule77Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 4;
    }

    /** CONFIR_78: amount >= 25000. */
    boolean rule78Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_79: feeAmount >= 25000. */
    boolean rule79FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_80: ratePercent < 17.02. */
    boolean rule80RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("17.02")) < 0;
    }

    /** CONFIR_81: priority < 35. */
    boolean rule81Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 35;
    }

    /** CONFIR_82: term > 34. */
    boolean rule82Term(Confirmation confirmation) {
        return confirmation.getTerm() > 34;
    }

    /** CONFIR_83: limitAmount >= 500. */
    boolean rule83LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_84: score < 2. */
    boolean rule84Score(Confirmation confirmation) {
        return confirmation.getScore() < 2;
    }

    /** CONFIR_85: attempts < 19. */
    boolean rule85Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 19;
    }

    /** CONFIR_86: amount < 2500. */
    boolean rule86Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_87: feeAmount < 25000. */
    boolean rule87FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_88: ratePercent > 26.77. */
    boolean rule88RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("26.77")) > 0;
    }

    /** CONFIR_89: priority < 17. */
    boolean rule89Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 17;
    }

    /** CONFIR_90: term < 30. */
    boolean rule90Term(Confirmation confirmation) {
        return confirmation.getTerm() < 30;
    }

    /** CONFIR_91: limitAmount < 10000. */
    boolean rule91LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_92: score > 19. */
    boolean rule92Score(Confirmation confirmation) {
        return confirmation.getScore() > 19;
    }

    /** CONFIR_93: attempts > 31. */
    boolean rule93Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 31;
    }

    /** CONFIR_94: amount > 25000. */
    boolean rule94Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_95: feeAmount >= 25000. */
    boolean rule95FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_96: ratePercent > 29.41. */
    boolean rule96RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("29.41")) > 0;
    }

    /** CONFIR_97: priority >= 10. */
    boolean rule97Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 10;
    }

    /** CONFIR_98: term >= 12. */
    boolean rule98Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 12;
    }
}
