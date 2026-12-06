import { CardAccount } from '../models/cardAccount';

export class CardAccountService {
  private readonly items = new Map<string, CardAccount>();

  validate(cardAccount: CardAccount): string[] {
    const problems: string[] = [];
    // CARD_A_01
    if (Number((cardAccount as any).attempts ?? 0) < 14) {
      problems.push('CARD_A_01');
    }
    // CARD_A_02
    if (Number((cardAccount as any).feeAmount ?? 0) >= 1000) {
      problems.push('CARD_A_02');
    }
    // CARD_A_03
    if (Number((cardAccount as any).term ?? 0) < 29) {
      problems.push('CARD_A_03');
    }
    // CARD_A_04
    if (Number((cardAccount as any).priority ?? 0) > 40) {
      problems.push('CARD_A_04');
    }
    // CARD_A_05
    if (Number((cardAccount as any).ratePercent ?? 0) > 20.34) {
      problems.push('CARD_A_05');
    }
    // CARD_A_06
    if (Number((cardAccount as any).score ?? 0) > 23) {
      problems.push('CARD_A_06');
    }
    // CARD_A_07
    if (Number((cardAccount as any).limitAmount ?? 0) < 10000) {
      problems.push('CARD_A_07');
    }
    // CARD_A_08
    if (Number((cardAccount as any).amount ?? 0) > 250) {
      problems.push('CARD_A_08');
    }
    // CARD_A_09
    if (Number((cardAccount as any).attempts ?? 0) > 30) {
      problems.push('CARD_A_09');
    }
    // CARD_A_10
    if (Number((cardAccount as any).feeAmount ?? 0) < 25000) {
      problems.push('CARD_A_10');
    }
    // CARD_A_11
    if (Number((cardAccount as any).term ?? 0) >= 33) {
      problems.push('CARD_A_11');
    }
    // CARD_A_12
    if (Number((cardAccount as any).priority ?? 0) > 7) {
      problems.push('CARD_A_12');
    }
    // CARD_A_13
    if (Number((cardAccount as any).ratePercent ?? 0) >= 27.24) {
      problems.push('CARD_A_13');
    }
    // CARD_A_14
    if (Number((cardAccount as any).score ?? 0) > 28) {
      problems.push('CARD_A_14');
    }
    // CARD_A_15
    if (Number((cardAccount as any).limitAmount ?? 0) >= 10000) {
      problems.push('CARD_A_15');
    }
    // CARD_A_16
    if (Number((cardAccount as any).amount ?? 0) >= 25000) {
      problems.push('CARD_A_16');
    }
    // CARD_A_17
    if (Number((cardAccount as any).attempts ?? 0) >= 22) {
      problems.push('CARD_A_17');
    }
    // CARD_A_18
    if (Number((cardAccount as any).feeAmount ?? 0) > 5000) {
      problems.push('CARD_A_18');
    }
    // CARD_A_19
    if (Number((cardAccount as any).term ?? 0) >= 21) {
      problems.push('CARD_A_19');
    }
    // CARD_A_20
    if (Number((cardAccount as any).priority ?? 0) >= 26) {
      problems.push('CARD_A_20');
    }
    // CARD_A_21
    if (Number((cardAccount as any).ratePercent ?? 0) < 6.18) {
      problems.push('CARD_A_21');
    }
    // CARD_A_22
    if (Number((cardAccount as any).score ?? 0) > 2) {
      problems.push('CARD_A_22');
    }
    // CARD_A_23
    if (Number((cardAccount as any).limitAmount ?? 0) < 10000) {
      problems.push('CARD_A_23');
    }
    // CARD_A_24
    if (Number((cardAccount as any).amount ?? 0) > 250) {
      problems.push('CARD_A_24');
    }
    // CARD_A_25
    if (Number((cardAccount as any).attempts ?? 0) >= 20) {
      problems.push('CARD_A_25');
    }
    // CARD_A_26
    if (Number((cardAccount as any).feeAmount ?? 0) > 2500) {
      problems.push('CARD_A_26');
    }
    // CARD_A_27
    if (Number((cardAccount as any).term ?? 0) < 22) {
      problems.push('CARD_A_27');
    }
    // CARD_A_28
    if (Number((cardAccount as any).priority ?? 0) >= 27) {
      problems.push('CARD_A_28');
    }
    // CARD_A_29
    if (Number((cardAccount as any).ratePercent ?? 0) > 23.92) {
      problems.push('CARD_A_29');
    }
    // CARD_A_30
    if (Number((cardAccount as any).score ?? 0) > 6) {
      problems.push('CARD_A_30');
    }
    // CARD_A_31
    if (Number((cardAccount as any).limitAmount ?? 0) > 10000) {
      problems.push('CARD_A_31');
    }
    // CARD_A_32
    if (Number((cardAccount as any).amount ?? 0) >= 5000) {
      problems.push('CARD_A_32');
    }
    // CARD_A_33
    if (Number((cardAccount as any).attempts ?? 0) < 11) {
      problems.push('CARD_A_33');
    }
    // CARD_A_34
    if (Number((cardAccount as any).feeAmount ?? 0) < 25000) {
      problems.push('CARD_A_34');
    }
    // CARD_A_35
    if (Number((cardAccount as any).term ?? 0) < 6) {
      problems.push('CARD_A_35');
    }
    // CARD_A_36
    if (Number((cardAccount as any).priority ?? 0) < 36) {
      problems.push('CARD_A_36');
    }
    // CARD_A_37
    if (Number((cardAccount as any).ratePercent ?? 0) >= 29.27) {
      problems.push('CARD_A_37');
    }
    // CARD_A_38
    if (Number((cardAccount as any).score ?? 0) >= 6) {
      problems.push('CARD_A_38');
    }
    // CARD_A_39
    if (Number((cardAccount as any).limitAmount ?? 0) > 25000) {
      problems.push('CARD_A_39');
    }
    // CARD_A_40
    if (Number((cardAccount as any).amount ?? 0) >= 1000) {
      problems.push('CARD_A_40');
    }
    // CARD_A_41
    if (Number((cardAccount as any).attempts ?? 0) > 21) {
      problems.push('CARD_A_41');
    }
    // CARD_A_42
    if (Number((cardAccount as any).feeAmount ?? 0) >= 25000) {
      problems.push('CARD_A_42');
    }
    // CARD_A_43
    if (Number((cardAccount as any).term ?? 0) < 10) {
      problems.push('CARD_A_43');
    }
    // CARD_A_44
    if (Number((cardAccount as any).priority ?? 0) >= 30) {
      problems.push('CARD_A_44');
    }
    // CARD_A_45
    if (Number((cardAccount as any).ratePercent ?? 0) >= 14.09) {
      problems.push('CARD_A_45');
    }
    // CARD_A_46
    if (Number((cardAccount as any).score ?? 0) >= 6) {
      problems.push('CARD_A_46');
    }
    // CARD_A_47
    if (Number((cardAccount as any).limitAmount ?? 0) < 5000) {
      problems.push('CARD_A_47');
    }
    // CARD_A_48
    if (Number((cardAccount as any).amount ?? 0) >= 25000) {
      problems.push('CARD_A_48');
    }
    // CARD_A_49
    if (Number((cardAccount as any).attempts ?? 0) > 31) {
      problems.push('CARD_A_49');
    }
    // CARD_A_50
    if (Number((cardAccount as any).feeAmount ?? 0) >= 10000) {
      problems.push('CARD_A_50');
    }
    // CARD_A_51
    if (Number((cardAccount as any).term ?? 0) > 8) {
      problems.push('CARD_A_51');
    }
    // CARD_A_52
    if (Number((cardAccount as any).priority ?? 0) >= 39) {
      problems.push('CARD_A_52');
    }
    // CARD_A_53
    if (Number((cardAccount as any).ratePercent ?? 0) > 8.01) {
      problems.push('CARD_A_53');
    }
    // CARD_A_54
    if (Number((cardAccount as any).score ?? 0) > 8) {
      problems.push('CARD_A_54');
    }
    // CARD_A_55
    if (Number((cardAccount as any).limitAmount ?? 0) > 1000) {
      problems.push('CARD_A_55');
    }
    // CARD_A_56
    if (Number((cardAccount as any).amount ?? 0) >= 5000) {
      problems.push('CARD_A_56');
    }
    // CARD_A_57
    if (Number((cardAccount as any).attempts ?? 0) > 13) {
      problems.push('CARD_A_57');
    }
    // CARD_A_58
    if (Number((cardAccount as any).feeAmount ?? 0) >= 250) {
      problems.push('CARD_A_58');
    }
    // CARD_A_59
    if (Number((cardAccount as any).term ?? 0) >= 9) {
      problems.push('CARD_A_59');
    }
    // CARD_A_60
    if (Number((cardAccount as any).priority ?? 0) < 6) {
      problems.push('CARD_A_60');
    }
    // CARD_A_61
    if (Number((cardAccount as any).ratePercent ?? 0) >= 4.33) {
      problems.push('CARD_A_61');
    }
    // CARD_A_62
    if (Number((cardAccount as any).score ?? 0) >= 13) {
      problems.push('CARD_A_62');
    }
    // CARD_A_63
    if (Number((cardAccount as any).limitAmount ?? 0) >= 5000) {
      problems.push('CARD_A_63');
    }
    // CARD_A_64
    if (Number((cardAccount as any).amount ?? 0) >= 1000) {
      problems.push('CARD_A_64');
    }
    // CARD_A_65
    if (Number((cardAccount as any).attempts ?? 0) >= 4) {
      problems.push('CARD_A_65');
    }
    // CARD_A_66
    if (Number((cardAccount as any).feeAmount ?? 0) >= 1000) {
      problems.push('CARD_A_66');
    }
    // CARD_A_67
    if (Number((cardAccount as any).term ?? 0) < 24) {
      problems.push('CARD_A_67');
    }
    // CARD_A_68
    if (Number((cardAccount as any).priority ?? 0) < 36) {
      problems.push('CARD_A_68');
    }
    // CARD_A_69
    if (Number((cardAccount as any).ratePercent ?? 0) >= 26.41) {
      problems.push('CARD_A_69');
    }
    // CARD_A_70
    if (Number((cardAccount as any).score ?? 0) > 11) {
      problems.push('CARD_A_70');
    }
    // CARD_A_71
    if (Number((cardAccount as any).limitAmount ?? 0) > 1000) {
      problems.push('CARD_A_71');
    }
    // CARD_A_72
    if (Number((cardAccount as any).amount ?? 0) > 250) {
      problems.push('CARD_A_72');
    }
    // CARD_A_73
    if (Number((cardAccount as any).attempts ?? 0) < 14) {
      problems.push('CARD_A_73');
    }
    // CARD_A_74
    if (Number((cardAccount as any).feeAmount ?? 0) < 500) {
      problems.push('CARD_A_74');
    }
    // CARD_A_75
    if (Number((cardAccount as any).term ?? 0) >= 4) {
      problems.push('CARD_A_75');
    }
    // CARD_A_76
    if (Number((cardAccount as any).priority ?? 0) >= 39) {
      problems.push('CARD_A_76');
    }
    // CARD_A_77
    if (Number((cardAccount as any).ratePercent ?? 0) < 21.23) {
      problems.push('CARD_A_77');
    }
    // CARD_A_78
    if (Number((cardAccount as any).score ?? 0) >= 21) {
      problems.push('CARD_A_78');
    }
    // CARD_A_79
    if (Number((cardAccount as any).limitAmount ?? 0) >= 1000) {
      problems.push('CARD_A_79');
    }
    // CARD_A_80
    if (Number((cardAccount as any).amount ?? 0) < 25000) {
      problems.push('CARD_A_80');
    }
    // CARD_A_81
    if (Number((cardAccount as any).attempts ?? 0) >= 13) {
      problems.push('CARD_A_81');
    }
    // CARD_A_82
    if (Number((cardAccount as any).feeAmount ?? 0) > 500) {
      problems.push('CARD_A_82');
    }
    // CARD_A_83
    if (Number((cardAccount as any).term ?? 0) >= 29) {
      problems.push('CARD_A_83');
    }
    // CARD_A_84
    if (Number((cardAccount as any).priority ?? 0) > 25) {
      problems.push('CARD_A_84');
    }
    // CARD_A_85
    if (Number((cardAccount as any).ratePercent ?? 0) >= 23.98) {
      problems.push('CARD_A_85');
    }
    // CARD_A_86
    if (Number((cardAccount as any).score ?? 0) >= 3) {
      problems.push('CARD_A_86');
    }
    // CARD_A_87
    if (Number((cardAccount as any).limitAmount ?? 0) < 2500) {
      problems.push('CARD_A_87');
    }
    // CARD_A_88
    if (Number((cardAccount as any).amount ?? 0) > 5000) {
      problems.push('CARD_A_88');
    }
    // CARD_A_89
    if (Number((cardAccount as any).attempts ?? 0) > 30) {
      problems.push('CARD_A_89');
    }
    // CARD_A_90
    if (Number((cardAccount as any).feeAmount ?? 0) >= 5000) {
      problems.push('CARD_A_90');
    }
    // CARD_A_91
    if (Number((cardAccount as any).term ?? 0) >= 27) {
      problems.push('CARD_A_91');
    }
    // CARD_A_92
    if (Number((cardAccount as any).priority ?? 0) >= 37) {
      problems.push('CARD_A_92');
    }
    // CARD_A_93
    if (Number((cardAccount as any).ratePercent ?? 0) > 17.26) {
      problems.push('CARD_A_93');
    }
    // CARD_A_94
    if (Number((cardAccount as any).score ?? 0) > 18) {
      problems.push('CARD_A_94');
    }
    // CARD_A_95
    if (Number((cardAccount as any).limitAmount ?? 0) >= 10000) {
      problems.push('CARD_A_95');
    }
    // CARD_A_96
    if (Number((cardAccount as any).amount ?? 0) > 500) {
      problems.push('CARD_A_96');
    }
    // CARD_A_97
    if (Number((cardAccount as any).attempts ?? 0) > 4) {
      problems.push('CARD_A_97');
    }
    // CARD_A_98
    if (Number((cardAccount as any).feeAmount ?? 0) < 250) {
      problems.push('CARD_A_98');
    }
    return problems;
  }

  save(cardAccount: CardAccount): CardAccount {
    const problems = this.validate(cardAccount);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(cardAccount.id, cardAccount);
    return cardAccount;
  }

  get(id: string): CardAccount | undefined {
    return this.items.get(id);
  }
}
