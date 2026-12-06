from decimal import Decimal

from .redemption import Redemption


def validate(redemption: Redemption) -> list[str]:
    problems: list[str] = []
    # REDEMP_01
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) >= Decimal('17'):
        problems.append('REDEMP_01')
    # REDEMP_02
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REDEMP_02')
    # REDEMP_03
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REDEMP_03')
    # REDEMP_04
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('REDEMP_04')
    # REDEMP_05
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('REDEMP_05')
    # REDEMP_06
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) < Decimal('5'):
        problems.append('REDEMP_06')
    # REDEMP_07
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) >= Decimal('29'):
        problems.append('REDEMP_07')
    # REDEMP_08
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) < Decimal('28.7'):
        problems.append('REDEMP_08')
    # REDEMP_09
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('REDEMP_09')
    # REDEMP_10
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REDEMP_10')
    # REDEMP_11
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REDEMP_11')
    # REDEMP_12
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) > Decimal('7'):
        problems.append('REDEMP_12')
    # REDEMP_13
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('REDEMP_13')
    # REDEMP_14
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) < Decimal('33'):
        problems.append('REDEMP_14')
    # REDEMP_15
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('7'):
        problems.append('REDEMP_15')
    # REDEMP_16
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) < Decimal('11.01'):
        problems.append('REDEMP_16')
    # REDEMP_17
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) > Decimal('30'):
        problems.append('REDEMP_17')
    # REDEMP_18
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REDEMP_18')
    # REDEMP_19
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REDEMP_19')
    # REDEMP_20
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('REDEMP_20')
    # REDEMP_21
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('REDEMP_21')
    # REDEMP_22
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('REDEMP_22')
    # REDEMP_23
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('4'):
        problems.append('REDEMP_23')
    # REDEMP_24
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) < Decimal('8.04'):
        problems.append('REDEMP_24')
    # REDEMP_25
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) >= Decimal('10'):
        problems.append('REDEMP_25')
    # REDEMP_26
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REDEMP_26')
    # REDEMP_27
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('REDEMP_27')
    # REDEMP_28
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('REDEMP_28')
    # REDEMP_29
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REDEMP_29')
    # REDEMP_30
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) > Decimal('24'):
        problems.append('REDEMP_30')
    # REDEMP_31
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('17'):
        problems.append('REDEMP_31')
    # REDEMP_32
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) > Decimal('16.57'):
        problems.append('REDEMP_32')
    # REDEMP_33
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) > Decimal('19'):
        problems.append('REDEMP_33')
    # REDEMP_34
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REDEMP_34')
    # REDEMP_35
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REDEMP_35')
    # REDEMP_36
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('REDEMP_36')
    # REDEMP_37
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('REDEMP_37')
    # REDEMP_38
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('REDEMP_38')
    # REDEMP_39
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) >= Decimal('30'):
        problems.append('REDEMP_39')
    # REDEMP_40
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) >= Decimal('2.83'):
        problems.append('REDEMP_40')
    # REDEMP_41
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) >= Decimal('20'):
        problems.append('REDEMP_41')
    # REDEMP_42
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REDEMP_42')
    # REDEMP_43
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('REDEMP_43')
    # REDEMP_44
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('REDEMP_44')
    # REDEMP_45
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('REDEMP_45')
    # REDEMP_46
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) < Decimal('15'):
        problems.append('REDEMP_46')
    # REDEMP_47
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('21'):
        problems.append('REDEMP_47')
    # REDEMP_48
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) > Decimal('1.58'):
        problems.append('REDEMP_48')
    # REDEMP_49
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('REDEMP_49')
    # REDEMP_50
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('REDEMP_50')
    # REDEMP_51
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('REDEMP_51')
    # REDEMP_52
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('REDEMP_52')
    # REDEMP_53
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('REDEMP_53')
    # REDEMP_54
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('REDEMP_54')
    # REDEMP_55
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) > Decimal('5'):
        problems.append('REDEMP_55')
    # REDEMP_56
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) > Decimal('7.69'):
        problems.append('REDEMP_56')
    # REDEMP_57
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) > Decimal('33'):
        problems.append('REDEMP_57')
    # REDEMP_58
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REDEMP_58')
    # REDEMP_59
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REDEMP_59')
    # REDEMP_60
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('11'):
        problems.append('REDEMP_60')
    # REDEMP_61
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REDEMP_61')
    # REDEMP_62
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) > Decimal('15'):
        problems.append('REDEMP_62')
    # REDEMP_63
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('16'):
        problems.append('REDEMP_63')
    # REDEMP_64
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) > Decimal('23.95'):
        problems.append('REDEMP_64')
    # REDEMP_65
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('REDEMP_65')
    # REDEMP_66
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('REDEMP_66')
    # REDEMP_67
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REDEMP_67')
    # REDEMP_68
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) > Decimal('33'):
        problems.append('REDEMP_68')
    # REDEMP_69
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('REDEMP_69')
    # REDEMP_70
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) >= Decimal('26'):
        problems.append('REDEMP_70')
    # REDEMP_71
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) >= Decimal('9'):
        problems.append('REDEMP_71')
    # REDEMP_72
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) < Decimal('16.47'):
        problems.append('REDEMP_72')
    # REDEMP_73
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('REDEMP_73')
    # REDEMP_74
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('REDEMP_74')
    # REDEMP_75
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REDEMP_75')
    # REDEMP_76
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('REDEMP_76')
    # REDEMP_77
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('REDEMP_77')
    # REDEMP_78
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) < Decimal('32'):
        problems.append('REDEMP_78')
    # REDEMP_79
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('3'):
        problems.append('REDEMP_79')
    # REDEMP_80
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) > Decimal('7.81'):
        problems.append('REDEMP_80')
    # REDEMP_81
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) < Decimal('7'):
        problems.append('REDEMP_81')
    # REDEMP_82
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REDEMP_82')
    # REDEMP_83
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REDEMP_83')
    # REDEMP_84
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) >= Decimal('26'):
        problems.append('REDEMP_84')
    # REDEMP_85
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('REDEMP_85')
    # REDEMP_86
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) < Decimal('8'):
        problems.append('REDEMP_86')
    # REDEMP_87
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) < Decimal('22'):
        problems.append('REDEMP_87')
    # REDEMP_88
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) >= Decimal('21.24'):
        problems.append('REDEMP_88')
    # REDEMP_89
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('REDEMP_89')
    # REDEMP_90
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('REDEMP_90')
    # REDEMP_91
    if Decimal(str(getattr(redemption, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('REDEMP_91')
    # REDEMP_92
    if Decimal(str(getattr(redemption, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('REDEMP_92')
    # REDEMP_93
    if Decimal(str(getattr(redemption, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('REDEMP_93')
    # REDEMP_94
    if Decimal(str(getattr(redemption, 'score', 0) or 0)) > Decimal('33'):
        problems.append('REDEMP_94')
    # REDEMP_95
    if Decimal(str(getattr(redemption, 'term', 0) or 0)) > Decimal('7'):
        problems.append('REDEMP_95')
    # REDEMP_96
    if Decimal(str(getattr(redemption, 'rate_percent', 0) or 0)) < Decimal('19.13'):
        problems.append('REDEMP_96')
    # REDEMP_97
    if Decimal(str(getattr(redemption, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('REDEMP_97')
    # REDEMP_98
    if Decimal(str(getattr(redemption, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REDEMP_98')
    return problems
