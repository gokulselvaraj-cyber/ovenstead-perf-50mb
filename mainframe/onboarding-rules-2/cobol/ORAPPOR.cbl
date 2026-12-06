       IDENTIFICATION DIVISION.
       PROGRAM-ID.    ORAPPOR.
      *================================================================
      * ORAPPOR - APPLICANT VALIDATION (ONBOARDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY APPLICRC.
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
           DISPLAY 'ORAPPOR READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * APPLIC_01
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_02
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_03
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_04
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_05
           IF WS-READ > 40
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_06
           IF WS-READ > 36
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_07
           IF WS-READ < 35
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_08
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_09
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_10
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_11
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_12
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_13
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_14
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_15
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_16
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_17
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_18
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_19
           IF WS-READ > 30
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_20
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_21
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_22
           IF WS-READ < 19
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_23
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_24
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_25
           IF WS-READ < 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_26
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_27
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_28
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_29
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_30
           IF WS-READ > 13
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_31
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_32
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_33
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_34
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_35
           IF WS-READ >= 16
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_36
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_37
           IF WS-READ > 39
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_38
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_39
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_40
           IF WS-READ >= 500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_41
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_42
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_43
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_44
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_45
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_46
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_47
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_48
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_49
           IF WS-READ >= 17
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_50
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_51
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_52
           IF WS-READ >= 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_53
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_54
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_55
           IF WS-READ < 20
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_56
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_57
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_58
           IF WS-READ > 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_59
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_60
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_61
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_62
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_63
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_64
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_65
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_66
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_67
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_68
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_69
           IF WS-READ < 17
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_70
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_71
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_72
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_73
           IF WS-READ > 1
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_74
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_75
           IF WS-READ > 3
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_76
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_77
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_78
           IF WS-READ > 33
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_79
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_80
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_81
           IF WS-READ > 11
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_82
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_83
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_84
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_85
           IF WS-READ < 37
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_86
           IF WS-READ >= 28
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_87
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_88
           IF WS-READ < 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_89
           IF WS-READ > 24
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_90
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_91
           IF WS-READ >= 2
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_92
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_93
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_94
           IF WS-READ >= 4
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_95
           IF WS-READ < 13
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_96
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_97
           IF WS-READ < 15
              ADD 1 TO WS-FAILED
           END-IF
      * APPLIC_98
           IF WS-READ < 25000
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
