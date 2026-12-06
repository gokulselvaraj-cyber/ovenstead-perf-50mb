       IDENTIFICATION DIVISION.
       PROGRAM-ID.    DWDISCZ.
      *================================================================
      * DWDISCZ - DISPUTE VALIDATION (DISPUTES)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY DISPUTRC.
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
           DISPLAY 'DWDISCZ READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * DISPUT_01
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_02
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_03
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_04
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_05
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_06
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_07
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_08
           IF WS-READ > 1
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_09
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_10
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_11
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_12
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_13
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_14
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_15
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_16
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_17
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_18
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_19
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_20
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_21
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_22
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_23
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_24
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_25
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_26
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_27
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_28
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_29
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_30
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_31
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_32
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_33
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_34
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_35
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_36
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_37
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_38
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_39
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_40
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_41
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_42
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_43
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_44
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_45
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_46
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_47
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_48
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_49
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_50
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_51
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_52
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_53
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_54
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_55
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_56
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_57
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_58
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_59
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_60
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_61
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_62
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_63
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_64
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_65
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_66
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_67
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_68
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_69
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_70
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_71
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_72
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_73
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_74
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_75
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_76
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_77
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_78
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_79
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_80
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_81
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_82
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_83
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_84
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_85
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_86
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_87
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_88
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_89
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_90
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_91
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_92
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_93
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_94
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_95
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_96
           IF WS-READ < 1
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_97
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * DISPUT_98
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
