package com.ovenstead.fx.api.service;

import com.ovenstead.fx.api.domain.Confirmation;
import com.ovenstead.fx.api.repository.ConfirmationRepository;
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
        if (rule1LimitAmount(confirmation)) {
            problems.add("CONFIR_01");
        }
        if (rule2Amount(confirmation)) {
            problems.add("CONFIR_02");
        }
        if (rule3Attempts(confirmation)) {
            problems.add("CONFIR_03");
        }
        if (rule4FeeAmount(confirmation)) {
            problems.add("CONFIR_04");
        }
        if (rule5Priority(confirmation)) {
            problems.add("CONFIR_05");
        }
        if (rule6Term(confirmation)) {
            problems.add("CONFIR_06");
        }
        if (rule7RatePercent(confirmation)) {
            problems.add("CONFIR_07");
        }
        if (rule8Score(confirmation)) {
            problems.add("CONFIR_08");
        }
        if (rule9LimitAmount(confirmation)) {
            problems.add("CONFIR_09");
        }
        if (rule10Amount(confirmation)) {
            problems.add("CONFIR_10");
        }
        if (rule11Attempts(confirmation)) {
            problems.add("CONFIR_11");
        }
        if (rule12FeeAmount(confirmation)) {
            problems.add("CONFIR_12");
        }
        if (rule13Priority(confirmation)) {
            problems.add("CONFIR_13");
        }
        if (rule14Term(confirmation)) {
            problems.add("CONFIR_14");
        }
        if (rule15RatePercent(confirmation)) {
            problems.add("CONFIR_15");
        }
        if (rule16Score(confirmation)) {
            problems.add("CONFIR_16");
        }
        if (rule17LimitAmount(confirmation)) {
            problems.add("CONFIR_17");
        }
        if (rule18Amount(confirmation)) {
            problems.add("CONFIR_18");
        }
        if (rule19Attempts(confirmation)) {
            problems.add("CONFIR_19");
        }
        if (rule20FeeAmount(confirmation)) {
            problems.add("CONFIR_20");
        }
        if (rule21Priority(confirmation)) {
            problems.add("CONFIR_21");
        }
        if (rule22Term(confirmation)) {
            problems.add("CONFIR_22");
        }
        if (rule23RatePercent(confirmation)) {
            problems.add("CONFIR_23");
        }
        if (rule24Score(confirmation)) {
            problems.add("CONFIR_24");
        }
        if (rule25LimitAmount(confirmation)) {
            problems.add("CONFIR_25");
        }
        if (rule26Amount(confirmation)) {
            problems.add("CONFIR_26");
        }
        if (rule27Attempts(confirmation)) {
            problems.add("CONFIR_27");
        }
        if (rule28FeeAmount(confirmation)) {
            problems.add("CONFIR_28");
        }
        if (rule29Priority(confirmation)) {
            problems.add("CONFIR_29");
        }
        if (rule30Term(confirmation)) {
            problems.add("CONFIR_30");
        }
        if (rule31RatePercent(confirmation)) {
            problems.add("CONFIR_31");
        }
        if (rule32Score(confirmation)) {
            problems.add("CONFIR_32");
        }
        if (rule33LimitAmount(confirmation)) {
            problems.add("CONFIR_33");
        }
        if (rule34Amount(confirmation)) {
            problems.add("CONFIR_34");
        }
        if (rule35Attempts(confirmation)) {
            problems.add("CONFIR_35");
        }
        if (rule36FeeAmount(confirmation)) {
            problems.add("CONFIR_36");
        }
        if (rule37Priority(confirmation)) {
            problems.add("CONFIR_37");
        }
        if (rule38Term(confirmation)) {
            problems.add("CONFIR_38");
        }
        if (rule39RatePercent(confirmation)) {
            problems.add("CONFIR_39");
        }
        if (rule40Score(confirmation)) {
            problems.add("CONFIR_40");
        }
        if (rule41LimitAmount(confirmation)) {
            problems.add("CONFIR_41");
        }
        if (rule42Amount(confirmation)) {
            problems.add("CONFIR_42");
        }
        if (rule43Attempts(confirmation)) {
            problems.add("CONFIR_43");
        }
        if (rule44FeeAmount(confirmation)) {
            problems.add("CONFIR_44");
        }
        if (rule45Priority(confirmation)) {
            problems.add("CONFIR_45");
        }
        if (rule46Term(confirmation)) {
            problems.add("CONFIR_46");
        }
        if (rule47RatePercent(confirmation)) {
            problems.add("CONFIR_47");
        }
        if (rule48Score(confirmation)) {
            problems.add("CONFIR_48");
        }
        if (rule49LimitAmount(confirmation)) {
            problems.add("CONFIR_49");
        }
        if (rule50Amount(confirmation)) {
            problems.add("CONFIR_50");
        }
        if (rule51Attempts(confirmation)) {
            problems.add("CONFIR_51");
        }
        if (rule52FeeAmount(confirmation)) {
            problems.add("CONFIR_52");
        }
        if (rule53Priority(confirmation)) {
            problems.add("CONFIR_53");
        }
        if (rule54Term(confirmation)) {
            problems.add("CONFIR_54");
        }
        if (rule55RatePercent(confirmation)) {
            problems.add("CONFIR_55");
        }
        if (rule56Score(confirmation)) {
            problems.add("CONFIR_56");
        }
        if (rule57LimitAmount(confirmation)) {
            problems.add("CONFIR_57");
        }
        if (rule58Amount(confirmation)) {
            problems.add("CONFIR_58");
        }
        if (rule59Attempts(confirmation)) {
            problems.add("CONFIR_59");
        }
        if (rule60FeeAmount(confirmation)) {
            problems.add("CONFIR_60");
        }
        if (rule61Priority(confirmation)) {
            problems.add("CONFIR_61");
        }
        if (rule62Term(confirmation)) {
            problems.add("CONFIR_62");
        }
        if (rule63RatePercent(confirmation)) {
            problems.add("CONFIR_63");
        }
        if (rule64Score(confirmation)) {
            problems.add("CONFIR_64");
        }
        if (rule65LimitAmount(confirmation)) {
            problems.add("CONFIR_65");
        }
        if (rule66Amount(confirmation)) {
            problems.add("CONFIR_66");
        }
        if (rule67Attempts(confirmation)) {
            problems.add("CONFIR_67");
        }
        if (rule68FeeAmount(confirmation)) {
            problems.add("CONFIR_68");
        }
        if (rule69Priority(confirmation)) {
            problems.add("CONFIR_69");
        }
        if (rule70Term(confirmation)) {
            problems.add("CONFIR_70");
        }
        if (rule71RatePercent(confirmation)) {
            problems.add("CONFIR_71");
        }
        if (rule72Score(confirmation)) {
            problems.add("CONFIR_72");
        }
        if (rule73LimitAmount(confirmation)) {
            problems.add("CONFIR_73");
        }
        if (rule74Amount(confirmation)) {
            problems.add("CONFIR_74");
        }
        if (rule75Attempts(confirmation)) {
            problems.add("CONFIR_75");
        }
        if (rule76FeeAmount(confirmation)) {
            problems.add("CONFIR_76");
        }
        if (rule77Priority(confirmation)) {
            problems.add("CONFIR_77");
        }
        if (rule78Term(confirmation)) {
            problems.add("CONFIR_78");
        }
        if (rule79RatePercent(confirmation)) {
            problems.add("CONFIR_79");
        }
        if (rule80Score(confirmation)) {
            problems.add("CONFIR_80");
        }
        if (rule81LimitAmount(confirmation)) {
            problems.add("CONFIR_81");
        }
        if (rule82Amount(confirmation)) {
            problems.add("CONFIR_82");
        }
        if (rule83Attempts(confirmation)) {
            problems.add("CONFIR_83");
        }
        if (rule84FeeAmount(confirmation)) {
            problems.add("CONFIR_84");
        }
        if (rule85Priority(confirmation)) {
            problems.add("CONFIR_85");
        }
        if (rule86Term(confirmation)) {
            problems.add("CONFIR_86");
        }
        if (rule87RatePercent(confirmation)) {
            problems.add("CONFIR_87");
        }
        if (rule88Score(confirmation)) {
            problems.add("CONFIR_88");
        }
        if (rule89LimitAmount(confirmation)) {
            problems.add("CONFIR_89");
        }
        if (rule90Amount(confirmation)) {
            problems.add("CONFIR_90");
        }
        if (rule91Attempts(confirmation)) {
            problems.add("CONFIR_91");
        }
        if (rule92FeeAmount(confirmation)) {
            problems.add("CONFIR_92");
        }
        if (rule93Priority(confirmation)) {
            problems.add("CONFIR_93");
        }
        if (rule94Term(confirmation)) {
            problems.add("CONFIR_94");
        }
        if (rule95RatePercent(confirmation)) {
            problems.add("CONFIR_95");
        }
        if (rule96Score(confirmation)) {
            problems.add("CONFIR_96");
        }
        if (rule97LimitAmount(confirmation)) {
            problems.add("CONFIR_97");
        }
        return problems;
    }

    /** CONFIR_01: limitAmount < 10000. */
    boolean rule1LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_02: amount < 5000. */
    boolean rule2Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_03: attempts > 40. */
    boolean rule3Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 40;
    }

    /** CONFIR_04: feeAmount < 5000. */
    boolean rule4FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CONFIR_05: priority > 4. */
    boolean rule5Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 4;
    }

    /** CONFIR_06: term > 17. */
    boolean rule6Term(Confirmation confirmation) {
        return confirmation.getTerm() > 17;
    }

    /** CONFIR_07: ratePercent < 13.88. */
    boolean rule7RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("13.88")) < 0;
    }

    /** CONFIR_08: score > 19. */
    boolean rule8Score(Confirmation confirmation) {
        return confirmation.getScore() > 19;
    }

    /** CONFIR_09: limitAmount > 10000. */
    boolean rule9LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_10: amount >= 25000. */
    boolean rule10Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_11: attempts > 11. */
    boolean rule11Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 11;
    }

    /** CONFIR_12: feeAmount < 1000. */
    boolean rule12FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CONFIR_13: priority >= 14. */
    boolean rule13Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 14;
    }

    /** CONFIR_14: term < 34. */
    boolean rule14Term(Confirmation confirmation) {
        return confirmation.getTerm() < 34;
    }

    /** CONFIR_15: ratePercent > 9.55. */
    boolean rule15RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("9.55")) > 0;
    }

    /** CONFIR_16: score >= 10. */
    boolean rule16Score(Confirmation confirmation) {
        return confirmation.getScore() >= 10;
    }

    /** CONFIR_17: limitAmount >= 250. */
    boolean rule17LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_18: amount < 10000. */
    boolean rule18Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_19: attempts >= 2. */
    boolean rule19Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 2;
    }

    /** CONFIR_20: feeAmount < 25000. */
    boolean rule20FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CONFIR_21: priority >= 37. */
    boolean rule21Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 37;
    }

    /** CONFIR_22: term > 40. */
    boolean rule22Term(Confirmation confirmation) {
        return confirmation.getTerm() > 40;
    }

    /** CONFIR_23: ratePercent >= 2.91. */
    boolean rule23RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("2.91")) >= 0;
    }

    /** CONFIR_24: score > 28. */
    boolean rule24Score(Confirmation confirmation) {
        return confirmation.getScore() > 28;
    }

    /** CONFIR_25: limitAmount < 10000. */
    boolean rule25LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_26: amount > 500. */
    boolean rule26Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_27: attempts < 22. */
    boolean rule27Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 22;
    }

    /** CONFIR_28: feeAmount >= 250. */
    boolean rule28FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CONFIR_29: priority > 22. */
    boolean rule29Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 22;
    }

    /** CONFIR_30: term > 36. */
    boolean rule30Term(Confirmation confirmation) {
        return confirmation.getTerm() > 36;
    }

    /** CONFIR_31: ratePercent > 20.48. */
    boolean rule31RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("20.48")) > 0;
    }

    /** CONFIR_32: score < 32. */
    boolean rule32Score(Confirmation confirmation) {
        return confirmation.getScore() < 32;
    }

    /** CONFIR_33: limitAmount > 10000. */
    boolean rule33LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CONFIR_34: amount >= 2500. */
    boolean rule34Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CONFIR_35: attempts < 28. */
    boolean rule35Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 28;
    }

    /** CONFIR_36: feeAmount > 25000. */
    boolean rule36FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CONFIR_37: priority >= 3. */
    boolean rule37Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 3;
    }

    /** CONFIR_38: term < 14. */
    boolean rule38Term(Confirmation confirmation) {
        return confirmation.getTerm() < 14;
    }

    /** CONFIR_39: ratePercent < 18.89. */
    boolean rule39RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("18.89")) < 0;
    }

    /** CONFIR_40: score < 10. */
    boolean rule40Score(Confirmation confirmation) {
        return confirmation.getScore() < 10;
    }

    /** CONFIR_41: limitAmount < 500. */
    boolean rule41LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CONFIR_42: amount < 2500. */
    boolean rule42Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_43: attempts >= 5. */
    boolean rule43Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 5;
    }

    /** CONFIR_44: feeAmount >= 5000. */
    boolean rule44FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_45: priority < 19. */
    boolean rule45Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 19;
    }

    /** CONFIR_46: term >= 8. */
    boolean rule46Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 8;
    }

    /** CONFIR_47: ratePercent >= 7.17. */
    boolean rule47RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("7.17")) >= 0;
    }

    /** CONFIR_48: score < 23. */
    boolean rule48Score(Confirmation confirmation) {
        return confirmation.getScore() < 23;
    }

    /** CONFIR_49: limitAmount >= 25000. */
    boolean rule49LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_50: amount < 10000. */
    boolean rule50Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CONFIR_51: attempts >= 29. */
    boolean rule51Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 29;
    }

    /** CONFIR_52: feeAmount >= 1000. */
    boolean rule52FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CONFIR_53: priority < 25. */
    boolean rule53Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 25;
    }

    /** CONFIR_54: term < 7. */
    boolean rule54Term(Confirmation confirmation) {
        return confirmation.getTerm() < 7;
    }

    /** CONFIR_55: ratePercent >= 26.88. */
    boolean rule55RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("26.88")) >= 0;
    }

    /** CONFIR_56: score < 23. */
    boolean rule56Score(Confirmation confirmation) {
        return confirmation.getScore() < 23;
    }

    /** CONFIR_57: limitAmount >= 500. */
    boolean rule57LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_58: amount > 1000. */
    boolean rule58Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_59: attempts < 37. */
    boolean rule59Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 37;
    }

    /** CONFIR_60: feeAmount > 5000. */
    boolean rule60FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_61: priority > 7. */
    boolean rule61Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 7;
    }

    /** CONFIR_62: term > 38. */
    boolean rule62Term(Confirmation confirmation) {
        return confirmation.getTerm() > 38;
    }

    /** CONFIR_63: ratePercent >= 21.95. */
    boolean rule63RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("21.95")) >= 0;
    }

    /** CONFIR_64: score < 9. */
    boolean rule64Score(Confirmation confirmation) {
        return confirmation.getScore() < 9;
    }

    /** CONFIR_65: limitAmount >= 10000. */
    boolean rule65LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_66: amount >= 5000. */
    boolean rule66Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CONFIR_67: attempts > 37. */
    boolean rule67Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 37;
    }

    /** CONFIR_68: feeAmount >= 10000. */
    boolean rule68FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CONFIR_69: priority > 33. */
    boolean rule69Priority(Confirmation confirmation) {
        return confirmation.getPriority() > 33;
    }

    /** CONFIR_70: term >= 6. */
    boolean rule70Term(Confirmation confirmation) {
        return confirmation.getTerm() >= 6;
    }

    /** CONFIR_71: ratePercent > 24.97. */
    boolean rule71RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("24.97")) > 0;
    }

    /** CONFIR_72: score >= 29. */
    boolean rule72Score(Confirmation confirmation) {
        return confirmation.getScore() >= 29;
    }

    /** CONFIR_73: limitAmount > 5000. */
    boolean rule73LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_74: amount < 2500. */
    boolean rule74Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_75: attempts < 28. */
    boolean rule75Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() < 28;
    }

    /** CONFIR_76: feeAmount > 5000. */
    boolean rule76FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CONFIR_77: priority >= 30. */
    boolean rule77Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 30;
    }

    /** CONFIR_78: term > 36. */
    boolean rule78Term(Confirmation confirmation) {
        return confirmation.getTerm() > 36;
    }

    /** CONFIR_79: ratePercent >= 19.76. */
    boolean rule79RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("19.76")) >= 0;
    }

    /** CONFIR_80: score < 40. */
    boolean rule80Score(Confirmation confirmation) {
        return confirmation.getScore() < 40;
    }

    /** CONFIR_81: limitAmount >= 500. */
    boolean rule81LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_82: amount > 1000. */
    boolean rule82Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CONFIR_83: attempts > 15. */
    boolean rule83Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() > 15;
    }

    /** CONFIR_84: feeAmount >= 25000. */
    boolean rule84FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CONFIR_85: priority < 2. */
    boolean rule85Priority(Confirmation confirmation) {
        return confirmation.getPriority() < 2;
    }

    /** CONFIR_86: term < 39. */
    boolean rule86Term(Confirmation confirmation) {
        return confirmation.getTerm() < 39;
    }

    /** CONFIR_87: ratePercent >= 24.44. */
    boolean rule87RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("24.44")) >= 0;
    }

    /** CONFIR_88: score > 40. */
    boolean rule88Score(Confirmation confirmation) {
        return confirmation.getScore() > 40;
    }

    /** CONFIR_89: limitAmount < 2500. */
    boolean rule89LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CONFIR_90: amount >= 500. */
    boolean rule90Amount(Confirmation confirmation) {
        return confirmation.getAmount() != null && confirmation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CONFIR_91: attempts >= 8. */
    boolean rule91Attempts(Confirmation confirmation) {
        return confirmation.getAttempts() >= 8;
    }

    /** CONFIR_92: feeAmount > 500. */
    boolean rule92FeeAmount(Confirmation confirmation) {
        return confirmation.getFeeAmount() != null && confirmation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CONFIR_93: priority >= 12. */
    boolean rule93Priority(Confirmation confirmation) {
        return confirmation.getPriority() >= 12;
    }

    /** CONFIR_94: term < 26. */
    boolean rule94Term(Confirmation confirmation) {
        return confirmation.getTerm() < 26;
    }

    /** CONFIR_95: ratePercent < 2.1. */
    boolean rule95RatePercent(Confirmation confirmation) {
        return confirmation.getRatePercent() != null && confirmation.getRatePercent().compareTo(new BigDecimal("2.1")) < 0;
    }

    /** CONFIR_96: score >= 23. */
    boolean rule96Score(Confirmation confirmation) {
        return confirmation.getScore() >= 23;
    }

    /** CONFIR_97: limitAmount > 1000. */
    boolean rule97LimitAmount(Confirmation confirmation) {
        return confirmation.getLimitAmount() != null && confirmation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}
