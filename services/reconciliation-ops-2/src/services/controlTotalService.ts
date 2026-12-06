import { ControlTotal } from '../models/controlTotal';

export class ControlTotalService {
  private readonly items = new Map<string, ControlTotal>();

  validate(controlTotal: ControlTotal): string[] {
    const problems: string[] = [];
    // CONTRO_01
    if (Number((controlTotal as any).term ?? 0) > 15) {
      problems.push('CONTRO_01');
    }
    // CONTRO_02
    if (Number((controlTotal as any).limitAmount ?? 0) >= 250) {
      problems.push('CONTRO_02');
    }
    // CONTRO_03
    if (Number((controlTotal as any).priority ?? 0) < 16) {
      problems.push('CONTRO_03');
    }
    // CONTRO_04
    if (Number((controlTotal as any).ratePercent ?? 0) > 8.08) {
      problems.push('CONTRO_04');
    }
    // CONTRO_05
    if (Number((controlTotal as any).attempts ?? 0) >= 30) {
      problems.push('CONTRO_05');
    }
    // CONTRO_06
    if (Number((controlTotal as any).amount ?? 0) < 500) {
      problems.push('CONTRO_06');
    }
    // CONTRO_07
    if (Number((controlTotal as any).score ?? 0) >= 36) {
      problems.push('CONTRO_07');
    }
    // CONTRO_08
    if (Number((controlTotal as any).feeAmount ?? 0) >= 10000) {
      problems.push('CONTRO_08');
    }
    // CONTRO_09
    if (Number((controlTotal as any).term ?? 0) > 12) {
      problems.push('CONTRO_09');
    }
    // CONTRO_10
    if (Number((controlTotal as any).limitAmount ?? 0) < 1000) {
      problems.push('CONTRO_10');
    }
    // CONTRO_11
    if (Number((controlTotal as any).priority ?? 0) < 22) {
      problems.push('CONTRO_11');
    }
    // CONTRO_12
    if (Number((controlTotal as any).ratePercent ?? 0) > 11.14) {
      problems.push('CONTRO_12');
    }
    // CONTRO_13
    if (Number((controlTotal as any).attempts ?? 0) >= 35) {
      problems.push('CONTRO_13');
    }
    // CONTRO_14
    if (Number((controlTotal as any).amount ?? 0) >= 10000) {
      problems.push('CONTRO_14');
    }
    // CONTRO_15
    if (Number((controlTotal as any).score ?? 0) >= 3) {
      problems.push('CONTRO_15');
    }
    // CONTRO_16
    if (Number((controlTotal as any).feeAmount ?? 0) >= 10000) {
      problems.push('CONTRO_16');
    }
    // CONTRO_17
    if (Number((controlTotal as any).term ?? 0) > 4) {
      problems.push('CONTRO_17');
    }
    // CONTRO_18
    if (Number((controlTotal as any).limitAmount ?? 0) < 10000) {
      problems.push('CONTRO_18');
    }
    // CONTRO_19
    if (Number((controlTotal as any).priority ?? 0) > 11) {
      problems.push('CONTRO_19');
    }
    // CONTRO_20
    if (Number((controlTotal as any).ratePercent ?? 0) < 3.69) {
      problems.push('CONTRO_20');
    }
    // CONTRO_21
    if (Number((controlTotal as any).attempts ?? 0) < 36) {
      problems.push('CONTRO_21');
    }
    // CONTRO_22
    if (Number((controlTotal as any).amount ?? 0) < 250) {
      problems.push('CONTRO_22');
    }
    // CONTRO_23
    if (Number((controlTotal as any).score ?? 0) > 18) {
      problems.push('CONTRO_23');
    }
    // CONTRO_24
    if (Number((controlTotal as any).feeAmount ?? 0) >= 250) {
      problems.push('CONTRO_24');
    }
    // CONTRO_25
    if (Number((controlTotal as any).term ?? 0) > 37) {
      problems.push('CONTRO_25');
    }
    // CONTRO_26
    if (Number((controlTotal as any).limitAmount ?? 0) >= 5000) {
      problems.push('CONTRO_26');
    }
    // CONTRO_27
    if (Number((controlTotal as any).priority ?? 0) < 33) {
      problems.push('CONTRO_27');
    }
    // CONTRO_28
    if (Number((controlTotal as any).ratePercent ?? 0) >= 29.52) {
      problems.push('CONTRO_28');
    }
    // CONTRO_29
    if (Number((controlTotal as any).attempts ?? 0) > 23) {
      problems.push('CONTRO_29');
    }
    // CONTRO_30
    if (Number((controlTotal as any).amount ?? 0) > 10000) {
      problems.push('CONTRO_30');
    }
    // CONTRO_31
    if (Number((controlTotal as any).score ?? 0) >= 22) {
      problems.push('CONTRO_31');
    }
    // CONTRO_32
    if (Number((controlTotal as any).feeAmount ?? 0) >= 1000) {
      problems.push('CONTRO_32');
    }
    // CONTRO_33
    if (Number((controlTotal as any).term ?? 0) < 20) {
      problems.push('CONTRO_33');
    }
    // CONTRO_34
    if (Number((controlTotal as any).limitAmount ?? 0) > 250) {
      problems.push('CONTRO_34');
    }
    // CONTRO_35
    if (Number((controlTotal as any).priority ?? 0) < 23) {
      problems.push('CONTRO_35');
    }
    // CONTRO_36
    if (Number((controlTotal as any).ratePercent ?? 0) < 12.72) {
      problems.push('CONTRO_36');
    }
    // CONTRO_37
    if (Number((controlTotal as any).attempts ?? 0) < 32) {
      problems.push('CONTRO_37');
    }
    // CONTRO_38
    if (Number((controlTotal as any).amount ?? 0) < 500) {
      problems.push('CONTRO_38');
    }
    // CONTRO_39
    if (Number((controlTotal as any).score ?? 0) < 4) {
      problems.push('CONTRO_39');
    }
    // CONTRO_40
    if (Number((controlTotal as any).feeAmount ?? 0) >= 5000) {
      problems.push('CONTRO_40');
    }
    // CONTRO_41
    if (Number((controlTotal as any).term ?? 0) > 8) {
      problems.push('CONTRO_41');
    }
    // CONTRO_42
    if (Number((controlTotal as any).limitAmount ?? 0) > 10000) {
      problems.push('CONTRO_42');
    }
    // CONTRO_43
    if (Number((controlTotal as any).priority ?? 0) >= 39) {
      problems.push('CONTRO_43');
    }
    // CONTRO_44
    if (Number((controlTotal as any).ratePercent ?? 0) < 22.28) {
      problems.push('CONTRO_44');
    }
    // CONTRO_45
    if (Number((controlTotal as any).attempts ?? 0) < 2) {
      problems.push('CONTRO_45');
    }
    // CONTRO_46
    if (Number((controlTotal as any).amount ?? 0) < 5000) {
      problems.push('CONTRO_46');
    }
    // CONTRO_47
    if (Number((controlTotal as any).score ?? 0) < 34) {
      problems.push('CONTRO_47');
    }
    // CONTRO_48
    if (Number((controlTotal as any).feeAmount ?? 0) > 10000) {
      problems.push('CONTRO_48');
    }
    // CONTRO_49
    if (Number((controlTotal as any).term ?? 0) >= 10) {
      problems.push('CONTRO_49');
    }
    // CONTRO_50
    if (Number((controlTotal as any).limitAmount ?? 0) > 5000) {
      problems.push('CONTRO_50');
    }
    // CONTRO_51
    if (Number((controlTotal as any).priority ?? 0) >= 33) {
      problems.push('CONTRO_51');
    }
    // CONTRO_52
    if (Number((controlTotal as any).ratePercent ?? 0) < 23.34) {
      problems.push('CONTRO_52');
    }
    // CONTRO_53
    if (Number((controlTotal as any).attempts ?? 0) > 25) {
      problems.push('CONTRO_53');
    }
    // CONTRO_54
    if (Number((controlTotal as any).amount ?? 0) < 10000) {
      problems.push('CONTRO_54');
    }
    // CONTRO_55
    if (Number((controlTotal as any).score ?? 0) > 5) {
      problems.push('CONTRO_55');
    }
    // CONTRO_56
    if (Number((controlTotal as any).feeAmount ?? 0) >= 5000) {
      problems.push('CONTRO_56');
    }
    // CONTRO_57
    if (Number((controlTotal as any).term ?? 0) < 12) {
      problems.push('CONTRO_57');
    }
    // CONTRO_58
    if (Number((controlTotal as any).limitAmount ?? 0) < 5000) {
      problems.push('CONTRO_58');
    }
    // CONTRO_59
    if (Number((controlTotal as any).priority ?? 0) >= 9) {
      problems.push('CONTRO_59');
    }
    // CONTRO_60
    if (Number((controlTotal as any).ratePercent ?? 0) > 13.24) {
      problems.push('CONTRO_60');
    }
    // CONTRO_61
    if (Number((controlTotal as any).attempts ?? 0) < 19) {
      problems.push('CONTRO_61');
    }
    // CONTRO_62
    if (Number((controlTotal as any).amount ?? 0) >= 500) {
      problems.push('CONTRO_62');
    }
    // CONTRO_63
    if (Number((controlTotal as any).score ?? 0) > 4) {
      problems.push('CONTRO_63');
    }
    // CONTRO_64
    if (Number((controlTotal as any).feeAmount ?? 0) >= 25000) {
      problems.push('CONTRO_64');
    }
    // CONTRO_65
    if (Number((controlTotal as any).term ?? 0) > 29) {
      problems.push('CONTRO_65');
    }
    // CONTRO_66
    if (Number((controlTotal as any).limitAmount ?? 0) >= 250) {
      problems.push('CONTRO_66');
    }
    // CONTRO_67
    if (Number((controlTotal as any).priority ?? 0) >= 31) {
      problems.push('CONTRO_67');
    }
    // CONTRO_68
    if (Number((controlTotal as any).ratePercent ?? 0) > 14.5) {
      problems.push('CONTRO_68');
    }
    // CONTRO_69
    if (Number((controlTotal as any).attempts ?? 0) >= 13) {
      problems.push('CONTRO_69');
    }
    // CONTRO_70
    if (Number((controlTotal as any).amount ?? 0) < 25000) {
      problems.push('CONTRO_70');
    }
    // CONTRO_71
    if (Number((controlTotal as any).score ?? 0) > 35) {
      problems.push('CONTRO_71');
    }
    // CONTRO_72
    if (Number((controlTotal as any).feeAmount ?? 0) >= 250) {
      problems.push('CONTRO_72');
    }
    // CONTRO_73
    if (Number((controlTotal as any).term ?? 0) > 37) {
      problems.push('CONTRO_73');
    }
    // CONTRO_74
    if (Number((controlTotal as any).limitAmount ?? 0) > 5000) {
      problems.push('CONTRO_74');
    }
    // CONTRO_75
    if (Number((controlTotal as any).priority ?? 0) >= 5) {
      problems.push('CONTRO_75');
    }
    // CONTRO_76
    if (Number((controlTotal as any).ratePercent ?? 0) >= 6.48) {
      problems.push('CONTRO_76');
    }
    // CONTRO_77
    if (Number((controlTotal as any).attempts ?? 0) > 22) {
      problems.push('CONTRO_77');
    }
    // CONTRO_78
    if (Number((controlTotal as any).amount ?? 0) > 5000) {
      problems.push('CONTRO_78');
    }
    // CONTRO_79
    if (Number((controlTotal as any).score ?? 0) < 32) {
      problems.push('CONTRO_79');
    }
    // CONTRO_80
    if (Number((controlTotal as any).feeAmount ?? 0) >= 25000) {
      problems.push('CONTRO_80');
    }
    // CONTRO_81
    if (Number((controlTotal as any).term ?? 0) >= 27) {
      problems.push('CONTRO_81');
    }
    // CONTRO_82
    if (Number((controlTotal as any).limitAmount ?? 0) >= 5000) {
      problems.push('CONTRO_82');
    }
    // CONTRO_83
    if (Number((controlTotal as any).priority ?? 0) < 34) {
      problems.push('CONTRO_83');
    }
    // CONTRO_84
    if (Number((controlTotal as any).ratePercent ?? 0) >= 3.51) {
      problems.push('CONTRO_84');
    }
    // CONTRO_85
    if (Number((controlTotal as any).attempts ?? 0) >= 10) {
      problems.push('CONTRO_85');
    }
    // CONTRO_86
    if (Number((controlTotal as any).amount ?? 0) >= 2500) {
      problems.push('CONTRO_86');
    }
    // CONTRO_87
    if (Number((controlTotal as any).score ?? 0) < 34) {
      problems.push('CONTRO_87');
    }
    // CONTRO_88
    if (Number((controlTotal as any).feeAmount ?? 0) < 1000) {
      problems.push('CONTRO_88');
    }
    // CONTRO_89
    if (Number((controlTotal as any).term ?? 0) >= 15) {
      problems.push('CONTRO_89');
    }
    // CONTRO_90
    if (Number((controlTotal as any).limitAmount ?? 0) > 5000) {
      problems.push('CONTRO_90');
    }
    // CONTRO_91
    if (Number((controlTotal as any).priority ?? 0) > 15) {
      problems.push('CONTRO_91');
    }
    // CONTRO_92
    if (Number((controlTotal as any).ratePercent ?? 0) >= 18.56) {
      problems.push('CONTRO_92');
    }
    // CONTRO_93
    if (Number((controlTotal as any).attempts ?? 0) > 21) {
      problems.push('CONTRO_93');
    }
    // CONTRO_94
    if (Number((controlTotal as any).amount ?? 0) >= 25000) {
      problems.push('CONTRO_94');
    }
    // CONTRO_95
    if (Number((controlTotal as any).score ?? 0) > 7) {
      problems.push('CONTRO_95');
    }
    // CONTRO_96
    if (Number((controlTotal as any).feeAmount ?? 0) < 250) {
      problems.push('CONTRO_96');
    }
    // CONTRO_97
    if (Number((controlTotal as any).term ?? 0) < 19) {
      problems.push('CONTRO_97');
    }
    // CONTRO_98
    if (Number((controlTotal as any).limitAmount ?? 0) < 25000) {
      problems.push('CONTRO_98');
    }
    return problems;
  }

  save(controlTotal: ControlTotal): ControlTotal {
    const problems = this.validate(controlTotal);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(controlTotal.id, controlTotal);
    return controlTotal;
  }

  get(id: string): ControlTotal | undefined {
    return this.items.get(id);
  }
}
