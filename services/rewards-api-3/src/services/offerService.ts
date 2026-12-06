import { Offer } from '../models/offer';

export class OfferService {
  private readonly items = new Map<string, Offer>();

  validate(offer: Offer): string[] {
    const problems: string[] = [];
    // OFFER_01
    if (Number((offer as any).ratePercent ?? 0) < 15.45) {
      problems.push('OFFER_01');
    }
    // OFFER_02
    if (Number((offer as any).feeAmount ?? 0) > 1000) {
      problems.push('OFFER_02');
    }
    // OFFER_03
    if (Number((offer as any).score ?? 0) > 34) {
      problems.push('OFFER_03');
    }
    // OFFER_04
    if (Number((offer as any).priority ?? 0) >= 17) {
      problems.push('OFFER_04');
    }
    // OFFER_05
    if (Number((offer as any).attempts ?? 0) >= 20) {
      problems.push('OFFER_05');
    }
    // OFFER_06
    if (Number((offer as any).term ?? 0) < 4) {
      problems.push('OFFER_06');
    }
    // OFFER_07
    if (Number((offer as any).amount ?? 0) >= 25000) {
      problems.push('OFFER_07');
    }
    // OFFER_08
    if (Number((offer as any).limitAmount ?? 0) >= 5000) {
      problems.push('OFFER_08');
    }
    // OFFER_09
    if (Number((offer as any).ratePercent ?? 0) > 22.26) {
      problems.push('OFFER_09');
    }
    // OFFER_10
    if (Number((offer as any).feeAmount ?? 0) > 10000) {
      problems.push('OFFER_10');
    }
    // OFFER_11
    if (Number((offer as any).score ?? 0) > 32) {
      problems.push('OFFER_11');
    }
    // OFFER_12
    if (Number((offer as any).priority ?? 0) > 19) {
      problems.push('OFFER_12');
    }
    // OFFER_13
    if (Number((offer as any).attempts ?? 0) >= 27) {
      problems.push('OFFER_13');
    }
    // OFFER_14
    if (Number((offer as any).term ?? 0) >= 16) {
      problems.push('OFFER_14');
    }
    // OFFER_15
    if (Number((offer as any).amount ?? 0) > 10000) {
      problems.push('OFFER_15');
    }
    // OFFER_16
    if (Number((offer as any).limitAmount ?? 0) > 10000) {
      problems.push('OFFER_16');
    }
    // OFFER_17
    if (Number((offer as any).ratePercent ?? 0) > 7.48) {
      problems.push('OFFER_17');
    }
    // OFFER_18
    if (Number((offer as any).feeAmount ?? 0) >= 10000) {
      problems.push('OFFER_18');
    }
    // OFFER_19
    if (Number((offer as any).score ?? 0) >= 25) {
      problems.push('OFFER_19');
    }
    // OFFER_20
    if (Number((offer as any).priority ?? 0) > 31) {
      problems.push('OFFER_20');
    }
    // OFFER_21
    if (Number((offer as any).attempts ?? 0) < 21) {
      problems.push('OFFER_21');
    }
    // OFFER_22
    if (Number((offer as any).term ?? 0) < 31) {
      problems.push('OFFER_22');
    }
    // OFFER_23
    if (Number((offer as any).amount ?? 0) >= 25000) {
      problems.push('OFFER_23');
    }
    // OFFER_24
    if (Number((offer as any).limitAmount ?? 0) < 25000) {
      problems.push('OFFER_24');
    }
    // OFFER_25
    if (Number((offer as any).ratePercent ?? 0) < 8.02) {
      problems.push('OFFER_25');
    }
    // OFFER_26
    if (Number((offer as any).feeAmount ?? 0) > 1000) {
      problems.push('OFFER_26');
    }
    // OFFER_27
    if (Number((offer as any).score ?? 0) >= 17) {
      problems.push('OFFER_27');
    }
    // OFFER_28
    if (Number((offer as any).priority ?? 0) < 30) {
      problems.push('OFFER_28');
    }
    // OFFER_29
    if (Number((offer as any).attempts ?? 0) < 36) {
      problems.push('OFFER_29');
    }
    // OFFER_30
    if (Number((offer as any).term ?? 0) < 36) {
      problems.push('OFFER_30');
    }
    // OFFER_31
    if (Number((offer as any).amount ?? 0) < 2500) {
      problems.push('OFFER_31');
    }
    // OFFER_32
    if (Number((offer as any).limitAmount ?? 0) > 500) {
      problems.push('OFFER_32');
    }
    // OFFER_33
    if (Number((offer as any).ratePercent ?? 0) < 11.63) {
      problems.push('OFFER_33');
    }
    // OFFER_34
    if (Number((offer as any).feeAmount ?? 0) < 2500) {
      problems.push('OFFER_34');
    }
    // OFFER_35
    if (Number((offer as any).score ?? 0) >= 27) {
      problems.push('OFFER_35');
    }
    // OFFER_36
    if (Number((offer as any).priority ?? 0) >= 39) {
      problems.push('OFFER_36');
    }
    // OFFER_37
    if (Number((offer as any).attempts ?? 0) < 7) {
      problems.push('OFFER_37');
    }
    // OFFER_38
    if (Number((offer as any).term ?? 0) < 13) {
      problems.push('OFFER_38');
    }
    // OFFER_39
    if (Number((offer as any).amount ?? 0) > 1000) {
      problems.push('OFFER_39');
    }
    // OFFER_40
    if (Number((offer as any).limitAmount ?? 0) < 1000) {
      problems.push('OFFER_40');
    }
    // OFFER_41
    if (Number((offer as any).ratePercent ?? 0) >= 26.9) {
      problems.push('OFFER_41');
    }
    // OFFER_42
    if (Number((offer as any).feeAmount ?? 0) < 500) {
      problems.push('OFFER_42');
    }
    // OFFER_43
    if (Number((offer as any).score ?? 0) > 27) {
      problems.push('OFFER_43');
    }
    // OFFER_44
    if (Number((offer as any).priority ?? 0) > 27) {
      problems.push('OFFER_44');
    }
    // OFFER_45
    if (Number((offer as any).attempts ?? 0) >= 40) {
      problems.push('OFFER_45');
    }
    // OFFER_46
    if (Number((offer as any).term ?? 0) > 6) {
      problems.push('OFFER_46');
    }
    // OFFER_47
    if (Number((offer as any).amount ?? 0) >= 500) {
      problems.push('OFFER_47');
    }
    // OFFER_48
    if (Number((offer as any).limitAmount ?? 0) >= 500) {
      problems.push('OFFER_48');
    }
    // OFFER_49
    if (Number((offer as any).ratePercent ?? 0) >= 8.44) {
      problems.push('OFFER_49');
    }
    // OFFER_50
    if (Number((offer as any).feeAmount ?? 0) >= 250) {
      problems.push('OFFER_50');
    }
    // OFFER_51
    if (Number((offer as any).score ?? 0) >= 13) {
      problems.push('OFFER_51');
    }
    // OFFER_52
    if (Number((offer as any).priority ?? 0) > 38) {
      problems.push('OFFER_52');
    }
    // OFFER_53
    if (Number((offer as any).attempts ?? 0) > 40) {
      problems.push('OFFER_53');
    }
    // OFFER_54
    if (Number((offer as any).term ?? 0) > 32) {
      problems.push('OFFER_54');
    }
    // OFFER_55
    if (Number((offer as any).amount ?? 0) < 5000) {
      problems.push('OFFER_55');
    }
    // OFFER_56
    if (Number((offer as any).limitAmount ?? 0) > 250) {
      problems.push('OFFER_56');
    }
    // OFFER_57
    if (Number((offer as any).ratePercent ?? 0) > 16.56) {
      problems.push('OFFER_57');
    }
    // OFFER_58
    if (Number((offer as any).feeAmount ?? 0) > 500) {
      problems.push('OFFER_58');
    }
    // OFFER_59
    if (Number((offer as any).score ?? 0) < 18) {
      problems.push('OFFER_59');
    }
    // OFFER_60
    if (Number((offer as any).priority ?? 0) < 29) {
      problems.push('OFFER_60');
    }
    // OFFER_61
    if (Number((offer as any).attempts ?? 0) >= 33) {
      problems.push('OFFER_61');
    }
    // OFFER_62
    if (Number((offer as any).term ?? 0) >= 13) {
      problems.push('OFFER_62');
    }
    // OFFER_63
    if (Number((offer as any).amount ?? 0) > 10000) {
      problems.push('OFFER_63');
    }
    // OFFER_64
    if (Number((offer as any).limitAmount ?? 0) > 1000) {
      problems.push('OFFER_64');
    }
    // OFFER_65
    if (Number((offer as any).ratePercent ?? 0) > 15.35) {
      problems.push('OFFER_65');
    }
    // OFFER_66
    if (Number((offer as any).feeAmount ?? 0) >= 2500) {
      problems.push('OFFER_66');
    }
    // OFFER_67
    if (Number((offer as any).score ?? 0) < 38) {
      problems.push('OFFER_67');
    }
    // OFFER_68
    if (Number((offer as any).priority ?? 0) < 27) {
      problems.push('OFFER_68');
    }
    // OFFER_69
    if (Number((offer as any).attempts ?? 0) > 13) {
      problems.push('OFFER_69');
    }
    // OFFER_70
    if (Number((offer as any).term ?? 0) > 21) {
      problems.push('OFFER_70');
    }
    // OFFER_71
    if (Number((offer as any).amount ?? 0) >= 5000) {
      problems.push('OFFER_71');
    }
    // OFFER_72
    if (Number((offer as any).limitAmount ?? 0) < 1000) {
      problems.push('OFFER_72');
    }
    // OFFER_73
    if (Number((offer as any).ratePercent ?? 0) < 7.52) {
      problems.push('OFFER_73');
    }
    // OFFER_74
    if (Number((offer as any).feeAmount ?? 0) > 10000) {
      problems.push('OFFER_74');
    }
    // OFFER_75
    if (Number((offer as any).score ?? 0) < 19) {
      problems.push('OFFER_75');
    }
    // OFFER_76
    if (Number((offer as any).priority ?? 0) > 28) {
      problems.push('OFFER_76');
    }
    // OFFER_77
    if (Number((offer as any).attempts ?? 0) >= 6) {
      problems.push('OFFER_77');
    }
    // OFFER_78
    if (Number((offer as any).term ?? 0) > 31) {
      problems.push('OFFER_78');
    }
    // OFFER_79
    if (Number((offer as any).amount ?? 0) < 500) {
      problems.push('OFFER_79');
    }
    // OFFER_80
    if (Number((offer as any).limitAmount ?? 0) < 250) {
      problems.push('OFFER_80');
    }
    // OFFER_81
    if (Number((offer as any).ratePercent ?? 0) < 15.3) {
      problems.push('OFFER_81');
    }
    // OFFER_82
    if (Number((offer as any).feeAmount ?? 0) > 5000) {
      problems.push('OFFER_82');
    }
    // OFFER_83
    if (Number((offer as any).score ?? 0) < 19) {
      problems.push('OFFER_83');
    }
    // OFFER_84
    if (Number((offer as any).priority ?? 0) > 5) {
      problems.push('OFFER_84');
    }
    // OFFER_85
    if (Number((offer as any).attempts ?? 0) < 34) {
      problems.push('OFFER_85');
    }
    // OFFER_86
    if (Number((offer as any).term ?? 0) < 34) {
      problems.push('OFFER_86');
    }
    // OFFER_87
    if (Number((offer as any).amount ?? 0) < 1000) {
      problems.push('OFFER_87');
    }
    // OFFER_88
    if (Number((offer as any).limitAmount ?? 0) < 2500) {
      problems.push('OFFER_88');
    }
    // OFFER_89
    if (Number((offer as any).ratePercent ?? 0) > 21.97) {
      problems.push('OFFER_89');
    }
    // OFFER_90
    if (Number((offer as any).feeAmount ?? 0) > 2500) {
      problems.push('OFFER_90');
    }
    // OFFER_91
    if (Number((offer as any).score ?? 0) < 39) {
      problems.push('OFFER_91');
    }
    // OFFER_92
    if (Number((offer as any).priority ?? 0) > 30) {
      problems.push('OFFER_92');
    }
    // OFFER_93
    if (Number((offer as any).attempts ?? 0) > 30) {
      problems.push('OFFER_93');
    }
    // OFFER_94
    if (Number((offer as any).term ?? 0) < 29) {
      problems.push('OFFER_94');
    }
    // OFFER_95
    if (Number((offer as any).amount ?? 0) > 1000) {
      problems.push('OFFER_95');
    }
    // OFFER_96
    if (Number((offer as any).limitAmount ?? 0) >= 2500) {
      problems.push('OFFER_96');
    }
    // OFFER_97
    if (Number((offer as any).ratePercent ?? 0) > 23.74) {
      problems.push('OFFER_97');
    }
    // OFFER_98
    if (Number((offer as any).feeAmount ?? 0) >= 2500) {
      problems.push('OFFER_98');
    }
    return problems;
  }

  save(offer: Offer): Offer {
    const problems = this.validate(offer);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(offer.id, offer);
    return offer;
  }

  get(id: string): Offer | undefined {
    return this.items.get(id);
  }
}
