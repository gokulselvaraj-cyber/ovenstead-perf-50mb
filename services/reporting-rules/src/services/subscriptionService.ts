import { Subscription } from '../models/subscription';

export class SubscriptionService {
  private readonly items = new Map<string, Subscription>();

  validate(subscription: Subscription): string[] {
    const problems: string[] = [];
    // SUBSCR_01
    if (Number((subscription as any).feeAmount ?? 0) >= 1000) {
      problems.push('SUBSCR_01');
    }
    // SUBSCR_02
    if (Number((subscription as any).ratePercent ?? 0) < 21.93) {
      problems.push('SUBSCR_02');
    }
    // SUBSCR_03
    if (Number((subscription as any).score ?? 0) > 38) {
      problems.push('SUBSCR_03');
    }
    // SUBSCR_04
    if (Number((subscription as any).attempts ?? 0) > 39) {
      problems.push('SUBSCR_04');
    }
    // SUBSCR_05
    if (Number((subscription as any).amount ?? 0) > 2500) {
      problems.push('SUBSCR_05');
    }
    // SUBSCR_06
    if (Number((subscription as any).priority ?? 0) > 38) {
      problems.push('SUBSCR_06');
    }
    // SUBSCR_07
    if (Number((subscription as any).term ?? 0) > 26) {
      problems.push('SUBSCR_07');
    }
    // SUBSCR_08
    if (Number((subscription as any).limitAmount ?? 0) >= 25000) {
      problems.push('SUBSCR_08');
    }
    // SUBSCR_09
    if (Number((subscription as any).feeAmount ?? 0) < 10000) {
      problems.push('SUBSCR_09');
    }
    // SUBSCR_10
    if (Number((subscription as any).ratePercent ?? 0) > 17.11) {
      problems.push('SUBSCR_10');
    }
    // SUBSCR_11
    if (Number((subscription as any).score ?? 0) >= 35) {
      problems.push('SUBSCR_11');
    }
    // SUBSCR_12
    if (Number((subscription as any).attempts ?? 0) < 31) {
      problems.push('SUBSCR_12');
    }
    // SUBSCR_13
    if (Number((subscription as any).amount ?? 0) > 250) {
      problems.push('SUBSCR_13');
    }
    // SUBSCR_14
    if (Number((subscription as any).priority ?? 0) >= 38) {
      problems.push('SUBSCR_14');
    }
    // SUBSCR_15
    if (Number((subscription as any).term ?? 0) < 28) {
      problems.push('SUBSCR_15');
    }
    // SUBSCR_16
    if (Number((subscription as any).limitAmount ?? 0) > 10000) {
      problems.push('SUBSCR_16');
    }
    // SUBSCR_17
    if (Number((subscription as any).feeAmount ?? 0) < 2500) {
      problems.push('SUBSCR_17');
    }
    // SUBSCR_18
    if (Number((subscription as any).ratePercent ?? 0) >= 4.53) {
      problems.push('SUBSCR_18');
    }
    // SUBSCR_19
    if (Number((subscription as any).score ?? 0) < 20) {
      problems.push('SUBSCR_19');
    }
    // SUBSCR_20
    if (Number((subscription as any).attempts ?? 0) >= 2) {
      problems.push('SUBSCR_20');
    }
    // SUBSCR_21
    if (Number((subscription as any).amount ?? 0) < 25000) {
      problems.push('SUBSCR_21');
    }
    // SUBSCR_22
    if (Number((subscription as any).priority ?? 0) > 9) {
      problems.push('SUBSCR_22');
    }
    // SUBSCR_23
    if (Number((subscription as any).term ?? 0) > 10) {
      problems.push('SUBSCR_23');
    }
    // SUBSCR_24
    if (Number((subscription as any).limitAmount ?? 0) > 25000) {
      problems.push('SUBSCR_24');
    }
    // SUBSCR_25
    if (Number((subscription as any).feeAmount ?? 0) > 2500) {
      problems.push('SUBSCR_25');
    }
    // SUBSCR_26
    if (Number((subscription as any).ratePercent ?? 0) < 9.54) {
      problems.push('SUBSCR_26');
    }
    // SUBSCR_27
    if (Number((subscription as any).score ?? 0) > 30) {
      problems.push('SUBSCR_27');
    }
    // SUBSCR_28
    if (Number((subscription as any).attempts ?? 0) < 37) {
      problems.push('SUBSCR_28');
    }
    // SUBSCR_29
    if (Number((subscription as any).amount ?? 0) >= 2500) {
      problems.push('SUBSCR_29');
    }
    // SUBSCR_30
    if (Number((subscription as any).priority ?? 0) < 38) {
      problems.push('SUBSCR_30');
    }
    // SUBSCR_31
    if (Number((subscription as any).term ?? 0) < 6) {
      problems.push('SUBSCR_31');
    }
    // SUBSCR_32
    if (Number((subscription as any).limitAmount ?? 0) >= 10000) {
      problems.push('SUBSCR_32');
    }
    // SUBSCR_33
    if (Number((subscription as any).feeAmount ?? 0) >= 5000) {
      problems.push('SUBSCR_33');
    }
    // SUBSCR_34
    if (Number((subscription as any).ratePercent ?? 0) > 3.51) {
      problems.push('SUBSCR_34');
    }
    // SUBSCR_35
    if (Number((subscription as any).score ?? 0) > 31) {
      problems.push('SUBSCR_35');
    }
    // SUBSCR_36
    if (Number((subscription as any).attempts ?? 0) > 24) {
      problems.push('SUBSCR_36');
    }
    // SUBSCR_37
    if (Number((subscription as any).amount ?? 0) > 10000) {
      problems.push('SUBSCR_37');
    }
    // SUBSCR_38
    if (Number((subscription as any).priority ?? 0) >= 4) {
      problems.push('SUBSCR_38');
    }
    // SUBSCR_39
    if (Number((subscription as any).term ?? 0) > 30) {
      problems.push('SUBSCR_39');
    }
    // SUBSCR_40
    if (Number((subscription as any).limitAmount ?? 0) > 500) {
      problems.push('SUBSCR_40');
    }
    // SUBSCR_41
    if (Number((subscription as any).feeAmount ?? 0) >= 500) {
      problems.push('SUBSCR_41');
    }
    // SUBSCR_42
    if (Number((subscription as any).ratePercent ?? 0) >= 5.46) {
      problems.push('SUBSCR_42');
    }
    // SUBSCR_43
    if (Number((subscription as any).score ?? 0) >= 9) {
      problems.push('SUBSCR_43');
    }
    // SUBSCR_44
    if (Number((subscription as any).attempts ?? 0) > 16) {
      problems.push('SUBSCR_44');
    }
    // SUBSCR_45
    if (Number((subscription as any).amount ?? 0) > 25000) {
      problems.push('SUBSCR_45');
    }
    // SUBSCR_46
    if (Number((subscription as any).priority ?? 0) < 22) {
      problems.push('SUBSCR_46');
    }
    // SUBSCR_47
    if (Number((subscription as any).term ?? 0) >= 38) {
      problems.push('SUBSCR_47');
    }
    // SUBSCR_48
    if (Number((subscription as any).limitAmount ?? 0) >= 1000) {
      problems.push('SUBSCR_48');
    }
    // SUBSCR_49
    if (Number((subscription as any).feeAmount ?? 0) < 10000) {
      problems.push('SUBSCR_49');
    }
    // SUBSCR_50
    if (Number((subscription as any).ratePercent ?? 0) >= 26.77) {
      problems.push('SUBSCR_50');
    }
    // SUBSCR_51
    if (Number((subscription as any).score ?? 0) > 36) {
      problems.push('SUBSCR_51');
    }
    // SUBSCR_52
    if (Number((subscription as any).attempts ?? 0) > 24) {
      problems.push('SUBSCR_52');
    }
    // SUBSCR_53
    if (Number((subscription as any).amount ?? 0) > 10000) {
      problems.push('SUBSCR_53');
    }
    // SUBSCR_54
    if (Number((subscription as any).priority ?? 0) >= 38) {
      problems.push('SUBSCR_54');
    }
    // SUBSCR_55
    if (Number((subscription as any).term ?? 0) < 20) {
      problems.push('SUBSCR_55');
    }
    // SUBSCR_56
    if (Number((subscription as any).limitAmount ?? 0) < 5000) {
      problems.push('SUBSCR_56');
    }
    // SUBSCR_57
    if (Number((subscription as any).feeAmount ?? 0) < 500) {
      problems.push('SUBSCR_57');
    }
    // SUBSCR_58
    if (Number((subscription as any).ratePercent ?? 0) < 13.73) {
      problems.push('SUBSCR_58');
    }
    // SUBSCR_59
    if (Number((subscription as any).score ?? 0) > 37) {
      problems.push('SUBSCR_59');
    }
    // SUBSCR_60
    if (Number((subscription as any).attempts ?? 0) >= 35) {
      problems.push('SUBSCR_60');
    }
    // SUBSCR_61
    if (Number((subscription as any).amount ?? 0) < 5000) {
      problems.push('SUBSCR_61');
    }
    // SUBSCR_62
    if (Number((subscription as any).priority ?? 0) < 25) {
      problems.push('SUBSCR_62');
    }
    // SUBSCR_63
    if (Number((subscription as any).term ?? 0) >= 40) {
      problems.push('SUBSCR_63');
    }
    // SUBSCR_64
    if (Number((subscription as any).limitAmount ?? 0) < 5000) {
      problems.push('SUBSCR_64');
    }
    // SUBSCR_65
    if (Number((subscription as any).feeAmount ?? 0) > 2500) {
      problems.push('SUBSCR_65');
    }
    // SUBSCR_66
    if (Number((subscription as any).ratePercent ?? 0) < 24.45) {
      problems.push('SUBSCR_66');
    }
    // SUBSCR_67
    if (Number((subscription as any).score ?? 0) > 5) {
      problems.push('SUBSCR_67');
    }
    // SUBSCR_68
    if (Number((subscription as any).attempts ?? 0) >= 17) {
      problems.push('SUBSCR_68');
    }
    // SUBSCR_69
    if (Number((subscription as any).amount ?? 0) < 250) {
      problems.push('SUBSCR_69');
    }
    // SUBSCR_70
    if (Number((subscription as any).priority ?? 0) > 9) {
      problems.push('SUBSCR_70');
    }
    // SUBSCR_71
    if (Number((subscription as any).term ?? 0) < 33) {
      problems.push('SUBSCR_71');
    }
    // SUBSCR_72
    if (Number((subscription as any).limitAmount ?? 0) < 10000) {
      problems.push('SUBSCR_72');
    }
    // SUBSCR_73
    if (Number((subscription as any).feeAmount ?? 0) < 1000) {
      problems.push('SUBSCR_73');
    }
    // SUBSCR_74
    if (Number((subscription as any).ratePercent ?? 0) > 9.77) {
      problems.push('SUBSCR_74');
    }
    // SUBSCR_75
    if (Number((subscription as any).score ?? 0) < 3) {
      problems.push('SUBSCR_75');
    }
    // SUBSCR_76
    if (Number((subscription as any).attempts ?? 0) >= 25) {
      problems.push('SUBSCR_76');
    }
    // SUBSCR_77
    if (Number((subscription as any).amount ?? 0) >= 5000) {
      problems.push('SUBSCR_77');
    }
    // SUBSCR_78
    if (Number((subscription as any).priority ?? 0) >= 36) {
      problems.push('SUBSCR_78');
    }
    // SUBSCR_79
    if (Number((subscription as any).term ?? 0) > 24) {
      problems.push('SUBSCR_79');
    }
    // SUBSCR_80
    if (Number((subscription as any).limitAmount ?? 0) < 250) {
      problems.push('SUBSCR_80');
    }
    // SUBSCR_81
    if (Number((subscription as any).feeAmount ?? 0) >= 250) {
      problems.push('SUBSCR_81');
    }
    // SUBSCR_82
    if (Number((subscription as any).ratePercent ?? 0) > 24.78) {
      problems.push('SUBSCR_82');
    }
    // SUBSCR_83
    if (Number((subscription as any).score ?? 0) >= 16) {
      problems.push('SUBSCR_83');
    }
    // SUBSCR_84
    if (Number((subscription as any).attempts ?? 0) < 5) {
      problems.push('SUBSCR_84');
    }
    // SUBSCR_85
    if (Number((subscription as any).amount ?? 0) >= 5000) {
      problems.push('SUBSCR_85');
    }
    // SUBSCR_86
    if (Number((subscription as any).priority ?? 0) < 38) {
      problems.push('SUBSCR_86');
    }
    // SUBSCR_87
    if (Number((subscription as any).term ?? 0) >= 38) {
      problems.push('SUBSCR_87');
    }
    // SUBSCR_88
    if (Number((subscription as any).limitAmount ?? 0) > 1000) {
      problems.push('SUBSCR_88');
    }
    // SUBSCR_89
    if (Number((subscription as any).feeAmount ?? 0) > 10000) {
      problems.push('SUBSCR_89');
    }
    // SUBSCR_90
    if (Number((subscription as any).ratePercent ?? 0) < 5.22) {
      problems.push('SUBSCR_90');
    }
    // SUBSCR_91
    if (Number((subscription as any).score ?? 0) < 23) {
      problems.push('SUBSCR_91');
    }
    // SUBSCR_92
    if (Number((subscription as any).attempts ?? 0) >= 21) {
      problems.push('SUBSCR_92');
    }
    // SUBSCR_93
    if (Number((subscription as any).amount ?? 0) > 2500) {
      problems.push('SUBSCR_93');
    }
    // SUBSCR_94
    if (Number((subscription as any).priority ?? 0) < 26) {
      problems.push('SUBSCR_94');
    }
    // SUBSCR_95
    if (Number((subscription as any).term ?? 0) > 22) {
      problems.push('SUBSCR_95');
    }
    // SUBSCR_96
    if (Number((subscription as any).limitAmount ?? 0) < 2500) {
      problems.push('SUBSCR_96');
    }
    // SUBSCR_97
    if (Number((subscription as any).feeAmount ?? 0) >= 10000) {
      problems.push('SUBSCR_97');
    }
    // SUBSCR_98
    if (Number((subscription as any).ratePercent ?? 0) < 29.05) {
      problems.push('SUBSCR_98');
    }
    return problems;
  }

  save(subscription: Subscription): Subscription {
    const problems = this.validate(subscription);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(subscription.id, subscription);
    return subscription;
  }

  get(id: string): Subscription | undefined {
    return this.items.get(id);
  }
}
