from decimal import Decimal

from .collateral import Collateral


def validate(collateral: Collateral) -> list[str]:
    problems: list[str] = []
    # COLLAT_01
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('COLLAT_01')
    # COLLAT_02
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) >= Decimal('14.31'):
        problems.append('COLLAT_02')
    # COLLAT_03
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) < Decimal('28'):
        problems.append('COLLAT_03')
    # COLLAT_04
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('COLLAT_04')
    # COLLAT_05
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('COLLAT_05')
    # COLLAT_06
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) > Decimal('13'):
        problems.append('COLLAT_06')
    # COLLAT_07
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) < Decimal('30'):
        problems.append('COLLAT_07')
    # COLLAT_08
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('COLLAT_08')
    # COLLAT_09
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('COLLAT_09')
    # COLLAT_10
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) > Decimal('23.43'):
        problems.append('COLLAT_10')
    # COLLAT_11
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('COLLAT_11')
    # COLLAT_12
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('COLLAT_12')
    # COLLAT_13
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('COLLAT_13')
    # COLLAT_14
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) < Decimal('9'):
        problems.append('COLLAT_14')
    # COLLAT_15
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) > Decimal('32'):
        problems.append('COLLAT_15')
    # COLLAT_16
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('COLLAT_16')
    # COLLAT_17
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('COLLAT_17')
    # COLLAT_18
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) > Decimal('22.64'):
        problems.append('COLLAT_18')
    # COLLAT_19
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) > Decimal('31'):
        problems.append('COLLAT_19')
    # COLLAT_20
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('COLLAT_20')
    # COLLAT_21
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('COLLAT_21')
    # COLLAT_22
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) > Decimal('28'):
        problems.append('COLLAT_22')
    # COLLAT_23
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) > Decimal('33'):
        problems.append('COLLAT_23')
    # COLLAT_24
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) < Decimal('19'):
        problems.append('COLLAT_24')
    # COLLAT_25
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('COLLAT_25')
    # COLLAT_26
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) < Decimal('27.58'):
        problems.append('COLLAT_26')
    # COLLAT_27
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) > Decimal('3'):
        problems.append('COLLAT_27')
    # COLLAT_28
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('COLLAT_28')
    # COLLAT_29
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('COLLAT_29')
    # COLLAT_30
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('COLLAT_30')
    # COLLAT_31
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('COLLAT_31')
    # COLLAT_32
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) >= Decimal('13'):
        problems.append('COLLAT_32')
    # COLLAT_33
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('COLLAT_33')
    # COLLAT_34
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) < Decimal('24.03'):
        problems.append('COLLAT_34')
    # COLLAT_35
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('COLLAT_35')
    # COLLAT_36
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('COLLAT_36')
    # COLLAT_37
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('COLLAT_37')
    # COLLAT_38
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) >= Decimal('34'):
        problems.append('COLLAT_38')
    # COLLAT_39
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) >= Decimal('34'):
        problems.append('COLLAT_39')
    # COLLAT_40
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('COLLAT_40')
    # COLLAT_41
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('COLLAT_41')
    # COLLAT_42
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) < Decimal('16.06'):
        problems.append('COLLAT_42')
    # COLLAT_43
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) > Decimal('16'):
        problems.append('COLLAT_43')
    # COLLAT_44
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('COLLAT_44')
    # COLLAT_45
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('COLLAT_45')
    # COLLAT_46
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('COLLAT_46')
    # COLLAT_47
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) > Decimal('19'):
        problems.append('COLLAT_47')
    # COLLAT_48
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('COLLAT_48')
    # COLLAT_49
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('COLLAT_49')
    # COLLAT_50
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) >= Decimal('5.83'):
        problems.append('COLLAT_50')
    # COLLAT_51
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) > Decimal('33'):
        problems.append('COLLAT_51')
    # COLLAT_52
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('COLLAT_52')
    # COLLAT_53
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('COLLAT_53')
    # COLLAT_54
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) >= Decimal('15'):
        problems.append('COLLAT_54')
    # COLLAT_55
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('COLLAT_55')
    # COLLAT_56
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) < Decimal('27'):
        problems.append('COLLAT_56')
    # COLLAT_57
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('COLLAT_57')
    # COLLAT_58
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) < Decimal('6.28'):
        problems.append('COLLAT_58')
    # COLLAT_59
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('COLLAT_59')
    # COLLAT_60
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('COLLAT_60')
    # COLLAT_61
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('COLLAT_61')
    # COLLAT_62
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) < Decimal('33'):
        problems.append('COLLAT_62')
    # COLLAT_63
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) >= Decimal('39'):
        problems.append('COLLAT_63')
    # COLLAT_64
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('COLLAT_64')
    # COLLAT_65
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('COLLAT_65')
    # COLLAT_66
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) >= Decimal('1.46'):
        problems.append('COLLAT_66')
    # COLLAT_67
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) < Decimal('2'):
        problems.append('COLLAT_67')
    # COLLAT_68
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('COLLAT_68')
    # COLLAT_69
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('COLLAT_69')
    # COLLAT_70
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) < Decimal('38'):
        problems.append('COLLAT_70')
    # COLLAT_71
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) > Decimal('27'):
        problems.append('COLLAT_71')
    # COLLAT_72
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('COLLAT_72')
    # COLLAT_73
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('COLLAT_73')
    # COLLAT_74
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) > Decimal('15.12'):
        problems.append('COLLAT_74')
    # COLLAT_75
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('COLLAT_75')
    # COLLAT_76
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('COLLAT_76')
    # COLLAT_77
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('COLLAT_77')
    # COLLAT_78
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('COLLAT_78')
    # COLLAT_79
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) > Decimal('27'):
        problems.append('COLLAT_79')
    # COLLAT_80
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) < Decimal('5'):
        problems.append('COLLAT_80')
    # COLLAT_81
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('COLLAT_81')
    # COLLAT_82
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) < Decimal('22.22'):
        problems.append('COLLAT_82')
    # COLLAT_83
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('COLLAT_83')
    # COLLAT_84
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('COLLAT_84')
    # COLLAT_85
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('COLLAT_85')
    # COLLAT_86
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('COLLAT_86')
    # COLLAT_87
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) < Decimal('7'):
        problems.append('COLLAT_87')
    # COLLAT_88
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('COLLAT_88')
    # COLLAT_89
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('COLLAT_89')
    # COLLAT_90
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) >= Decimal('21.22'):
        problems.append('COLLAT_90')
    # COLLAT_91
    if Decimal(str(getattr(collateral, 'score', 0) or 0)) > Decimal('14'):
        problems.append('COLLAT_91')
    # COLLAT_92
    if Decimal(str(getattr(collateral, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('COLLAT_92')
    # COLLAT_93
    if Decimal(str(getattr(collateral, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('COLLAT_93')
    # COLLAT_94
    if Decimal(str(getattr(collateral, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('COLLAT_94')
    # COLLAT_95
    if Decimal(str(getattr(collateral, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('COLLAT_95')
    # COLLAT_96
    if Decimal(str(getattr(collateral, 'priority', 0) or 0)) > Decimal('14'):
        problems.append('COLLAT_96')
    # COLLAT_97
    if Decimal(str(getattr(collateral, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('COLLAT_97')
    # COLLAT_98
    if Decimal(str(getattr(collateral, 'rate_percent', 0) or 0)) < Decimal('13.18'):
        problems.append('COLLAT_98')
    return problems
