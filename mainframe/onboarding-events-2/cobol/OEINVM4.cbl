       IDENTIFICATION DIVISION.
       PROGRAM-ID.    OEINVM4.
      *================================================================
      * OEINVM4 - INVITATION VALIDATION (ONBOARDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY INVITARC.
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
           DISPLAY 'OEINVM4 READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * INVITA_01
           IF WS-READ >= 35
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_02
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_03
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_04
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_05
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_06
           IF WS-READ < 26
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_07
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_08
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_09
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_10
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_11
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_12
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_13
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_14
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_15
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_16
           IF WS-READ < 6
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_17
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_18
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_19
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_20
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_21
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_22
           IF WS-READ < 30
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_23
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_24
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_25
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_26
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_27
           IF WS-READ >= 30
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_28
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_29
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_30
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_31
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_32
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_33
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_34
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_35
           IF WS-READ >= 8
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_36
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_37
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_38
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_39
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_40
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_41
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_42
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_43
           IF WS-READ > 32
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_44
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_45
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_46
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_47
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_48
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_49
           IF WS-READ < 18
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_50
           IF WS-READ < 22
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_51
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_52
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_53
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_54
           IF WS-READ < 12
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_55
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_56
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_57
           IF WS-READ < 34
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_58
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_59
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_60
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_61
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_62
           IF WS-READ < 3
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_63
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_64
           IF WS-READ >= 23
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_65
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_66
           IF WS-READ < 36
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_67
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_68
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_69
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_70
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_71
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_72
           IF WS-READ >= 29
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_73
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_74
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_75
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_76
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_77
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_78
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_79
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_80
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_81
           IF WS-READ >= 25
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_82
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_83
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_84
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_85
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_86
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_87
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_88
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_89
           IF WS-READ >= 33
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_90
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_91
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_92
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_93
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_94
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_95
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_96
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_97
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * INVITA_98
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
