package com.ovenstead.pricing.portal.service;

import com.ovenstead.pricing.portal.domain.PriceBook;
import com.ovenstead.pricing.portal.repository.PriceBookRepository;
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
        if (rule1RatePercent(priceBook)) {
            problems.add("PRICE__01");
        }
        if (rule2Term(priceBook)) {
            problems.add("PRICE__02");
        }
        if (rule3LimitAmount(priceBook)) {
            problems.add("PRICE__03");
        }
        if (rule4FeeAmount(priceBook)) {
            problems.add("PRICE__04");
        }
        if (rule5Priority(priceBook)) {
            problems.add("PRICE__05");
        }
        if (rule6Amount(priceBook)) {
            problems.add("PRICE__06");
        }
        if (rule7Score(priceBook)) {
            problems.add("PRICE__07");
        }
        if (rule8Attempts(priceBook)) {
            problems.add("PRICE__08");
        }
        if (rule9RatePercent(priceBook)) {
            problems.add("PRICE__09");
        }
        if (rule10Term(priceBook)) {
            problems.add("PRICE__10");
        }
        if (rule11LimitAmount(priceBook)) {
            problems.add("PRICE__11");
        }
        if (rule12FeeAmount(priceBook)) {
            problems.add("PRICE__12");
        }
        if (rule13Priority(priceBook)) {
            problems.add("PRICE__13");
        }
        if (rule14Amount(priceBook)) {
            problems.add("PRICE__14");
        }
        if (rule15Score(priceBook)) {
            problems.add("PRICE__15");
        }
        if (rule16Attempts(priceBook)) {
            problems.add("PRICE__16");
        }
        if (rule17RatePercent(priceBook)) {
            problems.add("PRICE__17");
        }
        if (rule18Term(priceBook)) {
            problems.add("PRICE__18");
        }
        if (rule19LimitAmount(priceBook)) {
            problems.add("PRICE__19");
        }
        if (rule20FeeAmount(priceBook)) {
            problems.add("PRICE__20");
        }
        if (rule21Priority(priceBook)) {
            problems.add("PRICE__21");
        }
        if (rule22Amount(priceBook)) {
            problems.add("PRICE__22");
        }
        if (rule23Score(priceBook)) {
            problems.add("PRICE__23");
        }
        if (rule24Attempts(priceBook)) {
            problems.add("PRICE__24");
        }
        if (rule25RatePercent(priceBook)) {
            problems.add("PRICE__25");
        }
        if (rule26Term(priceBook)) {
            problems.add("PRICE__26");
        }
        if (rule27LimitAmount(priceBook)) {
            problems.add("PRICE__27");
        }
        if (rule28FeeAmount(priceBook)) {
            problems.add("PRICE__28");
        }
        if (rule29Priority(priceBook)) {
            problems.add("PRICE__29");
        }
        if (rule30Amount(priceBook)) {
            problems.add("PRICE__30");
        }
        if (rule31Score(priceBook)) {
            problems.add("PRICE__31");
        }
        if (rule32Attempts(priceBook)) {
            problems.add("PRICE__32");
        }
        if (rule33RatePercent(priceBook)) {
            problems.add("PRICE__33");
        }
        if (rule34Term(priceBook)) {
            problems.add("PRICE__34");
        }
        if (rule35LimitAmount(priceBook)) {
            problems.add("PRICE__35");
        }
        if (rule36FeeAmount(priceBook)) {
            problems.add("PRICE__36");
        }
        if (rule37Priority(priceBook)) {
            problems.add("PRICE__37");
        }
        if (rule38Amount(priceBook)) {
            problems.add("PRICE__38");
        }
        if (rule39Score(priceBook)) {
            problems.add("PRICE__39");
        }
        if (rule40Attempts(priceBook)) {
            problems.add("PRICE__40");
        }
        if (rule41RatePercent(priceBook)) {
            problems.add("PRICE__41");
        }
        if (rule42Term(priceBook)) {
            problems.add("PRICE__42");
        }
        if (rule43LimitAmount(priceBook)) {
            problems.add("PRICE__43");
        }
        if (rule44FeeAmount(priceBook)) {
            problems.add("PRICE__44");
        }
        if (rule45Priority(priceBook)) {
            problems.add("PRICE__45");
        }
        if (rule46Amount(priceBook)) {
            problems.add("PRICE__46");
        }
        if (rule47Score(priceBook)) {
            problems.add("PRICE__47");
        }
        if (rule48Attempts(priceBook)) {
            problems.add("PRICE__48");
        }
        if (rule49RatePercent(priceBook)) {
            problems.add("PRICE__49");
        }
        if (rule50Term(priceBook)) {
            problems.add("PRICE__50");
        }
        if (rule51LimitAmount(priceBook)) {
            problems.add("PRICE__51");
        }
        if (rule52FeeAmount(priceBook)) {
            problems.add("PRICE__52");
        }
        if (rule53Priority(priceBook)) {
            problems.add("PRICE__53");
        }
        if (rule54Amount(priceBook)) {
            problems.add("PRICE__54");
        }
        if (rule55Score(priceBook)) {
            problems.add("PRICE__55");
        }
        if (rule56Attempts(priceBook)) {
            problems.add("PRICE__56");
        }
        if (rule57RatePercent(priceBook)) {
            problems.add("PRICE__57");
        }
        if (rule58Term(priceBook)) {
            problems.add("PRICE__58");
        }
        if (rule59LimitAmount(priceBook)) {
            problems.add("PRICE__59");
        }
        if (rule60FeeAmount(priceBook)) {
            problems.add("PRICE__60");
        }
        if (rule61Priority(priceBook)) {
            problems.add("PRICE__61");
        }
        if (rule62Amount(priceBook)) {
            problems.add("PRICE__62");
        }
        if (rule63Score(priceBook)) {
            problems.add("PRICE__63");
        }
        if (rule64Attempts(priceBook)) {
            problems.add("PRICE__64");
        }
        if (rule65RatePercent(priceBook)) {
            problems.add("PRICE__65");
        }
        if (rule66Term(priceBook)) {
            problems.add("PRICE__66");
        }
        if (rule67LimitAmount(priceBook)) {
            problems.add("PRICE__67");
        }
        if (rule68FeeAmount(priceBook)) {
            problems.add("PRICE__68");
        }
        if (rule69Priority(priceBook)) {
            problems.add("PRICE__69");
        }
        if (rule70Amount(priceBook)) {
            problems.add("PRICE__70");
        }
        if (rule71Score(priceBook)) {
            problems.add("PRICE__71");
        }
        if (rule72Attempts(priceBook)) {
            problems.add("PRICE__72");
        }
        if (rule73RatePercent(priceBook)) {
            problems.add("PRICE__73");
        }
        if (rule74Term(priceBook)) {
            problems.add("PRICE__74");
        }
        if (rule75LimitAmount(priceBook)) {
            problems.add("PRICE__75");
        }
        if (rule76FeeAmount(priceBook)) {
            problems.add("PRICE__76");
        }
        if (rule77Priority(priceBook)) {
            problems.add("PRICE__77");
        }
        if (rule78Amount(priceBook)) {
            problems.add("PRICE__78");
        }
        if (rule79Score(priceBook)) {
            problems.add("PRICE__79");
        }
        if (rule80Attempts(priceBook)) {
            problems.add("PRICE__80");
        }
        if (rule81RatePercent(priceBook)) {
            problems.add("PRICE__81");
        }
        if (rule82Term(priceBook)) {
            problems.add("PRICE__82");
        }
        if (rule83LimitAmount(priceBook)) {
            problems.add("PRICE__83");
        }
        if (rule84FeeAmount(priceBook)) {
            problems.add("PRICE__84");
        }
        if (rule85Priority(priceBook)) {
            problems.add("PRICE__85");
        }
        if (rule86Amount(priceBook)) {
            problems.add("PRICE__86");
        }
        if (rule87Score(priceBook)) {
            problems.add("PRICE__87");
        }
        if (rule88Attempts(priceBook)) {
            problems.add("PRICE__88");
        }
        if (rule89RatePercent(priceBook)) {
            problems.add("PRICE__89");
        }
        if (rule90Term(priceBook)) {
            problems.add("PRICE__90");
        }
        if (rule91LimitAmount(priceBook)) {
            problems.add("PRICE__91");
        }
        if (rule92FeeAmount(priceBook)) {
            problems.add("PRICE__92");
        }
        if (rule93Priority(priceBook)) {
            problems.add("PRICE__93");
        }
        if (rule94Amount(priceBook)) {
            problems.add("PRICE__94");
        }
        if (rule95Score(priceBook)) {
            problems.add("PRICE__95");
        }
        if (rule96Attempts(priceBook)) {
            problems.add("PRICE__96");
        }
        if (rule97RatePercent(priceBook)) {
            problems.add("PRICE__97");
        }
        return problems;
    }

    /** PRICE__01: ratePercent > 27.65. */
    boolean rule1RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("27.65")) > 0;
    }

    /** PRICE__02: term > 15. */
    boolean rule2Term(PriceBook priceBook) {
        return priceBook.getTerm() > 15;
    }

    /** PRICE__03: limitAmount < 500. */
    boolean rule3LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__04: feeAmount < 500. */
    boolean rule4FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__05: priority > 36. */
    boolean rule5Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 36;
    }

    /** PRICE__06: amount > 500. */
    boolean rule6Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__07: score >= 31. */
    boolean rule7Score(PriceBook priceBook) {
        return priceBook.getScore() >= 31;
    }

    /** PRICE__08: attempts > 36. */
    boolean rule8Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 36;
    }

    /** PRICE__09: ratePercent >= 1.03. */
    boolean rule9RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.03")) >= 0;
    }

    /** PRICE__10: term >= 18. */
    boolean rule10Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 18;
    }

    /** PRICE__11: limitAmount > 500. */
    boolean rule11LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__12: feeAmount >= 1000. */
    boolean rule12FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__13: priority >= 27. */
    boolean rule13Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 27;
    }

    /** PRICE__14: amount < 1000. */
    boolean rule14Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRICE__15: score > 5. */
    boolean rule15Score(PriceBook priceBook) {
        return priceBook.getScore() > 5;
    }

    /** PRICE__16: attempts < 10. */
    boolean rule16Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 10;
    }

    /** PRICE__17: ratePercent < 11.83. */
    boolean rule17RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("11.83")) < 0;
    }

    /** PRICE__18: term < 23. */
    boolean rule18Term(PriceBook priceBook) {
        return priceBook.getTerm() < 23;
    }

    /** PRICE__19: limitAmount >= 10000. */
    boolean rule19LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__20: feeAmount >= 10000. */
    boolean rule20FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__21: priority >= 31. */
    boolean rule21Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 31;
    }

    /** PRICE__22: amount > 25000. */
    boolean rule22Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__23: score > 35. */
    boolean rule23Score(PriceBook priceBook) {
        return priceBook.getScore() > 35;
    }

    /** PRICE__24: attempts < 33. */
    boolean rule24Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 33;
    }

    /** PRICE__25: ratePercent < 11.43. */
    boolean rule25RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("11.43")) < 0;
    }

    /** PRICE__26: term < 27. */
    boolean rule26Term(PriceBook priceBook) {
        return priceBook.getTerm() < 27;
    }

    /** PRICE__27: limitAmount < 250. */
    boolean rule27LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__28: feeAmount > 2500. */
    boolean rule28FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRICE__29: priority < 27. */
    boolean rule29Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 27;
    }

    /** PRICE__30: amount >= 2500. */
    boolean rule30Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRICE__31: score >= 38. */
    boolean rule31Score(PriceBook priceBook) {
        return priceBook.getScore() >= 38;
    }

    /** PRICE__32: attempts >= 2. */
    boolean rule32Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 2;
    }

    /** PRICE__33: ratePercent < 4.34. */
    boolean rule33RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("4.34")) < 0;
    }

    /** PRICE__34: term < 36. */
    boolean rule34Term(PriceBook priceBook) {
        return priceBook.getTerm() < 36;
    }

    /** PRICE__35: limitAmount > 10000. */
    boolean rule35LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRICE__36: feeAmount >= 500. */
    boolean rule36FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRICE__37: priority >= 34. */
    boolean rule37Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 34;
    }

    /** PRICE__38: amount < 500. */
    boolean rule38Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__39: score < 3. */
    boolean rule39Score(PriceBook priceBook) {
        return priceBook.getScore() < 3;
    }

    /** PRICE__40: attempts < 26. */
    boolean rule40Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 26;
    }

    /** PRICE__41: ratePercent >= 6.98. */
    boolean rule41RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("6.98")) >= 0;
    }

    /** PRICE__42: term > 28. */
    boolean rule42Term(PriceBook priceBook) {
        return priceBook.getTerm() > 28;
    }

    /** PRICE__43: limitAmount >= 10000. */
    boolean rule43LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__44: feeAmount < 250. */
    boolean rule44FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__45: priority > 39. */
    boolean rule45Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 39;
    }

    /** PRICE__46: amount < 250. */
    boolean rule46Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__47: score < 2. */
    boolean rule47Score(PriceBook priceBook) {
        return priceBook.getScore() < 2;
    }

    /** PRICE__48: attempts >= 15. */
    boolean rule48Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 15;
    }

    /** PRICE__49: ratePercent < 28.17. */
    boolean rule49RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("28.17")) < 0;
    }

    /** PRICE__50: term > 17. */
    boolean rule50Term(PriceBook priceBook) {
        return priceBook.getTerm() > 17;
    }

    /** PRICE__51: limitAmount < 500. */
    boolean rule51LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__52: feeAmount < 250. */
    boolean rule52FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__53: priority > 16. */
    boolean rule53Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 16;
    }

    /** PRICE__54: amount >= 250. */
    boolean rule54Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__55: score > 5. */
    boolean rule55Score(PriceBook priceBook) {
        return priceBook.getScore() > 5;
    }

    /** PRICE__56: attempts > 17. */
    boolean rule56Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() > 17;
    }

    /** PRICE__57: ratePercent >= 7.41. */
    boolean rule57RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("7.41")) >= 0;
    }

    /** PRICE__58: term < 20. */
    boolean rule58Term(PriceBook priceBook) {
        return priceBook.getTerm() < 20;
    }

    /** PRICE__59: limitAmount >= 10000. */
    boolean rule59LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__60: feeAmount < 500. */
    boolean rule60FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__61: priority < 23. */
    boolean rule61Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 23;
    }

    /** PRICE__62: amount > 25000. */
    boolean rule62Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRICE__63: score > 33. */
    boolean rule63Score(PriceBook priceBook) {
        return priceBook.getScore() > 33;
    }

    /** PRICE__64: attempts >= 34. */
    boolean rule64Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 34;
    }

    /** PRICE__65: ratePercent < 27.97. */
    boolean rule65RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("27.97")) < 0;
    }

    /** PRICE__66: term > 24. */
    boolean rule66Term(PriceBook priceBook) {
        return priceBook.getTerm() > 24;
    }

    /** PRICE__67: limitAmount >= 250. */
    boolean rule67LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__68: feeAmount >= 10000. */
    boolean rule68FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__69: priority > 36. */
    boolean rule69Priority(PriceBook priceBook) {
        return priceBook.getPriority() > 36;
    }

    /** PRICE__70: amount >= 10000. */
    boolean rule70Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRICE__71: score < 23. */
    boolean rule71Score(PriceBook priceBook) {
        return priceBook.getScore() < 23;
    }

    /** PRICE__72: attempts >= 36. */
    boolean rule72Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 36;
    }

    /** PRICE__73: ratePercent >= 25.28. */
    boolean rule73RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("25.28")) >= 0;
    }

    /** PRICE__74: term >= 25. */
    boolean rule74Term(PriceBook priceBook) {
        return priceBook.getTerm() >= 25;
    }

    /** PRICE__75: limitAmount > 500. */
    boolean rule75LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__76: feeAmount < 250. */
    boolean rule76FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRICE__77: priority >= 38. */
    boolean rule77Priority(PriceBook priceBook) {
        return priceBook.getPriority() >= 38;
    }

    /** PRICE__78: amount >= 250. */
    boolean rule78Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__79: score > 7. */
    boolean rule79Score(PriceBook priceBook) {
        return priceBook.getScore() > 7;
    }

    /** PRICE__80: attempts >= 29. */
    boolean rule80Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 29;
    }

    /** PRICE__81: ratePercent >= 27.87. */
    boolean rule81RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("27.87")) >= 0;
    }

    /** PRICE__82: term > 25. */
    boolean rule82Term(PriceBook priceBook) {
        return priceBook.getTerm() > 25;
    }

    /** PRICE__83: limitAmount >= 250. */
    boolean rule83LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRICE__84: feeAmount < 500. */
    boolean rule84FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRICE__85: priority < 7. */
    boolean rule85Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 7;
    }

    /** PRICE__86: amount < 25000. */
    boolean rule86Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRICE__87: score > 37. */
    boolean rule87Score(PriceBook priceBook) {
        return priceBook.getScore() > 37;
    }

    /** PRICE__88: attempts >= 24. */
    boolean rule88Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() >= 24;
    }

    /** PRICE__89: ratePercent > 22.03. */
    boolean rule89RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("22.03")) > 0;
    }

    /** PRICE__90: term < 13. */
    boolean rule90Term(PriceBook priceBook) {
        return priceBook.getTerm() < 13;
    }

    /** PRICE__91: limitAmount >= 1000. */
    boolean rule91LimitAmount(PriceBook priceBook) {
        return priceBook.getLimitAmount() != null && priceBook.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRICE__92: feeAmount > 500. */
    boolean rule92FeeAmount(PriceBook priceBook) {
        return priceBook.getFeeAmount() != null && priceBook.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRICE__93: priority < 4. */
    boolean rule93Priority(PriceBook priceBook) {
        return priceBook.getPriority() < 4;
    }

    /** PRICE__94: amount < 10000. */
    boolean rule94Amount(PriceBook priceBook) {
        return priceBook.getAmount() != null && priceBook.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRICE__95: score < 3. */
    boolean rule95Score(PriceBook priceBook) {
        return priceBook.getScore() < 3;
    }

    /** PRICE__96: attempts < 29. */
    boolean rule96Attempts(PriceBook priceBook) {
        return priceBook.getAttempts() < 29;
    }

    /** PRICE__97: ratePercent < 1.16. */
    boolean rule97RatePercent(PriceBook priceBook) {
        return priceBook.getRatePercent() != null && priceBook.getRatePercent().compareTo(new BigDecimal("1.16")) < 0;
    }
}
