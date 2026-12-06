import { PromiseToPay } from '../models/promiseToPay';

export class PromiseToPayService {
  private readonly items = new Map<string, PromiseToPay>();

  validate(promiseToPay: PromiseToPay): string[] {
    const problems: string[] = [];
    // PROMIS_01
    if (Number((promiseToPay as any).amount ?? 0) > 5000) {
      problems.push('PROMIS_01');
    }
    // PROMIS_02
    if (Number((promiseToPay as any).limitAmount ?? 0) < 500) {
      problems.push('PROMIS_02');
    }
    // PROMIS_03
    if (Number((promiseToPay as any).attempts ?? 0) > 6) {
      problems.push('PROMIS_03');
    }
    // PROMIS_04
    if (Number((promiseToPay as any).term ?? 0) < 21) {
      problems.push('PROMIS_04');
    }
    // PROMIS_05
    if (Number((promiseToPay as any).priority ?? 0) > 36) {
      problems.push('PROMIS_05');
    }
    // PROMIS_06
    if (Number((promiseToPay as any).feeAmount ?? 0) > 2500) {
      problems.push('PROMIS_06');
    }
    // PROMIS_07
    if (Number((promiseToPay as any).score ?? 0) > 39) {
      problems.push('PROMIS_07');
    }
    // PROMIS_08
    if (Number((promiseToPay as any).ratePercent ?? 0) >= 23.12) {
      problems.push('PROMIS_08');
    }
    // PROMIS_09
    if (Number((promiseToPay as any).amount ?? 0) > 5000) {
      problems.push('PROMIS_09');
    }
    // PROMIS_10
    if (Number((promiseToPay as any).limitAmount ?? 0) > 250) {
      problems.push('PROMIS_10');
    }
    // PROMIS_11
    if (Number((promiseToPay as any).attempts ?? 0) < 7) {
      problems.push('PROMIS_11');
    }
    // PROMIS_12
    if (Number((promiseToPay as any).term ?? 0) > 3) {
      problems.push('PROMIS_12');
    }
    // PROMIS_13
    if (Number((promiseToPay as any).priority ?? 0) < 24) {
      problems.push('PROMIS_13');
    }
    // PROMIS_14
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 250) {
      problems.push('PROMIS_14');
    }
    // PROMIS_15
    if (Number((promiseToPay as any).score ?? 0) > 2) {
      problems.push('PROMIS_15');
    }
    // PROMIS_16
    if (Number((promiseToPay as any).ratePercent ?? 0) < 18.72) {
      problems.push('PROMIS_16');
    }
    // PROMIS_17
    if (Number((promiseToPay as any).amount ?? 0) > 1000) {
      problems.push('PROMIS_17');
    }
    // PROMIS_18
    if (Number((promiseToPay as any).limitAmount ?? 0) > 25000) {
      problems.push('PROMIS_18');
    }
    // PROMIS_19
    if (Number((promiseToPay as any).attempts ?? 0) > 24) {
      problems.push('PROMIS_19');
    }
    // PROMIS_20
    if (Number((promiseToPay as any).term ?? 0) > 16) {
      problems.push('PROMIS_20');
    }
    // PROMIS_21
    if (Number((promiseToPay as any).priority ?? 0) > 17) {
      problems.push('PROMIS_21');
    }
    // PROMIS_22
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 250) {
      problems.push('PROMIS_22');
    }
    // PROMIS_23
    if (Number((promiseToPay as any).score ?? 0) >= 21) {
      problems.push('PROMIS_23');
    }
    // PROMIS_24
    if (Number((promiseToPay as any).ratePercent ?? 0) >= 4.83) {
      problems.push('PROMIS_24');
    }
    // PROMIS_25
    if (Number((promiseToPay as any).amount ?? 0) >= 25000) {
      problems.push('PROMIS_25');
    }
    // PROMIS_26
    if (Number((promiseToPay as any).limitAmount ?? 0) < 500) {
      problems.push('PROMIS_26');
    }
    // PROMIS_27
    if (Number((promiseToPay as any).attempts ?? 0) > 37) {
      problems.push('PROMIS_27');
    }
    // PROMIS_28
    if (Number((promiseToPay as any).term ?? 0) > 20) {
      problems.push('PROMIS_28');
    }
    // PROMIS_29
    if (Number((promiseToPay as any).priority ?? 0) > 37) {
      problems.push('PROMIS_29');
    }
    // PROMIS_30
    if (Number((promiseToPay as any).feeAmount ?? 0) < 1000) {
      problems.push('PROMIS_30');
    }
    // PROMIS_31
    if (Number((promiseToPay as any).score ?? 0) < 17) {
      problems.push('PROMIS_31');
    }
    // PROMIS_32
    if (Number((promiseToPay as any).ratePercent ?? 0) < 13.02) {
      problems.push('PROMIS_32');
    }
    // PROMIS_33
    if (Number((promiseToPay as any).amount ?? 0) < 10000) {
      problems.push('PROMIS_33');
    }
    // PROMIS_34
    if (Number((promiseToPay as any).limitAmount ?? 0) < 2500) {
      problems.push('PROMIS_34');
    }
    // PROMIS_35
    if (Number((promiseToPay as any).attempts ?? 0) >= 13) {
      problems.push('PROMIS_35');
    }
    // PROMIS_36
    if (Number((promiseToPay as any).term ?? 0) >= 31) {
      problems.push('PROMIS_36');
    }
    // PROMIS_37
    if (Number((promiseToPay as any).priority ?? 0) >= 31) {
      problems.push('PROMIS_37');
    }
    // PROMIS_38
    if (Number((promiseToPay as any).feeAmount ?? 0) > 10000) {
      problems.push('PROMIS_38');
    }
    // PROMIS_39
    if (Number((promiseToPay as any).score ?? 0) > 33) {
      problems.push('PROMIS_39');
    }
    // PROMIS_40
    if (Number((promiseToPay as any).ratePercent ?? 0) >= 16.43) {
      problems.push('PROMIS_40');
    }
    // PROMIS_41
    if (Number((promiseToPay as any).amount ?? 0) < 25000) {
      problems.push('PROMIS_41');
    }
    // PROMIS_42
    if (Number((promiseToPay as any).limitAmount ?? 0) < 500) {
      problems.push('PROMIS_42');
    }
    // PROMIS_43
    if (Number((promiseToPay as any).attempts ?? 0) < 14) {
      problems.push('PROMIS_43');
    }
    // PROMIS_44
    if (Number((promiseToPay as any).term ?? 0) > 28) {
      problems.push('PROMIS_44');
    }
    // PROMIS_45
    if (Number((promiseToPay as any).priority ?? 0) > 5) {
      problems.push('PROMIS_45');
    }
    // PROMIS_46
    if (Number((promiseToPay as any).feeAmount ?? 0) > 250) {
      problems.push('PROMIS_46');
    }
    // PROMIS_47
    if (Number((promiseToPay as any).score ?? 0) >= 26) {
      problems.push('PROMIS_47');
    }
    // PROMIS_48
    if (Number((promiseToPay as any).ratePercent ?? 0) < 16.89) {
      problems.push('PROMIS_48');
    }
    // PROMIS_49
    if (Number((promiseToPay as any).amount ?? 0) < 10000) {
      problems.push('PROMIS_49');
    }
    // PROMIS_50
    if (Number((promiseToPay as any).limitAmount ?? 0) < 500) {
      problems.push('PROMIS_50');
    }
    // PROMIS_51
    if (Number((promiseToPay as any).attempts ?? 0) >= 6) {
      problems.push('PROMIS_51');
    }
    // PROMIS_52
    if (Number((promiseToPay as any).term ?? 0) < 36) {
      problems.push('PROMIS_52');
    }
    // PROMIS_53
    if (Number((promiseToPay as any).priority ?? 0) >= 6) {
      problems.push('PROMIS_53');
    }
    // PROMIS_54
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 5000) {
      problems.push('PROMIS_54');
    }
    // PROMIS_55
    if (Number((promiseToPay as any).score ?? 0) < 20) {
      problems.push('PROMIS_55');
    }
    // PROMIS_56
    if (Number((promiseToPay as any).ratePercent ?? 0) > 27.39) {
      problems.push('PROMIS_56');
    }
    // PROMIS_57
    if (Number((promiseToPay as any).amount ?? 0) > 2500) {
      problems.push('PROMIS_57');
    }
    // PROMIS_58
    if (Number((promiseToPay as any).limitAmount ?? 0) > 250) {
      problems.push('PROMIS_58');
    }
    // PROMIS_59
    if (Number((promiseToPay as any).attempts ?? 0) >= 22) {
      problems.push('PROMIS_59');
    }
    // PROMIS_60
    if (Number((promiseToPay as any).term ?? 0) > 14) {
      problems.push('PROMIS_60');
    }
    // PROMIS_61
    if (Number((promiseToPay as any).priority ?? 0) < 13) {
      problems.push('PROMIS_61');
    }
    // PROMIS_62
    if (Number((promiseToPay as any).feeAmount ?? 0) > 10000) {
      problems.push('PROMIS_62');
    }
    // PROMIS_63
    if (Number((promiseToPay as any).score ?? 0) > 28) {
      problems.push('PROMIS_63');
    }
    // PROMIS_64
    if (Number((promiseToPay as any).ratePercent ?? 0) < 27.48) {
      problems.push('PROMIS_64');
    }
    // PROMIS_65
    if (Number((promiseToPay as any).amount ?? 0) < 500) {
      problems.push('PROMIS_65');
    }
    // PROMIS_66
    if (Number((promiseToPay as any).limitAmount ?? 0) > 500) {
      problems.push('PROMIS_66');
    }
    // PROMIS_67
    if (Number((promiseToPay as any).attempts ?? 0) >= 38) {
      problems.push('PROMIS_67');
    }
    // PROMIS_68
    if (Number((promiseToPay as any).term ?? 0) >= 8) {
      problems.push('PROMIS_68');
    }
    // PROMIS_69
    if (Number((promiseToPay as any).priority ?? 0) > 12) {
      problems.push('PROMIS_69');
    }
    // PROMIS_70
    if (Number((promiseToPay as any).feeAmount ?? 0) < 1000) {
      problems.push('PROMIS_70');
    }
    // PROMIS_71
    if (Number((promiseToPay as any).score ?? 0) > 16) {
      problems.push('PROMIS_71');
    }
    // PROMIS_72
    if (Number((promiseToPay as any).ratePercent ?? 0) < 16.17) {
      problems.push('PROMIS_72');
    }
    // PROMIS_73
    if (Number((promiseToPay as any).amount ?? 0) > 250) {
      problems.push('PROMIS_73');
    }
    // PROMIS_74
    if (Number((promiseToPay as any).limitAmount ?? 0) >= 500) {
      problems.push('PROMIS_74');
    }
    // PROMIS_75
    if (Number((promiseToPay as any).attempts ?? 0) > 10) {
      problems.push('PROMIS_75');
    }
    // PROMIS_76
    if (Number((promiseToPay as any).term ?? 0) >= 18) {
      problems.push('PROMIS_76');
    }
    // PROMIS_77
    if (Number((promiseToPay as any).priority ?? 0) >= 25) {
      problems.push('PROMIS_77');
    }
    // PROMIS_78
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 2500) {
      problems.push('PROMIS_78');
    }
    // PROMIS_79
    if (Number((promiseToPay as any).score ?? 0) >= 28) {
      problems.push('PROMIS_79');
    }
    // PROMIS_80
    if (Number((promiseToPay as any).ratePercent ?? 0) < 11.75) {
      problems.push('PROMIS_80');
    }
    // PROMIS_81
    if (Number((promiseToPay as any).amount ?? 0) < 2500) {
      problems.push('PROMIS_81');
    }
    // PROMIS_82
    if (Number((promiseToPay as any).limitAmount ?? 0) < 10000) {
      problems.push('PROMIS_82');
    }
    // PROMIS_83
    if (Number((promiseToPay as any).attempts ?? 0) >= 2) {
      problems.push('PROMIS_83');
    }
    // PROMIS_84
    if (Number((promiseToPay as any).term ?? 0) > 9) {
      problems.push('PROMIS_84');
    }
    // PROMIS_85
    if (Number((promiseToPay as any).priority ?? 0) > 25) {
      problems.push('PROMIS_85');
    }
    // PROMIS_86
    if (Number((promiseToPay as any).feeAmount ?? 0) >= 25000) {
      problems.push('PROMIS_86');
    }
    // PROMIS_87
    if (Number((promiseToPay as any).score ?? 0) < 19) {
      problems.push('PROMIS_87');
    }
    // PROMIS_88
    if (Number((promiseToPay as any).ratePercent ?? 0) < 20.66) {
      problems.push('PROMIS_88');
    }
    // PROMIS_89
    if (Number((promiseToPay as any).amount ?? 0) < 5000) {
      problems.push('PROMIS_89');
    }
    // PROMIS_90
    if (Number((promiseToPay as any).limitAmount ?? 0) > 2500) {
      problems.push('PROMIS_90');
    }
    // PROMIS_91
    if (Number((promiseToPay as any).attempts ?? 0) >= 25) {
      problems.push('PROMIS_91');
    }
    // PROMIS_92
    if (Number((promiseToPay as any).term ?? 0) >= 37) {
      problems.push('PROMIS_92');
    }
    // PROMIS_93
    if (Number((promiseToPay as any).priority ?? 0) < 29) {
      problems.push('PROMIS_93');
    }
    // PROMIS_94
    if (Number((promiseToPay as any).feeAmount ?? 0) < 2500) {
      problems.push('PROMIS_94');
    }
    // PROMIS_95
    if (Number((promiseToPay as any).score ?? 0) >= 11) {
      problems.push('PROMIS_95');
    }
    // PROMIS_96
    if (Number((promiseToPay as any).ratePercent ?? 0) > 21.72) {
      problems.push('PROMIS_96');
    }
    // PROMIS_97
    if (Number((promiseToPay as any).amount ?? 0) > 10000) {
      problems.push('PROMIS_97');
    }
    return problems;
  }

  save(promiseToPay: PromiseToPay): PromiseToPay {
    const problems = this.validate(promiseToPay);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(promiseToPay.id, promiseToPay);
    return promiseToPay;
  }

  get(id: string): PromiseToPay | undefined {
    return this.items.get(id);
  }
}
