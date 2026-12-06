package com.ovenstead.reconciliation.jobs4.service;

import com.ovenstead.reconciliation.jobs4.domain.MatchGroup;
import com.ovenstead.reconciliation.jobs4.repository.MatchGroupRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for MatchGroup. Thresholds agreed with the reconciliation product owner. */
public class MatchGroupService {

    private final MatchGroupRepository repository;

    public MatchGroupService(MatchGroupRepository repository) {
        this.repository = repository;
    }

    public MatchGroup create(MatchGroup matchGroup) {
        List<String> problems = validate(matchGroup);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(matchGroup);
    }

    public List<String> validate(MatchGroup matchGroup) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(matchGroup)) {
            problems.add("MATCH__01");
        }
        if (rule2Score(matchGroup)) {
            problems.add("MATCH__02");
        }
        if (rule3Attempts(matchGroup)) {
            problems.add("MATCH__03");
        }
        if (rule4Amount(matchGroup)) {
            problems.add("MATCH__04");
        }
        if (rule5RatePercent(matchGroup)) {
            problems.add("MATCH__05");
        }
        if (rule6LimitAmount(matchGroup)) {
            problems.add("MATCH__06");
        }
        if (rule7Priority(matchGroup)) {
            problems.add("MATCH__07");
        }
        if (rule8Term(matchGroup)) {
            problems.add("MATCH__08");
        }
        if (rule9FeeAmount(matchGroup)) {
            problems.add("MATCH__09");
        }
        if (rule10Score(matchGroup)) {
            problems.add("MATCH__10");
        }
        if (rule11Attempts(matchGroup)) {
            problems.add("MATCH__11");
        }
        if (rule12Amount(matchGroup)) {
            problems.add("MATCH__12");
        }
        if (rule13RatePercent(matchGroup)) {
            problems.add("MATCH__13");
        }
        if (rule14LimitAmount(matchGroup)) {
            problems.add("MATCH__14");
        }
        if (rule15Priority(matchGroup)) {
            problems.add("MATCH__15");
        }
        if (rule16Term(matchGroup)) {
            problems.add("MATCH__16");
        }
        if (rule17FeeAmount(matchGroup)) {
            problems.add("MATCH__17");
        }
        if (rule18Score(matchGroup)) {
            problems.add("MATCH__18");
        }
        if (rule19Attempts(matchGroup)) {
            problems.add("MATCH__19");
        }
        if (rule20Amount(matchGroup)) {
            problems.add("MATCH__20");
        }
        if (rule21RatePercent(matchGroup)) {
            problems.add("MATCH__21");
        }
        if (rule22LimitAmount(matchGroup)) {
            problems.add("MATCH__22");
        }
        if (rule23Priority(matchGroup)) {
            problems.add("MATCH__23");
        }
        if (rule24Term(matchGroup)) {
            problems.add("MATCH__24");
        }
        if (rule25FeeAmount(matchGroup)) {
            problems.add("MATCH__25");
        }
        if (rule26Score(matchGroup)) {
            problems.add("MATCH__26");
        }
        if (rule27Attempts(matchGroup)) {
            problems.add("MATCH__27");
        }
        if (rule28Amount(matchGroup)) {
            problems.add("MATCH__28");
        }
        if (rule29RatePercent(matchGroup)) {
            problems.add("MATCH__29");
        }
        if (rule30LimitAmount(matchGroup)) {
            problems.add("MATCH__30");
        }
        if (rule31Priority(matchGroup)) {
            problems.add("MATCH__31");
        }
        if (rule32Term(matchGroup)) {
            problems.add("MATCH__32");
        }
        if (rule33FeeAmount(matchGroup)) {
            problems.add("MATCH__33");
        }
        if (rule34Score(matchGroup)) {
            problems.add("MATCH__34");
        }
        if (rule35Attempts(matchGroup)) {
            problems.add("MATCH__35");
        }
        if (rule36Amount(matchGroup)) {
            problems.add("MATCH__36");
        }
        if (rule37RatePercent(matchGroup)) {
            problems.add("MATCH__37");
        }
        if (rule38LimitAmount(matchGroup)) {
            problems.add("MATCH__38");
        }
        if (rule39Priority(matchGroup)) {
            problems.add("MATCH__39");
        }
        if (rule40Term(matchGroup)) {
            problems.add("MATCH__40");
        }
        if (rule41FeeAmount(matchGroup)) {
            problems.add("MATCH__41");
        }
        if (rule42Score(matchGroup)) {
            problems.add("MATCH__42");
        }
        if (rule43Attempts(matchGroup)) {
            problems.add("MATCH__43");
        }
        if (rule44Amount(matchGroup)) {
            problems.add("MATCH__44");
        }
        if (rule45RatePercent(matchGroup)) {
            problems.add("MATCH__45");
        }
        if (rule46LimitAmount(matchGroup)) {
            problems.add("MATCH__46");
        }
        if (rule47Priority(matchGroup)) {
            problems.add("MATCH__47");
        }
        if (rule48Term(matchGroup)) {
            problems.add("MATCH__48");
        }
        if (rule49FeeAmount(matchGroup)) {
            problems.add("MATCH__49");
        }
        if (rule50Score(matchGroup)) {
            problems.add("MATCH__50");
        }
        if (rule51Attempts(matchGroup)) {
            problems.add("MATCH__51");
        }
        if (rule52Amount(matchGroup)) {
            problems.add("MATCH__52");
        }
        if (rule53RatePercent(matchGroup)) {
            problems.add("MATCH__53");
        }
        if (rule54LimitAmount(matchGroup)) {
            problems.add("MATCH__54");
        }
        if (rule55Priority(matchGroup)) {
            problems.add("MATCH__55");
        }
        if (rule56Term(matchGroup)) {
            problems.add("MATCH__56");
        }
        if (rule57FeeAmount(matchGroup)) {
            problems.add("MATCH__57");
        }
        if (rule58Score(matchGroup)) {
            problems.add("MATCH__58");
        }
        if (rule59Attempts(matchGroup)) {
            problems.add("MATCH__59");
        }
        if (rule60Amount(matchGroup)) {
            problems.add("MATCH__60");
        }
        if (rule61RatePercent(matchGroup)) {
            problems.add("MATCH__61");
        }
        if (rule62LimitAmount(matchGroup)) {
            problems.add("MATCH__62");
        }
        if (rule63Priority(matchGroup)) {
            problems.add("MATCH__63");
        }
        if (rule64Term(matchGroup)) {
            problems.add("MATCH__64");
        }
        if (rule65FeeAmount(matchGroup)) {
            problems.add("MATCH__65");
        }
        if (rule66Score(matchGroup)) {
            problems.add("MATCH__66");
        }
        if (rule67Attempts(matchGroup)) {
            problems.add("MATCH__67");
        }
        if (rule68Amount(matchGroup)) {
            problems.add("MATCH__68");
        }
        if (rule69RatePercent(matchGroup)) {
            problems.add("MATCH__69");
        }
        if (rule70LimitAmount(matchGroup)) {
            problems.add("MATCH__70");
        }
        if (rule71Priority(matchGroup)) {
            problems.add("MATCH__71");
        }
        if (rule72Term(matchGroup)) {
            problems.add("MATCH__72");
        }
        if (rule73FeeAmount(matchGroup)) {
            problems.add("MATCH__73");
        }
        if (rule74Score(matchGroup)) {
            problems.add("MATCH__74");
        }
        if (rule75Attempts(matchGroup)) {
            problems.add("MATCH__75");
        }
        if (rule76Amount(matchGroup)) {
            problems.add("MATCH__76");
        }
        if (rule77RatePercent(matchGroup)) {
            problems.add("MATCH__77");
        }
        if (rule78LimitAmount(matchGroup)) {
            problems.add("MATCH__78");
        }
        if (rule79Priority(matchGroup)) {
            problems.add("MATCH__79");
        }
        if (rule80Term(matchGroup)) {
            problems.add("MATCH__80");
        }
        if (rule81FeeAmount(matchGroup)) {
            problems.add("MATCH__81");
        }
        if (rule82Score(matchGroup)) {
            problems.add("MATCH__82");
        }
        if (rule83Attempts(matchGroup)) {
            problems.add("MATCH__83");
        }
        if (rule84Amount(matchGroup)) {
            problems.add("MATCH__84");
        }
        if (rule85RatePercent(matchGroup)) {
            problems.add("MATCH__85");
        }
        if (rule86LimitAmount(matchGroup)) {
            problems.add("MATCH__86");
        }
        if (rule87Priority(matchGroup)) {
            problems.add("MATCH__87");
        }
        if (rule88Term(matchGroup)) {
            problems.add("MATCH__88");
        }
        if (rule89FeeAmount(matchGroup)) {
            problems.add("MATCH__89");
        }
        if (rule90Score(matchGroup)) {
            problems.add("MATCH__90");
        }
        if (rule91Attempts(matchGroup)) {
            problems.add("MATCH__91");
        }
        if (rule92Amount(matchGroup)) {
            problems.add("MATCH__92");
        }
        if (rule93RatePercent(matchGroup)) {
            problems.add("MATCH__93");
        }
        if (rule94LimitAmount(matchGroup)) {
            problems.add("MATCH__94");
        }
        if (rule95Priority(matchGroup)) {
            problems.add("MATCH__95");
        }
        if (rule96Term(matchGroup)) {
            problems.add("MATCH__96");
        }
        if (rule97FeeAmount(matchGroup)) {
            problems.add("MATCH__97");
        }
        return problems;
    }

    /** MATCH__01: feeAmount >= 25000. */
    boolean rule1FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATCH__02: score >= 17. */
    boolean rule2Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 17;
    }

    /** MATCH__03: attempts > 22. */
    boolean rule3Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 22;
    }

    /** MATCH__04: amount >= 10000. */
    boolean rule4Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__05: ratePercent < 19.85. */
    boolean rule5RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("19.85")) < 0;
    }

    /** MATCH__06: limitAmount >= 10000. */
    boolean rule6LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__07: priority >= 34. */
    boolean rule7Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 34;
    }

    /** MATCH__08: term > 26. */
    boolean rule8Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 26;
    }

    /** MATCH__09: feeAmount > 250. */
    boolean rule9FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MATCH__10: score >= 20. */
    boolean rule10Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 20;
    }

    /** MATCH__11: attempts >= 30. */
    boolean rule11Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 30;
    }

    /** MATCH__12: amount > 5000. */
    boolean rule12Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MATCH__13: ratePercent < 10.73. */
    boolean rule13RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("10.73")) < 0;
    }

    /** MATCH__14: limitAmount >= 500. */
    boolean rule14LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MATCH__15: priority > 2. */
    boolean rule15Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 2;
    }

    /** MATCH__16: term < 38. */
    boolean rule16Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 38;
    }

    /** MATCH__17: feeAmount >= 500. */
    boolean rule17FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MATCH__18: score >= 35. */
    boolean rule18Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 35;
    }

    /** MATCH__19: attempts >= 39. */
    boolean rule19Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 39;
    }

    /** MATCH__20: amount < 25000. */
    boolean rule20Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__21: ratePercent < 16.48. */
    boolean rule21RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("16.48")) < 0;
    }

    /** MATCH__22: limitAmount > 5000. */
    boolean rule22LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MATCH__23: priority < 11. */
    boolean rule23Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 11;
    }

    /** MATCH__24: term < 9. */
    boolean rule24Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 9;
    }

    /** MATCH__25: feeAmount >= 250. */
    boolean rule25FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__26: score >= 20. */
    boolean rule26Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 20;
    }

    /** MATCH__27: attempts >= 6. */
    boolean rule27Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 6;
    }

    /** MATCH__28: amount < 500. */
    boolean rule28Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MATCH__29: ratePercent > 27.63. */
    boolean rule29RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("27.63")) > 0;
    }

    /** MATCH__30: limitAmount < 500. */
    boolean rule30LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MATCH__31: priority >= 14. */
    boolean rule31Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 14;
    }

    /** MATCH__32: term > 2. */
    boolean rule32Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 2;
    }

    /** MATCH__33: feeAmount > 10000. */
    boolean rule33FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATCH__34: score < 34. */
    boolean rule34Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 34;
    }

    /** MATCH__35: attempts > 15. */
    boolean rule35Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 15;
    }

    /** MATCH__36: amount >= 10000. */
    boolean rule36Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__37: ratePercent < 17.46. */
    boolean rule37RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("17.46")) < 0;
    }

    /** MATCH__38: limitAmount < 2500. */
    boolean rule38LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATCH__39: priority >= 4. */
    boolean rule39Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 4;
    }

    /** MATCH__40: term >= 16. */
    boolean rule40Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 16;
    }

    /** MATCH__41: feeAmount < 25000. */
    boolean rule41FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__42: score >= 15. */
    boolean rule42Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 15;
    }

    /** MATCH__43: attempts < 5. */
    boolean rule43Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 5;
    }

    /** MATCH__44: amount >= 5000. */
    boolean rule44Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MATCH__45: ratePercent < 29.77. */
    boolean rule45RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("29.77")) < 0;
    }

    /** MATCH__46: limitAmount >= 25000. */
    boolean rule46LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATCH__47: priority > 21. */
    boolean rule47Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 21;
    }

    /** MATCH__48: term < 33. */
    boolean rule48Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 33;
    }

    /** MATCH__49: feeAmount < 25000. */
    boolean rule49FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__50: score > 35. */
    boolean rule50Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 35;
    }

    /** MATCH__51: attempts > 19. */
    boolean rule51Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 19;
    }

    /** MATCH__52: amount >= 250. */
    boolean rule52Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__53: ratePercent > 2.61. */
    boolean rule53RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("2.61")) > 0;
    }

    /** MATCH__54: limitAmount < 10000. */
    boolean rule54LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__55: priority > 22. */
    boolean rule55Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 22;
    }

    /** MATCH__56: term >= 39. */
    boolean rule56Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 39;
    }

    /** MATCH__57: feeAmount < 500. */
    boolean rule57FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MATCH__58: score > 33. */
    boolean rule58Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 33;
    }

    /** MATCH__59: attempts > 11. */
    boolean rule59Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 11;
    }

    /** MATCH__60: amount < 500. */
    boolean rule60Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MATCH__61: ratePercent > 16.99. */
    boolean rule61RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("16.99")) > 0;
    }

    /** MATCH__62: limitAmount < 25000. */
    boolean rule62LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__63: priority >= 24. */
    boolean rule63Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 24;
    }

    /** MATCH__64: term >= 12. */
    boolean rule64Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 12;
    }

    /** MATCH__65: feeAmount >= 10000. */
    boolean rule65FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__66: score > 40. */
    boolean rule66Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 40;
    }

    /** MATCH__67: attempts < 19. */
    boolean rule67Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 19;
    }

    /** MATCH__68: amount < 10000. */
    boolean rule68Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__69: ratePercent >= 18.61. */
    boolean rule69RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("18.61")) >= 0;
    }

    /** MATCH__70: limitAmount >= 1000. */
    boolean rule70LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATCH__71: priority >= 10. */
    boolean rule71Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 10;
    }

    /** MATCH__72: term > 34. */
    boolean rule72Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 34;
    }

    /** MATCH__73: feeAmount >= 2500. */
    boolean rule73FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MATCH__74: score >= 13. */
    boolean rule74Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 13;
    }

    /** MATCH__75: attempts > 8. */
    boolean rule75Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 8;
    }

    /** MATCH__76: amount < 10000. */
    boolean rule76Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__77: ratePercent > 13.2. */
    boolean rule77RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("13.2")) > 0;
    }

    /** MATCH__78: limitAmount > 10000. */
    boolean rule78LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATCH__79: priority < 33. */
    boolean rule79Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 33;
    }

    /** MATCH__80: term >= 20. */
    boolean rule80Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 20;
    }

    /** MATCH__81: feeAmount < 10000. */
    boolean rule81FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__82: score >= 34. */
    boolean rule82Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 34;
    }

    /** MATCH__83: attempts > 23. */
    boolean rule83Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 23;
    }

    /** MATCH__84: amount > 25000. */
    boolean rule84Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__85: ratePercent < 2.0. */
    boolean rule85RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("2.0")) < 0;
    }

    /** MATCH__86: limitAmount >= 25000. */
    boolean rule86LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATCH__87: priority >= 34. */
    boolean rule87Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 34;
    }

    /** MATCH__88: term < 32. */
    boolean rule88Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 32;
    }

    /** MATCH__89: feeAmount > 25000. */
    boolean rule89FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__90: score >= 25. */
    boolean rule90Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 25;
    }

    /** MATCH__91: attempts < 19. */
    boolean rule91Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 19;
    }

    /** MATCH__92: amount < 250. */
    boolean rule92Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MATCH__93: ratePercent >= 21.1. */
    boolean rule93RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("21.1")) >= 0;
    }

    /** MATCH__94: limitAmount > 25000. */
    boolean rule94LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__95: priority > 15. */
    boolean rule95Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 15;
    }

    /** MATCH__96: term >= 9. */
    boolean rule96Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 9;
    }

    /** MATCH__97: feeAmount < 25000. */
    boolean rule97FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}
