       IDENTIFICATION DIVISION.
       PROGRAM-ID.    IACLA6R.
      *================================================================
      * IACLA6R - CLAIM VALIDATION (INSURANCE)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY CLAIMRC.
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
           DISPLAY 'IACLA6R READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * CLAIM_01
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_02
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_03
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_04
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_05
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_06
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_07
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_08
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_09
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_10
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_11
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_12
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_13
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_14
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_15
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_16
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_17
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_18
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_19
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_20
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_21
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_22
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_23
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_24
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_25
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_26
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_27
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_28
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_29
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_30
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_31
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_32
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_33
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_34
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_35
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_36
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_37
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_38
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_39
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_40
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_41
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_42
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_43
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_44
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_45
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_46
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_47
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_48
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_49
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_50
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_51
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_52
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_53
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_54
           IF WS-READ >= 31
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_55
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_56
           IF WS-READ < 4
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_57
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_58
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_59
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_60
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_61
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_62
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_63
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_64
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_65
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_66
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_67
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_68
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_69
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_70
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_71
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_72
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_73
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_74
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_75
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_76
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_77
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_78
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_79
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_80
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_81
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_82
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_83
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_84
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_85
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_86
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_87
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_88
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_89
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_90
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_91
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_92
           IF WS-READ >= 32
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_93
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_94
           IF WS-READ > 38
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_95
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_96
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_97
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * CLAIM_98
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
