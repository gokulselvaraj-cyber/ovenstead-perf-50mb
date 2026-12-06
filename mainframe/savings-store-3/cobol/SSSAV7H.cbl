       IDENTIFICATION DIVISION.
       PROGRAM-ID.    SSSAV7H.
      *================================================================
      * SSSAV7H - SAVINGSGOAL VALIDATION (SAVINGS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY SAVINGRC.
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
           DISPLAY 'SSSAV7H READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * SAVING_01
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_02
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_03
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_04
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_05
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_06
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_07
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_08
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_09
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_10
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_11
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_12
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_13
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_14
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_15
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_16
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_17
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_18
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_19
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_20
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_21
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_22
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_23
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_24
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_25
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_26
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_27
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_28
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_29
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_30
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_31
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_32
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_33
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_34
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_35
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_36
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_37
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_38
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_39
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_40
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_41
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_42
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_43
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_44
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_45
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_46
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_47
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_48
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_49
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_50
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_51
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_52
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_53
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_54
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_55
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_56
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_57
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_58
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_59
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_60
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_61
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_62
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_63
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_64
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_65
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_66
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_67
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_68
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_69
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_70
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_71
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_72
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_73
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_74
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_75
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_76
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_77
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_78
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_79
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_80
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_81
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_82
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_83
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_84
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_85
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_86
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_87
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_88
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_89
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_90
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_91
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_92
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_93
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_94
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_95
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_96
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * SAVING_97
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
