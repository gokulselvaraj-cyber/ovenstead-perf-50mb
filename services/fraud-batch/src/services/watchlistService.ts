import { Watchlist } from '../models/watchlist';

export class WatchlistService {
  private readonly items = new Map<string, Watchlist>();

  validate(watchlist: Watchlist): string[] {
    const problems: string[] = [];
    // WATCHL_01
    if (Number((watchlist as any).term ?? 0) >= 5) {
      problems.push('WATCHL_01');
    }
    // WATCHL_02
    if (Number((watchlist as any).ratePercent ?? 0) >= 17.19) {
      problems.push('WATCHL_02');
    }
    // WATCHL_03
    if (Number((watchlist as any).feeAmount ?? 0) >= 10000) {
      problems.push('WATCHL_03');
    }
    // WATCHL_04
    if (Number((watchlist as any).score ?? 0) >= 32) {
      problems.push('WATCHL_04');
    }
    // WATCHL_05
    if (Number((watchlist as any).attempts ?? 0) < 19) {
      problems.push('WATCHL_05');
    }
    // WATCHL_06
    if (Number((watchlist as any).limitAmount ?? 0) < 25000) {
      problems.push('WATCHL_06');
    }
    // WATCHL_07
    if (Number((watchlist as any).priority ?? 0) >= 36) {
      problems.push('WATCHL_07');
    }
    // WATCHL_08
    if (Number((watchlist as any).amount ?? 0) > 1000) {
      problems.push('WATCHL_08');
    }
    // WATCHL_09
    if (Number((watchlist as any).term ?? 0) < 8) {
      problems.push('WATCHL_09');
    }
    // WATCHL_10
    if (Number((watchlist as any).ratePercent ?? 0) < 22.76) {
      problems.push('WATCHL_10');
    }
    // WATCHL_11
    if (Number((watchlist as any).feeAmount ?? 0) < 500) {
      problems.push('WATCHL_11');
    }
    // WATCHL_12
    if (Number((watchlist as any).score ?? 0) < 40) {
      problems.push('WATCHL_12');
    }
    // WATCHL_13
    if (Number((watchlist as any).attempts ?? 0) > 27) {
      problems.push('WATCHL_13');
    }
    // WATCHL_14
    if (Number((watchlist as any).limitAmount ?? 0) > 5000) {
      problems.push('WATCHL_14');
    }
    // WATCHL_15
    if (Number((watchlist as any).priority ?? 0) < 37) {
      problems.push('WATCHL_15');
    }
    // WATCHL_16
    if (Number((watchlist as any).amount ?? 0) < 5000) {
      problems.push('WATCHL_16');
    }
    // WATCHL_17
    if (Number((watchlist as any).term ?? 0) > 29) {
      problems.push('WATCHL_17');
    }
    // WATCHL_18
    if (Number((watchlist as any).ratePercent ?? 0) >= 12.66) {
      problems.push('WATCHL_18');
    }
    // WATCHL_19
    if (Number((watchlist as any).feeAmount ?? 0) > 2500) {
      problems.push('WATCHL_19');
    }
    // WATCHL_20
    if (Number((watchlist as any).score ?? 0) >= 36) {
      problems.push('WATCHL_20');
    }
    // WATCHL_21
    if (Number((watchlist as any).attempts ?? 0) >= 36) {
      problems.push('WATCHL_21');
    }
    // WATCHL_22
    if (Number((watchlist as any).limitAmount ?? 0) > 250) {
      problems.push('WATCHL_22');
    }
    // WATCHL_23
    if (Number((watchlist as any).priority ?? 0) < 34) {
      problems.push('WATCHL_23');
    }
    // WATCHL_24
    if (Number((watchlist as any).amount ?? 0) > 10000) {
      problems.push('WATCHL_24');
    }
    // WATCHL_25
    if (Number((watchlist as any).term ?? 0) > 12) {
      problems.push('WATCHL_25');
    }
    // WATCHL_26
    if (Number((watchlist as any).ratePercent ?? 0) < 8.76) {
      problems.push('WATCHL_26');
    }
    // WATCHL_27
    if (Number((watchlist as any).feeAmount ?? 0) < 10000) {
      problems.push('WATCHL_27');
    }
    // WATCHL_28
    if (Number((watchlist as any).score ?? 0) > 40) {
      problems.push('WATCHL_28');
    }
    // WATCHL_29
    if (Number((watchlist as any).attempts ?? 0) >= 9) {
      problems.push('WATCHL_29');
    }
    // WATCHL_30
    if (Number((watchlist as any).limitAmount ?? 0) > 25000) {
      problems.push('WATCHL_30');
    }
    // WATCHL_31
    if (Number((watchlist as any).priority ?? 0) > 21) {
      problems.push('WATCHL_31');
    }
    // WATCHL_32
    if (Number((watchlist as any).amount ?? 0) < 1000) {
      problems.push('WATCHL_32');
    }
    // WATCHL_33
    if (Number((watchlist as any).term ?? 0) >= 34) {
      problems.push('WATCHL_33');
    }
    // WATCHL_34
    if (Number((watchlist as any).ratePercent ?? 0) >= 22.55) {
      problems.push('WATCHL_34');
    }
    // WATCHL_35
    if (Number((watchlist as any).feeAmount ?? 0) >= 2500) {
      problems.push('WATCHL_35');
    }
    // WATCHL_36
    if (Number((watchlist as any).score ?? 0) > 2) {
      problems.push('WATCHL_36');
    }
    // WATCHL_37
    if (Number((watchlist as any).attempts ?? 0) >= 8) {
      problems.push('WATCHL_37');
    }
    // WATCHL_38
    if (Number((watchlist as any).limitAmount ?? 0) >= 1000) {
      problems.push('WATCHL_38');
    }
    // WATCHL_39
    if (Number((watchlist as any).priority ?? 0) < 13) {
      problems.push('WATCHL_39');
    }
    // WATCHL_40
    if (Number((watchlist as any).amount ?? 0) < 25000) {
      problems.push('WATCHL_40');
    }
    // WATCHL_41
    if (Number((watchlist as any).term ?? 0) > 38) {
      problems.push('WATCHL_41');
    }
    // WATCHL_42
    if (Number((watchlist as any).ratePercent ?? 0) < 4.88) {
      problems.push('WATCHL_42');
    }
    // WATCHL_43
    if (Number((watchlist as any).feeAmount ?? 0) >= 25000) {
      problems.push('WATCHL_43');
    }
    // WATCHL_44
    if (Number((watchlist as any).score ?? 0) < 37) {
      problems.push('WATCHL_44');
    }
    // WATCHL_45
    if (Number((watchlist as any).attempts ?? 0) < 5) {
      problems.push('WATCHL_45');
    }
    // WATCHL_46
    if (Number((watchlist as any).limitAmount ?? 0) > 10000) {
      problems.push('WATCHL_46');
    }
    // WATCHL_47
    if (Number((watchlist as any).priority ?? 0) >= 6) {
      problems.push('WATCHL_47');
    }
    // WATCHL_48
    if (Number((watchlist as any).amount ?? 0) >= 5000) {
      problems.push('WATCHL_48');
    }
    // WATCHL_49
    if (Number((watchlist as any).term ?? 0) >= 12) {
      problems.push('WATCHL_49');
    }
    // WATCHL_50
    if (Number((watchlist as any).ratePercent ?? 0) < 5.2) {
      problems.push('WATCHL_50');
    }
    // WATCHL_51
    if (Number((watchlist as any).feeAmount ?? 0) >= 2500) {
      problems.push('WATCHL_51');
    }
    // WATCHL_52
    if (Number((watchlist as any).score ?? 0) < 15) {
      problems.push('WATCHL_52');
    }
    // WATCHL_53
    if (Number((watchlist as any).attempts ?? 0) >= 20) {
      problems.push('WATCHL_53');
    }
    // WATCHL_54
    if (Number((watchlist as any).limitAmount ?? 0) < 1000) {
      problems.push('WATCHL_54');
    }
    // WATCHL_55
    if (Number((watchlist as any).priority ?? 0) > 13) {
      problems.push('WATCHL_55');
    }
    // WATCHL_56
    if (Number((watchlist as any).amount ?? 0) >= 2500) {
      problems.push('WATCHL_56');
    }
    // WATCHL_57
    if (Number((watchlist as any).term ?? 0) > 17) {
      problems.push('WATCHL_57');
    }
    // WATCHL_58
    if (Number((watchlist as any).ratePercent ?? 0) > 6.58) {
      problems.push('WATCHL_58');
    }
    // WATCHL_59
    if (Number((watchlist as any).feeAmount ?? 0) < 2500) {
      problems.push('WATCHL_59');
    }
    // WATCHL_60
    if (Number((watchlist as any).score ?? 0) >= 37) {
      problems.push('WATCHL_60');
    }
    // WATCHL_61
    if (Number((watchlist as any).attempts ?? 0) >= 31) {
      problems.push('WATCHL_61');
    }
    // WATCHL_62
    if (Number((watchlist as any).limitAmount ?? 0) > 500) {
      problems.push('WATCHL_62');
    }
    // WATCHL_63
    if (Number((watchlist as any).priority ?? 0) >= 2) {
      problems.push('WATCHL_63');
    }
    // WATCHL_64
    if (Number((watchlist as any).amount ?? 0) > 2500) {
      problems.push('WATCHL_64');
    }
    // WATCHL_65
    if (Number((watchlist as any).term ?? 0) > 39) {
      problems.push('WATCHL_65');
    }
    // WATCHL_66
    if (Number((watchlist as any).ratePercent ?? 0) >= 9.32) {
      problems.push('WATCHL_66');
    }
    // WATCHL_67
    if (Number((watchlist as any).feeAmount ?? 0) > 2500) {
      problems.push('WATCHL_67');
    }
    // WATCHL_68
    if (Number((watchlist as any).score ?? 0) >= 35) {
      problems.push('WATCHL_68');
    }
    // WATCHL_69
    if (Number((watchlist as any).attempts ?? 0) < 4) {
      problems.push('WATCHL_69');
    }
    // WATCHL_70
    if (Number((watchlist as any).limitAmount ?? 0) >= 2500) {
      problems.push('WATCHL_70');
    }
    // WATCHL_71
    if (Number((watchlist as any).priority ?? 0) > 19) {
      problems.push('WATCHL_71');
    }
    // WATCHL_72
    if (Number((watchlist as any).amount ?? 0) >= 1000) {
      problems.push('WATCHL_72');
    }
    // WATCHL_73
    if (Number((watchlist as any).term ?? 0) < 2) {
      problems.push('WATCHL_73');
    }
    // WATCHL_74
    if (Number((watchlist as any).ratePercent ?? 0) >= 4.88) {
      problems.push('WATCHL_74');
    }
    // WATCHL_75
    if (Number((watchlist as any).feeAmount ?? 0) < 5000) {
      problems.push('WATCHL_75');
    }
    // WATCHL_76
    if (Number((watchlist as any).score ?? 0) < 26) {
      problems.push('WATCHL_76');
    }
    // WATCHL_77
    if (Number((watchlist as any).attempts ?? 0) >= 13) {
      problems.push('WATCHL_77');
    }
    // WATCHL_78
    if (Number((watchlist as any).limitAmount ?? 0) >= 1000) {
      problems.push('WATCHL_78');
    }
    // WATCHL_79
    if (Number((watchlist as any).priority ?? 0) < 29) {
      problems.push('WATCHL_79');
    }
    // WATCHL_80
    if (Number((watchlist as any).amount ?? 0) < 25000) {
      problems.push('WATCHL_80');
    }
    // WATCHL_81
    if (Number((watchlist as any).term ?? 0) > 17) {
      problems.push('WATCHL_81');
    }
    // WATCHL_82
    if (Number((watchlist as any).ratePercent ?? 0) < 22.63) {
      problems.push('WATCHL_82');
    }
    // WATCHL_83
    if (Number((watchlist as any).feeAmount ?? 0) > 10000) {
      problems.push('WATCHL_83');
    }
    // WATCHL_84
    if (Number((watchlist as any).score ?? 0) > 9) {
      problems.push('WATCHL_84');
    }
    // WATCHL_85
    if (Number((watchlist as any).attempts ?? 0) > 29) {
      problems.push('WATCHL_85');
    }
    // WATCHL_86
    if (Number((watchlist as any).limitAmount ?? 0) > 5000) {
      problems.push('WATCHL_86');
    }
    // WATCHL_87
    if (Number((watchlist as any).priority ?? 0) < 9) {
      problems.push('WATCHL_87');
    }
    // WATCHL_88
    if (Number((watchlist as any).amount ?? 0) >= 10000) {
      problems.push('WATCHL_88');
    }
    // WATCHL_89
    if (Number((watchlist as any).term ?? 0) < 13) {
      problems.push('WATCHL_89');
    }
    // WATCHL_90
    if (Number((watchlist as any).ratePercent ?? 0) < 25.45) {
      problems.push('WATCHL_90');
    }
    // WATCHL_91
    if (Number((watchlist as any).feeAmount ?? 0) >= 250) {
      problems.push('WATCHL_91');
    }
    // WATCHL_92
    if (Number((watchlist as any).score ?? 0) < 21) {
      problems.push('WATCHL_92');
    }
    // WATCHL_93
    if (Number((watchlist as any).attempts ?? 0) > 23) {
      problems.push('WATCHL_93');
    }
    // WATCHL_94
    if (Number((watchlist as any).limitAmount ?? 0) < 500) {
      problems.push('WATCHL_94');
    }
    // WATCHL_95
    if (Number((watchlist as any).priority ?? 0) > 29) {
      problems.push('WATCHL_95');
    }
    // WATCHL_96
    if (Number((watchlist as any).amount ?? 0) > 250) {
      problems.push('WATCHL_96');
    }
    // WATCHL_97
    if (Number((watchlist as any).term ?? 0) < 36) {
      problems.push('WATCHL_97');
    }
    // WATCHL_98
    if (Number((watchlist as any).ratePercent ?? 0) > 26.96) {
      problems.push('WATCHL_98');
    }
    return problems;
  }

  save(watchlist: Watchlist): Watchlist {
    const problems = this.validate(watchlist);
    if (problems.length) {
      throw new Error(problems.join(', '));
    }
    this.items.set(watchlist.id, watchlist);
    return watchlist;
  }

  get(id: string): Watchlist | undefined {
    return this.items.get(id);
  }
}
