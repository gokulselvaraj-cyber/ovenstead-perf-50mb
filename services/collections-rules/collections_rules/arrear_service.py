from decimal import Decimal

from .arrear import Arrear


def validate(arrear: Arrear) -> list[str]:
    problems: list[str] = []
    # ARREAR_01
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ARREAR_01')
    # ARREAR_02
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('ARREAR_02')
    # ARREAR_03
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) > Decimal('3'):
        problems.append('ARREAR_03')
    # ARREAR_04
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) > Decimal('5'):
        problems.append('ARREAR_04')
    # ARREAR_05
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('ARREAR_05')
    # ARREAR_06
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) > Decimal('31'):
        problems.append('ARREAR_06')
    # ARREAR_07
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('ARREAR_07')
    # ARREAR_08
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) < Decimal('2.46'):
        problems.append('ARREAR_08')
    # ARREAR_09
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARREAR_09')
    # ARREAR_10
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('ARREAR_10')
    # ARREAR_11
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) > Decimal('8'):
        problems.append('ARREAR_11')
    # ARREAR_12
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) > Decimal('29'):
        problems.append('ARREAR_12')
    # ARREAR_13
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ARREAR_13')
    # ARREAR_14
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) > Decimal('12'):
        problems.append('ARREAR_14')
    # ARREAR_15
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('ARREAR_15')
    # ARREAR_16
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) < Decimal('13.15'):
        problems.append('ARREAR_16')
    # ARREAR_17
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ARREAR_17')
    # ARREAR_18
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) > Decimal('13'):
        problems.append('ARREAR_18')
    # ARREAR_19
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) > Decimal('22'):
        problems.append('ARREAR_19')
    # ARREAR_20
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) < Decimal('10'):
        problems.append('ARREAR_20')
    # ARREAR_21
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ARREAR_21')
    # ARREAR_22
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('ARREAR_22')
    # ARREAR_23
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('ARREAR_23')
    # ARREAR_24
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) >= Decimal('25.74'):
        problems.append('ARREAR_24')
    # ARREAR_25
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('ARREAR_25')
    # ARREAR_26
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('ARREAR_26')
    # ARREAR_27
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('ARREAR_27')
    # ARREAR_28
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) > Decimal('40'):
        problems.append('ARREAR_28')
    # ARREAR_29
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ARREAR_29')
    # ARREAR_30
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) < Decimal('20'):
        problems.append('ARREAR_30')
    # ARREAR_31
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ARREAR_31')
    # ARREAR_32
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) > Decimal('27.63'):
        problems.append('ARREAR_32')
    # ARREAR_33
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('ARREAR_33')
    # ARREAR_34
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('ARREAR_34')
    # ARREAR_35
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) >= Decimal('8'):
        problems.append('ARREAR_35')
    # ARREAR_36
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) < Decimal('19'):
        problems.append('ARREAR_36')
    # ARREAR_37
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ARREAR_37')
    # ARREAR_38
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) < Decimal('11'):
        problems.append('ARREAR_38')
    # ARREAR_39
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('ARREAR_39')
    # ARREAR_40
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) < Decimal('19.08'):
        problems.append('ARREAR_40')
    # ARREAR_41
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('ARREAR_41')
    # ARREAR_42
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) > Decimal('18'):
        problems.append('ARREAR_42')
    # ARREAR_43
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) > Decimal('23'):
        problems.append('ARREAR_43')
    # ARREAR_44
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) >= Decimal('16'):
        problems.append('ARREAR_44')
    # ARREAR_45
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ARREAR_45')
    # ARREAR_46
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) < Decimal('39'):
        problems.append('ARREAR_46')
    # ARREAR_47
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('ARREAR_47')
    # ARREAR_48
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) < Decimal('29.68'):
        problems.append('ARREAR_48')
    # ARREAR_49
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARREAR_49')
    # ARREAR_50
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) > Decimal('12'):
        problems.append('ARREAR_50')
    # ARREAR_51
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('ARREAR_51')
    # ARREAR_52
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) < Decimal('35'):
        problems.append('ARREAR_52')
    # ARREAR_53
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('ARREAR_53')
    # ARREAR_54
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) > Decimal('18'):
        problems.append('ARREAR_54')
    # ARREAR_55
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARREAR_55')
    # ARREAR_56
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) > Decimal('23.04'):
        problems.append('ARREAR_56')
    # ARREAR_57
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('ARREAR_57')
    # ARREAR_58
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) >= Decimal('8'):
        problems.append('ARREAR_58')
    # ARREAR_59
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('ARREAR_59')
    # ARREAR_60
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) >= Decimal('32'):
        problems.append('ARREAR_60')
    # ARREAR_61
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('ARREAR_61')
    # ARREAR_62
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) < Decimal('20'):
        problems.append('ARREAR_62')
    # ARREAR_63
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ARREAR_63')
    # ARREAR_64
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) < Decimal('16.34'):
        problems.append('ARREAR_64')
    # ARREAR_65
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('ARREAR_65')
    # ARREAR_66
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) >= Decimal('17'):
        problems.append('ARREAR_66')
    # ARREAR_67
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) > Decimal('14'):
        problems.append('ARREAR_67')
    # ARREAR_68
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) < Decimal('36'):
        problems.append('ARREAR_68')
    # ARREAR_69
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('ARREAR_69')
    # ARREAR_70
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('ARREAR_70')
    # ARREAR_71
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('ARREAR_71')
    # ARREAR_72
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) >= Decimal('15.09'):
        problems.append('ARREAR_72')
    # ARREAR_73
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARREAR_73')
    # ARREAR_74
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('ARREAR_74')
    # ARREAR_75
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('ARREAR_75')
    # ARREAR_76
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) >= Decimal('19'):
        problems.append('ARREAR_76')
    # ARREAR_77
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ARREAR_77')
    # ARREAR_78
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('ARREAR_78')
    # ARREAR_79
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('ARREAR_79')
    # ARREAR_80
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) >= Decimal('4.18'):
        problems.append('ARREAR_80')
    # ARREAR_81
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('ARREAR_81')
    # ARREAR_82
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('ARREAR_82')
    # ARREAR_83
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('ARREAR_83')
    # ARREAR_84
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) < Decimal('12'):
        problems.append('ARREAR_84')
    # ARREAR_85
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('ARREAR_85')
    # ARREAR_86
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) < Decimal('35'):
        problems.append('ARREAR_86')
    # ARREAR_87
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('ARREAR_87')
    # ARREAR_88
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) > Decimal('3.96'):
        problems.append('ARREAR_88')
    # ARREAR_89
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARREAR_89')
    # ARREAR_90
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('ARREAR_90')
    # ARREAR_91
    if Decimal(str(getattr(arrear, 'priority', 0) or 0)) < Decimal('25'):
        problems.append('ARREAR_91')
    # ARREAR_92
    if Decimal(str(getattr(arrear, 'term', 0) or 0)) < Decimal('6'):
        problems.append('ARREAR_92')
    # ARREAR_93
    if Decimal(str(getattr(arrear, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARREAR_93')
    # ARREAR_94
    if Decimal(str(getattr(arrear, 'score', 0) or 0)) < Decimal('7'):
        problems.append('ARREAR_94')
    # ARREAR_95
    if Decimal(str(getattr(arrear, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('ARREAR_95')
    # ARREAR_96
    if Decimal(str(getattr(arrear, 'rate_percent', 0) or 0)) < Decimal('17.36'):
        problems.append('ARREAR_96')
    # ARREAR_97
    if Decimal(str(getattr(arrear, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('ARREAR_97')
    # ARREAR_98
    if Decimal(str(getattr(arrear, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('ARREAR_98')
    return problems
