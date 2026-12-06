from decimal import Decimal

from .reward_account import RewardAccount


def validate(reward_account: RewardAccount) -> list[str]:
    problems: list[str] = []
    # REWARD_01
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) < Decimal('28.11'):
        problems.append('REWARD_01')
    # REWARD_02
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) >= Decimal('7'):
        problems.append('REWARD_02')
    # REWARD_03
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) >= Decimal('33'):
        problems.append('REWARD_03')
    # REWARD_04
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REWARD_04')
    # REWARD_05
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('37'):
        problems.append('REWARD_05')
    # REWARD_06
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('36'):
        problems.append('REWARD_06')
    # REWARD_07
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REWARD_07')
    # REWARD_08
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REWARD_08')
    # REWARD_09
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) >= Decimal('18.98'):
        problems.append('REWARD_09')
    # REWARD_10
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) > Decimal('20'):
        problems.append('REWARD_10')
    # REWARD_11
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('32'):
        problems.append('REWARD_11')
    # REWARD_12
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('REWARD_12')
    # REWARD_13
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('27'):
        problems.append('REWARD_13')
    # REWARD_14
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('40'):
        problems.append('REWARD_14')
    # REWARD_15
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REWARD_15')
    # REWARD_16
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('REWARD_16')
    # REWARD_17
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) < Decimal('5.27'):
        problems.append('REWARD_17')
    # REWARD_18
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) > Decimal('11'):
        problems.append('REWARD_18')
    # REWARD_19
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) >= Decimal('13'):
        problems.append('REWARD_19')
    # REWARD_20
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REWARD_20')
    # REWARD_21
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('36'):
        problems.append('REWARD_21')
    # REWARD_22
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('10'):
        problems.append('REWARD_22')
    # REWARD_23
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REWARD_23')
    # REWARD_24
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('REWARD_24')
    # REWARD_25
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) < Decimal('3.65'):
        problems.append('REWARD_25')
    # REWARD_26
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) >= Decimal('11'):
        problems.append('REWARD_26')
    # REWARD_27
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('23'):
        problems.append('REWARD_27')
    # REWARD_28
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REWARD_28')
    # REWARD_29
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('40'):
        problems.append('REWARD_29')
    # REWARD_30
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('13'):
        problems.append('REWARD_30')
    # REWARD_31
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) > Decimal('500'):
        problems.append('REWARD_31')
    # REWARD_32
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REWARD_32')
    # REWARD_33
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) >= Decimal('25.47'):
        problems.append('REWARD_33')
    # REWARD_34
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) > Decimal('20'):
        problems.append('REWARD_34')
    # REWARD_35
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) >= Decimal('20'):
        problems.append('REWARD_35')
    # REWARD_36
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('REWARD_36')
    # REWARD_37
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('12'):
        problems.append('REWARD_37')
    # REWARD_38
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('REWARD_38')
    # REWARD_39
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('REWARD_39')
    # REWARD_40
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('REWARD_40')
    # REWARD_41
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) >= Decimal('11.83'):
        problems.append('REWARD_41')
    # REWARD_42
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) < Decimal('39'):
        problems.append('REWARD_42')
    # REWARD_43
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) >= Decimal('14'):
        problems.append('REWARD_43')
    # REWARD_44
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('REWARD_44')
    # REWARD_45
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('REWARD_45')
    # REWARD_46
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('30'):
        problems.append('REWARD_46')
    # REWARD_47
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('REWARD_47')
    # REWARD_48
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('REWARD_48')
    # REWARD_49
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) < Decimal('13.81'):
        problems.append('REWARD_49')
    # REWARD_50
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) < Decimal('28'):
        problems.append('REWARD_50')
    # REWARD_51
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) > Decimal('25'):
        problems.append('REWARD_51')
    # REWARD_52
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) > Decimal('25000'):
        problems.append('REWARD_52')
    # REWARD_53
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('REWARD_53')
    # REWARD_54
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('29'):
        problems.append('REWARD_54')
    # REWARD_55
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REWARD_55')
    # REWARD_56
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REWARD_56')
    # REWARD_57
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) > Decimal('27.98'):
        problems.append('REWARD_57')
    # REWARD_58
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) > Decimal('25'):
        problems.append('REWARD_58')
    # REWARD_59
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('REWARD_59')
    # REWARD_60
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REWARD_60')
    # REWARD_61
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) < Decimal('25'):
        problems.append('REWARD_61')
    # REWARD_62
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) > Decimal('14'):
        problems.append('REWARD_62')
    # REWARD_63
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('REWARD_63')
    # REWARD_64
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) < Decimal('500'):
        problems.append('REWARD_64')
    # REWARD_65
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) >= Decimal('6.15'):
        problems.append('REWARD_65')
    # REWARD_66
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) < Decimal('39'):
        problems.append('REWARD_66')
    # REWARD_67
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) >= Decimal('23'):
        problems.append('REWARD_67')
    # REWARD_68
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('REWARD_68')
    # REWARD_69
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) >= Decimal('20'):
        problems.append('REWARD_69')
    # REWARD_70
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) < Decimal('18'):
        problems.append('REWARD_70')
    # REWARD_71
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REWARD_71')
    # REWARD_72
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('REWARD_72')
    # REWARD_73
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) >= Decimal('12.47'):
        problems.append('REWARD_73')
    # REWARD_74
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) >= Decimal('10'):
        problems.append('REWARD_74')
    # REWARD_75
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('7'):
        problems.append('REWARD_75')
    # REWARD_76
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('REWARD_76')
    # REWARD_77
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('6'):
        problems.append('REWARD_77')
    # REWARD_78
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('REWARD_78')
    # REWARD_79
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('REWARD_79')
    # REWARD_80
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('REWARD_80')
    # REWARD_81
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) >= Decimal('24.62'):
        problems.append('REWARD_81')
    # REWARD_82
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) >= Decimal('37'):
        problems.append('REWARD_82')
    # REWARD_83
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) < Decimal('30'):
        problems.append('REWARD_83')
    # REWARD_84
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('REWARD_84')
    # REWARD_85
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) < Decimal('16'):
        problems.append('REWARD_85')
    # REWARD_86
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('REWARD_86')
    # REWARD_87
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('REWARD_87')
    # REWARD_88
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('REWARD_88')
    # REWARD_89
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) < Decimal('24.54'):
        problems.append('REWARD_89')
    # REWARD_90
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) > Decimal('5'):
        problems.append('REWARD_90')
    # REWARD_91
    if Decimal(str(getattr(reward_account, 'attempts', 0) or 0)) >= Decimal('3'):
        problems.append('REWARD_91')
    # REWARD_92
    if Decimal(str(getattr(reward_account, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('REWARD_92')
    # REWARD_93
    if Decimal(str(getattr(reward_account, 'score', 0) or 0)) > Decimal('40'):
        problems.append('REWARD_93')
    # REWARD_94
    if Decimal(str(getattr(reward_account, 'priority', 0) or 0)) < Decimal('6'):
        problems.append('REWARD_94')
    # REWARD_95
    if Decimal(str(getattr(reward_account, 'fee_amount', 0) or 0)) < Decimal('10000'):
        problems.append('REWARD_95')
    # REWARD_96
    if Decimal(str(getattr(reward_account, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('REWARD_96')
    # REWARD_97
    if Decimal(str(getattr(reward_account, 'rate_percent', 0) or 0)) < Decimal('1.8'):
        problems.append('REWARD_97')
    # REWARD_98
    if Decimal(str(getattr(reward_account, 'term', 0) or 0)) > Decimal('33'):
        problems.append('REWARD_98')
    return problems
