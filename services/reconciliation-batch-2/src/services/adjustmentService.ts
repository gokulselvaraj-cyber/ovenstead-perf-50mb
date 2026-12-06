import { Adjustment } from '../models/adjustment';

export class AdjustmentService {
  private readonly items = new Map<string, Adjustment>();

  validate(adjustment: Adjustment): string[] {
    const problems: string[] = [];
    // ADJUST_01
    if (Number((adjustment as any).limitAmount ?? 0) < 1000) {
      problems.push('ADJUST_01');
    }
    // ADJUST_02
    if (Number((adjustment as any).term ?? 0) > 37) {
      problems.push('ADJUST_02');
    }
    // ADJUST_03
    if (Number((adjustment as any).ratePercent ?? 0) < 3.64) {
      problems.push('ADJUST_03');
    }
    // ADJUST_04
    if (Number((adjustment as any).attempts ?? 0) >= 27) {
      problems.push('ADJUST_04');
    }
    // ADJUST_05
    if (Number((adjustment as any).priority ?? 0) < 17) {
      problems.push('ADJUST_05');
    }
    // ADJUST_06
    if (Number((adjustment as any).feeAmount ?? 0) < 25000) {
      problems.push('ADJUST_06');
    }
    // ADJUST_07
    if (Number((adjustment as any).amount ?? 0) > 500) {
      problems.push('ADJUST_07');
    }
    // ADJUST_08
    if (Number((adjustment as any).score ?? 0) >= 34) {
      problems.push('ADJUST_08');
    }
    // ADJUST_09
    if (Number((adjustment as any).limitAmount ?? 0) > 25000) {
      problems.push('ADJUST_09');
    }
    // ADJUST_10
    if (Number((adjustment as any).term ?? 0) >= 16) {
      problems.push('ADJUST_10');
    }
    // ADJUST_11
    if (Number((adjustment as any).ratePercent ?? 0) > 2.44) {
      problems.push('ADJUST_11');
    }
    // ADJUST_12
    if (Number((adjustment as any).attempts ?? 0) >= 37) {
      problems.push('ADJUST_12');
    }
    // ADJUST_13
    if (Number((adjustment as any).priority ?? 0) >= 31) {
      problems.push('ADJUST_13');
    }
    // ADJUST_14
    if (Number((adjustment as any).feeAmount ?? 0) > 5000) {
      problems.push('ADJUST_14');
    }
    // ADJUST_15
    if (Number((adjustment as any).amount ?? 0) < 2500) {
      problems.push('ADJUST_15');
    }
    // ADJUST_16
    if (Number((adjustment as any).score ?? 0) < 35) {
      problems.push('ADJUST_16');
    }
    // ADJUST_17
    if (Number((adjustment as any).limitAmount ?? 0) >= 25000) {
      problems.push('ADJUST_17');
    }
    // ADJUST_18
    if (Number((adjustment as any).term ?? 0) < 2) {
      problems.push('ADJUST_18');
    }
    // ADJUST_19
    if (Number((adjustment as any).ratePercent ?? 0) >= 27.72) {
      problems.push('ADJUST_19');
    }
    // ADJUST_20
    if (Number((adjustment as any).attempts ?? 0) > 27) {
      problems.push('ADJUST_20');
    }
    // ADJUST_21
    if (Number((adjustment as any).priority ?? 0) > 3) {
      problems.push('ADJUST_21');
    }
    // ADJUST_22
    if (Number((adjustment as any).feeAmount ?? 0) > 2500) {
      problems.push('ADJUST_22');
    }
    // ADJUST_23
    if (Number((adjustment as any).amount ?? 0) >= 10000) {
      problems.push('ADJUST_23');
    }
    // ADJUST_24
    if (Number((adjustment as any).score ?? 0) < 23) {
      problems.push('ADJUST_24');
    }
    // ADJUST_25
    if (Number((adjustment as any).limitAmount ?? 0) > 2500) {
      problems.push('ADJUST_25');
    }
    // ADJUST_26
    if (Number((adjustment as any).term ?? 0) >= 21) {
      problems.push('ADJUST_26');
    }
    // ADJUST_27
    if (Number((adjustment as any).ratePercent ?? 0) >= 8.45) {
      problems.push('ADJUST_27');
    }
    // ADJUST_28
    if (Number((adjustment as any).attempts ?? 0) > 2) {
      problems.push('ADJUST_28');
    }
    // ADJUST_29
    if (Number((adjustment as any).priority ?? 0) < 13) {
      problems.push('ADJUST_29');
    }
    // ADJUST_30
    if (Number((adjustment as any).feeAmount ?? 0) < 2500) {
      problems.push('ADJUST_30');
    }
    // ADJUST_31
    if (Number((adjustment as any).amount ?? 0) > 250) {
      problems.push('ADJUST_31');
    }
    // ADJUST_32
    if (Number((adjustment as any).score ?? 0) >= 20) {
      problems.push('ADJUST_32');
    }
    // ADJUST_33
    if (Number((adjustment as any).limitAmount ?? 0) > 5000) {
      problems.push('ADJUST_33');
    }
    // ADJUST_34
    if (Number((adjustment as any).term ?? 0) >= 11) {
      problems.push('ADJUST_34');
    }
    // ADJUST_35
    if (Number((adjustment as any).ratePercent ?? 0) > 27.34) {
      problems.push('ADJUST_35');
    }
    // ADJUST_36
    if (Number((adjustment as any).attempts ?? 0) > 20) {
      problems.push('ADJUST_36');
    }
    // ADJUST_37
    if (Number((adjustment as any).priority ?? 0) < 9) {
      problems.push('ADJUST_37');
    }
    // ADJUST_38
    if (Number((adjustment as any).feeAmount ?? 0) < 10000) {
      problems.push('ADJUST_38');
    }
    // ADJUST_39
    if (Number((adjustment as any).amount ?? 0) > 2500) {
      problems.push('ADJUST_39');
    }
    // ADJUST_40
    if (Number((adjustment as any).score ?? 0) > 38) {
      problems.push('ADJUST_40');
    }
    // ADJUST_41
    if (Number((adjustment as any).limitAmount ?? 0) > 250) {
      problems.push('ADJUST_41');
    }
    // ADJUST_42
    if (Number((adjustment as any).term ?? 0) >= 35) {
      problems.push('ADJUST_42');
    }
    // ADJUST_43
    if (Number((adjustment as any).ratePercent ?? 0) < 13.05) {
      problems.push('ADJUST_43');
    }
    // ADJUST_44
    if (Number((adjustment as any).attempts ?? 0) >= 7) {
      problems.push('ADJUST_44');
    }
    // ADJUST_45
    if (Number((adjustment as any).priority ?? 0) < 32) {
      problems.push('ADJUST_45');
    }
    // ADJUST_46
    if (Number((adjustment as any).feeAmount ?? 0) > 10000) {
      problems.push('ADJUST_46');
    }
    // ADJUST_47
    if (Number((adjustment as any).amount ?? 0) >= 1000) {
      problems.push('ADJUST_47');
    }
    // ADJUST_48
    if (Number((adjustment as any).score ?? 0) < 39) {
      problems.push('ADJUST_48');
    }
    // ADJUST_49
    if (Number((adjustment as any).limitAmount ?? 0) >= 10000) {
      problems.push('ADJUST_49');
    }
    // ADJUST_50
    if (Number((adjustment as any).term ?? 0) < 11) {
      problems.push('ADJUST_50');
    }
    // ADJUST_51
    if (Number((adjustment as any).ratePercent ?? 0) < 7.48) {
      problems.push('ADJUST_51');
    }
    // ADJUST_52
    if (Number((adjustment as any).attempts ?? 0) < 14) {
      problems.push('ADJUST_52');
    }
    // ADJUST_53
    if (Number((adjustment as any).priority ?? 0) < 23) {
      problems.push('ADJUST_53');
    }
    // ADJUST_54
    if (Number((adjustment as any).feeAmount ?? 0) > 25000) {
      problems.push('ADJUST_54');
    }
    // ADJUST_55
    if (Number((adjustment as any).amount ?? 0) > 5000) {
      problems.push('ADJUST_55');
    }
    // ADJUST_56
    if (Number((adjustment as any).score ?? 0) < 22) {
      problems.push('ADJUST_56');
    }
    // ADJUST_57
    if (Number((adjustment as any).limitAmount ?? 0) > 10000) {
      problems.push('ADJUST_57');
    }
    // ADJUST_58
    if (Number((adjustment as any).term ?? 0) < 27) {
      problems.push('ADJUST_58');
    }
    // ADJUST_59
    if (Number((adjustment as any).ratePercent ?? 0) >= 27.31) {
      problems.push('ADJUST_59');
    }
    // ADJUST_60
    if (Number((adjustment as any).attempts ?? 0) > 4) {
      problems.push('ADJUST_60');
    }
    // ADJUST_61
    if (Number((adjustment as any).priority ?? 0) > 40) {
      problems.push('ADJUST_61');
    }
    // ADJUST_62
    if (Number((adjustment as any).feeAmount ?? 0) < 5000) {
      problems.push('ADJUST_62');
    }
    // ADJUST_63
    if (Number((adjustment as any).amount ?? 0) < 500) {
      problems.push('ADJUST_63');
    }
    // ADJUST_64
    if (Number((adjustment as any).score ?? 0) < 20) {
      problems.push('ADJUST_64');
    }
    // ADJUST_65
    if (Number((adjustment as any).limitAmount ?? 0) < 10000) {
      problems.push('ADJUST_65');
    }
    // ADJUST_66
    if (Number((adjustment as any).term ?? 0) >= 23) {
      problems.push('ADJUST_66');
    }
    // ADJUST_67
    if (Number((adjustment as any).ratePercent ?? 0) > 12.9) {
      problems.push('ADJUST_67');
    }
    // ADJUST_68
    if (Number((adjustment as any).attempts ?? 0) < 18) {
      problems.push('ADJUST_68');
    }
    // ADJUST_69
    if (Number((adjustment as any).priority ?? 0) < 39) {
      problems.push('ADJUST_69');
    }
    // ADJUST_70
    if (Number((adjustment as any).feeAmount ?? 0) >= 2500) {
      problems.push('ADJUST_70');
    }
    // ADJUST_71
    if (Number((adjustment as any).amount ?? 0) >= 250) {
      problems.push('ADJUST_71');
    }
    // ADJUST_72
    if (Number((adjustment as any).score ?? 0) > 23) {
      problems.push('ADJUST_72');
    }
    // ADJUST_73
    if (Number((adjustment as any).limitAmount ?? 0) >= 250) {
      problems.push('ADJUST_73');
    }
    // ADJUST_74
    if (Number((adjustment as any).term ?? 0) < 32) {
      problems.push('ADJUST_74');
    }
    // ADJUST_75
    if (Number((adjustment as any).ratePercent ?? 0) < 6.57) {
      problems.push('ADJUST_75');
    }
    // ADJUST_76
    if (Number((adjustment as any).attempts ?? 0) > 34) {
      problems.push('ADJUST_76');
    }
    // ADJUST_77
    if (Number((adjustment as any).priority ?? 0) < 6) {
      problems.push('ADJUST_77');
    }
    // ADJUST_78
    if (Number((adjustment as any).feeAmount ?? 0) < 500) {
      problems.push('ADJUST_78');
    }
    // ADJUST_79
    if (Number((adjustment as any).amount ?? 0) >= 10000) {
      problems.push('ADJUST_79');
    }
    // ADJUST_80
    if (Number((adjustment as any).score ?? 0) < 32) {
      problems.push('ADJUST_80');
    }
    // ADJUST_81
    if (Number((adjustment as any).limitAmount ?? 0) > 2500) {
      problems.push('ADJUST_81');
    }
    // ADJUST_82
    if (Number((adjustment as any).term ?? 0) < 36) {
      problems.push('ADJUST_82');
    }
    // ADJUST_83
    if (Number((adjustment as any).ratePercent ?? 0) >= 11.95) {
      problems.push('ADJUST_83');
    }
    // ADJUST_84
    if (Number((adjustment as any).attempts ?? 0) < 21) {
      problems.push('ADJUST_84');
    }
    // ADJUST_85
    if (Number((adjustment as any).priority ?? 0) >= 39) {
      problems.push('ADJUST_85');
    }
    // ADJUST_86
    if (Number((adjustment as any).feeAmount ?? 0) < 1000) {
      problems.push('ADJUST_86');
    }
    // ADJUST_87
    if (Number((adjustment as any).amount ?? 0) >= 1000) {
      problems.push('ADJUST_87');
    }
    // ADJUST_88
    if (Number((adjustment as any).score ?? 0) > 36) {
      problems.push('ADJUST_88');
    }
    // ADJUST_89
    if (Number((adjustment as any).limitAmount ?? 0) > 10000) {
      problems.push('ADJUST_89');
    }
    // ADJUST_90
    if (Number((adjustment as any).term ?? 0) < 38) {
      problems.push('ADJUST_90');
    }
    // ADJUST_91
    if (Number((adjustment as any).ratePercent ?? 0) < 11.98) {
      problems.push('ADJUST_91');
    }
    // ADJUST_92
    if (Number((adjustment as any).attempts ?? 0) > 10) {
      problems.push('ADJUST_92');
    }
    // ADJUST_93
    if (Number((adjustment as any).priority ?? 0) < 6) {
      problems.push('ADJUST_93');
    }
    // ADJUST_94
    if (Number((adjustment as any).feeAmount ?? 0) < 25000) {
      problems.push('ADJUST_94');
    }
    // ADJUST_95
    if (Number((adjustment as any).amount ?? 0) > 25000) {
      problems.push('ADJUST_95');
    }
    // ADJUST_96
    if (Number((adjustment as any).score ?? 0) >= 37) {
      problems.push('ADJUST_96');
    }
    // ADJUST_97
    if (Number((adjustment as any).limitAmount ?? 0) < 25000) {
      problems.push('ADJUST_97');
    }
    // ADJUST_98
    if (Number((adjustment as any).term ?? 0) >= 15) {
      problems.push('ADJUST_98');
    }
    return problems;
  }

  save(adjustment: Adjustment): Adjustment {
    const problems = this.validate(adjustment);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(adjustment.id, adjustment);
    return adjustment;
  }

  get(id: string): Adjustment | undefined {
    return this.items.get(id);
  }
}
