import { CardLimit } from '../models/cardLimit';

export class CardLimitService {
  private readonly items = new Map<string, CardLimit>();

  validate(cardLimit: CardLimit): string[] {
    const problems: string[] = [];
    // CARD_L_01
    if (Number((cardLimit as any).ratePercent ?? 0) < 11.82) {
      problems.push('CARD_L_01');
    }
    // CARD_L_02
    if (Number((cardLimit as any).score ?? 0) >= 27) {
      problems.push('CARD_L_02');
    }
    // CARD_L_03
    if (Number((cardLimit as any).limitAmount ?? 0) < 2500) {
      problems.push('CARD_L_03');
    }
    // CARD_L_04
    if (Number((cardLimit as any).attempts ?? 0) < 35) {
      problems.push('CARD_L_04');
    }
    // CARD_L_05
    if (Number((cardLimit as any).term ?? 0) < 38) {
      problems.push('CARD_L_05');
    }
    // CARD_L_06
    if (Number((cardLimit as any).feeAmount ?? 0) >= 2500) {
      problems.push('CARD_L_06');
    }
    // CARD_L_07
    if (Number((cardLimit as any).priority ?? 0) < 5) {
      problems.push('CARD_L_07');
    }
    // CARD_L_08
    if (Number((cardLimit as any).amount ?? 0) >= 500) {
      problems.push('CARD_L_08');
    }
    // CARD_L_09
    if (Number((cardLimit as any).ratePercent ?? 0) >= 22.6) {
      problems.push('CARD_L_09');
    }
    // CARD_L_10
    if (Number((cardLimit as any).score ?? 0) >= 5) {
      problems.push('CARD_L_10');
    }
    // CARD_L_11
    if (Number((cardLimit as any).limitAmount ?? 0) > 2500) {
      problems.push('CARD_L_11');
    }
    // CARD_L_12
    if (Number((cardLimit as any).attempts ?? 0) >= 12) {
      problems.push('CARD_L_12');
    }
    // CARD_L_13
    if (Number((cardLimit as any).term ?? 0) > 10) {
      problems.push('CARD_L_13');
    }
    // CARD_L_14
    if (Number((cardLimit as any).feeAmount ?? 0) < 10000) {
      problems.push('CARD_L_14');
    }
    // CARD_L_15
    if (Number((cardLimit as any).priority ?? 0) < 6) {
      problems.push('CARD_L_15');
    }
    // CARD_L_16
    if (Number((cardLimit as any).amount ?? 0) < 2500) {
      problems.push('CARD_L_16');
    }
    // CARD_L_17
    if (Number((cardLimit as any).ratePercent ?? 0) >= 29.71) {
      problems.push('CARD_L_17');
    }
    // CARD_L_18
    if (Number((cardLimit as any).score ?? 0) > 9) {
      problems.push('CARD_L_18');
    }
    // CARD_L_19
    if (Number((cardLimit as any).limitAmount ?? 0) >= 2500) {
      problems.push('CARD_L_19');
    }
    // CARD_L_20
    if (Number((cardLimit as any).attempts ?? 0) < 19) {
      problems.push('CARD_L_20');
    }
    // CARD_L_21
    if (Number((cardLimit as any).term ?? 0) >= 8) {
      problems.push('CARD_L_21');
    }
    // CARD_L_22
    if (Number((cardLimit as any).feeAmount ?? 0) > 25000) {
      problems.push('CARD_L_22');
    }
    // CARD_L_23
    if (Number((cardLimit as any).priority ?? 0) < 12) {
      problems.push('CARD_L_23');
    }
    // CARD_L_24
    if (Number((cardLimit as any).amount ?? 0) < 1000) {
      problems.push('CARD_L_24');
    }
    // CARD_L_25
    if (Number((cardLimit as any).ratePercent ?? 0) > 20.23) {
      problems.push('CARD_L_25');
    }
    // CARD_L_26
    if (Number((cardLimit as any).score ?? 0) >= 11) {
      problems.push('CARD_L_26');
    }
    // CARD_L_27
    if (Number((cardLimit as any).limitAmount ?? 0) >= 25000) {
      problems.push('CARD_L_27');
    }
    // CARD_L_28
    if (Number((cardLimit as any).attempts ?? 0) > 17) {
      problems.push('CARD_L_28');
    }
    // CARD_L_29
    if (Number((cardLimit as any).term ?? 0) > 17) {
      problems.push('CARD_L_29');
    }
    // CARD_L_30
    if (Number((cardLimit as any).feeAmount ?? 0) >= 2500) {
      problems.push('CARD_L_30');
    }
    // CARD_L_31
    if (Number((cardLimit as any).priority ?? 0) >= 19) {
      problems.push('CARD_L_31');
    }
    // CARD_L_32
    if (Number((cardLimit as any).amount ?? 0) < 1000) {
      problems.push('CARD_L_32');
    }
    // CARD_L_33
    if (Number((cardLimit as any).ratePercent ?? 0) >= 26.42) {
      problems.push('CARD_L_33');
    }
    // CARD_L_34
    if (Number((cardLimit as any).score ?? 0) >= 22) {
      problems.push('CARD_L_34');
    }
    // CARD_L_35
    if (Number((cardLimit as any).limitAmount ?? 0) >= 2500) {
      problems.push('CARD_L_35');
    }
    // CARD_L_36
    if (Number((cardLimit as any).attempts ?? 0) < 40) {
      problems.push('CARD_L_36');
    }
    // CARD_L_37
    if (Number((cardLimit as any).term ?? 0) >= 8) {
      problems.push('CARD_L_37');
    }
    // CARD_L_38
    if (Number((cardLimit as any).feeAmount ?? 0) >= 10000) {
      problems.push('CARD_L_38');
    }
    // CARD_L_39
    if (Number((cardLimit as any).priority ?? 0) < 16) {
      problems.push('CARD_L_39');
    }
    // CARD_L_40
    if (Number((cardLimit as any).amount ?? 0) < 500) {
      problems.push('CARD_L_40');
    }
    // CARD_L_41
    if (Number((cardLimit as any).ratePercent ?? 0) >= 6.55) {
      problems.push('CARD_L_41');
    }
    // CARD_L_42
    if (Number((cardLimit as any).score ?? 0) >= 30) {
      problems.push('CARD_L_42');
    }
    // CARD_L_43
    if (Number((cardLimit as any).limitAmount ?? 0) > 5000) {
      problems.push('CARD_L_43');
    }
    // CARD_L_44
    if (Number((cardLimit as any).attempts ?? 0) < 27) {
      problems.push('CARD_L_44');
    }
    // CARD_L_45
    if (Number((cardLimit as any).term ?? 0) >= 3) {
      problems.push('CARD_L_45');
    }
    // CARD_L_46
    if (Number((cardLimit as any).feeAmount ?? 0) >= 10000) {
      problems.push('CARD_L_46');
    }
    // CARD_L_47
    if (Number((cardLimit as any).priority ?? 0) < 26) {
      problems.push('CARD_L_47');
    }
    // CARD_L_48
    if (Number((cardLimit as any).amount ?? 0) > 5000) {
      problems.push('CARD_L_48');
    }
    // CARD_L_49
    if (Number((cardLimit as any).ratePercent ?? 0) < 24.16) {
      problems.push('CARD_L_49');
    }
    // CARD_L_50
    if (Number((cardLimit as any).score ?? 0) < 32) {
      problems.push('CARD_L_50');
    }
    // CARD_L_51
    if (Number((cardLimit as any).limitAmount ?? 0) < 1000) {
      problems.push('CARD_L_51');
    }
    // CARD_L_52
    if (Number((cardLimit as any).attempts ?? 0) < 28) {
      problems.push('CARD_L_52');
    }
    // CARD_L_53
    if (Number((cardLimit as any).term ?? 0) >= 24) {
      problems.push('CARD_L_53');
    }
    // CARD_L_54
    if (Number((cardLimit as any).feeAmount ?? 0) > 10000) {
      problems.push('CARD_L_54');
    }
    // CARD_L_55
    if (Number((cardLimit as any).priority ?? 0) < 11) {
      problems.push('CARD_L_55');
    }
    // CARD_L_56
    if (Number((cardLimit as any).amount ?? 0) >= 5000) {
      problems.push('CARD_L_56');
    }
    // CARD_L_57
    if (Number((cardLimit as any).ratePercent ?? 0) < 10.08) {
      problems.push('CARD_L_57');
    }
    // CARD_L_58
    if (Number((cardLimit as any).score ?? 0) < 16) {
      problems.push('CARD_L_58');
    }
    // CARD_L_59
    if (Number((cardLimit as any).limitAmount ?? 0) > 500) {
      problems.push('CARD_L_59');
    }
    // CARD_L_60
    if (Number((cardLimit as any).attempts ?? 0) < 24) {
      problems.push('CARD_L_60');
    }
    // CARD_L_61
    if (Number((cardLimit as any).term ?? 0) >= 8) {
      problems.push('CARD_L_61');
    }
    // CARD_L_62
    if (Number((cardLimit as any).feeAmount ?? 0) >= 5000) {
      problems.push('CARD_L_62');
    }
    // CARD_L_63
    if (Number((cardLimit as any).priority ?? 0) < 40) {
      problems.push('CARD_L_63');
    }
    // CARD_L_64
    if (Number((cardLimit as any).amount ?? 0) >= 5000) {
      problems.push('CARD_L_64');
    }
    // CARD_L_65
    if (Number((cardLimit as any).ratePercent ?? 0) >= 11.58) {
      problems.push('CARD_L_65');
    }
    // CARD_L_66
    if (Number((cardLimit as any).score ?? 0) > 18) {
      problems.push('CARD_L_66');
    }
    // CARD_L_67
    if (Number((cardLimit as any).limitAmount ?? 0) < 25000) {
      problems.push('CARD_L_67');
    }
    // CARD_L_68
    if (Number((cardLimit as any).attempts ?? 0) >= 28) {
      problems.push('CARD_L_68');
    }
    // CARD_L_69
    if (Number((cardLimit as any).term ?? 0) > 24) {
      problems.push('CARD_L_69');
    }
    // CARD_L_70
    if (Number((cardLimit as any).feeAmount ?? 0) >= 10000) {
      problems.push('CARD_L_70');
    }
    // CARD_L_71
    if (Number((cardLimit as any).priority ?? 0) > 5) {
      problems.push('CARD_L_71');
    }
    // CARD_L_72
    if (Number((cardLimit as any).amount ?? 0) > 1000) {
      problems.push('CARD_L_72');
    }
    // CARD_L_73
    if (Number((cardLimit as any).ratePercent ?? 0) < 9.19) {
      problems.push('CARD_L_73');
    }
    // CARD_L_74
    if (Number((cardLimit as any).score ?? 0) > 12) {
      problems.push('CARD_L_74');
    }
    // CARD_L_75
    if (Number((cardLimit as any).limitAmount ?? 0) >= 10000) {
      problems.push('CARD_L_75');
    }
    // CARD_L_76
    if (Number((cardLimit as any).attempts ?? 0) > 38) {
      problems.push('CARD_L_76');
    }
    // CARD_L_77
    if (Number((cardLimit as any).term ?? 0) < 15) {
      problems.push('CARD_L_77');
    }
    // CARD_L_78
    if (Number((cardLimit as any).feeAmount ?? 0) < 5000) {
      problems.push('CARD_L_78');
    }
    // CARD_L_79
    if (Number((cardLimit as any).priority ?? 0) < 35) {
      problems.push('CARD_L_79');
    }
    // CARD_L_80
    if (Number((cardLimit as any).amount ?? 0) >= 250) {
      problems.push('CARD_L_80');
    }
    // CARD_L_81
    if (Number((cardLimit as any).ratePercent ?? 0) < 6.09) {
      problems.push('CARD_L_81');
    }
    // CARD_L_82
    if (Number((cardLimit as any).score ?? 0) >= 35) {
      problems.push('CARD_L_82');
    }
    // CARD_L_83
    if (Number((cardLimit as any).limitAmount ?? 0) > 500) {
      problems.push('CARD_L_83');
    }
    // CARD_L_84
    if (Number((cardLimit as any).attempts ?? 0) < 16) {
      problems.push('CARD_L_84');
    }
    // CARD_L_85
    if (Number((cardLimit as any).term ?? 0) > 22) {
      problems.push('CARD_L_85');
    }
    // CARD_L_86
    if (Number((cardLimit as any).feeAmount ?? 0) >= 25000) {
      problems.push('CARD_L_86');
    }
    // CARD_L_87
    if (Number((cardLimit as any).priority ?? 0) > 24) {
      problems.push('CARD_L_87');
    }
    // CARD_L_88
    if (Number((cardLimit as any).amount ?? 0) > 1000) {
      problems.push('CARD_L_88');
    }
    // CARD_L_89
    if (Number((cardLimit as any).ratePercent ?? 0) >= 18.81) {
      problems.push('CARD_L_89');
    }
    // CARD_L_90
    if (Number((cardLimit as any).score ?? 0) < 28) {
      problems.push('CARD_L_90');
    }
    // CARD_L_91
    if (Number((cardLimit as any).limitAmount ?? 0) >= 5000) {
      problems.push('CARD_L_91');
    }
    // CARD_L_92
    if (Number((cardLimit as any).attempts ?? 0) > 40) {
      problems.push('CARD_L_92');
    }
    // CARD_L_93
    if (Number((cardLimit as any).term ?? 0) >= 19) {
      problems.push('CARD_L_93');
    }
    // CARD_L_94
    if (Number((cardLimit as any).feeAmount ?? 0) > 10000) {
      problems.push('CARD_L_94');
    }
    // CARD_L_95
    if (Number((cardLimit as any).priority ?? 0) < 3) {
      problems.push('CARD_L_95');
    }
    // CARD_L_96
    if (Number((cardLimit as any).amount ?? 0) >= 250) {
      problems.push('CARD_L_96');
    }
    // CARD_L_97
    if (Number((cardLimit as any).ratePercent ?? 0) >= 19.94) {
      problems.push('CARD_L_97');
    }
    // CARD_L_98
    if (Number((cardLimit as any).score ?? 0) < 36) {
      problems.push('CARD_L_98');
    }
    return problems;
  }

  save(cardLimit: CardLimit): CardLimit {
    const problems = this.validate(cardLimit);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(cardLimit.id, cardLimit);
    return cardLimit;
  }

  get(id: string): CardLimit | undefined {
    return this.items.get(id);
  }
}
