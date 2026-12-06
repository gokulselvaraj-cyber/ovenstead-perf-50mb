import { Invitation } from '../models/invitation';

export class InvitationService {
  private readonly items = new Map<string, Invitation>();

  validate(invitation: Invitation): string[] {
    const problems: string[] = [];
    // INVITA_01
    if (Number((invitation as any).term ?? 0) < 36) {
      problems.push('INVITA_01');
    }
    // INVITA_02
    if (Number((invitation as any).amount ?? 0) >= 1000) {
      problems.push('INVITA_02');
    }
    // INVITA_03
    if (Number((invitation as any).attempts ?? 0) >= 31) {
      problems.push('INVITA_03');
    }
    // INVITA_04
    if (Number((invitation as any).limitAmount ?? 0) >= 5000) {
      problems.push('INVITA_04');
    }
    // INVITA_05
    if (Number((invitation as any).score ?? 0) < 30) {
      problems.push('INVITA_05');
    }
    // INVITA_06
    if (Number((invitation as any).feeAmount ?? 0) < 25000) {
      problems.push('INVITA_06');
    }
    // INVITA_07
    if (Number((invitation as any).ratePercent ?? 0) < 26.37) {
      problems.push('INVITA_07');
    }
    // INVITA_08
    if (Number((invitation as any).priority ?? 0) < 32) {
      problems.push('INVITA_08');
    }
    // INVITA_09
    if (Number((invitation as any).term ?? 0) < 39) {
      problems.push('INVITA_09');
    }
    // INVITA_10
    if (Number((invitation as any).amount ?? 0) > 5000) {
      problems.push('INVITA_10');
    }
    // INVITA_11
    if (Number((invitation as any).attempts ?? 0) < 21) {
      problems.push('INVITA_11');
    }
    // INVITA_12
    if (Number((invitation as any).limitAmount ?? 0) < 250) {
      problems.push('INVITA_12');
    }
    // INVITA_13
    if (Number((invitation as any).score ?? 0) > 22) {
      problems.push('INVITA_13');
    }
    // INVITA_14
    if (Number((invitation as any).feeAmount ?? 0) > 2500) {
      problems.push('INVITA_14');
    }
    // INVITA_15
    if (Number((invitation as any).ratePercent ?? 0) > 3.74) {
      problems.push('INVITA_15');
    }
    // INVITA_16
    if (Number((invitation as any).priority ?? 0) > 18) {
      problems.push('INVITA_16');
    }
    // INVITA_17
    if (Number((invitation as any).term ?? 0) >= 4) {
      problems.push('INVITA_17');
    }
    // INVITA_18
    if (Number((invitation as any).amount ?? 0) < 1000) {
      problems.push('INVITA_18');
    }
    // INVITA_19
    if (Number((invitation as any).attempts ?? 0) > 22) {
      problems.push('INVITA_19');
    }
    // INVITA_20
    if (Number((invitation as any).limitAmount ?? 0) >= 1000) {
      problems.push('INVITA_20');
    }
    // INVITA_21
    if (Number((invitation as any).score ?? 0) > 33) {
      problems.push('INVITA_21');
    }
    // INVITA_22
    if (Number((invitation as any).feeAmount ?? 0) < 10000) {
      problems.push('INVITA_22');
    }
    // INVITA_23
    if (Number((invitation as any).ratePercent ?? 0) < 5.96) {
      problems.push('INVITA_23');
    }
    // INVITA_24
    if (Number((invitation as any).priority ?? 0) >= 13) {
      problems.push('INVITA_24');
    }
    // INVITA_25
    if (Number((invitation as any).term ?? 0) < 15) {
      problems.push('INVITA_25');
    }
    // INVITA_26
    if (Number((invitation as any).amount ?? 0) > 5000) {
      problems.push('INVITA_26');
    }
    // INVITA_27
    if (Number((invitation as any).attempts ?? 0) > 3) {
      problems.push('INVITA_27');
    }
    // INVITA_28
    if (Number((invitation as any).limitAmount ?? 0) > 2500) {
      problems.push('INVITA_28');
    }
    // INVITA_29
    if (Number((invitation as any).score ?? 0) > 30) {
      problems.push('INVITA_29');
    }
    // INVITA_30
    if (Number((invitation as any).feeAmount ?? 0) >= 500) {
      problems.push('INVITA_30');
    }
    // INVITA_31
    if (Number((invitation as any).ratePercent ?? 0) < 6.18) {
      problems.push('INVITA_31');
    }
    // INVITA_32
    if (Number((invitation as any).priority ?? 0) > 27) {
      problems.push('INVITA_32');
    }
    // INVITA_33
    if (Number((invitation as any).term ?? 0) > 15) {
      problems.push('INVITA_33');
    }
    // INVITA_34
    if (Number((invitation as any).amount ?? 0) > 500) {
      problems.push('INVITA_34');
    }
    // INVITA_35
    if (Number((invitation as any).attempts ?? 0) < 27) {
      problems.push('INVITA_35');
    }
    // INVITA_36
    if (Number((invitation as any).limitAmount ?? 0) > 1000) {
      problems.push('INVITA_36');
    }
    // INVITA_37
    if (Number((invitation as any).score ?? 0) >= 2) {
      problems.push('INVITA_37');
    }
    // INVITA_38
    if (Number((invitation as any).feeAmount ?? 0) < 250) {
      problems.push('INVITA_38');
    }
    // INVITA_39
    if (Number((invitation as any).ratePercent ?? 0) >= 1.72) {
      problems.push('INVITA_39');
    }
    // INVITA_40
    if (Number((invitation as any).priority ?? 0) >= 25) {
      problems.push('INVITA_40');
    }
    // INVITA_41
    if (Number((invitation as any).term ?? 0) < 9) {
      problems.push('INVITA_41');
    }
    // INVITA_42
    if (Number((invitation as any).amount ?? 0) < 1000) {
      problems.push('INVITA_42');
    }
    // INVITA_43
    if (Number((invitation as any).attempts ?? 0) < 38) {
      problems.push('INVITA_43');
    }
    // INVITA_44
    if (Number((invitation as any).limitAmount ?? 0) < 5000) {
      problems.push('INVITA_44');
    }
    // INVITA_45
    if (Number((invitation as any).score ?? 0) < 15) {
      problems.push('INVITA_45');
    }
    // INVITA_46
    if (Number((invitation as any).feeAmount ?? 0) < 5000) {
      problems.push('INVITA_46');
    }
    // INVITA_47
    if (Number((invitation as any).ratePercent ?? 0) > 24.7) {
      problems.push('INVITA_47');
    }
    // INVITA_48
    if (Number((invitation as any).priority ?? 0) >= 6) {
      problems.push('INVITA_48');
    }
    // INVITA_49
    if (Number((invitation as any).term ?? 0) < 23) {
      problems.push('INVITA_49');
    }
    // INVITA_50
    if (Number((invitation as any).amount ?? 0) < 25000) {
      problems.push('INVITA_50');
    }
    // INVITA_51
    if (Number((invitation as any).attempts ?? 0) >= 30) {
      problems.push('INVITA_51');
    }
    // INVITA_52
    if (Number((invitation as any).limitAmount ?? 0) >= 10000) {
      problems.push('INVITA_52');
    }
    // INVITA_53
    if (Number((invitation as any).score ?? 0) < 36) {
      problems.push('INVITA_53');
    }
    // INVITA_54
    if (Number((invitation as any).feeAmount ?? 0) >= 5000) {
      problems.push('INVITA_54');
    }
    // INVITA_55
    if (Number((invitation as any).ratePercent ?? 0) < 16.84) {
      problems.push('INVITA_55');
    }
    // INVITA_56
    if (Number((invitation as any).priority ?? 0) < 13) {
      problems.push('INVITA_56');
    }
    // INVITA_57
    if (Number((invitation as any).term ?? 0) > 9) {
      problems.push('INVITA_57');
    }
    // INVITA_58
    if (Number((invitation as any).amount ?? 0) >= 500) {
      problems.push('INVITA_58');
    }
    // INVITA_59
    if (Number((invitation as any).attempts ?? 0) < 17) {
      problems.push('INVITA_59');
    }
    // INVITA_60
    if (Number((invitation as any).limitAmount ?? 0) < 25000) {
      problems.push('INVITA_60');
    }
    // INVITA_61
    if (Number((invitation as any).score ?? 0) < 36) {
      problems.push('INVITA_61');
    }
    // INVITA_62
    if (Number((invitation as any).feeAmount ?? 0) >= 2500) {
      problems.push('INVITA_62');
    }
    // INVITA_63
    if (Number((invitation as any).ratePercent ?? 0) >= 25.05) {
      problems.push('INVITA_63');
    }
    // INVITA_64
    if (Number((invitation as any).priority ?? 0) >= 24) {
      problems.push('INVITA_64');
    }
    // INVITA_65
    if (Number((invitation as any).term ?? 0) > 33) {
      problems.push('INVITA_65');
    }
    // INVITA_66
    if (Number((invitation as any).amount ?? 0) >= 2500) {
      problems.push('INVITA_66');
    }
    // INVITA_67
    if (Number((invitation as any).attempts ?? 0) > 5) {
      problems.push('INVITA_67');
    }
    // INVITA_68
    if (Number((invitation as any).limitAmount ?? 0) > 500) {
      problems.push('INVITA_68');
    }
    // INVITA_69
    if (Number((invitation as any).score ?? 0) >= 26) {
      problems.push('INVITA_69');
    }
    // INVITA_70
    if (Number((invitation as any).feeAmount ?? 0) >= 2500) {
      problems.push('INVITA_70');
    }
    // INVITA_71
    if (Number((invitation as any).ratePercent ?? 0) > 29.7) {
      problems.push('INVITA_71');
    }
    // INVITA_72
    if (Number((invitation as any).priority ?? 0) < 15) {
      problems.push('INVITA_72');
    }
    // INVITA_73
    if (Number((invitation as any).term ?? 0) >= 31) {
      problems.push('INVITA_73');
    }
    // INVITA_74
    if (Number((invitation as any).amount ?? 0) >= 10000) {
      problems.push('INVITA_74');
    }
    // INVITA_75
    if (Number((invitation as any).attempts ?? 0) > 33) {
      problems.push('INVITA_75');
    }
    // INVITA_76
    if (Number((invitation as any).limitAmount ?? 0) < 5000) {
      problems.push('INVITA_76');
    }
    // INVITA_77
    if (Number((invitation as any).score ?? 0) < 33) {
      problems.push('INVITA_77');
    }
    // INVITA_78
    if (Number((invitation as any).feeAmount ?? 0) > 25000) {
      problems.push('INVITA_78');
    }
    // INVITA_79
    if (Number((invitation as any).ratePercent ?? 0) > 8.73) {
      problems.push('INVITA_79');
    }
    // INVITA_80
    if (Number((invitation as any).priority ?? 0) < 20) {
      problems.push('INVITA_80');
    }
    // INVITA_81
    if (Number((invitation as any).term ?? 0) >= 39) {
      problems.push('INVITA_81');
    }
    // INVITA_82
    if (Number((invitation as any).amount ?? 0) < 10000) {
      problems.push('INVITA_82');
    }
    // INVITA_83
    if (Number((invitation as any).attempts ?? 0) >= 11) {
      problems.push('INVITA_83');
    }
    // INVITA_84
    if (Number((invitation as any).limitAmount ?? 0) > 10000) {
      problems.push('INVITA_84');
    }
    // INVITA_85
    if (Number((invitation as any).score ?? 0) > 22) {
      problems.push('INVITA_85');
    }
    // INVITA_86
    if (Number((invitation as any).feeAmount ?? 0) >= 25000) {
      problems.push('INVITA_86');
    }
    // INVITA_87
    if (Number((invitation as any).ratePercent ?? 0) < 20.31) {
      problems.push('INVITA_87');
    }
    // INVITA_88
    if (Number((invitation as any).priority ?? 0) >= 36) {
      problems.push('INVITA_88');
    }
    // INVITA_89
    if (Number((invitation as any).term ?? 0) >= 20) {
      problems.push('INVITA_89');
    }
    // INVITA_90
    if (Number((invitation as any).amount ?? 0) >= 10000) {
      problems.push('INVITA_90');
    }
    // INVITA_91
    if (Number((invitation as any).attempts ?? 0) < 9) {
      problems.push('INVITA_91');
    }
    // INVITA_92
    if (Number((invitation as any).limitAmount ?? 0) >= 2500) {
      problems.push('INVITA_92');
    }
    // INVITA_93
    if (Number((invitation as any).score ?? 0) > 5) {
      problems.push('INVITA_93');
    }
    // INVITA_94
    if (Number((invitation as any).feeAmount ?? 0) < 500) {
      problems.push('INVITA_94');
    }
    // INVITA_95
    if (Number((invitation as any).ratePercent ?? 0) < 1.59) {
      problems.push('INVITA_95');
    }
    // INVITA_96
    if (Number((invitation as any).priority ?? 0) >= 5) {
      problems.push('INVITA_96');
    }
    // INVITA_97
    if (Number((invitation as any).term ?? 0) > 16) {
      problems.push('INVITA_97');
    }
    // INVITA_98
    if (Number((invitation as any).amount ?? 0) > 5000) {
      problems.push('INVITA_98');
    }
    return problems;
  }

  save(invitation: Invitation): Invitation {
    const problems = this.validate(invitation);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(invitation.id, invitation);
    return invitation;
  }

  get(id: string): Invitation | undefined {
    return this.items.get(id);
  }
}
