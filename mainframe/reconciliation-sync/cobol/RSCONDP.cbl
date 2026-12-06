       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RSCONDP.
      *================================================================
      * RSCONDP - CONTROLTOTAL VALIDATION (RECONCILIATION)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CONTRORC.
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
           DISPLAY 'RSCONDP READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CONTRO_01
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_02
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_03
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_04
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_05
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_06
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_07
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_08
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_09
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_10
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_11
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_12
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_13
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_14
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_15
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_16
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_17
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_18
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_19
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_20
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_21
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_22
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_23
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_24
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_25
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_26
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_27
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_28
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_29
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_30
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_31
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_32
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_33
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_34
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_35
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_36
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_37
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_38
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_39
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_40
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_41
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_42
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_43
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_44
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_45
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_46
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_47
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_48
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_49
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_50
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_51
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_52
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_53
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_54
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_55
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_56
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_57
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_58
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_59
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_60
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_61
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_62
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_63
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_64
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_65
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_66
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_67
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_68
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_69
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_70
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_71
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_72
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_73
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_74
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_75
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_76
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_77
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_78
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_79
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_80
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_81
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_82
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_83
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_84
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_85
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_86
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_87
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_88
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_89
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_90
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_91
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_92
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_93
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_94
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_95
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_96
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_97
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CONTRO_98
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
