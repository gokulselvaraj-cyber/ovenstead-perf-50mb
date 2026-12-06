       IDENTIFICATION DIVISION.
       PROGRAM-ID.    DWRESOI.
      *================================================================
      * DWRESOI - RESOLUTION VALIDATION (DISPUTES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY RESOLURC.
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
           DISPLAY 'DWRESOI READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * RESOLU_01
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_02
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_03
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_04
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_05
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_06
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_07
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_08
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_09
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_10
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_11
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_12
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_13
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_14
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_15
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_16
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_17
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_18
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_19
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_20
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_21
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_22
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_23
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_24
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_25
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_26
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_27
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_28
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_29
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_30
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_31
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_32
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_33
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_34
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_35
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_36
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_37
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_38
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_39
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_40
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_41
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_42
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_43
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_44
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_45
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_46
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_47
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_48
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_49
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_50
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_51
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_52
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_53
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_54
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_55
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_56
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_57
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_58
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_59
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_60
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_61
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_62
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_63
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_64
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_65
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_66
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_67
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_68
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_69
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_70
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_71
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_72
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_73
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_74
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_75
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_76
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_77
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_78
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_79
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_80
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_81
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_82
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_83
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_84
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_85
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_86
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_87
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_88
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_89
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_90
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_91
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_92
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_93
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_94
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_95
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_96
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_97
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * RESOLU_98
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
