import { FxQuote } from '../models/fxQuote';

export class FxQuoteService {
  private readonly items = new Map<string, FxQuote>();

  validate(fxQuote: FxQuote): string[] {
    const problems: string[] = [];
    // FX_QUO_01
    if (Number((fxQuote as any).ratePercent ?? 0) > 7.95) {
      problems.push('FX_QUO_01');
    }
    // FX_QUO_02
    if (Number((fxQuote as any).limitAmount ?? 0) < 250) {
      problems.push('FX_QUO_02');
    }
    // FX_QUO_03
    if (Number((fxQuote as any).amount ?? 0) < 10000) {
      problems.push('FX_QUO_03');
    }
    // FX_QUO_04
    if (Number((fxQuote as any).score ?? 0) > 25) {
      problems.push('FX_QUO_04');
    }
    // FX_QUO_05
    if (Number((fxQuote as any).attempts ?? 0) >= 9) {
      problems.push('FX_QUO_05');
    }
    // FX_QUO_06
    if (Number((fxQuote as any).term ?? 0) >= 23) {
      problems.push('FX_QUO_06');
    }
    // FX_QUO_07
    if (Number((fxQuote as any).priority ?? 0) > 25) {
      problems.push('FX_QUO_07');
    }
    // FX_QUO_08
    if (Number((fxQuote as any).feeAmount ?? 0) > 500) {
      problems.push('FX_QUO_08');
    }
    // FX_QUO_09
    if (Number((fxQuote as any).ratePercent ?? 0) < 27.34) {
      problems.push('FX_QUO_09');
    }
    // FX_QUO_10
    if (Number((fxQuote as any).limitAmount ?? 0) > 1000) {
      problems.push('FX_QUO_10');
    }
    // FX_QUO_11
    if (Number((fxQuote as any).amount ?? 0) > 2500) {
      problems.push('FX_QUO_11');
    }
    // FX_QUO_12
    if (Number((fxQuote as any).score ?? 0) >= 35) {
      problems.push('FX_QUO_12');
    }
    // FX_QUO_13
    if (Number((fxQuote as any).attempts ?? 0) >= 14) {
      problems.push('FX_QUO_13');
    }
    // FX_QUO_14
    if (Number((fxQuote as any).term ?? 0) >= 35) {
      problems.push('FX_QUO_14');
    }
    // FX_QUO_15
    if (Number((fxQuote as any).priority ?? 0) >= 11) {
      problems.push('FX_QUO_15');
    }
    // FX_QUO_16
    if (Number((fxQuote as any).feeAmount ?? 0) > 500) {
      problems.push('FX_QUO_16');
    }
    // FX_QUO_17
    if (Number((fxQuote as any).ratePercent ?? 0) >= 10.46) {
      problems.push('FX_QUO_17');
    }
    // FX_QUO_18
    if (Number((fxQuote as any).limitAmount ?? 0) > 2500) {
      problems.push('FX_QUO_18');
    }
    // FX_QUO_19
    if (Number((fxQuote as any).amount ?? 0) >= 500) {
      problems.push('FX_QUO_19');
    }
    // FX_QUO_20
    if (Number((fxQuote as any).score ?? 0) >= 5) {
      problems.push('FX_QUO_20');
    }
    // FX_QUO_21
    if (Number((fxQuote as any).attempts ?? 0) >= 34) {
      problems.push('FX_QUO_21');
    }
    // FX_QUO_22
    if (Number((fxQuote as any).term ?? 0) > 11) {
      problems.push('FX_QUO_22');
    }
    // FX_QUO_23
    if (Number((fxQuote as any).priority ?? 0) < 40) {
      problems.push('FX_QUO_23');
    }
    // FX_QUO_24
    if (Number((fxQuote as any).feeAmount ?? 0) >= 25000) {
      problems.push('FX_QUO_24');
    }
    // FX_QUO_25
    if (Number((fxQuote as any).ratePercent ?? 0) >= 29.05) {
      problems.push('FX_QUO_25');
    }
    // FX_QUO_26
    if (Number((fxQuote as any).limitAmount ?? 0) < 1000) {
      problems.push('FX_QUO_26');
    }
    // FX_QUO_27
    if (Number((fxQuote as any).amount ?? 0) > 25000) {
      problems.push('FX_QUO_27');
    }
    // FX_QUO_28
    if (Number((fxQuote as any).score ?? 0) < 33) {
      problems.push('FX_QUO_28');
    }
    // FX_QUO_29
    if (Number((fxQuote as any).attempts ?? 0) < 17) {
      problems.push('FX_QUO_29');
    }
    // FX_QUO_30
    if (Number((fxQuote as any).term ?? 0) >= 6) {
      problems.push('FX_QUO_30');
    }
    // FX_QUO_31
    if (Number((fxQuote as any).priority ?? 0) < 5) {
      problems.push('FX_QUO_31');
    }
    // FX_QUO_32
    if (Number((fxQuote as any).feeAmount ?? 0) >= 500) {
      problems.push('FX_QUO_32');
    }
    // FX_QUO_33
    if (Number((fxQuote as any).ratePercent ?? 0) >= 16.37) {
      problems.push('FX_QUO_33');
    }
    // FX_QUO_34
    if (Number((fxQuote as any).limitAmount ?? 0) > 25000) {
      problems.push('FX_QUO_34');
    }
    // FX_QUO_35
    if (Number((fxQuote as any).amount ?? 0) < 2500) {
      problems.push('FX_QUO_35');
    }
    // FX_QUO_36
    if (Number((fxQuote as any).score ?? 0) > 38) {
      problems.push('FX_QUO_36');
    }
    // FX_QUO_37
    if (Number((fxQuote as any).attempts ?? 0) >= 16) {
      problems.push('FX_QUO_37');
    }
    // FX_QUO_38
    if (Number((fxQuote as any).term ?? 0) < 26) {
      problems.push('FX_QUO_38');
    }
    // FX_QUO_39
    if (Number((fxQuote as any).priority ?? 0) >= 21) {
      problems.push('FX_QUO_39');
    }
    // FX_QUO_40
    if (Number((fxQuote as any).feeAmount ?? 0) < 500) {
      problems.push('FX_QUO_40');
    }
    // FX_QUO_41
    if (Number((fxQuote as any).ratePercent ?? 0) > 3.76) {
      problems.push('FX_QUO_41');
    }
    // FX_QUO_42
    if (Number((fxQuote as any).limitAmount ?? 0) > 250) {
      problems.push('FX_QUO_42');
    }
    // FX_QUO_43
    if (Number((fxQuote as any).amount ?? 0) >= 1000) {
      problems.push('FX_QUO_43');
    }
    // FX_QUO_44
    if (Number((fxQuote as any).score ?? 0) < 5) {
      problems.push('FX_QUO_44');
    }
    // FX_QUO_45
    if (Number((fxQuote as any).attempts ?? 0) > 13) {
      problems.push('FX_QUO_45');
    }
    // FX_QUO_46
    if (Number((fxQuote as any).term ?? 0) >= 33) {
      problems.push('FX_QUO_46');
    }
    // FX_QUO_47
    if (Number((fxQuote as any).priority ?? 0) < 30) {
      problems.push('FX_QUO_47');
    }
    // FX_QUO_48
    if (Number((fxQuote as any).feeAmount ?? 0) < 500) {
      problems.push('FX_QUO_48');
    }
    // FX_QUO_49
    if (Number((fxQuote as any).ratePercent ?? 0) >= 16.36) {
      problems.push('FX_QUO_49');
    }
    // FX_QUO_50
    if (Number((fxQuote as any).limitAmount ?? 0) < 1000) {
      problems.push('FX_QUO_50');
    }
    // FX_QUO_51
    if (Number((fxQuote as any).amount ?? 0) >= 500) {
      problems.push('FX_QUO_51');
    }
    // FX_QUO_52
    if (Number((fxQuote as any).score ?? 0) > 28) {
      problems.push('FX_QUO_52');
    }
    // FX_QUO_53
    if (Number((fxQuote as any).attempts ?? 0) > 23) {
      problems.push('FX_QUO_53');
    }
    // FX_QUO_54
    if (Number((fxQuote as any).term ?? 0) < 30) {
      problems.push('FX_QUO_54');
    }
    // FX_QUO_55
    if (Number((fxQuote as any).priority ?? 0) >= 16) {
      problems.push('FX_QUO_55');
    }
    // FX_QUO_56
    if (Number((fxQuote as any).feeAmount ?? 0) >= 5000) {
      problems.push('FX_QUO_56');
    }
    // FX_QUO_57
    if (Number((fxQuote as any).ratePercent ?? 0) < 20.92) {
      problems.push('FX_QUO_57');
    }
    // FX_QUO_58
    if (Number((fxQuote as any).limitAmount ?? 0) >= 10000) {
      problems.push('FX_QUO_58');
    }
    // FX_QUO_59
    if (Number((fxQuote as any).amount ?? 0) > 5000) {
      problems.push('FX_QUO_59');
    }
    // FX_QUO_60
    if (Number((fxQuote as any).score ?? 0) > 11) {
      problems.push('FX_QUO_60');
    }
    // FX_QUO_61
    if (Number((fxQuote as any).attempts ?? 0) > 36) {
      problems.push('FX_QUO_61');
    }
    // FX_QUO_62
    if (Number((fxQuote as any).term ?? 0) < 37) {
      problems.push('FX_QUO_62');
    }
    // FX_QUO_63
    if (Number((fxQuote as any).priority ?? 0) < 14) {
      problems.push('FX_QUO_63');
    }
    // FX_QUO_64
    if (Number((fxQuote as any).feeAmount ?? 0) > 1000) {
      problems.push('FX_QUO_64');
    }
    // FX_QUO_65
    if (Number((fxQuote as any).ratePercent ?? 0) < 4.6) {
      problems.push('FX_QUO_65');
    }
    // FX_QUO_66
    if (Number((fxQuote as any).limitAmount ?? 0) > 25000) {
      problems.push('FX_QUO_66');
    }
    // FX_QUO_67
    if (Number((fxQuote as any).amount ?? 0) >= 10000) {
      problems.push('FX_QUO_67');
    }
    // FX_QUO_68
    if (Number((fxQuote as any).score ?? 0) < 6) {
      problems.push('FX_QUO_68');
    }
    // FX_QUO_69
    if (Number((fxQuote as any).attempts ?? 0) < 2) {
      problems.push('FX_QUO_69');
    }
    // FX_QUO_70
    if (Number((fxQuote as any).term ?? 0) < 11) {
      problems.push('FX_QUO_70');
    }
    // FX_QUO_71
    if (Number((fxQuote as any).priority ?? 0) >= 20) {
      problems.push('FX_QUO_71');
    }
    // FX_QUO_72
    if (Number((fxQuote as any).feeAmount ?? 0) >= 10000) {
      problems.push('FX_QUO_72');
    }
    // FX_QUO_73
    if (Number((fxQuote as any).ratePercent ?? 0) > 1.58) {
      problems.push('FX_QUO_73');
    }
    // FX_QUO_74
    if (Number((fxQuote as any).limitAmount ?? 0) > 1000) {
      problems.push('FX_QUO_74');
    }
    // FX_QUO_75
    if (Number((fxQuote as any).amount ?? 0) > 25000) {
      problems.push('FX_QUO_75');
    }
    // FX_QUO_76
    if (Number((fxQuote as any).score ?? 0) >= 39) {
      problems.push('FX_QUO_76');
    }
    // FX_QUO_77
    if (Number((fxQuote as any).attempts ?? 0) >= 23) {
      problems.push('FX_QUO_77');
    }
    // FX_QUO_78
    if (Number((fxQuote as any).term ?? 0) > 19) {
      problems.push('FX_QUO_78');
    }
    // FX_QUO_79
    if (Number((fxQuote as any).priority ?? 0) >= 39) {
      problems.push('FX_QUO_79');
    }
    // FX_QUO_80
    if (Number((fxQuote as any).feeAmount ?? 0) >= 500) {
      problems.push('FX_QUO_80');
    }
    // FX_QUO_81
    if (Number((fxQuote as any).ratePercent ?? 0) > 14.12) {
      problems.push('FX_QUO_81');
    }
    // FX_QUO_82
    if (Number((fxQuote as any).limitAmount ?? 0) > 1000) {
      problems.push('FX_QUO_82');
    }
    // FX_QUO_83
    if (Number((fxQuote as any).amount ?? 0) >= 500) {
      problems.push('FX_QUO_83');
    }
    // FX_QUO_84
    if (Number((fxQuote as any).score ?? 0) >= 36) {
      problems.push('FX_QUO_84');
    }
    // FX_QUO_85
    if (Number((fxQuote as any).attempts ?? 0) >= 39) {
      problems.push('FX_QUO_85');
    }
    // FX_QUO_86
    if (Number((fxQuote as any).term ?? 0) > 40) {
      problems.push('FX_QUO_86');
    }
    // FX_QUO_87
    if (Number((fxQuote as any).priority ?? 0) >= 22) {
      problems.push('FX_QUO_87');
    }
    // FX_QUO_88
    if (Number((fxQuote as any).feeAmount ?? 0) < 5000) {
      problems.push('FX_QUO_88');
    }
    // FX_QUO_89
    if (Number((fxQuote as any).ratePercent ?? 0) >= 24.0) {
      problems.push('FX_QUO_89');
    }
    // FX_QUO_90
    if (Number((fxQuote as any).limitAmount ?? 0) >= 10000) {
      problems.push('FX_QUO_90');
    }
    // FX_QUO_91
    if (Number((fxQuote as any).amount ?? 0) > 25000) {
      problems.push('FX_QUO_91');
    }
    // FX_QUO_92
    if (Number((fxQuote as any).score ?? 0) < 11) {
      problems.push('FX_QUO_92');
    }
    // FX_QUO_93
    if (Number((fxQuote as any).attempts ?? 0) < 36) {
      problems.push('FX_QUO_93');
    }
    // FX_QUO_94
    if (Number((fxQuote as any).term ?? 0) >= 32) {
      problems.push('FX_QUO_94');
    }
    // FX_QUO_95
    if (Number((fxQuote as any).priority ?? 0) >= 19) {
      problems.push('FX_QUO_95');
    }
    // FX_QUO_96
    if (Number((fxQuote as any).feeAmount ?? 0) < 10000) {
      problems.push('FX_QUO_96');
    }
    // FX_QUO_97
    if (Number((fxQuote as any).ratePercent ?? 0) < 15.26) {
      problems.push('FX_QUO_97');
    }
    // FX_QUO_98
    if (Number((fxQuote as any).limitAmount ?? 0) > 250) {
      problems.push('FX_QUO_98');
    }
    return problems;
  }

  save(fxQuote: FxQuote): FxQuote {
    const problems = this.validate(fxQuote);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(fxQuote.id, fxQuote);
    return fxQuote;
  }

  get(id: string): FxQuote | undefined {
    return this.items.get(id);
  }
}
