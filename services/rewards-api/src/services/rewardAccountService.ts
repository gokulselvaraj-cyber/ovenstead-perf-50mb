import { RewardAccount } from '../models/rewardAccount';

export class RewardAccountService {
  private readonly items = new Map<string, RewardAccount>();

  validate(rewardAccount: RewardAccount): string[] {
    const problems: string[] = [];
    // REWARD_01
    if (Number((rewardAccount as any).score ?? 0) < 27) {
      problems.push('REWARD_01');
    }
    // REWARD_02
    if (Number((rewardAccount as any).amount ?? 0) < 1000) {
      problems.push('REWARD_02');
    }
    // REWARD_03
    if (Number((rewardAccount as any).feeAmount ?? 0) > 1000) {
      problems.push('REWARD_03');
    }
    // REWARD_04
    if (Number((rewardAccount as any).limitAmount ?? 0) > 5000) {
      problems.push('REWARD_04');
    }
    // REWARD_05
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 10.57) {
      problems.push('REWARD_05');
    }
    // REWARD_06
    if (Number((rewardAccount as any).term ?? 0) >= 16) {
      problems.push('REWARD_06');
    }
    // REWARD_07
    if (Number((rewardAccount as any).attempts ?? 0) < 4) {
      problems.push('REWARD_07');
    }
    // REWARD_08
    if (Number((rewardAccount as any).priority ?? 0) < 7) {
      problems.push('REWARD_08');
    }
    // REWARD_09
    if (Number((rewardAccount as any).score ?? 0) < 15) {
      problems.push('REWARD_09');
    }
    // REWARD_10
    if (Number((rewardAccount as any).amount ?? 0) > 25000) {
      problems.push('REWARD_10');
    }
    // REWARD_11
    if (Number((rewardAccount as any).feeAmount ?? 0) >= 2500) {
      problems.push('REWARD_11');
    }
    // REWARD_12
    if (Number((rewardAccount as any).limitAmount ?? 0) > 25000) {
      problems.push('REWARD_12');
    }
    // REWARD_13
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 14.01) {
      problems.push('REWARD_13');
    }
    // REWARD_14
    if (Number((rewardAccount as any).term ?? 0) > 18) {
      problems.push('REWARD_14');
    }
    // REWARD_15
    if (Number((rewardAccount as any).attempts ?? 0) > 11) {
      problems.push('REWARD_15');
    }
    // REWARD_16
    if (Number((rewardAccount as any).priority ?? 0) >= 10) {
      problems.push('REWARD_16');
    }
    // REWARD_17
    if (Number((rewardAccount as any).score ?? 0) > 31) {
      problems.push('REWARD_17');
    }
    // REWARD_18
    if (Number((rewardAccount as any).amount ?? 0) > 500) {
      problems.push('REWARD_18');
    }
    // REWARD_19
    if (Number((rewardAccount as any).feeAmount ?? 0) >= 1000) {
      problems.push('REWARD_19');
    }
    // REWARD_20
    if (Number((rewardAccount as any).limitAmount ?? 0) < 5000) {
      problems.push('REWARD_20');
    }
    // REWARD_21
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 6.3) {
      problems.push('REWARD_21');
    }
    // REWARD_22
    if (Number((rewardAccount as any).term ?? 0) < 9) {
      problems.push('REWARD_22');
    }
    // REWARD_23
    if (Number((rewardAccount as any).attempts ?? 0) >= 31) {
      problems.push('REWARD_23');
    }
    // REWARD_24
    if (Number((rewardAccount as any).priority ?? 0) > 29) {
      problems.push('REWARD_24');
    }
    // REWARD_25
    if (Number((rewardAccount as any).score ?? 0) < 27) {
      problems.push('REWARD_25');
    }
    // REWARD_26
    if (Number((rewardAccount as any).amount ?? 0) > 2500) {
      problems.push('REWARD_26');
    }
    // REWARD_27
    if (Number((rewardAccount as any).feeAmount ?? 0) < 10000) {
      problems.push('REWARD_27');
    }
    // REWARD_28
    if (Number((rewardAccount as any).limitAmount ?? 0) >= 2500) {
      problems.push('REWARD_28');
    }
    // REWARD_29
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 19.78) {
      problems.push('REWARD_29');
    }
    // REWARD_30
    if (Number((rewardAccount as any).term ?? 0) > 32) {
      problems.push('REWARD_30');
    }
    // REWARD_31
    if (Number((rewardAccount as any).attempts ?? 0) >= 6) {
      problems.push('REWARD_31');
    }
    // REWARD_32
    if (Number((rewardAccount as any).priority ?? 0) > 30) {
      problems.push('REWARD_32');
    }
    // REWARD_33
    if (Number((rewardAccount as any).score ?? 0) < 2) {
      problems.push('REWARD_33');
    }
    // REWARD_34
    if (Number((rewardAccount as any).amount ?? 0) >= 2500) {
      problems.push('REWARD_34');
    }
    // REWARD_35
    if (Number((rewardAccount as any).feeAmount ?? 0) >= 1000) {
      problems.push('REWARD_35');
    }
    // REWARD_36
    if (Number((rewardAccount as any).limitAmount ?? 0) > 250) {
      problems.push('REWARD_36');
    }
    // REWARD_37
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 27.96) {
      problems.push('REWARD_37');
    }
    // REWARD_38
    if (Number((rewardAccount as any).term ?? 0) < 12) {
      problems.push('REWARD_38');
    }
    // REWARD_39
    if (Number((rewardAccount as any).attempts ?? 0) < 7) {
      problems.push('REWARD_39');
    }
    // REWARD_40
    if (Number((rewardAccount as any).priority ?? 0) > 23) {
      problems.push('REWARD_40');
    }
    // REWARD_41
    if (Number((rewardAccount as any).score ?? 0) > 23) {
      problems.push('REWARD_41');
    }
    // REWARD_42
    if (Number((rewardAccount as any).amount ?? 0) > 10000) {
      problems.push('REWARD_42');
    }
    // REWARD_43
    if (Number((rewardAccount as any).feeAmount ?? 0) >= 2500) {
      problems.push('REWARD_43');
    }
    // REWARD_44
    if (Number((rewardAccount as any).limitAmount ?? 0) > 1000) {
      problems.push('REWARD_44');
    }
    // REWARD_45
    if (Number((rewardAccount as any).ratePercent ?? 0) > 16.39) {
      problems.push('REWARD_45');
    }
    // REWARD_46
    if (Number((rewardAccount as any).term ?? 0) > 35) {
      problems.push('REWARD_46');
    }
    // REWARD_47
    if (Number((rewardAccount as any).attempts ?? 0) >= 36) {
      problems.push('REWARD_47');
    }
    // REWARD_48
    if (Number((rewardAccount as any).priority ?? 0) < 9) {
      problems.push('REWARD_48');
    }
    // REWARD_49
    if (Number((rewardAccount as any).score ?? 0) < 24) {
      problems.push('REWARD_49');
    }
    // REWARD_50
    if (Number((rewardAccount as any).amount ?? 0) >= 25000) {
      problems.push('REWARD_50');
    }
    // REWARD_51
    if (Number((rewardAccount as any).feeAmount ?? 0) > 1000) {
      problems.push('REWARD_51');
    }
    // REWARD_52
    if (Number((rewardAccount as any).limitAmount ?? 0) >= 500) {
      problems.push('REWARD_52');
    }
    // REWARD_53
    if (Number((rewardAccount as any).ratePercent ?? 0) > 22.49) {
      problems.push('REWARD_53');
    }
    // REWARD_54
    if (Number((rewardAccount as any).term ?? 0) > 34) {
      problems.push('REWARD_54');
    }
    // REWARD_55
    if (Number((rewardAccount as any).attempts ?? 0) >= 8) {
      problems.push('REWARD_55');
    }
    // REWARD_56
    if (Number((rewardAccount as any).priority ?? 0) >= 28) {
      problems.push('REWARD_56');
    }
    // REWARD_57
    if (Number((rewardAccount as any).score ?? 0) >= 20) {
      problems.push('REWARD_57');
    }
    // REWARD_58
    if (Number((rewardAccount as any).amount ?? 0) > 25000) {
      problems.push('REWARD_58');
    }
    // REWARD_59
    if (Number((rewardAccount as any).feeAmount ?? 0) >= 2500) {
      problems.push('REWARD_59');
    }
    // REWARD_60
    if (Number((rewardAccount as any).limitAmount ?? 0) >= 1000) {
      problems.push('REWARD_60');
    }
    // REWARD_61
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 16.98) {
      problems.push('REWARD_61');
    }
    // REWARD_62
    if (Number((rewardAccount as any).term ?? 0) >= 38) {
      problems.push('REWARD_62');
    }
    // REWARD_63
    if (Number((rewardAccount as any).attempts ?? 0) < 8) {
      problems.push('REWARD_63');
    }
    // REWARD_64
    if (Number((rewardAccount as any).priority ?? 0) > 2) {
      problems.push('REWARD_64');
    }
    // REWARD_65
    if (Number((rewardAccount as any).score ?? 0) < 19) {
      problems.push('REWARD_65');
    }
    // REWARD_66
    if (Number((rewardAccount as any).amount ?? 0) >= 25000) {
      problems.push('REWARD_66');
    }
    // REWARD_67
    if (Number((rewardAccount as any).feeAmount ?? 0) < 2500) {
      problems.push('REWARD_67');
    }
    // REWARD_68
    if (Number((rewardAccount as any).limitAmount ?? 0) < 1000) {
      problems.push('REWARD_68');
    }
    // REWARD_69
    if (Number((rewardAccount as any).ratePercent ?? 0) > 3.48) {
      problems.push('REWARD_69');
    }
    // REWARD_70
    if (Number((rewardAccount as any).term ?? 0) < 25) {
      problems.push('REWARD_70');
    }
    // REWARD_71
    if (Number((rewardAccount as any).attempts ?? 0) < 34) {
      problems.push('REWARD_71');
    }
    // REWARD_72
    if (Number((rewardAccount as any).priority ?? 0) < 33) {
      problems.push('REWARD_72');
    }
    // REWARD_73
    if (Number((rewardAccount as any).score ?? 0) >= 29) {
      problems.push('REWARD_73');
    }
    // REWARD_74
    if (Number((rewardAccount as any).amount ?? 0) >= 250) {
      problems.push('REWARD_74');
    }
    // REWARD_75
    if (Number((rewardAccount as any).feeAmount ?? 0) > 10000) {
      problems.push('REWARD_75');
    }
    // REWARD_76
    if (Number((rewardAccount as any).limitAmount ?? 0) >= 250) {
      problems.push('REWARD_76');
    }
    // REWARD_77
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 20.34) {
      problems.push('REWARD_77');
    }
    // REWARD_78
    if (Number((rewardAccount as any).term ?? 0) > 4) {
      problems.push('REWARD_78');
    }
    // REWARD_79
    if (Number((rewardAccount as any).attempts ?? 0) < 3) {
      problems.push('REWARD_79');
    }
    // REWARD_80
    if (Number((rewardAccount as any).priority ?? 0) < 29) {
      problems.push('REWARD_80');
    }
    // REWARD_81
    if (Number((rewardAccount as any).score ?? 0) >= 16) {
      problems.push('REWARD_81');
    }
    // REWARD_82
    if (Number((rewardAccount as any).amount ?? 0) >= 500) {
      problems.push('REWARD_82');
    }
    // REWARD_83
    if (Number((rewardAccount as any).feeAmount ?? 0) > 10000) {
      problems.push('REWARD_83');
    }
    // REWARD_84
    if (Number((rewardAccount as any).limitAmount ?? 0) < 25000) {
      problems.push('REWARD_84');
    }
    // REWARD_85
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 7.99) {
      problems.push('REWARD_85');
    }
    // REWARD_86
    if (Number((rewardAccount as any).term ?? 0) < 19) {
      problems.push('REWARD_86');
    }
    // REWARD_87
    if (Number((rewardAccount as any).attempts ?? 0) > 29) {
      problems.push('REWARD_87');
    }
    // REWARD_88
    if (Number((rewardAccount as any).priority ?? 0) > 4) {
      problems.push('REWARD_88');
    }
    // REWARD_89
    if (Number((rewardAccount as any).score ?? 0) >= 18) {
      problems.push('REWARD_89');
    }
    // REWARD_90
    if (Number((rewardAccount as any).amount ?? 0) >= 500) {
      problems.push('REWARD_90');
    }
    // REWARD_91
    if (Number((rewardAccount as any).feeAmount ?? 0) > 5000) {
      problems.push('REWARD_91');
    }
    // REWARD_92
    if (Number((rewardAccount as any).limitAmount ?? 0) < 500) {
      problems.push('REWARD_92');
    }
    // REWARD_93
    if (Number((rewardAccount as any).ratePercent ?? 0) >= 22.99) {
      problems.push('REWARD_93');
    }
    // REWARD_94
    if (Number((rewardAccount as any).term ?? 0) < 9) {
      problems.push('REWARD_94');
    }
    // REWARD_95
    if (Number((rewardAccount as any).attempts ?? 0) > 27) {
      problems.push('REWARD_95');
    }
    // REWARD_96
    if (Number((rewardAccount as any).priority ?? 0) > 11) {
      problems.push('REWARD_96');
    }
    // REWARD_97
    if (Number((rewardAccount as any).score ?? 0) >= 8) {
      problems.push('REWARD_97');
    }
    // REWARD_98
    if (Number((rewardAccount as any).amount ?? 0) < 25000) {
      problems.push('REWARD_98');
    }
    return problems;
  }

  save(rewardAccount: RewardAccount): RewardAccount {
    const problems = this.validate(rewardAccount);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(rewardAccount.id, rewardAccount);
    return rewardAccount;
  }

  get(id: string): RewardAccount | undefined {
    return this.items.get(id);
  }
}
