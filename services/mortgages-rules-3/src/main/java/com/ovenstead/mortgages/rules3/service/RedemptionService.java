package com.ovenstead.mortgages.rules3.service;

import com.ovenstead.mortgages.rules3.domain.Redemption;
import com.ovenstead.mortgages.rules3.repository.RedemptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Redemption. Thresholds agreed with the mortgages product owner. */
public class RedemptionService {

    private final RedemptionRepository repository;

    public RedemptionService(RedemptionRepository repository) {
        this.repository = repository;
    }

    public Redemption create(Redemption redemption) {
        List<String> problems = validate(redemption);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(redemption);
    }

    public List<String> validate(Redemption redemption) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2Score(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3Term(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4Amount(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5FeeAmount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Attempts(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7RatePercent(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8LimitAmount(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Priority(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Score(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11Term(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12Amount(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13FeeAmount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Attempts(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15RatePercent(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16LimitAmount(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Priority(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Score(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19Term(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20Amount(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21FeeAmount(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Attempts(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23RatePercent(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24LimitAmount(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Priority(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Score(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27Term(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28Amount(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29FeeAmount(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Attempts(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31RatePercent(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32LimitAmount(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Priority(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Score(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35Term(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36Amount(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37FeeAmount(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Attempts(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39RatePercent(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40LimitAmount(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Priority(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Score(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43Term(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44Amount(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45FeeAmount(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Attempts(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47RatePercent(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48LimitAmount(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Priority(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Score(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51Term(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52Amount(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53FeeAmount(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Attempts(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55RatePercent(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56LimitAmount(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Priority(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Score(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59Term(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60Amount(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61FeeAmount(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Attempts(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63RatePercent(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64LimitAmount(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Priority(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Score(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67Term(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68Amount(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69FeeAmount(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Attempts(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71RatePercent(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72LimitAmount(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Priority(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Score(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75Term(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76Amount(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77FeeAmount(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Attempts(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79RatePercent(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80LimitAmount(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Priority(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Score(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83Term(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84Amount(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85FeeAmount(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Attempts(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87RatePercent(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88LimitAmount(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Priority(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Score(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91Term(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92Amount(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93FeeAmount(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Attempts(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95RatePercent(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96LimitAmount(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Priority(redemption)) {
            problems.add("REDEMP_97");
        }
        if (rule98Score(redemption)) {
            problems.add("REDEMP_98");
        }
        return problems;
    }

    /** REDEMP_01: priority >= 36. */
    boolean rule1Priority(Redemption redemption) {
        return redemption.getPriority() >= 36;
    }

    /** REDEMP_02: score < 35. */
    boolean rule2Score(Redemption redemption) {
        return redemption.getScore() < 35;
    }

    /** REDEMP_03: term < 31. */
    boolean rule3Term(Redemption redemption) {
        return redemption.getTerm() < 31;
    }

    /** REDEMP_04: amount >= 250. */
    boolean rule4Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_05: feeAmount > 10000. */
    boolean rule5FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_06: attempts < 27. */
    boolean rule6Attempts(Redemption redemption) {
        return redemption.getAttempts() < 27;
    }

    /** REDEMP_07: ratePercent > 21.57. */
    boolean rule7RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.57")) > 0;
    }

    /** REDEMP_08: limitAmount > 1000. */
    boolean rule8LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_09: priority >= 4. */
    boolean rule9Priority(Redemption redemption) {
        return redemption.getPriority() >= 4;
    }

    /** REDEMP_10: score >= 36. */
    boolean rule10Score(Redemption redemption) {
        return redemption.getScore() >= 36;
    }

    /** REDEMP_11: term >= 22. */
    boolean rule11Term(Redemption redemption) {
        return redemption.getTerm() >= 22;
    }

    /** REDEMP_12: amount < 2500. */
    boolean rule12Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_13: feeAmount > 25000. */
    boolean rule13FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_14: attempts > 21. */
    boolean rule14Attempts(Redemption redemption) {
        return redemption.getAttempts() > 21;
    }

    /** REDEMP_15: ratePercent < 7.42. */
    boolean rule15RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("7.42")) < 0;
    }

    /** REDEMP_16: limitAmount < 250. */
    boolean rule16LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_17: priority > 4. */
    boolean rule17Priority(Redemption redemption) {
        return redemption.getPriority() > 4;
    }

    /** REDEMP_18: score > 40. */
    boolean rule18Score(Redemption redemption) {
        return redemption.getScore() > 40;
    }

    /** REDEMP_19: term > 9. */
    boolean rule19Term(Redemption redemption) {
        return redemption.getTerm() > 9;
    }

    /** REDEMP_20: amount >= 2500. */
    boolean rule20Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_21: feeAmount < 5000. */
    boolean rule21FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_22: attempts < 31. */
    boolean rule22Attempts(Redemption redemption) {
        return redemption.getAttempts() < 31;
    }

    /** REDEMP_23: ratePercent >= 5.3. */
    boolean rule23RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.3")) >= 0;
    }

    /** REDEMP_24: limitAmount > 1000. */
    boolean rule24LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_25: priority >= 18. */
    boolean rule25Priority(Redemption redemption) {
        return redemption.getPriority() >= 18;
    }

    /** REDEMP_26: score >= 31. */
    boolean rule26Score(Redemption redemption) {
        return redemption.getScore() >= 31;
    }

    /** REDEMP_27: term > 17. */
    boolean rule27Term(Redemption redemption) {
        return redemption.getTerm() > 17;
    }

    /** REDEMP_28: amount >= 250. */
    boolean rule28Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_29: feeAmount < 250. */
    boolean rule29FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_30: attempts > 40. */
    boolean rule30Attempts(Redemption redemption) {
        return redemption.getAttempts() > 40;
    }

    /** REDEMP_31: ratePercent > 5.42. */
    boolean rule31RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.42")) > 0;
    }

    /** REDEMP_32: limitAmount < 1000. */
    boolean rule32LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_33: priority > 22. */
    boolean rule33Priority(Redemption redemption) {
        return redemption.getPriority() > 22;
    }

    /** REDEMP_34: score < 37. */
    boolean rule34Score(Redemption redemption) {
        return redemption.getScore() < 37;
    }

    /** REDEMP_35: term < 10. */
    boolean rule35Term(Redemption redemption) {
        return redemption.getTerm() < 10;
    }

    /** REDEMP_36: amount > 500. */
    boolean rule36Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_37: feeAmount > 5000. */
    boolean rule37FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_38: attempts >= 17. */
    boolean rule38Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 17;
    }

    /** REDEMP_39: ratePercent < 4.09. */
    boolean rule39RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.09")) < 0;
    }

    /** REDEMP_40: limitAmount >= 250. */
    boolean rule40LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_41: priority >= 3. */
    boolean rule41Priority(Redemption redemption) {
        return redemption.getPriority() >= 3;
    }

    /** REDEMP_42: score >= 27. */
    boolean rule42Score(Redemption redemption) {
        return redemption.getScore() >= 27;
    }

    /** REDEMP_43: term < 26. */
    boolean rule43Term(Redemption redemption) {
        return redemption.getTerm() < 26;
    }

    /** REDEMP_44: amount > 2500. */
    boolean rule44Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_45: feeAmount >= 5000. */
    boolean rule45FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_46: attempts > 13. */
    boolean rule46Attempts(Redemption redemption) {
        return redemption.getAttempts() > 13;
    }

    /** REDEMP_47: ratePercent >= 5.16. */
    boolean rule47RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.16")) >= 0;
    }

    /** REDEMP_48: limitAmount >= 1000. */
    boolean rule48LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_49: priority > 29. */
    boolean rule49Priority(Redemption redemption) {
        return redemption.getPriority() > 29;
    }

    /** REDEMP_50: score >= 28. */
    boolean rule50Score(Redemption redemption) {
        return redemption.getScore() >= 28;
    }

    /** REDEMP_51: term > 23. */
    boolean rule51Term(Redemption redemption) {
        return redemption.getTerm() > 23;
    }

    /** REDEMP_52: amount > 25000. */
    boolean rule52Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_53: feeAmount >= 1000. */
    boolean rule53FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_54: attempts >= 3. */
    boolean rule54Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 3;
    }

    /** REDEMP_55: ratePercent < 1.18. */
    boolean rule55RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("1.18")) < 0;
    }

    /** REDEMP_56: limitAmount >= 500. */
    boolean rule56LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_57: priority >= 35. */
    boolean rule57Priority(Redemption redemption) {
        return redemption.getPriority() >= 35;
    }

    /** REDEMP_58: score < 34. */
    boolean rule58Score(Redemption redemption) {
        return redemption.getScore() < 34;
    }

    /** REDEMP_59: term > 30. */
    boolean rule59Term(Redemption redemption) {
        return redemption.getTerm() > 30;
    }

    /** REDEMP_60: amount > 10000. */
    boolean rule60Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_61: feeAmount >= 10000. */
    boolean rule61FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_62: attempts < 19. */
    boolean rule62Attempts(Redemption redemption) {
        return redemption.getAttempts() < 19;
    }

    /** REDEMP_63: ratePercent > 13.03. */
    boolean rule63RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("13.03")) > 0;
    }

    /** REDEMP_64: limitAmount >= 10000. */
    boolean rule64LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_65: priority >= 35. */
    boolean rule65Priority(Redemption redemption) {
        return redemption.getPriority() >= 35;
    }

    /** REDEMP_66: score > 32. */
    boolean rule66Score(Redemption redemption) {
        return redemption.getScore() > 32;
    }

    /** REDEMP_67: term < 34. */
    boolean rule67Term(Redemption redemption) {
        return redemption.getTerm() < 34;
    }

    /** REDEMP_68: amount < 5000. */
    boolean rule68Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_69: feeAmount > 1000. */
    boolean rule69FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_70: attempts < 11. */
    boolean rule70Attempts(Redemption redemption) {
        return redemption.getAttempts() < 11;
    }

    /** REDEMP_71: ratePercent > 12.37. */
    boolean rule71RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("12.37")) > 0;
    }

    /** REDEMP_72: limitAmount > 500. */
    boolean rule72LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_73: priority >= 38. */
    boolean rule73Priority(Redemption redemption) {
        return redemption.getPriority() >= 38;
    }

    /** REDEMP_74: score < 22. */
    boolean rule74Score(Redemption redemption) {
        return redemption.getScore() < 22;
    }

    /** REDEMP_75: term > 27. */
    boolean rule75Term(Redemption redemption) {
        return redemption.getTerm() > 27;
    }

    /** REDEMP_76: amount < 250. */
    boolean rule76Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_77: feeAmount > 25000. */
    boolean rule77FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_78: attempts < 40. */
    boolean rule78Attempts(Redemption redemption) {
        return redemption.getAttempts() < 40;
    }

    /** REDEMP_79: ratePercent > 3.08. */
    boolean rule79RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.08")) > 0;
    }

    /** REDEMP_80: limitAmount >= 5000. */
    boolean rule80LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_81: priority >= 38. */
    boolean rule81Priority(Redemption redemption) {
        return redemption.getPriority() >= 38;
    }

    /** REDEMP_82: score < 20. */
    boolean rule82Score(Redemption redemption) {
        return redemption.getScore() < 20;
    }

    /** REDEMP_83: term < 8. */
    boolean rule83Term(Redemption redemption) {
        return redemption.getTerm() < 8;
    }

    /** REDEMP_84: amount < 500. */
    boolean rule84Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_85: feeAmount < 10000. */
    boolean rule85FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_86: attempts > 35. */
    boolean rule86Attempts(Redemption redemption) {
        return redemption.getAttempts() > 35;
    }

    /** REDEMP_87: ratePercent >= 8.3. */
    boolean rule87RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.3")) >= 0;
    }

    /** REDEMP_88: limitAmount >= 2500. */
    boolean rule88LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_89: priority > 19. */
    boolean rule89Priority(Redemption redemption) {
        return redemption.getPriority() > 19;
    }

    /** REDEMP_90: score > 26. */
    boolean rule90Score(Redemption redemption) {
        return redemption.getScore() > 26;
    }

    /** REDEMP_91: term >= 19. */
    boolean rule91Term(Redemption redemption) {
        return redemption.getTerm() >= 19;
    }

    /** REDEMP_92: amount >= 5000. */
    boolean rule92Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_93: feeAmount > 25000. */
    boolean rule93FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_94: attempts > 35. */
    boolean rule94Attempts(Redemption redemption) {
        return redemption.getAttempts() > 35;
    }

    /** REDEMP_95: ratePercent >= 20.32. */
    boolean rule95RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("20.32")) >= 0;
    }

    /** REDEMP_96: limitAmount >= 2500. */
    boolean rule96LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_97: priority > 36. */
    boolean rule97Priority(Redemption redemption) {
        return redemption.getPriority() > 36;
    }

    /** REDEMP_98: score > 33. */
    boolean rule98Score(Redemption redemption) {
        return redemption.getScore() > 33;
    }
}
