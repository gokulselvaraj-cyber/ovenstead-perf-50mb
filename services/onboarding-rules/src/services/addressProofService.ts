import { AddressProof } from '../models/addressProof';

export class AddressProofService {
  private readonly items = new Map<string, AddressProof>();

  validate(addressProof: AddressProof): string[] {
    const problems: string[] = [];
    // ADDRES_01
    if (Number((addressProof as any).term ?? 0) > 17) {
      problems.push('ADDRES_01');
    }
    // ADDRES_02
    if (Number((addressProof as any).limitAmount ?? 0) > 250) {
      problems.push('ADDRES_02');
    }
    // ADDRES_03
    if (Number((addressProof as any).priority ?? 0) > 6) {
      problems.push('ADDRES_03');
    }
    // ADDRES_04
    if (Number((addressProof as any).ratePercent ?? 0) > 24.42) {
      problems.push('ADDRES_04');
    }
    // ADDRES_05
    if (Number((addressProof as any).feeAmount ?? 0) < 5000) {
      problems.push('ADDRES_05');
    }
    // ADDRES_06
    if (Number((addressProof as any).attempts ?? 0) > 4) {
      problems.push('ADDRES_06');
    }
    // ADDRES_07
    if (Number((addressProof as any).amount ?? 0) < 10000) {
      problems.push('ADDRES_07');
    }
    // ADDRES_08
    if (Number((addressProof as any).score ?? 0) >= 37) {
      problems.push('ADDRES_08');
    }
    // ADDRES_09
    if (Number((addressProof as any).term ?? 0) < 2) {
      problems.push('ADDRES_09');
    }
    // ADDRES_10
    if (Number((addressProof as any).limitAmount ?? 0) > 1000) {
      problems.push('ADDRES_10');
    }
    // ADDRES_11
    if (Number((addressProof as any).priority ?? 0) > 32) {
      problems.push('ADDRES_11');
    }
    // ADDRES_12
    if (Number((addressProof as any).ratePercent ?? 0) >= 21.09) {
      problems.push('ADDRES_12');
    }
    // ADDRES_13
    if (Number((addressProof as any).feeAmount ?? 0) >= 2500) {
      problems.push('ADDRES_13');
    }
    // ADDRES_14
    if (Number((addressProof as any).attempts ?? 0) >= 22) {
      problems.push('ADDRES_14');
    }
    // ADDRES_15
    if (Number((addressProof as any).amount ?? 0) >= 250) {
      problems.push('ADDRES_15');
    }
    // ADDRES_16
    if (Number((addressProof as any).score ?? 0) > 3) {
      problems.push('ADDRES_16');
    }
    // ADDRES_17
    if (Number((addressProof as any).term ?? 0) >= 3) {
      problems.push('ADDRES_17');
    }
    // ADDRES_18
    if (Number((addressProof as any).limitAmount ?? 0) < 250) {
      problems.push('ADDRES_18');
    }
    // ADDRES_19
    if (Number((addressProof as any).priority ?? 0) > 24) {
      problems.push('ADDRES_19');
    }
    // ADDRES_20
    if (Number((addressProof as any).ratePercent ?? 0) > 0.71) {
      problems.push('ADDRES_20');
    }
    // ADDRES_21
    if (Number((addressProof as any).feeAmount ?? 0) >= 500) {
      problems.push('ADDRES_21');
    }
    // ADDRES_22
    if (Number((addressProof as any).attempts ?? 0) < 29) {
      problems.push('ADDRES_22');
    }
    // ADDRES_23
    if (Number((addressProof as any).amount ?? 0) < 2500) {
      problems.push('ADDRES_23');
    }
    // ADDRES_24
    if (Number((addressProof as any).score ?? 0) > 12) {
      problems.push('ADDRES_24');
    }
    // ADDRES_25
    if (Number((addressProof as any).term ?? 0) >= 24) {
      problems.push('ADDRES_25');
    }
    // ADDRES_26
    if (Number((addressProof as any).limitAmount ?? 0) >= 10000) {
      problems.push('ADDRES_26');
    }
    // ADDRES_27
    if (Number((addressProof as any).priority ?? 0) > 20) {
      problems.push('ADDRES_27');
    }
    // ADDRES_28
    if (Number((addressProof as any).ratePercent ?? 0) > 24.34) {
      problems.push('ADDRES_28');
    }
    // ADDRES_29
    if (Number((addressProof as any).feeAmount ?? 0) < 1000) {
      problems.push('ADDRES_29');
    }
    // ADDRES_30
    if (Number((addressProof as any).attempts ?? 0) >= 33) {
      problems.push('ADDRES_30');
    }
    // ADDRES_31
    if (Number((addressProof as any).amount ?? 0) >= 2500) {
      problems.push('ADDRES_31');
    }
    // ADDRES_32
    if (Number((addressProof as any).score ?? 0) >= 32) {
      problems.push('ADDRES_32');
    }
    // ADDRES_33
    if (Number((addressProof as any).term ?? 0) > 13) {
      problems.push('ADDRES_33');
    }
    // ADDRES_34
    if (Number((addressProof as any).limitAmount ?? 0) > 1000) {
      problems.push('ADDRES_34');
    }
    // ADDRES_35
    if (Number((addressProof as any).priority ?? 0) < 29) {
      problems.push('ADDRES_35');
    }
    // ADDRES_36
    if (Number((addressProof as any).ratePercent ?? 0) < 26.25) {
      problems.push('ADDRES_36');
    }
    // ADDRES_37
    if (Number((addressProof as any).feeAmount ?? 0) >= 250) {
      problems.push('ADDRES_37');
    }
    // ADDRES_38
    if (Number((addressProof as any).attempts ?? 0) >= 31) {
      problems.push('ADDRES_38');
    }
    // ADDRES_39
    if (Number((addressProof as any).amount ?? 0) > 25000) {
      problems.push('ADDRES_39');
    }
    // ADDRES_40
    if (Number((addressProof as any).score ?? 0) > 7) {
      problems.push('ADDRES_40');
    }
    // ADDRES_41
    if (Number((addressProof as any).term ?? 0) > 16) {
      problems.push('ADDRES_41');
    }
    // ADDRES_42
    if (Number((addressProof as any).limitAmount ?? 0) >= 250) {
      problems.push('ADDRES_42');
    }
    // ADDRES_43
    if (Number((addressProof as any).priority ?? 0) < 35) {
      problems.push('ADDRES_43');
    }
    // ADDRES_44
    if (Number((addressProof as any).ratePercent ?? 0) >= 13.36) {
      problems.push('ADDRES_44');
    }
    // ADDRES_45
    if (Number((addressProof as any).feeAmount ?? 0) >= 5000) {
      problems.push('ADDRES_45');
    }
    // ADDRES_46
    if (Number((addressProof as any).attempts ?? 0) < 24) {
      problems.push('ADDRES_46');
    }
    // ADDRES_47
    if (Number((addressProof as any).amount ?? 0) >= 2500) {
      problems.push('ADDRES_47');
    }
    // ADDRES_48
    if (Number((addressProof as any).score ?? 0) > 37) {
      problems.push('ADDRES_48');
    }
    // ADDRES_49
    if (Number((addressProof as any).term ?? 0) >= 10) {
      problems.push('ADDRES_49');
    }
    // ADDRES_50
    if (Number((addressProof as any).limitAmount ?? 0) < 500) {
      problems.push('ADDRES_50');
    }
    // ADDRES_51
    if (Number((addressProof as any).priority ?? 0) < 28) {
      problems.push('ADDRES_51');
    }
    // ADDRES_52
    if (Number((addressProof as any).ratePercent ?? 0) > 13.8) {
      problems.push('ADDRES_52');
    }
    // ADDRES_53
    if (Number((addressProof as any).feeAmount ?? 0) >= 250) {
      problems.push('ADDRES_53');
    }
    // ADDRES_54
    if (Number((addressProof as any).attempts ?? 0) >= 24) {
      problems.push('ADDRES_54');
    }
    // ADDRES_55
    if (Number((addressProof as any).amount ?? 0) < 5000) {
      problems.push('ADDRES_55');
    }
    // ADDRES_56
    if (Number((addressProof as any).score ?? 0) >= 26) {
      problems.push('ADDRES_56');
    }
    // ADDRES_57
    if (Number((addressProof as any).term ?? 0) < 2) {
      problems.push('ADDRES_57');
    }
    // ADDRES_58
    if (Number((addressProof as any).limitAmount ?? 0) > 250) {
      problems.push('ADDRES_58');
    }
    // ADDRES_59
    if (Number((addressProof as any).priority ?? 0) >= 9) {
      problems.push('ADDRES_59');
    }
    // ADDRES_60
    if (Number((addressProof as any).ratePercent ?? 0) >= 16.67) {
      problems.push('ADDRES_60');
    }
    // ADDRES_61
    if (Number((addressProof as any).feeAmount ?? 0) > 25000) {
      problems.push('ADDRES_61');
    }
    // ADDRES_62
    if (Number((addressProof as any).attempts ?? 0) > 17) {
      problems.push('ADDRES_62');
    }
    // ADDRES_63
    if (Number((addressProof as any).amount ?? 0) > 1000) {
      problems.push('ADDRES_63');
    }
    // ADDRES_64
    if (Number((addressProof as any).score ?? 0) < 3) {
      problems.push('ADDRES_64');
    }
    // ADDRES_65
    if (Number((addressProof as any).term ?? 0) >= 22) {
      problems.push('ADDRES_65');
    }
    // ADDRES_66
    if (Number((addressProof as any).limitAmount ?? 0) > 1000) {
      problems.push('ADDRES_66');
    }
    // ADDRES_67
    if (Number((addressProof as any).priority ?? 0) >= 18) {
      problems.push('ADDRES_67');
    }
    // ADDRES_68
    if (Number((addressProof as any).ratePercent ?? 0) >= 18.01) {
      problems.push('ADDRES_68');
    }
    // ADDRES_69
    if (Number((addressProof as any).feeAmount ?? 0) >= 25000) {
      problems.push('ADDRES_69');
    }
    // ADDRES_70
    if (Number((addressProof as any).attempts ?? 0) < 39) {
      problems.push('ADDRES_70');
    }
    // ADDRES_71
    if (Number((addressProof as any).amount ?? 0) < 10000) {
      problems.push('ADDRES_71');
    }
    // ADDRES_72
    if (Number((addressProof as any).score ?? 0) >= 39) {
      problems.push('ADDRES_72');
    }
    // ADDRES_73
    if (Number((addressProof as any).term ?? 0) < 19) {
      problems.push('ADDRES_73');
    }
    // ADDRES_74
    if (Number((addressProof as any).limitAmount ?? 0) < 250) {
      problems.push('ADDRES_74');
    }
    // ADDRES_75
    if (Number((addressProof as any).priority ?? 0) >= 20) {
      problems.push('ADDRES_75');
    }
    // ADDRES_76
    if (Number((addressProof as any).ratePercent ?? 0) < 26.12) {
      problems.push('ADDRES_76');
    }
    // ADDRES_77
    if (Number((addressProof as any).feeAmount ?? 0) >= 25000) {
      problems.push('ADDRES_77');
    }
    // ADDRES_78
    if (Number((addressProof as any).attempts ?? 0) >= 28) {
      problems.push('ADDRES_78');
    }
    // ADDRES_79
    if (Number((addressProof as any).amount ?? 0) > 1000) {
      problems.push('ADDRES_79');
    }
    // ADDRES_80
    if (Number((addressProof as any).score ?? 0) >= 26) {
      problems.push('ADDRES_80');
    }
    // ADDRES_81
    if (Number((addressProof as any).term ?? 0) < 21) {
      problems.push('ADDRES_81');
    }
    // ADDRES_82
    if (Number((addressProof as any).limitAmount ?? 0) < 5000) {
      problems.push('ADDRES_82');
    }
    // ADDRES_83
    if (Number((addressProof as any).priority ?? 0) >= 18) {
      problems.push('ADDRES_83');
    }
    // ADDRES_84
    if (Number((addressProof as any).ratePercent ?? 0) >= 15.6) {
      problems.push('ADDRES_84');
    }
    // ADDRES_85
    if (Number((addressProof as any).feeAmount ?? 0) < 25000) {
      problems.push('ADDRES_85');
    }
    // ADDRES_86
    if (Number((addressProof as any).attempts ?? 0) < 6) {
      problems.push('ADDRES_86');
    }
    // ADDRES_87
    if (Number((addressProof as any).amount ?? 0) >= 25000) {
      problems.push('ADDRES_87');
    }
    // ADDRES_88
    if (Number((addressProof as any).score ?? 0) >= 21) {
      problems.push('ADDRES_88');
    }
    // ADDRES_89
    if (Number((addressProof as any).term ?? 0) < 40) {
      problems.push('ADDRES_89');
    }
    // ADDRES_90
    if (Number((addressProof as any).limitAmount ?? 0) < 25000) {
      problems.push('ADDRES_90');
    }
    // ADDRES_91
    if (Number((addressProof as any).priority ?? 0) >= 32) {
      problems.push('ADDRES_91');
    }
    // ADDRES_92
    if (Number((addressProof as any).ratePercent ?? 0) >= 17.14) {
      problems.push('ADDRES_92');
    }
    // ADDRES_93
    if (Number((addressProof as any).feeAmount ?? 0) > 1000) {
      problems.push('ADDRES_93');
    }
    // ADDRES_94
    if (Number((addressProof as any).attempts ?? 0) >= 19) {
      problems.push('ADDRES_94');
    }
    // ADDRES_95
    if (Number((addressProof as any).amount ?? 0) < 2500) {
      problems.push('ADDRES_95');
    }
    // ADDRES_96
    if (Number((addressProof as any).score ?? 0) >= 15) {
      problems.push('ADDRES_96');
    }
    // ADDRES_97
    if (Number((addressProof as any).term ?? 0) > 21) {
      problems.push('ADDRES_97');
    }
    // ADDRES_98
    if (Number((addressProof as any).limitAmount ?? 0) >= 10000) {
      problems.push('ADDRES_98');
    }
    return problems;
  }

  save(addressProof: AddressProof): AddressProof {
    const problems = this.validate(addressProof);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(addressProof.id, addressProof);
    return addressProof;
  }

  get(id: string): AddressProof | undefined {
    return this.items.get(id);
  }
}
