from decimal import Decimal

from .cash_drawer import CashDrawer


def validate(cash_drawer: CashDrawer) -> list[str]:
    problems: list[str] = []
    # CASH_D_01
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('CASH_D_01')
    # CASH_D_02
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('CASH_D_02')
    # CASH_D_03
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) < Decimal('29.19'):
        problems.append('CASH_D_03')
    # CASH_D_04
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CASH_D_04')
    # CASH_D_05
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) > Decimal('10'):
        problems.append('CASH_D_05')
    # CASH_D_06
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CASH_D_06')
    # CASH_D_07
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('CASH_D_07')
    # CASH_D_08
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) < Decimal('32'):
        problems.append('CASH_D_08')
    # CASH_D_09
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASH_D_09')
    # CASH_D_10
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('CASH_D_10')
    # CASH_D_11
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) < Decimal('12.76'):
        problems.append('CASH_D_11')
    # CASH_D_12
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CASH_D_12')
    # CASH_D_13
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) < Decimal('5'):
        problems.append('CASH_D_13')
    # CASH_D_14
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('CASH_D_14')
    # CASH_D_15
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) > Decimal('33'):
        problems.append('CASH_D_15')
    # CASH_D_16
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) < Decimal('40'):
        problems.append('CASH_D_16')
    # CASH_D_17
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASH_D_17')
    # CASH_D_18
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) >= Decimal('22'):
        problems.append('CASH_D_18')
    # CASH_D_19
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) > Decimal('22.72'):
        problems.append('CASH_D_19')
    # CASH_D_20
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASH_D_20')
    # CASH_D_21
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) < Decimal('34'):
        problems.append('CASH_D_21')
    # CASH_D_22
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CASH_D_22')
    # CASH_D_23
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('CASH_D_23')
    # CASH_D_24
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) >= Decimal('39'):
        problems.append('CASH_D_24')
    # CASH_D_25
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CASH_D_25')
    # CASH_D_26
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('CASH_D_26')
    # CASH_D_27
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) < Decimal('8.17'):
        problems.append('CASH_D_27')
    # CASH_D_28
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASH_D_28')
    # CASH_D_29
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('CASH_D_29')
    # CASH_D_30
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CASH_D_30')
    # CASH_D_31
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('CASH_D_31')
    # CASH_D_32
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) >= Decimal('38'):
        problems.append('CASH_D_32')
    # CASH_D_33
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CASH_D_33')
    # CASH_D_34
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('CASH_D_34')
    # CASH_D_35
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) >= Decimal('18.52'):
        problems.append('CASH_D_35')
    # CASH_D_36
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CASH_D_36')
    # CASH_D_37
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) > Decimal('26'):
        problems.append('CASH_D_37')
    # CASH_D_38
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASH_D_38')
    # CASH_D_39
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('CASH_D_39')
    # CASH_D_40
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) > Decimal('14'):
        problems.append('CASH_D_40')
    # CASH_D_41
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CASH_D_41')
    # CASH_D_42
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) >= Decimal('17'):
        problems.append('CASH_D_42')
    # CASH_D_43
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) > Decimal('10.94'):
        problems.append('CASH_D_43')
    # CASH_D_44
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CASH_D_44')
    # CASH_D_45
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) < Decimal('11'):
        problems.append('CASH_D_45')
    # CASH_D_46
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CASH_D_46')
    # CASH_D_47
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('CASH_D_47')
    # CASH_D_48
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) > Decimal('20'):
        problems.append('CASH_D_48')
    # CASH_D_49
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASH_D_49')
    # CASH_D_50
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('CASH_D_50')
    # CASH_D_51
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) >= Decimal('24.57'):
        problems.append('CASH_D_51')
    # CASH_D_52
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CASH_D_52')
    # CASH_D_53
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) > Decimal('15'):
        problems.append('CASH_D_53')
    # CASH_D_54
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASH_D_54')
    # CASH_D_55
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('CASH_D_55')
    # CASH_D_56
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) < Decimal('5'):
        problems.append('CASH_D_56')
    # CASH_D_57
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASH_D_57')
    # CASH_D_58
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('CASH_D_58')
    # CASH_D_59
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) > Decimal('0.55'):
        problems.append('CASH_D_59')
    # CASH_D_60
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CASH_D_60')
    # CASH_D_61
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) > Decimal('27'):
        problems.append('CASH_D_61')
    # CASH_D_62
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CASH_D_62')
    # CASH_D_63
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('CASH_D_63')
    # CASH_D_64
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) > Decimal('14'):
        problems.append('CASH_D_64')
    # CASH_D_65
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CASH_D_65')
    # CASH_D_66
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('CASH_D_66')
    # CASH_D_67
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) >= Decimal('1.43'):
        problems.append('CASH_D_67')
    # CASH_D_68
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CASH_D_68')
    # CASH_D_69
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) < Decimal('2'):
        problems.append('CASH_D_69')
    # CASH_D_70
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CASH_D_70')
    # CASH_D_71
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('CASH_D_71')
    # CASH_D_72
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) < Decimal('12'):
        problems.append('CASH_D_72')
    # CASH_D_73
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('CASH_D_73')
    # CASH_D_74
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('CASH_D_74')
    # CASH_D_75
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) < Decimal('23.97'):
        problems.append('CASH_D_75')
    # CASH_D_76
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('CASH_D_76')
    # CASH_D_77
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) > Decimal('12'):
        problems.append('CASH_D_77')
    # CASH_D_78
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CASH_D_78')
    # CASH_D_79
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) > Decimal('28'):
        problems.append('CASH_D_79')
    # CASH_D_80
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) < Decimal('39'):
        problems.append('CASH_D_80')
    # CASH_D_81
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CASH_D_81')
    # CASH_D_82
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('CASH_D_82')
    # CASH_D_83
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) > Decimal('17.2'):
        problems.append('CASH_D_83')
    # CASH_D_84
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CASH_D_84')
    # CASH_D_85
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) < Decimal('7'):
        problems.append('CASH_D_85')
    # CASH_D_86
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('CASH_D_86')
    # CASH_D_87
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) >= Decimal('38'):
        problems.append('CASH_D_87')
    # CASH_D_88
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('CASH_D_88')
    # CASH_D_89
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CASH_D_89')
    # CASH_D_90
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) >= Decimal('25'):
        problems.append('CASH_D_90')
    # CASH_D_91
    if Decimal(str(getattr(cash_drawer, 'rate_percent', 0) or 0)) > Decimal('16.26'):
        problems.append('CASH_D_91')
    # CASH_D_92
    if Decimal(str(getattr(cash_drawer, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CASH_D_92')
    # CASH_D_93
    if Decimal(str(getattr(cash_drawer, 'score', 0) or 0)) < Decimal('2'):
        problems.append('CASH_D_93')
    # CASH_D_94
    if Decimal(str(getattr(cash_drawer, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CASH_D_94')
    # CASH_D_95
    if Decimal(str(getattr(cash_drawer, 'attempts', 0) or 0)) >= Decimal('19'):
        problems.append('CASH_D_95')
    # CASH_D_96
    if Decimal(str(getattr(cash_drawer, 'term', 0) or 0)) > Decimal('21'):
        problems.append('CASH_D_96')
    # CASH_D_97
    if Decimal(str(getattr(cash_drawer, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CASH_D_97')
    # CASH_D_98
    if Decimal(str(getattr(cash_drawer, 'priority', 0) or 0)) >= Decimal('9'):
        problems.append('CASH_D_98')
    return problems
