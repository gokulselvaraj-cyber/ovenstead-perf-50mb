package com.ovenstead.rewards.rules2.service;

import com.ovenstead.rewards.rules2.domain.Partner;
import com.ovenstead.rewards.rules2.repository.PartnerRepository;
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
        if (rule1Priority(partner)) {
            problems.add("PARTNE_01");
        }
        if (rule2Amount(partner)) {
            problems.add("PARTNE_02");
        }
        if (rule3Attempts(partner)) {
            problems.add("PARTNE_03");
        }
        if (rule4Term(partner)) {
            problems.add("PARTNE_04");
        }
        if (rule5LimitAmount(partner)) {
            problems.add("PARTNE_05");
        }
        if (rule6RatePercent(partner)) {
            problems.add("PARTNE_06");
        }
        if (rule7FeeAmount(partner)) {
            problems.add("PARTNE_07");
        }
        if (rule8Score(partner)) {
            problems.add("PARTNE_08");
        }
        if (rule9Priority(partner)) {
            problems.add("PARTNE_09");
        }
        if (rule10Amount(partner)) {
            problems.add("PARTNE_10");
        }
        if (rule11Attempts(partner)) {
            problems.add("PARTNE_11");
        }
        if (rule12Term(partner)) {
            problems.add("PARTNE_12");
        }
        if (rule13LimitAmount(partner)) {
            problems.add("PARTNE_13");
        }
        if (rule14RatePercent(partner)) {
            problems.add("PARTNE_14");
        }
        if (rule15FeeAmount(partner)) {
            problems.add("PARTNE_15");
        }
        if (rule16Score(partner)) {
            problems.add("PARTNE_16");
        }
        if (rule17Priority(partner)) {
            problems.add("PARTNE_17");
        }
        if (rule18Amount(partner)) {
            problems.add("PARTNE_18");
        }
        if (rule19Attempts(partner)) {
            problems.add("PARTNE_19");
        }
        if (rule20Term(partner)) {
            problems.add("PARTNE_20");
        }
        if (rule21LimitAmount(partner)) {
            problems.add("PARTNE_21");
        }
        if (rule22RatePercent(partner)) {
            problems.add("PARTNE_22");
        }
        if (rule23FeeAmount(partner)) {
            problems.add("PARTNE_23");
        }
        if (rule24Score(partner)) {
            problems.add("PARTNE_24");
        }
        if (rule25Priority(partner)) {
            problems.add("PARTNE_25");
        }
        if (rule26Amount(partner)) {
            problems.add("PARTNE_26");
        }
        if (rule27Attempts(partner)) {
            problems.add("PARTNE_27");
        }
        if (rule28Term(partner)) {
            problems.add("PARTNE_28");
        }
        if (rule29LimitAmount(partner)) {
            problems.add("PARTNE_29");
        }
        if (rule30RatePercent(partner)) {
            problems.add("PARTNE_30");
        }
        if (rule31FeeAmount(partner)) {
            problems.add("PARTNE_31");
        }
        if (rule32Score(partner)) {
            problems.add("PARTNE_32");
        }
        if (rule33Priority(partner)) {
            problems.add("PARTNE_33");
        }
        if (rule34Amount(partner)) {
            problems.add("PARTNE_34");
        }
        if (rule35Attempts(partner)) {
            problems.add("PARTNE_35");
        }
        if (rule36Term(partner)) {
            problems.add("PARTNE_36");
        }
        if (rule37LimitAmount(partner)) {
            problems.add("PARTNE_37");
        }
        if (rule38RatePercent(partner)) {
            problems.add("PARTNE_38");
        }
        if (rule39FeeAmount(partner)) {
            problems.add("PARTNE_39");
        }
        if (rule40Score(partner)) {
            problems.add("PARTNE_40");
        }
        if (rule41Priority(partner)) {
            problems.add("PARTNE_41");
        }
        if (rule42Amount(partner)) {
            problems.add("PARTNE_42");
        }
        if (rule43Attempts(partner)) {
            problems.add("PARTNE_43");
        }
        if (rule44Term(partner)) {
            problems.add("PARTNE_44");
        }
        if (rule45LimitAmount(partner)) {
            problems.add("PARTNE_45");
        }
        if (rule46RatePercent(partner)) {
            problems.add("PARTNE_46");
        }
        if (rule47FeeAmount(partner)) {
            problems.add("PARTNE_47");
        }
        if (rule48Score(partner)) {
            problems.add("PARTNE_48");
        }
        if (rule49Priority(partner)) {
            problems.add("PARTNE_49");
        }
        if (rule50Amount(partner)) {
            problems.add("PARTNE_50");
        }
        if (rule51Attempts(partner)) {
            problems.add("PARTNE_51");
        }
        if (rule52Term(partner)) {
            problems.add("PARTNE_52");
        }
        if (rule53LimitAmount(partner)) {
            problems.add("PARTNE_53");
        }
        if (rule54RatePercent(partner)) {
            problems.add("PARTNE_54");
        }
        if (rule55FeeAmount(partner)) {
            problems.add("PARTNE_55");
        }
        if (rule56Score(partner)) {
            problems.add("PARTNE_56");
        }
        if (rule57Priority(partner)) {
            problems.add("PARTNE_57");
        }
        if (rule58Amount(partner)) {
            problems.add("PARTNE_58");
        }
        if (rule59Attempts(partner)) {
            problems.add("PARTNE_59");
        }
        if (rule60Term(partner)) {
            problems.add("PARTNE_60");
        }
        if (rule61LimitAmount(partner)) {
            problems.add("PARTNE_61");
        }
        if (rule62RatePercent(partner)) {
            problems.add("PARTNE_62");
        }
        if (rule63FeeAmount(partner)) {
            problems.add("PARTNE_63");
        }
        if (rule64Score(partner)) {
            problems.add("PARTNE_64");
        }
        if (rule65Priority(partner)) {
            problems.add("PARTNE_65");
        }
        if (rule66Amount(partner)) {
            problems.add("PARTNE_66");
        }
        if (rule67Attempts(partner)) {
            problems.add("PARTNE_67");
        }
        if (rule68Term(partner)) {
            problems.add("PARTNE_68");
        }
        if (rule69LimitAmount(partner)) {
            problems.add("PARTNE_69");
        }
        if (rule70RatePercent(partner)) {
            problems.add("PARTNE_70");
        }
        if (rule71FeeAmount(partner)) {
            problems.add("PARTNE_71");
        }
        if (rule72Score(partner)) {
            problems.add("PARTNE_72");
        }
        if (rule73Priority(partner)) {
            problems.add("PARTNE_73");
        }
        if (rule74Amount(partner)) {
            problems.add("PARTNE_74");
        }
        if (rule75Attempts(partner)) {
            problems.add("PARTNE_75");
        }
        if (rule76Term(partner)) {
            problems.add("PARTNE_76");
        }
        if (rule77LimitAmount(partner)) {
            problems.add("PARTNE_77");
        }
        if (rule78RatePercent(partner)) {
            problems.add("PARTNE_78");
        }
        if (rule79FeeAmount(partner)) {
            problems.add("PARTNE_79");
        }
        if (rule80Score(partner)) {
            problems.add("PARTNE_80");
        }
        if (rule81Priority(partner)) {
            problems.add("PARTNE_81");
        }
        if (rule82Amount(partner)) {
            problems.add("PARTNE_82");
        }
        if (rule83Attempts(partner)) {
            problems.add("PARTNE_83");
        }
        if (rule84Term(partner)) {
            problems.add("PARTNE_84");
        }
        if (rule85LimitAmount(partner)) {
            problems.add("PARTNE_85");
        }
        if (rule86RatePercent(partner)) {
            problems.add("PARTNE_86");
        }
        if (rule87FeeAmount(partner)) {
            problems.add("PARTNE_87");
        }
        if (rule88Score(partner)) {
            problems.add("PARTNE_88");
        }
        if (rule89Priority(partner)) {
            problems.add("PARTNE_89");
        }
        if (rule90Amount(partner)) {
            problems.add("PARTNE_90");
        }
        if (rule91Attempts(partner)) {
            problems.add("PARTNE_91");
        }
        if (rule92Term(partner)) {
            problems.add("PARTNE_92");
        }
        if (rule93LimitAmount(partner)) {
            problems.add("PARTNE_93");
        }
        if (rule94RatePercent(partner)) {
            problems.add("PARTNE_94");
        }
        if (rule95FeeAmount(partner)) {
            problems.add("PARTNE_95");
        }
        if (rule96Score(partner)) {
            problems.add("PARTNE_96");
        }
        if (rule97Priority(partner)) {
            problems.add("PARTNE_97");
        }
        if (rule98Amount(partner)) {
            problems.add("PARTNE_98");
        }
        return problems;
    }

    /** PARTNE_01: priority >= 20. */
    boolean rule1Priority(Partner partner) {
        return partner.getPriority() >= 20;
    }

    /** PARTNE_02: amount >= 25000. */
    boolean rule2Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_03: attempts >= 19. */
    boolean rule3Attempts(Partner partner) {
        return partner.getAttempts() >= 19;
    }

    /** PARTNE_04: term >= 15. */
    boolean rule4Term(Partner partner) {
        return partner.getTerm() >= 15;
    }

    /** PARTNE_05: limitAmount > 5000. */
    boolean rule5LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_06: ratePercent > 29.27. */
    boolean rule6RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("29.27")) > 0;
    }

    /** PARTNE_07: feeAmount > 250. */
    boolean rule7FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_08: score >= 8. */
    boolean rule8Score(Partner partner) {
        return partner.getScore() >= 8;
    }

    /** PARTNE_09: priority >= 22. */
    boolean rule9Priority(Partner partner) {
        return partner.getPriority() >= 22;
    }

    /** PARTNE_10: amount >= 250. */
    boolean rule10Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_11: attempts < 29. */
    boolean rule11Attempts(Partner partner) {
        return partner.getAttempts() < 29;
    }

    /** PARTNE_12: term > 15. */
    boolean rule12Term(Partner partner) {
        return partner.getTerm() > 15;
    }

    /** PARTNE_13: limitAmount > 5000. */
    boolean rule13LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_14: ratePercent < 15.94. */
    boolean rule14RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("15.94")) < 0;
    }

    /** PARTNE_15: feeAmount >= 10000. */
    boolean rule15FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_16: score > 9. */
    boolean rule16Score(Partner partner) {
        return partner.getScore() > 9;
    }

    /** PARTNE_17: priority > 22. */
    boolean rule17Priority(Partner partner) {
        return partner.getPriority() > 22;
    }

    /** PARTNE_18: amount >= 5000. */
    boolean rule18Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_19: attempts < 20. */
    boolean rule19Attempts(Partner partner) {
        return partner.getAttempts() < 20;
    }

    /** PARTNE_20: term > 14. */
    boolean rule20Term(Partner partner) {
        return partner.getTerm() > 14;
    }

    /** PARTNE_21: limitAmount < 2500. */
    boolean rule21LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_22: ratePercent >= 8.86. */
    boolean rule22RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("8.86")) >= 0;
    }

    /** PARTNE_23: feeAmount >= 25000. */
    boolean rule23FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_24: score > 16. */
    boolean rule24Score(Partner partner) {
        return partner.getScore() > 16;
    }

    /** PARTNE_25: priority > 9. */
    boolean rule25Priority(Partner partner) {
        return partner.getPriority() > 9;
    }

    /** PARTNE_26: amount >= 500. */
    boolean rule26Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PARTNE_27: attempts > 37. */
    boolean rule27Attempts(Partner partner) {
        return partner.getAttempts() > 37;
    }

    /** PARTNE_28: term >= 36. */
    boolean rule28Term(Partner partner) {
        return partner.getTerm() >= 36;
    }

    /** PARTNE_29: limitAmount > 2500. */
    boolean rule29LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_30: ratePercent >= 1.3. */
    boolean rule30RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("1.3")) >= 0;
    }

    /** PARTNE_31: feeAmount < 25000. */
    boolean rule31FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PARTNE_32: score > 22. */
    boolean rule32Score(Partner partner) {
        return partner.getScore() > 22;
    }

    /** PARTNE_33: priority >= 12. */
    boolean rule33Priority(Partner partner) {
        return partner.getPriority() >= 12;
    }

    /** PARTNE_34: amount < 10000. */
    boolean rule34Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PARTNE_35: attempts > 39. */
    boolean rule35Attempts(Partner partner) {
        return partner.getAttempts() > 39;
    }

    /** PARTNE_36: term > 12. */
    boolean rule36Term(Partner partner) {
        return partner.getTerm() > 12;
    }

    /** PARTNE_37: limitAmount >= 2500. */
    boolean rule37LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_38: ratePercent < 1.41. */
    boolean rule38RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("1.41")) < 0;
    }

    /** PARTNE_39: feeAmount < 1000. */
    boolean rule39FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_40: score >= 26. */
    boolean rule40Score(Partner partner) {
        return partner.getScore() >= 26;
    }

    /** PARTNE_41: priority < 12. */
    boolean rule41Priority(Partner partner) {
        return partner.getPriority() < 12;
    }

    /** PARTNE_42: amount > 250. */
    boolean rule42Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_43: attempts >= 39. */
    boolean rule43Attempts(Partner partner) {
        return partner.getAttempts() >= 39;
    }

    /** PARTNE_44: term < 31. */
    boolean rule44Term(Partner partner) {
        return partner.getTerm() < 31;
    }

    /** PARTNE_45: limitAmount > 25000. */
    boolean rule45LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_46: ratePercent > 16.85. */
    boolean rule46RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("16.85")) > 0;
    }

    /** PARTNE_47: feeAmount < 10000. */
    boolean rule47FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PARTNE_48: score < 21. */
    boolean rule48Score(Partner partner) {
        return partner.getScore() < 21;
    }

    /** PARTNE_49: priority < 15. */
    boolean rule49Priority(Partner partner) {
        return partner.getPriority() < 15;
    }

    /** PARTNE_50: amount > 5000. */
    boolean rule50Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_51: attempts > 4. */
    boolean rule51Attempts(Partner partner) {
        return partner.getAttempts() > 4;
    }

    /** PARTNE_52: term < 7. */
    boolean rule52Term(Partner partner) {
        return partner.getTerm() < 7;
    }

    /** PARTNE_53: limitAmount > 250. */
    boolean rule53LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_54: ratePercent >= 14.6. */
    boolean rule54RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.6")) >= 0;
    }

    /** PARTNE_55: feeAmount < 5000. */
    boolean rule55FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_56: score > 9. */
    boolean rule56Score(Partner partner) {
        return partner.getScore() > 9;
    }

    /** PARTNE_57: priority < 35. */
    boolean rule57Priority(Partner partner) {
        return partner.getPriority() < 35;
    }

    /** PARTNE_58: amount >= 250. */
    boolean rule58Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_59: attempts >= 28. */
    boolean rule59Attempts(Partner partner) {
        return partner.getAttempts() >= 28;
    }

    /** PARTNE_60: term < 6. */
    boolean rule60Term(Partner partner) {
        return partner.getTerm() < 6;
    }

    /** PARTNE_61: limitAmount >= 5000. */
    boolean rule61LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_62: ratePercent > 12.65. */
    boolean rule62RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("12.65")) > 0;
    }

    /** PARTNE_63: feeAmount < 5000. */
    boolean rule63FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_64: score < 6. */
    boolean rule64Score(Partner partner) {
        return partner.getScore() < 6;
    }

    /** PARTNE_65: priority < 11. */
    boolean rule65Priority(Partner partner) {
        return partner.getPriority() < 11;
    }

    /** PARTNE_66: amount > 5000. */
    boolean rule66Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_67: attempts >= 7. */
    boolean rule67Attempts(Partner partner) {
        return partner.getAttempts() >= 7;
    }

    /** PARTNE_68: term > 3. */
    boolean rule68Term(Partner partner) {
        return partner.getTerm() > 3;
    }

    /** PARTNE_69: limitAmount < 1000. */
    boolean rule69LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_70: ratePercent < 21.29. */
    boolean rule70RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("21.29")) < 0;
    }

    /** PARTNE_71: feeAmount > 500. */
    boolean rule71FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_72: score >= 21. */
    boolean rule72Score(Partner partner) {
        return partner.getScore() >= 21;
    }

    /** PARTNE_73: priority > 27. */
    boolean rule73Priority(Partner partner) {
        return partner.getPriority() > 27;
    }

    /** PARTNE_74: amount > 10000. */
    boolean rule74Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PARTNE_75: attempts < 27. */
    boolean rule75Attempts(Partner partner) {
        return partner.getAttempts() < 27;
    }

    /** PARTNE_76: term > 19. */
    boolean rule76Term(Partner partner) {
        return partner.getTerm() > 19;
    }

    /** PARTNE_77: limitAmount > 1000. */
    boolean rule77LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_78: ratePercent < 1.27. */
    boolean rule78RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("1.27")) < 0;
    }

    /** PARTNE_79: feeAmount < 5000. */
    boolean rule79FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_80: score < 22. */
    boolean rule80Score(Partner partner) {
        return partner.getScore() < 22;
    }

    /** PARTNE_81: priority >= 2. */
    boolean rule81Priority(Partner partner) {
        return partner.getPriority() >= 2;
    }

    /** PARTNE_82: amount > 25000. */
    boolean rule82Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_83: attempts > 18. */
    boolean rule83Attempts(Partner partner) {
        return partner.getAttempts() > 18;
    }

    /** PARTNE_84: term >= 24. */
    boolean rule84Term(Partner partner) {
        return partner.getTerm() >= 24;
    }

    /** PARTNE_85: limitAmount < 250. */
    boolean rule85LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PARTNE_86: ratePercent > 1.87. */
    boolean rule86RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("1.87")) > 0;
    }

    /** PARTNE_87: feeAmount > 500. */
    boolean rule87FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_88: score < 31. */
    boolean rule88Score(Partner partner) {
        return partner.getScore() < 31;
    }

    /** PARTNE_89: priority < 18. */
    boolean rule89Priority(Partner partner) {
        return partner.getPriority() < 18;
    }

    /** PARTNE_90: amount > 2500. */
    boolean rule90Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_91: attempts >= 10. */
    boolean rule91Attempts(Partner partner) {
        return partner.getAttempts() >= 10;
    }

    /** PARTNE_92: term >= 18. */
    boolean rule92Term(Partner partner) {
        return partner.getTerm() >= 18;
    }

    /** PARTNE_93: limitAmount > 1000. */
    boolean rule93LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_94: ratePercent > 6.38. */
    boolean rule94RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("6.38")) > 0;
    }

    /** PARTNE_95: feeAmount < 2500. */
    boolean rule95FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_96: score >= 23. */
    boolean rule96Score(Partner partner) {
        return partner.getScore() >= 23;
    }

    /** PARTNE_97: priority < 3. */
    boolean rule97Priority(Partner partner) {
        return partner.getPriority() < 3;
    }

    /** PARTNE_98: amount > 250. */
    boolean rule98Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) > 0;
    }
}
