       IDENTIFICATION DIVISION.
       PROGRAM-ID.    MSVALR6.
      *================================================================
      * MSVALR6 - VALUATION VALIDATION (MORTGAGES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY VALUATRC.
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
           DISPLAY 'MSVALR6 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * VALUAT_01
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_02
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_03
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_04
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_05
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_06
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_07
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_08
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_09
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_10
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_11
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_12
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_13
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_14
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_15
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_16
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_17
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_18
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_19
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_20
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_21
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_22
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_23
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_24
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_25
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_26
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_27
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_28
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_29
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_30
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_31
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_32
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_33
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_34
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_35
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_36
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_37
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_38
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_39
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_40
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_41
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_42
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_43
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_44
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_45
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_46
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_47
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_48
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_49
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_50
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_51
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_52
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_53
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_54
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_55
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_56
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_57
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_58
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_59
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_60
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_61
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_62
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_63
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_64
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_65
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_66
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_67
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_68
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_69
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_70
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_71
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_72
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_73
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_74
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_75
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_76
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_77
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_78
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_79
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_80
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_81
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_82
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_83
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_84
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_85
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_86
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_87
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_88
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_89
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_90
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_91
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_92
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_93
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_94
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_95
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_96
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_97
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * VALUAT_98
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
