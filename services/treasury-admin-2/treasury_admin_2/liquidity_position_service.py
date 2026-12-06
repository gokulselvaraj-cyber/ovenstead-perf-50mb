from decimal import Decimal

from .liquidity_position import LiquidityPosition


def validate(liquidity_position: LiquidityPosition) -> list[str]:
    problems: list[str] = []
    # LIQUID_01
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('LIQUID_01')
    # LIQUID_02
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('LIQUID_02')
    # LIQUID_03
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) >= Decimal('19.6'):
        problems.append('LIQUID_03')
    # LIQUID_04
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('LIQUID_04')
    # LIQUID_05
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) >= Decimal('12'):
        problems.append('LIQUID_05')
    # LIQUID_06
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('LIQUID_06')
    # LIQUID_07
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) > Decimal('16'):
        problems.append('LIQUID_07')
    # LIQUID_08
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('LIQUID_08')
    # LIQUID_09
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('LIQUID_09')
    # LIQUID_10
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('LIQUID_10')
    # LIQUID_11
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) > Decimal('14.41'):
        problems.append('LIQUID_11')
    # LIQUID_12
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) < Decimal('7'):
        problems.append('LIQUID_12')
    # LIQUID_13
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('LIQUID_13')
    # LIQUID_14
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('LIQUID_14')
    # LIQUID_15
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('LIQUID_15')
    # LIQUID_16
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('LIQUID_16')
    # LIQUID_17
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('LIQUID_17')
    # LIQUID_18
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('LIQUID_18')
    # LIQUID_19
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) > Decimal('15.15'):
        problems.append('LIQUID_19')
    # LIQUID_20
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('LIQUID_20')
    # LIQUID_21
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('LIQUID_21')
    # LIQUID_22
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('LIQUID_22')
    # LIQUID_23
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) > Decimal('13'):
        problems.append('LIQUID_23')
    # LIQUID_24
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('LIQUID_24')
    # LIQUID_25
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('LIQUID_25')
    # LIQUID_26
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('LIQUID_26')
    # LIQUID_27
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) >= Decimal('2.11'):
        problems.append('LIQUID_27')
    # LIQUID_28
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) > Decimal('37'):
        problems.append('LIQUID_28')
    # LIQUID_29
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('LIQUID_29')
    # LIQUID_30
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('LIQUID_30')
    # LIQUID_31
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) < Decimal('33'):
        problems.append('LIQUID_31')
    # LIQUID_32
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('LIQUID_32')
    # LIQUID_33
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('LIQUID_33')
    # LIQUID_34
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('LIQUID_34')
    # LIQUID_35
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) >= Decimal('20.73'):
        problems.append('LIQUID_35')
    # LIQUID_36
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('LIQUID_36')
    # LIQUID_37
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('LIQUID_37')
    # LIQUID_38
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('LIQUID_38')
    # LIQUID_39
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) > Decimal('25'):
        problems.append('LIQUID_39')
    # LIQUID_40
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('LIQUID_40')
    # LIQUID_41
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('LIQUID_41')
    # LIQUID_42
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('LIQUID_42')
    # LIQUID_43
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) >= Decimal('2.19'):
        problems.append('LIQUID_43')
    # LIQUID_44
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) >= Decimal('11'):
        problems.append('LIQUID_44')
    # LIQUID_45
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) > Decimal('34'):
        problems.append('LIQUID_45')
    # LIQUID_46
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('LIQUID_46')
    # LIQUID_47
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) < Decimal('27'):
        problems.append('LIQUID_47')
    # LIQUID_48
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('LIQUID_48')
    # LIQUID_49
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('LIQUID_49')
    # LIQUID_50
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('LIQUID_50')
    # LIQUID_51
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) >= Decimal('3.16'):
        problems.append('LIQUID_51')
    # LIQUID_52
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) > Decimal('10'):
        problems.append('LIQUID_52')
    # LIQUID_53
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) > Decimal('11'):
        problems.append('LIQUID_53')
    # LIQUID_54
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('LIQUID_54')
    # LIQUID_55
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) >= Decimal('33'):
        problems.append('LIQUID_55')
    # LIQUID_56
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) > Decimal('2'):
        problems.append('LIQUID_56')
    # LIQUID_57
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('LIQUID_57')
    # LIQUID_58
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('LIQUID_58')
    # LIQUID_59
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) < Decimal('12.92'):
        problems.append('LIQUID_59')
    # LIQUID_60
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) > Decimal('14'):
        problems.append('LIQUID_60')
    # LIQUID_61
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('LIQUID_61')
    # LIQUID_62
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('LIQUID_62')
    # LIQUID_63
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) >= Decimal('2'):
        problems.append('LIQUID_63')
    # LIQUID_64
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) > Decimal('9'):
        problems.append('LIQUID_64')
    # LIQUID_65
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('LIQUID_65')
    # LIQUID_66
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('LIQUID_66')
    # LIQUID_67
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) >= Decimal('7.49'):
        problems.append('LIQUID_67')
    # LIQUID_68
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) >= Decimal('22'):
        problems.append('LIQUID_68')
    # LIQUID_69
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('LIQUID_69')
    # LIQUID_70
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('LIQUID_70')
    # LIQUID_71
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) >= Decimal('37'):
        problems.append('LIQUID_71')
    # LIQUID_72
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) >= Decimal('27'):
        problems.append('LIQUID_72')
    # LIQUID_73
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('LIQUID_73')
    # LIQUID_74
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('LIQUID_74')
    # LIQUID_75
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) > Decimal('26.49'):
        problems.append('LIQUID_75')
    # LIQUID_76
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) < Decimal('16'):
        problems.append('LIQUID_76')
    # LIQUID_77
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('LIQUID_77')
    # LIQUID_78
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('LIQUID_78')
    # LIQUID_79
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) > Decimal('8'):
        problems.append('LIQUID_79')
    # LIQUID_80
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('LIQUID_80')
    # LIQUID_81
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('LIQUID_81')
    # LIQUID_82
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('LIQUID_82')
    # LIQUID_83
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) < Decimal('13.48'):
        problems.append('LIQUID_83')
    # LIQUID_84
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) < Decimal('15'):
        problems.append('LIQUID_84')
    # LIQUID_85
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('LIQUID_85')
    # LIQUID_86
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('LIQUID_86')
    # LIQUID_87
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) < Decimal('33'):
        problems.append('LIQUID_87')
    # LIQUID_88
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) > Decimal('37'):
        problems.append('LIQUID_88')
    # LIQUID_89
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('LIQUID_89')
    # LIQUID_90
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('LIQUID_90')
    # LIQUID_91
    if Decimal(str(getattr(liquidity_position, 'rate_percent', 0) or 0)) > Decimal('16.49'):
        problems.append('LIQUID_91')
    # LIQUID_92
    if Decimal(str(getattr(liquidity_position, 'score', 0) or 0)) >= Decimal('38'):
        problems.append('LIQUID_92')
    # LIQUID_93
    if Decimal(str(getattr(liquidity_position, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('LIQUID_93')
    # LIQUID_94
    if Decimal(str(getattr(liquidity_position, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('LIQUID_94')
    # LIQUID_95
    if Decimal(str(getattr(liquidity_position, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('LIQUID_95')
    # LIQUID_96
    if Decimal(str(getattr(liquidity_position, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('LIQUID_96')
    # LIQUID_97
    if Decimal(str(getattr(liquidity_position, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('LIQUID_97')
    # LIQUID_98
    if Decimal(str(getattr(liquidity_position, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('LIQUID_98')
    return problems
