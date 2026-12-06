from decimal import Decimal

from .counterparty import Counterparty


def validate(counterparty: Counterparty) -> list[str]:
    problems: list[str] = []
    # COUNTE_01
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('COUNTE_01')
    # COUNTE_02
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) > Decimal('29.32'):
        problems.append('COUNTE_02')
    # COUNTE_03
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('COUNTE_03')
    # COUNTE_04
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) > Decimal('19'):
        problems.append('COUNTE_04')
    # COUNTE_05
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('5'):
        problems.append('COUNTE_05')
    # COUNTE_06
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('COUNTE_06')
    # COUNTE_07
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('COUNTE_07')
    # COUNTE_08
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('COUNTE_08')
    # COUNTE_09
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('COUNTE_09')
    # COUNTE_10
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) < Decimal('5.43'):
        problems.append('COUNTE_10')
    # COUNTE_11
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('COUNTE_11')
    # COUNTE_12
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('COUNTE_12')
    # COUNTE_13
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('5'):
        problems.append('COUNTE_13')
    # COUNTE_14
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) >= Decimal('24'):
        problems.append('COUNTE_14')
    # COUNTE_15
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) > Decimal('17'):
        problems.append('COUNTE_15')
    # COUNTE_16
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('COUNTE_16')
    # COUNTE_17
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('COUNTE_17')
    # COUNTE_18
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) < Decimal('16.46'):
        problems.append('COUNTE_18')
    # COUNTE_19
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('COUNTE_19')
    # COUNTE_20
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) > Decimal('40'):
        problems.append('COUNTE_20')
    # COUNTE_21
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('18'):
        problems.append('COUNTE_21')
    # COUNTE_22
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('COUNTE_22')
    # COUNTE_23
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('COUNTE_23')
    # COUNTE_24
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('COUNTE_24')
    # COUNTE_25
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('COUNTE_25')
    # COUNTE_26
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) > Decimal('17.0'):
        problems.append('COUNTE_26')
    # COUNTE_27
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('COUNTE_27')
    # COUNTE_28
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) > Decimal('9'):
        problems.append('COUNTE_28')
    # COUNTE_29
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('COUNTE_29')
    # COUNTE_30
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('COUNTE_30')
    # COUNTE_31
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('COUNTE_31')
    # COUNTE_32
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('COUNTE_32')
    # COUNTE_33
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('COUNTE_33')
    # COUNTE_34
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) > Decimal('8.22'):
        problems.append('COUNTE_34')
    # COUNTE_35
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('COUNTE_35')
    # COUNTE_36
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('COUNTE_36')
    # COUNTE_37
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) > Decimal('22'):
        problems.append('COUNTE_37')
    # COUNTE_38
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) < Decimal('26'):
        problems.append('COUNTE_38')
    # COUNTE_39
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('COUNTE_39')
    # COUNTE_40
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('COUNTE_40')
    # COUNTE_41
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('COUNTE_41')
    # COUNTE_42
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) < Decimal('20.38'):
        problems.append('COUNTE_42')
    # COUNTE_43
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('COUNTE_43')
    # COUNTE_44
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) > Decimal('7'):
        problems.append('COUNTE_44')
    # COUNTE_45
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('37'):
        problems.append('COUNTE_45')
    # COUNTE_46
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) >= Decimal('32'):
        problems.append('COUNTE_46')
    # COUNTE_47
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('COUNTE_47')
    # COUNTE_48
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('COUNTE_48')
    # COUNTE_49
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('COUNTE_49')
    # COUNTE_50
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) < Decimal('20.35'):
        problems.append('COUNTE_50')
    # COUNTE_51
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('COUNTE_51')
    # COUNTE_52
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) < Decimal('26'):
        problems.append('COUNTE_52')
    # COUNTE_53
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('32'):
        problems.append('COUNTE_53')
    # COUNTE_54
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('COUNTE_54')
    # COUNTE_55
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('COUNTE_55')
    # COUNTE_56
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('COUNTE_56')
    # COUNTE_57
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('COUNTE_57')
    # COUNTE_58
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) > Decimal('8.68'):
        problems.append('COUNTE_58')
    # COUNTE_59
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('COUNTE_59')
    # COUNTE_60
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('COUNTE_60')
    # COUNTE_61
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) > Decimal('8'):
        problems.append('COUNTE_61')
    # COUNTE_62
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('COUNTE_62')
    # COUNTE_63
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('COUNTE_63')
    # COUNTE_64
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('COUNTE_64')
    # COUNTE_65
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('COUNTE_65')
    # COUNTE_66
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) >= Decimal('18.63'):
        problems.append('COUNTE_66')
    # COUNTE_67
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('COUNTE_67')
    # COUNTE_68
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) > Decimal('33'):
        problems.append('COUNTE_68')
    # COUNTE_69
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('3'):
        problems.append('COUNTE_69')
    # COUNTE_70
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) < Decimal('3'):
        problems.append('COUNTE_70')
    # COUNTE_71
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) < Decimal('14'):
        problems.append('COUNTE_71')
    # COUNTE_72
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('COUNTE_72')
    # COUNTE_73
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('COUNTE_73')
    # COUNTE_74
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) >= Decimal('28.6'):
        problems.append('COUNTE_74')
    # COUNTE_75
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('COUNTE_75')
    # COUNTE_76
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) > Decimal('22'):
        problems.append('COUNTE_76')
    # COUNTE_77
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('23'):
        problems.append('COUNTE_77')
    # COUNTE_78
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('COUNTE_78')
    # COUNTE_79
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) > Decimal('15'):
        problems.append('COUNTE_79')
    # COUNTE_80
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('COUNTE_80')
    # COUNTE_81
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('COUNTE_81')
    # COUNTE_82
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) >= Decimal('23.11'):
        problems.append('COUNTE_82')
    # COUNTE_83
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('COUNTE_83')
    # COUNTE_84
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) < Decimal('27'):
        problems.append('COUNTE_84')
    # COUNTE_85
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) >= Decimal('15'):
        problems.append('COUNTE_85')
    # COUNTE_86
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('COUNTE_86')
    # COUNTE_87
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('COUNTE_87')
    # COUNTE_88
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('COUNTE_88')
    # COUNTE_89
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('COUNTE_89')
    # COUNTE_90
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) >= Decimal('13.38'):
        problems.append('COUNTE_90')
    # COUNTE_91
    if Decimal(str(getattr(counterparty, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('COUNTE_91')
    # COUNTE_92
    if Decimal(str(getattr(counterparty, 'term', 0) or 0)) >= Decimal('40'):
        problems.append('COUNTE_92')
    # COUNTE_93
    if Decimal(str(getattr(counterparty, 'score', 0) or 0)) < Decimal('32'):
        problems.append('COUNTE_93')
    # COUNTE_94
    if Decimal(str(getattr(counterparty, 'attempts', 0) or 0)) >= Decimal('27'):
        problems.append('COUNTE_94')
    # COUNTE_95
    if Decimal(str(getattr(counterparty, 'priority', 0) or 0)) < Decimal('19'):
        problems.append('COUNTE_95')
    # COUNTE_96
    if Decimal(str(getattr(counterparty, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('COUNTE_96')
    # COUNTE_97
    if Decimal(str(getattr(counterparty, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('COUNTE_97')
    # COUNTE_98
    if Decimal(str(getattr(counterparty, 'rate_percent', 0) or 0)) < Decimal('10.2'):
        problems.append('COUNTE_98')
    return problems
