       IDENTIFICATION DIVISION.
       PROGRAM-ID.    RAOFF7F.
      *================================================================
      * RAOFF7F - OFFER VALIDATION (REWARDS)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY OFFERRC.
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
           DISPLAY 'RAOFF7F READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * OFFER_01
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_02
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_03
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_04
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_05
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_06
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_07
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_08
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_09
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_10
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_11
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_12
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_13
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_14
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_15
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_16
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_17
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_18
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_19
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_20
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_21
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_22
           IF WS-READ < 32
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_23
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_24
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_25
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_26
           IF WS-READ > 1
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_27
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_28
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_29
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_30
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_31
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_32
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_33
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_34
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_35
           IF WS-READ > 4
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_36
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_37
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_38
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_39
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_40
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_41
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_42
           IF WS-READ < 21
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_43
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_44
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_45
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_46
           IF WS-READ >= 21
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_47
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_48
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_49
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_50
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_51
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_52
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_53
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_54
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_55
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_56
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_57
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_58
           IF WS-READ > 26
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_59
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_60
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_61
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_62
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_63
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_64
           IF WS-READ >= 34
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_65
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_66
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_67
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_68
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_69
           IF WS-READ >= 27
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_70
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_71
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_72
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_73
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_74
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_75
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_76
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_77
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_78
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_79
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_80
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_81
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_82
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_83
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_84
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_85
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_86
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_87
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_88
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_89
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_90
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_91
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_92
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_93
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_94
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_95
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_96
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_97
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * OFFER_98
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
