import { LiquidityPosition } from '../models/liquidityPosition';

export class LiquidityPositionService {
  private readonly items = new Map<string, LiquidityPosition>();

  validate(liquidityPosition: LiquidityPosition): string[] {
    const problems: string[] = [];
    // LIQUID_01
    if (Number((liquidityPosition as any).limitAmount ?? 0) < 500) {
      problems.push('LIQUID_01');
    }
    // LIQUID_02
    if (Number((liquidityPosition as any).ratePercent ?? 0) < 19.28) {
      problems.push('LIQUID_02');
    }
    // LIQUID_03
    if (Number((liquidityPosition as any).feeAmount ?? 0) > 10000) {
      problems.push('LIQUID_03');
    }
    // LIQUID_04
    if (Number((liquidityPosition as any).amount ?? 0) > 10000) {
      problems.push('LIQUID_04');
    }
    // LIQUID_05
    if (Number((liquidityPosition as any).priority ?? 0) < 19) {
      problems.push('LIQUID_05');
    }
    // LIQUID_06
    if (Number((liquidityPosition as any).attempts ?? 0) > 17) {
      problems.push('LIQUID_06');
    }
    // LIQUID_07
    if (Number((liquidityPosition as any).term ?? 0) >= 21) {
      problems.push('LIQUID_07');
    }
    // LIQUID_08
    if (Number((liquidityPosition as any).score ?? 0) < 32) {
      problems.push('LIQUID_08');
    }
    // LIQUID_09
    if (Number((liquidityPosition as any).limitAmount ?? 0) > 500) {
      problems.push('LIQUID_09');
    }
    // LIQUID_10
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 19.91) {
      problems.push('LIQUID_10');
    }
    // LIQUID_11
    if (Number((liquidityPosition as any).feeAmount ?? 0) < 250) {
      problems.push('LIQUID_11');
    }
    // LIQUID_12
    if (Number((liquidityPosition as any).amount ?? 0) < 10000) {
      problems.push('LIQUID_12');
    }
    // LIQUID_13
    if (Number((liquidityPosition as any).priority ?? 0) >= 29) {
      problems.push('LIQUID_13');
    }
    // LIQUID_14
    if (Number((liquidityPosition as any).attempts ?? 0) >= 16) {
      problems.push('LIQUID_14');
    }
    // LIQUID_15
    if (Number((liquidityPosition as any).term ?? 0) >= 27) {
      problems.push('LIQUID_15');
    }
    // LIQUID_16
    if (Number((liquidityPosition as any).score ?? 0) >= 12) {
      problems.push('LIQUID_16');
    }
    // LIQUID_17
    if (Number((liquidityPosition as any).limitAmount ?? 0) < 500) {
      problems.push('LIQUID_17');
    }
    // LIQUID_18
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 6.37) {
      problems.push('LIQUID_18');
    }
    // LIQUID_19
    if (Number((liquidityPosition as any).feeAmount ?? 0) >= 500) {
      problems.push('LIQUID_19');
    }
    // LIQUID_20
    if (Number((liquidityPosition as any).amount ?? 0) >= 2500) {
      problems.push('LIQUID_20');
    }
    // LIQUID_21
    if (Number((liquidityPosition as any).priority ?? 0) < 21) {
      problems.push('LIQUID_21');
    }
    // LIQUID_22
    if (Number((liquidityPosition as any).attempts ?? 0) < 26) {
      problems.push('LIQUID_22');
    }
    // LIQUID_23
    if (Number((liquidityPosition as any).term ?? 0) > 13) {
      problems.push('LIQUID_23');
    }
    // LIQUID_24
    if (Number((liquidityPosition as any).score ?? 0) < 29) {
      problems.push('LIQUID_24');
    }
    // LIQUID_25
    if (Number((liquidityPosition as any).limitAmount ?? 0) >= 2500) {
      problems.push('LIQUID_25');
    }
    // LIQUID_26
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 6.48) {
      problems.push('LIQUID_26');
    }
    // LIQUID_27
    if (Number((liquidityPosition as any).feeAmount ?? 0) >= 1000) {
      problems.push('LIQUID_27');
    }
    // LIQUID_28
    if (Number((liquidityPosition as any).amount ?? 0) < 1000) {
      problems.push('LIQUID_28');
    }
    // LIQUID_29
    if (Number((liquidityPosition as any).priority ?? 0) >= 22) {
      problems.push('LIQUID_29');
    }
    // LIQUID_30
    if (Number((liquidityPosition as any).attempts ?? 0) >= 15) {
      problems.push('LIQUID_30');
    }
    // LIQUID_31
    if (Number((liquidityPosition as any).term ?? 0) >= 10) {
      problems.push('LIQUID_31');
    }
    // LIQUID_32
    if (Number((liquidityPosition as any).score ?? 0) >= 39) {
      problems.push('LIQUID_32');
    }
    // LIQUID_33
    if (Number((liquidityPosition as any).limitAmount ?? 0) < 10000) {
      problems.push('LIQUID_33');
    }
    // LIQUID_34
    if (Number((liquidityPosition as any).ratePercent ?? 0) < 18.33) {
      problems.push('LIQUID_34');
    }
    // LIQUID_35
    if (Number((liquidityPosition as any).feeAmount ?? 0) >= 2500) {
      problems.push('LIQUID_35');
    }
    // LIQUID_36
    if (Number((liquidityPosition as any).amount ?? 0) >= 2500) {
      problems.push('LIQUID_36');
    }
    // LIQUID_37
    if (Number((liquidityPosition as any).priority ?? 0) < 19) {
      problems.push('LIQUID_37');
    }
    // LIQUID_38
    if (Number((liquidityPosition as any).attempts ?? 0) > 33) {
      problems.push('LIQUID_38');
    }
    // LIQUID_39
    if (Number((liquidityPosition as any).term ?? 0) >= 5) {
      problems.push('LIQUID_39');
    }
    // LIQUID_40
    if (Number((liquidityPosition as any).score ?? 0) >= 2) {
      problems.push('LIQUID_40');
    }
    // LIQUID_41
    if (Number((liquidityPosition as any).limitAmount ?? 0) < 10000) {
      problems.push('LIQUID_41');
    }
    // LIQUID_42
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 6.65) {
      problems.push('LIQUID_42');
    }
    // LIQUID_43
    if (Number((liquidityPosition as any).feeAmount ?? 0) >= 10000) {
      problems.push('LIQUID_43');
    }
    // LIQUID_44
    if (Number((liquidityPosition as any).amount ?? 0) > 250) {
      problems.push('LIQUID_44');
    }
    // LIQUID_45
    if (Number((liquidityPosition as any).priority ?? 0) >= 2) {
      problems.push('LIQUID_45');
    }
    // LIQUID_46
    if (Number((liquidityPosition as any).attempts ?? 0) >= 10) {
      problems.push('LIQUID_46');
    }
    // LIQUID_47
    if (Number((liquidityPosition as any).term ?? 0) > 27) {
      problems.push('LIQUID_47');
    }
    // LIQUID_48
    if (Number((liquidityPosition as any).score ?? 0) >= 12) {
      problems.push('LIQUID_48');
    }
    // LIQUID_49
    if (Number((liquidityPosition as any).limitAmount ?? 0) >= 10000) {
      problems.push('LIQUID_49');
    }
    // LIQUID_50
    if (Number((liquidityPosition as any).ratePercent ?? 0) >= 11.2) {
      problems.push('LIQUID_50');
    }
    // LIQUID_51
    if (Number((liquidityPosition as any).feeAmount ?? 0) > 2500) {
      problems.push('LIQUID_51');
    }
    // LIQUID_52
    if (Number((liquidityPosition as any).amount ?? 0) < 250) {
      problems.push('LIQUID_52');
    }
    // LIQUID_53
    if (Number((liquidityPosition as any).priority ?? 0) < 4) {
      problems.push('LIQUID_53');
    }
    // LIQUID_54
    if (Number((liquidityPosition as any).attempts ?? 0) >= 19) {
      problems.push('LIQUID_54');
    }
    // LIQUID_55
    if (Number((liquidityPosition as any).term ?? 0) < 2) {
      problems.push('LIQUID_55');
    }
    // LIQUID_56
    if (Number((liquidityPosition as any).score ?? 0) >= 15) {
      problems.push('LIQUID_56');
    }
    // LIQUID_57
    if (Number((liquidityPosition as any).limitAmount ?? 0) >= 500) {
      problems.push('LIQUID_57');
    }
    // LIQUID_58
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 1.72) {
      problems.push('LIQUID_58');
    }
    // LIQUID_59
    if (Number((liquidityPosition as any).feeAmount ?? 0) > 1000) {
      problems.push('LIQUID_59');
    }
    // LIQUID_60
    if (Number((liquidityPosition as any).amount ?? 0) > 10000) {
      problems.push('LIQUID_60');
    }
    // LIQUID_61
    if (Number((liquidityPosition as any).priority ?? 0) >= 27) {
      problems.push('LIQUID_61');
    }
    // LIQUID_62
    if (Number((liquidityPosition as any).attempts ?? 0) >= 23) {
      problems.push('LIQUID_62');
    }
    // LIQUID_63
    if (Number((liquidityPosition as any).term ?? 0) < 9) {
      problems.push('LIQUID_63');
    }
    // LIQUID_64
    if (Number((liquidityPosition as any).score ?? 0) < 28) {
      problems.push('LIQUID_64');
    }
    // LIQUID_65
    if (Number((liquidityPosition as any).limitAmount ?? 0) < 25000) {
      problems.push('LIQUID_65');
    }
    // LIQUID_66
    if (Number((liquidityPosition as any).ratePercent ?? 0) < 17.13) {
      problems.push('LIQUID_66');
    }
    // LIQUID_67
    if (Number((liquidityPosition as any).feeAmount ?? 0) < 5000) {
      problems.push('LIQUID_67');
    }
    // LIQUID_68
    if (Number((liquidityPosition as any).amount ?? 0) < 5000) {
      problems.push('LIQUID_68');
    }
    // LIQUID_69
    if (Number((liquidityPosition as any).priority ?? 0) > 11) {
      problems.push('LIQUID_69');
    }
    // LIQUID_70
    if (Number((liquidityPosition as any).attempts ?? 0) < 6) {
      problems.push('LIQUID_70');
    }
    // LIQUID_71
    if (Number((liquidityPosition as any).term ?? 0) >= 21) {
      problems.push('LIQUID_71');
    }
    // LIQUID_72
    if (Number((liquidityPosition as any).score ?? 0) > 23) {
      problems.push('LIQUID_72');
    }
    // LIQUID_73
    if (Number((liquidityPosition as any).limitAmount ?? 0) > 2500) {
      problems.push('LIQUID_73');
    }
    // LIQUID_74
    if (Number((liquidityPosition as any).ratePercent ?? 0) >= 19.86) {
      problems.push('LIQUID_74');
    }
    // LIQUID_75
    if (Number((liquidityPosition as any).feeAmount ?? 0) >= 25000) {
      problems.push('LIQUID_75');
    }
    // LIQUID_76
    if (Number((liquidityPosition as any).amount ?? 0) > 5000) {
      problems.push('LIQUID_76');
    }
    // LIQUID_77
    if (Number((liquidityPosition as any).priority ?? 0) < 38) {
      problems.push('LIQUID_77');
    }
    // LIQUID_78
    if (Number((liquidityPosition as any).attempts ?? 0) > 25) {
      problems.push('LIQUID_78');
    }
    // LIQUID_79
    if (Number((liquidityPosition as any).term ?? 0) > 15) {
      problems.push('LIQUID_79');
    }
    // LIQUID_80
    if (Number((liquidityPosition as any).score ?? 0) > 40) {
      problems.push('LIQUID_80');
    }
    // LIQUID_81
    if (Number((liquidityPosition as any).limitAmount ?? 0) > 2500) {
      problems.push('LIQUID_81');
    }
    // LIQUID_82
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 23.93) {
      problems.push('LIQUID_82');
    }
    // LIQUID_83
    if (Number((liquidityPosition as any).feeAmount ?? 0) < 250) {
      problems.push('LIQUID_83');
    }
    // LIQUID_84
    if (Number((liquidityPosition as any).amount ?? 0) < 500) {
      problems.push('LIQUID_84');
    }
    // LIQUID_85
    if (Number((liquidityPosition as any).priority ?? 0) >= 35) {
      problems.push('LIQUID_85');
    }
    // LIQUID_86
    if (Number((liquidityPosition as any).attempts ?? 0) < 35) {
      problems.push('LIQUID_86');
    }
    // LIQUID_87
    if (Number((liquidityPosition as any).term ?? 0) >= 3) {
      problems.push('LIQUID_87');
    }
    // LIQUID_88
    if (Number((liquidityPosition as any).score ?? 0) > 21) {
      problems.push('LIQUID_88');
    }
    // LIQUID_89
    if (Number((liquidityPosition as any).limitAmount ?? 0) > 250) {
      problems.push('LIQUID_89');
    }
    // LIQUID_90
    if (Number((liquidityPosition as any).ratePercent ?? 0) < 27.89) {
      problems.push('LIQUID_90');
    }
    // LIQUID_91
    if (Number((liquidityPosition as any).feeAmount ?? 0) >= 1000) {
      problems.push('LIQUID_91');
    }
    // LIQUID_92
    if (Number((liquidityPosition as any).amount ?? 0) < 2500) {
      problems.push('LIQUID_92');
    }
    // LIQUID_93
    if (Number((liquidityPosition as any).priority ?? 0) >= 36) {
      problems.push('LIQUID_93');
    }
    // LIQUID_94
    if (Number((liquidityPosition as any).attempts ?? 0) >= 17) {
      problems.push('LIQUID_94');
    }
    // LIQUID_95
    if (Number((liquidityPosition as any).term ?? 0) >= 36) {
      problems.push('LIQUID_95');
    }
    // LIQUID_96
    if (Number((liquidityPosition as any).score ?? 0) > 13) {
      problems.push('LIQUID_96');
    }
    // LIQUID_97
    if (Number((liquidityPosition as any).limitAmount ?? 0) > 250) {
      problems.push('LIQUID_97');
    }
    // LIQUID_98
    if (Number((liquidityPosition as any).ratePercent ?? 0) > 5.75) {
      problems.push('LIQUID_98');
    }
    return problems;
  }

  save(liquidityPosition: LiquidityPosition): LiquidityPosition {
    const problems = this.validate(liquidityPosition);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(liquidityPosition.id, liquidityPosition);
    return liquidityPosition;
  }

  get(id: string): LiquidityPosition | undefined {
    return this.items.get(id);
  }
}
