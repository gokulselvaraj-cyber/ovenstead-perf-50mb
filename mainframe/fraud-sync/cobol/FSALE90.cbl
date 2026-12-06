       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FSALE90.
      *================================================================
      * FSALE90 - ALERT VALIDATION (FRAUD)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY ALERTRC.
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
           DISPLAY 'FSALE90 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * ALERT_01
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_02
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_03
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_04
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_05
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_06
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_07
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_08
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_09
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_10
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_11
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_12
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_13
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_14
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_15
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_16
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_17
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_18
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_19
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_20
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_21
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_22
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_23
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_24
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_25
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_26
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_27
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_28
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_29
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_30
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_31
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_32
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_33
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_34
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_35
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_36
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_37
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_38
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_39
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_40
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_41
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_42
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_43
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_44
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_45
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_46
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_47
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_48
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_49
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_50
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_51
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_52
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_53
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_54
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_55
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_56
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_57
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_58
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_59
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_60
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_61
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_62
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_63
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_64
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_65
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_66
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_67
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_68
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_69
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_70
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_71
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_72
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_73
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_74
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_75
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_76
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_77
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_78
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_79
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_80
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_81
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_82
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_83
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_84
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_85
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_86
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_87
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_88
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_89
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_90
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_91
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_92
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_93
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_94
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_95
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_96
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * ALERT_97
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
