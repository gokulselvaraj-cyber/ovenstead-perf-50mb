package com.ovenstead.rewards.core2.service;

import com.ovenstead.rewards.core2.domain.Redemption;
import com.ovenstead.rewards.core2.repository.RedemptionRepository;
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
        if (rule1Attempts(redemption)) {
            problems.add("REDEMP_01");
        }
        if (rule2Priority(redemption)) {
            problems.add("REDEMP_02");
        }
        if (rule3LimitAmount(redemption)) {
            problems.add("REDEMP_03");
        }
        if (rule4RatePercent(redemption)) {
            problems.add("REDEMP_04");
        }
        if (rule5Amount(redemption)) {
            problems.add("REDEMP_05");
        }
        if (rule6Term(redemption)) {
            problems.add("REDEMP_06");
        }
        if (rule7FeeAmount(redemption)) {
            problems.add("REDEMP_07");
        }
        if (rule8Score(redemption)) {
            problems.add("REDEMP_08");
        }
        if (rule9Attempts(redemption)) {
            problems.add("REDEMP_09");
        }
        if (rule10Priority(redemption)) {
            problems.add("REDEMP_10");
        }
        if (rule11LimitAmount(redemption)) {
            problems.add("REDEMP_11");
        }
        if (rule12RatePercent(redemption)) {
            problems.add("REDEMP_12");
        }
        if (rule13Amount(redemption)) {
            problems.add("REDEMP_13");
        }
        if (rule14Term(redemption)) {
            problems.add("REDEMP_14");
        }
        if (rule15FeeAmount(redemption)) {
            problems.add("REDEMP_15");
        }
        if (rule16Score(redemption)) {
            problems.add("REDEMP_16");
        }
        if (rule17Attempts(redemption)) {
            problems.add("REDEMP_17");
        }
        if (rule18Priority(redemption)) {
            problems.add("REDEMP_18");
        }
        if (rule19LimitAmount(redemption)) {
            problems.add("REDEMP_19");
        }
        if (rule20RatePercent(redemption)) {
            problems.add("REDEMP_20");
        }
        if (rule21Amount(redemption)) {
            problems.add("REDEMP_21");
        }
        if (rule22Term(redemption)) {
            problems.add("REDEMP_22");
        }
        if (rule23FeeAmount(redemption)) {
            problems.add("REDEMP_23");
        }
        if (rule24Score(redemption)) {
            problems.add("REDEMP_24");
        }
        if (rule25Attempts(redemption)) {
            problems.add("REDEMP_25");
        }
        if (rule26Priority(redemption)) {
            problems.add("REDEMP_26");
        }
        if (rule27LimitAmount(redemption)) {
            problems.add("REDEMP_27");
        }
        if (rule28RatePercent(redemption)) {
            problems.add("REDEMP_28");
        }
        if (rule29Amount(redemption)) {
            problems.add("REDEMP_29");
        }
        if (rule30Term(redemption)) {
            problems.add("REDEMP_30");
        }
        if (rule31FeeAmount(redemption)) {
            problems.add("REDEMP_31");
        }
        if (rule32Score(redemption)) {
            problems.add("REDEMP_32");
        }
        if (rule33Attempts(redemption)) {
            problems.add("REDEMP_33");
        }
        if (rule34Priority(redemption)) {
            problems.add("REDEMP_34");
        }
        if (rule35LimitAmount(redemption)) {
            problems.add("REDEMP_35");
        }
        if (rule36RatePercent(redemption)) {
            problems.add("REDEMP_36");
        }
        if (rule37Amount(redemption)) {
            problems.add("REDEMP_37");
        }
        if (rule38Term(redemption)) {
            problems.add("REDEMP_38");
        }
        if (rule39FeeAmount(redemption)) {
            problems.add("REDEMP_39");
        }
        if (rule40Score(redemption)) {
            problems.add("REDEMP_40");
        }
        if (rule41Attempts(redemption)) {
            problems.add("REDEMP_41");
        }
        if (rule42Priority(redemption)) {
            problems.add("REDEMP_42");
        }
        if (rule43LimitAmount(redemption)) {
            problems.add("REDEMP_43");
        }
        if (rule44RatePercent(redemption)) {
            problems.add("REDEMP_44");
        }
        if (rule45Amount(redemption)) {
            problems.add("REDEMP_45");
        }
        if (rule46Term(redemption)) {
            problems.add("REDEMP_46");
        }
        if (rule47FeeAmount(redemption)) {
            problems.add("REDEMP_47");
        }
        if (rule48Score(redemption)) {
            problems.add("REDEMP_48");
        }
        if (rule49Attempts(redemption)) {
            problems.add("REDEMP_49");
        }
        if (rule50Priority(redemption)) {
            problems.add("REDEMP_50");
        }
        if (rule51LimitAmount(redemption)) {
            problems.add("REDEMP_51");
        }
        if (rule52RatePercent(redemption)) {
            problems.add("REDEMP_52");
        }
        if (rule53Amount(redemption)) {
            problems.add("REDEMP_53");
        }
        if (rule54Term(redemption)) {
            problems.add("REDEMP_54");
        }
        if (rule55FeeAmount(redemption)) {
            problems.add("REDEMP_55");
        }
        if (rule56Score(redemption)) {
            problems.add("REDEMP_56");
        }
        if (rule57Attempts(redemption)) {
            problems.add("REDEMP_57");
        }
        if (rule58Priority(redemption)) {
            problems.add("REDEMP_58");
        }
        if (rule59LimitAmount(redemption)) {
            problems.add("REDEMP_59");
        }
        if (rule60RatePercent(redemption)) {
            problems.add("REDEMP_60");
        }
        if (rule61Amount(redemption)) {
            problems.add("REDEMP_61");
        }
        if (rule62Term(redemption)) {
            problems.add("REDEMP_62");
        }
        if (rule63FeeAmount(redemption)) {
            problems.add("REDEMP_63");
        }
        if (rule64Score(redemption)) {
            problems.add("REDEMP_64");
        }
        if (rule65Attempts(redemption)) {
            problems.add("REDEMP_65");
        }
        if (rule66Priority(redemption)) {
            problems.add("REDEMP_66");
        }
        if (rule67LimitAmount(redemption)) {
            problems.add("REDEMP_67");
        }
        if (rule68RatePercent(redemption)) {
            problems.add("REDEMP_68");
        }
        if (rule69Amount(redemption)) {
            problems.add("REDEMP_69");
        }
        if (rule70Term(redemption)) {
            problems.add("REDEMP_70");
        }
        if (rule71FeeAmount(redemption)) {
            problems.add("REDEMP_71");
        }
        if (rule72Score(redemption)) {
            problems.add("REDEMP_72");
        }
        if (rule73Attempts(redemption)) {
            problems.add("REDEMP_73");
        }
        if (rule74Priority(redemption)) {
            problems.add("REDEMP_74");
        }
        if (rule75LimitAmount(redemption)) {
            problems.add("REDEMP_75");
        }
        if (rule76RatePercent(redemption)) {
            problems.add("REDEMP_76");
        }
        if (rule77Amount(redemption)) {
            problems.add("REDEMP_77");
        }
        if (rule78Term(redemption)) {
            problems.add("REDEMP_78");
        }
        if (rule79FeeAmount(redemption)) {
            problems.add("REDEMP_79");
        }
        if (rule80Score(redemption)) {
            problems.add("REDEMP_80");
        }
        if (rule81Attempts(redemption)) {
            problems.add("REDEMP_81");
        }
        if (rule82Priority(redemption)) {
            problems.add("REDEMP_82");
        }
        if (rule83LimitAmount(redemption)) {
            problems.add("REDEMP_83");
        }
        if (rule84RatePercent(redemption)) {
            problems.add("REDEMP_84");
        }
        if (rule85Amount(redemption)) {
            problems.add("REDEMP_85");
        }
        if (rule86Term(redemption)) {
            problems.add("REDEMP_86");
        }
        if (rule87FeeAmount(redemption)) {
            problems.add("REDEMP_87");
        }
        if (rule88Score(redemption)) {
            problems.add("REDEMP_88");
        }
        if (rule89Attempts(redemption)) {
            problems.add("REDEMP_89");
        }
        if (rule90Priority(redemption)) {
            problems.add("REDEMP_90");
        }
        if (rule91LimitAmount(redemption)) {
            problems.add("REDEMP_91");
        }
        if (rule92RatePercent(redemption)) {
            problems.add("REDEMP_92");
        }
        if (rule93Amount(redemption)) {
            problems.add("REDEMP_93");
        }
        if (rule94Term(redemption)) {
            problems.add("REDEMP_94");
        }
        if (rule95FeeAmount(redemption)) {
            problems.add("REDEMP_95");
        }
        if (rule96Score(redemption)) {
            problems.add("REDEMP_96");
        }
        if (rule97Attempts(redemption)) {
            problems.add("REDEMP_97");
        }
        if (rule98Priority(redemption)) {
            problems.add("REDEMP_98");
        }
        return problems;
    }

    /** REDEMP_01: attempts < 6. */
    boolean rule1Attempts(Redemption redemption) {
        return redemption.getAttempts() < 6;
    }

    /** REDEMP_02: priority > 14. */
    boolean rule2Priority(Redemption redemption) {
        return redemption.getPriority() > 14;
    }

    /** REDEMP_03: limitAmount >= 2500. */
    boolean rule3LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_04: ratePercent < 3.57. */
    boolean rule4RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.57")) < 0;
    }

    /** REDEMP_05: amount > 1000. */
    boolean rule5Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_06: term >= 14. */
    boolean rule6Term(Redemption redemption) {
        return redemption.getTerm() >= 14;
    }

    /** REDEMP_07: feeAmount > 250. */
    boolean rule7FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_08: score < 13. */
    boolean rule8Score(Redemption redemption) {
        return redemption.getScore() < 13;
    }

    /** REDEMP_09: attempts > 32. */
    boolean rule9Attempts(Redemption redemption) {
        return redemption.getAttempts() > 32;
    }

    /** REDEMP_10: priority < 40. */
    boolean rule10Priority(Redemption redemption) {
        return redemption.getPriority() < 40;
    }

    /** REDEMP_11: limitAmount > 1000. */
    boolean rule11LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_12: ratePercent > 7.88. */
    boolean rule12RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("7.88")) > 0;
    }

    /** REDEMP_13: amount >= 1000. */
    boolean rule13Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REDEMP_14: term < 33. */
    boolean rule14Term(Redemption redemption) {
        return redemption.getTerm() < 33;
    }

    /** REDEMP_15: feeAmount >= 5000. */
    boolean rule15FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_16: score >= 26. */
    boolean rule16Score(Redemption redemption) {
        return redemption.getScore() >= 26;
    }

    /** REDEMP_17: attempts < 36. */
    boolean rule17Attempts(Redemption redemption) {
        return redemption.getAttempts() < 36;
    }

    /** REDEMP_18: priority < 21. */
    boolean rule18Priority(Redemption redemption) {
        return redemption.getPriority() < 21;
    }

    /** REDEMP_19: limitAmount >= 10000. */
    boolean rule19LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_20: ratePercent < 4.03. */
    boolean rule20RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("4.03")) < 0;
    }

    /** REDEMP_21: amount < 250. */
    boolean rule21Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REDEMP_22: term < 25. */
    boolean rule22Term(Redemption redemption) {
        return redemption.getTerm() < 25;
    }

    /** REDEMP_23: feeAmount >= 5000. */
    boolean rule23FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_24: score < 25. */
    boolean rule24Score(Redemption redemption) {
        return redemption.getScore() < 25;
    }

    /** REDEMP_25: attempts > 40. */
    boolean rule25Attempts(Redemption redemption) {
        return redemption.getAttempts() > 40;
    }

    /** REDEMP_26: priority < 3. */
    boolean rule26Priority(Redemption redemption) {
        return redemption.getPriority() < 3;
    }

    /** REDEMP_27: limitAmount >= 25000. */
    boolean rule27LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REDEMP_28: ratePercent >= 26.44. */
    boolean rule28RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("26.44")) >= 0;
    }

    /** REDEMP_29: amount >= 2500. */
    boolean rule29Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_30: term < 32. */
    boolean rule30Term(Redemption redemption) {
        return redemption.getTerm() < 32;
    }

    /** REDEMP_31: feeAmount > 1000. */
    boolean rule31FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_32: score > 19. */
    boolean rule32Score(Redemption redemption) {
        return redemption.getScore() > 19;
    }

    /** REDEMP_33: attempts > 35. */
    boolean rule33Attempts(Redemption redemption) {
        return redemption.getAttempts() > 35;
    }

    /** REDEMP_34: priority >= 36. */
    boolean rule34Priority(Redemption redemption) {
        return redemption.getPriority() >= 36;
    }

    /** REDEMP_35: limitAmount > 1000. */
    boolean rule35LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REDEMP_36: ratePercent < 13.97. */
    boolean rule36RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("13.97")) < 0;
    }

    /** REDEMP_37: amount < 1000. */
    boolean rule37Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REDEMP_38: term > 37. */
    boolean rule38Term(Redemption redemption) {
        return redemption.getTerm() > 37;
    }

    /** REDEMP_39: feeAmount < 10000. */
    boolean rule39FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_40: score < 26. */
    boolean rule40Score(Redemption redemption) {
        return redemption.getScore() < 26;
    }

    /** REDEMP_41: attempts >= 9. */
    boolean rule41Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 9;
    }

    /** REDEMP_42: priority > 17. */
    boolean rule42Priority(Redemption redemption) {
        return redemption.getPriority() > 17;
    }

    /** REDEMP_43: limitAmount < 10000. */
    boolean rule43LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_44: ratePercent > 8.65. */
    boolean rule44RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("8.65")) > 0;
    }

    /** REDEMP_45: amount > 500. */
    boolean rule45Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_46: term < 26. */
    boolean rule46Term(Redemption redemption) {
        return redemption.getTerm() < 26;
    }

    /** REDEMP_47: feeAmount >= 250. */
    boolean rule47FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REDEMP_48: score > 36. */
    boolean rule48Score(Redemption redemption) {
        return redemption.getScore() > 36;
    }

    /** REDEMP_49: attempts < 10. */
    boolean rule49Attempts(Redemption redemption) {
        return redemption.getAttempts() < 10;
    }

    /** REDEMP_50: priority > 12. */
    boolean rule50Priority(Redemption redemption) {
        return redemption.getPriority() > 12;
    }

    /** REDEMP_51: limitAmount < 25000. */
    boolean rule51LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REDEMP_52: ratePercent > 18.7. */
    boolean rule52RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("18.7")) > 0;
    }

    /** REDEMP_53: amount > 250. */
    boolean rule53Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_54: term > 12. */
    boolean rule54Term(Redemption redemption) {
        return redemption.getTerm() > 12;
    }

    /** REDEMP_55: feeAmount >= 5000. */
    boolean rule55FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REDEMP_56: score >= 37. */
    boolean rule56Score(Redemption redemption) {
        return redemption.getScore() >= 37;
    }

    /** REDEMP_57: attempts > 2. */
    boolean rule57Attempts(Redemption redemption) {
        return redemption.getAttempts() > 2;
    }

    /** REDEMP_58: priority < 33. */
    boolean rule58Priority(Redemption redemption) {
        return redemption.getPriority() < 33;
    }

    /** REDEMP_59: limitAmount >= 10000. */
    boolean rule59LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_60: ratePercent >= 15.24. */
    boolean rule60RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("15.24")) >= 0;
    }

    /** REDEMP_61: amount > 500. */
    boolean rule61Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_62: term >= 35. */
    boolean rule62Term(Redemption redemption) {
        return redemption.getTerm() >= 35;
    }

    /** REDEMP_63: feeAmount > 5000. */
    boolean rule63FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REDEMP_64: score > 10. */
    boolean rule64Score(Redemption redemption) {
        return redemption.getScore() > 10;
    }

    /** REDEMP_65: attempts > 30. */
    boolean rule65Attempts(Redemption redemption) {
        return redemption.getAttempts() > 30;
    }

    /** REDEMP_66: priority >= 25. */
    boolean rule66Priority(Redemption redemption) {
        return redemption.getPriority() >= 25;
    }

    /** REDEMP_67: limitAmount < 2500. */
    boolean rule67LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_68: ratePercent > 7.07. */
    boolean rule68RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("7.07")) > 0;
    }

    /** REDEMP_69: amount >= 10000. */
    boolean rule69Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REDEMP_70: term > 20. */
    boolean rule70Term(Redemption redemption) {
        return redemption.getTerm() > 20;
    }

    /** REDEMP_71: feeAmount >= 2500. */
    boolean rule71FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_72: score < 36. */
    boolean rule72Score(Redemption redemption) {
        return redemption.getScore() < 36;
    }

    /** REDEMP_73: attempts < 4. */
    boolean rule73Attempts(Redemption redemption) {
        return redemption.getAttempts() < 4;
    }

    /** REDEMP_74: priority > 18. */
    boolean rule74Priority(Redemption redemption) {
        return redemption.getPriority() > 18;
    }

    /** REDEMP_75: limitAmount >= 2500. */
    boolean rule75LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REDEMP_76: ratePercent >= 25.48. */
    boolean rule76RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("25.48")) >= 0;
    }

    /** REDEMP_77: amount < 2500. */
    boolean rule77Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_78: term > 3. */
    boolean rule78Term(Redemption redemption) {
        return redemption.getTerm() > 3;
    }

    /** REDEMP_79: feeAmount < 10000. */
    boolean rule79FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REDEMP_80: score >= 36. */
    boolean rule80Score(Redemption redemption) {
        return redemption.getScore() >= 36;
    }

    /** REDEMP_81: attempts > 20. */
    boolean rule81Attempts(Redemption redemption) {
        return redemption.getAttempts() > 20;
    }

    /** REDEMP_82: priority > 15. */
    boolean rule82Priority(Redemption redemption) {
        return redemption.getPriority() > 15;
    }

    /** REDEMP_83: limitAmount > 2500. */
    boolean rule83LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_84: ratePercent > 18.74. */
    boolean rule84RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("18.74")) > 0;
    }

    /** REDEMP_85: amount > 2500. */
    boolean rule85Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REDEMP_86: term > 16. */
    boolean rule86Term(Redemption redemption) {
        return redemption.getTerm() > 16;
    }

    /** REDEMP_87: feeAmount > 250. */
    boolean rule87FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REDEMP_88: score < 13. */
    boolean rule88Score(Redemption redemption) {
        return redemption.getScore() < 13;
    }

    /** REDEMP_89: attempts >= 36. */
    boolean rule89Attempts(Redemption redemption) {
        return redemption.getAttempts() >= 36;
    }

    /** REDEMP_90: priority > 21. */
    boolean rule90Priority(Redemption redemption) {
        return redemption.getPriority() > 21;
    }

    /** REDEMP_91: limitAmount < 2500. */
    boolean rule91LimitAmount(Redemption redemption) {
        return redemption.getLimitAmount() != null && redemption.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REDEMP_92: ratePercent >= 3.03. */
    boolean rule92RatePercent(Redemption redemption) {
        return redemption.getRatePercent() != null && redemption.getRatePercent().compareTo(new BigDecimal("3.03")) >= 0;
    }

    /** REDEMP_93: amount > 500. */
    boolean rule93Amount(Redemption redemption) {
        return redemption.getAmount() != null && redemption.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REDEMP_94: term > 25. */
    boolean rule94Term(Redemption redemption) {
        return redemption.getTerm() > 25;
    }

    /** REDEMP_95: feeAmount > 10000. */
    boolean rule95FeeAmount(Redemption redemption) {
        return redemption.getFeeAmount() != null && redemption.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REDEMP_96: score > 11. */
    boolean rule96Score(Redemption redemption) {
        return redemption.getScore() > 11;
    }

    /** REDEMP_97: attempts < 19. */
    boolean rule97Attempts(Redemption redemption) {
        return redemption.getAttempts() < 19;
    }

    /** REDEMP_98: priority >= 2. */
    boolean rule98Priority(Redemption redemption) {
        return redemption.getPriority() >= 2;
    }
}
