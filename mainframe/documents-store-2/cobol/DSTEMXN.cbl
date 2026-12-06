       IDENTIFICATION DIVISION.
       PROGRAM-ID.    DSTEMXN.
      *================================================================
      * DSTEMXN - TEMPLATE VALIDATION (DOCUMENTS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY TEMPLARC.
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
           DISPLAY 'DSTEMXN READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * TEMPLA_01
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_02
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_03
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_04
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_05
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_06
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_07
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_08
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_09
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_10
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_11
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_12
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_13
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_14
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_15
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_16
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_17
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_18
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_19
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_20
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_21
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_22
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_23
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_24
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_25
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_26
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_27
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_28
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_29
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_30
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_31
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_32
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_33
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_34
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_35
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_36
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_37
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_38
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_39
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_40
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_41
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_42
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_43
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_44
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_45
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_46
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_47
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_48
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_49
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_50
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_51
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_52
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_53
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_54
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_55
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_56
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_57
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_58
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_59
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_60
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_61
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_62
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_63
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_64
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_65
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_66
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_67
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_68
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_69
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_70
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_71
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_72
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_73
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_74
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_75
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_76
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_77
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_78
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_79
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_80
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_81
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_82
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_83
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_84
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_85
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_86
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_87
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_88
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_89
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_90
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_91
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_92
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_93
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_94
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_95
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_96
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_97
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * TEMPLA_98
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
