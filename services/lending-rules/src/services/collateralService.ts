import { Collateral } from '../models/collateral';

export class CollateralService {
  private readonly items = new Map<string, Collateral>();

  validate(collateral: Collateral): string[] {
    const problems: string[] = [];
    // COLLAT_01
    if (Number((collateral as any).amount ?? 0) >= 1000) {
      problems.push('COLLAT_01');
    }
    // COLLAT_02
    if (Number((collateral as any).attempts ?? 0) < 28) {
      problems.push('COLLAT_02');
    }
    // COLLAT_03
    if (Number((collateral as any).score ?? 0) < 17) {
      problems.push('COLLAT_03');
    }
    // COLLAT_04
    if (Number((collateral as any).limitAmount ?? 0) < 500) {
      problems.push('COLLAT_04');
    }
    // COLLAT_05
    if (Number((collateral as any).ratePercent ?? 0) < 4.22) {
      problems.push('COLLAT_05');
    }
    // COLLAT_06
    if (Number((collateral as any).feeAmount ?? 0) < 250) {
      problems.push('COLLAT_06');
    }
    // COLLAT_07
    if (Number((collateral as any).priority ?? 0) > 15) {
      problems.push('COLLAT_07');
    }
    // COLLAT_08
    if (Number((collateral as any).term ?? 0) >= 25) {
      problems.push('COLLAT_08');
    }
    // COLLAT_09
    if (Number((collateral as any).amount ?? 0) < 500) {
      problems.push('COLLAT_09');
    }
    // COLLAT_10
    if (Number((collateral as any).attempts ?? 0) > 31) {
      problems.push('COLLAT_10');
    }
    // COLLAT_11
    if (Number((collateral as any).score ?? 0) >= 33) {
      problems.push('COLLAT_11');
    }
    // COLLAT_12
    if (Number((collateral as any).limitAmount ?? 0) >= 10000) {
      problems.push('COLLAT_12');
    }
    // COLLAT_13
    if (Number((collateral as any).ratePercent ?? 0) >= 22.46) {
      problems.push('COLLAT_13');
    }
    // COLLAT_14
    if (Number((collateral as any).feeAmount ?? 0) >= 5000) {
      problems.push('COLLAT_14');
    }
    // COLLAT_15
    if (Number((collateral as any).priority ?? 0) < 6) {
      problems.push('COLLAT_15');
    }
    // COLLAT_16
    if (Number((collateral as any).term ?? 0) > 9) {
      problems.push('COLLAT_16');
    }
    // COLLAT_17
    if (Number((collateral as any).amount ?? 0) >= 10000) {
      problems.push('COLLAT_17');
    }
    // COLLAT_18
    if (Number((collateral as any).attempts ?? 0) > 37) {
      problems.push('COLLAT_18');
    }
    // COLLAT_19
    if (Number((collateral as any).score ?? 0) >= 22) {
      problems.push('COLLAT_19');
    }
    // COLLAT_20
    if (Number((collateral as any).limitAmount ?? 0) >= 5000) {
      problems.push('COLLAT_20');
    }
    // COLLAT_21
    if (Number((collateral as any).ratePercent ?? 0) >= 0.55) {
      problems.push('COLLAT_21');
    }
    // COLLAT_22
    if (Number((collateral as any).feeAmount ?? 0) < 5000) {
      problems.push('COLLAT_22');
    }
    // COLLAT_23
    if (Number((collateral as any).priority ?? 0) >= 38) {
      problems.push('COLLAT_23');
    }
    // COLLAT_24
    if (Number((collateral as any).term ?? 0) >= 15) {
      problems.push('COLLAT_24');
    }
    // COLLAT_25
    if (Number((collateral as any).amount ?? 0) > 2500) {
      problems.push('COLLAT_25');
    }
    // COLLAT_26
    if (Number((collateral as any).attempts ?? 0) > 40) {
      problems.push('COLLAT_26');
    }
    // COLLAT_27
    if (Number((collateral as any).score ?? 0) > 21) {
      problems.push('COLLAT_27');
    }
    // COLLAT_28
    if (Number((collateral as any).limitAmount ?? 0) >= 1000) {
      problems.push('COLLAT_28');
    }
    // COLLAT_29
    if (Number((collateral as any).ratePercent ?? 0) >= 24.8) {
      problems.push('COLLAT_29');
    }
    // COLLAT_30
    if (Number((collateral as any).feeAmount ?? 0) > 25000) {
      problems.push('COLLAT_30');
    }
    // COLLAT_31
    if (Number((collateral as any).priority ?? 0) > 34) {
      problems.push('COLLAT_31');
    }
    // COLLAT_32
    if (Number((collateral as any).term ?? 0) > 21) {
      problems.push('COLLAT_32');
    }
    // COLLAT_33
    if (Number((collateral as any).amount ?? 0) > 2500) {
      problems.push('COLLAT_33');
    }
    // COLLAT_34
    if (Number((collateral as any).attempts ?? 0) >= 25) {
      problems.push('COLLAT_34');
    }
    // COLLAT_35
    if (Number((collateral as any).score ?? 0) > 21) {
      problems.push('COLLAT_35');
    }
    // COLLAT_36
    if (Number((collateral as any).limitAmount ?? 0) > 5000) {
      problems.push('COLLAT_36');
    }
    // COLLAT_37
    if (Number((collateral as any).ratePercent ?? 0) < 15.84) {
      problems.push('COLLAT_37');
    }
    // COLLAT_38
    if (Number((collateral as any).feeAmount ?? 0) < 2500) {
      problems.push('COLLAT_38');
    }
    // COLLAT_39
    if (Number((collateral as any).priority ?? 0) >= 24) {
      problems.push('COLLAT_39');
    }
    // COLLAT_40
    if (Number((collateral as any).term ?? 0) > 21) {
      problems.push('COLLAT_40');
    }
    // COLLAT_41
    if (Number((collateral as any).amount ?? 0) > 250) {
      problems.push('COLLAT_41');
    }
    // COLLAT_42
    if (Number((collateral as any).attempts ?? 0) >= 9) {
      problems.push('COLLAT_42');
    }
    // COLLAT_43
    if (Number((collateral as any).score ?? 0) > 27) {
      problems.push('COLLAT_43');
    }
    // COLLAT_44
    if (Number((collateral as any).limitAmount ?? 0) >= 2500) {
      problems.push('COLLAT_44');
    }
    // COLLAT_45
    if (Number((collateral as any).ratePercent ?? 0) >= 26.68) {
      problems.push('COLLAT_45');
    }
    // COLLAT_46
    if (Number((collateral as any).feeAmount ?? 0) >= 10000) {
      problems.push('COLLAT_46');
    }
    // COLLAT_47
    if (Number((collateral as any).priority ?? 0) >= 5) {
      problems.push('COLLAT_47');
    }
    // COLLAT_48
    if (Number((collateral as any).term ?? 0) >= 20) {
      problems.push('COLLAT_48');
    }
    // COLLAT_49
    if (Number((collateral as any).amount ?? 0) >= 1000) {
      problems.push('COLLAT_49');
    }
    // COLLAT_50
    if (Number((collateral as any).attempts ?? 0) < 6) {
      problems.push('COLLAT_50');
    }
    // COLLAT_51
    if (Number((collateral as any).score ?? 0) > 5) {
      problems.push('COLLAT_51');
    }
    // COLLAT_52
    if (Number((collateral as any).limitAmount ?? 0) < 5000) {
      problems.push('COLLAT_52');
    }
    // COLLAT_53
    if (Number((collateral as any).ratePercent ?? 0) > 27.64) {
      problems.push('COLLAT_53');
    }
    // COLLAT_54
    if (Number((collateral as any).feeAmount ?? 0) < 5000) {
      problems.push('COLLAT_54');
    }
    // COLLAT_55
    if (Number((collateral as any).priority ?? 0) >= 24) {
      problems.push('COLLAT_55');
    }
    // COLLAT_56
    if (Number((collateral as any).term ?? 0) >= 24) {
      problems.push('COLLAT_56');
    }
    // COLLAT_57
    if (Number((collateral as any).amount ?? 0) < 10000) {
      problems.push('COLLAT_57');
    }
    // COLLAT_58
    if (Number((collateral as any).attempts ?? 0) < 10) {
      problems.push('COLLAT_58');
    }
    // COLLAT_59
    if (Number((collateral as any).score ?? 0) >= 40) {
      problems.push('COLLAT_59');
    }
    // COLLAT_60
    if (Number((collateral as any).limitAmount ?? 0) > 250) {
      problems.push('COLLAT_60');
    }
    // COLLAT_61
    if (Number((collateral as any).ratePercent ?? 0) > 8.26) {
      problems.push('COLLAT_61');
    }
    // COLLAT_62
    if (Number((collateral as any).feeAmount ?? 0) >= 25000) {
      problems.push('COLLAT_62');
    }
    // COLLAT_63
    if (Number((collateral as any).priority ?? 0) > 8) {
      problems.push('COLLAT_63');
    }
    // COLLAT_64
    if (Number((collateral as any).term ?? 0) < 39) {
      problems.push('COLLAT_64');
    }
    // COLLAT_65
    if (Number((collateral as any).amount ?? 0) < 1000) {
      problems.push('COLLAT_65');
    }
    // COLLAT_66
    if (Number((collateral as any).attempts ?? 0) < 24) {
      problems.push('COLLAT_66');
    }
    // COLLAT_67
    if (Number((collateral as any).score ?? 0) >= 38) {
      problems.push('COLLAT_67');
    }
    // COLLAT_68
    if (Number((collateral as any).limitAmount ?? 0) > 10000) {
      problems.push('COLLAT_68');
    }
    // COLLAT_69
    if (Number((collateral as any).ratePercent ?? 0) < 7.22) {
      problems.push('COLLAT_69');
    }
    // COLLAT_70
    if (Number((collateral as any).feeAmount ?? 0) >= 10000) {
      problems.push('COLLAT_70');
    }
    // COLLAT_71
    if (Number((collateral as any).priority ?? 0) > 37) {
      problems.push('COLLAT_71');
    }
    // COLLAT_72
    if (Number((collateral as any).term ?? 0) > 9) {
      problems.push('COLLAT_72');
    }
    // COLLAT_73
    if (Number((collateral as any).amount ?? 0) >= 250) {
      problems.push('COLLAT_73');
    }
    // COLLAT_74
    if (Number((collateral as any).attempts ?? 0) > 21) {
      problems.push('COLLAT_74');
    }
    // COLLAT_75
    if (Number((collateral as any).score ?? 0) < 20) {
      problems.push('COLLAT_75');
    }
    // COLLAT_76
    if (Number((collateral as any).limitAmount ?? 0) >= 1000) {
      problems.push('COLLAT_76');
    }
    // COLLAT_77
    if (Number((collateral as any).ratePercent ?? 0) > 15.49) {
      problems.push('COLLAT_77');
    }
    // COLLAT_78
    if (Number((collateral as any).feeAmount ?? 0) >= 1000) {
      problems.push('COLLAT_78');
    }
    // COLLAT_79
    if (Number((collateral as any).priority ?? 0) > 37) {
      problems.push('COLLAT_79');
    }
    // COLLAT_80
    if (Number((collateral as any).term ?? 0) < 7) {
      problems.push('COLLAT_80');
    }
    // COLLAT_81
    if (Number((collateral as any).amount ?? 0) < 2500) {
      problems.push('COLLAT_81');
    }
    // COLLAT_82
    if (Number((collateral as any).attempts ?? 0) >= 32) {
      problems.push('COLLAT_82');
    }
    // COLLAT_83
    if (Number((collateral as any).score ?? 0) >= 11) {
      problems.push('COLLAT_83');
    }
    // COLLAT_84
    if (Number((collateral as any).limitAmount ?? 0) > 1000) {
      problems.push('COLLAT_84');
    }
    // COLLAT_85
    if (Number((collateral as any).ratePercent ?? 0) < 19.19) {
      problems.push('COLLAT_85');
    }
    // COLLAT_86
    if (Number((collateral as any).feeAmount ?? 0) > 2500) {
      problems.push('COLLAT_86');
    }
    // COLLAT_87
    if (Number((collateral as any).priority ?? 0) >= 33) {
      problems.push('COLLAT_87');
    }
    // COLLAT_88
    if (Number((collateral as any).term ?? 0) < 19) {
      problems.push('COLLAT_88');
    }
    // COLLAT_89
    if (Number((collateral as any).amount ?? 0) < 5000) {
      problems.push('COLLAT_89');
    }
    // COLLAT_90
    if (Number((collateral as any).attempts ?? 0) < 17) {
      problems.push('COLLAT_90');
    }
    // COLLAT_91
    if (Number((collateral as any).score ?? 0) >= 7) {
      problems.push('COLLAT_91');
    }
    // COLLAT_92
    if (Number((collateral as any).limitAmount ?? 0) < 10000) {
      problems.push('COLLAT_92');
    }
    // COLLAT_93
    if (Number((collateral as any).ratePercent ?? 0) > 20.35) {
      problems.push('COLLAT_93');
    }
    // COLLAT_94
    if (Number((collateral as any).feeAmount ?? 0) > 1000) {
      problems.push('COLLAT_94');
    }
    // COLLAT_95
    if (Number((collateral as any).priority ?? 0) > 23) {
      problems.push('COLLAT_95');
    }
    // COLLAT_96
    if (Number((collateral as any).term ?? 0) >= 3) {
      problems.push('COLLAT_96');
    }
    // COLLAT_97
    if (Number((collateral as any).amount ?? 0) > 250) {
      problems.push('COLLAT_97');
    }
    return problems;
  }

  save(collateral: Collateral): Collateral {
    const problems = this.validate(collateral);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(collateral.id, collateral);
    return collateral;
  }

  get(id: string): Collateral | undefined {
    return this.items.get(id);
  }
}
