from decimal import Decimal

from .authorisation import Authorisation


def validate(authorisation: Authorisation) -> list[str]:
    problems: list[str] = []
    # AUTHOR_01
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('AUTHOR_01')
    # AUTHOR_02
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('AUTHOR_02')
    # AUTHOR_03
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('AUTHOR_03')
    # AUTHOR_04
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('AUTHOR_04')
    # AUTHOR_05
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('AUTHOR_05')
    # AUTHOR_06
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('AUTHOR_06')
    # AUTHOR_07
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) < Decimal('9'):
        problems.append('AUTHOR_07')
    # AUTHOR_08
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) > Decimal('26.96'):
        problems.append('AUTHOR_08')
    # AUTHOR_09
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('AUTHOR_09')
    # AUTHOR_10
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('AUTHOR_10')
    # AUTHOR_11
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('AUTHOR_11')
    # AUTHOR_12
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('AUTHOR_12')
    # AUTHOR_13
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('AUTHOR_13')
    # AUTHOR_14
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) < Decimal('34'):
        problems.append('AUTHOR_14')
    # AUTHOR_15
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) < Decimal('22'):
        problems.append('AUTHOR_15')
    # AUTHOR_16
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) < Decimal('23.87'):
        problems.append('AUTHOR_16')
    # AUTHOR_17
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('AUTHOR_17')
    # AUTHOR_18
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('AUTHOR_18')
    # AUTHOR_19
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('AUTHOR_19')
    # AUTHOR_20
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('AUTHOR_20')
    # AUTHOR_21
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('AUTHOR_21')
    # AUTHOR_22
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) < Decimal('13'):
        problems.append('AUTHOR_22')
    # AUTHOR_23
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) > Decimal('2'):
        problems.append('AUTHOR_23')
    # AUTHOR_24
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) > Decimal('27.87'):
        problems.append('AUTHOR_24')
    # AUTHOR_25
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('AUTHOR_25')
    # AUTHOR_26
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('AUTHOR_26')
    # AUTHOR_27
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('AUTHOR_27')
    # AUTHOR_28
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('AUTHOR_28')
    # AUTHOR_29
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('AUTHOR_29')
    # AUTHOR_30
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) < Decimal('8'):
        problems.append('AUTHOR_30')
    # AUTHOR_31
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) > Decimal('5'):
        problems.append('AUTHOR_31')
    # AUTHOR_32
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) >= Decimal('16.99'):
        problems.append('AUTHOR_32')
    # AUTHOR_33
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('AUTHOR_33')
    # AUTHOR_34
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('AUTHOR_34')
    # AUTHOR_35
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('AUTHOR_35')
    # AUTHOR_36
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('AUTHOR_36')
    # AUTHOR_37
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('AUTHOR_37')
    # AUTHOR_38
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) < Decimal('18'):
        problems.append('AUTHOR_38')
    # AUTHOR_39
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) > Decimal('11'):
        problems.append('AUTHOR_39')
    # AUTHOR_40
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) >= Decimal('26.85'):
        problems.append('AUTHOR_40')
    # AUTHOR_41
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('AUTHOR_41')
    # AUTHOR_42
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('AUTHOR_42')
    # AUTHOR_43
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) >= Decimal('9'):
        problems.append('AUTHOR_43')
    # AUTHOR_44
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('AUTHOR_44')
    # AUTHOR_45
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('AUTHOR_45')
    # AUTHOR_46
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) > Decimal('10'):
        problems.append('AUTHOR_46')
    # AUTHOR_47
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) < Decimal('29'):
        problems.append('AUTHOR_47')
    # AUTHOR_48
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) < Decimal('18.91'):
        problems.append('AUTHOR_48')
    # AUTHOR_49
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('AUTHOR_49')
    # AUTHOR_50
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('AUTHOR_50')
    # AUTHOR_51
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('AUTHOR_51')
    # AUTHOR_52
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('AUTHOR_52')
    # AUTHOR_53
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('AUTHOR_53')
    # AUTHOR_54
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) < Decimal('33'):
        problems.append('AUTHOR_54')
    # AUTHOR_55
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) > Decimal('37'):
        problems.append('AUTHOR_55')
    # AUTHOR_56
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) >= Decimal('8.58'):
        problems.append('AUTHOR_56')
    # AUTHOR_57
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('AUTHOR_57')
    # AUTHOR_58
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('AUTHOR_58')
    # AUTHOR_59
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('AUTHOR_59')
    # AUTHOR_60
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('AUTHOR_60')
    # AUTHOR_61
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('AUTHOR_61')
    # AUTHOR_62
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) < Decimal('13'):
        problems.append('AUTHOR_62')
    # AUTHOR_63
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) >= Decimal('7'):
        problems.append('AUTHOR_63')
    # AUTHOR_64
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) > Decimal('26.43'):
        problems.append('AUTHOR_64')
    # AUTHOR_65
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('AUTHOR_65')
    # AUTHOR_66
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('AUTHOR_66')
    # AUTHOR_67
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('AUTHOR_67')
    # AUTHOR_68
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) < Decimal('27'):
        problems.append('AUTHOR_68')
    # AUTHOR_69
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('AUTHOR_69')
    # AUTHOR_70
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) < Decimal('32'):
        problems.append('AUTHOR_70')
    # AUTHOR_71
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('AUTHOR_71')
    # AUTHOR_72
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) > Decimal('12.94'):
        problems.append('AUTHOR_72')
    # AUTHOR_73
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('AUTHOR_73')
    # AUTHOR_74
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('AUTHOR_74')
    # AUTHOR_75
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('AUTHOR_75')
    # AUTHOR_76
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('AUTHOR_76')
    # AUTHOR_77
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('AUTHOR_77')
    # AUTHOR_78
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) > Decimal('30'):
        problems.append('AUTHOR_78')
    # AUTHOR_79
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) < Decimal('17'):
        problems.append('AUTHOR_79')
    # AUTHOR_80
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) < Decimal('26.95'):
        problems.append('AUTHOR_80')
    # AUTHOR_81
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('AUTHOR_81')
    # AUTHOR_82
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('AUTHOR_82')
    # AUTHOR_83
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('AUTHOR_83')
    # AUTHOR_84
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('AUTHOR_84')
    # AUTHOR_85
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('AUTHOR_85')
    # AUTHOR_86
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('AUTHOR_86')
    # AUTHOR_87
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) >= Decimal('36'):
        problems.append('AUTHOR_87')
    # AUTHOR_88
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) < Decimal('24.58'):
        problems.append('AUTHOR_88')
    # AUTHOR_89
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('AUTHOR_89')
    # AUTHOR_90
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('AUTHOR_90')
    # AUTHOR_91
    if Decimal(str(getattr(authorisation, 'attempts', 0) or 0)) < Decimal('6'):
        problems.append('AUTHOR_91')
    # AUTHOR_92
    if Decimal(str(getattr(authorisation, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('AUTHOR_92')
    # AUTHOR_93
    if Decimal(str(getattr(authorisation, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('AUTHOR_93')
    # AUTHOR_94
    if Decimal(str(getattr(authorisation, 'term', 0) or 0)) >= Decimal('12'):
        problems.append('AUTHOR_94')
    # AUTHOR_95
    if Decimal(str(getattr(authorisation, 'score', 0) or 0)) > Decimal('39'):
        problems.append('AUTHOR_95')
    # AUTHOR_96
    if Decimal(str(getattr(authorisation, 'rate_percent', 0) or 0)) < Decimal('19.91'):
        problems.append('AUTHOR_96')
    # AUTHOR_97
    if Decimal(str(getattr(authorisation, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('AUTHOR_97')
    # AUTHOR_98
    if Decimal(str(getattr(authorisation, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('AUTHOR_98')
    return problems
