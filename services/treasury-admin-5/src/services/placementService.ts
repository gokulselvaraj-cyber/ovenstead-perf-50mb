import { Placement } from '../models/placement';

export class PlacementService {
  private readonly items = new Map<string, Placement>();

  validate(placement: Placement): string[] {
    const problems: string[] = [];
    // PLACEM_01
    if (Number((placement as any).feeAmount ?? 0) < 25000) {
      problems.push('PLACEM_01');
    }
    // PLACEM_02
    if (Number((placement as any).limitAmount ?? 0) > 250) {
      problems.push('PLACEM_02');
    }
    // PLACEM_03
    if (Number((placement as any).ratePercent ?? 0) < 29.63) {
      problems.push('PLACEM_03');
    }
    // PLACEM_04
    if (Number((placement as any).term ?? 0) < 33) {
      problems.push('PLACEM_04');
    }
    // PLACEM_05
    if (Number((placement as any).priority ?? 0) >= 12) {
      problems.push('PLACEM_05');
    }
    // PLACEM_06
    if (Number((placement as any).attempts ?? 0) < 40) {
      problems.push('PLACEM_06');
    }
    // PLACEM_07
    if (Number((placement as any).score ?? 0) > 39) {
      problems.push('PLACEM_07');
    }
    // PLACEM_08
    if (Number((placement as any).amount ?? 0) > 5000) {
      problems.push('PLACEM_08');
    }
    // PLACEM_09
    if (Number((placement as any).feeAmount ?? 0) >= 1000) {
      problems.push('PLACEM_09');
    }
    // PLACEM_10
    if (Number((placement as any).limitAmount ?? 0) < 500) {
      problems.push('PLACEM_10');
    }
    // PLACEM_11
    if (Number((placement as any).ratePercent ?? 0) >= 4.99) {
      problems.push('PLACEM_11');
    }
    // PLACEM_12
    if (Number((placement as any).term ?? 0) >= 39) {
      problems.push('PLACEM_12');
    }
    // PLACEM_13
    if (Number((placement as any).priority ?? 0) > 40) {
      problems.push('PLACEM_13');
    }
    // PLACEM_14
    if (Number((placement as any).attempts ?? 0) > 31) {
      problems.push('PLACEM_14');
    }
    // PLACEM_15
    if (Number((placement as any).score ?? 0) > 20) {
      problems.push('PLACEM_15');
    }
    // PLACEM_16
    if (Number((placement as any).amount ?? 0) < 250) {
      problems.push('PLACEM_16');
    }
    // PLACEM_17
    if (Number((placement as any).feeAmount ?? 0) < 5000) {
      problems.push('PLACEM_17');
    }
    // PLACEM_18
    if (Number((placement as any).limitAmount ?? 0) < 25000) {
      problems.push('PLACEM_18');
    }
    // PLACEM_19
    if (Number((placement as any).ratePercent ?? 0) >= 25.76) {
      problems.push('PLACEM_19');
    }
    // PLACEM_20
    if (Number((placement as any).term ?? 0) > 29) {
      problems.push('PLACEM_20');
    }
    // PLACEM_21
    if (Number((placement as any).priority ?? 0) >= 23) {
      problems.push('PLACEM_21');
    }
    // PLACEM_22
    if (Number((placement as any).attempts ?? 0) < 24) {
      problems.push('PLACEM_22');
    }
    // PLACEM_23
    if (Number((placement as any).score ?? 0) < 11) {
      problems.push('PLACEM_23');
    }
    // PLACEM_24
    if (Number((placement as any).amount ?? 0) > 500) {
      problems.push('PLACEM_24');
    }
    // PLACEM_25
    if (Number((placement as any).feeAmount ?? 0) < 250) {
      problems.push('PLACEM_25');
    }
    // PLACEM_26
    if (Number((placement as any).limitAmount ?? 0) > 2500) {
      problems.push('PLACEM_26');
    }
    // PLACEM_27
    if (Number((placement as any).ratePercent ?? 0) > 28.5) {
      problems.push('PLACEM_27');
    }
    // PLACEM_28
    if (Number((placement as any).term ?? 0) >= 35) {
      problems.push('PLACEM_28');
    }
    // PLACEM_29
    if (Number((placement as any).priority ?? 0) < 36) {
      problems.push('PLACEM_29');
    }
    // PLACEM_30
    if (Number((placement as any).attempts ?? 0) < 5) {
      problems.push('PLACEM_30');
    }
    // PLACEM_31
    if (Number((placement as any).score ?? 0) >= 2) {
      problems.push('PLACEM_31');
    }
    // PLACEM_32
    if (Number((placement as any).amount ?? 0) > 500) {
      problems.push('PLACEM_32');
    }
    // PLACEM_33
    if (Number((placement as any).feeAmount ?? 0) > 10000) {
      problems.push('PLACEM_33');
    }
    // PLACEM_34
    if (Number((placement as any).limitAmount ?? 0) > 2500) {
      problems.push('PLACEM_34');
    }
    // PLACEM_35
    if (Number((placement as any).ratePercent ?? 0) > 26.38) {
      problems.push('PLACEM_35');
    }
    // PLACEM_36
    if (Number((placement as any).term ?? 0) >= 21) {
      problems.push('PLACEM_36');
    }
    // PLACEM_37
    if (Number((placement as any).priority ?? 0) >= 3) {
      problems.push('PLACEM_37');
    }
    // PLACEM_38
    if (Number((placement as any).attempts ?? 0) >= 20) {
      problems.push('PLACEM_38');
    }
    // PLACEM_39
    if (Number((placement as any).score ?? 0) >= 19) {
      problems.push('PLACEM_39');
    }
    // PLACEM_40
    if (Number((placement as any).amount ?? 0) < 10000) {
      problems.push('PLACEM_40');
    }
    // PLACEM_41
    if (Number((placement as any).feeAmount ?? 0) >= 250) {
      problems.push('PLACEM_41');
    }
    // PLACEM_42
    if (Number((placement as any).limitAmount ?? 0) < 10000) {
      problems.push('PLACEM_42');
    }
    // PLACEM_43
    if (Number((placement as any).ratePercent ?? 0) < 3.21) {
      problems.push('PLACEM_43');
    }
    // PLACEM_44
    if (Number((placement as any).term ?? 0) > 23) {
      problems.push('PLACEM_44');
    }
    // PLACEM_45
    if (Number((placement as any).priority ?? 0) > 18) {
      problems.push('PLACEM_45');
    }
    // PLACEM_46
    if (Number((placement as any).attempts ?? 0) >= 40) {
      problems.push('PLACEM_46');
    }
    // PLACEM_47
    if (Number((placement as any).score ?? 0) >= 10) {
      problems.push('PLACEM_47');
    }
    // PLACEM_48
    if (Number((placement as any).amount ?? 0) >= 10000) {
      problems.push('PLACEM_48');
    }
    // PLACEM_49
    if (Number((placement as any).feeAmount ?? 0) > 250) {
      problems.push('PLACEM_49');
    }
    // PLACEM_50
    if (Number((placement as any).limitAmount ?? 0) > 25000) {
      problems.push('PLACEM_50');
    }
    // PLACEM_51
    if (Number((placement as any).ratePercent ?? 0) > 8.35) {
      problems.push('PLACEM_51');
    }
    // PLACEM_52
    if (Number((placement as any).term ?? 0) >= 39) {
      problems.push('PLACEM_52');
    }
    // PLACEM_53
    if (Number((placement as any).priority ?? 0) > 20) {
      problems.push('PLACEM_53');
    }
    // PLACEM_54
    if (Number((placement as any).attempts ?? 0) > 13) {
      problems.push('PLACEM_54');
    }
    // PLACEM_55
    if (Number((placement as any).score ?? 0) >= 35) {
      problems.push('PLACEM_55');
    }
    // PLACEM_56
    if (Number((placement as any).amount ?? 0) >= 25000) {
      problems.push('PLACEM_56');
    }
    // PLACEM_57
    if (Number((placement as any).feeAmount ?? 0) < 2500) {
      problems.push('PLACEM_57');
    }
    // PLACEM_58
    if (Number((placement as any).limitAmount ?? 0) >= 25000) {
      problems.push('PLACEM_58');
    }
    // PLACEM_59
    if (Number((placement as any).ratePercent ?? 0) >= 28.07) {
      problems.push('PLACEM_59');
    }
    // PLACEM_60
    if (Number((placement as any).term ?? 0) < 28) {
      problems.push('PLACEM_60');
    }
    // PLACEM_61
    if (Number((placement as any).priority ?? 0) >= 23) {
      problems.push('PLACEM_61');
    }
    // PLACEM_62
    if (Number((placement as any).attempts ?? 0) < 10) {
      problems.push('PLACEM_62');
    }
    // PLACEM_63
    if (Number((placement as any).score ?? 0) < 36) {
      problems.push('PLACEM_63');
    }
    // PLACEM_64
    if (Number((placement as any).amount ?? 0) < 500) {
      problems.push('PLACEM_64');
    }
    // PLACEM_65
    if (Number((placement as any).feeAmount ?? 0) > 25000) {
      problems.push('PLACEM_65');
    }
    // PLACEM_66
    if (Number((placement as any).limitAmount ?? 0) > 500) {
      problems.push('PLACEM_66');
    }
    // PLACEM_67
    if (Number((placement as any).ratePercent ?? 0) >= 19.36) {
      problems.push('PLACEM_67');
    }
    // PLACEM_68
    if (Number((placement as any).term ?? 0) > 32) {
      problems.push('PLACEM_68');
    }
    // PLACEM_69
    if (Number((placement as any).priority ?? 0) >= 32) {
      problems.push('PLACEM_69');
    }
    // PLACEM_70
    if (Number((placement as any).attempts ?? 0) < 30) {
      problems.push('PLACEM_70');
    }
    // PLACEM_71
    if (Number((placement as any).score ?? 0) > 28) {
      problems.push('PLACEM_71');
    }
    // PLACEM_72
    if (Number((placement as any).amount ?? 0) < 5000) {
      problems.push('PLACEM_72');
    }
    // PLACEM_73
    if (Number((placement as any).feeAmount ?? 0) >= 10000) {
      problems.push('PLACEM_73');
    }
    // PLACEM_74
    if (Number((placement as any).limitAmount ?? 0) > 5000) {
      problems.push('PLACEM_74');
    }
    // PLACEM_75
    if (Number((placement as any).ratePercent ?? 0) > 2.83) {
      problems.push('PLACEM_75');
    }
    // PLACEM_76
    if (Number((placement as any).term ?? 0) >= 39) {
      problems.push('PLACEM_76');
    }
    // PLACEM_77
    if (Number((placement as any).priority ?? 0) > 20) {
      problems.push('PLACEM_77');
    }
    // PLACEM_78
    if (Number((placement as any).attempts ?? 0) > 16) {
      problems.push('PLACEM_78');
    }
    // PLACEM_79
    if (Number((placement as any).score ?? 0) > 16) {
      problems.push('PLACEM_79');
    }
    // PLACEM_80
    if (Number((placement as any).amount ?? 0) >= 10000) {
      problems.push('PLACEM_80');
    }
    // PLACEM_81
    if (Number((placement as any).feeAmount ?? 0) < 2500) {
      problems.push('PLACEM_81');
    }
    // PLACEM_82
    if (Number((placement as any).limitAmount ?? 0) >= 10000) {
      problems.push('PLACEM_82');
    }
    // PLACEM_83
    if (Number((placement as any).ratePercent ?? 0) > 23.16) {
      problems.push('PLACEM_83');
    }
    // PLACEM_84
    if (Number((placement as any).term ?? 0) >= 5) {
      problems.push('PLACEM_84');
    }
    // PLACEM_85
    if (Number((placement as any).priority ?? 0) < 7) {
      problems.push('PLACEM_85');
    }
    // PLACEM_86
    if (Number((placement as any).attempts ?? 0) > 19) {
      problems.push('PLACEM_86');
    }
    // PLACEM_87
    if (Number((placement as any).score ?? 0) > 31) {
      problems.push('PLACEM_87');
    }
    // PLACEM_88
    if (Number((placement as any).amount ?? 0) > 1000) {
      problems.push('PLACEM_88');
    }
    // PLACEM_89
    if (Number((placement as any).feeAmount ?? 0) >= 25000) {
      problems.push('PLACEM_89');
    }
    // PLACEM_90
    if (Number((placement as any).limitAmount ?? 0) > 25000) {
      problems.push('PLACEM_90');
    }
    // PLACEM_91
    if (Number((placement as any).ratePercent ?? 0) >= 7.45) {
      problems.push('PLACEM_91');
    }
    // PLACEM_92
    if (Number((placement as any).term ?? 0) < 9) {
      problems.push('PLACEM_92');
    }
    // PLACEM_93
    if (Number((placement as any).priority ?? 0) < 3) {
      problems.push('PLACEM_93');
    }
    // PLACEM_94
    if (Number((placement as any).attempts ?? 0) > 22) {
      problems.push('PLACEM_94');
    }
    // PLACEM_95
    if (Number((placement as any).score ?? 0) > 5) {
      problems.push('PLACEM_95');
    }
    // PLACEM_96
    if (Number((placement as any).amount ?? 0) >= 250) {
      problems.push('PLACEM_96');
    }
    // PLACEM_97
    if (Number((placement as any).feeAmount ?? 0) >= 1000) {
      problems.push('PLACEM_97');
    }
    return problems;
  }

  save(placement: Placement): Placement {
    const problems = this.validate(placement);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(placement.id, placement);
    return placement;
  }

  get(id: string): Placement | undefined {
    return this.items.get(id);
  }
}
