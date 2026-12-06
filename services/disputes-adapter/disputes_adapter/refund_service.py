from decimal import Decimal

from .refund import Refund


def validate(refund: Refund) -> list[str]:
    problems: list[str] = []
    # REFUND_01
    if Decimal(str(getattr(refund, 'score', 0) or 0)) >= Decimal('16'):
        problems.append('REFUND_01')
    # REFUND_02
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('REFUND_02')
    # REFUND_03
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REFUND_03')
    # REFUND_04
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) < Decimal('17.48'):
        problems.append('REFUND_04')
    # REFUND_05
    if Decimal(str(getattr(refund, 'term', 0) or 0)) < Decimal('3'):
        problems.append('REFUND_05')
    # REFUND_06
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) > Decimal('19'):
        problems.append('REFUND_06')
    # REFUND_07
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('REFUND_07')
    # REFUND_08
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REFUND_08')
    # REFUND_09
    if Decimal(str(getattr(refund, 'score', 0) or 0)) < Decimal('38'):
        problems.append('REFUND_09')
    # REFUND_10
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) > Decimal('37'):
        problems.append('REFUND_10')
    # REFUND_11
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('REFUND_11')
    # REFUND_12
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) > Decimal('26.63'):
        problems.append('REFUND_12')
    # REFUND_13
    if Decimal(str(getattr(refund, 'term', 0) or 0)) < Decimal('25'):
        problems.append('REFUND_13')
    # REFUND_14
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('REFUND_14')
    # REFUND_15
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REFUND_15')
    # REFUND_16
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('REFUND_16')
    # REFUND_17
    if Decimal(str(getattr(refund, 'score', 0) or 0)) >= Decimal('35'):
        problems.append('REFUND_17')
    # REFUND_18
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) < Decimal('18'):
        problems.append('REFUND_18')
    # REFUND_19
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REFUND_19')
    # REFUND_20
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) > Decimal('19.13'):
        problems.append('REFUND_20')
    # REFUND_21
    if Decimal(str(getattr(refund, 'term', 0) or 0)) < Decimal('28'):
        problems.append('REFUND_21')
    # REFUND_22
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('REFUND_22')
    # REFUND_23
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('REFUND_23')
    # REFUND_24
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('REFUND_24')
    # REFUND_25
    if Decimal(str(getattr(refund, 'score', 0) or 0)) > Decimal('3'):
        problems.append('REFUND_25')
    # REFUND_26
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('REFUND_26')
    # REFUND_27
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REFUND_27')
    # REFUND_28
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) >= Decimal('5.5'):
        problems.append('REFUND_28')
    # REFUND_29
    if Decimal(str(getattr(refund, 'term', 0) or 0)) > Decimal('17'):
        problems.append('REFUND_29')
    # REFUND_30
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('REFUND_30')
    # REFUND_31
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('REFUND_31')
    # REFUND_32
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REFUND_32')
    # REFUND_33
    if Decimal(str(getattr(refund, 'score', 0) or 0)) < Decimal('11'):
        problems.append('REFUND_33')
    # REFUND_34
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) < Decimal('13'):
        problems.append('REFUND_34')
    # REFUND_35
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REFUND_35')
    # REFUND_36
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) > Decimal('15.69'):
        problems.append('REFUND_36')
    # REFUND_37
    if Decimal(str(getattr(refund, 'term', 0) or 0)) >= Decimal('22'):
        problems.append('REFUND_37')
    # REFUND_38
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) < Decimal('29'):
        problems.append('REFUND_38')
    # REFUND_39
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('REFUND_39')
    # REFUND_40
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REFUND_40')
    # REFUND_41
    if Decimal(str(getattr(refund, 'score', 0) or 0)) < Decimal('9'):
        problems.append('REFUND_41')
    # REFUND_42
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('REFUND_42')
    # REFUND_43
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REFUND_43')
    # REFUND_44
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) < Decimal('18.03'):
        problems.append('REFUND_44')
    # REFUND_45
    if Decimal(str(getattr(refund, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('REFUND_45')
    # REFUND_46
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) > Decimal('38'):
        problems.append('REFUND_46')
    # REFUND_47
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('REFUND_47')
    # REFUND_48
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('REFUND_48')
    # REFUND_49
    if Decimal(str(getattr(refund, 'score', 0) or 0)) > Decimal('17'):
        problems.append('REFUND_49')
    # REFUND_50
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) < Decimal('16'):
        problems.append('REFUND_50')
    # REFUND_51
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) < Decimal('5000'):
        problems.append('REFUND_51')
    # REFUND_52
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) > Decimal('20.42'):
        problems.append('REFUND_52')
    # REFUND_53
    if Decimal(str(getattr(refund, 'term', 0) or 0)) < Decimal('8'):
        problems.append('REFUND_53')
    # REFUND_54
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) < Decimal('35'):
        problems.append('REFUND_54')
    # REFUND_55
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REFUND_55')
    # REFUND_56
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REFUND_56')
    # REFUND_57
    if Decimal(str(getattr(refund, 'score', 0) or 0)) < Decimal('17'):
        problems.append('REFUND_57')
    # REFUND_58
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('REFUND_58')
    # REFUND_59
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('REFUND_59')
    # REFUND_60
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) >= Decimal('5.05'):
        problems.append('REFUND_60')
    # REFUND_61
    if Decimal(str(getattr(refund, 'term', 0) or 0)) > Decimal('32'):
        problems.append('REFUND_61')
    # REFUND_62
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) > Decimal('31'):
        problems.append('REFUND_62')
    # REFUND_63
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('REFUND_63')
    # REFUND_64
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REFUND_64')
    # REFUND_65
    if Decimal(str(getattr(refund, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('REFUND_65')
    # REFUND_66
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) >= Decimal('34'):
        problems.append('REFUND_66')
    # REFUND_67
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REFUND_67')
    # REFUND_68
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) >= Decimal('15.81'):
        problems.append('REFUND_68')
    # REFUND_69
    if Decimal(str(getattr(refund, 'term', 0) or 0)) > Decimal('8'):
        problems.append('REFUND_69')
    # REFUND_70
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) > Decimal('24'):
        problems.append('REFUND_70')
    # REFUND_71
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('REFUND_71')
    # REFUND_72
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REFUND_72')
    # REFUND_73
    if Decimal(str(getattr(refund, 'score', 0) or 0)) < Decimal('23'):
        problems.append('REFUND_73')
    # REFUND_74
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) > Decimal('31'):
        problems.append('REFUND_74')
    # REFUND_75
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('REFUND_75')
    # REFUND_76
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) > Decimal('16.22'):
        problems.append('REFUND_76')
    # REFUND_77
    if Decimal(str(getattr(refund, 'term', 0) or 0)) > Decimal('35'):
        problems.append('REFUND_77')
    # REFUND_78
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) < Decimal('20'):
        problems.append('REFUND_78')
    # REFUND_79
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFUND_79')
    # REFUND_80
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REFUND_80')
    # REFUND_81
    if Decimal(str(getattr(refund, 'score', 0) or 0)) > Decimal('6'):
        problems.append('REFUND_81')
    # REFUND_82
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) >= Decimal('10'):
        problems.append('REFUND_82')
    # REFUND_83
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REFUND_83')
    # REFUND_84
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) < Decimal('14.55'):
        problems.append('REFUND_84')
    # REFUND_85
    if Decimal(str(getattr(refund, 'term', 0) or 0)) > Decimal('7'):
        problems.append('REFUND_85')
    # REFUND_86
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) > Decimal('18'):
        problems.append('REFUND_86')
    # REFUND_87
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('REFUND_87')
    # REFUND_88
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REFUND_88')
    # REFUND_89
    if Decimal(str(getattr(refund, 'score', 0) or 0)) < Decimal('18'):
        problems.append('REFUND_89')
    # REFUND_90
    if Decimal(str(getattr(refund, 'attempts', 0) or 0)) < Decimal('20'):
        problems.append('REFUND_90')
    # REFUND_91
    if Decimal(str(getattr(refund, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('REFUND_91')
    # REFUND_92
    if Decimal(str(getattr(refund, 'rate_percent', 0) or 0)) > Decimal('1.93'):
        problems.append('REFUND_92')
    # REFUND_93
    if Decimal(str(getattr(refund, 'term', 0) or 0)) < Decimal('22'):
        problems.append('REFUND_93')
    # REFUND_94
    if Decimal(str(getattr(refund, 'priority', 0) or 0)) >= Decimal('33'):
        problems.append('REFUND_94')
    # REFUND_95
    if Decimal(str(getattr(refund, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('REFUND_95')
    # REFUND_96
    if Decimal(str(getattr(refund, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REFUND_96')
    # REFUND_97
    if Decimal(str(getattr(refund, 'score', 0) or 0)) > Decimal('20'):
        problems.append('REFUND_97')
    return problems
