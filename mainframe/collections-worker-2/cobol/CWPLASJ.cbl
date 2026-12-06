       IDENTIFICATION DIVISION.
       PROGRAM-ID.    CWPLASJ.
      *================================================================
      * CWPLASJ - PLAN VALIDATION (COLLECTIONS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY PLANRC.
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
           DISPLAY 'CWPLASJ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * PLAN_01
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_02
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_03
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_04
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_05
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_06
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_07
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_08
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_09
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_10
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_11
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_12
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_13
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_14
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_15
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_16
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_17
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_18
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_19
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_20
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_21
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_22
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_23
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_24
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_25
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_26
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_27
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_28
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_29
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_30
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_31
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_32
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_33
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_34
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_35
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_36
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_37
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_38
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_39
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_40
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_41
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_42
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_43
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_44
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_45
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_46
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_47
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_48
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_49
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_50
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_51
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_52
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_53
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_54
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_55
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_56
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_57
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_58
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_59
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_60
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_61
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_62
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_63
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_64
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_65
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_66
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_67
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_68
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_69
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_70
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_71
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_72
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_73
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_74
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_75
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_76
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_77
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_78
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_79
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_80
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_81
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_82
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_83
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_84
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_85
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_86
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_87
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_88
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_89
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_90
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_91
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_92
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_93
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_94
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_95
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_96
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * PLAN_97
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
