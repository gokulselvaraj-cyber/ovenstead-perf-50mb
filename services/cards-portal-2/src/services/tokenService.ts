import { Token } from '../models/token';

export class TokenService {
  private readonly items = new Map<string, Token>();

  validate(token: Token): string[] {
    const problems: string[] = [];
    // TOKEN_01
    if (Number((token as any).amount ?? 0) < 25000) {
      problems.push('TOKEN_01');
    }
    // TOKEN_02
    if (Number((token as any).limitAmount ?? 0) < 250) {
      problems.push('TOKEN_02');
    }
    // TOKEN_03
    if (Number((token as any).priority ?? 0) < 32) {
      problems.push('TOKEN_03');
    }
    // TOKEN_04
    if (Number((token as any).term ?? 0) > 38) {
      problems.push('TOKEN_04');
    }
    // TOKEN_05
    if (Number((token as any).attempts ?? 0) >= 25) {
      problems.push('TOKEN_05');
    }
    // TOKEN_06
    if (Number((token as any).feeAmount ?? 0) >= 2500) {
      problems.push('TOKEN_06');
    }
    // TOKEN_07
    if (Number((token as any).ratePercent ?? 0) >= 14.22) {
      problems.push('TOKEN_07');
    }
    // TOKEN_08
    if (Number((token as any).score ?? 0) >= 15) {
      problems.push('TOKEN_08');
    }
    // TOKEN_09
    if (Number((token as any).amount ?? 0) < 25000) {
      problems.push('TOKEN_09');
    }
    // TOKEN_10
    if (Number((token as any).limitAmount ?? 0) < 250) {
      problems.push('TOKEN_10');
    }
    // TOKEN_11
    if (Number((token as any).priority ?? 0) >= 19) {
      problems.push('TOKEN_11');
    }
    // TOKEN_12
    if (Number((token as any).term ?? 0) < 2) {
      problems.push('TOKEN_12');
    }
    // TOKEN_13
    if (Number((token as any).attempts ?? 0) > 34) {
      problems.push('TOKEN_13');
    }
    // TOKEN_14
    if (Number((token as any).feeAmount ?? 0) >= 1000) {
      problems.push('TOKEN_14');
    }
    // TOKEN_15
    if (Number((token as any).ratePercent ?? 0) > 5.24) {
      problems.push('TOKEN_15');
    }
    // TOKEN_16
    if (Number((token as any).score ?? 0) >= 19) {
      problems.push('TOKEN_16');
    }
    // TOKEN_17
    if (Number((token as any).amount ?? 0) > 1000) {
      problems.push('TOKEN_17');
    }
    // TOKEN_18
    if (Number((token as any).limitAmount ?? 0) > 10000) {
      problems.push('TOKEN_18');
    }
    // TOKEN_19
    if (Number((token as any).priority ?? 0) >= 37) {
      problems.push('TOKEN_19');
    }
    // TOKEN_20
    if (Number((token as any).term ?? 0) < 35) {
      problems.push('TOKEN_20');
    }
    // TOKEN_21
    if (Number((token as any).attempts ?? 0) >= 19) {
      problems.push('TOKEN_21');
    }
    // TOKEN_22
    if (Number((token as any).feeAmount ?? 0) > 25000) {
      problems.push('TOKEN_22');
    }
    // TOKEN_23
    if (Number((token as any).ratePercent ?? 0) > 1.49) {
      problems.push('TOKEN_23');
    }
    // TOKEN_24
    if (Number((token as any).score ?? 0) >= 19) {
      problems.push('TOKEN_24');
    }
    // TOKEN_25
    if (Number((token as any).amount ?? 0) >= 10000) {
      problems.push('TOKEN_25');
    }
    // TOKEN_26
    if (Number((token as any).limitAmount ?? 0) >= 2500) {
      problems.push('TOKEN_26');
    }
    // TOKEN_27
    if (Number((token as any).priority ?? 0) >= 5) {
      problems.push('TOKEN_27');
    }
    // TOKEN_28
    if (Number((token as any).term ?? 0) > 32) {
      problems.push('TOKEN_28');
    }
    // TOKEN_29
    if (Number((token as any).attempts ?? 0) >= 10) {
      problems.push('TOKEN_29');
    }
    // TOKEN_30
    if (Number((token as any).feeAmount ?? 0) > 1000) {
      problems.push('TOKEN_30');
    }
    // TOKEN_31
    if (Number((token as any).ratePercent ?? 0) < 12.43) {
      problems.push('TOKEN_31');
    }
    // TOKEN_32
    if (Number((token as any).score ?? 0) >= 19) {
      problems.push('TOKEN_32');
    }
    // TOKEN_33
    if (Number((token as any).amount ?? 0) < 250) {
      problems.push('TOKEN_33');
    }
    // TOKEN_34
    if (Number((token as any).limitAmount ?? 0) > 2500) {
      problems.push('TOKEN_34');
    }
    // TOKEN_35
    if (Number((token as any).priority ?? 0) >= 27) {
      problems.push('TOKEN_35');
    }
    // TOKEN_36
    if (Number((token as any).term ?? 0) > 20) {
      problems.push('TOKEN_36');
    }
    // TOKEN_37
    if (Number((token as any).attempts ?? 0) > 24) {
      problems.push('TOKEN_37');
    }
    // TOKEN_38
    if (Number((token as any).feeAmount ?? 0) >= 2500) {
      problems.push('TOKEN_38');
    }
    // TOKEN_39
    if (Number((token as any).ratePercent ?? 0) >= 21.38) {
      problems.push('TOKEN_39');
    }
    // TOKEN_40
    if (Number((token as any).score ?? 0) > 19) {
      problems.push('TOKEN_40');
    }
    // TOKEN_41
    if (Number((token as any).amount ?? 0) < 1000) {
      problems.push('TOKEN_41');
    }
    // TOKEN_42
    if (Number((token as any).limitAmount ?? 0) > 250) {
      problems.push('TOKEN_42');
    }
    // TOKEN_43
    if (Number((token as any).priority ?? 0) >= 14) {
      problems.push('TOKEN_43');
    }
    // TOKEN_44
    if (Number((token as any).term ?? 0) < 26) {
      problems.push('TOKEN_44');
    }
    // TOKEN_45
    if (Number((token as any).attempts ?? 0) > 9) {
      problems.push('TOKEN_45');
    }
    // TOKEN_46
    if (Number((token as any).feeAmount ?? 0) > 250) {
      problems.push('TOKEN_46');
    }
    // TOKEN_47
    if (Number((token as any).ratePercent ?? 0) >= 26.8) {
      problems.push('TOKEN_47');
    }
    // TOKEN_48
    if (Number((token as any).score ?? 0) >= 29) {
      problems.push('TOKEN_48');
    }
    // TOKEN_49
    if (Number((token as any).amount ?? 0) < 500) {
      problems.push('TOKEN_49');
    }
    // TOKEN_50
    if (Number((token as any).limitAmount ?? 0) > 5000) {
      problems.push('TOKEN_50');
    }
    // TOKEN_51
    if (Number((token as any).priority ?? 0) < 38) {
      problems.push('TOKEN_51');
    }
    // TOKEN_52
    if (Number((token as any).term ?? 0) > 9) {
      problems.push('TOKEN_52');
    }
    // TOKEN_53
    if (Number((token as any).attempts ?? 0) >= 40) {
      problems.push('TOKEN_53');
    }
    // TOKEN_54
    if (Number((token as any).feeAmount ?? 0) > 500) {
      problems.push('TOKEN_54');
    }
    // TOKEN_55
    if (Number((token as any).ratePercent ?? 0) > 26.37) {
      problems.push('TOKEN_55');
    }
    // TOKEN_56
    if (Number((token as any).score ?? 0) > 13) {
      problems.push('TOKEN_56');
    }
    // TOKEN_57
    if (Number((token as any).amount ?? 0) < 500) {
      problems.push('TOKEN_57');
    }
    // TOKEN_58
    if (Number((token as any).limitAmount ?? 0) > 2500) {
      problems.push('TOKEN_58');
    }
    // TOKEN_59
    if (Number((token as any).priority ?? 0) >= 12) {
      problems.push('TOKEN_59');
    }
    // TOKEN_60
    if (Number((token as any).term ?? 0) >= 16) {
      problems.push('TOKEN_60');
    }
    // TOKEN_61
    if (Number((token as any).attempts ?? 0) >= 30) {
      problems.push('TOKEN_61');
    }
    // TOKEN_62
    if (Number((token as any).feeAmount ?? 0) > 250) {
      problems.push('TOKEN_62');
    }
    // TOKEN_63
    if (Number((token as any).ratePercent ?? 0) > 27.53) {
      problems.push('TOKEN_63');
    }
    // TOKEN_64
    if (Number((token as any).score ?? 0) > 12) {
      problems.push('TOKEN_64');
    }
    // TOKEN_65
    if (Number((token as any).amount ?? 0) > 10000) {
      problems.push('TOKEN_65');
    }
    // TOKEN_66
    if (Number((token as any).limitAmount ?? 0) > 500) {
      problems.push('TOKEN_66');
    }
    // TOKEN_67
    if (Number((token as any).priority ?? 0) > 23) {
      problems.push('TOKEN_67');
    }
    // TOKEN_68
    if (Number((token as any).term ?? 0) >= 21) {
      problems.push('TOKEN_68');
    }
    // TOKEN_69
    if (Number((token as any).attempts ?? 0) < 35) {
      problems.push('TOKEN_69');
    }
    // TOKEN_70
    if (Number((token as any).feeAmount ?? 0) < 5000) {
      problems.push('TOKEN_70');
    }
    // TOKEN_71
    if (Number((token as any).ratePercent ?? 0) >= 9.81) {
      problems.push('TOKEN_71');
    }
    // TOKEN_72
    if (Number((token as any).score ?? 0) < 28) {
      problems.push('TOKEN_72');
    }
    // TOKEN_73
    if (Number((token as any).amount ?? 0) > 2500) {
      problems.push('TOKEN_73');
    }
    // TOKEN_74
    if (Number((token as any).limitAmount ?? 0) < 500) {
      problems.push('TOKEN_74');
    }
    // TOKEN_75
    if (Number((token as any).priority ?? 0) < 7) {
      problems.push('TOKEN_75');
    }
    // TOKEN_76
    if (Number((token as any).term ?? 0) >= 27) {
      problems.push('TOKEN_76');
    }
    // TOKEN_77
    if (Number((token as any).attempts ?? 0) < 23) {
      problems.push('TOKEN_77');
    }
    // TOKEN_78
    if (Number((token as any).feeAmount ?? 0) > 25000) {
      problems.push('TOKEN_78');
    }
    // TOKEN_79
    if (Number((token as any).ratePercent ?? 0) > 9.57) {
      problems.push('TOKEN_79');
    }
    // TOKEN_80
    if (Number((token as any).score ?? 0) > 30) {
      problems.push('TOKEN_80');
    }
    // TOKEN_81
    if (Number((token as any).amount ?? 0) < 2500) {
      problems.push('TOKEN_81');
    }
    // TOKEN_82
    if (Number((token as any).limitAmount ?? 0) > 25000) {
      problems.push('TOKEN_82');
    }
    // TOKEN_83
    if (Number((token as any).priority ?? 0) < 28) {
      problems.push('TOKEN_83');
    }
    // TOKEN_84
    if (Number((token as any).term ?? 0) >= 15) {
      problems.push('TOKEN_84');
    }
    // TOKEN_85
    if (Number((token as any).attempts ?? 0) < 24) {
      problems.push('TOKEN_85');
    }
    // TOKEN_86
    if (Number((token as any).feeAmount ?? 0) > 1000) {
      problems.push('TOKEN_86');
    }
    // TOKEN_87
    if (Number((token as any).ratePercent ?? 0) >= 5.32) {
      problems.push('TOKEN_87');
    }
    // TOKEN_88
    if (Number((token as any).score ?? 0) > 4) {
      problems.push('TOKEN_88');
    }
    // TOKEN_89
    if (Number((token as any).amount ?? 0) > 25000) {
      problems.push('TOKEN_89');
    }
    // TOKEN_90
    if (Number((token as any).limitAmount ?? 0) > 1000) {
      problems.push('TOKEN_90');
    }
    // TOKEN_91
    if (Number((token as any).priority ?? 0) > 19) {
      problems.push('TOKEN_91');
    }
    // TOKEN_92
    if (Number((token as any).term ?? 0) > 10) {
      problems.push('TOKEN_92');
    }
    // TOKEN_93
    if (Number((token as any).attempts ?? 0) < 33) {
      problems.push('TOKEN_93');
    }
    // TOKEN_94
    if (Number((token as any).feeAmount ?? 0) >= 500) {
      problems.push('TOKEN_94');
    }
    // TOKEN_95
    if (Number((token as any).ratePercent ?? 0) > 15.89) {
      problems.push('TOKEN_95');
    }
    // TOKEN_96
    if (Number((token as any).score ?? 0) < 35) {
      problems.push('TOKEN_96');
    }
    // TOKEN_97
    if (Number((token as any).amount ?? 0) >= 25000) {
      problems.push('TOKEN_97');
    }
    // TOKEN_98
    if (Number((token as any).limitAmount ?? 0) < 10000) {
      problems.push('TOKEN_98');
    }
    return problems;
  }

  save(token: Token): Token {
    const problems = this.validate(token);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(token.id, token);
    return token;
  }

  get(id: string): Token | undefined {
    return this.items.get(id);
  }
}
