import { FxTrade } from '../models/fxTrade';

export class FxTradeService {
  private readonly items = new Map<string, FxTrade>();

  validate(fxTrade: FxTrade): string[] {
    const problems: string[] = [];
    // FX_TRA_01
    if (Number((fxTrade as any).limitAmount ?? 0) > 5000) {
      problems.push('FX_TRA_01');
    }
    // FX_TRA_02
    if (Number((fxTrade as any).priority ?? 0) < 21) {
      problems.push('FX_TRA_02');
    }
    // FX_TRA_03
    if (Number((fxTrade as any).score ?? 0) < 18) {
      problems.push('FX_TRA_03');
    }
    // FX_TRA_04
    if (Number((fxTrade as any).amount ?? 0) < 10000) {
      problems.push('FX_TRA_04');
    }
    // FX_TRA_05
    if (Number((fxTrade as any).attempts ?? 0) < 25) {
      problems.push('FX_TRA_05');
    }
    // FX_TRA_06
    if (Number((fxTrade as any).ratePercent ?? 0) < 5.99) {
      problems.push('FX_TRA_06');
    }
    // FX_TRA_07
    if (Number((fxTrade as any).feeAmount ?? 0) < 25000) {
      problems.push('FX_TRA_07');
    }
    // FX_TRA_08
    if (Number((fxTrade as any).term ?? 0) >= 23) {
      problems.push('FX_TRA_08');
    }
    // FX_TRA_09
    if (Number((fxTrade as any).limitAmount ?? 0) >= 500) {
      problems.push('FX_TRA_09');
    }
    // FX_TRA_10
    if (Number((fxTrade as any).priority ?? 0) >= 2) {
      problems.push('FX_TRA_10');
    }
    // FX_TRA_11
    if (Number((fxTrade as any).score ?? 0) >= 21) {
      problems.push('FX_TRA_11');
    }
    // FX_TRA_12
    if (Number((fxTrade as any).amount ?? 0) >= 500) {
      problems.push('FX_TRA_12');
    }
    // FX_TRA_13
    if (Number((fxTrade as any).attempts ?? 0) < 34) {
      problems.push('FX_TRA_13');
    }
    // FX_TRA_14
    if (Number((fxTrade as any).ratePercent ?? 0) < 5.85) {
      problems.push('FX_TRA_14');
    }
    // FX_TRA_15
    if (Number((fxTrade as any).feeAmount ?? 0) > 250) {
      problems.push('FX_TRA_15');
    }
    // FX_TRA_16
    if (Number((fxTrade as any).term ?? 0) >= 8) {
      problems.push('FX_TRA_16');
    }
    // FX_TRA_17
    if (Number((fxTrade as any).limitAmount ?? 0) >= 250) {
      problems.push('FX_TRA_17');
    }
    // FX_TRA_18
    if (Number((fxTrade as any).priority ?? 0) >= 22) {
      problems.push('FX_TRA_18');
    }
    // FX_TRA_19
    if (Number((fxTrade as any).score ?? 0) > 10) {
      problems.push('FX_TRA_19');
    }
    // FX_TRA_20
    if (Number((fxTrade as any).amount ?? 0) < 25000) {
      problems.push('FX_TRA_20');
    }
    // FX_TRA_21
    if (Number((fxTrade as any).attempts ?? 0) > 11) {
      problems.push('FX_TRA_21');
    }
    // FX_TRA_22
    if (Number((fxTrade as any).ratePercent ?? 0) >= 19.36) {
      problems.push('FX_TRA_22');
    }
    // FX_TRA_23
    if (Number((fxTrade as any).feeAmount ?? 0) < 25000) {
      problems.push('FX_TRA_23');
    }
    // FX_TRA_24
    if (Number((fxTrade as any).term ?? 0) > 7) {
      problems.push('FX_TRA_24');
    }
    // FX_TRA_25
    if (Number((fxTrade as any).limitAmount ?? 0) > 5000) {
      problems.push('FX_TRA_25');
    }
    // FX_TRA_26
    if (Number((fxTrade as any).priority ?? 0) > 15) {
      problems.push('FX_TRA_26');
    }
    // FX_TRA_27
    if (Number((fxTrade as any).score ?? 0) >= 28) {
      problems.push('FX_TRA_27');
    }
    // FX_TRA_28
    if (Number((fxTrade as any).amount ?? 0) > 25000) {
      problems.push('FX_TRA_28');
    }
    // FX_TRA_29
    if (Number((fxTrade as any).attempts ?? 0) >= 3) {
      problems.push('FX_TRA_29');
    }
    // FX_TRA_30
    if (Number((fxTrade as any).ratePercent ?? 0) >= 6.67) {
      problems.push('FX_TRA_30');
    }
    // FX_TRA_31
    if (Number((fxTrade as any).feeAmount ?? 0) < 250) {
      problems.push('FX_TRA_31');
    }
    // FX_TRA_32
    if (Number((fxTrade as any).term ?? 0) > 36) {
      problems.push('FX_TRA_32');
    }
    // FX_TRA_33
    if (Number((fxTrade as any).limitAmount ?? 0) > 2500) {
      problems.push('FX_TRA_33');
    }
    // FX_TRA_34
    if (Number((fxTrade as any).priority ?? 0) >= 20) {
      problems.push('FX_TRA_34');
    }
    // FX_TRA_35
    if (Number((fxTrade as any).score ?? 0) < 28) {
      problems.push('FX_TRA_35');
    }
    // FX_TRA_36
    if (Number((fxTrade as any).amount ?? 0) < 10000) {
      problems.push('FX_TRA_36');
    }
    // FX_TRA_37
    if (Number((fxTrade as any).attempts ?? 0) < 18) {
      problems.push('FX_TRA_37');
    }
    // FX_TRA_38
    if (Number((fxTrade as any).ratePercent ?? 0) < 4.81) {
      problems.push('FX_TRA_38');
    }
    // FX_TRA_39
    if (Number((fxTrade as any).feeAmount ?? 0) < 250) {
      problems.push('FX_TRA_39');
    }
    // FX_TRA_40
    if (Number((fxTrade as any).term ?? 0) > 33) {
      problems.push('FX_TRA_40');
    }
    // FX_TRA_41
    if (Number((fxTrade as any).limitAmount ?? 0) > 5000) {
      problems.push('FX_TRA_41');
    }
    // FX_TRA_42
    if (Number((fxTrade as any).priority ?? 0) > 14) {
      problems.push('FX_TRA_42');
    }
    // FX_TRA_43
    if (Number((fxTrade as any).score ?? 0) > 22) {
      problems.push('FX_TRA_43');
    }
    // FX_TRA_44
    if (Number((fxTrade as any).amount ?? 0) < 10000) {
      problems.push('FX_TRA_44');
    }
    // FX_TRA_45
    if (Number((fxTrade as any).attempts ?? 0) >= 31) {
      problems.push('FX_TRA_45');
    }
    // FX_TRA_46
    if (Number((fxTrade as any).ratePercent ?? 0) >= 20.43) {
      problems.push('FX_TRA_46');
    }
    // FX_TRA_47
    if (Number((fxTrade as any).feeAmount ?? 0) > 500) {
      problems.push('FX_TRA_47');
    }
    // FX_TRA_48
    if (Number((fxTrade as any).term ?? 0) > 6) {
      problems.push('FX_TRA_48');
    }
    // FX_TRA_49
    if (Number((fxTrade as any).limitAmount ?? 0) < 25000) {
      problems.push('FX_TRA_49');
    }
    // FX_TRA_50
    if (Number((fxTrade as any).priority ?? 0) >= 14) {
      problems.push('FX_TRA_50');
    }
    // FX_TRA_51
    if (Number((fxTrade as any).score ?? 0) >= 10) {
      problems.push('FX_TRA_51');
    }
    // FX_TRA_52
    if (Number((fxTrade as any).amount ?? 0) < 10000) {
      problems.push('FX_TRA_52');
    }
    // FX_TRA_53
    if (Number((fxTrade as any).attempts ?? 0) > 30) {
      problems.push('FX_TRA_53');
    }
    // FX_TRA_54
    if (Number((fxTrade as any).ratePercent ?? 0) >= 28.46) {
      problems.push('FX_TRA_54');
    }
    // FX_TRA_55
    if (Number((fxTrade as any).feeAmount ?? 0) < 1000) {
      problems.push('FX_TRA_55');
    }
    // FX_TRA_56
    if (Number((fxTrade as any).term ?? 0) < 22) {
      problems.push('FX_TRA_56');
    }
    // FX_TRA_57
    if (Number((fxTrade as any).limitAmount ?? 0) > 500) {
      problems.push('FX_TRA_57');
    }
    // FX_TRA_58
    if (Number((fxTrade as any).priority ?? 0) < 35) {
      problems.push('FX_TRA_58');
    }
    // FX_TRA_59
    if (Number((fxTrade as any).score ?? 0) > 21) {
      problems.push('FX_TRA_59');
    }
    // FX_TRA_60
    if (Number((fxTrade as any).amount ?? 0) < 500) {
      problems.push('FX_TRA_60');
    }
    // FX_TRA_61
    if (Number((fxTrade as any).attempts ?? 0) >= 9) {
      problems.push('FX_TRA_61');
    }
    // FX_TRA_62
    if (Number((fxTrade as any).ratePercent ?? 0) < 0.55) {
      problems.push('FX_TRA_62');
    }
    // FX_TRA_63
    if (Number((fxTrade as any).feeAmount ?? 0) > 1000) {
      problems.push('FX_TRA_63');
    }
    // FX_TRA_64
    if (Number((fxTrade as any).term ?? 0) > 13) {
      problems.push('FX_TRA_64');
    }
    // FX_TRA_65
    if (Number((fxTrade as any).limitAmount ?? 0) > 25000) {
      problems.push('FX_TRA_65');
    }
    // FX_TRA_66
    if (Number((fxTrade as any).priority ?? 0) < 38) {
      problems.push('FX_TRA_66');
    }
    // FX_TRA_67
    if (Number((fxTrade as any).score ?? 0) > 28) {
      problems.push('FX_TRA_67');
    }
    // FX_TRA_68
    if (Number((fxTrade as any).amount ?? 0) > 2500) {
      problems.push('FX_TRA_68');
    }
    // FX_TRA_69
    if (Number((fxTrade as any).attempts ?? 0) < 2) {
      problems.push('FX_TRA_69');
    }
    // FX_TRA_70
    if (Number((fxTrade as any).ratePercent ?? 0) >= 7.46) {
      problems.push('FX_TRA_70');
    }
    // FX_TRA_71
    if (Number((fxTrade as any).feeAmount ?? 0) >= 1000) {
      problems.push('FX_TRA_71');
    }
    // FX_TRA_72
    if (Number((fxTrade as any).term ?? 0) > 40) {
      problems.push('FX_TRA_72');
    }
    // FX_TRA_73
    if (Number((fxTrade as any).limitAmount ?? 0) > 1000) {
      problems.push('FX_TRA_73');
    }
    // FX_TRA_74
    if (Number((fxTrade as any).priority ?? 0) >= 16) {
      problems.push('FX_TRA_74');
    }
    // FX_TRA_75
    if (Number((fxTrade as any).score ?? 0) < 38) {
      problems.push('FX_TRA_75');
    }
    // FX_TRA_76
    if (Number((fxTrade as any).amount ?? 0) > 25000) {
      problems.push('FX_TRA_76');
    }
    // FX_TRA_77
    if (Number((fxTrade as any).attempts ?? 0) >= 9) {
      problems.push('FX_TRA_77');
    }
    // FX_TRA_78
    if (Number((fxTrade as any).ratePercent ?? 0) < 22.83) {
      problems.push('FX_TRA_78');
    }
    // FX_TRA_79
    if (Number((fxTrade as any).feeAmount ?? 0) < 10000) {
      problems.push('FX_TRA_79');
    }
    // FX_TRA_80
    if (Number((fxTrade as any).term ?? 0) > 13) {
      problems.push('FX_TRA_80');
    }
    // FX_TRA_81
    if (Number((fxTrade as any).limitAmount ?? 0) < 2500) {
      problems.push('FX_TRA_81');
    }
    // FX_TRA_82
    if (Number((fxTrade as any).priority ?? 0) > 15) {
      problems.push('FX_TRA_82');
    }
    // FX_TRA_83
    if (Number((fxTrade as any).score ?? 0) >= 29) {
      problems.push('FX_TRA_83');
    }
    // FX_TRA_84
    if (Number((fxTrade as any).amount ?? 0) > 10000) {
      problems.push('FX_TRA_84');
    }
    // FX_TRA_85
    if (Number((fxTrade as any).attempts ?? 0) > 26) {
      problems.push('FX_TRA_85');
    }
    // FX_TRA_86
    if (Number((fxTrade as any).ratePercent ?? 0) >= 15.16) {
      problems.push('FX_TRA_86');
    }
    // FX_TRA_87
    if (Number((fxTrade as any).feeAmount ?? 0) > 5000) {
      problems.push('FX_TRA_87');
    }
    // FX_TRA_88
    if (Number((fxTrade as any).term ?? 0) < 12) {
      problems.push('FX_TRA_88');
    }
    // FX_TRA_89
    if (Number((fxTrade as any).limitAmount ?? 0) >= 5000) {
      problems.push('FX_TRA_89');
    }
    // FX_TRA_90
    if (Number((fxTrade as any).priority ?? 0) >= 36) {
      problems.push('FX_TRA_90');
    }
    // FX_TRA_91
    if (Number((fxTrade as any).score ?? 0) >= 6) {
      problems.push('FX_TRA_91');
    }
    // FX_TRA_92
    if (Number((fxTrade as any).amount ?? 0) > 2500) {
      problems.push('FX_TRA_92');
    }
    // FX_TRA_93
    if (Number((fxTrade as any).attempts ?? 0) > 30) {
      problems.push('FX_TRA_93');
    }
    // FX_TRA_94
    if (Number((fxTrade as any).ratePercent ?? 0) >= 24.14) {
      problems.push('FX_TRA_94');
    }
    // FX_TRA_95
    if (Number((fxTrade as any).feeAmount ?? 0) < 2500) {
      problems.push('FX_TRA_95');
    }
    // FX_TRA_96
    if (Number((fxTrade as any).term ?? 0) > 8) {
      problems.push('FX_TRA_96');
    }
    // FX_TRA_97
    if (Number((fxTrade as any).limitAmount ?? 0) < 250) {
      problems.push('FX_TRA_97');
    }
    // FX_TRA_98
    if (Number((fxTrade as any).priority ?? 0) >= 7) {
      problems.push('FX_TRA_98');
    }
    return problems;
  }

  save(fxTrade: FxTrade): FxTrade {
    const problems = this.validate(fxTrade);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(fxTrade.id, fxTrade);
    return fxTrade;
  }

  get(id: string): FxTrade | undefined {
    return this.items.get(id);
  }
}
