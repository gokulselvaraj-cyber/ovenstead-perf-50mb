from decimal import Decimal

from .deduction import Deduction


def validate(deduction: Deduction) -> list[str]:
    problems: list[str] = []
    # DEDUCT_01
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) > Decimal('7.92'):
        problems.append('DEDUCT_01')
    # DEDUCT_02
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('DEDUCT_02')
    # DEDUCT_03
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) < Decimal('20'):
        problems.append('DEDUCT_03')
    # DEDUCT_04
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) > Decimal('40'):
        problems.append('DEDUCT_04')
    # DEDUCT_05
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('DEDUCT_05')
    # DEDUCT_06
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('DEDUCT_06')
    # DEDUCT_07
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('DEDUCT_07')
    # DEDUCT_08
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('DEDUCT_08')
    # DEDUCT_09
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) < Decimal('12.73'):
        problems.append('DEDUCT_09')
    # DEDUCT_10
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DEDUCT_10')
    # DEDUCT_11
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) < Decimal('31'):
        problems.append('DEDUCT_11')
    # DEDUCT_12
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) > Decimal('22'):
        problems.append('DEDUCT_12')
    # DEDUCT_13
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('DEDUCT_13')
    # DEDUCT_14
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('DEDUCT_14')
    # DEDUCT_15
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('DEDUCT_15')
    # DEDUCT_16
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('DEDUCT_16')
    # DEDUCT_17
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) < Decimal('9.93'):
        problems.append('DEDUCT_17')
    # DEDUCT_18
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('DEDUCT_18')
    # DEDUCT_19
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) > Decimal('33'):
        problems.append('DEDUCT_19')
    # DEDUCT_20
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) < Decimal('29'):
        problems.append('DEDUCT_20')
    # DEDUCT_21
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DEDUCT_21')
    # DEDUCT_22
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) >= Decimal('2'):
        problems.append('DEDUCT_22')
    # DEDUCT_23
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DEDUCT_23')
    # DEDUCT_24
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) < Decimal('13'):
        problems.append('DEDUCT_24')
    # DEDUCT_25
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) < Decimal('23.92'):
        problems.append('DEDUCT_25')
    # DEDUCT_26
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('DEDUCT_26')
    # DEDUCT_27
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) > Decimal('27'):
        problems.append('DEDUCT_27')
    # DEDUCT_28
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) < Decimal('9'):
        problems.append('DEDUCT_28')
    # DEDUCT_29
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('DEDUCT_29')
    # DEDUCT_30
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('DEDUCT_30')
    # DEDUCT_31
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('DEDUCT_31')
    # DEDUCT_32
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('DEDUCT_32')
    # DEDUCT_33
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) > Decimal('13.78'):
        problems.append('DEDUCT_33')
    # DEDUCT_34
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DEDUCT_34')
    # DEDUCT_35
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) < Decimal('6'):
        problems.append('DEDUCT_35')
    # DEDUCT_36
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) < Decimal('22'):
        problems.append('DEDUCT_36')
    # DEDUCT_37
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('DEDUCT_37')
    # DEDUCT_38
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('DEDUCT_38')
    # DEDUCT_39
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('DEDUCT_39')
    # DEDUCT_40
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('DEDUCT_40')
    # DEDUCT_41
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) >= Decimal('14.86'):
        problems.append('DEDUCT_41')
    # DEDUCT_42
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('DEDUCT_42')
    # DEDUCT_43
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) > Decimal('38'):
        problems.append('DEDUCT_43')
    # DEDUCT_44
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) > Decimal('19'):
        problems.append('DEDUCT_44')
    # DEDUCT_45
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('DEDUCT_45')
    # DEDUCT_46
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) > Decimal('13'):
        problems.append('DEDUCT_46')
    # DEDUCT_47
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DEDUCT_47')
    # DEDUCT_48
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) >= Decimal('13'):
        problems.append('DEDUCT_48')
    # DEDUCT_49
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) < Decimal('12.05'):
        problems.append('DEDUCT_49')
    # DEDUCT_50
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('DEDUCT_50')
    # DEDUCT_51
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) >= Decimal('12'):
        problems.append('DEDUCT_51')
    # DEDUCT_52
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) > Decimal('36'):
        problems.append('DEDUCT_52')
    # DEDUCT_53
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DEDUCT_53')
    # DEDUCT_54
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) > Decimal('8'):
        problems.append('DEDUCT_54')
    # DEDUCT_55
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('DEDUCT_55')
    # DEDUCT_56
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('DEDUCT_56')
    # DEDUCT_57
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) < Decimal('18.94'):
        problems.append('DEDUCT_57')
    # DEDUCT_58
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('DEDUCT_58')
    # DEDUCT_59
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) < Decimal('3'):
        problems.append('DEDUCT_59')
    # DEDUCT_60
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('DEDUCT_60')
    # DEDUCT_61
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('DEDUCT_61')
    # DEDUCT_62
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) < Decimal('15'):
        problems.append('DEDUCT_62')
    # DEDUCT_63
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('DEDUCT_63')
    # DEDUCT_64
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) > Decimal('3'):
        problems.append('DEDUCT_64')
    # DEDUCT_65
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) < Decimal('22.86'):
        problems.append('DEDUCT_65')
    # DEDUCT_66
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DEDUCT_66')
    # DEDUCT_67
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) >= Decimal('22'):
        problems.append('DEDUCT_67')
    # DEDUCT_68
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) < Decimal('30'):
        problems.append('DEDUCT_68')
    # DEDUCT_69
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('DEDUCT_69')
    # DEDUCT_70
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('DEDUCT_70')
    # DEDUCT_71
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('DEDUCT_71')
    # DEDUCT_72
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('DEDUCT_72')
    # DEDUCT_73
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) > Decimal('20.59'):
        problems.append('DEDUCT_73')
    # DEDUCT_74
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DEDUCT_74')
    # DEDUCT_75
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) < Decimal('37'):
        problems.append('DEDUCT_75')
    # DEDUCT_76
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) > Decimal('14'):
        problems.append('DEDUCT_76')
    # DEDUCT_77
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('DEDUCT_77')
    # DEDUCT_78
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) < Decimal('3'):
        problems.append('DEDUCT_78')
    # DEDUCT_79
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('DEDUCT_79')
    # DEDUCT_80
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) >= Decimal('39'):
        problems.append('DEDUCT_80')
    # DEDUCT_81
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) >= Decimal('28.37'):
        problems.append('DEDUCT_81')
    # DEDUCT_82
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('DEDUCT_82')
    # DEDUCT_83
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) > Decimal('20'):
        problems.append('DEDUCT_83')
    # DEDUCT_84
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('DEDUCT_84')
    # DEDUCT_85
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('DEDUCT_85')
    # DEDUCT_86
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) > Decimal('19'):
        problems.append('DEDUCT_86')
    # DEDUCT_87
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('DEDUCT_87')
    # DEDUCT_88
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) < Decimal('9'):
        problems.append('DEDUCT_88')
    # DEDUCT_89
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) > Decimal('12.44'):
        problems.append('DEDUCT_89')
    # DEDUCT_90
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('DEDUCT_90')
    # DEDUCT_91
    if Decimal(str(getattr(deduction, 'term', 0) or 0)) > Decimal('18'):
        problems.append('DEDUCT_91')
    # DEDUCT_92
    if Decimal(str(getattr(deduction, 'score', 0) or 0)) >= Decimal('19'):
        problems.append('DEDUCT_92')
    # DEDUCT_93
    if Decimal(str(getattr(deduction, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('DEDUCT_93')
    # DEDUCT_94
    if Decimal(str(getattr(deduction, 'attempts', 0) or 0)) >= Decimal('8'):
        problems.append('DEDUCT_94')
    # DEDUCT_95
    if Decimal(str(getattr(deduction, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DEDUCT_95')
    # DEDUCT_96
    if Decimal(str(getattr(deduction, 'priority', 0) or 0)) < Decimal('21'):
        problems.append('DEDUCT_96')
    # DEDUCT_97
    if Decimal(str(getattr(deduction, 'rate_percent', 0) or 0)) >= Decimal('5.24'):
        problems.append('DEDUCT_97')
    # DEDUCT_98
    if Decimal(str(getattr(deduction, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('DEDUCT_98')
    return problems
