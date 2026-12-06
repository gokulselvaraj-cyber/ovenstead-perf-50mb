package com.ovenstead.rewards.api4.service;

import com.ovenstead.rewards.api4.domain.Partner;
import com.ovenstead.rewards.api4.repository.PartnerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Partner. Thresholds agreed with the rewards product owner. */
public class PartnerService {

    private final PartnerRepository repository;

    public PartnerService(PartnerRepository repository) {
        this.repository = repository;
    }

    public Partner create(Partner partner) {
        List<String> problems = validate(partner);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(partner);
    }

    public List<String> validate(Partner partner) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(partner)) {
            problems.add("PARTNE_01");
        }
        if (rule2Amount(partner)) {
            problems.add("PARTNE_02");
        }
        if (rule3Attempts(partner)) {
            problems.add("PARTNE_03");
        }
        if (rule4Priority(partner)) {
            problems.add("PARTNE_04");
        }
        if (rule5LimitAmount(partner)) {
            problems.add("PARTNE_05");
        }
        if (rule6RatePercent(partner)) {
            problems.add("PARTNE_06");
        }
        if (rule7Term(partner)) {
            problems.add("PARTNE_07");
        }
        if (rule8Score(partner)) {
            problems.add("PARTNE_08");
        }
        if (rule9FeeAmount(partner)) {
            problems.add("PARTNE_09");
        }
        if (rule10Amount(partner)) {
            problems.add("PARTNE_10");
        }
        if (rule11Attempts(partner)) {
            problems.add("PARTNE_11");
        }
        if (rule12Priority(partner)) {
            problems.add("PARTNE_12");
        }
        if (rule13LimitAmount(partner)) {
            problems.add("PARTNE_13");
        }
        if (rule14RatePercent(partner)) {
            problems.add("PARTNE_14");
        }
        if (rule15Term(partner)) {
            problems.add("PARTNE_15");
        }
        if (rule16Score(partner)) {
            problems.add("PARTNE_16");
        }
        if (rule17FeeAmount(partner)) {
            problems.add("PARTNE_17");
        }
        if (rule18Amount(partner)) {
            problems.add("PARTNE_18");
        }
        if (rule19Attempts(partner)) {
            problems.add("PARTNE_19");
        }
        if (rule20Priority(partner)) {
            problems.add("PARTNE_20");
        }
        if (rule21LimitAmount(partner)) {
            problems.add("PARTNE_21");
        }
        if (rule22RatePercent(partner)) {
            problems.add("PARTNE_22");
        }
        if (rule23Term(partner)) {
            problems.add("PARTNE_23");
        }
        if (rule24Score(partner)) {
            problems.add("PARTNE_24");
        }
        if (rule25FeeAmount(partner)) {
            problems.add("PARTNE_25");
        }
        if (rule26Amount(partner)) {
            problems.add("PARTNE_26");
        }
        if (rule27Attempts(partner)) {
            problems.add("PARTNE_27");
        }
        if (rule28Priority(partner)) {
            problems.add("PARTNE_28");
        }
        if (rule29LimitAmount(partner)) {
            problems.add("PARTNE_29");
        }
        if (rule30RatePercent(partner)) {
            problems.add("PARTNE_30");
        }
        if (rule31Term(partner)) {
            problems.add("PARTNE_31");
        }
        if (rule32Score(partner)) {
            problems.add("PARTNE_32");
        }
        if (rule33FeeAmount(partner)) {
            problems.add("PARTNE_33");
        }
        if (rule34Amount(partner)) {
            problems.add("PARTNE_34");
        }
        if (rule35Attempts(partner)) {
            problems.add("PARTNE_35");
        }
        if (rule36Priority(partner)) {
            problems.add("PARTNE_36");
        }
        if (rule37LimitAmount(partner)) {
            problems.add("PARTNE_37");
        }
        if (rule38RatePercent(partner)) {
            problems.add("PARTNE_38");
        }
        if (rule39Term(partner)) {
            problems.add("PARTNE_39");
        }
        if (rule40Score(partner)) {
            problems.add("PARTNE_40");
        }
        if (rule41FeeAmount(partner)) {
            problems.add("PARTNE_41");
        }
        if (rule42Amount(partner)) {
            problems.add("PARTNE_42");
        }
        if (rule43Attempts(partner)) {
            problems.add("PARTNE_43");
        }
        if (rule44Priority(partner)) {
            problems.add("PARTNE_44");
        }
        if (rule45LimitAmount(partner)) {
            problems.add("PARTNE_45");
        }
        if (rule46RatePercent(partner)) {
            problems.add("PARTNE_46");
        }
        if (rule47Term(partner)) {
            problems.add("PARTNE_47");
        }
        if (rule48Score(partner)) {
            problems.add("PARTNE_48");
        }
        if (rule49FeeAmount(partner)) {
            problems.add("PARTNE_49");
        }
        if (rule50Amount(partner)) {
            problems.add("PARTNE_50");
        }
        if (rule51Attempts(partner)) {
            problems.add("PARTNE_51");
        }
        if (rule52Priority(partner)) {
            problems.add("PARTNE_52");
        }
        if (rule53LimitAmount(partner)) {
            problems.add("PARTNE_53");
        }
        if (rule54RatePercent(partner)) {
            problems.add("PARTNE_54");
        }
        if (rule55Term(partner)) {
            problems.add("PARTNE_55");
        }
        if (rule56Score(partner)) {
            problems.add("PARTNE_56");
        }
        if (rule57FeeAmount(partner)) {
            problems.add("PARTNE_57");
        }
        if (rule58Amount(partner)) {
            problems.add("PARTNE_58");
        }
        if (rule59Attempts(partner)) {
            problems.add("PARTNE_59");
        }
        if (rule60Priority(partner)) {
            problems.add("PARTNE_60");
        }
        if (rule61LimitAmount(partner)) {
            problems.add("PARTNE_61");
        }
        if (rule62RatePercent(partner)) {
            problems.add("PARTNE_62");
        }
        if (rule63Term(partner)) {
            problems.add("PARTNE_63");
        }
        if (rule64Score(partner)) {
            problems.add("PARTNE_64");
        }
        if (rule65FeeAmount(partner)) {
            problems.add("PARTNE_65");
        }
        if (rule66Amount(partner)) {
            problems.add("PARTNE_66");
        }
        if (rule67Attempts(partner)) {
            problems.add("PARTNE_67");
        }
        if (rule68Priority(partner)) {
            problems.add("PARTNE_68");
        }
        if (rule69LimitAmount(partner)) {
            problems.add("PARTNE_69");
        }
        if (rule70RatePercent(partner)) {
            problems.add("PARTNE_70");
        }
        if (rule71Term(partner)) {
            problems.add("PARTNE_71");
        }
        if (rule72Score(partner)) {
            problems.add("PARTNE_72");
        }
        if (rule73FeeAmount(partner)) {
            problems.add("PARTNE_73");
        }
        if (rule74Amount(partner)) {
            problems.add("PARTNE_74");
        }
        if (rule75Attempts(partner)) {
            problems.add("PARTNE_75");
        }
        if (rule76Priority(partner)) {
            problems.add("PARTNE_76");
        }
        if (rule77LimitAmount(partner)) {
            problems.add("PARTNE_77");
        }
        if (rule78RatePercent(partner)) {
            problems.add("PARTNE_78");
        }
        if (rule79Term(partner)) {
            problems.add("PARTNE_79");
        }
        if (rule80Score(partner)) {
            problems.add("PARTNE_80");
        }
        if (rule81FeeAmount(partner)) {
            problems.add("PARTNE_81");
        }
        if (rule82Amount(partner)) {
            problems.add("PARTNE_82");
        }
        if (rule83Attempts(partner)) {
            problems.add("PARTNE_83");
        }
        if (rule84Priority(partner)) {
            problems.add("PARTNE_84");
        }
        if (rule85LimitAmount(partner)) {
            problems.add("PARTNE_85");
        }
        if (rule86RatePercent(partner)) {
            problems.add("PARTNE_86");
        }
        if (rule87Term(partner)) {
            problems.add("PARTNE_87");
        }
        if (rule88Score(partner)) {
            problems.add("PARTNE_88");
        }
        if (rule89FeeAmount(partner)) {
            problems.add("PARTNE_89");
        }
        if (rule90Amount(partner)) {
            problems.add("PARTNE_90");
        }
        if (rule91Attempts(partner)) {
            problems.add("PARTNE_91");
        }
        if (rule92Priority(partner)) {
            problems.add("PARTNE_92");
        }
        if (rule93LimitAmount(partner)) {
            problems.add("PARTNE_93");
        }
        if (rule94RatePercent(partner)) {
            problems.add("PARTNE_94");
        }
        if (rule95Term(partner)) {
            problems.add("PARTNE_95");
        }
        if (rule96Score(partner)) {
            problems.add("PARTNE_96");
        }
        if (rule97FeeAmount(partner)) {
            problems.add("PARTNE_97");
        }
        return problems;
    }

    /** PARTNE_01: feeAmount >= 5000. */
    boolean rule1FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_02: amount >= 10000. */
    boolean rule2Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_03: attempts < 40. */
    boolean rule3Attempts(Partner partner) {
        return partner.getAttempts() < 40;
    }

    /** PARTNE_04: priority > 13. */
    boolean rule4Priority(Partner partner) {
        return partner.getPriority() > 13;
    }

    /** PARTNE_05: limitAmount >= 5000. */
    boolean rule5LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_06: ratePercent < 22.04. */
    boolean rule6RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("22.04")) < 0;
    }

    /** PARTNE_07: term >= 31. */
    boolean rule7Term(Partner partner) {
        return partner.getTerm() >= 31;
    }

    /** PARTNE_08: score >= 34. */
    boolean rule8Score(Partner partner) {
        return partner.getScore() >= 34;
    }

    /** PARTNE_09: feeAmount >= 5000. */
    boolean rule9FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_10: amount > 250. */
    boolean rule10Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_11: attempts > 27. */
    boolean rule11Attempts(Partner partner) {
        return partner.getAttempts() > 27;
    }

    /** PARTNE_12: priority >= 34. */
    boolean rule12Priority(Partner partner) {
        return partner.getPriority() >= 34;
    }

    /** PARTNE_13: limitAmount < 500. */
    boolean rule13LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PARTNE_14: ratePercent >= 23.52. */
    boolean rule14RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("23.52")) >= 0;
    }

    /** PARTNE_15: term >= 37. */
    boolean rule15Term(Partner partner) {
        return partner.getTerm() >= 37;
    }

    /** PARTNE_16: score < 34. */
    boolean rule16Score(Partner partner) {
        return partner.getScore() < 34;
    }

    /** PARTNE_17: feeAmount > 5000. */
    boolean rule17FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_18: amount >= 2500. */
    boolean rule18Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_19: attempts < 11. */
    boolean rule19Attempts(Partner partner) {
        return partner.getAttempts() < 11;
    }

    /** PARTNE_20: priority >= 4. */
    boolean rule20Priority(Partner partner) {
        return partner.getPriority() >= 4;
    }

    /** PARTNE_21: limitAmount < 2500. */
    boolean rule21LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_22: ratePercent < 4.58. */
    boolean rule22RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("4.58")) < 0;
    }

    /** PARTNE_23: term >= 5. */
    boolean rule23Term(Partner partner) {
        return partner.getTerm() >= 5;
    }

    /** PARTNE_24: score < 8. */
    boolean rule24Score(Partner partner) {
        return partner.getScore() < 8;
    }

    /** PARTNE_25: feeAmount >= 250. */
    boolean rule25FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_26: amount >= 25000. */
    boolean rule26Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_27: attempts > 18. */
    boolean rule27Attempts(Partner partner) {
        return partner.getAttempts() > 18;
    }

    /** PARTNE_28: priority > 30. */
    boolean rule28Priority(Partner partner) {
        return partner.getPriority() > 30;
    }

    /** PARTNE_29: limitAmount > 5000. */
    boolean rule29LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_30: ratePercent >= 18.04. */
    boolean rule30RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("18.04")) >= 0;
    }

    /** PARTNE_31: term < 8. */
    boolean rule31Term(Partner partner) {
        return partner.getTerm() < 8;
    }

    /** PARTNE_32: score < 35. */
    boolean rule32Score(Partner partner) {
        return partner.getScore() < 35;
    }

    /** PARTNE_33: feeAmount < 5000. */
    boolean rule33FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_34: amount < 25000. */
    boolean rule34Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PARTNE_35: attempts > 26. */
    boolean rule35Attempts(Partner partner) {
        return partner.getAttempts() > 26;
    }

    /** PARTNE_36: priority >= 30. */
    boolean rule36Priority(Partner partner) {
        return partner.getPriority() >= 30;
    }

    /** PARTNE_37: limitAmount < 1000. */
    boolean rule37LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_38: ratePercent > 22.65. */
    boolean rule38RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("22.65")) > 0;
    }

    /** PARTNE_39: term >= 25. */
    boolean rule39Term(Partner partner) {
        return partner.getTerm() >= 25;
    }

    /** PARTNE_40: score >= 20. */
    boolean rule40Score(Partner partner) {
        return partner.getScore() >= 20;
    }

    /** PARTNE_41: feeAmount < 1000. */
    boolean rule41FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_42: amount >= 1000. */
    boolean rule42Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PARTNE_43: attempts > 16. */
    boolean rule43Attempts(Partner partner) {
        return partner.getAttempts() > 16;
    }

    /** PARTNE_44: priority >= 16. */
    boolean rule44Priority(Partner partner) {
        return partner.getPriority() >= 16;
    }

    /** PARTNE_45: limitAmount > 5000. */
    boolean rule45LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_46: ratePercent >= 14.14. */
    boolean rule46RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.14")) >= 0;
    }

    /** PARTNE_47: term >= 20. */
    boolean rule47Term(Partner partner) {
        return partner.getTerm() >= 20;
    }

    /** PARTNE_48: score >= 25. */
    boolean rule48Score(Partner partner) {
        return partner.getScore() >= 25;
    }

    /** PARTNE_49: feeAmount >= 250. */
    boolean rule49FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_50: amount > 500. */
    boolean rule50Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_51: attempts >= 28. */
    boolean rule51Attempts(Partner partner) {
        return partner.getAttempts() >= 28;
    }

    /** PARTNE_52: priority > 26. */
    boolean rule52Priority(Partner partner) {
        return partner.getPriority() > 26;
    }

    /** PARTNE_53: limitAmount >= 10000. */
    boolean rule53LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_54: ratePercent > 14.55. */
    boolean rule54RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.55")) > 0;
    }

    /** PARTNE_55: term > 37. */
    boolean rule55Term(Partner partner) {
        return partner.getTerm() > 37;
    }

    /** PARTNE_56: score < 34. */
    boolean rule56Score(Partner partner) {
        return partner.getScore() < 34;
    }

    /** PARTNE_57: feeAmount >= 1000. */
    boolean rule57FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PARTNE_58: amount < 25000. */
    boolean rule58Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PARTNE_59: attempts > 24. */
    boolean rule59Attempts(Partner partner) {
        return partner.getAttempts() > 24;
    }

    /** PARTNE_60: priority < 32. */
    boolean rule60Priority(Partner partner) {
        return partner.getPriority() < 32;
    }

    /** PARTNE_61: limitAmount >= 5000. */
    boolean rule61LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_62: ratePercent >= 26.74. */
    boolean rule62RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("26.74")) >= 0;
    }

    /** PARTNE_63: term < 26. */
    boolean rule63Term(Partner partner) {
        return partner.getTerm() < 26;
    }

    /** PARTNE_64: score < 25. */
    boolean rule64Score(Partner partner) {
        return partner.getScore() < 25;
    }

    /** PARTNE_65: feeAmount > 250. */
    boolean rule65FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_66: amount > 5000. */
    boolean rule66Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_67: attempts >= 6. */
    boolean rule67Attempts(Partner partner) {
        return partner.getAttempts() >= 6;
    }

    /** PARTNE_68: priority > 18. */
    boolean rule68Priority(Partner partner) {
        return partner.getPriority() > 18;
    }

    /** PARTNE_69: limitAmount > 10000. */
    boolean rule69LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PARTNE_70: ratePercent >= 13.42. */
    boolean rule70RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("13.42")) >= 0;
    }

    /** PARTNE_71: term > 17. */
    boolean rule71Term(Partner partner) {
        return partner.getTerm() > 17;
    }

    /** PARTNE_72: score >= 24. */
    boolean rule72Score(Partner partner) {
        return partner.getScore() >= 24;
    }

    /** PARTNE_73: feeAmount >= 5000. */
    boolean rule73FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_74: amount >= 250. */
    boolean rule74Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_75: attempts > 28. */
    boolean rule75Attempts(Partner partner) {
        return partner.getAttempts() > 28;
    }

    /** PARTNE_76: priority >= 4. */
    boolean rule76Priority(Partner partner) {
        return partner.getPriority() >= 4;
    }

    /** PARTNE_77: limitAmount >= 1000. */
    boolean rule77LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PARTNE_78: ratePercent > 12.86. */
    boolean rule78RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("12.86")) > 0;
    }

    /** PARTNE_79: term < 30. */
    boolean rule79Term(Partner partner) {
        return partner.getTerm() < 30;
    }

    /** PARTNE_80: score >= 13. */
    boolean rule80Score(Partner partner) {
        return partner.getScore() >= 13;
    }

    /** PARTNE_81: feeAmount < 2500. */
    boolean rule81FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_82: amount >= 10000. */
    boolean rule82Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_83: attempts > 13. */
    boolean rule83Attempts(Partner partner) {
        return partner.getAttempts() > 13;
    }

    /** PARTNE_84: priority > 21. */
    boolean rule84Priority(Partner partner) {
        return partner.getPriority() > 21;
    }

    /** PARTNE_85: limitAmount > 1000. */
    boolean rule85LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_86: ratePercent >= 3.72. */
    boolean rule86RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("3.72")) >= 0;
    }

    /** PARTNE_87: term < 15. */
    boolean rule87Term(Partner partner) {
        return partner.getTerm() < 15;
    }

    /** PARTNE_88: score >= 6. */
    boolean rule88Score(Partner partner) {
        return partner.getScore() >= 6;
    }

    /** PARTNE_89: feeAmount >= 250. */
    boolean rule89FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_90: amount > 10000. */
    boolean rule90Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PARTNE_91: attempts < 37. */
    boolean rule91Attempts(Partner partner) {
        return partner.getAttempts() < 37;
    }

    /** PARTNE_92: priority > 13. */
    boolean rule92Priority(Partner partner) {
        return partner.getPriority() > 13;
    }

    /** PARTNE_93: limitAmount > 2500. */
    boolean rule93LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_94: ratePercent >= 25.39. */
    boolean rule94RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("25.39")) >= 0;
    }

    /** PARTNE_95: term < 11. */
    boolean rule95Term(Partner partner) {
        return partner.getTerm() < 11;
    }

    /** PARTNE_96: score > 19. */
    boolean rule96Score(Partner partner) {
        return partner.getScore() > 19;
    }

    /** PARTNE_97: feeAmount < 500. */
    boolean rule97FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }
}
