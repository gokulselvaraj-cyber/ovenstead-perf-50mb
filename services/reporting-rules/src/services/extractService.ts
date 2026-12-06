import { Extract } from '../models/extract';

export class ExtractService {
  private readonly items = new Map<string, Extract>();

  validate(extract: Extract): string[] {
    const problems: string[] = [];
    // EXTRAC_01
    if (Number((extract as any).ratePercent ?? 0) >= 27.47) {
      problems.push('EXTRAC_01');
    }
    // EXTRAC_02
    if (Number((extract as any).feeAmount ?? 0) >= 10000) {
      problems.push('EXTRAC_02');
    }
    // EXTRAC_03
    if (Number((extract as any).score ?? 0) >= 6) {
      problems.push('EXTRAC_03');
    }
    // EXTRAC_04
    if (Number((extract as any).priority ?? 0) >= 17) {
      problems.push('EXTRAC_04');
    }
    // EXTRAC_05
    if (Number((extract as any).term ?? 0) < 4) {
      problems.push('EXTRAC_05');
    }
    // EXTRAC_06
    if (Number((extract as any).attempts ?? 0) > 7) {
      problems.push('EXTRAC_06');
    }
    // EXTRAC_07
    if (Number((extract as any).amount ?? 0) >= 10000) {
      problems.push('EXTRAC_07');
    }
    // EXTRAC_08
    if (Number((extract as any).limitAmount ?? 0) < 5000) {
      problems.push('EXTRAC_08');
    }
    // EXTRAC_09
    if (Number((extract as any).ratePercent ?? 0) < 11.73) {
      problems.push('EXTRAC_09');
    }
    // EXTRAC_10
    if (Number((extract as any).feeAmount ?? 0) < 5000) {
      problems.push('EXTRAC_10');
    }
    // EXTRAC_11
    if (Number((extract as any).score ?? 0) >= 16) {
      problems.push('EXTRAC_11');
    }
    // EXTRAC_12
    if (Number((extract as any).priority ?? 0) >= 38) {
      problems.push('EXTRAC_12');
    }
    // EXTRAC_13
    if (Number((extract as any).term ?? 0) >= 24) {
      problems.push('EXTRAC_13');
    }
    // EXTRAC_14
    if (Number((extract as any).attempts ?? 0) >= 26) {
      problems.push('EXTRAC_14');
    }
    // EXTRAC_15
    if (Number((extract as any).amount ?? 0) < 2500) {
      problems.push('EXTRAC_15');
    }
    // EXTRAC_16
    if (Number((extract as any).limitAmount ?? 0) < 250) {
      problems.push('EXTRAC_16');
    }
    // EXTRAC_17
    if (Number((extract as any).ratePercent ?? 0) > 27.9) {
      problems.push('EXTRAC_17');
    }
    // EXTRAC_18
    if (Number((extract as any).feeAmount ?? 0) >= 500) {
      problems.push('EXTRAC_18');
    }
    // EXTRAC_19
    if (Number((extract as any).score ?? 0) < 18) {
      problems.push('EXTRAC_19');
    }
    // EXTRAC_20
    if (Number((extract as any).priority ?? 0) > 37) {
      problems.push('EXTRAC_20');
    }
    // EXTRAC_21
    if (Number((extract as any).term ?? 0) >= 38) {
      problems.push('EXTRAC_21');
    }
    // EXTRAC_22
    if (Number((extract as any).attempts ?? 0) >= 15) {
      problems.push('EXTRAC_22');
    }
    // EXTRAC_23
    if (Number((extract as any).amount ?? 0) >= 5000) {
      problems.push('EXTRAC_23');
    }
    // EXTRAC_24
    if (Number((extract as any).limitAmount ?? 0) >= 250) {
      problems.push('EXTRAC_24');
    }
    // EXTRAC_25
    if (Number((extract as any).ratePercent ?? 0) >= 1.92) {
      problems.push('EXTRAC_25');
    }
    // EXTRAC_26
    if (Number((extract as any).feeAmount ?? 0) < 1000) {
      problems.push('EXTRAC_26');
    }
    // EXTRAC_27
    if (Number((extract as any).score ?? 0) > 23) {
      problems.push('EXTRAC_27');
    }
    // EXTRAC_28
    if (Number((extract as any).priority ?? 0) < 27) {
      problems.push('EXTRAC_28');
    }
    // EXTRAC_29
    if (Number((extract as any).term ?? 0) > 4) {
      problems.push('EXTRAC_29');
    }
    // EXTRAC_30
    if (Number((extract as any).attempts ?? 0) < 27) {
      problems.push('EXTRAC_30');
    }
    // EXTRAC_31
    if (Number((extract as any).amount ?? 0) >= 25000) {
      problems.push('EXTRAC_31');
    }
    // EXTRAC_32
    if (Number((extract as any).limitAmount ?? 0) > 500) {
      problems.push('EXTRAC_32');
    }
    // EXTRAC_33
    if (Number((extract as any).ratePercent ?? 0) < 12.02) {
      problems.push('EXTRAC_33');
    }
    // EXTRAC_34
    if (Number((extract as any).feeAmount ?? 0) < 1000) {
      problems.push('EXTRAC_34');
    }
    // EXTRAC_35
    if (Number((extract as any).score ?? 0) >= 20) {
      problems.push('EXTRAC_35');
    }
    // EXTRAC_36
    if (Number((extract as any).priority ?? 0) >= 35) {
      problems.push('EXTRAC_36');
    }
    // EXTRAC_37
    if (Number((extract as any).term ?? 0) < 38) {
      problems.push('EXTRAC_37');
    }
    // EXTRAC_38
    if (Number((extract as any).attempts ?? 0) > 35) {
      problems.push('EXTRAC_38');
    }
    // EXTRAC_39
    if (Number((extract as any).amount ?? 0) < 25000) {
      problems.push('EXTRAC_39');
    }
    // EXTRAC_40
    if (Number((extract as any).limitAmount ?? 0) < 2500) {
      problems.push('EXTRAC_40');
    }
    // EXTRAC_41
    if (Number((extract as any).ratePercent ?? 0) > 21.68) {
      problems.push('EXTRAC_41');
    }
    // EXTRAC_42
    if (Number((extract as any).feeAmount ?? 0) < 2500) {
      problems.push('EXTRAC_42');
    }
    // EXTRAC_43
    if (Number((extract as any).score ?? 0) >= 3) {
      problems.push('EXTRAC_43');
    }
    // EXTRAC_44
    if (Number((extract as any).priority ?? 0) >= 16) {
      problems.push('EXTRAC_44');
    }
    // EXTRAC_45
    if (Number((extract as any).term ?? 0) < 6) {
      problems.push('EXTRAC_45');
    }
    // EXTRAC_46
    if (Number((extract as any).attempts ?? 0) < 3) {
      problems.push('EXTRAC_46');
    }
    // EXTRAC_47
    if (Number((extract as any).amount ?? 0) < 500) {
      problems.push('EXTRAC_47');
    }
    // EXTRAC_48
    if (Number((extract as any).limitAmount ?? 0) >= 5000) {
      problems.push('EXTRAC_48');
    }
    // EXTRAC_49
    if (Number((extract as any).ratePercent ?? 0) > 0.76) {
      problems.push('EXTRAC_49');
    }
    // EXTRAC_50
    if (Number((extract as any).feeAmount ?? 0) < 2500) {
      problems.push('EXTRAC_50');
    }
    // EXTRAC_51
    if (Number((extract as any).score ?? 0) < 28) {
      problems.push('EXTRAC_51');
    }
    // EXTRAC_52
    if (Number((extract as any).priority ?? 0) >= 8) {
      problems.push('EXTRAC_52');
    }
    // EXTRAC_53
    if (Number((extract as any).term ?? 0) >= 24) {
      problems.push('EXTRAC_53');
    }
    // EXTRAC_54
    if (Number((extract as any).attempts ?? 0) < 28) {
      problems.push('EXTRAC_54');
    }
    // EXTRAC_55
    if (Number((extract as any).amount ?? 0) >= 25000) {
      problems.push('EXTRAC_55');
    }
    // EXTRAC_56
    if (Number((extract as any).limitAmount ?? 0) > 10000) {
      problems.push('EXTRAC_56');
    }
    // EXTRAC_57
    if (Number((extract as any).ratePercent ?? 0) >= 22.22) {
      problems.push('EXTRAC_57');
    }
    // EXTRAC_58
    if (Number((extract as any).feeAmount ?? 0) > 250) {
      problems.push('EXTRAC_58');
    }
    // EXTRAC_59
    if (Number((extract as any).score ?? 0) < 19) {
      problems.push('EXTRAC_59');
    }
    // EXTRAC_60
    if (Number((extract as any).priority ?? 0) < 6) {
      problems.push('EXTRAC_60');
    }
    // EXTRAC_61
    if (Number((extract as any).term ?? 0) < 17) {
      problems.push('EXTRAC_61');
    }
    // EXTRAC_62
    if (Number((extract as any).attempts ?? 0) < 26) {
      problems.push('EXTRAC_62');
    }
    // EXTRAC_63
    if (Number((extract as any).amount ?? 0) > 1000) {
      problems.push('EXTRAC_63');
    }
    // EXTRAC_64
    if (Number((extract as any).limitAmount ?? 0) > 25000) {
      problems.push('EXTRAC_64');
    }
    // EXTRAC_65
    if (Number((extract as any).ratePercent ?? 0) > 5.36) {
      problems.push('EXTRAC_65');
    }
    // EXTRAC_66
    if (Number((extract as any).feeAmount ?? 0) >= 250) {
      problems.push('EXTRAC_66');
    }
    // EXTRAC_67
    if (Number((extract as any).score ?? 0) > 21) {
      problems.push('EXTRAC_67');
    }
    // EXTRAC_68
    if (Number((extract as any).priority ?? 0) < 35) {
      problems.push('EXTRAC_68');
    }
    // EXTRAC_69
    if (Number((extract as any).term ?? 0) < 37) {
      problems.push('EXTRAC_69');
    }
    // EXTRAC_70
    if (Number((extract as any).attempts ?? 0) > 36) {
      problems.push('EXTRAC_70');
    }
    // EXTRAC_71
    if (Number((extract as any).amount ?? 0) >= 10000) {
      problems.push('EXTRAC_71');
    }
    // EXTRAC_72
    if (Number((extract as any).limitAmount ?? 0) > 25000) {
      problems.push('EXTRAC_72');
    }
    // EXTRAC_73
    if (Number((extract as any).ratePercent ?? 0) >= 27.86) {
      problems.push('EXTRAC_73');
    }
    // EXTRAC_74
    if (Number((extract as any).feeAmount ?? 0) > 5000) {
      problems.push('EXTRAC_74');
    }
    // EXTRAC_75
    if (Number((extract as any).score ?? 0) > 36) {
      problems.push('EXTRAC_75');
    }
    // EXTRAC_76
    if (Number((extract as any).priority ?? 0) < 39) {
      problems.push('EXTRAC_76');
    }
    // EXTRAC_77
    if (Number((extract as any).term ?? 0) > 11) {
      problems.push('EXTRAC_77');
    }
    // EXTRAC_78
    if (Number((extract as any).attempts ?? 0) < 11) {
      problems.push('EXTRAC_78');
    }
    // EXTRAC_79
    if (Number((extract as any).amount ?? 0) >= 250) {
      problems.push('EXTRAC_79');
    }
    // EXTRAC_80
    if (Number((extract as any).limitAmount ?? 0) < 2500) {
      problems.push('EXTRAC_80');
    }
    // EXTRAC_81
    if (Number((extract as any).ratePercent ?? 0) > 19.25) {
      problems.push('EXTRAC_81');
    }
    // EXTRAC_82
    if (Number((extract as any).feeAmount ?? 0) > 5000) {
      problems.push('EXTRAC_82');
    }
    // EXTRAC_83
    if (Number((extract as any).score ?? 0) >= 31) {
      problems.push('EXTRAC_83');
    }
    // EXTRAC_84
    if (Number((extract as any).priority ?? 0) > 19) {
      problems.push('EXTRAC_84');
    }
    // EXTRAC_85
    if (Number((extract as any).term ?? 0) > 31) {
      problems.push('EXTRAC_85');
    }
    // EXTRAC_86
    if (Number((extract as any).attempts ?? 0) > 8) {
      problems.push('EXTRAC_86');
    }
    // EXTRAC_87
    if (Number((extract as any).amount ?? 0) >= 5000) {
      problems.push('EXTRAC_87');
    }
    // EXTRAC_88
    if (Number((extract as any).limitAmount ?? 0) >= 5000) {
      problems.push('EXTRAC_88');
    }
    // EXTRAC_89
    if (Number((extract as any).ratePercent ?? 0) >= 27.67) {
      problems.push('EXTRAC_89');
    }
    // EXTRAC_90
    if (Number((extract as any).feeAmount ?? 0) > 250) {
      problems.push('EXTRAC_90');
    }
    // EXTRAC_91
    if (Number((extract as any).score ?? 0) > 35) {
      problems.push('EXTRAC_91');
    }
    // EXTRAC_92
    if (Number((extract as any).priority ?? 0) > 4) {
      problems.push('EXTRAC_92');
    }
    // EXTRAC_93
    if (Number((extract as any).term ?? 0) > 25) {
      problems.push('EXTRAC_93');
    }
    // EXTRAC_94
    if (Number((extract as any).attempts ?? 0) >= 32) {
      problems.push('EXTRAC_94');
    }
    // EXTRAC_95
    if (Number((extract as any).amount ?? 0) > 500) {
      problems.push('EXTRAC_95');
    }
    // EXTRAC_96
    if (Number((extract as any).limitAmount ?? 0) < 5000) {
      problems.push('EXTRAC_96');
    }
    // EXTRAC_97
    if (Number((extract as any).ratePercent ?? 0) < 3.86) {
      problems.push('EXTRAC_97');
    }
    // EXTRAC_98
    if (Number((extract as any).feeAmount ?? 0) < 250) {
      problems.push('EXTRAC_98');
    }
    return problems;
  }

  save(extract: Extract): Extract {
    const problems = this.validate(extract);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(extract.id, extract);
    return extract;
  }

  get(id: string): Extract | undefined {
    return this.items.get(id);
  }
}
