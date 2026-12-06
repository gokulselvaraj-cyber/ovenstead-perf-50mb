       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RSREC9C.
      *================================================================
      * RSREC9C - RECONBREAK VALIDATION (RECONCILIATION)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY RECONBRC.
       WORKING-STORAGE SECTION.
       01  WS-EOF                        PIC X VALUE 'N'.
       01  WS-READ                       PIC 9(09) VALUE ZERO.
       01  WS-FAILED                     PIC 9(09) VALUE ZERO.
       PROCEDURE DIVISION.
       0000-MAIN.
           OPEN INPUT IN-FILE
           PERFORM UNTIL WS-EOF = 'Y'
              READ IN-FILE
                 AT END MOVE 'Y' TO WS-EOF
                 NOT AT END
                    ADD 1 TO WS-READ
                    PERFORM 1000-CHECK
              END-READ
           END-PERFORM
           CLOSE IN-FILE
           DISPLAY 'RSREC9C READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * RECON__01
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__02
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__03
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__04
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__05
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__06
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__07
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__08
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__09
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__10
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__11
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__12
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__13
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__14
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__15
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__16
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__17
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__18
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__19
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__20
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__21
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__22
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__23
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__24
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__25
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__26
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__27
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__28
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__29
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__30
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__31
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__32
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__33
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__34
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__35
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__36
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__37
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__38
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__39
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__40
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__41
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__42
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__43
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__44
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__45
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__46
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__47
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__48
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__49
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__50
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__51
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__52
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__53
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__54
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__55
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__56
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__57
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__58
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__59
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__60
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__61
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__62
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__63
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__64
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__65
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__66
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__67
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__68
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__69
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__70
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__71
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__72
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__73
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__74
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__75
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__76
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__77
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__78
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__79
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__80
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__81
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__82
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__83
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__84
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__85
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__86
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__87
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__88
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__89
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__90
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__91
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__92
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__93
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__94
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__95
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__96
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__97
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * RECON__98
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
