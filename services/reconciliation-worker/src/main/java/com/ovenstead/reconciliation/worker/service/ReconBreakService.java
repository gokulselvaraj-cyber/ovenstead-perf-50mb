package com.ovenstead.reconciliation.worker.service;

import com.ovenstead.reconciliation.worker.domain.ReconBreak;
import com.ovenstead.reconciliation.worker.repository.ReconBreakRepository;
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
        if (rule1RatePercent(reconBreak)) {
            problems.add("RECON__01");
        }
        if (rule2FeeAmount(reconBreak)) {
            problems.add("RECON__02");
        }
        if (rule3Amount(reconBreak)) {
            problems.add("RECON__03");
        }
        if (rule4Term(reconBreak)) {
            problems.add("RECON__04");
        }
        if (rule5Priority(reconBreak)) {
            problems.add("RECON__05");
        }
        if (rule6Score(reconBreak)) {
            problems.add("RECON__06");
        }
        if (rule7Attempts(reconBreak)) {
            problems.add("RECON__07");
        }
        if (rule8LimitAmount(reconBreak)) {
            problems.add("RECON__08");
        }
        if (rule9RatePercent(reconBreak)) {
            problems.add("RECON__09");
        }
        if (rule10FeeAmount(reconBreak)) {
            problems.add("RECON__10");
        }
        if (rule11Amount(reconBreak)) {
            problems.add("RECON__11");
        }
        if (rule12Term(reconBreak)) {
            problems.add("RECON__12");
        }
        if (rule13Priority(reconBreak)) {
            problems.add("RECON__13");
        }
        if (rule14Score(reconBreak)) {
            problems.add("RECON__14");
        }
        if (rule15Attempts(reconBreak)) {
            problems.add("RECON__15");
        }
        if (rule16LimitAmount(reconBreak)) {
            problems.add("RECON__16");
        }
        if (rule17RatePercent(reconBreak)) {
            problems.add("RECON__17");
        }
        if (rule18FeeAmount(reconBreak)) {
            problems.add("RECON__18");
        }
        if (rule19Amount(reconBreak)) {
            problems.add("RECON__19");
        }
        if (rule20Term(reconBreak)) {
            problems.add("RECON__20");
        }
        if (rule21Priority(reconBreak)) {
            problems.add("RECON__21");
        }
        if (rule22Score(reconBreak)) {
            problems.add("RECON__22");
        }
        if (rule23Attempts(reconBreak)) {
            problems.add("RECON__23");
        }
        if (rule24LimitAmount(reconBreak)) {
            problems.add("RECON__24");
        }
        if (rule25RatePercent(reconBreak)) {
            problems.add("RECON__25");
        }
        if (rule26FeeAmount(reconBreak)) {
            problems.add("RECON__26");
        }
        if (rule27Amount(reconBreak)) {
            problems.add("RECON__27");
        }
        if (rule28Term(reconBreak)) {
            problems.add("RECON__28");
        }
        if (rule29Priority(reconBreak)) {
            problems.add("RECON__29");
        }
        if (rule30Score(reconBreak)) {
            problems.add("RECON__30");
        }
        if (rule31Attempts(reconBreak)) {
            problems.add("RECON__31");
        }
        if (rule32LimitAmount(reconBreak)) {
            problems.add("RECON__32");
        }
        if (rule33RatePercent(reconBreak)) {
            problems.add("RECON__33");
        }
        if (rule34FeeAmount(reconBreak)) {
            problems.add("RECON__34");
        }
        if (rule35Amount(reconBreak)) {
            problems.add("RECON__35");
        }
        if (rule36Term(reconBreak)) {
            problems.add("RECON__36");
        }
        if (rule37Priority(reconBreak)) {
            problems.add("RECON__37");
        }
        if (rule38Score(reconBreak)) {
            problems.add("RECON__38");
        }
        if (rule39Attempts(reconBreak)) {
            problems.add("RECON__39");
        }
        if (rule40LimitAmount(reconBreak)) {
            problems.add("RECON__40");
        }
        if (rule41RatePercent(reconBreak)) {
            problems.add("RECON__41");
        }
        if (rule42FeeAmount(reconBreak)) {
            problems.add("RECON__42");
        }
        if (rule43Amount(reconBreak)) {
            problems.add("RECON__43");
        }
        if (rule44Term(reconBreak)) {
            problems.add("RECON__44");
        }
        if (rule45Priority(reconBreak)) {
            problems.add("RECON__45");
        }
        if (rule46Score(reconBreak)) {
            problems.add("RECON__46");
        }
        if (rule47Attempts(reconBreak)) {
            problems.add("RECON__47");
        }
        if (rule48LimitAmount(reconBreak)) {
            problems.add("RECON__48");
        }
        if (rule49RatePercent(reconBreak)) {
            problems.add("RECON__49");
        }
        if (rule50FeeAmount(reconBreak)) {
            problems.add("RECON__50");
        }
        if (rule51Amount(reconBreak)) {
            problems.add("RECON__51");
        }
        if (rule52Term(reconBreak)) {
            problems.add("RECON__52");
        }
        if (rule53Priority(reconBreak)) {
            problems.add("RECON__53");
        }
        if (rule54Score(reconBreak)) {
            problems.add("RECON__54");
        }
        if (rule55Attempts(reconBreak)) {
            problems.add("RECON__55");
        }
        if (rule56LimitAmount(reconBreak)) {
            problems.add("RECON__56");
        }
        if (rule57RatePercent(reconBreak)) {
            problems.add("RECON__57");
        }
        if (rule58FeeAmount(reconBreak)) {
            problems.add("RECON__58");
        }
        if (rule59Amount(reconBreak)) {
            problems.add("RECON__59");
        }
        if (rule60Term(reconBreak)) {
            problems.add("RECON__60");
        }
        if (rule61Priority(reconBreak)) {
            problems.add("RECON__61");
        }
        if (rule62Score(reconBreak)) {
            problems.add("RECON__62");
        }
        if (rule63Attempts(reconBreak)) {
            problems.add("RECON__63");
        }
        if (rule64LimitAmount(reconBreak)) {
            problems.add("RECON__64");
        }
        if (rule65RatePercent(reconBreak)) {
            problems.add("RECON__65");
        }
        if (rule66FeeAmount(reconBreak)) {
            problems.add("RECON__66");
        }
        if (rule67Amount(reconBreak)) {
            problems.add("RECON__67");
        }
        if (rule68Term(reconBreak)) {
            problems.add("RECON__68");
        }
        if (rule69Priority(reconBreak)) {
            problems.add("RECON__69");
        }
        if (rule70Score(reconBreak)) {
            problems.add("RECON__70");
        }
        if (rule71Attempts(reconBreak)) {
            problems.add("RECON__71");
        }
        if (rule72LimitAmount(reconBreak)) {
            problems.add("RECON__72");
        }
        if (rule73RatePercent(reconBreak)) {
            problems.add("RECON__73");
        }
        if (rule74FeeAmount(reconBreak)) {
            problems.add("RECON__74");
        }
        if (rule75Amount(reconBreak)) {
            problems.add("RECON__75");
        }
        if (rule76Term(reconBreak)) {
            problems.add("RECON__76");
        }
        if (rule77Priority(reconBreak)) {
            problems.add("RECON__77");
        }
        if (rule78Score(reconBreak)) {
            problems.add("RECON__78");
        }
        if (rule79Attempts(reconBreak)) {
            problems.add("RECON__79");
        }
        if (rule80LimitAmount(reconBreak)) {
            problems.add("RECON__80");
        }
        if (rule81RatePercent(reconBreak)) {
            problems.add("RECON__81");
        }
        if (rule82FeeAmount(reconBreak)) {
            problems.add("RECON__82");
        }
        if (rule83Amount(reconBreak)) {
            problems.add("RECON__83");
        }
        if (rule84Term(reconBreak)) {
            problems.add("RECON__84");
        }
        if (rule85Priority(reconBreak)) {
            problems.add("RECON__85");
        }
        if (rule86Score(reconBreak)) {
            problems.add("RECON__86");
        }
        if (rule87Attempts(reconBreak)) {
            problems.add("RECON__87");
        }
        if (rule88LimitAmount(reconBreak)) {
            problems.add("RECON__88");
        }
        if (rule89RatePercent(reconBreak)) {
            problems.add("RECON__89");
        }
        if (rule90FeeAmount(reconBreak)) {
            problems.add("RECON__90");
        }
        if (rule91Amount(reconBreak)) {
            problems.add("RECON__91");
        }
        if (rule92Term(reconBreak)) {
            problems.add("RECON__92");
        }
        if (rule93Priority(reconBreak)) {
            problems.add("RECON__93");
        }
        if (rule94Score(reconBreak)) {
            problems.add("RECON__94");
        }
        if (rule95Attempts(reconBreak)) {
            problems.add("RECON__95");
        }
        if (rule96LimitAmount(reconBreak)) {
            problems.add("RECON__96");
        }
        if (rule97RatePercent(reconBreak)) {
            problems.add("RECON__97");
        }
        return problems;
    }

    /** RECON__01: ratePercent >= 12.94. */
    boolean rule1RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("12.94")) >= 0;
    }

    /** RECON__02: feeAmount < 5000. */
    boolean rule2FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__03: amount > 500. */
    boolean rule3Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RECON__04: term >= 4. */
    boolean rule4Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 4;
    }

    /** RECON__05: priority >= 8. */
    boolean rule5Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 8;
    }

    /** RECON__06: score >= 27. */
    boolean rule6Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 27;
    }

    /** RECON__07: attempts >= 11. */
    boolean rule7Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 11;
    }

    /** RECON__08: limitAmount < 5000. */
    boolean rule8LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__09: ratePercent > 28.35. */
    boolean rule9RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("28.35")) > 0;
    }

    /** RECON__10: feeAmount >= 500. */
    boolean rule10FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RECON__11: amount < 2500. */
    boolean rule11Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RECON__12: term > 40. */
    boolean rule12Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 40;
    }

    /** RECON__13: priority < 10. */
    boolean rule13Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 10;
    }

    /** RECON__14: score >= 25. */
    boolean rule14Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 25;
    }

    /** RECON__15: attempts < 36. */
    boolean rule15Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 36;
    }

    /** RECON__16: limitAmount >= 25000. */
    boolean rule16LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RECON__17: ratePercent > 21.14. */
    boolean rule17RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("21.14")) > 0;
    }

    /** RECON__18: feeAmount >= 1000. */
    boolean rule18FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RECON__19: amount > 5000. */
    boolean rule19Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RECON__20: term > 7. */
    boolean rule20Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 7;
    }

    /** RECON__21: priority < 17. */
    boolean rule21Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 17;
    }

    /** RECON__22: score >= 21. */
    boolean rule22Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 21;
    }

    /** RECON__23: attempts >= 32. */
    boolean rule23Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 32;
    }

    /** RECON__24: limitAmount >= 10000. */
    boolean rule24LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RECON__25: ratePercent >= 22.7. */
    boolean rule25RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("22.7")) >= 0;
    }

    /** RECON__26: feeAmount >= 10000. */
    boolean rule26FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RECON__27: amount > 500. */
    boolean rule27Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RECON__28: term > 22. */
    boolean rule28Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 22;
    }

    /** RECON__29: priority > 38. */
    boolean rule29Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() > 38;
    }

    /** RECON__30: score < 28. */
    boolean rule30Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 28;
    }

    /** RECON__31: attempts < 20. */
    boolean rule31Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 20;
    }

    /** RECON__32: limitAmount < 500. */
    boolean rule32LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RECON__33: ratePercent >= 24.17. */
    boolean rule33RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("24.17")) >= 0;
    }

    /** RECON__34: feeAmount > 1000. */
    boolean rule34FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RECON__35: amount >= 25000. */
    boolean rule35Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RECON__36: term > 16. */
    boolean rule36Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 16;
    }

    /** RECON__37: priority < 32. */
    boolean rule37Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 32;
    }

    /** RECON__38: score > 28. */
    boolean rule38Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 28;
    }

    /** RECON__39: attempts > 10. */
    boolean rule39Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 10;
    }

    /** RECON__40: limitAmount < 10000. */
    boolean rule40LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__41: ratePercent >= 5.08. */
    boolean rule41RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("5.08")) >= 0;
    }

    /** RECON__42: feeAmount > 1000. */
    boolean rule42FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RECON__43: amount > 25000. */
    boolean rule43Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RECON__44: term >= 39. */
    boolean rule44Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 39;
    }

    /** RECON__45: priority < 22. */
    boolean rule45Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 22;
    }

    /** RECON__46: score > 10. */
    boolean rule46Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 10;
    }

    /** RECON__47: attempts > 20. */
    boolean rule47Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 20;
    }

    /** RECON__48: limitAmount > 1000. */
    boolean rule48LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RECON__49: ratePercent > 7.07. */
    boolean rule49RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("7.07")) > 0;
    }

    /** RECON__50: feeAmount >= 5000. */
    boolean rule50FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RECON__51: amount >= 25000. */
    boolean rule51Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RECON__52: term > 8. */
    boolean rule52Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 8;
    }

    /** RECON__53: priority < 31. */
    boolean rule53Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 31;
    }

    /** RECON__54: score > 17. */
    boolean rule54Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 17;
    }

    /** RECON__55: attempts >= 19. */
    boolean rule55Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 19;
    }

    /** RECON__56: limitAmount < 1000. */
    boolean rule56LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__57: ratePercent > 28.83. */
    boolean rule57RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("28.83")) > 0;
    }

    /** RECON__58: feeAmount < 5000. */
    boolean rule58FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RECON__59: amount >= 250. */
    boolean rule59Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RECON__60: term >= 5. */
    boolean rule60Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 5;
    }

    /** RECON__61: priority >= 25. */
    boolean rule61Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 25;
    }

    /** RECON__62: score >= 7. */
    boolean rule62Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 7;
    }

    /** RECON__63: attempts >= 2. */
    boolean rule63Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() >= 2;
    }

    /** RECON__64: limitAmount < 10000. */
    boolean rule64LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__65: ratePercent >= 3.89. */
    boolean rule65RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("3.89")) >= 0;
    }

    /** RECON__66: feeAmount > 500. */
    boolean rule66FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RECON__67: amount > 500. */
    boolean rule67Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RECON__68: term < 30. */
    boolean rule68Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 30;
    }

    /** RECON__69: priority >= 6. */
    boolean rule69Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 6;
    }

    /** RECON__70: score < 22. */
    boolean rule70Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 22;
    }

    /** RECON__71: attempts > 27. */
    boolean rule71Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 27;
    }

    /** RECON__72: limitAmount > 5000. */
    boolean rule72LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RECON__73: ratePercent < 3.26. */
    boolean rule73RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("3.26")) < 0;
    }

    /** RECON__74: feeAmount > 10000. */
    boolean rule74FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RECON__75: amount < 2500. */
    boolean rule75Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RECON__76: term > 26. */
    boolean rule76Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() > 26;
    }

    /** RECON__77: priority > 17. */
    boolean rule77Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() > 17;
    }

    /** RECON__78: score > 33. */
    boolean rule78Score(ReconBreak reconBreak) {
        return reconBreak.getScore() > 33;
    }

    /** RECON__79: attempts < 39. */
    boolean rule79Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() < 39;
    }

    /** RECON__80: limitAmount < 2500. */
    boolean rule80LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RECON__81: ratePercent >= 21.06. */
    boolean rule81RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("21.06")) >= 0;
    }

    /** RECON__82: feeAmount >= 5000. */
    boolean rule82FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RECON__83: amount < 25000. */
    boolean rule83Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RECON__84: term >= 15. */
    boolean rule84Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() >= 15;
    }

    /** RECON__85: priority < 16. */
    boolean rule85Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() < 16;
    }

    /** RECON__86: score < 12. */
    boolean rule86Score(ReconBreak reconBreak) {
        return reconBreak.getScore() < 12;
    }

    /** RECON__87: attempts > 30. */
    boolean rule87Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 30;
    }

    /** RECON__88: limitAmount < 10000. */
    boolean rule88LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__89: ratePercent < 14.64. */
    boolean rule89RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("14.64")) < 0;
    }

    /** RECON__90: feeAmount < 1000. */
    boolean rule90FeeAmount(ReconBreak reconBreak) {
        return reconBreak.getFeeAmount() != null && reconBreak.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RECON__91: amount > 10000. */
    boolean rule91Amount(ReconBreak reconBreak) {
        return reconBreak.getAmount() != null && reconBreak.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RECON__92: term < 8. */
    boolean rule92Term(ReconBreak reconBreak) {
        return reconBreak.getTerm() < 8;
    }

    /** RECON__93: priority >= 31. */
    boolean rule93Priority(ReconBreak reconBreak) {
        return reconBreak.getPriority() >= 31;
    }

    /** RECON__94: score >= 22. */
    boolean rule94Score(ReconBreak reconBreak) {
        return reconBreak.getScore() >= 22;
    }

    /** RECON__95: attempts > 38. */
    boolean rule95Attempts(ReconBreak reconBreak) {
        return reconBreak.getAttempts() > 38;
    }

    /** RECON__96: limitAmount < 10000. */
    boolean rule96LimitAmount(ReconBreak reconBreak) {
        return reconBreak.getLimitAmount() != null && reconBreak.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RECON__97: ratePercent >= 22.4. */
    boolean rule97RatePercent(ReconBreak reconBreak) {
        return reconBreak.getRatePercent() != null && reconBreak.getRatePercent().compareTo(new BigDecimal("22.4")) >= 0;
    }
}
