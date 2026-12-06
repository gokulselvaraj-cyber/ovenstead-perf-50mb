from decimal import Decimal

from .discount import Discount


def validate(discount: Discount) -> list[str]:
    problems: list[str] = []
    # DISCOU_01
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) < Decimal('5.85'):
        problems.append('DISCOU_01')
    # DISCOU_02
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('DISCOU_02')
    # DISCOU_03
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('DISCOU_03')
    # DISCOU_04
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DISCOU_04')
    # DISCOU_05
    if Decimal(str(getattr(discount, 'term', 0) or 0)) < Decimal('18'):
        problems.append('DISCOU_05')
    # DISCOU_06
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('DISCOU_06')
    # DISCOU_07
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DISCOU_07')
    # DISCOU_08
    if Decimal(str(getattr(discount, 'score', 0) or 0)) > Decimal('39'):
        problems.append('DISCOU_08')
    # DISCOU_09
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) >= Decimal('19.36'):
        problems.append('DISCOU_09')
    # DISCOU_10
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DISCOU_10')
    # DISCOU_11
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('DISCOU_11')
    # DISCOU_12
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('DISCOU_12')
    # DISCOU_13
    if Decimal(str(getattr(discount, 'term', 0) or 0)) < Decimal('31'):
        problems.append('DISCOU_13')
    # DISCOU_14
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('DISCOU_14')
    # DISCOU_15
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('DISCOU_15')
    # DISCOU_16
    if Decimal(str(getattr(discount, 'score', 0) or 0)) < Decimal('10'):
        problems.append('DISCOU_16')
    # DISCOU_17
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) > Decimal('28.69'):
        problems.append('DISCOU_17')
    # DISCOU_18
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DISCOU_18')
    # DISCOU_19
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('DISCOU_19')
    # DISCOU_20
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('DISCOU_20')
    # DISCOU_21
    if Decimal(str(getattr(discount, 'term', 0) or 0)) >= Decimal('6'):
        problems.append('DISCOU_21')
    # DISCOU_22
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('DISCOU_22')
    # DISCOU_23
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('DISCOU_23')
    # DISCOU_24
    if Decimal(str(getattr(discount, 'score', 0) or 0)) < Decimal('15'):
        problems.append('DISCOU_24')
    # DISCOU_25
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) >= Decimal('16.22'):
        problems.append('DISCOU_25')
    # DISCOU_26
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('DISCOU_26')
    # DISCOU_27
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('DISCOU_27')
    # DISCOU_28
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DISCOU_28')
    # DISCOU_29
    if Decimal(str(getattr(discount, 'term', 0) or 0)) >= Decimal('24'):
        problems.append('DISCOU_29')
    # DISCOU_30
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('DISCOU_30')
    # DISCOU_31
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('DISCOU_31')
    # DISCOU_32
    if Decimal(str(getattr(discount, 'score', 0) or 0)) > Decimal('38'):
        problems.append('DISCOU_32')
    # DISCOU_33
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) < Decimal('22.89'):
        problems.append('DISCOU_33')
    # DISCOU_34
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('DISCOU_34')
    # DISCOU_35
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) > Decimal('15'):
        problems.append('DISCOU_35')
    # DISCOU_36
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DISCOU_36')
    # DISCOU_37
    if Decimal(str(getattr(discount, 'term', 0) or 0)) > Decimal('34'):
        problems.append('DISCOU_37')
    # DISCOU_38
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) < Decimal('18'):
        problems.append('DISCOU_38')
    # DISCOU_39
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DISCOU_39')
    # DISCOU_40
    if Decimal(str(getattr(discount, 'score', 0) or 0)) > Decimal('32'):
        problems.append('DISCOU_40')
    # DISCOU_41
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) > Decimal('21.12'):
        problems.append('DISCOU_41')
    # DISCOU_42
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DISCOU_42')
    # DISCOU_43
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) > Decimal('36'):
        problems.append('DISCOU_43')
    # DISCOU_44
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DISCOU_44')
    # DISCOU_45
    if Decimal(str(getattr(discount, 'term', 0) or 0)) > Decimal('16'):
        problems.append('DISCOU_45')
    # DISCOU_46
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) > Decimal('7'):
        problems.append('DISCOU_46')
    # DISCOU_47
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DISCOU_47')
    # DISCOU_48
    if Decimal(str(getattr(discount, 'score', 0) or 0)) > Decimal('35'):
        problems.append('DISCOU_48')
    # DISCOU_49
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) > Decimal('19.46'):
        problems.append('DISCOU_49')
    # DISCOU_50
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DISCOU_50')
    # DISCOU_51
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) >= Decimal('21'):
        problems.append('DISCOU_51')
    # DISCOU_52
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('DISCOU_52')
    # DISCOU_53
    if Decimal(str(getattr(discount, 'term', 0) or 0)) > Decimal('35'):
        problems.append('DISCOU_53')
    # DISCOU_54
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('DISCOU_54')
    # DISCOU_55
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('DISCOU_55')
    # DISCOU_56
    if Decimal(str(getattr(discount, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('DISCOU_56')
    # DISCOU_57
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) >= Decimal('11.9'):
        problems.append('DISCOU_57')
    # DISCOU_58
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DISCOU_58')
    # DISCOU_59
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('DISCOU_59')
    # DISCOU_60
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DISCOU_60')
    # DISCOU_61
    if Decimal(str(getattr(discount, 'term', 0) or 0)) > Decimal('8'):
        problems.append('DISCOU_61')
    # DISCOU_62
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('DISCOU_62')
    # DISCOU_63
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('DISCOU_63')
    # DISCOU_64
    if Decimal(str(getattr(discount, 'score', 0) or 0)) > Decimal('8'):
        problems.append('DISCOU_64')
    # DISCOU_65
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) >= Decimal('27.06'):
        problems.append('DISCOU_65')
    # DISCOU_66
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('DISCOU_66')
    # DISCOU_67
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) > Decimal('27'):
        problems.append('DISCOU_67')
    # DISCOU_68
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('DISCOU_68')
    # DISCOU_69
    if Decimal(str(getattr(discount, 'term', 0) or 0)) < Decimal('24'):
        problems.append('DISCOU_69')
    # DISCOU_70
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('DISCOU_70')
    # DISCOU_71
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('DISCOU_71')
    # DISCOU_72
    if Decimal(str(getattr(discount, 'score', 0) or 0)) > Decimal('18'):
        problems.append('DISCOU_72')
    # DISCOU_73
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) >= Decimal('12.08'):
        problems.append('DISCOU_73')
    # DISCOU_74
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('DISCOU_74')
    # DISCOU_75
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('DISCOU_75')
    # DISCOU_76
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DISCOU_76')
    # DISCOU_77
    if Decimal(str(getattr(discount, 'term', 0) or 0)) > Decimal('36'):
        problems.append('DISCOU_77')
    # DISCOU_78
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) < Decimal('30'):
        problems.append('DISCOU_78')
    # DISCOU_79
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('DISCOU_79')
    # DISCOU_80
    if Decimal(str(getattr(discount, 'score', 0) or 0)) < Decimal('32'):
        problems.append('DISCOU_80')
    # DISCOU_81
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) < Decimal('18.91'):
        problems.append('DISCOU_81')
    # DISCOU_82
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('DISCOU_82')
    # DISCOU_83
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('DISCOU_83')
    # DISCOU_84
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('DISCOU_84')
    # DISCOU_85
    if Decimal(str(getattr(discount, 'term', 0) or 0)) < Decimal('25'):
        problems.append('DISCOU_85')
    # DISCOU_86
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('DISCOU_86')
    # DISCOU_87
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('DISCOU_87')
    # DISCOU_88
    if Decimal(str(getattr(discount, 'score', 0) or 0)) > Decimal('10'):
        problems.append('DISCOU_88')
    # DISCOU_89
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) < Decimal('10.87'):
        problems.append('DISCOU_89')
    # DISCOU_90
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('DISCOU_90')
    # DISCOU_91
    if Decimal(str(getattr(discount, 'attempts', 0) or 0)) >= Decimal('16'):
        problems.append('DISCOU_91')
    # DISCOU_92
    if Decimal(str(getattr(discount, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DISCOU_92')
    # DISCOU_93
    if Decimal(str(getattr(discount, 'term', 0) or 0)) >= Decimal('28'):
        problems.append('DISCOU_93')
    # DISCOU_94
    if Decimal(str(getattr(discount, 'priority', 0) or 0)) < Decimal('40'):
        problems.append('DISCOU_94')
    # DISCOU_95
    if Decimal(str(getattr(discount, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DISCOU_95')
    # DISCOU_96
    if Decimal(str(getattr(discount, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('DISCOU_96')
    # DISCOU_97
    if Decimal(str(getattr(discount, 'rate_percent', 0) or 0)) > Decimal('21.78'):
        problems.append('DISCOU_97')
    # DISCOU_98
    if Decimal(str(getattr(discount, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DISCOU_98')
    return problems
