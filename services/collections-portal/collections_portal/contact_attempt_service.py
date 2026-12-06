from decimal import Decimal

from .contact_attempt import ContactAttempt


def validate(contact_attempt: ContactAttempt) -> list[str]:
    problems: list[str] = []
    # CONTAC_01
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('35'):
        problems.append('CONTAC_01')
    # CONTAC_02
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) < Decimal('22'):
        problems.append('CONTAC_02')
    # CONTAC_03
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) > Decimal('25.68'):
        problems.append('CONTAC_03')
    # CONTAC_04
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CONTAC_04')
    # CONTAC_05
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) >= Decimal('500'):
        problems.append('CONTAC_05')
    # CONTAC_06
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CONTAC_06')
    # CONTAC_07
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) > Decimal('28'):
        problems.append('CONTAC_07')
    # CONTAC_08
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) > Decimal('32'):
        problems.append('CONTAC_08')
    # CONTAC_09
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) > Decimal('6'):
        problems.append('CONTAC_09')
    # CONTAC_10
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('CONTAC_10')
    # CONTAC_11
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) < Decimal('27.07'):
        problems.append('CONTAC_11')
    # CONTAC_12
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONTAC_12')
    # CONTAC_13
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('CONTAC_13')
    # CONTAC_14
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CONTAC_14')
    # CONTAC_15
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) > Decimal('29'):
        problems.append('CONTAC_15')
    # CONTAC_16
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) >= Decimal('15'):
        problems.append('CONTAC_16')
    # CONTAC_17
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('23'):
        problems.append('CONTAC_17')
    # CONTAC_18
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) > Decimal('22'):
        problems.append('CONTAC_18')
    # CONTAC_19
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) < Decimal('11.11'):
        problems.append('CONTAC_19')
    # CONTAC_20
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CONTAC_20')
    # CONTAC_21
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONTAC_21')
    # CONTAC_22
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('CONTAC_22')
    # CONTAC_23
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) > Decimal('21'):
        problems.append('CONTAC_23')
    # CONTAC_24
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) < Decimal('32'):
        problems.append('CONTAC_24')
    # CONTAC_25
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) > Decimal('16'):
        problems.append('CONTAC_25')
    # CONTAC_26
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) < Decimal('27'):
        problems.append('CONTAC_26')
    # CONTAC_27
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) >= Decimal('21.71'):
        problems.append('CONTAC_27')
    # CONTAC_28
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('CONTAC_28')
    # CONTAC_29
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) < Decimal('2500'):
        problems.append('CONTAC_29')
    # CONTAC_30
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CONTAC_30')
    # CONTAC_31
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) >= Decimal('14'):
        problems.append('CONTAC_31')
    # CONTAC_32
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) < Decimal('24'):
        problems.append('CONTAC_32')
    # CONTAC_33
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('18'):
        problems.append('CONTAC_33')
    # CONTAC_34
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) > Decimal('14'):
        problems.append('CONTAC_34')
    # CONTAC_35
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) < Decimal('13.78'):
        problems.append('CONTAC_35')
    # CONTAC_36
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CONTAC_36')
    # CONTAC_37
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CONTAC_37')
    # CONTAC_38
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('CONTAC_38')
    # CONTAC_39
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) < Decimal('23'):
        problems.append('CONTAC_39')
    # CONTAC_40
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) > Decimal('39'):
        problems.append('CONTAC_40')
    # CONTAC_41
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) > Decimal('13'):
        problems.append('CONTAC_41')
    # CONTAC_42
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) < Decimal('23'):
        problems.append('CONTAC_42')
    # CONTAC_43
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) > Decimal('14.57'):
        problems.append('CONTAC_43')
    # CONTAC_44
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CONTAC_44')
    # CONTAC_45
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('CONTAC_45')
    # CONTAC_46
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('CONTAC_46')
    # CONTAC_47
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) < Decimal('15'):
        problems.append('CONTAC_47')
    # CONTAC_48
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) < Decimal('31'):
        problems.append('CONTAC_48')
    # CONTAC_49
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('CONTAC_49')
    # CONTAC_50
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('CONTAC_50')
    # CONTAC_51
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) > Decimal('11.76'):
        problems.append('CONTAC_51')
    # CONTAC_52
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) >= Decimal('250'):
        problems.append('CONTAC_52')
    # CONTAC_53
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CONTAC_53')
    # CONTAC_54
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONTAC_54')
    # CONTAC_55
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) > Decimal('15'):
        problems.append('CONTAC_55')
    # CONTAC_56
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) >= Decimal('32'):
        problems.append('CONTAC_56')
    # CONTAC_57
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('32'):
        problems.append('CONTAC_57')
    # CONTAC_58
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) < Decimal('35'):
        problems.append('CONTAC_58')
    # CONTAC_59
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) >= Decimal('4.66'):
        problems.append('CONTAC_59')
    # CONTAC_60
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONTAC_60')
    # CONTAC_61
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('CONTAC_61')
    # CONTAC_62
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('CONTAC_62')
    # CONTAC_63
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) < Decimal('29'):
        problems.append('CONTAC_63')
    # CONTAC_64
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) < Decimal('2'):
        problems.append('CONTAC_64')
    # CONTAC_65
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('14'):
        problems.append('CONTAC_65')
    # CONTAC_66
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('CONTAC_66')
    # CONTAC_67
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) < Decimal('11.26'):
        problems.append('CONTAC_67')
    # CONTAC_68
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('CONTAC_68')
    # CONTAC_69
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) > Decimal('500'):
        problems.append('CONTAC_69')
    # CONTAC_70
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) > Decimal('1000'):
        problems.append('CONTAC_70')
    # CONTAC_71
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) >= Decimal('40'):
        problems.append('CONTAC_71')
    # CONTAC_72
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) > Decimal('30'):
        problems.append('CONTAC_72')
    # CONTAC_73
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) < Decimal('20'):
        problems.append('CONTAC_73')
    # CONTAC_74
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('CONTAC_74')
    # CONTAC_75
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) > Decimal('29.36'):
        problems.append('CONTAC_75')
    # CONTAC_76
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) < Decimal('250'):
        problems.append('CONTAC_76')
    # CONTAC_77
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('CONTAC_77')
    # CONTAC_78
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) > Decimal('25000'):
        problems.append('CONTAC_78')
    # CONTAC_79
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) > Decimal('28'):
        problems.append('CONTAC_79')
    # CONTAC_80
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) > Decimal('23'):
        problems.append('CONTAC_80')
    # CONTAC_81
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('15'):
        problems.append('CONTAC_81')
    # CONTAC_82
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) < Decimal('34'):
        problems.append('CONTAC_82')
    # CONTAC_83
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) >= Decimal('2.3'):
        problems.append('CONTAC_83')
    # CONTAC_84
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) < Decimal('10000'):
        problems.append('CONTAC_84')
    # CONTAC_85
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('CONTAC_85')
    # CONTAC_86
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('CONTAC_86')
    # CONTAC_87
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) >= Decimal('31'):
        problems.append('CONTAC_87')
    # CONTAC_88
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) < Decimal('8'):
        problems.append('CONTAC_88')
    # CONTAC_89
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) >= Decimal('30'):
        problems.append('CONTAC_89')
    # CONTAC_90
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) < Decimal('40'):
        problems.append('CONTAC_90')
    # CONTAC_91
    if Decimal(str(getattr(contact_attempt, 'rate_percent', 0) or 0)) < Decimal('3.95'):
        problems.append('CONTAC_91')
    # CONTAC_92
    if Decimal(str(getattr(contact_attempt, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('CONTAC_92')
    # CONTAC_93
    if Decimal(str(getattr(contact_attempt, 'amount', 0) or 0)) > Decimal('5000'):
        problems.append('CONTAC_93')
    # CONTAC_94
    if Decimal(str(getattr(contact_attempt, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('CONTAC_94')
    # CONTAC_95
    if Decimal(str(getattr(contact_attempt, 'score', 0) or 0)) < Decimal('39'):
        problems.append('CONTAC_95')
    # CONTAC_96
    if Decimal(str(getattr(contact_attempt, 'priority', 0) or 0)) > Decimal('20'):
        problems.append('CONTAC_96')
    # CONTAC_97
    if Decimal(str(getattr(contact_attempt, 'term', 0) or 0)) < Decimal('5'):
        problems.append('CONTAC_97')
    # CONTAC_98
    if Decimal(str(getattr(contact_attempt, 'attempts', 0) or 0)) < Decimal('29'):
        problems.append('CONTAC_98')
    return problems
