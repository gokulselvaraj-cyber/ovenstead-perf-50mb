       IDENTIFICATION DIVISION.
       PROGRAM-ID.    LOLOAR1.
      *================================================================
      * LOLOAR1 - LOANAPPLICATION VALIDATION (LENDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY LOANAPRC.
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
           DISPLAY 'LOLOAR1 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * LOAN_A_01
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_02
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_03
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_04
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_05
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_06
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_07
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_08
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_09
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_10
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_11
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_12
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_13
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_14
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_15
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_16
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_17
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_18
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_19
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_20
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_21
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_22
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_23
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_24
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_25
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_26
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_27
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_28
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_29
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_30
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_31
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_32
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_33
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_34
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_35
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_36
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_37
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_38
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_39
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_40
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_41
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_42
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_43
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_44
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_45
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_46
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_47
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_48
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_49
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_50
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_51
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_52
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_53
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_54
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_55
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_56
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_57
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_58
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_59
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_60
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_61
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_62
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_63
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_64
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_65
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_66
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_67
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_68
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_69
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_70
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_71
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_72
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_73
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_74
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_75
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_76
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_77
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_78
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_79
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_80
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_81
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_82
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_83
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_84
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_85
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_86
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_87
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_88
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_89
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_90
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_91
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_92
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_93
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_94
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_95
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_96
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_97
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * LOAN_A_98
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
