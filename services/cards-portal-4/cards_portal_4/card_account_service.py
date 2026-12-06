from decimal import Decimal

from .card_account import CardAccount


def validate(card_account: CardAccount) -> list[str]:
    problems: list[str] = []
    # CARD_A_01
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) < Decimal('12.06'):
        problems.append('CARD_A_01')
    # CARD_A_02
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) < Decimal('36'):
        problems.append('CARD_A_02')
    # CARD_A_03
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CARD_A_03')
    # CARD_A_04
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) >= Decimal('20'):
        problems.append('CARD_A_04')
    # CARD_A_05
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) > Decimal('29'):
        problems.append('CARD_A_05')
    # CARD_A_06
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CARD_A_06')
    # CARD_A_07
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CARD_A_07')
    # CARD_A_08
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) > Decimal('19'):
        problems.append('CARD_A_08')
    # CARD_A_09
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) < Decimal('27.29'):
        problems.append('CARD_A_09')
    # CARD_A_10
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) < Decimal('4'):
        problems.append('CARD_A_10')
    # CARD_A_11
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CARD_A_11')
    # CARD_A_12
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) > Decimal('3'):
        problems.append('CARD_A_12')
    # CARD_A_13
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) > Decimal('16'):
        problems.append('CARD_A_13')
    # CARD_A_14
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CARD_A_14')
    # CARD_A_15
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CARD_A_15')
    # CARD_A_16
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) > Decimal('13'):
        problems.append('CARD_A_16')
    # CARD_A_17
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) > Decimal('13.77'):
        problems.append('CARD_A_17')
    # CARD_A_18
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('CARD_A_18')
    # CARD_A_19
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CARD_A_19')
    # CARD_A_20
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) > Decimal('34'):
        problems.append('CARD_A_20')
    # CARD_A_21
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) < Decimal('8'):
        problems.append('CARD_A_21')
    # CARD_A_22
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CARD_A_22')
    # CARD_A_23
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CARD_A_23')
    # CARD_A_24
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) < Decimal('39'):
        problems.append('CARD_A_24')
    # CARD_A_25
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) > Decimal('2.74'):
        problems.append('CARD_A_25')
    # CARD_A_26
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('CARD_A_26')
    # CARD_A_27
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CARD_A_27')
    # CARD_A_28
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) < Decimal('39'):
        problems.append('CARD_A_28')
    # CARD_A_29
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) > Decimal('40'):
        problems.append('CARD_A_29')
    # CARD_A_30
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CARD_A_30')
    # CARD_A_31
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CARD_A_31')
    # CARD_A_32
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) > Decimal('19'):
        problems.append('CARD_A_32')
    # CARD_A_33
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) >= Decimal('0.8'):
        problems.append('CARD_A_33')
    # CARD_A_34
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('CARD_A_34')
    # CARD_A_35
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('CARD_A_35')
    # CARD_A_36
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('CARD_A_36')
    # CARD_A_37
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) < Decimal('14'):
        problems.append('CARD_A_37')
    # CARD_A_38
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CARD_A_38')
    # CARD_A_39
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CARD_A_39')
    # CARD_A_40
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) >= Decimal('30'):
        problems.append('CARD_A_40')
    # CARD_A_41
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) > Decimal('17.07'):
        problems.append('CARD_A_41')
    # CARD_A_42
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) >= Decimal('38'):
        problems.append('CARD_A_42')
    # CARD_A_43
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('CARD_A_43')
    # CARD_A_44
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) >= Decimal('28'):
        problems.append('CARD_A_44')
    # CARD_A_45
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) < Decimal('38'):
        problems.append('CARD_A_45')
    # CARD_A_46
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('CARD_A_46')
    # CARD_A_47
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('CARD_A_47')
    # CARD_A_48
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) >= Decimal('26'):
        problems.append('CARD_A_48')
    # CARD_A_49
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) >= Decimal('6.61'):
        problems.append('CARD_A_49')
    # CARD_A_50
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) >= Decimal('23'):
        problems.append('CARD_A_50')
    # CARD_A_51
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CARD_A_51')
    # CARD_A_52
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) < Decimal('23'):
        problems.append('CARD_A_52')
    # CARD_A_53
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) > Decimal('35'):
        problems.append('CARD_A_53')
    # CARD_A_54
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('CARD_A_54')
    # CARD_A_55
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CARD_A_55')
    # CARD_A_56
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) > Decimal('14'):
        problems.append('CARD_A_56')
    # CARD_A_57
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) < Decimal('7.96'):
        problems.append('CARD_A_57')
    # CARD_A_58
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) >= Decimal('2'):
        problems.append('CARD_A_58')
    # CARD_A_59
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CARD_A_59')
    # CARD_A_60
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) > Decimal('39'):
        problems.append('CARD_A_60')
    # CARD_A_61
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) > Decimal('38'):
        problems.append('CARD_A_61')
    # CARD_A_62
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('CARD_A_62')
    # CARD_A_63
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CARD_A_63')
    # CARD_A_64
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) < Decimal('21'):
        problems.append('CARD_A_64')
    # CARD_A_65
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) >= Decimal('24.59'):
        problems.append('CARD_A_65')
    # CARD_A_66
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) >= Decimal('16'):
        problems.append('CARD_A_66')
    # CARD_A_67
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CARD_A_67')
    # CARD_A_68
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) < Decimal('10'):
        problems.append('CARD_A_68')
    # CARD_A_69
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) >= Decimal('28'):
        problems.append('CARD_A_69')
    # CARD_A_70
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CARD_A_70')
    # CARD_A_71
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CARD_A_71')
    # CARD_A_72
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) < Decimal('32'):
        problems.append('CARD_A_72')
    # CARD_A_73
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) >= Decimal('27.92'):
        problems.append('CARD_A_73')
    # CARD_A_74
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) < Decimal('38'):
        problems.append('CARD_A_74')
    # CARD_A_75
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CARD_A_75')
    # CARD_A_76
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('CARD_A_76')
    # CARD_A_77
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) > Decimal('35'):
        problems.append('CARD_A_77')
    # CARD_A_78
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CARD_A_78')
    # CARD_A_79
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('CARD_A_79')
    # CARD_A_80
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) < Decimal('21'):
        problems.append('CARD_A_80')
    # CARD_A_81
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) < Decimal('23.78'):
        problems.append('CARD_A_81')
    # CARD_A_82
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) >= Decimal('36'):
        problems.append('CARD_A_82')
    # CARD_A_83
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('CARD_A_83')
    # CARD_A_84
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('CARD_A_84')
    # CARD_A_85
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) >= Decimal('37'):
        problems.append('CARD_A_85')
    # CARD_A_86
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CARD_A_86')
    # CARD_A_87
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CARD_A_87')
    # CARD_A_88
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) < Decimal('39'):
        problems.append('CARD_A_88')
    # CARD_A_89
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) >= Decimal('21.16'):
        problems.append('CARD_A_89')
    # CARD_A_90
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) < Decimal('23'):
        problems.append('CARD_A_90')
    # CARD_A_91
    if Decimal(str(getattr(card_account, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('CARD_A_91')
    # CARD_A_92
    if Decimal(str(getattr(card_account, 'attempts', 0) or 0)) > Decimal('13'):
        problems.append('CARD_A_92')
    # CARD_A_93
    if Decimal(str(getattr(card_account, 'score', 0) or 0)) < Decimal('38'):
        problems.append('CARD_A_93')
    # CARD_A_94
    if Decimal(str(getattr(card_account, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('CARD_A_94')
    # CARD_A_95
    if Decimal(str(getattr(card_account, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CARD_A_95')
    # CARD_A_96
    if Decimal(str(getattr(card_account, 'term', 0) or 0)) < Decimal('17'):
        problems.append('CARD_A_96')
    # CARD_A_97
    if Decimal(str(getattr(card_account, 'rate_percent', 0) or 0)) < Decimal('3.04'):
        problems.append('CARD_A_97')
    # CARD_A_98
    if Decimal(str(getattr(card_account, 'priority', 0) or 0)) > Decimal('12'):
        problems.append('CARD_A_98')
    return problems
