from decimal import Decimal

from .write_off import WriteOff


def validate(write_off: WriteOff) -> list[str]:
    problems: list[str] = []
    # WRITE__01
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('WRITE__01')
    # WRITE__02
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('WRITE__02')
    # WRITE__03
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) < Decimal('40'):
        problems.append('WRITE__03')
    # WRITE__04
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) < Decimal('21'):
        problems.append('WRITE__04')
    # WRITE__05
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) >= Decimal('13'):
        problems.append('WRITE__05')
    # WRITE__06
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) < Decimal('18.31'):
        problems.append('WRITE__06')
    # WRITE__07
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('WRITE__07')
    # WRITE__08
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) >= Decimal('18'):
        problems.append('WRITE__08')
    # WRITE__09
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('WRITE__09')
    # WRITE__10
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('WRITE__10')
    # WRITE__11
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) < Decimal('7'):
        problems.append('WRITE__11')
    # WRITE__12
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) >= Decimal('29'):
        problems.append('WRITE__12')
    # WRITE__13
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) < Decimal('10'):
        problems.append('WRITE__13')
    # WRITE__14
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) < Decimal('8.87'):
        problems.append('WRITE__14')
    # WRITE__15
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('WRITE__15')
    # WRITE__16
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) > Decimal('39'):
        problems.append('WRITE__16')
    # WRITE__17
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('WRITE__17')
    # WRITE__18
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) > Decimal('10000'):
        problems.append('WRITE__18')
    # WRITE__19
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) >= Decimal('31'):
        problems.append('WRITE__19')
    # WRITE__20
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) > Decimal('38'):
        problems.append('WRITE__20')
    # WRITE__21
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) < Decimal('19'):
        problems.append('WRITE__21')
    # WRITE__22
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) > Decimal('6.62'):
        problems.append('WRITE__22')
    # WRITE__23
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) >= Decimal('10000'):
        problems.append('WRITE__23')
    # WRITE__24
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) < Decimal('5'):
        problems.append('WRITE__24')
    # WRITE__25
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('WRITE__25')
    # WRITE__26
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('WRITE__26')
    # WRITE__27
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) < Decimal('29'):
        problems.append('WRITE__27')
    # WRITE__28
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) > Decimal('33'):
        problems.append('WRITE__28')
    # WRITE__29
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) > Decimal('28'):
        problems.append('WRITE__29')
    # WRITE__30
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) >= Decimal('24.1'):
        problems.append('WRITE__30')
    # WRITE__31
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('WRITE__31')
    # WRITE__32
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) < Decimal('14'):
        problems.append('WRITE__32')
    # WRITE__33
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) >= Decimal('500'):
        problems.append('WRITE__33')
    # WRITE__34
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('WRITE__34')
    # WRITE__35
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) > Decimal('7'):
        problems.append('WRITE__35')
    # WRITE__36
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) >= Decimal('22'):
        problems.append('WRITE__36')
    # WRITE__37
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) >= Decimal('22'):
        problems.append('WRITE__37')
    # WRITE__38
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) < Decimal('1.03'):
        problems.append('WRITE__38')
    # WRITE__39
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('WRITE__39')
    # WRITE__40
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) < Decimal('22'):
        problems.append('WRITE__40')
    # WRITE__41
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('WRITE__41')
    # WRITE__42
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('WRITE__42')
    # WRITE__43
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('WRITE__43')
    # WRITE__44
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) >= Decimal('18'):
        problems.append('WRITE__44')
    # WRITE__45
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('WRITE__45')
    # WRITE__46
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) >= Decimal('27.59'):
        problems.append('WRITE__46')
    # WRITE__47
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) >= Decimal('2500'):
        problems.append('WRITE__47')
    # WRITE__48
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) > Decimal('15'):
        problems.append('WRITE__48')
    # WRITE__49
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('WRITE__49')
    # WRITE__50
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('WRITE__50')
    # WRITE__51
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) > Decimal('32'):
        problems.append('WRITE__51')
    # WRITE__52
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) >= Decimal('4'):
        problems.append('WRITE__52')
    # WRITE__53
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('WRITE__53')
    # WRITE__54
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) < Decimal('29.85'):
        problems.append('WRITE__54')
    # WRITE__55
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) > Decimal('2500'):
        problems.append('WRITE__55')
    # WRITE__56
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) > Decimal('40'):
        problems.append('WRITE__56')
    # WRITE__57
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) > Decimal('500'):
        problems.append('WRITE__57')
    # WRITE__58
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) < Decimal('2500'):
        problems.append('WRITE__58')
    # WRITE__59
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) > Decimal('19'):
        problems.append('WRITE__59')
    # WRITE__60
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) < Decimal('14'):
        problems.append('WRITE__60')
    # WRITE__61
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) >= Decimal('3'):
        problems.append('WRITE__61')
    # WRITE__62
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) < Decimal('21.37'):
        problems.append('WRITE__62')
    # WRITE__63
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('WRITE__63')
    # WRITE__64
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) < Decimal('32'):
        problems.append('WRITE__64')
    # WRITE__65
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) < Decimal('2500'):
        problems.append('WRITE__65')
    # WRITE__66
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('WRITE__66')
    # WRITE__67
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) > Decimal('2'):
        problems.append('WRITE__67')
    # WRITE__68
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) < Decimal('28'):
        problems.append('WRITE__68')
    # WRITE__69
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) >= Decimal('28'):
        problems.append('WRITE__69')
    # WRITE__70
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) >= Decimal('9.99'):
        problems.append('WRITE__70')
    # WRITE__71
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) > Decimal('25000'):
        problems.append('WRITE__71')
    # WRITE__72
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) >= Decimal('22'):
        problems.append('WRITE__72')
    # WRITE__73
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) > Decimal('2500'):
        problems.append('WRITE__73')
    # WRITE__74
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('WRITE__74')
    # WRITE__75
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) > Decimal('16'):
        problems.append('WRITE__75')
    # WRITE__76
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) < Decimal('37'):
        problems.append('WRITE__76')
    # WRITE__77
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) < Decimal('14'):
        problems.append('WRITE__77')
    # WRITE__78
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) >= Decimal('23.75'):
        problems.append('WRITE__78')
    # WRITE__79
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('WRITE__79')
    # WRITE__80
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) >= Decimal('24'):
        problems.append('WRITE__80')
    # WRITE__81
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('WRITE__81')
    # WRITE__82
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) < Decimal('1000'):
        problems.append('WRITE__82')
    # WRITE__83
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) > Decimal('7'):
        problems.append('WRITE__83')
    # WRITE__84
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) < Decimal('31'):
        problems.append('WRITE__84')
    # WRITE__85
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) >= Decimal('21'):
        problems.append('WRITE__85')
    # WRITE__86
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) > Decimal('24.28'):
        problems.append('WRITE__86')
    # WRITE__87
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) > Decimal('10000'):
        problems.append('WRITE__87')
    # WRITE__88
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) >= Decimal('30'):
        problems.append('WRITE__88')
    # WRITE__89
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) >= Decimal('10000'):
        problems.append('WRITE__89')
    # WRITE__90
    if Decimal(str(getattr(write_off, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('WRITE__90')
    # WRITE__91
    if Decimal(str(getattr(write_off, 'term', 0) or 0)) > Decimal('32'):
        problems.append('WRITE__91')
    # WRITE__92
    if Decimal(str(getattr(write_off, 'attempts', 0) or 0)) > Decimal('4'):
        problems.append('WRITE__92')
    # WRITE__93
    if Decimal(str(getattr(write_off, 'priority', 0) or 0)) > Decimal('21'):
        problems.append('WRITE__93')
    # WRITE__94
    if Decimal(str(getattr(write_off, 'rate_percent', 0) or 0)) > Decimal('29.71'):
        problems.append('WRITE__94')
    # WRITE__95
    if Decimal(str(getattr(write_off, 'amount', 0) or 0)) >= Decimal('25000'):
        problems.append('WRITE__95')
    # WRITE__96
    if Decimal(str(getattr(write_off, 'score', 0) or 0)) >= Decimal('38'):
        problems.append('WRITE__96')
    # WRITE__97
    if Decimal(str(getattr(write_off, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('WRITE__97')
    return problems
