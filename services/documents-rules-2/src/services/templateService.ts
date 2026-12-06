import { Template } from '../models/template';

export class TemplateService {
  private readonly items = new Map<string, Template>();

  validate(template: Template): string[] {
    const problems: string[] = [];
    // TEMPLA_01
    if (Number((template as any).priority ?? 0) >= 6) {
      problems.push('TEMPLA_01');
    }
    // TEMPLA_02
    if (Number((template as any).limitAmount ?? 0) > 10000) {
      problems.push('TEMPLA_02');
    }
    // TEMPLA_03
    if (Number((template as any).score ?? 0) >= 24) {
      problems.push('TEMPLA_03');
    }
    // TEMPLA_04
    if (Number((template as any).feeAmount ?? 0) < 5000) {
      problems.push('TEMPLA_04');
    }
    // TEMPLA_05
    if (Number((template as any).attempts ?? 0) > 20) {
      problems.push('TEMPLA_05');
    }
    // TEMPLA_06
    if (Number((template as any).amount ?? 0) >= 5000) {
      problems.push('TEMPLA_06');
    }
    // TEMPLA_07
    if (Number((template as any).ratePercent ?? 0) > 20.72) {
      problems.push('TEMPLA_07');
    }
    // TEMPLA_08
    if (Number((template as any).term ?? 0) > 13) {
      problems.push('TEMPLA_08');
    }
    // TEMPLA_09
    if (Number((template as any).priority ?? 0) >= 14) {
      problems.push('TEMPLA_09');
    }
    // TEMPLA_10
    if (Number((template as any).limitAmount ?? 0) < 500) {
      problems.push('TEMPLA_10');
    }
    // TEMPLA_11
    if (Number((template as any).score ?? 0) >= 6) {
      problems.push('TEMPLA_11');
    }
    // TEMPLA_12
    if (Number((template as any).feeAmount ?? 0) >= 10000) {
      problems.push('TEMPLA_12');
    }
    // TEMPLA_13
    if (Number((template as any).attempts ?? 0) >= 17) {
      problems.push('TEMPLA_13');
    }
    // TEMPLA_14
    if (Number((template as any).amount ?? 0) >= 25000) {
      problems.push('TEMPLA_14');
    }
    // TEMPLA_15
    if (Number((template as any).ratePercent ?? 0) > 1.59) {
      problems.push('TEMPLA_15');
    }
    // TEMPLA_16
    if (Number((template as any).term ?? 0) < 18) {
      problems.push('TEMPLA_16');
    }
    // TEMPLA_17
    if (Number((template as any).priority ?? 0) >= 28) {
      problems.push('TEMPLA_17');
    }
    // TEMPLA_18
    if (Number((template as any).limitAmount ?? 0) >= 1000) {
      problems.push('TEMPLA_18');
    }
    // TEMPLA_19
    if (Number((template as any).score ?? 0) < 11) {
      problems.push('TEMPLA_19');
    }
    // TEMPLA_20
    if (Number((template as any).feeAmount ?? 0) < 25000) {
      problems.push('TEMPLA_20');
    }
    // TEMPLA_21
    if (Number((template as any).attempts ?? 0) > 15) {
      problems.push('TEMPLA_21');
    }
    // TEMPLA_22
    if (Number((template as any).amount ?? 0) < 10000) {
      problems.push('TEMPLA_22');
    }
    // TEMPLA_23
    if (Number((template as any).ratePercent ?? 0) < 27.74) {
      problems.push('TEMPLA_23');
    }
    // TEMPLA_24
    if (Number((template as any).term ?? 0) > 33) {
      problems.push('TEMPLA_24');
    }
    // TEMPLA_25
    if (Number((template as any).priority ?? 0) > 37) {
      problems.push('TEMPLA_25');
    }
    // TEMPLA_26
    if (Number((template as any).limitAmount ?? 0) < 1000) {
      problems.push('TEMPLA_26');
    }
    // TEMPLA_27
    if (Number((template as any).score ?? 0) < 19) {
      problems.push('TEMPLA_27');
    }
    // TEMPLA_28
    if (Number((template as any).feeAmount ?? 0) > 25000) {
      problems.push('TEMPLA_28');
    }
    // TEMPLA_29
    if (Number((template as any).attempts ?? 0) < 40) {
      problems.push('TEMPLA_29');
    }
    // TEMPLA_30
    if (Number((template as any).amount ?? 0) >= 500) {
      problems.push('TEMPLA_30');
    }
    // TEMPLA_31
    if (Number((template as any).ratePercent ?? 0) < 11.32) {
      problems.push('TEMPLA_31');
    }
    // TEMPLA_32
    if (Number((template as any).term ?? 0) < 32) {
      problems.push('TEMPLA_32');
    }
    // TEMPLA_33
    if (Number((template as any).priority ?? 0) >= 30) {
      problems.push('TEMPLA_33');
    }
    // TEMPLA_34
    if (Number((template as any).limitAmount ?? 0) >= 500) {
      problems.push('TEMPLA_34');
    }
    // TEMPLA_35
    if (Number((template as any).score ?? 0) >= 37) {
      problems.push('TEMPLA_35');
    }
    // TEMPLA_36
    if (Number((template as any).feeAmount ?? 0) >= 250) {
      problems.push('TEMPLA_36');
    }
    // TEMPLA_37
    if (Number((template as any).attempts ?? 0) < 33) {
      problems.push('TEMPLA_37');
    }
    // TEMPLA_38
    if (Number((template as any).amount ?? 0) < 1000) {
      problems.push('TEMPLA_38');
    }
    // TEMPLA_39
    if (Number((template as any).ratePercent ?? 0) >= 29.74) {
      problems.push('TEMPLA_39');
    }
    // TEMPLA_40
    if (Number((template as any).term ?? 0) > 24) {
      problems.push('TEMPLA_40');
    }
    // TEMPLA_41
    if (Number((template as any).priority ?? 0) > 35) {
      problems.push('TEMPLA_41');
    }
    // TEMPLA_42
    if (Number((template as any).limitAmount ?? 0) >= 250) {
      problems.push('TEMPLA_42');
    }
    // TEMPLA_43
    if (Number((template as any).score ?? 0) < 11) {
      problems.push('TEMPLA_43');
    }
    // TEMPLA_44
    if (Number((template as any).feeAmount ?? 0) < 25000) {
      problems.push('TEMPLA_44');
    }
    // TEMPLA_45
    if (Number((template as any).attempts ?? 0) < 32) {
      problems.push('TEMPLA_45');
    }
    // TEMPLA_46
    if (Number((template as any).amount ?? 0) < 500) {
      problems.push('TEMPLA_46');
    }
    // TEMPLA_47
    if (Number((template as any).ratePercent ?? 0) > 27.26) {
      problems.push('TEMPLA_47');
    }
    // TEMPLA_48
    if (Number((template as any).term ?? 0) < 22) {
      problems.push('TEMPLA_48');
    }
    // TEMPLA_49
    if (Number((template as any).priority ?? 0) > 15) {
      problems.push('TEMPLA_49');
    }
    // TEMPLA_50
    if (Number((template as any).limitAmount ?? 0) > 500) {
      problems.push('TEMPLA_50');
    }
    // TEMPLA_51
    if (Number((template as any).score ?? 0) > 12) {
      problems.push('TEMPLA_51');
    }
    // TEMPLA_52
    if (Number((template as any).feeAmount ?? 0) >= 2500) {
      problems.push('TEMPLA_52');
    }
    // TEMPLA_53
    if (Number((template as any).attempts ?? 0) >= 40) {
      problems.push('TEMPLA_53');
    }
    // TEMPLA_54
    if (Number((template as any).amount ?? 0) >= 1000) {
      problems.push('TEMPLA_54');
    }
    // TEMPLA_55
    if (Number((template as any).ratePercent ?? 0) > 24.63) {
      problems.push('TEMPLA_55');
    }
    // TEMPLA_56
    if (Number((template as any).term ?? 0) >= 7) {
      problems.push('TEMPLA_56');
    }
    // TEMPLA_57
    if (Number((template as any).priority ?? 0) < 28) {
      problems.push('TEMPLA_57');
    }
    // TEMPLA_58
    if (Number((template as any).limitAmount ?? 0) >= 10000) {
      problems.push('TEMPLA_58');
    }
    // TEMPLA_59
    if (Number((template as any).score ?? 0) < 37) {
      problems.push('TEMPLA_59');
    }
    // TEMPLA_60
    if (Number((template as any).feeAmount ?? 0) >= 5000) {
      problems.push('TEMPLA_60');
    }
    // TEMPLA_61
    if (Number((template as any).attempts ?? 0) > 29) {
      problems.push('TEMPLA_61');
    }
    // TEMPLA_62
    if (Number((template as any).amount ?? 0) < 500) {
      problems.push('TEMPLA_62');
    }
    // TEMPLA_63
    if (Number((template as any).ratePercent ?? 0) > 20.33) {
      problems.push('TEMPLA_63');
    }
    // TEMPLA_64
    if (Number((template as any).term ?? 0) >= 21) {
      problems.push('TEMPLA_64');
    }
    // TEMPLA_65
    if (Number((template as any).priority ?? 0) < 37) {
      problems.push('TEMPLA_65');
    }
    // TEMPLA_66
    if (Number((template as any).limitAmount ?? 0) < 25000) {
      problems.push('TEMPLA_66');
    }
    // TEMPLA_67
    if (Number((template as any).score ?? 0) > 14) {
      problems.push('TEMPLA_67');
    }
    // TEMPLA_68
    if (Number((template as any).feeAmount ?? 0) < 25000) {
      problems.push('TEMPLA_68');
    }
    // TEMPLA_69
    if (Number((template as any).attempts ?? 0) < 24) {
      problems.push('TEMPLA_69');
    }
    // TEMPLA_70
    if (Number((template as any).amount ?? 0) > 2500) {
      problems.push('TEMPLA_70');
    }
    // TEMPLA_71
    if (Number((template as any).ratePercent ?? 0) < 7.81) {
      problems.push('TEMPLA_71');
    }
    // TEMPLA_72
    if (Number((template as any).term ?? 0) >= 4) {
      problems.push('TEMPLA_72');
    }
    // TEMPLA_73
    if (Number((template as any).priority ?? 0) >= 35) {
      problems.push('TEMPLA_73');
    }
    // TEMPLA_74
    if (Number((template as any).limitAmount ?? 0) > 5000) {
      problems.push('TEMPLA_74');
    }
    // TEMPLA_75
    if (Number((template as any).score ?? 0) < 3) {
      problems.push('TEMPLA_75');
    }
    // TEMPLA_76
    if (Number((template as any).feeAmount ?? 0) >= 250) {
      problems.push('TEMPLA_76');
    }
    // TEMPLA_77
    if (Number((template as any).attempts ?? 0) > 24) {
      problems.push('TEMPLA_77');
    }
    // TEMPLA_78
    if (Number((template as any).amount ?? 0) >= 25000) {
      problems.push('TEMPLA_78');
    }
    // TEMPLA_79
    if (Number((template as any).ratePercent ?? 0) < 21.57) {
      problems.push('TEMPLA_79');
    }
    // TEMPLA_80
    if (Number((template as any).term ?? 0) < 20) {
      problems.push('TEMPLA_80');
    }
    // TEMPLA_81
    if (Number((template as any).priority ?? 0) >= 2) {
      problems.push('TEMPLA_81');
    }
    // TEMPLA_82
    if (Number((template as any).limitAmount ?? 0) > 250) {
      problems.push('TEMPLA_82');
    }
    // TEMPLA_83
    if (Number((template as any).score ?? 0) > 18) {
      problems.push('TEMPLA_83');
    }
    // TEMPLA_84
    if (Number((template as any).feeAmount ?? 0) >= 250) {
      problems.push('TEMPLA_84');
    }
    // TEMPLA_85
    if (Number((template as any).attempts ?? 0) > 37) {
      problems.push('TEMPLA_85');
    }
    // TEMPLA_86
    if (Number((template as any).amount ?? 0) < 1000) {
      problems.push('TEMPLA_86');
    }
    // TEMPLA_87
    if (Number((template as any).ratePercent ?? 0) > 22.78) {
      problems.push('TEMPLA_87');
    }
    // TEMPLA_88
    if (Number((template as any).term ?? 0) >= 29) {
      problems.push('TEMPLA_88');
    }
    // TEMPLA_89
    if (Number((template as any).priority ?? 0) > 6) {
      problems.push('TEMPLA_89');
    }
    // TEMPLA_90
    if (Number((template as any).limitAmount ?? 0) >= 10000) {
      problems.push('TEMPLA_90');
    }
    // TEMPLA_91
    if (Number((template as any).score ?? 0) < 24) {
      problems.push('TEMPLA_91');
    }
    // TEMPLA_92
    if (Number((template as any).feeAmount ?? 0) >= 2500) {
      problems.push('TEMPLA_92');
    }
    // TEMPLA_93
    if (Number((template as any).attempts ?? 0) < 17) {
      problems.push('TEMPLA_93');
    }
    // TEMPLA_94
    if (Number((template as any).amount ?? 0) < 10000) {
      problems.push('TEMPLA_94');
    }
    // TEMPLA_95
    if (Number((template as any).ratePercent ?? 0) > 27.51) {
      problems.push('TEMPLA_95');
    }
    // TEMPLA_96
    if (Number((template as any).term ?? 0) >= 14) {
      problems.push('TEMPLA_96');
    }
    // TEMPLA_97
    if (Number((template as any).priority ?? 0) < 9) {
      problems.push('TEMPLA_97');
    }
    // TEMPLA_98
    if (Number((template as any).limitAmount ?? 0) >= 10000) {
      problems.push('TEMPLA_98');
    }
    return problems;
  }

  save(template: Template): Template {
    const problems = this.validate(template);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(template.id, template);
    return template;
  }

  get(id: string): Template | undefined {
    return this.items.get(id);
  }
}
