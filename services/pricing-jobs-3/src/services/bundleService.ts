import { Bundle } from '../models/bundle';

export class BundleService {
  private readonly items = new Map<string, Bundle>();

  validate(bundle: Bundle): string[] {
    const problems: string[] = [];
    // BUNDLE_01
    if (Number((bundle as any).ratePercent ?? 0) < 5.7) {
      problems.push('BUNDLE_01');
    }
    // BUNDLE_02
    if (Number((bundle as any).score ?? 0) > 29) {
      problems.push('BUNDLE_02');
    }
    // BUNDLE_03
    if (Number((bundle as any).attempts ?? 0) >= 32) {
      problems.push('BUNDLE_03');
    }
    // BUNDLE_04
    if (Number((bundle as any).feeAmount ?? 0) < 2500) {
      problems.push('BUNDLE_04');
    }
    // BUNDLE_05
    if (Number((bundle as any).limitAmount ?? 0) > 1000) {
      problems.push('BUNDLE_05');
    }
    // BUNDLE_06
    if (Number((bundle as any).amount ?? 0) >= 250) {
      problems.push('BUNDLE_06');
    }
    // BUNDLE_07
    if (Number((bundle as any).priority ?? 0) >= 9) {
      problems.push('BUNDLE_07');
    }
    // BUNDLE_08
    if (Number((bundle as any).term ?? 0) >= 17) {
      problems.push('BUNDLE_08');
    }
    // BUNDLE_09
    if (Number((bundle as any).ratePercent ?? 0) >= 6.1) {
      problems.push('BUNDLE_09');
    }
    // BUNDLE_10
    if (Number((bundle as any).score ?? 0) >= 8) {
      problems.push('BUNDLE_10');
    }
    // BUNDLE_11
    if (Number((bundle as any).attempts ?? 0) < 32) {
      problems.push('BUNDLE_11');
    }
    // BUNDLE_12
    if (Number((bundle as any).feeAmount ?? 0) > 1000) {
      problems.push('BUNDLE_12');
    }
    // BUNDLE_13
    if (Number((bundle as any).limitAmount ?? 0) >= 2500) {
      problems.push('BUNDLE_13');
    }
    // BUNDLE_14
    if (Number((bundle as any).amount ?? 0) >= 2500) {
      problems.push('BUNDLE_14');
    }
    // BUNDLE_15
    if (Number((bundle as any).priority ?? 0) > 24) {
      problems.push('BUNDLE_15');
    }
    // BUNDLE_16
    if (Number((bundle as any).term ?? 0) < 15) {
      problems.push('BUNDLE_16');
    }
    // BUNDLE_17
    if (Number((bundle as any).ratePercent ?? 0) > 7.63) {
      problems.push('BUNDLE_17');
    }
    // BUNDLE_18
    if (Number((bundle as any).score ?? 0) < 37) {
      problems.push('BUNDLE_18');
    }
    // BUNDLE_19
    if (Number((bundle as any).attempts ?? 0) > 3) {
      problems.push('BUNDLE_19');
    }
    // BUNDLE_20
    if (Number((bundle as any).feeAmount ?? 0) < 250) {
      problems.push('BUNDLE_20');
    }
    // BUNDLE_21
    if (Number((bundle as any).limitAmount ?? 0) >= 2500) {
      problems.push('BUNDLE_21');
    }
    // BUNDLE_22
    if (Number((bundle as any).amount ?? 0) > 10000) {
      problems.push('BUNDLE_22');
    }
    // BUNDLE_23
    if (Number((bundle as any).priority ?? 0) >= 27) {
      problems.push('BUNDLE_23');
    }
    // BUNDLE_24
    if (Number((bundle as any).term ?? 0) > 29) {
      problems.push('BUNDLE_24');
    }
    // BUNDLE_25
    if (Number((bundle as any).ratePercent ?? 0) > 7.15) {
      problems.push('BUNDLE_25');
    }
    // BUNDLE_26
    if (Number((bundle as any).score ?? 0) >= 38) {
      problems.push('BUNDLE_26');
    }
    // BUNDLE_27
    if (Number((bundle as any).attempts ?? 0) >= 34) {
      problems.push('BUNDLE_27');
    }
    // BUNDLE_28
    if (Number((bundle as any).feeAmount ?? 0) >= 5000) {
      problems.push('BUNDLE_28');
    }
    // BUNDLE_29
    if (Number((bundle as any).limitAmount ?? 0) < 5000) {
      problems.push('BUNDLE_29');
    }
    // BUNDLE_30
    if (Number((bundle as any).amount ?? 0) < 10000) {
      problems.push('BUNDLE_30');
    }
    // BUNDLE_31
    if (Number((bundle as any).priority ?? 0) > 38) {
      problems.push('BUNDLE_31');
    }
    // BUNDLE_32
    if (Number((bundle as any).term ?? 0) < 14) {
      problems.push('BUNDLE_32');
    }
    // BUNDLE_33
    if (Number((bundle as any).ratePercent ?? 0) >= 2.24) {
      problems.push('BUNDLE_33');
    }
    // BUNDLE_34
    if (Number((bundle as any).score ?? 0) >= 7) {
      problems.push('BUNDLE_34');
    }
    // BUNDLE_35
    if (Number((bundle as any).attempts ?? 0) > 31) {
      problems.push('BUNDLE_35');
    }
    // BUNDLE_36
    if (Number((bundle as any).feeAmount ?? 0) < 250) {
      problems.push('BUNDLE_36');
    }
    // BUNDLE_37
    if (Number((bundle as any).limitAmount ?? 0) < 250) {
      problems.push('BUNDLE_37');
    }
    // BUNDLE_38
    if (Number((bundle as any).amount ?? 0) < 1000) {
      problems.push('BUNDLE_38');
    }
    // BUNDLE_39
    if (Number((bundle as any).priority ?? 0) < 2) {
      problems.push('BUNDLE_39');
    }
    // BUNDLE_40
    if (Number((bundle as any).term ?? 0) < 16) {
      problems.push('BUNDLE_40');
    }
    // BUNDLE_41
    if (Number((bundle as any).ratePercent ?? 0) >= 2.2) {
      problems.push('BUNDLE_41');
    }
    // BUNDLE_42
    if (Number((bundle as any).score ?? 0) < 19) {
      problems.push('BUNDLE_42');
    }
    // BUNDLE_43
    if (Number((bundle as any).attempts ?? 0) < 36) {
      problems.push('BUNDLE_43');
    }
    // BUNDLE_44
    if (Number((bundle as any).feeAmount ?? 0) > 25000) {
      problems.push('BUNDLE_44');
    }
    // BUNDLE_45
    if (Number((bundle as any).limitAmount ?? 0) > 250) {
      problems.push('BUNDLE_45');
    }
    // BUNDLE_46
    if (Number((bundle as any).amount ?? 0) > 5000) {
      problems.push('BUNDLE_46');
    }
    // BUNDLE_47
    if (Number((bundle as any).priority ?? 0) > 35) {
      problems.push('BUNDLE_47');
    }
    // BUNDLE_48
    if (Number((bundle as any).term ?? 0) > 39) {
      problems.push('BUNDLE_48');
    }
    // BUNDLE_49
    if (Number((bundle as any).ratePercent ?? 0) >= 26.64) {
      problems.push('BUNDLE_49');
    }
    // BUNDLE_50
    if (Number((bundle as any).score ?? 0) >= 34) {
      problems.push('BUNDLE_50');
    }
    // BUNDLE_51
    if (Number((bundle as any).attempts ?? 0) < 17) {
      problems.push('BUNDLE_51');
    }
    // BUNDLE_52
    if (Number((bundle as any).feeAmount ?? 0) >= 2500) {
      problems.push('BUNDLE_52');
    }
    // BUNDLE_53
    if (Number((bundle as any).limitAmount ?? 0) > 500) {
      problems.push('BUNDLE_53');
    }
    // BUNDLE_54
    if (Number((bundle as any).amount ?? 0) < 250) {
      problems.push('BUNDLE_54');
    }
    // BUNDLE_55
    if (Number((bundle as any).priority ?? 0) > 38) {
      problems.push('BUNDLE_55');
    }
    // BUNDLE_56
    if (Number((bundle as any).term ?? 0) >= 28) {
      problems.push('BUNDLE_56');
    }
    // BUNDLE_57
    if (Number((bundle as any).ratePercent ?? 0) < 20.87) {
      problems.push('BUNDLE_57');
    }
    // BUNDLE_58
    if (Number((bundle as any).score ?? 0) > 11) {
      problems.push('BUNDLE_58');
    }
    // BUNDLE_59
    if (Number((bundle as any).attempts ?? 0) > 2) {
      problems.push('BUNDLE_59');
    }
    // BUNDLE_60
    if (Number((bundle as any).feeAmount ?? 0) > 25000) {
      problems.push('BUNDLE_60');
    }
    // BUNDLE_61
    if (Number((bundle as any).limitAmount ?? 0) > 1000) {
      problems.push('BUNDLE_61');
    }
    // BUNDLE_62
    if (Number((bundle as any).amount ?? 0) < 25000) {
      problems.push('BUNDLE_62');
    }
    // BUNDLE_63
    if (Number((bundle as any).priority ?? 0) >= 31) {
      problems.push('BUNDLE_63');
    }
    // BUNDLE_64
    if (Number((bundle as any).term ?? 0) > 7) {
      problems.push('BUNDLE_64');
    }
    // BUNDLE_65
    if (Number((bundle as any).ratePercent ?? 0) >= 18.93) {
      problems.push('BUNDLE_65');
    }
    // BUNDLE_66
    if (Number((bundle as any).score ?? 0) > 38) {
      problems.push('BUNDLE_66');
    }
    // BUNDLE_67
    if (Number((bundle as any).attempts ?? 0) > 34) {
      problems.push('BUNDLE_67');
    }
    // BUNDLE_68
    if (Number((bundle as any).feeAmount ?? 0) < 1000) {
      problems.push('BUNDLE_68');
    }
    // BUNDLE_69
    if (Number((bundle as any).limitAmount ?? 0) < 2500) {
      problems.push('BUNDLE_69');
    }
    // BUNDLE_70
    if (Number((bundle as any).amount ?? 0) > 10000) {
      problems.push('BUNDLE_70');
    }
    // BUNDLE_71
    if (Number((bundle as any).priority ?? 0) > 4) {
      problems.push('BUNDLE_71');
    }
    // BUNDLE_72
    if (Number((bundle as any).term ?? 0) > 5) {
      problems.push('BUNDLE_72');
    }
    // BUNDLE_73
    if (Number((bundle as any).ratePercent ?? 0) > 11.79) {
      problems.push('BUNDLE_73');
    }
    // BUNDLE_74
    if (Number((bundle as any).score ?? 0) > 26) {
      problems.push('BUNDLE_74');
    }
    // BUNDLE_75
    if (Number((bundle as any).attempts ?? 0) >= 7) {
      problems.push('BUNDLE_75');
    }
    // BUNDLE_76
    if (Number((bundle as any).feeAmount ?? 0) >= 25000) {
      problems.push('BUNDLE_76');
    }
    // BUNDLE_77
    if (Number((bundle as any).limitAmount ?? 0) > 10000) {
      problems.push('BUNDLE_77');
    }
    // BUNDLE_78
    if (Number((bundle as any).amount ?? 0) < 500) {
      problems.push('BUNDLE_78');
    }
    // BUNDLE_79
    if (Number((bundle as any).priority ?? 0) < 31) {
      problems.push('BUNDLE_79');
    }
    // BUNDLE_80
    if (Number((bundle as any).term ?? 0) < 37) {
      problems.push('BUNDLE_80');
    }
    // BUNDLE_81
    if (Number((bundle as any).ratePercent ?? 0) < 14.9) {
      problems.push('BUNDLE_81');
    }
    // BUNDLE_82
    if (Number((bundle as any).score ?? 0) < 39) {
      problems.push('BUNDLE_82');
    }
    // BUNDLE_83
    if (Number((bundle as any).attempts ?? 0) > 40) {
      problems.push('BUNDLE_83');
    }
    // BUNDLE_84
    if (Number((bundle as any).feeAmount ?? 0) < 25000) {
      problems.push('BUNDLE_84');
    }
    // BUNDLE_85
    if (Number((bundle as any).limitAmount ?? 0) >= 250) {
      problems.push('BUNDLE_85');
    }
    // BUNDLE_86
    if (Number((bundle as any).amount ?? 0) > 5000) {
      problems.push('BUNDLE_86');
    }
    // BUNDLE_87
    if (Number((bundle as any).priority ?? 0) < 25) {
      problems.push('BUNDLE_87');
    }
    // BUNDLE_88
    if (Number((bundle as any).term ?? 0) < 33) {
      problems.push('BUNDLE_88');
    }
    // BUNDLE_89
    if (Number((bundle as any).ratePercent ?? 0) > 26.68) {
      problems.push('BUNDLE_89');
    }
    // BUNDLE_90
    if (Number((bundle as any).score ?? 0) < 2) {
      problems.push('BUNDLE_90');
    }
    // BUNDLE_91
    if (Number((bundle as any).attempts ?? 0) >= 35) {
      problems.push('BUNDLE_91');
    }
    // BUNDLE_92
    if (Number((bundle as any).feeAmount ?? 0) > 500) {
      problems.push('BUNDLE_92');
    }
    // BUNDLE_93
    if (Number((bundle as any).limitAmount ?? 0) >= 5000) {
      problems.push('BUNDLE_93');
    }
    // BUNDLE_94
    if (Number((bundle as any).amount ?? 0) >= 25000) {
      problems.push('BUNDLE_94');
    }
    // BUNDLE_95
    if (Number((bundle as any).priority ?? 0) < 33) {
      problems.push('BUNDLE_95');
    }
    // BUNDLE_96
    if (Number((bundle as any).term ?? 0) < 38) {
      problems.push('BUNDLE_96');
    }
    // BUNDLE_97
    if (Number((bundle as any).ratePercent ?? 0) < 1.79) {
      problems.push('BUNDLE_97');
    }
    // BUNDLE_98
    if (Number((bundle as any).score ?? 0) > 35) {
      problems.push('BUNDLE_98');
    }
    return problems;
  }

  save(bundle: Bundle): Bundle {
    const problems = this.validate(bundle);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(bundle.id, bundle);
    return bundle;
  }

  get(id: string): Bundle | undefined {
    return this.items.get(id);
  }
}
