       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RWSCHWJ.
      *================================================================
      * RWSCHWJ - SCHEDULE VALIDATION (REPORTING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY SCHEDURC.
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
           DISPLAY 'RWSCHWJ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * SCHEDU_01
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_02
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_03
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_04
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_05
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_06
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_07
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_08
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_09
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_10
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_11
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_12
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_13
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_14
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_15
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_16
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_17
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_18
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_19
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_20
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_21
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_22
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_23
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_24
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_25
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_26
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_27
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_28
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_29
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_30
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_31
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_32
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_33
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_34
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_35
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_36
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_37
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_38
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_39
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_40
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_41
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_42
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_43
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_44
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_45
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_46
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_47
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_48
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_49
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_50
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_51
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_52
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_53
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_54
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_55
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_56
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_57
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_58
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_59
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_60
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_61
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_62
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_63
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_64
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_65
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_66
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_67
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_68
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_69
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_70
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_71
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_72
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_73
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_74
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_75
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_76
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_77
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_78
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_79
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_80
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_81
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_82
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_83
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_84
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_85
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_86
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_87
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_88
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_89
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_90
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_91
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_92
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_93
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_94
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_95
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_96
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SCHEDU_97
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
