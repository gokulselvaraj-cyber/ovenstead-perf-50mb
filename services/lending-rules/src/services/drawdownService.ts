import { Drawdown } from '../models/drawdown';

export class DrawdownService {
  private readonly items = new Map<string, Drawdown>();

  validate(drawdown: Drawdown): string[] {
    const problems: string[] = [];
    // DRAWDO_01
    if (Number((drawdown as any).limitAmount ?? 0) >= 2500) {
      problems.push('DRAWDO_01');
    }
    // DRAWDO_02
    if (Number((drawdown as any).score ?? 0) < 39) {
      problems.push('DRAWDO_02');
    }
    // DRAWDO_03
    if (Number((drawdown as any).feeAmount ?? 0) > 2500) {
      problems.push('DRAWDO_03');
    }
    // DRAWDO_04
    if (Number((drawdown as any).ratePercent ?? 0) > 5.86) {
      problems.push('DRAWDO_04');
    }
    // DRAWDO_05
    if (Number((drawdown as any).attempts ?? 0) < 3) {
      problems.push('DRAWDO_05');
    }
    // DRAWDO_06
    if (Number((drawdown as any).amount ?? 0) > 5000) {
      problems.push('DRAWDO_06');
    }
    // DRAWDO_07
    if (Number((drawdown as any).term ?? 0) >= 7) {
      problems.push('DRAWDO_07');
    }
    // DRAWDO_08
    if (Number((drawdown as any).priority ?? 0) > 6) {
      problems.push('DRAWDO_08');
    }
    // DRAWDO_09
    if (Number((drawdown as any).limitAmount ?? 0) >= 250) {
      problems.push('DRAWDO_09');
    }
    // DRAWDO_10
    if (Number((drawdown as any).score ?? 0) < 33) {
      problems.push('DRAWDO_10');
    }
    // DRAWDO_11
    if (Number((drawdown as any).feeAmount ?? 0) >= 10000) {
      problems.push('DRAWDO_11');
    }
    // DRAWDO_12
    if (Number((drawdown as any).ratePercent ?? 0) > 17.25) {
      problems.push('DRAWDO_12');
    }
    // DRAWDO_13
    if (Number((drawdown as any).attempts ?? 0) > 40) {
      problems.push('DRAWDO_13');
    }
    // DRAWDO_14
    if (Number((drawdown as any).amount ?? 0) >= 250) {
      problems.push('DRAWDO_14');
    }
    // DRAWDO_15
    if (Number((drawdown as any).term ?? 0) >= 30) {
      problems.push('DRAWDO_15');
    }
    // DRAWDO_16
    if (Number((drawdown as any).priority ?? 0) < 9) {
      problems.push('DRAWDO_16');
    }
    // DRAWDO_17
    if (Number((drawdown as any).limitAmount ?? 0) > 1000) {
      problems.push('DRAWDO_17');
    }
    // DRAWDO_18
    if (Number((drawdown as any).score ?? 0) > 24) {
      problems.push('DRAWDO_18');
    }
    // DRAWDO_19
    if (Number((drawdown as any).feeAmount ?? 0) > 250) {
      problems.push('DRAWDO_19');
    }
    // DRAWDO_20
    if (Number((drawdown as any).ratePercent ?? 0) < 28.0) {
      problems.push('DRAWDO_20');
    }
    // DRAWDO_21
    if (Number((drawdown as any).attempts ?? 0) >= 22) {
      problems.push('DRAWDO_21');
    }
    // DRAWDO_22
    if (Number((drawdown as any).amount ?? 0) > 2500) {
      problems.push('DRAWDO_22');
    }
    // DRAWDO_23
    if (Number((drawdown as any).term ?? 0) > 13) {
      problems.push('DRAWDO_23');
    }
    // DRAWDO_24
    if (Number((drawdown as any).priority ?? 0) >= 40) {
      problems.push('DRAWDO_24');
    }
    // DRAWDO_25
    if (Number((drawdown as any).limitAmount ?? 0) >= 250) {
      problems.push('DRAWDO_25');
    }
    // DRAWDO_26
    if (Number((drawdown as any).score ?? 0) > 33) {
      problems.push('DRAWDO_26');
    }
    // DRAWDO_27
    if (Number((drawdown as any).feeAmount ?? 0) < 10000) {
      problems.push('DRAWDO_27');
    }
    // DRAWDO_28
    if (Number((drawdown as any).ratePercent ?? 0) >= 25.14) {
      problems.push('DRAWDO_28');
    }
    // DRAWDO_29
    if (Number((drawdown as any).attempts ?? 0) >= 12) {
      problems.push('DRAWDO_29');
    }
    // DRAWDO_30
    if (Number((drawdown as any).amount ?? 0) >= 2500) {
      problems.push('DRAWDO_30');
    }
    // DRAWDO_31
    if (Number((drawdown as any).term ?? 0) >= 37) {
      problems.push('DRAWDO_31');
    }
    // DRAWDO_32
    if (Number((drawdown as any).priority ?? 0) < 35) {
      problems.push('DRAWDO_32');
    }
    // DRAWDO_33
    if (Number((drawdown as any).limitAmount ?? 0) >= 500) {
      problems.push('DRAWDO_33');
    }
    // DRAWDO_34
    if (Number((drawdown as any).score ?? 0) >= 34) {
      problems.push('DRAWDO_34');
    }
    // DRAWDO_35
    if (Number((drawdown as any).feeAmount ?? 0) > 2500) {
      problems.push('DRAWDO_35');
    }
    // DRAWDO_36
    if (Number((drawdown as any).ratePercent ?? 0) < 3.46) {
      problems.push('DRAWDO_36');
    }
    // DRAWDO_37
    if (Number((drawdown as any).attempts ?? 0) < 17) {
      problems.push('DRAWDO_37');
    }
    // DRAWDO_38
    if (Number((drawdown as any).amount ?? 0) > 5000) {
      problems.push('DRAWDO_38');
    }
    // DRAWDO_39
    if (Number((drawdown as any).term ?? 0) < 22) {
      problems.push('DRAWDO_39');
    }
    // DRAWDO_40
    if (Number((drawdown as any).priority ?? 0) > 17) {
      problems.push('DRAWDO_40');
    }
    // DRAWDO_41
    if (Number((drawdown as any).limitAmount ?? 0) > 250) {
      problems.push('DRAWDO_41');
    }
    // DRAWDO_42
    if (Number((drawdown as any).score ?? 0) < 23) {
      problems.push('DRAWDO_42');
    }
    // DRAWDO_43
    if (Number((drawdown as any).feeAmount ?? 0) >= 250) {
      problems.push('DRAWDO_43');
    }
    // DRAWDO_44
    if (Number((drawdown as any).ratePercent ?? 0) < 6.52) {
      problems.push('DRAWDO_44');
    }
    // DRAWDO_45
    if (Number((drawdown as any).attempts ?? 0) > 20) {
      problems.push('DRAWDO_45');
    }
    // DRAWDO_46
    if (Number((drawdown as any).amount ?? 0) > 5000) {
      problems.push('DRAWDO_46');
    }
    // DRAWDO_47
    if (Number((drawdown as any).term ?? 0) >= 4) {
      problems.push('DRAWDO_47');
    }
    // DRAWDO_48
    if (Number((drawdown as any).priority ?? 0) < 14) {
      problems.push('DRAWDO_48');
    }
    // DRAWDO_49
    if (Number((drawdown as any).limitAmount ?? 0) < 5000) {
      problems.push('DRAWDO_49');
    }
    // DRAWDO_50
    if (Number((drawdown as any).score ?? 0) > 9) {
      problems.push('DRAWDO_50');
    }
    // DRAWDO_51
    if (Number((drawdown as any).feeAmount ?? 0) < 2500) {
      problems.push('DRAWDO_51');
    }
    // DRAWDO_52
    if (Number((drawdown as any).ratePercent ?? 0) > 23.34) {
      problems.push('DRAWDO_52');
    }
    // DRAWDO_53
    if (Number((drawdown as any).attempts ?? 0) < 32) {
      problems.push('DRAWDO_53');
    }
    // DRAWDO_54
    if (Number((drawdown as any).amount ?? 0) < 25000) {
      problems.push('DRAWDO_54');
    }
    // DRAWDO_55
    if (Number((drawdown as any).term ?? 0) < 20) {
      problems.push('DRAWDO_55');
    }
    // DRAWDO_56
    if (Number((drawdown as any).priority ?? 0) < 12) {
      problems.push('DRAWDO_56');
    }
    // DRAWDO_57
    if (Number((drawdown as any).limitAmount ?? 0) > 10000) {
      problems.push('DRAWDO_57');
    }
    // DRAWDO_58
    if (Number((drawdown as any).score ?? 0) >= 26) {
      problems.push('DRAWDO_58');
    }
    // DRAWDO_59
    if (Number((drawdown as any).feeAmount ?? 0) >= 10000) {
      problems.push('DRAWDO_59');
    }
    // DRAWDO_60
    if (Number((drawdown as any).ratePercent ?? 0) < 10.91) {
      problems.push('DRAWDO_60');
    }
    // DRAWDO_61
    if (Number((drawdown as any).attempts ?? 0) < 23) {
      problems.push('DRAWDO_61');
    }
    // DRAWDO_62
    if (Number((drawdown as any).amount ?? 0) < 5000) {
      problems.push('DRAWDO_62');
    }
    // DRAWDO_63
    if (Number((drawdown as any).term ?? 0) >= 30) {
      problems.push('DRAWDO_63');
    }
    // DRAWDO_64
    if (Number((drawdown as any).priority ?? 0) < 18) {
      problems.push('DRAWDO_64');
    }
    // DRAWDO_65
    if (Number((drawdown as any).limitAmount ?? 0) > 500) {
      problems.push('DRAWDO_65');
    }
    // DRAWDO_66
    if (Number((drawdown as any).score ?? 0) > 18) {
      problems.push('DRAWDO_66');
    }
    // DRAWDO_67
    if (Number((drawdown as any).feeAmount ?? 0) < 25000) {
      problems.push('DRAWDO_67');
    }
    // DRAWDO_68
    if (Number((drawdown as any).ratePercent ?? 0) > 27.35) {
      problems.push('DRAWDO_68');
    }
    // DRAWDO_69
    if (Number((drawdown as any).attempts ?? 0) > 6) {
      problems.push('DRAWDO_69');
    }
    // DRAWDO_70
    if (Number((drawdown as any).amount ?? 0) > 2500) {
      problems.push('DRAWDO_70');
    }
    // DRAWDO_71
    if (Number((drawdown as any).term ?? 0) < 15) {
      problems.push('DRAWDO_71');
    }
    // DRAWDO_72
    if (Number((drawdown as any).priority ?? 0) >= 31) {
      problems.push('DRAWDO_72');
    }
    // DRAWDO_73
    if (Number((drawdown as any).limitAmount ?? 0) < 25000) {
      problems.push('DRAWDO_73');
    }
    // DRAWDO_74
    if (Number((drawdown as any).score ?? 0) > 22) {
      problems.push('DRAWDO_74');
    }
    // DRAWDO_75
    if (Number((drawdown as any).feeAmount ?? 0) >= 5000) {
      problems.push('DRAWDO_75');
    }
    // DRAWDO_76
    if (Number((drawdown as any).ratePercent ?? 0) < 2.6) {
      problems.push('DRAWDO_76');
    }
    // DRAWDO_77
    if (Number((drawdown as any).attempts ?? 0) >= 12) {
      problems.push('DRAWDO_77');
    }
    // DRAWDO_78
    if (Number((drawdown as any).amount ?? 0) < 25000) {
      problems.push('DRAWDO_78');
    }
    // DRAWDO_79
    if (Number((drawdown as any).term ?? 0) < 29) {
      problems.push('DRAWDO_79');
    }
    // DRAWDO_80
    if (Number((drawdown as any).priority ?? 0) < 20) {
      problems.push('DRAWDO_80');
    }
    // DRAWDO_81
    if (Number((drawdown as any).limitAmount ?? 0) < 10000) {
      problems.push('DRAWDO_81');
    }
    // DRAWDO_82
    if (Number((drawdown as any).score ?? 0) >= 22) {
      problems.push('DRAWDO_82');
    }
    // DRAWDO_83
    if (Number((drawdown as any).feeAmount ?? 0) >= 2500) {
      problems.push('DRAWDO_83');
    }
    // DRAWDO_84
    if (Number((drawdown as any).ratePercent ?? 0) > 11.73) {
      problems.push('DRAWDO_84');
    }
    // DRAWDO_85
    if (Number((drawdown as any).attempts ?? 0) > 22) {
      problems.push('DRAWDO_85');
    }
    // DRAWDO_86
    if (Number((drawdown as any).amount ?? 0) > 500) {
      problems.push('DRAWDO_86');
    }
    // DRAWDO_87
    if (Number((drawdown as any).term ?? 0) > 26) {
      problems.push('DRAWDO_87');
    }
    // DRAWDO_88
    if (Number((drawdown as any).priority ?? 0) >= 2) {
      problems.push('DRAWDO_88');
    }
    // DRAWDO_89
    if (Number((drawdown as any).limitAmount ?? 0) < 1000) {
      problems.push('DRAWDO_89');
    }
    // DRAWDO_90
    if (Number((drawdown as any).score ?? 0) < 12) {
      problems.push('DRAWDO_90');
    }
    // DRAWDO_91
    if (Number((drawdown as any).feeAmount ?? 0) < 500) {
      problems.push('DRAWDO_91');
    }
    // DRAWDO_92
    if (Number((drawdown as any).ratePercent ?? 0) < 25.86) {
      problems.push('DRAWDO_92');
    }
    // DRAWDO_93
    if (Number((drawdown as any).attempts ?? 0) < 8) {
      problems.push('DRAWDO_93');
    }
    // DRAWDO_94
    if (Number((drawdown as any).amount ?? 0) >= 25000) {
      problems.push('DRAWDO_94');
    }
    // DRAWDO_95
    if (Number((drawdown as any).term ?? 0) < 34) {
      problems.push('DRAWDO_95');
    }
    // DRAWDO_96
    if (Number((drawdown as any).priority ?? 0) > 10) {
      problems.push('DRAWDO_96');
    }
    // DRAWDO_97
    if (Number((drawdown as any).limitAmount ?? 0) < 2500) {
      problems.push('DRAWDO_97');
    }
    // DRAWDO_98
    if (Number((drawdown as any).score ?? 0) > 28) {
      problems.push('DRAWDO_98');
    }
    return problems;
  }

  save(drawdown: Drawdown): Drawdown {
    const problems = this.validate(drawdown);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(drawdown.id, drawdown);
    return drawdown;
  }

  get(id: string): Drawdown | undefined {
    return this.items.get(id);
  }
}
