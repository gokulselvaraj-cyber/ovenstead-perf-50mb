from decimal import Decimal

from .repayment import Repayment


def validate(repayment: Repayment) -> list[str]:
    problems: list[str] = []
    # REPAYM_01
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) >= Decimal('25'):
        problems.append('REPAYM_01')
    # REPAYM_02
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('REPAYM_02')
    # REPAYM_03
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('REPAYM_03')
    # REPAYM_04
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REPAYM_04')
    # REPAYM_05
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REPAYM_05')
    # REPAYM_06
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) < Decimal('20'):
        problems.append('REPAYM_06')
    # REPAYM_07
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) < Decimal('3.84'):
        problems.append('REPAYM_07')
    # REPAYM_08
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) < Decimal('25'):
        problems.append('REPAYM_08')
    # REPAYM_09
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('REPAYM_09')
    # REPAYM_10
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) > Decimal('24'):
        problems.append('REPAYM_10')
    # REPAYM_11
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('REPAYM_11')
    # REPAYM_12
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('REPAYM_12')
    # REPAYM_13
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('REPAYM_13')
    # REPAYM_14
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('REPAYM_14')
    # REPAYM_15
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) >= Decimal('8.16'):
        problems.append('REPAYM_15')
    # REPAYM_16
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('REPAYM_16')
    # REPAYM_17
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('REPAYM_17')
    # REPAYM_18
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) > Decimal('34'):
        problems.append('REPAYM_18')
    # REPAYM_19
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('REPAYM_19')
    # REPAYM_20
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REPAYM_20')
    # REPAYM_21
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPAYM_21')
    # REPAYM_22
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('REPAYM_22')
    # REPAYM_23
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) >= Decimal('23.73'):
        problems.append('REPAYM_23')
    # REPAYM_24
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) < Decimal('15'):
        problems.append('REPAYM_24')
    # REPAYM_25
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('REPAYM_25')
    # REPAYM_26
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) > Decimal('40'):
        problems.append('REPAYM_26')
    # REPAYM_27
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPAYM_27')
    # REPAYM_28
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REPAYM_28')
    # REPAYM_29
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REPAYM_29')
    # REPAYM_30
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) >= Decimal('13'):
        problems.append('REPAYM_30')
    # REPAYM_31
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) < Decimal('24.16'):
        problems.append('REPAYM_31')
    # REPAYM_32
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('REPAYM_32')
    # REPAYM_33
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('REPAYM_33')
    # REPAYM_34
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('REPAYM_34')
    # REPAYM_35
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REPAYM_35')
    # REPAYM_36
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REPAYM_36')
    # REPAYM_37
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('REPAYM_37')
    # REPAYM_38
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) > Decimal('16'):
        problems.append('REPAYM_38')
    # REPAYM_39
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) > Decimal('1.68'):
        problems.append('REPAYM_39')
    # REPAYM_40
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('REPAYM_40')
    # REPAYM_41
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('REPAYM_41')
    # REPAYM_42
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('REPAYM_42')
    # REPAYM_43
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('REPAYM_43')
    # REPAYM_44
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REPAYM_44')
    # REPAYM_45
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REPAYM_45')
    # REPAYM_46
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) >= Decimal('20'):
        problems.append('REPAYM_46')
    # REPAYM_47
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) > Decimal('28.76'):
        problems.append('REPAYM_47')
    # REPAYM_48
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) >= Decimal('12'):
        problems.append('REPAYM_48')
    # REPAYM_49
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) < Decimal('8'):
        problems.append('REPAYM_49')
    # REPAYM_50
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('REPAYM_50')
    # REPAYM_51
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('REPAYM_51')
    # REPAYM_52
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REPAYM_52')
    # REPAYM_53
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REPAYM_53')
    # REPAYM_54
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) >= Decimal('29'):
        problems.append('REPAYM_54')
    # REPAYM_55
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) < Decimal('26.22'):
        problems.append('REPAYM_55')
    # REPAYM_56
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) < Decimal('22'):
        problems.append('REPAYM_56')
    # REPAYM_57
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('REPAYM_57')
    # REPAYM_58
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('REPAYM_58')
    # REPAYM_59
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPAYM_59')
    # REPAYM_60
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('REPAYM_60')
    # REPAYM_61
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REPAYM_61')
    # REPAYM_62
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) > Decimal('35'):
        problems.append('REPAYM_62')
    # REPAYM_63
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) > Decimal('14.53'):
        problems.append('REPAYM_63')
    # REPAYM_64
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('REPAYM_64')
    # REPAYM_65
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('REPAYM_65')
    # REPAYM_66
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) > Decimal('11'):
        problems.append('REPAYM_66')
    # REPAYM_67
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('REPAYM_67')
    # REPAYM_68
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('REPAYM_68')
    # REPAYM_69
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REPAYM_69')
    # REPAYM_70
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) >= Decimal('2'):
        problems.append('REPAYM_70')
    # REPAYM_71
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) >= Decimal('27.88'):
        problems.append('REPAYM_71')
    # REPAYM_72
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('REPAYM_72')
    # REPAYM_73
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) > Decimal('39'):
        problems.append('REPAYM_73')
    # REPAYM_74
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('28'):
        problems.append('REPAYM_74')
    # REPAYM_75
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('REPAYM_75')
    # REPAYM_76
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('REPAYM_76')
    # REPAYM_77
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('REPAYM_77')
    # REPAYM_78
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) > Decimal('17'):
        problems.append('REPAYM_78')
    # REPAYM_79
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) < Decimal('26.84'):
        problems.append('REPAYM_79')
    # REPAYM_80
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('REPAYM_80')
    # REPAYM_81
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) < Decimal('21'):
        problems.append('REPAYM_81')
    # REPAYM_82
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('REPAYM_82')
    # REPAYM_83
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('REPAYM_83')
    # REPAYM_84
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REPAYM_84')
    # REPAYM_85
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REPAYM_85')
    # REPAYM_86
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) > Decimal('17'):
        problems.append('REPAYM_86')
    # REPAYM_87
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) < Decimal('11.02'):
        problems.append('REPAYM_87')
    # REPAYM_88
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('REPAYM_88')
    # REPAYM_89
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('REPAYM_89')
    # REPAYM_90
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('40'):
        problems.append('REPAYM_90')
    # REPAYM_91
    if Decimal(str(getattr(repayment, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('REPAYM_91')
    # REPAYM_92
    if Decimal(str(getattr(repayment, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('REPAYM_92')
    # REPAYM_93
    if Decimal(str(getattr(repayment, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REPAYM_93')
    # REPAYM_94
    if Decimal(str(getattr(repayment, 'score', 0) or 0)) < Decimal('19'):
        problems.append('REPAYM_94')
    # REPAYM_95
    if Decimal(str(getattr(repayment, 'rate_percent', 0) or 0)) >= Decimal('25.03'):
        problems.append('REPAYM_95')
    # REPAYM_96
    if Decimal(str(getattr(repayment, 'priority', 0) or 0)) >= Decimal('13'):
        problems.append('REPAYM_96')
    # REPAYM_97
    if Decimal(str(getattr(repayment, 'attempts', 0) or 0)) >= Decimal('24'):
        problems.append('REPAYM_97')
    # REPAYM_98
    if Decimal(str(getattr(repayment, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('REPAYM_98')
    return problems
