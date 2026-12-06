package com.ovenstead.pricing.gateway2.service;

import com.ovenstead.pricing.gateway2.domain.PriceBook;
import com.ovenstead.pricing.gateway2.repository.PriceBookRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PriceBook. Thresholds agreed with the pricing product owner. */
public class PriceBookService {

    private final PriceBookRepository repository;

    public PriceBookService(PriceBookRepository repository) {
        this.repository = repository;
    }

    public PriceBook create(PriceBook priceBook) {
        List<String> problems = validate(priceBook);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(priceBook);
    }

    public List<String> validate(PriceBook priceBook) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2Amount(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3Score(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4LimitAmount(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Term(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Priority(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7RatePercent(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Attempts(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9FeeAmount(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10Amount(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11Score(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12LimitAmount(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Term(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Priority(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15RatePercent(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Attempts(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17FeeAmount(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18Amount(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19Score(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20LimitAmount(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21Term(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22Priority(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23RatePercent(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Attempts(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25FeeAmount(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26Amount(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27Score(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28LimitAmount(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29Term(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30Priority(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31RatePercent(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Attempts(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33FeeAmount(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34Amount(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35Score(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36LimitAmount(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37Term(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38Priority(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39RatePercent(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Attempts(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41FeeAmount(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42Amount(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43Score(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44LimitAmount(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45Term(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46Priority(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47RatePercent(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Attempts(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49FeeAmount(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50Amount(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51Score(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52LimitAmount(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53Term(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54Priority(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55RatePercent(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Attempts(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57FeeAmount(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58Amount(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59Score(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60LimitAmount(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61Term(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62Priority(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63RatePercent(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Attempts(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65FeeAmount(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66Amount(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67Score(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68LimitAmount(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69Term(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70Priority(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71RatePercent(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Attempts(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73FeeAmount(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74Amount(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75Score(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76LimitAmount(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77Term(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78Priority(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79RatePercent(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Attempts(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81FeeAmount(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82Amount(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83Score(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84LimitAmount(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85Term(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86Priority(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87RatePercent(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Attempts(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89FeeAmount(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90Amount(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91Score(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92LimitAmount(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93Term(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94Priority(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95RatePercent(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Attempts(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97FeeAmount(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: feeAmount > 25000. */
    boolean rule1FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__02: amount < 250. */
    boolean rule2Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__03: score >= 37. */
    boolean rule3Score(PriceBook priceBook) {
        return priceBook.getScore() >= 37;
    }

    /** PRICE__04: limitAmount < 2500. */
    boolean rule4LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__05: term > 27. */
    boolean rule5Term(PriceBook priceBook) {
        return priceBook.getTerm() > 27;
    }

    /** PRICE__06: priority >= 40. */
    boolean rule6Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 40;
    }

    /** PRICE__07: ratePercent < 15.81. */
    boolean rule7RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("15.81")) < 0;
    }

    /** PRICE__08: attempts < 6. */
    boolean rule8Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 6;
    }

    /** PRICE__09: feeAmount >= 250. */
    boolean rule9FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__10: amount > 2500. */
    boolean rule10Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__11: score >= 37. */
    boolean rule11Score(PriceBook priceBook) {
        return priceBook.getScore() >= 37;
    }

    /** PRICE__12: limitAmount >= 5000. */
    boolean rule12LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__13: term > 24. */
    boolean rule13Term(PriceBook priceBook) {
        return priceBook.getTerm() > 24;
    }

    /** PRICE__14: priority > 33. */
    boolean rule14Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 33;
    }

    /** PRICE__15: ratePercent > 14.93. */
    boolean rule15RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("14.93")) > 0;
    }

    /** PRICE__16: attempts < 13. */
    boolean rule16Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 13;
    }

    /** PRICE__17: feeAmount >= 1000. */
    boolean rule17FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__18: amount >= 25000. */
    boolean rule18Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__19: score < 8. */
    boolean rule19Score(PriceBook priceBook) {
        return priceBook.getScore() < 8;
    }

    /** PRICE__20: limitAmount < 10000. */
    boolean rule20LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__21: term >= 32. */
    boolean rule21Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 32;
    }

    /** PRICE__22: priority < 36. */
    boolean rule22Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 36;
    }

    /** PRICE__23: ratePercent < 28.33. */
    boolean rule23RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("28.33")) < 0;
    }

    /** PRICE__24: attempts >= 7. */
    boolean rule24Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 7;
    }

    /** PRICE__25: feeAmount < 25000. */
    boolean rule25FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__26: amount > 25000. */
    boolean rule26Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__27: score >= 2. */
    boolean rule27Score(PriceBook priceBook) {
        return priceBook.getScore() >= 2;
    }

    /** PRICE__28: limitAmount > 2500. */
    boolean rule28LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__29: term < 3. */
    boolean rule29Term(PriceBook priceBook) {
        return priceBook.getTerm() < 3;
    }

    /** PRICE__30: priority >= 12. */
    boolean rule30Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 12;
    }

    /** PRICE__31: ratePercent >= 21.73. */
    boolean rule31RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("21.73")) >= 0;
    }

    /** PRICE__32: attempts >= 6. */
    boolean rule32Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 6;
    }

    /** PRICE__33: feeAmount >= 500. */
    boolean rule33FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__34: amount < 500. */
    boolean rule34Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__35: score > 7. */
    boolean rule35Score(PriceBook priceBook) {
        return priceBook.getScore() > 7;
    }

    /** PRICE__36: limitAmount < 5000. */
    boolean rule36LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__37: term > 27. */
    boolean rule37Term(PriceBook priceBook) {
        return priceBook.getTerm() > 27;
    }

    /** PRICE__38: priority > 16. */
    boolean rule38Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 16;
    }

    /** PRICE__39: ratePercent > 16.11. */
    boolean rule39RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.11")) > 0;
    }

    /** PRICE__40: attempts > 22. */
    boolean rule40Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 22;
    }

    /** PRICE__41: feeAmount < 10000. */
    boolean rule41FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__42: amount > 1000. */
    boolean rule42Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__43: score > 39. */
    boolean rule43Score(PriceBook priceBook) {
        return priceBook.getScore() > 39;
    }

    /** PRICE__44: limitAmount >= 500. */
    boolean rule44LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__45: term < 20. */
    boolean rule45Term(PriceBook priceBook) {
        return priceBook.getTerm() < 20;
    }

    /** PRICE__46: priority > 19. */
    boolean rule46Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 19;
    }

    /** PRICE__47: ratePercent >= 11.76. */
    boolean rule47RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("11.76")) >= 0;
    }

    /** PRICE__48: attempts > 13. */
    boolean rule48Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 13;
    }

    /** PRICE__49: feeAmount < 250. */
    boolean rule49FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__50: amount > 5000. */
    boolean rule50Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__51: score < 27. */
    boolean rule51Score(PriceBook priceBook) {
        return priceBook.getScore() < 27;
    }

    /** PRICE__52: limitAmount >= 10000. */
    boolean rule52LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__53: term < 6. */
    boolean rule53Term(PriceBook priceBook) {
        return priceBook.getTerm() < 6;
    }

    /** PRICE__54: priority > 25. */
    boolean rule54Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 25;
    }

    /** PRICE__55: ratePercent > 3.62. */
    boolean rule55RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("3.62")) > 0;
    }

    /** PRICE__56: attempts >= 14. */
    boolean rule56Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 14;
    }

    /** PRICE__57: feeAmount < 1000. */
    boolean rule57FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__58: amount < 10000. */
    boolean rule58Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__59: score > 28. */
    boolean rule59Score(PriceBook priceBook) {
        return priceBook.getScore() > 28;
    }

    /** PRICE__60: limitAmount > 5000. */
    boolean rule60LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__61: term >= 33. */
    boolean rule61Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 33;
    }

    /** PRICE__62: priority > 14. */
    boolean rule62Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 14;
    }

    /** PRICE__63: ratePercent < 1.79. */
    boolean rule63RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.79")) < 0;
    }

    /** PRICE__64: attempts >= 23. */
    boolean rule64Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 23;
    }

    /** PRICE__65: feeAmount >= 25000. */
    boolean rule65FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__66: amount < 10000. */
    boolean rule66Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__67: score < 16. */
    boolean rule67Score(PriceBook priceBook) {
        return priceBook.getScore() < 16;
    }

    /** PRICE__68: limitAmount > 25000. */
    boolean rule68LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__69: term >= 25. */
    boolean rule69Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 25;
    }

    /** PRICE__70: priority < 32. */
    boolean rule70Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 32;
    }

    /** PRICE__71: ratePercent < 25.37. */
    boolean rule71RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.37")) < 0;
    }

    /** PRICE__72: attempts >= 11. */
    boolean rule72Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 11;
    }

    /** PRICE__73: feeAmount < 1000. */
    boolean rule73FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__74: amount > 25000. */
    boolean rule74Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__75: score >= 7. */
    boolean rule75Score(PriceBook priceBook) {
        return priceBook.getScore() >= 7;
    }

    /** PRICE__76: limitAmount >= 5000. */
    boolean rule76LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__77: term < 27. */
    boolean rule77Term(PriceBook priceBook) {
        return priceBook.getTerm() < 27;
    }

    /** PRICE__78: priority > 4. */
    boolean rule78Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 4;
    }

    /** PRICE__79: ratePercent > 17.9. */
    boolean rule79RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("17.9")) > 0;
    }

    /** PRICE__80: attempts >= 9. */
    boolean rule80Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 9;
    }

    /** PRICE__81: feeAmount >= 10000. */
    boolean rule81FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__82: amount < 25000. */
    boolean rule82Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__83: score >= 21. */
    boolean rule83Score(PriceBook priceBook) {
        return priceBook.getScore() >= 21;
    }

    /** PRICE__84: limitAmount >= 5000. */
    boolean rule84LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRICE__85: term > 38. */
    boolean rule85Term(PriceBook priceBook) {
        return priceBook.getTerm() > 38;
    }

    /** PRICE__86: priority > 19. */
    boolean rule86Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 19;
    }

    /** PRICE__87: ratePercent > 23.22. */
    boolean rule87RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("23.22")) > 0;
    }

    /** PRICE__88: attempts > 38. */
    boolean rule88Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 38;
    }

    /** PRICE__89: feeAmount < 25000. */
    boolean rule89FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__90: amount < 25000. */
    boolean rule90Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__91: score >= 8. */
    boolean rule91Score(PriceBook priceBook) {
        return priceBook.getScore() >= 8;
    }

    /** PRICE__92: limitAmount < 5000. */
    boolean rule92LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__93: term > 16. */
    boolean rule93Term(PriceBook priceBook) {
        return priceBook.getTerm() > 16;
    }

    /** PRICE__94: priority < 18. */
    boolean rule94Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 18;
    }

    /** PRICE__95: ratePercent < 22.82. */
    boolean rule95RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("22.82")) < 0;
    }

    /** PRICE__96: attempts < 38. */
    boolean rule96Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 38;
    }

    /** PRICE__97: feeAmount >= 500. */
    boolean rule97FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}
