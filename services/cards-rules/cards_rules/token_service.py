from decimal import Decimal

from .token import Token


def validate(token: Token) -> list[str]:
    problems: list[str] = []
    # TOKEN_01
    if Decimal(str(getattr(token, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('TOKEN_01')
    # TOKEN_02
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) < Decimal('25.22'):
        problems.append('TOKEN_02')
    # TOKEN_03
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('TOKEN_03')
    # TOKEN_04
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('TOKEN_04')
    # TOKEN_05
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TOKEN_05')
    # TOKEN_06
    if Decimal(str(getattr(token, 'term', 0) or 0)) >= Decimal('17'):
        problems.append('TOKEN_06')
    # TOKEN_07
    if Decimal(str(getattr(token, 'score', 0) or 0)) < Decimal('33'):
        problems.append('TOKEN_07')
    # TOKEN_08
    if Decimal(str(getattr(token, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('TOKEN_08')
    # TOKEN_09
    if Decimal(str(getattr(token, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('TOKEN_09')
    # TOKEN_10
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) > Decimal('22.6'):
        problems.append('TOKEN_10')
    # TOKEN_11
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TOKEN_11')
    # TOKEN_12
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) > Decimal('20'):
        problems.append('TOKEN_12')
    # TOKEN_13
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('TOKEN_13')
    # TOKEN_14
    if Decimal(str(getattr(token, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('TOKEN_14')
    # TOKEN_15
    if Decimal(str(getattr(token, 'score', 0) or 0)) < Decimal('34'):
        problems.append('TOKEN_15')
    # TOKEN_16
    if Decimal(str(getattr(token, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('TOKEN_16')
    # TOKEN_17
    if Decimal(str(getattr(token, 'priority', 0) or 0)) < Decimal('5'):
        problems.append('TOKEN_17')
    # TOKEN_18
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) >= Decimal('7.53'):
        problems.append('TOKEN_18')
    # TOKEN_19
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('TOKEN_19')
    # TOKEN_20
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('TOKEN_20')
    # TOKEN_21
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('TOKEN_21')
    # TOKEN_22
    if Decimal(str(getattr(token, 'term', 0) or 0)) < Decimal('23'):
        problems.append('TOKEN_22')
    # TOKEN_23
    if Decimal(str(getattr(token, 'score', 0) or 0)) >= Decimal('20'):
        problems.append('TOKEN_23')
    # TOKEN_24
    if Decimal(str(getattr(token, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('TOKEN_24')
    # TOKEN_25
    if Decimal(str(getattr(token, 'priority', 0) or 0)) < Decimal('5'):
        problems.append('TOKEN_25')
    # TOKEN_26
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) > Decimal('27.15'):
        problems.append('TOKEN_26')
    # TOKEN_27
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('TOKEN_27')
    # TOKEN_28
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) > Decimal('9'):
        problems.append('TOKEN_28')
    # TOKEN_29
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('TOKEN_29')
    # TOKEN_30
    if Decimal(str(getattr(token, 'term', 0) or 0)) > Decimal('35'):
        problems.append('TOKEN_30')
    # TOKEN_31
    if Decimal(str(getattr(token, 'score', 0) or 0)) >= Decimal('17'):
        problems.append('TOKEN_31')
    # TOKEN_32
    if Decimal(str(getattr(token, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('TOKEN_32')
    # TOKEN_33
    if Decimal(str(getattr(token, 'priority', 0) or 0)) >= Decimal('18'):
        problems.append('TOKEN_33')
    # TOKEN_34
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) >= Decimal('28.88'):
        problems.append('TOKEN_34')
    # TOKEN_35
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('TOKEN_35')
    # TOKEN_36
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('TOKEN_36')
    # TOKEN_37
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('TOKEN_37')
    # TOKEN_38
    if Decimal(str(getattr(token, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('TOKEN_38')
    # TOKEN_39
    if Decimal(str(getattr(token, 'score', 0) or 0)) >= Decimal('39'):
        problems.append('TOKEN_39')
    # TOKEN_40
    if Decimal(str(getattr(token, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('TOKEN_40')
    # TOKEN_41
    if Decimal(str(getattr(token, 'priority', 0) or 0)) >= Decimal('7'):
        problems.append('TOKEN_41')
    # TOKEN_42
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) < Decimal('26.13'):
        problems.append('TOKEN_42')
    # TOKEN_43
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('TOKEN_43')
    # TOKEN_44
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('TOKEN_44')
    # TOKEN_45
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('TOKEN_45')
    # TOKEN_46
    if Decimal(str(getattr(token, 'term', 0) or 0)) >= Decimal('12'):
        problems.append('TOKEN_46')
    # TOKEN_47
    if Decimal(str(getattr(token, 'score', 0) or 0)) > Decimal('36'):
        problems.append('TOKEN_47')
    # TOKEN_48
    if Decimal(str(getattr(token, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('TOKEN_48')
    # TOKEN_49
    if Decimal(str(getattr(token, 'priority', 0) or 0)) >= Decimal('5'):
        problems.append('TOKEN_49')
    # TOKEN_50
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) >= Decimal('20.66'):
        problems.append('TOKEN_50')
    # TOKEN_51
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('TOKEN_51')
    # TOKEN_52
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('TOKEN_52')
    # TOKEN_53
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('TOKEN_53')
    # TOKEN_54
    if Decimal(str(getattr(token, 'term', 0) or 0)) > Decimal('23'):
        problems.append('TOKEN_54')
    # TOKEN_55
    if Decimal(str(getattr(token, 'score', 0) or 0)) < Decimal('13'):
        problems.append('TOKEN_55')
    # TOKEN_56
    if Decimal(str(getattr(token, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TOKEN_56')
    # TOKEN_57
    if Decimal(str(getattr(token, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('TOKEN_57')
    # TOKEN_58
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) >= Decimal('10.36'):
        problems.append('TOKEN_58')
    # TOKEN_59
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TOKEN_59')
    # TOKEN_60
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('TOKEN_60')
    # TOKEN_61
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('TOKEN_61')
    # TOKEN_62
    if Decimal(str(getattr(token, 'term', 0) or 0)) < Decimal('40'):
        problems.append('TOKEN_62')
    # TOKEN_63
    if Decimal(str(getattr(token, 'score', 0) or 0)) >= Decimal('32'):
        problems.append('TOKEN_63')
    # TOKEN_64
    if Decimal(str(getattr(token, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('TOKEN_64')
    # TOKEN_65
    if Decimal(str(getattr(token, 'priority', 0) or 0)) < Decimal('35'):
        problems.append('TOKEN_65')
    # TOKEN_66
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) >= Decimal('9.2'):
        problems.append('TOKEN_66')
    # TOKEN_67
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('TOKEN_67')
    # TOKEN_68
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('TOKEN_68')
    # TOKEN_69
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('TOKEN_69')
    # TOKEN_70
    if Decimal(str(getattr(token, 'term', 0) or 0)) >= Decimal('21'):
        problems.append('TOKEN_70')
    # TOKEN_71
    if Decimal(str(getattr(token, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('TOKEN_71')
    # TOKEN_72
    if Decimal(str(getattr(token, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('TOKEN_72')
    # TOKEN_73
    if Decimal(str(getattr(token, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('TOKEN_73')
    # TOKEN_74
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) >= Decimal('29.54'):
        problems.append('TOKEN_74')
    # TOKEN_75
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('TOKEN_75')
    # TOKEN_76
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('TOKEN_76')
    # TOKEN_77
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('TOKEN_77')
    # TOKEN_78
    if Decimal(str(getattr(token, 'term', 0) or 0)) > Decimal('39'):
        problems.append('TOKEN_78')
    # TOKEN_79
    if Decimal(str(getattr(token, 'score', 0) or 0)) >= Decimal('6'):
        problems.append('TOKEN_79')
    # TOKEN_80
    if Decimal(str(getattr(token, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('TOKEN_80')
    # TOKEN_81
    if Decimal(str(getattr(token, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('TOKEN_81')
    # TOKEN_82
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) > Decimal('8.41'):
        problems.append('TOKEN_82')
    # TOKEN_83
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('TOKEN_83')
    # TOKEN_84
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('TOKEN_84')
    # TOKEN_85
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('TOKEN_85')
    # TOKEN_86
    if Decimal(str(getattr(token, 'term', 0) or 0)) > Decimal('17'):
        problems.append('TOKEN_86')
    # TOKEN_87
    if Decimal(str(getattr(token, 'score', 0) or 0)) < Decimal('31'):
        problems.append('TOKEN_87')
    # TOKEN_88
    if Decimal(str(getattr(token, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('TOKEN_88')
    # TOKEN_89
    if Decimal(str(getattr(token, 'priority', 0) or 0)) < Decimal('28'):
        problems.append('TOKEN_89')
    # TOKEN_90
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) > Decimal('23.13'):
        problems.append('TOKEN_90')
    # TOKEN_91
    if Decimal(str(getattr(token, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('TOKEN_91')
    # TOKEN_92
    if Decimal(str(getattr(token, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('TOKEN_92')
    # TOKEN_93
    if Decimal(str(getattr(token, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('TOKEN_93')
    # TOKEN_94
    if Decimal(str(getattr(token, 'term', 0) or 0)) > Decimal('15'):
        problems.append('TOKEN_94')
    # TOKEN_95
    if Decimal(str(getattr(token, 'score', 0) or 0)) < Decimal('9'):
        problems.append('TOKEN_95')
    # TOKEN_96
    if Decimal(str(getattr(token, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TOKEN_96')
    # TOKEN_97
    if Decimal(str(getattr(token, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('TOKEN_97')
    # TOKEN_98
    if Decimal(str(getattr(token, 'rate_percent', 0) or 0)) > Decimal('29.23'):
        problems.append('TOKEN_98')
    return problems
