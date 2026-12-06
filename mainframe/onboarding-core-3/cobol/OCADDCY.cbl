       IDENTIFICATION DIVISION.
       PROGRAM-ID.    OCADDCY.
      *================================================================
      * OCADDCY - ADDRESSPROOF VALIDATION (ONBOARDING)
      *================================================================
       ENVIRONMENT DIVISION.
       INPUT-OUTPUT SECTION.
       FILE-CONTROL.
           SELECT IN-FILE ASSIGN TO INFILE
                  ORGANIZATION IS SEQUENTIAL.
       DATA DIVISION.
       FILE SECTION.
       FD  IN-FILE.
           COPY ADDRESRC.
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
           DISPLAY 'OCADDCY READ ' WS-READ ' FAILED ' WS-FAILED
           GOBACK.
       1000-CHECK.
      * ADDRES_01
           IF WS-READ > 34
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_02
           IF WS-READ >= 19
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_03
           IF WS-READ < 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_04
           IF WS-READ >= 12
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_05
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_06
           IF WS-READ < 33
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_07
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_08
           IF WS-READ >= 36
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_09
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_10
           IF WS-READ >= 38
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_11
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_12
           IF WS-READ > 29
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_13
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_14
           IF WS-READ >= 11
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_15
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_16
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_17
           IF WS-READ < 29
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_18
           IF WS-READ >= 13
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_19
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_20
           IF WS-READ > 15
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_21
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_22
           IF WS-READ < 25
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_23
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_24
           IF WS-READ < 14
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_25
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_26
           IF WS-READ < 16
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_27
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_28
           IF WS-READ >= 22
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_29
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_30
           IF WS-READ >= 3
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_31
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_32
           IF WS-READ >= 37
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_33
           IF WS-READ > 2
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_34
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_35
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_36
           IF WS-READ > 18
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_37
           IF WS-READ > 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_38
           IF WS-READ > 35
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_39
           IF WS-READ >= 25000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_40
           IF WS-READ >= 5
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_41
           IF WS-READ < 5
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_42
           IF WS-READ > 22
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_43
           IF WS-READ < 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_44
           IF WS-READ > 12
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_45
           IF WS-READ > 10000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_46
           IF WS-READ > 16
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_47
           IF WS-READ < 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_48
           IF WS-READ > 37
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_49
           IF WS-READ > 25
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_50
           IF WS-READ < 23
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_51
           IF WS-READ >= 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_52
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_53
           IF WS-READ > 500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_54
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_55
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_56
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_57
           IF WS-READ > 28
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_58
           IF WS-READ >= 14
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_59
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_60
           IF WS-READ > 10
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_61
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_62
           IF WS-READ < 24
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_63
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_64
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_65
           IF WS-READ < 27
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_66
           IF WS-READ >= 6
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_67
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_68
           IF WS-READ > 9
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_69
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_70
           IF WS-READ > 19
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_71
           IF WS-READ > 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_72
           IF WS-READ > 8
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_73
           IF WS-READ >= 40
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_74
           IF WS-READ >= 18
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_75
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_76
           IF WS-READ > 7
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_77
           IF WS-READ > 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_78
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_79
           IF WS-READ >= 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_80
           IF WS-READ > 6
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_81
           IF WS-READ < 10
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_82
           IF WS-READ > 23
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_83
           IF WS-READ >= 5000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_84
           IF WS-READ > 5
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_85
           IF WS-READ > 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_86
           IF WS-READ > 20
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_87
           IF WS-READ >= 2500
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_88
           IF WS-READ < 38
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_89
           IF WS-READ > 17
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_90
           IF WS-READ < 7
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_91
           IF WS-READ < 1000
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_92
           IF WS-READ >= 1
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_93
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_94
           IF WS-READ > 27
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_95
           IF WS-READ < 250
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_96
           IF WS-READ >= 10
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_97
           IF WS-READ >= 9
              ADD 1 TO WS-FAILED
           END-IF
      * ADDRES_98
           IF WS-READ < 40
              ADD 1 TO WS-FAILED
           END-IF
           CONTINUE.
