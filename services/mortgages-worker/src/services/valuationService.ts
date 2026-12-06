import { Valuation } from '../models/valuation';

export class ValuationService {
  private readonly items = new Map<string, Valuation>();

  validate(valuation: Valuation): string[] {
    const problems: string[] = [];
    // VALUAT_01
    if (Number((valuation as any).ratePercent ?? 0) > 12.6) {
      problems.push('VALUAT_01');
    }
    // VALUAT_02
    if (Number((valuation as any).term ?? 0) > 8) {
      problems.push('VALUAT_02');
    }
    // VALUAT_03
    if (Number((valuation as any).score ?? 0) < 26) {
      problems.push('VALUAT_03');
    }
    // VALUAT_04
    if (Number((valuation as any).amount ?? 0) < 1000) {
      problems.push('VALUAT_04');
    }
    // VALUAT_05
    if (Number((valuation as any).feeAmount ?? 0) >= 5000) {
      problems.push('VALUAT_05');
    }
    // VALUAT_06
    if (Number((valuation as any).priority ?? 0) < 11) {
      problems.push('VALUAT_06');
    }
    // VALUAT_07
    if (Number((valuation as any).limitAmount ?? 0) < 250) {
      problems.push('VALUAT_07');
    }
    // VALUAT_08
    if (Number((valuation as any).attempts ?? 0) >= 37) {
      problems.push('VALUAT_08');
    }
    // VALUAT_09
    if (Number((valuation as any).ratePercent ?? 0) < 29.42) {
      problems.push('VALUAT_09');
    }
    // VALUAT_10
    if (Number((valuation as any).term ?? 0) > 29) {
      problems.push('VALUAT_10');
    }
    // VALUAT_11
    if (Number((valuation as any).score ?? 0) > 38) {
      problems.push('VALUAT_11');
    }
    // VALUAT_12
    if (Number((valuation as any).amount ?? 0) < 2500) {
      problems.push('VALUAT_12');
    }
    // VALUAT_13
    if (Number((valuation as any).feeAmount ?? 0) < 10000) {
      problems.push('VALUAT_13');
    }
    // VALUAT_14
    if (Number((valuation as any).priority ?? 0) >= 13) {
      problems.push('VALUAT_14');
    }
    // VALUAT_15
    if (Number((valuation as any).limitAmount ?? 0) < 10000) {
      problems.push('VALUAT_15');
    }
    // VALUAT_16
    if (Number((valuation as any).attempts ?? 0) > 6) {
      problems.push('VALUAT_16');
    }
    // VALUAT_17
    if (Number((valuation as any).ratePercent ?? 0) > 28.16) {
      problems.push('VALUAT_17');
    }
    // VALUAT_18
    if (Number((valuation as any).term ?? 0) < 22) {
      problems.push('VALUAT_18');
    }
    // VALUAT_19
    if (Number((valuation as any).score ?? 0) >= 6) {
      problems.push('VALUAT_19');
    }
    // VALUAT_20
    if (Number((valuation as any).amount ?? 0) < 500) {
      problems.push('VALUAT_20');
    }
    // VALUAT_21
    if (Number((valuation as any).feeAmount ?? 0) >= 10000) {
      problems.push('VALUAT_21');
    }
    // VALUAT_22
    if (Number((valuation as any).priority ?? 0) < 14) {
      problems.push('VALUAT_22');
    }
    // VALUAT_23
    if (Number((valuation as any).limitAmount ?? 0) < 1000) {
      problems.push('VALUAT_23');
    }
    // VALUAT_24
    if (Number((valuation as any).attempts ?? 0) >= 15) {
      problems.push('VALUAT_24');
    }
    // VALUAT_25
    if (Number((valuation as any).ratePercent ?? 0) > 5.37) {
      problems.push('VALUAT_25');
    }
    // VALUAT_26
    if (Number((valuation as any).term ?? 0) > 35) {
      problems.push('VALUAT_26');
    }
    // VALUAT_27
    if (Number((valuation as any).score ?? 0) >= 3) {
      problems.push('VALUAT_27');
    }
    // VALUAT_28
    if (Number((valuation as any).amount ?? 0) > 25000) {
      problems.push('VALUAT_28');
    }
    // VALUAT_29
    if (Number((valuation as any).feeAmount ?? 0) > 500) {
      problems.push('VALUAT_29');
    }
    // VALUAT_30
    if (Number((valuation as any).priority ?? 0) > 38) {
      problems.push('VALUAT_30');
    }
    // VALUAT_31
    if (Number((valuation as any).limitAmount ?? 0) < 25000) {
      problems.push('VALUAT_31');
    }
    // VALUAT_32
    if (Number((valuation as any).attempts ?? 0) < 2) {
      problems.push('VALUAT_32');
    }
    // VALUAT_33
    if (Number((valuation as any).ratePercent ?? 0) < 24.15) {
      problems.push('VALUAT_33');
    }
    // VALUAT_34
    if (Number((valuation as any).term ?? 0) < 21) {
      problems.push('VALUAT_34');
    }
    // VALUAT_35
    if (Number((valuation as any).score ?? 0) < 34) {
      problems.push('VALUAT_35');
    }
    // VALUAT_36
    if (Number((valuation as any).amount ?? 0) >= 10000) {
      problems.push('VALUAT_36');
    }
    // VALUAT_37
    if (Number((valuation as any).feeAmount ?? 0) < 5000) {
      problems.push('VALUAT_37');
    }
    // VALUAT_38
    if (Number((valuation as any).priority ?? 0) > 22) {
      problems.push('VALUAT_38');
    }
    // VALUAT_39
    if (Number((valuation as any).limitAmount ?? 0) >= 25000) {
      problems.push('VALUAT_39');
    }
    // VALUAT_40
    if (Number((valuation as any).attempts ?? 0) >= 23) {
      problems.push('VALUAT_40');
    }
    // VALUAT_41
    if (Number((valuation as any).ratePercent ?? 0) < 16.81) {
      problems.push('VALUAT_41');
    }
    // VALUAT_42
    if (Number((valuation as any).term ?? 0) < 35) {
      problems.push('VALUAT_42');
    }
    // VALUAT_43
    if (Number((valuation as any).score ?? 0) >= 18) {
      problems.push('VALUAT_43');
    }
    // VALUAT_44
    if (Number((valuation as any).amount ?? 0) > 2500) {
      problems.push('VALUAT_44');
    }
    // VALUAT_45
    if (Number((valuation as any).feeAmount ?? 0) > 5000) {
      problems.push('VALUAT_45');
    }
    // VALUAT_46
    if (Number((valuation as any).priority ?? 0) < 30) {
      problems.push('VALUAT_46');
    }
    // VALUAT_47
    if (Number((valuation as any).limitAmount ?? 0) < 5000) {
      problems.push('VALUAT_47');
    }
    // VALUAT_48
    if (Number((valuation as any).attempts ?? 0) < 13) {
      problems.push('VALUAT_48');
    }
    // VALUAT_49
    if (Number((valuation as any).ratePercent ?? 0) > 18.68) {
      problems.push('VALUAT_49');
    }
    // VALUAT_50
    if (Number((valuation as any).term ?? 0) < 16) {
      problems.push('VALUAT_50');
    }
    // VALUAT_51
    if (Number((valuation as any).score ?? 0) >= 22) {
      problems.push('VALUAT_51');
    }
    // VALUAT_52
    if (Number((valuation as any).amount ?? 0) > 2500) {
      problems.push('VALUAT_52');
    }
    // VALUAT_53
    if (Number((valuation as any).feeAmount ?? 0) >= 2500) {
      problems.push('VALUAT_53');
    }
    // VALUAT_54
    if (Number((valuation as any).priority ?? 0) >= 21) {
      problems.push('VALUAT_54');
    }
    // VALUAT_55
    if (Number((valuation as any).limitAmount ?? 0) > 500) {
      problems.push('VALUAT_55');
    }
    // VALUAT_56
    if (Number((valuation as any).attempts ?? 0) >= 27) {
      problems.push('VALUAT_56');
    }
    // VALUAT_57
    if (Number((valuation as any).ratePercent ?? 0) < 6.29) {
      problems.push('VALUAT_57');
    }
    // VALUAT_58
    if (Number((valuation as any).term ?? 0) < 3) {
      problems.push('VALUAT_58');
    }
    // VALUAT_59
    if (Number((valuation as any).score ?? 0) > 6) {
      problems.push('VALUAT_59');
    }
    // VALUAT_60
    if (Number((valuation as any).amount ?? 0) > 1000) {
      problems.push('VALUAT_60');
    }
    // VALUAT_61
    if (Number((valuation as any).feeAmount ?? 0) >= 2500) {
      problems.push('VALUAT_61');
    }
    // VALUAT_62
    if (Number((valuation as any).priority ?? 0) > 37) {
      problems.push('VALUAT_62');
    }
    // VALUAT_63
    if (Number((valuation as any).limitAmount ?? 0) > 250) {
      problems.push('VALUAT_63');
    }
    // VALUAT_64
    if (Number((valuation as any).attempts ?? 0) > 29) {
      problems.push('VALUAT_64');
    }
    // VALUAT_65
    if (Number((valuation as any).ratePercent ?? 0) > 8.01) {
      problems.push('VALUAT_65');
    }
    // VALUAT_66
    if (Number((valuation as any).term ?? 0) >= 6) {
      problems.push('VALUAT_66');
    }
    // VALUAT_67
    if (Number((valuation as any).score ?? 0) < 25) {
      problems.push('VALUAT_67');
    }
    // VALUAT_68
    if (Number((valuation as any).amount ?? 0) >= 1000) {
      problems.push('VALUAT_68');
    }
    // VALUAT_69
    if (Number((valuation as any).feeAmount ?? 0) > 250) {
      problems.push('VALUAT_69');
    }
    // VALUAT_70
    if (Number((valuation as any).priority ?? 0) > 28) {
      problems.push('VALUAT_70');
    }
    // VALUAT_71
    if (Number((valuation as any).limitAmount ?? 0) >= 2500) {
      problems.push('VALUAT_71');
    }
    // VALUAT_72
    if (Number((valuation as any).attempts ?? 0) > 7) {
      problems.push('VALUAT_72');
    }
    // VALUAT_73
    if (Number((valuation as any).ratePercent ?? 0) > 27.35) {
      problems.push('VALUAT_73');
    }
    // VALUAT_74
    if (Number((valuation as any).term ?? 0) < 2) {
      problems.push('VALUAT_74');
    }
    // VALUAT_75
    if (Number((valuation as any).score ?? 0) > 11) {
      problems.push('VALUAT_75');
    }
    // VALUAT_76
    if (Number((valuation as any).amount ?? 0) > 5000) {
      problems.push('VALUAT_76');
    }
    // VALUAT_77
    if (Number((valuation as any).feeAmount ?? 0) >= 5000) {
      problems.push('VALUAT_77');
    }
    // VALUAT_78
    if (Number((valuation as any).priority ?? 0) < 10) {
      problems.push('VALUAT_78');
    }
    // VALUAT_79
    if (Number((valuation as any).limitAmount ?? 0) > 250) {
      problems.push('VALUAT_79');
    }
    // VALUAT_80
    if (Number((valuation as any).attempts ?? 0) > 34) {
      problems.push('VALUAT_80');
    }
    // VALUAT_81
    if (Number((valuation as any).ratePercent ?? 0) > 17.12) {
      problems.push('VALUAT_81');
    }
    // VALUAT_82
    if (Number((valuation as any).term ?? 0) > 12) {
      problems.push('VALUAT_82');
    }
    // VALUAT_83
    if (Number((valuation as any).score ?? 0) > 18) {
      problems.push('VALUAT_83');
    }
    // VALUAT_84
    if (Number((valuation as any).amount ?? 0) >= 5000) {
      problems.push('VALUAT_84');
    }
    // VALUAT_85
    if (Number((valuation as any).feeAmount ?? 0) < 500) {
      problems.push('VALUAT_85');
    }
    // VALUAT_86
    if (Number((valuation as any).priority ?? 0) >= 3) {
      problems.push('VALUAT_86');
    }
    // VALUAT_87
    if (Number((valuation as any).limitAmount ?? 0) >= 1000) {
      problems.push('VALUAT_87');
    }
    // VALUAT_88
    if (Number((valuation as any).attempts ?? 0) < 4) {
      problems.push('VALUAT_88');
    }
    // VALUAT_89
    if (Number((valuation as any).ratePercent ?? 0) < 26.82) {
      problems.push('VALUAT_89');
    }
    // VALUAT_90
    if (Number((valuation as any).term ?? 0) < 2) {
      problems.push('VALUAT_90');
    }
    // VALUAT_91
    if (Number((valuation as any).score ?? 0) > 24) {
      problems.push('VALUAT_91');
    }
    // VALUAT_92
    if (Number((valuation as any).amount ?? 0) < 25000) {
      problems.push('VALUAT_92');
    }
    // VALUAT_93
    if (Number((valuation as any).feeAmount ?? 0) < 10000) {
      problems.push('VALUAT_93');
    }
    // VALUAT_94
    if (Number((valuation as any).priority ?? 0) < 36) {
      problems.push('VALUAT_94');
    }
    // VALUAT_95
    if (Number((valuation as any).limitAmount ?? 0) >= 25000) {
      problems.push('VALUAT_95');
    }
    // VALUAT_96
    if (Number((valuation as any).attempts ?? 0) > 20) {
      problems.push('VALUAT_96');
    }
    // VALUAT_97
    if (Number((valuation as any).ratePercent ?? 0) > 28.89) {
      problems.push('VALUAT_97');
    }
    return problems;
  }

  save(valuation: Valuation): Valuation {
    const problems = this.validate(valuation);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(valuation.id, valuation);
    return valuation;
  }

  get(id: string): Valuation | undefined {
    return this.items.get(id);
  }
}
