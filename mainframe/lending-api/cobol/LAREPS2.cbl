       IDENTIFICATION DIVISION.
       PROGRAM-ID.    LAREPS2.
      *================================================================
      * LAREPS2 - REPAYMENT VALIDATION (LENDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY REPAYMRC.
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
           DISPLAY 'LAREPS2 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REPAYM_01
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_02
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_03
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_04
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_05
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_06
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_07
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_08
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_09
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_10
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_11
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_12
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_13
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_14
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_15
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_16
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_17
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_18
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_19
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_20
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_21
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_22
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_23
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_24
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_25
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_26
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_27
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_28
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_29
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_30
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_31
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_32
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_33
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_34
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_35
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_36
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_37
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_38
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_39
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_40
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_41
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_42
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_43
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_44
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_45
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_46
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_47
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_48
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_49
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_50
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_51
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_52
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_53
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_54
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_55
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_56
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_57
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_58
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_59
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_60
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_61
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_62
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_63
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_64
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_65
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_66
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_67
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_68
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_69
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_70
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_71
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_72
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_73
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_74
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_75
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_76
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_77
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_78
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_79
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_80
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_81
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_82
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_83
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_84
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_85
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_86
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_87
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_88
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_89
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_90
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_91
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_92
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_93
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_94
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_95
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_96
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_97
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * REPAYM_98
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
