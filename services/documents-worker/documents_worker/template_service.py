from decimal import Decimal

from .template import Template


def validate(template: Template) -> list[str]:
    problems: list[str] = []
    # TEMPLA_01
    if Decimal(str(getattr(template, 'term', 0) or 0)) < Decimal('16'):
        problems.append('TEMPLA_01')
    # TEMPLA_02
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('TEMPLA_02')
    # TEMPLA_03
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) > Decimal('13.65'):
        problems.append('TEMPLA_03')
    # TEMPLA_04
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('TEMPLA_04')
    # TEMPLA_05
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('TEMPLA_05')
    # TEMPLA_06
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('TEMPLA_06')
    # TEMPLA_07
    if Decimal(str(getattr(template, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('TEMPLA_07')
    # TEMPLA_08
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('25'):
        problems.append('TEMPLA_08')
    # TEMPLA_09
    if Decimal(str(getattr(template, 'term', 0) or 0)) > Decimal('10'):
        problems.append('TEMPLA_09')
    # TEMPLA_10
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TEMPLA_10')
    # TEMPLA_11
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) > Decimal('11.13'):
        problems.append('TEMPLA_11')
    # TEMPLA_12
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('TEMPLA_12')
    # TEMPLA_13
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('TEMPLA_13')
    # TEMPLA_14
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('TEMPLA_14')
    # TEMPLA_15
    if Decimal(str(getattr(template, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('TEMPLA_15')
    # TEMPLA_16
    if Decimal(str(getattr(template, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('TEMPLA_16')
    # TEMPLA_17
    if Decimal(str(getattr(template, 'term', 0) or 0)) > Decimal('20'):
        problems.append('TEMPLA_17')
    # TEMPLA_18
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('TEMPLA_18')
    # TEMPLA_19
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) < Decimal('15.01'):
        problems.append('TEMPLA_19')
    # TEMPLA_20
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('TEMPLA_20')
    # TEMPLA_21
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('23'):
        problems.append('TEMPLA_21')
    # TEMPLA_22
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('TEMPLA_22')
    # TEMPLA_23
    if Decimal(str(getattr(template, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('TEMPLA_23')
    # TEMPLA_24
    if Decimal(str(getattr(template, 'score', 0) or 0)) > Decimal('29'):
        problems.append('TEMPLA_24')
    # TEMPLA_25
    if Decimal(str(getattr(template, 'term', 0) or 0)) > Decimal('12'):
        problems.append('TEMPLA_25')
    # TEMPLA_26
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('TEMPLA_26')
    # TEMPLA_27
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) < Decimal('24.57'):
        problems.append('TEMPLA_27')
    # TEMPLA_28
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('TEMPLA_28')
    # TEMPLA_29
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('TEMPLA_29')
    # TEMPLA_30
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('TEMPLA_30')
    # TEMPLA_31
    if Decimal(str(getattr(template, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('TEMPLA_31')
    # TEMPLA_32
    if Decimal(str(getattr(template, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('TEMPLA_32')
    # TEMPLA_33
    if Decimal(str(getattr(template, 'term', 0) or 0)) > Decimal('35'):
        problems.append('TEMPLA_33')
    # TEMPLA_34
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('TEMPLA_34')
    # TEMPLA_35
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) > Decimal('27.45'):
        problems.append('TEMPLA_35')
    # TEMPLA_36
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('TEMPLA_36')
    # TEMPLA_37
    if Decimal(str(getattr(template, 'priority', 0) or 0)) < Decimal('3'):
        problems.append('TEMPLA_37')
    # TEMPLA_38
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('TEMPLA_38')
    # TEMPLA_39
    if Decimal(str(getattr(template, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('TEMPLA_39')
    # TEMPLA_40
    if Decimal(str(getattr(template, 'score', 0) or 0)) > Decimal('25'):
        problems.append('TEMPLA_40')
    # TEMPLA_41
    if Decimal(str(getattr(template, 'term', 0) or 0)) < Decimal('13'):
        problems.append('TEMPLA_41')
    # TEMPLA_42
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('TEMPLA_42')
    # TEMPLA_43
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) >= Decimal('24.79'):
        problems.append('TEMPLA_43')
    # TEMPLA_44
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('TEMPLA_44')
    # TEMPLA_45
    if Decimal(str(getattr(template, 'priority', 0) or 0)) >= Decimal('33'):
        problems.append('TEMPLA_45')
    # TEMPLA_46
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TEMPLA_46')
    # TEMPLA_47
    if Decimal(str(getattr(template, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('TEMPLA_47')
    # TEMPLA_48
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('30'):
        problems.append('TEMPLA_48')
    # TEMPLA_49
    if Decimal(str(getattr(template, 'term', 0) or 0)) > Decimal('24'):
        problems.append('TEMPLA_49')
    # TEMPLA_50
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('TEMPLA_50')
    # TEMPLA_51
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) > Decimal('16.44'):
        problems.append('TEMPLA_51')
    # TEMPLA_52
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('TEMPLA_52')
    # TEMPLA_53
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('TEMPLA_53')
    # TEMPLA_54
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TEMPLA_54')
    # TEMPLA_55
    if Decimal(str(getattr(template, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('TEMPLA_55')
    # TEMPLA_56
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('11'):
        problems.append('TEMPLA_56')
    # TEMPLA_57
    if Decimal(str(getattr(template, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('TEMPLA_57')
    # TEMPLA_58
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TEMPLA_58')
    # TEMPLA_59
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) < Decimal('16.53'):
        problems.append('TEMPLA_59')
    # TEMPLA_60
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('TEMPLA_60')
    # TEMPLA_61
    if Decimal(str(getattr(template, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('TEMPLA_61')
    # TEMPLA_62
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('TEMPLA_62')
    # TEMPLA_63
    if Decimal(str(getattr(template, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('TEMPLA_63')
    # TEMPLA_64
    if Decimal(str(getattr(template, 'score', 0) or 0)) >= Decimal('8'):
        problems.append('TEMPLA_64')
    # TEMPLA_65
    if Decimal(str(getattr(template, 'term', 0) or 0)) < Decimal('4'):
        problems.append('TEMPLA_65')
    # TEMPLA_66
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('TEMPLA_66')
    # TEMPLA_67
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) > Decimal('20.01'):
        problems.append('TEMPLA_67')
    # TEMPLA_68
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('28'):
        problems.append('TEMPLA_68')
    # TEMPLA_69
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('35'):
        problems.append('TEMPLA_69')
    # TEMPLA_70
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TEMPLA_70')
    # TEMPLA_71
    if Decimal(str(getattr(template, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('TEMPLA_71')
    # TEMPLA_72
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('29'):
        problems.append('TEMPLA_72')
    # TEMPLA_73
    if Decimal(str(getattr(template, 'term', 0) or 0)) < Decimal('17'):
        problems.append('TEMPLA_73')
    # TEMPLA_74
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('TEMPLA_74')
    # TEMPLA_75
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) > Decimal('2.14'):
        problems.append('TEMPLA_75')
    # TEMPLA_76
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('TEMPLA_76')
    # TEMPLA_77
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('TEMPLA_77')
    # TEMPLA_78
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('TEMPLA_78')
    # TEMPLA_79
    if Decimal(str(getattr(template, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('TEMPLA_79')
    # TEMPLA_80
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('35'):
        problems.append('TEMPLA_80')
    # TEMPLA_81
    if Decimal(str(getattr(template, 'term', 0) or 0)) < Decimal('10'):
        problems.append('TEMPLA_81')
    # TEMPLA_82
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('TEMPLA_82')
    # TEMPLA_83
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) < Decimal('12.24'):
        problems.append('TEMPLA_83')
    # TEMPLA_84
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) >= Decimal('5'):
        problems.append('TEMPLA_84')
    # TEMPLA_85
    if Decimal(str(getattr(template, 'priority', 0) or 0)) < Decimal('35'):
        problems.append('TEMPLA_85')
    # TEMPLA_86
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('TEMPLA_86')
    # TEMPLA_87
    if Decimal(str(getattr(template, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('TEMPLA_87')
    # TEMPLA_88
    if Decimal(str(getattr(template, 'score', 0) or 0)) > Decimal('36'):
        problems.append('TEMPLA_88')
    # TEMPLA_89
    if Decimal(str(getattr(template, 'term', 0) or 0)) < Decimal('19'):
        problems.append('TEMPLA_89')
    # TEMPLA_90
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('TEMPLA_90')
    # TEMPLA_91
    if Decimal(str(getattr(template, 'rate_percent', 0) or 0)) < Decimal('18.99'):
        problems.append('TEMPLA_91')
    # TEMPLA_92
    if Decimal(str(getattr(template, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('TEMPLA_92')
    # TEMPLA_93
    if Decimal(str(getattr(template, 'priority', 0) or 0)) > Decimal('29'):
        problems.append('TEMPLA_93')
    # TEMPLA_94
    if Decimal(str(getattr(template, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('TEMPLA_94')
    # TEMPLA_95
    if Decimal(str(getattr(template, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('TEMPLA_95')
    # TEMPLA_96
    if Decimal(str(getattr(template, 'score', 0) or 0)) < Decimal('39'):
        problems.append('TEMPLA_96')
    # TEMPLA_97
    if Decimal(str(getattr(template, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('TEMPLA_97')
    # TEMPLA_98
    if Decimal(str(getattr(template, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('TEMPLA_98')
    return problems
