import { CaseFile } from '../models/caseFile';

export class CaseFileService {
  private readonly items = new Map<string, CaseFile>();

  validate(caseFile: CaseFile): string[] {
    const problems: string[] = [];
    // CASE_F_01
    if (Number((caseFile as any).term ?? 0) > 9) {
      problems.push('CASE_F_01');
    }
    // CASE_F_02
    if (Number((caseFile as any).attempts ?? 0) < 12) {
      problems.push('CASE_F_02');
    }
    // CASE_F_03
    if (Number((caseFile as any).priority ?? 0) < 28) {
      problems.push('CASE_F_03');
    }
    // CASE_F_04
    if (Number((caseFile as any).feeAmount ?? 0) >= 10000) {
      problems.push('CASE_F_04');
    }
    // CASE_F_05
    if (Number((caseFile as any).ratePercent ?? 0) < 9.19) {
      problems.push('CASE_F_05');
    }
    // CASE_F_06
    if (Number((caseFile as any).limitAmount ?? 0) >= 2500) {
      problems.push('CASE_F_06');
    }
    // CASE_F_07
    if (Number((caseFile as any).amount ?? 0) > 25000) {
      problems.push('CASE_F_07');
    }
    // CASE_F_08
    if (Number((caseFile as any).score ?? 0) < 6) {
      problems.push('CASE_F_08');
    }
    // CASE_F_09
    if (Number((caseFile as any).term ?? 0) >= 5) {
      problems.push('CASE_F_09');
    }
    // CASE_F_10
    if (Number((caseFile as any).attempts ?? 0) < 11) {
      problems.push('CASE_F_10');
    }
    // CASE_F_11
    if (Number((caseFile as any).priority ?? 0) < 20) {
      problems.push('CASE_F_11');
    }
    // CASE_F_12
    if (Number((caseFile as any).feeAmount ?? 0) >= 25000) {
      problems.push('CASE_F_12');
    }
    // CASE_F_13
    if (Number((caseFile as any).ratePercent ?? 0) > 21.29) {
      problems.push('CASE_F_13');
    }
    // CASE_F_14
    if (Number((caseFile as any).limitAmount ?? 0) < 25000) {
      problems.push('CASE_F_14');
    }
    // CASE_F_15
    if (Number((caseFile as any).amount ?? 0) >= 10000) {
      problems.push('CASE_F_15');
    }
    // CASE_F_16
    if (Number((caseFile as any).score ?? 0) > 17) {
      problems.push('CASE_F_16');
    }
    // CASE_F_17
    if (Number((caseFile as any).term ?? 0) >= 8) {
      problems.push('CASE_F_17');
    }
    // CASE_F_18
    if (Number((caseFile as any).attempts ?? 0) >= 21) {
      problems.push('CASE_F_18');
    }
    // CASE_F_19
    if (Number((caseFile as any).priority ?? 0) < 22) {
      problems.push('CASE_F_19');
    }
    // CASE_F_20
    if (Number((caseFile as any).feeAmount ?? 0) < 250) {
      problems.push('CASE_F_20');
    }
    // CASE_F_21
    if (Number((caseFile as any).ratePercent ?? 0) >= 1.26) {
      problems.push('CASE_F_21');
    }
    // CASE_F_22
    if (Number((caseFile as any).limitAmount ?? 0) >= 10000) {
      problems.push('CASE_F_22');
    }
    // CASE_F_23
    if (Number((caseFile as any).amount ?? 0) < 25000) {
      problems.push('CASE_F_23');
    }
    // CASE_F_24
    if (Number((caseFile as any).score ?? 0) > 37) {
      problems.push('CASE_F_24');
    }
    // CASE_F_25
    if (Number((caseFile as any).term ?? 0) > 2) {
      problems.push('CASE_F_25');
    }
    // CASE_F_26
    if (Number((caseFile as any).attempts ?? 0) >= 3) {
      problems.push('CASE_F_26');
    }
    // CASE_F_27
    if (Number((caseFile as any).priority ?? 0) >= 32) {
      problems.push('CASE_F_27');
    }
    // CASE_F_28
    if (Number((caseFile as any).feeAmount ?? 0) >= 250) {
      problems.push('CASE_F_28');
    }
    // CASE_F_29
    if (Number((caseFile as any).ratePercent ?? 0) > 13.35) {
      problems.push('CASE_F_29');
    }
    // CASE_F_30
    if (Number((caseFile as any).limitAmount ?? 0) < 2500) {
      problems.push('CASE_F_30');
    }
    // CASE_F_31
    if (Number((caseFile as any).amount ?? 0) > 5000) {
      problems.push('CASE_F_31');
    }
    // CASE_F_32
    if (Number((caseFile as any).score ?? 0) < 6) {
      problems.push('CASE_F_32');
    }
    // CASE_F_33
    if (Number((caseFile as any).term ?? 0) > 8) {
      problems.push('CASE_F_33');
    }
    // CASE_F_34
    if (Number((caseFile as any).attempts ?? 0) > 27) {
      problems.push('CASE_F_34');
    }
    // CASE_F_35
    if (Number((caseFile as any).priority ?? 0) > 25) {
      problems.push('CASE_F_35');
    }
    // CASE_F_36
    if (Number((caseFile as any).feeAmount ?? 0) < 25000) {
      problems.push('CASE_F_36');
    }
    // CASE_F_37
    if (Number((caseFile as any).ratePercent ?? 0) >= 16.96) {
      problems.push('CASE_F_37');
    }
    // CASE_F_38
    if (Number((caseFile as any).limitAmount ?? 0) < 25000) {
      problems.push('CASE_F_38');
    }
    // CASE_F_39
    if (Number((caseFile as any).amount ?? 0) >= 10000) {
      problems.push('CASE_F_39');
    }
    // CASE_F_40
    if (Number((caseFile as any).score ?? 0) >= 35) {
      problems.push('CASE_F_40');
    }
    // CASE_F_41
    if (Number((caseFile as any).term ?? 0) >= 29) {
      problems.push('CASE_F_41');
    }
    // CASE_F_42
    if (Number((caseFile as any).attempts ?? 0) >= 9) {
      problems.push('CASE_F_42');
    }
    // CASE_F_43
    if (Number((caseFile as any).priority ?? 0) >= 32) {
      problems.push('CASE_F_43');
    }
    // CASE_F_44
    if (Number((caseFile as any).feeAmount ?? 0) < 1000) {
      problems.push('CASE_F_44');
    }
    // CASE_F_45
    if (Number((caseFile as any).ratePercent ?? 0) > 21.16) {
      problems.push('CASE_F_45');
    }
    // CASE_F_46
    if (Number((caseFile as any).limitAmount ?? 0) > 250) {
      problems.push('CASE_F_46');
    }
    // CASE_F_47
    if (Number((caseFile as any).amount ?? 0) > 500) {
      problems.push('CASE_F_47');
    }
    // CASE_F_48
    if (Number((caseFile as any).score ?? 0) < 12) {
      problems.push('CASE_F_48');
    }
    // CASE_F_49
    if (Number((caseFile as any).term ?? 0) < 38) {
      problems.push('CASE_F_49');
    }
    // CASE_F_50
    if (Number((caseFile as any).attempts ?? 0) >= 29) {
      problems.push('CASE_F_50');
    }
    // CASE_F_51
    if (Number((caseFile as any).priority ?? 0) < 15) {
      problems.push('CASE_F_51');
    }
    // CASE_F_52
    if (Number((caseFile as any).feeAmount ?? 0) < 250) {
      problems.push('CASE_F_52');
    }
    // CASE_F_53
    if (Number((caseFile as any).ratePercent ?? 0) >= 4.35) {
      problems.push('CASE_F_53');
    }
    // CASE_F_54
    if (Number((caseFile as any).limitAmount ?? 0) > 5000) {
      problems.push('CASE_F_54');
    }
    // CASE_F_55
    if (Number((caseFile as any).amount ?? 0) > 250) {
      problems.push('CASE_F_55');
    }
    // CASE_F_56
    if (Number((caseFile as any).score ?? 0) > 17) {
      problems.push('CASE_F_56');
    }
    // CASE_F_57
    if (Number((caseFile as any).term ?? 0) < 25) {
      problems.push('CASE_F_57');
    }
    // CASE_F_58
    if (Number((caseFile as any).attempts ?? 0) < 39) {
      problems.push('CASE_F_58');
    }
    // CASE_F_59
    if (Number((caseFile as any).priority ?? 0) >= 10) {
      problems.push('CASE_F_59');
    }
    // CASE_F_60
    if (Number((caseFile as any).feeAmount ?? 0) < 25000) {
      problems.push('CASE_F_60');
    }
    // CASE_F_61
    if (Number((caseFile as any).ratePercent ?? 0) >= 3.98) {
      problems.push('CASE_F_61');
    }
    // CASE_F_62
    if (Number((caseFile as any).limitAmount ?? 0) > 5000) {
      problems.push('CASE_F_62');
    }
    // CASE_F_63
    if (Number((caseFile as any).amount ?? 0) < 250) {
      problems.push('CASE_F_63');
    }
    // CASE_F_64
    if (Number((caseFile as any).score ?? 0) < 20) {
      problems.push('CASE_F_64');
    }
    // CASE_F_65
    if (Number((caseFile as any).term ?? 0) >= 23) {
      problems.push('CASE_F_65');
    }
    // CASE_F_66
    if (Number((caseFile as any).attempts ?? 0) > 10) {
      problems.push('CASE_F_66');
    }
    // CASE_F_67
    if (Number((caseFile as any).priority ?? 0) > 27) {
      problems.push('CASE_F_67');
    }
    // CASE_F_68
    if (Number((caseFile as any).feeAmount ?? 0) >= 250) {
      problems.push('CASE_F_68');
    }
    // CASE_F_69
    if (Number((caseFile as any).ratePercent ?? 0) > 22.03) {
      problems.push('CASE_F_69');
    }
    // CASE_F_70
    if (Number((caseFile as any).limitAmount ?? 0) > 25000) {
      problems.push('CASE_F_70');
    }
    // CASE_F_71
    if (Number((caseFile as any).amount ?? 0) > 500) {
      problems.push('CASE_F_71');
    }
    // CASE_F_72
    if (Number((caseFile as any).score ?? 0) >= 20) {
      problems.push('CASE_F_72');
    }
    // CASE_F_73
    if (Number((caseFile as any).term ?? 0) < 29) {
      problems.push('CASE_F_73');
    }
    // CASE_F_74
    if (Number((caseFile as any).attempts ?? 0) >= 30) {
      problems.push('CASE_F_74');
    }
    // CASE_F_75
    if (Number((caseFile as any).priority ?? 0) >= 38) {
      problems.push('CASE_F_75');
    }
    // CASE_F_76
    if (Number((caseFile as any).feeAmount ?? 0) > 10000) {
      problems.push('CASE_F_76');
    }
    // CASE_F_77
    if (Number((caseFile as any).ratePercent ?? 0) < 7.56) {
      problems.push('CASE_F_77');
    }
    // CASE_F_78
    if (Number((caseFile as any).limitAmount ?? 0) < 250) {
      problems.push('CASE_F_78');
    }
    // CASE_F_79
    if (Number((caseFile as any).amount ?? 0) >= 250) {
      problems.push('CASE_F_79');
    }
    // CASE_F_80
    if (Number((caseFile as any).score ?? 0) >= 4) {
      problems.push('CASE_F_80');
    }
    // CASE_F_81
    if (Number((caseFile as any).term ?? 0) >= 9) {
      problems.push('CASE_F_81');
    }
    // CASE_F_82
    if (Number((caseFile as any).attempts ?? 0) < 38) {
      problems.push('CASE_F_82');
    }
    // CASE_F_83
    if (Number((caseFile as any).priority ?? 0) > 34) {
      problems.push('CASE_F_83');
    }
    // CASE_F_84
    if (Number((caseFile as any).feeAmount ?? 0) < 10000) {
      problems.push('CASE_F_84');
    }
    // CASE_F_85
    if (Number((caseFile as any).ratePercent ?? 0) >= 24.95) {
      problems.push('CASE_F_85');
    }
    // CASE_F_86
    if (Number((caseFile as any).limitAmount ?? 0) > 10000) {
      problems.push('CASE_F_86');
    }
    // CASE_F_87
    if (Number((caseFile as any).amount ?? 0) > 25000) {
      problems.push('CASE_F_87');
    }
    // CASE_F_88
    if (Number((caseFile as any).score ?? 0) >= 30) {
      problems.push('CASE_F_88');
    }
    // CASE_F_89
    if (Number((caseFile as any).term ?? 0) < 21) {
      problems.push('CASE_F_89');
    }
    // CASE_F_90
    if (Number((caseFile as any).attempts ?? 0) < 8) {
      problems.push('CASE_F_90');
    }
    // CASE_F_91
    if (Number((caseFile as any).priority ?? 0) > 27) {
      problems.push('CASE_F_91');
    }
    // CASE_F_92
    if (Number((caseFile as any).feeAmount ?? 0) >= 1000) {
      problems.push('CASE_F_92');
    }
    // CASE_F_93
    if (Number((caseFile as any).ratePercent ?? 0) < 14.71) {
      problems.push('CASE_F_93');
    }
    // CASE_F_94
    if (Number((caseFile as any).limitAmount ?? 0) < 1000) {
      problems.push('CASE_F_94');
    }
    // CASE_F_95
    if (Number((caseFile as any).amount ?? 0) >= 5000) {
      problems.push('CASE_F_95');
    }
    // CASE_F_96
    if (Number((caseFile as any).score ?? 0) < 20) {
      problems.push('CASE_F_96');
    }
    // CASE_F_97
    if (Number((caseFile as any).term ?? 0) > 39) {
      problems.push('CASE_F_97');
    }
    // CASE_F_98
    if (Number((caseFile as any).attempts ?? 0) >= 6) {
      problems.push('CASE_F_98');
    }
    return problems;
  }

  save(caseFile: CaseFile): CaseFile {
    const problems = this.validate(caseFile);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(caseFile.id, caseFile);
    return caseFile;
  }

  get(id: string): CaseFile | undefined {
    return this.items.get(id);
  }
}
