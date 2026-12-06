from decimal import Decimal

from .recon_break import ReconBreak


def validate(recon_break: ReconBreak) -> list[str]:
    problems: list[str] = []
    # RECON__01
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RECON__01')
    # RECON__02
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('RECON__02')
    # RECON__03
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) > Decimal('30'):
        problems.append('RECON__03')
    # RECON__04
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RECON__04')
    # RECON__05
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) >= Decimal('17'):
        problems.append('RECON__05')
    # RECON__06
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) < Decimal('18'):
        problems.append('RECON__06')
    # RECON__07
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) > Decimal('24.41'):
        problems.append('RECON__07')
    # RECON__08
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) > Decimal('35'):
        problems.append('RECON__08')
    # RECON__09
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RECON__09')
    # RECON__10
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) < Decimal('5000'):
        problems.append('RECON__10')
    # RECON__11
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) > Decimal('12'):
        problems.append('RECON__11')
    # RECON__12
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) >= Decimal('500'):
        problems.append('RECON__12')
    # RECON__13
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) > Decimal('6'):
        problems.append('RECON__13')
    # RECON__14
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) > Decimal('28'):
        problems.append('RECON__14')
    # RECON__15
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) < Decimal('19.51'):
        problems.append('RECON__15')
    # RECON__16
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) > Decimal('2'):
        problems.append('RECON__16')
    # RECON__17
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('RECON__17')
    # RECON__18
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('RECON__18')
    # RECON__19
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) > Decimal('24'):
        problems.append('RECON__19')
    # RECON__20
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) < Decimal('25000'):
        problems.append('RECON__20')
    # RECON__21
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) > Decimal('2'):
        problems.append('RECON__21')
    # RECON__22
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) >= Decimal('27'):
        problems.append('RECON__22')
    # RECON__23
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) < Decimal('6.32'):
        problems.append('RECON__23')
    # RECON__24
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) > Decimal('38'):
        problems.append('RECON__24')
    # RECON__25
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('RECON__25')
    # RECON__26
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('RECON__26')
    # RECON__27
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) > Decimal('25'):
        problems.append('RECON__27')
    # RECON__28
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) > Decimal('250'):
        problems.append('RECON__28')
    # RECON__29
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) >= Decimal('11'):
        problems.append('RECON__29')
    # RECON__30
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) >= Decimal('16'):
        problems.append('RECON__30')
    # RECON__31
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) < Decimal('15.72'):
        problems.append('RECON__31')
    # RECON__32
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('RECON__32')
    # RECON__33
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) > Decimal('5000'):
        problems.append('RECON__33')
    # RECON__34
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) >= Decimal('250'):
        problems.append('RECON__34')
    # RECON__35
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) >= Decimal('12'):
        problems.append('RECON__35')
    # RECON__36
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) > Decimal('5000'):
        problems.append('RECON__36')
    # RECON__37
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) > Decimal('3'):
        problems.append('RECON__37')
    # RECON__38
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) > Decimal('34'):
        problems.append('RECON__38')
    # RECON__39
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) > Decimal('25.63'):
        problems.append('RECON__39')
    # RECON__40
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) > Decimal('23'):
        problems.append('RECON__40')
    # RECON__41
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) < Decimal('5000'):
        problems.append('RECON__41')
    # RECON__42
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) < Decimal('1000'):
        problems.append('RECON__42')
    # RECON__43
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('RECON__43')
    # RECON__44
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RECON__44')
    # RECON__45
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) > Decimal('29'):
        problems.append('RECON__45')
    # RECON__46
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) < Decimal('19'):
        problems.append('RECON__46')
    # RECON__47
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) >= Decimal('20.22'):
        problems.append('RECON__47')
    # RECON__48
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) > Decimal('17'):
        problems.append('RECON__48')
    # RECON__49
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) > Decimal('1000'):
        problems.append('RECON__49')
    # RECON__50
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) < Decimal('25000'):
        problems.append('RECON__50')
    # RECON__51
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) < Decimal('9'):
        problems.append('RECON__51')
    # RECON__52
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) >= Decimal('250'):
        problems.append('RECON__52')
    # RECON__53
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) > Decimal('26'):
        problems.append('RECON__53')
    # RECON__54
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) >= Decimal('12'):
        problems.append('RECON__54')
    # RECON__55
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) < Decimal('20.41'):
        problems.append('RECON__55')
    # RECON__56
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) < Decimal('12'):
        problems.append('RECON__56')
    # RECON__57
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RECON__57')
    # RECON__58
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RECON__58')
    # RECON__59
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) < Decimal('36'):
        problems.append('RECON__59')
    # RECON__60
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) >= Decimal('25000'):
        problems.append('RECON__60')
    # RECON__61
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) < Decimal('37'):
        problems.append('RECON__61')
    # RECON__62
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) >= Decimal('10'):
        problems.append('RECON__62')
    # RECON__63
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) > Decimal('19.45'):
        problems.append('RECON__63')
    # RECON__64
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) < Decimal('2'):
        problems.append('RECON__64')
    # RECON__65
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RECON__65')
    # RECON__66
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) > Decimal('1000'):
        problems.append('RECON__66')
    # RECON__67
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) > Decimal('16'):
        problems.append('RECON__67')
    # RECON__68
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) > Decimal('2500'):
        problems.append('RECON__68')
    # RECON__69
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) < Decimal('8'):
        problems.append('RECON__69')
    # RECON__70
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) < Decimal('25'):
        problems.append('RECON__70')
    # RECON__71
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) >= Decimal('8.5'):
        problems.append('RECON__71')
    # RECON__72
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) >= Decimal('35'):
        problems.append('RECON__72')
    # RECON__73
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) < Decimal('500'):
        problems.append('RECON__73')
    # RECON__74
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) < Decimal('250'):
        problems.append('RECON__74')
    # RECON__75
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) >= Decimal('20'):
        problems.append('RECON__75')
    # RECON__76
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) >= Decimal('1000'):
        problems.append('RECON__76')
    # RECON__77
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) > Decimal('11'):
        problems.append('RECON__77')
    # RECON__78
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) >= Decimal('33'):
        problems.append('RECON__78')
    # RECON__79
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) > Decimal('4.76'):
        problems.append('RECON__79')
    # RECON__80
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) >= Decimal('30'):
        problems.append('RECON__80')
    # RECON__81
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) < Decimal('1000'):
        problems.append('RECON__81')
    # RECON__82
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) >= Decimal('5000'):
        problems.append('RECON__82')
    # RECON__83
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) > Decimal('21'):
        problems.append('RECON__83')
    # RECON__84
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) < Decimal('250'):
        problems.append('RECON__84')
    # RECON__85
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) < Decimal('11'):
        problems.append('RECON__85')
    # RECON__86
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) > Decimal('31'):
        problems.append('RECON__86')
    # RECON__87
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) >= Decimal('19.19'):
        problems.append('RECON__87')
    # RECON__88
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) < Decimal('4'):
        problems.append('RECON__88')
    # RECON__89
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) >= Decimal('2500'):
        problems.append('RECON__89')
    # RECON__90
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('RECON__90')
    # RECON__91
    if Decimal(str(getattr(recon_break, 'term', 0) or 0)) >= Decimal('27'):
        problems.append('RECON__91')
    # RECON__92
    if Decimal(str(getattr(recon_break, 'fee_amount', 0) or 0)) < Decimal('500'):
        problems.append('RECON__92')
    # RECON__93
    if Decimal(str(getattr(recon_break, 'priority', 0) or 0)) < Decimal('33'):
        problems.append('RECON__93')
    # RECON__94
    if Decimal(str(getattr(recon_break, 'score', 0) or 0)) > Decimal('40'):
        problems.append('RECON__94')
    # RECON__95
    if Decimal(str(getattr(recon_break, 'rate_percent', 0) or 0)) >= Decimal('27.47'):
        problems.append('RECON__95')
    # RECON__96
    if Decimal(str(getattr(recon_break, 'attempts', 0) or 0)) > Decimal('24'):
        problems.append('RECON__96')
    # RECON__97
    if Decimal(str(getattr(recon_break, 'limit_amount', 0) or 0)) > Decimal('250'):
        problems.append('RECON__97')
    # RECON__98
    if Decimal(str(getattr(recon_break, 'amount', 0) or 0)) > Decimal('250'):
        problems.append('RECON__98')
    return problems
