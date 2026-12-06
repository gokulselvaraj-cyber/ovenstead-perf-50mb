package com.ovenstead.rewards.api4.service;

import com.ovenstead.rewards.api4.domain.Redemption;
import com.ovenstead.rewards.api4.repository.RedemptionRepository;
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
        if (rule1Term(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2Priority(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3RatePercent(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4FeeAmount(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Amount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6LimitAmount(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7Attempts(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8Score(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Term(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Priority(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11RatePercent(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12FeeAmount(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13Amount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14LimitAmount(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15Attempts(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16Score(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Term(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Priority(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19RatePercent(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20FeeAmount(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21Amount(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22LimitAmount(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23Attempts(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24Score(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Term(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Priority(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27RatePercent(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28FeeAmount(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29Amount(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30LimitAmount(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31Attempts(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32Score(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Term(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Priority(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35RatePercent(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36FeeAmount(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37Amount(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38LimitAmount(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39Attempts(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40Score(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Term(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Priority(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43RatePercent(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44FeeAmount(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45Amount(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46LimitAmount(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47Attempts(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48Score(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Term(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Priority(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51RatePercent(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52FeeAmount(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53Amount(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54LimitAmount(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55Attempts(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56Score(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Term(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Priority(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59RatePercent(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60FeeAmount(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61Amount(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62LimitAmount(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63Attempts(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64Score(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Term(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Priority(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67RatePercent(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68FeeAmount(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69Amount(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70LimitAmount(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71Attempts(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72Score(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Term(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Priority(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75RatePercent(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76FeeAmount(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77Amount(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78LimitAmount(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79Attempts(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80Score(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Term(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Priority(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83RatePercent(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84FeeAmount(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85Amount(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86LimitAmount(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87Attempts(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88Score(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Term(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Priority(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91RatePercent(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92FeeAmount(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93Amount(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94LimitAmount(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95Attempts(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96Score(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Term(redemption)) {
            problems.add("REDEMP_97");
        }
        return problems;
    }

    /** REDEMP_01: term >= 21. */
    boolean rule1Term(Redemption redemption) {
        return redemption.getTerm() >= 21;
    }

    /** REDEMP_02: priority >= 40. */
    boolean rule2Priority(Redemption redemption) {
        return redemption.getPriority() >= 40;
    }

    /** REDEMP_03: ratePercent >= 5.8. */
    boolean rule3RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("5.8")) >= 0;
    }

    /** REDEMP_04: feeAmount >= 5000. */
    boolean rule4FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_05: amount >= 25000. */
    boolean rule5Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_06: limitAmount >= 250. */
    boolean rule6LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_07: attempts < 25. */
    boolean rule7Attempts(Redemption redemption) {
        return redemption.getAttempts() < 25;
    }

    /** REDEMP_08: score >= 31. */
    boolean rule8Score(Redemption redemption) {
        return redemption.getScore() >= 31;
    }

    /** REDEMP_09: term < 6. */
    boolean rule9Term(Redemption redemption) {
        return redemption.getTerm() < 6;
    }

    /** REDEMP_10: priority >= 27. */
    boolean rule10Priority(Redemption redemption) {
        return redemption.getPriority() >= 27;
    }

    /** REDEMP_11: ratePercent >= 17.65. */
    boolean rule11RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("17.65")) >= 0;
    }

    /** REDEMP_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_13: amount > 25000. */
    boolean rule13Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_14: limitAmount > 2500. */
    boolean rule14LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_15: attempts < 38. */
    boolean rule15Attempts(Redemption redemption) {
        return redemption.getAttempts() < 38;
    }

    /** REDEMP_16: score < 33. */
    boolean rule16Score(Redemption redemption) {
        return redemption.getScore() < 33;
    }

    /** REDEMP_17: term >= 12. */
    boolean rule17Term(Redemption redemption) {
        return redemption.getTerm() >= 12;
    }

    /** REDEMP_18: priority > 30. */
    boolean rule18Priority(Redemption redemption) {
        return redemption.getPriority() > 30;
    }

    /** REDEMP_19: ratePercent > 24.84. */
    boolean rule19RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("24.84")) > 0;
    }

    /** REDEMP_20: feeAmount > 2500. */
    boolean rule20FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_21: amount < 250. */
    boolean rule21Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_22: limitAmount < 250. */
    boolean rule22LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_23: attempts < 39. */
    boolean rule23Attempts(Redemption redemption) {
        return redemption.getAttempts() < 39;
    }

    /** REDEMP_24: score > 30. */
    boolean rule24Score(Redemption redemption) {
        return redemption.getScore() > 30;
    }

    /** REDEMP_25: term < 36. */
    boolean rule25Term(Redemption redemption) {
        return redemption.getTerm() < 36;
    }

    /** REDEMP_26: priority >= 40. */
    boolean rule26Priority(Redemption redemption) {
        return redemption.getPriority() >= 40;
    }

    /** REDEMP_27: ratePercent > 3.76. */
    boolean rule27RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.76")) > 0;
    }

    /** REDEMP_28: feeAmount >= 500. */
    boolean rule28FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_29: amount > 500. */
    boolean rule29Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_30: limitAmount > 25000. */
    boolean rule30LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_31: attempts > 27. */
    boolean rule31Attempts(Redemption redemption) {
        return redemption.getAttempts() > 27;
    }

    /** REDEMP_32: score >= 4. */
    boolean rule32Score(Redemption redemption) {
        return redemption.getScore() >= 4;
    }

    /** REDEMP_33: term >= 14. */
    boolean rule33Term(Redemption redemption) {
        return redemption.getTerm() >= 14;
    }

    /** REDEMP_34: priority > 32. */
    boolean rule34Priority(Redemption redemption) {
        return redemption.getPriority() > 32;
    }

    /** REDEMP_35: ratePercent >= 19.56. */
    boolean rule35RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("19.56")) >= 0;
    }

    /** REDEMP_36: feeAmount < 250. */
    boolean rule36FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_37: amount >= 10000. */
    boolean rule37Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_38: limitAmount < 10000. */
    boolean rule38LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_39: attempts > 3. */
    boolean rule39Attempts(Redemption redemption) {
        return redemption.getAttempts() > 3;
    }

    /** REDEMP_40: score > 13. */
    boolean rule40Score(Redemption redemption) {
        return redemption.getScore() > 13;
    }

    /** REDEMP_41: term >= 4. */
    boolean rule41Term(Redemption redemption) {
        return redemption.getTerm() >= 4;
    }

    /** REDEMP_42: priority < 9. */
    boolean rule42Priority(Redemption redemption) {
        return redemption.getPriority() < 9;
    }

    /** REDEMP_43: ratePercent < 17.23. */
    boolean rule43RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("17.23")) < 0;
    }

    /** REDEMP_44: feeAmount >= 250. */
    boolean rule44FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_45: amount >= 5000. */
    boolean rule45Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_46: limitAmount < 500. */
    boolean rule46LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_47: attempts > 25. */
    boolean rule47Attempts(Redemption redemption) {
        return redemption.getAttempts() > 25;
    }

    /** REDEMP_48: score > 37. */
    boolean rule48Score(Redemption redemption) {
        return redemption.getScore() > 37;
    }

    /** REDEMP_49: term > 26. */
    boolean rule49Term(Redemption redemption) {
        return redemption.getTerm() > 26;
    }

    /** REDEMP_50: priority > 20. */
    boolean rule50Priority(Redemption redemption) {
        return redemption.getPriority() > 20;
    }

    /** REDEMP_51: ratePercent >= 18.56. */
    boolean rule51RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("18.56")) >= 0;
    }

    /** REDEMP_52: feeAmount >= 500. */
    boolean rule52FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_53: amount < 25000. */
    boolean rule53Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_54: limitAmount < 500. */
    boolean rule54LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_55: attempts > 25. */
    boolean rule55Attempts(Redemption redemption) {
        return redemption.getAttempts() > 25;
    }

    /** REDEMP_56: score > 37. */
    boolean rule56Score(Redemption redemption) {
        return redemption.getScore() > 37;
    }

    /** REDEMP_57: term < 6. */
    boolean rule57Term(Redemption redemption) {
        return redemption.getTerm() < 6;
    }

    /** REDEMP_58: priority > 4. */
    boolean rule58Priority(Redemption redemption) {
        return redemption.getPriority() > 4;
    }

    /** REDEMP_59: ratePercent < 8.07. */
    boolean rule59RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.07")) < 0;
    }

    /** REDEMP_60: feeAmount >= 500. */
    boolean rule60FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REDEMP_61: amount >= 250. */
    boolean rule61Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_62: limitAmount < 5000. */
    boolean rule62LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REDEMP_63: attempts > 35. */
    boolean rule63Attempts(Redemption redemption) {
        return redemption.getAttempts() > 35;
    }

    /** REDEMP_64: score < 21. */
    boolean rule64Score(Redemption redemption) {
        return redemption.getScore() < 21;
    }

    /** REDEMP_65: term > 22. */
    boolean rule65Term(Redemption redemption) {
        return redemption.getTerm() > 22;
    }

    /** REDEMP_66: priority > 18. */
    boolean rule66Priority(Redemption redemption) {
        return redemption.getPriority() > 18;
    }

    /** REDEMP_67: ratePercent >= 6.36. */
    boolean rule67RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("6.36")) >= 0;
    }

    /** REDEMP_68: feeAmount >= 1000. */
    boolean rule68FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_69: amount >= 1000. */
    boolean rule69Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_70: limitAmount >= 5000. */
    boolean rule70LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_71: attempts >= 18. */
    boolean rule71Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 18;
    }

    /** REDEMP_72: score >= 34. */
    boolean rule72Score(Redemption redemption) {
        return redemption.getScore() >= 34;
    }

    /** REDEMP_73: term < 32. */
    boolean rule73Term(Redemption redemption) {
        return redemption.getTerm() < 32;
    }

    /** REDEMP_74: priority < 13. */
    boolean rule74Priority(Redemption redemption) {
        return redemption.getPriority() < 13;
    }

    /** REDEMP_75: ratePercent >= 20.93. */
    boolean rule75RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("20.93")) >= 0;
    }

    /** REDEMP_76: feeAmount > 5000. */
    boolean rule76FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_77: amount > 10000. */
    boolean rule77Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_78: limitAmount > 1000. */
    boolean rule78LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_79: attempts > 29. */
    boolean rule79Attempts(Redemption redemption) {
        return redemption.getAttempts() > 29;
    }

    /** REDEMP_80: score >= 6. */
    boolean rule80Score(Redemption redemption) {
        return redemption.getScore() >= 6;
    }

    /** REDEMP_81: term >= 35. */
    boolean rule81Term(Redemption redemption) {
        return redemption.getTerm() >= 35;
    }

    /** REDEMP_82: priority < 20. */
    boolean rule82Priority(Redemption redemption) {
        return redemption.getPriority() < 20;
    }

    /** REDEMP_83: ratePercent < 29.72. */
    boolean rule83RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("29.72")) < 0;
    }

    /** REDEMP_84: feeAmount < 500. */
    boolean rule84FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REDEMP_85: amount >= 2500. */
    boolean rule85Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_86: limitAmount > 25000. */
    boolean rule86LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_87: attempts < 29. */
    boolean rule87Attempts(Redemption redemption) {
        return redemption.getAttempts() < 29;
    }

    /** REDEMP_88: score < 11. */
    boolean rule88Score(Redemption redemption) {
        return redemption.getScore() < 11;
    }

    /** REDEMP_89: term < 39. */
    boolean rule89Term(Redemption redemption) {
        return redemption.getTerm() < 39;
    }

    /** REDEMP_90: priority < 38. */
    boolean rule90Priority(Redemption redemption) {
        return redemption.getPriority() < 38;
    }

    /** REDEMP_91: ratePercent < 18.45. */
    boolean rule91RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("18.45")) < 0;
    }

    /** REDEMP_92: feeAmount > 2500. */
    boolean rule92FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_93: amount > 500. */
    boolean rule93Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_94: limitAmount > 25000. */
    boolean rule94LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REDEMP_95: attempts > 14. */
    boolean rule95Attempts(Redemption redemption) {
        return redemption.getAttempts() > 14;
    }

    /** REDEMP_96: score < 20. */
    boolean rule96Score(Redemption redemption) {
        return redemption.getScore() < 20;
    }

    /** REDEMP_97: term >= 10. */
    boolean rule97Term(Redemption redemption) {
        return redemption.getTerm() >= 10;
    }
}
