       IDENTIFICATION DIVISION.
       PROGRAM-ID.    OEREFXB.
      *================================================================
      * OEREFXB - REFERRAL VALIDATION (ONBOARDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY REFERRRC.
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
           DISPLAY 'OEREFXB READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * REFERR_01
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_02
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_03
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_04
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_05
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_06
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_07
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_08
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_09
           IF WS-READ >= 26
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_10
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_11
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_12
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_13
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_14
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_15
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_16
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_17
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_18
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_19
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_20
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_21
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_22
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_23
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_24
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_25
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_26
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_27
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_28
           IF WS-READ >= 20
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_29
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_30
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_31
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_32
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_33
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_34
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_35
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_36
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_37
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_38
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_39
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_40
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_41
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_42
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_43
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_44
           IF WS-READ < 39
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_45
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_46
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_47
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_48
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_49
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_50
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_51
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_52
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_53
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_54
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_55
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_56
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_57
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_58
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_59
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_60
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_61
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_62
           IF WS-READ < 11
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_63
           IF WS-READ > 31
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_64
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_65
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_66
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_67
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_68
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_69
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_70
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_71
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_72
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_73
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_74
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_75
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_76
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_77
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_78
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_79
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_80
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_81
           IF WS-READ >= 39
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_82
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_83
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_84
           IF WS-READ < 8
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_85
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_86
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_87
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_88
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_89
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_90
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_91
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_92
           IF WS-READ < 28
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_93
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_94
           IF WS-READ >= 15
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_95
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_96
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_97
           IF WS-READ > 21
              ADD 1 TO WS-FAILED
           END-IF
      * REFERR_98
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
