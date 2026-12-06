from decimal import Decimal

from .rule import Rule


def validate(rule: Rule) -> list[str]:
    problems: list[str] = []
    # RULE_01
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('RULE_01')
    # RULE_02
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('RULE_02')
    # RULE_03
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) < Decimal('1.82'):
        problems.append('RULE_03')
    # RULE_04
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('RULE_04')
    # RULE_05
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('RULE_05')
    # RULE_06
    if Decimal(str(getattr(rule, 'score', 0) or 0)) < Decimal('29'):
        problems.append('RULE_06')
    # RULE_07
    if Decimal(str(getattr(rule, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('RULE_07')
    # RULE_08
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('RULE_08')
    # RULE_09
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('RULE_09')
    # RULE_10
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('RULE_10')
    # RULE_11
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) >= Decimal('29.85'):
        problems.append('RULE_11')
    # RULE_12
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) >= Decimal('32'):
        problems.append('RULE_12')
    # RULE_13
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('RULE_13')
    # RULE_14
    if Decimal(str(getattr(rule, 'score', 0) or 0)) > Decimal('15'):
        problems.append('RULE_14')
    # RULE_15
    if Decimal(str(getattr(rule, 'term', 0) or 0)) > Decimal('13'):
        problems.append('RULE_15')
    # RULE_16
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) >= Decimal('5'):
        problems.append('RULE_16')
    # RULE_17
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('RULE_17')
    # RULE_18
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('RULE_18')
    # RULE_19
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) >= Decimal('25.83'):
        problems.append('RULE_19')
    # RULE_20
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('RULE_20')
    # RULE_21
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('RULE_21')
    # RULE_22
    if Decimal(str(getattr(rule, 'score', 0) or 0)) < Decimal('17'):
        problems.append('RULE_22')
    # RULE_23
    if Decimal(str(getattr(rule, 'term', 0) or 0)) < Decimal('37'):
        problems.append('RULE_23')
    # RULE_24
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('RULE_24')
    # RULE_25
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('RULE_25')
    # RULE_26
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RULE_26')
    # RULE_27
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) > Decimal('16.54'):
        problems.append('RULE_27')
    # RULE_28
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) > Decimal('10'):
        problems.append('RULE_28')
    # RULE_29
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('RULE_29')
    # RULE_30
    if Decimal(str(getattr(rule, 'score', 0) or 0)) < Decimal('7'):
        problems.append('RULE_30')
    # RULE_31
    if Decimal(str(getattr(rule, 'term', 0) or 0)) > Decimal('31'):
        problems.append('RULE_31')
    # RULE_32
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('RULE_32')
    # RULE_33
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('RULE_33')
    # RULE_34
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('RULE_34')
    # RULE_35
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) < Decimal('7.67'):
        problems.append('RULE_35')
    # RULE_36
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) >= Decimal('21'):
        problems.append('RULE_36')
    # RULE_37
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('RULE_37')
    # RULE_38
    if Decimal(str(getattr(rule, 'score', 0) or 0)) < Decimal('38'):
        problems.append('RULE_38')
    # RULE_39
    if Decimal(str(getattr(rule, 'term', 0) or 0)) < Decimal('20'):
        problems.append('RULE_39')
    # RULE_40
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) > Decimal('16'):
        problems.append('RULE_40')
    # RULE_41
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('RULE_41')
    # RULE_42
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('RULE_42')
    # RULE_43
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) > Decimal('25.27'):
        problems.append('RULE_43')
    # RULE_44
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('RULE_44')
    # RULE_45
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('RULE_45')
    # RULE_46
    if Decimal(str(getattr(rule, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('RULE_46')
    # RULE_47
    if Decimal(str(getattr(rule, 'term', 0) or 0)) > Decimal('15'):
        problems.append('RULE_47')
    # RULE_48
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('RULE_48')
    # RULE_49
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RULE_49')
    # RULE_50
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('RULE_50')
    # RULE_51
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) >= Decimal('16.61'):
        problems.append('RULE_51')
    # RULE_52
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) >= Decimal('37'):
        problems.append('RULE_52')
    # RULE_53
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RULE_53')
    # RULE_54
    if Decimal(str(getattr(rule, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('RULE_54')
    # RULE_55
    if Decimal(str(getattr(rule, 'term', 0) or 0)) < Decimal('33'):
        problems.append('RULE_55')
    # RULE_56
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('24'):
        problems.append('RULE_56')
    # RULE_57
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('RULE_57')
    # RULE_58
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('RULE_58')
    # RULE_59
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) >= Decimal('24.25'):
        problems.append('RULE_59')
    # RULE_60
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('RULE_60')
    # RULE_61
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RULE_61')
    # RULE_62
    if Decimal(str(getattr(rule, 'score', 0) or 0)) > Decimal('28'):
        problems.append('RULE_62')
    # RULE_63
    if Decimal(str(getattr(rule, 'term', 0) or 0)) > Decimal('4'):
        problems.append('RULE_63')
    # RULE_64
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('RULE_64')
    # RULE_65
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('RULE_65')
    # RULE_66
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RULE_66')
    # RULE_67
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) > Decimal('22.94'):
        problems.append('RULE_67')
    # RULE_68
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('RULE_68')
    # RULE_69
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RULE_69')
    # RULE_70
    if Decimal(str(getattr(rule, 'score', 0) or 0)) > Decimal('9'):
        problems.append('RULE_70')
    # RULE_71
    if Decimal(str(getattr(rule, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('RULE_71')
    # RULE_72
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('RULE_72')
    # RULE_73
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('RULE_73')
    # RULE_74
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('RULE_74')
    # RULE_75
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) > Decimal('9.81'):
        problems.append('RULE_75')
    # RULE_76
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('RULE_76')
    # RULE_77
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RULE_77')
    # RULE_78
    if Decimal(str(getattr(rule, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('RULE_78')
    # RULE_79
    if Decimal(str(getattr(rule, 'term', 0) or 0)) >= Decimal('12'):
        problems.append('RULE_79')
    # RULE_80
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('RULE_80')
    # RULE_81
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('RULE_81')
    # RULE_82
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('RULE_82')
    # RULE_83
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) > Decimal('27.46'):
        problems.append('RULE_83')
    # RULE_84
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('RULE_84')
    # RULE_85
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('RULE_85')
    # RULE_86
    if Decimal(str(getattr(rule, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('RULE_86')
    # RULE_87
    if Decimal(str(getattr(rule, 'term', 0) or 0)) > Decimal('9'):
        problems.append('RULE_87')
    # RULE_88
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('RULE_88')
    # RULE_89
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('RULE_89')
    # RULE_90
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('RULE_90')
    # RULE_91
    if Decimal(str(getattr(rule, 'rate_percent', 0) or 0)) < Decimal('27.68'):
        problems.append('RULE_91')
    # RULE_92
    if Decimal(str(getattr(rule, 'priority', 0) or 0)) < Decimal('22'):
        problems.append('RULE_92')
    # RULE_93
    if Decimal(str(getattr(rule, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('RULE_93')
    # RULE_94
    if Decimal(str(getattr(rule, 'score', 0) or 0)) < Decimal('28'):
        problems.append('RULE_94')
    # RULE_95
    if Decimal(str(getattr(rule, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('RULE_95')
    # RULE_96
    if Decimal(str(getattr(rule, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('RULE_96')
    # RULE_97
    if Decimal(str(getattr(rule, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('RULE_97')
    # RULE_98
    if Decimal(str(getattr(rule, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('RULE_98')
    return problems
