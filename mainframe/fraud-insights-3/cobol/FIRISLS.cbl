       IDENTIFICATION DIVISION.
       PROGRAM-ID.    FIRISLS.
      *================================================================
      * FIRISLS - RISKSCORE VALIDATION (FRAUD)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY RISKSCRC.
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
           DISPLAY 'FIRISLS READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * RISK_S_01
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_02
           IF WS-READ < 0
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_03
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_04
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_05
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_06
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_07
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_08
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_09
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_10
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_11
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_12
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_13
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_14
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_15
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_16
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_17
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_18
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_19
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_20
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_21
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_22
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_23
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_24
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_25
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_26
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_27
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_28
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_29
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_30
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_31
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_32
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_33
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_34
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_35
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_36
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_37
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_38
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_39
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_40
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_41
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_42
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_43
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_44
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_45
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_46
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_47
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_48
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_49
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_50
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_51
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_52
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_53
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_54
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_55
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_56
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_57
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_58
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_59
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_60
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_61
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_62
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_63
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_64
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_65
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_66
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_67
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_68
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_69
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_70
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_71
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_72
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_73
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_74
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_75
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_76
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_77
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_78
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_79
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_80
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_81
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_82
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_83
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_84
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_85
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_86
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_87
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_88
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_89
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_90
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_91
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_92
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_93
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_94
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_95
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_96
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * RISK_S_97
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
