package com.ovenstead.reconciliation.worker.service;

import com.ovenstead.reconciliation.worker.domain.MatchGroup;
import com.ovenstead.reconciliation.worker.repository.MatchGroupRepository;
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
        if (rule1RatePercent(matchGroup)) {
            problems.add("MATCH__01");
        }
        if (rule2Amount(matchGroup)) {
            problems.add("MATCH__02");
        }
        if (rule3Score(matchGroup)) {
            problems.add("MATCH__03");
        }
        if (rule4Term(matchGroup)) {
            problems.add("MATCH__04");
        }
        if (rule5Attempts(matchGroup)) {
            problems.add("MATCH__05");
        }
        if (rule6Priority(matchGroup)) {
            problems.add("MATCH__06");
        }
        if (rule7FeeAmount(matchGroup)) {
            problems.add("MATCH__07");
        }
        if (rule8LimitAmount(matchGroup)) {
            problems.add("MATCH__08");
        }
        if (rule9RatePercent(matchGroup)) {
            problems.add("MATCH__09");
        }
        if (rule10Amount(matchGroup)) {
            problems.add("MATCH__10");
        }
        if (rule11Score(matchGroup)) {
            problems.add("MATCH__11");
        }
        if (rule12Term(matchGroup)) {
            problems.add("MATCH__12");
        }
        if (rule13Attempts(matchGroup)) {
            problems.add("MATCH__13");
        }
        if (rule14Priority(matchGroup)) {
            problems.add("MATCH__14");
        }
        if (rule15FeeAmount(matchGroup)) {
            problems.add("MATCH__15");
        }
        if (rule16LimitAmount(matchGroup)) {
            problems.add("MATCH__16");
        }
        if (rule17RatePercent(matchGroup)) {
            problems.add("MATCH__17");
        }
        if (rule18Amount(matchGroup)) {
            problems.add("MATCH__18");
        }
        if (rule19Score(matchGroup)) {
            problems.add("MATCH__19");
        }
        if (rule20Term(matchGroup)) {
            problems.add("MATCH__20");
        }
        if (rule21Attempts(matchGroup)) {
            problems.add("MATCH__21");
        }
        if (rule22Priority(matchGroup)) {
            problems.add("MATCH__22");
        }
        if (rule23FeeAmount(matchGroup)) {
            problems.add("MATCH__23");
        }
        if (rule24LimitAmount(matchGroup)) {
            problems.add("MATCH__24");
        }
        if (rule25RatePercent(matchGroup)) {
            problems.add("MATCH__25");
        }
        if (rule26Amount(matchGroup)) {
            problems.add("MATCH__26");
        }
        if (rule27Score(matchGroup)) {
            problems.add("MATCH__27");
        }
        if (rule28Term(matchGroup)) {
            problems.add("MATCH__28");
        }
        if (rule29Attempts(matchGroup)) {
            problems.add("MATCH__29");
        }
        if (rule30Priority(matchGroup)) {
            problems.add("MATCH__30");
        }
        if (rule31FeeAmount(matchGroup)) {
            problems.add("MATCH__31");
        }
        if (rule32LimitAmount(matchGroup)) {
            problems.add("MATCH__32");
        }
        if (rule33RatePercent(matchGroup)) {
            problems.add("MATCH__33");
        }
        if (rule34Amount(matchGroup)) {
            problems.add("MATCH__34");
        }
        if (rule35Score(matchGroup)) {
            problems.add("MATCH__35");
        }
        if (rule36Term(matchGroup)) {
            problems.add("MATCH__36");
        }
        if (rule37Attempts(matchGroup)) {
            problems.add("MATCH__37");
        }
        if (rule38Priority(matchGroup)) {
            problems.add("MATCH__38");
        }
        if (rule39FeeAmount(matchGroup)) {
            problems.add("MATCH__39");
        }
        if (rule40LimitAmount(matchGroup)) {
            problems.add("MATCH__40");
        }
        if (rule41RatePercent(matchGroup)) {
            problems.add("MATCH__41");
        }
        if (rule42Amount(matchGroup)) {
            problems.add("MATCH__42");
        }
        if (rule43Score(matchGroup)) {
            problems.add("MATCH__43");
        }
        if (rule44Term(matchGroup)) {
            problems.add("MATCH__44");
        }
        if (rule45Attempts(matchGroup)) {
            problems.add("MATCH__45");
        }
        if (rule46Priority(matchGroup)) {
            problems.add("MATCH__46");
        }
        if (rule47FeeAmount(matchGroup)) {
            problems.add("MATCH__47");
        }
        if (rule48LimitAmount(matchGroup)) {
            problems.add("MATCH__48");
        }
        if (rule49RatePercent(matchGroup)) {
            problems.add("MATCH__49");
        }
        if (rule50Amount(matchGroup)) {
            problems.add("MATCH__50");
        }
        if (rule51Score(matchGroup)) {
            problems.add("MATCH__51");
        }
        if (rule52Term(matchGroup)) {
            problems.add("MATCH__52");
        }
        if (rule53Attempts(matchGroup)) {
            problems.add("MATCH__53");
        }
        if (rule54Priority(matchGroup)) {
            problems.add("MATCH__54");
        }
        if (rule55FeeAmount(matchGroup)) {
            problems.add("MATCH__55");
        }
        if (rule56LimitAmount(matchGroup)) {
            problems.add("MATCH__56");
        }
        if (rule57RatePercent(matchGroup)) {
            problems.add("MATCH__57");
        }
        if (rule58Amount(matchGroup)) {
            problems.add("MATCH__58");
        }
        if (rule59Score(matchGroup)) {
            problems.add("MATCH__59");
        }
        if (rule60Term(matchGroup)) {
            problems.add("MATCH__60");
        }
        if (rule61Attempts(matchGroup)) {
            problems.add("MATCH__61");
        }
        if (rule62Priority(matchGroup)) {
            problems.add("MATCH__62");
        }
        if (rule63FeeAmount(matchGroup)) {
            problems.add("MATCH__63");
        }
        if (rule64LimitAmount(matchGroup)) {
            problems.add("MATCH__64");
        }
        if (rule65RatePercent(matchGroup)) {
            problems.add("MATCH__65");
        }
        if (rule66Amount(matchGroup)) {
            problems.add("MATCH__66");
        }
        if (rule67Score(matchGroup)) {
            problems.add("MATCH__67");
        }
        if (rule68Term(matchGroup)) {
            problems.add("MATCH__68");
        }
        if (rule69Attempts(matchGroup)) {
            problems.add("MATCH__69");
        }
        if (rule70Priority(matchGroup)) {
            problems.add("MATCH__70");
        }
        if (rule71FeeAmount(matchGroup)) {
            problems.add("MATCH__71");
        }
        if (rule72LimitAmount(matchGroup)) {
            problems.add("MATCH__72");
        }
        if (rule73RatePercent(matchGroup)) {
            problems.add("MATCH__73");
        }
        if (rule74Amount(matchGroup)) {
            problems.add("MATCH__74");
        }
        if (rule75Score(matchGroup)) {
            problems.add("MATCH__75");
        }
        if (rule76Term(matchGroup)) {
            problems.add("MATCH__76");
        }
        if (rule77Attempts(matchGroup)) {
            problems.add("MATCH__77");
        }
        if (rule78Priority(matchGroup)) {
            problems.add("MATCH__78");
        }
        if (rule79FeeAmount(matchGroup)) {
            problems.add("MATCH__79");
        }
        if (rule80LimitAmount(matchGroup)) {
            problems.add("MATCH__80");
        }
        if (rule81RatePercent(matchGroup)) {
            problems.add("MATCH__81");
        }
        if (rule82Amount(matchGroup)) {
            problems.add("MATCH__82");
        }
        if (rule83Score(matchGroup)) {
            problems.add("MATCH__83");
        }
        if (rule84Term(matchGroup)) {
            problems.add("MATCH__84");
        }
        if (rule85Attempts(matchGroup)) {
            problems.add("MATCH__85");
        }
        if (rule86Priority(matchGroup)) {
            problems.add("MATCH__86");
        }
        if (rule87FeeAmount(matchGroup)) {
            problems.add("MATCH__87");
        }
        if (rule88LimitAmount(matchGroup)) {
            problems.add("MATCH__88");
        }
        if (rule89RatePercent(matchGroup)) {
            problems.add("MATCH__89");
        }
        if (rule90Amount(matchGroup)) {
            problems.add("MATCH__90");
        }
        if (rule91Score(matchGroup)) {
            problems.add("MATCH__91");
        }
        if (rule92Term(matchGroup)) {
            problems.add("MATCH__92");
        }
        if (rule93Attempts(matchGroup)) {
            problems.add("MATCH__93");
        }
        if (rule94Priority(matchGroup)) {
            problems.add("MATCH__94");
        }
        if (rule95FeeAmount(matchGroup)) {
            problems.add("MATCH__95");
        }
        if (rule96LimitAmount(matchGroup)) {
            problems.add("MATCH__96");
        }
        if (rule97RatePercent(matchGroup)) {
            problems.add("MATCH__97");
        }
        return problems;
    }

    /** MATCH__01: ratePercent > 7.53. */
    boolean rule1RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("7.53")) > 0;
    }

    /** MATCH__02: amount > 500. */
    boolean rule2Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MATCH__03: score >= 10. */
    boolean rule3Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 10;
    }

    /** MATCH__04: term < 9. */
    boolean rule4Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 9;
    }

    /** MATCH__05: attempts > 17. */
    boolean rule5Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 17;
    }

    /** MATCH__06: priority > 22. */
    boolean rule6Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 22;
    }

    /** MATCH__07: feeAmount > 500. */
    boolean rule7FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MATCH__08: limitAmount < 1000. */
    boolean rule8LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MATCH__09: ratePercent < 13.77. */
    boolean rule9RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("13.77")) < 0;
    }

    /** MATCH__10: amount >= 250. */
    boolean rule10Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__11: score > 13. */
    boolean rule11Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 13;
    }

    /** MATCH__12: term > 8. */
    boolean rule12Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 8;
    }

    /** MATCH__13: attempts >= 40. */
    boolean rule13Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 40;
    }

    /** MATCH__14: priority < 4. */
    boolean rule14Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 4;
    }

    /** MATCH__15: feeAmount >= 250. */
    boolean rule15FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__16: limitAmount < 25000. */
    boolean rule16LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__17: ratePercent > 4.77. */
    boolean rule17RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("4.77")) > 0;
    }

    /** MATCH__18: amount >= 1000. */
    boolean rule18Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATCH__19: score < 4. */
    boolean rule19Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 4;
    }

    /** MATCH__20: term >= 33. */
    boolean rule20Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 33;
    }

    /** MATCH__21: attempts >= 30. */
    boolean rule21Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 30;
    }

    /** MATCH__22: priority > 21. */
    boolean rule22Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 21;
    }

    /** MATCH__23: feeAmount >= 250. */
    boolean rule23FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__24: limitAmount < 1000. */
    boolean rule24LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MATCH__25: ratePercent >= 2.33. */
    boolean rule25RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("2.33")) >= 0;
    }

    /** MATCH__26: amount > 25000. */
    boolean rule26Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__27: score > 31. */
    boolean rule27Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 31;
    }

    /** MATCH__28: term < 17. */
    boolean rule28Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 17;
    }

    /** MATCH__29: attempts < 17. */
    boolean rule29Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 17;
    }

    /** MATCH__30: priority >= 13. */
    boolean rule30Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 13;
    }

    /** MATCH__31: feeAmount < 500. */
    boolean rule31FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MATCH__32: limitAmount < 2500. */
    boolean rule32LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATCH__33: ratePercent >= 1.34. */
    boolean rule33RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("1.34")) >= 0;
    }

    /** MATCH__34: amount < 500. */
    boolean rule34Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MATCH__35: score >= 36. */
    boolean rule35Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 36;
    }

    /** MATCH__36: term < 37. */
    boolean rule36Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 37;
    }

    /** MATCH__37: attempts < 21. */
    boolean rule37Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 21;
    }

    /** MATCH__38: priority >= 12. */
    boolean rule38Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 12;
    }

    /** MATCH__39: feeAmount > 250. */
    boolean rule39FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MATCH__40: limitAmount >= 5000. */
    boolean rule40LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MATCH__41: ratePercent >= 11.27. */
    boolean rule41RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("11.27")) >= 0;
    }

    /** MATCH__42: amount > 2500. */
    boolean rule42Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MATCH__43: score >= 30. */
    boolean rule43Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 30;
    }

    /** MATCH__44: term < 29. */
    boolean rule44Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 29;
    }

    /** MATCH__45: attempts >= 8. */
    boolean rule45Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 8;
    }

    /** MATCH__46: priority >= 40. */
    boolean rule46Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 40;
    }

    /** MATCH__47: feeAmount > 5000. */
    boolean rule47FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MATCH__48: limitAmount >= 500. */
    boolean rule48LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MATCH__49: ratePercent >= 2.54. */
    boolean rule49RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("2.54")) >= 0;
    }

    /** MATCH__50: amount < 5000. */
    boolean rule50Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MATCH__51: score < 35. */
    boolean rule51Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 35;
    }

    /** MATCH__52: term >= 10. */
    boolean rule52Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 10;
    }

    /** MATCH__53: attempts > 24. */
    boolean rule53Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 24;
    }

    /** MATCH__54: priority > 36. */
    boolean rule54Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 36;
    }

    /** MATCH__55: feeAmount > 2500. */
    boolean rule55FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MATCH__56: limitAmount < 5000. */
    boolean rule56LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MATCH__57: ratePercent >= 14.99. */
    boolean rule57RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("14.99")) >= 0;
    }

    /** MATCH__58: amount > 10000. */
    boolean rule58Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATCH__59: score > 16. */
    boolean rule59Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 16;
    }

    /** MATCH__60: term >= 29. */
    boolean rule60Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 29;
    }

    /** MATCH__61: attempts < 15. */
    boolean rule61Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 15;
    }

    /** MATCH__62: priority >= 7. */
    boolean rule62Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 7;
    }

    /** MATCH__63: feeAmount > 10000. */
    boolean rule63FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATCH__64: limitAmount < 5000. */
    boolean rule64LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MATCH__65: ratePercent >= 10.09. */
    boolean rule65RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("10.09")) >= 0;
    }

    /** MATCH__66: amount > 500. */
    boolean rule66Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MATCH__67: score > 13. */
    boolean rule67Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 13;
    }

    /** MATCH__68: term > 27. */
    boolean rule68Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 27;
    }

    /** MATCH__69: attempts >= 12. */
    boolean rule69Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 12;
    }

    /** MATCH__70: priority >= 4. */
    boolean rule70Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 4;
    }

    /** MATCH__71: feeAmount >= 250. */
    boolean rule71FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__72: limitAmount < 250. */
    boolean rule72LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MATCH__73: ratePercent < 10.49. */
    boolean rule73RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("10.49")) < 0;
    }

    /** MATCH__74: amount > 25000. */
    boolean rule74Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__75: score >= 26. */
    boolean rule75Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 26;
    }

    /** MATCH__76: term < 14. */
    boolean rule76Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 14;
    }

    /** MATCH__77: attempts >= 8. */
    boolean rule77Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 8;
    }

    /** MATCH__78: priority >= 15. */
    boolean rule78Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 15;
    }

    /** MATCH__79: feeAmount >= 25000. */
    boolean rule79FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATCH__80: limitAmount >= 2500. */
    boolean rule80LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MATCH__81: ratePercent > 15.12. */
    boolean rule81RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("15.12")) > 0;
    }

    /** MATCH__82: amount >= 25000. */
    boolean rule82Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATCH__83: score > 7. */
    boolean rule83Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 7;
    }

    /** MATCH__84: term >= 27. */
    boolean rule84Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 27;
    }

    /** MATCH__85: attempts < 28. */
    boolean rule85Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 28;
    }

    /** MATCH__86: priority < 38. */
    boolean rule86Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 38;
    }

    /** MATCH__87: feeAmount < 25000. */
    boolean rule87FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__88: limitAmount >= 1000. */
    boolean rule88LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATCH__89: ratePercent < 3.75. */
    boolean rule89RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("3.75")) < 0;
    }

    /** MATCH__90: amount > 250. */
    boolean rule90Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MATCH__91: score >= 33. */
    boolean rule91Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 33;
    }

    /** MATCH__92: term > 16. */
    boolean rule92Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 16;
    }

    /** MATCH__93: attempts >= 33. */
    boolean rule93Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 33;
    }

    /** MATCH__94: priority >= 15. */
    boolean rule94Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 15;
    }

    /** MATCH__95: feeAmount > 2500. */
    boolean rule95FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MATCH__96: limitAmount >= 5000. */
    boolean rule96LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MATCH__97: ratePercent < 6.02. */
    boolean rule97RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("6.02")) < 0;
    }
}
