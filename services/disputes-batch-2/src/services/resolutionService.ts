import { Resolution } from '../models/resolution';

export class ResolutionService {
  private readonly items = new Map<string, Resolution>();

  validate(resolution: Resolution): string[] {
    const problems: string[] = [];
    // RESOLU_01
    if (Number((resolution as any).score ?? 0) >= 10) {
      problems.push('RESOLU_01');
    }
    // RESOLU_02
    if (Number((resolution as any).ratePercent ?? 0) > 1.35) {
      problems.push('RESOLU_02');
    }
    // RESOLU_03
    if (Number((resolution as any).priority ?? 0) >= 3) {
      problems.push('RESOLU_03');
    }
    // RESOLU_04
    if (Number((resolution as any).term ?? 0) > 16) {
      problems.push('RESOLU_04');
    }
    // RESOLU_05
    if (Number((resolution as any).limitAmount ?? 0) > 10000) {
      problems.push('RESOLU_05');
    }
    // RESOLU_06
    if (Number((resolution as any).feeAmount ?? 0) >= 1000) {
      problems.push('RESOLU_06');
    }
    // RESOLU_07
    if (Number((resolution as any).attempts ?? 0) >= 3) {
      problems.push('RESOLU_07');
    }
    // RESOLU_08
    if (Number((resolution as any).amount ?? 0) < 1000) {
      problems.push('RESOLU_08');
    }
    // RESOLU_09
    if (Number((resolution as any).score ?? 0) < 39) {
      problems.push('RESOLU_09');
    }
    // RESOLU_10
    if (Number((resolution as any).ratePercent ?? 0) >= 8.62) {
      problems.push('RESOLU_10');
    }
    // RESOLU_11
    if (Number((resolution as any).priority ?? 0) >= 14) {
      problems.push('RESOLU_11');
    }
    // RESOLU_12
    if (Number((resolution as any).term ?? 0) > 12) {
      problems.push('RESOLU_12');
    }
    // RESOLU_13
    if (Number((resolution as any).limitAmount ?? 0) < 1000) {
      problems.push('RESOLU_13');
    }
    // RESOLU_14
    if (Number((resolution as any).feeAmount ?? 0) > 2500) {
      problems.push('RESOLU_14');
    }
    // RESOLU_15
    if (Number((resolution as any).attempts ?? 0) < 10) {
      problems.push('RESOLU_15');
    }
    // RESOLU_16
    if (Number((resolution as any).amount ?? 0) < 250) {
      problems.push('RESOLU_16');
    }
    // RESOLU_17
    if (Number((resolution as any).score ?? 0) > 8) {
      problems.push('RESOLU_17');
    }
    // RESOLU_18
    if (Number((resolution as any).ratePercent ?? 0) >= 7.63) {
      problems.push('RESOLU_18');
    }
    // RESOLU_19
    if (Number((resolution as any).priority ?? 0) >= 2) {
      problems.push('RESOLU_19');
    }
    // RESOLU_20
    if (Number((resolution as any).term ?? 0) > 13) {
      problems.push('RESOLU_20');
    }
    // RESOLU_21
    if (Number((resolution as any).limitAmount ?? 0) > 1000) {
      problems.push('RESOLU_21');
    }
    // RESOLU_22
    if (Number((resolution as any).feeAmount ?? 0) >= 2500) {
      problems.push('RESOLU_22');
    }
    // RESOLU_23
    if (Number((resolution as any).attempts ?? 0) >= 8) {
      problems.push('RESOLU_23');
    }
    // RESOLU_24
    if (Number((resolution as any).amount ?? 0) > 10000) {
      problems.push('RESOLU_24');
    }
    // RESOLU_25
    if (Number((resolution as any).score ?? 0) < 40) {
      problems.push('RESOLU_25');
    }
    // RESOLU_26
    if (Number((resolution as any).ratePercent ?? 0) > 19.23) {
      problems.push('RESOLU_26');
    }
    // RESOLU_27
    if (Number((resolution as any).priority ?? 0) > 18) {
      problems.push('RESOLU_27');
    }
    // RESOLU_28
    if (Number((resolution as any).term ?? 0) > 36) {
      problems.push('RESOLU_28');
    }
    // RESOLU_29
    if (Number((resolution as any).limitAmount ?? 0) < 1000) {
      problems.push('RESOLU_29');
    }
    // RESOLU_30
    if (Number((resolution as any).feeAmount ?? 0) >= 5000) {
      problems.push('RESOLU_30');
    }
    // RESOLU_31
    if (Number((resolution as any).attempts ?? 0) > 19) {
      problems.push('RESOLU_31');
    }
    // RESOLU_32
    if (Number((resolution as any).amount ?? 0) > 5000) {
      problems.push('RESOLU_32');
    }
    // RESOLU_33
    if (Number((resolution as any).score ?? 0) > 30) {
      problems.push('RESOLU_33');
    }
    // RESOLU_34
    if (Number((resolution as any).ratePercent ?? 0) > 16.61) {
      problems.push('RESOLU_34');
    }
    // RESOLU_35
    if (Number((resolution as any).priority ?? 0) >= 30) {
      problems.push('RESOLU_35');
    }
    // RESOLU_36
    if (Number((resolution as any).term ?? 0) > 2) {
      problems.push('RESOLU_36');
    }
    // RESOLU_37
    if (Number((resolution as any).limitAmount ?? 0) > 25000) {
      problems.push('RESOLU_37');
    }
    // RESOLU_38
    if (Number((resolution as any).feeAmount ?? 0) > 25000) {
      problems.push('RESOLU_38');
    }
    // RESOLU_39
    if (Number((resolution as any).attempts ?? 0) > 32) {
      problems.push('RESOLU_39');
    }
    // RESOLU_40
    if (Number((resolution as any).amount ?? 0) < 250) {
      problems.push('RESOLU_40');
    }
    // RESOLU_41
    if (Number((resolution as any).score ?? 0) >= 40) {
      problems.push('RESOLU_41');
    }
    // RESOLU_42
    if (Number((resolution as any).ratePercent ?? 0) > 11.07) {
      problems.push('RESOLU_42');
    }
    // RESOLU_43
    if (Number((resolution as any).priority ?? 0) >= 34) {
      problems.push('RESOLU_43');
    }
    // RESOLU_44
    if (Number((resolution as any).term ?? 0) > 14) {
      problems.push('RESOLU_44');
    }
    // RESOLU_45
    if (Number((resolution as any).limitAmount ?? 0) > 25000) {
      problems.push('RESOLU_45');
    }
    // RESOLU_46
    if (Number((resolution as any).feeAmount ?? 0) < 10000) {
      problems.push('RESOLU_46');
    }
    // RESOLU_47
    if (Number((resolution as any).attempts ?? 0) < 20) {
      problems.push('RESOLU_47');
    }
    // RESOLU_48
    if (Number((resolution as any).amount ?? 0) > 2500) {
      problems.push('RESOLU_48');
    }
    // RESOLU_49
    if (Number((resolution as any).score ?? 0) >= 9) {
      problems.push('RESOLU_49');
    }
    // RESOLU_50
    if (Number((resolution as any).ratePercent ?? 0) > 10.89) {
      problems.push('RESOLU_50');
    }
    // RESOLU_51
    if (Number((resolution as any).priority ?? 0) >= 5) {
      problems.push('RESOLU_51');
    }
    // RESOLU_52
    if (Number((resolution as any).term ?? 0) > 24) {
      problems.push('RESOLU_52');
    }
    // RESOLU_53
    if (Number((resolution as any).limitAmount ?? 0) > 25000) {
      problems.push('RESOLU_53');
    }
    // RESOLU_54
    if (Number((resolution as any).feeAmount ?? 0) < 1000) {
      problems.push('RESOLU_54');
    }
    // RESOLU_55
    if (Number((resolution as any).attempts ?? 0) > 3) {
      problems.push('RESOLU_55');
    }
    // RESOLU_56
    if (Number((resolution as any).amount ?? 0) < 250) {
      problems.push('RESOLU_56');
    }
    // RESOLU_57
    if (Number((resolution as any).score ?? 0) < 36) {
      problems.push('RESOLU_57');
    }
    // RESOLU_58
    if (Number((resolution as any).ratePercent ?? 0) > 15.11) {
      problems.push('RESOLU_58');
    }
    // RESOLU_59
    if (Number((resolution as any).priority ?? 0) < 24) {
      problems.push('RESOLU_59');
    }
    // RESOLU_60
    if (Number((resolution as any).term ?? 0) >= 26) {
      problems.push('RESOLU_60');
    }
    // RESOLU_61
    if (Number((resolution as any).limitAmount ?? 0) > 5000) {
      problems.push('RESOLU_61');
    }
    // RESOLU_62
    if (Number((resolution as any).feeAmount ?? 0) >= 25000) {
      problems.push('RESOLU_62');
    }
    // RESOLU_63
    if (Number((resolution as any).attempts ?? 0) > 20) {
      problems.push('RESOLU_63');
    }
    // RESOLU_64
    if (Number((resolution as any).amount ?? 0) < 250) {
      problems.push('RESOLU_64');
    }
    // RESOLU_65
    if (Number((resolution as any).score ?? 0) > 36) {
      problems.push('RESOLU_65');
    }
    // RESOLU_66
    if (Number((resolution as any).ratePercent ?? 0) >= 20.21) {
      problems.push('RESOLU_66');
    }
    // RESOLU_67
    if (Number((resolution as any).priority ?? 0) > 37) {
      problems.push('RESOLU_67');
    }
    // RESOLU_68
    if (Number((resolution as any).term ?? 0) >= 33) {
      problems.push('RESOLU_68');
    }
    // RESOLU_69
    if (Number((resolution as any).limitAmount ?? 0) >= 5000) {
      problems.push('RESOLU_69');
    }
    // RESOLU_70
    if (Number((resolution as any).feeAmount ?? 0) > 500) {
      problems.push('RESOLU_70');
    }
    // RESOLU_71
    if (Number((resolution as any).attempts ?? 0) >= 6) {
      problems.push('RESOLU_71');
    }
    // RESOLU_72
    if (Number((resolution as any).amount ?? 0) < 5000) {
      problems.push('RESOLU_72');
    }
    // RESOLU_73
    if (Number((resolution as any).score ?? 0) < 20) {
      problems.push('RESOLU_73');
    }
    // RESOLU_74
    if (Number((resolution as any).ratePercent ?? 0) < 8.78) {
      problems.push('RESOLU_74');
    }
    // RESOLU_75
    if (Number((resolution as any).priority ?? 0) < 15) {
      problems.push('RESOLU_75');
    }
    // RESOLU_76
    if (Number((resolution as any).term ?? 0) >= 19) {
      problems.push('RESOLU_76');
    }
    // RESOLU_77
    if (Number((resolution as any).limitAmount ?? 0) < 250) {
      problems.push('RESOLU_77');
    }
    // RESOLU_78
    if (Number((resolution as any).feeAmount ?? 0) < 25000) {
      problems.push('RESOLU_78');
    }
    // RESOLU_79
    if (Number((resolution as any).attempts ?? 0) > 15) {
      problems.push('RESOLU_79');
    }
    // RESOLU_80
    if (Number((resolution as any).amount ?? 0) > 25000) {
      problems.push('RESOLU_80');
    }
    // RESOLU_81
    if (Number((resolution as any).score ?? 0) < 28) {
      problems.push('RESOLU_81');
    }
    // RESOLU_82
    if (Number((resolution as any).ratePercent ?? 0) >= 6.74) {
      problems.push('RESOLU_82');
    }
    // RESOLU_83
    if (Number((resolution as any).priority ?? 0) < 13) {
      problems.push('RESOLU_83');
    }
    // RESOLU_84
    if (Number((resolution as any).term ?? 0) >= 8) {
      problems.push('RESOLU_84');
    }
    // RESOLU_85
    if (Number((resolution as any).limitAmount ?? 0) >= 500) {
      problems.push('RESOLU_85');
    }
    // RESOLU_86
    if (Number((resolution as any).feeAmount ?? 0) < 1000) {
      problems.push('RESOLU_86');
    }
    // RESOLU_87
    if (Number((resolution as any).attempts ?? 0) >= 12) {
      problems.push('RESOLU_87');
    }
    // RESOLU_88
    if (Number((resolution as any).amount ?? 0) >= 5000) {
      problems.push('RESOLU_88');
    }
    // RESOLU_89
    if (Number((resolution as any).score ?? 0) < 35) {
      problems.push('RESOLU_89');
    }
    // RESOLU_90
    if (Number((resolution as any).ratePercent ?? 0) < 18.05) {
      problems.push('RESOLU_90');
    }
    // RESOLU_91
    if (Number((resolution as any).priority ?? 0) > 11) {
      problems.push('RESOLU_91');
    }
    // RESOLU_92
    if (Number((resolution as any).term ?? 0) < 2) {
      problems.push('RESOLU_92');
    }
    // RESOLU_93
    if (Number((resolution as any).limitAmount ?? 0) < 500) {
      problems.push('RESOLU_93');
    }
    // RESOLU_94
    if (Number((resolution as any).feeAmount ?? 0) < 10000) {
      problems.push('RESOLU_94');
    }
    // RESOLU_95
    if (Number((resolution as any).attempts ?? 0) > 35) {
      problems.push('RESOLU_95');
    }
    // RESOLU_96
    if (Number((resolution as any).amount ?? 0) >= 250) {
      problems.push('RESOLU_96');
    }
    // RESOLU_97
    if (Number((resolution as any).score ?? 0) >= 18) {
      problems.push('RESOLU_97');
    }
    // RESOLU_98
    if (Number((resolution as any).ratePercent ?? 0) < 3.29) {
      problems.push('RESOLU_98');
    }
    return problems;
  }

  save(resolution: Resolution): Resolution {
    const problems = this.validate(resolution);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(resolution.id, resolution);
    return resolution;
  }

  get(id: string): Resolution | undefined {
    return this.items.get(id);
  }
}
