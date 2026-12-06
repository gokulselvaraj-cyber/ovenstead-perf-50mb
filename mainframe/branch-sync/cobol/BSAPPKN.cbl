       IDENTIFICATION DIVISION.
       PROGRAM-ID.    BSAPPKN.
      *================================================================
      * BSAPPKN - APPOINTMENT VALIDATION (BRANCH)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY APPOINRC.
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
           DISPLAY 'BSAPPKN READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * APPOIN_01
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_02
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_03
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_04
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_05
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_06
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_07
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_08
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_09
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_10
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_11
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_12
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_13
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_14
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_15
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_16
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_17
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_18
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_19
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_20
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_21
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_22
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_23
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_24
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_25
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_26
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_27
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_28
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_29
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_30
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_31
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_32
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_33
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_34
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_35
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_36
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_37
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_38
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_39
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_40
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_41
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_42
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_43
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_44
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_45
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_46
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_47
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_48
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_49
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_50
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_51
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_52
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_53
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_54
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_55
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_56
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_57
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_58
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_59
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_60
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_61
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_62
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_63
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_64
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_65
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_66
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_67
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_68
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_69
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_70
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_71
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_72
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_73
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_74
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_75
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_76
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_77
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_78
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_79
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_80
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_81
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_82
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_83
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_84
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_85
           IF WS-READ < 31
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_86
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_87
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_88
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_89
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_90
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_91
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_92
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_93
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_94
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_95
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_96
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_97
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * APPOIN_98
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
