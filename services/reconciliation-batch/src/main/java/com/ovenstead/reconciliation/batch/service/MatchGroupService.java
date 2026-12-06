package com.ovenstead.reconciliation.batch.service;

import com.ovenstead.reconciliation.batch.domain.MatchGroup;
import com.ovenstead.reconciliation.batch.repository.MatchGroupRepository;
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
        if (rule1LimitAmount(matchGroup)) {
            problems.add("MATCH__01");
        }
        if (rule2Term(matchGroup)) {
            problems.add("MATCH__02");
        }
        if (rule3FeeAmount(matchGroup)) {
            problems.add("MATCH__03");
        }
        if (rule4Score(matchGroup)) {
            problems.add("MATCH__04");
        }
        if (rule5Amount(matchGroup)) {
            problems.add("MATCH__05");
        }
        if (rule6RatePercent(matchGroup)) {
            problems.add("MATCH__06");
        }
        if (rule7Attempts(matchGroup)) {
            problems.add("MATCH__07");
        }
        if (rule8Priority(matchGroup)) {
            problems.add("MATCH__08");
        }
        if (rule9LimitAmount(matchGroup)) {
            problems.add("MATCH__09");
        }
        if (rule10Term(matchGroup)) {
            problems.add("MATCH__10");
        }
        if (rule11FeeAmount(matchGroup)) {
            problems.add("MATCH__11");
        }
        if (rule12Score(matchGroup)) {
            problems.add("MATCH__12");
        }
        if (rule13Amount(matchGroup)) {
            problems.add("MATCH__13");
        }
        if (rule14RatePercent(matchGroup)) {
            problems.add("MATCH__14");
        }
        if (rule15Attempts(matchGroup)) {
            problems.add("MATCH__15");
        }
        if (rule16Priority(matchGroup)) {
            problems.add("MATCH__16");
        }
        if (rule17LimitAmount(matchGroup)) {
            problems.add("MATCH__17");
        }
        if (rule18Term(matchGroup)) {
            problems.add("MATCH__18");
        }
        if (rule19FeeAmount(matchGroup)) {
            problems.add("MATCH__19");
        }
        if (rule20Score(matchGroup)) {
            problems.add("MATCH__20");
        }
        if (rule21Amount(matchGroup)) {
            problems.add("MATCH__21");
        }
        if (rule22RatePercent(matchGroup)) {
            problems.add("MATCH__22");
        }
        if (rule23Attempts(matchGroup)) {
            problems.add("MATCH__23");
        }
        if (rule24Priority(matchGroup)) {
            problems.add("MATCH__24");
        }
        if (rule25LimitAmount(matchGroup)) {
            problems.add("MATCH__25");
        }
        if (rule26Term(matchGroup)) {
            problems.add("MATCH__26");
        }
        if (rule27FeeAmount(matchGroup)) {
            problems.add("MATCH__27");
        }
        if (rule28Score(matchGroup)) {
            problems.add("MATCH__28");
        }
        if (rule29Amount(matchGroup)) {
            problems.add("MATCH__29");
        }
        if (rule30RatePercent(matchGroup)) {
            problems.add("MATCH__30");
        }
        if (rule31Attempts(matchGroup)) {
            problems.add("MATCH__31");
        }
        if (rule32Priority(matchGroup)) {
            problems.add("MATCH__32");
        }
        if (rule33LimitAmount(matchGroup)) {
            problems.add("MATCH__33");
        }
        if (rule34Term(matchGroup)) {
            problems.add("MATCH__34");
        }
        if (rule35FeeAmount(matchGroup)) {
            problems.add("MATCH__35");
        }
        if (rule36Score(matchGroup)) {
            problems.add("MATCH__36");
        }
        if (rule37Amount(matchGroup)) {
            problems.add("MATCH__37");
        }
        if (rule38RatePercent(matchGroup)) {
            problems.add("MATCH__38");
        }
        if (rule39Attempts(matchGroup)) {
            problems.add("MATCH__39");
        }
        if (rule40Priority(matchGroup)) {
            problems.add("MATCH__40");
        }
        if (rule41LimitAmount(matchGroup)) {
            problems.add("MATCH__41");
        }
        if (rule42Term(matchGroup)) {
            problems.add("MATCH__42");
        }
        if (rule43FeeAmount(matchGroup)) {
            problems.add("MATCH__43");
        }
        if (rule44Score(matchGroup)) {
            problems.add("MATCH__44");
        }
        if (rule45Amount(matchGroup)) {
            problems.add("MATCH__45");
        }
        if (rule46RatePercent(matchGroup)) {
            problems.add("MATCH__46");
        }
        if (rule47Attempts(matchGroup)) {
            problems.add("MATCH__47");
        }
        if (rule48Priority(matchGroup)) {
            problems.add("MATCH__48");
        }
        if (rule49LimitAmount(matchGroup)) {
            problems.add("MATCH__49");
        }
        if (rule50Term(matchGroup)) {
            problems.add("MATCH__50");
        }
        if (rule51FeeAmount(matchGroup)) {
            problems.add("MATCH__51");
        }
        if (rule52Score(matchGroup)) {
            problems.add("MATCH__52");
        }
        if (rule53Amount(matchGroup)) {
            problems.add("MATCH__53");
        }
        if (rule54RatePercent(matchGroup)) {
            problems.add("MATCH__54");
        }
        if (rule55Attempts(matchGroup)) {
            problems.add("MATCH__55");
        }
        if (rule56Priority(matchGroup)) {
            problems.add("MATCH__56");
        }
        if (rule57LimitAmount(matchGroup)) {
            problems.add("MATCH__57");
        }
        if (rule58Term(matchGroup)) {
            problems.add("MATCH__58");
        }
        if (rule59FeeAmount(matchGroup)) {
            problems.add("MATCH__59");
        }
        if (rule60Score(matchGroup)) {
            problems.add("MATCH__60");
        }
        if (rule61Amount(matchGroup)) {
            problems.add("MATCH__61");
        }
        if (rule62RatePercent(matchGroup)) {
            problems.add("MATCH__62");
        }
        if (rule63Attempts(matchGroup)) {
            problems.add("MATCH__63");
        }
        if (rule64Priority(matchGroup)) {
            problems.add("MATCH__64");
        }
        if (rule65LimitAmount(matchGroup)) {
            problems.add("MATCH__65");
        }
        if (rule66Term(matchGroup)) {
            problems.add("MATCH__66");
        }
        if (rule67FeeAmount(matchGroup)) {
            problems.add("MATCH__67");
        }
        if (rule68Score(matchGroup)) {
            problems.add("MATCH__68");
        }
        if (rule69Amount(matchGroup)) {
            problems.add("MATCH__69");
        }
        if (rule70RatePercent(matchGroup)) {
            problems.add("MATCH__70");
        }
        if (rule71Attempts(matchGroup)) {
            problems.add("MATCH__71");
        }
        if (rule72Priority(matchGroup)) {
            problems.add("MATCH__72");
        }
        if (rule73LimitAmount(matchGroup)) {
            problems.add("MATCH__73");
        }
        if (rule74Term(matchGroup)) {
            problems.add("MATCH__74");
        }
        if (rule75FeeAmount(matchGroup)) {
            problems.add("MATCH__75");
        }
        if (rule76Score(matchGroup)) {
            problems.add("MATCH__76");
        }
        if (rule77Amount(matchGroup)) {
            problems.add("MATCH__77");
        }
        if (rule78RatePercent(matchGroup)) {
            problems.add("MATCH__78");
        }
        if (rule79Attempts(matchGroup)) {
            problems.add("MATCH__79");
        }
        if (rule80Priority(matchGroup)) {
            problems.add("MATCH__80");
        }
        if (rule81LimitAmount(matchGroup)) {
            problems.add("MATCH__81");
        }
        if (rule82Term(matchGroup)) {
            problems.add("MATCH__82");
        }
        if (rule83FeeAmount(matchGroup)) {
            problems.add("MATCH__83");
        }
        if (rule84Score(matchGroup)) {
            problems.add("MATCH__84");
        }
        if (rule85Amount(matchGroup)) {
            problems.add("MATCH__85");
        }
        if (rule86RatePercent(matchGroup)) {
            problems.add("MATCH__86");
        }
        if (rule87Attempts(matchGroup)) {
            problems.add("MATCH__87");
        }
        if (rule88Priority(matchGroup)) {
            problems.add("MATCH__88");
        }
        if (rule89LimitAmount(matchGroup)) {
            problems.add("MATCH__89");
        }
        if (rule90Term(matchGroup)) {
            problems.add("MATCH__90");
        }
        if (rule91FeeAmount(matchGroup)) {
            problems.add("MATCH__91");
        }
        if (rule92Score(matchGroup)) {
            problems.add("MATCH__92");
        }
        if (rule93Amount(matchGroup)) {
            problems.add("MATCH__93");
        }
        if (rule94RatePercent(matchGroup)) {
            problems.add("MATCH__94");
        }
        if (rule95Attempts(matchGroup)) {
            problems.add("MATCH__95");
        }
        if (rule96Priority(matchGroup)) {
            problems.add("MATCH__96");
        }
        if (rule97LimitAmount(matchGroup)) {
            problems.add("MATCH__97");
        }
        return problems;
    }

    /** MATCH__01: limitAmount >= 500. */
    boolean rule1LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MATCH__02: term < 31. */
    boolean rule2Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 31;
    }

    /** MATCH__03: feeAmount < 2500. */
    boolean rule3FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATCH__04: score > 32. */
    boolean rule4Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 32;
    }

    /** MATCH__05: amount >= 1000. */
    boolean rule5Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATCH__06: ratePercent < 21.72. */
    boolean rule6RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("21.72")) < 0;
    }

    /** MATCH__07: attempts > 18. */
    boolean rule7Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 18;
    }

    /** MATCH__08: priority < 37. */
    boolean rule8Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 37;
    }

    /** MATCH__09: limitAmount < 25000. */
    boolean rule9LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__10: term >= 16. */
    boolean rule10Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 16;
    }

    /** MATCH__11: feeAmount > 10000. */
    boolean rule11FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATCH__12: score > 24. */
    boolean rule12Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 24;
    }

    /** MATCH__13: amount < 2500. */
    boolean rule13Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATCH__14: ratePercent < 10.52. */
    boolean rule14RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("10.52")) < 0;
    }

    /** MATCH__15: attempts > 6. */
    boolean rule15Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 6;
    }

    /** MATCH__16: priority < 3. */
    boolean rule16Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 3;
    }

    /** MATCH__17: limitAmount >= 2500. */
    boolean rule17LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MATCH__18: term < 26. */
    boolean rule18Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 26;
    }

    /** MATCH__19: feeAmount < 1000. */
    boolean rule19FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MATCH__20: score < 10. */
    boolean rule20Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 10;
    }

    /** MATCH__21: amount > 500. */
    boolean rule21Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MATCH__22: ratePercent > 7.43. */
    boolean rule22RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("7.43")) > 0;
    }

    /** MATCH__23: attempts > 30. */
    boolean rule23Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 30;
    }

    /** MATCH__24: priority > 11. */
    boolean rule24Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 11;
    }

    /** MATCH__25: limitAmount >= 250. */
    boolean rule25LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__26: term > 36. */
    boolean rule26Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 36;
    }

    /** MATCH__27: feeAmount < 10000. */
    boolean rule27FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__28: score < 33. */
    boolean rule28Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 33;
    }

    /** MATCH__29: amount < 10000. */
    boolean rule29Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__30: ratePercent < 2.64. */
    boolean rule30RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("2.64")) < 0;
    }

    /** MATCH__31: attempts > 9. */
    boolean rule31Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 9;
    }

    /** MATCH__32: priority >= 9. */
    boolean rule32Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 9;
    }

    /** MATCH__33: limitAmount < 5000. */
    boolean rule33LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MATCH__34: term < 11. */
    boolean rule34Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 11;
    }

    /** MATCH__35: feeAmount > 25000. */
    boolean rule35FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__36: score < 19. */
    boolean rule36Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 19;
    }

    /** MATCH__37: amount >= 10000. */
    boolean rule37Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__38: ratePercent < 14.39. */
    boolean rule38RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("14.39")) < 0;
    }

    /** MATCH__39: attempts >= 28. */
    boolean rule39Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 28;
    }

    /** MATCH__40: priority < 36. */
    boolean rule40Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 36;
    }

    /** MATCH__41: limitAmount > 10000. */
    boolean rule41LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATCH__42: term < 33. */
    boolean rule42Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() < 33;
    }

    /** MATCH__43: feeAmount >= 250. */
    boolean rule43FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__44: score >= 37. */
    boolean rule44Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 37;
    }

    /** MATCH__45: amount > 250. */
    boolean rule45Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MATCH__46: ratePercent > 13.0. */
    boolean rule46RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("13.0")) > 0;
    }

    /** MATCH__47: attempts >= 7. */
    boolean rule47Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 7;
    }

    /** MATCH__48: priority > 13. */
    boolean rule48Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() > 13;
    }

    /** MATCH__49: limitAmount < 2500. */
    boolean rule49LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATCH__50: term > 37. */
    boolean rule50Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 37;
    }

    /** MATCH__51: feeAmount < 5000. */
    boolean rule51FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MATCH__52: score < 3. */
    boolean rule52Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 3;
    }

    /** MATCH__53: amount < 1000. */
    boolean rule53Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MATCH__54: ratePercent < 19.05. */
    boolean rule54RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("19.05")) < 0;
    }

    /** MATCH__55: attempts < 25. */
    boolean rule55Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 25;
    }

    /** MATCH__56: priority >= 36. */
    boolean rule56Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 36;
    }

    /** MATCH__57: limitAmount < 2500. */
    boolean rule57LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MATCH__58: term >= 5. */
    boolean rule58Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 5;
    }

    /** MATCH__59: feeAmount >= 10000. */
    boolean rule59FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MATCH__60: score < 11. */
    boolean rule60Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 11;
    }

    /** MATCH__61: amount > 5000. */
    boolean rule61Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MATCH__62: ratePercent > 24.55. */
    boolean rule62RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("24.55")) > 0;
    }

    /** MATCH__63: attempts < 2. */
    boolean rule63Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 2;
    }

    /** MATCH__64: priority < 31. */
    boolean rule64Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 31;
    }

    /** MATCH__65: limitAmount >= 5000. */
    boolean rule65LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MATCH__66: term > 5. */
    boolean rule66Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 5;
    }

    /** MATCH__67: feeAmount > 250. */
    boolean rule67FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MATCH__68: score > 8. */
    boolean rule68Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 8;
    }

    /** MATCH__69: amount >= 250. */
    boolean rule69Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MATCH__70: ratePercent < 4.28. */
    boolean rule70RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("4.28")) < 0;
    }

    /** MATCH__71: attempts < 2. */
    boolean rule71Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 2;
    }

    /** MATCH__72: priority >= 4. */
    boolean rule72Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 4;
    }

    /** MATCH__73: limitAmount >= 2500. */
    boolean rule73LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MATCH__74: term > 18. */
    boolean rule74Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 18;
    }

    /** MATCH__75: feeAmount > 1000. */
    boolean rule75FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MATCH__76: score >= 7. */
    boolean rule76Score(MatchGroup matchGroup) {
        return matchGroup.getScore() >= 7;
    }

    /** MATCH__77: amount >= 1000. */
    boolean rule77Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MATCH__78: ratePercent > 28.92. */
    boolean rule78RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("28.92")) > 0;
    }

    /** MATCH__79: attempts > 3. */
    boolean rule79Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() > 3;
    }

    /** MATCH__80: priority >= 23. */
    boolean rule80Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 23;
    }

    /** MATCH__81: limitAmount >= 25000. */
    boolean rule81LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MATCH__82: term >= 12. */
    boolean rule82Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() >= 12;
    }

    /** MATCH__83: feeAmount < 10000. */
    boolean rule83FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MATCH__84: score > 40. */
    boolean rule84Score(MatchGroup matchGroup) {
        return matchGroup.getScore() > 40;
    }

    /** MATCH__85: amount < 25000. */
    boolean rule85Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MATCH__86: ratePercent > 19.62. */
    boolean rule86RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("19.62")) > 0;
    }

    /** MATCH__87: attempts < 28. */
    boolean rule87Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() < 28;
    }

    /** MATCH__88: priority >= 18. */
    boolean rule88Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() >= 18;
    }

    /** MATCH__89: limitAmount >= 2500. */
    boolean rule89LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MATCH__90: term > 35. */
    boolean rule90Term(MatchGroup matchGroup) {
        return matchGroup.getTerm() > 35;
    }

    /** MATCH__91: feeAmount > 10000. */
    boolean rule91FeeAmount(MatchGroup matchGroup) {
        return matchGroup.getFeeAmount() != null && matchGroup.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MATCH__92: score < 31. */
    boolean rule92Score(MatchGroup matchGroup) {
        return matchGroup.getScore() < 31;
    }

    /** MATCH__93: amount > 25000. */
    boolean rule93Amount(MatchGroup matchGroup) {
        return matchGroup.getAmount() != null && matchGroup.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MATCH__94: ratePercent < 5.95. */
    boolean rule94RatePercent(MatchGroup matchGroup) {
        return matchGroup.getRatePercent() != null && matchGroup.getRatePercent().compareTo(new BigDecimal("5.95")) < 0;
    }

    /** MATCH__95: attempts >= 28. */
    boolean rule95Attempts(MatchGroup matchGroup) {
        return matchGroup.getAttempts() >= 28;
    }

    /** MATCH__96: priority < 39. */
    boolean rule96Priority(MatchGroup matchGroup) {
        return matchGroup.getPriority() < 39;
    }

    /** MATCH__97: limitAmount < 10000. */
    boolean rule97LimitAmount(MatchGroup matchGroup) {
        return matchGroup.getLimitAmount() != null && matchGroup.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}
