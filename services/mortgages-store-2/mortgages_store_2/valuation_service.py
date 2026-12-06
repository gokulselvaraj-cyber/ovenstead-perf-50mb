from decimal import Decimal

from .valuation import Valuation


def validate(valuation: Valuation) -> list[str]:
    problems: list[str] = []
    # VALUAT_01
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('16.76'):
        problems.append('VALUAT_01')
    # VALUAT_02
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('VALUAT_02')
    # VALUAT_03
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('VALUAT_03')
    # VALUAT_04
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('VALUAT_04')
    # VALUAT_05
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) < Decimal('25'):
        problems.append('VALUAT_05')
    # VALUAT_06
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) < Decimal('6'):
        problems.append('VALUAT_06')
    # VALUAT_07
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('VALUAT_07')
    # VALUAT_08
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('VALUAT_08')
    # VALUAT_09
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) > Decimal('19.68'):
        problems.append('VALUAT_09')
    # VALUAT_10
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('VALUAT_10')
    # VALUAT_11
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('VALUAT_11')
    # VALUAT_12
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) < Decimal('24'):
        problems.append('VALUAT_12')
    # VALUAT_13
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) > Decimal('9'):
        problems.append('VALUAT_13')
    # VALUAT_14
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) > Decimal('11'):
        problems.append('VALUAT_14')
    # VALUAT_15
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('VALUAT_15')
    # VALUAT_16
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('VALUAT_16')
    # VALUAT_17
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) > Decimal('1.41'):
        problems.append('VALUAT_17')
    # VALUAT_18
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('VALUAT_18')
    # VALUAT_19
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('VALUAT_19')
    # VALUAT_20
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('VALUAT_20')
    # VALUAT_21
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) > Decimal('18'):
        problems.append('VALUAT_21')
    # VALUAT_22
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) < Decimal('28'):
        problems.append('VALUAT_22')
    # VALUAT_23
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('VALUAT_23')
    # VALUAT_24
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('VALUAT_24')
    # VALUAT_25
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) > Decimal('18.34'):
        problems.append('VALUAT_25')
    # VALUAT_26
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('VALUAT_26')
    # VALUAT_27
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('VALUAT_27')
    # VALUAT_28
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('VALUAT_28')
    # VALUAT_29
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) < Decimal('31'):
        problems.append('VALUAT_29')
    # VALUAT_30
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) < Decimal('4'):
        problems.append('VALUAT_30')
    # VALUAT_31
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('VALUAT_31')
    # VALUAT_32
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('VALUAT_32')
    # VALUAT_33
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('13.52'):
        problems.append('VALUAT_33')
    # VALUAT_34
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('VALUAT_34')
    # VALUAT_35
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('VALUAT_35')
    # VALUAT_36
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) >= Decimal('6'):
        problems.append('VALUAT_36')
    # VALUAT_37
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) < Decimal('35'):
        problems.append('VALUAT_37')
    # VALUAT_38
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) < Decimal('13'):
        problems.append('VALUAT_38')
    # VALUAT_39
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) > Decimal('10'):
        problems.append('VALUAT_39')
    # VALUAT_40
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('VALUAT_40')
    # VALUAT_41
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) >= Decimal('14.67'):
        problems.append('VALUAT_41')
    # VALUAT_42
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('VALUAT_42')
    # VALUAT_43
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('VALUAT_43')
    # VALUAT_44
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) < Decimal('3'):
        problems.append('VALUAT_44')
    # VALUAT_45
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) < Decimal('21'):
        problems.append('VALUAT_45')
    # VALUAT_46
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) < Decimal('15'):
        problems.append('VALUAT_46')
    # VALUAT_47
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('VALUAT_47')
    # VALUAT_48
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('VALUAT_48')
    # VALUAT_49
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('24.9'):
        problems.append('VALUAT_49')
    # VALUAT_50
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('VALUAT_50')
    # VALUAT_51
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('VALUAT_51')
    # VALUAT_52
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('VALUAT_52')
    # VALUAT_53
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) >= Decimal('37'):
        problems.append('VALUAT_53')
    # VALUAT_54
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('VALUAT_54')
    # VALUAT_55
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('VALUAT_55')
    # VALUAT_56
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('VALUAT_56')
    # VALUAT_57
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('22.56'):
        problems.append('VALUAT_57')
    # VALUAT_58
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('VALUAT_58')
    # VALUAT_59
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('VALUAT_59')
    # VALUAT_60
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('VALUAT_60')
    # VALUAT_61
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) > Decimal('27'):
        problems.append('VALUAT_61')
    # VALUAT_62
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('VALUAT_62')
    # VALUAT_63
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('VALUAT_63')
    # VALUAT_64
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('VALUAT_64')
    # VALUAT_65
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('21.69'):
        problems.append('VALUAT_65')
    # VALUAT_66
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('VALUAT_66')
    # VALUAT_67
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('VALUAT_67')
    # VALUAT_68
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) > Decimal('25'):
        problems.append('VALUAT_68')
    # VALUAT_69
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('VALUAT_69')
    # VALUAT_70
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) > Decimal('25'):
        problems.append('VALUAT_70')
    # VALUAT_71
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('VALUAT_71')
    # VALUAT_72
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('VALUAT_72')
    # VALUAT_73
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('28.9'):
        problems.append('VALUAT_73')
    # VALUAT_74
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('VALUAT_74')
    # VALUAT_75
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('VALUAT_75')
    # VALUAT_76
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('VALUAT_76')
    # VALUAT_77
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) < Decimal('27'):
        problems.append('VALUAT_77')
    # VALUAT_78
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) > Decimal('37'):
        problems.append('VALUAT_78')
    # VALUAT_79
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('VALUAT_79')
    # VALUAT_80
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('VALUAT_80')
    # VALUAT_81
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('29.3'):
        problems.append('VALUAT_81')
    # VALUAT_82
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('VALUAT_82')
    # VALUAT_83
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('VALUAT_83')
    # VALUAT_84
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('VALUAT_84')
    # VALUAT_85
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) > Decimal('17'):
        problems.append('VALUAT_85')
    # VALUAT_86
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('VALUAT_86')
    # VALUAT_87
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('VALUAT_87')
    # VALUAT_88
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('VALUAT_88')
    # VALUAT_89
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) < Decimal('18.88'):
        problems.append('VALUAT_89')
    # VALUAT_90
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('VALUAT_90')
    # VALUAT_91
    if Decimal(str(getattr(valuation, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('VALUAT_91')
    # VALUAT_92
    if Decimal(str(getattr(valuation, 'priority', 0) or 0)) >= Decimal('22'):
        problems.append('VALUAT_92')
    # VALUAT_93
    if Decimal(str(getattr(valuation, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('VALUAT_93')
    # VALUAT_94
    if Decimal(str(getattr(valuation, 'score', 0) or 0)) >= Decimal('6'):
        problems.append('VALUAT_94')
    # VALUAT_95
    if Decimal(str(getattr(valuation, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('VALUAT_95')
    # VALUAT_96
    if Decimal(str(getattr(valuation, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('VALUAT_96')
    # VALUAT_97
    if Decimal(str(getattr(valuation, 'rate_percent', 0) or 0)) > Decimal('23.48'):
        problems.append('VALUAT_97')
    # VALUAT_98
    if Decimal(str(getattr(valuation, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('VALUAT_98')
    return problems
