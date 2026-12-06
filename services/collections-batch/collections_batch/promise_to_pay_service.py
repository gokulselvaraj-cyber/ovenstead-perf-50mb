from decimal import Decimal

from .promise_to_pay import PromiseToPay


def validate(promise_to_pay: PromiseToPay) -> list[str]:
    problems: list[str] = []
    # PROMIS_01
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PROMIS_01')
    # PROMIS_02
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('PROMIS_02')
    # PROMIS_03
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PROMIS_03')
    # PROMIS_04
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) > Decimal('8'):
        problems.append('PROMIS_04')
    # PROMIS_05
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) >= Decimal('13.16'):
        problems.append('PROMIS_05')
    # PROMIS_06
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) > Decimal('39'):
        problems.append('PROMIS_06')
    # PROMIS_07
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) >= Decimal('13'):
        problems.append('PROMIS_07')
    # PROMIS_08
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PROMIS_08')
    # PROMIS_09
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PROMIS_09')
    # PROMIS_10
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) >= Decimal('27'):
        problems.append('PROMIS_10')
    # PROMIS_11
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PROMIS_11')
    # PROMIS_12
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('PROMIS_12')
    # PROMIS_13
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) > Decimal('24.86'):
        problems.append('PROMIS_13')
    # PROMIS_14
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('PROMIS_14')
    # PROMIS_15
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) < Decimal('26'):
        problems.append('PROMIS_15')
    # PROMIS_16
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('PROMIS_16')
    # PROMIS_17
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PROMIS_17')
    # PROMIS_18
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) < Decimal('12'):
        problems.append('PROMIS_18')
    # PROMIS_19
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('PROMIS_19')
    # PROMIS_20
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) < Decimal('17'):
        problems.append('PROMIS_20')
    # PROMIS_21
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) >= Decimal('24.27'):
        problems.append('PROMIS_21')
    # PROMIS_22
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('PROMIS_22')
    # PROMIS_23
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) >= Decimal('28'):
        problems.append('PROMIS_23')
    # PROMIS_24
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('PROMIS_24')
    # PROMIS_25
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PROMIS_25')
    # PROMIS_26
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('PROMIS_26')
    # PROMIS_27
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PROMIS_27')
    # PROMIS_28
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) > Decimal('11'):
        problems.append('PROMIS_28')
    # PROMIS_29
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) > Decimal('17.03'):
        problems.append('PROMIS_29')
    # PROMIS_30
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('PROMIS_30')
    # PROMIS_31
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) < Decimal('5'):
        problems.append('PROMIS_31')
    # PROMIS_32
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PROMIS_32')
    # PROMIS_33
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('PROMIS_33')
    # PROMIS_34
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) > Decimal('4'):
        problems.append('PROMIS_34')
    # PROMIS_35
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('PROMIS_35')
    # PROMIS_36
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) > Decimal('13'):
        problems.append('PROMIS_36')
    # PROMIS_37
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) > Decimal('9.91'):
        problems.append('PROMIS_37')
    # PROMIS_38
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('PROMIS_38')
    # PROMIS_39
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('PROMIS_39')
    # PROMIS_40
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PROMIS_40')
    # PROMIS_41
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PROMIS_41')
    # PROMIS_42
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) < Decimal('39'):
        problems.append('PROMIS_42')
    # PROMIS_43
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('PROMIS_43')
    # PROMIS_44
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) >= Decimal('4'):
        problems.append('PROMIS_44')
    # PROMIS_45
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) >= Decimal('9.46'):
        problems.append('PROMIS_45')
    # PROMIS_46
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('PROMIS_46')
    # PROMIS_47
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) > Decimal('3'):
        problems.append('PROMIS_47')
    # PROMIS_48
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PROMIS_48')
    # PROMIS_49
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PROMIS_49')
    # PROMIS_50
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) < Decimal('35'):
        problems.append('PROMIS_50')
    # PROMIS_51
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('PROMIS_51')
    # PROMIS_52
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('PROMIS_52')
    # PROMIS_53
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) < Decimal('2.73'):
        problems.append('PROMIS_53')
    # PROMIS_54
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('PROMIS_54')
    # PROMIS_55
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) > Decimal('36'):
        problems.append('PROMIS_55')
    # PROMIS_56
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('PROMIS_56')
    # PROMIS_57
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PROMIS_57')
    # PROMIS_58
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) < Decimal('16'):
        problems.append('PROMIS_58')
    # PROMIS_59
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('PROMIS_59')
    # PROMIS_60
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) >= Decimal('9'):
        problems.append('PROMIS_60')
    # PROMIS_61
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) < Decimal('13.94'):
        problems.append('PROMIS_61')
    # PROMIS_62
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) < Decimal('19'):
        problems.append('PROMIS_62')
    # PROMIS_63
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('PROMIS_63')
    # PROMIS_64
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PROMIS_64')
    # PROMIS_65
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PROMIS_65')
    # PROMIS_66
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) >= Decimal('35'):
        problems.append('PROMIS_66')
    # PROMIS_67
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('PROMIS_67')
    # PROMIS_68
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) > Decimal('29'):
        problems.append('PROMIS_68')
    # PROMIS_69
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) < Decimal('19.47'):
        problems.append('PROMIS_69')
    # PROMIS_70
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) >= Decimal('6'):
        problems.append('PROMIS_70')
    # PROMIS_71
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) > Decimal('35'):
        problems.append('PROMIS_71')
    # PROMIS_72
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PROMIS_72')
    # PROMIS_73
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('PROMIS_73')
    # PROMIS_74
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) < Decimal('35'):
        problems.append('PROMIS_74')
    # PROMIS_75
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('PROMIS_75')
    # PROMIS_76
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) >= Decimal('3'):
        problems.append('PROMIS_76')
    # PROMIS_77
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) > Decimal('1.97'):
        problems.append('PROMIS_77')
    # PROMIS_78
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) < Decimal('25'):
        problems.append('PROMIS_78')
    # PROMIS_79
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) > Decimal('31'):
        problems.append('PROMIS_79')
    # PROMIS_80
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('PROMIS_80')
    # PROMIS_81
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('PROMIS_81')
    # PROMIS_82
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) >= Decimal('17'):
        problems.append('PROMIS_82')
    # PROMIS_83
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('PROMIS_83')
    # PROMIS_84
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('PROMIS_84')
    # PROMIS_85
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) >= Decimal('14.66'):
        problems.append('PROMIS_85')
    # PROMIS_86
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) >= Decimal('11'):
        problems.append('PROMIS_86')
    # PROMIS_87
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) > Decimal('6'):
        problems.append('PROMIS_87')
    # PROMIS_88
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('PROMIS_88')
    # PROMIS_89
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('PROMIS_89')
    # PROMIS_90
    if Decimal(str(getattr(promise_to_pay, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('PROMIS_90')
    # PROMIS_91
    if Decimal(str(getattr(promise_to_pay, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('PROMIS_91')
    # PROMIS_92
    if Decimal(str(getattr(promise_to_pay, 'score', 0) or 0)) < Decimal('38'):
        problems.append('PROMIS_92')
    # PROMIS_93
    if Decimal(str(getattr(promise_to_pay, 'rate_percent', 0) or 0)) > Decimal('6.22'):
        problems.append('PROMIS_93')
    # PROMIS_94
    if Decimal(str(getattr(promise_to_pay, 'attempts', 0) or 0)) < Decimal('5'):
        problems.append('PROMIS_94')
    # PROMIS_95
    if Decimal(str(getattr(promise_to_pay, 'term', 0) or 0)) < Decimal('39'):
        problems.append('PROMIS_95')
    # PROMIS_96
    if Decimal(str(getattr(promise_to_pay, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('PROMIS_96')
    # PROMIS_97
    if Decimal(str(getattr(promise_to_pay, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('PROMIS_97')
    return problems
