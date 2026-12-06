       IDENTIFICATION DIVISION.
       PROGRAM-ID.    BPBRANK.
      *================================================================
      * BPBRANK - BRANCH VALIDATION (BRANCH)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY BRANCHRC.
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
           DISPLAY 'BPBRANK READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * BRANCH_01
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_02
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_03
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_04
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_05
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_06
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_07
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_08
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_09
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_10
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_11
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_12
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_13
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_14
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_15
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_16
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_17
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_18
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_19
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_20
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_21
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_22
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_23
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_24
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_25
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_26
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_27
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_28
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_29
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_30
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_31
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_32
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_33
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_34
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_35
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_36
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_37
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_38
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_39
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_40
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_41
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_42
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_43
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_44
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_45
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_46
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_47
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_48
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_49
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_50
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_51
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_52
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_53
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_54
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_55
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_56
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_57
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_58
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_59
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_60
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_61
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_62
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_63
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_64
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_65
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_66
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_67
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_68
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_69
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_70
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_71
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_72
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_73
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_74
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_75
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_76
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_77
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_78
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_79
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_80
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_81
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_82
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_83
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_84
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_85
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_86
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_87
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_88
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_89
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_90
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_91
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_92
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_93
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_94
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_95
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_96
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_97
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * BRANCH_98
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
