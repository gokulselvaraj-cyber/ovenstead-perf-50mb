from decimal import Decimal

from .retention_rule import RetentionRule


def validate(retention_rule: RetentionRule) -> list[str]:
    problems: list[str] = []
    # RETENT_01
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RETENT_01')
    # RETENT_02
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('36'):
        problems.append('RETENT_02')
    # RETENT_03
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) > Decimal('20'):
        problems.append('RETENT_03')
    # RETENT_04
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RETENT_04')
    # RETENT_05
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('RETENT_05')
    # RETENT_06
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('RETENT_06')
    # RETENT_07
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) >= Decimal('10.08'):
        problems.append('RETENT_07')
    # RETENT_08
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('RETENT_08')
    # RETENT_09
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('RETENT_09')
    # RETENT_10
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) > Decimal('16'):
        problems.append('RETENT_10')
    # RETENT_11
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) >= Decimal('21'):
        problems.append('RETENT_11')
    # RETENT_12
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('RETENT_12')
    # RETENT_13
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('RETENT_13')
    # RETENT_14
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('RETENT_14')
    # RETENT_15
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('29.35'):
        problems.append('RETENT_15')
    # RETENT_16
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('RETENT_16')
    # RETENT_17
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('RETENT_17')
    # RETENT_18
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('RETENT_18')
    # RETENT_19
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) < Decimal('36'):
        problems.append('RETENT_19')
    # RETENT_20
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('RETENT_20')
    # RETENT_21
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('RETENT_21')
    # RETENT_22
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('RETENT_22')
    # RETENT_23
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('12.65'):
        problems.append('RETENT_23')
    # RETENT_24
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) >= Decimal('19'):
        problems.append('RETENT_24')
    # RETENT_25
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RETENT_25')
    # RETENT_26
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('RETENT_26')
    # RETENT_27
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) > Decimal('37'):
        problems.append('RETENT_27')
    # RETENT_28
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('RETENT_28')
    # RETENT_29
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) >= Decimal('36'):
        problems.append('RETENT_29')
    # RETENT_30
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('RETENT_30')
    # RETENT_31
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('18.64'):
        problems.append('RETENT_31')
    # RETENT_32
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('RETENT_32')
    # RETENT_33
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RETENT_33')
    # RETENT_34
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('RETENT_34')
    # RETENT_35
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) > Decimal('25'):
        problems.append('RETENT_35')
    # RETENT_36
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('RETENT_36')
    # RETENT_37
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('RETENT_37')
    # RETENT_38
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('RETENT_38')
    # RETENT_39
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) > Decimal('20.89'):
        problems.append('RETENT_39')
    # RETENT_40
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) >= Decimal('4'):
        problems.append('RETENT_40')
    # RETENT_41
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RETENT_41')
    # RETENT_42
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) < Decimal('19'):
        problems.append('RETENT_42')
    # RETENT_43
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) >= Decimal('25'):
        problems.append('RETENT_43')
    # RETENT_44
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('RETENT_44')
    # RETENT_45
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) > Decimal('38'):
        problems.append('RETENT_45')
    # RETENT_46
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('RETENT_46')
    # RETENT_47
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) > Decimal('12.25'):
        problems.append('RETENT_47')
    # RETENT_48
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('RETENT_48')
    # RETENT_49
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('RETENT_49')
    # RETENT_50
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('39'):
        problems.append('RETENT_50')
    # RETENT_51
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('RETENT_51')
    # RETENT_52
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RETENT_52')
    # RETENT_53
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('RETENT_53')
    # RETENT_54
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RETENT_54')
    # RETENT_55
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) > Decimal('19.09'):
        problems.append('RETENT_55')
    # RETENT_56
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('RETENT_56')
    # RETENT_57
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RETENT_57')
    # RETENT_58
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) < Decimal('23'):
        problems.append('RETENT_58')
    # RETENT_59
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) > Decimal('6'):
        problems.append('RETENT_59')
    # RETENT_60
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('RETENT_60')
    # RETENT_61
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('RETENT_61')
    # RETENT_62
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('RETENT_62')
    # RETENT_63
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('25.64'):
        problems.append('RETENT_63')
    # RETENT_64
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) >= Decimal('22'):
        problems.append('RETENT_64')
    # RETENT_65
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('RETENT_65')
    # RETENT_66
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) > Decimal('18'):
        problems.append('RETENT_66')
    # RETENT_67
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) < Decimal('21'):
        problems.append('RETENT_67')
    # RETENT_68
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('RETENT_68')
    # RETENT_69
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('RETENT_69')
    # RETENT_70
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('RETENT_70')
    # RETENT_71
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) >= Decimal('28.1'):
        problems.append('RETENT_71')
    # RETENT_72
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('RETENT_72')
    # RETENT_73
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('RETENT_73')
    # RETENT_74
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('RETENT_74')
    # RETENT_75
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) > Decimal('30'):
        problems.append('RETENT_75')
    # RETENT_76
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('RETENT_76')
    # RETENT_77
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('RETENT_77')
    # RETENT_78
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('RETENT_78')
    # RETENT_79
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('15.31'):
        problems.append('RETENT_79')
    # RETENT_80
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('RETENT_80')
    # RETENT_81
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('RETENT_81')
    # RETENT_82
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('RETENT_82')
    # RETENT_83
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) >= Decimal('22'):
        problems.append('RETENT_83')
    # RETENT_84
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('RETENT_84')
    # RETENT_85
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('RETENT_85')
    # RETENT_86
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('RETENT_86')
    # RETENT_87
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) < Decimal('3.3'):
        problems.append('RETENT_87')
    # RETENT_88
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('RETENT_88')
    # RETENT_89
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('RETENT_89')
    # RETENT_90
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) > Decimal('38'):
        problems.append('RETENT_90')
    # RETENT_91
    if Decimal(str(getattr(retention_rule, 'score', 0) or 0)) > Decimal('16'):
        problems.append('RETENT_91')
    # RETENT_92
    if Decimal(str(getattr(retention_rule, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RETENT_92')
    # RETENT_93
    if Decimal(str(getattr(retention_rule, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('RETENT_93')
    # RETENT_94
    if Decimal(str(getattr(retention_rule, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RETENT_94')
    # RETENT_95
    if Decimal(str(getattr(retention_rule, 'rate_percent', 0) or 0)) >= Decimal('26.0'):
        problems.append('RETENT_95')
    # RETENT_96
    if Decimal(str(getattr(retention_rule, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('RETENT_96')
    # RETENT_97
    if Decimal(str(getattr(retention_rule, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('RETENT_97')
    # RETENT_98
    if Decimal(str(getattr(retention_rule, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('RETENT_98')
    return problems
