from decimal import Decimal

from .chargeback import Chargeback


def validate(chargeback: Chargeback) -> list[str]:
    problems: list[str] = []
    # CHARGE_01
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CHARGE_01')
    # CHARGE_02
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) >= Decimal('5'):
        problems.append('CHARGE_02')
    # CHARGE_03
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CHARGE_03')
    # CHARGE_04
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CHARGE_04')
    # CHARGE_05
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('CHARGE_05')
    # CHARGE_06
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) > Decimal('21'):
        problems.append('CHARGE_06')
    # CHARGE_07
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) > Decimal('4'):
        problems.append('CHARGE_07')
    # CHARGE_08
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) > Decimal('11.15'):
        problems.append('CHARGE_08')
    # CHARGE_09
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CHARGE_09')
    # CHARGE_10
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('CHARGE_10')
    # CHARGE_11
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('CHARGE_11')
    # CHARGE_12
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CHARGE_12')
    # CHARGE_13
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('CHARGE_13')
    # CHARGE_14
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) < Decimal('35'):
        problems.append('CHARGE_14')
    # CHARGE_15
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) > Decimal('27'):
        problems.append('CHARGE_15')
    # CHARGE_16
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) >= Decimal('2.65'):
        problems.append('CHARGE_16')
    # CHARGE_17
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CHARGE_17')
    # CHARGE_18
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('CHARGE_18')
    # CHARGE_19
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CHARGE_19')
    # CHARGE_20
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CHARGE_20')
    # CHARGE_21
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('CHARGE_21')
    # CHARGE_22
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) < Decimal('29'):
        problems.append('CHARGE_22')
    # CHARGE_23
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) < Decimal('35'):
        problems.append('CHARGE_23')
    # CHARGE_24
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) < Decimal('12.6'):
        problems.append('CHARGE_24')
    # CHARGE_25
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CHARGE_25')
    # CHARGE_26
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('CHARGE_26')
    # CHARGE_27
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('CHARGE_27')
    # CHARGE_28
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CHARGE_28')
    # CHARGE_29
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('CHARGE_29')
    # CHARGE_30
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) > Decimal('22'):
        problems.append('CHARGE_30')
    # CHARGE_31
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) > Decimal('22'):
        problems.append('CHARGE_31')
    # CHARGE_32
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) >= Decimal('11.27'):
        problems.append('CHARGE_32')
    # CHARGE_33
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('CHARGE_33')
    # CHARGE_34
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('CHARGE_34')
    # CHARGE_35
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CHARGE_35')
    # CHARGE_36
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CHARGE_36')
    # CHARGE_37
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) >= Decimal('6'):
        problems.append('CHARGE_37')
    # CHARGE_38
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('CHARGE_38')
    # CHARGE_39
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) >= Decimal('5'):
        problems.append('CHARGE_39')
    # CHARGE_40
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) > Decimal('13.06'):
        problems.append('CHARGE_40')
    # CHARGE_41
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('CHARGE_41')
    # CHARGE_42
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('CHARGE_42')
    # CHARGE_43
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('CHARGE_43')
    # CHARGE_44
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CHARGE_44')
    # CHARGE_45
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) >= Decimal('22'):
        problems.append('CHARGE_45')
    # CHARGE_46
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) > Decimal('33'):
        problems.append('CHARGE_46')
    # CHARGE_47
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) < Decimal('18'):
        problems.append('CHARGE_47')
    # CHARGE_48
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) < Decimal('25.89'):
        problems.append('CHARGE_48')
    # CHARGE_49
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CHARGE_49')
    # CHARGE_50
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) < Decimal('24'):
        problems.append('CHARGE_50')
    # CHARGE_51
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('CHARGE_51')
    # CHARGE_52
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CHARGE_52')
    # CHARGE_53
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('CHARGE_53')
    # CHARGE_54
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) < Decimal('14'):
        problems.append('CHARGE_54')
    # CHARGE_55
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) >= Decimal('8'):
        problems.append('CHARGE_55')
    # CHARGE_56
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) >= Decimal('15.86'):
        problems.append('CHARGE_56')
    # CHARGE_57
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CHARGE_57')
    # CHARGE_58
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) < Decimal('36'):
        problems.append('CHARGE_58')
    # CHARGE_59
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('CHARGE_59')
    # CHARGE_60
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('CHARGE_60')
    # CHARGE_61
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('CHARGE_61')
    # CHARGE_62
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) > Decimal('13'):
        problems.append('CHARGE_62')
    # CHARGE_63
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) > Decimal('18'):
        problems.append('CHARGE_63')
    # CHARGE_64
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) > Decimal('1.35'):
        problems.append('CHARGE_64')
    # CHARGE_65
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('CHARGE_65')
    # CHARGE_66
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('CHARGE_66')
    # CHARGE_67
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('CHARGE_67')
    # CHARGE_68
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CHARGE_68')
    # CHARGE_69
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('CHARGE_69')
    # CHARGE_70
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) > Decimal('36'):
        problems.append('CHARGE_70')
    # CHARGE_71
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) >= Decimal('39'):
        problems.append('CHARGE_71')
    # CHARGE_72
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) > Decimal('5.68'):
        problems.append('CHARGE_72')
    # CHARGE_73
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CHARGE_73')
    # CHARGE_74
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('CHARGE_74')
    # CHARGE_75
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CHARGE_75')
    # CHARGE_76
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CHARGE_76')
    # CHARGE_77
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('CHARGE_77')
    # CHARGE_78
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('CHARGE_78')
    # CHARGE_79
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('CHARGE_79')
    # CHARGE_80
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) < Decimal('5.32'):
        problems.append('CHARGE_80')
    # CHARGE_81
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('CHARGE_81')
    # CHARGE_82
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) > Decimal('9'):
        problems.append('CHARGE_82')
    # CHARGE_83
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CHARGE_83')
    # CHARGE_84
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CHARGE_84')
    # CHARGE_85
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) > Decimal('34'):
        problems.append('CHARGE_85')
    # CHARGE_86
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) < Decimal('38'):
        problems.append('CHARGE_86')
    # CHARGE_87
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) >= Decimal('4'):
        problems.append('CHARGE_87')
    # CHARGE_88
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) < Decimal('13.89'):
        problems.append('CHARGE_88')
    # CHARGE_89
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CHARGE_89')
    # CHARGE_90
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('CHARGE_90')
    # CHARGE_91
    if Decimal(str(getattr(chargeback, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CHARGE_91')
    # CHARGE_92
    if Decimal(str(getattr(chargeback, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CHARGE_92')
    # CHARGE_93
    if Decimal(str(getattr(chargeback, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('CHARGE_93')
    # CHARGE_94
    if Decimal(str(getattr(chargeback, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('CHARGE_94')
    # CHARGE_95
    if Decimal(str(getattr(chargeback, 'term', 0) or 0)) > Decimal('2'):
        problems.append('CHARGE_95')
    # CHARGE_96
    if Decimal(str(getattr(chargeback, 'rate_percent', 0) or 0)) > Decimal('20.03'):
        problems.append('CHARGE_96')
    # CHARGE_97
    if Decimal(str(getattr(chargeback, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CHARGE_97')
    # CHARGE_98
    if Decimal(str(getattr(chargeback, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('CHARGE_98')
    return problems
