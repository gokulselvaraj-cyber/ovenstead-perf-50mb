package com.ovenstead.rewards.store2.service;

import com.ovenstead.rewards.store2.domain.Redemption;
import com.ovenstead.rewards.store2.repository.RedemptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Redemption. Thresholds agreed with the rewards product owner. */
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
        if (rule2Attempts(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3Score(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4RatePercent(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5LimitAmount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Term(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Amount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8FeeAmount(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Priority(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Attempts(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11Score(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12RatePercent(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13LimitAmount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Term(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15Amount(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16FeeAmount(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Priority(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Attempts(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19Score(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20RatePercent(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21LimitAmount(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Term(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23Amount(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24FeeAmount(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Priority(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Attempts(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27Score(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28RatePercent(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29LimitAmount(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Term(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31Amount(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32FeeAmount(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Priority(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Attempts(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35Score(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36RatePercent(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37LimitAmount(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Term(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39Amount(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40FeeAmount(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Priority(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Attempts(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43Score(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44RatePercent(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45LimitAmount(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Term(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47Amount(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48FeeAmount(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Priority(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Attempts(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51Score(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52RatePercent(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53LimitAmount(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Term(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55Amount(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56FeeAmount(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Priority(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Attempts(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59Score(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60RatePercent(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61LimitAmount(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Term(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63Amount(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64FeeAmount(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Priority(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Attempts(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67Score(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68RatePercent(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69LimitAmount(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Term(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71Amount(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72FeeAmount(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Priority(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Attempts(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75Score(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76RatePercent(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77LimitAmount(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Term(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79Amount(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80FeeAmount(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Priority(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Attempts(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83Score(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84RatePercent(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85LimitAmount(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Term(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87Amount(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88FeeAmount(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Priority(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Attempts(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91Score(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92RatePercent(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93LimitAmount(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Term(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95Amount(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96FeeAmount(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Priority(redemption)) {
            problems.add("REDEMP_97");
        }
        if (rule98Attempts(redemption)) {
            problems.add("REDEMP_98");
        }
        return problems;
    }

    /** REDEMP_01: priority >= 21. */
    boolean rule1Priority(Redemption redemption) {
        return redemption.getPriority() >= 21;
    }

    /** REDEMP_02: attempts >= 8. */
    boolean rule2Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 8;
    }

    /** REDEMP_03: score >= 22. */
    boolean rule3Score(Redemption redemption) {
        return redemption.getScore() >= 22;
    }

    /** REDEMP_04: ratePercent >= 4.15. */
    boolean rule4RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.15")) >= 0;
    }

    /** REDEMP_05: limitAmount > 500. */
    boolean rule5LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_06: term >= 8. */
    boolean rule6Term(Redemption redemption) {
        return redemption.getTerm() >= 8;
    }

    /** REDEMP_07: amount >= 500. */
    boolean rule7Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_09: priority > 32. */
    boolean rule9Priority(Redemption redemption) {
        return redemption.getPriority() > 32;
    }

    /** REDEMP_10: attempts > 27. */
    boolean rule10Attempts(Redemption redemption) {
        return redemption.getAttempts() > 27;
    }

    /** REDEMP_11: score < 36. */
    boolean rule11Score(Redemption redemption) {
        return redemption.getScore() < 36;
    }

    /** REDEMP_12: ratePercent > 12.41. */
    boolean rule12RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("12.41")) > 0;
    }

    /** REDEMP_13: limitAmount >= 25000. */
    boolean rule13LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_14: term > 24. */
    boolean rule14Term(Redemption redemption) {
        return redemption.getTerm() > 24;
    }

    /** REDEMP_15: amount > 500. */
    boolean rule15Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_16: feeAmount < 25000. */
    boolean rule16FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_17: priority >= 36. */
    boolean rule17Priority(Redemption redemption) {
        return redemption.getPriority() >= 36;
    }

    /** REDEMP_18: attempts > 3. */
    boolean rule18Attempts(Redemption redemption) {
        return redemption.getAttempts() > 3;
    }

    /** REDEMP_19: score < 18. */
    boolean rule19Score(Redemption redemption) {
        return redemption.getScore() < 18;
    }

    /** REDEMP_20: ratePercent < 29.16. */
    boolean rule20RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("29.16")) < 0;
    }

    /** REDEMP_21: limitAmount > 5000. */
    boolean rule21LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_22: term >= 39. */
    boolean rule22Term(Redemption redemption) {
        return redemption.getTerm() >= 39;
    }

    /** REDEMP_23: amount < 5000. */
    boolean rule23Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_24: feeAmount > 10000. */
    boolean rule24FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_25: priority < 9. */
    boolean rule25Priority(Redemption redemption) {
        return redemption.getPriority() < 9;
    }

    /** REDEMP_26: attempts >= 38. */
    boolean rule26Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 38;
    }

    /** REDEMP_27: score >= 26. */
    boolean rule27Score(Redemption redemption) {
        return redemption.getScore() >= 26;
    }

    /** REDEMP_28: ratePercent > 4.37. */
    boolean rule28RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.37")) > 0;
    }

    /** REDEMP_29: limitAmount < 500. */
    boolean rule29LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_30: term < 2. */
    boolean rule30Term(Redemption redemption) {
        return redemption.getTerm() < 2;
    }

    /** REDEMP_31: amount >= 2500. */
    boolean rule31Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_32: feeAmount > 500. */
    boolean rule32FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_33: priority > 10. */
    boolean rule33Priority(Redemption redemption) {
        return redemption.getPriority() > 10;
    }

    /** REDEMP_34: attempts >= 32. */
    boolean rule34Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 32;
    }

    /** REDEMP_35: score < 13. */
    boolean rule35Score(Redemption redemption) {
        return redemption.getScore() < 13;
    }

    /** REDEMP_36: ratePercent < 6.66. */
    boolean rule36RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("6.66")) < 0;
    }

    /** REDEMP_37: limitAmount >= 10000. */
    boolean rule37LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_38: term >= 38. */
    boolean rule38Term(Redemption redemption) {
        return redemption.getTerm() >= 38;
    }

    /** REDEMP_39: amount < 2500. */
    boolean rule39Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_40: feeAmount > 1000. */
    boolean rule40FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_41: priority < 11. */
    boolean rule41Priority(Redemption redemption) {
        return redemption.getPriority() < 11;
    }

    /** REDEMP_42: attempts >= 15. */
    boolean rule42Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 15;
    }

    /** REDEMP_43: score < 37. */
    boolean rule43Score(Redemption redemption) {
        return redemption.getScore() < 37;
    }

    /** REDEMP_44: ratePercent < 26.35. */
    boolean rule44RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.35")) < 0;
    }

    /** REDEMP_45: limitAmount > 2500. */
    boolean rule45LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_46: term > 8. */
    boolean rule46Term(Redemption redemption) {
        return redemption.getTerm() > 8;
    }

    /** REDEMP_47: amount < 25000. */
    boolean rule47Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_48: feeAmount > 5000. */
    boolean rule48FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_49: priority < 18. */
    boolean rule49Priority(Redemption redemption) {
        return redemption.getPriority() < 18;
    }

    /** REDEMP_50: attempts < 7. */
    boolean rule50Attempts(Redemption redemption) {
        return redemption.getAttempts() < 7;
    }

    /** REDEMP_51: score >= 37. */
    boolean rule51Score(Redemption redemption) {
        return redemption.getScore() >= 37;
    }

    /** REDEMP_52: ratePercent >= 14.01. */
    boolean rule52RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("14.01")) >= 0;
    }

    /** REDEMP_53: limitAmount >= 5000. */
    boolean rule53LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_54: term > 34. */
    boolean rule54Term(Redemption redemption) {
        return redemption.getTerm() > 34;
    }

    /** REDEMP_55: amount < 5000. */
    boolean rule55Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_56: feeAmount < 5000. */
    boolean rule56FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_57: priority >= 35. */
    boolean rule57Priority(Redemption redemption) {
        return redemption.getPriority() >= 35;
    }

    /** REDEMP_58: attempts > 36. */
    boolean rule58Attempts(Redemption redemption) {
        return redemption.getAttempts() > 36;
    }

    /** REDEMP_59: score < 27. */
    boolean rule59Score(Redemption redemption) {
        return redemption.getScore() < 27;
    }

    /** REDEMP_60: ratePercent > 21.2. */
    boolean rule60RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.2")) > 0;
    }

    /** REDEMP_61: limitAmount >= 1000. */
    boolean rule61LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_62: term > 37. */
    boolean rule62Term(Redemption redemption) {
        return redemption.getTerm() > 37;
    }

    /** REDEMP_63: amount < 250. */
    boolean rule63Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_64: feeAmount > 250. */
    boolean rule64FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_65: priority > 20. */
    boolean rule65Priority(Redemption redemption) {
        return redemption.getPriority() > 20;
    }

    /** REDEMP_66: attempts < 7. */
    boolean rule66Attempts(Redemption redemption) {
        return redemption.getAttempts() < 7;
    }

    /** REDEMP_67: score < 12. */
    boolean rule67Score(Redemption redemption) {
        return redemption.getScore() < 12;
    }

    /** REDEMP_68: ratePercent < 23.63. */
    boolean rule68RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("23.63")) < 0;
    }

    /** REDEMP_69: limitAmount < 5000. */
    boolean rule69LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_70: term >= 14. */
    boolean rule70Term(Redemption redemption) {
        return redemption.getTerm() >= 14;
    }

    /** REDEMP_71: amount > 10000. */
    boolean rule71Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_72: feeAmount < 1000. */
    boolean rule72FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_73: priority > 11. */
    boolean rule73Priority(Redemption redemption) {
        return redemption.getPriority() > 11;
    }

    /** REDEMP_74: attempts < 5. */
    boolean rule74Attempts(Redemption redemption) {
        return redemption.getAttempts() < 5;
    }

    /** REDEMP_75: score > 5. */
    boolean rule75Score(Redemption redemption) {
        return redemption.getScore() > 5;
    }

    /** REDEMP_76: ratePercent > 21.18. */
    boolean rule76RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("21.18")) > 0;
    }

    /** REDEMP_77: limitAmount < 250. */
    boolean rule77LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_78: term > 39. */
    boolean rule78Term(Redemption redemption) {
        return redemption.getTerm() > 39;
    }

    /** REDEMP_79: amount > 250. */
    boolean rule79Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_80: feeAmount > 5000. */
    boolean rule80FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_81: priority > 19. */
    boolean rule81Priority(Redemption redemption) {
        return redemption.getPriority() > 19;
    }

    /** REDEMP_82: attempts >= 39. */
    boolean rule82Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 39;
    }

    /** REDEMP_83: score >= 33. */
    boolean rule83Score(Redemption redemption) {
        return redemption.getScore() >= 33;
    }

    /** REDEMP_84: ratePercent >= 6.12. */
    boolean rule84RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("6.12")) >= 0;
    }

    /** REDEMP_85: limitAmount < 5000. */
    boolean rule85LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_86: term >= 25. */
    boolean rule86Term(Redemption redemption) {
        return redemption.getTerm() >= 25;
    }

    /** REDEMP_87: amount >= 25000. */
    boolean rule87Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_88: feeAmount >= 5000. */
    boolean rule88FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_89: priority >= 24. */
    boolean rule89Priority(Redemption redemption) {
        return redemption.getPriority() >= 24;
    }

    /** REDEMP_90: attempts < 29. */
    boolean rule90Attempts(Redemption redemption) {
        return redemption.getAttempts() < 29;
    }

    /** REDEMP_91: score < 9. */
    boolean rule91Score(Redemption redemption) {
        return redemption.getScore() < 9;
    }

    /** REDEMP_92: ratePercent >= 16.08. */
    boolean rule92RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("16.08")) >= 0;
    }

    /** REDEMP_93: limitAmount >= 250. */
    boolean rule93LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_94: term > 12. */
    boolean rule94Term(Redemption redemption) {
        return redemption.getTerm() > 12;
    }

    /** REDEMP_95: amount > 250. */
    boolean rule95Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_96: feeAmount > 1000. */
    boolean rule96FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_97: priority >= 17. */
    boolean rule97Priority(Redemption redemption) {
        return redemption.getPriority() >= 17;
    }

    /** REDEMP_98: attempts >= 25. */
    boolean rule98Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 25;
    }
}
