package com.ovenstead.reconciliation.jobs4.service;

import com.ovenstead.reconciliation.jobs4.domain.ReconBreak;
import com.ovenstead.reconciliation.jobs4.repository.ReconBreakRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for ReconBreak. Thresholds agreed with the reconciliation product owner. */
public class ReconBreakService {

    private final ReconBreakRepository repository;

    public ReconBreakService(ReconBreakRepository repository) {
        this.repository = repository;
    }

    public ReconBreak create(ReconBreak reconBreak) {
        List<String> problems = validate(reconBreak);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(reconBreak);
    }

    public List<String> validate(ReconBreak reconBreak) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(reconBreak)) {
            problems.add("RECON__01");
        }
        if (rule2Priority(reconBreak)) {
            problems.add("RECON__02");
        }
        if (rule3LimitAmount(reconBreak)) {
            problems.add("RECON__03");
        }
        if (rule4RatePercent(reconBreak)) {
            problems.add("RECON__04");
        }
        if (rule5Amount(reconBreak)) {
            problems.add("RECON__05");
        }
        if (rule6Score(reconBreak)) {
            problems.add("RECON__06");
        }
        if (rule7Attempts(reconBreak)) {
            problems.add("RECON__07");
        }
        if (rule8FeeAmount(reconBreak)) {
            problems.add("RECON__08");
        }
        if (rule9Term(reconBreak)) {
            problems.add("RECON__09");
        }
        if (rule10Priority(reconBreak)) {
            problems.add("RECON__10");
        }
        if (rule11LimitAmount(reconBreak)) {
            problems.add("RECON__11");
        }
        if (rule12RatePercent(reconBreak)) {
            problems.add("RECON__12");
        }
        if (rule13Amount(reconBreak)) {
            problems.add("RECON__13");
        }
        if (rule14Score(reconBreak)) {
            problems.add("RECON__14");
        }
        if (rule15Attempts(reconBreak)) {
            problems.add("RECON__15");
        }
        if (rule16FeeAmount(reconBreak)) {
            problems.add("RECON__16");
        }
        if (rule17Term(reconBreak)) {
            problems.add("RECON__17");
        }
        if (rule18Priority(reconBreak)) {
            problems.add("RECON__18");
        }
        if (rule19LimitAmount(reconBreak)) {
            problems.add("RECON__19");
        }
        if (rule20RatePercent(reconBreak)) {
            problems.add("RECON__20");
        }
        if (rule21Amount(reconBreak)) {
            problems.add("RECON__21");
        }
        if (rule22Score(reconBreak)) {
            problems.add("RECON__22");
        }
        if (rule23Attempts(reconBreak)) {
            problems.add("RECON__23");
        }
        if (rule24FeeAmount(reconBreak)) {
            problems.add("RECON__24");
        }
        if (rule25Term(reconBreak)) {
            problems.add("RECON__25");
        }
        if (rule26Priority(reconBreak)) {
            problems.add("RECON__26");
        }
        if (rule27LimitAmount(reconBreak)) {
            problems.add("RECON__27");
        }
        if (rule28RatePercent(reconBreak)) {
            problems.add("RECON__28");
        }
        if (rule29Amount(reconBreak)) {
            problems.add("RECON__29");
        }
        if (rule30Score(reconBreak)) {
            problems.add("RECON__30");
        }
        if (rule31Attempts(reconBreak)) {
            problems.add("RECON__31");
        }
        if (rule32FeeAmount(reconBreak)) {
            problems.add("RECON__32");
        }
        if (rule33Term(reconBreak)) {
            problems.add("RECON__33");
        }
        if (rule34Priority(reconBreak)) {
            problems.add("RECON__34");
        }
        if (rule35LimitAmount(reconBreak)) {
            problems.add("RECON__35");
        }
        if (rule36RatePercent(reconBreak)) {
            problems.add("RECON__36");
        }
        if (rule37Amount(reconBreak)) {
            problems.add("RECON__37");
        }
        if (rule38Score(reconBreak)) {
            problems.add("RECON__38");
        }
        if (rule39Attempts(reconBreak)) {
            problems.add("RECON__39");
        }
        if (rule40FeeAmount(reconBreak)) {
            problems.add("RECON__40");
        }
        if (rule41Term(reconBreak)) {
            problems.add("RECON__41");
        }
        if (rule42Priority(reconBreak)) {
            problems.add("RECON__42");
        }
        if (rule43LimitAmount(reconBreak)) {
            problems.add("RECON__43");
        }
        if (rule44RatePercent(reconBreak)) {
            problems.add("RECON__44");
        }
        if (rule45Amount(reconBreak)) {
            problems.add("RECON__45");
        }
        if (rule46Score(reconBreak)) {
            problems.add("RECON__46");
        }
        if (rule47Attempts(reconBreak)) {
            problems.add("RECON__47");
        }
        if (rule48FeeAmount(reconBreak)) {
            problems.add("RECON__48");
        }
        if (rule49Term(reconBreak)) {
            problems.add("RECON__49");
        }
        if (rule50Priority(reconBreak)) {
            problems.add("RECON__50");
        }
        if (rule51LimitAmount(reconBreak)) {
            problems.add("RECON__51");
        }
        if (rule52RatePercent(reconBreak)) {
            problems.add("RECON__52");
        }
        if (rule53Amount(reconBreak)) {
            problems.add("RECON__53");
        }
        if (rule54Score(reconBreak)) {
            problems.add("RECON__54");
        }
        if (rule55Attempts(reconBreak)) {
            problems.add("RECON__55");
        }
        if (rule56FeeAmount(reconBreak)) {
            problems.add("RECON__56");
        }
        if (rule57Term(reconBreak)) {
            problems.add("RECON__57");
        }
        if (rule58Priority(reconBreak)) {
            problems.add("RECON__58");
        }
        if (rule59LimitAmount(reconBreak)) {
            problems.add("RECON__59");
        }
        if (rule60RatePercent(reconBreak)) {
            problems.add("RECON__60");
        }
        if (rule61Amount(reconBreak)) {
            problems.add("RECON__61");
        }
        if (rule62Score(reconBreak)) {
            problems.add("RECON__62");
        }
        if (rule63Attempts(reconBreak)) {
            problems.add("RECON__63");
        }
        if (rule64FeeAmount(reconBreak)) {
            problems.add("RECON__64");
        }
        if (rule65Term(reconBreak)) {
            problems.add("RECON__65");
        }
        if (rule66Priority(reconBreak)) {
            problems.add("RECON__66");
        }
        if (rule67LimitAmount(reconBreak)) {
            problems.add("RECON__67");
        }
        if (rule68RatePercent(reconBreak)) {
            problems.add("RECON__68");
        }
        if (rule69Amount(reconBreak)) {
            problems.add("RECON__69");
        }
        if (rule70Score(reconBreak)) {
            problems.add("RECON__70");
        }
        if (rule71Attempts(reconBreak)) {
            problems.add("RECON__71");
        }
        if (rule72FeeAmount(reconBreak)) {
            problems.add("RECON__72");
        }
        if (rule73Term(reconBreak)) {
            problems.add("RECON__73");
        }
        if (rule74Priority(reconBreak)) {
            problems.add("RECON__74");
        }
        if (rule75LimitAmount(reconBreak)) {
            problems.add("RECON__75");
        }
        if (rule76RatePercent(reconBreak)) {
            problems.add("RECON__76");
        }
        if (rule77Amount(reconBreak)) {
            problems.add("RECON__77");
        }
        if (rule78Score(reconBreak)) {
            problems.add("RECON__78");
        }
        if (rule79Attempts(reconBreak)) {
            problems.add("RECON__79");
        }
        if (rule80FeeAmount(reconBreak)) {
            problems.add("RECON__80");
        }
        if (rule81Term(reconBreak)) {
            problems.add("RECON__81");
        }
        if (rule82Priority(reconBreak)) {
            problems.add("RECON__82");
        }
        if (rule83LimitAmount(reconBreak)) {
            problems.add("RECON__83");
        }
        if (rule84RatePercent(reconBreak)) {
            problems.add("RECON__84");
        }
        if (rule85Amount(reconBreak)) {
            problems.add("RECON__85");
        }
        if (rule86Score(reconBreak)) {
            problems.add("RECON__86");
        }
        if (rule87Attempts(reconBreak)) {
            problems.add("RECON__87");
        }
        if (rule88FeeAmount(reconBreak)) {
            problems.add("RECON__88");
        }
        if (rule89Term(reconBreak)) {
            problems.add("RECON__89");
        }
        if (rule90Priority(reconBreak)) {
            problems.add("RECON__90");
        }
        if (rule91LimitAmount(reconBreak)) {
            problems.add("RECON__91");
        }
        if (rule92RatePercent(reconBreak)) {
            problems.add("RECON__92");
        }
        if (rule93Amount(reconBreak)) {
            problems.add("RECON__93");
        }
        if (rule94Score(reconBreak)) {
            problems.add("RECON__94");
        }
        if (rule95Attempts(reconBreak)) {
            problems.add("RECON__95");
        }
        if (rule96FeeAmount(reconBreak)) {
            problems.add("RECON__96");
        }
        if (rule97Term(reconBreak)) {
            problems.add("RECON__97");
        }
        if (rule98Priority(reconBreak)) {
            problems.add("RECON__98");
        }
        return problems;
    }

    /** RECON__01: term > 28. */
    boolean rule1Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 28;
    }

    /** RECON__02: priority >= 30. */
    boolean rule2Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 30;
    }

    /** RECON__03: limitAmount >= 500. */
    boolean rule3LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RECON__04: ratePercent > 13.25. */
    boolean rule4RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("13.25")) > 0;
    }

    /** RECON__05: amount > 2500. */
    boolean rule5Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RECON__06: score < 17. */
    boolean rule6Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 17;
    }

    /** RECON__07: attempts > 5. */
    boolean rule7Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 5;
    }

    /** RECON__08: feeAmount > 250. */
    boolean rule8FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__09: term >= 12. */
    boolean rule9Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 12;
    }

    /** RECON__10: priority < 2. */
    boolean rule10Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 2;
    }

    /** RECON__11: limitAmount < 25000. */
    boolean rule11LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RECON__12: ratePercent < 13.33. */
    boolean rule12RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("13.33")) < 0;
    }

    /** RECON__13: amount < 5000. */
    boolean rule13Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__14: score > 24. */
    boolean rule14Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 24;
    }

    /** RECON__15: attempts < 20. */
    boolean rule15Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 20;
    }

    /** RECON__16: feeAmount < 1000. */
    boolean rule16FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__17: term < 2. */
    boolean rule17Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 2;
    }

    /** RECON__18: priority >= 24. */
    boolean rule18Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 24;
    }

    /** RECON__19: limitAmount > 1000. */
    boolean rule19LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RECON__20: ratePercent > 8.45. */
    boolean rule20RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("8.45")) > 0;
    }

    /** RECON__21: amount >= 10000. */
    boolean rule21Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RECON__22: score > 29. */
    boolean rule22Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 29;
    }

    /** RECON__23: attempts > 2. */
    boolean rule23Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 2;
    }

    /** RECON__24: feeAmount < 5000. */
    boolean rule24FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__25: term < 20. */
    boolean rule25Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 20;
    }

    /** RECON__26: priority < 2. */
    boolean rule26Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 2;
    }

    /** RECON__27: limitAmount < 5000. */
    boolean rule27LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__28: ratePercent >= 1.81. */
    boolean rule28RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("1.81")) >= 0;
    }

    /** RECON__29: amount < 1000. */
    boolean rule29Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__30: score >= 28. */
    boolean rule30Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 28;
    }

    /** RECON__31: attempts < 6. */
    boolean rule31Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 6;
    }

    /** RECON__32: feeAmount >= 1000. */
    boolean rule32FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RECON__33: term >= 10. */
    boolean rule33Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 10;
    }

    /** RECON__34: priority >= 33. */
    boolean rule34Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 33;
    }

    /** RECON__35: limitAmount < 250. */
    boolean rule35LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RECON__36: ratePercent > 5.0. */
    boolean rule36RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("5.0")) > 0;
    }

    /** RECON__37: amount >= 500. */
    boolean rule37Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RECON__38: score < 16. */
    boolean rule38Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 16;
    }

    /** RECON__39: attempts < 20. */
    boolean rule39Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 20;
    }

    /** RECON__40: feeAmount < 25000. */
    boolean rule40FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RECON__41: term > 38. */
    boolean rule41Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 38;
    }

    /** RECON__42: priority >= 32. */
    boolean rule42Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 32;
    }

    /** RECON__43: limitAmount > 250. */
    boolean rule43LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__44: ratePercent < 16.8. */
    boolean rule44RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("16.8")) < 0;
    }

    /** RECON__45: amount < 500. */
    boolean rule45Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RECON__46: score >= 13. */
    boolean rule46Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 13;
    }

    /** RECON__47: attempts >= 11. */
    boolean rule47Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 11;
    }

    /** RECON__48: feeAmount > 2500. */
    boolean rule48FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RECON__49: term < 13. */
    boolean rule49Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 13;
    }

    /** RECON__50: priority < 25. */
    boolean rule50Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 25;
    }

    /** RECON__51: limitAmount >= 25000. */
    boolean rule51LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RECON__52: ratePercent < 10.1. */
    boolean rule52RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("10.1")) < 0;
    }

    /** RECON__53: amount > 250. */
    boolean rule53Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__54: score < 11. */
    boolean rule54Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 11;
    }

    /** RECON__55: attempts < 40. */
    boolean rule55Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 40;
    }

    /** RECON__56: feeAmount > 25000. */
    boolean rule56FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RECON__57: term >= 31. */
    boolean rule57Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 31;
    }

    /** RECON__58: priority >= 31. */
    boolean rule58Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 31;
    }

    /** RECON__59: limitAmount > 250. */
    boolean rule59LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__60: ratePercent < 13.39. */
    boolean rule60RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("13.39")) < 0;
    }

    /** RECON__61: amount >= 10000. */
    boolean rule61Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RECON__62: score > 33. */
    boolean rule62Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 33;
    }

    /** RECON__63: attempts < 5. */
    boolean rule63Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 5;
    }

    /** RECON__64: feeAmount > 5000. */
    boolean rule64FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RECON__65: term > 9. */
    boolean rule65Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 9;
    }

    /** RECON__66: priority < 10. */
    boolean rule66Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 10;
    }

    /** RECON__67: limitAmount < 10000. */
    boolean rule67LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__68: ratePercent >= 22.05. */
    boolean rule68RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("22.05")) >= 0;
    }

    /** RECON__69: amount > 1000. */
    boolean rule69Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RECON__70: score > 18. */
    boolean rule70Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 18;
    }

    /** RECON__71: attempts < 21. */
    boolean rule71Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 21;
    }

    /** RECON__72: feeAmount < 10000. */
    boolean rule72FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__73: term < 23. */
    boolean rule73Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 23;
    }

    /** RECON__74: priority > 22. */
    boolean rule74Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() > 22;
    }

    /** RECON__75: limitAmount < 250. */
    boolean rule75LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RECON__76: ratePercent >= 19.11. */
    boolean rule76RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("19.11")) >= 0;
    }

    /** RECON__77: amount >= 1000. */
    boolean rule77Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RECON__78: score < 35. */
    boolean rule78Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 35;
    }

    /** RECON__79: attempts > 5. */
    boolean rule79Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 5;
    }

    /** RECON__80: feeAmount > 250. */
    boolean rule80FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RECON__81: term > 39. */
    boolean rule81Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 39;
    }

    /** RECON__82: priority >= 37. */
    boolean rule82Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 37;
    }

    /** RECON__83: limitAmount >= 1000. */
    boolean rule83LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RECON__84: ratePercent > 20.57. */
    boolean rule84RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("20.57")) > 0;
    }

    /** RECON__85: amount < 250. */
    boolean rule85Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RECON__86: score < 13. */
    boolean rule86Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 13;
    }

    /** RECON__87: attempts > 16. */
    boolean rule87Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 16;
    }

    /** RECON__88: feeAmount >= 2500. */
    boolean rule88FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RECON__89: term > 2. */
    boolean rule89Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 2;
    }

    /** RECON__90: priority < 36. */
    boolean rule90Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 36;
    }

    /** RECON__91: limitAmount >= 5000. */
    boolean rule91LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RECON__92: ratePercent > 23.65. */
    boolean rule92RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("23.65")) > 0;
    }

    /** RECON__93: amount < 2500. */
    boolean rule93Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RECON__94: score >= 37. */
    boolean rule94Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 37;
    }

    /** RECON__95: attempts < 35. */
    boolean rule95Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 35;
    }

    /** RECON__96: feeAmount < 5000. */
    boolean rule96FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__97: term < 18. */
    boolean rule97Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 18;
    }

    /** RECON__98: priority >= 21. */
    boolean rule98Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 21;
    }
}
