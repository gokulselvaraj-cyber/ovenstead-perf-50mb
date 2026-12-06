package com.ovenstead.pricing.store2.service;

import com.ovenstead.pricing.store2.domain.PriceBook;
import com.ovenstead.pricing.store2.repository.PriceBookRepository;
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
        if (rule1LimitAmount(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2Score(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3Amount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4Term(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5FeeAmount(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6RatePercent(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7Priority(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Attempts(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9LimitAmount(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10Score(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11Amount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12Term(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13FeeAmount(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14RatePercent(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15Priority(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Attempts(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17LimitAmount(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18Score(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19Amount(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20Term(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21FeeAmount(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22RatePercent(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23Priority(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Attempts(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25LimitAmount(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26Score(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27Amount(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28Term(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29FeeAmount(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30RatePercent(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31Priority(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Attempts(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33LimitAmount(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34Score(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35Amount(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36Term(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37FeeAmount(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38RatePercent(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39Priority(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Attempts(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41LimitAmount(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42Score(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43Amount(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44Term(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45FeeAmount(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46RatePercent(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47Priority(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Attempts(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49LimitAmount(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50Score(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51Amount(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52Term(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53FeeAmount(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54RatePercent(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55Priority(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Attempts(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57LimitAmount(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58Score(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59Amount(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60Term(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61FeeAmount(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62RatePercent(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63Priority(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Attempts(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65LimitAmount(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66Score(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67Amount(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68Term(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69FeeAmount(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70RatePercent(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71Priority(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Attempts(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73LimitAmount(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74Score(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75Amount(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76Term(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77FeeAmount(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78RatePercent(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79Priority(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Attempts(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81LimitAmount(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82Score(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83Amount(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84Term(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85FeeAmount(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86RatePercent(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87Priority(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Attempts(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89LimitAmount(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90Score(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91Amount(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92Term(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93FeeAmount(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94RatePercent(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95Priority(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Attempts(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97LimitAmount(priceBook)) {
            problems.add("PRICE__97");
        }
        if (rule98Score(priceBook)) {
            problems.add("PRICE__98");
        }
        return problems;
    }

    /** PRICE__01: limitAmount > 1000. */
    boolean rule1LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__02: score < 13. */
    boolean rule2Score(PriceBook priceBook) {
        return priceBook.getScore() < 13;
    }

    /** PRICE__03: amount >= 500. */
    boolean rule3Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__04: term < 28. */
    boolean rule4Term(PriceBook priceBook) {
        return priceBook.getTerm() < 28;
    }

    /** PRICE__05: feeAmount > 10000. */
    boolean rule5FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__06: ratePercent < 23.1. */
    boolean rule6RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("23.1")) < 0;
    }

    /** PRICE__07: priority > 20. */
    boolean rule7Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 20;
    }

    /** PRICE__08: attempts < 7. */
    boolean rule8Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 7;
    }

    /** PRICE__09: limitAmount >= 25000. */
    boolean rule9LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__10: score < 20. */
    boolean rule10Score(PriceBook priceBook) {
        return priceBook.getScore() < 20;
    }

    /** PRICE__11: amount >= 10000. */
    boolean rule11Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__12: term < 26. */
    boolean rule12Term(PriceBook priceBook) {
        return priceBook.getTerm() < 26;
    }

    /** PRICE__13: feeAmount < 25000. */
    boolean rule13FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__14: ratePercent < 26.81. */
    boolean rule14RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("26.81")) < 0;
    }

    /** PRICE__15: priority < 11. */
    boolean rule15Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 11;
    }

    /** PRICE__16: attempts >= 17. */
    boolean rule16Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 17;
    }

    /** PRICE__17: limitAmount > 10000. */
    boolean rule17LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__18: score < 26. */
    boolean rule18Score(PriceBook priceBook) {
        return priceBook.getScore() < 26;
    }

    /** PRICE__19: amount < 250. */
    boolean rule19Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__20: term >= 34. */
    boolean rule20Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 34;
    }

    /** PRICE__21: feeAmount > 1000. */
    boolean rule21FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__22: ratePercent >= 28.44. */
    boolean rule22RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("28.44")) >= 0;
    }

    /** PRICE__23: priority < 8. */
    boolean rule23Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 8;
    }

    /** PRICE__24: attempts < 24. */
    boolean rule24Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 24;
    }

    /** PRICE__25: limitAmount < 5000. */
    boolean rule25LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRICE__26: score >= 26. */
    boolean rule26Score(PriceBook priceBook) {
        return priceBook.getScore() >= 26;
    }

    /** PRICE__27: amount >= 10000. */
    boolean rule27Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__28: term > 30. */
    boolean rule28Term(PriceBook priceBook) {
        return priceBook.getTerm() > 30;
    }

    /** PRICE__29: feeAmount > 2500. */
    boolean rule29FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__30: ratePercent < 25.03. */
    boolean rule30RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.03")) < 0;
    }

    /** PRICE__31: priority < 13. */
    boolean rule31Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 13;
    }

    /** PRICE__32: attempts > 29. */
    boolean rule32Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 29;
    }

    /** PRICE__33: limitAmount >= 250. */
    boolean rule33LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__34: score < 38. */
    boolean rule34Score(PriceBook priceBook) {
        return priceBook.getScore() < 38;
    }

    /** PRICE__35: amount < 2500. */
    boolean rule35Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__36: term >= 2. */
    boolean rule36Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 2;
    }

    /** PRICE__37: feeAmount >= 250. */
    boolean rule37FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__38: ratePercent >= 8.24. */
    boolean rule38RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("8.24")) >= 0;
    }

    /** PRICE__39: priority >= 20. */
    boolean rule39Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 20;
    }

    /** PRICE__40: attempts < 6. */
    boolean rule40Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 6;
    }

    /** PRICE__41: limitAmount > 500. */
    boolean rule41LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__42: score >= 35. */
    boolean rule42Score(PriceBook priceBook) {
        return priceBook.getScore() >= 35;
    }

    /** PRICE__43: amount >= 2500. */
    boolean rule43Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__44: term < 21. */
    boolean rule44Term(PriceBook priceBook) {
        return priceBook.getTerm() < 21;
    }

    /** PRICE__45: feeAmount > 5000. */
    boolean rule45FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRICE__46: ratePercent >= 15.92. */
    boolean rule46RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("15.92")) >= 0;
    }

    /** PRICE__47: priority >= 20. */
    boolean rule47Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 20;
    }

    /** PRICE__48: attempts > 28. */
    boolean rule48Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 28;
    }

    /** PRICE__49: limitAmount < 500. */
    boolean rule49LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__50: score < 31. */
    boolean rule50Score(PriceBook priceBook) {
        return priceBook.getScore() < 31;
    }

    /** PRICE__51: amount < 2500. */
    boolean rule51Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRICE__52: term > 6. */
    boolean rule52Term(PriceBook priceBook) {
        return priceBook.getTerm() > 6;
    }

    /** PRICE__53: feeAmount < 25000. */
    boolean rule53FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__54: ratePercent < 1.69. */
    boolean rule54RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.69")) < 0;
    }

    /** PRICE__55: priority > 26. */
    boolean rule55Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 26;
    }

    /** PRICE__56: attempts > 2. */
    boolean rule56Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 2;
    }

    /** PRICE__57: limitAmount >= 1000. */
    boolean rule57LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__58: score >= 7. */
    boolean rule58Score(PriceBook priceBook) {
        return priceBook.getScore() >= 7;
    }

    /** PRICE__59: amount > 1000. */
    boolean rule59Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRICE__60: term >= 24. */
    boolean rule60Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 24;
    }

    /** PRICE__61: feeAmount > 250. */
    boolean rule61FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__62: ratePercent > 25.11. */
    boolean rule62RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.11")) > 0;
    }

    /** PRICE__63: priority >= 26. */
    boolean rule63Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 26;
    }

    /** PRICE__64: attempts > 4. */
    boolean rule64Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 4;
    }

    /** PRICE__65: limitAmount < 10000. */
    boolean rule65LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__66: score > 30. */
    boolean rule66Score(PriceBook priceBook) {
        return priceBook.getScore() > 30;
    }

    /** PRICE__67: amount > 10000. */
    boolean rule67Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__68: term < 40. */
    boolean rule68Term(PriceBook priceBook) {
        return priceBook.getTerm() < 40;
    }

    /** PRICE__69: feeAmount < 250. */
    boolean rule69FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__70: ratePercent >= 5.18. */
    boolean rule70RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("5.18")) >= 0;
    }

    /** PRICE__71: priority < 40. */
    boolean rule71Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 40;
    }

    /** PRICE__72: attempts < 6. */
    boolean rule72Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 6;
    }

    /** PRICE__73: limitAmount < 1000. */
    boolean rule73LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__74: score < 15. */
    boolean rule74Score(PriceBook priceBook) {
        return priceBook.getScore() < 15;
    }

    /** PRICE__75: amount < 500. */
    boolean rule75Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__76: term < 17. */
    boolean rule76Term(PriceBook priceBook) {
        return priceBook.getTerm() < 17;
    }

    /** PRICE__77: feeAmount < 500. */
    boolean rule77FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__78: ratePercent < 11.87. */
    boolean rule78RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("11.87")) < 0;
    }

    /** PRICE__79: priority > 2. */
    boolean rule79Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 2;
    }

    /** PRICE__80: attempts >= 31. */
    boolean rule80Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 31;
    }

    /** PRICE__81: limitAmount < 10000. */
    boolean rule81LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__82: score < 11. */
    boolean rule82Score(PriceBook priceBook) {
        return priceBook.getScore() < 11;
    }

    /** PRICE__83: amount >= 250. */
    boolean rule83Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__84: term > 15. */
    boolean rule84Term(PriceBook priceBook) {
        return priceBook.getTerm() > 15;
    }

    /** PRICE__85: feeAmount >= 1000. */
    boolean rule85FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__86: ratePercent >= 1.85. */
    boolean rule86RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.85")) >= 0;
    }

    /** PRICE__87: priority >= 15. */
    boolean rule87Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 15;
    }

    /** PRICE__88: attempts < 22. */
    boolean rule88Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 22;
    }

    /** PRICE__89: limitAmount > 250. */
    boolean rule89LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRICE__90: score >= 25. */
    boolean rule90Score(PriceBook priceBook) {
        return priceBook.getScore() >= 25;
    }

    /** PRICE__91: amount >= 2500. */
    boolean rule91Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__92: term >= 35. */
    boolean rule92Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 35;
    }

    /** PRICE__93: feeAmount >= 25000. */
    boolean rule93FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRICE__94: ratePercent > 16.26. */
    boolean rule94RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("16.26")) > 0;
    }

    /** PRICE__95: priority >= 26. */
    boolean rule95Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 26;
    }

    /** PRICE__96: attempts >= 34. */
    boolean rule96Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 34;
    }

    /** PRICE__97: limitAmount > 2500. */
    boolean rule97LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__98: score >= 16. */
    boolean rule98Score(PriceBook priceBook) {
        return priceBook.getScore() >= 16;
    }
}
