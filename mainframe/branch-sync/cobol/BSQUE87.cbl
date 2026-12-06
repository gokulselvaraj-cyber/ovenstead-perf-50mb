       IDENTIFICATION DIVISION.
       PROGRAM-ID.    BSQUE87.
      *================================================================
      * BSQUE87 - QUEUE VALIDATION (BRANCH)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY QUEUERC.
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
           DISPLAY 'BSQUE87 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * QUEUE_01
           IF WS-READ > 14
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_02
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_03
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_04
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_05
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_06
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_07
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_08
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_09
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_10
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_11
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_12
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_13
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_14
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_15
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_16
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_17
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_18
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_19
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_20
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_21
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_22
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_23
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_24
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_25
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_26
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_27
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_28
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_29
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_30
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_31
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_32
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_33
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_34
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_35
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_36
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_37
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_38
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_39
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_40
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_41
           IF WS-READ >= 24
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_42
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_43
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_44
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_45
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_46
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_47
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_48
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_49
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_50
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_51
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_52
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_53
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_54
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_55
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_56
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_57
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_58
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_59
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_60
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_61
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_62
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_63
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_64
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_65
           IF WS-READ >= 7
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_66
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_67
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_68
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_69
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_70
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_71
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_72
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_73
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_74
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_75
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_76
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_77
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_78
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_79
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_80
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_81
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_82
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_83
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_84
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_85
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_86
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_87
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_88
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_89
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_90
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_91
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_92
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_93
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_94
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_95
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_96
           IF WS-READ < 2
              ADD 1 TO WS-FAILED
           END-IF
      * QUEUE_97
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
