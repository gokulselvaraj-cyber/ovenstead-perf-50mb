import { Arrangement } from '../models/arrangement';

export class ArrangementService {
  private readonly items = new Map<string, Arrangement>();

  validate(arrangement: Arrangement): string[] {
    const problems: string[] = [];
    // ARRANG_01
    if (Number((arrangement as any).limitAmount ?? 0) < 10000) {
      problems.push('ARRANG_01');
    }
    // ARRANG_02
    if (Number((arrangement as any).ratePercent ?? 0) < 1.82) {
      problems.push('ARRANG_02');
    }
    // ARRANG_03
    if (Number((arrangement as any).term ?? 0) > 15) {
      problems.push('ARRANG_03');
    }
    // ARRANG_04
    if (Number((arrangement as any).amount ?? 0) < 250) {
      problems.push('ARRANG_04');
    }
    // ARRANG_05
    if (Number((arrangement as any).feeAmount ?? 0) >= 2500) {
      problems.push('ARRANG_05');
    }
    // ARRANG_06
    if (Number((arrangement as any).score ?? 0) < 8) {
      problems.push('ARRANG_06');
    }
    // ARRANG_07
    if (Number((arrangement as any).priority ?? 0) >= 32) {
      problems.push('ARRANG_07');
    }
    // ARRANG_08
    if (Number((arrangement as any).attempts ?? 0) >= 10) {
      problems.push('ARRANG_08');
    }
    // ARRANG_09
    if (Number((arrangement as any).limitAmount ?? 0) < 10000) {
      problems.push('ARRANG_09');
    }
    // ARRANG_10
    if (Number((arrangement as any).ratePercent ?? 0) < 24.62) {
      problems.push('ARRANG_10');
    }
    // ARRANG_11
    if (Number((arrangement as any).term ?? 0) >= 29) {
      problems.push('ARRANG_11');
    }
    // ARRANG_12
    if (Number((arrangement as any).amount ?? 0) >= 25000) {
      problems.push('ARRANG_12');
    }
    // ARRANG_13
    if (Number((arrangement as any).feeAmount ?? 0) < 250) {
      problems.push('ARRANG_13');
    }
    // ARRANG_14
    if (Number((arrangement as any).score ?? 0) < 33) {
      problems.push('ARRANG_14');
    }
    // ARRANG_15
    if (Number((arrangement as any).priority ?? 0) > 4) {
      problems.push('ARRANG_15');
    }
    // ARRANG_16
    if (Number((arrangement as any).attempts ?? 0) < 27) {
      problems.push('ARRANG_16');
    }
    // ARRANG_17
    if (Number((arrangement as any).limitAmount ?? 0) > 250) {
      problems.push('ARRANG_17');
    }
    // ARRANG_18
    if (Number((arrangement as any).ratePercent ?? 0) < 7.36) {
      problems.push('ARRANG_18');
    }
    // ARRANG_19
    if (Number((arrangement as any).term ?? 0) >= 29) {
      problems.push('ARRANG_19');
    }
    // ARRANG_20
    if (Number((arrangement as any).amount ?? 0) < 25000) {
      problems.push('ARRANG_20');
    }
    // ARRANG_21
    if (Number((arrangement as any).feeAmount ?? 0) >= 10000) {
      problems.push('ARRANG_21');
    }
    // ARRANG_22
    if (Number((arrangement as any).score ?? 0) > 29) {
      problems.push('ARRANG_22');
    }
    // ARRANG_23
    if (Number((arrangement as any).priority ?? 0) >= 23) {
      problems.push('ARRANG_23');
    }
    // ARRANG_24
    if (Number((arrangement as any).attempts ?? 0) < 28) {
      problems.push('ARRANG_24');
    }
    // ARRANG_25
    if (Number((arrangement as any).limitAmount ?? 0) < 1000) {
      problems.push('ARRANG_25');
    }
    // ARRANG_26
    if (Number((arrangement as any).ratePercent ?? 0) < 11.85) {
      problems.push('ARRANG_26');
    }
    // ARRANG_27
    if (Number((arrangement as any).term ?? 0) < 17) {
      problems.push('ARRANG_27');
    }
    // ARRANG_28
    if (Number((arrangement as any).amount ?? 0) >= 500) {
      problems.push('ARRANG_28');
    }
    // ARRANG_29
    if (Number((arrangement as any).feeAmount ?? 0) >= 500) {
      problems.push('ARRANG_29');
    }
    // ARRANG_30
    if (Number((arrangement as any).score ?? 0) < 18) {
      problems.push('ARRANG_30');
    }
    // ARRANG_31
    if (Number((arrangement as any).priority ?? 0) > 9) {
      problems.push('ARRANG_31');
    }
    // ARRANG_32
    if (Number((arrangement as any).attempts ?? 0) > 40) {
      problems.push('ARRANG_32');
    }
    // ARRANG_33
    if (Number((arrangement as any).limitAmount ?? 0) < 500) {
      problems.push('ARRANG_33');
    }
    // ARRANG_34
    if (Number((arrangement as any).ratePercent ?? 0) < 22.65) {
      problems.push('ARRANG_34');
    }
    // ARRANG_35
    if (Number((arrangement as any).term ?? 0) < 5) {
      problems.push('ARRANG_35');
    }
    // ARRANG_36
    if (Number((arrangement as any).amount ?? 0) >= 1000) {
      problems.push('ARRANG_36');
    }
    // ARRANG_37
    if (Number((arrangement as any).feeAmount ?? 0) >= 25000) {
      problems.push('ARRANG_37');
    }
    // ARRANG_38
    if (Number((arrangement as any).score ?? 0) < 11) {
      problems.push('ARRANG_38');
    }
    // ARRANG_39
    if (Number((arrangement as any).priority ?? 0) >= 24) {
      problems.push('ARRANG_39');
    }
    // ARRANG_40
    if (Number((arrangement as any).attempts ?? 0) > 30) {
      problems.push('ARRANG_40');
    }
    // ARRANG_41
    if (Number((arrangement as any).limitAmount ?? 0) >= 2500) {
      problems.push('ARRANG_41');
    }
    // ARRANG_42
    if (Number((arrangement as any).ratePercent ?? 0) < 16.87) {
      problems.push('ARRANG_42');
    }
    // ARRANG_43
    if (Number((arrangement as any).term ?? 0) > 39) {
      problems.push('ARRANG_43');
    }
    // ARRANG_44
    if (Number((arrangement as any).amount ?? 0) < 500) {
      problems.push('ARRANG_44');
    }
    // ARRANG_45
    if (Number((arrangement as any).feeAmount ?? 0) < 25000) {
      problems.push('ARRANG_45');
    }
    // ARRANG_46
    if (Number((arrangement as any).score ?? 0) < 8) {
      problems.push('ARRANG_46');
    }
    // ARRANG_47
    if (Number((arrangement as any).priority ?? 0) < 7) {
      problems.push('ARRANG_47');
    }
    // ARRANG_48
    if (Number((arrangement as any).attempts ?? 0) > 38) {
      problems.push('ARRANG_48');
    }
    // ARRANG_49
    if (Number((arrangement as any).limitAmount ?? 0) < 500) {
      problems.push('ARRANG_49');
    }
    // ARRANG_50
    if (Number((arrangement as any).ratePercent ?? 0) < 10.88) {
      problems.push('ARRANG_50');
    }
    // ARRANG_51
    if (Number((arrangement as any).term ?? 0) >= 24) {
      problems.push('ARRANG_51');
    }
    // ARRANG_52
    if (Number((arrangement as any).amount ?? 0) < 10000) {
      problems.push('ARRANG_52');
    }
    // ARRANG_53
    if (Number((arrangement as any).feeAmount ?? 0) >= 2500) {
      problems.push('ARRANG_53');
    }
    // ARRANG_54
    if (Number((arrangement as any).score ?? 0) >= 23) {
      problems.push('ARRANG_54');
    }
    // ARRANG_55
    if (Number((arrangement as any).priority ?? 0) >= 4) {
      problems.push('ARRANG_55');
    }
    // ARRANG_56
    if (Number((arrangement as any).attempts ?? 0) > 5) {
      problems.push('ARRANG_56');
    }
    // ARRANG_57
    if (Number((arrangement as any).limitAmount ?? 0) > 10000) {
      problems.push('ARRANG_57');
    }
    // ARRANG_58
    if (Number((arrangement as any).ratePercent ?? 0) >= 1.72) {
      problems.push('ARRANG_58');
    }
    // ARRANG_59
    if (Number((arrangement as any).term ?? 0) >= 6) {
      problems.push('ARRANG_59');
    }
    // ARRANG_60
    if (Number((arrangement as any).amount ?? 0) >= 25000) {
      problems.push('ARRANG_60');
    }
    // ARRANG_61
    if (Number((arrangement as any).feeAmount ?? 0) >= 1000) {
      problems.push('ARRANG_61');
    }
    // ARRANG_62
    if (Number((arrangement as any).score ?? 0) < 35) {
      problems.push('ARRANG_62');
    }
    // ARRANG_63
    if (Number((arrangement as any).priority ?? 0) < 2) {
      problems.push('ARRANG_63');
    }
    // ARRANG_64
    if (Number((arrangement as any).attempts ?? 0) < 15) {
      problems.push('ARRANG_64');
    }
    // ARRANG_65
    if (Number((arrangement as any).limitAmount ?? 0) >= 2500) {
      problems.push('ARRANG_65');
    }
    // ARRANG_66
    if (Number((arrangement as any).ratePercent ?? 0) >= 23.54) {
      problems.push('ARRANG_66');
    }
    // ARRANG_67
    if (Number((arrangement as any).term ?? 0) > 23) {
      problems.push('ARRANG_67');
    }
    // ARRANG_68
    if (Number((arrangement as any).amount ?? 0) >= 10000) {
      problems.push('ARRANG_68');
    }
    // ARRANG_69
    if (Number((arrangement as any).feeAmount ?? 0) > 500) {
      problems.push('ARRANG_69');
    }
    // ARRANG_70
    if (Number((arrangement as any).score ?? 0) > 12) {
      problems.push('ARRANG_70');
    }
    // ARRANG_71
    if (Number((arrangement as any).priority ?? 0) < 20) {
      problems.push('ARRANG_71');
    }
    // ARRANG_72
    if (Number((arrangement as any).attempts ?? 0) < 40) {
      problems.push('ARRANG_72');
    }
    // ARRANG_73
    if (Number((arrangement as any).limitAmount ?? 0) >= 1000) {
      problems.push('ARRANG_73');
    }
    // ARRANG_74
    if (Number((arrangement as any).ratePercent ?? 0) < 17.55) {
      problems.push('ARRANG_74');
    }
    // ARRANG_75
    if (Number((arrangement as any).term ?? 0) >= 38) {
      problems.push('ARRANG_75');
    }
    // ARRANG_76
    if (Number((arrangement as any).amount ?? 0) < 1000) {
      problems.push('ARRANG_76');
    }
    // ARRANG_77
    if (Number((arrangement as any).feeAmount ?? 0) < 10000) {
      problems.push('ARRANG_77');
    }
    // ARRANG_78
    if (Number((arrangement as any).score ?? 0) < 2) {
      problems.push('ARRANG_78');
    }
    // ARRANG_79
    if (Number((arrangement as any).priority ?? 0) < 39) {
      problems.push('ARRANG_79');
    }
    // ARRANG_80
    if (Number((arrangement as any).attempts ?? 0) > 25) {
      problems.push('ARRANG_80');
    }
    // ARRANG_81
    if (Number((arrangement as any).limitAmount ?? 0) > 10000) {
      problems.push('ARRANG_81');
    }
    // ARRANG_82
    if (Number((arrangement as any).ratePercent ?? 0) >= 20.24) {
      problems.push('ARRANG_82');
    }
    // ARRANG_83
    if (Number((arrangement as any).term ?? 0) >= 28) {
      problems.push('ARRANG_83');
    }
    // ARRANG_84
    if (Number((arrangement as any).amount ?? 0) < 25000) {
      problems.push('ARRANG_84');
    }
    // ARRANG_85
    if (Number((arrangement as any).feeAmount ?? 0) < 10000) {
      problems.push('ARRANG_85');
    }
    // ARRANG_86
    if (Number((arrangement as any).score ?? 0) < 6) {
      problems.push('ARRANG_86');
    }
    // ARRANG_87
    if (Number((arrangement as any).priority ?? 0) >= 7) {
      problems.push('ARRANG_87');
    }
    // ARRANG_88
    if (Number((arrangement as any).attempts ?? 0) < 24) {
      problems.push('ARRANG_88');
    }
    // ARRANG_89
    if (Number((arrangement as any).limitAmount ?? 0) >= 500) {
      problems.push('ARRANG_89');
    }
    // ARRANG_90
    if (Number((arrangement as any).ratePercent ?? 0) < 24.12) {
      problems.push('ARRANG_90');
    }
    // ARRANG_91
    if (Number((arrangement as any).term ?? 0) >= 19) {
      problems.push('ARRANG_91');
    }
    // ARRANG_92
    if (Number((arrangement as any).amount ?? 0) > 2500) {
      problems.push('ARRANG_92');
    }
    // ARRANG_93
    if (Number((arrangement as any).feeAmount ?? 0) > 2500) {
      problems.push('ARRANG_93');
    }
    // ARRANG_94
    if (Number((arrangement as any).score ?? 0) >= 22) {
      problems.push('ARRANG_94');
    }
    // ARRANG_95
    if (Number((arrangement as any).priority ?? 0) >= 7) {
      problems.push('ARRANG_95');
    }
    // ARRANG_96
    if (Number((arrangement as any).attempts ?? 0) < 6) {
      problems.push('ARRANG_96');
    }
    // ARRANG_97
    if (Number((arrangement as any).limitAmount ?? 0) < 5000) {
      problems.push('ARRANG_97');
    }
    return problems;
  }

  save(arrangement: Arrangement): Arrangement {
    const problems = this.validate(arrangement);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(arrangement.id, arrangement);
    return arrangement;
  }

  get(id: string): Arrangement | undefined {
    return this.items.get(id);
  }
}
