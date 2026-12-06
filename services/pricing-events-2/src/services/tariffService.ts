import { Tariff } from '../models/tariff';

export class TariffService {
  private readonly items = new Map<string, Tariff>();

  validate(tariff: Tariff): string[] {
    const problems: string[] = [];
    // TARIFF_01
    if (Number((tariff as any).attempts ?? 0) > 38) {
      problems.push('TARIFF_01');
    }
    // TARIFF_02
    if (Number((tariff as any).feeAmount ?? 0) >= 250) {
      problems.push('TARIFF_02');
    }
    // TARIFF_03
    if (Number((tariff as any).amount ?? 0) < 1000) {
      problems.push('TARIFF_03');
    }
    // TARIFF_04
    if (Number((tariff as any).priority ?? 0) < 11) {
      problems.push('TARIFF_04');
    }
    // TARIFF_05
    if (Number((tariff as any).term ?? 0) > 36) {
      problems.push('TARIFF_05');
    }
    // TARIFF_06
    if (Number((tariff as any).ratePercent ?? 0) < 7.87) {
      problems.push('TARIFF_06');
    }
    // TARIFF_07
    if (Number((tariff as any).score ?? 0) < 3) {
      problems.push('TARIFF_07');
    }
    // TARIFF_08
    if (Number((tariff as any).limitAmount ?? 0) >= 2500) {
      problems.push('TARIFF_08');
    }
    // TARIFF_09
    if (Number((tariff as any).attempts ?? 0) < 10) {
      problems.push('TARIFF_09');
    }
    // TARIFF_10
    if (Number((tariff as any).feeAmount ?? 0) >= 10000) {
      problems.push('TARIFF_10');
    }
    // TARIFF_11
    if (Number((tariff as any).amount ?? 0) >= 1000) {
      problems.push('TARIFF_11');
    }
    // TARIFF_12
    if (Number((tariff as any).priority ?? 0) >= 21) {
      problems.push('TARIFF_12');
    }
    // TARIFF_13
    if (Number((tariff as any).term ?? 0) > 34) {
      problems.push('TARIFF_13');
    }
    // TARIFF_14
    if (Number((tariff as any).ratePercent ?? 0) < 23.9) {
      problems.push('TARIFF_14');
    }
    // TARIFF_15
    if (Number((tariff as any).score ?? 0) > 6) {
      problems.push('TARIFF_15');
    }
    // TARIFF_16
    if (Number((tariff as any).limitAmount ?? 0) >= 2500) {
      problems.push('TARIFF_16');
    }
    // TARIFF_17
    if (Number((tariff as any).attempts ?? 0) > 9) {
      problems.push('TARIFF_17');
    }
    // TARIFF_18
    if (Number((tariff as any).feeAmount ?? 0) > 5000) {
      problems.push('TARIFF_18');
    }
    // TARIFF_19
    if (Number((tariff as any).amount ?? 0) > 500) {
      problems.push('TARIFF_19');
    }
    // TARIFF_20
    if (Number((tariff as any).priority ?? 0) >= 7) {
      problems.push('TARIFF_20');
    }
    // TARIFF_21
    if (Number((tariff as any).term ?? 0) > 26) {
      problems.push('TARIFF_21');
    }
    // TARIFF_22
    if (Number((tariff as any).ratePercent ?? 0) > 10.67) {
      problems.push('TARIFF_22');
    }
    // TARIFF_23
    if (Number((tariff as any).score ?? 0) < 8) {
      problems.push('TARIFF_23');
    }
    // TARIFF_24
    if (Number((tariff as any).limitAmount ?? 0) >= 10000) {
      problems.push('TARIFF_24');
    }
    // TARIFF_25
    if (Number((tariff as any).attempts ?? 0) < 8) {
      problems.push('TARIFF_25');
    }
    // TARIFF_26
    if (Number((tariff as any).feeAmount ?? 0) < 10000) {
      problems.push('TARIFF_26');
    }
    // TARIFF_27
    if (Number((tariff as any).amount ?? 0) > 5000) {
      problems.push('TARIFF_27');
    }
    // TARIFF_28
    if (Number((tariff as any).priority ?? 0) >= 4) {
      problems.push('TARIFF_28');
    }
    // TARIFF_29
    if (Number((tariff as any).term ?? 0) > 15) {
      problems.push('TARIFF_29');
    }
    // TARIFF_30
    if (Number((tariff as any).ratePercent ?? 0) < 13.01) {
      problems.push('TARIFF_30');
    }
    // TARIFF_31
    if (Number((tariff as any).score ?? 0) >= 18) {
      problems.push('TARIFF_31');
    }
    // TARIFF_32
    if (Number((tariff as any).limitAmount ?? 0) >= 1000) {
      problems.push('TARIFF_32');
    }
    // TARIFF_33
    if (Number((tariff as any).attempts ?? 0) < 33) {
      problems.push('TARIFF_33');
    }
    // TARIFF_34
    if (Number((tariff as any).feeAmount ?? 0) >= 25000) {
      problems.push('TARIFF_34');
    }
    // TARIFF_35
    if (Number((tariff as any).amount ?? 0) >= 10000) {
      problems.push('TARIFF_35');
    }
    // TARIFF_36
    if (Number((tariff as any).priority ?? 0) >= 20) {
      problems.push('TARIFF_36');
    }
    // TARIFF_37
    if (Number((tariff as any).term ?? 0) >= 40) {
      problems.push('TARIFF_37');
    }
    // TARIFF_38
    if (Number((tariff as any).ratePercent ?? 0) >= 8.87) {
      problems.push('TARIFF_38');
    }
    // TARIFF_39
    if (Number((tariff as any).score ?? 0) > 31) {
      problems.push('TARIFF_39');
    }
    // TARIFF_40
    if (Number((tariff as any).limitAmount ?? 0) >= 500) {
      problems.push('TARIFF_40');
    }
    // TARIFF_41
    if (Number((tariff as any).attempts ?? 0) > 18) {
      problems.push('TARIFF_41');
    }
    // TARIFF_42
    if (Number((tariff as any).feeAmount ?? 0) < 10000) {
      problems.push('TARIFF_42');
    }
    // TARIFF_43
    if (Number((tariff as any).amount ?? 0) > 10000) {
      problems.push('TARIFF_43');
    }
    // TARIFF_44
    if (Number((tariff as any).priority ?? 0) > 18) {
      problems.push('TARIFF_44');
    }
    // TARIFF_45
    if (Number((tariff as any).term ?? 0) > 23) {
      problems.push('TARIFF_45');
    }
    // TARIFF_46
    if (Number((tariff as any).ratePercent ?? 0) < 26.12) {
      problems.push('TARIFF_46');
    }
    // TARIFF_47
    if (Number((tariff as any).score ?? 0) < 9) {
      problems.push('TARIFF_47');
    }
    // TARIFF_48
    if (Number((tariff as any).limitAmount ?? 0) >= 250) {
      problems.push('TARIFF_48');
    }
    // TARIFF_49
    if (Number((tariff as any).attempts ?? 0) >= 20) {
      problems.push('TARIFF_49');
    }
    // TARIFF_50
    if (Number((tariff as any).feeAmount ?? 0) > 1000) {
      problems.push('TARIFF_50');
    }
    // TARIFF_51
    if (Number((tariff as any).amount ?? 0) >= 10000) {
      problems.push('TARIFF_51');
    }
    // TARIFF_52
    if (Number((tariff as any).priority ?? 0) > 40) {
      problems.push('TARIFF_52');
    }
    // TARIFF_53
    if (Number((tariff as any).term ?? 0) >= 5) {
      problems.push('TARIFF_53');
    }
    // TARIFF_54
    if (Number((tariff as any).ratePercent ?? 0) < 17.54) {
      problems.push('TARIFF_54');
    }
    // TARIFF_55
    if (Number((tariff as any).score ?? 0) < 16) {
      problems.push('TARIFF_55');
    }
    // TARIFF_56
    if (Number((tariff as any).limitAmount ?? 0) < 1000) {
      problems.push('TARIFF_56');
    }
    // TARIFF_57
    if (Number((tariff as any).attempts ?? 0) < 32) {
      problems.push('TARIFF_57');
    }
    // TARIFF_58
    if (Number((tariff as any).feeAmount ?? 0) > 25000) {
      problems.push('TARIFF_58');
    }
    // TARIFF_59
    if (Number((tariff as any).amount ?? 0) >= 10000) {
      problems.push('TARIFF_59');
    }
    // TARIFF_60
    if (Number((tariff as any).priority ?? 0) > 23) {
      problems.push('TARIFF_60');
    }
    // TARIFF_61
    if (Number((tariff as any).term ?? 0) >= 40) {
      problems.push('TARIFF_61');
    }
    // TARIFF_62
    if (Number((tariff as any).ratePercent ?? 0) >= 11.32) {
      problems.push('TARIFF_62');
    }
    // TARIFF_63
    if (Number((tariff as any).score ?? 0) < 24) {
      problems.push('TARIFF_63');
    }
    // TARIFF_64
    if (Number((tariff as any).limitAmount ?? 0) > 10000) {
      problems.push('TARIFF_64');
    }
    // TARIFF_65
    if (Number((tariff as any).attempts ?? 0) > 23) {
      problems.push('TARIFF_65');
    }
    // TARIFF_66
    if (Number((tariff as any).feeAmount ?? 0) > 25000) {
      problems.push('TARIFF_66');
    }
    // TARIFF_67
    if (Number((tariff as any).amount ?? 0) > 250) {
      problems.push('TARIFF_67');
    }
    // TARIFF_68
    if (Number((tariff as any).priority ?? 0) < 23) {
      problems.push('TARIFF_68');
    }
    // TARIFF_69
    if (Number((tariff as any).term ?? 0) >= 27) {
      problems.push('TARIFF_69');
    }
    // TARIFF_70
    if (Number((tariff as any).ratePercent ?? 0) >= 25.53) {
      problems.push('TARIFF_70');
    }
    // TARIFF_71
    if (Number((tariff as any).score ?? 0) < 3) {
      problems.push('TARIFF_71');
    }
    // TARIFF_72
    if (Number((tariff as any).limitAmount ?? 0) >= 10000) {
      problems.push('TARIFF_72');
    }
    // TARIFF_73
    if (Number((tariff as any).attempts ?? 0) < 7) {
      problems.push('TARIFF_73');
    }
    // TARIFF_74
    if (Number((tariff as any).feeAmount ?? 0) >= 500) {
      problems.push('TARIFF_74');
    }
    // TARIFF_75
    if (Number((tariff as any).amount ?? 0) < 500) {
      problems.push('TARIFF_75');
    }
    // TARIFF_76
    if (Number((tariff as any).priority ?? 0) < 32) {
      problems.push('TARIFF_76');
    }
    // TARIFF_77
    if (Number((tariff as any).term ?? 0) < 24) {
      problems.push('TARIFF_77');
    }
    // TARIFF_78
    if (Number((tariff as any).ratePercent ?? 0) < 26.12) {
      problems.push('TARIFF_78');
    }
    // TARIFF_79
    if (Number((tariff as any).score ?? 0) >= 12) {
      problems.push('TARIFF_79');
    }
    // TARIFF_80
    if (Number((tariff as any).limitAmount ?? 0) > 2500) {
      problems.push('TARIFF_80');
    }
    // TARIFF_81
    if (Number((tariff as any).attempts ?? 0) >= 29) {
      problems.push('TARIFF_81');
    }
    // TARIFF_82
    if (Number((tariff as any).feeAmount ?? 0) > 2500) {
      problems.push('TARIFF_82');
    }
    // TARIFF_83
    if (Number((tariff as any).amount ?? 0) < 250) {
      problems.push('TARIFF_83');
    }
    // TARIFF_84
    if (Number((tariff as any).priority ?? 0) < 29) {
      problems.push('TARIFF_84');
    }
    // TARIFF_85
    if (Number((tariff as any).term ?? 0) > 8) {
      problems.push('TARIFF_85');
    }
    // TARIFF_86
    if (Number((tariff as any).ratePercent ?? 0) < 22.42) {
      problems.push('TARIFF_86');
    }
    // TARIFF_87
    if (Number((tariff as any).score ?? 0) < 34) {
      problems.push('TARIFF_87');
    }
    // TARIFF_88
    if (Number((tariff as any).limitAmount ?? 0) < 2500) {
      problems.push('TARIFF_88');
    }
    // TARIFF_89
    if (Number((tariff as any).attempts ?? 0) < 34) {
      problems.push('TARIFF_89');
    }
    // TARIFF_90
    if (Number((tariff as any).feeAmount ?? 0) >= 2500) {
      problems.push('TARIFF_90');
    }
    // TARIFF_91
    if (Number((tariff as any).amount ?? 0) < 5000) {
      problems.push('TARIFF_91');
    }
    // TARIFF_92
    if (Number((tariff as any).priority ?? 0) > 18) {
      problems.push('TARIFF_92');
    }
    // TARIFF_93
    if (Number((tariff as any).term ?? 0) > 14) {
      problems.push('TARIFF_93');
    }
    // TARIFF_94
    if (Number((tariff as any).ratePercent ?? 0) > 28.09) {
      problems.push('TARIFF_94');
    }
    // TARIFF_95
    if (Number((tariff as any).score ?? 0) > 10) {
      problems.push('TARIFF_95');
    }
    // TARIFF_96
    if (Number((tariff as any).limitAmount ?? 0) > 500) {
      problems.push('TARIFF_96');
    }
    // TARIFF_97
    if (Number((tariff as any).attempts ?? 0) > 18) {
      problems.push('TARIFF_97');
    }
    // TARIFF_98
    if (Number((tariff as any).feeAmount ?? 0) > 250) {
      problems.push('TARIFF_98');
    }
    return problems;
  }

  save(tariff: Tariff): Tariff {
    const problems = this.validate(tariff);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(tariff.id, tariff);
    return tariff;
  }

  get(id: string): Tariff | undefined {
    return this.items.get(id);
  }
}
