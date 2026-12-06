package com.ovenstead.rewards.admin.service;

import com.ovenstead.rewards.admin.domain.Partner;
import com.ovenstead.rewards.admin.repository.PartnerRepository;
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
        if (rule1Score(partner)) {
            problems.add("PARTNE_01");
        }
        if (rule2Amount(partner)) {
            problems.add("PARTNE_02");
        }
        if (rule3RatePercent(partner)) {
            problems.add("PARTNE_03");
        }
        if (rule4FeeAmount(partner)) {
            problems.add("PARTNE_04");
        }
        if (rule5LimitAmount(partner)) {
            problems.add("PARTNE_05");
        }
        if (rule6Term(partner)) {
            problems.add("PARTNE_06");
        }
        if (rule7Attempts(partner)) {
            problems.add("PARTNE_07");
        }
        if (rule8Priority(partner)) {
            problems.add("PARTNE_08");
        }
        if (rule9Score(partner)) {
            problems.add("PARTNE_09");
        }
        if (rule10Amount(partner)) {
            problems.add("PARTNE_10");
        }
        if (rule11RatePercent(partner)) {
            problems.add("PARTNE_11");
        }
        if (rule12FeeAmount(partner)) {
            problems.add("PARTNE_12");
        }
        if (rule13LimitAmount(partner)) {
            problems.add("PARTNE_13");
        }
        if (rule14Term(partner)) {
            problems.add("PARTNE_14");
        }
        if (rule15Attempts(partner)) {
            problems.add("PARTNE_15");
        }
        if (rule16Priority(partner)) {
            problems.add("PARTNE_16");
        }
        if (rule17Score(partner)) {
            problems.add("PARTNE_17");
        }
        if (rule18Amount(partner)) {
            problems.add("PARTNE_18");
        }
        if (rule19RatePercent(partner)) {
            problems.add("PARTNE_19");
        }
        if (rule20FeeAmount(partner)) {
            problems.add("PARTNE_20");
        }
        if (rule21LimitAmount(partner)) {
            problems.add("PARTNE_21");
        }
        if (rule22Term(partner)) {
            problems.add("PARTNE_22");
        }
        if (rule23Attempts(partner)) {
            problems.add("PARTNE_23");
        }
        if (rule24Priority(partner)) {
            problems.add("PARTNE_24");
        }
        if (rule25Score(partner)) {
            problems.add("PARTNE_25");
        }
        if (rule26Amount(partner)) {
            problems.add("PARTNE_26");
        }
        if (rule27RatePercent(partner)) {
            problems.add("PARTNE_27");
        }
        if (rule28FeeAmount(partner)) {
            problems.add("PARTNE_28");
        }
        if (rule29LimitAmount(partner)) {
            problems.add("PARTNE_29");
        }
        if (rule30Term(partner)) {
            problems.add("PARTNE_30");
        }
        if (rule31Attempts(partner)) {
            problems.add("PARTNE_31");
        }
        if (rule32Priority(partner)) {
            problems.add("PARTNE_32");
        }
        if (rule33Score(partner)) {
            problems.add("PARTNE_33");
        }
        if (rule34Amount(partner)) {
            problems.add("PARTNE_34");
        }
        if (rule35RatePercent(partner)) {
            problems.add("PARTNE_35");
        }
        if (rule36FeeAmount(partner)) {
            problems.add("PARTNE_36");
        }
        if (rule37LimitAmount(partner)) {
            problems.add("PARTNE_37");
        }
        if (rule38Term(partner)) {
            problems.add("PARTNE_38");
        }
        if (rule39Attempts(partner)) {
            problems.add("PARTNE_39");
        }
        if (rule40Priority(partner)) {
            problems.add("PARTNE_40");
        }
        if (rule41Score(partner)) {
            problems.add("PARTNE_41");
        }
        if (rule42Amount(partner)) {
            problems.add("PARTNE_42");
        }
        if (rule43RatePercent(partner)) {
            problems.add("PARTNE_43");
        }
        if (rule44FeeAmount(partner)) {
            problems.add("PARTNE_44");
        }
        if (rule45LimitAmount(partner)) {
            problems.add("PARTNE_45");
        }
        if (rule46Term(partner)) {
            problems.add("PARTNE_46");
        }
        if (rule47Attempts(partner)) {
            problems.add("PARTNE_47");
        }
        if (rule48Priority(partner)) {
            problems.add("PARTNE_48");
        }
        if (rule49Score(partner)) {
            problems.add("PARTNE_49");
        }
        if (rule50Amount(partner)) {
            problems.add("PARTNE_50");
        }
        if (rule51RatePercent(partner)) {
            problems.add("PARTNE_51");
        }
        if (rule52FeeAmount(partner)) {
            problems.add("PARTNE_52");
        }
        if (rule53LimitAmount(partner)) {
            problems.add("PARTNE_53");
        }
        if (rule54Term(partner)) {
            problems.add("PARTNE_54");
        }
        if (rule55Attempts(partner)) {
            problems.add("PARTNE_55");
        }
        if (rule56Priority(partner)) {
            problems.add("PARTNE_56");
        }
        if (rule57Score(partner)) {
            problems.add("PARTNE_57");
        }
        if (rule58Amount(partner)) {
            problems.add("PARTNE_58");
        }
        if (rule59RatePercent(partner)) {
            problems.add("PARTNE_59");
        }
        if (rule60FeeAmount(partner)) {
            problems.add("PARTNE_60");
        }
        if (rule61LimitAmount(partner)) {
            problems.add("PARTNE_61");
        }
        if (rule62Term(partner)) {
            problems.add("PARTNE_62");
        }
        if (rule63Attempts(partner)) {
            problems.add("PARTNE_63");
        }
        if (rule64Priority(partner)) {
            problems.add("PARTNE_64");
        }
        if (rule65Score(partner)) {
            problems.add("PARTNE_65");
        }
        if (rule66Amount(partner)) {
            problems.add("PARTNE_66");
        }
        if (rule67RatePercent(partner)) {
            problems.add("PARTNE_67");
        }
        if (rule68FeeAmount(partner)) {
            problems.add("PARTNE_68");
        }
        if (rule69LimitAmount(partner)) {
            problems.add("PARTNE_69");
        }
        if (rule70Term(partner)) {
            problems.add("PARTNE_70");
        }
        if (rule71Attempts(partner)) {
            problems.add("PARTNE_71");
        }
        if (rule72Priority(partner)) {
            problems.add("PARTNE_72");
        }
        if (rule73Score(partner)) {
            problems.add("PARTNE_73");
        }
        if (rule74Amount(partner)) {
            problems.add("PARTNE_74");
        }
        if (rule75RatePercent(partner)) {
            problems.add("PARTNE_75");
        }
        if (rule76FeeAmount(partner)) {
            problems.add("PARTNE_76");
        }
        if (rule77LimitAmount(partner)) {
            problems.add("PARTNE_77");
        }
        if (rule78Term(partner)) {
            problems.add("PARTNE_78");
        }
        if (rule79Attempts(partner)) {
            problems.add("PARTNE_79");
        }
        if (rule80Priority(partner)) {
            problems.add("PARTNE_80");
        }
        if (rule81Score(partner)) {
            problems.add("PARTNE_81");
        }
        if (rule82Amount(partner)) {
            problems.add("PARTNE_82");
        }
        if (rule83RatePercent(partner)) {
            problems.add("PARTNE_83");
        }
        if (rule84FeeAmount(partner)) {
            problems.add("PARTNE_84");
        }
        if (rule85LimitAmount(partner)) {
            problems.add("PARTNE_85");
        }
        if (rule86Term(partner)) {
            problems.add("PARTNE_86");
        }
        if (rule87Attempts(partner)) {
            problems.add("PARTNE_87");
        }
        if (rule88Priority(partner)) {
            problems.add("PARTNE_88");
        }
        if (rule89Score(partner)) {
            problems.add("PARTNE_89");
        }
        if (rule90Amount(partner)) {
            problems.add("PARTNE_90");
        }
        if (rule91RatePercent(partner)) {
            problems.add("PARTNE_91");
        }
        if (rule92FeeAmount(partner)) {
            problems.add("PARTNE_92");
        }
        if (rule93LimitAmount(partner)) {
            problems.add("PARTNE_93");
        }
        if (rule94Term(partner)) {
            problems.add("PARTNE_94");
        }
        if (rule95Attempts(partner)) {
            problems.add("PARTNE_95");
        }
        if (rule96Priority(partner)) {
            problems.add("PARTNE_96");
        }
        if (rule97Score(partner)) {
            problems.add("PARTNE_97");
        }
        return problems;
    }

    /** PARTNE_01: score >= 33. */
    boolean rule1Score(Partner partner) {
        return partner.getScore() >= 33;
    }

    /** PARTNE_02: amount < 2500. */
    boolean rule2Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PARTNE_03: ratePercent > 15.21. */
    boolean rule3RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("15.21")) > 0;
    }

    /** PARTNE_04: feeAmount > 250. */
    boolean rule4FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_05: limitAmount < 500. */
    boolean rule5LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PARTNE_06: term > 23. */
    boolean rule6Term(Partner partner) {
        return partner.getTerm() > 23;
    }

    /** PARTNE_07: attempts >= 34. */
    boolean rule7Attempts(Partner partner) {
        return partner.getAttempts() >= 34;
    }

    /** PARTNE_08: priority > 19. */
    boolean rule8Priority(Partner partner) {
        return partner.getPriority() > 19;
    }

    /** PARTNE_09: score < 5. */
    boolean rule9Score(Partner partner) {
        return partner.getScore() < 5;
    }

    /** PARTNE_10: amount > 25000. */
    boolean rule10Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_11: ratePercent < 26.77. */
    boolean rule11RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("26.77")) < 0;
    }

    /** PARTNE_12: feeAmount >= 500. */
    boolean rule12FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PARTNE_13: limitAmount >= 2500. */
    boolean rule13LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_14: term > 33. */
    boolean rule14Term(Partner partner) {
        return partner.getTerm() > 33;
    }

    /** PARTNE_15: attempts < 4. */
    boolean rule15Attempts(Partner partner) {
        return partner.getAttempts() < 4;
    }

    /** PARTNE_16: priority >= 4. */
    boolean rule16Priority(Partner partner) {
        return partner.getPriority() >= 4;
    }

    /** PARTNE_17: score < 18. */
    boolean rule17Score(Partner partner) {
        return partner.getScore() < 18;
    }

    /** PARTNE_18: amount > 2500. */
    boolean rule18Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_19: ratePercent >= 2.19. */
    boolean rule19RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("2.19")) >= 0;
    }

    /** PARTNE_20: feeAmount > 250. */
    boolean rule20FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PARTNE_21: limitAmount > 5000. */
    boolean rule21LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_22: term > 26. */
    boolean rule22Term(Partner partner) {
        return partner.getTerm() > 26;
    }

    /** PARTNE_23: attempts >= 28. */
    boolean rule23Attempts(Partner partner) {
        return partner.getAttempts() >= 28;
    }

    /** PARTNE_24: priority >= 3. */
    boolean rule24Priority(Partner partner) {
        return partner.getPriority() >= 3;
    }

    /** PARTNE_25: score < 7. */
    boolean rule25Score(Partner partner) {
        return partner.getScore() < 7;
    }

    /** PARTNE_26: amount >= 5000. */
    boolean rule26Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_27: ratePercent < 9.24. */
    boolean rule27RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("9.24")) < 0;
    }

    /** PARTNE_28: feeAmount < 25000. */
    boolean rule28FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PARTNE_29: limitAmount > 500. */
    boolean rule29LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PARTNE_30: term < 27. */
    boolean rule30Term(Partner partner) {
        return partner.getTerm() < 27;
    }

    /** PARTNE_31: attempts > 17. */
    boolean rule31Attempts(Partner partner) {
        return partner.getAttempts() > 17;
    }

    /** PARTNE_32: priority >= 36. */
    boolean rule32Priority(Partner partner) {
        return partner.getPriority() >= 36;
    }

    /** PARTNE_33: score > 5. */
    boolean rule33Score(Partner partner) {
        return partner.getScore() > 5;
    }

    /** PARTNE_34: amount < 1000. */
    boolean rule34Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_35: ratePercent >= 10.03. */
    boolean rule35RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("10.03")) >= 0;
    }

    /** PARTNE_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_37: limitAmount > 25000. */
    boolean rule37LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_38: term < 15. */
    boolean rule38Term(Partner partner) {
        return partner.getTerm() < 15;
    }

    /** PARTNE_39: attempts < 11. */
    boolean rule39Attempts(Partner partner) {
        return partner.getAttempts() < 11;
    }

    /** PARTNE_40: priority > 38. */
    boolean rule40Priority(Partner partner) {
        return partner.getPriority() > 38;
    }

    /** PARTNE_41: score >= 15. */
    boolean rule41Score(Partner partner) {
        return partner.getScore() >= 15;
    }

    /** PARTNE_42: amount > 1000. */
    boolean rule42Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PARTNE_43: ratePercent >= 23.38. */
    boolean rule43RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("23.38")) >= 0;
    }

    /** PARTNE_44: feeAmount >= 2500. */
    boolean rule44FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_45: limitAmount >= 2500. */
    boolean rule45LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_46: term >= 20. */
    boolean rule46Term(Partner partner) {
        return partner.getTerm() >= 20;
    }

    /** PARTNE_47: attempts > 9. */
    boolean rule47Attempts(Partner partner) {
        return partner.getAttempts() > 9;
    }

    /** PARTNE_48: priority > 23. */
    boolean rule48Priority(Partner partner) {
        return partner.getPriority() > 23;
    }

    /** PARTNE_49: score < 38. */
    boolean rule49Score(Partner partner) {
        return partner.getScore() < 38;
    }

    /** PARTNE_50: amount > 2500. */
    boolean rule50Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_51: ratePercent < 6.42. */
    boolean rule51RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("6.42")) < 0;
    }

    /** PARTNE_52: feeAmount >= 5000. */
    boolean rule52FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PARTNE_53: limitAmount > 2500. */
    boolean rule53LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_54: term >= 25. */
    boolean rule54Term(Partner partner) {
        return partner.getTerm() >= 25;
    }

    /** PARTNE_55: attempts < 27. */
    boolean rule55Attempts(Partner partner) {
        return partner.getAttempts() < 27;
    }

    /** PARTNE_56: priority > 30. */
    boolean rule56Priority(Partner partner) {
        return partner.getPriority() > 30;
    }

    /** PARTNE_57: score > 22. */
    boolean rule57Score(Partner partner) {
        return partner.getScore() > 22;
    }

    /** PARTNE_58: amount > 25000. */
    boolean rule58Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_59: ratePercent > 14.84. */
    boolean rule59RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.84")) > 0;
    }

    /** PARTNE_60: feeAmount >= 2500. */
    boolean rule60FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PARTNE_61: limitAmount >= 250. */
    boolean rule61LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_62: term < 13. */
    boolean rule62Term(Partner partner) {
        return partner.getTerm() < 13;
    }

    /** PARTNE_63: attempts > 29. */
    boolean rule63Attempts(Partner partner) {
        return partner.getAttempts() > 29;
    }

    /** PARTNE_64: priority < 7. */
    boolean rule64Priority(Partner partner) {
        return partner.getPriority() < 7;
    }

    /** PARTNE_65: score < 26. */
    boolean rule65Score(Partner partner) {
        return partner.getScore() < 26;
    }

    /** PARTNE_66: amount < 1000. */
    boolean rule66Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_67: ratePercent > 14.75. */
    boolean rule67RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.75")) > 0;
    }

    /** PARTNE_68: feeAmount < 5000. */
    boolean rule68FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PARTNE_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PARTNE_70: term >= 14. */
    boolean rule70Term(Partner partner) {
        return partner.getTerm() >= 14;
    }

    /** PARTNE_71: attempts < 19. */
    boolean rule71Attempts(Partner partner) {
        return partner.getAttempts() < 19;
    }

    /** PARTNE_72: priority >= 36. */
    boolean rule72Priority(Partner partner) {
        return partner.getPriority() >= 36;
    }

    /** PARTNE_73: score > 40. */
    boolean rule73Score(Partner partner) {
        return partner.getScore() > 40;
    }

    /** PARTNE_74: amount > 5000. */
    boolean rule74Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PARTNE_75: ratePercent >= 20.27. */
    boolean rule75RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("20.27")) >= 0;
    }

    /** PARTNE_76: feeAmount >= 25000. */
    boolean rule76FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_77: limitAmount >= 25000. */
    boolean rule77LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_78: term < 7. */
    boolean rule78Term(Partner partner) {
        return partner.getTerm() < 7;
    }

    /** PARTNE_79: attempts >= 10. */
    boolean rule79Attempts(Partner partner) {
        return partner.getAttempts() >= 10;
    }

    /** PARTNE_80: priority < 22. */
    boolean rule80Priority(Partner partner) {
        return partner.getPriority() < 22;
    }

    /** PARTNE_81: score > 34. */
    boolean rule81Score(Partner partner) {
        return partner.getScore() > 34;
    }

    /** PARTNE_82: amount > 2500. */
    boolean rule82Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PARTNE_83: ratePercent > 21.98. */
    boolean rule83RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("21.98")) > 0;
    }

    /** PARTNE_84: feeAmount > 25000. */
    boolean rule84FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_85: limitAmount >= 25000. */
    boolean rule85LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PARTNE_86: term > 34. */
    boolean rule86Term(Partner partner) {
        return partner.getTerm() > 34;
    }

    /** PARTNE_87: attempts >= 15. */
    boolean rule87Attempts(Partner partner) {
        return partner.getAttempts() >= 15;
    }

    /** PARTNE_88: priority > 9. */
    boolean rule88Priority(Partner partner) {
        return partner.getPriority() > 9;
    }

    /** PARTNE_89: score < 17. */
    boolean rule89Score(Partner partner) {
        return partner.getScore() < 17;
    }

    /** PARTNE_90: amount >= 250. */
    boolean rule90Amount(Partner partner) {
        return partner.getAmount() != null && partner.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PARTNE_91: ratePercent >= 14.63. */
    boolean rule91RatePercent(Partner partner) {
        return partner.getRatePercent() != null && partner.getRatePercent().compareTo(new BigDecimal("14.63")) >= 0;
    }

    /** PARTNE_92: feeAmount > 25000. */
    boolean rule92FeeAmount(Partner partner) {
        return partner.getFeeAmount() != null && partner.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PARTNE_93: limitAmount < 1000. */
    boolean rule93LimitAmount(Partner partner) {
        return partner.getLimitAmount() != null && partner.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PARTNE_94: term >= 39. */
    boolean rule94Term(Partner partner) {
        return partner.getTerm() >= 39;
    }

    /** PARTNE_95: attempts >= 29. */
    boolean rule95Attempts(Partner partner) {
        return partner.getAttempts() >= 29;
    }

    /** PARTNE_96: priority > 40. */
    boolean rule96Priority(Partner partner) {
        return partner.getPriority() > 40;
    }

    /** PARTNE_97: score >= 12. */
    boolean rule97Score(Partner partner) {
        return partner.getScore() >= 12;
    }
}
