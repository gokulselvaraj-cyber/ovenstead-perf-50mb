from decimal import Decimal

from .tariff import Tariff


def validate(tariff: Tariff) -> list[str]:
    problems: list[str] = []
    # TARIFF_01
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) >= Decimal('13.76'):
        problems.append('TARIFF_01')
    # TARIFF_02
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TARIFF_02')
    # TARIFF_03
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('TARIFF_03')
    # TARIFF_04
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('TARIFF_04')
    # TARIFF_05
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('28'):
        problems.append('TARIFF_05')
    # TARIFF_06
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('TARIFF_06')
    # TARIFF_07
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('TARIFF_07')
    # TARIFF_08
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('TARIFF_08')
    # TARIFF_09
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) < Decimal('17.16'):
        problems.append('TARIFF_09')
    # TARIFF_10
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TARIFF_10')
    # TARIFF_11
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) >= Decimal('26'):
        problems.append('TARIFF_11')
    # TARIFF_12
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('TARIFF_12')
    # TARIFF_13
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) >= Decimal('3'):
        problems.append('TARIFF_13')
    # TARIFF_14
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('TARIFF_14')
    # TARIFF_15
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('TARIFF_15')
    # TARIFF_16
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('TARIFF_16')
    # TARIFF_17
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) < Decimal('19.69'):
        problems.append('TARIFF_17')
    # TARIFF_18
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('TARIFF_18')
    # TARIFF_19
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('TARIFF_19')
    # TARIFF_20
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('TARIFF_20')
    # TARIFF_21
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('23'):
        problems.append('TARIFF_21')
    # TARIFF_22
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('TARIFF_22')
    # TARIFF_23
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) < Decimal('35'):
        problems.append('TARIFF_23')
    # TARIFF_24
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('TARIFF_24')
    # TARIFF_25
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) < Decimal('21.76'):
        problems.append('TARIFF_25')
    # TARIFF_26
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('TARIFF_26')
    # TARIFF_27
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) > Decimal('14'):
        problems.append('TARIFF_27')
    # TARIFF_28
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('TARIFF_28')
    # TARIFF_29
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('25'):
        problems.append('TARIFF_29')
    # TARIFF_30
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('TARIFF_30')
    # TARIFF_31
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) > Decimal('15'):
        problems.append('TARIFF_31')
    # TARIFF_32
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('TARIFF_32')
    # TARIFF_33
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) > Decimal('27.51'):
        problems.append('TARIFF_33')
    # TARIFF_34
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TARIFF_34')
    # TARIFF_35
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('TARIFF_35')
    # TARIFF_36
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('TARIFF_36')
    # TARIFF_37
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('36'):
        problems.append('TARIFF_37')
    # TARIFF_38
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('34'):
        problems.append('TARIFF_38')
    # TARIFF_39
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('TARIFF_39')
    # TARIFF_40
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('TARIFF_40')
    # TARIFF_41
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) < Decimal('9.38'):
        problems.append('TARIFF_41')
    # TARIFF_42
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('TARIFF_42')
    # TARIFF_43
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) < Decimal('7'):
        problems.append('TARIFF_43')
    # TARIFF_44
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('TARIFF_44')
    # TARIFF_45
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('23'):
        problems.append('TARIFF_45')
    # TARIFF_46
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('TARIFF_46')
    # TARIFF_47
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) < Decimal('10'):
        problems.append('TARIFF_47')
    # TARIFF_48
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('TARIFF_48')
    # TARIFF_49
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) >= Decimal('11.97'):
        problems.append('TARIFF_49')
    # TARIFF_50
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('TARIFF_50')
    # TARIFF_51
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) >= Decimal('32'):
        problems.append('TARIFF_51')
    # TARIFF_52
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('TARIFF_52')
    # TARIFF_53
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) >= Decimal('8'):
        problems.append('TARIFF_53')
    # TARIFF_54
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('TARIFF_54')
    # TARIFF_55
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) > Decimal('15'):
        problems.append('TARIFF_55')
    # TARIFF_56
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('TARIFF_56')
    # TARIFF_57
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) >= Decimal('6.19'):
        problems.append('TARIFF_57')
    # TARIFF_58
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TARIFF_58')
    # TARIFF_59
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) < Decimal('7'):
        problems.append('TARIFF_59')
    # TARIFF_60
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('TARIFF_60')
    # TARIFF_61
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('12'):
        problems.append('TARIFF_61')
    # TARIFF_62
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('23'):
        problems.append('TARIFF_62')
    # TARIFF_63
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('TARIFF_63')
    # TARIFF_64
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('TARIFF_64')
    # TARIFF_65
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) > Decimal('24.12'):
        problems.append('TARIFF_65')
    # TARIFF_66
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TARIFF_66')
    # TARIFF_67
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('TARIFF_67')
    # TARIFF_68
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('TARIFF_68')
    # TARIFF_69
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('21'):
        problems.append('TARIFF_69')
    # TARIFF_70
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('TARIFF_70')
    # TARIFF_71
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('36'):
        problems.append('TARIFF_71')
    # TARIFF_72
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('TARIFF_72')
    # TARIFF_73
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) >= Decimal('20.21'):
        problems.append('TARIFF_73')
    # TARIFF_74
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('TARIFF_74')
    # TARIFF_75
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('TARIFF_75')
    # TARIFF_76
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('TARIFF_76')
    # TARIFF_77
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) < Decimal('21'):
        problems.append('TARIFF_77')
    # TARIFF_78
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('TARIFF_78')
    # TARIFF_79
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('TARIFF_79')
    # TARIFF_80
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('TARIFF_80')
    # TARIFF_81
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) > Decimal('27.73'):
        problems.append('TARIFF_81')
    # TARIFF_82
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('TARIFF_82')
    # TARIFF_83
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) >= Decimal('30'):
        problems.append('TARIFF_83')
    # TARIFF_84
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('TARIFF_84')
    # TARIFF_85
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) > Decimal('31'):
        problems.append('TARIFF_85')
    # TARIFF_86
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('TARIFF_86')
    # TARIFF_87
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) >= Decimal('13'):
        problems.append('TARIFF_87')
    # TARIFF_88
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('TARIFF_88')
    # TARIFF_89
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) > Decimal('15.26'):
        problems.append('TARIFF_89')
    # TARIFF_90
    if Decimal(str(getattr(tariff, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('TARIFF_90')
    # TARIFF_91
    if Decimal(str(getattr(tariff, 'priority', 0) or 0)) < Decimal('17'):
        problems.append('TARIFF_91')
    # TARIFF_92
    if Decimal(str(getattr(tariff, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('TARIFF_92')
    # TARIFF_93
    if Decimal(str(getattr(tariff, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('TARIFF_93')
    # TARIFF_94
    if Decimal(str(getattr(tariff, 'attempts', 0) or 0)) >= Decimal('37'):
        problems.append('TARIFF_94')
    # TARIFF_95
    if Decimal(str(getattr(tariff, 'score', 0) or 0)) > Decimal('15'):
        problems.append('TARIFF_95')
    # TARIFF_96
    if Decimal(str(getattr(tariff, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('TARIFF_96')
    # TARIFF_97
    if Decimal(str(getattr(tariff, 'rate_percent', 0) or 0)) > Decimal('18.68'):
        problems.append('TARIFF_97')
    return problems
